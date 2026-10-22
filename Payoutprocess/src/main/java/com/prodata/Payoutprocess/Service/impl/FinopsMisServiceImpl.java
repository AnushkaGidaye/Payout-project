package com.prodata.Payoutprocess.Service.impl;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class FinopsMisServiceImpl implements FinopsMisService {

	@Autowired
	JdbcTemplate jdbctemplate;
	

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;
	
	@Override
	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_assigneeByFinopsMIS]");
		String sql = "insert into [payout].[dbo].[tbl_assigneeByFinopsMIS] ([callid],[custtype],[recvddate],[recvdtime],[recvdby],[dateassign],[timeassign],[groupname],[assignee],[subgroup],[assignedby],[callcategory],[mastercalltype],[calltype],[subtype],[owner],[committat],[escdate],[tracker],[callsourceref],[state],[aging],[aging_hhmm],[hni],[prodcode],[nri],[applicationno],[policyno],[notes by assignor],[upl_date],[upl_name]) values(:callid,:custtype,:recvddate,:recvdtime,:recvdby,:dateassign,:timeassign,:groupname,:assignee,:subgroup,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,:notesbyassignor,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");
//

		return rowAff.toString();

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

//========================================================================================================================

	@Override
	public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, String committat, String escdate, String tracker, String callsourceref,
			String state, String aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno,String channelDescription, List<MapSqlParameterSource> paramList) {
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
		param.addValue("channelDescription", channelDescription);
		paramList.add(param);
	}

	@Override
	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SpaarcAssignmentFinops]");
		String sql = "insert into [payout].[dbo].[tbl_SpaarcAssignmentFinops] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ "(:callid,:custtype,:recvddate,:recvdtime,:dateassign,:timeassign,:assignedby,:callcategory,:mastercalltype,:calltype,:subtype,:owner,:committat,:escdate,:tracker,:callsourceref,:state,:aging,:aginghhmm,:hni,:prodcode,:nri,:applicationno,:policyno,:channelDescription,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");
//

		return rowAff.toString();

	}

	//========================================================================================================================

	@Override
	public void insertCallClose(String callID, String callType, String tracker, String callStatus, String closedBy,
			BigInteger closedDate, String receivedBy, String subType, Double committat, BigInteger originalTat,
			String closeReason, String location1, String owner, String defectReason, String callCategory, String custID,
			String custType, String applicationNo, String policyNo, String hni, String status, String pruCustID,
			String agentType, String clientType, String docPin, String callSourceRef, String closureType,
			String areaCode, String tatDate, String strField2, String closedTime, String allotedId, String receivedTime,
			String reopenedBy, String reopenedDateTime, String reopenedClosedBy, String reopenedClosedDateTime,
			String sentDt, String recdDt, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("callID", callID);
		param.addValue("callType", callType);
		param.addValue("tracker", tracker);
		param.addValue("callStatus", callStatus);
		param.addValue("closedBy", closedBy);
		param.addValue("closedDate", closedDate);
		param.addValue("receivedBy", receivedBy);
		param.addValue("subType", subType);
		param.addValue("committat", committat); 
		param.addValue("originalTat", originalTat);
		param.addValue("closeReason", closeReason);
		param.addValue("location1", location1);
		param.addValue("owner", owner);
		param.addValue("defectReason", defectReason);
		param.addValue("callCategory", callCategory);
		param.addValue("custID", custID);
		param.addValue("custType", custType);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("hni", hni);
		param.addValue("status", status);
		param.addValue("pruCustID", pruCustID);
		param.addValue("agentType", agentType);
		param.addValue("clientType", clientType);
		param.addValue("docPin", docPin);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("closureType", closureType);
		param.addValue("areaCode", areaCode);
		param.addValue("tatDate", tatDate);
		param.addValue("strField2", strField2);
		param.addValue("closedTime", closedTime);
		param.addValue("allotedId", allotedId);
		param.addValue("receivedTime", receivedTime);
		param.addValue("reopenedBy", reopenedBy);
		param.addValue("reopenedDateTime", reopenedDateTime);
		param.addValue("reopenedClosedBy", reopenedClosedBy);
		param.addValue("reopenedClosedDateTime", reopenedClosedDateTime);
		param.addValue("sentDt", sentDt);
		param.addValue("recdDt", recdDt);
		paramList.add(param);

		
	}

	@Override
	public String insertCallClose(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMisCallClose]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsMisCallClose] ([CallID],[CallType],[Tracker],[CallStatus],[ClosedBy],[ClosedDate],[RecvdBy],[SubType],[CommitTAT],[OriginalTat],[CloseReason],[Location1],[OWNER],[Defect_Reason],[CallCategory],[CustID],[CustType],[ApplicationNo],[PolicyNo],[HNI],[STATUS],[PruCustID],[AgentType],[ClientType],[DocPin],[CallSourceRef],[ClosureType],[AreaCode],[TATDate],[strField2],[ClosedTime],[AllotedId],[RecvdTime],[ReOpenedBy],[ReOpenedDateTime],[ReOpenedClosedBy],[ReOpenedClosedDateTime],[SentDt],[RecdDt],[upl_date],[upl_name]) "
				+ "values(:callID,:callType,:tracker,:callStatus,:closedBy,:closedDate,:receivedBy,:subType,:committat,:originalTat,:closeReason,:location1,:owner,:defectReason,:callCategory,:custID,:custType,:applicationNo,:policyNo,:hni,:status,:pruCustID,:agentType,:clientType,:docPin,:callSourceRef,:closureType,:areaCode,:tatDate,:strField2,:closedTime,:allotedId,:receivedTime,:reopenedBy,:reopenedDateTime,:reopenedClosedBy,:reopenedClosedDateTime,:sentDt,:recdDt, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");


		return rowAff.toString();

	}
	//========================================================================================================================

	@Override
	public void insertcordysData(String contractNo, String callId, String callType, String subType, String status,
			String vendor, List<MapSqlParameterSource> paramList) {	
		MapSqlParameterSource param = new MapSqlParameterSource();
			param.addValue("contractNo", contractNo);
			param.addValue("callId", callId);
			param.addValue("callType", callType);
			param.addValue("subType", subType);
			param.addValue("status", status);
			param.addValue("vendor", vendor);
		paramList.add(param);
		}
	
	@Override
	public String insertcordysData(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_CordysFinopsMIs]");
		String sql = "insert into [payout].[dbo].[tbl_CordysFinopsMIs] ( [CONTRACT_NO],[CALLID],[CALLTYPE],[SUBTYPE],[STATUS],[VENDOR],[upl_date],[upl_name]) "
				+ "values(:contractNo,:callId,:callType,:subType,:status,:vendor,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");


		return rowAff.toString();

	}

	//========================================================================================================================



	@Override
	public void insertFinopsAging(String days, String ageing,String bodAgeing,  List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("bodAgeing", bodAgeing);

		
		paramList.add(param);
	}




	@Override
	public String insertFinopsAging(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsAging]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsAging] ( [Days],[Ageing],[BodAgeing],[upl_date],[upl_name]) "
				+ "values(:days,:ageing,:bodAgeing, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

//		jdbctemplate.update(
//				"update a set a.AssignToFinopsUpload = b.subtype, a.Mapp_Flag='DiscrepancyY', a.Current_Status='Discrepancy Pool',  a.assignmetRemark=b.[notes by assignor] from  tbl_surrender a, [assignebyfinops_surrender] b where  a.callid=b.callid and Mapp_Flag is not null and Current_Status not in ('Payment Disbursed','Payment Process done-Disbursal Pending', 'Belong to CAMS', '100% Tof Done', 'Transaction not triggered', 'Allocation pending')");


		return rowAff.toString();

	}

//========================================================================================================================



	@Override
	public void insertOwnership(String subtype, String ownerwiseSubtypes, String pdownership, String ownership,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("subtype", subtype);
		param.addValue("ownerwiseSubtypes", ownerwiseSubtypes);
		param.addValue("pdownership", pdownership);
		param.addValue("ownership", ownership);
		paramList.add(param);
		
	}




	@Override
	public String insertOwnership(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsOwnership]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsOwnership] ( [Subtype],[OwnerwiseSubtypes],[PDOWNERSHIP],[OWNERSHIP],[upl_date],[upl_name]) "
				+ "values(:subtype,:ownerwiseSubtypes,:pdownership,:ownership, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));



		return rowAff.toString();

	}


	//========================================================================================================================

	

	@Override
	public void insertOwnershipOther(String subtype, String ownerwiseSubtypes, String pdownership, String ownership,
			List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("subtype", subtype);
		param.addValue("ownerwiseSubtypes", ownerwiseSubtypes);
		param.addValue("pdownership", pdownership);
		param.addValue("ownership", ownership);
		paramList2.add(param);
	}




	@Override
	public String insertOwnershipOther(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsOwnershipOther]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsOwnershipOther] ( [Subtype],[OwnerwiseSubtypes],[PDOWNERSHIP],[OWNERSHIP],[upl_date],[upl_name]) "
				+ "values(:subtype,:ownerwiseSubtypes,:pdownership,:ownership, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));



		return rowAff.toString();

	}



	//========================================================================================================================

	

	@Override
	public void insertSubtypeRem(String subtype, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("subtype", subtype);
		paramList.add(param);
		
	}




	@Override
	public String insertSubtypeRem(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinRemovalSubtype]");
		String sql = "insert into [payout].[dbo].[tbl_FinRemovalSubtype] ( [Subtype],[upl_date],[upl_name]) "
				+ "values(:subtype, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));



		return rowAff.toString();

	}


//========================================================================================================================
    @Override
	public void lppsfileuplaodSU(String rldgcoy, String sacscode, String rldgpfx, String rldgacct, String origcurr,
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
		param.addValue("statcode", statcode);
		paramList.add(param);
	}




	@Override
	public String lppsfileuplaodSU(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_LppsFinopsMIs]");
		String sql = "insert into [payout].[dbo].[tbl_LppsFinopsMIs] ([RLDGCOY],[SACSCODE],[RLDGPFX],[RLDGACCT],[ORIGCURR],[SACSTYP],[SACSCURBAL],[USER_PROFILE],[JOB_NAME],[DATIME],[STATCODE],[upl_date],[upl_name])"
				+ "values(:rldgcoy,:sacscode,:rldgpfx,:rldgacct,:origcurr,:sacstyp,:sacscurbal,:userprofile,:jobname,:datime,:statcode, (SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}
//========================================================================================================================




	@Override
	public void insertStopPaymentFinops(String recordid, String instruno, String accno, BigInteger amt, String paytrefno,
			String prnno, String clarification, String callid, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("recordid", recordid);
		param.addValue("instruno", instruno);
		param.addValue("accno", accno);
		param.addValue("amt", amt);
		param.addValue("paytrefno", paytrefno);
		param.addValue("prnno", prnno);
		param.addValue("clarification", clarification);
		param.addValue("callid", callid);
		paramList.add(param);
	}




	@Override
	public String insertStopPaymentFinops(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_StopPaymentFinops]");
		String sql = "insert into [payout].[dbo].[tbl_StopPaymentFinops] ([RecordId],[InstruNo],[AccNo],[Amt],[PaytRefNo],[PRNNo],[Clarification],[CallId],[upl_date],[upl_name])"
				+ "values(:recordid,:instruno,:accno,:amt,:paytrefno,:prnno,:clarification,:callid,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}


	//========================================================================================================================


	@Override
	public void insertCallIdUpdateFinops(String callId, String standardRemark, String finalremark, String reason,String dateAssign,String pdOwnership,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callId", callId);
		param.addValue("standardRemark", standardRemark);
		param.addValue("finalremark", finalremark);
		param.addValue("reason", reason);
		param.addValue("dateAssign", dateAssign);
		param.addValue("pdOwnership", pdOwnership);
	    paramList.add(param);
	
		
	}




	@Override
	public String insertCallIdUpdateFinops(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_finopsCallUpdate]");
		String sql = "insert into [payout].[dbo].[tbl_finopsCallUpdate] ([Callid],[STANDARDREMARK],[FinalREMARK],[Reason],[dateAssign],[pdOwnership],[upl_date],[upl_name])"
				+ "values(:callId,:standardRemark,:finalremark,:reason,:dateAssign,:pdOwnership,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}



//========================================================================================================================




	@Override
	public void insertRegIciciPayoutSpoc(String regulatorySubTypeRegIc, String payoutSPOCRegIC,
			List<MapSqlParameterSource> paramList) {
		// TODO Auto-generated method stub
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("regulatorySubTypeRegIc", regulatorySubTypeRegIc);
		param.addValue("payoutSPOCRegIC", payoutSPOCRegIC);
		paramList.add(param);
	
		
	}




	@Override
	public String insertRegIciciPayoutSpoc(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMisSPOCRegICICI]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsMisSPOCRegICICI] ([RegulatorySubType],[payoutSPOC],[upl_date],[upl_name])"
				+ "values(:regulatorySubTypeRegIc,:payoutSPOCRegIC,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}

//----------------------------------------------------------------------------------------------------------------


	@Override
	public void insertRegOtherPayoutSpoc(String regulatorySubTypeRegIC, String payoutSPOCRegOth,
			List<MapSqlParameterSource> paramList2) {
		// TODO Auto-generated method stub
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("regulatorySubTypeRegIC", regulatorySubTypeRegIC);
		param.addValue("payoutSPOCRegOth", payoutSPOCRegOth);
		paramList2.add(param);
	
		
	}




	@Override
	public String insertRegOtherPayoutSpoc(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMisSPOCRegOther]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsMisSPOCRegOther] ([RegulatorySubType],[payoutSPOC],[upl_date],[upl_name])"
				+ "values(:regulatorySubTypeRegIC,:payoutSPOCRegOth,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}

	//----------------------------------------------------------------------------------------------------------------




	@Override
	public void insertNonRegICICIPayoutSpoc(String regulatorySubTypeNonRegICI, String payoutSPOCNonRegICI,
			List<MapSqlParameterSource> paramList3) {
		// TODO Auto-generated method stub
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("regulatorySubTypeNonRegICI", regulatorySubTypeNonRegICI);
		param.addValue("payoutSPOCNonRegICI", payoutSPOCNonRegICI);
		paramList3.add(param);
	
		
	}




	@Override
	public String insertNonRegICICIPayoutSpoc(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMisSPOCNonRegICICI]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsMisSPOCNonRegICICI] ([RegulatorySubType],[payoutSPOC],[upl_date],[upl_name])"
				+ "values(:regulatorySubTypeNonRegICI,:payoutSPOCNonRegICI,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}


	//----------------------------------------------------------------------------------------------------------------


	@Override
	public void insertNonRegOtherPayoutSpoc(String regulatorySubTypeNonRegOth, String payoutSPOCNonRegOth,
			List<MapSqlParameterSource> paramList4) {
		// TODO Auto-generated method stub
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("regulatorySubTypeNonRegOth", regulatorySubTypeNonRegOth);
		param.addValue("payoutSPOCNonRegOth", payoutSPOCNonRegOth);
		paramList4.add(param);
	
		
	}




	@Override
	public String insertNonRegOtherPayoutSpoc(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_FinopsMisSPOCNonRegOther]");
		String sql = "insert into [payout].[dbo].[tbl_FinopsMisSPOCNonRegOther] ([RegulatorySubType],[payoutSPOC],[upl_date],[upl_name])"
				+ "values(:regulatorySubTypeNonRegOth,:payoutSPOCNonRegOth,(SELECT CAST( GETDATE() AS Date )),('" + username + "'))";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));

        return rowAff.toString();

	}






	//========================================================================================================================







//========================================================================================================================



}
