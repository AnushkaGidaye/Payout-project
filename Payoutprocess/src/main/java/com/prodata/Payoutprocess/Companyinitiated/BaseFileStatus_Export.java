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
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.model.Export_SamplingFile;

@Controller
@RequestMapping("/statusExportBaseFile")
public class BaseFileStatus_Export {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@GetMapping("/okToProcessExport")
	public ResponseEntity<InputStreamResource> okToProcessExport() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Ok To Process One Rs");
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

		headerCell6.setCellValue("Nm Code");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Bank Name");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Branch Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Cust Full Name");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Client Number");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.okToProcessStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Ok TO PROCESS_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Ok TO PROCESS_" + today + ".xlsx";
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

	@GetMapping("/chekingDone")
	public ResponseEntity<InputStreamResource> chekingDone() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Process Cases");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.CheckingOkCases();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		XSSFSheet sheet1 = workbook.createSheet("Discrepancy Cases");
		XSSFRow rowHeader1 = sheet1.createRow(0);
		XSSFCell headerCell14 = rowHeader1.createCell(0);
		XSSFCell headerCell15 = rowHeader1.createCell(1);
		XSSFCell headerCell16 = rowHeader1.createCell(2);
		XSSFCell headerCell17 = rowHeader1.createCell(3);
		XSSFCell headerCell18 = rowHeader1.createCell(4);
		XSSFCell headerCell19 = rowHeader1.createCell(5);
		XSSFCell headerCell20 = rowHeader1.createCell(6);
		XSSFCell headerCell21 = rowHeader1.createCell(7);
		XSSFCell headerCell22 = rowHeader1.createCell(8);
		XSSFCell headerCell23 = rowHeader1.createCell(9);
		XSSFCell headerCell24 = rowHeader1.createCell(10);
		XSSFCell headerCell25 = rowHeader1.createCell(11);
		XSSFCell headerCell26 = rowHeader1.createCell(12);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt21 = workbook.createDataFormat();
		CellStyle cellStyle1 = workbook.createCellStyle();
		cellStyle1.setDataFormat(fmt21.getFormat("@"));

		XSSFCellStyle style11 = workbook.createCellStyle();
		style11.setFont(font1);
		style11.setDataFormat(fmt21.getFormat("@"));
		style11.setBorderTop(BorderStyle.THIN);
		style11.setBorderBottom(BorderStyle.THIN);
		style11.setBorderRight(BorderStyle.THIN);
		style11.setBorderLeft(BorderStyle.THIN);

		headerCell14.setCellValue("Policy No");
		headerCell14.setCellStyle(style11);

		headerCell15.setCellValue("Application Number");
		headerCell15.setCellStyle(style11);

		headerCell16.setCellValue("Payment Mode");
		headerCell16.setCellStyle(style11);

		headerCell17.setCellValue("Account Number");
		headerCell17.setCellStyle(style11);

		headerCell18.setCellValue("Ifsc Code");
		headerCell18.setCellStyle(style11);

		headerCell19.setCellValue("Micr Code");
		headerCell19.setCellStyle(style11);

		headerCell20.setCellValue("Bank Name");
		headerCell20.setCellStyle(style11);

		headerCell21.setCellValue("Branch Name");
		headerCell21.setCellStyle(style11);

		headerCell22.setCellValue("Cust Full Name");
		headerCell22.setCellStyle(style11);

		headerCell23.setCellValue("Client Number");
		headerCell23.setCellStyle(style11);

		headerCell24.setCellValue("Remarks");
		headerCell24.setCellStyle(style11);

		headerCell25.setCellValue("Sampler Name");
		headerCell25.setCellStyle(style11);

		headerCell26.setCellValue("Sampling Date");
		headerCell26.setCellStyle(style11);

		List<Export_SamplingFile> transactionList1 = Companyinitiateexportservice.CheckingDiscrepancyCases();
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet1.createRow(row);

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

			contractNo.setCellValue(transactionList1.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList1.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList1.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList1.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList1.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList1.get(row - 1).getNmCode());
			bankName.setCellValue(transactionList1.get(row - 1).getBankName());
			branchName.setCellValue(transactionList1.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList1.get(row - 1).getCustFullName());
			clientNumber.setCellValue(transactionList1.get(row - 1).getClientNumber());
			finalRemarks.setCellValue(transactionList1.get(row - 1).getFinalRemarks());
			processByName.setCellValue(transactionList1.get(row - 1).getProcessByName());
			processByDate.setCellValue(transactionList1.get(row - 1).getProcessByDate());

			contractNo.setCellStyle(style11);
			applicationNo.setCellStyle(style11);
			paymentMode.setCellStyle(style11);
			bankAccNo.setCellStyle(style11);
			ifscCode.setCellStyle(style11);
			micrCode.setCellStyle(style11);
			bankName.setCellStyle(style11);
			branchName.setCellStyle(style11);
			custFullName.setCellStyle(style11);
			clientNumber.setCellStyle(style11);
			finalRemarks.setCellStyle(style11);
			processByName.setCellStyle(style11);
			processByDate.setCellStyle(style11);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Sampling Status_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Sampling Status_" + today + ".xlsx";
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

	@GetMapping("/partialOKExport")
	public ResponseEntity<InputStreamResource> partialOKExport() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Ok To Process");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.partialOkStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("PartialOk_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "PartialOk_" + today + ".xlsx";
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

	@GetMapping("/partialOKPending")
	public ResponseEntity<InputStreamResource> partialOKPending() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Ok To Process");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.partialOkPendingStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("PartialOk Pending_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "PartialOk Pending_" + today + ".xlsx";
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

	@GetMapping("/needToBeCheck")
	public ResponseEntity<InputStreamResource> needToBeCheck() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Need To Be Check");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.needToBeCheckStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Need To Be Check_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Need To Be Check_" + today + ".xlsx";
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

	@GetMapping("/needToBeCheckPending")
	public ResponseEntity<InputStreamResource> needToBeCheckPending() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Need To Be Check Pending");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.needToBeCheckPendingStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Need To Be Check Pending_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Need To Be Check Pending_" + today + ".xlsx";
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

	@GetMapping("/oneRsNotDone")
	public ResponseEntity<InputStreamResource> oneRsNotDone() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("One Rs Not Done");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.oneRsNotDoneStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("One Rs Not Done_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "One Rs Not Done_" + today + ".xlsx";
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

	@GetMapping("/discrepancyCase")
	public ResponseEntity<InputStreamResource> discrepancyCase() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Discrepancy");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.discrepancyCaseStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Discrepancy File_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Discrepancy File_" + today + ".xlsx";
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

	@GetMapping("/noMandate")
	public ResponseEntity<InputStreamResource> noMandate() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("No Mandate");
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

		headerCell6.setCellValue("Nm Code");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Bank Name");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Branch Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Cust Full Name");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Client Number");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.noMandate();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("No Mandate_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "No Mandate_" + today + ".xlsx";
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

	@GetMapping("/dataEntry")
	public ResponseEntity<InputStreamResource> dataEntry() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data Entry");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.dataEntryStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Data Entry_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Data Entry_" + today + ".xlsx";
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

	
	@GetMapping("/dataEntryPending")
	public ResponseEntity<InputStreamResource> dataEntryPending() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data Entry Pending");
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

		headerCell11.setCellValue("Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.dataEntryPendingStatusFile();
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
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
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

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Data Entry Pending_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Data Entry Pending_" + today + ".xlsx";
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

	
	@GetMapping("/ConsoReport")
	public ResponseEntity<InputStreamResource> ConsoReport() throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Conso Report");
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

		headerCell6.setCellValue("Nm Code");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Bank Name");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Branch Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Cust Full Name");
		headerCell9.setCellStyle(style1);
		
		headerCell10.setCellValue("Bank Status");
		headerCell10.setCellStyle(style1);
		
		headerCell11.setCellValue("Bank Remark");
		headerCell11.setCellStyle(style1);
		
		headerCell12.setCellValue("Re1 Customer Name");
		headerCell12.setCellStyle(style1);
		
		headerCell13.setCellValue("Client Number");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("Remarks");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("Final_Remarks");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("Sampler Name");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("Sampling Date");
		headerCell17.setCellStyle(style1);
		
		headerCell18.setCellValue("Due Date");
		headerCell18.setCellStyle(style1);
		
		headerCell19.setCellValue("Type");
		headerCell19.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = Companyinitiateexportservice.SamplingConsoReport();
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
			XSSFCell bankStatus = empDataRow.createCell(9);
			XSSFCell bankRemark = empDataRow.createCell(10);
			XSSFCell re1custname = empDataRow.createCell(11);
			XSSFCell clientNumber = empDataRow.createCell(12);
			XSSFCell remarks = empDataRow.createCell(13);
			XSSFCell finalRemarks = empDataRow.createCell(14);
			XSSFCell processByName = empDataRow.createCell(15);
			XSSFCell processByDate = empDataRow.createCell(16);
			XSSFCell DueDate = empDataRow.createCell(17);
			XSSFCell type = empDataRow.createCell(18);

			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
			bankName.setCellValue(transactionList.get(row - 1).getBankName());
			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
			bankStatus.setCellValue(transactionList.get(row - 1).getBankStatus());
			bankRemark.setCellValue(transactionList.get(row - 1).getBankremark());
			re1custname.setCellValue(transactionList.get(row - 1).getRe1custName());
			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
			processByName.setCellValue(transactionList.get(row - 1).getProcessByName());
			processByDate.setCellValue(transactionList.get(row - 1).getProcessByDate());
			DueDate.setCellValue(transactionList.get(row - 1).getMaturitydate());
 			type.setCellValue(transactionList.get(row - 1).getType());

			contractNo.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			paymentMode.setCellStyle(style1);
			bankAccNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			micrCode.setCellStyle(style1);
			bankName.setCellStyle(style1);
			branchName.setCellStyle(style1);
			custFullName.setCellStyle(style1);
			bankStatus.setCellStyle(style1);
			bankRemark.setCellStyle(style1);
			re1custname.setCellStyle(style1);
			clientNumber.setCellStyle(style1);
			remarks.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			processByName.setCellStyle(style1);
			processByDate.setCellStyle(style1);
			DueDate.setCellStyle(style1);
 			type.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("Conso Report_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "Conso Report_" + today + ".xlsx";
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
