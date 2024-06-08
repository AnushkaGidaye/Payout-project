package com.prodata.Payoutprocess.Controller;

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
import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;
import com.prodata.Payoutprocess.repo.FinopsMisRepo;
import com.prodata.Payoutprocess.repo.impl.FinopsMISRepoImpl;

@Service
public class FinopsMisControllerExport  implements ExportProcessor{
	
	@Autowired
	FinopsMisRepo finopsRepo;
	


	@Autowired
	FinopsMISRepoImpl finopsMISRepoImpl;

	@Autowired
	JdbcTemplate jdbctemplate;
	

	int prorow = 1;
	  
	
private void firstTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
			
		String vol1 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days'",
				String.class);
		String vol2 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days'",
				String.class);
		String vol3 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days'",
				String.class);
		String vol4 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days'",
				String.class);
		String vol5 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days'",
				String.class);
		String vol6 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days'",
				String.class);

		String total1 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory'  AND ChannelDescription = 'ICICI Channel'",
				String.class);

		String vol8 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days'",
				String.class);
		String vol9 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days'",
				String.class);
		String vol10 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days'",
				String.class);
		String vol11 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days'",
				String.class);
		String vol12 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
				String.class);
		String vol13 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
				String.class);

		String total2 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory'  AND ChannelDescription = 'Other Channel'",
				String.class);

		String totReg15 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from tbl_FinopsMISBaseFile where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days')\r\n"
						+ "+ (select COUNT(*) from tbl_FinopsMISBaseFile where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days')",
				String.class);
		String totReg1115 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days')\r\n"
						+ "+ (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days')",
				String.class);
		String totReg710 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days')\r\n"
						+ "+ (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days')",
				String.class);
		String totReg56 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days')",
				String.class);
		String totReg24 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days')",
				String.class);
		String totReg01 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days')",
				String.class);

		String totregAll = jdbctemplate.queryForObject(
				"select (SELECT   SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
						+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory' AND ChannelDescription = 'Other Channel')",
				String.class);


		
		XSSFRow rowHeader01 = sheet1.createRow(prorow++);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		XSSFCell headerCell02 = rowHeader01.createCell(1);
		XSSFCell headerCell03 = rowHeader01.createCell(2);
		XSSFCell headerCell04 = rowHeader01.createCell(3);
		XSSFCell headerCell05 = rowHeader01.createCell(4);
		XSSFCell headerCell06 = rowHeader01.createCell(5);
		XSSFCell headerCell07 = rowHeader01.createCell(6);
		XSSFCell headerCell08 = rowHeader01.createCell(7);

		XSSFRow rowHeader02 = sheet1.createRow(prorow++);
		XSSFCell headerCell09 = rowHeader02.createCell(0);
		XSSFCell headerCellv1 = rowHeader02.createCell(1);
		XSSFCell headerCellv2 = rowHeader02.createCell(2);
		XSSFCell headerCellv3 = rowHeader02.createCell(3);
		XSSFCell headerCellv4 = rowHeader02.createCell(4);
		XSSFCell headerCellv5 = rowHeader02.createCell(5);
		XSSFCell headerCellv6 = rowHeader02.createCell(6);
		XSSFCell headerCelltot1 = rowHeader02.createCell(7);

		XSSFRow rowHeader03 = sheet1.createRow(prorow++);
		XSSFCell headerCell010 = rowHeader03.createCell(0);
		XSSFCell headerCellv8 = rowHeader03.createCell(1);
		XSSFCell headerCellv9 = rowHeader03.createCell(2);
		XSSFCell headerCellv10 = rowHeader03.createCell(3);
		XSSFCell headerCellv11 = rowHeader03.createCell(4);
		XSSFCell headerCellv12 = rowHeader03.createCell(5);
		XSSFCell headerCellv13 = rowHeader03.createCell(6);
		XSSFCell headerCelltot2 = rowHeader03.createCell(7);
		
		
		XSSFRow rowHeader04 = sheet1.createRow(prorow++);
		XSSFCell headerCell011 = rowHeader04.createCell(0);
		XSSFCell headerCellRegICOT1 = rowHeader04.createCell(1);
		XSSFCell headerCellRegICOT2 = rowHeader04.createCell(2);
		XSSFCell headerCellRegICOT3 = rowHeader04.createCell(3);
		XSSFCell headerCellRegICOT4 = rowHeader04.createCell(4);
		XSSFCell headerCellRegICOT5 = rowHeader04.createCell(5);
		XSSFCell headerCellRegICOT6 = rowHeader04.createCell(6);
		XSSFCell headerCellRegICOTall = rowHeader04.createCell(7);
		
		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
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
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
		
		
		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
		

		
		
		
		headerCell01.setCellValue("Regulatory");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("> 15 Days");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("11-15 Days");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("7-10 Days");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("5-6 Days");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("2-4 Days");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("0-1 Days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("ICICI Channel");
		headerCell09.setCellStyle(style31);

		headerCellv1.setCellValue(vol1);
		headerCellv1.setCellStyle(style31);

		headerCellv2.setCellValue(vol2);
		headerCellv2.setCellStyle(style31);

		headerCellv3.setCellValue(vol3);
		headerCellv3.setCellStyle(style31);

		headerCellv4.setCellValue(vol4);
		headerCellv4.setCellStyle(style31);

		headerCellv5.setCellValue(vol5);
		headerCellv5.setCellStyle(style31);

		headerCellv6.setCellValue(vol6);
		headerCellv6.setCellStyle(style31);

		headerCelltot1.setCellValue(total1);
		headerCelltot1.setCellStyle(style31);

		headerCell010.setCellValue("Other Channel");
		headerCell010.setCellStyle(style31);

		headerCellv8.setCellValue(vol8);
		headerCellv8.setCellStyle(style31);

		headerCellv9.setCellValue(vol9);
		headerCellv9.setCellStyle(style31);

		headerCellv10.setCellValue(vol10);
		headerCellv10.setCellStyle(style31);

		headerCellv11.setCellValue(vol11);
		headerCellv11.setCellStyle(style31);

		headerCellv12.setCellValue(vol12);
		headerCellv12.setCellStyle(style31);

		headerCellv13.setCellValue(vol13);
		headerCellv13.setCellStyle(style31);

		headerCelltot2.setCellValue(total2);
		headerCelltot2.setCellStyle(style31);

		headerCell011.setCellValue("Grand Total");
		headerCell011.setCellStyle(style30);

		headerCellRegICOT1.setCellValue(totReg15);
		headerCellRegICOT1.setCellStyle(style30);

		headerCellRegICOT2.setCellValue(totReg1115);
		headerCellRegICOT2.setCellStyle(style30);

		headerCellRegICOT3.setCellValue(totReg710);
		headerCellRegICOT3.setCellStyle(style30);

		headerCellRegICOT4.setCellValue(totReg56);
		headerCellRegICOT4.setCellStyle(style30);

		headerCellRegICOT5.setCellValue(totReg24);
		headerCellRegICOT5.setCellStyle(style30);

		headerCellRegICOT6.setCellValue(totReg01);
		headerCellRegICOT6.setCellStyle(style30);

		headerCellRegICOTall.setCellValue(totregAll);
		headerCellRegICOTall.setCellStyle(style30);


		
		

	}
	

private void secondNonRegTable(XSSFWorkbook workbook, XSSFSheet sheet1) {

	prorow++;
		String vol14 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days'",
				String.class);
		String vol15 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days'",
				String.class);
		String vol16 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days'",
				String.class);
		String vol17 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days'",
				String.class);
		String vol18 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days'",
				String.class);
		String vol19 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days'",
				String.class);

		String total3 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) \r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory'  AND ChannelDescription = 'ICICI Channel'",
				String.class);

		String vol20 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days'",
				String.class);
		String vol21 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days'",
				String.class);
		String vol22 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days'",
				String.class);
		String vol23 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days'",
				String.class);
		String vol24 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
				String.class);
		String vol25 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
				String.class);

		String total4 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory'  AND ChannelDescription = 'Other Channel'",
				String.class);

		String totNonReg15 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days')",
				String.class);
		String totNonReg1115 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days')",
				String.class);
		String totNonReg710 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days')",
				String.class);
		String totNonReg56 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days')",
				String.class);
		String totNonReg24 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days')",
				String.class);
		String totNonReg01 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days')",
				String.class);

		String totNonregAll = jdbctemplate.queryForObject(
				"select (SELECT   SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
						+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory' AND ChannelDescription = 'Other Channel')",
				String.class);
		
		
		XSSFRow rowHeader05 = sheet1.createRow(prorow++);
		XSSFCell headerCell012 = rowHeader05.createCell(0);
		XSSFCell headerCell013 = rowHeader05.createCell(1);
		XSSFCell headerCell014 = rowHeader05.createCell(2);
		XSSFCell headerCell015 = rowHeader05.createCell(3);
		XSSFCell headerCell016 = rowHeader05.createCell(4);
		XSSFCell headerCell017 = rowHeader05.createCell(5);
		XSSFCell headerCell018 = rowHeader05.createCell(6);
		XSSFCell headerCell019 = rowHeader05.createCell(7);

		XSSFRow rowHeader06 = sheet1.createRow(prorow++);
		XSSFCell headerCell020 = rowHeader06.createCell(0);
		XSSFCell headerCellv14 = rowHeader06.createCell(1);
		XSSFCell headerCellv15 = rowHeader06.createCell(2);
		XSSFCell headerCellv16 = rowHeader06.createCell(3);
		XSSFCell headerCellv17 = rowHeader06.createCell(4);
		XSSFCell headerCellv18 = rowHeader06.createCell(5);
		XSSFCell headerCellv19 = rowHeader06.createCell(6);
		XSSFCell headerCelltot3 = rowHeader06.createCell(7);

		XSSFRow rowHeader07 = sheet1.createRow(prorow++);
		XSSFCell headerCell021 = rowHeader07.createCell(0);
		XSSFCell headerCellv20 = rowHeader07.createCell(1);
		XSSFCell headerCellv21 = rowHeader07.createCell(2);
		XSSFCell headerCellv22 = rowHeader07.createCell(3);
		XSSFCell headerCellv23 = rowHeader07.createCell(4);
		XSSFCell headerCellv24 = rowHeader07.createCell(5);
		XSSFCell headerCellv25 = rowHeader07.createCell(6);
		XSSFCell headerCelltot4 = rowHeader07.createCell(7);

		XSSFRow rowHeader08 = sheet1.createRow(prorow++);
		XSSFCell headerCell022 = rowHeader08.createCell(0);
		XSSFCell headerCellNonRegICOT1 = rowHeader08.createCell(1);
		XSSFCell headerCellNonRegICOT2 = rowHeader08.createCell(2);
		XSSFCell headerCellNonRegICOT3 = rowHeader08.createCell(3);
		XSSFCell headerCellNonRegICOT4 = rowHeader08.createCell(4);
		XSSFCell headerCellNonRegICOT5 = rowHeader08.createCell(5);
		XSSFCell headerCellNonRegICOT6 = rowHeader08.createCell(6);
		XSSFCell headerCellNonRegICOTall = rowHeader08.createCell(7);

		
		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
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
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
		
		
		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
		
		
		
		headerCell012.setCellValue("Non-Regulatory");
		headerCell012.setCellStyle(style30);

		headerCell013.setCellValue("> 15 Days");
		headerCell013.setCellStyle(style30);

		headerCell014.setCellValue("11-15 Days");
		headerCell014.setCellStyle(style30);

		headerCell015.setCellValue("7-10 Days");
		headerCell015.setCellStyle(style30);

		headerCell016.setCellValue("5-6 Days");
		headerCell016.setCellStyle(style30);

		headerCell017.setCellValue("2-4 Days");
		headerCell017.setCellStyle(style30);

		headerCell018.setCellValue("0-1 Days");
		headerCell018.setCellStyle(style30);

		headerCell019.setCellValue("Grand Total");
		headerCell019.setCellStyle(style30);

		headerCell020.setCellValue("ICICI Channel");
		headerCell020.setCellStyle(style31);

		headerCellv14.setCellValue(vol14);
		headerCellv14.setCellStyle(style31);

		headerCellv15.setCellValue(vol15);
		headerCellv15.setCellStyle(style31);

		headerCellv16.setCellValue(vol16);
		headerCellv16.setCellStyle(style31);

		headerCellv17.setCellValue(vol17);
		headerCellv17.setCellStyle(style31);

		headerCellv18.setCellValue(vol18);
		headerCellv18.setCellStyle(style31);

		headerCellv19.setCellValue(vol19);
		headerCellv19.setCellStyle(style31);

		headerCelltot3.setCellValue(total3);
		headerCelltot3.setCellStyle(style31);

		headerCell021.setCellValue("Other Channel");
		headerCell021.setCellStyle(style31);

		headerCellv20.setCellValue(vol20);
		headerCellv20.setCellStyle(style31);

		headerCellv21.setCellValue(vol21);
		headerCellv21.setCellStyle(style31);

		headerCellv22.setCellValue(vol22);
		headerCellv22.setCellStyle(style31);

		headerCellv23.setCellValue(vol23);
		headerCellv23.setCellStyle(style31);

		headerCellv24.setCellValue(vol24);
		headerCellv24.setCellStyle(style31);

		headerCellv25.setCellValue(vol25);
		headerCellv25.setCellStyle(style31);

		headerCelltot4.setCellValue(total4);
		headerCelltot4.setCellStyle(style31);

		headerCell022.setCellValue("Grand Total");
		headerCell022.setCellStyle(style30);

		headerCellNonRegICOT1.setCellValue(totNonReg15);
		headerCellNonRegICOT1.setCellStyle(style30);

		headerCellNonRegICOT2.setCellValue(totNonReg1115);
		headerCellNonRegICOT2.setCellStyle(style30);

		headerCellNonRegICOT3.setCellValue(totNonReg710);
		headerCellNonRegICOT3.setCellStyle(style30);

		headerCellNonRegICOT4.setCellValue(totNonReg56);
		headerCellNonRegICOT4.setCellStyle(style30);

		headerCellNonRegICOT5.setCellValue(totNonReg24);
		headerCellNonRegICOT5.setCellStyle(style30);

		headerCellNonRegICOT6.setCellValue(totNonReg01);
		headerCellNonRegICOT6.setCellStyle(style30);

		headerCellNonRegICOTall.setCellValue(totNonregAll);
		headerCellNonRegICOTall.setCellStyle(style30);

	
	}


	private void thirdRegSubyTypeTable(XSSFWorkbook workbook, XSSFSheet sheet1) {

		++prorow;
		List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");

		List<FinopsPayoutMisModel> RegIciList = finopsMISRepoImpl.MisPivotIcIp("Regulatory");

		List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");

		List<FinopsPayoutMisModel> RegOthList = finopsMISRepoImpl.MisPivotRegOth("Regulatory");

		XSSFRow rowHeader09 = sheet1.createRow(prorow++);
		XSSFCell headerCell023 = rowHeader09.createCell(0);
		

		XSSFRow rowHeader10 = sheet1.createRow(prorow++);
		XSSFCell headerCell024 = rowHeader10.createCell(0);
		XSSFCell headerCell025 = rowHeader10.createCell(1);
		XSSFCell headerCell026 = rowHeader10.createCell(2);
		XSSFCell headerCell027 = rowHeader10.createCell(3);
		XSSFCell headerCell028 = rowHeader10.createCell(4);
		XSSFCell headerCell029 = rowHeader10.createCell(5);
		XSSFCell headerCell030 = rowHeader10.createCell(6);
		XSSFCell headerCell031 = rowHeader10.createCell(7);
		XSSFCell headerCell032 = rowHeader10.createCell(8);

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Calibri");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(true);
		font32.setFontHeightInPoints((short) 11);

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
//sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

		
		
		headerCell023.setCellValue("TAT Wise Sub Types Open Call");
		headerCell023.setCellStyle(style30);
		
	

		headerCell024.setCellValue("Regulatory - SubType's ");
		headerCell024.setCellStyle(style30);

		headerCell025.setCellValue("Payout SPOC");
		headerCell025.setCellStyle(style30);

		headerCell026.setCellValue("> 15 Days");
		headerCell026.setCellStyle(style30);

		headerCell027.setCellValue("11-15 Days");
		headerCell027.setCellStyle(style30);

		headerCell028.setCellValue("7-10 Days");
		headerCell028.setCellStyle(style30);

		headerCell029.setCellValue("5-6 Days");
		headerCell029.setCellStyle(style30);

		headerCell030.setCellValue("2-4 Days");
		headerCell030.setCellStyle(style30);

		headerCell031.setCellValue("0-1 Days");
		headerCell031.setCellStyle(style30);

		headerCell032.setCellValue("Grand Total");
		headerCell032.setCellStyle(style30);

		
		int drpic15 = 0, drpic11 = 0, drpicp7 = 0, drpicp5 = 0, drpic2 = 0, drpic = 0;
		String remarkrpic1 = "ICICI Channel";
		String rocPayout = "";


		for (int indx = 0; indx < RegIcicount.size(); indx++) {
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
			XSSFCell headerCellRegPenic = rowHeaderpd.createCell(0);
			XSSFCell headerCellRegPenic1 = rowHeaderpd.createCell(1);
			XSSFCell headerCellRegPenic2 = rowHeaderpd.createCell(2);
			XSSFCell headerCellRegPenic3 = rowHeaderpd.createCell(3);
			XSSFCell headerCellRegPenic4 = rowHeaderpd.createCell(4);
			XSSFCell headerCellRegPenic5 = rowHeaderpd.createCell(5);
			XSSFCell headerCellRegPenic6 = rowHeaderpd.createCell(6);
			XSSFCell headerCellRegPenic7 = rowHeaderpd.createCell(7);
			XSSFCell headerCellRegPenic8 = rowHeaderpd.createCell(8);

//			System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//			System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				drpic15 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				drpic11 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
				drpicp7 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				drpicp5 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				drpic2 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				drpic += RegIcicount.get(indx).getCount();
			}
			
			headerCellRegPenic.setCellValue(remarkrpic1);
			headerCellRegPenic.setCellStyle(style32);

			headerCellRegPenic1.setCellValue(rocPayout);
			headerCellRegPenic1.setCellStyle(style32);

			headerCellRegPenic2.setCellValue(drpic15 == 0 ? "" : drpic15 + "");
			headerCellRegPenic2.setCellStyle(style32);

			headerCellRegPenic3.setCellValue(drpic11 == 0 ? "" : drpic11 + "");
			headerCellRegPenic3.setCellStyle(style32);

			headerCellRegPenic4.setCellValue(drpicp7 == 0 ? "" : drpicp7 + "");
			headerCellRegPenic4.setCellStyle(style32);

			headerCellRegPenic5.setCellValue(drpicp5 == 0 ? "" : drpicp5 + "");
			headerCellRegPenic5.setCellStyle(style32);

			headerCellRegPenic6.setCellValue(drpic2 == 0 ? "" : drpic2 + "");
			headerCellRegPenic6.setCellStyle(style32);

			headerCellRegPenic7.setCellValue(drpic == 0 ? "" : drpic + "");
			headerCellRegPenic7.setCellStyle(style32);

			headerCellRegPenic8.setCellValue(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic);
			headerCellRegPenic8.setCellStyle(style32);
		}

		prorow++;

		int dri15 = 0, dri11 = 0, dri7 = 0, dri5 = 0, dri2 = 0, dri = 0;
		String remark1 = "";
		String payoutSpoc = "";

		for (int indx = 0; indx < RegIciList.size(); indx++) {

			if (!remark1.equalsIgnoreCase(RegIciList.get(indx).getOwnerWiseSubtypes())
					||payoutSpoc != null && !payoutSpoc.equalsIgnoreCase(RegIciList.get(indx).getPayoutSpoc())) {
//		if (!remark1.equals("") && !payoutSpoc.equals("")) {
				if ((payoutSpoc == null)
						|| (remark1 != null && payoutSpoc != null && !remark1.equals("") && !payoutSpoc.equals(""))) {

					XSSFRow rowHeaderpv = sheet1.createRow(prorow++);
					XSSFCell headerCellpro = rowHeaderpv.createCell(0);
					XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
					XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
					XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
					XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
					XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
					XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
					XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
					XSSFCell headerCellpro8 = rowHeaderpv.createCell(8);

					headerCellpro.setCellValue(remark1);
					headerCellpro.setCellStyle(style31);

					headerCellpro1.setCellValue(payoutSpoc);
					headerCellpro1.setCellStyle(style31);

					headerCellpro2.setCellValue(dri15 == 0 ? "" : dri15 + "");
					headerCellpro2.setCellStyle(style31);

					headerCellpro3.setCellValue(dri11 == 0 ? "" : dri11 + "");
					headerCellpro3.setCellStyle(style31);

					headerCellpro4.setCellValue(dri7 == 0 ? "" : dri7 + "");
					headerCellpro4.setCellStyle(style31);

					headerCellpro5.setCellValue(dri5 == 0 ? "" : dri5 + "");
					headerCellpro5.setCellStyle(style31);

					headerCellpro6.setCellValue(dri2 == 0 ? "" : dri2 + "");
					headerCellpro6.setCellStyle(style31);

					headerCellpro7.setCellValue(dri == 0 ? "" : dri + "");
					headerCellpro7.setCellStyle(style31);

					headerCellpro8.setCellValue(dri15 + dri11 + dri7 + dri5 + dri2 + dri);
					headerCellpro8.setCellStyle(style31);

				}

//				System.out.println(" remark " + RegIciList.get(indx).getOwnerWiseSubtypes());

				remark1 = RegIciList.get(indx).getOwnerWiseSubtypes();
				payoutSpoc = RegIciList.get(indx).getPayoutSpoc();
				dri15 = 0;
				dri11 = 0;
				dri7 = 0;
				dri5 = 0;
				dri2 = 0;
				dri = 0;

			}
			if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dri15 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dri11 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dri7 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dri5 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dri2 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dri += RegIciList.get(indx).getCount();
			}
		}

		if (remark1 != null && payoutSpoc != null && !remark1.equals("") && !payoutSpoc.equals("")) {
			XSSFRow rowHeaderpv = sheet1.createRow(prorow++);
			XSSFCell headerCellpro = rowHeaderpv.createCell(0);
			XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
			XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
			XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
			XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
			XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
			XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
			XSSFCell headerCellpro8 = rowHeaderpv.createCell(8);

			headerCellpro.setCellValue(remark1);
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(payoutSpoc);
			headerCellpro1.setCellStyle(style31);

			headerCellpro2.setCellValue(dri15 == 0 ? "" : dri15 + "");
			headerCellpro2.setCellStyle(style31);

			headerCellpro3.setCellValue(dri11 == 0 ? "" : dri11 + "");
			headerCellpro3.setCellStyle(style31);

			headerCellpro4.setCellValue(dri7 == 0 ? "" : dri7 + "");
			headerCellpro4.setCellStyle(style31);

			headerCellpro5.setCellValue(dri5 == 0 ? "" : dri5 + "");
			headerCellpro5.setCellStyle(style31);

			headerCellpro6.setCellValue(dri2 == 0 ? "" : dri2 + "");
			headerCellpro6.setCellStyle(style31);

			headerCellpro7.setCellValue(dri == 0 ? "" : dri + "");
			headerCellpro7.setCellStyle(style31);

			headerCellpro8.setCellValue(dri15 + dri11 + dri7 + dri5 + dri2 + dri);
			headerCellpro8.setCellStyle(style31);

		}

// Regulatory Other channel count

		int droc15 = 0, droc11 = 0, droc7 = 0, droc5 = 0, droc2 = 0, droc1 = 0;
		String heading = "Other Channel";
		String rocPayoutsub = "";
//int prorow1 = prorow;

		for (int indx = 0; indx < RegOthCount.size(); indx++) {

			XSSFRow rowHeaderpv = sheet1.createRow(prorow);
			XSSFCell headerCell034 = rowHeaderpv.createCell(0);
			XSSFCell headerCellrocPaySp = rowHeaderpv.createCell(1);
			XSSFCell headerCellroc1 = rowHeaderpv.createCell(2);
			XSSFCell headerCellroc2 = rowHeaderpv.createCell(3);
			XSSFCell headerCellroc3 = rowHeaderpv.createCell(4);
			XSSFCell headerCellroc4 = rowHeaderpv.createCell(5);
			XSSFCell headerCellroc5 = rowHeaderpv.createCell(6);
			XSSFCell headerCellroc6 = rowHeaderpv.createCell(7);
			XSSFCell headerCellroc7 = rowHeaderpv.createCell(8);

			
//	 System.out.println("Ageing value: " + RegOthCount.get(indx).getCount());

			if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				droc15 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				droc11 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				droc7 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				droc5 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				droc2 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				droc1 += RegOthCount.get(indx).getCount();

			}
			
			headerCell034.setCellValue(heading);
			headerCell034.setCellStyle(style32);

			headerCellrocPaySp.setCellValue(rocPayoutsub);
			headerCellrocPaySp.setCellStyle(style32);

			headerCellroc1.setCellValue(droc15 == 0 ? "" : droc15 + "");
			headerCellroc1.setCellStyle(style32);

			headerCellroc2.setCellValue(droc11 == 0 ? "" : droc11 + "");
			headerCellroc2.setCellStyle(style32);

			headerCellroc3.setCellValue(droc7 == 0 ? "" : droc7 + "");
			headerCellroc3.setCellStyle(style32);

			headerCellroc4.setCellValue(droc5 == 0 ? "" : droc5 + "");
			headerCellroc4.setCellStyle(style32);

			headerCellroc5.setCellValue(droc2 == 0 ? "" : droc2 + "");
			headerCellroc5.setCellStyle(style32);

			headerCellroc6.setCellValue(droc1 == 0 ? "" : droc1 + "");
			headerCellroc6.setCellStyle(style32);

			headerCellroc7.setCellValue(droc15 + droc11 + droc7 + droc5 + droc2 + droc1);
			headerCellroc7.setCellStyle(style32);


		}
// Regulatory Other channel subtype
//		++prorow;
		int dro15 = 0, dro11 = 0, dro7 = 0, dro5 = 0, dro2 = 0, dro = 0;
		String remarkro = "";
		String payoutSpocRo = "";

		for (int indx = 0; indx < RegOthList.size(); indx++) {

			if (!remarkro.equalsIgnoreCase(RegOthList.get(indx).getOwnerWiseSubtypes())
					|| payoutSpocRo != null && !payoutSpocRo.equalsIgnoreCase(RegOthList.get(indx).getPayoutSpoc())) {

				if ((payoutSpocRo == null) || (remarkro != null && payoutSpocRo != null && !remarkro.equals("")
						&& !payoutSpocRo.equals(""))) {

					XSSFRow rowHeaderpd = sheet1.createRow(prorow++);
					XSSFCell headerCellpro = rowHeaderpd.createCell(0);
					XSSFCell headerCellpro1 = rowHeaderpd.createCell(1);
					XSSFCell headerCellpro2 = rowHeaderpd.createCell(2);
					XSSFCell headerCellpro3 = rowHeaderpd.createCell(3);
					XSSFCell headerCellpro4 = rowHeaderpd.createCell(4);
					XSSFCell headerCellpro5 = rowHeaderpd.createCell(5);
					XSSFCell headerCellpro6 = rowHeaderpd.createCell(6);
					XSSFCell headerCellpro7 = rowHeaderpd.createCell(7);
					XSSFCell headerCellpro8 = rowHeaderpd.createCell(8);

					headerCellpro.setCellValue(remarkro);
					headerCellpro.setCellStyle(style31);

					headerCellpro1.setCellValue(payoutSpocRo);
					headerCellpro1.setCellStyle(style31);

					headerCellpro2.setCellValue(dro15 == 0 ? "" : dro15 + "");
					headerCellpro2.setCellStyle(style31);

					headerCellpro3.setCellValue(dro11 == 0 ? "" : dro11 + "");
					headerCellpro3.setCellStyle(style31);

					headerCellpro4.setCellValue(dro7 == 0 ? "" : dro7 + "");
					headerCellpro4.setCellStyle(style31);

					headerCellpro5.setCellValue(dro5 == 0 ? "" : dro5 + "");
					headerCellpro5.setCellStyle(style31);

					headerCellpro6.setCellValue(dro2 == 0 ? "" : dro2 + "");
					headerCellpro6.setCellStyle(style31);

					headerCellpro7.setCellValue(dro == 0 ? "" : dro + "");
					headerCellpro7.setCellStyle(style31);

					headerCellpro8.setCellValue(dro15 + dro11 + dro7 + dro5 + dro2 + dro);
					headerCellpro8.setCellStyle(style31);
				}

				remarkro = RegOthList.get(indx).getOwnerWiseSubtypes();
				payoutSpocRo = RegOthList.get(indx).getPayoutSpoc();

				dro15 = 0;
				dro11 = 0;
				dro7 = 0;
				dro5 = 0;
				dro2 = 0;
				dro = 0;

			}

			if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dro15 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dro11 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dro7 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dro5 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dro2 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dro += RegOthList.get(indx).getCount();
			}
		}

		if (remarkro != null && payoutSpocRo != null && !remarkro.equals("") && !payoutSpocRo.equals("")) {
			XSSFRow rowHeaderpd = sheet1.createRow(prorow++);
			XSSFCell headerCellpro = rowHeaderpd.createCell(0);
			XSSFCell headerCellpro1 = rowHeaderpd.createCell(1);
			XSSFCell headerCellpro2 = rowHeaderpd.createCell(2);
			XSSFCell headerCellpro3 = rowHeaderpd.createCell(3);
			XSSFCell headerCellpro4 = rowHeaderpd.createCell(4);
			XSSFCell headerCellpro5 = rowHeaderpd.createCell(5);
			XSSFCell headerCellpro6 = rowHeaderpd.createCell(6);
			XSSFCell headerCellpro7 = rowHeaderpd.createCell(7);
			XSSFCell headerCellpro8 = rowHeaderpd.createCell(8);

			headerCellpro.setCellValue(remarkro);
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(payoutSpocRo);
			headerCellpro1.setCellStyle(style31);

			headerCellpro2.setCellValue(dro15 == 0 ? "" : dro15 + "");
			headerCellpro2.setCellStyle(style31);

			headerCellpro3.setCellValue(dro11 == 0 ? "" : dro11 + "");
			headerCellpro3.setCellStyle(style31);

			headerCellpro4.setCellValue(dro7 == 0 ? "" : dro7 + "");
			headerCellpro4.setCellStyle(style31);

			headerCellpro5.setCellValue(dro5 == 0 ? "" : dro5 + "");
			headerCellpro5.setCellStyle(style31);

			headerCellpro6.setCellValue(dro2 == 0 ? "" : dro2 + "");
			headerCellpro6.setCellStyle(style31);

			headerCellpro7.setCellValue(dro == 0 ? "" : dro + "");
			headerCellpro7.setCellStyle(style31);

			headerCellpro8.setCellValue(dro15 + dro11 + dro7 + dro5 + dro2 + dro);
			headerCellpro8.setCellStyle(style31);

		}

////Grand Total

		XSSFRow grandTotalRow = sheet1.createRow(prorow++);
		XSSFCell grandTotalCell = grandTotalRow.createCell(0);
		XSSFCell grandTotalCell1 = grandTotalRow.createCell(1);
		XSSFCell grandTotalCell2 = grandTotalRow.createCell(2);
		XSSFCell grandTotalCell3 = grandTotalRow.createCell(3);
		XSSFCell grandTotalCell4 = grandTotalRow.createCell(4);
		XSSFCell grandTotalCell5 = grandTotalRow.createCell(5);
		XSSFCell grandTotalCell6 = grandTotalRow.createCell(6);
		XSSFCell grandTotalCell7 = grandTotalRow.createCell(7);
		XSSFCell grandTotalCell8 = grandTotalRow.createCell(8);

		grandTotalCell.setCellValue("Grand Total");
		grandTotalCell.setCellStyle(style30);

		grandTotalCell1.setCellValue("");
		grandTotalCell1.setCellStyle(style30);

		grandTotalCell2.setCellValue(drpic15 + droc15);
		grandTotalCell2.setCellStyle(style30);

		grandTotalCell3.setCellValue(drpic11 + droc11);
		grandTotalCell3.setCellStyle(style30);

		grandTotalCell4.setCellValue(drpicp7 + droc7);
		grandTotalCell4.setCellStyle(style30);

		grandTotalCell5.setCellValue(drpicp5 + droc5);
		grandTotalCell5.setCellStyle(style30);

		grandTotalCell6.setCellValue(drpic2 + droc2);
		grandTotalCell6.setCellStyle(style30);

		grandTotalCell7.setCellValue(drpic + droc1);
		grandTotalCell7.setCellStyle(style30);

		grandTotalCell8.setCellValue((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
				+ (droc15 + droc11 + droc7 + droc5 + droc2 + droc1));
		grandTotalCell8.setCellStyle(style30);

	}

      private void fourthRegSubyTypeTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
	   
	   prorow++;
	   

	   
	   List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegIciList = finopsMISRepoImpl.MisPivotNonRegIc("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegOthCount = finopsMISRepoImpl.MisPivotNonRegOthCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegOthList = finopsMISRepoImpl.MisPivotNonRegOthList("Non Regulatory");
		
		
		

		    XSSFRow TATSubtypeRow = sheet1.createRow(prorow++);
		    XSSFCell TatCell = TATSubtypeRow.createCell(0);
	
			XSSFRow PayoutRow = sheet1.createRow(prorow++);
			XSSFCell TatCell1 = PayoutRow.createCell(0);
			XSSFCell TatCell2 = PayoutRow.createCell(1);
			XSSFCell TatCell3 = PayoutRow.createCell(2);
			XSSFCell TatCell4 = PayoutRow.createCell(3);
			XSSFCell TatCell5 = PayoutRow.createCell(4);
			XSSFCell TatCell6 = PayoutRow.createCell(5);
			XSSFCell TatCell7 = PayoutRow.createCell(6);
			XSSFCell TatCell8 = PayoutRow.createCell(7);
			XSSFCell TatCell9 = PayoutRow.createCell(8);


			XSSFFont font30 = workbook.createFont();
			font30.setFontName("Calibri");
			font30.setFontHeightInPoints((short) 11);
			font30.setBold(true);

			XSSFFont font31 = workbook.createFont();
			font31.setFontName("Calibri");
			font31.setColor(IndexedColors.WHITE.getIndex());
			font31.setBold(true);
			font31.setFontHeightInPoints((short) 11);

			XSSFFont font32 = workbook.createFont();
			font32.setFontName("Calibri");
			font32.setColor(IndexedColors.BLACK.getIndex());
			font32.setBold(true);
			font32.setFontHeightInPoints((short) 11);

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
//			sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

			XSSFCellStyle style32 = workbook.createCellStyle();
			style32.setFont(font32);
			style32.setDataFormat(fmt6.getFormat("@"));
			style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style32.setBorderTop(BorderStyle.THIN);
			style32.setBorderBottom(BorderStyle.THIN);
			style32.setBorderRight(BorderStyle.THIN);
			style32.setBorderLeft(BorderStyle.THIN);

			XSSFCellStyle style31 = workbook.createCellStyle();
			style31.setFont(font30);
			style31.setDataFormat(fmt6.getFormat("@"));
			style31.setBorderTop(BorderStyle.THIN);
			style31.setBorderBottom(BorderStyle.THIN);
			style31.setBorderRight(BorderStyle.THIN);
			style31.setBorderLeft(BorderStyle.THIN);
//			sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

			
			TatCell.setCellValue("'TAT Wise Sub Types Open Call as of ");
			TatCell.setCellStyle(style30);

			
			
			TatCell1.setCellValue("Non - Regulatory - SubType's");
			TatCell1.setCellStyle(style30);

			TatCell2.setCellValue("Payout SPOC");
			TatCell2.setCellStyle(style30);

			TatCell3.setCellValue("> 15 Days");
			TatCell3.setCellStyle(style30);

			TatCell4.setCellValue("11-15 Days");
			TatCell4.setCellStyle(style30);

			TatCell5.setCellValue("7-10 Days");
			TatCell5.setCellStyle(style30);

			TatCell6.setCellValue("5-6 Days");
			TatCell6.setCellStyle(style30);

			TatCell7.setCellValue("2-4 Days");
			TatCell7.setCellStyle(style30);

			TatCell8.setCellValue("0-1 Days");
			TatCell8.setCellStyle(style30);

			TatCell9.setCellValue("Grand Total");
			TatCell9.setCellStyle(style30);

					
		
		// non Regulatory Icici Channel count

				int dnric15 = 0, dnri11 = 0, dnri7 = 0, dnri5 = 0, dnri2 = 0, dnri1 = 0;
				String headingic = "ICICI Channel";
				String nricPayout = "";
			

				for (int indx = 0; indx < NonRegIciCount.size(); indx++) {

					XSSFRow rowHeaderpv = sheet1.createRow(prorow);
					XSSFCell headerCell034 = rowHeaderpv.createCell(0);
					XSSFCell headerCellrocPaySp = rowHeaderpv.createCell(1);
					XSSFCell headerCellnri1 = rowHeaderpv.createCell(2);
					XSSFCell headerCellnri2 = rowHeaderpv.createCell(3);
					XSSFCell headerCellnri3 = rowHeaderpv.createCell(4);
					XSSFCell headerCellnri4 = rowHeaderpv.createCell(5);
					XSSFCell headerCellnri5 = rowHeaderpv.createCell(6);
					XSSFCell headerCellnri6 = rowHeaderpv.createCell(7);
					XSSFCell headerCellnri7 = rowHeaderpv.createCell(8);

					

//				 System.out.println("Ageing value: " + NonRegIciCount.get(indx).getAgeing());
		//
//				 System.out.println("7 days  "+dnri7);

					if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnric15 += NonRegIciCount.get(indx).getCount();

					} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnri11 += NonRegIciCount.get(indx).getCount();

					} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
						dnri7 += NonRegIciCount.get(indx).getCount(); // count is not print

					} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
						dnri5 += NonRegIciCount.get(indx).getCount();

					} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnri2 += NonRegIciCount.get(indx).getCount();

					} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnri1 += NonRegIciCount.get(indx).getCount();

					}
					
					headerCell034.setCellValue(headingic);
					headerCell034.setCellStyle(style32);

					headerCellrocPaySp.setCellValue(nricPayout);
					headerCellrocPaySp.setCellStyle(style32);

					headerCellnri1.setCellValue(dnric15 == 0 ? "" : dnric15 + "");
					headerCellnri1.setCellStyle(style32);

					headerCellnri2.setCellValue(dnri11 == 0 ? "" : dnri11 + "");
					headerCellnri2.setCellStyle(style32);

					headerCellnri3.setCellValue(dnri7 == 0 ? "" : dnri7 + "");
					headerCellnri3.setCellStyle(style32);

					headerCellnri4.setCellValue(dnri5 == 0 ? "" : dnri5 + "");
					headerCellnri4.setCellStyle(style32);

					headerCellnri5.setCellValue(dnri2 == 0 ? "" : dnri2 + "");
					headerCellnri5.setCellStyle(style32);

					headerCellnri6.setCellValue(dnri1 == 0 ? "" : dnri1 + "");
					headerCellnri6.setCellStyle(style32);

					headerCellnri7.setCellValue(dnric15 + dnri11 + dnri7 + dnri5 + dnri2 + dnri1);
					headerCellnri7.setCellStyle(style32);

				}

				
//				  ++prorow;
				   
				// Non Regulatory ICICI Subtype

				int dnris15 = 0, dnris11 = 0, dnris7 = 0, dnris5 = 0, dnris2 = 0, dnris = 0;
				String Subnri = "";
				String nripayoutSpoc = "";
		
				for (int indx = 0; indx < NonRegIciList.size(); indx++) {

					if (!Subnri.equalsIgnoreCase(NonRegIciList.get(indx).getOwnerWiseSubtypes()) || nripayoutSpoc != null
							&& !nripayoutSpoc.equalsIgnoreCase(NonRegIciList.get(indx).getPayoutSpoc())) {
						if ((nripayoutSpoc == null) || (Subnri != null && nripayoutSpoc != null && !Subnri.equals("")
								&& !nripayoutSpoc.equals(""))) {

							XSSFRow rowHeadernri = sheet1.createRow(prorow++);
							XSSFCell headerCellnris = rowHeadernri.createCell(0);
							XSSFCell headerCellnris1 = rowHeadernri.createCell(1);
							XSSFCell headerCellnris2 = rowHeadernri.createCell(2);
							XSSFCell headerCellnris3 = rowHeadernri.createCell(3);
							XSSFCell headerCellnris4 = rowHeadernri.createCell(4);
							XSSFCell headerCellnris5 = rowHeadernri.createCell(5);
							XSSFCell headerCellnris6 = rowHeadernri.createCell(6);
							XSSFCell headerCellnris7 = rowHeadernri.createCell(7);
							XSSFCell headerCellnris8 = rowHeadernri.createCell(8);

							headerCellnris.setCellValue(Subnri);
							headerCellnris.setCellStyle(style31);

							headerCellnris1.setCellValue(nripayoutSpoc);
							headerCellnris1.setCellStyle(style31);

							headerCellnris2.setCellValue(dnris15 == 0 ? "" : dnris15 + "");
							headerCellnris2.setCellStyle(style31);

							headerCellnris3.setCellValue(dnris11 == 0 ? "" : dnris11 + "");
							headerCellnris3.setCellStyle(style31);

							headerCellnris4.setCellValue(dnris7 == 0 ? "" : dnris7 + "");
							headerCellnris4.setCellStyle(style31);

							headerCellnris5.setCellValue(dnris5 == 0 ? "" : dnris5 + "");
							headerCellnris5.setCellStyle(style31);

							headerCellnris6.setCellValue(dnris2 == 0 ? "" : dnris2 + "");
							headerCellnris6.setCellStyle(style31);

							headerCellnris7.setCellValue(dnris == 0 ? "" : dnris + "");
							headerCellnris7.setCellStyle(style31);

							headerCellnris8.setCellValue(dnris15 + dnris11 + dnris7 + dnris5 + dnris2 + dnris);
							headerCellnris8.setCellStyle(style31);
						}

						Subnri = NonRegIciList.get(indx).getOwnerWiseSubtypes();
						nripayoutSpoc = NonRegIciList.get(indx).getPayoutSpoc();
						dnris15 = 0;
						dnris11 = 0;
						dnris7 = 0;
						dnris5 = 0;
						dnris2 = 0;
						dnris = 0;

					}
					if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnris15 += NonRegIciList.get(indx).getCount();
					} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnris11 += NonRegIciList.get(indx).getCount();
					} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
						dnris7 += NonRegIciList.get(indx).getCount();
					} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
						dnris5 += NonRegIciList.get(indx).getCount();
					} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnris2 += NonRegIciList.get(indx).getCount();
					} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnris += NonRegIciList.get(indx).getCount();
					}
				}

				if (Subnri != null && nripayoutSpoc != null && !Subnri.equals("") && !nripayoutSpoc.equals("")) {
					XSSFRow rowHeadernri = sheet1.createRow(prorow++);
					XSSFCell headerCellnris = rowHeadernri.createCell(0);
					XSSFCell headerCellnris1 = rowHeadernri.createCell(1);
					XSSFCell headerCellnris2 = rowHeadernri.createCell(2);
					XSSFCell headerCellnris3 = rowHeadernri.createCell(3);
					XSSFCell headerCellnris4 = rowHeadernri.createCell(4);
					XSSFCell headerCellnris5 = rowHeadernri.createCell(5);
					XSSFCell headerCellnris6 = rowHeadernri.createCell(6);
					XSSFCell headerCellnris7 = rowHeadernri.createCell(7);
					XSSFCell headerCellnris8 = rowHeadernri.createCell(8);

					headerCellnris.setCellValue(Subnri);
					headerCellnris.setCellStyle(style31);

					headerCellnris1.setCellValue(nripayoutSpoc);
					headerCellnris1.setCellStyle(style31);

					headerCellnris2.setCellValue(dnris15 == 0 ? "" : dnris15 + "");
					headerCellnris2.setCellStyle(style31);

					headerCellnris3.setCellValue(dnris11 == 0 ? "" : dnris11 + "");
					headerCellnris3.setCellStyle(style31);

					headerCellnris4.setCellValue(dnris7 == 0 ? "" : dnris7 + "");
					headerCellnris4.setCellStyle(style31);

					headerCellnris5.setCellValue(dnris5 == 0 ? "" : dnris5 + "");
					headerCellnris5.setCellStyle(style31);

					headerCellnris6.setCellValue(dnris2 == 0 ? "" : dnris2 + "");
					headerCellnris6.setCellStyle(style31);

					headerCellnris7.setCellValue(dnris == 0 ? "" : dnris + "");
					headerCellnris7.setCellStyle(style31);

					headerCellnris8.setCellValue(dnris15 + dnris11 + dnris7 + dnris5 + dnris2 + dnris);
					headerCellnris8.setCellStyle(style31);

				}

				// Non Regulatory Other channel count

				int dnroc15 = 0, dnroc11 = 0, dnroc7 = 0, dnroc5 = 0, dnroc2 = 0, dnroc1 = 0;
				String nrheading = "Other Channel";
				String nrocPayout = "";
	

				for (int indx = 0; indx < NonRegOthCount.size(); indx++) {

					XSSFRow rowHeaderpv = sheet1.createRow(prorow);
					XSSFCell headerCellnroc = rowHeaderpv.createCell(0);
					XSSFCell headerCellnrocPaySp = rowHeaderpv.createCell(1);
					XSSFCell headerCellnroc1 = rowHeaderpv.createCell(2);
					XSSFCell headerCellnroc2 = rowHeaderpv.createCell(3);
					XSSFCell headerCellnroc3 = rowHeaderpv.createCell(4);
					XSSFCell headerCellnroc4 = rowHeaderpv.createCell(5);
					XSSFCell headerCellnroc5 = rowHeaderpv.createCell(6);
					XSSFCell headerCellnroc6 = rowHeaderpv.createCell(7);
					XSSFCell headerCellnroc7 = rowHeaderpv.createCell(8);

					

					if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnroc15 += NonRegOthCount.get(indx).getCount();

					} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnroc11 += NonRegOthCount.get(indx).getCount();

					} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
						dnroc7 += NonRegOthCount.get(indx).getCount();

					} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
						dnroc5 += NonRegOthCount.get(indx).getCount();

					} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnroc2 += NonRegOthCount.get(indx).getCount();

					} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnroc1 += NonRegOthCount.get(indx).getCount();

					}
					
					headerCellnroc.setCellValue(nrheading);
					headerCellnroc.setCellStyle(style32);

					headerCellnrocPaySp.setCellValue(nrocPayout);
					headerCellnrocPaySp.setCellStyle(style32);

					headerCellnroc1.setCellValue(dnroc15 == 0 ? "" : dnroc15 + "");
					headerCellnroc1.setCellStyle(style32);

					headerCellnroc2.setCellValue(dnroc11 == 0 ? "" : dnroc11 + "");
					headerCellnroc2.setCellStyle(style32);

					headerCellnroc3.setCellValue(dnroc7 == 0 ? "" : dnroc7 + "");
					headerCellnroc3.setCellStyle(style32);

					headerCellnroc4.setCellValue(dnroc5 == 0 ? "" : dnroc5 + "");
					headerCellnroc4.setCellStyle(style32);

					headerCellnroc5.setCellValue(dnroc2 == 0 ? "" : dnroc2 + "");
					headerCellnroc5.setCellStyle(style32);

					headerCellnroc6.setCellValue(dnroc1 == 0 ? "" : dnroc1 + "");
					headerCellnroc6.setCellStyle(style32);

					headerCellnroc7.setCellValue(dnroc15 + dnroc11 + dnroc7 + dnroc5 + dnroc2 + dnroc1);
					headerCellnroc7.setCellStyle(style32);

				}
//
//				  ++prorow;
				   
				// Non Regulatory Other channel Subtype

				int dnros15 = 0, dnros11 = 0, dnros7 = 0, dnros5 = 0, dnros2 = 0, dnros = 0;
				String remarknros = "";
				String payoutSpocNros = "";
			
				for (int indx = 0; indx < NonRegOthList.size(); indx++) {

					if (!remarknros.equalsIgnoreCase(NonRegOthList.get(indx).getOwnerWiseSubtypes()) || payoutSpocNros != null
							&& !payoutSpocNros.equalsIgnoreCase(NonRegOthList.get(indx).getPayoutSpoc())) {
						if ((payoutSpocNros == null) || (remarknros != null && payoutSpocNros != null && !remarknros.equals("")
								&& !payoutSpocNros.equals(""))) {

							XSSFRow rowHeadernros = sheet1.createRow(prorow++);
							XSSFCell headerCellnros = rowHeadernros.createCell(0);
							XSSFCell headerCellnros1 = rowHeadernros.createCell(1);
							XSSFCell headerCellnros2 = rowHeadernros.createCell(2);
							XSSFCell headerCellnros3 = rowHeadernros.createCell(3);
							XSSFCell headerCellnros4 = rowHeadernros.createCell(4);
							XSSFCell headerCellnros5 = rowHeadernros.createCell(5);
							XSSFCell headerCellnros6 = rowHeadernros.createCell(6);
							XSSFCell headerCellnros7 = rowHeadernros.createCell(7);
							XSSFCell headerCellnros8 = rowHeadernros.createCell(8);

							headerCellnros.setCellValue(remarknros);
							headerCellnros.setCellStyle(style31);

							headerCellnros1.setCellValue(payoutSpocNros);
							headerCellnros1.setCellStyle(style31);

							headerCellnros2.setCellValue(dnros15 == 0 ? "" : dnros15 + "");
							headerCellnros2.setCellStyle(style31);

							headerCellnros3.setCellValue(dnros11 == 0 ? "" : dnros11 + "");
							headerCellnros3.setCellStyle(style31);

							headerCellnros4.setCellValue(dnros7 == 0 ? "" : dnros7 + "");
							headerCellnros4.setCellStyle(style31);

							headerCellnros5.setCellValue(dnros5 == 0 ? "" : dnros5 + "");
							headerCellnros5.setCellStyle(style31);

							headerCellnros6.setCellValue(dnros2 == 0 ? "" : dnros2 + "");
							headerCellnros6.setCellStyle(style31);

							headerCellnros7.setCellValue(dnros == 0 ? "" : dnros + "");
							headerCellnros7.setCellStyle(style31);

							headerCellnros8.setCellValue(dnros15 + dnros11 + dnros7 + dnros5 + dnros2 + dnros);
							headerCellnros8.setCellStyle(style31);
						}

						remarknros = NonRegOthList.get(indx).getOwnerWiseSubtypes();
						payoutSpocNros = NonRegOthList.get(indx).getPayoutSpoc();

						dnros15 = 0;
						dnros11 = 0;
						dnros7 = 0;
						dnros5 = 0;
						dnros2 = 0;
						dnros = 0;

					}

					if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnros15 += NonRegOthList.get(indx).getCount();
					} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnros11 += NonRegOthList.get(indx).getCount();
					} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
						dnros7 += NonRegOthList.get(indx).getCount();
					} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
						dnros5 += NonRegOthList.get(indx).getCount();
					} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnros2 += NonRegOthList.get(indx).getCount();
					} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnros += NonRegOthList.get(indx).getCount();
					}
				}

				if (remarknros != null && payoutSpocNros != null && !remarknros.equals("") && !payoutSpocNros.equals("")) {

					XSSFRow rowHeadernros = sheet1.createRow(prorow++);
					XSSFCell headerCellnros = rowHeadernros.createCell(0);
					XSSFCell headerCellnros1 = rowHeadernros.createCell(1);
					XSSFCell headerCellnros2 = rowHeadernros.createCell(2);
					XSSFCell headerCellnros3 = rowHeadernros.createCell(3);
					XSSFCell headerCellnros4 = rowHeadernros.createCell(4);
					XSSFCell headerCellnros5 = rowHeadernros.createCell(5);
					XSSFCell headerCellnros6 = rowHeadernros.createCell(6);
					XSSFCell headerCellnros7 = rowHeadernros.createCell(7);
					XSSFCell headerCellnros8 = rowHeadernros.createCell(8);

					headerCellnros.setCellValue(remarknros);
					headerCellnros.setCellStyle(style31);

					headerCellnros1.setCellValue(payoutSpocNros);
					headerCellnros1.setCellStyle(style31);

					headerCellnros2.setCellValue(dnros15 == 0 ? "" : dnros15 + "");
					headerCellnros2.setCellStyle(style31);

					headerCellnros3.setCellValue(dnros11 == 0 ? "" : dnros11 + "");
					headerCellnros3.setCellStyle(style31);

					headerCellnros4.setCellValue(dnros7 == 0 ? "" : dnros7 + "");
					headerCellnros4.setCellStyle(style31);

					headerCellnros5.setCellValue(dnros5 == 0 ? "" : dnros5 + "");
					headerCellnros5.setCellStyle(style31);

					headerCellnros6.setCellValue(dnros2 == 0 ? "" : dnros2 + "");
					headerCellnros6.setCellStyle(style31);

					headerCellnros7.setCellValue(dnros == 0 ? "" : dnros + "");
					headerCellnros7.setCellStyle(style31);

					headerCellnros8.setCellValue(dnros15 + dnros11 + dnros7 + dnros5 + dnros2 + dnros);
					headerCellnros8.setCellStyle(style31);

				}

				// Grand total Non regulatory

				XSSFRow grandTotalRowNR = sheet1.createRow(prorow++);
				XSSFCell grandTotalCellNR = grandTotalRowNR.createCell(0);
				XSSFCell grandTotalCellNR1 = grandTotalRowNR.createCell(1);
				XSSFCell grandTotalCellNR2 = grandTotalRowNR.createCell(2);
				XSSFCell grandTotalCellNR3 = grandTotalRowNR.createCell(3);
				XSSFCell grandTotalCellNR4 = grandTotalRowNR.createCell(4);
				XSSFCell grandTotalCellNR5 = grandTotalRowNR.createCell(5);
				XSSFCell grandTotalCellNR6 = grandTotalRowNR.createCell(6);
				XSSFCell grandTotalCellNR7 = grandTotalRowNR.createCell(7);
				XSSFCell grandTotalCellNR8 = grandTotalRowNR.createCell(8);

				grandTotalCellNR.setCellValue("Grand Total");
				grandTotalCellNR.setCellStyle(style30);

				grandTotalCellNR1.setCellValue("");
				grandTotalCellNR1.setCellStyle(style30);

				grandTotalCellNR2.setCellValue(dnric15 + dnroc15);
				grandTotalCellNR2.setCellStyle(style30);

				grandTotalCellNR3.setCellValue(dnri11 + dnroc11);
				grandTotalCellNR3.setCellStyle(style30);

				grandTotalCellNR4.setCellValue(dnri7 + dnroc7);
				grandTotalCellNR4.setCellStyle(style30);

				grandTotalCellNR5.setCellValue(dnri5 + dnroc5);
				grandTotalCellNR5.setCellStyle(style30);

				grandTotalCellNR6.setCellValue(dnri2 + dnroc2);
				grandTotalCellNR6.setCellStyle(style30);

				grandTotalCellNR7.setCellValue(dnri1 + dnroc1);
				grandTotalCellNR7.setCellStyle(style30);

				grandTotalCellNR8.setCellValue((dnric15 + dnri11 + dnri7 + dnri5 + dnri2 + dnri1)
						+ (dnroc15 + dnroc11 + dnroc7 + dnroc5 + dnroc2 + dnroc1));
				grandTotalCellNR8.setCellStyle(style30);
	   
	
}




	  
 



	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
		throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		  XSSFSheet sheet1 = workbook.createSheet("Table");

		  firstTable(workbook, sheet1);
		  
		  secondNonRegTable(workbook, sheet1) ;
		  
		  thirdRegSubyTypeTable (workbook, sheet1) ;
		  
		  fourthRegSubyTypeTable (workbook, sheet1) ;
		  


		
	        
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
			XSSFCell headerCell31 = rowHeader.createCell(30);
//			XSSFCell headerCell32 = rowHeader.createCell(31);
//			XSSFCell headerCell33 = rowHeader.createCell(32);
//			XSSFCell headerCell34 = rowHeader.createCell(33);
//			XSSFCell headerCell35 = rowHeader.createCell(34);
//			XSSFCell headerCell36 = rowHeader.createCell(35);
//			XSSFCell headerCell37 = rowHeader.createCell(36);
//			XSSFCell headerCell38 = rowHeader.createCell(37);
//			XSSFCell headerCell39 = rowHeader.createCell(38);
//			XSSFCell headerCell40 = rowHeader.createCell(39);
//			XSSFCell headerCell41 = rowHeader.createCell(40);
//			XSSFCell headerCell42 = rowHeader.createCell(41);
//			XSSFCell headerCell43 = rowHeader.createCell(42);
//			XSSFCell headerCell44 = rowHeader.createCell(43);
//			XSSFCell headerCell45 = rowHeader.createCell(44);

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

			headerCell1.setCellValue("RecvdDate");
			headerCell1.setCellStyle(style);

			headerCell2.setCellValue("CallType");
			headerCell2.setCellStyle(style);

			headerCell3.setCellValue("Subtype");
			headerCell3.setCellStyle(style);

			headerCell4.setCellValue("Owner wise Subtypes ");
			headerCell4.setCellStyle(style);

			headerCell5.setCellValue("Callcategory");
			headerCell5.setCellStyle(style);

			headerCell6.setCellValue("Regulatory TAT");
			headerCell6.setCellStyle(style);

			headerCell7.setCellValue("Callid");
			headerCell7.setCellStyle(style);

			headerCell8.setCellValue("Policyno");
			headerCell8.setCellStyle(style);

//			headerCell9.setCellValue("LPPS AMT");
//			headerCell9.setCellStyle(style);
	//
//			headerCell10.setCellValue("STANDARD");
//			headerCell10.setCellStyle(style);
	//
//			headerCell11.setCellValue("FINAL");
//			headerCell11.setCellStyle(style);
//			
//			headerCell12.setCellValue("follow up remarks");
//			headerCell12.setCellStyle(style);

			headerCell9.setCellValue("Owner");
			headerCell9.setCellStyle(style);

			headerCell10.setCellValue("Callsource");
			headerCell10.setCellStyle(style);

			headerCell11.setCellValue("Location1");
			headerCell11.setCellStyle(style);

			headerCell12.setCellValue("State");
			headerCell12.setCellStyle(style);

			headerCell13.setCellValue("Calldesc");
			headerCell13.setCellStyle(style);

			headerCell14.setCellValue("Custid");
			headerCell14.setCellStyle(style);

			headerCell15.setCellValue("Applicationno");
			headerCell15.setCellStyle(style);

			headerCell16.setCellValue("Callstatus");
			headerCell16.setCellStyle(style);

//			headerCell21.setCellValue("Expected Closer Date");
//			headerCell21.setCellStyle(style);

			headerCell17.setCellValue("Todays date");
			headerCell17.setCellStyle(style);

//			headerCell23.setCellValue("Ageing");
//			headerCell23.setCellStyle(style);
	//
//			headerCell24.setCellValue("TAT Status");
//			headerCell24.setCellStyle(style);

			headerCell18.setCellValue("Recvdby");
			headerCell18.setCellStyle(style);

			headerCell19.setCellValue("Prodcode");
			headerCell19.setCellStyle(style);

			headerCell20.setCellValue("PD OWNERSHIP");
			headerCell20.setCellStyle(style);

			headerCell21.setCellValue("OWNERSHIP");
			headerCell21.setCellStyle(style);

			headerCell22.setCellValue("STANDARD REMARK");
			headerCell22.setCellStyle(style);

			headerCell23.setCellValue("Reason");
			headerCell23.setCellStyle(style);

			headerCell24.setCellValue("DateAssign");
			headerCell24.setCellStyle(style);

			headerCell25.setCellValue("CAMS REMARK");
			headerCell25.setCellStyle(style);

			headerCell26.setCellValue("Final REMARK");
			headerCell26.setCellStyle(style);

			headerCell27.setCellValue("Days");
			headerCell27.setCellStyle(style);

			headerCell28.setCellValue("AGEING1");
			headerCell28.setCellStyle(style);

			headerCell29.setCellValue("HOLD");
			headerCell29.setCellStyle(style);

			headerCell30.setCellValue("HOLD Reason");
			headerCell30.setCellStyle(style);

//			headerCell38.setCellValue("ELC SPOOL");
//			headerCell38.setCellStyle(style);
	//
//			headerCell39.setCellValue("CPD SPOOL");
//			headerCell39.setCellStyle(style);
	//
//			headerCell40.setCellValue("ELE TOT STATUS");
//			headerCell40.setCellStyle(style);

//			headerCell41.setCellValue("BANK REJECTION");
//			headerCell41.setCellStyle(style);
	//
//			headerCell42.setCellValue("UNAUTH PRN");
//			headerCell42.setCellStyle(style);
//			
//			
	//
//			headerCell43.setCellValue("STOP PAYMENT STATUS");
//			headerCell43.setCellStyle(style);
//			
			headerCell31.setCellValue("Channel Description 9");
			headerCell31.setCellStyle(style);

			List<FinopsPayoutMisModel> transactionList = finopsRepo.finopsMis();
			for (int row = 1; row <= transactionList.size(); row++) {
				XSSFRow empDataRow = sheet.createRow(row);

				XSSFCell recvdDate = empDataRow.createCell(0);
				XSSFCell callType = empDataRow.createCell(1);
				XSSFCell subtype = empDataRow.createCell(2);
				XSSFCell ownerWiseSubtypes = empDataRow.createCell(3);
				XSSFCell callCategory = empDataRow.createCell(4);
				XSSFCell regulatoryTAT = empDataRow.createCell(5);
				XSSFCell callId = empDataRow.createCell(6);
				XSSFCell policyNo = empDataRow.createCell(7);
//				    XSSFCell lppsAmt = empDataRow.createCell(8);
//				   XSSFCell prodataMIS = empDataRow.createCell(9);
//				    XSSFCell unclaimStatus = empDataRow.createCell(10);
//	                XSSFCell followUpRemarks = empDataRow.createCell(11);
				XSSFCell owner = empDataRow.createCell(8);
				XSSFCell callSource = empDataRow.createCell(9);
				XSSFCell location1 = empDataRow.createCell(10);
				XSSFCell state = empDataRow.createCell(11);
				XSSFCell callDesc = empDataRow.createCell(12);
				XSSFCell custId = empDataRow.createCell(13);
				XSSFCell applicationNo = empDataRow.createCell(14);
				XSSFCell callStatus = empDataRow.createCell(15);
//				    XSSFCell expectedCloserDate = empDataRow.createCell(20);
				XSSFCell todaysDate = empDataRow.createCell(16);
//				    XSSFCell ageing = empDataRow.createCell(22);
//				    XSSFCell tatStatus = empDataRow.createCell(23);
				XSSFCell recvdBy = empDataRow.createCell(17);
				XSSFCell prodCode = empDataRow.createCell(18);
				XSSFCell pdOwnership = empDataRow.createCell(19);
				XSSFCell ownership = empDataRow.createCell(20);
				XSSFCell standardRemark = empDataRow.createCell(21);
				XSSFCell reason = empDataRow.createCell(22);
				XSSFCell dateAssign = empDataRow.createCell(23);
				XSSFCell camsRemark = empDataRow.createCell(24);
				XSSFCell finalRemark = empDataRow.createCell(25);
				XSSFCell days = empDataRow.createCell(26);
				XSSFCell ageing1 = empDataRow.createCell(27);
				XSSFCell hold = empDataRow.createCell(28);
				XSSFCell holdReason = empDataRow.createCell(29);
//				    XSSFCell elcSpool = empDataRow.createCell(37);
//				    XSSFCell cpdSpool = empDataRow.createCell(38);
//				    XSSFCell eleTotStatus = empDataRow.createCell(39);
//				    XSSFCell bankRejection = empDataRow.createCell(40);
//				    XSSFCell unauthPrn = empDataRow.createCell(41);
//				    XSSFCell stopPaymentStatus = empDataRow.createCell(42);
				XSSFCell channelDescription9 = empDataRow.createCell(30);

				recvdDate.setCellValue(transactionList.get(row - 1).getRecvdDate() == null
						|| transactionList.get(row - 1).getRecvdDate().equals("") ? "#NA"
								: transactionList.get(row - 1).getRecvdDate());
				callType.setCellValue(transactionList.get(row - 1).getCallType() == null
						|| transactionList.get(row - 1).getCallType().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallType());
				subtype.setCellValue(transactionList.get(row - 1).getSubtype() == null
						|| transactionList.get(row - 1).getSubtype().equals("") ? "#NA"
								: transactionList.get(row - 1).getSubtype());
				ownerWiseSubtypes.setCellValue(transactionList.get(row - 1).getOwnerWiseSubtypes() == null
						|| transactionList.get(row - 1).getOwnerWiseSubtypes().equals("") ? "#NA"
								: transactionList.get(row - 1).getOwnerWiseSubtypes());
				callCategory.setCellValue(transactionList.get(row - 1).getCallCategory() == null
						|| transactionList.get(row - 1).getCallCategory().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallCategory());
				regulatoryTAT.setCellValue(transactionList.get(row - 1).getRegulatoryTAT() == null
						|| transactionList.get(row - 1).getRegulatoryTAT().equals("") ? "#NA"
								: transactionList.get(row - 1).getRegulatoryTAT());
				callId.setCellValue(transactionList.get(row - 1).getCallId() == null
						|| transactionList.get(row - 1).getCallId().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallId());
				policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo() == null
						|| transactionList.get(row - 1).getPolicyNo().equals("") ? "#NA"
								: transactionList.get(row - 1).getPolicyNo());

//			    lppsAmt.setCellValue(transactionList.get(row - 1).getLppsAmt() == null || transactionList.get(row - 1).getLppsAmt().equals("") ? "#NA" : transactionList.get(row - 1).getLppsAmt());
//			    prodataMIS.setCellValue(transactionList.get(row - 1).getProdataMIS() == null || transactionList.get(row - 1).getProdataMIS().equals("") ? "#NA" : transactionList.get(row - 1).getProdataMIS());
//			    unclaimStatus.setCellValue(transactionList.get(row - 1).getUnclaimStatus() == null || transactionList.get(row - 1).getUnclaimStatus().equals("") ? "NA" : transactionList.get(row - 1).getUnclaimStatus() );
//			    followUpRemarks.setCellValue(transactionList.get(row - 1).getFollowUpRemarks() == null || transactionList.get(row - 1).getFollowUpRemarks().equals("") ? "#NA" : transactionList.get(row - 1).getFollowUpRemarks());

				owner.setCellValue(transactionList.get(row - 1).getOwner() == null
						|| transactionList.get(row - 1).getOwner().equals("") ? "#NA"
								: transactionList.get(row - 1).getOwner());
				callSource.setCellValue(transactionList.get(row - 1).getCallSource() == null
						|| transactionList.get(row - 1).getCallSource().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallSource());
				location1.setCellValue(transactionList.get(row - 1).getLocation1() == null
						|| transactionList.get(row - 1).getLocation1().equals("") ? "#NA"
								: transactionList.get(row - 1).getLocation1());
				state.setCellValue(transactionList.get(row - 1).getState() == null
						|| transactionList.get(row - 1).getState().equals("") ? "#NA"
								: transactionList.get(row - 1).getState());
				callDesc.setCellValue(transactionList.get(row - 1).getCallDesc() == null
						|| transactionList.get(row - 1).getCallDesc().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallDesc());
				custId.setCellValue(transactionList.get(row - 1).getCustId() == null
						|| transactionList.get(row - 1).getCustId().equals("") ? "#NA"
								: transactionList.get(row - 1).getCustId());
				applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo() == null
						|| transactionList.get(row - 1).getApplicationNo().equals("") ? "#NA"
								: transactionList.get(row - 1).getApplicationNo());
				callStatus.setCellValue(transactionList.get(row - 1).getCallStatus() == null
						|| transactionList.get(row - 1).getCallStatus().equals("") ? "#NA"
								: transactionList.get(row - 1).getCallStatus());

//			    expectedCloserDate.setCellValue(transactionList.get(row - 1).getExpectedCloserDate() == null || transactionList.get(row - 1).getExpectedCloserDate().equals("") ? "#NA" : transactionList.get(row - 1).getExpectedCloserDate());

				todaysDate.setCellValue(transactionList.get(row - 1).getTodaysDate() == null
						|| transactionList.get(row - 1).getTodaysDate().equals("") ? "#NA"
								: transactionList.get(row - 1).getTodaysDate());

//			    ageing.setCellValue(transactionList.get(row - 1).getAgeing() == null || transactionList.get(row - 1).getAgeing().equals("")? "#NA" : transactionList.get(row - 1).getAgeing());
//			    tatStatus.setCellValue(transactionList.get(row - 1).getTatStatus() == null || transactionList.get(row - 1).getTatStatus().equals("")? "#NA" : transactionList.get(row - 1).getTatStatus());

				recvdBy.setCellValue(transactionList.get(row - 1).getRecvdBy() == null
						|| transactionList.get(row - 1).getRecvdBy().equals("") ? "#NA"
								: transactionList.get(row - 1).getRecvdBy());
				prodCode.setCellValue(transactionList.get(row - 1).getProdCode() == null
						|| transactionList.get(row - 1).getProdCode().equals("") ? "#NA"
								: transactionList.get(row - 1).getProdCode());
				pdOwnership.setCellValue(transactionList.get(row - 1).getPdOwnership() == null
						|| transactionList.get(row - 1).getPdOwnership().equals("") ? "#NA"
								: transactionList.get(row - 1).getPdOwnership());
				ownership.setCellValue(transactionList.get(row - 1).getOwnership() == null
						|| transactionList.get(row - 1).getOwnership().equals("") ? "#NA"
								: transactionList.get(row - 1).getOwnership());
				standardRemark.setCellValue(transactionList.get(row - 1).getStandardRemark() == null
						|| transactionList.get(row - 1).getStandardRemark().equals("") ? "#NA"
								: transactionList.get(row - 1).getStandardRemark());
				reason.setCellValue(transactionList.get(row - 1).getReason() == null
						|| transactionList.get(row - 1).getReason().equals("") ? "#NA"
								: transactionList.get(row - 1).getReason());
				dateAssign.setCellValue(transactionList.get(row - 1).getDateAssign() == null
						|| transactionList.get(row - 1).getDateAssign().equals("") ? "#NA"
								: transactionList.get(row - 1).getDateAssign());
				camsRemark.setCellValue(transactionList.get(row - 1).getCamsRemark() == null
						|| transactionList.get(row - 1).getCamsRemark().equals("") ? "#NA"
								: transactionList.get(row - 1).getCamsRemark());
				finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark() == null
						|| transactionList.get(row - 1).getFinalRemark().equals("") ? "NA"
								: transactionList.get(row - 1).getFinalRemark());
				days.setCellValue(
						transactionList.get(row - 1).getDays() == null || transactionList.get(row - 1).getDays().equals("")
								? "NA"
								: transactionList.get(row - 1).getDays());
				ageing1.setCellValue(transactionList.get(row - 1).getAgeing1() == null
						|| transactionList.get(row - 1).getAgeing1().equals("") ? "NA"
								: transactionList.get(row - 1).getAgeing1());
				hold.setCellValue(
						transactionList.get(row - 1).getHold() == null || transactionList.get(row - 1).getHold().equals("")
								? "NA"
								: transactionList.get(row - 1).getHold());
				holdReason.setCellValue(transactionList.get(row - 1).getHoldReason() == null
						|| transactionList.get(row - 1).getHoldReason().equals("") ? "NA"
								: transactionList.get(row - 1).getHoldReason());

//			    elcSpool.setCellValue(transactionList.get(row - 1).getElcSpool() == null || transactionList.get(row - 1).getElcSpool().equals("") ? "NA" : transactionList.get(row - 1).getElcSpool());
//			    cpdSpool.setCellValue(transactionList.get(row - 1).getCpdSpool() == null || transactionList.get(row - 1).getCpdSpool().equals("") ? "NA" : transactionList.get(row - 1).getCpdSpool());
//			    eleTotStatus.setCellValue(transactionList.get(row - 1).getEleTotStatus() == null || transactionList.get(row - 1).getEleTotStatus().equals("") ? "NA" : transactionList.get(row - 1).getEleTotStatus() );
//			    bankRejection.setCellValue(transactionList.get(row - 1).getBankRejection() ==null || transactionList.get(row - 1).getBankRejection().equals("") ? "NA" : transactionList.get(row - 1).getBankRejection());
//			    unauthPrn.setCellValue(transactionList.get(row - 1).getUnauthPrn() == null || transactionList.get(row - 1).getUnauthPrn().equals("") ? "NA" : transactionList.get(row - 1).getUnauthPrn() );
//			    stopPaymentStatus.setCellValue(transactionList.get(row - 1).getStopPaymentStatus() ==null || transactionList.get(row - 1).getStopPaymentStatus().equals("") ? "NA" : transactionList.get(row - 1).getStopPaymentStatus());

				channelDescription9.setCellValue(transactionList.get(row - 1).getChannelDescription9() == null
						|| transactionList.get(row - 1).getChannelDescription9().equals("") ? "NA"
								: transactionList.get(row - 1).getChannelDescription9());

				recvdDate.setCellStyle(style1);
				callType.setCellStyle(style1);
				subtype.setCellStyle(style1);
				ownerWiseSubtypes.setCellStyle(style1);
				callCategory.setCellStyle(style1);
				regulatoryTAT.setCellStyle(style1);
				callId.setCellStyle(style1);
				policyNo.setCellStyle(style1);
//			    lppsAmt.setCellStyle(style1);
//			    prodataMIS.setCellStyle(style1);
//			    unclaimStatus.setCellStyle(style1);
//	           followUpRemarks.setCellStyle(style1);

				owner.setCellStyle(style1);
				callSource.setCellStyle(style1);
				location1.setCellStyle(style1);
				state.setCellStyle(style1);
				callDesc.setCellStyle(style1);
				custId.setCellStyle(style1);
				applicationNo.setCellStyle(style1);
				callStatus.setCellStyle(style1);
//			    expectedCloserDate.setCellStyle(style1);
				todaysDate.setCellStyle(style1);

//			    ageing.setCellStyle(style1);
//			    tatStatus.setCellStyle(style1);

				recvdBy.setCellStyle(style1);
				prodCode.setCellStyle(style1);
				pdOwnership.setCellStyle(style1);
				ownership.setCellStyle(style1);
				standardRemark.setCellStyle(style1);
				reason.setCellStyle(style1);
				dateAssign.setCellStyle(style1);
				camsRemark.setCellStyle(style1);
				finalRemark.setCellStyle(style1);
				days.setCellStyle(style1);
				ageing1.setCellStyle(style1);
				hold.setCellStyle(style1);
				holdReason.setCellStyle(style1);

//			    elcSpool.setCellStyle(style1);
//			    cpdSpool.setCellStyle(style1);
//			    eleTotStatus.setCellStyle(style1);
//			    bankRejection.setCellStyle(style1);
//			    unauthPrn.setCellStyle(style1);
//			    stopPaymentStatus.setCellStyle(style1);

				channelDescription9.setCellStyle(style1);

			}

			Date date = Calendar.getInstance().getTime();
			DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
			String today = Formatter.format(date);

			try (FileOutputStream outputStream = new FileOutputStream(

					"C://FinopsMisAutomationFormat//Output/FinopsMis" + today + ".xlsx")) {
				workbook.write(outputStream);
				String fileName = "C://FinopsMisAutomationFormat//Output/FinopsMis" + today + ".xlsx";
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

