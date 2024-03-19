package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;

@Component
public interface FinopsMisRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFile();
	
    boolean executquery();
    
    List<FinopsPayoutMisModel> finopsMis();
    
//    List<FinopsPayoutMisModel> finopsMis(String startdate, String enddate);

    
    

}
