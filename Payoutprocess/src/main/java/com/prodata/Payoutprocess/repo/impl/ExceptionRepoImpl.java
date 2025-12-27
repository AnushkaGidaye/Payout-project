package com.prodata.Payoutprocess.repo.impl;

import java.io.FileOutputStream;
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

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELEIPRUModel;
import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELELoanModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOAssigneeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOMWModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISCncDataModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISMainDataAssigneeeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPAMisTableModel;
import com.prodata.Payoutprocess.model.BoModel;
import com.prodata.Payoutprocess.model.CPDDataModel;
import com.prodata.Payoutprocess.model.ConfiReqEmployerEmployeeModel;
import com.prodata.Payoutprocess.model.ConfirmReqEleTdsCasesModel;
import com.prodata.Payoutprocess.model.ConfirmationRequiredELECPDLNLOModel;
import com.prodata.Payoutprocess.model.EFTControlImplementedExcepLevelModel;
import com.prodata.Payoutprocess.model.ELEDataModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckClaimModel;
import com.prodata.Payoutprocess.model.Excep1LakhCheckProdataModel;
import com.prodata.Payoutprocess.model.ExceptionClaimsProdataModel;
import com.prodata.Payoutprocess.model.NeedCheckAssigneeModel;
import com.prodata.Payoutprocess.model.ExceptionDiscrepancyReporPDModel;
import com.prodata.Payoutprocess.model.ExceptionELECPDCordys;
import com.prodata.Payoutprocess.model.ExceptionELECPDModel;
import com.prodata.Payoutprocess.model.ExceptionNeedToCheckLifeasiaModel;
import com.prodata.Payoutprocess.model.MaindataMWPAModel;
import com.prodata.Payoutprocess.model.MedicalChargesNotDeductedModel;
import com.prodata.Payoutprocess.model.NeedCheckDeMWPAModel;
import com.prodata.Payoutprocess.model.ProcessConNpsExcepModel;
import com.prodata.Payoutprocess.model.ServicingPoliciesMWPAModel;
import com.prodata.Payoutprocess.model.SpoolModel;
import com.prodata.Payoutprocess.model.StampDutyNotDeductedModel;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.model.VendorModel;
import com.prodata.Payoutprocess.repo.ExceptionRepo;


@Service
public class ExceptionRepoImpl implements ExceptionRepo {

	
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	private DataSource dataSource;

	@Autowired
	    private JdbcTemplate jdbcTemplate;

//	@Override
//	public List<Object[]> getFileWiseCount() {
//		
////	    System.out.println(">>> getFileWiseCount() CALLED <<<");
//
//
//		String sql =
//			    "SELECT f.filename AS filename, " +
//			    "CASE " +
//			    " WHEN f.filename = 'CNC' " +
//			    "      THEN (SELECT COUNT(*) FROM cncfile " +
//			    "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +
//
//			    " WHEN f.filename = 'DisbursalSpoolFile9AM' " +
//			    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool9AM " +
//			    "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +
//
//			    " WHEN f.filename = 'DisbursalSpoolFile4PM' " +
//			    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool4PM " +
//			    "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +
//
//			    " WHEN f.filename = 'DisbursalSpoolFile6PM' " +
//			    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool6PM " +
//			    "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +
//
//			    " WHEN f.filename = 'DisbursalSpoolFile8PM' " +
//			    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool8PM " +
//			    "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +
//
//			    " ELSE 0 " +
//			    "END AS record_count " +
//			    "FROM Tbl_filenameExcp f";
//
//		
//		/* EXCEPTION COUNT (same table, condition change) */
//	    "CASE " +
//	    " WHEN f.filename = 'CNC' " +
//	    "      THEN (SELECT COUNT(*) FROM cncfile " +
//	    "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
//	    "            AND status = 'EXCEPTION') " +
//
//	    " WHEN f.filename = 'DisbursalSpoolFile9AM' " +
//	    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool9AM " +
//	    "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
//	    "            AND status = 'EXCEPTION') " +
//
//	    " WHEN f.filename = 'DisbursalSpoolFile4PM' " +
//	    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool4PM " +
//	    "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
//	    "            AND status = 'EXCEPTION') " +
//
//	    " WHEN f.filename = 'DisbursalSpoolFile6PM' " +
//	    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool6PM " +
//	    "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
//	    "            AND status = 'EXCEPTION') " +
//
//	    " WHEN f.filename = 'DisbursalSpoolFile8PM' " +
//	    "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool8PM " +
//	    "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
//	    "            AND status = 'EXCEPTION') " +
//
//	    " ELSE 0 END AS excount " +
//
//	    "FROM Tbl_filenameExcp f";
//
//	    List<Object[]> list = jdbcTemplate.query(
//	        sql,
//	        (rs, rowNum) -> new Object[]{
//	            rs.getString("filename"),
//	            rs.getInt("record_count"),
//	            rs.getInt("excount")
//	        }
//	    );
//	    
////	    System.out.println(">>> ROW COUNT = " + list.size());
//
//
//	    //  Debug print (temporary)
////	    for (Object[] o : list) {
////	        System.out.println("DB -> " + o[0] + " | " + o[1]);
////	    }
//
//	    return list;
//	}


	
	@Override
	public List<Object[]> getFileWiseCount() {

	    String sql =
	        "SELECT f.filename AS filename, " +

	        /* TOTAL COUNT */
	        "CASE " +
	        " WHEN f.filename = 'CNC' " +
	        "      THEN (SELECT COUNT(*) FROM cncfile " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +

	        " WHEN f.filename = 'DisbursalSpoolFile9AM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool9AM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +

	        " WHEN f.filename = 'DisbursalSpoolFile4PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool4PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +

	        " WHEN f.filename = 'DisbursalSpoolFile6PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool6PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +

	        " WHEN f.filename = 'DisbursalSpoolFile8PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool8PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)) " +

	        " ELSE 0 END AS record_count, " +

	        /* EXCEPTION COUNT */
	        "CASE " +
	        " WHEN f.filename = 'CNC' " +
	        "      THEN (SELECT COUNT(*) FROM cncfile " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE) " +
	        "            AND subtype like '%Excess Refund%') " +

	        " WHEN f.filename = 'DisbursalSpoolFile9AM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool9AM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE) AND PYMTSURC LIKE '%EX%') " +

	        " WHEN f.filename = 'DisbursalSpoolFile4PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool4PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)  AND PYMTSURC LIKE '%EX%') " +

	        " WHEN f.filename = 'DisbursalSpoolFile6PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool6PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)  AND PYMTSURC LIKE '%EX%') " +

	        " WHEN f.filename = 'DisbursalSpoolFile8PM' " +
	        "      THEN (SELECT COUNT(*) FROM tbl_disbursalspool8PM " +
	        "            WHERE upl_date = CAST(GETDATE() AS DATE)  AND PYMTSURC LIKE '%EX%') " +

	        " ELSE 0 END AS excount " +

	        "FROM Tbl_filenameExcp f";

	    List<Object[]> list = jdbcTemplate.query(
	        sql,
	        (rs, rowNum) -> new Object[] {
	            rs.getString("filename"),
	            rs.getInt("record_count"),
	            rs.getInt("excount")
	        }
	    );

	    return list;
	}



	
	@Override
	public Boolean excMwpaQuery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[tbl_AssigneeMWPABASEFILE] (RecvdDateDateFormat, Calltype, Subtype, Callcategory,Callid, Policyno, Owner, Callsource, State, Calldesc, Custid, Applicationno, Callstatus, ProductCode, PDOWNERSHIP,OWNERSHIP, STANDARDREMARK, FinalREMARK, HOLD, HOLDReason, ChannelDescription9) SELECT RecvdDate, CallType, Subtype, Callcategory, Callid, Policyno, Owner, Callsource, State, Calldesc, Custid, Applicationno, Callstatus, Prodcode, PDOWNERSHIP, OWNERSHIP, STANDARDREMARK, FinalREMARK, HOLD, HOLDReason,ChannelDescription9 FROM [payout].[dbo].[tbl_FinopsPayoutClosureMIS] where CallType in ('Payouts','Payouts-Other requests') and Callcategory='Request' and OWNERSHIP='PRODATA'and Subtype not in ('Surrender Reinstatement','Payout not received-Others')");
		jdbctemplate.update(
				"update a set a.vendor=b.vendor from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[CordysVendor] b where a.Policyno=b.Chdrnum");
		jdbctemplate
				.update("update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set vendor=OWNERSHIP where vendor is null");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY Policyno ORDER BY Policyno) AS seq,policyCount FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] ) UPDATE p SET policyCount = seq");
		jdbctemplate.update(
				"WITH cte AS ( SELECT *,ROW_NUMBER() OVER (PARTITION BY Policyno ORDER BY policyCount DESC) AS row_num FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]) DELETE FROM cte WHERE row_num > 1");
		jdbctemplate.update(
				"WITH p AS ( SELECT ROW_NUMBER() OVER (PARTITION BY Policyno ORDER BY Policyno) AS seq,policyCount FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] ) UPDATE p SET policyCount = seq;");
		jdbctemplate.update(
				"update a set  a.Assigneeid=b.Assigneeid,a.AssigneeName=b.AssigneeName,a.PolicyStatus=b.PolicyStatus,a.ClientNumberAssigneeBO=b.ClientNumber,a.SuspenseAmount=b.SuspenseAmount,a.CustFullName=b.CustFullName,a.CustIndicator=b.Custindicator,a.DateOfDeath=b.DateofDeath from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a ,[payout].[dbo].[tbl_BoAssignee] b where a.Policyno=b.ContractNo");
		jdbctemplate.update(
				"update a set a.Statcode=b.Statcode,a.DeathDate=b.DeathDate,a.Srcebus=b.Srcebus,a.CustIndicatorMWPABo=b.CustIndicator, a.ProductMWPABo=b.ProductCode from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[TBL_MWPOBORE2] b where a.Policyno=b.[Contract]");
		jdbctemplate.update(
				"update a set a.[Role]=b.Role,a.Clntnum=b.Clntnum from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[TBL_MWPOBORE5] b where a.Policyno=b.Chdrnum");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set flag='Assignee Attached' where Assigneeid is not null");
		jdbctemplate.update("update  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set flag='MWPA' where Srcebus='MW'");
		jdbctemplate.update(
				"update  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set flag='Assignee and MWPA Case' where Assigneeid is not null and Srcebus='MW'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  set DataEntrystatus='Assignee cases allocated in CAMS Team' ,Checkingstatus='Not Pertain to prodata' where vendor not  in ('OCR','PRODATA','PRO DATA') and Assigneeid is not null");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[Mwpstotbasefile] (PRN,DisbursalFinalStatus,Mode,policyno,custname,clientId) SELECT PRNNo,StandardRemarks,PaymentType,contractNo,CustomerName,ClientNo FROM [payout].[dbo].[tbl_totcheque] where DispatchDate !='Reversed'");

		jdbctemplate.update(
				"INSERT INTO [payout].[dbo].[Mwpstotbasefile] (PRN,DisbursalFinalStatus,Mode,policyno,custname,clientId) SELECT PRN,FinalRemark,ReqnType,contractNo,CustomerName,ClientID FROM [payout].[dbo].[tbl_TotElectronic] where DisbursalDate !='Reversed'");

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set PRN = tot.prn,DisbursalFinalStatus = tot.DisbursalFinalStatus,mode = tot.Mode,CustFullName = tot.custname,TOT_clientId = tot.clientId from ( select max(prn) prn, policyno, DisbursalFinalStatus, Mode,custname,clientId from [Mwpstotbasefile] group by policyno,DisbursalFinalStatus, Mode,custname,clientId ) tot where [payout].[dbo].[tbl_AssigneeMWPABASEFILE].Policyno = tot.policyno");

//		jdbctemplate.update(
//				"update a set a.PRN=b.PRN,a.DisbursalFinalStatus=b.DisbursalFinalStatus ,a.Mode=b.Mode,a.CustFullName=b.custname,a.TOT_clientID=b.clientId from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[Mwpstotbasefile] b where a.Policyno=b.policyno");
//		

		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  set  DataEntrystatus='Assignee Not Found' ,Checkingstatus='No Action' where  Assigneeid is null");
		jdbctemplate.update(
				"UPDATE [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  SET truFal = 'true' ,DataEntrystatus='Assignee & Owner both are same in Life Asia hence payment process to owner' ,Checkingstatus='Noc Letter Not Available' WHERE ClientNumberAssigneeBO = Assigneeid");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  set DataEntrystatus='Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner' ,Checkingstatus='Noc Letter Not Available' where Assigneeid='00161187'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set DataEntrystatus='Need To Check LA', Checkingstatus='LA Checking Pending' where Assigneeid is not null and Checkingstatus is null");
		jdbctemplate.update(
				"update a set a.LASTATUS=b.StatusLa from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[ExcepNeedCheckLifeasia] b where a.Policyno=b.ContractNO");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set DataEntrystatus='Assignee has been detached hence payment process to owner' ,Checkingstatus='Noc Letter Not Available' where LASTATUS='Assignee Detached'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set DataEntrystatus='Data Entry Pending' ,Checkingstatus='Checking Pending' where LASTATUS='Data Entry Pending'");
		jdbctemplate.update(
				"update a set a.DE_Status=b.DEStatus ,a.NocNo=b.NOCNo from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[TBL_NeedCheckDE] b where a.Policyno=b.ContractNo");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  set truFal='false', DataEntrystatus='Payment Creation Pending to Owner', Checkingstatus='Noc Letter Available' where TOT_clientId !=ClientNumberAssigneeBO and DE_Status='Noc Letter Available'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set truFal='true', DataEntrystatus='Payment process to Owner' ,  PaymentStatus='Payment process to Owner',Checkingstatus='Noc Letter Available'  where TOT_clientId=ClientNumberAssigneeBO and  DE_Status='Noc Letter Available'");
		// add one column
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set truFal='true',DataEntrystatus='Payment process to assignee',Checkingstatus='Noc Letter Not Available' where TOT_clientId=ClientNumberAssigneeBO and DE_Status='Noc Letter Not Available'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set truFal='false',DataEntrystatus='Payment Creation Pending to Assignee',Checkingstatus='Noc Letter Not Available' where TOT_clientId!=ClientNumberAssigneeBO and DE_Status='Noc Letter Not Available'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set truFal='true',DataEntrystatus='Payment process to assignee',Checkingstatus='Noc Letter Available' where TOT_clientId=ClientNumberAssigneeBO and DE_Status='SPS'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set truFal='false',DataEntrystatus='Payment Creation Pending to Assignee',Checkingstatus='Noc Letter Not Available' where TOT_clientId!=ClientNumberAssigneeBO and DE_Status='SPS'");
		jdbctemplate.update(
				"update a set a.DE_MWPA_Status=b.DE_MWPA_Status,  a.MwpaName=b.MwpaName from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] a,[payout].[dbo].[NeedCheckDEMwpa] b where a.Policyno=b.ContractNO");
		// add one column lookup
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' ,DataEntryMWPA='As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner' where TOT_clientId=ClientNumberAssigneeBO and DE_MWPA_Status='MWPA Form Available' and Statcode in ('DC','CN','NB','EX','WD','FL')");
		// change column policystatus to state code
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' ,DataEntryMWPA='Payment process to Owner-OCR Cases' where TOT_clientId=ClientNumberAssigneeBO and DE_MWPA_Status='MWPA Form Available'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' ,DataEntryMWPA='Payment process to MWPA' where TOT_clientId!=ClientNumberAssigneeBO and DE_MWPA_Status='MWPA Form Available'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' ,DataEntryMWPA='As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner' where TOT_clientId=ClientNumberAssigneeBO and DE_MWPA_Status='MWPA Form Available' and Statcode in ('DC','CN','NB','EX','WD','FL')");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' ,DataEntryMWPA='Payment process to Owner-OCR Cases' where TOT_clientId=ClientNumberAssigneeBO and DE_MWPA_Status='OCR' and vendor='OCR'");
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available' , paymentStatusMWPA='Payment process to MWPA',DataEntryMWPA='Payment process to MWPA' where TOT_clientId!=ClientNumberAssigneeBO and DE_MWPA_Status='MWPA Form Available'");
		// add one new column
		jdbctemplate.update(
				"update [payout].[dbo].[tbl_AssigneeMWPABASEFILE] set CheckingStatusMWPA='MWPA Form Available',DataEntryMWPA='Data entry done in Favour of Owner' where DE_MWPA_Status='MWPA Form Available' and PRN is not null and TOT_clientId!=ClientNumberAssigneeBO");

		return false;
	}

	@Override
	public Boolean excuteQuery() {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		jdbctemplate.update(
				"update a set a.EXCEPTION_REMARKS=b.EXCEPTION_REMARKS,a.REVERSAL_STATUS=b.REVERSAL_STATUS,a.DISBURSAL_FINAL_STATUS=b.DISBURSAL_FINAL_STATUS,a.cordysExceptionStatus=EXCEPTION_STATUS FROM [payout].[dbo].[disbursalspoolcases] a ,[payout].[dbo].[Disbursal_TOTFile] b where a.REQNNO=b.REQNNO");
		jdbctemplate.update(
				"update  [payout].[dbo].[disbursalspoolcases] set PAYDATE = FORMAT(cast(PAYDATE as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update  [payout].[dbo].[disbursalspoolcases] set AUTHDATE= FORMAT(cast(AUTHDATE as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update  [payout].[dbo].[disbursalspoolcases] set Customer_Name=CONCAT(SALUTL,' ', LGIVNAME,' ',LSURNAME)");
		jdbctemplate.update(
				"update a set a.VENDOR=b.vendor FROM [payout].[dbo].[disbursalspoolcases] a ,[payout].[dbo].[Nature_OF_Refund] b  where a.PYMTSURC=b.Type");
		jdbctemplate
				.update("update[payout].[dbo].[disbursalspoolcases] set Vendor='SRU CASES' where DESCR  like '%SRU%' ");
		jdbctemplate.update(
				"update[payout].[dbo].[disbursalspoolcases] set Vendor ='DATAMATICS'  where  DESCR like '%SUPW%'");
		jdbctemplate
				.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='GROUP LOAN' where DESCR  like '%GL%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CHQ PRODATA' where DESCR  like '%CHQ%'");
		jdbctemplate.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='CAMS' where DESCR  like '%NBEX%'");
		jdbctemplate
				.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='NBR TEAM' where DESCR  like '%NBR%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='NBR TEAM' where DESCR  like '%NBIT%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CAMS' where DESCR  like '%SUSPENSE CLEANUP%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CAMS' where DESCR  like '%CONTRACT SUSPENSE%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='DATAMATICS' where DESCR  like '%UN-CLAIM DATA%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='UNCLAIM TEAM' where DESCR  like '%STALE CLEANUP%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='UNCLAIM TEAM' where DESCR  like '%I BANK ACTIVITY%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='UNCLAIM TEAM' where DESCR  like '%CSB TO %' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='DATAMATICS' where DESCR  like '%SUPW %' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='IPRU' where DESCR  like '%PENAL INTEREST%'");
		jdbctemplate
				.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='CAMS' where DESCR  like '%SBMAFC%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CHQ PRODATA' where DESCR  like '%CHEQUE REPROCESS%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CHQ PRODATA' where DESCR like '%CHEQUE REPROCESSING%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CHQ PRODATA' where DESCR like '%cheques reprocessing%'");
		jdbctemplate.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='ANNUITY' where DESCR like 'AN%' ");
		jdbctemplate.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='IPRU' where DESCR like 'DG%'");
		jdbctemplate
				.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='CAMS' where DESCR like 'EX CALL ID%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='IPRU' where DESCR like 'INTERIM BOUNS%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='IPRU' where DESCR like 'DISHONOR CHARGES%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CLAIM TEAM' where DESCR like  'CLAIM CASE%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='CLAIM TEAM' where DESCR  like 'REPROCESS CLAIM CASE%' ");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Vendor='GROUP LOAN' where DESCR  like 'LAN#%'");
		jdbctemplate.update("update [payout].[dbo].[disbursalspoolcases] set Vendor='IPRU' where PYMTSURC is null");
		jdbctemplate.update(
				"update a set a.Cont_Status=b.[Status] from [payout].[dbo].[disbursalspoolcases] a, [payout].[dbo].[Policy_status] b where a.AREACDEMV=b.AREACDEMV");
		jdbctemplate
				.update("update [payout].[dbo].[disbursalspoolcases] set Cont_Status='NA' where Cont_Status is null");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set Stampduty='MAIL' where SDUTY='0' and AREACDEMV='FL'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases] set GPPPolicy='Need to be check cross number in lifeasia' where AREACDEMV='FL' and CNTTYPE like '%I'  and PYMTSURC not in ('IA','RP_I')");
		jdbctemplate.update(
				"update a set a.pymtTypeBoRun ='Bo Run' FROM [payout].[dbo].[disbursalspoolcases]   a, [payout].[dbo].[BO_PAY_TYPE] b where a.PYMTSURC=b.Pymt_type");
		jdbctemplate.update(
				"update a set a.PymtTYpe=b.Pay_Type FROM [payout].[dbo].[disbursalspoolcases] a ,[payout].[dbo].[Payout_Collection_Prompt] b  where a.CHDRNUM=b.Contract_Number and  a.pymtTypeBoRun='Bo RUN'");
		jdbctemplate.update(
				"update a set  a.Medical='Mail' FROM [payout].[dbo].[disbursalspoolcases] a ,[payout].[dbo].[Medical_Trigger_Cases] b where a.CHDRNUM=b.Contract_Number and a.PMISCCHG='0'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases]  set REMARK='REVERSAL', ACTION='REVERSAL',REASON='TOF PROCESS' where DESCR like '%TOF%'");
		jdbctemplate.update(
				"update [payout].[dbo].[disbursalspoolcases]  set REMARK='REVERSAL', ACTION='REVERSAL',REASON='NRE  ACCOUNT HOLDER' where PYMTSURC in ('NG','RP_NG') and REQNTYPE not in ('G','F','A')");
		jdbctemplate.update(
				"update [payout].[dbo].[Bulk_Single_EXCP_Cases] set ExceptionPoint=CONCAT(PRN_NO,'_', EXCEPTION_NAME)");
		jdbctemplate.update(
				"insert into  [payout].[dbo].[Exception_Base_File](PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,cordys_vendor) select PRN_NO,EXCEPTION_NAME,ExceptionPoint,EXCEPTION_ERROR,EXCEPTION_STATUS,MAX_REC_DATE,VENDOR_ID  from   [payout].[dbo].[Bulk_Single_EXCP_Cases]");
		jdbctemplate.update(
				"update a set a.vendor=b.Vendor,a.spool=b.Spool FROM [payout].[dbo].[Bulk_Single_EXCP_Cases] a,[payout].[dbo].[disbursalspoolcases] b  where a.PRN_NO=b.REQNNO");
		jdbctemplate.update(
				"update a set a.LA_Owner=b.COWNNUM,a.Assignee_No=b.ASGNNUM,a.Beneficy_No=b.BNYCLT,a.Product_Code=b.CNTTYPE,a.Product_Name=b.CTYPEDES,a.SALUTL=b.SALUTL,a.LGIVNAME=b.LGIVNAME,a.LSURNAME=b.LSURNAME,a.DESCR=b.DESCR,a.Amt=b.PAYAMT,a.Client_no=b.CLNTNUM,a.Pymt_Type=b.PYMTSURC,a.[Contract]=b.CHDRNUM,a.Pay_Type=b.REQNTYPE,a.A_CNo=b.BANKACCKEY,a.IFSC=b.IFSC,a.Bank_Name=b.BANKACCDSC,a.Cust_Indicator=b.CUST_INDICATOR,a.cordysExceptionStatus=b.cordysExceptionStatus,a.AREACDEMV=b.AREACDEMV,a.SDUTY=b.SDUTY,a.PAYDATE=b.PAYDATE,a.AUTHDATE=b.AUTHDATE,a.REQNNO=b.REQNNO,a.spooldate=b.[date],a.spoolname=b.Spool,a.VENDOR=b.Vendor,a.Pymt_Type_BO_RUN=b.pymtTypeBoRun,a.Pymt_Type_BO=b.PymtTYpe,a.Cont_Status=b.Cont_Status,a.PMISCCHG=b.PMISCCHG,a.EXCEPTION_REMARKS=b.EXCEPTION_REMARKS,a.CLNTNUM=b.CLNTNUM,a.PAYAMT=b.PAYAMT, a.CHDRNUM=b.CHDRNUM,a.Fund_Source=b.PRMDETAILS,a.REVERSAL_STATUS=b.REVERSAL_STATUS,a.DISBURSAL_FINAL_STATUS=b.DISBURSAL_FINAL_STATUS FROM [payout].[dbo].[Exception_Base_File] a, [payout].[dbo].[disbursalspoolcases] b where PRN_NO=b.REQNNO ");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set PAYDATE = FORMAT(cast(PAYDATE as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set AUTHDATE= FORMAT(cast(AUTHDATE as date),'dd-MMM-yyyy')");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Customer_Name=CONCAT(SALUTL,' ', LGIVNAME,' ',LSURNAME)");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Fund_Source='Bank Funded' where Fund_Source ='B'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Fund_Source='Self Funded' where Fund_Source ='S'");
		jdbctemplate.update(
				"update a set a.LPEO=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LPPS=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LPPS] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LPS=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LPS] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LPMU=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LPMU] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LCCW=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LCCW] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LN_LO=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_Loan] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LCAP=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LCAP] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update(
				"update a set a.LEBR=b.SACSCURBAL FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Exception_Query_LEBR] b  where a.[Contract]=b.CHDRNUM");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LPEO='NA' where LPEO is null ");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LPPS='NA' where LPPS is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LPS='NA' where LPS is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LPMU='NA' where LPMU is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LN_LO='NA' where LN_LO is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LCAP='NA' where LCAP is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LCON='NA' where LCON is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LEBR='NA' where LEBR is null");
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set LCCW='NA' where LCCW is null ");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK'  where LPEO ='NA' and spoolname='10AM' and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LPPS='NA' and spoolname='10AM'   and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LPS ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File]set EXCEPTION_STATUS='CONFIRMATION_OK' where LPMU ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LN_LO ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_7'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LCAP='NA' and spoolname='10AM'   and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LCON ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LEBR ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION_OK' where LCCW ='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION'  where LPEO !='NA' and spoolname='10AM' and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LPPS !='NA' and spoolname='10AM'   and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LPS !='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LPMU !='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LN_LO !='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_7'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LCAP !='NA' and spoolname='10AM'   and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LCON !='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LEBR !='NA' and spoolname='10AM'  and EXCEPTION_NAME = 'EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='CONFIRMATION' where LCCW !='NA' and spoolname='10AM'  and EXCEPTION_NAME ='EXCEPTION_28'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Court Case' ,STATUS='Mail' where Cust_Indicator='c'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Legal Notice' ,STATUS='Mail' where Cust_Indicator='L'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Stat Auth' ,STATUS='OK' where Cust_Indicator='S'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Ombusdasman' ,STATUS='OK' where Cust_Indicator='o'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Crimanal Case' ,STATUS='OK' where Cust_Indicator='CR'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Risk' ,STATUS='Mail' where Cust_Indicator='Z'");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark='Susp Case' ,STATUS='OK' where Cust_Indicator='X'");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Cust_Ind_Remark=Cust_Indicator,STATUS='Mail' where Cust_Indicator not in ('c','L','S','o','CR','Z','X')");
		jdbctemplate.update(
				"update  [payout].[dbo].[Exception_Base_File] set Excetion_Point_Payment_Type=CONCAT(EXCEPTION_NAME,' ',Pymt_Type)");
		jdbctemplate.update(
				"update a set a.EXCEPTION_STATUS=b.EXCEPTION_STATUS, a.Remark='PROCESS',a.Reason='As Per Logic Exception Ok',a.[Action]='process'  from  [payout].[dbo].[Exception_Base_File] a, [payout].[dbo].[CONFIRMATION_OK] b where a.Excetion_Point_Payment_Type=b.ExcetionPointPayment");
		jdbctemplate.update(
				"update a set a.mail_sub=b.Mailsub,a.Reversal_Remark=b.Reversal_Remark FROM [payout].[dbo].[Exception_Base_File] a , [payout].[dbo].[Excep_Master_Check_List] b  where a.EXCEPTION_NAME=b.EXCEPTION_NAME");
		jdbctemplate.update(
				"update a set a.[Action]=b.[ACTION],a.Reason=b.REASON ,a.Remark=b.remark ,a.uploadId=b.uploadId from [payout].[dbo].[Bulk_Single_EXCP_Cases] a, [payout].[dbo].[Exception_Discrepancy_Report_PRODATA] b where a.ExceptionPoint=b.exceptionPoint");
		jdbctemplate.update(
				"update a set a.[Action]=b.[ACTION],a.Remark=b.REMARK,a.Reason=b.REASON,a.uploadId=b.uploadId  from [payout].[dbo].[Bulk_Single_EXCP_Cases] a,[payout].[dbo].[Exception_Mail_Action_File] b where a.ExceptionPoint=b.[EXCEPTION_POINT]");
		jdbctemplate.update(
				"update a set  a.Remark=b.ACTION,a.Action=b.ACTION,a.Reason=b.REASON,a.uploadId=b.uploadId  from [payout].[dbo].[Exception_Base_File] a, [payout].[dbo].[Mail_Request_Reversal_PRN] b where a.PRN_NO=b.PRN_NO");
//		jdbctemplate.update(
//				"update a set a.Action=b.Action,a.Remark=b.Remark,a.Reason=b.Reason,a.UploadId=b.uploadId FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Bulk_Single_EXCP_Cases] b where a.REQNNO=b.PRN_NO");

		jdbctemplate.update(
				"update a set a.Action=b.Action,a.Remark=b.Remark,a.Reason=b.Reason,a.UploadId=b.uploadId FROM [payout].[dbo].[Exception_Base_File] a ,[payout].[dbo].[Bulk_Single_EXCP_Cases] b where a.EXCEPTION_POINT=b.ExceptionPoint");

		jdbctemplate.update(
				"update a set a.uploadname=b.username  from  [payout].[dbo].[Exception_Base_File] a, [payout].[dbo].[tbl_user] b where a.UploadId=b.[emp id]");
		jdbctemplate.update("UPDATE [payout].[dbo].[Exception_Base_File] SET [Remark] = upper ([Remark]);");
		jdbctemplate
				.update("update [payout].[dbo].[Exception_Base_File] set [Action]='process'   where Remark='PROCESS' ");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set [Action]='REVERSAL'   where Remark='REVERSAL' ");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set Reason = Reversal_Remark  where Remark='REVERSAL'");
//		jdbctemplate.update(
//				"update [payout].[dbo].[Exception_Base_File] set Reason=CONCAT('Confirmation mail recd from',' ',uploadname) where Remark='PROCESS' ");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set Reason=CONCAT('Confirmation mail recd from',' ',uploadname) where Remark='PROCESS' and Reason is null");
		jdbctemplate.update(
				"update[payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='OK',flag='Done' where EXCEPTION_STATUS in ('CONFIRMATION','CONFIRMATION_OK') and Remark='Process' and flag is null");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set EXCEPTION_STATUS='Action',flag='Done'  where EXCEPTION_STATUS in ('CONFIRMATION','CONFIRMATION_OK') and Remark='Reversal' and flag is null");

		// extra query
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set  EXCEPTION_STATUS ='CONFIRMATION_Product_Code E38-Other than in force'  where Product_Code='E38' and Cont_Status!='In Force'");

		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set OWNERSHIP='Amol and Dhaval' where  EXCEPTION_NAME in ('EXCEPTION_27','EXCEPTION_40','EXCEPTION_41','EXCEPTION_44','EXCEPTION_45')");
		jdbctemplate.update(
				"update [payout].[dbo].[Exception_Base_File] set OWNERSHIP='SPC Team' where EXCEPTION_NAME in ('EXCEPTION_38','EXCEPTION_7') and Pymt_Type in ('LN','RP_LN')");
		
		jdbctemplate.update("update [payout].[dbo].[Exception_Base_File] set OWNERSHIP='Legal Team' where EXCEPTION_NAME='EXCEPTION_3'");

		return false;

	}

	@Override
	public List<String> exceptionFileName() {

		return jdbctemplate.queryForList("select filename from [payout].[dbo].[Exception_Filename] where flag= 'Y'",
				String.class);
	}
	
	

	@Override
	public boolean uploadDisbursalSpool(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_DisbursalSpoolCasesUpload](?) }"); // store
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
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_DisbursalCordysTot](?) }"); // store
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
	public boolean uplBulkExptProcessPoolCase(String string) {
		try {

			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_BulkSingleEXCPCases](?) }"); // store
																											// procedure
			// ? removed // name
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
	public boolean uplExceptionQuery(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExceptionQuery](?) }"); // store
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
	public boolean uplPayoutCollectionPrompt(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_PayoutCollectionPrompt](?) }"); // store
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
	public boolean uplMedicalTriggerCases(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_MedicalTriggerCases](?) }"); // store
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
	public boolean uploadNatureofRefund(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_NatureOFRefund](?) }"); // store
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
	public boolean uplBoPayType(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_BOPAYTYPE](?) }"); // store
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
	public boolean uploadConfirmationOk(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_CONFIRMATIONOK](?) }"); // store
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
	public boolean uploadPolicyStatus(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_PolicyStatus](?) }"); // store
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
	public boolean uploadExceptionMasterCheckList(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExcepMasterCheckList](?) }"); // store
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
	public boolean uploadExceptionDiscrepancyReport(String string, String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con
					.prepareCall("{ call [payout].[dbo].[SP_ExceptionDiscrepancyReportPRODATA](?,?) }"); // store
			// procedure
			// name
			cs.setString(1, string);
			cs.setString(2, username);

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
	public boolean uploadExceptionMailActionFile(String string, String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_ExceptionMailAction](?,?) }"); // store
			// procedure
			// name
			cs.setString(1, string);
			cs.setString(2, username);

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
	public boolean uploadMailRequestReversalPRNFile(String string, String username) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_MailRequestReversalPRN](?,?) }"); // store
			// procedure
			// name
			cs.setString(1, string);
			cs.setString(2, username);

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
	public boolean uploadTOTElectronicFile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_TOTElectronic](?) }");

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
	public boolean uploadAssigneeBoFile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_BoAssignee](?) }");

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
	public boolean uploadFinopsPayoutClosureMISFile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_Finops Payout Closure MIS](?) }");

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
	public boolean uploadCordysVendorFile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_CordysVendor](?) }");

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
	public boolean uploadNeedCheckDEFile(String string) {
		try {
			Connection con = dataSource.getConnection();
			CallableStatement cs = con.prepareCall("{ call [payout].[dbo].[SP_NeedCheckDE](?) }");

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
	public List<CPDDataModel> CPDDDatafile(String startdate, String enddate, String vendname, String splname) {
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "SELECT PAYDATE, AUTHDATE, CLNTNUM, REQNNO, CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO, SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02, CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK, CLTPCODE, RMBLPHONE, STDHOME01, STDHOME02, HOMEPH01, HOMEPH02, DESCRIPTION, CNTTYPE, CTYPEDES, AGNTNUM, AGGIVNAME, AGSURNAME, AGNTAD01, AGNTAD02, AGNTAD03, AGNTAD04, AGNTAD05, LANDMARK, PCODE, GROSSPREM, PMISCCHG, SDUTY, ASGNIND, CPDATE, SINSTAMT, PTDATE, SPLINDIC, MBNKREF, RSTAFLAG, RINTERNET, EMAILOFF, AGSTDHOM01, AGSTDHOM02, AGHOMEPH01, AGHOMEPH02, AGEMAILOFF, PYMTSURC, ADSC01, ADSC02, ADSC03, ADSC04, ADSC05, ADSC06, ADSC07, ADSC08, ADSC09, ADSC10, FOR_ATT_OF, NETAMT, BANKACCKEY, BANKDESC, BANKKEY, FUND_AMOUNT, MONIES_DATE, PTRNEFF, DESCR, REGISTER, BRHDESC, BANKCODE, AREACDEMV, STATCODE, COWNNUM, ASGNNUM, BNYCLT, PRMDETAILS, MLRESIND, CHDRSTCD_E, NOTELINE01, NOTELINE02, NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, TDSTOT, GROSS, LANNO, AGCLNTNUM, ZMASTRCD FROM [payout].[dbo].[disbursalspoolcases] WHERE REQNTYPE='1' AND CONVERT(DATE, date, 105) BETWEEN '"
					+ startdate + "' AND '" + enddate + "' AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,DESCRIPTION,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,BANKDESC,BANKKEY,FUND_AMOUNT,MONIES_DATE,PTRNEFF,DESCR,REGISTER,BRHDESC,BANKCODE,AREACDEMV,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,TDSTOT,GROSS,LANNO,AGCLNTNUM,ZMASTRCD from [payout].[dbo].[disbursalspoolcases]  where  REQNTYPE='1' and convert(date,date,105) between  '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<CPDDataModel>>() {
			@Override
			public List<CPDDataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<CPDDataModel> studentList = new ArrayList<CPDDataModel>();
				while (rs.next()) {
					CPDDataModel student = new CPDDataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47), rs.getString(48),
							rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52), rs.getString(53),
							rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57), rs.getString(58),
							rs.getString(59), rs.getString(60), rs.getString(61), rs.getString(62), rs.getString(63),
							rs.getString(64), rs.getString(65), rs.getString(66), rs.getString(67), rs.getString(68),
							rs.getString(69), rs.getString(70), rs.getString(71), rs.getString(72), rs.getString(73),
							rs.getString(74), rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78),
							rs.getString(79), rs.getString(80), rs.getString(81), rs.getString(82), rs.getString(83),
							rs.getString(84), rs.getString(85), rs.getString(86), rs.getString(87), rs.getString(88),
							rs.getString(89), rs.getString(90), rs.getString(91), rs.getString(92), rs.getString(93),
							rs.getString(94), rs.getString(95), rs.getString(96));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ELEDataModel> ELEDDatafile(String startdate, String enddate, String vendname, String splname) {

//		final String query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1' and  convert(date,date,105) between  '"
		// + startdate + "' and '"+ enddate +"'";

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1'  AND CONVERT(DATE, date, 105) BETWEEN '"
					+ startdate + "' AND '" + enddate + "' AND  Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select PAYDATE,AUTHDATE,CLNTNUM,REQNNO,CHEQNO,PAYAMT,REQNTYPE,CHDRNUM,TTMPRCNO,SALUTL,LGIVNAME,LSURNAME,CLTADDR01,CLTADDR02,CLTADDR03,CLTADDR04,CLTADDR05,LANDMARK,CLTPCODE,RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,[DESCRIPTION],CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,AGNTAD05,LANDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,IFSC,BANKKEY,BANKDESC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,AUTHCODE,COLLAMT,STATCODE,COWNNUM,ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,DESCR,TDSTOT,GROSS,AGCLNTNUM,ZMASTRCD  from [payout].[dbo].[disbursalspoolcases]  where REQNTYPE !='1' and  convert(date,date,105) between  '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ELEDataModel>>() {
			@Override
			public List<ELEDataModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ELEDataModel> studentList = new ArrayList<ELEDataModel>();
				while (rs.next()) {
					ELEDataModel student = new ELEDataModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27), rs.getString(28),
							rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32), rs.getString(33),
							rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37), rs.getString(38),
							rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42), rs.getString(43),
							rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47), rs.getString(48),
							rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52), rs.getString(53),
							rs.getString(54), rs.getString(55), rs.getString(56), rs.getString(57), rs.getString(58),
							rs.getString(59), rs.getString(60), rs.getString(61), rs.getString(62), rs.getString(63),
							rs.getString(64), rs.getString(65), rs.getString(66), rs.getString(67), rs.getString(68),
							rs.getString(69), rs.getString(70), rs.getString(71), rs.getString(72), rs.getString(73),
							rs.getString(74), rs.getString(75), rs.getString(76), rs.getString(77), rs.getString(78),
							rs.getString(79), rs.getString(80), rs.getString(81), rs.getString(82), rs.getString(83),
							rs.getString(84), rs.getString(85), rs.getString(86), rs.getString(87), rs.getString(88),
							rs.getString(89), rs.getString(90), rs.getString(91), rs.getString(92), rs.getString(93),
							rs.getString(94), rs.getString(95));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionELECPDCordys> ExceptionELECPDCordysfile(String startdate, String enddate, String vendname,
			String splname) {

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where  REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where  REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

//		 final String query = "select
		// PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus
		// from [payout].[dbo].[Exception_Base_File] where REQNNO is not null and
		// convert(date,spooldate,105) between '"+ startdate + "' and '"+ enddate + "'";
		 System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionELECPDCordys>>() {
			@Override
			public List<ExceptionELECPDCordys> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionELECPDCordys> studentList = new ArrayList<ExceptionELECPDCordys>();
				while (rs.next()) {
					ExceptionELECPDCordys student = new ExceptionELECPDCordys(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionELECPDModel> ExceptionELECPDfile(String startdate, String enddate, String vendname,
			String splname) {

		final String query = " "; // file nko

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionELECPDModel>>() {
			@Override
			public List<ExceptionELECPDModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ExceptionELECPDModel> studentList = new ArrayList<ExceptionELECPDModel>();
				while (rs.next()) {
					ExceptionELECPDModel student = new ExceptionELECPDModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22),
							rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26), rs.getString(27),
							rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31), rs.getString(32),
							rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36), rs.getString(37),
							rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41), rs.getString(42),
							rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46), rs.getString(47),
							rs.getString(48), rs.getString(49), rs.getString(50), rs.getString(51), rs.getString(52),
							rs.getString(53), rs.getString(54));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<StampDutyNotDeductedModel> StampDutyNotDeductedfile(String startdate, String enddate, String vendname,
			String splname) {

		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,SDUTY,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Stampduty='MAIl' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,SDUTY,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Stampduty='MAIl' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<StampDutyNotDeductedModel>>() {
			@Override
			public List<StampDutyNotDeductedModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<StampDutyNotDeductedModel> studentList = new ArrayList<StampDutyNotDeductedModel>();
				while (rs.next()) {
					StampDutyNotDeductedModel student = new StampDutyNotDeductedModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeAttachedCPDELELoanModel> AssigneeAttachedCPDELELoanfile(String startdate, String enddate,
			String vendname, String splname) {

		// final String query = "select
		// PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR
		// ,* from Exception_Base_File where convert(date,Rec_Date,105) between '"
		// + startdate + "' and '" + enddate + "'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR  from [payout].[dbo].[Exception_Base_File]  where REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION'  and VENDOR='LOAN' and EXCEPTION_NAME='EXCEPTION_38' and Pymt_Type in ('LN','RP_LN')  and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR  from [payout].[dbo].[Exception_Base_File]  where REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION'  and VENDOR='LOAN' and EXCEPTION_NAME='EXCEPTION_38' and Pymt_Type in ('LN','RP_LN')  and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

		System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeAttachedCPDELELoanModel>>() {
			@Override
			public List<AssigneeAttachedCPDELELoanModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeAttachedCPDELELoanModel> studentList = new ArrayList<AssigneeAttachedCPDELELoanModel>();
				while (rs.next()) {
					AssigneeAttachedCPDELELoanModel student = new AssigneeAttachedCPDELELoanModel(rs.getString(1),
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
	public List<AssigneeAttachedCPDELEIPRUModel> AssigneeAttachedCPDELEIPRUfile(String startdate, String enddate,
			String vendname, String splname) {

//			final String query="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//					+ startdate +"' and '" + enddate +"'";
//			

		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null and VENDOR not in ('CAMS','Datamatic','3i Infotech') and EXCEPTION_STATUS in ('OK','ACTION') and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,  * from [payout].[dbo].[Exception_Base_File]  where Pymt_Type not in ('LN','RP_LN') and EXCEPTION_NAME='EXCEPTION_38' and REQNNO is not null  and VENDOR not in ('CAMS','Datamatic','3i Infotech') and EXCEPTION_STATUS in ('OK','ACTION') and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeAttachedCPDELEIPRUModel>>() {
			@Override
			public List<AssigneeAttachedCPDELEIPRUModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeAttachedCPDELEIPRUModel> studentList = new ArrayList<AssigneeAttachedCPDELEIPRUModel>();
				while (rs.next()) {
					AssigneeAttachedCPDELEIPRUModel student = new AssigneeAttachedCPDELEIPRUModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	public List<ConfirmationRequiredELECPDLNLOModel> ConfirmationRequiredELECPDLNLOfile(String startdate,
			String enddate, String vendname, String splname) {
//
//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_7'  and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ConfirmationRequiredELECPDLNLOModel>>() {
			@Override
			public List<ConfirmationRequiredELECPDLNLOModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ConfirmationRequiredELECPDLNLOModel> studentList = new ArrayList<ConfirmationRequiredELECPDLNLOModel>();
				while (rs.next()) {
					ConfirmationRequiredELECPDLNLOModel student = new ConfirmationRequiredELECPDLNLOModel(
							rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
							rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ConfiReqEmployerEmployeeModel> ConfiReqEmployerEmployeefile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,Rec_Date,105) between '"
//					+ startdate +"' and '" + enddate +"'";

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_NAME='EXCEPTION_41' and REQNNO is not null and EXCEPTION_STATUS='CONFIRMATION' and CONVERT (date ,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ConfiReqEmployerEmployeeModel>>() {
			@Override
			public List<ConfiReqEmployerEmployeeModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ConfiReqEmployerEmployeeModel> studentList = new ArrayList<ConfiReqEmployerEmployeeModel>();
				while (rs.next()) {
					ConfiReqEmployerEmployeeModel student = new ConfiReqEmployerEmployeeModel(rs.getString(1),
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
	public List<Excep1LakhCheckClaimModel> Excep1LakhCheckClaimfile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE' and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE'  and amt > 100000 and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where DESCR='CLAIM CASE' and amt > 100000 and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<Excep1LakhCheckClaimModel>>() {
			@Override
			public List<Excep1LakhCheckClaimModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<Excep1LakhCheckClaimModel> studentList = new ArrayList<Excep1LakhCheckClaimModel>();
				while (rs.next()) {
					Excep1LakhCheckClaimModel student = new Excep1LakhCheckClaimModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17),
							rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<Excep1LakhCheckProdataModel> Excep1LakhCheckProdatafile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query ="select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		

		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,A_CNo,IFSC,Product_Code,Customer_Name,Remark,Reason,DESCR,VENDOR,UploadStatus, AUDIT_REMARK from [payout].[dbo].[Exception_Base_File]  where amt > 100000 and DESCR !='CLAIM CASE' and VENDOR not in ('CAMS','DATAMATICS','3I - INFOTECH') and EXCEPTION_NAME not in ('EXCEPTION_38','EXCEPTION_41','EXCEPTION_40','EXCEPTION_27','EXCEPTION_3') and Action='PROCESS' and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<Excep1LakhCheckProdataModel>>() {
			@Override
			public List<Excep1LakhCheckProdataModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<Excep1LakhCheckProdataModel> studentList = new ArrayList<Excep1LakhCheckProdataModel>();
				while (rs.next()) {
					Excep1LakhCheckProdataModel student = new Excep1LakhCheckProdataModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionClaimsProdataModel> ExceptionClaimsProdatafile(String startdate, String enddate,
			String vendname, String splname) {
//
//		final String query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where DESCR='CLAIM CASE' and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";  up takycha ka upl_date

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CTYPEDES,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where upl_date between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {

			query = "select PRN_NO,POLICY_NO,CLIENT_NO,EXCEPTION_NAME,EXCEPTION_STATUS,EXCEPTION_ERROR,VENDOR_ID,PAYAMT,CLNTNUM,REQNTYPE,PYMTSURC,PAY_TYPE,MAX_REC_DATE,COWNNUM,AGNTNUM,BANKACCKEY,BANKDESC,IFSC,SALUTL,LGIVNAME,LSURNAME,BNYCLT,CNTTYPE,CTYPEDES,CUST_INDICATOR,DESCR,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_PS,ACCNT_BAL_LP_S,ACCNT_BAL_LP_MU,cACCNT_BAL_LN_LO,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_ON,ACCNT_BAL_LE_BR,ACCNT_BAL_LC_CW from [payout].[dbo].[Bulk_Single_EXCP_Cases] where  upl_date between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionClaimsProdataModel>>() {
			@Override
			public List<ExceptionClaimsProdataModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ExceptionClaimsProdataModel> studentList = new ArrayList<ExceptionClaimsProdataModel>();
				while (rs.next()) {
					ExceptionClaimsProdataModel student = new ExceptionClaimsProdataModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<MedicalChargesNotDeductedModel> MedicalChargesNotDeductedfile(String startdate, String enddate,
			String vendname, String splname) {
//
//		final String query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "
//		        + startdate +"' and '" + enddate +"'";

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select CLNTNUM,REQNNO,CHEQNO,REQNTYPE,CHDRNUM,TTMPRCNO,CNTTYPE,PMISCCHG,PYMTSURC,DESCR,AREACDEMV from disbursalspoolcases where Medical='MAIl' and convert(date,date,105) between ' "
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<MedicalChargesNotDeductedModel>>() {
			@Override
			public List<MedicalChargesNotDeductedModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<MedicalChargesNotDeductedModel> studentList = new ArrayList<MedicalChargesNotDeductedModel>();
				while (rs.next()) {
					MedicalChargesNotDeductedModel student = new MedicalChargesNotDeductedModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ServicingPoliciesMWPAModel> ServicingPoliciesMWPAfile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]   where EXCEPTION_NAME='EXCEPTION_40' and EXCEPTION_STATUS='Confirmation' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ServicingPoliciesMWPAModel>>() {
			@Override
			public List<ServicingPoliciesMWPAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ServicingPoliciesMWPAModel> studentList = new ArrayList<ServicingPoliciesMWPAModel>();
				while (rs.next()) {
					ServicingPoliciesMWPAModel student = new ServicingPoliciesMWPAModel(rs.getString(1),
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
	public List<EFTControlImplementedExcepLevelModel> EFTcontrolimplementedExcepLevelfile(String startdate,
			String enddate, String vendname, String splname) {

//		final String query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select REQNNO,PAYAMT, CLNTNUM,PYMTSURC,CHDRNUM,Cont_Status,REQNTYPE,CNTTYPE,CTYPEDES,Customer_Name,DESCR,Vendor,PymtTYpe,date from disbursalspoolcases where PymtTYpe is not null and REQNTYPE!='A' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<EFTControlImplementedExcepLevelModel>>() {
			@Override
			public List<EFTControlImplementedExcepLevelModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<EFTControlImplementedExcepLevelModel> studentList = new ArrayList<EFTControlImplementedExcepLevelModel>();
				while (rs.next()) {
					EFTControlImplementedExcepLevelModel student = new EFTControlImplementedExcepLevelModel(
							rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
							rs.getString(11), rs.getString(12), rs.getString(13));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ExceptionDiscrepancyReporPDModel> ExceptionDiscrepancyReporPDfile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";

		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,EXCEPTION_STATUS,CREATED_ON,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,LA_Owner,Assignee_No,A_CNo,IFSC,Bank_Name,Beneficy_No,Product_Code,Product_Name,Fund_Source,Cust_Indicator,Cust_Ind_Remark,STATUS,Customer_Name,Remark,Action,Reason,Reversal_Remark,DESCR,VENDOR,OWNERSHIP,INSTRCUTION,cordys_vendor,mail_sub,LPEO,LPPS,LPS,LPMU,LN_LO,LCAP,LCON,LEBR,LCCW,Pay_Type,ReceiptDate,Rec_Date,Aging,UploadStatus from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and vendor not in ('CAMS','DATAMATICS','3I - INFOTECH','IPRU') and EXCEPTION_NAME not in ('EXCEPTION_41','EXCEPTION_40','EXCEPTION_44','EXCEPTION_27','EXCEPTION_3','EXCEPTION_45') and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionDiscrepancyReporPDModel>>() {
			@Override
			public List<ExceptionDiscrepancyReporPDModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ExceptionDiscrepancyReporPDModel> studentList = new ArrayList<ExceptionDiscrepancyReporPDModel>();
				while (rs.next()) {
					ExceptionDiscrepancyReporPDModel student = new ExceptionDiscrepancyReporPDModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21),
							rs.getString(22), rs.getString(23), rs.getString(24), rs.getString(25), rs.getString(26),
							rs.getString(27), rs.getString(28), rs.getString(29), rs.getString(30), rs.getString(31),
							rs.getString(32), rs.getString(33), rs.getString(34), rs.getString(35), rs.getString(36),
							rs.getString(37), rs.getString(38), rs.getString(39), rs.getString(40), rs.getString(41),
							rs.getString(42), rs.getString(43), rs.getString(44), rs.getString(45), rs.getString(46),
							rs.getString(47), rs.getString(48), rs.getString(49));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<BoModel> Bofile(String startdate, String enddate, String vendname, String splname) {

		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select CHDRNUM from disbursalspoolcases   where  pymtTypeBoRun='BO Run' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spool IN ("
					+ splnameString + ")";
		} else {
			query = "select CHDRNUM from disbursalspoolcases   where  pymtTypeBoRun='BO Run' and convert(date,date,105) between '"
					+ startdate + "' and '" + enddate + "'";

		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<BoModel>>() {
			@Override
			public List<BoModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<BoModel> studentList = new ArrayList<BoModel>();
				while (rs.next()) {
					BoModel student = new BoModel(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

//	@Override
//	public List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,String vendname,String splname) {
//		
//		 
//////		final String query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,Rec_Date,105) between '"
//////				+ startdate +"' and '" + enddate +"'";
//		
//		String query;
//		
//		if (!vendname.isEmpty() && !splname.isEmpty()) {
//	        String[] vendorNames = vendname.split(",");
//	        String[] spoolNames = splname.split(",");
//
//	        StringBuilder vendorNameBuilder = new StringBuilder();
//	        for (String name : vendorNames) {
//	            vendorNameBuilder.append("'");
//	            vendorNameBuilder.append(name.trim());
//	            vendorNameBuilder.append("',");
//	        }
//	        String vendnameString = vendorNameBuilder.toString();
//	        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);
//
//	        StringBuilder spoolNameBuilder = new StringBuilder();
//	        for (String name : spoolNames) {
//	            spoolNameBuilder.append("'");
//	            spoolNameBuilder.append(name.trim());
//	            spoolNameBuilder.append("',");
//	        }
//	        String splnameString = spoolNameBuilder.toString();
//	        splnameString = splnameString.substring(0, splnameString.length() - 1);
//        
//            query = "select top(1800) PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and  cordysExceptionStatus='CONFIRMATION' and Remark in ('process' , 'Reversal') and REQNNO is not null  and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spoolname IN (" + splnameString + ")";
//		}
//		else {
//			query = "select top(1800) PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and  cordysExceptionStatus='CONFIRMATION' and Remark in ('process' , 'Reversal') and REQNNO is not null  and convert(date,spooldate,105) between '"					+ startdate +"' and '" + enddate +"'";
////		}
////		//System.out.println("query " + query);
////
//				
//				return jdbctemplate.query(query, new ResultSetExtractor<List<UploadSingleExceptionBulkModel>>() {
//			@Override
//			public List<UploadSingleExceptionBulkModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//				List<UploadSingleExceptionBulkModel> studentList = new ArrayList<UploadSingleExceptionBulkModel>();
//				while (rs.next()) {
//					UploadSingleExceptionBulkModel student = new UploadSingleExceptionBulkModel(rs.getString(1), rs.getString(2),
//							rs.getString(3), rs.getString(4));
//					studentList.add(student);
//				}
//				return studentList;
//			}
//		});
//		}

	@Override
	public List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,
			String vendname, String splname) {
		String baseQuery = "SELECT PRN_NO, EXCEPTION_NAME, [Action], Remark "
				+ "FROM (SELECT PRN_NO, EXCEPTION_NAME, [Action], Remark, "
				+ "ROW_NUMBER() OVER (ORDER BY PRN_NO) AS RowNum " + "FROM [payout].[dbo].[Exception_Base_File] "
				+ "WHERE EXCEPTION_STATUS IN ('OK', 'CONFIRMATION_OK') " + "AND cordysExceptionStatus = 'CONFIRMATION' "
				+ "AND Remark IN ('process', 'Reversal') " + "AND REQNNO IS NOT NULL "
				+ "AND CONVERT(date, spooldate, 105) BETWEEN ? AND ?";

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			baseQuery += " AND Vendor IN (" + vendnameString + ") AND spoolname IN (" + splnameString + ")";
		}

		baseQuery += ") AS Sub " + "WHERE RowNum BETWEEN ? AND ?";

		int count = jdbctemplate.queryForObject( // query object khutli pn query lihnyasth
				"SELECT COUNT(*) FROM (SELECT PRN_NO, EXCEPTION_NAME, [Action], Remark,ROW_NUMBER() OVER (ORDER BY PRN_NO) AS RowNum FROM [payout].[dbo].[Exception_Base_File] WHERE EXCEPTION_STATUS IN ('OK', 'CONFIRMATION_OK') AND cordysExceptionStatus = 'CONFIRMATION' AND Remark IN ('process', 'Reversal') AND REQNNO IS NOT NULL AND CONVERT(date, spooldate, 105) BETWEEN '2023-05-24' AND '2023-05-24') AS Sub WHERE RowNum BETWEEN '1' AND '1800'",
				Integer.class);

		int index = count /= 1800;

		// System.out.println("abc " + index);

		// System.out.println(" " + startdate);
		// System.out.println(" " + enddate);

		List<UploadSingleExceptionBulkModel> resultList = new ArrayList<>();
		int batchSize = 1800;
		int offset = 0;
		boolean hasMoreRecords = true;

		while (hasMoreRecords) {
			int startRow = offset + 1;
			int endRow = offset + batchSize;

			List<UploadSingleExceptionBulkModel> batchResult = jdbctemplate.query(baseQuery,
					new Object[] { startdate, enddate, startRow, endRow },
					new ResultSetExtractor<List<UploadSingleExceptionBulkModel>>() {
						@Override
						public List<UploadSingleExceptionBulkModel> extractData(ResultSet rs)
								throws SQLException, DataAccessException {
							List<UploadSingleExceptionBulkModel> studentList = new ArrayList<>();
							while (rs.next()) {
								UploadSingleExceptionBulkModel student = new UploadSingleExceptionBulkModel(
										rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4));
								studentList.add(student);
							}
							return studentList;
						}
					});
			resultList.addAll(batchResult);

			if (batchResult.size() < batchSize) {
				hasMoreRecords = false;
			} else {
				offset += batchSize;
			}
		}
		// System.out.println(" query = " + baseQuery);
		return resultList;
	}

//	@Override
//	public List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,String vendname,String splname) {
//		
//		 
//
//////		final String query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,Rec_Date,105) between '"				+ startdate +"' and '" + enddate +"'";
//		

	@Override
	public List<UploadSingleExceptionBulkModel> export(String startdate, String enddate, String vendname,
			String splname, int offset, int rownum) {
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select  PRN_NO,EXCEPTION_NAME,[Action],Remark from " + "(\r\n"
					+ "	select record = row_number() over(order by prn_no asc), * from [payout].[dbo].[Exception_Base_File] "
					+ "	where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and cordysExceptionStatus='CONFIRMATION' \r\n"
					+ "	and Remark in ('process' , 'Reversal') and convert(date,spooldate,105) between '" + startdate
					+ "' and '" + enddate + "' AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")" + "	order by prn_no asc offset " + offset + " rows "
					+ ") as countif where countif.record <= " + rownum
					+ " and EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and cordysExceptionStatus='CONFIRMATION' \r\n"
					+ "	and Remark in ('process' , 'Reversal') and convert(date,spooldate,105) between '" + startdate
					+ "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select  PRN_NO,EXCEPTION_NAME,[Action],Remark from " + "(\r\n"
					+ "	select record = row_number() over(order by prn_no asc), * from [payout].[dbo].[Exception_Base_File] "
					+ "	where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and cordysExceptionStatus='CONFIRMATION' \r\n"
					+ "	and Remark in ('process' , 'Reversal') and convert(date,spooldate,105) between '" + startdate
					+ "' and '" + enddate + "'" + "	order by prn_no asc offset " + offset + " rows "
					+ ") as countif where countif.record <= " + rownum
					+ " and EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and cordysExceptionStatus='CONFIRMATION' \r\n"
					+ "	and Remark in ('process' , 'Reversal') and convert(date,spooldate,105) between '" + startdate
					+ "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<UploadSingleExceptionBulkModel>>() {
			@Override
			public List<UploadSingleExceptionBulkModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<UploadSingleExceptionBulkModel> studentList = new ArrayList<UploadSingleExceptionBulkModel>();
				while (rs.next()) {
					UploadSingleExceptionBulkModel student = new UploadSingleExceptionBulkModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});
	}

	@Override
	public List<ProcessConNpsExcepModel> ProcessConNpsExcepModelfile(String startdate, String enddate, String vendname,
			String splname) {
//
//		final String query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
		String query;
		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {

			query = "select PRN_NO,EXCEPTION_NAME,EXCEPTION_POINT,EXCEPTION_ERROR,Amt,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}
		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ProcessConNpsExcepModel>>() {
			@Override
			public List<ProcessConNpsExcepModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ProcessConNpsExcepModel> studentList = new ArrayList<ProcessConNpsExcepModel>();
				while (rs.next()) {
					ProcessConNpsExcepModel student = new ProcessConNpsExcepModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
							rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12),
							rs.getString(13), rs.getString(14));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<ConfirmReqEleTdsCasesModel> ConfirmReqEleTdsCasesfile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
					+ splnameString + ")";
		} else {
			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ConfirmReqEleTdsCasesModel>>() {
			@Override
			public List<ConfirmReqEleTdsCasesModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<ConfirmReqEleTdsCasesModel> studentList = new ArrayList<ConfirmReqEleTdsCasesModel>();
				while (rs.next()) {
					ConfirmReqEleTdsCasesModel student = new ConfirmReqEleTdsCasesModel(rs.getString(1),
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
	public List<ExceptionNeedToCheckLifeasiaModel> NeedToCheckLifeasiafile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			

			query = "select Policyno,Assigneeid,AssigneeName,'' from  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DataEntrystatus='Need To Check LA'";
		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,Assigneeid,AssigneeName,'' from  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DataEntrystatus='Need To Check LA'";

		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<ExceptionNeedToCheckLifeasiaModel>>() {
			@Override
			public List<ExceptionNeedToCheckLifeasiaModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<ExceptionNeedToCheckLifeasiaModel> studentList = new ArrayList<ExceptionNeedToCheckLifeasiaModel>();
				while (rs.next()) {
					ExceptionNeedToCheckLifeasiaModel student = new ExceptionNeedToCheckLifeasiaModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<NeedCheckAssigneeModel> NeedCheckAssigneefile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,Assigneeid,AssigneeName,DataEntrystatus,'' from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DataEntrystatus='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,Assigneeid,AssigneeName,DataEntrystatus,'' from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DataEntrystatus='Data Entry Pending'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<NeedCheckAssigneeModel>>() {
			@Override
			public List<NeedCheckAssigneeModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NeedCheckAssigneeModel> studentList = new ArrayList<NeedCheckAssigneeModel>();
				while (rs.next()) {
					NeedCheckAssigneeModel student = new NeedCheckAssigneeModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<NeedCheckDeMWPAModel> NeedCheckDeMWPAfile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status,MwpaName from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<NeedCheckDeMWPAModel>>() {
			@Override
			public List<NeedCheckDeMWPAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<NeedCheckDeMWPAModel> studentList = new ArrayList<NeedCheckDeMWPAModel>();
				while (rs.next()) {
					NeedCheckDeMWPAModel student = new NeedCheckDeMWPAModel(rs.getString(1), rs.getString(2),
							rs.getString(3), rs.getString(4), rs.getString(5));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeMWPACasesMISCncDataModel> AssigneeMWPACasesMISCncfile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Callid,RecvdDateDateFormat,Calltype,Subtype,Callcategory,Policyno,Owner,Callsource,Location1,State,Calldesc,Custid,Applicationno,Callstatus,PDOWNERSHIP,OWNERSHIP,STANDARDREMARK,FinalREMARK,hold,HOLDReason,ChannelDescription9 from  [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where convert(date,RecvdDateDateFormat,105) between '"
					+ startdate + "' and '" + enddate + "'";

		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeMWPACasesMISCncDataModel>>() {
			@Override
			public List<AssigneeMWPACasesMISCncDataModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeMWPACasesMISCncDataModel> studentList = new ArrayList<AssigneeMWPACasesMISCncDataModel>();
				while (rs.next()) {
					AssigneeMWPACasesMISCncDataModel student = new AssigneeMWPACasesMISCncDataModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
							rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15), rs.getString(16),
							rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20), rs.getString(21));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeMWPACasesMISMainDataAssigneeeModel> AssigneeMWPACasesMISMainDataAssigneeefile(String startdate,
			String enddate, String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,Assigneeid,AssigneeName,ClientNumberAssigneeBO,PolicyStatus,SuspenseAmount,CustFullName,CustIndicator,DeathDate,RecvdDateDateFormat,DataEntrystatus,Checkingstatus,PRN,PaymentStatus,CustFullName,Mode,PDOWNERSHIP,OWNERSHIP,STANDARDREMARK,FinalREMARK,HOLD,HOLDReason,ChannelDescription9,'' from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where  Assigneeid is not null  and convert(date,RecvdDateDateFormat,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeMWPACasesMISMainDataAssigneeeModel>>() {
			@Override
			public List<AssigneeMWPACasesMISMainDataAssigneeeModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeMWPACasesMISMainDataAssigneeeModel> studentList = new ArrayList<AssigneeMWPACasesMISMainDataAssigneeeModel>();
				while (rs.next()) {
					AssigneeMWPACasesMISMainDataAssigneeeModel student = new AssigneeMWPACasesMISMainDataAssigneeeModel(
							rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
							rs.getString(11), rs.getString(12), rs.getString(13), rs.getString(14), rs.getString(15),
							rs.getString(16), rs.getString(17), rs.getString(18), rs.getString(19), rs.getString(20),
							rs.getString(21), rs.getString(22), rs.getString(23), rs.getString(24));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<MaindataMWPAModel> AssigneeMWPACasesMISMaindataMWPAfile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,Assigneeid,AssigneeName,TOT_clientId,PolicyStatus,SuspenseAmount,CustFullName,CustIndicator,DateOfDeath,RecvdDateDateFormat,DataEntryMWPA,MwpaName,TOT_clientId,prn,paymentStatusMWPA,CustFullName,Mode,PDOWNERSHIP,OWNERSHIP,STANDARDREMARK,FinalREMARK,HOLD,HOLDReason,ChannelDescription9,'' from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where  flag='MWPA' and convert(date,RecvdDateDateFormat,105) between '"
					+ startdate + "' and '" + enddate + "'";

		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<MaindataMWPAModel>>() {
			@Override
			public List<MaindataMWPAModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<MaindataMWPAModel> studentList = new ArrayList<MaindataMWPAModel>();
				while (rs.next()) {
					MaindataMWPAModel student = new MaindataMWPAModel(rs.getString(1), rs.getString(2), rs.getString(3),
							rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
							rs.getString(9), rs.getString(10), rs.getString(11), rs.getString(12), rs.getString(13),
							rs.getString(14), rs.getString(15), rs.getString(16), rs.getString(17), rs.getString(18),
							rs.getString(19), rs.getString(20), rs.getString(21), rs.getString(22), rs.getString(23),
							rs.getString(24), rs.getString(25));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeMWPACasesMISBOAssigneeModel> AssigneeMWPACasesMISBOAssigneefile(String startdate,
			String enddate, String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,Assigneeid,AssigneeName,ClientNumberAssigneeBO,PolicyStatus,SuspenseAmount,CustFullName,CustIndicator,DateOfDeath,RecvdDateDateFormat,status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where convert(date,RecvdDateDateFormat,105) between '"
					+ startdate + "' and '" + enddate + "'";
		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeMWPACasesMISBOAssigneeModel>>() {
			@Override
			public List<AssigneeMWPACasesMISBOAssigneeModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeMWPACasesMISBOAssigneeModel> studentList = new ArrayList<AssigneeMWPACasesMISBOAssigneeModel>();
				while (rs.next()) {
					AssigneeMWPACasesMISBOAssigneeModel student = new AssigneeMWPACasesMISBOAssigneeModel(
							rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
							rs.getString(6), rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10),
							rs.getString(11));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeMWPACasesMISBOMWModel> AssigneeMWPACasesMISBOMWfile(String startdate, String enddate,
			String vendname, String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

			query = "select Policyno,ProductCode,Statcode,CustIndicator,DeathDate,Srcebus,RecvdDateDateFormat from [payout].[dbo].[tbl_AssigneeMWPABASEFILE]  where convert(date,RecvdDateDateFormat,105) between '"
					+ startdate + "' and '" + enddate + "'";

		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeMWPACasesMISBOMWModel>>() {
			@Override
			public List<AssigneeMWPACasesMISBOMWModel> extractData(ResultSet rs)
					throws SQLException, DataAccessException {
				List<AssigneeMWPACasesMISBOMWModel> studentList = new ArrayList<AssigneeMWPACasesMISBOMWModel>();
				while (rs.next()) {
					AssigneeMWPACasesMISBOMWModel student = new AssigneeMWPACasesMISBOMWModel(rs.getString(1),
							rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6),
							rs.getString(7));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public List<AssigneeMWPAMisTableModel> AssigneeMWPAMisTablefile(String startdate, String enddate, String vendname,
			String splname) {

//		final String query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,Rec_Date,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//		
		String query;

		if (!vendname.isEmpty() && !splname.isEmpty()) {
			String[] vendorNames = vendname.split(",");
			String[] spoolNames = splname.split(",");

			StringBuilder vendorNameBuilder = new StringBuilder();
			for (String name : vendorNames) {
				vendorNameBuilder.append("'");
				vendorNameBuilder.append(name.trim());
				vendorNameBuilder.append("',");
			}
			String vendnameString = vendorNameBuilder.toString();
			vendnameString = vendnameString.substring(0, vendnameString.length() - 1);

			StringBuilder spoolNameBuilder = new StringBuilder();
			for (String name : spoolNames) {
				spoolNameBuilder.append("'");
				spoolNameBuilder.append(name.trim());
				spoolNameBuilder.append("',");
			}
			String splnameString = spoolNameBuilder.toString();
			splnameString = splnameString.substring(0, splnameString.length() - 1);

//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'  AND Vendor IN (" + vendnameString + ") AND spoolname IN ("
//					+ splnameString + ")";
//			
			query = "select Policyno,ClientNumberAssigneeBO,AssigneeName,DE_MWPA_Status from [payout].[dbo].[tbl_AssigneeMWPABASEFILE] where DE_MWPA_Status='Data Entry Pending'";

		} else {
//			query = "select PRN_NO,Client_no,Pymt_Type,Contract,Cont_Status,Pay_Type,Product_Code,Customer_Name,DESCR,VENDOR from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and EXCEPTION_NAME = 'EXCEPTION_45' and REQNNO is not null and convert(date,spooldate,105) between '"
//					+ startdate + "' and '" + enddate + "'";

//			query = "SELECT Checkingstatus, DataEntrystatus, COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus != 'No Action' and  Checkingstatus !='LA Checking Pending' GROUP BY Checkingstatus, DataEntrystatus";
			query = "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
					+ "WHERE Checkingstatus='Checking Pending' and DataEntrystatus='Data Entry Pending'\r\n"
					+ "union all\r\n" + "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
					+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment Creation Pending to Owner'\r\n"
					+ "Union all\r\n" + "SELECT COUNT(*)  FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
					+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment process to Owner'\r\n"
					+ "Union all\r\n"
					+ "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee & Owner both are same in Life Asia hence payment process to owner'\r\n"
					+ "Union all\r\n"
					+ "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner'\r\n"
					+ "Union all\r\n"
					+ "SELECT COUNT(*)  FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee has been detached hence payment process to owner'\r\n"
					+ "Union all\r\n"
					+ "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment process to assignee'\r\n"
					+ "union all\r\n"
					+ "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment Creation Pending to Assignee'\r\n"
					+ "union all\r\n"
					+ "SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Not Pertain to prodata' and DataEntrystatus='Assignee cases allocated in CAMS Team'\r\n"
					+ "\r\n" + "\r\n" + "\r\n" + "";

		}

		// System.out.println("query " + query);

		return jdbctemplate.query(query, new ResultSetExtractor<List<AssigneeMWPAMisTableModel>>() {
			@Override
			public List<AssigneeMWPAMisTableModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
				List<AssigneeMWPAMisTableModel> studentList = new ArrayList<AssigneeMWPAMisTableModel>();
				while (rs.next()) {
					AssigneeMWPAMisTableModel student = new AssigneeMWPAMisTableModel(rs.getString(1));
					studentList.add(student);
				}
				return studentList;
			}
		});

	}

	@Override
	public boolean setlUsername(String uname) {

		// System.out.println("username is....." + uname);

		jdbctemplate.update("update [payout].[dbo].[Bulk_Single_EXCP_Cases] set uploadId = ? where uploadId is null",
				uname);

		return true;
	}

	@Override
	public List<SpoolModel> spoolonedata() {

		List<SpoolModel> l = new ArrayList<>();
		l = jdbctemplate.query("SELECT DISTINCT spool FROM disbursalspoolcases", new showspool());
		return l;

	}

	private static class showspool implements RowMapper<SpoolModel> {

		@Override
		public SpoolModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			SpoolModel SpoolMo = new SpoolModel();
			SpoolMo.setSpool(rs.getString(1));

			return SpoolMo;
		}

	}

	@Override
	public List<VendorModel> vendoronedata() {

		List<VendorModel> p = new ArrayList<>();
		p = jdbctemplate.query("SELECT DISTINCT vendor FROM disbursalspoolcases", new showVendor());
		return p;
	}

	private static class showVendor implements RowMapper<VendorModel> {

		@Override
		public VendorModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			VendorModel VendorMo = new VendorModel();
			VendorMo.setVendor(rs.getString(1));

			return VendorMo;

		}

	}

//	@Override
//	public void exportfc24(String startdate, String enddate ,String vendname, String splname) {
//
//		int count = exceptionrepo.exportfc24() / 1800;
//
//		int rownum = 0;
//
//		for (int index = 0; index <= count; index++) {
//
//			int offset = index * 1800;
//			rownum = rownum + 1800;
//
//			List<UploadSingleExceptionBulkModel> payoutlist = exceptionrepo.export(startdate, enddate, vendname, splname, offset, rownum);
//
//			exceptioncontro(payoutlist, startdate, enddate, vendname, splname,index);
//
//		}
//
//	}

	public void exceptioncontro(List<UploadSingleExceptionBulkModel> transactionList, String startdate, String enddate,
			String splname, String vendname, int index) {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setBold(true);
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("PRN_NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("EXCEPTION_NAME");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("ACTION");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("REMARKS");
		headerCell4.setCellStyle(style);

//		List<UploadSingleExceptionBulkModel> transactionList = exceptionRepo.UploadSingleExceptionBulkfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell exceptionName = empDataRow.createCell(1);
			XSSFCell action = empDataRow.createCell(2);
			XSSFCell remarks = empDataRow.createCell(3);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			exceptionName.setCellValue(transactionList.get(row - 1).getExceptionName());
			action.setCellValue(transactionList.get(row - 1).getAction());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());

			prnNo.setCellStyle(style1);
			exceptionName.setCellStyle(style1);
			action.setCellStyle(style1);
			remarks.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/UploadSingleExceptionBulkFile" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			outputStream.flush();
			outputStream.close();

		}

		catch (Exception e) {

			e.printStackTrace();

		}

	}

	@Override
	public int exportfc24() {

		int rowcountfc24 = jdbctemplate.queryForObject(
				"select count (*) from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and  cordysExceptionStatus='CONFIRMATION' and Remark in ('process' , 'Reversal') and REQNNO is not null",
				Integer.class);

		return rowcountfc24;

	}

//	@Override
//	public List<UploadSingleExceptionBulkModel> export(String startdate, String enddate, String vendname,
//			String splname, int offset, int rownum) {
//		
//		 
//
//////	final String query = "select PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS='CONFIRMATION' and REQNNO is not null  and convert(date,Rec_Date,105) between '"+ startdate +"' and '" + enddate +"'";
//	
//	String query;
//	
//if (!vendname.isEmpty() && !splname.isEmpty()) {
//        String[] vendorNames = vendname.split(",");
//    String[] spoolNames = splname.split(",");
//
//        StringBuilder vendorNameBuilder = new StringBuilder();
//        for (String name : vendorNames) {
//            vendorNameBuilder.append("'");
//            vendorNameBuilder.append(name.trim());
//            vendorNameBuilder.append("',");
//        }
//        String vendnameString = vendorNameBuilder.toString();
//        vendnameString = vendnameString.substring(0, vendnameString.length() - 1);
//
//        StringBuilder spoolNameBuilder = new StringBuilder();
//        for (String name : spoolNames) {
//            spoolNameBuilder.append("'");
//            spoolNameBuilder.append(name.trim());
//            spoolNameBuilder.append("',");
//        }
//        String splnameString = spoolNameBuilder.toString();
//        splnameString = splnameString.substring(0, splnameString.length() - 1);
//    //query lihycha ahe 
//        query = "select  PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and  cordysExceptionStatus='CONFIRMATION' and Remark in ('process' , 'Reversal') and REQNNO is not null  and convert(date,spooldate,105) between '"+ startdate +"' and '" + enddate +"'  AND Vendor IN (" + vendnameString + ") AND spoolname IN (" + splnameString + ")";
//	}
//	else {
//		query = "select top PRN_NO,EXCEPTION_NAME,[Action],Remark  from [payout].[dbo].[Exception_Base_File]  where EXCEPTION_STATUS in  ('OK','CONFIRMATION_OK') and  cordysExceptionStatus='CONFIRMATION' and Remark in ('process' , 'Reversal') and REQNNO is not null  and convert(date,spooldate,105) between '"
//				+ startdate +"' and '" + enddate +"'";
//	}
//	//System.out.println("query " + query);
//
//			
//			return jdbctemplate.query(query, new ResultSetExtractor<List<UploadSingleExceptionBulkModel>>() {
//		@Override
//		public List<UploadSingleExceptionBulkModel> extractData(ResultSet rs) throws SQLException, DataAccessException {
//			List<UploadSingleExceptionBulkModel> studentList = new ArrayList<UploadSingleExceptionBulkModel>();
//			while (rs.next()) {
//				UploadSingleExceptionBulkModel student = new UploadSingleExceptionBulkModel(rs.getString(1), rs.getString(2),
//						rs.getString(3), rs.getString(4));
//				studentList.add(student);
//			}
//			return studentList;
//		}
//	});
//	}
//

	@Override
	public int exportcount() {
		int rowcountbulkfile = jdbctemplate.queryForObject(
				"SELECT COUNT(*) FROM (SELECT PRN_NO, EXCEPTION_NAME, [Action], Remark,ROW_NUMBER() OVER (ORDER BY PRN_NO) AS RowNum FROM [payout].[dbo].[Exception_Base_File] WHERE EXCEPTION_STATUS IN ('OK', 'CONFIRMATION_OK') AND cordysExceptionStatus = 'CONFIRMATION' AND Remark IN ('process', 'Reversal') AND REQNNO IS NOT NULL AND CONVERT(date, spooldate, 105) BETWEEN '2023-05-24' AND '2023-05-24') AS Sub WHERE RowNum BETWEEN '1' AND '1800'",
				Integer.class); // query takycha ahe

		return rowcountbulkfile;
	}





//	@Override
//	public void exportfc24(String startdate, String enddate, String vendname, String splname) {
//		// TODO Auto-generated method stub
//		
//	}

//	@Override
//	public List<UploadSingleExceptionBulkModel> export(String startdate, String enddate, String vendname,
//			String splname, int offset, int rownum) {
//		return null;
//	}

//	@Override
//	public List<UploadSingleExceptionBulkModel> UploadSingleExceptionBulkfile(String startdate, String enddate,
//			String vendname, String splname) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//	
//

}
