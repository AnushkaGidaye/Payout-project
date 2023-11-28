package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface ChqueUploadRepo {
	
	public String insert_payoutContractLevel(String query, List<MapSqlParameterSource> params);
	
	List<String> fetchFileName();

	List<String> exportFetchFile();
	
	
}
