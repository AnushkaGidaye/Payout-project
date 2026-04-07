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

import com.prodata.Payoutprocess.model.SurrenderDiscModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.SurrenderPaymentFileModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service
public class SurrenderRepoImpl implements SurrenderRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource datasource; // connection use

	@Override
	public List<String> fetchFileName() { // upload file
		return jdbctemplate.queryForList(
				"select [FileName] from [payout].[dbo].[Surrender_FileName] where flag = 'Y' and FileName in ('Case Status Report','Case Status Details', 'Case Status Details New', 'Payout_Contract_Level_Prompt', 'Payout_Collection_Prompt New')",
				String.class);
	}

	@Override
	public List<String> fetchFileNameRE() { // upload file
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[Surrender_FileName] where flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'", String.class);
	}

	@Override
	public List<String> exportDiscrepancy() {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y' and FileName in ('Discrepancy Pool','Assigned To Branch','Assigned To SPC','Assigned To CSU')",
				String.class);
	}

	@Override
	public List<String> exportAssignment(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('Assignment Resolved')",
				String.class);
	}

	@Override
	public List<String> exportDC(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('Data Entry Pending')",
				String.class);
	}

	@Override
	public List<String> exportReverseCases(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y' and FileName in ('Reverse Pool')",
				String.class);
	}

	@Override
	public List<String> exportMWPA(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('MWPA CASES')",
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

	// =====================================================================

	@Override
	public List<SurrenderDiscModel> DiscrepancyList(HttpSession s) {
		List<SurrenderDiscModel> d = jdbctemplate.query("Select PolicyNo from [payout].[dbo].[tbl_discrepancyCases] ",
				new DiscrpancyCaseRowMapper());
		return d;
	}

	public static class DiscrpancyCaseRowMapper implements RowMapper<SurrenderDiscModel> {

		@Override
		public SurrenderDiscModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderDiscModel discrepancy = new SurrenderDiscModel();
			discrepancy.setPolicyno(rs.getString("PolicyNo"));

			return discrepancy;
		}

	}

//==============================================================================

	@Override
	public List<String> fetchdiscripancytag() {

		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag_surrender] where remark = 'sampling'",
				String.class);

	}

	/*
	 * @Override public String insertDiscrCases(DiscrepancyModel discrepancy) {
	 * 
	 * 
	 * jdbctemplate.update(
	 * "insert into [payout].[dbo].[tbl_discrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)"
	 * ,discrepancy.getPolicyNO(), discrepancy.getCustomerName(),
	 * discrepancy.getClientID(), discrepancy.getDiscrepancyTag()
	 * 
	 * ); return null ; }
	 */
//////////////////////////////////Saved Document Checking Pool

	@Override
	public String updateReserved(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Reserved_Y', Current_Status='Reserved Pool' where  policyno=?",
				surrender.getPolicyno());

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='N', Current_Status='Reserved Pool', Mapp_Flag='Reserved_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=?, ReservedPool=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getReservedPool(), surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updateOneRupee(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting for Rs.1 Authentication', Mapp_Flag='Re1_flag_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set DC_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String saveDis(SurrenderDiscModel discrepancy, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

		jdbctemplate.update("update tbl_surrender set DC_user = ? where policyno = ?", username,
				discrepancy.getPolicyno());

//		String sql = "insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
//		jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
//				discrepancy.getDiscrepancyTag());
		return null;
	}

	///////////////////////////////// Discrepancy Pool Saved

	@Override
	public String updateReservedDisc(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Reserved_Y', Current_Status='Reserved Pool' where  policyno=?",
				surrender.getPolicyno());

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='N', Current_Status='Reserved Pool', Mapp_Flag='Reserved_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=?, ReservedPool=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getReservedPool(), surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set disc_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updateOneRupeeDisc(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting for Rs.1 Authentication', Mapp_Flag='Re1_flag_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set disc_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String saveDisDisc(SurrenderDiscModel discrepancy, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

		jdbctemplate.update("update tbl_surrender set disc_user = ? where policyno = ?", username,
				discrepancy.getPolicyno());

		return null;
	}

	//////////////////////////// Saved Assignment Resolved Cases

	@Override
	public String updateHoldStatus(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Policy on Hold' , Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' ,StandardRemark=? where policyno=?";
//		jdbctemplate.update(sql, surrender.getStandardremark(), surrender.getPolicyno());

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Policy on Hold' , Current_Status='Policy on Hold', Mapp_Flag='Hold_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set Assi_resolve_user = ? where policyno = ?", username,
				surrender.getPolicyno());
		return sql;
	}

	@Override
	public String updateOneRupeeResolve(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set Payment_pending='Y', Current_Status='Payment Creation pending',Remark='Payment Creation pending', Mapp_Flag='Payment_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());

//		String sql = "update [payout].[dbo].[tbl_surrender] set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' ,StandardRemark=? where policyno=?";

//		jdbctemplate.update(sql, surrender.getStandardremark(), surrender.getPolicyno());

		jdbctemplate.update("UPDATE tbl_surrender SET Assi_resolve_user = ? WHERE policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String saveDisResolved(SurrenderDiscModel discrepancy, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

		jdbctemplate.update("update tbl_surrender set Assi_resolve_user = ? where policyno = ?", username,
				discrepancy.getPolicyno());

		return null;
	}

	///////////////////////////////////// MWPA Saved policy

	@Override
	public String updateHoldStatusmwpa(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Policy on Hold' , Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' , mwpa_Name = ?, "
				+ "mwpa_client_ID =? , lpps_amount =?, clientID = ?, "
				+ "BANK_ACCOUNT_NO=?, IFSC_CODE=?, nmcode =?, paymentMode=?, mwpA_flag='N' where policyno=?";
		jdbctemplate.update(sql, surrender.getMwpaName(), surrender.getMwpaclientID(), surrender.getLpps_amount(),
				surrender.getClientID(), surrender.getAccountNumber(), surrender.getIfsc(), surrender.getNmcode(),
				surrender.getPaymentMode(), surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set mwpa_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updatemwpaRe1Pending(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Waiting for Rs.1 Authentication' , Current_Status='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING',  "
				+ "mwpa_Name = ?, mwpa_client_ID =? , lpps_amount =?, clientID = ?, "
				+ "BANK_ACCOUNT_NO=?, IFSC_CODE=?, nmcode =?, paymentMode=?, mwpA_flag='N' where policyno=?";
		jdbctemplate.update(sql, surrender.getMwpaName(), surrender.getMwpaclientID(), surrender.getLpps_amount(),
				surrender.getClientID(), surrender.getAccountNumber(), surrender.getIfsc(), surrender.getNmcode(),
				surrender.getPaymentMode(), surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set mwpa_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updatemwpaResolve(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending' , Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' , "
				+ "mwpa_Name = ?, mwpa_client_ID =? , lpps_amount =?, clientID = ?, "
				+ "BANK_ACCOUNT_NO=?, IFSC_CODE=?, nmcode =?, paymentMode=?, mwpA_flag='N' where policyno=?";
		jdbctemplate.update(sql, surrender.getMwpaName(), surrender.getMwpaclientID(), surrender.getLpps_amount(),
				surrender.getClientID(), surrender.getAccountNumber(), surrender.getIfsc(), surrender.getNmcode(),
				surrender.getPaymentMode(), surrender.getPolicyno());

		jdbctemplate.update(
				"update tbl_surrender set Remark='Waiting for Rs.1 Authentication' , Current_Status='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING' 	"
						+ "where policyno = ? and (OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS','OK by Nilesh','OK by Durgesh', 'OK by IPRU') or OneRsRemarkFinal is not null)",
				surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set mwpa_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updateonersSplit(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag_NRO='Y', Current_Status_NRO='Waiting for Rs.1 Authentication', Mapp_Flag_NRO='Re1_flag_Y', "
				+ "PAY_TYPE_NRO=?, paymentMode_NRO=?, modeofdispatch_NRO=?, INSTRUCTIONS_NRO =?, [assignid_NRO]=?, [assignname_NRO]=?, clientID_NRO=?, MICRCode_NRO=?,  "
				+ "Branch_name_NRO=?, StandardRemark_NRO=?, [customerfullname_NRO]=?, BANK_ACCOUNT_NO_NRO=?, IFSC_CODE_NRO=?,BankName_NRO=?, nmcode_NRO=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getPolicyno());
		return sql;

//		jdbctemplate.update(
//				"insert into [payout].[dbo].[tbl_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
//				surrender.getPolicyno(), surrender.getCustomerName(), surrender.getClientId(),
//				surrender.getDiscrepancyTag());
	}

	@Override
	public String savediscSplit(SurrenderDiscModel discrepancy) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname_NRO]=?,clientID=?,[StandardRemark_NRO]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

//		String sql = "insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
//		jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
//				discrepancy.getDiscrepancyTag());
		return null;
	}

//	--------------------------------------------Export------------------------------------------------

	@Override
	public List<SurrenderModel> bulkAssClosurefile(String startdate, String enddate) {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS =StandardRemark  where StandardRemark is not null and StandardRemark !=''");

//		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'PDR','','' from [payout].[dbo].[tbl_surrender] where SPAARCREMARKS is not null and SPAARCREMARKS !='' and Mapp_Flag='DiscrepancyY'";

//		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'PDR','','' from [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY' and Mapp_Flag='Reverse_Y'";

		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'PDR','','' from [payout].[dbo].[tbl_surrender] where  Current_Status in  ('Discrepancy Pool' , 'REVERSED','OneRs Dicrepancy')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> bulkAssCreationfile(String startdate, String enddate) {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = 'Belong to CAMS' where SPAARCREMARKS is null OR SPAARCREMARKS ='' and Current_Status='Belong to CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = 'Belong to DATAMATICS' where SPAARCREMARKS is null OR SPAARCREMARKS ='' and Current_Status='Belong to DATAMATICS'");

		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService' \r\n"
				+ "WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CustomerService' \r\n"
				+ "WHEN callsource IN ('Branch') THEN 'Branch' \r\n"
				+ "WHEN callsource = 'SRU' THEN 'CustomerService' \r\n"
				+ "WHEN callsource = 'CLAIMS' THEN 'Claims' \r\n"
				+ "WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup, \r\n"
				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, \r\n"
				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email'\r\n"
				+ "WHEN callsource IN ('Branch') THEN location1 ELSE callsource END AS Assignee,\r\n"
				+ "SPAARCREMARKS , CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision\r\n"
				+ "FROM tbl_surrender WHERE   Current_Status in  ('Discrepancy Pool' , 'REVERSED', 'OneRs Dicrepancy') ";

//		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService' \r\n"
//				+ "WHEN callsource IN ('CSU-Corres', 'IT','Branch') THEN 'CustomerService' \r\n"
//				+ "WHEN callsource = 'SRU' THEN 'CustomerService' \r\n"
//				+ "WHEN callsource = 'CLAIMS' THEN 'Claims' \r\n"
//				+ "WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup, \r\n"
//				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, \r\n"
//				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee, \r\n"
//				+ "SPAARCREMARKS, CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision,\r\n"
//				+ "policyno FROM tbl_surrender WHERE  Mapp_Flag in ('DiscrepancyY' , 'Reverse_Y')";

//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Assigned to Branch' , Current_Status='Assigned to Branch' where Mapp_Flag in ('DiscrepancyY' , 'Reverse_Y') and callsource='Branch'");
//
//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Assigned to CSU' , Current_Status='Assigned to CSU' where Mapp_Flag in ('DiscrepancyY' , 'Reverse_Y') and callsource in ('IT', 'CSU-Corres','CSU')");
//
//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Assigned to SPC' , Current_Status='Assigned to SPC' where Mapp_Flag in ('DiscrepancyY' , 'Reverse_Y') and callsource in ('SPC')");
//
//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET Assignement_date = CONVERT(varchar, GETDATE(), 127) WHERE Assignement_date IS NULL and Mapp_Flag in ('DiscrepancyY' , 'Reverse_Y')");

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
//
		jdbctemplate.update(
				"Update [dbo].cncfile  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat, 105), 'dd-MMM-yyyy') from [dbo].cncfile");

		jdbctemplate.update("update tbl_surrender set upld_Confirmation=null where upld_Confirmation='Y'");

		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_surrender] \r\n"
				+ "    ([callid], [recvddatedateformat], [calltype], [subtype], [callcategory], [policyno], [owner], [callsource], [location1], [state], [calldesc], [custid], [applicationno], [callstatus], [tatdate], [expectedclosuredatetime],\r\n"
				+ "     [todadate], [committat], [days], [ageing], [escage], [tatstatus], [recvdby], [callsourceref], [prodcode], [nri], [recvdtime],\r\n"
				+ "     [callalerts], [modeofdispatch], [expresspayout], [agentid], [advisorname], [affinitynonaffinity], [upl_date], [upl_name],\r\n"
				+ "     [customer fullname], [assign id], [assign name], [Mapp_Flag]) \r\n" + "SELECT \r\n"
				+ "    [callid], [recvddatedateformat], [calltype], [subtype], [callcategory], [policyno], [owner], [callsource], [location1], [state], [calldesc], [custid], [applicationno], [callstatus], [tatdate], [expectedclosuredatetime],\r\n"
				+ "    [todadate], [committat], [days], [ageing], [escage], [tatstatus], [recvdby], [callsourceref], [prodcode], [nri], [recvdtime],\r\n"
				+ "    [callalerts], [modeofdispatch], [expresspayout], [agentid], [advisorname], [affinitynonaffinity], [upl_date], [upl_name],\r\n"
				+ "    [customer fullname], [assign id], [assign name], [Mapp_Flag] \r\n" + "FROM \r\n"
				+ "    [payout].[dbo].[cncfile] c\r\n" + "WHERE \r\n" + "    [calltype] = 'Payouts' \r\n"
				+ "    AND [subtype] IN ('Surrender', 'Partial Withdrawal', 'Surrender exception scenarios') \r\n"
				+ "    AND [owner] = 'Finops - Payouts' \r\n" + "    AND NOT EXISTS (\r\n" + "        SELECT 1 \r\n"
				+ "    FROM [payout].[dbo].[tbl_surrender] s WHERE s.[callid] = c.[callid])");

		jdbctemplate
				.update("insert into [dbo].[cncfile_TOF_SU] select * from cncfile where calltype ='Transfer of Funds'");

		jdbctemplate.update("update tbl_surrender set TOF_Cases=null, TOF_callID=null");

		jdbctemplate.update(
				"update a set a.TOF_Cases=b.calltype, a.TOF_callID=b.callid from tbl_surrender a, [cncfile_TOF_SU] b where a.policyno=b.policyno and a.TOF_Cases is null");

		jdbctemplate.update(
				"update tbl_surrender set upl_date= CONVERT(nvarchar(10),GETDATE(),120) where upl_date is null");

		jdbctemplate.update(
				"update a set a.prodcode=b.prodcode from tbl_surrender a, cncfile b where a.callid=b.callid and a.policyno=b.policyno and a.prodcode is null");

		jdbctemplate.update("delete from tbl_surrender where prodcode like '%G%'");

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  tbl_surrender) UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from tbl_surrender where countif!='1'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Allocation Pending', Current_Status ='Allocation Pending', Mapp_Flag='Pending' where Mapp_Flag is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Transaction not Triggered' , Current_Status='Transaction not Triggered', Mapp_Flag='Transaction not Triggered' where Mapp_Flag is null");

		//////////////////////////////////////////////////// Cordys
		//////////////////////////////////////////////////// PRN/
		//////////////////////////////////////////////////// MAPP//////////////////////////////

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE],\r\n"
						+ "						 a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ "						 a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ "						 a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],\r\n"
						+ "						 a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date], \r\n"
						+ "						 a.[upl_name]=b.[upl_name], a.Mapp_Flag='Cordys_PRN_Y', a.Current_Status='Fresh Allocate' \r\n"
						+ "						 from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b \r\n"
						+ "						 where a.callid=b.CALL_ID and a.Current_Status ='Allocation Pending' and a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE],\r\n"
						+ "						 a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ "						 a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ "						 a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],\r\n"
						+ "						 a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date], \r\n"
						+ "						 a.[upl_name]=b.[upl_name], a.Mapp_Flag='Cordys_PRN_Y', a.Current_Status='Fresh Allocate' \r\n"
						+ "						 from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b \r\n"
						+ "						 where a.callid=b.CALL_ID and a.Mapp_Flag='Transaction not triggered'");

		jdbctemplate.update(
				"update a set a.[CordysVendor]=b.[VENDOR],  a.Vendor=b.VENDOR  from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID ");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='de_flag_Y' , Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where Mapp_Flag='Cordys_PRN_Y' and InwardDate is null and (SPAARCREMARKS is null  or SPAARCREMARKS ='') and Vendor !='CAMS' and lpps_amount is not null");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='de_flag_Y' , Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where Mapp_Flag='Cordys_PRN_Y' and InwardDate is not null and (SPAARCREMARKS is null  or SPAARCREMARKS ='') and Vendor in ('PRO DATA','OCR') and lpps_amount is not null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y'\r\n"
						+ "where Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ "and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') \r\n"
						+ "and Mapp_Flag='Cordys_PRN_Y'  and InwardDate is null and Vendor !='CAMS'");

		//////////////////// new cordys details

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId WHERE a.Current_Status='Allocation Pending' AND a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId");

		jdbctemplate.update("update a set a.[callid]=b.callId,  \r\n"
				+ "						[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId, a.[Vendor]=b.vendorId,  a.[PRN_NUMBER]=b.prnNo, \r\n"
				+ "						a.[BankName]=b.bankName, a.[BANK_ACCOUNT_NO]=b.bankAccountNo, \r\n"
				+ "						[MICRCode]=b.micrCode, a.[IFSC_CODE]=b.ifscCode, a.[SACSCode]=b.sacsCode, a.[SacsType]=b.sacsType, \r\n"
				+ "						[PayoutType]=b.payoutType,	a.[PAYOUTAMOUNT]=b.payoutAmount, a.[clientID]=b.clientId,\r\n"
				+ "						[customer fullname]=b.nameOfbankActholder, a.[PAY_TYPE]=b.payType,  \r\n"
				+ "						[MODIFIED_BY]=b.modifiedBy,  \r\n"
				+ "						a.[upl_date]=b.[upl_date], \r\n"
				+ "						[upl_name]=b.[upl_name],a.Mapp_Flag='Cordys_PRNNew_Y' , a.Current_Status='Fresh Allocate' \r\n"
				+ "						from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender_New b\r\n"
				+ "						where a.callid=b.callId and a.Mapp_Flag in  ('de_flag_Y' , 'Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='de_flag_Y' , Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where Mapp_Flag='Cordys_PRNNew_Y' and InwardDate is null and (SPAARCREMARKS is null  or SPAARCREMARKS ='') and Vendor in ('PRO DATA','OCR') and Remark ='Allocation Pending'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Done - Transaction Not Triggered' , Mapp_Flag='Transaction Not Triggered', Remark='Allocation Done - Transaction Not Triggered'  where Current_Status ='Fresh Allocate' and lpps_amount is null and Vendor is not null  and (TOF_Cases !='Transfer of Funds' OR TOF_Cases is null)");

		jdbctemplate.update("update a set a.[callid]=b.callId, \r\n"
				+ "						[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.vendorId,  a.[PRN_NUMBER]=b.prnNo, \r\n"
				+ "						a.[BankName]=b.bankName, a.[BANK_ACCOUNT_NO]=b.bankAccountNo, \r\n"
				+ "						[MICRCode]=b.micrCode, a.[IFSC_CODE]=b.ifscCode, a.[SACSCode]=b.sacsCode, a.[SacsType]=b.sacsType, \r\n"
				+ "						[PayoutType]=b.payoutType,	a.[PAYOUTAMOUNT]=b.payoutAmount, a.[clientID]=b.clientId,\r\n"
				+ "						[customer fullname]=b.nameOfbankActholder, a.[PAY_TYPE]=b.payType,  \r\n"
				+ "						[MODIFIED_BY]=b.modifiedBy,  \r\n"
				+ "					    a.Vendor=b.vendorId,a.[upl_date]=b.[upl_date]\r\n"
				+ "						from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender_New b \r\n"
				+ "						where a.callid=b.callId and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='Fresh Allocate', Remark='Fresh Allocate', de_flag='Y' \r\n"
						+ "where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y'\r\n"
						+ "where  Mapp_Flag='Cordys_PRNNew_Y' \r\n"
						+ "and Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') \r\n"
						+ "and Mapp_Flag='Cordys_PRNNew_Y'  and InwardDate is null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') and Vendor is not null");

		jdbctemplate.update(
				"UPDATE a SET a.PRN_NUMBER = b.prnNo FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid = b.callId WHERE b.status = 'PAYMENT AUTHORIZATION DONE'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Payment_done='Y', Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' \r\n"
						+ "where CordysStatus like '%PAYMENT AUTHORIZATION DONE%' and Mapp_Flag='Cordys_PRNNew_Y' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Payment_pending='Y',  Remark='Payment Creation pending', Mapp_Flag='Payment_Y' , Current_Status='Payment Creation pending' \r\n"
						+ "						where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set   Remark='Policy on Hold', Mapp_Flag='Hold_Y' , Current_Status='Policy on Hold' \r\n"
						+ "						where  OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status = 'Payment Creation pending' and CordysStatus is not null and Vendor !='CAMS' and holdflag='Y'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set re_pending ='Y', Remark='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING' , Current_Status='Waiting for Rs.1 Authentication'\r\n"
						+ "				where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal is null and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Current_Status='Discrepancy Pool' , Mapp_Flag='DiscrepancyY' , Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "						where Mapp_Flag='Cordys_PRNNew_Y' and OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "						and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"UPDATE a SET a.[CordysStatus]=b.[STATUS], a.[Vendor]=b.vendorId, a.[MODIFIED_BY]=b.modifiedBy FROM [payout].[dbo].[tbl_surrender] a INNER JOIN [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender_New] b ON a.callid=b.callId");

		////////////////////////////////////////////////// COrdys
		////////////////////////////////////////////////// Mapp///////////////////////////////////

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY], a.Vendor=b.VENDOR,a.[upl_date]=b.[upl_date], \r\n"
						+ "a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' , a.Current_Status='Fresh Allocate' from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b\r\n"
						+ "	where a.callid=b.CALL_ID  and a.Mapp_Flag in ('Transaction not triggered','de_flag_Y')");

		jdbctemplate.update(
				"update a set  a.[CordysVendor]=b.[VENDOR], a.Vendor=b.VENDOR from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID  ");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY], a.Vendor=b.VENDOR \r\n"
						+ "from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID and "
						+ "a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') ");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='Fresh Allocate', Remark='Fresh Allocate', de_flag='Y' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  (SPAARCREMARKS is null or SPAARCREMARKS = '' ) and  Mapp_Flag='CordysY' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool', Remark='Discrepancy Pool', Disc_flag='Y' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Payment_done='Y', Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal' where CordysStatus like '%PAYMENT AUTHORIZATION DONE%' and Mapp_Flag='CordysY' and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Payment_pending='Y',  Remark='Payment Creation pending', Mapp_Flag='Payment_Y' , Current_Status='Payment Creation pending' \r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set re_pending ='Y', Remark='Waiting for Rs.1 Authentication', Mapp_Flag='RE1 PENDING' , Current_Status='Waiting for Rs.1 Authentication'\r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal is null and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Current_Status='Discrepancy Pool' , Mapp_Flag='DiscrepancyY' , Remark='Discrepancy Pool', Disc_flag='Y' \r\n"
						+ "where Mapp_Flag='CordysY' and OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh', 'OK by IPRU')\r\n"
						+ "and Current_Status != 'Payment Process done-Disbursal Pending' and CordysStatus is not null and Vendor !='CAMS'");

		jdbctemplate.update(
				"update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename from tbl_surrender a, [dbo].[payout contract level BO_Surrender] b where a.policyno=b.contractno");

		jdbctemplate.update(
				"update a set a.ChequeType=b.ChequeType from tbl_surrender a, [dbo].[payout collection level BO_Surrender] b where a.policyno=b.contractno");

		////////////////////////////////////////////////////////// Policy Status From
		////////////////////////////////////////////////////////// BO/////////////////////

		jdbctemplate.update(
				"update a set a.Policy_status = b.policystatus from tbl_surrender a, [payout contract level BO_Surrender] b where a.policyno=b.contractno and a.Policy_status is null");

		///////////////////////////////////////////// TOT Electronic
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"with cte as( select * from tbl_TotElectronic  t1 where t1.PRN = (select max(PRN) from tbl_TotElectronic t2 \r\n"
						+ "	where t2.ContractNo = t1.ContractNo and t1.PaymentReason in ('SU','PW','RP_SU','RP_PW')) )update cte set flag='Y'");

		jdbctemplate.update(
				"update tbl_TotElectronic set PayDate=FORMAT(CONVERT(date,PayDate, 105), 'dd-MMM-yyyy') where PaymentReason in ('PW','SU','RP_PW','RP_SU')");

		jdbctemplate.update(
				"update a set a.PRN_NUMBER=b.PRN , a.utrn = b.UTRNNoSequenceNumber from tbl_surrender a, tbl_TotElectronic b where a.policyno=b.ContractNo and b.flag='Y' and a.Current_Status not in ('Belong to DATAMATICS', 'Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW') AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DisbursalDate, a.paymentDate=b.AuthDate, a.paymentreason=b.PaymentReason , a.Final_decision=b.StatusDecision, a.utrn = b.UTRNNoSequenceNumber from tbl_surrender a, tbl_TotElectronic b where a.PRN_NUMBER=b.PRN and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW') AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Processed', a.Current_Status='Payment Disbursed', a.Remark='Payment Disbursed' , a.Payment_done='Y', a.Call_closed_reason='Payment Disbursed' from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date not in ('PENDING','Hold','PRN REVERSED') and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.PRN_NUMBER =b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106) and b.PaymentReason in ('PW','SU','RP_PW','RP_SU')");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Hold_Y', a.Current_Status='Payment Process Done - Policy on Hold', a.Remark='Payment Process Done - Policy on Hold' from  tbl_surrender a, tbl_TotElectronic b where  a.Disbursal_date in ('PENDING') and a.Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag='Y' and a.PRN_NUMBER = b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='PaymentDone', a.Current_Status='Payment Process done-Disbursal Pending', a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' from  tbl_surrender a, tbl_TotElectronic b where  a.Disbursal_date in ('PENDING') and a.Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag is null and a.PRN_NUMBER=b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106) and  b.PaymentReason in ('PW','SU','RP_PW','RP_SU')");

//		jdbctemplate.update(
//				"update a set a.Mapp_Flag='Hold_Y', a.Current_Status='Payment Process Done - Policy on Hold', a.Remark='Payment Process Done - Policy on Hold', a.Payment_done='Y'  from tbl_surrender a , tbl_TotElectronic b where a.Disbursal_date in ('Hold') and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag='Y' and a.PRN_NUMBER = b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Hold_Y', a.Current_Status='Payment Process Done - Policy on Hold', a.Remark='Payment Process Done - Policy on Hold', "
						+ "a.Payment_done='Y'  from tbl_surrender a , tbl_TotElectronic b where a.Disbursal_date in ('Hold') "
						+ "and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag='Y'"
						+ " and a.PRN_NUMBER = b.PRN "
						+ "    AND ISDATE(REPLACE(a.recvddatedateformat, '-', '')) = 1 \r\n"
						+ "    AND ISDATE(REPLACE(b.PayDate, '-', '')) = 1  \r\n"
						+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

//		jdbctemplate.update(
//				"update a set a.Current_Status='Payment Process done-Disbursal Pending' , a.Mapp_Flag='PaymentDone', a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date in ('Hold') and a.Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag is null and a.PRN_NUMBER=b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Process done-Disbursal Pending' , a.Mapp_Flag='PaymentDone', a.Remark='Payment Process done-Disbursal Pending', a.Payment_done='Y' from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date in ('Hold') and a.Current_Status not in ('Belong to DATAMATICS' ,'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.holdflag is null and a.PRN_NUMBER=b.PRN"
						+ "    AND ISDATE(REPLACE(a.recvddatedateformat, '-', '')) = 1 \r\n"
						+ "    AND ISDATE(REPLACE(b.PayDate, '-', '')) = 1  \r\n"
						+ "AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106)");

		jdbctemplate.update("UPDATE a\r\n" + "SET \r\n"
				+ "    a.Current_Status = 'Reversed',  a.Mapp_Flag = 'Reverse_Y',   a.Remark = 'Reversed',  a.reversal_flag = 'Y' FROM \r\n"
				+ "    tbl_surrender a JOIN  tbl_TotElectronic b ON a.PRN_NUMBER = b.PRN\r\n" + "WHERE  \r\n"
				+ "    a.Disbursal_date = 'PRN REVERSED' \r\n"
				+ "    AND a.Current_Status IN ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending', 'Waiting for Rs.1 Authentication')\r\n"
				+ "    AND ISDATE(REPLACE(a.recvddatedateformat, '-', '')) = 1 \r\n"
				+ "    AND ISDATE(REPLACE(b.PayDate, '-', '')) = 1  \r\n"
				+ "    AND CONVERT(DATE, REPLACE(a.recvddatedateformat, '-', ''), 106) <= CONVERT(DATE, REPLACE(b.PayDate, '-', ''), 106)");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.StatusDecision from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date='PRN REVERSED' and Current_Status not in ('Belong to DATAMATICS' , 'Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.PRN_NUMBER=b.PRN AND CONVERT(date, REPLACE(a.recvddatedateformat, '-',''), 106) <= CONVERT(date, REPLACE(b.PayDate, '-',''), 106) and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_totcheque where PaymentReason in ('PW','SU','RP_PW','RP_SU')");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_surrender where paymentDate is not null and paymentDate !='-'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Assigned to CSU - Call Closure' where (utrn is not null and utrn != '0') and Vendor not in ('CAMS', 'DATAMATICS','DIGI') and lpps_amount is null");

		///////////////////////////////////////////// TOT Cheque
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"UPDATE a SET a.PRN_NUMBER = b.PRNNo, a.paymentDate = b.AuthDate FROM [dbo].tbl_surrender a JOIN [dbo].tbl_totcheque b ON a.policyno = b.contractNo and	(convert(date, REPLACE(a.paymentDate,'-',''),106) <= convert(date, REPLACE(b.AuthDate,'-',''),106) OR a.paymentDate is NULL) and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DispatchDate, a.Final_decision = b.FinalDecision from tbl_surrender a, tbl_totcheque b  where a.PRN_NUMBER=b.PRNNo and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Mapp_Flag='Processed', a.Current_Status='Payment Disbursed', a.Remark='Payment Disbursed', a.Call_closed_reason='Payment Disbursed' from tbl_surrender a, tbl_totcheque b where a.Disbursal_date not in ('PENDING','Hold','PRN REVERSED', 'Reversed') and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending', 'Call Closed') and a.PRN_NUMBER=b.PRNNo");

//		jdbctemplate.update(
//				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y', remark='Reversed' where Disbursal_date='Reversed' and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed')");

//		jdbctemplate.update(
//				"update a set a.Reversal_reason=b.Final_Decision from tbl_surrender a, Cheque_TOT b where a.Disbursal_date='Reversed' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.PRN_NUMBER=b.PRN");

		jdbctemplate.update(
				"update a set a.Reversal_reason='TOF Reversed' from tbl_surrender a, tbl_totcheque b where a.Disbursal_date='Reversed'  and a.PRN_NUMBER=b.PRNNo and b.INSTRUCTIONS like '%TOF PROCESS CASE%' and a.Current_Status not in ('Belong to DATAMATICS','Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MM-yyyy') from [dbo].tbl_totcheque");

		jdbctemplate.update(
				"update tbl_TotElectronic set PayDate=FORMAT(CONVERT(date,PayDate, 105), 'dd-MM-yyyy') where PaymentReason in ('PW','SU','RP_PW','RP_SU')");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MM-yyyy') from [dbo].tbl_surrender where paymentDate !='-'");

		///////////////////////////////////////////////////// Others///////////////////////////////////////////////

		jdbctemplate.update("UPDATE tbl_surrender SET ToDaysDate = FORMAT(GETDATE(), 'dd-MMM-yyyy')");

		jdbctemplate.update(
				"update tbl_surrender  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat,105),'dd-MMM-yyyy') from tbl_surrender");

		jdbctemplate.update("update tbl_surrender set days =null, ageing=null");

		jdbctemplate.update(
				"update tbl_surrender set Days= (SELECT DATEDIFF(DAY, TRY_CONVERT(date, ISNULL(recvddatedateformat, '1900-01-01'), 106), ToDaysDate))");

//		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET ageing = \r\n" + "    CASE \r\n"
//				+ "        WHEN days IN ('0','1','2') THEN '0-2 Days'\r\n"
//				+ "        WHEN days IN ('3','4') THEN '3-4 Days'\r\n"
//				+ "	  WHEN days IN ('5','6','7') THEN '5-7 Days'\r\n"
//				+ "        WHEN days IN ('8','9','10') THEN '8-10 Days'\r\n"
//				+ "        WHEN days IN ('11','12','13') THEN '11-13 Days'\r\n"
//				+ "        WHEN days IN ('14') THEN '14 Days'\r\n" + "        WHEN days IN ('15') THEN '15 Days'\r\n"
//				+ "        WHEN days not in ('0','1','3','4','5','6','7','8','9','10','11','12','13','14','15')THEN '>15 Days'\r\n"
//				+ "    END");

		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET ageing = \r\n" + "    CASE \r\n"
				+ "        WHEN days IN ('0','1','2') THEN '0-2 Days'\r\n"
				+ "        WHEN days IN ('3','4') THEN '3-4 Days'\r\n"
				+ "	       WHEN days IN ('5','6','7') THEN '5-7 Days'\r\n"
				+ "        WHEN days not in ('0','1','2','3','4','5','6','7')THEN '>7 Days'\r\n" + "    END");

		jdbctemplate.update("update tbl_surrender set paymentreason='SU' where  subtype='Surrender'");

		jdbctemplate.update("update tbl_surrender set paymentreason='PW' where subtype='Partial Withdrawal'");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status not in ('Allocation Pending','Transaction Not Triggered') and Vendor is not null");

		jdbctemplate.update(
				"update tbl_surrender set tbl_surrender.Current_Status='Call Closed', tbl_surrender.Remark='Call Closed', tbl_surrender.Mapp_Flag='Call Closed' where tbl_surrender.callid not in (select callid from cncfile)");

		jdbctemplate.update(
				"update a set a.Current_Status='Call Closed' from tbl_surrender a, cncfile b where a.callid=b.callid and b.subtype not in ('Surrender', 'Partial Withdrawal' , 'Surrender exception scenarios') and  a.Current_Status !='Call Closed'");

		jdbctemplate.update(
				"insert into [tbl_surrender_CallClose] Select * from tbl_surrender where Current_Status='Call Closed'");

		jdbctemplate.update("delete from tbl_surrender where Current_Status='Call Closed' and Mapp_Flag='Call Closed'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – NPS case' , Current_Status='Follow-up with IPRU – NPS case', Mapp_Flag='NPSCase' where ChequeType='NPS cases' and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null)");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Policy Matured' , Current_Status='Policy Matured', Mapp_Flag='Matured' where Policy_status='MA' and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null)");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbctemplate.update("delete FROM tbl_surrender WHERE LEN(policyno) = 15;");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		// System.out.println("Execute Done" + today);
		return false;
	}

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
	public int surrenderCount(HttpSession s) {

		String sql = "select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='de_flag_Y' and (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO='')";

		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<SurrenderModel> surrenderCaseList(HttpSession s) {// UI policy list show click on dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='de_flag_Y' and (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO='' or BANK_ACCOUNT_NO='0') ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select  ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] \r\n"
						+ "			where  Mapp_Flag='de_flag_Y' and (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO='' or BANK_ACCOUNT_NO='0') ORDER BY srno",
				new surrenderCaseRowMapper());
		return l;
	}

	private static class surrenderCaseRowMapper implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setSrno(rs.getString("srno"));
			surrender.setPolicyno(rs.getString("policyno"));
			surrender.setCallid(rs.getString("callid"));
			surrender.setCurrentStatus(rs.getString("Current_Status"));

			// freelook.setCallsource(rs.getString("callsource"));
			surrender.setSubtype(rs.getString("subtype"));
			surrender.setAgeing(rs.getString("ageing"));

			return surrender;
		}
	}

	@Override
	public List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top (1)* from [payout].[dbo].[tbl_surrender] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderDiscPolicy(String policyno, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyno, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderResolvedPolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='AssigneeToMe' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderResservedPolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='Reserved_Y' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where policyno=? and callid= ?",
				new ToDoListMWPARowMapper(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyno, HttpSession s) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where policyno=? and callid= ?",
				new ToDoListMWPARowMapper(), policyno);
		return l;
	}

	private static class ToDoListMWPARowMapper implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setPolicyno(rs.getString("policyno"));
			surrender.setCallid(rs.getString("callid"));
			surrender.setLpps_amount(rs.getDouble("lpps_amount"));
			surrender.setCustid(rs.getString("custid"));
			surrender.setMwpa(rs.getString("mwpa"));
			surrender.setMwpa(rs.getString("mwpa"));
			surrender.setHoldflag(rs.getString("holdflag"));
			surrender.setRemark(rs.getString("Remark"));
			surrender.setStandardremark(rs.getString("StandardRemark"));
			surrender.setOwner(rs.getString("owner"));
			surrender.setMwpaclientID(rs.getString("mwpa_client_ID"));
			surrender.setMwpaName(rs.getString("mwpa_Name"));

			return surrender;
		}

	}

	private static class ToDoListintenalRowMapper2 implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setCallid(rs.getString("callid"));
			surrender.setPolicyno(rs.getString("policyno"));
			surrender.setApplicationno(rs.getString("applicationno"));
			surrender.setSubtype(rs.getString("subtype"));
			surrender.setCustomerFullName(rs.getString("customer fullname"));
			surrender.setCustid(rs.getString("custid"));
			surrender.setRecvddatedateformat(rs.getString("recvddatedateformat"));
			surrender.setHoldcallid(rs.getString("holdcallid"));
			surrender.setHoldflag(rs.getString("holdflag"));
			surrender.setHoldDate(rs.getString("holdDate"));
			surrender.setHoldsubtype(rs.getString("holdsubtype"));
			surrender.setHoldowner(rs.getString("holdowner"));
			surrender.setLocation1(rs.getString("location1"));
			surrender.setHoldReason(rs.getString("holdReason"));
			surrender.setCallsource(rs.getString("callsource"));

			surrender.setStampDuty(rs.getString("stampDuty"));
			surrender.setPayoutAmount(rs.getString("lpps_amount"));
			surrender.setTest(rs.getString("test"));
			surrender.setCharges(rs.getString("charges"));
			surrender.setMasterBankAccount(rs.getString("BANK_ACCOUNT_NO"));
			surrender.setMasterIFSC(rs.getString("IFSC_CODE"));
			surrender.setMasterNmCode(rs.getString("masterNmCode"));
			surrender.setHoldflag(rs.getString("holdflag"));
			surrender.setClientID(rs.getString("clientID"));
			surrender.setMicrcode(rs.getString("MICRCode"));
			surrender.setTatstatus(rs.getString("tatstatus"));
			surrender.setCalltype(rs.getString("calltype"));
			surrender.setAssigneeId(rs.getString("assign id"));
			surrender.setAssigneename(rs.getString("assign name"));
			surrender.setStandardremark(rs.getString("StandardRemark"));
			surrender.setReversalReason(rs.getString("Reversal_reason"));

//			
			return surrender;
		}

	}

	@Override
	public int getDeCount() {
		return jdbctemplate.queryForObject(
				"select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='de_flag_Y' and BANK_ACCOUNT_NO is null",
				Integer.class);
	}

	@Override
	public int getDiscCount() {
		return jdbctemplate.queryForObject(
				"select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='de_flag_Y' and BANK_ACCOUNT_NO is null",
				Integer.class);
	}

	@Override
	public int getRe1Count() {
		return jdbctemplate.queryForObject(
				"select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='de_flag_Y' and BANK_ACCOUNT_NO is null",
				Integer.class);
	}

	@Override
	public int surrenderMWAPCount(HttpSession s) {
		return jdbctemplate.queryForObject(
				"select count(*) FROM [payout].[dbo].[tbl_surrender] where mwpA_flag='Y' and mwpa is not null",
				Integer.class);
	}

	@Override
	public List<SurrenderModel> surrenderMWPACaseList(HttpSession s) {// UI policy list show click on dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  mwpA_flag='Y' and mwpa is not null ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  mwpA_flag='Y' and mwpa is not null ORDER BY srno",
				new surrenderCaseRowMapper());

		return l;
	}

	@Override
	public List<SurrenderModel> ReOneFile(String startdate, String enddate) {

		final String query = "select policyno,  [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, custid, 'SU', '' from [payout].[dbo].tbl_surrender where Mapp_Flag='RE1 PENDING'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderPaymentFileModel> SurrenderPaymentFile() {

//		jdbctemplate.update(
//				"update  a set a.acc_number=b.BANK_ACCOUNT_NO, a.IFSC=b.IFSC_CODE, a.Cust_Name=b.CUSTOMER_NAME from Cordys_Status_Allocation_PRN_Surrender a, Cordys_Case_Status_Report_Surrender b where a.CONTRACT_NO= b.CONTRACT_NO ");
//
//		final String query = "select CONTRACT_NO, modeOfPayment, '', BankBranchCode, IFSC, acc_number, AccountType, Cust_Name, amount, Type, DispatchBy, BranchName,Instructions, GMID, sasCode, sasType, OwnerID, old_PRN  from [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender where STATUS like '%FAILED%'";
		jdbctemplate.update(
				"update a set a.nmcode=b.NM_Code from tbl_surrender a, NM_Code_List b where a.IFSC_CODE=b.ifscCode");

		///////////////////////// Reverese Cases
		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_SU' where Reversal_reason is not null and subtype='Surrender' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_PW' where Reversal_reason is not null and subtype='Partial Withdrawal' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_SU' where TOF_Cases is not null and subtype='Surrender' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_PW' where TOF_Cases is not null and subtype='Partial Withdrawal' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		///////////////////////////////////// TOF Payment

//		final String query = "select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], PAYOUTAMOUNT, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' from [payout].[dbo].tbl_surrender where CordysStatus like '%FAILED%' and (PRN_NUMBER is null or PRN_NUMBER='') and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS') and Mapp_Flag='OneRs_Done'";

//		final String query = "select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
//				+ "			lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
//				+ "		from [payout].[dbo].tbl_surrender where \r\n"
//				+ "		OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and oneRs_flag='Y' \r\n"
//				+ "		and Current_Status in ('Hold Release') and lpps_amount is not null UNION \r\n"
//				+ "		Select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
//				+ "        lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
//				+ "		from [payout].[dbo].tbl_surrender where CordysStatus like '%FAILED%'\r\n"
//				+ "		and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and oneRs_flag='Y' \r\n"
//				+ "	 and Current_Status in ('Payment Creation pending', 'Waiting for Rs.1 Authentication')";

//		final String query = "select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
//				+ "			lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
//				+ "		from [payout].[dbo].tbl_surrender where \r\n"
//				+ "		Current_Status in ('Hold Release') and lpps_amount is not null UNION \r\n"
//				+ "		Select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
//				+ "        lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
//				+ "		from [payout].[dbo].tbl_surrender where CordysStatus like '%FAILED%'\r\n"
//				+ "	  and Current_Status in ('Payment Creation pending', 'Waiting for Rs.1 Authentication')";

		final String query = "SELECT policyno, PAY_TYPE, '01', nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S' AS Column7, [customer fullname], lpps_amount, PayoutType, 'COURIER' AS Column11, '' AS Column12, 'SU CALL ID' + callid AS Column13, callid, 'LP' AS Column15, 'PS' AS Column16, clientID, '' AS Column18 FROM [payout].[dbo].tbl_surrender WHERE Hold_Status='Hold Release' AND Current_Status IN ('Payment Creation pending', 'Waiting for Rs.1 Authentication') AND lpps_amount IS NOT NULL";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderPaymentFileModel>>() {
			@Override
			public List<SurrenderPaymentFileModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderPaymentFileModel> studentList = new ArrayList<SurrenderPaymentFileModel>();
				while (rs.next()) {
					SurrenderPaymentFileModel student = new SurrenderPaymentFileModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s) {// UI policy list show click on dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='DiscrepancyY' ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select  ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='DiscrepancyY' ORDER BY srno",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public int surrenderDiscrpancyCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY'", Integer.class);
		return count;
	}

	@Override
	public int surrenderReservedPoolCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='Reserved_Y'", Integer.class);
		return count;
	}

	@Override
	public int surrenderTOTReversalCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='Reverse_Y'", Integer.class);
		return count;
	}

	@Override
	public int surrenderAssigmentResolveCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='AssigneeToMe'", Integer.class);
		return count;
	}

	@Override
	public int surrenderOneRupeeCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				" SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='RE1 PENDING'", Integer.class);
		return count;
	}

	@Override
	public List<SurrenderModel> surrenderAssigmentResolveCaseList(HttpSession s) {// UI policy list show click on
																					// dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing  from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='AssigneeToMe' ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"SELECT \r\n" + "    ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) AS srno,\r\n"
						+ "    policyno, callid, Current_Status, subtype, ageing FROM [payout].[dbo].[tbl_surrender]\r\n"
						+ "WHERE Mapp_Flag = 'AssigneeToMe' ORDER BY srno;\r\n" + "",
				new surrenderCaseRowMapper());
		return l;
	}

	//////////////////////////////////////////// Hold pool
	@Override
	public int SurrenderHoldCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Hold_Status is not null", Integer.class);
		return count;
	}

	@Override
	public List<SurrenderModel> SurrenderHoldList(HttpSession s) {

		List<SurrenderModel> l = jdbctemplate.query("SELECT \r\n" + "    ROW_NUMBER() OVER(ORDER BY \r\n"
				+ "        CASE WHEN days > 15 THEN 1 \r\n" + "            WHEN days = 15 THEN 2 \r\n"
				+ "            WHEN days = 14 THEN 3 \r\n" + "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
				+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
				+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
				+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
				+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
				+ "            ELSE 9  END, days DESC) AS srno,\r\n"
				+ "    policyno, callid, Hold_Status, holdsubtype, ageing FROM [payout].[dbo].[tbl_surrender]\r\n"
				+ "WHERE Hold_Status is not null ORDER BY srno;\r\n" + "", new surrenderCaseRowMapperHold());
		return l;
	}

	@Override
	public List<SurrenderModel> searchHoldCase(HttpSession s, String policyno) {
		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Hold_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Hold_Status is not null",
				new surrenderCaseRowMapperHold(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderReservedPoolCaseList(HttpSession s) {// UI policy list show click on
		// dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order bydays DESC) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reserved_Y' ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reserved_Y' ORDER BY srno",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderReverseTOTCaseList(HttpSession s) {// UI policy list show click on
		// dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reverse_Y' ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select  ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reverse_Y' ORDER BY srno",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderOneRupeeList(HttpSession s) {// UI policy list show click on
		// dataentry
//		List<SurrenderModel> l = jdbctemplate.query(
//
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='RE1 PENDING' ORDER BY days DESC",
//				new surrenderCaseRowMapper());

		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() OVER(ORDER BY \r\n" + "        CASE WHEN days > 15 THEN 1 \r\n"
						+ "            WHEN days = 15 THEN 2 \r\n" + "            WHEN days = 14 THEN 3 \r\n"
						+ "            WHEN days BETWEEN 11 AND 13 THEN 4 \r\n"
						+ "            WHEN days BETWEEN 8 AND 10 THEN 5 \r\n"
						+ "            WHEN days BETWEEN 5 AND 7 THEN 6 \r\n"
						+ "            WHEN days BETWEEN 3 AND 4 THEN 7 \r\n"
						+ "            WHEN days BETWEEN 0 AND 2 THEN 8 \r\n"
						+ "            ELSE 9  END, days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='RE1 PENDING' ORDER BY srno",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> DiscrepancyFile() {

		final String query = "select policyno,  [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, paymentMode from [payout].[dbo].tbl_surrender where Current_Status='Discrepancy Pool'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> searchCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='de_flag_Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchDiscCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='DiscrepancyY'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchDiscRemark(HttpSession s, String surrenderdropdown) {

		List<SurrenderModel> l = jdbctemplate.query(
//				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  Current_Status = ? and Mapp_Flag='DiscrepancyY'",
//				new surrenderCaseRowMapper(), surrenderdropdown);
				"select ROW_NUMBER() over(\r\n" + "           ORDER BY \r\n" + "               CASE \r\n"
						+ "                   WHEN days > 15 THEN 1\r\n"
						+ "                   WHEN days = 15 THEN 2\r\n"
						+ "                   WHEN days = 14 THEN 3\r\n"
						+ "                   WHEN days BETWEEN 11 AND 13 THEN 4\r\n"
						+ "                   WHEN days BETWEEN 8 AND 10 THEN 5\r\n"
						+ "                   WHEN days BETWEEN 5 AND 7 THEN 6\r\n"
						+ "                   WHEN days BETWEEN 3 AND 4 THEN 7\r\n"
						+ "                   WHEN days BETWEEN 0 AND 2 THEN 8\r\n" + "                   ELSE 9\r\n"
						+ "               END, \r\n" + "               days DESC\r\n"
						+ "           ) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender \r\n"
						+ "where  Current_Status = ? and Mapp_Flag='DiscrepancyY'  ORDER BY srno",
				new surrenderCaseRowMapper(), surrenderdropdown);
		return l;
	}

	@Override
	public List<SurrenderModel> searchAssignCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='AssigneeToMe'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchDCCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='de_flag_Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchMWPACase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and mwpA_flag='Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchReprocessCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by days DESC) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='Reverse_Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> assignToBranchfile() {
		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'J2','','' from [payout].[dbo].tbl_surrender Where Mapp_Flag='DiscrepancyY' and callsource='Branch'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<SurrenderModel> assignToSPC() {
		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'J2','','' from [payout].[dbo].tbl_surrender Where Mapp_Flag='DiscrepancyY' and callsource='SPC'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<SurrenderModel> assignToCSU() {
		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'J2','','' from [payout].[dbo].tbl_surrender Where Mapp_Flag='DiscrepancyY' and callsource in ('CSU', 'CSU-Corres', 'CSU-Fin Tran')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<SurrenderModel> MisPivot(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,ageing , count(*) as count from tbl_surrender where owner=?  group by owner, ageing order by owner, ageing",
				new surrenderCaseRowMapperMIS(), owner);
		return l;
	}

	public List<SurrenderModel> MisPivotDM(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,ageing , count(*) as count from tbl_surrender where owner=?  group by owner, ageing order by owner, ageing",
				new surrenderCaseRowMapperMIS(), owner);
		return l;
	}

	private static class surrenderCaseRowMapperMIS implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setOwner(rs.getString("owner"));
			surrender.setAgeing(rs.getString("ageing"));
			surrender.setCount(rs.getInt("count"));

			return surrender;
		}
	}

	@Override
	public List<SurrenderModel> MisPivotIp(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,ageing , count(*) as count from tbl_surrender where owner=?  group by owner, ageing order by owner, ageing",
				new surrenderCaseRowMapperMIS(), owner);
		return l;
	}

	@Override
	public List<SurrenderModel> MisPivotcl(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,ageing , count(*) as count from tbl_surrender where owner=?  group by owner, ageing order by owner, ageing",
				new surrenderCaseRowMapperMIS(), owner);
		return l;
	}

	@Override
	public List<SurrenderModel> MisPivotpd(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,ageing , count(*) as count from tbl_surrender where owner=?  group by owner, ageing order by owner, ageing",
				new surrenderCaseRowMapperMIS(), owner);
		return l;
	}

	@Override
	public List<SurrenderModel> MisPivotStatus(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,Final_remark, ageing, count(*) as count from tbl_surrender where owner=? group by owner, Final_remark, ageing order by owner, Final_remark",
				new surrenderCaseRowMapperMISStatus(), owner);
		return l;
	}

	@Override
	public List<SurrenderModel> MisPivotStatuspd(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,Final_remark, ageing, count(*) as count from tbl_surrender where owner=?  group by owner, Final_remark, ageing order by owner, Final_remark",
				new surrenderCaseRowMapperMISStatus(), owner);
		return l;
	}

	@Override
	public List<SurrenderModel> MisPivotStatuscl(String owner) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select owner,Final_remark, ageing, count(*) as count from tbl_surrender where owner=?  group by owner, Final_remark, ageing order by owner, Final_remark",
				new surrenderCaseRowMapperMISStatus(), owner);
		return l;
	}

	private static class surrenderCaseRowMapperMISStatus implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setOwner(rs.getString("owner"));
			surrender.setAgeing(rs.getString("ageing"));
			surrender.setCount(rs.getInt("count"));
			surrender.setFinalRemark(rs.getString("Final_remark"));

			return surrender;
		}
	}

//	@Override
//	public List<SurrenderModel> PivotTable() {
//		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'J2','','' from [payout].[dbo].tbl_surrender Where Mapp_Flag='DiscrepancyY' and callsource in ('CSU', 'CSU-Corres', 'CSU-Fin Tran')";
//
//		//System.out.println(" " + query);
//		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
//			@Override
//			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
//				while (rs.next()) {
//					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
//							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));
//
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	}

	@Override
	public List<SurrenderModel> SurrenderExport() {

//		jdbctemplate.update(
//				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");
//
//		jdbctemplate.update(
//				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");
//
//		jdbctemplate.update(
//				"update tbl_surrender set SPAARCREMARKS = assignmetRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");
//
//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET owner = 'IPRU' WHERE Current_Status in ('Allocation pending', 'Transaction not triggered', 'Assigned to CSU','Assigned to Branch','Assigned to SPC', 'Policy on Hold','Re-assigned by CSU without resolution','100% TOF Done' ,'Allocation Done - Transaction Not Triggered','Follow up with IPRU-Tof Case','Follow up with IPRU')");
//
////		jdbctemplate.update(
////				"UPDATE tbl_surrender SET owner = 'CALL CLOSED' WHERE Current_Status in ('100% TOF Done', 'Surrender Reinstatment Done')");
//
//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Reversed','Payment Disbursed','Hold Release','Assignement Resolved','Fresh Allocate', 'Payment Creation pending','Payment Process done-Disbursal Pending', 'Waiting for Rs.1 Authentication', 'OneRs Dicrepancy', 'Name Mismatch', 'Payment Process Done - Policy on Hold', 'Discrepancy Pool', '100% TOF Done', 'Surrender Reinstatment Done')");
//
//		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'Call Closed' WHERE Current_Status = 'Call Closed'");
//
//		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Discrepancy Pool')");
//
//		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'CAMS' WHERE Current_Status in ('Belong to CAMS')");
//
////		jdbctemplate.update(
////				"UPDATE tbl_surrender SET owner = 'IPRU' WHERE Current_Status in ('Assigned to CSU','Assigned to Branch','Assigned to SPC', 'Policy on Hold')");
//
////		jdbctemplate.update(
////				"UPDATE tbl_surrender SET owner = Vendor WHERE Current_Status in ('Discrepancy Pool', 'Payment Disbursed', 'Belong to CAMS', 'Payment Creation pending','Payment Process done-Disbursal Pending',  'Assignement Resolved', 'Fresh Allocate')");
//
//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

//		final String query = "select InwardDate, recvddatedateformat, subtype, callcategory, callid, policyno, Policy_status,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, owner, Current_Status,Final_remark,SPAARCREMARKS, PRN_NUMBER,paymentDate,paymentreason, Reversal_reason, assignmetRemark , assignMentDate, emailOutDate,ldr_date,TOF_Cases, tofPRN, OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype,Hold_till_date, holdcallid,holdsubtype_old, channel,clientChanges, nameCofirmation,Call_closed_reason from tbl_surrender";

		jdbctemplate.update(
				"update tbl_surrender set Remark='Policy Matured' , Current_Status='Policy Matured', Mapp_Flag='Matured' where Policy_status='MA' and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null)");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – NPS case' , Current_Status='Follow-up with IPRU – NPS case', Mapp_Flag='NPSCase' where ChequeType='NPS cases' and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null)");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – Annuity case' , Current_Status='Follow-up with IPRU – Annuity case', Mapp_Flag='Annuitycase' where prodcode in ('U94','U97','U96') and (Vendor not in ('CAMS','DATAMATICS','DIGI') or Vendor is null) and lpps_amount is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Assigned to CSU - Call Closure' where (utrn is not null and utrn != '0') and Vendor not in ('CAMS', 'DATAMATICS','DIGI') and lpps_amount is null");

		jdbctemplate.update(
				"update tbl_surrender set Remark='STP Case' , Current_Status='STP Case', Mapp_Flag='STP Case' where Vendor ='DIGI'");

		final String query = "select InwardDate, recvddatedateformat, recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, owner, Remark, PRN_NUMBER,paymentDate,paymentreason, assignmetRemark , Assignement_date, emailOutDate ,Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype_old, Hold_till_date, holdsubtype, holdcallid, channel,Call_closed_reason, '', '', ChequeType, '','', '', '', AssignToMeUpload, AssigntoMEDate from tbl_surrender ORDER BY TRY_CONVERT(DATE, recvddatedateformat, 101);";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderDiscExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Mapp_Flag='DiscrepancyY'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderBranchExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Current_Status ='Assigned to Branch'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderSPCExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Current_Status ='Assigned to SPC'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderCSUExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Current_Status ='Assigned to CSU'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderAssignmentExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Mapp_Flag='AssigneeToMe';";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderDCExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Mapp_Flag='de_flag_Y'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderMWPAExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where mwpA_flag='Y'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	@Override
	public List<SurrenderModel> SurrenderReverseExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		final String query = "select '', '', recvddatedateformat, subtype, callcategory, callid, policyno,  callsource, location1,state, applicationno, days, ageing, prodcode, lpps_amount, Vendor, '', Final_remark, PRN_NUMBER,paymentDate,paymentreason, '' , '', '',Issueauth,TOF_Cases, tofPRN, [assign name],  OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, Hold_till_date, Hold_Status, holdcallid, channel,'', '', '', '', '','', '', AssignToMeUpload,'' from tbl_surrender where Mapp_Flag='Reverse_Y'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getDouble(15), rs.getString(16), rs.getString(17), rs.getString(18),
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

	///////////////////////////// Saved Reserved pool

	@Override
	public String updateReservedpool(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Reserved_Y', Current_Status='Reserved Pool' where  policyno=?",
				surrender.getPolicyno());

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='N', Current_Status='Reserved Pool', Mapp_Flag='Reserved_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=?, ReservedPool=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getReservedPool(), surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set reserved_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updateOneRupeeReservedpool(SurrenderModel surrender, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting for Rs.1 Authentication', Mapp_Flag='Re1_flag_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());

		jdbctemplate.update("update tbl_surrender set reserved_user = ? where policyno = ?", username,
				surrender.getPolicyno());

		return sql;
	}

	/////////////////////////// Saved Reserved pool

	@Override
	public String saveReservedDiscpool(SurrenderDiscModel discrepancy, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

		jdbctemplate.update("update tbl_surrender set reserved_user = ? where policyno = ?", username,
				discrepancy.getPolicyno());

		return null;
	}

	@Override
	public String updateOneRupeetotReversepool(SurrenderModel surrender, HttpSession s) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
				surrender.getPolicyno());
		return sql;
	}

	@Override
	public String savetotReverseDiscpool(SurrenderDiscModel discrepancy, HttpSession s) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag(), discrepancy.getPolicyno());

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_discrepancyCases_surrender]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)",
				discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag());

		return null;
	}

	@Override
	public List<SurrenderModel> SUBulkCallCloseExport(String startdate, String enddate) {

//		final String query = "SELECT callid, CASE WHEN Current_Status = 'Payment Disbursed'  \r\n"
//				+ "				THEN CONCAT('Payment processed with PRN ', + PRN_NUMBER + ' through ' + paymentreason) END AS CloseDesc,  \r\n"
//				+ "				CASE WHEN Remark = 'Payment Disbursed' THEN 'Query Processed' END AS ClosureType, \r\n"
//				+ "				CASE WHEN days > '10' THEN 'Delay in Assignment closure' else '' END AS DefectReason\r\n"
//				+ "				FROM tbl_surrender WHERE Mapp_Flag='Processed' and Current_Status='Payment Disbursed' AND (PRN_NUMBER != '' or PRN_NUMBER is not null)";

		final String query = "SELECT callid, CASE \r\n"
				+ "        WHEN Current_Status = 'Payment Disbursed' THEN CONCAT('Payment processed with PRN - ', \r\n"
				+ "		PRN_NUMBER,' ', ' through & same has been successfully processed ', ' ', Disbursal_date) END AS CloseDesc, \r\n"
				+ "    CASE WHEN Remark = 'Payment Disbursed' THEN 'Query Processed' END AS ClosureType, \r\n"
				+ "    CASE WHEN days > 10 THEN 'Delay in Assignment closure' ELSE '' END AS DefectReason\r\n"
				+ "FROM tbl_surrender WHERE Mapp_Flag = 'Processed' AND Current_Status = 'Payment Disbursed' AND (PRN_NUMBER != '' OR PRN_NUMBER IS NOT NULL);\r\n"
				+ "";

//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET call_CloseDate = CONVERT(varchar, GETDATE(), 127), Mapp_Flag='Call Closed' WHERE call_CloseDate IS NULL   AND Mapp_Flag = 'Processed'   AND Current_Status = 'Payment Disbursed'   AND PRN_NUMBER != ''");

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> SurrenderTransactionExport() {

		final String query = "select recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, days, ageing, Current_Status from tbl_surrender where Current_Status='Transaction not triggered'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> SurrenderPolicyHoldExport() {

		final String query = "select recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, days, ageing, Vendor, Current_Status, holdsubtype, holdcallid from tbl_surrender where holdflag='Y' and Current_Status not in ('Belong to CAMS','Belong to DATAMATICS')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> SurrenderOneRsDiscExport() {

		final String query = "SELECT FORMAT(GETDATE(), 'dd-MM-yyyy') AS todaydate, callid, policyno, [customer fullname], One_Remark, OneRsRemarkFinal, one_rsName,'', '', \r\n"
				+ "BANK_ACCOUNT_NO, BankName, '', callsource, channel FROM tbl_surrender\r\n"
				+ "where ( OneRsRemarkFinal not in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and OneRsRemarkFinal is not null)\r\n"
				+ "and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')\r\n" + "";

		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<SurrenderModel> fetchTOTReversePolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='Reverse_Y' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> searchoneCase(String policyno, HttpSession s) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,Current_Status,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='RE1 PENDING'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<String> exportOneRs(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('Re 1 Authentication')",
				String.class);
	}

	@Override
	public SurrenderModel getIFSC(String ifscCode) {

		SurrenderModel i = jdbctemplate.queryForObject("select [nmCode] from [payout].[dbo].[tbl_nm] where [ifsc] = ?",
				new ifsc(), ifscCode);

		return i;
	}

	private static class ifsc implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setNmcode(rs.getString("nmcode"));
//			surrender.setBankName(rs.getString("bankName"));
			return surrender;
		}

	}

	@Override
	public List<String> exportHold(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Hold'", String.class);
	}

	@Override
	public List<SurrenderModel> searchHoldRemark(HttpSession s, String surrenderdropdown) {

		List<SurrenderModel> l = jdbctemplate.query("select ROW_NUMBER() over(\r\n" + "           ORDER BY \r\n"
				+ "               CASE \r\n" + "                   WHEN days > 15 THEN 1\r\n"
				+ "                   WHEN days = 15 THEN 2\r\n" + "                   WHEN days = 14 THEN 3\r\n"
				+ "                   WHEN days BETWEEN 11 AND 13 THEN 4\r\n"
				+ "                   WHEN days BETWEEN 8 AND 10 THEN 5\r\n"
				+ "                   WHEN days BETWEEN 5 AND 7 THEN 6\r\n"
				+ "                   WHEN days BETWEEN 3 AND 4 THEN 7\r\n"
				+ "                   WHEN days BETWEEN 0 AND 2 THEN 8\r\n" + "                   ELSE 9\r\n"
				+ "               END, \r\n" + "               days DESC\r\n"
				+ "           ) as srno,policyno,callid,Hold_Status,holdsubtype,ageing from [payout].[dbo].tbl_surrender \r\n"
				+ "where  Hold_Status = ?  ORDER BY srno", new surrenderCaseRowMapperHold(), surrenderdropdown);
		return l;
	}

	private static class surrenderCaseRowMapperHold implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel surrender = new SurrenderModel();
			surrender.setSrno(rs.getString("srno"));
			surrender.setPolicyno(rs.getString("policyno"));
			surrender.setCallid(rs.getString("callid"));
			surrender.setCurrentStatus(rs.getString("Hold_Status"));
			surrender.setSubtype(rs.getString("holdsubtype"));
			surrender.setAgeing(rs.getString("ageing"));

			return surrender;
		}
	}

	@Override
	public List<SurrenderModel> submitManualRemark(HttpSession s, String policyNo, String callId, String remarkManual) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("update tbl_surrender set AutomationRemark = Remark where policyno= ? and callid =?",
				policyNo, callId);

		String sql = "update tbl_surrender set Remark = ? , RemarkChangeUSer = ?,  Current_Status = ? where policyno= ? and callid =?";
		jdbctemplate.update(sql, remarkManual, username, remarkManual, policyNo, callId);

		return null;
	}

}
