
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
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SruUploadService;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SruUploadRepo;

@Service
public class SruUploadServiceImpl implements SruUploadService {

	@Autowired
	SruUploadRepo assignmentbasedrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

//	@Override
//	public void insertsrufile(List<MapSqlParameterSource> paramList, HttpSession s) {
//
//		try {
//
//			UserModel user = (UserModel) s.getAttribute("user");
//			String username = user.getEmpid();
//
//			Date date = Calendar.getInstance().getTime();
//			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
//			String today = Formatter.format(date);
//
//			String sql = "if not exists(select 1 from [payout].[dbo].[sru_masterfile] where policyno = :policyno and callid = :callid) "
//					+ "insert into [payout].[dbo].[sru_masterfile]"
//					+ "([callid],[policyno],[applicationno],[assigneddate],[assignedtime],[assignedby],[assigneegroup],"
//					+ "[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],[recvddate],[calltype],[subtype],"
//					+ "[tracker],[callstatus],[source],[reference],[tat],[callcategory],[owner],[hni],[productname],[prodcode],"
//					+ "[agentid],[advisorname],[status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],"
//					+ "[phone2],[location],[flag],[upl_date],[upl_name],[assignto],[CurrentStatus],[remarks]) values "
//					+ "(:callid,:policyno,:applicationno,:assigneddate,:assignedtime,:assignedby,:assigneegroup,"
//					+ ":assigneesubgroup,:assignee,:notesbyassignor,:notesbyassignee,:recvddate,:calltype,"
//					+ ":subtype,:tracker,:callstatus,:source,:reference,:tat,:callcategory,:owner,:hni,:productname,"
//					+ ":prodcode,:agentid,:advisorname,:status,:closuretype,:firstname,:lastname,:emailid,:mobileno,"
//					+ ":phone1,:phone2,:location,'Y','" + today + "',('" + username + "'),('" + username + "'),"
//					+ "'DE POOL','Freash Case')";
//
//			String sql1 = "if exists(select 1 from [payout].[dbo].[sru_masterfile] where policyno = :policyno and callid = :callid )"
//					+ "update [payout].[dbo].[sru_masterfile] set [callid]=:callid,policyno=:policyno,applicationno=:applicationno,"
//					+ "assigneddate=:assigneddate,assignedtime=:assignedtime,assignedby=:assignedby,assigneegroup=:assigneegroup,"
//					+ "assigneesubgroup=:assigneesubgroup,assignee=:assignee,notesbyassignor=:notesbyassignor,"
//					+ "notesbyassignee=:notesbyassignee,recvddate=:recvddate,calltype=:calltype,subtype=:subtype,tracker=:tracker,"
//					+ "callstatus=:callstatus,source=:source,reference=:reference,tat=:tat,[callcategory]=:callcategory,"
//					+ "[owner]=:owner,[hni]=:hni,[productname]=:productname,[prodcode]=:prodcode,[agentid]=:agentid,"
//					+ "[advisorname]=:advisorname,[status]=:status,[closuretype]=:closuretype,[firstname]=:firstname,"
//					+ "[lastname]=:lastname,[emailid]=:emailid,[mobileno]=:mobileno,[phone1]=:phone1,[phone2]=:phone2,"
//					+ "[location]=:location,CurrentStatus='DE POOL',remarks='Reassign Case',flag='Y',upl_date='"
//					+ today + "',upl_name='" + username + "',assignto='" + username
//					+ "'   where policyno = :policyno and callid = :callid";
//
//			assignmentbasedrepo.insertsrufile(sql, sql1, paramList);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//	}

	@Override
	public String insertSruUploadFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			jdbctemplate.update("truncate table [payout].[dbo].[sru_UploadFile]");

//			String sql = "insert into [payout].[dbo].[sru_UploadFile]([callid],[custType],[recvddate],[recvdTime],[assigneddate],"
//					+ "[assignedtime],[assignedby],[callcategory],[masterCallType],[calltype],[subtype],[owner],[commitTat],"
//					+ "[escDate],[tracker],[CallSourceRef],[status],[aging],[agingHHMM],[hni],[prodcode],[nri],[applicationno],[policyno],[channelDiscreption],notesbyassignor,[flag],[upl_name],[upl_date],[assignto],[CurrentStatus])"
//					+ " values (:callid,:custType,:recvddate,:recvdTime,:assigneddate,:assignedtime,:assignedby,"
//					+ ":callcategory,:masterCallType,:calltype,:subtype,:owner,:commitTat,:escDate,:tracker,:CallSourceRef,:status,:aging,:agingHHMM,:hni,:prodcode,:nri,:applicationno,:policyno,:channelDiscreption,:notesByAssignor, 'Y',('"
//					+ username + "'),'" + today + "',('" + username + "'),'DE POOL')"
//					+ "where not exist( "
//					+ "select 1 from [payout].[dbo].[sru_UploadFile]"
//					+ "where callid   = :callid"
//					+ " and policyno = :policyno"
//					+ ")";
					
			


//			jdbctemplate.update("delete from sru_UploadFile where owner !='SRU'");

//			String sql = "insert into [payout].[dbo].[sru_UploadFile]([callid],[policyno],[applicationno],[assigneddate],[assignedtime],"
//					+ "[assignedby],[assigneegroup],[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],[recvddate],[calltype],"
//					+ "[subtype],[tracker],[callstatus],[source],[reference],[tat],[callcategory],[owner],[hni],[productname],[prodcode],[agentid],"
//					+ "[advisorname],[status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],[phone2],[location],[flag],[upl_name],[upl_date],[assignto],[CurrentStatus])"
//					+ " values (:callid,:policyno,:applicationno,:assigneddate,:assignedtime,:assignedby,:assigneegroup,"
//					+ ":assigneesubgroup,:assignee,:notesbyassignor,:notesbyassignee,:recvddate,:calltype,:subtype,:tracker,:callstatus,:source,:reference,"
//					+ ":tat,:callcategory,:owner,:hni,:productname,:prodcode,:agentid,:advisorname,:status,:closuretype,:firstname,:lastname,:emailid,:mobileno,"
//					+ ":phone1,:phone2,:location,'Y',('" + username + "'),'" + today + "',('" + username
//					+ "'),'DE POOL')";
			
//			String sql =
//				    "IF NOT EXISTS ( " +
//				    "   SELECT 1 FROM [payout].[dbo].[sru_UploadFile] " +
//				    "   WHERE callid = :callid " +
//				    "     AND policyno = :policyno " +
//				    ") " +
//				    "BEGIN " +
//				    " INSERT INTO [payout].[dbo].[sru_UploadFile] ( " +
//				    "  [callid],[custType],[recvddate],[recvdTime],[assigneddate], " +
//				    "  [assignedtime],[assignedby],[callcategory],[masterCallType],[calltype], " +
//				    "  [subtype],[owner],[commitTat],[escDate],[tracker],[CallSourceRef], " +
//				    "  [status],[aging],[agingHHMM],[hni],[prodcode],[nri], " +
//				    "  [applicationno],[policyno],[channelDiscreption],notesbyassignor, " +
//				    "  [flag],[upl_name],[upl_date],[CurrentStatus] ) " +
//
//				    " VALUES ( " +
//				    "  :callid,:custType,:recvddate,:recvdTime,:assigneddate, " +
//				    "  :assignedtime,:assignedby,:callcategory,:masterCallType,:calltype, " +
//				    "  :subtype,:owner,:commitTat,:escDate,:tracker,:CallSourceRef, " +
//				    "  :status,:aging,:agingHHMM,:hni,:prodcode,:nri, " +
//				    "  :applicationno,:policyno,:channelDiscreption,:notesByAssignor, " +
//				    "  'Y','" + username + "','" + today + "','DE POOL' " +
//				    " ) " +
//				    "END";
			
			String sql =
				    "IF NOT EXISTS ( " +
				    "   SELECT 1 FROM [payout].[dbo].[sru_UploadFile] " +
				    "   WHERE callid = :callid " +
				    "     AND policyno = :policyno " +
				    ") " +
				    "BEGIN " +
				    " INSERT INTO [payout].[dbo].[sru_UploadFile] ( " +
				    "  [callid], [custType], [recvddate], [recvdTime], [assigneddate], " +
				    "  [assignedtime], [assignedby], [callcategory], [masterCallType], [calltype], " +
				    "  [subtype], [owner], [commitTat], [escDate], [tracker], [CallSourceRef], " +
				    "  [status], [aging], [agingHHMM], [hni], [prodcode], [nri], " +
				    "  [applicationno], [policyno], [channelDiscreption], [notesbyassignor], " +
				    "  [ChequeType], " +  // <--- Added columns
				    "  [flag], [upl_name], [upl_date], [CurrentStatus] " +
				    " ) " +
				    " VALUES ( " +
				    "  :callid, :custType, :recvddate, :recvdTime, :assigneddate, " +
				    "  :assignedtime, :assignedby, :callcategory, :masterCallType, :calltype, " +
				    "  :subtype, :owner, :commitTat, :escDate, :tracker, :CallSourceRef, " +
				    "  :status, :aging, :agingHHMM, :hni, :prodcode, :nri, " +
				    "  :applicationno, :policyno, :channelDiscreption, :notesByAssignor, " +
				    "  :chequeType, " +  // <--- Bind your Java variables here
				    "  'Y', '" + username + "', '" + today + "', 'DE POOL' " +
				    " ) " +
				    "END";

  



			return assignmentbasedrepo.insertSruFile(sql, paramList);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;

	}

	@Override
	public void insertsrufile(String callid, String custType, String recvddate, String recvdTime, String assigneddate,
			String assignedtime, String assignedby, String callcategory, String masterCallType, String calltype,
			String subtype, String owner, int commitTat, String escDate, String tracker, String CallSourceRef,
			String status, String aging, String agingHHMM, String hni, String prodcode, String nri,
			String applicationno, String policyno, String channelDiscreption, String notesByAssignor,String chequeType,
			List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			MapSqlParameterSource param = new MapSqlParameterSource();
			param.addValue("callid", callid);
			param.addValue("custType", custType);
			param.addValue("recvddate", recvddate);
			param.addValue("recvdTime", recvdTime);
			param.addValue("assigneddate", assigneddate);
			param.addValue("assignedtime", assignedtime);
			param.addValue("assignedby", assignedby);
			param.addValue("callcategory", callcategory);
			param.addValue("masterCallType", masterCallType);
			param.addValue("calltype", calltype);
			param.addValue("subtype", subtype);
			param.addValue("owner", owner);
			param.addValue("commitTat", commitTat);
			param.addValue("escDate", escDate);
			param.addValue("tracker", tracker);
			param.addValue("CallSourceRef", CallSourceRef);
			param.addValue("status", status);
			param.addValue("aging", aging);
			param.addValue("agingHHMM", agingHHMM);
			param.addValue("hni", hni);
			param.addValue("prodcode", prodcode);
			param.addValue("nri", nri);
			param.addValue("applicationno", applicationno);
			param.addValue("policyno", policyno);
			param.addValue("channelDiscreption", channelDiscreption);
			param.addValue("notesByAssignor", notesByAssignor);
//			params.addValue("paymentmode", paymentmode);
		    param.addValue("chequeType", chequeType);
//			param.addValue("advisorname", advisorname);
//			param.addValue("status", status);
//			param.addValue("closuretype", closuretype);
//			param.addValue("firstname", firstname);
//			param.addValue("lastname", lastname);
//			param.addValue("emailid", emailid);
//			param.addValue("mobileno", mobileno);
//			param.addValue("phone1", phone1);
//			param.addValue("phone2", phone2);
//			param.addValue("location", location);
//			param.addValue("username", username);
//			param.addValue("today", today);

			paramList.add(param);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	@Override
	public String insertEmailData(List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			jdbctemplate.update("truncate table [payout].[dbo].[sru_UploadFile]");

			String sql = "insert into [payout].[dbo].[sru_UploadFile]([callid],[policyno],[flag],[upl_name],[upl_date],[assignto],[CurrentStatus])"
					+ " values (:callid,:policyno,'Y',('" + username + "'),'" + today + "',('" + username
					+ "'),'DE POOL')";

			return assignmentbasedrepo.insertEmailData(sql, paramList);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;

	}

	@Override
	public void insertEmailData(String callid, String policyno, List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			MapSqlParameterSource param = new MapSqlParameterSource();
			param.addValue("callid", callid);
			param.addValue("policyno", policyno);
			paramList.add(param);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	@Override
	public String queryExe(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("delete from sru_UploadFile where owner !='SRU'");

		jdbctemplate.update(
				"update a set a.remarks='Assign to SRU' , a.flag='Y' , a.CurrentStatus='DE POOL' FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[sru_UploadFile] b where a.policyno=b.policyno and a.callid=b.callid and a.CurrentStatus='DISCREPANCY POOL'");

//		jdbctemplate.update("");

		jdbctemplate.update(
				"update a set a.remarks='Assign to SRU' FROM [payout].[dbo].[sru_UploadFile] a,[payout].[dbo].sru_masterfile b where a.policyno=b.policyno and a.callid=b.callid and b.CurrentStatus='DISCREPANCY POOL'");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_UploadFile] set remarks = 'Fresh Case' , CurrentStatus='DE POOL' , flag='Y' where remarks is NULL");

		// jdbctemplate.update(
//				"insert into [payout].[dbo].[sru_masterfile] ([callid],[policyno],[applicationno],[assigneddate],[assignedtime],[assignedby],[assigneegroup],[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],[recvddate],[calltype],[subtype],[tracker],[callstatus],[source],[reference],[tat],[callcategory],[owner],[hni],[productname],[prodcode],[agentid],[advisorname],[status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],[phone2],[location],flag,upl_name,upl_date,assignto,CurrentStatus,remarks,productcode) select [callid],[policyno],[applicationno],[assigneddate],[assignedtime],[assignedby],[assigneegroup],[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],[recvddate],[calltype],[subtype],[tracker],[callstatus],[source],[reference],[tat],[callcategory],[owner],[hni],[productname],[prodcode],[agentid],[advisorname],[status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],[phone2],[location],flag,upl_name,upl_date,assignto,CurrentStatus,remarks,prodcode from [payout].[dbo].[sru_UploadFile] where remarks = 'Fresh Case'");

		jdbctemplate.update("INSERT INTO [payout].[dbo].[sru_masterfile]\r\n" + "(\r\n"
				+ "    [callid],[policyno],[applicationno],[assigneddate],[assignedtime],[assignedby],\r\n"
				+ "    [assigneegroup],[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],\r\n"
				+ "    [recvddate],[calltype],[subtype],[tracker],[callstatus],[source],[reference],\r\n"
				+ "    [tat],[callcategory],[owner],[hni],[productname],[prodcode],[agentid],[advisorname],\r\n"
				+ "    [status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],\r\n"
				+ "    [phone2],[location],flag,upl_name,upl_date,assignto,CurrentStatus,remarks,productcode\r\n"
				+ ")\r\n" + "SELECT \r\n"
				+ "    [callid],[policyno],[applicationno],[assigneddate],[assignedtime],[assignedby],\r\n"
				+ "    [assigneegroup],[assigneesubgroup],[assignee],[notesbyassignor],[notesbyassignee],\r\n"
				+ "    [recvddate],[calltype],[subtype],[tracker],[callstatus],[source],[reference],\r\n"
				+ "    [tat],[callcategory],[owner],[hni],[productname],[prodcode],[agentid],[advisorname],\r\n"
				+ "    [status],[closuretype],[firstname],[lastname],[emailid],[mobileno],[phone1],\r\n"
				+ "    [phone2],[location],flag,upl_name,upl_date,assignto,CurrentStatus,remarks,prodcode\r\n"
				+ "FROM [payout].[dbo].[sru_UploadFile] U\r\n" + "WHERE remarks = 'Fresh Case'\r\n"
				+ "AND NOT EXISTS (\r\n" + "    SELECT 1 \r\n" + "    FROM [payout].[dbo].[sru_masterfile] M\r\n"
				+ "    WHERE M.callid = U.callid\r\n" + ");\r\n" + "");

//		String LotNumber = jdbctemplate.queryForObject("SELECT MAX(lotNumberNumeric) FROM sru_masterfile ",
//				String.class);
//		
//		System.out.println("LOt Number is" + LotNumber);
//
//		jdbctemplate.update(
//				"update a set a.LotNumber='LOT-'+ (LotNumber+1), (LotNumber+1) from sru_masterfile a , sru_UploadFile b \r\n"
//						+ "where a.callid=b.callid and a.remarks='Fresh Case' and a.CurrentStatus='DE POOL' \r\n"
//						+ "and a.policyno=b.policyno and  CONVERT(DATE, a.upl_date, 105) = CONVERT(DATE, GETDATE()) and LotNumber is null");

		// Fetch the maximum lot number
		Integer lotNumber = jdbctemplate.queryForObject(
				"SELECT MAX(lotNumberNumeric) FROM sru_masterfile  where CONVERT(DATE, upl_date, 105) = CONVERT(DATE, GETDATE())",
				Integer.class);

		// Increment it for the new lot number
		int newLotNumber = (lotNumber != null ? lotNumber + 1 : 1); // Start from 1 if lotNumber is null

		System.out.println("Lot Number is: " + newLotNumber);

		jdbctemplate.update(
				"update sru_masterfile set lotNumberNumeric =  ? where CONVERT(DATE, upl_date, 105) = CONVERT(DATE, GETDATE()) and  lotNumberNumeric is null",
				newLotNumber);

		jdbctemplate.update(
				"update sru_masterfile set LotNumber = 'LOT - ' + lotNumberNumeric where LotNumber is null and CurrentStatus='DE POOL' and remarks = 'Fresh Case'");

//		jdbctemplate.update(
//				"update a set a.LotNumber='LOT-'+ (lotNumberNumeric+1), (lotNumberNumeric+1) from sru_masterfile a , sru_UploadFile b \r\n"
//						+ "where a.callid=b.callid and a.remarks='Fresh Case' and a.CurrentStatus='DE POOL' \r\n"
//						+ "and a.policyno=b.policyno and  CONVERT(DATE, a.upl_date, 105) = CONVERT(DATE, GETDATE()) and LotNumber is null");

		jdbctemplate.update(
				"update [payout].[dbo].[sru_FileName] set freshCase=(select count(*) from sru_masterfile where remarks = 'Fresh Case') where fileName='Assignment Report'");

		jdbctemplate.update(
				"update [payout].[dbo].[sru_FileName] set total=(select count(*) from sru_masterfile where remarks in ('Fresh Case','Assign to SRU')) where fileName='Assignment Report'");
		jdbctemplate.update(
				"update [payout].[dbo].[sru_FileName] set reAssignCase = (select count(*) from sru_masterfile where remarks = 'Assign to SRU') where fileName='Assignment Report'");

		jdbctemplate.update("update [payout].[dbo].[sru_FileName] set emp_id='" + username
				+ "' where fileName='Assignment Report'");

//		jdbctemplate.update(
//				"update sru_masterfile set sru_masterfile.CurrentStatus='Call Closed', sru_masterfile.remarks='Call Closed', sru_masterfile.callclose_flag='Y'  where sru_masterfile.callid not in (select callid from cncfile)");

		jdbctemplate.update(
				"update sru_masterfile set  sru_masterfile.callclose_flag='Y' where sru_masterfile.callid not in (select callid from cncfile)");

		jdbctemplate.update("update [payout].[dbo].[sru_masterfile] set Hold_flag = NULL");

		jdbctemplate.update(
				"update a set a.Hold_callId=b.[call id],a.Hold_contractNo=b.[contract no],a.Hold_Source=b.source,a.Hold_Subtype=b.subtype,a.Hold_ownership=b.ownership,a.Hold_Department=b.department,a.Hold_flag='Yes' FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].holdfile b where a.policyno=b.[contract no]");

		jdbctemplate.update("update [payout].[dbo].[sru_FileName] set flag='N' where fileName='Assignment Report'");

		jdbctemplate.update(
				"update a set a.utrn= b.UTRNNoSequenceNumber from tbl_TotElectronic b, sru_masterfile a where a.prn = b.PRN ");

		return null;

	}

	@Override
	public String insertsruoners(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[onersdata]");
		String sql = "insert into [payout].[dbo].[onersdata](policyno,lifeasianame,accountno,ifsccode,paymentreason,uploadedby,uploadedon,ibankuploadtime,bankbenename,bankstatus,bankrefno,bankremark,namematchstatus,finalstatus,statusremarks,finalstatusby,finalstatustime,upl_date,upl_name) values (:policyno,:lifeasianame,:accountno,:ifsccode,:paymentreason,:uploadedby,:uploadedon,:ibankuploadtime,:bankbenename,:bankstatus,:bankrefno,:bankremark,:namematchstatus,:finalstatus,:statusremarks,:finalstatusby,:finalstatustime,'"
				+ today + "',('" + username + "'))";
		return assignmentbasedrepo.insertsruoners(sql, paramList);
	}

	@Override
	public void insertsruoners(String policyno, String lifeasianame, String accountno, String ifsccode,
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
	public String insertbo_sap(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level_sru]");

		String sql = "insert into [payout].[dbo].[payout contract level_sru]([contractno],[applicationno],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath]) values (:contractno,:applicationno,:assignename,:clientnumber,:policystatus,:suspenseamt,:custfullname,:custindicator,:dateofdeath)";
		return assignmentbasedrepo.insertbo_sap(sql, paramList);
	}

	@Override
	public void insertbo_sap(String contractno, String applicationno, String assignename, String clientnumber,
			String policystatus, double suspenseamt, String custfullname, String custindicator, String dateofdeath,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("applicationno", applicationno);
		param.addValue("assignename", assignename);
		param.addValue("clientnumber", clientnumber);
		param.addValue("policystatus", policystatus);
		param.addValue("suspenseamt", suspenseamt);
		param.addValue("custfullname", custfullname);
		param.addValue("custindicator", custindicator);
		param.addValue("dateofdeath", dateofdeath);
		paramList.add(param);

	}

	@Override
	public String insertpaymadate(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[paymandateatt_crremark]");
		String sql = "insert into [payout].[dbo].[paymandateatt_crremark]([contractno],[modeofpayment],[factoryhouse],[bankbranchcode],[ifsccode],[accountno],[accounttype],[name],[amount],[type],[dispatchby],[branchname],[instruction],[gmid],[sascode],[sastype],[clientid],[bankdetailsremarks],[pmmremarks],[minoraltrremark],[remark]) values (:contractno,:modeofpayment,:factoryhouse,:bankbranchcode,:ifsccode,:accountno,:accounttype,:name,:amount,:type,:dispatchby,:branchname,:instruction,:gmid,:sascode,:sastype,:clientid,:bankdetailsremarks,:pmmremarks,:minoraltrremark,:remark)";
		return assignmentbasedrepo.insertpaymadate(sql, paramList);
	}

	@Override
	public void insertpaymadate(String contractno, String modeofpayment, String factoryhouse, String bankbranchcode,
			String ifsccode, String accountno, String accounttype, String name, String amount, String type,
			String dispatchby, String branchname, String instruction, String gmid, String sascode, String sastype,
			String clientid, String bankdetailsremarks, String pmmremarks, String minoraltrremark, String remark,
			List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("modeofpayment", modeofpayment);
		param.addValue("factoryhouse", factoryhouse);
		param.addValue("bankbranchcode", bankbranchcode);
		param.addValue("ifsccode", ifsccode);
		param.addValue("accountno", accountno);
		param.addValue("accounttype", accounttype);
		param.addValue("name", name);
		param.addValue("amount", amount);
		param.addValue("type", type);
		param.addValue("dispatchby", dispatchby);
		param.addValue("branchname", branchname);
		param.addValue("instruction", instruction);
		param.addValue("gmid", gmid);
		param.addValue("sascode", sascode);
		param.addValue("sastype", sastype);
		param.addValue("clientid", clientid);
		param.addValue("bankdetailsremarks", bankdetailsremarks);
		param.addValue("pmmremarks", pmmremarks);
		param.addValue("minoraltrremark", minoraltrremark);
		param.addValue("remark", remark);

		paramList.add(param);

	}

	@Override
	public String prnnoquery() {

		jdbctemplate
				.update("update [payout].[dbo].[paymandateatt_crremark] set [prnno] = dbo.udf_GetNumeric([remark])");
		jdbctemplate.update(
				"update a set a.prn = b.prnno,a.CurrentStatus='PAYMENT CREATION DONE',a.remarks='Assigned to SRU',a.reason=CONCAT('PAYMENT CREATION DONE -',prn), a.Payment_flag='Done'   FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[paymandateatt_crremark] b where a.policyno=b.contractno and a.bankaccno=b.accountno");
		jdbctemplate.update("update [payout].[dbo].[sru_FileName] set flag='N' where fileName='Payment Report'");
		return null;
	}

	@Override
	public List<SruModel> sruFileCount() {
		return assignmentbasedrepo.sruFileCount();
	}

	@Override
	public String insertpaymentData(List<MapSqlParameterSource> paramList, HttpSession s) {

		try {

			UserModel user = (UserModel) s.getAttribute("user");
			String username = user.getEmpid();

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

//			jdbctemplate.update("insert into ManualPRN_SRU_bck select * from ManualPRN_SRU");

			jdbctemplate.update("truncate table [payout].[dbo].[ManualPRN_SRU]");

			String sql = "insert into [payout].[dbo].[ManualPRN_SRU]([CallId],[policy],[prn],[upl_user],[upl_date])"
					+ " values (:callid,:policyno,:prn,('" + username + "'),'" + today + "')";

			return assignmentbasedrepo.insertpaymentData(sql, paramList);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;

	}

	@Override
	public void insertpaymentData(String callid, String policyno, String prn, List<MapSqlParameterSource> paramList,
			HttpSession s) {

		try {

			MapSqlParameterSource param = new MapSqlParameterSource();
			param.addValue("callid", callid);
			param.addValue("policyno", policyno);
			param.addValue("prn", prn);

			paramList.add(param);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	@Override
	public String prnmanualExe(HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update(
				"update a  set a.prn=b.prn, a.CurrentStatus='Payment Process Done', a.Payment_flag='Done', a.remarks='Payment Process Done', a.reason=null from sru_masterfile a , ManualPRN_SRU b where a.callid=b.CallId and a.policyno=b.policy");

//		jdbctemplate.update("");

		return null;

	}

	

		
	
	@Override
	public String insertNMCodeData (List<MapSqlParameterSource> paramList, HttpSession s) {

		try {
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);


		jdbctemplate.update("truncate table [NMCodeMaster]");

	//	String sql = "insert into NMCodeMaster(ChequeType, nmcode ,upl_date, upl_name) values (:chqueType, :nmcode, (SELECT CAST( GETDATE() AS Date )),('"
		//		+ username + "'))";


		 String sql = "INSERT INTO [NMCodeMaster]"
	                + " (ChequeType, nmcode, upl_user, upl_date)"
	                + " VALUES (:ChequeType, :nmcode, '" + username + "', '" + today + "')";



    return assignmentbasedrepo.insertNMCodeData(sql, paramList);

	} catch (Exception e) {

		e.printStackTrace();
	}
	return null;

}
	
	
@Override
	public void insertNMCodeData(String ChequeType, String nmcode, List<MapSqlParameterSource> paramList,HttpSession s) {

		try {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("ChequeType", ChequeType);
		param.addValue("nmcode", nmcode);
		
		paramList.add(param);

		} catch (Exception e) {

			e.printStackTrace();
		}
}


}

