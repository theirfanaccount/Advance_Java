package com.irfan.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.irfan.DAO.StudentDAO;
import com.irfan.DAOImp.StudentDAOImpl;
import com.irfan.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet{
	private static final int MAX_ATTEMPTS = 3;
    private final StudentDAO dao = new StudentDAOImpl();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect("index.html");
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email    = req.getParameter("email") == null ? "" : req.getParameter("email").trim().toLowerCase();
        String password = req.getParameter("password") == null ? "" : req.getParameter("password");

        if (email.isEmpty() || password.isEmpty()) {
            resp.sendRedirect("index.html?msg=empty");
            return;
        }

        try {
            Student student = dao.getStudentByEmail(email);

            // 1. Not registered -> send to registration page
            if (student == null) {
                resp.sendRedirect("register.html?msg=notregistered&email="
                        + java.net.URLEncoder.encode(email, "UTF-8"));
                return;
            }

            // 2. Already blocked
            if (student.isBlocked()) {
                resp.sendRedirect("index.html?msg=blocked");
                return;
            }

            // 3. Check password
            if (password.equals(student.getPassword())) {
                dao.resetFailedAttempts(email);

                HttpSession session = req.getSession(true);
                session.setAttribute("student", student);
                resp.sendRedirect("dashboard");
            } else {
                int attempts = student.getFailedAttempts() + 1;

                if (attempts >= MAX_ATTEMPTS) {
                    dao.blockStudent(email);
                    resp.sendRedirect("index.html?msg=blocked");
                } else {
                    dao.updateFailedAttempts(email, attempts);
                    int remaining = MAX_ATTEMPTS - attempts;
                    resp.sendRedirect("index.html?msg=wrongpass&left=" + remaining);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("index.html?msg=servererror");
        }
    }
}