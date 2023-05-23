package com.prodata.Payoutprocess.repo;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface ExcepExport {

	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String vendname,String splname)
			throws IOException;

//	public void fileexport(String startdate, String enddate, String splname, String vendname,HttpSession s);

	
}
