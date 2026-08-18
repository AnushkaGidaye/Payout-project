package com.prodata.Payoutprocess.Service;

import java.math.BigInteger;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface GroupAsiaService {

	public String insertBoMaster(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertBoMaster(String Policy, String masterCode, List<MapSqlParameterSource> list);
//=============================================================================================================================================================================

	public String insertspool(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertspool(String seq_no, String paydate, String authdate, String clntnum, String reqnno,
			String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl,
			String lgivname, String lsurename, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04,
			String cltaddr05, String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02,
			String homeph01, String homeph02, String description, String cnttype, String ctypedesc, String agntnum,
			String aggivname, String agsurname, String agntad01, String agntad02, String agntad03, String agntad04,
			String agntad05, String lndmark, String pcode, String grossprem, String pmiscchg, String sduty,
			String asgnind, String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,
			String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String for_att_of, String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc,
			String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode, String collamt,
			String fund_amount, String monies_date, String ptrneff, String descr, String register, String brhdesc,
			String bankcode, String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
			String prmdetails, String mlresind, String chdrstcd_e, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String created_by,
			String created_on, String modified_by, String modified_on, String autocheck_status, String sampling_status,
			String error_details, String sampling_user_remarks, String final_user_remarks,
			String sampling_error_details, String flag1, String cheque_no, String tdstot, String gross,
			String total_fund_value, String bonus_amount, String surrender_charge, String service_tax,
			String surrender_value, String tax_deducted, String surrender_value_paid, String tof_flag, String tof_value,
			String valid_flag, String vip, String cust_indicator, String accnt_bal_ln_lo, String accnt_bal_lp_tr,
			String mw_mwp_tagging, String em_tagging, String k_tagging, String max_rec_date, String pay_type,
			String accnt_bal_lp_s, String accnt_bal_lc_ap, String accnt_bal_lc_cw, String accnt_bal_lc_on,
			String accnt_bal_le_br, String accnt_bal_ln_la, String accnt_bal_lp_eo, String accnt_bal_lp_fr,
			String accnt_bal_lp_ps, String sob, String pan_number, String pan_flag, String proposer_client_type,
			String proposer_client_id, String annual_base_premium, String sum_assured, String topup_sum_assured,
			String rcd, String product_code, String elc_benefit, String elc_valid_till_date,
			String elc_name_of_life_assured, String total_payment_received, String total_premium, String lp_tr_flag,
			String accnt_bal_le_rb, String accnt_bal_lc_ay, String accnt_bal_lc_az, String accnt_bal_lp_pl,
			String accnt_bal_le_ha, String accnt_bal_lc_pc, String accnt_bal_lp_hc, String accnt_bal_lp_dc,
			String accnt_bal_le_bd, String accnt_bal_lp_mu, String reqnbcde, String dependent_no, String member_no,
			String policy_admin_system, List<MapSqlParameterSource> list);

//	 String policyNo ,

//=============================================================================================================================================================================
	public String insertDisspoolStatus(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertDisspoolStatus(String reqnno, String authdate, String clntnum, String payamt, String tdstot,
			String gross, String reqntype, String chdrnum, String lgivname, String lsurename, String cnttype,
			String ctypedes, String pymtsurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String tdsStatus, String pickedForDisbursal,
			String disbursalDate, String dmsBaseUploadFlag, String dmsDisbursalUploadFlag,
			String dmsRejectionUploadFlag, String dmsReverseUploadFlag, String dmsAirwayUploadFlag,
			String reversalStatus, String reversalPrn, String spaarcCallStatus, String bankPaytype,
			String chequeSortingFlag, String disbursalFinalStatus, String bankAccKey, String rejectionReason,
			String sequenceNo, String exceptionRemarks, String samplingRemark, String reversalRemarks,
			String dependentNo, String memberNo, String policyAdminSystem, List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

	public String insertDiscrepancy(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertDiscrepancy(String prn, String status, String reason, String confirmationreceivedby,
			List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

	public String insertMasterChecklist(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterChecklist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String assigneeCode, String masterName, String bankAccountNo, String bankName,
			String nmCode, String ifscCode, String callLogPolicyStatusIsFreelook, String callLogUnderRefundOfPremiums,
			String callLogUnderNewBusinessRefund, String freelookRefundOfPremiumLoanCancellation,
			String newBusinessRefund, String excessRefund, String surrender,
			String nocGivenByMasterForSurrenderAndFreelookOnly, String accountAuthenticationStatus,
			String accountAuthenticationDate, String nameAsPerBank, String nameMatch, List<MapSqlParameterSource> list);

	public String insertIcicilist(List<MapSqlParameterSource> paramList2, HttpSession s);

	public void insertIcicilist(String lanCode, String collectionAccountno, String product,
			List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

	public String insertMasterChecklistClaims(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterChecklistClaims(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccountNo,
			String bankName, String nmCode, String ifscCode, String remarks, String accountAuthenticationstatus,
			String accountAuthenticationdate, String nameAsperBank, String nameMatch, String sPOC,
			List<MapSqlParameterSource> list);

//=============================================================================================================================================================================

	public String insertMasterCheckCode(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterCheckCode(String policynombrno, String policyno, String mbrno_dpntno, String mastercode,
			String subsidarycode, List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

	public String insertReOneRepoMis(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertReOneRepoMis(String policyNo, String lifeAsiaCompleteName, String accountNo, String ifscCode,
			String paymentReason, String uploadedBy, String uploadedOn, String bankBenName, String bankStatus,
			String bankRefNo, String statusRemark, String status, String bankrrn, String nameMatchPercentage,
			String nameMatched, List<MapSqlParameterSource> list);
//=============================================================================================================================================================================

	public String insertIplReport(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertIplReport(String serialNo, String date, String chequeNo, String clientNo, String advisorNo,
			String beneficiaryName, String amount, String areaCode, String branch, String oldChequeNo, String address1,
			String address2, String address3, String city, String state, String pincode, String address4,
			String category, String cycle, String gross, String tds, String serviceTax, String netAmount,
			String debitAccountNo, String creditAccount, String date1, String ifscCode, String utrNo, String modeOfPay,
			String status, String batchNo, String paymentRefNo, String custRemarks, String userCreditReference,
			String creditNarration, List<MapSqlParameterSource> list);

//=============================================================================================================================================================================

	public String insertMasterFileConso(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterFileConso(String date, String master1rs_ac, String tf1, String master1rs_ifsc, String tf2,
			String master1rs_name, String tf3, String bank_status, String ibank_upload_time, String final_status, 
			String confirmation_received, String cordys, String cordys_disbursal_date_21, String cordys_reversal_27,
			String cordys_status_32, String rejection_reason_34, String disbursal_date, String status_decision, String remarks, 
			String status, String utrn, String countif, String customer_name, String paydate, String authdate, String clntnum, 
			String reqnno, String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl,
			String lgivname, String lsurname, String cnttype, String ctypedes, String agntnum, String lanno, String pymtsurc, 
			String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc, String descr, String cownnum,
			String tdstot, String gross, String reqnbcde, String dependent_no, String member_no, String policy_number,
			String master_code, String subsnum, String spool, List<MapSqlParameterSource> list);

	//=============================================================================================================================================================================

	
	public String insertChequeMasterFileConso(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertChequeMasterFileConso(String date, String master1rs_ac, String tf1, String master1rs_ifsc, String tf2,
			String master1rs_name, String tf3, String bank_status, String ibank_upload_time, String final_status, 
			String confirmation_received, String cordys, String cordys_disbursal_date_21, String cordys_reversal_27,
			String cordys_status_32, String rejection_reason_34, String disbursal_date, String status_decision, String remarks, 
			String status, String aWBNo,String dispatchdate, String countif, String customer_name, String paydate, String authdate, String clntnum, 
			String reqnno, String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl,
			String lgivname, String lsurname, String cnttype, String ctypedes, String agntnum, String lanno, String pymtsurc, 
			String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc, String descr, String cownnum,
			String tdstot, String gross, String reqnbcde, String dependent_no, String member_no, String policy_number,
			String master_code, String subsnum, String spool, List<MapSqlParameterSource> list);



	
//=============================================================================================================================================================================

	public String insertPrn(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertPrn(String prn, String status, String reason, String confirmationReceived,
			List<MapSqlParameterSource> list);

//=============================================================================================================================================================================

	public String insertTds(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertTds(String prn, String status, List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

	public String insertMasterRequiredFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterRequiredFile(String prn, String chdrnum, String dependentNo, String memberNo,
			String policyNumber, String masterCode, String subsnum, List<MapSqlParameterSource> list);

	// =============================================================================================================================================================================

}
