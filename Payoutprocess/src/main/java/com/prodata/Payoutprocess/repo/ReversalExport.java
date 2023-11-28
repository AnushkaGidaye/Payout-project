package com.prodata.Payoutprocess.repo;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface ReversalExport {

	
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String ownership)
			throws IOException;


}
