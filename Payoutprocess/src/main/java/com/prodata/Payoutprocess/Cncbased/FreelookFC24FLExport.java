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
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;
@Service
public class FreelookFC24FLExport implements ExportProcessor {

	@Autowired
	FreelookRepo freelookRepo;
	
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
//		XSSFCell headerCell19 = rowHeader.createCell(18);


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


		headerCell1.setCellValue("ContractNo");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Mode OF Payment");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("FactoryHouse");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("AcountNo");
		headerCell6.setCellStyle(style);
		
		headerCell7.setCellValue("AccountType");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("NAME");
		headerCell8.setCellStyle(style);
		
		headerCell9.setCellValue("Stamp Duty");
		headerCell9.setCellStyle(style);
		
		headerCell10.setCellValue("Medical charges");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Amount");
		headerCell11.setCellStyle(style);
		
		headerCell12.setCellValue("Refund Amount");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Type");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("DispatchBy");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("BranchName");
		headerCell15.setCellStyle(style);
		
		headerCell16.setCellValue("Instructions");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("GMID");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("SAS code");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("SAS type");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("OwnerId");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("OLD_PRN");
		headerCell21.setCellStyle(style);
		
		
		List<FreelookModel> transactionList = freelookRepo.FC24FLExport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyno = empDataRow.createCell(0);
			XSSFCell paymentMode = empDataRow.createCell(1);
			XSSFCell factoryhouse = empDataRow.createCell(2);
			XSSFCell nmcode = empDataRow.createCell(3);
			XSSFCell ifsc = empDataRow.createCell(4);
			XSSFCell accountNumber = empDataRow.createCell(5);
			XSSFCell accounttype = empDataRow.createCell(6);
			XSSFCell customerFullName = empDataRow.createCell(7);
			XSSFCell stamp_duty = empDataRow.createCell(8);
			XSSFCell medical_charges = empDataRow.createCell(9);
			XSSFCell refund = empDataRow.createCell(10);
 			XSSFCell contractSuspence_amount = empDataRow.createCell(11);
			XSSFCell contractPolicy_status = empDataRow.createCell(12);
			XSSFCell dispatchBy = empDataRow.createCell(13);
			XSSFCell branch = empDataRow.createCell(14);
			XSSFCell instruction = empDataRow.createCell(15);
			XSSFCell callid = empDataRow.createCell(16);
			XSSFCell sasCode = empDataRow.createCell(17);
			XSSFCell sasType = empDataRow.createCell(18);
			XSSFCell clientId = empDataRow.createCell(19);
			XSSFCell oldifsc = empDataRow.createCell(20);

			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			factoryhouse.setCellValue(transactionList.get(row - 1).getFactoryhouse());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			accountNumber.setCellValue(transactionList.get(row - 1).getAccountNumber());
			accounttype.setCellValue(transactionList.get(row - 1).getAccounttype());
			customerFullName.setCellValue(transactionList.get(row - 1).getCustomerFullName());
			stamp_duty.setCellValue(transactionList.get(row - 1).getStampDuty());
			medical_charges.setCellValue(transactionList.get(row - 1).getMedicalCharges());
			contractSuspence_amount.setCellValue(transactionList.get(row - 1).getContractSuspence_amount());
			contractSuspence_amount.setCellValue(transactionList.get(row - 1).getContractSuspence_amount());
 			refund.setCellValue(transactionList.get(row - 1).getRefund());
			dispatchBy.setCellValue(transactionList.get(row - 1).getDispatchBy());
			branch.setCellValue(transactionList.get(row - 1).getBranch());
			instruction.setCellValue(transactionList.get(row - 1).getInstruction());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			sasCode.setCellValue(transactionList.get(row - 1).getSasCode());
			sasType.setCellValue(transactionList.get(row - 1).getSasType());
			clientId.setCellValue(transactionList.get(row - 1).getClientId());
			oldifsc.setCellValue(transactionList.get(row - 1).getMasterIFSC());
 
			policyno.setCellStyle(style1);
			paymentMode.setCellStyle(style1);
			factoryhouse.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			accountNumber.setCellStyle(style1);
			accounttype.setCellStyle(style1);
			customerFullName.setCellStyle(style1);
			stamp_duty.setCellStyle(style1);
			medical_charges.setCellStyle(style1);
			contractSuspence_amount.setCellStyle(style1);
			refund.setCellStyle(style1);
 			contractPolicy_status.setCellStyle(style1);
			dispatchBy.setCellStyle(style1);
			branch.setCellStyle(style1);
			instruction.setCellStyle(style1);
			callid.setCellStyle(style1);
			sasCode.setCellStyle(style1);
			sasType.setCellStyle(style1);
			clientId.setCellStyle(style1);
			oldifsc.setCellStyle(style1);
			 

		  
		  	}
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/Payment Creation FL File" + today + ".xlsx")) {
		
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/Payment Creation FL File" + today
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
