package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SruService;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SruRepo;

@Service
public class SruServiceImpl implements SruService {

	@Autowired
	SruRepo assignmentbasedrepo;

	@Override
	public List<String> fetchdiscripancytag() {
		return assignmentbasedrepo.fetchdiscripancytag();
	}

	@Override
	public boolean insertSruData(SruModel assignment, String policyno) {
		return assignmentbasedrepo.insertSruData(assignment, policyno);
	}

	@Override
	public boolean insertNameChecking(SruModel assignment, String policyno) {
		return assignmentbasedrepo.insertNameChecking(assignment, policyno);
	}

	@Override
	public int sruCount(HttpSession s) {
		return assignmentbasedrepo.sruCount(s);
	}

	@Override
	public int sruNameCheckingCount(HttpSession s) {
		return assignmentbasedrepo.sruNameCheckingCount(s);
	}

	@Override
	public List<SruModel> SruCaseList(HttpSession s) {
		return assignmentbasedrepo.SruCaseList(s);
	}

	@Override
	public List<SruModel> SruNameChecking(HttpSession s) {
		return assignmentbasedrepo.SruNameChecking(s);
	}

	@Override
	public List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id) {
		return assignmentbasedrepo.fetchSruPolicy(policyNo, s, callId, Id);
	}

	@Override
	public List<SruModel> fetchNameChecking(String policyNo, HttpSession s, String callId, String split) {
		return assignmentbasedrepo.fetchNameChecking(policyNo, s, callId, split);
	}

	@Override
	public List<SruModel> searchSruCase(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchSruCase(s, policyno);
	}

	@Override
	public List<SruModel> searchNameChecking(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchNameChecking(s, policyno);
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return assignmentbasedrepo.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return assignmentbasedrepo.loginusername(user, s);
	}

	@Override
	public boolean allocationsrucase(String employee, String allocationemployee, int noofcase) {
		return assignmentbasedrepo.allocationsrucase(employee, allocationemployee, noofcase);
	}

	@Override
	public int stopPayemntCount(HttpSession s) {
		return assignmentbasedrepo.stopPayemntCount(s);
	}

	@Override
	public List<SruModel> stopPaymentList(HttpSession s) {
		return assignmentbasedrepo.stopPaymentList(s);
	}

	@Override
	public int unclaimCount(HttpSession s) {
		return assignmentbasedrepo.unclaimCount(s);
	}

	@Override
	public List<SruModel> unclaimList(HttpSession s) {
		return assignmentbasedrepo.unclaimList(s);
	}

	@Override
	public int discrepancyCount(HttpSession s) {
		return assignmentbasedrepo.discrepancyCount(s);
	}

	@Override
	public List<SruModel> discrepancyList(HttpSession s) {
		return assignmentbasedrepo.discrepancyList(s);
	}

	@Override
	public List<SruModel> searchDiscrepancy(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchDiscrepancy(s, policyno);
	}

	@Override
	public List<SruModel> searchStopPayment(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchStopPayment(s, policyno);
	}

	@Override
	public List<SruModel> searchUnclaim(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchUnclaim(s, policyno);
	}

	@Override
	public boolean insertSplitPayment(SruModel assignment) {
		return assignmentbasedrepo.insertSplitPayment(assignment);
	}

	@Override
	public boolean insertStopUnclaim(SruModel assignment, String policyno) {
		return assignmentbasedrepo.insertStopUnclaim(assignment, policyno);
	}

}
