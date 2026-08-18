package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.prodata.Payoutprocess.Disbursal.GAModel;
import com.prodata.Payoutprocess.model.GroupAsiaModel;

public interface GroupAsiaRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFileName();
	
//======================================================================================================================

	public String insertBoMaster(String query, List<MapSqlParameterSource> params);
	
	public String insertSpoolG(String query, List<MapSqlParameterSource> params);


	public String insertSpool(String query, List<MapSqlParameterSource> params);

	public String insertDiscrpancy(String query, List<MapSqlParameterSource> params);

	public String insertReOne(String query, List<MapSqlParameterSource> params);

	public String insertMasterCode(String query, List<MapSqlParameterSource> params);
	
	public String insertMasterChecklist(String query, List<MapSqlParameterSource> params);

	public String insertMasterChecklistCliams(String query, List<MapSqlParameterSource> params);

	public String insertMasterChecklistICICI(String query, List<MapSqlParameterSource> params);

	
	public String insertIpl(String query, List<MapSqlParameterSource> params);
	
	public String insertFinalRem(String query, List<MapSqlParameterSource> params);
	
	public String insertMasterRequiredFile(String query, List<MapSqlParameterSource> params);
	
	public String insertDisStatusFile(String query, List<MapSqlParameterSource> params);
	
	public String insertMasterFileConsoFile(String query, List<MapSqlParameterSource> params);

	
	public String insertChequeMasterFileConsoFile(String query, List<MapSqlParameterSource> params);



//======================================================================================================================
  
	boolean executequery();
	
	
	List<GroupAsiaModel> PivotStatus(String startdate, String enddate);
	
	List<GroupAsiaModel> MaseterPivotStatus();

	
//======================================================================================================================
	
	List<GroupAsiaModel> needToCheckmasterCodefile(String startdate, String enddate);

	List<GroupAsiaModel> tOTGroupAsiaMonthFile(String startdate, String enddate);

	List<GroupAsiaModel> groupAsiaMasterfileConso(String startdate, String enddate);

    List<GroupAsiaModel> groupAsiaMasterRequiredFile(String startdate,String enddate);
    
    
    List<GAModel> groupAsiaTot(String startdate,String enddate);

    List<GAModel> groupAsiaChqTot(String startdate,String enddate);
    


 //======================================================================================================================

    boolean uplMasterFile(String string);
    
}
