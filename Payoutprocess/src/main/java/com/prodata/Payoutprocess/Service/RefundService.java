package com.prodata.Payoutprocess.Service;

import java.io.IOException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface RefundService {
	
	public ResponseEntity<InputStreamResource> fileexport() throws IOException;


}
