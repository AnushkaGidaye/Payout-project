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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

public class ChequeStopPayment01072023JCR implements ExportProcessor {


	@Autowired
	ChequeRepo chequeRepo;
	
	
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
		font1.setColor(IndexedColors.BLACK.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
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

		headerCell1.setCellValue("Record Id");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Instru no");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Acc no");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Amt");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Payt Ref no");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("PRN No");
		headerCell6.setCellStyle(style);
		

		headerCell5.setCellValue("Clarification");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call Id");
		headerCell6.setCellStyle(style);
	
		List<ChequeReprocessingModel> transactionList = chequeRepo.stopPayment01072023JCRfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell recordId= empDataRow.createCell(0);
			XSSFCell instruNo = empDataRow.createCell(1);
			XSSFCell accNo = empDataRow.createCell(2);
			XSSFCell amt = empDataRow.createCell(3);
			XSSFCell paytRefNo = empDataRow.createCell(4);
			XSSFCell prnNo = empDataRow.createCell(5);
			XSSFCell clarification = empDataRow.createCell(5);
			XSSFCell callId = empDataRow.createCell(6);
			
//			recordId.setCellValue(transactionList.get(row - 1).getPayDate());
//			instruNo.setCellValue(transactionList.get(row - 1).getAuthDate());   
//			accNo.setCellValue(transactionList.get(row - 1).getClntNum());
//			amt.setCellValue(transactionList.get(row - 1).getReqnNo());
//			paytRefNo.setCellValue(transactionList.get(row - 1).getCheqNo());
//			prnNo.setCellValue(transactionList.get(row - 1).getPayAmt());
//			clarification.setCellValue(transactionList.get(row - 1).getReqnType());
//			callId.setCellValue(transactionList.get(row - 1).getChdrNum());
			
			
			recordId.setCellStyle(style1);
			instruNo.setCellStyle(style1);
			accNo.setCellStyle(style1);
			amt.setCellStyle(style1);
			paytRefNo.setCellStyle(style1);
			prnNo.setCellStyle(style1);
			clarification.setCellStyle(style1);
			callId.setCellStyle(style1);
			
		
			
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/5k SCWF" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/5k SCWF" + today
					+ ".xlsx";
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
