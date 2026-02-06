package com.revworkforce.ui;

import com.revworkforce.model.*;
import com.revworkforce.service.*;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EmployeeMenu {

    private static final Logger logger =
            LogManager.getLogger(EmployeeMenu.class);

    private final Scanner sc = new Scanner(System.in);

    private final EmployeeService employeeService = new EmployeeService();
    private final LeaveService leaveService = new LeaveService();
    private final NotificationService notificationService = new NotificationService();
    private final PerformanceService performanceService = new PerformanceService();
    private final GoalService goalService = new GoalService();
    private final AnnouncementService announcementService = new AnnouncementService();

    public void showMenu(Employee loggedInUser) {

        String employeeId = loggedInUser.getEmployeeId();

        while (true) {
        	System.out.println("\n===== Employee Menu =====");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Change Password");
            System.out.println("4. View Leave Balance");
            System.out.println("5. Apply Leave");
            System.out.println("6. View Notifications");
            System.out.println("7. Submit Performance Review");
            System.out.println("8. Add Goals for Performance Review");
            System.out.println("9. View Updated Goal Status");
            System.out.println("10. View Performance Feedback");
            System.out.println("11. View Announcements");
            System.out.println("12. Logout");

            System.out.print("Enter choice: ");
            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                sc.nextLine(); // clear invalid input
                System.out.println("❌ Please enter a valid number.");
                continue;
            }
            sc.nextLine();


            switch (choice) {

                case 1:
                    viewProfile(employeeId);
                    break;

                case 2:
                    editProfile(employeeId);
                    break;

                case 3:
                    changePassword(employeeId);
                    break;

                case 4:
                    leaveService.viewLeaveBalance(employeeId);
                    break;

                case 5:
                    leaveService.applyLeave(employeeId);
                    break;

                case 6:
                    viewNotifications(employeeId);
                    break;

                case 7:
                    submitPerformanceReview(employeeId);
                    break;

                case 8:
                    addGoals(employeeId);
                    break;

                case 9:
                    viewGoalStatus(employeeId);
                    break;

                case 10:
                    viewPerformanceFeedback(employeeId);
                    break;

                case 11:
                    viewAnnouncements();
                    break;

                case 12:
                    System.out.println("Logged out successfully.");
                    logger.info("LOGOUT | employeeId={}", employeeId);
                    return;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    // ================= FEATURE METHODS =================

    private void viewProfile(String empId) {
        Employee e = employeeService.viewProfile(empId);
        System.out.println("\n===== My Profile =====");
        System.out.println("ID    : " + e.getEmployeeId());
        System.out.println("Name  : " + e.getFirstName());
        System.out.println("Email : " + e.getEmail());
        System.out.println("Phone : " + e.getPhone());
        System.out.println("Role  : " + e.getRole());
    }

    private void editProfile(String empId) {
        System.out.print("New Phone: ");
        String phone = sc.nextLine();
        System.out.print("New Address: ");
        String address = sc.nextLine();

        boolean updated =
                employeeService.updateProfile(empId, phone, address);

        System.out.println(updated ? "✅ Profile updated." : "❌ Update failed.");
    }

    private void changePassword(String empId) {
        System.out.print("Old Password: ");
        String oldPass = sc.nextLine();
        System.out.print("New Password: ");
        String newPass = sc.nextLine();

        boolean changed =
                employeeService.changePassword(empId, oldPass, newPass);

        System.out.println(changed
                ? "✅ Password changed."
                : "❌ Incorrect old password.");
    }

    private void submitPerformanceReview(String empId) {

        PerformanceReview pr = new PerformanceReview();
        pr.setEmployeeId(empId);

        System.out.print("Review Year: ");
        pr.setReviewYear(sc.nextInt());
        sc.nextLine();

        System.out.print("Self Assessment: ");
        pr.setSelfAssessment(sc.nextLine());

        System.out.print("Achievements: ");
        pr.setAchievements(sc.nextLine());

        System.out.print("Areas of Improvement: ");
        pr.setAreasOfImprovement(sc.nextLine());

        System.out.print("Self Rating (1–5): ");
        pr.setSelfRating(sc.nextInt());
        sc.nextLine();

        boolean ok = performanceService.submitReview(pr);

        System.out.println(ok ? "✅ Review submitted." : "❌ Submission failed.");
    }

    private void addGoals(String empId) {

        System.out.print("Review ID: ");
        int reviewId = sc.nextInt();
        sc.nextLine();

        System.out.print("Goal Description: ");
        String desc = sc.nextLine();

        System.out.print("Deadline (YYYY-MM-DD): ");
        String deadline = sc.nextLine().trim();

        if (!deadline.matches("\\d{4}-\\d{2}-\\d{2}")) {
            System.out.println("❌ Invalid date format. Use YYYY-MM-DD.");
            return;
        }

        System.out.print("Priority (HIGH/MEDIUM/LOW): ");
        String priority = sc.nextLine().trim().toUpperCase();

        if (!priority.equals("HIGH") &&
            !priority.equals("MEDIUM") &&
            !priority.equals("LOW")) {
            System.out.println("❌ Invalid priority.");
            return;
        }

        Goal g = new Goal();
        g.setReviewId(reviewId);
        g.setGoalDescription(desc);
        g.setDeadline(deadline);
        g.setPriority(priority);

        boolean added = goalService.addGoal(g);

        System.out.println(added ? "✅ Goal added." : "❌ Failed to add goal.");
    }

    private void viewGoalStatus(String empId) {

        List<Goal> goals = goalService.getGoalsForEmployee(empId);

        if (goals.isEmpty()) {
            System.out.println("No goals found.");
            return;
        }

        System.out.println("\n===== Goal Status =====");
        for (Goal g : goals) {
            System.out.println(
                g.getGoalDescription() +
                " | Status: " + g.getStatus()
            );
        }
    }

    private void viewPerformanceFeedback(String empId) {

        PerformanceReview pr =
                performanceService.getFeedback(empId);

        if (pr == null) {
            System.out.println("No feedback available.");
            return;
        }

        System.out.println("\n===== Performance Feedback =====");
        System.out.println("Manager Rating : " + pr.getManagerRating());
        System.out.println("Feedback       : " + pr.getManagerFeedback());
    }

    private void viewAnnouncements() {

        List<Announcement> list =
                announcementService.getAllAnnouncements();

        System.out.println("\n===== Company Announcements =====");

        if (list.isEmpty()) {
            System.out.println("No announcements available.");
            return;
        }

        for (Announcement a : list) {
            System.out.println(
                "[" + a.getCreatedAt() + "] "
                + a.getTitle() + " : "
                + a.getMessage()
            );
        }
    }

    private void viewNotifications(String employeeId) {

        List<Notification> list =
                notificationService.getMyNotifications(employeeId);

        System.out.println("\n===== Notifications =====");

        if (list.isEmpty()) {
            System.out.println("No notifications.");
            return;
        }

        for (Notification n : list) {
            System.out.println(
                "[" + n.getCreatedAt() + "] "
                + n.getTitle() + " - "
                + n.getMessage()
            );
        }

        notificationService.markAsRead(employeeId);
    }
}
