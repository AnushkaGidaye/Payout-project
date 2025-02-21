package com.prodata.Payoutprocess.electroniDisbursalImpl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.electronicDisbursalRepo.ElectronicDisbursalFileUploadRepo;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;


@Service
public class UplDisbursalSpoolCasesFile implements ElectronicDisbursalFileUploadRepo {
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired	
	BaseFileUploadRepo electronicDisbursalFileUploadRepo;


	@Override
	public void uplElectornicDisbursalSpoolCases(String seqno, String paydate, String authdate, String clntnum,
			String reqnno, String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno,
			String salutl, String lgivname, String lsurname, String cltaddr01, String cltaddr02, String cltaddr03,
			String cltaddr04, String cltaddr05, String landmark, String cltpcode, String rmblphone, String stdhome01,
			String stdhome02, String homeph01, String homeph02, String description, String cnttype, String ctypedes,
			String agntnum, String aggivname, String agsurname, String agntad01, String agntad02, String agntad03,
			String agntad04, String agntad05, String lndmark, String pcode, String grossprem, String pmiscchg,
			String sduty, String asgnind, String cpdate, String sinstamt, String ptdate, String splindic,
			String mbnkref, String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02,
			String aghomeph01, String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02,
			String adsc03, String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09,
			String adsc10, String forattof, String netamt, String bankacckey, String bankdesc, String bankkey,
			String ifsc, String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode,
			String collamt, String fundamount, String moniesdate, String ptrneff, String descr, String register,
			String brhdesc, String bankcode, String areacdemv, String statcode, String cownnum, String asgnnum,
			String bnyclt, String prmdetails, String mlresind, String chdrstcde, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String createdby,
			String createdon, String modifiedby, String modifiedon, String autocheckstatus, String samplingstatus,
			String errordetails, String samplinguserremarks, String finaluserremarks, String samplingerrordetails,
			String flag1, String chequeno, String tdstot, String gross, String totalfundvalue, String bonusamount,
			String surrendercharge, String servicetax, String surrendervalue, String taxdeducted,
			String surrendervaluepaid, String tofflag, String tofvalue, String validflag, String vip,
			String custindicator, String accntballnlo, String accntballptr, String mwmwptagging, String emtagging,
			String ktagging, String maxrecdate, String paytype, String accntballps, String accntballcap,
			String accntballccw, String accntballcon, String accntballebr, String accntballnla, String accntballpeo,
			String accntballpfr, String accntballpps, String sob, String pannumber, String panflag,
			String proposerclienttype, String proposerclientid, String annualbasepremium, String sumassured,
			String topupsumassured, String rcd, String productcode, String elcbenefit, String elcvalidtilldate,
			String elcnameoflifeassured, String totalpaymentreceived, String totalpremium, String lptrflag,
			String accntballerb, String accntballcay, String accntballcaz, String accntballppl, String accntballeha,
			String accntballcpc, String accntballphc, String accntballpdc, String accntballebd, String accntballpmu,
			String reqnbcde,  String dependentNo,String memberNo,String policyAdminSystem,String spool,  String date,
			List<MapSqlParameterSource> list) {
//		 String benename, String count,
		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("seqno", seqno);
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
		param.addValue("forattof", forattof);
		param.addValue("netamt", netamt);
		param.addValue("bankacckey", bankacckey);
		param.addValue("bankdesc", bankdesc);
		param.addValue("bankkey", bankkey);
		param.addValue("ifsc", ifsc);
		param.addValue("branchdesc", branchdesc);
		param.addValue("bankaccdsc", bankaccdsc);
		param.addValue("remittype", remittype);
		param.addValue("recdate", recdate);
		param.addValue("authcode", authcode);
		param.addValue("collamt", collamt);
		param.addValue("fundamount", fundamount);
		param.addValue("moniesdate", moniesdate);
		param.addValue("ptrneff", ptrneff);
		param.addValue("descr", descr);
		param.addValue("register", register);
		param.addValue("brhdesc", brhdesc);
		param.addValue("bankcode", bankcode);
		param.addValue("areacdemv", areacdemv);
		param.addValue("statcode", statcode);
		param.addValue("cownnum", cownnum);
		param.addValue("asgnnum", asgnnum);
		param.addValue("bnyclt", bnyclt);
		param.addValue("prmdetails", prmdetails);
		param.addValue("mlresind", mlresind);
		param.addValue("chdrstcde", chdrstcde);
		param.addValue("noteline01", noteline01);
		param.addValue("noteline02", noteline02);
		param.addValue("noteline03", noteline03);
		param.addValue("noteline04", noteline04);
		param.addValue("noteline05", noteline05);
		param.addValue("zisolname", zisolname);
		param.addValue("createdby", createdby);
		param.addValue("createdon", createdon);
		param.addValue("modifiedby", modifiedby);
		param.addValue("modifiedon", modifiedon);
		param.addValue("autocheckstatus", autocheckstatus);
		param.addValue("samplingstatus", samplingstatus);
		param.addValue("errordetails", errordetails);
		param.addValue("samplinguserremarks", samplinguserremarks);
		param.addValue("finaluserremarks", finaluserremarks);
		param.addValue("samplingerrordetails", samplingerrordetails);
		param.addValue("flag1", flag1);
		param.addValue("chequeno", chequeno);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("totalfundvalue", totalfundvalue);
		param.addValue("bonusamount", bonusamount);
		param.addValue("surrendercharge", surrendercharge);
		param.addValue("servicetax", servicetax);
		param.addValue("surrendervalue", surrendervalue);
		param.addValue("taxdeducted", taxdeducted);
		param.addValue("surrendervaluepaid", surrendervaluepaid);
		param.addValue("tofflag", tofflag);
		param.addValue("tofvalue", tofvalue);
		param.addValue("validflag", validflag);
		param.addValue("vip", vip);
		param.addValue("custindicator", custindicator);
		param.addValue("accntballnlo", accntballnlo);
		param.addValue("accntballptr", accntballptr);
		param.addValue("mwmwptagging", mwmwptagging);
		param.addValue("emtagging", emtagging);
		param.addValue("ktagging", ktagging);
		param.addValue("maxrecdate", maxrecdate);
		param.addValue("paytype", paytype);
		param.addValue("accntballps", accntballps);
		param.addValue("accntballcap", accntballcap);
		param.addValue("accntballccw", accntballccw);
		param.addValue("accntballcon", accntballcon);
		param.addValue("accntballebr", accntballebr);
		param.addValue("accntballnla", accntballnla);
		param.addValue("accntballpeo", accntballpeo);
		param.addValue("accntballpfr", accntballpfr);
		param.addValue("accntballpps", accntballpps);
		param.addValue("sob", sob);
		param.addValue("pannumber", pannumber);
		param.addValue("panflag", panflag);
		param.addValue("proposerclienttype", proposerclienttype);
		param.addValue("proposerclientid", proposerclientid);
		param.addValue("annualbasepremium", annualbasepremium);
		param.addValue("sumassured", sumassured);
		param.addValue("topupsumassured", topupsumassured);
		param.addValue("rcd", rcd);
		param.addValue("productcode", productcode);
		param.addValue("elcbenefit", elcbenefit);
		param.addValue("elcvalidtilldate", elcvalidtilldate);
		param.addValue("elcnameoflifeassured", elcnameoflifeassured);
		param.addValue("totalpaymentreceived", totalpaymentreceived);
		param.addValue("totalpremium", totalpremium);
		param.addValue("lptrflag", lptrflag);
		param.addValue("accntballerb", accntballerb);
		param.addValue("accntballcay", accntballcay);
		param.addValue("accntballcaz", accntballcaz);
		param.addValue("accntballppl", accntballppl);
		param.addValue("accntballeha", accntballeha);
		param.addValue("accntballcpc", accntballcpc);
		param.addValue("accntballphc", accntballphc);
		param.addValue("accntballpdc", accntballpdc);
		param.addValue("accntballebd", accntballebd);
		param.addValue("accntballpmu", accntballpmu);
		param.addValue("reqnbcde", reqnbcde);
		param.addValue("dependentNo", dependentNo);
		param.addValue("memberNo", memberNo);
		param.addValue("policyAdminSystem", policyAdminSystem);
		param.addValue("spool", spool);
		param.addValue("date", date);
		list.add(param);

		// Add more parameters and their corresponding values here
	}

	@Override
	public void uplElectronicDisbursalCordysTotFile(String reqnno, String authdate, String clntnum, String payamt,
			String tdstot, String gross, String reqntype, String chdrnum, String lgivname, String lsurname,
			String cnttype, String ctypedes, String pymtsurc, String paymentrefno, String paymentstatus, String paytype,
			String samplingstatus, String exceptionstatus, String pickedfordisbursal, String disbursaldate,
			String dmsbaseuploadflag, String dmsdisbursaluploadflag, String dmsrejectionuploadflag,
			String dmsreverseuploadflag, String dmsairwayuploadflag, String reversalstatus, String reversalprn,
			String spaarccallstatus, String bankpaytype, String chequesortingseq, String disbursalfinalstatus,
			String bankacckey, String rejectionreason, String sequenceno, String exceptionremarks,
			String samplingremark, String count, String uplname, String prnflag, String upldate, String countprn,
			String flag, List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();

		param.addValue("reqnno", reqnno);
		param.addValue("authdate", authdate);
		param.addValue("clntnum", clntnum);
		param.addValue("payamt", payamt);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("reqntype", reqntype);
		param.addValue("chdrnum", chdrnum);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("pymtsurc", pymtsurc);
		param.addValue("paymentrefno", paymentrefno);
		param.addValue("paymentstatus", paymentstatus);
		param.addValue("paytype", paytype);
		param.addValue("samplingstatus", samplingstatus);
		param.addValue("exceptionstatus", exceptionstatus);
		param.addValue("pickedfordisbursal", pickedfordisbursal);
		param.addValue("disbursaldate", disbursaldate);
		param.addValue("dmsbaseuploadflag", dmsbaseuploadflag);
		param.addValue("dmsdisbursaluploadflag", dmsdisbursaluploadflag);
		param.addValue("dmsrejectionuploadflag", dmsrejectionuploadflag);
		param.addValue("dmsreverseuploadflag", dmsreverseuploadflag);
		param.addValue("dmsairwayuploadflag", dmsairwayuploadflag);
		param.addValue("reversalstatus", reversalstatus);
		param.addValue("reversalprn", reversalprn);
		param.addValue("spaarccallstatus", spaarccallstatus);
		param.addValue("bankpaytype", bankpaytype);
		param.addValue("chequesortingseq", chequesortingseq);
		param.addValue("disbursalfinalstatus", disbursalfinalstatus);
		param.addValue("bankacckey", bankacckey);
		param.addValue("rejectionreason", rejectionreason);
		param.addValue("sequenceno", sequenceno);
		param.addValue("exceptionremarks", exceptionremarks);
		param.addValue("samplingremark", samplingremark);
		param.addValue("count", count);
		param.addValue("uplname", uplname);
		param.addValue("prnflag", prnflag);
		param.addValue("upldate", upldate);
		param.addValue("countprn", countprn);
		param.addValue("flag", flag);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalBankRejectionFile(String todaysDate, String receivedDate, String agingTat,
			String date, String beneficiryName, String amount, String utrNo, String modeofPay, String status,
			String batchNo, String paymentrefno, String usercreditreferenc, String remarks, String utrNo1,
			List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("todaysDate", todaysDate);
		param.addValue("receivedDate", receivedDate);
		param.addValue("agingTat", agingTat);
		param.addValue("date", date);
		param.addValue("beneficiryName", beneficiryName);
		param.addValue("amount", amount);
		param.addValue("utrNo", utrNo);
		param.addValue("modeofPay", modeofPay);
		param.addValue("status", status);
		param.addValue("batchNo", batchNo);
		param.addValue("paymentrefno", paymentrefno);
		param.addValue("usercreditreferenc", usercreditreferenc);
		param.addValue("remarks", remarks);
		param.addValue("utrNo1", utrNo1);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalCancellation(String serialno, String date, String chequeno, String cleintno,
			String advisorno, String beneficiryname, String amount, String areacode, String branch, String oldchequeno,
			String address1, String address2, String address3, String city, String state, String pincode,
			String address4, String category, String cycle, String gross, String tds, String servicetax,
			String netamount, String date1, String creditaccount, String ifsccode, String utrno, String modeofpay,
			String status, String batchno, String paymentrefno, String prnnodebitnarrationreferanceno,
			String usercreditreferenc, String debitaccountno, String prn, String reciveddate,
			List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("serialno", serialno);
		param.addValue("date", date);
		param.addValue("chequeno", chequeno);
		param.addValue("cleintno", cleintno);
		param.addValue("advisorno", advisorno);
		param.addValue("beneficiryname", beneficiryname);
		param.addValue("amount", amount);
		param.addValue("areacode", areacode);
		param.addValue("branch", branch);
		param.addValue("oldchequeno", oldchequeno);
		param.addValue("address1", address1);
		param.addValue("address2", address2);
		param.addValue("address3", address3);
		param.addValue("city", city);
		param.addValue("state", state);
		param.addValue("pincode", pincode);
		param.addValue("address4", address4);
		param.addValue("category", category);
		param.addValue("cycle", cycle);
		param.addValue("gross", gross);
		param.addValue("tds", tds);
		param.addValue("servicetax", servicetax);
		param.addValue("netamount", netamount);
		param.addValue("date1", date1);
		param.addValue("creditaccount", creditaccount);
		param.addValue("ifsccode", ifsccode);
		param.addValue("utrno", utrno);
		param.addValue("modeofpay", modeofpay);
		param.addValue("status", status);
		param.addValue("batchno", batchno);
		param.addValue("paymentrefno", paymentrefno);
		param.addValue("prnnodebitnarrationreferanceno", prnnodebitnarrationreferanceno);
		param.addValue("usercreditreferenc", usercreditreferenc);
		param.addValue("debitaccountno", debitaccountno);
		param.addValue("prn", prn);
		param.addValue("reciveddate", reciveddate);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalInstrumentIssuedReport(String serialno, String date, String chequeno,
			String cleintno, String advisorno, String beneficiryname, String amount, String areacode, String branch,
			String oldchequeno, String address1, String address2, String address3, String city, String state,
			String pincode, String address4, String category, String cycle, String gross, String tds, String servicetax,
			String netamount, String debitaccountno, String creditaccount, String date1, String ifsccode, String utrno,
			String modeofpay, String status, String batchno, String paymentrefno, String custremarks,
			String usercreditreference, String prn, String cmsno, List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("serialno", serialno);
		param.addValue("date", date);
		param.addValue("chequeno", chequeno);
		param.addValue("cleintno", cleintno);
		param.addValue("advisorno", advisorno);
		param.addValue("beneficiryname", beneficiryname);
		param.addValue("amount", amount);
		param.addValue("areacode", areacode);
		param.addValue("branch", branch);
		param.addValue("oldchequeno", oldchequeno);
		param.addValue("address1", address1);
		param.addValue("address2", address2);
		param.addValue("address3", address3);
		param.addValue("city", city);
		param.addValue("state", state);
		param.addValue("pincode", pincode);
		param.addValue("address4", address4);
		param.addValue("category", category);
		param.addValue("cycle", cycle);
		param.addValue("gross", gross);
		param.addValue("tds", tds);
		param.addValue("servicetax", servicetax);
		param.addValue("netamount", netamount);
		param.addValue("debitaccountno", debitaccountno);
		param.addValue("creditaccount", creditaccount);
		param.addValue("date1", date1);
		param.addValue("ifsccode", ifsccode);
		param.addValue("utrno", utrno);
		param.addValue("modeofpay", modeofpay);
		param.addValue("status", status);
		param.addValue("batchno", batchno);
		param.addValue("paymentrefno", paymentrefno);
		param.addValue("custremarks", custremarks);
		param.addValue("usercreditreference", usercreditreference);
		param.addValue("prn", prn);
		param.addValue("cmsno", cmsno);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalNotepadFile(String beneficiaryname, String paymentamount, String paymentdate,
			String payablelocation, String printlocation, String paytype, String beneaddress1, String beneaddress2,
			String beneaddress3, String creditaccno, String ifsccode, String debitaccno, String creditnarration,
			String emailid, String prnno, String leinumber, String disgen1, List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("beneficiaryname", beneficiaryname);
		param.addValue("paymentamount", paymentamount);
		param.addValue("paymentdate", paymentdate);
		param.addValue("payablelocation", payablelocation);
		param.addValue("printlocation", printlocation);
		param.addValue("paytype", paytype);
		param.addValue("beneaddress1", beneaddress1);
		param.addValue("beneaddress2", beneaddress2);
		param.addValue("beneaddress3", beneaddress3);
		param.addValue("creditaccno", creditaccno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("debitaccno", debitaccno);
		param.addValue("creditnarration", creditnarration);
		param.addValue("emailid", emailid);
		param.addValue("prnno", prnno);
		param.addValue("leinumber", leinumber);
		param.addValue("disgen1", disgen1);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalWebReversalFile(String date, String month, String benfcname, String prn,
			String countif, String policyno, String countifg, String amount, String netamt, String tdsamt,
			String clientno, String paymenttype, String postdate, String reqntype, String ddpayloc, String micr,
			String bankacckey, String countifr, String gateway, String reason, String remarks, String status,
			String receiptno, String chequetype, String receiptpassedon, String cancelreceiptno,
			String receiptcancellation, String ibkuploadfile, String debitdate, String arnno, String remark,
			String applicationno, String finalremark, String reversalstatus, String authcode, String modeofrefund,
			String refundmessage, String remarkal, String refunddate, String tilldate, String ageing,
			String reconstatus, String knockoffda, List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("month", month);
		param.addValue("benfcname", benfcname);
		param.addValue("prn", prn);
		param.addValue("countif", countif);
		param.addValue("policyno", policyno);
		param.addValue("countifg", countifg);
		param.addValue("amount", amount);
		param.addValue("netamt", netamt);
		param.addValue("tdsamt", tdsamt);
		param.addValue("clientno", clientno);
		param.addValue("paymenttype", paymenttype);
		param.addValue("postdate", postdate);
		param.addValue("reqntype", reqntype);
		param.addValue("ddpayloc", ddpayloc);
		param.addValue("micr", micr);
		param.addValue("bankacckey", bankacckey);
		param.addValue("countifr", countifr);
		param.addValue("gateway", gateway);
		param.addValue("reason", reason);
		param.addValue("remarks", remarks);
		param.addValue("status", status);
		param.addValue("receiptno", receiptno);
		param.addValue("chequetype", chequetype);
		param.addValue("receiptpassedon", receiptpassedon);
		param.addValue("cancelreceiptno", cancelreceiptno);
		param.addValue("receiptcancellation", receiptcancellation);
		param.addValue("ibkuploadfile", ibkuploadfile);
		param.addValue("debitdate", debitdate);
		param.addValue("arnno", arnno);
		param.addValue("remark", remark);
		param.addValue("applicationno", applicationno);
		param.addValue("finalremark", finalremark);
		param.addValue("reversalstatus", reversalstatus);
		param.addValue("authcode", authcode);
		param.addValue("modeofrefund", modeofrefund);
		param.addValue("refundmessage", refundmessage);
		param.addValue("remarkal", remarkal);
		param.addValue("refunddate", refunddate);
		param.addValue("tilldate", tilldate);
		param.addValue("ageing", ageing);
		param.addValue("reconstatus", reconstatus);
		param.addValue("knockoffda", knockoffda);
		list.add(param);

	}

	@Override
	public void uplElectronicDisbursalNatureOfRefund(String type, String paytype, String natureofrefund, String vendor,String ownership,
			List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("type", type);
		param.addValue("paytype", paytype);
		param.addValue("natureofrefund", natureofrefund);
		param.addValue("vendor", vendor);
		param.addValue("ownership", ownership);
       list.add(param);

	}

 
	 
	
	
	
	
	

}