package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SurrenderService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service

public class SurrenderServiceImpl implements SurrenderService {
	@Autowired
	SurrenderRepo surrenderRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return surrenderRepo.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return surrenderRepo.loginusername(user, s);
	}

	@Override
	public int surrenderCount(HttpSession s) {
		return surrenderRepo.surrenderCount(s);

	}

	@Override
	public List<SurrenderModel> surrenderCaseList(HttpSession s) {
		return surrenderRepo.surrenderCaseList(s);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID) {
		return surrenderRepo.fetchSurrenderPolicy(policyNo, s, callID);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderDiscPolicy(String policyno, HttpSession s, String callID) {
		return surrenderRepo.fetchSurrenderDiscPolicy(policyno, s, callID);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderResolvedPolicy(String policyNo, HttpSession s, String callID) {
		return surrenderRepo.fetchSurrenderResolvedPolicy(policyNo, s, callID);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderResservedPolicy(String policyNo, HttpSession s, String callID) {
		return surrenderRepo.fetchSurrenderResservedPolicy(policyNo, s, callID);
	}

	@Override
	public List<String> fetchdiscripancytag() {
		return surrenderRepo.fetchdiscripancytag();
	}

	@Override
	public int surrenderDiscrpancyCount(HttpSession s) {
		return surrenderRepo.surrenderDiscrpancyCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s) {
		return surrenderRepo.surrenderDiscrpancyCaseList(s);
	}

	@Override
	public int surrenderAssigmentResolveCount(HttpSession s) {
		return surrenderRepo.surrenderAssigmentResolveCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderAssigmentResolveCaseList(HttpSession s) {
		return surrenderRepo.surrenderAssigmentResolveCaseList(s);
	}

	@Override
	public int SurrenderHoldCount(HttpSession s) {
		return surrenderRepo.SurrenderHoldCount(s);
	}

	@Override
	public List<SurrenderModel> SurrenderHoldList(HttpSession s) {
		return surrenderRepo.SurrenderHoldList(s);
	}

	@Override
	public List<SurrenderModel> searchHoldCase(HttpSession s, String policyno) {
		return surrenderRepo.searchHoldCase(s, policyno);
	}

	@Override
	public int surrenderOneRupeeCount(HttpSession s) {
		return surrenderRepo.surrenderOneRupeeCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderOneRupeeList(HttpSession s) {
		return surrenderRepo.surrenderOneRupeeList(s);
	}

	@Override
	public List<SurrenderModel> searchCase(HttpSession s, String policyno) {
		return surrenderRepo.searchCase(s, policyno);
	}

	@Override
	public List<SurrenderModel> searchDiscCase(HttpSession s, String policyno) {
		return surrenderRepo.searchDiscCase(s, policyno);
	}

	@Override
	public List<SurrenderModel> searchDiscRemark(HttpSession s, String surrenderdropdown) {
		return surrenderRepo.searchDiscRemark(s, surrenderdropdown);
	}

	@Override
	public List<SurrenderModel> searchAssignCase(HttpSession s, String policyno) {
		return surrenderRepo.searchAssignCase(s, policyno);
	}

	@Override
	public List<SurrenderModel> searchDCCase(HttpSession s, String policyno) {
		return surrenderRepo.searchDCCase(s, policyno);
	}

	@Override
	public List<SurrenderModel> searchMWPACase(HttpSession s, String policyno) {
		return surrenderRepo.searchMWPACase(s, policyno);
	}

	@Override
	public List<SurrenderModel> searchReprocessCase(HttpSession s, String policyno) {
		return surrenderRepo.searchReprocessCase(s, policyno);
	}

	@Override
	public int surrenderReservedPoolCount(HttpSession s) {
		return surrenderRepo.surrenderReservedPoolCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderReservedPoolCaseList(HttpSession s) {
		return surrenderRepo.surrenderReservedPoolCaseList(s);
	}

	@Override
	public int surrenderTOTReversalCount(HttpSession s) {
		return surrenderRepo.surrenderTOTReversalCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderReverseTOTCaseList(HttpSession s) {
		return surrenderRepo.surrenderReverseTOTCaseList(s);
	}

	@Override
	public List<SurrenderModel> fetchTOTReversePolicy(String policyNo, HttpSession s, String callID) {
		return surrenderRepo.fetchTOTReversePolicy(policyNo, s, callID);
	}

	@Override
	public List<SurrenderModel> searchoneCase(HttpSession s, String policyno) {
		return surrenderRepo.searchoneCase(policyno, s);
	}

	@Override
	public int surrenderMWAPCount(HttpSession s) {
		return surrenderRepo.surrenderMWAPCount(s);
	}

	@Override
	public List<SurrenderModel> surrenderMWPACaseList(HttpSession s) {
		return surrenderRepo.surrenderMWPACaseList(s);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyNo, HttpSession s, String callID) {
		return surrenderRepo.fetchSurrenderMWPAPolicy(policyNo, s, callID);
	}

	@Override
	public SurrenderModel getIFSC(String ifscCode) {
		return surrenderRepo.getIFSC(ifscCode);
	}

	@Override
	public List<SurrenderModel> fetchSurrenderMWPAPolicySearch(String policyno, HttpSession s) {
		return surrenderRepo.fetchSurrenderMWPAPolicy(policyno, s);
	}

	@Override
	public List<SurrenderModel> searchHoldRemark(HttpSession s, String surrenderdropdown) {
		return surrenderRepo.searchHoldRemark(s, surrenderdropdown);
	}

	@Override
	public String getAutomationRemark(String policyNo, String callId) {

		String sql = "SELECT Remark FROM tbl_surrender WHERE policyno = ? and callid = ?";

		System.out.println(sql);

		return jdbcTemplate.queryForObject(sql, new Object[] { policyNo, callId }, String.class);
	}

	@Override
	public List<SurrenderModel> submitManualRemark(HttpSession s, String policyNo, String callId, String remarkManual) {

		return surrenderRepo.submitManualRemark(s, policyNo, callId, remarkManual);
	}

}
