package com.fashionstore.servlet;

import com.fashionstore.util.DatabaseConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;

@WebServlet("/setup-db")
public class SetupServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/plain");
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            
            // This is a simple way to run the script for demo purposes
            // In a real app, you'd use a migrations tool like Flyway or Liquibase
            String sqlPath = getServletContext().getRealPath("/WEB-INF/classes/data.sql");
            if (sqlPath == null) {
                // Try alternate path if classes not yet populated
                sqlPath = "d:/fashion_store/src/main/resources/data.sql";
            }
            
            String sql = new String(Files.readAllBytes(Paths.get(sqlPath)));
            String[] commands = sql.split(";");
            
            for (String command : commands) {
                if (!command.trim().isEmpty()) {
                    try {
                        stmt.execute(command.trim());
                    } catch (Exception e) {
                        response.getWriter().println("Error executing: " + command.trim().substring(0, Math.min(50, command.length())) + "... : " + e.getMessage());
                    }
                }
            }
            
            response.getWriter().println("Database setup completed successfully!");
        } catch (Exception e) {
            e.printStackTrace(response.getWriter());
        }
    }
}
