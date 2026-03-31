<%-- 
    Document   : movies
    Created on : Mar 30, 2026, 9:36:23 PM
    Author     : merri
--%>
<%@page import="java.util.List"%>
<%@page import="models.Movie"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <title>MyMovieDB - Catalog</title>
    </head>
    <body>
        <h1>My Movie Database</h1>
        
        <table border="1" cellpadding="10">
            <tr>
                <th>Title</th>
                <th>Release Year</th>
                <th>Genre</th>
            </tr>
            
            <% 
               
                List<Movie> movies = (List<Movie>) request.getAttribute("allMovies");
                if (movies != null) {
                    for (Movie m : movies) { 
            %>
            <tr>
                <td><%= m.getTitle() %></td>
                <td><%= m.getReleaseYear() %></td>
                <td><%= m.getGenre() %></td>
            </tr>
            <% 
                    } 
                } else {
            %>
                <tr><td colspan="3">No movies found!</td></tr>
            <% } %>
            
        </table>
    </body>
</html>