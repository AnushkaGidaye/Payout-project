package com.prodata.Payoutprocess.Service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Webreversalservices;
import com.prodata.Payoutprocess.electronicDisbursalRepo.WebReversalRepo;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class Webreversalservicesimpl implements Webreversalservices {

	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	WebReversalRepo webreversalrepo;

	@Override
	public String insert_WebreversalContractLevel(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		jdbctemplate.update("delete from WebreversalContractLevel_bkp where UplDate=format(GETDATE(),'dd-MM-yyyy')");
		jdbctemplate.update("INSERT INTO WebreversalContractLevel_bkp ( Date1, Benfcname, Prn, RiNriTds, Eligible, Column32, HoldFile, PolicyNo, Amount, NetAmount, PaymentType, Micr, Bankacckey, AuthCode1, RefundAmt, Gateway, Mode, Remark, ApplicationNo, AppNo, ConcatenatePayId, ChequeType1, Xx1, Date2, PbItemId, AuthCode2, Tf1, Amt, Tf2, ChequeType2, Tf3, ReceiptDate, Tf4, TillDate, Days, Status1, Status2, Remarks, Xx2, FinalStatus, CheckerName, UploadMailName, UplDate, UplName ) SELECT Date1, Benfcname, Prn, RiNriTds, Eligible, Column32, HoldFile, PolicyNo, Amount, NetAmount, PaymentType, Micr, Bankacckey, AuthCode1, RefundAmt, Gateway, Mode, Remark, ApplicationNo, AppNo, ConcatenatePayId, ChequeType1, Xx1, Date2, PbItemId, AuthCode2, Tf1, Amt, Tf2, ChequeType2, Tf3, ReceiptDate, Tf4, TillDate, Days, Status1, Status2, Remarks, Xx2, FinalStatus, CheckerName, UploadMailName, UplDate, UplName FROM WebreversalContractLevel;");
		jdbctemplate.update("truncate table [payout].[dbo].[WebreversalContractLevel]");
		String sql = "INSERT INTO [payout].[dbo].[WebreversalContractLevel] ("
		        + "Date1, Benfcname, Prn, RiNriTds, Eligible, Column32, HoldFile, PolicyNo, Amount, NetAmount, "
		        + "PaymentType, Micr, Bankacckey, AuthCode1, RefundAmt, Gateway, Mode, Remark, "
		        + "ApplicationNo, AppNo, ConcatenatePayId, ChequeType1, Xx1, Date2, PbItemId, AuthCode2, "
		        + "Tf1, Amt, Tf2, ChequeType2, Tf3, ReceiptDate, Tf4, TillDate, Days, "
		        + "Status1, Status2, Remarks, Xx2, FinalStatus, CheckerName, UploadMailName, "
		        + "UplDate, UplName"
		        + ") VALUES ("
		        + ":date, :benfcname, :prn, :riNriTds, :eligible, :col32, :holdFile, :policyNo, :amount, :netAmount, "
		        + ":paymentType, :micr, :bankacckey, :authCode1, :refundAmt, :gateway, :mode, :remark, "
		        + ":applicationNo, :appNo, :concatenatePayId, :chequeType1, :xx1, :date2, :pbItemId, :authCode2, "
		        + ":tf1, :amt, :tf2, :chequeType2, :tf3, :receiptDate, :tf4, :tillDate, :days, "
		        + ":status1, :status2, :remarks, :xx2, :finalStatus, :checkerName, :uploadMailName, "
		        + "'" + today + "', '" + username + "'"
		        + ")";
		return webreversalrepo.insert_webresvresal(sql, paramList);
	}

	@Override
	public void insert_WebreversalContractLevel(String date, String benfcname, String prn, String riNriTds,
			String eligible, String col32, String holdFile, String policyNo, String amount, String netAmount,
			String paymentType, String micr, String bankAccKey, String authCode1, String refundAmt, String gateway,
			String mode, String remark, String applicationNo, String appNo, String concatPayId, String chequeType1,
			String xx1, String date2, String pbItemId, String authCode2, String tf1, String amt, String tf2,
			String chequeType2, String tf3, String receiptDate, String tf4, String tillDate, String days,
			String status1, String status2, String remarks, String xx2, String finalStatus, String checkerName,
			String uploadMailName, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("date", date);
		param.addValue("benfcname", benfcname);
		param.addValue("prn", prn);
		param.addValue("riNriTds", riNriTds);
		param.addValue("eligible", eligible);
		param.addValue("col32", col32);
		param.addValue("holdFile", holdFile);
		param.addValue("policyNo", policyNo);
		param.addValue("amount", amount);
		param.addValue("netAmount", netAmount);
		param.addValue("paymentType", paymentType);
		param.addValue("micr", micr);
		param.addValue("bankacckey", bankAccKey);
		param.addValue("authCode1", authCode1);
		param.addValue("refundAmt", refundAmt);
		param.addValue("gateway", gateway);
		param.addValue("mode", mode);
		param.addValue("remark", remark);
		param.addValue("applicationNo", applicationNo);
		param.addValue("appNo", appNo);
		param.addValue("concatenatePayId", concatPayId);
		param.addValue("chequeType1", chequeType1);
		param.addValue("xx1", xx1);
		param.addValue("date2", date2);
		param.addValue("pbItemId", pbItemId);
		param.addValue("authCode2", authCode2);
		param.addValue("tf1", tf1);
		param.addValue("amt", amt);
		param.addValue("tf2", tf2);
		param.addValue("chequeType2", chequeType2);
		param.addValue("tf3", tf3);
		param.addValue("receiptDate", receiptDate);
		param.addValue("tf4", tf4);
		param.addValue("tillDate", tillDate);
		param.addValue("days", days);
		param.addValue("status1", status1);
		param.addValue("status2", status2);
		param.addValue("remarks", remarks);
		param.addValue("xx2", xx2);
		param.addValue("finalStatus", finalStatus);
		param.addValue("checkerName", checkerName);
		param.addValue("uploadMailName", uploadMailName);
		paramList.add(param);
	}


	
}
