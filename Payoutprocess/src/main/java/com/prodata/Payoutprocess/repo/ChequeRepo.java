package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;

import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;

@Component
public interface ChequeRepo {

	List<String> fetchdiscripancytag();

	List<Cheque> chequeCaseList(HttpSession s);

	List<Cheque> chequeReconcileCases(HttpSession s);

	List<Cheque> chequePrnPullCases(HttpSession s);

	List<Cheque> chequeMwpaPullCases(HttpSession s);

	List<UserModel> userlist(UserModel user, HttpSession s);

	List<UserModel> loginusername(UserModel user, HttpSession s);

	List<Cheque> searchCase(HttpSession s, String policyno);

	boolean executquery();

	int chequeCount(HttpSession s);

	int chequeReconcileCount(HttpSession s);

	int chequePrnPullcount(HttpSession s);

	int chequeMwpaPullcount(HttpSession s);

	List<Cheque> fetchSruPolicy(String policyNo, HttpSession s, String callId);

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

	List<ChequeReprocessingModel> chequeMisfile(String startdate, String enddate);

}
