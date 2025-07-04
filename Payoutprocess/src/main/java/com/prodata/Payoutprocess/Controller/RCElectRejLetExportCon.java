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
import org.apache.poi.ss.usermodel.HorizontalAlignment;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.RCElecRejService;
import com.prodata.Payoutprocess.model.PbModel;
import com.prodata.Payoutprocess.model.RcBankRejModel;
import com.prodata.Payoutprocess.repo.RCBankRejRepo;

@Service
public class RCElectRejLetExportCon implements ExportProcessor {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	RCBankRejRepo bankRejRepo;
	
	int prorow=0;
	
	
private void 	  disbursalStatus(XSSFWorkbook workbook,XSSFSheet sheet1){
		 
	  prorow=0;
	  
	  
	  String smsCount=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_RCBankRejBasefile] where finalRemark='SMS Sent'", String.class);
	  
	  String comnotsentCount=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_RCBankRejBasefile] where finalRemark='Communication Not Sent'", String.class);
	  
	  String total=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_RCBankRejBasefile] WHERE finalRemark IN ('SMS Sent', 'Communication Not Sent')", String.class);

			  
		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		XSSFCell headerCell02 = rowHeader01.createCell(1);

		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell03 = rowHeader02.createCell(0);
		XSSFCell headerCell04 = rowHeader02.createCell(1);
	
		XSSFRow rowHeader03 = sheet1.createRow(++prorow);
		XSSFCell headerCell05 = rowHeader03.createCell(0);
		XSSFCell headerCell06 = rowHeader03.createCell(1);
	
		XSSFRow rowHeader04 = sheet1.createRow(++prorow);
		XSSFCell headerCell07 = rowHeader04.createCell(0);
		XSSFCell headerCell08 = rowHeader04.createCell(1);
	
	  

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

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

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		
		
		
		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);
		
		XSSFCellStyle styleRighAligngt = workbook.createCellStyle();
		styleRighAligngt.setFont(font31);
		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
		styleRighAligngt.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		styleRighAligngt.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAligngt.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
		styleRighAligngt.setBorderTop(BorderStyle.THIN);
		styleRighAligngt.setBorderBottom(BorderStyle.THIN);
		styleRighAligngt.setBorderRight(BorderStyle.THIN);
		styleRighAligngt.setBorderLeft(BorderStyle.THIN);

		headerCell01.setCellValue("Row Labels");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Count of Final Remark");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("SMS Sent");
		headerCell03.setCellStyle(style31);

		headerCell04.setCellValue(smsCount);
		headerCell04.setCellStyle(style31);

		headerCell05.setCellValue("Communication not sent");
		headerCell05.setCellStyle(style31);

		headerCell06.setCellValue(comnotsentCount);
		headerCell06.setCellStyle(style31);

		headerCell07.setCellValue("Grand Total");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue(total);
		headerCell08.setCellStyle(style30);


	

		

}

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet1 = workbook.createSheet("Summary");

		  disbursalStatus(workbook, sheet1);

		XSSFSheet sheet = workbook.createSheet("Rejection_Letter");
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

		XSSFFont font = workbook.createFont();
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Mulish SemiBold");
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

		headerCell1.setCellValue("SR NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Date of Printing");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN NO.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Contract_No");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("App_No");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("PaymentAmount");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Bank Account Number");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Name of Bank");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("PaymentType");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Reason quoted by your bank");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Status");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Rejection Reason");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("ReleaseDate");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("ProductCode");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("ProductName");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Payee_Salutation");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Payee First Name");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Payee Last Name");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Name of Account Holder");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Addr1");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Addr2");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Addr3");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Landmark");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Addr4");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Addr5");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Pincode");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Mobile No");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("UINNumber");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Eligible Criteria");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("SMS Remark");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("SMS Sent Date");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Final Remark");
		headerCell32.setCellStyle(style);

		List<RcBankRejModel> transactionList = bankRejRepo.BankRejMis(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell srNo = empDataRow.createCell(0);
			XSSFCell dateOfPrinting = empDataRow.createCell(1);
			XSSFCell prnNo = empDataRow.createCell(2);
			XSSFCell contractNo = empDataRow.createCell(3);
            XSSFCell appNo = empDataRow.createCell(4);
			XSSFCell paymentAmount = empDataRow.createCell(5);
			XSSFCell bankAccountNumber = empDataRow.createCell(6);
			XSSFCell nameOfBank = empDataRow.createCell(7);
			XSSFCell paymentType = empDataRow.createCell(8);
			XSSFCell reasonQuotedByYourBank = empDataRow.createCell(9);
			XSSFCell status = empDataRow.createCell(10);
			XSSFCell rejectionReason = empDataRow.createCell(11);
			XSSFCell releaseDate = empDataRow.createCell(12);
			XSSFCell productCode = empDataRow.createCell(13);
			XSSFCell productName = empDataRow.createCell(14);
			XSSFCell payeeSalutation = empDataRow.createCell(15);
			XSSFCell payeeFirstName = empDataRow.createCell(16);
			XSSFCell payeeLastName = empDataRow.createCell(17);
			XSSFCell nameOfAccountHolder = empDataRow.createCell(18);
			XSSFCell addr1 = empDataRow.createCell(19);
			XSSFCell addr2 = empDataRow.createCell(20);
			XSSFCell addr3 = empDataRow.createCell(21);
			XSSFCell landmark = empDataRow.createCell(22);
			XSSFCell addr4 = empDataRow.createCell(23);
			XSSFCell addr5 = empDataRow.createCell(24);
			XSSFCell pincode = empDataRow.createCell(25);
			XSSFCell mobileNo = empDataRow.createCell(26);
			XSSFCell uinNumber = empDataRow.createCell(27);
			XSSFCell eligibleCriteria = empDataRow.createCell(28);
			XSSFCell smsRemark = empDataRow.createCell(29);
			XSSFCell smsSentDate = empDataRow.createCell(30);
			XSSFCell finalRemark = empDataRow.createCell(31);

			
			srNo.setCellValue(transactionList.get(row - 1).getSrNo() == null
					|| transactionList.get(row - 1).getSrNo().equals("") ? "#NA"
							: transactionList.get(row - 1).getSrNo());
			dateOfPrinting.setCellValue(transactionList.get(row - 1).getDateOfPrinting() == null
					|| transactionList.get(row - 1).getDateOfPrinting().equals("") ? "#NA"
							: transactionList.get(row - 1).getDateOfPrinting());
			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo() == null
					|| transactionList.get(row - 1).getPrnNo().equals("") ? "#NA"
							: transactionList.get(row - 1).getPrnNo());
			contractNo.setCellValue(transactionList.get(row - 1).getContractNo() == null
					|| transactionList.get(row - 1).getContractNo().equals("") ? "#NA"
							: transactionList.get(row - 1).getContractNo());
			appNo.setCellValue(transactionList.get(row - 1).getAppNo() == null
					|| transactionList.get(row - 1).getAppNo().equals("") ? "#NA"
							: transactionList.get(row - 1).getAppNo());
			
			paymentAmount.setCellValue(transactionList.get(row - 1).getPaymentAmount() == null
					|| transactionList.get(row - 1).getPaymentAmount().equals("") ? "#NA"
							: transactionList.get(row - 1).getPaymentAmount());
			bankAccountNumber.setCellValue(transactionList.get(row - 1).getBankAccountNumber() == null
					|| transactionList.get(row - 1).getBankAccountNumber().equals("") ? "#NA"
							: transactionList.get(row - 1).getBankAccountNumber());
			nameOfBank.setCellValue(transactionList.get(row - 1).getNameOfBank() == null
					|| transactionList.get(row - 1).getNameOfBank().equals("") ? "#NA"
							: transactionList.get(row - 1).getNameOfBank());
			paymentType.setCellValue(transactionList.get(row - 1).getPaymentType() == null
					|| transactionList.get(row - 1).getPaymentType().equals("") ? "#NA"
							: transactionList.get(row - 1).getPaymentType());
			reasonQuotedByYourBank.setCellValue(transactionList.get(row - 1).getReasonQuotedByYourBank() == null
					|| transactionList.get(row - 1).getReasonQuotedByYourBank().equals("") ? "#NA"
							: transactionList.get(row - 1).getReasonQuotedByYourBank());
			

			 status.setCellValue(transactionList.get(row - 1).getStatus() == null
					|| transactionList.get(row - 1).getStatus().equals("") ? "#NA"
							: transactionList.get(row - 1).getStatus());
			 rejectionReason.setCellValue(transactionList.get(row - 1).getRejectionReason() == null
					|| transactionList.get(row - 1).getRejectionReason().equals("") ? "#NA"
							: transactionList.get(row - 1).getRejectionReason());
			 releaseDate.setCellValue(
					transactionList.get(row - 1).getReleaseDate() == null || transactionList.get(row - 1).getReleaseDate().equals("")
							? "#NA"
							: transactionList.get(row - 1).getReleaseDate());
			 productCode.setCellValue(
					transactionList.get(row - 1).getProductCode() == null || transactionList.get(row - 1).getProductCode().equals("")
							? "#NA"
							: transactionList.get(row - 1).getProductCode());
			 productName.setCellValue(transactionList.get(row - 1).getProductName() == null
					|| transactionList.get(row - 1).getProductName().equals("") ? "#NA"
							: transactionList.get(row - 1).getProductName());

			 payeeSalutation.setCellValue(transactionList.get(row - 1).getPayeeSalutation() == null
					|| transactionList.get(row - 1).getPayeeSalutation().equals("") ? "#NA"
							: transactionList.get(row - 1).getPayeeSalutation());
			
			 payeeFirstName.setCellValue(transactionList.get(row - 1).getPayeeFirstName() == null
				        || transactionList.get(row - 1).getPayeeFirstName().equals("") ? "#NA"
				        : transactionList.get(row - 1).getPayeeFirstName());

				payeeLastName.setCellValue(transactionList.get(row - 1).getPayeeLastName() == null
				        || transactionList.get(row - 1).getPayeeLastName().equals("") ? "#NA"
				        : transactionList.get(row - 1).getPayeeLastName());

				nameOfAccountHolder.setCellValue(transactionList.get(row - 1).getNameOfAccountHolder() == null
				        || transactionList.get(row - 1).getNameOfAccountHolder().equals("") ? "#NA"
				        : transactionList.get(row - 1).getNameOfAccountHolder());

				addr1.setCellValue(transactionList.get(row - 1).getAddr1() == null
				        || transactionList.get(row - 1).getAddr1().equals("") ? "#NA"
				        : transactionList.get(row - 1).getAddr1());

				addr2.setCellValue(transactionList.get(row - 1).getAddr2() == null
				        || transactionList.get(row - 1).getAddr2().equals("") ? "#NA"
				        : transactionList.get(row - 1).getAddr2());

				addr3.setCellValue(transactionList.get(row - 1).getAddr3() == null
				        || transactionList.get(row - 1).getAddr3().equals("") ? "#NA"
				        : transactionList.get(row - 1).getAddr3());

				landmark.setCellValue(transactionList.get(row - 1).getLandmark() == null
				        || transactionList.get(row - 1).getLandmark().equals("") ? "#NA"
				        : transactionList.get(row - 1).getLandmark());

				addr4.setCellValue(transactionList.get(row - 1).getAddr4() == null
				        || transactionList.get(row - 1).getAddr4().equals("") ? "#NA"
				        : transactionList.get(row - 1).getAddr4());

				addr5.setCellValue(transactionList.get(row - 1).getAddr5() == null
				        || transactionList.get(row - 1).getAddr5().equals("") ? "#NA"
				        : transactionList.get(row - 1).getAddr5());

				pincode.setCellValue(transactionList.get(row - 1).getPincode() == null
				        || transactionList.get(row - 1).getPincode().equals("") ? "#NA"
				        : transactionList.get(row - 1).getPincode());

				mobileNo.setCellValue(transactionList.get(row - 1).getMobileNo() == null
				        || transactionList.get(row - 1).getMobileNo().equals("") ? "#NA"
				        : transactionList.get(row - 1).getMobileNo());

				uinNumber.setCellValue(transactionList.get(row - 1).getUinNumber() == null
				        || transactionList.get(row - 1).getUinNumber().equals("") ? "#NA"
				        : transactionList.get(row - 1).getUinNumber());

				eligibleCriteria.setCellValue(transactionList.get(row - 1).getEligibleCriteria() == null
				        || transactionList.get(row - 1).getEligibleCriteria().equals("") ? "#NA"
				        : transactionList.get(row - 1).getEligibleCriteria());

				smsRemark.setCellValue(transactionList.get(row - 1).getSmsRemark() == null
				        || transactionList.get(row - 1).getSmsRemark().equals("") ? "#NA"
				        : transactionList.get(row - 1).getSmsRemark());

				smsSentDate.setCellValue(transactionList.get(row - 1).getSmsSentDate() == null
				        || transactionList.get(row - 1).getSmsSentDate().equals("") ? "#NA"
				        : transactionList.get(row - 1).getSmsSentDate());

				finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark() == null
				        || transactionList.get(row - 1).getFinalRemark().equals("") ? "#NA"
				        : transactionList.get(row - 1).getFinalRemark());
			 
				srNo.setCellStyle(style1);
				dateOfPrinting.setCellStyle(style1);
				prnNo.setCellStyle(style1);
				contractNo.setCellStyle(style1);
				appNo.setCellStyle(style1);
				paymentAmount.setCellStyle(style1);
				bankAccountNumber.setCellStyle(style1);
				nameOfBank.setCellStyle(style1);
				paymentType.setCellStyle(style1);
				reasonQuotedByYourBank.setCellStyle(style1);
				status.setCellStyle(style1);
				rejectionReason.setCellStyle(style1);
				releaseDate.setCellStyle(style1);
				productCode.setCellStyle(style1);
				productName.setCellStyle(style1);
				payeeSalutation.setCellStyle(style1);
				payeeFirstName.setCellStyle(style1);
				payeeLastName.setCellStyle(style1);
				nameOfAccountHolder.setCellStyle(style1);
				addr1.setCellStyle(style1);
				addr2.setCellStyle(style1);
				addr3.setCellStyle(style1);
				landmark.setCellStyle(style1);
				addr4.setCellStyle(style1);
				addr5.setCellStyle(style1);
				pincode.setCellStyle(style1);
				mobileNo.setCellStyle(style1);
				uinNumber.setCellStyle(style1);
				eligibleCriteria.setCellStyle(style1);
				smsRemark.setCellStyle(style1);
				smsSentDate.setCellStyle(style1);
				finalRemark.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/Communication Recon Automation/Bank Rejection Recon/Output/Electronic_Rejection_Letter" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/Communication Recon Automation/Bank Rejection Recon/Output/Electronic_Rejection_Letter" + today + ".xlsx";
			File file = new File(fileName);
			// System.out.println("file name is............. " + file);
			String filename = file.toString();
			// System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
