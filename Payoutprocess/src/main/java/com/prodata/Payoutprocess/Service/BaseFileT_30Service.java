package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT30;

public interface BaseFileT_30Service {

	List<BaseFileStatus> baseFileStatusT30();

	List<BaseFileStatus> countOfT30();

	int getLatestCountDataEntry(String userName, String currentdate);

	int updateUserPartial(String empId);

	BaseFileT30 getappDetailsDataEntry(String empid);

	int getLatestCountPartial(String userName, String currentdate);

	BaseFileT30 getappDetailsPartial(String empid);

	int getLatestCountNtbc(String userName, String currentdate);

	int updateUserNtbc(String empId);

	BaseFileT30 getappDetailsNtbc(String empid);

	BaseFileT30 searchpolicyPartialOk(String policyData);

	BaseFileT30 searchpolicyNeedToBeCheck(String policyData);

	BaseFileT30 searchpolicyDataEntry(String policyData);

	BaseFileT30 searchpolicyDiscrepancy(String policyData);

	BaseFileT30 getOneRsDetails(String vaccNo);

	BaseFileT30 gett30Discrepancy(String empid);

	public BaseFileT30 oneRsNotDone(BaseFileT30 coinitiated, String policyno);

	boolean insertpartialok(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertneedtobecheck(BaseFileT30 coinitiated, String policyno);

	boolean insertDataEntry(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

	boolean insertdiscrepancy(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone);

}
