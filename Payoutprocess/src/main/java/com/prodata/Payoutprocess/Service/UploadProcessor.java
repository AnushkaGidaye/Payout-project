package com.prodata.Payoutprocess.Service;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface UploadProcessor {
	public String processFile(MultipartFile file, HttpSession s);

 
}
