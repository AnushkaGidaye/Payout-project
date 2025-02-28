package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Export_RegisterFile;
@Service
public interface RegisterRepo {

	List<String> fetchFileName();

	List<String> fetchuploadName();

	boolean uplRegisterBasefile(String string);

	boolean uplEpmCallLogFile(String string);

	boolean uplSamplingStatusConso(String string);

	boolean uplRegisterTOF(String string);

	boolean exeQuery();

	List<String> fetchdownloadlistName();

	List<Export_RegisterFile> RegisterMasterExportOKCase(String startdate, String enddate);

	boolean uplRegisterMIS(String string);

 
}
