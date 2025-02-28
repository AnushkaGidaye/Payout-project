package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_04Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileT_04Repo;

@Service
public class BaseFileT_04ServiceImpl implements BaseFileT_04Service {

	@Autowired
	BaseFileT_04Repo basefilerepo;

	@Override
	public List<String> discripancytag() {
		return basefilerepo.discripancytag();
	}

	// ------------------------------------------------------------------------------------------------------------------------

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertpartialok(coinitiated, policyno, isOneRupeeNotDone);
	}

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {
		return basefilerepo.insertneedtobecheck(coinitiated, policyno);
	}
	
	@Override
	public BaseFile oneRsNotDone(BaseFile coinitiated, String policyno) {
		return basefilerepo.insertOneRsNotDone(coinitiated, policyno);
	}

	// ------------------------------------------------------------------------------------------------------------------------

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return basefilerepo.getLatestCountPartial(empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {
		return basefilerepo.getappDetailsPartial(empId);
	}

	@Override
	public int updateUserPartial(String empId) {
		return basefilerepo.updateUserPartial(empId);
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		return basefilerepo.getLatestCountNtbc(empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {
		return basefilerepo.getappDetailsNtbc(empId);
	}

	@Override
	public int updateUserNtbc(String empId) {
		return basefilerepo.updateUserNtbc(empId);
	}

	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {
		return basefilerepo.searchpolicyPartialOk(policyData);
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {
		return basefilerepo.searchpolicyNeedToBeCheck(policyData);
	}

	@Override
	public List<BaseFileStatus> baseFileStatusT04() {
		return basefilerepo.baseFileStatusT04();
	}

	@Override
	public List<BaseFileStatus> countOfT04() {
		return basefilerepo.countOfT04();
	}

	 
	@Override
	public BaseFile gett4Discrepancy(String empId) {
		return basefilerepo.gett4Discrepancy(empId);
	}

	@Override
	public int getLatestCountDiscrepancy() {
		return basefilerepo.getLatestCountDiscrepancy();
	}

	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {
		return basefilerepo.getLatestCountDataEntry(empId, currentdate);
		}

	@Override
	public BaseFile getappDetailsDataEntry(String empId) {
		return basefilerepo.getappDetailsDataEntry(empId);
	}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {
		return basefilerepo.searchpolicyDiscrepancy(policyData);
	}

	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {
		return basefilerepo.searchpolicyDataEntry(policyData);
		}

	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertDataEntry(coinitiated, policyno , isOneRupeeNotDone);
		}

	@Override
	public boolean insertdiscrepancy(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertdiscrepancy(coinitiated, policyno , isOneRupeeNotDone);
		}

	@Override
	public BaseFile getOneRsDetails(String vaccNo) {
		return basefilerepo.getOneRsDetails(vaccNo);
		}

	@Override
	public int getLatestCountDataEntryT90(String userName, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFile getappDetailsDataEntryT90(String empid) {
		// TODO Auto-generated method stub
		return null;
	}
	 

	// ------------------------------------------------------------------------------------------------------------------------

}
