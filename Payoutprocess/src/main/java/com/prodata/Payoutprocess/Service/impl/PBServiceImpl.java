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
			String mailRecdDateTime,String recvdate, List<MapSqlParameterSource> paramList) {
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
				+ ") "
				+ "values(:date,:month,:benfcName,:prn,:countIf,:policyNo,:countIf2,:amount,:netAmt,:tdsAmt,"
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
				+ "values(:ageing,:tat,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";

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
	//=======================================================================================================================	


	@Override
	public String insertPbWebInt(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_pbBoRun]");
		String sql = "insert into [payout].[dbo].[tbl_pbBoRun] ([Callid],[Dateassign],[Timeassign],[upl_date],[upl_name]) "
				+ "values(:callid,:dateAssign,:timeAssign,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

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


}
