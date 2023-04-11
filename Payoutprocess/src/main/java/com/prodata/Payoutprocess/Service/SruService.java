package com.prodata.Payoutprocess.Service;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;

public interface SruService {

	List<String> fetchdiscripancytag();

	boolean insertSruData(SruModel assignment, String policyno);

	boolean insertStopUnclaim(SruModel assignment, String policyno);

	boolean insertNameChecking(SruModel assignment, String policyno);

	boolean insertSplitPayment(SruModel assignment);

	int sruCount(HttpSession s);

	List<SruModel> SruCaseList(HttpSession s);

	int sruNameCheckingCount(HttpSession s);

	List<SruModel> SruNameChecking(HttpSession s);

	int stopPayemntCount(HttpSession s);

	List<SruModel> stopPaymentList(HttpSession s);

	int unclaimCount(HttpSession s);

	List<SruModel> unclaimList(HttpSession s);

	int discrepancyCount(HttpSession s);

	List<SruModel> discrepancyList(HttpSession s);

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	public boolean allocationsrucase(String employee, String allocationemployee, int noofcase);

	List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id);

	List<SruModel> fetchNameChecking(String policyNo, HttpSession s, String callId, String split);

	List<SruModel> searchSruCase(HttpSession s, String policyno);

	List<SruModel> searchNameChecking(HttpSession s, String policyno);

	List<SruModel> searchDiscrepancy(HttpSession s, String policyno);

	List<SruModel> searchStopPayment(HttpSession s, String policyno);

	List<SruModel> searchUnclaim(HttpSession s, String policyno);

}
