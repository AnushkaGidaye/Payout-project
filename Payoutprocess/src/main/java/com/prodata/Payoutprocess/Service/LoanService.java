package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.LoanDataEntryModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;

public interface LoanService {
	
	
	List<UserModel> userlist(UserModel user, HttpSession s);
	
	List<UserModel> loginusername(UserModel user, HttpSession s);
	
	int LoanCount(HttpSession s);
	
	List<Loan> loanCaseList(HttpSession s);
	
	List<Loan> searchCase(HttpSession s, String policyno);
	
	List<LoanDataEntryModel> fetchLoanPolicy(String policyNo, HttpSession s, String callId);
	
	List<String> fetchdiscripancytag();

	LoanDataEntryModel getifsccode(String ifscCode);
	
	int LoanDiscrpancyPullcount(HttpSession s);
	
	List<Loan>LoanDiscrpancyCases(HttpSession s);

	List<LoanReprocessingModel> fetchLoanDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId);
	
	String saveDiscrpencyPage(LoanReprocessingModel Discrp);


	

}
