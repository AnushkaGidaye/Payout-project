package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

@Component
public interface CoInitedRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFileName();
	
	boolean executquery();
	
	public String insertCoInibase(String query, List<MapSqlParameterSource> params); 

	public String insertCpdELE(String query, List<MapSqlParameterSource> params); 

	public String insertProCode(String query, List<MapSqlParameterSource> params); 

}
