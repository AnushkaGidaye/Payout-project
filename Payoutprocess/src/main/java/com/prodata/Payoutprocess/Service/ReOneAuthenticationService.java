package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.prodata.Payoutprocess.model.ReOneAuthenticationExport;
import com.prodata.Payoutprocess.model.ReOneCount;
import com.prodata.Payoutprocess.model.ReOneRejectCaseExport;
import com.prodata.Payoutprocess.model.ReOneStatus;

public interface ReOneAuthenticationService {

	public void insertOneRsFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertOneRsFile(String policyNo, String beneName, String beneAccNo, String ifscCode, String clientNo,
			String paymentReason, List<MapSqlParameterSource> list);

	List<ReOneAuthenticationExport> exportReOne(String startDate, String endDate);

	List<ReOneRejectCaseExport> discripancyReport(String startDate, String endDate);

	List<ReOneStatus> fetchData(String policyNo, String accNo, String status, String startDate, String endDtae);

	public List<ReOneCount> oneRsCount();

	List<ReOneStatus> fetchDeatils(String accNo);
	
	public String exeQueryForOneRs(HttpSession s);
}
