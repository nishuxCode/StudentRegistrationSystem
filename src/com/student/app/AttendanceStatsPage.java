package com.student.app;

import java.awt.*;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AttendanceStatsPage extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private boolean darkMode = true;

    public AttendanceStatsPage() {
        setTitle("📊 Attendance Statistics");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        JLabel title = new JLabel("📊 Attendance Report", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== Table =====
        String[] columns = {"ID", "Name", "Course", "Status"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // disable editing
            }
        };
        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 17));
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 191, 255), 1, true));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ===== Top panel for date picker =====
        JPanel topPanel = new JPanel();
        topPanel.setBackground(darkMode ? new Color(25, 25, 25) : Color.WHITE);

        topPanel.add(new JLabel("Select Date:"));
        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
        topPanel.add(dateSpinner);

        JButton btnLoad = new JButton("Load Attendance");
        btnLoad.addActionListener(e -> loadAttendance((Date) dateSpinner.getValue()));
        topPanel.add(btnLoad);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ===== Back button =====
        JButton btnBack = new JButton("⬅️ Back");
        btnBack.addActionListener(e -> dispose());
        topPanel.add(btnBack);

        applyTheme(mainPanel, title);
        setVisible(true);
    }

    private void loadAttendance(Date date) {
        try {
            AttendanceDAO dao = new AttendanceDAO();
            List<Map<String, Object>> dataList = dao.getAttendanceByDate(date);
            model.setRowCount(0); // clear old data
            int presentCount = 0;
            for (Map<String, Object> row : dataList) {
                boolean present = (Boolean) row.get("present");
                if (present) presentCount++;
                model.addRow(new Object[]{
                    row.get("id"),
                    row.get("name"),
                    row.get("course"),
                    present ? "Present" : "Absent"
                });
            }

            int total = dataList.size();
            int absentCount = total - presentCount;
            JOptionPane.showMessageDialog(this,
                    "Total: " + total + " | ✅ Present: " + presentCount + " | ❌ Absent: " + absentCount);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading attendance: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void applyTheme(JPanel mainPanel, JLabel title) {
        mainPanel.setBackground(darkMode ? new Color(25, 25, 25) : new Color(245, 245, 245));
        title.setForeground(darkMode ? new Color(0, 191, 255) : new Color(0, 102, 204));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AttendanceStatsPage::new);
    }
}
