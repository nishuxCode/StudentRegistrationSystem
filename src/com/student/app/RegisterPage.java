package com.student.app;

import java.awt.*;
import javax.swing.*;

public class RegisterPage extends JFrame {
    private JTextField txtName, txtEmail, txtCourse;
    private JPasswordField txtPassword;

    public RegisterPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        setTitle("Create Account - Student App");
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
        JLabel lblTitle = new JLabel("Create Account", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(0, 120, 255));
        gbcCard.gridy = 0;
        card.add(lblTitle, gbcCard);

        // ===== Form =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbcForm = new GridBagConstraints();
        gbcForm.insets = new Insets(8, 8, 8, 8);
        gbcForm.fill = GridBagConstraints.HORIZONTAL;
        gbcForm.gridx = 0; gbcForm.gridy = 0;

        // Name
        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(Color.BLACK);
        form.add(lblName, gbcForm);

        gbcForm.gridx = 1;
        txtName = new JTextField(25);
        styleTextField(txtName);
        form.add(txtName, gbcForm);

        // Email
        gbcForm.gridx = 0; gbcForm.gridy++;
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(Color.BLACK);
        form.add(lblEmail, gbcForm);

        gbcForm.gridx = 1;
        txtEmail = new JTextField(25);
        styleTextField(txtEmail);
        form.add(txtEmail, gbcForm);

        // Password
        gbcForm.gridx = 0; gbcForm.gridy++;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(Color.BLACK);
        form.add(lblPass, gbcForm);

        gbcForm.gridx = 1;
        txtPassword = new JPasswordField(25);
        styleTextField(txtPassword);
        form.add(txtPassword, gbcForm);

        // Course
        gbcForm.gridx = 0; gbcForm.gridy++;
        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setForeground(Color.BLACK);
        form.add(lblCourse, gbcForm);

        gbcForm.gridx = 1;
        txtCourse = new JTextField(25);
        styleTextField(txtCourse);
        form.add(txtCourse, gbcForm);

        gbcCard.gridy = 1;
        card.add(form, gbcCard);

        // ===== Buttons =====
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottom.setOpaque(false);

        JButton btnRegister = new RoundedButton("Register", new Color(0, 120, 255));
        JButton btnBack = new RoundedButton("Back to Login", new Color(220, 20, 60));

        bottom.add(btnRegister);
        bottom.add(btnBack);

        gbcCard.gridy = 2;
        card.add(bottom, gbcCard);

        root.add(card);
        add(root);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // ===== Actions =====
        btnRegister.addActionListener(e -> registerAction());
        btnBack.addActionListener(e -> {
            dispose();
            new LoginPage();
        });
    }

    private void registerAction() {
        try {
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String pass = new String(txtPassword.getPassword());
            String course = txtCourse.getText().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Please fill required fields");
                return;
            }

            UserDao dao = new UserDao();
            if (dao.registerUser(name, email, pass, course)) {
                JOptionPane.showMessageDialog(this, "✅ Account Created Successfully! Please login.");
                dispose();
                new LoginPage();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Registration Failed!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error during registration: " + ex.getMessage());
        }
    }

    // ===== TextField Styling =====
    private void styleTextField(JTextField field) {
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 8, 10, 8) // height bada diya
        ));
    }

    // ===== RoundedButton =====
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
        SwingUtilities.invokeLater(RegisterPage::new);
    }
}
