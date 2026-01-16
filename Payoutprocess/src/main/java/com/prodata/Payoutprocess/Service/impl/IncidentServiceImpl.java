package com.prodata.Payoutprocess.Service.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.IncidentService;
import com.prodata.Payoutprocess.model.IncidentModel;

@Service
public class IncidentServiceImpl implements IncidentService {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<IncidentModel> getAllIncidents(HttpSession s) {

		List<IncidentModel> l = jdbctemplate.query("SELECT * FROM tbl_Incident", new ChequeReconcileRowMapper());
		return l;
	}

	@Override
	public List<String> getReportedByList(HttpSession s) {
		String sql = "SELECT DISTINCT ReportedBy FROM tbl_Incident";
		return jdbcTemplate.queryForList(sql, String.class);
	}

	@Override
	public List<IncidentModel> getIncidentByReportedBy(String reportedBy, HttpSession s) {
//     String sql = "SELECT * FROM tbl_Incident WHERE ReportedBy = ?";
//   return jdbcTemplate.query(sql, new Object[]{reportedBy}, new RowCallbackHandler());
		  String sql = "SELECT * FROM tbl_Incident WHERE ReportedBy = ? ORDER BY DateofIncident DESC";
	        return jdbcTemplate.query(sql, new Object[]{reportedBy}, new ChequeReconcileRowMapper());
	}

	
	@Override
	public List<IncidentModel> getIncidentByMonthAndReportedBy(String month, String reportedBy, HttpSession s) {

	    String[] parts = month.split("-"); // 2026-01
	    int year = Integer.parseInt(parts[0]);
	    int mon = Integer.parseInt(parts[1]);

	    String sql;
	    Object[] params;

	    if (reportedBy != null && !reportedBy.trim().isEmpty()) {
	        sql = "SELECT * FROM tbl_Incident " +
	              "WHERE YEAR(DateofIncident)=? AND MONTH(DateofIncident)=? " +
	              "AND ReportedBy=? ORDER BY DateofIncident DESC";
	        params = new Object[]{year, mon, reportedBy};
	    } else {
	        sql = "SELECT * FROM tbl_Incident " +
	              "WHERE YEAR(DateofIncident)=? AND MONTH(DateofIncident)=? " +
	              "ORDER BY DateofIncident DESC";
	        params = new Object[]{year, mon};
	    }

	    return jdbcTemplate.query(sql, params, new ChequeReconcileRowMapper());
	}
	
	
	private static class ChequeReconcileRowMapper implements RowMapper<IncidentModel> {

		@Override
		public IncidentModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			IncidentModel inc = new IncidentModel();

			inc.setDateOfIncident(rs.getString("DateofIncident"));
			inc.setPolicyNo(rs.getString("PolicyNo"));
            inc.setPrn(rs.getString("PRN"));
            inc.setAmount(rs.getString("Amount"));
            inc.setReportedBy(rs.getString("ReportedBy"));
			inc.setDepartment(rs.getString("Department"));
			inc.setAffectedProcess(rs.getString("AffectedProcess"));
			inc.setIncidentType(rs.getString("IncidentType"));
			inc.setIncidentDescription(rs.getString("IncidentDescription"));
			inc.setResponsiblePerson(rs.getString("ResponsiblePerson"));
			inc.setReviewedBy(rs.getString("ReviewedFeedbackProvidedBy"));
			inc.setPenalty(rs.getString("Penalty"));

			return inc;
		}

	}

	@Override
	public void saveIncident(IncidentModel incident) {

		String sql = "INSERT INTO tbl_Incident "
				+ "(DateofIncident,PolicyNo,PRN,Amount, ReportedBy, Department, AffectedProcess,"
				+ " IncidentType, IncidentDescription, ResponsiblePerson, ReviewedFeedbackProvidedBy, Penalty) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

		jdbcTemplate.update(sql, incident.getDateOfIncident(), incident.getPolicyNo(), incident.getPrn(),
				incident.getAmount(), incident.getReportedBy(), incident.getDepartment(), incident.getAffectedProcess(),
				incident.getIncidentType(), incident.getIncidentDescription(), incident.getResponsiblePerson(),
				incident.getReviewedBy(), incident.getPenalty());
	}

	@Override
	public List<IncidentModel> incidentfile(String startdate,String enddate) {

		final String query = "SELECT  CONVERT(VARCHAR(15), DateofIncident, 105) AS DateofIncident,PolicyNo,PRN,Amount,ReportedBy,Department,AffectedProcess,IncidentType,IncidentDescription,ResponsiblePerson,ReviewedFeedbackProvidedBy,Penalty FROM tbl_Incident where DateofIncident  between '" 
				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);

		return jdbcTemplate.query(query, new ResultSetExtractor<List<IncidentModel>>() {
			@Override
			public List<IncidentModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<IncidentModel> studentList = new ArrayList<IncidentModel>();
			while (rs.next()) {
				IncidentModel student = new IncidentModel(rs.getString(1), rs.getString(2), rs.getString(3),
						rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),rs.getString(9),rs.getString(10),rs.getString(11),rs.getString(12));
				studentList.add(student);
			}
				return studentList;
			}
		});
	}



}
