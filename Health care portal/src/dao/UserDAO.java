package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DBConnection;
import model.User;

public class UserDAO {

    // USER REGISTRATION

    public boolean registerUser(User user) {

        String query = "INSERT INTO users (name, email, password, phone) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (SQLException | ClassNotFoundException e) {

            System.out.println("Registration Error: " + e.getMessage());

            return false;
        }
    }

    // USER LOGIN

    public boolean loginUser(String email, String password) {

        String query = "SELECT * FROM users WHERE email = ? AND password = ?";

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

        } catch (SQLException | ClassNotFoundException e) {

            System.out.println("Login Error: " + e.getMessage());

            return false;
        }
    }

    // GET USER ID

    public int getUserId(String email, String password) {

        String query = "SELECT user_id FROM users WHERE email = ? AND password = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int userId = rs.getInt("user_id");

                rs.close();
                ps.close();
                con.close();

                return userId;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException | ClassNotFoundException e) {

            System.out.println("User ID Error: " + e.getMessage());
        }

        return -1;
    }
}