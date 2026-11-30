
package com.finance.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Creates JDBC connections using environment-provided credentials. */
public final class DatabaseConnection {
    private static final String URL = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/personal_finance?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata"
    );

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (user == null || user.isBlank() || password == null || password.isBlank()) {
            throw new SQLException("Database credentials are missing. Set DB_USER and DB_PASSWORD environment variables.");
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }

        return DriverManager.getConnection(URL, user, password);
    }
}
