package com.prodata.Payoutprocess.Service.impl;

import java.io.File;

import java.math.BigInteger;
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

//		[Policy_no],
//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF]");
		String sql = "INSERT INTO [payout].[dbo].[tbl_GrpAsiaSpoolGPAYPF] (\r\n"
				+ "    [PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL],\r\n"
				+ "    [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE],\r\n"
				+ "    [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01],\r\n"
				+ "    [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE],\r\n"
				+ "    [SINSTAMT], [APLNNO], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01],\r\n"
				+ "    [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09],\r\n"
				+ "    [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [FUND_AMOUNT], [BRANCHDESC], [BANKACCDSC], [REMITTYPE],\r\n"
				+ "    [RECDATE], [AUTHCODE], [COLLAMT], [MONIES_DATE], [PTRNEFF], [DESCR], [REGISTER], [BRHDESC], [BANKCODE], [STATCODE], [AREACDEMV],\r\n"
				+ "    [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04],\r\n"
				+ "    [NOTELINE05], [ZISOLNAME], [TDSTOT], [GROSS], [AGCLNTNUM], [ZMASTRCD], [LANNO], [FNDAMT], [BONUS_AMT], [SURRVAL], [STAXAMT], [GSVALUE],\r\n"
				+ "    [TAXAMT], [HSURVAL], [CHGFLAG], [ZTRANVAL], [VALIDFLAG], [VIP], [LOANVALUE], [TDTOT], [ZFLAG], [FLAG], [PFLAG], [RECPTDT], [PAYTYPE],\r\n"
				+ "    [ZORGAMT01], [ZORGAMT02], [ZORGAMT03], [ZORGAMT04], [ZORGAMT05], [ZORGAMT06], [ZORGAMT07], [ZORGAMT08], [ZORGAMT09], [SRCEBUS],\r\n"
				+ "    [RTAXIDNUM], [GRUPNUM], [CLTTYPE], [ANNAMNT], [SUMINS], [ZRTOPUSUM], [OCCDATE], [BNFAMT], [RISK_CESS_DATE], [LINSNAME], [PYMT],\r\n"
				+ "    [INSTPREM], [FLAGA], [ZSUBAMT01], [ZSUBAMT02], [ZSUBAMT03], [ZSUBAMT04], [ZSUBAMT05], [ZSUBAMT06], [ZSUBAMT07], [ZSUBAMT08], [ZSUBAMT09],\r\n"
				+ "    [ZSUBAMT10], [REQNBCDE], [DISHNRCHG], [DISHRSUSP], [TRANDESC], [RDOCNUM], [ZUPIID], [CHQTYPE], [MBRNO], [DPNTNO], [JOBNO], [USER_PROFILE],\r\n"
				+ "    [JOB_NAME], [DATIME],  [upl_date], [upl_name]\r\n"
				+ ") VALUES (\r\n"
				+ "    :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl,\r\n"
				+ "    :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone,\r\n"
				+ "    :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypedes, :agntnum, :aggivname, :agsurname, :agntad01,\r\n"
				+ "    :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossprem, :pmiscchg, :sduty, :asgnind, :cpdate,\r\n"
				+ "    :sinstamt, :aplnno, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01,\r\n"
				+ "    :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09,\r\n"
				+ "    :adsc10, :forAttOf, :netamt, :bankacckey, :ifsc, :bankkey, :bankdesc, :fundAmount, :branchdesc, :bankaccdsc, :remittype,\r\n"
				+ "    :recdate, :authcode, :collamt, :moniesDate, :ptrneff, :descr, :register, :brhdesc, :bankcode, :statcode, :areacdemv,\r\n"
				+ "    :cownnum, :asgnnum, :bnyclt, :prmdetails, :mlresind, :chdrstcdE, :noteline01, :noteline02, :noteline03, :noteline04,\r\n"
				+ "    :noteline05, :zisolname, :tdstot, :gross, :agclntnum, :zmastrcd, :lanno, :fndamt, :bonusAmt, :surrval, :staxamt, :gsvalue,\r\n"
				+ "    :taxamt, :hsurval, :chgflag, :ztranval, :validflag, :vip, :loanvalue, :tdtot, :zflag, :flag, :pflag, :recptdt, :paytype,\r\n"
				+ "    :zorgamt01, :zorgamt02, :zorgamt03, :zorgamt04, :zorgamt05, :zorgamt06, :zorgamt07, :zorgamt08, :zorgamt09, :srcebus,\r\n"
				+ "    :rtaxidnum, :grupnum, :clnttype, :annamnt, :sumins, :zrtopusum, :occdate, :bnfamt, :riskCessDate, :linsname, :pymt,\r\n"
				+ "    :instprem, :flaga, :zsubamt01, :zsubamt02, :zsubamt03, :zsubamt04, :zsubamt05, :zsubamt06, :zsubamt07, :zsubamt08, :zsubamt09,\r\n"
				+ "    :zsubamt10, :reqnbcde, :dishnrchg, :dishrsusp, :trandesc, :rdocnum, :zupiid, :chqtype, :mbrno, :dpntno, :jobno, :userprofile, :jobname,\r\n"
				+ "    :datime,  " + today +" ," + username + " )";
		
//		[Policy_no],
		return groupAsiaRepo.insertSpoolG(sql, paramList);
	}

	@Override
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
			String agclntnum, BigInteger zmastrcd, String lanno, Double fndamt, Double bonusAmt, Double surrval,
			Double staxamt, BigInteger gsvalue, Double taxamt, BigInteger hsurval, String chgflag, Double ztranval,
			String validflag, String vip, BigInteger loanvalue, Double tdtot, String zflag, String flag, String pflag,
			BigInteger recptdt, String paytype, Double zorgamt01, Double zorgamt02, Double zorgamt03, Double zorgamt04,
			Double zorgamt05, Double zorgamt06, Double zorgamt07, Double zorgamt08, Double zorgamt09,
			String srcebus, String rtaxidnum, String grupnum, String clnttype, BigInteger annamnt, BigInteger sumins,
			Double zrtopusum, BigInteger occdate, Double bnfamt, BigInteger riskCessDate, BigInteger linsname, Double pymt,
			BigInteger instprem, BigInteger flaga, Double zsubamt01, Double zsubamt02, Double zsubamt03, Double zsubamt04,
			Double zsubamt05, Double zsubamt06, Double zsubamt07, Double zsubamt08, Double zsubamt09, Double zsubamt10,
			String reqnbcde, Double dishnrchg, Double dishrsusp, String trandesc, String rdocnum, String zupiid,
			String chqtype, String mbrno, String dpntno, Double jobno, String userprofile, String jobname,
			String datime,  List<MapSqlParameterSource> paramList) {
//		String policyNo,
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
		param.addValue("bnyclt", bnyclt);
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
		param.addValue("validflag", validflag);
		param.addValue("vip", vip);
		param.addValue("loanvalue", loanvalue);
		param.addValue("tdtot", tdtot);
		param.addValue("zflag", zflag);
		param.addValue("flag", flag);
		param.addValue("pflag", pflag);
		param.addValue("recptdt", recptdt);
		param.addValue("paytype", paytype);
		param.addValue("zorgamt01", zorgamt01);
		param.addValue("zorgamt02", zorgamt02);
		param.addValue("zorgamt03", zorgamt03);
		param.addValue("zorgamt04", zorgamt04);
		param.addValue("zorgamt05", zorgamt05);
		param.addValue("zorgamt06", zorgamt06);
		param.addValue("zorgamt07", zorgamt07);
		param.addValue("zorgamt08", zorgamt08);
		param.addValue("zorgamt09", zorgamt09);
	    param.addValue("srcebus", srcebus);
		param.addValue("rtaxidnum", rtaxidnum);
		param.addValue("grupnum", grupnum);
		param.addValue("clnttype", clnttype);
		param.addValue("annamnt", annamnt);
		param.addValue("sumins", sumins);
		param.addValue("zrtopusum", zrtopusum);
		param.addValue("occdate", occdate);
		param.addValue("bnfamt", bnfamt);
		param.addValue("riskCessDate", riskCessDate);
		param.addValue("linsname", linsname);
		param.addValue("pymt", pymt);
		param.addValue("instprem", instprem);
		param.addValue("flaga", flaga);
		param.addValue("zsubamt01", zsubamt01);
		param.addValue("zsubamt02", zsubamt02);
		param.addValue("zsubamt03", zsubamt03);
		param.addValue("zsubamt04", zsubamt04);
		param.addValue("zsubamt05", zsubamt05);
		param.addValue("zsubamt06", zsubamt06);
		param.addValue("zsubamt07", zsubamt07);
		param.addValue("zsubamt08", zsubamt08);
		param.addValue("zsubamt09", zsubamt09);
		param.addValue("zsubamt10", zsubamt10);
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dishnrchg", dishnrchg);
		param.addValue("dishrsusp", dishrsusp);
		param.addValue("trandesc", trandesc);
		param.addValue("rdocnum", rdocnum);
		param.addValue("zupiid", zupiid);
		param.addValue("chqtype", chqtype);
		param.addValue("mbrno", mbrno);
		param.addValue("dpntno", dpntno);
		param.addValue("jobno", jobno);
		param.addValue("userprofile", userprofile);
		param.addValue("jobname", jobname);
		param.addValue("datime", datime);
//		param.addValue("policyNo", policyNo);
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

		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_GroupMasterChecklist]");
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
	
	
	

	@Override
	public String insertIcicilist(List<MapSqlParameterSource> paramList2, HttpSession s) {

		
		
		
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_GroupMasterChecklistICICI]");
		String sql = "insert into [payout].[dbo].[Tbl_GroupMasterChecklistICICI]([LANCode],[CollectionDisbursementAccountNo],[Product],[upl_date],[upl_name]) values "
				+ "(:lanCode,:collectionAccountno,:product,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklistICICI(sql, paramList2);
		
		
		
	
	}

	@Override
	public void insertIcicilist(String lanCode, String collectionAccountno, String product,
			List<MapSqlParameterSource> paramList2) {	
		MapSqlParameterSource param = new MapSqlParameterSource();
	param.addValue("lanCode", lanCode);
	param.addValue("collectionAccountno", collectionAccountno);
	param.addValue("product", product);
	paramList2.add(param);
	
}

	//===================================================================================================================================================================

	
	@Override
	public String insertMasterChecklistClaims(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMasterClaims]");
		String sql = "insert into [payout].[dbo].[tbl_GAMasterClaims]([Master_Code],[Product_Code],[Application_No],[Master_Policy],"
				+ "[Source_Code_Agent_Code],[Assignee_Code],[Master_NAME],[Bank_Account_No],[Bank_Name],[NM_Code],[IFSC_Code],"
				+ "[Remarks],[Account_Authentication_Status],[Account_Authentication_Date],[Name_As_per_Bank],[Name_Match],"
				+ "[SPOC],[upl_date],[upl_name]) values (:masterCode,:productCode,:applicationNo,:masterPolicyNo,:sourceCode,"
				+ ":assigneeCode,:masterName,:bankAccountNo,:bankName,:nmCode,:ifscCode,:remarks,"
				+ ":accountAuthenticationstatus,:accountAuthenticationdate,:nameAsperBank,:nameMatch,:sPOC,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterChecklistCliams(sql, paramList);
	}

	@Override
	public void insertMasterChecklistClaims(String masterCode, String productCode, String applicationNo,
			String masterPolicyNo, String sourceCode, String assigneeCode, String masterName, String bankAccountNo,
			String bankName, String nmCode, String ifscCode, String remarks, String accountAuthenticationstatus,
			String accountAuthenticationdate, String nameAsperBank, String nameMatch, String sPOC,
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
		param.addValue("remarks", remarks);
		param.addValue("accountAuthenticationstatus", accountAuthenticationstatus);
		param.addValue("accountAuthenticationdate", accountAuthenticationdate);
		param.addValue("nameAsperBank", nameAsperBank);
		param.addValue("nameMatch", nameMatch);
		param.addValue("sPOC", sPOC);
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
//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMisOneRs]");

		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaReOneRepoMis]([MasterCode],[ProductCode],[ApplicationNo],[MasterPolicy],[SourceCode_AgentCode],[AssigneeCode],"
				+ "[MasterName],[BankAccountNo],[BankName],[NMCode],[IFSCCode],[Remarks],[AccountAuthenticationStatus],[AccountAuthenticationDate],"
				+ "[NameAsPerBank],[NameMatch],[SPOC],[upl_date],[upl_name]) values "
				+ "(:policyNo,:lifeAsiaCompleteName,:accountNo,:ifscCode,:paymentReason,:uploadedBy,:uploadedOn,:bankBenName,"
				+ ":bankStatus,:bankRefNo,:statusRemark,:status,:bankrrn,:nameMatchPercentage,:nameMatched,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertReOne(sql, paramList);
	}

	@Override
	public void insertReOneRepoMis(String policyNo, String lifeAsiaCompleteName, String accountNo, String ifscCode,
			String paymentReason, String uploadedBy, String uploadedOn,String bankBenName,
			String bankStatus, String bankRefNo, String statusRemark, String status, String bankrrn,String nameMatchPercentage,String nameMatched ,List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("lifeAsiaCompleteName", lifeAsiaCompleteName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("paymentReason", paymentReason);
		param.addValue("uploadedBy", uploadedBy);
		param.addValue("uploadedOn", uploadedOn);
		param.addValue("bankBenName", bankBenName);
		param.addValue("bankStatus", bankStatus);
		param.addValue("bankRefNo", bankRefNo);
		param.addValue("statusRemark", statusRemark);
		param.addValue("status", status);
		param.addValue("bankrrn", bankrrn);
		param.addValue("nameMatchPercentage", nameMatchPercentage);
		param.addValue("nameMatched", nameMatched);
        paramList.add(param);
	}

//===================================================================================================================================================================

	@Override
	public String insertIplReport(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaIPLReport]");
		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaIPLReport]([SerialNo],[Date],[ChequeNo],[ClientNo],[AdvisorNo],[BeneficiaryName],[Amount],[AreaCode],[Branch],[OldChequeNo],[Address1],[Address2],[Address3],[City],[State],[Pincode],[Address4],[Category],[Cycle],[Gross],[TDS],[ServiceTax],[NetAmount],[DebitAccountNo],[CreditAccount],[Date1],[IFSCCode],[UTRNo],[ModeOfPay],[Status],[BatchNo],[PaymentRefNo],[CustRemarks],[UserCreditReference],[CreditNarration],[upl_date],[upl_name]) values "
				+ "(:serialNo,:date,:chequeNo,:clientNo,:advisorNo,:beneficiaryName,:amount,:areaCode,:branch,:oldChequeNo,"
				+ ":address1,:address2,:address3,:city,:state,:pincode,:address4,:category,:cycle,:gross,:tds,"
				+ ":serviceTax,:netAmount,:debitAccountNo,:creditAccount,:date1,:ifscCode,:utrNo,:modeOfPay,"
				+ ":status,:batchNo,:paymentRefNo,:custRemarks,:userCreditReference,:creditNarration,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterCode(sql, paramList);
	}

	@Override
	public void insertIplReport(String serialNo, String date, String chequeNo, String clientNo, String advisorNo,
			String beneficiaryName, String amount, String areaCode, String branch, String oldChequeNo, String address1,
			String address2, String address3, String city, String state, String pincode, String address4,
			String category, String cycle, String gross, String tds, String serviceTax, String netAmount,
			String debitAccountNo, String creditAccount, String date1, String ifscCode, String utrNo, String modeOfPay,
			String status, String batchNo, String paymentRefNo, String custRemarks, String userCreditReference,
			String creditNarration, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("serialNo", serialNo);
		param.addValue("date", date);
		param.addValue("chequeNo", chequeNo);
		param.addValue("clientNo", clientNo);
		param.addValue("advisorNo", advisorNo);
		param.addValue("beneficiaryName", beneficiaryName);
		param.addValue("amount", amount);
		param.addValue("areaCode", areaCode);
		param.addValue("branch", branch);
		param.addValue("oldChequeNo", oldChequeNo);
		param.addValue("address1", address1);
		param.addValue("address2", address2);
		param.addValue("address3", address3);
		param.addValue("city", city);
		param.addValue("state", state);
		param.addValue("pincode", pincode);
		param.addValue("address4", address4);
		param.addValue("category", category);
		param.addValue("cycle", cycle);
		param.addValue("gross", pincode);
		param.addValue("tds", address4);
		param.addValue("serviceTax", category);
		param.addValue("netAmount", netAmount);
		param.addValue("debitAccountNo", debitAccountNo);
		param.addValue("creditAccount", creditAccount);
		param.addValue("date1", date1);
		param.addValue("ifscCode", ifscCode);
		param.addValue("utrNo", utrNo);
		param.addValue("modeOfPay", modeOfPay);
		param.addValue("status", status);
		param.addValue("batchNo", batchNo);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("custRemarks", custRemarks);
		param.addValue("userCreditReference", userCreditReference);
		param.addValue("creditNarration", creditNarration);
	    paramList.add(param);
		
	}

//===================================================================================================================================================================

	@Override
	public String insertPrn(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaFinalRemark]");
		String sql = "insert into [payout].[dbo].[tbl_GroupAsiaFinalRemark]([Prn],[Status],[Reason],[confirmationReceived],[upl_date],[upl_name]) values "
				+ "(:prn,:status,:reason,:confirmationReceived,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertFinalRem(sql, paramList);
	}

	@Override
	public void insertPrn(String prn, String status,String reason,String confirmationReceived ,List<MapSqlParameterSource> paramList) {	
		MapSqlParameterSource param = new MapSqlParameterSource();
	param.addValue("prn", prn);
	param.addValue("status", status);
	param.addValue("reason", reason);
	param.addValue("confirmationReceived", confirmationReceived);
	paramList.add(param);
	
}

	//===================================================================================================================================================================

	@Override
	public String insertTds(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GroupAsiaIPLReport]");
		String sql = "insert into [payout].[dbo].[tbl_TDS]([Prn],[Status],[upl_date],[upl_name]) values "
				+ "(:prn,:status,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertFinalRem(sql, paramList);
	}

	@Override
	public void insertTds(String prn, String status, List<MapSqlParameterSource> paramList) {	
		MapSqlParameterSource param = new MapSqlParameterSource();
	param.addValue("prn", prn);
	param.addValue("status", status);
	paramList.add(param);
	
}
//===================================================================================================================================================================

	@Override
	public String insertMasterRequiredFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_GAMasterRequiredFile]");
		String sql = "insert into [payout].[dbo].[tbl_GAMasterRequiredFile]([PRN],[CHDRNUM],[DEPENDENT_NO],[MEMBER_NO],[Policy_number],[Master_code],[SUBSNUM],[upl_date],[upl_name]) values "
				+ "(:prn,:chdrnum,:dependentNo,:memberNo,:policyNumber,:masterCode,:subsnum,'" + today + "',('" + username + "'))";
		return groupAsiaRepo.insertMasterRequiredFile(sql, paramList);
	}

	@Override
	public void insertMasterRequiredFile(String prn, String chdrnum, String dependentNo, String memberNo,
			String policyNumber, String masterCode, String subsnum, List<MapSqlParameterSource> paramList) {	
		MapSqlParameterSource param = new MapSqlParameterSource();
	param.addValue("prn", prn);
	param.addValue("chdrnum", chdrnum);
	param.addValue("dependentNo", dependentNo);
	param.addValue("memberNo", memberNo);
	param.addValue("policyNumber", policyNumber);
	param.addValue("masterCode", masterCode);
	param.addValue("subsnum", subsnum);
	paramList.add(param);
	
}

	
//===================================================================================================================================================================



	public int uplMasterCode() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("//192.168.6.211/upload/GROUP ASIA Disbursal automation/Input");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Master Code")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = groupAsiaRepo.uplMasterFile(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;

}



}
