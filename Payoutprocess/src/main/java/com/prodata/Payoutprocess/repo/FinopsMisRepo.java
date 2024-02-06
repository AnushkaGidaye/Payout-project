package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public interface FinopsMisRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFile();
	
    boolean executquery();

}
