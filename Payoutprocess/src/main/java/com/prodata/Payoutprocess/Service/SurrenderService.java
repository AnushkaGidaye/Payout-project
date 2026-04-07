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

	int surrenderCount(HttpSession s);

	int surrenderDiscrpancyCount(HttpSession s);

	List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s);

	int surrenderOneRupeeCount(HttpSession s);

	List<SurrenderModel> surrenderOneRupeeList(HttpSession s);

	List<SurrenderModel> fetchSurrenderDiscPolicy(String policyNo, HttpSession s, String callID);

	List<SurrenderModel> searchCase(HttpSession s, String policyno);

	int surrenderAssigmentResolveCount(HttpSession s);

	List<SurrenderModel> surrenderAssigmentResolveCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderResolvedPolicy(String policyNo, HttpSession s, String callID);

	int surrenderReservedPoolCount(HttpSession s);

	List<SurrenderModel> surrenderReservedPoolCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderResservedPolicy(String policyNo, HttpSession s, String callID);

	int surrenderTOTReversalCount(HttpSession s);

	List<SurrenderModel> surrenderReverseTOTCaseList(HttpSession s);

	List<SurrenderModel> fetchTOTReversePolicy(String policyNo, HttpSession s, String callID);

	List<SurrenderModel> searchDiscCase(HttpSession s, String policyno);

	List<SurrenderModel> searchAssignCase(HttpSession s, String policyno);

	List<SurrenderModel> searchReprocessCase(HttpSession s, String policyno);

	List<SurrenderModel> searchoneCase(HttpSession s, String policyno);

	int surrenderMWAPCount(HttpSession s);

	List<SurrenderModel> surrenderMWPACaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyNo, HttpSession s, String callID);

	SurrenderModel getIFSC(String iFSCCode);

	List<SurrenderModel> fetchSurrenderMWPAPolicySearch(String policyno, HttpSession s);

	List<SurrenderModel> searchDCCase(HttpSession s, String policyno);

	List<SurrenderModel> searchMWPACase(HttpSession s, String policyno);

	List<SurrenderModel> searchDiscRemark(HttpSession s, String surrenderdropdown);

	int SurrenderHoldCount(HttpSession s);

	List<SurrenderModel> SurrenderHoldList(HttpSession s);

	List<SurrenderModel> searchHoldCase(HttpSession s, String policyno);

	List<SurrenderModel> searchHoldRemark(HttpSession s, String surrenderdropdown);

	String getAutomationRemark(String policyNo, String callId);

	List<SurrenderModel> submitManualRemark(HttpSession s, String policyNo, String callId, String remarkManual);

}
