package com.prodata.Payoutprocess.electroniDisbursalImpl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.electronicDisbursalRepo.ElectronicDisbursalFileImpl;


@Service
public class ElectroniDisbursalUploadFiles implements ElectronicDisbursalFileImpl {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	NamedParameterJdbcTemplate namedJdbcTemplate;

	@Override
	public String upl_DisbursalSpoolCasesFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_disbursalspoolcases]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_disbursalspoolcases] ([SEQ_NO], [PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [BANKDESC], [BANKKEY], [IFSC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [FUND_AMOUNT], [MONIES_DATE], [PTRNEFF], [DESCR], [REGISTER], [BRHDESC], [BANKCODE], [AREACDEMV], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [CREATED_BY], [CREATED_ON], [MODIFIED_BY], [MODIFIED_ON], [AUTOCHECK_STATUS], [SAMPLING_STATUS], [ERROR_DETAILS], [SAMPLING_USER_REMARKS], [FINAL_USER_REMARKS], [SAMPLING_ERROR_DETAILS], [FLAG1], [CHEQUE_NO], [TDSTOT], [GROSS], [TOTAL_FUND_VALUE], [BONUS_AMOUNT], [SURRENDER_CHARGE], [SERVICE_TAX], [SURRENDER_VALUE], [TAX_DEDUCTED], [SURRENDER_VALUE_PAID], [TOF_FLAG], [TOF_VALUE], [VALID_FLAG], [VIP], [CUST_INDICATOR], [ACCNT_BAL_LN_LO], [ACCNT_BAL_LP_TR], [MW_MWP_TAGGING], [EM_TAGGING], [K_TAGGING], [MAX_REC_DATE], [PAY_TYPE], [ACCNT_BAL_LP_S], [ACCNT_BAL_LC_AP], [ACCNT_BAL_LC_CW], [ACCNT_BAL_LC_ON], [ACCNT_BAL_LE_BR], [ACCNT_BAL_LN_LA], [ACCNT_BAL_LP_EO], [ACCNT_BAL_LP_FR], [ACCNT_BAL_LP_PS], [SOB], [PAN_NUMBER], [PAN_FLAG], [PROPOSER_CLIENT_TYPE], [PROPOSER_CLIENT_ID], [ANNUAL_BASE_PREMIUM], [SUM_ASSURED], [TOPUP_SUM_ASSURED], [RCD], [PRODUCT_CODE], [ELC_BENEFIT], [ELC_VALID_TILL_DATE], [ELC_NAME_OF_LIFE_ASSURED], [TOTAL_PAYMENT_RECEIVED], [TOTAL_PREMIUM], [LP_TR_FLAG], [ACCNT_BAL_LE_RB], [ACCNT_BAL_LC_AY], [ACCNT_BAL_LC_AZ], [ACCNT_BAL_LP_PL], [ACCNT_BAL_LE_HA], [ACCNT_BAL_LC_PC], [ACCNT_BAL_LP_HC], [ACCNT_BAL_LP_DC], [ACCNT_BAL_LE_BD], [ACCNT_BAL_LP_MU], [REQNBCDE],[DEPENDENT_NO],[MEMBER_NO],[POLICY_ADMIN_SYSTEM], [Spool], [date]) VALUES (:seqno, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypedes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossprem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forattof, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :branchdesc, :bankaccdsc, :remittype, :recdate, :authcode, :collamt, :fundamount, :moniesdate, :ptrneff, :descr, :register, :brhdesc, :bankcode, :areacdemv, :statcode, :cownnum, :asgnnum, :bnyclt, :prmdetails, :mlresind, :chdrstcde, :noteline01, :noteline02, :noteline03, :noteline04, :noteline05, :zisolname, :createdby, :createdon, :modifiedby, :modifiedon, :autocheckstatus, :samplingstatus, :errordetails, :samplinguserremarks, :finaluserremarks, :samplingerrordetails, :flag1, :chequeno, :tdstot, :gross, :totalfundvalue, :bonusamount, :surrendercharge, :servicetax, :surrendervalue, :taxdeducted, :surrendervaluepaid, :tofflag, :tofvalue, :validflag, :vip, :custindicator, :accntballnlo, :accntballptr, :mwmwptagging, :emtagging, :ktagging, :maxrecdate, :paytype, :accntballps, :accntballcap, :accntballccw, :accntballcon, :accntballebr, :accntballnla, :accntballpeo, :accntballpfr, :accntballpps, :sob, :pannumber, :panflag, :proposerclienttype, :proposerclientid, :annualbasepremium, :sumassured, :topupsumassured, :rcd, :productcode, :elcbenefit, :elcvalidtilldate, :elcnameoflifeassured, :totalpaymentreceived, :totalpremium, :lptrflag, :accntballerb, :accntballcay, :accntballcaz, :accntballppl, :accntballeha, :accntballcpc, :accntballphc, :accntballpdc, :accntballebd, :accntballpmu, :reqnbcde,:dependentNo,:memberNo,:policyAdminSystem,  :spool, :date)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_CordysTotFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[tbl_Disbursal_TOTFile]([REQNNO],[AUTHDATE],[CLNTNUM],[PAYAMT],[TDSTOT],[GROSS],[REQNTYPE],[CHDRNUM],[LGIVNAME],[LSURNAME],[CNTTYPE],[CTYPEDES],[PYMTSURC],[PAYMENT_REF_NO],[PAYMENT_STATUS],[PAY_TYPE],[SAMPLING_STATUS],[EXCEPTION_STATUS],[PICKED_FOR_DISBURSAL],[DISBURSAL_DATE],[DMS_BASE_UPLOAD_FLAG],[DMS_DISBURSAL_UPLOAD_FLAG],[DMS_REJECTION_UPLOAD_FLAG],[DMS_REVERSE_UPLOAD_FLAG],[DMS_AIRWAY_UPLOAD_FLAG],[REVERSAL_STATUS],[REVERSAL_PRN],[SPAARC_CALL_STATUS],[BANK_PAYTYPE],[CHEQUE_SORTING_SEQ],[DISBURSAL_FINAL_STATUS],[BANKACCKEY],[REJECTION_REASON],[SEQUENCE_NO],[EXCEPTION_REMARKS],[SAMPLING_REMARK],[count],[upl_name],[PRNFlag],[uplDate],[countPRN],[flag]) values(:reqnno, :authdate, :clntnum, :payamt, :tdstot, :gross, :reqntype, :chdrnum, :lgivname, :lsurname, :cnttype, :ctypedes, :pymtsurc, :paymentrefno, :paymentstatus, :paytype, :samplingstatus, :exceptionstatus, :pickedfordisbursal, :disbursaldate, :dmsbaseuploadflag, :dmsdisbursaluploadflag, :dmsrejectionuploadflag, :dmsreverseuploadflag, :dmsairwayuploadflag, :reversalstatus, :reversalprn, :spaarccallstatus, :bankpaytype, :chequesortingseq, :disbursalfinalstatus, :bankacckey, :rejectionreason, :sequenceno, :exceptionremarks, :samplingremark, :count, :uplname, :prnflag, :upldate, :countprn, :flag)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_BankRejectionFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table  [payout].[dbo].[tbl_Bank_Rejection]");

		String sql = "insert into  [payout].[dbo].[tbl_Bank_Rejection] ([Todays_Date],[Received_Date],[Aging_Tat],[Date],[Beneficiry_Name],[Amount],[UTR_No],[Mode_of_Pay],[Status],[Batch_No],[Payment_ref_no],[User_credit_referenc],[Remarks],[UTR_No1]) values(:todaysDate,:receivedDate,:agingTat,:date,:beneficiryName,:amount,:utrNo,:modeofPay,:status,:batchNo,:paymentrefno,:usercreditreferenc,:remarks,:utrNo1)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_CancellationFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table  [payout].[dbo].[tbl_Cancellation]");

		String sql = "INSERT INTO  [payout].[dbo].[tbl_Cancellation] ([Serial_No], [Date], [Cheque_No], [Cleint_No], [Advisor_No], [Beneficiry_Name], [Amount], [Area_Code], [Branch], [Old_Cheque_no], [Address1], [Address2], [Address3], [City], [State], [Pincode], [Address4], [Category], [Cycle], [Gross], [TDS], [Service_Tax], [Net_Amount], [Date1], [Credit_Account], [IFSC_Code], [UTR_No], [Mode_of_Pay], [Status], [Batch_No], [Payment_ref_no], [PRNnoDebitnarrationReferanceno], [User_credit_referenc], [Debit_Account_No], [PRN], [RecivedDate]) VALUES(:serialno,:date,:chequeno,:cleintno,:advisorno,:beneficiryname,:amount,:areacode,:branch,:oldchequeno,:address1,:address2,:address3,:city,:state,:pincode,:address4,:category,:cycle,:gross,:tds,:servicetax,:netamount,:date1,:creditaccount,:ifsccode,:utrno,:modeofpay,:status,:batchno,:paymentrefno,:prnnodebitnarrationreferanceno,:usercreditreferenc,:debitaccountno,:prn,:reciveddate)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_InstrumentIssuedReport(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate  [payout].[dbo].[tbl_Instrument_Report]");

		String sql = "insert into  [payout].[dbo].[tbl_Instrument_Report] ([Serial_No],[Date],[Cheque_No],[Cleint_No],[Advisor_No],[Beneficiry_Name],[Amount],[Area_Code],[Branch],[Old_Cheque_no],[Address1],[Address2],[Address3],[City],[State],[Pincode],[Address4],[Category],[Cycle],[Gross],[TDS],[Service_Tax],[Net_Amount],[Debit_Account_No],[Credit_Account],[Date1],[IFSC_Code],[UTR_No],[Mode_of_Pay],[Status],[Batch_No],[Payment_ref_no],[Cust_Remarks],[User_credit_reference],[PRN],[CMSNO]) VALUES(:serialno,:date,:chequeno,:cleintno,:advisorno,:beneficiryname,:amount,:areacode,:branch,:oldchequeno,:address1,:address2,:address3,:city,:state,:pincode,:address4,:category,:cycle,:gross,:tds,:servicetax,:netamount,:debitaccountno,:creditaccount,:date1,:ifsccode,:utrno,:modeofpay,:status,:batchno,:paymentrefno,:custremarks,:usercreditreference,:prn,:cmsno)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_NotepadFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table  [payout].[dbo].[tbl_NOTEPAD]");

		String sql = "INSERT INTO  [payout].[dbo].[tbl_NOTEPAD] ([BENEFICIARY_NAME], [PAYMENT_AMOUNT], [PAYMENT_DATE], [PAYABLE_LOCATION], [PRINT_LOCATION], [PAY_TYPE], [BENE_ADDRESS1], [BENE_ADDRESS2], [BENE_ADDRESS3], [CREDIT_ACC_NO], [IFSC_CODE], [DEBIT_ACC_NO], [CREDIT_NARRATION], [EMAIL_ID], [PRN_NO], [LEI_NUMBER], [disGen1])VALUES(:beneficiaryname, :paymentamount, :paymentdate, :payablelocation, :printlocation, :paytype, :beneaddress1, :beneaddress2, :beneaddress3, :creditaccno, :ifsccode, :debitaccno, :creditnarration, :emailid, :prnno, :leinumber, :disgen1)";
		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_WebReversalFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table  [payout].[dbo].[tbl_Web_Reversal_Master]");

		String sql = "INSERT INTO  [payout].[dbo].[tbl_Web_Reversal_Master] ([Date],[Month],[BenfcName],[Prn],[CountIf],[PolicyNo],[CountIfG],[Amount],[NetAmt],[TdsAmt],[ClientNo],[PaymentType],[PostDate],[ReqnType],[DDPAYLOC],[MICR],[BankAccKey],[CountifR],[Gateway],[Reason],[Remarks],[Status],[ReceiptNo],[ChequeType],[ReceiptPassedOn],[CancelReceiptNo],[ReceiptCancellation],[IbkUploadFile],[DebitDate],[ARNNo],[Remark],[ApplicationNo],[FinalRemark],[ReversalStatus],[AuthCode],[ModeOfRefund],[RefundMessage],[RemarkAL],[RefundDate],[TillDate],[Ageing],[ReconStatus],[knockoffDa]) VALUES (:date, :month, :benfcname, :prn, :countif, :policyno, :countifg, :amount, :netamt, :tdsamt, :clientno, :paymenttype, :postdate, :reqntype, :ddpayloc, :micr, :bankacckey, :countifr, :gateway, :reason, :remarks, :status, :receiptno, :chequetype, :receiptpassedon, :cancelreceiptno, :receiptcancellation, :ibkuploadfile, :debitdate, :arnno, :remark, :applicationno, :finalremark, :reversalstatus, :authcode, :modeofrefund, :refundmessage, :remarkal, :refunddate, :tilldate, :ageing, :reconstatus, :knockoffda)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_NatureofRefundFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update("truncate table  [payout].[dbo].[tbl_Nature_OF_Refund]");

		String sql = "insert into  [payout].[dbo].[tbl_Nature_OF_Refund]([Type],[PayType],[NatureofRefund],[vendor],[ownership]) Values(:type,:paytype,:natureofrefund,:vendor,:ownership)";

		int[] rowAff = namedJdbcTemplate.batchUpdate(sql, paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

 
}
