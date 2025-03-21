package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;
import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.model.ReconPivotModel;

@Component
public interface ReconRepo {

	
	List<String> fetchFileName();
	
	List<String> exportFetchFile();
	
	
	boolean executequery();
	
	
	//===================================================================================================
	
	public String insertBaseFile(String query,List<MapSqlParameterSource> params);

	public String insertConsoRegisterFile(String query,List<MapSqlParameterSource> params);
	
	public String insertGlRegisterFile(String query,List<MapSqlParameterSource> params);


	boolean uplDisSpoolfile(String string);
	

	boolean uplReconBasefile(String string);
	
	
	boolean uplConsoRegfile(String string);


	
	//==================================Export==============================================================

    List<ReconModel> reconbaseExportfile(String startdate,String enddate);

    List<ReconModel> reconBofile(String startdate,String enddate);

    List<ReconPivotModel> reconPivotCountStatus(String startdate, String enddate);

}
