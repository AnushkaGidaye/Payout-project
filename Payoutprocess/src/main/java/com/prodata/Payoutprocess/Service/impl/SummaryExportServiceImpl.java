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

        for (int i = 0; i < 4; i++) {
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
}