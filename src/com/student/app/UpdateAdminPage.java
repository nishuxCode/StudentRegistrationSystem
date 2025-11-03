package com.student.app;

import java.awt.*;
import java.util.List;
import javax.swing.*;

public class UpdateAdminPage extends JFrame {

    private JTextField txtOldId, txtNewId, txtName, txtEmail, txtPhone, txtGender, txtDob, txtDept;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole, cmbStatus;
    private JButton btnUpdate, btnClear;

    public UpdateAdminPage() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}

        setTitle("Update Admin");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 240, 240));

        JPanel container = new JPanel(new GridBagLayout());
        container.setBackground(new Color(245, 245, 245));
        add(container);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel card = new RoundedPanel(30);
        card.setLayout(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        card.setPreferredSize(new Dimension(520, 700));
        container.add(card, gbc);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 8, 10, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0; c.gridy = 0;

        JLabel lblTitle = new JLabel("Update Admin", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(0, 102, 204));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        c.gridwidth = 2;
        card.add(lblTitle, c);
        c.gridwidth = 1; c.gridy++;

        // === Editable fields ===
        txtOldId = makeTextField(true);  // ✅ now editable
        txtNewId = makeTextField(true);
        txtName = makeTextField(true);
        txtEmail = makeTextField(true);
        txtPassword = new JPasswordField(20);
        stylePasswordField(txtPassword);
        txtPhone = makeTextField(true);
        txtGender = makeTextField(true);
        txtDob = makeTextField(true);
        txtDept = makeTextField(true);

        // ✅ Restored full dropdown options
        cmbRole = new JComboBox<>(new String[]{"Admin", "Super Admin", "Staff"});
        cmbStatus = new JComboBox<>(new String[]{"Active", "Inactive", "Suspended", "Pending"});

        // === Add fields ===
        addLabelAndField(card, "Old ID:", txtOldId, c);
        addLabelAndField(card, "New ID:", txtNewId, c);
        addLabelAndField(card, "Name:", txtName, c);
        addLabelAndField(card, "Email:", txtEmail, c);
        addLabelAndField(card, "Password:", txtPassword, c);
        addLabelAndField(card, "Role:", cmbRole, c);
        addLabelAndField(card, "Status:", cmbStatus, c);
        addLabelAndField(card, "Phone:", txtPhone, c);
        addLabelAndField(card, "Gender:", txtGender, c);
        addLabelAndField(card, "DOB (yyyy-mm-dd):", txtDob, c);
        addLabelAndField(card, "Department:", txtDept, c);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.setOpaque(false);
        btnUpdate = new RoundedButton("Update", new Color(0, 153, 76));
        btnClear = new RoundedButton("Clear", new Color(255, 77, 77));
        btnPanel.add(btnUpdate);
        btnPanel.add(btnClear);

        c.gridx = 0; c.gridy++; c.gridwidth = 2;
        card.add(btnPanel, c);

        btnUpdate.addActionListener(e -> updateAdmin());
        btnClear.addActionListener(e -> clearFields());

        // Load first admin only once
        populateOldIds();
        setVisible(true);
    }

    private JTextField makeTextField(boolean editable) {
        JTextField tf = new JTextField(20);
        tf.setEditable(editable);
        tf.setBackground(Color.WHITE);
        tf.setForeground(Color.BLACK);
        tf.setCaretColor(Color.BLACK);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
        return tf;
    }

    private void stylePasswordField(JPasswordField pf) {
        pf.setBackground(Color.WHITE);
        pf.setForeground(Color.BLACK);
        pf.setCaretColor(Color.BLACK);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));
    }

    private void addLabelAndField(JPanel panel, String label, Component field, GridBagConstraints gbc) {
        gbc.gridx = 0;
        panel.add(makeLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
        gbc.gridy++;
    }

    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setForeground(Color.BLACK);
        return lbl;
    }

    static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        public RoundedPanel(int radius) {
            super();
            this.cornerRadius = radius;
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.setColor(new Color(220, 220, 220));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, cornerRadius, cornerRadius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    class RoundedButton extends JButton {
        private final Color bgColor;
        public RoundedButton(String text, Color bg) {
            super(text);
            this.bgColor = bg;
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 15));
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setContentAreaFilled(false);
            setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private void populateOldIds() {
        try {
            AdminDAO dao = new AdminDAO();
            List<String> admins = dao.getAllAdmins();
            if (!admins.isEmpty()) {
                String firstAdmin = admins.get(0);
                String[] parts = firstAdmin.split(",");
                txtOldId.setText(parts[0]);
                txtNewId.setText(parts[0]);
                txtName.setText(parts[1]);
                txtEmail.setText(parts[2]);
                txtPassword.setText(parts[3]);
                cmbRole.setSelectedItem(parts[4]);
                cmbStatus.setSelectedItem(parts[5]);
                txtPhone.setText(parts[6]);
                txtGender.setText(parts[7]);
                txtDob.setText(parts[8]);
                txtDept.setText(parts[9]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateAdmin() {
        try {
            int oldId = Integer.parseInt(txtOldId.getText().trim());
            int newId = Integer.parseInt(txtNewId.getText().trim());
            String name = txtName.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();
            String role = (String) cmbRole.getSelectedItem();
            String status = (String) cmbStatus.getSelectedItem();
            String phone = txtPhone.getText().trim();
            String gender = txtGender.getText().trim();
            String dob = txtDob.getText().trim();
            String dept = txtDept.getText().trim();

            AdminDAO dao = new AdminDAO();
            dao.updateAdminWithNewId(oldId, newId, name, email, password, role, status, phone, gender, dob, dept);

            JOptionPane.showMessageDialog(this, "✅ Admin Updated Successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtOldId.setText("");  // ✅ fix added
        txtNewId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtPhone.setText("");
        txtGender.setText("");
        txtDob.setText("");
        txtDept.setText("");
        cmbRole.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UpdateAdminPage::new);
    }
}
