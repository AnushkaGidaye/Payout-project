package com.prodata.Payoutprocess.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface BoUploadService {

	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayoutcontract(String contractno, String assigneeid, String assigneename, String clientnumber,
			String policystatus, Double suspenseamount, String custfullname, String custindicator, Double dateofdeath,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertprnreqiure(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertprnreqiure(String contractnumber, String sacscode, String sacstype, String paytype, String prn,
			String paymentdate, Double origamount, String procind, String paymentreason,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertscwf(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertscwf(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================

	public String insertunclaimboscreencapture(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertunclaimboscreencapture(String contractnumber, Double transactionnumber, String productcode,
			String policystatus, String customerindicator, Double origamtrevised, String sacstyp, String sacscode,
			Double currentvalue, String nriindicator, String category, Double effectivedated,
			List<MapSqlParameterSource> list);
	// ========================================================================================================================

	public String insertmwpaqueryOne(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertmwpaqueryOne(String col1, List<MapSqlParameterSource> list);

	public String insertmwpaquery(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertmwpaquery(String contract, String productCode, String statCode, String custIndicator,
			BigInteger deathDate, String srcebus, List<MapSqlParameterSource> list);

	public String insertmwpaReport5query(List<MapSqlParameterSource> paramList3, HttpSession s);

	public void insertmwpaReport5query(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> list);

	public String insertmwpaReport6query(List<MapSqlParameterSource> paramList4, HttpSession s);

	public void insertmwpaReport6query(String clientNumber, String custFullName, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertstale(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertstale(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList);
	// ========================================================================================================================

	public String insertsparcdetails(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsparcdetails(String interactionID, String policyNo, String paymentMethod, String amount,
			String bankAccountNo, String accountType, String bankName, String branchName, String micrCode, String ifsc,
			String payoutHoldTillDate, String payoutReason, String surrenderValue, String prnNo, String mReprocessing,
			String loanAccountNo, List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertNameValidation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertNameValidation(String payDate, String authDate, String clntNum, String reqnNo, String cheqNo,
			String payAmt, String reqnType, String chdrNum, String ttmprcNo, String salutl, String lgivName,
			String lSurname, String cltAddr01, String cltAddr02, String cltAddr03, String cltAddr04, String cltAddr05,
			String landmark, String cltPcode, String rmblPhone, String stdHome01, String stdHome02, String homePh01,
			String homePh02, String description, String cntType, String cTypeDes, String agntNum, String agGivName,
			String agSurname, String agntAd01, String agntAd02, String agntAd03, String agntAd04, String agntAd05,
			String agntLandmark, String agntPcode, String grossPrem, String pMiscChg, String sduty, String tASGNIND,
			String tCPDATE, String tSINSTAMT, String tPTDATE, String tSPLINDIC, String tMBNKREF, String tRSTAFLAG,
			String tRINTERNET, String tEMAILOFF, String tAGSTDHOM01, String tAGSTDHOM02, String tAGHOMEPH01,
			String tAGHOMEPH02, String tAGEMAILOFF, String tPYMTSURC, String tADSC01, String tADSC02, String tADSC03,
			String tADSC04, String tADSC05, String tADSC06, String tADSC07, String tADSC08, String tADSC09,
			String tADSC10, String tFOR_ATT_OF, String tNETAMT, String tBANKACCKEY, String tIFSC, String tBANKKEY,
			String tBANKDESC, String tBRANCHDESC, String tBANKACCDSC, String tREMITTYPE, String tRECDATE,
			String tAUTHCODE, String tCOLLAMT, String tSTATCODE, String tCOWNNUM, String ASGNNUM, String tBNYCLT,
			String tPRMDETAILS, String tMLRESIND, String tCHDRSTCD_E, String NOTELINE01, String NOTELINE02,
			String NOTELINE03, String NOTELINE04, String NOTELINE05, String ZISOLNAME, String DESCR, String TDSTOT,
			String GROSS, String discrepancyReason, String samplerName, String discrepancyReason1, String fileName,
			String vendorName, String accNo, String mailLot, String ipruRemark, String status, String output,
			String shift, String time, String audit, String auditReason, String finalRemark, String crossRefPolicyNo,
			String remark, String reason, String customerName, String spoolName, String accountNo, String IFSC_Code,
			String RS1_Name, String oStatus, String remarkOners, String odate, String TF_acno, String TF_ifsccode,
			String trueFalse, String finalRemarkOners, String originalNameRS1, String remarks, String checkerName,

			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertStaleReversal(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertStaleReversal(String callId, String policyNo, String tranNo,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertunclaimReversal(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertunclaimReversal(String status, String runDate, String startTime, String endTime, String t,
			String messageData, String policyNo, String tranNo, List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertunclaim(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertunclaim(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertStopPaymentConfirmation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertStopPaymentConfirmation(String date, String caseNumber, String prnNo, String chqAmt,
			String chqDate, String chequeNumber, String customerName, String policyNo, String typed, String callId,
			String clarifications, String name, String remarks, String remarksII, String formula,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertSCWFConfirmationRevrsal(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertSCWFConfirmationRevrsal(String callId, String policyNo, String tranNo, String remark,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================
	public String insertIPRUNameConfirmation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertIPRUNameConfirmation(String date, String policyNo, String applicationNo, String prn,
			String processName, String payoutValueRs, String ownerOrLAAsPerLifeAsia, String asPerBankProofName,
			String rs1Name, String fullNameAsKYC, String reason, String finalRemark,
			List<MapSqlParameterSource> paramList);

	// ========================================================================================================================

	public String insertChequeOneRs(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertChequeOneRs(String payDate,String authDate ,String clntnum ,String reqnno ,String cheqno ,String payAmt 
			,String reqnType ,String chdrnum ,String ttmprcno ,String salutl ,String lgivname ,String lsurname ,
			String cltaddr01 ,String cltaddr02 ,String cltaddr03 ,String cltaddr04  ,String cltaddr05 ,String landmark ,
			String cltpcode ,String rmblphone ,String stdhome01 ,String stdhome02 ,String homeph01 ,String homeph02 
			,String description ,String cnttype ,String ctypeDes ,String agntnum ,String aggivname ,String agsurname ,
			String agntad01 ,String agntad02 ,String agntad03 ,String agntad04 ,String agntad05 ,String lndmark ,String pcode ,
			String grossPrem ,String pmiscchg ,String sduty ,String asgnind ,String cpdate ,String sinstamt ,String ptdate ,
			String splindic ,String mbnkref ,String rstaflag ,String rinternet ,String emailoff ,String agstdhom01 ,String agstdhom02 
			,String aghomeph01 ,String aghomeph02 ,String agemailoff ,String pymtsurc ,String adsc01 ,String adsc02 
			,String adsc03 ,String adsc04 ,String adsc05 ,String adsc06 ,String adsc07 ,String adsc08 ,String adsc09 
			,String adsc10 ,String forAttOf ,String netAmt ,String bankAccKey ,String ifsc ,String bankKey ,String bankDesc
			,String branchDesc ,String bankAccDsc ,String remitType ,String recDate ,String authCode ,String collAmt 
			,String statCode ,String cownNum ,String asgnNum ,String bnyClt ,String prmDetails ,String mlResInd 
			,String chdrstcd_e ,String noteLine01 ,String noteLine02 ,String noteLine03 ,String noteLine04 ,String noteLine05 
			,String zisolName ,String descr ,String tdstot ,String gross ,String discrepancyReason ,String samplerName 
			,String discrepancyReason1 ,String fileName ,String vendorName ,String acNo ,String mailLot ,String ipruRemark 
			,String status ,String output ,String shift ,String time ,String audit ,String auditReason ,String finalRemark 
			,String crossRefPolicyNo ,String remark ,String reason ,String customerName ,String spoolName ,String accountNo 
			,String ifscCode ,String rs1Name ,String oStatus ,String remarkOners ,String odate ,String tfAcNo 
			,String tfIfscCode ,String trueFalse ,String finalRemarkOners,String originalNameRS1 ,String remark2,String checkerName, 
            List<MapSqlParameterSource> paramList);


	// ========================================================================================================================

	public String insertReconTeamReply(List<MapSqlParameterSource> paramList, HttpSession s);

//	public void insertReconTeamReply(String date, String callId, String paymentRequestNo, String chequeDate,
//			String chequeNo, String chequeDateF, String customerName, String clientID, String amt, String reconStatus,
//			List<MapSqlParameterSource> paramList);
//	
	public void insertReconTeamReply(Date date, String callId, String paymentRequestNo, String chequeDate,
			String chequeNo, String chequeDateF, String customerName, BigInteger clientID, Double amt, String reconStatus,
			List<MapSqlParameterSource> paramList);
	// ========================================================================================================================

	public String insertSCWFConfirmation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertSCWFConfirmation(String callId, String policyNo, String customerName, String keyNo,
			String callCloseDate,List<MapSqlParameterSource> paramList);
	// ========================================================================================================================
	public String insertRepatStatus(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertRepatStatus(String policyNo, String remark, String reason,
			List<MapSqlParameterSource> paramList);
	// ========================================================================================================================

	public String insertGokurfile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertGokurfile(String location,String groupname,String subgroup,String assignee,
			List<MapSqlParameterSource> paramList);
	
	// ========================================================================================================================

	
	public String insertChequeStopPaymentResponce(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertChequeStopPaymentResponce(String payTo, String instrumentAmount, String instrumentNo,String paymentInstructionDate, String authorizer1, String status,
			String customerRefNo, String customerAccountNo, String paymentProductCode,String paymentRefNo, String sPLMakerCode, String sPLMakerDate,String sPLCheckerCode, String sPLCheckerDate, String reactMakerCode,
			String reactMakerDate, String reactCheckerCode, String ReactCheckerDate,List<MapSqlParameterSource> paramList);
	// ========================================================================================================================

	public String insertAssignToMefile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAssignToMefile(String callID,String custType,String recvdDate,String recvdTime,String dateAssign,String timeAssign,String assignedBy,String callCategory,String masterCallType
			,String callType,String subType,String owner ,String commitTAT ,String escDate ,String tracker ,String callSourceRef ,String state ,String aging ,String agingHHMM ,String HNI ,String prodCode
			,String NRI,String applicationNo,String policyNo ,String channelDescription9,
			List<MapSqlParameterSource> paramList);
	// ========================================================================================================================
		public String insertprnUpload(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertprnUpload(String policyNo, String callId, String prn,
				List<MapSqlParameterSource> paramList);

		//===============================================
		public String insertAging(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertAging(String aging, String agingTat, 
				List<MapSqlParameterSource> paramList);

		//===============================================

		public String insertRiskDeclineChq(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertRiskDeclineChq(String inwarddate,String recvddate,String callid,String policyno,String callsource,String remark,String reason,String hold,String holdcallid
				,String callid1,String calldescno,String department,List<MapSqlParameterSource> paramList);
		//===============================================

		public String insertAssignmentResolveChq(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertAssignmentResolveChq(String callid,String policyno,String clientno,String name,String finalremark,String remark
				,List<MapSqlParameterSource> paramList);
		
		//==================================================================================================================================================================================

	
		
		//==================================================================================================================================================================================

		
		public String insertFCPDBo(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertFCPDBo(String contractnumber,String code,Double effecdate,Double tranno,String statcode,
			List<MapSqlParameterSource> paramList);

		//==================================================================================================================================================================================

		public String insertcheqAssiCheckingResolBo(List<MapSqlParameterSource> paramList, HttpSession s);

		
		public void insertcheqAssiCheckingResolBo(String callid, String policyno, String callsource, String location1,
		        String state, String calldesc, String days, String accountno, String ifsccode,
		        String nmcode, String mode, String clientno, String name, String assigneename,
		        String assigneeid, String indicator, String chekarname, String remark,
		        String reason, List<MapSqlParameterSource> paramList);
		
		//==================================================================================================================================================================================


		public String insertChqSPS(List<MapSqlParameterSource> paramList, HttpSession s);

		public void insertChqSPS(String callid, String policyno, String callsource, String location1,
		        String state, String calldesc, String days, String accountno, String ifsccode,
		        String nmcode, String mode, String clientno, String name, String assigneename,
		        String assigneeid, String indicator, String chekarname, String remark,
		        String reason, List<MapSqlParameterSource> paramList);
		

}
