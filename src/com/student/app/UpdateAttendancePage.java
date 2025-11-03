package com.student.app;

import java.awt.*;
import java.sql.Date;
import javax.swing.*;

public class UpdateAttendancePage extends JFrame {

    private JTextField txtId, txtName;
    private JCheckBox chkPresent, chkAbsent;
    private JButton btnUpdate;
    private AttendanceDAO dao;

    public UpdateAttendancePage() {
        setTitle("📝 Update Attendance");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        try {
            dao = new AttendanceDAO();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            return;
        }

        // ===== Background panel with padding =====
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // light blue
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(mainPanel, BorderLayout.CENTER);

        // ===== Card panel =====
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(380, 280));
        card.setBackground(new Color(255, 255, 255)); // white card
        card.setBorder(BorderFactory.createLineBorder(new Color(0, 191, 255), 3, true));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // ===== Title =====
        JLabel title = new JLabel("📝 Update Attendance", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 204));
        gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        // ===== Student ID =====
        card.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField();
        card.add(txtId, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        // ===== Name =====
        card.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField();
        card.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy++;

        // ===== Checkboxes =====
        chkPresent = new JCheckBox("Present");
        chkPresent.setBackground(Color.WHITE);
        chkPresent.setForeground(new Color(34, 139, 34));
        chkPresent.setFont(new Font("Segoe UI", Font.BOLD, 14));

        chkAbsent = new JCheckBox("Absent");
        chkAbsent.setBackground(Color.WHITE);
        chkAbsent.setForeground(new Color(220, 20, 60));
        chkAbsent.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Mutually exclusive
        chkPresent.addActionListener(e -> { if(chkPresent.isSelected()) chkAbsent.setSelected(false); });
        chkAbsent.addActionListener(e -> { if(chkAbsent.isSelected()) chkPresent.setSelected(false); });

        JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        checkboxPanel.setBackground(Color.WHITE);
        checkboxPanel.add(chkPresent);
        checkboxPanel.add(chkAbsent);

        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy++;
        card.add(checkboxPanel, gbc);

        // ===== Update Button =====
        btnUpdate = new JButton("Update Attendance");
        btnUpdate.setBackground(new Color(0, 191, 255));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnUpdate.setFocusPainted(false);

        gbc.gridy++;
        card.add(btnUpdate, gbc);

        // ===== Add card to main panel =====
        mainPanel.add(card);

        // ===== Button action =====
        btnUpdate.addActionListener(e -> updateAttendance());

        setVisible(true);
    }

    private void updateAttendance() {
        try {
            String studentId = txtId.getText().trim();
            String name = txtName.getText().trim();

            if(studentId.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Fill Student ID and Name!");
                return;
            }

            boolean present = chkPresent.isSelected();
            Date today = new Date(System.currentTimeMillis());

            boolean success = dao.updateAttendance(studentId, today, present);

            if(success) {
                JOptionPane.showMessageDialog(this, "✅ Attendance Updated!");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Student record not found. You can first mark attendance!");
            }

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UpdateAttendancePage::new);
    }
}
