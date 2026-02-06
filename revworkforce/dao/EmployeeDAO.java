package com.revworkforce.dao;

import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // 🔐 LOGIN / AUTHENTICATION
    public Employee authenticate(String employeeId, String password) {

        String sql = """
            SELECT employee_id, first_name, role, manager_id, is_active
            FROM employees
            WHERE employee_id = ? AND password = ? AND is_active = true
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getString("employee_id"));
                emp.setFirstName(rs.getString("first_name"));
                emp.setRole(rs.getString("role"));
                emp.setManagerId(rs.getString("manager_id"));
                emp.setActive(rs.getBoolean("is_active"));
                return emp;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 👤 VIEW PROFILE
    public Employee getEmployeeProfile(String employeeId) {

        String sql = """
            SELECT employee_id, first_name, last_name, email,
                   phone, address, designation, role, manager_id, is_active
            FROM employees
            WHERE employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employeeId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getString("employee_id"));
                emp.setFirstName(rs.getString("first_name"));
                emp.setLastName(rs.getString("last_name"));
                emp.setEmail(rs.getString("email"));
                emp.setPhone(rs.getString("phone"));
                emp.setAddress(rs.getString("address"));
                emp.setDesignation(rs.getString("designation"));
                emp.setRole(rs.getString("role"));
                emp.setManagerId(rs.getString("manager_id"));
                emp.setActive(rs.getBoolean("is_active"));
                return emp;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ✏️ EDIT PROFILE
    public boolean updateProfile(String employeeId, String phone, String address) {

        String sql = """
            UPDATE employees
            SET phone = ?, address = ?, updated_at = NOW()
            WHERE employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, address);
            ps.setString(3, employeeId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔑 CHANGE PASSWORD
    public boolean changePassword(String employeeId, String oldPwd, String newPwd) {

        String sql = """
            UPDATE employees
            SET password = ?, updated_at = NOW()
            WHERE employee_id = ? AND password = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPwd);
            ps.setString(2, employeeId);
            ps.setString(3, oldPwd);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 👥 ADMIN – VIEW ALL EMPLOYEES
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        String sql = """
            SELECT employee_id, first_name, email,
                   designation, role, manager_id, is_active
            FROM employees
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getString("employee_id"));
                emp.setFirstName(rs.getString("first_name"));
                emp.setEmail(rs.getString("email"));
                emp.setDesignation(rs.getString("designation"));
                emp.setRole(rs.getString("role"));
                emp.setManagerId(rs.getString("manager_id"));
                emp.setActive(rs.getBoolean("is_active"));
                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 🔄 ADMIN – ACTIVATE / DEACTIVATE
    public boolean updateEmployeeStatus(String employeeId, boolean isActive) {

        String sql = """
            UPDATE employees
            SET is_active = ?, updated_at = NOW()
            WHERE employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, isActive);
            ps.setString(2, employeeId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Employee> getTeamMembers(String managerId) {

        List<Employee> team = new ArrayList<>();

        String sql = """
            SELECT employee_id, first_name, email,
                   designation, role
            FROM employees
            WHERE manager_id = ?
              AND is_active = true
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeId(rs.getString("employee_id"));
                emp.setFirstName(rs.getString("first_name"));
                emp.setEmail(rs.getString("email"));
                emp.setDesignation(rs.getString("designation"));
                emp.setRole(rs.getString("role"));
                team.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return team;
    }
    
    public boolean addEmployee(Employee emp) {

        String sql = """
            INSERT INTO employees
            (employee_id, first_name, email,
             password, role, manager_id, is_active, created_at)
            VALUES (?, ?, ?, ?, ?, ?, true, NOW())
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getEmployeeId());
            ps.setString(2, emp.getFirstName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPassword());
            ps.setString(5, emp.getRole());
            ps.setString(6, emp.getManagerId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateEmployee(Employee emp) {

        String sql = """
            UPDATE employees
            SET email = ?,
                phone = ?,
                designation = ?,
                manager_id = ?
            WHERE employee_id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getEmail());
            ps.setString(2, emp.getPhone());
            ps.setString(3, emp.getDesignation());
            ps.setString(4, emp.getManagerId());
            ps.setString(5, emp.getEmployeeId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}
