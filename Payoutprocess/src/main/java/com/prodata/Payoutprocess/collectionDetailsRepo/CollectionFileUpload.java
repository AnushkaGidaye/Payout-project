package com.prodata.Payoutprocess.collectionDetailsRepo;

import java.io.File;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

@Service
public interface CollectionFileUpload {
	
	public String fileUpload(File file,HttpSession s);

}
