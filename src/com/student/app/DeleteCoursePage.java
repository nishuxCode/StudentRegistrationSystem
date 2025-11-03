package com.student.app;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteCoursePage extends JFrame {
    private JTextField txtCourseCode, txtCourseName;
    private JButton btnDelete;

    public DeleteCoursePage() {
        setTitle("🗑️ Delete Course");
        setSize(450,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Course Code:"));
        txtCourseCode = new JTextField();
        add(txtCourseCode);

        add(new JLabel("Course Name:"));
        txtCourseName = new JTextField();
        add(txtCourseName);

        btnDelete = new JButton("Delete Course");
        add(new JLabel());
        add(btnDelete);

        btnDelete.addActionListener(e -> deleteCourse());
        setVisible(true);
    }

    private void deleteCourse() {
        String code = txtCourseCode.getText().trim();
        String name = txtCourseName.getText().trim();
        if(code.isEmpty() && name.isEmpty()){ 
            JOptionPane.showMessageDialog(this,"Enter code or name!"); 
            return; 
        }

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM courses WHERE code=? OR name=?")) { // corrected columns
            ps.setString(1, code); 
            ps.setString(2, name);
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this, rows>0?"✅ Course deleted":"❌ No course found");
        } catch(SQLException ex){ 
            JOptionPane.showMessageDialog(this, ex.getMessage()); 
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteCoursePage().setVisible(true));
    }
}
