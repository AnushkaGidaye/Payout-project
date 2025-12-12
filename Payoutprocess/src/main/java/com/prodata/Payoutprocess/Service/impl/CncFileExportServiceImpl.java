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
		
		jdbctemplate.update("insert into tbl_ExRefund (CallID,CustomerName,ContractNo,ProductCode,CallLogDate,CallDescription)\r\n"
				+ "select CallID,[customer fullname],policyno,prodcode,recvddatedateformat, calldesc from cncfile c where c.subtype like '%Excess Refunds%'");
		

		jdbctemplate.update("update a set a.PRN=b.REQNNO,a.CustomerName=b.Customer_Name,a.GrossAmount=b.GROSS,a.NetAmt=b.NETAMT,a.TDSAmt=b.TDSTOT,a.ClientID=b.CLNTNUM,a.ReqnType=b.REQNTYPE,\r\n"
				+ "a.PaymentReason=b.PYMTSURC,a.DisbursalDate=b.Spooldate  from tbl_ExRefund a,tbl_disbursalspool b where a.ContractNo=b.CHDRNUM");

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
		
		
		
		jdbctemplate.update("update tbl_ExRefund set Tag1='Contain Amount' where Amt2 is not null");
		jdbctemplate.update("update tbl_ExRefund set Remarks='No Amount in Call Disc.' where Amt2 is null");
		jdbctemplate.update("update tbl_ExRefund set Flag='True',Remarks='Spool Amount Match with Call Disc.'  where Amt2=GrossAmount");
		jdbctemplate.update("update tbl_ExRefund  set Flag='False' ,Remarks='Spool Amount Not Match with Call Disc' where Amt2!=GrossAmount");
		jdbctemplate.update("");
		jdbctemplate.update("");

		return false;
	}

}
