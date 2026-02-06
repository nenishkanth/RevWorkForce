package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.Goal;
import com.revworkforce.util.DBConnection;

public class GoalDAO {

	public boolean addGoal(Goal goal) {

		String sql = """
			    INSERT INTO goals
			    (review_id, goal_description, deadline, priority, status)
			    VALUES (?, ?, ?, ?, 'NOT_STARTED')
			""";


	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, goal.getReviewId());
	        ps.setString(2, goal.getGoalDescription());
	        ps.setDate(3, java.sql.Date.valueOf(goal.getDeadline()));
	        ps.setString(4, goal.getPriority());

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	    public List<Goal> getGoalsByReview(int reviewId) {

	        List<Goal> list = new ArrayList<>();

	        String sql = "SELECT * FROM goals WHERE review_id = ?";

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, reviewId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Goal g = new Goal();
	                g.setGoalId(rs.getInt("goal_id"));
	                g.setGoalDescription(rs.getString("goal_description"));
	                g.setStatus(rs.getString("status"));
	                list.add(g);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	    public List<Goal> getGoalsForEmployee(String employeeId) {

	        List<Goal> goals = new ArrayList<>();

	        String sql = """
	            SELECT g.goal_id,
	                   g.goal_description,
	                   g.status
	            FROM goals g
	            JOIN performance_reviews pr
	              ON g.review_id = pr.review_id
	            WHERE pr.employee_id = ?
	            ORDER BY g.goal_id
	        """;

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, employeeId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Goal g = new Goal();
	                g.setGoalId(rs.getInt("goal_id"));
	                g.setGoalDescription(rs.getString("goal_description"));
	                g.setStatus(rs.getString("status"));
	                goals.add(g);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return goals;
	    }
	    public boolean updateGoalStatus(int goalId, String status) {

	        String sql = """
	            UPDATE goals
	            SET status = ?
	            WHERE goal_id = ?
	        """;

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, status);
	            ps.setInt(2, goalId);

	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }


	}



