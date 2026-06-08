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

import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
public class BaseFileUploadServiceImpl implements BaseFileUploadService {

	private static final Object proposer_client_id = null;

	@Autowired
	BaseFileUploadRepo companyinitiateduplrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Override
	public void insertbasicd_file_Annuity(String contractno, String customerclientno, String custfullname,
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
	public String insertbasicd_file_Annuity(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[Annuity_basic_d]");

		String sql = "insert into [payout].[dbo].[Annuity_basic_d](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
		return companyinitiateduplrepo.insertbasicd_file_Annuity(sql, paramList);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[basic_d]");

		String sql = "insert into [payout].[dbo].[basic_d](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
		return companyinitiateduplrepo.insertbasicd_file(sql, paramList);
	}

	@Override
	public void insertbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("customerclientno", customerclientno);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("applicationno", applicationno);
		paramList.add(param);
	}

	
	
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertbasicd04_file(List<MapSqlParameterSource> paramList, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[basic_d04]");

		String sql = "insert into [payout].[dbo].[basic_d04](contractno,customerclientno,custfullname,policystatus,applicationno,upl_date,upl_name) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertbasicd04_file(sql, paramList);
	}

	@Override
	public void insertbasicd04_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("customerclientno", customerclientno);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("applicationno", applicationno);
		paramList.add(param);
	}

	
	
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertbasicdepmfile(List<MapSqlParameterSource> paramList, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[tbl_BasicDepm]");

		String sql = "insert into [payout].[dbo].[tbl_BasicDepm](contractNo,CustomerClientNo,CustFullName,policyStatus,applicationNo,upl_date,upl_name) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertbasicdepmfile(sql, paramList);
	}

	@Override
	public void insertBasicDepm(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("customerclientno", customerclientno);
		param.addValue("custfullname", custfullname);
		param.addValue("policystatus", policystatus);
		param.addValue("applicationno", applicationno);
		paramList.add(param);
	}

	// --------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertAnnuityemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}

	@Override
	public String insertAnnuityemp_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[Annuity_emp]");

		String sql = "insert into [payout].[dbo].[Annuity_emp](policyno,callid,calltype,subtype,calldesc,recvdate) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate)";
		return companyinitiateduplrepo.insertAnnuityemp_file(sql, paramList);
	}

	@Override
	public void insertemp_fileT3(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}

	@Override
	public String insertemp_fileT03(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		
        jdbctemplate.update("insert into [payout].[dbo].[Bkup_EPMT30] select * from [payout].[dbo].[EPMT30]");
		
		jdbctemplate.update("truncate table [payout].[dbo].[EPMT30]");

		String sql = "insert into [payout].[dbo].[EPMT30](policyno,callid,calltype,subtype,calldesc,recvdate) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate)";
		return companyinitiateduplrepo.insertemp_fileT3(sql, paramList);
	}

	
	@Override
	public void insertemp_fileT04(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}

	@Override
	public String insertemp_fileT04(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
        jdbctemplate.update("insert into [payout].[dbo].[Bkup_EPMT04] select * from [payout].[dbo].[EPMT04]");
		
		jdbctemplate.update("truncate table [payout].[dbo].[EPMT04]");

		String sql = "insert into [payout].[dbo].[EPMT04](policyno,callid,calltype,subtype,calldesc,recvdate,upl_date,upl_name) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertemp_fileT04(sql, paramList);
	}

	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	
	@Override
	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[emp]");

		String sql = "insert into [payout].[dbo].[emp](policyno,callid,calltype,subtype,calldesc,recvdate,upl_date,upl_name) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertemp_file(sql, paramList);
	}

	@Override
	public void insertemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}


	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertonersdata(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[onersdata]");

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[onersdata](policyno,lifeasianame,accountno,ifsccode,paymentreason,uploadedby,uploadedon,ibankuploadtime,bankbenename,bankstatus,bankrefno,bankremark,namematchstatus,finalstatus,statusremarks,finalstatusby,finalstatustime,upl_date,upl_name) values(:policyno,:lifeasianame,:accountno,:ifsccode,:paymentreason,:uploadedby,:uploadedon,:ibankuploadtime,:bankbenename,:bankstatus,:bankrefno,:bankremark,:namematchstatus,:finalstatus,:statusremarks,:finalstatusby,:finalstatustime,'"
				+ today + "',('" + username + "'))";
		return companyinitiateduplrepo.insertonersdata(sql, paramList);
		

	}
	
	

	@Override
	public void insertonersdata(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String ibankuploadtime, String bankbenename,
			String bankstatus, String bankrefno, String bankremark, String namematchstatus, String finalstatus,
			String statusremarks, String finalstatusby, String finalstatustime, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("lifeasianame", lifeasianame);
		param.addValue("accountno", accountno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("paymentreason", paymentreason);
		param.addValue("uploadedby", uploadedby);
		param.addValue("uploadedon", uploadedon);
		param.addValue("ibankuploadtime", ibankuploadtime);
		param.addValue("bankbenename", bankbenename);
		param.addValue("bankstatus", bankstatus);
		param.addValue("bankrefno", bankrefno);
		param.addValue("bankremark", bankremark);
		param.addValue("namematchstatus", namematchstatus);
		param.addValue("finalstatus", finalstatus);
		param.addValue("statusremarks", statusremarks);
		param.addValue("finalstatusby", finalstatusby);
		param.addValue("finalstatustime", finalstatustime);
		paramList.add(param);
	}


	@Override
	public String exeQuery() {

		jdbctemplate.update(
				"update a set a.onersaccno=b.accountno,a.onersifsc=b.ifsccode,a.onersname=b.bankbenname,a.bankstatus=b.bankstatus,a.bankremarks=b.bankremarks FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[onersconso] b where a.bankaccno=b.accountno");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set clientName_modify=clientname where clientName_modify is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set oneRsName_modify=onersname where oneRsName_modify is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [clientName_modify] = LOWER([clientName_modify]) where [clientName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [oneRsName_modify] = LOWER([oneRsName_modify]) where [oneRsName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set onersstatus = 'One Rs Not Found' where onersname is NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [clientName_modify] = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([clientName_modify], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where [clientName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [oneRsName_modify] = replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace(replace([oneRsName_modify], '!', ''), '@', ''), '#', ''), '$', ''), '%', ''), '^', '') , '&', ''),'*', ''), '(', ''), ')', ''), '.', ''), ',', ''), '/', ''), '?', ''), ':', ''), ';', ''), ':', '') , '-', ''), '+', ''),'=', ''), '{', ''), '}', ''), '.....', ''), '..', ''), '...', ''), '....', ''), '&amp', '') where [oneRsName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [oneRsName_modify] = SUBSTRING([oneRsName_modify],4,LEN([oneRsName_modify])-1) where ([oneRsName_modify] like 'mrs%') and [oneRsName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [oneRsName_modify] = SUBSTRING([oneRsName_modify],3,LEN([oneRsName_modify])-1) where ([oneRsName_modify] like 'mr%' OR [oneRsName_modify] like 'ms%') and [oneRsName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set [oneRsName_modify] = SUBSTRING([oneRsName_modify],5,LEN([oneRsName_modify])-1) where ([oneRsName_modify] like 'miss%') and [oneRsName_modify] is NOT NULL");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set onersstatus = 'One Rs Ok' , namediscripancy='Name Match' ,status = 'Process',CurrentStatus='OK TO PROCESS' where [clientName_modify] = [oneRsName_modify]");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set onersstatus = 'Need To Be Check' , CurrentStatus='NEED TO BE CHECK' where [oneRsName_modify] = 'NA'");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set onersstatus ='Partial OK' , CurrentStatus='PARTIAL OK' WHERE (SUBSTRING([clientName_modify],LEN([clientName_modify])-5,LEN([clientName_modify])) = SUBSTRING([oneRsName_modify],LEN([oneRsName_modify])-5,LEN([oneRsName_modify])) or SUBSTRING([clientName_modify],0,7) = SUBSTRING([oneRsName_modify],0,7) or SUBSTRING([oneRsName_modify],0,LEN([oneRsName_modify])/2) = SUBSTRING([clientName_modify],0,LEN([clientName_modify])/2)) and onersstatus is NULL");
		jdbctemplate.update("update [payout].[dbo].[sru_FileName] set flag='N' where fileName='Re1RepositoryMIS'");

		return null;
	}
    // -------------------------------------------------------------------------------------------------------------------------------------------
	
	@Override
	public String insertpayout_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[payoutfile](contractno,maturitydate,type,Amount,T04_DueDate,upl_date,upl_name,flag) values(:contractno,:maturitydate,:type,:amount,:maturitydate,'"
				+ today + "',('" + username + "'),'Y')";
		return companyinitiateduplrepo.insertpayout_file(sql, paramList);
	}

	@Override
	public void insertpayout_file(String contractno, Date maturitydate, String type,String amount,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("maturitydate", maturitydate);
		param.addValue("type", type);
		param.addValue("deuDate", maturitydate);
        param.addValue("amount", amount);
		paramList.add(param);
	}

	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertpayout30_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[tbl_payoutfileT30](contractno,maturitydate,type,Amount,T30_DueDate,upl_date,upl_name,T30_Flag,T30_flag2) values(:contractno,:maturitydate,:type,:amount,:maturitydate,'"
				+ today + "',('" + username + "'),'Y','Y')";
		return companyinitiateduplrepo.insertpayout30_file(sql, paramList);
	}

	@Override
	public void insertpayout30_file(String contractno, Date maturitydate, String type, String amount,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("maturitydate", maturitydate);
		param.addValue("type", type);
		param.addValue("deuDate", maturitydate);
        param.addValue("amount", amount);
		paramList.add(param);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertpayinpayout_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR1]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR1](contractno,mandateref,reqntype,effdate,bankacc,bankaccno,mandatestatus,modify_banckAccNo) values(:contractno,:mandateref,:reqntype,:effdate,:bankacc,:bankaccno,:mandatestatus,:modify_banckAccNo)";
		return companyinitiateduplrepo.insertpayinpayout_fileR1(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR1(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("mandateref", mandateref);
		param.addValue("reqntype", reqntype);
		param.addValue("effdate", effdate);
		param.addValue("bankacc", bankacc);
		param.addValue("bankaccno", bankaccno);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("modify_banckAccNo", bankaccno.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertpayinpayout_fileR1T04(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR1T04]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR1T04](contractno,mandateref,reqntype,effdate,bankacc,bankaccno,mandatestatus,modify_banckAccNo,upl_date,upl_name) values(:contractno,:mandateref,:reqntype,:effdate,:bankacc,:bankaccno,:mandatestatus,:modify_banckAccNo,(SELECT CAST( GETDATE() AS Date )),('"	+ username + "'))";
		return companyinitiateduplrepo.insertpayinpayout_fileR1(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR1T04(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("mandateref", mandateref);
		param.addValue("reqntype", reqntype);
		param.addValue("effdate", effdate);
		param.addValue("bankacc", bankacc);
		param.addValue("bankaccno", bankaccno);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("modify_banckAccNo", bankaccno.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------


	@Override
	public String insertpayinpayout_fileR2T04(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR2T04]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR2T04](chdrnum,bankacckey,bankkey,effdate,mandatestatus,mandateref,facthous,ifsc,modify_banckAccNo,upl_date,upl_name) values(:chdrnum,:bankacckey,:bankkey,:effdate,:mandatestatus,:mandateref,:facthous,:ifsc,:modify_banckAccNo,(SELECT CAST( GETDATE() AS Date )),('"	+ username + "'))";
		return companyinitiateduplrepo.insertpayinpayout_fileR2(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR2T04(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankkey", bankkey);
		param.addValue("effdate", effdate);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("mandateref", mandateref);
		param.addValue("facthous", facthous);
		param.addValue("ifsc", ifsc);
		param.addValue("modify_banckAccNo", bankacckey.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String insertpayinpayout_fileR2(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR2]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR2](chdrnum,bankacckey,bankkey,effdate,mandatestatus,mandateref,facthous,ifsc,modify_banckAccNo) values(:chdrnum,:bankacckey,:bankkey,:effdate,:mandatestatus,:mandateref,:facthous,:ifsc,:modify_banckAccNo)";
		return companyinitiateduplrepo.insertpayinpayout_fileR2(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR2(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankkey", bankkey);
		param.addValue("effdate", effdate);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("mandateref", mandateref);
		param.addValue("facthous", facthous);
		param.addValue("ifsc", ifsc);
		param.addValue("modify_banckAccNo", bankacckey.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR1_Annuity(String contractno, String productcode, String statcode,
			String custindicato, String deathdate, String srcebus, List<MapSqlParameterSource> paramList) {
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
	public String insertglquery_fileR1_Annuity(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityglregqueryR1]");

		String sql = "insert into [payout].[dbo].[AnnuityglregqueryR1](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return companyinitiateduplrepo.insertglquery_fileR1_Annuity(sql, paramList);
	}

	@Override
	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1]");

		String sql = "insert into [payout].[dbo].[glregqueryR1](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return companyinitiateduplrepo.insertglquery_fileR1(sql, paramList);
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
	public void insertglquery_fileR2_Annuity(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList1.add(param);
	}

	@Override
	public String insertglquery_fileR2_Annuity(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityglregqueryR2]");

		String sql = "insert into [payout].[dbo].[AnnuityglregqueryR2](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return companyinitiateduplrepo.insertglquery_fileR2_Annuity(sql, paramList1);
	}

	@Override
	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2]");

		String sql = "insert into [payout].[dbo].[glregqueryR2](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return companyinitiateduplrepo.insertglquery_fileR2(sql, paramList);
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
	public void insertglquery_fileR3_Annuity(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3_Annuity(List<MapSqlParameterSource> paramList2, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityglregqueryR3]");

		String sql = "insert into [payout].[dbo].[AnnuityglregqueryR3](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR3_Annuity(sql, paramList2);
	}

	@Override
	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3]");

		String sql = "insert into [payout].[dbo].[glregqueryR3](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR3(sql, paramList);
	}

	@Override
	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	@Override
	public void insertglquery_fileR4_Annuity(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4_Annuity(List<MapSqlParameterSource> paramList3, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityglregqueryR4]");

		String sql = "insert into [payout].[dbo].[AnnuityglregqueryR4](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return companyinitiateduplrepo.insertglquery_fileR4_Annuity(sql, paramList3);
	}

	@Override
	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4]");

		String sql = "insert into [payout].[dbo].[glregqueryR4](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return companyinitiateduplrepo.insertglquery_fileR4(sql, paramList);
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
	public void insertglquery_fileR5_Annuity(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5_Annuity(List<MapSqlParameterSource> paramList4, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityglregqueryR5]");

		String sql = "insert into [payout].[dbo].[AnnuityglregqueryR5](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR5_Annuity(sql, paramList4);
	}

	@Override
	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5]");

		String sql = "insert into [payout].[dbo].[glregqueryR5](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR5(sql, paramList);
	}

	@Override
	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList.add(param);
	}

	@Override
	public void insert_Annuity_Basefile(String chdrunm, String repNum, String applicationNo, String remark,
			String regPayRef, String totalAmt, String remark2, String nextPayDate,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrunm", chdrunm);
		param.addValue("repNum", repNum);
		param.addValue("applicationNo", applicationNo);
		param.addValue("remark", remark);
		param.addValue("regPayRef", regPayRef);
		param.addValue("totalAmt", totalAmt);
		param.addValue("remark2", remark2);
		param.addValue("nextPayDate", nextPayDate);

		paramList.add(param);
	}

	@Override
	public String insert_Annuity_Basefile(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[AnnuityBaseFile]");

		String sql = "insert into [payout].[dbo].[AnnuityBaseFile](chdrunm,repNum,applicationNo,remark,regPayRef,totalAmt,remark2,nextPayDate) \r\n"
				+ " values	(:chdrunm,:repNum,:applicationNo,:remark,:regPayRef,:totalAmt,:remark2,:nextPayDate)";
		return companyinitiateduplrepo.insert_Annuity_Basefile(sql, paramList);
	}

	@Override
	public void insertAnnutiyIApayoutUpl(String contractNo, String seqno, String clntnum, String mandateRefNo,
			String reqntype, String effectiveDate, String currto, String bankAcc, String bankAccountNo, String crdtCard,
			String datefrm, String mandateStatus, String ddpayloc, String anncardno, String chgdte, String currCode,
			String description, String datime, String zinpusr, String createDate, String updateDate, String createdBy,
			String recordKey, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("seqno", seqno);
		param.addValue("clntnum", clntnum);
		param.addValue("mandateRefNo", mandateRefNo);
		param.addValue("reqntype", reqntype);
		param.addValue("effectiveDate", effectiveDate);
		param.addValue("currto", currto);
		param.addValue("bankAcc", bankAcc);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("crdtCard", crdtCard);
		param.addValue("datefrm", datefrm);
		param.addValue("mandateStatus", mandateStatus);
		param.addValue("ddpayloc", ddpayloc);
		param.addValue("anncardno", anncardno);
		param.addValue("chgdte", chgdte);
		param.addValue("currCode", currCode);
		param.addValue("description", description);
		param.addValue("datime", datime);
		param.addValue("zinpusr", zinpusr);
		param.addValue("createDate", createDate);
		param.addValue("updateDate", updateDate);
		param.addValue("createdBy", createdBy);
		param.addValue("recordKey", recordKey);

		paramList.add(param);
	}

	@Override
	public String insertAnnutiyIApayoutUpl(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[IA_Payout_Query]");

		String sql = "insert into [payout].[dbo].[IA_Payout_Query]([contractno],[seqno] ,[clntnum] ,[mandateRefNo] ,[reqntype] ,[effectiveDate] ,[currto] ,[bankAcc] ,[bankAccNo] ,[crdtcard] ,[datefrm] ,[mandateStatus] ,[ddpayloc] ,[anncardno] ,[chgdte] ,[currcode] ,[description] ,[datime] ,[zinpusr] ,[createDate] ,[updateDate] ,[createdBy] ,[recordKey])\r\n"
				+ "values(:contractNo,:seqno,:clntnum,:mandateRefNo,:reqntype,:effectiveDate,:currto,:bankAcc,:bankAccountNo,:crdtCard,:datefrm,:mandateStatus,"
				+ ":ddpayloc,:anncardno,:chgdte,:currCode,:description,:datime,:zinpusr,:createDate,:updateDate,:createdBy,:recordKey)";
		return companyinitiateduplrepo.insertAnnutiyIApayoutUpl(sql, paramList);
	}
	
	@Override
	public void insertAnnuity0430Upload(

	String seqNo, String payDate, String authDate, String clntnum, String reqnno,
	String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno,
	String salutl, String lgivname, String lsurname,

	String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
	String landmark, String cltpcode, String rmblphone,
	String stdhome01, String stdhome02, String homeph01, String homeph02,

	String description, String cnttype, String ctypedes, String agntnum,
	String aggivname, String agsurname,

	String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
	String lndmark, String pcode,

	String grossprem, String pmiscchg, String sduty, String asgnind,
	String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

	String rstaFlag, String rinternet, String emailoff,
	String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
	String agemailoff, String pymtsurc,

	String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
	String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

	String forAttOf, String netamt, String bankacckey, String bankdesc,
	String bankkey, String ifsc, String branchdesc, String bankaccdsc,
	String remittype, String recdate, String authcode,

	String collamt, String fundAmount, String moniesDate, String ptrneff,
	String descr, String register, String brhdesc, String bankcode,
	String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
	String prmdetails, String mlresind, String chdrstcdE,
	String noteline01, String noteline02, String noteline03,
	String noteline04, String noteline05,

	String zisolname, String createdBy, String createdOn,
	String modifiedBy, String modifiedOn,

	String autocheckStatus, String samplingStatus, String errorDetails,
	String samplingUserRemarks, String finalUserRemarks,
	String samplingErrorDetails, String flag1,

	String chequeNo, String tdstot, String gross,
	String totalFundValue, String bonusAmount, String surrenderCharge,
	String serviceTax, String surrenderValue, String taxDeducted,
	String surrenderValuePaid,

	String tofFlag, String tofValue, String validFlag,
	String vip, String custIndicator,

	String accntBalLnLo, String accntBalLpTr,
	String mwMwpTagging, String emTagging, String kTagging,
	String maxRecDate, String payType,

	String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
	String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
	String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

	String sob, String panNumber, String panFlag,
	String proposerClientType, String proposerClientId,

	String annualBasePremium, String sumAssured,
	String topupSumAssured, String rcd, String productCode,

	String elcBenefit, String elcValidTillDate,
	String elcNameOfLifeAssured,

	String totalPaymentReceived, String totalPremium,
	String lpTrFlag,

	String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
	String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
	String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
	String accntBalLpMu,

	String reqnbcde, String dependentNo,
	String memberNo, String policyAdminSystem,
	

	List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		/* 🔹 Basic */
		param.addValue("seqNo", seqNo);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);

		/* 🔹 Name */
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);

		/* 🔹 Address */
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);

		/* 🔹 Contact */
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);

		/* 🔹 Main Required Fix (IMPORTANT) */
		param.addValue("description", description == null ? "" : description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);

		/* 🔹 Agent */
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);

		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);

		/* 🔹 Financial */
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);

		/* 🔹 Flags */
		param.addValue("rstaFlag", rstaFlag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);

		/* 🔹 Extra Ads */
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("forAttOf", forAttOf);

		/* 🔹 Bank */
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);/* 🔹 Amounts */
		param.addValue("netamt", netamt);
		param.addValue("collamt", collamt);
		param.addValue("fundAmount", fundAmount);

		/* 🔹 Dates */
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("moniesDate", moniesDate);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr",descr);
		param.addValue("register", register);
		param.addValue("brhdesc",brhdesc);
		param.addValue("bankcode",bankcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("maxRecDate", maxRecDate);

		/* 🔹 Policy */
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcdE", chdrstcdE);

		/* 🔹 Notes */
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);

		/* 🔹 Audit */
		param.addValue("createdBy", createdBy);
		param.addValue("createdOn", createdOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("modifiedOn", modifiedOn);

		/* 🔹 Status */
		param.addValue("autocheckStatus", autocheckStatus);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("errorDetails", errorDetails);
		param.addValue("samplingUserRemarks", samplingUserRemarks);
		param.addValue("finalUserRemarks", finalUserRemarks);
		param.addValue("samplingErrorDetails", samplingErrorDetails);

		/* 🔹 Cheque */
		param.addValue("flag1", flag1);
		param.addValue("chequeNo", chequeNo);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);

		/* 🔹 Tax */
		param.addValue("serviceTax", serviceTax);
		param.addValue("taxDeducted", taxDeducted);

		/* 🔹 Surrender */
		param.addValue("totalFundValue", totalFundValue);
		param.addValue("bonusAmount", bonusAmount);
		param.addValue("surrenderCharge", surrenderCharge);
		param.addValue("surrenderValue", surrenderValue);
		param.addValue("surrenderValuePaid", surrenderValuePaid);

		/* 🔹 Flags */
		param.addValue("tofFlag", tofFlag);
		param.addValue("tofValue", tofValue);
		param.addValue("validFlag", validFlag);
		param.addValue("vip", vip);
		param.addValue("custIndicator", custIndicator);

		/* 🔹 Account */
		param.addValue("accntBalLnLo", accntBalLnLo);
		param.addValue("accntBalLpTr", accntBalLpTr);
		param.addValue("mwMwpTagging", mwMwpTagging);
		param.addValue("emTagging", emTagging);
		param.addValue("kTagging", kTagging);

		/* 🔹 Final */
		param.addValue("payType", payType);
		param.addValue("accntBalLpS", accntBalLpS);
		param.addValue("accntBalLcAp", accntBalLcAp);
		param.addValue("accntBalLcCw", accntBalLcCw);
		param.addValue("accntBalLcOn", accntBalLcOn);
		param.addValue("accntBalLeBr", accntBalLeBr);
		param.addValue("accntBalLnLa", accntBalLnLa);
		param.addValue("accntBalLpEo", accntBalLpEo);
		param.addValue("accntBalLpFr", accntBalLpFr);
		param.addValue("accntBalLpPs", accntBalLpPs);
		param.addValue("sob", sob);
		param.addValue("panNumber", panNumber);
		param.addValue("panFlag", panFlag);
		param.addValue("proposerClientType", proposerClientType);
		param.addValue("proposerClientId", proposerClientId);

		/* 🔹 Product */
		param.addValue("annualBasePremium", annualBasePremium);
		param.addValue("sumAssured", sumAssured);
		param.addValue("topupSumAssured", topupSumAssured);
		param.addValue("rcd", rcd);
		param.addValue("productCode", productCode);

		/* 🔹 ELC */
		param.addValue("elcBenefit", elcBenefit);
		param.addValue("elcValidTillDate", elcValidTillDate);
		param.addValue("elcNameOfLifeAssured", elcNameOfLifeAssured);

		/* 🔹 Payment */
		param.addValue("totalPaymentReceived", totalPaymentReceived);
		param.addValue("totalPremium", totalPremium);
		param.addValue("lpTrFlag", lpTrFlag);

		/* 🔹 Balance */
		param.addValue("accntBalLeRb", accntBalLeRb);
		param.addValue("accntBalLcAy", accntBalLcAy);
		param.addValue("accntBalLcAz", accntBalLcAz);
		param.addValue("accntBalLpPl", accntBalLpPl);
		param.addValue("accntBalLeHa", accntBalLeHa);
		param.addValue("accntBalLcPc", accntBalLcPc);
		param.addValue("accntBalLpHc", accntBalLpHc);
		param.addValue("accntBalLpDc", accntBalLpDc);
		param.addValue("accntBalLeBd", accntBalLeBd);
		param.addValue("accntBalLpMu", accntBalLpMu);

		/* 🔹 Final IDs */
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);

		/* 🔥 FINAL ADD */
		paramList.add(param);
	}
	
	
	@Override
	public String insertAnnuity0430Upload(List<MapSqlParameterSource> paramList, HttpSession s) {

//	    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[Annuity_0430_upload]");

	    String sql = "INSERT INTO [payout].[dbo].[Annuity_0430_upload] (" +
	            "SEQ_NO, PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO," +
	            "SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05," +
	            "LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02," +
	            "DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME," +
	            "AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE," +
	            "GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF," +
	            "RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC," +
	            "ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10," +
	            "FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, IFSC, BRANCHDESC, BANKACCDSC," +
	            "REMITTYPE, RECDATE, AUTHCODE, COLLAMT, FUND_AMOUNT, MONIES_DATE, PTRNEFF," +
	            "DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT," +
	            "PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05," +
	            "ZISOLNAME, CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON," +
	            "AUTOCHECK_STATUS, SAMPLING_STATUS, ERROR_DETAILS, SAMPLING_USER_REMARKS, FINAL_USER_REMARKS, SAMPLING_ERROR_DETAILS," +
	            "FLAG1, CHEQUE_NO, TDSTOT, GROSS, TOTAL_FUND_VALUE, BONUS_AMOUNT, SURRENDER_CHARGE, SERVICE_TAX," +
	            "SURRENDER_VALUE, TAX_DEDUCTED, SURRENDER_VALUE_PAID, TOF_FLAG, TOF_VALUE, VALID_FLAG, VIP, CUST_INDICATOR," +
	            "ACCNT_BAL_LN_LO, ACCNT_BAL_LP_TR, MW_MWP_TAGGING, EM_TAGGING, K_TAGGING, MAX_REC_DATE, PAY_TYPE," +
	            "ACCNT_BAL_LP_S, ACCNT_BAL_LC_AP, ACCNT_BAL_LC_CW, ACCNT_BAL_LC_ON, ACCNT_BAL_LE_BR, ACCNT_BAL_LN_LA," +
	            "ACCNT_BAL_LP_EO, ACCNT_BAL_LP_FR, ACCNT_BAL_LP_PS, SOB, PAN_NUMBER, PAN_FLAG, PROPOSER_CLIENT_TYPE, PROPOSER_CLIENT_ID," +
	            "ANNUAL_BASE_PREMIUM, SUM_ASSURED, TOPUP_SUM_ASSURED, RCD, PRODUCT_CODE," +
	            "ELC_BENEFIT, ELC_VALID_TILL_DATE, ELC_NAME_OF_LIFE_ASSURED," +
	            "TOTAL_PAYMENT_RECEIVED, TOTAL_PREMIUM, LP_TR_FLAG," +
	            "ACCNT_BAL_LE_RB, ACCNT_BAL_LC_AY, ACCNT_BAL_LC_AZ, ACCNT_BAL_LP_PL, ACCNT_BAL_LE_HA, ACCNT_BAL_LC_PC," +
	            "ACCNT_BAL_LP_HC, ACCNT_BAL_LP_DC, ACCNT_BAL_LE_BD, ACCNT_BAL_LP_MU," +
	            "REQNBCDE, DEPENDENT_NO, MEMBER_NO, POLICY_ADMIN_SYSTEM" +

	            ") VALUES (" +

	            ":seqNo,:payDate,:authDate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno," +
	            ":salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05," +
	            ":landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02," +
	            ":description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname," +
	            ":agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode," +
	            ":grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref," +
	            ":rstaFlag,:rinternet,:emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc," +
	            ":adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10," +
	            ":forAttOf,:netamt,:bankacckey,:bankdesc,:bankkey,:ifsc,:branchdesc,:bankaccdsc," +
	            ":remittype,:recdate,:authcode,:collamt,:fundAmount,:moniesDate,:ptrneff," +
	            ":descr,:register,:brhdesc,:bankcode,:areacdemv,:statcode,:cownnum,:asgnnum,:bnyclt," +
	            ":prmdetails,:mlresind,:chdrstcdE,:noteline01,:noteline02,:noteline03,:noteline04,:noteline05," +
	            ":zisolname,:createdBy,:createdOn,:modifiedBy,:modifiedOn," +
	            ":autocheckStatus,:samplingStatus,:errorDetails,:samplingUserRemarks,:finalUserRemarks,:samplingErrorDetails," +
	            ":flag1,:chequeNo,:tdstot,:gross,:totalFundValue,:bonusAmount,:surrenderCharge,:serviceTax," +
	            ":surrenderValue,:taxDeducted,:surrenderValuePaid,:tofFlag,:tofValue,:validFlag,:vip,:custIndicator," +
	            ":accntBalLnLo,:accntBalLpTr,:mwMwpTagging,:emTagging,:kTagging,:maxRecDate,:payType," +
	            ":accntBalLpS,:accntBalLcAp,:accntBalLcCw,:accntBalLcOn,:accntBalLeBr,:accntBalLnLa," +
	            ":accntBalLpEo,:accntBalLpFr,:accntBalLpPs,:sob,:panNumber,:panFlag,:proposerClientType,:proposerClientId," +
	            ":annualBasePremium,:sumAssured,:topupSumAssured,:rcd,:productCode," +
	            ":elcBenefit,:elcValidTillDate,:elcNameOfLifeAssured," +
	            ":totalPaymentReceived,:totalPremium,:lpTrFlag," +
	            ":accntBalLeRb,:accntBalLcAy,:accntBalLcAz,:accntBalLpPl,:accntBalLeHa,:accntBalLcPc," +
	            ":accntBalLpHc,:accntBalLpDc,:accntBalLeBd,:accntBalLpMu," +
	            ":reqnbcde,:dependentNo,:memberNo,:policyAdminSystem" +

	            ")";
	    return companyinitiateduplrepo.insertAnnutiyIApayoutUpl(sql, paramList);
	}
	
//	@Override
//	public void insertAnnuityCallDetails(
//	        String policyno,
//	        String calldesc,
//	        String recvdDateDateFormat,
//	        String callid,
//	        List<MapSqlParameterSource> paramList) {
//
//	    MapSqlParameterSource param =
//	            new MapSqlParameterSource();
//
//	    param.addValue("policyno", policyno);
//	    param.addValue("calldesc", calldesc);
//	    param.addValue("recvdDateDateFormat",
//	            recvdDateDateFormat);
//	    param.addValue("callid", callid);
//
//	    paramList.add(param);
//	}

//	@Override
//	public String insertAnnuityCallDetails(
//	        List<MapSqlParameterSource> paramList,
//	        HttpSession s) {
//
//	    // OPTIONAL
////	    jdbctemplate.update(
////	        "truncate table [payout].[dbo].[Annuity_CallDetails]"
////	    );
//
//	    String username = "SYSTEM";
//
//	    Object userObj =
//	            s.getAttribute("userId");
//
//	    if (userObj != null) {
//
//	        username = userObj.toString();
//	    }
//
//	    // ===== ADD USERNAME IN PARAM LIST =====
//
//	    for (MapSqlParameterSource param : paramList) {
//
//	        param.addValue("uplname", username);
//	    }
//
//	    String sql =
//	            "INSERT INTO [payout].[dbo].[Annuity_CallDetails_Temp] " +
//	            "([Policyno],[Calldesc],[RecvdDateDateFormat],[callid],[upldate],[uplname]) " +
//	            "VALUES " +
//	            "(:policyno,:calldesc,:recvdDateDateFormat,:callid,GETDATE(),:uplname)";
//
//	    return companyinitiateduplrepo
//	            .insertAnnutiyIApayoutUpl(sql, paramList);
//	}
//	
//	
	@Override
	public void insertAnnuity0630Upload(

	String seqNo, String payDate, String authDate, String clntnum, String reqnno,
	String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno,
	String salutl, String lgivname, String lsurname,

	String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
	String landmark, String cltpcode, String rmblphone,
	String stdhome01, String stdhome02, String homeph01, String homeph02,

	String description, String cnttype, String ctypedes, String agntnum,
	String aggivname, String agsurname,

	String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
	String lndmark, String pcode,

	String grossprem, String pmiscchg, String sduty, String asgnind,
	String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

	String rstaFlag, String rinternet, String emailoff,
	String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
	String agemailoff, String pymtsurc,

	String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
	String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

	String forAttOf, String netamt, String bankacckey, String bankdesc,
	String bankkey, String ifsc, String branchdesc, String bankaccdsc,
	String remittype, String recdate, String authcode,

	String collamt, String fundAmount, String moniesDate, String ptrneff,
	String descr, String register, String brhdesc, String bankcode,
	String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
	String prmdetails, String mlresind, String chdrstcdE,
	String noteline01, String noteline02, String noteline03,
	String noteline04, String noteline05,

	String zisolname, String createdBy, String createdOn,
	String modifiedBy, String modifiedOn,

	String autocheckStatus, String samplingStatus, String errorDetails,
	String samplingUserRemarks, String finalUserRemarks,
	String samplingErrorDetails, String flag1,

	String chequeNo, String tdstot, String gross,
	String totalFundValue, String bonusAmount, String surrenderCharge,
	String serviceTax, String surrenderValue, String taxDeducted,
	String surrenderValuePaid,

	String tofFlag, String tofValue, String validFlag,
	String vip, String custIndicator,

	String accntBalLnLo, String accntBalLpTr,
	String mwMwpTagging, String emTagging, String kTagging,
	String maxRecDate, String payType,

	String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
	String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
	String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

	String sob, String panNumber, String panFlag,
	String proposerClientType, String proposerClientId,

	String annualBasePremium, String sumAssured,
	String topupSumAssured, String rcd, String productCode,

	String elcBenefit, String elcValidTillDate,
	String elcNameOfLifeAssured,

	String totalPaymentReceived, String totalPremium,
	String lpTrFlag,

	String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
	String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
	String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
	String accntBalLpMu,

	String reqnbcde, String dependentNo,
	String memberNo, String policyAdminSystem,
	

	List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		/* 🔹 Basic */
		param.addValue("seqNo", seqNo);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);

		/* 🔹 Name */
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);

		/* 🔹 Address */
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);

		/* 🔹 Contact */
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);

		/* 🔹 Main Required Fix (IMPORTANT) */
		param.addValue("description", description == null ? "" : description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);

		/* 🔹 Agent */
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);

		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);

		/* 🔹 Financial */
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);

		/* 🔹 Flags */
		param.addValue("rstaFlag", rstaFlag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);

		/* 🔹 Extra Ads */
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("forAttOf", forAttOf);

		/* 🔹 Bank */
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);/* 🔹 Amounts */
		param.addValue("netamt", netamt);
		param.addValue("collamt", collamt);
		param.addValue("fundAmount", fundAmount);

		/* 🔹 Dates */
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("moniesDate", moniesDate);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr",descr);
		param.addValue("register", register);
		param.addValue("brhdesc",brhdesc);
		param.addValue("bankcode",bankcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("maxRecDate", maxRecDate);

		/* 🔹 Policy */
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcdE", chdrstcdE);

		/* 🔹 Notes */
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);

		/* 🔹 Audit */
		param.addValue("createdBy", createdBy);
		param.addValue("createdOn", createdOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("modifiedOn", modifiedOn);

		/* 🔹 Status */
		param.addValue("autocheckStatus", autocheckStatus);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("errorDetails", errorDetails);
		param.addValue("samplingUserRemarks", samplingUserRemarks);
		param.addValue("finalUserRemarks", finalUserRemarks);
		param.addValue("samplingErrorDetails", samplingErrorDetails);

		/* 🔹 Cheque */
		param.addValue("flag1", flag1);
		param.addValue("chequeNo", chequeNo);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);

		/* 🔹 Tax */
		param.addValue("serviceTax", serviceTax);
		param.addValue("taxDeducted", taxDeducted);

		/* 🔹 Surrender */
		param.addValue("totalFundValue", totalFundValue);
		param.addValue("bonusAmount", bonusAmount);
		param.addValue("surrenderCharge", surrenderCharge);
		param.addValue("surrenderValue", surrenderValue);
		param.addValue("surrenderValuePaid", surrenderValuePaid);

		/* 🔹 Flags */
		param.addValue("tofFlag", tofFlag);
		param.addValue("tofValue", tofValue);
		param.addValue("validFlag", validFlag);
		param.addValue("vip", vip);
		param.addValue("custIndicator", custIndicator);

		/* 🔹 Account */
		param.addValue("accntBalLnLo", accntBalLnLo);
		param.addValue("accntBalLpTr", accntBalLpTr);
		param.addValue("mwMwpTagging", mwMwpTagging);
		param.addValue("emTagging", emTagging);
		param.addValue("kTagging", kTagging);

		/* 🔹 Final */
		param.addValue("payType", payType);
		param.addValue("accntBalLpS", accntBalLpS);
		param.addValue("accntBalLcAp", accntBalLcAp);
		param.addValue("accntBalLcCw", accntBalLcCw);
		param.addValue("accntBalLcOn", accntBalLcOn);
		param.addValue("accntBalLeBr", accntBalLeBr);
		param.addValue("accntBalLnLa", accntBalLnLa);
		param.addValue("accntBalLpEo", accntBalLpEo);
		param.addValue("accntBalLpFr", accntBalLpFr);
		param.addValue("accntBalLpPs", accntBalLpPs);
		param.addValue("sob", sob);
		param.addValue("panNumber", panNumber);
		param.addValue("panFlag", panFlag);
		param.addValue("proposerClientType", proposerClientType);
		param.addValue("proposerClientId", proposerClientId);

		/* 🔹 Product */
		param.addValue("annualBasePremium", annualBasePremium);
		param.addValue("sumAssured", sumAssured);
		param.addValue("topupSumAssured", topupSumAssured);
		param.addValue("rcd", rcd);
		param.addValue("productCode", productCode);

		/* 🔹 ELC */
		param.addValue("elcBenefit", elcBenefit);
		param.addValue("elcValidTillDate", elcValidTillDate);
		param.addValue("elcNameOfLifeAssured", elcNameOfLifeAssured);

		/* 🔹 Payment */
		param.addValue("totalPaymentReceived", totalPaymentReceived);
		param.addValue("totalPremium", totalPremium);
		param.addValue("lpTrFlag", lpTrFlag);

		/* 🔹 Balance */
		param.addValue("accntBalLeRb", accntBalLeRb);
		param.addValue("accntBalLcAy", accntBalLcAy);
		param.addValue("accntBalLcAz", accntBalLcAz);
		param.addValue("accntBalLpPl", accntBalLpPl);
		param.addValue("accntBalLeHa", accntBalLeHa);
		param.addValue("accntBalLcPc", accntBalLcPc);
		param.addValue("accntBalLpHc", accntBalLpHc);
		param.addValue("accntBalLpDc", accntBalLpDc);
		param.addValue("accntBalLeBd", accntBalLeBd);
		param.addValue("accntBalLpMu", accntBalLpMu);

		/* 🔹 Final IDs */
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);

		/* 🔥 FINAL ADD */
		paramList.add(param);
	}
	
	
	@Override
	public String insertAnnuity0630Upload(List<MapSqlParameterSource> paramList, HttpSession s) {

	    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[Annuity_0430_upload]");

	    String sql = "INSERT INTO [payout].[dbo].[Annuity_0430_upload] (" +
	            "SEQ_NO, PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO," +
	            "SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05," +
	            "LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02," +
	            "DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME," +
	            "AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE," +
	            "GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF," +
	            "RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC," +
	            "ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10," +
	            "FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, IFSC, BRANCHDESC, BANKACCDSC," +
	            "REMITTYPE, RECDATE, AUTHCODE, COLLAMT, FUND_AMOUNT, MONIES_DATE, PTRNEFF," +
	            "DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT," +
	            "PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05," +
	            "ZISOLNAME, CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON," +
	            "AUTOCHECK_STATUS, SAMPLING_STATUS, ERROR_DETAILS, SAMPLING_USER_REMARKS, FINAL_USER_REMARKS, SAMPLING_ERROR_DETAILS," +
	            "FLAG1, CHEQUE_NO, TDSTOT, GROSS, TOTAL_FUND_VALUE, BONUS_AMOUNT, SURRENDER_CHARGE, SERVICE_TAX," +
	            "SURRENDER_VALUE, TAX_DEDUCTED, SURRENDER_VALUE_PAID, TOF_FLAG, TOF_VALUE, VALID_FLAG, VIP, CUST_INDICATOR," +
	            "ACCNT_BAL_LN_LO, ACCNT_BAL_LP_TR, MW_MWP_TAGGING, EM_TAGGING, K_TAGGING, MAX_REC_DATE, PAY_TYPE," +
	            "ACCNT_BAL_LP_S, ACCNT_BAL_LC_AP, ACCNT_BAL_LC_CW, ACCNT_BAL_LC_ON, ACCNT_BAL_LE_BR, ACCNT_BAL_LN_LA," +
	            "ACCNT_BAL_LP_EO, ACCNT_BAL_LP_FR, ACCNT_BAL_LP_PS, SOB, PAN_NUMBER, PAN_FLAG, PROPOSER_CLIENT_TYPE, PROPOSER_CLIENT_ID," +
	            "ANNUAL_BASE_PREMIUM, SUM_ASSURED, TOPUP_SUM_ASSURED, RCD, PRODUCT_CODE," +
	            "ELC_BENEFIT, ELC_VALID_TILL_DATE, ELC_NAME_OF_LIFE_ASSURED," +
	            "TOTAL_PAYMENT_RECEIVED, TOTAL_PREMIUM, LP_TR_FLAG," +
	            "ACCNT_BAL_LE_RB, ACCNT_BAL_LC_AY, ACCNT_BAL_LC_AZ, ACCNT_BAL_LP_PL, ACCNT_BAL_LE_HA, ACCNT_BAL_LC_PC," +
	            "ACCNT_BAL_LP_HC, ACCNT_BAL_LP_DC, ACCNT_BAL_LE_BD, ACCNT_BAL_LP_MU," +
	            "REQNBCDE, DEPENDENT_NO, MEMBER_NO, POLICY_ADMIN_SYSTEM" +

	            ") VALUES (" +

	            ":seqNo,:payDate,:authDate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno," +
	            ":salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05," +
	            ":landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02," +
	            ":description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname," +
	            ":agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode," +
	            ":grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref," +
	            ":rstaFlag,:rinternet,:emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc," +
	            ":adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10," +
	            ":forAttOf,:netamt,:bankacckey,:bankdesc,:bankkey,:ifsc,:branchdesc,:bankaccdsc," +
	            ":remittype,:recdate,:authcode,:collamt,:fundAmount,:moniesDate,:ptrneff," +
	            ":descr,:register,:brhdesc,:bankcode,:areacdemv,:statcode,:cownnum,:asgnnum,:bnyclt," +
	            ":prmdetails,:mlresind,:chdrstcdE,:noteline01,:noteline02,:noteline03,:noteline04,:noteline05," +
	            ":zisolname,:createdBy,:createdOn,:modifiedBy,:modifiedOn," +
	            ":autocheckStatus,:samplingStatus,:errorDetails,:samplingUserRemarks,:finalUserRemarks,:samplingErrorDetails," +
	            ":flag1,:chequeNo,:tdstot,:gross,:totalFundValue,:bonusAmount,:surrenderCharge,:serviceTax," +
	            ":surrenderValue,:taxDeducted,:surrenderValuePaid,:tofFlag,:tofValue,:validFlag,:vip,:custIndicator," +
	            ":accntBalLnLo,:accntBalLpTr,:mwMwpTagging,:emTagging,:kTagging,:maxRecDate,:payType," +
	            ":accntBalLpS,:accntBalLcAp,:accntBalLcCw,:accntBalLcOn,:accntBalLeBr,:accntBalLnLa," +
	            ":accntBalLpEo,:accntBalLpFr,:accntBalLpPs,:sob,:panNumber,:panFlag,:proposerClientType,:proposerClientId," +
	            ":annualBasePremium,:sumAssured,:topupSumAssured,:rcd,:productCode," +
	            ":elcBenefit,:elcValidTillDate,:elcNameOfLifeAssured," +
	            ":totalPaymentReceived,:totalPremium,:lpTrFlag," +
	            ":accntBalLeRb,:accntBalLcAy,:accntBalLcAz,:accntBalLpPl,:accntBalLeHa,:accntBalLcPc," +
	            ":accntBalLpHc,:accntBalLpDc,:accntBalLeBd,:accntBalLpMu," +
	            ":reqnbcde,:dependentNo,:memberNo,:policyAdminSystem" +

	            ")";
	    return companyinitiateduplrepo.insertAnnutiyIApayoutUpl(sql, paramList);
	}
	
	@Override
	public void insertAnnuity0930Upload(

	String seqNo, String payDate, String authDate, String clntnum, String reqnno,
	String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno,
	String salutl, String lgivname, String lsurname,

	String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
	String landmark, String cltpcode, String rmblphone,
	String stdhome01, String stdhome02, String homeph01, String homeph02,

	String description, String cnttype, String ctypedes, String agntnum,
	String aggivname, String agsurname,

	String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
	String lndmark, String pcode,

	String grossprem, String pmiscchg, String sduty, String asgnind,
	String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

	String rstaFlag, String rinternet, String emailoff,
	String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
	String agemailoff, String pymtsurc,

	String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
	String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

	String forAttOf, String netamt, String bankacckey, String bankdesc,
	String bankkey, String ifsc, String branchdesc, String bankaccdsc,
	String remittype, String recdate, String authcode,

	String collamt, String fundAmount, String moniesDate, String ptrneff,
	String descr, String register, String brhdesc, String bankcode,
	String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
	String prmdetails, String mlresind, String chdrstcdE,
	String noteline01, String noteline02, String noteline03,
	String noteline04, String noteline05,

	String zisolname, String createdBy, String createdOn,
	String modifiedBy, String modifiedOn,

	String autocheckStatus, String samplingStatus, String errorDetails,
	String samplingUserRemarks, String finalUserRemarks,
	String samplingErrorDetails, String flag1,

	String chequeNo, String tdstot, String gross,
	String totalFundValue, String bonusAmount, String surrenderCharge,
	String serviceTax, String surrenderValue, String taxDeducted,
	String surrenderValuePaid,

	String tofFlag, String tofValue, String validFlag,
	String vip, String custIndicator,

	String accntBalLnLo, String accntBalLpTr,
	String mwMwpTagging, String emTagging, String kTagging,
	String maxRecDate, String payType,

	String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
	String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
	String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

	String sob, String panNumber, String panFlag,
	String proposerClientType, String proposerClientId,

	String annualBasePremium, String sumAssured,
	String topupSumAssured, String rcd, String productCode,

	String elcBenefit, String elcValidTillDate,
	String elcNameOfLifeAssured,

	String totalPaymentReceived, String totalPremium,
	String lpTrFlag,

	String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
	String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
	String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
	String accntBalLpMu,

	String reqnbcde, String dependentNo,
	String memberNo, String policyAdminSystem,
	

	List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		/* 🔹 Basic */
		param.addValue("seqNo", seqNo);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);

		/* 🔹 Name */
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);

		/* 🔹 Address */
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);

		/* 🔹 Contact */
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);

		/* 🔹 Main Required Fix (IMPORTANT) */
		param.addValue("description", description == null ? "" : description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);

		/* 🔹 Agent */
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);

		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);

		/* 🔹 Financial */
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);

		/* 🔹 Flags */
		param.addValue("rstaFlag", rstaFlag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);

		/* 🔹 Extra Ads */
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("forAttOf", forAttOf);

		/* 🔹 Bank */
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);/* 🔹 Amounts */
		param.addValue("netamt", netamt);
		param.addValue("collamt", collamt);
		param.addValue("fundAmount", fundAmount);

		/* 🔹 Dates */
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("moniesDate", moniesDate);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr",descr);
		param.addValue("register", register);
		param.addValue("brhdesc",brhdesc);
		param.addValue("bankcode",bankcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("maxRecDate", maxRecDate);

		/* 🔹 Policy */
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcdE", chdrstcdE);

		/* 🔹 Notes */
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);

		/* 🔹 Audit */
		param.addValue("createdBy", createdBy);
		param.addValue("createdOn", createdOn);
		param.addValue("modifiedBy", modifiedBy);
		param.addValue("modifiedOn", modifiedOn);

		/* 🔹 Status */
		param.addValue("autocheckStatus", autocheckStatus);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("errorDetails", errorDetails);
		param.addValue("samplingUserRemarks", samplingUserRemarks);
		param.addValue("finalUserRemarks", finalUserRemarks);
		param.addValue("samplingErrorDetails", samplingErrorDetails);

		/* 🔹 Cheque */
		param.addValue("flag1", flag1);
		param.addValue("chequeNo", chequeNo);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);

		/* 🔹 Tax */
		param.addValue("serviceTax", serviceTax);
		param.addValue("taxDeducted", taxDeducted);

		/* 🔹 Surrender */
		param.addValue("totalFundValue", totalFundValue);
		param.addValue("bonusAmount", bonusAmount);
		param.addValue("surrenderCharge", surrenderCharge);
		param.addValue("surrenderValue", surrenderValue);
		param.addValue("surrenderValuePaid", surrenderValuePaid);

		/* 🔹 Flags */
		param.addValue("tofFlag", tofFlag);
		param.addValue("tofValue", tofValue);
		param.addValue("validFlag", validFlag);
		param.addValue("vip", vip);
		param.addValue("custIndicator", custIndicator);

		/* 🔹 Account */
		param.addValue("accntBalLnLo", accntBalLnLo);
		param.addValue("accntBalLpTr", accntBalLpTr);
		param.addValue("mwMwpTagging", mwMwpTagging);
		param.addValue("emTagging", emTagging);
		param.addValue("kTagging", kTagging);

		/* 🔹 Final */
		param.addValue("payType", payType);
		param.addValue("accntBalLpS", accntBalLpS);
		param.addValue("accntBalLcAp", accntBalLcAp);
		param.addValue("accntBalLcCw", accntBalLcCw);
		param.addValue("accntBalLcOn", accntBalLcOn);
		param.addValue("accntBalLeBr", accntBalLeBr);
		param.addValue("accntBalLnLa", accntBalLnLa);
		param.addValue("accntBalLpEo", accntBalLpEo);
		param.addValue("accntBalLpFr", accntBalLpFr);
		param.addValue("accntBalLpPs", accntBalLpPs);
		param.addValue("sob", sob);
		param.addValue("panNumber", panNumber);
		param.addValue("panFlag", panFlag);
		param.addValue("proposerClientType", proposerClientType);
		param.addValue("proposerClientId", proposerClientId);

		/* 🔹 Product */
		param.addValue("annualBasePremium", annualBasePremium);
		param.addValue("sumAssured", sumAssured);
		param.addValue("topupSumAssured", topupSumAssured);
		param.addValue("rcd", rcd);
		param.addValue("productCode", productCode);

		/* 🔹 ELC */
		param.addValue("elcBenefit", elcBenefit);
		param.addValue("elcValidTillDate", elcValidTillDate);
		param.addValue("elcNameOfLifeAssured", elcNameOfLifeAssured);

		/* 🔹 Payment */
		param.addValue("totalPaymentReceived", totalPaymentReceived);
		param.addValue("totalPremium", totalPremium);
		param.addValue("lpTrFlag", lpTrFlag);

		/* 🔹 Balance */
		param.addValue("accntBalLeRb", accntBalLeRb);
		param.addValue("accntBalLcAy", accntBalLcAy);
		param.addValue("accntBalLcAz", accntBalLcAz);
		param.addValue("accntBalLpPl", accntBalLpPl);
		param.addValue("accntBalLeHa", accntBalLeHa);
		param.addValue("accntBalLcPc", accntBalLcPc);
		param.addValue("accntBalLpHc", accntBalLpHc);
		param.addValue("accntBalLpDc", accntBalLpDc);
		param.addValue("accntBalLeBd", accntBalLeBd);
		param.addValue("accntBalLpMu", accntBalLpMu);

		/* 🔹 Final IDs */
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);

		/* 🔥 FINAL ADD */
		paramList.add(param);
	}
	
	
	@Override
	public String insertAnnuity0930Upload(List<MapSqlParameterSource> paramList, HttpSession s) {

	    jdbctemplate.update("TRUNCATE TABLE [payout].[dbo].[Annuity_0430_upload]");

	    String sql = "INSERT INTO [payout].[dbo].[Annuity_0430_upload] (" +
	            "SEQ_NO, PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO," +
	            "SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05," +
	            "LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02," +
	            "DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME," +
	            "AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LNDMARK, PCODE," +
	            "GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF," +
	            "RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC," +
	            "ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10," +
	            "FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, IFSC, BRANCHDESC, BANKACCDSC," +
	            "REMITTYPE, RECDATE, AUTHCODE, COLLAMT, FUND_AMOUNT, MONIES_DATE, PTRNEFF," +
	            "DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT," +
	            "PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05," +
	            "ZISOLNAME, CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON," +
	            "AUTOCHECK_STATUS, SAMPLING_STATUS, ERROR_DETAILS, SAMPLING_USER_REMARKS, FINAL_USER_REMARKS, SAMPLING_ERROR_DETAILS," +
	            "FLAG1, CHEQUE_NO, TDSTOT, GROSS, TOTAL_FUND_VALUE, BONUS_AMOUNT, SURRENDER_CHARGE, SERVICE_TAX," +
	            "SURRENDER_VALUE, TAX_DEDUCTED, SURRENDER_VALUE_PAID, TOF_FLAG, TOF_VALUE, VALID_FLAG, VIP, CUST_INDICATOR," +
	            "ACCNT_BAL_LN_LO, ACCNT_BAL_LP_TR, MW_MWP_TAGGING, EM_TAGGING, K_TAGGING, MAX_REC_DATE, PAY_TYPE," +
	            "ACCNT_BAL_LP_S, ACCNT_BAL_LC_AP, ACCNT_BAL_LC_CW, ACCNT_BAL_LC_ON, ACCNT_BAL_LE_BR, ACCNT_BAL_LN_LA," +
	            "ACCNT_BAL_LP_EO, ACCNT_BAL_LP_FR, ACCNT_BAL_LP_PS, SOB, PAN_NUMBER, PAN_FLAG, PROPOSER_CLIENT_TYPE, PROPOSER_CLIENT_ID," +
	            "ANNUAL_BASE_PREMIUM, SUM_ASSURED, TOPUP_SUM_ASSURED, RCD, PRODUCT_CODE," +
	            "ELC_BENEFIT, ELC_VALID_TILL_DATE, ELC_NAME_OF_LIFE_ASSURED," +
	            "TOTAL_PAYMENT_RECEIVED, TOTAL_PREMIUM, LP_TR_FLAG," +
	            "ACCNT_BAL_LE_RB, ACCNT_BAL_LC_AY, ACCNT_BAL_LC_AZ, ACCNT_BAL_LP_PL, ACCNT_BAL_LE_HA, ACCNT_BAL_LC_PC," +
	            "ACCNT_BAL_LP_HC, ACCNT_BAL_LP_DC, ACCNT_BAL_LE_BD, ACCNT_BAL_LP_MU," +
	            "REQNBCDE, DEPENDENT_NO, MEMBER_NO, POLICY_ADMIN_SYSTEM" +

	            ") VALUES (" +

	            ":seqNo,:payDate,:authDate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno," +
	            ":salutl,:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05," +
	            ":landmark,:cltpcode,:rmblphone,:stdhome01,:stdhome02,:homeph01,:homeph02," +
	            ":description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname," +
	            ":agntad01,:agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode," +
	            ":grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,:sinstamt,:ptdate,:splindic,:mbnkref," +
	            ":rstaFlag,:rinternet,:emailoff,:agstdhom01,:agstdhom02,:aghomeph01,:aghomeph02,:agemailoff,:pymtsurc," +
	            ":adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,:adsc10," +
	            ":forAttOf,:netamt,:bankacckey,:bankdesc,:bankkey,:ifsc,:branchdesc,:bankaccdsc," +
	            ":remittype,:recdate,:authcode,:collamt,:fundAmount,:moniesDate,:ptrneff," +
	            ":descr,:register,:brhdesc,:bankcode,:areacdemv,:statcode,:cownnum,:asgnnum,:bnyclt," +
	            ":prmdetails,:mlresind,:chdrstcdE,:noteline01,:noteline02,:noteline03,:noteline04,:noteline05," +
	            ":zisolname,:createdBy,:createdOn,:modifiedBy,:modifiedOn," +
	            ":autocheckStatus,:samplingStatus,:errorDetails,:samplingUserRemarks,:finalUserRemarks,:samplingErrorDetails," +
	            ":flag1,:chequeNo,:tdstot,:gross,:totalFundValue,:bonusAmount,:surrenderCharge,:serviceTax," +
	            ":surrenderValue,:taxDeducted,:surrenderValuePaid,:tofFlag,:tofValue,:validFlag,:vip,:custIndicator," +
	            ":accntBalLnLo,:accntBalLpTr,:mwMwpTagging,:emTagging,:kTagging,:maxRecDate,:payType," +
	            ":accntBalLpS,:accntBalLcAp,:accntBalLcCw,:accntBalLcOn,:accntBalLeBr,:accntBalLnLa," +
	            ":accntBalLpEo,:accntBalLpFr,:accntBalLpPs,:sob,:panNumber,:panFlag,:proposerClientType,:proposerClientId," +
	            ":annualBasePremium,:sumAssured,:topupSumAssured,:rcd,:productCode," +
	            ":elcBenefit,:elcValidTillDate,:elcNameOfLifeAssured," +
	            ":totalPaymentReceived,:totalPremium,:lpTrFlag," +
	            ":accntBalLeRb,:accntBalLcAy,:accntBalLcAz,:accntBalLpPl,:accntBalLeHa,:accntBalLcPc," +
	            ":accntBalLpHc,:accntBalLpDc,:accntBalLeBd,:accntBalLpMu," +
	            ":reqnbcde,:dependentNo,:memberNo,:policyAdminSystem" +

	            ")";
	    return companyinitiateduplrepo.insertAnnutiyIApayoutUpl(sql, paramList);
	}
	

	@Override
	public String insertAnnuityFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[Annity_File](chdrNum,repNum,applicationNo,regPay,nextPayDate,upl_date,upl_name,flag) values(:contractno,:repNum,:ApplicationNo,:regPay,:nextPayDate,'"
				+ today + "',('" + username + "'),'Y')";
		return companyinitiateduplrepo.insertAnnuityFile(sql, paramList);
	}

	@Override
	public void insertAnnuityFile(String contractno, String repNum, String ApplicationNo, String regPay,
			String nextPayDate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractno", contractno);
		param.addValue("repNum", repNum);
		param.addValue("ApplicationNo", ApplicationNo);
		param.addValue("regPay", regPay);
		param.addValue("nextPayDate", nextPayDate);

		paramList.add(param);
	}

	@Override
	public String insertNmCodeList(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[NM_Code_List]");

		String sql = "insert into [payout].[dbo].[NM_Code_List](ifscCode,NM_Code) values(:ifscCode,:NM_Code)";
		return companyinitiateduplrepo.insertNmCodeList(sql, paramList);
	}

	@Override
	public void insertNmCodeList(String ifscCode, String NM_Code, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("ifscCode", ifscCode);
		param.addValue("NM_Code", NM_Code);
		paramList.add(param);
	}

//--------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertDeatchment(String policy, String type, String payoutDate, String callid,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policy", policy);
		param.addValue("type", type);
		param.addValue("payoutDate", payoutDate);
		param.addValue("callid", callid);
		paramList.add(param);
	}

	@Override
	public String insertDeatchment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_DetachmentDone]");

		String sql = "insert into [payout].[dbo].[tbl_DetachmentDone](Policy,TYPE,PAYOUT_DATE,CALLID,Upl_date,upl_name) values(:policy,:type,:payoutDate,:callid,'"
				+ today + "',('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update payoutfile set detachment_status='Discrepancy-Detachment' where detachment_status is null and finalRemark = 'Discrepancy'");

		jdbctemplate.update(
				"update a set a.detachment_status='Discrepancy-Detachment Pending', a.callid = b.CALLID from  [payout].[dbo].[payoutfile] a , [payout].[dbo].[tbl_DetachmentDone] b  where a.contractno = b.Policy  and a.maturitydate = b.PAYOUT_DATE  and a.callid is null");

		jdbctemplate.update(
				"update a set a.Final_Remark='Discrepancy-Detachment Done', a.detachementCallId = b.CALLID from  [payout].[dbo].[BaseFileMISAllData] a ,\r\n"
						+ " [payout].[dbo].[tbl_DetachmentDone] b  where a.contractno = b.Policy  and a.PAYOUT_DATE = b.PAYOUT_DATE  and a.detachementCallId is not null");

		return companyinitiateduplrepo.insertNmCodeList(sql, paramList);

	}

	// --------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertRepatConFile(String policy, String type, String payoutDate, String remark, String reason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policy", policy);
		param.addValue("type", type);
		param.addValue("payoutDate", payoutDate);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		paramList.add(param);
	}

	@Override
	public String insertRepatConFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_RepatConfirmation]");

		String sql = "insert into [payout].[dbo].[tbl_RepatConfirmation](Policy,TYPE,PAYOUT_DATE,Remark,Reason,Upl_date,upl_name) values(:policy,:type,:payoutDate,:remark,:reason,'"
				+ today + "',('" + username + "'))";

//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		/*
		 * jdbctemplate.update(
		 * " update a set a.Final_Remark='Discrepancy-Detachment Done', a.Reason = b.Reason from  [payout].[dbo].[BaseFileMISAllData] a ,\r\n"
		 * +
		 * " [payout].[dbo].[tbl_RepatConfirmation] b  where a.contractno = b.Policy  and a.PAYOUT_DATE = b.PAYOUT_DATE  and  b.Remark like '%Not Ok For Repat%'"
		 * );
		 * 
		 */
		return companyinitiateduplrepo.insertNmCodeList(sql, paramList);

	}

	
	@Override
	public void insertRepatConT180File(String dueDate,String policy, String applicationNo, String type, String amount, String mode,
			String finalRemark,String reason, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		
        param.addValue("dueDate", dueDate);
        param.addValue("policy", policy);
		param.addValue("applicationNo", applicationNo);
		param.addValue("type", type);
		param.addValue("amount", amount);
		param.addValue("mode", mode);
		param.addValue("finalRemark", finalRemark);
		param.addValue("reason", reason);
		
        paramList.add(param);
		
	}

	@Override
	public String insertRepatConT180File(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		jdbctemplate.update("truncate table [payout].[dbo].[tbl_RepatT180Confirmation]");


		String sql = "insert into [payout].[dbo].[tbl_RepatT180Confirmation]([maturitydate],[PolicyNo],[ApplicationNo],[Type],[Amount],[Mode],[FinalRemark],[Reason],[Upl_date],[upl_name]) values(:dueDate,:policy,:applicationNo,:type,:amount,:mode,:finalRemark,:reason,(SELECT CAST( GETDATE() AS Date )),('"
		+ username + "'))";
		
		return companyinitiateduplrepo.insertRepatT180conList(sql, paramList);

	}
	
	
	@Override
	public void MandateDeatchmentApporvalUpl(String policyNo, String dueDate, String mandateDeatchmentCallID,
			String callDesc, String recvdDateDateFormat, String mandateDeatchmentIPRUconfrimationmailby,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		
        param.addValue("policyNo", policyNo);
        param.addValue("dueDate", dueDate);
        param.addValue("mandateDeatchmentCallID", mandateDeatchmentCallID);
        param.addValue("callDesc", callDesc);
        param.addValue("recvdDateDateFormat", recvdDateDateFormat);
        param.addValue("mandateDeatchmentIPRUconfrimationmailby", mandateDeatchmentIPRUconfrimationmailby);
        paramList.add(param);
		
	}
	

	@Override
	public String MandateDeatchmentApporvalUpl(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MandateDetachmentApporval]");


		String sql = "insert into [payout].[dbo].[tbl_MandateDetachmentApporval]([PolicyNo],[DueDate],[MandateDeatchmentCallID],[CallDesc],[RecvdDateDateFormat],[MandateDeatchmentIPRUConfrimationMailBy],[Upl_date],[upl_name]) values(:policyNo,:dueDate,:mandateDeatchmentCallID,:callDesc,:recvdDateDateFormat,:mandateDeatchmentIPRUconfrimationmailby,(SELECT CAST( GETDATE() AS Date )),('"
		+ username + "'))";
		
		return companyinitiateduplrepo.insertMandateDeatchmentApporvalList(sql, paramList);

	}

	

	@Override
	public void NameMimsatchApporvalUpl(String policyNo, String dueDate, String nameMismatchipruRemark,
			String nameMismatchIPRUconfrimationmailby, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		
        param.addValue("policyNo", policyNo);
        param.addValue("dueDate", dueDate);
        param.addValue("nameMismatchipruRemark", nameMismatchipruRemark);
        param.addValue("nameMismatchIPRUconfrimationmailby", nameMismatchIPRUconfrimationmailby);
        paramList.add(param);
		
	}
	

	@Override
	public String NameMimsatchApporvalUpl(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		jdbctemplate.update("truncate table [payout].[dbo].[tbl_NameMimsatchApporval]");


		String sql = "insert into [payout].[dbo].[tbl_NameMimsatchApporval]([PolicyNo],[DueDate],[NameMismatchIpruRemark],[NameMismatchIPRUConfrimationMailBy],[Upl_date],[upl_name]) values(:policyNo,:dueDate,:nameMismatchipruRemark,:nameMismatchIPRUconfrimationmailby,(SELECT CAST( GETDATE() AS Date )),('"
		+ username + "'))";
		return companyinitiateduplrepo.insertNameMimsatchApporvalList(sql, paramList);

	}



	
	@Override
	public void insertMandateDetachmentRemarkUpl(String discrepancyReason, String reasonCodeNew,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		
        param.addValue("discrepancyReason", discrepancyReason);
        param.addValue("reasonCodeNew", reasonCodeNew);
        paramList.add(param);
		
	}

	@Override
	public String insertMandateDetachmentRemarkUpl(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MandateDetachmentRemark]");


		String sql = "insert into [payout].[dbo].[tbl_MandateDetachmentRemark]([DiscrepancyReason],[ReasonCodeNew],[Upl_date],[upl_name]) values(:discrepancyReason,:reasonCodeNew,(SELECT CAST( GETDATE() AS Date )),('"
		+ username + "'))";
		
		return companyinitiateduplrepo.insertMandateDetachmentRemarList(sql, paramList);

	}

	
	
	@Override
	public void insertbasicd_fileT30(String contractno, String customerclientno, String custfullname,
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
	public String insertbasicd_fileT30(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[basic_dT30]");

		String sql = "insert into [payout].[dbo].[basic_dT30](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
		return companyinitiateduplrepo.insertbasicd_fileT30(sql, paramList);
	}

	@Override
	public void insertglquery_fileR1T30(String contractno, String productcode, String statcode, String custindicato,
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
	public String insertglquery_fileR1T30(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1T30]");

		String sql = "insert into [payout].[dbo].[glregqueryR1T30](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return companyinitiateduplrepo.insertglquery_fileR1T30(sql, paramList);
	}
	// -------------------------------------------------------------------------------------------------------------------------------------------

	
	@Override
	public void insertglquery_fileR1T01(String contractno, String productcode, String statcode, String custindicato,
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
	public String insertglquery_fileR1T01(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1T01]");

		String sql = "insert into [payout].[dbo].[glregqueryR1T01](contractno,productcode,statcode,custindicato,deathdate,srcebus,upl_date,upl_name) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR1T01(sql, paramList);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------


	@Override
	public void insertglquery_fileR1T04(String contractno, String productcode, String statcode, String custindicato,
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
	public String insertglquery_fileR1T04(List<MapSqlParameterSource> paramList, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1T04]");

		String sql = "insert into [payout].[dbo].[glregqueryR1T04](contractno,productcode,statcode,custindicato,deathdate,srcebus,upl_date,upl_name) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR1T30(sql, paramList);
	}
	// -------------------------------------------------------------------------------------------------------------------------------------------


	@Override
	public void insertglquery_fileR2T30(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList.add(param);
	}
	


	@Override
	public String insertglquery_fileR2T30(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2T30]");

		String sql = "insert into [payout].[dbo].[glregqueryR2T30](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return companyinitiateduplrepo.insertglquery_fileR2T30(sql, paramList1);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public void insertglquery_fileR2T01(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList.add(param);
	}

	@Override
	public String insertglquery_fileR2T01(List<MapSqlParameterSource> paramList1, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2T01]");

		String sql = "insert into [payout].[dbo].[glregqueryR2T01](contractno,clntnum,rolediscription,upl_date,upl_name) values(:contractno,:clntnum,:rolediscription,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR2T01(sql, paramList1);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR2T04(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList.add(param);
	}
	


	@Override
	public String insertglquery_fileR2T04(List<MapSqlParameterSource> paramList1, HttpSession s) {


		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2T04]");

		String sql = "insert into [payout].[dbo].[glregqueryR2T04](contractno,clntnum,rolediscription,upl_date,upl_name) values(:contractno,:clntnum,:rolediscription,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR2T30(sql, paramList1);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR3T30(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3T30(List<MapSqlParameterSource> paramList2, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3T30]");

		String sql = "insert into [payout].[dbo].[glregqueryR3T30](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR3T30(sql, paramList2);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------


	@Override
	public void insertglquery_fileR3T01(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3T01(List<MapSqlParameterSource> paramList2, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3T01]");

		String sql = "insert into [payout].[dbo].[glregqueryR3T01](clientnumber,custfullname,upl_date,upl_name) values(:clientnumber,:custfullname,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR3T01(sql, paramList2);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR3T04(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3T04(List<MapSqlParameterSource> paramList2, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3T04]");

		String sql = "insert into [payout].[dbo].[glregqueryR3T04](clientnumber,custfullname,upl_date,upl_name) values(:clientnumber,:custfullname,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR3T30(sql, paramList2);
	}
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR4T30(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4T30(List<MapSqlParameterSource> paramList3, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4T30]");

		String sql = "insert into [payout].[dbo].[glregqueryR4T30](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return companyinitiateduplrepo.insertglquery_fileR4T30(sql, paramList3);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR4T01(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4T01(List<MapSqlParameterSource> paramList3, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4T01]");

		String sql = "insert into [payout].[dbo].[glregqueryR4T01](chdrnum,role,clntnum,upl_date,upl_name) values(:chdrnum,:role,:clntnum,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR4T01(sql, paramList3);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR4T04(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4T04(List<MapSqlParameterSource> paramList3, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4T04]");

		String sql = "insert into [payout].[dbo].[glregqueryR4T04](chdrnum,role,clntnum,upl_date,upl_name) values(:chdrnum,:role,:clntnum,(SELECT CAST( GETDATE() AS Date )),('"	+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR4T30(sql, paramList3);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	
	@Override
	public void insertglquery_fileR5T30(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5T30(List<MapSqlParameterSource> paramList4, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5T30]");

		String sql = "insert into [payout].[dbo].[glregqueryR5T30](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR5T30(sql, paramList4);
	}
	
	
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR5T01(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5T01(List<MapSqlParameterSource> paramList4, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5T01]");

		String sql = "insert into [payout].[dbo].[glregqueryR5T01](clientnumber,custfullname,upl_date,upl_name) values(:clientnumber,:custfullname,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR5T30(sql, paramList4);
	}
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertglquery_fileR5T04(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5T04(List<MapSqlParameterSource> paramList4, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5T04]");

		String sql = "insert into [payout].[dbo].[glregqueryR5T04](clientnumber,custfullname,upl_date,upl_name) values(:clientnumber,:custfullname,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertglquery_fileR5T30(sql, paramList4);
	}

	// -------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public void insertpayinpayout_fileR1T30(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("mandateref", mandateref);
		param.addValue("reqntype", reqntype);
		param.addValue("effdate", effdate);
		param.addValue("bankacc", bankacc);
		param.addValue("bankaccno", bankaccno);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("modify_banckAccNo", bankaccno.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}

	@Override
	public String insertpayinpayout_fileR1T30(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR1T30]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR1T30](contractno,mandateref,reqntype,effdate,bankacc,bankaccno,mandatestatus,modify_banckAccNo) values(:contractno,:mandateref,:reqntype,:effdate,:bankacc,:bankaccno,:mandatestatus,:modify_banckAccNo)";
		return companyinitiateduplrepo.insertpayinpayout_fileR1T30(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR2T30(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankkey", bankkey);
		param.addValue("effdate", effdate);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("mandateref", mandateref);
		param.addValue("facthous", facthous);
		param.addValue("ifsc", ifsc);
		param.addValue("modify_banckAccNo", bankacckey.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList1.add(param);
	}

	@Override
	public String insertpayinpayout_fileR2T30(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR2T30]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR2T30](chdrnum,bankacckey,bankkey,effdate,mandatestatus,mandateref,facthous,ifsc,modify_banckAccNo) values(:chdrnum,:bankacckey,:bankkey,:effdate,:mandatestatus,:mandateref,:facthous,:ifsc,:modify_banckAccNo)";
		return companyinitiateduplrepo.insertpayinpayout_fileR2T30(sql, paramList1);
	}
	
	

	@Override
	public void insertpayinpayout_fileR1T01(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("mandateref", mandateref);
		param.addValue("reqntype", reqntype);
		param.addValue("effdate", effdate);
		param.addValue("bankacc", bankacc);
		param.addValue("bankaccno", bankaccno);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("modify_banckAccNo", bankaccno.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}

	@Override
	public String insertpayinpayout_fileR1T01(List<MapSqlParameterSource> paramList, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR1T01]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR1T01](contractno,mandateref,reqntype,effdate,bankacc,bankaccno,mandatestatus,modify_banckAccNo,upl_date,upl_name) values(:contractno,:mandateref,:reqntype,:effdate,:bankacc,:bankaccno,:mandatestatus,:modify_banckAccNo,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertpayinpayout_fileR1T01(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR2T01(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankkey", bankkey);
		param.addValue("effdate", effdate);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("mandateref", mandateref);
		param.addValue("facthous", facthous);
		param.addValue("ifsc", ifsc);
		param.addValue("modify_banckAccNo", bankacckey.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList1.add(param);
	}

	@Override
	public String insertpayinpayout_fileR2T01(List<MapSqlParameterSource> paramList1, HttpSession s) {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR2T01]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR2T01](chdrnum,bankacckey,bankkey,effdate,mandatestatus,mandateref,facthous,ifsc,modify_banckAccNo,upl_date,upl_name) values(:chdrnum,:bankacckey,:bankkey,:effdate,:mandatestatus,:mandateref,:facthous,:ifsc,:modify_banckAccNo,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
		return companyinitiateduplrepo.insertpayinpayout_fileR2T01(sql, paramList1);
	}


	@Override
	public void insertnameMisMarchIpru(String contractno, String applicationno, String payoutdate, String accountno,
			String ifsccode, String custname, String clientno, String onersname, String makersremark,
			String samplerremark, String ipruremark, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("applicationno", applicationno);
		param.addValue("payoutdate", payoutdate);
		param.addValue("accountno", accountno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("custname", custname);
		param.addValue("clientno", clientno);
		param.addValue("onersname", onersname);
		param.addValue("makersremark", makersremark);
		param.addValue("samplerremark", samplerremark);
		param.addValue("ipruremark", ipruremark);

		paramList.add(param);
	}

	@Override
	public String insertnameMisMarchIpru(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[NameismatchIpruT180]");

		String sql = "insert into [payout].[dbo].[NameismatchIpruT180](contractno,applicationno,payoutdate,accountno,ifsccode,custname,clientno,onersname,makersremark,samplerremark,ipruremark) \r\n"
				+ "values(:contractno,:applicationno,:payoutdate,:accountno,:ifsccode,:custname,:clientno,:onersname,:makersremark,:samplerremark,:ipruremark)";

		/*
		 * int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new
		 * SqlParameterSource[paramList.size()]));
		 * 
		 * jdbctemplate.update(
		 * " update a set a.Final_Remark='OK TO PROCESS', a.Reason = b.samplerremark from  [payout].[dbo].[BaseFileMISAllData] a ,\r\n"
		 * +
		 * " [payout].[dbo].[NameismatchIpruT180] b  where a.contractno = b.contractno  and a.BANKACCKEY = b.accountno and a.IFSC = b.ifsccode and b.ipruremark like '%Ok to process%'"
		 * );
		 * 
		 * jdbctemplate.update(
		 * "  update a set a.Final_Remark='Discrepancy-Detachment Pending', a.Reason = b.samplerremark from  [payout].[dbo].[BaseFileMISAllData] a ,\r\n"
		 * +
		 * " [payout].[dbo].[NameismatchIpruT180] b  where a.contractno = b.contractno  and a.BANKACCKEY = b.accountno and a.IFSC = b.ifsccode and b.ipruremark like '%Not Ok%'"
		 * );
		 * 
		 * jdbctemplate.update(
		 * "update a set a.Final_Remark='Discrepancy-Detachment Pending', a.Reason = b.samplerremark from  [payout].[dbo].[BaseFileMISAllData] a ,\r\n"
		 * +
		 * " [payout].[dbo].[NameismatchIpruT180] b  where a.contractno = b.contractno  and a.BANKACCKEY = b.accountno and a.IFSC = b.ifsccode and b.ipruremark like '%Death Claim%'"
		 * );
		 */

		return companyinitiateduplrepo.insertnameMisMarchIpru(sql, paramList);

	}

	@Override
	public void insertemp_fileT90(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);
		param.addValue("recvdate", recvdate);
		paramList.add(param);
	}

	@Override
	public String insertemp_fileT90(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[epmt90]");

		String sql = "insert into [payout].[dbo].[epmt90](policyno,callid,calltype,subtype,calldesc,recvdate) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate)";
		return companyinitiateduplrepo.insertemp_fileT90(sql, paramList);
	}

	@Override
	public void insertbasicd_fileT90(String contractno, String customerclientno, String custfullname,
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
	public String insertbasicd_fileT90(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[basic_dT90]");

		String sql = "insert into [payout].[dbo].[basic_dT90](contractno,customerclientno,custfullname,policystatus,applicationno) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
		return companyinitiateduplrepo.insertbasicd_fileT90(sql, paramList);
	}

	@Override
	public void insertglquery_fileR1T90(String contractno, String productcode, String statcode, String custindicato,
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
	public String insertglquery_fileR1T90(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR1T90]");

		String sql = "insert into [payout].[dbo].[glregqueryR1T90](contractno,productcode,statcode,custindicato,deathdate,srcebus) values(:contractno,:productcode,:statcode,:custindicato,:deathdate,:srcebus)";
		return companyinitiateduplrepo.insertglquery_fileR1T90(sql, paramList);
	}

	@Override
	public void insertglquery_fileR2T90(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("clntnum", clntnum);
		param.addValue("rolediscription", rolediscription);
		paramList1.add(param);
	}

	@Override
	public String insertglquery_fileR2T90(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR2T90]");

		String sql = "insert into [payout].[dbo].[glregqueryR2T90](contractno,clntnum,rolediscription) values(:contractno,:clntnum,:rolediscription)";
		return companyinitiateduplrepo.insertglquery_fileR2T90(sql, paramList1);
	}

	@Override
	public void insertglquery_fileR3T90(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList2.add(param);
	}

	@Override
	public String insertglquery_fileR3T90(List<MapSqlParameterSource> paramList2, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR3T90]");

		String sql = "insert into [payout].[dbo].[glregqueryR3T90](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR3T90(sql, paramList2);
	}

	@Override
	public void insertglquery_fileR4T90(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

	@Override
	public String insertglquery_fileR4T90(List<MapSqlParameterSource> paramList3, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR4T90]");

		String sql = "insert into [payout].[dbo].[glregqueryR4T90](chdrnum,role,clntnum) values(:chdrnum,:role,:clntnum)";
		return companyinitiateduplrepo.insertglquery_fileR4T90(sql, paramList3);
	}

	@Override
	public void insertglquery_fileR5T90(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientnumber", clientnumber);
		param.addValue("custfullname", custfullname);
		paramList4.add(param);
	}

	@Override
	public String insertglquery_fileR5T90(List<MapSqlParameterSource> paramList4, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[glregqueryR5T90]");

		String sql = "insert into [payout].[dbo].[glregqueryR5T90](clientnumber,custfullname) values(:clientnumber,:custfullname)";
		return companyinitiateduplrepo.insertglquery_fileR5T90(sql, paramList4);
	}

	@Override
	public void insertpayinpayout_fileR1T90(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("mandateref", mandateref);
		param.addValue("reqntype", reqntype);
		param.addValue("effdate", effdate);
		param.addValue("bankacc", bankacc);
		param.addValue("bankaccno", bankaccno);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("modify_banckAccNo", bankaccno.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList.add(param);
	}

	@Override
	public String insertpayinpayout_fileR1T90(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR1T90]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR1T90](contractno,mandateref,reqntype,effdate,bankacc,bankaccno,mandatestatus,modify_banckAccNo) values(:contractno,:mandateref,:reqntype,:effdate,:bankacc,:bankaccno,:mandatestatus,:modify_banckAccNo)";
		return companyinitiateduplrepo.insertpayinpayout_fileR1T90(sql, paramList);
	}

	@Override
	public void insertpayinpayout_fileR2T90(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankkey", bankkey);
		param.addValue("effdate", effdate);
		param.addValue("mandatestatus", mandatestatus);
		param.addValue("mandateref", mandateref);
		param.addValue("facthous", facthous);
		param.addValue("ifsc", ifsc);
		param.addValue("modify_banckAccNo", bankacckey.replace("�", "").replace(".", "").replace(",", "").trim());
		paramList1.add(param);
	}

	@Override
	public String insertpayinpayout_fileR2T90(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payinpayoutdetailsR2T90]");

		String sql = "insert into [payout].[dbo].[payinpayoutdetailsR2T90](chdrnum,bankacckey,bankkey,effdate,mandatestatus,mandateref,facthous,ifsc,modify_banckAccNo) values(:chdrnum,:bankacckey,:bankkey,:effdate,:mandatestatus,:mandateref,:facthous,:ifsc,:modify_banckAccNo)";

		return companyinitiateduplrepo.insertpayinpayout_fileR2T90(sql, paramList1);

	}

	@Override
	public void insertMandateDetach_file(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark,
			List<MapSqlParameterSource> paramList1) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractno", contractno);
		param.addValue("mop", mop);
		param.addValue("factoryHouse", factoryHouse);
		param.addValue("bankBranchCode", bankBranchCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("accno", accno);
		param.addValue("accType", accType);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchedBy", dispatchedBy);
		param.addValue("branchName", branchName);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sasCode", sasCode);
		param.addValue("sasType", sasType);
		param.addValue("clientId", clientId);
		param.addValue("bankDetailRemark", bankDetailRemark);
		param.addValue("pmRemaRK", pmRemaRK);
		param.addValue("mialt", mialt);
		param.addValue("remark", remark);

		paramList1.add(param);

	}

	@Override
	public String insertMandateDetach_file(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MandateDetachment]");

		String sql = "insert into [payout].[dbo].[MandateDetachment](ContractNo, Mode_Of_Payment, FactoryHouse,BankBranchCode,IFSCCode,AcountNo,AccountType,Name,Amount,Type,DispatchBy,BranchName,Instructions,"
				+ " GMID, SAScode, SAStype, ClientId, Bank_details_remark, PMMM_remark,Minor_Altr_remark,Remark4)"
				+ " values(:contractno,:mop,:factoryHouse,:bankBranchCode,:ifscCode,:accno,:accType,:name,:amount,:type,:dispatchedBy"
				+ ",:branchName,:instruction,:gmid,:sasCode,:sasType,:clientId,:bankDetailRemark,:pmRemaRK,:mialt,:remark)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql,
				paramList1.toArray(new SqlParameterSource[paramList1.size()]));

		jdbctemplate.update(
				"update [payout].[dbo].[MandateDetachment] set AcountNo = replace(replace(AcountNo, '.', ''),',','')");

		jdbctemplate.update(
				" update a set a.detachment_status = 'Mandate Attach Done' from [payout].[dbo].[payoutfile] a inner join [payout].[dbo].[MandateDetachment] b on a.contractno = b.ContractNo and a.bankaccno = b.AcountNo");

		return companyinitiateduplrepo.insertMandateDetach_file(sql, paramList1);
	}

	@Override
	public void insertMandateDetachExtra_file(String rowid, String contractno, String mop, String factoryHouse,
			String bankBranchCode, String ifscCode, String accno, String accType, String name, String amount,
			String type, String dispatchedBy, String branchName, String instruction, String gmid, String sasCode,
			String sasType, String jobType, String lotNo, String clientId, String processStep, String bankDetailRemark,
			String pmRemaRK, String mialt, String remark, String mndt, String status, String uid, String fileName,
			String ownerId, String cg20, String payoutrowId, String oldprn, String bankCode, String bankCode2,
			String clientrole, String bankName, String micr, String appNo, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("rowid", rowid);
		param.addValue("contractno", contractno);
		param.addValue("mop", mop);
		param.addValue("factoryHouse", factoryHouse);
		param.addValue("bankBranchCode", bankBranchCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("accno", accno);
		param.addValue("accType", accType);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchedBy", dispatchedBy);
		param.addValue("branchName", branchName);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sasCode", sasCode);
		param.addValue("sasType", sasType);
		param.addValue("jobType", jobType);
		param.addValue("lotNo", lotNo);
		param.addValue("clientId", clientId);
		param.addValue("processStep", processStep);
		param.addValue("bankDetailRemark", bankDetailRemark);
		param.addValue("pmRemaRK", pmRemaRK);
		param.addValue("mialt", mialt);
		param.addValue("remark", remark);
		param.addValue("mndt", mndt);
		param.addValue("status", status);
		param.addValue("uid", uid);
		param.addValue("fileName", fileName);
		param.addValue("ownerId", ownerId);
		param.addValue("cg20", cg20);
		param.addValue("payoutrowId", payoutrowId);
		param.addValue("oldprn", oldprn);
		param.addValue("bankCode", bankCode);
		param.addValue("bankCode2", bankCode2);
		param.addValue("clientrole", clientrole);
		param.addValue("bankName", bankName);
		param.addValue("micr", micr);
		param.addValue("appNo", appNo);

		paramList.add(param);
	}

	@Override
	public String insertMandateDetachExtra_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MandateDetachExtra_file]");

		String sql = "INSERT INTO [payout].[dbo].[MandateDetachExtra_file] \r\n"
				+ "(rowid, contractno, mop, factoryHouse, bankBranchCode, ifscCode, accno, accType, \r\n"
				+ " name, amount, type, dispatchedBy, branchName, instruction, gmid, sasCode, \r\n"
				+ " sasType, jobType, lotNo, clientId, processStep, bankDetailRemark, pmRemaRK, \r\n"
				+ " mialt, remark, mndt, status, uid, fileName, ownerId, cg20, payoutrowId, oldprn, \r\n"
				+ " bankCode, bankCode2, clientrole, bankName, micr, appNo)\r\n" + "VALUES \r\n"
				+ "(:rowid, :contractno, :mop, :factoryHouse, :bankBranchCode, :ifscCode, :accno, :accType, \r\n"
				+ " :name, :amount, :type, :dispatchedBy, :branchName, :instruction, :gmid, :sasCode, \r\n"
				+ " :sasType, :jobType, :lotNo, :clientId, :processStep, :bankDetailRemark, :pmRemaRK, \r\n"
				+ " :mialt, :remark, :mndt, :status, :uid, :fileName, :ownerId, :cg20, :payoutrowId, :oldprn, \r\n"
				+ " :bankCode, :bankCode2, :clientrole, :bankName, :micr, :appNo)";

//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		jdbctemplate.update(
				"update [payout].[dbo].[MandateDetachExtra_file] set accno = replace(replace(accno, '.', ''),',','')");

		jdbctemplate.update(
				"update a set  a.bank_details_remark_Mandate = b.bankDetailRemark,a.jobDate = b.jobType,a.attachDetachStatus=b.status, a.detachment_status = 'Mandate Attach Done' from [payout].[dbo].[payoutfile] a inner join [payout].[dbo].[MandateDetachExtra_file] b on a.contractno = b.ContractNo and a.bankaccno = b.accno");

		return companyinitiateduplrepo.insertMandateDetachExtra_file(sql, paramList);
	}

	@Override
	public void insertMandateAttach_fileT90(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark,
			List<MapSqlParameterSource> paramList1) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractno", contractno);
		param.addValue("mop", mop);
		param.addValue("factoryHouse", factoryHouse);
		param.addValue("bankBranchCode", bankBranchCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("accno", accno);
		param.addValue("accType", accType);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchedBy", dispatchedBy);
		param.addValue("branchName", branchName);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sasCode", sasCode);
		param.addValue("sasType", sasType);
		param.addValue("clientId", clientId);
		param.addValue("bankDetailRemark", bankDetailRemark);
		param.addValue("pmRemaRK", pmRemaRK);
		param.addValue("mialt", mialt);
		param.addValue("remark", remark);

		paramList1.add(param);

	}

	@Override
	public String insertMandateAttach_fileT90(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MandateAttachT90]");

		String sql = "insert into [payout].[dbo].[MandateAttachT90](ContractNo, Mode_Of_Payment, FactoryHouse,BankBranchCode,IFSCCode,AcountNo,AccountType,Name,Amount,Type,DispatchBy,BranchName,Instructions,"
				+ " GMID, SAScode, SAStype, ClientId, Bank_details_remark, PMMM_remark,Minor_Altr_remark,Remark4)"
				+ " values(:contractno,:mop,:factoryHouse,:bankBranchCode,:ifscCode,:accno,:accType,:name,:amount,:type,:dispatchedBy"
				+ ",:branchName,:instruction,:gmid,:sasCode,:sasType,:clientId,:bankDetailRemark,:pmRemaRK,:mialt,:remark)";

		// int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList1.toArray(new
		// SqlParameterSource[paramList1.size()]));

		// jdbctemplate.update("update [payout].[dbo].[MandateAttachT90] set AcountNo =
		// replace(replace(AcountNo, '.', ''),',','')");

//		jdbctemplate.update(" update a set a.detachment_status = 'Mandate Attach Done' from [payout].[dbo].[tbl_payoutfileT90] a inner join [payout].[dbo].[MandateAttachT90] b on a.contractno = b.ContractNo and a.bankaccno = b.AcountNo");		

		return companyinitiateduplrepo.insertMandateDetach_file(sql, paramList1);
	}

	@Override
	public void insertMandateDetachExtra_fileT90(String rowid, String contractno, String mop, String factoryHouse,
			String bankBranchCode, String ifscCode, String accno, String accType, String name, String amount,
			String type, String dispatchedBy, String branchName, String instruction, String gmid, String sasCode,
			String sasType, String jobType, String lotNo, String clientId, String processStep, String bankDetailRemark,
			String pmRemaRK, String mialt, String remark, String mndt, String status, String uid, String fileName,
			String ownerId, String cg20, String payoutrowId, String oldprn, String bankCode, String bankCode2,
			String clientrole, String bankName, String micr, String appNo, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("rowid", rowid);
		param.addValue("contractno", contractno);
		param.addValue("mop", mop);
		param.addValue("factoryHouse", factoryHouse);
		param.addValue("bankBranchCode", bankBranchCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("accno", accno);
		param.addValue("accType", accType);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchedBy", dispatchedBy);
		param.addValue("branchName", branchName);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sasCode", sasCode);
		param.addValue("sasType", sasType);
		param.addValue("jobType", jobType);
		param.addValue("lotNo", lotNo);
		param.addValue("clientId", clientId);
		param.addValue("processStep", processStep);
		param.addValue("bankDetailRemark", bankDetailRemark);
		param.addValue("pmRemaRK", pmRemaRK);
		param.addValue("mialt", mialt);
		param.addValue("remark", remark);
		param.addValue("mndt", mndt);
		param.addValue("status", status);
		param.addValue("uid", uid);
		param.addValue("fileName", fileName);
		param.addValue("ownerId", ownerId);
		param.addValue("cg20", cg20);
		param.addValue("payoutrowId", payoutrowId);
		param.addValue("oldprn", oldprn);
		param.addValue("bankCode", bankCode);
		param.addValue("bankCode2", bankCode2);
		param.addValue("clientrole", clientrole);
		param.addValue("bankName", bankName);
		param.addValue("micr", micr);
		param.addValue("appNo", appNo);

		paramList.add(param);
	}

	@Override
	public String insertMandateDetachExtra_fileT90(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MandateDetachExtra_fileT90]");

		String sql = "INSERT INTO [payout].[dbo].[MandateDetachExtra_fileT90] \r\n"
				+ "(rowid, contractno, mop, factoryHouse, bankBranchCode, ifscCode, accno, accType, \r\n"
				+ " name, amount, type, dispatchedBy, branchName, instruction, gmid, sasCode, \r\n"
				+ " sasType, jobType, lotNo, clientId, processStep, bankDetailRemark, pmRemaRK, \r\n"
				+ " mialt, remark, mndt, status, uid, fileName, ownerId, cg20, payoutrowId, oldprn, \r\n"
				+ " bankCode, bankCode2, clientrole, bankName, micr, appNo)\r\n" + "VALUES \r\n"
				+ "(:rowid, :contractno, :mop, :factoryHouse, :bankBranchCode, :ifscCode, :accno, :accType, \r\n"
				+ " :name, :amount, :type, :dispatchedBy, :branchName, :instruction, :gmid, :sasCode, \r\n"
				+ " :sasType, :jobType, :lotNo, :clientId, :processStep, :bankDetailRemark, :pmRemaRK, \r\n"
				+ " :mialt, :remark, :mndt, :status, :uid, :fileName, :ownerId, :cg20, :payoutrowId, :oldprn, \r\n"
				+ " :bankCode, :bankCode2, :clientrole, :bankName, :micr, :appNo)";

//		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

		return companyinitiateduplrepo.insertMandateDetachExtra_fileT90(sql, paramList);
	}

	@Override
	public void insertDeatchmentT90(String policy, String type, String payoutDate, String callid,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policy", policy);
		param.addValue("type", type);
		param.addValue("payoutDate", payoutDate);
		param.addValue("callid", callid);
		paramList.add(param);
	}

	@Override
	public String insertDeatchmentT90(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_DetachmentDoneT90]");

		String sql = "insert into [payout].[dbo].[tbl_DetachmentDoneT90](Policy,TYPE,PAYOUT_DATE,CALLID,Upl_date,upl_name) values(:policy,:type,:payoutDate,:callid,'"
				+ today + "',('" + username + "'))";

		return companyinitiateduplrepo.insertDeatchmentT90(sql, paramList);

	}

	@Override
	public void insertMandateAttachT90_file(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark,
			List<MapSqlParameterSource> paramList1) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("contractno", contractno);
		param.addValue("mop", mop);
		param.addValue("factoryHouse", factoryHouse);
		param.addValue("bankBranchCode", bankBranchCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("accno", accno);
		param.addValue("accType", accType);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchedBy", dispatchedBy);
		param.addValue("branchName", branchName);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sasCode", sasCode);
		param.addValue("sasType", sasType);
		param.addValue("clientId", clientId);
		param.addValue("bankDetailRemark", bankDetailRemark);
		param.addValue("pmRemaRK", pmRemaRK);
		param.addValue("mialt", mialt);
		param.addValue("remark", remark);

		paramList1.add(param);

	}

	@Override
	public String insertMandateAttachT90_file(List<MapSqlParameterSource> paramList1, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MandateAttachT90]");

		String sql = "insert into [payout].[dbo].[MandateAttachT90](ContractNo, Mode_Of_Payment, FactoryHouse,BankBranchCode,IFSCCode,AcountNo,AccountType,Name,Amount,Type,DispatchBy,BranchName,Instructions,"
				+ " GMID, SAScode, SAStype, ClientId, Bank_details_remark, PMMM_remark,Minor_Altr_remark,Remark4)"
				+ " values(:contractno,:mop,:factoryHouse,:bankBranchCode,:ifscCode,:accno,:accType,:name,:amount,:type,:dispatchedBy"
				+ ",:branchName,:instruction,:gmid,:sasCode,:sasType,:clientId,:bankDetailRemark,:pmRemaRK,:mialt,:remark)";

		return companyinitiateduplrepo.insertMandateAttachT90_file(sql, paramList1);
	}

	@Override
	public void insertemail_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("policyno", policyno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("calldesc", calldesc);

		paramList.add(param);

	}

	@Override
	public String insertemail_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[MailFileTest]");

		String sql = "insert into [payout].[dbo].[MailFileTest](policyno, callid, calltype,subtype,calldesc)\r\n"
				+ "values(:policyno,:callid,:calltype,:subtype,:calldesc)";

		return companyinitiateduplrepo.insertemail_file(sql, paramList);
	}


	
	




	@Override
	
	public String insertsruonersdata(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[sruonersdata]");

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		//Timestamp uploadedOn = new Timestamp(System.currentTimeMillis());
      DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		//DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		String today = Formatter.format(date);

	//	String sql = "insert into [payout].[dbo].[onersdata](policyno,lifeasianame,accountno,ifsccode,paymentreason,uploadedby,uploadedon,ibankuploadtime
		//,bankbenename,bankstatus,bankrefno,bankremark,namematchstatus,finalstatus,statusremarks,finalstatusby,finalstatustime,upl_date,upl_name) 
		//values(:policyno,:lifeasianame,:accountno,:ifsccode,:paymentreason,:uploadedby,:uploadedon,:ibankuploadtime,:bankbenename,:bankstatus,:bankrefno,:bankremark,:namematchstatus,:finalstatus,:statusremarks,:finalstatusby,:finalstatustime,'"
			//	+ today + "',('" + username + "'))";
		
		String sql =
				"INSERT INTO payout.dbo.sruonersdata " +
				"(policyno, lifeasianame, accountno, ifsccode, paymentreason, " +
				" uploadedby, uploadedon, bankbenename, bankstatus, bankrefno, " +
				" statusremarks, finalstatus, bankprn, namematchpercentage, namematchstatus) " +
				"VALUES " +
				"(:policyno, :lifeasianame, :accountno, :ifsccode, :paymentreason, " +
				" '" + username + "', '" + today + "', :bankbenename, :bankstatus, :bankrefno, " +
				" :statusremarks, :finalstatus, :bankprn, :namematchpercentage, :namematchstatus)";

	
		
		//String sql = "insert into [payout].[dbo].[sruonersdata](policyno,lifeasianame,accountno,ifsccode,paymentreason,uploadedby,uploadedon,bankbenename,bankstatus,bankrefno,statusremarks,finalstatus,bankprn,namematchpercentage,namematchstatus) values(:policyno,:lifeasianame,:accountno,:ifsccode,:paymentreason," + username +" ,"+ today + ",:bankbenename,:bankstatus,:bankrefno,:statusremarks,:finalstatus,:bankprn,:namematchpercentage,:namematchstatus)";  
		
	
		return companyinitiateduplrepo.insertsruonersdata(sql, paramList);
	}
	
	public void insertsruonersdata(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String bankbenename, String bankstatus,
			String bankrefno, String statusremarks, String finalstatus, String bankprn, String namematchpercentage,
			String namematchstatus, List<MapSqlParameterSource>  paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyno", policyno);
		param.addValue("lifeasianame", lifeasianame);
		param.addValue("accountno", accountno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("paymentreason", paymentreason);
	//	param.addValue("uploadedby", username);
	//	param.addValue("uploadedon", new Timestamp(System.currentTimeMillis()));
	//	param.addValue("uploadedby", uploadedby);
	//	param.addValue("uploadedon", uploadedon);
        param.addValue("bankbenename", bankbenename);
		param.addValue("bankstatus", bankstatus);
		param.addValue("bankrefno", bankrefno);
		param.addValue("statusremarks", statusremarks);
		param.addValue("finalstatus", finalstatus);
		param.addValue("bankprn", bankprn);
		param.addValue("namematchpercentage", namematchpercentage);
		param.addValue("namematchstatus", namematchstatus);
		paramList.add(param);
	}

	@Override
	public void insertPolicyCallDescUpload(String policyno, String calldesc, String recvdDateDateFormat,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String insertPolicyCallDescUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}


}
	