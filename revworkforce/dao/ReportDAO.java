package com.revworkforce.dao;

import com.revworkforce.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class ReportDAO {

    public int getTotalEmployees() {

        String sql = "SELECT COUNT(*) FROM employees";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Map<String, Integer> getEmployeeStatusCount() {

        Map<String, Integer> map = new HashMap<>();

        String sql = """
            SELECT is_active, COUNT(*)
            FROM employees
            GROUP BY is_active
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String status =
                        rs.getBoolean(1) ? "ACTIVE" : "INACTIVE";
                map.put(status, rs.getInt(2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public Map<String, Integer> getEmployeesByDepartment() {

        Map<String, Integer> map = new HashMap<>();

        String sql = """
            SELECT d.department_name, COUNT(*)
            FROM employees e
            LEFT JOIN departments d
              ON e.department_id = d.department_id
            GROUP BY d.department_name
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                map.put(
                    rs.getString("department_name"),
                    rs.getInt(2)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public Map<String, Integer> getLeaveStatusSummary() {

        Map<String, Integer> map = new HashMap<>();

        String sql = """
            SELECT status, COUNT(*)
            FROM leave_requests
            GROUP BY status
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                map.put(
                    rs.getString("status"),
                    rs.getInt(2)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }
}
