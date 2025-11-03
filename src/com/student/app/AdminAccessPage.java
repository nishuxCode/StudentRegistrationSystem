package com.student.app;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminAccessPage extends JFrame {

    private JTextField txtAdminId;
    private String operation;

    public AdminAccessPage(String operation) {
        this.operation = operation;

        setTitle("🔐 Admin Access Required");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Enter Admin ID to Continue", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        txtAdminId = new JTextField();
        txtAdminId.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JButton btnVerify = new JButton("✅ Verify");

        panel.add(txtAdminId);
        panel.add(btnVerify);
        add(panel, BorderLayout.CENTER);

        btnVerify.addActionListener(e -> verifyAdmin());
        setVisible(true);
    }

    private void verifyAdmin() {
        String adminId = txtAdminId.getText().trim();
        if (adminId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Admin ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM admins WHERE id=?")) {
            pst.setString(1, adminId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "✅ Access Granted!");
                openOperationPage();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid Admin ID!", "Access Denied", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    private void openOperationPage() {
        switch (operation) {
            // Student
            case "AddStudent": new AddStudentPage(); break;
            case "UpdateStudent": new UpdateStudentPage(); break;
            case "DeleteStudent": new DeleteStudentPage(); break;

            // Admin
            case "AddAdmin": new AddAdminPage(); break;
            case "ShowAdmins": new ShowAdminsPage(); break;
            case "AdminOperations": new AdminOperationPage(); break;

            // Course
            case "AddCourse": new AddCoursePage(); break;
            case "UpdateCourse": new UpdateCoursePage(); break;
            case "DeleteCourse": new DeleteCoursePage(); break;

            // Attendance
            case "MarkAttendance": new AttendanceMarkPage(); break;
            case "UpdateAttendance": new UpdateAttendancePage(); break;
            case "DeleteAttendance": new DeleteAttendancePage(); break;

            // Result
            case "AddResult": new AddResultPage(); break;
            case "UpdateResult": new UpdateResultPage(); break;
            case "DeleteResult": new DeleteResultPage(); break;

            // Three-dot menu
            case "CourseManagement": new CourseManagementPage(); break;
            case "AttendanceManagement": new AttendancePage(); break;
            case "ResultManagement": new ResultPage(); break;

            default:
                JOptionPane.showMessageDialog(this, "⚠️ Unknown Operation: " + operation);
        }
    }
}
