package com.student.app;

import java.util.List;

public class TestDB {
    public static void main(String[] args) {
        try {
            StudentDAO studentDAO = new StudentDAO();
            AdminDAO adminDAO = new AdminDAO();

            // Student CRUD
            studentDAO.updateStudent(1, "Rahul Kumar", "BCA", "rahul.k@example.com");
            List<String> students = studentDAO.getAllStudents();
            System.out.println("📚 Students: " + students);
            studentDAO.deleteStudent(1);

            // Admin CRUD
            adminDAO.addAdmin(
                "Admin1",                 // name
                "admin1@gmail.com",       // email
                "pass123",                // password (min 6 char)
                "Super Admin",            // role
                "Active",                 // status
                "9876543210",             // phone
                "Male",                   // gender
                "1990-01-01",             // dob (YYYY-MM-DD)
                "Administration"          // department
            ); // ✅ no ID required

            boolean login = adminDAO.validateAdmin("admin1@gmail.com", "pass123");
            System.out.println("🔑 Admin Login Success? " + login);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
