package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.ExportAnnuityFile;

public interface AnnuityServices {
	
	public boolean exeQuery();

	List<ExportAnnuityFile> annuityFile(String startdate, String enddate);
	
	int getLatestCountPartial(String empId, String currentdate);

	AnnuityFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);
	
}
