package com.revworkforce.service;

import java.util.List;
import com.revworkforce.model.LeaveType;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.model.Employee;

public class EmployeeService {

    private static final Logger logger =
            LogManager.getLogger(EmployeeService.class);

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    // LOGIN
    public Employee login(String employeeId, String password) {

        Employee emp = employeeDAO.authenticate(employeeId, password);

        if (emp != null) {
            logger.info("LOGIN SUCCESS | employeeId={} | role={}",
                    employeeId, emp.getRole());
        } else {
            logger.warn("LOGIN FAILED | employeeId={}", employeeId);
        }
        return emp;
    }

    // VIEW PROFILE
    public Employee viewProfile(String employeeId) {
        logger.info("VIEW PROFILE | employeeId={}", employeeId);
        return employeeDAO.getEmployeeProfile(employeeId);
    }

    // EDIT PROFILE
    public boolean editProfile(String employeeId, String phone, String address) {

        boolean updated =
                employeeDAO.updateProfile(employeeId, phone, address);

        if (updated) {
            logger.info("PROFILE UPDATED | employeeId={}", employeeId);
        } else {
            logger.warn("PROFILE UPDATE FAILED | employeeId={}", employeeId);
        }
        return updated;
    }

    // CHANGE PASSWORD
    public boolean changePassword(
            String employeeId, String oldPwd, String newPwd) {

        boolean updated =
                employeeDAO.changePassword(employeeId, oldPwd, newPwd);

        if (updated) {
            logger.info("PASSWORD CHANGED | employeeId={}", employeeId);
        } else {
            logger.warn("PASSWORD CHANGE FAILED | employeeId={}", employeeId);
        }
        return updated;
    }

    // ADMIN – VIEW ALL
    public List<Employee> getAllEmployees() {
        logger.info("ADMIN VIEW ALL EMPLOYEES");
        return employeeDAO.getAllEmployees();
    }

    // ADMIN – ACTIVATE / DEACTIVATE
    public boolean updateEmployeeStatus(String employeeId, boolean isActive) {

        boolean updated =
                employeeDAO.updateEmployeeStatus(employeeId, isActive);

        if (updated) {
            logger.info("EMPLOYEE STATUS UPDATED | employeeId={} | active={}",
                    employeeId, isActive);
        } else {
            logger.warn("EMPLOYEE STATUS UPDATE FAILED | employeeId={}",
                    employeeId);
        }
        return updated;
    }
    
    public List<Employee> getTeamMembers(String managerId) {

        logger.info("VIEW TEAM MEMBERS | managerId={}", managerId);

        return employeeDAO.getTeamMembers(managerId);
    }
    
 // ADMIN – ADD EMPLOYEE
    public boolean addEmployee(Employee emp) {

        boolean added = employeeDAO.addEmployee(emp);

        if (added) {
            logger.info("EMPLOYEE ADDED | employeeId={} | role={}",
                    emp.getEmployeeId(), emp.getRole());
        } else {
            logger.warn("EMPLOYEE ADD FAILED | employeeId={}",
                    emp.getEmployeeId());
        }
        return added;
    }

    // ADMIN – UPDATE EMPLOYEE DETAILS
    public boolean updateEmployee(Employee emp) {

        boolean updated = employeeDAO.updateEmployee(emp);

        if (updated) {
            logger.info("EMPLOYEE UPDATED | employeeId={}",
                    emp.getEmployeeId());
        } else {
            logger.warn("EMPLOYEE UPDATE FAILED | employeeId={}",
                    emp.getEmployeeId());
        }
        return updated;
    }
    public boolean updateProfile(String employeeId,
            String phone,
            String address) {
return editProfile(employeeId, phone, address);
}
    

}

