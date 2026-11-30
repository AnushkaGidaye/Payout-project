
package com.prodata.Payoutprocess.repo;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ActivityTrackerSurrenderRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Fetch active Surrender activities
    public List<Map<String, Object>> getSurrenderActivities() {

        String sql =
            "SELECT activity_id, process_id, source_sr_no, " +
            "activity_name, activity_type, automation, " +
            "average_volume, standard_time_minutes " +
            "FROM dbo.Tracker_Activity_Master " +
            "WHERE process_id = 2 AND is_active = 1 " +
            "AND TRY_CONVERT(INT, source_sr_no) <> 22 " +
            "ORDER BY TRY_CONVERT(INT, source_sr_no)";

        return jdbcTemplate.queryForList(sql);
    }

    // Fetch active Surrender employees
    public List<Map<String, Object>> getSurrenderEmployees() {

        String sql =
            "SELECT actual_employee_id, employee_name " +
            "FROM dbo.tbl_ActivityTracker_Login " +
            "WHERE process_id = 2 " +
            "AND UPPER(LTRIM(RTRIM(role))) = 'USER' " +
            "AND UPPER(LTRIM(RTRIM(status))) = 'ACTIVE' " +
            "ORDER BY employee_name";

        return jdbcTemplate.queryForList(sql);
    }

    // Fetch saved entries for selected date
    public List<Map<String, Object>> getSurrenderEntries(String activityDate) {

        String sql =
            "SELECT entry_id, activity_id, actual_employee_id, " +
            "completed_volume, actual_time_minutes, remarks " +
            "FROM dbo.Tracker_Surrender_Activity " +
            "WHERE activity_date = ?";

        return jdbcTemplate.queryForList(sql, Date.valueOf(activityDate));
    }

    // Employee-wise User Hours
    public List<Map<String, Object>> getSurrenderUserHours(String activityDate) {

        String sql =
            "SELECT L.actual_employee_id, L.employee_name, " +
            "COALESCE(SUM(A.actual_time_minutes), 0) AS total_minutes, " +
            "CEILING(COALESCE(SUM(A.actual_time_minutes), 0) / 60.0) AS total_hours " +
            "FROM dbo.tbl_ActivityTracker_Login L " +
            "LEFT JOIN dbo.Tracker_Surrender_Activity A " +
            "ON A.actual_employee_id = L.actual_employee_id " +
            "AND A.activity_date = ? " +
            "WHERE L.process_id = 2 " +
            "AND UPPER(LTRIM(RTRIM(L.role))) = 'USER' " +
            "AND UPPER(LTRIM(RTRIM(L.status))) = 'ACTIVE' " +
            "GROUP BY L.actual_employee_id, L.employee_name " +
            "ORDER BY L.employee_name";

        return jdbcTemplate.queryForList(sql, Date.valueOf(activityDate));
    }

    // Save or update admin entry
    public void saveSurrenderEntry(
            long activityId,
            String employeeId,
            String activityDate,
            BigDecimal employeeValue,
            BigDecimal activityTime,
            String remarks) {

        String updateSql =
            "UPDATE dbo.Tracker_Surrender_Activity " +
            "SET completed_volume = ?, actual_time_minutes = ?, remarks = ? " +
            "WHERE activity_id = ? " +
            "AND actual_employee_id = ? " +
            "AND activity_date = ?";

        int updated = jdbcTemplate.update(
            updateSql,
            employeeValue,
            activityTime,
            remarks,
            activityId,
            employeeId,
            Date.valueOf(activityDate)
        );

        if (updated == 0) {

            String insertSql =
                "INSERT INTO dbo.Tracker_Surrender_Activity " +
                "(activity_id, actual_employee_id, activity_date, " +
                "completed_volume, actual_time_minutes, remarks, created_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, SYSDATETIME())";

            jdbcTemplate.update(
                insertSql,
                activityId,
                employeeId,
                Date.valueOf(activityDate),
                employeeValue,
                activityTime,
                remarks
            );
        }
    }
}
