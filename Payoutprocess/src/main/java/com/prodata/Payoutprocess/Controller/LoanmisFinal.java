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
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Service
public class LoanmisFinal implements ExportProcessor {

	@Autowired
	LoanRepo loanRepo;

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
		font1.setColor(IndexedColors.BLACK.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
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

		headerCell1.setCellValue("Received Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Policyno");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Callid");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Amt");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client Number");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Mode");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("NM Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("IFSC code ");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Account no.");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("PRN");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Remark");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Assignment Reason");
		headerCell13.setCellStyle(style);

		List<LoanReprocessingModel> transactionList = loanRepo.LoanMisFinal(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell upldate = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell amount = empDataRow.createCell(3);
			XSSFCell custid = empDataRow.createCell(4);
			XSSFCell customerfullname = empDataRow.createCell(5);
			XSSFCell mode = empDataRow.createCell(6);
			XSSFCell nMCode = empDataRow.createCell(7);
			XSSFCell ifsc = empDataRow.createCell(8);
			XSSFCell accountNo = empDataRow.createCell(9);
			XSSFCell prn = empDataRow.createCell(10);
			XSSFCell finalRemark = empDataRow.createCell(11);
			XSSFCell discrepancyRemark = empDataRow.createCell(12);

			upldate.setCellValue(transactionList.get(row - 1).getUpldate());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			custid.setCellValue(transactionList.get(row - 1).getCustid());
			customerfullname.setCellValue(transactionList.get(row - 1).getCustomerfullname());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			nMCode.setCellValue(transactionList.get(row - 1).getnMCode());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			discrepancyRemark.setCellValue(transactionList.get(row - 1).getDiscrepancyRemark());

//			callId.setCellStyle(style1);
//			policyNo.setCellStyle(style1);
//			tranNo.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/Loan Payout/Output/Loan MIS Final MIS_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/Loan Payout/Output/Loan MIS Final MIS_" + today + ".xlsx";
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
