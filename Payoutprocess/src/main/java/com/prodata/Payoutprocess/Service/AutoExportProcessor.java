package com.prodata.Payoutprocess.Service;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface AutoExportProcessor {

	public ResponseEntity<InputStreamResource> fileexport(HttpSession s)
			throws IOException;

}
