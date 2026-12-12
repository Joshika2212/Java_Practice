//package JDBC.src.main.java;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:oracle:thin:@//localhost:1521/xe";
        String username = "SYSTEM";
        String password = "Joshu2212";
        return DriverManager.getConnection(
            url, username, password
        );
    }
}