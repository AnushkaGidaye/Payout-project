package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderUploadRepo;

@Service
public class SurrenderUploadServiceImpl implements SurrenderUploadService {

	@Autowired
	SurrenderUploadRepo surrenderUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertcordysreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Case_Status_Report_Surrender]");
		String sql = "insert into [payout].[dbo].[Cordys_Case_Status_Report_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[BANK_NAME],[BANK_ACCOUNT_NO],[MICR_CODE],[IFSC_CODE],[SACS_CODE],[SACS_TYPE],[PAYOUT_TYPE],[PAYOUT_AMOUNT],[RECVDDATE],[PROCESSED_DATE],[CLIENT_ID],[CUSTOMER_NAME],[PAY_TYPE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[ASSIGNEE_NAME],[ASSIGNEE_NO],[INSTRUCTIONS],[MEDICAL],[STAMP_DUTY],[upl_date],[upl_name]) values (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:bankName,:bankAccountNo,:micrCode,:ifscCode,:sacsCode,:sacsType,:payoutType,:payoutAmount,:receivedDate,:processedDate,:clientId,:customerName,:payType,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,:assigneeName,:assigneeNo,:instructions,:medical,:stampDuty,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		jdbctemplate
				.update("update Cordys_Case_Status_Report_Surrender set de_flag ='Y' where BANK_ACCOUNT_NO is null");
//		jdbctemplate.update("");
//		jdbctemplate.update("");

		return surrenderUploadRepo.insertcordysreport(sql, paramList);
	}

	@Override
	public void insertcordysreport(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String bankName, String bankAccountNo, String micrCode, String ifscCode, String sacsCode, String sacsType,
			String payoutType, String payoutAmount, String receivedDate, String processedDate, String clientId,
			String customerName, String payType, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, String assigneeName, String assigneeNo, String instructions,
			String medical, String stampDuty, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("bankName", bankName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("micrCode", micrCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("sacsCode", sacsCode);
		param.addValue("sacsType", sacsType);
		param.addValue("payoutType", payoutType);
		param.addValue("payoutAmount", payoutAmount);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("clientId", clientId);
		param.addValue("customerName", customerName);
		param.addValue("payType", payType);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);
		param.addValue("assigneeName", assigneeName);
		param.addValue("assigneeNo", assigneeNo);
		param.addValue("instructions", instructions);
		param.addValue("medical", medical);
		param.addValue("stampDuty", stampDuty);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertthirdpartypayment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[Third_Party_Payment_Data_freelook]");
		String sql = "insert into [payout].[dbo].[Third_Party_Payment_Data_freelook] ([Application_Number],[Contract_number],[Third_party_name],[Genders],[Birthdate],[Nation],[Addrs01],[Addrs02],[Addrs03],[Pin_code],[City_Name],[State],[Rescountry],[Pep],[Recipt_number],[Pancard],[Ckycnumber],[Datime],[upl_date],[upl_name]) values (:applicationNumber,:contractNumber,:thirdPartyName,:genders,:birthdate,:nation,:addressLine1,:addressLine2,"
				+ ":addressLine3,:pinCode,:cityName,:state,:resCountry,:pep,:receiptNumber,:panCard,:ckycNumber,:dateTime,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertthirdpartypayment(sql, paramList);
	}

//	
//	@Override
//	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
//			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
//			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
//			String receiptNumber, String panCard, String ckycNumber, String dateTime,
//			List<MapSqlParameterSource> list) {
//		// TODO Auto-generated method stub
//		
//	}

//	@Override
//	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
//			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
//			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
//			String receiptNumber, String panCard, String ckycNumber, String dateTime,
//			List<MapSqlParameterSource> list) {
//		// TODO Auto-generated method stub
//		
//	}
//	
//	
	@Override
	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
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

	// ================================================================================================================================================================================================

	@Override
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook]");
		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_freelook] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertsparrcAssignment(sql, paramList);
	}

	@Override
	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("custType", custType);
		param.addValue("recvdDate", recvdDate);
		param.addValue("recvdTime", recvdTime);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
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
		param.addValue("channelDescription9", channelDescription9);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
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
	// ================================================================================================================================================================================================

	@Override
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Payout_Collection_Prompt_freelook]");
		String sql = "insert into [payout].[dbo].[Payout_Collection_Prompt_freelook] ([Contract_Number],[Receipt_Number],[Cust_Full_Name],[Pay_Type],[Receipt_Date],[Orig_Amount],[Cheque_Number],[Cheque_Date],[Cheque_Type],[Bank_Code],[Money_Realization_Date],[Reverse_Rept],[upl_date],[upl_name]) values  (:contractNumber,:receiptNumber,:custFullName,:payType,:receiptDate,:origAmount,:chequeNumber,:chequeDate,:chequeType,:bankCode,:moneyRealizationDate,:reverseRept,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertpayoutcollection(sql, paramList);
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

// ================================================================================================================================================================================================

	@Override
	public String insertAssignmentMasterFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Assignment_Master_File_freelook]");
		String sql = "insert into [payout].[dbo].[Assignment_Master_File_freelook] ([LOCATION],[Groupname],[Subgroup],[Assignee],[upl_date],[upl_name]) values (:location,:groupName,:subGroup,:assignee,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertassignmentmaster(sql, paramList);
	}

	@Override
	public void insertAssignmentMasterFile(String location, String groupName, String subGroup, String assignee,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("location", location);
		param.addValue("groupName", groupName);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		paramList.add(param);

	}
	// =================================================================================================================================

	@Override
	public String insertBulkAssignmentClosure(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Assignment_Closure_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Assignment_Closure_format_freelook] ([CallID],[AssigneeGroup],[SubGroup],[Assignee],[NotesByAssignee],[DocumentReceived],[upl_date],[upl_name]) values (:callID,:assigneeGroup,:subGroup,:assignee,:notesByAssignee,:documentReceived,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertassignmentmaster(sql, paramList);
	}

	@Override
	public void insertBulkAssignmentClosure(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignee, String documentReceived, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("assigneeGroup", assigneeGroup);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		param.addValue("notesByAssignee", notesByAssignee);
		param.addValue("documentReceived", documentReceived);
		paramList.add(param);

	}
	// ===============================================================================================================================================================================================================================================================

	@Override
	public String insertBulkAssignmentCreation(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Assignment_Creation_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Assignment_Creation_format_freelook] ([CallID],[AssigneeGroup],[SubGroup],[Assignee],[NotesByAssignor],[Decision],[upl_date],[upl_name]) values "
				+ "(:callID,:assigneeGroup,:subGroup,:assignee,:notesByAssignor,:decision,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertBulkAssignmentCreation(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignor, String decision, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("assigneeGroup", assigneeGroup);
		param.addValue("subGroup", subGroup);
		param.addValue("assignee", assignee);
		param.addValue("notesByAssignor", notesByAssignor);
		param.addValue("decision", decision);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertNewMedicalCharges(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[New_Medical_Charges_updatedV2_freelook]");
		String sql = "insert into [payout].[dbo].[New_Medical_Charges_updatedV2_freelook] ([Medical_Descrepancies_Code_in_LA],[Medical_Code_Description],[UHC_Alinea],[HA],[HI],[Gowelnext],[CML],[Visit_Health],[Dummy_Code],[upl_date],[upl_name]) values"
				+ " (:medicalDescrepanciescode,:MedicalCodeDescription,:UHC,:HA,:HI,:Gowelnext,:CML,:visitHealth,:dummyCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertNewMedicalCharges(String medicalDescrepanciescode, String MedicalCodeDescription, String UHC,
			String HA, String HI, String Gowelnext, String CML, String visitHealth, String dummyCode,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("medicalDescrepanciescode", medicalDescrepanciescode);
		param.addValue("MedicalCodeDescription", MedicalCodeDescription);
		param.addValue("UHC", UHC);
		param.addValue("HA", HA);
		param.addValue("HI", HI);
		param.addValue("Gowelnext", Gowelnext);
		param.addValue("CML", CML);
		param.addValue("visitHealth", visitHealth);
		param.addValue("dummyCode", dummyCode);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertBulkcallclosureformat(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Bulk_Call_Closure_format_freelook]");
		String sql = "insert into [payout].[dbo].[Bulk_Call_Closure_format_freelook] ([CallID],[CloseDesc],[Closuretype],[DefectReason],[upl_date],[upl_name]) values "
				+ "(:callID,:closeDesc,:closureType,:defectReason,(SELECT CAST( GETDATE() AS Date )),('" + username
				+ "'))";
		return surrenderUploadRepo.insertassignmentcreation(sql, paramList);
	}

	@Override
	public void insertBulkcallclosureformat(String callID, String closeDesc, String closureType, String defectReason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("closeDesc", closeDesc);
		param.addValue("closureType", closureType);
		param.addValue("defectReason", defectReason);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertSumAssured(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Sum_Assured_freelook]");
		String sql = "insert into [payout].[dbo].[Sum_Assured_freelook] ([ContractNumber],[TotalSumInsured],[upl_date],[upl_name]) values "
				+ "(:contractNumber,:totalSumInsured,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return surrenderUploadRepo.insertSumAssured(sql, paramList);
	}

	@Override
	public void insertSumAssured(String contractNumber, String totalSumInsured, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("totalSumInsured", totalSumInsured);
		paramList.add(param);

	}

//------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String insertMedicalTrigger(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Medical_Trigger_Cases_freelook]");
		String sql = "insert into [payout].[dbo].[Medical_Trigger_Cases_freelook] ([ContractNumber],[TransactionCode],[MedRecdAtBranchDt],[ZdoctorCode],[TotalSumInsured],[Call_ID],[upl_date],[upl_name]) values "
				+ "(:contractNumber,:transactionCode,:medRecdBranch,:zdoctorCode,:totalSumInsured,:callID,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertMedicalTriggerCase(sql, paramList);
	}

	@Override
	public void insertMedicalTrigger(String contractNumber, String transactionCode, String medRecdBranch,
			String zdoctorCode, String totalSumInsured, String callID, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("transactionCode", transactionCode);
		param.addValue("medRecdBranch", medRecdBranch);
		param.addValue("zdoctorCode", zdoctorCode);
		param.addValue("totalSumInsured", totalSumInsured);
		param.addValue("callID", callID);
		paramList.add(param);

	}

	@Override
	public String insertMedicalFixFile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[DrcodeFreelookCharges]");
		String sql = "insert into [payout].[dbo].[DrcodeFreelookCharges] ( [DoctorCode],[test],[charges],[upl_date],[upl_name]) values "
				+ "(:doctorcode,:test,:charges,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return surrenderUploadRepo.insertMedicalFixFile(sql, paramList);
	}

	@Override
	public void insertMedicalFixFile(String doctorcode, String test, String charges,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("doctorcode", doctorcode);
		param.addValue("test", test);
		param.addValue("charges", charges);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertMasterchequelist(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[AssignmentMasterChequeList]");
		String sql = "insert into [payout].[dbo].[AssignmentMasterChequeList]([master_code],[product_code],[application_no],[master_policy_no],[source_code],[assignee_code],[master_name],[bank_account_no],[bank_name],[nm_code],[ifsc_code],[call_log_policy_status],[Call_log_RefundPremiums],[call_log_new_business_refund],[Freelook_RefundPremium_LoanCancellation],[new_business_refund],[excess_refund],[Surrender],[noc_given_by_master],[upl_date],[upl_name]) values "
				+ "(:masterCode,:productCode,:applicationNo,:masterPolicyNo,:sourceCode,:assigneeCode,:masterName,"
				+ ":bankAccNo,:bankName,:nMCode,:ifscCode,:callLogPolicyStatusFreelook,:underRefundPremiums,:underNewBusinessRefund,"
				+ ":loanCancellation,:newBusinessRefund,:excessRefund,:surrender,:nocGivenByMaster,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertMasterchequelist(sql, paramList);
	}

	@Override
	public void insertMasterchequelist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccNo,
			String bankName, String nMCode, String ifscCode, String callLogPolicyStatusFreelook,
			String underRefundPremiums, String underNewBusinessRefund, String loanCancellation,
			String newBusinessRefund, String excessRefund, String surrender, String nocGivenByMaster,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("masterCode", masterCode);
		param.addValue("productCode", productCode);
		param.addValue("applicationNo", applicationNo);
		param.addValue("masterPolicyNo", masterPolicyNo);
		param.addValue("sourceCode", sourceCode);
		param.addValue("assigneeCode", assigneeCode);
		param.addValue("masterName", masterName);
		param.addValue("bankAccNo", bankAccNo);
		param.addValue("bankName", bankName);
		param.addValue("nMCode", nMCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callLogPolicyStatusFreelook", callLogPolicyStatusFreelook);
		param.addValue("underRefundPremiums", underRefundPremiums);
		param.addValue("underNewBusinessRefund", underNewBusinessRefund);
		param.addValue("loanCancellation", loanCancellation);
		param.addValue("newBusinessRefund", newBusinessRefund);
		param.addValue("excessRefund", excessRefund);
		param.addValue("surrender", surrender);
		param.addValue("nocGivenByMaster", nocGivenByMaster);
		paramList.add(param);

	}

	@Override
	public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender]");

		String sql = "insert into [payout].[dbo].[Cordys_Status_Allocation_PRN_Surrender] ([CONTRACT_NO],[CALL_ID],[CALL_TYPE],[SUB_TYPE],[STATUS],[VENDOR],[MANDATE_NUMBER],[PRN_NUMBER],[SPAARC_STATUS],[SPAARC_REMARKS],[LE_ERROR],[RECVDDATE],[PROCESSED_DATE],[ALLOCATION_DATE],[MODIFIED_BY],[CNTRL_M_STATUS],[CNTRL_M_PRN_NO],[CNTRL_M_MANDATE_NO],[upl_date],[upl_name]) values"
				+ " (:contractNo,:callId,:callType,:subType,:status,:vendor,:mandateNumber,:prnNumber,:spaarcStatus,:spaarcRemarks,:leerror,:receivedDate,:processedDate,:allocationDate,:modifiedBy,:cntrlMStatus,:cntrlMPrnNo,:cntrlMMandateNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		jdbctemplate
				.update("update Cordys_Status_Allocation_PRN_Surrender set ctm_flag='Y' where status like '%Failed%'");

		return surrenderUploadRepo.insertcordysreportprn(sql, paramList);
	}

	@Override
	public void insertcordysreportprn(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String leerror, String receivedDate, String processedDate, String allocationDate, String modifiedBy,
			String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractNo", contractNo);
		param.addValue("callId", callId);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandateNumber", mandateNumber);
		param.addValue("prnNumber", prnNumber);
		param.addValue("spaarcStatus", spaarcStatus);
		param.addValue("spaarcRemarks", spaarcRemarks);
		param.addValue("leerror", leerror);
		param.addValue("receivedDate", receivedDate);
		param.addValue("processedDate", processedDate);
		param.addValue("allocationDate", allocationDate);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("cntrlMStatus", cntrlMStatus);
		param.addValue("cntrlMPrnNo", cntrlMPrnNo);
		param.addValue("cntrlMMandateNo", cntrlMMandateNo);

		paramList.add(param);

	}

	@Override
	public void insertpayoutcontractbo(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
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
	public String insertpayoutcontractbo(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],ProductCode,StatCod,[upl_date],[upl_name]) values (:contractNo,:assigneeId,:assigneeName,:clientNumber,:policyStatus,:suspenseAmount,:custFullName,:custIndicator,:dateOfDeath,:productCode,:statCode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return surrenderUploadRepo.insertpayoutcontract(sql, paramList);
	}

	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================
	// ================================================================================================================================================================================================

	@Override
	public String insertChequeOneRs(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
//		String sql = "insert into [payout].[tbl_ChequeOneRs]([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],[NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[Discrepancy_Reason],[Sampler_Name],[Discrepancy_Reason1],[File_Name],[Vendor_Name],[A_c_No],[Mail_Lot],[ipru_Remark],[StatusChq],[OutputChq],[ShiftChq],[TimeChq],[auditChq],[Audit_Reason],[Final_Remark],[Cross_Ref_Policy_No],[Remark],[Reason],[Customer_Name],[Spool_Name],[AccountNo],[IFSC_Code],[RS1_Name],[oStatus],[RemarkOners],[odate],[T_F_acno],[T_F_ifsccode],[True_False],[FinalRemarkOners],[OriginalNameRS1],[Remark2],[Checker_Name],[upl_date],[upl_name]) values (:payDate,:authDate,:clntnum ,: reqnno,: cheqno,: payAmt ,: reqnType ,: chdrnum ,: ttmprcno ,: salutl ,: lgivname ,: lsurname ,: cltaddr01 ,: cltaddr02 ,: cltaddr03 ,: cltaddr04  ,: cltaddr05 ,: landmark ,: cltpcode ,: rmblphone ,: stdhome01 ,: stdhome02 ,: homeph01 ,: homeph02 ,: description ,: cnttype ,: ctypeDes \r\n"
//				+ ": agntnum ,: aggivname ,: agsurname ,: agntad01 ,: agntad02 ,: agntad03 ,: agntad04 ,: agntad05 ,: lndmark ,: pcode ,: grossPrem ,: pmiscchg ,: sduty ,: asgnind ,: cpdate ,: sinstamt ,: ptdate ,: splindic ,: mbnkref ,: rstaflag ,: rinternet ,: emailoff ,: agstdhom01 ,: agstdhom02 ,: aghomeph01 ,: aghomeph02 ,: agemailoff ,: pymtsurc ,: adsc01 ,: adsc02 ,: adsc03 ,: adsc04 ,: adsc05 ,: adsc06 ,: adsc07 ,: adsc08 ,: adsc09 ,: adsc10 ,: forAttOf ,: netAmt ,: bankAccKey ,: ifsc ,: bankKey ,: bankDesc ,: branchDesc ,: bankAccDsc ,: remitType ,: recDate ,: authCode ,: collAmt ,: statCode ,: cownNum ,: asgnNum ,: bnyClt ,: prmDetails ,: mlResInd, \r\n"
//				+ ": chdrstcd_e ,: noteLine01 ,: noteLine02 ,: noteLine03 ,: noteLine04 ,: noteLine05 ,: zisolName ,: descr ,: tdstot ,: gross ,: discrepancyReason ,: samplerName ,: discrepancyReason1 ,: fileName ,: vendorName ,: acNo ,: mailLot ,: ipruRemark ,: status ,: output ,: shift ,: time ,: audit ,: auditReason ,: finalRemark ,: crossRefPolicyNo ,: remark ,: reason ,: customerName ,: spoolName ,: accountNo ,: ifscCode ,: rs1Name ,: oStatus ,: remarkOners ,: odate ,: tfAcNo ,: tfIfscCode ,: trueFalse ,: finalRemarkOners,: originalNameRS1 ,: checkerName , (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		String sql = "INSERT INTO [payout].[dbo].[tbl_ChequeOneRs] ([PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [DESCR], [TDSTOT], [GROSS], [Discrepancy_Reason], [Sampler_Name], [Discrepancy_Reason1], [File_Name], [Vendor_Name], [A_c_No], [Mail_Lot], [ipru_Remark], [StatusChq], [OutputChq], [ShiftChq], [TimeChq], [auditChq], [Audit_Reason], [Final_Remark], [Cross_Ref_Policy_No], [Remark], [Reason], [Customer_Name], [Spool_Name], [AccountNo], [IFSC_Code], [RS1_Name], [oStatus], [RemarkOners], [odate], [T_F_acno], [T_F_ifsccode], [True_False], [FinalRemarkOners], [OriginalNameRS1], [Remark2], [Checker_Name], [upl_date], [upl_name])\r\n"
				+ "VALUES (:payDate, :authDate, :clntnum, :reqnno, :cheqno, :payAmt, :reqnType, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypeDes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossPrem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :statCode, :cownNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrstcd_e, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zisolName, :descr, :tdstot, :gross, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :acNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :ifscCode, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcNo, :tfIfscCode, :trueFalse, :finalRemarkOners, :originalNameRS1, :checkerName,:remark2, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

//		String sql="INSERT INTO [payout].[dbo].[tbl_ChequeOneRs] VALUES (:payDate, :authDate, :clntnum, :reqnno, :cheqno, :payAmt, :reqnType, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypeDes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossPrem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :statCode, :cownNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrstcd_e, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zisolName, :descr, :tdstot, :gross, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :acNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :ifscCode, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcNo, :tfIfscCode, :trueFalse, :finalRemarkOners, :originalNameRS1, :checkerName, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		return surrenderUploadRepo.insertChequeOneRs(sql, paramList);

	}

	@Override
	public void insertChequeOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
			String payAmt, String reqnType, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypeDes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossPrem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref, String rstaflag,
			String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey, String bankDesc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails, String mlResInd,
			String chdrstcd_e, String noteLine01, String noteLine02, String noteLine03, String noteLine04,
			String noteLine05, String zisolName, String descr, String tdstot, String gross, String discrepancyReason,
			String samplerName, String discrepancyReason1, String fileName, String vendorName, String acNo,
			String mailLot, String ipruRemark, String status, String output, String shift, String time, String audit,
			String auditReason, String finalRemark, String crossRefPolicyNo, String remark, String reason,
			String customerName, String spoolName, String accountNo, String ifscCode, String rs1Name, String oStatus,
			String remarkOners, String odate, String tfAcNo, String tfIfscCode, String trueFalse,
			String finalRemarkOners, String originalNameRS1, String remark2, String checkerName,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);
		param.addValue("description", description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypeDes", ctypeDes);
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);
		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);
		param.addValue("grossPrem", grossPrem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);
		param.addValue("rstaflag", rstaflag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("forAttOf", forAttOf);
		param.addValue("netAmt", netAmt);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankKey", bankKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("branchDesc", branchDesc);
		param.addValue("bankAccDsc", bankAccDsc);
		param.addValue("remitType", remitType);
		param.addValue("recDate", recDate);
		param.addValue("authCode", authCode);
		param.addValue("collAmt", collAmt);
		param.addValue("statCode", statCode);
		param.addValue("cownNum", cownNum);
		param.addValue("asgnNum", asgnNum);
		param.addValue("bnyClt", bnyClt);
		param.addValue("prmDetails", prmDetails);
		param.addValue("mlResInd", mlResInd);
		param.addValue("chdrstcd_e", chdrstcd_e);
		param.addValue("noteLine01", noteLine01);
		param.addValue("noteLine02", noteLine02);
		param.addValue("noteLine03", noteLine03);
		param.addValue("noteLine04", noteLine04);
		param.addValue("noteLine05", noteLine05);
		param.addValue("zisolName", zisolName);
		param.addValue("descr", descr);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("discrepancyReason", discrepancyReason);
		param.addValue("samplerName", samplerName);
		param.addValue("discrepancyReason1", discrepancyReason1);
		param.addValue("fileName", fileName);
		param.addValue("vendorName", vendorName);
		param.addValue("acNo", acNo);
		param.addValue("mailLot", mailLot);
		param.addValue("ipruRemark", ipruRemark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditReason", auditReason);
		param.addValue("finalRemark", finalRemark);
		param.addValue("crossRefPolicyNo", crossRefPolicyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customerName", customerName);
		param.addValue("spoolName", spoolName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("rs1Name", rs1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("odate", odate);
		param.addValue("tfAcNo", tfAcNo);
		param.addValue("tfIfscCode", tfIfscCode);
		param.addValue("trueFalse", trueFalse);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRS1", originalNameRS1);
		param.addValue("remark2", remark2);
		param.addValue("checkerName", checkerName);
		paramList.add(param);
	}

	@Override
	public String insertpayoutcontractCL(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "INSERT INTO assignment_CallClosed ( callid, calltype, tracker, callstatus, closedby,  closeddate, recvdby,"
				+ " subtype, committat, originaltat,  closereason, location1, owner, defect_reason,  callcategory, custid, "
				+ "custtype, applicationno, policyno, hni, status, prucustid, agenttype, clienttype, docpin, callsourceref,"
				+ " closuretype, areacode, tatdate, strfield2, closedtime, allotedid, recvdtime, reopenedby, reopeneddatetime, "
				+ "reopenedclosedby, reopenedcloseddatetime, sentdt, recddt)"
				+ "VALUES ( :callid, :calltype, :tracker, :callstatus, :closedby, :closeddate,"
				+ ":recvdby, :subtype, :committat, :originaltat, :closereason, :location1, :owner, :defectreason,"
				+ ":callcategory, :custid, :custtype, :applicationno, :policyno, :hni, :status, :prucustid,:agenttype, "
				+ ":clienttype, :docpin, :callsourceref, :closuretype, :areacode, :tatdate, :strfield2,:closedtime, "
				+ ":allotedid, :recvdtime, :reopenedby, :reopeneddatetime, :reopenedclosedby, :reopenedcloseddatetime, "
				+ ":sentdt,:recddt)";

//		String sql = "INSERT INTO assignment_CallClosed (callid, calltype, tracker, callstatus, closedby, closeddate, recvdby, subtype, "
//				+ "committat, originaltat, closereason, location1, owner, defectreason, callcategory, custid, custtype, applicationno, "
//				+ "policyno, hni, status, prucustid, agenttype, clienttype, docpin, callsourceref, closuretype, areacode, tatdate, "
//				+ "strfield2, closedtime, allotedid, recvdtime, reopenedby, reopeneddatetime, reopenedclosedby, reopenedcloseddatetime,"
//				+ " sentdt, recddt) " +
//	             "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		
		return surrenderUploadRepo.insertpayoutcontractCL(sql, paramList);

	}

	@Override
	public void insertpayoutcontractCL(String callid, String calltype, String tracker, String callstatus,
			String closedby, String closeddate, String recvdby, String subtype, String committat, String originaltat,
			String closereason, String location1, String owner, String defectreason, String callcategory, String custid,
			String custtype, String applicationno, String policyno, String hni, String status, String prucustid,
			String agenttype, String clienttype, String docpin, String callsourceref, String closuretype,
			String areacode, String tatdate, String strfield2, String closedtime, String allotedid, String recvdtime,
			String reopenedby, String reopeneddatetime, String reopenedclosedby, String reopenedcloseddatetime,
			String sentdt, String recddt, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("tracker", tracker);
		param.addValue("callstatus", callstatus);
		param.addValue("closedby", closedby);
		param.addValue("closeddate", closeddate);
		param.addValue("recvdby", recvdby);
		param.addValue("subtype", subtype);
		param.addValue("committat", committat);
		param.addValue("originaltat", originaltat);
		param.addValue("closereason", closereason);
		param.addValue("location1", location1);
		param.addValue("owner", owner);
		param.addValue("defectreason", defectreason);
		param.addValue("callcategory", callcategory);
		param.addValue("custid", custid);
		param.addValue("custtype", custtype);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		param.addValue("hni", hni);
		param.addValue("status", status);
		param.addValue("prucustid", prucustid);
		param.addValue("agenttype", agenttype);
		param.addValue("clienttype", clienttype);
		param.addValue("docpin", docpin);
		param.addValue("callsourceref", callsourceref);
		param.addValue("closuretype", closuretype);
		param.addValue("areacode", areacode);
		param.addValue("tatdate", tatdate);
		param.addValue("strfield2", strfield2);
		param.addValue("closedtime", closedtime);
		param.addValue("allotedid", allotedid);
		param.addValue("recvdtime", recvdtime);
		param.addValue("reopenedby", reopenedby);
		param.addValue("reopeneddatetime", reopeneddatetime);
		param.addValue("reopenedclosedby", reopenedclosedby);
		param.addValue("reopenedcloseddatetime", reopenedcloseddatetime);
		param.addValue("sentdt", sentdt);
		param.addValue("recddt", recddt);
		paramList.add(param);
	}

}
