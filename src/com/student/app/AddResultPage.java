package com.student.app;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import javax.swing.border.*;

public class AddResultPage extends JFrame {
    private JTextField txtStudentId, txtSubject, txtMarks, txtGrade, txtDate;
    private JButton btnSave, btnCancel;

  public AddResultPage() {
    setTitle("➕ Add Result");
    setSize(450, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setUndecorated(false);
    setLayout(new BorderLayout());

    initUI(); // UI initialize

    // ✅ Important: AdminAccess se call pe bhi visible ho
    setVisible(true);
}


    private void initUI() {
        // Main Card Panel
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 243, 207), 0, getHeight(), new Color(255, 183, 77));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        // Labels and TextFields
        txtStudentId = addField(card, gbc, y++, "Student ID:");
        txtSubject = addField(card, gbc, y++, "Subject:");
        txtMarks = addField(card, gbc, y++, "Marks:");
        txtGrade = addField(card, gbc, y++, "Grade:");
        txtDate = addField(card, gbc, y++, "Date (YYYY-MM-DD):");
        txtDate.setText(LocalDate.now().toString());

        add(card, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttons = new JPanel();
        buttons.setBackground(new Color(0,0,0,0));
        btnSave = new JButton("💾 Save");
        btnCancel = new JButton("❌ Cancel");

        styleButton(btnSave, new Color(76, 175, 80));
        styleButton(btnCancel, new Color(244, 67, 54));

        buttons.add(btnSave);
        buttons.add(btnCancel);
        add(buttons, BorderLayout.SOUTH);

        // Action Listeners
        btnSave.addActionListener(e -> onSave());
        btnCancel.addActionListener(e -> dispose());

        KeyAdapter enterKey = new KeyAdapter() {
            public void keyPressed(KeyEvent ke) {
                if (ke.getKeyCode() == KeyEvent.VK_ENTER) onSave();
            }
        };

        txtStudentId.addKeyListener(enterKey);
        txtSubject.addKeyListener(enterKey);
        txtMarks.addKeyListener(enterKey);
        txtGrade.addKeyListener(enterKey);
        txtDate.addKeyListener(enterKey);
    }

    private JTextField addField(JPanel panel, GridBagConstraints gbc, int y, String label) {
        gbc.gridx = 0;
        gbc.gridy = y;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        JTextField txt = new JTextField(18);
        txt.setBorder(new CompoundBorder(new LineBorder(Color.WHITE, 2), new EmptyBorder(5,5,5,5)));
        panel.add(txt, gbc);
        return txt;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFocusPainted(false);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void onSave() {
        String studentId = txtStudentId.getText().trim();
        String subject = txtSubject.getText().trim();
        String marksStr = txtMarks.getText().trim();
        String grade = txtGrade.getText().trim();
        String dateStr = txtDate.getText().trim();

        if (studentId.isEmpty() || subject.isEmpty() || marksStr.isEmpty() || grade.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int marks;
        try {
            marks = Integer.parseInt(marksStr);
            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Marks must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        java.sql.Date sqlDate;
        try {
            sqlDate = java.sql.Date.valueOf(LocalDate.parse(dateStr));
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date format must be YYYY-MM-DD.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO results (student_id, subject, marks, grade, date) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(studentId));
            ps.setString(2, subject);
            ps.setInt(3, marks);
            ps.setString(4, grade);
            ps.setDate(5, sqlDate);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "✅ Result added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Failed to add result.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "DB Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtStudentId.setText("");
        txtSubject.setText("");
        txtMarks.setText("");
        txtGrade.setText("");
        txtDate.setText(LocalDate.now().toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddResultPage().setVisible(true));
    }
}
