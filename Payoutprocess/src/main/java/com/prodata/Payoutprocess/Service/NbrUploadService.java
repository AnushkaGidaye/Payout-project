package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface NbrUploadService {

	void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, Double suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList);

	public String  insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcollection(String contractNumber, String receiptNumber, String custFullName, String payType,
			String receiptDate, String origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> list);

	public String insertpayoutcollection(List<MapSqlParameterSource> paramList, HttpSession s);

//	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
//			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
//			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
//			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
//			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> list);
//
//	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertthirdpartypaymentNbr(String applicationNumber, String contractNumber, String thirdPartyName,
			String genders, String birthdate, String nation, String addressLine1, String addressLine2,
			String addressLine3, String pinCode, String cityName, String state, String resCountry, String pep,
			String receiptNumber, String panCard, String ckycNumber, String dateTime,
			List<MapSqlParameterSource> paramList);

	public String insertthirdpartypaymentNbr(List<MapSqlParameterSource> paramList, HttpSession s);
	
	
	public String insertThirdPartyDataNew(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertThirdPartyDataNew(
	        String dtlTimestamp, String dtlAction, String applNumber, String chdrNo, String acName,
	        String genders, String birthdate, String nation, String poscode, String resCountry,
	        String pep, String recNumber, String chdrCoy, String panCard, String ckycNumber,
	        String userProfile, String jobName, String dateTime, String transType,
	        String hashKey, String restartToken, String jobSeqNo,
	        String creationDate, String lastUpdateDate, String recentFlag,
	        List<MapSqlParameterSource> paramList);
	
	public String insertcncreportpbcasesNbr(List<MapSqlParameterSource> paramList, HttpSession s);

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
	        List<MapSqlParameterSource> paramList);
	
	public String insertpolicybazaridNbr(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpolicybazaridNbr(String agentID,
			List<MapSqlParameterSource> paramList);


	public String insertCordysStatusNbr(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertCordysStatusNbr(String callId, String chdrnum, String callType, String subType, String custName,
	        String paymentAmount, String medicalCharges, String finalMedicalCharges, String medicalChargesApplicable,
	        String status, String createdOn, String createdBy, String clientId, String prnNo, String mandateNo,
	        String bankAccountNo, String nmCode, String ifsc, String payType, String payoutType,
	        String receiptAccNo, String chequeNo, String receiptNo, String collectionDate, String collectionType,
	        String authCode, String recvDate, String collectionAmount, String suspenseAmount, String policyStatus,
	        String assigneeNo, String callSource, String location2, String selectedClientRole,
	        String vendorPoolReason, String vendorRemark, String bankCode, String callDesc,
	        String stpFlag, String totalSumAssured, String modifiedOn, String modifiedBy,
	        String statisticalCodeB, List<MapSqlParameterSource> paramList);
	
	public String insertAssignedbyNbr(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertAssignedbyNbr(String callID, String custType, String recvdDate, String recvdTime, String recvdBy,
	        String dateAssign, String timeAssign, String groupName, String assignee, String subGroup,
	        String assignedBy, String callCategory, String masterCallType, String callType, String subType,
	        String owner, String commitTAT, String escDate, String tracker, String callSourceRef,
	        String state, String aging, String agingHHMM, String hni, String prodCode,
	        String nri, String applicationNo, String policyNo, String notesByAssignor,
	        List<MapSqlParameterSource> paramList);
	
	public String insertCallClosedNbr(List<MapSqlParameterSource> paramList, HttpSession s);
	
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
	        List<MapSqlParameterSource> paramList);
	
	public String insertDisbursalSpoolCases(List<MapSqlParameterSource> paramList, HttpSession s);
	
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
	        List<MapSqlParameterSource> paramList);
	
	
//	void insertSingleRow(
//		    String callID, String custType, String recvdDate, String recvdTime,
//		    String dateAssign, String timeAssign, String assignedBy,
//		    String callCategory, String masterCallType, String callType,
//		    String subType, String owner, String commitTAT, String escDate,
//		    String tracker, String callSourceRef, String state, String aging,
//		    String agingHHMM, String hni, String prodCode, String nri,
//		    String applicationNo, String policyNo, String channelDescription9,String notesbyAssignor, String username
//		);
//	
	
	public void insertSingleRow(
		    String callID, String custType, String recvdDate, String recvdTime,
		    String dateAssign, String timeAssign, String assignedBy,
		    String callCategory, String masterCallType, String callType,
		    String subType, String owner, String commitTAT, String escDate,
		    String tracker, String callSourceRef, String state, String aging,
		    String agingHHMM, String hni, String prodCode, String nri,
		    String applicationNo, String policyNo, String channelDescription9,
		    String notesbyAssignor, HttpSession session);

	public String insertPRNupload(List<MapSqlParameterSource> paramList, HttpSession s);
	
	void insertPRNupload(String callID, String prn, List<MapSqlParameterSource> paramList);
	
    public String insertRemarkupload(List<MapSqlParameterSource> paramList, HttpSession s);
	
	void insertRemarkupload(String callID, String finalremark,String assignmentremark ,List<MapSqlParameterSource> paramList); 
	
}
