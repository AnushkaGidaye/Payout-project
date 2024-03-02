package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface FinopsMisService  {
	
	public String insertassigntofinops(List<MapSqlParameterSource> paramList, HttpSession s);

   public void insertassigntofinops(String callid, String custtype, String recvddate, String recvdtime, String recvdby,
			String dateassign, String timeassign, String groupname, String assignee, String subgroup, String assignedby,
			String callcategory, String mastercalltype, String calltype, String subtype, String owner, String committat,
			String escdate, String tracker, String callsourceref, String state, String aging, String aginghhmm,
			String hni, String prodcode, String nri, String applicationno, String policyno, String notesbyassignor,
			List<MapSqlParameterSource> paramList);
//====================================================================================================================================================

   public void insertassigntome(String callid, String custtype, String recvddate, String recvdtime, String dateassign,
			String timeassign, String assignedby, String callcategory, String mastercalltype, String calltype,
			String subtype, String owner, String committat, String escdate, String tracker, String callsourceref,
			String state, String aging, String aginghhmm, String hni, String prodcode, String nri, String applicationno,
			String policyno,String channelDescription, List<MapSqlParameterSource> paramList);

	public String insertassigntome(List<MapSqlParameterSource> paramList, HttpSession s);

	//====================================================================================================================================================

public void insertCallClose(String callID,String callType,String tracker,String callStatus,String closedBy,
		String closedDate,String receivedBy,String subType,String commitTAT,String originalTat,String closeReason,
		String location1,String owner,String defectReason,String callCategory,String custID,String custType,
		String applicationNo,String policyNo,String hni,String status,String pruCustID,String agentType,
		String clientType,String docPin,String callSourceRef,String closureType,String areaCode,String tatDate,
		String strField2,String closedTime,String allotedId,String receivedTime,String reopenedBy,String reopenedDateTime, 
		String reopenedClosedBy,String reopenedClosedDateTime,String sentDt,String recdDt,List<MapSqlParameterSource> paramList);

public String insertCallClose(List<MapSqlParameterSource> paramList, HttpSession s);

//====================================================================================================================================================

public void insertcordysData(String date,String CHDRNUM,String CNTTYPE,String STATCODE,String BATCTRCDE,String SPLINDIC ,String TRANSACTION_DATE ,	String OCCDATE,String PTDATE ,
		String USER_PROFILE,String SURNAME1,String GIVENAME ,String CLNTNUM ,String TTMPRCNO,String SURNAME,String GIVNAME ,String CLNTNUM1,String SACSCURBAL ,String Vender,
		List<MapSqlParameterSource> paramList);

public String insertcordysData(List<MapSqlParameterSource> paramList, HttpSession s);

//====================================================================================================================================================
public void insertFinopsAging(String days,String ageing,List<MapSqlParameterSource> paramList);

public String insertFinopsAging(List<MapSqlParameterSource> paramList, HttpSession s);
//====================================================================================================================================================
public void insertOwnership(String subtype,String ownerwiseSubtypes,String pdownership,String ownership,  List<MapSqlParameterSource> paramList);

public String insertOwnership(List<MapSqlParameterSource> paramList, HttpSession s);
//====================================================================================================================================================
public void lppsfileuplaodSU(String rldgcoy, String sacscode, String rldgpfx, String rldgacct, String origcurr,
		String sacstyp, Double sacscurbal, String userprofile, String jobname, String datime, String statcode,
		List<MapSqlParameterSource> paramList);

public String lppsfileuplaodSU(List<MapSqlParameterSource> paramList, HttpSession s);
//====================================================================================================================================================


public void insertStopPaymentFinops(String recordid, String instruno, String accno, String amt, String paytrefno,
		String prnno, String clarification, String callid, 
		List<MapSqlParameterSource> paramList);

public String insertStopPaymentFinops(List<MapSqlParameterSource> paramList, HttpSession s);

//====================================================================================================================================================


public void insertCallIdUpdateFinops(String callId, String standardRemark,  String finalremark, String reason,String dateAssign,String pdOwnership,
		List<MapSqlParameterSource> paramList);

public String insertCallIdUpdateFinops(List<MapSqlParameterSource> paramList, HttpSession s);


}


