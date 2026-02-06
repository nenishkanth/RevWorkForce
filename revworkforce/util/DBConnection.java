package com.revworkforce.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/revworkforce";
    private static final String USER = "root";
    private static final String PASSWORD = "Jc3090w175@";

    private static Connection connection;

    private DBConnection() {
        // private constructor to prevent object creation
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }
}
