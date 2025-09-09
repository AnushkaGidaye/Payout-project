package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Export_ClientMergerFile;
import com.prodata.Payoutprocess.model.TrackingModel;

@Service
public interface ClientMergerRepo {

	
	List<String> fetchFileName();

	boolean exeQuery();

	List<String> fetchdownloadlistName();
 

	List<Export_ClientMergerFile> ClientMergerExport(String startdate, String enddate);
	
	List<Export_ClientMergerFile> ClientMergerExcludeExport(String startdate, String enddate);

	List<Export_ClientMergerFile> ClientMergerExcludeElectronicExport(String startdate, String enddate);

	
	List<Export_ClientMergerFile> BankFundedExport(String startdate, String enddate);

	List<Export_ClientMergerFile> SelfFundedExport(String startdate, String enddate);

	List<Export_ClientMergerFile> ClientCpdEleExport(String startdate, String enddate);

 

	List<TrackingModel> fetchCount(HttpSession s);
 
 
}
