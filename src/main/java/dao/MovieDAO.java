/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Movie;
import com.mycompany.moviestoragesystem.utils.DBConnection; // Imports your connection class!

/**
 *
 * @author merri
 */
public class MovieDAO {
    
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM Movie"; // The SQL query
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            // Loop through every row the database returns
            while (rs.next()) {
                Movie m = new Movie(
                    rs.getInt("movie_id"),
                    rs.getString("title"),
                    rs.getInt("release_year"),
                    rs.getString("genre")
                );
                movies.add(m); // Add it to our list
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return movies;
    }
}
