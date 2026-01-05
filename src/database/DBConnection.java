package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    // Database configuration
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/orcl";
    private static final String USERNAME = "system";
    private static final String PASSWORD = "Kibra2004!";

    private DBConnection() {
        // Utility class - prevent instantiation
    }

    
    public static Connection getDBConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}


