package com.student.app;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.*;

public class UpdateCoursePage extends JFrame {
    private JTextField txtCourseCode, txtCourseName;
    private JButton btnLoad, btnUpdate;
    private int selectedCourseId = -1;

    public UpdateCoursePage() {
        setTitle("✏️ Update Course");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBorder(new EmptyBorder(20,20,20,20));

        // Gradient background
        card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0,0,new Color(102, 205, 170),0,getHeight(),new Color(60,179,113));
                g2.setPaint(gp);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),25,25);
            }
        };
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Course Code
        gbc.gridx=0; gbc.gridy=0;
        JLabel lblCode = new JLabel("Course Code:");
        lblCode.setForeground(Color.WHITE);
        lblCode.setFont(new Font("SansSerif", Font.BOLD, 14));
        card.add(lblCode, gbc);

        gbc.gridx=1;
        txtCourseCode = new JTextField();
        styleTextField(txtCourseCode);
        card.add(txtCourseCode, gbc);

        // Course Name
        gbc.gridx=0; gbc.gridy=1;
        JLabel lblName = new JLabel("Course Name:");
        lblName.setForeground(Color.WHITE);
        lblName.setFont(new Font("SansSerif", Font.BOLD, 14));
        card.add(lblName, gbc);

        gbc.gridx=1;
        txtCourseName = new JTextField();
        styleTextField(txtCourseName);
        card.add(txtCourseName, gbc);

        // Buttons
        gbc.gridx=0; gbc.gridy=2; gbc.gridwidth=2; gbc.anchor=GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);

        btnLoad = new JButton("Load Course");
        btnUpdate = new JButton("Update Course");
        styleButton(btnLoad, new Color(30, 136, 229));
        styleButton(btnUpdate, new Color(76, 175, 80));
        btnPanel.add(btnLoad);
        btnPanel.add(btnUpdate);
        card.add(btnPanel, gbc);

        add(card, BorderLayout.CENTER);

        btnLoad.addActionListener(e -> loadCourse());
        btnUpdate.addActionListener(e -> updateCourse());
    }

    private void styleTextField(JTextField txt) {
        txt.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txt.setBorder(new CompoundBorder(new LineBorder(Color.WHITE, 2), new EmptyBorder(5,5,5,5)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void loadCourse() {
        String code = txtCourseCode.getText().trim();
        String name = txtCourseName.getText().trim();
        if(code.isEmpty() && name.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Enter Course Code or Name to load!");
            return;
        }

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT id, code, name FROM courses WHERE code=? OR name=?")) { // correct columns
            ps.setString(1, code);
            ps.setString(2, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                selectedCourseId = rs.getInt("id");
                txtCourseCode.setText(rs.getString("code"));
                txtCourseName.setText(rs.getString("name"));
            } else {
                JOptionPane.showMessageDialog(this,"❌ No course found!");
            }
        } catch(SQLException ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void updateCourse() {
        if(selectedCourseId==-1){ JOptionPane.showMessageDialog(this,"Load a course first!"); return; }
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE courses SET code=?, name=? WHERE id=?")) { // correct columns
            ps.setString(1, txtCourseCode.getText().trim());
            ps.setString(2, txtCourseName.getText().trim());
            ps.setInt(3, selectedCourseId);
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this, rows>0?"✅ Course updated":"❌ Update failed");
        } catch(SQLException ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateCoursePage().setVisible(true));
    }
}
