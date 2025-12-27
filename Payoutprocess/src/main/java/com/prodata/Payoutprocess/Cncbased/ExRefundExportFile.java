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
import org.apache.poi.ss.usermodel.HorizontalAlignment;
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

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.model.ExRefundModel;
import com.prodata.Payoutprocess.repo.ExcepExport;

@Service
public class ExRefundExportFile implements ExcepExport {

	@Autowired
	public JdbcTemplate jdbctemplate;

	@Autowired
	CncFileExportService cncexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,
			String splname, String vendname) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
//		
//		int vol1 = jdbctemplate.queryForObject(
//				"select COUNT(*) from  [payout].[dbo].[tbl_ExRefund] where Remarks='Spool Amount Match with Call Disc.' and convert(date,DisbursalDate,105) between '"
//						+ startdate + "' and '" + enddate + "'",
//				Integer.class);
		
		
		int vol1 = jdbctemplate.queryForObject(
				"select COUNT(*) from  [payout].[dbo].[tbl_ExRefund] where Remarks='Spool Amount Match with Call Disc.' and DownloadFlag is null and upl_date between '"
						+ startdate + "' and '" + enddate + "'",
				Integer.class);


		
//		System.out.println(vol1);
		
		int vol2 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_ExRefund] where Remarks='No Amount in Call Disc.' and DownloadFlag is null and upl_date between '"
						+ startdate + "' and '" + enddate + "'",
						Integer.class);

		int vol3 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_ExRefund] where Remarks='Spool Amount Not Match with Call Disc' and DownloadFlag is null and upl_date between '"
						+ startdate + "' and '" + enddate + "'",
						Integer.class);

		
		int vol4 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_ExRefund] where Remarks='No Amt and No call log found in CNC' and DownloadFlag is null and upl_date between '"
						+ startdate + "' and '" + enddate + "'",
						Integer.class);

//		String vol4 = jdbctemplate.queryForObject(
//				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
//						+ startdate + "' and '" + enddate + "'",
//				String.class);
		
		XSSFSheet sheet1 = workbook.createSheet("Summary");
		XSSFRow rowHeader01 = sheet1.createRow(1);
		XSSFCell headerCell01 = rowHeader01.createCell(1);
        XSSFCell headerCell02 = rowHeader01.createCell(2);
//        XSSFCell headerCell03 = rowHeader01.createCell(3);

		
    	XSSFRow rowHeader02 = sheet1.createRow(2);
		XSSFCell headerCell03 = rowHeader02.createCell(1);
		XSSFCell headerCell04 = rowHeader02.createCell(2);
//		XSSFCell headerCell06 = rowHeader02.createCell(3);


		XSSFRow rowHeader03 = sheet1.createRow(3);
		XSSFCell headerCell05 = rowHeader03.createCell(1);
		XSSFCell headerCell06 = rowHeader03.createCell(2);
		
		XSSFRow rowHeader04 = sheet1.createRow(4);
		XSSFCell headerCell07 = rowHeader04.createCell(1);
		XSSFCell headerCell08 = rowHeader04.createCell(2);
		
		
		XSSFRow rowHeader05 = sheet1.createRow(5);
		XSSFCell headerCell09 = rowHeader05.createCell(1);
		XSSFCell headerCell010 = rowHeader05.createCell(2);
		
		XSSFRow rowHeader06 = sheet1.createRow(6);
		XSSFCell headerCell011 = rowHeader06.createCell(1);
		XSSFCell headerCell012 = rowHeader06.createCell(2);
		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);
		
		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(true);
		font32.setFontHeightInPoints((short) 11);

		XSSFFont font33 = workbook.createFont();
		font33.setFontName("Mulish SemiBold");
		font33.setColor(IndexedColors.DARK_RED.getIndex());
		font33.setBold(true);
		font33.setFontHeightInPoints((short) 11);
		
		DataFormat fmt6 = workbook.createDataFormat();
		CellStyle cellStyle31 = workbook.createCellStyle();
		cellStyle31.setDataFormat(fmt6.getFormat("@"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		style30.setDataFormat(fmt6.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
	
		
		
		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
//		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font33);
		style33.setDataFormat(fmt6.getFormat("@"));
//		style33.setFillForegroundColor(IndexedColors.DARK_RED.getIndex());
//		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);




		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font32);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle styleRighAligngt = workbook.createCellStyle();
		styleRighAligngt.setFont(font31);
		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
		styleRighAligngt.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		styleRighAligngt.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAligngt.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAligngt.setBorderTop(BorderStyle.THIN);
		styleRighAligngt.setBorderBottom(BorderStyle.THIN);
		styleRighAligngt.setBorderRight(BorderStyle.THIN);
		styleRighAligngt.setBorderLeft(BorderStyle.THIN);


		
		headerCell01.setCellValue("Remarks");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Count of Cases");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Spool Amount Match with Call Disc.");
		headerCell03.setCellStyle(style32);

		headerCell04.setCellValue(vol1);
		headerCell04.setCellStyle(styleRighAlign);

//		System.out.println(vol1);

		
		headerCell05.setCellValue("No Amount in Call Disc.");
		headerCell05.setCellStyle(style32);

		headerCell06.setCellValue(vol2);
		headerCell06.setCellStyle(styleRighAlign);
		
		headerCell07.setCellValue("Spool Amount Not Match with Call Disc");
		headerCell07.setCellStyle(style33);

		headerCell08.setCellValue(vol3);
		headerCell08.setCellStyle(styleRighAlign);

		headerCell09.setCellValue("No Amt and No call log found in CNC");
		headerCell09.setCellStyle(style32);
		
		headerCell010.setCellValue(vol4);
		headerCell010.setCellStyle(styleRighAlign);
		
		
		
		headerCell011.setCellValue("Grand Total");
		headerCell011.setCellStyle(style30);
		
		headerCell012.setCellValue(vol1+vol2+vol3+vol4);
		headerCell012.setCellStyle(styleRighAligngt);
		
		
		
		
		
		
		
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
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);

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

		headerCell1.setCellValue("PRN");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Customer Name");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Contract No");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Call ID");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Gross Amount");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Net Amt.");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Product Code");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Reqn Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Payment Reason");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Type");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Category");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Call log date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Disbursal Date");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Entity");
		headerCell16.setCellStyle(style);


		headerCell17.setCellValue("ChannelDescription9");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("CallDescription");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Amt2");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Tag1");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Flag");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Remarks");
		headerCell22.setCellStyle(style);


		List<ExRefundModel> transactionList = cncexportservice.exRefundfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prn = empDataRow.createCell(0);
			XSSFCell customerName = empDataRow.createCell(1);
			XSSFCell contractNo = empDataRow.createCell(2);
			XSSFCell callId = empDataRow.createCell(3);
			XSSFCell grossAmount = empDataRow.createCell(4);
			XSSFCell netAmt = empDataRow.createCell(5);
			XSSFCell tdsAmt = empDataRow.createCell(6);
			XSSFCell clientId = empDataRow.createCell(7);
			XSSFCell productCode = empDataRow.createCell(8);
			XSSFCell reqnType = empDataRow.createCell(9);
			XSSFCell paymentReason = empDataRow.createCell(10);
			XSSFCell type = empDataRow.createCell(11);
			XSSFCell category = empDataRow.createCell(12);
			XSSFCell callLogDate = empDataRow.createCell(13);
			XSSFCell disbursalDate = empDataRow.createCell(14);
			XSSFCell entity = empDataRow.createCell(15);
			XSSFCell channelDescription9 = empDataRow.createCell(16);
			XSSFCell callDescription = empDataRow.createCell(17);
			XSSFCell amt2 = empDataRow.createCell(18);
			XSSFCell tag = empDataRow.createCell(19);
			XSSFCell flag = empDataRow.createCell(20);
			XSSFCell remarks = empDataRow.createCell(21);

			prn.setCellValue(transactionList.get(row - 1).getPrn());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			grossAmount.setCellValue(transactionList.get(row - 1).getGrossAmount());
			netAmt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsAmt.setCellValue(transactionList.get(row - 1).getTdsAmt());
			clientId.setCellValue(transactionList.get(row - 1).getClientId());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			type.setCellValue(transactionList.get(row - 1).getType());
			category.setCellValue(transactionList.get(row - 1).getCategory());
			callLogDate.setCellValue(transactionList.get(row - 1).getCallLogDate());
			disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			entity.setCellValue(transactionList.get(row - 1).getEntity());
			channelDescription9.setCellValue(transactionList.get(row - 1).getChannelDescription9());
			callDescription.setCellValue(transactionList.get(row - 1).getCallDescription());
			amt2.setCellValue(transactionList.get(row - 1).getAmt2());
			tag.setCellValue(transactionList.get(row - 1).getTag1());
			flag.setCellValue(transactionList.get(row - 1).getFlag());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());


			prn.setCellStyle(style1);
			customerName.setCellStyle(style1);
			contractNo.setCellStyle(style1);
			callId.setCellStyle(style1);
			grossAmount.setCellStyle(style1);
			netAmt.setCellStyle(style1);
			tdsAmt.setCellStyle(style1);
			clientId.setCellStyle(style1);
			productCode.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			type.setCellStyle(style1);
			category.setCellStyle(style1);
			callLogDate.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			entity.setCellStyle(style1);
			channelDescription9.setCellStyle(style1);
			callDescription.setCellStyle(style1);
			amt2.setCellStyle(style1);
			tag.setCellStyle(style1);
			flag.setCellStyle(style1);
			remarks.setCellStyle(style1);


		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/payout/Cncbased Export/Ex Refund/Ex-RefundExport" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/payout/Cncbased Export/Ex Refund/Ex-RefundExport"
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
