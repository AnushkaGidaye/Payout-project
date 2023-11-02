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
import com.prodata.Payoutprocess.model.SurrenderDiscModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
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
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[Surrender_FileName] where flag = 'Y'",
				String.class);
	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_SurrenderExportFile] where flag = 'Y'", String.class);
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

	private static class freelookCaseRowMapper implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel freelook = new SurrenderModel();
//			freelook.setSrno(rs.getString("srno"));
//			freelook.setPolicyno(rs.getString("policyno"));
//			freelook.setCallid(rs.getString("callid"));
////			freelook.setCallsource(rs.getString("callsource"));
//			freelook.setSubtype(rs.getString("subtype"));
//			freelook.setAgeing(rs.getString("ageing"));

			return freelook;
		}
	}

//	====================================================================

	// discrepancy cases

	private static class freelookPayoutContractRowMapper implements RowMapper<SurrenderModel> {
		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel freelook = new SurrenderModel();
//			freelook.setSrno(rs.getString("srno"));
//			freelook.setPolicyno(rs.getString("policyno"));
//			freelook.setCallid(rs.getString("callid"));
//			freelook.setSubtype(rs.getString("subtype"));
//			freelook.setAgeing(rs.getString("ageing"));
			return freelook;
		}
	}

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

	public static class freelookDiscrpancyCaseRowMapper implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel freelook = new SurrenderModel();
//			freelook.setSrno(rs.getString("srno"));
//			freelook.setPolicyno(rs.getString("policyno"));
//			freelook.setCallid(rs.getString("callid"));
//			freelook.setSubtype(rs.getString("subtype"));
//			freelook.setAgeing(rs.getString("ageing"));

			return freelook;
		}

	}

	public static class freelookWebEftCaseRowMapper implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel freelook = new SurrenderModel();
//			freelook.setSrno(rs.getString("srno"));
//			freelook.setPolicyno(rs.getString("policyno"));
//			freelook.setCallid(rs.getString("callid"));
//			freelook.setSubtype(rs.getString("subtype"));
//			freelook.setCollection_Ageing(rs.getString("Collection_Ageing"));

			return freelook;
		}

	}

//==================================================================================================	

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
	 * jdbctemplate.update(
	 * "insert into [payout].[dbo].[tbl_discrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)"
	 * ,discrepancy.getPolicyNO(), discrepancy.getCustomerName(),
	 * discrepancy.getClientID(), discrepancy.getDiscrepancyTag()
	 * 
	 * ); return null ; }
	 */

	@Override
	public String updateOneRupee(SurrenderModel surrender) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y', Current_Status='RE1 PENDING', Mapp_Flag='Re1_flag_Y', "
				+ "PAY_TYPE=?, paymentMode=?, modeofdispatch=?, INSTRUCTIONS =?, [assign id]=?, [assign name]=?, clientID=?, MICRCode=?,  "
				+ "Branch_name=?, StandardRemark=?, [customer fullname]=?, BANK_ACCOUNT_NO=?, IFSC_CODE=?,BankName=?, nmcode=? where policyno=?";
		jdbctemplate.update(sql, surrender.getCalltype(), surrender.getPaymentMode(), surrender.getModeofdispatch(),
				surrender.getInstructions(), surrender.getAgentid(), surrender.getAssignee(), surrender.getClientID(),
				surrender.getMicrcode(), surrender.getBranchName(), surrender.getStandardremark(),
				surrender.getCustomerFullName(), surrender.getAccountNumber(), surrender.getIfsc(),
				surrender.getBankname(), surrender.getNmcode(), surrender.getPolicyno());
		return sql;
	}

	@Override
	public String saveDis(SurrenderDiscModel discrepancy) {

		String sql = "update [payout].[dbo].[tbl_surrender] set   [customer fullname]=?,clientID=?,[StandardRemark]=? where policyno=?";
		jdbctemplate.update(sql, discrepancy.getCustomerName(), discrepancy.getClientId(),
				discrepancy.getDiscrepancyTag() , discrepancy.getPolicyno());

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

		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts', StandardRemark,'PDR','','' from [payout].[dbo].[tbl_surrender] where SPAARCREMARKS is not null";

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

		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService' \r\n"
				+ "WHEN callsource IN ('CSU-Corres', 'IT','Branch') THEN 'CustomerService' \r\n"
				+ "WHEN callsource = 'SRU' THEN 'CustomerService' \r\n"
				+ "WHEN callsource = 'CLAIMS' THEN 'Claims' \r\n"
				+ "WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup, \r\n"
				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup, \r\n"
				+ "CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee, \r\n"
				+ "StandardRemark, CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling', 'Branch') THEN 'J2' ELSE 'J2' END AS Decision,\r\n"
				+ "policyno FROM tbl_surrender WHERE Mapp_Flag='Pament_Done' AND Remark='Payment Process Done' \r\n"
				+ "and callsource in ('SPC', 'SRU','IGMS','IT','Branch','CSU-Corres')";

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

//		jdbctemplate.update("delete from tbl_surrender where  like '%G%'");

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_surrender] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno]\r\n"
						+ " ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime]\r\n"
						+ " ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime]\r\n"
						+ ",[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name]\r\n"
						+ ",[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype]\r\n"
						+ ",[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus]\r\n"
						+ ",[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref]\r\n"
						+ ",[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity]\r\n"
						+ ",[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile]\r\n"
						+ "where calltype='Payouts' and subtype in ('Surrender','Partial Withdrawal') and owner='Finops - Payouts' ");

		jdbctemplate.update("delete from tbl_surrender where prodcode like '%G%'");

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  tbl_surrender) UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from tbl_surrender where countif!='1'");

		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID],a.[recvddatedateformat]=b.[RECVDDATE], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], \r\n"
						+ "a.[CordysStatus]=b.[STATUS], a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], \r\n"
						+ "a.[SPAARCSTATUS]=b.[SPAARC_STATUS],	a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], \r\n"
						+ "a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], \r\n"
						+ "a.[PayoutType]=b.[PAYOUT_TYPE],	a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID],\r\n"
						+ "a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], \r\n"
						+ "a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], \r\n"
						+ "a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO], a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO],\r\n"
						+ "a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],	a.[STAMP_DUTY]=b.[STAMP_DUTY],a.[upl_date]=b.[upl_date], \r\n"
						+ "a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' , a.Current_Status='DE POOL' from [payout].[dbo].[tbl_surrender] a, [payout].[dbo].[Cordys_Case_Status_Report_Surrender] b\r\n"
						+ "	where a.policyno=b.CONTRACT_NO");

		jdbctemplate.update("delete from tbl_surrender where  Current_Status is null");

		jdbctemplate.update(
				"update a set a.lpps_amount=b.sacscurbal from  tbl_surrender a, lpps_queryfile b where a.policyno = b.rldgacct");

		jdbctemplate.update(
				"update tbl_surrender set PAYOUTAMOUNT = lpps_amount where PAYOUTAMOUNT is null or PAYOUTAMOUNT ='' or PAYOUTAMOUNT='0'");

		jdbctemplate.update(
				"update a set a.Current_Status='Hold POOL', a.holdcallid=b.[call id], a.holdsubtype=b.subtype, a.holdReason=b.[call id], a.holdDate=b.[hold date], a.holdflag='Y', a.holdowner=b.ownership from  tbl_surrender a, holdfile b where a.policyno = b.[contract no]");

		jdbctemplate.update(
				"update a set a.AssignToMeUpload=b.subtype from  tbl_surrender a, assignebyme b where a.policyno = b.policyno and a.callid=b.callid");

		jdbctemplate.update(
				"update a set a.AssignToFinopsUpload=b.subtype from  tbl_surrender a, assignebyfinops b where a.policyno = b.policyno and a.callid=b.callid");

		jdbctemplate.update(
				"update tbl_Surrender set Current_Status='RE1 PENDING', Mapp_Flag='RE1 PENDING' where  (BANK_ACCOUNT_NO is not null and BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO !='0') and (SPAARCREMARKS is null or SPAARCREMARKS ='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='de_flag_Y' where (BANK_ACCOUNT_NO is null or BANK_ACCOUNT_NO = ''  or BANK_ACCOUNT_NO ='0') and  SPAARCREMARKS is null and  Mapp_Flag='CordysY' and PAYOUTAMOUNT is not null and holdflag is null and AssignToMeUpload in ('Surrender','Partial Withdrawal')");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , StandardRemark='Policy cancelletion not done' where (SPAARCREMARKS is not null and  SPAARCREMARKS !='') and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update a set a.holdcallid=b.[call id],a.holdsubtype=b.subtype,a.holdowner=b.ownership,a.holdReason=b.source,a.holdflag='Y', a.Mapp_Flag='HoldFlag_Y' from [payout].[dbo].[tbl_surrender] a, holdfile b where a.policyno=b.[contract no]");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending',Mapp_Flag='Payment_Y'  where PRN_NUMBER  !='' and PRN_NUMBER is not null and CordysStatus like '%FAILED%' and Mapp_Flag='CordysY'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Process Done', Mapp_Flag='Pament_Done' where CordysStatus like '%DONE%'");

		return false;
	}

	/*
	 * @Override public boolean upldholdfile(String string) { try {
	 * System.out.println("in sP"); Connection con = dataSource.getConnection();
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
	public List<SurrenderModel> fetchSurrenderDiscPolicy(String policyNo, HttpSession s, String callID) {

		List<SurrenderModel> l = jdbctemplate.query(
				"select top(1) * from [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY' and policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callID);
		return l;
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
			surrender.setSumAssured(rs.getString("sumAssured"));
			surrender.setStampDuty(rs.getString("stampDuty"));
			surrender.setPayoutAmount(rs.getString("PAYOUTAMOUNT"));
			surrender.setTest(rs.getString("test"));
			surrender.setCharges(rs.getString("charges"));
			surrender.setDrcode(rs.getString("drcode"));
			surrender.setMasterBankAccount(rs.getString("masterBankAccount"));
			surrender.setMasterIFSC(rs.getString("masterIFSC"));
			surrender.setMasterNmCode(rs.getString("masterNmCode"));
			surrender.setHoldflag(rs.getString("holdflag"));
			surrender.setClientID(rs.getString("clientID"));
			surrender.setMicrcode(rs.getString("MICRCode"));
			surrender.setTatstatus(rs.getString("tatstatus"));
			surrender.setCalltype(rs.getString("calltype"));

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
	public List<SurrenderModel> ReOneFile(String startdate, String enddate) {

		final String query = "select policyno,  [customer fullname], BANK_ACCOUNT_NO, IFSC_CODE, custid, 'SU', '' from [payout].[dbo].tbl_surrender where Current_Status='RE1 PENDING'";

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
	public List<SurrenderModel> SurrenderPaymentFile() {

		jdbctemplate.update(
				"update  a set a.acc_number=b.BANK_ACCOUNT_NO, a.IFSC=b.IFSC_CODE, a.Cust_Name=b.CUSTOMER_NAME from Cordys_Status_Allocation_PRN_Surrender a, Cordys_Case_Status_Report_Surrender b where a.CONTRACT_NO= b.CONTRACT_NO ");

		final String query = "select CONTRACT_NO, modeOfPayment, '', BankBranchCode, IFSC, acc_number, AccountType, Cust_Name, amount, Type, DispatchBy, BranchName,Instructions, GMID, sasCode, sasType, OwnerID, old_PRN  from [payout].[dbo].Cordys_Status_Allocation_PRN_Surrender where STATUS like '%FAILED%'";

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
	public List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='DiscrepancyY' and SPAARCREMARKS is not null ORDER BY srno ASC",
				new surrenderCaseRowMapper());
		return l;
	}

	@Override
	public int surrenderDiscrpancyCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
//				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] WHERE ContractPolicy_status  in( 'FL','CFL')",
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY'", Integer.class);
		return count;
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
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].tbl_surrender where  policyno = ?",
				new surrenderCaseRowMapper(), policyno);
		return l;
	}

}
