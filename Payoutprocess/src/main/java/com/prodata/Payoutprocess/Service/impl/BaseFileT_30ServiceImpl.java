package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_30Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT30;
import com.prodata.Payoutprocess.repo.BaseFileT_30Repo;

@Service
public class BaseFileT_30ServiceImpl implements BaseFileT_30Service {

	@Autowired
	BaseFileT_30Repo basefilerepo;

	@Override
	public List<BaseFileStatus> baseFileStatusT30() {
		return basefilerepo.baseFileStatusT30();
	}

	@Override
	public List<BaseFileStatus> countOfT30() {
		return basefilerepo.countOfT30();
	}

	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {
		return basefilerepo.getLatestCountDataEntry(empId, currentdate);
	}

	@Override
	public int updateUserPartial(String empId) {
		return basefilerepo.updateUserPartial(empId);
	}

	@Override
	public BaseFileT30 getappDetailsDataEntry(String empId) {
		return basefilerepo.getappDetailsDataEntry(empId);
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return basefilerepo.getLatestCountPartial(empId, currentdate);
	}

	@Override
	public BaseFileT30 getappDetailsPartial(String empId) {
		return basefilerepo.getappDetailsPartial(empId);
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		return basefilerepo.getLatestCountNtbc(empId, currentdate);
	}

	@Override
	public int updateUserNtbc(String empId) {
		return basefilerepo.updateUserNtbc(empId);
	}

	@Override
	public BaseFileT30 getappDetailsNtbc(String empId) {
		return basefilerepo.getappDetailsNtbc(empId);
	}

	@Override
	public BaseFileT30 gett30Discrepancy(String empId) {
		return basefilerepo.gett30Discrepancy(empId);
	}

	@Override
	public BaseFileT30 searchpolicyPartialOk(String policyData) {
		return basefilerepo.searchpolicyPartialOk(policyData);
	}

	@Override
	public BaseFileT30 searchpolicyNeedToBeCheck(String policyData) {
		return basefilerepo.searchpolicyNeedToBeCheck(policyData);
	}

	@Override
	public BaseFileT30 searchpolicyDataEntry(String policyData) {
		return basefilerepo.searchpolicyDataEntry(policyData);
	}

	@Override
	public BaseFileT30 searchpolicyDiscrepancy(String policyData) {
		return basefilerepo.searchpolicyDiscrepancy(policyData);
	}

	@Override
	public BaseFileT30 getOneRsDetails(String vaccNo) {
		return basefilerepo.getOneRsDetails(vaccNo);
	}

	@Override
	public BaseFileT30 oneRsNotDone(BaseFileT30 coinitiated, String policyno) {
		return basefilerepo.insertOneRsNotDone(coinitiated, policyno);
		}

	@Override
	public boolean insertpartialok(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertpartialok(coinitiated, policyno, isOneRupeeNotDone);
	}


	@Override
	public boolean insertneedtobecheck(BaseFileT30 coinitiated, String policyno) {
		return basefilerepo.insertneedtobecheck(coinitiated, policyno);
	}
	

	@Override
	public boolean insertDataEntry(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertDataEntry(coinitiated, policyno , isOneRupeeNotDone);
		}


	@Override
	public boolean insertdiscrepancy(BaseFileT30 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertdiscrepancy(coinitiated, policyno , isOneRupeeNotDone);
		}

}
