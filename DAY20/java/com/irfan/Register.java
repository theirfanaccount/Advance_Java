package com.irfan;

import java.io.IOException;
import java.io.PrintWriter;

import com.irfan.DAOImp.StudentsImp;
import com.irfan.model.Students;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Register extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name = req.getParameter("name"); // always return String
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String phoneNumber = req.getParameter("phoneNumber");
		
		Students student = new Students(name,email,address,phoneNumber);
		StudentsImp s_imp = new StudentsImp();
		int result = s_imp.addStudents(student);
		PrintWriter out = resp.getWriter();
		
		if(result == 1) {
		out.println("Hi, "+ name + " Registration is Successful");
		}
		else {
		out.println("Hi, "+ name + " Sorry your Registration was UnSuccessful");
		}
	}
}
