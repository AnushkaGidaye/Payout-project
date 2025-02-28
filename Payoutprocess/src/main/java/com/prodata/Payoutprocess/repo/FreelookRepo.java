package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.ElectronicModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;

@Component
public interface FreelookRepo {
	
	List<String> fetchFileName();
	
	List<String> exportFetchFileName();
	
	List<UserModel> userlist(UserModel user, HttpSession s);
	
	List<UserModel> loginusername(UserModel user, HttpSession s);
   
	
	boolean upldholdfile(String file);
	
	boolean uplcncfile(String string);
	
	boolean uplIBankcncfile(String string);

	int freelookCount(HttpSession s);
	
	int TppCasesCount(HttpSession s);
	
	int freelookDiscrpancyCount(HttpSession s);
	
	List<FreelookModel> freelookCaseList(HttpSession s);
	
	List<TppCaseModel> tppCaseList(HttpSession s);

	List<FreelookModel> freelookDiscrpancyCaseList(HttpSession s);

	List<FreelookModel> fetchfreelookPolicy(String policyNo, HttpSession s, String callId);

	List<String> fetchdiscripancytag();

	int freelookPayoutContractCount(HttpSession s);

	List<FreelookModel> freelookPayoutContractList(HttpSession s);

	List<FreelookModel> fetchfreelookPolicy(HttpSession s);
	
	boolean exeQuery();


	/*
	 * boolean insertDiscrCases(FreelookModel freelook);
	 */
	/*
	 * String insertDiscrCases(DiscrepancyModel policyno);
	 */
	List<DiscrepancyModel> DiscrepancyList(HttpSession s);

	String saveDis(DiscrepancyModel discrepancy);
 
	String updateOneRupee(FreelookModel freelook);
	
	int freelookAssignmentResolved(HttpSession s);

	List<FreelookModel> freelookAssignmentResolvedCaseList(HttpSession s);

 
	/*
	 * String insertDiscrCases(String policyno);
	 */
	/* String insertDiscrCases(DiscrepancyModel discrepancy); */
	
//	---------------------------------- export list--------------------------
	List<FreelookModel> bulkAssClosurefile(String startdate,String enddate);

	List<FreelookModel> bulkAssCreationfile(String startdate, String enddate);

	
	//List<FreelookModel> BulkAssignmentCreation_Export(String startdate, String enddate);


	int freelookWebEftCount(HttpSession s);

	List<FreelookModel> freelookWebEftCaseList(HttpSession s);

	List<FreelookModel> freelookOneRupeeList(HttpSession s);

	int freelookOneRupeeCount(HttpSession s);

	List<FreelookModel> TppCaseClosureExport(String startdate, String enddate);
 
	List<FreelookModel> fetchDiscrepancyDE(String policyNo, HttpSession s, String callId);

	List<FreelookModel> bulkAssCreationSPCfile(String startdate, String enddate);

	List<FreelookModel> fetchWebEftDE(String policyNo, HttpSession s, String callId);

	List<FreelookModel> bulkAssCreationOthersfile(String startdate, String enddate);

	FreelookModel getChequeType(String chequetype);

	String updateweb(FreelookModel freelook);

	int FreelookWebEftResolveCount(HttpSession s);

	List<FreelookModel> FreelookWebEftResolveList(HttpSession s);

	List<FreelookModel> ReOneFile(String startdate, String enddate);

	List<FreelookModel> FC24Export(String startdate, String enddate);

	List<FreelookModel> MISExport(String startdate, String enddate);

	public boolean PRNExport(String file);

	String moveReservePool(FreelookModel freelook);

	String saveDiscrepancy(FreelookModel freelook);

	int freelookReserveCount(HttpSession s);

	List<FreelookModel> FreelookReserveList(HttpSession s);

 
	List<FreelookModel> fetchReservePolicy(String policyNo, HttpSession s, String callId);

	int freelookTppResolveCount(HttpSession s);

	List<FreelookModel> freelookTppResolveCaseList(HttpSession s);

 
	List<FreelookModel> FC24FLExport(String startdate, String enddate);

	List<String> exportDiscrepancy();

	List<FreelookModel> DiscrepancyExport(String startdate, String enddate);

	String updateSplitDiscrepancy(FreelookModel freelook);

	void updateSplitPayment(FreelookModel freelook);

	List<String> exportOners();

	List<FreelookModel> BulkCallCloseExport(String startdate, String enddate);

	List<FreelookModel> bulkAssClosureTPP(String startdate, String enddate);

	List<FreelookModel> bulkAssCreationTPP(String startdate, String enddate);

	List<FreelookModel> OtherVendorExport(String startdate, String enddate);

	boolean exereupload();

	List<String> fetchReuploadName();

	int freelookReversalReprocessCount(HttpSession s);

	List<FreelookModel> freelookReversalReprocessCaseList(HttpSession s);

	List<FreelookModel> fetchReversalCases(String policyNo, HttpSession s, String callID);

	List<ElectronicModel> ElectronicPaymentDatafile(String startdate, String enddate);

 


}
