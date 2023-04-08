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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_SamplingFile;

@Service
public class SamplingProductivity_Export implements ExportProcessor {

	@Autowired
	BaseFileExportService companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Prcess Cases");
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

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("Application Number");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("Payment Mode");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("Account Number");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("Ifsc Code");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("Micr Code");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Bank Name");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Branch Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Cust Full Name");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Client Number");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Final Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = companyinitiateexportservice.productivity(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell applicationNo = empDataRow.createCell(1);
			XSSFCell paymentMode = empDataRow.createCell(2);
			XSSFCell bankAccNo = empDataRow.createCell(3);
			XSSFCell ifscCode = empDataRow.createCell(4);
			XSSFCell micrCode = empDataRow.createCell(5);
			XSSFCell bankName = empDataRow.createCell(6);
			XSSFCell branchName = empDataRow.createCell(7);
			XSSFCell custFullName = empDataRow.createCell(8);
			XSSFCell clientNumber = empDataRow.createCell(9);
			XSSFCell finalRemarks = empDataRow.createCell(10);
			XSSFCell processByName = empDataRow.createCell(11);
			XSSFCell processByDate = empDataRow.createCell(12);

			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList.get(row - 1).getMicrCode());
			bankName.setCellValue(transactionList.get(row - 1).getBankName());
			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
			finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
			processByName.setCellValue(transactionList.get(row - 1).getProcessByName());
			processByDate.setCellValue(transactionList.get(row - 1).getProcessByDate());

			contractNo.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			paymentMode.setCellStyle(style1);
			bankAccNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			micrCode.setCellStyle(style1);
			bankName.setCellStyle(style1);
			branchName.setCellStyle(style1);
			custFullName.setCellStyle(style1);
			clientNumber.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			processByName.setCellStyle(style1);
			processByDate.setCellStyle(style1);

		}
		
//		XSSFSheet sheet = workbook.createSheet("Prcess Cases");
//		XSSFRow rowHeader = sheet.createRow(0);
//		XSSFCell headerCell1 = rowHeader.createCell(0);
//		XSSFCell headerCell2 = rowHeader.createCell(1);
//		XSSFCell headerCell3 = rowHeader.createCell(2);
//		XSSFCell headerCell4 = rowHeader.createCell(3);
//		XSSFCell headerCell5 = rowHeader.createCell(4);
//		XSSFCell headerCell6 = rowHeader.createCell(5);
//		XSSFCell headerCell7 = rowHeader.createCell(6);
//		XSSFCell headerCell8 = rowHeader.createCell(7);
//		XSSFCell headerCell9 = rowHeader.createCell(8);
//		XSSFCell headerCell10 = rowHeader.createCell(9);
//		XSSFCell headerCell11 = rowHeader.createCell(10);
//		XSSFCell headerCell12 = rowHeader.createCell(11);
//		XSSFCell headerCell13 = rowHeader.createCell(12);
//
//		XSSFFont font = workbook.createFont();
//		font.setFontName("Calibri");
//		font.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt2 = workbook.createDataFormat();
//		CellStyle cellStyle = workbook.createCellStyle();
//		cellStyle.setDataFormat(fmt2.getFormat("@"));
//
//		XSSFCellStyle style1 = workbook.createCellStyle();
//		style1.setFont(font);
//		style1.setDataFormat(fmt2.getFormat("@"));
//		style1.setBorderTop(BorderStyle.THIN);
//		style1.setBorderBottom(BorderStyle.THIN);
//		style1.setBorderRight(BorderStyle.THIN);
//		style1.setBorderLeft(BorderStyle.THIN);
//
//		headerCell1.setCellValue("Policy No");
//		headerCell1.setCellStyle(style1);
//
//		headerCell2.setCellValue("Application Number");
//		headerCell2.setCellStyle(style1);
//
//		headerCell3.setCellValue("Payment Mode");
//		headerCell3.setCellStyle(style1);
//
//		headerCell4.setCellValue("Account Number");
//		headerCell4.setCellStyle(style1);
//
//		headerCell5.setCellValue("Ifsc Code");
//		headerCell5.setCellStyle(style1);
//
//		headerCell6.setCellValue("Micr Code");
//		headerCell6.setCellStyle(style1);
//
//		headerCell7.setCellValue("Bank Name");
//		headerCell7.setCellStyle(style1);
//
//		headerCell8.setCellValue("Branch Name");
//		headerCell8.setCellStyle(style1);
//
//		headerCell9.setCellValue("Cust Full Name");
//		headerCell9.setCellStyle(style1);
//
//		headerCell10.setCellValue("Client Number");
//		headerCell10.setCellStyle(style1);
//
//		headerCell11.setCellValue("Final Remarks");
//		headerCell11.setCellStyle(style1);
//
//		headerCell12.setCellValue("Sampler Name");
//		headerCell12.setCellStyle(style1);
//
//		headerCell13.setCellValue("Sampling Date");
//		headerCell13.setCellStyle(style1);
//
//		List<Export_SamplingFile> transactionList = companyinitiateexportservice.productivity(startdate, enddate);
//		for (int row = 1; row <= transactionList.size(); row++) {
//			XSSFRow empDataRow = sheet.createRow(row);
//
//			XSSFCell contractNo = empDataRow.createCell(0);
//			XSSFCell applicationNo = empDataRow.createCell(1);
//			XSSFCell paymentMode = empDataRow.createCell(2);
//			XSSFCell bankAccNo = empDataRow.createCell(3);
//			XSSFCell ifscCode = empDataRow.createCell(4);
//			XSSFCell micrCode = empDataRow.createCell(5);
//			XSSFCell bankName = empDataRow.createCell(6);
//			XSSFCell branchName = empDataRow.createCell(7);
//			XSSFCell custFullName = empDataRow.createCell(8);
//			XSSFCell clientNumber = empDataRow.createCell(9);
//			XSSFCell finalRemarks = empDataRow.createCell(10);
//			XSSFCell processByName = empDataRow.createCell(11);
//			XSSFCell processByDate = empDataRow.createCell(12);
//
//			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
//			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
//			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
//			bankAccNo.setCellValue(transactionList.get(row - 1).getBankAccNo());
//			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
//			micrCode.setCellValue(transactionList.get(row - 1).getMicrCode());
//			bankName.setCellValue(transactionList.get(row - 1).getBankName());
//			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
//			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
//			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
//			finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
//			processByName.setCellValue(transactionList.get(row - 1).getProcessByName());
//			processByDate.setCellValue(transactionList.get(row - 1).getProcessByDate());
//
//			contractNo.setCellStyle(style1);
//			applicationNo.setCellStyle(style1);
//			paymentMode.setCellStyle(style1);
//			bankAccNo.setCellStyle(style1);
//			ifscCode.setCellStyle(style1);
//			micrCode.setCellStyle(style1);
//			bankName.setCellStyle(style1);
//			branchName.setCellStyle(style1);
//			custFullName.setCellStyle(style1);
//			clientNumber.setCellStyle(style1);
//			finalRemarks.setCellStyle(style1);
//			processByName.setCellStyle(style1);
//			processByDate.setCellStyle(style1);
//
//		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/Payout/Coinitiated Export/Re1 Cordys/Re1UploadSampleFile" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/Payout/Coinitiated Export/Re1 Cordys/Re1UploadSampleFile" + today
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
