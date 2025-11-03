package com.student.app;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AdminOperationPage extends JFrame {

    public AdminOperationPage() {
        setTitle("🛠 Admin Operations");
        setSize(600, 380); // 🔹 Slightly bigger window
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== Main Panel =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 250, 255));

        // ===== Title =====
        JLabel title = new JLabel("Manage Admins", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0, 102, 204));
        title.setBorder(new EmptyBorder(25, 10, 20, 10));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== Card Panel =====
        JPanel cardPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 30));
        cardPanel.setBackground(new Color(245, 250, 255));

        // 🔹 Update Admin Card
        JPanel updateCard = createCard(
            "✏️ Update Admin",
            new Color(60, 179, 113),
            "/icons/update_icon.png"
        );
        updateCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new UpdateAdminPage();
            }
        });

        // 🔹 Delete Admin Card
        JPanel deleteCard = createCard(
            "🗑 Delete Admin",
            new Color(220, 20, 60),
            "/icons/delete_icon.png"
        );
        deleteCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new DeleteAdminPage();
            }
        });

        cardPanel.add(updateCard);
        cardPanel.add(deleteCard);

        mainPanel.add(cardPanel, BorderLayout.CENTER);
        add(mainPanel);
        setVisible(true);
    }

    // ===== Card Creator =====
    private JPanel createCard(String text, Color color, String iconPath) {
        JPanel card = new RoundedPanel(25, color); // 🔹 Rounded corners
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setPreferredSize(new Dimension(200, 200)); // 🔹 Slightly bigger cards

        JLabel iconLabel = new JLabel("", SwingConstants.CENTER);
        ImageIcon icon = loadIcon(iconPath, 70, 70);
        if (icon != null) {
            iconLabel.setIcon(icon);
        } else {
            iconLabel.setText("🎯");
            iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        }
        iconLabel.setBorder(new EmptyBorder(0, 0, 10, 0));

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(Color.WHITE);

        card.add(iconLabel, BorderLayout.CENTER);
        card.add(label, BorderLayout.SOUTH);

        // 🔹 Hover effect
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                card.setBackground(color.darker());
                card.repaint();
            }

            public void mouseExited(MouseEvent evt) {
                card.setBackground(color);
                card.repaint();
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

    // ===== RoundedPanel Class =====
    class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private Color backgroundColor;

        public RoundedPanel(int radius, Color bg) {
            super();
            cornerRadius = radius;
            backgroundColor = bg;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AdminOperationPage::new);
    }
}
