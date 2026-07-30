package com.prodata.Payoutprocess.Service.impl;

import javax.servlet.http.HttpServletResponse;

//import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.SummaryExportService;

import java.util.List;
import java.util.Map;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class SummaryExportServiceImpl implements SummaryExportService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // =========================
    // SAFE HELPER METHOD
    // =========================
    private int getInt(Map<String, Object> map, String key) {
        return map.get(key) != null ? ((Number) map.get(key)).intValue() : 0;
    }

    private String getString(Map<String, Object> map, String key) {
        return map.get(key) != null ? map.get(key).toString() : "";
    }

    // =========================
    // SAVE SUMMARY DATA
    // =========================
    @Override
    public void saveSummaryExport(
            int openingMwpa, int openingEft, int openingNre, int openingAssn, int openingTof,
            int openingSdMed, int openingTpp, int openingLegal, int openingOmbudsman, int openingChequeNre,

            int freshMwpa, int freshEft, int freshNre, int freshAssn, int freshTof,
            int freshSdMed, int freshTpp, int freshLegal, int freshOmbudsman, int freshChequeNre,

            int grandMwpa, int grandEft, int grandNre, int grandAssn, int grandTof,
            int grandSdMed, int grandTpp, int grandLegal, int grandOmbudsman, int grandChequeNre,

            int identifiedMwpa, int identifiedEft, int identifiedNre, int identifiedAssn, int identifiedTof,
            int identifiedSdMed, int identifiedTpp, int identifiedLegal, int identifiedOmbudsman, int identifiedChequeNre,

            int okMwpa, int okEft, int okNre, int okAssn, int okTof,
            int okSdMed, int okTpp, int okLegal, int okOmbudsman, int okChequeNre,

            int notOkMwpa, int notOkEft, int notOkNre, int notOkAssn, int notOkTof,
            int notOkSdMed, int notOkTpp, int notOkLegal, int notOkOmbudsman, int notOkChequeNre,

            int closingMwpa, int closingEft, int closingNre, int closingAssn, int closingTof,
            int closingSdMed, int closingTpp, int closingLegal, int closingOmbudsman, int closingChequeNre,

            int openingTotal, int freshTotal, int grandTotal, int identifiedTotal,
            int okTotal, int notOkTotal, int closingTotal
    ) {

        jdbcTemplate.update(
                "DELETE FROM Summary_Export_Exceptiona3 WHERE SaveDate = CAST(GETDATE() AS DATE)"
        );

        String sql =
        	    "INSERT INTO Summary_Export_Exceptiona3 " +
        	    "(SaveDate,RowType,MWPA,EFT,NRE,ASSN,TOF,SD_MED,TPP,LEGAL1,OMBUDSMAN,CHEQUE_NRE,TOTAL) " +
        	    "VALUES (CAST(GETDATE() AS DATE),?,?,?,?,?,?,?,?,?,?,?,?)";

        jdbcTemplate.update(sql, "Opening Balance",
                openingMwpa, openingEft, openingNre, openingAssn,
                openingTof, openingSdMed, openingTpp,
                openingLegal, openingOmbudsman, openingChequeNre,
                openingTotal);

        jdbcTemplate.update(sql, "Fresh Cases",
                freshMwpa, freshEft, freshNre, freshAssn,
                freshTof, freshSdMed, freshTpp,
                freshLegal, freshOmbudsman, freshChequeNre,
                freshTotal);

        jdbcTemplate.update(sql, "Grand Total",
                grandMwpa, grandEft, grandNre, grandAssn,
                grandTof, grandSdMed, grandTpp,
                grandLegal, grandOmbudsman, grandChequeNre,
                grandTotal);

        jdbcTemplate.update(sql, "Identified",
                identifiedMwpa, identifiedEft, identifiedNre, identifiedAssn,
                identifiedTof, identifiedSdMed, identifiedTpp,
                identifiedLegal, identifiedOmbudsman, identifiedChequeNre,
                identifiedTotal);

        jdbcTemplate.update(sql, "Ok Case",
                okMwpa, okEft, okNre, okAssn,
                okTof, okSdMed, okTpp,
                okLegal, okOmbudsman, okChequeNre,
                okTotal);

        jdbcTemplate.update(sql, "Not Ok Case",
                notOkMwpa, notOkEft, notOkNre, notOkAssn,
                notOkTof, notOkSdMed, notOkTpp,
                notOkLegal, notOkOmbudsman, notOkChequeNre,
                notOkTotal);

        jdbcTemplate.update(sql, "Closing Balance",
                closingMwpa, closingEft, closingNre, closingAssn,
                closingTof, closingSdMed, closingTpp,
                closingLegal, closingOmbudsman, closingChequeNre,
                closingTotal);
    }

    // =========================
    // HEADER SAVE
    // =========================
    @Override
    public void saveHeaderData(String action1, String action2, String action3,
                               String action4, String action5, String action6, String action7) {

        jdbcTemplate.update(
                "DELETE FROM Summary_Export_Header WHERE SaveDate = CAST(GETDATE() AS DATE)"
        );

        String sql =
                "INSERT INTO Summary_Export_Header (SaveDate,TopNo,ItemName,ItemType,ActionText) " +
                        "VALUES (CAST(GETDATE() AS DATE),?,?,?,?)";

        jdbcTemplate.update(sql, 1, "Tracking of TAT", "Quantity", action1);
        jdbcTemplate.update(sql, 2, "Client level checks", "Quality", action2);
        jdbcTemplate.update(sql, 3, "TOF control", "Control", action3);
        jdbcTemplate.update(sql, 4, "D1 & D2 upload control", "Control", action4);
        jdbcTemplate.update(sql, 5, "Items not covered by CNC", "MIS", action5);
        jdbcTemplate.update(sql, 6, "Client escalations", "Complaints", action6);
        jdbcTemplate.update(sql, 7, "Customers Complaints", "Email", action7);
    }
    
    
    @Override
    public void saveTatSummary(String[] status,
                               String[] volume,
                               String[] note) {

        jdbcTemplate.update(
            "DELETE FROM TAT_SUMMARY_DETAILS WHERE SaveDate = CAST(GETDATE() AS DATE)"
        );

        String sql =
            "INSERT INTO TAT_SUMMARY_DETAILS (SaveDate, Status, Volume, Note) " +
            "VALUES (CAST(GETDATE() AS DATE), ?, ?, ?)";

        for (int i = 0; i < status.length; i++) {

            int vol = 0;

            if (volume[i] != null && !volume[i].trim().isEmpty()) {
                vol = Integer.parseInt(volume[i]);
            }

            if (vol > 0) {
                jdbcTemplate.update(sql,
                        status[i],
                        vol,
                        note[i]);
            }
        }
    }
    // =========================
    // EXCEL EXPORT (FIXED)
    // =========================
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        Workbook workbook = new XSSFWorkbook();

        // ================= SHEET 1 =================
        Sheet sheet = workbook.createSheet("SUMMARY EXPORT");

        Row header = sheet.createRow(0);
        
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

        Font font = workbook.createFont();
        font.setColor(IndexedColors.WHITE.getIndex());
        font.setBoldweight(Font.BOLDWEIGHT_BOLD);

        headerStyle.setFont(font);

        String[] cols = {"Exceptional Policy","MWPA","EFT","NRE","ASSN","TOF","SD_MED",
                "TPP","LEGAL1","OMBUDSMAN","CHEQUE_NRE","TOTAL"};

        for (int i = 0; i < cols.length; i++) {

            Cell cell = header.createCell(i);
            cell.setCellValue(cols[i]);
            cell.setCellStyle(headerStyle);

        }

        String sql =
                "SELECT RowType,MWPA,EFT,NRE,ASSN,TOF,SD_MED,TPP,LEGAL1,OMBUDSMAN,CHEQUE_NRE,TOTAL " +
                        "FROM Summary_Export_Exceptiona3 " +
                        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
                        "ORDER BY Id";

        List<Map<String, Object>> data = jdbcTemplate.queryForList(sql);

        int rowNum = 1;

        for (Map<String, Object> dbRow : data) {

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(getString(dbRow, "RowType"));
            row.createCell(1).setCellValue(getInt(dbRow, "MWPA"));
            row.createCell(2).setCellValue(getInt(dbRow, "EFT"));
            row.createCell(3).setCellValue(getInt(dbRow, "NRE"));
            row.createCell(4).setCellValue(getInt(dbRow, "ASSN"));
            row.createCell(5).setCellValue(getInt(dbRow, "TOF"));
            row.createCell(6).setCellValue(getInt(dbRow, "SD_MED"));
            row.createCell(7).setCellValue(getInt(dbRow, "TPP"));
            row.createCell(8).setCellValue(getInt(dbRow, "LEGAL1"));
            row.createCell(9).setCellValue(getInt(dbRow, "OMBUDSMAN"));
            row.createCell(10).setCellValue(getInt(dbRow, "CHEQUE_NRE"));
            row.createCell(11).setCellValue(getInt(dbRow, "TOTAL"));
        }

        // ================= SHEET 2 =================
        Sheet sheet2 = workbook.createSheet("Summary Dashboard");

        Row head2 = sheet2.createRow(0);

     // Header Style
        CellStyle headerStyle1 = workbook.createCellStyle();
        headerStyle1.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        headerStyle1.setFillPattern(CellStyle.SOLID_FOREGROUND);

        Font headerFont = workbook.createFont();
        headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
        headerFont.setColor(IndexedColors.WHITE.getIndex());

        headerStyle1.setFont(headerFont);

     // Cells
     Cell cell0 = head2.createCell(0);
     cell0.setCellValue("Top");
     cell0.setCellStyle(headerStyle1);

     Cell cell1 = head2.createCell(1);
     cell1.setCellValue("7 Items");
     cell1.setCellStyle(headerStyle1);

     Cell cell2 = head2.createCell(2);
     cell2.setCellValue("Type");
     cell2.setCellStyle(headerStyle1);

     // Kal ki date
     LocalDate yesterday = LocalDate.now().minusDays(1);
     String formattedDate = yesterday.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

     Cell cell3 = head2.createCell(3);
     cell3.setCellValue("Action " + formattedDate);
     cell3.setCellStyle(headerStyle1);
        String dashboardSql =
                "SELECT TopNo, ItemName, ItemType, ActionText " +
                        "FROM Summary_Export_Header " +
                        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
                        "ORDER BY TopNo";

        List<Map<String, Object>> dashboardData =
                jdbcTemplate.queryForList(dashboardSql);

        int dashboardRow = 1;

        for (Map<String, Object> r : dashboardData) {

            Row row = sheet2.createRow(dashboardRow++);

            row.createCell(0).setCellValue(getString(r, "TopNo"));
            row.createCell(1).setCellValue(getString(r, "ItemName"));
            row.createCell(2).setCellValue(getString(r, "ItemType"));
            row.createCell(3).setCellValue(getString(r, "ActionText"));
        }
        
     // ======================================
     // TAT SUMMARY TABLE
     // ======================================

     // 2 line gap
     dashboardRow += 2;

     // Title
     Row titleRow = sheet2.createRow(dashboardRow++);
     titleRow.createCell(0).setCellValue("TAT SUMMARY DETAILS");

     // Header
     Row tatHeader = sheet2.createRow(dashboardRow++);

     tatHeader.createCell(0).setCellValue("Status");
     tatHeader.createCell(1).setCellValue("Volume");
     tatHeader.createCell(2).setCellValue("Note");
     
     String tatSql =
    	        "SELECT Status, Volume, Note " +
    	        "FROM TAT_SUMMARY_DETAILS " +
    	        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
    	        "ORDER BY Id";

    	List<Map<String,Object>> tatData =
    	        jdbcTemplate.queryForList(tatSql);

    	int grandTotal = 0;

    	for(Map<String,Object> rowData : tatData){

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(
    	            getString(rowData,"Status"));

    	    row.createCell(1).setCellValue(
    	            getInt(rowData,"Volume"));

    	    row.createCell(2).setCellValue(
    	            getString(rowData,"Note"));

    	    grandTotal += getInt(rowData,"Volume");
    	}

    	Row totalRow = sheet2.createRow(dashboardRow++);

    	totalRow.createCell(0).setCellValue("Grand Total");
    	totalRow.createCell(1).setCellValue(grandTotal);
    	
    	
    	// ======================================
    	// TOF CONTROL TABLE
    	// ======================================

    	// 2 line gap
    	dashboardRow += 3;

    	// Title
    	Row tofTitle = sheet2.createRow(dashboardRow++);
    	tofTitle.createCell(0).setCellValue("TOF CONTROL MIS");

    	// Header
    	Row tofHeader = sheet2.createRow(dashboardRow++);

    	Cell h1 = tofHeader.createCell(0);
    	h1.setCellValue("Remark");
    	h1.setCellStyle(headerStyle1);

    	Cell h2 = tofHeader.createCell(1);
    	h2.setCellValue("Count");
    	h2.setCellStyle(headerStyle1);

    	// Data
    	String tofSql =
    	        "SELECT Remark, Count " +
    	        "FROM TOF_CONTROL_DETAILS " +
    	        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
    	        "ORDER BY Id";

    	List<Map<String,Object>> tofData =
    	        jdbcTemplate.queryForList(tofSql);

    	int tofGrandTotal = 0;

    	for(Map<String,Object> rowData : tofData){

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(
    	            getString(rowData,"Remark"));

    	    row.createCell(1).setCellValue(
    	            getInt(rowData,"Count"));

    	    tofGrandTotal += getInt(rowData,"Count");
    	}

    	// Grand Total
    	Row tofTotal = sheet2.createRow(dashboardRow++);

    	tofTotal.createCell(0).setCellValue("Grand Total");
    	tofTotal.createCell(1).setCellValue(tofGrandTotal);
    	
    	// ======================================
    	// IPRU FOLLOW UP REPORT
    	// ======================================

    	// 3 line gap
    	dashboardRow += 3;

    	// Title
    	Row ipruTitle = sheet2.createRow(dashboardRow++);
    	ipruTitle.createCell(0).setCellValue("IPRU FOLLOW UP REPORT");

    	// Header
    	Row ipruHeader = sheet2.createRow(dashboardRow++);

    	String[] ipruCols = {
    	    "Remark",
    	    "0 Day",
    	    "1 - 3 Days",
    	    "> 3 Days",
    	    "Grand Total"
    	};

    	for (int i = 0; i < ipruCols.length; i++) {
    	    Cell c = ipruHeader.createCell(i);
    	    c.setCellValue(ipruCols[i]);
    	    c.setCellStyle(headerStyle1);
    	}

    	// Fetch Detail Records
    	String ipruSql =
    			"SELECT Remark, Day0, Day1To3, Day3Plus, GrandTotal " +
    			"FROM IPRU_FOLLOWUP_DETAILS " +
    			"WHERE CAST(SaveDate AS DATE)=CAST(GETDATE() AS DATE) " +
    			"ORDER BY Id";

    	List<Map<String,Object>> ipruData =
    	        jdbcTemplate.queryForList(ipruSql);

    	for(Map<String,Object> rowData : ipruData){

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(getString(rowData,"Remark"));
    	    row.createCell(1).setCellValue(getInt(rowData,"Day0"));
    	    row.createCell(2).setCellValue(getInt(rowData,"Day1To3"));
    	    row.createCell(3).setCellValue(getInt(rowData,"Day3Plus"));
    	    row.createCell(4).setCellValue(getInt(rowData,"GrandTotal"));
    	}

    	// Total Row
    	String totalSql =
    			"SELECT SameDayTotal, LessThan3Total, GreaterThan3Total, GrandTotal " +
    			"FROM IPRU_FOLLOWUP_TOTAL " +
    			"WHERE CAST(SaveDate AS DATE)=CAST(GETDATE() AS DATE)";

    	List<Map<String,Object>> totalData =
    	        jdbcTemplate.queryForList(totalSql);

    	if(!totalData.isEmpty()){

    	    Map<String,Object> total = totalData.get(0);

    	    Row totalRow1 = sheet2.createRow(dashboardRow++);

    	    Cell t0 = totalRow1.createCell(0);
    	    t0.setCellValue("Grand Total");
    	    t0.setCellStyle(headerStyle1);

    	    totalRow1.createCell(1).setCellValue(getInt(total,"SameDayTotal"));
    	    totalRow1.createCell(2).setCellValue(getInt(total,"LessThan3Total"));
    	    totalRow1.createCell(3).setCellValue(getInt(total,"GreaterThan3Total"));
    	    totalRow1.createCell(4).setCellValue(getInt(total,"GrandTotal"));
    	}
    	    
    	 // ======================================
    	 // LAST TABLE 1
    	 // ======================================

    	     	dashboardRow += 3;

    	Row eodTitle = sheet2.createRow(dashboardRow++);
    	eodTitle.createCell(0).setCellValue("EOD PENDING STATUS");

    	Row eodHeader = sheet2.createRow(dashboardRow++);

    	String[] eodCols = {
    	    "Owner / Reason",
    	    "0 Day",
    	    "1 - 3 Days",
    	    "> 3 Days",
    	    "Total"
    	};

    	for(int i=0;i<eodCols.length;i++){
    	    Cell c = eodHeader.createCell(i);
    	    c.setCellValue(eodCols[i]);
    	    c.setCellStyle(headerStyle1);
    	}
    	
    	String ownerSql =
    			"SELECT Owner, Day0, Day1To3, Day3Plus, GrandTotal " +
    			"FROM OWNER_REASON_DETAILS " +
    			"WHERE SaveDate = CAST(GETDATE() AS DATE) " +
    			"ORDER BY Id";
    	
    	List<Map<String,Object>> ownerData =
    	        jdbcTemplate.queryForList(ownerSql);

    	for(Map<String,Object> r : ownerData){

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(getString(r,"Owner"));
    	    row.createCell(1).setCellValue(getInt(r,"Day0"));
    	    row.createCell(2).setCellValue(getInt(r,"Day1To3"));
    	    row.createCell(3).setCellValue(getInt(r,"Day3Plus"));
    	    row.createCell(4).setCellValue(getInt(r,"GrandTotal"));
    	}
    	// ======================================
    	// OWNER / REASON
    	// ======================================

    	dashboardRow += 2;

    	Row ownerTitle = sheet2.createRow(dashboardRow++);
    	ownerTitle.createCell(0).setCellValue("OWNER / REASON");

    	Row ownerHeader = sheet2.createRow(dashboardRow++);

    	String[] ownerCols = {
    	    "Owner / Reason",
    	    "0 Day",
    	    "1 - 3 Days",
    	    "> 3 Days",
    	    "Total"
    	};

    	for (int i = 0; i < ownerCols.length; i++) {
    	    Cell c = ownerHeader.createCell(i);
    	    c.setCellValue(ownerCols[i]);
    	    c.setCellStyle(headerStyle1);
    	}

    	String ownerSql1 =
    	        "SELECT Owner, Day0, Day1To3, Day3Plus, GrandTotal " +
    	        "FROM OWNER_REASON_DETAILS " +
    	        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
    	        "ORDER BY Id";

    	List<Map<String,Object>> ownerData1 =
    	        jdbcTemplate.queryForList(ownerSql1);

    	for (Map<String,Object> r : ownerData1) {

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(getString(r,"Owner"));
    	    row.createCell(1).setCellValue(getInt(r,"Day0"));
    	    row.createCell(2).setCellValue(getInt(r,"Day1To3"));
    	    row.createCell(3).setCellValue(getInt(r,"Day3Plus"));
    	    row.createCell(4).setCellValue(getInt(r,"GrandTotal"));
    	}


    	// ======================================
    	// EOD PENDING STATUS
    	// ======================================

    	dashboardRow += 2;

    	Row eodTitle2 = sheet2.createRow(dashboardRow++);
    	eodTitle2.createCell(0).setCellValue("EOD PENDING STATUS");

    	Row eodHeader2 = sheet2.createRow(dashboardRow++);

    	String[] eodCols2 = {
    	    "Owner",
    	    "0 Day",
    	    "1 - 3 Days",
    	    "> 3 Days",
    	    "Total"
    	};

    	for (int i = 0; i < eodCols2.length; i++) {
    	    Cell c = eodHeader2.createCell(i);
    	    c.setCellValue(eodCols2[i]);
    	    c.setCellStyle(headerStyle1);
    	}

    	String eodSql =
    	        "SELECT Owner, Day0, Day1To3, Day3Plus, GrandTotal " +
    	        "FROM EOD_PENDING_STATUS_DETAILS " +
    	        "WHERE SaveDate = CAST(GETDATE() AS DATE) " +
    	        "ORDER BY Id";

    	List<Map<String,Object>> eodData =
    	        jdbcTemplate.queryForList(eodSql);

    	for (Map<String,Object> r : eodData) {

    	    Row row = sheet2.createRow(dashboardRow++);

    	    row.createCell(0).setCellValue(getString(r,"Owner"));
    	    row.createCell(1).setCellValue(getInt(r,"Day0"));
    	    row.createCell(2).setCellValue(getInt(r,"Day1To3"));
    	    row.createCell(3).setCellValue(getInt(r,"Day3Plus"));
    	    row.createCell(4).setCellValue(getInt(r,"GrandTotal"));
    	}

    	for (int i = 0; i < 12; i++) {
    	    sheet2.autoSizeColumn(i);
    	}

        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=Summary_Export.xlsx");

        workbook.write(response.getOutputStream());

        response.getOutputStream().flush();
    	}
        

    @Override
    public void saveSummaryExport(com.prodata.Payoutprocess.Controller.SummaryExportController bean) {
        // not used
    }

    @Override
    public void saveTOFControl(String[] remark,
                               String[] count) {

        jdbcTemplate.update(
            "DELETE FROM TOF_CONTROL_DETAILS WHERE SaveDate = CAST(GETDATE() AS DATE)"
        );

        String sql =
            "INSERT INTO TOF_CONTROL_DETAILS (SaveDate, Remark, Count) " +
            "VALUES (CAST(GETDATE() AS DATE), ?, ?)";

        for (int i = 0; i < remark.length; i++) {

            int cnt = 0;

            if (count[i] != null && !count[i].trim().isEmpty()) {
                cnt = Integer.parseInt(count[i]);
            }

            if (cnt > 0) {
                jdbcTemplate.update(sql,
                        remark[i],
                        cnt);
            }
        }
    }

    @Override
    public void saveIPRUFollowUp(String[] remark,
                                 String[] day0,
                                 String[] day1to3,
                                 String[] day3plus,
                                 int sameDay,
                                 int lessThan3,
                                 int greaterThan3) {

        jdbcTemplate.update(
            "DELETE FROM IPRU_FOLLOWUP_DETAILS WHERE SaveDate=CAST(GETDATE() AS DATE)"
        );

        jdbcTemplate.update(
            "DELETE FROM IPRU_FOLLOWUP_TOTAL WHERE SaveDate=CAST(GETDATE() AS DATE)"
        );

        String sql =
            "INSERT INTO IPRU_FOLLOWUP_DETAILS " +
            "(SaveDate,Remark,Day0,Day1To3,Day3Plus,GrandTotal) " +
            "VALUES(CAST(GETDATE() AS DATE),?,?,?,?,?)";

        for(int i=0;i<remark.length;i++){

            int d0=0,d1=0,d3=0;

            if(day0[i]!=null && !day0[i].trim().isEmpty())
                d0=Integer.parseInt(day0[i]);

            if(day1to3[i]!=null && !day1to3[i].trim().isEmpty())
                d1=Integer.parseInt(day1to3[i]);

            if(day3plus[i]!=null && !day3plus[i].trim().isEmpty())
                d3=Integer.parseInt(day3plus[i]);

            int total=d0+d1+d3;

            if(total>0){

                jdbcTemplate.update(sql,
                        remark[i],
                        d0,
                        d1,
                        d3,
                        total);

            }

        }

        jdbcTemplate.update(

            "INSERT INTO IPRU_FOLLOWUP_TOTAL " +
            "(SaveDate,SameDayTotal,LessThan3Total,GreaterThan3Total,GrandTotal) " +
            "VALUES(CAST(GETDATE() AS DATE),?,?,?,?)",

            sameDay,
            lessThan3,
            greaterThan3,
            sameDay+lessThan3+greaterThan3

        );

    }



    @Override
    public void saveEODPendingStatus(

            String[] owner,
            String[] day0,
            String[] day1to3,
            String[] day3plus,

            String[] eodOwner,
            String[] eodDay0,
            String[] eodDay1to3,
            String[] eodDay3plus) {

        // Delete today's data
        jdbcTemplate.update(
                "DELETE FROM OWNER_REASON_DETAILS WHERE SaveDate = CAST(GETDATE() AS DATE)");

        jdbcTemplate.update(
                "DELETE FROM EOD_PENDING_STATUS_DETAILS WHERE SaveDate = CAST(GETDATE() AS DATE)");

        jdbcTemplate.update(
                "DELETE FROM EOD_PENDING_STATUS_TOTAL WHERE SaveDate = CAST(GETDATE() AS DATE)");

        // =========================
        // OWNER / REASON TABLE
        // =========================

        String ownerSql =
                "INSERT INTO OWNER_REASON_DETAILS " +
                "(SaveDate,Owner,Day0,Day1To3,Day3Plus,GrandTotal) " +
                "VALUES(CAST(GETDATE() AS DATE),?,?,?,?,?)";

        for (int i = 0; i < owner.length; i++) {

            int d0 = (day0[i] == null || day0[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day0[i]);

            int d13 = (day1to3[i] == null || day1to3[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day1to3[i]);

            int d3 = (day3plus[i] == null || day3plus[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(day3plus[i]);

            int total = d0 + d13 + d3;

            jdbcTemplate.update(
                    ownerSql,
                    owner[i],
                    d0,
                    d13,
                    d3,
                    total);
        }

        // =========================
        // EOD PENDING STATUS TABLE
        // =========================

        String eodSql =
                "INSERT INTO EOD_PENDING_STATUS_DETAILS " +
                "(SaveDate,Owner,Day0,Day1To3,Day3Plus,GrandTotal) " +
                "VALUES(CAST(GETDATE() AS DATE),?,?,?,?,?)";

        int grand0 = 0;
        int grand13 = 0;
        int grand3 = 0;
        int grandTotal = 0;

        for (int i = 0; i < eodOwner.length; i++) {

            int d0 = (eodDay0[i] == null || eodDay0[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(eodDay0[i]);

            int d13 = (eodDay1to3[i] == null || eodDay1to3[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(eodDay1to3[i]);

            int d3 = (eodDay3plus[i] == null || eodDay3plus[i].trim().isEmpty())
                    ? 0 : Integer.parseInt(eodDay3plus[i]);

            int total = d0 + d13 + d3;

            jdbcTemplate.update(
                    eodSql,
                    eodOwner[i],
                    d0,
                    d13,
                    d3,
                    total);

            grand0 += d0;
            grand13 += d13;
            grand3 += d3;
            grandTotal += total;
        }

        // =========================
        // GRAND TOTAL TABLE
        // =========================

        jdbcTemplate.update(
                "INSERT INTO EOD_PENDING_STATUS_TOTAL " +
                "(SaveDate,Day0Total,Day1To3Total,Day3PlusTotal,GrandTotal) " +
                "VALUES(CAST(GETDATE() AS DATE),?,?,?,?)",
                grand0,
                grand13,
                grand3,
                grandTotal);
    }

	@Override
	public void saveEODPendingStatus(String[] owner, String[] day0, String[] day1to3, String[] day3plus) {
		// TODO Auto-generated method stub
		
	}

	
	
}