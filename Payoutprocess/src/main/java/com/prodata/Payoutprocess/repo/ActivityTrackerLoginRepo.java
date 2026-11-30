package com.prodata.Payoutprocess.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.ActivityTrackerLogin;
import java.util.List;

@Repository
public class ActivityTrackerLoginRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public ActivityTrackerLogin validateLogin(
            String username, String password) {

    	String sql =
    		    "SELECT actual_employee_id, username, employee_name, " +
    		    "role, process_name, process_id, status " +
    		    "FROM dbo.tbl_ActivityTracker_Login " +
    		    "WHERE username = ? " +
    		    "AND password = ? " +
    		    "AND UPPER(LTRIM(RTRIM(status))) = 'ACTIVE' " +
    		    "AND UPPER(LTRIM(RTRIM(role))) IN ('ADMIN', 'USER')";

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                ActivityTrackerLogin login = new ActivityTrackerLogin();

                login.setActualEmployeeId(
                    rs.getString("actual_employee_id"));
                login.setUsername(rs.getString("username"));
                login.setEmployeeName(rs.getString("employee_name"));
                login.setRole(rs.getString("role"));
                login.setProcessName(rs.getString("process_name"));
                int processId = rs.getInt("process_id");
                login.setProcessId(rs.wasNull() ? null : processId);
                login.setStatus(rs.getString("status"));
                
                return login;
            }, username, password);

        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public boolean changePassword(
            String username,
            String currentPassword,
            String newPassword) {

        String sql =
            "UPDATE dbo.tbl_ActivityTracker_Login " +
            "SET password = ? " +
            "WHERE username = ? " +
            "AND password = ? " +
            "AND UPPER(LTRIM(RTRIM(status))) = 'ACTIVE'";

        int updated = jdbcTemplate.update(
            sql, newPassword, username, currentPassword);

        return updated > 0;
    }
    

public boolean actualEmployeeIdExists(String actualEmployeeId) {
    String sql =
        "SELECT COUNT(*) FROM dbo.tbl_ActivityTracker_Login " +
        "WHERE actual_employee_id = ?";

    Integer count = jdbcTemplate.queryForObject(
        sql, Integer.class, actualEmployeeId);

    return count != null && count > 0;
}

public void createEmployee(
        String actualEmployeeId,
        String employeeName,
        String password,
        String role,
        String processName) {

    String sql =
        "INSERT INTO dbo.tbl_ActivityTracker_Login " +
        "(actual_employee_id, employee_name, username, password, " +
        "role, process_name, process_id, status) " +
        "VALUES (?, ?, ?, ?, ?, " +
        "CASE WHEN ? = 'ADMIN' THEN NULL ELSE ? END, " +
        "CASE WHEN ? = 'ADMIN' THEN NULL " +
        "ELSE (SELECT process_id FROM dbo.Tracker_processes " +
        "WHERE process_name = ?) END, N'ACTIVE')";

    jdbcTemplate.update(
        sql,
        actualEmployeeId,
        employeeName,
        actualEmployeeId,
        password,
        role,
        role,
        processName,
        role,
        processName
    );
}

public List<String> getActiveProcessNames() {
    String sql =
        "SELECT process_name " +
        "FROM dbo.Tracker_processes " +
        "WHERE is_active = 1 " +
        "ORDER BY process_name";

    return jdbcTemplate.queryForList(sql, String.class);
}


}
