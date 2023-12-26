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
	public int DataEntryCount(HttpSession s) {
		return NbrRepo.DataEntryCount(s);

	}

	@Override
	public List<NbrModel> DataEntryCaseList(HttpSession s) {
		return NbrRepo.DataEntryCaseList(s);


	}

	@Override
	public List<String> fetchdiscripancytag() {
		return NbrRepo.fetchdiscripancytag();		
		}
 
	
	@Override
	public List<NbrModel> fetchNbrDEPolicy(String policyNo, HttpSession s, String callID) {
		return NbrRepo.fetchNbrDEPolicy(policyNo, s, callID);

	}

}
