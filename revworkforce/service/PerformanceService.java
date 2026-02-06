package com.revworkforce.service;

import com.revworkforce.dao.PerformanceReviewDAO;
import com.revworkforce.model.PerformanceReview;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PerformanceService {

    private static final Logger logger =
            LogManager.getLogger(PerformanceService.class);

    private final PerformanceReviewDAO performanceDAO =
            new PerformanceReviewDAO();
    private final PerformanceReviewDAO reviewDAO =
            new PerformanceReviewDAO();

    // ================= EMPLOYEE =================

    // Submit performance review
    public boolean submitReview(PerformanceReview pr) {

        boolean submitted = performanceDAO.submitReview(pr);

        if (submitted) {
            logger.info(
                "PERFORMANCE REVIEW SUBMITTED | employeeId={} | year={}",
                pr.getEmployeeId(), pr.getReviewYear()
            );
        } else {
            logger.warn(
                "PERFORMANCE REVIEW SUBMIT FAILED | employeeId={}",
                pr.getEmployeeId()
            );
        }

        return submitted;
    }

    // Employee views manager feedback
    public PerformanceReview getFeedback(String employeeId) {
        logger.info("VIEW PERFORMANCE FEEDBACK | employeeId={}", employeeId);
        return reviewDAO.getFeedback(employeeId);
    }

    // ================= MANAGER =================

    // View all submitted reviews
    public List<PerformanceReview> getSubmittedReviews() {

        logger.info("VIEW SUBMITTED PERFORMANCE REVIEWS");

        return performanceDAO.getSubmittedReviews();
    }

    // Review employee performance
    public boolean reviewPerformance(
            int reviewId,
            int rating,
            String feedback,
            String managerId) {

        boolean reviewed =
                performanceDAO.reviewPerformance(
                        reviewId, rating, feedback, managerId
                );

        if (reviewed) {
            logger.info(
                "PERFORMANCE REVIEWED | reviewId={} | managerId={}",
                reviewId, managerId
            );
        } else {
            logger.warn(
                "PERFORMANCE REVIEW FAILED | reviewId={} | managerId={}",
                reviewId, managerId
            );
        }

        return reviewed;
    }
}
