package com.prodata.Payoutprocess.repo.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrRepo;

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
		String sql ="update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='ReservePool', Current_Status='RESERVE POOL', [customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ? where policyno=?";
		  jdbctemplate.update(sql,nbr.getCustomerFullName(),nbr.getAccountNumber(),nbr.getIfsc(),nbr.getBankname(),nbr.getPaymentMode(),nbr.getNmcode(), nbr.getBranchName(),nbr.getPolicyno());
		return sql;
	}

	@Override
	public String updateOneRupee(NbrModel nbr) {
		String sql ="update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='RE1_PENDING', Current_Status='RE1_PENDING', OneRupeeFlag='Y',[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,PAY_TYPE=? , INSTRUCTIONS=?, RemarksBy=? , RemarksDate=? where policyno=?";
		  jdbctemplate.update(sql,nbr.getCustomerFullName(),nbr.getAccountNumber(),nbr.getIfsc(),nbr.getBankname(),nbr.getPaymentMode(),nbr.getNmcode(), nbr.getBranchName(),nbr.getPaymentMode(), nbr.getInstruction() ,nbr.getCheckerId(),nbr.getRemarkDate(),nbr.getPolicyno());
		return sql;
	}

	@Override
	public String saveDiscrepancy(NbrModel nbr) {
		String sql ="update [payout].[dbo].[tbl_Nbr] set Mapp_Flag='DiscrepancyY',Current_Status='DISCREPANCY POOL' ,[customer fullname]=?,BANK_ACCOUNT_NO=?,IFSC_CODE=?,BankName=?,paymentMode=?,nmcode=?,BranchName = ?,Discrepancy_Remark=? , RemarksBy=? , RemarksDate=?  where policyno=?";
		  jdbctemplate.update(sql,nbr.getCustomerFullName(),nbr.getAccountNumber(),nbr.getIfsc(),nbr.getBankname(),nbr.getPaymentMode(),nbr.getNmcode(), nbr.getBranchName(),nbr.getDiscrepancyTag() ,nbr.getCheckerId(),nbr.getRemarkDate() , nbr.getPolicyno());
		return sql;
		
	}

	@Override
	public String saveDis(DiscrepancyModel discrepancy) {
		String sql = "insert into [payout].[dbo].[tbl_NbrdiscrepancyCases]([policyno],[CustomerName],[ClientID],[DiscrepancyTag]) values (?,?,?,?)";
		jdbctemplate.update(sql, discrepancy.getPolicyno(), discrepancy.getCustomerName(), discrepancy.getClientID(),
				discrepancy.getDiscrepancyTag());
		return null;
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
//			nbr.setCurrent_Status(rs.getString("Current_Status"));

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
		return jdbctemplate.queryForList("select [FileName] from [payout].[dbo].[freelook_FileName] where flag = 'Y' and NbrFileFlag = 'Y' ",
				String.class);

	}
 	

//	===============================================================================================================
//	======================================		ENDDD		=======================================================
//	===============================================================================================================
	
 	
	
//	====================================================================================================
//	=======================================EXECUTE BUTTON CODE =========================================
//	====================================================================================================

	@Override
	public boolean exeQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"insert into [payout].[dbo].[tbl_Nbr] ([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno] \r\n"
						+ " ,[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime]  \r\n"
						+ " ,[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime]  \r\n"
						+ " ,[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name]  \r\n"
						+ " ,[customer fullname],[assign id],[assign name],[Mapp_Flag]) select [callid],[recvddatedateformat],[calltype]  \r\n"
						+ " ,[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus]  \r\n"
						+ " ,[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref]  \r\n"
						+ " ,[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity]  \r\n"
						+ " ,[upl_date],[upl_name],[customer fullname],[assign id],[assign name],[Mapp_Flag] from [payout].[dbo].[cncfile] c  \r\n"
						+ " where owner = 'Finops - Payouts' and  subtype in ('New Business Refund') \r\n"
						+ " and not exists (select 1 from [payout].[dbo].[tbl_Nbr] s where s.callid=c.callid)");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr] where prodcode like '%G%'");

		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY callid ORDER BY callid) AS seq,countif FROM  [payout].[dbo].[tbl_Nbr] ) \r\n"
						+ "UPDATE t SET  countif = CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2'  else '3' END");

		jdbctemplate.update("delete from [payout].[dbo].[tbl_Nbr] where countif!='1'");
		

	 	jdbctemplate.update("update a set a.applicationno=b.Application_Number,a.[customer fullname]=b.Third_party_name,a.Addrs01 = b.Addrs01 , a.Addrs02 = b.Addrs02, \r\n"
	 			+ "	 a.Addrs03=b.Addrs03, a.pincode = b.Pin_code, a.city = b.City_Name, a.state=b.State,a.receiptNumber = b.Recipt_number, a.pancard = b.Pancard, \r\n"
	 			+ "	  a.ckynumber=b.Ckycnumber,a.Mapp_Flag = 'TPP' , a.Current_Status = 'THIRD PARTY PAYMENT POOL' \r\n"
	 			+ "	  from [payout].[dbo].[tbl_Nbr] a, [payout].[dbo].[Third_Party_Payment_Data_freelook] b \r\n"
	 			+ "	  where a.policyno=b.Contract_number");
	 	
 	  	jdbctemplate.update("update a set a.callid=b.CallID,a.spaarc_Cust_Type=b.CustType,a.recvdtime=b.RecvdTime,a.spaarc_RecvdDate=b.RecvdDate, \r\n"
 	  			+ " a.DateAssign=b.DateAssign,a.TimeAssign = b.TimeAssign, a.[assign name]=b.AssignedBy,a.callcategory=b.CallCategory,a.MasterCallType   \r\n"
 	  			+ " =b.MasterCallType , a.calltype = b.CallType,a.subtype = b.SubType,a.owner = b.Owner , a.committat = b.CommitTAT,a.EscDate=b.EscDate,\r\n"
 	  			+ " a.Tracker=b.Tracker,a.callsourceref = b.callsourceref ,a.state=b.State,a.ageing=b.AGING,   \r\n"
 	  			+ " a.Ageing_HHMM = b.Aging_HHMM,a.HNI=b.HNI,a.prodcode=b.ProdCode,a.nri=b.NRI,a.applicationno=b.ApplicationNo , a.policyno=b.PolicyNo , a.Mapp_Flag = 'TPP RESOLVE',a.current_status = 'TPP RESOLVE POOL'   \r\n"
 	  			+ " from [payout].[dbo].[tbl_Nbr] a, Spaarc_Assignment_Report_Daily_freelook b\r\n"
 	  			+ " where a.policyno=b.PolicyNo and a.Mapp_Flag = 'TPP' and a.Current_Status = 'THIRD PARTY PAYMENT POOL'");

 	  	  
		jdbctemplate.update(
				"update a set a.policyno=b.contractno,a.[assign id]=b.assigneeid,a.[assign name]=b.assigneename,a.contractClient_Number=b.clientnumber, \r\n"
						+ "a.ContractPolicy_status=b.policystatus,a.ContractSuspence_amount=b.suspenseamount,a.[customer fullname]=b.custfullname, \r\n"
						+ "a.ContractCust_indicator=b.custindicator,a.ContractDate_of_death=b.dateofdeath,a.prodcode=b.ProductCode, \r\n"
						+ "a.ContractStat_Code=b.StatCod,a.Mapp_Flag='DATAENTRY' , a.Current_Status='DATAENTRY POOL' from  [payout].[dbo].[tbl_Nbr] a,  [Nbr_payout_contract_level_BO] b  \r\n"
						+ "where a.policyno = b.contractno and b.policystatus in ('DC','PO','PS','WD')");
 
//		 policystatus in ('DC','PO','PS','WD') hya nastil trr tya directly call
//		 CSU Asel tr culk assignment cloxure and bulk assignment creation 
//		 Other than CSU Bulk call closure aani Bulk Assignment Closure
// 		 CSU aasel aani Policy status  NBR wale aastil trr Assignment ch honar amount nasel tri 
 		
		jdbctemplate.update(
				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
						+ " , a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,  \r\n"
						+ " a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name],  \r\n"
						+ " a.Mapp_Flag='Web-Eft', a.current_status='WEB EFT POOL' from [payout].[dbo].[tbl_nbr] a,[payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date > FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd')");

		jdbctemplate.update(
				"update a set a.CollectionReceipt_Date=b.Receipt_Date, a.CollectionReceipt_Number=b. Receipt_Number, a.[customer fullname]=b.Cust_Full_Name, a.PAY_TYPE=b.Pay_Type \r\n"
						+ " , a.CollectionOrig_Amount=b.Orig_Amount, a.collection_cheque_number=b.Cheque_Number, a.collection_cheque_date=b.Cheque_Date, a.CollectionCheque_Type=b.Cheque_Type,   \r\n"
						+ "	 a.CollectionBank_Code=b.Bank_Code, a.CollectionMoney_Realization_Date=b.Money_Realization_Date, a.collection_Reverse_Rept=b.Reverse_Rept, a.[upl_date]=b.[upl_date], a.[upl_name]=b.[upl_name],   \r\n"
						+ "	 a.Remark='Receipt Date <150 days' from [payout].[dbo].[tbl_Nbr] a,[payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] b where a.policyno=b.Contract_Number and b.Pay_Type in ('3','7','6','B','C') and Receipt_Date < FORMAT(DATEADD(DAY,-150,GETDATE()),'yyyyMMdd')\r\n"
						+ "");

		
		jdbctemplate.update("update a set a.tot_Ele_DisbursalDate=b.DisbursalDate, a.authDate=b.AuthDate, a.PaymentReason=b.PaymentReason,a.StatusDecision=b.StatusDecision \r\n"
				+ "from tbl_Nbr a, tbl_TotElectronic b  \r\n"
				+ "where a.PRN_NUMBER=b.PRN");
		
		jdbctemplate.update("update a set a.Mapp_Flag = 'ReversalY',a.Current_Status = 'REVERSAL REPROCESS POOL' from tbl_Nbr a, tbl_TotElectronic b where a.PRN_NUMBER = b.PRN and b.Remarks in ('PRN REVERSED')");

		
		
		return false;
	}
	
	 
	
	
	
//	===============================================================================================================
//	===============================================================================================================
//	===============================================================================================================
	
	
	
	
	

	

	
	
	

	 
}
