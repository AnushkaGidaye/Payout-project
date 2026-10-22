package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrUploadRepo;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

@Service
public class NbrUploadServiceImpl implements NbrUploadService {

	
	@Autowired
	NbrUploadRepo nberUploadRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;
	
	
	@Override
	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, Double suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("assigneeId", assigneeId);
		param.addValue("assigneeName", assigneeName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspenseAmount", suspenseAmount);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		paramList.add(param);
		
	}

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();    

		jdbctemplate.update("truncate table [payout].[dbo].[Nbr_payout_contract_level_BO]");
		String sql = "insert into [payout].[dbo].[Nbr_payout_contract_level_BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
	 
		return nberUploadRepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcollection(String contractNumber, String receiptNumber, String custFullName, String payType,
			String receiptDate, String origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("receiptNumber", receiptNumber);
		param.addValue("custFullName", custFullName);
		param.addValue("payType", payType);
		param.addValue("receiptDate", receiptDate);
		param.addValue("origAmount", origAmount);
		param.addValue("chequeNumber", chequeNumber);
		param.addValue("chequeDate", chequeDate);
		param.addValue("chequeType", chequeType);
		param.addValue("bankCode", bankCode);
		param.addValue("moneyRealizationDate", moneyRealizationDate);
		param.addValue("reverseRept", reverseRept);
		paramList.add(param);
	}
	
	@Override
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook]");
		String sql = "insert into [payout].[dbo].[Nbr_Payout_Collection_Prompt_freelook] ([Contract_Number],[Receipt_Number],[Cust_Full_Name],[Pay_Type],[Receipt_Date],[Orig_Amount],[Cheque_Number],[Cheque_Date],[Cheque_Type],[Bank_Code],[Money_Realization_Date],[Reverse_Rept],[upl_date],[upl_name]) values  (:contractNumber,:receiptNumber,:custFullName,:payType,:receiptDate,:origAmount,:chequeNumber,:chequeDate,:chequeType,:bankCode,:moneyRealizationDate,:reverseRept,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
		System.out.println("ParamList Size = " + paramList.size() + " First Record = " + (paramList.isEmpty() ? "No Data" : paramList.get(0).getValues()));	
		System.out.println(sql);
		return nberUploadRepo.insertpayoutcollection(sql, paramList);
	}
	
	
//	@Override
//	public void insertsparrcassignment (String callID, String custType, String recvdDate, String recvdTime,
//			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
//			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
//			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
//			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
//		MapSqlParameterSource param = new MapSqlParameterSource();
//		param.addValue("callID", callID);
//		param.addValue("custType", custType);
//		param.addValue("recvdDate", recvdDate);
//		param.addValue("recvdTime", recvdTime);
//		param.addValue("dateAssign", dateAssign);
//		param.addValue("timeAssign", timeAssign);
//		param.addValue("assignedBy", assignedBy);
//		param.addValue("callCategory", callCategory);
//		param.addValue("masterCallType", masterCallType);
//		param.addValue("callType", callType);
//		param.addValue("subType", subType);
//		param.addValue("owner", owner);
//		param.addValue("commitTAT", commitTAT);
//		param.addValue("escDate", escDate);
//		param.addValue("tracker", tracker);
//		param.addValue("callSourceRef", callSourceRef);
//		param.addValue("state", state);
//		param.addValue("aging", aging);
//		param.addValue("agingHHMM", agingHHMM);
//		param.addValue("hni", hni);
//		param.addValue("prodCode", prodCode);
//		param.addValue("nri", nri);
//		param.addValue("applicationNo", applicationNo);
//		param.addValue("policyNo", policyNo);
//		param.addValue("channelDescription9", channelDescription9);
//		paramList.add(param);
//
//	}
//
//	@Override
//	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {
//
//		UserModel user = (UserModel) s.getAttribute("user");
//		String username = user.getEmpid();
//
//		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr]");
//		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
//				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
//				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
//				+ username + "'))";
//		return nberUploadRepo.insertsparrcAssignment(sql, paramList);
//	}

//	@Override
//	public void insertSingleRow(
//	    String callID, String custType, String recvdDate, String recvdTime,
//	    String dateAssign, String timeAssign, String assignedBy,
//	    String callCategory, String masterCallType, String callType,
//	    String subType, String owner, String commitTAT, String escDate,
//	    String tracker, String callSourceRef, String state, String aging,
//	    String agingHHMM, String hni, String prodCode, String nri,
//	    String applicationNo, String policyNo, String channelDescription9, String notesbyAssignor, String username)
//	{
////
////		 if (username == null) {
////		        username = "SYSTEM";
////		    }
//
//	    String sql = "INSERT INTO [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr] " +
//	            "([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy]," +
//	            "[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate]," +
//	            "[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI]," +
//	            "[ApplicationNo],[PolicyNo],[ChannelDescription9],[Notes_By_Assignor],[upl_date],[upl_name]) " +
//	            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,GETDATE(),?)";
//
//	    jdbctemplate.update(sql,
//	            callID, custType, recvdDate, recvdTime,
//	            dateAssign, timeAssign, assignedBy,
//	            callCategory, masterCallType, callType,
//	            subType, owner, commitTAT, escDate,
//	            tracker, callSourceRef, state, aging,
//	            agingHHMM, hni, prodCode, nri,
//	            applicationNo, policyNo, channelDescription9,notesbyAssignor,username
//	    );
//	}
	
	
	@Override
	public void insertSingleRow(
	    String callID, String custType, String recvdDate, String recvdTime,
	    String dateAssign, String timeAssign, String assignedBy,
	    String callCategory, String masterCallType, String callType,
	    String subType, String owner, String commitTAT, String escDate,
	    String tracker, String callSourceRef, String state, String aging,
	    String agingHHMM, String hni, String prodCode, String nri,
	    String applicationNo, String policyNo, String channelDescription9,
	    String notesbyAssignor, HttpSession session)   // 🔥 CHANGE HERE
	{

		UserModel user = (UserModel) session.getAttribute("user");
		String username = "SYSTEM"; // default
		if (user != null) {
		    username = user.getEmpid(); // 🔥 logged-in empid
		}

	    String sql = "INSERT INTO [payout].[dbo].[Spaarc_Assignment_Report_Daily_Nbr] " +
	            "([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy]," +
	            "[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate]," +
	            "[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI]," +
	            "[ApplicationNo],[PolicyNo],[ChannelDescription9],[Notes_By_Assignor],[upl_date],[upl_name]) " +
	            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,GETDATE(),?)";

	    jdbctemplate.update(sql,
	            callID, custType, recvdDate, recvdTime,
	            dateAssign, timeAssign, assignedBy,
	            callCategory, masterCallType, callType,
	            subType, owner, commitTAT, escDate,
	            tracker, callSourceRef, state, aging,
	            agingHHMM, hni, prodCode, nri,
	            applicationNo, policyNo, channelDescription9,
	            notesbyAssignor,
	            username   // 🔥 FINAL VALUE
	    );
	}
	
	@Override
	public void insertthirdpartypaymentNbr(String applicationNumber, String contractNumber, String thirdPartyName,
			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
			String receiptNumber, String panCard, String ckycNumber, String dateTime,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("applicationNumber", applicationNumber);
		param.addValue("contractNumber", contractNumber);
		param.addValue("thirdPartyName", thirdPartyName);
		param.addValue("genders", genders);
		param.addValue("birthdate", birthdate);
		param.addValue("nation", nation);
		param.addValue("addressLine1", addressLine1);
		param.addValue("addressLine2", addressLine2);
		param.addValue("addressLine3", addressLine3);
		param.addValue("pinCode", pinCode);
		param.addValue("cityName", cityName);
		param.addValue("state", state);
		param.addValue("resCountry", resCountry);
		param.addValue("pep", pep);
		param.addValue("receiptNumber", receiptNumber);
		param.addValue("panCard", panCard);
		param.addValue("ckycNumber", ckycNumber);
		param.addValue("dateTime", dateTime);
		paramList.add(param);

	}

	@Override
	public String insertthirdpartypaymentNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Third_Party_Payment_Data_Nbr]");
 		String sql = "insert into [payout].[dbo].[Third_Party_Payment_Data_Nbr] ([Application_Number],[Contract_number],[Third_party_name],[Genders],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime],[upl_date],[upl_name]) "
 				+ "values (:applicationNumber,:contractNumber,:thirdPartyName,:genders,:birthdate,:nation,:addressLine1,:addressLine2,"
				+ ":addressLine3,:pinCode,:cityName,:state,:resCountry,:pep,:receiptNumber,:panCard,:ckycNumber,:dateTime,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return nberUploadRepo.insertthirdpartypaymentnbr(sql, paramList);
	}

	
	@Override
	public void insertThirdPartyDataNew(
	        String dtlTimestamp, String dtlAction, String applNumber, String chdrNo, String acName,
	        String genders, String birthdate, String nation, String poscode, String resCountry,
	        String pep, String recNumber, String chdrCoy, String panCard, String ckycNumber,
	        String userProfile, String jobName, String dateTime, String transType,
	        String hashKey, String restartToken, String jobSeqNo,
	        String creationDate, String lastUpdateDate, String recentFlag,
	        List<MapSqlParameterSource> paramList) {

	    MapSqlParameterSource param = new MapSqlParameterSource();

	    param.addValue("Dtl_capxtimestamp", dtlTimestamp);
	    param.addValue("Dtl_capxaction", dtlAction);
	    param.addValue("Applnumber", applNumber);
	    param.addValue("Chdrno", chdrNo);
	    param.addValue("Acname", acName);
	    param.addValue("Genders", genders);
	    param.addValue("Birthdate", birthdate);
	    param.addValue("Nation", nation);
	    param.addValue("Poscode", poscode);
	    param.addValue("Rescountry", resCountry);
	    param.addValue("Pep", pep);
	    param.addValue("Recnumber", recNumber);
	    param.addValue("Chdrcoy", chdrCoy);
	    param.addValue("Pancard", panCard);
	    param.addValue("Ckycnumber", ckycNumber);
	    param.addValue("UserProfile", userProfile);
	    param.addValue("JobName", jobName);
	    param.addValue("Datime", dateTime);
	    param.addValue("TransType", transType);
	    param.addValue("Hashkey", hashKey);
	    param.addValue("RestartToken", restartToken);
	    param.addValue("JobSeqNo", jobSeqNo);
	    param.addValue("CreationDate", creationDate);
	    param.addValue("LastUpdateDate", lastUpdateDate);
	    param.addValue("RecentFlag", recentFlag);

	    paramList.add(param);
	}
	
	@Override
	public String insertThirdPartyDataNew(List<MapSqlParameterSource> paramList, HttpSession s) {

	    UserModel user = (UserModel) s.getAttribute("user");
	    String username = user.getEmpid();

	    jdbctemplate.update("truncate table [payout].[dbo].[Third_Party_Payment_Data_Nbr_New]");

	    String sql = "insert into [payout].[dbo].[Third_Party_Payment_Data_Nbr_New] ("
	            + "[Dtl_capxtimestamp],[Dtl_capxaction],[Applnumber],[Chdrno],[Acname],"
	            + "[Genders],[Birthdate],[Nation],[Poscode],[Rescountry],"
	            + "[Pep],[Recnumber],[Chdrcoy],[Pancard],[Ckycnumber],"
	            + "[UserProfile],[JobName],[Datime],[TransType],[Hashkey],"
	            + "[RestartToken],[JobSeqNo],[CreationDate],[LastUpdateDate],[RecentFlag],"
	            + "[upl_date],[upl_name]) "
	            + "values ("
	            + ":Dtl_capxtimestamp,:Dtl_capxaction,:Applnumber,:Chdrno,:Acname,"
	            + ":Genders,:Birthdate,:Nation,:Poscode,:Rescountry,"
	            + ":Pep,:Recnumber,:Chdrcoy,:Pancard,:Ckycnumber,"
	            + ":UserProfile,:JobName,:Datime,:TransType,:Hashkey,"
	            + ":RestartToken,:JobSeqNo,:CreationDate,:LastUpdateDate,:RecentFlag,"
	            + "(SELECT CAST(GETDATE() AS DATE)),('"+ username +"'))";

	    return nberUploadRepo.insertthirdpartypaymentnbr(sql, paramList);
	}
	
	@Override
	public void insertcncreportpbcasesNbr(
	        String callid, String recvdDateTime, String currentDate, String  days, String callType,
	        String contactedBy, String subType, String callCategory, String policyNo, String owner, String source,
	        String callDesc, String custID, String applicationNo, String callStatus, String tat,
	        String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
	        String nri, String agentID, String advisorName, String policyStatus, String greenChannelPartner,
	        String lot, String clientId, String clientName, String policyStatusNew, String lpSAmount,
	        String medicalCharges, String medicalFlag, String finalAmount, String receiptDate,
	        String chequeNo, String chequeType, String nmCode, String authCode, String holdReason,
	        String prn, String finalRemarks, String assignmentRemark, String stp, String cordyPrn,
	        String status, String vendor, String xx, String xxx, String blankColumn,
	        List<MapSqlParameterSource> paramList) {

	    MapSqlParameterSource param = new MapSqlParameterSource();

	    param.addValue("CallID", callid);
	    param.addValue("RecvdDateTime", recvdDateTime);
	    param.addValue("CurrentDate", currentDate);
	    param.addValue("Days", days);
	    param.addValue("CallType", callType);
	    param.addValue("ContactedBy", contactedBy);
	    param.addValue("SubType", subType);
	    param.addValue("CallCategory", callCategory);
	    param.addValue("PolicyNo", policyNo);
	    param.addValue("Owner", owner);
	    param.addValue("Source", source);  // no brackets here
	    param.addValue("CallDesc", callDesc);
	    param.addValue("CustID", custID);
	    param.addValue("ApplicationNo", applicationNo);
	    param.addValue("CallStatus", callStatus);
	    param.addValue("TAT", tat);
	    param.addValue("ExpectedClosureDateTime", expectedClosureDateTime);
	    param.addValue("RecvdBy", recvdBy);
	    param.addValue("RecvdTime", recvdTime);
	    param.addValue("Reference", reference);
	    param.addValue("ProdCode", prodCode);
	    param.addValue("NRI", nri);
	    param.addValue("AgentID", agentID);
	    param.addValue("AdvisorName", advisorName);
	    param.addValue("PolicyStatus", policyStatus);
	    param.addValue("GreenChannelPartner", greenChannelPartner);
	    param.addValue("Lot", lot);
	    param.addValue("ClientID", clientId);
	    param.addValue("ClientName", clientName);
	    param.addValue("PolicyStatusNew", policyStatusNew);
	    param.addValue("LPSAmount", lpSAmount);
	    param.addValue("MedicalCharges", medicalCharges);
	    param.addValue("MedicalFlag", medicalFlag);
	    param.addValue("FinalAmount", finalAmount);
	    param.addValue("ReceiptDate", receiptDate);
	    param.addValue("ChequeNo", chequeNo);
	    param.addValue("ChequeType", chequeType);
	    param.addValue("NMCode", nmCode);
	    param.addValue("AuthCode", authCode);
	    param.addValue("HoldReason", holdReason);
	    param.addValue("PRN", prn);
	    param.addValue("FinalRemarks", finalRemarks);
	    param.addValue("AssignmentRemark", assignmentRemark);
	    param.addValue("STP", stp);
	    param.addValue("CordyPRN", cordyPrn);
	    param.addValue("Status", status);
	    param.addValue("Vendor", vendor);
	    param.addValue("XX", xx);
	    param.addValue("XXX", xxx);
	    param.addValue("BlankColumn", blankColumn);

	    paramList.add(param);
	}
				
			@Override
			public String insertcncreportpbcasesNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

			    UserModel user = (UserModel) s.getAttribute("user");
			    String username = user.getEmpid();

			    // ✅ truncate
			    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[NRB_CNC_PB_Cases]");

			    String sql = "INSERT INTO [dbo].[NRB_CNC_PB_Cases] (" +
			            "CallID, RecvdDateTime, CurrentDate, Days, CallType, ContactedBy, SubType, CallCategory, " +
			            "PolicyNo, Owner, [Source], CallDesc, CustID, ApplicationNo, CallStatus, TAT, " +
			            "ExpectedClosureDateTime, RecvdBy, RecvdTime, Reference, " +
			            "ProdCode, NRI, AgentID, AdvisorName, PolicyStatus, GreenChannelPartner, " +
			            "Lot, ClientID, ClientName, PolicyStatusNew, LPSAmount, MedicalCharges, MedicalFlag, FinalAmount, " +
			            "ReceiptDate, ChequeNo, ChequeType, NMCode, AuthCode, HoldReason, PRN, FinalRemarks, " +
			            "AssignmentRemark, STP, CordyPRN, Status, Vendor, XX, XXX, BlankColumn, " +
			            "upl_date, upl_name) VALUES (" +
			            ":CallID, :RecvdDateTime, :CurrentDate, :Days, :CallType, :ContactedBy, :SubType, :CallCategory, " +
			            ":PolicyNo, :Owner, :Source, :CallDesc, :CustID, :ApplicationNo, :CallStatus, :TAT, " +
			            ":ExpectedClosureDateTime, :RecvdBy, :RecvdTime, :Reference, " +
			            ":ProdCode, :NRI, :AgentID, :AdvisorName, :PolicyStatus, :GreenChannelPartner, " +
			            ":Lot, :ClientID, :ClientName, :PolicyStatusNew, :LPSAmount, :MedicalCharges, :MedicalFlag, :FinalAmount, " +
			            ":ReceiptDate, :ChequeNo, :ChequeType, :NMCode, :AuthCode, :HoldReason, :PRN, :FinalRemarks, " +
			            ":AssignmentRemark, :STP, :CordyPRN, :Status, :Vendor, :XX, :XXX, :BlankColumn, " +
			           " (SELECT CAST(GETDATE() AS DATE)),('"+ username +"'))";
			    
			    String result = nberUploadRepo.insertcncreportpbcasesNbr(sql, paramList);
			    
			    jdbctemplate.update("update NRB_CNC_PB_Cases set FinalRemarks='Payment processed/Disbursal-pending' where FinalRemarks='Payment processed done'");

			  //  jdbctemplate.update("update NRB_CNC_PB_Cases set FinalRemarks='Hold Cases' where FinalRemarks in ('Policy on hold_DOR','Policy on hold')");
			    
			    jdbctemplate.update(
			    	    "INSERT INTO tbl_Nbr_newMISExport " +
			    	    "(Recdate, Calllogdate, Days, Calltype, Subtype, Callcategory, Callid, Policyno, Owner, Callsource, " +
			    	    "Custid, Application_no, Expectedclosuredate, Recvdby, Callsourceref, Prodcode, Nri, Hold_Reason, PRN, Agent_Code, " +
			    	    "Policy_Status, upl_date, upl_name, Medical_charges, Medical_Flag, Final_Remarks, Assignment_Remark, PB_Flag) " +

			    	    "SELECT " +
			    	    "RecvdDateTime, CurrentDate, Days, CallType, SubType, CallCategory, CallID, PolicyNo, Owner, Source, " +
			    	    "CustID, ApplicationNo, ExpectedClosureDateTime, RecvdBy, Reference, ProdCode, NRI, HoldReason, PRN, AgentID, " +
			    	    "PolicyStatus, upl_date, upl_name, MedicalCharges, MedicalFlag, FinalRemarks, AssignmentRemark, 'Y' " +

			    	    "FROM NRB_CNC_PB_Cases xyz " +

			    	    "WHERE NOT EXISTS (SELECT 1 FROM tbl_Nbr_newMISExport abc WHERE abc.Callid = xyz.CallID )" );
			    
			    
			    return result;
			    
		//	return nberUploadRepo.insertcncreportpbcasesNbr(sql, paramList);

	}
		
		@Override
		public void insertpolicybazaridNbr(String agentID, List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();
		    param.addValue("AgentID", agentID);

		    paramList.add(param);
		}
		@Override
		public String insertpolicybazaridNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();

		    jdbctemplate.update("truncate table [payout].[dbo].[NBR_PB_AGENTID]");
		    String sql = "insert into [payout].[dbo].[NBR_PB_AGENTID] ([AgentID],[upl_date],[upl_name]) "
		            + "values (:AgentID,(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";

		    return nberUploadRepo.insertpolicybazaridNbr(sql, paramList);
		}
	
		@Override
		public void insertCordysStatusNbr(String callId, String chdrnum, String callType, String subType, String custName,
		        String paymentAmount, String medicalCharges, String finalMedicalCharges, String medicalChargesApplicable,
		        String status, String createdOn, String createdBy, String clientId, String prnNo, String mandateNo,
		        String bankAccountNo, String nmCode, String ifsc, String payType, String payoutType,
		        String receiptAccNo, String chequeNo, String receiptNo, String collectionDate, String collectionType,
		        String authCode, String recvDate, String collectionAmount, String suspenseAmount, String policyStatus,
		        String assigneeNo, String callSource, String location2, String selectedClientRole,
		        String vendorPoolReason, String vendorRemark, String bankCode, String callDesc,
		        String stpFlag, String totalSumAssured, String modifiedOn, String modifiedBy,
		        String statisticalCodeB, List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("callId", callId);
		    param.addValue("chdrnum", chdrnum);
		    param.addValue("callType", callType);
		    param.addValue("subType", subType);
		    param.addValue("custName", custName);
		    param.addValue("paymentAmount", paymentAmount);
		    param.addValue("medicalCharges", medicalCharges);
		    param.addValue("finalMedicalCharges", finalMedicalCharges);
		    param.addValue("medicalChargesApplicable", medicalChargesApplicable);
		    param.addValue("status", status);
		    param.addValue("createdOn", createdOn);
		    param.addValue("createdBy", createdBy);
		    param.addValue("clientId", clientId);
		    param.addValue("prnNo", prnNo);
		    param.addValue("mandateNo", mandateNo);
		    param.addValue("bankAccountNo", bankAccountNo);
		    param.addValue("nmCode", nmCode);
		    param.addValue("ifsc", ifsc);
		    param.addValue("payType", payType);
		    param.addValue("payoutType", payoutType);
		    param.addValue("receiptAccNo", receiptAccNo);
		    param.addValue("chequeNo", chequeNo);
		    param.addValue("receiptNo", receiptNo);
		    param.addValue("collectionDate", collectionDate);
		    param.addValue("collectionType", collectionType);
		    param.addValue("authCode", authCode);
		    param.addValue("recvDate", recvDate);
		    param.addValue("collectionAmount", collectionAmount);
		    param.addValue("suspenseAmount", suspenseAmount);
		    param.addValue("policyStatus", policyStatus);
		    param.addValue("assigneeNo", assigneeNo);
		    param.addValue("callSource", callSource);
		    param.addValue("location2", location2);
		    param.addValue("selectedClientRole", selectedClientRole);
		    param.addValue("vendorPoolReason", vendorPoolReason);
		    param.addValue("vendorRemark", vendorRemark);
		    param.addValue("bankCode", bankCode);
		    param.addValue("callDesc", callDesc);
		    param.addValue("stpFlag", stpFlag);
		    param.addValue("totalSumAssured", totalSumAssured);
		    param.addValue("modifiedOn", modifiedOn);
		    param.addValue("modifiedBy", modifiedBy);
		    param.addValue("statisticalCodeB", statisticalCodeB);
            paramList.add(param);
		}
		
		@Override
		public String insertCordysStatusNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();

		    jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Details_Nbr]");
		    String sql = "INSERT INTO [payout].[dbo].[Cordys_Status_Details_Nbr] "
		            + "([CALLID],[CHDRNUM],[CALLTYPE],[SUBTYPE],[CUST_FULL_NAME],[PAYMENT_AMOUNT],"
		            + "[MEDICAL_CHARGES],[FINAL_MEDICAL_CHARGES],[MEDICAL_CHARGES_APPLICABLE],[STATUS],"
		            + "[CREATED_ON],[CREATED_BY],[CLIENT_ID],[PRN_NO],[MANDATE_NO],[BANK_ACCOUNT_NO],"
		            + "[NMCODE],[IFSC_CODE],[PAY_TYPE],[PAYOUT_TYPE],[RECEIPT_ACCOUNT_NO],[CHEQUE_NO],"
		            + "[RECEIPT_NO],[COLLECTION_DATE],[COLLECTION_TYPE],[AUTH_CODE],[RECV_DATE],"
		            + "[COLLECTION_AMOUNT],[SUSPENSE_AMOUNT],[POLICY_STATUS],[ASSIGNEE_NO],[CALL_SOURCE],"
		            + "[LOCATION2],[SELECTED_CLIENT_ROLE],[VENDOR_POOL_REASON],[VENDOR_REMARK],"
		            + "[BANK_CODE],[CALL_DESC],[STP_FLAG],[TOTAL_SUM_ASSURED],[MODIFIED_ON],"
		            + "[MODIFIED_BY],[STATISTICAL_CODE_B],[upl_date],[upl_name]) "

		            + "VALUES (:callId,:chdrnum,:callType,:subType,:custName,:paymentAmount,"
		            + ":medicalCharges,:finalMedicalCharges,:medicalChargesApplicable,:status,"
		            + ":createdOn,:createdBy,:clientId,:prnNo,:mandateNo,:bankAccountNo,"
		            + ":nmCode,:ifsc,:payType,:payoutType,:receiptAccNo,:chequeNo,"
		            + ":receiptNo,:collectionDate,:collectionType,:authCode,:recvDate,"
		            + ":collectionAmount,:suspenseAmount,:policyStatus,:assigneeNo,:callSource,"
		            + ":location2,:selectedClientRole,:vendorPoolReason,:vendorRemark,"
		            + ":bankCode,:callDesc,:stpFlag,:totalSumAssured,:modifiedOn,"
		            + ":modifiedBy,:statisticalCodeB,"
		            + "(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";

		    return nberUploadRepo.insertCordysStatusNbr(sql, paramList);
		    
//		 // update first remark
//			String morningQuery = "UPDATE mis SET mis.First_Remark = cs.STATUS "
//					+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN "
//					+ "(SELECT Callid, MAX(STATUS) AS STATUS FROM [payout].[dbo].[Cordys_Status_Details_Nbr] "
//					+ "GROUP BY Callid) cs ON mis.Callid = cs.CALLID WHERE mis.First_Remark IS NULL";
//			
//			// update last remark
//			String eveningQuery = "UPDATE mis SET mis.Last_Remark = cs.STATUS "
//					+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN "
//					+ "(SELECT Callid, MAX(STATUS) AS STATUS FROM [payout].[dbo].[Cordys_Status_Details_Nbr] "
//					+ "GROUP BY Callid) cs ON mis.Callid = cs.CALLID WHERE mis.First_Remark IS NOT NULL";
//			
//			jdbctemplate.update("UPDATE a SET a.STP = CASE WHEN b.STP_FLAG = 'Y' THEN 'STP' ELSE a.STP END, "
//					+ "a.First_Remark = CASE WHEN b.STP_FLAG = 'Y' THEN 'STP CASE' " + "   ELSE ISNULL(b.STATUS, '-') END, "
//					+ "a.PRN = ISNULL(b.PRN_No, '-'), " + "a.NM_code = ISNULL(b.NMCODE, '-'), "
//					+ "a.Account_no = ISNULL(b.BANK_ACCOUNT_NO, '-'), " + "a.IFSC_CODE = ISNULL(b.IFSC_CODE, '-'), "
//					+ "a.[Medical_charges] = b.[MEDICAL_CHARGES], " + "a.Medical_Flag = b.[MEDICAL_CHARGES_APPLICABLE] "
//					+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] a "
//					+ "LEFT JOIN [payout].[dbo].[Cordys_Status_Details_Nbr] b "
//					+ "ON LTRIM(RTRIM(a.Callid)) = LTRIM(RTRIM(b.CALLID))");
//			
//		    return result;
		}
		
		@Override
		public void insertAssignedbyNbr(String callID, String custType, String recvdDate, String recvdTime, String recvdBy,
		        String dateAssign, String timeAssign, String groupName, String assignee, String subGroup,
		        String assignedBy, String callCategory, String masterCallType, String callType, String subType,
		        String owner, String commitTAT, String escDate, String tracker, String callSourceRef,
		        String state, String aging, String agingHHMM, String hni, String prodCode,
		        String nri, String applicationNo, String policyNo, String notesByAssignor,
		        List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("callID", callID);
		    param.addValue("custType", custType);
		    param.addValue("recvdDate", recvdDate);
		    param.addValue("recvdTime", recvdTime);
		    param.addValue("recvdBy", recvdBy);
		    param.addValue("dateAssign", dateAssign);
		    param.addValue("timeAssign", timeAssign);
		    param.addValue("groupName", groupName);
		    param.addValue("assignee", assignee);
		    param.addValue("subGroup", subGroup);
		    param.addValue("assignedBy", assignedBy);
		    param.addValue("callCategory", callCategory);
		    param.addValue("masterCallType", masterCallType);
		    param.addValue("callType", callType);
		    param.addValue("subType", subType);
		    param.addValue("owner", owner);
		    param.addValue("commitTAT", commitTAT);
		    param.addValue("escDate", escDate);
		    param.addValue("tracker", tracker);
		    param.addValue("callSourceRef", callSourceRef);
		    param.addValue("state", state);
		    param.addValue("aging", aging);
		    param.addValue("agingHHMM", agingHHMM);
		    param.addValue("hni", hni);
		    param.addValue("prodCode", prodCode);
		    param.addValue("nri", nri);
		    param.addValue("applicationNo", applicationNo);
		    param.addValue("policyNo", policyNo);
		    param.addValue("notesByAssignor", notesByAssignor);
            paramList.add(param);
		}
		
//		@Override
//		public String insertAssignedbyNbr(List<MapSqlParameterSource> paramList, HttpSession s) {
//
//		    UserModel user = (UserModel) s.getAttribute("user");
//		    String username = user.getEmpid();
//
//		    jdbctemplate.update("truncate table [payout].[dbo].[Nbr_Assignedby_Data]");
//		    String sql = "insert into [payout].[dbo].[Nbr_Assignedby_Data] "
//		            + "([CallID],[CustType],[RecvdDate],[RecvdTime],[RecvdBy],[DateAssign],[TimeAssign],[GroupName],[Assignee],"
//		            + "[SubGroup],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],"
//		            + "[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],"
//		            + "[Notes_by_Assignor],[upl_date],[upl_name]) "
//		            + "values (:callID,:custType,:recvdDate,:recvdTime,:recvdBy,:dateAssign,:timeAssign,:groupName,:assignee,"
//		            + ":subGroup,:assignedBy,:callCategory,:masterCallType,:callType,:subType,:owner,:commitTAT,:escDate,"
//		            + ":tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,"
//		            + ":notesByAssignor,(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";
//
////		    jdbctemplate.update("UPDATE mis SET mis.Assignment_date = abd.DateAssign, mis.Assignment_remark = abd.Notes_by_Assignor ,mis.Subgroup = abd.SubGroup "
////		    		+ "FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN [payout].[dbo].[Nbr_Assignedby_Data] abd ON mis.Callid = abd.CallID ");
//		    
//		    jdbctemplate.update("UPDATE mis SET mis.Assignment_date=abd.DateAssign, mis.Assignment_remark=abd.Notes_by_Assignor, mis.Subgroup=abd.SubGroup " +
//		            "FROM tbl_Nbr_newMISExport mis INNER JOIN Nbr_Assignedby_Data abd ON mis.Callid=abd.CallID " +
//		            "WHERE abd.SubType='New Business Refund'");
//		    
//		    jdbctemplate.update("UPDATE tbl_Nbr_newMISExport SET Final_Remarks = CASE " +
//		            "WHEN Subgroup='SPC' THEN 'Assigned to SPC' WHEN Subgroup='Branch' THEN 'Assigned to Branch' ELSE Final_Remarks END " +
//		            "WHERE Subgroup IN ('SPC','Branch')");
//		  
//		    jdbctemplate.update(
//		    	    "UPDATE tbl_Nbr_newMISExport " +
//		    	    "SET Final_Remarks = CASE " +
//		    	    "WHEN Subgroup='CSU-Corres' AND (" +
//		    	    "Assignment_Remark='Receipting has been cancelled no amount available in suspense hence kindly close the call,' OR " +
//		    	    "Assignment_Remark='Receipting not done no amount available in suspense hence kindly close the call,' OR " +
//		    	    "Assignment_Remark='No amount available in suspense hence kindly close the call,' OR " +
//		    	    "Assignment_Remark='Policy status inforce kindly call log under correct CT/ST hence close the call,' OR " +
//		    	    "Assignment_Remark LIKE 'Payment processed done successfully%' OR " +
//		    	    "Assignment_Remark='100% TOF done no amount available in suspense hence close the call' OR " +
//		    	    "Assignment_Remark LIKE '%close the call%' OR " +
//		    	    "Assignment_Remark LIKE '%PRN%' OR " +
//		    	    "Assignment_Remark LIKE '%UTRN%' OR " +
//		    	    "Assignment_Remark LIKE 'Payment processed%') " +
//		    	    "THEN 'Assigned to CSU closure' " +
//		    	    "WHEN Subgroup='CSU-Corres' THEN 'Assigned to CSU requirement' " +
//		    	    "ELSE Final_Remarks END " +
//		    	    "WHERE Subgroup='CSU-Corres'"
//		    	);
//		    
//		    return nberUploadRepo.insertAssignedbyNbr(sql, paramList);
//		}
//		
		@Override
		public String insertAssignedbyNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();

		    // 1. Truncate table
		    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[Nbr_Assignedby_Data]");

		    // 2. Insert query
		    String sql = "INSERT INTO [payout].[dbo].[Nbr_Assignedby_Data] "
		            + "([CallID],[CustType],[RecvdDate],[RecvdTime],[RecvdBy],[DateAssign],[TimeAssign],[GroupName],[Assignee],"
		            + "[SubGroup],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],"
		            + "[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],"
		            + "[Notes_by_Assignor],[upl_date],[upl_name]) "
		            + "VALUES (:callID,:custType,:recvdDate,:recvdTime,:recvdBy,:dateAssign,:timeAssign,:groupName,:assignee,"
		            + ":subGroup,:assignedBy,:callCategory,:masterCallType,:callType,:subType,:owner,:commitTAT,:escDate,"
		            + ":tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,"
		            + ":notesByAssignor,(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";

		    // 3. First insert all uploaded records
		    String result = nberUploadRepo.insertAssignedbyNbr(sql, paramList);

		    // 4.Update assigned_by data in MIS
		    jdbctemplate.update("UPDATE mis SET mis.Assignment_date = abd.DateAssign, mis.Assignment_remark = abd.Notes_by_Assignor FROM [payout].[dbo].[tbl_Nbr_newMISExport] mis INNER JOIN [payout].[dbo].[Nbr_Assignedby_Data] abd ON mis.Callid = abd.CallID");
		    
		    // 5. Update Assignment details
		    jdbctemplate.update(
		            "UPDATE mis " +
		            "SET mis.Assignment_date = abd.DateAssign, " +
		            "mis.Assignment_remark = abd.Notes_by_Assignor, " +
		            "mis.Subgroup = abd.SubGroup " +
		            "FROM tbl_Nbr_newMISExport mis " +
		            "INNER JOIN Nbr_Assignedby_Data abd ON mis.Callid = abd.CallID " +
		            "WHERE abd.SubType = 'New Business Refund'"
		    );

		    // 6. Update SPC / Branch remarks
		    jdbctemplate.update(
		            "UPDATE tbl_Nbr_newMISExport " +
		            "SET Final_Remarks = CASE " +
		            "WHEN Subgroup = 'SPC' THEN 'Assigned to SPC' " +
		            "WHEN Subgroup = 'Branch' THEN 'Assigned to Branch' " +
		            "ELSE Final_Remarks END " +
		            "WHERE Subgroup IN ('SPC','Branch')"
		    );

		    // 7. Update CSU remarks
		    jdbctemplate.update(
		    	    "UPDATE tbl_Nbr_newMISExport " +
		    	    "SET Final_Remarks = CASE " +
		    	    "WHEN (" +
		    	    "Assignment_Remark='Receipting has been cancelled no amount available in suspense hence kindly close the call,' OR " +
		    	    "Assignment_Remark='Receipting not done no amount available in suspense hence kindly close the call,' OR " +
		    	    "Assignment_Remark='No amount available in suspense hence kindly close the call,' OR " +
		    	    "Assignment_Remark='Policy status inforce kindly call log under correct CT/ST hence close the call,' OR " +
		    	    "Assignment_Remark LIKE 'Payment processed done successfully%' OR " +
		    	    "Assignment_Remark='100% TOF done no amount available in suspense hence kindly close the call' OR " +
		    	    "Assignment_Remark LIKE '%close the call%' OR " +
		    	    "Assignment_Remark LIKE '%PRN%' OR " +
		    	    "Assignment_Remark LIKE '%UTRN%' OR " +
		    	    "Assignment_Remark LIKE 'Payment processed%' OR " +
		    	    "Assignment_Remark LIKE '%call is closed%' OR " +
		    	    "Assignment_Remark LIKE '%Policy status Inforce hence call log under correct CT/ST%' OR " +
		    	    "Assignment_Remark LIKE '%status Inforce kindly call log under correct CT/ST%') " +
		    	    "THEN 'Assigned to CSU closure' " +
		    	    "ELSE 'Assigned to CSU requirement' " +
		    	    "END " +
		    	    "WHERE Subgroup='CSU-Corres'"
		    	);
		   
		    return result;
		}
		@Override
		public void insertPRNupload(String callID, String prn,List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("callID", callID);
		    param.addValue("prn", prn);
            paramList.add(param);
		}
		
		@Override
		public String insertPRNupload(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();
		    
		    jdbctemplate.update("truncate table Nbr_PRN_Upload");

		    String sql = "INSERT INTO [payout].[dbo].[Nbr_PRN_Upload] ([CallID],[PRN],[upl_date],[upl_name]) VALUES (:callID, :prn, CAST(GETDATE() AS DATE), '" + username + "')";

		    String result = nberUploadRepo.insertPRNupload(sql, paramList);

		//   jdbctemplate.update(
		   //     "UPDATE m SET m.Final_Remarks='Payment processed/Disbursal-pending',m.PRN = p.PRN FROM tbl_Nbr_newMISExport m INNER JOIN Nbr_PRN_Upload p ON LTRIM(RTRIM(m.CallID))=LTRIM(RTRIM(p.CallID))");

		//   jdbctemplate.update("UPDATE m SET m.PRN = p.PRN FROM tbl_Nbr_newMISExport m INNER JOIN Nbr_PRN_Upload p ON LTRIM(RTRIM(m.CallID))=LTRIM(RTRIM(p.CallID))");
		   
		   jdbctemplate.update(
				    "UPDATE m SET m.PRN = p.PRN FROM tbl_Nbr_newMISExport m INNER JOIN Nbr_PRN_Upload p ON LTRIM(RTRIM(m.CallID)) = LTRIM(RTRIM(p.CallID)) WHERE p.PRN IS NOT NULL AND LTRIM(RTRIM(p.PRN)) <> ''");
		   
		    return result;
		}
		
		@Override
		public void insertRemarkupload(String callID, String finalremark, String assignmentremark,List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("callID", callID);
		    param.addValue("finalremark", finalremark);
		    param.addValue("assignmentremark", assignmentremark);
            paramList.add(param);
		}
		
		@Override
		public String insertRemarkupload(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();
		    
		    jdbctemplate.update("truncate table Nbr_Remarks_Upload");

		    String sql = "INSERT INTO [payout].[dbo].[Nbr_Remarks_Upload] "
		            + "([CallID],[FinalRemark],[AssignmentRemark],[upl_date],[upl_name]) "
		            + "VALUES (:callID, :finalremark, :assignmentremark, CAST(GETDATE() AS DATE), '" + username + "')";
		    
		    String result = nberUploadRepo.insertRemarkupload(sql, paramList);
		    
		    jdbctemplate.update(
		            "UPDATE a SET a.Final_Remarks = b.FinalRemark, a.Assignment_Remark = b.AssignmentRemark FROM tbl_Nbr_newMISExport a INNER JOIN Nbr_Remarks_Upload b ON LTRIM(RTRIM(a.CallID)) = LTRIM(RTRIM(b.CallID))");
		    
		    jdbctemplate.update("update tbl_Nbr_newMISExport set Hold_Flag= null");

		    jdbctemplate.update("update tbl_Nbr_newMISExport set Hold_Flag='Y' where Final_Remarks in ('Policy on hold','Policy on hold_DOR')");
		    
		    return result;
		}
		
		@Override
		public void insertCallClosedNbr(
		        String callId, String callType, String tracker, String callStatus,
		        String closedBy, String closedDate, String recvdBy, String subType,
		        String commitTAT, String originalTat, String closeReason, String location1,
		        String owner, String defectReason, String callCategory, String custId,
		        String custType, String applicationNo, String policyNo, String hni,
		        String status, String pruCustID, String agentType, String clientType,
		        String docPin, String callSourceRef, String closureType, String areaCode,
		        String tatDate, String strField2, String closedTime, String allotedId, 
		        String recvdTime, String reopenedBy, String reopenedDateTime,
		        String reopenedClosedBy, String reopenedClosedDateTime,
		        String sentDt, String recdDt,
		        List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("callId", callId);
		    param.addValue("callType", callType);
		    param.addValue("tracker", tracker);
		    param.addValue("callStatus", callStatus);
		    param.addValue("closedBy", closedBy);
		    param.addValue("closedDate", closedDate);
		    param.addValue("recvdBy", recvdBy);
		    param.addValue("subType", subType);
		    param.addValue("commitTAT", commitTAT);
		    param.addValue("originalTat", originalTat);
		    param.addValue("closeReason", closeReason);
		    param.addValue("location1", location1);
		    param.addValue("owner", owner);
		    param.addValue("defectReason", defectReason);
		    param.addValue("callCategory", callCategory);
		    param.addValue("custId", custId);
		    param.addValue("custType", custType);
		    param.addValue("applicationNo", applicationNo);
		    param.addValue("policyNo", policyNo);
		    param.addValue("hni", hni);
		    param.addValue("status", status);
		    param.addValue("pruCustID", pruCustID);
		    param.addValue("agentType", agentType);
		    param.addValue("clientType", clientType);
		    param.addValue("docPin", docPin);
		    param.addValue("callSourceRef", callSourceRef);
		    param.addValue("closureType", closureType);
		    param.addValue("areaCode", areaCode);
		    param.addValue("tatDate", tatDate);
		    param.addValue("strField2", strField2);
		    param.addValue("closedTime", closedTime);
		    param.addValue("allotedId", allotedId);
		    param.addValue("recvdTime", recvdTime);
		    param.addValue("reopenedBy", reopenedBy);
		    param.addValue("reopenedDateTime", reopenedDateTime);
		    param.addValue("reopenedClosedBy", reopenedClosedBy);
		    param.addValue("reopenedClosedDateTime", reopenedClosedDateTime);
		    param.addValue("sentDt", sentDt);
		    param.addValue("recdDt", recdDt);

		    paramList.add(param);
		}
		
//		@Override
//		public String insertCallClosedNbr(List<MapSqlParameterSource> paramList, HttpSession s) {
//
//		    UserModel user = (UserModel) s.getAttribute("user");
//		    String username = user.getEmpid();
//
//		    jdbctemplate.update("truncate table [payout].[dbo].[Nbr_CallClosed_Today]");
//
//		    String sql = "insert into [payout].[dbo].[Nbr_CallClosed_Today] "
//		            + "([CallID],[CallType],[Tracker],[CallStatus],[ClosedBy],[ClosedDate],[RecvdBy],[SubType],"
//		            + "[CommitTAT],[OriginalTat],[CloseReason],[Location1],[Owner],[Defect_Reason],[CallCategory],"
//		            + "[CustID],[CustType],[ApplicationNo],[PolicyNo],[HNI],[Status],[PruCustID],[AgentType],[ClientType],"
//		            + "[DocPin],[CallSourceRef],[ClosureType],[AreaCode],[TATDate],[strField2],[ClosedTime],[AllotedId],"
//		            + "[RecvdTime],[ReOpenedBy],[ReOpenedDateTime],[ReOpenedClosedBy],[ReOpenedClosedDateTime],[SentDt],[RecdDt],[upl_date],[upl_name]) "
//		            + "values "
//		            + "(:callId,:callType,:tracker,:callStatus,:closedBy,:closedDate,:recvdBy,:subType,"
//		            + ":commitTAT,:originalTat,:closeReason,:location1,:owner,:defectReason,:callCategory,"
//		            + ":custId,:custType,:applicationNo,:policyNo,:hni,:status,:pruCustID,:agentType,:clientType,"
//		            + ":docPin,:callSourceRef,:closureType,:areaCode,:tatDate,:strField2,:closedTime,:allotedId,"
//		            + ":recvdTime,:reopenedBy,:reopenedDateTime,:reopenedClosedBy,:reopenedClosedDateTime,:sentDt,:recdDt,"
//		            + "(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";
//	    
//		    jdbctemplate.update("update a set a.Final_Remarks='Call closed' from tbl_Nbr_newMISExport a,Nbr_CallClosed_Today b where a.Callid=b.CallID");
//
//		    return nberUploadRepo.insertCallClosedNbr(sql, paramList);
//		}
		
		@Override
		public String insertCallClosedNbr(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();

		    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[Nbr_CallClosed_Today]");

		    String sql = "insert into [payout].[dbo].[Nbr_CallClosed_Today] "
		            + "([CallID],[CallType],[Tracker],[CallStatus],[ClosedBy],[ClosedDate],[RecvdBy],[SubType],"
		            + "[CommitTAT],[OriginalTat],[CloseReason],[Location1],[Owner],[Defect_Reason],[CallCategory],"
		            + "[CustID],[CustType],[ApplicationNo],[PolicyNo],[HNI],[Status],[PruCustID],[AgentType],[ClientType],"
		            + "[DocPin],[CallSourceRef],[ClosureType],[AreaCode],[TATDate],[strField2],[ClosedTime],[AllotedId],"
		            + "[RecvdTime],[ReOpenedBy],[ReOpenedDateTime],[ReOpenedClosedBy],[ReOpenedClosedDateTime],[SentDt],[RecdDt],[upl_date],[upl_name]) "
		            + "values "
		            + "(:callId,:callType,:tracker,:callStatus,:closedBy,:closedDate,:recvdBy,:subType,"
		            + ":commitTAT,:originalTat,:closeReason,:location1,:owner,:defectReason,:callCategory,"
		            + ":custId,:custType,:applicationNo,:policyNo,:hni,:status,:pruCustID,:agentType,:clientType,"
		            + ":docPin,:callSourceRef,:closureType,:areaCode,:tatDate,:strField2,:closedTime,:allotedId,"
		            + ":recvdTime,:reopenedBy,:reopenedDateTime,:reopenedClosedBy,:reopenedClosedDateTime,:sentDt,:recdDt,"
		            + "(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";

		    
		    // First insert the uploaded data
		    String result = nberUploadRepo.insertCallClosedNbr(sql, paramList);

		    jdbctemplate.update(
					"update a set a.Call_close_Assignment_date = b.ClosedDate from tbl_Nbr_newMISExport a,Nbr_CallClosed_Today b where a.Callid=b.CallID");
		    
		    // Then update Final_Remarks
		    jdbctemplate.update(
		        "UPDATE a SET a.Final_Remarks = 'Call closed' FROM tbl_Nbr_newMISExport a INNER JOIN Nbr_CallClosed_Today b ON a.Callid = b.CallID"
		    );

		    return result;
		}
		
		@Override
		public void insertDisbursalSpoolCases(
		        String reqnno, String authdate, String clntnum, String payamt, String tdstot, String gross,
		        String reqntype, String chdrnum, String lgivname, String lsurName, String cnttype,
		        String ctypeddes, String pymtsurc, String paymentRefNo, String paymentStatus, String payType,
		        String samplingStatus, String exceptionStatus, String tdsStatus, String pickedForDisbursal,
		        String disbursalDate, String dmsBaseUploadFlag, String dmsDisbursalUploadFlag,
		        String dmsRejectionUploadFlag, String dmsReverseUploadFlag, String dmsAirwayUploadFlag,
		        String reversalStatus, String reversalPrn, String spaarcCallStatus, String bankPaytype,
		        String chequeSortingFlag, String disbursalFinalStatus, String bankacckey, String rejectionReason,
		        String sequenceNo, String exceptionRemarks, String samplingRemark, String reversalRemarks,
		        String dependentNo, String memberNo, String policyAdminSystem,
		        List<MapSqlParameterSource> paramList) {

		    MapSqlParameterSource param = new MapSqlParameterSource();

		    param.addValue("reqnno", reqnno);
		    param.addValue("authdate", authdate);
		    param.addValue("clntnum", clntnum);
		    param.addValue("payamt", payamt);
		    param.addValue("tdstot", tdstot);
		    param.addValue("gross", gross);
		    param.addValue("reqntype", reqntype);
		    param.addValue("chdrnum", chdrnum);
		    param.addValue("lgivname", lgivname);
		    param.addValue("lsurName", lsurName);
		    param.addValue("cnttype", cnttype);
		    param.addValue("ctypeddes", ctypeddes);
		    param.addValue("pymtsurc", pymtsurc);
		    param.addValue("paymentRefNo", paymentRefNo);
		    param.addValue("paymentStatus", paymentStatus);
		    param.addValue("payType", payType);
		    param.addValue("samplingStatus", samplingStatus);
		    param.addValue("exceptionStatus", exceptionStatus);
		    param.addValue("tdsStatus", tdsStatus);
		    param.addValue("pickedForDisbursal", pickedForDisbursal);
		    param.addValue("disbursalDate", disbursalDate);
		    param.addValue("dmsBaseUploadFlag", dmsBaseUploadFlag);
		    param.addValue("dmsDisbursalUploadFlag", dmsDisbursalUploadFlag);
		    param.addValue("dmsRejectionUploadFlag", dmsRejectionUploadFlag);
		    param.addValue("dmsReverseUploadFlag", dmsReverseUploadFlag);
		    param.addValue("dmsAirwayUploadFlag", dmsAirwayUploadFlag);
		    param.addValue("reversalStatus", reversalStatus);
		    param.addValue("reversalPrn", reversalPrn);
		    param.addValue("spaarcCallStatus", spaarcCallStatus);
		    param.addValue("bankPaytype", bankPaytype);
		    param.addValue("chequeSortingFlag", chequeSortingFlag);
		    param.addValue("disbursalFinalStatus", disbursalFinalStatus);
		    param.addValue("bankacckey", bankacckey);
		    param.addValue("rejectionReason", rejectionReason);
		    param.addValue("sequenceNo", sequenceNo);
		    param.addValue("exceptionRemarks", exceptionRemarks);
		    param.addValue("samplingRemark", samplingRemark);
		    param.addValue("reversalRemarks", reversalRemarks);
		    param.addValue("dependentNo", dependentNo);
		    param.addValue("memberNo", memberNo);
		    param.addValue("policyAdminSystem", policyAdminSystem);

		    paramList.add(param);
		}
		
		@Override
		public String insertDisbursalSpoolCases(List<MapSqlParameterSource> paramList, HttpSession s) {

		    UserModel user = (UserModel) s.getAttribute("user");
		    String username = user.getEmpid();

		   // jdbctemplate.update("truncate table [payout].[dbo].[DisbursalSpoolCases_Nbr]");

		    String sql = "insert into [payout].[dbo].[DisbursalSpoolCases_Nbr] "
		            + "([REQNNO],[AUTHDATE],[CLNTNUM],[PAYAMT],[TDSTOT],[GROSS],[REQNTYPE],[CHDRNUM],"
		            + "[LGIVNAME],[LSURNAME],[CNTTYPE],[CTYPEDES],[PYMTSURC],[PAYMENT_REF_NO],[PAYMENT_STATUS],[PAY_TYPE],"
		            + "[SAMPLING_STATUS],[EXCEPTION_STATUS],[TDS_STATUS],[PICKED_FOR_DISBURSAL],[DISBURSAL_DATE],"
		            + "[DMS_BASE_UPLOAD_FLAG],[DMS_DISBURSAL_UPLOAD_FLAG],[DMS_REJECTION_UPLOAD_FLAG],"
		            + "[DMS_REVERSE_UPLOAD_FLAG],[DMS_AIRWAY_UPLOAD_FLAG],[REVERSAL_STATUS],[REVERSAL_PRN],"
		            + "[SPAARC_CALL_STATUS],[BANK_PAYTYPE],[CHEQUE_SORTING_FLAG],[DISBURSAL_FINAL_STATUS],[BANKACCKEY],"
		            + "[REJECTION_REASON],[SEQUENCE_NO],[EXCEPTION_REMARKS],[SAMPLING_REMARK],[REVERSAL_REMARKS],"
		            + "[DEPENDENT_NO],[MEMBER_NO],[POLICY_ADMIN_SYSTEM],[upl_date],[upl_name]) "
		            + "values "
		            + "(:reqnno,:authdate,:clntnum,:payamt,:tdstot,:gross,:reqntype,:chdrnum,"
		            + ":lgivname,:lsurName,:cnttype,:ctypeddes,:pymtsurc,:paymentRefNo,:paymentStatus,:payType,"
		            + ":samplingStatus,:exceptionStatus,:tdsStatus,:pickedForDisbursal,:disbursalDate,"
		            + ":dmsBaseUploadFlag,:dmsDisbursalUploadFlag,:dmsRejectionUploadFlag,"
		            + ":dmsReverseUploadFlag,:dmsAirwayUploadFlag,:reversalStatus,:reversalPrn,"
		            + ":spaarcCallStatus,:bankPaytype,:chequeSortingFlag,:disbursalFinalStatus,:bankacckey,"
		            + ":rejectionReason,:sequenceNo,:exceptionRemarks,:samplingRemark,:reversalRemarks,"
		            + ":dependentNo,:memberNo,:policyAdminSystem,"
		            + "(SELECT CAST(GETDATE() AS DATE)),('" + username + "'))";

		    return nberUploadRepo.insertDisbursalSpoolCases(sql, paramList);
		}
}
