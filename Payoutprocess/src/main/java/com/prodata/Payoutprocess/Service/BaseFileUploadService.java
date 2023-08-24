package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface BaseFileUploadService {

	public String insertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);
	//--------------------------------------------------------------------------------------------------------------------------------------------
	
	public String insertbasicdepmfile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertBasicDepm(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertonersdata(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertonersdata(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String ibankuploadtime, String bankbenename,
			String bankstatus, String bankrefno, String bankremark, String namematchstatus, String finalstatus,
			String statusremarks, String finalstatusby, String finalstatustime, List<MapSqlParameterSource> list);

	public String exeQuery();

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertpayout_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayout_file(String contractno, Date maturitydate, String type, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertpayinpayout_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR1(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> list);

	public String insertpayinpayout_fileR2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> list);

	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> list);

	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR4(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> list);

	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertAnnuityFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAnnuityFile(String contractno, String repNum, String ApplicationNo, String regPay,
			String nextPayDate, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertNmCodeList(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertNmCodeList(String ifscCode, String NM_Code, List<MapSqlParameterSource> list);
}
