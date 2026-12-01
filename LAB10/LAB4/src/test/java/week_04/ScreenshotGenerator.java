package week_04;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.net.ServerSocket;
import java.net.Socket;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ScreenshotGenerator {

    private static final String DIR = "C:/Users/ADMIN/Documents/GitHub/LAB_AT_BMHTTT/LAB10/LAB4/screenshots/";

    public static void main(String[] args) throws Exception {
        new File(DIR).mkdirs();

        // 0. Connect SQL Server
        DbConfig.set("127.0.0.1", 1433, "LAB4_DHSocket", "lab4_user", "LabUser@2026".toCharArray());

        // 1. frm_Menu (Hình 4.1 & 4.14)
        frm_Menu menu = new frm_Menu();
        renderFrame(menu, 700, 310, "hinh_4_1_menu.png");
        renderFrame(menu, 700, 310, "hinh_4_14_menu.png");
        menu.dispose();

        // 2. frm_KetNoiSQL (Hình 4.3)
        frm_KetNoiSQL sql = new frm_KetNoiSQL();
        setFieldPassword(sql, "txt_password", "LabUser@2026");
        JLabel lblSqlStatus = (JLabel) getField(sql, "lbl_status");
        lblSqlStatus.setText("<html>" + DbConfig.test() + "</html>");
        renderFrame(sql, 500, 380, "hinh_4_3_ketnoisql.png");
        sql.dispose();

        // 3. frm_Alice & frm_Bob
        frm_Alice alice = new frm_Alice();
        renderFrame(alice, 760, 520, "hinh_4_5_alice_init.png");

        frm_Bob bob = new frm_Bob();

        // Step 1: Alice Generate
        findButton(alice, "Alice's Key Generate").doClick();
        // Step 2: Bob Generate (uses A.pub)
        findButton(bob, "Bob's Key Generate").doClick();
        // Step 3: Both Display
        findButton(alice, "Bob's Key Display").doClick();
        findButton(bob, "Alice's Key Display").doClick();
        // Step 4: Both Make Secret Key
        findButton(alice, "Make Secret Key").doClick();
        findButton(bob, "Make Secret Key").doClick();
        // Step 5: Both Encrypt Secret Key
        findButton(alice, "Encrypt Secret Key").doClick();
        findButton(bob, "Encrypt Secret Key").doClick();

        renderFrame(alice, 760, 520, "hinh_4_6_alice_done.png");
        renderFrame(bob, 760, 520, "hinh_4_7_bob_done.png");
        alice.dispose();
        bob.dispose();

        // 4. frm_DESCS (Hình 4.8 & 4.9)
        frm_DESCS descs = new frm_DESCS();
        renderFrame(descs, 740, 440, "hinh_4_8_descs_init.png");

        findButton(descs, "Open Alice's Key").doClick();
        JTextArea desPlain = (JTextArea) getField(descs, "txt_plaintext");
        desPlain.setText("Thông điệp bí mật của Alice gửi Bob");
        findButton(descs, "Encrypt").doClick();
        desPlain.setText("");
        findButton(descs, "Open Bob's Key").doClick();
        findButton(descs, "Decrypt").doClick();
        renderFrame(descs, 740, 440, "hinh_4_9_descs_done.png");
        descs.dispose();

        // 5. frm_socket_Server & frm_socket_Client (Hình 4.10, 4.11, 4.12, 4.13)
        frm_socket_Server serverForm = new frm_socket_Server();
        renderFrame(serverForm, 700, 460, "hinh_4_10_server_init.png");

        frm_socket_Client clientForm = new frm_socket_Client();
        renderFrame(clientForm, 700, 500, "hinh_4_11_client_init.png");

        // Start server on port 12345
        findButton(serverForm, "Start").doClick();
        Thread.sleep(200);

        // Client connect & send 1st message
        findButton(clientForm, "Connect").doClick();
        Thread.sleep(250);
        JTextArea cliMsg = (JTextArea) getField(clientForm, "txt_message");
        cliMsg.setText("Xin chào Server - Diffie-Hellman + AES-GCM!");
        findButton(clientForm, "Send to Server").doClick();
        Thread.sleep(250);

        renderFrame(clientForm, 700, 500, "hinh_4_12_client_done.png");

        // Disconnect, reconnect, send 2nd message
        findButton(clientForm, "Disconnect").doClick();
        Thread.sleep(200);
        findButton(clientForm, "Connect").doClick();
        Thread.sleep(250);
        cliMsg.setText("Thông điệp thứ 2 sau khi kết nối lại");
        findButton(clientForm, "Send to Server").doClick();
        Thread.sleep(250);

        // Flush SwingUtilities queue before rendering serverForm
        SwingUtilities.invokeAndWait(() -> {});
        renderFrame(serverForm, 700, 460, "hinh_4_13_server_done.png");

        findButton(clientForm, "Disconnect").doClick();
        findButton(serverForm, "Stop").doClick();
        clientForm.dispose();
        serverForm.dispose();

        // 6. frm_LichSu (Hình 4.4)
        frm_LichSu lichsu = new frm_LichSu();
        renderFrame(lichsu, 820, 460, "hinh_4_4_lichsu.png");
        lichsu.dispose();

        System.out.println("ALL LAB4 SCREENSHOTS GENERATED SUCCESSFULLY!");
        System.exit(0);
    }

    private static void renderFrame(JFrame frame, int width, int height, String filename) throws Exception {
        frame.addNotify();
        frame.setSize(width, height);
        frame.validate();
        frame.doLayout();

        int titleBarHeight = 32;
        int totalHeight = height + titleBarHeight;
        BufferedImage img = new BufferedImage(width, totalHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Title bar
        g.setColor(new Color(243, 243, 243));
        g.fillRect(0, 0, width, titleBarHeight);
        g.setColor(new Color(215, 215, 215));
        g.drawLine(0, titleBarHeight - 1, width, titleBarHeight - 1);

        g.setColor(new Color(30, 30, 30));
        g.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        g.drawString(frame.getTitle(), 12, 21);

        // Control buttons
        int btnWidth = 36;
        g.setColor(new Color(80, 80, 80));
        g.drawLine(width - btnWidth * 3 + 12, 17, width - btnWidth * 3 + 24, 17);
        g.drawRect(width - btnWidth * 2 + 13, 11, 10, 10);
        g.drawLine(width - btnWidth + 13, 11, width - btnWidth + 23, 21);
        g.drawLine(width - btnWidth + 23, 11, width - btnWidth + 13, 21);

        // Outer border
        g.setColor(new Color(190, 190, 190));
        g.drawRect(0, 0, width - 1, totalHeight - 1);

        // Content
        g.setColor(new Color(248, 248, 248));
        g.fillRect(1, titleBarHeight, width - 2, height - 1);

        paintRecursively(frame.getContentPane(), g, 0, titleBarHeight);
        g.dispose();

        ImageIO.write(img, "png", new File(DIR + filename));
        System.out.println("Generated: " + filename);
    }

    private static void paintRecursively(Component c, Graphics2D g, int x, int y) {
        if (!c.isVisible()) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create(x + c.getX(), y + c.getY(), c.getWidth(), c.getHeight());
        c.paint(g2);
        g2.dispose();
        if (c instanceof Container cont) {
            for (Component child : cont.getComponents()) {
                paintRecursively(child, g, x + c.getX(), y + c.getY());
            }
        }
    }

    private static JButton findButton(JFrame frame, String text) {
        return findButtonInComponent(frame, text);
    }

    private static JButton findButtonInComponent(Component comp, String text) {
        if (comp instanceof JButton btn && text.equals(btn.getText())) {
            return btn;
        }
        if (comp instanceof Container container) {
            for (Component child : container.getComponents()) {
                JButton found = findButtonInComponent(child, text);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static Object getField(Object obj, String fieldName) {
        try {
            Field f = obj.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            return f.get(obj);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private static void setFieldPassword(Object obj, String fieldName, String value) {
        try {
            Field f = obj.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            Object target = f.get(obj);
            if (target instanceof JPasswordField pf) {
                pf.setText(value);
            }
        } catch (Exception ignored) {
        }
    }
}
