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
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service
public class SurrenderPaymentFile implements ExportProcessor {

	@Autowired
	SurrenderRepo surrenderRepo;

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

		headerCell8.setCellValue("Name");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Amount");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("DispatchBy");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("BranchName");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Instructions");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("GMID");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("SAS code");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("SAS type");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("OwnerId");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("OLD_PRN");
		headerCell18.setCellStyle(style);

		List<SurrenderModel> transactionList = surrenderRepo.SurrenderPaymentFile();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractno = empDataRow.createCell(0);
			XSSFCell modeofpayment = empDataRow.createCell(1);
			XSSFCell factoryhouse = empDataRow.createCell(2);
			XSSFCell bankbranchcode = empDataRow.createCell(3);
			XSSFCell ifsccode = empDataRow.createCell(4);
			XSSFCell paymentReason = empDataRow.createCell(5);
			XSSFCell acountno = empDataRow.createCell(6);
			XSSFCell accounttype = empDataRow.createCell(7);
			XSSFCell name = empDataRow.createCell(8);
			XSSFCell amount = empDataRow.createCell(9);
			XSSFCell type = empDataRow.createCell(10);
			XSSFCell dispatchby = empDataRow.createCell(11);
			XSSFCell branchname = empDataRow.createCell(12);
			XSSFCell instructions = empDataRow.createCell(13);
			XSSFCell gmid = empDataRow.createCell(14);
			XSSFCell sascode = empDataRow.createCell(15);
			XSSFCell sastype = empDataRow.createCell(16);
			XSSFCell ownerid = empDataRow.createCell(17);
			XSSFCell old_prn = empDataRow.createCell(18);

			contractno.setCellValue(transactionList.get(row - 1).getPolicyno());
			modeofpayment.setCellValue(transactionList.get(row - 1).getAccountNumber());
			factoryhouse.setCellValue(transactionList.get(row - 1).getIfsc());
			bankbranchcode.setCellValue(transactionList.get(row - 1).getCustomerFullName());
			ifsccode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentMode());
			acountno.setCellValue(transactionList.get(row - 1).getPaymentMode());
			accounttype.setCellValue(transactionList.get(row - 1).getPaymentMode());
			name.setCellValue(transactionList.get(row - 1).getPaymentMode());
			amount.setCellValue(transactionList.get(row - 1).getPaymentMode());
			type.setCellValue(transactionList.get(row - 1).getPaymentMode());
			dispatchby.setCellValue(transactionList.get(row - 1).getPaymentMode());
			branchname.setCellValue(transactionList.get(row - 1).getPaymentMode());
			instructions.setCellValue(transactionList.get(row - 1).getPaymentMode());
			gmid.setCellValue(transactionList.get(row - 1).getPaymentMode());
			sascode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			sastype.setCellValue(transactionList.get(row - 1).getPaymentMode());
			ownerid.setCellValue(transactionList.get(row - 1).getPaymentMode());
			old_prn.setCellValue(transactionList.get(row - 1).getPaymentMode());

			contractno.setCellStyle(style1);
			modeofpayment.setCellStyle(style1);
			factoryhouse.setCellStyle(style1);
			bankbranchcode.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			acountno.setCellStyle(style1);
			accounttype.setCellStyle(style1);
			name.setCellStyle(style1);
			amount.setCellStyle(style1);
			type.setCellStyle(style1);
			dispatchby.setCellStyle(style1);
			branchname.setCellStyle(style1);
			instructions.setCellStyle(style1);
			gmid.setCellStyle(style1);
			sascode.setCellStyle(style1);
			sastype.setCellStyle(style1);
			ownerid.setCellStyle(style1);
			old_prn.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

//				"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/BulkAssignmentClosureformat" + today
				"C:\\Upload/CTM File" + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "C:\\Upload/CTM File" + today + ".xlsx";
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
