package com.irfan.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.irfan.DAO.StudentDAO;
import com.irfan.model.Students;
import com.irfan.utility.DBConnection;

public class StudentsImp implements StudentDAO {

	private static final String INSERT_QUERY =
	        "INSERT INTO students(`name`,`email`,`address`,`phoneNumber`) VALUES(?,?,?,?)";

	@Override
	public int addStudents(Students student) {
		int result=0;
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(INSERT_QUERY))
		{
			
			prepareStatement.setString(1, student.getName());
			prepareStatement.setString(2, student.getEmail());
			prepareStatement.setString(3, student.getAddress());
			prepareStatement.setString(4, student.getPhoneNumber());
			
			result = prepareStatement.executeUpdate();		
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			
			e.printStackTrace();
		}
		return result;
	}

}
