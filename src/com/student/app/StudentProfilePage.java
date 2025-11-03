package com.student.app;

import javax.swing.*;
import java.awt.*;

public class StudentProfilePage extends JFrame {

    public StudentProfilePage() {
        setTitle("Student Profile Enhancements");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Student Profile Enhancements", JLabel.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(new JLabel("Profile Picture:"));
        panel.add(new JButton("Upload Photo"));
        panel.add(new JLabel("Address:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Guardian Name:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Emergency Contact:"));
        panel.add(new JTextField());

        add(label, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}
