package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.impl.Annuity_EPM_FileExport;
import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;

@Service
public interface AnnuityRepo {

	List<String> fetchFileName();

	public boolean exeQuery();

	List<Export_AnnuityFile> annuityFile(String startdate, String enddate);

	int getLatestCountPartial(String empId, String currentdate);

	AnnuityFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);

	List<String> discripancytag();

	int getLatestCountNTBC(String empId, String currentdate);

	AnnuityFile getappDetailsNTBC(String empId);

	int updateUserNTBC(String empId);

	boolean insertpartialok(AnnuityFile annuity, String policyno);

	boolean insertneedtobecheck(AnnuityFile annuity, String policyno);

	public AnnuityFile searchpolicyPartialOk(String policyData);

	public AnnuityFile searchpolicyNeedToBeCheck(String policyData);
	
	List<AnnuityFile> marqueCount();

	boolean uploadDisbursalSpool(String string);
	
	boolean uploadAnnuityCallDetails(String string);

	

	List<Export_AnnuityFile> annuityEPMFile(String startdate, String enddate);

	List<Export_AnnuityFile> annuityMISFile(String startdate, String enddate);

}
