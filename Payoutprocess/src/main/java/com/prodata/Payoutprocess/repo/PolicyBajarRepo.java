package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.PbModel;
import com.prodata.Payoutprocess.model.PbPivotModel;

@Component
public interface PolicyBajarRepo {

	
	List<String> fetchfileName();
	
	List<String> exportFetchFile();
	
	boolean executeQuery();
	
	
	List<PbModel> pbMis(String startdate, String enddate);
	
	List<PbModel> MisDisStatus();
	
	List<PbModel> MisHoldDisbursalStatus();
	
	List<PbModel> MisPolicyOnHoldStatus();
	
	List<PbModel> MisHoldPenResonStatus();
	
	
	List<PbModel> MisCsuCorresStatus();
	
	List<PbModel> MisOtherCsuCorresStatus();
	
	List<PbModel> UlipStatus();
	
	
	List<PbModel> NonUlipStatus();

	

	
	List<PbPivotModel> MisDisbursalStatus();
	
	
	
	
	
	
}
