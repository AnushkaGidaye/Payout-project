package com.prodata.Payoutprocess.repo.impl;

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

import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.Cncbasedupl_repo;
import com.prodata.Payoutprocess.repo.ExceptionAssigneeAllFileRepo;

@Service
public class ExceptionAllRepoimpl implements ExceptionAssigneeAllFileRepo {

	@Autowired
	JdbcTemplate Jdbctemplate;
	
	@Autowired
	Cncbasedupl_repo uplfilerepo;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public String upl_totElectronicFile(List<MapSqlParameterSource> paraList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

//		String sql = "insert into  [payout].[dbo].[tbl_TotElectronic]( [Date],[CustomerName] ,[PRN],[ContractNo],[GrossAmount] ,[NetAmt],[TDSAMT]  ,[ClientID],[ReqnType],[PaymentReason],[NatureOfRefund],[PayDate],[AuthDate],[DisbursalDate],[StatusDecision],[Remarks],[BANKREJECTION],[ProductCode],[ProductName],[UTRNNoSequenceNumber],[FinalRemark],[DESCR],[SPOOLNAME],[MBNKREF],[AGNTNUM] ,[SPOOLNAMEZ] ,[xx]) values(:date, :customerName,: prn, :contractNo, :grossAmount,:netAmt, :tdsAmt, :clientId, :reqnType, :paymentReason, :natureOfRefund, :payDate, :authDate,:disbursalDate, :statusDecision, :remarks, :bankRejection, :productCode, :productName,:utrnNoSequenceNumber, :finalRemark, :descr, :spoolName, :mbnkref, :agntnum, :spoolNameZ, :xx)";
		String sql = "INSERT INTO [payout].[dbo].[tbl_TotElectronic] ([Date], [CustomerName], [PRN], [ContractNo], [GrossAmount], [NetAmt], [TDSAMT], [ClientID], [ReqnType], [PaymentReason], [NatureOfRefund], [PayDate], [AuthDate], [DisbursalDate], [StatusDecision], [Remarks], [BANKREJECTION], [ProductCode], [ProductName], [UTRNNoSequenceNumber], [FinalRemark], [DESCR], [SPOOLNAME], [MBNKREF], [AGNTNUM], [SPOOLNAMEZ], [xx]) VALUES(:date, :customerName, :prn, :contractNo, :grossAmount, :netAmt, :tdsAmt, :clientId, :reqnType, :paymentReason, :natureOfRefund, :payDate, :authDate, :disbursalDate, :statusDecision, :remarks, :bankRejection, :productCode, :productName, :utrnNoSequenceNumber, :finalRemark, :descr, :spoolName, :mbnkref, :agntnum, :spoolNameZ, :xx)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));

		return rowAff.toString();

	}

	@Override
	public String upl_totChequeFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
	
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();


		String sql = "INSERT INTO [payout].[dbo].[tbl_totcheque]([Date], [CustomerName], [PRNNo], [contractNo], [Productcode], [PaymentAmount], [NetAmt], [TDSAmount], [ClientNo], [PaymentType], [PaymentReason], [NatureOfRefund], [PAYDATE], [AuthDate], [LANno], [AgentID], [PrintingDate], [ChequeNo], [WastageChequeNo], [DispatchDate], [Branchname], [BranchCode], [FinalDecision], [FinalDestination], [Courier], [REF], [PickupDate], [AirwayBillNumber], [Status], [StandardRemarks],upl_date,upl_name) VALUES (:date, :customerName, :prnNo, :contractNo, :productCode, :paymentAmount, :netAmt, :tdsAmount, :clientNo, :paymentType, :paymentReason, :natureOfRefund, :paydate, :authDate, :lanNo, :agentID, :printingDate, :chequeNo, :wastageChequeNo, :dispatchDate, :branchName, :branchcode, :finalDecision, :finalDestination, :Courier, :ref, :pickupDate, :airwayBillNumber, :status, :standardRemarks,'"
				+ today + "',('" + username + "'))";
		// String sql="INSERT INTO [payout].[dbo].[tbl_totcheque] ([Date],
		// [CustomerName], [PRNNo], [contractNo], [Productcode], [PaymentAmount],
		// [NetAmt], [TDSAmount], [ClientNo], [PaymentType], [PaymentReason],
		// [NatureOfRefund], [PAYDATE], [AuthDate], [LANno], [AgentID], [PrintingDate],
		// [ChequeNo], [WastageChequeNo], [DispatchDate], [Branchname], [BranchCode],
		// [FinalDecision], [FinalDestination], [Courier], [REF], [PickupDate],
		// [AirwayBillNumber], [Status], [StandardRemarks]) VALUES(:date, :customerName,
		// :prnNo, :contractNo, :productCode, CAST(:paymentAmount AS numeric),
		// CAST(:netAmt AS numeric), CAST(:tdsAmount AS numeric), :clientNo,
		// :paymentType, :paymentReason, :natureOfRefund, :paydate, :authDate, :lanNo,
		// :agentID, :printingDate, :chequeNo, :wastageChequeNo, :dispatchDate,
//		 :branchName, :branchcode, :finalDecision, :finalDestination, :Courier, :ref,
//		 :pickupDate, :airwayBillNumber, :status, :standardRemarks)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set Date=null where Date='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set CustomerName=null where CustomerName='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set PRNNo=null where PRNNo='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set contractNo=null where contractNo='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set Productcode=null where Productcode='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set PaymentAmount=null where PaymentAmount='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set NetAmt=null where NetAmt='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set TDSAmount=null where TDSAmount='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set ClientNo=null where ClientNo='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set PaymentReason=null where PaymentReason='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set NatureOfRefund=null where NatureOfRefund='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set PAYDATE=null where PAYDATE='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set AuthDate=null where AuthDate='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set LANno=null where LANno='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set AgentID=null where AgentID='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set PrintingDate=null where PrintingDate='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set ChequeNo=null where ChequeNo='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set FinalDecision=null where FinalDecision='';");
		Jdbctemplate
				.update("update [payout].[dbo].[tbl_totcheque]  set FinalDestination=null where FinalDestination='';");
		Jdbctemplate.update("update [payout].[dbo].[tbl_totcheque]  set Status=null where Status='';");
		Jdbctemplate
				.update("update [payout].[dbo].[tbl_totcheque]  set StandardRemarks=null where StandardRemarks='';");

		return rowAff.toString();


	}

	@Override
	public String upl_MwpaBo(List<MapSqlParameterSource> paraList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[TBL_MWPABORE6]([ClientNumber],[CustFullName]) values ( :clientNumber,:custFullName)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPABORE6] set ClientNumber=null where ClientNumber='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPABORE6]  set CustFullName=null where CustFullName='';");

		return rowAff.toString();

	}

	@Override
	public String upl_MwpaBo2(List<MapSqlParameterSource> paraList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[TBL_MWPOBORE2] ([Contract], [ProductCode], [Statcode], [CustIndicator], [DeathDate], [Srcebus]) VALUES (:contract, :productCode, :statcode, :custIndicator, :deathDate, :srcebus)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));

		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set Contract=null where Contract='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set ProductCode=null where ProductCode='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set Statcode=null where Statcode='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set CustIndicator=null where CustIndicator='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set DeathDate=null where DeathDate='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE2]  set Srcebus=null where Srcebus='';");

		return rowAff.toString();
	}

	@Override
	public String upl_MwpaBo5(List<MapSqlParameterSource> paraList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[TBL_MWPOBORE5] ([Chdrnum],[Role],[Clntnum]) VALUES (:chdrnum, :role, :clntnum)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));

		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE5]  set Chdrnum=null where Chdrnum='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE5]  set Role=null where Role='';");
		Jdbctemplate.update("update [payout].[dbo].[TBL_MWPOBORE5]  set Clntnum=null where Clntnum='';");

		return rowAff.toString();
	}

	@Override
	public String upl_FinopsPayoutClosureMIS(List<MapSqlParameterSource> paraList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[tbl_FinopsPayoutClosureMIS] ([RecvdDate],[CallType],[Subtype],[OwnerWiseSubtypes],[Callcategory],[RegulatoryTAT],[Callid],[Policyno],[Owner],[Callsource],[Location1],[State],[Calldesc],[Custid] ,[Applicationno],[Callstatus],[Todaysdate],[Recvdby],[Prodcode],[PDOWNERSHIP],[OWNERSHIP],[STANDARDREMARK],[CAMSREMARK],[FinalREMARK],[Days],[AGEING1],[HOLD],[HOLDReason],[ChannelDescription9]) values (:recvdDate, :callType, :subtype, :ownerWiseSubtypes, :callCategory, :regulatoryTAT, :callId, :policyNo, :owner, :callSource, :location1, :state, :callDesc, :custId, :applicationNo, :callStatus, :todaysDate, :recvdby, :prodcode, :pdOwnership, :ownership, :standardRemark, :camsRemark, :finalRemark, :days, :ageing1, :hold, :holdReason, :channelDescription9)";

//		Jdbctemplate.update(
//				"DELETE FROM [payout].[dbo].[tbl_FinopsPayoutClosureMIS] WHERE MONTH(RecvdDate) <> MONTH(GETDATE())");
//		

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));

		Jdbctemplate.update(
				"DELETE FROM [payout].[dbo].[tbl_FinopsPayoutClosureMIS] WHERE SUBSTRING(RecvdDate, 4, 2) <> RIGHT('00' + CAST(MONTH(GETDATE()) AS VARCHAR(2)), 2);");

		return rowAff.toString();

	}

	@Override
	public String upl_AssigneeBO(List<MapSqlParameterSource> paraList, HttpSession s) {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[tbl_BoAssignee] ([ContractNo],[Assigneeid],[AssigneeName],[ClientNumber],[PolicyStatus],[SuspenseAmount],[CustFullName],[Custindicator],[DateofDeath]) values (:contractNo, :assigneeId, :assigneeName, :clientNumber,:policyStatus, :suspenseAmount, :custFullName, :custIndicator, :dateOfDeath)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paraList.toArray(new SqlParameterSource[paraList.size()]));

		Jdbctemplate.update("update  [payout].[dbo].[tbl_BoAssignee]  set Assigneeid=null where Assigneeid='';");
		Jdbctemplate.update("update  [payout].[dbo].[tbl_BoAssignee]  set AssigneeName=null where AssigneeName='';");
		Jdbctemplate
				.update("update  [payout].[dbo].[tbl_BoAssignee]  set SuspenseAmount=null where SuspenseAmount='';");
		Jdbctemplate.update("update  [payout].[dbo].[tbl_BoAssignee]  set Custindicator=null where Custindicator='';");
		Jdbctemplate.update("update  [payout].[dbo].[tbl_BoAssignee]  set DateofDeath=null where DateofDeath='';");

		return rowAff.toString();

	}

	@Override
	public String upl_DisbursalSpoolCasesFile(List<MapSqlParameterSource> paramList, HttpSession s) {

		// jdbctemplate.update("truncate table [payout].[dbo].[]");

		// collectionDetailsModel user = (collectionDetailsModel)
		// s.getAttribute("user");
		// String username = user.getBillerId();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [Disbursal].[dbo].[disbursalspoolcases] ([SEQ_NO], [PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [BANKDESC], [BANKKEY], [IFSC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [FUND_AMOUNT], [MONIES_DATE], [PTRNEFF], [DESCR], [REGISTER], [BRHDESC], [BANKCODE], [AREACDEMV], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [CREATED_BY], [CREATED_ON], [MODIFIED_BY], [MODIFIED_ON], [AUTOCHECK_STATUS], [SAMPLING_STATUS], [ERROR_DETAILS], [SAMPLING_USER_REMARKS], [FINAL_USER_REMARKS], [SAMPLING_ERROR_DETAILS], [FLAG1], [CHEQUE_NO], [TDSTOT], [GROSS], [TOTAL_FUND_VALUE], [BONUS_AMOUNT], [SURRENDER_CHARGE], [SERVICE_TAX], [SURRENDER_VALUE], [TAX_DEDUCTED], [SURRENDER_VALUE_PAID], [TOF_FLAG], [TOF_VALUE], [VALID_FLAG], [VIP], [CUST_INDICATOR], [ACCNT_BAL_LN_LO], [ACCNT_BAL_LP_TR], [MW_MWP_TAGGING], [EM_TAGGING], [K_TAGGING], [MAX_REC_DATE], [PAY_TYPE], [ACCNT_BAL_LP_S], [ACCNT_BAL_LC_AP], [ACCNT_BAL_LC_CW], [ACCNT_BAL_LC_ON], [ACCNT_BAL_LE_BR], [ACCNT_BAL_LN_LA], [ACCNT_BAL_LP_EO], [ACCNT_BAL_LP_FR], [ACCNT_BAL_LP_PS], [SOB], [PAN_NUMBER], [PAN_FLAG], [PROPOSER_CLIENT_TYPE], [PROPOSER_CLIENT_ID], [ANNUAL_BASE_PREMIUM], [SUM_ASSURED], [TOPUP_SUM_ASSURED], [RCD], [PRODUCT_CODE], [ELC_BENEFIT], [ELC_VALID_TILL_DATE], [ELC_NAME_OF_LIFE_ASSURED], [TOTAL_PAYMENT_RECEIVED], [TOTAL_PREMIUM], [LP_TR_FLAG], [ACCNT_BAL_LE_RB], [ACCNT_BAL_LC_AY], [ACCNT_BAL_LC_AZ], [ACCNT_BAL_LP_PL], [ACCNT_BAL_LE_HA], [ACCNT_BAL_LC_PC], [ACCNT_BAL_LP_HC], [ACCNT_BAL_LP_DC], [ACCNT_BAL_LE_BD], [ACCNT_BAL_LP_MU], [REQNBCDE], [flag], [Count], [beneName], [Spool], [date]) VALUES (:seqno, :paydate, :authdate, :clntnum, :reqnno, :cheqno, :payamt, :reqntype, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypedes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossprem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forattof, :netamt, :bankacckey, :bankdesc, :bankkey, :ifsc, :branchdesc, :bankaccdsc, :remittype, :recdate, :authcode, :collamt, :fundamount, :moniesdate, :ptrneff, :descr, :register, :brhdesc, :bankcode, :areacdemv, :statcode, :cownnum, :asgnnum, :bnyclt, :prmdetails, :mlresind, :chdrstcde, :noteline01, :noteline02, :noteline03, :noteline04, :noteline05, :zisolname, :createdby, :createdon, :modifiedby, :modifiedon, :autocheckstatus, :samplingstatus, :errordetails, :samplinguserremarks, :finaluserremarks, :samplingerrordetails, :flag1, :chequeno, :tdstot, :gross, :totalfundvalue, :bonusamount, :surrendercharge, :servicetax, :surrendervalue, :taxdeducted, :surrendervaluepaid, :tofflag, :tofvalue, :validflag, :vip, :custindicator, :accntballnlo, :accntballptr, :mwmwptagging, :emtagging, :ktagging, :maxrecdate, :paytype, :accntballps, :accntballcap, :accntballccw, :accntballcon, :accntballebr, :accntballnla, :accntballpeo, :accntballpfr, :accntballpps, :sob, :pannumber, :panflag, :proposerclienttype, :proposerclientid, :annualbasepremium, :sumassured, :topupsumassured, :rcd, :productcode, :elcbenefit, :elcvalidtilldate, :elcnameoflifeassured, :totalpaymentreceived, :totalpremium, :lptrflag, :accntballerb, :accntballcay, :accntballcaz, :accntballppl, :accntballeha, :accntballcpc, :accntballphc, :accntballpdc, :accntballebd, :accntballpmu, :reqnbcde, :flag, :count, :benename, :spool, :date)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_BulkSingleExptProcessingPoolCases(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[Bulk_Single_EXCP_Cases]([PRNNo], [PolicyNo], [ClientNo], [ExceptionName], [ExceptionStatus], [ExceptionError], [VendorId], [PayAmt], [ClntNum], [ReqnType],[PymtSurc], [PayType], [MaxRecDate], [CownNum], [AgntNum], [BankAccKey], [BankDesc], [IFSC], [Salutl], [Lgivname], [Lsurname], [Bnyclt],[Cnttype], [Ctypedes], [CustIndicator], [Descr], [AccntBalLpEo], [AccntBalLpPs], [AccntBalLpS], [AccntBalLpMu], [AccntBalLnLo], [AccntBalLcAp],[AccntBalLcOn], [AccntBalLeBr], [AccntBalLcCw]) VALUES (:prnNo, :policyNo, :clientNo, :exceptionName, :exceptionStatus, :exceptionError, :vendorId, :payAmt, :clntNum, :reqnType, :pymtSurc, :payType,:maxRecDate, :cownNum, :agntNum, :bankAccKey, :bankDesc, :ifsc, :salutl, :lgivname, :lsurname, :bnyclt, :cnttype, :ctypedes, :custIndicator, :descr,:accntBalLpEo, :accntBalLpPs, :accntBalLpS, :accntBalLpMu, :accntBalLnLo, :accntBalLcAp, :accntBalLcOn, :accntBalLeBr, :accntBalLcCw)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String upl_DisbuursalTot(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String upl_PayoutCollectionPrompt(List<MapSqlParameterSource> paramList, HttpSession s) {

		// jdbctemplate.update("update [payout].[dbo].[Payout_Collection_Prompt] set
		// flag=''Y'' where Pay_Type in (''3'',''6'',''7'',''B'',''C'');");

		// collectionDetailsModel user = (collectionDetailsModel)
		// s.getAttribute("user");
		// String username = user.getBillerId();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[Payout_Collection_Prompt] ([Contract_Number], [Receipt_Number], [Cust_Full_Name], [Pay_Type], [Receipt_Date], [Orig_Amount], [Cheque_Number], [Cheque_Date], [Cheque_Type], [Bank_Code], [Money_Realization_Date], [Reverse_Rept])VALUES (:contractNumber, :receiptNumber, :custFullName, :payType, :receiptDate, :origAmount, :chequeNumber, :chequeDate, :chequeType, :bankCode, :moneyRealizationDate, :reverseRept)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_BoPayType(List<MapSqlParameterSource> paramList, HttpSession s) {

		// jdbctemplate.update("update [payout].[dbo].[Payout_Collection_Prompt] set
		// flag=''Y'' where Pay_Type in (''3'',''6'',''7'',''B'',''C'');");

		// collectionDetailsModel user = (collectionDetailsModel)
		// s.getAttribute("user");
		// String username = user.getBillerId();

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "insert into [payout].[dbo].[BO_PAY_TYPE]([Pymt_type]) values(:pymtType)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_ConfirmationOk(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[CONFIRMATION_OK] ([ExcetionPoint], [PaymentType], [ExcetionPointPayment], [EXCEPTION_STATUS]) VALUES (:exceptionPoint, :paymentType, :exceptionPointPayment, :exceptionStatus)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();

	}

	@Override
	public String upl_ExceptionMasterCheck(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[Excep_Master_Check_List] ([EXCEPTION_NAME], [EXCEPTION_DETAILS], [Mailsub], [Reversal_Remark]) VALUES (:exceptionName, :exceptionDetails, :mailSub, :reversalRemark)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String upl_NatureRefund(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[Nature_OF_Refund] ([Type], [PayType], [NatureofRefund], [vendor]) VALUES (:type, :payType, :natureOfRefund, :vendor)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String upl_policyStatus(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[Policy_status] ([AREACDEMV], [Status]) VALUES (:areacdemv, :status)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

	@Override
	public String upl_NeedCheckLifeasia(List<MapSqlParameterSource> paramList, HttpSession s) {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		String sql = "INSERT INTO [payout].[dbo].[ExcepNeedCheckLifeasia] ([ContractNO],[AssigneeId],[AssigneeName],[StatusLa]) VALUES (:contractNo, :assigneeId, :assigneeName, :statusLa)";

		int[] rowAff = namedParameterJdbcTemplate.batchUpdate(sql,
				paramList.toArray(new SqlParameterSource[paramList.size()]));
		return rowAff.toString();
	}

}
