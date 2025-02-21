package com.prodata.Payoutprocess.electronicDisbursalRepo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ElectronicDisbursalFileUploadRepo {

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
			String reqnbcde,String dependentNo,String memberNo,String policyAdminSystem,String spool, String date,
			List<MapSqlParameterSource> list);
	
//	String count, String benename,

	public void uplElectronicDisbursalCordysTotFile(String reqnno, String authdate, String clntnum, String payamt,
			String tdstot, String gross, String reqntype, String chdrnum, String lgivname, String lsurname,
			String cnttype, String ctypedes, String pymtsurc, String paymentrefno, String paymentstatus, String paytype,
			String samplingstatus, String exceptionstatus, String pickedfordisbursal, String disbursaldate,
			String dmsbaseuploadflag, String dmsdisbursaluploadflag, String dmsrejectionuploadflag,
			String dmsreverseuploadflag, String dmsairwayuploadflag, String reversalstatus, String reversalprn,
			String spaarccallstatus, String bankpaytype, String chequesortingseq, String disbursalfinalstatus,
			String bankacckey, String rejectionreason, String sequenceno, String exceptionremarks,
			String samplingremark, String count, String uplname, String prnflag, String upldate, String countprn,
			String flag, List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalBankRejectionFile(String todaysDate, String receivedDate, String agingTat,
			String date, String beneficiryName, String amount, String utrNo, String modeofPay, String status,
			String batchNo, String paymentrefno, String usercreditreferenc, String remarks, String utrNo1,
			List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalCancellation(String serialno, String date, String chequeno, String cleintno,
			String advisorno, String beneficiryname, String amount, String areacode, String branch, String oldchequeno,
			String address1, String address2, String address3, String city, String state, String pincode,
			String address4, String category, String cycle, String gross, String tds, String servicetax,
			String netamount, String date1, String creditaccount, String ifsccode, String utrno, String modeofpay,
			String status, String batchno, String paymentrefno, String prnnodebitnarrationreferanceno,
			String usercreditreferenc, String debitaccountno, String prn, String reciveddate,
			List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalInstrumentIssuedReport(String serialno, String date, String chequeno,
			String cleintno, String advisorno, String beneficiryname, String amount, String areacode, String branch,
			String oldchequeno, String address1, String address2, String address3, String city, String state,
			String pincode, String address4, String category, String cycle, String gross, String tds, String servicetax,
			String netamount, String debitaccountno, String creditaccount, String date1, String ifsccode, String utrno,
			String modeofpay, String status, String batchno, String paymentrefno, String custremarks,
			String usercreditreference, String prn, String cmsno, List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalNotepadFile(String beneficiaryname, String paymentamount, String paymentdate,
			String payablelocation, String printlocation, String paytype, String beneaddress1, String beneaddress2,
			String beneaddress3, String creditaccno, String ifsccode, String debitaccno, String creditnarration,
			String emailid, String prnno, String leinumber, String disgen1, List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalWebReversalFile(String date, String month, String benfcname, String prn,
			String countif, String policyno, String countifg, String amount, String netamt, String tdsamt,
			String clientno, String paymenttype, String postdate, String reqntype, String ddpayloc, String micr,
			String bankacckey, String countifr, String gateway, String reason, String remarks, String status,
			String receiptno, String chequetype, String receiptpassedon, String cancelreceiptno,
			String receiptcancellation, String ibkuploadfile, String debitdate, String arnno, String remark,
			String applicationno, String finalremark, String reversalstatus, String authcode, String modeofrefund,
			String refundmessage, String remarkal, String refunddate, String tilldate, String ageing,
			String reconstatus, String knockoffda, List<MapSqlParameterSource> list);

	public void uplElectronicDisbursalNatureOfRefund(String type, String paytype, String natureofrefund, String vendor,String ownership,
			List<MapSqlParameterSource> list);

 
}
