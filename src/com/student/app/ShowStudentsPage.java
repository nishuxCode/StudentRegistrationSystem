package com.student.app;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class ShowStudentsPage extends JFrame {

    public ShowStudentsPage() {
        setTitle("📚 All Students");
        setSize(950, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== Table columns (S.No added) =====
        String[] columns = {"S.No", "ID", "Name", "Course", "Email"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        // ===== Table Styling =====
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.setGridColor(new Color(200, 200, 200));
        table.setSelectionBackground(new Color(0, 153, 255));
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);

        // ===== Header styling =====
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setBackground(new Color(173, 216, 230));

        // ===== Zebra row colors =====
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(new Color(0, 153, 255));
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : new Color(235, 235, 235));
                    c.setForeground(new Color(0, 51, 102));
                }
                return c;
            }
        });

        // ===== Fetch students =====
        try {
            StudentDAO dao = new StudentDAO();
            List<String> students = dao.getAllStudents();
            if (students.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No students found!", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                int serial = 1; // 🔹 Serial number counter
                for (String s : students) {
                    String[] parts = s.split(" - ");
                    if (parts.length >= 4) {
                        model.addRow(new Object[]{
                            serial++,      // S.No
                            parts[0],      // ID
                            parts[1],      // Name
                            parts[2],      // Course
                            parts[3]       // Email
                        });
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching students: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // ===== ScrollPane =====
        JScrollPane scrollPane = new JScrollPane(table);

        // ===== Top Title =====
        JLabel title = new JLabel("All Students", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 204));
        title.setIcon(createIcon("/icons/student_icon.png"));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ===== Main Panel =====
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(220, 220, 220));
        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    // ===== Helper: Load icon safely =====
    private ImageIcon createIcon(String path) {
        try {
            java.net.URL url = getClass().getResource(path);
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShowStudentsPage::new);
    }
}
