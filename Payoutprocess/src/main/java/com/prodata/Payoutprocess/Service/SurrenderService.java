package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.UserModel;

public interface SurrenderService {

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	List<SurrenderModel> surrenderCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID);

	List<String> fetchdiscripancytag();

	List<SurrenderModel> freelookCaseList(HttpSession s);

	int surrenderCount(HttpSession s);

}
