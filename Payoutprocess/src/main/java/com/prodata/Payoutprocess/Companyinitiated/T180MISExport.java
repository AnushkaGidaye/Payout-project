package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;

@Service
public class T180MISExport implements ExportProcessor {

	@Autowired
	BaseFileExportService companyinitiateexportservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
	

		String volTotA = jdbctemplate.queryForObject(
				"SELECT \r\n" + "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='OK TO PROCESS') +\r\n"
						+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='No Mandate')",
				String.class);

		String volOkToPro = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='OK TO PROCESS' and PAYOUT_DATE not like '%-12%' ", String.class);

		String volNoAcNoMan = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='No Mandate'", String.class);

		String volTotB = jdbctemplate.queryForObject("SELECT \r\n"
				+ "(SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Refer To IPRU') +\r\n"
				+ "(SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-Deatchment Done' and PAYOUT_DATE not like '%-12%') +\r\n"
				+ "(SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-EPM Request') +\r\n"
				+ "(SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Rectification Pending') +\r\n"
				+ "(select count(*) from BaseFileMISAllData where Final_Remark='Repat Confirmation Pending' and PAYOUT_DATE not like '%-12%') +\r\n"
				+ "(SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-Detachment Pending') +\r\n"
				+ "(select  count(*) from BaseFileMISAllData   where Final_Remark='One Rs Not Found') AS TotalCount;", String.class);

		String volIPPenCon = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='Refer To IPRU'", String.class);

		String volPDDetDone = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Discrepancy-Deatchment Done' and PAYOUT_DATE not like '%-12%'",
				String.class);

		String volPDDetNotDone = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='Discrepancy-EPM Request'", String.class);

		String volPDRecPen = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Rectification Pending'", String.class);

		String volPDConRep = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Repat Confirmation Pending' and PAYOUT_DATE not like '%-12%'",
				String.class);

		String volPDDetPen = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Discrepancy-Deatchment Pending'",
				String.class);

		String volPDOneRsNot = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='One Rs Not Found'", String.class);

		String volTotCheck = jdbctemplate.queryForObject("SELECT count(*) from BaseFileMISAllData", String.class);

		String ownDescIp = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Refer To IPRU' ORDER BY payout_date ASC;",
				String.class);

		String ownDescEPM = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Discrepancy-EPM Request' ORDER BY payout_date ASC;",
				String.class);

		String ownDescRecPen = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Rectification Pending' and PAYOUT_DATE not like '%-12%' ORDER BY payout_date ASC;",
				String.class);

		String ownDescPenRep = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Repat Confirmation Pending' ORDER BY payout_date ASC;",
				String.class);

		String ownDescDetPen = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Discrepancy-Deatchment Pending' ORDER BY payout_date ASC;",
				String.class);

		String T04TotalNoOfCases = jdbctemplate.queryForObject(
				"SELECT Count(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, maturitydate, 105) = CONVERT(DATE, GETDATE() + 3, 105)",
				String.class);
		
		String T04TotalOkCases = jdbctemplate.queryForObject(
				"SELECT Count(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, maturitydate, 105) = CONVERT(DATE, GETDATE() + 3, 105) and T04_Remarks in ('No Mandate Found','Ok To Process')",
				String.class);
		
		String T04TotalDisCases = jdbctemplate.queryForObject(
				"SELECT Count(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, maturitydate, 105) = CONVERT(DATE, GETDATE() + 3, 105) and T04_Remarks in ('Discrepacy')",
				String.class);
		 

//		String T04ForTheDay = jdbctemplate.queryForObject(
//				"SELECT Count(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, maturitydate, 105) = CONVERT(DATE, GETDATE() -1, 105)",
//				String.class);

		String T04ForTheDay = jdbctemplate.queryForObject(
				" SELECT Count(*) FROM tbl_payoutfileT04 WHERE CONVERT(DATE, maturitydate, 105) = '"+ startdate +"'",
				String.class);
		
		/*String T04ForTheDayOkCases = jdbctemplate.queryForObject(
				"select * from tbl_payoutfileT04 a , tbl_CoiniCpdEle b where a.contractno = b.CHDRNUM and a.maturitydate = b.updPayDate and CONVERT(DATE, maturitydate, 105) = CONVERT(DATE, GETDATE() -1, 105) and b.REMARK = 'ELELCTRONIC'",
				String.class);*/
		
		String T04ForTheDayOkCases = jdbctemplate.queryForObject(
				"select Count(*) from tbl_payoutfileT04 a , tbl_CoiniCpdEle b where a.contractno = b.CHDRNUM and a.maturitydate = b.updPayDate and CONVERT(DATE, maturitydate, 105) ='"+startdate+"' and b.T04_Remarks not in ('Discrepacy','Discrepancy') and b.PYMTSURC !='IA'",
				String.class);
		
		String T04ForTheDayDiscrepancyCases = jdbctemplate.queryForObject(
				"select Count(*) from tbl_payoutfileT04 a , tbl_CoiniCpdEle b where a.contractno = b.CHDRNUM and a.maturitydate = b.updPayDate and CONVERT(DATE, maturitydate, 105) ='"+startdate+"' and a.T04_Remarks in ('Discrepacy','Discrepancy') and b.PYMTSURC !='IA'",
				String.class);

		jdbctemplate.update("update b set b.basfileflag = 'Y'  from tbl_payoutfileT04 a , tbl_CoiniCpdEle b where a.contractno = b.CHDRNUM and a.maturitydate = b.updPayDate and CONVERT(DATE, maturitydate, 105) ='"+startdate+"' and b.PYMTSURC !='IA'");

		String nonbaseTotalCount = jdbctemplate.queryForObject(
				"select Count(*) from tbl_CoiniCpdEle where basfileflag is null and PYMTSURC !='IA' and CONVERT(DATE, updPayDate, 105) ='"+ startdate +"'",
				String.class);
		
		String nonbaseOkCount = jdbctemplate.queryForObject(
				"select Count(*) from tbl_CoiniCpdEle where basfileflag is null and PYMTSURC !='IA' and REMARK = 'ELELCTRONIC' and CONVERT(DATE, updPayDate, 105) ='"+ startdate +"'",
				String.class);

		String nonbaseDiscrepancyCount = jdbctemplate.queryForObject(
				"select Count(*) from tbl_CoiniCpdEle where basfileflag is null and PYMTSURC !='IA' and REMARK = 'CHEQUE' and CONVERT(DATE, updPayDate, 105) ='"+ startdate +"'",
				String.class);
		
		 int t04nocase =Integer.parseInt(T04ForTheDay);
		 int t04okcase =Integer.parseInt(T04ForTheDayOkCases);
		 int t04discase =Integer.parseInt(T04ForTheDayDiscrepancyCases);	
		 int T04ForTheDayPendingCasesInt = t04nocase - t04okcase - t04discase;
		 
		  String T04ForTheDayPendingCases = Integer.toString(T04ForTheDayPendingCasesInt);
	      
		     
//		String ownDescNotOne = jdbctemplate.queryForObject(
//				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'One Rs Not Found' ORDER BY payout_date ASC;",
//				String.class);
		String ownDescNotOne = "0";

		XSSFSheet sheet = workbook.createSheet("MIS Report");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);

		XSSFRow rowHeader1 = sheet.createRow(1);
		XSSFCell headerCell4 = rowHeader1.createCell(0);
		XSSFCell headerCellb1 = rowHeader1.createCell(1);
		XSSFCell headerCellv1 = rowHeader1.createCell(2); // Total (A)

		XSSFRow rowHeader2 = sheet.createRow(2); // OK TO PROCESS
		XSSFCell headerCell5 = rowHeader2.createCell(0);
		XSSFCell headerCellb2 = rowHeader2.createCell(1);
		XSSFCell headerCellv2 = rowHeader2.createCell(2);

		XSSFRow rowHeader3 = sheet.createRow(3); // No Action-No Mandate
		XSSFCell headerCell6 = rowHeader3.createCell(0);
		XSSFCell headerCellb3 = rowHeader3.createCell(1);
		XSSFCell headerCellv3 = rowHeader3.createCell(2);

		XSSFRow rowHeader4 = sheet.createRow(4); // Total (B)
		XSSFCell headerCell7 = rowHeader4.createCell(0);
		XSSFCell headerCellb4 = rowHeader4.createCell(1);
		XSSFCell headerCellv4 = rowHeader4.createCell(2);

		XSSFRow rowHeader5 = sheet.createRow(5); // IPRU
		XSSFCell headerCell8 = rowHeader5.createCell(0);
		XSSFCell headerCell9 = rowHeader5.createCell(1); // Pending from IPRU for Name mismatch Confirmation
		XSSFCell headerCellv5 = rowHeader5.createCell(2);
		XSSFCell headerCello1 = rowHeader5.createCell(3);

		XSSFRow rowHeader6 = sheet.createRow(6);
		XSSFCell headerCell10 = rowHeader6.createCell(0); // Prodata
		XSSFCell headerCell11 = rowHeader6.createCell(1); // Detachment Done
		XSSFCell headerCellv6 = rowHeader6.createCell(2);

		XSSFRow rowHeader7 = sheet.createRow(7);
		XSSFCell headerCell12 = rowHeader7.createCell(1); // Detachment Not Done Due to New EPM Request received
		XSSFCell headerCellv7 = rowHeader7.createCell(2);
		XSSFCell headerCello2 = rowHeader7.createCell(3);

		XSSFRow rowHeader8 = sheet.createRow(8);
		XSSFCell headerCell13 = rowHeader8.createCell(1); // Rectification Pending
		XSSFCell headerCellv8 = rowHeader8.createCell(2);
		XSSFCell headerCello3 = rowHeader8.createCell(3);

		XSSFRow rowHeader9 = sheet.createRow(9);
		XSSFCell headerCell14 = rowHeader9.createCell(1); // Confirmation pending from Repat Team
		XSSFCell headerCellv9 = rowHeader9.createCell(2);
		XSSFCell headerCello4 = rowHeader9.createCell(3);

		XSSFRow rowHeader10 = sheet.createRow(10);
		XSSFCell headerCell15 = rowHeader10.createCell(1); // Detachment Pending
		XSSFCell headerCellv10 = rowHeader10.createCell(2);
		XSSFCell headerCello5 = rowHeader10.createCell(3);

		XSSFRow rowHeader11 = sheet.createRow(11);
		XSSFCell headerCell16 = rowHeader11.createCell(1); // One Rs Not found
		XSSFCell headerCellv11 = rowHeader11.createCell(2);
		XSSFCell headerCello6 = rowHeader11.createCell(3);

		XSSFRow rowHeader12 = sheet.createRow(12);
		XSSFCell headerCell17 = rowHeader12.createCell(0);
		XSSFCell headerCellb5 = rowHeader12.createCell(1); // Total Checked cases (A+B)
		XSSFCell headerCellv12 = rowHeader12.createCell(2);
		XSSFCell headerCell18 = rowHeader12.createCell(3);

		XSSFRow rowHeader13 = sheet.createRow(13);
		
		XSSFRow rowHeader14 = sheet.createRow(14);
		
		XSSFCell headerCell19 = rowHeader14.createCell(0);
		XSSFCell headerCellb6 = rowHeader14.createCell(1); // T04
		XSSFCell headerCellv13 = rowHeader14.createCell(2);
		XSSFCell headerCell20 = rowHeader14.createCell(3);
		
		XSSFRow rowHeader15 = sheet.createRow(15);
 		XSSFCell headerCell21 = rowHeader15.createCell(0);
		XSSFCell headerCellb7 = rowHeader15.createCell(1); // T04
		XSSFCell headerCellv14 = rowHeader15.createCell(2);
		XSSFCell headerCell22 = rowHeader15.createCell(3);
		XSSFCell headerCell23 = rowHeader15.createCell(4);
		
		XSSFRow rowHeader16 = sheet.createRow(16);
 		XSSFCell headerCell24 = rowHeader16.createCell(0);
		XSSFCell headerCellb8 = rowHeader16.createCell(1); // T04
		XSSFCell headerCellv15 = rowHeader16.createCell(2);
		XSSFCell headerCell25 = rowHeader16.createCell(3);
		XSSFCell headerCell26 = rowHeader16.createCell(4);

		XSSFRow rowHeader17 = sheet.createRow(17);
 		XSSFCell headerCell27 = rowHeader17.createCell(0);
		XSSFCell headerCellb9 = rowHeader17.createCell(1); // T04
		XSSFCell headerCellv16 = rowHeader17.createCell(2);
		XSSFCell headerCell28 = rowHeader17.createCell(3);
		XSSFCell headerCell29 = rowHeader17.createCell(4);

		XSSFRow rowHeader18 = sheet.createRow(18);
 		XSSFCell headerCell30 = rowHeader18.createCell(0);
		XSSFCell headerCellb10 = rowHeader18.createCell(1); // T04
		XSSFCell headerCellv17 = rowHeader18.createCell(2);
		XSSFCell headerCell31 = rowHeader18.createCell(3);
		XSSFCell headerCell32 = rowHeader18.createCell(4);

	 	 

		XSSFRow rowHeader19 = sheet.createRow(19);
 		XSSFCell headerCell33 = rowHeader19.createCell(0);
		XSSFCell headerCellb11 = rowHeader19.createCell(1); // T04
		XSSFCell headerCellv18 = rowHeader19.createCell(2);
		XSSFCell headerCell34 = rowHeader19.createCell(3);
		XSSFCell headerCell35 = rowHeader19.createCell(4);
 

		XSSFRow rowHeader20 = sheet.createRow(20);
 		XSSFCell headerCell36 = rowHeader20.createCell(0);
		XSSFCell headerCellb12 = rowHeader20.createCell(1); // T04
		XSSFCell headerCellv19 = rowHeader20.createCell(2);
		XSSFCell headerCell37 = rowHeader20.createCell(3);
		XSSFCell headerCell38 = rowHeader20.createCell(4);
 
		XSSFRow rowHeader21 = sheet.createRow(21);
 
		XSSFRow rowHeader22 = sheet.createRow(22);
 		XSSFCell headerCell39 = rowHeader22.createCell(0);
		XSSFCell headerCellb13 = rowHeader22.createCell(1); // T180days

		XSSFRow rowHeader23 = sheet.createRow(23);
 		XSSFCell headerCell40 = rowHeader23.createCell(0);
		XSSFCell headerCellb14 = rowHeader23.createCell(1); // T180days
	
		XSSFRow rowHeader24 = sheet.createRow(24);
 		XSSFCell headerCell41 = rowHeader24.createCell(0);
		XSSFCell headerCellb15 = rowHeader24.createCell(1); // T180days
		
		XSSFRow rowHeader25 = sheet.createRow(25);
 		XSSFCell headerCell42 = rowHeader25.createCell(0);
		XSSFCell headerCellb16 = rowHeader25.createCell(1); // T180days
		
		XSSFRow rowHeader26 = sheet.createRow(26);
		
		XSSFRow rowHeader27 = sheet.createRow(27);
		XSSFCell headerCell43 = rowHeader27.createCell(0);
		XSSFCell headerCellb17 = rowHeader27.createCell(1); // T180days
		
		XSSFRow rowHeader28 = sheet.createRow(28);
		XSSFCell headerCell44 = rowHeader28.createCell(0);
		XSSFCell headerCellb18 = rowHeader28.createCell(1); // T180days
		
		XSSFRow rowHeader29 = sheet.createRow(29);
		XSSFCell headerCell45 = rowHeader29.createCell(0);
		XSSFCell headerCellb19 = rowHeader29.createCell(1); // T180days
		
		XSSFRow rowHeader30 = sheet.createRow(30);
		XSSFCell headerCell46 = rowHeader30.createCell(0);
		XSSFCell headerCellb20 = rowHeader30.createCell(1); // T180days
		
		
		XSSFRow rowHeader31 = sheet.createRow(31);
		XSSFCell headerCell47 = rowHeader31.createCell(0);
		XSSFCell headerCellb21 = rowHeader31.createCell(1); // T180days
		
		
		
		
		
//		XSSFRow rowHeader12 = sheet.createRow(12);
//		XSSFCell headerCell16 = rowHeader12.createCell(1);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.BLACK.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);
		sheet.addMergedRegion(CellRangeAddress.valueOf("A7:A10"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		style30.setDataFormat(fmt2.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
		sheet.addMergedRegion(CellRangeAddress.valueOf("A1:B1"));

		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font31);
		style33.setDataFormat(fmt2.getFormat("@"));
		style33.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

		XSSFCellStyle style34 = workbook.createCellStyle();
		style34.setFont(font31);
		style34.setDataFormat(fmt2.getFormat("@"));
		style34.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
		style34.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style34.setBorderTop(BorderStyle.THIN);
		style34.setBorderBottom(BorderStyle.THIN);
		style34.setBorderRight(BorderStyle.THIN);
		style34.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Break Up of Checked cases");
		headerCell1.setCellStyle(style30);

		headerCell2.setCellValue("Volume");
		headerCell2.setCellStyle(style30);

		headerCell3.setCellValue("Description");
		headerCell3.setCellStyle(style30);

		headerCell4.setCellValue("Total (A)");
		headerCell4.setCellStyle(style33);

		headerCellb1.setCellValue(" ");
		headerCellb1.setCellStyle(style33);

		headerCellv1.setCellValue(volTotA);
		headerCellv1.setCellStyle(style33);

		headerCell5.setCellValue("OK TO PROCESS");
		headerCell5.setCellStyle(style1);

		headerCellb2.setCellValue(" ");
		headerCellb2.setCellStyle(style1);

		headerCellv2.setCellValue(volOkToPro);
		headerCellv2.setCellStyle(style1);

		headerCell6.setCellValue("No Action-No Mandate");
		headerCell6.setCellStyle(style1);

		headerCellb3.setCellValue(" ");
		headerCellb3.setCellStyle(style1);

		headerCellv3.setCellValue(volNoAcNoMan);
		headerCellv3.setCellStyle(style1);

		headerCell7.setCellValue("Total (B)");
		headerCell7.setCellStyle(style33);

		headerCellb4.setCellValue(" ");
		headerCellb4.setCellStyle(style33);

		headerCellv4.setCellValue(volTotB);
		headerCellv4.setCellStyle(style33);

		headerCell8.setCellValue("IPRU");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Pending from IPRU for Name mismatch Confirmation ");
		headerCell9.setCellStyle(style1);

		headerCellv5.setCellValue(volIPPenCon);
		headerCellv5.setCellStyle(style1);

		headerCello1.setCellValue("(Due date is " + ownDescIp + " onwards)");
		headerCello1.setCellStyle(style1);

		headerCell10.setCellValue("Prodata");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Detachment Done");
		headerCell11.setCellStyle(style1);

		headerCellv6.setCellValue(volPDDetDone);
		headerCellv6.setCellStyle(style1);

		headerCell12.setCellValue("Detachment Not Done Due to New EPM Request received");
		headerCell12.setCellStyle(style1);

		headerCellv7.setCellValue(volPDDetNotDone);
		headerCellv7.setCellStyle(style1);

		headerCello2.setCellValue("(Due date is " + ownDescEPM + " onwards)");
		headerCello2.setCellStyle(style1);

		headerCell13.setCellValue("Rectification Pending");
		headerCell13.setCellStyle(style1);

		headerCellv8.setCellValue(volPDRecPen);
		headerCellv8.setCellStyle(style1);

		headerCello3.setCellValue("(Due date is " + ownDescRecPen + " onwards)");
		headerCello3.setCellStyle(style1);

		headerCell14.setCellValue("Confirmation pending from Repat Team");
		headerCell14.setCellStyle(style1);

		headerCellv9.setCellValue(volPDConRep);
		headerCellv9.setCellStyle(style1);

		headerCello4.setCellValue("(Due date is " + ownDescPenRep + " onwards)");
		headerCello4.setCellStyle(style1);

		headerCell15.setCellValue("Detachment Pending");
		headerCell15.setCellStyle(style1);

		headerCellv10.setCellValue(volPDDetPen);
		headerCellv10.setCellStyle(style1);

		headerCello5.setCellValue("(Due date is " + ownDescDetPen + " onwards)");
		headerCello5.setCellStyle(style1);

		headerCell16.setCellValue("One Rs Not Found");
		headerCell16.setCellStyle(style1);

		headerCellv11.setCellValue(volPDOneRsNot);
		headerCellv11.setCellStyle(style1);

		headerCello6.setCellValue("(Due date is " + ownDescNotOne + " onwards)");
		headerCello6.setCellStyle(style1);

		headerCell17.setCellValue("Total Checked cases (A+B)");
		headerCell17.setCellStyle(style34);

		headerCellb5.setCellValue(" ");
		headerCellb5.setCellStyle(style34);

		headerCellv12.setCellValue(volTotCheck);
		headerCellv12.setCellStyle(style34);

		headerCell18.setCellValue("");
		headerCell18.setCellStyle(style34);

//===================================================
//===================================================
	  
		headerCell19.setCellValue("");
		headerCell19.setCellStyle(style30);
		
		headerCellb6.setCellValue("T-4 ("+today+")");
		headerCellb6.setCellStyle(style30);

		headerCellv13.setCellValue("T-Day (19 Jun 2024)");
		headerCellv13.setCellStyle(style30);

		headerCell20.setCellValue("T-180");
		headerCell20.setCellStyle(style30);
 
 
 		
		headerCell21.setCellValue("Status");
		headerCell21.setCellStyle(style33);
		
		headerCellb7.setCellValue("Base File");
		headerCellb7.setCellStyle(style33);

		headerCellv14.setCellValue("Non-Base File");
		headerCellv14.setCellStyle(style33);

		headerCell22.setCellValue("Base File");
		headerCell22.setCellStyle(style33);
		
		headerCell23.setCellValue("Base File");
		headerCell23.setCellStyle(style33);
		
//==========
	
		headerCell24.setCellValue("No Of Cases");
		headerCell24.setCellStyle(style1);
		
		headerCellb8.setCellValue(T04ForTheDay);
		headerCellb8.setCellStyle(style1);

		headerCellv15.setCellValue(nonbaseTotalCount);
		headerCellv15.setCellStyle(style1);

		headerCell25.setCellValue(T04TotalNoOfCases);
		headerCell25.setCellStyle(style1);
		
		headerCell26.setCellValue("411757");
		headerCell26.setCellStyle(style1);
		
//==============
		headerCell27.setCellValue("OK to process");
		headerCell27.setCellStyle(style1);
		
		headerCellb9.setCellValue(T04ForTheDayOkCases);
		headerCellb9.setCellStyle(style1);

		headerCellv16.setCellValue(nonbaseOkCount);
		headerCellv16.setCellStyle(style1);

		headerCell28.setCellValue(T04TotalOkCases);
		headerCell28.setCellStyle(style1);
		
		headerCell29.setCellValue(volTotA);
		headerCell29.setCellStyle(style1);
		
		//================================
		
		headerCell30.setCellValue("Discrepancy");
		headerCell30.setCellStyle(style1);
		
		headerCellb10.setCellValue(T04ForTheDayDiscrepancyCases);
		headerCellb10.setCellStyle(style1);

		headerCellv17.setCellValue(nonbaseDiscrepancyCount);
		headerCellv17.setCellStyle(style1);

		headerCell31.setCellValue(T04TotalDisCases);
		headerCell31.setCellStyle(style1);
		
		headerCell32.setCellValue(volTotB);
		headerCell32.setCellStyle(style1);
		
		
		headerCell33.setCellValue("Pending");
		headerCell33.setCellStyle(style33);
		
		headerCellb11.setCellValue("**" + T04ForTheDayPendingCases);
		headerCellb11.setCellStyle(style33);

		headerCellv18.setCellValue("-");
		headerCellv18.setCellStyle(style33);

		headerCell34.setCellValue("-");
		headerCell34.setCellStyle(style33);
		
		headerCell35.setCellValue("1,00,912");
		headerCell35.setCellStyle(style33);
		
		headerCell36.setCellValue("**(Transaction not triggered)");
		headerCell36.setCellStyle(style1);
		
		headerCellb12.setCellValue(" ");
		headerCellb12.setCellStyle(style1);

		headerCellv19.setCellValue(" ");
		headerCellv19.setCellStyle(style1);

		headerCell37.setCellValue(" ");
		headerCell37.setCellStyle(style1);
		
		headerCell38.setCellValue(" ");
		headerCell38.setCellStyle(style1);
		
		//=================================================
		
		headerCell39.setCellValue("Analysis of Pending (T-180 days)");
		headerCell39.setCellStyle(style34);
		
		headerCellb13.setCellValue(" ");
		headerCellb13.setCellStyle(style34);
 
		
		
		headerCell40.setCellValue("Pending As on 18th June'24");
		headerCell40.setCellStyle(style1);
		
		headerCellb14.setCellValue("101674");
		headerCellb14.setCellStyle(style1);
 
		
		headerCell41.setCellValue("Check today 19th June'24");
		headerCell41.setCellStyle(style1);
		
		headerCellb15.setCellValue("101674");
		headerCellb15.setCellStyle(style1);
		
		headerCell42.setCellValue("Pending");
		headerCell42.setCellStyle(style33);
		
		headerCellb16.setCellValue(" 1,00,912");
		headerCellb16.setCellStyle(style33);
		
		
		headerCell43.setCellValue("Analysis of Pending (T-180 days)");
		headerCell43.setCellStyle(style34);
		
		headerCellb17.setCellValue("");
		headerCellb17.setCellStyle(style34);

		headerCell44.setCellValue("Final Summary");
		headerCell44.setCellStyle(style1);
		
		headerCellb18.setCellValue("Volume");
		headerCellb18.setCellStyle(style1);

		headerCell45.setCellValue("Total Cases");
		headerCell45.setCellStyle(style1);
		
		headerCellb19.setCellValue("411757");
		headerCellb18.setCellStyle(style1);

		headerCell46.setCellValue("Checked cases");
		headerCell46.setCellStyle(style1);
		
		headerCellb20.setCellValue("310845");
		headerCellb20.setCellStyle(style1);

		headerCell47.setCellValue("Pending (Due date is 05th Dec onwards)");
		headerCell47.setCellStyle(style33);
		
		headerCellb21.setCellValue("1,00,912");
		headerCellb21.setCellStyle(style33);		
		
		
		
		
//		headerCell20.setCellValue("");
//		headerCell20.setCellStyle(style30);

	 	
		
		// ==============End==================


		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Co-initiated T180 MIS Payoutfile_"
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Co-initiated T180 MIS Payoutfile_"
					+ today + ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
