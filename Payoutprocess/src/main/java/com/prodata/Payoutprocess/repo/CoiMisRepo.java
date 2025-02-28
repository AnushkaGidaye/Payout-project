package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Export_coiMisFile;

@Service
public interface CoiMisRepo {

	List<String> fetchdownloadlistName();

	List<String> fetchFileName();

	List<String> fetchuploadName();

	List<Export_coiMisFile> CoiMisMasterExportOKCase(String startdate, String enddate);

	boolean exeQuery();

 
 
}
