package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface NbrUploadRepo {
	
	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params);

	public String insertpayoutcollection(String query, List<MapSqlParameterSource> params);

	public String  insertsparrcAssignment(String query, List<MapSqlParameterSource> params);

	public String insertthirdpartypaymentnbr(String sql, List<MapSqlParameterSource> params);
}
