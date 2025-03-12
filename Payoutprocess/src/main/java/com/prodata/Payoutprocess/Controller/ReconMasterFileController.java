package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.model.ReconPivotModel;
import com.prodata.Payoutprocess.repo.ReconRepo;
import com.prodata.Payoutprocess.repo.impl.ReconRepoimpl;

@Service
public class ReconMasterFileController  implements ExportProcessor{
	
	
	@Autowired
	ReconRepo reconRepo;
	
	int prorow=0;

	
	@Autowired
	ReconRepoimpl reconRepoimpl;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	DecimalFormat formatter=new DecimalFormat("#,###");

		
		
		private void reconPivot(XSSFWorkbook workbook,XSSFSheet sheet1,String startdate, String enddate ) {

		

		prorow=0;
		
		List<ReconPivotModel> reconStatus=reconRepoimpl.reconPivotCountStatus(startdate,enddate);
		
		Map<String, Map<String,String>> rcMISMap=new HashMap();
		
		for(ReconPivotModel rcModel: reconStatus) {
			
			
//			 System.out.println("Before "+rcModel.getDueDate());
			
			Map<String,String> finalRemMap= rcMISMap.get(rcModel.getDueDate());
           if(finalRemMap ==null) {
        	   finalRemMap =new HashMap();
        	   rcMISMap.put(rcModel.getDueDate(), finalRemMap);
        	   finalRemMap.put(rcModel.getSource() + "#" + rcModel.getFinalRemarks(),rcModel.getCount());        	   
           }else {
        	   
        	   String sourceVal=finalRemMap.get(rcModel.getSource() + "#" + rcModel.getFinalRemarks());
            if(sourceVal==null) {
         	   finalRemMap.put(rcModel.getSource() + "#" + rcModel.getFinalRemarks(),rcModel.getCount());        	   

            }
           }
			
		}

		
		

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		XSSFCell headerCell02 = rowHeader01.createCell(1);
		XSSFCell headerCell03 = rowHeader01.createCell(2);
		XSSFCell headerCell04 = rowHeader01.createCell(3);
		XSSFCell headerCell05 = rowHeader01.createCell(4);
		XSSFCell headerCell06 = rowHeader01.createCell(5);

		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell07 = rowHeader02.createCell(0);
		XSSFCell headerCell08 = rowHeader02.createCell(1);
		XSSFCell headerCell09 = rowHeader02.createCell(2);
		XSSFCell headerCell10 = rowHeader02.createCell(3);
		XSSFCell headerCell11 = rowHeader02.createCell(4);
		XSSFCell headerCell12 = rowHeader02.createCell(5);
		
		
		
		

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:C2"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("D2:E2"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("A2:A3"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("F2:F3"));


		
		

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("A11:A13"));
		
		
		
		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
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
		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
		styleRighAligngt.setBorderTop(BorderStyle.THIN);
		styleRighAligngt.setBorderBottom(BorderStyle.THIN);
		styleRighAligngt.setBorderRight(BorderStyle.THIN);
		styleRighAligngt.setBorderLeft(BorderStyle.THIN);
		

		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font30);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setAlignment(HorizontalAlignment.RIGHT);
		style32.setDataFormat(fmt6.getFormat("@"));
        style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font30);
		style33.setDataFormat(fmt6.getFormat("@"));
		style33.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);

		
		headerCell01.setCellValue("");
		headerCell01.setCellStyle(style30);

		
		headerCell02.setCellValue("Base");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("");
		headerCell03.setCellStyle(style30);
		
		headerCell04.setCellValue("Non Base");
		headerCell04.setCellStyle(style30);


		headerCell05.setCellValue("");
		headerCell05.setCellStyle(style30);
		
		headerCell06.setCellValue("");
		headerCell06.setCellStyle(style30);


		headerCell07.setCellValue("Due Date");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Not Processed");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("Processed");
		headerCell09.setCellStyle(style30);

		headerCell10.setCellValue("Not Processed");
		headerCell10.setCellStyle(style30);

		headerCell11.setCellValue("Processed");
		headerCell11.setCellStyle(style30);
		
		headerCell12.setCellValue("Grand Total");
		headerCell12.setCellStyle(style30);
	
		
		

		
		List<String> sortedKeys =new ArrayList<>(rcMISMap.keySet());
		
		Collections.sort(sortedKeys);
		
		Set<Entry<String,Map<String,String>>> entrySet=rcMISMap.entrySet();
		
		for(String key: sortedKeys) {
			
			
			Map<String,String>valueMap=(Map<String, String>) rcMISMap.get(key);
		
            String basNotPro = valueMap.get("Base#Not Processed") == null ? "" : valueMap.get("Base#Not Processed");
            String basPro = valueMap.get("Base#Processed") == null ? "" : valueMap.get("Base#Processed");
           
            String nonBasNotPro = valueMap.get("Non Base#Not Processed") == null ? "" : valueMap.get("Non Base#Not Processed");
            String nonBasPro = valueMap.get("Non Base#Processed") == null ? "" : valueMap.get("Non Base#Processed");

            int grandTotal =(basNotPro.isEmpty() ? 0:Integer.parseInt(basNotPro))+
            		(basPro.isEmpty() ? 0:Integer.parseInt(basPro))+
            		(nonBasNotPro.isEmpty() ? 0:Integer.parseInt(nonBasNotPro))+
            		(nonBasPro.isEmpty() ? 0:Integer.parseInt(nonBasPro));

		
			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
            XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
            XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
			

			headerCellnris.setCellValue(key);
			headerCellnris.setCellStyle(style31);
			
			headerCellnris0.setCellValue(basNotPro);
			headerCellnris0.setCellStyle(styleRighAlign);
			

		    headerCellnris1.setCellValue(basPro);
			headerCellnris1.setCellStyle(styleRighAlign);

			headerCellnris2.setCellValue(nonBasNotPro);
			headerCellnris2.setCellStyle(styleRighAlign);
			
			headerCellnris3.setCellValue(nonBasPro);
			headerCellnris3.setCellStyle(styleRighAlign);
			

			headerCellnris4.setCellValue(grandTotal);
			headerCellnris4.setCellStyle(styleRighAlign);
			
		}
		
		
		// Grand Total

		// ===========================================================================================================================

			++prorow;
			
			int baseNotProTot=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_ReconWorkingBaseFile] where [Source]='Base' and FinalRemarks='Not Processed' and convert(date,DueDate,105)  between '" + startdate + "' and '" + enddate + "'", Integer.class);
			
			int baseProTot=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_ReconWorkingBaseFile] where [Source]='Base' and FinalRemarks='Processed' and convert(date,DueDate,105)  between '" + startdate + "' and '" + enddate + "'", Integer.class);

			int nonBaseNotProTot=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_ReconWorkingBaseFile] where [Source]='Non Base' and FinalRemarks='Not Processed' and convert(date,DueDate,105)  between '" + startdate + "' and '" + enddate + "'", Integer.class);

			int nonBaseProTot=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_ReconWorkingBaseFile] where [Source]='Non Base' and FinalRemarks='Processed' and convert(date,DueDate,105)  between '" + startdate + "' and '" + enddate + "'", Integer.class);

			int allTot=jdbcTemplate.queryForObject("select COUNT(*) from [payout].[dbo].[tbl_ReconWorkingBaseFile]", Integer.class);
	
			XSSFRow TotalBRow = sheet1.createRow(prorow);
			XSSFCell totalBCell1 = TotalBRow.createCell(0);
			XSSFCell totalBCell2 = TotalBRow.createCell(1);
			XSSFCell totalBCell3 = TotalBRow.createCell(2);
			XSSFCell totalBCell4 = TotalBRow.createCell(3);
			XSSFCell totalBCell5 = TotalBRow.createCell(4);
			XSSFCell totalBCell6 = TotalBRow.createCell(5);


			
			totalBCell1.setCellValue("Grand Total");
			totalBCell1.setCellStyle(style30);

		    totalBCell2.setCellValue(formatter.format(baseNotProTot));
			totalBCell2.setCellStyle(styleRighAligngt);

			totalBCell3.setCellValue(formatter.format(baseProTot));
			totalBCell3.setCellStyle(styleRighAligngt);

			totalBCell4.setCellValue(formatter.format(nonBaseNotProTot));
			totalBCell4.setCellStyle(styleRighAligngt);
			

			totalBCell5.setCellValue(formatter.format(nonBaseProTot));
			totalBCell5.setCellStyle(styleRighAligngt);
			
			totalBCell6.setCellValue(formatter.format(allTot));
			totalBCell6.setCellStyle(styleRighAligngt);
			
	}
		
		@Override
		public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
				throws IOException {     
		XSSFWorkbook workbook = new XSSFWorkbook();

		
		  XSSFSheet sheet1 = workbook.createSheet("Table");

	       reconPivot(workbook, sheet1,startdate,enddate);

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
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);

		XSSFFont font = workbook.createFont();
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Mulish SemiBold");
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

		headerCell1.setCellValue("Source");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Contract No");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Due Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Type");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Product code");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Statcode");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("PRN");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Auh Date");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CLNTNUM");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYAMT");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Mode");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("App no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Customer Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Product code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Type");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("A/c no");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("IFSC");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Disbursal Date");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Remark");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Final remarks");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Ageing");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("TAT");
		headerCell22.setCellStyle(style);
		
		headerCell23.setCellValue("Delay Reason");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("UTRN/Airway bill No");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Hold reason");
		headerCell25.setCellStyle(style);

		List<ReconModel> transactionList = reconRepo.reconbaseExportfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			
			XSSFCell source = empDataRow.createCell(0);
			XSSFCell contractNo = empDataRow.createCell(1);
			XSSFCell dueDate = empDataRow.createCell(2);
			XSSFCell type = empDataRow.createCell(3);
			XSSFCell productCode = empDataRow.createCell(4);
			XSSFCell statcode = empDataRow.createCell(5);
			XSSFCell prn = empDataRow.createCell(6);
			XSSFCell authDate = empDataRow.createCell(7);
			XSSFCell clntNum = empDataRow.createCell(8);
			XSSFCell payAmt = empDataRow.createCell(9);
			XSSFCell mode = empDataRow.createCell(10);
			XSSFCell appNo = empDataRow.createCell(11);
			XSSFCell customerName = empDataRow.createCell(12);
			XSSFCell productCode2= empDataRow.createCell(13);
			XSSFCell type2 = empDataRow.createCell(14);
		    XSSFCell accNo = empDataRow.createCell(15);
			XSSFCell ifsc = empDataRow.createCell(16);
			XSSFCell disbursalDate = empDataRow.createCell(17);
			XSSFCell remark = empDataRow.createCell(18);
			XSSFCell finalRemarks = empDataRow.createCell(19);
			XSSFCell ageing = empDataRow.createCell(20);
			XSSFCell tat = empDataRow.createCell(21);
			XSSFCell delayReason = empDataRow.createCell(22);
			XSSFCell utrnAirwayBillNo = empDataRow.createCell(23);
            XSSFCell holdReason = empDataRow.createCell(24);
			

            source.setCellValue(transactionList.get(row - 1).getSource());
            contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
            dueDate.setCellValue(transactionList.get(row - 1).getDueDate());
            type.setCellValue(transactionList.get(row - 1).getType());
            productCode.setCellValue(transactionList.get(row - 1).getProductCode());
            statcode.setCellValue(transactionList.get(row - 1).getStatcode());
            prn.setCellValue(transactionList.get(row - 1).getPrn());
            authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
            clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
            payAmt.setCellValue(transactionList.get(row - 1).getPayAmt());
            mode.setCellValue(transactionList.get(row - 1).getMode());
            appNo.setCellValue(transactionList.get(row - 1).getAppNo());
            customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
            productCode2.setCellValue(transactionList.get(row - 1).getProductCode2());
            type2.setCellValue(transactionList.get(row - 1).getType());
            accNo.setCellValue(transactionList.get(row - 1).getAccNo());
            ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
            disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
            remark.setCellValue(transactionList.get(row - 1).getRemark());
            finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
            ageing.setCellValue(transactionList.get(row - 1).getAgeing());
            tat.setCellValue(transactionList.get(row - 1).getTat());
            delayReason.setCellValue(transactionList.get(row - 1).getDelayReason());
            utrnAirwayBillNo.setCellValue(transactionList.get(row - 1).getUtrnAirwayBillNo());
            holdReason.setCellValue(transactionList.get(row - 1).getHoldReason());

            source.setCellStyle(style1);
            contractNo.setCellStyle(style1);
            dueDate.setCellStyle(style1);
            type.setCellStyle(style1);
			productCode.setCellStyle(style1);
            statcode.setCellStyle(style1);
            prn.setCellStyle(style1);
            authDate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
            payAmt.setCellStyle(style1);
            mode.setCellStyle(style1);
			appNo.setCellStyle(style1);
            customerName.setCellStyle(style1);
            productCode2.setCellStyle(style1);
			type2.setCellStyle(style1);
			accNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			remark.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			ageing.setCellStyle(style1);
			tat.setCellStyle(style1);
			delayReason.setCellStyle(style1);
			utrnAirwayBillNo.setCellStyle(style1);
			holdReason.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
//				"//192.168.6.211//upload/COI Recon Automation/Output/Recon Master Export" + today + ".xlsx")) {
				"/C://ChequeAutomation/Recon Master Export" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "/C://ChequeAutomation/Recon Master Export" + today + ".xlsx";
//					+ ".xlsx";
//			String fileName = "//192.168.6.211//upload/COI Recon Automation/Output/Recon Master Export" + today
//					+ ".xlsx";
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
