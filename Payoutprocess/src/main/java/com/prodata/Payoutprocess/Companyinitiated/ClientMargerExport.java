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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.CoIniModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Service
public class ClientMargerExport implements ExportProcessor {


	@Autowired
	CoInitedRepo coInitedRepo;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell2 = rowHeader.createCell(0);
		XSSFCell headerCell3 = rowHeader.createCell(1);
		XSSFCell headerCell4 = rowHeader.createCell(2);
		XSSFCell headerCell5 = rowHeader.createCell(3);
		XSSFCell headerCell6 = rowHeader.createCell(4);
		XSSFCell headerCell7 = rowHeader.createCell(5);
		XSSFCell headerCell8 = rowHeader.createCell(6);
		XSSFCell headerCell9 = rowHeader.createCell(7);
		XSSFCell headerCell10 = rowHeader.createCell(8);
		XSSFCell headerCell11 = rowHeader.createCell(9);
		

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);
		
		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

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

	
		headerCell2.setCellValue("PAYDATE");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("AUTHDATE");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("CLNTNUM");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("REQNNO");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("CHEQNO");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("PAYAMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("REQNTYPE");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("PYMTSURC");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("CHDRNUM");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("REMARK");
		headerCell11.setCellStyle(style);

	

		List<CoIniModel> transactionList = coInitedRepo.clientMargerExportfile(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);


			
			XSSFCell payDate = empDataRow.createCell(0);
			XSSFCell authDate = empDataRow.createCell(1);
			XSSFCell clntNum = empDataRow.createCell(2);
			XSSFCell reqnNo = empDataRow.createCell(3);
			XSSFCell cheqNo = empDataRow.createCell(4);
			XSSFCell payAmt = empDataRow.createCell(5);
			XSSFCell reqnType = empDataRow.createCell(6);
			XSSFCell pymtSurc = empDataRow.createCell(7);
			XSSFCell chdrNum = empDataRow.createCell(8);
			XSSFCell remark = empDataRow.createCell(9);
			
			payDate.setCellValue(transactionList.get(row - 1).getPayDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDateClientMarger());
			clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
			reqnNo.setCellValue(transactionList.get(row - 1).getReqnNo());
			cheqNo.setCellValue(transactionList.get(row - 1).getCheqNo());
			payAmt.setCellValue(transactionList.get(row - 1).getPayAmt());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			pymtSurc.setCellValue(transactionList.get(row - 1).getPymtSurc());
			chdrNum.setCellValue(transactionList.get(row - 1).getChdrNum());
			remark.setCellValue(transactionList.get(row - 1).getRemarkClientMarger());
		

			payDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
			reqnNo.setCellStyle(style1);
			cheqNo.setCellStyle(style1);
			payAmt.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			pymtSurc.setCellStyle(style1);
			chdrNum.setCellStyle(style1);
			remark.setCellStyle(style1);
	

		}

					

				// ==============End==================

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ClientMargerAutomation/Client Merger Export_" + today + ".xlsx")) {
			workbook.write(outputStream);
			
			String fileName = "//192.168.6.211//upload/ClientMargerAutomation/Client Merger Export_" + today + ".xlsx";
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
