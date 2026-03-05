package com.prodata.Payoutprocess.electronicDisbursalRepo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.prodata.Payoutprocess.model.WebReversalExportModel;


public interface WebReversalRepo {

	List<String> fetchFileName();
	
	
	public String insert_webresvresal(String query, List<MapSqlParameterSource> params);
	
	
	boolean exportwebreport(String fileName);
	
	
	List<WebReversalExportModel> WebreportExport(String startdate, String enddate);
	
	List<String> exportFetchFile();



}
