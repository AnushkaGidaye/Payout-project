package com.prodata.Payoutprocess.Service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface LoanDataEntryServiceRepo {
	
	List<String> fetchCncDataEntry();

}
