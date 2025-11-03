package com.student.app;

import javax.swing.*;
import java.awt.*;

public class StudentManagementPage extends JFrame {

    public StudentManagementPage() {
        setTitle("Student Management Enhancements");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Student Management Enhancements", JLabel.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // Example: Add buttons for features
        JPanel panel = new JPanel(new GridLayout(3, 2, 20, 20));
        JButton btnSearchFilter = new JButton("Search & Filter Students");
        JButton btnBulkImport = new JButton("Bulk Import Students");
        JButton btnExport = new JButton("Export Data");

        panel.add(btnSearchFilter);
        panel.add(btnBulkImport);
        panel.add(btnExport);

        add(label, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}