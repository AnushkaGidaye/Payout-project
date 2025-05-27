package com.prodata.Payoutprocess.Service.impl;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Cncbasedupl_service;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.Cncbasedupl_repo;

@Service
public class Cncbasedupl_impl implements Cncbasedupl_service{

	@Autowired
	Cncbasedupl_repo uplfilerepo;

	@Autowired
	JdbcTemplate jdbctemplate;	

	@Override
	public String insertcncfile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		
//		jdbctemplate.update("truncate table [payout].[dbo].[cncfile]");

		String sql = "insert into [payout].[dbo].[cncfile]([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name]) values(:callid,:recvddatedateformat,:calltype,:subtype,:callcategory,:policyno,:owner,:callsource,:location1,:state,:calldesc,:custid,:applicationno,:callstatus,:tatdate,:expectedclosuredatetime,:todadate,:namecommittat,:days,:ageing,:escage,:tatstatus,:recvdby,:callsourceref,:prodcode,:nri,:recvdtime,:callalerts,:modeofdispatch,:expresspayout,:agentid,:advisorname,:affinitynonaffinity,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertcncfile(sql, paramList);
	}

	@Override
	public void insertcncfile(String callid, String recvddatedateformat, String calltype,String contactedBy, String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custid, String applicationno, String callstatus, String tatdate,
			String expectedclosuredatetime, String todaydate, String committat, String days, String ageing, String escage,
			String tatstatus, String recvdby, String callsourceref, String prodcode, String nri, String recvdtime,
			String callalerts, String modeofdispatch, String expresspayout, String agentid, String advisorname,
			String affinitynonaffinity, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("recvddatedateformat", recvddatedateformat);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("callcategory", callcategory);
		param.addValue("policyno", policyno);
		param.addValue("owner", owner);
		param.addValue("callsource", callsource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("calldesc", calldesc);
		param.addValue("custid", custid);
		param.addValue("applicationno", applicationno);
		param.addValue("callstatus", callstatus);
		param.addValue("tatdate", tatdate);
		param.addValue("expectedclosuredatetime", expectedclosuredatetime);
		param.addValue("todadate", todaydate);
		param.addValue("namecommittat", committat);
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("escage", escage);
		param.addValue("tatstatus", tatstatus);
		param.addValue("recvdby", recvdby);
		param.addValue("callsourceref", callsourceref);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("recvdtime", recvdtime);
		param.addValue("callalerts", callalerts);
		param.addValue("modeofdispatch", modeofdispatch);
		param.addValue("expresspayout", expresspayout);
		param.addValue("agentid", agentid);
		param.addValue("advisorname", advisorname);
		param.addValue("affinitynonaffinity", affinitynonaffinity);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertvendorbifurcation(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[vendorbifurcation]");
		String sql = "insert into [payout].[dbo].[vendorbifurcation] ([contract no],[call id],[call type],[sub type],[status],[vendor],[mandate number],[prn number],[spaarc status],[spaarc remarks],[la_error],[recvddate],[processed date],[processed id],[allocation_date],[modified_by],[cntrl_m_status],[cntrl_m_prn_no],[cntrl_m_mandate_no],[upl_date],[upl_name]) values(:contractno,:callid,:calltype,:subtype,:status,:vendor,:mandatenumber,:prnnumber,:spaarcstatus,:spaarcremarks,:laerror,:recvddate,:processeddate,:processedid,:allocationdate,:modifiedby,:cntrl_m_status,:cntrl_m_prnno,:cntrl_m_mandateno,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertvendorbifurcation(sql, paramList);
	}

	@Override
	public void insertvendorbifurcation(String contractno, String callid, String calltype, String subtype,
			String status, String vendor, String mandatenumber, String prnnumber, String spaarcstatus,
			String spaarcremarks, String laerror, String recvddate, String processeddate, String processedid,
			String allocationdate, String modifiedby, String cntrl_m_status, String cntrl_m_prnno,
			String cntrl_m_mandateno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("callid", callid);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("status", status);
		param.addValue("vendor", vendor);
		param.addValue("mandatenumber", mandatenumber);
		param.addValue("prnnumber", prnnumber);
		param.addValue("spaarcstatus", spaarcstatus);
		param.addValue("spaarcremarks", spaarcremarks);
		param.addValue("laerror", laerror);
		param.addValue("recvddate", recvddate);
		param.addValue("processeddate", processeddate);
		param.addValue("processedid", processedid);
		param.addValue("allocationdate", allocationdate);
		param.addValue("modifiedby", modifiedby);
		param.addValue("cntrl_m_status", cntrl_m_status);
		param.addValue("cntrl_m_prnno", cntrl_m_prnno);
		param.addValue("cntrl_m_mandateno", cntrl_m_mandateno);
		paramList.add(param);
	}
	// ========================================================================================================================

	@Override
	public String lppsfileuplaod(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[lpps_queryfile]");
		String sql = "insert into [payout].[dbo].[lpps_queryfile] ([rldgcoy],[sacscode],[rldgpfx],[rldgacct],[origcurr],[sacstyp],[sacscurbal],[user_profile],[job_name],[datime],[statcode],[upl_date],[upl_name]) values(:rldgcoy,:sacscode,:rldgpfx,:rldgacct,:origcurr,:sacstyp,:sacscurbal,:userprofile,:jobname,:datime,:statcode,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertlppsfile(sql, paramList);
	}

	@Override
	public void lppsfileuplaod(String rldgcoy, String sacscode, String rldgpfx, String rldgacct, String origcurr,
			String sacstyp, Double sacscurbal, String userprofile, String jobname, String datime, String statcode,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("rldgcoy", rldgcoy);
		param.addValue("sacscode", sacscode);
		param.addValue("rldgpfx", rldgpfx);
		param.addValue("rldgacct", rldgacct);
		param.addValue("origcurr", origcurr);
		param.addValue("sacstyp", sacstyp);
		param.addValue("sacscurbal", sacscurbal);
		param.addValue("userprofile", userprofile);
		param.addValue("jobname", jobname);
		param.addValue("datime", datime);
//		param.addValue("tat", tat);
		param.addValue("statcode", statcode);
//		param.addValue("productcode", productcode);
//		param.addValue("spaarccallid", spaarccallid);
//		param.addValue("spaarccallstatus", spaarccallstatus);
//		param.addValue("standardremark", standardremark);
		paramList.add(param);
	}
	// ========================================================================================================================
	
	@Override
	public String lppsTofFileUplaod(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_TOFLPPS]");
		String sql = "insert into [payout].[dbo].[tbl_TOFLPPS] ([Contract_Number],[Client_Number],[Sacscode],[Sacstyp],[Sacscurbal],[Tran_Date],[Product_Code],[Product_Name],[Job_Name],[User_Profile],[Current_data],[Day],[Channel_Description_9],[Srcebus],[upl_date],[upl_name]) values(:contractnumber,:clientnumber,:sacscode,:sacstyp,:sacscurbal,:trandate,:productcode,:productname,:jobname,:userprofile,:currentdata,:day,:channeldescription,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertlppsfile(sql, paramList);
	}

	@Override
	public void lppsTofFileUplaod(String contractnumber, String clientnumber, String sacscode, String sacstyp,
			String sacscurbal, Double trandate, String productcode, String productname, String jobname,
			String userprofile, String currentdata, String day, String channeldescription, String srcebus,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("clientnumber", clientnumber);
		param.addValue("sacscode", sacscode);
		param.addValue("sacstyp", sacstyp);
		param.addValue("sacscurbal", sacscurbal);
		param.addValue("trandate", trandate);
		param.addValue("productcode", productcode);
		param.addValue("productname", productname);
		param.addValue("jobname", jobname);
		param.addValue("userprofile", userprofile);
		param.addValue("currentdata", currentdata);
		param.addValue("day", day);
		param.addValue("channeldescription", channeldescription);
		param.addValue("srcebus", srcebus);
		paramList.add(param);
	}
	// ========================================================================================================================

	@Override
	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyme]");
		String sql = "insert into [payout].[dbo].[assignebyme] ([callid],[custtype],[recvddate],[recvdtime],[dateassign],[timeassign],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:dateassign,:timeassign,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertassigntome(sql, paramList);
	}

	@Override
	public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, Double committat, String escdate, String tracker, String callsourceref,
			String state, Double aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("custtype", custtype);
		param.addValue("recvddate", recvddate);
		param.addValue("recvdtime", recvdtime);
		param.addValue("dateassign", dateassign);
		param.addValue("timeassign", timeassign);
		param.addValue("assignedby", assignedby);
		param.addValue("callcategory", callcategory);
		param.addValue("mastercalltype", mastercalltype);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("owner", owner);
		param.addValue("committat", committat);
		param.addValue("escdate", escdate);
		param.addValue("tracker", tracker);
		param.addValue("callsourceref", callsourceref);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("aginghhmm", aginghhmm);
		param.addValue("hni", hni);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		paramList.add(param);
	}
	// ========================================================================================================================

	@Override
	public String insertholdfile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

	//	jdbctemplate.update("truncate table [payout].[dbo].[holdfile]");
		String sql = "insert into [payout].[dbo].[holdfile] ([call id],[hold date],[till date],[Ageing],[contract no],[source],[calltype],[subtype],[recvdby],[calldesc],[ownership],[department],[upl_date],[upl_name]) values(:callid,:holddate,:tilldate,:ageing,:contractno,:source,:calltype,:subtype,:recvdby,:calldesc,:ownership,:department,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertassigntome(sql, paramList);
	}

	@Override
	public void insertholdfile(String callid, String holddate, String tilldate, String ageing, String contractno,
			String source, String calltype, String subtype, String recvdby, String calldesc, String ownership,
			String department, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("holddate", holddate);
		param.addValue("tilldate", tilldate);
		param.addValue("ageing", ageing);
		param.addValue("contractno", contractno);
		param.addValue("source", source);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("recvdby", recvdby);
		param.addValue("calldesc", calldesc);
		param.addValue("ownership", ownership);
		param.addValue("department", department);
		paramList.add(param);
	}

	// ========================================================================================================================

	@Override
	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyfinops]");
		String sql = "insert into [payout].[dbo].[assignebyfinops] ([callid],[custtype],[recvddate],[recvdtime],[recvdby],[dateassign],[timeassign],[groupname],[assignee],[subgroup],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[notes by assignor],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:recvdby,:dateassign,:timeassign,:groupname,:assignee,:subgroup,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,:notesbyassignor,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.insertassigntome(sql, paramList);
	}

	@Override
	public void insertassigntofinops(String callid, String custtype, String recvddate, String recvdtime, String recvdby,
			String dateassign, String timeassign, String groupname, String assignee, String subgroup, String assignedby,
			String callcategory, String mastercalltype, String calltype, String subtype, String owner, Double committat,
			String escdate, String tracker, String callsourceref, String state, Double aging, String aginghhmm,
			String hni, String prodcode, String nri, String applicationno, String policyno, String notesbyassignor,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("custtype", custtype);
		param.addValue("recvddate", recvddate);
		param.addValue("recvdtime", recvdtime);
		param.addValue("recvdby", recvdby);
		param.addValue("dateassign", dateassign);
		param.addValue("timeassign", timeassign);
		param.addValue("groupname", groupname);
		param.addValue("assignee", assignee);
		param.addValue("subgroup", subgroup);
		param.addValue("assignedby", assignedby);
		param.addValue("callcategory", callcategory);
		param.addValue("mastercalltype", mastercalltype);
		param.addValue("calltype", calltype);
		param.addValue("subtype", subtype);
		param.addValue("owner", owner);
		param.addValue("committat", committat);
		param.addValue("escdate", escdate);
		param.addValue("tracker", tracker);
		param.addValue("callsourceref", callsourceref);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("aginghhmm", aginghhmm);
		param.addValue("hni", hni);
		param.addValue("prodcode", prodcode);
		param.addValue("nri", nri);
		param.addValue("applicationno", applicationno);
		param.addValue("policyno", policyno);
		param.addValue("notesbyassignor", notesbyassignor);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertmasterchecklist(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[masterchecklist]");
		String sql = "insert into [payout].[dbo].[masterchecklist]([mastercode],[productcode],[applicationno],[masterpolicyno],[sourcecode],[assigneecode],[mastername],[bankaccountno],[bankname],[nmcode],[ifsccode],[calllogpolicystatusfreelook],[calllogunderrefundofpremiums],[calllogundernewbusinessrefund],[freelookrefundofpremiumloancancellation],[newbusinessrefund],[excessrefund],[surrender],[ifnocgivenbymaster]) values (:mastercode,:productcode,:applicationno,:masterpolicyno,:sourcecode,:assigneecode,:mastername,:bankaccountno,:bankname,:nmcode,:ifsccode,:calllogpolicystatusfreelook,:calllogunderrefundofpremiums,:calllogundernewbusinessrefund,:freelookrefundofpremiumloancancellation,:newbusinessrefund,:excessrefund,:surrender,:ifnocgivenbymaster)";
		return uplfilerepo.insertmasterchecklist(sql, paramList);
	}

	@Override
	public void insertmasterchecklist(String mastercode, String productcode, String applicationno,
			String masterpolicyno, String sourcecode, String assigneecode, String mastername, String bankaccountno,
			String bankname, String nmcode, String ifsccode, String calllogpolicystatusfreelook,
			String calllogunderrefundofpremiums, String calllogundernewbusinessrefund,
			String freelookrefundofpremiumloancancellation, String newbusinessrefund, String excessrefund,
			String surrender, String ifnocgivenbymaster, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("mastercode", mastercode);
		param.addValue("productcode", productcode);
		param.addValue("applicationno", applicationno);
		param.addValue("masterpolicyno", masterpolicyno);
		param.addValue("sourcecode", sourcecode);
		param.addValue("assigneecode", assigneecode);
		param.addValue("mastername", mastername);
		param.addValue("bankaccountno", bankaccountno);
		param.addValue("bankname", bankname);
		param.addValue("nmcode", nmcode);
		param.addValue("ifsccode", ifsccode);
		param.addValue("calllogpolicystatusfreelook", calllogpolicystatusfreelook);
		param.addValue("calllogunderrefundofpremiums", calllogunderrefundofpremiums);
		param.addValue("calllogundernewbusinessrefund", calllogundernewbusinessrefund);
		param.addValue("freelookrefundofpremiumloancancellation", freelookrefundofpremiumloancancellation);
		param.addValue("newbusinessrefund", newbusinessrefund);
		param.addValue("excessrefund", excessrefund);
		param.addValue("surrender", surrender);
		param.addValue("ifnocgivenbymaster", ifnocgivenbymaster);
		paramList.add(param);
	}

	@Override
	public void query() {

		// -----------------------------file upload
		// summary-----------------------------------------

		jdbctemplate.update(
				"update a set Mapp_Flag ='Mapped' from lpps_queryfile a, [TI Report] b where a.rldgacct=b.Policyno");

		Integer totalcount = jdbctemplate.queryForObject(
				"select count(*) from lpps_queryfile where upl_date = convert(varchar, getdate(), 23)", Integer.class);

		Integer matchcount = jdbctemplate.queryForObject(
				"select count(*) from lpps_queryfile where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag ='Mapped'",
				Integer.class);

		Integer umatchcount = jdbctemplate.queryForObject(
				"select count(*) from lpps_queryfile where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",
				Integer.class);

		jdbctemplate.update(
				"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='LPPS File'",
				totalcount, matchcount, umatchcount);

		jdbctemplate.update("update TOF_FileName set flag='N' where FileName = 'LPPS File'");

		jdbctemplate.update(
				"update a set a.[LPPS_Amount]=b.sacscurbal ,a.lpps_amt_negative=b.sacscurbal  from [TI Report] a, lpps_queryfile b where a.Policyno=b.rldgacct");

		jdbctemplate.update(
				"update[TI Report] set [LPPS_Amount]=REPLACE([LPPS_Amount], '-', '' ), lpps_amt_negative=REPLACE(lpps_amt_negative, '-', '' )  where [LPPS_Amount] is not NULL");

	}

	@Override
	public String insertelectronictot(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Electronic_TOT]");
		String sql = "insert into [payout].[dbo].[Electronic_TOT] ([Date],[Customer_Name],[PRN],[Contract_No],[Gross_Amount],[Net_Amt],[TDS_AMT],[Client_ID],[Reqn_Type],[Payment_Reason],[Nature_Of_Refund],[Pay_Date],[Auth_Date],[Disbursal_Date],[Status_Decision],[Remarks],[BANK_REJECTION],[Product_Code],[Product_Name],[UTRN_No_Sequence_number],[Final_Remark],[DESCR],[SPOOL_NAME],[MBNKREF],[AGNTNUM],[upl_date],[upl_name]) values(:date,:customername,:prn,:contractno,:grossamount,:netamount,:tdsamount,:clientid,:reqntype,:statusdecision,:remarks,:bankrejection,:productcode,:productname,:utrnandseqno,:finalremark,:descr,:spoolname,:mbnkref,:agntnum,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.inertelectronictot(sql, paramList);
	}

	@Override
	public void insertelectronictot(Date date, String customername, String prn, String contractno, Double grossamount,
			Double netamount, Double tdsamount, String clientid, String reqntype, String paymentreason,
			String natureofrefund, String paydate, String authdate, String disbursaldate, String statusdecision,
			String remarks, String bankrejection, String productcode, String productname, String utrnandseqno,
			String finalremark, String descr, String spoolname, String mbnkref, String agntnum,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("customername", customername);
		param.addValue("prn", prn);
		param.addValue("contractno", contractno);
		param.addValue("grossamount", grossamount);
		param.addValue("netamount", netamount);
		param.addValue("tdsamount", tdsamount);
		param.addValue("clientid", clientid);
		param.addValue("reqntype", reqntype);
		param.addValue("statusdecision", statusdecision);
		param.addValue("remarks", remarks);
		param.addValue("bankrejection", bankrejection);
		param.addValue("productcode", productcode);
		param.addValue("productname", productname);
		param.addValue("utrnandseqno", utrnandseqno);
		param.addValue("finalremark", finalremark);
		param.addValue("descr", descr);
		param.addValue("spoolname", spoolname);
		param.addValue("mbnkref", mbnkref);
		param.addValue("agntnum", agntnum);

		paramList.add(param);
	}

	@Override
	public void insertchequetot(String date, String customername, String prn, String contractno, String productcode,
			String paymentamt, String netamount, String tdsamount, String clientid, String paymenttype,
			String paymentreason, String natureofrefund, Date paydate, Date authdate, String lan, String agentid,
			String printingdate, String chequeno, String wastagechequeno, String dispatchdate, String branchname,
			String branchcode, String finaldecision, String finaldestination, String courier, String ref,
			Date pickupdate, String airwaybillno, String status, String standardremark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("customername", customername);
		param.addValue("prn", prn);
		param.addValue("contractno", contractno);
		param.addValue("productcode", productcode);
		param.addValue("paymentamt", paymentamt);
		param.addValue("netamount", netamount);

		param.addValue("tdsamount", tdsamount);
		param.addValue("clientid", clientid);
		param.addValue("paymenttype", paymenttype);
		param.addValue("paymentreason", paymentreason);
		param.addValue("natureofrefund", natureofrefund);
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("lan", lan);
		param.addValue("agentid", agentid);
		param.addValue("printingdate", printingdate);
		param.addValue("chequeno", chequeno);
		param.addValue("wastagechequeno", wastagechequeno);
		param.addValue("dispatchdate", dispatchdate);
		param.addValue("branchname", branchname);
	
		param.addValue("branchcode", branchcode);
		param.addValue("finaldecision", finaldecision);
		param.addValue("finaldestination", finaldestination);
		param.addValue("courier", courier);
		param.addValue("ref", ref);
		param.addValue("pickupdate", pickupdate);
		param.addValue("airwaybillno", airwaybillno);
		param.addValue("status", status);
		param.addValue("standardremark", standardremark);


		paramList.add(param);
	}

	@Override
	public String insertchequetot(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[Cheque_TOT]");
		String sql = "insert into [payout].[dbo].[Cheque_TOT] ([Date],[Customer_Name],[PRN],[Contract_No],[Product_Code],[Payment_Amount],[Net_Amt],[TDS_AMT],[Client_No],[Payment_Type],[Payment_Reason],[Nature_Of_Refund],[Pay_Date],[Auth_Date],[Lan],[Agent_Id],[Printing_Date],[Cheque_No],[Wastage_ChequeNo],[Dispatch_Date],[Branch_Name],[Branch_Code],[Final_Decision],[Final_Destination],[Courier],[REF],[Pickup_Date],[Airway_Bill_Number],[Status],[Standard_Remarks],[upl_date],[upl_name]) values(:date,:customername,:prn,:contractno,:productcode,:paymentamt,:netamount,:tdsamount,:clientid,:paymenttype,:paymentreason,:natureofrefund,:paydate,:authdate,:lan,:agentid,:printingdate,:chequeno,:wastagechequeno,:dispatchdate,:branchname,:branchcode,:finaldecision,:finaldestination,:courier,:ref,:pickupdate,:airwaybillno,:status,:standardremark,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return uplfilerepo.inertchequetot(sql, paramList);
	}



}
