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
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prodata.Payoutprocess.Service.SruExportService;
import com.prodata.Payoutprocess.model.Export_srufile;

@Controller
@RequestMapping("/statusExportSRU")
public class SRUStatus_Files_Export {

	@Autowired
	SruExportService assignmentbasedservice;

	@GetMapping("/dePoolExport")
	public ResponseEntity<InputStreamResource> dePoolExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.dePool();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/DE_File " + today + ".xlsx")) {
				
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/DE_File " + today + ".xlsx";
			File file = new File(fileName);

			String filename = file.toString();
//			//System.out.println("filename is............. " + filename);

			outputStream.flush();
			outputStream.close();

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

	// =========================================================================================================================================================================

	@GetMapping("/reOnePool")
	public ResponseEntity<InputStreamResource> reOnePool() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.reOnePool();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/ReOne_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/ReOne_File " + today + ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/discrepancyPoolExport")
	public ResponseEntity<InputStreamResource> discrepancyPoolExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.discrepancyPool();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Discrepancy_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Discrepancy_File " + today
					+ ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/okToProcessExport")
	public ResponseEntity<InputStreamResource> okToProcessExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.okToProcess();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/OkToProcess_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/OkToProcess_File " + today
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

	// =========================================================================================================================================================================

	@GetMapping("/partialOkExport")
	public ResponseEntity<InputStreamResource> partialOkExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.partialOk();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/PartiakOk_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/PartiakOk_File " + today
					+ ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/needToBeCheckExport")
	public ResponseEntity<InputStreamResource> needToBeCheckExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.needToBeCheck();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/NeedToBeCheck_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/NeedToBeCheck_File " + today
					+ ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/stopPayemntExport")
	public ResponseEntity<InputStreamResource> stopPayemntExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.stopPayment();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/StopPayment_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/StopPayment_File " + today
					+ ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/unclaimExport")
	public ResponseEntity<InputStreamResource> unclaimExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.unclaim();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/StopPayment_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/StopPayment_File " + today
					+ ".xlsx";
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

	// =========================================================================================================================================================================

	@GetMapping("/paymentCreationExport")
	public ResponseEntity<InputStreamResource> paymentCreationExport() throws IOException {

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

		headerCell1.setCellValue("Mail/Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Assign By");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Payout / TOF call id.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("POLICY");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Client ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("1Rs Name ");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYMENT TYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payment Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("1 Rs STATUS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("PRN");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Status");
		headerCell19.setCellStyle(style);

		List<Export_srufile> transactionList = assignmentbasedservice.needToBeCheck();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell assignby = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell clientid = empDataRow.createCell(4);
			XSSFCell name = empDataRow.createCell(5);
			XSSFCell onersname = empDataRow.createCell(6);
			XSSFCell productcode = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell paymenttype = empDataRow.createCell(9);
			XSSFCell finalamount = empDataRow.createCell(10);
			XSSFCell bankaccountno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell paymentmode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell prn = empDataRow.createCell(17);
			XSSFCell status = empDataRow.createCell(18);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailreceiveddate());
			assignby.setCellValue(transactionList.get(row - 1).getAssignby());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			name.setCellValue(transactionList.get(row - 1).getName());
			onersname.setCellValue(transactionList.get(row - 1).getOnersname());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			finalamount.setCellValue(transactionList.get(row - 1).getFinalamount());
			bankaccountno.setCellValue(transactionList.get(row - 1).getBankaccountno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			paymentmode.setCellValue(transactionList.get(row - 1).getPaymentmode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			status.setCellValue(transactionList.get(row - 1).getStatus());

			mailreceiveddate.setCellStyle(style1);
			assignby.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			name.setCellStyle(style1);
			onersname.setCellStyle(style1);
			productcode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			finalamount.setCellStyle(style1);
			bankaccountno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			paymentmode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			prn.setCellStyle(style1);
			status.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/NeedToBeCheck_File " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/NeedToBeCheck_File " + today
					+ ".xlsx";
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
