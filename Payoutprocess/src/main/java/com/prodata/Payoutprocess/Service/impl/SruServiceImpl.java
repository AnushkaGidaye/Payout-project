package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SruService;
import com.prodata.Payoutprocess.model.FreelookModel;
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
	public List<String> paymentmode() {
		return assignmentbasedrepo.paymentmode();
	}

	@Override
	public boolean insertSruData(SruModel assignment, String policyno) {
		return assignmentbasedrepo.insertSruData(assignment, policyno);
	}

	@Override
	public boolean insertSruDataSplit(SruModel assignment, String policyno, String callId, HttpSession s) {
		return assignmentbasedrepo.insertSruDataSplit(assignment, policyno, callId, s);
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
	public List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id, String split) {
		return assignmentbasedrepo.fetchSruPolicy(policyNo, s, callId, Id, split);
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
	public int otherPoolCount(HttpSession s) {
		return assignmentbasedrepo.otherPoolCount(s);
	}

	@Override
	public List<SruModel> otherPoolList(HttpSession s) {
		return assignmentbasedrepo.otherPoolList(s);
	}

	@Override
	public List<SruModel> searchOthers(HttpSession s, String policyno) {
		return assignmentbasedrepo.searchOthers(s, policyno);
	}

	@Override
	public boolean insertOtherData(SruModel assignment, String policyno) {
		return assignmentbasedrepo.insertOtherData(assignment, policyno);
	}

	@Override
	public String insertSplitPayment(SruModel assignment, HttpSession s) {
		return assignmentbasedrepo.insertSplitPayment(assignment, s);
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
	public int SruWebEftResolveCount(HttpSession s) {
		return assignmentbasedrepo.sruWebEftResolveCount(s);
	}

	@Override
	public List<SruModel> sruWebEftResolveList(HttpSession s) {
		return assignmentbasedrepo.sruWebEftResolveList(s);
	}

}
