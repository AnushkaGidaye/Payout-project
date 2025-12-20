package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;

public interface SruRepo {

	List<String> fetchdiscripancytag();

	// -------------------------------------------------------------------------------------------------------------

	boolean insertSruData(SruModel assignment, String policyno);

	boolean insertNameChecking(SruModel assignment, String policyno);

	public String insertSplitPayment(SruModel assignment, HttpSession s);

	boolean insertOtherData(SruModel assignment, String policyno);

	// -------------------------------------------------------------------------------------------------------------

	int sruCount(HttpSession s);

	List<SruModel> SruCaseList(HttpSession s);

	// -------------------------------------------------------------------------------------------------------------

	int sruNameCheckingCount(HttpSession s);

	List<SruModel> SruNameChecking(HttpSession s);

	// -------------------------------------------------------------------------------------------------------------

	int discrepancyCount(HttpSession s);

	List<SruModel> discrepancyList(HttpSession s);

	// -------------------------------------------------------------------------------------------------------------

	int otherPoolCount(HttpSession s);

	List<SruModel> otherPoolList(HttpSession s);

	// -------------------------------------------------------------------------------------------------------------

	List<SruModel> fetchSruPolicy(String policyNo, HttpSession s, String callId, String Id, String split);

	List<SruModel> fetchNameChecking(String policyNo, HttpSession s, String callId, String split);

	// -------------------------------------------------------------------------------------------------------------

	List<SruModel> searchSruCase(HttpSession s, String policyno);

	List<SruModel> searchDiscrepancy(HttpSession s, String policyno);

	List<SruModel> searchNameChecking(HttpSession s, String policyno);

	List<SruModel> searchOthers(HttpSession s, String policyno);

	// -----------------------------------------------------------------------------------------------------------------

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	int sruWebEftResolveCount(HttpSession s);

	List<SruModel> sruWebEftResolveList(HttpSession s);

	String updateSplitDiscrepancy(SruModel sru, HttpSession s);

	String updateSplitPayment(SruModel sru, HttpSession s);

	boolean insertSruDataSplit(SruModel assignment, String policyno, String callId, HttpSession s);

	List<String> paymentmode();

//	/List<SruModel> sruWebEftResolveList(HttpSession s);

}
