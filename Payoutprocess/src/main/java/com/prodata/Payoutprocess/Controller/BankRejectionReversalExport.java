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

import com.prodata.Payoutprocess.model.BankRejectionReversalModel;
import com.prodata.Payoutprocess.repo.DisREVRepo;
import com.prodata.Payoutprocess.repo.DisbursalRepo;



@Service
public class BankRejectionReversalExport implements DisREVRepo {

	@Autowired
	DisbursalRepo disbursalRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileExportWithDisREVRepo(String startdate, String enddate, HttpSession s,
			String revdate) throws IOException {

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
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);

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

		headerCell1.setCellValue("Customer Name");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("PRN No");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Mode");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Policy no");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Amount");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Net Amt.");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("A/C No.");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("IFSC Code");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("MICR Code");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Bank Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Branch Name");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Decision / Reason");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Reprocess Mode");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Sampling  Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Instruction");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Reprocess Request Date");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Instruction_2");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Vendor");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("STANDARD Reason");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Remarks");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("spool");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Product Code");
		headerCell25.setCellStyle(style);

		List<BankRejectionReversalModel> transactionList = disbursalRepo.bankRejectionReversalFile(startdate, enddate,
				revdate);
		for (int row = 1; row <= transactionList.size(); row++) {

			//System.out.println("out =========");
			XSSFRow empDataRow = sheet.createRow(row);
			XSSFCell customername = empDataRow.createCell(0);
			XSSFCell prnno = empDataRow.createCell(1);
			XSSFCell mode = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell amount = empDataRow.createCell(4);
			XSSFCell netamt = empDataRow.createCell(5);
			XSSFCell tdsamt = empDataRow.createCell(6);
			XSSFCell clientid = empDataRow.createCell(7);
			XSSFCell paymenttype = empDataRow.createCell(8);
			XSSFCell acno = empDataRow.createCell(9);
			XSSFCell ifsccode = empDataRow.createCell(10);
			XSSFCell micrcode = empDataRow.createCell(11);
			XSSFCell bankname = empDataRow.createCell(12);
			XSSFCell branchname = empDataRow.createCell(13);
			XSSFCell decisionreason = empDataRow.createCell(14);
			XSSFCell reprocessmode = empDataRow.createCell(15);
			XSSFCell samplingremark = empDataRow.createCell(16);
			XSSFCell instruction = empDataRow.createCell(17);
			XSSFCell reprocessrequestdate = empDataRow.createCell(18);
			XSSFCell instruction2 = empDataRow.createCell(19);
			XSSFCell vendor = empDataRow.createCell(20);
			XSSFCell standardreason = empDataRow.createCell(21);
			XSSFCell remarks = empDataRow.createCell(22);
			XSSFCell spool = empDataRow.createCell(23);
			XSSFCell productcode = empDataRow.createCell(24);

			customername.setCellValue(transactionList.get(row - 1).getCustomerName());
			prnno.setCellValue(transactionList.get(row - 1).getPRNNo());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyNo());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			netamt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsamt.setCellValue(transactionList.get(row - 1).getTDSAMT());
			clientid.setCellValue(transactionList.get(row - 1).getClientID());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymentType());
			acno.setCellValue(transactionList.get(row - 1).getACNo());
			ifsccode.setCellValue(transactionList.get(row - 1).getIFSCCode());
			micrcode.setCellValue(transactionList.get(row - 1).getmICRCode());
			bankname.setCellValue(transactionList.get(row - 1).getBankName());
			branchname.setCellValue(transactionList.get(row - 1).getBranchName());
			decisionreason.setCellValue(transactionList.get(row - 1).getDecisionReason());
			reprocessmode.setCellValue(transactionList.get(row - 1).getReprocessMode());
			samplingremark.setCellValue(transactionList.get(row - 1).getSamplingRemark());
			instruction.setCellValue(transactionList.get(row - 1).getInstruction());
			reprocessrequestdate.setCellValue(transactionList.get(row - 1).getReprocessRequestDate());
			instruction2.setCellValue(transactionList.get(row - 1).getInstruction2());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			standardreason.setCellValue(transactionList.get(row - 1).getStandardReason());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			spool.setCellValue(transactionList.get(row - 1).getSpool());
			productcode.setCellValue(transactionList.get(row - 1).getProductCode());

			customername.setCellStyle(style1);
			prnno.setCellStyle(style1);
			mode.setCellStyle(style1);
			policyno.setCellStyle(style1);
			amount.setCellStyle(style1);
			netamt.setCellStyle(style1);
			tdsamt.setCellStyle(style1);
			clientid.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			acno.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
			micrcode.setCellStyle(style1);
			bankname.setCellStyle(style1);
			branchname.setCellStyle(style1);
			decisionreason.setCellStyle(style1);
			reprocessmode.setCellStyle(style1);
			samplingremark.setCellStyle(style1);
			instruction.setCellStyle(style1);
			reprocessrequestdate.setCellStyle(style1);
			instruction2.setCellStyle(style1);
			vendor.setCellStyle(style1);
			standardreason.setCellStyle(style1);
			remarks.setCellStyle(style1);
			spool.setCellStyle(style1);
			productcode.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/BankRejectionReversal" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/BankRejectionReversal"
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
