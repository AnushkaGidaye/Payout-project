package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Service
public class FreelookRepoImpl implements FreelookRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchFileName() {            //upload file
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[freelook_FileName] where flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList(        //export file
				"select [filename] from [payout].[dbo].[tbl_FreelookExportFile] where flag = 'Y'", String.class);
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query("select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] != '"
				+ username + "' and processName = 'SRU' ", new showlistofvalidationuser());
		return l;
	}

	private static class showlistofvalidationuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;

		}
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		UserModel loginuser1 = (UserModel) s.getAttribute("user");
		String username = loginuser1.getEmpid();

		List<UserModel> l = jdbctemplate.query(
				"select [emp id] FROM [payout].[dbo].[tbl_user] where [emp id] = '" + username + "' ",
				new showlistofloginuser());
		return l;
	}

	private static class showlistofloginuser implements RowMapper<UserModel> {
		@Override
		public UserModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			UserModel user = new UserModel();
			user.setEmpid(rs.getString("emp id"));
			return user;
		}
	}

	@Override
	public int freelookCount(HttpSession s) {
	  String sql = "select count(*) FROM [payout].[dbo].[tbl_freelook] WHERE (callsource NOT IN ('legal') or callsource is null) and ContractPolicy_status in('FL','CFi') and PAY_TYPE in('3','7','6','B','C') and OneRupeeFlag !='Y' and callid is Not NULL";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public int TppCasesCount(HttpSession s) {
		String sql = "select count(*) from [payout].[dbo].[FreelookTpp]";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public int freelookDiscrpancyCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] WHERE ContractPolicy_status  in( 'FL','CFL')",
				Integer.class);
		return count;
	}

	@Override
	public int freelookPayoutContractCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[Payout_Contract_Level_Prompt_freelook]", Integer.class);

		return count;
	}
	@Override
	public int freelookWebEftCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				" SELECT count(*)  FROM [payout].[dbo].tbl_freelook where  Collection_Ageing < 120 and Pay_Type in ('3','7','6','B','C')", Integer.class);

		return count;
	}
	

	// =====================================================================

	@Override
	public List<FreelookModel> freelookCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook]  where ContractPolicy_status  in( 'FL','CFL') and PAY_TYPE in('3','7','6','B','C') and OneRupeeFlag !='Y' and callid is Not NULL  ORDER BY subtype ASC",
				new freelookCaseRowMapper());
		return l;
	}

	private static class freelookCaseRowMapper implements RowMapper<FreelookModel> {
		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
//			freelook.setCallsource(rs.getString("callsource"));
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setAgeing(rs.getString("ageing"));

			return freelook;
		}
	}

//	====================================================================

	// discrepancy cases

	@Override
	public List<FreelookModel> freelookPayoutContractList(HttpSession s) {

		List<FreelookModel> l = jdbctemplate.query(
				"SELECT ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing FROM tbl_freelook where ContractPolicy_status NOT IN('FL','CFI')",
				new freelookPayoutContractRowMapper());
		return l;
	}

	private static class freelookPayoutContractRowMapper implements RowMapper<FreelookModel> {
		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setAgeing(rs.getString("ageing"));
			return freelook;
		}
	}

	@Override
	public List<DiscrepancyModel> DiscrepancyList(HttpSession s) {
		List<DiscrepancyModel> d = jdbctemplate.query("Select PolicyNo from [payout].[dbo].[tbl_discrepancyCases] ",
				new DiscrpancyCaseRowMapper());
		return d;
	}

	public static class DiscrpancyCaseRowMapper implements RowMapper<DiscrepancyModel> {

		@Override
		public DiscrepancyModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			DiscrepancyModel discrepancy = new DiscrepancyModel();
			discrepancy.setPolicyno(rs.getString("PolicyNo"));

			return discrepancy;
		}

	}

	@Override
	public List<FreelookModel> freelookDiscrpancyCaseList(HttpSession s) {
		List<FreelookModel> p = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook]  where ContractPolicy_status  in( 'FL','CFL') union select ROW_NUMBER() over(order by [callsource] asc) as srno,PolicyNo,callid,subtype,ageing from tbl_discrepancyCases",
				new freelookDiscrpancyCaseRowMapper());
		return p;
	}

	public static class freelookDiscrpancyCaseRowMapper implements RowMapper<FreelookModel> {

		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setAgeing(rs.getString("ageing"));

			return freelook;
		}

	}

	
	@Override
	public List<FreelookModel> freelookWebEftCaseList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"SELECT ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,Collection_Ageing FROM tbl_freelook where Collection_Ageing < 120 and Pay_Type in ('3','7','6','B','C')",
				new freelookWebEftCaseRowMapper());
		return l;
 	}
	
	public static class freelookWebEftCaseRowMapper implements RowMapper<FreelookModel> {

		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setCollection_Ageing(rs.getString("Collection_Ageing"));

			return freelook;
		}

	}
	
	
	
//==================================================================================================	

	@Override
	public List<FreelookModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId) {
		List<FreelookModel> l = jdbctemplate.query(
				"select  * from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ? and countif='1' ",
				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<FreelookModel> {

		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setCallid(rs.getString("callid"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setApplicationno(rs.getString("applicationno"));
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setCustomerFullName(rs.getString("customer fullname"));
			freelook.setCustid(rs.getString("custid"));
			freelook.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			freelook.setHoldcallid(rs.getString("holdcallid"));
			freelook.setHoldDate(rs.getString("holdDate"));
			freelook.setHoldsubtype(rs.getString("holdsubtype"));
			freelook.setHoldowner(rs.getString("holdowner"));
			freelook.setLocation1(rs.getString("location1"));
			freelook.setHoldReason(rs.getString("holdReason"));
			freelook.setCallsource(rs.getString("callsource"));
			freelook.setSumAssured(rs.getString("sumAssured"));
			freelook.setStampDuty(rs.getString("stampDuty"));
			freelook.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			freelook.setTest(rs.getString("test"));
			freelook.setCharges(rs.getString("charges"));
            freelook.setDrcode(rs.getString("drcode"));
//			freelook.setIfsc(rs.getString("ifsc"));
//			freelook.setAccountNumber(rs.getString("BANK_ACCOUNT_NO"));
//			assignment.setMailredate(rs.getString("mailrecdate"));
//			assignment.setAssignby(rs.getString("assignedby"));
//			assignment.setClientid(rs.getString("clientid"));
//			assignment.setCustname(rs.getString("clientname"));
//			assignment.setNotesbyassignor(rs.getString("notesbyassignor"));
//			assignment.setSubtype(rs.getString("subtype"));
//			assignment.setPolicystatus(rs.getString("policystatus"));
//			assignment.setSuspenseamt(rs.getString("suspenseamount"));
//			assignment.setRemark(rs.getString("remarks"));
//			assignment.setReason(rs.getString("reason"));
//			assignment.setAccountnumber(rs.getString("bankaccno"));
//			assignment.setIfsccode(rs.getString("ifsc"));
//			assignment.setMicrcode(rs.getString("micrcode"));
//			assignment.setMergeifsc(rs.getString("mergeifsc"));
//			assignment.setBankname(rs.getString("bankname"));
//			assignment.setNmcode(rs.getString("nmcode"));
//			assignment.setBranchname(rs.getString("branchname"));
//			assignment.setFinalamt(rs.getString("finalamt"));
//			assignment.setProductcode(rs.getString("productcode"));
//			assignment.setPaymentreason(rs.getString("paymentreason"));
//			assignment.setPaymenttype(rs.getString("paymentype"));

			return freelook;
		}

	}

//==============================================================================

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);

	}

	@Override
	public List<FreelookModel> fetchfreelookPolicy(HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * @Override public String insertDiscrCases(DiscrepancyModel discrepancy) {
	 * 
	 * jdbctemplate.update(
	 * "insert into [payout].[dbo].[tbl_discrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)"
	 * ,discrepancy.getPolicyNO(), discrepancy.getCustomerName(),
	 * discrepancy.getClientID(), discrepancy.getDiscrepancyTag()
	 * 
	 * ); return null ; }
	 */

	@Override
	public String updateOneRupee(String policyno) {

		jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set OneRupeeFlag='Y' where policyno=?", policyno);

		return null;
	}

	@Override
	public String saveDis(DiscrepancyModel discrepancy) {

		String sql = "insert into [payout].[dbo].[tbl_discrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
		jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
				discrepancy.getDiscrepancyTag());
		return null;
	}

	@Override
	public List<TppCaseModel> tppCaseList(HttpSession s) { // UI policy list show click on dataentry
		List<TppCaseModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[FreelookTpp]",
				new tppCaseRowMapper());
		return l;
	}

	private static class tppCaseRowMapper implements RowMapper<TppCaseModel> {
		@Override
		public TppCaseModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			TppCaseModel tppcase = new TppCaseModel();
			tppcase.setSrNO(rs.getString("srNO"));
			tppcase.setPolicyno(rs.getString("policyno"));
			tppcase.setCallid(rs.getString("callid"));
//			freelook.setCallsource(rs.getString("callsource"));

			return tppcase;
		}
	}

//	--------------------------------------------Export------------------------------------------------

	@Override
	public List<FreelookModel> bulkAssClosurefile(String startdate, String enddate) {

		final String query = "select callid from [payout].[dbo].[tbl_freelook] where  todadate between '" + startdate
				+ "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<FreelookModel> bulkAssCreationfile(String startdate, String enddate) {

		final String query = "select callid from [payout].[dbo].[tbl_freelook] where  todadate between '" + startdate
				+ "' and '" + enddate + "'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	

	

}
