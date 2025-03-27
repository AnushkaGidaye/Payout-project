package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ClientMergerUploadService {

 
	void insertconsoRawData(String policyNo, String type, Date maturitydate, String xx, Date recDate, String fy,
			String fileName, List<MapSqlParameterSource> paramList);

	String insertconsoRawData(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertCMConsoReportUpload(String payDate, String authDate, String clntNum, String reqnNo, String amount,
			String reqnType, String chdrNum, String ttmPrcNo, String sapName, String cntType, String pymtSurc,
			String bankAccKey, String ifsc, String bankDesc, String bankKey, String remark,
			List<MapSqlParameterSource> paramList);

	String insertCMConsoReportUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertCMCopyOfBaseUpload(String month, String policyNo, String applicationNo, String prodCode,
			String policyStatus, String payoutAmount, Date payoutDate, List<MapSqlParameterSource> paramList);

	String insertCMCopyOfBaseUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	String insertCMGCBConsoUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertCMGCBConsoUpload(String policyNo, List<MapSqlParameterSource> paramList);

	void insertCMGCBConsoPayoutUpload(String policyno, List<MapSqlParameterSource> paramList);

	String insertCMGCBConsoPayoutUpload(List<MapSqlParameterSource> paramList, HttpSession s);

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

	void insertCMEpmFileUpload(String custclient, String contractno, List<MapSqlParameterSource> paramList);

	String insertCMEpmFileUpload(List<MapSqlParameterSource> paramList, HttpSession s);

	void insertBaseConsolidateUpload(String applicationNumberGcb, String policyNoGcb, Date riskCommencementDate,
			double billingFrequency, String custFullName, String productCode, String policyStatus, double payoutAmount,
			Date payoutDate, String month, String customerClientNumber, Date firstIssuanceDate,
			String sourceOfBusiness, List<MapSqlParameterSource> paramList);

	String insertBaseConsolidateUpload(List<MapSqlParameterSource> paramList, HttpSession s);

}
