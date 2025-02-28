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
import com.prodata.Payoutprocess.model.Export_RegisterFile;
import com.prodata.Payoutprocess.model.Export_coiMisFile;
import com.prodata.Payoutprocess.repo.CoiMisRepo;
import com.prodata.Payoutprocess.repo.RegisterRepo;

@Service

public class COI_MIS_Export  implements ExportProcessor {

	@Autowired
	CoiMisRepo  coiMisRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell0 = rowHeader.createCell(0);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);
		XSSFCell headerCell4 = rowHeader.createCell(4);
		XSSFCell headerCell5 = rowHeader.createCell(5);
		XSSFCell headerCell6 = rowHeader.createCell(6);
		XSSFCell headerCell7 = rowHeader.createCell(7);
		XSSFCell headerCell8 = rowHeader.createCell(8);
		XSSFCell headerCell9 = rowHeader.createCell(9);
		XSSFCell headerCell10 = rowHeader.createCell(10);
		XSSFCell headerCell11 = rowHeader.createCell(11);
		XSSFCell headerCell12 = rowHeader.createCell(12);
		XSSFCell headerCell13 = rowHeader.createCell(13);
		XSSFCell headerCell14 = rowHeader.createCell(14);
		XSSFCell headerCell15 = rowHeader.createCell(15);
		XSSFCell headerCell16 = rowHeader.createCell(16);
		XSSFCell headerCell17 = rowHeader.createCell(17);
		XSSFCell headerCell18 = rowHeader.createCell(18);
		XSSFCell headerCell19 = rowHeader.createCell(19);
		XSSFCell headerCell20 = rowHeader.createCell(20);
		XSSFCell headerCell21 = rowHeader.createCell(21);
		XSSFCell headerCell22 = rowHeader.createCell(22);
		XSSFCell headerCell23 = rowHeader.createCell(23);
		XSSFCell headerCell24 = rowHeader.createCell(24);
		XSSFCell headerCell25 = rowHeader.createCell(25);
		XSSFCell headerCell26 = rowHeader.createCell(26); 
 		 

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell0.setCellValue("Auth Date");
		headerCell0.setCellStyle(style1);

		headerCell1.setCellValue("Due Date");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("Policy No.");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("App No.");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("Client No.");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("Owner/Beneficiary Name");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("Assignee Name");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Amount");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Mode");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Type");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Bifurcation");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Product Code");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Product Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("PRN");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("Payee Name");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("Reprocess Prn");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("Reason");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("Payee Name");
		headerCell17.setCellStyle(style1);

		headerCell18.setCellValue("Account No.");
		headerCell18.setCellStyle(style1);

		headerCell19.setCellValue("IFSC");
		headerCell19.setCellStyle(style1);

		headerCell20.setCellValue("Beneficiary name as per bank");
		headerCell20.setCellStyle(style1);

		headerCell21.setCellValue("1rs Status");
		headerCell21.setCellStyle(style1);

		headerCell22.setCellValue("Remark");
		headerCell22.setCellStyle(style1);

		headerCell23.setCellValue("Status");
		headerCell23.setCellStyle(style1);

		headerCell24.setCellValue("Final Remark");
		headerCell24.setCellStyle(style1);

		headerCell25.setCellValue("Hold Reason");
		headerCell25.setCellStyle(style1);

		headerCell26.setCellValue("Actioned By");
		headerCell26.setCellStyle(style1);

	  		List<Export_coiMisFile> transactionList = coiMisRepo.CoiMisMasterExportOKCase(startdate,
				enddate);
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
			XSSFCell payeeName2 = empDataRow.createCell(17); // Second occurrence of Payee Name
			XSSFCell accountNo = empDataRow.createCell(18);
			XSSFCell ifsc = empDataRow.createCell(19);
			XSSFCell beneficiaryNameAsPerBank = empDataRow.createCell(20);
			XSSFCell oneRsStatus = empDataRow.createCell(21);
			XSSFCell remark = empDataRow.createCell(22);
			XSSFCell status = empDataRow.createCell(23);
			XSSFCell finalRemark = empDataRow.createCell(24);
			XSSFCell holdReason = empDataRow.createCell(25);
			XSSFCell actionedBy = empDataRow.createCell(26);


			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			dueDate.setCellValue(transactionList.get(row - 1).getDueDate());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			appNo.setCellValue(transactionList.get(row - 1).getAppNo());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			ownerBeneficiaryName.setCellValue(transactionList.get(row - 1).getOwnerBeneficiaryName());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName());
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
			payeeName2.setCellValue(transactionList.get(row - 1).getPayeeName2());  
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			beneficiaryNameAsPerBank.setCellValue(transactionList.get(row - 1).getBeneficiaryNameAsPerBank());
			oneRsStatus.setCellValue(transactionList.get(row - 1).getOneRsStatus());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			holdReason.setCellValue(transactionList.get(row - 1).getHoldReason());
			actionedBy.setCellValue(transactionList.get(row - 1).getActionedBy());

			 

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
			payeeName2.setCellStyle(style1); 
			accountNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			beneficiaryNameAsPerBank.setCellStyle(style1);
			oneRsStatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			status.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			holdReason.setCellStyle(style1);
			actionedBy.setCellStyle(style1);

		 
		}
 

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Coi_Mis_Export_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Coi_Mis_Export_" + today + ".xlsx";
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
