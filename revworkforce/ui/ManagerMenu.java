package com.revworkforce.ui;

import com.revworkforce.model.Employee;
import com.revworkforce.model.Goal;
import com.revworkforce.model.PerformanceReview;
import com.revworkforce.service.AnnouncementService;
import com.revworkforce.service.EmployeeService;
import com.revworkforce.service.GoalService;
import com.revworkforce.service.LeaveService;
import com.revworkforce.service.PerformanceService;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ManagerMenu {

    private static final Logger logger =
            LogManager.getLogger(ManagerMenu.class);

    private final Scanner sc = new Scanner(System.in);

    private final EmployeeService employeeService = new EmployeeService();
    private final LeaveService leaveService = new LeaveService();
    private final PerformanceService performanceService = new PerformanceService();
    private final GoalService goalService = new GoalService();
    private final AnnouncementService announcementService = new AnnouncementService();

    // ===================== MAIN MENU =====================
    public void showMenu(Employee loggedInUser) {

        String managerId = loggedInUser.getEmployeeId();

        while (true) {

            System.out.println("\n===== Manager Menu =====");
            System.out.println("1. View Profile");
            System.out.println("2. View Pending Leave Requests");
            System.out.println("3. Approve / Reject Leave");
            System.out.println("4. View Submitted Performance Reviews");
            System.out.println("5. Review Performance");
            System.out.println("6. View Goals for Performance Review");
            System.out.println("7. Update Goal Status");
            System.out.println("8. View Team Members");
            System.out.println("9. View Announcements");
            System.out.println("10. Logout");

            System.out.print("Enter choice: ");
            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                sc.nextLine();
                System.out.println("❌ Enter a valid number.");
                continue;
            }
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewProfile(managerId);
                    break;

                case 2:
                    viewPendingLeaves(managerId);
                    break;

                case 3:
                    approveOrRejectLeave(managerId);
                    break;

                case 4:
                    viewSubmittedReviews();
                    break;

                case 5:
                    reviewPerformance(managerId);
                    break;

                case 6:
                    viewGoalsForReview();
                    break;

                case 7:
                    updateGoalStatus();
                    break;

                case 8:
                    viewTeamMembers(managerId);
                    break;

                case 9:
                    viewAnnouncements();
                    break;

                case 10:
                    System.out.println("Logged out successfully.");
                    logger.info("LOGOUT | managerId={}", managerId);
                    return;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }

    // ===================== FEATURES =====================

    private void viewProfile(String managerId) {
        Employee e = employeeService.viewProfile(managerId);

        System.out.println("\n===== My Profile =====");
        System.out.println("ID    : " + e.getEmployeeId());
        System.out.println("Name  : " + e.getFirstName());
        System.out.println("Email : " + e.getEmail());
        System.out.println("Role  : " + e.getRole());
    }

    private void viewPendingLeaves(String managerId) {
        leaveService.viewPendingLeaves(managerId);
    }

    private void approveOrRejectLeave(String managerId) {

        System.out.print("Enter Leave Request ID: ");
        int leaveId = sc.nextInt();
        sc.nextLine();

        System.out.print("Approve or Reject (APPROVED / REJECTED): ");
        String status = sc.nextLine().trim().toUpperCase();

        if (!status.equals("APPROVED") && !status.equals("REJECTED")) {
            System.out.println("❌ Invalid status. Use APPROVED or REJECTED.");
            return;
        }

        System.out.print("Comments: ");
        String comments = sc.nextLine();

        boolean updated = leaveService.approveOrRejectLeave(
                leaveId, status, managerId, comments
        );

        System.out.println(
                updated ? "✅ Leave updated successfully."
                        : "❌ Failed to update leave."
        );
    }

    private void viewSubmittedReviews() {

        List<PerformanceReview> reviews =
                performanceService.getSubmittedReviews();

        if (reviews.isEmpty()) {
            System.out.println("No submitted reviews.");
            return;
        }

        System.out.println("\n===== Submitted Performance Reviews =====");
        for (PerformanceReview pr : reviews) {
            System.out.println(
                "Review ID: " + pr.getReviewId() +
                " | Employee: " + pr.getEmployeeId() +
                " | Year: " + pr.getReviewYear() +
                " | Self Rating: " + pr.getSelfRating()
            );
        }
    }

    private void reviewPerformance(String managerId) {

        System.out.print("Enter Review ID: ");
        int reviewId = sc.nextInt();
        sc.nextLine();

        System.out.print("Manager Rating (1-5): ");
        int rating = sc.nextInt();
        sc.nextLine();

        System.out.print("Feedback: ");
        String feedback = sc.nextLine();

        boolean done = performanceService.reviewPerformance(
                reviewId, rating, feedback, managerId
        );

        System.out.println(
                done ? "✅ Performance reviewed."
                     : "❌ Failed to review performance."
        );
    }

    private void viewGoalsForReview() {

        System.out.print("Enter Review ID: ");
        int reviewId = sc.nextInt();
        sc.nextLine();

        List<Goal> goals =
                goalService.getGoalsByReview(reviewId);

        if (goals.isEmpty()) {
            System.out.println("No goals found.");
            return;
        }

        System.out.println("\n===== Goals =====");
        for (Goal g : goals) {
            System.out.println(
                g.getGoalId() + " | " +
                g.getGoalDescription() +
                " | Status: " + g.getStatus()
            );
        }
    }

    private void updateGoalStatus() {

        System.out.print("Enter Goal ID: ");
        int goalId = sc.nextInt();
        sc.nextLine();

        System.out.print("New Status (NOT_STARTED / IN_PROGRESS / COMPLETED): ");
        String status = sc.nextLine().toUpperCase();

        boolean updated =
                goalService.updateGoalStatus(goalId, status);

        System.out.println(
                updated ? "✅ Goal status updated."
                        : "❌ Failed to update goal."
        );
    }

    private void viewTeamMembers(String managerId) {

        List<Employee> team =
                employeeService.getTeamMembers(managerId);

        if (team.isEmpty()) {
            System.out.println("No team members.");
            return;
        }

        System.out.println("\n===== My Team =====");
        for (Employee e : team) {
            System.out.println(
                e.getEmployeeId() + " | " +
                e.getFirstName() + " | " +
                e.getDesignation()
            );
        }
    }

    private void viewAnnouncements() {

        System.out.println("\n===== Company Announcements =====");
        announcementService
                .getAllAnnouncements()
                .forEach(a ->
                        System.out.println(
                                "[" + a.getCreatedAt() + "] " +
                                a.getTitle() + " - " +
                                a.getMessage()
                        )
                );
    }
}
