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

import com.prodata.Payoutprocess.Service.COIMISUploadService;
import com.prodata.Payoutprocess.repo.CoiMisUploadRepo;

@Service
public class CoiMisUploadServiceImpl implements COIMISUploadService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	CoiMisUploadRepo coiMisRepo;
	
	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
	String today = Formatter.format(date);
	
	@Override
	public void insertCpdEle(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnNo", reqnNo);
		param.addValue("amount", amount);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmPrcNo", ttmPrcNo);
		param.addValue("sapName", sapName);
		param.addValue("cntType", cntType);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankDesc", bankDesc);
		param.addValue("bankKey", bankKey);
		param.addValue("remark", remark);

		paramList.add(param);

	}

	@Override
	public String insertCpdEle(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[CoiMisCpdEle]");

		String sql = "INSERT INTO [payout].[dbo].[CoiMisCpdEle] (payDate, authDate, clntNum, reqnNo, amount, reqnType, chdrNum, ttmPrcNo, sapName, cntType, pymtSurc, bankAccKey, ifsc, bankDesc, bankKey, remark) "
				+ "VALUES (:payDate, :authDate, :clntNum, :reqnNo, :amount, :reqnType, :chdrNum, :ttmPrcNo, :sapName, :cntType, :pymtSurc, :bankAccKey, :ifsc, :bankDesc, :bankKey, :remark)";

		jdbctemplate.update("update [payout].[dbo].[CoiMisCpdEle] set upl_date = '"+today+"'");
		
		return coiMisRepo.coiMisRepo(sql, paramList);

	}

	//
	// Gl Register Query Upload
	//
	@Override
	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		

		jdbctemplate.update("truncate table [payout].[dbo].[COIMISglregqueryR1]");

		String sql = "insert into [payout].[dbo].[COIMISglregqueryR1](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";

		
		jdbctemplate.update("update [payout].[dbo].[COIMISglregqueryR1] set upl_date = '"+today+"'");
		
		return coiMisRepo.insertglquery_fileR1(sql, paramList);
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

		jdbctemplate.update("truncate table [payout].[dbo].[COIMISglregqueryR2]");

		String sql = "insert into [payout].[dbo].[COIMISglregqueryR2](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return coiMisRepo.insertglquery_fileR2(sql, paramList);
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

		jdbctemplate.update("truncate table [payout].[dbo].[COIMISglregqueryR3]");

		String sql = "insert into [payout].[dbo].[COIMISglregqueryR3](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return coiMisRepo.insertglquery_fileR3(sql, paramList);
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

		jdbctemplate.update("truncate table [payout].[dbo].[COIMISglregqueryR4]");

		String sql = "insert into [payout].[dbo].[COIMISglregqueryR4](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return coiMisRepo.insertglquery_fileR4(sql, paramList);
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

		jdbctemplate.update("truncate table [payout].[dbo].[COIMISglregqueryR5]");

		String sql = "insert into [payout].[dbo].[COIMISglregqueryR5](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return coiMisRepo.insertglquery_fileR5(sql, paramList);
	}

	@Override
	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	@Override
	public void insertCoiMisAnnuity(String chdrNum, String repnum, String applicationNo, String remark,
			String regPayFreq, String totAmnt, String newOldRemark, String nextPayDate, String custName,
			String clientId, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrNum", chdrNum);
		param.addValue("repnum", repnum);
		param.addValue("applicationNo", applicationNo);
		param.addValue("remark", remark);
		param.addValue("regPayFreq", regPayFreq);
		param.addValue("totAmnt", totAmnt);
		param.addValue("newOldRemark", newOldRemark);
		param.addValue("nextPayDate", nextPayDate);
		param.addValue("custName", custName);
		param.addValue("clientId", clientId);

		paramList.add(param);
	}

	@Override
	public String insertCoiMisAnnuity(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[CoiMisAnnuityBaseFile]");

		String sql = "INSERT INTO [payout].[dbo].[CoiMisAnnuityBaseFile] (chdrNum, repnum, applicationNo, remark, regPayFreq, totAmnt, newOldRemark, nextPayDate, custName, clientId) "
				+ "VALUES (:chdrNum, :repnum, :applicationNo, :remark, :regPayFreq, :totAmnt, :newOldRemark, :nextPayDate, :custName, :clientId)";
		
		jdbctemplate.update("update [payout].[dbo].[CoiMisAnnuityBaseFile] set upl_date = '"+today+"'");
		
		return coiMisRepo.insertCoiMisAnnuity(sql, paramList);
	}

	@Override
	public void insertCoiMisCordySpool(String reqnNo, String authDate, String clntNum, String payAmt, String tdsTot,
			String gross, String reqnType, String chdrNum, String lgivName, String lsurName, String cntType,
			String ctypeDes, String pymtSurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String pickedForDisbursal, String disbursalDate,
			String dmsBaseUploadFlag, String dmsDisbursalUploadFlag, String dmsRejectionUploadFlag,
			String dmsReverseUploadFlag, String dmsAirwayUploadFlag, String reversalStatus, String reversalPrn,
			String spaarcCallStatus, String bankPayType, String chequeSortingSeq, String disbursalFinalStatus,
			String bankAccKey, String rejectionReason, String sequenceNo, String exceptionRemarks,
			String samplingRemark, String dependentNo, String memberNo, String policyAdminSystem,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("reqnNo", reqnNo);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("payAmt", payAmt);
		param.addValue("tdsTot", tdsTot);
		param.addValue("gross", gross);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("lgivName", lgivName);
		param.addValue("lsurName", lsurName);
		param.addValue("cntType", cntType);
		param.addValue("ctypeDes", ctypeDes);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("paymentStatus", paymentStatus);
		param.addValue("payType", payType);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("exceptionStatus", exceptionStatus);
		param.addValue("pickedForDisbursal", pickedForDisbursal);
		param.addValue("disbursalDate", disbursalDate);
		param.addValue("dmsBaseUploadFlag", dmsBaseUploadFlag);
		param.addValue("dmsDisbursalUploadFlag", dmsDisbursalUploadFlag);
		param.addValue("dmsRejectionUploadFlag", dmsRejectionUploadFlag);
		param.addValue("dmsReverseUploadFlag", dmsReverseUploadFlag);
		param.addValue("dmsAirwayUploadFlag", dmsAirwayUploadFlag);
		param.addValue("reversalStatus", reversalStatus);
		param.addValue("reversalPrn", reversalPrn);
		param.addValue("spaarcCallStatus", spaarcCallStatus);
		param.addValue("bankPayType", bankPayType);
		param.addValue("chequeSortingSeq", chequeSortingSeq);
		param.addValue("disbursalFinalStatus", disbursalFinalStatus);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("rejectionReason", rejectionReason);
		param.addValue("sequenceNo", sequenceNo);
		param.addValue("exceptionRemarks", exceptionRemarks);
		param.addValue("samplingRemark", samplingRemark);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);

		paramList.add(param);

	}

	@Override
	public String insertCoiMisCordySpool(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		jdbctemplate.update("truncate table [payout].[dbo].[CoiMISCordysSpool]");

		String sql = "INSERT INTO [payout].[dbo].[CoiMISCordysSpool] (reqnNo, authDate, clntNum, payAmt, tdsTot, "
				+ "gross, reqnType, chdrNum, lgivName, lsurName, cntType, ctypeDes, pymtSurc, paymentRefNo, "
				+ "paymentStatus, payType, samplingStatus, exceptionStatus, pickedForDisbursal, disbursalDate, "
				+ "dmsBaseUploadFlag, dmsDisbursalUploadFlag, dmsRejectionUploadFlag, dmsReverseUploadFlag, "
				+ "dmsAirwayUploadFlag, reversalStatus, reversalPrn, spaarcCallStatus, bankPayType, chequeSortingSeq, "
				+ "disbursalFinalStatus, bankAccKey, rejectionReason, sequenceNo, exceptionRemarks, samplingRemark, "
				+ "dependentNo, memberNo, policyAdminSystem) "
				+ "VALUES (:reqnNo, :authDate, :clntNum, :payAmt, :tdsTot, :gross, :reqnType, :chdrNum, :lgivName, "
				+ ":lsurName, :cntType, :ctypeDes, :pymtSurc, :paymentRefNo, :paymentStatus, :payType, :samplingStatus, "
				+ ":exceptionStatus, :pickedForDisbursal, :disbursalDate, :dmsBaseUploadFlag, :dmsDisbursalUploadFlag, "
				+ ":dmsRejectionUploadFlag, :dmsReverseUploadFlag, :dmsAirwayUploadFlag, :reversalStatus, :reversalPrn, "
				+ ":spaarcCallStatus, :bankPayType, :chequeSortingSeq, :disbursalFinalStatus, :bankAccKey, :rejectionReason, "
				+ ":sequenceNo, :exceptionRemarks, :samplingRemark, :dependentNo, :memberNo, :policyAdminSystem)";

		jdbctemplate.update("update [payout].[dbo].[CoiMISCordysSpool] set upl_date = '"+today+"'");
		
		return coiMisRepo.insertCoiMisCordySpool(sql, paramList);
	}

	@Override
	public String insertCoiMisReversalReprocess(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);
		
		

		jdbctemplate.update("truncate table [payout].[dbo].[CoiMisReversalReprocess]");

		String sql = "INSERT INTO [payout].[dbo].[CoiMisReversalReprocess] (reqnNo, caseDate, spoolDate, spoolName, reversalRecDate, " +
	             "reversalDownloadTime, authDate, chdrNum, ttmPrcNo, policyStatus, productCode, clntNum, payAmt, " +
	             "pymtSurc, reqnType, customerName, bankAccKey, ifscCode, cntType, ctypeDes, disbursalFinalStatus, " +
	             "exceptionRemark, samplingRemark, assigneeName, deathCase, mwpa, remark, epmCallLog, epmCallDis, " +
	             "paymentType, callId, reason, approvalByIpru, newAcNumber, newIfscCode, nmCode, mode, oneRsName, " +
	             "finalRemark, holdFile, ipru, samplingDiscrepancy, delayRemark, paymentCreationDate, reprocessPrn, " +
	             "chequeReprocessing, chequeReprocessingPrn, baseNonBase, delayReason) " +
	             "VALUES (:reqnNo, :caseDate, :spoolDate, :spoolName, :reversalRecDate, :reversalDownloadTime, :authDate, " +
	             ":chdrNum, :ttmPrcNo, :policyStatus, :productCode, :clntNum, :payAmt, :pymtSurc, :reqnType, :customerName, " +
	             ":bankAccKey, :ifscCode, :cntType, :ctypeDes, :disbursalFinalStatus, :exceptionRemark, :samplingRemark, " +
	             ":assigneeName, :deathCase, :mwpa, :remark, :epmCallLog, :epmCallDis, :paymentType, :callId, :reason, " +
	             ":approvalByIpru, :newAcNumber, :newIfscCode, :nmCode, :mode, :oneRsName, :finalRemark, :holdFile, :ipru, " +
	             ":samplingDiscrepancy, :delayRemark, :paymentCreationDate, :reprocessPrn, :chequeReprocessing, " +
	             ":chequeReprocessingPrn, :baseNonBase, :delayReason)";

		jdbctemplate.update("update [payout].[dbo].[CoiMisReversalReprocess] set upl_date = '"+today+"'");
		
		return coiMisRepo.insertCoiMisCordySpool(sql, paramList);
	}

	@Override
	public void insertCoiMisReversalReprocess(String reqnNo, String caseDate, String spoolDate, String spoolName,
			String reversalRecDate, String reversalDownloadTime, String authDate, String chdrNum, String ttmPrcNo,
			String policyStatus, String productCode, String clntNum, String payAmt, String pymtSurc, String reqnType,
			String customerName, String bankAccKey, String ifscCode, String cntType, String ctypeDes,
			String disbursalFinalStatus, String exceptionRemark, String samplingRemark, String assigneeName,
			String deathCase, String mwpa, String remark, String epmCallLog, String epmCallDis, String paymentType,
			String callId, String reason, String approvalByIpru, String newAcNumber, String newIfscCode, String nmCode,
			String mode, String oneRsName, String finalRemark, String holdFile, String ipru, String samplingDiscrepancy,
			String delayRemark, String paymentCreationDate, String reprocessPrn, String chequeReprocessing,
			String chequeReprocessingPrn, String baseNonBase, String delayReason,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("reqnNo", reqnNo);
		param.addValue("caseDate", caseDate);
		param.addValue("spoolDate", spoolDate);
		param.addValue("spoolName", spoolName);
		param.addValue("reversalRecDate", reversalRecDate);
		param.addValue("reversalDownloadTime", reversalDownloadTime);
		param.addValue("authDate", authDate);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmPrcNo", ttmPrcNo);
		param.addValue("policyStatus", policyStatus);
		param.addValue("productCode", productCode);
		param.addValue("clntNum", clntNum);
		param.addValue("payAmt", payAmt);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("reqnType", reqnType);
		param.addValue("customerName", customerName);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifscCode", ifscCode);
		param.addValue("cntType", cntType);
		param.addValue("ctypeDes", ctypeDes);
		param.addValue("disbursalFinalStatus", disbursalFinalStatus);
		param.addValue("exceptionRemark", exceptionRemark);
		param.addValue("samplingRemark", samplingRemark);
		param.addValue("assigneeName", assigneeName);
		param.addValue("deathCase", deathCase);
		param.addValue("mwpa", mwpa);
		param.addValue("remark", remark);
		param.addValue("epmCallLog", epmCallLog);
		param.addValue("epmCallDis", epmCallDis);
		param.addValue("paymentType", paymentType);
		param.addValue("callId", callId);
		param.addValue("reason", reason);
		param.addValue("approvalByIpru", approvalByIpru);
		param.addValue("newAcNumber", newAcNumber);
		param.addValue("newIfscCode", newIfscCode);
		param.addValue("nmCode", nmCode);
		param.addValue("mode", mode);
		param.addValue("oneRsName", oneRsName);
		param.addValue("finalRemark", finalRemark);
		param.addValue("holdFile", holdFile);
		param.addValue("ipru", ipru);
		param.addValue("samplingDiscrepancy", samplingDiscrepancy);
		param.addValue("delayRemark", delayRemark);
		param.addValue("paymentCreationDate", paymentCreationDate);
		param.addValue("reprocessPrn", reprocessPrn);
		param.addValue("chequeReprocessing", chequeReprocessing);
		param.addValue("chequeReprocessingPrn", chequeReprocessingPrn);
		param.addValue("baseNonBase", baseNonBase);
		param.addValue("delayReason", delayReason);
 
		paramList.add(param);

	}

}
