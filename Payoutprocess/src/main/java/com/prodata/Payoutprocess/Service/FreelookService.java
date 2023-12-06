package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface FreelookService {
	
	List<FreelookModel> chequeCaseList(HttpSession s);

	
	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	int freelookCount(HttpSession s);
	

	int TppCasesCount(HttpSession s);

	
	int freelookDiscrpancyCount(HttpSession s);

	
	List<FreelookModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId);

	List<String> fetchdiscripancytag();


	List<FreelookModel> freelookCaseList(HttpSession s);

	List<FreelookModel> freelookDiscrpancyCaseList(HttpSession s);


	int freelookPayoutContractCount(HttpSession s);


	List<FreelookModel> freelookPayoutContractList(HttpSession s);


	List<DiscrepancyModel> DiscrepancyList(HttpSession s);


	/*
	 * List<TppCaseModel> TppCaseList(HttpSession s);
	 */

	List<TppCaseModel> tppCaseList(HttpSession s);


	int freelookWebEftCount(HttpSession s);


	List<FreelookModel> freelookWebEftCaseList(HttpSession s);


	List<FreelookModel> freelookOneRupeeList(HttpSession s);


	int freelookOneRupeeCount(HttpSession s);

	int freelookAssignmentResolved(HttpSession s);


	List<FreelookModel> freelookAssignmentResolvedCaseList(HttpSession s);


	List<FreelookModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callId);


	List<FreelookModel> fetchWebEftDE(String policyNo, HttpSession s, String callID);


	FreelookModel getChequeType(String chequetype);


	int FreelookWebEftResolveCount(HttpSession s);


	List<FreelookModel> FreelookWebEftResolveList(HttpSession s);


	int freelookReserveCount(HttpSession s);


	List<FreelookModel> FreelookReserveList(HttpSession s);


	List<FreelookModel> fetchReservePolicy(String policyNo, HttpSession s, String callID);


	int freelookTppResolveCount(HttpSession s);


	List<FreelookModel> freelookTppResolveCaseList(HttpSession s);


	int freelookReversalReprocessCount(HttpSession s);


	List<FreelookModel> freelookReversalReprocessCaseList(HttpSession s);


	List<FreelookModel> fetchReversalCases(String policyNo, HttpSession s, String callID);


 

 

 
	


}
