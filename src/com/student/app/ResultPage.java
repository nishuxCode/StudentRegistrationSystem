package com.student.app;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class ResultPage extends JFrame {

    private JPanel mainPanel;
    private JLabel title;

    public ResultPage() {
        setTitle("🏆 Result Management");
        setSize(800, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

        title = new JLabel("🏆 Result Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(30, 144, 255));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        centerPanel.setOpaque(false);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        Color[] cardColors = {
            new Color(135, 206, 250),
            new Color(144, 238, 144),
            new Color(255, 182, 193),
            new Color(255, 222, 173)
        };

        String[] cardTexts = {
            "➕ Add Result",
            "📊 View Result",
            "✏️ Update Result",
            "🗑️ Delete Result"
        };

        for (int i = 0; i < cardTexts.length; i++) {
            // ✅ Add ID check only for Add/Update/Delete, View opens directly
            boolean requiresAdmin = cardTexts[i].equals("➕ Add Result") ||
                                    cardTexts[i].equals("✏️ Update Result") ||
                                    cardTexts[i].equals("🗑️ Delete Result");

            centerPanel.add(createCard(cardTexts[i], cardColors[i], requiresAdmin));
        }

        JButton btnBack = createRoundedButton("⬅️ Back to Dashboard", new Color(0, 153, 76));
        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.add(btnBack);
        mainPanel.add(backPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createCard(String text, Color baseColor, boolean requiresAdmin) {
        JPanel card = new JPanel() {
            private Color bgColor = baseColor;

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }

            @Override
            public void setBackground(Color bg) {
                this.bgColor = bg;
                repaint();
            }
        };

        card.setPreferredSize(new Dimension(160, 120));
        card.setLayout(new GridBagLayout());
        card.setOpaque(false);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(Color.DARK_GRAY);
        card.add(label);

        card.addMouseListener(new MouseAdapter() {
            Color original = baseColor;

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                card.setBackground(original.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(original);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (requiresAdmin) {
                    // ✅ Open AdminAccessPage for ID check
                    new AdminAccessPage(text.replaceAll("[^a-zA-Z]", ""));
                } else {
                    // Direct open for View
                    switch (text) {
                        case "📊 View Result":
                            new ViewResultPage().setVisible(true);
                            break;
                    }
                }
            }
        });

        return card;
    }

    private JButton createRoundedButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? bgColor.darker() : bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> {
            dispose();
            new Dashboard();
        });
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ResultPage::new);
    }
}
