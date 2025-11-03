package com.student.app;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class UpdateStudentPage extends JFrame {

    private JTextField txtOldId, txtNewId, txtName, txtCourse, txtEmail;
    private JButton btnUpdate, btnClear;

    public UpdateStudentPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}

        setTitle("Update Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        // ===== Background Panel (Light Blue)
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(200, 230, 255));

        // ===== Shadow Card Panel =====
        JPanel card = new JPanel(new BorderLayout(20, 20)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Drop shadow
                int shadowSize = 10;
                g2.setColor(new Color(0, 0, 0, 40));
                g2.fillRoundRect(shadowSize, shadowSize, getWidth() - shadowSize * 2, getHeight() - shadowSize * 2, 30, 30);
                g2.dispose();
            }
        };
        card.setOpaque(false);

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(30, 40, 30, 40));

        // ===== Title =====
        JLabel lblTitle = new JLabel("Update Student", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(25, 90, 170));
        content.add(lblTitle, BorderLayout.NORTH);

        // ===== Form Panel =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblOldId = makeLabel("Old Student ID:");
        JLabel lblNewId = makeLabel("New Student ID:");
        JLabel lblName = makeLabel("Name:");
        JLabel lblCourse = makeLabel("Course:");
        JLabel lblEmail = makeLabel("Email:");

        txtOldId = makeTextField();
        txtNewId = makeTextField();
        txtName = makeTextField();
        txtCourse = makeTextField();
        txtEmail = makeTextField();

        gbc.gridx = 0; gbc.gridy = 0; form.add(lblOldId, gbc);
        gbc.gridx = 1; form.add(txtOldId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(lblNewId, gbc);
        gbc.gridx = 1; form.add(txtNewId, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(lblName, gbc);
        gbc.gridx = 1; form.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(lblCourse, gbc);
        gbc.gridx = 1; form.add(txtCourse, gbc);

        gbc.gridx = 0; gbc.gridy = 4; form.add(lblEmail, gbc);
        gbc.gridx = 1; form.add(txtEmail, gbc);

        content.add(form, BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.setOpaque(false);

        btnUpdate = new RoundedButton("Update", new Color(0, 150, 90));
        btnClear = new RoundedButton("Clear", new Color(230, 70, 70));

        btnPanel.add(btnUpdate);
        btnPanel.add(btnClear);
        content.add(btnPanel, BorderLayout.SOUTH);

        card.add(content);
        background.add(card);
        add(background);
        setVisible(true);

        // ===== Button Actions =====
        btnUpdate.addActionListener(e -> updateStudent());
        btnClear.addActionListener(e -> clearFields());
    }

    // ===== Helper: Label Styling =====
    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(50, 50, 50));
        return lbl;
    }

    // ===== Helper: TextField Styling =====
    private JTextField makeTextField() {
        JTextField tf = new JTextField(20);
        tf.setBackground(Color.WHITE);
        tf.setForeground(Color.DARK_GRAY);
        tf.setCaretColor(Color.BLACK);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(150, 180, 255), 1, true),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        return tf;
    }

    // ===== Update Action =====
private void updateStudent() {
    try {
        int oldId = Integer.parseInt(txtOldId.getText().trim());
        int newId = Integer.parseInt(txtNewId.getText().trim());
        String name = txtName.getText().trim();
        String course = txtCourse.getText().trim();
        String email = txtEmail.getText().trim();

        if (name.isEmpty() || course.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!");
            return;
        }

        StudentDAO dao = new StudentDAO();

        // Agar ID change kar rahe ho
        if (oldId != newId) {
            dao.updateStudentWithId(oldId, newId, name, course, email);
        } else {
            dao.updateStudent(oldId, name, course, email);
        }

        JOptionPane.showMessageDialog(this, "✅ Student Updated Successfully!");

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "❌ ID must be a number!");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        ex.printStackTrace();
    }
}


    // ===== Clear Action =====
    private void clearFields() {
        txtOldId.setText("");
        txtNewId.setText("");
        txtName.setText("");
        txtCourse.setText("");
        txtEmail.setText("");
    }

    // ===== Rounded Button Class =====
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

            // Button shadow
            g2.setColor(new Color(0, 0, 0, 60));
            g2.fillRoundRect(3, 3, getWidth() - 3, getHeight() - 3, 25, 25);

            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 25, 25);

            super.paintComponent(g2);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UpdateStudentPage::new);
    }
}
