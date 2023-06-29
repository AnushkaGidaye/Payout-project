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

		jdbctemplate.update(
				"insert into [Disbursal].[dbo].[working_Base_file](Pay_Date,Auth_Date,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS,Spool,date) select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,gross,Spool,date from [Disbursal].[dbo].[disbursalspoolcases]");
		jdbctemplate.update("DELETE FROM [Disbursal].[dbo].[working_Base_file] WHERE REQNTYPE= '1'");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// Date=(SELECT CAST( GETDATE() AS Date) )");
	//	 jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Date = FORMAT(cast(Date as date),'dd-MM-yyyy')");
		
		//jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set Date = FORMAT(cast(Date as date),'dd-MM-yyyy')");  

		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Pay_Date = FORMAT(cast(Pay_Date as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Auth_Date= FORMAT(cast(Auth_Date as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set mode='N' where (PAYAMT) < 200000 and REQNTYPE='B' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set mode='R' where (PAYAMT) >= 200000 and REQNTYPE='B'");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set mode='I' where REQNTYPE='5' ");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set mode='F' where REQNTYPE='F'");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set mode='T' where REQNTYPE='G' "); // change
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set mode='ECS' where REQNTYPE='9' ");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file]set mode='A' where REQNTYPE='A' ");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file]set mode=REQNTYPE where REQNTYPE not in ('B','5','F','G','9','A') ");

		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Customer_Name=CONCAT(SALUTL,' ', LGIVNAME,' ',LSURNAME)");
		jdbctemplate.update(
				"WITH t AS ( SELECT ROW_NUMBER() OVER (PARTITION BY REQNNO ORDER BY REQNNO) AS seq,CountIf FROM [Disbursal].[dbo].[working_Base_file]) UPDATE t SET  CountIf = seq");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY BANKACCKEY ORDER BY BANKACCKEY) AS seq,countacc FROM [Disbursal].[dbo].[working_Base_file]) UPDATE p SET countacc = seq;");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY CHDRNUM ORDER BY CHDRNUM) AS seq,countPo FROM [Disbursal].[dbo].[working_Base_file])UPDATE p SET   countPo = seq");
		jdbctemplate.update(
				"UPDATE [Disbursal].[dbo].[working_Base_file] SET month = CASE SUBSTRING(CONVERT(VARCHAR, [Date], 112), 4, 2) WHEN '01' THEN 'Jan' WHEN '02' THEN 'Feb' WHEN '03' THEN 'Mar'  WHEN '04' THEN 'Apr' WHEN '05' THEN 'May' WHEN '06' THEN 'Jun' WHEN '07' THEN 'Jul' WHEN '08' THEN 'Aug' WHEN '09' THEN 'Sep'  WHEN '10' THEN 'Oct'  WHEN '11' THEN 'Nov' WHEN '12' THEN 'Dec'  END;");

		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set AccountLength = LEN(BANKACCKEY)");
//	jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set IFSC = LEN(IFSCLength)");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set IFSCLength = LEN(IFSC)");

		// jdbctemplate.update(
		// "update a set a.Disbursal_Date=b.PAYMENT_DATE from
		// [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[NOTEPAD] b where
		// a.REQNNO=b.PRN_NO");
		jdbctemplate.update(
				"update a set a.SAMPLING_STATUS=b.SAMPLING_STATUS,a.SAMPLING_REMARK=b.SAMPLING_REMARK,a.EXCEPTION_STATUS=b.EXCEPTION_STATUS,a.EXCEPTION_REMARKS=b.EXCEPTION_REMARKS,a.REVERSAL_STATUS=b.REVERSAL_STATUS,a.DISBURSAL_FINAL_STATUS=b.DISBURSAL_FINAL_STATUS,a.CordyRejection=b.REJECTION_REASON FROM [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Disbursal_TOTFile] b  where a.REQNNO=b.REQNNO");
		// jdbctemplate.update(
		// "update a set a.UTR_No=b.CMSNO from [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Instrument_Report] b where a.REQNNO=b.PRN ");

		// jdbctemplate.update( nater marycha
		// "update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No from
		// working_Base_file a,Cancellation b where a.REQNNO=b.User_credit_referenc");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date=
		// FORMAT(cast(Disbursal_Date as date),'dd-MMM-yyyy')");
	//	jdbctemplate.update( jsut band kela ka
			//	"update [Disbursal].[dbo].[working_Base_file] set Status_Decision=SAMPLING_REMARK where SAMPLING_STATUS='REVERSAL'");
		jdbctemplate.update(
				"update[Disbursal].[dbo].[working_Base_file] set Final_Remark='HOLD REVERSAL',Status_Decision=SAMPLING_REMARK, Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED',Status='FAILURE',Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where SAMPLING_REMARK in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Status_Decision=SAMPLING_REMARK,Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED', Status='FAILURE' , Final_Remark='SAMPLING REVERSAL', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where  SAMPLING_REMARK not in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') AND  SAMPLING_STATUS!='PROCESS' and (flag in ('Y','N') or flag is null)");
		// jdbctemplate.update(
		// " update working_Base_file set Disbursal_Date='PRN REVERSED',Remarks='PRN
		// REVERSED', Status='FAILURE' where SAMPLING_STATUS='REVERSAL'");
		//jdbctemplate.update(
			//	"update [Disbursal].[dbo].[working_Base_file] set Status_Decision=SAMPLING_REMARK,Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED', Status='FAILURE' ,ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where SAMPLING_STATUS='REVERSAL' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file]  set Status_Decision=EXCEPTION_REMARKS,Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='EXCEPTION REVERSAL',flag='done' where EXCEPTION_STATUS='REVERSAL' and SAMPLING_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file] set Status_Decision='MANUAL HOLD'  where EXCEPTION_STATUS='REVERSAL'and EXCEPTION_REMARKS is null and (flag in ('Y','N') or flag is null)");

		System.out.println("in");
		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file]  set Status_Decision='MANUAL HOLD',Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='CORDYS REVERSAL',flag='done' where DISBURSAL_FINAL_STATUS in ('REVERSED','REVERSAL') and SAMPLING_STATUS!='REVERSAL' and EXCEPTION_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file]  set Status_Decision='MANUAL HOLD',Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED' ,Status='FAILURE',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='CORDYS REVERSAL',flag='done' where DISBURSAL_FINAL_STATUS ='HOLD' and REVERSAL_STATUS in('REVERSAL','REVERSED') and SAMPLING_STATUS!='REVERSAL' and EXCEPTION_STATUS!='REVERSAL' and (flag in ('Y','N') or flag is null)");
		System.out.println("out");

		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file] set Status_Decision='HOLD FOR CORDYS',Disbursal_Date='HOLD',Remarks='HOLD FOR CORDYS',Status='HOLD',Final_Remark='HOLD FOR CORDYS' ,flag='N' where DISBURSAL_FINAL_STATUS='HOLD' and REVERSAL_STATUS is null");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING/EXCEPTION',Remarks='HOLD FOR SAMPLING/EXCEPTION',Status='Hold',Final_Remark='HOLD FOR SAMPLING/EXCEPTION'  where DISBURSAL_FINAL_STATUS='AUTO_SAMPLING_FAILED' and (EXCEPTION_STATUS in('CONFIRMATION','MANUAL_CONFIRMATION','MANUAL_CONFRIMATION','NULL') or EXCEPTION_STATUS is null)");

		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING',Remarks='HOLD FOR SAMPLING',Status='Hold',Final_Remark='HOLD FOR SAMPLING'  where DISBURSAL_FINAL_STATUS='AUTO_SAMPLING_FAILED' and EXCEPTION_STATUS='PROCESS'");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='Hold',Status_Decision='HOLD FOR EXCEPTION',Remarks='HOLD FOR EXCEPTION',Status='Hold',Final_Remark='HOLD FOR EXCEPTION'  where DISBURSAL_FINAL_STATUS in ('CONFIRMATION','MANUAL_CONFIRMATION','MANUAL_CONFRIMATION')");
		jdbctemplate.update(
				"update  [Disbursal].[dbo].[working_Base_file]  set Disbursal_Date='PENDING',Status_Decision='CORDYS PROCESSING PENDING',Remarks='CORDYS PROCESSING PENDING',Status='PENDING',Final_Remark='CORDYS PROCESSING PENDING'  where  DISBURSAL_FINAL_STATUS='DISBURSAL_ELIGIBLE'");
		jdbctemplate.update(
				"update a set a.File_Generation=b.PAYMENT_DATE from [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[NOTEPAD] b where a.REQNNO=b.LEI_NUMBER"); // lei

		jdbctemplate.update(
				"update a set a.disGen1=b.disGen1 from [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[NOTEPAD] b where a.REQNNO=b.LEI_NUMBER");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date=disGen1 where File_Generation is not null");

		// **jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// File_Generation=FORMAT(cast(File_Generation as date),'dd-MMM-yy')"); // prn
		// no
		// ahe

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date=File_Generation, Status_Decision ='DC Cordy
		// Process',Remarks=CONCAT('Direct Credit Processed on ',
		// Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where
		// File_Generation is not null and mode IN ('I', 'F')");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set  Status_Decision ='DC Cordy Process',Remarks=CONCAT('Direct Credit Processed on  ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where  File_Generation is not null and mode IN ('I', 'F')");

	//	jdbctemplate.update( hi query comm kela 
			//	"update [Disbursal].[dbo].[working_Base_file]  set Remarks=CONCAT('DC Cordy Process', Disbursal_Date) where File_Generation is not null  AND mode IN ('I','F')");

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// Remarks=CONCAT('DC Cordy Process', Disbursal_Date) where File_Generation is
		// not null AND mode IN ('I','F')");

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date=File_Generation,Status_Decision ='NEFT Cordy
		// Process',Remarks=CONCAT('NEFT Process on ',
		// Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where
		// File_Generation is not null AND mode IN ('N','R','G')");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file]  set Status_Decision ='NEFT Cordy Process',Remarks=CONCAT('NEFT Process on ', Disbursal_Date),Final_Remark='PROCESSED',Status='RELEASE' where File_Generation is not null  AND mode IN ('N','R','T')"); 

	//	jdbctemplate.update( comment kela
			//	"update [Disbursal].[dbo].[working_Base_file]  set Remarks=CONCAT('NEFT Process on ', Disbursal_Date) where File_Generation is not null  AND mode IN ('N','R','T')"); // g cha t kela chane
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Status_Decision='BANK REJECTION',Disbursal_Date='PRN REVERSED',Status='FAILURE',Final_Remark='CORDYS REVERSAL',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where CordyRejection='P' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update a set a.UTR_No=b.CMSNO from [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Instrument_Report] b where a.REQNNO=b.PRN");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Status='SUCCESS' where  UTR_No is not null");
		jdbctemplate.update(
				"update a set a.dateBR=b.Date,a.BeneficiryNameBR=b.Beneficiry_Name,a.AmountBR=b.Amount,a.UTRNoBR=b.UTR_No,a.ModeofPayBR=b.Mode_of_Pay,a.StatusNoBR=b.Status,a.BatchNoBR=b.Batch_No ,a.Payment_ref_noBR=b.Payment_ref_no,a.PRNnodebitnarrationReferancenoBR=b.PRNnoDebitnarrationReferanceno,a.UsercreditreferencBR=b.PRN  FROM [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Cancellation] b where a.REQNNO=b.PRN");
		//jdbctemplate.update("");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set RecievedDate=(SELECT CAST(
		// GETDATE() AS Date) )");

		jdbctemplate.update(
				"update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=b.RecivedDate from [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[Cancellation] b where a.REQNNO=b.PRN");
		jdbctemplate
				.update("update[Disbursal].[dbo].[working_Base_file] set RecievedDate= FORMAT(GETDATE(),'dd-MMM-yy')");
		jdbctemplate.update(
				"update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=b.RecivedDate from [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[Cancellation] b where a.REQNNO=b.PRN");
		jdbctemplate.update(
				"UPDATE a set a.Bank_Rejection_Cases_Recon_Remarks=b.Remarks from  [Disbursal].[dbo].[working_Base_file]  a, [Disbursal].[dbo].[Bank_Rejection] b where a.REQNNO=b.User_credit_referenc");
		jdbctemplate.update(
				"update a set a.BankRejectionFlag=b.flag  from [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Bank_Rejection_Reversal_Remark] b where a.Bank_Rejection_Cases_Recon_Remarks=b.BankRejectionCasesReconRemark");

		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Status_Decision=Cancellation_Bank_Rejection_reason, Disbursal_Date='PRN REVERSED',Status='FAILURE',REJECTION_REASON='BANK REJECTION',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),Final_Remark='BANK REJECTION',flag='done' where BankRejectionFlag='PRN REVERSED' and (flag in ('Y','N') or flag is null)");

		jdbctemplate.update(
				"UPDATE a1 SET [AgingTat] = DATEDIFF (DAY, convert(date,a1.Date,105), convert(date,a1.RecievedDate,105)) from [Disbursal].[dbo].[working_Base_file] a1 where a1.[Date] is not NULL and a1.[Date] != '' and a1.[RecievedDate] is not NULL");
		jdbctemplate.update(
				"update a set a.[AgingTat]=b.[AgingTat] from [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[DisbursalAging] b where a.[AgingTat]=b.[Aging] and a.[AgingTat] is not NULL");
		jdbctemplate.update(
			"update a set a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark ,a.UTR_No=b.ReceiptNo,a.CheckType=b.ChequeType,a.ARNNo=b.ARNNo FROM [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn");
		
		jdbctemplate.update(
		"update[Disbursal].[dbo].[working_Base_file] set Final_Remark='HOLD REVERSAL', Disbursal_Date='PRN REVERSED',Remarks='PRN REVERSED',Status='FAILURE',Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done' where mode='A' and Status_Decision in ('CALL LOG','CALL-LOG','CALL_LOG','DOR','GLENYS','LEGAL','RISK','SPL_RET','SPL-RET','SPL RET','SPL_RET_F','SPL RET F','SPL-RET-F','OMBUDSMAN') and (flag in ('Y','N') or flag is null)");
		
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='PRN REVERSED', flag='Done', ReprocessStatus=(SELECT CAST( GETDATE() AS Date )) where Status='FAILURE' and Mode='A' and (flag in ('Y','N') or flag is null)");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='HOLD' where Status='Hold' and Mode='A'");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='PENDING' where Status='PENDING' and Mode='A'");

		jdbctemplate.update(
				"UPDATE [Disbursal].[dbo].[working_Base_file] SET Disbursal_Date = RIGHT(Remarks, 10) where Mode='A'and Status in ('SUCCESS','RELEASE')");

//-------------------------------------------------------------------------------
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date='Hold',Status_Decision='HOLD FOR
		// SAMPLING/EXCEPTION',Remarks='HOLD FOR
		// SAMPLING/EXCEPTION',Status='Hold',Final_Remark='HOLD FOR SAMPLING/EXCEPTION'
		// where SAMPLING_STATUS='AUTO_SAMPLING_FAILED' and
		// EXCEPTION_STATUS='CONFIRMATION' and Status_Decision is null");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING',Remarks='HOLD FOR
		// SAMPLING',Status='Hold',Final_Remark='HOLD FOR SAMPLING' where
		// SAMPLING_STATUS='AUTO_SAMPLING_FAILED' and EXCEPTION_STATUS='PROCESS' and
		// Status_Decision is null");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date='Hold',Status_Decision='HOLD FOR SAMPLING',Remarks='HOLD FOR
		// SAMPLING',Status='Hold',Final_Remark='HOLD FOR SAMPLING' where
		// SAMPLING_STATUS='AUTO_SAMPLING_FAILED' and
		// EXCEPTION_STATUS='MANUAL_CONFIRMATION' and Status_Decision is null");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date='Hold',Status_Decision='HOLD FOR EXCEPTION',Remarks='HOLD FOR
		// EXCEPTION',Status='Hold',Final_Remark='HOLD FOR EXCEPTION' where
		// SAMPLING_STATUS='PROCESS' and EXCEPTION_STATUS='CONFIRMATION' and
		// Status_Decision is null");

		// jdbctemplate.update(
		// "");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='PRN
		// REVERSED',Status_Decision='manual hold',Remarks='PRN
		// REVERSED',Status='FAILURE',Final_Remark='CORDYS
		// REVERSAL',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done'
		// where DISBURSAL_FINAL_STATUS in ('REVERSED','REVERSAL') and Status_Decision
		// IN ('CORDYS PROCESSING PENDING','HOLD FOR SAMPLING','HOLD FOR
		// EXCEPTION','HOLD FOR SAMPLING/EXCEPTION','manual hold','NULL') AND
		// Status_Decision is null");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Disbursal_Date='HOLD',Status_Decision='manual hold',Remarks='HOLD IN
		// CORDYS',Status='Hold',Final_Remark='HOLD IN CORDYS',flag='N' where
		// REVERSAL_STATUS is null and DISBURSAL_FINAL_STATUS='HOLD' AND Status_Decision
		// IN ('CORDYS PROCESSING PENDING','HOLD FOR SAMPLING','HOLD FOR
		// EXCEPTION','HOLD FOR SAMPLING/EXCEPTION','manual hold','NULL') AND
		// Status_Decision is null");

		// "update[Disbursal].[dbo].[working_Base_file] set Disbursal_Date=
		// FORMAT(GETDATE(),'dd-MMM-yyyy'"); format chane karycgha *

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Status_Decision ='DC Cordy
		// Process',Remarks=CONCAT('Direct Credit Processed on ',
		// Disbursal_Date),Final_Remark='PROCESSED' where Disbursal_Date IS NOT NULL AND
		// mode IN ('I', 'F') AND Disbursal_Date LIKE '[0-9]%'");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Status_Decision ='NEFT
		// Cordy Process',Remarks=CONCAT('NEFT Process on ',
		// Disbursal_Date),Final_Remark='PROCESSED' where Disbursal_Date IS NOT NULL AND
		// mode IN ('N', 'R','G') AND Disbursal_Date LIKE '[0-9]%'");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Status_Decision='BANK
		// REJECTION',Disbursal_Date='PRN
		// Reversed',Status='Failure',Final_Remark='CORDYS
		// REVERSAL',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done'
		// where CordyRejection='P'");

		// jdbctemplate.update(//
		// "update a set a.CordyRejection=b.REJECTION_REASON from
		// [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Disbursal_TOTFile]
		// b where a.REQNNO=b.REQNNO");//
		// jdbctemplate.update(
		// "update a set a.UTR_No=b.CMSNO from [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Instrument_Report] b where a.REQNNO=b.PRN ");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Status='Sucess' where
		// Mode!='A' and UTR_No is not null and Status!='Failure'");
		// jdbctemplate.update(
		// "update a set
		// a.dateBR=b.Date,a.BeneficiryNameBR=b.Beneficiry_Name,a.AmountBR=b.Amount,a.UTRNoBR=b.UTR_No,a.ModeofPayBR=b.Mode_of_Pay,a.StatusNoBR=b.Status,a.BatchNoBR=b.Batch_No
		// ,a.Payment_ref_noBR=b.Payment_ref_no,a.PRNnodebitnarrationReferancenoBR=b.PRNnoDebitnarrationReferanceno,a.UsercreditreferencBR=b.User_credit_referenc,a.DebitAccountNoBR=b.Debit_Account_No
		// FROM [Disbursal].[dbo].[working_Base_file] a,[Disbursal].[dbo].[Cancellation]
		// b where a.REQNNO=b.PRN");

		// jdbctemplate.update(
		// "update a set a.dateCan=b.Date from [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Cancellation] b where a.REQNNO=b.PRN");

		// jdbctemplate.update( ha count bagshil
		// "WITH q AS ( SELECT ROW_NUMBER() OVER (PARTITION BY UsercreditreferencBR
		// ORDER BY UsercreditreferencBR) AS seq, UsercreditreferencBRcount FROM
		// [Disbursal].[dbo].[working_Base_file])UPDATE q SET UsercreditreferencBRcount=
		// CASE WHEN seq = 1 THEN '1' WHEN seq = 2 THEN '2' else '3' END");
		// jdbctemplate.update(
		// "update a set a.Cancellation_Bank_Rejection_reason=b.UTR_No,a.RecievedDate=
		// (SELECT CAST( GETDATE() AS Date )) from [Disbursal].[dbo].[working_Base_file]
		// a, [Disbursal].[dbo].[Cancellation] b where a.REQNNO=b.User_credit_referenc
		// and Cancellation_Bank_Rejection_reason is null");
		// jdbctemplate.update(
		// "UPDATE a set a.Bank_Rejection_Cases_Recon_Remarks=b.Remarks from
		// [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[Bank_Rejection] b
		// where a.REQNNO=b.User_credit_referenc");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Status_Decision=Cancellation_Bank_Rejection_reason, Disbursal_Date='PRN
		// REVERSED',Status='FAILURE',REJECTION_REASON='BANK
		// REJECTION',ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),flag='done'
		// where BankRejectionFlag='PRN Reversed' and Cancellation_Bank_Rejection_reason
		// is not null");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// RecievedDate=FORMAT(cast(RecievedDate as date),'dd-MM-yyyy')");

		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.flag='Y' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn AND a.flag
		// in ('Y','N') AND a.Status in ('Success','release') and a.Mode='A'");
		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.flag='N' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn AND a.flag
		// in ('Y','N') AND a.Status in ('pending','hold','null') and a.Mode='A'");
		// jdbctemplate.update(
		// "update a set a.UTR_No=b.ReceiptNo FROM [Disbursal].[dbo].[working_Base_file]
		// a, [Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn");

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// flag='Done' ReprocessStatus=(SELECT CAST( GETDATE() AS Date )) where
		// Status='Failure'");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// flag='Y' where Status='Release'");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// flag='Y' where Status='Success'");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// flag='N' where Status='Hold'");
		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// flag='N' where Status='PENDING'");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='PRN
		// Reversed' where Status='Failure' and Mode='A'");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set Disbursal_Date='PRN
		// REVERSED',Status_Decision=Cancellation_Bank_Rejection_reason,Status='FAILURE',REJECTION_REASON='BANK
		// REJECTION' ,Final_Remark='BANK REJECTION' where
		// Bank_Rejection_Cases_Recon_Remarks in ('We have received Dr/Cr in Bank hence
		// reversed the PRN','Bank Rejection PRN Reversal Pending')");
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		jdbctemplate.update(
				"update a set a.NatureofRefund=b.NatureofRefund ,a.Vendor = b.vendor from [Disbursal].[dbo].[working_Base_file] a, [Disbursal].[dbo].[Nature_OF_Refund] b where a.PYMTSURC1=b.Type");
		
		jdbctemplate.update( // new query
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA/CAMS' where PYMTSURC1 in ('SU','RP_SU','PW','RP_PW')");
		
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%SRU%' ");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor ='CAMS'  where  DESCR like '%SUPW%'");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%GL%'");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CHQ%'");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%NBEX%'");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%NBR%'");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%NBIT%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SUSPENSE CLEANUP%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%CONTRACT SUSPENSE%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='DATAMATICS' where DESCR  like '%UN-CLAIM DATA%'");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%STALE CLEANUP%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%I BANK ACTIVITY%' ");
		
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CSB TO %' ");
		
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SUPW %' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%PENAL INTEREST%' ");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='CAMS' where DESCR  like '%SBMAFC%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like '%CHEQUE REPROCESS%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like '%CHEQUE REPROCESSING%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like '%cheques reprocessing%' ");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like 'AN%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like 'EX CALL ID%' ");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'DG%'");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'INTERIM BOUNS%'");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='IPRU' where DESCR like 'DISHONOR CHARGES%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR like  'CLAIM CASE%' ");
		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like 'REPROCESS CLAIM CASE%' ");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set Vendor='PRODATA' where DESCR  like 'LAN#%' ");
	//	jdbctemplate.update( temp band
			//	"update a set a.Vendor = b.[Vendor] from [Disbursal].[dbo].[working_Base_file] a,[SheetKraft].[dbo].[vendor1] b where a.PYMTSURC1 COLLATE DATABASE_DEFAULT=b.[Type] COLLATE DATABASE_DEFAULT and a.Vendor is NULL");
		
		jdbctemplate.update( // new query
				"update [Disbursal].[dbo].[working_Base_file] set Vendor='IPRU' where PYMTSURC1 is null");
	
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set NatureofRefund='NA' where PYMTSURC1 is null");

		// jdbctemplate.update(//
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// FROM [Disbursal].[dbo].[working_Base_file] a,
		// [Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn");

		// update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.flag='Y' FROM [Disbursal].[dbo].[working_Base_file]
		// a,Web_Reversal_Master b where a.REQNNO=b.Prn AND a.flag in ('Y','N') AND
		// a.Status in ('Success','release') and a.Mode='A'");

		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.ReprocessStatus='"+ today+ "',
		// Status='Failure',flag='done' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn and
		// a.Status='Failure' and flag='done'");

		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.ReprocessStatus='"+ today+ "',
		// Status='Failure',flag='done' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn and
		// b.Status='Failure' and flag='done'");

		// jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set
		// ReprocessStatus='" + today+ "' where Status='Failure'");

		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo, a.ReprocessStatus=(SELECT CAST( GETDATE() AS Date )),
		// flag='done' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn and
		// a.Status='Failure' and Mode='A'");
		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.flag='Y' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn AND a.flag
		// in ('Y','N') AND a.Status in ('Success','release') and a.Mode='A'");
		// jdbctemplate.update(
		// "update a set
		// a.Status_Decision=b.Reason,a.Remarks=b.Remarks,a.Status=b.Status,a.Final_Remark=b.FinalRemark
		// ,a.UTR_No=b.ReceiptNo,a.flag='N' FROM [Disbursal].[dbo].[working_Base_file]
		// a,[Disbursal].[dbo].[Web_Reversal_Master] b where a.REQNNO=b.Prn AND a.flag
		// in ('Y','N') AND a.Status in ('pending','hold', NULL) and a.Mode='A'");

		// jdbctemplate.update("");

		// jdbctemplate.update("update [Disbursal].[dbo].[Disbursal_TOTFile] set uplDate
		// =(SELECT ( GETDATE() ))");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set
		// Repocess_date=ReprocessStatus from [Disbursal].[dbo].[working_Base_file]");

		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set OWNERSHIP='IPRU' where
		// Final_Remark in ('IPRU REVERSAL','CORDYS REVERSAL','TDS REVERSAL')");
		jdbctemplate.update(// new
				"update [Disbursal].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='TDS REVERSAL',OWNERSHIP='IPRU' where Final_Remark='TDS REVERSAL'");
		jdbctemplate.update( // new
				"update [Disbursal].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='CORDYS REVERSAL',OWNERSHIP='IPRU' where Final_Remark='CORDYS REVERSAL'");
		jdbctemplate.update( // new
				"update [Disbursal].[dbo].[working_Base_file] set ReprocessMode='Action Accordingly',Instruction='IPRU REVERSAL',OWNERSHIP='IPRU' where Final_Remark='IPRU REVERSAL'");
		jdbctemplate.update( // new
				"update [Disbursal].[dbo].[working_Base_file] set Instruction='REFUND REVERSAL',ReprocessMode='Action Accordingly' where  Final_Remark in ('REFUND REVERSAL','Refund Rejection')");
		jdbctemplate.update( //// new
				"update [Disbursal].[dbo].[working_Base_file] set Instruction='EXCEPTION & SAMPLING',ReprocessMode='Action Accordingly' where  Final_Remark in ('EXCEPTION REVERSAL','SAMPLING REVERSAL')");

		jdbctemplate.update(// don query la ek karu shkato
				"update [Disbursal].[dbo].[working_Base_file] set Instruction='PAYOUT ON HOLD',ReprocessMode='ELECTRONIC' where  Final_Remark ='HOLD  REVERSAL'");
		// jdbctemplate.update(
		// "update [Disbursal].[dbo].[working_Base_file] set OWNERSHIP=Vendor where
		// Final_Remark is null");
		jdbctemplate
				.update("update [Disbursal].[dbo].[working_Base_file] set OWNERSHIP=Vendor where  OWNERSHIP  is null");

		jdbctemplate.update(// don query
				"update [Disbursal].[dbo].[working_Base_file] set REVERSAL_STATUS='HOLD REVERSAL',ReprocessMode='ELECTRONIC' where Instruction='PAYOUT ON HOLD'"); // ?
		// jdbctemplate.update( final remark
		// "update [Disbursal].[dbo].[working_Base_file] set ReprocessStatus=date where
		// REJECTION_REASON is null and Status='Failure'");

		jdbctemplate.update(
				"update [Disbursal].[dbo].[working_Base_file] set ReprocessMode='CHEQUE',Instruction='Electronic Rejection',REJECTION_SAMPLING_REMARK='CUSTOMER DOCUMENT IS OK' where REJECTION_REASON='BANK REJECTION'");
		jdbctemplate.update(
				"UPDATE [Disbursal].[dbo].[working_Base_file] SET standardREmarkBR =UPPER (REJECTION_REASON +' '+'-'+' '+Status_Decision)");
		jdbctemplate.update("UPDATE [Disbursal].[dbo].[working_Base_file] SET STDREMCAPS = UPPER(Status_Decision)");
		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set SOX  = LEN(STDREMCAPS)");

		jdbctemplate.update("update [Disbursal].[dbo].[working_Base_file] set spoollen = LEN(STDREMCAPS)"); // ?spool
																											// length
		jdbctemplate.update(
				"WITH q AS ( SELECT ROW_NUMBER() OVER (PARTITION BY UsercreditreferencBR ORDER BY UsercreditreferencBR) AS seq, UsercreditreferencBRcount FROM [Disbursal].[dbo].[working_Base_file])UPDATE q SET UsercreditreferencBRcount=seq");
		return false;

	}

	@Override
	public List<String> disbursalFileName() {

		return jdbctemplate.queryForList("select fileName from [Disbursal].[dbo].[disbursal_fileName]", String.class);
	} // list lihat aahot mhnun queryforlist ji list anychi ahe tycha database madhe
		// table banvycha

	@Override
	public boolean uploadDisbursalSpool(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[SP_DisbursalSpoolCasesUpload](?) }"); // store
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
	public boolean upldisbursaltotfile(String string) {

		try {
			System.out.println("in sP");
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[SP_DisbursalCordysTot](?) }"); // store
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
	public boolean uplBankRejectionFile(String string) {

		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[BankRejectionCases](?) }");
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
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[Cancellation1](?) }");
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
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[InstrumentReport](?) }");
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
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[SP_WebReversalMaster] (?) }");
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
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[NotepadExcel](?) }");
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
			CallableStatement cs = con.prepareCall("{ call [Disbursal].[dbo].[SP_NatureOFRefund](?) }");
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

		final String query = "select Date,DateBR,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,UsercreditreferencBRcount,REQNNO,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag from [Disbursal].[dbo].[working_Base_file] where (Cancellation_Bank_Rejection_reason is not null and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "')";
		System.out.println("query " + query);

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
		final String query = "select RecievedDate,DateBR,AgingTat,dateCan,BeneficiryNameBR,AmountBR,UTRNoBR,ModeofPayBR,StatusNoBR,BatchNoBR,Payment_ref_noBR,UsercreditreferencBR,REQNNO,null,Bank_Rejection_Cases_Recon_Remarks,BankRejectionFlag from [Disbursal].[dbo].[working_Base_file] where (Cancellation_Bank_Rejection_reason is not null and BankRejectionFlag is null) and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "'";
		System.out.println("query " + query);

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

		final String query = "select Pay_Date,Auth_Date,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS from working_Base_file";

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
		final String query = "SELECT Date, CLNTNUM, REQNNO, CountIf, GROSS, PAYAMT, TDSTOT, REQNTYPE, CHDRNUM, Customer_Name, CLTADDR01,CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, PYMTSURC1, BANKACCKEY, AccountLength,IFSC, IFSCLength, BANKKEY, BANKDESC, BRANCHDESC, BANKACCDSC, REMITTYPE, Disbursal_Date, Status_Decision,Remarks, Status, REJECTION_REASON, Mode, Spool, UTR_No, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME,DESCR, Final_Remark FROM [Disbursal].[dbo].[working_Base_file] WHERE (BANKACCKEY='000405000043' AND TRY_CONVERT(date, Disbursal_Date, 105) = '"
				+ disdate + "') OR (BANKACCKEY='000405000043' AND TRY_CONVERT(date, Date, 105) BETWEEN '" + startdate
				+ "' and '" + enddate + "')";

		System.out.println("query " + query);
		System.out.println("dis " + disdate);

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

		final String query = "select Date,CLNTNUM,REQNNO,CountIf,GROSS,PAYAMT,TDSTOT,REQNTYPE,CHDRNUM,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,PYMTSURC1,BANKACCKEY,AccountLength,IFSC,IFSCLength,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,Disbursal_Date,Status_Decision,Remarks,Status,REJECTION_REASON,Mode,Spool,UTR_No,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,DESCR,Final_Remark,ReprocessStatus from [Disbursal].[dbo].[working_Base_file] where (  mode!='A' and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "')";
		System.out.println("======  " + query);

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

		final String query = "   select date,Customer_Name,REQNNO,CLNTNUM,GROSS,PAYAMT,TDSTOT,CLNTNUM,REQNTYPE,PYMTSURC1,NatureofRefund,Pay_Date,Auth_Date,Disbursal_Date,Status_Decision,Remarks,REJECTION_REASON,CNTTYPE,CTYPEDES,UTR_No,Final_Remark,DESCR,Spool,MBNKREF,AGNTNUM from [Disbursal].[dbo].[working_Base_file] where convert(date,Date,105)  between '"

				+ startdate + "' and '" + enddate + "'";

		System.out.println(" " + query);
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

		final String query = "select date,Pay_Date,Auth_Date,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS,Spool from [Disbursal].[dbo].[working_Base_file] where convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "'";

//		final String query = "select date,Pay_Date,Auth_Date,CLNTNUM,REQNNO,PAYAMT,REQNTYPE,Mode,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,Customer_Name,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,PMISCCHG,SDUTY,SINSTAMT,MBNKREF,RINTERNET,EMAILOFF,PYMTSURC1,ADSC01,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,ZISOLNAME,DESCR,TDSTOT,GROSS,Spool from working_Base_file";

		System.out.println("query " + query);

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

		final String query = "select Date,month,Customer_Name,REQNNO,CountIf,CHDRNUM,countPo,GROSS,PAYAMT,TDSTOT,CLNTNUM,PYMTSURC1,Pay_Date,REQNTYPE,'-',BANKKEY,BANKACCKEY,countacc,BANKDESC,Status_Decision,Remarks,Status,UTR_No,CheckType,null,null,null,null,null,ARNNo,null,TTMPRCNO,Final_Remark,ReprocessStatus,TTMPRCNO from [Disbursal].[dbo].[working_Base_file] where (  mode='A' and convert(date,Date,105)  between '"

				+ startdate + "' and '" + enddate + "')";
		System.out.println("query  " + query);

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

		final String query = "select Customer_Name,REQNNO,REQNTYPE,CHDRNUM,GROSS,PAYAMT,TDSTOT,CLNTNUM,PYMTSURC1,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,Status_Decision,ReprocessMode,REJECTION_SAMPLING_REMARK,Instruction,ReprocessStatus,DESCR,Vendor,REJECTION_REASON,standardREmarkBR,spoollen,CNTTYPE from [Disbursal].[dbo].[working_Base_file] where (REJECTION_REASON = 'BANK REJECTION' and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "') or (REJECTION_REASON = 'BANK REJECTION' and ReprocessStatus='"
				+ revdate + "')"; // column name change kela standardremarkbr vala

		System.out.println(" " + query);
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

		final String query = "select date,Customer_Name,REQNNO,REQNTYPE,CHDRNUM,GROSS,PAYAMT,TDSTOT,AGNTNUM,PYMTSURC1,Status_Decision,ReprocessMode,Instruction,ReprocessStatus,STDREMCAPS,SOX,null,Vendor,DESCR,OWNERSHIP,Final_Remark,CNTTYPE from [Disbursal].[dbo].[working_Base_file] where (REJECTION_REASON is null and convert(date,Date,105)  between '"
				+ startdate + "' and '" + enddate + "') or (REJECTION_REASON is null and ReprocessStatus='" + revdate
				+ "')";

		System.out.println(" " + query);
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

		final String query = "select Auth_Date,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [Disbursal].[dbo].[working_Base_file] where exportflag ='Y'";

		System.out.println(" " + query);
		return jdbctemplate.query(query, new ResultSetExtractor<List<BaseFileModel>>() {
			@Override
			public List<BaseFileModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BaseFileModel> studentList = new ArrayList<BaseFileModel>();
				while (rs.next()) {
					BaseFileModel student = new BaseFileModel(rs.getString(1), rs.getString(2), rs.getString(3),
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
	public List<BaseFileModel> fetchData(String policyNo, String reqno, String utrNo) {

		if (policyNo != "") {

			System.out.println("PolicyNo:" + policyNo);

			List<BaseFileModel> list = jdbctemplate.query(
					"select Auth_Date,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [Disbursal].[dbo].[working_Base_file] where CHDRNUM = '"
							+ policyNo + "'",
					new fetchDataReOne());

			return list;

		}

		else if (reqno != "") {

			System.out.println("REQNO:" + reqno);

			List<BaseFileModel> list = jdbctemplate.query(
					"select Auth_Date,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [Disbursal].[dbo].[working_Base_file] where REQNNO = '"
							+ reqno + "'",
					new fetchDataReOne());

			return list;

		}

		else if (utrNo != "") {

			System.out.println("UTRNO:" + utrNo);

			List<BaseFileModel> list = jdbctemplate.query(
					"select Auth_Date,REQNNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,Customer_Name,CNTTYPE,PYMTSURC1,DESCR,UTR_No,Disbursal_Date,Status_Decision,Remarks,Status,Final_Remark from [Disbursal].[dbo].[working_Base_file] where UTR_No = '"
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
