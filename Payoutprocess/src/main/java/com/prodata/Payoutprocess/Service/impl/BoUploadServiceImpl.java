package com.prodata.Payoutprocess.Service.impl;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.BoUploadRepo;

@Service
public class BoUploadServiceImpl implements BoUploadService {

	@Autowired
	BoUploadRepo Bouplrepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String insertpayoutcontract(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[payout contract level BO]");
		String sql = "insert into [payout].[dbo].[payout contract level BO] ([contractno],[assigneeid],[assigneename],[clientnumber],[policystatus],[suspenseamount],[custfullname],[custindicator],[dateofdeath],[upl_date],[upl_name]) values (:contractno,:assigneeid,:assigneename,:clientnumber,:policystatus,:suspenseamount,:custfullname,:custindicator,:dateofdeath,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertpayoutcontract(String contractno, String assigneeid, String assigneename, String clientnumber,
			String policystatus, Double suspenseamount, String custfullname, String custindicator, Double dateofdeath,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractno", contractno);
		param.addValue("assigneeid", assigneeid);
		param.addValue("assigneename", assigneename);
		param.addValue("clientnumber", clientnumber);
		param.addValue("policystatus", policystatus);
		param.addValue("suspenseamount", suspenseamount);
		param.addValue("custfullname", custfullname);
		param.addValue("custindicator", custindicator);
		param.addValue("dateofdeath", dateofdeath);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertprnreqiure(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[prn_reqiure]");
		String sql = "insert into [payout].[dbo].[prn_reqiure] ([contractnumber],[sacscode],[sacstype],[paytype],[prn],[paymentdate],[origamount],[procind],[paymentreason],[upl_date],[upl_name]) values (:contractnumber,:sacscode,:sacstype,:paytype,:prn,:paymentdate,:origamount,:procind,:paymentreason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		jdbctemplate.update("Delete from [payout].[dbo].[prn_reqiure] where paytype in ('R','')");
		return Bouplrepo.insertprnreqiure(sql, paramList);
	}

	@Override
	public void insertprnreqiure(String contractnumber, String sacscode, String sacstype, String paytype, String prn,
			String paymentdate, Double origamount, String procind, String paymentreason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("sacscode", sacscode);
		param.addValue("sacstype", sacstype);
		param.addValue("paytype", paytype);
		param.addValue("prn", prn);
		param.addValue("paymentdate", paymentdate);
		param.addValue("origamount", origamount);
		param.addValue("procind", procind);
		param.addValue("paymentreason", paymentreason);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertscwf(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_scwf]");
		String sql = "insert into [payout].[dbo].[tbl_scwf]([Status],[Run_Date],[Start_Time],[End_Time],[Messages],[Message_Data],[Contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertscwf(sql, paramList);
	}

	public void insertscwf(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("status", status);
		param.addValue("runDate", runDate);
		param.addValue("startTime", startTime);
		param.addValue("endTime", endTime);
		param.addValue("messages", messages);
		param.addValue("messageData", messageData);
		param.addValue("contract", contract);
		param.addValue("trnNo1", trnNo1);
		param.addValue("trnNum1", trnNum1);
		param.addValue("trnAmt1", trnAmt1);
		param.addValue("trnNo2", trnNo2);
		param.addValue("trnNum2", trnNum2);
		param.addValue("trnAmt2", trnAmt2);
		param.addValue("trnNo3", trnNo3);
		param.addValue("trnNum3", trnNum3);
		param.addValue("trnAmt3", trnAmt3);
		param.addValue("trnNo4", trnNo4);
		param.addValue("trnNum4", trnNum4);
		param.addValue("trnAmt4", trnAmt4);
		param.addValue("trnNo5", trnNo5);
		param.addValue("trnNum5", trnNum5);
		param.addValue("trnAmt5", trnAmt5);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertunclaimboscreencapture(List<MapSqlParameterSource> paramList, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[unclaimboscreen]");
		String sql = "insert into [payout].[dbo].[unclaimboscreen]([ContractNumber],[TransactionNumber],[ProductCode],[PolicyStatus],[CustomerIndicator],[OrigAmtRevised],[Sacstyp],[Sacscode],[CurrentValue],[NriIndicator],[Category],[EffectiveDateD],[upl_date],[upl_name]) values (:contractnumber,:transactionnumber,:productcode,:policystatus,:customerindicator,:origamtrevised,:sacstyp,:sacscode,:currentvalue,:nriindicator,:category,:effectivedated,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertpayoutcontract(sql, paramList);
	}

	@Override
	public void insertunclaimboscreencapture(String contractnumber, Double transactionnumber, String productcode,
			String policystatus, String customerindicator, Double origamtrevised, String sacstyp, String sacscode,
			Double currentvalue, String nriindicator, String category, Double effectivedated,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("transactionnumber", transactionnumber);
		param.addValue("productcode", productcode);
		param.addValue("policystatus", policystatus);
		param.addValue("customerindicator", customerindicator);
		param.addValue("origamtrevised", origamtrevised);
		param.addValue("sacstyp", sacstyp);
		param.addValue("sacscode", sacscode);
		param.addValue("currentvalue", currentvalue);
		param.addValue("nriindicator", nriindicator);
		param.addValue("category", category);
		param.addValue("effectivedated", effectivedated);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================
	@Override
	public String insertmwpaqueryOne(List<MapSqlParameterSource> paramList1, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MwpaQuery1]");
		String sql = " insert into [payout].[dbo].[tbl_MwpaQuery1]([Col1],[upl_date],[upl_name]) values (:col1,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaqueryOne(sql, paramList1);
	}

	@Override
	public void insertmwpaqueryOne(String col1, List<MapSqlParameterSource> paramList1) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("col1", col1);
		paramList1.add(param);

	}
	// -----------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertmwpaquery(List<MapSqlParameterSource> paramList2, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MwpaQuery2]");
		String sql = " insert into [payout].[dbo].[tbl_MwpaQuery2]([Contract],[ProductCode],[Statcode],[CustIndicator],[DeathDate],[Srcebus],[upl_date],[upl_name]) values (:contract,:productCode,:statCode,:custIndicator,:deathDate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaquery(sql, paramList2);
	}

	@Override
	public void insertmwpaquery(String contract, String productCode, String statCode, String custIndicator,
			BigInteger deathDate, String srcebus, List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		param.addValue("custIndicator", custIndicator);
		param.addValue("deathDate", deathDate);
		param.addValue("srcebus", srcebus);
		paramList2.add(param);
	}

	// -----------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertmwpaReport5query(List<MapSqlParameterSource> paramList3, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport5]");
		String sql = " insert into [payout].[dbo].[tbl_MWPAReport5]([Chdrnum],[Role],[Clntnum],[upl_date],[upl_name]) values (:chdrnum,:role,:clntnum,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaReport5query(sql, paramList3);
	}

	@Override
	public void insertmwpaReport5query(String chdrnum, String role, String clntnum,
			List<MapSqlParameterSource> paramList3) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("chdrnum", chdrnum);
		param.addValue("role", role);
		param.addValue("clntnum", clntnum);
		paramList3.add(param);
	}

//-----------------------------------------------------------------------------------------------------------------------------------------
	@Override
	public String insertmwpaReport6query(List<MapSqlParameterSource> paramList4, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport6]");
		String sql = " insert into [payout].[dbo].[tbl_MWPAReport6]([ClientNumber],[CustFullName],[upl_date],[upl_name]) values (:clientNumber,:custFullName,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaReport6query(sql, paramList4);
	}

	@Override
	public void insertmwpaReport6query(String clientNumber, String custFullName,
			List<MapSqlParameterSource> paramList4) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("clientNumber", clientNumber);
		param.addValue("custFullName", custFullName);
		paramList4.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertstale(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_stale]");
		String sql = "insert into [payout].[dbo].[tbl_stale]([Status],[RunDate],[StartTime],[EndTime],[Messages],[MessageData],[contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertstale(sql, paramList);
	}

	@Override
	public void insertstale(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("status", status);
		param.addValue("runDate", runDate);
		param.addValue("startTime", startTime);
		param.addValue("endTime", endTime);
		param.addValue("messages", messages);
		param.addValue("messageData", messageData);
		param.addValue("contract", contract);
		param.addValue("trnNo1", trnNo1);
		param.addValue("trnNum1", trnNum1);
		param.addValue("trnAmt1", trnAmt1);
		param.addValue("trnNo2", trnNo2);
		param.addValue("trnNum2", trnNum2);
		param.addValue("trnAmt2", trnAmt2);
		param.addValue("trnNo3", trnNo3);
		param.addValue("trnNum3", trnNum3);
		param.addValue("trnAmt3", trnAmt3);
		param.addValue("trnNo4", trnNo4);
		param.addValue("trnNum4", trnNum4);
		param.addValue("trnAmt4", trnAmt4);
		param.addValue("trnNo5", trnNo5);
		param.addValue("trnNum5", trnNum5);
		param.addValue("trnAmt5", trnAmt5);

		paramList.add(param);
	}
// ================================================================================================================================================================================================

	@Override
	public String insertsparcdetails(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SparcCheque]");
		String sql = "insert into [payout].[dbo].[tbl_SparcCheque]([InteractionID],[POLICYNO],[PaymentMethod],[Amount],[BankAccountNo],[AccountType],[BankName],[BranchName],[MICRCode],[IFSC],[PayoutHoldTillDate],[PayoutReason],[SurrenderValue],[PRNNo],[MReprocessing],[LoanAccountNo],[upl_date],[upl_name]) values (:interactionID,:policyNo,:paymentMethod,:amount,:bankAccountNo,:accountType,:bankName,:branchName,:micrCode,:ifsc,:payoutHoldTillDate,:payoutReason,:surrenderValue,:prnNo,:mReprocessing,:loanAccountNo,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertsparcdetails(sql, paramList);
	}

	@Override
	public void insertsparcdetails(String interactionID, String policyNo, String paymentMethod, String amount,
			String bankAccountNo, String accountType, String bankName, String branchName, String micrCode, String ifsc,
			String payoutHoldTillDate, String payoutReason, String surrenderValue, String prnNo, String mReprocessing,
			String loanAccountNo, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("interactionID", interactionID);
		param.addValue("policyNo", policyNo);
		param.addValue("paymentMethod", paymentMethod);
		param.addValue("amount", amount);
		param.addValue("bankAccountNo", bankAccountNo);
		param.addValue("accountType", accountType);
		param.addValue("bankName", bankName);
		param.addValue("branchName", branchName);
		param.addValue("micrCode", micrCode);
		param.addValue("ifsc", ifsc);
		param.addValue("payoutHoldTillDate", payoutHoldTillDate);
		param.addValue("payoutReason", payoutReason);
		param.addValue("surrenderValue", surrenderValue);
		param.addValue("prnNo", prnNo);
		param.addValue("mReprocessing", mReprocessing);
		param.addValue("loanAccountNo", loanAccountNo);
		paramList.add(param);

	}
// ================================================================================================================================================================================================

	@Override
	public String insertNameValidation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_NameValidationCheque]");
		String sql = "insert into [payout].[dbo].[tbl_NameValidationCheque]([PAYDATE],[AUTHDATE],[CLNTNUM],[REQNNO],[CHEQNO],[PAYAMT],[REQNTYPE],[CHDRNUM],[TTMPRCNO],[SALUTL],[LGIVNAME],[LSURNAME],[CLTADDR01],[CLTADDR02],[CLTADDR03],[CLTADDR04],[CLTADDR05],[LANDMARK],[CLTPCODE],[RMBLPHONE],[STDHOME01],[STDHOME02],[HOMEPH01],[HOMEPH02],[DESCRIPTION],[CNTTYPE],[CTYPEDES],[AGNTNUM],[AGGIVNAME],[AGSURNAME],[AGNTAD01],[AGNTAD02],[AGNTAD03],[AGNTAD04],[AGNTAD05],[LNDMARK],[PCODE],[GROSSPREM],[PMISCCHG],[SDUTY],[ASGNIND],[CPDATE],[SINSTAMT],[PTDATE],[SPLINDIC],[MBNKREF],[RSTAFLAG],[RINTERNET],[EMAILOFF],[AGSTDHOM01],[AGSTDHOM02],[AGHOMEPH01],[AGHOMEPH02],[AGEMAILOFF],[PYMTSURC],[ADSC01],[ADSC02],[ADSC03],[ADSC04],[ADSC05],[ADSC06],[ADSC07],[ADSC08],[ADSC09],[ADSC10],[FOR_ATT_OF],[NETAMT],[BANKACCKEY],[IFSC],[BANKKEY],[BANKDESC],[BRANCHDESC],[BANKACCDSC],[REMITTYPE],[RECDATE],[AUTHCODE],[COLLAMT],[STATCODE],[COWNNUM],[ASGNNUM],[BNYCLT],[PRMDETAILS],[MLRESIND],[CHDRSTCD_E],[NOTELINE01],[NOTELINE02],[NOTELINE03],[NOTELINE04],[NOTELINE05],[ZISOLNAME],[DESCR],[TDSTOT],[GROSS],[DISCREPANCY_REASON],[SAMPLER_NAME],[DISCREPANCY_REASON1],[FILE_NAME],[VENDOR_NAME],[ACCOUNT_NO],[MAIL_LOT],[IPRU_REMARK],[STATUS],[OUTPUT],[SHIFT],[TIME],[AUDIT],[AUDIT_REASON],[FINAL_REMARK],[CROSS_REF_POLICY_NO],[REMARK],[REASON],[CUSTOMER_NAME],[SPOOL_NAME],[ACCOUNT_NO2],[IFSC_CODE],[RS1_NAME],[OSTATUS],[REMARK_ONERS],[ODATE],[TF_ACNO],[TF_IFSCCODE],[TRUE_FALSE],[FINAL_REMARK_ONERS],[ORIGINAL_NAME_RS1],[REMARKS],[CHECKER_NAME],[upl_name],[upl_date]) values (:payDate, :authDate, :clntNum, :reqnNo, :cheqNo, :payAmt, :reqnType, :chdrNum, :ttmprcNo, :salutl, :lgivName, :lSurname, :cltAddr01, :cltAddr02, :cltAddr03, :cltAddr04, :cltAddr05, :landmark, :cltPcode, :rmblPhone, :stdHome01, :stdHome02, :homePh01, :homePh02, :description, :cntType, :cTypeDes, :agntNum, :agGivName, :agSurname, :agntAd01, :agntAd02, :agntAd03, :agntAd04, :agntAd05, :agntLandmark, :agntPcode, :grossPrem, :pMiscChg, :sduty, :tASGNIND, :tCPDATE, :tSINSTAMT, :tPTDATE, :tSPLINDIC, :tMBNKREF, :tRSTAFLAG, :tRINTERNET, :tEMAILOFF, :tAGSTDHOM01, :tAGSTDHOM02, :tAGHOMEPH01, :tAGHOMEPH02, :tAGEMAILOFF, :tPYMTSURC, :tADSC01, :tADSC02, :tADSC03, :tADSC04, :tADSC05, :tADSC06, :tADSC07, :tADSC08, :tADSC09, :tADSC10, :tFOR_ATT_OF, :tNETAMT, :tBANKACCKEY, :tIFSC, :tBANKKEY, :tBANKDESC, :tBRANCHDESC, :tBANKACCDSC, :tREMITTYPE, :tRECDATE, :tAUTHCODE, :tCOLLAMT, :tSTATCODE, :tCOWNNUM, :ASGNNUM, :tBNYCLT, :tPRMDETAILS, :tMLRESIND, :tCHDRSTCD_E, :NOTELINE01, :NOTELINE02, :NOTELINE03, :NOTELINE04, :NOTELINE05, :ZISOLNAME, :DESCR, :TDSTOT, :GROSS, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :accNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :IFSC_Code, :RS1_Name, :oStatus, :remarkOners, :odate, :TF_acno, :TF_ifsccode, :trueFalse, :finalRemarkOners, :originalNameRS1, :remarks, :checkerName,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertNameValidation(sql, paramList);
	}

	@Override
	public void insertNameValidation(String payDate, String authDate, String clntNum, String reqnNo, String cheqNo,
			String payAmt, String reqnType, String chdrNum, String ttmprcNo, String salutl, String lgivName,
			String lSurname, String cltAddr01, String cltAddr02, String cltAddr03, String cltAddr04, String cltAddr05,
			String landmark, String cltPcode, String rmblPhone, String stdHome01, String stdHome02, String homePh01,
			String homePh02, String description, String cntType, String cTypeDes, String agntNum, String agGivName,
			String agSurname, String agntAd01, String agntAd02, String agntAd03, String agntAd04, String agntAd05,
			String agntLandmark, String agntPcode, String grossPrem, String pMiscChg, String sduty, String tASGNIND,
			String tCPDATE, String tSINSTAMT, String tPTDATE, String tSPLINDIC, String tMBNKREF, String tRSTAFLAG,
			String tRINTERNET, String tEMAILOFF, String tAGSTDHOM01, String tAGSTDHOM02, String tAGHOMEPH01,
			String tAGHOMEPH02, String tAGEMAILOFF, String tPYMTSURC, String tADSC01, String tADSC02, String tADSC03,
			String tADSC04, String tADSC05, String tADSC06, String tADSC07, String tADSC08, String tADSC09,
			String tADSC10, String tFOR_ATT_OF, String tNETAMT, String tBANKACCKEY, String tIFSC, String tBANKKEY,
			String tBANKDESC, String tBRANCHDESC, String tBANKACCDSC, String tREMITTYPE, String tRECDATE,
			String tAUTHCODE, String tCOLLAMT, String tSTATCODE, String tCOWNNUM, String ASGNNUM, String tBNYCLT,
			String tPRMDETAILS, String tMLRESIND, String tCHDRSTCD_E, String NOTELINE01, String NOTELINE02,
			String NOTELINE03, String NOTELINE04, String NOTELINE05, String ZISOLNAME, String DESCR, String TDSTOT,
			String GROSS, String discrepancyReason, String samplerName, String discrepancyReason1, String fileName,
			String vendorName, String accNo, String mailLot, String ipruRemark, String status, String output,
			String shift, String time, String audit, String auditReason, String finalRemark, String crossRefPolicyNo,
			String remark, String reason, String customerName, String spoolName, String accountNo, String IFSC_Code,
			String RS1_Name, String oStatus, String remarkOners, String odate, String TF_acno, String TF_ifsccode,
			String trueFalse, String finalRemarkOners, String originalNameRS1, String remarks, String checkerName,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntNum", clntNum);
		param.addValue("reqnNo", reqnNo);
		param.addValue("cheqNo", cheqNo);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
		param.addValue("chdrNum", chdrNum);
		param.addValue("ttmprcNo", ttmprcNo);
		param.addValue("salutl", salutl);
		param.addValue("lgivName", lgivName);
		param.addValue("lSurname", lSurname);
		param.addValue("cltAddr01", cltAddr01);
		param.addValue("cltAddr02", cltAddr02);
		param.addValue("cltAddr03", cltAddr03);
		param.addValue("cltAddr04", cltAddr04);
		param.addValue("cltAddr05", cltAddr05);
		param.addValue("landmark", landmark);
		param.addValue("cltPcode", cltPcode);
		param.addValue("rmblPhone", rmblPhone);
		param.addValue("stdHome01", stdHome01);
		param.addValue("stdHome02", stdHome02);
		param.addValue("homePh01", homePh01);
		param.addValue("homePh02", homePh02);
		param.addValue("description", description);
		param.addValue("cntType", cntType);
		param.addValue("cTypeDes", cTypeDes);
		param.addValue("agntNum", agntNum);
		param.addValue("agGivName", agGivName);
		param.addValue("agSurname", agSurname);
		param.addValue("agntAd01", agntAd01);
		param.addValue("agntAd02", agntAd02);
		param.addValue("agntAd03", agntAd03);
		param.addValue("agntAd04", agntAd04);
		param.addValue("agntAd05", agntAd05);
		param.addValue("agntLandmark", agntLandmark);
		param.addValue("agntPcode", agntPcode);
		param.addValue("grossPrem", grossPrem);
		param.addValue("pMiscChg", pMiscChg);
		param.addValue("sduty", sduty);
		param.addValue("tASGNIND", tASGNIND);
		param.addValue("tCPDATE", tCPDATE);
		param.addValue("tSINSTAMT", tSINSTAMT);
		param.addValue("tPTDATE", tPTDATE);
		param.addValue("tSPLINDIC", tSPLINDIC);
		param.addValue("tMBNKREF", tMBNKREF);
		param.addValue("tRSTAFLAG", tRSTAFLAG);
		param.addValue("tRINTERNET", tRINTERNET);
		param.addValue("tEMAILOFF", tEMAILOFF);
		param.addValue("tAGSTDHOM01", tAGSTDHOM01);
		param.addValue("tAGSTDHOM02", tAGSTDHOM02);
		param.addValue("tAGHOMEPH01", tAGHOMEPH01);
		param.addValue("tAGHOMEPH02", tAGHOMEPH02);
		param.addValue("tAGEMAILOFF", tAGEMAILOFF);
		param.addValue("tPYMTSURC", tPYMTSURC);
		param.addValue("tADSC01", tADSC01);
		param.addValue("tADSC02", tADSC02);
		param.addValue("tADSC03", tADSC03);
		param.addValue("tADSC04", tADSC04);
		param.addValue("tADSC05", tADSC05);
		param.addValue("tADSC06", tADSC06);
		param.addValue("tADSC07", tADSC07);
		param.addValue("tADSC08", tADSC08);
		param.addValue("tADSC09", tADSC09);
		param.addValue("tADSC10", tADSC10);
		param.addValue("tFOR_ATT_OF", tFOR_ATT_OF);
		param.addValue("tNETAMT", tNETAMT);
		param.addValue("tBANKACCKEY", tBANKACCKEY);
		param.addValue("tIFSC", tIFSC);
		param.addValue("tBANKKEY", tBANKKEY);
		param.addValue("tBANKDESC", tBANKDESC);
		param.addValue("tBRANCHDESC", tBRANCHDESC);
		param.addValue("tBANKACCDSC", tBANKACCDSC);
		param.addValue("tREMITTYPE", tREMITTYPE);
		param.addValue("tRECDATE", tRECDATE);
		param.addValue("tAUTHCODE", tAUTHCODE);
		param.addValue("tCOLLAMT", tCOLLAMT);
		param.addValue("tSTATCODE", tSTATCODE);
		param.addValue("tCOWNNUM", tCOWNNUM);
		param.addValue("ASGNNUM", ASGNNUM);
		param.addValue("tBNYCLT", tBNYCLT);
		param.addValue("tPRMDETAILS", tPRMDETAILS);
		param.addValue("tMLRESIND", tMLRESIND);
		param.addValue("tCHDRSTCD_E", tCHDRSTCD_E);
		param.addValue("NOTELINE01", NOTELINE01);
		param.addValue("NOTELINE02", NOTELINE02);
		param.addValue("NOTELINE03", NOTELINE03);
		param.addValue("NOTELINE04", NOTELINE04);
		param.addValue("NOTELINE05", NOTELINE05);
		param.addValue("ZISOLNAME", ZISOLNAME);
		param.addValue("DESCR", DESCR);
		param.addValue("TDSTOT", TDSTOT);
		param.addValue("GROSS", GROSS);
		param.addValue("discrepancyReason", discrepancyReason);
		param.addValue("samplerName", samplerName);
		param.addValue("discrepancyReason1", discrepancyReason1);
		param.addValue("fileName", fileName);
		param.addValue("vendorName", vendorName);
		param.addValue("accNo", accNo);
		param.addValue("mailLot", mailLot);
		param.addValue("ipruRemark", ipruRemark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditReason", auditReason);
		param.addValue("finalRemark", finalRemark);
		param.addValue("crossRefPolicyNo", crossRefPolicyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customerName", customerName);
		param.addValue("spoolName", spoolName);
		param.addValue("accountNo", accountNo);
		param.addValue("IFSC_Code", IFSC_Code);
		param.addValue("RS1_Name", RS1_Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("odate", odate);
		param.addValue("TF_acno", TF_acno);
		param.addValue("TF_ifsccode", TF_ifsccode);
		param.addValue("trueFalse", trueFalse);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRS1", originalNameRS1);
		param.addValue("remarks", remarks);
		param.addValue("checkerName", checkerName);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertStaleReversal(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_StaleReversalCheque]");
		String sql = "insert into [payout].[dbo].[tbl_StaleReversalCheque]([CallId],[PolicyNo],[TranNo],[upl_date],[upl_name]) values (:callId,:policyNo,:tranNo, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertStaleReversal(sql, paramList);
	}

	@Override
	public void insertStaleReversal(String callId, String policyNo, String tranNo,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("tranNo", tranNo);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertunclaimReversal(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_UmclaimReversalCheque]");
		String sql = "insert into [payout].[dbo].[tbl_UmclaimReversalCheque]([Status],[RunDate],[StartTime],[EndTime],[t],[MessageData],[PolicyNo],[tranNo],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:t,:messageData,:policyNo,:tranNo, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertunclaimReversal(sql, paramList);
	}

	@Override
	public void insertunclaimReversal(String status, String runDate, String startTime, String endTime, String t,
			String messageData, String policyNo, String tranNo, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("status", status);
		param.addValue("runDate", runDate);
		param.addValue("startTime", startTime);
		param.addValue("endTime", endTime);
		param.addValue("t", t);
		param.addValue("messageData", messageData);
		param.addValue("policyNo", policyNo);
		param.addValue("tranNo", tranNo);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertunclaim(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_UmclaimCheque]");
		String sql = "insert into [payout].[dbo].[tbl_UmclaimCheque]([Status],[RunDate],[StartTime],[EndTime],[Messages],[MessageData],[contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertunclaim(sql, paramList);
	}

	@Override
	public void insertunclaim(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("status", status);
		param.addValue("runDate", runDate);
		param.addValue("startTime", startTime);
		param.addValue("endTime", endTime);
		param.addValue("messages", messages);
		param.addValue("messageData", messageData);
		param.addValue("contract", contract);
		param.addValue("trnNo1", trnNo1);
		param.addValue("trnNum1", trnNum1);
		param.addValue("trnAmt1", trnAmt1);
		param.addValue("trnNo2", trnNo2);
		param.addValue("trnNum2", trnNum2);
		param.addValue("trnAmt2", trnAmt2);
		param.addValue("trnNo3", trnNo3);
		param.addValue("trnNum3", trnNum3);
		param.addValue("trnAmt3", trnAmt3);
		param.addValue("trnNo4", trnNo4);
		param.addValue("trnNum4", trnNum4);
		param.addValue("trnAmt4", trnAmt4);
		param.addValue("trnNo5", trnNo5);
		param.addValue("trnNum5", trnNum5);
		param.addValue("trnAmt5", trnAmt5);

		paramList.add(param);

	}

	// ================================================================================================================================================================================================
	@Override
	public String insertStopPaymentConfirmation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_StopPaymentConfirmation]");
		String sql = "insert into [payout].[dbo].[tbl_StopPaymentConfirmation]([DATE],[CASE],[PRNNo],[CHQAMT],[CHQDate],[Cheque],[NAMEOFCUSTOMER],[Policyno],[Typed],[Callid],[Clarifications],[Name],[Remarks],[RemarksII],[Formula],[upl_date],[upl_name]) values (:date,:caseNumber,:prnNo,:chqAmt,:chqDate,:chequeNumber,:customerName,:policyNo,:typed,:callId,:clarifications,:name,:remarks,:remarksII,:formula (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertStopPaymentConfirmation(sql, paramList);
	}

	@Override
	public void insertStopPaymentConfirmation(String date, String caseNumber, String prnNo, String chqAmt,
			String chqDate, String chequeNumber, String customerName, String policyNo, String typed, String callId,
			String clarifications, String name, String remarks, String remarksII, String formula,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("caseNumber", caseNumber);
		param.addValue("prnNo", prnNo);
		param.addValue("chqAmt", chqAmt);
		param.addValue("chqDate", chqDate);
		param.addValue("chequeNumber", chequeNumber);
		param.addValue("customerName", customerName);
		param.addValue("policyNo", policyNo);
		param.addValue("typed", typed);
		param.addValue("callId", callId);
		param.addValue("clarifications", clarifications);
		param.addValue("name", name);
		param.addValue("remarks", remarks);
		param.addValue("remarksII", remarksII);
		param.addValue("formula", formula);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertSCWFConfirmationRevrsal(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SCWFConfirmation]");
		String sql = "insert into [payout].[dbo].[tbl_SCWFConfirmation]([CallId],[PolicyNo],[TranNo],[Remark],[upl_date],[upl_name]) values (:callId,:policyNo,:tranNo,:remark, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertSCWFConfirmationRevrsal(sql, paramList);
	}

	@Override
	public void insertSCWFConfirmationRevrsal(String callId, String policyNo, String tranNo, String remark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("tranNo", tranNo);
		param.addValue("remark", remark);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertSCWFConfirmation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[ChequeScwfConfirmation]");
		String sql = "insert into [payout].[dbo].[ChequeScwfConfirmation]([CallID],[PolicyNo],[CustomerName],[KeyNo],[CallCloseDate],[upl_date],[upl_name]) values (:callId,:policyNo,:customerName,:keyNo,:callCloseDate, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertSCWFConfirmation(sql, paramList);
	}

	@Override
	public void insertSCWFConfirmation(String callId, String policyNo, String customerName, String keyNo,
			String callCloseDate, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callId", callId);
		param.addValue("policyNo", policyNo);
		param.addValue("customerName", customerName);
		param.addValue("keyNo", keyNo);
		param.addValue("callCloseDate", callCloseDate);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertRepatStatus(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[ChequeRepatStatus]");
		String sql = "insert into [payout].[dbo].[ChequeRepatStatus]([PolicyNo],[Remark],[Reason],[upl_date],[upl_name]) values (:policyNo,:remark,:reason,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertRepatStatus(sql, paramList);
	}

	@Override
	public void insertRepatStatus(String policyNo, String remark, String reason,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertGokurfile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[ChequeRepatStatus]");
		String sql = "insert into [payout].[dbo].[ChequeGokur]([LOCATION],[Groupname],[Subgroup],[Assignee],[upl_date],[upl_name]) values (:location,:groupname,:subgroup,:assignee,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertGokur(sql, paramList);
	}

	@Override
	public void insertGokurfile(String location, String groupname, String subgroup, String assignee,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("location", location);
		param.addValue("groupname", groupname);
		param.addValue("subgroup", subgroup);
		param.addValue("assignee", assignee);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertprnUpload(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();
		String sql = "insert into [payout].[dbo].[chequePRNUpload]([policyno],[callid],[prn],[upl_date],[upl_name]) values (:policyNo,:callId,:prn,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertPrnUpload(sql, paramList);
	}

	@Override
	public void insertprnUpload(String policyNo, String callId, String prn, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("policyNo", policyNo);
		param.addValue("callId", callId);
		param.addValue("prn", prn);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertIPRUNameConfirmation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[IPRUConfirmationCheque]");
		String sql = "insert into [payout].[dbo].[IPRUConfirmationCheque]([Date],[PolicyNo],[ApplicationNo],[PRN],[ProcessName],[PayoutValueRs],[OwnerLAAsPerLifeAsia],[AsPerBankProofName],[Rs1Name],[FullNameAsKYC],[REASON],[FinalRemark],[upl_date],[upl_name]) values (:date,:policyNo,:applicationNo,:prn,:processName,:payoutValueRs,:ownerOrLAAsPerLifeAsia,:asPerBankProofName,:rs1Name,:fullNameAsKYC,:reason,:finalRemark, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertIPRUNameConfirmation(sql, paramList);
	}

	@Override
	public void insertIPRUNameConfirmation(String date, String policyNo, String applicationNo, String prn,
			String processName, String payoutValueRs, String ownerOrLAAsPerLifeAsia, String asPerBankProofName,
			String rs1Name, String fullNameAsKYC, String reason, String finalRemark,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("policyNo", policyNo);
		param.addValue("applicationNo", applicationNo);
		param.addValue("prn", prn);
		param.addValue("processName", processName);
		param.addValue("payoutValueRs", payoutValueRs);
		param.addValue("ownerOrLAAsPerLifeAsia", ownerOrLAAsPerLifeAsia);
		param.addValue("asPerBankProofName", asPerBankProofName);
		param.addValue("rs1Name", rs1Name);
		param.addValue("fullNameAsKYC", fullNameAsKYC);
		param.addValue("reason", reason);
		param.addValue("finalRemark", finalRemark);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertReconTeamReply(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_ReconTeamReplyCheque]");
		String sql = "insert into [payout].[dbo].[tbl_ReconTeamReplyCheque]([Date],[callId],[PaymentRequestNoPRN],[ChequeDate],[ChequeNo],[ChequeDateF],[CustomerName],[ClientID],[Amt],[ReconStatus],[upl_date],[upl_name]) values (:date,:callId,:paymentRequestNo,:chequeDate,:chequeNo,:chequeDateF,:customerName,:clientID,:amt,:reconStatus, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertReconTeamReply(sql, paramList);
	}

//	@Override
//	public void insertReconTeamReply(String date, String callId, String paymentRequestNo, String chequeDate,
//			String chequeNo, String chequeDateF, String customerName, String clientID, String amt, String reconStatus,
//			List<MapSqlParameterSource> paramList) {
//		MapSqlParameterSource param = new MapSqlParameterSource();
//		param.addValue("date", date);
//		param.addValue("callId", callId);
//		param.addValue("paymentRequestNo", paymentRequestNo);
//		param.addValue("chequeDate", chequeDate);
//		param.addValue("chequeNo", chequeNo);
//		param.addValue("chequeDateF", chequeDateF);
//		param.addValue("customerName", customerName);
//		param.addValue("clientID", clientID);
//		param.addValue("amt", amt);
//		param.addValue("reconStatus", reconStatus);
//		paramList.add(param);
//
//	}

	@Override
	public void insertReconTeamReply(Date date, String callId, String paymentRequestNo, String chequeDate,
			String chequeNo, String chequeDateF, String customerName, BigInteger clientID, Double amt,
			String reconStatus, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("date", date);
		param.addValue("callId", callId);
		param.addValue("paymentRequestNo", paymentRequestNo);
		param.addValue("chequeDate", chequeDate);
		param.addValue("chequeNo", chequeNo);
		param.addValue("chequeDateF", chequeDateF);
		param.addValue("customerName", customerName);
		param.addValue("clientID", clientID);
		param.addValue("amt", amt);
		param.addValue("reconStatus", reconStatus);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertChequeOneRs(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("truncate table [payout].[dbo].[tbl_ChequeOneRs]");
		String sql = "INSERT INTO [payout].[dbo].[tbl_ChequeOneRs] ([PAYDATE], [AUTHDATE], [CLNTNUM], [REQNNO], [CHEQNO], [PAYAMT], [REQNTYPE], [CHDRNUM], [TTMPRCNO], [SALUTL], [LGIVNAME], [LSURNAME], [CLTADDR01], [CLTADDR02], [CLTADDR03], [CLTADDR04], [CLTADDR05], [LANDMARK], [CLTPCODE], [RMBLPHONE], [STDHOME01], [STDHOME02], [HOMEPH01], [HOMEPH02], [DESCRIPTION], [CNTTYPE], [CTYPEDES], [AGNTNUM], [AGGIVNAME], [AGSURNAME], [AGNTAD01], [AGNTAD02], [AGNTAD03], [AGNTAD04], [AGNTAD05], [LNDMARK], [PCODE], [GROSSPREM], [PMISCCHG], [SDUTY], [ASGNIND], [CPDATE], [SINSTAMT], [PTDATE], [SPLINDIC], [MBNKREF], [RSTAFLAG], [RINTERNET], [EMAILOFF], [AGSTDHOM01], [AGSTDHOM02], [AGHOMEPH01], [AGHOMEPH02], [AGEMAILOFF], [PYMTSURC], [ADSC01], [ADSC02], [ADSC03], [ADSC04], [ADSC05], [ADSC06], [ADSC07], [ADSC08], [ADSC09], [ADSC10], [FOR_ATT_OF], [NETAMT], [BANKACCKEY], [IFSC], [BANKKEY], [BANKDESC], [BRANCHDESC], [BANKACCDSC], [REMITTYPE], [RECDATE], [AUTHCODE], [COLLAMT], [STATCODE], [COWNNUM], [ASGNNUM], [BNYCLT], [PRMDETAILS], [MLRESIND], [CHDRSTCD_E], [NOTELINE01], [NOTELINE02], [NOTELINE03], [NOTELINE04], [NOTELINE05], [ZISOLNAME], [DESCR], [TDSTOT], [GROSS], [Discrepancy_Reason], [Sampler_Name], [Discrepancy_Reason1], [File_Name], [Vendor_Name], [A_c_No], [Mail_Lot], [ipru_Remark], [StatusChq], [OutputChq], [ShiftChq], [TimeChq], [auditChq], [Audit_Reason], [Final_Remark], [Cross_Ref_Policy_No], [Remark], [Reason], [Customer_Name], [Spool_Name], [AccountNo], [IFSC_Code], [RS1_Name], [oStatus], [RemarkOners], [odate], [T_F_acno], [T_F_ifsccode], [True_False], [FinalRemarkOners], [OriginalNameRS1], [Remark2], [Checker_Name], [upl_date], [upl_name])\r\n"
				+ "VALUES (:payDate, :authDate, :clntnum, :reqnno, :cheqno, :payAmt, :reqnType, :chdrnum, :ttmprcno, :salutl, :lgivname, :lsurname, :cltaddr01, :cltaddr02, :cltaddr03, :cltaddr04, :cltaddr05, :landmark, :cltpcode, :rmblphone, :stdhome01, :stdhome02, :homeph01, :homeph02, :description, :cnttype, :ctypeDes, :agntnum, :aggivname, :agsurname, :agntad01, :agntad02, :agntad03, :agntad04, :agntad05, :lndmark, :pcode, :grossPrem, :pmiscchg, :sduty, :asgnind, :cpdate, :sinstamt, :ptdate, :splindic, :mbnkref, :rstaflag, :rinternet, :emailoff, :agstdhom01, :agstdhom02, :aghomeph01, :aghomeph02, :agemailoff, :pymtsurc, :adsc01, :adsc02, :adsc03, :adsc04, :adsc05, :adsc06, :adsc07, :adsc08, :adsc09, :adsc10, :forAttOf, :netAmt, :bankAccKey, :ifsc, :bankKey, :bankDesc, :branchDesc, :bankAccDsc, :remitType, :recDate, :authCode, :collAmt, :statCode, :cownNum, :asgnNum, :bnyClt, :prmDetails, :mlResInd, :chdrstcd_e, :noteLine01, :noteLine02, :noteLine03, :noteLine04, :noteLine05, :zisolName, :descr, :tdstot, :gross, :discrepancyReason, :samplerName, :discrepancyReason1, :fileName, :vendorName, :acNo, :mailLot, :ipruRemark, :status, :output, :shift, :time, :audit, :auditReason, :finalRemark, :crossRefPolicyNo, :remark, :reason, :customerName, :spoolName, :accountNo, :ifscCode, :rs1Name, :oStatus, :remarkOners, :odate, :tfAcNo, :tfIfscCode, :trueFalse, :finalRemarkOners, :originalNameRS1, :remark2,:checkerName, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertChequeOneRs(sql, paramList);

	}

	@Override
	public void insertChequeOneRs(String payDate, String authDate, String clntnum, String reqnno, String cheqno,
			String payAmt, String reqnType, String chdrnum, String ttmprcno, String salutl, String lgivname,
			String lsurname, String cltaddr01, String cltaddr02, String cltaddr03, String cltaddr04, String cltaddr05,
			String landmark, String cltpcode, String rmblphone, String stdhome01, String stdhome02, String homeph01,
			String homeph02, String description, String cnttype, String ctypeDes, String agntnum, String aggivname,
			String agsurname, String agntad01, String agntad02, String agntad03, String agntad04, String agntad05,
			String lndmark, String pcode, String grossPrem, String pmiscchg, String sduty, String asgnind,
			String cpdate, String sinstamt, String ptdate, String splindic, String mbnkref, String rstaflag,
			String rinternet, String emailoff, String agstdhom01, String agstdhom02, String aghomeph01,
			String aghomeph02, String agemailoff, String pymtsurc, String adsc01, String adsc02, String adsc03,
			String adsc04, String adsc05, String adsc06, String adsc07, String adsc08, String adsc09, String adsc10,
			String forAttOf, String netAmt, String bankAccKey, String ifsc, String bankKey, String bankDesc,
			String branchDesc, String bankAccDsc, String remitType, String recDate, String authCode, String collAmt,
			String statCode, String cownNum, String asgnNum, String bnyClt, String prmDetails, String mlResInd,
			String chdrstcd_e, String noteLine01, String noteLine02, String noteLine03, String noteLine04,
			String noteLine05, String zisolName, String descr, String tdstot, String gross, String discrepancyReason,
			String samplerName, String discrepancyReason1, String fileName, String vendorName, String acNo,
			String mailLot, String ipruRemark, String status, String output, String shift, String time, String audit,
			String auditReason, String finalRemark, String crossRefPolicyNo, String remark, String reason,
			String customerName, String spoolName, String accountNo, String ifscCode, String rs1Name, String oStatus,
			String remarkOners, String odate, String tfAcNo, String tfIfscCode, String trueFalse,
			String finalRemarkOners, String originalNameRS1, String remark2, String checkerName,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payDate", payDate);
		param.addValue("authDate", authDate);
		param.addValue("clntnum", clntnum);
		param.addValue("reqnno", reqnno);
		param.addValue("cheqno", cheqno);
		param.addValue("payAmt", payAmt);
		param.addValue("reqnType", reqnType);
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
		param.addValue("ctypeDes", ctypeDes);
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
		param.addValue("grossPrem", grossPrem);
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
		param.addValue("forAttOf", forAttOf);
		param.addValue("netAmt", netAmt);
		param.addValue("bankAccKey", bankAccKey);
		param.addValue("ifsc", ifsc);
		param.addValue("bankKey", bankKey);
		param.addValue("bankDesc", bankDesc);
		param.addValue("branchDesc", branchDesc);
		param.addValue("bankAccDsc", bankAccDsc);
		param.addValue("remitType", remitType);
		param.addValue("recDate", recDate);
		param.addValue("authCode", authCode);
		param.addValue("collAmt", collAmt);
		param.addValue("statCode", statCode);
		param.addValue("cownNum", cownNum);
		param.addValue("asgnNum", asgnNum);
		param.addValue("bnyClt", bnyClt);
		param.addValue("prmDetails", prmDetails);
		param.addValue("mlResInd", mlResInd);
		param.addValue("chdrstcd_e", chdrstcd_e);
		param.addValue("noteLine01", noteLine01);
		param.addValue("noteLine02", noteLine02);
		param.addValue("noteLine03", noteLine03);
		param.addValue("noteLine04", noteLine04);
		param.addValue("noteLine05", noteLine05);
		param.addValue("zisolName", zisolName);
		param.addValue("descr", descr);
		param.addValue("tdstot", tdstot);
		param.addValue("gross", gross);
		param.addValue("discrepancyReason", discrepancyReason);
		param.addValue("samplerName", samplerName);
		param.addValue("discrepancyReason1", discrepancyReason1);
		param.addValue("fileName", fileName);
		param.addValue("vendorName", vendorName);
		param.addValue("acNo", acNo);
		param.addValue("mailLot", mailLot);
		param.addValue("ipruRemark", ipruRemark);
		param.addValue("status", status);
		param.addValue("output", output);
		param.addValue("shift", shift);
		param.addValue("time", time);
		param.addValue("audit", audit);
		param.addValue("auditReason", auditReason);
		param.addValue("finalRemark", finalRemark);
		param.addValue("crossRefPolicyNo", crossRefPolicyNo);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("customerName", customerName);
		param.addValue("spoolName", spoolName);
		param.addValue("accountNo", accountNo);
		param.addValue("ifscCode", ifscCode);
		param.addValue("rs1Name", rs1Name);
		param.addValue("oStatus", oStatus);
		param.addValue("remarkOners", remarkOners);
		param.addValue("odate", odate);
		param.addValue("tfAcNo", tfAcNo);
		param.addValue("tfIfscCode", tfIfscCode);
		param.addValue("trueFalse", trueFalse);
		param.addValue("finalRemarkOners", finalRemarkOners);
		param.addValue("originalNameRS1", originalNameRS1);
		param.addValue("remark2", remark2);
		param.addValue("checkerName", checkerName);
		paramList.add(param);
	}
	// ================================================================================================================================================================================================

	@Override
	public String insertChequeStopPaymentResponce(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[Tbl_ChequeStopPaymentResponce]");
		String sql = "INSERT INTO [payout].[dbo].[Tbl_ChequeStopPaymentResponce] ([PayTo],[InstrumentAmount],[InstrumentNo],[PaymentInstruction_Date],[Authorizer1],[Status],[CustomerRefNo],[CustomerAccountNo],[PaymentProductCode],[PaymentRefNo],[SPLMakerCode],[SPLMakerDate],[SPLCheckerCode],[SPLCheckerDate],[ReactMakerCode],[ReactMakerDate],[ReacTCheckerCODE],[ReacTCheckerDate],[upl_date],[upl_name]) VALUES (:payTo, :instrumentAmount, :instrumentNo, :paymentInstructionDate, :authorizer1, :status, :customerRefNo, :customerAccountNo, :paymentProductCode, :paymentRefNo, :sPLMakerCode, :sPLMakerDate, :sPLCheckerCode, :sPLCheckerDate, :reactMakerCode, :reactMakerDate, :reactCheckerCode, :ReactCheckerDate, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertStopPaymentResponce(sql, paramList);

	}

	@Override
	public void insertChequeStopPaymentResponce(String payTo, String instrumentAmount, String instrumentNo,
			String paymentInstructionDate, String authorizer1, String status, String customerRefNo,
			String customerAccountNo, String paymentProductCode, String paymentRefNo, String sPLMakerCode,
			String sPLMakerDate, String sPLCheckerCode, String sPLCheckerDate, String reactMakerCode,
			String reactMakerDate, String reactCheckerCode, String ReactCheckerDate,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("payTo", payTo);
		param.addValue("instrumentAmount", instrumentAmount);
		param.addValue("instrumentNo", instrumentNo);
		param.addValue("paymentInstructionDate", paymentInstructionDate);
		param.addValue("authorizer1", authorizer1);
		param.addValue("status", status);
		param.addValue("customerRefNo", customerRefNo);
		param.addValue("customerAccountNo", customerAccountNo);
		param.addValue("paymentProductCode", paymentProductCode);
		param.addValue("paymentRefNo", paymentRefNo);
		param.addValue("sPLMakerCode", sPLMakerCode);
		param.addValue("sPLMakerDate", sPLMakerDate);
		param.addValue("sPLCheckerCode", sPLCheckerCode);
		param.addValue("sPLCheckerDate", sPLCheckerDate);
		param.addValue("reactMakerCode", reactMakerCode);
		param.addValue("reactMakerDate", reactMakerDate);
		param.addValue("reactCheckerCode", reactCheckerCode);
		param.addValue("ReactCheckerDate", ReactCheckerDate);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================

	@Override
	public String insertAssignToMefile(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "INSERT INTO [payout].[dbo].[ChequeAssignToMe] ([CallID],[CustType],[RecvdDate],[RecvdTime],[DateAssign],[TimeAssign],[AssignedBy],[CallCategory],[MasterCallType],[CallType],[SubType],[Owner],[CommitTAT],[EscDate],[Tracker],[CallSourceRef],[State],[AGING],[Aging_HHMM],[HNI],[ProdCode],[NRI],[ApplicationNo],[PolicyNo],[ChannelDescription9],[upl_date],[upl_name])VALUES (:callID, :custType, :recvdDate, :recvdTime, :dateAssign,:timeAssign, :assignedBy, :callCategory, :masterCallType, :callType,:subType, :owner, :commitTAT, :escDate, :tracker,:callSourceRef, :state, :aging,:agingHHMM,:HNI,:prodCode,:NRI,:applicationNo,:policyNo,:channelDescription9, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertAssignToMefile(sql, paramList);

	}

	@Override
	public void insertAssignToMefile(String callID, String custType, String recvdDate, String recvdTime,
			String dateAssign, String timeAssign, String assignedBy, String callCategory, String masterCallType,
			String callType, String subType, String owner, String commitTAT, String escDate, String tracker,
			String callSourceRef, String state, String aging, String agingHHMM, String HNI, String prodCode, String NRI,
			String applicationNo, String policyNo, String channelDescription9, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callID", callID);
		param.addValue("custType", custType);
		param.addValue("recvdDate", recvdDate);
		param.addValue("recvdTime", recvdTime);
		param.addValue("dateAssign", dateAssign);
		param.addValue("timeAssign", timeAssign);
		param.addValue("assignedBy", assignedBy);
		param.addValue("callCategory", callCategory);
		param.addValue("masterCallType", masterCallType);
		param.addValue("callType", callType);
		param.addValue("subType", subType);
		param.addValue("owner", owner);
		param.addValue("commitTAT", commitTAT);
		param.addValue("escDate", escDate);
		param.addValue("tracker", tracker);
		param.addValue("callSourceRef", callSourceRef);
		param.addValue("state", state);
		param.addValue("aging", aging);
		param.addValue("agingHHMM", agingHHMM);
		param.addValue("HNI", HNI);
		param.addValue("prodCode", prodCode);
		param.addValue("NRI", NRI);
		param.addValue("applicationNo", applicationNo);
		param.addValue("policyNo", policyNo);
		param.addValue("channelDescription9", channelDescription9);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertAging(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "INSERT INTO [payout].[dbo].[ChequeAgeing] ([Ageing],[AgeingTat],[upl_date],[upl_name])VALUES (:aging, :agingTat, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertPayoutAgingfile(sql, paramList);

	}

	@Override
	public void insertAging(String aging, String agingTat, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("aging", aging);
		param.addValue("agingTat", agingTat);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	@Override
	public String insertRiskDeclineChq(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		String sql = "INSERT INTO [payout].[dbo].[tbl_RiskDeclineCheque] ([InwardDate],[ReceivedDate],[CallId],[PolicyNo],[CallSource],[Remark],[Reason],[Hold],[HoldCallId],[CALL_ID],[CALLDESC],[Department],[upl_date],[upl_name])VALUES (:inwarddate, :recvddate,:callid,:policyno,:callsource,:remark,:reason,:hold,:holdcallid,:callid1,:calldescno,:department, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertRiskDeclineChq(sql, paramList);

	}

	@Override
	public void insertRiskDeclineChq(String inwarddate, String recvddate, String callid, String policyno,
			String callsource, String remark, String reason, String hold, String holdcallid, String callid1,
			String calldescno, String department, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("inwarddate", inwarddate);
		param.addValue("recvddate", recvddate);
		param.addValue("callid", callid);
		param.addValue("policyno", policyno);
		param.addValue("callsource", callsource);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		param.addValue("hold", hold);
		param.addValue("holdcallid", holdcallid);
		param.addValue("callid1", callid1);
		param.addValue("calldescno", calldescno);
		param.addValue("department", department);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertAssignmentResolveChq(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("Truncate table [payout].[dbo].[tbl_CHQAssignmenResolve]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_CHQAssignmenResolve] ([Callid],[PolicyNo],[ClientNo],[Name],[FINALREMARK],[REMARK],[upl_date],[upl_name])VALUES (:callid, :policyno,:clientno,:name,:finalremark,:remark, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertAssignmentResolveChq(sql, paramList);

	}

	@Override
	public void insertAssignmentResolveChq(String callid, String policyno, String clientno, String name,
			String finalremark, String remark, List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("policyno", policyno);
		param.addValue("clientno", clientno);
		param.addValue("name", name);
		param.addValue("finalremark", finalremark);
		param.addValue("remark", remark);
		paramList.add(param);

	}
	// ================================================================================================================================================================================================



	// ================================================================================================================================================================================================

	@Override
	public String insertFCPDBo(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("Truncate table [payout].[dbo].[cheque_FCPDBO]");

		String sql = "INSERT INTO [payout].[dbo].[cheque_FCPDBO] ([Contract],[Code],[EffecDate],[TranNo],[Statcode],[upl_date],[upl_name])VALUES (:contractnumber, :code,:effecdate,:tranno,:statcode, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertFCPDBo(sql, paramList);

	}

	@Override
	public void insertFCPDBo(String contractnumber, String code, Double effecdate, Double tranno, String statcode,
			List<MapSqlParameterSource> paramList) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contractnumber", contractnumber);
		param.addValue("code", code);
		param.addValue("effecdate", effecdate);
		param.addValue("tranno", tranno);
		param.addValue("statcode", statcode);
		paramList.add(param);

	}

	// ================================================================================================================================================================================================

	@Override
	public String insertcheqAssiCheckingResolBo(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("Truncate table [payout].[dbo].[tbl_chequeAssignCheckResol]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_chequeAssignCheckResol] ([CallId] ,[PolicyNo] ,[CallSource] ,[Location1] ,[State] ,[Calldesc] ,[Days] ,[AccountNo] ,[IFSCCode] ,[NMCode],[Mode] ,[ClientNo] ,[Name] ,[AssigneeName] ,[AssigneeId] ,[Indicator] ,[ChekarName] ,[Remark],[Reason] ,[upl_date] ,[upl_name]) "
				+ "VALUES (:callid, :policyno,:callsource,:location1,:state,:calldesc,:days,:accountno,:ifsccode,:nmcode,:mode,"
				+ ":clientno,:name,:assigneename,:assigneeid,:indicator,:chekarname,:remark,:reason, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertcheqAssignResolve(sql, paramList);

	}

	@Override
	public void insertcheqAssiCheckingResolBo(String callid, String policyno, String callsource, String location1,
			String state, String calldesc, String days, String accountno, String ifsccode, String nmcode, String mode,
			String clientno, String name, String assigneename, String assigneeid, String indicator, String chekarname,
			String remark, String reason, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("policyno", policyno);
		param.addValue("callsource", callsource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("calldesc", calldesc);
		param.addValue("days", days);
		param.addValue("accountno", accountno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("nmcode", nmcode);
		param.addValue("mode", mode);
		param.addValue("clientno", clientno);
		param.addValue("name", name);
		param.addValue("assigneename", assigneename);
		param.addValue("assigneeid", assigneeid);
		param.addValue("indicator", indicator);
		param.addValue("chekarname", chekarname);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		paramList.add(param);
	}

	// ================================================================================================================================================================================================

	
	@Override
	public String insertChqSPS(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		jdbctemplate.update("Truncate table [payout].[dbo].[tbl_chequeAssignCheckResol]");

		String sql = "INSERT INTO [payout].[dbo].[tbl_chequeSPS] ([CallId] ,[PolicyNo] ,[CallSource] ,[Location1] ,[State] ,[Calldesc] ,[Days] ,[AccountNo] ,[IFSCCode] ,[NMCode],[Mode] ,[ClientNo] ,[Name] ,[AssigneeName] ,[AssigneeId] ,[Indicator] ,[ChekarName] ,[Remark],[Reason] ,[upl_date] ,[upl_name]) "
				+ "VALUES (:callid, :policyno,:callsource,:location1,:state,:calldesc,:days,:accountno,:ifsccode,:nmcode,:mode,"
				+ ":clientno,:name,:assigneename,:assigneeid,:indicator,:chekarname,:remark,:reason, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertcheqAssignResolve(sql, paramList);

	}

	@Override
	public void insertChqSPS(String callid, String policyno, String callsource, String location1,
			String state, String calldesc, String days, String accountno, String ifsccode, String nmcode, String mode,
			String clientno, String name, String assigneename, String assigneeid, String indicator, String chekarname,
			String remark, String reason, List<MapSqlParameterSource> paramList) {

		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("callid", callid);
		param.addValue("policyno", policyno);
		param.addValue("callsource", callsource);
		param.addValue("location1", location1);
		param.addValue("state", state);
		param.addValue("calldesc", calldesc);
		param.addValue("days", days);
		param.addValue("accountno", accountno);
		param.addValue("ifsccode", ifsccode);
		param.addValue("nmcode", nmcode);
		param.addValue("mode", mode);
		param.addValue("clientno", clientno);
		param.addValue("name", name);
		param.addValue("assigneename", assigneename);
		param.addValue("assigneeid", assigneeid);
		param.addValue("indicator", indicator);
		param.addValue("chekarname", chekarname);
		param.addValue("remark", remark);
		param.addValue("reason", reason);
		paramList.add(param);
	}
	
	// ================================================================================================================================================================================================

}
