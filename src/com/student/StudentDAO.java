package com.student;

import java.sql.*;

public class StudentDAO {

    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student VALUES (?, ?, ?)"
            );
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());
            ps.executeUpdate();
            System.out.println("Student Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudent(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("Connection failed!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student WHERE studentId = ?"
            );
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Student Details ---");
                System.out.println("ID     : " + rs.getInt("studentId"));
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Course : " + rs.getString("course"));
            } else {
                System.out.println("Student not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("Connection failed!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM student WHERE studentId = ?"
            );
            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("No such student found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}