package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface ChequeService {

	List<String> fetchdiscripancytag();

	List<Cheque> chequeCaseList(HttpSession s);
	
	List<Cheque>chequeReconcileCases(HttpSession s);
	
	List<Cheque>chequePrnPullCases(HttpSession s);

	List<Cheque>chequeMWPAPullCases(HttpSession s);
	
	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	List<Cheque> searchCase(HttpSession s, String policyno);

	int chequeCount(HttpSession s);
	
	int chequeReconcileCount(HttpSession s);
	
	int chequePrnPullcount(HttpSession s);
	
	int chequeMwpaPullcount(HttpSession s);

	
	List<Cheque> fetchSruPolicy(String policyNo, HttpSession s, String callId);

}
