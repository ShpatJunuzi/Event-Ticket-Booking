package org.example.eventbookingticket.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlserver://127.0.0.1:1433;" +
            "databaseName=EventBookingDB;" +
            "encrypt=false;" +
            "trustServerCertificate=true;";

    private static final String USER = "ShpatJ";
    private static final String PASSWORD = "Event2026!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}