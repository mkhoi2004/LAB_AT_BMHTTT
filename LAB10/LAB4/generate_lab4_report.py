# -*- coding: utf-8 -*-
import os
import docx
from docx.shared import Inches, Pt, RGBColor
import win32com.client

BASE_DIR = r"C:\Users\ADMIN\Documents\GitHub\LAB_AT_BMHTTT\LAB10\LAB4"
SRC_DOCX = os.path.join(BASE_DIR, "LAB4_HuongDan.docx")
OUT_DOCX = os.path.join(BASE_DIR, "Lab4_KetQua.docx")
OUT_PDF = os.path.join(BASE_DIR, "Lab4_KetQua.pdf")
STUDENT_DOCX = os.path.join(BASE_DIR, "Lab4_1150080059_Trần_Nguyễn_Minh_Khôi_ĐH_11_CNPM1.docx")
STUDENT_PDF = os.path.join(BASE_DIR, "Lab4_1150080059_Trần_Nguyễn_Minh_Khôi_ĐH_11_CNPM1.pdf")
SCREENSHOTS_DIR = os.path.join(BASE_DIR, "screenshots")

IMG_MAP = {
    "Hình 4.1.": ("hinh_4_1_menu.png", 5.4),
    "Hình 4.3.": ("hinh_4_3_ketnoisql.png", 4.8),
    "Hình 4.4.": ("hinh_4_4_lichsu.png", 5.6),
    "Hình 4.5.": ("hinh_4_5_alice_init.png", 5.4),
    "Hình 4.6.": ("hinh_4_6_alice_done.png", 5.4),
    "Hình 4.7.": ("hinh_4_7_bob_done.png", 5.4),
    "Hình 4.8.": ("hinh_4_8_descs_init.png", 5.4),
    "Hình 4.9.": ("hinh_4_9_descs_done.png", 5.4),
    "Hình 4.10.": ("hinh_4_10_server_init.png", 5.4),
    "Hình 4.11.": ("hinh_4_11_client_init.png", 5.4),
    "Hình 4.12.": ("hinh_4_12_client_done.png", 5.4),
    "Hình 4.13.": ("hinh_4_13_server_done.png", 5.4),
    "Hình 4.14.": ("hinh_4_14_menu.png", 5.4),
}

def replace_paragraph_text(p, new_text):
    if not p.runs:
        p.add_run(new_text)
        return
    p.runs[0].text = new_text
    for r in p.runs[1:]:
        r.text = ""

def replace_drawing(doc, target_p, img_path, width_in):
    drawings = target_p._p.xpath(".//w:drawing")
    if not drawings:
        return False
    old_drawing = drawings[0]
    temp_p = doc.add_paragraph()
    temp_run = temp_p.add_run()
    temp_run.add_picture(img_path, width=Inches(width_in))
    new_drawing = temp_run._r.xpath(".//w:drawing")[0]
    old_drawing.getparent().replace(old_drawing, new_drawing)
    temp_p._p.getparent().remove(temp_p._p)
    return True

def build_ketqua_docx():
    print("Opening source document:", SRC_DOCX)
    doc = docx.Document(SRC_DOCX)

    # 1. Fill student info in P5 and P6
    for i, p in enumerate(doc.paragraphs[:15]):
        if "Họ và tên:" in p.text:
            replace_paragraph_text(p, "Họ và tên: Trần Nguyễn Minh Khôi    MSSV: 1150080059")
        elif "Lớp:" in p.text:
            replace_paragraph_text(
                p,
                "Lớp: 11_ĐH_CNPM1    Nhóm: Không có    Ngày thực hành: 01/12/2026\n"
                "Link YouTube: https://www.youtube.com/@Tr%E1%BA%A7nNguy%E1%BB%85nMinhKh%C3%B4i-22\n"
                "Link GitHub: https://github.com/mkhoi2004/LAB_AT_BMHTTT/tree/main/LAB10/LAB4"
            )

    # 2. Replace drawings for each figure
    replaced_count = 0
    for i, p in enumerate(doc.paragraphs):
        for prefix, (img_file, width_in) in IMG_MAP.items():
            if prefix in p.text:
                img_path = os.path.join(SCREENSHOTS_DIR, img_file)
                if not os.path.exists(img_path):
                    print(f"Warning: image {img_path} not found!")
                    continue

                if replace_drawing(doc, p, img_path, width_in):
                    replaced_count += 1
                    print(f"[{replaced_count}] Replaced image in same para for {prefix} -> {img_file}")
                elif i > 0 and replace_drawing(doc, doc.paragraphs[i - 1], img_path, width_in):
                    replaced_count += 1
                    print(f"[{replaced_count}] Replaced image in prev para for {prefix} -> {img_file}")
                else:
                    print(f"Note: No drawing found to replace for {prefix}")
                break

    print(f"Total images replaced: {replaced_count}")
    doc.save(OUT_DOCX)
    doc.save(STUDENT_DOCX)
    print("Saved DOCX:", OUT_DOCX, f"({os.path.getsize(OUT_DOCX)} bytes)")

def convert_to_pdf():
    print("Converting to PDF via Word COM...")
    word = win32com.client.DispatchEx("Word.Application")
    word.Visible = False
    word.DisplayAlerts = 0
    try:
        doc = word.Documents.Open(OUT_DOCX)
        doc.SaveAs(OUT_PDF, FileFormat=17) # wdFormatPDF = 17
        doc.SaveAs(STUDENT_PDF, FileFormat=17)
        doc.Close()
        print("Exported PDF:", OUT_PDF, f"({os.path.getsize(OUT_PDF)} bytes)")
    finally:
        word.Quit()

if __name__ == "__main__":
    build_ketqua_docx()
    convert_to_pdf()
