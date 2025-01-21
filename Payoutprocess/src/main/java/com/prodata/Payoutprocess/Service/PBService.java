package com.prodata.Payoutprocess.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface PBService {

	public String insertPbcallId(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPbcallId(String callid, String recvdDateTime, String currentDate, String days, String callType,
			String contactedBy, String subType, String callCategory, String policyNo, String owner, String source,
			String callDesc, String custID, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentID, String advisorName, String policyStatus, String prn, String remarks,
			String recvdate, String mailRecdDateTime, List<MapSqlParameterSource> paramList);

//=======================================================================================================================	

	public String insertWebReversal(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertWebReversal(BigInteger date, String month, String benfcName, BigInteger prn, double countIf,
			String policyNo, double countIf2, BigDecimal amount, BigDecimal netAmt, BigDecimal tdsAmt, String clientNo,
			String paymentType, String postDate, String reqnType, String ddPayLoc, String micr, String bankAccKey,
			Double countIf3, String gateway, String decisionReason, String refundProcessedDate, String status,
			String receiptNo, String chequeType, String receiptPassedOn, String cancelReceiptNo,
			String receiptCancellation, String ibkUploadFile, String debitDate, String arn, String remark,
			String applicationNo, String finalRemark, String reversalStatus, String authCode, String modeOfRefund,
			String refundMessage, String epgTxnId, String merchantId, String txnUuid, String refundReversalDate,
			String epgTxnId2, String reconStatus, String knockoffDate, BigInteger arnReceivedDate,
			String arnUpdateOutputName, String arnFinalRemark, List<MapSqlParameterSource> paramList);

	// =======================================================================================================================

	public String insertPbAgeing(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPbAgeing(String ageing, String tat, List<MapSqlParameterSource> paramList);

	// =======================================================================================================================
	public String insertPbCallLogDate(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPbCallLogDate(String callLogDate, String remark, List<MapSqlParameterSource> paramList,
			HttpSession s);

	// =======================================================================================================================

	public String insertPbWebInt(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPbWebInt(String callid, String dateAssign, String timeAssign,
			List<MapSqlParameterSource> paramList);

	// =======================================================================================================================
	public String insertHolidayCallLog(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertHoliday(String calllogDate, String remark, List<MapSqlParameterSource> paramList);
	// =======================================================================================================================

	public String insertPbDisbursalPool(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPbDisbursalPool(String seqNo, String payDate, String authDate, String clntNum, String reqnNo,
			String cheqNo, String payAmt, String reqnType, String chdrNum, String ttmPrcNo, String salutl,
			String lgivName, String lsurName, String cltAddr01, String cltAddr02, String cltAddr03, String cltAddr04,
			String cltAddr05, String landmark, String cltPCode, String rmblPhone, String stdHome01, String stdHome02,
			String homePh01, String homePh02, String description, String cntType, String cTypeDes, String agntNum,
			String aggivName, String agsUrName, String agntAd01, String agntAd02, String agntAd03, String agntAd04,
			String agntAd05, String lndMark, String pCode, String grossPrem, String pMiscChg, String sDuty,
			String asgnInd, String cpDate, String sInstAmt, String ptDate, String splIndic, String mBnkRef,
			String rstaFlag, String rInternet, String emailOff, String agStdHom01, String agStdHom02, String agHomePh01,
			String agHomePh02, String agEmailOff, String pymtSurc, String adSc01, String adSc02, String adSc03,
			String adSc04, String adSc05, String adSc06, String adSc07, String adSc08, String adSc09, String adSc10,
			String forAttOf, String netAmt, String bankAccKey, String bankDesc, String bankKey, String ifsc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String fundAmount, String moniesDate, String ptrnEff, String descr, String register, String brhDesc,
			String bankCode, String areaCdeMv, String statCode, String cOwnNum, String asgnNum, String bnyClt,
			String prmDetails, String mlResInd, String chdrStcdE, String noteLine01, String noteLine02,
			String noteLine03, String noteLine04, String noteLine05, String zIsolName, String createdBy,
			String createdOn, String modifiedBy, String modifiedOn, String autoCheckStatus, String samplingStatus,
			String errorDetails, String samplingUserRemarks, String finalUserRemarks, String samplingErrorDetails,
			String flag1, String chequeNo, String tdsTot, String gross, String totalFundValue, String bonusAmount,
			String surrenderCharge, String serviceTax, String surrenderValue, String taxDeducted,
			String surrenderValuePaid, String tofFlag, String tofValue, String validFlag, String vip,
			String custIndicator, String accntBalLnLo, String accntBalLpTr, String mwMwpTagging, String emTagging,
			String kTagging, String maxRecDate, String payType, String accntBalLpS, String accntBalLcAp,
			String accntBalLcCw, String accntBalLcOn, String accntBalLeBr, String accntBalLnLa, String accntBalLpEo,
			String accntBalLpFr, String accntBalLpPs, String sob, String panNumber, String panFlag,
			String proposerClientType, String proposerClientId, String annualBasePremium, String sumAssured,
			String topupSumAssured, String rcd, String productCode, String elcBenefit, String elcValidTillDate,
			String elcNameOfLifeAssured, String totalPaymentReceived, String totalPremium, String lpTrFlag,
			String accntBalLeRb, String accntBalLcAy, String accntBalLcAz, String accntBalLpPl, String accntBalLeHa,
			String accntBalLcPc, String accntBalLpHc, String accntBalLpDc, String accntBalLeBd, String accntBalLpMu,
			String reqNbCde, String dependentNo, String memberNo, String policyAdminSystem,
			List<MapSqlParameterSource> paramList);
	// =======================================================================================================================

	public String insertLiveCncRepor(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertLiveCncRepor(String callid, String recvdDateTime, String currentDate, String days,
			String callType, String contactedBy, String subType, String callCategory, String policyNo, String owner,
			String source, String callDesc, String custID, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentID, String advisorName, String policyStatus, List<MapSqlParameterSource> paramList);
	// =======================================================================================================================

}
