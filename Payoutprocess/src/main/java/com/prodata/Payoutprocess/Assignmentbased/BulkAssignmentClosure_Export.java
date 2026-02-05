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
import com.prodata.Payoutprocess.model.Export_BulkAssignClosure;

@Service
public class BulkAssignmentClosure_Export implements ExportProcessor {

	@Autowired
	SruExportService assignmentbasedservice;

	/**
	 * API to export
	 */
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Bulk_Asgnmnt_Closure");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("CallID");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("AssigneeGroup");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("SubGroup");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Assignee");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("NotesByAssignee");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Document Received");
		headerCell6.setCellStyle(style);

		List<Export_BulkAssignClosure> transactionList = assignmentbasedservice.blukassignmentclosure(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell assignegrp = empDataRow.createCell(1);
			XSSFCell subgrp = empDataRow.createCell(2);
			XSSFCell assignee = empDataRow.createCell(3);
			XSSFCell notebyassignor = empDataRow.createCell(4);
			XSSFCell docrelated = empDataRow.createCell(5);

			callid.setCellValue(transactionList.get(row - 1).getCallid());
			assignegrp.setCellValue(transactionList.get(row - 1).getAssignegrp());
			subgrp.setCellValue(transactionList.get(row - 1).getSubgrp());
			assignee.setCellValue(transactionList.get(row - 1).getAssignee());
			notebyassignor.setCellValue(transactionList.get(row - 1).getNotebyassignee());
			docrelated.setCellValue(transactionList.get(row - 1).getDocumentreceived());

			callid.setCellStyle(style);
			assignegrp.setCellStyle(style);
			subgrp.setCellStyle(style);
			assignee.setCellStyle(style);
			notebyassignor.setCellStyle(style);
			docrelated.setCellStyle(style);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				 "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/BulkAssignmentClosure " + today + ".xlsx")) {
				workbook.write(outputStream);
				
//				"C:\\Output\\BulkAssignmentClosure_" + today + ".xlsx")) {
//			workbook.write(outputStream);
			
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/BulkAssignmentClosure " + today
					+ ".xlsx";
			
//			String fileName = "C:\\Output\\BulkAssignmentClosure_" + today + ".xlsx";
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
