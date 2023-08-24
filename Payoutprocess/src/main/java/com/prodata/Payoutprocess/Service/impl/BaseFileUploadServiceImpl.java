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

import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
public class BaseFileUploadServiceImpl implements BaseFileUploadService {

	@Autowired
	BaseFileUploadRepo companyinitiateduplrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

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
	public String insertbasicdepmfile(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_BasicDepm]");

		String sql = "insert into [payout].[dbo].[tbl_BasicDepm](contractNo,CustomerClientNo,CustFullName,policyStatus,applicationNo) values (:contractno,:customerclientno,:custfullname,:policystatus,:applicationno)";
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
	
	//--------------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[emp]");

		String sql = "insert into [payout].[dbo].[emp](policyno,callid,calltype,subtype,calldesc,recvdate) values(:policyno,:callid,:calltype,:subtype,:calldesc,:recvdate)";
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

		String sql = "insert into [payout].[dbo].[payoutfile](contractno,maturitydate,type,T04_DueDate,upl_date,upl_name,flag) values(:contractno,:maturitydate,:type,:maturitydate,'"
				+ today + "',('" + username + "'),'Y')";
		return companyinitiateduplrepo.insertpayout_file(sql, paramList);
	}

	@Override
	public void insertpayout_file(String contractno, Date maturitydate, String type,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("maturitydate", maturitydate);
		param.addValue("type", type);
		param.addValue("deuDate", maturitydate);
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

	

	

}
