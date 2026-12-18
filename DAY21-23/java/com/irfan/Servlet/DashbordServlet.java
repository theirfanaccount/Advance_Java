package com.irfan.Servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.irfan.model.Student;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



/** Page shown after successful login. */
public class DashbordServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            resp.sendRedirect("index.html");
            return;
        }

        Student s = (Student) session.getAttribute("student");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<title>Dashboard</title><link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<div class='card'>");
        out.println("<h2>Welcome, " + esc(s.getName()) + "</h2>");
        out.println("<table class='details'>");
        row(out, "Email", s.getEmail());
        row(out, "Roll Number", s.getRollNumber());
        row(out, "Registration No.", s.getRegistrationNumber());
        row(out, "Branch", s.getBranch());
        row(out, "Year", String.valueOf(s.getYear()));
        row(out, "Semester", String.valueOf(s.getSemester()));
        out.println("</table>");
        out.println("<a class='btn' href='logout'>Logout</a>");
        out.println("</div></body></html>");
    }

    private void row(PrintWriter out, String label, String value) {
        out.println("<tr><th>" + label + "</th><td>" + esc(value) + "</td></tr>");
    }

    // simple HTML escaping to prevent XSS
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}

