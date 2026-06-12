package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

@Component
public interface COIReprocessReversalRepo {
	
	
	List<String> fetchFileName();
	
	List<String> exportFetchFile();
	
	
	
	boolean executquery();
	
	
	public String insertbasicd_file(String query, List<MapSqlParameterSource> params);

	public String insertemp_file(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR1(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR2(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR3(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR4(String query, List<MapSqlParameterSource> params);

	public String insertglquery_fileR5(String query, List<MapSqlParameterSource> params);
	
	public String insertSpool(String query, List<MapSqlParameterSource> params);





}
