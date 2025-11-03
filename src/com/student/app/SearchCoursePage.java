package com.student.app;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SearchCoursePage extends JFrame {
    private JTextField txtSearch;
    private JButton btnSearch;
    private JTable table;

    public SearchCoursePage() {
        setTitle("🔍 Search Course");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 Top Panel
        JPanel top = new JPanel();
        top.setBackground(new Color(197, 202, 233));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtSearch = new JTextField(25);
        btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(63, 81, 181));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));

        top.add(new JLabel("Course Code / Name: "));
        top.add(txtSearch);
        top.add(btnSearch);
        add(top, BorderLayout.NORTH);

        // 🔹 Table
        table = new JTable();
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔹 Button Action
        btnSearch.addActionListener(e -> searchCourse());

        setVisible(true);
    }

    // 🔍 Search course in DB
    private void searchCourse() {
        String key = txtSearch.getText().trim();

        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter a course name or code!");
            return;
        }

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Course Code");
        model.addColumn("Course Name");
        model.addColumn("Duration");
        model.addColumn("Instructor");

        String query = "SELECT id, code, name, duration, instructor FROM courses " +
                       "WHERE LOWER(code) LIKE ? OR LOWER(name) LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            // 🔹 Add parameters (convert to lowercase)
            ps.setString(1, "%" + key.toLowerCase() + "%");
            ps.setString(2, "%" + key.toLowerCase() + "%");

            ResultSet rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getString("duration"),
                        rs.getString("instructor")
                });
                found = true;
            }

            table.setModel(model);

            if (!found) {
                JOptionPane.showMessageDialog(this, "❌ No course found for: " + key);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ SQL Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SearchCoursePage::new);
    }
}
