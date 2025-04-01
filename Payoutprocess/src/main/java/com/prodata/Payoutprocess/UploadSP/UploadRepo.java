package com.prodata.Payoutprocess.UploadSP;

import org.springframework.stereotype.Service;

@Service
public interface UploadRepo {

	boolean uplhldFile(String string);
	
	boolean uplcncFile(String string);
	
	boolean upltotElecFile(String string);

	boolean uplIBankcncfile(String string);

	boolean upltotchequefile(String string);

	boolean uplDisSpoolfile(String string);
	
//	boolean uplDisTotfile(String string);

	//multiple sheet 
	boolean uplDisTotfile(String string,String sheetName);

	boolean uplcncSPCFile(String string);
	
	boolean uplReconBasefile(String string);


	
}
