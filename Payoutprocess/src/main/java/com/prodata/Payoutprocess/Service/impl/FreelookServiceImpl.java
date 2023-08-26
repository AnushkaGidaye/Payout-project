package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Service
public class FreelookServiceImpl  implements FreelookService {

	@Autowired
	FreelookRepo freelookRepo;
	
	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return freelookRepo.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return freelookRepo.loginusername(user, s);
	}

	@Override
	public int freelookCount(HttpSession s) {
		return freelookRepo.freelookCount(s);

	}

	@Override
	public int freelookDiscrpancyCount(HttpSession s) {
		return freelookRepo.freelookDiscrpancyCount(s);		
	}
	
	@Override
	public int freelookWebEftCount(HttpSession s) {
		return freelookRepo.freelookWebEftCount(s);		
	}
	
	@Override
	public int freelookPayoutContractCount(HttpSession s) {
		return freelookRepo.freelookPayoutContractCount(s);		
	}


	

	@Override
	public List<FreelookModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId) {
		return freelookRepo.fetchfreelookPolicy(policyNo, s, callId);
	}

	@Override
	public List<FreelookModel> freelookCaseList(HttpSession s) {
		return freelookRepo.freelookCaseList(s);
	}
	
	@Override
	public List<FreelookModel> freelookOneRupeeList(HttpSession s) {
		return freelookRepo.freelookOneRupeeList(s);
	}

	@Override
	public List<FreelookModel> freelookDiscrpancyCaseList(HttpSession s) {
		return freelookRepo.freelookDiscrpancyCaseList(s);

	}
	
	@Override
	public List<FreelookModel> freelookWebEftCaseList(HttpSession s) {
		return freelookRepo.freelookWebEftCaseList(s);
	}
	
 	
	@Override
	public List<DiscrepancyModel> DiscrepancyList(HttpSession s) {
		return freelookRepo.DiscrepancyList(s);

	}
	
	@Override
	public List<FreelookModel> freelookPayoutContractList(HttpSession s) {
		return freelookRepo.freelookPayoutContractList(s);

	}

	


	

	
	@Override
	public List<String> fetchdiscripancytag() {
		return freelookRepo.fetchdiscripancytag();		
	}

	@Override
	public List<FreelookModel> chequeCaseList(HttpSession s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int TppCasesCount(HttpSession s) {
		
		return freelookRepo.TppCasesCount(s);
	}

	@Override
	public List<TppCaseModel> tppCaseList(HttpSession s) {
		return freelookRepo.tppCaseList(s);
	}

	@Override
	public int freelookOneRupeeCount(HttpSession s) {
		// TODO Auto-generated method stub
		return freelookRepo.freelookOneRupeeCount(s);
	}


}
