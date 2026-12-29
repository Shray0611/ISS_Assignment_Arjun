package corejava.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/iss_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to database.");

            // 1) INSERT using PreparedStatement 
            String insertSql = "INSERT INTO students (id, name, marks) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, 101);
                ps.setString(2, "Arjun");
                ps.setDouble(3, 88.5);
                ps.executeUpdate();
                System.out.println("Inserted student.");
            }

            // 2) SELECT
            String selectSql = "SELECT id, name, marks FROM students";
            try (PreparedStatement ps = conn.prepareStatement(selectSql);
                 ResultSet rs = ps.executeQuery()) {
                System.out.println("Student Records:");
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getDouble("marks")
                    );
                }
            }

            // 3) UPDATE
            String updateSql = "UPDATE students SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setDouble(1, 92.0);
                ps.setInt(2, 101);
                ps.executeUpdate();
                System.out.println("Updated student marks.");
            }

            // 4) DELETE
            String deleteSql = "DELETE FROM students WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                ps.setInt(1, 101);
                ps.executeUpdate();
                System.out.println("Deleted student.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}