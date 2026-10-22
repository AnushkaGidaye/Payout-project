package com.prodata.Payoutprocess.repo;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import com.prodata.Payoutprocess.model.AdminEmployeeData;
import com.prodata.Payoutprocess.model.AdminTrackerRow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.prodata.Payoutprocess.model.EmployeeTracker;
import com.prodata.Payoutprocess.model.CoiTrackerView;

@Repository
public class EmployeeTrackerRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    // ---------------------------------------------------------
    // Get tracker data for one employee and one date
    // ---------------------------------------------------------
    public List<EmployeeTracker> getTrackerData(
            int employeeId,
            Date trackerDate) {

        String sql =
                "SELECT id, employee_id, tracker_id, sr_no, " +
                "tracker_date, employee_value, employee_ind_prod " +
                "FROM tbl_CoiEmployeeTracker " +
                "WHERE employee_id = ? " +
                "AND tracker_date = ? " +
                "ORDER BY tracker_id";

        return jdbcTemplate.query(
                sql,
                new Object[]{employeeId, trackerDate},
                (rs, rowNum) -> {

                    EmployeeTracker tracker = new EmployeeTracker();

                    tracker.setId(rs.getInt("id"));
                    tracker.setEmployeeId(rs.getInt("employee_id"));
                    tracker.setTrackerId(rs.getInt("tracker_id"));
                    tracker.setSrNo(rs.getString("sr_no"));
                    tracker.setTrackerDate(rs.getDate("tracker_date"));
                    tracker.setEmployeeValue(
                            rs.getString("employee_value"));
                    tracker.setEmployeeIndProd(
                            rs.getString("employee_ind_prod"));

                    return tracker;
                });
    }


    // ---------------------------------------------------------
    // Update one employee activity
    // ---------------------------------------------------------
    public void updateEmployeeData(
            int employeeId,
            int trackerId,
            String employeeValue,
            String employeeIndProd,
            Date trackerDate) {

        String sql =
                "UPDATE tbl_CoiEmployeeTracker " +
                "SET employee_value = ?, " +
                "employee_ind_prod = ?, " +
                "updated_date = GETDATE() " +
                "WHERE employee_id = ? " +
                "AND tracker_id = ? " +
                "AND tracker_date = ?";

        jdbcTemplate.update(
                sql,
                employeeValue,
                employeeIndProd,
                employeeId,
                trackerId,
                trackerDate);
    }


    // ---------------------------------------------------------
    // Check whether employee has already submitted today
    // ---------------------------------------------------------
    public boolean hasSubmitted(
            int employeeId,
            Date submissionDate) {

        String sql =
                "SELECT COUNT(*) " +
                "FROM tbl_CoiSubmission " +
                "WHERE employee_id = ? " +
                "AND submission_date = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                new Object[]{employeeId, submissionDate},
                Integer.class);

        return count != null && count > 0;
    }


    // ---------------------------------------------------------
    // Save daily submission
    // ---------------------------------------------------------
    public void saveSubmission(
            int employeeId,
            Date submissionDate) {

        String sql =
                "INSERT INTO tbl_CoiSubmission " +
                "(employee_id, submission_date) " +
                "VALUES (?, ?)";

        jdbcTemplate.update(
                sql,
                employeeId,
                submissionDate);
    }
    
 // ---------------------------------------------------------
 // Get complete tracker view for one employee and one date
 // ---------------------------------------------------------
 public List<CoiTrackerView> getTrackerViewData(
         int employeeId,
         Date trackerDate) {

     String sql =
             "SELECT " +
             "t.id AS tracker_id, " +
             "t.sr_no, " +
             "t.activities, " +
             "t.productivity, " +
             "t.ave_vol, " +
             "t.processing_time_mins, " +
             "t.actual_time, " +
             "t.automation, " +
             "et.employee_value, " +
             "et.employee_ind_prod " +

             "FROM tbl_CoiTracker t " +

             "LEFT JOIN tbl_CoiEmployeeTracker et " +
             "ON t.id = et.tracker_id " +
             "AND et.employee_id = ? " +
             "AND et.tracker_date = ? " +

             "ORDER BY t.id";

     return jdbcTemplate.query(
             sql,
             new Object[]{employeeId, trackerDate},
             (rs, rowNum) -> {

                 CoiTrackerView row = new CoiTrackerView();

                 row.setTrackerId(
                         rs.getInt("tracker_id"));

                 row.setSrNo(
                         rs.getString("sr_no"));

                 row.setActivities(
                         rs.getString("activities"));

                 row.setProductivity(
                         rs.getString("productivity"));

                 row.setAveVol(
                         rs.getString("ave_vol"));

                 row.setProcessingTimeMins(
                         rs.getString("processing_time_mins"));

                 row.setActualTime(
                         rs.getString("actual_time"));

                 row.setAutomation(
                         rs.getString("automation"));

                 row.setEmployeeValue(
                         rs.getString("employee_value"));

                 row.setEmployeeIndProd(
                         rs.getString("employee_ind_prod"));

                 return row;
             });
 }
 
 public void ensureDailyTrackerRows(int employeeId, Date trackerDate) {

	    String sql =
	        "INSERT INTO tbl_CoiEmployeeTracker " +
	        "(employee_id, tracker_id, sr_no, tracker_date, employee_value, employee_ind_prod) " +
	        "SELECT ?, t.id, t.sr_no, ?, NULL, NULL " +
	        "FROM tbl_CoiTracker t " +
	        "WHERE NOT EXISTS ( " +
	        "    SELECT 1 " +
	        "    FROM tbl_CoiEmployeeTracker et " +
	        "    WHERE et.employee_id = ? " +
	        "    AND et.tracker_id = t.id " +
	        "    AND et.tracker_date = ? " +
	        ")";

	    jdbcTemplate.update(
	        sql,
	        employeeId,
	        trackerDate,
	        employeeId,
	        trackerDate
	    );
	}
 
 public List<java.util.Map<String, Object>> getAdminTrackerData(Date trackerDate) {

	    String sql =
	            "SELECT " +
	            "e.id AS employee_id, " +
	            "e.employee_name, " +
	            "t.id AS tracker_id, " +
	            "t.sr_no, " +
	            "t.activities, " +
	            "t.productivity, " +
	            "t.ave_vol, " +
	            "t.processing_time_mins, " +
	            "t.actual_time, " +
	            "t.automation, " +
	            "et.employee_value, " +
	            "et.employee_ind_prod " +
	            "FROM tbl_CoiEmployee e " +
	            "CROSS JOIN tbl_CoiTracker t " +
	            "LEFT JOIN tbl_CoiEmployeeTracker et " +
	            "ON t.id = et.tracker_id " +
	            "AND e.id = et.employee_id " +
	            "AND et.tracker_date = ? " +
	            "WHERE e.status = 'ACTIVE' " +
	            "ORDER BY t.id, e.id";

	    return jdbcTemplate.queryForList(
	            sql,
	            trackerDate
	    );
	}
 
 public List<AdminTrackerRow> getAdminTrackerRows(Date trackerDate) {

	    String sql =
	            "SELECT " +
	            "e.id AS employee_id, " +
	            "e.employee_name, " +
	            "t.id AS tracker_id, " +
	            "t.sr_no, " +
	            "t.activities, " +
	            "t.productivity, " +
	            "t.ave_vol, " +
	            "t.processing_time_mins, " +
	            "t.actual_time, " +
	            "t.automation, " +
	            "et.employee_value, " +
	            "et.employee_ind_prod " +
	            "FROM tbl_CoiEmployee e " +
	            "CROSS JOIN tbl_CoiTracker t " +
	            "LEFT JOIN tbl_CoiEmployeeTracker et " +
	            "ON t.id = et.tracker_id " +
	            "AND e.id = et.employee_id " +
	            "AND et.tracker_date = ? " +
	            "WHERE e.status = 'ACTIVE' " +
	            "ORDER BY t.id, e.id";

	    List<Map<String, Object>> result =
	            jdbcTemplate.queryForList(sql, trackerDate);

	    Map<Integer, AdminTrackerRow> grouped =
	            new LinkedHashMap<Integer, AdminTrackerRow>();

	    for (Map<String, Object> data : result) {

	        int trackerId =
	                ((Number) data.get("tracker_id")).intValue();

	        AdminTrackerRow row =
	                grouped.get(trackerId);

	        if (row == null) {

	            row = new AdminTrackerRow();

	            row.setTrackerId(trackerId);
	            row.setSrNo((String) data.get("sr_no"));
	            row.setActivities(
	                    (String) data.get("activities"));
	            row.setProductivity(
	                    (String) data.get("productivity"));
	            row.setAveVol(
	                    (String) data.get("ave_vol"));
	            row.setProcessingTimeMins(
	                    (String) data.get("processing_time_mins"));
	            row.setActualTime(
	                    (String) data.get("actual_time"));
	            row.setAutomation(
	                    (String) data.get("automation"));

	            grouped.put(trackerId, row);
	        }

	        AdminEmployeeData employeeData =
	                new AdminEmployeeData();

	        employeeData.setEmployeeId(
	                ((Number) data.get("employee_id")).intValue());

	        employeeData.setEmployeeName(
	                (String) data.get("employee_name"));

	        employeeData.setEmployeeValue(
	                (String) data.get("employee_value"));

	        employeeData.setEmployeeIndProd(
	                (String) data.get("employee_ind_prod"));

	        row.getEmployeeData().put(
	                employeeData.getEmployeeName(),
	                employeeData);
	    }

	    return new ArrayList<AdminTrackerRow>(
	            grouped.values());
	}
 
 
}