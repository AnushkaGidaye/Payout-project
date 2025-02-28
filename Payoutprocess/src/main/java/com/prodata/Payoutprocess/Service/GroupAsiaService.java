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

	public void insertspool(Double paydate, Double authdate, String clntnum, String reqnno, String cheqno,
			Double payamt, String reqntype, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypedes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, Double grossprem, Double pmiscchg, Double sduty, String asgnind,
			Double cpdate, Double sinstamt, String aplnno, Double ptdate, String splindic, String mbnkref,
			String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02, BigInteger aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, BigInteger netamt, String bankacckey, String ifsc, String bankkey, String bankdesc,
			Double fundAmount, String branchdesc, String bankaccdsc, String remittype, Double recdate, String authcode,
			Double collamt, BigInteger moniesDate, BigInteger ptrneff, String descr, String register, String brhdesc,
			String bankcode, String statcode, String areacdemv, String cownnum, String asgnnum, String bnyclt,
			String prmdetails, String mlresind, String chdrstcdE, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, Double tdstot, BigInteger gross,
			String agclntnum, BigInteger zmastrcd, String lanno, Double fndamt,  Double bonusAmt,  Double surrval,
			 Double staxamt, BigInteger gsvalue,  Double taxamt, BigInteger hsurval, String chgflag, Double ztranval,
			String validflag, String vip, BigInteger loanvalue, Double tdtot, String zflag, String flag, String pflag,
			BigInteger recptdt, String paytype, Double zorgamt01, Double zorgamt02, Double zorgamt03, Double zorgamt04,
			Double zorgamt05, Double zorgamt06, Double zorgamt07, Double zorgamt08, Double zorgamt09, 
			String srcebus, String rtaxidnum, String grupnum, String clnttype, BigInteger annamnt, BigInteger sumins,
			Double zrtopusum, BigInteger occdate, Double bnfamt, BigInteger riskCessDate, BigInteger linsname, Double pymt,
			BigInteger instprem, BigInteger flaga, Double zsubamt01, Double zsubamt02, Double zsubamt03, Double zsubamt04,
			Double zsubamt05, Double zsubamt06, Double zsubamt07, Double zsubamt08, Double zsubamt09, Double zsubamt10,
			String reqnbcde, Double dishnrchg, Double dishrsusp, String trandesc, String rdocnum, String zupiid,
			String chqtype, String mbrno, String dpntno, Double jobno, String userprofile, String jobname,
			String datime,List<MapSqlParameterSource> list);
	
//	 String policyNo ,

//=============================================================================================================================================================================

	
	public String insertDiscrepancy (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertDiscrepancy(String prn, String status,String reason,String confirmationreceivedby, List<MapSqlParameterSource> list);
	
	//=============================================================================================================================================================================

	public String insertMasterChecklist (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterChecklist(String masterCode, String productCode,String applicationNo,
			String masterPolicyNo,String sourceCode,String assigneeCode,String masterName,
			String bankAccountNo,String bankName,String nmCode,String ifscCode,
			String callLogPolicyStatusIsFreelook,String callLogUnderRefundOfPremiums,String callLogUnderNewBusinessRefund,
			String freelookRefundOfPremiumLoanCancellation,String newBusinessRefund,String excessRefund,
			String surrender,String nocGivenByMasterForSurrenderAndFreelookOnly,String accountAuthenticationStatus,String accountAuthenticationDate,String nameAsPerBank,
			 String  nameMatch,List<MapSqlParameterSource> list);
	
	
	
	public String insertIcicilist (List<MapSqlParameterSource> paramList2, HttpSession s);

	public void insertIcicilist(String lanCode, String collectionAccountno,String product,List<MapSqlParameterSource> list);
	
	
	//=============================================================================================================================================================================

	public String insertMasterChecklistClaims (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterChecklistClaims(String masterCode, String productCode,String applicationNo,
			String masterPolicyNo,String sourceCode,String assigneeCode,String masterName,
			String bankAccountNo,String bankName,String nmCode,String ifscCode,
			String remarks,String accountAuthenticationstatus,String accountAuthenticationdate,
			String nameAsperBank,String nameMatch,String sPOC,List<MapSqlParameterSource> list);
	
//=============================================================================================================================================================================


	public String insertMasterCheckCode (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterCheckCode(String policynombrno, String policyno,String mbrno_dpntno,
			String mastercode,String subsidarycode,List<MapSqlParameterSource> list);
	
	//=============================================================================================================================================================================

	public String insertReOneRepoMis (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertReOneRepoMis(String policyNo, String 	lifeAsiaCompleteName,String accountNo,
			String ifscCode,String paymentReason,String uploadedBy,String uploadedOn,String bankBenName,
			String bankStatus,String bankRefNo,String statusRemark, String status,
			String bankrrn,String nameMatchPercentage,String nameMatched,List<MapSqlParameterSource> list);		
//=============================================================================================================================================================================

	public String insertIplReport (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertIplReport(String serialNo, String date, String chequeNo, String clientNo, String advisorNo,
            String beneficiaryName, String amount, String areaCode, String branch, String oldChequeNo,
            String address1, String address2, String address3, String city, String state,
            String pincode, String address4, String category, String cycle, String gross,
            String tds, String serviceTax, String netAmount, String debitAccountNo,
            String creditAccount, String date1, String ifscCode, String utrNo, String modeOfPay,
            String status, String batchNo, String paymentRefNo, String custRemarks,
            String userCreditReference, String creditNarration, List<MapSqlParameterSource> list);
	
//=============================================================================================================================================================================

	public String insertPrn(List<MapSqlParameterSource> paramList,HttpSession s);
	
	public void insertPrn(String prn,String status,String reason,String confirmationReceived ,List<MapSqlParameterSource> list);

//=============================================================================================================================================================================

	

	public String insertTds(List<MapSqlParameterSource> paramList,HttpSession s);
	
	public void insertTds(String prn,String status,List<MapSqlParameterSource> list);
	
	//=============================================================================================================================================================================

	public String insertMasterRequiredFile (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterRequiredFile(String prn, String chdrnum,String dependentNo,
			String memberNo,String policyNumber,String masterCode,String subsnum,List<MapSqlParameterSource> list);
	
	//=============================================================================================================================================================================

}
