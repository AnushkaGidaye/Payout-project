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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_ClientMergerFile;
import com.prodata.Payoutprocess.repo.ClientMergerRepo;

@Service
public class Client_Merger_Exclude_Export implements ExportProcessor{

	

	@Autowired
	ClientMergerRepo  clientMergerRepo;
	

	@Autowired
	JdbcTemplate jdbctemplate;
	
	int prorow = 0;
	
	

	private void firstTable(XSSFWorkbook workbook, XSSFSheet sheet2,String startdate, String enddate, HttpSession s) {

	
	int volexc = jdbctemplate.queryForObject(
			"select count(*) from [payout].[dbo].[ClientMergerConso] where  chqEleTot is not null and pymtSurc !='IA'  and  upl_date between '"	+ startdate + "' and '" + enddate + "'",
			Integer.class);
	
		
	int volelec = jdbctemplate.queryForObject(
			"select count(*) from [payout].[dbo].[ClientMergerConso] where  reqnType!='1'  and chqEleTot is null and pymtSurc !='IA' and  epmcount > '1' and  upl_date between '"	+ startdate + "' and '" + enddate + "'",
			Integer.class);
	

	int volchq = jdbctemplate.queryForObject(
			"select count(*) from [payout].[dbo].[ClientMergerConso] where  reqnType='1'  and chqEleTot is null and pymtSurc !='IA' and  epmcount > '1' and  upl_date between '"	+ startdate + "' and '" + enddate + "'",
			Integer.class);
	
	
		
	int volTotal = jdbctemplate.queryForObject(
		    "SELECT " +
		    "SUM(CASE WHEN chqEleTot IS NOT NULL AND pymtSurc != 'IA' THEN 1 ELSE 0 END) + " +
		    "SUM(CASE WHEN reqnType != '1' AND chqEleTot IS NULL AND pymtSurc != 'IA' AND epmcount > 1 THEN 1 ELSE 0 END) + " +
		    "SUM(CASE WHEN reqnType = '1' AND chqEleTot IS NULL AND pymtSurc != 'IA' AND epmcount > 1 THEN 1 ELSE 0 END) " +
		    "FROM [payout].[dbo].[ClientMergerConso] " +
		    "WHERE upl_date BETWEEN '" + startdate + "' AND '" + enddate + "'",
		    Integer.class
		);

		

	
//	int volTotal = jdbctemplate.queryForObject(
//			"select count(*) from [payout].[dbo].[ClientMergerConso] where  upl_date between '"	+ startdate + "' and '" + enddate + "'",
//			Integer.class);

	
	XSSFFont font30 = workbook.createFont();
	font30.setFontName("Mulish SemiBold");
	font30.setFontHeightInPoints((short) 11);
	font30.setBold(false);
	
	XSSFFont font31 = workbook.createFont();
	font31.setFontName("Mulish SemiBold");
	font31.setColor(IndexedColors.WHITE.getIndex());
	font31.setBold(false);
	font31.setFontHeightInPoints((short) 11);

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
//	sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
	

	XSSFCellStyle style31 = workbook.createCellStyle();
	style31.setFont(font30);
	style31.setDataFormat(fmt6.getFormat("@"));
	style31.setBorderTop(BorderStyle.THIN);
	style31.setBorderBottom(BorderStyle.THIN);
	style31.setBorderRight(BorderStyle.THIN);
	style31.setBorderLeft(BorderStyle.THIN);
//	sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));



	XSSFRow rowHeader01 = sheet2.createRow(++prorow);
	XSSFCell headerCell01 = rowHeader01.createCell(0);
	XSSFCell headerCell02 = rowHeader01.createCell(1);

	
	
	
	XSSFRow rowHeader02 = sheet2.createRow(++prorow);
	XSSFCell headerCell03 = rowHeader02.createCell(0);
	XSSFCell headerCellv1 = rowHeader02.createCell(1);
	
	
	XSSFRow rowHeader03 = sheet2.createRow(++prorow);
	XSSFCell headerCell04 = rowHeader03.createCell(0);
	XSSFCell headerCellv2 = rowHeader03.createCell(1);
	
	
	XSSFRow rowHeader04 = sheet2.createRow(++prorow);
	XSSFCell headerCell05 = rowHeader04.createCell(0);
	XSSFCell headerCellv3 = rowHeader04.createCell(1);
	
	XSSFRow rowHeader05 = sheet2.createRow(++prorow);
	XSSFCell headerCell06 = rowHeader05.createCell(0);
	XSSFCell headerCellv4 = rowHeader05.createCell(1);
	
	
	
	headerCell01.setCellValue("Status");
	headerCell01.setCellStyle(style30);
	
	headerCell02.setCellValue("Count");
	headerCell02.setCellStyle(style30);
	
	
	
	
	
	
	headerCell03.setCellValue("Exclude");
	headerCell03.setCellStyle(style31);
	
	headerCellv1.setCellValue(volexc);
	headerCellv1.setCellStyle(style31);
	
	headerCell04.setCellValue("Electronic");
	headerCell04.setCellStyle(style31);
	
	headerCellv2.setCellValue(volelec);
	headerCellv2.setCellStyle(style31);
	
	
	headerCell05.setCellValue("Cheque");
	headerCell05.setCellStyle(style31);
	
	headerCellv3.setCellValue(volchq);
	headerCellv3.setCellStyle(style31);
	
	headerCell06.setCellValue("Total");
	headerCell06.setCellStyle(style30);
	
	
	headerCellv4.setCellValue(volTotal);
	headerCellv4.setCellStyle(style31);
	
	
	
	
	

			
			
			
	}

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet2 = workbook.createSheet("Table");
		
		
		firstTable(workbook, sheet2,startdate,enddate,s);		
		
		

		XSSFSheet sheet = workbook.createSheet("Not Reqiure");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell0 = rowHeader.createCell(0);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);
		XSSFCell headerCell4 = rowHeader.createCell(4);
		XSSFCell headerCell5 = rowHeader.createCell(5);
		XSSFCell headerCell6 = rowHeader.createCell(6);
		XSSFCell headerCell7 = rowHeader.createCell(7);
		XSSFCell headerCell8 = rowHeader.createCell(8);
		XSSFCell headerCell9 = rowHeader.createCell(9);
		XSSFCell headerCell10 = rowHeader.createCell(10);
		XSSFCell headerCell11 = rowHeader.createCell(11);
		XSSFCell headerCell12 = rowHeader.createCell(12);
		XSSFCell headerCell13 = rowHeader.createCell(13);
		XSSFCell headerCell14 = rowHeader.createCell(14);
		XSSFCell headerCell15 = rowHeader.createCell(15);
 		 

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

		headerCell0.setCellValue("PAYDATE");
		headerCell0.setCellStyle(style1);

		headerCell1.setCellValue("AUTHDATE");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("CLNTNUM");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("REQNNO");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("PAYAMT");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("REQNTYPE");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("CHDRNUM");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("TTMPRCNO");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("SAPNAME");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("CNTTYPE");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("PYMTSURC");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("BANKACCKEY");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("IFSC");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("BANKDESC");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("BANKKEY");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("REMARK");
		headerCell15.setCellStyle(style1);

	  List<Export_ClientMergerFile> transactionList = clientMergerRepo.ClientMergerExcludeExport(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell payDate= empDataRow.createCell(0);
			XSSFCell authDate = empDataRow.createCell(1);
			XSSFCell clntNum = empDataRow.createCell(2);
			XSSFCell reqnNo = empDataRow.createCell(3);
			XSSFCell amount = empDataRow.createCell(4);
			XSSFCell reqnType = empDataRow.createCell(5);
			XSSFCell chdrNum = empDataRow.createCell(6);
			XSSFCell ttmPrcNo = empDataRow.createCell(7);
			XSSFCell sapName= empDataRow.createCell(8);
			XSSFCell cntType = empDataRow.createCell(9);
			XSSFCell pymtSurc = empDataRow.createCell(10);
			XSSFCell bankAccKey = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell bankDesc = empDataRow.createCell(13);
			XSSFCell bankKey = empDataRow.createCell(14); 
			XSSFCell remark = empDataRow.createCell(15); 


			payDate.setCellValue(transactionList.get(row - 1).getPayDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
			reqnNo.setCellValue(transactionList.get(row - 1).getReqnNo());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			chdrNum.setCellValue(transactionList.get(row - 1).getChdrNum());
			ttmPrcNo.setCellValue(transactionList.get(row - 1).getTtmPrcNo());
			sapName.setCellValue(transactionList.get(row - 1).getSapName());
			cntType.setCellValue(transactionList.get(row - 1).getCntType());
			pymtSurc.setCellValue(transactionList.get(row - 1).getPymtSurc());
			bankAccKey.setCellValue(transactionList.get(row - 1).getBankAccKey());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			bankDesc.setCellValue(transactionList.get(row - 1).getBankDesc());
			bankKey.setCellValue(transactionList.get(row - 1).getBankKey());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
				 

			payDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
			reqnNo.setCellStyle(style1);
			amount.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			chdrNum.setCellStyle(style1);
			ttmPrcNo.setCellStyle(style1);
			sapName.setCellStyle(style1);
			cntType.setCellStyle(style1);
			pymtSurc.setCellStyle(style1);
			bankAccKey.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			bankDesc.setCellStyle(style1);
			bankKey.setCellStyle(style1);
			remark.setCellStyle(style1);
			 
		 
		}
 
		
		XSSFSheet sheet1 = workbook.createSheet("Electronic");
		XSSFRow rowHeader1 = sheet1.createRow(0);
		
		XSSFCell headerCell16 = rowHeader1.createCell(0);
		XSSFCell headerCell17 = rowHeader1.createCell(1);
		XSSFCell headerCell18 = rowHeader1.createCell(2);
		XSSFCell headerCell19 = rowHeader1.createCell(3);
		XSSFCell headerCell20 = rowHeader1.createCell(4);
		XSSFCell headerCell21 = rowHeader1.createCell(5);
		XSSFCell headerCell22 = rowHeader1.createCell(6);
		XSSFCell headerCell23 = rowHeader1.createCell(7);
		XSSFCell headerCell24 = rowHeader1.createCell(8);
		XSSFCell headerCell25 = rowHeader1.createCell(9);
		XSSFCell headerCell26 = rowHeader1.createCell(10);
		XSSFCell headerCell27 = rowHeader1.createCell(11);
		XSSFCell headerCell28 = rowHeader1.createCell(12);
		XSSFCell headerCell29 = rowHeader1.createCell(13);
		XSSFCell headerCell30 = rowHeader1.createCell(14);
		XSSFCell headerCell31 = rowHeader1.createCell(15);
		
		
		headerCell16.setCellValue("PAYDATE");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("AUTHDATE");
		headerCell17.setCellStyle(style1);

		headerCell18.setCellValue("CLNTNUM");
		headerCell18.setCellStyle(style1);

		headerCell19.setCellValue("REQNNO");
		headerCell19.setCellStyle(style1);

		headerCell20.setCellValue("PAYAMT");
		headerCell20.setCellStyle(style1);

		headerCell21.setCellValue("REQNTYPE");
		headerCell21.setCellStyle(style1);

		headerCell22.setCellValue("CHDRNUM");
		headerCell22.setCellStyle(style1);

		headerCell23.setCellValue("TTMPRCNO");
		headerCell23.setCellStyle(style1);

		headerCell24.setCellValue("SAPNAME");
		headerCell24.setCellStyle(style1);

		headerCell25.setCellValue("CNTTYPE");
		headerCell25.setCellStyle(style1);

		headerCell26.setCellValue("PYMTSURC");
		headerCell26.setCellStyle(style1);

		headerCell27.setCellValue("BANKACCKEY");
		headerCell27.setCellStyle(style1);

		headerCell28.setCellValue("IFSC");
		headerCell28.setCellStyle(style1);

		headerCell29.setCellValue("BANKDESC");
		headerCell29.setCellStyle(style1);

		headerCell30.setCellValue("BANKKEY");
		headerCell30.setCellStyle(style1);

		headerCell31.setCellValue("REMARK");
		headerCell31.setCellStyle(style1);

		
		 List<Export_ClientMergerFile> transactionList1 = clientMergerRepo.ClientMergerExcludeElectronicExport(startdate,
					enddate);
			for (int row = 1; row <= transactionList1.size(); row++) {
				XSSFRow empDataRow = sheet1.createRow(row);

				XSSFCell payDate= empDataRow.createCell(0);
				XSSFCell authDate = empDataRow.createCell(1);
				XSSFCell clntNum = empDataRow.createCell(2);
				XSSFCell reqnNo = empDataRow.createCell(3);
				XSSFCell amount = empDataRow.createCell(4);
				XSSFCell reqnType = empDataRow.createCell(5);
				XSSFCell chdrNum = empDataRow.createCell(6);
				XSSFCell ttmPrcNo = empDataRow.createCell(7);
				XSSFCell sapName= empDataRow.createCell(8);
				XSSFCell cntType = empDataRow.createCell(9);
				XSSFCell pymtSurc = empDataRow.createCell(10);
				XSSFCell bankAccKey = empDataRow.createCell(11);
				XSSFCell ifsc = empDataRow.createCell(12);
				XSSFCell bankDesc = empDataRow.createCell(13);
				XSSFCell bankKey = empDataRow.createCell(14); 
				XSSFCell remark = empDataRow.createCell(15); 


				payDate.setCellValue(transactionList1.get(row - 1).getPayDate());
				authDate.setCellValue(transactionList1.get(row - 1).getAuthDate());
				clntNum.setCellValue(transactionList1.get(row - 1).getClntNum());
				reqnNo.setCellValue(transactionList1.get(row - 1).getReqnNo());
				amount.setCellValue(transactionList1.get(row - 1).getAmount());
				reqnType.setCellValue(transactionList1.get(row - 1).getReqnType());
				chdrNum.setCellValue(transactionList1.get(row - 1).getChdrNum());
				ttmPrcNo.setCellValue(transactionList1.get(row - 1).getTtmPrcNo());
				sapName.setCellValue(transactionList1.get(row - 1).getSapName());
				cntType.setCellValue(transactionList1.get(row - 1).getCntType());
				pymtSurc.setCellValue(transactionList1.get(row - 1).getPymtSurc());
				bankAccKey.setCellValue(transactionList1.get(row - 1).getBankAccKey());
				ifsc.setCellValue(transactionList1.get(row - 1).getIfsc());
				bankDesc.setCellValue(transactionList1.get(row - 1).getBankDesc());
				bankKey.setCellValue(transactionList1.get(row - 1).getBankKey());
				remark.setCellValue(transactionList1.get(row - 1).getRemark());
					 

				payDate.setCellStyle(style1);
				authDate.setCellStyle(style1);
				clntNum.setCellStyle(style1);
				reqnNo.setCellStyle(style1);
				amount.setCellStyle(style1);
				reqnType.setCellStyle(style1);
				chdrNum.setCellStyle(style1);
				ttmPrcNo.setCellStyle(style1);
				sapName.setCellStyle(style1);
				cntType.setCellStyle(style1);
				pymtSurc.setCellStyle(style1);
				bankAccKey.setCellStyle(style1);
				ifsc.setCellStyle(style1);
				bankDesc.setCellStyle(style1);
				bankKey.setCellStyle(style1);
				remark.setCellStyle(style1);
				 
			 
			}
	 
			


	
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

			try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/ClientMargerAutomation/ClientMergerExcludeExport/Client_Merger_Exclude_Export_" + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/ClientMargerAutomation/ClientMergerExcludeExport/Client_Merger_Exclude_Export_" + today + ".xlsx";
//			String fileName = "//c://SampleOutput/Client_Merger_Exclude_Export_" + today + ".xlsx";
		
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
