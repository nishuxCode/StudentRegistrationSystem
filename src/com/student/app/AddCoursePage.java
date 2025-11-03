package com.student.app;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class AddCoursePage extends JFrame {

    private boolean darkMode = true;
    private Color accentColor = new Color(0, 191, 255);

    public AddCoursePage() {
        setTitle("➕ Add Course");
        setSize(700, 700);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(darkMode ? new Color(30, 30, 30) : new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;
        JLabel title = new JLabel("➕ Add Course Page", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(accentColor);
        gbc.gridx = 0; gbc.gridy = y++; gbc.gridwidth=2;
        mainPanel.add(title, gbc);
        gbc.gridwidth=1;

        JTextField txtName = addLabelAndField(mainPanel, gbc, y++, "Course Name:");
        JTextField txtCode = addLabelAndField(mainPanel, gbc, y++, "Course Code:");
        JTextField txtDuration = addLabelAndField(mainPanel, gbc, y++, "Duration:");
        JTextField txtInstructor = addLabelAndField(mainPanel, gbc, y++, "Instructor:");

        // Modules
        JTextField[] modules = new JTextField[5];
        for(int i=0;i<5;i++){
            modules[i] = addLabelAndField(mainPanel, gbc, y++, "Module "+(i+1)+":");
        }

        // Learning Outcomes
        JTextField[] los = new JTextField[5];
        for(int i=0;i<5;i++){
            los[i] = addLabelAndField(mainPanel, gbc, y++, "Learning Outcome "+(i+1)+":");
        }

        // Practice
        JTextField[] practices = new JTextField[5];
        for(int i=0;i<5;i++){
            practices[i] = addLabelAndField(mainPanel, gbc, y++, "Practice "+(i+1)+":");
        }

        // Add button
        JButton btnAdd = new JButton("Add Course");
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnAdd.setBackground(accentColor);
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        gbc.gridx=0; gbc.gridy=y++; gbc.gridwidth=2;
        mainPanel.add(btnAdd, gbc);

        btnAdd.addActionListener(e -> {
            try(Connection conn = DatabaseConnection.getConnection()){
                String sql = "INSERT INTO courses(name, code, instructor, duration," +
                        "module1,module2,module3,module4,module5," +
                        "lo1,lo2,lo3,lo4,lo5," +
                        "practice1,practice2,practice3,practice4,practice5) " +
                        "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, txtName.getText().trim());
                pst.setString(2, txtCode.getText().trim());
                pst.setString(3, txtInstructor.getText().trim());
                pst.setString(4, txtDuration.getText().trim());
                for(int i=0;i<5;i++) pst.setString(5+i, modules[i].getText().trim());
                for(int i=0;i<5;i++) pst.setString(10+i, los[i].getText().trim());
                for(int i=0;i<5;i++) pst.setString(15+i, practices[i].getText().trim());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this,"✅ Course Added Successfully!");
                dispose();
            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,"❌ Error: "+ex.getMessage());
            }
        });

        add(new JScrollPane(mainPanel));
        setVisible(true);
    }

    private JTextField addLabelAndField(JPanel panel, GridBagConstraints gbc, int y, String label){
        gbc.gridx=0; gbc.gridy=y;
        JLabel lbl = new JLabel(label);
        lbl.setForeground(Color.WHITE); lbl.setFont(new Font("Segoe UI",Font.PLAIN,16));
        panel.add(lbl, gbc);
        gbc.gridx=1;
        JTextField field = new JTextField(20);
        field.setBackground(new Color(50,50,50));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(80,80,80),1,true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        panel.add(field, gbc);
        return field;
    }

    public static void main(String[] args) {
        new AddCoursePage();
    }
}
