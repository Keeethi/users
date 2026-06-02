package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/food_delivery_application";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "Keerthi@143";

    private static Connection con = null;

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println(" Database connection created");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return con;
    }
}