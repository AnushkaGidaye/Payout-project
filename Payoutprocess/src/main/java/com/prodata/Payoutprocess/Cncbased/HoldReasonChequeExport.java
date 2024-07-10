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
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class HoldReasonChequeExport implements ExportProcessor {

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
		XSSFCell headerCell7 = rowHeader.createCell(6);

		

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

		headerCell1.setCellValue("Policy NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Call ID");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Ownership");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Status");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Reason");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Status2");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Aging");
		headerCell7.setCellStyle(style);
		
		List<ChequeReprocessingModel> transactionList = chequeRepo.holdReleasefile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyNo = empDataRow.createCell(0);
			XSSFCell callId = empDataRow.createCell(1);
			XSSFCell ownershhip = empDataRow.createCell(2);
			XSSFCell status = empDataRow.createCell(3);
            XSSFCell reason = empDataRow.createCell(4);
			XSSFCell status2 = empDataRow.createCell(5);
			XSSFCell ageing = empDataRow.createCell(6);
						
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			ownershhip.setCellValue(transactionList.get(row - 1).getOwnershhip());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			status2.setCellValue(transactionList.get(row - 1).getStatus2());
			ageing.setCellValue(transactionList.get(row - 1).getDays());
		   

			
			policyNo.setCellStyle(style1);
			callId.setCellStyle(style1);
			ownershhip.setCellStyle(style1);
			status.setCellStyle(style1);
			reason.setCellStyle(style1);
			status2.setCellStyle(style1);
			ageing.setCellStyle(style1);
		  
		  	}
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
                 "//192.168.6.211//upload/ChequeReprocessingAutomation/Hold Release" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Hold Release" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Hold Release" + today
//					+ ".xlsx";
			String fileName="//192.168.6.211//upload/ChequeReprocessingAutomation/Hold Release" + today
					+ ".xlsx";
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
