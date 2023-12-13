package com.prodata.Payoutprocess.Service.impl;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ChequeService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class ChequeServiceImpl implements ChequeService {

	@Autowired
	ChequeRepo cheqReprocessingRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	
	
	@Override
	public List<String> fetchdiscripancytag() {
		return cheqReprocessingRepo.fetchdiscripancytag();
	}
	
	@Override
	public List<String> fetchReconsiletag() {
		return cheqReprocessingRepo.fetchReconsiletag();
	}
	
	@Override
	public List<String> fetchMWPAtag() {
		return cheqReprocessingRepo.fetchMWPAtag();
	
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
	public int chequeReconcileCount(HttpSession s) {
		return cheqReprocessingRepo.chequeReconcileCount(s);
	}

	
	@Override
	public int chequePrnPullcount(HttpSession s) {
		return cheqReprocessingRepo.chequePrnPullcount(s);
	}


	@Override
	public int MultipleTranPullcount(HttpSession s) {
		return cheqReprocessingRepo.cheqMultipleTransCount(s);
	}


	
	@Override
	public List<Cheque> chequeCaseList(HttpSession s) {
		return cheqReprocessingRepo.chequeCaseList(s);
	}

	@Override
	public List<Cheque> chequeReconcileCases(HttpSession s) {
		
		return cheqReprocessingRepo.chequeReconcileCases(s);
	}

	
	@Override
	public List<Cheque> chequePrnPullCases(HttpSession s) {
		
		return cheqReprocessingRepo.chequePrnPullCases(s);
	}

	
	@Override
	public List<ChequeDataEntryModel> fetchChequePolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequePolicy(policyNo, s, callId);
	}

	
	@Override
	public List<ChequeReprocessingModel> fetchChequeReconcileDEPolicy(String policyNo, HttpSession s, String callId) {
		
		return cheqReprocessingRepo.fetchChequeReconcileDEPolicy(policyNo, s, callId);

	}
	
	
	@Override
	public List<ChequeReprocessingModel> fetchChequeOneRsDEPolicy(String policyNo, HttpSession s, String callId) {
		
		return cheqReprocessingRepo.fetchChequeOneRsDEPolicy(policyNo, s, callId);
	}

	
	@Override
	public List<ChequeReprocessingModel> fetchChequeMwpaDEPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequeMwpaDEPolicy(policyNo, s, callId);
	}

	@Override
	public List<ChequeReprocessingModel> fetchChequePRNDEPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequePRNDEPolicy(policyNo, s, callId);
	}

	
	@Override
	public List<ChequeReprocessingModel> fetchChequeMultiTransDEPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequeMultiTransDEPolicy(policyNo, s, callId);
	}


	@Override
	public List<ChequeDataEntryModel> fetchChequeDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId) {
		
		return cheqReprocessingRepo.fetchChequeDiscrpancyDEPolicy(policyNo, s, callId);
	}

	
	@Override
	public List<ChequeDataEntryModel> fetchChequeAssigneeResolvedDEPolicy(String policyNo, HttpSession s,
			String callId) {
	
		return cheqReprocessingRepo.fetchChequeAssigneeResolvedDEPolicy(policyNo, s, callId);
	}



	
	
	
	
	@Override
	public List<ChequeDataEntryModel> fetchChequeRepatDEPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequeRepatDEPolicy(policyNo, s, callId);
	}
	
	@Override
	public int chequeMwpaPullcount(HttpSession s) {
		
		return cheqReprocessingRepo.chequeMwpaPullcount(s);
		
}

	@Override
	public int chequeDiscrpancyPullcount(HttpSession s) {
		return cheqReprocessingRepo.chequeDiscrpancyCount(s);
	}

	
	@Override
	public int chequeAssigneeResolvedcount(HttpSession s) {
		return cheqReprocessingRepo.chequeAssigneeResolvedcount(s);
	}



	
	
	@Override
	public List<Cheque> chequeMWPAPullCases(HttpSession s) {
		return cheqReprocessingRepo.chequeMwpaPullCases(s);
	}

	@Override
	public List<Cheque> chequeDiscrpancyCases(HttpSession s) {
		return cheqReprocessingRepo.chequeDiscrpancyCases(s);
	}

	
	@Override
	public List<Cheque> chequeAsigneeResolvedCases(HttpSession s) {
	    return cheqReprocessingRepo.chequeAsigneeResolvedCases(s);
	}


	
	@Override
	public List<Cheque> chequeOneRsPullCases(HttpSession s) {
		return cheqReprocessingRepo.chequeOneRsPullCases(s);
	
	}

	@Override
	public ChequeDataEntryModel getifsccode(String ifscCode) {
		return cheqReprocessingRepo.getifsccode(ifscCode);
	}

	@Override
	public int chequeOneRsCount(HttpSession s) {
		return cheqReprocessingRepo.chequeOneRsCount(s);
	}

	@Override
	public int chequeNeedCheck(HttpSession s) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int chequePartialCases(HttpSession s) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int RepatPullcount(HttpSession s) {
		return cheqReprocessingRepo.chequeRepatCount(s);

	}

	@Override
	public List<Cheque> chequeRepatPullCases(HttpSession s) {
		return cheqReprocessingRepo.chequeRepatPullCases(s);

	}

	@Override
	public List<Cheque> chequeMulipTransPullCases(HttpSession s) {
		return cheqReprocessingRepo.chequeMultiTransCases(s);
	}

	@Override
	public int chequeDEResrveCount(HttpSession s) {
		return cheqReprocessingRepo.chequeDEReserveCount(s);
	}

	@Override
	public List<Cheque> chequeDEReserveList(HttpSession s) {
		return cheqReprocessingRepo.chequeDEReserveList(s);
	}

	@Override
	public int chequeReversalTotCount(HttpSession s) {
		return cheqReprocessingRepo.chequeReversalTotCount(s);
	}

	@Override
	public List<Cheque> chequeReversalTotPullCases(HttpSession s) {
		return cheqReprocessingRepo.chequeReversalTotPullCases(s);
	}

	
	@Override
	public List<Cheque> chequeUnclaimCases(HttpSession s) {
		return cheqReprocessingRepo.chequeUnclaimCases(s);
	}

	@Override
	public int uncalimPullcount(HttpSession s) {
		return cheqReprocessingRepo.uncalimPullcount(s);
	}
	
	
	@Override
	public List<ChequeReprocessingModel> fetchChequeUnclaimDEPolicy(String policyNo, HttpSession s, String callId) {
		return cheqReprocessingRepo.fetchChequeUnclaimDEPolicy(policyNo, s, callId);
	}

	
	public String UploadDisbursalSpool() {
		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

//		File directory = new File("//192.168.6.211/Upload/Exception automation file/input"); // path thevycha

		File directory = new File("C:\\ChequeAutomation\\"); 

		String[] n = directory.list();
		File file = null;

		String str = "";
		for (String string : n) {
			if (string.contains("DisbursalSpoolCases") && string.contains(today)) { // file name thevycha jo file
																					// manager

			//	jdbcTemplate.update("truncate table [payout].[dbo].[disbursalspoolcases]");
				file = new File(directory, string);
				if (file.exists()) {
					try {

						cheqReprocessingRepo.uploadDisbursalSpool(string);
						int count = jdbcTemplate.queryForObject( // query object khutli pn query lihnyasth
								"select count(*) from [payout].[dbo].[disbursalspoolcases]", Integer.class);
						if (count > 0) {
							File fileRename = new File(directory, string.replace(today, "_Uploaded"));
							file.renameTo(fileRename);
							str = "sucess_disbursalspool";
						}

					} catch (Exception e) {
						e.printStackTrace();

					}

				}

			} else if (string.contains("DisbursalSpoolCases") && string.contains("Uploaded")) {
				System.out.println("Inside else if");
				str = "wrong";
			}
		}
		// ha controller la return hoto
		return str;
	}

	
	

	
//	@Override
//	public List<ChequeDataEntryModel> getifsccode(String ifscCode) {
//		return cheqReprocessingRepo.getifsccode(ifscCode);
//	}

	
	
	
	
}
