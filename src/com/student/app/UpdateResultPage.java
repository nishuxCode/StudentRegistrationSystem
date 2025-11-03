package com.student.app;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;

public class UpdateResultPage extends JFrame {
    private JComboBox<String> comboResults;
    private JTextField txtMarks, txtGrade;
    private JButton btnUpdate;
    private int selectedResultId = -1;

    public UpdateResultPage() {
        setTitle("✏️ Update Result");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        initUI();

        // ✅ Important: Make it visible even when called from AdminAccessPage
        setVisible(true);
    }

    private void initUI() {
        // Card panel with gradient background
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(187, 222, 251), 0, getHeight(), new Color(100, 181, 246));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: ComboBox
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblSelect = new JLabel("Select Result:");
        lblSelect.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblSelect.setForeground(Color.WHITE);
        card.add(lblSelect, gbc);

        gbc.gridx = 1;
        comboResults = new JComboBox<>();
        styleTextField(comboResults);
        card.add(comboResults, gbc);

        // Row 1: Marks
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblMarks = new JLabel("New Marks:");
        lblMarks.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblMarks.setForeground(Color.WHITE);
        card.add(lblMarks, gbc);

        gbc.gridx = 1;
        txtMarks = new JTextField();
        styleTextField(txtMarks);
        card.add(txtMarks, gbc);

        // Row 2: Grade
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblGrade = new JLabel("New Grade:");
        lblGrade.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblGrade.setForeground(Color.WHITE);
        card.add(lblGrade, gbc);

        gbc.gridx = 1;
        txtGrade = new JTextField();
        styleTextField(txtGrade);
        card.add(txtGrade, gbc);

        // Row 3: Update Button
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        btnUpdate = new JButton("💾 Update Result");
        styleButton(btnUpdate, new Color(30, 136, 229));
        card.add(btnUpdate, gbc);

        add(card, BorderLayout.CENTER);

        // Actions
        btnUpdate.addActionListener(e -> updateResult());
        comboResults.addActionListener(e -> loadSelectedResult());

        loadResultList();
    }

    private void styleTextField(JComponent comp) {
        comp.setFont(new Font("SansSerif", Font.PLAIN, 14));
        comp.setBorder(new CompoundBorder(new LineBorder(Color.WHITE, 2), new EmptyBorder(5,5,5,5)));
        if (comp instanceof JTextField) ((JTextField) comp).setBackground(Color.WHITE);
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFocusPainted(false);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Load all results into ComboBox
    private void loadResultList() {
        comboResults.removeAllItems();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, student_id, subject FROM results")) {

            while (rs.next()) {
                comboResults.addItem(rs.getInt("id") + " - Student: " +
                        rs.getString("student_id") + " (" + rs.getString("subject") + ")");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading results: " + ex.getMessage());
        }
    }

    // Load selected result details
    private void loadSelectedResult() {
        if (comboResults.getSelectedItem() == null) return;
        String selected = comboResults.getSelectedItem().toString();
        selectedResultId = Integer.parseInt(selected.split(" - ")[0]);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT marks, grade FROM results WHERE id = ?")) {
            ps.setInt(1, selectedResultId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtMarks.setText(String.valueOf(rs.getInt("marks")));
                txtGrade.setText(rs.getString("grade"));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading result: " + ex.getMessage());
        }
    }

    // Update result in DB
    private void updateResult() {
        if (selectedResultId == -1) {
            JOptionPane.showMessageDialog(this, "⚠️ Please select a result first!");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE results SET marks = ?, grade = ? WHERE id = ?")) {

            ps.setInt(1, Integer.parseInt(txtMarks.getText()));
            ps.setString(2, txtGrade.getText());
            ps.setInt(3, selectedResultId);

            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this,
                    rows > 0 ? "✅ Result updated successfully!" : "⚠️ Update failed! (No record found)");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateResultPage().setVisible(true));
    }
}
