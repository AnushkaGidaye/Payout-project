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
import org.apache.poi.ss.util.CellRangeAddress;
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
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class ChequeStopPayment01072023JCR implements ExportProcessor {


	@Autowired
	ChequeRepo chequeRepo;
	
	@Autowired
	JdbcTemplate Jdbctemplate;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
	String   vol1=Jdbctemplate.queryForObject("select COUNT(*) from [payout].[dbo].[cheque_reprocessing_revalidation] Where Status2='Open' and holdflag='N' and OneRupeeFlag='Y' and convert(date,currentdate,105) between '"+ startdate + "' and '" + enddate + "'", String.class);
		
	String  vol2=Jdbctemplate.queryForObject("select  CAST(SUM(Amount) AS DECIMAL(10, 2)) from [payout].[dbo].[cheque_reprocessing_revalidation] Where Status2='Open' and holdflag='N' and OneRupeeFlag='Y' and convert(date,currentdate,105) between '"+ startdate + "' and '" + enddate + "'", String.class);
		
	String vol3=Jdbctemplate.queryForObject("select format(getdate(),'dd-MMM-yy')", String.class);

		
		
		XSSFSheet sheet2 = workbook.createSheet("Sheet2");
		XSSFRow rowHeader1 = sheet2.createRow(1);
		XSSFCell headerCell15 = rowHeader1.createCell(4);
		

		XSSFRow rowHeader7 = sheet2.createRow(3);
		XSSFCell headerCell16 = rowHeader7.createCell(2);
		

		XSSFRow rowHeader8 = sheet2.createRow(5);
		XSSFCell headerCell17 = rowHeader8.createCell(2);
		XSSFCell headerCell18 = rowHeader8.createCell(3);
		XSSFCell headerCellv5 = rowHeader8.createCell(4);

		
		
		XSSFRow rowHeader9 = sheet2.createRow(7);
		XSSFCell headerCell19 = rowHeader9.createCell(2);
		XSSFCell headerCell20 = rowHeader9.createCell(3);
		XSSFCell headerCellv6 = rowHeader9.createCell(4);

		
		XSSFRow rowHeader10 = sheet2.createRow(9);
		XSSFCell headerCell21 = rowHeader10.createCell(2);
		XSSFCell headerCell22 = rowHeader10.createCell(3);
		XSSFCell headerCellv7 = rowHeader10.createCell(4);

		XSSFRow rowHeader11 = sheet2.createRow(11);
		XSSFCell headerCell23 = rowHeader11.createCell(2);
		XSSFCell headerCell24 = rowHeader11.createCell(3);

		
		
		
		XSSFRow rowHeader12 = sheet2.createRow(17);
		XSSFCell headerCell25 = rowHeader12.createCell(2);
		XSSFCell headerCell26 = rowHeader12.createCell(3);

		XSSFRow rowHeader13 = sheet2.createRow(24);
		XSSFCell headerCell27 = rowHeader13.createCell(2);
		XSSFCell headerCell28 = rowHeader13.createCell(3);

		
		XSSFRow rowHeader14 = sheet2.createRow(32);
		XSSFCell headerCell29 = rowHeader14.createCell(2);
		XSSFCell headerCell30 = rowHeader14.createCell(3);
        XSSFCell headerCell31 = rowHeader14.createCell(4);

		
		XSSFRow rowHeader15 = sheet2.createRow(34);
		XSSFCell headerCell32 = rowHeader15.createCell(1);
		XSSFCell headerCell33 = rowHeader15.createCell(2);
		XSSFCell headerCell34 = rowHeader15.createCell(3);
		XSSFCell headerCell35 = rowHeader15.createCell(4);
		XSSFCell headerCell36 = rowHeader15.createCell(5);
		XSSFCell headerCell37 = rowHeader15.createCell(6);
		
		XSSFRow rowHeader16 = sheet2.createRow(35);
		XSSFCell headerCell38 = rowHeader16.createCell(1);
		XSSFCell headerCell39 = rowHeader16.createCell(2);
		XSSFCell headerCell40 = rowHeader16.createCell(3);
        XSSFCell headerCell41 = rowHeader16.createCell(4);
		XSSFCell headerCellv8 = rowHeader16.createCell(5);
		XSSFCell headerCellv9 = rowHeader16.createCell(6);



		XSSFRow rowHeader17 = sheet2.createRow(36);
		XSSFCell headerCell42 = rowHeader17.createCell(1);
		XSSFCell headerCell43 = rowHeader17.createCell(2);
		XSSFCell headerCell44 = rowHeader17.createCell(3);
		XSSFCell headerCell45 = rowHeader17.createCell(4);
		XSSFCell headerCellv10 = rowHeader17.createCell(5);
		XSSFCell headerCellv11 = rowHeader17.createCell(6);


		XSSFFont font2 = workbook.createFont();
		font2.setFontName("Calibri");
		font2.setFontHeightInPoints((short) 11);
		font2.setBold(true);

		XSSFFont font3 = workbook.createFont();
		font3.setFontName("Calibri");
		font3.setColor(IndexedColors.BLACK.getIndex());
		font3.setBold(true);
		font3.setFontHeightInPoints((short) 11);

		DataFormat fmt3 = workbook.createDataFormat();
		CellStyle cellStyle1 = workbook.createCellStyle();
		cellStyle1.setDataFormat(fmt3.getFormat("@"));

		XSSFCellStyle style2 = workbook.createCellStyle();
		style2.setFont(font3);
		style2.setDataFormat(fmt3.getFormat("@"));
		style2.setFillForegroundColor(IndexedColors.WHITE.getIndex());
		style2.setFillPattern(CellStyle.SOLID_FOREGROUND);


		XSSFCellStyle style3 = workbook.createCellStyle();
		style3.setFont(font2);
		style3.setDataFormat(fmt3.getFormat("@"));

		headerCell15.setCellValue("STOP PAYMENT OF CHEQUES");
		headerCell15.setCellStyle(style2);
		
		headerCell16.setCellValue("Cheque");
		headerCell16.setCellStyle(style2);
		
	
		headerCell17.setCellValue("Date");
		headerCell17.setCellStyle(style2);

		
		headerCell18.setCellValue(":-");
		headerCell18.setCellStyle(style2);
		
		
		headerCellv5.setCellValue(vol3);
		headerCellv5.setCellStyle(style2);
		
		
		headerCell19.setCellValue("Count");
		headerCell19.setCellStyle(style2);
		
		
		headerCell20.setCellValue(":-");
		headerCell20.setCellStyle(style2);
		
		
		headerCellv6.setCellValue(vol1);
		headerCellv6.setCellStyle(style2);

		
		
		headerCell21.setCellValue("Amount");
		headerCell21.setCellStyle(style2);
		
		headerCell22.setCellValue(":-");
		headerCell22.setCellStyle(style2);
		

		headerCellv7.setCellValue(vol2);
		headerCellv7.setCellStyle(style2);
		
		
		headerCell23.setCellValue("Prepared By");
		headerCell23.setCellStyle(style2);
		
		headerCell24.setCellValue(":-");
		headerCell24.setCellStyle(style2);
		
		headerCell25.setCellValue("Checked By ");
		headerCell25.setCellStyle(style2);
		
		headerCell26.setCellValue(":-");
		headerCell26.setCellStyle(style2);
		
		headerCell27.setCellValue("Approver 1");
		headerCell27.setCellStyle(style2);
		
		headerCell28.setCellValue(":-");
		headerCell28.setCellStyle(style2);
		
		headerCell29.setCellValue("File Name");
		headerCell29.setCellStyle(style2);
		
		headerCell30.setCellValue(":-");
		headerCell30.setCellStyle(style2);
		
		headerCell31.setCellValue("Stop_payment_01072023_New_ac");
		headerCell31.setCellStyle(style2);
		
		headerCell32.setCellValue("");
		headerCell32.setCellStyle(style2);
		
		headerCell33.setCellValue("Details");
		headerCell33.setCellStyle(style2);
		
		headerCell34.setCellValue(":-");
		headerCell34.setCellStyle(style2);
		
		headerCell35.setCellValue("Row Labels");
		headerCell35.setCellStyle(style2);
		
		
		
		headerCell36.setCellValue("Count of Clarification");
		headerCell36.setCellStyle(style2);
		
		headerCell37.setCellValue("Sum of Amt");
		headerCell37.setCellStyle(style2);
		

		headerCell38.setCellValue("");
		headerCell38.setCellStyle(style2);
		

		headerCell39.setCellValue("");
		headerCell39.setCellStyle(style2);
		
		headerCell40.setCellValue("");
		headerCell40.setCellStyle(style2);
		
		
		headerCell41.setCellValue("SELF DECLERATION");
		headerCell41.setCellStyle(style2);
		

		headerCellv8.setCellValue(vol1);
		headerCellv8.setCellStyle(style2);
		

		headerCellv9.setCellValue(vol2);
		headerCellv9.setCellStyle(style2);
		
		
		headerCell42.setCellValue("");
		headerCell42.setCellStyle(style2);
		
		
		headerCell43.setCellValue("");
		headerCell43.setCellStyle(style2);
		
		
		headerCell44.setCellValue("");
		headerCell44.setCellStyle(style2);
		
		headerCell45.setCellValue("Grand Total");
		headerCell45.setCellStyle(style2);
		

		headerCellv10.setCellValue(vol1);
		headerCellv10.setCellStyle(style2);
		

		headerCellv11.setCellValue(vol2);
		headerCellv11.setCellStyle(style2);
		
		
		

		
		
		
//--------------------------------------------------------------------------------------------------------------		
		
	XSSFSheet sheet1 = workbook.createSheet("Sheet4");
	XSSFRow rowHeader01 = sheet1.createRow(2);
	XSSFCell headerCell01 = rowHeader01.createCell(1);

	XSSFRow rowHeader02 = sheet1.createRow(3);
	XSSFCell headerCell10 = rowHeader02.createCell(0);
	XSSFCell headerCell11 = rowHeader02.createCell(1);
	XSSFCell headerCell12 = rowHeader02.createCell(2);

	XSSFRow rowHeader03 = sheet1.createRow(4);
	XSSFCell headerCell13 = rowHeader03.createCell(0);
	XSSFCell headerCellv1 = rowHeader03.createCell(1);
	XSSFCell headerCellv2 = rowHeader03.createCell(2);

	
	XSSFRow rowHeader04 = sheet1.createRow(5);
	XSSFCell headerCell14 = rowHeader04.createCell(0);
	XSSFCell headerCellv3 = rowHeader04.createCell(1);
	XSSFCell headerCellv4 = rowHeader04.createCell(2);

	
	
	XSSFFont font30 = workbook.createFont();
	font30.setFontName("Calibri");
	font30.setFontHeightInPoints((short) 11);
	font30.setBold(true);

	XSSFFont font31 = workbook.createFont();
	font31.setFontName("Calibri");
	font31.setColor(IndexedColors.BLACK.getIndex());
	font31.setBold(true);
	font31.setFontHeightInPoints((short) 11);

	DataFormat fmt6 = workbook.createDataFormat();
	CellStyle cellStyle31 = workbook.createCellStyle();
	cellStyle31.setDataFormat(fmt6.getFormat("@"));

	XSSFCellStyle style30 = workbook.createCellStyle();
	style30.setFont(font31);
	style30.setDataFormat(fmt6.getFormat("@"));
	style30.setFillForegroundColor(IndexedColors.WHITE.getIndex());
	style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
	style30.setBorderTop(BorderStyle.THIN);
	style30.setBorderBottom(BorderStyle.THIN);
	style30.setBorderRight(BorderStyle.THIN);
	style30.setBorderLeft(BorderStyle.THIN);
    sheet1.addMergedRegion(CellRangeAddress.valueOf("B3:C3"));


	XSSFCellStyle style31 = workbook.createCellStyle();
	style31.setFont(font30);
	style31.setDataFormat(fmt6.getFormat("@"));
	style31.setBorderTop(BorderStyle.THIN);
	style31.setBorderBottom(BorderStyle.THIN);
	style31.setBorderRight(BorderStyle.THIN);
	style31.setBorderLeft(BorderStyle.THIN);

	headerCell01.setCellValue("Data");
	headerCell01.setCellStyle(style31);
	
	headerCell10.setCellValue("Clarification");
	headerCell10.setCellStyle(style31);
	
	headerCell11.setCellValue("Count of Clarification");
	headerCell11.setCellStyle(style31);
	
	headerCell12.setCellValue("Sum of Amt");
	headerCell12.setCellStyle(style31);
	
	headerCell13.setCellValue("SELF DECLERATION");
	headerCell13.setCellStyle(style31);
	
	headerCellv1.setCellValue(vol1);
	headerCellv1.setCellStyle(style31);
	
	
	headerCellv2.setCellValue(vol2);
	headerCellv2.setCellStyle(style31);
	
	headerCell14.setCellValue("Grand Total");
	headerCell14.setCellStyle(style31);
	
	headerCellv3.setCellValue(vol1);
	headerCellv3.setCellStyle(style31);
	
	
	headerCellv4.setCellValue(vol2);
	headerCellv4.setCellStyle(style31);

		//==========================================================================================================
		
        XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		

		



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
		

		headerCell7.setCellValue("Clarification");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Call Id");
		headerCell8.setCellStyle(style);
	
		List<ChequeReprocessingModel> transactionList = chequeRepo.stopPayment01072023JCRfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell recordId= empDataRow.createCell(0);
			XSSFCell instruNo = empDataRow.createCell(1);
			XSSFCell accNo = empDataRow.createCell(2);
			XSSFCell amt = empDataRow.createCell(3);
			XSSFCell paytRefNo = empDataRow.createCell(4);
			XSSFCell prnNo = empDataRow.createCell(5);
			XSSFCell clarification = empDataRow.createCell(6);
			XSSFCell callId = empDataRow.createCell(7);
			
			recordId.setCellValue(transactionList.get(row - 1).getRecordId());
			instruNo.setCellValue(transactionList.get(row - 1).getChequeNo());   
			accNo.setCellValue(transactionList.get(row - 1).getAccountNo());
			amt.setCellValue(transactionList.get(row - 1).getAmt());
			paytRefNo.setCellValue(transactionList.get(row - 1).getPaytRefno());
			prnNo.setCellValue(transactionList.get(row - 1).getPrn());
			clarification.setCellValue(transactionList.get(row - 1).getClarification());
			callId.setCellValue(transactionList.get(row - 1).getCallId());

			
			recordId.setCellStyle(style1);
			instruNo.setCellStyle(style1);
			accNo.setCellStyle(style1);
			amt.setCellStyle(style1);
			paytRefNo.setCellStyle(style1);
			prnNo.setCellStyle(style1);
			clarification.setCellStyle(style1);
			callId.setCellStyle(style1);
}
		
		
		
	
		//----------------------------------------------
		
//		String vol3=Jdbctemplate.queryForObject("select convert(varchar, getdate(), 6)", String.class);
		
			
		
		
		
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Stop_payment_01072023JCR_New ac" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Stop_payment_01072023JCR_New ac" + today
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
