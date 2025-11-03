package com.student.app;

import java.awt.*;
import java.io.File;
import java.net.URL;
import javax.swing.*;

public class ForgotPasswordPage extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtNewPassword;

    public ForgotPasswordPage() {
        setTitle("Forgot Password - Student App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // ===== Root Panel =====
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Color.WHITE);

        // ===== Card Panel =====
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(245, 245, 245)); // light gray card
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbcCard = new GridBagConstraints();
        gbcCard.gridx = 0; gbcCard.gridy = 0;
        gbcCard.fill = GridBagConstraints.HORIZONTAL;
        gbcCard.insets = new Insets(10, 10, 10, 10);

        // ===== Title =====
        JLabel lblTitle = new JLabel("Reset Password", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(0, 120, 255));
        gbcCard.gridy = 0;
        card.add(lblTitle, gbcCard);

        // ===== Logo =====
        JLabel logoLabel = createLogoLabel();
        logoLabel.setPreferredSize(new Dimension(80, 80));
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbcCard.gridy = 1;
        card.add(logoLabel, gbcCard);

        // ===== Form =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(12, 10, 12, 10);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;
        gbcForm.gridx = 0; gbcForm.gridy = 0;

        // Email
        txtEmail = createTextField("Enter your email");
        txtEmail.setPreferredSize(new Dimension(250, 40));
        form.add(txtEmail, gbcForm);

        // New Password
        gbcForm.gridy++;
        txtNewPassword = createPasswordField("Enter new password");
        txtNewPassword.setPreferredSize(new Dimension(250, 40));
        form.add(txtNewPassword, gbcForm);

        gbcCard.gridy = 2;
        card.add(form, gbcCard);

        // ===== Buttons =====
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottom.setOpaque(false);

        JButton btnReset = new RoundedButton("Reset", new Color(0, 120, 255));
        JButton btnBack = new RoundedButton("Back", new Color(220, 20, 60));

        bottom.add(btnReset);
        bottom.add(btnBack);

        gbcCard.gridy = 3;
        card.add(bottom, gbcCard);

        root.add(card);
        add(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // ===== Actions =====
        btnReset.addActionListener(e -> {
            try {
                String email = txtEmail.getText().trim().toLowerCase();
                String pass = new String(txtNewPassword.getPassword()).trim();

                if (email.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "⚠️ All fields are required!");
                    return;
                }

                UserDao dao = new UserDao();
                if (dao.resetPassword(email, pass)) {   // real database update
                    JOptionPane.showMessageDialog(this, "✅ Password reset successful!");
                    dispose();
                    new LoginPage();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Password reset failed! Email not found.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> {
            dispose();
            new LoginPage();
        });
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField(20);
        field.setBackground(Color.WHITE);
        field.setForeground(Color.GRAY);
        field.setCaretColor(Color.BLACK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 8, 10, 8)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setText(placeholder);

        // Placeholder logic
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                }
            }
        });
        return field;
    }

    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField(20);
        field.setBackground(Color.WHITE);
        field.setForeground(Color.GRAY);
        field.setCaretColor(Color.BLACK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 8, 10, 8)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setEchoChar((char)0);
        field.setText(placeholder);

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•');
                }
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                if (String.valueOf(field.getPassword()).isEmpty()) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                    field.setEchoChar((char)0);
                }
            }
        });
        return field;
    }

    private JLabel createLogoLabel() {
        try {
            File f = new File("logo.png");
            ImageIcon icon = null;
            if (f.exists()) icon = new ImageIcon("logo.png");
            else {
                URL url = ForgotPasswordPage.class.getResource("/logo.png");
                if (url != null) icon = new ImageIcon(url);
            }
            if (icon != null) {
                Image img = icon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
                return new JLabel(new ImageIcon(img), SwingConstants.CENTER);
            }
        } catch (Exception ignored) {}
        JLabel fallback = new JLabel("🔑", SwingConstants.CENTER);
        fallback.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        return fallback;
    }

    // ===== Rounded Button =====
    private static class RoundedButton extends JButton {
        private final Color bgColor;
        public RoundedButton(String text, Color bgColor) {
            super(text);
            this.bgColor = bgColor;
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setFont(new Font("Segoe UI", Font.BOLD, 16));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() + fm.getAscent()) / 2 - 2;
            g2.setColor(getForeground());
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ForgotPasswordPage::new);
    }
}
