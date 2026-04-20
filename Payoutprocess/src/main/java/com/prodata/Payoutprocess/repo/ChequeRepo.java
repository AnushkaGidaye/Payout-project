package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;

@Component
public interface ChequeRepo {

	List<String> fetchdiscripancytag();

	List<String> fetchReconsiletag();

	List<String> fetchMWPAtag();

	List<Cheque> chequeCaseList(HttpSession s);
	
	List<Cheque> chequeDiscrpancyCases(HttpSession s);
	
	List<Cheque>chequeAsigneeResolvedCases(HttpSession s);

	List<Cheque> chequeReconcileCases(HttpSession s);

	List<Cheque> chequePrnPullCases(HttpSession s);

	List<Cheque> chequeMwpaPullCases(HttpSession s);

	List<Cheque> chequeOneRsPullCases(HttpSession s);
	
	List<Cheque> chequeRepatPullCases(HttpSession s);
	
	List<Cheque> chequeUnclaimCases(HttpSession s);

	
	List<Cheque> chequeDEReserveList(HttpSession s);
	
	List<Cheque> chequeMultiTransCases(HttpSession s);

	boolean uploadDisbursalSpool(String string);

	List<Cheque>chequeReversalTotPullCases(HttpSession s);
	
	List<UserModel> ChequefetchUserName();
	
	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	List<Cheque> searchCase(HttpSession s, String policyno);
	
	List<Cheque> searchCaseDataEntry(HttpSession s, String policyno);


	boolean executquery();
	
	List<ChequeDataEntryModel> fetchvalue(String ifscCode);


	String saveChequeReconsile(ChequeReprocessingModel chequerepro);

	String saveChequeMwpa(ChequeReprocessingModel chequeMwpa);

	String saveChequePrn(ChequeReprocessingModel chequePrn);
	
	String saveDiscrpencyPage(ChequeReprocessingModel Discrp);

	String saveOneRupee(ChequeReprocessingModel Discrp);

	String updateOneRupee(ChequeReprocessingModel chequede);
	
	String updateReserveDe(ChequeReprocessingModel chequede);

	
	String updateRepatAddDtailOneRupee(ChequeReprocessingModel chequeaddDetail);

	String updateMultiTansaction(ChequeReprocessingModel chequemulti);

	String updateUnclaim(ChequeReprocessingModel chequeUnclaim);
	
	String updateSearchPull(ChequeReprocessingModel chqSearch);

	String updateRepatOneRuee(ChequeReprocessingModel chequede);
	
	String updateAssigneeResolveOneRuee(ChequeReprocessingModel chequede);


	
	String saveDis(ChequeReprocessingModel cheque);
	

	String saveAssigneeThroughDis(ChequeReprocessingModel cheque);
	
	String saveRepat(ChequeReprocessingModel cheque);

	String saveRepatNRo(ChequeReprocessingModel cheque);

	int chequeCount(HttpSession s);

	int chequeReconcileCount(HttpSession s);

	int chequePrnPullcount(HttpSession s);

	int chequeMwpaPullcount(HttpSession s);
	
	int chequeDiscrpancyCount(HttpSession s);
	
	int chequeAssigneeResolvedcount(HttpSession s);

	int chequeOneRsCount(HttpSession s);
	
	int chequeDEReserveCount(HttpSession s);
	
	int uncalimPullcount(HttpSession s);



	int cheqMultipleTransCount(HttpSession s);
	
	int chequeRepatCount(HttpSession s);

	 int chequeReversalTotCount(HttpSession s);
	
	int chequeNeedCheck(HttpSession s);
	
	int chequePartialCases(HttpSession s);
	
	List<ChequeDataEntryModel> fetchChequePolicy(String policyNo, HttpSession s, String callId);

	List<ChequeReprocessingModel> fetchChequeReconcileDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeReprocessingModel> fetchChequeMwpaDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeReprocessingModel> fetchChequePRNDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeDataEntryModel> fetchChequeDiscrpancyDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeReprocessingModel> fetchChequeOneRsDEPolicy(String policyNo, HttpSession s, String callId);
	
    List<ChequeReprocessingModel>fetchChequeMultiTransDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeDataEntryModel> fetchChequeRepatDEPolicy(String policyNo, HttpSession s, String callId);
	
	List<ChequeDataEntryModel> fetchChequeAssigneeResolvedDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeReprocessingModel> fetchChequeUnclaimDEPolicy(String policyNo, HttpSession s, String callId);

	List<ChequeDataEntryModel> fetchSearchDEPoliy(String policyNo, HttpSession s, String callId);

	
	ChequeDataEntryModel getifsccode(String ifscCode);


	List<ChequeReprocessingModel> Scwf5kfile(String startdate, String enddate);

	List<ChequeReprocessingModel> rsAuthenticationfile(String startdate, String enddate);

	List<ChequeReprocessingModel> paymentAuthorizationfile(String startdate, String enddate);

	List<ChequeReprocessingModel> paymentCreationfile(String startdate, String enddate);

	List<ChequeReprocessingModel> staleReversalfile(String startdate, String enddate);

	List<ChequeReprocessingModel> sCWFReversalfile(String startdate, String enddate);

	List<ChequeReprocessingModel> unclaimReinstatementfile(String startdate, String enddate);

	List<ChequeReprocessingModel> deathCasefile(String startdate, String enddate);

	List<ChequeReprocessingModel> assigneeAttachedfile(String startdate, String enddate);

	List<ChequeReprocessingModel> holdReleasefile(String startdate, String enddate);

	List<ChequeReprocessingModel> callClosefile(String startdate, String enddate);

	List<ChequeReprocessingModel> reconTeamfile(String startdate, String enddate);

	List<ChequeReprocessingModel> ScreenCapturefile(String startdate, String enddate);

	
//	List<ChequeReprocessingModel> chequeMisfile(String startdate, String enddate);
	
	List<ChequeReprocessingModel> chequeMisfile();
	
	List<ChequeReprocessingModel> chqCallClosureExport(String startdate, String enddate);


	List<ChequeReprocessingModel> stopPayment01072023file(String startdate, String enddate);

	List<ChequeReprocessingModel> stopPayment01072023JCRfile(String startdate, String enddate);

	List<ChequeReprocessingModel> assignToBranchfile(String startdate, String enddate);

	List<ChequeReprocessingModel> assignToCSU(String startdate, String enddate);
	
	List<ChequeReprocessingModel> assignToSPC(String startdate, String enddate);

	List<ChequeReprocessingModel> bulkAssignmentClosure(String startdate, String enddate);

	List<ChequeReprocessingModel> ReOneUpload(String startdate, String enddate);
	
	List<ChequeReprocessingModel> riskDeclinedExport();


	List<ChequeReprocessingModel> dataEntryDone(String startdate, String enddate);

	List<ChequeReprocessingModel> bulkAssignmentCreation(String startdate, String enddate);

	List<ChequeReprocessingModel> bulkAssignmentCallClosure(String startdate, String enddate);
	
	List<ChequeReprocessingModel> assignmentCheckingResolved(String startdate, String enddate);


	boolean exportUserCount(String fileName);

//	Cheque getifsccode(String ifscCode);

}
