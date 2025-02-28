package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface COIMISUploadService {

	void insertCpdEle(String payDate, String authDate, String clntNum, String reqnNo, String amount, String reqnType,
			String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc, String bankAccKey,
			String ifsc, String bankDesc, String bankKey, String remark, List<MapSqlParameterSource> paramList);

	String insertCpdEle(List<MapSqlParameterSource> paramList, HttpSession s);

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

 
	void insertCoiMisAnnuity(String chdrNum, String repnum, String applicationNo, String remark, String regPayFreq,
			String totAmnt, String newOldRemark, String nextPayDate, String custName, String clientId,
			List<MapSqlParameterSource> paramList);

	String insertCoiMisAnnuity(List<MapSqlParameterSource> paramList, HttpSession s);

	 
	void insertCoiMisCordySpool(String reqnNo, String authDate, String clntNum, String payAmt, String tdsTot,
			String gross, String reqnType, String chdrNum, String lgivName, String lsurName, String cntType,
			String ctypeDes, String pymtSurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String pickedForDisbursal, String disbursalDate,
			String dmsBaseUploadFlag, String dmsDisbursalUploadFlag, String dmsRejectionUploadFlag,
			String dmsReverseUploadFlag, String dmsAirwayUploadFlag, String reversalStatus, String reversalPrn,
			String spaarcCallStatus, String bankPayType, String chequeSortingSeq, String disbursalFinalStatus,
			String bankAccKey, String rejectionReason, String sequenceNo, String exceptionRemarks,
			String samplingRemark, String dependentNo, String memberNo, String policyAdminSystem,List<MapSqlParameterSource> paramList);

	String insertCoiMisCordySpool(List<MapSqlParameterSource> paramList, HttpSession s);

	String insertCoiMisReversalReprocess(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertCoiMisReversalReprocess(String reqnNo, String caseDate, String spoolDate, String spoolName,
			String reversalRecDate, String reversalDownloadTime, String authDate, String chdrNum, String ttmPrcNo,
			String policyStatus, String productCode, String clntNum, String payAmt, String pymtSurc, String reqnType,
			String customerName, String bankAccKey, String ifscCode, String cntType, String ctypeDes,
			String disbursalFinalStatus, String exceptionRemark, String samplingRemark, String assigneeName,
			String deathCase, String mwpa, String remark, String epmCallLog, String epmCallDis, String paymentType,
			String callId, String reason, String approvalByIpru, String newAcNumber, String newIfscCode, String nmCode,
			String mode, String oneRsName, String finalRemark, String holdFile, String ipru, String samplingDiscrepancy,
			String delayRemark, String paymentCreationDate, String reprocessPrn, String chequeReprocessing,
			String chequeReprocessingPrn, String baseNonBase, String delayReason,
			List<MapSqlParameterSource> paramList);

}
