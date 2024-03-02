package com.prodata.Payoutprocess.Service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaServiceImpl implements GroupAsiaService {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	@Override
	public String insertBoMaster(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GrpAsiaBoMaster]");
		String sql = "insert into [payout].[dbo].[tbl_GrpAsiaBoMaster](policy,MasterCode,upl_date,upl_name) values "
				+ "(:Policy,:masterCode,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertBoMaster(sql, paramList);
	}

	@Override
	public void insertBoMaster(String Policy, String masterCode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("Policy", Policy);
		param.addValue("masterCode", masterCode);
		paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertspool(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF]");
		String sql = "insert into [payout].[dbo].[tbl_GrpAsiaBoMaster]([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],"
				+ "[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],"
				+ "[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],"
				+ "[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],"
				+ "[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[APLNNO],[PTDATE],[SPLINDIC],[MBNKREF],"
				+ "[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],"
				+ "[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],"
				+ "[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[FUND_AMOUNT],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE]"
				+ ",[AUTHCODE],[COLLAMT],[MONIES_DATE],[PTRNEFF],[DESCR],[REGISTER],[BRHDESC],[BANKCODE],[STATCODE],[AREACDEMV],"
				+ "[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],"
				+ "[NOTELINE04],[NOTELINE05],[ZISOLNAME],[TDSTOT],[GROSS],[AGCLNTNUM],[ZMASTRCD],[LANNO],[FNDAMT],[BONUS_AMT],"
				+ "[SURRVAL],[STAXAMT],[GSVALUE],[TAXAMT],[HSURVAL],[CHGFLAG],[ZTRANVAL],[VALIDFLAG],[VIP],[LOANVALUE],[TDTOT],"
				+ "[ZFLAG],[FLAG],[PFLAG],[RECPTDT],[PAYTYPE],[ZORGAMT01],[ZORGAMT02],[ZORGAMT03],[ZORGAMT04],[ZORGAMT05],"
				+ "[ZORGAMT06],[ZORGAMT07],[ZORGAMT08],[ZORGAMT09],[ZORGAMT10],[SRCEBUS],[RTAXIDNUM],[GRUPNUM],[CLTTYPE],"
				+ "[ANNAMNT],[SUMINS],[ZRTOPUSUM],[OCCDATE],[BNFAMT],[RISK_CESS_DATE],[LINSNAME],[PYMT],[INSTPREM],[FLAGA],"
				+ "[ZSUBAMT01],[ZSUBAMT02],[ZSUBAMT03],[ZSUBAMT04],[ZSUBAMT05],[ZSUBAMT06],[ZSUBAMT07],[ZSUBAMT08],[ZSUBAMT09],"
				+ "[ZSUBAMT10],[REQNBCDE],[DISHNRCHG],[DISHRSUSP],[TRANDESC],[RDOCNUM],[ZUPIID],[CHQTYPE],[MBRNO],[DPNTNO],"
				+ "[JOBNO],[USER_PROFILE],[JOB_NAME],[DATIME],[Policy_no],[Subsidary_code],[Master_code],[upl_date],[upl_name]\r\n"
				+ ") values " + "(:paydate,:authdate,:clntnum,:reqnno,:cheqno,:payamt,:reqntype,:chdrnum,:ttmprcno,:salutl"
						+ ",:lgivname,:lsurname,:cltaddr01,:cltaddr02,:cltaddr03,:cltaddr04,:cltaddr05,:landmark,:cltpcode,:rmblphone"
						+ ",:stdhome01,:homeph01,:homeph02,:description,:cnttype,:ctypedes,:agntnum,:aggivname,:agsurname,:agntad01,"
						+ ":agntad02,:agntad03,:agntad04,:agntad05,:lndmark,:pcode,:grossprem,:pmiscchg,:sduty,:asgnind,:cpdate,"
						+ ":sinstamt,:aplnno,:ptdate,:splindic,:mbnkref,:rstaflag,:rinternet,:emailoff,:agstdhom01,:agstdhom02,:aghomeph01,"
						+ ":aghomeph02,:agemailoff,:pymtsurc,:adsc01,:adsc02,:adsc03,:adsc04,:adsc05,:adsc06,:adsc07,:adsc08,:adsc09,"
						+ ":adsc10,:forAttOf,:netamt,:bankacckey,:ifsc,:bankkey,:bankdesc,:fundAmount,:branchdesc,:bankaccdsc,:remittype,"
						+ ":recdate,:authcode,:collamt,:moniesDate,:ptrneff,:descr,:register,:brhdesc,:bankcode,:statcode,:areacdemv,"
						+ ":cownnum,:asgnnum,:bnycit,:prmdetails,:mlresind,:chdrstcdE,:noteline01,:noteline02,:noteline03,:noteline04,"
						+ ":noteline05,:zisolname,:tdstot,:gross,:agclntnum,:zmastrcd,:lanno,:fndamt,:bonusAmt,:surrval,:staxamt,:gsvalue"
						+ ",:taxamt,:hsurval,:chgflag,:ztranval,:validflag,:vip,:loanvalue,:tdtot,:zflag,:flag,:pflag,:recptdt,:paytype,"
						+ ":zorgamt01,:zorgamt02,:zorgamt03,:zorgamt04,:zorgamt05,:zorgamt06,:zorgamt07,:zorgamt08,:zorgamt09,:zorgamt10,"
						+ ":reqnbcde,:dishnrchg,:dishrsusp,:trandesc,:rdocnum,:zupiid,:chqtype,:mbrno,:dpntno,:jobno,:userprofile,:jobname,"
						+ ":datime,:policyNo,:subsidaryCode,:masterCode,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertBoMaster(sql, paramList);
	}

	@Override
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
			String datime, String policyNo, String subsidaryCode, String masterCode,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("paydate", paydate);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payamt", payamt);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("ttmprcno", ttmprcno);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cltaddr01", cltaddr01);
		param.addValue("cltaddr02", cltaddr02);
		param.addValue("cltaddr03", cltaddr03);
		param.addValue("cltaddr04", cltaddr04);
		param.addValue("cltaddr05", cltaddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltpcode", cltpcode);
		param.addValue("rmblphone", rmblphone);
		param.addValue("stdhome01", stdhome01);
		param.addValue("stdhome02", stdhome02);
		param.addValue("homeph01", homeph01);
		param.addValue("homeph02", homeph02);
		param.addValue("description", description);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("agntnum", agntnum);
		param.addValue("aggivname", aggivname);
		param.addValue("agsurname", agsurname);
		param.addValue("agntad01", agntad01);
		param.addValue("agntad02", agntad02);
		param.addValue("agntad03", agntad03);
		param.addValue("agntad04", agntad04);
		param.addValue("agntad05", agntad05);
		param.addValue("lndmark", lndmark);
		param.addValue("pcode", pcode);
		param.addValue("grossprem", grossprem);
		param.addValue("pmiscchg", pmiscchg);
		param.addValue("sduty", sduty);
		param.addValue("asgnind", asgnind);
		param.addValue("cpdate", cpdate);
		param.addValue("sinstamt", sinstamt);
		param.addValue("aplnno", aplnno);
		param.addValue("ptdate", ptdate);
		param.addValue("splindic", splindic);
		param.addValue("mbnkref", mbnkref);
		param.addValue("rstaflag", rstaflag);
		param.addValue("rinternet", rinternet);
		param.addValue("emailoff", emailoff);
		param.addValue("agstdhom01", agstdhom01);
		param.addValue("agstdhom02", agstdhom02);
		param.addValue("aghomeph01", aghomeph01);
		param.addValue("aghomeph02", aghomeph02);
		param.addValue("agemailoff", agemailoff);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("adsc01", adsc01);
		param.addValue("adsc02", adsc02);
		param.addValue("adsc03", adsc03);
		param.addValue("adsc04", adsc04);
		param.addValue("adsc05", adsc05);
		param.addValue("adsc06", adsc06);
		param.addValue("adsc07", adsc07);
		param.addValue("adsc08", adsc08);
		param.addValue("adsc09", adsc09);
		param.addValue("adsc10", adsc10);
		param.addValue("forAttOf", forAttOf);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankkey", bankkey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("fundAmount", fundAmount);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("collamt", collamt);
		param.addValue("moniesDate", moniesDate);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr", descr);
		param.addValue("register", register);
		param.addValue("brhdesc", brhdesc);
		param.addValue("bankcode", bankcode);
		param.addValue("statcode", statcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcdE", chdrstcdE);
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("agclntnum", agclntnum);
		param.addValue("zmastrcd", zmastrcd);
		param.addValue("lanno", lanno);
		param.addValue("fndamt", fndamt);
		param.addValue("bonusAmt", bonusAmt);
		param.addValue("surrval", surrval);
		param.addValue("staxamt", staxamt);
		param.addValue("gsvalue", gsvalue);
		param.addValue("taxamt", taxamt);
		param.addValue("hsurval", hsurval);
		param.addValue("chgflag", chgflag);
		param.addValue("ztranval", ztranval);

		paramList.add(param);

	}
//===================================================================================================================================================================

	@Override
	public String insertDiscrepancy(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_groupAsiaDiscrpancy]");
		String sql = "insert into [payout].[dbo].[tbl_groupAsiaDiscrpancy](PRN,Status,Reason,ConfirmationReceivedBy,upl_date,upl_name) values "
				+ "(:prn,:status,:reason,:confirmationreceivedby,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertDiscrpancy(sql, paramList);
	}

	@Override
	public void insertDiscrepancy(String prn, String status, String reason, String confirmationreceivedby,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prn", prn);
		param.addValue("status", status);
		param.addValue("reason", reason);
		param.addValue("confirmationreceivedby", confirmationreceivedby);
		paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertMasterChecklist(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_GroupMasterChecklist]");
		String sql = "insert into [payout].[dbo].[Tbl_GroupMasterChecklist]([MasterCode],[ProductCode],[ApplicationNo],[MasterPolicyNo],"
				+ "[SourceCode],[AssigneeCode],[MasterNAME],[BankAccountNo],[BankName],[NMCode],[IFSCcode],[PolicystatusFreelook],"
				+ "[CallLogUnderRefundPremiums],[CallLogNewBusinessRefund],[LoanCancellation],[NewBusinessRefund],[ExcessRefund],"
				+ "[Surrender],[NOCGivenMaster],[AccountAuthenticationStatus],[AccountAuthenticationDate],[NameAsperBank],[NameMatch],"
				+ "[upl_date],[upl_name]) values (:masterCode,:productCode,:applicationNo,:masterPolicyNo,:sourceCode,"
				+ ":assigneeCode,:masterName,:bankAccountNo,:bankName,:nmCode,:ifscCode,:callLogPolicyStatusIsFreelook,"
				+ ":callLogUnderRefundOfPremiums,:callLogUnderNewBusinessRefund,:freelookRefundOfPremiumLoanCancellation,:newBusinessRefund,"
				+ ":excessRefund,:surrender,:nocGivenByMasterForSurrenderAndFreelookOnly,:accountAuthenticationStatus,:accountAuthenticationDate"
				+ ",:nameAsPerBank,:nameMatch,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklist(sql, paramList);
	}

	@Override
	public void insertMasterChecklist(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccountNo,
			String bankName, String nmCode, String ifscCode, String callLogPolicyStatusIsFreelook,
			String callLogUnderRefundOfPremiums, String callLogUnderNewBusinessRefund,
			String freelookRefundOfPremiumLoanCancellation, String newBusinessRefund, String excessRefund,
			String surrender, String nocGivenByMasterForSurrenderAndFreelookOnly, String accountAuthenticationStatus,
			String accountAuthenticationDate, String nameAsPerBank, String nameMatch,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("masterCode", masterCode);
		param.addValue("productCode", productCode);
		param.addValue("applicationNo", applicationNo);
		param.addValue("masterPolicyNo", masterPolicyNo);
		param.addValue("sourceCode", sourceCode);
		param.addValue("assigneeCode", assigneeCode);
		param.addValue("masterName", masterName);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("bankName", bankName);
		param.addValue("nmCode", nmCode);
		param.addValue("ifscCode", ifscCode);
		param.addValue("callLogPolicyStatusIsFreelook", callLogPolicyStatusIsFreelook);
		param.addValue("callLogUnderRefundOfPremiums", callLogUnderRefundOfPremiums);
		param.addValue("callLogUnderNewBusinessRefund", callLogUnderNewBusinessRefund);
		param.addValue("freelookRefundOfPremiumLoanCancellation", freelookRefundOfPremiumLoanCancellation);
		param.addValue("newBusinessRefund", newBusinessRefund);
		param.addValue("excessRefund", excessRefund);
		param.addValue("surrender", surrender);
		param.addValue("nocGivenByMasterForSurrenderAndFreelookOnly", nocGivenByMasterForSurrenderAndFreelookOnly);
		param.addValue("accountAuthenticationStatus", accountAuthenticationStatus);
		param.addValue("accountAuthenticationDate", accountAuthenticationDate);
		param.addValue("nameAsPerBank", nameAsPerBank);
		param.addValue("nameMatch", nameMatch);
        paramList.add(param);
	}
	//===================================================================================================================================================================

	@Override
	public String insertMasterCheckCode(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_gruopAsiaMasterCode]");
		String sql = "insert into [payout].[dbo].[tbl_gruopAsiaMasterCode]([PolicyNo_MBRNO],[PolicyNo],[MBRNO_DPNTNO],[MasterCode],[SubsidaryCode],[upl_date],[upl_name]) values "
				+ "(:policynombrno,:policyno,:mbrno_dpntno,:mastercode,:subsidarycode,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterCode(sql, paramList);
	}

	@Override
	public void insertMasterCheckCode(String policynombrno, String policyno, String mbrno_dpntno, String mastercode,
			String subsidarycode, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policynombrno", policynombrno);
		param.addValue("policyno", policyno);
		param.addValue("mbrno_dpntno", mbrno_dpntno);
		param.addValue("mastercode", mastercode);
		param.addValue("subsidarycode", subsidarycode);
        paramList.add(param);
		
	}
//===================================================================================================================================================================

	@Override
	public String insertReOneRepoMis(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaReOneRepoMis]");
		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaReOneRepoMis]([POLICY_NO],[LIFE_ASIA_COMPLETE_NAME],"
				+ "[ACCOUNT_NO],[IFSC_CODE],[PAYMENT_REASON],[UPLOADED_BY],[UPLOADED_ON],[IBANK_UPLOAD_TIME],"
				+ "[BANK_BEN_NAME],[BANK_STATUS],[BANK_REF_NO],[BANK_REMARK],[NAME_MATCH_STATUS],[FINAL_STATUS],"
				+ "[STATUS_REMARK],[FINAL_STATUS_BY],[FINAL_STATUS_TIME],[CTRL_M_FLAG],[UTR_NO],[upl_date],[upl_name]) values "
				+ "(:policyNo,:lifeAsiaCompleteName,:accountNo,:ifscCode,:paymentReason,:uploadedBy,:uploadedOn,:ibankUploadTime"
				+ ",:bankBenName,:bankStatus,:bankRefNo,:bankRemark,:nameMatchStatus,:finalStatus,:statusRemark,:finalStatusBy,"
				+ ":finalStatusTime,:ctrlMFlag,:utrNo,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertDiscrpancy(sql, paramList);
	}

	@Override
	public void insertReOneRepoMis(String policyNo, String lifeAsiaCompleteName, String accountNo, String ifscCode,
			String paymentReason, String uploadedBy, String uploadedOn, String ibankUploadTime, String bankBenName,
			String bankStatus, String bankRefNo, String bankRemark, String nameMatchStatus, String finalStatus,
			String statusRemark, String finalStatusBy, String finalStatusTime, String ctrlMFlag, String utrNo,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("lifeAsiaCompleteName", lifeAsiaCompleteName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("paymentReason", paymentReason);
		param.addValue("uploadedBy", uploadedBy);
		param.addValue("uploadedOn", uploadedOn);
		param.addValue("ibankUploadTime", ibankUploadTime);
		param.addValue("bankBenName", bankBenName);
		param.addValue("bankStatus", bankStatus);
		param.addValue("bankRefNo", bankRefNo);
		param.addValue("bankRemark", bankRemark);
		param.addValue("nameMatchStatus", nameMatchStatus);
		param.addValue("finalStatus", finalStatus);
		param.addValue("statusRemark", statusRemark);
		param.addValue("finalStatusBy", finalStatusBy);
		param.addValue("finalStatusTime", finalStatusTime);
		param.addValue("ctrlMFlag", ctrlMFlag);
		param.addValue("utrNo", utrNo);
	    paramList.add(param);
	}
	




	//===================================================================================================================================================================

}
