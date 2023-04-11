package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.ExportAnnuityFile;

@Service
public interface AnnuityRepo {

	List<String> fetchFileName();

	public boolean exeQuery();

	List<ExportAnnuityFile> annuityFile(String startdate, String enddate);

	int getLatestCountPartial(String empId, String currentdate);

	AnnuityFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);

}
