package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_90Service;
 import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.model.BaseFileT90;
import com.prodata.Payoutprocess.repo.BaseFileT_90Repo;

@Service
public class BaseFileT_90ServiceImpl implements BaseFileT_90Service {

	
	
	@Autowired
	BaseFileT_90Repo basefilerepo;

	
	@Override
	public List<BaseFileStatus> baseFileStatusT90() {
		return basefilerepo.baseFileStatusT90();
		}

	@Override
	public List<BaseFileStatus> countOfT90() {
		return basefilerepo.countOfT90();
		}

	@Override
	public int getLatestCountDataEntryT90(String empId, String currentdate) {
		return basefilerepo.getLatestCountDataEntryT90(empId, currentdate);
		}

	@Override
	public int updateUserPartial(String empId) {
		return basefilerepo.updateUserPartial(empId);
		}

	@Override
	public BaseFileT90 getappDetailsDataEntryT90(String empid) {
		return basefilerepo.getappDetailsDataEntryT90(empid);
		}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return basefilerepo.getLatestCountDataEntryT90(empId, currentdate);
		}

	@Override
	public BaseFileT90 getappDetailsPartial(String empid) {
		return basefilerepo.getappDetailsPartial(empid);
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
	public BaseFileT90 getappDetailsNtbc(String empid) {
		return basefilerepo.getappDetailsNtbc(empid);
		}

	@Override
	public BaseFileT90 getT90Discrepancy(String empid) {
		return basefilerepo.getT90Discrepancy(empid);
		}

	@Override
	public BaseFileT90 searchpolicyPartialOk(String policyData) {
		return basefilerepo.searchpolicyPartialOk(policyData);
		}

	@Override
	public BaseFileT90 searchpolicyNeedToBeCheck(String policyData) {
		return basefilerepo.searchpolicyNeedToBeCheck(policyData);
		}

	@Override
	public BaseFileT90 searchpolicyDataEntry(String policyData) {
		return basefilerepo.searchpolicyDataEntry(policyData);
		}

	@Override
	public BaseFileT90 searchpolicyDiscrepancy(String policyData) {
		return basefilerepo.searchpolicyDiscrepancy(policyData);
		}

	@Override
	public BaseFileT90 getOneRsDetails(String vaccNo) {
		return basefilerepo.getOneRsDetails(vaccNo);
		}

	@Override
	public BaseFileT90 oneRsNotDone(BaseFileT90 coinitiated, String policyno) {
		return basefilerepo.oneRsNotDone(coinitiated, policyno);
		}

	@Override
	public boolean insertpartialok(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertpartialok(coinitiated, policyno, isOneRupeeNotDone);
		}

	@Override
	public boolean insertneedtobecheck(BaseFileT90 coinitiated, String policyno) {
		return basefilerepo.insertneedtobecheck(coinitiated, policyno);
		}

	@Override
	public boolean insertDataEntry(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertDataEntry(coinitiated, policyno , isOneRupeeNotDone);
		}

	@Override
	public boolean insertdiscrepancy(BaseFileT90 coinitiated, String policyno, boolean isOneRupeeNotDone) {
		return basefilerepo.insertdiscrepancy(coinitiated, policyno , isOneRupeeNotDone);
		}

	
	
}
