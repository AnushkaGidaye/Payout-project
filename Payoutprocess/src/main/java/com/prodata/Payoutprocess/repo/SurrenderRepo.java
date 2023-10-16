package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface SurrenderRepo {
	List<String> fetchFileName();

	List<String> exportFetchFileName();

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	boolean upldholdfile(String file);

	boolean uplcncfile(String string);

	int freelookCount(HttpSession s);

	int TppCasesCount(HttpSession s);

	int freelookDiscrpancyCount(HttpSession s);

	List<SurrenderModel> freelookCaseList(HttpSession s);

	List<TppCaseModel> tppCaseList(HttpSession s);

	List<SurrenderModel> freelookDiscrpancyCaseList(HttpSession s);

	List<SurrenderModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId);

	List<String> fetchdiscripancytag();

	int freelookPayoutContractCount(HttpSession s);

	List<SurrenderModel> freelookPayoutContractList(HttpSession s);

	List<SurrenderModel> fetchfreelookPolicy(HttpSession s);

	boolean exeQuery();

	/*
	 * boolean insertDiscrCases(FreelookModel freelook);
	 */
	/*
	 * String insertDiscrCases(DiscrepancyModel policyno);
	 */
	List<DiscrepancyModel> DiscrepancyList(HttpSession s);

	String saveDis(DiscrepancyModel discrepancy);

	String updateOneRupee(SurrenderModel freelook);

	int freelookAssignmentResolved(HttpSession s);

	List<DiscrepancyModel> freelookAssignmentResolvedCaseList(HttpSession s);

	/*
	 * String insertDiscrCases(String policyno);
	 */
	/* String insertDiscrCases(DiscrepancyModel discrepancy); */

//---------------------------------- export list--------------------------
	List<SurrenderModel> bulkAssClosurefile(String startdate, String enddate);

	List<SurrenderModel> bulkAssCreationfile(String startdate, String enddate);

	int freelookWebEftCount(HttpSession s);

	List<SurrenderModel> freelookWebEftCaseList(HttpSession s);

	List<SurrenderModel> freelookOneRupeeList(HttpSession s);

	int freelookOneRupeeCount(HttpSession s);

	int surrenderCount(HttpSession s);

	List<SurrenderModel> surrenderCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID);

}
