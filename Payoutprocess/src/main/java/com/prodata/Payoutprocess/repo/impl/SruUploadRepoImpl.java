
package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.repo.SruUploadRepo;

@Service
public class SruUploadRepoImpl implements SruUploadRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertEmailData(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertSruFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString(); 
	}

	@Override
	public String insertsruoners(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbo_sap(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpaymadate(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[sru_FileName] where flag='Y'",
				String.class);
	}
	
	@Override
	public List<SruModel> sruFileCount() {

		List<SruModel> l = new ArrayList<SruModel>();

		l = jdbctemplate.query(
				"select emp_id,freshCase,reAssignCase,total from sru_FileName where fileName='Assignment Report'",
				new statusRowMapper());

		return l;
	}

	private static class statusRowMapper implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel sruFileCount = new SruModel();
			sruFileCount.setEmpId(rs.getString("emp_id"));
			sruFileCount.setFreshCases(rs.getString("freshCase"));
			sruFileCount.setReAssignCases(rs.getString("reAssignCase"));
			sruFileCount.setTotal(rs.getString("total"));
			return sruFileCount;
		}
	}

	@Override
	public int countOfDePool() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='DE POOL'", Integer.class);
	}

	@Override
	public int countOfRePool() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='ReOne POOL'", Integer.class);
	}

	@Override
	public int countOfDiscrepancy() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='DISCREPANCY POOL'",
				Integer.class);
	}

	@Override
	public int countOfOkToProcess() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='OK TO PROCESS'",
				Integer.class);
	}

	@Override
	public int countOfPartialOk() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='PARTIAL OK'", Integer.class);
	}

	@Override
	public int countOfNeedToBeCheck() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='NEED TO BE CHECK'",
				Integer.class);
	}

	@Override
	public int countOfStopPayment() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='STOP PAYMENT POOL'",
				Integer.class);
	}

	@Override
	public int countOfUnclaim() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='UNCLAIM PAYMENT POOL'",
				Integer.class);
	}

	@Override
	public int countOfPaymentCreation() {

		return jdbctemplate.queryForObject(
				"select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='PAYMENT CREATION POOL'",
				Integer.class);
	}

	@Override
	public List<SruModel> fetchPolicyData(String policyNo) {

		List<SruModel> l = new ArrayList<SruModel>();

		l = jdbctemplate.query(
				"select policyno,callid,CurrentStatus,reason from [payout].[dbo].[sru_masterfile] where policyno='"
						+ policyNo + "'",
				new policyRowMapper());

		return l;
	}

	private static class policyRowMapper implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel sruFileCount = new SruModel();
			sruFileCount.setPolicyno(rs.getString("policyno"));
			sruFileCount.setCallid(rs.getString("callid"));
			sruFileCount.setCurrentStatus(rs.getString("CurrentStatus"));
			sruFileCount.setReason(rs.getString("reason"));
			return sruFileCount;
		}
	}

	@Override
	public List<SruModel> countOfCurrentStatus() {

		List<SruModel> li = jdbctemplate.query(
				"select (select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='DE POOL') as dePool,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='ReOne POOL') as reOnePool,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='DISCREPANCY POOL') as discrepancyPool,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='OK TO PROCESS') as okToProcess,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='PARTIAL OK') as partialOK,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='NEED TO BE CHECK') as needToBeCheck,(select count(*) from [payout].[dbo].[sru_masterfile] where remarks='Stop Payment' and onersstatus = 'One Rs Ok') as stopPayment,(select count(*) from [payout].[dbo].[sru_masterfile] where remarks='Unclaim' and onersstatus = 'One Rs Ok') as unclaim,(select count(*) from [payout].[dbo].[sru_masterfile] where CurrentStatus='PAYMENT CREATION DONE') as paymentCreationPool",
				new countOfCurrentRowMapper());
		return li;
	}

	private static class countOfCurrentRowMapper implements RowMapper<SruModel> {
		@Override
		public SruModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SruModel sruModel = new SruModel();
			sruModel.setDePool(rs.getString("dePool"));
			sruModel.setReOnePool(rs.getString("reOnePool"));
			sruModel.setDiscrepancyPool(rs.getString("discrepancyPool"));
			sruModel.setOkToProcess(rs.getString("okToProcess"));
			sruModel.setPartialOK(rs.getString("partialOK"));
			sruModel.setNeedToBeCheck(rs.getString("needToBeCheck"));
			sruModel.setStopPayment(rs.getString("stopPayment"));
			sruModel.setUnclaim(rs.getString("unclaim"));
			sruModel.setPaymentCreationPool(rs.getString("paymentCreationPool"));
			return sruModel;
		}
	}

	@Override
	public String insertpaymentData(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	
		@Override
	public String insertNMCodeData(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
		
		
		@Override
		public void updateUploadedFlag(String fileName) {
		    String sql = "UPDATE [payout].[dbo].[sru_FileName] SET flag='N' WHERE fileName=:fileName";
		    SqlParameterSource params = new MapSqlParameterSource()
		            .addValue("fileName", fileName);
		    jdbcTemplate.update(sql, params);
		}

		

 
}
