package com.student.app;

import java.awt.*;
import javax.swing.*;

public class AddStudentPage extends JFrame {

    private JTextField txtId, txtName, txtCourse, txtEmail;
    private JButton btnSave, btnClear;

    public AddStudentPage() {
        try { 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch (Exception ignored) {}

        setTitle("Add Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);

        // ===== Root Panel (Light Blue background)
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(200, 230, 255)); // 🌤 Light Blue Background

        // ===== Card Panel =====
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(new Color(240, 250, 255)); // lighter inner panel
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(130, 180, 255), 2),
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        ));
        card.setPreferredSize(new Dimension(420, 380));

        // ===== Header (Icon + Title)
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        header.setOpaque(false);

        JLabel icon = new JLabel(new ImageIcon("E:\\StudentRegistrationSystem\\out\\icon\\student_add.png")); // optional
        JLabel lblTitle = new JLabel("Add Student");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(25, 90, 170)); // blue accent

        header.add(icon);
        header.add(lblTitle);
        card.add(header, BorderLayout.NORTH);

        // ===== Form =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblId = makeLabel("Student ID:");
        JLabel lblName = makeLabel("Name:");
        JLabel lblCourse = makeLabel("Course:");
        JLabel lblEmail = makeLabel("Email:");

        txtId = makeTextField();
        txtName = makeTextField();
        txtCourse = makeTextField();
        txtEmail = makeTextField();

        gbc.gridx = 0; gbc.gridy = 0; form.add(lblId, gbc);
        gbc.gridx = 1; form.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(lblName, gbc);
        gbc.gridx = 1; form.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(lblCourse, gbc);
        gbc.gridx = 1; form.add(txtCourse, gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(lblEmail, gbc);
        gbc.gridx = 1; form.add(txtEmail, gbc);

        card.add(form, BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setOpaque(false);

        btnSave = new RoundedButton("Save", new Color(0, 150, 90));  // Green
        btnClear = new RoundedButton("Clear", new Color(230, 70, 70)); // Red

        btnPanel.add(btnSave);
        btnPanel.add(btnClear);

        card.add(btnPanel, BorderLayout.SOUTH);

        root.add(card);
        add(root);
        setVisible(true);

        // ===== Button Actions =====
        btnSave.addActionListener(e -> saveStudent());
        btnClear.addActionListener(e -> clearFields());
    }

    // ===== Helper: Label Styling =====
    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(40, 40, 40)); // dark text for light bg
        return lbl;
    }

    // ===== Helper: TextField Styling =====
    private JTextField makeTextField() {
        JTextField tf = new JTextField(20);
        tf.setBackground(Color.WHITE);
        tf.setForeground(Color.DARK_GRAY);
        tf.setCaretColor(Color.DARK_GRAY);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(130, 180, 255), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return tf;
    }

    // ===== Save Action =====
    private void saveStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String course = txtCourse.getText().trim();
            String email = txtEmail.getText().trim();

            if (name.isEmpty() || course.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!");
                return;
            }

            StudentDAO dao = new StudentDAO();
            dao.addStudent(id, name, course, email);

            JOptionPane.showMessageDialog(this, "✅ Student Added Successfully!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ ID must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }

    // ===== Clear Action =====
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCourse.setText("");
        txtEmail.setText("");
    }
}
