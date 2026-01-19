package com.prodata.Payoutprocess.Service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.model.ExportCncFile;
import com.prodata.Payoutprocess.repo.CncFileExportRepo;

@Service
public class CncFileExportServiceImpl implements CncFileExportService {

	@Autowired
	CncFileExportRepo cncexport;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public List<ExportCncFile> Companyinitiated() {
		return cncexport.Companyinitiated();
	}

	@Override
	public List<ExportCncFile> SUPW(String param) {
		return cncexport.SUPW(param);
	}

	@Override
	public List<ExportCncFile> TOF() {
		return cncexport.TOF();
	}

	@Override
	public List<ExportCncFile> FLCFI() {
		return cncexport.FLCFI();
	}

	@Override
	public List<ExportCncFile> NBR() {
		return cncexport.NBR();
	}

	@Override
	public List<ExportCncFile> GroupandI_Bank() {
		return cncexport.GroupandI_Bank();
	}

	@Override
	public List<ExportCncFile> Ex_Refund() {
		return cncexport.Ex_Refund();
	}
	

	@Override
	public List<ExRefundModel> exRefundfile(String startdate, String enddate) {
		return cncexport.exRefundfile(startdate, enddate);
	}

	
	@Override
	public List<ExRefundModel> exRefund() {
		return cncexport.exRefundfile();
	}

	
	@Override
	public List<ExRefundModel> exRefund4pm() {
		return cncexport.exRefund4pmfile();
	}


	@Override
	public List<ExRefundModel> exRefund6pm() {
		return cncexport.exRefund6pmfile();

	}

	@Override
	public List<ExRefundModel> exRefund8pm() {
		return cncexport.exRefund8pmfile();
	}

	
	
	
	@Override
	public List<ExportCncFile> Legal() {
		return cncexport.Legal();
	}

	@Override
	public List<ExportCncFile> Cheq_reprocessing_revalidation() {
		return cncexport.Cheq_reprocessing_revalidation();
	}

	@Override
	public List<ExportCncFile> Other(String param) {
		return cncexport.Other(param);
	}
	
	

	@Override
	public boolean executquery() {
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
//		jdbctemplate.update("insert into tbl_ExRefund (CallID,CustomerName,ContractNo,ProductCode,CallLogDate,CallDescription)\r\n"
//				+ "select CallID,[customer fullname],policyno,prodcode,recvddatedateformat, calldesc from cncfile c where c.subtype like '%Excess Refunds%'");
//		
		
		jdbctemplate.update("INSERT INTO tbl_ExRefund\r\n"
				+ "(ContractNo,PRN,CustomerName,GrossAmount,NetAmt,TDSAmt,ClientID,ReqnType,PaymentReason,DisbursalDate,DESCRSpool,Spooldate,SpoolFlag9AM)\r\n"
				+ "SELECT\r\n"
				+ "    d.CHDRNUM,d.REQNNO,d.Customer_Name,d.GROSS,d.NETAMT,d.TDSTOT,d.CLNTNUM,d.REQNTYPE,d.PYMTSURC,d.upl_date,d.DESCR,d.Spooldate,d.SpoolFlag9AM\r\n"
				+ "FROM tbl_disbursalspool9AM d\r\n"
				+ "WHERE d.PYMTSURC LIKE '%EX%'\r\n"
				+ "AND NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM tbl_ExRefund e\r\n"
				+ "    WHERE e.PRN = d.REQNNO\r\n"
				+ ")");
		
		jdbctemplate.update("INSERT INTO tbl_ExRefund\r\n"
				+ "(ContractNo,PRN,CustomerName,GrossAmount,NetAmt,TDSAmt,ClientID,ReqnType,PaymentReason,DisbursalDate,DESCRSpool,Spooldate,SpoolFlag4PM)\r\n"
				+ "SELECT\r\n"
				+ "     d.CHDRNUM,d.REQNNO,d.Customer_Name,d.GROSS,d.NETAMT,d.TDSTOT,d.CLNTNUM,d.REQNTYPE,d.PYMTSURC,d.upl_date,d.DESCR,d.Spooldate,d.SpoolFlag4PM\r\n"
				+ "FROM tbl_disbursalspool4PM d\r\n"
				+ "WHERE d.PYMTSURC LIKE '%EX%'\r\n"
				+ "AND NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM tbl_ExRefund e\r\n"
				+ "    WHERE e.PRN = d.REQNNO)");
		
		jdbctemplate.update("INSERT INTO tbl_ExRefund\r\n"
				+ "(ContractNo,PRN,CustomerName,GrossAmount,NetAmt,TDSAmt,ClientID,ReqnType,PaymentReason,DisbursalDate,DESCRSpool,Spooldate,SpoolFlag6PM)\r\n"
				+ "SELECT\r\n"
				+ "     d.CHDRNUM,d.REQNNO,d.Customer_Name,d.GROSS,d.NETAMT,d.TDSTOT,d.CLNTNUM,d.REQNTYPE,d.PYMTSURC,d.upl_date,d.DESCR,d.Spooldate,d.SpoolFlag6PM\r\n"
				+ "FROM tbl_disbursalspool6PM d\r\n"
				+ "WHERE d.PYMTSURC LIKE '%EX%'\r\n"
				+ "AND NOT EXISTS (\r\n"
				+ "    SELECT 1\r\n"
				+ "    FROM tbl_ExRefund e\r\n"
				+ "    WHERE e.PRN = d.REQNNO\r\n"
				+ ")");
		jdbctemplate.update("INSERT INTO tbl_ExRefund\r\n"
				+ "(ContractNo,PRN,CustomerName,GrossAmount,NetAmt,TDSAmt,ClientID,ReqnType,PaymentReason,DisbursalDate,DESCRSpool,Spooldate,SpoolFlag8PM)\r\n"
				+ "SELECT\r\n"
				+ "    d.CHDRNUM,d.REQNNO,d.Customer_Name,d.GROSS,d.NETAMT,d.TDSTOT,d.CLNTNUM,d.REQNTYPE,d.PYMTSURC,d.upl_date,d.DESCR,d.Spooldate,d.SpoolFlag8PM\r\n"
				+ "FROM tbl_disbursalspool8PM d WHERE d.PYMTSURC LIKE '%EX%'\r\n"
				+ "AND NOT EXISTS (SELECT 1 FROM tbl_ExRefund e WHERE e.PRN = d.REQNNO);");	
		
		jdbctemplate.update("UPDATE tbl_ExRefund SET upl_date = CAST(GETDATE() AS DATE) WHERE upl_date IS NULL");
		
		jdbctemplate.update("UPDATE e\r\n"
				+ "SET CallID = TRY_CAST(\r\n"
				+ "    (\r\n"
				+ "        SELECT '' + SUBSTRING(s.txt, v.number, 1)\r\n"
				+ "        FROM master..spt_values v\r\n"
				+ "        CROSS APPLY (VALUES (\r\n"
				+ "            SUBSTRING(\r\n"
				+ "                e.DESCRSpool,\r\n"
				+ "                PATINDEX('%CALL ID%', e.DESCRSpool) + LEN('CALL ID'),\r\n"
				+ "                LEN(e.DESCRSpool)\r\n"
				+ "            )\r\n"
				+ "        )) s(txt)\r\n"
				+ "        WHERE v.type = 'P'\r\n"
				+ "        AND v.number BETWEEN 1 AND LEN(s.txt)\r\n"
				+ "        AND SUBSTRING(s.txt, v.number, 1) LIKE '[0-9]'\r\n"
				+ "        FOR XML PATH(''), TYPE\r\n"
				+ "    ).value('.', 'varchar(50)')\r\n"
				+ "AS BIGINT)\r\n"
				+ "FROM tbl_ExRefund e\r\n"
				+ "WHERE e.DESCRSpool LIKE '%CALL ID%'");
		
		
		
		jdbctemplate.update("update a set a.CustomerName=b.[customer fullname],a.ProductCode=b.prodcode,a.CallLogDate=b.recvddatedateformat,a.CallDescription=b.calldesc from tbl_ExRefund a, cncfile b where a.CallID=b.callid and b.subtype like '%Excess Refund%'");
		

//		jdbctemplate.update("INSERT INTO tbl_ExRefund\r\n"
//				+ "(CallID, CustomerName, ContractNo, ProductCode, CallLogDate, CallDescription)\r\n"
//				+ "SELECT \r\n"
//				+ "    c.CallID,\r\n"
//				+ "    c.[customer fullname],\r\n"
//				+ "    c.policyno,\r\n"
//				+ "    c.prodcode,\r\n"
//				+ "    c.recvddatedateformat,\r\n"
//				+ "    c.calldesc\r\n"
//				+ "FROM cncfile c\r\n"
//				+ "WHERE c.subtype LIKE '%Excess Refunds%'\r\n"
//				+ "AND NOT EXISTS (\r\n"
//				+ "    SELECT 1\r\n"
//				+ "    FROM tbl_ExRefund t\r\n"
//				+ "    WHERE t.CallID = c.CallID\r\n"
//				+ ");\r\n"
//				+ "");

//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool b where a.ContractNo=b.CHDRNUM");
//
//	
//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool9AM b where a.ContractNo=b.CHDRNUM");
//		
//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool4PM b where a.ContractNo=b.CHDRNUM");
//		
//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool6PM b where a.ContractNo=b.CHDRNUM");
//		
//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool8PM b where a.ContractNo=b.CHDRNUM");
//		
		
		//		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
//				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.upl_date  from tbl_ExRefund a,tbl_disbursalspool6PM b where a.ContractNo=b.CHDRNUM");
		
		jdbctemplate.update("UPDATE e\r\n"
				+ "SET amt2 = \r\n"
				+ "    COALESCE(\r\n"
				+ "        TRY_CAST(c1.NumberString AS DECIMAL(18,2)),\r\n"
				+ "        TRY_CAST(c2.NumberString AS DECIMAL(18,2)),\r\n"
				+ "        TRY_CAST(c3.NumberString AS DECIMAL(18,2)),\r\n"
				+ "        TRY_CAST(c4.NumberString AS DECIMAL(18,2))\r\n"
				+ "    )\r\n"
				+ "FROM tbl_ExRefund e\r\n"
				+ "\r\n"
				+ "CROSS APPLY (\r\n"
				+ "    SELECT (\r\n"
				+ "        SELECT SUBSTRING(e.CallDescription, n.Number, 1)\r\n"
				+ "        FROM master..spt_values n\r\n"
				+ "        WHERE n.type='P'\r\n"
				+ "          AND n.Number BETWEEN PATINDEX('%[Rr][Ss]%', e.CallDescription) AND LEN(e.CallDescription)\r\n"
				+ "          AND (\r\n"
				+ "                SUBSTRING(e.CallDescription, n.Number, 1) BETWEEN '0' AND '9'\r\n"
				+ "                OR (\r\n"
				+ "                    SUBSTRING(e.CallDescription, n.Number, 1) = '.'\r\n"
				+ "                    AND n.Number > 1\r\n"
				+ "                    AND SUBSTRING(e.CallDescription, n.Number-1,1) BETWEEN '0' AND '9'\r\n"
				+ "                    AND n.Number < LEN(e.CallDescription)\r\n"
				+ "                    AND SUBSTRING(e.CallDescription, n.Number+1,1) BETWEEN '0' AND '9'\r\n"
				+ "                )\r\n"
				+ "              )\r\n"
				+ "        ORDER BY n.Number\r\n"
				+ "        FOR XML PATH(''), TYPE\r\n"
				+ "    ).value('.', 'NVARCHAR(MAX)')\r\n"
				+ ") c1(NumberString)\r\n"
				+ "\r\n"
				+ "CROSS APPLY (\r\n"
				+ "    SELECT (\r\n"
				+ "        SELECT SUBSTRING(LOWER(e.CallDescription), n.Number, 1)\r\n"
				+ "        FROM master..spt_values n\r\n"
				+ "        WHERE n.type='P'\r\n"
				+ "          AND n.Number BETWEEN PATINDEX('%payout%', LOWER(e.CallDescription)) AND LEN(e.CallDescription)\r\n"
				+ "          AND (\r\n"
				+ "                SUBSTRING(LOWER(e.CallDescription), n.Number, 1) BETWEEN '0' AND '9'\r\n"
				+ "                OR (\r\n"
				+ "                    SUBSTRING(LOWER(e.CallDescription), n.Number, 1) = '.'\r\n"
				+ "                    AND n.Number > 1\r\n"
				+ "                    AND SUBSTRING(LOWER(e.CallDescription), n.Number-1,1) BETWEEN '0' AND '9'\r\n"
				+ "                    AND n.Number < LEN(e.CallDescription)\r\n"
				+ "                    AND SUBSTRING(LOWER(e.CallDescription), n.Number+1,1) BETWEEN '0' AND '9'\r\n"
				+ "                )\r\n"
				+ "              )\r\n"
				+ "        ORDER BY n.Number\r\n"
				+ "        FOR XML PATH(''), TYPE\r\n"
				+ "    ).value('.', 'NVARCHAR(MAX)')\r\n"
				+ ") c2(NumberString)\r\n"
				+ "\r\n"
				+ "CROSS APPLY (\r\n"
				+ "    SELECT (\r\n"
				+ "        SELECT SUBSTRING(LOWER(e.CallDescription), n.Number, 1)\r\n"
				+ "        FROM master..spt_values n\r\n"
				+ "        WHERE n.type='P'\r\n"
				+ "          AND n.Number BETWEEN \r\n"
				+ "                CASE \r\n"
				+ "                  WHEN PATINDEX('%for an amount%', LOWER(e.CallDescription))>0 THEN PATINDEX('%for an amount%', LOWER(e.CallDescription)) + LEN('for an amount')\r\n"
				+ "                  WHEN PATINDEX('%amount of%', LOWER(e.CallDescription))>0 THEN PATINDEX('%amount of%', LOWER(e.CallDescription)) + LEN('amount of')\r\n"
				+ "                  WHEN PATINDEX('%amount%', LOWER(e.CallDescription))>0 THEN PATINDEX('%amount%', LOWER(e.CallDescription)) + LEN('amount')\r\n"
				+ "                  ELSE 0\r\n"
				+ "                END\r\n"
				+ "                AND LEN(e.CallDescription)\r\n"
				+ "          AND (\r\n"
				+ "                SUBSTRING(LOWER(e.CallDescription), n.Number, 1) BETWEEN '0' AND '9'\r\n"
				+ "                OR (\r\n"
				+ "                    SUBSTRING(LOWER(e.CallDescription), n.Number, 1) = '.'\r\n"
				+ "                    AND n.Number > 1\r\n"
				+ "                    AND SUBSTRING(LOWER(e.CallDescription), n.Number-1,1) BETWEEN '0' AND '9'\r\n"
				+ "                    AND n.Number < LEN(e.CallDescription)\r\n"
				+ "                    AND SUBSTRING(LOWER(e.CallDescription), n.Number+1,1) BETWEEN '0' AND '9'\r\n"
				+ "                )\r\n"
				+ "              )\r\n"
				+ "        ORDER BY n.Number\r\n"
				+ "        FOR XML PATH(''), TYPE\r\n"
				+ "    ).value('.', 'NVARCHAR(MAX)')\r\n"
				+ ") c3(NumberString)\r\n"
				+ "\r\n"
				+ "CROSS APPLY (\r\n"
				+ "    SELECT (\r\n"
				+ "        SELECT SUBSTRING(e.CallDescription, n.Number, 1)\r\n"
				+ "        FROM master..spt_values n\r\n"
				+ "        WHERE n.type='P'\r\n"
				+ "          AND n.Number BETWEEN PATINDEX('%[0-9]%/-%', e.CallDescription) AND LEN(e.CallDescription)\r\n"
				+ "          AND SUBSTRING(e.CallDescription, n.Number, 1) BETWEEN '0' AND '9'\r\n"
				+ "        ORDER BY n.Number\r\n"
				+ "        FOR XML PATH(''), TYPE\r\n"
				+ "    ).value('.', 'NVARCHAR(MAX)')\r\n"
				+ ") c4(NumberString);\r\n"
				+ "");
		
//		jdbctemplate.update("UPDATE e\r\n"
//				+ "SET Amt2 = NULL\r\n"
//				+ "FROM tbl_ExRefund e\r\n"
//				+ "CROSS APPLY (\r\n"
//				+ "    SELECT \r\n"
//				+ "        CASE \r\n"
//				+ "            WHEN PATINDEX('%policy number%', LOWER(e.CallDescription)) > 0\r\n"
//				+ "            THEN (\r\n"
//				+ "                SELECT SUBSTRING(e.CallDescription, n.Number, 1)\r\n"
//				+ "                FROM master..spt_values n\r\n"
//				+ "                WHERE n.type = 'P'\r\n"
//				+ "                  AND n.Number BETWEEN \r\n"
//				+ "                        PATINDEX('%policy number%', LOWER(e.CallDescription)) \r\n"
//				+ "                        AND LEN(e.CallDescription)\r\n"
//				+ "                  AND SUBSTRING(e.CallDescription, n.Number, 1) BETWEEN '0' AND '9'\r\n"
//				+ "                ORDER BY n.Number\r\n"
//				+ "                FOR XML PATH(''), TYPE\r\n"
//				+ "            ).value('.', 'BIGINT')\r\n"
//				+ "        END AS PolicyNo\r\n"
//				+ ") p\r\n"
//				+ "WHERE e.Amt2 = p.PolicyNo");
//		

		
//		jdbctemplate.update("UPDATE e\r\n"
//				+ "SET Amt2 = NULL\r\n"
//				+ "FROM tbl_ExRefund e\r\n"
//				+ "CROSS APPLY (\r\n"
//				+ "    SELECT\r\n"
//				+ "        TRY_CAST(\r\n"
//				+ "            (\r\n"
//				+ "                SELECT SUBSTRING(e.CallDescription, n.Number, 1)\r\n"
//				+ "                FROM master..spt_values n\r\n"
//				+ "                WHERE n.type = 'P'\r\n"
//				+ "                  AND n.Number BETWEEN\r\n"
//				+ "                        PATINDEX('%call id%', LOWER(e.CallDescription))\r\n"
//				+ "                        AND LEN(e.CallDescription)\r\n"
//				+ "                  AND SUBSTRING(e.CallDescription, n.Number, 1) BETWEEN '0' AND '9'\r\n"
//				+ "                ORDER BY n.Number\r\n"
//				+ "                FOR XML PATH(''), TYPE\r\n"
//				+ "            ).value('.', 'VARCHAR(50)')\r\n"
//				+ "        AS BIGINT)\r\n"
//				+ "        AS CallIdNo\r\n"
//				+ ") c\r\n"
//				+ "WHERE TRY_CAST(e.Amt2 AS BIGINT) = c.CallIdNo;\r\n"
//				+ "");

		
		jdbctemplate.update("update tbl_ExRefund set Tag1='Contain Amount' where Amt2 is not null");
		
		jdbctemplate.update("update tbl_ExRefund set Tag1='Contain Amount' where Amt2 is  null");
        
		jdbctemplate.update("update tbl_ExRefund set Remarks='No Amount in Call Disc.' where Amt2 is null");
		jdbctemplate.update("update tbl_ExRefund set Flag='True',Remarks='Spool Amount Match with Call Disc.'  where Amt2=GrossAmount");
		jdbctemplate.update("update tbl_ExRefund  set Flag='False' ,Remarks='Spool Amount Not Match with Call Disc' where Amt2!=GrossAmount");
		jdbctemplate.update("update tbl_ExRefund  set Remarks='No Amt and No call log found in CNC' where Flag is null and CallDescription is null");
		jdbctemplate.update("UPDATE tbl_ExRefund SET todayflag = 'N' WHERE CAST(upl_date AS DATE) <> CAST(GETDATE() AS DATE)");
		jdbctemplate.update("");
		jdbctemplate.update("");
		jdbctemplate.update("");	
		jdbctemplate.update("");

		return false;
	}

	


}
