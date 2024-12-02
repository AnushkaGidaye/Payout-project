package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT90;

public interface BaseFileT_90Repo {

	List<BaseFileStatus> baseFileStatusT90();

	List<BaseFileStatus> countOfT90();

	int getLatestCountDataEntryT90(String empId, String currentdate);

	int updateUserPartial(String empId);

	BaseFileT90 getappDetailsDataEntryT90(String empid);

	BaseFileT90 getappDetailsPartial(String empid);

	int getLatestCountNtbc(String empId, String currentdate);

	int updateUserNtbc(String empId);

	BaseFileT90 getappDetailsNtbc(String empid);

	BaseFileT90 getT90Discrepancy(String empid);

	BaseFileT90 searchpolicyPartialOk(String policyData);

	BaseFileT90 searchpolicyNeedToBeCheck(String policyData);

	BaseFileT90 searchpolicyDataEntry(String policyData);

	BaseFileT90 searchpolicyDiscrepancy(String policyData);

	BaseFileT90 getOneRsDetails(String vaccNo);

	boolean insertpartialok(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFileT90 coinitiated, String policyno);

	boolean insertDataEntry(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertdiscrepancy(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone);

	BaseFileT90 oneRsNotDone(BaseFileT90 coinitiated, String policyno);

 
}
