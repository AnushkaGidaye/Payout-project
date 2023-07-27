package com.prodata.Payoutprocess.repo;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;

public interface DisREVRepo {

	public ResponseEntity<InputStreamResource> fileExportWithDisREVRepo(String startdate, String enddate,HttpSession s,String revdate) throws IOException;

}
