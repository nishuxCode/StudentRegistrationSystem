package com.student.app;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.sql.*;

public class DeleteAttendancePage extends JFrame {

    private JTextField txtStudentId;
    private JButton btnDelete;

    public DeleteAttendancePage() {
        setTitle("🗑️ Delete Attendance Record");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        initUI();

        // ✅ Make visible when called from AdminAccessPage
        setVisible(true);
    }

    private void initUI() {
        // Main card panel with gradient
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 224, 178), 0, getHeight(), new Color(255, 143, 0));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lbl = new JLabel("Enter Student ID:");
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        lbl.setForeground(Color.WHITE);
        card.add(lbl, gbc);

        // Text Field
        gbc.gridy = 1;
        txtStudentId = new JTextField();
        txtStudentId.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtStudentId.setBorder(new CompoundBorder(new LineBorder(Color.WHITE, 2), new EmptyBorder(5,5,5,5)));
        card.add(txtStudentId, gbc);

        // Button
        gbc.gridy = 2;
        btnDelete = new JButton("❌ Delete Attendance");
        styleButton(btnDelete, new Color(244, 67, 54));
        card.add(btnDelete, gbc);

        add(card, BorderLayout.CENTER);

        // Action
        btnDelete.addActionListener(e -> deleteAttendance());
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFocusPainted(false);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void deleteAttendance() {
        String studentId = txtStudentId.getText().trim();
        if (studentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter a Student ID.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM attendance WHERE student_id = ?")) {

            ps.setString(1, studentId);
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this, rows > 0 ? "✅ Attendance deleted successfully!" : "❌ No record found!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteAttendancePage().setVisible(true));
    }
}
