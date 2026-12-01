package week_04;

import java.awt.*;
import java.net.Socket;
import javax.swing.*;

public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel; // null = chưa kết nối

    private JTextField txt_host;
    private JTextField txt_port;
    private JButton btn_connect;
    private JButton btn_disconnect;
    private JTextArea txt_message;
    private JButton btn_send;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(25, 60, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 12, 0);
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 2;
        gbc.insets = new Insets(6, 6, 6, 6);

        // Row 1: Server IP, Port, Connect, Disconnect
        JPanel pnlConn = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JLabel lblHost = new JLabel("Server IP:");
        lblHost.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt_host = new JTextField("127.0.0.1", 12);
        txt_host.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt_host.setPreferredSize(new Dimension(150, 28));

        JLabel lblPort = new JLabel("Port:");
        lblPort.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt_port = new JTextField("12345", 6);
        txt_port.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt_port.setPreferredSize(new Dimension(80, 28));

        btn_connect = new JButton("Connect");
        btn_connect.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn_connect.setPreferredSize(new Dimension(110, 30));

        btn_disconnect = new JButton("Disconnect");
        btn_disconnect.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn_disconnect.setPreferredSize(new Dimension(120, 30));

        pnlConn.add(lblHost);
        pnlConn.add(txt_host);
        pnlConn.add(lblPort);
        pnlConn.add(txt_port);
        pnlConn.add(btn_connect);
        pnlConn.add(btn_disconnect);

        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(pnlConn, gbc);

        // Row 2: Message label
        gbc.gridy = 2;
        JLabel lblMsg = new JLabel("Thông điệp:");
        lblMsg.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblMsg, gbc);

        // Row 3: Message text area
        txt_message = new JTextArea(3, 55);
        txt_message.setLineWrap(true);
        txt_message.setWrapStyleWord(true);
        txt_message.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane spMsg = new JScrollPane(txt_message);
        spMsg.setPreferredSize(new Dimension(640, 70));
        gbc.gridy = 3;
        mainPanel.add(spMsg, gbc);

        // Row 4: Send button
        JPanel pnlSend = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_send = new JButton("Send to Server");
        btn_send.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn_send.setPreferredSize(new Dimension(160, 30));
        pnlSend.add(btn_send);
        gbc.gridy = 4;
        mainPanel.add(pnlSend, gbc);

        // Row 5: Log label
        gbc.gridy = 5;
        JLabel lblLog = new JLabel("Nhật ký phía Client:");
        lblLog.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        mainPanel.add(lblLog, gbc);

        // Row 6: Log text area
        txt_log = new JTextArea(6, 55);
        txt_log.setLineWrap(true);
        txt_log.setWrapStyleWord(true);
        txt_log.setEditable(false);
        txt_log.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 130));
        gbc.gridy = 6;
        mainPanel.add(spLog, gbc);

        // Row 7: Status
        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbl_status.setPreferredSize(new Dimension(640, 24));
        gbc.gridy = 7;
        mainPanel.add(lbl_status, gbc);

        add(mainPanel);
        pack();

        btn_connect.addActionListener(evt -> btn_connectActionPerformed(evt));
        btn_send.addActionListener(evt -> btn_sendActionPerformed(evt));
        btn_disconnect.addActionListener(evt -> btn_disconnectActionPerformed(evt));
    }

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. " +
                HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (channel != null) {
                channel.close();
            }
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}
