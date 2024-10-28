package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_01Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileT_01Repo;

@Service
public class BaseFileT_01ServiceImpl implements BaseFileT_01Service {

	@Autowired
	BaseFileT_01Repo basefilerepo;

	@Override
	public List<String> discripancytag() {
		return basefilerepo.discripancytag();
	}

	@Override
	public boolean insertpartialok(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertpartialok(coinitiated, policyno, isOneRupeeNotDone);
	}

	@Override
	public boolean insertneedtobecheck(BaseFile coinitiated, String policyno) {
		return basefilerepo.insertneedtobecheck(coinitiated, policyno);
	}
	
//	@Override
//	public boolean insertDataEntry(BaseFile coinitiated, String policyno, String Vaccountnumber, String ifsccode) {
//		return basefilerepo.insertDataEntry(coinitiated, policyno, Vaccountnumber,ifsccode);
//	}


	@Override
	public boolean insertDataEntry(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertDataEntry(coinitiated, policyno,isOneRupeeNotDone );
		}

	@Override
	public boolean insertdiscrepancyT01(BaseFile coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertdiscrepancyT01(coinitiated, policyno,isOneRupeeNotDone );
		}
	
	@Override
	public int getLatestCountPartial() {
		return basefilerepo.getLatestCountPartial();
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
	public int getLatestCountNtbc() {
		return basefilerepo.getLatestCountNtbc();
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
	public BaseFile searchpolicyDataEntry(String policyData) {
		return basefilerepo.searchpolicyDataEntry(policyData);
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {
		return basefilerepo.searchpolicyNeedToBeCheck(policyData);
	}

	@Override
	public List<BaseFileStatus> baseFileStatusT01() {
		return basefilerepo.baseFileStatusT01();
	}

	@Override
	public List<BaseFileStatus> countOfT01() {
		return basefilerepo.countOfT01();
	}

	@Override
	public int getLatestDataEntryCount(String empId, String currentdate) {
		return basefilerepo.getLatestCountDataEntry();
	}

	@Override
	public int updateDataEntry(String empId) {
		
		return basefilerepo.updateDataEntry(empId);
	}

	@Override
	public BaseFile getappDetailsDataEntry(String empId) {

		return basefilerepo.getappDetailsDataEntry(empId);
	}

	@Override
	public int updateUserdiscrepany(String empId) {
		
		return basefilerepo.updateUserdiscrepany(empId);
	}

	@Override
	public BaseFile getappDetailsDiscrepancy(String empId) {

		return basefilerepo.getappDetailsDiscrepancy(empId);
	}

	@Override
	public int getLatestCountDataEntry(String userName, String currentdate) {
		return basefilerepo.getLatestCountDataEntry();
		}

	@Override
	public BaseFile oneRsNotDone(BaseFile coinitiated, String policyno) {
		return basefilerepo.insertOneRsNotDone(coinitiated, policyno);
		}

	@Override
	public int getLatestCountDiscrepancy() {
		return basefilerepo.getLatestCountDiscrepancy();
		}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {
		return basefilerepo.searchpolicyDiscrepancy(policyData);
			}



}
