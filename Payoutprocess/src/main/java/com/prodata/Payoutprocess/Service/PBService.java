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

	public void insertPbcallId(String callid, String recvdDateTime, String currentDate,
			String days, String callType, String contactedBy, String subType,
			String callCategory, String policyNo, String owner, String source,
			String callDesc, String custID, String applicationNo, String callStatus,
			String tat, String expectedClosureDateTime, String recvdBy, String recvdTime,
			String reference, String prodCode, String nri, String agentID, 
			String advisorName, String policyStatus, String prn, String remarks,String recvdate,
			String mailRecdDateTime,List<MapSqlParameterSource> paramList);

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

	//=======================================================================================================================	

 public String insertPbAgeing(List<MapSqlParameterSource> paramList,HttpSession s);
 
 public void insertPbAgeing(String ageing, String tat,List<MapSqlParameterSource> paramList); 
	//=======================================================================================================================	
 
public String insertPbWebInt(List<MapSqlParameterSource> paramList,HttpSession s);
 
 public void insertPbWebInt(String callid, String dateAssign,String timeAssign ,List<MapSqlParameterSource> paramList);  


}
