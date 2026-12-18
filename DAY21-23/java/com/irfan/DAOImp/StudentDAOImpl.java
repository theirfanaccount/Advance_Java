package com.irfan.DAOImp;

import com.irfan.DAO.StudentDAO;
import com.irfan.model.Student;
import com.irfan.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** DAO implementation: all JDBC / SQL code lives here and nowhere else. */
public class StudentDAOImpl implements StudentDAO {

    @Override
    public boolean registerStudent(Student s) throws SQLException {
        String sql = "INSERT INTO student_details "
                   + "(name, email, roll_number, registration_number, branch, study_year, semester, password) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getRollNumber());
            ps.setString(4, s.getRegistrationNumber());
            ps.setString(5, s.getBranch());
            ps.setInt(6, s.getYear());
            ps.setInt(7, s.getSemester());
            ps.setString(8, s.getPassword());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Student getStudentByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM student_details WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setEmail(rs.getString("email"));
                    s.setRollNumber(rs.getString("roll_number"));
                    s.setRegistrationNumber(rs.getString("registration_number"));
                    s.setBranch(rs.getString("branch"));
                    s.setYear(rs.getInt("study_year"));
                    s.setSemester(rs.getInt("semester"));
                    s.setPassword(rs.getString("password"));
                    s.setFailedAttempts(rs.getInt("failed_attempts"));
                    s.setBlocked(rs.getBoolean("is_blocked"));
                    return s;
                }
            }
        }
        return null;   // student not found
    }

    @Override
    public boolean isEmailExists(String email) throws SQLException {
        return exists("email", email);
    }

    @Override
    public boolean isRollNumberExists(String rollNumber) throws SQLException {
        return exists("roll_number", rollNumber);
    }

    @Override
    public boolean isRegistrationNumberExists(String registrationNumber) throws SQLException {
        return exists("registration_number", registrationNumber);
    }

    // column name is always one of our own constants above, never user input
    private boolean exists(String column, String value) throws SQLException {
        String sql = "SELECT 1 FROM student_details WHERE " + column + " = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, value);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public void updateFailedAttempts(String email, int attempts) throws SQLException {
        String sql = "UPDATE student_details SET failed_attempts = ? WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, attempts);
            ps.setString(2, email);
            ps.executeUpdate();
        }
    }

    @Override
    public void blockStudent(String email) throws SQLException {
        String sql = "UPDATE student_details SET is_blocked = TRUE, failed_attempts = 3 WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.executeUpdate();
        }
    }

    @Override
    public void resetFailedAttempts(String email) throws SQLException {
        updateFailedAttempts(email, 0);
    }
}
