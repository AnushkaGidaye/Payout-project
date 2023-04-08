package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.prodata.Payoutprocess.model.ReOneAuthenticationExport;
import com.prodata.Payoutprocess.model.ReOneCount;
import com.prodata.Payoutprocess.model.ReOneRejectCaseExport;
import com.prodata.Payoutprocess.model.ReOneStatus;

public interface ReOneAuthenticationRepo {

	public String insertOneRsFile(String query, List<MapSqlParameterSource> params);

	List<ReOneAuthenticationExport> exportReOne(String startDate, String endDate);

	List<ReOneRejectCaseExport> discripancyReport(String startDate, String endDate);

	List<ReOneStatus> fetchData(String policyNo, String accNo, String status, String startDate, String endDtae);

	public List<ReOneCount> oneRsCount();

	List<ReOneStatus> fetchDeatils(String accNo);

}
