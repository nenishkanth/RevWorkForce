package com.revworkforce.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.revworkforce.service.LeaveService;

public class LeaveServiceTest {

    LeaveService leaveService = new LeaveService();

    @Test
    void testApproveLeave() {
        boolean result =
            leaveService.approveOrRejectLeave(
                1, "APPROVED", "MGR01", "OK");

        assertTrue(result);
    }
}
