package com.prodata.Payoutprocess.repo;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_30Repo {
 
	List<BaseFileStatus> baseFileStatusT30();

	List<BaseFileStatus> countOfT30();

	int getLatestCountDataEntry(String empId, String currentdate);

	int updateUserPartial(String empId);

	int getLatestCountPartial(String empId, String currentdate);

	BaseFile getappDetailsDataEntry(String empId);

	BaseFile getappDetailsPartial(String empId);

	BaseFile getappDetailsNtbc(String empId);

	int updateUserNtbc(String empId);

	int getLatestCountNtbc(String empId, String currentdate);

	BaseFile searchpolicyPartialOk(String policyData);

	BaseFile searchpolicyNeedToBeCheck(String policyData);

	BaseFile searchpolicyDataEntry(String policyData);

	BaseFile searchpolicyDiscrepancy(String policyData);

	BaseFile getOneRsDetails(String vaccNo);

}
