package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.AutoSamplingModel;

@Component
public interface AutoSamplingRepo {

	List<String> fetchFileName();

	List<String> exportFetchFile();

	boolean executequery();

	// ===================================================================================================
	public String insertMrngSpool(String query,List<MapSqlParameterSource> params);

	public String insertEvngSpool(String query,List<MapSqlParameterSource> params);
	
	// ===================================================================================================

    List<AutoSamplingModel> coiPayList();


    List<AutoSamplingModel> nonCoiPayList();

    List<AutoSamplingModel> finalSummaryPayList();
    
    List<AutoSamplingModel> autoSamplingMis();
    
    List<AutoSamplingModel> autoSamplingComapnyExport();

    List<AutoSamplingModel> autoSamplingCustomberExport();



}
