package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface Tofupl_service {

	public String insertToiReport(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertToiReport(String callid, String dateassign, String assigndby, String assignee, String calltype,
			String subtype, String tracker, String callsource, String callsourceref, Double commitat,
			String callcategory, String recvddate, String owner, String subsethni, String policyno,
			String applicationno, String closereason, String advisorname, String smname, String calldesc,
			String location1, String blackliststatus, String tatdate, String accmgr, String desc1, String groupname,
			String subgroup, String strfield, String areacode, String nri, String agenttype, String srcappno,
			String srcnntno, String targetapplicatonno1, String targetcontractno1, String amounttrasfer1,
			String targetapplicatonno2, String targetcontractno2, String amounttrasfer2, String targetapplicatonno3,
			String targetcontractno3, String amounttrasfer3, Double amountexcessrefund, String cheqno, Double amount,
			String chequedefaced, String agentid, String proddesc, String dbocustmaster, String vipinindicator,
			String firstname, String lastname, String status, String sourceofbusiness, Double dateofdeath,
			String assigneetag, String product1, String rainvesttag, String product2, String s2spropensity,
			String dnpindicator, String branchcode, String channel1, String channel10, String channel9,
			String channel13, String channel, String targetchannel10, String targetchannel10final,
			String targetchannel13, String targetchannel13final, String targetstructure,
			String targetproductcategoryfinal, String salezone, String salestate, String approver, String approver2,
			String approvaldnprenewal, String fv, String sv, List<MapSqlParameterSource> list);

	public String tioreportquery();

	String insertFirstApprover(String approver);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertnastifile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertnastifile(String status, String rundate, String starttime, String endtime, String messages,
			String messagedata, String contno, String policystatus, String ownerid, String status1, String lpsamount,
			String payout, String payoutac, String names, String paymethod, String paydate, String payinmicr,
			String payinacc, String name, String productcode, String assignee, String ownerid1,
			String mandateattacheddate, String factoryhouse, String mode, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertbofile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbofile(String contractno, String assignedid, String assignedname, String clientnumber,
			String policystatus, Double suspenseamt, String custfullname, String custindicator, Double dateofdeath,
			String productCode, String statCode, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String targetBoOutput(List<MapSqlParameterSource> paramList, HttpSession s);

	public void targetBoOutput(String contractno, String assignedid, String assignedname, String clientnumber,
			String policystatus, Double suspenseamt, String custfullname, String custindicator, Double dateofdeath,
			String productCode, String statCode, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------
	public String sameDayCnc(List<MapSqlParameterSource> paramList, HttpSession s);

	public void sameDayCnc(String callId, String recvdDateTime, String currentDate, String days, String callType,
			String contactedBy, String subType, String callCategory, String policyNo, String owner, String source,
			String callDesc, String custId, String applicationNo, String callStatus, String tat,
			String expectedClosureDateTime, String recvdBy, String recvdTime, String reference, String prodCode,
			String nri, String agentId, String advisorName, String policyStatus, String greenChannelPartner,
      List<MapSqlParameterSource> paramList);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public List<String> approver1List();

	public List<String> approver2List();

	public List<String> dnpApproverList();

	String insertSecondApprover(String approver2);

	String insertDnpApprover(String approvaldnprenewal);

	public List<String> targetcontractno();

	public List<String> sourcecontractno();

	public void recieptnoupl(String callid, String recieptno, List<MapSqlParameterSource> paramList);

	public String recieptnoupl(List<MapSqlParameterSource> paramList, HttpSession s);

	public void prnupl(String callid, String contractno, String prn, List<MapSqlParameterSource> paramList);

	public String prnupl(List<MapSqlParameterSource> paramList, HttpSession s);

}
