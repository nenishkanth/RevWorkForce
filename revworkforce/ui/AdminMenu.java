package com.revworkforce.ui;

import com.revworkforce.model.Employee;
import com.revworkforce.model.LeaveType;
import com.revworkforce.service.*;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AdminMenu {

    private static final Logger logger =
            LogManager.getLogger(AdminMenu.class);

    private final Scanner sc = new Scanner(System.in);

    private final EmployeeService employeeService = new EmployeeService();
    private final LeaveService leaveService = new LeaveService();
    private final AnnouncementService announcementService = new AnnouncementService();
    private final ReportService reportService = new ReportService();

    public void showMenu(Employee admin) {
    	String adminId = admin.getEmployeeId();

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Activate / Deactivate Employee");
            System.out.println("5. Manage Leave Policies");
            System.out.println("6. Manage Holiday Calendar");
            System.out.println("7. Generate Reports");
            System.out.println("8. Post Announcement");
            System.out.println("9. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewAllEmployees();
                    break;

                case 3:
                    updateEmployee();
                    break;

                case 4:
                    updateEmployeeStatus();
                    break;

                case 5:
                    manageLeavePolicies();
                    break;

                case 6:
                    manageHolidayCalendar();
                    break;

                case 7:
                    generateReports();
                    break;

                case 8:
                    postAnnouncement(adminId);
                    break;

                case 9:
                    logger.info("ADMIN LOGOUT");
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }

    // ===================== FEATURES =====================

    private void addEmployee() {

        Employee emp = new Employee();

        System.out.print("Employee ID: ");
        emp.setEmployeeId(sc.nextLine());

        System.out.print("First Name: ");
        emp.setFirstName(sc.nextLine());

        System.out.print("Email: ");
        emp.setEmail(sc.nextLine());

        System.out.print("Password: ");
        emp.setPassword(sc.nextLine());

        System.out.print("Role (EMPLOYEE / MANAGER / ADMIN): ");
        emp.setRole(sc.nextLine().toUpperCase());

        System.out.print("Manager ID (or blank): ");
        emp.setManagerId(sc.nextLine());

        boolean added = employeeService.addEmployee(emp);

        System.out.println(
            added ? "✅ Employee added." : "❌ Failed to add employee."
        );
    }

    private void viewAllEmployees() {

        List<Employee> list = employeeService.getAllEmployees();

        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\nID     Name     Email              Role      Active");
        System.out.println("--------------------------------------------------");

        for (Employee e : list) {
            System.out.printf("%-6s %-8s %-18s %-8s %-6s%n",
                    e.getEmployeeId(),
                    e.getFirstName(),
                    e.getEmail(),
                    e.getRole(),
                    e.isActive());
        }
    }

    private void updateEmployee() {

        Employee emp = new Employee();

        System.out.print("Employee ID: ");
        emp.setEmployeeId(sc.nextLine());

        System.out.print("New Email: ");
        emp.setEmail(sc.nextLine());

        System.out.print("New Phone: ");
        emp.setPhone(sc.nextLine());

        System.out.print("New Address: ");
        emp.setAddress(sc.nextLine());

        System.out.print("New Designation: ");
        emp.setDesignation(sc.nextLine());

        boolean updated = employeeService.updateEmployee(emp);

        System.out.println(
            updated ? "✅ Employee updated." : "❌ Update failed."
        );
    }

    private void updateEmployeeStatus() {

        System.out.print("Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Activate employee? (true / false): ");
        boolean isActive = sc.nextBoolean();
        sc.nextLine();

        boolean updated =
                employeeService.updateEmployeeStatus(empId, isActive);

        System.out.println(
            updated ? "✅ Status updated." : "❌ Failed to update status."
        );
    }

    private void manageLeavePolicies() {

        List<LeaveType> policies = leaveService.getLeavePolicies();

        System.out.println("\nID   Leave Type     Max/Year");
        System.out.println("----------------------------");

        for (LeaveType lt : policies) {
            System.out.printf("%-4d %-14s %-5d%n",
                    lt.getLeaveTypeId(),
                    lt.getLeaveName(),
                    lt.getMaxPerYear());
        }

        System.out.print("\nEnter Leave Type ID to update quota: ");
        int id = sc.nextInt();

        System.out.print("New Max Per Year: ");
        int quota = sc.nextInt();
        sc.nextLine();

        boolean updated = leaveService.updateLeaveQuota(id, quota);

        System.out.println(
            updated ? "✅ Leave policy updated." : "❌ Update failed."
        );
    }

    private void manageHolidayCalendar() {
        System.out.println("📅 Holiday calendar feature coming soon.");
    }

    private void generateReports() {
        reportService.generateAllReports();
    }

    
    private void postAnnouncement(String adminId) {

        sc.nextLine(); // safety

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Message: ");
        String message = sc.nextLine();

        boolean posted =
                announcementService.postAnnouncement(title, message, adminId);

        if (posted) {
            System.out.println("✅ Announcement posted successfully!");
        } else {
            System.out.println("❌ Failed to post.");
        }
    }

}
