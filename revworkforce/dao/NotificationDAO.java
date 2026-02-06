package com.revworkforce.dao;

import com.revworkforce.model.Notification;
import com.revworkforce.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    public void sendNotification(
            String employeeId,
            String title,
            String message) {

        String sql = """
            INSERT INTO notifications
            (employee_id, title, message, created_at)
            VALUES (?, ?, ?, NOW())
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ps.setString(2, title);
            ps.setString(3, message);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Notification> getNotifications(String employeeId) {

        List<Notification> list = new ArrayList<>();

        String sql = """
            SELECT notification_id, title, message, created_at
            FROM notifications
            WHERE employee_id = ?
            ORDER BY created_at DESC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Notification n = new Notification();
                n.setNotificationId(rs.getInt("notification_id"));
                n.setTitle(rs.getString("title"));
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(
                	    rs.getTimestamp("created_at").toLocalDateTime()
                	);
                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void markAsRead(String employeeId) {

        String sql = """
            UPDATE notifications
            SET is_read = true
            WHERE employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
