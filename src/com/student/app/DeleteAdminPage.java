package com.student.app;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DeleteAdminPage extends JFrame {

    private JTextField txtId;
    private RoundedButton btnDelete;

    public DeleteAdminPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}

        setTitle("Delete Admin");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== Root Panel =====
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(245, 245, 245));
        add(root);

        // ===== Card Panel =====
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Header =====
        JLabel lblTitle = new JLabel("Delete Admin", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(lblTitle, gbc);

        // ===== Admin ID =====
        JLabel lblId = new JLabel("Admin ID:");
        lblId.setForeground(Color.BLACK);
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.gridx = 0;
        card.add(lblId, gbc);

        txtId = new JTextField(20);
        txtId.setBackground(Color.WHITE);
        txtId.setForeground(Color.BLACK);
        txtId.setCaretColor(Color.BLACK);
        txtId.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        gbc.gridx = 1;
        card.add(txtId, gbc);

        // ===== Delete Button =====
        btnDelete = new RoundedButton("Delete", new Color(220, 53, 69));
        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        card.add(btnDelete, gbc);

        root.add(card);

        // ===== Button Action =====
        btnDelete.addActionListener(e -> deleteAdmin());

        setVisible(true);
    }

    // ===== Delete Action =====
    private void deleteAdmin() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            AdminDAO dao = new AdminDAO();
            dao.deleteAdmin(id);
            JOptionPane.showMessageDialog(this, "🗑️ Admin Deleted Successfully!");
            txtId.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ ID must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    // ===== Rounded Button =====
    class RoundedButton extends JButton {
        private final Color baseColor, hoverColor;
        private Color currentColor;

        public RoundedButton(String text, Color color) {
            super(text);
            baseColor = color;
            hoverColor = color.brighter();
            currentColor = baseColor;

            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
            setContentAreaFilled(false);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    currentColor = hoverColor;
                    repaint();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    currentColor = baseColor;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(currentColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() + fm.getAscent()) / 2 - 2;
            g2.setColor(getForeground());
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    // ===== Main =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DeleteAdminPage::new);
    }
}
