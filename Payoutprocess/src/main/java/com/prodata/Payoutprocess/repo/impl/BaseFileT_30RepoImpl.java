package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BaseFile;
import com.prodata.Payoutprocess.model.BaseFileStatus;
import com.prodata.Payoutprocess.repo.BaseFileT_30Repo;

@Service
public class BaseFileT_30RepoImpl implements BaseFileT_30Repo {

	@Override
	public List<BaseFileStatus> baseFileStatusT30() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaseFileStatus> countOfT30() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getLatestCountDataEntry(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateUserPartial(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getLatestCountPartial(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFile getappDetailsDataEntry(String empId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile getappDetailsPartial(String empId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile getappDetailsNtbc(String empId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int updateUserNtbc(String empId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getLatestCountNtbc(String empId, String currentdate) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BaseFile searchpolicyPartialOk(String policyData) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile searchpolicyNeedToBeCheck(String policyData) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile searchpolicyDataEntry(String policyData) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile searchpolicyDiscrepancy(String policyData) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BaseFile getOneRsDetails(String vaccNo) {
		// TODO Auto-generated method stub
		return null;
	}

}
