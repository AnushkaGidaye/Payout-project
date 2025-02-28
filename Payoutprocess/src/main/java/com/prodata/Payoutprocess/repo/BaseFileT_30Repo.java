package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT30;

public interface BaseFileT_30Repo {
 
	List<BaseFileStatus> baseFileStatusT30();

	List<BaseFileStatus> countOfT30();

	int getLatestCountDataEntry(String empId, String currentdate);

	int updateUserPartial(String empId);

	int getLatestCountPartial(String empId, String currentdate);

	BaseFileT30 getappDetailsDataEntry(String empId);

	BaseFileT30 getappDetailsPartial(String empId);

	BaseFileT30 getappDetailsNtbc(String empId);

	int updateUserNtbc(String empId);

	int getLatestCountNtbc(String empId, String currentdate);

	BaseFileT30 searchpolicyPartialOk(String policyData);

	BaseFileT30 searchpolicyNeedToBeCheck(String policyData);

	BaseFileT30 searchpolicyDataEntry(String policyData);

	BaseFileT30 searchpolicyDiscrepancy(String policyData);

	BaseFileT30 getOneRsDetails(String vaccNo);

	BaseFileT30 gett30Discrepancy(String empId);

	boolean insertpartialok(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFileT30 coinitiated, String policyno);

	boolean insertDataEntry(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertdiscrepancy(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

	BaseFileT30 insertOneRsNotDone(BaseFileT30 coinitiated, String policyno);

}
