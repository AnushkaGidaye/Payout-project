package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface BranchUploadServices {

	public void insertchequeMISreport(String inwardDate, String recvDate, String subType, String callcategory, String callId,
			String policyNo, String callSource, String policyStatus, String location1, String state, String callDesc,
			String days, String ageing, String tatStatus, String recvBy, String callSourceRef, String produsctCode,
			String ownership, String status, String reason, String newPrn, String acNO, String ifsc, String nMCode,
			String mode, String clientNO, String name, String assigneeName, String assigneeId, String o_PRN,
			String chqueNo, String date, String paymentAMT, String lPS, String status2, String pmtreason,
			String repatALert, String re1credit, String re1NameChecking, String indicator, String disbursalstatus,
			String hold, String holdCallId, String callId2, String callDesc2, String department,
			List<MapSqlParameterSource> paramList);

	public String insertchequeMISreport(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsurrenderSUPWMISreport(String inwardDate, String recvDate, String subType, String callcategory,
			String callId, String policyNo, String callSource, String location1, String applicationNo, String days,
			String ageing, String productCode, String lpps, String vendor, String ownership, String remark, String pRN,
			String paymentDate, String paymentReason, String assignmentRemark, String assignmentDate, String emailODate,
			String tofPRN, String onereStatus, String repatStatus, String mWPA, String holdRemark, String holdCall,
			String channel, String clientChanges, String nameConformation, List<MapSqlParameterSource> paramList);

	public String insertsurrenderSUPWMISreport(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode,
			String nri, String applicationNo, String policyNo, String channelDescription9,
			List<MapSqlParameterSource> paramList);

	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s);

 
}
