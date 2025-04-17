package com.prodata.Payoutprocess.repo.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.BankRejectionCasesConsoModel;
import com.prodata.Payoutprocess.model.BankRejectionCasesModel;
import com.prodata.Payoutprocess.model.BankRejectionReversalModel;
import com.prodata.Payoutprocess.model.BaseFileModel;
import com.prodata.Payoutprocess.model.ElectronicPaymentDataModel;
import com.prodata.Payoutprocess.model.ExceptionSamplingReversalModel;
import com.prodata.Payoutprocess.model.IBANKModel;
import com.prodata.Payoutprocess.model.NEFT_DC_ECS_MasterConsoModel;
import com.prodata.Payoutprocess.model.NotepadModel;
import com.prodata.Payoutprocess.model.TotElectronicMonthModel;
import com.prodata.Payoutprocess.model.TotElectronicPaymentDataModel;
import com.prodata.Payoutprocess.model.WebReversalMasterModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;

@Service
public class DisbursalRepoImpl implements DisbursalRepo {

	@Autowired
	JdbcTemplate jdbctemplate; // query lihnysthi

	@Autowired
	private DataSource dataSource; // connection use

	@Override
	public boolean exeQuery() {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);



		jdbctemplate.update("INSERT INTO [payout].[dbo].[working_Base_file] (\r\n"
				+ "    Pay_Date, Auth_Date, CLNTNUM, REQNNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, LGIVNAME, LSURNAME, CLTADDR01,\r\n"
				+ "    CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME,\r\n"
				+ "    PMISCCHG, SDUTY, SINSTAMT, MBNKREF, RINTERNET, EMAILOFF, PYMTSURC1, ADSC01, BANKACCKEY, IFSC, BANKKEY, BANKDESC, BRANCHDESC,\r\n"
				+ "    BANKACCDSC, REMITTYPE, ZISOLNAME, DESCR, TDSTOT, GROSS, Spool, date\r\n" + ")\r\n"
				+ "SELECT \r\n"
				+ "    PAYDATE, AUTHDATE, CLNTNUM, REQNNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, LGIVNAME, LSURNAME, CLTADDR01,\r\n"
				+ "    CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME,\r\n"
				+ "    PMISCCHG, SDUTY, SINSTAMT, MBNKREF, RINTERNET, EMAILOFF, PYMTSURC, ADSC01, BANKACCKEY, IFSC, BANKKEY, BANKDESC, BRANCHDESC,\r\n"
				+ "    BANKACCDSC, REMITTYPE, ZISOLNAME, DESCR, TDSTOT, GROSS, Spool, Spooldate\r\n"
				+ "FROM [payout].[dbo].[tbl_disbursalspool] AS src\r\n" + "WHERE NOT EXISTS (\r\n"
				+ "    SELECT 1 \r\n" + "    FROM [payout].[dbo].[working_Base_file] AS dest\r\n"
				+ "    WHERE  src.REQNNO = dest.REQNNO)");

		jdbctemplate.update("DELETE FROM [payout].[dbo].[working_Base_file] WHERE REQNTYPE= '1'");
		
//		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]   SET [Date] = FORMAT(CAST(SpoolDate AS DATETIME), 'dd-MM-yyyy') where [Date] is null");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// Date=(SELECT CAST( GETDATE() AS Date) )");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Date = FORMAT(cast(Date as
		// date),'dd-MM-yyyy')");

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set Date =
		// FORMAT(cast(Date as date),'dd-MM-yyyy')");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set PayDateFormat = FORMAT(cast(Pay_Date as date),'dd-MMM-yyyy') where PayDateFormat is null ");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set AuthDateFormat= FORMAT(cast(Auth_Date as date),'dd-MMM-yyyy') where AuthDateFormat is null");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set mode='N' where (PAYAMT) < 200000 and REQNTYPE='B' ");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set mode='R' where (PAYAMT) >= 200000 and REQNTYPE='B'");

//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode='I' where REQNTYPE in ('5','4')");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode='F' where REQNTYPE='F'");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode='T' where REQNTYPE='G' "); 
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode='ECS' where REQNTYPE='9' ");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode='A' where REQNTYPE='A' ");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set mode=REQNTYPE where REQNTYPE not in ('B','5','F','G','9','A','4') ");

		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]\r\n" + "SET mode = \r\n" + "    CASE \r\n"
				+ "        WHEN REQNTYPE IN ('5', '4') THEN 'I'\r\n" + "        WHEN REQNTYPE = 'F' THEN 'F'\r\n"
				+ "        WHEN REQNTYPE = 'G' THEN 'T'\r\n" + "        WHEN REQNTYPE = '9' THEN 'ECS'\r\n"
				+ "        WHEN REQNTYPE = 'A' THEN 'A'\r\n"
				+ "        WHEN REQNTYPE NOT IN ('B', '5', 'F', 'G', '9', 'A', '4') THEN REQNTYPE\r\n"
				+ "        ELSE mode\r\n" + "    END");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Customer_Name=CONCAT(SALUTL,' ', LGIVNAME,' ',LSURNAME) where Customer_Name is null");
		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY REQNNO ORDER BY REQNNO) AS seq,CountIf FROM [payout].[dbo].[working_Base_file]) UPDATE t SET  CountIf = seq");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY BANKACCKEY ORDER BY BANKACCKEY) AS seq,countacc FROM [payout].[dbo].[working_Base_file]) UPDATE p SET countacc = seq;");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY CHDRNUM ORDER BY CHDRNUM) AS seq,countPo FROM [payout].[dbo].[working_Base_file])UPDATE p SET   countPo = seq");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[working_Base_file] SET month = CASE SUBSTRING(CONVERT(VARCHAR, [Date], 112), 4, 2) WHEN '01' THEN 'Jan' WHEN '02' THEN 'Feb' WHEN '03' THEN 'Mar'  WHEN '04' THEN 'Apr' WHEN '05' THEN 'May' WHEN '06' THEN 'Jun' WHEN '07' THEN 'Jul' WHEN '08' THEN 'Aug' WHEN '09' THEN 'Sep'  WHEN '10' THEN 'Oct'  WHEN '11' THEN 'Nov' WHEN '12' THEN 'Dec'  END;");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set AccountLength = LEN(BANKACCKEY) where AccountLength is null ");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set IFSCLength = LEN(IFSC) where IFSCLength is null");

//		jdbctemplate.update(
//				"update a set a.Disbursal_Date=b.DISBURSAL_DATE,a.SAMPLING_STATUS=b.SAMPLING_STATUS,a.SAMPLING_REMARK=b.SAMPLING_REMARK,a.EXCEPTION_STATUS=b.EXCEPTION_STATUS,a.EXCEPTION_REMARKS=b.EXCEPTION_REMARKS,a.REVERSAL_STATUS=b.REVERSAL_STATUS,a.DISBURSAL_FINAL_STATUS=b.DISBURSAL_FINAL_STATUS,a.CordyRejection=b.REJECTION_REASON FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_Disbursal_TOTFile] b  where a.REQNNO=b.REQNNO");

		jdbctemplate.update(
				"update a set a.Disbursal_Date=b.DISBURSAL_DATE,a.REVERSAL_REMARKS=b.REVERSAL_REMARKS,a.SAMPLING_STATUS=b.SAMPLING_STATUS,a.SAMPLING_REMARK=b.SAMPLING_REMARK,a.EXCEPTION_STATUS=b.EXCEPTION_STATUS,a.EXCEPTION_REMARKS=b.EXCEPTION_REMARKS,a.REVERSAL_STATUS=b.REVERSAL_STATUS,a.DISBURSAL_FINAL_STATUS=b.DISBURSAL_FINAL_STATUS,a.CordyRejection=b.REJECTION_REASON FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_DisbursalTOTFile] b  where a.REQNNO=b.REQNNO");

		//change this query 16-04-2025
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Status_Decision=REVERSAL_REMARKS,Final_Remark='CORDYS REVERSAL',Remarks='PRN REVERSED',Status='FAILURE',Disbursal_Date='PRN REVERSED'  where REVERSAL_STATUS like  '%REVERS%' and DISBURSAL_FINAL_STATUS!='DISBURSED'");

		
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Final_Remark='HOLD REVERSAL', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done',\r\n"
				+ "Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED',Status='FAILURE',Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC'\r\n"
				+ "where Status_Decision in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') and (flag in ('Y','N') or flag is null)");

		
		jdbctemplate.update("update [payout].[dbo].[working_Base_file]  set Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='EXCEPTION REVERSAL',flag='done', Instruction='EXCEPTION & SAMPLING',ReprocessMode='Action Accordingly' where EXCEPTION_STATUS='REVERSAL' and SAMPLING_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Instruction='EXCEPTION & SAMPLING',ReprocessMode='Action Accordingly',\r\n"
				+ "Status='FAILURE' , Final_Remark='SAMPLING REVERSAL', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' \r\n"
				+ "where  Status_Decision not in ('Cordys IT Issue','CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') AND REQNTYPE!='A' and SAMPLING_STATUS!='PROCESS' and (flag in ('Y','N') or flag is null)");
		
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Final_Remark='HOLD REVERSAL',Status_Decision=SAMPLING_REMARK, Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED',Status='FAILURE',Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where SAMPLING_REMARK in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') and (flag in ('Y','N') or flag is null)");
//
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Status_Decision=SAMPLING_REMARK,Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED', Status='FAILURE' , Final_Remark='SAMPLING REVERSAL', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where  SAMPLING_REMARK not in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') AND  SAMPLING_STATUS!='PROCESS' and (flag in ('Y','N') or flag is null)");
		
//		jdbctemplate.update( /// this
//				"update [payout].[dbo].[working_Base_file]  set Status_Decision=EXCEPTION_REMARKS,Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='EXCEPTION REVERSAL',flag='done' where EXCEPTION_STATUS='REVERSAL' and SAMPLING_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");

//		jdbctemplate.update(
//				"update a set a.Status_Decision=b.[REVERSAL_REMARKS],a.[REVERSAL_REMARKS]=b.[REVERSAL_REMARKS]  from [payout].[dbo].[working_Base_file] a ,[payout].[dbo].[tbl_DisbursalTOTFile] b where a.REQNNO=b.REQNNO");
//		jdbctemplate.update( //query merge in upper so this query close now 
//				"update a set a.Status_Decision=b.[REVERSAL_REMARKS]   from [payout].[dbo].[working_Base_file] a ,[payout].[dbo].[tbl_DisbursalTOTFile] ] b where a.REQNNO=b.REQNNO");
		
		jdbctemplate.update(
				"update  [payout].[dbo].[working_Base_file] set Status_Decision='MANUAL HOLD'  where EXCEPTION_STATUS='REVERSAL'and EXCEPTION_REMARKS is null and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update(
				"update  [payout].[dbo].[working_Base_file]  set Status_Decision='MANUAL HOLD',Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='CORDYS REVERSAL',flag='done' where DISBURSAL_FINAL_STATUS in ('REVERSED','REVERSAL') and SAMPLING_STATUS!='REVERSAL' and EXCEPTION_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Status_Decision='MANUAL HOLD',Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='CORDYS REVERSAL',flag='done' where DISBURSAL_FINAL_STATUS ='HOLD' and REVERSAL_STATUS in('REVERSAL','REVERSED') and SAMPLING_STATUS!='REVERSAL' and EXCEPTION_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update(
				"update  [payout].[dbo].[working_Base_file] set Status_Decision='HOLD FOR CORDYS',Disbursal_Date='HOLD',Remarks='HOLD FOR CORDYS',Status='HOLD',Final_Remark='HOLD FOR CORDYS' ,flag='N' where DISBURSAL_FINAL_STATUS='HOLD' and REVERSAL_STATUS is null");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING/EXCEPTION',Remarks='HOLD FOR SAMPLING/EXCEPTION',Status='Hold',Final_Remark='HOLD FOR SAMPLING/EXCEPTION'  where DISBURSAL_FINAL_STATUS='AUTO_SAMPLING_FAILED' and (EXCEPTION_STATUS in('CONFIRMATION','MANUAL_CONFIRMATION','MANUAL_CONFRIMATION','NULL') or EXCEPTION_STATUS is null)");

		jdbctemplate.update(
				"update  [payout].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING',Remarks='HOLD FOR SAMPLING',Status='Hold',Final_Remark='HOLD FOR SAMPLING'  where DISBURSAL_FINAL_STATUS='AUTO_SAMPLING_FAILED' and EXCEPTION_STATUS='PROCESS'");
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR EXCEPTION',Remarks='HOLD FOR EXCEPTION',Status='Hold',Final_Remark='HOLD FOR EXCEPTION'  where DISBURSAL_FINAL_STATUS in ('CONFIRMATION','MANUAL_CONFIRMATION','MANUAL_CONFRIMATION')");
		jdbctemplate.update(
				"update  [payout].[dbo].[working_Base_file]  set Disbursal_Date='PENDING',Status_Decision='CORDYS PROCESSING PENDING',Remarks='CORDYS PROCESSING PENDING',Status='PENDING',Final_Remark='CORDYS PROCESSING PENDING'  where  DISBURSAL_FINAL_STATUS='DISBURSAL_ELIGIBLE'");
//		jdbctemplate.update(
//				"update a set a.File_Generation=b.PAYMENT_DATE from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[NOTEPAD] b where a.REQNNO=b.LEI_NUMBER"); // lei

//		jdbctemplate.update(
//				"update a set a.File_Generation=b.PAYMENT_DATE ,a.Disbursal_Date=b.PAYMENT_DATE from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_NOTEPAD] b where a.REQNNO=b.PRN_NO"); // lei
//
//		jdbctemplate.update(// not need
//				"update a set a.disGen1=b.disGen1 from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_NOTEPAD] b where a.REQNNO=b.PRN_NO");
////		
//		jdbctemplate.update(//changes 
//				"update a set a.disGen1=b.disGen1 from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_NOTEPAD] b where a.REQNNO=b.LEI_NUMBER");

//		jdbctemplate.update(//not need 
//				"update [payout].[dbo].[working_Base_file] set Disbursal_Date=disGen1 where File_Generation is not null");

		//here now is correct change this query 11-04-2025
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set  Status_Decision ='DC Cordy Process',Remarks=CONCAT('Direct Credit Processed on  ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where  Disbursal_Date not in ('PRN REVERSED','HOLD','PENDING','') and Disbursal_Date is not null and mode IN ('I', 'F')");
		
		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file]  set Status_Decision ='NEFT Cordy Process',Remarks=CONCAT('NEFT Process on ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where Disbursal_Date not in ('PRN REVERSED','HOLD','PENDING','') and Disbursal_Date is not null  AND mode IN ('N','R','T')");
	
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set  Status_Decision ='DC Cordy Process',Remarks=CONCAT('Direct Credit Processed on  ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where  Disbursal_Date is not null and mode IN ('I', 'F')");

//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file]  set Status_Decision ='NEFT Cordy Process',Remarks=CONCAT('NEFT Process on ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where Disbursal_Date is not null  AND mode IN ('N','R','T')");
//============================================================================================
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set  Status_Decision ='DC Cordy Process',Remarks=CONCAT('Direct Credit Processed on  ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where  File_Generation is not null and mode IN ('I', 'F')");
//
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file]  set Status_Decision ='NEFT Cordy Process',Remarks=CONCAT('NEFT Process on ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where File_Generation is not null  AND mode IN ('N','R','T')");
		//============================================================================================

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Status_Decision=CONCAT('BANK REJECTION','-',REVERSAL_REMARKS),Disbursal_Date='PRN REVERSED',Status='FAILURE',Final_Remark='CORDYS REVERSAL',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where CordyRejection='P' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update a set a.UTR_No=b.CMSNO from [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_Instrument_Report] b where a.REQNNO=b.PRN");
		
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Status='SUCCESS' where  UTR_No is not null");
		
		jdbctemplate.update(
				"update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=b.RecivedDate, a.dateBR=b.Date,a.BeneficiryNameBR=b.Beneficiry_Name,a.AmountBR=b.Amount,a.UTRNoBR=b.UTR_No,a.ModeofPayBR=b.Mode_of_Pay,a.StatusNoBR=b.Status,a.BatchNoBR=b.Batch_No ,a.Payment_ref_noBR=b.Payment_ref_no,a.PRNnodebitnarrationReferancenoBR=b.PRNnoDebitnarrationReferanceno,a.UsercreditreferencBR=b.PRN  FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_Cancellation] b where a.REQNNO=b.PRN");

//		jdbctemplate.update(
//				"update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=b.RecivedDate from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_Cancellation] b where a.REQNNO=b.PRN");
		jdbctemplate
				.update("update [payout].[dbo].[working_Base_file] set RecievedDate= FORMAT(GETDATE(),'dd-MMM-yy')");
		jdbctemplate.update(
				"update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=b.RecivedDate from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_Cancellation] b where a.REQNNO=b.PRN");
		jdbctemplate.update(
				"UPDATE a set a.Bank_Rejection_Cases_Recon_Remarks=b.Remarks from  [payout].[dbo].[working_Base_file]  a, [payout].[dbo].[tbl_Bank_Rejection] b where a.REQNNO=b.User_credit_referenc");
		jdbctemplate.update(
				"update a set a.BankRejectionFlag=b.flag  from [payout].[dbo].[working_Base_file] a,[payout].[dbo].[Bank_Rejection_Reversal_Remark] b where a.Bank_Rejection_Cases_Recon_Remarks=b.BankRejectionCasesReconRemark");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Status_Decision=Cancellation_Bank_Rejection_reason, Disbursal_Date='PRN REVERSED',Status='FAILURE',REJECTION_REASON='BANK REJECTION',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='BANK REJECTION',flag='done' where BankRejectionFlag='PRN REVERSED' and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update(
				"UPDATE a1 SET [AgingTat] = DATEDIFF (DAY, convert(date,a1.Date,105), convert(date,a1.RecievedDate,105)) from [payout].[dbo].[working_Base_file] a1 where a1.[Date] is not NULL and a1.[Date] != '' and a1.[RecievedDate] is not NULL");
		jdbctemplate.update(
				"update a set a.[AgingTat]=b.[AgingTat] from [payout].[dbo].[working_Base_file] a,[payout].[dbo].[DisbursalAging] b where a.[AgingTat]=b.[Aging] and a.[AgingTat] is not NULL");
		jdbctemplate.update(
				"update a set a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark ,a.UTR_No=b.ReceiptNo,a.CheckType=b.ChequeType,a.ARNNo=b.ARNNo FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_Web_Reversal_Master] b where a.REQNNO=b.Prn");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Final_Remark='HOLD REVERSAL', Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED',Status='FAILURE',Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where mode='A' and Status_Decision in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Disbursal_Date='PRN REVERSED', flag='Done', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )) where Status='FAILURE' and Mode='A' and (flag in ('Y','N') or flag is null)");
		// ==============================================================================================================================================================================================================

//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Disbursal_Date='HOLD' where Status='Hold' and Mode='A'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Disbursal_Date='PENDING' where Status='PENDING' and Mode='A'");

		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]\r\n" + "SET Disbursal_Date = CASE \r\n"
				+ "                        WHEN Status = 'Hold' AND Mode = 'A' THEN 'HOLD'\r\n"
				+ "                        WHEN Status = 'PENDING' AND Mode = 'A' THEN 'PENDING'\r\n"
				+ "                    END\r\n" + "WHERE (Status = 'Hold' OR Status = 'PENDING') AND Mode = 'A'");
		// ==============================================================================================================================================================================================================
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[working_Base_file] SET Disbursal_Date = RIGHT(Remarks, 10) where Mode='A'and Status in ('SUCCESS','RELEASE')");

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------

		jdbctemplate.update(
				"update a set a.NatureofRefund=b.NatureofRefund ,a.Vendor = b.vendor from [payout].[dbo].[working_Base_file] a, [payout].[dbo].[tbl_Nature_OF_Refund] b where a.PYMTSURC1=b.Type");

		jdbctemplate.update( // new query
				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA/CAMS' where PYMTSURC1 in ('SU','RP_SU','PW','RP_PW')");

//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%SRU%' ");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor ='CAMS'  where  DESCR like '%SUPW%'");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%GL%'");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CHQ%'");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%NBEX%'");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%NBR%'");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%NBIT%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SUSPENSE CLEANUP%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%CONTRACT SUSPENSE%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='DATAMATICS' where DESCR  like '%UN-CLAIM DATA%'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%STALE CLEANUP%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%I BANK ACTIVITY%' ");
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CSB TO %' ");
//		
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SUPW %' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%PENAL INTEREST%' ");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SBMAFC%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CHEQUE REPROCESS%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like '%CHEQUE REPROCESSING%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like '%cheques reprocessing%' ");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like 'AN%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like 'EX CALL ID%' ");
//		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'DG%'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'INTERIM BOUNS%'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'DISHONOR CHARGES%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like  'CLAIM CASE%' ");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like 'REPROCESS CLAIM CASE%' ");
//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like 'LAN#%' ");
//	
		// jdbctemplate.update( temp band
		// "update a set a.Vendor = b.[Vendor] from
		// [Disbursal].[dbo].[working_Base_file] a,[SheetKraft].[dbo].[vendor1] b where
		// a.PYMTSURC1 COLLATE DATABASE_DEFAULT=b.[Type] COLLATE DATABASE_DEFAULT and
		// a.Vendor is NULL");

		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]\r\n" + "SET Vendor = \r\n" + "  CASE\r\n"
				+ "    WHEN DESCR LIKE '%SRU%' THEN 'PRODATA'\r\n" + "    WHEN DESCR LIKE '%SUPW%' THEN 'CAMS'\r\n"
				+ "    WHEN DESCR LIKE '%GL%' THEN 'PRODATA'\r\n" + "    WHEN DESCR LIKE '%CHQ%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%NBEX%' THEN 'CAMS'\r\n" + "    WHEN DESCR LIKE '%NBR%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%NBIT%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%SUSPENSE CLEANUP%' THEN 'CAMS'\r\n"
				+ "    WHEN DESCR LIKE '%CONTRACT SUSPENSE%' THEN 'CAMS'\r\n"
				+ "    WHEN DESCR LIKE '%UN-CLAIM DATA%' THEN 'DATAMATICS'\r\n"
				+ "    WHEN DESCR LIKE '%STALE CLEANUP%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%I BANK ACTIVITY%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%CSB TO %' THEN 'PRODATA'\r\n" + "    WHEN DESCR LIKE '%SUPW %' THEN 'CAMS'\r\n"
				+ "    WHEN DESCR LIKE '%PENAL INTEREST%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%SBMAFC%' THEN 'CAMS'\r\n"
				+ "    WHEN DESCR LIKE '%CHEQUE REPROCESS%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%CHEQUE REPROCESSING%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE '%cheques reprocessing%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE 'AN%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE 'EX CALL ID%' THEN 'PRODATA'\r\n" + "    WHEN DESCR LIKE 'DG%' THEN 'IPRU'\r\n"
				+ "    WHEN DESCR LIKE 'INTERIM BOUNS%' THEN 'IPRU'\r\n"
				+ "    WHEN DESCR LIKE 'DISHONOR CHARGES%' THEN 'IPRU'\r\n"
				+ "    WHEN DESCR LIKE 'CLAIM CASE%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE 'REPROCESS CLAIM CASE%' THEN 'PRODATA'\r\n"
				+ "    WHEN DESCR LIKE 'LAN#%' THEN 'PRODATA'\r\n" + "  END\r\n" + "WHERE \r\n"
				+ "  DESCR LIKE '%SRU%' OR\r\n" + "  DESCR LIKE '%SUPW%' OR\r\n" + "  DESCR LIKE '%GL%' OR\r\n"
				+ "  DESCR LIKE '%CHQ%' OR\r\n" + "  DESCR LIKE '%NBEX%' OR\r\n" + "  DESCR LIKE '%NBR%' OR\r\n"
				+ "  DESCR LIKE '%NBIT%' OR\r\n" + "  DESCR LIKE '%SUSPENSE CLEANUP%' OR\r\n"
				+ "  DESCR LIKE '%CONTRACT SUSPENSE%' OR\r\n" + "  DESCR LIKE '%UN-CLAIM DATA%' OR\r\n"
				+ "  DESCR LIKE '%STALE CLEANUP%' OR\r\n" + "  DESCR LIKE '%I BANK ACTIVITY%' OR\r\n"
				+ "  DESCR LIKE '%CSB TO %' OR\r\n" + "  DESCR LIKE '%SUPW %' OR\r\n"
				+ "  DESCR LIKE '%PENAL INTEREST%' OR\r\n" + "  DESCR LIKE '%SBMAFC%' OR\r\n"
				+ "  DESCR LIKE '%CHEQUE REPROCESS%' OR\r\n" + "  DESCR LIKE '%CHEQUE REPROCESSING%' OR\r\n"
				+ "  DESCR LIKE '%cheques reprocessing%' OR\r\n" + "  DESCR LIKE 'AN%' OR\r\n"
				+ "  DESCR LIKE 'EX CALL ID%' OR\r\n" + "  DESCR LIKE 'DG%' OR\r\n"
				+ "  DESCR LIKE 'INTERIM BOUNS%' OR\r\n" + "  DESCR LIKE 'DISHONOR CHARGES%' OR\r\n"
				+ "  DESCR LIKE 'CLAIM CASE%' OR\r\n" + "  DESCR LIKE 'REPROCESS CLAIM CASE%' OR\r\n"
				+ "  DESCR LIKE 'LAN#%'");

		jdbctemplate.update( // new query
				"update [payout].[dbo].[working_Base_file] set Vendor='IPRU', NatureofRefund='NA' where PYMTSURC1 is null");

//		jdbctemplate
//				.update("update [payout].[dbo].[working_Base_file] set NatureofRefund='NA' where PYMTSURC1 is null");

//==============================================================================================================================================================================================================	

//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='TDS REVERSAL',OWNERSHIP='IPRU' where Final_Remark='TDS REVERSAL'");
//		jdbctemplate.update( 
//				"update [payout].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='CORDYS REVERSAL',OWNERSHIP='IPRU' where Final_Remark='CORDYS REVERSAL'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='IPRU REVERSAL',OWNERSHIP='IPRU' where Final_Remark='IPRU REVERSAL'");
//	

		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]\r\n"
				+ "SET ReprocessMode = 'Action Accordingly',\r\n" + "    Instruction = CASE \r\n"
				+ "                    WHEN Final_Remark = 'TDS REVERSAL' THEN 'TDS REVERSAL'\r\n"
				+ "                    WHEN Final_Remark = 'CORDYS REVERSAL' THEN 'CORDYS REVERSAL'\r\n"
				+ "                    WHEN Final_Remark = 'IPRU REVERSAL' THEN 'IPRU REVERSAL'\r\n"
				+ "                 END,\r\n" + "    OWNERSHIP = 'IPRU'\r\n"
				+ "WHERE Final_Remark IN ('TDS REVERSAL', 'CORDYS REVERSAL', 'IPRU REVERSAL')");
//==============================================================================================================================================================================================================	

//		jdbctemplate.update( 
//				"update [payout].[dbo].[working_Base_file] set Instruction='REFUND REVERSAL',ReprocessMode='Action Accordingly' where  Final_Remark in ('REFUND REVERSAL','Refund Rejection')");
//		jdbctemplate.update( 
//				"update [payout].[dbo].[working_Base_file] set Instruction='EXCEPTION & SAMPLING',ReprocessMode='Action Accordingly' where  Final_Remark in ('EXCEPTION REVERSAL','SAMPLING REVERSAL')");
//
//		jdbctemplate.update(
//				"update [payout].[dbo].[working_Base_file] set Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC' where  Final_Remark ='HOLD  REVERSAL'");
//	

		jdbctemplate.update("UPDATE [payout].[dbo].[working_Base_file]\r\n" + "SET \r\n" + "    Instruction = CASE \r\n"
				+ "                    WHEN Final_Remark IN ('REFUND REVERSAL', 'Refund Rejection') THEN 'REFUND REVERSAL'\r\n"
				+ "                    WHEN Final_Remark IN ('EXCEPTION REVERSAL', 'SAMPLING REVERSAL') THEN 'EXCEPTION & SAMPLING'\r\n"
				+ "                    WHEN Final_Remark = 'HOLD  REVERSAL' THEN 'PAYOUT ON HOLD'\r\n"
				+ "                 END,\r\n" + "    ReprocessMode = CASE \r\n"
				+ "                    WHEN Final_Remark IN ('REFUND REVERSAL', 'Refund Rejection') THEN 'Action Accordingly'\r\n"
				+ "                    WHEN Final_Remark IN ('EXCEPTION REVERSAL', 'SAMPLING REVERSAL') THEN 'Action Accordingly'\r\n"
				+ "                    WHEN Final_Remark = 'HOLD  REVERSAL' THEN 'ELECTRONIC'\r\n"
				+ "                 END\r\n" + "WHERE Final_Remark IN (\r\n"
				+ "    'REFUND REVERSAL', 'Refund Rejection', \r\n"
				+ "    'EXCEPTION REVERSAL', 'SAMPLING REVERSAL', \r\n" + "    'HOLD  REVERSAL'\r\n" + ")");
//==============================================================================================================================================================================================================	

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set OWNERSHIP=Vendor where
		// Final_Remark is null");
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set OWNERSHIP=Vendor where  OWNERSHIP  is null");

		jdbctemplate.update(// don query
				"update [payout].[dbo].[working_Base_file] set REVERSAL_STATUS='HOLD REVERSAL',ReprocessMode='ELECTRONIC' where Instruction='PAYOUT ON HOLD'");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set ReprocessMode='CHEQUE',Instruction='Electronic Rejection',REJECTION_SAMPLING_REMARK='CUSTOMER DOCUMENT IS OK' where REJECTION_REASON='BANK REJECTION'");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[working_Base_file] SET standardREmarkBR =UPPER (REJECTION_REASON +' '+'-'+' '+Status_Decision) where  standardREmarkBR is null");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[working_Base_file] SET STDREMCAPS = UPPER(Status_Decision) where STDREMCAPS is null");
		jdbctemplate.update("update [payout].[dbo].[working_Base_file] set SOX  = LEN(STDREMCAPS) where SOX is null");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set spoollen = LEN(STDREMCAPS) where spoollen is null ");

		jdbctemplate.update(
				"update [payout].[dbo].[working_Base_file] set Final_Remark='Disbursal Status Not Found' where Final_Remark is null");

		
		jdbctemplate.update("update a set a.REJECTION_REASON='Cancelled_P',a.Disbursal_Date='PRN REVERSED',a.Status='FAILURE',a.Final_Remark='CORDYS REVERSAL',a.Status_Decision=CONCAT('BANK REJECTION','-',a.REVERSAL_REMARKS) FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_DisbursalTOTFile] b  \r\n"
				+ "where a.REQNNO=b.REQNNO and b.REJECTION_REASON='P'"); // change this query CONCAT('BANK REJECTION','-',REVERSAL_REMARKS)
		
//		jdbctemplate.update("update a set a.REJECTION_REASON='Cancelled_P',a.Disbursal_Date='PRN REVERSED',a.Status='FAILURE',a.Final_Remark='CORDYS REVERSAL',a.Status_Decision='Bank Rejection' FROM [payout].[dbo].[working_Base_file] a,[payout].[dbo].[tbl_DisbursalTOTFile] b  \r\n"
//				+ "where a.REQNNO=b.REQNNO and b.REJECTION_REASON='P'");
		
		jdbctemplate.update(
				"WITH q AS ( SELECT ROW_NUMBER() OVER (PARTITION BY UsercreditreferencBR ORDER BY UsercreditreferencBR) AS seq, UsercreditreferencBRcount FROM [payout].[dbo].[working_Base_file])UPDATE q SET UsercreditreferencBRcount=seq");

		return false;

	}

	@Override
	public List<String> disbursalFileName() {

		return jdbctemplate.queryForList("select fileName from [payout].[dbo].[disbursal_fileName]  where flag='Y'", String.class);
	} // list lihat aahot mhnun queryforlist ji list anychi ahe tycha database madhe
		// table banvycha

	@Override
	public boolean uploadDisbursalSpool(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[uplElecDisbursalSpoolFile](?) }"); // store
																													// procedure
																													// name
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean upldisbursaltotfile(String string, String username) {

		try {
			// System.out.println("in sP");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_EletctronicDisbursalCordysTot](?) }"); // store
			// procedure
			// name
			cs.setString(1, string);
//			cs.setString(2, username);

			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uplBankRejectionFile(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[BankRejectionCases](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uplCancellationFile(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[Cancellation1](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uplInstrumentalIssuedReportFile(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[Sp_InstrumentReport](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uploadWebReversalMaster(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_WebReversalMaster] (?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uplExcelNotepadFile(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[NotepadExcel](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public boolean uploadNatureofRefund(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_NatureOFRefund](?) }");
			cs.setString(1, string);
			cs.execute();
			cs.close();
			con.close();
		} catch (Exception e) {

			e.printStackTrace();
			return false;

		}
		return true;
	}

	@Override
	public List<BankRejectionCasesConsoModel> bankRejectionCasesConsofile(String startdate, String enddate) {

		// final String query = "select
		// Date,dateCan,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,UsercreditreferencBRcount,REQNNO,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag
		// from [Disbursal].[dbo].[working_Base_file] where convert(date,Date,105)
		// between '"
		// + startdate + "' and '" + enddate + "'";

		final String query = "select Date,DateBR,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,UsercreditreferencBRcount,REQNNO,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag from [payout].[dbo].[working_Base_file] where (Cancellation_Bank_Rejection_reason is not null and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "')";
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<BankRejectionCasesConsoModel>>() {
			@Override
			public List<BankRejectionCasesConsoModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<BankRejectionCasesConsoModel> studentList = new ArrayList<BankRejectionCasesConsoModel>();
				while (rs.next()) {
					BankRejectionCasesConsoModel student = new BankRejectionCasesConsoModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<BankRejectionCasesModel> bankRejectionCasesfile(String startdate, String enddate) {

		// final String query = "select
		// RecievedDate,date,AgingTat,dateCan,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,REQNNO,null,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag
		// from [Disbursal].[dbo].[working_Base_file] where (BankRejectionFlag='Pending'
		// or BankRejectionFlag is null) and convert(date,Date,105) between '"
		// + startdate + "' and '" + enddate + "'";
		final String query = "select RecievedDate,DateBR,AgingTat,dateCan,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,REQNNO,null,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag from [payout].[dbo].[working_Base_file] where (Cancellation_Bank_Rejection_reason is not null and BankRejectionFlag is null) and convert(date,Date,105) between '"
				+ startdate + "' and '" + enddate + "'";
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<BankRejectionCasesModel>>() {
			@Override
			public List<BankRejectionCasesModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BankRejectionCasesModel> studentList = new ArrayList<BankRejectionCasesModel>();
				while (rs.next()) {
					BankRejectionCasesModel student = new BankRejectionCasesModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ElectronicPaymentDataModel> electronicPaymentDatafile(String startdate, String enddate) {

		final String query = "select PayDateFormat,AuthDateFormat,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS from [payout].[dbo].[working_Base_file]";

		return jdbctemplate.query(query, new ResultSetExtractor<List<ElectronicPaymentDataModel>>() {
			@Override
			public List<ElectronicPaymentDataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ElectronicPaymentDataModel> studentList = new ArrayList<ElectronicPaymentDataModel>();
				while (rs.next()) {
					ElectronicPaymentDataModel student = new ElectronicPaymentDataModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46),
							rs.getString(47));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<IBANKModel> IBANKfile(String startdate, String enddate, String disdate) {
//
//		final String query = "select Date,CLNTNUM,REQNNO,CountIf, GROSS,PAYAMT,TDSTOT,REQNTYPE,CHDRNUM,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,PYMTSURC1,BANKACCKEY,AccountLength,IFSC,IFSCLength,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,Disbursal_Date,Status_Decision,Remarks,Status,REJECTION_REASON,Mode,Spool,UTR_No,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,DESCR,Final_Remark from [Disbursal].[dbo].[working_Base_file] where (BANKACCKEY='000405000043' and convert(date,Disbursal_Date,105) = '"
//				+ disdate + "' ) OR (BANKACCKEY='000405000043' and convert (date,Date,105)  between '" + startdate
//				+ "' and '" + enddate + "')";
		final String query = "SELECT Date, CLNTNUM, REQNNO, CountIf, GROSS, PAYAMT, TDSTOT, REQNTYPE, CHDRNUM, Customer_Name, CLTADDR01,CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, PYMTSURC1, BANKACCKEY, AccountLength,IFSC, IFSCLength, BANKKEY, BANKDESC, BRANCHDESC, BANKACCDSC, REMITTYPE, Disbursal_Date, Status_Decision,Remarks, Status, REJECTION_REASON, Mode, Spool, UTR_No, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME,DESCR, Final_Remark FROM [payout].[dbo].[working_Base_file] WHERE (BANKACCKEY='000405000043' AND TRY_CONVERT(date, Disbursal_Date, 105) = '"
				+ disdate + "') OR (BANKACCKEY='000405000043' AND TRY_CONVERT(date, Date, 105) BETWEEN '" + startdate
				+ "' and '" + enddate + "')";

		// System.out.println("query " + query);
		// System.out.println("dis " + disdate);

		return jdbctemplate.query(query, new ResultSetExtractor<List<IBANKModel>>() {
			@Override
			public List<IBANKModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<IBANKModel> studentList = new ArrayList<IBANKModel>();
				while (rs.next()) {
					IBANKModel student = new IBANKModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<NEFT_DC_ECS_MasterConsoModel> nEFTDCECSMasterConsofile(String startdate, String enddate) {

		final String query = "select Date,CLNTNUM,REQNNO,CountIf,GROSS,PAYAMT,TDSTOT,REQNTYPE,CHDRNUM,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,PYMTSURC1,BANKACCKEY,AccountLength,IFSC,IFSCLength,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,Disbursal_Date,Status_Decision,Remarks,Status,REJECTION_REASON,Mode,Spool,UTR_No,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,DESCR,Final_Remark,ReprocessStatus from [payout].[dbo].[working_Base_file] where (  mode!='A' and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "')";
//		 System.out.println("====== " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<NEFT_DC_ECS_MasterConsoModel>>() {
			@Override
			public List<NEFT_DC_ECS_MasterConsoModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<NEFT_DC_ECS_MasterConsoModel> studentList = new ArrayList<NEFT_DC_ECS_MasterConsoModel>();
				while (rs.next()) {
					NEFT_DC_ECS_MasterConsoModel student = new NEFT_DC_ECS_MasterConsoModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<TotElectronicMonthModel> totElectronicMonthfile(String startdate, String enddate) {

		final String query = "select date,Customer_Name,REQNNO,CLNTNUM,GROSS,PAYAMT,TDSTOT,CLNTNUM,REQNTYPE,PYMTSURC1,NatureofRefund,Pay_Date,Auth_Date,Disbursal_Date,Status_Decision,Remarks,REJECTION_REASON,CNTTYPE,CTYPEDES,UTR_No,Final_Remark,DESCR,Spool,MBNKREF,AGNTNUM from [payout].[dbo].[working_Base_file] where convert(date,Date,105)  between '"

				+ startdate + "' and '" + enddate + "'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<TotElectronicMonthModel>>() {
			@Override
			public List<TotElectronicMonthModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<TotElectronicMonthModel> studentList = new ArrayList<TotElectronicMonthModel>();
				while (rs.next()) {
					TotElectronicMonthModel student = new TotElectronicMonthModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<TotElectronicPaymentDataModel> totElectronicPaymentDatafile(String startdate, String enddate) {

		final String query = "select date,PayDateFormat,AuthDateFormat,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS,Spool from [payout].[dbo].[working_Base_file] where convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "'";

//		final String query = "select date,Pay_Date,Auth_Date,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS,Spool from working_Base_file";

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<TotElectronicPaymentDataModel>>() {
			@Override
			public List<TotElectronicPaymentDataModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<TotElectronicPaymentDataModel> studentList = new ArrayList<TotElectronicPaymentDataModel>();
				while (rs.next()) {
					TotElectronicPaymentDataModel student = new TotElectronicPaymentDataModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46),
							rs.getString(47));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<WebReversalMasterModel> webReversalfile(String startdate, String enddate) {

		final String query = "select Date,month,Customer_Name,REQNNO,CountIf,CHDRNUM,countPo,GROSS,PAYAMT,TDSTOT,CLNTNUM,PYMTSURC1,Pay_Date,REQNTYPE,'-',BANKKEY,BANKACCKEY,countacc,BANKDESC,Status_Decision,Remarks,Status,UTR_No,CheckType,null,null,null,null,null,ARNNo,null,TTMPRCNO,Final_Remark,ReprocessStatus,TTMPRCNO from [payout].[dbo].[working_Base_file] where (  mode='A' and convert(date,Date,105)  between '"

				+ startdate + "' and '" + enddate + "')";
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<WebReversalMasterModel>>() {
			@Override
			public List<WebReversalMasterModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<WebReversalMasterModel> studentList = new ArrayList<WebReversalMasterModel>();
				while (rs.next()) {
					WebReversalMasterModel student = new WebReversalMasterModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<NotepadModel> notepadfile(String startdate, String enddate) {

		final String query = "";

		return jdbctemplate.query(query, new ResultSetExtractor<List<NotepadModel>>() {
			@Override
			public List<NotepadModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NotepadModel> studentList = new ArrayList<NotepadModel>();
				while (rs.next()) {
					NotepadModel student = new NotepadModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<BankRejectionReversalModel> bankRejectionReversalFile(String startdate, String enddate,
			String revdate) {

		final String query = "select Customer_Name,REQNNO,REQNTYPE,CHDRNUM,GROSS,PAYAMT,TDSTOT,CLNTNUM,PYMTSURC1,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,Status_Decision,ReprocessMode,REJECTION_SAMPLING_REMARK,Instruction,ReprocessStatus,DESCR,Vendor,REJECTION_REASON,standardREmarkBR,spoollen,CNTTYPE from [payout].[dbo].[working_Base_file] where (REJECTION_REASON = 'BANK REJECTION' and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "') or (REJECTION_REASON = 'BANK REJECTION' and ReprocessStatus='"
				+ revdate + "')"; // column name change kela standardremarkbr vala

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<BankRejectionReversalModel>>() {
			@Override
			public List<BankRejectionReversalModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BankRejectionReversalModel> studentList = new ArrayList<BankRejectionReversalModel>();
				while (rs.next()) {
					BankRejectionReversalModel student = new BankRejectionReversalModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionSamplingReversalModel> exceptionsamplingreversalfile(String startdate, String enddate,
			String revdate) {

		final String query = "select date,Customer_Name,REQNNO,REQNTYPE,CHDRNUM,GROSS,PAYAMT,TDSTOT,AGNTNUM,PYMTSURC1,Status_Decision,ReprocessMode,Instruction,ReprocessStatus,STDREMCAPS,SOX,null,Vendor,DESCR,OWNERSHIP,Final_Remark,CNTTYPE from [payout].[dbo].[working_Base_file] where (REJECTION_REASON is null and  Final_Remark like '%REVERS%' and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "') or (REJECTION_REASON is null and ReprocessStatus='" + revdate
				+ "')";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionSamplingReversalModel>>() {
			@Override
			public List<ExceptionSamplingReversalModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ExceptionSamplingReversalModel> studentList = new ArrayList<ExceptionSamplingReversalModel>();
				while (rs.next()) {
					ExceptionSamplingReversalModel student = new ExceptionSamplingReversalModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<BaseFileModel> workingbasefile() {

		final String query = "select AuthDateFormat,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [payout].[dbo].[working_Base_file] where exportflag ='Y'";

		// System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<BaseFileModel>>() {
			@Override
			public List<BaseFileModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BaseFileModel> studentList = new ArrayList<BaseFileModel>();
				while (rs.next()) {
					BaseFileModel student = new BaseFileModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), "");
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<BaseFileModel> fetchData(String policyNo, String reqno, String utrNo) {

		if (policyNo != "") {

			// System.out.println("PolicyNo:" + policyNo);

			List<BaseFileModel> list = jdbctemplate.query(
					"select AuthDateFormat,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [payout].[dbo].[working_Base_file] where CHDRNUM = '"
							+ policyNo + "'",
					new fetchDataReOne());

			return list;

		}

		else if (reqno != "") {

			// System.out.println("REQNO:" + reqno);

			List<BaseFileModel> list = jdbctemplate.query(
					"select AuthDateFormat,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [payout].[dbo].[working_Base_file] where REQNNO = '"
							+ reqno + "'",
					new fetchDataReOne());

			return list;

		}

		else if (utrNo != "") {

			// System.out.println("UTRNO:" + utrNo);

			List<BaseFileModel> list = jdbctemplate.query(
					"select AuthDateFormat,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [payout].[dbo].[working_Base_file] where UTR_No = '"
							+ utrNo + "'",
					new fetchDataReOne());

			return list;

		}

		return null;
	}

	private static class fetchDataReOne implements RowMapper<BaseFileModel> {
		@Override
		public BaseFileModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			BaseFileModel reOneCase = new BaseFileModel();
			reOneCase.setAuthDate(rs.getString("Auth_Date"));
			reOneCase.setReqno(rs.getString("REQNNO"));
			reOneCase.setPayamt(rs.getString("PAYAMT"));
			reOneCase.setReqnType(rs.getString("REQNTYPE"));
			reOneCase.setChdrnum(rs.getString("CHDRNUM"));
			reOneCase.setTtmprcno(rs.getString("TTMPRCNO"));
			reOneCase.setCustName(rs.getString("Customer_Name"));
			reOneCase.setCnttype(rs.getString("CNTTYPE"));
			reOneCase.setPymtsurc1(rs.getString("PYMTSURC1"));
			reOneCase.setDescr(rs.getString("DESCR"));
			reOneCase.setUtrNo(rs.getString("UTR_No"));
			reOneCase.setDisbursalDate(rs.getString("Disbursal_Date"));
			reOneCase.setStatusDecision(rs.getString("Status_Decision"));
			reOneCase.setRemarks(rs.getString("Remarks"));
			reOneCase.setStatus(rs.getString("Status"));
			reOneCase.setFinalRemark(rs.getString("Final_Remark"));

			return reOneCase;
		}
	}

}
