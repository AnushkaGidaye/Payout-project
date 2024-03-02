package com.prodata.Payoutprocess.Service;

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

	public void insertspool(String paydate, String authdate, String clntnum, String reqnno, String cheqno,
			String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypedes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String aplnno, String ptdate, String splindic, String mbnkref,
			String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netamt, String bankacckey, String ifsc, String bankkey, String bankdesc,
			String fundAmount, String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode,
			String collamt, String moniesDate, String ptrneff, String descr, String register, String brhdesc,
			String bankcode, String statcode, String areacdemv, String cownnum, String asgnnum, String bnycit,
			String prmdetails, String mlresind, String chdrstcdE, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String tdstot, String gross,
			String agclntnum, String zmastrcd, String lanno, String fndamt, String bonusAmt, String surrval,
			String staxamt, String gsvalue, String taxamt, String hsurval, String chgflag, String ztranval,
			String validflag, String vip, String loanvalue, String tdtot, String zflag, String flag, String pflag,
			String recptdt, String paytype, String zorgamt01, String zorgamt02, String zorgamt03, String zorgamt04,
			String zorgamt05, String zorgamt06, String zorgamt07, String zorgamt08, String zorgamt09, String zorgamt10,
			String srcebus, String rtaxidnum, String grupnum, String clnttype, String annamnt, String sumins,
			String zrtopusum, String occdate, String bnfamt, String riskCessDate, String linsname, String pymt,
			String instprem, String flaga, String zsubamt01, String zsubamt02, String zsubamt03, String zsubamt04,
			String zsubamt05, String zsubamt06, String zsubamt07, String zsubamt08, String zsubamt09, String zsubamt10,
			String reqnbcde, String dishnrchg, String dishrsusp, String trandesc, String rdocnum, String zupiid,
			String chqtype, String mbrno, String dpntno, String jobno, String userprofile, String jobname,
			String datime, String policyNo, String subsidaryCode, String masterCode, List<MapSqlParameterSource> list);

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
	
	//=============================================================================================================================================================================

	public String insertMasterCheckCode (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMasterCheckCode(String policynombrno, String policyno,String mbrno_dpntno,
			String mastercode,String subsidarycode,List<MapSqlParameterSource> list);
	
	//=============================================================================================================================================================================

	public String insertReOneRepoMis (List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertReOneRepoMis(String policyNo, String 	lifeAsiaCompleteName,String accountNo,
			String ifscCode,String paymentReason,String uploadedBy,String uploadedOn,String ibankUploadTime,
			String bankBenName,String bankStatus,String bankRefNo,String bankRemark, String nameMatchStatus,
			String finalStatus,String statusRemark,String finalStatusBy,String finalStatusTime,String ctrlMFlag,
			String utrNo,List<MapSqlParameterSource> list);																			
}
