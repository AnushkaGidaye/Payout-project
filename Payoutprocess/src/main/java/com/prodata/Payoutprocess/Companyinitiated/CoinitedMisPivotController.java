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
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;

@Service
public class CoinitedMisPivotController implements ExportProcessor {

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet1 = workbook.createSheet("Table");
		XSSFRow rowHeader01 = sheet1.createRow(1);
		XSSFCell headerCell1 = rowHeader01.createCell(0);
		XSSFCell headerCell2 = rowHeader01.createCell(1);
		XSSFCell headerCell3 = rowHeader01.createCell(2);
		XSSFCell headerCell4 = rowHeader01.createCell(3);
		XSSFCell headerCell5 = rowHeader01.createCell(4);
		XSSFCell headerCell6 = rowHeader01.createCell(5);


		XSSFRow rowHeader02 = sheet1.createRow(2);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell022 = rowHeader02.createCell(1);
		XSSFCell headerCell023 = rowHeader02.createCell(2);
        XSSFCell headerCell024 = rowHeader02.createCell(3);
        XSSFCell headerCell025 = rowHeader02.createCell(4);




		XSSFRow rowHeader03 = sheet1.createRow(3);
		XSSFCell headerCell03 = rowHeader03.createCell(0);
		XSSFCell headerCell032 = rowHeader03.createCell(1);
		XSSFCell headerCell033 = rowHeader03.createCell(2);
        XSSFCell headerCell034 = rowHeader03.createCell(3);
        XSSFCell headerCell035 = rowHeader03.createCell(4);


		XSSFRow rowHeader04 = sheet1.createRow(4);
		XSSFCell headerCell04 = rowHeader04.createCell(0);
		XSSFCell headerCell042 = rowHeader04.createCell(1);
		XSSFCell headerCell043 = rowHeader04.createCell(2);
        XSSFCell headerCell044 = rowHeader04.createCell(3);
        XSSFCell headerCell045 = rowHeader04.createCell(4);

		
		XSSFRow rowHeader05 = sheet1.createRow(5);
		XSSFCell headerCell05 = rowHeader05.createCell(0);
		XSSFCell headerCell052 = rowHeader05.createCell(1);
		XSSFCell headerCell053 = rowHeader05.createCell(2);
        XSSFCell headerCell054 = rowHeader05.createCell(3);
        XSSFCell headerCell055 = rowHeader05.createCell(4);


		XSSFRow rowHeader06 = sheet1.createRow(6);
		XSSFCell headerCell06 = rowHeader06.createCell(0);
		XSSFCell headerCell062 = rowHeader06.createCell(1);
		XSSFCell headerCell063 = rowHeader06.createCell(2);
        XSSFCell headerCell064 = rowHeader06.createCell(3);
        XSSFCell headerCell065 = rowHeader06.createCell(4);


		XSSFRow rowHeader07 = sheet1.createRow(7);
		XSSFCell headerCell07 = rowHeader07.createCell(0);
		XSSFCell headerCell072 = rowHeader07.createCell(1);
		XSSFCell headerCell073 = rowHeader07.createCell(2);
        XSSFCell headerCell074 = rowHeader07.createCell(3);
        XSSFCell headerCell075 = rowHeader07.createCell(4);


		XSSFRow rowHeader08 = sheet1.createRow(8);
		XSSFCell headerCell08 = rowHeader08.createCell(0);
		XSSFCell headerCell082 = rowHeader08.createCell(1);
		XSSFCell headerCell083 = rowHeader08.createCell(2);
        XSSFCell headerCell084 = rowHeader08.createCell(3);
        XSSFCell headerCell085 = rowHeader08.createCell(4);


		XSSFRow rowHeader09 = sheet1.createRow(9);
		XSSFCell headerCell09 = rowHeader09.createCell(0);
		XSSFCell headerCell092 = rowHeader09.createCell(1);
		XSSFCell headerCell093 = rowHeader09.createCell(2);
        XSSFCell headerCell094 = rowHeader09.createCell(3);
        XSSFCell headerCell095 = rowHeader09.createCell(4);


		XSSFRow rowHeader10 = sheet1.createRow(10);
		XSSFCell headerCell010 = rowHeader10.createCell(0);
		XSSFCell headerCell0102 = rowHeader10.createCell(1);
		XSSFCell headerCell0103 = rowHeader10.createCell(2);
        XSSFCell headerCell0104 = rowHeader10.createCell(3);
        XSSFCell headerCell0105 = rowHeader10.createCell(4);


		XSSFRow rowHeader11 = sheet1.createRow(11);
		XSSFCell headerCell011 = rowHeader11.createCell(0);
		XSSFCell headerCell0112 = rowHeader11.createCell(1);
		XSSFCell headerCell0113 = rowHeader11.createCell(2);
        XSSFCell headerCell0114 = rowHeader11.createCell(3);
        XSSFCell headerCell0115 = rowHeader11.createCell(4);
	
		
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
	
		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font31);
		style33.setDataFormat(fmt6.getFormat("@"));
		style33.setFillForegroundColor(IndexedColors.OLIVE_GREEN.getIndex());
		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);
		




		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		
		
		headerCell1.setCellValue("Status");
		headerCell1.setCellStyle(style32);
		
		headerCell2.setCellValue("Apr-24");
		headerCell2.setCellStyle(style32);
		
		headerCell3.setCellValue("May-24");
		headerCell3.setCellStyle(style32);
		
		headerCell4.setCellValue("Jun-24");
		headerCell4.setCellStyle(style32);
		
		headerCell5.setCellValue("Total");
		headerCell5.setCellStyle(style32);
		
		headerCell6.setCellValue("Actionable");
		headerCell6.setCellStyle(style32);
		
		
		
		headerCell02.setCellValue("PRODATA");
		headerCell02.setCellStyle(style33);
		
		headerCell022.setCellValue("35,281");
		headerCell022.setCellStyle(style33);
		
		headerCell023.setCellValue("36,900");
		headerCell023.setCellStyle(style33);
		
		
		headerCell024.setCellValue("42,228");
		headerCell024.setCellStyle(style33);
		
		
		headerCell025.setCellValue("1,14,409");
		headerCell025.setCellStyle(style33);
		
		
		
		
		headerCell03.setCellValue("OK TO PROCESS");
		headerCell03.setCellStyle(style31);
		
		
	
		
		headerCell032.setCellValue("25,389");
		headerCell032.setCellStyle(style31);
		
		headerCell033.setCellValue("27,959");
		headerCell033.setCellStyle(style31);
		
		
		headerCell034.setCellValue("32,477");
		headerCell034.setCellStyle(style31);
		
		
		headerCell035.setCellValue("85,825");
		headerCell035.setCellStyle(style31);

	
		headerCell04.setCellValue("No Mandate");
		headerCell04.setCellStyle(style31);
		
		headerCell042.setCellValue("8,272");
		headerCell042.setCellStyle(style31);
		
		headerCell043.setCellValue("4,950");
		headerCell043.setCellStyle(style31);
		
		
		headerCell044.setCellValue("5,848");
		headerCell044.setCellStyle(style31);
		
		
		headerCell045.setCellValue("19,070");
		headerCell045.setCellStyle(style31);

		

		headerCell05.setCellValue("Detachment done");
		headerCell05.setCellStyle(style31);
		
		
		headerCell052.setCellValue("1,595");
		headerCell052.setCellStyle(style31);
		
		headerCell053.setCellValue("2,608");
		headerCell053.setCellStyle(style31);
		
		
		headerCell054.setCellValue("2,347");
		headerCell054.setCellStyle(style31);
		
		
		headerCell055.setCellValue("6,550");
		headerCell055.setCellStyle(style31);

		

		headerCell06.setCellValue("Detachment Not Done Due to New EPM Request received");
		headerCell06.setCellStyle(style31);

		

		headerCell062.setCellValue("0");
		headerCell062.setCellStyle(style31);
		
		headerCell063.setCellValue("689");
		headerCell063.setCellStyle(style31);
		
		
		headerCell064.setCellValue("605");
		headerCell064.setCellStyle(style31);
		
		
		headerCell065.setCellValue("1,294");
		headerCell065.setCellStyle(style31);
		
		headerCell07.setCellValue("Confirmation pending from Repat Team");
		headerCell07.setCellStyle(style31);
		

		headerCell072.setCellValue("0");
		headerCell072.setCellStyle(style31);
		
		headerCell073.setCellValue("89");
		headerCell073.setCellStyle(style31);
		
		
		headerCell074.setCellValue("4");
		headerCell074.setCellStyle(style31);
		
		
		headerCell075.setCellValue("93");
		headerCell075.setCellStyle(style31);

		headerCell08.setCellValue("Rectification Pending");
		headerCell08.setCellStyle(style31);
		
		
		headerCell082.setCellValue("25");
		headerCell082.setCellStyle(style31);
		
		headerCell083.setCellValue("605");
		headerCell083.setCellStyle(style31);
		
		
		headerCell084.setCellValue("947");
		headerCell084.setCellStyle(style31);
		
		
		headerCell085.setCellValue("1577");
		headerCell085.setCellStyle(style31);


		headerCell09.setCellValue("IPRU");
		headerCell09.setCellStyle(style33);

		
		headerCell092.setCellValue("72");
		headerCell092.setCellStyle(style33);
		
		headerCell093.setCellValue("386");
		headerCell093.setCellStyle(style33);
		
		
		headerCell094.setCellValue("1,635");
		headerCell094.setCellStyle(style33);
		
		
		headerCell095.setCellValue("2,093");
		headerCell095.setCellStyle(style33);

		
		headerCell010.setCellValue("pending from IPRU for Name mismatch Confirmation ");
		headerCell010.setCellStyle(style31);

		
		headerCell0102.setCellValue("72");
		headerCell0102.setCellStyle(style31);
		
		headerCell0103.setCellValue("386");
		headerCell0103.setCellStyle(style31);
		
		
		headerCell0104.setCellValue("1,635");
		headerCell0104.setCellStyle(style31);
		
		
		headerCell0105.setCellValue("2,093");
		headerCell0105.setCellStyle(style31);
		
		
		headerCell011.setCellValue("Grand Total (total base file received )");
		headerCell011.setCellStyle(style32);
		
		
		
		headerCell0112.setCellValue("35,353");
		headerCell0112.setCellStyle(style31);
		
		headerCell0113.setCellValue("37,286");
		headerCell0113.setCellStyle(style31);
		
		
		headerCell0114.setCellValue("43,863");
		headerCell0114.setCellStyle(style31);
		
		
		headerCell0115.setCellValue("1,16,502");
		headerCell0115.setCellStyle(style31);
		
		


		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/Bulk Call Creation Format" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/Bulk Call Creation Format" + today + ".xlsx";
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
