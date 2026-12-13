package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import database.DBConnection;
import model.MyRegistration;

public class RegistrationDAO {

    // REGISTER FOR HEALTH CAMP

    public boolean registerForCamp(int userId, int campId) {

        String query = "INSERT INTO registrations " +
                       "(user_id, camp_id, registration_date) " +
                       "VALUES (?, ?, CURDATE())";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, campId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            System.out.println("Registration Error: " + e.getMessage());

            return false;
        }
    }

    // VIEW MY REGISTRATIONS

    public ArrayList<MyRegistration> getMyRegistrations(int userId) {

        ArrayList<MyRegistration> registrations = new ArrayList<>();

        String query = "SELECT r.registration_id, c.camp_name, " +
                       "c.camp_date, c.location, c.doctor_name, " +
                       "r.registration_date " +
                       "FROM registrations r " +
                       "JOIN camps c ON r.camp_id = c.camp_id " +
                       "WHERE r.user_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MyRegistration registration = new MyRegistration(

                    rs.getInt("registration_id"),
                    rs.getString("camp_name"),
                    rs.getDate("camp_date"),
                    rs.getString("location"),
                    rs.getString("doctor_name"),
                    rs.getDate("registration_date")
                );

                registrations.add(registration);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        return registrations;
    }

    // CANCEL REGISTRATION

    public boolean cancelRegistration(int registrationId, int userId) {

        String query = "DELETE FROM registrations " +
                       "WHERE registration_id = ? AND user_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, registrationId);
            ps.setInt(2, userId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            System.out.println("Cancellation Error: " + e.getMessage());

            return false;
        }
    }
}