package com.prodata.Payoutprocess.Cncbased;

import java.io.IOException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Exportprocess;
@Service
public class BoUnmatchExport implements Exportprocess {

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {
		
		//System.out.println("hello");
		return null;
	}

}
