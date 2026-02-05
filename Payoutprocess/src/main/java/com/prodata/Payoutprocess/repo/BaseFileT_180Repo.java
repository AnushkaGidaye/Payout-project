package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;

@Service
public interface BaseFileT_180Repo {

	public boolean exequeryemp();

	public boolean exeQueryEmpT_04();

	public boolean exeQueryEmpT_01();

	public boolean onerscanso();

	public boolean exequerypayout();
	

	public boolean exepayinfile();


	public boolean exepayoutfile();
	
	public boolean exepayinfileT30();

   public boolean exepayoutfileT30();
	

	
	public boolean exepayinfileT04();

	
	public boolean exepayoutfileT04();


	public boolean exepayinfileT01();

    public boolean exepayoutfileT01();
	



	

	
	List<String> discripancytag();

	boolean insertpartialok(BaseFile coinitiated, String policyno);

	boolean insertneedtobecheck(BaseFile coinitiated, String policyno);

	int getLatestCountPartial(String empId, String currentdate);

	BaseFile getappDetailsPartial(String empId);

	int updateUserPartial(String empId);

	int getLatestCountNtbc(String empId, String currentdate);

	BaseFile getappDetailsNtbc(String userName);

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

	public int getLatestCountDataEntry(String empId, String currentdate);

	public int updateDataEntry(String empId);

	public BaseFile getappDetailsDataEntry(String empId);

	public BaseFile searchpolicyDataEntry(String policyData);

	public boolean insertDataEntry(BaseFile coinitiated, String policyno);

	boolean exequeryAnnuityEpm();

	public BaseFile insertoneRsNotDoneT180(BaseFile coinitiated, String policyno);
 
	public boolean exeQueryEmpT_03();

	public boolean exeQueryEmpT_90();

}
