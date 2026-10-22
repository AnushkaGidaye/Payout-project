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
	
//	boolean exeQuery2();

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

	List<NbrModel> fetchWebEftDE(String policyNo, HttpSession s, String callID);

	int WebDataEntryCount(HttpSession s);

	List<NbrModel> WebDataEntryCaseList(HttpSession s);

	int OneCount(HttpSession s);

	List<NbrModel> OneRupeeCaseList(HttpSession s);

	List<NbrModel> fetchOneRupeeDE(String policyNo, HttpSession s, String callID);

	int DiscrepancyCount(HttpSession s);

	List<NbrModel> DiscrepancyCaseList(HttpSession s);

	List<NbrModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callID);

	int ReversalReprocessCount(HttpSession s);

	List<NbrModel> ReversalReprocessCaseList(HttpSession s);

	List<NbrModel> fetchReversalReprocessDE(String policyNo, HttpSession s, String callID);

	List<NbrModel> TppCaseList(HttpSession s);

	List<NbrModel> fetchTppDE(String policyNo, HttpSession s, String callID);

	int TppCount(HttpSession s);

	String updateWebPool(NbrModel nbr);

	String updateOneRupeePayment(NbrModel nbr);

	List<String> exportFetchFileName();

	List<NbrModel> MISExport(String startdate, String enddate);
	
	List<NbrModel>NBR_SplitFile(String startdate, String enddate);

	List<NbrModel> bulkAssCreationfile(String startdate, String enddate);

	List<NbrModel> bulkAssClosurefile(String startdate, String enddate);

	List<NbrModel> BulkCallCloseExport(String startdate, String enddate);

	List<NbrModel> NBRnewMISFile(String startdate, String enddate);
	
//	void insertpolicybazaridNbr(List<MapSqlParameterSource> paramList);

	int TppResolveCount(HttpSession s);

	List<NbrModel> TppResolveCaseList(HttpSession s);

	List<NbrModel> fetchTppResolveDE(String policyNo, HttpSession s, String callID);

	List<NbrModel> NBRFreshcasesFile(String startdate, String enddate);

}
