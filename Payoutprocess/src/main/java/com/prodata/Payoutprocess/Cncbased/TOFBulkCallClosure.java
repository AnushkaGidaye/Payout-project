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

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.BulkCallClosure;

@Service
public class TOFBulkCallClosure implements Exportprocess{

	@Autowired
	TOFExportService tofexportservice;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {


		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Bulck Closure");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		



		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		//font.setBold(true);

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

		headerCell1.setCellValue("Call ID");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Close Desc");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Closuretype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Defect Reason");
		headerCell4.setCellStyle(style);

		List<BulkCallClosure> transactionList = tofexportservice.bulkcallclosure(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			
			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell closedesc = empDataRow.createCell(1);
			XSSFCell closuretype = empDataRow.createCell(2);
			XSSFCell defectreason = empDataRow.createCell(3);
			


			callid.setCellValue(transactionList.get(row - 1).getCallid());
			closedesc.setCellValue(transactionList.get(row - 1).getClosedesc());
			closuretype.setCellValue(transactionList.get(row - 1).getClosuretype());
			defectreason.setCellValue(transactionList.get(row - 1).getDefectreason());
			

			callid.setCellStyle(style);
			closedesc.setCellStyle(style);
			closuretype.setCellStyle(style);
			defectreason.setCellStyle(style);
		


		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/Payout/TOF Export/Bulk Call Closure/Bulk_Call_Closure_format "
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Payout/TOF Export/Bulk Call Closure/Bulk_Call_Closure_format "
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
