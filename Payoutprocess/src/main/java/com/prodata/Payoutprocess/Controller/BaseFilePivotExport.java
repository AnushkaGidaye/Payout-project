package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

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
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/baseFilePiovt")
public class BaseFilePivotExport  {

	
	@GetMapping("/pivotExport")
	public ResponseEntity<InputStreamResource> pivotExport()throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Table");
		
		XSSFRow rowHeader = sheet.createRow(1);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);
		XSSFCell headerCell4 = rowHeader.createCell(4);
		XSSFCell headerCell5 = rowHeader.createCell(5);
		XSSFCell headerCell6 = rowHeader.createCell(6);
		XSSFCell headerCell7 = rowHeader.createCell(7);
		XSSFCell headerCell8 = rowHeader.createCell(8);
		
		
		XSSFRow rowHeader1 = sheet.createRow(2);
		XSSFCell headerCell9 = rowHeader1.createCell(1);
		XSSFCell headerCell10 = rowHeader1.createCell(2);
		XSSFCell headerCell11 = rowHeader1.createCell(3);
		XSSFCell headerCell12 = rowHeader1.createCell(4);
		XSSFCell headerCell13 = rowHeader1.createCell(5);
		XSSFCell headerCell14 = rowHeader1.createCell(6);
		XSSFCell headerCell15 = rowHeader1.createCell(7);
		XSSFCell headerCell16 = rowHeader1.createCell(8);


		XSSFRow rowHeader2 = sheet.createRow(3);
		XSSFCell headerCell17 = rowHeader2.createCell(1);
		XSSFCell headerCell18 = rowHeader2.createCell(2);
		XSSFCell headerCell19 = rowHeader2.createCell(3);
		XSSFCell headerCell20 = rowHeader2.createCell(4);
		XSSFCell headerCell21 = rowHeader2.createCell(5);
		XSSFCell headerCell22 = rowHeader2.createCell(6);
		XSSFCell headerCell23 = rowHeader2.createCell(7);
		XSSFCell headerCell24 = rowHeader2.createCell(8);

		

		XSSFRow rowHeader3 = sheet.createRow(4);
		XSSFCell headerCell25 = rowHeader3.createCell(1);
		XSSFCell headerCell26 = rowHeader3.createCell(2);
		XSSFCell headerCell27 = rowHeader3.createCell(3);
		XSSFCell headerCell28 = rowHeader3.createCell(4);
		XSSFCell headerCell29 = rowHeader3.createCell(5);
		XSSFCell headerCell30 = rowHeader3.createCell(6);
		XSSFCell headerCell31 = rowHeader3.createCell(7);
		XSSFCell headerCell32 = rowHeader3.createCell(8);
		

		XSSFRow rowHeader4 = sheet.createRow(5);
		XSSFCell headerCell33 = rowHeader4.createCell(1);
		XSSFCell headerCell34 = rowHeader4.createCell(2);
		XSSFCell headerCell35 = rowHeader4.createCell(3);
		XSSFCell headerCell36 = rowHeader4.createCell(4);
		XSSFCell headerCell37 = rowHeader4.createCell(5);
		XSSFCell headerCell38 = rowHeader4.createCell(6);
		XSSFCell headerCell39 = rowHeader4.createCell(7);
		XSSFCell headerCell40 = rowHeader4.createCell(8);

		XSSFRow rowHeader5 = sheet.createRow(6);
		XSSFCell headerCell41 = rowHeader5.createCell(1);
		XSSFCell headerCell42 = rowHeader5.createCell(2);
		XSSFCell headerCell43 = rowHeader5.createCell(3);
		XSSFCell headerCell44 = rowHeader5.createCell(4);
		XSSFCell headerCell45 = rowHeader5.createCell(5);
		XSSFCell headerCell46 = rowHeader5.createCell(6);
		XSSFCell headerCell47 = rowHeader5.createCell(7);
		XSSFCell headerCell48 = rowHeader5.createCell(8);

		XSSFRow rowHeader6 = sheet.createRow(7);
		XSSFCell headerCell49 = rowHeader6.createCell(1);
		XSSFCell headerCell50 = rowHeader6.createCell(2);
		XSSFCell headerCell51 = rowHeader6.createCell(3);
		XSSFCell headerCell52 = rowHeader6.createCell(4);
		XSSFCell headerCell53 = rowHeader6.createCell(5);
		XSSFCell headerCell54 = rowHeader6.createCell(6);
		XSSFCell headerCell55 = rowHeader6.createCell(7);
		XSSFCell headerCell56 = rowHeader6.createCell(8);

		XSSFRow rowHeader7 = sheet.createRow(8);
		XSSFCell headerCell57 = rowHeader7.createCell(1);
		XSSFCell headerCell58 = rowHeader7.createCell(2);
		XSSFCell headerCell59 = rowHeader7.createCell(3);
		XSSFCell headerCell60 = rowHeader7.createCell(4);
		XSSFCell headerCell61 = rowHeader7.createCell(5);
		XSSFCell headerCell62 = rowHeader7.createCell(6);
		XSSFCell headerCell63 = rowHeader7.createCell(7);
		XSSFCell headerCell64 = rowHeader7.createCell(8);

		XSSFRow rowHeader8 = sheet.createRow(9);
		XSSFCell headerCell65 = rowHeader8.createCell(1);
		XSSFCell headerCell66 = rowHeader8.createCell(2);
		XSSFCell headerCell67 = rowHeader8.createCell(3);
		XSSFCell headerCell68 = rowHeader8.createCell(4);
		XSSFCell headerCell69 = rowHeader8.createCell(5);
		XSSFCell headerCell70 = rowHeader8.createCell(6);
		XSSFCell headerCell71 = rowHeader8.createCell(7);
		XSSFCell headerCell72 = rowHeader8.createCell(8);

		XSSFRow rowHeader9 = sheet.createRow(10);
		XSSFCell headerCell73 = rowHeader9.createCell(1);
		XSSFCell headerCell74 = rowHeader9.createCell(2);
		XSSFCell headerCell75 = rowHeader9.createCell(3);
		XSSFCell headerCell76 = rowHeader9.createCell(4);
		XSSFCell headerCell77 = rowHeader9.createCell(5);
		XSSFCell headerCell78 = rowHeader9.createCell(6);
		XSSFCell headerCell79 = rowHeader9.createCell(7);
		XSSFCell headerCell80 = rowHeader9.createCell(8);
		
		
		XSSFRow rowHeader10 = sheet.createRow(11);
		XSSFCell headerCell81 = rowHeader10.createCell(1);
		XSSFCell headerCell82 = rowHeader10.createCell(2);
		XSSFCell headerCell83 = rowHeader10.createCell(3);
		XSSFCell headerCell84 = rowHeader10.createCell(4);
		XSSFCell headerCell85 = rowHeader10.createCell(5);
		XSSFCell headerCell86 = rowHeader10.createCell(6);
		XSSFCell headerCell87 = rowHeader10.createCell(7);
		XSSFCell headerCell88 = rowHeader10.createCell(8);


		



		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);
		
		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Calibri");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(true);
		font32.setFontHeightInPoints((short) 11);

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
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
		
		

		
		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font32);
		style33.setDataFormat(fmt6.getFormat("@"));
		style33.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:D2"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("I2:K2"));




		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		sheet.addMergedRegion(CellRangeAddress.valueOf("I4:I6"));
		sheet.addMergedRegion(CellRangeAddress.valueOf("I7:I9"));



		
		
		headerCell1.setCellValue("Status");
		headerCell1.setCellStyle(style30);

		headerCell2.setCellValue("Apr-24");
		headerCell2.setCellStyle(style30);

		headerCell3.setCellValue("May-24");
		headerCell3.setCellStyle(style30);

		headerCell4.setCellValue("Jun-24");
		headerCell4.setCellStyle(style30);

		headerCell5.setCellValue("Jul-24");
		headerCell5.setCellStyle(style30);

		headerCell6.setCellValue("Aug-24");
		headerCell6.setCellStyle(style30);

		headerCell7.setCellValue("Total");
		headerCell7.setCellStyle(style30);

		headerCell8.setCellValue("Actionable");
		headerCell8.setCellStyle(style30);

		headerCell9.setCellValue("PRODATA");
		headerCell9.setCellStyle(style33);

		headerCell10.setCellValue("35,353");
		headerCell10.setCellStyle(style33);

		headerCell11.setCellValue("37,038");
		headerCell11.setCellStyle(style33);

		headerCell12.setCellValue("42,385");
		headerCell12.setCellStyle(style33);



		headerCell13.setCellValue("45,540");
		headerCell13.setCellStyle(style33);

		headerCell14.setCellValue("45,268");
		headerCell14.setCellStyle(style33);

		headerCell15.setCellValue("2,05,584");
		headerCell15.setCellStyle(style33);

		headerCell16.setCellValue("");
		headerCell16.setCellStyle(style31);

		headerCell17.setCellValue("OK TO PROCESS");
		headerCell17.setCellStyle(style31);

		headerCell18.setCellValue("25,473");
		headerCell18.setCellStyle(style31);

		headerCell19.setCellValue("28,222");
		headerCell19.setCellStyle(style31);

		headerCell20.setCellValue("32,477");
		headerCell20.setCellStyle(style31);

		headerCell21.setCellValue("34,021");
		headerCell21.setCellStyle(style31);

		headerCell22.setCellValue("34,883");
		headerCell22.setCellStyle(style31);

		headerCell23.setCellValue("1,55,076");
		headerCell23.setCellStyle(style31);

		headerCell24.setCellValue("No action required");
		headerCell24.setCellStyle(style31);

		headerCell25.setCellValue("No Mandate");
		headerCell25.setCellStyle(style31);

		headerCell26.setCellValue("8,272");
		headerCell26.setCellStyle(style31);

		headerCell27.setCellValue("4,950");
		headerCell27.setCellStyle(style31);

		headerCell28.setCellValue("5,848");
		headerCell28.setCellStyle(style31);

		headerCell29.setCellValue("7,053");
		headerCell29.setCellStyle(style31);

		headerCell30.setCellValue("6,541");
		headerCell30.setCellStyle(style31);

		headerCell31.setCellValue("32,664");
		headerCell31.setCellStyle(style31);

		headerCell32.setCellValue("");
		headerCell32.setCellStyle(style31);

		headerCell33.setCellValue("Detachment done");
		headerCell33.setCellStyle(style31);

		headerCell34.setCellValue("1,608");
		headerCell34.setCellStyle(style31);

		headerCell35.setCellValue("2,661");
		headerCell35.setCellStyle(style31);

		headerCell36.setCellValue("2,504");
		headerCell36.setCellStyle(style31);

		headerCell37.setCellValue("1,714");
		headerCell37.setCellStyle(style31);

		headerCell38.setCellValue("2,091");
		headerCell38.setCellStyle(style31);

		headerCell39.setCellValue("10,578");
		headerCell39.setCellStyle(style31);

		headerCell40.setCellValue("");
		headerCell40.setCellStyle(style31);

		headerCell41.setCellValue("Detachment Not Done Due to New EPM Request received");
		headerCell41.setCellStyle(style31);

		headerCell42.setCellValue("0");
		headerCell42.setCellStyle(style31);

		headerCell43.setCellValue("689");
		headerCell43.setCellStyle(style31);

		headerCell44.setCellValue("605");
		headerCell44.setCellStyle(style31);

		headerCell45.setCellValue("0");
		headerCell45.setCellStyle(style31);

		headerCell46.setCellValue("0");
		headerCell46.setCellStyle(style31);

		headerCell47.setCellValue("1,294");
		headerCell47.setCellStyle(style31);

		headerCell48.setCellValue("Pending");
		headerCell48.setCellStyle(style31);

		headerCell49.setCellValue("Confirmation pending from Repat Team");
		headerCell49.setCellStyle(style31);

		headerCell50.setCellValue("0");
		headerCell50.setCellStyle(style31);

		headerCell51.setCellValue("56");
		headerCell51.setCellStyle(style31);

		headerCell52.setCellValue("4");
		headerCell52.setCellStyle(style31);

		headerCell53.setCellValue("105");
		headerCell53.setCellStyle(style31);

		headerCell54.setCellValue("116");
		headerCell54.setCellStyle(style31);

		headerCell55.setCellValue("281");
		headerCell55.setCellStyle(style31);

		headerCell56.setCellValue("");
		headerCell56.setCellStyle(style31);

		headerCell57.setCellValue("Rectification Pending");
		headerCell57.setCellStyle(style31);

		headerCell58.setCellValue("0");
		headerCell58.setCellStyle(style31);

		headerCell59.setCellValue("460");
		headerCell59.setCellStyle(style31);

		headerCell60.setCellValue("947");
		headerCell60.setCellStyle(style31);

		headerCell61.setCellValue("2,647");
		headerCell61.setCellStyle(style31);

		headerCell62.setCellValue("1,637");
		headerCell62.setCellStyle(style31);

		headerCell63.setCellValue("5,691");
		headerCell63.setCellStyle(style31);

		headerCell64.setCellValue("");
		headerCell64.setCellStyle(style31);

		headerCell65.setCellValue("IPRU");
		headerCell65.setCellStyle(style33);

		headerCell66.setCellValue("0");
		headerCell66.setCellStyle(style33);

		headerCell67.setCellValue("248");
		headerCell67.setCellStyle(style33);

		headerCell68.setCellValue("1,478");
		headerCell68.setCellStyle(style33);

		headerCell69.setCellValue("1,955");
		headerCell69.setCellStyle(style33);

		headerCell70.setCellValue("2,142");
		headerCell70.setCellStyle(style33);

		headerCell71.setCellValue("5,823");
		headerCell71.setCellStyle(style33);

		headerCell72.setCellValue("");
		headerCell72.setCellStyle(style31);

		headerCell73.setCellValue("Pending from IPRU for Name mismatch Confirmation");
		headerCell73.setCellStyle(style31);

		headerCell74.setCellValue("0");
		headerCell74.setCellStyle(style31);

		headerCell75.setCellValue("248");
		headerCell75.setCellStyle(style31);

		headerCell76.setCellValue("1,478");
		headerCell76.setCellStyle(style31);

		headerCell77.setCellValue("1,955");
		headerCell77.setCellStyle(style31);

		headerCell78.setCellValue("2,142");
		headerCell78.setCellStyle(style31);

		headerCell79.setCellValue("5,823");
		headerCell79.setCellStyle(style31);

		headerCell80.setCellValue("Pending");
		headerCell80.setCellStyle(style31);

		
		

		headerCell81.setCellValue("Grand Total (total base file received )");
		headerCell81.setCellStyle(style30);

		headerCell82.setCellValue("35,353");
		headerCell82.setCellStyle(style30);

		headerCell83.setCellValue("37,286");
		headerCell83.setCellStyle(style30);

		headerCell84.setCellValue("43,863");
		headerCell84.setCellStyle(style30);

		headerCell85.setCellValue("47,495");
		headerCell85.setCellStyle(style30);

		headerCell86.setCellValue("47,410");
		headerCell86.setCellStyle(style30);

		headerCell87.setCellValue("2,11,407");
		headerCell87.setCellStyle(style30);

		headerCell88.setCellValue("");
		headerCell88.setCellStyle(style31);

		
		
		
		  	
		

	Date date = Calendar.getInstance().getTime();
	DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
	String today = Formatter.format(date);

	try (FileOutputStream outputStream = new FileOutputStream("Base File Summery_" + today + ".xlsx")) {
		workbook.write(outputStream);
		String fileName = "Base File Summery_" + today + ".xlsx";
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
