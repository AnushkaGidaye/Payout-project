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
import com.prodata.Payoutprocess.model.Export_MandateAttachFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
@Service
public class MandateAttachExport implements ExportProcessor  {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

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

		headerCell1.setCellValue("ContractNo");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("Mode OF Payment");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("FactoryHouse");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("AcountNo");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("AccountType");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Amount");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("DispatchBy");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("BranchName");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Instructions");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("GMID");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("SAS code");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("SAS type");
		headerCell16.setCellStyle(style1);
		
		headerCell17.setCellValue("OwnerId");
		headerCell17.setCellStyle(style1);
		
		headerCell18.setCellValue("OLD_PRN");
		headerCell18.setCellStyle(style1);
		
		
		List<Export_MandateAttachFile> transactionList = Companyinitiateexportservice.MandateAttached(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell modeOfPayment = empDataRow.createCell(1);
			XSSFCell factoryHouse	 = empDataRow.createCell(2);
			XSSFCell bankBranchCode = empDataRow.createCell(3);
			XSSFCell ifscCode = empDataRow.createCell(4);
			XSSFCell accno = empDataRow.createCell(5);
			XSSFCell AccountType = empDataRow.createCell(6);
			XSSFCell name = empDataRow.createCell(7);
			XSSFCell amount = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell dispatchedBy = empDataRow.createCell(10);
			XSSFCell branchName = empDataRow.createCell(11);
			XSSFCell instruction  = empDataRow.createCell(12);
			XSSFCell gmid = empDataRow.createCell(13);
			XSSFCell sasCode = empDataRow.createCell(14);
			XSSFCell sasType = empDataRow.createCell(15);
			XSSFCell ownerId = empDataRow.createCell(16);
			XSSFCell oldPrn = empDataRow.createCell(17);
			 
			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			modeOfPayment.setCellValue(transactionList.get(row - 1).getPaymentMode());
			factoryHouse.setCellValue(transactionList.get(row - 1).getFactoryHouse());
			bankBranchCode.setCellValue(transactionList.get(row - 1).getBranchCode());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			accno.setCellValue(transactionList.get(row - 1).getT04AccNo());
			AccountType.setCellValue(transactionList.get(row - 1).getAccountType());
			name.setCellValue(transactionList.get(row - 1).getCustFullName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			type.setCellValue(transactionList.get(row - 1).getType());
			dispatchedBy.setCellValue(transactionList.get(row - 1).getDispatchedBy());
			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
			instruction.setCellValue(transactionList.get(row - 1).getInstruction());
			gmid.setCellValue(transactionList.get(row - 1).getGmid());
			sasCode.setCellValue(transactionList.get(row - 1).getSasCode());
			sasType.setCellValue(transactionList.get(row - 1).getSasType());
			ownerId.setCellValue(transactionList.get(row - 1).getClientNumber());
			oldPrn.setCellValue(transactionList.get(row - 1).getOldPrn());

			contractNo.setCellStyle(style1);
			modeOfPayment.setCellStyle(style1);
			factoryHouse.setCellStyle(style1);
			bankBranchCode.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			accno.setCellStyle(style1);
 			AccountType.setCellStyle(style1);
			name.setCellStyle(style1);
			amount.setCellStyle(style1);
			type.setCellStyle(style1);
			dispatchedBy.setCellStyle(style1);
			branchName.setCellStyle(style1);
			instruction.setCellStyle(style1);
			gmid.setCellStyle(style1);
			sasCode.setCellStyle(style1);
			sasType.setCellStyle(style1);
			ownerId.setCellStyle(style1);
			oldPrn.setCellStyle(style1);
			 

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("mandateAttach" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "mandateAttach" + today + ".xlsx";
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
