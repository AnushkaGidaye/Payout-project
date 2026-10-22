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
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrRepo;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
public class NbrRepoImpl implements NbrRepo {

	@Autowired
	JdbcTemplate jdbctemplate;

//	===============================================================================================================
//	==============================================	Login User Details	===========================================
//	===============================================================================================================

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

//========================================================================================================================	
//====================================================SAVE ALL CASES======================================================
//====================================================================================================================

	@Override
	public String moveReservePool(NbrModel nbr) {
		String sql = "update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='ReservePool', Current_Status='RESERVE POOL', [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ? where policyno=?";
		jdbctemplate.update(sql, nbr.getCustomerFullName(), nbr.getAccountNumber(), nbr.getIfsc(), nbr.getBankname(),
				nbr.getPaymentMode(), nbr.getNmcode(), nbr.getBranchName(), nbr.getPolicyno());
		return sql;
	}

	@Override
	public String updateOneRupee(NbrModel nbr) {
		String sql = "update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='RE1_PENDING', Current_Status='RE1_PENDING', OneRupeeFlag='Y',[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,PAY_TYPE=? , INSTRUCTIONS=?, RemarksBy=? , RemarksDate=? where policyno=?";
		jdbctemplate.update(sql, nbr.getCustomerFullName(), nbr.getAccountNumber(), nbr.getIfsc(), nbr.getBankname(),
				nbr.getPaymentMode(), nbr.getNmcode(), nbr.getBranchName(), nbr.getPaymentMode(), nbr.getInstruction(),
				nbr.getCheckerId(), nbr.getRemarkDate(), nbr.getPolicyno());
		return sql;
	}

	@Override
	public String saveDiscrepancy(NbrModel nbr) {
		String sql = "update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='DiscrepancyY',Current_Status='DISCREPANCY POOL' ,[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,Discrepancy_Remark=? , RemarksBy=? , RemarksDate=?  where policyno=?";
		jdbctemplate.update(sql, nbr.getCustomerFullName(), nbr.getAccountNumber(), nbr.getIfsc(), nbr.getBankname(),
				nbr.getPaymentMode(), nbr.getNmcode(), nbr.getBranchName(), nbr.getDiscrepancyTag(), nbr.getCheckerId(),
				nbr.getRemarkDate(), nbr.getPolicyno());
		return sql;

	}

	@Override
	public String saveDis(DiscrepancyModel discrepancy) {
		String sql = "insert into [payout].[dbo].[tbl_NbrdiscrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
		jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
				discrepancy.getDiscrepancyTag());
		return null;
	}

	@Override
	public String updateWebPool(NbrModel nbr) {
		String sql = "update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='EftResolvePool', Current_Status='EFT RESOLVE POOL', [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ? where policyno=?";
		jdbctemplate.update(sql, nbr.getCustomerFullName(), nbr.getAccountNumber(), nbr.getIfsc(), nbr.getBankname(),
				nbr.getPaymentMode(), nbr.getNmcode(), nbr.getBranchName(), nbr.getPolicyno());
		return sql;
	}

	@Override
	public String updateOneRupeePayment(NbrModel nbr) {
		String sql = "update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='PaymentDone', Current_Status='PAYMENT PROCESS DONE', [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ? where policyno=?";
		jdbctemplate.update(sql, nbr.getCustomerFullName(), nbr.getAccountNumber(), nbr.getIfsc(), nbr.getBankname(),
				nbr.getPaymentMode(), nbr.getNmcode(), nbr.getBranchName(), nbr.getPolicyno());
		return sql;
	}

//	===============================================================================================================
//	==============================================	Data Entry Cases	===========================================
//	===============================================================================================================

	@Override
	public int DataEntryCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag='DATAENTRY' and Current_Status='DATAENTRY POOL' ";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> DataEntryCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr]where Mapp_Flag='DATAENTRY' and Current_Status='DATAENTRY POOL'  ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchNbrDEPolicy(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	==============================================	One Rupee Cases	===============================================
//	===============================================================================================================

	@Override
	public int OneCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag='RE1_PENDING' and Current_Status='RE1_PENDING'";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> OneRupeeCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr] where Mapp_Flag='RE1_PENDING' and Current_Status='RE1_PENDING' ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchOneRupeeDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	===========================================	Discrepancy Cases	===============================================
//	===============================================================================================================

	@Override
	public int DiscrepancyCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag='DiscrepancyY' and Current_Status='DISCREPANCY POOL'";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> DiscrepancyCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr] where Mapp_Flag='DiscrepancyY' and Current_Status='DISCREPANCY POOL' ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	=============================================	WEb Cases	====================================================
//	===============================================================================================================

	@Override
	public int WebDataEntryCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag='Web-Eft' and current_status='WEB EFT POOL' ";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> WebDataEntryCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr] where Mapp_Flag='Web-Eft' and current_status='WEB EFT POOL'  ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchWebEftDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	=====================================	Reversal Reprocess Cases	===========================================
//	===============================================================================================================

	@Override
	public int ReversalReprocessCount(HttpSession s) {
		String sql = " select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag = 'ReversalY' and Current_Status = 'REVERSAL REPROCESS POOL' ";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> ReversalReprocessCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				" select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr]where Mapp_Flag = 'ReversalY' and Current_Status = 'REVERSAL REPROCESS POOL'  ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchReversalReprocessDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	==============================================	TPP Cases	===================================================
//	===============================================================================================================

	@Override
	public int TppCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag = 'TPP' and Current_Status = 'THIRD PARTY PAYMENT POOL'";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> TppCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr] \r\n"
						+ "where Mapp_Flag = 'TPP' and Current_Status = 'THIRD PARTY PAYMENT POOL'  ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchTppDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	==============================================	TPP Resolve Cases	===================================================
//	===============================================================================================================

	@Override
	public int TppResolveCount(HttpSession s) {
		String sql = "select count(*) FROM [payout].[dbo].[tbl_Nbr] where Mapp_Flag = 'TPP RESOLVE' and current_status = 'TPP RESOLVE POOL'";
		int count = jdbctemplate.queryForObject(sql, Integer.class);
		return count;
	}

	@Override
	public List<NbrModel> TppResolveCaseList(HttpSession s) {// UI policy list show click on dataentry
		List<NbrModel> l = jdbctemplate.query(
				"select ROW_NUMBER() over(order by [callsource] asc) as srno,policyno,callid,subtype,ageing from [payout].[dbo].[tbl_Nbr] \r\n"
						+ "where Mapp_Flag = 'TPP RESOLVE' and current_status = 'TPP RESOLVE POOL' ORDER BY srno ASC",
				new NbrDECaseRowMapper());
		return l;
	}

	@Override
	public List<NbrModel> fetchTppResolveDE(String policyNo, HttpSession s, String callID) {

		List<NbrModel> l = jdbctemplate.query(
				"select  top(1)* from [payout].[dbo].[tbl_nbr] where policyno=? and callid= ?",
				new ToDoListintenalRowMapper1(), policyNo, callID);
		return l;
	}

//	===============================================================================================================
//	==============================================	Row Mapper ====================================================
//	===============================================================================================================

	private static class NbrDECaseRowMapper implements RowMapper<NbrModel> {
		@Override
		public NbrModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			NbrModel nbr = new NbrModel();
			nbr.setSrno(rs.getString("srno"));
			nbr.setPolicyno(rs.getString("policyno"));
			nbr.setCallid(rs.getString("callid"));
			nbr.setSubtype(rs.getString("subtype"));
			nbr.setAgeing(rs.getString("ageing"));

			return nbr;
		}
	}

	private static class ToDoListintenalRowMapper1 implements RowMapper<NbrModel> {

		@Override
		public NbrModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			NbrModel nbr = new NbrModel();
			nbr.setCallid(rs.getString("callid"));
			nbr.setPolicyno(rs.getString("policyno"));
			nbr.setApplicationno(rs.getString("applicationno"));
			nbr.setSubtype(rs.getString("subtype"));
			nbr.setCustomerFullName(rs.getString("customer fullname"));
			nbr.setCustid(rs.getString("custid"));
			nbr.setRecvddatedateformat(rs.getString("recvddatedateformat"));
//			nbr.setHoldcallid(rs.getString("holdcallid"));
//			nbr.setHoldflag(rs.getString("holdflag"));
//			nbr.setHoldDate(rs.getString("holdDate"));
//			nbr.setHoldsubtype(rs.getString("holdsubtype"));
//			nbr.setHoldowner(rs.getString("holdowner"));
			nbr.setLocation1(rs.getString("location1"));
//			nbr.setHoldReason(rs.getString("holdReason"));
			nbr.setCallsource(rs.getString("callsource"));
//			nbr.setContractSuspence_amount(rs.getString("ContractSuspence_amount"));
//			nbr.setMasterIFSC(rs.getString("masterIFSC"));
//			nbr.setMasterNmCode(rs.getString("masterNmCode"));
//			nbr.setHoldflag(rs.getString("holdflag"));
//			nbr.setClientId(rs.getString("clientID"));
//			nbr.setCollectionReceipt_Number(rs.getString("CollectionReceipt_Number"));
//			nbr.setCollectionReceipt_Date(rs.getString("CollectionReceipt_Date"));
//			nbr.setCollectionOrig_Amount(rs.getString("CollectionOrig_Amount"));
//			nbr.setCollection_cheque_date(rs.getString("collection_cheque_date"));
//			nbr.setCollection_cheque_number(rs.getString("collection_cheque_number"));
//			nbr.setCollectionCheque_Type(rs.getString("CollectionCheque_Type"));
//			nbr.setAssignid(rs.getString("assign id"));
//			nbr.setAssigneeName(rs.getString("assign name"));
//			nbr.setStatusDecision(rs.getString("StatusDecision"));
			nbr.setCurrent_Status(rs.getString("current_status"));

			return nbr;
		}

	}

	@Override
	public List<String> fetchdiscripancytag() {
		return jdbctemplate.queryForList(
				"select [disc_tag] from [payout].[dbo].[tbl_discripancytag] where remark = 'sampling'", String.class);

	}

	@Override
	public List<String> fetchFileName() {
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[Nbr_FileName] where flag = 'Y' ",
				String.class);

	}

//	===============================================================================================================
//	======================================		ENDDD		=======================================================
//	===============================================================================================================

//	====================================================================================================
//	=======================================EXECUTE BUTTON CODE =========================================
//	====================================================================================================

//	@Override
//	public boolean exeQuery() {
//
//
//		Date date = Calendar.getInstance().getTime();
//		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
//		String today = Formatter.format(date);
//		
//
//		jdbctemplate.update(
//				"insert into [payout].[dbo].[tbl_Nbr] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno] \r\n"
//						+ " ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime]  \r\n"
//						+ " ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime]  \r\n"
//						+ " ,[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity] ,[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype]  \r\n"
//						+ " ,[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus]  \r\n"
//						+ " ,[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref]  \r\n"
//						+ " ,[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile] c  \r\n"
//						+ " where owner = 'Finops - Payouts' and  subtype in ('New Business Refund') \r\n"
//						+ " and not exists (select 1 from [payout].[dbo].[tbl_Nbr] s where s.callid=c.callid)");
//		
//		jdbctemplate.update(
//				 "update [payout].[dbo].[tbl_Nbr] set upl_date='"+ today +"' where upl_date is null");
//
//		
//
//		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr] where prodcode like '%G%'");
//		
//		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr] where LEN(policyno) = 15 ");
//
//		jdbctemplate.update(
//				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  [payout].[dbo].[tbl_Nbr] ) \r\n"
//						+ "UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");
//
//		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr] where countif!='1'");
//		
//
//	 	jdbctemplate.update("update a set a.applicationno=b.Application_Number,a.[customer fullname]=b.Third_party_name,a.Addrs01 = b.Addrs01 , a.Addrs02 = b.Addrs02, \r\n"
//	 			+ "	 a.Addrs03=b.Addrs03, a.pincode = b.Pin_code, a.city = b.City_Name, a.state=b.State,a.receiptNumber = b.Recipt_number, a.pancard = b.Pancard, \r\n"
//	 			+ "	  a.ckynumber=b.Ckycnumber,a.Mapp_Flag = 'TPP' , a.Current_Status = 'THIRD PARTY PAYMENT POOL' \r\n"
//	 			+ "	  from [payout].[dbo].[tbl_Nbr] a, [payout].[dbo].[Third_Party_Payment_Data_Nbr] b \r\n"
//	 			+ "	  where a.policyno=b.Contract_number");
//	 	
// 	  	jdbctemplate.update("update a set a.callid=b.CallID,a.spaarc_Cust_Type=b.CustType,a.recvdtime=b.RecvdTime,a.spaarc_RecvdDate=b.RecvdDate, \r\n"
// 	  			+ " a.DateAssign=b.DateAssign,a.TimeAssign = b.TimeAssign, a.[assign name]=b.AssignedBy,a.callcategory=b.CallCategory,a.MasterCallType   \r\n"
// 	  			+ " =b.MasterCallType , a.calltype = b.CallType,a.subtype = b.SubType,a.owner = b.Owner , a.committat = b.CommitTAT,a.EscDate=b.EscDate,\r\n"
// 	  			+ " a.Tracker=b.Tracker,a.callsourceref = b.callsourceref ,a.state=b.State,a.ageing=b.AGING,   \r\n"
// 	  			+ " a.Ageing_HHMM = b.Aging_HHMM,a.HNI=b.HNI,a.prodcode=b.ProdCode,a.nri=b.NRI,a.applicationno=b.ApplicationNo , a.policyno=b.PolicyNo , a.Mapp_Flag = 'TPP RESOLVE',a.current_status = 'TPP RESOLVE POOL'   \r\n"
// 	  			+ " from [payout].[dbo].[tbl_Nbr] a, [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr] b\r\n"
// 	  			+ " where a.policyno=b.PolicyNo and a.Mapp_Flag = 'TPP' and a.Current_Status = 'THIRD PARTY PAYMENT POOL'");
//
// 	  	  
//		jdbctemplate.update(
//				"update a set a.policyno=b.contractno,a.[assign id]=b.assigneeid,a.[assign name]=b.assigneename,a.contractClient_Number=b.clientnumber, \r\n"
//						+ "a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer fullname]=b.custfullname, \r\n"
//						+ "a.ContractCust_indicator=b.custindicator,a.ContractDate_of_death=b.dateofdeath,a.prodcode=b.ProductCode, \r\n"
//						+ "a.ContractStat_Code=b.StatCod,a.Mapp_Flag='DATAENTRY' , a.Current_Status='DATAENTRY POOL' from  [payout].[dbo].[tbl_Nbr] a,  [Nbr_payout_contract_level_BO] b  \r\n"
//						+ "where a.policyno = b.contractno and b.policystatus in ('DC','PO','PS','WD')");
//		  
////		new logics = jrr suspenseamount 0 aasel trr 'Amount Zero' Reamrk madhe havi
////		If Policy Status column is “IF” - Remark Column will be updated as “Inforce”			
////		policystatus in ('HF','NL','DC','CL','NPS') hya nastil trr tya directly call
// 
////		 policystatus in ('DC','PO','PS','WD') hya nastil trr tya directly call
////		 CSU Asel tr bulk assignment closure and bulk assignment creation 
////		 Other than CSU Bulk call closure aani Bulk Assignment Closure
//// 		 CSU aasel aani Policy status  NBR wale aastil trr Assignment ch honar amount nasel tri 
//		
//		jdbctemplate.update(
//				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
//						+ " , a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
//						+ " a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept,  \r\n"
//						+ " a.Mapp_Flag='Web-Eft', a.current_status='WEB EFT POOL' from [payout].[dbo].[tbl_nbr] a,[payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b where a.policyno=b.Contract_Number"
//						+ " and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date >= FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and Receipt_Date <  GETDATE() and b.Cheque_Type not in ('ICICI-HF','MRTL-NL', 'MRTL-DC', 'MRTL-CL') and b.Cheque_Type not like '%NPS%'");
//
//		
////		jdbctemplate.update(
////				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b.Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type\r\n"
////				+ ", a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,\r\n"
////				+ "a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept,\r\n"
////				+ "a.Remark='Omni Check / Proof' from [payout].[dbo].[tbl_Nbr] a,[payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b where a.policyno=b.Contract_Number and \r\n"
////				+ "b.Pay_Type in ('3','7','6','B','C') and Receipt_Date < FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd') and b.Cheque_Type not in ('ICICI-HF','MRTL-NL', 'MRTL-DC', 'MRTL-CL') and b.Cheque_Type not like '%NPS%' ");
////	
//		
//		jdbctemplate.update(
//				"UPDATE a " +
//				"SET a.CollectionReceipt_Date = CONVERT(VARCHAR(10), TRY_CONVERT(DATE, b.Receipt_Date, 105), 120), " +
//				"    a.CollectionReceipt_Number = b.Receipt_Number, " +
//				"    a.[customer fullname] = b.Cust_Full_Name, " +
//				"    a.PAY_TYPE = b.Pay_Type, " +
//				"    a.CollectionOrig_Amount = b.Orig_Amount, " +
//				"    a.collection_cheque_number = b.Cheque_Number, " +
//				"    a.collection_cheque_date = CONVERT(VARCHAR(10), TRY_CONVERT(DATE, b.Cheque_Date, 105), 120), " +
//				"    a.CollectionCheque_Type = b.Cheque_Type, " +
//				"    a.CollectionBank_Code = b.Bank_Code, " +
//				"    a.CollectionMoney_Realization_Date = CONVERT(VARCHAR(10), TRY_CONVERT(DATE, b.Money_Realization_Date), 120), " +
//				"    a.collection_Reverse_Rept = b.Reverse_Rept, " +
//				"    a.Mapp_Flag = 'Web-Eft', " +
//				"    a.current_status = 'WEB EFT POOL' " +
//				"FROM [payout].[dbo].[tbl_nbr] a " +
//				"JOIN [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b " +
//				"  ON a.policyno = b.Contract_Number " +
//				"WHERE b.Pay_Type IN ('3','7','6','B','C') " +
//				"  AND TRY_CONVERT(DATE, b.Receipt_Date, 105) >= DATEADD(DAY,-150,GETDATE()) " +
//				"  AND TRY_CONVERT(DATE, b.Receipt_Date, 105) < GETDATE() " +
//				"  AND b.Cheque_Type NOT IN ('ICICI-HF','MRTL-NL','MRTL-DC','MRTL-CL') " +
//				"  AND b.Cheque_Type NOT LIKE '%NPS%'"
//				);
//		
//		
//		jdbctemplate.update("update a set a.Remark = 'Omni Check / Proof' from [payout].[dbo].[tbl_Nbr] a,[payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b \r\n"
//				+ "	where b.Pay_Type not in ('3','7','6','B','C') and a.policyno=b.Contract_Number ");
//
////		21. If PayType has (C,3,6,7,B) Remarks will be updated to “Web Case-EFT PAYMENT”. and other than those mentioned will be updated as “Omni Check / Proof”
//		
//		
//		jdbctemplate.update("update a set a.tot_Ele_DisbursalDate=b.DisbursalDate, a.authDate=b.AuthDate, \r\n"
//				+ "a.PaymentReason=b.PaymentReason,a.StatusDecision=b.StatusDecision ,a.PRN_NUMBER = b.PRN\r\n"
//				+ "from tbl_Nbr a, tbl_TotElectronic b\r\n"
//				+ "where  b.AuthDate = (SELECT MAX(AuthDate) FROM tbl_TotElectronic) and a.policyno = b.ContractNo ");
// 
//		jdbctemplate.update(" update tbl_Nbr set Mapp_Flag = 'ReversalY' , Current_Status = 'REVERSAL REPROCESS POOL' where tot_Ele_DisbursalDate = 'PRN REVERSED'");
//
//		jdbctemplate.update("update tbl_Nbr set Remark = 'Amount Zero' where ContractSuspence_amount = '0'");
//
//		
//		jdbctemplate.update(
//				"UPDATE [payout].[dbo].[tbl_Nbr] SET recvddatedateformat = convert(nvarchar, getdate(), 105) where upl_date =convert(nvarchar, getdate(), 23)");
//		
//		//System.out.println("Executed");
//		
//		return false;
//	}

	@Override
	public List<String> exportFetchFileName() {
		return jdbctemplate.queryForList( // export file
				"select [filename] from [payout].[dbo].[tbl_NBRExportFile] where flag = 'Y' order by filename",
				String.class);
	}

	@Override
	public List<NbrModel> MISExport(String startdate, String enddate) {
		final String query = " select recvddatedateformat,CONVERT(varchar, GETDATE(),23) as calllogdate,calltype,subtype,callcategory, \r\n"
				+ " callid,policyno,owner,callsource,location1,state,custid,applicationno,expectedclosuredatetime, \r\n"
				+ " days,'>15 Days',ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,[customer fullname], \r\n"
				+ " CollectionCheque_Type,ContractPolicy_status,holdReason,holdDate, PRN_NUMBER,tot_Ele_PayDate,authDate, \r\n"
				+ " tot_Ele_DisbursalDate,'reprocessPRN','reprocess creation date',authDate, \r\n"
				+ " tot_Ele_DisbursalDate,'AssignmentRemark',Remark,'Call close date','Cordys Hold case','Assignment date', \r\n"
				+ " holdcallid,holdowner,tot_Ele_DisbursalStatus,'Channel' , current_status from [payout].[dbo].[tbl_Nbr] where upl_date between '"
				+ startdate + "'and '" + enddate + "'";

		return jdbctemplate.query(query, new ResultSetExtractor<List<NbrModel>>() {
			@Override
			public List<NbrModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NbrModel> studentList = new ArrayList<NbrModel>();
				while (rs.next()) {
					NbrModel student = new NbrModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9),
							rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14),
							rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19),
							rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24),
							rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28), rs.getString(29),
							rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33), rs.getString(34),
							rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38), rs.getString(39),
							rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43), rs.getString(44));

					studentList.add(student);
				}
				return studentList;
			}
		});
	}

//	@Override
//	public List<NbrModel> MISExport(String startdate, String enddate) {
//		final String query = " select recvddatedateformat,CONVERT(varchar,GETDATE(),23) calllogdate,calltype,subtype,callcategory,\r\n"
//				+ "callid,policyno,owner,callsource,location1,state,custid,applicationno,expectedclosuredatetime,\r\n"
//				+ "days,'>15 Days' dayageing,ageing,escage,tatstatus,recvdby,callsourceref,prodcode,nri,\r\n"
//				+ "callalerts,ContractCust_indicator,ContractPolicy_status,'**' blank,holdReason,holdDate,\r\n"
//				+ "PRN_NUMBER,tot_Ele_PayDate,authDate,tot_Ele_DisbursalDate,current_status,\r\n"
//				+ "'' reprocessprn,'' reprocessdate,authDate authdate2,tot_Ele_DisbursalDate disbursaldate2,\r\n"
//				+ "Remark finalremark,'' callclosedate,Assignement_date assignmentdate,\r\n"
//				+ "'' beyond5days,'' above15days,Ageing_HHMM,tot_Ele_DisbursalStatus,PaymentReason,\r\n"
//				+ "Assignement_date assignmentdate2,Remark assignmentremark,\r\n"
//				+ "holdcallid,holdowner,holdDate holddate2,agentid,'Channel' channel,current_status\r\n"
//				+ "from payout.dbo.tbl_Nbr\r\n"
//				+ "where cast(upl_date as date) between '\"+startdate+\"' and '\"+enddate+\"'";
//
// 
//		return jdbctemplate.query(query, new ResultSetExtractor<List<NbrModel>>() {
//			@Override
//			public List<NbrModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<NbrModel> studentList = new ArrayList<NbrModel>();
//				while (rs.next()) {
//					NbrModel student = new NbrModel(
//							rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),
//							rs.getString(6),rs.getString(7),rs.getString(8),rs.getString(9),rs.getString(10),
//							rs.getString(11),rs.getString(12),rs.getString(13),rs.getString(14),rs.getString(15),
//							rs.getString(16),rs.getString(17),rs.getString(18),rs.getString(19),rs.getString(20),
//							rs.getString(21),rs.getString(22),rs.getString(23),rs.getString(24),rs.getString(25),
//							rs.getString(26),rs.getString(27),rs.getString(28),rs.getString(29),rs.getString(30),
//
//							rs.getString(31),rs.getString(32),rs.getString(33),rs.getString(34),rs.getString(35),
//							rs.getString(36),rs.getString(37),rs.getString(38),rs.getString(39),rs.getString(40),
//							rs.getString(41),rs.getString(42),rs.getString(43),rs.getString(44),rs.getString(45),
//							rs.getString(46),rs.getString(47),rs.getString(48),rs.getString(49),rs.getString(50),
//							rs.getString(51),rs.getString(52),rs.getString(53),rs.getString(54),rs.getString(55)
//							);
//
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//	}	

	@Override
	public List<NbrModel> bulkAssCreationfile(String startdate, String enddate) {

		final String query = "SELECT callid, CASE WHEN callsource = 'SPC' THEN 'CustomerService'  \r\n"
				+ "  WHEN callsource IN ('CSU-Corres', 'IT','Branch') THEN 'CustomerService' \r\n"
				+ "  WHEN callsource = 'SRU' THEN 'CustomerService' \r\n"
				+ "  WHEN callsource = 'CLAIMS' THEN 'Claims' \r\n"
				+ "  WHEN callsource = 'Central Misselling' THEN 'CustomerService' END AS AssigneeGroup, \r\n"
				+ "  CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'CSU-Corres' ELSE callsource END AS SubGroup,\r\n"
				+ "  CASE WHEN callsource IN ('CSU-Corres', 'IT') THEN 'Team Email' ELSE callsource END AS Assignee,\r\n"
				+ "  SPAARCREMARKS, CASE WHEN callsource IN ('SPC', 'CSU-Corres', 'IT', 'SRU', 'CLAIMS', 'Central Misselling') THEN 'J2' ELSE 'J2' END AS Decision,\r\n"
				+ "  policyno FROM [payout].[dbo].[tbl_Nbr] WHERE Mapp_Flag='DiscrepancyY' \r\n"
				+ "  and callsource in ('SPC', 'SRU','IGMS','IT','Branch','CSU-Corres','Central Misselling')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<NbrModel>>() {
			@Override
			public List<NbrModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NbrModel> studentList = new ArrayList<NbrModel>();
				while (rs.next()) {
					NbrModel student = new NbrModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6), rs.getString(7));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<NbrModel> bulkAssClosurefile(String startdate, String enddate) {

		jdbctemplate.update(" update [payout].[dbo].[tbl_Nbr] \r\n"
				+ " set SPAARCREMARKS = Discrepancy_Remark  where Discrepancy_Remark is not null and Discrepancy_Remark !=''");

		final String query = "select callid,'COPS','Finops-Payouts','Finops-Payouts', Discrepancy_Remark,'PDR'from [payout].[dbo].[tbl_Nbr] where  \r\n"
				+ "  Mapp_Flag = 'DiscrepancyY' AND  Current_Status = 'DISCREPANCY POOL' and  upl_date between '"
				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<NbrModel>>() {
			@Override
			public List<NbrModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NbrModel> ExportList = new ArrayList<NbrModel>();
				while (rs.next()) {
					NbrModel student = new NbrModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5), rs.getString(6));

					ExportList.add(student);
				}
				return ExportList;
			}
		});

	}

	@Override
	public List<NbrModel> BulkCallCloseExport(String startdate, String enddate) {

		final String query = "SELECT callid, \r\n"
				+ " CASE WHEN tot_Ele_DisbursalDate is not null and tot_Ele_DisbursalDate !='PRN REVERSED' \r\n"
				+ " THEN CONCAT('Payment processed with PRN ',PRN_NUMBER , ' through ', PAY_TYPE,' mode and same has been successfully processed on ',tot_Ele_DisbursalDate ) END AS CloseDesc,\r\n"
				+ " CASE WHEN tot_Ele_DisbursalDate is not null and tot_Ele_DisbursalDate !='PRN REVERSED' THEN 'Query Processed' END AS ClosureType,\r\n"
				+ " CASE WHEN days > '10' THEN 'Delay in Assignment closure' else '' END AS DefectReason \r\n"
				+ " FROM tbl_Nbr WHERE tot_Ele_DisbursalDate is not null and tot_Ele_DisbursalDate !='PRN REVERSED' and PRN_NUMBER != '' ";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<NbrModel>>() {
			@Override
			public List<NbrModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NbrModel> studentList = new ArrayList<NbrModel>();
				while (rs.next()) {
					NbrModel student = new NbrModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4));

					studentList.add(student);
				}
				return studentList;
			}
		});

	}
	
	@Override
	public List<NbrModel> NBR_SplitFile(String startdate, String enddate) {
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Hold_Flag = NULL;");
		
		jdbctemplate.update("update a set a.Hold_Flag='Y' from  NBR_Basetable a,holdfile b where a.Policyno=b.[contract no]");
		
//		jdbctemplate.update("UPDATE a SET a.Final_Remarks = 'Split' FROM NBR_Basetable a WHERE a.Receipt_Number IS NOT NULL AND a.PAY_TYPE IN ('3','B','C','6','7') \r\n"
//				+ "AND a.CollectionReceipt_Date  >= DATEADD(DAY, -150, GETDATE()) AND a.PolicyNo IN (SELECT PolicyNo FROM NBR_Basetable WHERE Receipt_Number \r\n"
//				+ "IS NOT NULL GROUP BY PolicyNo HAVING COUNT(DISTINCT CollectionReceipt_Number) > 1)");
		
		
//		jdbctemplate.update("UPDATE a SET a.Final_Remarks = 'Split' FROM NBR_Basetable a INNER JOIN (SELECT Contract_Number FROM "
//				+ "Nbr_Payout_Collection_Prompt_freelook WHERE Pay_Type IN ('3','B','C','6','7') AND Receipt_Date >= DATEADD(DAY, -150, GETDATE()) "
//				+ "GROUP BY Contract_Number HAVING COUNT(DISTINCT Receipt_Number) > 1) b ON a.PolicyNo = b.Contract_Number where Amount != '0' ");
		
		jdbctemplate.update("UPDATE a SET a.Final_Remarks='Split' FROM NBR_Basetable a INNER JOIN (SELECT Contract_Number FROM Nbr_Payout_Collection_Prompt_freelook WHERE Pay_Type IN ('3','B','C','6','7') AND Receipt_Date>=DATEADD(DAY,-150,GETDATE()) GROUP BY Contract_Number HAVING COUNT(DISTINCT Receipt_Number)>1) b " +
				"ON a.PolicyNo=b.Contract_Number " +
				"WHERE a.Amount<>'0' AND a.Policy_status<>'IF'");
		
		jdbctemplate.update("truncate table [dbo].[NBR_Splitcases] ");
		
//		String sql =
//				"SELECT Subtype,Callcategory,Callid,Policyno,Callsource,Custid,Application_no AS ApplicationNo, "+
//				"Close_Desc AS CallDesc,Amount AS PolicyAmount,AssigneeName AS OwnerName, "+
//			   " Policy_Status AS PolicyStatus FROM NBR_Basetable where Final_Remarks='Split' and  Hold_Flag is null";
		
		jdbctemplate.update 
			    ("WITH CTE AS ( " +
			    "SELECT *, ROW_NUMBER() OVER (PARTITION BY Contract_Number ORDER BY Receipt_Date DESC) AS RN " +
			    "FROM Nbr_Payout_Collection_Prompt_freelook ) " +
			    "UPDATE CTE " +
			    "SET [Count] = RN");
		
		jdbctemplate.update(
			    "UPDATE A SET A.Authcode = A.Cheque_Number + UPPER("
			    + "RIGHT('0' + CONVERT(VARCHAR(2), DAY(TRY_CONVERT(DATE, A.Receipt_Date, 6))), 2) "
			    + "+ LEFT(DATENAME(MONTH, TRY_CONVERT(DATE, A.Receipt_Date, 6)), 3) "
			    + "+ CONVERT(VARCHAR(4), YEAR(TRY_CONVERT(DATE, A.Receipt_Date, 6)))) "
			    + "FROM Nbr_Payout_Collection_Prompt_freelook A "
			    + "INNER JOIN NBR_Basetable B ON A.Contract_Number = B.PolicyNo");
		
		jdbctemplate.update("UPDATE a SET a.Amount1=b.Orig_Amount,a.Authcode1=b.Authcode,a.ChequeType1=b.Cheque_Type FROM NBR_Basetable a "
				+ "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=1");
		
        jdbctemplate.update("UPDATE a SET a.Amount2=b.Orig_Amount,a.Authcode2=b.Authcode,a.ChequeType2=b.Cheque_Type FROM NBR_Basetable a "
		        + "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=2");

        jdbctemplate.update("UPDATE a SET a.Amount3=b.Orig_Amount,a.Authcode3=b.Authcode,a.ChequeType3=b.Cheque_Type FROM NBR_Basetable a "
        		+ "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=3");

        jdbctemplate.update("UPDATE a SET a.Amount4=b.Orig_Amount,a.Authcode4=b.Authcode,a.ChequeType4=b.Cheque_Type FROM NBR_Basetable a "
        		+ "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=4");

        jdbctemplate.update("UPDATE a SET a.Amount5=b.Orig_Amount,a.Authcode5=b.Authcode,a.ChequeType5=b.Cheque_Type FROM NBR_Basetable a "
        		+ "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=5");

        jdbctemplate.update("UPDATE a SET a.Amount6=b.Orig_Amount,a.Authcode6=b.Authcode,a.ChequeType6=b.Cheque_Type FROM NBR_Basetable a "
        		+ "INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno=b.Contract_Number WHERE b.Count=6");
		
        jdbctemplate.update(
        	    "UPDATE NBR_Basetable SET "
        	    + "NMCode1 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType1), "
        	    + "NMCode2 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType2), "
        	    + "NMCode3 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType3), "
        	    + "NMCode4 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType4), "
        	    + "NMCode5 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType5), "
        	    + "NMCode6 = (SELECT TOP 1 NMCode FROM NMCodeMaster WHERE ChequeType = NBR_Basetable.ChequeType6)");
        
       
        jdbctemplate.update 
 	   ("INSERT INTO [dbo].[NBR_Splitcases] " +
 	    "(Subtype,CallCategory,CallId,PolicyNo,CustId,OwnerName,PolicyAmount,PolicyStatus,CallDesc,Amount1, Authcode1, ChequeType1, NMCode1, PRN1, " +
 	    " Amount2, Authcode2, ChequeType2, NMCode2, PRN2, Amount3, Authcode3, ChequeType3, NMCode3, PRN3 , " +
 	    " Amount4, Authcode4, ChequeType4, NMCode4, PRN4, Amount5, Authcode5, ChequeType5, NMCode5, PRN5, Amount6, Authcode6, ChequeType6, NMCode6, PRN6) " +
 	    "SELECT b.Subtype,b.Callcategory,b.Callid,b.Policyno,b.Custid,b.AssigneeName,b.Amount,b.Policy_Status,b.Close_Desc,b.Amount1,b.Authcode1,b.ChequeType1,b.NMCode1,b.PRN1, " +
 	    "b.Amount2,b.Authcode2,b.ChequeType2,b.NMCode2,b.PRN2,b.Amount3,b.Authcode3,b.ChequeType3,b.NMCode3,b.PRN3 , " +
 	    "b.Amount4, b.Authcode4, b.ChequeType4, b.NMCode4, b.PRN4, b.Amount5, b.Authcode5, b.ChequeType5, b.NMCode5, b.PRN5, b.Amount6, b.Authcode6, b.ChequeType6, b.NMCode6, b.PRN6 " +
 	    "FROM NBR_Basetable b " +
 	    "WHERE b.Final_Remarks='Split' " +
 	    "AND b.Hold_Flag IS NULL " +
 	    "AND CAST(b.Recdate AS DATE) BETWEEN '" + startdate + "' AND '" + enddate + "' " +
 	    "AND NOT EXISTS ( " +
 	    "SELECT 1 FROM NBR_Splitcases s " +
 	    "WHERE s.CallId = b.CallId " +
 	    ")");
        
        String sql =
			    "SELECT Subtype, Callcategory, Callid, Policyno, Callsource, Custid,Application_no AS ApplicationNo, Close_Desc AS CallDesc, " +
			    "Amount AS PolicyAmount, AssigneeName AS OwnerName,Policy_Status AS PolicyStatus ,AUTH_DATE ,Amount1, Authcode1, ChequeType1, NMCode1, PRN1,"
			    + " Amount2, Authcode2, ChequeType2, NMCode2, PRN2, Amount3, Authcode3, ChequeType3, NMCode3, PRN3 ,"
			    + "Amount4, Authcode4, ChequeType4, NMCode4, PRN4, Amount5, Authcode5, ChequeType5, NMCode5, PRN5, Amount6, Authcode6, ChequeType6, NMCode6, PRN6 FROM NBR_Basetable " +
			    "WHERE Final_Remarks = 'Split' AND Hold_Flag IS NULL AND CAST(Recdate AS DATE) BETWEEN '" + startdate + "' AND '" + enddate + "'";
		
		System.out.println(" "+sql);
			
//		String query = "SELECT Subtype,Callcategory,Callid,Policyno,Callsource,Custid,Application_no,"
//				+ "Close_Desc AS CallDesc,Amount AS PolicyAmount,AssigneeName AS OwnerName,"
//				+ "Policy_Status AS PolicyStatus FROM NBRFreshcasesFile a "
//				+ "WHERE a.Final_Remarks='Split' "
//				+ "AND NOT EXISTS (SELECT 1 FROM holdfile b WHERE b.[contract no]=a.Policyno)";
		
		
		List<NbrModel> list = jdbctemplate.query(sql, new BeanPropertyRowMapper<>(NbrModel.class));

		return list;
	}

	@Override
	public List<NbrModel> NBRFreshcasesFile(String startdate, String enddate) {
		
		String sql =
				"SELECT FORMAT(TRY_CONVERT(date,Recdate),'dd-MMM-yy') AS recvddatedateformat, " +
				"FORMAT(TRY_CONVERT(date,Calllogdate),'dd-MMM-yy') AS calllogDate, " +
				"Calltype, Subtype, Callcategory, Callid, Policyno, Owner, Callsource, Location1, State, " +
				"Custid, Application_no AS applicationno, Days, Day_Ageing AS dayAgeing, Agentid AS agentid, " +
				"Final_Remarks AS finalRemark, Third_Party_Case AS thirdPartyCase, PB_cases AS pbCases, " +
				"AssigneeName, CollectionReceipt_Number, pAY_TYPE, CollectionReceipt_Date, " +
				"CollectionOrig_Amount, Collection_cheque_number, CollectionCheque_Type, " +
				"BankCode AS bankcode, Amount, Final_Amount AS finalAmount, " +
				"Medical_charges AS medicalCharges, Medical_Flag AS medicalFlag, Medical, " +
				"Policy_Status AS contractPolicy_status, AUTH_DATE AS authDate, " +
				"NM_code , Close_Desc AS closeDesc, Hold_Reason AS holdReason, " +
				"PRN, Remarks as remark, Assignment_Remark AS assignmentRemark, " +
				"Cordy_PRN AS Cordyprn, Current_Status, " +
				"ClientId AS vendor,ClientIndicator as vendor2, " +
				"Account_no AS accountNo, IFSC_CODE AS ifscCode, " +
				"Mode, Re1_checking AS re1Checking, STP , Cordy_NM_code " +
				"FROM NBR_Basetable " +
				"ORDER BY TRY_CONVERT(date, CollectionReceipt_Date) DESC";
		
		
//		String sql ="";
		
		
		List<NbrModel> list = jdbctemplate.query(sql, new BeanPropertyRowMapper<>(NbrModel.class));

		return list;
	}

	@Override
	public List<NbrModel> NBRnewMISFile(String startdate, String enddate) {

		String query = "SELECT FORMAT(TRY_CONVERT(date, Recdate),'dd-MMM-yy') AS recvddatedateformat, "

				+ "FORMAT(TRY_CONVERT(date, Calllogdate),'dd-MMM-yy') AS Calllogdate, "

				+ "Calltype, Subtype, Callcategory, Callid, Policyno, Owner, Callsource, Location1, State, Custid, "
				+ "Application_no AS applicationno, "
				+ "FORMAT(TRY_CONVERT(date, Expectedclosuredate),'dd-MMM-yy') AS expectedclosuredatetime, "

				+ "Days, Day_Ageing AS dayAgeing, Ageing, ESC_Age AS escage, TAT_Status AS tatstatus, "
				+ "Recvdby, Callsourceref, Prodcode, Nri, "

				+ "Policy_Status AS contractPolicy_status, Amount, Hold_Reason AS holdReason, "
				+ "FORMAT(TRY_CONVERT(date, HOLD_RELEASE_DATE),'dd-MMM-yy') AS holdDate, "

				+ "PRN, Medical_charges AS medicalCharges, Medical_Flag AS medicalFlag, Final_Amount AS finalAmount, "
				+ "Mail_received AS medicalMailReceived, AUTH_DATE AS authDate, "
				+ "DISBURSAL_DATE AS disbursalDate, Remarks, Final_Remarks AS finalRemark, "

				+ "FORMAT(TRY_CONVERT(date, Call_close_Assignment_date),'dd-MMM-yy') AS callCloseDate, Third_Party_Case AS thirdPartyCase, "
				+ "DELAY_REASON AS delayReason, " + "Disbursal_status AS disbursalStatus, IPRU, "

				+ "FORMAT(TRY_CONVERT(date, Assignment_date),'dd-MMM-yy') AS assignmentDate, "

				+ "Assignment_Remark AS assignmentRemark, "
				+ "Hold_call_id_1 AS holdcallid1, Hold_Ownership_1 AS holdowner1, "
				+ "FORMAT(TRY_CONVERT(date, Hold_Date_1),'dd-MMM-yy') AS holdDate1, "

				+ "Call_Received_By_1 AS callReceivedBy1, " + "STP, Mode2, Agent_Code AS agentCode, "
				+ "PB_cases AS pbCases, Account_no AS accountNo, IFSC_CODE AS ifscCode, NM_code AS nmCode, Mode, "
				+ "Re1_checking AS re1Checking, Ownership, First_Remark AS firstRemark, Last_Remark AS lastRemark ,Hold_Flag "

				+ "FROM [dbo].[tbl_Nbr_newMISExport] "
				+ "ORDER BY TRY_CONVERT(date, Recdate) ASC ";

		List<NbrModel> list = jdbctemplate.query(query, new BeanPropertyRowMapper<>(NbrModel.class));

		return list;
	}

	@Override
	public boolean exeQuery() {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

		Date date1 = Calendar.getInstance().getTime();
		DateFormat Formatter1 = new SimpleDateFormat("dd-MMM-yy");
		//String today1 = Formatter.format(date);
		String today1 = Formatter1.format(date1);
		
		jdbctemplate.update("INSERT INTO [payout].[dbo].[tbl_Nbr_newMISExport] "
				+ "(Calllogdate, Calltype, Subtype, Callcategory, Callid, Policyno, Owner, "
				+ "Callsource, Location1, State, Application_no, Recvdby, Callsourceref, "
				+ "Prodcode, Nri, Agent_Code) "
				+ "SELECT recvddatedateformat, calltype, subtype, callcategory, callid, "
				+ "policyno, owner, callsource, location1, state, applicationno, recvdby, "
				+ "callsourceref, prodcode, nri, agentid FROM [payout].[dbo].[cncfile] c "
				+ "WHERE subtype = 'New Business Refund' AND owner LIKE '%Finops%Payout%' "
				+ "AND callsource NOT IN ('Legal','SRU') AND prodcode NOT LIKE '%G%' " + "AND NOT EXISTS ( "
				+ "SELECT 1 FROM [payout].[dbo].[tbl_Nbr_newMISExport] s WHERE s.Callid = c.callid "
				+ ")");

		jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Previous_Hold_Flag = CASE WHEN Hold_Flag='Y' THEN N'Y - ' + UPPER(FORMAT(GETDATE(),'dd-MMM-yy')) ELSE Hold_Flag END;");
		
		jdbctemplate.update("update a set a.Expectedclosuredate=b.expectedclosuredatetime,a.Ageing=b.ageing,a.ESC_Age=b.escage,a.TAT_Status=b.tatstatus from tbl_Nbr_newMISExport a,cncfile b where a.callid=b.callid");
		
		jdbctemplate.update("update [payout].[dbo].[tbl_Nbr_newMISExport] set upl_date='" + today + "' ,Recdate ='" + today1 + "' where upl_date is null");

		jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Recdate = REPLACE(CONVERT(varchar(9), TRY_CONVERT(date, Recdate), 6), ' ', '-')  WHERE TRY_CONVERT(date, Recdate) IS NOT NULL");

		jdbctemplate.update("WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY Callid ORDER BY Callid) AS seq,countif FROM  [payout].[dbo].[tbl_Nbr_newMISExport] ) "
						+ "UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr_newMISExport] where countif!='1'");
		
		jdbctemplate.update("update tbl_Nbr_newMISExport set Back_Remark_Flag= null");

	    jdbctemplate.update("update tbl_Nbr_newMISExport set Back_Remark_Flag='Y' where Final_Remarks='Payment processed/Disbursal-pending'");
		
		// Update Remarks for PB Cases based on Agent_Code
		jdbctemplate.update("UPDATE mis SET mis.[PB_cases]='PB' FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis "
				+ "JOIN [payout].[dbo].[NBR_PB_AGENTID] pb "
				+ "ON LTRIM(RTRIM(mis.Agent_Code)) = LTRIM(RTRIM(pb.AgentID))");

		// Update assignement date
	//	jdbctemplate.update("UPDATE mis SET mis.Assignment_date = abd.DateAssign, mis.Assignment_remark = abd.Notes_by_Assignor FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN [payout].[dbo].[Nbr_Assignedby_Data] abd ON mis.Callid = abd.CallID");

		 
		// update first remark
		String morningQuery = "UPDATE mis SET mis.First_Remark = cs.STATUS "
				+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN "
				+ "(SELECT Callid, MAX(STATUS) AS STATUS FROM [payout].[dbo].[Cordys_Status_Details_Nbr] "
				+ "GROUP BY Callid) cs ON mis.Callid = cs.CALLID WHERE mis.First_Remark IS NULL";

		jdbctemplate.update(morningQuery);
       
		// update last remark
		String eveningQuery = "UPDATE mis SET mis.Last_Remark = cs.STATUS "
				+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN "
				+ "(SELECT Callid, MAX(STATUS) AS STATUS FROM [payout].[dbo].[Cordys_Status_Details_Nbr] "
				+ "GROUP BY Callid) cs ON mis.Callid = cs.CALLID WHERE mis.First_Remark IS NOT NULL";

		jdbctemplate.update(eveningQuery);

		// Update CustID, Policy_Status, Amount from contract level BO
		jdbctemplate.update("UPDATE mis SET mis.Custid = bo.clientnumber, mis.Policy_Status = bo.policystatus, "
				+ "mis.Amount = bo.suspenseamount FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis "
				+ "JOIN [payout].[dbo].[Nbr_payout_contract_level_BO] bo "
				+ "ON LTRIM(RTRIM(mis.Policyno)) = LTRIM(RTRIM(bo.contractno))");

		// Update Mode2, CollectionReceiptDate, PayType - EFT cases
		jdbctemplate.update("UPDATE a SET a.Mode2 = 'EFT' FROM [payout].[dbo].[tbl_Nbr_newMISExport] a "
				+ "JOIN [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b "
				+ "ON a.Policyno = b.Contract_Number WHERE b.Pay_Type IN ('3','B','C','6','7') "
				+ "AND b.Receipt_Date IS NOT NULL AND DATEDIFF(DAY, b.Receipt_Date, GETDATE()) <= 150");

		jdbctemplate.update("UPDATE a SET " + "a.Mode2 = 'Non EFT',a.Remarks = 'Omni Check / Proof' "
				+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] a "
				+ "JOIN [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b "
				+ "ON a.Policyno = b.Contract_Number " + "WHERE b.Pay_Type NOT IN ('3','7','6','B','C')");

		// Update Remarks for Third Party Case
		jdbctemplate.update(
				"UPDATE a SET a.Remarks = 'Third Party Case', a.Third_Party_Case = 'Third Party' FROM [payout].[dbo].[tbl_Nbr_newMISExport] a JOIN [payout].[dbo].[Third_Party_Payment_Data_Nbr_New] b ON a.Policyno = b.Chdrno ");

		jdbctemplate.update("UPDATE a SET a.STP = CASE WHEN b.STP_FLAG = 'Y' THEN 'STP' ELSE a.STP END, "
				+ "a.First_Remark = CASE WHEN b.STP_FLAG = 'Y' THEN 'STP CASE' " + "   ELSE ISNULL(b.STATUS, '-') END, "
				+ "a.PRN = ISNULL(b.PRN_No, '-'), " + "a.NM_code = ISNULL(b.NMCODE, '-'), "
				+ "a.Account_no = ISNULL(b.BANK_ACCOUNT_NO, '-'), " + "a.IFSC_CODE = ISNULL(b.IFSC_CODE, '-'), "
				+ "a.[Medical_charges] = b.[MEDICAL_CHARGES], " + "a.Medical_Flag = b.[MEDICAL_CHARGES_APPLICABLE] "
				+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] a "
				+ "LEFT JOIN [payout].[dbo].[Cordys_Status_Details_Nbr] b "
				+ "ON LTRIM(RTRIM(a.Callid)) = LTRIM(RTRIM(b.CALLID))");
		
	    jdbctemplate.update(
				    "UPDATE m SET m.PRN = p.PRN FROM tbl_Nbr_newMISExport m INNER JOIN Nbr_PRN_Upload p ON LTRIM(RTRIM(m.CallID)) = LTRIM(RTRIM(p.CallID)) WHERE p.PRN IS NOT NULL AND LTRIM(RTRIM(p.PRN)) <> ''");

		jdbctemplate.update(
				"update a set a.Call_close_Assignment_date = b.ClosedDate from tbl_Nbr_newMISExport a,Nbr_CallClosed_Today b where a.Callid=b.CallID");

		jdbctemplate.update("update tbl_Nbr_newMISExport set Hold_Real_Flag=null");

		jdbctemplate.update(
				"UPDATE a SET a.Hold_Real_Flag='Y' FROM tbl_Nbr_newMISExport a WHERE a.Hold_Flag='Y' AND NOT EXISTS (SELECT 1 FROM holdfile h WHERE h.[contract no]=a.Policyno);");

		jdbctemplate.update("update tbl_Nbr_newMISExport set Hold_Flag=null");

		jdbctemplate.update(
				"update a set a.Hold_Reason=b.source,a.HOLD_RELEASE_DATE=b.[hold date],a.Hold_call_id_1=b.[call id],a.Hold_Ownership_1=b.department,a.Call_Received_By_1=b.recvdby,a.Hold_Date_1=b.[hold date],a.Hold_Flag='Y' from tbl_Nbr_newMISExport a,holdfile b where a.Policyno=b.[contract no]");

//		jdbctemplate.update(
//			    "UPDATE a SET a.Hold_Reason=b.source,a.HOLD_RELEASE_DATE=b.[hold date],a.Hold_call_id_1=b.[call id],a.Hold_Ownership_1=b.department,a.Call_Received_By_1=b.recvdby,a.Hold_Date_1=b.[hold date],a.Hold_Flag='Y' " +
//			    "FROM tbl_Nbr_newMISExport a INNER JOIN (SELECT *,ROW_NUMBER() OVER (PARTITION BY [contract no] ORDER BY CASE WHEN source='Call-Log' THEN 1 WHEN source='DOR' THEN 2 END) AS rn FROM holdfile WHERE source IN ('Call-Log','DOR')) b " +
//			    "ON a.Policyno=b.[contract no] WHERE b.rn=1");
		
		// Update Days column
		jdbctemplate
				.update("UPDATE [payout].[dbo].[tbl_Nbr_newMISExport] SET Days = DATEDIFF(day, Recdate, GETDATE())");

		jdbctemplate.update(
				"update tbl_Nbr_newMISExport set tbl_Nbr_newMISExport.Remarks='Call Closed' where tbl_Nbr_newMISExport.callid not in (select callid from cncfile)");

		jdbctemplate.update("INSERT INTO [dbo].[tbl_Nbr_newMISExport_CallClosed] "
				+ "([Recdate],[Calllogdate],[Calltype],[Subtype],[Callcategory],[Callid],[Policyno],[Owner],[Callsource],[Location1],[State],[Custid],[Application_no],[Expectedclosuredate],[Days],[Day_Ageing], "
				+ "[Ageing],[ESC_Age],[TAT_Status],[Recvdby],[Callsourceref],[Prodcode],[Nri],[Call_alerts],[Client_indicator],[Policy_Status],[Amount],[StarColumn],[Hold_Reason],[HOLD_RELEASE_DATE], "
				+ "[PRN],[Medical_charges],[Medical_Flag],[Final_Amount],[Medical],[Mail_received],[REPROCESS_PRN_CREATION_DATE],[AUTH_DATE],[DISBURSAL_DATE],[Remarks],[Final_Remarks], "
				+ "[Call_close_Assignment_date],[Third_Party_Case],[Standard_Remarks],[DELAY_REASON],[Call_closed_Ageing],[Disbursal_status],[IPRU],[Assignment_date],[Assignment_Remark], "
				+ "[Hold_call_id_1],[Hold_Ownership_1],[Hold_Date_1],[Call_Received_By_1],[Hold_call_id_2],[Hold_Ownership_2],[Hold_Date_2],[Call_Received_By_2],[Hold_call_id_3],[Hold_Ownership_3], "
				+ "[STP],[Mode2],[Agent_Code],[PB_cases],[Account_no],[IFSC_CODE],[NM_code],[Mode],[Re1_checking],[Ownership],[First_Remark],[Last_Remark],[countif],[upl_date],[upl_name],Hold_Flag, PB_Flag,Hold_Real_Flag,HoldRemark,FreshFlag,CurrentStatus,Subgroup,callclosedflag,Previous_Hold_Flag,CollectionReceipt_Number,Back_Remark_Flag) "
				+ "SELECT * FROM [payout].[dbo].[tbl_Nbr_newMISExport] WHERE Remarks = 'Call Closed'");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[tbl_Nbr_newMISExport] WHERE Remarks = 'Call Closed'");

		// Update Day_Ageing column based on Days
		jdbctemplate.update("UPDATE [payout].[dbo].[tbl_Nbr_newMISExport] SET "
				+ "Days = DATEDIFF(DAY, Calllogdate, GETDATE()),Day_Ageing = CASE "
				+ "WHEN DATEDIFF(DAY, Calllogdate, GETDATE()) BETWEEN 0 AND 1 THEN '0-1 days' "
				+ "WHEN DATEDIFF(DAY, Calllogdate, GETDATE()) BETWEEN 2 AND 4 THEN '2-4 days' "
				+ "WHEN DATEDIFF(DAY, Calllogdate, GETDATE()) BETWEEN 5 AND 7 THEN '5-7 days' ELSE '>7-Days' END");

		jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[NBR_Basetable]");
		
//		jdbctemplate.update("INSERT INTO [payout].[dbo].[NBR_Basetable] "
//				+ "(Recdate, Calllogdate, Calltype, Subtype, Callcategory, Callid, Policyno, "
//				+ "Owner, Callsource, Location1, State, Application_no, Days, Day_Ageing, Agentid) "
//				+ "SELECT c.Recdate, c.Calllogdate, c.Calltype, c.Subtype, c.Callcategory, c.Callid, "
//				+ "c.Policyno, c.Owner, c.Callsource, c.Location1, c.State, c.Application_no, "
//				+ "c.Days, c.Day_Ageing, c.Agent_Code " + "FROM tbl_Nbr_newMISExport c "
//				+ "WHERE ((c.Recdate=FORMAT(GETDATE(),'dd-MMM-yy')) OR c.Hold_Real_Flag='Y' OR c.Hold_Flag='Y') "
//				+ "AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[NBR_Basetable] s WHERE s.Callid=c.Callid)");
	
		jdbctemplate.update("INSERT INTO [payout].[dbo].[NBR_Basetable] "
		        + "(Recdate, Calllogdate, Calltype, Subtype, Callcategory, Callid, Policyno, "
		        + "Owner, Callsource, Location1, State, Application_no, Days, Day_Ageing, Agentid) "
		        + "SELECT c.Recdate, c.Calllogdate, c.Calltype, c.Subtype, c.Callcategory, c.Callid, "
		        + "c.Policyno, c.Owner, c.Callsource, c.Location1, c.State, c.Application_no, "
		        + "c.Days, c.Day_Ageing, c.Agent_Code "
		        + "FROM tbl_Nbr_newMISExport c "
		        + "WHERE ((c.Recdate = FORMAT(GETDATE(),'dd-MMM-yy')) "
		        + "OR c.Hold_Real_Flag = 'Y' "
		        + "OR c.Hold_Flag = 'Y') "
		        + "AND ISNULL(c.Final_Remarks,'') <> 'Payment processed/Disbursal-pending' "
		        + "AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[NBR_Basetable] s WHERE s.Callid = c.Callid)");

		jdbctemplate.update("update tbl_Nbr_newMISExport set HoldRemark = null");
		
		jdbctemplate.update("update a set a.HoldRemark='Policy on hold' from tbl_Nbr_newMISExport a,holdfile b where a.Policyno=b.[contract no] and b.source='CALL-LOG'");
		
		jdbctemplate.update("update a set a.HoldRemark='Policy on hold_DOR' from tbl_Nbr_newMISExport a,holdfile b where a.Policyno=b.[contract no] and b.source='DOR'");
		
		jdbctemplate.update("INSERT INTO [payout].[dbo].[NBR_Basetable] (Recdate,Calllogdate,Calltype,Subtype,Callcategory,Callid,Policyno,Owner,Callsource,Location1,State,Application_no,Days,Day_Ageing,Agentid) " +
						"SELECT c.Recdate,c.Calllogdate,c.Calltype,c.Subtype,c.Callcategory,c.Callid,c.Policyno,c.Owner,c.Callsource,c.Location1,c.State,c.Application_no,c.Days,c.Day_Ageing,c.Agent_Code " +
						"FROM tbl_Nbr_newMISExport c " +
						"WHERE c.HoldRemark IN ('Policy on hold','Policy on hold_DOR') " +
						"AND NOT EXISTS (SELECT 1 FROM [payout].[dbo].[NBR_Basetable] s WHERE s.Callid = c.Callid)");
		
		
		// Mapping for Freshcases and holdrelease

		 jdbctemplate.update("update a set a.PB_cases='PB' from [NBR_Basetable] a join NBR_PB_AGENTID b on a.Agentid=b.AgentID");

		 jdbctemplate.update("update a set a.Custid=b.clientnumber,a.AssigneeName=b.custfullname,a.Amount=b.suspenseamount,a.Policy_Status=b.policystatus from [NBR_Basetable] a join [Nbr_payout_contract_level_BO] b on a.Policyno=b.contractno");

		 jdbctemplate.update("update a set "
		 + "a.CollectionReceipt_Number=b.Receipt_Number,a.pAY_TYPE=b.Pay_Type,a.CollectionReceipt_Date=b.Receipt_Date,"
		 + "a.CollectionOrig_Amount=b.Orig_Amount,a.Collection_cheque_number=b.Cheque_Number,a.CollectionCheque_Type=b.Cheque_Type,"
		 + "a.BankCode=b.Bank_Code from [NBR_Basetable] a join Nbr_Payout_Collection_Prompt_freelook b on a.Policyno=b.Contract_Number");
		
		 jdbctemplate.update("UPDATE b SET " +
				 "b.Medical_charges = a.MEDICAL_CHARGES, " +
				 "b.Medical_Flag = a.MEDICAL_CHARGES_APPLICABLE, " +
				 "b.Cordy_PRN = a.PRN_NO, " +
				 "b.PRN = a.PRN_NO, " +
				 "b.Current_Status = a.STATUS, " +
				 "b.ClientId = a.VENDOR_POOL_REASON, " +
				 "b.ClientIndicator = a.VENDOR_REMARK, " +
				 "b.Account_no = a.BANK_ACCOUNT_NO, " +
				 "b.IFSC_CODE = a.IFSC_CODE, " +
				 "b.Cordy_NM_code = a.NMCODE, " +
				 "b.STP = a.STP_FLAG, " +
				 "b.Mode = a.PAY_TYPE " +
				 "FROM NBR_Basetable b " +
				 "JOIN Cordys_Status_Details_Nbr a ON b.Callid = a.CALLID");
         
		jdbctemplate.update("UPDATE a SET a.Final_Remarks='Payment processed/Disbursal-pending' FROM tbl_Nbr_newMISExport a INNER JOIN Cordys_Status_Details_Nbr b ON LTRIM(RTRIM(a.CallID))=LTRIM(RTRIM(b.CALLID)) "
				+ "WHERE b.STATUS='PAYMENT AUTHORIZATION DONE' AND a.PRN IS NOT NULL AND LTRIM(RTRIM(a.PRN))<>'' AND ISNULL(a.Final_Remarks,'') NOT IN ('Call closed','Assigned to CSU closure')");
		 
	    jdbctemplate.update("UPDATE NBR_Basetable SET Final_Amount = ISNULL(TRY_CONVERT(decimal(18,2), Amount),0) - ISNULL(TRY_CONVERT(decimal(18,2), Medical_charges),0)");
		
	    jdbctemplate.update("UPDATE a SET a.Hold_Reason=h.source,a.Remarks=CASE WHEN h.source='CALL-LOG'"
				+ " THEN 'Policy on hold' WHEN h.source='DOR'"
				+ " THEN 'Policy on hold_DOR' ELSE a.Remarks END "
				+ "FROM NBR_Basetable a JOIN holdfile h ON a.Policyno=h.[contract no]");

		jdbctemplate.update("UPDATE nb SET nb.NM_code = nm.nmcode FROM NBR_Basetable nb INNER JOIN NMCodeMaster nm ON nm.ChequeType = nb.CollectionCheque_Type");
		
		jdbctemplate.update("UPDATE NBR_Basetable SET AUTH_DATE = CASE WHEN Collection_cheque_number IS NULL OR LTRIM(RTRIM(Collection_cheque_number))='' THEN NULL "
		           + "ELSE CONCAT(Collection_cheque_number, CONVERT(varchar(2), DATEPART(DAY, CollectionReceipt_Date)), UPPER(LEFT(DATENAME(MONTH, CollectionReceipt_Date),3)), CONVERT(varchar(4), DATEPART(YEAR, CollectionReceipt_Date))) END");
		
	//	UPDATE NBR_Basetable
		
		jdbctemplate.update("UPDATE NBR_Basetable "
				+ "SET Final_Remarks = 'Assignee attached' "
		    + "WHERE "
		    + "AssigneeName IS NOT NULL "
		    + "AND LTRIM(RTRIM(AssigneeName)) <> '' "
		    + "AND AssigneeName <> 'ICICI Prudential Life Insurance'");
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Final_Remarks = 'Amount Zero' WHERE Amount = '0'");
		
		jdbctemplate.update("update NBR_Basetable set Final_Remarks='Incorrect CT/ST' where Policy_status not in ('PS','PO','WD','RJ','DC','IF')");
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Final_Remarks = 'INFORCE' where Policy_status='IF'");
		
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Remarks = Current_Status WHERE Current_Status = 'PAYMENT AUTHORIZATION DONE'");
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Final_Remarks = 'Receipting not done' where CollectionReceipt_Number is null");
		
		jdbctemplate.update("UPDATE NBR_Basetable SET Final_Remarks = 'Web cases' WHERE "
			+ "TRY_CONVERT(DECIMAL(18,2), CollectionOrig_Amount) = TRY_CONVERT(DECIMAL(18,2), Amount) "
		    + "AND DATEDIFF(DAY,TRY_CONVERT(DATE, CollectionReceipt_Date),GETDATE()) BETWEEN 0 AND 150 "
            + "AND pAY_TYPE IN ('3','B','6','C','7')");

//		jdbctemplate.update("UPDATE a SET " + "a.Mode2 = 'Non EFT',a.Remarks = 'Omni Check / Proof' "
//				+ "FROM NBR_Basetable a "
//				+ "JOIN [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b "
//				+ "ON a.Policyno = b.Contract_Number " + "WHERE b.Pay_Type NOT IN ('3','7','6','B','C')");

		jdbctemplate.update("UPDATE NBR_Basetable "
				   + "SET Close_Desc = CASE "
		           + "WHEN Callcategory = 'Request' "
		           + "THEN 'NBR CALL ID-' + callid "
		           + "WHEN Callcategory = 'InternalTrackin' "
		           + "THEN 'NBIT CALL ID-' + callid ELSE Close_Desc END "
		           + "WHERE Callcategory IN ('Request', 'InternalTrackin')");
		
		jdbctemplate.update("update a set a.Third_Party_Case='Third Party', a.Final_Remarks='Third Party Case' from [NBR_Basetable] a join [Third_Party_Payment_Data_Nbr_New] b on a.Policyno=b.Chdrno ");
		
		jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Final_Remarks = 'Fresh Case' WHERE UPPER(Recdate) = UPPER(FORMAT(GETDATE(), 'dd-MMM-yy'))");
		
	//	jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks='Hold Cases' where Hold_Flag='Y'");
		
		jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks='Policy on hold' where Hold_Flag='Y' and Hold_Reason='CALL-LOG'");

		jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks='Policy on hold_DOR' where Hold_Flag='Y' and Hold_Reason='DOR'");
		
		jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks ='Hold release' where Hold_Real_Flag='Y'");
		
		jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Final_Remarks = 'Amount Zero',Remarks = 'Amount Zero' WHERE Amount = '0'");

//		jdbctemplate.update("update  a set  a.Final_Remarks='PRN Reversed' , a.prn=null from    tbl_Nbr_newMISExport a ,tbl_TotElectronic b where  a.prn=b.prn and \r\n"
//				+ "b.FinalRemark in ('BANK REJECTION','CORDYS REVERSAL','EXCEPTION REVERSAL','Hold Reversal','Refund Reversal','SAMPLING REVERSAL')");
		
//		jdbctemplate.update("update  a set  a.Final_Remarks='PRN Reversed', a.prn=null from tbl_Nbr_newMISExport a ,tbl_totcheque b where  a.prn=b.PRNNo and \r\n"
//				+ "b.FinalDecision in ('Cordys Reversed')");
		
		jdbctemplate.update("UPDATE a SET a.CollectionReceipt_Number = b.Receipt_Number FROM tbl_Nbr_newMISExport a INNER JOIN Nbr_Payout_Collection_Prompt_freelook b ON a.Policyno = b.Contract_Number");
		
		jdbctemplate.update("UPDATE a SET a.Final_Remarks='PRN Reversed' FROM tbl_Nbr_newMISExport a WHERE EXISTS (SELECT 1 FROM STRING_SPLIT(a.PRN,'/') s INNER JOIN tbl_TotElectronic b ON LTRIM(RTRIM(s.value))=LTRIM(RTRIM(b.PRN)) WHERE b.FinalRemark IN ('BANK REJECTION','CORDYS REVERSAL','EXCEPTION REVERSAL','Hold Reversal','Refund Reversal','SAMPLING REVERSAL'))");
		
		jdbctemplate.update("UPDATE a SET a.Final_Remarks='PRN Reversed' FROM tbl_Nbr_newMISExport a WHERE EXISTS (SELECT 1 FROM STRING_SPLIT(a.PRN,'/') s INNER JOIN tbl_totcheque b ON LTRIM(RTRIM(s.value))=LTRIM(RTRIM(b.PRNNo)) WHERE b.FinalDecision IN ('Cordys Reversed'))");                                              
		
	//	jdbctemplate.update("UPDATE a SET a.Final_Remarks = CASE WHEN a.Hold_Reason = 'Call-Log' THEN 'Policy on hold' WHEN a.Hold_Reason = 'DOR' THEN 'Policy on hold_DOR' END FROM tbl_Nbr_newMISExport a INNER JOIN HoldFile b ON LTRIM(RTRIM(a.Policyno)) = LTRIM(RTRIM(b.[contract no])) WHERE a.Final_Remarks = 'PRN Reversed' AND a.Hold_Reason IN ('Call-Log', 'DOR')");
		
	//	jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks ='Payment processed/Disbursal-pending' where Final_Remarks in ('Policy on hold_DOR','Policy on hold') and Back_Remark_Flag='Y'");
		
		jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Final_Remarks='Incorrect CT/ST', Remarks='Incorrect CT/ST', Hold_Flag=NULL, HoldRemark=NULL WHERE Policy_Status IN ('IF','CF','LA','SU','NV','FL','PD','PU')");
		
		jdbctemplate.update("delete from NBR_Basetable where Remarks='Payment processed/Disbursal-pending'");

		jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks='Receipting not done',Remarks='Receipting not done' where CollectionReceipt_Number is null");	
		
	//	jdbctemplate.update("update tbl_Nbr_newMISExport set Final_Remarks='Payment processed/Disbursal-pending' where Final_Remarks='PRN Reversed' and Back_Remark_Flag ='Y'");
		
		jdbctemplate.update("update tbl_Nbr_newMISExport set FreshFlag = null");

		jdbctemplate.update("update tbl_Nbr_newMISExport set FreshFlag='Y' where Final_Remarks in ('Fresh Case','Policy on hold','Policy on hold_DOR')");
		
		return false;
	}

}
//	===============================================================================================================
//	===============================================================================================================
//	===============================================================================================================
