package com.student.app;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class StudentOperationPage extends JFrame {

    public StudentOperationPage() {
        setTitle("🎓 Student Operations");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== Main Panel =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(230, 242, 255)); // light blue shade

        // ===== Title =====
        JLabel title = new JLabel("Manage Students", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(25, 90, 170));
        title.setBorder(new EmptyBorder(25, 10, 30, 10));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== Card Container =====
        JPanel cardContainer = new JPanel(new GridLayout(1, 2, 40, 0));
        cardContainer.setBackground(new Color(230, 242, 255));
        cardContainer.setBorder(new EmptyBorder(30, 60, 40, 60));

        // ✅ Update Student Card (requires Admin Access)
        JPanel updateCard = createFancyCard(
                "✏️ Update Student",
                new Color(72, 201, 176),
                "/icons/update_icon.png",
                e -> openAdminAccess("UpdateStudent")
        );

        // ✅ Delete Student Card (requires Admin Access)
        JPanel deleteCard = createFancyCard(
                "🗑 Delete Student",
                new Color(255, 99, 71),
                "/icons/delete_icon.png",
                e -> openAdminAccess("DeleteStudent")
        );

        cardContainer.add(updateCard);
        cardContainer.add(deleteCard);

        mainPanel.add(cardContainer, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    // ===== Fancy Card Design =====
    private JPanel createFancyCard(String text, Color color, String iconPath, ActionListener action) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Shadow
                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(6, 6, getWidth() - 12, getHeight() - 12, 35, 35);

                // Main background
                g2.setColor(color);
                g2.fillRoundRect(0, 0, getWidth() - 12, getHeight() - 12, 35, 35);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout(0, 8));
        card.setPreferredSize(new Dimension(220, 220));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ===== Icon =====
        JLabel iconLabel = new JLabel();
        ImageIcon icon = loadIcon(iconPath, 70, 70);
        if (icon != null) {
            iconLabel.setIcon(icon);
        } else {
            iconLabel.setText("🎯");
            iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 35));
        }
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // ===== Text =====
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(Color.WHITE);

        card.add(iconLabel, BorderLayout.CENTER);
        card.add(label, BorderLayout.SOUTH);

        // ===== Hover Animation =====
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                card.setBackground(color.darker());
                card.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 80), 2));
                card.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(color);
                card.setBorder(new EmptyBorder(20, 20, 20, 20));
                card.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                action.actionPerformed(null);
            }
        });

        return card;
    }

    // ===== Icon Loader =====
    private ImageIcon loadIcon(String path, int w, int h) {
        try {
            java.net.URL url = getClass().getResource(path);
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}
        return null;
    }

    // ===== Open Admin Access Page =====
    private void openAdminAccess(String operation) {
        AdminAccessPage admin = new AdminAccessPage(operation);
        admin.setVisible(true);

        // Listen for window close to check if authenticated
        admin.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // No need for isAuthenticated method, openOperationPage() in AdminAccessPage handles actual navigation
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentOperationPage::new);
    }
}
