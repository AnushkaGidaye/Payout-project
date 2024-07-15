package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.CoIniModel;
import com.prodata.Payoutprocess.model.ReversalReprocessModel;

@Component
public interface CoInitedRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFileName();
	
	boolean executquery();
	
    boolean uploadSamplingStatus (String string);
    
	public String insertCoInibase(String query, List<MapSqlParameterSource> params); 

	public String insertCpdELE(String query, List<MapSqlParameterSource> params); 

	public String insertProCode(String query, List<MapSqlParameterSource> params); 

	public String insert_payoutContractLevel(String query, List<MapSqlParameterSource> params); 
	
	public String insertReversalReprocess(String query, List<MapSqlParameterSource> params); 
	
	public String insertClientMargerBo(String query, List<MapSqlParameterSource> params); 

	public String insertRgisterBoBFSF(String query, List<MapSqlParameterSource> params); 



	//=====================Export============================
	
	List<CoIniModel> coIniMISExportfile(String startdate, String enddate);
	
	List<CoIniModel> clientMargerExportfile(String startdate, String enddate);
	
	List<CoIniModel> bankFundedSelfFunded(String startdate,String enddate);


}
