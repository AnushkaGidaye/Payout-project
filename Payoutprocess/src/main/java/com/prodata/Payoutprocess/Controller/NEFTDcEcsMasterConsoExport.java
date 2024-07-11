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

import com.prodata.Payoutprocess.model.NEFT_DC_ECS_MasterConsoModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.ExportProcess;



@Service
public class NEFTDcEcsMasterConsoExport implements ExportProcess {

	@Autowired
	DisbursalRepo disbursalRepo;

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

		headerCell2.setCellValue("Client ID");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Countif");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Gross Amount");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Net Amt.");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Reqn Type");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Contract No");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Customer Name");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Address");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Address 1");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Address 2");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("City");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("State");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Landmark");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Pin code");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Payment Reason");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Account number");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Account Length");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("IFSC");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("IFSC Length");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("MICR");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Bank Name");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Branch Bank Address");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("BANKACCDSC");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Account Type");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Disbursal Date");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Status Decision");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Remarks");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Status");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("BANK REJECTION");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Upload Mode");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("SPOOL NAME");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("UTRN No & Sequence number");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Product Code ");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Product Name");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("Agent ID");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Agent Name");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Agent Surname");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("DESCR");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("Final Remark");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("Reprocess date");
		headerCell43.setCellStyle(style);

		List<NEFT_DC_ECS_MasterConsoModel> transactionList = disbursalRepo.nEFTDCECSMasterConsofile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell clientid = empDataRow.createCell(1);
			XSSFCell prn = empDataRow.createCell(2);
			XSSFCell countif = empDataRow.createCell(3);
			XSSFCell grossamount = empDataRow.createCell(4);
			XSSFCell netamt = empDataRow.createCell(5);
			XSSFCell tdsamt = empDataRow.createCell(6);
			XSSFCell reqntype = empDataRow.createCell(7);
			XSSFCell contractno = empDataRow.createCell(8);
			XSSFCell customername = empDataRow.createCell(9);
			XSSFCell address = empDataRow.createCell(10);
			XSSFCell address1 = empDataRow.createCell(11);
			XSSFCell address2 = empDataRow.createCell(12);
			XSSFCell city = empDataRow.createCell(13);
			XSSFCell state = empDataRow.createCell(14);
			XSSFCell landmark = empDataRow.createCell(15);
			XSSFCell pincode = empDataRow.createCell(16);
			XSSFCell paymentreason = empDataRow.createCell(17);
			XSSFCell accountnumber = empDataRow.createCell(18);
			XSSFCell accountlength = empDataRow.createCell(19);
			XSSFCell ifsc = empDataRow.createCell(20);
			XSSFCell ifsclength = empDataRow.createCell(21);
			XSSFCell micr = empDataRow.createCell(22);
			XSSFCell bankname = empDataRow.createCell(23);
			XSSFCell branchbankaddress = empDataRow.createCell(24);
			XSSFCell bankaccdsc = empDataRow.createCell(25);
			XSSFCell accounttype = empDataRow.createCell(26);
			XSSFCell disbursaldate = empDataRow.createCell(27);
			XSSFCell statusdecision = empDataRow.createCell(28);
			XSSFCell remarks = empDataRow.createCell(29);
			XSSFCell status = empDataRow.createCell(30);
			XSSFCell bankrejection = empDataRow.createCell(31);
			XSSFCell uploadmode = empDataRow.createCell(32);
			XSSFCell spoolname = empDataRow.createCell(33);
			XSSFCell utrnnosequencenumber = empDataRow.createCell(34);
			XSSFCell productcode = empDataRow.createCell(35);
			XSSFCell productname = empDataRow.createCell(36);
			XSSFCell agentid = empDataRow.createCell(37);
			XSSFCell agentname = empDataRow.createCell(38);
			XSSFCell agentsurname = empDataRow.createCell(39);
			XSSFCell descr = empDataRow.createCell(40);
			XSSFCell finalremark = empDataRow.createCell(41);
			XSSFCell reprocessdate = empDataRow.createCell(42);

			date.setCellValue(transactionList.get(row - 1).getDate());
			clientid.setCellValue(transactionList.get(row - 1).getClientId());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			countif.setCellValue(transactionList.get(row - 1).getCountif());
			grossamount.setCellValue(transactionList.get(row - 1).getGrossAmount());
			netamt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsamt.setCellValue(transactionList.get(row - 1).getTdsAmt());
			reqntype.setCellValue(transactionList.get(row - 1).getReqnType());
			contractno.setCellValue(transactionList.get(row - 1).getContractNo());
			customername.setCellValue(transactionList.get(row - 1).getCustomerName());
			address.setCellValue(transactionList.get(row - 1).getAddress());
			address1.setCellValue(transactionList.get(row - 1).getAddress1());
			address2.setCellValue(transactionList.get(row - 1).getAddress2());
			city.setCellValue(transactionList.get(row - 1).getCity());
			state.setCellValue(transactionList.get(row - 1).getState());
			landmark.setCellValue(transactionList.get(row - 1).getLandmark());
			pincode.setCellValue(transactionList.get(row - 1).getPinCode());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			accountnumber.setCellValue(transactionList.get(row - 1).getAccountNumber());
			accountlength.setCellValue(transactionList.get(row - 1).getAccountLength());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			ifsclength.setCellValue(transactionList.get(row - 1).getIfscLength());
			micr.setCellValue(transactionList.get(row - 1).getMicr());
			bankname.setCellValue(transactionList.get(row - 1).getBankName());
			branchbankaddress.setCellValue(transactionList.get(row - 1).getBranchBankAddress());
			bankaccdsc.setCellValue(transactionList.get(row - 1).getBankAccDsc());
			accounttype.setCellValue(transactionList.get(row - 1).getAccountType());
			disbursaldate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			statusdecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			bankrejection.setCellValue(transactionList.get(row - 1).getBankRejection());
			uploadmode.setCellValue(transactionList.get(row - 1).getUploadMode());
			spoolname.setCellValue(transactionList.get(row - 1).getSpoolName());
			utrnnosequencenumber.setCellValue(transactionList.get(row - 1).getUtrnNoSequenceNumber());
			productcode.setCellValue(transactionList.get(row - 1).getProductCode());
			productname.setCellValue(transactionList.get(row - 1).getProductName());
			agentid.setCellValue(transactionList.get(row - 1).getAgentId());
			agentname.setCellValue(transactionList.get(row - 1).getAgentName());
			agentsurname.setCellValue(transactionList.get(row - 1).getAgentSurname());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			finalremark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			reprocessdate.setCellValue(transactionList.get(row - 1).getReprocessDate());

			date.setCellStyle(style1);
			clientid.setCellStyle(style1);
			prn.setCellStyle(style1);
			countif.setCellStyle(style1);
			grossamount.setCellStyle(style1);
			netamt.setCellStyle(style1);
			tdsamt.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			contractno.setCellStyle(style1);
			customername.setCellStyle(style1);
			address.setCellStyle(style1);
			address1.setCellStyle(style1);
			address2.setCellStyle(style1);
			city.setCellStyle(style1);
			state.setCellStyle(style1);
			landmark.setCellStyle(style1);
			pincode.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			accountnumber.setCellStyle(style1);
			accountlength.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			ifsclength.setCellStyle(style1);
			micr.setCellStyle(style1);
			bankname.setCellStyle(style1);
			branchbankaddress.setCellStyle(style1);
			bankaccdsc.setCellStyle(style1);
			accounttype.setCellStyle(style1);
			disbursaldate.setCellStyle(style1);
			status.setCellStyle(style1);
			remarks.setCellStyle(style1);
			status.setCellStyle(style1);
			bankrejection.setCellStyle(style1);
			uploadmode.setCellStyle(style1);
			spoolname.setCellStyle(style1);
			utrnnosequencenumber.setCellStyle(style1);
			productcode.setCellStyle(style1);
			productname.setCellStyle(style1);
			agentid.setCellStyle(style1);
			agentname.setCellStyle(style1);
			agentsurname.setCellStyle(style1);
			descr.setCellStyle(style1);
			finalremark.setCellStyle(style1);
			reprocessdate.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/NEFT-DC-ECSMasterConso_" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/NEFT-DC-ECSMasterConso_"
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
