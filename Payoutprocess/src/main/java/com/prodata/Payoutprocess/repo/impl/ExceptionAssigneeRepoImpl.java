package com.prodata.Payoutprocess.repo.impl;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ExceptionAssigneeFileRepo;

@Service
public class ExceptionAssigneeRepoImpl implements ExceptionAssigneeFileRepo {

	@Override
	public void fileTotElectronic(String date, String customerName, String prn, String contractNo, String grossAmount,
			String netAmt, String tdsAmt, String clientId, String reqnType, String paymentReason, String natureOfRefund,
			String payDate, String authDate, String disbursalDate, String statusDecision, String remarks,
			String bankRejection, String productCode, String productName, String utrnNoSequenceNumber,
			String finalRemark, String descr, String spoolName, String mbnkref, String agntnum, String spoolNameZ,
			String xx, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("customerName", customerName);
		param.addValue("prn", prn);
		param.addValue("contractNo", contractNo);
		param.addValue("grossAmount", grossAmount);
		param.addValue("netAmt", netAmt);
		param.addValue("tdsAmt", tdsAmt);
		param.addValue("clientId", clientId);
		param.addValue("reqnType", reqnType);
		param.addValue("paymentReason", paymentReason);
		param.addValue("natureOfRefund", natureOfRefund);
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("disbursalDate", disbursalDate);
		param.addValue("statusDecision", statusDecision);
		param.addValue("remarks", remarks);
		param.addValue("bankRejection", bankRejection);
		param.addValue("productCode", productCode);
		param.addValue("productName", productName);
		param.addValue("utrnNoSequenceNumber", utrnNoSequenceNumber);
		param.addValue("finalRemark", finalRemark);
		param.addValue("descr", descr);
		param.addValue("spoolName", spoolName);
		param.addValue("mbnkref", mbnkref);
		param.addValue("agntnum", agntnum);
		param.addValue("spoolNameZ", spoolNameZ);
		param.addValue("xx", xx);
		list.add(param);

	}

	@Override
	public void fileTotCheque(String date, String customerName, String prnNo, String contractNo, String productCode,
			String paymentAmount, String netAmt, String tdsAmount, String clientNo, String paymentType,
			String paymentReason, String natureOfRefund, String paydate, String authDate, String lanNo, String agentID,
			String printingDate, String chequeNo, String wastageChequeNo, String dispatchDate, String branchName,
			String branchcode, String finalDecision, String finalDestination, String Courier, String ref,
			String pickupDate, String airwayBillNumber, String status, String standardRemarks,String instructions,
			List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("customerName", customerName);
		param.addValue("prnNo", prnNo);
		param.addValue("contractNo", contractNo);
		param.addValue("productCode", productCode);
		param.addValue("paymentAmount", paymentAmount);
		param.addValue("netAmt", netAmt);
		param.addValue("tdsAmount", tdsAmount);
		param.addValue("clientNo", clientNo);
		param.addValue("paymentType", paymentType);
		param.addValue("paymentReason", paymentReason);
		param.addValue("natureOfRefund", natureOfRefund);
		param.addValue("paydate", paydate);
		param.addValue("authDate", authDate);
		param.addValue("lanNo", lanNo);
		param.addValue("agentID", agentID);
		param.addValue("printingDate", printingDate);
		param.addValue("chequeNo", chequeNo);
		param.addValue("wastageChequeNo", wastageChequeNo);
		param.addValue("dispatchDate", dispatchDate);
		param.addValue("branchName", branchName);
		param.addValue("branchcode", branchcode);
		param.addValue("finalDecision", finalDecision);
		param.addValue("finalDestination", finalDestination);
		param.addValue("Courier", Courier);
		param.addValue("ref", ref);
		param.addValue("pickupDate", pickupDate);
		param.addValue("airwayBillNumber", airwayBillNumber);
		param.addValue("status", status);
		param.addValue("standardRemarks", standardRemarks);
		param.addValue("instructions", instructions);
		list.add(param);

	}

	@Override
	public void fileMwpaBo(String clientNumber, String custFullName, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientNumber", clientNumber);
		param.addValue("custFullName", custFullName);
		list.add(param);
	}

	@Override
	public void fileFinopsPayoutClosureMIS(String recvdDate, String callType, String subtype, String ownerWiseSubtypes,
			String callCategory, String regulatoryTAT, String callId, String policyNo, String owner, String callSource,
			String location1, String state, String callDesc, String custId, String applicationNo, String callStatus,
			String todaysDate, String recvdby, String prodcode, String pdOwnership, String ownership,
			String standardRemark, String camsRemark, String finalRemark, String days, String ageing1, String hold,
			String holdReason, String channelDescription9, List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("recvdDate", recvdDate);
		param.addValue("callType", callType);
		param.addValue("subtype", subtype);
		param.addValue("ownerWiseSubtypes", ownerWiseSubtypes);
		param.addValue("callCategory", callCategory);
		param.addValue("regulatoryTAT", regulatoryTAT);
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("owner", owner);
		param.addValue("callSource", callSource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("callDesc", callDesc);
		param.addValue("custId", custId);
		param.addValue("applicationNo", applicationNo);
		param.addValue("callStatus", callStatus);
		param.addValue("todaysDate", todaysDate);
		param.addValue("recvdby", recvdby);
		param.addValue("prodcode", prodcode);
		param.addValue("pdOwnership", pdOwnership);
		param.addValue("ownership", ownership);
		param.addValue("standardRemark", standardRemark);
		param.addValue("camsRemark", camsRemark);
		param.addValue("finalRemark", finalRemark);
		param.addValue("days", days);
		param.addValue("ageing1", ageing1);
		param.addValue("hold", hold);
		param.addValue("holdReason", holdReason);
		param.addValue("channelDescription9", channelDescription9);
		list.add(param);

	}

	@Override
	public void fileAssigneeBO(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("assigneeId", assigneeId);
		param.addValue("assigneeName", assigneeName);
		param.addValue("clientNumber", clientNumber);
		param.addValue("policyStatus", policyStatus);
		param.addValue("suspenseAmount", suspenseAmount);
		param.addValue("custFullName", custFullName);
		param.addValue("custIndicator", custIndicator);
		param.addValue("dateOfDeath", dateOfDeath);
		list.add(param);
	}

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
			String reqnbcde, String flag, String count, String benename, String spool, String date,
			List<MapSqlParameterSource> list) {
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
		param.addValue("flag", flag);
		param.addValue("count", count);
		param.addValue("benename", benename);
		param.addValue("spool", spool);
		param.addValue("date", date);
		list.add(param);

	}

	@Override
	public void uplBulkSingleExptProcessing(String prnNo, String policyNo, String clientNo, String exceptionName,
			String exceptionStatus, String exceptionError, String vendorId, String payAmt, String clntNum,
			String reqnType, String pymtSurc, String payType, String maxRecDate, String cownNum, String agntNum,
			String bankAccKey, String bankDesc, String ifsc, String salutl, String lgivname, String lsurname,
			String bnyclt, String cnttype, String ctypedes, String custIndicator, String descr, String accntBalLpEo,
			String accntBalLpPs, String accntBalLpS, String accntBalLpMu, String accntBalLnLo, String accntBalLcAp,
			String accntBalLcOn, String accntBalLeBr, String accntBalLcCw, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("prnNo", prnNo);
		param.addValue("policyNo", policyNo);
		param.addValue("clientNo", clientNo);
		param.addValue("exceptionName", exceptionName);
		param.addValue("exceptionStatus", exceptionStatus);
		param.addValue("exceptionError", exceptionError);
		param.addValue("vendorId", vendorId);
		param.addValue("payAmt", payAmt);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnType", reqnType);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("payType", payType);
		param.addValue("maxRecDate", maxRecDate);
		param.addValue("cownNum", cownNum);
		param.addValue("agntNum", agntNum);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("ifsc", ifsc);
		param.addValue("salutl", salutl);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("bnyclt", bnyclt);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("custIndicator", custIndicator);
		param.addValue("descr", descr);
		param.addValue("accntBalLpEo", accntBalLpEo);
		param.addValue("accntBalLpPs", accntBalLpPs);
		param.addValue("accntBalLpS", accntBalLpS);
		param.addValue("accntBalLpMu", accntBalLpMu);
		param.addValue("accntBalLnLo", accntBalLnLo);
		param.addValue("accntBalLcAp", accntBalLcAp);
		param.addValue("accntBalLcOn", accntBalLcOn);
		param.addValue("accntBalLeBr", accntBalLeBr);
		param.addValue("accntBalLcCw", accntBalLcCw);
		list.add(param);

	}

	@Override
	public void fileCordysTOT(String reqnNo, String authDate, String clntNum, String payAmt, String tdsTot,
			String gross, String reqnType, String chdrNum, String lgivname, String lsurname, String cnttype,
			String ctypedes, String pymtSurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String pickedForDisbursal, String disbursalDate,
			String dmsBaseUploadFlag, String dmsDisbursalUploadFlag, String dmsRejectionUploadFlag,
			String dmsReverseUploadFlag, String dmsAirwayUploadFlag, String reversalStatus, String reversalPrn,
			String spaarcCallStatus, String bankPaytype, String chequeSortingSeq, String disbursalFinalStatus,
			String bankAccKey, String rejectionReason, String sequenceNo, String exceptionRemarks,
			String samplingRemark, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("reqnNo", reqnNo);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("payAmt", payAmt);
		param.addValue("tdsTot", tdsTot);
		param.addValue("gross", gross);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("lgivname", lgivname);
		param.addValue("lsurname", lsurname);
		param.addValue("cnttype", cnttype);
		param.addValue("ctypedes", ctypedes);
		param.addValue("pymtSurc", pymtSurc);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("paymentStatus", paymentStatus);
		param.addValue("payType", payType);
		param.addValue("samplingStatus", samplingStatus);
		param.addValue("exceptionStatus", exceptionStatus);
		param.addValue("pickedForDisbursal", pickedForDisbursal);
		param.addValue("disbursalDate", disbursalDate);
		param.addValue("dmsBaseUploadFlag", dmsBaseUploadFlag);
		param.addValue("dmsDisbursalUploadFlag", dmsDisbursalUploadFlag);
		param.addValue("dmsRejectionUploadFlag", dmsRejectionUploadFlag);
		param.addValue("dmsReverseUploadFlag", dmsReverseUploadFlag);
		param.addValue("dmsAirwayUploadFlag", dmsAirwayUploadFlag);
		param.addValue("reversalStatus", reversalStatus);
		param.addValue("reversalPrn", reversalPrn);
		param.addValue("spaarcCallStatus", spaarcCallStatus);
		param.addValue("bankPaytype", bankPaytype);
		param.addValue("chequeSortingSeq", chequeSortingSeq);
		param.addValue("disbursalFinalStatus", disbursalFinalStatus);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("rejectionReason", rejectionReason);
		param.addValue("sequenceNo", sequenceNo);
		param.addValue("exceptionRemarks", exceptionRemarks);
		param.addValue("samplingRemark", samplingRemark);
		list.add(param);

	}

	@Override
	public void filePayoutCollectionPrompt(String contractNumber, String receiptNumber, String custFullName,
			String payType, String receiptDate, String origAmount, String chequeNumber, String chequeDate,
			String chequeType, String bankCode, String moneyRealizationDate, String reverseRept,
			List<MapSqlParameterSource> list) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNumber", contractNumber);
		param.addValue("receiptNumber", receiptNumber);
		param.addValue("custFullName", custFullName);
		param.addValue("payType", payType);
		param.addValue("receiptDate", receiptDate);
		param.addValue("origAmount", origAmount);
		param.addValue("chequeNumber", chequeNumber);
		param.addValue("chequeDate", chequeDate);
		param.addValue("chequeType", chequeType);
		param.addValue("bankCode", bankCode);
		param.addValue("moneyRealizationDate", moneyRealizationDate);
		param.addValue("reverseRept", reverseRept);
		list.add(param);

	}

	@Override
	public void fileBoPayType(String pymtType, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("pymtType", pymtType);
		list.add(param);

	}

	@Override
	public void fileConfirmationOK(String exceptionPoint, String paymentType, String exceptionPointAndPaymentType,
			String exceptionStatus, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("exceptionPoint", exceptionPoint);
		param.addValue("paymentType", paymentType);
		param.addValue("exceptionPointAndPaymentType", exceptionPointAndPaymentType);
		param.addValue("exceptionStatus", exceptionStatus);
		list.add(param);

	}

	@Override
	public void fileExceptionMasterCheck(String exceptionName, String exceptionDetails, String mailSub,
			String reversalRemark, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("exceptionName", exceptionName);
		param.addValue("exceptionDetails", exceptionDetails);
		param.addValue("mailSub", mailSub);
		param.addValue("reversalRemark", reversalRemark);
		list.add(param);
	}

	@Override
	public void fileNatureOfRefund(String type, String payType, String natureOfRefund, String vendor,
			List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("type", type);
		param.addValue("payType", payType);
		param.addValue("natureOfRefund", natureOfRefund);
		param.addValue("vendor", vendor);
		list.add(param);
	}

	@Override
	public void filePolicyStatus(String areacdemv, String status, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("areacdemv", areacdemv);
		param.addValue("status", status);
		list.add(param);
	}

	@Override
	public void fileMwpaBo2(String contract, String productCode, String statcode, String custIndicator,
			String deathDate, String srcebus, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("productCode", productCode);
		param.addValue("statcode", statcode);
		param.addValue("custIndicator", custIndicator);
		param.addValue("deathDate", deathDate);
		param.addValue("srcebus", srcebus);
		list.add(param);
	}

	@Override
	public void fileMwpaBo5(String chdrnum, String role, String clntnum, List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		list.add(param);

	}

	@Override
	public void fileNeedCheckLifeasia(String contractNo, String assigneeId, String assigneeName, String statusLa,
			List<MapSqlParameterSource> list) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractNo", contractNo);
		param.addValue("assigneeId", assigneeId);
		param.addValue("assigneeName", assigneeName);
		param.addValue("statusLa", statusLa);
		list.add(param);
	}

}
