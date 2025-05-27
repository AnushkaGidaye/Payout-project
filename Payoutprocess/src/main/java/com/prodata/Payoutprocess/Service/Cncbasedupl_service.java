package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface Cncbasedupl_service {

	public String insertcncfile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertcncfile(String callid, String recvddatedateformat, String calltype, String contactedBy,String subtype,
			String callcategory, String policyno, String owner, String callsource, String location1, String state,
			String calldesc, String custid, String applicationno, String callstatus, String tatdate,
			String expectedclosuredatetime, String todaydate, String committat, String days, String ageing, String escage,
			String tatstatus, String recvdby, String callsourceref, String prodcode, String nri, String recvdtime,
			String callalerts, String modeofdispatch, String expresspayout, String agentid, String advisorname,
			String affinitynonaffinity, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertvendorbifurcation(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertvendorbifurcation(String contractno, String callid, String calltype, String subtype,
			String status, String vendor, String mandatenumber, String prnnumber, String spaarcstatus,
			String spaarcremarks, String laerror, String recvddate, String processeddate, String processedid,
			String allocationdate, String modifiedby, String cntrl_m_status, String cntrl_m_prnno,
			String cntrl_m_mandateno, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String lppsfileuplaod(List<MapSqlParameterSource> paramList, HttpSession s);

	public void lppsfileuplaod(String rldgcoy, String sacscode, String rldgpfx, String rldgacct, String origcurr,
			String sacstyp, Double sacscurbal, String userprofile, String jobname, String datime, String statcode,
			List<MapSqlParameterSource> list);

	
	public String lppsTofFileUplaod(List<MapSqlParameterSource> paramList, HttpSession s);

	public void lppsTofFileUplaod(String contractnumber, String clientnumber, String sacscode, String sacstyp, String sacscurbal,
			Double trandate, String productcode, String productname, String jobname, String userprofile, String currentdata,String day, String channeldescription,String srcebus,
			List<MapSqlParameterSource> list);
	// ========================================================================================================================

	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, Double committat, String escdate, String tracker, String callsourceref,
			String state, Double aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertholdfile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertholdfile(String callid, String holddate, String tilldate, String ageing, String contractno,
			String source, String calltype, String subtype, String recvdby, String calldesc, String ownership,
			String department, List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertassigntofinops(String callid, String custtype, String recvddate, String recvdtime, String recvdby,
			String dateassign, String timeassign, String groupname, String assignee, String subgroup, String assignedby,
			String callcategory, String mastercalltype, String calltype, String subtype, String owner, Double committat,
			String escdate, String tracker, String callsourceref, String state, Double aging, String aginghhmm,
			String hni, String prodcode, String nri, String applicationno, String policyno, String notesbyassignor,
			List<MapSqlParameterSource> list);

	// ========================================================================================================================

	public String insertmasterchecklist(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertmasterchecklist(String mastercode, String productcode, String applicationno,
			String masterpolicyno, String sourcecode, String assigneecode, String mastername, String bankaccountno,
			String bankname, String nmcode, String ifsccode, String calllogpolicystatusfreelook,
			String calllogunderrefundofpremiums, String calllogundernewbusinessrefund,
			String freelookrefundofpremiumloancancellation, String newbusinessrefund, String excessrefund,
			String surrender, String ifnocgivenbymaster, List<MapSqlParameterSource> list);

	public void query();

	public String insertelectronictot(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertelectronictot(Date date, String customername, String prn, String contractno, Double grossamount,
			Double netamount, Double tdsamount, String clientid, String reqntype, String paymentreason,
			String natureofrefund, String paydate, String authdate, String disbursaldate, String statusdecision,
			String remarks, String bankrejection, String productcode, String productname, String utrnandseqno,
			String finalremark, String descr, String spoolname, String mbnkref, String agntnum,
			List<MapSqlParameterSource> paramList);

	public void insertchequetot(String date, String customername, String prn, String contractno, String productcode,
			String paymentamt, String netamount, String tdsamount, String clientid, String paymenttype,
			String paymentreason, String natureofrefund, Date paydate, Date authdate, String lan, String agentid,
			String printingdate, String chequeno, String wastagechequeno, String dispatchdate, String branchname,
			String branchcode, String finaldecision, String finaldestination, String courier, String ref,
			Date pickupdate, String airwaybillno, String status, String standardremark,
			List<MapSqlParameterSource> paramList);

	public String insertchequetot(List<MapSqlParameterSource> paramList, HttpSession s);

}
