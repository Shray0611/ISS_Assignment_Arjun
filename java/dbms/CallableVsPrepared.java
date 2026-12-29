package dbms;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CallableVsPrepared {
    private static final String URL = "jdbc:mysql://localhost:3306/iss_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            //PreparedStatement
            String query = "SELECT name, marks FROM students WHERE marks >= ?";
            try (PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setDouble(1, 85.0);
                try (ResultSet rs = ps.executeQuery()) {
                    System.out.println("PreparedStatement (marks >= 85):");
                    while (rs.next()) {
                        System.out.println("  " + rs.getString("name") + " - " + rs.getDouble("marks"));
                    }
                }
            }

            //CallableStatement
            String call = "{CALL GetStudentByCity(?)}";
            try (CallableStatement cs = conn.prepareCall(call)) {
                cs.setString(1, "Mumbai");
                try (ResultSet rs = cs.executeQuery()) {
                    System.out.println("\nCallableStatement (city = Mumbai):");
                    while (rs.next()) {
                        System.out.println("  " + rs.getString("name") + " - " + rs.getDouble("marks"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}