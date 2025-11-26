package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface RegisterUploadService {

	void insertChqRpsMIS(String date, String recvdDate, String subType, String callCategory, String callId,
			String policyNo, String callSource, String policyStatus, String location1, String state, String callDesc,
			String days, String ageing, String tatStatus, String recvdBy, String callSourceRef, String productCode,
			String ownership, String status, String discrepancyTag, String newPrn, String accountNo, String ifscCode,
			String nmCode, String mode, String clientNo, String name, String assigneeName, String assigneeId,
			String oPrn, String chqNo, String paymentDate, String paymentAmount, String status2, String pymntReason,
			String repatAlert, String rs1CreditRemarks, String rs1CheckingName, String indicator, String hold,
			String holdCallId, String callIdRef, String callDescRef, String department,
			List<MapSqlParameterSource> paramList);

	String insertChqRpsMIS(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertRegisterbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> paramList);

	String inserRegistertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	String insertglquery_fileR2(List<MapSqlParameterSource> paramList1, HttpSession s);

	void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList2);

	String insertglquery_fileR3(List<MapSqlParameterSource> paramList2, HttpSession s);

	void insertglquery_fileR4(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> paramList3);

	String insertglquery_fileR4(List<MapSqlParameterSource> paramList3, HttpSession s);

	void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList4);

	String insertglquery_fileR5(List<MapSqlParameterSource> paramList4, HttpSession s);

	void insertCoiBaseFile(String policy, String type, String payoutDate, String month, String ttmprcNo,
			String lgivName, String reqnType, String clntNum, String bankAccKey, String ifsc, String bankKey,
			String rs1Name, String oStatus, String remarkOners, String finalRemarkOners, String originalNameRs1,
			String ipruRemark, String actionable, String iciciNonIcici, String nikitaRemark, String finalRemark,
			String navneetRemark, String reasonCodeNew, String reason, String callId1, String callId2,
			String recvdDateDateFormat, String callDesc, String epm, String repatStatus,
			String mandateDetachmentIpruConfirmationMailBy, String nameMismatchIpruRemark,
			String nameMismatchIpruConfirmationMailBy, String rs1NameDuplicate, String spoolName, String t_f,
			String nameStatus, String xxxx, List<MapSqlParameterSource> paramList);

	String insertCoiBaseFile(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertRegisterStatus(String policyNo, String applicationNumber, String productCode, String policyStatus,
			String sacsTyp, String sacsCurBal, String userProfile, String datime, String todayDate, String ageing,
			String ageingBucket, String mode, String prn, String payDate, String authDate, String remark, String reason,
			String holdData, String callDesc, String ownership, String department, String callId, String baseNonBase,
			String ownershipStatus, List<MapSqlParameterSource> paramList);

	String insertRegisterStatus(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertRegisterLegalMIS(String recvdDate, String subType, String prodCode, String callId, String policyNo,
			String callSource, String callDesc, String days, String ageing, String recvdBy, String policyStatus,
			String glSuspense, String amount, String clientId, String clientName, String prn, String remark,
			String requirement, String accountNo, String ifscCode, String nmCode, String holdCallId, String notes,
			List<MapSqlParameterSource> paramList);

	String insertRegisterLegalMIS(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertRegisterTOF(String callId, String holdDate, String tillDate, String ageing, String contractNo,
			String source, String callType, String subType, String recvdBy, String callDesc, String ownership,
			String department, List<MapSqlParameterSource> paramList);

	String insertRegisterTOF(List<MapSqlParameterSource> paramList, HttpSession s);

	void uplRegisterIPL(String serialno, String date, String chequeno, String cleintno, String advisorno,
			String beneficiryname, String amount, String areacode, String branch, String oldchequeno, String address1,
			String address2, String address3, String city, String state, String pincode, String address4,
			String category, String cycle, String gross, String tds, String servicetax, String netamount, String date1,
			String creditaccount, String ifsccode, String utrno, String modeofpay, String status, String batchno,
			String paymentrefno, String prnnodebitnarrationreferanceno, String usercreditreferenc,
			String debitaccountno, String prn, String reciveddate, List<MapSqlParameterSource> paramList);

	String uplRegisterIPL(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertRegisterMail(String rldgcoy, String sacsCode, String rldgPfx, String rldgAcct, String origCurr,
			String sacsTyp, String sacsCurBal, String userProfile, String jobName, String datime, String statCode,
			List<MapSqlParameterSource> paramList);

	String insertRegisterMail(List<MapSqlParameterSource> paramList, HttpSession s);

	
	public void insertRegisterAging(String days, String ageing, List<MapSqlParameterSource> paramList);

	public String insertRegisterAging(List<MapSqlParameterSource> paramList, HttpSession s);

	
	
	
}
