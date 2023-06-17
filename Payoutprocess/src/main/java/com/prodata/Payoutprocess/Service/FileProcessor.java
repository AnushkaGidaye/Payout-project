package com.prodata.Payoutprocess.Service;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface FileProcessor {
	public String processFile(MultipartFile file, HttpSession s);
}
