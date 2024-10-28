package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT90;

public interface BaseFileT_90Service {

	List<BaseFileStatus> baseFileStatusT90();

	List<BaseFileStatus> countOfT90();

	int getLatestCountDataEntryT90(String userName, String currentdate);

	int updateUserPartial(String empId);

	BaseFileT90 getappDetailsDataEntryT90(String empid);

	int getLatestCountPartial(String userName, String currentdate);

	BaseFileT90 getappDetailsPartial(String empid);

	int getLatestCountNtbc(String userName, String currentdate);

	int updateUserNtbc(String empId);

	BaseFileT90 getappDetailsNtbc(String empid);

	BaseFileT90 getT90Discrepancy(String empid);

	BaseFileT90 searchpolicyPartialOk(String policyData);

	BaseFileT90 searchpolicyNeedToBeCheck(String policyData);

	BaseFileT90 searchpolicyDataEntry(String policyData);

	BaseFileT90 searchpolicyDiscrepancy(String policyData);

	BaseFileT90 getOneRsDetails(String vaccNo);

	BaseFileT90 oneRsNotDone(BaseFileT90 coinitiated, String policyno);

	boolean insertpartialok(BaseFileT90 coinitiated, String policyno, boolean b);

	boolean insertneedtobecheck(BaseFileT90 coinitiated, String policyno);

	boolean insertDataEntry(BaseFileT90 coinitiated, String policyno, boolean b);

	boolean insertdiscrepancy(BaseFileT90 coinitiated, String policyno, boolean b);

	 

 
}
