package com.irfan.DAO;

import com.irfan.model.Student;
import java.sql.SQLException;

/** DAO interface: lists every database operation the application needs for a student. */
public interface StudentDAO {

    boolean registerStudent(Student student) throws SQLException;

    Student getStudentByEmail(String email) throws SQLException;

    boolean isEmailExists(String email) throws SQLException;

    boolean isRollNumberExists(String rollNumber) throws SQLException;

    boolean isRegistrationNumberExists(String registrationNumber) throws SQLException;

    void updateFailedAttempts(String email, int attempts) throws SQLException;

    void blockStudent(String email) throws SQLException;

    void resetFailedAttempts(String email) throws SQLException;
}
