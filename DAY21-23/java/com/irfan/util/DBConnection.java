package com.irfan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Gives a JDBC connection to the "college" database. Change USER / PASSWORD to match your MySQL. */
public class DBConnection {

    private static final String URL      = "jdbc:mysql://localhost:3306/college";
    private static final String USER     = "root";
    private static final String PASSWORD = "Root@1234";   

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found. Add mysql-connector-j jar to WEB-INF/lib.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
