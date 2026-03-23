package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.ElectronicModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Service
public class FreelookRepoImpl implements FreelookRepo {

	@Autowired
	JdbcTemplate jdbctemplate;
	@Autowired
	private DataSource dataSource;

	@Autowired
	private DataSource datasource; // connection use

	@Override
	public List<String> fetchFileName() { // upload file
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[freelook_FileName] where flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> fetchReuploadName() { // upload file
		return jdbctemplate.queryForList(
				" select [FileName] from [payout].[dbo].[freelook_FileName] where FileName in ('Cordys Case Status Report PRN','Cordys Case Status Report','Spaarc Assignment Report-Daily','PRN Upload','Name Checking Sampling Status','Hold Release','PB Cases') and flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_FreelookExportFile] where flag = 'Y' order by filename",
				String.class);
	}

	@Override
	public List<String> exportDiscrepancy() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_FreelookExportFile] where flag = 'Y' and filename in('Discrepancy','BA Creation SPC','BA Creation Others')",
				String.class);
	}

	@Override
	public List<String> exportOners() {
		return jdbctemplate.queryForList(
				"select [filename] from [payout].[dbo].[tbl_FreelookExportFile] where flag = 'Y' and filename = 'Re1 Authentication'",
				String.class);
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
	public int TppCasesCount(HttpSession s) {
		String sql = "select count(*) from [payout].[dbo].[tbl_freelook] where Mapp_Flag = 'TPP' and Current_Status = 'THIRD PARTY PAYMENT POOL'";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public int freelookPayoutContractCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[Payout_Contract_Level_Prompt_freelook]", Integer.class);

		return count;
	}

	@Override
	public int freelookAssignmentResolved(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='Assignment_Resolve'",
				Integer.class);
		return count;
	}

	// =====================================================================

	@Override
	public int freelookReversalReprocessCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='ReversalY' and Current_Status = 'REVERSAL REPROCESS POOL'",
				Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookReversalReprocessCaseList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype from [payout].[dbo].[tbl_freelook] where  Mapp_Flag='ReversalY' and Current_Status = 'REVERSAL REPROCESS POOL' ORDER BY srno ASC\r\n"
						+ "",
				new freelookAssignmentRowMapper());
		return l;
	}

	// ======================================================================

	@Override
	public List<FreelookModel> freelookAssignmentResolvedCaseList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype from [payout].[dbo].[tbl_freelook] where  Mapp_Flag='Assignment_Resolve' ORDER BY srno ASC",
				new freelookAssignmentRowMapper());
		return l;
	}

	private static class freelookAssignmentRowMapper implements RowMapper<FreelookModel> {
		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setSubtype(rs.getString("subtype"));

			return freelook;
		}
	}

	// ==================================Data Entry
	// Reserve===============================================================
	@Override
	public int freelookReserveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='ReservePool'", Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> FreelookReserveList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype from [payout].[dbo].[tbl_freelook] where  Mapp_Flag='ReservePool' ORDER BY srno ASC",
				new freelookResolveRowMapper());
		return l;
	}

	private static class freelookResolveRowMapper implements RowMapper<FreelookModel> {
		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			FreelookModel freelook = new FreelookModel();
			freelook.setSrno(rs.getString("srno"));
			freelook.setPolicyno(rs.getString("policyno"));
			freelook.setCallid(rs.getString("callid"));
			freelook.setSubtype(rs.getString("subtype"));

			return freelook;
		}
	}

//==========================================Freelook Data ENtry =================================================================
	@Override
	public int freelookCount(HttpSession s) {
		// String sql ="select count(*) FROM [payout].[dbo].[tbl_freelook] where
		// OneRupeeFlag is null and ( BANK_ACCOUNT_NO IS NULL or BANK_ACCOUNT_NO = '' or
		// BANK_ACCOUNT_NO='0') and Mapp_Flag='DataEntryY' ";
		String sql = "select count(*) FROM [payout].[dbo].[tbl_freelook] where OneRupeeFlag is null and Mapp_Flag='DataEntryY' ";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<FreelookModel> l = jdbctemplate.query(
		/*
		 * "select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook]  where ContractPolicy_status  in( 'FL','CFL') and PAY_TYPE in('3','7','6','B','C') and OneRupeeFlag !='Y' and callid is Not NULL  ORDER BY subtype ASC"
		 * ,
		 */
//				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where OneRupeeFlag is null and  ( BANK_ACCOUNT_NO IS NULL or BANK_ACCOUNT_NO = '' or BANK_ACCOUNT_NO='0') and Mapp_Flag='DataEntryY' ORDER BY srno ASC",
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where OneRupeeFlag is null and Mapp_Flag='DataEntryY' ORDER BY srno ASC",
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
			freelook.setSubtype(rs.getString("subtype"));
			freelook.setAgeing(rs.getString("ageing"));

			return freelook;
		}
	}

	// ====================================== Web Eft Resolve Cases
	// =========================================

	@Override
	public int FreelookWebEftResolveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='EFT_RESOLVE'", Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> FreelookWebEftResolveList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where Mapp_Flag='EFT_RESOLVE' ORDER BY srno ASC",
				new freelookCaseRowMapper());
		return l;
	}

//============================================ One Rupee Cases 	==============================================================

	@Override
	public int freelookOneRupeeCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] WHERE OneRupeeFlag='Y'", Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookOneRupeeList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where OneRupeeFlag='Y'",
				new freelookCaseRowMapper());
		return l;
	}

//=========================================Discrepancy Cases  ==============================================

	@Override
	public int freelookDiscrpancyCount(HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='DiscrepancyY' and upl_date = '"
						+ today + "'",
				Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookDiscrpancyCaseList(HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

		List<FreelookModel> p = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,PolicyNo,callid,subtype,ageing,Remark from tbl_freelook where Mapp_Flag='DiscrepancyY' and upl_date = '"
						+ today + "'",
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
			freelook.setRemark(rs.getString("remark"));

			return freelook;
		}

	}

	// ========================================TPP Reserve
	// ==================================================================

	@Override
	public int freelookTppResolveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag='TPP_Resolve'", Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookTppResolveCaseList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where Mapp_Flag = 'TPP_Resolve'",
				new freelookCaseRowMapper());
		return l;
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

//============================================== WEB Cases Mapp flag web-EFT ============================================================================	

	@Override
	public int freelookWebEftCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where Mapp_Flag = 'Web-Eft' and Mapp_Flag !='EFT_RESOLVE'",
				Integer.class);
		return count;
	}

	@Override
	public List<FreelookModel> freelookWebEftCaseList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(

				"SELECT ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,CollectionReceipt_Date FROM tbl_freelook where Mapp_Flag = 'Web-Eft' and Mapp_Flag !='EFT_RESOLVE'",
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
			freelook.setCollectionReceipt_Date(rs.getString("CollectionReceipt_Date"));

			return freelook;
		}

	}

//==================================================================================================	

	@Override
	public List<FreelookModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callId) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();

		List<FreelookModel> l = jdbctemplate.query(
				"select top(1)* from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ? and upl_date =?",
				new ToDoListintenalRowMapper1(), policyNo, callId, today);
		return l;
	}

	// ==============================================================================================
	@Override
	public List<FreelookModel> fetchWebEftDE(String policyNo, HttpSession s, String callId) {

		List<FreelookModel> l = jdbctemplate.query(
				"select top(1)* from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

//================================================================================================

	@Override
	public List<FreelookModel> fetchReservePolicy(String policyNo, HttpSession s, String callId) {
		List<FreelookModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callId);
		return l;
	}

//====================================================================================================

	@Override
	public List<FreelookModel> fetchReversalCases(String policyNo, HttpSession s, String callID) {
		List<FreelookModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

	@Override
	public List<FreelookModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId) {

		List<FreelookModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_freelook] where policyno=? and callid= ?",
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
			freelook.setHoldflag(rs.getString("holdflag"));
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
			freelook.setMasterBankAccount(rs.getString("masterBankAccount"));
			freelook.setMasterIFSC(rs.getString("masterIFSC"));
			freelook.setMasterNmCode(rs.getString("masterNmCode"));
			freelook.setHoldflag(rs.getString("holdflag"));
			freelook.setClientId(rs.getString("clientID"));
			freelook.setMICRCode(rs.getString("MICRCode"));
			freelook.setCollectionReceipt_Number(rs.getString("CollectionReceipt_Number"));
			freelook.setCollectionReceipt_Date(rs.getString("CollectionReceipt_Date"));
			freelook.setPAY_TYPE(rs.getString("PAY_TYPE"));
			freelook.setCollectionOrig_Amount(rs.getString("CollectionOrig_Amount"));
			freelook.setCollection_cheque_date(rs.getString("collection_cheque_date"));
			freelook.setCollection_cheque_number(rs.getString("collection_cheque_number"));
			freelook.setCollectionCheque_Type(rs.getString("CollectionCheque_Type"));
			freelook.setAssignid(rs.getString("assign id"));
			freelook.setAssigneeName(rs.getString("assign name"));
			freelook.setStatusDecision(rs.getString("StatusDecision"));
			freelook.setMedicalCharges(rs.getString("MEDICAL"));
			freelook.setCurrent_Status(rs.getString("Current_Status"));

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
	public String updateOneRupee(FreelookModel freelook) {

		String sql = "update [payout].[dbo].[tbl_freelook] set Mapp_Flag='RE1_PENDING', Current_Status='RE1_PENDING', OneRupeeFlag='Y',[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,PAY_TYPE=? , INSTRUCTIONS=? where policyno=?";
		jdbctemplate.update(sql, freelook.getCustomerFullName(), freelook.getAccountNumber(), freelook.getIfsc(),
				freelook.getBankname(), freelook.getPaymentMode(), freelook.getNmcode(), freelook.getBranchName(),
				freelook.getPaymentMode(), freelook.getInstruction(), freelook.getPolicyno());
		return sql;
	}

	@Override
	public String updateSplitDiscrepancy(FreelookModel freelook) {
		String sql = "update [payout].[dbo].[tbl_freelook] set SplitFlag='DiscrepancyY',splitClientType=?,splitVpolicy=?,splitNreNro=?,splitPaymentMode=?,splitMaccount=?,splitVaccount=?,splitMifsc= ?,splitInstruction=?,splitDiscrepancyReason=? where policyno=?";
		jdbctemplate.update(sql, freelook.getSplitclientType(), freelook.getSplitVpolicy(), freelook.getSplitNreNro(),
				freelook.getSplitpaymentMode(), freelook.getSplitaccountNumber(), freelook.getVaccount(),
				freelook.getSplitifsc(), freelook.getSplitinstructions(), freelook.getSplitdiscrepancy(),
				freelook.getPolicyno());
		return sql;
	}

//	String sql = "insert into [payout].[dbo].[tbl_discrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
//	jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
//			discrepancy.getDiscrepancyTag());
//	return null;

//	@Override
//	public String updateSplitPayment(FreelookModel freelook) {
//
//		String sql = "update [payout].[dbo].[tbl_freelook] set SplitFlag='SplitY',splitClientType=?,splitVpolicy=?,splitNreNro=?,splitPaymentMode=?,splitMaccount=?,splitVaccount=?,splitMifsc= ?,splitInstruction=? where policyno=?";
//		jdbctemplate.update(sql, freelook.getSplitclientType(), freelook.getSplitVpolicy(), freelook.getSplitNreNro(),
//				freelook.getSplitpaymentMode(), freelook.getSplitaccountNumber(), freelook.getVaccount(),
//				freelook.getSplitifsc(), freelook.getSplitinstructions(), freelook.getPolicyno());
//		return sql;
//	}

	@Override

	public void updateSplitPayment(FreelookModel freelook) {
		String splitFlag = "SplitY";
		String sql = "insert into [payout].[dbo].[tbl_freelook] ([SplitFlag], [splitClientType], [splitVpolicy] ,[splitNreNro] ,[splitPaymentMode] ,[splitMaccount], [splitVaccount], [splitMifsc], [splitInstruction]) values (?,?,?,?,?,?,?,?,?)";
		jdbctemplate.update(sql, splitFlag, freelook.getSplitclientType(), freelook.getSplitVpolicy(),
				freelook.getSplitNreNro(), freelook.getSplitpaymentMode(), freelook.getSplitaccountNumber(),
				freelook.getVaccount(), freelook.getSplitifsc(), freelook.getSplitinstructions());
	}

	@Override
	public String moveReservePool(FreelookModel freelook) {
		String sql = "update [payout].[dbo].[tbl_freelook] set Mapp_Flag='ReservePool', Current_Status='RESERVE POOL' [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ? where policyno=?";
		jdbctemplate.update(sql, freelook.getCustomerFullName(), freelook.getAccountNumber(), freelook.getIfsc(),
				freelook.getBankname(), freelook.getPaymentMode(), freelook.getNmcode(), freelook.getBranchName(),
				freelook.getPolicyno());
		return sql;
	}

	@Override
	public String updateweb(FreelookModel freelook) {
		String sql = "update [payout].[dbo].[tbl_freelook] set Mapp_Flag='EFT_RESOLVE', [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,Remark=?,gateway=? where policyno=?";
		jdbctemplate.update(sql, freelook.getCustomerFullName(), freelook.getAccountNumber(), freelook.getIfsc(),
				freelook.getBankname(), freelook.getPaymentMode(), freelook.getNmcode(), freelook.getBranchName(),
				freelook.getDiscrepancyTag(), freelook.getGateway(), freelook.getPolicyno());
		return sql;
	}

	@Override
	public String saveDiscrepancy(FreelookModel freelook) {
		String sql = "update [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY',Current_Status='DISCREPANCY POOL' ,[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,Discrepancy_Remark=? where policyno=?";
		jdbctemplate.update(sql, freelook.getCustomerFullName(), freelook.getAccountNumber(), freelook.getIfsc(),
				freelook.getBankname(), freelook.getPaymentMode(), freelook.getNmcode(), freelook.getBranchName(),
				freelook.getDiscrepancyTag(), freelook.getPolicyno());
		return sql;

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
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid from [payout].[dbo].[tbl_freelook] where Mapp_Flag = 'TPP' and Current_Status = 'THIRD PARTY PAYMENT POOL'",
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
	public List<FreelookModel> bulkAssCreationSPCfile(String startdate, String enddate) {

		jdbctemplate.update(
				" update [payout].[dbo].[tbl_freelook] set Current_Status='Assigned to SPC' where Mapp_Flag='DiscrepancyY' and  Current_Status = 'DISCREPANCY POOL' and Discrepancy_Remark in ('Policy cancellation not done')");

		final String query = "SELECT callid,CASE WHEN Discrepancy_Remark in ('Policy cancellation not done') THEN 'CustomerService' END AS AssigneeGroup,\r\n"
				+ " CASE WHEN Discrepancy_Remark in ('Policy cancellation not done') THEN 'SPC' \r\n"
				+ " WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, \r\n"
				+ " CASE WHEN Discrepancy_Remark in ('Policy cancellation not done') THEN 'SPC' \r\n"
				+ " WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee,\r\n"
				+ "  CASE WHEN Discrepancy_Remark in ('Policy cancellation not done') THEN 'SPC' \r\n"
				+ " WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee,\r\n"
				+ " Discrepancy_Remark,   \r\n"
				+ " CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision, \r\n"
				+ " policyno FROM [payout].[dbo].[tbl_freelook] \r\n"
				+ " WHERE Mapp_Flag='DiscrepancyY'  and Discrepancy_Remark='Policy cancellation not done' and  upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

//======================================================================================================	

	@Override
	public List<FreelookModel> bulkAssClosurefile(String startdate, String enddate) {

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set SPAARCREMARKS = Discrepancy_Remark  where Discrepancy_Remark is not null and Discrepancy_Remark !=''");

		final String query = " select callid,'COPS','Finops-Payouts','Finops-Payouts', Discrepancy_Remark,'PDR'from [payout].[dbo].[tbl_freelook] where  \r\n"
				+ "Mapp_Flag = 'DiscrepancyY'  and  upl_date between '" + startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> ExportList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					ExportList.add(student);
				}
				return ExportList;
			}
		});

	}

//==========================================================================================================

	@Override
	public List<FreelookModel> bulkAssClosureTPP(String startdate, String enddate) {

		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts', 'This Third Party Case Please Create Third Party Client Id','PDR' from [payout].[dbo].[tbl_freelook] where Mapp_Flag = 'TPP'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> ExportList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					ExportList.add(student);
				}
				return ExportList;
			}
		});

	}

//===========================================================================================================

	@Override
	public List<FreelookModel> bulkAssCreationOthersfile(String startdate, String enddate) {
		final String query = "SELECT callid, \r\n" + " CASE  \r\n"
				+ " WHEN Groupname = 'Branch'   THEN 'Branch' Else 'COPS'  \r\n" + " END AS AssigneeGroup,  \r\n"
				+ " CASE WHEN  \r\n" + " Groupname = 'Branch' THEN Subgroup else 'Finops - Payouts'   \r\n"
				+ " END AS SubGroup,  \r\n" + " CASE WHEN Groupname = 'Branch'  THEN ASSIGNEE_NAME  \r\n"
				+ " ELSE 'Finops - Payouts' END AS Assignee,\r\n" + " Remark,  \r\n"
				+ " CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2'  \r\n"
				+ " ELSE 'J2' END AS Decision,	 \r\n" + " policyno   \r\n" + " FROM tbl_freelook \r\n"
				+ " WHERE Mapp_Flag='DiscrepancyY' \r\n"
				+ " and Remark not in ('Policy cancellation not done') and Remark ='' or Remark is null and Mapp_Flag = 'DiscrepancyY'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

//=======================================================================================================

	@Override
	public List<FreelookModel> bulkAssCreationTPP(String startdate, String enddate) {

		final String query = "SELECT callid,CASE WHEN Remark in ('Policy cancellation not done') THEN  'CustomerService' Else 'CustomerService' END AS AssigneeGroup, CASE WHEN Remark in ('Policy cancellation not done') THEN 'SPC' WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, CASE WHEN Remark in ('Policy cancellation not done') THEN 'SPC' WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee, Remark, CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision, policyno FROM tbl_freelook WHERE Mapp_Flag='TPP'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

//=========================================================================================================

	@Override
	public List<FreelookModel> bulkAssCreationfile(String startdate, String enddate) {

		/*
		 * final String query = "SELECT callid,\r\n" + "CASE \r\n" +
		 * "WHEN Groupname = 'Branch'   THEN 'Branch' Else 'CustomerService' \r\n" +
		 * "END AS AssigneeGroup, \r\n" + "CASE WHEN \r\n" +
		 * "Groupname = 'Branch' THEN Subgroup\r\n" + " END AS SubGroup, \r\n" +
		 * "CASE WHEN Groupname = 'Branch'  THEN ASSIGNEE_NAME \r\n" +
		 * "ELSE 'Team Email' END AS Assignee,\r\n" + "Remark, \r\n" +
		 * "CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' \r\n"
		 * + "ELSE 'J2' END AS Decision, \r\n" + "policyno \r\n" +
		 * "FROM tbl_freelook \r\n" + "WHERE Mapp_Flag = 'DiscrepancyY'";
		 */
		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService'\r\n"
				+ "WHEN callsource IN ('CSU-Corres', 'IT','Branch') THEN 'CustomerService'\r\n"
				+ " WHEN callsource = 'SRU' THEN 'CustomerService'\r\n"
				+ " WHEN callsource = 'CLAIMS' THEN 'Claims'\r\n"
				+ " WHEN callsource = 'Central Misselling' THEN 'CustomerService' \r\n"
				+ " WHEN Discrepancy_Remark = 'Policy cancellation not done' THEN 'CustomerService' END AS AssigneeGroup,\r\n"
				+ " CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' \r\n"
				+ "  WHEN Discrepancy_Remark = 'Policy cancellation not done' THEN 'SPC' \r\n"
				+ " ELSE callsource END AS SubGroup,\r\n"
				+ " CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email'\r\n"
				+ "   WHEN Discrepancy_Remark = 'Policy cancellation not done' THEN 'SPC'\r\n"
				+ "   ELSE callsource END AS Assignee,\r\n"
				+ "   case when Discrepancy_Remark = 'Policy cancellation not done' THEN 'Policy cancellation not done' else SPAARCREMARKS\r\n"
				+ "END AS SPAARCREMARKS,\r\n"
				+ " CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision,\r\n"
				+ " policyno FROM tbl_freelook WHERE Mapp_Flag='DiscrepancyY'\r\n"
				+ " and callsource in ('SPC', 'SRU','IGMS','IT','Branch','CSU-Corres','Central Misselling')  and  upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Assigned to Branch' , Current_Status='Assigned to Branch' where Mapp_Flag='DiscrepancyY' and callsource='Branch'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Assigned to CSU' , Current_Status='Assigned to CSU' where Mapp_Flag='DiscrepancyY' and callsource in ('IT', 'CSU-Corres','CSU')");

		jdbctemplate.update(
				" update [payout].[dbo].[tbl_freelook] set Remark='Assigned to SPC' , Current_Status='Assigned to SPC' where Mapp_Flag='DiscrepancyY' and Discrepancy_Remark = 'Policy cancellation not done'");

		jdbctemplate.update(
				" update [payout].[dbo].[tbl_freelook] set Remark='Assigned to Central Misselling' , Current_Status='Assigned to Central Misselling' where Mapp_Flag='DiscrepancyY' and callsource in ('Central Misselling')");

		jdbctemplate.update(
				" UPDATE [payout].[dbo].[tbl_freelook] SET Assignement_date = CONVERT(varchar, GETDATE(), 127) WHERE Assignement_date IS NULL and Mapp_Flag='DiscrepancyY'");

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}
//==========================================================================================================================

	@Override
	public List<FreelookModel> BulkCallCloseExport(String startdate, String enddate) {

//		final String query = "SELECT callid, \r\n"
//				+ "CASE WHEN Remark = 'Payment Process Done' \r\n"
//				+ "THEN CONCAT('Payment processed with PRN ',PRN_NUMBER , ' through ', paymentMode, ' and the same has been successfully processed on ',\r\n"
//				+ "CONVERT(varchar, GETDATE(),23)) END AS CloseDesc, \r\n"
//				+ "CASE WHEN Remark = 'Payment Process Done' THEN 'Query Processed' END AS ClosureType,\r\n"
//				+ "CASE WHEN days > '10' THEN 'Delay in Assignment closure' else '' END AS DefectReason \r\n"
//				+ "FROM tbl_freelook WHERE Remark = 'Payment Process Done' and PRN_NUMBER != ''";

		final String query = " SELECT callid,  \r\n" + " CASE WHEN Remark = 'Payment Process Done'\r\n"
				+ " THEN CONCAT('Payment processed with PRN ',PRN_NUMBER , ' through ', PAY_TYPE,'mode and same has been successfully processed on ',tot_Ele_DisbursalDate ) END AS CloseDesc,\r\n"
				+ " CASE WHEN Remark = 'Payment Process Done' THEN 'Query Processed' END AS ClosureType,  \r\n"
				+ " CASE WHEN days > '10' THEN 'Delay in Assignment closure' else '' END AS DefectReason   \r\n"
				+ " FROM tbl_freelook WHERE Remark = 'Payment Process Done' and PRN_NUMBER != '' ";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}
//===============================================================================================================================================

	@Override
	public boolean exereupload() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_freelook] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno] \r\n"
						+ "  ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime] \r\n"
						+ "  ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime] \r\n"
						+ " ,[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name] \r\n"
						+ " ,[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype] \r\n"
						+ " ,[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus] \r\n"
						+ " ,[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref] \r\n"
						+ " ,[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity] \r\n"
						+ " ,[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile] \r\n"
						+ " where owner = 'Finops - Payouts' and  subtype in ('Freelook Refund','Freelook Misselling Refund','Refund of premiums','NPS-Freelook Refund', \r\n"
						+ " 'Fraud Refund') and callsource not in ('Legal','SRU')");

		return false;
	}

//=============================================================================================================================
	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_freelook] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno] \r\n"
						+ " ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime]  \r\n"
						+ " ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime]  \r\n"
						+ " ,[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype]  \r\n"
						+ " ,[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus]  \r\n"
						+ " ,[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref]  \r\n"
						+ " ,[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity]  \r\n"
						+ " ,[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile] c  \r\n"
						+ " where owner = 'Finops - Payouts' and "
						+ " subtype in ('Freelook','Freelook Refund','Freelook Misselling Refund','Refund of premiums','NPS-Freelook Refund', 'Fraud Refund') \r\n"
						+ " and callsource not in ('Legal','SRU') and not exists (select 1 from [payout].[dbo].[tbl_freelook] s where s.callid=c.callid)");

		jdbctemplate.update("update tbl_freelook set upl_date='" + today + "' where upl_date is null");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_freelook] where prodcode like '%G%'");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_freelook] where LEN(policyno)  = 15 ");

		jdbctemplate.update(" WITH t AS (\r\n" + "    SELECT \r\n"
				+ "        ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,\r\n" + "        countif,\r\n"
				+ "        upl_Date  -- Assuming upl_Date is the column representing today's date\r\n"
				+ "    FROM [payout].[dbo].[tbl_freelook]\r\n"
				+ "    WHERE CONVERT(DATE, upl_Date) = CONVERT(DATE, GETDATE())  -- Filter for today's date\r\n"
				+ ") \r\n" + "UPDATE t \r\n" + "SET countif = CASE \r\n" + "                 WHEN seq = 1 THEN '1' \r\n"
				+ "                 WHEN seq = 2 THEN '2' \r\n" + "                 ELSE '3' \r\n"
				+ "             END;\r\n" + "");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_freelook] where countif!='1'");

		// jdbctemplate.update(" SELECT \r\n"
		// + "[callid], [recvddatedateformat], [calltype], [subtype], [callcategory],
		// [policyno], [owner], [callsource], [location1], [state], [calldesc],
		// [custid], [applicationno], [callstatus], [tatdate],
		// [expectedclosuredatetime],\r\n"
		// + "[todadate], [committat], [days], [ageing], [escage], [tatstatus],
		// [recvdby], [callsourceref], [prodcode], [nri], [recvdtime],\r\n"
		// + "[callalerts], [modeofdispatch], [expresspayout], [agentid], [advisorname],
		// [affinitynonaffinity], [upl_date], [upl_name],\r\n"
		// + "[customer fullname], [assign id], [assign name], [Mapp_Flag] \r\n"
		// + "FROM \r\n"
		// + "[payout].[dbo].[cncfile] c\r\n"
		// + "WHERE \r\n"
		// + "[owner] = 'Finops - Payouts' AND\r\n"
		// + "[subtype] in ('Freelook Refund','Freelook Misselling Refund','Refund of
		// premiums','NPS-Freelook Refund', 'Fraud Refund') \r\n"
		// + "AND NOT EXISTS (\r\n"
		// + "SELECT 1 \r\n"
		// + "FROM [payout].[dbo].[tbl_freelook] s \r\n"
		// + "WHERE s.[callid] = c.[callid]);");
		//

//		jdbctemplate.update("  update a set a.recvddatedateformat =b.recvddatedateformat, a.calltype=b.calltype, a.subtype=b.subtype, a.callcategory=b.callcategory,\r\n"
//		+ "a.callid = b.callid, a.policyno=b.policyno, a.owner=b.owner , a.callsource = b.callsource, a.location1=b.location1, a.state=b.state,\r\n"
//		+ "a.custid=b.custid, a.applicationno = b.applicationno , a.expectedclosuredatetime = b.expectedclosuredatetime,a.days=b.days,\r\n"
//		+ "a.ageing = b.ageing, a.escage = b.escage, a.tatstatus = b.tatstatus, a.recvdby = b.recvdby,\r\n"
//		+ "a.callsourceref=b.callsourceref, a.prodcode = b.prodcode, a.nri=b.nri, a.[customer fullname] = b.[customer fullname],\r\n"
//		+ "a.CollectionCheque_Type=b.CollectionCheque_Type, a.ContractPolicy_status = b.ContractPolicy_status,\r\n"
//		+ " a.SumAssured = b.SumAssured, a.holdReason = b.holdReason, a.ContractSuspence_amount = b.ContractSuspence_amount, a.StampDuty = b.StampDuty,\r\n"
//		+ " a.MEDICAL = b.MEDICAL, a.CollectionOrig_Amount=b.CollectionOrig_Amount, a.PRN_NUMBER = b.PRN_NUMBER, a.StatusDecision = b.StatusDecision ,\r\n"
//		+ " a.authDate = b.authDate, a.tot_Ele_DisbursalDate = b.tot_Ele_DisbursalDate , a.Current_Status = b.Current_Status , a.Remark = b.Remark ,\r\n"
//		+ " a.Assignement_date = b.Assignement_date,  a.holdcallid = b.holdcallid, a.holdowner = b.holdowner,\r\n"
//		+ " a.tot_Ele_DisbursalStatus = b.tot_Ele_DisbursalStatus, a.ChannelDescription = b.ChannelDescription \r\n"
//		+ " from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[tbl_freelook1] b \r\n"
//		+ " where a.callid!=b.callid ");
//

		jdbctemplate.update(
				"update a set a.Mapp_Flag='IBankCases',a.Remark = 'IBank Source Other Vendor' from  [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[IBankCNC] b where a.callid = b.Callid");

		jdbctemplate.update(
				"update tbl_freelook set Current_Status='Allocation Pending' , Mapp_Flag='Pending' where Mapp_Flag is null");

		jdbctemplate.update(
				"update a set a.applicationno=b.Application_Number,a.[customer fullname]=b.Third_party_name,a.Addrs01 = b.Addrs01 , a.Addrs02 = b.Addrs02,\r\n"
						+ "a.Addrs03=b.Addrs03, a.pincode = b.Pin_code, a.city = b.City_Name, a.state=b.State,a.receiptNumber = b.Recipt_number, a.pancard = b.Pancard,\r\n"
						+ "a.ckynumber=b.Ckycnumber,Mapp_Flag = 'TPP' , a.Current_Status = 'THIRD PARTY PAYMENT POOL'\r\n"
						+ "from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Third_Party_Payment_Data_freelook] b\r\n"
						+ "where a.policyno=b.Contract_number and a.Mapp_Flag!='IBankCases' and a.Remark != 'IBank Source Other Vendor'");

		jdbctemplate.update(
				"update a set a.callid=b.CallID,a.spaarc_Cust_Type=b.CustType,a.recvdtime=b.RecvdTime,a.spaarc_RecvdDate=b.RecvdDate,\r\n"
						+ " a.DateAssign=b.DateAssign,a.TimeAssign = b.TimeAssign, a.[assign name]=b.AssignedBy,a.callcategory=b.CallCategory,a.MasterCallType  \r\n"
						+ " =b.MasterCallType , a.calltype = b.CallType,a.subtype = b.SubType,a.owner = b.Owner , a.committat = b.CommitTAT,a.EscDate=b.EscDate,a.Tracker=b.Tracker,a.callsourceref = b.callsourceref ,a.state=b.State,a.ageing=b.AGING,  \r\n"
						+ " a.Ageing_HHMM = b.Aging_HHMM,a.HNI=b.HNI,a.prodcode=b.ProdCode,a.nri=b.NRI,a.applicationno=b.ApplicationNo , a.policyno=b.PolicyNo  \r\n"
						+ " from [payout].[dbo].[tbl_freelook] a, Spaarc_Assignment_Report_Daily_freelook b    \r\n"
						+ " where a.policyno=b.PolicyNo and a.Mapp_Flag = 'TPP' and a.Current_Status = 'THIRD PARTY PAYMENT POOL'");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], a.[CordysStatus]=b.[STATUS]  \r\n"
						+ " , a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], a.[SPAARCSTATUS]=b.[SPAARC_STATUS],  \r\n"
						+ " a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE],  \r\n"
						+ " a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], a.[PayoutType]=b.[PAYOUT_TYPE],  \r\n"
						+ " a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID], a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE],   \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO],  \r\n"
						+ " a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO], a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],  \r\n"
						+ " a.[STAMP_DUTY]=b.[STAMP_DUTY],a.Mapp_Flag='CordysY' from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Cordys_Case_Status_Report_freelook] b\r\n"
						+ " where a.policyno=b.CONTRACT_NO  and Mapp_Flag!= 'IBankCases'");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID],a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ " a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO] ,a.Mapp_Flag = 'Cordys_PRN_Y'\r\n"
						+ " from [payout].[dbo].[tbl_freelook]  a,[payout].[dbo].[Cordys_Case_Status_Report_PRN_freelook] b\r\n"
						+ " where a.callid=b.CALL_ID and Mapp_Flag != 'IBankCases'");

		jdbctemplate.update(
				"update a set a.holdcallid=b.[call id],a.holdsubtype=b.subtype,a.holdowner=b.ownership,a.holdReason=b.source,a.holdflag='Y' from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[holdfile] b where a.policyno=b.[contract no] and a.Mapp_Flag !='IBankCases' ");

//		jdbctemplate.update(
//				"update a  set a.holdcallid=null , a.holdsubtype=null, a.holdowner= null, a.holdReason =null,  a.holdflag= null, Current_Status='Hold Released', Remark='Hold Released' \r\n"
//						+ "from [payout].[dbo].[tbl_freelook]  a , [payout].[dbo].[holdfile] b where a.policyno != b.[contract no] and holdReason is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Policy on Hold' , Current_Status='Policy on Hold' where holdReason is not null");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Waiting For 1rs Output', Mapp_Flag='RE1 PENDING', Remark='Waiting For 1rs Output' where  (BANK_ACCOUNT_NO is not null and BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO !='0') and (SPAARCREMARKS is null or SPAARCREMARKS ='') and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook]  set Mapp_Flag='DataEntryY', Current_Status='DATA ENTRY POOL' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY' and PAYOUTAMOUNT is not null");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus like '%Failed%' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus = 'CLIENT MANDATE CREATION DONE' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone' where CordysStatus like '%DONE%' and Mapp_Flag!='IBankCases'");

		/*
		 * jdbctemplate.update(
		 * "update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[payout contract level BO]  b where a.policyno=b.contractno"
		 * );
		 */

		jdbctemplate.update(
				" update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename,a.clientID=b.clientnumber,a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer fullname]=b.custfullname,a.ContractDate_of_death=b.dateofdeath from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[payout contract level BO]  b where a.policyno=b.contractno");

		jdbctemplate.update(
				"update  a set a.SumAssured=b.TotalSumInsured from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Sum_Assured_freelook] b where a.policyno=b.ContractNumber and a.Mapp_Flag !='IBankCases'");

		// jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set
		// Current_Status='PAYMENT PROCESS DONE', Mapp_Flag='PaymentDone',Remark=''
		// where Mapp_Flag!='IBankCases' and CordysStatus like '%Done%' and (PRN_NUMBER
		// is not null or PRN_NUMBER !='')");
		//
		// jdbctemplate.update(" update [payout].[dbo].[tbl_freelook] set
		// Current_Status='PAYMENT Creation WIP', Mapp_Flag='PaymentPending' where
		// Mapp_Flag!='IBankCases' and CordysStatus like '%FAILED%' and Remark !='IBank
		// Source Other Vendor'");
		//
		// jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set
		// Current_Status='PAYMENT Creation WIP', Mapp_Flag='PaymentPending' where
		// Mapp_Flag!='IBankCases' and CordysStatus like '%Case on Hold, Cannot generate
		// PRN%'");

		jdbctemplate.update(
				"update tbl_freelook set Mapp_Flag='DataEntryY' , Current_Status='DATA ENTRY POOL' where Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ "  and CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2') and (PRN_NUMBER is null or PRN_NUMBER ='')");

		jdbctemplate.update("update [payout].[dbo].[tbl_freelook]\r\n"
				+ " set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone' \r\n"
				+ " where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus like '%Done%' \r\n"
				+ " and (PRN_NUMBER is not null or PRN_NUMBER !='') and Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update [payout].[dbo].[tbl_freelook]\r\n"
				+ " set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' \r\n"
				+ " where  CordysStatus like '%FAILED%' and Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update [payout].[dbo].[tbl_freelook]\r\n"
				+ " set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' \r\n"
				+ " where CordysStatus ='Case on Hold, Cannot generate PRN' and Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update [payout].[dbo].[tbl_freelook]\r\n"
				+ " set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' \r\n"
				+ " where CordysStatus ='CLIENT MANDATE CREATION DONE' and Mapp_Flag !='IBankCases'");

		// jdbctemplate.update(
		// " update [payout].[dbo].[tbl_freelook]\r\n"
		// + " set Current_Status='Allocation pending', Mapp_Flag='Pending' \r\n"
		// + " where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO
		// MANAGER') and Mapp_Flag !='IBankCases'\r\n"
		// + "");
		//
		jdbctemplate.update("update [payout].[dbo].[tbl_freelook] \r\n"
				+ "set Mapp_Flag='RE1_PENDING', Current_Status='RE1_PENDING' ,\r\n" + "OneRupeeFlag='Y'\r\n"
				+ "where PRN_NUMBER = '' and BANK_ACCOUNT_NO is not null or BANK_ACCOUNT_NO != ''  and PRN_NUMBER = ''  and   \r\n"
				+ "Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update  [payout].[dbo].[tbl_freelook] \r\n"
				+ "set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL'  \r\n"
				+ "where Mapp_Flag != 'IBankCases' and SPAARCREMARKS != '' AND PRN_NUMBER = ''");

		jdbctemplate.update(
				"update a set a.tot_Ele_DisbursalDate=b.DisbursalDate, a.authDate=b.AuthDate, a.PaymentReason=b.PaymentReason,a.StatusDecision=b.StatusDecision\r\n"
						+ "from tbl_freelook a, tbl_TotElectronic b \r\n"
						+ "where a.PRN_NUMBER=b.PRN and a.Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update a set a.Mapp_Flag = 'CallClosed',a.Current_Status = 'CallClosed' \r\n"
				+ " from tbl_freelook a, tbl_TotElectronic b  \r\n"
				+ " where a.PRN_NUMBER = b.PRN and b.Remarks not in ('PRN REVERSED') and Mapp_Flag !='IBankCases'");

		jdbctemplate.update("update a set a.Mapp_Flag = 'ReversalY',a.Current_Status = 'REVERSAL REPROCESS POOL' "
				+ "from tbl_freelook a, tbl_TotElectronic b  "
				+ "where a.PRN_NUMBER = b.PRN and b.Remarks in ('PRN REVERSED') and Mapp_Flag !='IBankCases'");

		// jdbctemplate.update(
		// "update a set a.policyno=b.contractno,a.[assign id]=b.assigneeid,a.[assign
		// name]=b.assigneename,a.contractClient_Number=b.clientnumber, \r\n"
		// + "
		// a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer
		// fullname]=b.custfullname, \r\n"
		// + "
		// a.ContractCust_indicator=b.custindicator,a.ContractDate_of_death=b.dateofdeath,a.prodcode=b.ProductCode,
		// \r\n"
		// + " a.ContractStat_Code=b.StatCod,a.Mapp_Flag='DataEntryY' ,
		// a.Current_Status='DATA ENTRY POOL' from [payout].[dbo].[tbl_freelook] a,
		// [payout contract level BO] b \r\n"
		// + " where a.policyno = b.contractno and b.policystatus in ('FL','CF') and
		// Mapp_Flag !='IBankCases'");

		jdbctemplate.update(
				"update a set a.policyno=b.contractno,a.[assign id]=b.assigneeid,a.[assign name]=b.assigneename,a.contractClient_Number=b.clientnumber, \r\n"
						+ " a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer fullname]=b.custfullname, \r\n"
						+ " a.ContractCust_indicator=b.custindicator,a.ContractDate_of_death=b.dateofdeath,a.prodcode=b.ProductCode, \r\n"
						+ " a.ContractStat_Code=b.StatCod,a.Mapp_Flag='DiscrepancyY' , a.Current_Status='DISCREPANCY POOL' from  [payout].[dbo].[tbl_freelook] a,  [payout contract level BO] b  \r\n"
						+ " where a.policyno = b.contractno and b.policystatus not in ('FL','CF') and Mapp_Flag !='IBankCases'");

		jdbctemplate.update(
				"update tbl_freelook set Discrepancy_Remark = 'Policy cancellation not done', Current_Status='DISCREPANCY POOL',Mapp_Flag='DiscrepancyY'  where ContractPolicy_status not in ('CF','FL') and  Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update tbl_freelook set Discrepancy_Remark = 'Policy cancellation not done', Current_Status='DISCREPANCY POOL',Mapp_Flag='DiscrepancyY'  where ContractPolicy_status not in ('CF','FL') and  Mapp_Flag!='IBankCases'");

		// ============================== NEW CHANGES ADDED ON 07-05-2024
		// ==============================

		jdbctemplate.update(
				"update tbl_freelook set  Discrepancy_Remark = 'Policy cancellation not done', Current_Status='DISCREPANCY POOL',Mapp_Flag='DiscrepancyY'  where subtype = 'Refund of premiums' and Mapp_Flag!='IBankCases'");

		// ==================================================== CHANGES end
		// 07-05-2024=======================================
		jdbctemplate.update(
				"update tbl_freelook set Mapp_Flag='DataEntryY',Current_Status='DATA ENTRY POOL' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = '' or BANK_ACCOUNT_NO='0' ) and (ContractSuspence_amount != '0' or ContractSuspence_amount = '' and ContractSuspence_amount is null) and  Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
						+ " , a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
						+ " a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, \r\n"
						+ " a.Mapp_Flag='Web-Eft' from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].Payout_Collection_Prompt_freelook b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date > FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and a.Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
						+ ", a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
						+ "a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, \r\n"
						+ "a.Remark='Receipt Date <150 days' from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].Payout_Collection_Prompt_freelook b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date < FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and a.Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_freelook] set Remark='PAYMENT PROCESS DONE' , Mapp_Flag='Payment_Y' where BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO is not null  \r\n"
						+ " and IFSC_CODE not in ('') and PAY_TYPE not in ('') and PAYOUTAMOUNT not in ('')  and PRN_NUMBER  \r\n"
						+ "  not in ('')   and SumAssured not in ('') and STAMP_DUTY not in ('') and MEDICAL not in ('')  and CordysStatus like '%DONE%' and Mapp_Flag !='IBankCases'");

		// jdbctemplate.update("update a set
		// a.[callid]=b.CallID,a.spaarc_Cust_Type=b.CustType,
		// a.spaarc_RecvdDate=b.RecvdDate, a.recvdtime=b.RecvdTime,
		// a.DateAssign=b.DateAssign \r\n"
		// + " , a.TimeAssign=b.TimeAssign, a.[assign name]=b.AssignedBy,
		// a.callcategory=b.CallCategory, a.MasterCallType=b.MasterCallType, \r\n"
		// + " a.calltype=b.CallType, a.subtype=b.SubType, a.owner=b.Owner,
		// a.committat=b.CommitTAT, a.EscDate=b.EscDate, \r\n"
		// + " a.Tracker=b.Tracker, a.callsourceref=b.CallSourceRef, a.State=b.State,
		// \r\n"
		// + " a.Ageing_HHMM=b.Aging_HHMM, a.HNI=b.HNI, a.prodcode=b.ProdCode,
		// a.nri=b.NRI, a.applicationno=b.ApplicationNo, \r\n"
		// + " a.ChannelDescription=b.ChannelDescription9,a.[upl_date]=b.[upl_date],
		// a.[upl_name]=b.[upl_name],a.Mapp_Flag='Assignment_Resolve'from
		// [payout].[dbo].[tbl_freelook]
		// a,[payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b where
		// a.callid=b.CallID");
		//
		jdbctemplate.update(
				" update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], a.[CordysStatus]=b.[STATUS]   \r\n"
						+ "  , a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], a.[SPAARCSTATUS]=b.[SPAARC_STATUS],   \r\n"
						+ "  a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE],\r\n"
						+ "  a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], a.[PayoutType]=b.[PAYOUT_TYPE],\r\n"
						+ "  a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID], a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], \r\n"
						+ "  a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO],\r\n"
						+ "  a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO], a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL], \r\n"
						+ "  a.[STAMP_DUTY]=b.[STAMP_DUTY],a.Mapp_Flag='RE1_PENDING', a.Current_Status='RE1_PENDING'\r\n"
						+ "  from [payout].[dbo].[tbl_freelook] a,\r\n"
						+ "  [payout].[dbo].[Cordys_Case_Status_Report_freelook] b \r\n"
						+ " where a.callid=b.CALL_ID  and a.Mapp_Flag='Assignment_Resolve' and  Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				" update tbl_freelook set Mapp_Flag='DiscrepancyY', Remark = 'Policy Not Cancelled' , Current_Status='DISCREPANCY POOL' where ContractPolicy_status in ('FC','LA','IF','PD','PU') and  Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update tbl_freelook set Remark = 'WIP' , Mapp_Flag='DataEntryY',Current_Status='DATA ENTRY POOL' where ContractPolicy_status in ('CF','FL') and holdflag is null and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update tbl_freelook set Remark = 'Policy on Hold' where ContractPolicy_status in ('CF','FL') and holdflag = 'Y' and Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				" update a set a.location1=b.[LOCATION],a.Groupname=b.Groupname,a.Subgroup=b.Subgroup,a.ASSIGNEE_NAME=b.Assignee \r\n"
						+ "  from [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[Assignment_Master_File_freelook] b  \r\n"
						+ " where a.location1=b.[LOCATION] and  a.Mapp_Flag!='IBankCases'");

//		jdbctemplate.update("update [payout].[dbo].[tbl_freelook]\r\n"
//				+ "  set CollectionReceipt_Date = CONCAT(FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'dd'),\r\n"
//				+ "  UPPER(FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'MMM')), \r\n"
//				+ "  FORMAT(CONVERT(DATE, CollectionReceipt_Date, 23), 'yyyy'))");
		
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_freelook] " +
				"SET CollectionReceipt_Date = CONCAT(" +
				"FORMAT(DATEADD(DAY, CAST(CollectionReceipt_Date AS INT) - 2, '1900-01-01'), 'dd'), " +
				"UPPER(FORMAT(DATEADD(DAY, CAST(CollectionReceipt_Date AS INT) - 2, '1900-01-01'), 'MMM')), " +
				"FORMAT(DATEADD(DAY, CAST(CollectionReceipt_Date AS INT) - 2, '1900-01-01'), 'yyyy')" +
				") " +
				"WHERE ISNUMERIC(CollectionReceipt_Date) = 1"
				);

		jdbctemplate.update(
				" update a set a.[callid]=b.CallID,a.spaarc_Cust_Type=b.CustType, a.spaarc_RecvdDate=b.RecvdDate, a.recvdtime=b.RecvdTime, a.DateAssign=b.DateAssign  \r\n"
						+ " , a.TimeAssign=b.TimeAssign, a.[assign name]=b.AssignedBy, a.callcategory=b.CallCategory, a.MasterCallType=b.MasterCallType,  \r\n"
						+ " a.calltype=b.CallType, a.subtype=b.SubType, a.owner=b.Owner, a.committat=b.CommitTAT, a.EscDate=b.EscDate,   \r\n"
						+ " a.Tracker=b.Tracker, a.callsourceref=b.CallSourceRef, a.State=b.State, \r\n"
						+ " a.Ageing_HHMM=b.Aging_HHMM, a.HNI=b.HNI, a.prodcode=b.ProdCode, a.nri=b.NRI, a.applicationno=b.ApplicationNo,  \r\n"
						+ " a.ChannelDescription=b.ChannelDescription9,a.Mapp_Flag='Assignment_Resolve' , a.Current_Status='ASSIGNMENT RESOLVE POOL'\r\n"
						+ " from [payout].[dbo].[tbl_freelook] a , [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b where a.callid=b.CallID and  a.Mapp_Flag!='IBankCases'");

		jdbctemplate.update(
				"update tbl_freelook set Mapp_Flag='DiscrepancyY', Remark = 'Policy Not Cancelled' , Current_Status='DISCREPANCY POOL' where ContractPolicy_status not in ('CF','FL') and Mapp_Flag = 'Assignment_Resolve'");

		// jdbctemplate.update("update a set a.Mapp_Flag='IBankCases',a.Remark = 'IBank
		// Source Other Vendor' from [payout].[dbo].[tbl_freelook] a,
		// [payout].[dbo].[IBankCNC] b where a.callid = b.Callid");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='IBankCases',a.Remark = 'IBank Source Other Vendor' from  [payout].[dbo].[tbl_freelook] a, [payout].[dbo].[IBankCNC] b where a.callid = b.Callid");

		jdbctemplate.update(
				" UPDATE [payout].[dbo].[tbl_freelook] SET callLogDate = CONVERT(VARCHAR(11), recvddatedateformat, 105) where callLogDate is null");
		jdbctemplate.update(
			    " UPDATE a SET a.ChannelDescription = ISNULL(b.[Channel description_9],'') " +
			    " FROM [payout].[dbo].[tbl_freelook] a " +
			    " LEFT JOIN [payout].[dbo].[IBankCNC] b " +
			    " ON a.callid = b.callid " +
			    " WHERE a.ChannelDescription IS NULL"
			);
			
//		jdbctemplate.update(
//				" UPDATE a SET a.PRN_Cre_Date = b.PROCESSED_DATE " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[Cordys_Case_Status_Report_freelook] b " +
//				" ON a.policyno = b.CONTRACT_NO " +
//				" WHERE a.PRN_Cre_Date IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE a SET a.Hold_Release_Date = b.[release date] " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[holdfile] b " +
//				" ON a.policyno = b.[contract no] " +
//				" WHERE a.Hold_Release_Date IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE a SET a.Hold_Date = b.[hold date] " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[holdfile] b " +
//				" ON a.policyno = b.[contract no] " +
//				" WHERE a.Hold_Date IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE a SET a.Assignment_Remarks = b.Remarks " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b " +
//				" ON a.callid = b.CallID " +
//				" WHERE a.Assignment_Remarks IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE [payout].[dbo].[tbl_freelook] " +
//				" SET Final_Remarks = Remark " +
//				" WHERE Final_Remarks IS NULL AND Remark IS NOT NULL");
//		
//		jdbctemplate.update(
//				" UPDATE [payout].[dbo].[tbl_freelook] " +
//				" SET Delay_Reason = CASE " +
//				" WHEN Mapp_Flag = 'DiscrepancyY' THEN 'Discrepancy' " +
//				" WHEN Mapp_Flag = 'RE1_PENDING' THEN '1rs Pending' " +
//				" WHEN Mapp_Flag = 'DataEntryY' THEN 'Data Entry Pending' " +
//				" WHEN Mapp_Flag = 'Payment_Y' THEN 'Payment Pending' " +
//				" ELSE Delay_Reason END " +
//				" WHERE Delay_Reason IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE [payout].[dbo].[tbl_freelook] " +
//				" SET Ownership = CASE " +
//				" WHEN Mapp_Flag = 'IBankCases' THEN 'I Bank' " +
//				" WHEN Mapp_Flag = 'TPP' THEN 'TPP' " +
//				" ELSE 'Operations' END " +
//				" WHERE Ownership IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE [payout].[dbo].[tbl_freelook] " +
//				" SET EFT_NonEFT = CASE " +
//				" WHEN PAY_TYPE IN ('3','7','6','B','C') THEN 'EFT' " +
//				" ELSE 'Non-EFT' END " +
//				" WHERE EFT_NonEFT IS NULL");
//		
//		jdbctemplate.update(
//				" UPDATE a SET a.Assignment_Date = b.DateAssign " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b " +
//				" ON a.callid = b.CallID " +
//				" WHERE a.Assignment_Date IS NULL");

		
		jdbctemplate.update(
				" UPDATE a SET a.PROCESSEDDATE = b.PROCESSED_DATE " +
				" FROM [payout].[dbo].[tbl_freelook] a " +
				" JOIN [payout].[dbo].[Cordys_Case_Status_Report_freelook] b " +
				" ON a.policyno = b.CONTRACT_NO " +
				" WHERE a.PROCESSEDDATE IS NULL");

				jdbctemplate.update(
				" UPDATE a SET a.holdDate = b.[hold date] " +
				" FROM [payout].[dbo].[tbl_freelook] a " +
				" JOIN [payout].[dbo].[holdfile] b " +
				" ON a.policyno = b.[contract no] " +
				" WHERE a.holdDate IS NULL");

				jdbctemplate.update(
					    " UPDATE a SET a.holdReason = b.source " +
					    " FROM [payout].[dbo].[tbl_freelook] a " +
					    " JOIN [payout].[dbo].[holdfile] b " +
					    " ON a.policyno = b.[contract no] " +
					    " WHERE a.holdReason IS NULL");

//				jdbctemplate.update(
//				" UPDATE a SET a.Remark = b.Remarks " +
//				" FROM [payout].[dbo].[tbl_freelook] a " +
//				" JOIN [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b " +
//				" ON a.callid = b.CallID " +
//				" WHERE a.Remark IS NULL");

				jdbctemplate.update(
				" UPDATE [payout].[dbo].[tbl_freelook] " +
				" SET Delay_Reason = CASE " +
				" WHEN Mapp_Flag = 'DiscrepancyY' THEN 'Discrepancy' " +
				" WHEN Mapp_Flag = 'RE1_PENDING' THEN '1rs Pending' " +
				" WHEN Mapp_Flag = 'DataEntryY' THEN 'Data Entry Pending' " +
				" WHEN Mapp_Flag = 'Payment_Y' THEN 'Payment Pending' " +
				" ELSE Delay_Reason END " +
				" WHERE Delay_Reason IS NULL");

				jdbctemplate.update(
				" UPDATE a SET a.Assignement_date = b.DateAssign " +
				" FROM [payout].[dbo].[tbl_freelook] a " +
				" JOIN [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] b " +
				" ON a.callid = b.CallID " +
				" WHERE a.Assignement_date IS NULL");
		
		
		return false;
	}

	/*
	 * @Override public boolean upldholdfile(String string) { try {
	 * //System.out.println("in sP"); Connection con = dataSource.getConnection();
	 * CallableStatement cs = con.prepareCall("{ call [uplHoldFile](?) }");
	 * cs.setString(1, string); // cs.setString(2, userName); cs.execute();
	 * cs.close(); con.close(); } catch (Exception e) {
	 * 
	 * e.printStackTrace(); return false;
	 * 
	 * } return true; }
	 */

	@Override
	public boolean upldholdfile(String file) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(datasource);
		try {
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplHoldFile](?) }");

//			CallableStatement cs = jdbcTemplate.getDataSource().getConnection().prepareCall("{ call [dbo].[uplHoldFile](?) }");
			// //System.out.println("new file name: "+file.getOriginalFilename());
			cs.setString(1, file);
			cs.execute();
			cs.close();
			// cs.close();
			con.close();

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean uplcncfile(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplCNCFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	@Override
	public boolean uplIBankcncfile(String string) {

		try {
			// System.out.println(string + "input of sp");
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplIBankCNCFile](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;

	}

	@Override
	public List<FreelookModel> TppCaseClosureExport(String startdate, String enddate) {
		final String query = "SELECT callid, CASE WHEN \r\n"
				+ "callsource = 'SPC' THEN 'CustomerService' WHEN callsource IN ('CSU-Corres', 'IT') \r\n"
				+ "THEN 'CustomerService' WHEN callsource = 'SRU' THEN 'CustomerService' \r\n"
				+ "WHEN callsource = 'CLAIMS' THEN  'Claims'\r\n"
				+ "WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup,  CASE \r\n"
				+ "WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'SPC' END AS SubGroup, CASE \r\n"
				+ "WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'SPC' ELSE callsource END AS Assignee,\r\n"
				+ "CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling')\r\n"
				+ "THEN 'This Third Party Case Please Create Third Party Client Id' END AS Remark, CASE \r\n"
				+ "WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision, \r\n"
				+ "policyno\r\n" + "FROM tbl_freelook \r\n" + "WHERE Mapp_Flag = 'TPP'";
		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> ExportList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					ExportList.add(student);
				}
				return ExportList;
			}
		});
	}

	@Override
	public FreelookModel getChequeType(String chequetype) {
		FreelookModel i = jdbctemplate.queryForObject(
				"select NMCode,Gateway from [payout].[dbo].[tbl_EftNmCode] where ChequeType = ?", new chequetype(),
				chequetype);
		return i;
	}

	private static class chequetype implements RowMapper<FreelookModel> {

		@Override
		public FreelookModel mapRow(ResultSet rs, int rowNum) throws SQLException {

			FreelookModel cnc = new FreelookModel();
			cnc.setNmcode(rs.getString("NMCode"));
			cnc.setGateway(rs.getString("Gateway"));
			return cnc;

		}

	}

	@Override
	public List<FreelookModel> ReOneFile(String startdate, String enddate) {
		final String query = "select policyno, [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, custid, paymentMode, paymentMode,callid from [payout].[dbo].[tbl_freelook] where OneRupeeFlag='Y'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<FreelookModel> FC24FLExport(String startdate, String enddate) {
		final String query = "select policyno, paymentMode, CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN '01' END AS FactoryHouse, \r\n"
				+ "nmcode,IFSC_CODE, BANK_ACCOUNT_NO,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'S' END AS AccountType, \r\n"
				+ "[customer fullname],StampDuty,MEDICAL,ContractSuspence_amount,\r\n"
				+ "    CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN \r\n"
				+ "    CONVERT(decimal, StampDuty) - CONVERT(decimal, MEDICAL) - CONVERT(decimal, ContractSuspence_amount) \r\n"
				+ "    END AS Refund,\r\n" + "ContractPolicy_status, \r\n"
				+ "CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'COURIER' END AS DispatchBy, \r\n"
				+ "CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN '' END AS Branch, INSTRUCTIONS = 'Call Id -'+ callid,\r\n"
				+ "callid,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'LP' END AS SASCODE, CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'S' \r\n"
				+ "END AS SASTYPE,\r\n" + "clientID \r\n" + "from [payout].[dbo].[tbl_freelook] \r\n"
				+ "where Mapp_Flag in ('PaymentPending','EFT_RESOLVE') \r\n" + "and ContractPolicy_status = 'FL'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<FreelookModel> FC24Export(String startdate, String enddate) {
		final String query = "select policyno, paymentMode, CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN '01' END AS FactoryHouse,nmcode,IFSC_CODE, BANK_ACCOUNT_NO,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'S' END AS AccountType,[customer fullname],ContractSuspence_amount,ContractPolicy_status,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'COURIER' END AS DispatchBy,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN '' END AS Branch,INSTRUCTIONS = 'Call Id -'+ callid,callid,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'LP' END AS SASCODE,CASE WHEN Mapp_Flag = 'EFT_RESOLVE' THEN 'S' END AS SASTYPE,clientID from [payout].[dbo].[tbl_freelook] where Mapp_Flag in ('PaymentPending','EFT_RESOLVE')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<FreelookModel> DiscrepancyExport(String startdate, String enddate) {
		final String query = "select callid,policyno,[customer fullname],callsource,Remark from tbl_freelook where Mapp_Flag='DiscrepancyY'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<FreelookModel> OtherVendorExport(String startdate, String enddate) {
		final String query = " select recvddatedateformat,CONVERT(varchar, GETDATE(),23) as calllogdate,calltype,subtype,callcategory,callid,policyno,owner,callsource,location1,state,custid,applicationno,expectedclosuredatetime,days,'>15 Days',ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,[customer fullname],CollectionCheque_Type,ContractPolicy_status,SumAssured,holdReason,holdDate,ContractSuspence_amount,StampDuty,MEDICAL,PAYOUTAMOUNT,PRN_NUMBER,tot_Ele_PayDate,authDate,tot_Ele_DisbursalDate,'reprocessPRN','reprocess creation date',authDate,tot_Ele_DisbursalDate,'AssignmentRemark',Remark,'Call close date','Cordys Hold case','Assignment date',holdcallid,holdowner,tot_Ele_DisbursalStatus,'Channel','' from tbl_freelook where Mapp_Flag = 'IBankCases'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
			@Override
			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
				while (rs.next()) {
					FreelookModel student = new FreelookModel(
							rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
							rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15),
							rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
							rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25),
							rs.getString(26), rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30),
							rs.getString(31), rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35),
							rs.getString(36), rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40),
							rs.getString(41), rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45),
							rs.getString(46), rs.getString(47), rs.getString(48), rs.getString(49), rs.getString(50),
							rs.getString(51), rs.getString(52), rs.getString(53), rs.getString(54),
							rs.getString(55), rs.getString(56), rs.getString(57)
							);

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<FreelookModel> MISExport(String startdate, String enddate) {

//	    final String query = "SELECT upl_date as recvddatedateformat, callLogDate, calltype, subtype, callcategory, callid, policyno, owner, callsource, "
//	            + "location1, state, custid, applicationno, expectedclosuredatetime, days, ageing, recvdby, callsourceref, prodcode, nri, "
//	            + "[customer fullname], CollectionCheque_Type, ContractPolicy_status, SumAssured, holdReason, holdDate, ContractSuspence_amount, "
//	            + "StampDuty, MEDICAL, PAYOUTAMOUNT, PRN_NUMBER, tot_Ele_PayDate, authDate, Remark, Current_Status, tot_Ele_DisbursalDate, "
//	            + "Assignement_date, holdcallid, holdowner, tot_Ele_DisbursalStatus, ChannelDescription "
//	            + "FROM tbl_freelook "
//	            + "WHERE Mapp_Flag NOT IN ('IBankCases') "
//	            + "AND upl_date BETWEEN ? AND ?";

		String query =
			    "SELECT " +
			    "upl_date AS [Received date], " +
			    "callLogDate AS [Call log date], " +
			    "calltype AS [Call type], " +
			    "subtype AS [Sub type], " +
			    "callcategory AS [Call category], " +
			    "callid AS [Call ID], " +
			    "policyno AS [Policy no], " +
			    "owner AS [Owner], " +
			    "callsource AS [Call source], " +
			    "location1 AS [Location1], " +
			    "state AS [State], " +
			    "custid AS [Cust id], " +
			    "applicationno AS [Application no], " +
			    "expectedclosuredatetime AS [Expected Closer Date], " +
			    "days AS [Day], " +
			    "ageing AS [Day Ageing], " +
			    "recvdby AS [Recvdby], " +
			    "callsourceref AS [Callsourceref], " +
			    "prodcode AS [Prodcode], " +
			    "nri AS [Nri], " +
			    "[customer fullname] AS [Owner Name], " +
			    "CollectionCheque_Type AS [Cheque Type], " +
			    "ContractPolicy_status AS [Policy Status], " +
			    "SumAssured AS [sum assured], " +
			    "holdReason AS [Hold Reason], " +
			    "holdDate AS [Hold Date], " +
			    "ContractSuspence_amount AS [LPS], " +
			    "StampDuty AS [Stamp duty], " +
			    "MEDICAL AS [Medical], " +
			    "PAYOUTAMOUNT AS [Final Amount], " +
			    "PRN_NUMBER AS [PRN], " +
			    "tot_Ele_PayDate AS [PRN cre.date], " +
			    "Remark AS [Assignment Remarks], " +
			    "Current_Status AS [Final Remarks], " +
			    "totRemark AS [Remark], " +
			    "authDate AS [Call closed date], " +
			    "tot_Ele_DisbursalStatus AS [EFT/Non EFT], " +
			    "Assignement_date AS [Assignment date], " +
			    "holdcallid AS [Hold Call id 1], " +
			    "holdowner AS [Hold Department], " +
			    "recvdby AS [Call Received by], " +
			    "PB_Cases AS [PB cases], " +
			    "collection_Reverse_Rept AS [Reversal Reason], " +
			    "ChannelDescription AS [Channel], " +
			    "Delay_Reason AS [Delay Reason], " +
			    "Ownership AS [Ownership] " +
			    "FROM [payout].[dbo].[tbl_freelook] " +
			    "WHERE upl_date BETWEEN ? AND ?";  // ✅ FIXED
			return jdbctemplate.query(
			    query,
			    new Object[]{startdate, enddate},
			    new ResultSetExtractor<List<FreelookModel>>() {

			    	@Override
			    	public List<FreelookModel> extractData(ResultSet rs) throws SQLException {

			    	    List<FreelookModel> list = new ArrayList<>();

			    	    while (rs.next()) {

			    	        FreelookModel student = new FreelookModel();

			    	        // ✅ Basic कॉलम
			    	        student.setRecvddatedateformat(rs.getString("Received date"));
			    	        student.setCallLogDate(rs.getString("Call log date"));
			    	        student.setCalltype(rs.getString("Call type"));
			    	        student.setSubtype(rs.getString("Sub type"));
			    	        student.setCallcategory(rs.getString("Call category"));
			    	        student.setCallid(rs.getString("Call ID"));
			    	        student.setPolicyno(rs.getString("Policy no"));
			    	        student.setOwner(rs.getString("Owner"));
			    	        student.setCallsource(rs.getString("Call source"));
			    	        student.setLocation1(rs.getString("Location1"));
			    	        student.setState(rs.getString("State"));
			    	        student.setCustid(rs.getString("Cust id"));
			    	        student.setApplicationno(rs.getString("Application no"));

			    	        // ✅ Dates & ageing
			    	        student.setExpectedclosuredatetime(rs.getString("Expected Closer Date"));
			    	        student.setDays(rs.getString("Day"));
			    	        student.setDayAgeing(rs.getString("Day Ageing"));   // 🔥 correct field
			    	        student.setAgeing(rs.getString("Day Ageing"));      // अगर दोनों चाहिए

			    	        // ✅ Call info
			    	        student.setRecvdby(rs.getString("Recvdby"));
			    	        student.setCallsourceref(rs.getString("Callsourceref"));
			    	        student.setProdcode(rs.getString("Prodcode"));
			    	        student.setNri(rs.getString("Nri"));

			    	        // ✅ Customer & policy
			    	        student.setCustomerFullName(rs.getString("Owner Name"));
			    	        student.setCollectionCheque_Type(rs.getString("Cheque Type"));
			    	        student.setContractPolicy_status(rs.getString("Policy Status"));
			    	        student.setSumAssured(rs.getString("sum assured"));

			    	        // ✅ Hold details
			    	        student.setHoldReason(rs.getString("Hold Reason"));
			    	        student.setHoldDate(rs.getString("Hold Date"));
			    	        student.setContractSuspence_amount(rs.getString("LPS"));

			    	        // ✅ Charges
			    	        student.setStampDuty(rs.getString("Stamp duty"));
			    	        student.setMedicalCharges(rs.getString("Medical"));
			    	        student.setCollectionOrig_Amount(rs.getString("Final Amount"));

			    	        // ✅ PRN
			    	        student.setPrn(rs.getString("PRN"));
			    	        student.setPrnCreatedDate(rs.getString("PRN cre.date"));

			    	        // ✅ Remarks
			    	        student.setAssignmentRemark(rs.getString("Assignment Remarks"));
			    	        student.setCurrent_Status(rs.getString("Final Remarks"));
			    	        student.setRemark(rs.getString("Remark"));

			    	        // ✅ Closure
			    	        student.setAuthDate(rs.getString("Call closed date"));
			    	        student.setDisbursalStatus(rs.getString("EFT/Non EFT"));

			    	        // ✅ Assignment
			    	        student.setAssignmentDate(rs.getString("Assignment date"));
			    	        student.setHoldcallid(rs.getString("Hold Call id 1"));
			    	        student.setHoldowner(rs.getString("Hold Department"));

			    	        // ✅ Extra fields (private वाले)
			    	        student.setPbCases(rs.getString("PB cases"));
			    	        student.setReversalReason(rs.getString("Reversal Reason"));
			    	        student.setEftNonEft(rs.getString("EFT/Non EFT"));
			    	        student.setHoldDepartment(rs.getString("Hold Department"));
			    	        student.setDelayReason(rs.getString("Delay Reason"));
			    	        student.setOwnership(rs.getString("Ownership"));

			    	        // ✅ Channel
			    	        student.setChannel(rs.getString("Channel"));

			    	        list.add(student);
			    	    }
			    	    return list;
			    	}

			            
			    }
			);
	}
//		final String query = "select * from tbl_freelook where Mapp_Flag is not null and Mapp_Flag not in ('CordysY','Cordys_PRN_Y')";
//
//		//System.out.println(" " + query);
//		return jdbctemplate.query(query, new ResultSetExtractor<List<FreelookModel>>() {
//			@Override
//			public List<FreelookModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<FreelookModel> studentList = new ArrayList<FreelookModel>();
//				while (rs.next()) {
//					FreelookModel student = new FreelookModel(  rs.getString(1), rs.getString(2), rs.getString(3),
//						    rs.getString(4), rs.getString(5), rs.getString(6),
//						    rs.getString(7), rs.getString(8), rs.getString(9),
//						    rs.getString(10), rs.getString(11), rs.getString(12),
//						    rs.getString(13), rs.getString(14), rs.getString(15),
//						    rs.getString(16), rs.getString(17), rs.getString(18),
//						    rs.getString(19), rs.getString(20), rs.getString(21),
//						    rs.getString(22), rs.getString(23), rs.getString(24),
//						    rs.getString(25), rs.getString(26), rs.getString(27),
//						    rs.getString(28), rs.getString(29), rs.getString(30),
//						    rs.getString(31), rs.getString(32), rs.getString(33),
//						    rs.getString(34), rs.getString(35), rs.getString(36),
//						    rs.getString(37), rs.getString(38), rs.getString(39),
//						    rs.getString(40), rs.getString(41), rs.getString(42),
//						    rs.getString(43), rs.getString(44), rs.getString(45),
//						    rs.getString(46), rs.getString(47), rs.getString(48),
//						    rs.getString(49), rs.getString(50), rs.getString(51),
//						    rs.getString(52), rs.getString(53), rs.getString(54),
//						    rs.getString(55), rs.getString(56), rs.getString(57),
//						    rs.getString(58), rs.getString(59), rs.getString(60),
//						    rs.getString(61), rs.getString(62), rs.getString(63),
//						    rs.getString(64), rs.getString(65), rs.getString(66),
//						    rs.getString(67), rs.getString(68), rs.getString(69),
//						    rs.getString(70), rs.getString(71), rs.getString(72),
//						    rs.getString(73), rs.getString(74), rs.getString(75),
//						    rs.getString(76), rs.getString(77), rs.getString(78),
//						    rs.getString(79), rs.getString(80), rs.getString(81),
//						    rs.getString(82), rs.getString(83), rs.getString(84),
//						    rs.getString(85), rs.getString(86), rs.getString(87),
//						    rs.getString(88), rs.getString(89), rs.getString(90),
//						    rs.getString(91), rs.getString(92), rs.getString(93),
//						    rs.getString(94), rs.getString(95), rs.getString(96),
//						    rs.getString(97), rs.getString(98), rs.getString(99),
//						    rs.getString(100), rs.getString(101), rs.getString(102),
//						    rs.getString(103), rs.getString(104), rs.getString(105),
//						    rs.getString(106), rs.getString(107), rs.getString(108),
//						    rs.getString(109), rs.getString(110), rs.getString(111),
//						    rs.getString(112), rs.getString(113));
//
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	
	

	@Override
	public boolean PRNExport(String file) {

		// System.out.println("in exportUserCount...........");
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[PRNEXPORT](?) }");
			cs.setString(1, file);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public List<ElectronicModel> ElectronicPaymentDatafile(String startdate, String enddate) {
		final String query = "SELECT  paydatenew,authdatenew,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,[Customer Name],CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04 ,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS from tbl_ConsoSpoolMaster";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ElectronicModel>>() {
			@Override
			public List<ElectronicModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ElectronicModel> studentList = new ArrayList<ElectronicModel>();
				while (rs.next()) {
					ElectronicModel student = new ElectronicModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

}
