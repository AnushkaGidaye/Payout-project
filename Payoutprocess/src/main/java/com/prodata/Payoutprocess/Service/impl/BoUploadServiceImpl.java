package com.prodata.Payoutprocess.Service.impl;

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

//		jdbctemplate.update("truncate table [payout].[dbo].[prn_reqiure]");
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_scwf]");
		String sql = "insert into [payout].[dbo].[tbl_scwf]([Status],[Run_Date],[Start_Time],[End_Time],[Messages],[Message_Data],[Contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5,(SELECT CAST( GETDATE() AS Date )),('"+ username + "'))";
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MwpaQuery1]");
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
	//-----------------------------------------------------------------------------------------------------------------------------------------

	@Override
	public String insertmwpaquery(List<MapSqlParameterSource> paramList2, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MwpaQuery2]");
		String sql = " insert into [payout].[dbo].[tbl_MwpaQuery2]([Contract],[ProductCode],[Statcode],[CustIndicator],[DeathDate],[Srcebus],[upl_date],[upl_name]) values (:contract,:productCode,:statCode,:custIndicator,:deathDate,:srcebus,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaquery(sql, paramList2);
	}

	@Override
	public void insertmwpaquery(String contract, String productCode, String statCode, String custIndicator,
			String deathDate, String srcebus, List<MapSqlParameterSource> paramList2) {
		MapSqlParameterSource param = new MapSqlParameterSource();
		param.addValue("contract", contract);
		param.addValue("productCode", productCode);
		param.addValue("statCode", statCode);
		param.addValue("custIndicator", custIndicator);
		param.addValue("deathDate", deathDate);
		param.addValue("srcebus", srcebus);
		paramList2.add(param);
	}

	
	//-----------------------------------------------------------------------------------------------------------------------------------------
	
	@Override
	public String insertmwpaReport5query(List<MapSqlParameterSource> paramList3, HttpSession s) {

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport5]");
		String sql = " insert into [payout].[dbo].[tbl_MWPAReport5]([Chdrnum],[Role],[Clntnum],[upl_date],[upl_name]) values (:chdrnum,:role,:clntnum,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaReport5query(sql, paramList3);
	}

	@Override
	public void insertmwpaReport5query(String chdrnum, String role,String clntnum,List<MapSqlParameterSource> paramList3) {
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_MWPAReport6]");
		String sql = " insert into [payout].[dbo].[tbl_MWPAReport6]([ClientNumber],[CustFullName],[upl_date],[upl_name]) values (:clientNumber,:custFullName,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertmwpaReport6query(sql, paramList4);
	}

	@Override
	public void insertmwpaReport6query(String clientNumber, String custFullName, List<MapSqlParameterSource> paramList4) {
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_stale]");
		String sql = "insert into [payout].[dbo].[tbl_stale]([Status],[RunDate],[StartTime],[EndTime],[Messages],[MessageData],[contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5,(SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertstale(sql, paramList);
	}

	@Override
	public void insertstale(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract,String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5, List<MapSqlParameterSource> paramList) {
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SparcCheque]");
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

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_UmclaimCheque]");
		String sql = "insert into [payout].[dbo].[tbl_UmclaimCheque]([Status],[RunDate],[StartTime],[EndTime],[Messages],[MessageData],[contract],[trnvalue1],[trn_no1],[amt1],[trnvalue2],[trn_no2],[amt2],[trnvalue3],[trn_no3],[amt3],[trnvalue4],[trn_no4],[amt4],[trnvalue5],[trn_no5],[amt5],[upl_date],[upl_name]) values (:status,:runDate,:startTime,:endTime,:messages,:messageData,:contract,:trnNo1,:trnNum1, :trnAmt1,:trnNo2,:trnNum2,:trnAmt2,:trnNo3,:trnNum3,:trnAmt3,:trnNo4,:trnNum4,:trnAmt4,:trnNo5,:trnNum5,:trnAmt5, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";
		return Bouplrepo.insertunclaim(sql, paramList);
	}

	@Override
	public void insertunclaim(String status, String runDate, String startTime, String endTime, String messages,
			String messageData, String contract, String trnNo1, String trnNum1, String trnAmt1, String trnNo2,
			String trnNum2, String trnAmt2, String trnNo3, String trnNum3, String trnAmt3, String trnNo4,
			String trnNum4, String trnAmt4, String trnNo5, String trnNum5, String trnAmt5, List<MapSqlParameterSource> paramList) {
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
	public String insertSCWFConfirmation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[tbl_SCWFConfirmation]");
		String sql = "insert into [payout].[dbo].[tbl_SCWFConfirmation]([CallId],[PolicyNo],[TranNo],[Remark],[upl_date],[upl_name]) values (:callId,:policyNo,:tranNo,:remark, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertStaleReversal(sql, paramList);
	}

	@Override
	public void insertSCWFConfirmation(String callId, String policyNo, String tranNo, String remark,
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
	public String insertIPRUNameConfirmation(List<MapSqlParameterSource> paramList, HttpSession s) {
		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

//		jdbctemplate.update("truncate table [payout].[dbo].[IPRUConfirmationCheque]");
		String sql = "insert into [payout].[dbo].[IPRUConfirmationCheque]([Date],[PolicyNo],[ApplicationNo],[PRN],[ProcessName],[PayoutValueRs],[OwnerLAAsPerLifeAsia],[AsPerBankProofName],[Rs1Name],[FullNameAsKYC],[REASON],[FinalRemark],[upl_date],[upl_name]) values (:date,:policyNo,:applicationNo,:prn,:processName,:payoutValueRs,:ownerOrLAAsPerLifeAsia,:asPerBankProofName,:rs1Name,:fullNameAsKYC,:reason,:finalRemark, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertStaleReversal(sql, paramList);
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

//		jdbctemplate.update("truncate table [payout].[dbo].[payout].[dbo].[tbl_ReconTeamReplyCheque]");
		String sql = "insert into [payout].[dbo].[tbl_ReconTeamReplyCheque]([Date],[callId],[PaymentRequestNoPRN],[ChequeDate],[ChequeNo],[ChequeDateF],[CustomerName],[ClientID],[Amt],[ReconStatus],[upl_date],[upl_name]) values (:date,:callId,:paymentRequestNo,:chequeDate,:chequeNo,:chequeDateF,:customerName,:clientID,:amt,:reconStatus, (SELECT CAST( GETDATE() AS Date )),('"
				+ username + "'))";

		return Bouplrepo.insertReconTeamReply(sql, paramList);
	}

	@Override
	public void insertReconTeamReply(String date, String callId, String paymentRequestNo, String chequeDate,
			String chequeNo, String chequeDateF, String customerName, String clientID, String amt, String reconStatus,
			List<MapSqlParameterSource> paramList) {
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
	
}
