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
import com.prodata.Payoutprocess.model.Export_Re1authentication;

@Service
public class ReOneAuthentication_Export implements ExportProcessor {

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

		headerCell1.setCellValue("POLICY_NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("BENE_NAME");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("BENE_ACCOUNT_NO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("IFSC");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("PAYMENT REASON");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("OVD_DOCUMENTS");
		headerCell6.setCellStyle(style);

		List<Export_Re1authentication> transactionList = assignmentbasedservice.re1exportfile();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyno = empDataRow.createCell(0);
			XSSFCell beneficiaryname = empDataRow.createCell(1);
			XSSFCell beneaccountno = empDataRow.createCell(2);
			XSSFCell ifsccode = empDataRow.createCell(3);
			XSSFCell addtionalref = empDataRow.createCell(4);
			XSSFCell processname = empDataRow.createCell(5);

			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			beneficiaryname.setCellValue(transactionList.get(row - 1).getBeneficiaryname());
			beneaccountno.setCellValue(transactionList.get(row - 1).getBeneaccountno());
			ifsccode.setCellValue(transactionList.get(row - 1).getIfsccode());
			addtionalref.setCellValue(transactionList.get(row - 1).getAddtionalref());
			processname.setCellValue(transactionList.get(row - 1).getProcessname());

			policyno.setCellStyle(style1);
			beneficiaryname.setCellStyle(style1);
			beneaccountno.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
			addtionalref.setCellStyle(style1);
			processname.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Re1Upload " + today + ".xlsx")) {
//				"//DESKTOP-63AJJP3//C://Output/Re1Upload " + today + ".xlsx")) {
			workbook.write(outputStream);
	    	String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Re1Upload " + today + ".xlsx";
//			String fileName = "//C://Output/Re1Upload " + today + ".xlsx";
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
