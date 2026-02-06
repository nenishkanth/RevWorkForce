package com.revworkforce.ui;

import com.revworkforce.model.Employee;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.revworkforce.service.AuthService;

import java.util.Scanner;

public class LoginMenu {

    private AuthService authService = new AuthService();
    private static final Logger logger =
            LogManager.getLogger(LoginMenu.class);


    public Employee showLogin() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== RevWorkForce Login =====");
        System.out.print("Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Employee employee = authService.authenticate(empId, password);

        if (employee == null) {
            System.out.println("❌ Invalid credentials!");
            logger.warn("LOGIN FAILED | employeeId={}", empId);
        } else {
            System.out.println("✅ Welcome " + employee.getFirstName());
            System.out.println("DEBUG ROLE = " + employee.getRole());
            logger.info("LOGIN SUCCESS | employeeId={} | role={}",
                    empId, employee.getRole());
        }

        return employee;
    }
}
