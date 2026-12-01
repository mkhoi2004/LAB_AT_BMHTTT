package week_04;

import java.awt.*;
import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.*;

public class frm_Bob extends javax.swing.JFrame {

    private KeyPair myKeys;   // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey; // khóa công khai của Alice
    private byte[] secret;    // bí mật chung

    private JButton btn_generate;
    private JTextArea txt_mykey;
    private JButton btn_display;
    private JTextArea txt_peerkey;
    private JButton btn_secret;
    private JTextArea txt_secret;
    private JTextField txt_fingerprint;
    private JButton btn_encryptkey;
    private JTextField txt_deskey;
    private JLabel lbl_status;

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Bob - Diffie-Hellman");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(25, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Row 1: Bob's Key Generate button
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(new JLabel(""), gbc);

        JPanel pnlGen = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_generate = new JButton("Bob's Key Generate");
        btn_generate.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_generate.setPreferredSize(new Dimension(200, 30));
        pnlGen.add(btn_generate);
        JLabel lblNoteGen = new JLabel("→ lưu data_lab4\\B.pub");
        lblNoteGen.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pnlGen.add(lblNoteGen);
        gbc.gridx = 1;
        mainPanel.add(pnlGen, gbc);

        // Row 2: Bob public key
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblMyKey = new JLabel("Bob public key:");
        lblMyKey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblMyKey, gbc);

        txt_mykey = new JTextArea(2, 48);
        txt_mykey.setLineWrap(true);
        txt_mykey.setEditable(false);
        txt_mykey.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spMyKey = new JScrollPane(txt_mykey);
        spMyKey.setPreferredSize(new Dimension(560, 52));
        gbc.gridx = 1;
        mainPanel.add(spMyKey, gbc);

        // Row 3: Alice's Key Display button
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(new JLabel(""), gbc);

        JPanel pnlDisp = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_display = new JButton("Alice's Key Display");
        btn_display.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_display.setPreferredSize(new Dimension(200, 30));
        pnlDisp.add(btn_display);
        JLabel lblNoteDisp = new JLabel("← đọc data_lab4\\A.pub");
        lblNoteDisp.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pnlDisp.add(lblNoteDisp);
        gbc.gridx = 1;
        mainPanel.add(pnlDisp, gbc);

        // Row 4: Alice public key
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel lblPeerKey = new JLabel("Alice public key:");
        lblPeerKey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblPeerKey, gbc);

        txt_peerkey = new JTextArea(2, 48);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setEditable(false);
        txt_peerkey.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spPeerKey = new JScrollPane(txt_peerkey);
        spPeerKey.setPreferredSize(new Dimension(560, 52));
        gbc.gridx = 1;
        mainPanel.add(spPeerKey, gbc);

        // Row 5: Make Secret Key button
        gbc.gridx = 0;
        gbc.gridy = 5;
        mainPanel.add(new JLabel(""), gbc);

        JPanel pnlSecBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_secret = new JButton("Make Secret Key");
        btn_secret.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_secret.setPreferredSize(new Dimension(200, 30));
        pnlSecBtn.add(btn_secret);
        gbc.gridx = 1;
        mainPanel.add(pnlSecBtn, gbc);

        // Row 6: Shared secret
        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel lblSec = new JLabel("Shared secret:");
        lblSec.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblSec, gbc);

        txt_secret = new JTextArea(2, 48);
        txt_secret.setLineWrap(true);
        txt_secret.setEditable(false);
        txt_secret.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spSec = new JScrollPane(txt_secret);
        spSec.setPreferredSize(new Dimension(560, 52));
        gbc.gridx = 1;
        mainPanel.add(spSec, gbc);

        // Row 7: Vân tay SHA-256
        gbc.gridx = 0;
        gbc.gridy = 7;
        JLabel lblFp = new JLabel("Vân tay SHA-256:");
        lblFp.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblFp, gbc);

        JPanel pnlFp = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        txt_fingerprint = new JTextField(18);
        txt_fingerprint.setEditable(false);
        txt_fingerprint.setFont(new Font("Consolas", Font.BOLD, 13));
        txt_fingerprint.setPreferredSize(new Dimension(200, 28));
        pnlFp.add(txt_fingerprint);
        JLabel lblNoteFp = new JLabel("(so sánh với form bên kia: phải giống nhau)");
        lblNoteFp.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pnlFp.add(lblNoteFp);
        gbc.gridx = 1;
        mainPanel.add(pnlFp, gbc);

        // Row 8: Encrypt Secret Key button
        gbc.gridx = 0;
        gbc.gridy = 8;
        mainPanel.add(new JLabel(""), gbc);

        JPanel pnlEncBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_encryptkey = new JButton("Encrypt Secret Key");
        btn_encryptkey.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_encryptkey.setPreferredSize(new Dimension(200, 30));
        pnlEncBtn.add(btn_encryptkey);
        JLabel lblNoteEnc = new JLabel("→ tạo khóa DES, lưu data_lab4\\B.txt");
        lblNoteEnc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pnlEncBtn.add(lblNoteEnc);
        gbc.gridx = 1;
        mainPanel.add(pnlEncBtn, gbc);

        // Row 9: Khóa DES (HEX)
        gbc.gridx = 0;
        gbc.gridy = 9;
        JLabel lblDes = new JLabel("Khóa DES (HEX):");
        lblDes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblDes, gbc);

        JPanel pnlDes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        txt_deskey = new JTextField(18);
        txt_deskey.setEditable(false);
        txt_deskey.setFont(new Font("Consolas", Font.BOLD, 13));
        txt_deskey.setPreferredSize(new Dimension(200, 28));
        pnlDes.add(txt_deskey);
        gbc.gridx = 1;
        mainPanel.add(pnlDes, gbc);

        // Row 10: Status
        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbl_status.setPreferredSize(new Dimension(560, 36));
        gbc.gridx = 1;
        gbc.gridy = 10;
        gbc.insets = new Insets(8, 10, 0, 5);
        mainPanel.add(lbl_status, gbc);

        add(mainPanel);
        pack();

        btn_generate.addActionListener(evt -> btn_generateActionPerformed(evt));
        btn_display.addActionListener(evt -> btn_displayActionPerformed(evt));
        btn_secret.addActionListener(evt -> btn_secretActionPerformed(evt));
        btn_encryptkey.addActionListener(evt -> btn_encryptkeyActionPerformed(evt));
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey); // Bob dùng CÙNG p, g của Alice
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}
