package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class AdminDAO {

    // ADMIN LOGIN

    public boolean loginAdmin(String email, String password) {

        String query = "SELECT * FROM admins WHERE email = ? AND password = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean result = rs.next();

            rs.close();
            ps.close();
            con.close();

            return result;

        } catch (Exception e) {

            System.out.println("Admin Login Error: " + e.getMessage());

            return false;
        }
    }
}