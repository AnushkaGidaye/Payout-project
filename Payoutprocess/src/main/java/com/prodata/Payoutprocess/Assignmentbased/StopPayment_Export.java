package com.prodata.Payoutprocess.Assignmentbased;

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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.SruExportService;
import com.prodata.Payoutprocess.model.Export_StopPayment;

@Service
public class StopPayment_Export implements ExportProcessor {

	@Autowired
	SruExportService assignmentbasedservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("DATE");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("CASE( 110850181 )");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN No");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("CHQ AMT");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("CHQ Date");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Cheque ( 115208790 )");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Status");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Status 1");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("NAME OF CUSTOMER");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Policy no");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Typed");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Call id");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Clarifications");
		headerCell13.setCellStyle(style);

		List<Export_StopPayment> transactionList = assignmentbasedservice.stopPayment(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell case1 = empDataRow.createCell(1);
			XSSFCell prnNo = empDataRow.createCell(2);
			XSSFCell cheqAmt = empDataRow.createCell(3);
			XSSFCell cheqDate = empDataRow.createCell(4);
			XSSFCell cheque = empDataRow.createCell(5);
			XSSFCell status = empDataRow.createCell(6);
			XSSFCell status1 = empDataRow.createCell(7);
			XSSFCell nameOfCustomer = empDataRow.createCell(8);
			XSSFCell policyNo = empDataRow.createCell(9);
			XSSFCell typeD = empDataRow.createCell(10);
			XSSFCell callId = empDataRow.createCell(11);
			XSSFCell clarification = empDataRow.createCell(12);

			date.setCellValue(transactionList.get(row - 1).getDate());
			case1.setCellValue(transactionList.get(row - 1).getCase());
			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			cheqAmt.setCellValue(transactionList.get(row - 1).getCheqAmt());
			cheqDate.setCellValue(transactionList.get(row - 1).getCheqDate());
			cheque.setCellValue(transactionList.get(row - 1).getCheque());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			status1.setCellValue(transactionList.get(row - 1).getStatus1());
			nameOfCustomer.setCellValue(transactionList.get(row - 1).getNameOfCustomer());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			typeD.setCellValue(transactionList.get(row - 1).getTypeD());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			clarification.setCellValue(transactionList.get(row - 1).getClarification());

			date.setCellStyle(style1);
			case1.setCellStyle(style1);
			prnNo.setCellStyle(style1);
			cheqAmt.setCellStyle(style1);
			cheqDate.setCellStyle(style1);
			cheque.setCellStyle(style1);
			status.setCellStyle(style1);
			status1.setCellStyle(style1);
			nameOfCustomer.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			typeD.setCellStyle(style1);
			callId.setCellStyle(style1);
			clarification.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Stop Payment " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Stop Payment " + today + ".xlsx";
			File file = new File(fileName);
//			//System.out.println("file name is............. " + file);
			String filename = file.toString();
//			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
