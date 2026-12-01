package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_DESCS extends javax.swing.JFrame {

    private JTextField txt_key;
    private JButton btn_alicekey;
    private JButton btn_bobkey;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;
    private JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(25, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 6, 6, 6);

        // Row 1: Key (HEX) + Open Alice's Key + Open Bob's Key
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblKey = new JLabel("Key (HEX):");
        lblKey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblKey, gbc);

        JPanel pnlKey = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        txt_key = new JTextField(18);
        txt_key.setFont(new Font("Consolas", Font.BOLD, 13));
        txt_key.setPreferredSize(new Dimension(200, 28));

        btn_alicekey = new JButton("Open Alice's Key");
        btn_alicekey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_alicekey.setPreferredSize(new Dimension(160, 30));

        btn_bobkey = new JButton("Open Bob's Key");
        btn_bobkey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_bobkey.setPreferredSize(new Dimension(160, 30));

        pnlKey.add(txt_key);
        pnlKey.add(btn_alicekey);
        pnlKey.add(btn_bobkey);

        gbc.gridx = 1;
        mainPanel.add(pnlKey, gbc);

        // Row 2: Plaintext
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblPlain, gbc);

        txt_plaintext = new JTextArea(3, 48);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        txt_plaintext.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane spPlain = new JScrollPane(txt_plaintext);
        spPlain.setPreferredSize(new Dimension(560, 75));
        gbc.gridx = 1;
        mainPanel.add(spPlain, gbc);

        // Row 3: Ciphertext
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblCipher, gbc);

        txt_ciphertext = new JTextArea(3, 48);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        txt_ciphertext.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spCipher = new JScrollPane(txt_ciphertext);
        spCipher.setPreferredSize(new Dimension(560, 75));
        gbc.gridx = 1;
        mainPanel.add(spCipher, gbc);

        // Row 4: Action buttons
        JPanel pnlBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_encrypt.setPreferredSize(new Dimension(100, 30));

        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_decrypt.setPreferredSize(new Dimension(100, 30));

        btn_save = new JButton("Save to File");
        btn_save.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_save.setPreferredSize(new Dimension(130, 30));

        btn_open = new JButton("Open File");
        btn_open.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_open.setPreferredSize(new Dimension(120, 30));

        pnlBtns.add(btn_encrypt);
        pnlBtns.add(btn_decrypt);
        pnlBtns.add(btn_save);
        pnlBtns.add(btn_open);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 0, 8, 0);
        mainPanel.add(pnlBtns, gbc);

        // Row 5: Status
        lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");
        lbl_status.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbl_status.setPreferredSize(new Dimension(560, 36));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 6, 0, 6);
        mainPanel.add(lbl_status, gbc);

        add(mainPanel);
        pack();

        btn_alicekey.addActionListener(evt -> btn_alicekeyActionPerformed(evt));
        btn_bobkey.addActionListener(evt -> btn_bobkeyActionPerformed(evt));
        btn_encrypt.addActionListener(evt -> btn_encryptActionPerformed(evt));
        btn_decrypt.addActionListener(evt -> btn_decryptActionPerformed(evt));
        btn_save.addActionListener(evt -> btn_saveActionPerformed(evt));
        btn_open.addActionListener(evt -> btn_openActionPerformed(evt));
    }

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}
