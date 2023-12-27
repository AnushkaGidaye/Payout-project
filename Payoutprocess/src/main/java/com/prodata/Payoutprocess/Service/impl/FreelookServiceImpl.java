package com.prodata.Payoutprocess.Service.impl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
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
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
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
	public List<FreelookModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callId) {
		return freelookRepo.fetchDiscrepancyDE(policyNo, s, callId);
	}
	
	@Override
	public List<FreelookModel> fetchWebEftDE(String policyNo, HttpSession s, String callId) {
		return freelookRepo.fetchWebEftDE(policyNo, s, callId);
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
	@Override
	public List<FreelookModel> freelookAssignmentResolvedCaseList(HttpSession s) {
		return freelookRepo.freelookAssignmentResolvedCaseList(s);
	}

	@Override
	public int freelookAssignmentResolved(HttpSession s) {
		return freelookRepo.freelookAssignmentResolved(s);	
	}

	@Override
	public FreelookModel getChequeType(String chequetype) {
		return freelookRepo.getChequeType(chequetype);
	}

	@Override
	public int FreelookWebEftResolveCount(HttpSession s) {
		return freelookRepo.FreelookWebEftResolveCount(s);	
	}

	@Override
	public List<FreelookModel> FreelookWebEftResolveList(HttpSession s) {
		return freelookRepo.FreelookWebEftResolveList(s);
	}

	 
	@Override
	public int freelookReserveCount(HttpSession s) {
		return freelookRepo.freelookReserveCount(s);	
	}

	@Override
	public List<FreelookModel> FreelookReserveList(HttpSession s) {
		return freelookRepo.FreelookReserveList(s);
	}

	@Override
	public List<FreelookModel> fetchReservePolicy(String policyNo, HttpSession s, String callId) {
		return freelookRepo.fetchReservePolicy(policyNo, s, callId);
	}

	@Override
	public List<FreelookModel> fetchReversalCases(String policyNo, HttpSession s, String callID) {
		return freelookRepo.fetchReversalCases(policyNo, s, callID);
	}

	
	@Override
	public int freelookTppResolveCount(HttpSession s) {
		return freelookRepo.freelookTppResolveCount(s);
	}

	@Override
	public List<FreelookModel> freelookTppResolveCaseList(HttpSession s) {
		return freelookRepo.freelookTppResolveCaseList(s);
	}

	@Override
	public int freelookReversalReprocessCount(HttpSession s) {
		return freelookRepo.freelookReversalReprocessCount(s);
	}

	@Override
	public List<FreelookModel> freelookReversalReprocessCaseList(HttpSession s) {
		return freelookRepo.freelookReversalReprocessCaseList(s);
	}

	
	 

	
 
	
	
	
//	public String uploadholdfile(String userName) {
//		Date date = Calendar.getInstance().getTime();
//		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
//		String today = formatter.format(date);
//
//	File directory = new File("C:\\Cheque Automation (1)");
//
//		String[] n = directory.list();
//		File file = null;
//		String str = "";
//
//		for (String string : n) {
//			if (string.contains("Hold File") && string.contains(today)) {
//
//				// jdbcTemplate.update("truncate table  [payout].[dbo].[Disbursal_TOTFile]");
//
//				file = new File(directory, string);
//
//				if (file.exists()) {
//					try {
//
//						freelookRepo.upldholdfile(string);
//						int count = jdbcTemplate.queryForObject(
//								"select count(*) from  [payout].[dbo].[holdfile]", Integer.class);
//						if (count > 0) {
//							File fileRename = new File(directory, string.replace(today, "Uploaded"));
//							file.renameTo(fileRename);
//							str = "sucessHoldFile";
//						}
//
//					} catch (Exception e) {
//						e.printStackTrace();
//					}
//				}
//			} else if (string.contains("Hold File") && string.contains("Uploaded")) {
//				str = "column";
//			}
//		}
//		return str;
//	}


}
