package com.revworkforce.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;

public class AuthService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    private static final Logger logger =
            LogManager.getLogger(AuthService.class);

    public Employee authenticate(String employeeId, String password) {

        Employee emp = employeeDAO.authenticate(employeeId, password);

        if (emp != null) {
            logger.info("LOGIN SUCCESS | employeeId={} | role={}",
                    employeeId, emp.getRole());
        } else {
            logger.warn("LOGIN FAILED | employeeId={}", employeeId);
        }
        return emp;
    }
}

