package com.prodata.Payoutprocess.Service.impl;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.PBService;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class PBServiceImpl implements PBService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Override
	public String insertPbcallId(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PBCALLID]");
		String sql = "insert into [payout].[dbo].[tbl_PBCALLID] ([CallID],[RecvdDateTime],[CurrentDate],[Days],[CallType],[ContactedBy],[SubType],[CallCategory],[PolicyNo],[Owner],[Source],[CallDesc],[CustID],[ApplicationNo],[CallStatus],[TAT],[ExpectedClosureDateTime],[RecvdBy],[RecvdTime],[Reference],[ProdCode],[NRI],[AgentID],[AdvisorName],[PolicyStatus],[PRN],[REMARKS],[MailRecdDateTime],[RecvdDate],[upl_date],[upl_name]) "
				+ "values(:callid,:recvdDateTime,:currentDate,:days,:callType,:contactedBy,:subType,:callCategory,:policyNo,:owner,:source,"
				+ ":callDesc,:custID,:applicationNo,:callStatus,:tat,:expectedClosureDateTime,:recvdBy,:recvdTime,"
				+ ":reference,:prodCode,:nri,:agentID,:advisorName,:policyStatus,:prn,:remarks,:mailRecdDateTime,:recvdate,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_PBCALLID] SET RecvdDate = FORMAT(CONVERT(DATETIME, SUBSTRING(RecvdDate, 5, 10), 105), 'dd-MM-yyyy')");

		jdbctemplate.update("UPDATE [payout].[dbo].[tbl_PBCALLID] SET RecvdDateTime = SUBSTRING(RecvdDateTime, 1, 10)");

		return rowAff.toString();
	}

	@Override
	public void insertPbcallId(String callid, String recvdDateTime, String currentDate, String days, String callType,
			String contactedBy, String subType, String callCategory, String policyNo, String owner, String source,
			String callDesc, String custID, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentID, String advisorName, String policyStatus, String prn, String remarks,
			String mailRecdDateTime, String recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recvdDateTime", recvdDateTime);
		param.addValue("currentDate", currentDate);
		param.addValue("days", days);
		param.addValue("callType", callType);
		param.addValue("contactedBy", contactedBy);
		param.addValue("subType", subType);
		param.addValue("callCategory", callCategory);
		param.addValue("policyNo", policyNo);
		param.addValue("owner", owner);
		param.addValue("source", source);
		param.addValue("callDesc", callDesc);
		param.addValue("custID", custID);
		param.addValue("applicationNo", applicationNo);
		param.addValue("callStatus", callStatus);
		param.addValue("tat", tat);
		param.addValue("expectedClosureDateTime", expectedClosureDateTime);
		param.addValue("recvdBy", recvdBy);
		param.addValue("recvdTime", recvdTime);
		param.addValue("reference", reference);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("agentID", agentID);
		param.addValue("advisorName", advisorName);
		param.addValue("policyStatus", policyStatus);
		param.addValue("prn", prn);
		param.addValue("remarks", remarks);
		param.addValue("mailRecdDateTime", mailRecdDateTime);
		param.addValue("recvdate", recvdate);
		paramList.add(param);

	}

//=======================================================================================================================	

	@Override
	public String insertWebReversal(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PbWebReversalMaster]");
		String sql = "insert into [payout].[dbo].[tbl_PbWebReversalMaster] ([date],[month],[benfcName],[prn],[countIf],[policyNo],[countIf2],[amount],[netAmt],[tdsAmt],[clientNo],[paymentType],[postDate],[reqnType],[ddPayLoc],[micr],[bankAccKey],[countIf3],[gateway],[decisionReason],[refundProcessedDate],[status],[receiptNo],[chequeType],[receiptPassedOn],[cancelReceiptNo],[receiptCancellation],[ibkUploadFile],[debitDate],[arn],[remark],[applicationNo],[finalRemark],[reversalStatus],[authCode],[modeOfRefund],[refundMessage],[epgTxnId],[merchantId],[txnUuid],[refundReversalDate],[epgTxnId2],[reconStatus],[knockoffDate],[arnReceivedDate],[arnUpdateOutputName],[arnFinalRemark],[upl_date],[upl_name]\r\n"
				+ ") " + "values(:date,:month,:benfcName,:prn,:countIf,:policyNo,:countIf2,:amount,:netAmt,:tdsAmt,"
				+ ":clientNo,:paymentType,:postDate,:reqnType,:ddPayLoc,:micr,:bankAccKey,"
				+ ":countIf3,:gateway,:decisionReason,:refundProcessedDate,:status,:receiptNo,:chequeType,:receiptPassedOn,:cancelReceiptNo,"
				+ ":receiptCancellation,:ibkUploadFile,:debitDate,:arn,:remark,:applicationNo,:finalRemark,:reversalStatus,:authCode,:modeOfRefund,"
				+ ":refundMessage,:epgTxnId,:merchantId,:txnUuid,:refundReversalDate,:epgTxnId2,:reconStatus,:knockoffDate,:arnReceivedDate,:arnUpdateOutputName,:arnFinalRemark,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_PbWebReversalMaster] SET postDate = FORMAT(CAST(postDate AS DATE), 'dd-MM-yyyy');");

		return rowAff.toString();
	}

	@Override
	public void insertWebReversal(BigInteger date, String month, String benfcName, BigInteger prn, double countIf,
			String policyNo, double countIf2, BigDecimal amount, BigDecimal netAmt, BigDecimal tdsAmt, String clientNo,
			String paymentType, String postDate, String reqnType, String ddPayLoc, String micr, String bankAccKey,
			Double countIf3, String gateway, String decisionReason, String refundProcessedDate, String status,
			String receiptNo, String chequeType, String receiptPassedOn, String cancelReceiptNo,
			String receiptCancellation, String ibkUploadFile, String debitDate, String arn, String remark,
			String applicationNo, String finalRemark, String reversalStatus, String authCode, String modeOfRefund,
			String refundMessage, String epgTxnId, String merchantId, String txnUuid, String refundReversalDate,
			String epgTxnId2, String reconStatus, String knockoffDate, BigInteger arnReceivedDate,
			String arnUpdateOutputName, String arnFinalRemark, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("month", month);
		param.addValue("benfcName", benfcName);
		param.addValue("prn", prn);
		param.addValue("countIf", countIf);
		param.addValue("policyNo", policyNo);
		param.addValue("countIf2", countIf2);
		param.addValue("amount", amount);
		param.addValue("netAmt", netAmt);
		param.addValue("tdsAmt", tdsAmt);
		param.addValue("clientNo", clientNo);
		param.addValue("paymentType", paymentType);
		param.addValue("postDate", postDate);
		param.addValue("reqnType", reqnType);
		param.addValue("ddPayLoc", ddPayLoc);
		param.addValue("micr", micr);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("countIf3", countIf3);
		param.addValue("gateway", gateway);
		param.addValue("decisionReason", decisionReason);
		param.addValue("refundProcessedDate", refundProcessedDate);
		param.addValue("status", status);
		param.addValue("receiptNo", receiptNo);
		param.addValue("chequeType", chequeType);
		param.addValue("receiptPassedOn", receiptPassedOn);
		param.addValue("cancelReceiptNo", cancelReceiptNo);
		param.addValue("receiptCancellation", receiptCancellation);
		param.addValue("ibkUploadFile", ibkUploadFile);
		param.addValue("debitDate", debitDate);
		param.addValue("arn", arn);
		param.addValue("remark", remark);
		param.addValue("applicationNo", applicationNo);
		param.addValue("finalRemark", finalRemark);
		param.addValue("reversalStatus", reversalStatus);
		param.addValue("authCode", authCode);
		param.addValue("modeOfRefund", modeOfRefund);
		param.addValue("refundMessage", refundMessage);
		param.addValue("epgTxnId", epgTxnId);
		param.addValue("merchantId", merchantId);
		param.addValue("txnUuid", txnUuid);
		param.addValue("refundReversalDate", refundReversalDate);
		param.addValue("epgTxnId2", epgTxnId2);
		param.addValue("reconStatus", reconStatus);
		param.addValue("knockoffDate", knockoffDate);
		param.addValue("arnReceivedDate", arnReceivedDate);
		param.addValue("arnUpdateOutputName", arnUpdateOutputName);
		param.addValue("arnFinalRemark", arnFinalRemark);
		paramList.add(param);

	}

//=======================================================================================================================	

	@Override
	public String insertPbAgeing(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PBAgeing]");
		String sql = "insert into [payout].[dbo].[tbl_PBAgeing] ([Ageing],[Tat],[upl_date],[upl_name]) "
				+ "values(:ageing,:tat,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertPbAgeing(String ageing, String tat, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("ageing", ageing);
		param.addValue("tat", tat);
		paramList.add(param);

	}
	// =======================================================================================================================

	@Override
	public String insertPbWebInt(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_pbBoRun]");
		String sql = "insert into [payout].[dbo].[tbl_pbBoRun] ([Callid],[Dateassign],[Timeassign],[upl_date],[upl_name]) "
				+ "values(:callid,:dateAssign,:timeAssign,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_pbBoRun] SET dateAssign = FORMAT(CAST(dateAssign AS DATE), 'dd-MM-yyyy')");

		return rowAff.toString();

	}

	@Override
	public void insertPbWebInt(String callid, String dateAssign, String timeAssign,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
		paramList.add(param);

	}

//=======================================================================================================================	
	@Override
	public String insertHolidayCallLog(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_HolidayCallLog]");
		String sql = "insert into [payout].[dbo].[tbl_HolidayCallLog] ( [CalllogDate],[remark],[upl_date],[upl_name]) "
				+ "values(:calllogDate,:remark,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertHoliday(String calllogDate, String remark, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("calllogDate", calllogDate);
		param.addValue("remark", remark);
		paramList.add(param);

	}

//=======================================================================================================================	

	@Override
	public String insertPbDisbursalPool(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[PBDisbursalSpool]");
		String sql = "insert into [payout].[dbo].[PBDisbursalSpool] ([seqNo],[payDate],[authDate],[clntNum],[reqnNo],[cheqNo],[payAmt],[reqnType],[chdrNum],[ttmPrcNo],[salutl],[lgivName],[lsurName],[cltAddr01],[cltAddr02],[cltAddr03],[cltAddr04],[cltAddr05],[landmark],[cltPCode],[rmblPhone],[stdHome01],[stdHome02],[homePh01],[homePh02],[description],[cntType],[cTypeDes],[agntNum],[aggivName],[agsUrName],[agntAd01],[agntAd02],[agntAd03],[agntAd04],[agntAd05],[lndMark],[pCode],[grossPrem],[pMiscChg],[sDuty],[asgnInd],[cpDate],[sInstAmt],[ptDate],[splIndic],[mBnkRef],[rstaFlag],[rInternet],[emailOff],[agStdHom01],[agStdHom02],[agHomePh01],[agHomePh02],[agEmailOff],[pymtSurc],[adSc01],[adSc02],[adSc03],[adSc04],[adSc05],[adSc06],[adSc07],[adSc08],[adSc09],[adSc10],[forAttOf],[netAmt],[bankAccKey],[bankDesc],[bankKey],[ifsc],[branchDesc],[bankAccDsc],[remitType],[recDate],[authCode],[collAmt],[fundAmount],[moniesDate],[ptrnEff],[descr],[register],[brhDesc],[bankCode],[areaCdeMv],[statCode],[cOwnNum],[asgnNum],[bnyClt],[prmDetails],[mlResInd],[chdrStcdE],[noteLine01],[noteLine02],[noteLine03],[noteLine04],[noteLine05],[zIsolName],[createdBy],[createdOn],[modifiedBy],[modifiedOn],[autoCheckStatus],[samplingStatus],[errorDetails],[samplingUserRemarks],[finalUserRemarks],[samplingErrorDetails],[flag1],[chequeNo],[tdsTot],[gross],[totalFundValue],[bonusAmount],[surrenderCharge],[serviceTax],[surrenderValue],[taxDeducted],[surrenderValuePaid],[tofFlag],[tofValue],[validFlag],[vip],[custIndicator],[accntBalLnLo],[accntBalLpTr],[mwMwpTagging],[emTagging],[kTagging],[maxRecDate],[payType],[accntBalLpS],[accntBalLcAp],[accntBalLcCw],[accntBalLcOn],[accntBalLeBr],[accntBalLnLa],[accntBalLpEo],[accntBalLpFr],[accntBalLpPs],[sob],[panNumber],[panFlag],[proposerClientType],[proposerClientId],[annualBasePremium],[sumAssured],[topupSumAssured],[rcd],[productCode],[elcBenefit],[elcValidTillDate],[elcNameOfLifeAssured],[totalPaymentReceived],[totalPremium],[lpTrFlag],[accntBalLeRb],[accntBalLcAy],[accntBalLcAz],[accntBalLpPl],[accntBalLeHa],[accntBalLcPc],[accntBalLpHc],[accntBalLpDc],[accntBalLeBd],[accntBalLpMu],[reqNbCde],[dependentNo],[memberNo],[policyAdminSystem],[upl_date],[upl_name]) "
				+ "values(:seqNo, :payDate, :authDate, :clntNum, :reqnNo, :cheqNo, :payAmt, :reqnType, :chdrNum, :ttmPrcNo, "
				+ ":salutl, :lgivName, :lsurName, :cltAddr01, :cltAddr02, :cltAddr03, :cltAddr04, :cltAddr05, :landmark,"
				+ " :cltPCode, :rmblPhone, :stdHome01, :stdHome02, :homePh01, :homePh02, :description, :cntType, :cTypeDes, :agntNum, :aggivName, :agsUrName, :agntAd01, :agntAd02, :agntAd03, :agntAd04, :agntAd05, :lndMark, :pCode, :grossPrem, :pMiscChg, :sDuty, :asgnInd, :cpDate, :sInstAmt, :ptDate, :splIndic, :mBnkRef, :rstaFlag, :rInternet, :emailOff, :agStdHom01, :agStdHom02, :agHomePh01, :agHomePh02, :agEmailOff, :pymtSurc, :adSc01, :adSc02, :adSc03, :adSc04, :adSc05, :adSc06, :adSc07, :adSc08, :adSc09, :adSc10, :forAttOf, :netAmt, :bankAccKey, :bankDesc, :bankKey, :ifsc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :fundAmount, :moniesDate, :ptrnEff, :descr, :register, :brhDesc, :bankCode, :areaCdeMv, :statCode, :cOwnNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrStcdE, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zIsolName, :createdBy, :createdOn, :modifiedBy, :modifiedOn, :autoCheckStatus, :samplingStatus, :errorDetails, :samplingUserRemarks, :finalUserRemarks, :samplingErrorDetails, :flag1, :chequeNo, :tdsTot, :gross, :totalFundValue, :bonusAmount, :surrenderCharge, :serviceTax, :surrenderValue, :taxDeducted, :surrenderValuePaid, :tofFlag, :tofValue, :validFlag, :vip, :custIndicator, :accntBalLnLo, :accntBalLpTr, :mwMwpTagging, :emTagging, :kTagging, :maxRecDate, :payType, :accntBalLpS, :accntBalLcAp, :accntBalLcCw, :accntBalLcOn, :accntBalLeBr, :accntBalLnLa, :accntBalLpEo, :accntBalLpFr, :accntBalLpPs, :sob, :panNumber, :panFlag, :proposerClientType, :proposerClientId, :annualBasePremium, :sumAssured, :topupSumAssured, :rcd, :productCode, :elcBenefit, :elcValidTillDate, :elcNameOfLifeAssured, :totalPaymentReceived, :totalPremium, :lpTrFlag, :accntBalLeRb, :accntBalLcAy, :accntBalLcAz, :accntBalLpPl, :accntBalLeHa, :accntBalLcPc, :accntBalLpHc, :accntBalLpDc, :accntBalLeBd,"
				+ " :accntBalLpMu, :reqNbCde, :dependentNo, :memberNo, :policyAdminSystem,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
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
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("seqNo", seqNo);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnNo", reqnNo);
		param.addValue("cheqNo", cheqNo);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmPrcNo", ttmPrcNo);
		param.addValue("salutl", salutl);
		param.addValue("lgivName", lgivName);
		param.addValue("lsurName", lsurName);
		param.addValue("cltAddr01", cltAddr01);
		param.addValue("cltAddr02", cltAddr02);
		param.addValue("cltAddr03", cltAddr03);
		param.addValue("cltAddr04", cltAddr04);
		param.addValue("cltAddr05", cltAddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltPCode", cltPCode);
		param.addValue("rmblPhone", rmblPhone);
		param.addValue("stdHome01", stdHome01);
		param.addValue("stdHome02", stdHome02);
		param.addValue("homePh01", homePh01);
		param.addValue("homePh02", homePh02);
		param.addValue("description", description);
		param.addValue("cntType", cntType);
		param.addValue("cTypeDes", cTypeDes);
		param.addValue("agntNum", agntNum);
		param.addValue("aggivName", aggivName);
		param.addValue("agsUrName", agsUrName);
		param.addValue("agntAd01", agntAd01);
		param.addValue("agntAd02", agntAd02);
		param.addValue("agntAd03", agntAd03);
		param.addValue("agntAd04", agntAd04);
		param.addValue("agntAd05", agntAd05);
		param.addValue("lndMark", lndMark);
		param.addValue("pCode", pCode);
		param.addValue("grossPrem", grossPrem);
		param.addValue("pMiscChg", pMiscChg);
		param.addValue("sDuty", sDuty);
		param.addValue("asgnInd", asgnInd);
		param.addValue("cpDate", cpDate);
		param.addValue("sInstAmt", sInstAmt);
		param.addValue("ptDate", ptDate);
		param.addValue("splIndic", splIndic);
		param.addValue("mBnkRef", mBnkRef);
		param.addValue("rstaFlag", rstaFlag);
		param.addValue("rInternet", rInternet);
		param.addValue("emailOff", emailOff);
		param.addValue("agStdHom01", agStdHom01);
		param.addValue("agStdHom02", agStdHom02);
		param.addValue("agHomePh01", agHomePh01);
		param.addValue("agHomePh02", agHomePh02);
		param.addValue("agEmailOff", agEmailOff);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("adSc01", adSc01);
		param.addValue("adSc02", adSc02);
		param.addValue("adSc03", adSc03);
		param.addValue("adSc04", adSc04);
		param.addValue("adSc05", adSc05);
		param.addValue("adSc06", adSc06);
		param.addValue("adSc07", adSc07);
		param.addValue("adSc08", adSc08);
		param.addValue("adSc09", adSc09);
		param.addValue("adSc10", adSc10);
		param.addValue("forAttOf", forAttOf);
		param.addValue("netAmt", netAmt);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("bankKey", bankKey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchDesc", branchDesc);
		param.addValue("bankAccDsc", bankAccDsc);
		param.addValue("remitType", remitType);
		param.addValue("recDate", recDate);
		param.addValue("authCode", authCode);
		param.addValue("collAmt", collAmt);
		param.addValue("fundAmount", fundAmount);
		param.addValue("moniesDate", moniesDate);
		param.addValue("ptrnEff", ptrnEff);
		param.addValue("descr", descr);
		param.addValue("register", register);
		param.addValue("brhDesc", brhDesc);
		param.addValue("bankCode", bankCode);
		param.addValue("areaCdeMv", areaCdeMv);
		param.addValue("statCode", statCode);
		param.addValue("cOwnNum", cOwnNum);
		param.addValue("asgnNum", asgnNum);
		param.addValue("bnyClt", bnyClt);
		param.addValue("prmDetails", prmDetails);
		param.addValue("mlResInd", mlResInd);
		param.addValue("chdrStcdE", chdrStcdE);
		param.addValue("noteLine01", noteLine01);
		param.addValue("noteLine02", noteLine02);
		param.addValue("noteLine03", noteLine03);
		param.addValue("noteLine04", noteLine04);
		param.addValue("noteLine05", noteLine05);
		param.addValue("zIsolName", zIsolName);
		param.addValue("createdBy", createdBy);
		param.addValue("createdOn", createdOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("modifiedOn", modifiedOn);
		param.addValue("autoCheckStatus", autoCheckStatus);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("errorDetails", errorDetails);
		param.addValue("samplingUserRemarks", samplingUserRemarks);
		param.addValue("finalUserRemarks", finalUserRemarks);
		param.addValue("samplingErrorDetails", samplingErrorDetails);
		param.addValue("flag1", flag1);
		param.addValue("chequeNo", chequeNo);
		param.addValue("tdsTot", tdsTot);
		param.addValue("gross", gross);
		param.addValue("totalFundValue", totalFundValue);
		param.addValue("bonusAmount", bonusAmount);
		param.addValue("surrenderCharge", surrenderCharge);
		param.addValue("serviceTax", serviceTax);
		param.addValue("surrenderValue", surrenderValue);
		param.addValue("taxDeducted", taxDeducted);
		param.addValue("surrenderValuePaid", surrenderValuePaid);
		param.addValue("tofFlag", tofFlag);
		param.addValue("tofValue", tofValue);
		param.addValue("validFlag", validFlag);
		param.addValue("vip", vip);
		param.addValue("custIndicator", custIndicator);
		param.addValue("accntBalLnLo", accntBalLnLo);
		param.addValue("accntBalLpTr", accntBalLpTr);
		param.addValue("mwMwpTagging", mwMwpTagging);
		param.addValue("emTagging", emTagging);
		param.addValue("kTagging", kTagging);
		param.addValue("maxRecDate", maxRecDate);
		param.addValue("payType", payType);
		param.addValue("accntBalLpS", accntBalLpS);
		param.addValue("accntBalLcAp", accntBalLcAp);
		param.addValue("accntBalLcCw", accntBalLcCw);
		param.addValue("accntBalLcOn", accntBalLcOn);
		param.addValue("accntBalLeBr", accntBalLeBr);
		param.addValue("accntBalLnLa", accntBalLnLa);
		param.addValue("accntBalLpEo", accntBalLpEo);
		param.addValue("accntBalLpFr", accntBalLpFr);
		param.addValue("accntBalLpPs", accntBalLpPs);
		param.addValue("sob", sob);
		param.addValue("panNumber", panNumber);
		param.addValue("panFlag", panFlag);
		param.addValue("proposerClientType", proposerClientType);
		param.addValue("proposerClientId", proposerClientId);
		param.addValue("annualBasePremium", annualBasePremium);
		param.addValue("sumAssured", sumAssured);
		param.addValue("topupSumAssured", topupSumAssured);
		param.addValue("rcd", rcd);
		param.addValue("productCode", productCode);
		param.addValue("elcBenefit", elcBenefit);
		param.addValue("elcValidTillDate", elcValidTillDate);
		param.addValue("elcNameOfLifeAssured", elcNameOfLifeAssured);
		param.addValue("totalPaymentReceived", totalPaymentReceived);
		param.addValue("totalPremium", totalPremium);
		param.addValue("lpTrFlag", lpTrFlag);
		param.addValue("accntBalLeRb", accntBalLeRb);
		param.addValue("accntBalLcAy", accntBalLcAy);
		param.addValue("accntBalLcAz", accntBalLcAz);
		param.addValue("accntBalLpPl", accntBalLpPl);
		param.addValue("accntBalLeHa", accntBalLeHa);
		param.addValue("accntBalLcPc", accntBalLcPc);
		param.addValue("accntBalLpHc", accntBalLpHc);
		param.addValue("accntBalLpDc", accntBalLpDc);
		param.addValue("accntBalLeBd", accntBalLeBd);
		param.addValue("accntBalLpMu", accntBalLpMu);
		param.addValue("reqNbCde", reqNbCde);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);
		paramList.add(param);

	}

//=======================================================================================================================	

	@Override
	public String insertPbCallLogDate(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PBCallLogDate]");
		String sql = "insert into [payout].[dbo].[tbl_PBCallLogDate] ( [CallLogDate],[Remark],[upl_date],[upl_name]) "
				+ "values(:callLogDate,:remark,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertPbCallLogDate(String callLogDate, String remark, List<MapSqlParameterSource> paramList,
			HttpSession s) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callLogDate", callLogDate);
		param.addValue("remark", remark);
		paramList.add(param);

	}

//=======================================================================================================================	

	@Override
	public String insertLiveCncRepor(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_PbLiveCnc]");
		String sql = "insert into [payout].[dbo].[tbl_PbLiveCnc] ([CallID],[RecvdDateTime],[CurrentDate],[Days],[CallType],[ContactedBy],[SubType],[CallCategory],[PolicyNo],[Owner],[Source],[callDesc],[CustID],[ApplicationNo],[CallStatus],[TAT],[ExpectedClosureDateTime],[RecvdBy],[RecvdTime],[Reference],[ProdCode],[NRI],[AgentID],[AdvisorName],[PolicyStatus],[upl_date],[upl_name]) "
				+ "values(:callid,:recvdDateTime,:currentDate,:days,:callType,:contactedBy,:subType,:callCategory,:policyNo,:owner,:source,"
				+ ":callDesc,:custID,:applicationNo,:callStatus,:tat,:expectedClosureDateTime,:recvdBy,:recvdTime,:reference,:prodCode,:nri,"
				+ ":agentID,:advisorName,:policyStatus,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return rowAff.toString();
	}

	@Override
	public void insertLiveCncRepor(String callid, String recvdDateTime, String currentDate, String days,
			String callType, String contactedBy, String subType, String callCategory, String policyNo, String owner,
			String source, String callDesc, String custID, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentID, String advisorName, String policyStatus,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recvdDateTime", recvdDateTime);
		param.addValue("currentDate", currentDate);
		param.addValue("days", days);
		param.addValue("callType", callType);
		param.addValue("contactedBy", contactedBy);
		param.addValue("subType", subType);
		param.addValue("callCategory", callCategory);
		param.addValue("policyNo", policyNo);
		param.addValue("owner", owner);
		param.addValue("source", source);
		param.addValue("callDesc", callDesc);
		param.addValue("custID", custID);
		param.addValue("applicationNo", applicationNo);
		param.addValue("callStatus", callStatus);
		param.addValue("tat", tat);
		param.addValue("expectedClosureDateTime", expectedClosureDateTime);
		param.addValue("recvdBy", recvdBy);
		param.addValue("recvdTime", recvdTime);
		param.addValue("reference", reference);
        param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("agentID", agentID);
		param.addValue("advisorName", advisorName);
		param.addValue("policyStatus", policyStatus);
	    paramList.add(param);

	}

//=======================================================================================================================	

}
