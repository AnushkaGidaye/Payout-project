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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_ClientMergerFile;
import com.prodata.Payoutprocess.repo.ClientMergerRepo;

@Service
public class Bank_Funded_Export implements ExportProcessor {

	@Autowired
	ClientMergerRepo  clientMergerRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell0 = rowHeader.createCell(0);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3); 
 		 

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

		headerCell0.setCellValue("POLICY NO");
		headerCell0.setCellStyle(style1);

		headerCell1.setCellValue("PRN NO");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("REASON");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("REMARK");
		headerCell3.setCellStyle(style1);

	 
 
	  		List<Export_ClientMergerFile> transactionList = clientMergerRepo.BankFundedExport(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell polcyNo= empDataRow.createCell(0);
			XSSFCell prnNo = empDataRow.createCell(1);
			XSSFCell reason = empDataRow.createCell(2);
			XSSFCell remark = empDataRow.createCell(3); 

			polcyNo.setCellValue(transactionList.get(row - 1).getChdrNum());
			prnNo.setCellValue(transactionList.get(row - 1).getReqnNo());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			 

			polcyNo.setCellStyle(style1);
			prnNo.setCellStyle(style1);
			reason.setCellStyle(style1);
			remark.setCellStyle(style1);
			 
		 
		 
		}
 

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/Bank_Funded_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/Bank_Funded_" + today + ".xlsx";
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
