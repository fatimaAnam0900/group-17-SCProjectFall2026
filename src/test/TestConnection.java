package test;

import db.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Temporary class to check that Java can talk to the database.
// Run this file once. You can delete it after Step 2 is complete.
public class TestConnection {

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM users")) {

            rs.next();
            System.out.println("Connected successfully!");
            System.out.println("Users in database: " + rs.getInt(1));

        } catch (SQLException e) {
            System.out.println("Connection FAILED: " + e.getMessage());
        }
    }
}
