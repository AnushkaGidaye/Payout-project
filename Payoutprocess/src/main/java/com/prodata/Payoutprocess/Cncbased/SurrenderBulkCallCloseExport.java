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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service
public class SurrenderBulkCallCloseExport implements ExportProcessor {

	@Autowired
	SurrenderRepo surrenderRepo;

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

		headerCell1.setCellValue("call id");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Close Desc");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Closure Type");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Defect Reason");
		headerCell4.setCellStyle(style);

		List<SurrenderModel> transactionList = surrenderRepo.SUBulkCallCloseExport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell closedesc = empDataRow.createCell(1);
			XSSFCell closuretype = empDataRow.createCell(2);
			XSSFCell defectReason = empDataRow.createCell(3);

			callid.setCellValue(transactionList.get(row - 1).getCallid());
			closedesc.setCellValue(transactionList.get(row - 1).getCloseDesc());
			closuretype.setCellValue(transactionList.get(row - 1).getClosureType());
			defectReason.setCellValue(transactionList.get(row - 1).getDefectReason());

			callid.setCellStyle(style1);
			closedesc.setCellStyle(style1);
			closuretype.setCellStyle(style1);
			defectReason.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Bulk Call Closure_" + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Bulk Call Closure_" + today
					+ ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

			jdbctemplate.update(
					"UPDATE tbl_surrender SET call_CloseDate = CONVERT(varchar, GETDATE(), 127), Mapp_Flag='Call Closed', Remark='Call Closed', Current_Status='Call Closed' WHERE call_CloseDate IS NULL   AND Mapp_Flag = 'Processed'   AND Current_Status = 'Payment Disbursed'   AND (PRN_NUMBER != '' or PRN_NUMBER is not null)");

			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);

		}

	}

}
