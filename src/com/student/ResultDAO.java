package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultDAO {

    public void addResult(Result r) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("Connection failed!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO result VALUES (?, ?, ?)"
            );
            ps.setInt(1, r.getStudentId());
            ps.setInt(2, r.getMarks());
            ps.setString(3, r.getGrade());

            ps.executeUpdate();
            System.out.println("Result Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewResult(int studentId) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("Connection failed!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM result WHERE studentId = ?"
            );
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Result Details ---");
                System.out.println("Student ID : " + rs.getInt("studentId"));
                System.out.println("Marks      : " + rs.getInt("marks"));
                System.out.println("Grade      : " + rs.getString("grade"));
            } else {
                System.out.println("No result found for this student!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}