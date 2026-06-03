package com.cognizant.javaexercises;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcConnectionExample {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:students.db";
        try (Connection connection = DriverManager.getConnection(url);
             Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY, name TEXT)");
            statement.execute("INSERT OR IGNORE INTO students (id, name) VALUES (1, 'Alice'), (2, 'Bob')");
            ResultSet resultSet = statement.executeQuery("SELECT id, name FROM students");
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id") + ", Name: " + resultSet.getString("name"));
            }
        } catch (SQLException e) {
            System.err.println("JDBC error: " + e.getMessage());
        }
    }
}
