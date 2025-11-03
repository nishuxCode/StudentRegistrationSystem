package com.student.app;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ViewCoursePage extends JFrame {

    public ViewCoursePage() {
        setTitle("View Courses");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 2, 20, 20));
        mainPanel.setBackground(new Color(245, 245, 245));
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(scrollPane);

        // 7 Default courses with Modules + Learning Outcomes + Practice
        List<String[][]> defaultCourses = new ArrayList<>();

        // 1. Java Programming
        defaultCourses.add(new String[][]{
                {"Java Programming", "JAVA101", "Ms. Kumari"},
                {"Module 1: OOP Basics", "Classes, Objects, Encapsulation"},
                {"Module 2: Collections & Streams", "ArrayList, HashMap, Stream API"},
                {"Module 3: Exception Handling", "Try, Catch, Finally"},
                {"Module 4: File I/O", "Read/Write Files"},
                {"Module 5: Multithreading", "Thread class, Runnable interface"},
                {"Learning Outcome 1", "Understand OOP concepts"},
                {"Learning Outcome 2", "Use Collections effectively"},
                {"Learning Outcome 3", "Handle exceptions in Java"},
                {"Learning Outcome 4", "Perform file operations"},
                {"Learning Outcome 5", "Implement multithreading"},
                {"Practice 1", "Create a class with fields and methods"},
                {"Practice 2", "Implement ArrayList to store student names"},
                {"Practice 3", "Handle divide by zero exception"},
                {"Practice 4", "Write a program to read/write files"},
                {"Practice 5", "Create a program with multiple threads"}
        });

        // 2. Python Programming
        defaultCourses.add(new String[][]{
                {"Python Programming", "PY101", "Mr. Verma"},
                {"Module 1: Basics & Functions", "Variables, Loops, Functions"},
                {"Module 2: File Handling", "Read/Write files, Exception Handling"},
                {"Module 3: OOP in Python", "Classes, Objects, Methods"},
                {"Module 4: Libraries", "NumPy, Pandas, Matplotlib"},
                {"Module 5: Web Scraping", "Requests, BeautifulSoup"},
                {"Learning Outcome 1", "Understand Python syntax"},
                {"Learning Outcome 2", "Use files in Python"},
                {"Learning Outcome 3", "Implement OOP concepts"},
                {"Learning Outcome 4", "Use Python libraries effectively"},
                {"Learning Outcome 5", "Perform web scraping tasks"},
                {"Practice 1", "Write a function to calculate factorial"},
                {"Practice 2", "Read/write CSV files"},
                {"Practice 3", "Create a class for Student"},
                {"Practice 4", "Analyze dataset using Pandas"},
                {"Practice 5", "Scrape headlines from website"}
        });

        // 3. Web Development
        defaultCourses.add(new String[][]{
                {"Web Development", "WEB101", "Mr. Roy"},
                {"Module 1: HTML & CSS", "Structure & Styling"},
                {"Module 2: JavaScript Basics", "DOM, Events, Functions"},
                {"Module 3: Responsive Design", "Media Queries, Flexbox, Grid"},
                {"Module 4: Frontend Frameworks", "Bootstrap Basics"},
                {"Module 5: Web Project", "Build portfolio website"},
                {"Learning Outcome 1", "Understand HTML & CSS"},
                {"Learning Outcome 2", "Manipulate DOM with JS"},
                {"Learning Outcome 3", "Build responsive web pages"},
                {"Learning Outcome 4", "Use frontend frameworks"},
                {"Learning Outcome 5", "Complete a small web project"},
                {"Practice 1", "Create personal homepage"},
                {"Practice 2", "Make a JS quiz app"},
                {"Practice 3", "Apply Flexbox to layout"},
                {"Practice 4", "Use Bootstrap grid system"},
                {"Practice 5", "Build portfolio project"}
        });

        // 4. React JS
        defaultCourses.add(new String[][]{
                {"React JS", "REACT201", "Ms. Rani"},
                {"Module 1: Components", "Functional & Class Components"},
                {"Module 2: State & Props", "State Management & Passing Props"},
                {"Module 3: Hooks", "useState, useEffect, Custom Hooks"},
                {"Module 4: Routing", "React Router Basics"},
                {"Module 5: Project", "Build Todo App"},
                {"Learning Outcome 1", "Create React components"},
                {"Learning Outcome 2", "Manage state and props"},
                {"Learning Outcome 3", "Use React Hooks effectively"},
                {"Learning Outcome 4", "Implement routing"},
                {"Learning Outcome 5", "Complete a React project"},
                {"Practice 1", "Build Counter App"},
                {"Practice 2", "Create Todo List App"},
                {"Practice 3", "Use useEffect to fetch API data"},
                {"Practice 4", "Implement multi-page navigation"},
                {"Practice 5", "Develop small React project"}
        });

        // 5. Machine Learning & Python
        defaultCourses.add(new String[][]{
                {"Machine Learning & Python", "MLPY201", "Mr. Mehta"},
                {"Module 1: Supervised Learning", "Linear Regression, Classification"},
                {"Module 2: Unsupervised Learning", "Clustering, PCA"},
                {"Module 3: Python Libraries", "NumPy, Pandas, Scikit-Learn"},
                {"Module 4: Model Evaluation", "Accuracy, Precision, Recall"},
                {"Module 5: Mini Project", "Predict house prices"},
                {"Learning Outcome 1", "Understand supervised learning"},
                {"Learning Outcome 2", "Apply unsupervised learning"},
                {"Learning Outcome 3", "Use ML Python libraries"},
                {"Learning Outcome 4", "Evaluate models properly"},
                {"Learning Outcome 5", "Implement a mini ML project"},
                {"Practice 1", "Linear regression on dataset"},
                {"Practice 2", "KMeans clustering"},
                {"Practice 3", "Use Pandas to clean data"},
                {"Practice 4", "Evaluate model metrics"},
                {"Practice 5", "Complete house price prediction"}
        });

        // 6. AI Basics
        defaultCourses.add(new String[][]{
                {"AI Basics", "AI101", "Ms. Bhatt"},
                {"Module 1: Introduction to AI", "AI concepts & applications"},
                {"Module 2: Neural Networks", "Perceptron, Backpropagation"},
                {"Module 3: Search Algorithms", "BFS, DFS, A*"},
                {"Module 4: AI in Python", "Implement simple AI scripts"},
                {"Module 5: Mini Project", "Tic-Tac-Toe AI"},
                {"Learning Outcome 1", "Understand AI basics"},
                {"Learning Outcome 2", "Build simple neural networks"},
                {"Learning Outcome 3", "Implement search algorithms"},
                {"Learning Outcome 4", "Code AI scripts in Python"},
                {"Learning Outcome 5", "Create mini AI project"},
                {"Practice 1", "Write basic AI script"},
                {"Practice 2", "Implement Perceptron model"},
                {"Practice 3", "Solve maze using BFS"},
                {"Practice 4", "Python AI mini tasks"},
                {"Practice 5", "Build Tic-Tac-Toe AI"}
        });

        // 7. Cloud Computing (AWS)
        defaultCourses.add(new String[][]{
                {"Cloud Computing (AWS)", "AWS101", "Mr. Kumar"},
                {"Module 1: Cloud Basics", "Cloud Types, Services Overview"},
                {"Module 2: EC2 & S3", "Virtual Machines & Storage"},
                {"Module 3: IAM & Security", "Users, Roles, Policies"},
                {"Module 4: Serverless", "Lambda Functions"},
                {"Module 5: Mini Project", "Host static website"},
                {"Learning Outcome 1", "Understand cloud computing"},
                {"Learning Outcome 2", "Launch EC2 & S3 services"},
                {"Learning Outcome 3", "Manage IAM roles & security"},
                {"Learning Outcome 4", "Implement serverless functions"},
                {"Learning Outcome 5", "Deploy a small project"},
                {"Practice 1", "Launch EC2 instance"},
                {"Practice 2", "Create S3 bucket & upload files"},
                {"Practice 3", "Assign IAM roles"},
                {"Practice 4", "Write Lambda function"},
                {"Practice 5", "Host static website on S3"}
        });

        // Fetch courses from database
        List<String[][]> dbCourses = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM courses")) {

            while (rs.next()) {
                String name = rs.getString("name");
                String code = rs.getString("code");
                String instructor = rs.getString("instructor");
                String topics = rs.getString("duration"); // or description field if available
                dbCourses.add(new String[][]{
                        {name, code, instructor},
                        {"Module 1", topics},
                        {"Module 2", topics},
                        {"Module 3", topics},
                        {"Module 4", topics},
                        {"Module 5", topics},
                        {"Learning Outcome 1", "Based on module 1"},
                        {"Learning Outcome 2", "Based on module 2"},
                        {"Learning Outcome 3", "Based on module 3"},
                        {"Learning Outcome 4", "Based on module 4"},
                        {"Learning Outcome 5", "Based on module 5"},
                        {"Practice 1", "Practice related to module 1"},
                        {"Practice 2", "Practice related to module 2"},
                        {"Practice 3", "Practice related to module 3"},
                        {"Practice 4", "Practice related to module 4"},
                        {"Practice 5", "Practice related to module 5"}
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Merge default + database courses
        List<String[][]> allCourses = new ArrayList<>(defaultCourses);
        allCourses.addAll(dbCourses);

        // Create cards
        for (String[][] courseData : allCourses) {
            JPanel card = createCourseCard(courseData);
            mainPanel.add(card);
        }

        setVisible(true);
    }

    private JPanel createCourseCard(String[][] courseData) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 191, 255), 2),
                new EmptyBorder(10, 10, 10, 10)
        ));
        card.setPreferredSize(new Dimension(420, 140));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel nameLabel = new JLabel(courseData[0][0]);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel teacherLabel = new JLabel("Instructor: " + courseData[0][2]);
        teacherLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        teacherLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(nameLabel, BorderLayout.CENTER);
        card.add(teacherLabel, BorderLayout.SOUTH);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showCourseDetails(courseData);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(224, 255, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(Color.WHITE);
            }
        });

        return card;
    }

    private void showCourseDetails(String[][] courseData) {
        JDialog dialog = new JDialog(this, "Course Details", true);
        dialog.setSize(450, 500);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel(courseData[0][0] + " (" + courseData[0][1] + ")");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel instructor = new JLabel("Instructor: " + courseData[0][2]);
        instructor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        instructor.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(instructor);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        for (int i = 1; i < courseData.length; i++) {
            JLabel label = new JLabel(courseData[i][0] + ": " + courseData[i][1]);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            panel.add(label);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        JScrollPane scrollPane = new JScrollPane(panel);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ViewCoursePage::new);
    }
}
