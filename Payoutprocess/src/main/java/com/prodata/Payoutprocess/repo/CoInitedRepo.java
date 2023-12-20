package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public interface CoInitedRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFileName();
	
	boolean executquery();

}
