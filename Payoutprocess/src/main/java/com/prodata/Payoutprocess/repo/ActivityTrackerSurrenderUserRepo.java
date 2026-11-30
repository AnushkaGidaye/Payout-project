
package com.prodata.Payoutprocess.repo;

import java.sql.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ActivityTrackerSurrenderUserRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getActivities() {

        String sql =
            "SELECT activity_id, source_sr_no, activity_name, " +
            "activity_type, automation, average_volume, " +
            "standard_time_minutes " +
            "FROM dbo.Tracker_Activity_Master " +
            "WHERE process_id = 2 AND is_active = 1 " +
            "AND TRY_CONVERT(INT, source_sr_no) <> 22 " +
            "ORDER BY TRY_CONVERT(INT, source_sr_no), activity_id";

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getEmployeeEntries(
            String employeeId, Date activityDate) {

        String sql =
            "SELECT activity_id, completed_volume, actual_time_minutes, remarks " +
            "FROM dbo.Tracker_Surrender_Activity " +
            "WHERE actual_employee_id = ? AND activity_date = ?";

        return jdbcTemplate.queryForList(sql, employeeId, activityDate);
    }

    public boolean isSubmitted(String employeeId, Date activityDate) {

        String sql =
            "SELECT COUNT(*) FROM dbo.Tracker_Surrender_Submission " +
            "WHERE actual_employee_id = ? AND activity_date = ?";

        Integer count = jdbcTemplate.queryForObject(
            sql, Integer.class, employeeId, activityDate);

        return count != null && count > 0;
    }

    public void createSubmission(String employeeId, Date activityDate) {

        String sql =
            "INSERT INTO dbo.Tracker_Surrender_Submission " +
            "(actual_employee_id, activity_date) VALUES (?, ?)";

        jdbcTemplate.update(sql, employeeId, activityDate);
    }

    public void insertEntry(
            Long activityId,
            String employeeId,
            Date activityDate,
            java.math.BigDecimal completedVolume,
            java.math.BigDecimal actualTime,
            String remarks) {

        String sql =
            "INSERT INTO dbo.Tracker_Surrender_Activity " +
            "(activity_id, actual_employee_id, activity_date, " +
            "completed_volume, actual_time_minutes, remarks, created_at) " +
            "VALUES (?, ?, ?, ?, ?, ?, SYSDATETIME())";

        jdbcTemplate.update(
            sql,
            activityId,
            employeeId,
            activityDate,
            completedVolume,
            actualTime,
            remarks
        );
    }

    public String getSurrenderEmployeeName(String employeeId) {

        String sql =
            "SELECT employee_name " +
            "FROM dbo.tbl_ActivityTracker_Login " +
            "WHERE actual_employee_id = ? " +
            "AND UPPER(LTRIM(RTRIM(role))) = 'USER' " +
            "AND UPPER(LTRIM(RTRIM(process_name))) = 'SURRENDER' " +
            "AND UPPER(LTRIM(RTRIM(status))) = 'ACTIVE'";

        List<String> names = jdbcTemplate.queryForList(
            sql, String.class, employeeId
        );

        return names.isEmpty() ? null : names.get(0);
    }

    public boolean isSurrenderEmployee(String employeeId) {
        return getSurrenderEmployeeName(employeeId) != null;
    }
}
