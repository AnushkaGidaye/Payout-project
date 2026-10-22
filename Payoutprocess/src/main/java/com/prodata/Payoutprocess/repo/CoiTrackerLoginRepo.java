package com.prodata.Payoutprocess.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.CoiTrackerLogin;

@Repository
public class CoiTrackerLoginRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public CoiTrackerLogin validateLogin(String username, String password) {


String sql = "SELECT L.username, L.employee_name, L.role " +
        "FROM dbo.tbl_CoiTracker_Login L " +
        "LEFT JOIN dbo.tbl_CoiEmployee E ON E.id = L.employee_id " +
        "WHERE L.username = ? " +
        "AND L.password = ? " +
        "AND L.active = 'Y' " +
        "AND (UPPER(L.role) = 'ADMIN' " +
        "OR (L.employee_id IS NOT NULL " +
        "AND UPPER(LTRIM(RTRIM(E.status))) = 'ACTIVE'))";
        
        try {

            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {

                CoiTrackerLogin login = new CoiTrackerLogin();

                login.setUsername(rs.getString("username"));
                login.setEmployeeName(rs.getString("employee_name"));
                login.setRole(rs.getString("role"));

                return login;

            }, username, password);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        }
    
    public boolean usernameExists(String username) {
        String sql =
                "SELECT COUNT(*) FROM tbl_CoiTracker_Login " +
                "WHERE username = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, username);

        return count != null && count > 0;
    }

    public void createUserLogin(
            String username,
            String employeeName,
            String password,
            int employeeId) {

        String sql =
                "INSERT INTO tbl_CoiTracker_Login " +
                "(username, employee_name, password, role, active, employee_id) " +
                "VALUES (?, ?, ?, 'USER', 'Y', ?)";

        jdbcTemplate.update(
                sql,
                username,
                employeeName,
                password,
                employeeId);
    }
    

public boolean changePassword(
        String username,
        String currentPassword,
        String newPassword) {

    String sql =
            "UPDATE L " +
            "SET L.password = ? " +
            "FROM dbo.tbl_CoiTracker_Login AS L " +
            "LEFT JOIN dbo.tbl_CoiEmployee AS E " +
            "ON E.id = L.employee_id " +
            "WHERE L.username = ? " +
            "AND L.password = ? " +
            "AND L.active = 'Y' " +
            "AND (UPPER(L.role) = 'ADMIN' " +
            "OR (L.employee_id IS NOT NULL " +
            "AND UPPER(LTRIM(RTRIM(E.status))) = 'ACTIVE'))";

    int rowsUpdated = jdbcTemplate.update(
            sql,
            newPassword,
            username,
            currentPassword);

    return rowsUpdated > 0;
}

    
    }
