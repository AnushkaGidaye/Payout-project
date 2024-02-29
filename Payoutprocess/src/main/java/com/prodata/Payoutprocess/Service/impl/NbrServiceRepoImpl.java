package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.NbrService;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrRepo;

@Service 
public class NbrServiceRepoImpl implements NbrService {
	
	@Autowired
	NbrRepo NbrRepo;

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return NbrRepo.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return NbrRepo.loginusername(user, s);
	}
	

	@Override
	public int WebDataEntryCount(HttpSession s) {
		return NbrRepo.WebDataEntryCount(s);

	}

	@Override
	public List<NbrModel> WebDataEntryCaseList(HttpSession s) {
		return NbrRepo.WebDataEntryCaseList(s);

	}
	@Override
	public List<NbrModel> TppCaseList(HttpSession s) {
		return NbrRepo.TppCaseList(s);
	}

	@Override
	public int TppCount(HttpSession s) {
 		return NbrRepo.TppCount(s);
	}

	
	
	@Override
	public int DiscrepancyCount(HttpSession s) {
		return NbrRepo.DiscrepancyCount(s);
	}

	@Override
	public List<NbrModel> DiscrepancyCaseList(HttpSession s) {
		return NbrRepo.DiscrepancyCaseList(s);
	}

	
	@Override
	public int ReversalReprocessCount(HttpSession s) {
		return NbrRepo.ReversalReprocessCount(s);
	}

	@Override
	public List<NbrModel> ReversalReprocessCaseList(HttpSession s) {
		return NbrRepo.ReversalReprocessCaseList(s);

	}

	
	@Override
	public int DataEntryCount(HttpSession s) {
		return NbrRepo.DataEntryCount(s);

	}

	@Override
	public List<NbrModel> DataEntryCaseList(HttpSession s) {
		return NbrRepo.DataEntryCaseList(s);


	}
	

	@Override
	public int OneCount(HttpSession s) {
		return NbrRepo.OneCount(s);
	}

	@Override
	public List<NbrModel> OneRupeeCaseList(HttpSession s) {
		return NbrRepo.OneRupeeCaseList(s);
	}
	

	@Override
	public List<String> fetchdiscripancytag() {
		return NbrRepo.fetchdiscripancytag();		
		}
 
	
	@Override
	public List<NbrModel> fetchNbrDEPolicy(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchNbrDEPolicy(policyNo, s, callID);

	}

	@Override
	public List<NbrModel> fetchWebEftDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchWebEftDE(policyNo, s, callID);

	}

	@Override
	public List<NbrModel> fetchOneRupeeDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchOneRupeeDE(policyNo, s, callID);
	}

	@Override
	public List<NbrModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchDiscrepancyDE(policyNo, s, callID);
	}

	@Override
	public List<NbrModel> fetchReversalReprocessDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchReversalReprocessDE(policyNo, s, callID);
	}

	@Override
	public List<NbrModel> fetchTppDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchTppDE(policyNo, s, callID);
	}

	@Override
	public int TppResolveCount(HttpSession s) {
		return NbrRepo.TppResolveCount(s);
		}

	@Override
	public List<NbrModel> TppResolveCaseList(HttpSession s) {
		return NbrRepo.TppResolveCaseList(s);


		}

	@Override
	public List<NbrModel> fetchTppResolveDE(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchTppResolveDE(policyNo, s, callID);
		}

	
	


	



}
