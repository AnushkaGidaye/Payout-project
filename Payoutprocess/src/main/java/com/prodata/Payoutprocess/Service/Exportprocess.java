package com.prodata.Payoutprocess.Service;

import java.io.IOException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface Exportprocess {
	
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException;
	


}
