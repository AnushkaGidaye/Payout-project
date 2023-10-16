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
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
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

	@Override
	public int freelookCount(HttpSession s) {
		/*
		 * String sql =
		 * "select count(*) FROM [payout].[dbo].[tbl_freelook] WHERE (callsource NOT IN ('legal') or callsource is null) and ContractPolicy_status in('FL','CFi') and PAY_TYPE in('3','7','6','B','C') and OneRupeeFlag !='Y' and callid is Not NULL"
		 * ;
		 */

//		String sql ="select count(*) FROM [payout].[dbo].[tbl_freelook] where BANK_ACCOUNT_NO is null and Mapp_Flag='CordysY' ";

		String sql = "select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='CordysY' and BANK_ACCOUNT_NO is null";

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
//				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] WHERE ContractPolicy_status  in( 'FL','CFL')",
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='DiscrepancyY'", Integer.class);
		return count;
	}

	@Override
	public int freelookOneRupeeCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_surrender] WHERE OneRupeeFlag='Y'", Integer.class);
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
				" SELECT count(*)  FROM [payout].[dbo].[tbl_surrender] where  Collection_Ageing < 120 and Pay_Type in ('3','7','6','B','C')",
				Integer.class);

		return count;
	}

	// =====================================================================

	@Override
	public List<SurrenderModel> freelookCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<SurrenderModel> l = jdbctemplate.query(
				/*
				 * "select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook]  where ContractPolicy_status  in( 'FL','CFL') and PAY_TYPE in('3','7','6','B','C') and OneRupeeFlag !='Y' and callid is Not NULL  ORDER BY subtype ASC"
				 * ,
				 */
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='CordysY' and BANK_ACCOUNT_NO is null ORDER BY srno ASC",
				new freelookCaseRowMapper());
		return l;
	}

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

	@Override
	public List<SurrenderModel> freelookOneRupeeList(HttpSession s) {
		List<SurrenderModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where OneRupeeFlag='Y'",
				new freelookCaseRowMapper());
		return l;
	}

//	====================================================================

	// discrepancy cases

	@Override
	public List<SurrenderModel> freelookPayoutContractList(HttpSession s) {

		List<SurrenderModel> l = jdbctemplate.query(
				"SELECT ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing FROM tbl_surrender where ContractPolicy_status NOT IN('FL','CFI')",
				new freelookPayoutContractRowMapper());
		return l;
	}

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
	public List<SurrenderModel> freelookDiscrpancyCaseList(HttpSession s) {
		List<SurrenderModel> p = jdbctemplate.query(

//				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook]  where ContractPolicy_status  in( 'FL','CFL') union select ROW_NUMBER() over(order by [callsource] asc) as srno,PolicyNo,callid,subtype,ageing from tbl_discrepancyCases",
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,PolicyNo,callid,subtype,ageing from tbl_surrender where Mapp_Flag='DiscrepancyY' ",
				new freelookDiscrpancyCaseRowMapper());
		return p;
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

	@Override
	public List<SurrenderModel> freelookWebEftCaseList(HttpSession s) {
		List<SurrenderModel> l = jdbctemplate.query(
				"SELECT ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,Collection_Ageing FROM tbl_surrender where Collection_Ageing < 120 and Pay_Type in ('3','7','6','B','C')",
				new freelookWebEftCaseRowMapper());
		return l;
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

	@Override
	public List<SurrenderModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId) {

//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();

		List<SurrenderModel> l = jdbctemplate.query(
				"select  * from [payout].[dbo].[tbl_surrender] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper2(), policyNo, callId);
		return l;
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<SurrenderModel> {

		@Override
		public SurrenderModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SurrenderModel freelook = new SurrenderModel();
//			freelook.setCallid(rs.getString("callid"));
//			freelook.setPolicyno(rs.getString("policyno"));
//			freelook.setApplicationno(rs.getString("applicationno"));
//			freelook.setSubtype(rs.getString("subtype"));
//			freelook.setCustomerFullName(rs.getString("customer fullname"));
//			freelook.setCustid(rs.getString("custid"));
//			freelook.setRecvddatedateformat(rs.getString("recvddatedateformat"));
//			freelook.setHoldcallid(rs.getString("holdcallid"));
//			freelook.setHoldflag(rs.getString("holdflag"));
//			freelook.setHoldDate(rs.getString("holdDate"));
//			freelook.setHoldsubtype(rs.getString("holdsubtype"));
//			freelook.setHoldowner(rs.getString("holdowner"));
//			freelook.setLocation1(rs.getString("location1"));
//			freelook.setHoldReason(rs.getString("holdReason"));
//			freelook.setCallsource(rs.getString("callsource"));
//			freelook.setSumAssured(rs.getString("sumAssured"));
//			freelook.setStampDuty(rs.getString("stampDuty"));
//			freelook.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
//			freelook.setTest(rs.getString("test"));
//			freelook.setCharges(rs.getString("charges"));
//			freelook.setDrcode(rs.getString("drcode"));
//			freelook.setMasterBankAccount(rs.getString("masterBankAccount"));
//			freelook.setMasterIFSC(rs.getString("masterIFSC"));
//			freelook.setMasterNmCode(rs.getString("masterNmCode"));
//			freelook.setHoldflag(rs.getString("holdflag"));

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
	public List<SurrenderModel> fetchfreelookPolicy(HttpSession s) {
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
	public String updateOneRupee(SurrenderModel freelook) {

		String sql = "update [payout].[dbo].[tbl_surrender] set OneRupeeFlag='Y',[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=? where policyno=?";
//		jdbctemplate.update(sql, freelook.getCustomerFullName(), freelook.getAccountNumber(), freelook.getIfsc(),
//				freelook.getBankname(), freelook.getPaymentMode(), freelook.getNmcode(), freelook.getPolicyno());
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
	public List<SurrenderModel> bulkAssClosurefile(String startdate, String enddate) {

		final String query = "select callid from [payout].[dbo].[tbl_surrender] where  todadate between '" + startdate
				+ "' and '" + enddate + "'";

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
	public List<SurrenderModel> bulkAssCreationfile(String startdate, String enddate) {

		final String query = "select callid from [payout].[dbo].[tbl_surrender] where  todadate between '" + startdate
				+ "' and '" + enddate + "'";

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
						+ "where calltype='Payouts' and subtype in ('Surrender','Partial Withdrawal') ");
		jdbctemplate.update(
				"update a set a.[callid]=b.[CALL_ID],a.[recvddatedateformat]=b.[RECVDDATE], a.[calltype]=b. [CALL_TYPE], a.[subtype]=b.[SUB_TYPE], a.[CordysStatus]=b.[STATUS]\r\n"
						+ "						, a.[CordysVendor]=b.[VENDOR], a.[MANDATENUMBER]=b.[MANDATE_NUMBER], a.[PRN_NUMBER]=b.[PRN_NUMBER], a.[SPAARCSTATUS]=b.[SPAARC_STATUS],\r\n"
						+ "						a.[SPAARCREMARKS]=b.[SPAARC_REMARKS], a.[BankName]=b.[BANK_NAME], a.[BANK_ACCOUNT_NO]=b.[BANK_ACCOUNT_NO], a.[MICRCode]=b.[MICR_CODE], a.[IFSC_CODE]=b.[IFSC_CODE], \r\n"
						+ "						a.[SACSCode]=b.[SACS_CODE], a.[SacsType]=b.[SACS_TYPE], a.[PayoutType]=b.[PAYOUT_TYPE],\r\n"
						+ "						a.[PAYOUTAMOUNT]=b.[PAYOUT_AMOUNT], a.[PROCESSEDDATE]=b.[PROCESSED_DATE], a.[clientID]=b.[CLIENT_ID], a.[customer fullname]=b.[CUSTOMER_NAME], a.[PAY_TYPE]=b.[PAY_TYPE], \r\n"
						+ "						a.[ALLOCATION_DATE]=b.[ALLOCATION_DATE], a.[MODIFIED_BY]=b.[MODIFIED_BY],a.[CNTRL_M_STATUS]=b.[CNTRL_M_STATUS], a.[CNTRL_M_PRN_NO]=b.[CNTRL_M_PRN_NO], a.[CNTRL_M_MANDATE_NO]=b.[CNTRL_M_MANDATE_NO],\r\n"
						+ "						a.[ASSIGNEE_NAME]=b. [ASSIGNEE_NAME], a.[ASSIGNEE_NO]=b.[ASSIGNEE_NO], a.[INSTRUCTIONS]=b.[INSTRUCTIONS], a.[MEDICAL]=b.[MEDICAL],\r\n"
						+ "						a.[STAMP_DUTY]=b.[STAMP_DUTY],a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name],a.Mapp_Flag='CordysY' from [payout].[dbo].[tbl_surrender]  a,[payout].[dbo].[Cordys_Case_Status_Report_freelook] b\r\n"
						+ "						where a.policyno=b.CONTRACT_NO");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender]  set Mapp_Flag='DataEntryY' where BANK_ACCOUNT_NO is null and Mapp_Flag='CordysY'");
//		jdbctemplate.update(
//				"update a set a.holdcallid=b.[call id],a.holdsubtype=b.subtype,a.holdowner=b.ownership,a.holdReason=b.source,a.holdflag='Y' from [payout].[dbo].[tbl_surrender] a, holdfile b where a.policyno=b.[contract no]");

		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Remark='Payment Creation pending'  where PRN_NUMBER  !='' and PRN_NUMBER is not null");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY'  where SPAARCREMARKS is not null");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_surrender] set Remark='Payment Process Done' where BANK_ACCOUNT_NO !='' and BANK_ACCOUNT_NO is not null\r\n"
						+ "and IFSC_CODE not in ('') and PAY_TYPE not in ('') and PAYOUTAMOUNT not in ('')  and PRN_NUMBER\r\n"
						+ "not in ('')   and SumAssured not in ('') and STAMP_DUTY not in ('') and MEDICAL not in ('') and  Mapp_Flag='CordysY'");
//		jdbctemplate.update("update a set a.holdcallid=b.[call id],a.holdsubtype=b.subtype,a.holdowner=b.ownership,a.holdReason=b.source  from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[holdfile] b where a.policyno=b.[contract no]");
//		jdbctemplate.update("update  a set a.SumAssured=b.TotalSumInsured from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Sum_Assured_freelook] b where a.policyno=b.ContractNumber");
////		jdbctemplate.update("update  a set Flag='Y'  from  [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[cncfile] b where a.Contract_number=b.policyno");
//		jdbctemplate.update("insert into [payout].[dbo].[FreelookTpp] ( Application_Number,policyno,Third_party_name,Birthdate,Nation,Addrs01,Addrs02,Addrs03,Pin_code,City_Name,\r\n"
//				+ "state,Rescountry,Pep,Recipt_number,Pancard,Ckycnumber,Datime)\r\n"
//				+ "select [Application_Number],[Contract_number],[Third_party_name],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],\r\n"
//				+ "[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime] from \r\n"
//				+ "[payout].[dbo].[Third_Party_Payment_Data_freelook] where flag='Y' ");
//		jdbctemplate.update("update a set a.callid=b.callid  from [payout].[dbo].[FreelookTpp] a, cncfile b where a.policyno=b.policyno");
//		jdbctemplate.update("update a set  a.Drcode=b.ZdoctorCode from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Medical_Trigger_Cases_freelook] b where a.policyno=b.ContractNumber");
//		jdbctemplate.update("update a set  a.charges=b.charges,a.test=b.test from [payout].[dbo].[tbl_freelook] a ,[payout].[dbo].[DrcodeFreelookCharges] b where a.Drcode=b.DoctorCode");
//		jdbctemplate.update("update a set  a.policyno=b.Contract_No,a.[assign id]=b.Assignee_id,a.[assign name]=b.Assignee_name,a.contractClient_Number=b.Client_Number, \r\n"
//				+ "a.ContractPolicy_status=b.Policy_Status,a.ContractSuspence_amount=b.Suspense_amount,a.[customer fullname]=b.Cust_Full_Name,\r\n"
//				+ "a.ContractCust_indicator=b.Cust_indicator, a.ContractDate_of_death=b.Date_of_death,a.prodcode=b.Product_Code,b.flag='Y',\r\n"
//				+ "a.ContractStat_Code=b.Stat_Code ,a.upl_date=b.upl_date,a.upl_name=b.upl_name from [payout].[dbo].[tbl_freelook] a ,[Payout_Contract_Level_Prompt_freelook] b\r\n"
//				+ "where a.policyno=b.Contract_No");
//		jdbctemplate.update("update b set b.flag= 'Y' from tbl_freelook a ,[Payout_Contract_Level_Prompt_freelook] b   where a.policyno = b.Contract_No and a.[assign id] is null");
//		jdbctemplate.update("insert into [payout].[dbo].[tbl_freelook] a (a.policyno,a.ContractPolicy_status)  select b.Contract_No,b.Policy_status \r\n"
//				+ "from [payout].[dbo].[Payout_Contract_Level_Prompt_freelook] b\r\n"
//				+ "where a.policyno!=b.Contract_No");
//		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_freelook] (policyno, ContractPolicy_status)\r\n"
//				+ "SELECT b.Contract_No, b.Policy_status\r\n"
//				+ "FROM [payout].[dbo].[Payout_Contract_Level_Prompt_freelook] b\r\n"
//				+ "WHERE b.Contract_No NOT IN (SELECT policyno FROM [payout].[dbo].[tbl_freelook]);");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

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
	public int freelookAssignmentResolved(HttpSession s) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<DiscrepancyModel> freelookAssignmentResolvedCaseList(HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int surrenderCount(HttpSession s) {

		String sql = "select count(*) FROM [payout].[dbo].[tbl_surrender] where Mapp_Flag='CordysY' and BANK_ACCOUNT_NO is null";

		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<SurrenderModel> surrenderCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<SurrenderModel> l = jdbctemplate.query(

				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_surrender] where  Mapp_Flag='CordysY' and BANK_ACCOUNT_NO is null ORDER BY srno ASC",
				new freelookCaseRowMapper());
		return l;
	}

	@Override
	public List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID) {

//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();

		List<SurrenderModel> l = jdbctemplate.query(
				"select  * from [payout].[dbo].[tbl_surrender] where policyno=? and callid= ?",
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
			surrender.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
			surrender.setTest(rs.getString("test"));
			surrender.setCharges(rs.getString("charges"));
			surrender.setDrcode(rs.getString("drcode"));
			surrender.setMasterBankAccount(rs.getString("masterBankAccount"));
			surrender.setMasterIFSC(rs.getString("masterIFSC"));
			surrender.setMasterNmCode(rs.getString("masterNmCode"));
			surrender.setHoldflag(rs.getString("holdflag"));

//			
			return surrender;
		}

	}

}
