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


}
	