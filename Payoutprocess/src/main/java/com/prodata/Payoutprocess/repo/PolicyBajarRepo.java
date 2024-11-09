package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.PbModel;

@Component
public interface PolicyBajarRepo {

	
	List<String> fetchfileName();
	
	List<String> exportFetchFile();
	
	boolean executeQuery();
	
	
	List<PbModel> pbMis();
	
	List<PbModel> MisDisStatus();
	
	List<PbModel> MisHoldDisbursalStatus();
	
	List<PbModel> MisPolicyOnHoldStatus();
	
	List<PbModel> MisHoldPenResonStatus();
	
	
	List<PbModel> MisCsuCorresStatus();
	
	List<PbModel> MisOtherCsuCorresStatus();
	
	
	
	
}
