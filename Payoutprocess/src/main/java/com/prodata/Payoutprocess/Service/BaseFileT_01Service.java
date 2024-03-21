package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_01Service {

	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);
	
	boolean insertDataEntry(BaseFile coinitiated, String policyno, String Vaccountnumber, String ifsccode );

	int getLatestCountPartial(String empId, String currentdate);
	
	//DateEntry
	int getLatestDataEntryCount(String empId, String currentdate);
	//==============

	BaseFile getappDetailsPartial(String empId);
	
	BaseFile getappDetailsDataEntry(String empId);

	int updateUserPartial(String empId);

	int getLatestCountNtbc(String empId, String currentdate);
	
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
}
