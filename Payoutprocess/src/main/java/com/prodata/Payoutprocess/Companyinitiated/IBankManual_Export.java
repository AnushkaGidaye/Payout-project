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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportIBankManual;

@Service
public class IBankManual_Export implements ExportProcessor {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate,HttpSession s) throws IOException {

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
		style.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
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

		headerCell1.setCellValue("Beneficiary Name");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Amount");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payment Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Bene Address 1");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Beneficiary Account Number");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("IFSC Code");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Debit Account Number");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("OCA");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Additional Ref No");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Debit Narration");
		headerCell10.setCellStyle(style);

		List<ExportIBankManual> transactionList = Companyinitiateexportservice.ibankmanual(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell beneficiaryname = empDataRow.createCell(0);
			XSSFCell amount = empDataRow.createCell(1);
			XSSFCell paymentdate = empDataRow.createCell(2);
			XSSFCell beneadd = empDataRow.createCell(3);
			XSSFCell beneficiaryaccno = empDataRow.createCell(4);
			XSSFCell ifsccode = empDataRow.createCell(5);
			XSSFCell debitaccno = empDataRow.createCell(6);
			XSSFCell oca = empDataRow.createCell(7);
			XSSFCell addrefno = empDataRow.createCell(8);
			XSSFCell debitnarration = empDataRow.createCell(9);

			beneficiaryname.setCellValue(transactionList.get(row - 1).getBeneficiaryname());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			paymentdate.setCellValue(transactionList.get(row - 1).getPaymentdate());
			beneadd.setCellValue(transactionList.get(row - 1).getBeneadd());
			beneficiaryaccno.setCellValue(transactionList.get(row - 1).getBeneficiaryaccno());
			ifsccode.setCellValue(transactionList.get(row - 1).getIfsccode());
			debitaccno.setCellValue(transactionList.get(row - 1).getDebitaccno());
			oca.setCellValue(transactionList.get(row - 1).getOca());
			addrefno.setCellValue(transactionList.get(row - 1).getAddrefno());
			debitnarration.setCellValue(transactionList.get(row - 1).getDebitnarration());

			beneficiaryname.setCellStyle(style1);
			amount.setCellStyle(style1);
			paymentdate.setCellStyle(style1);
			beneadd.setCellStyle(style1);
			beneficiaryaccno.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
			debitaccno.setCellStyle(style1);
			oca.setCellStyle(style1);
			addrefno.setCellStyle(style1);
			debitnarration.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Coinitiated Export/I Bank Manual/Rs1 manual confirmation file " + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Coinitiated Export/I Bank Manual/Rs1 manual confirmation file "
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
