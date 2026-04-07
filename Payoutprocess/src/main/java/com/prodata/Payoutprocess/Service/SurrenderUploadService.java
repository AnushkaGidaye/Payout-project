package com.prodata.Payoutprocess.Service;

import java.math.BigInteger;
import java.util.Date;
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
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontract(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertAssignmentMasterFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAssignmentMasterFile(String location, String groupName, String subGroup, String assignee,
			List<MapSqlParameterSource> list);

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
			String leerror, String receivedDate, String processedDate, String processedId, String allocationDate,
			String modifiedBy, String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo,
			List<MapSqlParameterSource> paramList);

	public String insertcordysreportprn(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontractbo(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			String productCode, String statCode, List<MapSqlParameterSource> paramList);

	public String insertpayoutcontractbo(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertSurrenderOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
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

	public String insertSurrenderOneRs(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontractCL(String callid, String calltype, String tracker, String callstatus,
			String closedby, BigInteger closeddate, String recvdby, String subtype, BigInteger committat,
			BigInteger originaltat, String closereason, String location1, String owner, String defect_reason,
			String callcategory, String custid, String custtype, String applicationno, String policyno, String hni,
			String status, String prucustid, String agenttype, String clienttype, String docpin, String callsourceref,
			String closuretype, String areacode, String tatdate, String strfield2, String closedtime, String allotedid,
			String recvdtime, String reopenedby, String reopeneddatetime, String reopenedclosedby,
			String reopenedcloseddatetime, String sentdt, String recddt, List<MapSqlParameterSource> paramList);

	public String insertpayoutcontractCL(List<MapSqlParameterSource> paramList, HttpSession s);

	public String insertRepatStatusss(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertRepatStatusss(String policyNo, String remark, String reason,
			List<MapSqlParameterSource> paramList);

	public void insert_payoutContractLevel(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> paramList);

	public String insert_payoutContractLevel(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertReservedpool(String contractno, String assigneId, String assigneName,
			List<MapSqlParameterSource> paramList);

	public String insertReservedpool(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertclientID(String date, String callid, String recvddatedateformat, String calltype, String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custId, String applicationno, String callstatus, String tatdate,
			String expectedclosuredatetime, String todaysdate, String committat, String days, String ageing,
			String escage, String tatstatus, String recvdby, String callsourceref, String prodcode, String nri,
			String recvdtime, String callalerts, String modeofdispatch, String expresspayout, String agentid,
			String advisorname, String affinityNonaffinity, String a, List<MapSqlParameterSource> paramList);

	public String insertclientID(List<MapSqlParameterSource> paramList, HttpSession s);

	public boolean uplclientfile(String string);

	public void insertPRNUpload(String prnNumber, String policyNo, String amount,
			List<MapSqlParameterSource> paramList);

	public String insertPRNUpload(List<MapSqlParameterSource> paramList, HttpSession s);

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
			String spaarcRemarks, String leerror, String receivedDate, String processedDate, String processedId,
			String allocationDate, String modifiedBy, String cntrlMStatus, String cntrlMPrnNo, String cntrlMMandateNo,
			List<MapSqlParameterSource> paramList);

	public String insertcordysreportprnRE(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertassigntofinops(String callid, String custtype, String recvddate, String recvdtime, String recvdby,
			String dateassign, String timeassign, String groupname, String assignee, String subgroup, String assignedby,
			String callcategory, String mastercalltype, String calltype, String subtype, String owner, Double committat,
			String escdate, String tracker, String callsourceref, String state, Double aging, String aginghhmm,
			String hni, String prodcode, String nri, String applicationno, String policyno, String notesbyassignor,
			List<MapSqlParameterSource> paramList);

	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, Double committat, String escdate, String tracker, String callsourceref,
			String state, Double aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno, List<MapSqlParameterSource> paramList);

	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s);

	public String lppsfileuplaodSU(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertspparchAssignmentbo(String callid, String recddate, String assignedby, String dateassign,
			String groupname, String assignee, String assigneenotes, String resolution, String dateresolv,
			String comments, List<MapSqlParameterSource> paramList);

	public String insertspparchAssignmentbo(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertTOFprn(String policyno, String callid, String prnno, List<MapSqlParameterSource> paramList);

	public String insertTOFprn(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertApprovalName(String policyno, String callid, String remark,
			List<MapSqlParameterSource> paramList);

	public String insertApprovalName(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertmwpaqueryOne(String col1, List<MapSqlParameterSource> paramList1);

	public String insertmwpaqueryOne(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertmwpaReport5query(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertmwpaReport5query(List<MapSqlParameterSource> paramList3, HttpSession s);

	public void insertmwpaReport6query(String clientNumber, String custFullName,
			List<MapSqlParameterSource> paramList4);

	public String insertmwpaReport6query(List<MapSqlParameterSource> paramList4, HttpSession s);

	public void insertmwpaquery(String contract, String productCode, String statCode, String custIndicator,
			BigInteger deathDate, String srcebus, List<MapSqlParameterSource> paramList2);

	public String insertmwpaquery(List<MapSqlParameterSource> paramList2, HttpSession s);

	public void insertAssignmentbyTeam(String callid, String assigneeGroup, String subGroup, String assignee,
			String notesByAssignor, String decision, List<MapSqlParameterSource> paramList);

	public String insertAssignmentbyTeam(List<MapSqlParameterSource> paramList, HttpSession s);

	public void SuReistMIS(Date recvdDate, String Subtype, String Callid, String Policyno, String Remark,
			String SubRemark, String Owner, String callsource, String location1, String calldesc,
			List<MapSqlParameterSource> paramList);

	public String SuReistMIS(List<MapSqlParameterSource> paramList, HttpSession s);

	public void SuReistApproval(String recvdDate, String srCallID, String callid, String policyno, String callSource,
			String remark, String subRemark, int days, Date assignedtoCSUdATE, String emailOutDone,
			Date sentforReinstate, String requirementReasons, List<MapSqlParameterSource> paramList);

	public String SuReistApproval(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertFollowup(String policyno, String callid, String remark, List<MapSqlParameterSource> paramList);

	public String insertFollowup(List<MapSqlParameterSource> paramList, HttpSession s);

	public void lppsfileuplaodSU(String contractnumber, String clientnumber, String sacscode, String sacstyp,
			Double sacscurbal, Double trandate, String productcode, String productname, String jobname,
			String userprofile, String currentdata, Double day, String channeldescription, String Srcebus,
			List<MapSqlParameterSource> paramList);

	public void insertcordysreportprnNew(String nameOfbankActholder, String bankName, String bankAccountNo,
			String typeOfAccount, String micrCode, String ifscCode, String callId, String payoutAmount, String prnNo,
			String status, String policyNo, String source, String assigneeFlag, String stpFlag, String sacsType,
			String sacsCode, String penny, String payoutType, String payType, String panauthwsFlag, String pan,
			String modifiedOn, String modifiedBy, String kyc, String dataentry, String createdOn, String createdBy,
			String clientId, String branchName, String vendorId, List<MapSqlParameterSource> paramList);

	public String insertcordysreportprnNew(List<MapSqlParameterSource> paramList, HttpSession s);

	public void lppsfileuplaodSU2(String rldgacct, Double sacscurbal, String userprofile, String jobname, String datime,
			String day, String policyStatus, String productCode, String channel, List<MapSqlParameterSource> paramList);

	public String lppsfileuplaodSU2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insert_payoutCollectLevel(String contractno, String receiptNumber, String custFullName, String payType,
			String receiptDate, Double origAmount, String chequeNumber, String chequeDate, String chequeType,
			String bankCode, String moneyRealizationDate, String reverseRept, List<MapSqlParameterSource> paramList);

	public String insert_payoutCollectLevel(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insert_Ckyc(String contractno, String clientNumber, String clientRole, String issueauth,
			List<MapSqlParameterSource> paramList);

	public String insert_Ckyc(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertcordysreportprnNewRE(String nameOfbankActholder, String bankName, String bankAccountNo,
			String typeOfAccount, String micrCode, String ifscCode, String callId, String payoutAmount, String prnNo,
			String status, String policyNo, String source, String assigneeFlag, String stpFlag, String sacsType,
			String sacsCode, String penny, String payoutType, String payType, String panauthwsFlag, String pan,
			String modifiedOn, String modifiedBy, String kyc, String dataentry, String createdOn, String createdBy,
			String clientId, String branchName, String vendorId, List<MapSqlParameterSource> paramList);

	public String insertcordysreportprnNewRE(List<MapSqlParameterSource> paramList, HttpSession s);

	public String insertSpecialRet(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertSpecialRet(String contractno, List<MapSqlParameterSource> paramList);

	
}
