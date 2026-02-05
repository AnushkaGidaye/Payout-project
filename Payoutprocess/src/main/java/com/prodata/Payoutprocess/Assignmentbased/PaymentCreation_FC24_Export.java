package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportFC24;

@Service
public class PaymentCreation_FC24_Export implements ExportProcessor {

	@Autowired
	SruExportService assignmentbasedservice;

	@Autowired
	JdbcTemplate jdbctemplate;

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
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("ContractNo");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Mode_Of_Payment");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("FactoryHouse");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("AccountNo");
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

		headerCell15.setCellValue("SAScode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("SAStype");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("ClientId");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("OLD_PRN");
		headerCell18.setCellStyle(style);

		List<ExportFC24> transactionList = assignmentbasedservice.paymentcreation(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractno = empDataRow.createCell(0);
			XSSFCell modeofpayment = empDataRow.createCell(1);
			XSSFCell factoryhouse = empDataRow.createCell(2);
			XSSFCell bankbranchcode = empDataRow.createCell(3);
			XSSFCell ifsccode = empDataRow.createCell(4);
			XSSFCell acountno = empDataRow.createCell(5);
			XSSFCell accounttype = empDataRow.createCell(6);
			XSSFCell name = empDataRow.createCell(7);
			XSSFCell amount = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell dispatchby = empDataRow.createCell(10);
			XSSFCell branchname = empDataRow.createCell(11);
			XSSFCell instructions = empDataRow.createCell(12);
			XSSFCell gmid = empDataRow.createCell(13);
			XSSFCell sascode = empDataRow.createCell(14);
			XSSFCell sastype = empDataRow.createCell(15);
			XSSFCell clientid = empDataRow.createCell(16);
			XSSFCell oldprn = empDataRow.createCell(17);

			contractno.setCellValue(transactionList.get(row - 1).getContractno());
			modeofpayment.setCellValue(transactionList.get(row - 1).getModeofpayment());
			factoryhouse.setCellValue(transactionList.get(row - 1).getFactoryhouse());
			bankbranchcode.setCellValue(transactionList.get(row - 1).getBankbranchcode());
			ifsccode.setCellValue(transactionList.get(row - 1).getIfsccode());
			acountno.setCellValue(transactionList.get(row - 1).getAcountno());
			accounttype.setCellValue(transactionList.get(row - 1).getAccounttype());
			name.setCellValue(transactionList.get(row - 1).getName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			type.setCellValue(transactionList.get(row - 1).getType());
			dispatchby.setCellValue(transactionList.get(row - 1).getDispatchby());
			branchname.setCellValue(transactionList.get(row - 1).getBranchname());
			instructions.setCellValue(transactionList.get(row - 1).getInstructions());
			gmid.setCellValue(transactionList.get(row - 1).getGmid());
			sascode.setCellValue(transactionList.get(row - 1).getSascode());
			sastype.setCellValue(transactionList.get(row - 1).getSastype());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			oldprn.setCellValue(transactionList.get(row - 1).getOldprn());

			contractno.setCellStyle(style1);
			modeofpayment.setCellStyle(style1);
			factoryhouse.setCellStyle(style1);
			bankbranchcode.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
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
			clientid.setCellStyle(style1);
			oldprn.setCellStyle(style1);

		}

		jdbctemplate.update(
				"update [payout].[dbo].[sru_masterfile] set CurrentStatus='PAYMENT CREATION POOL' , remarks='Assigne To SRU' where CurrentStatus='OK TO PROCESS' and Hold_flag is NULL");

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Pay_Mandate_ATT_Payment_CR_FC24 " + today
					+ ".xlsx")) {
			

			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Pay_Mandate_ATT_Payment_CR_FC24 "
					+ today + ".xlsx";
			
			File file = new File(fileName);
//			//System.out.println("file name is............. " + file);
			String filename = file.toString();
//			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
