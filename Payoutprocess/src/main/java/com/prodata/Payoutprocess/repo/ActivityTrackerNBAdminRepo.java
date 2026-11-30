package com.prodata.Payoutprocess.repo;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ActivityTrackerNBAdminRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getActivities() {
        String sql =
            "SELECT activity_id, process_id, source_sr_no, activity_name, " +
            "activity_type, automation, average_volume, standard_time_minutes " +
            "FROM dbo.Tracker_Activity_Master " +
            "WHERE process_id = 3 AND is_active = 1 " +
            "ORDER BY TRY_CONVERT(INT, source_sr_no), activity_id";

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getEmployees() {
        String sql =
            "SELECT actual_employee_id, employee_name " +
            "FROM dbo.tbl_ActivityTracker_Login " +
            "WHERE UPPER(LTRIM(RTRIM(role))) = 'USER' " +
            "AND UPPER(LTRIM(RTRIM(status))) = 'ACTIVE' " +
            "AND UPPER(REPLACE(LTRIM(RTRIM(process_name)), '_', ' ')) = 'NEW BUSINESS' " +
            "ORDER BY employee_name";

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getEntries(String date) {
        String sql =
            "SELECT activity_id, actual_employee_id, completed_volume, " +
            "actual_time_minutes, remarks " +
            "FROM dbo.Tracker_NB_Activity WHERE activity_date = ?";

        return jdbcTemplate.queryForList(sql, java.sql.Date.valueOf(date));
    }

    public void saveEntry(
            long activityId,
            String employeeId,
            String date,
            java.math.BigDecimal employeeValue,
            java.math.BigDecimal activityTime,
            String remarks) {

        String sql =
            "MERGE dbo.Tracker_NB_Activity AS target " +
            "USING (SELECT ? AS activity_id, ? AS actual_employee_id, " +
            "CAST(? AS DATE) AS activity_date) AS source " +
            "ON target.activity_id = source.activity_id " +
            "AND target.actual_employee_id = source.actual_employee_id " +
            "AND target.activity_date = source.activity_date " +
            "WHEN MATCHED THEN UPDATE SET " +
            "completed_volume = ?, actual_time_minutes = ?, remarks = ? " +
            "WHEN NOT MATCHED THEN INSERT " +
            "(activity_id, actual_employee_id, activity_date, " +
            "completed_volume, actual_time_minutes, remarks, created_at) " +
            "VALUES (?, ?, ?, ?, ?, ?, SYSDATETIME());";

        java.sql.Date sqlDate = java.sql.Date.valueOf(date);

        jdbcTemplate.update(sql,
                activityId, employeeId, date,
                employeeValue, activityTime, remarks,
                activityId, employeeId, sqlDate,
                employeeValue, activityTime, remarks);
    }
}