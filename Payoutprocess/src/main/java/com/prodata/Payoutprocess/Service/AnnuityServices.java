package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.Companyinitiated.Annuity_EPM_FileExport;
import com.prodata.Payoutprocess.model.AnnuityFile;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;

public interface AnnuityServices {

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



	List annuityEPMFile(String startdate, String enddate);

	int uplAnnuityCallDetails();

}
