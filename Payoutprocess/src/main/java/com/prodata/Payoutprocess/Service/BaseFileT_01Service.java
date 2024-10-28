package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_01Service {

	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);
	
// comment by deepa beacuse created at line "56"	
//	boolean insertDataEntry(BaseFile coinitiated, String policyno, String Vaccountnumber, String ifsccode );

	int getLatestCountPartial();
	
	//DateEntry
	int getLatestDataEntryCount(String empId, String currentdate);
	//==============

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

	int updateUserdiscrepany(String empId);

	BaseFile getappDetailsDiscrepancy(String empid);

	int getLatestCountDataEntry(String userName, String currentdate);

	BaseFile oneRsNotDone(BaseFile coinitiated, String policyno);

	boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	int getLatestCountDiscrepancy();

	boolean insertdiscrepancyT01(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone);

	BaseFile searchpolicyDiscrepancy(String policyData);
}
