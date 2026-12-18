package com.irfan.Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import com.irfan.DAOImp.StudentDAOImpl;
import com.irfan.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
	
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String name     = trim(req.getParameter("name"));
        String email    = trim(req.getParameter("email")).toLowerCase();
        String roll     = trim(req.getParameter("rollNumber"));
        String regNo    = trim(req.getParameter("registrationNumber"));
        String branch   = trim(req.getParameter("branch"));
        String password = req.getParameter("password");
        String confirm  = req.getParameter("confirmPassword");

        int year, semester;
        try {
            year     = Integer.parseInt(trim(req.getParameter("year")));
            semester = Integer.parseInt(trim(req.getParameter("semester")));
        } catch (NumberFormatException e) {
            out.println("<h1>Please select a valid year and semester</h1>");
            return;
        }

        if (name.isEmpty() || email.isEmpty() || roll.isEmpty() || regNo.isEmpty()
                || password == null || password.isEmpty()) {
            out.println("<h1>Please fill all the fields</h1>");
            return;
        }

        if (!password.equals(confirm)) {
            out.println("<h1>Passwords do not match</h1>");
            return;
        }

        Student student = new Student(name, email, roll, regNo, branch, year, semester, password);
        StudentDAOImpl sdi = new StudentDAOImpl();

        try {
            if (sdi.isEmailExists(email)) {
                out.println("<h1>Email already exists</h1>");
            } else if (sdi.registerStudent(student)) {
                out.println("<h1>Registration Successful</h1>");
            } else {
                out.println("<h1>Registration failed, try again</h1>");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<h1>Database error. Roll number or registration number may already exist.</h1>");
        }
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}