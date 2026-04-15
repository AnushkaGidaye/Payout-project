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
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class AssignmentCheckingExportCon implements ExportProcessor {


	@Autowired
	ChequeRepo chequeRepo;

	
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
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);


		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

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
		
		
		headerCell1.setCellValue("Call id");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Policy no");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call source");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Location1");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("State");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Calldesc");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Days");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Account No");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("IFSC Code");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("NM Code");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Mode");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Client No");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Assignee Name");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Assignee id");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Indicator");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Reason");
		headerCell17.setCellStyle(style);
		
		List<ChequeReprocessingModel> transactionList = chequeRepo.assignmentCheckingResolved(startdate,enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			
			XSSFCell callId = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell callSource = empDataRow.createCell(2);
			XSSFCell location1 = empDataRow.createCell(3);
			XSSFCell state = empDataRow.createCell(4);
			XSSFCell calldesc = empDataRow.createCell(5);
			XSSFCell days = empDataRow.createCell(6);
			XSSFCell accountNo = empDataRow.createCell(7);
			XSSFCell ifscCode = empDataRow.createCell(8);
			XSSFCell nmCode = empDataRow.createCell(9);
			XSSFCell mode = empDataRow.createCell(10);
			XSSFCell clientNo = empDataRow.createCell(11);
			XSSFCell name = empDataRow.createCell(12);
			XSSFCell assigneeName = empDataRow.createCell(13);
			XSSFCell assigneeId = empDataRow.createCell(14);
			XSSFCell indicator = empDataRow.createCell(15);
			XSSFCell reason = empDataRow.createCell(16);
			
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			calldesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			days.setCellValue(transactionList.get(row - 1).getDays());
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			nmCode.setCellValue(transactionList.get(row - 1).getnMCode());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			name.setCellValue(transactionList.get(row - 1).getCustFullName());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName());
			assigneeId.setCellValue(transactionList.get(row - 1).getAssigneeId());
			indicator.setCellValue(transactionList.get(row - 1).getIndicator());
			reason.setCellValue(transactionList.get(row - 1).getOneRsCreditRemarks());
		
			
			callId.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			callSource.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			days.setCellStyle(style1);
			accountNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			nmCode.setCellStyle(style1);
			mode.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			name.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			assigneeId.setCellStyle(style1);
			indicator.setCellStyle(style1);
			reason.setCellStyle(style1);
			

	}
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/ChequeReprocessingAutomation/Output/AssignmentCheckingResolved" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/ChequeReprocessingAutomation/Output/AssignmentCheckingResolved" + today
					+ ".xlsx";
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
