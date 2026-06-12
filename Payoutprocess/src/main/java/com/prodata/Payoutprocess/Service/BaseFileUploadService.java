package com.prodata.Payoutprocess.Service;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

public interface BaseFileUploadService {

	public String insertbasicd04_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbasicd04_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);
	//--------------------------------------------------------------------------------------------------------------------------------------------
	

	public String insertbasicd_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbasicd_file(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);
	//--------------------------------------------------------------------------------------------------------------------------------------------

	public String insertbasicdepmfile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertBasicDepm(String contractno, String customerclientno, String custfullname, String policystatus,
			String applicationno, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertemp_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------
	public String insertonersdata(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertonersdata(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String ibankuploadtime, String bankbenename,
			String bankstatus, String bankrefno, String bankremark, String namematchstatus, String finalstatus,
			String statusremarks, String finalstatusby, String finalstatustime, List<MapSqlParameterSource> list);

	
	public String exeQuery();
	// -------------------------------------------------------------------------------------------------------------------------------------------
	
	public String insertsruonersdata(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void  insertsruonersdata(String policyno, String lifeasianame, String accountno, String ifsccode,
			String paymentreason, String uploadedby, String uploadedon, String bankbenename,
			String bankstatus, String bankrefno, String statusremarks, String finalstatus, String bankprn , 
			String namematchpercentage, String namematchstatus, List<MapSqlParameterSource> list);
		
	//  ------------------------------------------------------------------------------------------------------------------------------------------

	

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertpayout30_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayout30_file(String contractno, Date maturitydate, String type,String amount, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------
     String insertpayout_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayout_file(String contractno, Date maturitydate, String type,String amount, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertpayinpayout_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR1(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> list);

	public String insertpayinpayout_fileR2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	
	public String insertpayinpayout_fileR1T04(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR1T04(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> list);

	public String insertpayinpayout_fileR2T04(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2T04(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertglquery_fileR1(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> list);

	public String insertglquery_fileR2(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR2(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> list);

	public String insertglquery_fileR3(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR3(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	public String insertglquery_fileR4(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR4(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> list);

	public String insertglquery_fileR5(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR5(String clientnumber, String custfullname, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertAnnuityFile(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAnnuityFile(String contractno, String repNum, String ApplicationNo, String regPay,
			String nextPayDate, List<MapSqlParameterSource> list);

	// -------------------------------------------------------------------------------------------------------------------------------------------

	public String insertNmCodeList(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertNmCodeList(String ifscCode, String NM_Code, List<MapSqlParameterSource> list);

	public void insertAnnuityemp_file(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList);

	public String insertAnnuityemp_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1_Annuity(String contractno, String productcode, String statcode,
			String custindicato, String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1_Annuity(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR2_Annuity(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR2_Annuity(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertglquery_fileR3_Annuity(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR3_Annuity(List<MapSqlParameterSource> paramList2, HttpSession s);

	public void insertglquery_fileR4_Annuity(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR4_Annuity(List<MapSqlParameterSource> paramList3, HttpSession s);

	public void insertglquery_fileR5_Annuity(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4);

	public String insertglquery_fileR5_Annuity(List<MapSqlParameterSource> paramList4, HttpSession s);

	public void insertbasicd_file_Annuity(String contractno, String customerclientno, String custfullname,
			String policystatus, String applicationno, List<MapSqlParameterSource> paramList);

	public String insertbasicd_file_Annuity(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertAnnutiyIApayoutUpl(String contractNo, String seqno, String clntnum, String mandateRefNo,
			String reqntype, String effectiveDate, String currto, String bankAcc, String bankAccountNo, String crdtCard,
			String datefrm, String mandateStatus, String ddpayloc, String anncardno, String chgdte, String currCode,
			String description, String datime, String zinpusr, String createDate, String updateDate, String createdBy,
			String recordKey, List<MapSqlParameterSource> paramList);

	public String insertAnnutiyIApayoutUpl(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertAnnuity0430Upload(

			String seqNo, String payDate, String authDate, String clntnum,
			String reqnno, String cheqno, String payamt, String reqntype,
			String chdrnum, String ttmprcno,

			String salutl, String lgivname, String lsurname,
			String cltaddr01, String cltaddr02, String cltaddr03,
			String cltaddr04, String cltaddr05,

			String landmark, String cltpcode, String rmblphone,
			String stdhome01, String stdhome02, String homeph01, String homeph02,

			String description, String cnttype, String ctypedes,
			String agntnum, String aggivname, String agsurname,

			String agntad01, String agntad02, String agntad03,
			String agntad04, String agntad05, String lndmark, String pcode,

			String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

			String rstaFlag, String rinternet, String emailoff,
			String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
			String agemailoff, String pymtsurc,

			String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
			String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

			String forAttOf, String netamt, String bankacckey, String bankdesc,
			String bankkey, String ifsc, String branchdesc, String bankaccdsc,
			String remittype, String recdate, String authcode,

			String collamt, String fundAmount, String moniesDate, String ptrneff,
			String descr, String register, String brhdesc, String bankcode,
			String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,

			String prmdetails, String mlresind, String chdrstcdE,
			String noteline01, String noteline02, String noteline03,
			String noteline04, String noteline05,

			String zisolname, String createdBy, String createdOn,
			String modifiedBy, String modifiedOn,

			String autocheckStatus, String samplingStatus, String errorDetails,
			String samplingUserRemarks, String finalUserRemarks, String samplingErrorDetails,
			String flag1,

			String chequeNo, String tdstot, String gross,
			String totalFundValue, String bonusAmount, String surrenderCharge,
			String serviceTax, String surrenderValue, String taxDeducted,
			String surrenderValuePaid,

			String tofFlag, String tofValue, String validFlag,
			String vip, String custIndicator,

			String accntBalLnLo, String accntBalLpTr,
			String mwMwpTagging, String emTagging, String kTagging,
			String maxRecDate, String payType,

			String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
			String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
			String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

			String sob, String panNumber, String panFlag,
			String proposerClientType, String proposerClientId,

			String annualBasePremium, String sumAssured,
			String topupSumAssured, String rcd, String productCode,

			String elcBenefit, String elcValidTillDate,
			String elcNameOfLifeAssured,

			String totalPaymentReceived, String totalPremium,
			String lpTrFlag,

			String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
			String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
			String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
			String accntBalLpMu,

			String reqnbcde, String dependentNo,
			String memberNo, String policyAdminSystem,

			List<MapSqlParameterSource> paramList
			);
	
	public String insertAnnuity0430Upload(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertPolicyCallDescUpload(
	        String policyno,
	        String calldesc,
	        String recvdDateDateFormat,
	        List<MapSqlParameterSource> paramList);

	public String insertPolicyCallDescUpload(
	        List<MapSqlParameterSource> paramList,
	        HttpSession s);
	
	
	public void insertAnnuity0630Upload(

			String seqNo, String payDate, String authDate, String clntnum,
			String reqnno, String cheqno, String payamt, String reqntype,
			String chdrnum, String ttmprcno,

			String salutl, String lgivname, String lsurname,
			String cltaddr01, String cltaddr02, String cltaddr03,
			String cltaddr04, String cltaddr05,

			String landmark, String cltpcode, String rmblphone,
			String stdhome01, String stdhome02, String homeph01, String homeph02,

			String description, String cnttype, String ctypedes,
			String agntnum, String aggivname, String agsurname,

			String agntad01, String agntad02, String agntad03,
			String agntad04, String agntad05, String lndmark, String pcode,

			String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

			String rstaFlag, String rinternet, String emailoff,
			String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
			String agemailoff, String pymtsurc,

			String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
			String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

			String forAttOf, String netamt, String bankacckey, String bankdesc,
			String bankkey, String ifsc, String branchdesc, String bankaccdsc,
			String remittype, String recdate, String authcode,

			String collamt, String fundAmount, String moniesDate, String ptrneff,
			String descr, String register, String brhdesc, String bankcode,
			String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,

			String prmdetails, String mlresind, String chdrstcdE,
			String noteline01, String noteline02, String noteline03,
			String noteline04, String noteline05,

			String zisolname, String createdBy, String createdOn,
			String modifiedBy, String modifiedOn,

			String autocheckStatus, String samplingStatus, String errorDetails,
			String samplingUserRemarks, String finalUserRemarks, String samplingErrorDetails,
			String flag1,

			String chequeNo, String tdstot, String gross,
			String totalFundValue, String bonusAmount, String surrenderCharge,
			String serviceTax, String surrenderValue, String taxDeducted,
			String surrenderValuePaid,

			String tofFlag, String tofValue, String validFlag,
			String vip, String custIndicator,

			String accntBalLnLo, String accntBalLpTr,
			String mwMwpTagging, String emTagging, String kTagging,
			String maxRecDate, String payType,

			String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
			String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
			String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

			String sob, String panNumber, String panFlag,
			String proposerClientType, String proposerClientId,

			String annualBasePremium, String sumAssured,
			String topupSumAssured, String rcd, String productCode,

			String elcBenefit, String elcValidTillDate,
			String elcNameOfLifeAssured,

			String totalPaymentReceived, String totalPremium,
			String lpTrFlag,

			String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
			String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
			String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
			String accntBalLpMu,

			String reqnbcde, String dependentNo,
			String memberNo, String policyAdminSystem,

			List<MapSqlParameterSource> paramList
			);
	
	public String insertAnnuity0630Upload(List<MapSqlParameterSource> paramList, HttpSession s);


	public void insertAnnuity0930Upload(

			String seqNo, String payDate, String authDate, String clntnum,
			String reqnno, String cheqno, String payamt, String reqntype,
			String chdrnum, String ttmprcno,

			String salutl, String lgivname, String lsurname,
			String cltaddr01, String cltaddr02, String cltaddr03,
			String cltaddr04, String cltaddr05,

			String landmark, String cltpcode, String rmblphone,
			String stdhome01, String stdhome02, String homeph01, String homeph02,

			String description, String cnttype, String ctypedes,
			String agntnum, String aggivname, String agsurname,

			String agntad01, String agntad02, String agntad03,
			String agntad04, String agntad05, String lndmark, String pcode,

			String grossprem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,

			String rstaFlag, String rinternet, String emailoff,
			String agstdhom01, String agstdhom02, String aghomeph01, String aghomeph02,
			String agemailoff, String pymtsurc,

			String adsc01, String adsc02, String adsc03, String adsc04, String adsc05,
			String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,

			String forAttOf, String netamt, String bankacckey, String bankdesc,
			String bankkey, String ifsc, String branchdesc, String bankaccdsc,
			String remittype, String recdate, String authcode,

			String collamt, String fundAmount, String moniesDate, String ptrneff,
			String descr, String register, String brhdesc, String bankcode,
			String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,

			String prmdetails, String mlresind, String chdrstcdE,
			String noteline01, String noteline02, String noteline03,
			String noteline04, String noteline05,

			String zisolname, String createdBy, String createdOn,
			String modifiedBy, String modifiedOn,

			String autocheckStatus, String samplingStatus, String errorDetails,
			String samplingUserRemarks, String finalUserRemarks, String samplingErrorDetails,
			String flag1,

			String chequeNo, String tdstot, String gross,
			String totalFundValue, String bonusAmount, String surrenderCharge,
			String serviceTax, String surrenderValue, String taxDeducted,
			String surrenderValuePaid,

			String tofFlag, String tofValue, String validFlag,
			String vip, String custIndicator,

			String accntBalLnLo, String accntBalLpTr,
			String mwMwpTagging, String emTagging, String kTagging,
			String maxRecDate, String payType,

			String accntBalLpS, String accntBalLcAp, String accntBalLcCw,
			String accntBalLcOn, String accntBalLeBr, String accntBalLnLa,
			String accntBalLpEo, String accntBalLpFr, String accntBalLpPs,

			String sob, String panNumber, String panFlag,
			String proposerClientType, String proposerClientId,

			String annualBasePremium, String sumAssured,
			String topupSumAssured, String rcd, String productCode,

			String elcBenefit, String elcValidTillDate,
			String elcNameOfLifeAssured,

			String totalPaymentReceived, String totalPremium,
			String lpTrFlag,

			String accntBalLeRb, String accntBalLcAy, String accntBalLcAz,
			String accntBalLpPl, String accntBalLeHa, String accntBalLcPc,
			String accntBalLpHc, String accntBalLpDc, String accntBalLeBd,
			String accntBalLpMu,

			String reqnbcde, String dependentNo,
			String memberNo, String policyAdminSystem,

			List<MapSqlParameterSource> paramList
			);
	
	public String insertAnnuity0930Upload(List<MapSqlParameterSource> paramList, HttpSession s);
	
//	public void insertAnnuityCallDetails(
//	        String policyno,
//	        String calldesc,
//	        String recvdDateDateFormat,
//	        String callid,
//	        List<MapSqlParameterSource> paramList);
//
//	public String insertAnnuityCallDetails(
//	        List<MapSqlParameterSource> paramList,
//	        HttpSession s);
	public void insert_Annuity_Basefile(String chdrunm, String repNum, String applicationNo, String remark, String regPayRef ,
			String totalAmt, String remark2, String nextPayDate, List<MapSqlParameterSource> paramList);

	public String insert_Annuity_Basefile(List<MapSqlParameterSource> paramList, HttpSession s);

	
	// -------------------------------------------------------------------------------------------------------------------------------------------
	public void insertDeatchment(String policy, String type, String payoutDate, String callid,List<MapSqlParameterSource> paramList);

	public String insertDeatchment(List<MapSqlParameterSource> paramList, HttpSession s);
	
	// -------------------------------------------------------------------------------------------------------------------------------------------
	public void  insertMandateDetachmentRemarkUpl(String discrepancyReason, String reasonCodeNew,List<MapSqlParameterSource> paramList);

	public String insertMandateDetachmentRemarkUpl(List<MapSqlParameterSource> paramList, HttpSession s);
	
	
	
	public void  MandateDeatchmentApporvalUpl(String policyNo, String dueDate,String mandateDeatchmentCallID,String callDesc,String recvdDateDateFormat,String mandateDeatchmentIPRUconfrimationmailby,List<MapSqlParameterSource> paramList);

	public String MandateDeatchmentApporvalUpl(List<MapSqlParameterSource> paramList, HttpSession s);
	
	
	public void  NameMimsatchApporvalUpl(String policyNo, String dueDate,String nameMismatchipruRemark,String nameMismatchIPRUconfrimationmailby,List<MapSqlParameterSource> paramList);

	public String NameMimsatchApporvalUpl(List<MapSqlParameterSource> paramList, HttpSession s);
	
	
	// -------------------------------------------------------------------------------------------------------------------------------------------

	
	public void insertRepatConFile(String policy, String type, String payoutDate, String remark,String reason ,List<MapSqlParameterSource> paramList);

	public String insertRepatConFile(List<MapSqlParameterSource> paramList, HttpSession s);
	
	public void insertRepatConT180File( String dueDate,String policy, String applicationNo,String type, String amount, String mode,String finalRemark,String reason ,List<MapSqlParameterSource> paramList);

	public String insertRepatConT180File(List<MapSqlParameterSource> paramList, HttpSession s);
	



	public void insertbasicd_fileT30(String contractno, String customerclientno, String custfullname,
			String policystatus, String applicationno, List<MapSqlParameterSource> paramList);

	public String insertbasicd_fileT30(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1T30(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T30(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1T04(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T04(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR1T01(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T01(List<MapSqlParameterSource> paramList, HttpSession s);

	
	public void insertglquery_fileR2T30(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR2T30(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertglquery_fileR2T04(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR2T04(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertglquery_fileR2T01(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR2T01(List<MapSqlParameterSource> paramList1, HttpSession s);

	
	public void insertglquery_fileR3T30(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR3T30(List<MapSqlParameterSource> paramList2, HttpSession s);

	
	public void insertglquery_fileR3T01(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR3T01(List<MapSqlParameterSource> paramList2, HttpSession s);


	public void insertglquery_fileR3T04(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR3T04(List<MapSqlParameterSource> paramList2, HttpSession s);

	
	public void insertglquery_fileR4T30(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR4T30(List<MapSqlParameterSource> paramList3, HttpSession s);

	public void insertglquery_fileR4T01(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR4T01(List<MapSqlParameterSource> paramList3, HttpSession s);

	
	public void insertglquery_fileR4T04(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR4T04(List<MapSqlParameterSource> paramList3, HttpSession s);

	
	public void insertglquery_fileR5T01(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4);

	public String insertglquery_fileR5T01(List<MapSqlParameterSource> paramList4, HttpSession s);

	
	public void insertglquery_fileR5T30(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4);

	public String insertglquery_fileR5T30(List<MapSqlParameterSource> paramList4, HttpSession s);


	public void insertglquery_fileR5T04(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4);

	public String insertglquery_fileR5T04(List<MapSqlParameterSource> paramList4, HttpSession s);

	
	public void insertpayinpayout_fileR1T30(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR1T30(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2T30(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1);

	public String insertpayinpayout_fileR2T30(List<MapSqlParameterSource> paramList1, HttpSession s);
 
	
	
	
	public void insertpayinpayout_fileR1T01(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR1T01(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2T01(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1);

	public String insertpayinpayout_fileR2T01(List<MapSqlParameterSource> paramList1, HttpSession s);
 
 
	
	
	public void insertnameMisMarchIpru(String contractno, String applicationno, String payoutdate, String accountno,
			String ifsccode, String custname, String clientno, String onersname, String makersremark,
			String samplerremark, String ipruremark, List<MapSqlParameterSource> paramList);

	public String insertnameMisMarchIpru(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertemp_fileT3(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList);

	public String insertemp_fileT03(List<MapSqlParameterSource> paramList, HttpSession s);


	
	public void insertemp_fileT04(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList);

	public String insertemp_fileT04(List<MapSqlParameterSource> paramList, HttpSession s);

	
	public void insertemp_fileT90(String policyno, String callid, String calltype, String subtype, String calldesc,
			Date recvdate, List<MapSqlParameterSource> paramList);

	public String insertemp_fileT90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertbasicd_fileT90(String contractno, String customerclientno, String custfullname,
			String policystatus, String applicationno, List<MapSqlParameterSource> paramList);

	public String insertbasicd_fileT90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR4T90(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3);

	public String insertglquery_fileR4T90(List<MapSqlParameterSource> paramList3, HttpSession s);

	public void insertglquery_fileR1T90(String contractno, String productcode, String statcode, String custindicato,
			String deathdate, String srcebus, List<MapSqlParameterSource> paramList);

	public String insertglquery_fileR1T90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertglquery_fileR2T90(String contractno, String clntnum, String rolediscription,
			List<MapSqlParameterSource> paramList1);

	public String insertglquery_fileR2T90(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertglquery_fileR3T90(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList2);

	public String insertglquery_fileR3T90(List<MapSqlParameterSource> paramList2, HttpSession s);

	public void insertglquery_fileR5T90(String clientnumber, String custfullname,
			List<MapSqlParameterSource> paramList4);

	public String insertglquery_fileR5T90(List<MapSqlParameterSource> paramList4, HttpSession s);

	public void insertpayinpayout_fileR1T90(String contractno, String mandateref, String reqntype, String effdate,
			String bankacc, String bankaccno, String mandatestatus, List<MapSqlParameterSource> paramList);

	public String insertpayinpayout_fileR1T90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertpayinpayout_fileR2T90(String chdrnum, String bankacckey, String bankkey, String effdate,
			String mandatestatus, String mandateref, String facthous, String ifsc,
			List<MapSqlParameterSource> paramList1);

	public String insertpayinpayout_fileR2T90(List<MapSqlParameterSource> paramList1, HttpSession s);

	public void insertMandateDetach_file(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark, List<MapSqlParameterSource> paramList);

	public String insertMandateDetach_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMandateDetachExtra_file(String rowid, String contractno, String mop, String factoryHouse,
			String bankBranchCode, String ifscCode, String accno, String accType, String name, String amount,
			String type, String dispatchedBy, String branchName, String instruction, String gmid, String sasCode,
			String sasType, String jobType, String lotNo, String clientId, String processStep, String bankDetailRemark,
			String pmRemaRK, String mialt, String remark, String mndt, String status, String uid, String fileName,
			String ownerId, String cg20, String payoutrowId, String oldprn, String bankCode, String bankCode2,
			String clientrole, String bankName, String micr, String appNo, List<MapSqlParameterSource> paramList);

	public String insertMandateDetachExtra_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMandateAttach_fileT90(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark,
			List<MapSqlParameterSource> paramList);

	public String insertMandateAttach_fileT90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMandateDetachExtra_fileT90(String rowid, String contractno, String mop, String factoryHouse,
			String bankBranchCode, String ifscCode, String accno, String accType, String name, String amount,
			String type, String dispatchedBy, String branchName, String instruction, String gmid, String sasCode,
			String sasType, String jobType, String lotNo, String clientId, String processStep, String bankDetailRemark,
			String pmRemaRK, String mialt, String remark, String mndt, String status, String uid, String fileName,
			String ownerId, String cg20, String payoutrowId, String oldprn, String bankCode, String bankCode2,
			String clientrole, String bankName, String micr, String appNo, List<MapSqlParameterSource> paramList);

	public String insertMandateDetachExtra_fileT90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertDeatchmentT90(String policy, String type, String payoutDate, String callId,
			List<MapSqlParameterSource> paramList);

	public String insertDeatchmentT90(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertMandateAttachT90_file(String contractno, String mop, String factoryHouse, String bankBranchCode,
			String ifscCode, String accno, String accType, String name, String amount, String type, String dispatchedBy,
			String branchName, String instruction, String gmid, String sasCode, String sasType, String clientId,
			String bankDetailRemark, String pmRemaRK, String mialt, String remark,
			List<MapSqlParameterSource> paramList);

	public String insertMandateAttachT90_file(List<MapSqlParameterSource> paramList, HttpSession s);

	public void insertemail_file(String policyno, String callid, String calltype, String subtype, String calldesc, List<MapSqlParameterSource> paramList);

	public String insertemail_file(List<MapSqlParameterSource> paramList, HttpSession s);

	

	 
	 
}




 