package com.revworkforce.dao;

import com.revworkforce.model.LeaveBalance;
import com.revworkforce.model.LeaveRequest;
import com.revworkforce.model.LeaveType;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    // 📌 VIEW LEAVE BALANCE
    public List<LeaveBalance> getLeaveBalance(String employeeId) {

        List<LeaveBalance> list = new ArrayList<>();

        String sql = """
            SELECT lt.leave_name,
                   lb.total_leaves,
                   lb.used_leaves,
                   lb.remaining_leaves
            FROM leave_balance lb
            JOIN leave_types lt
              ON lb.leave_type_id = lt.leave_type_id
            WHERE lb.employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveBalance lb = new LeaveBalance();
                lb.setLeaveType(rs.getString("leave_name"));
                lb.setTotalLeaves(rs.getInt("total_leaves"));
                lb.setUsedLeaves(rs.getInt("used_leaves"));
                lb.setRemainingLeaves(rs.getInt("remaining_leaves"));
                list.add(lb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 📌 APPLY LEAVE
    public boolean applyLeave(String employeeId,
            int leaveTypeId,
            String startDate,
            String endDate,
            String reason) {

String sql = """
INSERT INTO leave_requests
(employee_id, leave_type_id, start_date, end_date, reason, status)
VALUES (?, ?, ?, ?, ?, 'PENDING')
""";

try (Connection conn = DBConnection.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {

ps.setString(1, employeeId);
ps.setInt(2, leaveTypeId);
ps.setString(3, startDate);
ps.setString(4, endDate);
ps.setString(5, reason);

return ps.executeUpdate() > 0;

} catch (Exception e) {
e.printStackTrace();
return false;
}
}

    
    public List<LeaveRequest> getPendingLeavesForManager(String managerId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql = """
            SELECT lr.leave_request_id, lr.employee_id,
                   lr.leave_type_id, lr.start_date,
                   lr.end_date, lr.reason
            FROM leave_requests lr
            JOIN employees e ON lr.employee_id = e.employee_id
            WHERE e.manager_id = ?
              AND lr.status = 'PENDING'
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();
                lr.setLeaveRequestId(rs.getInt("leave_request_id"));
                lr.setEmployeeId(rs.getString("employee_id"));
                lr.setLeaveTypeId(rs.getInt("leave_type_id"));
                lr.setStartDate(rs.getDate("start_date").toLocalDate());
                lr.setEndDate(rs.getDate("end_date").toLocalDate());
                lr.setReason(rs.getString("reason"));
                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean updateLeaveStatus(
            int leaveRequestId,
            String status,
            String managerId,
            String comments) {

        String sql = """
            UPDATE leave_requests
            SET status = ?, reviewed_by = ?,
                review_comments = ?, reviewed_on = NOW()
            WHERE leave_request_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, managerId);
            ps.setString(3, comments);
            ps.setInt(4, leaveRequestId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public void updateLeaveBalance(
            String employeeId,
            int leaveTypeId,
            int days) {

        String sql = """
            UPDATE leave_balance
            SET used_leaves = used_leaves + ?,
                remaining_leaves = remaining_leaves - ?
            WHERE employee_id = ? AND leave_type_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, days);
            ps.setInt(2, days);
            ps.setString(3, employeeId);
            ps.setInt(4, leaveTypeId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public int getLeaveDays(int leaveRequestId) {

        String sql = """
            SELECT DATEDIFF(end_date, start_date) + 1 AS days
            FROM leave_requests
            WHERE leave_request_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, leaveRequestId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("days");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public LeaveRequest getLeaveRequestById(int leaveRequestId) {

        LeaveRequest lr = null;

        String sql = """
            SELECT leave_request_id, employee_id, leave_type_id,
                   start_date, end_date
            FROM leave_requests
            WHERE leave_request_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, leaveRequestId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                lr = new LeaveRequest();
                lr.setLeaveRequestId(rs.getInt("leave_request_id"));
                lr.setEmployeeId(rs.getString("employee_id"));
                lr.setLeaveTypeId(rs.getInt("leave_type_id"));
                lr.setStartDate(rs.getDate("start_date").toLocalDate());
                lr.setEndDate(rs.getDate("end_date").toLocalDate());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lr;
    }
    
    public String getEmployeeIdByLeaveId(int leaveRequestId) {

        String employeeId = null;

        String sql = """
            SELECT employee_id
            FROM leave_requests
            WHERE leave_request_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, leaveRequestId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                employeeId = rs.getString("employee_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employeeId;
    }
    public List<LeaveRequest> getPendingLeaves(String managerId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql = """
            SELECT lr.leave_request_id,
                   lr.employee_id,
                   lt.leave_name,
                   lr.start_date,
                   lr.end_date
            FROM leave_requests lr
            JOIN leave_types lt
              ON lr.leave_type_id = lt.leave_type_id
            WHERE lr.status = 'PENDING'
              AND lr.employee_id IN (
                  SELECT employee_id
                  FROM employees
                  WHERE manager_id = ?
              )
            ORDER BY lr.applied_on
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();
                lr.setLeaveRequestId(rs.getInt("leave_request_id"));
                lr.setEmployeeId(rs.getString("employee_id"));
                lr.setLeaveType(rs.getString("leave_name"));
                lr.setStartDate(rs.getDate("start_date").toLocalDate());
                lr.setEndDate(rs.getDate("end_date").toLocalDate());

                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<LeaveType> getAllLeavePolicies() {
        List<LeaveType> list = new ArrayList<>();

        String sql = """
            SELECT leave_type_id, leave_name, description, max_per_year, is_active
            FROM leave_types
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LeaveType lt = new LeaveType();
                lt.setLeaveTypeId(rs.getInt("leave_type_id"));
                lt.setLeaveName(rs.getString("leave_name"));
                lt.setDescription(rs.getString("description"));
                lt.setMaxPerYear(rs.getInt("max_per_year"));
                lt.setActive(rs.getBoolean("is_active"));

                list.add(lt);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean updateLeaveQuota(int leaveTypeId, int maxPerYear) {

        String sql = """
            UPDATE leave_types
            SET max_per_year = ?
            WHERE leave_type_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maxPerYear);
            ps.setInt(2, leaveTypeId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    






}


