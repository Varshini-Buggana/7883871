package com.cognizant.javaexercises;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcTransactionExample {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:accounts.db";
        try (Connection connection = DriverManager.getConnection(url)) {
            connection.setAutoCommit(false);
            try {
                connection.prepareStatement("CREATE TABLE IF NOT EXISTS accounts (id INTEGER PRIMARY KEY, balance REAL)").execute();
                transfer(connection, 1, 2, 50.0);
                connection.commit();
                System.out.println("Transfer completed.");
            } catch (SQLException ex) {
                connection.rollback();
                System.err.println("Transfer failed, rollback performed: " + ex.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("JDBC error: " + e.getMessage());
        }
    }

    private static void transfer(Connection connection, int fromId, int toId, double amount) throws SQLException {
        PreparedStatement withdraw = connection.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE id = ?");
        withdraw.setDouble(1, amount);
        withdraw.setInt(2, fromId);
        withdraw.executeUpdate();

        PreparedStatement deposit = connection.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE id = ?");
        deposit.setDouble(1, amount);
        deposit.setInt(2, toId);
        deposit.executeUpdate();
    }
}
