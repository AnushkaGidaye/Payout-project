package com.prodata.Payoutprocess.repo;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.SurrenderDiscModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.SurrenderPaymentFileModel;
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

	String updateOneRupee(SurrenderModel freelook, HttpSession s);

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

	List<SurrenderPaymentFileModel> SurrenderPaymentFile();

	List<SurrenderModel> surrenderDiscrpancyCaseList(HttpSession s);

	int surrenderDiscrpancyCount(HttpSession s);

	List<SurrenderModel> fetchSurrenderDiscPolicy(String policyNo, HttpSession s, String callID);

	List<SurrenderModel> DiscrepancyFile();

	List<SurrenderModel> searchCase(HttpSession s, String policyno);

	String saveDis(SurrenderDiscModel discrepancy, HttpSession s);

	String updateonersSplit(SurrenderModel surrender);

	String savediscSplit(SurrenderDiscModel discrepancy);

	String updateReserved(SurrenderModel surrender, HttpSession s);

	List<SurrenderModel> assignToBranchfile();

	List<SurrenderModel> assignToSPC();

	List<SurrenderModel> assignToCSU();

	List<SurrenderModel> SurrenderExport();

	int surrenderAssigmentResolveCount(HttpSession s);

	List<SurrenderModel> surrenderAssigmentResolveCaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderResolvedPolicy(String policyNo, HttpSession s, String callID);

	String updateOneRupeeResolve(SurrenderModel surrender, HttpSession s);

	String saveDisResolved(SurrenderDiscModel discrepancy, HttpSession s);

	List<String> fetchFileNameRE();

	int surrenderReservedPoolCount(HttpSession s);

	List<SurrenderModel> surrenderReservedPoolCaseList(HttpSession s);

	String updateReservedDisc(SurrenderModel surrender, HttpSession s);

	String updateOneRupeeDisc(SurrenderModel surrender, HttpSession s);

	String saveDisDisc(SurrenderDiscModel discrepancy, HttpSession s);

	List<SurrenderModel> fetchSurrenderResservedPolicy(String policyNo, HttpSession s, String callID);

	String updateReservedpool(SurrenderModel surrender, HttpSession s);

	String updateOneRupeeReservedpool(SurrenderModel surrender, HttpSession s);

	String saveReservedDiscpool(SurrenderDiscModel discrepancy, HttpSession s);

	List<SurrenderModel> SUBulkCallCloseExport(String startdate, String enddate);

	int surrenderTOTReversalCount(HttpSession s);

	List<SurrenderModel> surrenderReverseTOTCaseList(HttpSession s);

	List<SurrenderModel> fetchTOTReversePolicy(String policyNo, HttpSession s, String callID);

	String updateOneRupeetotReversepool(SurrenderModel surrender, HttpSession s);

	String savetotReverseDiscpool(SurrenderDiscModel discrepancy, HttpSession s);

	int surrenderOneRupeeCount(HttpSession s);

	List<SurrenderModel> surrenderOneRupeeList(HttpSession s);

	List<SurrenderModel> searchDiscCase(HttpSession s, String policyno);

	List<SurrenderModel> searchAssignCase(HttpSession s, String policyno);

	List<String> exportDiscrepancy();

	List<SurrenderModel> SurrenderDiscExport();

	List<SurrenderModel> SurrenderAssignmentExport();

	List<String> exportAssignment(HttpSession s);

	List<SurrenderModel> searchReprocessCase(HttpSession s, String policyno);

	String updateHoldStatus(SurrenderModel surrender, HttpSession s);

	List<SurrenderModel> searchoneCase(String policyno, HttpSession s);

	List<String> exportOneRs(HttpSession s);

	List<SurrenderModel> SurrenderTransactionExport();

	List<SurrenderModel> SurrenderPolicyHoldExport();

	int surrenderMWAPCount(HttpSession s);

	List<SurrenderModel> surrenderMWPACaseList(HttpSession s);

	List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyNo, HttpSession s, String callID);

	String updateHoldStatusmwpa(SurrenderModel surrender, HttpSession s);

	String updatemwpaResolve(SurrenderModel surrender, HttpSession s);

	SurrenderModel getIFSC(String iFSCCode);

	List<SurrenderModel> fetchSurrenderMWPAPolicy(String policyno, HttpSession s);

	List<SurrenderModel> MisPivot(String owner);

	List<SurrenderModel> MisPivotStatus(String owner);

	List<SurrenderModel> MisPivotIp(String owner);

	List<SurrenderModel> MisPivotpd(String owner);

	List<SurrenderModel> MisPivotStatuspd(String owner);

	List<SurrenderModel> MisPivotcl(String owner);

	List<SurrenderModel> MisPivotStatuscl(String owner);

	List<SurrenderModel> SurrenderBranchExport();

	List<SurrenderModel> SurrenderSPCExport();

	List<SurrenderModel> SurrenderCSUExport();

	List<SurrenderModel> searchDCCase(HttpSession s, String policyno);

	List<SurrenderModel> searchMWPACase(HttpSession s, String policyno);

	List<String> exportDC(HttpSession s);

	List<String> exportMWPA(HttpSession s);

	List<String> exportReverseCases(HttpSession s);

	List<SurrenderModel> SurrenderDCExport();

	List<SurrenderModel> SurrenderMWPAExport();

	List<SurrenderModel> SurrenderReverseExport();

	String updatemwpaRe1Pending(SurrenderModel surrender, HttpSession s);

	List<SurrenderModel> SurrenderOneRsDiscExport();

	List<SurrenderModel> searchDiscRemark(HttpSession s, String surrenderdropdown);

	int SurrenderHoldCount(HttpSession s);

	List<SurrenderModel> SurrenderHoldList(HttpSession s);

	List<SurrenderModel> searchHoldCase(HttpSession s, String policyno);

	List<String> exportHold(HttpSession s);

	List<SurrenderModel> searchHoldRemark(HttpSession s, String surrenderdropdown);

	List<SurrenderModel> submitManualRemark(HttpSession s, String policyNo, String callId, String remarkManual);



}
