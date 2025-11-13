package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection conn;

    public static Connection getInstance() {
        if (conn == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/socialmedia";
                String user = "root";
                String pass = "ROOT";
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("MySQL Connected");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}

