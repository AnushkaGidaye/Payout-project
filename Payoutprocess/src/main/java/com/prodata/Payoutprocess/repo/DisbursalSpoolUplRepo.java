package com.prodata.Payoutprocess.repo;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

@Service
public interface DisbursalSpoolUplRepo {

	public void disSpoolfile(String seqNo, String payDate, String authDate, String clntnum, String reqnno,
			String cheqno, String payamt, String reqntype, String chdrnum, String ttmprcno, String salutl,
			String lgivname, String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04,
			String cltaddr05, String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02,
			String homeph01, String homeph02, String description, String cnttype, String ctypedes, String agntnum,
			String aggivname, String agsurname, String agntad01, String agntad02, String agntad03, String agntad04,
			String agntad05, String lndmark, String pcode, String grossprem, String pmiscchg, String sduty,
			String asgnind, String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref,
			String rstaflag, String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netamt, String bankacckey, String bankdesc, String bankkey, String ifsc,
			String branchdesc, String bankaccdsc, String remittype, String recdate, String authcode, String collamt,
			String fundAmount, String moniesDate, String ptrneff, String descr, String register, String brhdesc,
			String bankcode, String areacdemv, String statcode, String cownnum, String asgnnum, String bnyclt,
			String prmdetails, String mlresind, String chdrstcdE, String noteline01, String noteline02,
			String noteline03, String noteline04, String noteline05, String zisolname, String createdBy,
			String createdOn, String modifiedBy, String modifiedOn, String autocheckStatus, String samplingStatus,
			String errorDetails, String samplingUserRemarks, String finalUserRemarks, String samplingErrorDetails,
			String flag1, String chequeNo, String tdstot, String gross, String totalFundValue, String bonusAmount,
			String surrenderCharge, String serviceTax, String surrenderValue, String taxDeducted,
			String surrenderValuePaid, String tofFlag, String tofValue, String validFlag, String vip,
			String custIndicator, String accntBalLnLo, String accntBalLpTr, String mwMwpTagging, String emTagging,
			String kTagging, String maxRecDate, String payType, String accntBalLpS, String accntBalLcAp,
			String accntBalLcw, String accntBalLcOn, String accntBalLeBr, String accntBalLnLa, String accntBalLpEo,
			String accntBalLpFr, String accntBalLpPs, String sob, String panNumber, String panFlag,
			String proposerClientType, String proposerClientId, String annualBasePremium, String sumAssured,
			String topupSumAssured, String rcd, String productCode, String elcBenefit, String elcValidTillDate,
			String elcNameOfLifeAssured, String totalPaymentReceived, String totalPremium, String lpTrFlag,
			String accntBalLeRb, String accntBalLcay, String accntBalLcaz, String accntPalLpPl, String accntBalLeHa,
			String accntBalLcPc, String accntBalLpHc, String accntBalLpDc, String accntBalLeBd, String accntBalLpMu,
			String reqnbcde, String spool, String date,List<MapSqlParameterSource> list);

}
