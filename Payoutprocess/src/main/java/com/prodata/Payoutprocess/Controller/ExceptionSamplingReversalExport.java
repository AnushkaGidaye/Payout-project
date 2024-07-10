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

import com.prodata.Payoutprocess.model.ExceptionSamplingReversalModel;
import com.prodata.Payoutprocess.repo.DisREVRepo;
import com.prodata.Payoutprocess.repo.DisbursalRepo;



@Service
public class ExceptionSamplingReversalExport implements DisREVRepo{


	@Autowired
	DisbursalRepo disbursalRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileExportWithDisREVRepo(String startdate, String enddate, HttpSession s, String revdate)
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
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		
	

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

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Customer Name");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN NO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Mode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Policy no");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Amount");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Net Amt");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("TDS AMT");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Client ID");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Payment Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Decision Reason");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Reprocess Mode");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Instruction");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Reprocess Request Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("STANDARD REASON");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("SOX");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Instruction2");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Vendor");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("DESCR");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("OWNERSHIP");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("XX");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Product Code");
		headerCell22.setCellStyle(style);

		
			List<ExceptionSamplingReversalModel> transactionList = disbursalRepo.exceptionsamplingreversalfile(startdate,
				enddate,revdate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell customername = empDataRow.createCell(1);
			XSSFCell prnno = empDataRow.createCell(2);
			XSSFCell mode = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell amount = empDataRow.createCell(5);
			XSSFCell netamt = empDataRow.createCell(6);
			XSSFCell tdsamt = empDataRow.createCell(7);
			XSSFCell clientid = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell decisionreason = empDataRow.createCell(10);
			XSSFCell reprocessmode = empDataRow.createCell(11);
			XSSFCell instruction = empDataRow.createCell(12);
			XSSFCell reprocessrequestdate = empDataRow.createCell(13);
			XSSFCell standardreason = empDataRow.createCell(14);
			XSSFCell sox = empDataRow.createCell(15);
			XSSFCell instruction2 = empDataRow.createCell(16);
			XSSFCell vendor = empDataRow.createCell(17);
			XSSFCell descr = empDataRow.createCell(18);
			XSSFCell ownership = empDataRow.createCell(19);
			XSSFCell xx = empDataRow.createCell(20);
			XSSFCell productcode = empDataRow.createCell(21);
			
			date.setCellValue(transactionList.get(row - 1).getDate());
			customername.setCellValue(transactionList.get(row - 1).getCustomerName());
			prnno.setCellValue(transactionList.get(row - 1).getPRNNO());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyNo());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			netamt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsamt.setCellValue(transactionList.get(row - 1).getTDSAMT());
			clientid.setCellValue(transactionList.get(row - 1).getClientID());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymentType());
			decisionreason.setCellValue(transactionList.get(row - 1).getDecisionReason());
			reprocessmode.setCellValue(transactionList.get(row - 1).getReprocessMode());
			instruction.setCellValue(transactionList.get(row - 1).getInstruction());
			reprocessrequestdate.setCellValue(transactionList.get(row - 1).getReprocessRequestDate());
			standardreason.setCellValue(transactionList.get(row - 1).getStandardReason());
			sox.setCellValue(transactionList.get(row - 1).getSOX());
			instruction2.setCellValue(transactionList.get(row - 1).getInstruction2());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			descr.setCellValue(transactionList.get(row - 1).getDESCR());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			xx.setCellValue(transactionList.get(row - 1).getXX());
			productcode.setCellValue(transactionList.get(row - 1).getProductCode());
						
			date.setCellStyle(style1);
            customername.setCellStyle(style1);
			prnno.setCellStyle(style1);
			mode.setCellStyle(style1);
			policyno.setCellStyle(style1);
			amount.setCellStyle(style1);
			netamt.setCellStyle(style1);
			tdsamt.setCellStyle(style1);
			clientid.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			decisionreason.setCellStyle(style1);
			reprocessmode.setCellStyle(style1);
			instruction.setCellStyle(style1);
			reprocessrequestdate.setCellStyle(style1);
			standardreason.setCellStyle(style1);
			sox.setCellStyle(style1);
			instruction2.setCellStyle(style1);
			vendor.setCellStyle(style1);
			descr.setCellStyle(style1);
			ownership.setCellStyle(style1);
			xx.setCellStyle(style1);
			productcode.setCellStyle(style1);
			

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/ExceptionSamplingReversal" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/ExceptionSamplingReversal"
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
