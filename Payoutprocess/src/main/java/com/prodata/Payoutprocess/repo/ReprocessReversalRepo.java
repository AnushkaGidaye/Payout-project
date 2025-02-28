package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.model.SpoolModel;

@Component
public interface ReprocessReversalRepo {
	
	public String insertReprocessReversal(String query, List<MapSqlParameterSource> params);


	List<String> fetchFileName();

	List<String> exportFetchFile();
	
	List<ReversalReprocessModel> ownershipdata();
	
	
	boolean executquery();
	
	
	//=====================Export============================
	List<ReversalReprocessModel> reversalReprocessExportfile(String startdate, String enddate,String ownership);

}
