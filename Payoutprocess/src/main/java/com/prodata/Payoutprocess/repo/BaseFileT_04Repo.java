package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_04Repo {

	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);

	int getLatestCountPartial(String empId, String currentdate);

	BaseFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);

	int getLatestCountNtbc(String empId, String currentdate);

	BaseFile getappDetailsNtbc(String empId);

	int updateUserNtbc(String empId);

	public BaseFile searchpolicyPartialOk(String policyData);

	public BaseFile searchpolicyNeedToBeCheck(String policyData);

	public List<BaseFileStatus> baseFileStatusT04();

	public List<BaseFileStatus> countOfT04();
	
	public BaseFile insertOneRsNotDone(BaseFile coinitiated, String policyno);

	BaseFile gett4Discrepancy(String empId);

	int getLatestCountDiscrepancy();

 
	int getLatestCountDataEntry(String empId, String currentdate);

	BaseFile getappDetailsDataEntry(String empId);

	BaseFile searchpolicyDiscrepancy(String policyData);

	BaseFile searchpolicyDataEntry(String policyData);

	boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertdiscrepancy(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	BaseFile getOneRsDetails(String vaccNo);
	
	
}
