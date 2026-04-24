package com.prodata.Payoutprocess.Service;

 import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface FreelookUploadService {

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
	
	public String insertATSBOUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertATSBOUpload(
	        String contractNumber,
	        String applicationNumber,
	        String customerClientNumber,
	        String customerFirstName,
	        String customerLastName,
	        String loanAccountNumber,
	        String baseSumAssurance,
	        List<MapSqlParameterSource> list);
	
	public String insertHoldReleaseUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertHoldReleaseUpload(
	        String policy,
	        List<MapSqlParameterSource> list);
	
	public String insertIBankCNCUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertIBankCNCUpload(
	        String recvDate,
	        String callType,
	        String subType,
	        String callCategory,
	        String callId,
	        String policyNo,
	        String ownerNew,
	        String callSource,
	        String location1,
	        String state,
	        String callDesc,
	        String custId,
	        String applicationNo,
	        String callStatus,
	        String expectedCloserDate,
	        String todaysDate,
	        String commitTat,
	        String days,
	        String aging,
	        String escAge,
	        String tatStatus,
	        String recvdBy,
	        String callSourceRef,
	        String prodCode,
	        String nri,
	        String recvdTime,
	        String callAlerts,
	        String modeOfDispatch,
	        String policyStatus,
	        String expressPayout,
	        String zmastrcd,
	        String longDesc,
	        String lan,
	        String channelDescription,
	        String greenChannelTagging,
	        List<MapSqlParameterSource> list);
	
	public String insertcallclosedupload(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertcallclosedupload(
	        String callID,
	        String callType,
	        String tracker,
	        String callStatus,
	        String closedBy,
	        String closedDate,
	        String recvdBy,
	        String subType,
	        String commitTAT,
	        String originalTat,
	        String closeReason,
	        String location1,
	        String owner,
	        String defectReason,
	        String callCategory,
	        String custID,
	        String custType,
	        String applicationNo,
	        String policyNo,
	        String hni,
	        String status,
	        String pruCustID,
	        String agentType,
	        String clientType,
	        String docPin,
	        String callSourceRef,
	        String closureType,
	        String areaCode,
	        String tatDate,
	        String strField2,
	        String closedTime,
	        String allotedId,
	        String recvdTime,
	        String reOpenedBy,
	        String reOpenedDateTime,
	        String reOpenedClosedBy,
	        String reOpenedClosedDateTime,
	        String sentDt,
	        String recdDt,
	        List<MapSqlParameterSource> paramList
	);
	
	
	public String insertPolicyCharges(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPolicyCharges(
	        String policyNo,
	        String stampDuty,
	        String medical,
	        List<MapSqlParameterSource> list);
	
	
	
	public String insertEFT(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertEFT(
	        String subtype,
	        String callId,
	        String policyNo,
	        String custId,
	        String applicationNo,
	        String ownerName,
	        String lps,
	        String stampDuty,
	        String medical,
	        String finalAmount,
	        String collAmt,
	        String x,
	        String authCode,
	        String chequeType,
	        String nmCode,
	        String remark,
	        String prn,
	        List<MapSqlParameterSource> list);
	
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
			String policyStatus, Double suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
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

	public void insertSumAssured(String contractNumber, BigInteger totalSumInsured, List<MapSqlParameterSource> list);

	public String insertMedicalTrigger(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMedicalTrigger(String contractNumber, String transactionCode, String medRecdBranch,
			String zdoctorCode, BigInteger totalSumInsured, String callID, List<MapSqlParameterSource> list);

 	// ========================================================================================================================

      public String insertMedicalFixFile(List<MapSqlParameterSource>  paramList, HttpSession s);
      
      public void insertMedicalFixFile(String doctorcode,String test,String charges, List<MapSqlParameterSource> list);
   	// ========================================================================================================================

 public String insertMasterchequelist(List<MapSqlParameterSource>  paramList, HttpSession s);
      
      public void insertMasterchequelist(String masterCode,String productCode,String applicationNo,String masterPolicyNo,String sourceCode,String assigneeCode,
    		  String masterName,String bankAccNo,String bankName,String nMCode,String ifscCode,String callLogPolicyStatusFreelook,
    		  String underRefundPremiums,String underNewBusinessRefund,String loanCancellation,
    		  String newBusinessRefund,String excessRefund,String surrender,
    		  String nocGivenByMaster,List<MapSqlParameterSource> list);

    //=====================================CORDYS PRN FILE UPLOAD=================================================================  
    public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s);
      
      
	public void insertcordysreportprn(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks, String leerror,
			String receivedDate, String processedDate, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, List<MapSqlParameterSource> paramList);

	public void insertPRNFile(String policyno, String prn, String callid, List<MapSqlParameterSource> paramList);

	public String insertPRNFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public String insertFreelookOneRs(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertFreelookOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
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
			List<MapSqlParameterSource> paramList);

	public void insertcordysreportRE(String contractNo, String callId, String callType, String subType, String status,
			String vendor, String mandateNumber, String prnNumber, String spaarcStatus, String spaarcRemarks,
			String bankName, String bankAccountNo, String micrCode, String ifscCode, String sacsCode, String sacsType,
			String payoutType, String payoutAmount, String receivedDate, String processedDate, String clientId,
			String customerName, String payType, String allocationDate, String modifiedBy, String cntrlMStatus,
			String cntrlMPrnNo, String cntrlMMandateNo, String assigneeName, String assigneeNo, String instructions,
			String medical, String stampDuty, List<MapSqlParameterSource> paramList);

	public String insertcordysreportRE(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertcordysreportprnRE(String contractNo, String callId, String callType, String subType,
			String status, String vendor, String mandateNumber, String prnNumber, String spaarcStatus,
			String spaarcRemarks, String leerror, String receivedDate, String processedDate, String allocationDate,
			String modifiedBy, String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo,
			List<MapSqlParameterSource> paramList);

	public String insertcordysreportprnRE(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsparrcassignmentRE(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging_HHMM, String agingHHMM, String hni, String prodCode,
			String nri, String applicationNo, String policyNo, String channelDescription9,
			List<MapSqlParameterSource> paramList);

	public String insertsparrcassignmentRE(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertHoldRelease(String policyno, String callid, List<MapSqlParameterSource> paramList);

	public String insertHoldRelease(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPBCases(String policyno, String callid, String recvddatetime, String currentdate, String days,
			String calltype, String contactedby, String subtype, String callcategory, String owner, String source,
			String calldesc, String custid, String applicationno, String callstatus, String tat,
			String expectedclosuredate, String recvdby, String recvdtime, String reference, String prodcode, String nri,
			String agentid, String advisorname, String policystatus, List<MapSqlParameterSource> paramList);

	public String insertPBCases(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertElePaymentData(String payDate, String authDate, String clntNum, String reqnNo, String cheqNo,
			String payAmt, String reqnType, String chdrNum, String ttmprcNo, String salutl, String lGivName,
			String lSurName, String cltAddr01, String cltAddr02, String cltAddr03, String cltAddr04, String cltAddr05,
			String landmark, String cltPCode, String rmblPhone, String stdHome01, String stdHome02, String homePh01,
			String homePh02, String description, String cntType, String cTypeDes, String agntNum, String agGivName,
			String agSurName, String agntAd01, String agntAd02, String agntAd03, String agntAd04, String agntAd05,
			String lndMark, String pCode, String grossPrem, String pMiscChg, String sDuty, String asgnInd,
			String cpDate, String sInstAmt, String ptDate, String splIndic, String mBnkRef, String rStaFlag,
			String rInternet, String emailOff, String agStdHom01, String agStdHom02, String agHomePh01,
			String agHomePh02, String agEmailOff, String pymtSurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey, String bankDesc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String statCode, String cOwnNum, String asgnNum, String bnyClt, String prmDetails, String mlResInd,
			String chdrStcdE, String noteLine01, String noteLine02, String noteLine03, String noteLine04,
			String noteLine05, String zIsolName, String descr, String tdsTot, String gross, String agClntNum,
			String zMastrCd, List<MapSqlParameterSource> paramList);

	public String insertElePaymentData(List<MapSqlParameterSource> paramList, HttpSession s);

	
	
}
	
  

 	// ========================================================================================================================


