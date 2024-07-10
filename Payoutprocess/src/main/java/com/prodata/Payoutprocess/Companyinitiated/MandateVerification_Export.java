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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportMandateVerification;

@Service
public class MandateVerification_Export implements ExportProcessor {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate,HttpSession s) throws IOException {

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

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("PRN");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Process Name");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Payout Value (Rs.)");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Name of owner/LA as per Life Asia");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Name as per Bank Response (account authentication) ");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Full Name as KYC");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Approved by Vendor NT ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Approved by Vendor Name");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Approved by IPRU employee ID");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Approved by IPRU employee Name");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Date of employees approval");
		headerCell12.setCellStyle(style);

		List<ExportMandateVerification> transactionList = Companyinitiateexportservice.mandateverification(enddate,
				enddate,s);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyno = empDataRow.createCell(0);
			XSSFCell prn = empDataRow.createCell(1);
			XSSFCell proessname = empDataRow.createCell(2);
			XSSFCell payoutvalue = empDataRow.createCell(3);
			XSSFCell nameofownerasperlifeasia = empDataRow.createCell(4);
			XSSFCell nameasperbankrespone = empDataRow.createCell(5);
			XSSFCell fullnameaskyc = empDataRow.createCell(6);
			XSSFCell approvedbyvendorid = empDataRow.createCell(7);
			XSSFCell approvedbyvendorname = empDataRow.createCell(8);
			XSSFCell approvedbyipruempid = empDataRow.createCell(9);
			XSSFCell approvedbyempname = empDataRow.createCell(10);
			XSSFCell dateofempapproval = empDataRow.createCell(11);

			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			proessname.setCellValue(transactionList.get(row - 1).getProessname());
			payoutvalue.setCellValue(transactionList.get(row - 1).getPayoutvalue());
			nameofownerasperlifeasia.setCellValue(transactionList.get(row - 1).getNameofownerasperlifeasia());
			nameasperbankrespone.setCellValue(transactionList.get(row - 1).getNameasperbankrespone());
			fullnameaskyc.setCellValue(transactionList.get(row - 1).getFullnameaskyc());
			approvedbyvendorid.setCellValue(transactionList.get(row - 1).getApprovedbyvendorid());
			approvedbyvendorname.setCellValue(transactionList.get(row - 1).getApprovedbyvendorname());
			approvedbyipruempid.setCellValue(transactionList.get(row - 1).getApprovedbyipruempid());
			approvedbyempname.setCellValue(transactionList.get(row - 1).getApprovedbyempname());
			dateofempapproval.setCellValue(transactionList.get(row - 1).getDateofempapproval());

			policyno.setCellStyle(style1);
			prn.setCellStyle(style1);
			proessname.setCellStyle(style1);
			payoutvalue.setCellStyle(style1);
			nameofownerasperlifeasia.setCellStyle(style1);
			nameasperbankrespone.setCellStyle(style1);
			fullnameaskyc.setCellStyle(style1);
			approvedbyvendorid.setCellStyle(style1);
			approvedbyvendorname.setCellStyle(style1);
			approvedbyipruempid.setCellStyle(style1);
			approvedbyempname.setCellStyle(style1);
			dateofempapproval.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Coinitiated Export/ManadateVerfication/Mandate verification "
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Coinitiated Export/ManadateVerfication/Mandate verification "
					+ today + ".xlsx";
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
