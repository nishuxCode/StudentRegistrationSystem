package com.student.app;

import java.awt.*;
import java.io.File;
import java.net.URL;
import javax.swing.*;

public class LoginPage extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtPassword;

    public LoginPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        setTitle("Login - Student App");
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
        JLabel lblTitle = new JLabel("Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(0, 120, 255));
        gbcCard.gridy = 0;
        card.add(lblTitle, gbcCard);

        // ===== Logo =====
        JLabel logoLabel = createLogoLabel();
        logoLabel.setPreferredSize(new Dimension(80, 80));
        logoLabel.setOpaque(true);
        logoLabel.setBackground(new Color(0, 120, 215));
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoLabel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        gbcCard.gridy = 1;
        card.add(logoLabel, gbcCard);

        // ===== Form =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(8, 8, 8, 8);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;
        gbcForm.gridx = 0; gbcForm.gridy = 0;

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblEmail.setForeground(Color.BLACK);
        form.add(lblEmail, gbcForm);

        gbcForm.gridy++;
        // ===== Email Field =====
        txtEmail = new JTextField(25);
        txtEmail.setBackground(Color.WHITE);
        txtEmail.setForeground(Color.BLACK);
        txtEmail.setCaretColor(Color.BLACK);
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 8, 10, 8) // height bada diya
        ));
        form.add(txtEmail, gbcForm);

        gbcForm.gridy++;
        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPass.setForeground(Color.BLACK);
        form.add(lblPass, gbcForm);

        gbcForm.gridy++;
        // ===== Password Field =====
        txtPassword = new JPasswordField(25);
        txtPassword.setBackground(Color.WHITE);
        txtPassword.setForeground(Color.BLACK);
        txtPassword.setCaretColor(Color.BLACK);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 8, 10, 8) // height bada diya
        ));
        form.add(txtPassword, gbcForm);

        gbcCard.gridy = 2;
        card.add(form, gbcCard);

        // ===== Buttons =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setOpaque(false);
        JButton btnLogin = new RoundedButton("Login", new Color(0, 120, 255));
        JButton btnCancel = new RoundedButton("Cancel", new Color(220, 20, 60));
        btnPanel.add(btnLogin);
        btnPanel.add(btnCancel);

        gbcCard.gridy = 3;
        card.add(btnPanel, gbcCard);

        // ===== Links =====
        JPanel links = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        links.setOpaque(false);
        JButton btnRegister = linkButton("Create Account");
        JButton btnForgot = linkButton("Forgot Password?");
        links.add(btnRegister);
        links.add(btnForgot);

        gbcCard.gridy = 4;
        card.add(links, gbcCard);

        root.add(card);
        add(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // ===== Actions =====
        btnLogin.addActionListener(e -> loginAction());
        btnCancel.addActionListener(e -> dispose());
        btnRegister.addActionListener(e -> { dispose(); new RegisterPage(); });
        btnForgot.addActionListener(e -> { dispose(); new ForgotPasswordPage(); });
    }

    private void loginAction() {
        try {
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword());
            UserDao dao = new UserDao();
            if (dao.validateLogin(email, password)) {
                JOptionPane.showMessageDialog(this, "✅ Login successful!");
                dispose();
                new Dashboard();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid email or password!");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error during login: " + ex.getMessage());
        }
    }

    private JLabel createLogoLabel() {
        try {
            File f = new File("logo.png");
            ImageIcon icon = null;
            if (f.exists()) icon = new ImageIcon("logo.png");
            else {
                URL url = LoginPage.class.getResource("/logo.png");
                if (url != null) icon = new ImageIcon(url);
            }
            if (icon != null) {
                Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                return new JLabel(new ImageIcon(img), SwingConstants.CENTER);
            }
        } catch (Exception ignored) {}
        JLabel fallback = new JLabel("👤", SwingConstants.CENTER);
        fallback.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        return fallback;
    }

    private JButton linkButton(String text) {
        JButton b = new JButton(text);
        b.setForeground(new Color(0, 120, 255));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    class RoundedButton extends JButton {
        private final Color bgColor;
        public RoundedButton(String text, Color bg) {
            super(text);
            this.bgColor = bg;
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0, 0, 0, 60));
            g2.fillRoundRect(3, 3, getWidth() - 3, getHeight() - 3, 20, 20);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 20, 20);
            super.paintComponent(g2);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
