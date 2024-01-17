package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
@Service
public interface branchUploadRepo {

	public String insertChequeReprocessingMis(String query, List<MapSqlParameterSource> params);

	public String insertSurrenderSUPWMis(String query, List<MapSqlParameterSource> params);

	public String insertsparrcAssignment(String query, List<MapSqlParameterSource> params);

}
