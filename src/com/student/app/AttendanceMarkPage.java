package com.student.app;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AttendanceMarkPage extends JFrame {

    public AttendanceMarkPage() {
        setTitle("Mark Attendance");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== Columns =====
        String[] columns = {"S.No", "ID", "Name", "Course", "Present"};

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) return Boolean.class; // checkbox column
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Only checkbox editable
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // ===== Fetch students from DB =====
        try {
            StudentDAO dao = new StudentDAO();
            List<String> students = dao.getAllStudents();
            int serial = 1;
            for (String s : students) {
                String[] parts = s.split(" - ");
                if (parts.length >= 3) { // ID, Name, Course
                    model.addRow(new Object[]{
                        serial++,      // S.No
                        parts[0],      // ID
                        parts[1],      // Name
                        parts[2],      // Course
                        false          // Present checkbox default
                    });
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching students: " + e.getMessage());
            e.printStackTrace();
        }

        // ===== Save Button =====
        JButton btnSave = new JButton("Save Attendance");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setBackground(new Color(0, 191, 255));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(e -> {
            try {
                AttendanceDAO dao = new AttendanceDAO();
                for (int i = 0; i < model.getRowCount(); i++) {
                    String studentId = model.getValueAt(i, 1).toString();
                    String name = model.getValueAt(i, 2).toString();
                    String course = model.getValueAt(i, 3).toString();
                    boolean present = (Boolean) model.getValueAt(i, 4);

                    dao.saveAttendance(studentId, name, course, present);
                }
                JOptionPane.showMessageDialog(this, "✅ Attendance saved successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving attendance: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // ===== Layout =====
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnSave, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AttendanceMarkPage::new);
    }
}
