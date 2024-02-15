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

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.FreelookModel;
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
				"select [FileName] from [payout].[dbo].[Surrender_FileName] where flag = 'Y' and FileName in ('Cordys Case Status Report','Cordys Case Status Report PRN','Payout_Contract_Level_Prompt')",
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
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y' and FileName in ('Discrepancy Pool')",
				String.class);
	}

	@Override
	public List<String> exportAssignment(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('Assignment Resolved')",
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

	@Override
	public String updateReserved(SurrenderModel surrender) {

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
	public String updateOneRupee(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting For 1rs Output', Mapp_Flag='Re1_flag_Y', "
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
	public String saveDis(SurrenderDiscModel discrepancy) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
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

	@Override
	public String updateReservedDisc(SurrenderModel surrender) {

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
	public String updateOneRupeeDisc(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting For 1rs Output', Mapp_Flag='Re1_flag_Y', "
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
	public String saveDisDisc(SurrenderDiscModel discrepancy) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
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

	@Override
	public String updateOneRupeeResolve(SurrenderModel surrender) {

//		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting For 1rs Output', Mapp_Flag='Re1_flag_Y', "
//				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
//				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=?, nro_Amount=?, nre_Amount=? where policyno=?";
//		jdbctemplate.update(sql, surrender.getNrenroind(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
//				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
//				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
//				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
//				surrender.getBankname(), surrender.getNmcode(), surrender.getNroAmount(), surrender.getNroAmount(),
//				surrender.getPolicyno());
//		return sql;

		String sql = "update [payout].[dbo].[tbl_surrender] set Mapp_Flag='AssigneeToMe', Current_Status='Assignement Resolved' ,StandardRemark=? where policyno=?";
		jdbctemplate.update(sql, surrender.getStandardremark(), surrender.getPolicyno());

		return sql;
	}

	@Override
	public String updateHoldStatus(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Policy on Hold' , Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' ,StandardRemark=? where policyno=?";
		jdbctemplate.update(sql, surrender.getStandardremark(), surrender.getPolicyno());
		return sql;
	}

	@Override
	public String saveDisResolved(SurrenderDiscModel discrepancy) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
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

	@Override
	public String updateHoldStatusmwpa(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Policy on Hold' , Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' , mwpa_Name = ?, "
				+ "mwpa_client_ID =? , lpps_amount =?, clientID = ?, "
				+ "BANK_ACCOUNT_NO=?, IFSC_CODE=?, nmcode =?, paymentMode=?, mwpA_flag='N' where policyno=?";
		jdbctemplate.update(sql, surrender.getMwpaName(), surrender.getMwpaclientID(), surrender.getLpps_amount(),
				surrender.getClientID(), surrender.getAccountNumber(), surrender.getIfsc(), surrender.getNmcode(),
				surrender.getPaymentMode(), surrender.getPolicyno());

//		jdbctemplate.update("update tbl_surrender set mwpA_flag='N' where policyno =?", );

		return sql;
	}

	@Override
	public String updatemwpaResolve(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending' , Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' , "
				+ "mwpa_Name = ?, mwpa_client_ID =? , lpps_amount =?, clientID = ?, "
				+ "BANK_ACCOUNT_NO=?, IFSC_CODE=?, nmcode =?, paymentMode=?, mwpA_flag='N' where policyno=?";
		jdbctemplate.update(sql, surrender.getMwpaName(), surrender.getMwpaclientID(), surrender.getLpps_amount(),
				surrender.getClientID(), surrender.getAccountNumber(), surrender.getIfsc(), surrender.getNmcode(),
				surrender.getPaymentMode(), surrender.getPolicyno());
		return sql;
	}

	@Override
	public String updateonersSplit(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag_NRO='Y', Current_Status_NRO='Waiting For 1rs Output', Mapp_Flag_NRO='Re1_flag_Y', "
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

		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'PDR','','' from [payout].[dbo].[tbl_surrender] where  Current_Status in  ('DISCREPANCY POOL' , 'REVERSED')";

		System.out.println(" " + query);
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
				+ "FROM tbl_surrender WHERE   Current_Status in  ('DISCREPANCY POOL' , 'REVERSED') ";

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

		System.out.println(" " + query);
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
				"Update [dbo].cncfile  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat, 105), 'dd-MM-yyyy') from [dbo].cncfile");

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
				+ "    AND [subtype] IN ('Surrender', 'Partial Withdrawal') \r\n"
				+ "    AND [owner] = 'Finops - Payouts' \r\n" + "    AND NOT EXISTS (\r\n" + "        SELECT 1 \r\n"
				+ "    FROM [payout].[dbo].[tbl_surrender] s WHERE s.[callid] = c.[callid])");

		jdbctemplate.update(
				"update a set a.prodcode=b.prodcode from tbl_surrender a, cncfile b where a.callid=b.callid and a.policyno=b.policyno and a.prodcode is null");

		jdbctemplate.update("delete from tbl_surrender where prodcode like '%G%'");

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  tbl_surrender) UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from tbl_surrender where countif!='1'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending' where Mapp_Flag is null");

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
						+ "	where a.callid=b.CALL_ID  and a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"update a set  a.[CordysVendor]=b.[VENDOR], a.Vendor=b.VENDOR from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID  ");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone' , a.Remark='Payment Process done-Disbursal Pending' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%DONE%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");
		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending' , Mapp_Flag='Payment_Y' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%FAILED%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");
		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', a.Remark='Payment Creation pending' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%Case on Hold, Cannot generate PRN%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");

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
						+ "from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') ");

//		jdbctemplate.update(
//				"update a set a.Current_Status='Policy on Hold', Mapp_Flag='Hold_Y', a.Remark='Policy on Hold'  from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%Case on Hold, Cannot generate PRN%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");

		jdbctemplate.update(
				"update tbl_Surrender set Current_Status='Waiting For 1rs Output', Mapp_Flag='RE1 PENDING', Remark='Waiting For 1rs Output' where  (BANK_ACCOUNT_NO is not null and BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO !='0') and (SPAARCREMARKS is null or SPAARCREMARKS ='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='DE POOL' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY' and PAYOUTAMOUNT is not null ");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y'  where PRN_NUMBER  !='' and PRN_NUMBER is not null and CordysStatus like '%FAILED%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus like '%Failed%' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus = 'CLIENT MANDATE CREATION DONE' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal' where CordysStatus like '%DONE%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename from tbl_surrender a, [dbo].[payout contract level BO_Surrender] b where a.policyno=b.contractno");

		//////////////////////////////////////////////////// Cordys
		//////////////////////////////////////////////////// PRN/
		//////////////////////////////////////////////////// MAPP//////////////////////////////

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ " a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date], \r\n"
						+ " a.[upl_name]=b.[upl_name], a.Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ " from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID "
						+ "and a.Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC')");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "  a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.Vendor=b.VENDOR\r\n"
						+ " from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID   and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') \r\n"
						+ "\r\n" + "");

		jdbctemplate.update(
				"update a set a.[CordysVendor]=b.[VENDOR],  a.Vendor=b.VENDOR  from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID ");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Transaction not triggered' , Current_Status='Transaction not triggered', Mapp_Flag='Transaction not triggered' where lpps_amount is null and (PRN_NUMBER is null or PRN_NUMBER='' ) and Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', Remark='Payment Creation pending' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus like '%FAILED%' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='Case on Hold, Cannot generate PRN' and Current_Status not in ('Belong to CAMS')");

//		jdbctemplate.update(
//				"update tbl_surrender set Current_Status='Policy on Hold', Mapp_Flag='Hold_Y', Remark='Policy on Hold' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='Case on Hold, Cannot generate PRN' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='CLIENT MANDATE CREATION DONE' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='Pending' where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO MANAGER') and Mapp_Flag='Cordys_PRN_Y' and Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC') and InwardDate is null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO MANAGER') and Mapp_Flag='Cordys_PRN_Y' and Current_Status not in ('Belong to CAMS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='Cordys_PRN_Y'  and InwardDate is null");

		///////////////////////////////////////////// TOT Electronic
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"with cte as( select * from tbl_TotElectronic  t1 where t1.PRN = (select max(PRN) from tbl_TotElectronic t2 \r\n"
						+ "				where t2.ContractNo = t1.ContractNo) )update cte set flag='Y'");

		jdbctemplate.update(
				"update a set a.PRN_NUMBER=b.PRN from tbl_surrender a, tbl_TotElectronic b where a.policyno=b.ContractNo and b.flag='Y' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DisbursalDate, a.paymentDate=b.AuthDate, a.paymentreason=b.PaymentReason , a.Final_decision=b.StatusDecision from tbl_surrender a, tbl_TotElectronic b where a.PRN_NUMBER=b.PRN and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Disbursal_date not in ('PENDING','Hold','PRN REVERSED') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Disbursal_date in ('PENDING') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='PaymentDone', Current_Status='Payment Process done-Disbursal Pending', Remark='Payment Process done-Disbursal Pending' where Disbursal_date in ('PENDING') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Disbursal_date in ('Hold') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending' , Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Disbursal_date in ('Hold') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

//		jdbctemplate.update("");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y',Remark ='Reversed' where Disbursal_date='PRN REVERSED' and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending', 'Waiting For 1rs Output')");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.StatusDecision from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date='PRN REVERSED' and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.policyno=b.ContractNo");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_totcheque");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_surrender where paymentDate is not null and paymentDate !='-'");

		///////////////////////////////////////////// TOT Cheque
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"UPDATE a SET a.PRN_NUMBER = b.PRNNo, a.paymentDate = b.AuthDate FROM [dbo].tbl_surrender a JOIN [dbo].tbl_totcheque b ON a.policyno = b.contractNo and	(convert(date, REPLACE(a.paymentDate,'-',''),106) <= convert(date, REPLACE(b.AuthDate,'-',''),106) OR a.paymentDate is NULL) and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DispatchDate, a.Final_decision = b.FinalDecision from tbl_surrender a, tbl_totcheque b  where a.PRN_NUMBER=b.PRNNo and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Disbursal_date not in ('PENDING','Hold','PRN REVERSED', 'Reversed') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y' where Disbursal_date='Reversed' and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed')");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.Final_Decision from tbl_surrender a, Cheque_TOT b where a.Disbursal_date='Reversed' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.policyno=b.Contract_No");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MM-yyyy') from [dbo].tbl_totcheque");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MM-yyyy') from [dbo].tbl_surrender where paymentDate !='-'");

//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Transaction not triggered' , Current_Status='Transaction not triggered', Mapp_Flag='Transaction not triggered' where lpps_amount is null and (PRN_NUMBER is null or PRN_NUMBER='') and Current_Status not in ('Belong to CAMS')");

		/////////////////////////////////////////////////////////// Hold File
		/////////////////////////////////////////////////////////// mapp/////////////////////

//		jdbctemplate.update(
//				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership, a.Remark='Policy on Hold' , a.Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' from  tbl_surrender a, holdfile b where a.policyno = b.[contract no] and Current_Status not in ('Belong to CAMS', 'Assigned to CSU', 'Assigned to SPC', 'Assigned to Branch', 'Assignement Resolved','Call Closed','Name Mismatch', 'OneRs Dicrepancy','Allocation Pending', 'Transaction not triggered', 'Payment Disbursed', 'Re-assigned by CSU without resolution', 'Payment Process done-Disbursal Pending')");
//
//		jdbctemplate.update(
//				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership from  tbl_surrender a, holdfile b where a.policyno = b.[contract no] and Current_Status not in ('Belong to CAMS')");
//
//		// jdbctemplate.update(
////				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership, a.Remark='Policy on Hold' , a.Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' from  tbl_surrender a, holdfile b where a.policyno = b.[contract no] and Current_Status not in ('Belong to CAMS')");
//
////		jdbctemplate.update(
////				"update tbl_surrender set Remark='Policy on Hold' , Current_Status='Policy on Hold' where holdReason != null");
//
//		jdbctemplate.update(
//				"update a  set a.holdcallid=null , a.holdsubtype=null, a.holdowner= null, a.holdReason =null,  a.holdflag= null, Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release' from tbl_surrender a , holdfile b where a.policyno not in (select [contract no] from holdfile) and a.holdsubtype is not null and a.Current_Status not in ('Belong to CAMS', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Payment Disbursed')");
//
////		jdbctemplate.update(
////				"update tbl_surrender set Remark='Policy on Hold' , Current_Status='Policy on Hold' where holdReason != null");
//
//		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET holdsubtype = \r\n" + "    CASE \r\n"
//				+ "        WHEN holdsubtype = 'Bank Recon' THEN 'DOR Hold'\r\n"
//				+ "        WHEN holdsubtype = 'SPC' THEN 'SPC Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Legal' THEN 'Legal Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Payout' THEN 'Surrender reinstatement Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Branch' THEN 'Branch Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Business Solution Group SC' THEN 'Business Solution Group SC Hold'\r\n"
//				+ "        WHEN holdsubtype = 'SERVICE SC' THEN 'Service SC Hold' -- Corrected here\r\n"
//				+ "        WHEN holdsubtype = 'CUSTOMER SERVICE & OPS SC' THEN 'CUSTOMER SERVICE & OPS SC Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Legal Team' THEN 'Legal Team Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Retention' THEN 'Retention Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Cops NB' THEN 'Client Merger Hold'\r\n"
//				+ "        WHEN holdsubtype = 'OMBUDSMAN' THEN 'OMBUDSMAN'\r\n"
//				+ "        WHEN holdsubtype = 'Shared Services' THEN 'Shared Services Hold'\r\n"
//				+ "        WHEN holdsubtype = 'Audit' THEN 'Audit Hold'\r\n"
//				+ "		WHEN holdsubtype = 'MMT' THEN 'MMT Hold'\r\n" + "		    END;");

		jdbctemplate.update("UPDATE tbl_surrender SET ToDaysDate = FORMAT(GETDATE(), 'dd-MMM-yyyy')");

		jdbctemplate.update(
				"update tbl_surrender  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat,105),'dd-MMM-yyyy') from tbl_surrender");

		jdbctemplate.update("update tbl_surrender set days =null, ageing=null");

		jdbctemplate.update(
				"update tbl_surrender set Days= (SELECT DATEDIFF(DAY, TRY_CONVERT(date, ISNULL(recvddatedateformat, '1900-01-01'), 106), ToDaysDate))");

		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET ageing = \r\n" + "    CASE \r\n"
				+ "        WHEN days IN ('0','1','2') THEN '0-2 Days'\r\n"
				+ "        WHEN days IN ('3','4') THEN '3-4 Days'\r\n"
				+ "	  WHEN days IN ('5','6','7') THEN '5-7 Days'\r\n"
				+ "        WHEN days IN ('8','9','10') THEN '8-10 Days'\r\n"
				+ "        WHEN days IN ('11','12','13') THEN '11-13 Days'\r\n"
				+ "        WHEN days IN ('14') THEN '14 Days'\r\n" + "        WHEN days IN ('15') THEN '15 Days'\r\n"
				+ "        WHEN days not in ('0','1','3','4','5','6','7','8','9','10','11','12','13','14','15')THEN '>15 Days'\r\n"
				+ "    END");

//		jdbctemplate.update(
//				"update a  set Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release' from tbl_surrender a , holdfile b where a.policyno=b.[contract no] and a.holdsubtype ='Retention Hold' and a.Current_Status='Policy on Hold' and a.days not in ('0','1') and a.OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh')");

		jdbctemplate.update("update tbl_surrender set paymentreason='SU' where  subtype='Surrender'");

		jdbctemplate.update("update tbl_surrender set paymentreason='PW' where subtype='Partial Withdrawal'");

//		jdbctemplate
//				.update("update a set a.channel='IBank'  from tbl_surrender a, IBankCNC b where a. callid=b.Callid");
//
//		jdbctemplate.update("update tbl_surrender set channel='Non-IBank' where channel is null");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status !='Allocation Pending' ");

//		jdbctemplate.update(
//				"update tbl_surrender set Remark='Transaction not triggered' , Current_Status='Transaction not triggered' where lpps_amount is null");

		jdbctemplate.update(
				"update tbl_surrender set tbl_surrender.Current_Status='Call Closed', tbl_surrender.Remark='Call Closed', tbl_surrender.Mapp_Flag='Call Closed' where tbl_surrender.callid not in (select callid from cncfile)");

		jdbctemplate.update(
				"insert into [tbl_surrender_CallClose] Select * from tbl_surrender where Current_Status='Call Closed'");

		jdbctemplate.update("delete from tbl_surrender where Current_Status='Call Closed' and Mapp_Flag='Call Closed'");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		return false;
	}

	@Override
	public boolean DelayexeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
//
		jdbctemplate.update(
				"Update [dbo].cncfile  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat, 105), 'dd-MM-yyyy') from [dbo].cncfile");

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
				+ "    AND [subtype] IN ('Surrender', 'Partial Withdrawal') \r\n"
				+ "    AND [owner] = 'Finops - Payouts' \r\n" + "    AND NOT EXISTS (\r\n" + "        SELECT 1 \r\n"
				+ "    FROM [payout].[dbo].[tbl_surrender] s WHERE s.[callid] = c.[callid])");

		jdbctemplate.update(
				"update a set a.prodcode=b.prodcode from tbl_surrender a, cncfile b where a.callid=b.callid and a.policyno=b.policyno and a.prodcode is null");

		jdbctemplate.update("delete from tbl_surrender where prodcode like '%G%'");

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  tbl_surrender) UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from tbl_surrender where countif!='1'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending' where Mapp_Flag is null");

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
						+ "	where a.callid=b.CALL_ID  and a.Mapp_Flag='Pending'");

		jdbctemplate.update(
				"update a set  a.[CordysVendor]=b.[VENDOR], a.Vendor=b.VENDOR from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID  ");

		jdbctemplate.update(
				"update a set a.Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone' , a.Remark='Payment Process done-Disbursal Pending' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%DONE%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");
		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending' , Mapp_Flag='Payment_Y' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%FAILED%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");
		jdbctemplate.update(
				"update a set a.Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', a.Remark='Payment Creation pending' from tbl_surrender a, Cordys_Status_Allocation_PRN_Surrender b where b.STATUS like '%Case on Hold, Cannot generate PRN%' and Mapp_Flag !='Pending' and a.callid=b.CALL_ID");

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
						+ "from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b where a.callid=b.CALL_ID and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') ");

		jdbctemplate.update(
				"update tbl_Surrender set Current_Status='Waiting For 1rs Output', Mapp_Flag='RE1 PENDING', Remark='Waiting For 1rs Output' where  (BANK_ACCOUNT_NO is not null and BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO !='0') and (SPAARCREMARKS is null or SPAARCREMARKS ='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y', Current_Status='DE POOL' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY' and PAYOUTAMOUNT is not null ");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y'  where PRN_NUMBER  !='' and PRN_NUMBER is not null and CordysStatus like '%FAILED%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus like '%Failed%' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending', Mapp_Flag='Payment_Y' where CordysStatus = 'CLIENT MANDATE CREATION DONE' and PRN_NUMBER is not null and PRN_NUMBER !='' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal' where CordysStatus like '%DONE%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.[assign id]=b.assigneeid, a.[assign name]=b.assigneename from tbl_surrender a, [dbo].[payout contract level BO_Surrender] b where a.policyno=b.contractno");

		//////////////////////////////////////////////////// Cordys
		//////////////////////////////////////////////////// PRN/
		//////////////////////////////////////////////////// MAPP//////////////////////////////

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ " a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[upl_date]=b.[upl_date], \r\n"
						+ " a.[upl_name]=b.[upl_name], a.Mapp_Flag='Cordys_PRN_Y' \r\n"
						+ " from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID "
						+ "and a.Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC')");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "  a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER],  \r\n"
						+ " a.[SPAARCSTATUS]=b.[SPAARC_STATUS],a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], \r\n"
						+ " a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS],  \r\n"
						+ " a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.Vendor=b.VENDOR\r\n"
						+ " from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID   and a.Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed') \r\n"
						+ "\r\n" + "");

		jdbctemplate.update(
				"update a set a.[CordysVendor]=b.[VENDOR],  a.Vendor=b.VENDOR  from [payout].[dbo].tbl_surrender  a,[payout].[dbo].Cordys_Status_Allocation_PRN_Surrender b where a.callid=b.CALL_ID ");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', Remark='Payment Creation pending' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus like '%FAILED%' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='Case on Hold, Cannot generate PRN' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y' where Mapp_Flag='Cordys_PRN_Y'  and CordysStatus ='CLIENT MANDATE CREATION DONE' and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate', Mapp_Flag='Pending' where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO MANAGER') and Mapp_Flag='Cordys_PRN_Y' and Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC') and InwardDate is null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where CordysStatus in ('ASSIGN TO ENTRY1','ASSIGN TO ENTRY2','ASSIGN TO MANAGER') and Mapp_Flag='Cordys_PRN_Y' and Current_Status not in ('Belong to CAMS') and (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='Cordys_PRN_Y'  and InwardDate is null");

		///////////////////////////////////////////// TOT Electronic
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"with cte as( select * from tbl_TotElectronic  t1 where t1.PRN = (select max(PRN) from tbl_TotElectronic t2 \r\n"
						+ "				where t2.ContractNo = t1.ContractNo) )update cte set flag='Y'");

		jdbctemplate.update(
				"update a set a.PRN_NUMBER=b.PRN from tbl_surrender a, tbl_TotElectronic b where a.policyno=b.ContractNo and b.flag='Y' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DisbursalDate, a.paymentDate=b.AuthDate, a.paymentreason=b.PaymentReason , a.Final_decision=b.StatusDecision from tbl_surrender a, tbl_TotElectronic b where a.PRN_NUMBER=b.PRN and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Disbursal_date not in ('PENDING','Hold','PRN REVERSED') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Disbursal_date in ('PENDING') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='PaymentDone', Current_Status='Payment Process done-Disbursal Pending', Remark='Payment Process done-Disbursal Pending' where Disbursal_date in ('PENDING') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Disbursal_date in ('Hold') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending' , Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Disbursal_date in ('Hold') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

//		jdbctemplate.update("");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y',Remark ='Reversed' where Disbursal_date='PRN REVERSED' and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Payment Creation pending', 'Waiting For 1rs Output')");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.StatusDecision from tbl_surrender a, tbl_TotElectronic b where a.Disbursal_date='PRN REVERSED' and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.policyno=b.ContractNo");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_totcheque");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MMM-yyyy') from [dbo].tbl_surrender where paymentDate is not null and paymentDate !='-'");

		///////////////////////////////////////////// TOT Cheque
		///////////////////////////////////////////// Mapp/////////////////////////////////

		jdbctemplate.update(
				"UPDATE a SET a.PRN_NUMBER = b.PRNNo, a.paymentDate = b.AuthDate FROM [dbo].tbl_surrender a JOIN [dbo].tbl_totcheque b ON a.policyno = b.contractNo and	(convert(date, REPLACE(a.paymentDate,'-',''),106) <= convert(date, REPLACE(b.AuthDate,'-',''),106) OR a.paymentDate is NULL) and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update a set a.Disbursal_date=b.DispatchDate, a.Final_decision = b.FinalDecision from tbl_surrender a, tbl_totcheque b  where a.PRN_NUMBER=b.PRNNo and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.PaymentReason in ('SU','PW','RP_SU','RP_PW')");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Disbursal_date not in ('PENDING','Hold','PRN REVERSED', 'Reversed') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y' where Disbursal_date='Reversed' and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed')");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.Final_Decision from tbl_surrender a, Cheque_TOT b where a.Disbursal_date='Reversed' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and a.policyno=b.Contract_No");

		jdbctemplate.update(
				"Update [dbo].tbl_totcheque  set AuthDate = FORMAT(CONVERT(date,AuthDate, 105), 'dd-MM-yyyy') from [dbo].tbl_totcheque");

		jdbctemplate.update(
				"Update [dbo].tbl_surrender  set paymentDate = FORMAT(CONVERT(date,paymentDate, 105), 'dd-MM-yyyy') from [dbo].tbl_surrender where paymentDate !='-'");

		//////////////////////////// Disbusal Spool Mapping///////////////////////

		jdbctemplate.update(
				"update a set a.PRN_NUMBER=b.REQNNO from tbl_surrender a, SurrenderDisbursalSpool b where a.policyno=b.CHDRNUM and b.flag='Y' and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update a set a.paymentDate=b.AUTHDATE, a.Final_decision=b.DISBURSAL_FINAL_STATUS, a.paymentreason=b.PYMTSURC from tbl_surrender a, SurrenderDisbursalSpool b where a.PRN_NUMBER=b.REQNNO and a.Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and b.flag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Processed', Current_Status='Payment Disbursed', Remark='Payment Disbursed' where Final_decision in ('DISBURSED') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Final_decision in ('DISBURSAL_ELIGIBLE','CONFIRMATION','AUTO_SAMPLING_FAILED', 'MANUAL_CONFIRMATION') and Current_Status not in ('Belong to CAMS', 'Allocation pending', 'Transaction not triggered', 'Call Closed', 'Payment Disbursed', 'Transaction not triggered')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Payment Process done-Disbursal Pending', Mapp_Flag='PaymentDone', Remark='Payment Process done-Disbursal Pending' where Final_decision in ('HOLD') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag is null");

		jdbctemplate.update(
				"update tbl_surrender set Mapp_Flag='Hold_Y', Current_Status='Policy on Hold', Remark='Policy on Hold' where Final_decision in ('HOLD') and Current_Status not in ('Belong to CAMS','Transaction not triggered', 'Allocation Pending') and holdflag='Y'");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Reversed' , Mapp_Flag='Reverse_Y',Remark='Reversed' where Final_decision in ('REVERSED','REVERSAL_FAILED','REVERSAL', 'Cordys Reversed') and Current_Status in ('Payment Process done-Disbursal Pending', 'Payment Disbursed', 'Waiting For 1rs Output', 'Payment Creation pending')");

		jdbctemplate.update(
				"update a set a.Reversal_reason=b.SAMPLING_REMARK from tbl_surrender a, SurrenderDisbursalSpool b where a.PRN_NUMBER=b.REQNNO and Current_Status='Reversed'");

		///////////////////////////////////// LPPS///////////////////////////////////////

		jdbctemplate.update(
				"update tbl_surrender set Remark='Transaction not triggered' , Current_Status='Transaction not triggered', Mapp_Flag='Transaction not triggered' where lpps_amount is null and (PRN_NUMBER is null or PRN_NUMBER='' ) and Current_Status not in ('Belong to CAMS', 'Payment Disbursed', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC', 'Re-assigned by CSU without resolution', 'Waiting For 1rs Output')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Allocation Pending' , Mapp_Flag='Pending', Remark='Allocation Pending' where Current_Status='Transaction not triggered' and lpps_amount is not null and (Vendor is null  or Vendor = '-')");

		jdbctemplate.update(
				"update tbl_surrender set Current_Status='Fresh Allocate' , Mapp_Flag='Pending', Remark='Fresh Allocate' where Current_Status='Transaction not triggered' and lpps_amount is not null and (Vendor is not null  or Vendor != '-') and InwardDate is not null");

		jdbctemplate.update(
				"	update tbl_surrender set Current_Status='Payment Creation pending', Mapp_Flag='Payment_Y', Remark='Payment Creation pending' WHERE Current_Status = 'Transaction not triggered' AND (CordysStatus LIKE '%Case on Hold, Cannot generate PRN%'  OR CordysStatus LIKE '%Failed%') AND holdflag = 'Y'");

		/////////////////////////////////////////////////////////// Hold File
		/////////////////////////////////////////////////////////// mapp/////////////////////

		jdbctemplate.update(
				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership, a.Remark='Policy on Hold' , a.Current_Status='Policy on Hold', Mapp_Flag='Hold_Y' from  tbl_surrender a, holdfile b where a.policyno = b.[contract no] and Current_Status not in ('Belong to CAMS', 'Assigned to CSU', 'Assigned to SPC', 'Assigned to Branch', 'Assignement Resolved','Call Closed','Name Mismatch', 'OneRs Dicrepancy','Allocation Pending', 'Transaction not triggered', 'Payment Disbursed', 'Re-assigned by CSU without resolution', 'Payment Process done-Disbursal Pending')");

		jdbctemplate.update(
				"update a set a.holdcallid=b.[call id], a.holdsubtype=b.department, a.holdReason=b.subtype, a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership from  tbl_surrender a, holdfile b where a.policyno = b.[contract no] and Current_Status not in ('Belong to CAMS')");

		jdbctemplate.update(
				"update a  set a.holdcallid=null , a.holdsubtype=null, a.holdowner= null, a.holdReason =null,  a.holdflag= null, Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release' from tbl_surrender a , holdfile b where a.policyno not in (select [contract no] from holdfile) and a.holdsubtype is not null and a.Current_Status not in ('Belong to CAMS', 'Payment Process done-Disbursal Pending', 'Payment Creation pending', 'Payment Disbursed')");

		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET holdsubtype = \r\n" + "    CASE \r\n"
				+ "        WHEN holdsubtype = 'Bank Recon' THEN 'DOR Hold'\r\n"
				+ "        WHEN holdsubtype = 'SPC' THEN 'SPC Hold'\r\n"
				+ "        WHEN holdsubtype = 'Legal' THEN 'Legal Hold'\r\n"
				+ "        WHEN holdsubtype = 'Payout' THEN 'Surrender reinstatement Hold'\r\n"
				+ "        WHEN holdsubtype = 'Branch' THEN 'Branch Hold'\r\n"
				+ "        WHEN holdsubtype = 'Business Solution Group SC' THEN 'Business Solution Group SC Hold'\r\n"
				+ "        WHEN holdsubtype = 'SERVICE SC' THEN 'Service SC Hold' -- Corrected here\r\n"
				+ "        WHEN holdsubtype = 'CUSTOMER SERVICE & OPS SC' THEN 'CUSTOMER SERVICE & OPS SC Hold'\r\n"
				+ "        WHEN holdsubtype = 'Legal Team' THEN 'Legal Team Hold'\r\n"
				+ "        WHEN holdsubtype = 'Retention' THEN 'Retention Hold'\r\n"
				+ "        WHEN holdsubtype = 'Cops NB' THEN 'Client Merger Hold'\r\n"
				+ "        WHEN holdsubtype = 'OMBUDSMAN' THEN 'OMBUDSMAN'\r\n"
				+ "        WHEN holdsubtype = 'Shared Services' THEN 'Shared Services Hold'\r\n"
				+ "        WHEN holdsubtype = 'Audit' THEN 'Audit Hold'\r\n"
				+ "		WHEN holdsubtype = 'MMT' THEN 'MMT Hold'\r\n" + "		    END;");

		jdbctemplate.update("UPDATE tbl_surrender SET ToDaysDate = FORMAT(GETDATE(), 'dd-MMM-yyyy')");

		jdbctemplate.update(
				"update tbl_surrender  set recvddatedateformat = FORMAT(CONVERT(date,recvddatedateformat,105),'dd-MMM-yyyy') from tbl_surrender");

		jdbctemplate.update("update tbl_surrender set days =null, ageing=null");

		jdbctemplate.update(
				"update tbl_surrender set Days= (SELECT DATEDIFF(DAY, TRY_CONVERT(date, ISNULL(recvddatedateformat, '1900-01-01'), 106), ToDaysDate))");

		jdbctemplate.update("UPDATE tbl_surrender\r\n" + "SET ageing = \r\n" + "    CASE \r\n"
				+ "        WHEN days IN ('0','1','2') THEN '0-2 Days'\r\n"
				+ "        WHEN days IN ('3','4') THEN '3-4 Days'\r\n"
				+ "	  WHEN days IN ('5','6','7') THEN '5-7 Days'\r\n"
				+ "        WHEN days IN ('8','9','10') THEN '8-10 Days'\r\n"
				+ "        WHEN days IN ('11','12','13') THEN '11-13 Days'\r\n"
				+ "        WHEN days IN ('14') THEN '14 Days'\r\n" + "        WHEN days IN ('15') THEN '15 Days'\r\n"
				+ "        WHEN days not in ('0','1','3','4','5','6','7','8','9','10','11','12','13','14','15')THEN '>15 Days'\r\n"
				+ "    END");

		jdbctemplate.update(
				"update a  set Current_Status='Hold Release', Remark='Hold Release', Mapp_Flag='Hold Release' from tbl_surrender a , holdfile b where a.policyno=b.[contract no] and a.holdsubtype ='Retention Hold' and a.Current_Status='Policy on Hold' and a.days not in ('0','1') and a.OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh')");

		jdbctemplate.update("update tbl_surrender set paymentreason='SU' where  subtype='Surrender'");

		jdbctemplate.update("update tbl_surrender set paymentreason='PW' where subtype='Partial Withdrawal'");

		jdbctemplate
				.update("update a set a.channel='IBank'  from tbl_surrender a, IBankCNC b where a. callid=b.Callid");

		jdbctemplate.update("update tbl_surrender set channel='Non-IBank' where channel is null");

		jdbctemplate.update(
				"update tbl_surrender set InwardDate =FORMAT(GETDATE(), 'yyyy-MM-dd') where InwardDate  is null and Current_Status !='Allocation Pending' ");

		jdbctemplate.update(
				"update tbl_surrender set tbl_surrender.Current_Status='Call Closed', tbl_surrender.Remark='Call Closed', tbl_surrender.Mapp_Flag='Call Closed' where tbl_surrender.callid not in (select callid from cncfile)");

		jdbctemplate.update(
				"insert into [tbl_surrender_CallClose] Select * from tbl_surrender where Current_Status='Call Closed'");

		jdbctemplate.update("delete from tbl_surrender where Current_Status='Call Closed' and Mapp_Flag='Call Closed'");

		//////////////////////////////// Assign by
		//////////////////////////////// finops////////////////////////////////
		jdbctemplate.update(
				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");

		jdbctemplate.update(
				"update a set a.assignMentDate =b.dateassign from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and a.assignMentDate is null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to Branch' , a.Current_Status='Assigned to Branch' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup='Branch' and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to CSU' , a.Current_Status='Assigned to CSU' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup in ('IT', 'CSU-Corres','CSU') and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		jdbctemplate.update(
				"update a set a.Remark='Assigned to SPC' , a.Current_Status='Assigned to SPC' from tbl_surrender a, assignebyfinops_surrender b where a.callid=b.callid and b.subgroup in ('SPC') and a.assignmetRemark is not null and a.Mapp_Flag='DiscrepancyY'");

		//////////////////////////////// Assign by
		//////////////////////////////// Me////////////////////////////////

		jdbctemplate.update(
				"update a set a.AssignToMeUpload=b.subtype, Mapp_Flag='AssigneeToMe', Current_Status='Assignement Resolved', Remark='Assignement Resolved'  from  tbl_surrender a, [assignebyme_Surrender] b where a.policyno = b.policyno and a.callid=b.callid and Current_Status in ('Discrepancy Pool', 'Assigned to Branch', 'Assigned to CSU', 'Assigned to SPC', 'Reversed', 'Policy on Hold', 'Payment Creation pending')");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		return false;
	}

	@Override
	public boolean upldholdfile(String file) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(datasource);
		try {
			Connection con = datasource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [dbo].[uplHoldFile](?) }");

//			CallableStatement cs = jdbcTemplate.getDataSource().getConnection().prepareCall("{ call [dbo].[uplHoldFile](?) }");
			// System.out.println("new file name: "+file.getOriginalFilename());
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
			System.out.println(string + "input of sp");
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
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='de_flag_Y' and (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO='' or BANK_ACCOUNT_NO='0') ORDER BY srno ASC",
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
//			freelook.setCallsource(rs.getString("callsource"));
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
			surrender.setPayoutAmount(rs.getString("PAYOUTAMOUNT"));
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
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  mwpA_flag='Y' and mwpa is not null ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> ReOneFile(String startdate, String enddate) {

		final String query = "select policyno,  [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, custid, 'SU', '' from [payout].[dbo].tbl_surrender where Mapp_Flag='RE1 PENDING'";

		System.out.println(" " + query);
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

		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_SU' where Reversal_reason is not null and subtype='Surrender' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

		jdbctemplate.update(
				"update tbl_surrender set paymentreason='RP_PW' where Reversal_reason is not null and subtype='Partial Withdrawal' and Current_Status not in ('Payment Process done-Disbursal Pending','Payment Disbursed')");

//		final String query = "select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], PAYOUTAMOUNT, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' from [payout].[dbo].tbl_surrender where CordysStatus like '%FAILED%' and (PRN_NUMBER is null or PRN_NUMBER='') and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS') and Mapp_Flag='OneRs_Done'";

		final String query = "select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
				+ "			lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
				+ "		from [payout].[dbo].tbl_surrender where \r\n"
				+ "		OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and oneRs_flag='Y' \r\n"
				+ "		and Current_Status in ('Hold Release') and lpps_amount is not null UNION \r\n"
				+ "		Select policyno, PAY_TYPE, '01',nmcode, IFSC_CODE, BANK_ACCOUNT_NO, 'S',[customer fullname], \r\n"
				+ "        lpps_amount, PayoutType, 'COURIER', '', 'SU CALL ID' +  callid , callid,'LP', 'PS', clientID ,'' \r\n"
				+ "		from [payout].[dbo].tbl_surrender where CordysStatus like '%FAILED%'\r\n"
				+ "		and OneRsRemarkFinal in ('Ok To Process OneRS','OK TO PROCESS', 'OK by Durgesh', 'OK by Prathamesh') and oneRs_flag='Y' \r\n"
				+ "	 and Current_Status in ('Payment Creation pending', 'Waiting For 1rs Output')";

		System.out.println(" " + query);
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
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='DiscrepancyY' ORDER BY srno ASC",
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
				" SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='AssigneeToMe'", Integer.class);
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
		List<SurrenderModel> l = jdbctemplate.query(

				" select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='AssigneeToMe' ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderReservedPoolCaseList(HttpSession s) {// UI policy list show click on
		// dataentry
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reserved_Y' ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderReverseTOTCaseList(HttpSession s) {// UI policy list show click on
		// dataentry
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='Reverse_Y' ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> surrenderOneRupeeList(HttpSession s) {// UI policy list show click on
		// dataentry
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='RE1 PENDING' ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> DiscrepancyFile() {

		final String query = "select policyno,  [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, paymentMode from [payout].[dbo].tbl_surrender where Current_Status='DISCREPANCY POOL'";

		System.out.println(" " + query);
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
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='de_flag_Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchDiscCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='DiscrepancyY'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchAssignCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='AssigneeToMe'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> searchReprocessCase(HttpSession s, String policyno) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='Reverse_Y'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<SurrenderModel> assignToBranchfile() {
		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts',SPAARCREMARKS,'J2','','' from [payout].[dbo].tbl_surrender Where Mapp_Flag='DiscrepancyY' and callsource='Branch'";

		System.out.println(" " + query);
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

		System.out.println(" " + query);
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

		System.out.println(" " + query);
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
	public List<SurrenderModel> SurrenderExport() {

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"update tbl_surrender set SPAARCREMARKS = assignmetRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbctemplate.update(
				"UPDATE tbl_surrender SET owner = 'IPRU' WHERE Current_Status in ('Allocation pending', 'Transaction not triggered', 'Assigned to CSU','Assigned to Branch','Assigned to SPC', 'Policy on Hold','Re-assigned by CSU without resolution')");

		jdbctemplate.update(
				"UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Reversed','Payment Disbursed','Hold Release','Assignement Resolved','Fresh Allocate', 'Payment Creation pending','Payment Process done-Disbursal Pending', 'Waiting For 1rs Output', 'OneRs Dicrepancy', 'Name Mismatch')");

		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'Call Closed' WHERE Current_Status = 'Call Closed'");

		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Discrepancy Pool')");

		jdbctemplate.update("UPDATE tbl_surrender SET owner = 'CAMS' WHERE Current_Status in ('Belong to CAMS')");

//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET owner = 'IPRU' WHERE Current_Status in ('Assigned to CSU','Assigned to Branch','Assigned to SPC', 'Policy on Hold')");

//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET owner = Vendor WHERE Current_Status in ('Discrepancy Pool', 'Payment Disbursed', 'Belong to CAMS', 'Payment Creation pending','Payment Process done-Disbursal Pending',  'Assignement Resolved', 'Fresh Allocate')");

		jdbctemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		final String query = "select InwardDate, recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, applicationno, days, ageing, prodcode, lpps_amount, Vendor, owner, Current_Status, PRN_NUMBER,paymentDate,paymentreason, Reversal_reason, assignmetRemark , assignMentDate, emailOutDate, tofPRN, OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, holdcallid, channel,clientChanges, nameCofirmation from tbl_surrender";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getDouble(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32));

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

		final String query = "select InwardDate, recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, applicationno, days, ageing, prodcode, lpps_amount, Vendor, owner, Current_Status, PRN_NUMBER,paymentDate,paymentreason,Reversal_reason, assignmetRemark , assignMentDate, emailOutDate, tofPRN, OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, holdcallid, channel,clientChanges, nameCofirmation from tbl_surrender where Mapp_Flag='DiscrepancyY'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getDouble(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32));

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

		final String query = "select InwardDate, recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, applicationno, days, ageing, prodcode, lpps_amount, Vendor, owner, Current_Status, PRN_NUMBER,paymentDate,paymentreason,Reversal_reason, assignmetRemark , assignMentDate, emailOutDate, tofPRN, OneRsRemarkFinal, RepatStatus, mwpa, holdsubtype, holdcallid, channel,clientChanges, nameCofirmation from tbl_surrender where Mapp_Flag='AssigneeToMe';";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<SurrenderModel>>() {
			@Override
			public List<SurrenderModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<SurrenderModel> studentList = new ArrayList<SurrenderModel>();
				while (rs.next()) {
					SurrenderModel student = new SurrenderModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getDouble(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public String updateReservedpool(SurrenderModel surrender) {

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
	public String updateOneRupeeReservedpool(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting For 1rs Output', Mapp_Flag='Re1_flag_Y', "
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
	public String saveReservedDiscpool(SurrenderDiscModel discrepancy) {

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
	public String updateOneRupeetotReversepool(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='Waiting For 1rs Output', Mapp_Flag='Re1_flag_Y', "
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
	public String savetotReverseDiscpool(SurrenderDiscModel discrepancy) {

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

		System.out.println(" " + query);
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

		System.out.println(" " + query);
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

		final String query = "select recvddatedateformat, subtype, callcategory, callid, policyno, callsource, location1, days, ageing, Vendor, Current_Status, holdsubtype, holdcallid from tbl_surrender where Current_Status='Policy on Hold'";

		System.out.println(" " + query);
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
	public List<SurrenderModel> fetchTOTReversePolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='Reverse_Y' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
	}

	@Override
	public List<SurrenderModel> searchoneCase(String policyno, HttpSession s) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ? and Mapp_Flag='RE1 PENDING'",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

	@Override
	public List<String> exportOneRs(HttpSession s) {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'and FileName in ('Re 1 Authentication')",
				String.class);
	}

}
