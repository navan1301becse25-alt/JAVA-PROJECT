package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import database.DBConnection;
import model.Camp;

public class CampDAO {

    // VIEW ALL CAMPS

    public ArrayList<Camp> getAllCamps() {

        ArrayList<Camp> camps = new ArrayList<>();

        String query = "SELECT * FROM camps";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Camp camp = new Camp(
                    rs.getInt("camp_id"),
                    rs.getString("camp_name"),
                    rs.getDate("camp_date"),
                    rs.getString("location"),
                    rs.getString("doctor_name"),
                    rs.getString("description")
                );

                camps.add(camp);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Camp Error: " + e.getMessage());
        }

        return camps;
    }

    // ADD NEW CAMP

    public boolean addCamp(Camp camp) {

        String query = "INSERT INTO camps " +
                       "(camp_name, camp_date, location, doctor_name, description) " +
                       "VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, camp.getCampName());
            ps.setDate(2, camp.getCampDate());
            ps.setString(3, camp.getLocation());
            ps.setString(4, camp.getDoctorName());
            ps.setString(5, camp.getDescription());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            System.out.println("Add Camp Error: " + e.getMessage());

            return false;
        }
    }

    // UPDATE CAMP

    public boolean updateCamp(Camp camp) {

        String query = "UPDATE camps SET camp_name = ?, camp_date = ?, " +
                       "location = ?, doctor_name = ?, description = ? " +
                       "WHERE camp_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, camp.getCampName());
            ps.setDate(2, camp.getCampDate());
            ps.setString(3, camp.getLocation());
            ps.setString(4, camp.getDoctorName());
            ps.setString(5, camp.getDescription());
            ps.setInt(6, camp.getCampId());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            System.out.println("Update Camp Error: " + e.getMessage());

            return false;
        }
    }

    // DELETE CAMP

    public boolean deleteCamp(int campId) {

        String query = "DELETE FROM camps WHERE camp_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, campId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {

            System.out.println("Delete Camp Error: " + e.getMessage());

            return false;
        }
    }
}