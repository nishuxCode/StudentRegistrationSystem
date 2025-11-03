package com.student.app;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AttendancePage extends JFrame {

    private JPanel mainPanel;
    private JLabel title;

    public AttendancePage() {
        setTitle("📅 Attendance Management");
        setSize(900, 700);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        add(mainPanel);

        title = new JLabel("📅 Attendance Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setBorder(new EmptyBorder(20, 0, 30, 0));
        title.setForeground(new Color(30, 144, 255));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 50, 50));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(new EmptyBorder(60, 100, 60, 100));
        mainPanel.add(gridPanel, BorderLayout.CENTER);

        // Cards
        gridPanel.add(createCard("🖋️ Mark Attendance", new Color(135, 206, 250), true));
        gridPanel.add(createCard("📋 View Attendance", new Color(144, 238, 144), false));
        gridPanel.add(createCard("✏️ Update Attendance", new Color(255, 182, 193), true));
        gridPanel.add(createCard("🗑️ Delete Record", new Color(255, 222, 173), true)); // ✅ Fixed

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
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            public void setBackground(Color bg) {
                this.currentColor = bg;
                repaint();
            }
        };

        card.setLayout(new BorderLayout());
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(230, 200));

        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(Color.WHITE.darker());
        card.add(label, BorderLayout.CENTER);

        card.addMouseListener(new MouseAdapter() {
            Color originalColor = baseColor;

            @Override
            public void mouseEntered(MouseEvent e) { 
                card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
                card.setBackground(originalColor.brighter()); 
            }

            @Override
            public void mouseExited(MouseEvent e) { 
                card.setBackground(originalColor); 
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (requiresAdmin) {
                    switch (text) {
                        case "🖋️ Mark Attendance": new AdminAccessPage("MarkAttendance"); break;
                        case "✏️ Update Attendance": new AdminAccessPage("UpdateAttendance"); break;
                        case "🗑️ Delete Record": new AdminAccessPage("DeleteAttendance"); break; // ✅ Fixed
                    }
                } else {
                    switch (text) {
                        case "📋 View Attendance": new AttendanceStatsPage().setVisible(true); break;
                    }
                }
            }
        });

        return card;
    }

    static class RoundedButton extends JButton {
        private final Color bgColor;
        public RoundedButton(String text, Color bg) {
            super(text); 
            bgColor = bg; 
            setForeground(Color.WHITE); 
            setFocusPainted(false); 
            setCursor(new Cursor(Cursor.HAND_CURSOR)); 
            setContentAreaFilled(false); 
            setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25)); 
            setOpaque(false);
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { setBackground(bgColor.darker()); repaint(); }
                @Override public void mouseExited(MouseEvent e) { setBackground(bgColor); repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground() != null ? getBackground() : bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            g2.dispose(); 
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) { 
        SwingUtilities.invokeLater(AttendancePage::new); 
    }
}
