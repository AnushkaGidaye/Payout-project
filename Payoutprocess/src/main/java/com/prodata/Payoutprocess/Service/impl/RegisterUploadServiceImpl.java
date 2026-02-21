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
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.RegisterUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.RegisterUploadRepo;

@Service
public class RegisterUploadServiceImpl implements RegisterUploadService {
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	RegisterUploadRepo registerUploadRepo;
	

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	

	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
	String today = Formatter.format(date);

	@Override
	public void insertChqRpsMIS(String date, String recvdDate, String subType, String callCategory, String callId,
			String policyNo, String callSource, String policyStatus, String location1, String state, String callDesc,
			String days, String ageing, String tatStatus, String recvdBy, String callSourceRef, String productCode,
			String ownership, String status, String discrepancyTag, String newPrn, String accountNo, String ifscCode,
			String nmCode, String mode, String clientNo, String name, String assigneeName, String assigneeId,
			String oPrn, String chqNo, String paymentDate, String paymentAmount, String status2, String pymntReason,
			String repatAlert, String rs1CreditRemarks, String rs1CheckingName, String indicator, String hold,
			String holdCallId, String callIdRef, String callDescRef, String department,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		
		param.addValue("date", date);
		param.addValue("recvdDate", recvdDate);
		param.addValue("subType", subType);
		param.addValue("callCategory", callCategory);
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("callSource", callSource);
		param.addValue("policyStatus", policyStatus);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("callDesc", callDesc);
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("tatStatus", tatStatus);
		param.addValue("recvdBy", recvdBy);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("productCode", productCode);
		param.addValue("ownership", ownership);
		param.addValue("status", status);
		param.addValue("discrepancyTag", discrepancyTag);
		param.addValue("newPrn", newPrn);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("nmCode", nmCode);
		param.addValue("mode", mode);
		param.addValue("clientNo", clientNo);
		param.addValue("name", name);
		param.addValue("assigneeName", assigneeName);
		param.addValue("assigneeId", assigneeId);
		param.addValue("oPrn", oPrn);
		param.addValue("chqNo", chqNo);
		param.addValue("chqDate", paymentDate);
		param.addValue("paymentAmount", paymentAmount);
		param.addValue("status2", status2);
		param.addValue("pymntReason", pymntReason);
		param.addValue("repatAlert", repatAlert);
		param.addValue("rs1CreditRemarks", rs1CreditRemarks);
		param.addValue("rs1CheckingName", rs1CheckingName);
		param.addValue("indicator", indicator);
		param.addValue("hold", hold);
		param.addValue("holdCallId", holdCallId);
		param.addValue("callIdRef", callIdRef);
		param.addValue("callDescRef", callDescRef);
		param.addValue("department", department);

		paramList.add(param);
		
	}

	@Override
	public String insertChqRpsMIS(List<MapSqlParameterSource> paramList, HttpSession s) {	
	UserModel user = (UserModel) s.getAttribute("user");
	String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterChequeReprocessingMis]");
		
		String sql = "INSERT INTO [payout].[dbo].[RegisterChequeReprocessingMis] ([date], [recvdDate], [subType], [callCategory], [callId], " + 
			    "[policyNo], [callSource], [policyStatus], [location1], [state], [callDesc], [days], [ageing], [tatStatus], [recvdBy], " + 
			    "[callSourceRef], [productCode], [ownership], [status], [discrepancyTag], [newPrn], [accountNo], [ifscCode], [nmCode], " + 
			    "[mode], [clientNo], [name], [assigneeName], [assigneeId], [oPrn], [chqNo], [chqDate], [paymentAmount], [status2], " + 
			    "[pymntReason], [repatAlert], [rs1CreditRemarks], [rs1CheckingName], [indicator], [hold], [holdCallId], [callIdRef], " + 
			    "[callDescRef], [department], [uplDate], [uplName]) VALUES (:date, :recvdDate, :subType, :callCategory, :callId, :policyNo, " + 
			    ":callSource, :policyStatus, :location1, :state, :callDesc, :days, :ageing, :tatStatus, :recvdBy, :callSourceRef, :productCode, " + 
			    ":ownership, :status, :discrepancyTag, :newPrn, :accountNo, :ifscCode, :nmCode, :mode, :clientNo, :name, :assigneeName, " + 
			    ":assigneeId, :oPrn, :chqNo, :chqDate, :paymentAmount, :status2, :pymntReason, :repatAlert, :rs1CreditRemarks, :rs1CheckingName, " + 
			    ":indicator, :hold, :holdCallId, :callIdRef, :callDescRef, :department, (SELECT CAST(GETDATE() AS DATE)), ('" + username + "'))";

	
	return registerUploadRepo.insertChqRpsMIS(sql, paramList);
	}

	@Override
	public void insertRegisterbasicd_file(String contractno, String customerclientno, String custfullname,
			String policystatus, String applicationno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("customerclientno", customerclientno);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("applicationno", applicationno);
		paramList.add(param);
	}

	@Override
	public String inserRegistertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[Registerbasic_d]");

		String sql = "insert into [payout].[dbo].[Registerbasic_d](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";

		jdbctemplate.update("update [payout].[dbo].[Registerbasic_d] set upl_date = '"+today+"'");

		
		return registerUploadRepo.insertbasicd_file(sql, paramList);
	}
	
						//	
						//			Gl Register Query Upload
						//
	@Override
	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[registerglregqueryR1]");

		String sql = "insert into [payout].[dbo].[registerglregqueryR1](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";

		jdbctemplate.update("update [payout].[dbo].[registerglregqueryR1] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertglquery_fileR1(sql, paramList);
	}

	@Override
	public void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("productcode", productcode);
		param.addValue("statcode", statcode);
		param.addValue("custindicato", custindicato);
		param.addValue("deathdate", deathdate);
		param.addValue("srcebus", srcebus);
		paramList.add(param);
	}
 
	@Override
	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[registerglregqueryR2]");

		String sql = "insert into [payout].[dbo].[registerglregqueryR2](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		
		jdbctemplate.update("update [payout].[dbo].[registerglregqueryR2] set upl_date = '"+today+"'");
		
		
		return registerUploadRepo.insertglquery_fileR2(sql, paramList);
	}

	@Override
	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList.add(param);
	}

 
	@Override
	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[registerglregqueryR3]");

		String sql = "insert into [payout].[dbo].[registerglregqueryR3](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		
		jdbctemplate.update("update [payout].[dbo].[registerglregqueryR3] set upl_date = '"+today+"'");
		
		
		return registerUploadRepo.insertglquery_fileR3(sql, paramList);
	}

	@Override
	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	 

	@Override
	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[registerglregqueryR4]");

		String sql = "insert into [payout].[dbo].[registerglregqueryR4](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		jdbctemplate.update("update [payout].[dbo].[registerglregqueryR4] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertglquery_fileR4(sql, paramList);
	}

	@Override
	public void insertglquery_fileR4(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[registerglregqueryR5]");

		String sql = "insert into [payout].[dbo].[registerglregqueryR5](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		jdbctemplate.update("update [payout].[dbo].[registerglregqueryR5] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertglquery_fileR5(sql, paramList);
	}

	@Override
	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	@Override
	public void insertCoiBaseFile(String policy, String type, String payoutDate, String month, String ttmprcNo,
			String lgivName, String reqnType, String clntNum, String bankAccKey, String ifsc, String bankKey,
			String rs1Name, String oStatus, String remarkOners, String finalRemarkOners, String originalNameRs1,
			String ipruRemark, String actionable, String iciciNonIcici, String nikitaRemark, String finalRemark,
			String navneetRemark, String reasonCodeNew, String reason, String callId1, String callId2,
			String recvdDateDateFormat, String callDesc, String epm, String repatStatus,
			String mandateDetachmentIpruConfirmationMailBy, String nameMismatchIpruRemark,
			String nameMismatchIpruConfirmationMailBy, String rs1NameDuplicate, String spoolName, String t_f,
			String nameStatus, String xxxx, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("policy", policy);
		param.addValue("type", type);
		param.addValue("payoutDate", payoutDate);
		param.addValue("month", month);
		param.addValue("ttmprcNo", ttmprcNo);
		param.addValue("lgivName", lgivName);
		param.addValue("reqnType", reqnType);
		param.addValue("clntNum", clntNum);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankKey", bankKey);
		param.addValue("rs1Name", rs1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRs1", originalNameRs1);
		param.addValue("ipruRemark", ipruRemark);
		param.addValue("actionable", actionable);
		param.addValue("iciciNonIcici", iciciNonIcici);
		param.addValue("nikitaRemark", nikitaRemark);
		param.addValue("finalRemark", finalRemark);
		param.addValue("navneetRemark", navneetRemark);
		param.addValue("reasonCodeNew", reasonCodeNew);
		param.addValue("reason", reason);
		param.addValue("callId1", callId1);
		param.addValue("callId2", callId2);
		param.addValue("recvdDateDateFormat", recvdDateDateFormat);
		param.addValue("callDesc", callDesc);
		param.addValue("epm", epm);
		param.addValue("repatStatus", repatStatus);
		param.addValue("mandateDetachmentIpruConfirmationMailBy", mandateDetachmentIpruConfirmationMailBy);
		param.addValue("nameMismatchIpruRemark", nameMismatchIpruRemark);
		param.addValue("nameMismatchIpruConfirmationMailBy", nameMismatchIpruConfirmationMailBy);
		param.addValue("rs1NameDuplicate", rs1NameDuplicate);
		param.addValue("spoolName", spoolName);
		param.addValue("t_f", t_f);
		param.addValue("nameStatus", nameStatus);
		param.addValue("xxxx", xxxx);

		paramList.add(param);

		
	}

	@Override
	public String insertCoiBaseFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterCoiBaseFile]");

		String sql = "insert into [payout].[dbo].[registerCoiBaseFile] (policy, type, payoutDate, month, ttmprcNo, lgivName, reqnType, clntNum, bankAccKey, ifsc, bankKey, rs1Name, oStatus, remarkOners, finalRemarkOners, originalNameRs1, ipruRemark, actionable, iciciNonIcici, nikitaRemark, finalRemark, navneetRemark, reasonCodeNew, reason, callId1, callId2, recvdDateDateFormat, callDesc, epm, repatStatus, mandateDetachmentIpruConfirmationMailBy, nameMismatchIpruRemark, nameMismatchIpruConfirmationMailBy, rs1NameDuplicate, spoolName, t_f, nameStatus, xxxx) " +
	             "values (:policy, :type, :payoutDate, :month, :ttmprcNo, :lgivName, :reqnType, :clntNum, :bankAccKey, :ifsc, :bankKey, :rs1Name, :oStatus, :remarkOners, :finalRemarkOners, :originalNameRs1, :ipruRemark, :actionable, :iciciNonIcici, :nikitaRemark, :finalRemark, :navneetRemark, :reasonCodeNew, :reason, :callId, :callid, :recvdDateDateFormat, :callDesc, :epm, :repatStatus, :mandateDetachmentIpruConfirmationMailBy, :nameMismatchIpruRemark, :nameMismatchIpruConfirmationMailBy, :rs1NameDuplicate, :spoolName, :t_f, :nameStatus, :xxxx)";

		jdbctemplate.update("update [payout].[dbo].[RegisterCoiBaseFile] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertCoiBaseFile(sql, paramList);
	}

	@Override
	public void insertRegisterStatus(String policyNo, String applicationNumber, String productCode, String policyStatus,
			String sacsTyp, String sacsCurBal, String userProfile, String datime, String todayDate, String ageing,
			String ageingBucket, String mode, String prn, String payDate, String authDate, String remark, String reason,
			String holdData, String callDesc, String ownership, String department, String callId, String baseNonBase,
			String ownershipStatus, List<MapSqlParameterSource> paramList) {
		
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("policyNo", policyNo);  
		param.addValue("applicationNumber", applicationNumber);  
		param.addValue("productCode", productCode);  
		param.addValue("policyStatus", policyStatus);  
		param.addValue("sacsTyp", sacsTyp);  
		param.addValue("sacsCurBal", sacsCurBal);  
		param.addValue("userProfile", userProfile);  
		param.addValue("datime", datime);  
		param.addValue("todayDate", todayDate);  
		param.addValue("ageing", ageing);  
		param.addValue("ageingBucket", ageingBucket);  
		param.addValue("mode", mode);  
		param.addValue("prn", prn);  
		param.addValue("payDate", payDate);  
		param.addValue("authDate", authDate);  
		param.addValue("remark", remark);  
		param.addValue("reason", reason);  
		param.addValue("holdData", holdData);  
		param.addValue("callDesc", callDesc);  
		param.addValue("ownership", ownership);  
		param.addValue("department", department);  
		param.addValue("callId", callId);  
		param.addValue("baseNonBase", baseNonBase);  
		param.addValue("ownershipStatus", ownershipStatus);  

		paramList.add(param);

 
	}

	@Override
	public String insertRegisterStatus(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterStatus]");

		String sql = "insert into [payout].[dbo].[RegisterStatus] " +
	             "(policyNo, applicationNumber, productCode, policyStatus, sacsTyp, sacsCurBal, userProfile, datime, " +
	             "todayDate, ageing, ageingBucket, mode, prn, payDate, authDate, remark, reason, holdData, callDesc, " +
	             "ownership, department, callId, baseNonBase, ownershipStatus) " +
	             "values (:policyNo, :applicationNumber, :productCode, :policyStatus, :sacsTyp, :sacsCurBal, :userProfile, " +
	             ":datime, :todayDate, :ageing, :ageingBucket, :mode, :prn, :payDate, :authDate, :remark, :reason, " +
	             ":holdData, :callDesc, :ownership, :department, :callId, :baseNonBase, :ownershipStatus)";

		jdbctemplate.update("update [payout].[dbo].[RegisterStatus] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertRegisterStatus(sql, paramList);
	}

	@Override
	public void insertRegisterLegalMIS(String recvdDate, String subType, String prodCode, String callId,
			String policyNo, String callSource, String callDesc, String days, String ageing, String recvdBy,
			String policyStatus, String glSuspense, String amount, String clientId, String clientName, String prn,
			String remark, String requirement, String accountNo, String ifscCode, String nmCode, String holdCallId,
			String notes, List<MapSqlParameterSource> paramList) {
		
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("recvdDate", recvdDate);
		param.addValue("subType", subType);
		param.addValue("prodCode", prodCode);
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("callSource", callSource);
		param.addValue("callDesc", callDesc);
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("recvdBy", recvdBy);
		param.addValue("policyStatus", policyStatus);
		param.addValue("glSuspense", glSuspense);
		param.addValue("amount", amount);
		param.addValue("clientId", clientId);
		param.addValue("clientName", clientName);
		param.addValue("prn", prn);
		param.addValue("remark", remark);
		param.addValue("requirement", requirement);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("nmCode", nmCode);
		param.addValue("holdCallId", holdCallId);
		param.addValue("notes", notes);


		paramList.add(param);

 
	}

	@Override
	public String insertRegisterLegalMIS(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[registerLegalMIS]");
		
		String sql = "insert into [payout].[dbo].[registerLegalMIS] " +
	             "(recvdDate, subType, prodCode, callId, policyNo, callSource, callDesc, days, ageing, recvdBy, " +
	             "policyStatus, glSuspense, amount, clientId, clientName, prn, remark, requirement, accountNo, " +
	             "ifscCode, nmCode, holdCallId, notes) " +
	             "values (:recvdDate, :subType, :prodCode, :callId, :policyNo, :callSource, :callDesc, :days, :ageing, " +
	             ":recvdBy, :policyStatus, :glSuspense, :amount, :clientId, :clientName, :prn, :remark, :requirement, " +
	             ":accountNo, :ifscCode, :nmCode, :holdCallId, :notes)";

		jdbctemplate.update("update [payout].[dbo].[registerLegalMIS] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertRegisterLegalMIS(sql, paramList);
	}

	@Override
	public void insertRegisterTOF(String callId, String holdDate, String tillDate, String ageing, String contractNo,
			String source, String callType, String subType, String recvdBy, String callDesc, String ownership,
			String department, List<MapSqlParameterSource> paramList) {
		
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("callId", callId);
		param.addValue("holdDate", holdDate);
		param.addValue("tillDate", tillDate);
		param.addValue("ageing", ageing);
		param.addValue("contractNo", contractNo);
		param.addValue("source", source);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("recvdBy", recvdBy);
		param.addValue("callDesc", callDesc);
		param.addValue("ownership", ownership);
		param.addValue("department", department);



		paramList.add(param);

 
	}

	@Override
	public String insertRegisterTOF(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterTOF]");
		
		String sql = "insert into [payout].[dbo].[RegisterTOF] (callId, holdDate, tillDate, ageing, contractNo, source, callType, subType, recvdBy, callDesc, ownership, department) " +
	             "values (:callId, :holdDate, :tillDate, :ageing, :contractNo, :source, :callType, :subType, :recvdBy, :callDesc, :ownership, :department)";

		jdbctemplate.update("update [payout].[dbo].[RegisterTOF] set upl_date = '"+today+"'");
		

		return registerUploadRepo.insertRegisterTOF(sql, paramList);
	}

	@Override
	public void uplRegisterIPL(String serialno, String date, String chequeno, String cleintno, String advisorno,
			String beneficiryname, String amount, String areacode, String branch, String oldchequeno, String address1,
			String address2, String address3, String city, String state, String pincode, String address4,
			String category, String cycle, String gross, String tds, String servicetax, String netamount, String date1,
			String creditaccount, String ifsccode, String utrno, String modeofpay, String status, String batchno,
			String paymentrefno, String prnnodebitnarrationreferanceno, String usercreditreferenc,
			String debitaccountno, String prn, String reciveddate, List<MapSqlParameterSource> paramList) {
	 
		MapSqlParameterSource param = new MapSqlParameterSource();

	    param.addValue("serialno", serialno);
	    param.addValue("date", date);
	    param.addValue("chequeno", chequeno);
	    param.addValue("cleintno", cleintno);
	    param.addValue("advisorno", advisorno);
	    param.addValue("beneficiryname", beneficiryname);
	    param.addValue("amount", amount);
	    param.addValue("areacode", areacode);
	    param.addValue("branch", branch);
	    param.addValue("oldchequeno", oldchequeno);
	    param.addValue("address1", address1);
	    param.addValue("address2", address2);
	    param.addValue("address3", address3);
	    param.addValue("city", city);
	    param.addValue("state", state);
	    param.addValue("pincode", pincode);
	    param.addValue("address4", address4);
	    param.addValue("category", category);
	    param.addValue("cycle", cycle);
	    param.addValue("gross", gross);
	    param.addValue("tds", tds);
	    param.addValue("servicetax", servicetax);
	    param.addValue("netamount", netamount);
	    param.addValue("date1", date1);
	    param.addValue("creditaccount", creditaccount);
	    param.addValue("ifsccode", ifsccode);
	    param.addValue("utrno", utrno);
	    param.addValue("modeofpay", modeofpay);
	    param.addValue("status", status);
	    param.addValue("batchno", batchno);
	    param.addValue("paymentrefno", paymentrefno);
	    param.addValue("prnnodebitnarrationreferanceno", prnnodebitnarrationreferanceno);
	    param.addValue("usercreditreferenc", usercreditreferenc);
	    param.addValue("debitaccountno", debitaccountno);
	    param.addValue("prn", prn);
	    param.addValue("reciveddate", reciveddate);

	    paramList.add(param);
	}

	@Override
	public String uplRegisterIPL(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterIPL]");
		
		String sql = "INSERT INTO [payout].[dbo].[RegisterIPL] " +
	            "(serialNo, date, chequeNo, clientNo, advisorNo, beneficiaryName, amount, areaCode, branch, oldChequeNo, " +
	            "address1, address2, address3, city, state, pincode, address4, category, cycle, gross, tds, serviceTax, " +
	            "netAmount, date2, creditAccount, ifscCode, utrNo, modeOfPay, status, batchNo, paymentRefNo, " +
	            "prnNoDebitNarrationRefNo, userCreditReference, debitAccountNo) " +
	            "VALUES (:serialno, :date, :chequeno, :cleintno, :advisorno, :beneficiryname, :amount, :areacode, :branch, :oldchequeno, " +
	            ":address1, :address2, :address3, :city, :state, :pincode, :address4, :category, :cycle, :gross, :tds, :servicetax, " +
	            ":netamount, :date1, :creditaccount, :ifsccode, :utrno, :modeofpay, :status, :batchno, :paymentrefno, " +
	            ":prnnodebitnarrationreferanceno, :usercreditreferenc, :debitaccountno)";

		jdbctemplate.update("update [payout].[dbo].[RegisterIPL] set upl_date = '"+today+"'");
		


		return registerUploadRepo.uplRegisterIPL(sql, paramList);
	}

		@Override
		public void insertRegisterMail(String rldgcoy, String sacsCode, String rldgPfx, String rldgAcct, String origCurr,
			String sacsTyp, String sacsCurBal, String userProfile, String jobName, String datime, String statCode,
			List<MapSqlParameterSource> paramList) {
	
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("rldgcoy", rldgcoy);
		param.addValue("sacsCode", sacsCode);
		param.addValue("rldgPfx", rldgPfx);
		param.addValue("rldgAcct", rldgAcct);
		param.addValue("origCurr", origCurr);
		param.addValue("sacsTyp", sacsTyp);
		param.addValue("sacsCurBal", sacsCurBal);
		param.addValue("userProfile", userProfile);
		param.addValue("jobName", jobName);
		param.addValue("datime", datime);
		param.addValue("statCode", statCode);

		paramList.add(param);

		
		
		}

		@Override
		public String insertRegisterMail(List<MapSqlParameterSource> paramList, HttpSession s) {
			
//			Date date = Calendar.getInstance().getTime();
//			DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
//			String today = Formatter.format(date);
		
			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[RegisterMailFile]");
		
		String sql = "INSERT INTO [payout].[dbo].[RegisterMailFile] " +
	             "(RLDGCOY, SACSCODE, RLDGPFX, RLDGACCT, ORIGCURR, SACSTYP, SACSCURBAL, USER_PROFILE, " +
	             "JOB_NAME, DATIME, STATCODE,[upl_date],[upl_name]) " +
	             "VALUES (:rldgcoy, :sacsCode, :rldgPfx, :rldgAcct, :origCurr, :sacsTyp, :sacsCurBal, :userProfile, " +
	             ":jobName, :datime, :statCode,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		
//		jdbctemplate.update("update [payout].[dbo].[RegisterMailFile] set upl_date = '"+today+"'");
		
		return registerUploadRepo.insertRegisterMail(sql, paramList);
	}

		@Override
		public void insertRegisterAging(String days, String ageing, List<MapSqlParameterSource> paramList) {
			MapSqlParameterSource param = new MapSqlParameterSource();
			param.addValue("days", days);
			param.addValue("ageing", ageing);
            paramList.add(param);
		}

		@Override
		public String insertRegisterAging(List<MapSqlParameterSource> paramList, HttpSession s) {
			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			jdbctemplate.update("truncate table [payout].[dbo].[tbl_RegisterAging]");
			String sql = "insert into [payout].[dbo].[tbl_RegisterAging] ( [Days],[Ageing],[upl_date],[upl_name]) "
					+ "values(:days,:ageing, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

			int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));


			return rowAff.toString();

		}


}
