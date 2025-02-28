package com.prodata.Payoutprocess.Cncbased;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChequeDisbursalController implements UploadProcessor {

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

}
