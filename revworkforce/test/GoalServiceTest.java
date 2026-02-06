package com.revworkforce.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.revworkforce.service.GoalService;

public class GoalServiceTest {

    GoalService goalService = new GoalService();

    @Test
    void testUpdateGoalStatus() {
        assertTrue(goalService.updateGoalStatus(1, "COMPLETED"));
    }
}
