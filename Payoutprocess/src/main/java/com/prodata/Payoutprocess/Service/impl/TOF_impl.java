package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.TOF_services;
import com.prodata.Payoutprocess.model.SourceTargetDetails;
import com.prodata.Payoutprocess.model.Tof_model;
import com.prodata.Payoutprocess.repo.TOF_repo;

@Service
public class TOF_impl implements TOF_services{

	@Autowired
	TOF_repo tofrepo;

	@Override
	public int tofcasecount() {
		return tofrepo.tofcasecount();
	}

	@Override
	public List<Tof_model> tofcaselist() {
		return tofrepo.tofcaselist();
	}

	@Override
	public List<Tof_model> serach(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serach(policyno, callid, subtype, nameRemark);
	}

	@Override
	public List<Tof_model> display(String policyno, String callid, String nameRemark, String username) {
		return tofrepo.display(policyno, callid, nameRemark, username);
	}

	@Override
	public List<String> stateheadname() {
		return tofrepo.stateheadname();
	}

	@Override
	public List<String> tofsubtypelist() {
		return tofrepo.tofsubtypelist();

	}

	@Override
	public int getCncCount() {
		return tofrepo.getCncCount();
	}

	@Override
	public int getTioReportCount() {
		return tofrepo.getTioReportCount();
	}

	@Override
	public int getBoCount() {
		return tofrepo.getBoCount();
	}

	@Override
	public int getNastieCount() {
		return tofrepo.getNastieCount();
	}

	@Override
	public List<String> approver1List() {
		return tofrepo.approver1List();
	}

	@Override
	public List<Tof_model> getDip(String callid) {
		return tofrepo.getDip(callid);
	}

	@Override
	public List<String> approver2List() {
		return tofrepo.approver2List();
	}

	@Override
	public List<String> dnpapproverList() {
		return tofrepo.dnpapproverList();

	}

	@Override
	public boolean insertTofData(Tof_model tofmodel, SourceTargetDetails sourcedetails, String policyno, String callid, String status, HttpSession s) {
		return tofrepo.insertTofData(tofmodel,sourcedetails, policyno, callid, status, s);
	}

	@Override
	public List<Tof_model> getNamecheck(String policyno) {
		return tofrepo.getNamecheck(policyno);
	}

	@Override
	public int insertApproverChecking(String approval1, String stateheadapproval, String approval2, String dnpapproval1, String approvaldiscreason,
			String username, String date, String policyno, String callid) {
		return tofrepo.insertApproverChecking(approval1, stateheadapproval, approval2, dnpapproval1, approvaldiscreason, username, date, policyno, callid);
	}

	@Override
	public List<Tof_model> tofapprovalcaselist() {
		return tofrepo.tofapprovalcaselist();

	}

	@Override
	public int tofapprovalcasecount() {
		return tofrepo.tofapprovalcasecount();
	}

	@Override
	public List<Tof_model> serachapprover(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serachapprover(policyno, callid, subtype, nameRemark);
	}

	@Override
	public List<Tof_model> getapp(String callid) {
		return tofrepo.getapp(callid);

	}

	@Override
	public int insertremarkdata(String discremark) {
		return tofrepo.insertremarkdata(discremark);
	}

	@Override
	public List<String> discremark() {
		return tofrepo.discremark();
	}

	@Override
	public List<Tof_model> toffilescount() {
		return tofrepo.toffilescount();
	}

	@Override
	public int deleteremarkdata(String dltdiscrepancymark) {
		return tofrepo.deleteremarkdata(dltdiscrepancymark);
	}

	@Override
	public List<String> toffilename() {
		return tofrepo.toffilename();
	}

	@Override
	public boolean reupload() {
		return tofrepo.tofreupload();
	}

	@Override
	public int getTargetBoCount() {
		return tofrepo.getTargetBoCount();
	}

	@Override
	public int getLppsCount() {
		return tofrepo.getLppsCount();

	}

	@Override
	public List<Tof_model> tofdisccaselist() {
		return tofrepo.tofdisccaselist();
	}

	@Override
	public int tofdisccasecount() {
		return tofrepo.tofdisccasecount();
	}

	@Override
	public List<Tof_model> serachdisc(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serachdisc(policyno, callid, subtype, nameRemark);
	}

	@Override
	public List<String> getGlcode() {
		return tofrepo.getGlcode();
	}

	@Override
	public int tofmanagerqueuecasecount() {
		return tofrepo.tofmanagerqueuecasecount();
	}

	@Override
	public List<Tof_model> tofmanagerqueuelist() {
		return tofrepo.tofmanagerqueuelist();

	}

	@Override
	public List<Tof_model> serachmanagerqueue(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serachmanagerqueue(policyno, callid, subtype, nameRemark);

	}

	@Override
	public int tofassigneecasecount() {
		return tofrepo.tofassigneecasecount();

		}

	@Override
	public List<Tof_model> tofassignee() {
		return tofrepo.tofassignee();

		}

	@Override
	public List<Tof_model> serachassignee(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serachassignee(policyno, callid, subtype, nameRemark);

		}

	@Override
	public int tofmwpacasecount() {
		return tofrepo.tofmwpacasecount();

		}

	@Override
	public List<Tof_model> tofmwpa() {
		return tofrepo.tofmwpa();

		}

	@Override
	public int tofscwfcasecount() {
		return tofrepo.tofscwfcasecount();

		}

	@Override
	public List<Tof_model> tofscwf() {
		return tofrepo.tofscwf();

		}

	@Override
	public List<Tof_model> serachmwpa(String policyno, String callid, String subtype, String nameRemark) {
		return tofrepo.serachmwpa(policyno, callid, subtype, nameRemark);

		}

	@Override
	public String updateuser(String policyno, String callid, String nameRemark, String username) {
		return tofrepo.updateuser(policyno, callid, nameRemark ,username);

		}

	@Override
	public String gettofuser(String policyno, String callid, String nameRemark, String username) {
		return tofrepo.gettofuser(policyno, callid, nameRemark ,username);
		
	}

	@Override
	public Object updatequery() {
		return tofrepo.updatequery();
		
	}

	


	
	

}
