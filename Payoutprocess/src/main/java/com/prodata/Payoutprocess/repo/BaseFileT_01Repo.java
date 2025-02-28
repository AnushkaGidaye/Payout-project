package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_01Repo {

	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);
	
//	boolean insertDataEntry(BaseFile coinitiated, String policyno, String Vaccountnumber, String ifsccode);

	boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	int getLatestCountPartial();
	
	//================For T01 data entry============
	int getLatestCountDataEntry();
	//==========================================

	BaseFile getappDetailsPartial(String empId);
	
	BaseFile getappDetailsDataEntry(String empId);

	int updateUserPartial(String empId);

	int getLatestCountNtbc();
	
	int updateDataEntry(String empId);

	BaseFile getappDetailsNtbc(String empId);

	int updateUserNtbc(String empId);

	public BaseFile searchpolicyPartialOk(String policyData);
	
	public BaseFile searchpolicyDataEntry(String policyData);

	public BaseFile searchpolicyNeedToBeCheck(String policyData);

	public List<BaseFileStatus> baseFileStatusT01();

	public List<BaseFileStatus> countOfT01();

	BaseFile getappDetailsDiscrepancy(String empId);

	int updateUserdiscrepany(String empId);

	BaseFile insertOneRsNotDone(BaseFile coinitiated, String policyno);

	int getLatestCountDiscrepancy();

	boolean insertdiscrepancyT01(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	BaseFile searchpolicyDiscrepancy(String policyData);


}
