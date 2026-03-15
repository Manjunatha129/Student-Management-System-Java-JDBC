package com.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.studentapp.model.Student;
import com.studentapp.util.DBConnection;

/*
 * DAO = Database Access Object
 * All SQL logic lives here
 */
public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student s) {

        String sql = "INSERT INTO student(name, age, email, course, marks) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getCourse());
            ps.setInt(5, s.getMarks());

            ps.executeUpdate();
            System.out.println();
            System.out.println(" Student added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL STUDENTS
    public void viewStudents() {

        String sql = "SELECT * FROM student";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nID | NAME | AGE | EMAIL | COURSE | MARKS");
            System.out.println("-----------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("course") + " | " +
                    rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH BY ID
    public void searchStudentById(int id) {

        String sql = "SELECT * FROM student WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
            	System.out.println();
                System.out.println("\n---- STUDENT FOUND ----");
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("course") + " | " +
                    rs.getInt("marks")
                );
            } else {
                System.out.println("Student ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE SINGLE FIELD BY ID
    public void updateFieldById(int id, String column, Object value) {

        String sql = "UPDATE student SET " + column + " = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, value);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println( " "+ column + " Updated Successfully");
            else
                System.out.println("Student ID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE BY ID
    public void deleteStudentById(int id) {

        String sql = "DELETE FROM student WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student deleted successfully");
            else
                System.out.println("Student ID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // count number of students
    public int countStudents() {
    	String sql = "SELECT count(*) as totalStudents from student";
    	
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
        	ResultSet rs = ps.executeQuery();
        	if(rs.next()) {
        		return rs.getInt("totalStudents"); // first colums = COUNT(*)
        	}
        	
        } catch (Exception e) {
            e.printStackTrace();
        }
		return 0;
              
    	
    }
    
    
    
}
