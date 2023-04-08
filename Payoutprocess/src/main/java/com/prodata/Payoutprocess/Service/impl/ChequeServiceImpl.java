package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ChequeService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class ChequeServiceImpl implements ChequeService {

	@Autowired
	ChequeRepo cheqReprocessingRepo;

	@Override
	public List<String> fetchdiscripancytag() {
		return cheqReprocessingRepo.fetchdiscripancytag();
	}

	@Override
	public List<UserModel> userlist(UserModel user, HttpSession s) {
		return cheqReprocessingRepo.userlist(user, s);
	}

	@Override
	public List<UserModel> loginusername(UserModel user, HttpSession s) {
		return cheqReprocessingRepo.loginusername(user, s);
	}

	@Override
	public List<Cheque> searchCase(HttpSession s, String policyno) {
		return cheqReprocessingRepo.searchCase(s, policyno);
	}

	@Override
	public int chequeCount(HttpSession s) {
		return cheqReprocessingRepo.chequeCount(s);
	}

	@Override
	public List<Cheque> chequeCaseList(HttpSession s) {
		return cheqReprocessingRepo.chequeCaseList(s);
	}

	@Override
	public List<Cheque> fetchSruPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchSruPolicy(policyNo, s, callId);
	}

}
