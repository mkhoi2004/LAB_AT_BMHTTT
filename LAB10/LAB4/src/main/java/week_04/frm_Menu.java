package week_04;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_alice;
    private JButton btn_bob;
    private JButton btn_descs;
    private JButton btn_server;
    private JButton btn_client;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Title
        JLabel lblTitle = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET", SwingConstants.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(new Color(25, 60, 120));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblTitle);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        // Subtitle
        JLabel lblSub = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):", SwingConstants.LEFT);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(new Color(60, 60, 60));
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblSub);

        mainPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // Buttons Grid (3 columns x 3 rows, 7 buttons matching Hình 4.1 & 4.14)
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 15, 12));
        gridPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridPanel.setMaximumSize(new Dimension(640, 125));

        btn_alice = new JButton("4.1 Alice");
        btn_alice.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_alice.setPreferredSize(new Dimension(200, 32));

        btn_bob = new JButton("4.1 Bob");
        btn_bob.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_bob.setPreferredSize(new Dimension(200, 32));

        btn_descs = new JButton("4.1 DESCS");
        btn_descs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_descs.setPreferredSize(new Dimension(200, 32));

        btn_server = new JButton("4.2 Socket Server");
        btn_server.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_server.setPreferredSize(new Dimension(200, 32));

        btn_client = new JButton("4.2 Socket Client");
        btn_client.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_client.setPreferredSize(new Dimension(200, 32));

        btn_sql = new JButton("Kết nối SQL Server");
        btn_sql.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_sql.setPreferredSize(new Dimension(200, 32));

        btn_history = new JButton("Xem lịch sử");
        btn_history.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn_history.setPreferredSize(new Dimension(200, 32));

        gridPanel.add(btn_alice);
        gridPanel.add(btn_bob);
        gridPanel.add(btn_descs);
        gridPanel.add(btn_server);
        gridPanel.add(btn_client);
        gridPanel.add(btn_sql);
        gridPanel.add(btn_history);
        gridPanel.add(new JLabel(""));
        gridPanel.add(new JLabel(""));

        mainPanel.add(gridPanel);

        add(mainPanel);
        pack();

        btn_alice.addActionListener(evt -> new frm_Alice().setVisible(true));
        btn_bob.addActionListener(evt -> new frm_Bob().setVisible(true));
        btn_descs.addActionListener(evt -> new frm_DESCS().setVisible(true));
        btn_server.addActionListener(evt -> new frm_socket_Server().setVisible(true));
        btn_client.addActionListener(evt -> new frm_socket_Client().setVisible(true));
        btn_sql.addActionListener(evt -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(evt -> new frm_LichSu().setVisible(true));
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        java.awt.EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
