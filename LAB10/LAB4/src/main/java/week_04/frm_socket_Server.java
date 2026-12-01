package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker; // server chạy ở luồng nền

    private JTextField txt_port;
    private JButton btn_start;
    private JButton btn_stop;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(25, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 6, 6, 6);

        // Row 1: Port, Start, Stop
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblPort = new JLabel("Port:");
        lblPort.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblPort, gbc);

        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        txt_port = new JTextField("12345", 8);
        txt_port.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt_port.setPreferredSize(new Dimension(100, 28));

        btn_start = new JButton("Start");
        btn_start.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn_start.setPreferredSize(new Dimension(100, 30));

        btn_stop = new JButton("Stop");
        btn_stop.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn_stop.setPreferredSize(new Dimension(100, 30));

        pnlTop.add(txt_port);
        pnlTop.add(btn_start);
        pnlTop.add(btn_stop);

        gbc.gridx = 1;
        mainPanel.add(pnlTop, gbc);

        // Row 2: Log label
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        JLabel lblLog = new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");
        lblLog.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblLog, gbc);

        // Row 3: Log text area
        txt_log = new JTextArea(12, 55);
        txt_log.setLineWrap(true);
        txt_log.setWrapStyleWord(true);
        txt_log.setEditable(false);
        txt_log.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 250));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        mainPanel.add(spLog, gbc);

        // Row 4: Status
        lbl_status = new JLabel("Server chưa chạy.");
        lbl_status.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbl_status.setPreferredSize(new Dimension(640, 24));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        mainPanel.add(lbl_status, gbc);

        add(mainPanel);
        pack();

        btn_start.addActionListener(evt -> btn_startActionPerformed(evt));
        btn_stop.addActionListener(evt -> btn_stopActionPerformed(evt));
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}
