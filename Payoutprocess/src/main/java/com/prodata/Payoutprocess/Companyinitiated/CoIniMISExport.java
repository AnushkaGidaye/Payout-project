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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.CoIniModel;
import com.prodata.Payoutprocess.repo.CoInitedRepo;

@Service
public class CoIniMISExport implements ExportProcessor {
	
	@Autowired
	CoInitedRepo coInitedRepo;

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

		headerCell1.setCellValue("Auth Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Due date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Policy No.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("App No.");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Clinet No.");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Owner/Beneficiary Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Assignee Name");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Amount");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Mode");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Bifurcation");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Product Code");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Product Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("PRN");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Payee Name");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Reprocess Prn");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Reason");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Payee Name");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Account No.");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("IFSC");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Beneficiary name as per bank");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("1rs Status");
		headerCell22.setCellStyle(style);
		
		headerCell23.setCellValue("Remark");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Status");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Final remark");
		headerCell25.setCellStyle(style);
		

		headerCell24.setCellValue("Hold Reason");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Actioned by");
		headerCell25.setCellStyle(style);




		List<CoIniModel> transactionList = coInitedRepo.coIniMISExportfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell authDate = empDataRow.createCell(0);
			XSSFCell dueDate = empDataRow.createCell(1);
			XSSFCell policyNo = empDataRow.createCell(2);
			XSSFCell appNo = empDataRow.createCell(3);
			XSSFCell clientNo = empDataRow.createCell(4);
			XSSFCell ownerBeneficiaryName = empDataRow.createCell(5);
			XSSFCell assigneeName = empDataRow.createCell(6);
			XSSFCell amount = empDataRow.createCell(7);
			XSSFCell mode = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell bifurcation = empDataRow.createCell(10);
			XSSFCell productCode = empDataRow.createCell(11);
			XSSFCell productName = empDataRow.createCell(12);
			XSSFCell prn = empDataRow.createCell(13);
			XSSFCell payeeName = empDataRow.createCell(14);
			XSSFCell reprocessPrn = empDataRow.createCell(15);
			XSSFCell reason = empDataRow.createCell(16);
			XSSFCell payeeName2 = empDataRow.createCell(17);
			XSSFCell accountNo = empDataRow.createCell(18);
			XSSFCell ifsc = empDataRow.createCell(19);
			XSSFCell beneficiaryNameAsPerBank = empDataRow.createCell(20);
			XSSFCell rsStatus = empDataRow.createCell(21);
			XSSFCell remark = empDataRow.createCell(22);
			XSSFCell status = empDataRow.createCell(23);
			XSSFCell finalRemark = empDataRow.createCell(24);
			XSSFCell holdReason = empDataRow.createCell(25);
			XSSFCell actionedBy = empDataRow.createCell(26);


			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			dueDate.setCellValue(transactionList.get(row - 1).getDueDate()==null || transactionList.get(row - 1).getDueDate().equals("") ? "NA":transactionList.get(row - 1).getDueDate());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			appNo.setCellValue(transactionList.get(row - 1).getAppNo());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			ownerBeneficiaryName.setCellValue(transactionList.get(row - 1).getOwnerBeneficiaryName());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName()==null || transactionList.get(row - 1).getAssigneeName().equals("") ? "NA":transactionList.get(row - 1).getAssigneeName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			type.setCellValue(transactionList.get(row - 1).getType());
			bifurcation.setCellValue(transactionList.get(row - 1).getBifurcation());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			productName.setCellValue(transactionList.get(row - 1).getProductName());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			payeeName.setCellValue(transactionList.get(row - 1).getPayeeName());
			reprocessPrn.setCellValue(transactionList.get(row - 1).getReprocessPrn());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo()== null || transactionList.get(row - 1).getAccountNo().equals("") ? "NA":transactionList.get(row - 1).getAccountNo());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc()== null || transactionList.get(row - 1).getIfsc().equals("") ? "NA":transactionList.get(row - 1).getIfsc());
			beneficiaryNameAsPerBank.setCellValue(transactionList.get(row - 1).getBeneficiaryNameAsPerBank() == null || transactionList.get(row - 1).getBeneficiaryNameAsPerBank().equals("") ? "NA":transactionList.get(row - 1).getBeneficiaryNameAsPerBank());
			rsStatus.setCellValue(transactionList.get(row - 1).getRsStatus()== null || transactionList.get(row - 1).getRsStatus().equals("") ? "NA":transactionList.get(row - 1).getRsStatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark()== null || transactionList.get(row - 1).getRemark().equals("") ? "NA":transactionList.get(row - 1).getRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus()== null || transactionList.get(row - 1).getStatus().equals("") ? "NA":transactionList.get(row - 1).getStatus());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			holdReason.setCellValue(transactionList.get(row - 1).getHoldReason()== null || transactionList.get(row - 1).getHoldReason().equals("") ? "NA":transactionList.get(row - 1).getHoldReason());
			actionedBy.setCellValue(transactionList.get(row - 1).getActionedBy()== null || transactionList.get(row - 1).getActionedBy().equals("") ? "NA":transactionList.get(row - 1).getActionedBy());

			
			authDate.setCellStyle(style1);
			dueDate.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			appNo.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			ownerBeneficiaryName.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			amount.setCellStyle(style1);
			mode.setCellStyle(style1);
			type.setCellStyle(style1);
			bifurcation.setCellStyle(style1);
			productCode.setCellStyle(style1);
			productName.setCellStyle(style1);
			prn.setCellStyle(style1);
			payeeName.setCellStyle(style1);
			reprocessPrn.setCellStyle(style1);
			reason.setCellStyle(style1);
			accountNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			beneficiaryNameAsPerBank.setCellStyle(style1);
			rsStatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			status.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			holdReason.setCellStyle(style1);
			actionedBy.setCellStyle(style1);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ReversalReprocessAutomation/CoInitiedMISExport" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "//192.168.6.211//upload/ReversalReprocessAutomation/CoInitiedMISExport" + today
					+ ".xlsx";
			File file = new File(fileName);
			System.out.println("file name is............. " + file);
			String filename = file.toString();
			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}


	}

}
