package com.revworkforce.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.revworkforce.model.PerformanceReview;
import com.revworkforce.service.PerformanceService;

public class PerformanceServiceTest {

    PerformanceService service = new PerformanceService();

    @Test
    void testSubmitReview() {

        PerformanceReview pr = new PerformanceReview();
        pr.setEmployeeId("EMP01");
        pr.setReviewYear(2026);
        pr.setSelfAssessment("Good");
        pr.setAchievements("Completed goals");
        pr.setAreasOfImprovement("Time mgmt");
        pr.setSelfRating(4);

        assertTrue(service.submitReview(pr));
    }
}
