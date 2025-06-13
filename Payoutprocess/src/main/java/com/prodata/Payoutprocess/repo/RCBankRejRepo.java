package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.RcBankRejModel;

@Component
public interface RCBankRejRepo {
	
	List<String> fetchfileName();
	
	List<String> exportFetchFile();
	
	boolean executeQuery();
	
	List<RcBankRejModel> BankRejMis(String startdate, String enddate);

	

}

