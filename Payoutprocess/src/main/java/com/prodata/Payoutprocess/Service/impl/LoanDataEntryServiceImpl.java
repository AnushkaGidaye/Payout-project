package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.LoanService;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.LoanDataEntryModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.LoanRepo;
import com.prodata.Payoutprocess.repo.impl.LoanDataEntryRepoImpl;

@Service
public class LoanDataEntryServiceImpl implements LoanService {

	@Autowired
	LoanDataEntryRepoImpl loanprocess;

	@Autowired
	LoanRepo loanrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<String> fetchdiscripancytag() {
		return loanrepo.fetchdiscripancytag();
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return loanprocess.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return loanprocess.loginusername(user, s);
	}

	@Override
	public int LoanCount(HttpSession s) {
		return loanprocess.LoanCount(s);
	}

	@Override
	public List<Loan> loanCaseList(HttpSession s) {
		return loanprocess.loanCaseList(s);
	}

	@Override
	public List<Loan> searchCase(HttpSession s, String policyno) {
		return loanprocess.searchCase(s, policyno);
	}

	@Override
	public List<LoanDataEntryModel> fetchLoanPolicy(String policyNo, HttpSession s, String callId) {
		return loanprocess.fetchLoanPolicy(policyNo, s, callId);
	}

	@Override
	public LoanDataEntryModel getifsccode(String ifscCode) {
		return loanprocess.getifsccode(ifscCode);
	}

	@Override
	public int LoanDiscrpancyPullcount(HttpSession s) {
		return loanprocess.LoanDiscrpancyPullcount(s);
	}

	@Override
	public List<Loan> LoanDiscrpancyCases(HttpSession s) {
		return loanprocess.LoanDiscrpancyCases(s);
	}

	@Override
	public List<LoanReprocessingModel> fetchLoanDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId) {
		return loanprocess.fetchLoanDiscrpancyDEPolicy(policyNo, s, callId);
	}

	@Override
	public String saveDiscrpencyPage(LoanReprocessingModel Discrp) {
		return loanprocess.saveDiscrpencyPage(Discrp);
	}
}
