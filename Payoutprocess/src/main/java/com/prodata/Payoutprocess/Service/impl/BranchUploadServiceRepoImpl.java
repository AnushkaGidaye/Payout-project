package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
 import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BranchUploadServices;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.branchUploadRepo;

@Service
public class BranchUploadServiceRepoImpl implements BranchUploadServices {
 
	@Autowired
	branchUploadRepo branchUploadRepo;
	
 	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;
	
	@Override
	public void insertchequeMISreport(String inwardDate, String recvDate, String subType, String callcategory, String callId,
			String policyNo, String callSource, String policyStatus, String location1, String state, String callDesc,
			String days, String ageing, String tatStatus, String recvBy, String callSourceRef, String produsctCode,
			String ownership, String status, String reason, String newPrn, String acNO, String ifsc, String nMCode,
			String mode, String clientNO, String name, String assigneeName, String assigneeId, String o_PRN,
			String chqueNo, String date, String paymentAMT, String lPS, String status2, String pmtreason,
			String repatALert, String re1credit, String re1NameChecking, String indicator, String disbursalstatus,
			String hold, String holdCallId, String callId2, String callDesc2, String department, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("inwardDate", inwardDate);
		param.addValue("recvDate", recvDate);
		param.addValue("subType", subType);
 		param.addValue("Callcategory", callcategory);
		param.addValue("CallId", callId);
		param.addValue("PolicyNo", policyNo);
		param.addValue("CallSource", callSource);
		param.addValue("PolicyStatus", policyStatus);
		param.addValue("Location1", location1);
		param.addValue("state", state);
		param.addValue("CallDesc", callDesc);
		param.addValue("Days", days);
		param.addValue("Ageing", ageing);
		param.addValue("TatStatus", tatStatus);
		param.addValue("RecvBy", recvBy);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("ProdusctCode", produsctCode);
		param.addValue("Ownership", ownership);
		param.addValue("Status", status);
		param.addValue("Reason", reason);
		param.addValue("NewPrn", newPrn);
		param.addValue("AcNO", acNO);
		param.addValue("Ifsc", ifsc);
		param.addValue("NMCode", nMCode);
		param.addValue("Mode", mode);
		param.addValue("ClientNO", clientNO);
		param.addValue("Name", name);
		param.addValue("assigneeName", assigneeName);
		param.addValue("assigneeId", assigneeId);
		param.addValue("O_PRN", o_PRN);
		param.addValue("chqueNo", chqueNo);
		param.addValue("Date", date);
		param.addValue("PaymentAMT", paymentAMT);
		param.addValue("LPS", lPS);
		param.addValue("status2", status2);
		param.addValue("pmtreason", pmtreason);
		param.addValue("RepatALert", repatALert);
		param.addValue("Re1credit", re1credit);
		param.addValue("Re1NameChecking", re1NameChecking);
		param.addValue("Indicator", indicator);
		param.addValue("disbursalstatus", disbursalstatus);
		param.addValue("Hold", hold);
		param.addValue("HoldCallId", holdCallId);
		param.addValue("callId2", callId2);
		param.addValue("CallDesc2", callDesc2);
		param.addValue("Department", department);
		
		paramList.add(param);
		
	}

	@Override
	public String insertchequeMISreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

 		jdbctemplate.update("truncate table [payout].[dbo].[ChequeReprocessingMisTable]");
		String sql = "insert into [payout].[dbo].[ChequeReprocessingMisTable] ([inwardDate],[RecvDate],[subType],[Callcategory],[CallId],[PolicyNo],[CallSource],[PolicyStatus],[Location1],[state],[CallDesc],[Days],[Ageing],[TatStatus],[RecvBy],[callSourceRef],[ProdusctCode],[Ownership],[Status],[Reason],[NewPrn],[AcNO],[Ifsc],[NMCode],[Mode],[ClientNO],[Name],[assigneeName],[assigneeId],[O_PRN],[chqueNo],[Date],[PaymentAMT],[LPS],[status2],[pmtreason],[RepatALert],[Re1credit],[Re1NameChecking],[Indicator],[disbursalstatus],[Hold],[HoldCallId],[callId2],[CallDesc2],[Department],[upl_date],[upl_name]) "
				+ "values (:inwardDate, :recvDate, :subType, :Callcategory, :CallId, :PolicyNo, :CallSource, \r\n"
				+ "    :PolicyStatus, :Location1, :state, :CallDesc, :Days, :Ageing, :TatStatus, :RecvBy, \r\n"
				+ "    :callSourceRef, :ProdusctCode, :Ownership, :Status, :Reason, :NewPrn, :AcNO, :Ifsc, \r\n"
				+ "    :NMCode, :Mode, :ClientNO, :Name, :assigneeName, :assigneeId, :O_PRN, :chqueNo, \r\n"
				+ "    :Date, :PaymentAMT, :LPS, :status2, :pmtreason, :RepatALert, :Re1credit, :Re1NameChecking, \r\n"
				+ "    :Indicator, :disbursalstatus, :Hold, :HoldCallId, :callId2, :CallDesc2, :Department, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
		return branchUploadRepo.insertChequeReprocessingMis(sql, paramList);
	}

	@Override
	public void insertsurrenderSUPWMISreport(String inwardDate, String recvDate, String subType, String callcategory,
			String callId, String policyNo, String callSource, String location1, String applicationNo, String days,
			String ageing, String productCode, String lpps, String vendor, String ownership, String remark, String pRN,
			String paymentDate, String paymentReason, String assignmentRemark, String assignmentDate, String emailODate,
			String tofPRN, String onereStatus, String repatStatus, String mWPA, String holdRemark, String holdCall,
			String channel, String clientChanges, String nameConformation, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("inwardDate", inwardDate);
		param.addValue("recvDate", recvDate);
		param.addValue("subType", subType);
 		param.addValue("Callcategory", callcategory);
		param.addValue("CallId", callId);
		param.addValue("PolicyNo", policyNo);
		param.addValue("CallSource", callSource);
		param.addValue("location1", location1);
		param.addValue("applicationNo", applicationNo);
		param.addValue("days", days);
		param.addValue("ageing", ageing);
		param.addValue("productCode", productCode);
		param.addValue("lpps", lpps);
		param.addValue("vendor", vendor);
		param.addValue("ownership", ownership);
		param.addValue("remark", remark);
		param.addValue("pRN", pRN);
		param.addValue("paymentDate", paymentDate);
		param.addValue("paymentReason", paymentReason);
		param.addValue("assignmentRemark", assignmentRemark);
		param.addValue("assignmentDate", assignmentDate);
		param.addValue("emailODate", emailODate);
		param.addValue("tofPRN", tofPRN);
		param.addValue("onereStatus", onereStatus);
		param.addValue("repatStatus", repatStatus);
		param.addValue("mWPA", mWPA);
		param.addValue("holdRemark", holdRemark);
		param.addValue("holdCall", holdCall);
		param.addValue("channel", channel);
		param.addValue("clientChanges", clientChanges);
		param.addValue("nameConformation", nameConformation);
	 
		paramList.add(param);
		
	}

	@Override
	public String insertsurrenderSUPWMISreport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

 		jdbctemplate.update("truncate table [payout].[dbo].[Surrender_MIS_Upload]");
		String sql = "insert into [payout].[dbo].[Surrender_MIS_Upload] ([inwardDate],[RecvDate],[subType],[Callcategory],[CallId],[PolicyNo],[CallSource],[Location1],[ApplicationNo],[Days],[Ageing],[ProductCode],[Lpps],[Vendor],[Ownership],[Remark],[PRN],[PaymentDate],[PaymentReason],[AssignmentRemark],[AssignmentDate],[EmailODate],[TofPRN],[onereStatus],[RepatStatus],[MWPA],[HoldRemark],[HoldCall],[Channel],[ClientChanges],[NameConformation],[upl_date],[upl_name]) "
				+ "values (:inwardDate, :recvDate, :subType, :Callcategory, :CallId, :PolicyNo, :CallSource, \r\n"
				+ "    :location1, :applicationNo, :days, :ageing, :productCode, :lpps, :vendor, :ownership, \r\n"
				+ "    :remark, :pRN, :paymentDate, :paymentReason, :assignmentRemark, :assignmentDate, :emailODate, :tofPRN, \r\n"
				+ "    :onereStatus, :repatStatus, :mWPA, :holdRemark, :holdCall, :channel, :clientChanges, :nameConformation, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		
		return branchUploadRepo.insertSurrenderSUPWMis(sql, paramList);
	}

	@Override
	public void insertsparrcassignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode,
			String nri, String applicationNo, String policyNo, String channelDescription9,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("custType", custType);
		param.addValue("recvdDate", recvdDate);
		param.addValue("recvdTime", recvdTime);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
		param.addValue("assignedBy", assignedBy);
		param.addValue("callCategory", callCategory);
		param.addValue("masterCallType", masterCallType);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("owner", owner);
		param.addValue("commitTAT", commitTAT);
		param.addValue("escDate", escDate);
		param.addValue("tracker", tracker);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("agingHHMM", agingHHMM);
		param.addValue("hni", hni);
		param.addValue("prodCode", prodCode);
		param.addValue("nri", nri);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("channelDescription9", channelDescription9);
		paramList.add(param);

	}

	@Override
	public String insertsparrcassignment(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[Spaarc_Assignment_Report_Daily_Branch]");
		String sql = "insert into [payout].[dbo].[Spaarc_Assignment_Report_Daily_Branch] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name]) values"
				+ " (:callID,:custType,:recvdDate,:recvdTime,:dateAssign,:timeAssign,:assignedBy,:callCategory,:masterCallType,"
				+ ":callType,:subType,:owner,:commitTAT,:escDate,:tracker,:callSourceRef,:state,:aging,:agingHHMM,:hni,:prodCode,:nri,:applicationNo,:policyNo,:channelDescription9,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return branchUploadRepo.insertsparrcAssignment(sql, paramList);
	}

}
