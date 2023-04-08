package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ReOneAuthenticationExport;
import com.prodata.Payoutprocess.model.ReOneCount;
import com.prodata.Payoutprocess.model.ReOneRejectCaseExport;
import com.prodata.Payoutprocess.model.ReOneStatus;
import com.prodata.Payoutprocess.repo.ReOneAuthenticationRepo;

@Service
public class ReOneAuthenticationRepoImpl implements ReOneAuthenticationRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertOneRsFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<ReOneAuthenticationExport> exportReOne(String startDate, String endDate) {

		final String query = "select policyNo,beneName,beneAccNo,ifscCode,addRefNo,paymentReason from [payout].[dbo].[oneRsAuthentication] where exportFlag is NULL and remark is NULL and convert(date,[upl_date],105) between '"
				+ startDate + "' and '" + endDate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReOneAuthenticationExport>>() {
			@Override
			public List<ReOneAuthenticationExport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReOneAuthenticationExport> studentList = new ArrayList<ReOneAuthenticationExport>();
				while (rs.next()) {
					ReOneAuthenticationExport student = new ReOneAuthenticationExport(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ReOneRejectCaseExport> discripancyReport(String startDate, String endDate) {

		final String query = "select policyNo,beneName,beneAccNo,ifscCode,addRefNo,paymentReason,remark from [payout].[dbo].[oneRsAuthentication] where exportFlag is NULL and remark is NOT NULL and convert(date,[upl_date],105) between '"
				+ startDate + "' and '" + endDate + "'";

		return jdbcTemplate.query(query, new ResultSetExtractor<List<ReOneRejectCaseExport>>() {
			@Override
			public List<ReOneRejectCaseExport> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ReOneRejectCaseExport> studentList = new ArrayList<ReOneRejectCaseExport>();
				while (rs.next()) {
					ReOneRejectCaseExport student = new ReOneRejectCaseExport(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ReOneStatus> fetchData(String policyNo, String accNo, String status, String startDate, String endDtae) {

		if (policyNo != "") {

			List<ReOneStatus> list = jdbctemplate.query(
					"select policyNo,bankbenname,accountno,bankstatus,namematchstatus,finalstatus,statusremark,beneficiaryName,paymentReason,uploadedBy,uploadedOn,finalStatusBy from [payout].[dbo].[onersconso] where policyno = '"
							+ policyNo + "'",
					new fetchDataReOne());

			return list;

		} else if (accNo != "") {

			List<ReOneStatus> list = jdbctemplate.query(
					"select policyNo,bankbenname,accountno,bankstatus,namematchstatus,finalstatus,statusremark,beneficiaryName,paymentReason,uploadedBy,uploadedOn,finalStatusBy from [payout].[dbo].[onersconso] where accountno = '"
							+ accNo + "'",
					new fetchDataReOne());

			return list;

		} else if (status != "") {

			List<ReOneStatus> list = jdbctemplate.query(
					"select policyNo,bankbenname,accountno,bankstatus,namematchstatus,finalstatus,statusremark,beneficiaryName,paymentReason,uploadedBy,uploadedOn,finalStatusBy from [payout].[dbo].[onersconso] where bankstatus = '"
							+ status + "'",
					new fetchDataReOne());

			return list;

		} else if (startDate != "" && endDtae != "") {

			List<ReOneStatus> list = jdbctemplate.query(
					"select policyNo,bankbenname,accountno,bankstatus,namematchstatus,finalstatus,statusremark,beneficiaryName,paymentReason,uploadedBy,uploadedOn,finalStatusBy from [payout].[dbo].[onersconso] where convert(date,upldate,105) between '"
							+ startDate + "'  and '" + endDtae + "'",
					new fetchDataReOne());

			return list;

		}

		return null;
	}

	private static class fetchDataReOne implements RowMapper<ReOneStatus> {
		@Override
		public ReOneStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			ReOneStatus reOneCase = new ReOneStatus();
			reOneCase.setPolicyNo(rs.getString("policyNo"));
			reOneCase.setBankBeneName(rs.getString("bankbenname"));
			reOneCase.setBeneficiaryAccNo(rs.getString("accountno"));
			reOneCase.setBankStatus(rs.getString("bankstatus"));
			reOneCase.setNameMatch(rs.getString("namematchstatus"));
			reOneCase.setCordysStatus(rs.getString("finalstatus"));
			reOneCase.setCordysRemark(rs.getString("statusremark"));
			reOneCase.setBeneficiaryName(rs.getString("beneficiaryName"));
			reOneCase.setPaymentReason(rs.getString("paymentReason"));
			reOneCase.setUploadedBy(rs.getString("uploadedBy"));
			reOneCase.setUploadedOn(rs.getString("uploadedOn"));
			reOneCase.setFinalStatus(rs.getString("finalStatusBy"));
			return reOneCase;
		}
	}

	@Override
	public List<ReOneCount> oneRsCount() {

		List<ReOneCount> l = new ArrayList<ReOneCount>();

		l = jdbctemplate.query("select empId,sucessCount,rejectCount,total from [payout].[dbo].[oneRsCount]",
				new statusRowMapper());

		return l;
	}

	private static class statusRowMapper implements RowMapper<ReOneCount> {
		@Override
		public ReOneCount mapRow(ResultSet rs, int rowNum) throws SQLException {
			ReOneCount reOneCount = new ReOneCount();
			reOneCount.setEmpId(rs.getString("empId"));
			reOneCount.setSucess(rs.getString("sucessCount"));
			reOneCount.setReject(rs.getString("rejectCount"));
			reOneCount.setTotal(rs.getString("total"));
			return reOneCount;
		}
	}

	@Override
	public List<ReOneStatus> fetchDeatils(String accNo) {
		List<ReOneStatus> l = new ArrayList<>();
		l = jdbctemplate.query(
				"select policyNo,beneName,ifscCode,paymentReason,remark from oneRsAuthentication where beneAccNo = ?",
				new reportfetchstatus(), accNo);
		return l;
	}

	private static class reportfetchstatus implements RowMapper<ReOneStatus> {
		@Override
		public ReOneStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			ReOneStatus status = new ReOneStatus();
			status.setPolicyNo(rs.getString("policyNo"));
			status.setBeneficiaryName(rs.getString("beneName"));
			status.setIfscCode(rs.getString("ifscCode"));
			status.setPaymentReason(rs.getString("paymentReason"));
			status.setRemarks(rs.getString("remark"));
			return status;
		}
	}

}
