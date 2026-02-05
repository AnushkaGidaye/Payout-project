package com.prodata.Payoutprocess.Service;

import java.util.List;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

public interface BaseFileT_180Service {

	public boolean exequeryemp();

	public boolean exeQueryEmpT_04();

	public boolean exeQueryEmpT_01();

	public boolean onerscanso();

	public boolean exeOneRsUploadQuery();

	public boolean exequerypayout(String DateT01);

	public boolean exepayoutfile();

	public boolean exepayinfile();
	
	public boolean exepayoutfileT30();

	public boolean exepayoutfileT01();
	
	public boolean exepayinfileT30();

	public boolean exepayinfileT01();
	
	public boolean exepayoutfileT04();

	public boolean exepayinfileT04();

	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);

	int getLatestCountPartial(String userName, String currentdate);

	BaseFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);

	int getLatestCountNtbc(String empId, String currentdate);

	BaseFile getappDetailsNtbc(String empId);

	int updateUserNtbc(String empId);

	public BaseFile searchpolicyPartialOk(String policyData);

	public BaseFile searchpolicyNeedToBeCheck(String policyData);

	public BaseFile searchPolicyDiscrepancy(String policyData);

	public List<BaseFileStatus> baseFileStatus();

	public List<BaseFileStatus> countOfT180();

	int getLatestCountDiscrepancy(String userName, String currentdate);

	BaseFile getappDetailsDiscrepancy(String empId);

	int updateUserDiscrepancy(String empId);

	boolean insertdiscrepancyCase(BaseFile coinitiated, String policyno);

	public int getLatestCountDataEntry(String userName, String currentdate);

	public int updateDataEntry(String userName);

	public BaseFile getappDetailsDataEntry(String empid);

	public BaseFile searchpolicyDataEntry(String policyData);

	public boolean insertDataEntry(BaseFile coinitiated, String policyno);

	public boolean exequeryAnnuityEpm();

	public BaseFile oneRsNotDoneT180(BaseFile coinitiated, String policyno);

	public boolean exeQueryEmpT_3();

	public boolean exeQueryEmpT_90();
 }
