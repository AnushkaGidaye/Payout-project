package com.prodata.Payoutprocess.Service;

import java.util.List;



import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service

public interface NbrService {

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	int DataEntryCount(HttpSession s);

	List<NbrModel> DataEntryCaseList(HttpSession s);

	List<String> fetchdiscripancytag();
 
	List<NbrModel> fetchNbrDEPolicy(String policyNo, HttpSession s, String callID);

}
