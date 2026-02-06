package com.revworkforce.dao;

import com.revworkforce.model.PerformanceReview;
import com.revworkforce.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PerformanceReviewDAO {

    // ================= EMPLOYEE =================

    // Submit performance review
	
    public boolean submitReview(PerformanceReview pr) {

        String sql = """
            INSERT INTO performance_reviews
            (employee_id, review_year, self_assessment,
             achievements, areas_of_improvement,
             self_rating, status, created_at)
            VALUES (?, ?, ?, ?, ?, ?, 'SUBMITTED', NOW())
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pr.getEmployeeId());
            ps.setInt(2, pr.getReviewYear());
            ps.setString(3, pr.getSelfAssessment());
            ps.setString(4, pr.getAchievements());
            ps.setString(5, pr.getAreasOfImprovement());
            ps.setInt(6, pr.getSelfRating());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= MANAGER =================

    // View submitted reviews
    public List<PerformanceReview> getSubmittedReviews() {

        List<PerformanceReview> list = new ArrayList<>();

        String sql = """
            SELECT review_id, employee_id,
                   review_year, self_rating
            FROM performance_reviews
            WHERE status = 'SUBMITTED'
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PerformanceReview pr = new PerformanceReview();
                pr.setReviewId(rs.getInt("review_id"));
                pr.setEmployeeId(rs.getString("employee_id"));
                pr.setReviewYear(rs.getInt("review_year"));
                pr.setSelfRating(rs.getInt("self_rating"));
                list.add(pr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Review performance (approve & give feedback)
    public boolean reviewPerformance(
            int reviewId,
            int rating,
            String feedback,
            String managerId) {

        String sql = """
            UPDATE performance_reviews
            SET manager_rating = ?,
                manager_feedback = ?,
                status = 'REVIEWED',
                reviewed_by = ?,
                reviewed_at = NOW()
            WHERE review_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rating);
            ps.setString(2, feedback);
            ps.setString(3, managerId);
            ps.setInt(4, reviewId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= EMPLOYEE =================

    // View manager feedback
    public PerformanceReview getFeedback(String employeeId) {

        String sql = """
            SELECT manager_rating, manager_feedback
            FROM performance_reviews
            WHERE employee_id = ?
              AND status = 'REVIEWED'
            ORDER BY reviewed_at DESC
            LIMIT 1
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                PerformanceReview pr = new PerformanceReview();
                pr.setManagerRating(rs.getInt("manager_rating"));
                pr.setManagerFeedback(rs.getString("manager_feedback"));
                return pr;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
