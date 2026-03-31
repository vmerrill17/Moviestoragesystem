/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.moviestoragesystem.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author merri
 */
public class DBConnection {
    
    // Database credentials - Update the password to match your MySQL setup!
    private static final String URL = "jdbc:mysql://localhost:3306/my_movie_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "admin123"; 

    /**
     * This method opens and returns a connection to the MySQL database.
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // 1. Load the MySQL JDBC Driver (Required for web applications)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Establish the connection using the credentials above
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Success! Connected to the MyMovieDB database.");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Error: MySQL JDBC Driver not found. Check your pom.xml file.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error: Could not connect to the database. Check your username/password.");
            e.printStackTrace();
        }
        
        return connection;
    }
}
