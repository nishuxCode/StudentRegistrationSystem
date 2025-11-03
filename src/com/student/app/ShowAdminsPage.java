package com.student.app;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class ShowAdminsPage extends JFrame {

    public ShowAdminsPage() {
        setTitle("👑 All Admins");
        setSize(1000, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== Table columns =====
        String[] columns = {"S.No", "ID", "Name", "Email", "Password", "Role", "Status", "Phone", "Gender", "DOB", "Department"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        // ===== Table Styling =====
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.setGridColor(new Color(200, 200, 200));
        table.setSelectionBackground(new Color(0, 153, 255));
        table.setSelectionForeground(Color.WHITE);
        table.setFillsViewportHeight(true);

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

        // ===== Fetch Admins =====
        try {
            AdminDAO dao = new AdminDAO();
            List<String> admins = dao.getAllAdmins();

            if (admins.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No admins found!", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                int serial = 1;
                for (String a : admins) {
                    // Database row format: id,name,email,password,role,status,phone,gender,dob,department
                    String[] parts = a.split(",");

                    String id = parts.length > 0 ? parts[0].trim() : "N/A";
                    String name = parts.length > 1 ? parts[1].trim() : "N/A";
                    String email = parts.length > 2 ? parts[2].trim() : "N/A";
                    String password = parts.length > 3 ? parts[3].trim() : "N/A";
                    String role = parts.length > 4 ? parts[4].trim() : "N/A";
                    String status = parts.length > 5 ? parts[5].trim() : "N/A";
                    String phone = parts.length > 6 ? parts[6].trim() : "";
                    String gender = parts.length > 7 ? parts[7].trim() : "";
                    String dob = parts.length > 8 ? parts[8].trim() : "";
                    String dept = parts.length > 9 ? parts[9].trim() : "";

                    model.addRow(new Object[]{serial++, id, name, email, password, role, status, phone, gender, dob, dept});
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching admins: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        // ===== ScrollPane =====
        JScrollPane scrollPane = new JScrollPane(table);

        // ===== Top Title =====
        JLabel title = new JLabel("All Admins", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 204));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ===== Main Panel =====
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(220, 220, 220));
        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShowAdminsPage::new);
    }
}
