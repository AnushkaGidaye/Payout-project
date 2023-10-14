package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface ExceptionAssigneeFileRepo {

	public void fileTotElectronic(String date, String customerName, String prn, String contractNo, String grossAmount,
			String netAmt, String tdsAmt, String clientId, String reqnType, String paymentReason, String natureOfRefund,
			String payDate, String authDate, String disbursalDate, String statusDecision, String remarks,
			String bankRejection, String productCode, String productName, String utrnNoSequenceNumber,
			String finalRemark, String descr, String spoolname, String mbnkref, String agntnum, String spoolNamez,
			String xx, List<MapSqlParameterSource> list);

	public void fileTotCheque(String date, String customerName, String prnNo, String contractNo, String productCode,
			String paymentAmount, String netAmt, String tdsAmount, String clientNo, String paymentType,
			String paymentReason, String natureOfRefund, String paydate, String authDate, String lanNo, String agentID,
			String printingDate, String chequeNo, String wastageChequeNo, String dispatchDate, String branchName,
			String branchcode, String finalDecision, String finalDestination, String Courier, String ref,
			String pickupDate, String airwayBillNumber, String status, String standardRemarks,String instructions,
			List<MapSqlParameterSource> list);

	public void fileMwpaBo(String clientNumber, String custFullName, List<MapSqlParameterSource> list);

	public void fileMwpaBo2(String contract, String productCode, String statcode, String custIndicator,
			String deathDate, String srcebus, List<MapSqlParameterSource> list);
	
	public void fileMwpaBo5(String chdrnum,String role,String clntnum,List<MapSqlParameterSource> list);

		
	

	public void fileFinopsPayoutClosureMIS(String recvdDate, String callType, String subtype, String ownerWiseSubtypes,
			String callCategory, String regulatoryTAT, String callId, String policyNo, String owner, String callSource,
			String location1, String state, String callDesc, String custId, String applicationNo, String callStatus,
			String todaysDate, String recvdby, String prodcode, String pdOwnership, String ownership,
			String standardRemark, String camsRemark, String finalRemark, String days, String ageing1, String hold,
			String holdReason, String channelDescription9, List<MapSqlParameterSource> list);

	public void fileAssigneeBO(String contractNo, String assigneeId, String assigneeName, String clientNumber,
			String policyStatus, String suspenseAmount, String custFullName, String custIndicator, String dateOfDeath,
			List<MapSqlParameterSource> list);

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
			List<MapSqlParameterSource> list);

	public void uplBulkSingleExptProcessing(String prnNo, String policyNo, String clientNo, String exceptionName,
			String exceptionStatus, String exceptionError, String vendorId, String payAmt, String clntNum,
			String reqnType, String pymtSurc, String payType, String maxRecDate, String cownNum, String agntNum,
			String bankAccKey, String bankDesc, String ifsc, String salutl, String lgivname, String lsurname,
			String bnyclt, String cnttype, String ctypedes, String custIndicator, String descr, String accntBalLpEo,
			String accntBalLpPs, String accntBalLpS, String accntBalLpMu, String accntBalLnLo, String accntBalLcAp,
			String accntBalLcOn, String accntBalLeBr, String accntBalLcCw, List<MapSqlParameterSource> list);

	public void fileCordysTOT(String reqnNo, String authDate, String clntNum, String payAmt, String tdsTot,
			String gross, String reqnType, String chdrNum, String lgivname, String lsurname, String cnttype,
			String ctypedes, String pymtSurc, String paymentRefNo, String paymentStatus, String payType,
			String samplingStatus, String exceptionStatus, String pickedForDisbursal, String disbursalDate,
			String dmsBaseUploadFlag, String dmsDisbursalUploadFlag, String dmsRejectionUploadFlag,
			String dmsReverseUploadFlag, String dmsAirwayUploadFlag, String reversalStatus, String reversalPrn,
			String spaarcCallStatus, String bankPaytype, String chequeSortingSeq, String disbursalFinalStatus,
			String bankAccKey, String rejectionReason, String sequenceNo, String exceptionRemarks,
			String samplingRemark, List<MapSqlParameterSource> list);

	public void filePayoutCollectionPrompt(String contractNumber, String receiptNumber, String custFullName,
			String payType, String receiptDate, String origAmount, String chequeNumber, String chequeDate,
			String chequeType, String bankCode, String moneyRealizationDate, String reverseRept,
			List<MapSqlParameterSource> list);

	public void fileBoPayType(String pymtType, List<MapSqlParameterSource> list);

	public void fileConfirmationOK(String exceptionPoint, String paymentType, String exceptionPointAndPaymentType,
			String exceptionStatus, List<MapSqlParameterSource> list);

	public void fileExceptionMasterCheck(String exceptionName, String exceptionDetails, String mailSub,
			String reversalRemark, List<MapSqlParameterSource> list);

	public void fileNatureOfRefund(String type, String payType, String natureOfRefund, String vendor,
			List<MapSqlParameterSource> list);

	

	public void fileNeedCheckLifeasia(String contractNo, String assigneeId, String assigneeName, String statusLa,
			List<MapSqlParameterSource> list);

	public void filePolicyStatus(String areacdemv, String status, List<MapSqlParameterSource> list);

}
