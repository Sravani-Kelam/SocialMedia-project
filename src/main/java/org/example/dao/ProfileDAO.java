package org.example.dao;

import org.example.config.DBConnection;
import org.example.model.Profile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProfileDAO {
    private Connection conn = DBConnection.getInstance();

    public boolean save(Profile p) {
        String q = "INSERT INTO profiles(user_id,bio,location,website) VALUES(?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setInt(1, p.getUserId());
            ps.setString(2, p.getBio());
            ps.setString(3, p.getLocation());
            ps.setString(4, p.getWebsite());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public Profile getByUser(int userId) {
        String q = "SELECT * FROM profiles WHERE user_id=?";
        try (PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Profile p = new Profile();
                p.setId(rs.getInt("id"));
                p.setUserId(rs.getInt("user_id"));
                p.setBio(rs.getString("bio"));
                p.setLocation(rs.getString("location"));
                p.setWebsite(rs.getString("website"));
                return p;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}
