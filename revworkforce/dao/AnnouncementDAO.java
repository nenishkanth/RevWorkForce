package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.Announcement;
import com.revworkforce.util.DBConnection;

public class AnnouncementDAO {

    public List<Announcement> getAllAnnouncements() {

        List<Announcement> list = new ArrayList<>();

        String sql = """
            SELECT announcement_id, title, message, created_at
            FROM announcements
            ORDER BY created_at DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Announcement a = new Announcement();
                a.setAnnouncementId(rs.getInt("announcement_id"));
                a.setTitle(rs.getString("title"));
                a.setMessage(rs.getString("message"));
                a.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addAnnouncement(String title, String message) {

        String sql = """
            INSERT INTO announcements
            (title, message, created_at)
            VALUES (?, ?, NOW())
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, message);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // ================= INSERT ANNOUNCEMENT =================
    public boolean insertAnnouncement(String title,
            String message,
            String createdBy) {

    	String sql = """
    			INSERT INTO announcements
    			(title, message, created_by)
    			VALUES (?, ?, ?)
    			""";

    	try (Connection conn = DBConnection.getConnection();
    			PreparedStatement ps = conn.prepareStatement(sql)) {

    		ps.setString(1, title);
    		ps.setString(2, message);
    		ps.setString(3, createdBy);

    		return ps.executeUpdate() > 0;

    	} catch (Exception e) {
    		e.printStackTrace();
    		return false;
    	}
    }

}
