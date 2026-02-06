package com.revworkforce.main;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.model.Employee;
import com.revworkforce.ui.AdminMenu;
import com.revworkforce.ui.EmployeeMenu;
import com.revworkforce.ui.LoginMenu;
import com.revworkforce.ui.ManagerMenu;

public class RevWorkforceApp {

    public static void main(String[] args) {
    	
    	System.setProperty("log4j.configurationFile", "log4j2.xml");

        Logger logger = LogManager.getLogger(RevWorkforceApp.class);
        logger.info("RevWorkforce application started");
        LoginMenu loginMenu = new LoginMenu();
        
        Employee loggedInUser = loginMenu.showLogin();

        if (loggedInUser == null) {
            System.out.println("Exiting application...");
            return;
        }

        System.out.println("DEBUG: Routing role = " + loggedInUser.getRole());

        switch (loggedInUser.getRole().toUpperCase()) {

            case "EMPLOYEE":
                new EmployeeMenu().showMenu(loggedInUser);
                break;

            case "MANAGER":
                new ManagerMenu().showMenu(loggedInUser);
                break;

           case "ADMIN":
                new AdminMenu().showMenu(loggedInUser);
                break;

            default:
                System.out.println("❌ Unknown role: " + loggedInUser.getRole());
        }
    }
}
