package com.student.app;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.net.URL;
import javax.swing.*;

public class Dashboard extends JFrame {

    private boolean darkMode = false;
    private JPanel panel, gridPanel;
    private JLabel title;
    private JMenuBar menuBar;

    public Dashboard() {
        setTitle("Student Management System - Dashboard");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== Menu Bar =====
        menuBar = new JMenuBar();
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        menuBar.setBackground(new Color(245, 247, 250));

        ImageIcon logoIcon = loadIcon("/icon/logo.png", 40, 40);
        JLabel logo = new JLabel("  Student System", logoIcon, JLabel.LEFT);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setForeground(new Color(10, 102, 194));
        menuBar.add(logo);

        JButton btnToggleTheme = createMenuButton("🌙 Mode");
        JButton btnLogout = createMenuButton("🚪 Logout");

        // ===== Three-dot Menu =====
        JButton btnThreeDot = createMenuButton("⋮");
        JPopupMenu popup = new JPopupMenu();

        JMenuItem miHome = new JMenuItem("🏠 Home");
        JMenuItem miStudentMgmt = new JMenuItem("📘 Course Management");
        JMenuItem miStudentProfile = new JMenuItem("📋 Attendance Management");
        JMenuItem miDashboardEnh = new JMenuItem("📊 Result Management");

        popup.add(miHome);
        popup.addSeparator();
        popup.add(miStudentMgmt);
        popup.add(miStudentProfile);
        popup.add(miDashboardEnh);

        btnThreeDot.addActionListener(e -> popup.show(btnThreeDot, 0, btnThreeDot.getHeight()));

        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(btnThreeDot);
        menuBar.add(btnToggleTheme);
        menuBar.add(btnLogout);
        setJMenuBar(menuBar);

        // ===== Main Panel =====
        panel = new JPanel(new BorderLayout());
        title = new JLabel("📚 Student Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        // ===== Grid Panel =====
        gridPanel = new JPanel(new GridLayout(2, 3, 30, 30));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        

        // ===== Cards =====
        JButton btnAddStudent = createCardButton("Add Student", "/icon/student.png");
        btnAddStudent.addActionListener(e -> new AdminAccessPage("AddStudent"));

        JButton btnShowStudents = createCardButton("Show Students", "/icon/registration.png");
        btnShowStudents.addActionListener(e -> new ShowStudentsPage());

        JButton btnStudentOps = createCardButton("Operations", "/icon/user.png");
        btnStudentOps.addActionListener(e -> new StudentOperationPage());

        JButton btnAddAdmin = createCardButton("Add Admin", "/icon/admin.png");
        btnAddAdmin.addActionListener(e -> new AdminAccessPage("AddAdmin"));

        JButton btnShowAdmins = createCardButton("Show Admins", "/icon/show.png");
        btnShowAdmins.addActionListener(e -> new ShowAdminsPage());

        JButton btnAdminOps = createCardButton("Admin Ops", "/icon/operation.png");
        btnAdminOps.addActionListener(e -> new AdminAccessPage("AdminOperations"));

        gridPanel.add(btnAddStudent);
        gridPanel.add(btnShowStudents);
        gridPanel.add(btnStudentOps);
        gridPanel.add(btnAddAdmin);
        gridPanel.add(btnShowAdmins);
        gridPanel.add(btnAdminOps);

        panel.add(gridPanel, BorderLayout.CENTER);
        add(panel);

        applyTheme();

        // ===== Button Actions =====
        btnToggleTheme.addActionListener(e -> toggleTheme());
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        // ===== Three-dot Menu Actions =====
        miHome.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        // Direct view pages for students
        miStudentMgmt.addActionListener(e -> new CourseManagementPage());
        miStudentProfile.addActionListener(e -> new AttendancePage());
        miDashboardEnh.addActionListener(e -> new ResultPage());

        setVisible(true);
    }

    // ===== Menu Button =====
    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(new Color(10, 102, 194));
        button.setBackground(new Color(245, 247, 250));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    // ===== Modern Card Button =====
    private JButton createCardButton(String text, String iconPath) {
        ImageIcon icon = loadIcon(iconPath, 80, 80);

        JButton button = new JButton(text, icon) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Shape roundRect = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 25, 25);

                if (darkMode) {
                    g2.setColor(getModel().isPressed() ? new Color(50, 50, 50) : new Color(45, 45, 45));
                } else {
                    g2.setColor(getModel().isPressed() ? new Color(220, 235, 255) : Color.WHITE);
                }
                g2.fill(roundRect);

                if (getModel().isRollover()) {
                    g2.setColor(new Color(0, 150, 255, 50));
                    g2.fill(roundRect);
                }

                g2.setColor(new Color(180, 200, 255, 80));
                g2.draw(roundRect);

                super.paintComponent(g);
                g2.dispose();
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setForeground(new Color(0, 191, 255));

        if (icon != null) button.setIcon(icon);
        return button;
    }

    // ===== Image Loader =====
    private ImageIcon loadIcon(String path, int w, int h) {
        URL url = getClass().getResource(path);
        if (url != null) {
            ImageIcon raw = new ImageIcon(url);
            Image scaled = raw.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } else {
            System.out.println("⚠️ Image not found: " + path);
            return null;
        }
    }

    // ===== Theme =====
    private void applyTheme() {
        if (darkMode) {
            panel.setBackground(new Color(20, 20, 20));
            gridPanel.setBackground(new Color(20, 20, 20));
            title.setForeground(new Color(0, 191, 255));
            menuBar.setBackground(new Color(30, 30, 30));
        } else {
            panel.setBackground(new Color(245, 247, 250));
            gridPanel.setBackground(new Color(245, 247, 250));
            title.setForeground(new Color(10, 102, 194));
            menuBar.setBackground(new Color(245, 247, 250));
        }
        gridPanel.repaint();
    }

    private void toggleTheme() {
        darkMode = !darkMode;
        applyTheme();
        SwingUtilities.updateComponentTreeUI(this);
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
