package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;

@Component
public interface NbrRepo {

	boolean exeQuery();

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	int DataEntryCount(HttpSession s);

	List<NbrModel> DataEntryCaseList(HttpSession s);

	List<String> fetchdiscripancytag();

	List<NbrModel> fetchNbrDEPolicy(String policyNo, HttpSession s, String callID);

	String moveReservePool(NbrModel nbr);

	String updateOneRupee(NbrModel nbr);

	String saveDiscrepancy(NbrModel nbr);

	String saveDis(DiscrepancyModel discrepancy);

	List<String> fetchFileName();
 
}
