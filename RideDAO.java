package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;

public class RideDAO {

    // Book Ride
    public static boolean bookRide(int userId, String pickup, String destination) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO rides(user_id,pickup,destination,status) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setString(2, pickup);
            ps.setString(3, destination);
            ps.setString(4, "Booked");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
