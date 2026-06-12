package com.prodata.Payoutprocess.Service.impl;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Controller.SummaryExportController;
import com.prodata.Payoutprocess.Service.SummaryExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import java.util.Map;



@Service
public class SummaryExportServiceImpl implements SummaryExportService {
	
	@Autowired
	private JdbcTemplate jdbctemplate;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public void saveSummaryExport(
	        int openingMwpa,
	        int openingEft,
	        int openingNre,
	        int openingAssn,
	        int openingTof,
	        int openingSdMed,
	        int openingTpp,
	        int openingLegal,
	        int openingOmbudsman,
	        int openingChequeNre,

	        int freshMwpa,
	        int freshEft,
	        int freshNre,
	        int freshAssn,
	        int freshTof,
	        int freshSdMed,
	        int freshTpp,
	        int freshLegal,
	        int freshOmbudsman,
	        int freshChequeNre,

	        int grandMwpa,
	        int grandEft,
	        int grandNre,
	        int grandAssn,
	        int grandTof,
	        int grandSdMed,
	        int grandTpp,
	        int grandLegal,
	        int grandOmbudsman,
	        int grandChequeNre,

	        int identifiedMwpa,
	        int identifiedEft,
	        int identifiedNre,
	        int identifiedAssn,
	        int identifiedTof,
	        int identifiedSdMed,
	        int identifiedTpp,
	        int identifiedLegal,
	        int identifiedOmbudsman,
	        int identifiedChequeNre,

	        int okMwpa,
	        int okEft,
	        int okNre,
	        int okAssn,
	        int okTof,
	        int okSdMed,
	        int okTpp,
	        int okLegal,
	        int okOmbudsman,
	        int okChequeNre,

	        int notOkMwpa,
	        int notOkEft,
	        int notOkNre,
	        int notOkAssn,
	        int notOkTof,
	        int notOkSdMed,
	        int notOkTpp,
	        int notOkLegal,
	        int notOkOmbudsman,
	        int notOkChequeNre,

	        int closingMwpa,
	        int closingEft,
	        int closingNre,
	        int closingAssn,
	        int closingTof,
	        int closingSdMed,
	        int closingTpp,
	        int closingLegal,
	        int closingOmbudsman,
	        int closingChequeNre
	) {
		
	    jdbcTemplate.update(
	            "DELETE FROM Summary_Export_Exceptiona3 WHERE SaveDate = CAST(GETDATE() AS DATE)"
	        );


	    String sql =
	        "INSERT INTO Summary_Export_Exceptiona3 " +
	        "(SaveDate,RowType,MWPA,EFT,NRE,ASSN,TOF,SD_MED,TPP,LEGAL1,OMBUDSMAN,CHEQUE_NRE) " +
	        "VALUES (CAST(GETDATE() AS DATE),?,?,?,?,?,?,?,?,?,?,?)";

	    // Opening Balance
	    jdbcTemplate.update(sql,
	            "Opening Balance",
	            openingMwpa, openingEft, openingNre, openingAssn,
	            openingTof, openingSdMed, openingTpp,
	            openingLegal, openingOmbudsman, openingChequeNre);

	    // Fresh Cases
	    jdbcTemplate.update(sql,
	            "Fresh Cases",
	            freshMwpa, freshEft, freshNre, freshAssn,
	            freshTof, freshSdMed, freshTpp,
	            freshLegal, freshOmbudsman, freshChequeNre);

	    // Grand Total
	    jdbcTemplate.update(sql,
	            "Grand Total",
	            grandMwpa, grandEft, grandNre, grandAssn,
	            grandTof, grandSdMed, grandTpp,
	            grandLegal, grandOmbudsman, grandChequeNre);

	    // Identified
	    jdbcTemplate.update(sql,
	            "Identified",
	            identifiedMwpa, identifiedEft, identifiedNre, identifiedAssn,
	            identifiedTof, identifiedSdMed, identifiedTpp,
	            identifiedLegal, identifiedOmbudsman, identifiedChequeNre);

	    // Ok Case
	    jdbcTemplate.update(sql,
	            "Ok Case",
	            okMwpa, okEft, okNre, okAssn,
	            okTof, okSdMed, okTpp,
	            okLegal, okOmbudsman, okChequeNre);

	    // Not Ok Case
	    jdbcTemplate.update(sql,
	            "Not Ok Case",
	            notOkMwpa, notOkEft, notOkNre, notOkAssn,
	            notOkTof, notOkSdMed, notOkTpp,
	            notOkLegal, notOkOmbudsman, notOkChequeNre);

	    // Closing Balance
	    jdbcTemplate.update(sql,
	            "Closing Balance",
	            closingMwpa, closingEft, closingNre, closingAssn,
	            closingTof, closingSdMed, closingTpp,
	            closingLegal, closingOmbudsman, closingChequeNre);
	}	
	@Override
	public void exportExcel(HttpServletResponse response) throws Exception {

	    Workbook workbook = new XSSFWorkbook();

	    Sheet sheet = workbook.createSheet("Exceptional Policy");

	    Row header = sheet.createRow(0);

	    header.createCell(0).setCellValue("Particulars");
	    header.createCell(1).setCellValue("MWPA");
	    header.createCell(2).setCellValue("EFT");
	    header.createCell(3).setCellValue("NRE");
	    header.createCell(4).setCellValue("ASSN");
	    header.createCell(5).setCellValue("TOF");
	    header.createCell(6).setCellValue("SD_MED");
	    header.createCell(7).setCellValue("TPP");
	    header.createCell(8).setCellValue("LEGAL1");
	    header.createCell(9).setCellValue("OMBUDSMAN");
	    header.createCell(10).setCellValue("CHEQUE_NRE");

	    String sql =
	            "SELECT RowType,MWPA,EFT,NRE,ASSN,TOF,SD_MED,TPP,LEGAL1,OMBUDSMAN,CHEQUE_NRE " +
	            "FROM Summary_Export_Exceptiona3 " +
	            "ORDER BY Id";

	    List<Map<String,Object>> data = jdbcTemplate.queryForList(sql);

	    int rowNum = 1;

	    for(Map<String,Object> dbRow : data) {

	        Row row = sheet.createRow(rowNum++);

	        row.createCell(0).setCellValue(
	                String.valueOf(dbRow.get("RowType")));

	        row.createCell(1).setCellValue(
	                ((Number)dbRow.get("MWPA")).intValue());

	        row.createCell(2).setCellValue(
	                ((Number)dbRow.get("EFT")).intValue());

	        row.createCell(3).setCellValue(
	                ((Number)dbRow.get("NRE")).intValue());

	        row.createCell(4).setCellValue(
	                ((Number)dbRow.get("ASSN")).intValue());

	        row.createCell(5).setCellValue(
	                ((Number)dbRow.get("TOF")).intValue());

	        row.createCell(6).setCellValue(
	                ((Number)dbRow.get("SD_MED")).intValue());

	        row.createCell(7).setCellValue(
	                ((Number)dbRow.get("TPP")).intValue());

	        row.createCell(8).setCellValue(
	                ((Number)dbRow.get("LEGAL1")).intValue());

	        row.createCell(9).setCellValue(
	                ((Number)dbRow.get("OMBUDSMAN")).intValue());

	        row.createCell(10).setCellValue(
	                ((Number)dbRow.get("CHEQUE_NRE")).intValue());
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
	public void saveSummaryExport(SummaryExportController bean) {
		// TODO Auto-generated method stub
		
	}
}