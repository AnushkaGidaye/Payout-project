package com.prodata.Payoutprocess.Disbursal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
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
import com.prodata.Payoutprocess.model.GAPivotModel;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;
import com.prodata.Payoutprocess.repo.impl.GroupAsiaRepoImpl;


@Service
public class GroupAsiaMonthExportCont implements ExportProcessor {

	@Autowired
	GroupAsiaRepo groupAsiaRepo;
	
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	GroupAsiaRepoImpl asiaRepoImpl;
	
	DecimalFormat formatter=new DecimalFormat("#,###");

	int prorow=0;

	    private void gaSummary(XSSFWorkbook workbook, XSSFSheet sheet1,String startdate, String enddate) {

	        int prorow = 0;

	        List<GroupAsiaModel> gaList = asiaRepoImpl.PivotStatus(startdate,enddate);

	        // ================= HEADER =================
	        XSSFRow headerRow = sheet1.createRow(++prorow);

	        String[] headers = {"Final Remark", "Disbursal Date", "Count of PRN", "Sum of Net Amount"};

	        XSSFFont fontHeader = workbook.createFont();
	        fontHeader.setFontName("Mulish SemiBold");
	        fontHeader.setColor(IndexedColors.WHITE.getIndex());
	        fontHeader.setBold(true);
	        fontHeader.setFontHeightInPoints((short) 11);

	        XSSFFont fontNormal = workbook.createFont();
	        fontNormal.setFontName("Mulish SemiBold");
	        fontNormal.setFontHeightInPoints((short) 11);

	        XSSFCellStyle styleHeader = workbook.createCellStyle();
	        styleHeader.setFont(fontHeader);
	        styleHeader.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
	        styleHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	        styleHeader.setBorderTop(BorderStyle.THIN);
	        styleHeader.setBorderBottom(BorderStyle.THIN);
	        styleHeader.setBorderLeft(BorderStyle.THIN);
	        styleHeader.setBorderRight(BorderStyle.THIN);

	        XSSFCellStyle styleNormal = workbook.createCellStyle();
	        styleNormal.setFont(fontNormal);
	        styleNormal.setBorderTop(BorderStyle.THIN);
	        styleNormal.setBorderBottom(BorderStyle.THIN);
	        styleNormal.setBorderLeft(BorderStyle.THIN);
	        styleNormal.setBorderRight(BorderStyle.THIN);

	        XSSFCellStyle styleRight = workbook.createCellStyle();
	        styleRight.cloneStyleFrom(styleNormal);
	        styleRight.setAlignment(HorizontalAlignment.RIGHT);

	        XSSFCellStyle styleTotal = workbook.createCellStyle();
	        styleTotal.cloneStyleFrom(styleHeader);
	        styleTotal.setAlignment(HorizontalAlignment.RIGHT);

	        for (int i = 0; i < headers.length; i++) {
	            XSSFCell cell = headerRow.createCell(i);
	            cell.setCellValue(headers[i]);
	            cell.setCellStyle(styleHeader);
	        }

	        // ================= GROUPING =================
	        int gaCount = 0;
	        double gaNetAmount = 0;
	        String finalRem = "";

	        Map<String, Set<String>> dateMap = new HashMap<>();
	        List<GAPivotModel> gaSumList = new ArrayList<>();

	        for (int i = 0; i < gaList.size(); i++) {

	            String currentStatus = gaList.get(i).getFinalRemark();
	            String currentDate = gaList.get(i).getDisbursalDate();

	            // store all dates
	            dateMap.putIfAbsent(currentStatus, new LinkedHashSet<>());
	            if (currentDate != null) {
	                dateMap.get(currentStatus).add(currentDate);
	            }

	            // group change
	            if (!finalRem.equalsIgnoreCase(currentStatus)) {

	                if (!finalRem.isEmpty()) {
	                    gaSumList.add(new GAPivotModel(
	                            finalRem,
	                            String.valueOf(gaCount),
	                            String.valueOf(gaNetAmount)
	                    ));
	                }

	                finalRem = currentStatus;
	                gaCount = 0;
	                gaNetAmount = 0;
	            }

	            gaCount += gaList.get(i).getCount();
	            gaNetAmount += gaList.get(i).getGrossAmountSummary();
	        }

	        // last record
	        if (!finalRem.isEmpty()) {
	            gaSumList.add(new GAPivotModel(
	                    finalRem,
	                    String.valueOf(gaCount),
	                    String.valueOf(gaNetAmount)
	            ));
	        }

	        // ================= WRITE DATA =================

	        
	     // ================= WRITE DATA (ROW-WISE PER DATE) =================
	        
	        Map<String, Integer> countMap = new HashMap<>();
	        Map<String, Double> amountMap = new HashMap<>();

	        // 🔹 Step 1: SUM all rows first
	        for (GroupAsiaModel data : gaList) {

	            String status = data.getFinalRemark().toUpperCase();

	            countMap.put(status,
	                countMap.getOrDefault(status, 0) + data.getCount());

	            amountMap.put(status,
	                amountMap.getOrDefault(status, 0.0) + data.getGrossAmountSummary());
	        }
	        
	        
	        Set<String> printed = new HashSet<>();

	        for (int i = 0; i < gaList.size(); i++) {

	            String status = gaList.get(i).getFinalRemark().toUpperCase();
	            String date = gaList.get(i).getDisbursalDate();

	            boolean isSingleRowStatus =
	                    status.contains("REVERSAL") ||
	                    status.contains("REVERSED") ||
	                    status.contains("HOLD") ||
	                    status.equals("DISBURSAL_ELIGIBLE");

	            // ✅ Skip only for single-row statuses
	            if (isSingleRowStatus && printed.contains(status)) {
	                continue;
	            }

	            XSSFRow row = sheet1.createRow(++prorow);

	            // ✅ Final Remark
	            String finalRemarkDisplay = "";
	            if (!printed.contains(status)) {
//	                if (status.contains("HOLD")) {
//	                    finalRemarkDisplay = "Hold";
//	                } else if (status.contains("REVERSAL") || status.contains("REVERSED")) {
//	                    finalRemarkDisplay = "PRN Reversed";
//	                } else {
//	                    finalRemarkDisplay = gaList.get(i).getFinalRemark();
//	                }
	            	
	            	   finalRemarkDisplay = gaList.get(i).getFinalRemark(); // ✅ EXACT DB VALUE
	            }

	            // ✅ Disbursal Date
	            String disbursalDate;
	            if (status.contains("REVERSAL") || status.contains("REVERSED")) {
	                disbursalDate = "PRN Reversed";

	            } else if (status.equals("DISBURSAL_ELIGIBLE")) {
	                disbursalDate = "Pending";

	            } else if (status.contains("HOLD FOR SAMPLING")) {
	                disbursalDate = "Hold";

	            } else if (status.contains("HOLD IN CORDYS")) {
	                disbursalDate = "Hold";

	            } else if (status.contains("HOLD FOR EXCEPTION")) {
	                disbursalDate = "Hold";

	            } else {
	                disbursalDate = date; // ✅ PROCESSED multiple dates
	            }

	            // ✅ Count & Amount
	            int totalCount;
	            double totalAmount;

	            if (isSingleRowStatus) {
	                totalCount = countMap.get(status);
	                totalAmount = amountMap.get(status);
	            } else {
	                totalCount = gaList.get(i).getCount(); // per row
	                totalAmount = gaList.get(i).getGrossAmountSummary();
	            }

	            row.createCell(0).setCellValue(finalRemarkDisplay);
	            row.getCell(0).setCellStyle(styleNormal);

	            row.createCell(1).setCellValue(disbursalDate);
	            row.getCell(1).setCellStyle(styleNormal);

	            row.createCell(2).setCellValue(formatter.format(totalCount));
	            row.getCell(2).setCellStyle(styleRight);

	            row.createCell(3).setCellValue(formatter.format(totalAmount));
	            row.getCell(3).setCellStyle(styleRight);

	            printed.add(status);
	        }
	        
	        
	        // ================= GRAND TOTAL =================
	        ++prorow;

	        int countPrn = jdbcTemplate.queryForObject(
	                "SELECT COUNT(*) FROM MasterFileConso", Integer.class);

	        double sumNet = jdbcTemplate.queryForObject(
	                "SELECT SUM(TRY_CONVERT(decimal(18,2), REPLACE(LTRIM(RTRIM(payamt)), ',', ''))) FROM MasterFileConso",
	                Double.class);

	        XSSFRow totalRow = sheet1.createRow(prorow);

	        totalRow.createCell(0).setCellValue("Grand Total");
	        totalRow.getCell(0).setCellStyle(styleHeader);

	        totalRow.createCell(1).setCellValue("");
	        totalRow.getCell(1).setCellStyle(styleHeader);

	        totalRow.createCell(2).setCellValue(countPrn);
	        totalRow.getCell(2).setCellStyle(styleTotal);

	        totalRow.createCell(3).setCellValue(sumNet);
	        totalRow.getCell(3).setCellStyle(styleTotal);
	    }
	    
	   
	    
	    
	    
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		
        XSSFSheet sheet1=workbook.createSheet("Summary");

        gaSummary(workbook,sheet1, startdate,  enddate);
		
		
		
//		XSSFSheet sheet1 = workbook.createSheet("Table");
//		XSSFRow rowHeader01 = sheet1.createRow(1);
//		XSSFCell headerCell01 = rowHeader01.createCell(0);
//        XSSFCell headerCell02 = rowHeader01.createCell(1);
//		XSSFCell headerCell03 = rowHeader01.createCell(2);
//		XSSFCell headerCell04 = rowHeader01.createCell(3);
//		
//		
//		XSSFFont font30 = workbook.createFont();
//		font30.setFontName("Mulish SemiBold");
//		font30.setFontHeightInPoints((short) 11);
//		font30.setBold(false);
//
//		XSSFFont font31 = workbook.createFont();
//		font31.setFontName("Mulish SemiBold");
//		font31.setColor(IndexedColors.WHITE.getIndex());
//		font31.setBold(true);
//		font31.setFontHeightInPoints((short) 11);
//		
//		XSSFFont font32 = workbook.createFont();
//		font32.setFontName("Mulish SemiBold");
//		font32.setColor(IndexedColors.BLACK.getIndex());
//		font32.setBold(true);
//		font32.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt6 = workbook.createDataFormat();
//		CellStyle cellStyle31 = workbook.createCellStyle();
//		cellStyle31.setDataFormat(fmt6.getFormat("@"));
//
//		XSSFCellStyle style30 = workbook.createCellStyle();
//		style30.setFont(font31);
//		style30.setDataFormat(fmt6.getFormat("@"));
//		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style30.setBorderTop(BorderStyle.THIN);
//		style30.setBorderBottom(BorderStyle.THIN);
//		style30.setBorderRight(BorderStyle.THIN);
//		style30.setBorderLeft(BorderStyle.THIN);
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
//	
//		
//		XSSFCellStyle style32 = workbook.createCellStyle();
//		style32.setFont(font32);
//		style32.setDataFormat(fmt6.getFormat("@"));
//		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style32.setBorderTop(BorderStyle.THIN);
//		style32.setBorderBottom(BorderStyle.THIN);
//		style32.setBorderRight(BorderStyle.THIN);
//		style32.setBorderLeft(BorderStyle.THIN);
//		
//		
//		XSSFCellStyle style33 = workbook.createCellStyle();
//		style33.setFont(font32);
//		style33.setDataFormat(fmt6.getFormat("@"));
//		style33.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
//		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
////		style33.setBorderTop(BorderStyle.THIN);
////		style33.setBorderBottom(BorderStyle.THIN);
////		style33.setBorderRight(BorderStyle.THIN);
////		style33.setBorderLeft(BorderStyle.THIN);
//		
//
//
//
//		XSSFCellStyle style31 = workbook.createCellStyle();
//		style31.setFont(font30);
//		style31.setDataFormat(fmt6.getFormat("@"));
//		style31.setBorderTop(BorderStyle.THIN);
//		style31.setBorderBottom(BorderStyle.THIN);
//		style31.setBorderRight(BorderStyle.THIN);
//		style31.setBorderLeft(BorderStyle.THIN);
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("B7:B11"));
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:B21"));
//
//		headerCell01.setCellValue("Final Remark");
//		headerCell01.setCellStyle(style30);
//		
//		headerCell02.setCellValue("Disbursal Date");
//		headerCell02.setCellStyle(style30);
//		
//		headerCell03.setCellValue("Count of PRN");
//		headerCell03.setCellStyle(style30);
//
//		headerCell04.setCellValue("Sum of Net Amount");
//		headerCell04.setCellStyle(style30);
//
//
//
//		String query = "SELECT final_status, " +
//	            "FORMAT(TRY_CONVERT(date, disbursal_date, 105), 'dd-MMM-yy') AS disbursal_date, " +
//	            "COUNT(reqnno) AS count_of_prn, " +
//	            "SUM(TRY_CONVERT(decimal(18,2), REPLACE(LTRIM(RTRIM(payamt)), ',', ''))) AS net_amount " +
//	            "FROM MasterFileConso " +
//	            "GROUP BY final_status, FORMAT(TRY_CONVERT(date, disbursal_date, 105), 'dd-MMM-yy') " +
//	            "ORDER BY final_status, MIN(TRY_CONVERT(date, disbursal_date, 105))";
//
//	   
//		  PreparedStatement ps = conn.prepareStatement(query);
//		    ResultSet rs = ps.executeQuery();
//
//
//
//	    // 👉 header code tujh already aahe (skip karto)
//
//	    int rowNum = 2;
//	    String prevStatus = "";
//	    int startRow = rowNum;
//	    
//	  
//
//	    while (rs.next()) {
//
//	        XSSFRow row = sheet1.createRow(rowNum);
//
//	        // 🔥 DB madhun data ghe
//	        String status = rs.getString("final_status");
//	        String date = rs.getString("disbursal_date");
//	        int count = rs.getInt("count_of_prn");
//	        double amount = rs.getDouble("net_amount");
//
//	        // 👉 Excel madhe set kar
//	        row.createCell(0).setCellValue(status);
//	        row.createCell(1).setCellValue(date);
//	        row.createCell(2).setCellValue(count);
//	        row.createCell(3).setCellValue(amount);
//
//	        // 👉 Merge logic (pivot look)
//	        if (!status.equals(prevStatus)) {
//	            if (rowNum - 1 > startRow) {
//	                sheet1.addMergedRegion(
//	                        new CellRangeAddress(startRow, rowNum - 1, 0, 0)
//	                );
//	            }
//	            startRow = rowNum;
//	            prevStatus = status;
//	        }
//
//	        rowNum++;
//	    }
//
//	    // last merge
//	    if (rowNum - 1 > startRow) {
//	        sheet1.addMergedRegion(
//	                new CellRangeAddress(startRow, rowNum - 1, 0, 0)
//	        );
//	    }
//
//	    
		
		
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
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);

		XSSFFont font = workbook.createFont();
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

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

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Customer Name");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Contract No");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Gross Amount");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Net Amount");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Clien ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Reqn type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Payment Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("REQNBCDE");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Pay Date");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Auth Date");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Disbursal Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Status/Decision");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Remarks");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("BANK REJECION");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Product Code");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Product Name");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("UTR NUMBER");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("DESCR");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("APLNNO");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("AGNNUM");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("SACODE");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("LANNO");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("MBRNO");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("DPNNO");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Policy number");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Final Remark");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("SPOOL NAME");
		headerCell30.setCellStyle(style);

		List<GAModel> transactionList = groupAsiaRepo.groupAsiaTot(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
            XSSFCell date = empDataRow.createCell(0);
            XSSFCell customerName = empDataRow.createCell(1);
            XSSFCell prn = empDataRow.createCell(2);
            XSSFCell contractNo = empDataRow.createCell(3);
            XSSFCell grossAmount = empDataRow.createCell(4);
            XSSFCell netAmount = empDataRow.createCell(5);
            XSSFCell tdsAmt = empDataRow.createCell(6);
            XSSFCell clientId = empDataRow.createCell(7);
            XSSFCell reqnType = empDataRow.createCell(8);
            XSSFCell paymentReason = empDataRow.createCell(9);
            XSSFCell reqnbcde = empDataRow.createCell(10);
            XSSFCell payDate = empDataRow.createCell(11);
            XSSFCell authDate = empDataRow.createCell(12);
            XSSFCell disbursalDate = empDataRow.createCell(13);
            XSSFCell statusDecision = empDataRow.createCell(14);
            XSSFCell remarks = empDataRow.createCell(15);
            XSSFCell bankRejection = empDataRow.createCell(16);
            XSSFCell productCode = empDataRow.createCell(17);
            XSSFCell productName = empDataRow.createCell(18);
            XSSFCell utrNumber = empDataRow.createCell(19);
            XSSFCell descr = empDataRow.createCell(20);
            XSSFCell aplnno = empDataRow.createCell(21);
            XSSFCell agnnum = empDataRow.createCell(22);
            XSSFCell sacode = empDataRow.createCell(23);
            XSSFCell lanno = empDataRow.createCell(24);
            XSSFCell mbrno = empDataRow.createCell(25);
            XSSFCell dpnno = empDataRow.createCell(26);
            XSSFCell policyNumber = empDataRow.createCell(27);
            XSSFCell finalRemark = empDataRow.createCell(28);
            XSSFCell spoolName = empDataRow.createCell(29);

            
            date.setCellValue(transactionList.get(row - 1).getDate());
            customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
            prn.setCellValue(transactionList.get(row - 1).getPrn());
            contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
            grossAmount.setCellValue(transactionList.get(row - 1).getGrossAmount());
            netAmount.setCellValue(transactionList.get(row - 1).getNetAmount());
            tdsAmt.setCellValue(transactionList.get(row - 1).getTdsAmt());
            clientId.setCellValue(transactionList.get(row - 1).getClientId());
            reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
            paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
            reqnbcde.setCellValue(transactionList.get(row - 1).getReqnbcde());
            payDate.setCellValue(transactionList.get(row - 1).getPayDate());
            authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
            disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
            statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
            remarks.setCellValue(transactionList.get(row - 1).getRemarks());
            bankRejection.setCellValue(transactionList.get(row - 1).getBankRejection());
            productCode.setCellValue(transactionList.get(row - 1).getProductCode());
            productName.setCellValue(transactionList.get(row - 1).getProductName());
            utrNumber.setCellValue(transactionList.get(row - 1).getUtrNumber());
            descr.setCellValue(transactionList.get(row - 1).getDescr());
            aplnno.setCellValue(transactionList.get(row - 1).getAplnno());
            agnnum.setCellValue(transactionList.get(row - 1).getAgnnum());
            sacode.setCellValue(transactionList.get(row - 1).getSacode());
            lanno.setCellValue(transactionList.get(row - 1).getLanno());
            mbrno.setCellValue(transactionList.get(row - 1).getMbrno());
            dpnno.setCellValue(transactionList.get(row - 1).getDpnno());
            policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNumber());
            finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
            spoolName.setCellValue(transactionList.get(row - 1).getSpoolName());
            
            
            customerName.setCellStyle(style1);
            prn.setCellStyle(style1);
            contractNo.setCellStyle(style1);
            grossAmount.setCellStyle(style1);
            netAmount.setCellStyle(style1);
            tdsAmt.setCellStyle(style1);
            clientId.setCellStyle(style1);
            reqnType.setCellStyle(style1);
            paymentReason.setCellStyle(style1);
            reqnbcde.setCellStyle(style1);
            payDate.setCellStyle(style1);
            authDate.setCellStyle(style1);
            disbursalDate.setCellStyle(style1);
            statusDecision.setCellStyle(style1);
            remarks.setCellStyle(style1);
            bankRejection.setCellStyle(style1);
            productCode.setCellStyle(style1);
            productName.setCellStyle(style1);
            utrNumber.setCellStyle(style1);
            descr.setCellStyle(style1);
            aplnno.setCellStyle(style1);
            agnnum.setCellStyle(style1);
            sacode.setCellStyle(style1);
            lanno.setCellStyle(style1);
            mbrno.setCellStyle(style1);
            dpnno.setCellStyle(style1);
            policyNumber.setCellStyle(style1);
            finalRemark.setCellStyle(style1);
            spoolName.setCellStyle(style1);
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/Group Asia TOT Conso" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/Group Asia TOT Conso"
					+ today + ".xlsx";
			File file = new File(fileName);
			// System.out.println("file name is............. " + file);
			String filename = file.toString();
			// System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
