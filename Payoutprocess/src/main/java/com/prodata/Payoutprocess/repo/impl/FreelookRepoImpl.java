package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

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
	public int freelookOneRupeeCount(HttpSession s) {
		int count = jdbctemplate.queryForObject(
				"SELECT count(*) FROM [payout].[dbo].[tbl_freelook] WHERE OneRupeeFlag='Y'",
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
				" SELECT count(*)  FROM [payout].[dbo].[tbl_freelook] where  Collection_Ageing < 120 and Pay_Type in ('3','7','6','B','C')", Integer.class);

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
	
	@Override
	public List<FreelookModel> freelookOneRupeeList(HttpSession s) {
		List<FreelookModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_freelook] where OneRupeeFlag='Y'",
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
            freelook.setMasterBankAccount(rs.getString("masterBankAccount"));
            freelook.setMasterIFSC(rs.getString("masterIFSC"));
            freelook.setMasterNmCode(rs.getString("masterNmCode"));
     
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

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("insert into [payout].[dbo].[tbl_freelook] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno]\r\n"
				+ " ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime]\r\n"
				+ " ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime]\r\n"
				+ ",[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name]\r\n"
				+ ",[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype]\r\n"
				+ ",[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus]\r\n"
				+ ",[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref]\r\n"
				+ ",[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity]\r\n"
				+ ",[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile]\r\n"
				+ "where subtype in ('Freelook Refund','Freelook Misselling Refund','Refund of premiums','NPS-Freelook Refund',\r\n"
				+ "'Fraud Refund') and callsource!='Legal'");
		jdbctemplate.update("\r\n"
				+ " INSERT INTO [payout].[dbo].[tbl_freelook] (\r\n"
				+ "    [callid], [recvddatedateformat], [calltype], [subtype], [policyno], [CordysStatus], [CordysVendor],\r\n"
				+ "    [MANDATENUMBER], [PRN_NUMBER], [SPAARCSTATUS], [SPAARCREMARKS], [BankName], [BANK_ACCOUNT_NO], [MICRCode], [IFSC_CODE],\r\n"
				+ "    [SACSCode], [SacsType], [PayoutType], [PAYOUTAMOUNT], [PROCESSEDDATE], [clientID], [customer fullname], [PAY_TYPE],\r\n"
				+ "    [ALLOCATION_DATE], [MODIFIED_BY], [CNTRL_M_STATUS], [CNTRL_M_PRN_NO], [CNTRL_M_MANDATE_NO], [ASSIGNEE_NAME], [ASSIGNEE_NO], [INSTRUCTIONS],\r\n"
				+ "    [MEDICAL], [STAMP_DUTY], [upl_date], [upl_name]\r\n"
				+ ")\r\n"
				+ "SELECT\r\n"
				+ "    [CALL_ID], [RECVDDATE], [CALL_TYPE], [SUB_TYPE], [CONTRACT_NO], [STATUS], [VENDOR],\r\n"
				+ "    [MANDATE_NUMBER], [PRN_NUMBER], [SPAARC_STATUS], [SPAARC_REMARKS], [BANK_NAME], [BANK_ACCOUNT_NO], [MICR_CODE], [IFSC_CODE],\r\n"
				+ "    [SACS_CODE], [SACS_TYPE], [PAYOUT_TYPE], [PAYOUT_AMOUNT], [PROCESSED_DATE], [CLIENT_ID], [CUSTOMER_NAME],\r\n"
				+ "    [PAY_TYPE], [ALLOCATION_DATE], [MODIFIED_BY], [CNTRL_M_STATUS], [CNTRL_M_PRN_NO], [CNTRL_M_MANDATE_NO], [ASSIGNEE_NAME],\r\n"
				+ "    [ASSIGNEE_NO], [INSTRUCTIONS], [MEDICAL], [STAMP_DUTY], [upl_date], [upl_name]\r\n"
				+ "FROM [payout].[dbo].[Cordys_Case_Status_Report_freelook] AS ccsr\r\n"
				+ "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM [payout].[dbo].[tbl_freelook] AS tf\r\n"
				+ "    WHERE tf.[policyno] = ccsr.[CONTRACT_NO]\r\n"
				+ ")");
		jdbctemplate.update("update a set a.holdcallid=b.[call id],a.holdsubtype=b.subtype,a.holdowner=b.ownership,a.holdReason=b.source  from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[holdfile] b where a.policyno=b.[contract no]");
		jdbctemplate.update("update  a set a.SumAssured=b.TotalSumInsured from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Sum_Assured_freelook] b where a.policyno=b.ContractNumber");
//		jdbctemplate.update("update  a set Flag='Y'  from  [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[cncfile] b where a.Contract_number=b.policyno");
		jdbctemplate.update("insert into [payout].[dbo].[FreelookTpp] ( Application_Number,policyno,Third_party_name,Birthdate,Nation,Addrs01,Addrs02,Addrs03,Pin_code,City_Name,\r\n"
				+ "state,Rescountry,Pep,Recipt_number,Pancard,Ckycnumber,Datime)\r\n"
				+ "select [Application_Number],[Contract_number],[Third_party_name],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],\r\n"
				+ "[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime] from \r\n"
				+ "[payout].[dbo].[Third_Party_Payment_Data_freelook] where flag='Y' ");
		jdbctemplate.update("update a set a.callid=b.callid  from [payout].[dbo].[FreelookTpp] a, cncfile b where a.policyno=b.policyno");
		jdbctemplate.update("update a set  a.Drcode=b.ZdoctorCode from [payout].[dbo].[tbl_freelook] a,[payout].[dbo].[Medical_Trigger_Cases_freelook] b where a.policyno=b.ContractNumber");
		jdbctemplate.update("update a set  a.charges=b.charges,a.test=b.test from [payout].[dbo].[tbl_freelook] a ,[payout].[dbo].[DrcodeFreelookCharges] b where a.Drcode=b.DoctorCode");
		jdbctemplate.update("update a set  a.policyno=b.Contract_No,a.[assign id]=b.Assignee_id,a.[assign name]=b.Assignee_name,a.contractClient_Number=b.Client_Number, \r\n"
				+ "a.ContractPolicy_status=b.Policy_Status,a.ContractSuspence_amount=b.Suspense_amount,a.[customer fullname]=b.Cust_Full_Name,\r\n"
				+ "a.ContractCust_indicator=b.Cust_indicator, a.ContractDate_of_death=b.Date_of_death,a.prodcode=b.Product_Code,b.flag='Y',\r\n"
				+ "a.ContractStat_Code=b.Stat_Code ,a.upl_date=b.upl_date,a.upl_name=b.upl_name from [payout].[dbo].[tbl_freelook] a ,[Payout_Contract_Level_Prompt_freelook] b\r\n"
				+ "where a.policyno=b.Contract_No");
		jdbctemplate.update("update b set b.flag= 'Y' from tbl_freelook a ,[Payout_Contract_Level_Prompt_freelook] b   where a.policyno = b.Contract_No and a.[assign id] is null");
		jdbctemplate.update("insert into [payout].[dbo].[tbl_freelook] a (a.policyno,a.ContractPolicy_status)  select b.Contract_No,b.Policy_status \r\n"
				+ "from [payout].[dbo].[Payout_Contract_Level_Prompt_freelook] b\r\n"
				+ "where a.policyno!=b.Contract_No");
		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_freelook] (policyno, ContractPolicy_status)\r\n"
				+ "SELECT b.Contract_No, b.Policy_status\r\n"
				+ "FROM [payout].[dbo].[Payout_Contract_Level_Prompt_freelook] b\r\n"
				+ "WHERE b.Contract_No NOT IN (SELECT policyno FROM [payout].[dbo].[tbl_freelook]);");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");

		return false;
	}

	

	

	

	

}
