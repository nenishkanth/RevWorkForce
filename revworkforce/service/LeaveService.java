package com.revworkforce.service;

import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.LeaveBalance;
import com.revworkforce.model.LeaveRequest;
import com.revworkforce.model.LeaveType;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LeaveService {

    private static final Logger logger =
            LogManager.getLogger(LeaveService.class);

    private final LeaveDAO leaveDAO = new LeaveDAO();
    private final NotificationDAO notificationDAO = new NotificationDAO();
    private final Scanner sc = new Scanner(System.in);

    // 👀 VIEW LEAVE BALANCE
    public void viewLeaveBalance(String employeeId) {

        List<LeaveBalance> balances =
                leaveDAO.getLeaveBalance(employeeId);

        System.out.println("\n===== Leave Balance =====");

        if (balances.isEmpty()) {
            System.out.println("No leave balance found.");
            return;
        }

        for (LeaveBalance lb : balances) {
            System.out.println(
                lb.getLeaveType() +
                " | Total: " + lb.getTotalLeaves() +
                " | Used: " + lb.getUsedLeaves() +
                " | Remaining: " + lb.getRemainingLeaves()
            );
        }

        logger.info("VIEW LEAVE BALANCE | employeeId={}", employeeId);
    }

    // 📝 APPLY LEAVE
    public void applyLeave(String employeeId) {

        Scanner sc = new Scanner(System.in);

        // 1️⃣ SHOW LEAVE TYPES FIRST
        List<LeaveType> leaveTypes = getLeavePolicies();

        if (leaveTypes.isEmpty()) {
            System.out.println("No leave types configured.");
            return;
        }

        System.out.println("\n===== Available Leave Types =====");
        System.out.printf("%-5s %-20s %-10s%n",
                "ID", "Leave Name", "Max/Year");

        for (LeaveType lt : leaveTypes) {
            if (lt.isActive()) {
                System.out.printf("%-5d %-20s %-10d%n",
                        lt.getLeaveTypeId(),
                        lt.getLeaveName(),
                        lt.getMaxPerYear());
            }
        }

        // 2️⃣ ASK FOR INPUT
        System.out.print("\nEnter Leave Type ID: ");
        int leaveTypeId = sc.nextInt();
        sc.nextLine();

        System.out.print("Start Date (YYYY-MM-DD): ");
        String startDate = sc.nextLine();

        System.out.print("End Date (YYYY-MM-DD): ");
        String endDate = sc.nextLine();

        System.out.print("Reason: ");
        String reason = sc.nextLine();

        // 3️⃣ SAVE LEAVE REQUEST
        boolean applied =
                leaveDAO.applyLeave(
                        employeeId,
                        leaveTypeId,
                        startDate,
                        endDate,
                        reason
                );

        if (applied) {
            logger.info("LEAVE APPLIED | employeeId={} | leaveTypeId={}",
                    employeeId, leaveTypeId);
            System.out.println("✅ Leave applied successfully!");
        } else {
            System.out.println("❌ Failed to apply leave.");
        }
    }

    
    public boolean approveOrRejectLeave(
            int leaveRequestId,
            String status,
            String managerId,
            String comments) {

        boolean updated =
                leaveDAO.updateLeaveStatus(
                    leaveRequestId, status, managerId, comments);

        if (!updated) {
            logger.warn("LEAVE UPDATE FAILED | leaveId={}", leaveRequestId);
            return false;
        }

        if ("APPROVED".equals(status)) {

            int days = leaveDAO.getLeaveDays(leaveRequestId);

            LeaveRequest lr =
                    leaveDAO.getLeaveRequestById(leaveRequestId);

            leaveDAO.updateLeaveBalance(
                    lr.getEmployeeId(),
                    lr.getLeaveTypeId(),
                    days
            );

            notificationDAO.sendNotification(
                    lr.getEmployeeId(),
                    "Leave Approved",
                    "Your leave request (" + days + " days) has been approved."
            );
        } else {
            notificationDAO.sendNotification(
                    leaveDAO.getEmployeeIdByLeaveId(leaveRequestId),
                    "Leave Rejected",
                    "Your leave request was rejected."
            );
        }

        logger.info("LEAVE {} | leaveId={} | manager={}",
                status, leaveRequestId, managerId);

        return true;
    }
    public void viewPendingLeaves(String managerId) {

        logger.info("VIEW PENDING LEAVES | managerId={}", managerId);

        List<LeaveRequest> list =
                leaveDAO.getPendingLeaves(managerId);

        if (list.isEmpty()) {
            System.out.println("No pending leave requests.");
            return;
        }

        System.out.println("\n===== Pending Leave Requests =====");
        for (LeaveRequest lr : list) {
            System.out.println(
                "Leave ID: " + lr.getLeaveRequestId() +
                " | Employee: " + lr.getEmployeeId() +
                " | Type: " + lr.getLeaveType() +
                " | From: " + lr.getStartDate() +
                " | To: " + lr.getEndDate()
            );
        }
    }
    public List<LeaveType> getLeavePolicies() {

        logger.info("ADMIN VIEW LEAVE POLICIES");

        return leaveDAO.getAllLeavePolicies();
    }

    // ================= ADMIN – UPDATE LEAVE QUOTA =================
    public boolean updateLeaveQuota(int leaveTypeId, int maxPerYear) {

        boolean updated =
                leaveDAO.updateLeaveQuota(leaveTypeId, maxPerYear);

        if (updated) {
            logger.info(
                "LEAVE POLICY UPDATED | leaveTypeId={} | maxPerYear={}",
                leaveTypeId, maxPerYear
            );
        } else {
            logger.warn(
                "LEAVE POLICY UPDATE FAILED | leaveTypeId={}",
                leaveTypeId
            );
        }
        return updated;
    }



}
