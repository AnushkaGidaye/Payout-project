package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_SamplingFile;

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

		String volTotA = jdbctemplate.queryForObject(
				"SELECT \r\n" + "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='OK TO PROCESS') +\r\n"
						+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='No Mandate')",
				String.class);

		String volOkToPro = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='OK TO PROCESS'", String.class);

		String volNoAcNoMan = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='No Mandate'", String.class);

		String volTotB = jdbctemplate.queryForObject("SELECT \r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Refer To IPRU') +\r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-Detachment Done') +\r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-EPM Request') +\r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='DataEntryPool') +\r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Repat Confirmation Pending') +\r\n"
				+ "    (SELECT count(*) FROM BaseFileMISAllData WHERE Final_Remark='Discrepancy-Detachment Pending') +\r\n"
				+ "(select  count(*) from BaseFileMISAllData   where Final_Remark='One Rs Not Found') AS TotalCount;\r\n"

				+ "", String.class);

		String volIPPenCon = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='Refer To IPRU'", String.class);

		String volPDDetDone = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Discrepancy-Detachment Done'",
				String.class);

		String volPDDetNotDone = jdbctemplate.queryForObject(
				"select count(*) from BaseFileMISAllData   where Final_Remark='Discrepancy-EPM Request'", String.class);

		String volPDRecPen = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='DataEntryPool'", String.class);

		String volPDConRep = jdbctemplate.queryForObject(
				"select  count(*) from BaseFileMISAllData   where Final_Remark='Repat Confirmation Pending'",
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
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'DataEntryPool' ORDER BY payout_date ASC;",
				String.class);

		String ownDescPenRep = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Repat Confirmation Pending' ORDER BY payout_date ASC;",
				String.class);

		String ownDescDetPen = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'Discrepancy-Deatchment Pending' ORDER BY payout_date ASC;",
				String.class);

		String ownDescNotOne = jdbctemplate.queryForObject(
				"SELECT top(1) payout_date FROM BaseFileMISAllData WHERE Final_Remark = 'One Rs Not Found' ORDER BY payout_date ASC;",
				String.class);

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

		// ==============End==================

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Co-initiated T180 MIS Payoutfile_"
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Co-initiated T180 MIS Payoutfile_"
					+ today + ".xlsx";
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
