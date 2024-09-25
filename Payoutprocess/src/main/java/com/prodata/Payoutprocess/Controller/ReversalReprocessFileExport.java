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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.AssigneeAttachedCPDELEIPRUModel;
import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;
import com.prodata.Payoutprocess.repo.ReversalExport;

@Service
public class ReversalReprocessFileExport implements ReversalExport {

	@Autowired
	ReprocessReversalRepo reprocessReversalRepo;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,
			String ownership) throws IOException {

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
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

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

		headerCell1.setCellValue("Spool Date");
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

		headerCell7.setCellValue("Client ID");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Payment Type");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Product Code");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Decision Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Reprocess Request Date");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Vendor");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("DESCR");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("OWNERSHIP");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Final Remark");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Till date");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Ageing");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Aging Tat");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("New PRN");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("PRN Auth date");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Reprocess pending Reason");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Final Reprocess status");
		headerCell22.setCellStyle(style);


		List<ReversalReprocessModel> transactionList = reprocessReversalRepo.reversalReprocessExportfile(startdate,
				enddate ,ownership);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell spoolDate = empDataRow.createCell(0);
			XSSFCell customerName = empDataRow.createCell(1);
			XSSFCell prnNO = empDataRow.createCell(2);
			XSSFCell mode = empDataRow.createCell(3);
			XSSFCell policyNo = empDataRow.createCell(4);
			XSSFCell amount = empDataRow.createCell(5);
			XSSFCell clientID = empDataRow.createCell(6);
			XSSFCell paymentType = empDataRow.createCell(7);
			XSSFCell productCode = empDataRow.createCell(8);
			XSSFCell decisionReason = empDataRow.createCell(9);
			XSSFCell reprocessRequestDate = empDataRow.createCell(10);
			XSSFCell vendor = empDataRow.createCell(11);
			XSSFCell dESCR = empDataRow.createCell(12);
			XSSFCell ownership1 = empDataRow.createCell(13);
			XSSFCell finalRemark = empDataRow.createCell(14);
			XSSFCell tillDate = empDataRow.createCell(15);
			XSSFCell ageing = empDataRow.createCell(16);
			XSSFCell agingTat = empDataRow.createCell(17);
			XSSFCell newPRN = empDataRow.createCell(18);
			XSSFCell prnAuthDate = empDataRow.createCell(19);
			XSSFCell reprocessPendingReason = empDataRow.createCell(20);
			XSSFCell finalReprocessStatus = empDataRow.createCell(21);


			spoolDate.setCellValue(transactionList.get(row - 1).getSpoolDate());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			prnNO.setCellValue(transactionList.get(row - 1).getPrnNO());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			clientID.setCellValue(transactionList.get(row - 1).getClientID());
			paymentType.setCellValue(transactionList.get(row - 1).getPaymentType());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			decisionReason.setCellValue(transactionList.get(row - 1).getDecisionReason());
			reprocessRequestDate.setCellValue(transactionList.get(row - 1).getReprocessRequestDate());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			dESCR.setCellValue(transactionList.get(row - 1).getdESCR());
			ownership1.setCellValue(transactionList.get(row - 1).getOwnership());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			tillDate.setCellValue(transactionList.get(row - 1).getTillDate());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			agingTat.setCellValue(transactionList.get(row - 1).getAgingTat());
			newPRN.setCellValue(transactionList.get(row - 1).getNewPRN());
			prnAuthDate.setCellValue(transactionList.get(row - 1).getPrnAuthDate());
			reprocessPendingReason.setCellValue(transactionList.get(row - 1).getReprocessPendingReason());
			finalReprocessStatus.setCellValue(transactionList.get(row - 1).getFinalReprocessStatus());

			spoolDate.setCellStyle(style1);
			customerName.setCellStyle(style1);
			prnNO.setCellStyle(style1);
			mode.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			amount.setCellStyle(style1);
			clientID.setCellStyle(style1);
			paymentType.setCellStyle(style1);
			productCode.setCellStyle(style1);
			decisionReason.setCellStyle(style1);
			reprocessRequestDate.setCellStyle(style1);
			vendor.setCellStyle(style1);
			dESCR.setCellStyle(style1);
			ownership1.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			tillDate.setCellStyle(style1);
			ageing.setCellStyle(style1);
			agingTat.setCellStyle(style1);
			newPRN.setCellStyle(style1);
			prnAuthDate.setCellStyle(style1);
			reprocessPendingReason.setCellStyle(style1);
			finalReprocessStatus.setCellStyle(style1);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today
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
