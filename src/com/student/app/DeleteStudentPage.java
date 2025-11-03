package com.student.app;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class DeleteStudentPage extends JFrame {

    private JTextField txtId;
    private JButton btnDelete, btnClear;

    public DeleteStudentPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}

        setTitle("Delete Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(null);

        // ===== Root Panel (Light overall background) =====
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(245, 245, 245)); // Light gray background

        // ===== Card Panel (Student-friendly soft color) =====
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(173, 216, 230)); // Soft light blue for student theme
        card.setBorder(new CompoundBorder(
                new EmptyBorder(25, 35, 25, 35),
                new LineBorder(new Color(160, 200, 220), 1, true)
        ));
        card.setPreferredSize(new Dimension(380, 160));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Label and TextField =====
        JLabel lblId = new JLabel("Student ID:");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblId.setForeground(new Color(30, 30, 30));

        txtId = new JTextField();
        txtId.setBackground(new Color(240, 248, 255)); // slightly lighter than card
        txtId.setForeground(new Color(30, 30, 30));
        txtId.setCaretColor(new Color(30, 30, 30));
        txtId.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 230), 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        txtId.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        gbc.gridx = 0; gbc.gridy = 0;
        card.add(lblId, gbc);
        gbc.gridx = 1;
        card.add(txtId, gbc);

        // ===== Buttons =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setOpaque(false);

        btnDelete = new RoundedButton("Delete", new Color(220, 53, 69)); // Red
        btnClear = new RoundedButton("Clear", new Color(108, 117, 125));  // Gray

        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        card.add(btnPanel, gbc);

        // Add card to root panel
        root.add(card);
        add(root);

        setVisible(true);

        // ===== Button Actions =====
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());

            StudentDAO dao = new StudentDAO();
            dao.deleteStudent(id);

            JOptionPane.showMessageDialog(this, "🗑️ Student Deleted Successfully!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ ID must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtId.setText("");
    }

    // ===== RoundedButton Class =====
    class RoundedButton extends JButton {
        private Color bgColor;
        public RoundedButton(String text, Color bg) {
            super(text);
            bgColor = bg;
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
            setContentAreaFilled(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            super.paintComponent(g2);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DeleteStudentPage::new);
    }
}
