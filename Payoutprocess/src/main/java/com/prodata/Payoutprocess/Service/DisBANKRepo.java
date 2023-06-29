package com.prodata.Payoutprocess.Service;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;

public interface DisBANKRepo {

	public ResponseEntity<InputStreamResource> fileExportWithDisdate(String startdate, String enddate,HttpSession s,String disdate) throws IOException;
}


