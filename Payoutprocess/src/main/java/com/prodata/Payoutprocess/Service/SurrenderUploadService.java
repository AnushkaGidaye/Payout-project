package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface SurrenderUploadService {

	public String insertcordysreport(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertcordysreport(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String bankName, String bankAccountNo, String micrCode, String ifscCode, String sacsCode, String sacsType,
			String payoutType, String payoutAmount, String receivedDate, String processedDate, String clientId,
			String customerName, String payType, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, String assigneeName, String assigneeNo, String instructions,
			String medical, String stampDuty, List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertthirdpartypayment(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName,
			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
			String receiptNumber, String panCard, String ckycNumber, String dateTime, List<MapSqlParameterSource> list);
//
//	void insertthirdpartypayment(String applicationNumber, String contractNumber, String thirdPartyName, String genders,
//			String birthdate, String nation, String addressLine1, String addressLine2, String addressLine3,
//			String pinCode, String cityName, String state, String resCountry, String pep, String receiptNumber,
//			String panCard, String ckycNumber, String dateTime, String upl_date, String uname,
//			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcollection(String contractNumber, String receiptNumber, String custFullName, String payType,
			String receiptDate, String origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertAssignmentMasterFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAssignmentMasterFile(String location, String groupName, String subGroup, String assignee,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertBulkAssignmentClosure(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertBulkAssignmentClosure(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignee, String documentReceived, List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertBulkAssignmentCreation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertBulkAssignmentCreation(String callID, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignor, String decision, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertNewMedicalCharges(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertNewMedicalCharges(String medicalDescrepanciescode, String MedicalCodeDescription, String UHC,
			String HA, String HI, String Gowelnext, String CML, String visitHealth, String dummyCode,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertBulkcallclosureformat(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertBulkcallclosureformat(String callID, String closeDesc, String closureType, String defectReason,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================
	public String insertSumAssured(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertSumAssured(String contractNumber, String totalSumInsured, List<MapSqlParameterSource> list);

	public String insertMedicalTrigger(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMedicalTrigger(String contractNumber, String transactionCode, String medRecdBranch,
			String zdoctorCode, String totalSumInsured, String callID, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertMedicalFixFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMedicalFixFile(String doctorcode, String test, String charges, List<MapSqlParameterSource> list);
	// ========================================================================================================================

	public String insertMasterchequelist(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterchequelist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccNo,
			String bankName, String nMCode, String ifscCode, String callLogPolicyStatusFreelook,
			String underRefundPremiums, String underNewBusinessRefund, String loanCancellation,
			String newBusinessRefund, String excessRefund, String surrender, String nocGivenByMaster,
			List<MapSqlParameterSource> list);

	public void insertcordysreportprn(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String leerror, String receivedDate, String processedDate, String allocationDate, String modifiedBy,
			String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo, List<MapSqlParameterSource> paramList);

	public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontractbo(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList);

	public String insertpayoutcontractbo(List<MapSqlParameterSource> paramList, HttpSession s);

}
