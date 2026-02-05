package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
public class BaseFileUploadRepoImpl implements BaseFileUploadRepo {

	@Autowired
	NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertbasicd_file_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbasicd_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertbasicd04_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	@Override
	public String insertMandateDetach_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbasicdepmfile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertAnnuityemp_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	

	@Override
	public String insertemp_fileT3(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertemp_fileT04(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}


	
	
	@Override
	public String insertemp_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertonersdata(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertsruonersdata(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayout_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	
	@Override
	public String insertpayout30_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	
	

	@Override
	public String insertpayinpayout_fileR1(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR2(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR1_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5_Annuity(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	@Override
	public String insertglquery_fileR1(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertAnnutiyIApayoutUpl(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertAnnuityFile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertNmCodeList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> fetchFileName() {

		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[COI_FileName] where flag='Y'",
				String.class);

	}
	
	@Override
	public String insert_Annuity_Basefile(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertDetachmentList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	@Override
	public String insertRepatconList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertRepatT180conList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	
	@Override
	public String insertMandateDetachmentRemarList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertMandateDeatchmentApporvalList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	@Override
	public String insertNameMimsatchApporvalList(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}


 

	
	


	



	@Override
	public List<UserModel> fetchEmpId() {

//		List<UserModel> li = jdbctemplate.query("select username from [payout].[dbo].[tbl_user]  where processName = 'Sampling' order by username asc",	new UserDataRowMapper());
		
		List<UserModel> li = jdbctemplate.query("select username  from [UserManagement].[dbo].[ManageUser] where  processName='Sampling'",	new UserDataRowMapper());
		
		return li;
	}

	private static class UserDataRowMapper implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setUsername(rs.getString("username"));
			return user;
		}
	}

	@Override
	public List<BaseFileStatus> getReport(String startDate, String endDate, String empList) {

		double countpartialok = jdbctemplate.queryForObject(
				"select count(*) as count from [payout].[dbo].[payoutfile] where convert(date,[processdate],105) between ? AND ? and assignto=? and flag in ('N','D') and remark = 'Partial OK'",
				Integer.class, startDate, endDate, empList);
		double i = 4;
		double newcount = countpartialok / i;

		double countneedtobecheck = jdbctemplate.queryForObject(
				"select count(*) as count from [payout].[dbo].[payoutfile] where convert(date,[processdate],105) between ? AND ? and assignto=? and flag in ('N','D') and remark='Need To Be Check'",
				Integer.class, startDate, endDate, empList);

		double addtotalcount = countneedtobecheck + newcount;

		return jdbctemplate.query(
				"select distinct (select count(*) as count from [payout].[dbo].[payoutfile] where convert(date,[processdate],105) between ? AND ? and assignto=? and flag in ('N','D') and remark='Partial OK') as partialDone,(select count(*) as count from [payout].[dbo].[payoutfile] where convert(date,[processdate],105) between ? AND ? and assignto=? and flag in ('N','D') and remark='Need To Be Check') as needToBeCheckDone,(select distinct assignto from [payout].[dbo].[payoutfile] where convert(date,[processdate],105) between ? AND ? and assignto=?) as username,"
						+ addtotalcount + " from [payout].[dbo].[payoutfile]",
				new reportRowMapper(), startDate, endDate, empList, startDate, endDate, empList, startDate, endDate,
				empList);

	}

	private static class reportRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus baseFileStatus = new BaseFileStatus();
			baseFileStatus.setPartialOkDone(rs.getString(1));
			baseFileStatus.setNeedToBeCheckDone(rs.getString(2));
			baseFileStatus.setUserName(rs.getString(3));
			baseFileStatus.setTotal(rs.getString(4));
			return baseFileStatus;
		}
	}

	@Override
	public List<BaseFileStatus> marqueCount() {

		//List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark='OK TO PROCESS ONE RS' and [accno remark] != 'No Mandate') as okToProcessOneRs,(select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') as checkingDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOkPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N') as partialOkDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheckPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N') as needToBeCheckDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] = 'Mandate Acc' and flag != 'D') as oneRsNotFound,(select count(*) as count from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate') as discrepancy,(select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate') as noMandate,(select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark]!='No Mandate') as consoCount",	new MarqueRowMapper());
		//List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark='OK TO PROCESS ONE RS' and [accno remark] != 'No Mandate') as okToProcessOneRs,(select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') as checkingDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOkPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N') as partialOkDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheckPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N') as needToBeCheckDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] = 'Mandate Acc' and flag != 'D') as oneRsNotFound,(select count(*) as count from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate') as discrepancy,(select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate') as noMandate,(select count(*) as count from [payout].[dbo].[payoutfile]) as consoCount",	new MarqueRowMapper());
		//List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark='OK TO PROCESS ONE RS' and [accno remark] != 'No Mandate') as okToProcessOneRs,(select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') as checkingDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOkPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N') as partialOkDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheckPending,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N') as needToBeCheckDone,(select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] != 'No Mandate' and flag != 'D') as oneRsNotFound,(select count(*) as count from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate') as discrepancy,(select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate') as noMandate,(select count(*) as count from [payout].[dbo].[payoutfile]) as consoCount",	new MarqueRowMapper());
		
		// List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark='OK TO PROCESS ONE RS' and [accno remark] != 'No Mandate') as okToProcessOneRs, (select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') as checkingDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOkPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N') as partialOkDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheckPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N') as needToBeCheckDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] != 'No Mandate' and flag != 'D') as oneRsNotFound, (select count(*) as count from [payout].[dbo].[payoutfile] where current_Status = 'DISCREPANCY POOL' and [accno remark] != 'No Mandate') as discrepancy, (select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate') as noMandate, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'Y') as dataEntryPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'N') as dataEntry,(select count(*) as count from [payout].[dbo].[payoutfile]) as consoCount",	new MarqueRowMapper());
	
//		List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark like 'OK%' and  [accno remark] != 'No Mandate' and maturitydate not like '%-11%') as okToProcessOneRs,(select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate' and maturitydate not like '%-11%') as checkingDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y' and maturitydate not like '%-11%') as partialOkPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N' and maturitydate not like '%-11%') as partialOkDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y' and maturitydate not like '%-11%') as needToBeCheckPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N' and maturitydate not like '%-11%') as needToBeCheckDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] != 'No Mandate' and flag != 'D' and maturitydate not like '%-11%') as oneRsNotFound, (select count(*) as count from [payout].[dbo].[payoutfile] where   finalRemark like '%Dis%' AND  callid is null and [accno remark] != 'No Mandate' and maturitydate not like '%-11%') as discrepancy, (select count(*) as count from [payout].[dbo].[payoutfile] where [accno remark] = 'No Mandate' and maturitydate not like '%-11%') as noMandate, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'Y' and maturitydate not like '%-11%') as dataEntryPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'N' and maturitydate not like '%-11%') as dataEntry, (select count(*) as count from [payout].[dbo].[payoutfile] where detachment_status = 'Discrepancy-Detachment Pending' and maturitydate not like '%-11%') as detachmentPending, (select count(*) as count from [payout].[dbo].[payoutfile] where detachment_status = 'Discrepancy-Detachment Done' and maturitydate not like '%-11%') as detachmentDone,(select count(*) as count from [payout].[dbo].[payoutfile] where maturitydate not like '%-11%') as consoCount",	new MarqueRowMapper());
		List<BaseFileStatus> li = jdbctemplate.query("select (select count(*) as count from [payout].[dbo].[payoutfile] where finalRemark like 'OK%' and  [accno remark] != 'No Mandate') as okToProcessOneRs,(select count(*) as count from [payout].[dbo].[payoutfile] where flag='N' and remark in ('Need To Be Check','Partial OK') and [accno remark] != 'No Mandate') as checkingDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'Y') as partialOkPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N') as partialOkDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'Y') as needToBeCheckPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N') as needToBeCheckDone, (select count(*) as count from [payout].[dbo].[payoutfile] where remark='One Rs Not Found' and [accno remark] != 'No Mandate' and flag != 'D') as oneRsNotFound, (select count(*) as count from [payout].[dbo].[payoutfile] where   finalRemark like '%Dis%' AND  callid is null and [accno remark] != 'No Mandate') as discrepancy, (select count(*) as count from [payout].[dbo].[payoutfile] where remark in ('No Action','No Mandate')) as noMandate, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'Y') as dataEntryPending, (select count(*) as count from [payout].[dbo].[payoutfile] where remark = 'DataEntryPool' and flag = 'N') as dataEntry, (select count(*) as count from [payout].[dbo].[payoutfile] where detachment_status = 'Discrepancy-Detachment Pending') as detachmentPending, (select count(*) as count from [payout].[dbo].[payoutfile] where detachment_status = 'Discrepancy-Detachment Done' ) as detachmentDone,(select count(*) as count from [payout].[dbo].[payoutfile]) as consoCount",	new MarqueRowMapper());
			
		return li;
	}

	private static class MarqueRowMapper implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus marque = new BaseFileStatus();
			marque.setOkToProcessOneRs(rs.getString("okToProcessOneRs"));
			marque.setCheckingDone(rs.getString("checkingDone"));
			marque.setPartialOkPending(rs.getString("partialOkPending"));
			marque.setPartialOk(rs.getString("partialOkDone"));
			marque.setNeedToBeCheckPending(rs.getString("needToBeCheckPending"));
			marque.setNeedToBeCheck(rs.getString("needToBeCheckDone"));
			marque.setOneRsNotFound(rs.getString("oneRsNotFound"));
			marque.setDiscrepancyCases(rs.getString("discrepancy"));
			marque.setNoMandate(rs.getString("noMandate"));
			marque.setDataEntryPending(rs.getString("dataEntryPending"));
			marque.setDataEntry(rs.getString("dataEntry"));
			marque.setConsoCount(rs.getString("consoCount"));
			marque.setDetachmentPending(rs.getString("detachmentPending"));
			marque.setDetachmentDone(rs.getString("detachmentDone"));
			return marque;
		}
	}

//	@Override
//	public List<BaseFileStatus> marqueCountt04() {
//
//		List<BaseFileStatus> li = jdbctemplate.query("select \r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where [accno remark] != 'No Mandate' and T04_Flag = 'Y' and finalRemark='Ok To Process OneRS') as okToProcessOneRs,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where  T04_Flag = 'Y' and remark in  ('Need To Be Check','Partial OK') and  [accno remark] != 'No Mandate') as checkingDone,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark='Partial OK' and [accno remark] != 'No Mandate' and T04_Flag = 'Y') as partialOkPending,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark='Partial OK' and [accno remark] != 'No Mandate' and flag = 'N' and T04_Flag = 'Y') as partialOkDone,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark='Need To Be Check' and [accno remark] != 'No Mandate' and T04_Flag = 'Y') as needToBeCheckPending,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark='Need To Be Check' and [accno remark] != 'No Mandate' and flag = 'N' and T04_Flag = 'Y') as needToBeCheckDone,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark='One Rs Not Found' and [accno remark] != 'No Mandate' and T04_Flag = 'Y') as oneRsNotFound,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile] \r\n"
//				+ "where remark like '%discre%' and [accno remark] != 'No Mandate' and T04_Flag = 'Y') as discrepancy,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile]\r\n"
//				+ "where [accno remark] = 'No Mandate' and T04_Flag = 'Y') as noMandate,\r\n"
//				+ "(select count(*) as count from [payout].[dbo].[payoutfile]) as consoCount\r\n"
//				+ "",	new MarqueRowMapper());
//		return li;
//	}

	@Override
	public List<BaseFileStatus> marqueCount04() {

		List<BaseFileStatus> li = jdbctemplate.query("select \r\n"
				+ "(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks='Ok To Process') as okToProcessOneRs,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Flag='Y' and T04_Remarks in ('Need To Be Check','Partial OK') and T04_Remarks != 'No Mandate Found') as checkingDone,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks='Partial OK' and T04_Remarks != 'No Mandate Found' and T04_Flag='N') as partialOkPending,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks='Partial OK' and status != 'Discrepancy' and T04_Flag = 'Y') as partialOkDone,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks='Need To Be Check' and T04_Remarks != 'No Mandate Found' and T04_Flag='N') as needToBeCheckPending,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks='Need To Be Check' \r\n"
				+ "				and T04_Remarks='Need To Be Check' and T04_Flag = 'Y`') as needToBeCheckDone,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks='One Rs Not Found' and T04_Remarks != 'No Mandate Found' and T04_Flag != 'D') as oneRsNotFound,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks= 'Discrepacy' and T04_Flag='N') as discrepancy,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04] \r\n"
				+ "				where T04_Remarks = 'No Mandate Found' and  T04_Flag = 'Y') as noMandate,  \r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks = 'DataEntryPool') as dataEntry, \r\n"
				+ "				(select  count(*) as count from [payout].[dbo].[tbl_payoutfileT04]\r\n"
				+ "				where T04_Remarks = 'DataEntryPool' and T04_assignto is not null) as dataEntryPending,\r\n"
				+ "				(select count(*) as count from [payout].[dbo].[tbl_payoutfileT04] where T04_Remarks is not null ) as consoCount",	new MarqueRowMapper());
		return li;
	}

	@Override
	public List<BaseFileStatus> marqueCount01() {

		List<BaseFileStatus> li = jdbctemplate.query("select \r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ "  where T01_Remarks='Ok To Process'and T01_Flag = 'Y') as okToProcessOneRs,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] \r\n"
				+ " where T01_Flag='Y' and T01_Remarks in ('Need To Be Check','Partial OK') and T01_Remarks != 'No Mandate Found') as checkingDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Partial OK'  and T01_Flag='N') as partialOkPending,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Partial OK' and status != 'Discrepancy' and T01_Flag = 'Y') as partialOkDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Need To Be Check' and T01_Flag='Y') as needToBeCheckPending,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks='Need To Be Check'\r\n"
				+ " and T01_Remarks='Need To Be Check' and T01_Flag = 'Y`') as needToBeCheckDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] \r\n"
				+ " where T01_Remarks='One Rs Not Found' and T01_Flag != 'Y') as oneRsNotFound,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks like '%Dis%' and T01_Flag = 'Y' ) as discrepancy,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks = 'No Mandate Found' and  T01_Flag = 'Y') as noMandate,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks = 'DataEntryPool' and  T01_Flag = 'Y') as dataEntry,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] where T01_Flag = 'Y' ) as consoCount\r\n"
				+ "",	new MarqueRowMapperT01());
		return li;
	}
	
	@Override
	public List<BaseFileStatus> marqueCountT30() {

		List<BaseFileStatus> li = jdbctemplate.query("select \r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ "  where T01_Remarks='Ok To Process'and T01_Flag = 'Y') as okToProcessOneRs,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] \r\n"
				+ " where T01_Flag='Y' and T01_Remarks in ('Need To Be Check','Partial OK') and T01_Remarks != 'No Mandate Found') as checkingDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Partial OK'  and T01_Flag='N') as partialOkPending,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Partial OK' and status != 'Discrepancy' and T01_Flag = 'Y') as partialOkDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks='Need To Be Check' and T01_Flag='Y') as needToBeCheckPending,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] where T01_Remarks='Need To Be Check'\r\n"
				+ " and T01_Remarks='Need To Be Check' and T01_Flag = 'Y`') as needToBeCheckDone,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] \r\n"
				+ " where T01_Remarks='One Rs Not Found' and T01_Flag != 'Y') as oneRsNotFound,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks like '%Dis%' and T01_Flag = 'Y' ) as discrepancy,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks = 'No Mandate Found' and  T01_Flag = 'Y') as noMandate,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01]\r\n"
				+ " where T01_Remarks = 'DataEntryPool' and  T01_Flag = 'Y') as dataEntry,\r\n"
				+ " (select count(*) as count from [payout].[dbo].[tbl_payoutfileT01] where T01_Flag = 'Y' ) as consoCount\r\n"
				+ "",	new MarqueRowMapperT01());
		return li;
	}

	
	private static class MarqueRowMapperT01 implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus marque = new BaseFileStatus();
			marque.setOkToProcessOneRs(rs.getString("okToProcessOneRs"));
			marque.setCheckingDone(rs.getString("checkingDone"));
			marque.setPartialOkPending(rs.getString("partialOkPending"));
			marque.setPartialOk(rs.getString("partialOkDone"));
			marque.setNeedToBeCheckPending(rs.getString("needToBeCheckPending"));
			marque.setNeedToBeCheck(rs.getString("needToBeCheckDone"));
			marque.setOneRsNotFound(rs.getString("oneRsNotFound"));
			marque.setDiscrepancyCases(rs.getString("discrepancy"));
			marque.setNoMandate(rs.getString("noMandate"));
			marque.setDataEntry(rs.getString("dataEntry"));
			marque.setConsoCount(rs.getString("consoCount"));
			return marque;
		}
	}

  

	@Override
	public String insertbasicd_fileT30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR1T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4T30(String query, List<MapSqlParameterSource>params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}
	
	@Override
	public String insertglquery_fileR1T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}


	@Override
	public String insertpayinpayout_fileR1T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR2T30(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR1T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR2T01(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<String> fetchFileNameT180() {

		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[COI_FileName] where fileName in ('Payout File','Gl Query','Basic D','Epm File-180','Payin Payout File','Mandate Detachment Format Remark','Mandate Deatchment Apporval','Name Mimsatch Apporval','RepatTeamT180Confirmation') and flag = 'Y'",
				String.class);

	}

	@Override
	public List<String> fetchFileNameT30() {

		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[COI_FileName] where fileName in ('Epm File-30','Basic D T30','Gl Query T30','Payin Payout File T30','Payout FileT30') and flag = 'Y'",
				String.class);

	}

	@Override
	public List<String> fetchFileNameT04() {

		return jdbctemplate.queryForList(" select [fileName] from [payout].[dbo].[COI_FileName] where fileName in ('Gl Query T04','Basic D T04','Payin Payout File T04','Epm File-04') and flag = 'Y'",
				String.class);

	}

	@Override
	public List<String> fetchFileNameT01() {

		return jdbctemplate.queryForList("select [fileName] from [payout].[dbo].[COI_FileName] where fileName in ('Gl Query T01','Basic D T01','Payin Payout File T01','Epm File-01') and flag = 'Y'",
				String.class);

	}

	@Override
	public String insertnameMisMarchIpru(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	//AUG
	
	@Override
	public int baseProAugDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy')  and PAYOUT_DATE like'%-08%'", Integer.class);
		
		return count;
	}

	
	@Override
	public int baseProAugProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from [payout].[dbo].[BaseFileMISAllData] where Final_Remark = 'Discrepancy-Deatchment Done' and PAYOUT_DATE like'%-08%'", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='DataEntryPool' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProAugCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where SUBSTRING(PAYOUT_DATE, 4, 2) = '08' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
//==========================================jun========================================================================================================================================================================================================
	
	
	@Override
	public int baseProJunDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy')  and PAYOUT_DATE like'%-06%'", Integer.class);
		
		return count;
	}
	
	@Override
	public int baseProjunProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark = 'Discrepancy-Deatchment Done' and PAYOUT_DATE like'%-06%'", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='One Rs Not Found' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjunCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where SUBSTRING(PAYOUT_DATE, 4, 2) = '06' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	//=======================================jul=========================================
	@Override
	public int baseProjulProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
	
	@Override
	public int baseProJulDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy') and PAYOUT_DATE like'%-07%'", Integer.class);
		
		return count;
	}


	@Override
	public int baseProjulOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Detachment Done' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='One Rs Not Found' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProjulCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  SUBSTRING(PAYOUT_DATE, 4, 2) = '07' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
	//=======================================Sep=====================================================

	@Override
	public int baseProSepProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Detachment Done' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='One Rs Not Found' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProSepCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where SUBSTRING(PAYOUT_DATE, 4, 2) = '09' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
	//=======================================Oct=========================================

	@Override
	public int baseProOctProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Detachment Done' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='One Rs Not Found' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  SUBSTRING(PAYOUT_DATE, 4, 2) = '10' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
	//=======================================Nov=========================================

	@Override
	public int baseProNovProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark!='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovOkToProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='OK TO PROCESS' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark='No Mandate'  AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Discrepancy-Detachment Done' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where   Final_Remark='Discrepancy-EPM Request' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovDeatPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where    Final_Remark='Discrepancy-Deatchment Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseNovRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Repat Confirmation Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseNovRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Rectification Pending' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseNovNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='One Rs Not Found' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseNovIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where  Final_Remark='Refer To IPRU' AND SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseNovCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where SUBSTRING(PAYOUT_DATE, 4, 2) = '11' AND SUBSTRING(PAYOUT_DATE, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}
//===================================================================================================================================================
	@Override
	public int baseProDecProCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where finalRemark!='Refer To IPRU' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProDecOkToProCount(HttpSession s) {
	
 
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where finalRemark like 'OK%' and  [accno remark] != 'No Mandate'  AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
 
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProDecNoMandateCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where finalRemark='No Mandate'  AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProDecDeatDoneCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where  detachment_status='Discrepancy-Detachment Done' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'", Integer.class);
		
		return count;
	}

	@Override
	public int baseProDecNoDetEpmCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where   finalRemark='Discrepancy-EPM Request' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseProDecDeatPenCount(HttpSession s) {
	
	int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where detachment_status='Discrepancy-Detachment Pending' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'", Integer.class);
 
		
		return count;
	}

	@Override
	public int baseDecRepPenCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where  finalRemark='Repat Confirmation Pending' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseDecRectPenount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where  finalRemark='DataEntryPool' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseDecNotOneRsCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where  finalRemark='One Rs Not Found' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseDecIpruCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where discripancyreason like '%Name Mismatch%' and finalRemark='Discrepancy' AND SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public int baseDecCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[payoutfile] where SUBSTRING(maturitydate, 4, 2) = '12' AND SUBSTRING(maturitydate, 7, 4) = '2024'\r\n"
				+ "", Integer.class);
		
		return count;
	}

	@Override
	public List<BaseFileStatus> allCountAsPerMaturityDate() {
 
		List<BaseFileStatus> li = jdbctemplate.query("SELECT  CASE \r\n"
				+ " WHEN  finalRemark not in ('OK TO PROCESS ONE RS','OK TO PROCESS','Discrepancy','No Mandate') and maturitydate not like '%-11%' \r\n"
				+ " THEN CONCAT('maturity date is ', maturitydate, ' and remark is ', finalRemark) \r\n"
				+ " ELSE 'Condition Not Met' \r\n"
				+ " END AS remark_status \r\n"
				+ "FROM payoutfile where finalRemark not in ('OK TO PROCESS ONE RS','OK TO PROCESS','Discrepancy','No Mandate')   and maturitydate not like '%-11%' order by maturitydate ",	new MarqueRowMapperForAllData());
		
		return li;
	}

	private static class MarqueRowMapperForAllData implements RowMapper<BaseFileStatus> {
		@Override
		public BaseFileStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileStatus marque = new BaseFileStatus(); 
		//	marque.setMaturitydate(rs.getString("maturitydate"));
		//	marque.setFinalRemark(rs.getString("finalRemark"));
			marque.setRemarkStatus(rs.getString("remark_status"));
			return marque;
		}
	}

	@Override
	public int baseProDecDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject(" select COUNT (*) from  [payout].[dbo].[payoutfile] where detachment_status in ('Discrepancy-Detachment' , 'Discrepancy-Detachment Pending') and maturitydate not like '%-11%'", Integer.class);
		
		return count;
	}

	
 
	@Override
	public int baseProSepDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy')  and PAYOUT_DATE like'%-09%'", Integer.class);
		
		return count;
	}

	@Override
	public int baseProOctDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy')  and PAYOUT_DATE like'%-10%'", Integer.class);
		
		return count;
	}

	@Override
	public int baseProNovDisCount(HttpSession s) {
	
		int count=jdbctemplate.queryForObject("select COUNT (*) from  [payout].[dbo].[BaseFileMISAllData] where Final_Remark  in('Discrepancy')  and PAYOUT_DATE like'%-11%'", Integer.class);
		
		return count;
	}

	@Override
	public List<String> fetchFileNameT90() {

		return jdbctemplate.queryForList(" select [fileName] from [payout].[dbo].[COI_FileName] where fileName in ('Epm File-90','Basic D T90','Gl Query T90','Payin Payout File T90') and flag = 'Y'",
				String.class);
	}

	@Override
	public String insertemp_fileT90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertbasicd_fileT90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR1T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR5T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR4T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR3T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertglquery_fileR2T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR1T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertpayinpayout_fileR2T90(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public List<BaseFileStatus> marqueCount90() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String insertMandateDetachExtra_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	@Override
	public String insertMandateDetachExtra_fileT90(String sql, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
		
		jdbctemplate.update("update [payout].[dbo].[MandateDetachExtra_fileT90] set accno = replace(replace(accno, '.', ''),',','')");

		jdbctemplate.update("update a set  a.bank_details_remark_Mandate = b.bankDetailRemark,a.jobDate = b.jobType,a.attachDetachStatus=b.status, a.detachment_status = 'Mandate Attach Done' from [payout].[dbo].[tbl_payoutfileT90] a inner join [payout].[dbo].[MandateDetachExtra_fileT90] b on a.contractno = b.ContractNo and a.bankaccno = b.accno");

		
		return rowAff.toString();
	}

	@Override
	public String insertDeatchmentT90 (String sql, List<MapSqlParameterSource> params) {
		// TODO Auto-generated method stub
		

		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
	
	 	 
		jdbctemplate.update("update tbl_payoutfileT90 set detachment_status='Discrepancy-Detachment Pending' where T90_finalRemarks like 'Dis%'");
		
		jdbctemplate.update("update a set a.detachment_status='Discrepancy-Detachment Done', a.callid = b.CALLID from  [payout].[dbo].[tbl_payoutfileT90] a , [payout].[dbo].[tbl_DetachmentDoneT90] b  where a.contractno = b.Policy  and a.maturitydate = b.PAYOUT_DATE");
	 
		return rowAff.toString();
		
		
	}

	@Override
	public String insertMandateAttachT90_file(String sql, List<MapSqlParameterSource> paramList1) {

		int[] rowAff = jdbcTemplate.batchUpdate(sql, paramList1.toArray(new SqlParameterSource[paramList1.size()]));

		jdbctemplate.update(
				"update [payout].[dbo].[MandateAttachT90] set AcountNo = replace(replace(AcountNo, '.', ''),',','')");

		jdbctemplate.update(
				" update a set a.detachment_status = 'Mandate Attach Done' from [payout].[dbo].[tbl_payoutfileT90] a inner join [payout].[dbo].[MandateAttachT90] b on a.contractno = b.ContractNo and a.T90_AccNo = b.AcountNo");

 		return null;
	}

	@Override
	public String insertNmCodeListT90(String sql, List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String insertElePaymentData(String sql, List<MapSqlParameterSource> params) {
		
		int[] rowAff = jdbcTemplate.batchUpdate(sql, params.toArray(new SqlParameterSource[params.size()]));
	  
		return rowAff.toString();
		
		
	}

	@Override
	public String insertemail_file(String query, List<MapSqlParameterSource> params) {
		int[] rowAff = jdbcTemplate.batchUpdate(query, params.toArray(new SqlParameterSource[params.size()]));
		return rowAff.toString();
	}

	
	

	
	

}
