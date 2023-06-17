package com.prodata.Payoutprocess.repo;

import java.io.File;

import javax.servlet.http.HttpSession;

public interface ExceptionAssigneeMWPARepo {
	
	public String fileUpload(File file,HttpSession s);

}
