package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface LoanUploadService {
	
	public String insertLoanProcess(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertLoanSpaarcAssignment(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String hni, String prodCode, String nri,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> list);
//=========================================================================================================================
	public String insertLoanContractBo(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertLoanProcessContractBo(String contractno, String assigneId, String assigneName, String clientNumber,
			String policyStatus, Double suspensAmt, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> list);

}
