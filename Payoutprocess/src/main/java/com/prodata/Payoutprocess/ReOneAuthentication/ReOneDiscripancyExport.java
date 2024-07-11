package com.prodata.Payoutprocess.ReOneAuthentication;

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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.ReOneAuthenticationService;
import com.prodata.Payoutprocess.model.ReOneRejectCaseExport;

@Service
public class ReOneDiscripancyExport implements ExportProcessor {

	@Autowired
	ReOneAuthenticationService reOneAuthenticationService;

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

		headerCell2.setCellValue("BENEFICIARY_NAME");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("BENE_ACCOUNT_NO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("IFSC_CODE");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("ADDITIONAL_REF_NO");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("PAYMENT_REASON");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Remark");
		headerCell7.setCellStyle(style);

		List<ReOneRejectCaseExport> transactionList = reOneAuthenticationService.discripancyReport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyNo = empDataRow.createCell(0);
			XSSFCell beneName = empDataRow.createCell(1);
			XSSFCell beneAccNo = empDataRow.createCell(2);
			XSSFCell ifscCode = empDataRow.createCell(3);
			XSSFCell addRefNo = empDataRow.createCell(4);
			XSSFCell paymentReason = empDataRow.createCell(5);
			XSSFCell remark = empDataRow.createCell(6);

			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			beneName.setCellValue(transactionList.get(row - 1).getBeneName());
			beneAccNo.setCellValue(transactionList.get(row - 1).getBeneAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			addRefNo.setCellValue(transactionList.get(row - 1).getAddtionalRefNo());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			remark.setCellValue(transactionList.get(row - 1).getRemark());

			policyNo.setCellStyle(style1);
			beneName.setCellStyle(style1);
			beneAccNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			addRefNo.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			remark.setCellStyle(style1);

		}

		jdbctemplate.update(
				"update [payout].[dbo].[oneRsAuthentication] set exportFlag='Y' where exportFlag is NULL and remark is NOT NULL");

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/OneRsAuthentication/DiscripancyReport/Re1UploadDiscripancyFile " + today
						+ ".xls")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/OneRsAuthentication/DiscripancyReport/Re1UploadDiscripancyFile "
					+ today + ".xls";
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
