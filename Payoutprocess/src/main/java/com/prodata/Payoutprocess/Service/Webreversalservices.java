package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface Webreversalservices {

	public String insert_WebreversalContractLevel(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insert_WebreversalContractLevel(String date, String benfcname, String prn, String riNriTds,
			String eligible, String col32, String holdFile, String policyNo, String amount, String netAmount,
			String paymentType, String micr, String bankAccKey, String authCode1, String refundAmt, String gateway,
			String mode, String remark, String applicationNo, String appNo, String concatPayId, String chequeType1,
			String xx1, String date2, String pbItemId, String authCode2, String tf1, String amt, String tf2,
			String chequeType2, String tf3, String receiptDate, String tf4, String tillDate, String days,
			String status1, String status2, String remarks, String xx2, String finalStatus, String checkerName,
			String uploadMailName, List<MapSqlParameterSource> list);

	

}
