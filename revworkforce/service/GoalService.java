package com.revworkforce.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.dao.GoalDAO;
import com.revworkforce.model.Goal;

public class GoalService {

    private GoalDAO dao = new GoalDAO();
    private static final Logger logger =
            LogManager.getLogger(GoalService.class);

    private final GoalDAO goalDAO = new GoalDAO();

    public boolean addGoal(Goal goal) {

        boolean added = goalDAO.addGoal(goal);

        if (added) {
            logger.info(
                "GOAL ADDED | reviewId={} | priority={}",
                goal.getReviewId(),
                goal.getPriority()
            );
        } else {
            logger.warn(
                "GOAL ADD FAILED | reviewId={}",
                goal.getReviewId()
            );
        }
        return added;
    }


    public List<Goal> getGoalsByReview(int reviewId) {
        return dao.getGoalsByReview(reviewId);
    }
    public List<Goal> getGoalsForEmployee(String employeeId) {

        logger.info("VIEW GOALS | employeeId={}", employeeId);

        return goalDAO.getGoalsForEmployee(employeeId);
    }
    public boolean updateGoalStatus(int goalId, String status) {

        boolean updated = goalDAO.updateGoalStatus(goalId, status);

        if (updated) {
            logger.info("GOAL STATUS UPDATED | goalId={} | status={}",
                    goalId, status);
        } else {
            logger.warn("GOAL STATUS UPDATE FAILED | goalId={}",
                    goalId);
        }

        return updated;
    }


    
}

