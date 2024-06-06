package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_30Service {

	List<BaseFileStatus> baseFileStatusT30();

	List<BaseFileStatus> countOfT30();

	int getLatestCountDataEntry(String userName, String currentdate);

	int updateUserPartial(String empId);

	BaseFile getappDetailsDataEntry(String empid);

	int getLatestCountPartial(String userName, String currentdate);

	BaseFile getappDetailsPartial(String empid);

	int getLatestCountNtbc(String userName, String currentdate);

	int updateUserNtbc(String empId);

	BaseFile getappDetailsNtbc(String empid);

	BaseFile searchpolicyPartialOk(String policyData);

	BaseFile searchpolicyNeedToBeCheck(String policyData);

	BaseFile searchpolicyDataEntry(String policyData);

	BaseFile searchpolicyDiscrepancy(String policyData);

	BaseFile getOneRsDetails(String vaccNo);

	BaseFile gett30Discrepancy(String empid);

}
