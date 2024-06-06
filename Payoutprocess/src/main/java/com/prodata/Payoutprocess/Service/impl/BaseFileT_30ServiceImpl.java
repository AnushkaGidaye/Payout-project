package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileT_30Service;
import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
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
	public BaseFile getappDetailsDataEntry(String empId) {
		return basefilerepo.getappDetailsDataEntry(empId);
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		return basefilerepo.getLatestCountPartial(empId, currentdate);
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {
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
	public BaseFile getappDetailsNtbc(String empId) {
		return basefilerepo.getappDetailsNtbc(empId);
	}

	@Override
	public BaseFile gett30Discrepancy(String empId) {
		return basefilerepo.getappDetailsNtbc(empId);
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
	public BaseFile searchpolicyDataEntry(String policyData) {
		return basefilerepo.searchpolicyDataEntry(policyData);
	}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {
		return basefilerepo.searchpolicyDiscrepancy(policyData);
	}

	@Override
	public BaseFile getOneRsDetails(String vaccNo) {
		return basefilerepo.getOneRsDetails(vaccNo);
	}

}
