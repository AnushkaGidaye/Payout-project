package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface ChequeService {

	List<String> fetchdiscripancytag();
	
	List<String> fetchReconsiletag();
	
	List<String> fetchMWPAtag();

	List<Cheque> chequeCaseList(HttpSession s);
	
	List<Cheque> chequeDEReserveList(HttpSession s);

	
	List<Cheque>chequeReconcileCases(HttpSession s);
	
	
	List<Cheque>chequeDiscrpancyCases(HttpSession s);

	List<Cheque>chequeAsigneeResolvedCases(HttpSession s);

	
	List<Cheque>chequePrnPullCases(HttpSession s);

	List<Cheque>chequeMWPAPullCases(HttpSession s);
	
	List<Cheque>chequeRepatPullCases(HttpSession s);
	
	List<Cheque>chequeOneRsPullCases(HttpSession s);
	
	List<Cheque>chequeMulipTransPullCases(HttpSession s);

	List<Cheque>chequeReversalTotPullCases(HttpSession s);
	
	List<Cheque> chequeUnclaimCases(HttpSession s);



	
	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	List<Cheque> searchCase(HttpSession s, String policyno);
	
    List<Cheque>searchCaseDataEntry (HttpSession s, String policyno);
	
   ChequeDataEntryModel getifsccode(String ifscCode);


	int chequeCount(HttpSession s);
	
	int chequeReconcileCount(HttpSession s);
	
	int chequePrnPullcount(HttpSession s);
	
	int chequeMwpaPullcount(HttpSession s);
	
	int chequeDiscrpancyPullcount(HttpSession s);
	
	int chequeAssigneeResolvedcount(HttpSession s);

	int RepatPullcount(HttpSession s);

	int MultipleTranPullcount(HttpSession s);

	int uncalimPullcount(HttpSession s);

    int chequeOneRsCount(HttpSession s);
    
    int chequeReversalTotCount(HttpSession s);
	

    int chequeDEResrveCount(HttpSession s);
	
	int chequeNeedCheck(HttpSession s);
	
	int chequePartialCases(HttpSession s);
	
	List<ChequeDataEntryModel> fetchChequePolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeReprocessingModel> fetchChequeReconcileDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeReprocessingModel> fetchChequeMwpaDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeReprocessingModel> fetchChequePRNDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeReprocessingModel> fetchChequeMultiTransDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeDataEntryModel> fetchChequeDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeReprocessingModel> fetchChequeUnclaimDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeDataEntryModel>fetchSearchDEPoliy(String policyNo, HttpSession s, String callId);

	
	List<ChequeDataEntryModel> fetchChequeAssigneeResolvedDEPolicy(String policyNo, HttpSession s, String callId);


	List<ChequeReprocessingModel> fetchChequeOneRsDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeDataEntryModel> fetchChequeRepatDEPolicy(String policyNo, HttpSession s, String callId);


}
