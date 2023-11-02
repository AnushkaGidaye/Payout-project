package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.SurrenderDiscModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public interface SurrenderRepo {
	List<String> fetchFileName();

	List<String> exportFetchFileName();

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	boolean upldholdfile(String file);

	boolean uplcncfile(String string);

	List<String> fetchdiscripancytag();

	boolean exeQuery();

	/*
	 * boolean insertDiscrCases(FreelookModel freelook);
	 */
	/*
	 * String insertDiscrCases(DiscrepancyModel policyno);
	 */
	List<SurrenderDiscModel> DiscrepancyList(HttpSession s);

	String updateOneRupee(SurrenderModel freelook);

	/*
	 * String insertDiscrCases(String policyno);
	 */
	/* String insertDiscrCases(DiscrepancyModel discrepancy); */

//---------------------------------- export list--------------------------
	List<SurrenderModel> bulkAssClosurefile(String startdate, String enddate);

	List<SurrenderModel> bulkAssCreationfile(String startdate, String enddate);

	int surrenderCount(HttpSession s);

	List<SurrenderModel> surrenderCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderPolicy(String policyNo, HttpSession s, String callID);

	int getDeCount();

	int getDiscCount();

	int getRe1Count();

	List<SurrenderModel> ReOneFile(String startdate, String enddate);

	List<SurrenderModel> SurrenderPaymentFile();

	List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s);

	int surrenderDiscrpancyCount(HttpSession s);

	List<SurrenderModel> fetchSurrenderDiscPolicy(String policyNo, HttpSession s, String callID);

	List<SurrenderModel> DiscrepancyFile();

	List<SurrenderModel> searchCase(HttpSession s, String policyno);

	String saveDis(SurrenderDiscModel discrepancy);

}
