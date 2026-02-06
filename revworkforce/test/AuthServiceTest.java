package com.revworkforce.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.revworkforce.model.Employee;
import com.revworkforce.service.AuthService;

public class AuthServiceTest {

    AuthService authService = new AuthService();

    @Test
    void testValidLogin() {
        Employee emp = authService.authenticate("EMP01", "emp1234");
        assertNotNull(emp);
        assertEquals("EMPLOYEE", emp.getRole());
    }

    @Test
    void testInvalidLogin() {
        Employee emp = authService.authenticate("EMP01", "wrong");
        assertNull(emp);
    }
}
