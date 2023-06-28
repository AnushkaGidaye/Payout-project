package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOAssigneeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISBOMWModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISCncDataModel;
import com.prodata.Payoutprocess.model.AssigneeMWPACasesMISMainDataAssigneeeModel;
import com.prodata.Payoutprocess.model.AssigneeMWPAMisTableModel;
import com.prodata.Payoutprocess.model.MaindataMWPAModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class AssigneeMWPACasesMISExport implements ExcepExport {

	@Autowired
	ExceptionRepo exceptionRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,
			String splname, String vendname) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("CNC data");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		XSSFCell headerCell9 = rowHeader.createCell(8);
		XSSFCell headerCell10 = rowHeader.createCell(9);
		XSSFCell headerCell11 = rowHeader.createCell(10);
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);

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

		headerCell1.setCellValue("Callid");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("RecvdDateDateFormat");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Calltype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Callcategory");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policyno");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Owner");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Callsource");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Location1");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("State");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Calldesc");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Custid");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Applicationno");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Callstatus");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("PD OWNERSHIP");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("OWNERSHIP");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("STANDARD REMARK");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Final REMARK");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("HOLD");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("HOLD Reason");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Channel Description 9");
		headerCell21.setCellStyle(style);

		List<AssigneeMWPACasesMISCncDataModel> transactionList = exceptionRepo.AssigneeMWPACasesMISCncfile(startdate,
				enddate, splname, vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callId = empDataRow.createCell(0);
			XSSFCell recvDateDateFormat = empDataRow.createCell(1);
			XSSFCell callType = empDataRow.createCell(2);
			XSSFCell subType = empDataRow.createCell(3);
			XSSFCell callCategory = empDataRow.createCell(4);
			XSSFCell policyNo = empDataRow.createCell(5);
			XSSFCell owner = empDataRow.createCell(6);
			XSSFCell callSource = empDataRow.createCell(7);
			XSSFCell location1 = empDataRow.createCell(8);
			XSSFCell state = empDataRow.createCell(9);
			XSSFCell callDesc = empDataRow.createCell(10);
			XSSFCell custId = empDataRow.createCell(11);
			XSSFCell applicationNo = empDataRow.createCell(12);
			XSSFCell callStatus = empDataRow.createCell(13);
			XSSFCell pdOwnership = empDataRow.createCell(14);
			XSSFCell ownership = empDataRow.createCell(15);
			XSSFCell standardRemark = empDataRow.createCell(16);
			XSSFCell finalRemark = empDataRow.createCell(17);
			XSSFCell hold = empDataRow.createCell(18);
			XSSFCell holdReason = empDataRow.createCell(19);
			XSSFCell channelDescription9 = empDataRow.createCell(20);

			callId.setCellValue(transactionList.get(row - 1).getCallId());
			recvDateDateFormat.setCellValue(transactionList.get(row - 1).getRecvDateDateFormat());
			callType.setCellValue(transactionList.get(row - 1).getCallType());
			subType.setCellValue(transactionList.get(row - 1).getSubType());
			callCategory.setCellValue(transactionList.get(row - 1).getCallCategory());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			owner.setCellValue(transactionList.get(row - 1).getOwner());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			custId.setCellValue(transactionList.get(row - 1).getCustId());
			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
			callStatus.setCellValue(transactionList.get(row - 1).getCallStatus());
			pdOwnership.setCellValue(transactionList.get(row - 1).getPdOwnership());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			standardRemark.setCellValue(transactionList.get(row - 1).getStandardRemark());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			hold.setCellValue(transactionList.get(row - 1).getHold());
			holdReason.setCellValue(transactionList.get(row - 1).getHoldReason());
			channelDescription9.setCellValue(transactionList.get(row - 1).getChannelDescription9());

			callId.setCellStyle(style1);
			recvDateDateFormat.setCellStyle(style1);
			callType.setCellStyle(style1);
			subType.setCellStyle(style1);
			callCategory.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			owner.setCellStyle(style1);
			callSource.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			custId.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			callStatus.setCellStyle(style1);
			pdOwnership.setCellStyle(style1);
			ownership.setCellStyle(style1);
			standardRemark.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			hold.setCellStyle(style1);
			holdReason.setCellStyle(style1);
			channelDescription9.setCellStyle(style1);

		}

		
		
		
		
		String vol1=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "WHERE Checkingstatus='Checking Pending' and DataEntrystatus='Data Entry Pending' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class);
		
		String vol2=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment Creation Pending to Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		String vol3=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment process to Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol4=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "where Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee & Owner both are same in Life Asia hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol5=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "WHERE  Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol6=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
				+ "WHERE  Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee has been detached hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol7=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment process to assignee' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol8=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment Creation Pending to Assignee' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		String vol9=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Not Pertain to prodata' and DataEntrystatus='Assignee cases allocated in CAMS Team' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		
		
		String vol10=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Not Available' and DataEntrystatus='Data Entry Pending' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		String vol11=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Payment process to MWPA' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		String vol12=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Payment process to Owner-OCR Cases' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		String vol13=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 
		String vol14=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Data entry done in Favour of Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

		String vol15=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Not Pertain to prodata' and DataEntrystatus='MWPA cases allocated in CAMS Team'  and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'",String.class); 

//		String total1=jdbctemplate.queryForObject("SELECT SUM(counts) AS total_count\r\n"
//				+ "FROM (\r\n"
//				+ "    SELECT COUNT(*) AS counts\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Checking Pending' AND DataEntrystatus = 'Data Entry Pending'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment Creation Pending to Owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment process to Owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee & Owner both are same in Life Asia hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee has been detached hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment process to assignee'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment Creation Pending to Assignee'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Not Pertain to prodata' AND DataEntrystatus = 'Assignee cases allocated in CAMS Team'\r\n"
//				+ ") AS counts_table;\r\n"
//				+ "",String.class );
//		
		
		String total1=jdbctemplate.queryForObject("SELECT SUM(counts) AS total_count\r\n"
				+ "FROM (\r\n"
				+ "    SELECT COUNT(*) AS counts\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Checking Pending' AND DataEntrystatus = 'Data Entry Pending' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "' \r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment Creation Pending to Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment process to Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee & Owner both are same in Life Asia hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee has been detached hence payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment process to assignee' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment Creation Pending to Assignee' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
				+ "    WHERE Checkingstatus = 'Not Pertain to prodata' AND DataEntrystatus = 'Assignee cases allocated in CAMS Team' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ ") AS counts_table;\r\n"
				+ "",String.class );
		
	
		String total2=jdbctemplate.queryForObject("\r\n"
				+ "SELECT SUM(counts) AS total_count\r\n"
				+ "FROM (\r\n"
				+ "    SELECT COUNT(*) AS counts\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Not Available' AND DataEntryMWPA = 'Data Entry Pending' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "' \r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Payment process to MWPA' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Payment process to Owner-OCR Cases' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Data entry done in Favour of Owner' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT COUNT(*)\r\n"
				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
				+ "    WHERE CheckingStatusMWPA = 'Not Pertain to prodata' AND DataEntryMWPA = 'MWPA cases allocated in CAMS Team' and convert(date,RecvdDateDateFormat,105) between '" + startdate + "' and '" + enddate + "'\r\n"
				+ ") AS counts_table;\r\n"
				+ "", String.class);
		
		
		
		XSSFSheet sheet1 = workbook.createSheet("Table");
		XSSFRow rowHeader01 = sheet1.createRow(1);
		XSSFCell headerCell01 = rowHeader01.createCell(1);

		XSSFRow rowHeader7 = sheet1.createRow(2);
		XSSFCell headerCell93 = rowHeader7.createCell(1);
		XSSFCell headerCell94 = rowHeader7.createCell(2);
		XSSFCell headerCell95 = rowHeader7.createCell(3);

		XSSFRow rowHeader8 = sheet1.createRow(3);
		XSSFCell headerCell96 = rowHeader8.createCell(1);
		XSSFCell headerCell97 = rowHeader8.createCell(2);
		XSSFCell headerCellv1 = rowHeader8.createCell(3);

		
		XSSFRow rowHeader9 = sheet1.createRow(4);
		XSSFCell headerCell98 = rowHeader9.createCell(1);
		XSSFCell headerCell99 = rowHeader9.createCell(2);
		XSSFCell headerCellv2 = rowHeader9.createCell(3);


		XSSFRow rowHeader10 = sheet1.createRow(5);
		XSSFCell headerCell100 = rowHeader10.createCell(2);
		XSSFCell headerCellv3 = rowHeader10.createCell(3);


		XSSFRow rowHeader11 = sheet1.createRow(6);
		XSSFCell headerCell101 = rowHeader11.createCell(1);
		XSSFCell headerCell102 = rowHeader11.createCell(2);
		XSSFCell headerCellv4 = rowHeader11.createCell(3);


		XSSFRow rowHeader12 = sheet1.createRow(7);
		XSSFCell headerCell103 = rowHeader12.createCell(2);
		XSSFCell headerCellv5 = rowHeader12.createCell(3);


		XSSFRow rowHeader13 = sheet1.createRow(8);
		XSSFCell headerCell104 = rowHeader13.createCell(2);
		XSSFCell headerCellv6 = rowHeader13.createCell(3);


		XSSFRow rowHeader14 = sheet1.createRow(9);
		XSSFCell headerCell105 = rowHeader14.createCell(2);
		XSSFCell headerCellv7 = rowHeader14.createCell(3);


		XSSFRow rowHeader15 = sheet1.createRow(10);
		XSSFCell headerCell106 = rowHeader15.createCell(2);
		XSSFCell headerCellv8 = rowHeader15.createCell(3);


		XSSFRow rowHeader16 = sheet1.createRow(11);
		XSSFCell headerCell107 = rowHeader16.createCell(1);
		XSSFCell headerCell108 = rowHeader16.createCell(2);
		XSSFCell headerCellv9 = rowHeader16.createCell(3);


		XSSFRow rowHeader17 = sheet1.createRow(12);
		XSSFCell headerCell109 = rowHeader17.createCell(1);
		XSSFCell headerCelltotal1 = rowHeader17.createCell(3);


		XSSFRow rowHeader19 = sheet1.createRow(14);
		XSSFCell headerCell111 = rowHeader19.createCell(1);

		XSSFRow rowHeader20 = sheet1.createRow(15);
		XSSFCell headerCell112 = rowHeader20.createCell(1);
		XSSFCell headerCell113 = rowHeader20.createCell(2);
		XSSFCell headerCell114 = rowHeader20.createCell(3);

//		-------------------

		XSSFRow rowHeader21 = sheet1.createRow(16);
		XSSFCell headerCell115 = rowHeader21.createCell(1);
		XSSFCell headerCell116 = rowHeader21.createCell(2);
		XSSFCell headerCellv10 = rowHeader21.createCell(3);

		
		XSSFRow rowHeader22 = sheet1.createRow(17);
		XSSFCell headerCell117 = rowHeader22.createCell(1);
		XSSFCell headerCell118 = rowHeader22.createCell(2);
		XSSFCell headerCellv11 = rowHeader22.createCell(3);


		XSSFRow rowHeader23 = sheet1.createRow(18);
		XSSFCell headerCell119 = rowHeader23.createCell(2);
		XSSFCell headerCellv12 = rowHeader23.createCell(3);


		XSSFRow rowHeader24 = sheet1.createRow(19);
		XSSFCell headerCell120 = rowHeader24.createCell(2);
		XSSFCell headerCellv13 = rowHeader24.createCell(3);


		XSSFRow rowHeader25 = sheet1.createRow(20);
		XSSFCell headerCell121 = rowHeader25.createCell(2);
		XSSFCell headerCellv14 = rowHeader25.createCell(3);


//		XSSFRow rowHeader26 = sheet6.createRow(21);
//		XSSFCell headerCell122 = rowHeader26.createCell(1);
//		XSSFCell headerCell123 = rowHeader26.createCell(2);

		XSSFRow rowHeader26 = sheet1.createRow(21);
		XSSFCell headerCell124 = rowHeader26.createCell(1);
		XSSFCell headerCell125 = rowHeader26.createCell(2);
		XSSFCell headerCellv15 = rowHeader26.createCell(3);


		XSSFRow rowHeader27 = sheet1.createRow(22);
		XSSFCell headerCell126 = rowHeader27.createCell(1);
		XSSFCell headerCelltotal2 = rowHeader27.createCell(3);


		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

		DataFormat fmt6 = workbook.createDataFormat();
		CellStyle cellStyle31 = workbook.createCellStyle();
		cellStyle31.setDataFormat(fmt6.getFormat("@"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		style30.setDataFormat(fmt6.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:D2"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B13:C13"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B15:D15"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B23:C23"));

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B7:B11"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:B21"));

		headerCell01.setCellValue("Assignee cases received in Today CNC "+ startdate + " and " + enddate + "");
		headerCell01.setCellStyle(style30);

		headerCell93.setCellValue("Checking status");
		headerCell93.setCellStyle(style30);

		headerCell94.setCellValue("Data Entry status");
		headerCell94.setCellStyle(style30);

		headerCell95.setCellValue("Volume");
		headerCell95.setCellStyle(style30);

		headerCell96.setCellValue("Checking Pending");
		headerCell96.setCellStyle(style31);

		headerCell97.setCellValue("Data Entry Pending");
		headerCell97.setCellStyle(style31);

		headerCellv1.setCellValue(vol1);
		headerCellv1.setCellStyle(style31);
		
		headerCell98.setCellValue("Noc Letter Available");
		headerCell98.setCellStyle(style31);

		headerCell99.setCellValue("Payment Creation Pending to Owner");
		headerCell99.setCellStyle(style31);
		

		headerCellv2.setCellValue(vol2);
		headerCellv2.setCellStyle(style31);

		headerCell100.setCellValue("Payment process to Owner");
		headerCell100.setCellStyle(style31);
		

		headerCellv3.setCellValue(vol3);
		headerCellv3.setCellStyle(style31);

		headerCell101.setCellValue("Noc Letter Not Available");
		headerCell101.setCellStyle(style31);

		headerCell102.setCellValue("Assignee & Owner both are same in Life Asia hence payment process to owner");
		headerCell102.setCellStyle(style31);


		headerCellv4.setCellValue(vol4);
		headerCellv4.setCellStyle(style31);
		
		headerCell103.setCellValue("Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner");
		headerCell103.setCellStyle(style31);


		headerCellv5.setCellValue(vol5);
		headerCellv5.setCellStyle(style31);
		
		headerCell104.setCellValue("Assignee has been detached hence payment process to owner");
		headerCell104.setCellStyle(style31);
		

		headerCellv6.setCellValue(vol6);
		headerCellv6.setCellStyle(style31);

		headerCell105.setCellValue("Payment process to assignee");
		headerCell105.setCellStyle(style31);


		headerCellv7.setCellValue(vol7);
		headerCellv7.setCellStyle(style31);
		
		headerCell106.setCellValue("Payment Creation Pending to Assignee");
		headerCell106.setCellStyle(style31);
		

		headerCellv8.setCellValue(vol8);
		headerCellv8.setCellStyle(style31);

		headerCell107.setCellValue("Not Pertain to prodata");
		headerCell107.setCellStyle(style31);

		headerCell108.setCellValue("Assignee cases allocated in CAMS Team");
		headerCell108.setCellStyle(style31);


		headerCellv9.setCellValue(vol9);
		headerCellv9.setCellStyle(style31);
		
		headerCell109.setCellValue("Total");
		headerCell109.setCellStyle(style30);

		
		headerCelltotal1.setCellValue(total1);
		headerCelltotal1.setCellStyle(style30);
		
		
		headerCell111.setCellValue("MWPA cases received in Today CNC "+ startdate + " and " + enddate + "");
		headerCell111.setCellStyle(style30);

		headerCell112.setCellValue("Checking status");
		headerCell112.setCellStyle(style30);

		headerCell113.setCellValue("Data Entry status");
		headerCell113.setCellStyle(style30);

		headerCell114.setCellValue("Volume");
		headerCell114.setCellStyle(style30);

		headerCell115.setCellValue("MWPA Form Not Available");
		headerCell115.setCellStyle(style31);

		headerCell116.setCellValue("Data Entry Pending");
		headerCell116.setCellStyle(style31);
		
		headerCellv10.setCellValue(vol10);
		headerCellv10.setCellStyle(style31);
		

		headerCell117.setCellValue("MWPA Form Available");
		headerCell117.setCellStyle(style31);

		headerCell118.setCellValue("Payment process to MWPA");
		headerCell118.setCellStyle(style31);
		
		headerCellv11.setCellValue(vol11);
		headerCellv11.setCellStyle(style31);
		

		headerCell119.setCellValue("Payment process to Owner-OCR Cases");
		headerCell119.setCellStyle(style31);
		
		headerCellv12.setCellValue(vol12);
		headerCellv12.setCellStyle(style31);
		

		headerCell120.setCellValue("As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner");
		headerCell120.setCellStyle(style31);
		
		headerCellv13.setCellValue(vol13);
		headerCellv13.setCellStyle(style31);
		

		headerCell121.setCellValue("Data entry done in Favour of Owner");
		headerCell121.setCellStyle(style31);
		
		headerCellv14.setCellValue(vol14);
		headerCellv14.setCellStyle(style31);
		

		headerCell124.setCellValue("Not Pertain to prodata");
		headerCell124.setCellStyle(style31);

		headerCell125.setCellValue("MWPA cases allocated in CAMS Team");
		headerCell125.setCellStyle(style31);
		
		headerCellv15.setCellValue(vol15);
		headerCellv15.setCellStyle(style31);
		

		headerCell126.setCellValue("Total");
		headerCell126.setCellStyle(style30);
		
		headerCelltotal2.setCellValue(total2);
		headerCelltotal2.setCellStyle(style30);
	
		
		
		
		
		
		
		
		
		
		
		
		XSSFSheet sheet3 = workbook.createSheet("Main Data-Assigneee");
		XSSFRow rowHeader1 = sheet3.createRow(0);
		XSSFCell headerCell22 = rowHeader1.createCell(0);
		XSSFCell headerCell23 = rowHeader1.createCell(1);
		XSSFCell headerCell24 = rowHeader1.createCell(2);
		XSSFCell headerCell25 = rowHeader1.createCell(3);
		XSSFCell headerCell26 = rowHeader1.createCell(4);
		XSSFCell headerCell27 = rowHeader1.createCell(5);
		XSSFCell headerCell28 = rowHeader1.createCell(6);
		XSSFCell headerCell29 = rowHeader1.createCell(7);
		XSSFCell headerCell30 = rowHeader1.createCell(8);
		XSSFCell headerCell31 = rowHeader1.createCell(9);
		XSSFCell headerCell32 = rowHeader1.createCell(10);
		XSSFCell headerCell33 = rowHeader1.createCell(11);
		XSSFCell headerCell34 = rowHeader1.createCell(12);
		XSSFCell headerCell35 = rowHeader1.createCell(13);
		XSSFCell headerCell36 = rowHeader1.createCell(14);
		XSSFCell headerCell37 = rowHeader1.createCell(15);
		XSSFCell headerCell38 = rowHeader1.createCell(16);
		XSSFCell headerCell39 = rowHeader1.createCell(17);
		XSSFCell headerCell40 = rowHeader1.createCell(18);
		XSSFCell headerCell41 = rowHeader1.createCell(19);
		XSSFCell headerCell42 = rowHeader1.createCell(20);
		XSSFCell headerCell43 = rowHeader1.createCell(21);
		XSSFCell headerCell44 = rowHeader1.createCell(22);
		XSSFCell headerCell45 = rowHeader1.createCell(23);

		XSSFFont font2 = workbook.createFont();
		font2.setFontName("Calibri");
		font2.setFontHeightInPoints((short) 11);
		font2.setBold(true);

		XSSFFont font3 = workbook.createFont();
		font3.setFontName("Calibri");
		font3.setColor(IndexedColors.WHITE.getIndex());
		font3.setBold(true);
		font3.setFontHeightInPoints((short) 11);

		DataFormat fmt3 = workbook.createDataFormat();
		CellStyle cellStyle1 = workbook.createCellStyle();
		cellStyle1.setDataFormat(fmt3.getFormat("@"));

		XSSFCellStyle style2 = workbook.createCellStyle();
		style2.setFont(font3);
		style2.setDataFormat(fmt3.getFormat("@"));
		style2.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style2.setBorderTop(BorderStyle.THIN);
		style2.setBorderBottom(BorderStyle.THIN);
		style2.setBorderRight(BorderStyle.THIN);
		style2.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style3 = workbook.createCellStyle();
		style3.setFont(font2);
		style3.setDataFormat(fmt3.getFormat("@"));
		style3.setBorderTop(BorderStyle.THIN);
		style3.setBorderBottom(BorderStyle.THIN);
		style3.setBorderRight(BorderStyle.THIN);
		style3.setBorderLeft(BorderStyle.THIN);

		headerCell22.setCellValue("Contract No");
		headerCell22.setCellStyle(style2);

		headerCell23.setCellValue("Assignee Number");
		headerCell23.setCellStyle(style2);

		headerCell24.setCellValue("Assignee name");
		headerCell24.setCellStyle(style2);

		headerCell25.setCellValue("Client Number");
		headerCell25.setCellStyle(style2);

		headerCell26.setCellValue("Policy Status");
		headerCell26.setCellStyle(style2);

		headerCell27.setCellValue("Suspense amount");
		headerCell27.setCellStyle(style2);

		headerCell28.setCellValue("Cust Full Name");
		headerCell28.setCellStyle(style2);

		headerCell29.setCellValue("Cust indicator");
		headerCell29.setCellStyle(style2);

		headerCell30.setCellValue("Date of death");
		headerCell30.setCellStyle(style2);

		headerCell31.setCellValue("Date");
		headerCell31.setCellStyle(style2);

		headerCell32.setCellValue("Data Entry Status");
		headerCell32.setCellStyle(style2);

		headerCell33.setCellValue("Checking Status");
		headerCell33.setCellStyle(style2);

		headerCell34.setCellValue("PRN");
		headerCell34.setCellStyle(style2);

		headerCell35.setCellValue("Payment Status");
		headerCell35.setCellStyle(style2);

		headerCell36.setCellValue("Payment process name");
		headerCell36.setCellStyle(style2);

		headerCell37.setCellValue("Mode");
		headerCell37.setCellStyle(style2);

		headerCell38.setCellValue("PD OWNERSHIP");
		headerCell38.setCellStyle(style2);

		headerCell39.setCellValue("OWNERSHIP");
		headerCell39.setCellStyle(style2);

		headerCell40.setCellValue("STANDARD REMARK");
		headerCell40.setCellStyle(style2);

		headerCell41.setCellValue("Final REMARK");
		headerCell41.setCellStyle(style2);

		headerCell42.setCellValue("HOLD");
		headerCell42.setCellStyle(style2);

		headerCell43.setCellValue("HOLD Reason");
		headerCell43.setCellStyle(style2);

		headerCell44.setCellValue("Channel Description 9");
		headerCell44.setCellStyle(style2);

		headerCell45.setCellValue("Remarks");
		headerCell45.setCellStyle(style2);

		List<AssigneeMWPACasesMISMainDataAssigneeeModel> transactionList1 = exceptionRepo
				.AssigneeMWPACasesMISMainDataAssigneeefile(startdate, enddate, splname, vendname);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet3.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell assigneeNumber = empDataRow.createCell(1);
			XSSFCell assigneeName = empDataRow.createCell(2);
			XSSFCell clientNumber = empDataRow.createCell(3);
			XSSFCell policyStatus = empDataRow.createCell(4);
			XSSFCell suspenseAmount = empDataRow.createCell(5);
			XSSFCell custFullName = empDataRow.createCell(6);
			XSSFCell custIndicator = empDataRow.createCell(7);
			XSSFCell dateOfDeath = empDataRow.createCell(8);
			XSSFCell date = empDataRow.createCell(9);
			XSSFCell dataEntryStatus = empDataRow.createCell(10);
			XSSFCell checkingStatus = empDataRow.createCell(11);
			XSSFCell prn = empDataRow.createCell(12);
			XSSFCell paymentStatus = empDataRow.createCell(13);
			XSSFCell paymentProcessName = empDataRow.createCell(14);
			XSSFCell mode = empDataRow.createCell(15);
			XSSFCell pdOwnership = empDataRow.createCell(16);
			XSSFCell ownership = empDataRow.createCell(17);
			XSSFCell standardRemark = empDataRow.createCell(18);
			XSSFCell finalRemark = empDataRow.createCell(19);
			XSSFCell hold = empDataRow.createCell(20);
			XSSFCell holdReason = empDataRow.createCell(21);
			XSSFCell channelDescription9 = empDataRow.createCell(22);
			XSSFCell remarks = empDataRow.createCell(23);

			contractNo.setCellValue(transactionList1.get(row - 1).getContractNo());
			assigneeNumber.setCellValue(transactionList1.get(row - 1).getAssigneeNumber());
			assigneeName.setCellValue(transactionList1.get(row - 1).getAssigneeName());
			clientNumber.setCellValue(transactionList1.get(row - 1).getClientNumber());
			policyStatus.setCellValue(transactionList1.get(row - 1).getPolicyStatus());
			suspenseAmount.setCellValue(transactionList1.get(row - 1).getSuspenseAmount());
			custFullName.setCellValue(transactionList1.get(row - 1).getCustFullName());
			custIndicator.setCellValue(transactionList1.get(row - 1).getCustIndicator());
			dateOfDeath.setCellValue(transactionList1.get(row - 1).getDateOfDeath());
			date.setCellValue(transactionList1.get(row - 1).getDate());
			dataEntryStatus.setCellValue(transactionList1.get(row - 1).getDataEntryStatus());
			checkingStatus.setCellValue(transactionList1.get(row - 1).getCheckingStatus());
			prn.setCellValue(transactionList1.get(row - 1).getPrn());
			paymentStatus.setCellValue(transactionList1.get(row - 1).getPaymentStatus());
			paymentProcessName.setCellValue(transactionList1.get(row - 1).getPaymentProcessName());
			mode.setCellValue(transactionList1.get(row - 1).getMode());
			pdOwnership.setCellValue(transactionList1.get(row - 1).getPdOwnership());
			ownership.setCellValue(transactionList1.get(row - 1).getOwnership());
			standardRemark.setCellValue(transactionList1.get(row - 1).getStandardRemark());
			finalRemark.setCellValue(transactionList1.get(row - 1).getFinalRemark());
			hold.setCellValue(transactionList1.get(row - 1).getHold());
			holdReason.setCellValue(transactionList1.get(row - 1).getHoldReason());
			channelDescription9.setCellValue(transactionList1.get(row - 1).getChannelDescription9());
			remarks.setCellValue(transactionList1.get(row - 1).getRemarks());

			contractNo.setCellStyle(style3);
			assigneeNumber.setCellStyle(style3);
			assigneeName.setCellStyle(style3);
			clientNumber.setCellStyle(style3);
			policyStatus.setCellStyle(style3);
			suspenseAmount.setCellStyle(style3);
			custFullName.setCellStyle(style3);
			custIndicator.setCellStyle(style3);
			dateOfDeath.setCellStyle(style3);
			date.setCellStyle(style3);
			dataEntryStatus.setCellStyle(style3);
			checkingStatus.setCellStyle(style3);
			prn.setCellStyle(style3);
			paymentStatus.setCellStyle(style3);
			paymentProcessName.setCellStyle(style3);
			mode.setCellStyle(style3);
			pdOwnership.setCellStyle(style3);
			ownership.setCellStyle(style3);
			standardRemark.setCellStyle(style3);
			finalRemark.setCellStyle(style3);
			hold.setCellStyle(style3);
			holdReason.setCellStyle(style3);
			channelDescription9.setCellStyle(style3);
			remarks.setCellStyle(style3);

		}

		XSSFSheet sheet5 = workbook.createSheet("Main data MWPA");
		XSSFRow rowHeader2 = sheet5.createRow(0);

		XSSFCell headerCell46 = rowHeader2.createCell(0);
		XSSFCell headerCell47 = rowHeader2.createCell(1);
		XSSFCell headerCell48 = rowHeader2.createCell(2);
		XSSFCell headerCell49 = rowHeader2.createCell(3);
		XSSFCell headerCell50 = rowHeader2.createCell(4);
		XSSFCell headerCell51 = rowHeader2.createCell(5);
		XSSFCell headerCell52 = rowHeader2.createCell(6);
		XSSFCell headerCell53 = rowHeader2.createCell(7);
		XSSFCell headerCell54 = rowHeader2.createCell(8);
		XSSFCell headerCell55 = rowHeader2.createCell(9);
		XSSFCell headerCell56 = rowHeader2.createCell(10);
		XSSFCell headerCell57 = rowHeader2.createCell(11);
		XSSFCell headerCell58 = rowHeader2.createCell(12);
		XSSFCell headerCell59 = rowHeader2.createCell(13);
		XSSFCell headerCell60 = rowHeader2.createCell(14);
		XSSFCell headerCell61 = rowHeader2.createCell(15);
		XSSFCell headerCell62 = rowHeader2.createCell(16);
		XSSFCell headerCell63 = rowHeader2.createCell(17);
		XSSFCell headerCell64 = rowHeader2.createCell(18);
		XSSFCell headerCell65 = rowHeader2.createCell(19);
		XSSFCell headerCell66 = rowHeader2.createCell(20);
		XSSFCell headerCell67 = rowHeader2.createCell(21);
		XSSFCell headerCell68 = rowHeader2.createCell(22);
		XSSFCell headerCell69 = rowHeader2.createCell(23);
		XSSFCell headerCell70 = rowHeader2.createCell(24);

		XSSFFont font4 = workbook.createFont();
		font4.setFontName("Calibri");
		font4.setFontHeightInPoints((short) 11);
		font4.setBold(true);

		XSSFFont font5 = workbook.createFont();
		font5.setFontName("Calibri");
		font5.setColor(IndexedColors.WHITE.getIndex());
		font5.setBold(true);
		font5.setFontHeightInPoints((short) 11);

		DataFormat fmt4 = workbook.createDataFormat();
		CellStyle cellStyle2 = workbook.createCellStyle();
		cellStyle2.setDataFormat(fmt4.getFormat("@"));

		XSSFCellStyle style5 = workbook.createCellStyle();
		style5.setFont(font5);
		style5.setDataFormat(fmt4.getFormat("@"));
		style5.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style5.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style5.setBorderTop(BorderStyle.THIN);
		style5.setBorderBottom(BorderStyle.THIN);
		style5.setBorderRight(BorderStyle.THIN);
		style5.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style4 = workbook.createCellStyle();
		style4.setFont(font4);
		style4.setDataFormat(fmt4.getFormat("@"));
		style4.setBorderTop(BorderStyle.THIN);
		style4.setBorderBottom(BorderStyle.THIN);
		style4.setBorderRight(BorderStyle.THIN);
		style4.setBorderLeft(BorderStyle.THIN);

		headerCell46.setCellValue("Contract No");
		headerCell46.setCellStyle(style5);

		headerCell47.setCellValue("Assignee id");
		headerCell47.setCellStyle(style5);

		headerCell48.setCellValue("Assignee name");
		headerCell48.setCellStyle(style5);

		headerCell49.setCellValue("Client Number");
		headerCell49.setCellStyle(style5);

		headerCell50.setCellValue("Policy Status");
		headerCell50.setCellStyle(style5);

		headerCell51.setCellValue("Suspense amount");
		headerCell51.setCellStyle(style5);

		headerCell52.setCellValue("Cust Full Name");
		headerCell52.setCellStyle(style5);

		headerCell53.setCellValue("Cust indicator");
		headerCell53.setCellStyle(style5);

		headerCell54.setCellValue("Date of death");
		headerCell54.setCellStyle(style5);

		headerCell55.setCellValue("Date");
		headerCell55.setCellStyle(style5);

		headerCell56.setCellValue("Data Entry Status");
		headerCell56.setCellStyle(style5);

		headerCell57.setCellValue("MWPA Name");
		headerCell57.setCellStyle(style5);

		headerCell58.setCellValue("MWPA Client ID");
		headerCell58.setCellStyle(style5);

		headerCell59.setCellValue("PRN");
		headerCell59.setCellStyle(style5);

		headerCell60.setCellValue("Payment Status");
		headerCell60.setCellStyle(style5);

		headerCell61.setCellValue("Payment process name");
		headerCell61.setCellStyle(style5);

		headerCell62.setCellValue("Mode");
		headerCell62.setCellStyle(style5);

		headerCell63.setCellValue("PD OWNERSHIP");
		headerCell63.setCellStyle(style5);

		headerCell64.setCellValue("OWNERSHIP");
		headerCell64.setCellStyle(style5);

		headerCell65.setCellValue("STANDARD REMARK");
		headerCell65.setCellStyle(style5);

		headerCell66.setCellValue("Final REMARK");
		headerCell66.setCellStyle(style5);

		headerCell67.setCellValue("HOLD");
		headerCell67.setCellStyle(style5);

		headerCell68.setCellValue("HOLD Reason");
		headerCell68.setCellStyle(style5);

		headerCell69.setCellValue("Channel Description 9");
		headerCell69.setCellStyle(style5);

		headerCell70.setCellValue("Remarks");
		headerCell70.setCellStyle(style5);

		List<MaindataMWPAModel> transactionList2 = exceptionRepo.AssigneeMWPACasesMISMaindataMWPAfile(startdate,
				enddate, splname, vendname);
		for (int row = 1; row <= transactionList2.size(); row++) {
			XSSFRow empDataRow = sheet5.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell assigneeId = empDataRow.createCell(1);
			XSSFCell assigneeName = empDataRow.createCell(2);
			XSSFCell clientNumber = empDataRow.createCell(3);
			XSSFCell policyStatus = empDataRow.createCell(4);
			XSSFCell suspenseAmount = empDataRow.createCell(5);
			XSSFCell custFullName = empDataRow.createCell(6);
			XSSFCell custIndicator = empDataRow.createCell(7);
			XSSFCell dateOfDeath = empDataRow.createCell(8);
			XSSFCell date = empDataRow.createCell(9);
			XSSFCell dataEntryStatus = empDataRow.createCell(10);
			XSSFCell mwpaName = empDataRow.createCell(11);
			XSSFCell mwpaClientId = empDataRow.createCell(12);
			XSSFCell prn = empDataRow.createCell(13);
			XSSFCell paymentStatus = empDataRow.createCell(14);
			XSSFCell paymentProcessName = empDataRow.createCell(15);
			XSSFCell mode = empDataRow.createCell(16);
			XSSFCell pdOwnership = empDataRow.createCell(17);
			XSSFCell ownership = empDataRow.createCell(18);
			XSSFCell standardRemark = empDataRow.createCell(19);
			XSSFCell finalRemark = empDataRow.createCell(20);
			XSSFCell hold = empDataRow.createCell(21);
			XSSFCell holdReason = empDataRow.createCell(22);
			XSSFCell channelDescription9 = empDataRow.createCell(23);
			XSSFCell remarks = empDataRow.createCell(23);

			contractNo.setCellValue(transactionList2.get(row - 1).getContractNo());
			assigneeId.setCellValue(transactionList2.get(row - 1).getAssigneeId());
			assigneeName.setCellValue(transactionList2.get(row - 1).getAssigneeName());
			clientNumber.setCellValue(transactionList2.get(row - 1).getClientNumber());
			policyStatus.setCellValue(transactionList2.get(row - 1).getPolicyStatus());
			suspenseAmount.setCellValue(transactionList2.get(row - 1).getSuspenseAmount());
			custFullName.setCellValue(transactionList2.get(row - 1).getCustFullName());
			custIndicator.setCellValue(transactionList2.get(row - 1).getCustIndicator());
			dateOfDeath.setCellValue(transactionList2.get(row - 1).getDateOfDeath());
			date.setCellValue(transactionList2.get(row - 1).getDate());
			dataEntryStatus.setCellValue(transactionList2.get(row - 1).getDataEntryStatus());
			mwpaName.setCellValue(transactionList2.get(row - 1).getMwpaName());
			mwpaClientId.setCellValue(transactionList2.get(row - 1).getMwpaClientId());
			prn.setCellValue(transactionList2.get(row - 1).getPrn());
			paymentStatus.setCellValue(transactionList2.get(row - 1).getPaymentStatus());
			paymentProcessName.setCellValue(transactionList2.get(row - 1).getPaymentProcessName());
			mode.setCellValue(transactionList2.get(row - 1).getMode());
			pdOwnership.setCellValue(transactionList2.get(row - 1).getPdOwnership());
			ownership.setCellValue(transactionList2.get(row - 1).getOwnership());
			standardRemark.setCellValue(transactionList2.get(row - 1).getStandardRemark());
			finalRemark.setCellValue(transactionList2.get(row - 1).getFinalRemark());
			hold.setCellValue(transactionList2.get(row - 1).getHold());
			holdReason.setCellValue(transactionList2.get(row - 1).getHoldReason());
			channelDescription9.setCellValue(transactionList2.get(row - 1).getChannelDescription9());
			remarks.setCellValue(transactionList2.get(row - 1).getRemarks());

			contractNo.setCellStyle(style4);
			assigneeId.setCellStyle(style4);
			assigneeName.setCellStyle(style4);
			clientNumber.setCellStyle(style4);
			policyStatus.setCellStyle(style4);
			suspenseAmount.setCellStyle(style4);
			custFullName.setCellStyle(style4);
			custIndicator.setCellStyle(style4);
			dateOfDeath.setCellStyle(style4);
			date.setCellStyle(style4);
			dataEntryStatus.setCellStyle(style4);
			mwpaName.setCellStyle(style4);
			mwpaClientId.setCellStyle(style4);
			prn.setCellStyle(style4);
			paymentStatus.setCellStyle(style4);
			paymentProcessName.setCellStyle(style4);
			mode.setCellStyle(style4);
			pdOwnership.setCellStyle(style4);
			ownership.setCellStyle(style4);
			standardRemark.setCellStyle(style4);
			finalRemark.setCellStyle(style4);
			hold.setCellStyle(style4);
			holdReason.setCellStyle(style4);
			channelDescription9.setCellStyle(style4);
			remarks.setCellStyle(style4);

		}

		XSSFSheet sheet4 = workbook.createSheet("BO-Assignee");
		XSSFRow rowHeader3 = sheet4.createRow(0);
		XSSFCell headerCell71 = rowHeader3.createCell(0);
		XSSFCell headerCell72 = rowHeader3.createCell(1);
		XSSFCell headerCell73 = rowHeader3.createCell(2);
		XSSFCell headerCell74 = rowHeader3.createCell(3);
		XSSFCell headerCell75 = rowHeader3.createCell(4);
		XSSFCell headerCell76 = rowHeader3.createCell(5);
		XSSFCell headerCell77 = rowHeader3.createCell(6);
		XSSFCell headerCell78 = rowHeader3.createCell(7);
		XSSFCell headerCell79 = rowHeader3.createCell(8);
		XSSFCell headerCell80 = rowHeader3.createCell(9);
		XSSFCell headerCell81 = rowHeader3.createCell(10);

		XSSFFont font20 = workbook.createFont();
		font20.setFontName("Calibri");
		font20.setFontHeightInPoints((short) 11);
		font20.setBold(true);

		XSSFFont font21 = workbook.createFont();
		font21.setFontName("Calibri");
		font21.setColor(IndexedColors.WHITE.getIndex());
		font21.setBold(true);
		font21.setFontHeightInPoints((short) 11);

		DataFormat fmt21 = workbook.createDataFormat();
		CellStyle cellStyle21 = workbook.createCellStyle();
		cellStyle21.setDataFormat(fmt21.getFormat("@"));

		XSSFCellStyle style21 = workbook.createCellStyle();
		style21.setFont(font21);
		style21.setDataFormat(fmt21.getFormat("@"));
		style21.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style21.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style21.setBorderTop(BorderStyle.THIN);
		style21.setBorderBottom(BorderStyle.THIN);
		style21.setBorderRight(BorderStyle.THIN);
		style21.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style20 = workbook.createCellStyle();
		style20.setFont(font20);
		style20.setDataFormat(fmt2.getFormat("@"));
		style20.setBorderTop(BorderStyle.THIN);
		style20.setBorderBottom(BorderStyle.THIN);
		style20.setBorderRight(BorderStyle.THIN);
		style20.setBorderLeft(BorderStyle.THIN);

		headerCell71.setCellValue("Contract No");
		headerCell71.setCellStyle(style21);

		headerCell72.setCellValue("Assignee id");
		headerCell72.setCellStyle(style21);

		headerCell73.setCellValue("Assignee name");
		headerCell73.setCellStyle(style21);

		headerCell74.setCellValue("Client Number");
		headerCell74.setCellStyle(style21);

		headerCell75.setCellValue("Policy Status");
		headerCell75.setCellStyle(style21);

		headerCell76.setCellValue("Suspense amount");
		headerCell76.setCellStyle(style21);

		headerCell77.setCellValue("Cust Full Name");
		headerCell77.setCellStyle(style21);

		headerCell78.setCellValue("Cust indicator");
		headerCell78.setCellStyle(style21);

		headerCell79.setCellValue("Date of death");
		headerCell79.setCellStyle(style21);

		headerCell80.setCellValue("Date");
		headerCell80.setCellStyle(style21);

		headerCell81.setCellValue("Status");
		headerCell81.setCellStyle(style21);

		List<AssigneeMWPACasesMISBOAssigneeModel> transactionList5 = exceptionRepo
				.AssigneeMWPACasesMISBOAssigneefile(startdate, enddate, vendname, splname);
		for (int row = 1; row <= transactionList5.size(); row++) {
			XSSFRow empDataRow = sheet4.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell assigneeId = empDataRow.createCell(1);
			XSSFCell assigneeName = empDataRow.createCell(2);
			XSSFCell clientNumber = empDataRow.createCell(3);
			XSSFCell policyStatus = empDataRow.createCell(4);
			XSSFCell suspenseAmount = empDataRow.createCell(5);
			XSSFCell custFullName = empDataRow.createCell(6);
			XSSFCell custIndicator = empDataRow.createCell(7);
			XSSFCell dateOfDeath = empDataRow.createCell(8);
			XSSFCell date = empDataRow.createCell(9);
			XSSFCell status = empDataRow.createCell(10);

			contractNo.setCellValue(transactionList5.get(row - 1).getContractNo());
			assigneeId.setCellValue(transactionList5.get(row - 1).getAssigneeId());
			assigneeName.setCellValue(transactionList5.get(row - 1).getAssigneeName());
			clientNumber.setCellValue(transactionList5.get(row - 1).getClientNumber());
			policyStatus.setCellValue(transactionList5.get(row - 1).getPolicyStatus());
			suspenseAmount.setCellValue(transactionList5.get(row - 1).getSuspenseAmount());
			custFullName.setCellValue(transactionList5.get(row - 1).getCustFullName());
			custIndicator.setCellValue(transactionList5.get(row - 1).getCustIndicator());
			dateOfDeath.setCellValue(transactionList5.get(row - 1).getDateOfDeath());
			date.setCellValue(transactionList5.get(row - 1).getDate());
			status.setCellValue(transactionList5.get(row - 1).getStatus());

			contractNo.setCellStyle(style20);
			assigneeId.setCellStyle(style20);
			assigneeName.setCellStyle(style20);
			clientNumber.setCellStyle(style20);
			policyStatus.setCellStyle(style20);
			suspenseAmount.setCellStyle(style20);
			custFullName.setCellStyle(style20);
			custIndicator.setCellStyle(style20);
			dateOfDeath.setCellStyle(style20);
			date.setCellStyle(style20);
			status.setCellStyle(style20);

		}

		XSSFSheet sheet6 = workbook.createSheet("BO-MW");
		XSSFRow rowHeader6 = sheet6.createRow(0);
		XSSFCell headerCell82 = rowHeader6.createCell(0);
		XSSFCell headerCell83 = rowHeader6.createCell(1);
		XSSFCell headerCell84 = rowHeader6.createCell(2);
		XSSFCell headerCell85 = rowHeader6.createCell(3);
		XSSFCell headerCell86 = rowHeader6.createCell(4);
		XSSFCell headerCell87 = rowHeader6.createCell(5);
		XSSFCell headerCell88 = rowHeader6.createCell(6);

		XSSFFont font10 = workbook.createFont();
		font10.setFontName("Calibri");
		font10.setFontHeightInPoints((short) 11);
		font10.setBold(true);

		XSSFFont font11 = workbook.createFont();
		font11.setFontName("Calibri");
		font11.setColor(IndexedColors.WHITE.getIndex());
		font11.setBold(true);
		font11.setFontHeightInPoints((short) 11);

		DataFormat fmt5 = workbook.createDataFormat();
		CellStyle cellStyle11 = workbook.createCellStyle();
		cellStyle11.setDataFormat(fmt5.getFormat("@"));

		XSSFCellStyle style10 = workbook.createCellStyle();
		style10.setFont(font11);
		style10.setDataFormat(fmt2.getFormat("@"));
		style10.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style10.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style10.setBorderTop(BorderStyle.THIN);
		style10.setBorderBottom(BorderStyle.THIN);
		style10.setBorderRight(BorderStyle.THIN);
		style10.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style11 = workbook.createCellStyle();
		style11.setFont(font10);
		style11.setDataFormat(fmt2.getFormat("@"));
		style11.setBorderTop(BorderStyle.THIN);
		style11.setBorderBottom(BorderStyle.THIN);
		style11.setBorderRight(BorderStyle.THIN);
		style11.setBorderLeft(BorderStyle.THIN);

		headerCell82.setCellValue("Contract");
		headerCell82.setCellStyle(style10);

		headerCell83.setCellValue("ProductCode");
		headerCell83.setCellStyle(style10);

		headerCell84.setCellValue("Statcode");
		headerCell84.setCellStyle(style10);

		headerCell85.setCellValue("Cust Indicator");
		headerCell85.setCellStyle(style10);

		headerCell86.setCellValue("Death Date");
		headerCell86.setCellStyle(style10);

		headerCell87.setCellValue("Srcebus");
		headerCell87.setCellStyle(style10);

		headerCell88.setCellValue("Date");
		headerCell88.setCellStyle(style10);

		List<AssigneeMWPACasesMISBOMWModel> transactionList7 = exceptionRepo.AssigneeMWPACasesMISBOMWfile(startdate,
				enddate, vendname, splname);
		for (int row = 1; row <= transactionList7.size(); row++) {
			XSSFRow empDataRow = sheet6.createRow(row);

			XSSFCell contract = empDataRow.createCell(0);
			XSSFCell productCode = empDataRow.createCell(1);
			XSSFCell statcode = empDataRow.createCell(2);
			XSSFCell custIndicator = empDataRow.createCell(3);
			XSSFCell deathDate = empDataRow.createCell(4);
			XSSFCell srcebus = empDataRow.createCell(5);
			XSSFCell date = empDataRow.createCell(6);

			contract.setCellValue(transactionList7.get(row - 1).getContract());
			productCode.setCellValue(transactionList7.get(row - 1).getProductCode());
			statcode.setCellValue(transactionList7.get(row - 1).getStatcode());
			custIndicator.setCellValue(transactionList7.get(row - 1).getCustIndicator());
			deathDate.setCellValue(transactionList7.get(row - 1).getDeathDate());
			srcebus.setCellValue(transactionList7.get(row - 1).getSrcebus());
			date.setCellValue(transactionList7.get(row - 1).getDate());

			contract.setCellStyle(style11);
			productCode.setCellStyle(style11);
			statcode.setCellStyle(style11);
			custIndicator.setCellStyle(style11);
			deathDate.setCellStyle(style11);
			srcebus.setCellStyle(style11);
			date.setCellStyle(style11);

		}

		// ---------------------------table---------------------------
		
//	
//		String vol1=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "WHERE Checkingstatus='Checking Pending' and DataEntrystatus='Data Entry Pending'",String.class);
//		
//		String vol2=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment Creation Pending to Owner'",String.class); 
//
//		String vol3=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "WHERE Checkingstatus='Noc Letter Available' and DataEntrystatus='Payment process to Owner'",String.class); 
//
//		
//		String vol4=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "where Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee & Owner both are same in Life Asia hence payment process to owner'",String.class); 
//
//		
//		String vol5=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "WHERE  Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner'",String.class); 
//
//		
//		String vol6=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] \r\n"
//				+ "WHERE  Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Assignee has been detached hence payment process to owner'",String.class); 
//
//		
//		String vol7=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment process to assignee'",String.class); 
//
//		
//		String vol8=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Noc Letter Not Available' and DataEntrystatus='Payment Creation Pending to Assignee'",String.class); 
//
//		
//		String vol9=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Not Pertain to prodata' and DataEntrystatus='Assignee cases allocated in CAMS Team'",String.class); 
//
//		
//		
//		String vol10=jdbctemplate.queryForObject("SELECT COUNT(*) FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Not Available' and DataEntrystatus='Data Entry Pending'",String.class); 
//
//		String vol11=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Payment process to MWPA'",String.class); 
//
//		String vol12=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Payment process to Owner-OCR Cases'",String.class); 
//
//		String vol13=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner'",String.class); 
//		String vol14=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='MWPA Form Available' and DataEntrystatus='Data entry done in Favour of Owner'",String.class); 
//
//		String vol15=jdbctemplate.queryForObject("SELECT COUNT(*) AS volume FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE] WHERE Checkingstatus='Not Pertain to prodata' and DataEntrystatus='MWPA cases allocated in CAMS Team'",String.class); 
//
//		String total1=jdbctemplate.queryForObject("SELECT SUM(counts) AS total_count\r\n"
//				+ "FROM (\r\n"
//				+ "    SELECT COUNT(*) AS counts\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Checking Pending' AND DataEntrystatus = 'Data Entry Pending'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment Creation Pending to Owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Available' AND DataEntrystatus = 'Payment process to Owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee & Owner both are same in Life Asia hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Assignee has been detached hence payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment process to assignee'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Noc Letter Not Available' AND DataEntrystatus = 'Payment Creation Pending to Assignee'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM [payout].[dbo].[tbl_AssigneeMWPABASEFILE]\r\n"
//				+ "    WHERE Checkingstatus = 'Not Pertain to prodata' AND DataEntrystatus = 'Assignee cases allocated in CAMS Team'\r\n"
//				+ ") AS counts_table;\r\n"
//				+ "",String.class );
//		
//		String total2=jdbctemplate.queryForObject("\r\n"
//				+ "SELECT SUM(counts) AS total_count\r\n"
//				+ "FROM (\r\n"
//				+ "    SELECT COUNT(*) AS counts\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Not Available' AND DataEntryMWPA = 'Data Entry Pending'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Payment process to MWPA'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Payment process to Owner-OCR Cases'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'MWPA Form Available' AND DataEntryMWPA = 'Data entry done in Favour of Owner'\r\n"
//				+ "    UNION ALL\r\n"
//				+ "    SELECT COUNT(*)\r\n"
//				+ "    FROM tbl_AssigneeMWPABASEFILE\r\n"
//				+ "    WHERE CheckingStatusMWPA = 'Not Pertain to prodata' AND DataEntryMWPA = 'MWPA cases allocated in CAMS Team'\r\n"
//				+ ") AS counts_table;\r\n"
//				+ "", String.class);
//		
//		
//		
//		XSSFSheet sheet1 = workbook.createSheet("Table");
//		XSSFRow rowHeader01 = sheet1.createRow(1);
//		XSSFCell headerCell01 = rowHeader01.createCell(1);
//
//		XSSFRow rowHeader7 = sheet1.createRow(2);
//		XSSFCell headerCell93 = rowHeader7.createCell(1);
//		XSSFCell headerCell94 = rowHeader7.createCell(2);
//		XSSFCell headerCell95 = rowHeader7.createCell(3);
//
//		XSSFRow rowHeader8 = sheet1.createRow(3);
//		XSSFCell headerCell96 = rowHeader8.createCell(1);
//		XSSFCell headerCell97 = rowHeader8.createCell(2);
//		XSSFCell headerCellv1 = rowHeader8.createCell(3);
//
//		
//		XSSFRow rowHeader9 = sheet1.createRow(4);
//		XSSFCell headerCell98 = rowHeader9.createCell(1);
//		XSSFCell headerCell99 = rowHeader9.createCell(2);
//		XSSFCell headerCellv2 = rowHeader9.createCell(3);
//
//
//		XSSFRow rowHeader10 = sheet1.createRow(5);
//		XSSFCell headerCell100 = rowHeader10.createCell(2);
//		XSSFCell headerCellv3 = rowHeader10.createCell(3);
//
//
//		XSSFRow rowHeader11 = sheet1.createRow(6);
//		XSSFCell headerCell101 = rowHeader11.createCell(1);
//		XSSFCell headerCell102 = rowHeader11.createCell(2);
//		XSSFCell headerCellv4 = rowHeader11.createCell(3);
//
//
//		XSSFRow rowHeader12 = sheet1.createRow(7);
//		XSSFCell headerCell103 = rowHeader12.createCell(2);
//		XSSFCell headerCellv5 = rowHeader12.createCell(3);
//
//
//		XSSFRow rowHeader13 = sheet1.createRow(8);
//		XSSFCell headerCell104 = rowHeader13.createCell(2);
//		XSSFCell headerCellv6 = rowHeader13.createCell(3);
//
//
//		XSSFRow rowHeader14 = sheet1.createRow(9);
//		XSSFCell headerCell105 = rowHeader14.createCell(2);
//		XSSFCell headerCellv7 = rowHeader14.createCell(3);
//
//
//		XSSFRow rowHeader15 = sheet1.createRow(10);
//		XSSFCell headerCell106 = rowHeader15.createCell(2);
//		XSSFCell headerCellv8 = rowHeader15.createCell(3);
//
//
//		XSSFRow rowHeader16 = sheet1.createRow(11);
//		XSSFCell headerCell107 = rowHeader16.createCell(1);
//		XSSFCell headerCell108 = rowHeader16.createCell(2);
//		XSSFCell headerCellv9 = rowHeader16.createCell(3);
//
//
//		XSSFRow rowHeader17 = sheet1.createRow(12);
//		XSSFCell headerCell109 = rowHeader17.createCell(1);
//		XSSFCell headerCelltotal1 = rowHeader17.createCell(3);
//
//
//		XSSFRow rowHeader19 = sheet1.createRow(14);
//		XSSFCell headerCell111 = rowHeader19.createCell(1);
//
//		XSSFRow rowHeader20 = sheet1.createRow(15);
//		XSSFCell headerCell112 = rowHeader20.createCell(1);
//		XSSFCell headerCell113 = rowHeader20.createCell(2);
//		XSSFCell headerCell114 = rowHeader20.createCell(3);
//
////		-------------------
//
//		XSSFRow rowHeader21 = sheet1.createRow(16);
//		XSSFCell headerCell115 = rowHeader21.createCell(1);
//		XSSFCell headerCell116 = rowHeader21.createCell(2);
//		XSSFCell headerCellv10 = rowHeader21.createCell(3);
//
//		
//		XSSFRow rowHeader22 = sheet1.createRow(17);
//		XSSFCell headerCell117 = rowHeader22.createCell(1);
//		XSSFCell headerCell118 = rowHeader22.createCell(2);
//		XSSFCell headerCellv11 = rowHeader22.createCell(3);
//
//
//		XSSFRow rowHeader23 = sheet1.createRow(18);
//		XSSFCell headerCell119 = rowHeader23.createCell(2);
//		XSSFCell headerCellv12 = rowHeader23.createCell(3);
//
//
//		XSSFRow rowHeader24 = sheet1.createRow(19);
//		XSSFCell headerCell120 = rowHeader24.createCell(2);
//		XSSFCell headerCellv13 = rowHeader24.createCell(3);
//
//
//		XSSFRow rowHeader25 = sheet1.createRow(20);
//		XSSFCell headerCell121 = rowHeader25.createCell(2);
//		XSSFCell headerCellv14 = rowHeader25.createCell(3);
//
//
////		XSSFRow rowHeader26 = sheet6.createRow(21);
////		XSSFCell headerCell122 = rowHeader26.createCell(1);
////		XSSFCell headerCell123 = rowHeader26.createCell(2);
//
//		XSSFRow rowHeader26 = sheet1.createRow(21);
//		XSSFCell headerCell124 = rowHeader26.createCell(1);
//		XSSFCell headerCell125 = rowHeader26.createCell(2);
//		XSSFCell headerCellv15 = rowHeader26.createCell(3);
//
//
//		XSSFRow rowHeader27 = sheet1.createRow(22);
//		XSSFCell headerCell126 = rowHeader27.createCell(1);
//		XSSFCell headerCelltotal2 = rowHeader27.createCell(3);
//
//
//		XSSFFont font30 = workbook.createFont();
//		font30.setFontName("Calibri");
//		font30.setFontHeightInPoints((short) 11);
//		font30.setBold(true);
//
//		XSSFFont font31 = workbook.createFont();
//		font31.setFontName("Calibri");
//		font31.setColor(IndexedColors.WHITE.getIndex());
//		font31.setBold(true);
//		font31.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt6 = workbook.createDataFormat();
//		CellStyle cellStyle31 = workbook.createCellStyle();
//		cellStyle31.setDataFormat(fmt6.getFormat("@"));
//
//		XSSFCellStyle style30 = workbook.createCellStyle();
//		style30.setFont(font31);
//		style30.setDataFormat(fmt6.getFormat("@"));
//		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style30.setBorderTop(BorderStyle.THIN);
//		style30.setBorderBottom(BorderStyle.THIN);
//		style30.setBorderRight(BorderStyle.THIN);
//		style30.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:D2"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B13:C13"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B15:D15"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B23:C23"));
//
//		XSSFCellStyle style31 = workbook.createCellStyle();
//		style31.setFont(font30);
//		style31.setDataFormat(fmt6.getFormat("@"));
//		style31.setBorderTop(BorderStyle.THIN);
//		style31.setBorderBottom(BorderStyle.THIN);
//		style31.setBorderRight(BorderStyle.THIN);
//		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B7:B11"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:B21"));
//
//		headerCell01.setCellValue("Assignee cases received in Today CNC 21.03.2023 to 30.05.2023");
//		headerCell01.setCellStyle(style30);
//
//		headerCell93.setCellValue("Checking status");
//		headerCell93.setCellStyle(style30);
//
//		headerCell94.setCellValue("Data Entry status");
//		headerCell94.setCellStyle(style30);
//
//		headerCell95.setCellValue("Volume");
//		headerCell95.setCellStyle(style30);
//
//		headerCell96.setCellValue("Checking Pending");
//		headerCell96.setCellStyle(style31);
//
//		headerCell97.setCellValue("Data Entry Pending");
//		headerCell97.setCellStyle(style31);
//
//		headerCellv1.setCellValue(vol1);
//		headerCellv1.setCellStyle(style31);
//		
//		headerCell98.setCellValue("Noc Letter Available");
//		headerCell98.setCellStyle(style31);
//
//		headerCell99.setCellValue("Payment Creation Pending to Owner");
//		headerCell99.setCellStyle(style31);
//		
//
//		headerCellv2.setCellValue(vol2);
//		headerCellv2.setCellStyle(style31);
//
//		headerCell100.setCellValue("Payment process to Owner");
//		headerCell100.setCellStyle(style31);
//		
//
//		headerCellv3.setCellValue(vol3);
//		headerCellv3.setCellStyle(style31);
//
//		headerCell101.setCellValue("Noc Letter Not Available");
//		headerCell101.setCellStyle(style31);
//
//		headerCell102.setCellValue("Assignee & Owner both are same in Life Asia hence payment process to owner");
//		headerCell102.setCellStyle(style31);
//
//
//		headerCellv4.setCellValue(vol4);
//		headerCellv4.setCellStyle(style31);
//		
//		headerCell103.setCellValue("Assignee (ICICI PRUDENTIAL LIFE INSURANCE CO.LTD) hence payment process to owner");
//		headerCell103.setCellStyle(style31);
//
//
//		headerCellv5.setCellValue(vol5);
//		headerCellv5.setCellStyle(style31);
//		
//		headerCell104.setCellValue("Assignee has been detached hence payment process to owner");
//		headerCell104.setCellStyle(style31);
//		
//
//		headerCellv6.setCellValue(vol6);
//		headerCellv6.setCellStyle(style31);
//
//		headerCell105.setCellValue("Payment process to assignee");
//		headerCell105.setCellStyle(style31);
//
//
//		headerCellv7.setCellValue(vol7);
//		headerCellv7.setCellStyle(style31);
//		
//		headerCell106.setCellValue("Payment Creation Pending to Assignee");
//		headerCell106.setCellStyle(style31);
//		
//
//		headerCellv8.setCellValue(vol8);
//		headerCellv8.setCellStyle(style31);
//
//		headerCell107.setCellValue("Not Pertain to prodata");
//		headerCell107.setCellStyle(style31);
//
//		headerCell108.setCellValue("Assignee cases allocated in CAMS Team");
//		headerCell108.setCellStyle(style31);
//
//
//		headerCellv9.setCellValue(vol9);
//		headerCellv9.setCellStyle(style31);
//		
//		headerCell109.setCellValue("Total");
//		headerCell109.setCellStyle(style30);
//
//		
//		headerCelltotal1.setCellValue(total1);
//		headerCelltotal1.setCellStyle(style30);
//		
//		
//		headerCell111.setCellValue("MWPA cases received in Today CNC 21.03.2023 to 30.05.2023");
//		headerCell111.setCellStyle(style30);
//
//		headerCell112.setCellValue("Checking status");
//		headerCell112.setCellStyle(style30);
//
//		headerCell113.setCellValue("Data Entry status");
//		headerCell113.setCellStyle(style30);
//
//		headerCell114.setCellValue("Volume");
//		headerCell114.setCellStyle(style30);
//
//		headerCell115.setCellValue("MWPA Form Not Available");
//		headerCell115.setCellStyle(style31);
//
//		headerCell116.setCellValue("Data Entry Pending");
//		headerCell116.setCellStyle(style31);
//		
//		headerCellv10.setCellValue(vol10);
//		headerCellv10.setCellStyle(style31);
//		
//
//		headerCell117.setCellValue("MWPA Form Available");
//		headerCell117.setCellStyle(style31);
//
//		headerCell118.setCellValue("Payment process to MWPA");
//		headerCell118.setCellStyle(style31);
//		
//		headerCellv11.setCellValue(vol11);
//		headerCellv11.setCellStyle(style31);
//		
//
//		headerCell119.setCellValue("Payment process to Owner-OCR Cases");
//		headerCell119.setCellStyle(style31);
//		
//		headerCellv12.setCellValue(vol12);
//		headerCellv12.setCellStyle(style31);
//		
//
//		headerCell120.setCellValue("As per process DC/CN/NB/EX/FLCFI/WD cases only payment process to owner");
//		headerCell120.setCellStyle(style31);
//		
//		headerCellv13.setCellValue(vol13);
//		headerCellv13.setCellStyle(style31);
//		
//
//		headerCell121.setCellValue("Data entry done in Favour of Owner");
//		headerCell121.setCellStyle(style31);
//		
//		headerCellv14.setCellValue(vol14);
//		headerCellv14.setCellStyle(style31);
//		
//
//		headerCell124.setCellValue("Not Pertain to prodata");
//		headerCell124.setCellStyle(style31);
//
//		headerCell125.setCellValue("MWPA cases allocated in CAMS Team");
//		headerCell125.setCellStyle(style31);
//		
//		headerCellv15.setCellValue(vol15);
//		headerCellv15.setCellStyle(style31);
//		
//
//		headerCell126.setCellValue("Total");
//		headerCell126.setCellStyle(style30);
//		
//		headerCelltotal2.setCellValue(total2);
//		headerCelltotal2.setCellStyle(style30);
//		
		
		

//		List<AssigneeMWPAMisTableModel> transactionList8 = exceptionRepo.AssigneeMWPAMisTablefile(startdate, enddate,
//				vendname, splname);
//		
//		for (int row = 3; row <= transactionList8.size(); row++) {
//			XSSFRow empDataRow = sheet6.createRow(row);
//
//			XSSFCell volume = rowHeader8.createCell(3);
//
//			volume.setCellValue(transactionList8.get(row - 3).getVolume());
//
//      		volume.setCellStyle(style31);
//
//		}

		// ==============End==================

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/AssigneeMWPACasesMIS" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/AssigneeMWPACasesMIS" + today
					+ ".xlsx";
			File file = new File(fileName);
			System.out.println("file name is............. " + file);
			String filename = file.toString();
			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
