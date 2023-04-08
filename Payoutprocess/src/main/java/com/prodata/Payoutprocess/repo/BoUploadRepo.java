package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

@Component
public interface BoUploadRepo {

	public String insertpayoutcontract(String query, List<MapSqlParameterSource> params);

	public String insertprnreqiure(String query, List<MapSqlParameterSource> params);

	public String insertscwf(String query, List<MapSqlParameterSource> params);

	public String insertunclaimboscreencapture(String query, List<MapSqlParameterSource> params);

}
