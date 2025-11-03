package com.student.app;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class CourseManagementPage extends JFrame {

    private JPanel mainPanel;
    private JLabel title;

    public CourseManagementPage() {
        setTitle("📘 Course Management");
        setSize(800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

        title = new JLabel("📘 Course Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(30, 144, 255));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 3, 30, 30));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        centerPanel.setOpaque(false);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Cards
        centerPanel.add(createCard("➕ Add Course", new Color(173, 216, 230), true));
        centerPanel.add(createCard("📄 View Courses", new Color(176, 224, 230), false));
        centerPanel.add(createCard("✏️ Update Course", new Color(135, 206, 250), true));
        centerPanel.add(createCard("🗑️ Delete Course", new Color(135, 206, 235), true));
        centerPanel.add(createCard("🔍 Search Course", new Color(176, 224, 255), false));

        // ✅ Green Rounded Back Button
        RoundedButton btnBack = new RoundedButton("⬅️ Back to Dashboard", new Color(0, 153, 76));
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnBack.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.add(btnBack);
        mainPanel.add(backPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createCard(String text, Color baseColor, boolean requiresAdmin) {
        JPanel card = new JPanel() {
            private Color currentColor = baseColor;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(currentColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            public void setBackground(Color bg) {
                this.currentColor = bg;
                repaint();
            }
        };

        card.setLayout(new GridBagLayout());
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(150, 100));

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE.darker());
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        card.add(label);

        card.addMouseListener(new MouseAdapter() {
            Color originalColor = baseColor;

            @Override
            public void mouseEntered(MouseEvent e) { card.setBackground(originalColor.darker()); }
            @Override
            public void mouseExited(MouseEvent e) { card.setBackground(originalColor); }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (requiresAdmin) {
                    new AdminAccessPage(text.replaceAll("[^a-zA-Z]", ""));
                } else {
                    switch (text) {
                        case "📄 View Courses": new ViewCoursePage().setVisible(true); break;
                        case "🔍 Search Course": new SearchCoursePage().setVisible(true); break;
                    }
                }
            }
        });

        return card;
    }

    // ===== Rounded Green Button =====
    static class RoundedButton extends JButton {
        private final Color bgColor;

        public RoundedButton(String text, Color bg) {
            super(text);
            this.bgColor = bg;
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
            setOpaque(false);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    setBackground(bgColor.darker());
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    setBackground(bgColor);
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground() != null ? getBackground() : bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CourseManagementPage::new);
    }
}
