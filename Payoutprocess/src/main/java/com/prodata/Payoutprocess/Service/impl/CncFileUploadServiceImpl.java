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

import com.prodata.Payoutprocess.Service.CncFileUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.CncFileUploadRepo;

@Service
public class CncFileUploadServiceImpl implements CncFileUploadService {

	@Autowired
	CncFileUploadRepo uplfilerepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertcncfile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[cncfile]([callid],[recvddatedateformat],[calltype],[subtype],[callcategory],[policyno],[owner],[callsource],[location1],[state],[calldesc],[custid],[applicationno],[callstatus],[tatdate],[expectedclosuredatetime],[todadate],[committat],[days],[ageing],[escage],[tatstatus],[recvdby],[callsourceref],[prodcode],[nri],[recvdtime],[callalerts],[modeofdispatch],[expresspayout],[agentid],[advisorname],[affinitynonaffinity],[upl_date],[upl_name]) values(:callid,:recvddatedateformat,:calltype,:subtype,:callcategory,:policyno,:owner,:callsource,:location1,:state,:calldesc,:custid,:applicationno,:callstatus,:tatdate,:expectedclosuredatetime,:todadate,:namecommittat,:days,:ageing,:escage,:tatstatus,:recvdby,:callsourceref,:prodcode,:nri,:recvdtime,:callalerts,:modeofdispatch,:expresspayout,:agentid,:advisorname,:affinitynonaffinity,'"
				+ today + "',('" + username + "'))";
		return uplfilerepo.insertcncfile(sql, paramList);
	}

	@Override
	public void insertcncfile(String callid, Date recvddatedateformat, String calltype, String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custid, String applicationno, String callstatus, String tatdate,
			Date expectedclosuredatetime, Date todaydate, Double committat, Double days, String ageing, Double escage,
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[vendorbifurcation]");
		String sql = "insert into [payout].[dbo].[vendorbifurcation] ([contract no],[call id],[call type],[sub type],[status],[vendor],[mandate number],[prn number],[spaarc status],[spaarc remarks],[la_error],[recvddate],[processed date],[processed id],[allocation_date],[modified_by],[cntrl_m_status],[cntrl_m_prn_no],[cntrl_m_mandate_no],[upl_date],[upl_name]) values(:contractno,:callid,:calltype,:subtype,:status,:vendor,:mandatenumber,:prnnumber,:spaarcstatus,:spaarcremarks,:laerror,:recvddate,:processeddate,:processedid,:allocationdate,:modifiedby,:cntrl_m_status,:cntrl_m_prnno,:cntrl_m_mandateno,'"
				+ today + "',('" + username + "'))";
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[lpps_queryfile]");
		String sql = "insert into [payout].[dbo].[lpps_queryfile] ([rldgcoy],[sacscode],[rldgpfx],[rldgacct],[origcurr],[sacstyp],[sacscurbal],[user_profile],[job_name],[datime],[tat],[statcode],[productcode],[spaarccallid],[spaarccallstatus],[standardremark],[upl_date],[upl_name]) values(:rldgcoy,:sacscode,:rldgpfx,:rldgacct,:origcurr,:sacstyp,:sacscurbal,:userprofile,:jobname,:datime,:tat,:statcode,:productcode,:spaarccallid,:spaarccallstatus,:standardremark,'"
				+ today + "',('" + username + "'))";
		return uplfilerepo.insertlppsfile(sql, paramList);
	}

	@Override
	public void lppsfileuplaod(String rldgcoy, String sacscode, String rldgpfx, String rldgacct, String origcurr,
			String sacstyp, Double sacscurbal, String userprofile, String jobname, Date datime, Double tat,
			String statcode, String productcode, String spaarccallid, String spaarccallstatus, String standardremark,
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
		param.addValue("tat", tat);
		param.addValue("statcode", statcode);
		param.addValue("productcode", productcode);
		param.addValue("spaarccallid", spaarccallid);
		param.addValue("spaarccallstatus", spaarccallstatus);
		param.addValue("standardremark", standardremark);
		paramList.add(param);
	}
	// ========================================================================================================================

	@Override
	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyme]");
		String sql = "insert into [payout].[dbo].[assignebyme] ([callid],[custtype],[recvddate],[recvdtime],[dateassign],[timeassign],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:dateassign,:timeassign,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,'"
				+ today + "',('" + username + "'))";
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[holdfile]");
		String sql = "insert into [payout].[dbo].[holdfile] ([call id],[hold date],[till date],[Ageing],[contract no],[source],[calltype],[subtype],[recvdby],[calldesc],[ownership],[department],[upl_date],[upl_name]) values(:callid,:holddate,:tilldate,:ageing,:contractno,:source,:calltype,:subtype,:recvdby,:calldesc,:ownership,:department,'"
				+ today + "',('" + username + "'))";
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[assignebyfinops]");
		String sql = "insert into [payout].[dbo].[assignebyfinops] ([callid],[custtype],[recvddate],[recvdtime],[recvdby],[dateassign],[timeassign],[groupname],[assignee],[subgroup],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[notes by assignor],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:recvdby,:dateassign,:timeassign,:groupname,:assignee,:subgroup,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,:notesbyassignor,'"
				+ today + "',('" + username + "'))";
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

	// ================================================================================================================================================================================================

	@Override
	public String insertMergeList(List<MapSqlParameterSource> paramList, HttpSession s) {

//		jdbctemplate.update("truncate table [payout].[dbo].[masterchecklist]");
		String sql = "insert into [payout].[dbo].[NewBankMergeList]([OldIFSC],[NewIFSCCode],[NewNM]) values (:oldIFSC,:newIFSCCode,:newNM)";
		return uplfilerepo.insertmasterchecklist(sql, paramList);
	}

	@Override
	public void insertMergeList(String oldIFSC, String newIFSCCode, String newNM, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("oldIFSC", oldIFSC);
		param.addValue("newIFSCCode", newIFSCCode);
		param.addValue("newNM", newNM);
		paramList.add(param);
		
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertPayoutAging(List<MapSqlParameterSource> paramList, HttpSession s) {

		jdbctemplate.update("truncate table [payout].[dbo].[PayoutAging]");
		String sql = "insert into [payout].[dbo].[PayoutAging]([Aging],[AgingTat]) values (:aging,:agingTat)";
		return uplfilerepo.insertmasterchecklist(sql, paramList);
	}

	@Override
	public void insertPayoutAging(String aging, String agingTat, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("aging", aging);
		param.addValue("agingTat", agingTat);
		paramList.add(param);
	}

}
