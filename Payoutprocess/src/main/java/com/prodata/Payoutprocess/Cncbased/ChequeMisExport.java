package com.prodata.Payoutprocess.Cncbased;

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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.BankRejectionReversalModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class ChequeMisExport implements ExportProcessor {

	
	@Autowired
	ChequeRepo chequeRepo;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		
		
		
		XSSFSheet sheet1 = workbook.createSheet("Table");
		XSSFRow rowHeader01 = sheet1.createRow(2);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
        XSSFCell headerCell02 = rowHeader01.createCell(1);
        

		XSSFRow rowHeader02 = sheet1.createRow(3);
		XSSFCell headerCell03 = rowHeader02.createCell(0);
		XSSFCell headerCell04 = rowHeader02.createCell(1);
		XSSFCell headerCell05 = rowHeader02.createCell(2);
		XSSFCell headerCell06 = rowHeader02.createCell(3);
		XSSFCell headerCell07 = rowHeader02.createCell(4);
		XSSFCell headerCell08 = rowHeader02.createCell(5);
		XSSFCell headerCell09 = rowHeader02.createCell(6);
		XSSFCell headerCell010 = rowHeader02.createCell(7);
		

		XSSFRow rowHeader03 = sheet1.createRow(4);
		XSSFCell headerCell011= rowHeader03.createCell(0);
		
		XSSFRow rowHeader04 = sheet1.createRow(5);
		XSSFCell headerCell012 = rowHeader04.createCell(0);
        
        
		
		XSSFRow rowHeader05 = sheet1.createRow(6);
		XSSFCell headerCell013 = rowHeader05.createCell(0);
		

		XSSFRow rowHeader06 = sheet1.createRow(7);
		XSSFCell headerCell014 = rowHeader06.createCell(0);
		
		
		XSSFRow rowHeader07 = sheet1.createRow(8);
		XSSFCell headerCell015 = rowHeader07.createCell(0);
		
		

		XSSFRow rowHeader08 = sheet1.createRow(9);
		XSSFCell headerCell016 = rowHeader08.createCell(0);
		
		XSSFRow rowHeader09 = sheet1.createRow(10);
		XSSFCell headerCell017 = rowHeader09.createCell(0);
		
		
		XSSFRow rowHeader010 = sheet1.createRow(11);
		XSSFCell headerCell018 = rowHeader010.createCell(0);
		
     	XSSFRow rowHeader011 = sheet1.createRow(12);
		XSSFCell headerCell019 = rowHeader011.createCell(0);
		
		
		XSSFRow rowHeader012 = sheet1.createRow(13);
		XSSFCell headerCell020 = rowHeader012.createCell(0);
		
		XSSFRow rowHeader013 = sheet1.createRow(14);
        XSSFCell headerCell021 = rowHeader013.createCell(0);
		
		
        XSSFRow rowHeader014 = sheet1.createRow(15);
		XSSFCell headerCell022 = rowHeader014.createCell(0);
		
		
		XSSFRow rowHeader015 = sheet1.createRow(16);
		XSSFCell headerCell023 = rowHeader015.createCell(0);
		
		
		XSSFRow rowHeader016 = sheet1.createRow(17);
		XSSFCell headerCell024= rowHeader016.createCell(0);
		

		XSSFRow rowHeader017 = sheet1.createRow(18);
		XSSFCell headerCell025 = rowHeader017.createCell(0);
		
		XSSFRow rowHeader018 = sheet1.createRow(19);
		XSSFCell headerCell026 = rowHeader018.createCell(0);
		
		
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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:H2"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B3:C3"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("D3:K3"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:J18"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B19:J19"));
		
		
		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		

		headerCell01.setCellValue("Count of Call id");
		headerCell01.setCellStyle(style30);
		

		headerCell02.setCellValue("Column Labels");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Row Labels");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("10 days");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("9 days");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("8 days");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("7 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("5-6 days");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("0-4 days");
		headerCell09.setCellStyle(style30);

		headerCell010.setCellValue("Grand Total");
		headerCell010.setCellStyle(style30);

		headerCell011.setCellValue("IPRU");
		headerCell011.setCellStyle(style32);

		headerCell012.setCellValue("Policy On Hold");
		headerCell012.setCellStyle(style31);

		headerCell013.setCellValue("Assigned to CSU");
		headerCell013.setCellStyle(style31);

		headerCell014.setCellValue("Awaiting risk decision");
		headerCell014.setCellStyle(style31);

		headerCell015.setCellValue("Assigned to CSU Closure ");
		headerCell015.setCellStyle(style31);


		headerCell016.setCellValue("Assigned to Branch");
		headerCell016.setCellStyle(style31);
		

		headerCell017.setCellValue("Irisk decision pending");
		headerCell017.setCellStyle(style31);

		headerCell018.setCellValue("Assigned to SPC");
		headerCell018.setCellStyle(style31);


		headerCell019.setCellValue("PRODATA");
		headerCell019.setCellStyle(style32);

		headerCell020.setCellValue("Payment process done");
		headerCell020.setCellStyle(style31);

		headerCell021.setCellValue("Sent to stop payment_");
		headerCell021.setCellStyle(style31);

		headerCell022.setCellValue("Call closed");
		headerCell022.setCellStyle(style31);
		

		headerCell023.setCellValue("Fresh case ");
		headerCell023.setCellStyle(style31);

		headerCell024.setCellValue("Sent to Unclaimed_");
		headerCell024.setCellStyle(style31);
		
		headerCell025.setCellValue("Follow up with claims");
		headerCell025.setCellStyle(style31);

		headerCell026.setCellValue("Grand Total");
		headerCell026.setCellStyle(style30);
		
		
		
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
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		XSSFCell headerCell33 = rowHeader.createCell(32);
		XSSFCell headerCell34 = rowHeader.createCell(33);
		XSSFCell headerCell35 = rowHeader.createCell(34);
		XSSFCell headerCell36 = rowHeader.createCell(35);
		XSSFCell headerCell37 = rowHeader.createCell(36);
		XSSFCell headerCell38 = rowHeader.createCell(37);
		XSSFCell headerCell39 = rowHeader.createCell(38);
		XSSFCell headerCell40 = rowHeader.createCell(39);
		XSSFCell headerCell41 = rowHeader.createCell(40);
		XSSFCell headerCell42 = rowHeader.createCell(41);
		XSSFCell headerCell43 = rowHeader.createCell(42);
		XSSFCell headerCell44 = rowHeader.createCell(43);
		XSSFCell headerCell45 = rowHeader.createCell(44);
		XSSFCell headerCell46 = rowHeader.createCell(45);
		XSSFCell headerCell47 = rowHeader.createCell(46);



		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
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

		headerCell1.setCellValue("Inward date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Recvd Date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Subtype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Callcategory");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call id");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policy no");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Call source");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Policy Status");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Location1");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("State");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Calldesc");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Days");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Ageing");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("TAT status");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Recvdby");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Callsourceref");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Product code");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Ownership");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Reason");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("New PRN");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Account No");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("IFSC Code");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("NM Code");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Mode");
		headerCell25.setCellStyle(style);

		
		headerCell26.setCellValue("Client No");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Name");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Assignee Name");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Assignee id");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("O_PRN");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Chq No");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Cheque Date");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Payment Amount");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Status2");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("Pymnt Reason");
		headerCell35.setCellStyle(style);

		
		headerCell36.setCellValue("Hold Realease Date");
		headerCell36.setCellStyle(style);

		
		headerCell37.setCellValue("Hold Disc");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("Repat alert");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Rs.1 Credit Remarks");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Rs.1 checking name");
		headerCell40.setCellStyle(style);
		
		headerCell41.setCellValue("OVD Document");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("Indicator");
		headerCell42.setCellStyle(style);
		
		headerCell43.setCellValue("Authdate");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("hold");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Hold Call id");
		headerCell45.setCellStyle(style);

//		headerCell42.setCellValue("CALL_ID");
//		headerCell42.setCellStyle(style);

		headerCell46.setCellValue("CALLDESC");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Department");
		headerCell47.setCellStyle(style);
		
//		List<ChequeReprocessingModel> transactionList = chequeRepo.chequeMisfile(startdate, enddate);
		List<ChequeReprocessingModel> transactionList = chequeRepo.chequeMisfile();

		for (int row = 1; row <= transactionList.size(); row++) {

			XSSFRow empDataRow = sheet.createRow(row);
			XSSFCell currentDate = empDataRow.createCell(0);
			XSSFCell recvdDate = empDataRow.createCell(1);
			XSSFCell subType = empDataRow.createCell(2);
			XSSFCell callCategory = empDataRow.createCell(3);
			XSSFCell callId = empDataRow.createCell(4);
			XSSFCell policyNo = empDataRow.createCell(5);
			XSSFCell callSource = empDataRow.createCell(6);
			XSSFCell policyStatus = empDataRow.createCell(7);
			XSSFCell location1 = empDataRow.createCell(8);
			XSSFCell state = empDataRow.createCell(9);
			XSSFCell callDesc = empDataRow.createCell(10);
			XSSFCell days = empDataRow.createCell(11);
			XSSFCell ageing = empDataRow.createCell(12);
			XSSFCell tATStatus = empDataRow.createCell(13);
			XSSFCell recvdBy = empDataRow.createCell(14);
			XSSFCell callSourceRef = empDataRow.createCell(15);
			XSSFCell productCode = empDataRow.createCell(16);
			XSSFCell owner = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);
			XSSFCell reason = empDataRow.createCell(19);
			XSSFCell basePrn = empDataRow.createCell(20);
			XSSFCell accountNo = empDataRow.createCell(21);
			XSSFCell ifscCode = empDataRow.createCell(22);
			XSSFCell nMCode = empDataRow.createCell(23);
			XSSFCell mode = empDataRow.createCell(24);
			XSSFCell clientNo = empDataRow.createCell(25);
			XSSFCell custFullName = empDataRow.createCell(26);
			XSSFCell assigneeName = empDataRow.createCell(27);
			XSSFCell assigneeId = empDataRow.createCell(28);
			XSSFCell incPrn = empDataRow.createCell(29);
			XSSFCell chequeNo = empDataRow.createCell(30);
			XSSFCell chequeDate = empDataRow.createCell(31);
			XSSFCell amount = empDataRow.createCell(32);
			XSSFCell status2 = empDataRow.createCell(33);
			XSSFCell paymentReason = empDataRow.createCell(34);
			XSSFCell holdRealeaseDate = empDataRow.createCell(35);
			XSSFCell holdDisc = empDataRow.createCell(36);
			XSSFCell repatAlert = empDataRow.createCell(37);
			XSSFCell OneRsCreditRemarks = empDataRow.createCell(38);
			XSSFCell OneRsCheckingName = empDataRow.createCell(39);
			XSSFCell ovdDocument = empDataRow.createCell(40);
            XSSFCell indicator = empDataRow.createCell(41);
			XSSFCell authdate = empDataRow.createCell(42);
            XSSFCell holdReason = empDataRow.createCell(43);
            XSSFCell holdCallid = empDataRow.createCell(44);
//			XSSFCell CallID = empDataRow.createCell(44);
			XSSFCell callDescHold = empDataRow.createCell(45);
			XSSFCell department = empDataRow.createCell(46);
			



			currentDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			recvdDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			subType.setCellValue(transactionList.get(row - 1).getSubType());
			callCategory.setCellValue(transactionList.get(row - 1).getCallCategory());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			policyStatus.setCellValue(transactionList.get(row - 1).getPolicyStatus());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			tATStatus.setCellValue(transactionList.get(row - 1).gettATStatus());
			recvdBy.setCellValue(transactionList.get(row - 1).getRecvdBy());
			callSourceRef.setCellValue(transactionList.get(row - 1).getCallSourceRef());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			owner.setCellValue(transactionList.get(row - 1).getOwnershhip());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			reason.setCellValue(transactionList.get(row - 1).getDiscrepancyTag());
			holdRealeaseDate.setCellValue(transactionList.get(row - 1).getHoldRealeaseDate());
            holdDisc.setCellValue(transactionList.get(row - 1).getHoldDisc());
            basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			nMCode.setCellValue(transactionList.get(row - 1).getnMCode());
			mode.setCellValue(transactionList.get(row - 1).getReqnType());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNumber());
			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName());
			assigneeId.setCellValue(transactionList.get(row - 1).getAssigneeId());
			incPrn.setCellValue(transactionList.get(row - 1).getOldPrnRecon());
			chequeNo.setCellValue(transactionList.get(row - 1).getChequeNo());
			chequeDate.setCellValue(transactionList.get(row - 1).getChequeDate());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			status2.setCellValue(transactionList.get(row - 1).getStatus2());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			repatAlert.setCellValue(transactionList.get(row - 1).getRepatalert());
			OneRsCreditRemarks.setCellValue(transactionList.get(row - 1).getOneRsCreditRemarks());
			OneRsCheckingName.setCellValue(transactionList.get(row - 1).getOneRsCheckingName());
			ovdDocument.setCellValue(transactionList.get(row - 1).getOvdDocument());
            indicator.setCellValue(transactionList.get(row - 1).getIndicator());
			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
            holdReason.setCellValue(transactionList.get(row - 1).getHoldReason());
			holdCallid.setCellValue(transactionList.get(row - 1).getHoldCallid());
//			CallID.setCellValue(transactionList.get(row - 1).getAdsc07());
			callDescHold.setCellValue(transactionList.get(row - 1).getCallDescHold());
			department.setCellValue(transactionList.get(row - 1).getDepartment());


			currentDate.setCellStyle(style1);
			subType.setCellStyle(style1);
			callCategory.setCellStyle(style1);
			callId.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			callSource.setCellStyle(style1);
			policyStatus.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			tATStatus.setCellStyle(style1);
			recvdBy.setCellStyle(style1);
			callSourceRef.setCellStyle(style1);
			productCode.setCellStyle(style1);
			owner.setCellStyle(style1);
			status.setCellStyle(style1);
			reason.setCellStyle(style1);
			holdRealeaseDate.setCellStyle(style1);
			holdDisc.setCellStyle(style1);
			basePrn.setCellStyle(style1);
			accountNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			nMCode.setCellStyle(style1);
			mode.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			custFullName.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			assigneeId.setCellStyle(style1);
			incPrn.setCellStyle(style1);
			chequeNo.setCellStyle(style1);
			chequeDate.setCellStyle(style1);
			amount.setCellStyle(style1);
			status2.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			repatAlert.setCellStyle(style1);
			OneRsCreditRemarks.setCellStyle(style1);
			OneRsCheckingName.setCellStyle(style1);
			ovdDocument.setCellStyle(style1);
            indicator.setCellStyle(style1);
			authdate.setCellStyle(style1);
            holdReason.setCellStyle(style1);
			holdCallid.setCellStyle(style1);
//			CallID.setCellStyle(style1);
			callDescHold.setCellStyle(style1);
			department.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Cheque Reprocessing MIS" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Cheque Reprocessing MIS"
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
