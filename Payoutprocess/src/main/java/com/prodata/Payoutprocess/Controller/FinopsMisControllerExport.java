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
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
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
import com.prodata.Payoutprocess.model.FinOppsModel;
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
	

	int prorow = 0;
	
	DecimalFormat formatter=new DecimalFormat("#,###");
    
	SimpleDateFormat sdf=new SimpleDateFormat("MMM d,yyyy");
	
	private void firstTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
//		String dateStr=sdf.format(new Date());
		


		prorow = 0;


		
		int vol1 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days'",
				Integer.class);
		int vol2 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days'",
				Integer.class);
		int vol3 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='8-10 Days'",
				Integer.class);
		int vol4 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-7 Days'",
				Integer.class);
		int vol5 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days'",
				Integer.class);
		int vol6 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days'",
				Integer.class);

		int total1 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory'  AND ChannelDescription = 'ICICI Channel'",
						Integer.class);

		int vol8 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days'",
				Integer.class);
		int vol9 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days'",
				Integer.class);
		int vol10 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='8-10 Days'",
				Integer.class);
		int vol11 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-7 Days'",
				Integer.class);
		int vol12 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
				Integer.class);
		int vol13 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
				Integer.class);

		int total2 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory'  AND ChannelDescription = 'Other Channel'",
						Integer.class);

		int totReg15 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from tbl_FinopsMISBaseFile where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days')\r\n"
						+ "+ (select COUNT(*) from tbl_FinopsMISBaseFile where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days')",
						Integer.class);
		int totReg1115 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days')\r\n"
						+ "+ (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days')",
						Integer.class);
		int totReg710 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='8-10 Days')\r\n"
						+ "+ (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='8-10 Days')",
						Integer.class);
		int totReg56 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-7 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-7 Days')",
						Integer.class);
		int totReg24 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days')",
						Integer.class);
		int totReg01 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days')",
						Integer.class);

		int totregAll = jdbctemplate.queryForObject(
				"select (SELECT   SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
						+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory' AND ChannelDescription = 'Other Channel') AS CombinedTotalCount",
						Integer.class);

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		XSSFCell headerCell02 = rowHeader01.createCell(1);
		XSSFCell headerCell03 = rowHeader01.createCell(2);
		XSSFCell headerCell04 = rowHeader01.createCell(3);
		XSSFCell headerCell05 = rowHeader01.createCell(4);
		XSSFCell headerCell06 = rowHeader01.createCell(5);
		XSSFCell headerCell07 = rowHeader01.createCell(6);
		XSSFCell headerCell08 = rowHeader01.createCell(7);

		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell09 = rowHeader02.createCell(0);
		XSSFCell headerCellv1 = rowHeader02.createCell(1);
		XSSFCell headerCellv2 = rowHeader02.createCell(2);
		XSSFCell headerCellv3 = rowHeader02.createCell(3);
		XSSFCell headerCellv4 = rowHeader02.createCell(4);
		XSSFCell headerCellv5 = rowHeader02.createCell(5);
		XSSFCell headerCellv6 = rowHeader02.createCell(6);
		XSSFCell headerCelltot1 = rowHeader02.createCell(7);

		XSSFRow rowHeader03 = sheet1.createRow(++prorow);
		XSSFCell headerCell010 = rowHeader03.createCell(0);
		XSSFCell headerCellv8 = rowHeader03.createCell(1);
		XSSFCell headerCellv9 = rowHeader03.createCell(2);
		XSSFCell headerCellv10 = rowHeader03.createCell(3);
		XSSFCell headerCellv11 = rowHeader03.createCell(4);
		XSSFCell headerCellv12 = rowHeader03.createCell(5);
		XSSFCell headerCellv13 = rowHeader03.createCell(6);
		XSSFCell headerCelltot2 = rowHeader03.createCell(7);

		XSSFRow rowHeader04 = sheet1.createRow(++prorow);
		XSSFCell headerCell011 = rowHeader04.createCell(0);
		XSSFCell headerCellRegICOT1 = rowHeader04.createCell(1);
		XSSFCell headerCellRegICOT2 = rowHeader04.createCell(2);
		XSSFCell headerCellRegICOT3 = rowHeader04.createCell(3);
		XSSFCell headerCellRegICOT4 = rowHeader04.createCell(4);
		XSSFCell headerCellRegICOT5 = rowHeader04.createCell(5);
		XSSFCell headerCellRegICOT6 = rowHeader04.createCell(6);
		XSSFCell headerCellRegICOTall = rowHeader04.createCell(7);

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
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
		
		
		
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

		
		
	
		headerCell01.setCellValue("Regulatory");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("> 15 Days");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("11-15 Days");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("8-10 Days");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("5-7 Days");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("2-4 Days");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("0-1 Days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("ICICI Channel");
		headerCell09.setCellStyle(style31);

		//droc15 == 0 ? "" :  formatter.format(droc15)
		headerCellv1.setCellValue(formatter.format(vol1));
		headerCellv1.setCellStyle(styleRighAlign);

		headerCellv2.setCellValue(formatter.format(vol2));
		headerCellv2.setCellStyle(styleRighAlign);

		headerCellv3.setCellValue(formatter.format(vol3));
		headerCellv3.setCellStyle(styleRighAlign);

		headerCellv4.setCellValue(formatter.format(vol4));
		headerCellv4.setCellStyle(styleRighAlign);

		headerCellv5.setCellValue(formatter.format(vol5));
		headerCellv5.setCellStyle(styleRighAlign);

		headerCellv6.setCellValue(formatter.format(vol6));
		headerCellv6.setCellStyle(styleRighAlign);

		headerCelltot1.setCellValue(formatter.format(total1));
		headerCelltot1.setCellStyle(styleRighAlign);

		headerCell010.setCellValue("Other Channel");
		headerCell010.setCellStyle(style31);

		headerCellv8.setCellValue(formatter.format(vol8));
		headerCellv8.setCellStyle(styleRighAlign);

		headerCellv9.setCellValue(formatter.format(vol9));
		headerCellv9.setCellStyle(styleRighAlign);

		headerCellv10.setCellValue(formatter.format(vol10));
		headerCellv10.setCellStyle(styleRighAlign);

		headerCellv11.setCellValue(formatter.format(vol11));
		headerCellv11.setCellStyle(styleRighAlign);

		headerCellv12.setCellValue(formatter.format(vol12));
		headerCellv12.setCellStyle(styleRighAlign);

		headerCellv13.setCellValue(formatter.format(vol13));
		headerCellv13.setCellStyle(styleRighAlign);

		headerCelltot2.setCellValue(formatter.format(total2));
		headerCelltot2.setCellStyle(styleRighAlign);

		headerCell011.setCellValue("Grand Total");
		headerCell011.setCellStyle(style30);

		headerCellRegICOT1.setCellValue(formatter.format(totReg15));
		headerCellRegICOT1.setCellStyle(styleRighAligngt);

		headerCellRegICOT2.setCellValue( formatter.format(totReg1115));
		headerCellRegICOT2.setCellStyle(styleRighAligngt);

		headerCellRegICOT3.setCellValue( formatter.format(totReg710));
		headerCellRegICOT3.setCellStyle(styleRighAligngt);

		headerCellRegICOT4.setCellValue(formatter.format(totReg56));
		headerCellRegICOT4.setCellStyle(styleRighAligngt);

		headerCellRegICOT5.setCellValue(formatter.format(totReg24));
		headerCellRegICOT5.setCellStyle(styleRighAligngt);

		headerCellRegICOT6.setCellValue(formatter.format(totReg01));
		headerCellRegICOT6.setCellStyle(styleRighAligngt);

		headerCellRegICOTall.setCellValue(formatter.format(totregAll));
		headerCellRegICOTall.setCellStyle(styleRighAligngt);



	}
	  
	
	

private void secondNonRegTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
	


	++prorow;
	
	
	int vol14 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days'",
			Integer.class);
	int vol15 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days'",
			Integer.class);
	int vol16 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='8-10 Days'",
			Integer.class);
	int vol17 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-7 Days'",
			Integer.class);
	int vol18 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days'",
			Integer.class);
	int vol19 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days'",
			Integer.class);

	int total3 = jdbctemplate.queryForObject(
			"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) \r\n"
					+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory'  AND ChannelDescription = 'ICICI Channel'",
					Integer.class);

	int vol20 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days'",
			Integer.class);
	int vol21 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days'",
			Integer.class);
	int vol22 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='8-10 Days'",
			Integer.class);
	int vol23 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-7 Days'",
			Integer.class);
	int vol24 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
			Integer.class);
	int vol25 = jdbctemplate.queryForObject(
			"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
			Integer.class);

	int total4 = jdbctemplate.queryForObject(
			"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
					+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory'  AND ChannelDescription = 'Other Channel'",
					Integer.class);

	int totNonReg15 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='> 15 Days')",
					Integer.class);
	int totNonReg1115 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='11-15 Days')",
					Integer.class);
	int totNonReg710 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='8-10 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='8-10 Days')",
					Integer.class);
	int totNonReg56 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-7 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-7 Days')",
					Integer.class);
	int totNonReg24 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days')",
					Integer.class);
	int totNonReg01 = jdbctemplate.queryForObject(
			"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days')\r\n"
					+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days')",
					Integer.class);

	int totNonregAll = jdbctemplate.queryForObject(
			"select (SELECT   SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
					+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
					+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '8-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-7 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
					+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory' AND ChannelDescription = 'Other Channel')",
					Integer.class);


	XSSFRow rowHeader05 = sheet1.createRow(++prorow);
	XSSFCell headerCell012 = rowHeader05.createCell(0);
	XSSFCell headerCell013 = rowHeader05.createCell(1);
	XSSFCell headerCell014 = rowHeader05.createCell(2);
	XSSFCell headerCell015 = rowHeader05.createCell(3);
	XSSFCell headerCell016 = rowHeader05.createCell(4);
	XSSFCell headerCell017 = rowHeader05.createCell(5);
	XSSFCell headerCell018 = rowHeader05.createCell(6);
	XSSFCell headerCell019 = rowHeader05.createCell(7);

	XSSFRow rowHeader06 = sheet1.createRow(++prorow);
	XSSFCell headerCell020 = rowHeader06.createCell(0);
	XSSFCell headerCellv14 = rowHeader06.createCell(1);
	XSSFCell headerCellv15 = rowHeader06.createCell(2);
	XSSFCell headerCellv16 = rowHeader06.createCell(3);
	XSSFCell headerCellv17 = rowHeader06.createCell(4);
	XSSFCell headerCellv18 = rowHeader06.createCell(5);
	XSSFCell headerCellv19 = rowHeader06.createCell(6);
	XSSFCell headerCelltot3 = rowHeader06.createCell(7);

	XSSFRow rowHeader07 = sheet1.createRow(++prorow);
	XSSFCell headerCell021 = rowHeader07.createCell(0);
	XSSFCell headerCellv20 = rowHeader07.createCell(1);
	XSSFCell headerCellv21 = rowHeader07.createCell(2);
	XSSFCell headerCellv22 = rowHeader07.createCell(3);
	XSSFCell headerCellv23 = rowHeader07.createCell(4);
	XSSFCell headerCellv24 = rowHeader07.createCell(5);
	XSSFCell headerCellv25 = rowHeader07.createCell(6);
	XSSFCell headerCelltot4 = rowHeader07.createCell(7);

	XSSFRow rowHeader08 = sheet1.createRow(++prorow);
	XSSFCell headerCell022 = rowHeader08.createCell(0);
	XSSFCell headerCellNonRegICOT1 = rowHeader08.createCell(1);
	XSSFCell headerCellNonRegICOT2 = rowHeader08.createCell(2);
	XSSFCell headerCellNonRegICOT3 = rowHeader08.createCell(3);
	XSSFCell headerCellNonRegICOT4 = rowHeader08.createCell(4);
	XSSFCell headerCellNonRegICOT5 = rowHeader08.createCell(5);
	XSSFCell headerCellNonRegICOT6 = rowHeader08.createCell(6);
	XSSFCell headerCellNonRegICOTall = rowHeader08.createCell(7);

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

	headerCell012.setCellValue("Non-Regulatory");
	headerCell012.setCellStyle(style30);

	headerCell013.setCellValue("> 15 Days");
	headerCell013.setCellStyle(style30);

	headerCell014.setCellValue("11-15 Days");
	headerCell014.setCellStyle(style30);

	headerCell015.setCellValue("8-10 Days");
	headerCell015.setCellStyle(style30);

	headerCell016.setCellValue("5-7 Days");
	headerCell016.setCellStyle(style30);

	headerCell017.setCellValue("2-4 Days");
	headerCell017.setCellStyle(style30);

	headerCell018.setCellValue("0-1 Days");
	headerCell018.setCellStyle(style30);

	headerCell019.setCellValue("Grand Total");
	headerCell019.setCellStyle(style30);

	headerCell020.setCellValue("ICICI Channel");
	headerCell020.setCellStyle(style31);

	headerCellv14.setCellValue(formatter.format(vol14));
	headerCellv14.setCellStyle(styleRighAlign);

	headerCellv15.setCellValue(formatter.format(vol15));
	headerCellv15.setCellStyle(styleRighAlign);

	headerCellv16.setCellValue( formatter.format(vol16));
	headerCellv16.setCellStyle(styleRighAlign);

	headerCellv17.setCellValue(formatter.format(vol17));
	headerCellv17.setCellStyle(styleRighAlign);

	headerCellv18.setCellValue(formatter.format(vol18));
	headerCellv18.setCellStyle(styleRighAlign);

	headerCellv19.setCellValue(formatter.format(vol19));
	headerCellv19.setCellStyle(styleRighAlign);

	headerCelltot3.setCellValue( formatter.format(total3));
	headerCelltot3.setCellStyle(styleRighAlign);

	headerCell021.setCellValue("Other Channel");
	headerCell021.setCellStyle(style31);

	headerCellv20.setCellValue(formatter.format(vol20));
	headerCellv20.setCellStyle(styleRighAlign);

	headerCellv21.setCellValue(formatter.format(vol21));
	headerCellv21.setCellStyle(styleRighAlign);

	headerCellv22.setCellValue(formatter.format(vol22));
	headerCellv22.setCellStyle(styleRighAlign);

	headerCellv23.setCellValue(formatter.format(vol23));
	headerCellv23.setCellStyle(styleRighAlign);

	headerCellv24.setCellValue(formatter.format(vol24));
	headerCellv24.setCellStyle(styleRighAlign);

	headerCellv25.setCellValue(formatter.format(vol25));
	headerCellv25.setCellStyle(styleRighAlign);

	headerCelltot4.setCellValue(formatter.format(total4));
	headerCelltot4.setCellStyle(styleRighAlign);

	headerCell022.setCellValue("Grand Total");
	headerCell022.setCellStyle(style30);

	headerCellNonRegICOT1.setCellValue(formatter.format(totNonReg15));
	headerCellNonRegICOT1.setCellStyle(styleRighAligngt);

	headerCellNonRegICOT2.setCellValue(formatter.format(totNonReg1115));
	headerCellNonRegICOT2.setCellStyle(styleRighAligngt);

	headerCellNonRegICOT3.setCellValue(formatter.format(totNonReg710));
	headerCellNonRegICOT3.setCellStyle(styleRighAligngt);

	headerCellNonRegICOT4.setCellValue(formatter.format(totNonReg56));
	headerCellNonRegICOT4.setCellStyle(styleRighAligngt);

	headerCellNonRegICOT5.setCellValue(formatter.format(totNonReg24));
	headerCellNonRegICOT5.setCellStyle(styleRighAligngt);

	headerCellNonRegICOT6.setCellValue(formatter.format(totNonReg01));
	headerCellNonRegICOT6.setCellStyle(styleRighAligngt);

	headerCellNonRegICOTall.setCellValue(formatter.format(totNonregAll));
	headerCellNonRegICOTall.setCellStyle(styleRighAligngt);


	
	
}


	private void thirdRegSubyTypeTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
		
		String dateStr=sdf.format(new Date());

		



		++prorow;
		List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");

		List<FinopsPayoutMisModel> RegIciList = finopsMISRepoImpl.MisPivotIcIp("Regulatory");

		List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");

		List<FinopsPayoutMisModel> RegOthList = finopsMISRepoImpl.MisPivotRegOth("Regulatory");

		XSSFRow rowHeader09 = sheet1.createRow(++prorow);
		XSSFCell headerCell023 = rowHeader09.createCell(0);

		XSSFRow rowHeader10 = sheet1.createRow(++prorow);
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
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(false);
		font31.setFontHeightInPoints((short) 11);

		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(false);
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
		
		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);
		
		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
		styleRighAlignICOTH.setFont(font32);
		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);
		
		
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


		headerCell023.setCellValue("TAT Wise Sub Types Open Call as of "+dateStr);
		headerCell023.setCellStyle(style30);

		headerCell024.setCellValue("Regulatory - SubType's ");
		headerCell024.setCellStyle(style30);

		headerCell025.setCellValue("Payout SPOC");
		headerCell025.setCellStyle(style30);

		headerCell026.setCellValue("> 15 Days");
		headerCell026.setCellStyle(style30);

		headerCell027.setCellValue("11-15 Days");
		headerCell027.setCellStyle(style30);

		headerCell028.setCellValue("8-10 Days");
		headerCell028.setCellStyle(style30);

		headerCell029.setCellValue("5-7 Days");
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
		++prorow;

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

//			//System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//			//System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				drpic15 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				drpic11 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
				drpicp7 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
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

			headerCellRegPenic2.setCellValue(drpic15 == 0 ? "" :formatter.format(drpic15));
			headerCellRegPenic2.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic3.setCellValue(drpic11 == 0 ? "" : formatter.format(drpic11));
			headerCellRegPenic3.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic4.setCellValue(drpicp7 == 0 ? "" : formatter.format(drpicp7));
			headerCellRegPenic4.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic5.setCellValue(drpicp5 == 0 ? "" :  formatter.format(drpicp5));
			headerCellRegPenic5.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic6.setCellValue(drpic2 == 0 ? "" :formatter.format(drpic2));
			headerCellRegPenic6.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic7.setCellValue(drpic == 0 ? "" : formatter.format(drpic));
			headerCellRegPenic7.setCellStyle(styleRighAlignICOTH);

			headerCellRegPenic8.setCellValue(formatter.format(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic));
			headerCellRegPenic8.setCellStyle(styleRighAlignICOTH);
		}

//		++prorow;

		int dri15 = 0, dri11 = 0, dri7 = 0, dri5 = 0, dri2 = 0, dri = 0;
		String remark1 = "";
		String payoutSpoc = "";
		
		List<FinOppsModel> regIciciList = new ArrayList<>();

		for (int indx = 0; indx < RegIciList.size(); indx++) {

			if (!remark1.equalsIgnoreCase(RegIciList.get(indx).getOwnerWiseSubtypes())
					|| payoutSpoc != null && !payoutSpoc.equalsIgnoreCase(RegIciList.get(indx).getPayoutSpoc())) {
	        if ((payoutSpoc == null)|| (remark1 != null && payoutSpoc != null && !remark1.equals("") && !payoutSpoc.equals(""))) {

	        	FinOppsModel regModel = new FinOppsModel(remark1, payoutSpoc, 
	        			String.valueOf(dri15), 
	        			String.valueOf(dri11), 
	        			String.valueOf(dri7), 
	        			String.valueOf(dri5), 
	        			String.valueOf(dri2),
	        			String.valueOf(dri),
	        			String.valueOf(dri15 + dri11 + dri7 + dri5 + dri2 + dri));
	        	regIciciList.add(regModel);
	        		}

//				//System.out.println(" remark " + RegIciList.get(indx).getOwnerWiseSubtypes());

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
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dri7 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dri5 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dri2 += RegIciList.get(indx).getCount();
			} else if (RegIciList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dri += RegIciList.get(indx).getCount();
			}
		}

		FinOppsModel regModel = new FinOppsModel(remark1, payoutSpoc,
		        String.valueOf(dri15),
		        String.valueOf(dri11),
		        String.valueOf(dri7),
		        String.valueOf(dri5),
		        String.valueOf(dri2),
		        String.valueOf(dri),
		        String.valueOf(dri15 + dri11 + dri7 + dri5 + dri2 + dri));
		regIciciList.add(regModel);
		
		Collections.sort(regIciciList, new Comparator<FinOppsModel>() {
		    @Override
		    public int compare(FinOppsModel a1, FinOppsModel a2) {
		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
		    }
		});
		
		
		
		
		for(FinOppsModel model : regIciciList) {
			
			XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
			XSSFCell headerCellpro = rowHeaderpv.createCell(0);
			XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
			XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
			XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
			XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
			XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
			XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
			XSSFCell headerCellpro8 = rowHeaderpv.createCell(8);

			headerCellpro.setCellValue(model.getRegChannelSubType());
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(model.getSpocName());
			headerCellpro1.setCellStyle(style31);

			headerCellpro2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
			headerCellpro2.setCellStyle(styleRighAlign);

			headerCellpro3.setCellValue(model.getD11_15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
			headerCellpro3.setCellStyle(styleRighAlign);

			headerCellpro4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
			headerCellpro4.setCellStyle(styleRighAlign);

			headerCellpro5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
			headerCellpro5.setCellStyle(styleRighAlign);

			headerCellpro6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
			headerCellpro6.setCellStyle(styleRighAlign);

			headerCellpro7.setCellValue(model.getD0_1().equals("0") ? "": formatter.format(Integer.parseInt(model.getD0_1())));
			headerCellpro7.setCellStyle(styleRighAlign);

			headerCellpro8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
			headerCellpro8.setCellStyle(styleRighAlign);

		}
		


	//Regulatory Other channel count

		int droc15 = 0, droc11 = 0, droc7 = 0, droc5 = 0, droc2 = 0, droc1 = 0;
		String heading = "Other Channel";
		String rocPayoutsub = "";

		++prorow;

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



//	 //System.out.println("Ageing value: " + RegOthCount.get(indx).getCount());


			if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				droc15 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				droc11 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				droc7 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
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

			headerCellroc1.setCellValue(droc15 == 0 ? "" :  formatter.format(droc15));
			headerCellroc1.setCellStyle(styleRighAlignICOTH);

			headerCellroc2.setCellValue(droc11 == 0 ? "" : formatter.format(droc11));
			headerCellroc2.setCellStyle(styleRighAlignICOTH);

			headerCellroc3.setCellValue(droc7 == 0 ? "" :  formatter.format(droc7));
			headerCellroc3.setCellStyle(styleRighAlignICOTH);

			headerCellroc4.setCellValue(droc5 == 0 ? "" :  formatter.format(droc5));
			headerCellroc4.setCellStyle(styleRighAlignICOTH);

			headerCellroc5.setCellValue(droc2 == 0 ? "" :  formatter.format(droc2));
			headerCellroc5.setCellStyle(styleRighAlignICOTH);

			headerCellroc6.setCellValue(droc1 == 0 ? "" :  formatter.format(droc1));
			headerCellroc6.setCellStyle(styleRighAlignICOTH);

			headerCellroc7.setCellValue(formatter.format(droc15 + droc11 + droc7 + droc5 + droc2 + droc1));
			headerCellroc7.setCellStyle(styleRighAlignICOTH);

		}
	//Regulatory Other channel subtype
//		++prorow;
		int dro15 = 0, dro11 = 0, dro7 = 0, dro5 = 0, dro2 = 0, dro = 0;
		String remarkro = "";
		String payoutSpocRo = "";

		List<FinOppsModel> regOthList = new ArrayList<>();
		
		for (int indx = 0; indx < RegOthList.size(); indx++) {

			if (!remarkro.equalsIgnoreCase(RegOthList.get(indx).getOwnerWiseSubtypes())
					|| payoutSpocRo != null && !payoutSpocRo.equalsIgnoreCase(RegOthList.get(indx).getPayoutSpoc())) {

				if ((payoutSpocRo == null) || (remarkro != null && payoutSpocRo != null && !remarkro.equals("")
						&& !payoutSpocRo.equals(""))) {

					FinOppsModel ModelRegSub = new FinOppsModel(remarkro, payoutSpocRo, 
		        			String.valueOf(dro15), 
		        			String.valueOf(dro11), 
		        			String.valueOf(dro7), 
		        			String.valueOf(dro5), 
		        			String.valueOf(dro2),
		        			String.valueOf(dro),
		        			String.valueOf(dro15 + dro11 + dro7 + dro5 + dro2 + dro));
					regOthList.add(ModelRegSub);
							
				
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
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dro7 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dro5 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dro2 += RegOthList.get(indx).getCount();
			} else if (RegOthList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dro += RegOthList.get(indx).getCount();
			}
		}
		
		

		FinOppsModel ModelRegSub = new FinOppsModel(remarkro, payoutSpocRo, 
				String.valueOf(dro15), 
				String.valueOf(dro11), 
				String.valueOf(dro7), 
				String.valueOf(dro5), 
				String.valueOf(dro2),
				String.valueOf(dro),
				String.valueOf(dro15 + dro11 + dro7 + dro5 + dro2 + dro));
		regOthList.add(ModelRegSub);
				
		
		Collections.sort(regOthList, new Comparator<FinOppsModel>() {
		    @Override
		    public int compare(FinOppsModel a1, FinOppsModel a2) {
		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
		    }
		});
		

		for(FinOppsModel model : regOthList) {
		
			XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
			XSSFCell headerCellpro = rowHeaderpd.createCell(0);
			XSSFCell headerCellpro1 = rowHeaderpd.createCell(1);
			XSSFCell headerCellpro2 = rowHeaderpd.createCell(2);
			XSSFCell headerCellpro3 = rowHeaderpd.createCell(3);
			XSSFCell headerCellpro4 = rowHeaderpd.createCell(4);
			XSSFCell headerCellpro5 = rowHeaderpd.createCell(5);
			XSSFCell headerCellpro6 = rowHeaderpd.createCell(6);
			XSSFCell headerCellpro7 = rowHeaderpd.createCell(7);
			XSSFCell headerCellpro8 = rowHeaderpd.createCell(8);

			headerCellpro.setCellValue(model.getRegChannelSubType());
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(model.getSpocName());
			headerCellpro1.setCellStyle(style31);


			headerCellpro2.setCellValue(model.getD15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD15())));
			headerCellpro2.setCellStyle(styleRighAlign);

			headerCellpro3.setCellValue(model.getD11_15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
			headerCellpro3.setCellStyle(styleRighAlign);

			headerCellpro4.setCellValue(model.getD7_10().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD7_10())));
			headerCellpro4.setCellStyle(styleRighAlign);

			headerCellpro5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
			headerCellpro5.setCellStyle(styleRighAlign);

			headerCellpro6.setCellValue(model.getD2_4().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD2_4())));
			headerCellpro6.setCellStyle(styleRighAlign);

			headerCellpro7.setCellValue(model.getD0_1().equals("0") ? "":formatter.format(Integer.parseInt(model.getD0_1())));
			headerCellpro7.setCellStyle(styleRighAlign);

			headerCellpro8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
			headerCellpro8.setCellStyle(styleRighAlign);

		}

	////Grand Total
		
		++prorow;

		XSSFRow grandTotalRow = sheet1.createRow(prorow);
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

		grandTotalCell2.setCellValue(formatter.format(drpic15+ droc15));
		grandTotalCell2.setCellStyle(styleRighAligngt);

		grandTotalCell3.setCellValue(formatter.format(drpic11 + droc11));
		grandTotalCell3.setCellStyle(styleRighAligngt);

		grandTotalCell4.setCellValue(formatter.format(drpicp7 + droc7));
		grandTotalCell4.setCellStyle(styleRighAligngt);

		grandTotalCell5.setCellValue(formatter.format(drpicp5 + droc5));
		grandTotalCell5.setCellStyle(styleRighAligngt);

		grandTotalCell6.setCellValue(formatter.format(drpic2 + droc2));
		grandTotalCell6.setCellStyle(styleRighAligngt);

		grandTotalCell7.setCellValue(formatter.format(drpic + droc1));
		grandTotalCell7.setCellStyle(styleRighAligngt);

		grandTotalCell8.setCellValue(formatter.format((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
				+ (droc15 + droc11 + droc7 + droc5 + droc2 + droc1)));
		grandTotalCell8.setCellStyle(styleRighAligngt);


	}

      private void fourthRegSubyTypeTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
    	  
  		String dateStr=sdf.format(new Date());

    	  


  		++prorow;

  		List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");

  		List<FinopsPayoutMisModel> NonRegIciList = finopsMISRepoImpl.MisPivotNonRegIc("Non Regulatory");

  		List<FinopsPayoutMisModel> NonRegOthCount = finopsMISRepoImpl.MisPivotNonRegOthCount("Non Regulatory");

  		List<FinopsPayoutMisModel> NonRegOthList = finopsMISRepoImpl.MisPivotNonRegOthList("Non Regulatory");

  		XSSFRow TATSubtypeRow = sheet1.createRow(++prorow);
  		XSSFCell TatCell = TATSubtypeRow.createCell(0);

  		XSSFRow PayoutRow = sheet1.createRow(++prorow);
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
  		font30.setFontName("Mulish SemiBold");
  		font30.setFontHeightInPoints((short) 11);
  		font30.setBold(false);

  		XSSFFont font31 = workbook.createFont();
  		font31.setFontName("Mulish SemiBold");
  		font31.setColor(IndexedColors.WHITE.getIndex());
  		font31.setBold(false);
  		font31.setFontHeightInPoints((short) 11);


  		XSSFFont font32 = workbook.createFont();
  		font32.setFontName("Mulish SemiBold");
  		font32.setColor(IndexedColors.BLACK.getIndex());
  		font32.setBold(false);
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
//  			sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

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
//  			sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
  		
  		
  		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
  		styleRighAlign.setFont(font30);
  		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
  		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
  		styleRighAlign.setBorderTop(BorderStyle.THIN);
  		styleRighAlign.setBorderBottom(BorderStyle.THIN);
  		styleRighAlign.setBorderRight(BorderStyle.THIN);
  		styleRighAlign.setBorderLeft(BorderStyle.THIN);
  		
  		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
  		styleRighAlignICOTH.setFont(font32);
  		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
  		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
  		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
  		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
  		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
  		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
  		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
  		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);
  		
  		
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
  		

  		TatCell.setCellValue("'TAT Wise Sub Types Open Call as of "+dateStr);
  		TatCell.setCellStyle(style30);

  		TatCell1.setCellValue("Non - Regulatory - SubType's");
  		TatCell1.setCellStyle(style30);

  		TatCell2.setCellValue("Payout SPOC");
  		TatCell2.setCellStyle(style30);

  		TatCell3.setCellValue("> 15 Days");
  		TatCell3.setCellStyle(style30);

  		TatCell4.setCellValue("11-15 Days");
  		TatCell4.setCellStyle(style30);

  		TatCell5.setCellValue("8-10 Days");
  		TatCell5.setCellStyle(style30);

  		TatCell6.setCellValue("5-7 Days");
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

  		++prorow;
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

//  				 //System.out.println("Ageing value: " + NonRegIciCount.get(indx).getAgeing());
  			//
//  				 //System.out.println("7 days  "+dnri7);

  			if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
  				dnric15 += NonRegIciCount.get(indx).getCount();

  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
  				dnri11 += NonRegIciCount.get(indx).getCount();

  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
  				dnri7 += NonRegIciCount.get(indx).getCount(); // count is not print

  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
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

  			headerCellnri1.setCellValue(dnric15 == 0 ? "" : formatter.format(dnric15));
  			headerCellnri1.setCellStyle(styleRighAlignICOTH);

  			headerCellnri2.setCellValue(dnri11 == 0 ? "" : formatter.format(dnri11));
  			headerCellnri2.setCellStyle(styleRighAlignICOTH);

  			headerCellnri3.setCellValue(dnri7 == 0 ? "" : formatter.format(dnri7));
  			headerCellnri3.setCellStyle(styleRighAlignICOTH);

  			headerCellnri4.setCellValue(dnri5 == 0 ? "" : formatter.format(dnri5));
  			headerCellnri4.setCellStyle(styleRighAlignICOTH);

  			headerCellnri5.setCellValue(dnri2 == 0 ? "" : formatter.format(dnri2));
  			headerCellnri5.setCellStyle(styleRighAlignICOTH);

  			headerCellnri6.setCellValue(dnri1 == 0 ? "" : formatter.format(dnri1));
  			headerCellnri6.setCellStyle(styleRighAlignICOTH);

  			headerCellnri7.setCellValue(formatter.format(dnric15 + dnri11 + dnri7 + dnri5 + dnri2 + dnri1));
  			headerCellnri7.setCellStyle(styleRighAlignICOTH);

  		}


  		// Non Regulatory ICICI Subtype

  		int dnris15 = 0, dnris11 = 0, dnris7 = 0, dnris5 = 0, dnris2 = 0, dnris = 0;
  		String Subnri = "";
  		String nripayoutSpoc = "";
  		
  		List<FinOppsModel> nonregIciciList = new ArrayList<>();


  		for (int indx = 0; indx < NonRegIciList.size(); indx++) {

  			if (!Subnri.equalsIgnoreCase(NonRegIciList.get(indx).getOwnerWiseSubtypes()) || nripayoutSpoc != null
  					&& !nripayoutSpoc.equalsIgnoreCase(NonRegIciList.get(indx).getPayoutSpoc())) {
  				if ((nripayoutSpoc == null) || (Subnri != null && nripayoutSpoc != null && !Subnri.equals("")
  						&& !nripayoutSpoc.equals(""))) {

  					FinOppsModel regModelNon = new FinOppsModel(Subnri, nripayoutSpoc, 
  		        			String.valueOf(dnris15), 
  		        			String.valueOf(dnris11), 
  		        			String.valueOf(dnris7), 
  		        			String.valueOf(dnris5), 
  		        			String.valueOf(dnris2),
  		        			String.valueOf(dnris),
  		        			String.valueOf(dnris15 + dnris11 + dnris7 + dnris5 + dnris2 + dnris));
  					nonregIciciList.add(regModelNon);
  					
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
  			} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
  				dnris7 += NonRegIciList.get(indx).getCount();
  			} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
  				dnris5 += NonRegIciList.get(indx).getCount();
  			} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
  				dnris2 += NonRegIciList.get(indx).getCount();
  			} else if (NonRegIciList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
  				dnris += NonRegIciList.get(indx).getCount();
  			}
  		}
  		
  		FinOppsModel regModelNon = new FinOppsModel(Subnri, nripayoutSpoc, 
      			String.valueOf(dnris15), 
      			String.valueOf(dnris11), 
      			String.valueOf(dnris7), 
      			String.valueOf(dnris5), 
      			String.valueOf(dnris2),
      			String.valueOf(dnris),
      			String.valueOf(dnris15 + dnris11 + dnris7 + dnris5 + dnris2 + dnris));
  		nonregIciciList.add(regModelNon);
  		
  		Collections.sort(nonregIciciList, new Comparator<FinOppsModel>() {
  		    @Override
  		    public int compare(FinOppsModel a1, FinOppsModel a2) {
  		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
  		    }
  		});


  		for(FinOppsModel model : nonregIciciList) {
  	
  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
  			XSSFCell headerCellnris = rowHeadernri.createCell(0);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(5);
  			XSSFCell headerCellnris6 = rowHeadernri.createCell(6);
  			XSSFCell headerCellnris7 = rowHeadernri.createCell(7);
  			XSSFCell headerCellnris8 = rowHeadernri.createCell(8);

  			headerCellnris.setCellValue(model.getRegChannelSubType());
  			headerCellnris.setCellStyle(style31);

  			headerCellnris1.setCellValue(model.getSpocName());
  			headerCellnris1.setCellStyle(style31);

  			headerCellnris2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
  			headerCellnris4.setCellStyle(styleRighAlign);

  			headerCellnris5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
  			headerCellnris5.setCellStyle(styleRighAlign);

  			headerCellnris6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
  			headerCellnris6.setCellStyle(styleRighAlign);

  			headerCellnris7.setCellValue(model.getD0_1().equals("0") ? "":formatter.format(Integer.parseInt(model.getD0_1())));
  			headerCellnris7.setCellStyle(styleRighAlign);

  			headerCellnris8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris8.setCellStyle(styleRighAlign);

  		}

  		// Non Regulatory Other channel count

  		int dnroc15 = 0, dnroc11 = 0, dnroc7 = 0, dnroc5 = 0, dnroc2 = 0, dnroc1 = 0;
  		String nrheading = "Other Channel";
  		String nrocPayout = "";

  		++prorow;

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

  			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
  				dnroc7 += NonRegOthCount.get(indx).getCount();

  			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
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

  			headerCellnroc1.setCellValue(dnroc15 == 0 ? "" :  formatter.format(dnroc15));
  			headerCellnroc1.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc2.setCellValue(dnroc11 == 0 ? "" :  formatter.format(dnroc11));
  			headerCellnroc2.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc3.setCellValue(dnroc7 == 0 ? "" :  formatter.format(dnroc7));
  			headerCellnroc3.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc4.setCellValue(dnroc5 == 0 ? "" : formatter.format(dnroc5));
  			headerCellnroc4.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc5.setCellValue(dnroc2 == 0 ? "" :  formatter.format(dnroc2));
  			headerCellnroc5.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc6.setCellValue(dnroc1 == 0 ? "" : formatter.format(dnroc1));
  			headerCellnroc6.setCellStyle(styleRighAlignICOTH);

  			headerCellnroc7.setCellValue(formatter.format(dnroc15 + dnroc11 + dnroc7 + dnroc5 + dnroc2 + dnroc1));
  			headerCellnroc7.setCellStyle(styleRighAlignICOTH);

  		}


  		// Non Regulatory Other channel Subtype

  		int dnros15 = 0, dnros11 = 0, dnros7 = 0, dnros5 = 0, dnros2 = 0, dnros = 0;
  		String remarknros = "";
  		String payoutSpocNros = "";

  		List<FinOppsModel> nonregOthList = new ArrayList<>();
  		
  		for (int indx = 0; indx < NonRegOthList.size(); indx++) {

  			if (!remarknros.equalsIgnoreCase(NonRegOthList.get(indx).getOwnerWiseSubtypes()) || payoutSpocNros != null
  					&& !payoutSpocNros.equalsIgnoreCase(NonRegOthList.get(indx).getPayoutSpoc())) {
  				if ((payoutSpocNros == null) || (remarknros != null && payoutSpocNros != null && !remarknros.equals("")
  						&& !payoutSpocNros.equals(""))) {

  					FinOppsModel nonregModelOthSub = new FinOppsModel(remarknros, payoutSpocNros, 
  		        			String.valueOf(dnros15), 
  		        			String.valueOf(dnros11), 
  		        			String.valueOf(dnros7), 
  		        			String.valueOf(dnros5), 
  		        			String.valueOf(dnros2),
  		        			String.valueOf(dnros),
  		        			String.valueOf(dnros15 + dnros11 + dnros7 + dnros5 + dnros2 + dnros));
  					nonregOthList.add(nonregModelOthSub);
  							
  					
  				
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
  			} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
  				dnros7 += NonRegOthList.get(indx).getCount();
  			} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
  				dnros5 += NonRegOthList.get(indx).getCount();
  			} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
  				dnros2 += NonRegOthList.get(indx).getCount();
  			} else if (NonRegOthList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
  				dnros += NonRegOthList.get(indx).getCount();
  			}
  		}
  		
  		FinOppsModel nonregModelOthSub = new FinOppsModel(remarknros, payoutSpocNros, 
      			String.valueOf(dnros15), 
      			String.valueOf(dnros11), 
      			String.valueOf(dnros7), 
      			String.valueOf(dnros5), 
      			String.valueOf(dnros2),
      			String.valueOf(dnros),
      			String.valueOf(dnros15 + dnros11 + dnros7 + dnros5 + dnros2 + dnros));
  		nonregOthList.add(nonregModelOthSub);
  				

  		Collections.sort(nonregOthList, new Comparator<FinOppsModel>() {
  		    @Override
  		    public int compare(FinOppsModel a1, FinOppsModel a2) {
  		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
  		    }
  		});
  		
  		for(FinOppsModel model : nonregOthList) {

  			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
  			XSSFCell headerCellnros = rowHeadernros.createCell(0);
  			XSSFCell headerCellnros1 = rowHeadernros.createCell(1);
  			XSSFCell headerCellnros2 = rowHeadernros.createCell(2);
  			XSSFCell headerCellnros3 = rowHeadernros.createCell(3);
  			XSSFCell headerCellnros4 = rowHeadernros.createCell(4);
  			XSSFCell headerCellnros5 = rowHeadernros.createCell(5);
  			XSSFCell headerCellnros6 = rowHeadernros.createCell(6);
  			XSSFCell headerCellnros7 = rowHeadernros.createCell(7);
  			XSSFCell headerCellnros8 = rowHeadernros.createCell(8);

  			headerCellnros.setCellValue(model.getRegChannelSubType());
  			headerCellnros.setCellStyle(style31);

  			headerCellnros1.setCellValue(model.getSpocName());
  			headerCellnros1.setCellStyle(style31);

  			headerCellnros2.setCellValue(model.getD15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD15())));
  			headerCellnros2.setCellStyle(styleRighAlign);

  			headerCellnros3.setCellValue(model.getD11_15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
  			headerCellnros3.setCellStyle(styleRighAlign);

  			headerCellnros4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
  			headerCellnros4.setCellStyle(styleRighAlign);

  			headerCellnros5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
  			headerCellnros5.setCellStyle(styleRighAlign);

  			headerCellnros6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
  			headerCellnros6.setCellStyle(styleRighAlign);

  			headerCellnros7.setCellValue(model.getD0_1().equals("0") ? "":formatter.format(Integer.parseInt(model.getD0_1())));
  			headerCellnros7.setCellStyle(styleRighAlign);

  			headerCellnros8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnros8.setCellStyle(styleRighAlign);

  		}

  		// Grand total Non regulatory
  		++prorow;
  		
  		XSSFRow grandTotalRowNR = sheet1.createRow(prorow);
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

  		grandTotalCellNR2.setCellValue(formatter.format(dnric15 + dnroc15));
  		grandTotalCellNR2.setCellStyle(styleRighAligngt);

  		grandTotalCellNR3.setCellValue(formatter.format(dnri11 + dnroc11));
  		grandTotalCellNR3.setCellStyle(styleRighAligngt);

  		grandTotalCellNR4.setCellValue(formatter.format(dnri7 + dnroc7));
  		grandTotalCellNR4.setCellStyle(styleRighAligngt);

  		grandTotalCellNR5.setCellValue(formatter.format(dnri5 + dnroc5));
  		grandTotalCellNR5.setCellStyle(styleRighAligngt);

  		grandTotalCellNR6.setCellValue(formatter.format(dnri2 + dnroc2));
  		grandTotalCellNR6.setCellStyle(styleRighAligngt);

  		grandTotalCellNR7.setCellValue(formatter.format(dnri1 + dnroc1));
  		grandTotalCellNR7.setCellStyle(styleRighAligngt);

  		grandTotalCellNR8.setCellValue(formatter.format((dnric15 + dnri11 + dnri7 + dnri5 + dnri2 + dnri1)
  				+ (dnroc15 + dnroc11 + dnroc7 + dnroc5 + dnroc2 + dnroc1)));
  		grandTotalCellNR8.setCellStyle(styleRighAligngt);

  	
      }
      

  	private void fifthhRegPenRemSubyTypeTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
  		
  		String dateStr=sdf.format(new Date());

  		


		++prorow;

		List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemPDMuCount = finopsMISRepoImpl.MisRegPenRemIcPDMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemPDMuList = finopsMISRepoImpl.MisPivotRegPenRemIcList("Regulatory");


		List<FinopsPayoutMisModel> RegPenRemIcPDCHCount = finopsMISRepoImpl.MisRegPenRemIcPDCHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcPDChList = finopsMISRepoImpl.MisPivotRegPenRemIcPDCHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAMUCount = finopsMISRepoImpl.MisRegPenRemIcCAMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAMUList = finopsMISRepoImpl.MisPivotRegPenRemIcCAMUList("Regulatory");

		
		List<FinopsPayoutMisModel> RegPenRemIcCACHCount = finopsMISRepoImpl.MisRegPenRemIcCACHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAChList = finopsMISRepoImpl.MisPivotRegPenRemIcCACHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcDGCLCount = finopsMISRepoImpl.MisRegPenRemIcDGCLCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcDGCLList = finopsMISRepoImpl.MisPivotRegPenRemIcDGCLList("Regulatory");

		
		List<FinopsPayoutMisModel> RegPenRemIcIPRUCount = finopsMISRepoImpl.MisRegPenRemIcIPRUCount("Regulatory");

		List<FinopsPayoutMisModel> remarkRegRemIcipruList = finopsMISRepoImpl.MisPivotRegPenRemIcIPRUList("Regulatory");
		
		List<FinopsPayoutMisModel> RegPenRemIcDaCount = finopsMISRepoImpl.MisRegPenRemIcDaCount("Regulatory");

		List<FinopsPayoutMisModel> RegRemIcDaList = finopsMISRepoImpl.MisPivotRegPenRemIcDaList("Regulatory");


		// Other channel

		List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDMuCount = finopsMISRepoImpl.MisRegPenRemOthPDMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDMuList = finopsMISRepoImpl.MisPivotRegPenRemOthPDMUList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDCHCount = finopsMISRepoImpl.MisRegPenRemOthPDCHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDChList = finopsMISRepoImpl.MisPivotRegPenRemOthPDCHList("Regulatory");

        List<FinopsPayoutMisModel> RegPenRemOthCAMUCount = finopsMISRepoImpl.MisRegPenRemOthCAMUCount("Regulatory");
		
		List<FinopsPayoutMisModel> RegPenRemOthCAMUList = finopsMISRepoImpl.MisPivotRegPenRemOthCAMUList("Regulatory");
		
		
		List<FinopsPayoutMisModel> RegPenRemOthCACHCount = finopsMISRepoImpl.MisRegPenRemOthCACHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthCAChList = finopsMISRepoImpl.MisPivotRegPenRemOthCACHList("Regulatory");

		
		List<FinopsPayoutMisModel> RegPenRemOthDGCLCount = finopsMISRepoImpl.MisRegPenRemOthDGCLCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthDGCLList = finopsMISRepoImpl.MisPivotRegPenRemOthDGCLList("Regulatory");


		List<FinopsPayoutMisModel> RegPenRemOthIPRUCount = finopsMISRepoImpl.MisRegPenRemOthIPRUCount("Regulatory");

		List<FinopsPayoutMisModel> remarkRegPenOthipruList = finopsMISRepoImpl.MisPivotRegPenRemOthIPRUList("Regulatory");
		
		

		List<FinopsPayoutMisModel> RegPenRemOthDaCount = finopsMISRepoImpl.MisRegPenRemOthDaCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenOthDaList = finopsMISRepoImpl.MisPivotRegPenRemOthDaList("Regulatory");

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(false);
		font31.setFontHeightInPoints((short) 11);

		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(false);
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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
		styleRighAlignICOTH.setFont(font32);
		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);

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

		XSSFRow TATOpenCallsRow = sheet1.createRow(++prorow);
		XSSFCell TatOpenCell = TATOpenCallsRow.createCell(0);

		TatOpenCell.setCellValue("'TAT Wise Sub Types Open Call Remark's as of "+dateStr);
		TatOpenCell.setCellStyle(style30);

		XSSFRow PayoutPendingRow = sheet1.createRow(++prorow); // 85
		XSSFCell TatOpenRegCell1 = PayoutPendingRow.createCell(0);
		XSSFCell TatOpenRegCell2 = PayoutPendingRow.createCell(1);
		XSSFCell TatOpenRegCell3 = PayoutPendingRow.createCell(2);
		XSSFCell TatOpenRegCell4 = PayoutPendingRow.createCell(3);
		XSSFCell TatOpenRegCell5 = PayoutPendingRow.createCell(4);
		XSSFCell TatOpenRegCell6 = PayoutPendingRow.createCell(5);
		XSSFCell TatOpenRegCell7 = PayoutPendingRow.createCell(6);
		XSSFCell TatOpenRegCell8 = PayoutPendingRow.createCell(7);

		TatOpenRegCell1.setCellValue("Regulatory - Pending Remark's");
		TatOpenRegCell1.setCellStyle(style30);

		TatOpenRegCell2.setCellValue("> 15 Days");
		TatOpenRegCell2.setCellStyle(style30);

		TatOpenRegCell3.setCellValue("11-15 Days");
		TatOpenRegCell3.setCellStyle(style30);

		TatOpenRegCell4.setCellValue("8-10 Days");
		TatOpenRegCell4.setCellStyle(style30);

		TatOpenRegCell5.setCellValue("5-7 Days");
		TatOpenRegCell5.setCellStyle(style30);

		TatOpenRegCell6.setCellValue("2-4 Days");
		TatOpenRegCell6.setCellStyle(style30);

		TatOpenRegCell7.setCellValue("0-1 Days");
		TatOpenRegCell7.setCellStyle(style30);

		TatOpenRegCell8.setCellValue("Grand Total");
		TatOpenRegCell8.setCellStyle(style30);

		// Regulatory - Pending Remark's (ICICI Channel)

		int drpic15 = 0, drpic11 = 0, drpicp7 = 0, drpicp5 = 0, drpic2 = 0, drpic = 0;
		String remarkrpic1 = "ICICI Channel";

//	++prorow;

		for (int indx = 0; indx < RegIcicount.size(); indx++) {

//   		 //System.out.println("Ageing value: Icic" + RegIcicount.get(indx).getCount());

			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				drpic15 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				drpic11 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				drpicp7 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				drpicp5 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				drpic2 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				drpic += RegIcicount.get(indx).getCount();
			}

		}
		XSSFRow rowHeaderpdic = sheet1.createRow(++prorow);
		XSSFCell headerCellRegPenic = rowHeaderpdic.createCell(0);
		XSSFCell headerCellRegPenic1 = rowHeaderpdic.createCell(1);
		XSSFCell headerCellRegPenic2 = rowHeaderpdic.createCell(2);
		XSSFCell headerCellRegPenic3 = rowHeaderpdic.createCell(3);
		XSSFCell headerCellRegPenic4 = rowHeaderpdic.createCell(4);
		XSSFCell headerCellRegPenic5 = rowHeaderpdic.createCell(5);
		XSSFCell headerCellRegPenic6 = rowHeaderpdic.createCell(6);
		XSSFCell headerCellRegPenic7 = rowHeaderpdic.createCell(7);

		headerCellRegPenic.setCellValue(remarkrpic1);
		headerCellRegPenic.setCellStyle(style32);

		headerCellRegPenic1.setCellValue(drpic15 == 0 ? "" : formatter.format(drpic15));
		headerCellRegPenic1.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic2.setCellValue(drpic11 == 0 ? "" : formatter.format(drpic11));
		headerCellRegPenic2.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic3.setCellValue(drpicp7 == 0 ? "" : formatter.format(drpicp7));
		headerCellRegPenic3.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic4.setCellValue(drpicp5 == 0 ? "" : formatter.format(drpicp5));
		headerCellRegPenic4.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic5.setCellValue(drpic2 == 0 ? "" : formatter.format(drpic2));
		headerCellRegPenic5.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic6.setCellValue(drpic == 0 ? "" : formatter.format(drpic));
		headerCellRegPenic6.setCellStyle(styleRighAlignICOTH);

		headerCellRegPenic7.setCellValue(formatter.format(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic));
		headerCellRegPenic7.setCellStyle(styleRighAlignICOTH);

//   	++prorow;
		// Regulatory - Pending Remark's (PRODATA - MUMBAI)

		int drprpm15 = 0, drprpm11 = 0, drprpm7 = 0, drprpm5 = 0, drprpm2 = 0, drprpm = 0;
		String regPenRemPDMu = "PRODATA - MUMBAI";

		if (RegPenRemPDMuCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < RegPenRemPDMuCount.size(); indx++) {

				XSSFCell headerCellRegPenPdMu = rowHeaderpd.createCell(0);
				XSSFCell headerCellRegPenPdMu1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellRegPenPdMu2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellRegPenPdMu3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellRegPenPdMu4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellRegPenPdMu5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellRegPenPdMu6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellRegPenPdMu7 = rowHeaderpd.createCell(7);

				if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprpm15 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprpm11 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					drprpm7 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					drprpm5 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprpm2 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprpm += RegPenRemPDMuCount.get(indx).getCount();
				}

				headerCellRegPenPdMu.setCellValue(regPenRemPDMu);
				headerCellRegPenPdMu.setCellStyle(style32);

				headerCellRegPenPdMu1.setCellValue(drprpm15 == 0 ? "" : formatter.format(drprpm15));
				headerCellRegPenPdMu1.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu2.setCellValue(drprpm11 == 0 ? "" : formatter.format(drprpm11));
				headerCellRegPenPdMu2.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu3.setCellValue(drprpm7 == 0 ? "" : formatter.format(drprpm7));
				headerCellRegPenPdMu3.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu4.setCellValue(drprpm5 == 0 ? "" : formatter.format(drprpm5));
				headerCellRegPenPdMu4.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu5.setCellValue(drprpm2 == 0 ? "" : formatter.format(drprpm2));
				headerCellRegPenPdMu5.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu6.setCellValue(drprpm == 0 ? "" : formatter.format(drprpm));
				headerCellRegPenPdMu6.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPdMu7
						.setCellValue(formatter.format(drprpm15 + drprpm11 + drprpm7 + drprpm5 + drprpm2 + drprpm));
				headerCellRegPenPdMu7.setCellStyle(styleRighAlignICOTH);

//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

			}

//		   			++prorow;

			// Regulatory - Pending Remark's (PRODATA - MUMBAI) Subtype

			int dRegpenics15 = 0, dRegpenics11 = 0, dRegpenics7 = 0, dRegpenics5 = 0, dRegpenics2 = 0, dRegpenics = 0;
			String remarkRegPenICSub = "";

			List<FinOppsModel> regPenRemPDMuList = new ArrayList<>();

			for (int indx = 0; indx < RegPenRemPDMuList.size(); indx++) {

				if (!remarkRegPenICSub.equalsIgnoreCase(RegPenRemPDMuList.get(indx).getFinalRemark())) {
					if ((remarkRegPenICSub != null && !remarkRegPenICSub.equals(""))) {

						FinOppsModel regModelNon = new FinOppsModel(remarkRegPenICSub, String.valueOf(dRegpenics15),
								String.valueOf(dRegpenics11), String.valueOf(dRegpenics7), String.valueOf(dRegpenics5),
								String.valueOf(dRegpenics2), String.valueOf(dRegpenics), String.valueOf(dRegpenics15
										+ dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics));
						regPenRemPDMuList.add(regModelNon);

					}

					remarkRegPenICSub = RegPenRemPDMuList.get(indx).getFinalRemark();
					dRegpenics15 = 0;
					dRegpenics11 = 0;
					dRegpenics7 = 0;
					dRegpenics5 = 0;
					dRegpenics2 = 0;
					dRegpenics = 0;
				}

				if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dRegpenics15 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dRegpenics11 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dRegpenics7 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dRegpenics5 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenics2 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenics += RegPenRemPDMuList.get(indx).getCount();
				}
			}

			FinOppsModel regModelNon = new FinOppsModel(remarkRegPenICSub, String.valueOf(dRegpenics15),
					String.valueOf(dRegpenics11), String.valueOf(dRegpenics7), String.valueOf(dRegpenics5),
					String.valueOf(dRegpenics2), String.valueOf(dRegpenics),
					String.valueOf(dRegpenics15 + dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics));
			regPenRemPDMuList.add(regModelNon);

			Collections.sort(regPenRemPDMuList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : regPenRemPDMuList) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

				headerCellRegPenICSub1.setCellValue(model.getRegChannelSubType());
				headerCellRegPenICSub1.setCellStyle(style31);

				headerCellRegPenICSub2.setCellValue(
						model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellRegPenICSub2.setCellStyle(styleRighAlign);

				headerCellRegPenICSub3.setCellValue(
						model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellRegPenICSub3.setCellStyle(styleRighAlign);

				headerCellRegPenICSub4.setCellValue(
						model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellRegPenICSub4.setCellStyle(styleRighAlign);

				headerCellRegPenICSub5.setCellValue(
						model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellRegPenICSub5.setCellStyle(styleRighAlign);

				headerCellRegPenICSub6.setCellValue(
						model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellRegPenICSub6.setCellStyle(styleRighAlign);

				headerCellRegPenICSub7.setCellValue(
						model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellRegPenICSub7.setCellStyle(styleRighAlign);

				headerCellRegPenICSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellRegPenICSub8.setCellStyle(styleRighAlign);
			}
		}

// ===========================================================================================================================

			// Regulatory - Pending Remark's (PRODATA - CHENNAI)

			int drprpc15 = 0, drprpc11 = 0, drprpc7 = 0, drprpc5 = 0, drprpc2 = 0, drprpc = 0;
			String regPenRemPDCh = "PRODATA-CHENNAI";

			if (RegPenRemIcPDCHCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd2 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemIcPDCHCount.size(); indx++) {
					XSSFCell headerCellRegPenPDCh = rowHeaderpd2.createCell(0);
					XSSFCell headerCellRegPenPDCh1 = rowHeaderpd2.createCell(1);
					XSSFCell headerCellRegPenPDCh2 = rowHeaderpd2.createCell(2);
					XSSFCell headerCellRegPenPDCh3 = rowHeaderpd2.createCell(3);
					XSSFCell headerCellRegPenPDCh4 = rowHeaderpd2.createCell(4);
					XSSFCell headerCellRegPenPDCh5 = rowHeaderpd2.createCell(5);
					XSSFCell headerCellRegPenPDCh6 = rowHeaderpd2.createCell(6);
					XSSFCell headerCellRegPenPDCh7 = rowHeaderpd2.createCell(7);

//				 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//				 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

					if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprpc15 += RegPenRemIcPDCHCount.get(indx).getCount();
					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprpc11 += RegPenRemIcPDCHCount.get(indx).getCount();
					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
																											
						drprpc7 += RegPenRemIcPDCHCount.get(indx).getCount();
					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprpc5 += RegPenRemIcPDCHCount.get(indx).getCount();
					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprpc2 += RegPenRemIcPDCHCount.get(indx).getCount();
					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprpc += RegPenRemIcPDCHCount.get(indx).getCount();
					}

					headerCellRegPenPDCh.setCellValue(regPenRemPDCh);
					headerCellRegPenPDCh.setCellStyle(style32);

					headerCellRegPenPDCh1.setCellValue(drprpc15 == 0 ? "" :  formatter.format(drprpc15));
					headerCellRegPenPDCh1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh2.setCellValue(drprpc11 == 0 ? "" : formatter.format(drprpc11));
					headerCellRegPenPDCh2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh3.setCellValue(drprpc7 == 0 ? "" :  formatter.format(drprpc7));
					headerCellRegPenPDCh3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh4.setCellValue(drprpc5 == 0 ? "" :  formatter.format(drprpc5));
					headerCellRegPenPDCh4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh5.setCellValue(drprpc2 == 0 ? "" :  formatter.format(drprpc2));
					headerCellRegPenPDCh5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh6.setCellValue(drprpc == 0 ? "" :  formatter.format(drprpc));
					headerCellRegPenPDCh6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenPDCh7.setCellValue(formatter.format(drprpc15 + drprpc11 + drprpc7 + drprpc5 + drprpc2 + drprpc));
					headerCellRegPenPDCh7.setCellStyle(styleRighAlignICOTH);

				}
//   	   					++prorow;

				// Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

				int dRegpenIcPDCHs15 = 0, dRegpenIcPDCHs11 = 0, dRegpenIcPDCHs7 = 0, dRegpenIcPDCHs5 = 0,
						dRegpenIcPDCHs2 = 0, dRegpenIcPDCHs = 0;
				String remarkRegPenIproCheSub = "";
				
				List<FinOppsModel> regPenRemIcPDChList=new ArrayList<>();

				for (int indx = 0; indx < RegPenRemIcPDChList.size(); indx++) {

					if (!remarkRegPenIproCheSub.equalsIgnoreCase(RegPenRemIcPDChList.get(indx).getFinalRemark())) {
						if ((remarkRegPenIproCheSub != null && !remarkRegPenIproCheSub.equals(""))) {

							FinOppsModel regModelPenPC = new FinOppsModel(remarkRegPenIproCheSub,
		  		        			String.valueOf(dRegpenIcPDCHs15), 
		  		        			String.valueOf(dRegpenIcPDCHs11), 
		  		        			String.valueOf(dRegpenIcPDCHs7), 
		  		        			String.valueOf(dRegpenIcPDCHs5), 
		  		        			String.valueOf(dRegpenIcPDCHs2),
		  		        			String.valueOf(dRegpenIcPDCHs),
		  		        			String.valueOf(dRegpenIcPDCHs15 + dRegpenIcPDCHs11 + dRegpenIcPDCHs7 + dRegpenIcPDCHs5 + dRegpenIcPDCHs2 + dRegpenIcPDCHs));
							regPenRemIcPDChList.add(regModelPenPC);
							
							
						}

						remarkRegPenIproCheSub = RegPenRemIcPDChList.get(indx).getFinalRemark();

						dRegpenIcPDCHs15 = 0;
						dRegpenIcPDCHs11 = 0;
						dRegpenIcPDCHs7 = 0;
						dRegpenIcPDCHs5 = 0;
						dRegpenIcPDCHs2 = 0;
						dRegpenIcPDCHs = 0;

					}

//   	   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   	   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenIcPDCHs15 += RegPenRemIcPDChList.get(indx).getCount();
					} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenIcPDCHs11 += RegPenRemIcPDChList.get(indx).getCount();
					} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenIcPDCHs7 += RegPenRemIcPDChList.get(indx).getCount();
					} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenIcPDCHs5 += RegPenRemIcPDChList.get(indx).getCount();
					} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenIcPDCHs2 += RegPenRemIcPDChList.get(indx).getCount();
					} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenIcPDCHs += RegPenRemIcPDChList.get(indx).getCount();
					}
				}

				
				FinOppsModel regModelPenPC = new FinOppsModel(remarkRegPenIproCheSub,
		        			String.valueOf(dRegpenIcPDCHs15), 
		        			String.valueOf(dRegpenIcPDCHs11), 
		        			String.valueOf(dRegpenIcPDCHs7), 
		        			String.valueOf(dRegpenIcPDCHs5), 
		        			String.valueOf(dRegpenIcPDCHs2),
		        			String.valueOf(dRegpenIcPDCHs),
		        			String.valueOf(dRegpenIcPDCHs15 + dRegpenIcPDCHs11 + dRegpenIcPDCHs7 + dRegpenIcPDCHs5 + dRegpenIcPDCHs2 + dRegpenIcPDCHs));
				regPenRemIcPDChList.add(regModelPenPC);
				
				Collections.sort(regPenRemIcPDChList, new Comparator<FinOppsModel>() {
		  		    @Override
		  		    public int compare(FinOppsModel a1, FinOppsModel a2) {
		  		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
		  		    }
		  		});


		  		for(FinOppsModel model : regPenRemIcPDChList) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenICPDCHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenICPDCHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenICPDCHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenICPDCHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenICPDCHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenICPDCHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenICPDCHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenICPDCHSub8 = rowHeadernros.createCell(7);

					headerCellRegPenICPDCHSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenICPDCHSub1.setCellStyle(style31);

					headerCellRegPenICPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenICPDCHSub2.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenICPDCHSub3.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenICPDCHSub4.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenICPDCHSub5.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenICPDCHSub6.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "":formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenICPDCHSub7.setCellStyle(styleRighAlign);

					headerCellRegPenICPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenICPDCHSub8.setCellStyle(styleRighAlign);

				}
			}
			


			// ===========================================================================================================================

			// Regulatory - Pending Remark's (CAMS - CHENNAI)

			int drprcc15 = 0, drprcc11 = 0, drprcc7 = 0, drprcc5 = 0, drprcc2 = 0, drprcc = 0;
			String regPenRemCMCh = "CAMS - CHENNAI";

			if (RegPenRemIcCACHCount.size() > 0) {
				++prorow;

				XSSFRow rowHeaderpd1 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemIcCACHCount.size(); indx++) {

					XSSFCell headerCellRegPenCMCh = rowHeaderpd1.createCell(0);
					XSSFCell headerCellRegPenCMCh1 = rowHeaderpd1.createCell(1);
					XSSFCell headerCellRegPenCMCh2 = rowHeaderpd1.createCell(2);
					XSSFCell headerCellRegPenCMCh3 = rowHeaderpd1.createCell(3);
					XSSFCell headerCellRegPenCMCh4 = rowHeaderpd1.createCell(4);
					XSSFCell headerCellRegPenCMCh5 = rowHeaderpd1.createCell(5);
					XSSFCell headerCellRegPenCMCh6 = rowHeaderpd1.createCell(6);
					XSSFCell headerCellRegPenCMCh7 = rowHeaderpd1.createCell(7);
					
					
//							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

	if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		drprcc15 += RegPenRemIcCACHCount.get(indx).getCount();
	} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		drprcc11 += RegPenRemIcCACHCount.get(indx).getCount();
	} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
																							
		drprcc7 += RegPenRemIcCACHCount.get(indx).getCount();
	} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		drprcc5 += RegPenRemIcCACHCount.get(indx).getCount();
	} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		drprcc2 += RegPenRemIcCACHCount.get(indx).getCount();
	} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		drprcc += RegPenRemIcCACHCount.get(indx).getCount();
	}

					headerCellRegPenCMCh.setCellValue(regPenRemCMCh);
					headerCellRegPenCMCh.setCellStyle(style32);

					headerCellRegPenCMCh1.setCellValue(drprcc15 == 0 ? "" : formatter.format(drprcc15));
					headerCellRegPenCMCh1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh2.setCellValue(drprcc11 == 0 ? "" : formatter.format(drprcc11));
					headerCellRegPenCMCh2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh3.setCellValue(drprcc7 == 0 ? "" : formatter.format(drprcc7));
					headerCellRegPenCMCh3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh4.setCellValue(drprcc5 == 0 ? "" : formatter.format(drprcc5));
					headerCellRegPenCMCh4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh5.setCellValue(drprcc2 == 0 ? "" : formatter.format(drprcc2));
					headerCellRegPenCMCh5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh6.setCellValue(drprcc == 0 ? "" : formatter.format(drprcc));
					headerCellRegPenCMCh6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenCMCh7.setCellValue(formatter.format(drprcc15 + drprcc11 + drprcc7 + drprcc5 + drprcc2 + drprcc));
					headerCellRegPenCMCh7.setCellStyle(styleRighAlignICOTH);


				}

				// Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

//	   	   					++prorow;

				int dRegpenIcCACHs15 = 0, dRegpenIcCACHs11 = 0, dRegpenIcCACHs7 = 0, dRegpenIcCACHs5 = 0,
						dRegpenIcCACHs2 = 0, dRegpenIcCACHs = 0;
				String remarkRegPenICamsCheSub = "";

				List<FinOppsModel>  regPenRemIcCAChList=new ArrayList<>();
				
				for (int indx = 0; indx < RegPenRemIcCAChList.size(); indx++) {

					if (!remarkRegPenICamsCheSub.equalsIgnoreCase(RegPenRemIcCAChList.get(indx).getFinalRemark())) {
						if ((remarkRegPenICamsCheSub != null && !remarkRegPenICamsCheSub.equals(""))) {

							
							FinOppsModel regModelPenCC = new FinOppsModel(remarkRegPenICamsCheSub, 
									String.valueOf(dRegpenIcCACHs15),
									String.valueOf(dRegpenIcCACHs11), 
									String.valueOf(dRegpenIcCACHs7), 
									String.valueOf(dRegpenIcCACHs5),
									String.valueOf(dRegpenIcCACHs2), 
									String.valueOf(dRegpenIcCACHs),
									String.valueOf(dRegpenIcCACHs15+ dRegpenIcCACHs11 + dRegpenIcCACHs7 + dRegpenIcCACHs5 + dRegpenIcCACHs2 + dRegpenIcCACHs));
							regPenRemIcCAChList.add(regModelPenCC);

						}
							
							
						remarkRegPenICamsCheSub = RegPenRemIcCAChList.get(indx).getFinalRemark();

						dRegpenIcCACHs15 = 0;
						dRegpenIcCACHs11 = 0;
						dRegpenIcCACHs7 = 0;
						dRegpenIcCACHs5 = 0;
						dRegpenIcCACHs2 = 0;
						dRegpenIcCACHs = 0;

					}

//	   	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//	   	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenIcCACHs15 += RegPenRemIcCAChList.get(indx).getCount();
					} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenIcCACHs11 += RegPenRemIcCAChList.get(indx).getCount();
					} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenIcCACHs7 += RegPenRemIcCAChList.get(indx).getCount();
					} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenIcCACHs5 += RegPenRemIcCAChList.get(indx).getCount();
					} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenIcCACHs2 += RegPenRemIcCAChList.get(indx).getCount();
					} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenIcCACHs += RegPenRemIcCAChList.get(indx).getCount();
					}
				}
				

				FinOppsModel regModelPenCC = new FinOppsModel(remarkRegPenICamsCheSub, 
						String.valueOf(dRegpenIcCACHs15),
						String.valueOf(dRegpenIcCACHs11), 
						String.valueOf(dRegpenIcCACHs7), 
						String.valueOf(dRegpenIcCACHs5),
						String.valueOf(dRegpenIcCACHs2), 
						String.valueOf(dRegpenIcCACHs),
						String.valueOf(dRegpenIcCACHs15+ dRegpenIcCACHs11 + dRegpenIcCACHs7 + dRegpenIcCACHs5 + dRegpenIcCACHs2 + dRegpenIcCACHs));
				regPenRemIcCAChList.add(regModelPenCC);

				Collections.sort(regPenRemIcCAChList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});
				
				for (FinOppsModel model : regPenRemIcCAChList) {

                    XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

					headerCellRegPenICCACHSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenICCACHSub1.setCellStyle(style31);

					headerCellRegPenICCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenICCACHSub2.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenICCACHSub3.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenICCACHSub4.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenICCACHSub5.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenICCACHSub6.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub7.setCellValue(model.getD0_1().equals("0") ? "":formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenICCACHSub7.setCellStyle(styleRighAlign);

					headerCellRegPenICCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenICCACHSub8.setCellStyle(styleRighAlign);
				}

			}
			// ===========================================================================================================================

			// Regulatory - Pending Remark's ICICI Channel (Cams- MUMBAI)

			int drprIccm15 = 0, drprICcm11 = 0, drprICcm7 = 0, drprICcm5 = 0, drprICcm2 = 0, drprICcm = 0;
			String regPenRemICCMMu = "CAMS - MUMBAI";

			if (RegPenRemIcCAMUCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemIcCAMUCount.size(); indx++) {
					XSSFCell headerCellRegPenIcCMMu = rowHeaderpd8.createCell(0);
					XSSFCell headerCellRegPenIcCMMu1 = rowHeaderpd8.createCell(1);
					XSSFCell headerCellRegPenIcCMMu2 = rowHeaderpd8.createCell(2);
					XSSFCell headerCellRegPenIcCMMu3 = rowHeaderpd8.createCell(3);
					XSSFCell headerCellRegPenIcCMMu4 = rowHeaderpd8.createCell(4);
					XSSFCell headerCellRegPenIcCMMu5 = rowHeaderpd8.createCell(5);
					XSSFCell headerCellRegPenIcCMMu6 = rowHeaderpd8.createCell(6);
					XSSFCell headerCellRegPenIcCMMu7 = rowHeaderpd8.createCell(7);

//	   					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

					if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprIccm15 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprICcm11 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						drprICcm7 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprICcm5 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprICcm2 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprICcm += RegPenRemIcCAMUCount.get(indx).getCount();
					}

					headerCellRegPenIcCMMu.setCellValue(regPenRemICCMMu);
					headerCellRegPenIcCMMu.setCellStyle(style32);

					headerCellRegPenIcCMMu1.setCellValue(drprIccm15 == 0 ? "" : formatter.format(drprIccm15));
					headerCellRegPenIcCMMu1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu2.setCellValue(drprICcm11 == 0 ? "" : formatter.format(drprICcm11));
					headerCellRegPenIcCMMu2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu3.setCellValue(drprICcm7 == 0 ? "" : formatter.format(drprICcm7));
					headerCellRegPenIcCMMu3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu4.setCellValue(drprICcm5 == 0 ? "" : formatter.format(drprICcm5));
					headerCellRegPenIcCMMu4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu5.setCellValue(drprICcm2 == 0 ? "" : formatter.format(drprICcm2));
					headerCellRegPenIcCMMu5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu6.setCellValue(drprICcm == 0 ? "" : formatter.format(drprICcm));
					headerCellRegPenIcCMMu6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu7
							.setCellValue(formatter.format(drprIccm15 + drprICcm11 + drprICcm7 + drprICcm5 + drprICcm2 + drprICcm));
					headerCellRegPenIcCMMu7.setCellStyle(styleRighAlignICOTH);

//	   						

				}

				// Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

				int dRegpenIcCAMUs15 = 0, dRegpenIcCAMUs11 = 0, dRegpenIcCAMUs7 = 0, dRegpenIcCAMUs5 = 0,
						dRegpenIcCAMUs2 = 0, dRegpenIcCAMUs = 0;
				String remarkRegPenIcCamsMUSub = "";

//	   					++prorow;

				List<FinOppsModel> regPenRemIcCAMUList=new ArrayList<>();
				
				for (int indx = 0; indx < RegPenRemIcCAMUList.size(); indx++) {

					if (!remarkRegPenIcCamsMUSub.equalsIgnoreCase(RegPenRemIcCAMUList.get(indx).getFinalRemark())) {
						if ((remarkRegPenIcCamsMUSub != null && !remarkRegPenIcCamsMUSub.equals(""))) {

							
							FinOppsModel regModelpenCM = new FinOppsModel(remarkRegPenIcCamsMUSub, 
									String.valueOf(dRegpenIcCAMUs15),
									String.valueOf(dRegpenIcCAMUs11), 
									String.valueOf(dRegpenIcCAMUs7), 
									String.valueOf(dRegpenIcCAMUs5),
									String.valueOf(dRegpenIcCAMUs2), 
									String.valueOf(dRegpenIcCAMUs),
									String.valueOf(dRegpenIcCAMUs15
											+ dRegpenIcCAMUs11 + dRegpenIcCAMUs7 + dRegpenIcCAMUs5 + dRegpenIcCAMUs2 + dRegpenIcCAMUs));
							regPenRemIcCAMUList.add(regModelpenCM);

						}
							
						remarkRegPenIcCamsMUSub = RegPenRemIcCAMUList.get(indx).getFinalRemark();

						dRegpenIcCAMUs15 = 0;
						dRegpenIcCAMUs11 = 0;
						dRegpenIcCAMUs7 = 0;
						dRegpenIcCAMUs5 = 0;
						dRegpenIcCAMUs2 = 0;
						dRegpenIcCAMUs = 0;

					}

//	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenIcCAMUs15 += RegPenRemIcCAMUList.get(indx).getCount();
					} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenIcCAMUs11 += RegPenRemIcCAMUList.get(indx).getCount();
					} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenIcCAMUs7 += RegPenRemIcCAMUList.get(indx).getCount();
					} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenIcCAMUs5 += RegPenRemIcCAMUList.get(indx).getCount();
					} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenIcCAMUs2 += RegPenRemIcCAMUList.get(indx).getCount();
					} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenIcCAMUs += RegPenRemIcCAMUList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelpenCM = new FinOppsModel(remarkRegPenIcCamsMUSub, 
						String.valueOf(dRegpenIcCAMUs15),
						String.valueOf(dRegpenIcCAMUs11), 
						String.valueOf(dRegpenIcCAMUs7), 
						String.valueOf(dRegpenIcCAMUs5),
						String.valueOf(dRegpenIcCAMUs2), 
						String.valueOf(dRegpenIcCAMUs),
						String.valueOf(dRegpenIcCAMUs15
								+ dRegpenIcCAMUs11 + dRegpenIcCAMUs7 + dRegpenIcCAMUs5 + dRegpenIcCAMUs2 + dRegpenIcCAMUs));
				regPenRemIcCAMUList.add(regModelpenCM);
				
				Collections.sort(regPenRemIcCAMUList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});


				for (FinOppsModel model : regPenRemIcCAMUList) {
					
					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenIcCAMUSub8 = rowHeadernros.createCell(7);


					headerCellRegPenIcCAMUSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenIcCAMUSub1.setCellStyle(style31);

					headerCellRegPenIcCAMUSub2.setCellValue(
							model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenIcCAMUSub2.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub3.setCellValue(
							model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenIcCAMUSub3.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub4.setCellValue(
							model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenIcCAMUSub4.setCellStyle(styleRighAlign);
					
					headerCellRegPenIcCAMUSub5.setCellValue(
							model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenIcCAMUSub5.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub6.setCellValue(
							model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenIcCAMUSub6.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub7.setCellValue(
							model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenIcCAMUSub7.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenIcCAMUSub8.setCellStyle(styleRighAlign);

				}
			}
			
   // ===========================================================================================================================

					// Regulatory - Pending Remark's (DGSL)

					int drpricdl15 = 0, drpricdl11 = 0, drpricdl7 = 0, drpricdl5 = 0, drpricdl2 = 0, drpricdl = 0;
					String regPenRemDGCl = "DGSL";

					if (RegPenRemIcDGCLCount.size() > 0) {

						++prorow;

						XSSFRow rowHeaderpd3 = sheet1.createRow(prorow);

						for (int indx = 0; indx < RegPenRemIcDGCLCount.size(); indx++) {
							XSSFCell headerCellRegPenDGCL = rowHeaderpd3.createCell(0);
							XSSFCell headerCellRegPenDGCL1 = rowHeaderpd3.createCell(1);
							XSSFCell headerCellRegPenDGCL2 = rowHeaderpd3.createCell(2);
							XSSFCell headerCellRegPenDGCL3 = rowHeaderpd3.createCell(3);
							XSSFCell headerCellRegPenDGCL4 = rowHeaderpd3.createCell(4);
							XSSFCell headerCellRegPenDGCL5 = rowHeaderpd3.createCell(5);
							XSSFCell headerCellRegPenDGCL6 = rowHeaderpd3.createCell(6);
							XSSFCell headerCellRegPenDGCL7 = rowHeaderpd3.createCell(7);

							if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
								drpricdl15 += RegPenRemIcDGCLCount.get(indx).getCount();
							} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
								drpricdl11 += RegPenRemIcDGCLCount.get(indx).getCount();
							} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
								drpricdl7 += RegPenRemIcDGCLCount.get(indx).getCount();
							} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
								drpricdl5 += RegPenRemIcDGCLCount.get(indx).getCount();
							} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
								drpricdl2 += RegPenRemIcDGCLCount.get(indx).getCount();
							} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
								drpricdl += RegPenRemIcDGCLCount.get(indx).getCount();
							}

							headerCellRegPenDGCL.setCellValue(regPenRemDGCl);
							headerCellRegPenDGCL.setCellStyle(style32);

							headerCellRegPenDGCL1.setCellValue(drpricdl15 == 0 ? "" : formatter.format(drpricdl15));
							headerCellRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL2.setCellValue(drpricdl11 == 0 ? "" : formatter.format(drpricdl11));
							headerCellRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL3.setCellValue(drpricdl7 == 0 ? "" : formatter.format(drpricdl7));
							headerCellRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL4.setCellValue(drpricdl5 == 0 ? "" :  formatter.format(drpricdl5));
							headerCellRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL5.setCellValue(drpricdl2 == 0 ? "" :formatter.format(drpricdl2));
							headerCellRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL6.setCellValue(drpricdl == 0 ? "" : formatter.format(drpricdl));
							headerCellRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

							headerCellRegPenDGCL7
									.setCellValue(drpricdl15 + drpricdl11 + drpricdl7 + drpricdl5 + drpricdl2 + drpricdl);
							headerCellRegPenDGCL7.setCellStyle(styleRighAlignICOTH);


						}

						// Regulatory - Pending Remark's ICICC Channel(DGCL) Subtype


						int dRegpenIcDGCLs15 = 0, dRegpenIcDGCLs11 = 0, dRegpenIcDGCLs7 = 0, dRegpenIcDGCLs5 = 0,
								dRegpenIcDGCLs2 = 0, dRegpenIcDGCLs = 0;
						String regPenRemIcDGCL = "";
						
						List<FinOppsModel> regPenRemIcDGCLList = new ArrayList<>();

						for (int indx = 0; indx < RegPenRemIcDGCLList.size(); indx++) {

							if (!regPenRemIcDGCL.equalsIgnoreCase(RegPenRemIcDGCLList.get(indx).getFinalRemark())) {
								if ((regPenRemIcDGCL != null && !regPenRemIcDGCL.equals(""))) {

									
									FinOppsModel regModelPenDL = new FinOppsModel(regPenRemIcDGCL,
											String.valueOf(dRegpenIcDGCLs15),
											String.valueOf(dRegpenIcDGCLs11), 
											String.valueOf(dRegpenIcDGCLs7), 
											String.valueOf(dRegpenIcDGCLs5),
											String.valueOf(dRegpenIcDGCLs2), 
											String.valueOf(dRegpenIcDGCLs), 
											String.valueOf(dRegpenIcDGCLs15
													+ dRegpenIcDGCLs11 + dRegpenIcDGCLs7 + dRegpenIcDGCLs5 + dRegpenIcDGCLs2 + dRegpenIcDGCLs));
									regPenRemIcDGCLList.add(regModelPenDL);
									
									
								}
								regPenRemIcDGCL = RegPenRemIcDGCLList.get(indx).getFinalRemark();

								dRegpenIcDGCLs15 = 0;
								dRegpenIcDGCLs11 = 0;
								dRegpenIcDGCLs7 = 0;
								dRegpenIcDGCLs5 = 0;
								dRegpenIcDGCLs2 = 0;
								dRegpenIcDGCLs = 0;

							}

//			   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//			   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

							if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
								dRegpenIcDGCLs15 += RegPenRemIcDGCLList.get(indx).getCount();
							} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
								dRegpenIcDGCLs11 += RegPenRemIcDGCLList.get(indx).getCount();
							} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
								dRegpenIcDGCLs7 += RegPenRemIcDGCLList.get(indx).getCount();
							} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
								dRegpenIcDGCLs5 += RegPenRemIcDGCLList.get(indx).getCount();
							} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
								dRegpenIcDGCLs2 += RegPenRemIcDGCLList.get(indx).getCount();
							} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
								dRegpenIcDGCLs += RegPenRemIcDGCLList.get(indx).getCount();
							}
						}

						
						FinOppsModel regModelPenDL = new FinOppsModel(regPenRemIcDGCL,
								String.valueOf(dRegpenIcDGCLs15),
								String.valueOf(dRegpenIcDGCLs11), 
								String.valueOf(dRegpenIcDGCLs7), 
								String.valueOf(dRegpenIcDGCLs5),
								String.valueOf(dRegpenIcDGCLs2), 
								String.valueOf(dRegpenIcDGCLs), 
								String.valueOf(dRegpenIcDGCLs15
										+ dRegpenIcDGCLs11 + dRegpenIcDGCLs7 + dRegpenIcDGCLs5 + dRegpenIcDGCLs2 + dRegpenIcDGCLs));
						regPenRemIcDGCLList.add(regModelPenDL);
						

						Collections.sort(regPenRemIcDGCLList, new Comparator<FinOppsModel>() {
							@Override
							public int compare(FinOppsModel a1, FinOppsModel a2) {
								return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
							}
						});

						for (FinOppsModel model : regPenRemIcDGCLList) {
						

							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
							XSSFCell headerCellRegPenDGCLSub1 = rowHeadernros.createCell(0);
							XSSFCell headerCellRegPenICDGCLSub2 = rowHeadernros.createCell(1);
							XSSFCell headerCellRegPenICDGCLSub3 = rowHeadernros.createCell(2);
							XSSFCell headerCellRegPenICDGCLSub4 = rowHeadernros.createCell(3);
							XSSFCell headerCellRegPenICDGCLSub5 = rowHeadernros.createCell(4);
							XSSFCell headerCellRegPenICDGCLSub6 = rowHeadernros.createCell(5);
							XSSFCell headerCellRegPenICDGCLSub7 = rowHeadernros.createCell(6);
							XSSFCell headerCellRegPenICDGCLSub8 = rowHeadernros.createCell(7);

							headerCellRegPenDGCLSub1.setCellValue(model.getRegChannelSubType());
							headerCellRegPenDGCLSub1.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub2.setCellValue(dRegpenIcDGCLs15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
							headerCellRegPenICDGCLSub2.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub3.setCellValue(dRegpenIcDGCLs11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
							headerCellRegPenICDGCLSub3.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub4.setCellValue(dRegpenIcDGCLs7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
							headerCellRegPenICDGCLSub4.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub5.setCellValue(dRegpenIcDGCLs5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
							headerCellRegPenICDGCLSub5.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub6.setCellValue(dRegpenIcDGCLs2 == 0 ? "" :formatter.format(Integer.parseInt(model.getD2_4())));	
							headerCellRegPenICDGCLSub5.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub7.setCellValue(dRegpenIcDGCLs == 0 ? "" :  formatter.format(Integer.parseInt(model.getD0_1())));
							headerCellRegPenICDGCLSub7.setCellStyle(styleRighAlign);

							headerCellRegPenICDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
							headerCellRegPenICDGCLSub8.setCellStyle(styleRighAlign);

						}

					}


			//========================================================================================================================
			// Regulatory - Pending Remark's ICICI Channel (IPRU)

			int drprICip15 = 0, drprICip11 = 0, drprICip7 = 0, drprICip5 = 0, drprICip2 = 0, drprICip = 0;
			String regPenRemICip = "IPRU";

			if (RegPenRemIcIPRUCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthIPRUCount.size(); indx++) {
					XSSFCell headerCellRegPenICip = rowHeaderpd9.createCell(0);
					XSSFCell headerCellRegPenICip1 = rowHeaderpd9.createCell(1);
					XSSFCell headerCellRegPenICip2 = rowHeaderpd9.createCell(2);
					XSSFCell headerCellRegPenICip3 = rowHeaderpd9.createCell(3);
					XSSFCell headerCellRegPenICip4 = rowHeaderpd9.createCell(4);
					XSSFCell headerCellRegPenICip5 = rowHeaderpd9.createCell(5);
					XSSFCell headerCellRegPenICip6 = rowHeaderpd9.createCell(6);
					XSSFCell headerCellRegPenICip7 = rowHeaderpd9.createCell(7);

//   										 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

					if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprICip15 += RegPenRemIcIPRUCount.get(indx).getCount();
					} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprICip11 += RegPenRemIcIPRUCount.get(indx).getCount();
					} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

						drprICip7 += RegPenRemIcIPRUCount.get(indx).getCount();
					} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprICip5 += RegPenRemIcIPRUCount.get(indx).getCount();
					} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprICip2 += RegPenRemIcIPRUCount.get(indx).getCount();
					} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprICip += RegPenRemIcIPRUCount.get(indx).getCount();
					}

					headerCellRegPenICip.setCellValue(regPenRemICip);
					headerCellRegPenICip.setCellStyle(style32);

					headerCellRegPenICip1.setCellValue(drprICip15 == 0 ? "" :formatter.format(drprICip15));
					headerCellRegPenICip1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip2.setCellValue(drprICip11 == 0 ? "" : formatter.format(drprICip11));
					headerCellRegPenICip2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip3.setCellValue(drprICip7 == 0 ? "" : formatter.format(drprICip7));
					headerCellRegPenICip3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip4.setCellValue(drprICip5 == 0 ? "" : formatter.format(drprICip5));
					headerCellRegPenICip4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip5.setCellValue(drprICip2 == 0 ? "" : formatter.format(drprICip2));
					headerCellRegPenICip5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip6.setCellValue(drprICip == 0 ? "" :  formatter.format(drprICip));
					headerCellRegPenICip6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICip7
							.setCellValue(formatter.format(drprICip15 + drprICip11 + drprICip7 + drprICip5 + drprICip2 + drprICip));
					headerCellRegPenICip7.setCellStyle(styleRighAlignICOTH);

				}

				// Regulatory - Pending Remark's (IPRU) Subtype


				int dRegpenICips15 = 0, dRegpenICips11 = 0, dRegpenICips7 = 0, dRegpenICips5 = 0, dRegpenICips2 = 0,
						dRegpenICips = 0;
				String remarkRegPenICipSub = "";
				
				List<FinOppsModel> remRegRemIcipruList = new ArrayList<>();

				for (int indx = 0; indx < remarkRegRemIcipruList.size(); indx++) {

					if (!remarkRegPenICipSub.equalsIgnoreCase(remarkRegRemIcipruList.get(indx).getFinalRemark())) {
						if ((remarkRegPenICipSub != null && !remarkRegPenICipSub.equals(""))) {
							
							
							FinOppsModel regModelPenIP = new FinOppsModel(remarkRegPenICipSub, 
									String.valueOf(dRegpenICips15),
									String.valueOf(dRegpenICips11), 
									String.valueOf(dRegpenICips7), 
									String.valueOf(dRegpenICips5),
									String.valueOf(dRegpenICips2),
									String.valueOf(dRegpenICips),
									String.valueOf(dRegpenICips15
											+ dRegpenICips11 + dRegpenICips7 + dRegpenICips5 + dRegpenICips2 + dRegpenICips));
							remRegRemIcipruList.add(regModelPenIP);

						}
							
						remarkRegPenICipSub = remarkRegRemIcipruList.get(indx).getFinalRemark();

						dRegpenICips15 = 0;
						dRegpenICips11 = 0;
						dRegpenICips7 = 0;
						dRegpenICips5 = 0;
						dRegpenICips2 = 0;
						dRegpenICips = 0;

					}

//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenICips15 += remarkRegRemIcipruList.get(indx).getCount();
					} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenICips11 += remarkRegRemIcipruList.get(indx).getCount();
					} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenICips7 += remarkRegRemIcipruList.get(indx).getCount();
					} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenICips5 += remarkRegRemIcipruList.get(indx).getCount();
					} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenICips2 += remarkRegRemIcipruList.get(indx).getCount();
					} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenICips += remarkRegRemIcipruList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelPenIP = new FinOppsModel(remarkRegPenICipSub, 
						String.valueOf(dRegpenICips15),
						String.valueOf(dRegpenICips11), 
						String.valueOf(dRegpenICips7), 
						String.valueOf(dRegpenICips5),
						String.valueOf(dRegpenICips2),
						String.valueOf(dRegpenICips),
						String.valueOf(dRegpenICips15
								+ dRegpenICips11 + dRegpenICips7 + dRegpenICips5 + dRegpenICips2 + dRegpenICips));
				remRegRemIcipruList.add(regModelPenIP);
				
				Collections.sort(remRegRemIcipruList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : remRegRemIcipruList) {



					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthip = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthip1 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthip2 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthip3 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthip4 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthip5 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthip6 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthip7 = rowHeadernros.createCell(7);

					headerCellRegPenOthip.setCellValue(remarkRegPenICipSub);
					headerCellRegPenOthip.setCellStyle(style31);

					headerCellRegPenOthip1.setCellValue(dRegpenICips15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthip1.setCellStyle(styleRighAlign);

					headerCellRegPenOthip2.setCellValue(dRegpenICips11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthip2.setCellStyle(styleRighAlign);

					headerCellRegPenOthip3.setCellValue(dRegpenICips7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthip3.setCellStyle(styleRighAlign);

					headerCellRegPenOthip4.setCellValue(dRegpenICips5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthip4.setCellStyle(styleRighAlign);

					headerCellRegPenOthip5.setCellValue(dRegpenICips2 == 0 ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthip5.setCellStyle(styleRighAlign);

					headerCellRegPenOthip6.setCellValue(dRegpenICips == 0 ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthip6.setCellStyle(styleRighAlign);

					headerCellRegPenOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthip7.setCellStyle(styleRighAlign);

				}
			}
			
//=====================================================================================================================
			// Regulatory - Pending Remark's ICICI Channel (DATAMATICS)

			int drprICDa15 = 0, drprICDa11 = 0, drprICDa7 = 0, drprICDa5 = 0, drprICDa2 = 0, drprICDa = 0;
			String regPenRemICDa = "DATAMATICS";

			if (RegPenRemIcDaCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemIcDaCount.size(); indx++) {
					XSSFCell headerCellRegPenICda = rowHeaderpd9.createCell(0);
					XSSFCell headerCellRegPenICda1 = rowHeaderpd9.createCell(1);
					XSSFCell headerCellRegPenICda2 = rowHeaderpd9.createCell(2);
					XSSFCell headerCellRegPenICda3 = rowHeaderpd9.createCell(3);
					XSSFCell headerCellRegPenICda4 = rowHeaderpd9.createCell(4);
					XSSFCell headerCellRegPenICda5 = rowHeaderpd9.createCell(5);
					XSSFCell headerCellRegPenICda6 = rowHeaderpd9.createCell(6);
					XSSFCell headerCellRegPenICda7 = rowHeaderpd9.createCell(7);

//   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

					if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprICDa15 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprICDa11 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

						drprICDa7 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprICDa5 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprICDa2 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprICDa += RegPenRemIcDaCount.get(indx).getCount();
					}

					headerCellRegPenICda.setCellValue(regPenRemICDa);
					headerCellRegPenICda.setCellStyle(style32);

					headerCellRegPenICda1.setCellValue(drprICDa15 == 0 ? "" :formatter.format(drprICDa15));
					headerCellRegPenICda1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda2.setCellValue(drprICDa11 == 0 ? "" : formatter.format(drprICDa11));
					headerCellRegPenICda2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda3.setCellValue(drprICDa7 == 0 ? "" : formatter.format(drprICDa7));
					headerCellRegPenICda3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda4.setCellValue(drprICDa5 == 0 ? "" : formatter.format(drprICDa5));
					headerCellRegPenICda4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda5.setCellValue(drprICDa2 == 0 ? "" : formatter.format(drprICDa2));
					headerCellRegPenICda5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda6.setCellValue(drprICDa == 0 ? "" :  formatter.format(drprICDa));
					headerCellRegPenICda6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda7
							.setCellValue(formatter.format(drprICDa15 + drprICDa11 + drprICDa7 + drprICDa5 + drprICDa2 + drprICDa));
					headerCellRegPenICda7.setCellStyle(styleRighAlignICOTH);

				}

				// Regulatory - Pending Remark's (Datamatics) Subtype


				int dRegpenICdas15 = 0, dRegpenICdas11 = 0, dRegpenICdas7 = 0, dRegpenICdas5 = 0, dRegpenICdas2 = 0,
						dRegpenICdas = 0;
				String remarkRegPendaSub = "";
				
				List<FinOppsModel> remRegRemIcdaList = new ArrayList<>();

				for (int indx = 0; indx < RegRemIcDaList.size(); indx++) {

					if (!remarkRegPendaSub.equalsIgnoreCase(RegRemIcDaList.get(indx).getFinalRemark())) {
						if ((remarkRegPendaSub != null && !remarkRegPendaSub.equals(""))) {
							
							
							FinOppsModel regModelPenda = new FinOppsModel(remarkRegPendaSub, 
									String.valueOf(dRegpenICdas15),
									String.valueOf(dRegpenICdas11), 
									String.valueOf(dRegpenICdas7), 
									String.valueOf(dRegpenICdas5),
									String.valueOf(dRegpenICdas2),
									String.valueOf(dRegpenICdas),
									String.valueOf(dRegpenICdas15
											+ dRegpenICdas11 + dRegpenICdas7 + dRegpenICdas5 + dRegpenICdas2 + dRegpenICdas));
							remRegRemIcdaList.add(regModelPenda);

						}
							
						remarkRegPendaSub = RegRemIcDaList.get(indx).getFinalRemark();

						dRegpenICdas15 = 0;
						dRegpenICdas11 = 0;
						dRegpenICdas7 = 0;
						dRegpenICdas5 = 0;
						dRegpenICdas2 = 0;
						dRegpenICdas = 0;

					}

//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenICdas15 += RegRemIcDaList.get(indx).getCount();
					} else if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenICdas11 += RegRemIcDaList.get(indx).getCount();
					} else if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenICdas7 += RegRemIcDaList.get(indx).getCount();
					} else if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenICdas5 += RegRemIcDaList.get(indx).getCount();
					} else if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenICdas2 += RegRemIcDaList.get(indx).getCount();
					} else if (RegRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenICdas += RegRemIcDaList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelPenda = new FinOppsModel(remarkRegPendaSub, 
						String.valueOf(dRegpenICdas15),
						String.valueOf(dRegpenICdas11), 
						String.valueOf(dRegpenICdas7), 
						String.valueOf(dRegpenICdas5),
						String.valueOf(dRegpenICdas2),
						String.valueOf(dRegpenICdas),
						String.valueOf(dRegpenICdas15
								+ dRegpenICdas11 + dRegpenICdas7 + dRegpenICdas5 + dRegpenICdas2 + dRegpenICdas));
				remRegRemIcdaList.add(regModelPenda);
				
				Collections.sort(remRegRemIcdaList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : remRegRemIcdaList) {



					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

					headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthda.setCellStyle(style31);
//
//					headerCellRegPenOthda1.setCellValue(dRegpenICdas15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
//					headerCellRegPenOthda1.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda2.setCellValue(dRegpenICdas11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
//					headerCellRegPenOthda2.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda3.setCellValue(dRegpenICdas7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
//					headerCellRegPenOthda3.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda4.setCellValue(dRegpenICdas5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
//					headerCellRegPenOthda4.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda5.setCellValue(dRegpenICdas2 == 0 ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
//					headerCellRegPenOthda5.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda6.setCellValue(dRegpenICdas == 0 ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
//					headerCellRegPenOthda6.setCellStyle(styleRighAlign);
//
//					headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
//					headerCellRegPenOthda7.setCellStyle(styleRighAlign);
					
					

					headerCellRegPenOthda1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthda1.setCellStyle(styleRighAlign);

					headerCellRegPenOthda2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthda2.setCellStyle(styleRighAlign);

					headerCellRegPenOthda3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthda3.setCellStyle(styleRighAlign);

					headerCellRegPenOthda4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthda4.setCellStyle(styleRighAlign);

					headerCellRegPenOthda5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthda5.setCellStyle(styleRighAlign);

					headerCellRegPenOthda6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthda6.setCellStyle(styleRighAlign);

					headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthda7.setCellStyle(styleRighAlign);


				}
			}

//===============================================================================================================================
			// Regulatory - Pending Remark's Other channel Count

			int droc15 = 0, droc11 = 0, droc7 = 0, droc5 = 0, droc2 = 0, droc1 = 0;
			String heading = "Other Channel";

			for (int indx = 0; indx < RegOthCount.size(); indx++) {

//   		   		 //System.out.println("Ageing value: oth " + RegOthCount.get(indx).getCount());
//   		   		 //System.out.println("Ageing value: oth" + RegOthCount.get(indx).getAgeing());
//   						
				if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					droc15 += RegOthCount.get(indx).getCount();

				} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					droc11 += RegOthCount.get(indx).getCount();

				} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					droc7 += RegOthCount.get(indx).getCount();

				} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					droc5 += RegOthCount.get(indx).getCount();

				} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					droc2 += RegOthCount.get(indx).getCount();

				} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					droc1 += RegOthCount.get(indx).getCount();

				}
			}

			XSSFRow rowHeaderpvo = sheet1.createRow(++prorow);
			XSSFCell headerCellrot = rowHeaderpvo.createCell(0);
			XSSFCell headerCellrot1 = rowHeaderpvo.createCell(1);
			XSSFCell headerCellrot2 = rowHeaderpvo.createCell(2);
			XSSFCell headerCellrot3 = rowHeaderpvo.createCell(3);
			XSSFCell headerCellrot4 = rowHeaderpvo.createCell(4);
			XSSFCell headerCellrot5 = rowHeaderpvo.createCell(5);
			XSSFCell headerCellrot6 = rowHeaderpvo.createCell(6);
			XSSFCell headerCellrot7 = rowHeaderpvo.createCell(7);

			headerCellrot.setCellValue(heading);
			headerCellrot.setCellStyle(style32);

			headerCellrot1.setCellValue(droc15 == 0 ? "" : formatter.format(droc15));
			headerCellrot1.setCellStyle(styleRighAlignICOTH);

			headerCellrot2.setCellValue(droc11 == 0 ? "" : formatter.format(droc11));
			headerCellrot2.setCellStyle(styleRighAlignICOTH);

			headerCellrot3.setCellValue(droc7 == 0 ? "" : formatter.format(droc7));
			headerCellrot3.setCellStyle(styleRighAlignICOTH);

			headerCellrot4.setCellValue(droc5 == 0 ? "" : formatter.format(droc5));
			headerCellrot4.setCellStyle(styleRighAlignICOTH);

			headerCellrot5.setCellValue(droc2 == 0 ? "" :formatter.format(droc2));
			headerCellrot5.setCellStyle(styleRighAlignICOTH);

			headerCellrot6.setCellValue(droc1 == 0 ? "" : formatter.format(droc1));
			headerCellrot6.setCellStyle(styleRighAlignICOTH);

			headerCellrot7.setCellValue(formatter.format( droc15 + droc11 + droc7 + droc5 + droc2 + droc1));
			headerCellrot7.setCellStyle(styleRighAlignICOTH);

//   			// ===========================================================================================================================
//   					// Regulatory - Pending Remark's Other channel (PRODATA - MUMBAI)
			//
			int drprothpm15 = 0, drprothpm11 = 0, drprothpm7 = 0, drprothpm5 = 0, drprothpm2 = 0, drprothpm = 0;
			String regPenRemOthPDMu = "PRODATA - MUMBAI";

			if (RegPenRemOthPDMuCount.size() > 0) {
				++prorow;

				XSSFRow rowHeaderpd4 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthPDMuCount.size(); indx++) {
					XSSFCell headerCellRegPenOthPdMu = rowHeaderpd4.createCell(0);
					XSSFCell headerCellRegPenOthPdMu1 = rowHeaderpd4.createCell(1);
					XSSFCell headerCellRegPenOthPdMu2 = rowHeaderpd4.createCell(2);
					XSSFCell headerCellRegPenOthPdMu3 = rowHeaderpd4.createCell(3);
					XSSFCell headerCellRegPenOthPdMu4 = rowHeaderpd4.createCell(4);
					XSSFCell headerCellRegPenOthPdMu5 = rowHeaderpd4.createCell(5);
					XSSFCell headerCellRegPenOthPdMu6 = rowHeaderpd4.createCell(6);
					XSSFCell headerCellRegPenOthPdMu7 = rowHeaderpd4.createCell(7);
					
//					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

			if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				drprothpm15 += RegPenRemOthPDMuCount.get(indx).getCount();
			} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				drprothpm11 += RegPenRemOthPDMuCount.get(indx).getCount();
			} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
				drprothpm7 += RegPenRemOthPDMuCount.get(indx).getCount();
			} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				drprothpm5 += RegPenRemOthPDMuCount.get(indx).getCount();
			} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				drprothpm2 += RegPenRemOthPDMuCount.get(indx).getCount();
			} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				drprothpm += RegPenRemOthPDMuCount.get(indx).getCount();
			}

					headerCellRegPenOthPdMu.setCellValue(regPenRemOthPDMu);
					headerCellRegPenOthPdMu.setCellStyle(style32);

					headerCellRegPenOthPdMu1.setCellValue(drprothpm15 == 0 ? "" : formatter.format(drprothpm15));
					headerCellRegPenOthPdMu1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu2.setCellValue(drprothpm11 == 0 ? "" :formatter.format(drprothpm11));
					headerCellRegPenOthPdMu2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu3.setCellValue(drprothpm7 == 0 ? "" : formatter.format(drprothpm7));
					headerCellRegPenOthPdMu3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu4.setCellValue(drprothpm5 == 0 ? "" : formatter.format(drprothpm5));
					headerCellRegPenOthPdMu4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu5.setCellValue(drprothpm2 == 0 ? "" : formatter.format(drprothpm2));
					headerCellRegPenOthPdMu5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu6.setCellValue(drprothpm == 0 ? "" : formatter.format(drprothpm));
					headerCellRegPenOthPdMu6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPdMu7
							.setCellValue(formatter.format(drprothpm15 + drprothpm11 + drprothpm7 + drprothpm5 + drprothpm2 + drprothpm));
					headerCellRegPenOthPdMu7.setCellStyle(styleRighAlignICOTH);


				}

				// Regulatory - Pending Remark's Other channel (PRODATA - MUMBAI) Subtype

//   					++prorow;

				int dRegpenothPDMUs15 = 0, dRegpenothPDMUs11 = 0, dRegpenothPDMUs7 = 0, dRegpenothPdMUs5 = 0,
						dRegpenothPDMUs2 = 0, dRegpenothPDMUs = 0;
				String remarkRegPenothPDMUSub = "";

				List<FinOppsModel> regPenRemOthPDMuList = new ArrayList<>();

				for (int indx = 0; indx < RegPenRemOthPDMuList.size(); indx++) {

					
					if (!remarkRegPenothPDMUSub.equalsIgnoreCase(RegPenRemOthPDMuList.get(indx).getFinalRemark())) {
						if ((remarkRegPenothPDMUSub != null && !remarkRegPenothPDMUSub.equals(""))) {
							
							
							FinOppsModel regModelOthPM = new FinOppsModel(remarkRegPenothPDMUSub,
									String.valueOf(dRegpenothPDMUs15),
									String.valueOf(dRegpenothPDMUs11),
									String.valueOf(dRegpenothPDMUs7), 
									String.valueOf(dRegpenothPdMUs5),
									String.valueOf(dRegpenothPDMUs2),
									String.valueOf(dRegpenothPDMUs), 
									String.valueOf(dRegpenothPDMUs15
											+ dRegpenothPDMUs11 + dRegpenothPDMUs7 + dRegpenothPdMUs5 + dRegpenothPDMUs2 + dRegpenothPDMUs));
							regPenRemOthPDMuList.add(regModelOthPM);

					}

						remarkRegPenothPDMUSub = RegPenRemOthPDMuList.get(indx).getFinalRemark();

						dRegpenothPDMUs15 = 0;
						dRegpenothPDMUs11 = 0;
						dRegpenothPDMUs7 = 0;
						dRegpenothPdMUs5 = 0;
						dRegpenothPDMUs2 = 0;
						dRegpenothPDMUs = 0;

					}

					if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenothPDMUs15 += RegPenRemOthPDMuList.get(indx).getCount();
					} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenothPDMUs11 += RegPenRemOthPDMuList.get(indx).getCount();
					} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenothPDMUs7 += RegPenRemOthPDMuList.get(indx).getCount();
					} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenothPdMUs5 += RegPenRemOthPDMuList.get(indx).getCount();
					} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenothPDMUs2 += RegPenRemOthPDMuList.get(indx).getCount();
					} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenothPDMUs += RegPenRemOthPDMuList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelOthPM = new FinOppsModel(remarkRegPenothPDMUSub,
						String.valueOf(dRegpenothPDMUs15),
						String.valueOf(dRegpenothPDMUs11),
						String.valueOf(dRegpenothPDMUs7), 
						String.valueOf(dRegpenothPdMUs5),
						String.valueOf(dRegpenothPDMUs2),
						String.valueOf(dRegpenothPDMUs), 
						String.valueOf(dRegpenothPDMUs15
								+ dRegpenothPDMUs11 + dRegpenothPDMUs7 + dRegpenothPdMUs5 + dRegpenothPDMUs2 + dRegpenothPDMUs));
				regPenRemOthPDMuList.add(regModelOthPM);
				
				Collections.sort(regPenRemOthPDMuList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : regPenRemOthPDMuList) {
					
					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthPDMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthPDMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthPDMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthPDMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthPDMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthPDMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthPDMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthPDMUSub8 = rowHeadernros.createCell(7);

					headerCellRegPenOthPDMUSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthPDMUSub1.setCellStyle(style31);

					headerCellRegPenOthPDMUSub2.setCellValue(
							model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthPDMUSub2.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub3.setCellValue(
							model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthPDMUSub3.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub4.setCellValue(
							model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthPDMUSub4.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub5.setCellValue(
							model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthPDMUSub5.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub6.setCellValue(
							model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthPDMUSub6.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub7.setCellValue(
							model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthPDMUSub7.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthPDMUSub8.setCellStyle(styleRighAlign);

				}

			}
			// ===========================================================================================================================

			// Regulatory - Pending Remark's Other Channel(PRODATA - CHENNAI)

			int drprothpc15 = 0, drprothpc11 = 0, drprothpc7 = 0, drprothpc5 = 0, drprothpc2 = 0, drprothpc = 0;
			String regPenRemOthPDCh = "PRODATA-CHENNAI";

			if (RegPenRemOthPDCHCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd5 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthPDCHCount.size(); indx++) {
					XSSFCell headerCellRegPenOthPDCh = rowHeaderpd5.createCell(0);
					XSSFCell headerCellRegPenOthPDCh1 = rowHeaderpd5.createCell(1);
					XSSFCell headerCellRegPenOthPDCh2 = rowHeaderpd5.createCell(2);
					XSSFCell headerCellRegPenOthPDCh3 = rowHeaderpd5.createCell(3);
					XSSFCell headerCellRegPenOthPDCh4 = rowHeaderpd5.createCell(4);
					XSSFCell headerCellRegPenOthPDCh5 = rowHeaderpd5.createCell(5);
					XSSFCell headerCellRegPenOthPDCh6 = rowHeaderpd5.createCell(6);
					XSSFCell headerCellRegPenOthPDCh7 = rowHeaderpd5.createCell(7);
					
					
					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

	if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		drprothpc15 += RegPenRemOthPDCHCount.get(indx).getCount();
	} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		drprothpc11 += RegPenRemOthPDCHCount.get(indx).getCount();
	} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
		drprothpc7 += RegPenRemOthPDCHCount.get(indx).getCount();
	} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		drprothpc5 += RegPenRemOthPDCHCount.get(indx).getCount();
	} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		drprothpc2 += RegPenRemOthPDCHCount.get(indx).getCount();
	} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		drprothpc += RegPenRemOthPDCHCount.get(indx).getCount();
	}

					headerCellRegPenOthPDCh.setCellValue(regPenRemOthPDCh);
					headerCellRegPenOthPDCh.setCellStyle(style32);

					headerCellRegPenOthPDCh1.setCellValue(drprothpc15 == 0 ? "" : formatter.format(drprothpc15));
					headerCellRegPenOthPDCh1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh2.setCellValue(drprothpc11 == 0 ? "" : formatter.format(drprothpc11));
					headerCellRegPenOthPDCh2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh3.setCellValue(drprothpc7 == 0 ? "" : formatter.format(drprothpc7));
					headerCellRegPenOthPDCh3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh4.setCellValue(drprothpc5 == 0 ? "" : formatter.format(drprothpc5));
					headerCellRegPenOthPDCh4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh5.setCellValue(drprothpc2 == 0 ? "" : formatter.format(drprothpc2));
					headerCellRegPenOthPDCh5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh6.setCellValue(drprothpc == 0 ? "" : formatter.format(drprothpc));
					headerCellRegPenOthPDCh6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthPDCh7
							.setCellValue(formatter.format(drprothpc15 + drprothpc11 + drprothpc7 + drprothpc5 + drprothpc2 + drprothpc));
					headerCellRegPenOthPDCh7.setCellStyle(styleRighAlignICOTH);

//   				
				}

				// Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

//   					++prorow;

				int dRegpenOthPDCHs15 = 0, dRegpenOthPDCHs11 = 0, dRegpenOthPDCHs7 = 0, dRegpenOthPDCHs5 = 0,
						dRegpenOthPDCHs2 = 0, dRegpenOthPDCHs = 0;
				String remarkRegPenOthproCheSub = "";

				List<FinOppsModel> regPenRemOthPDChList = new ArrayList<>();
				
				for (int indx = 0; indx < RegPenRemOthPDChList.size(); indx++) {

					if (!remarkRegPenOthproCheSub.equalsIgnoreCase(RegPenRemOthPDChList.get(indx).getFinalRemark())) {
						if ((remarkRegPenOthproCheSub != null && !remarkRegPenOthproCheSub.equals(""))) {
							
							
							FinOppsModel regModelOthPC = new FinOppsModel(remarkRegPenOthproCheSub,
									String.valueOf(dRegpenOthPDCHs15),
									String.valueOf(dRegpenOthPDCHs11),
									String.valueOf(dRegpenOthPDCHs7), 
									String.valueOf(dRegpenOthPDCHs5),
									String.valueOf(dRegpenOthPDCHs2),
									String.valueOf(dRegpenOthPDCHs), 
									String.valueOf(dRegpenOthPDCHs15
											+ dRegpenOthPDCHs11 + dRegpenOthPDCHs7 + dRegpenOthPDCHs5 + dRegpenOthPDCHs2 + dRegpenOthPDCHs));
							regPenRemOthPDChList.add(regModelOthPC);
							
						}

						remarkRegPenOthproCheSub = RegPenRemOthPDChList.get(indx).getFinalRemark();

						dRegpenOthPDCHs15 = 0;
						dRegpenOthPDCHs11 = 0;
						dRegpenOthPDCHs7 = 0;
						dRegpenOthPDCHs5 = 0;
						dRegpenOthPDCHs2 = 0;
						dRegpenOthPDCHs = 0;

					}

//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthPDCHs15 += RegPenRemOthPDChList.get(indx).getCount();
					} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthPDCHs11 += RegPenRemOthPDChList.get(indx).getCount();
					} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthPDCHs7 += RegPenRemOthPDChList.get(indx).getCount();
					} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthPDCHs5 += RegPenRemOthPDChList.get(indx).getCount();
					} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthPDCHs2 += RegPenRemOthPDChList.get(indx).getCount();
					} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthPDCHs += RegPenRemOthPDChList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelOthPC = new FinOppsModel(remarkRegPenOthproCheSub,
						String.valueOf(dRegpenOthPDCHs15),
						String.valueOf(dRegpenOthPDCHs11),
						String.valueOf(dRegpenOthPDCHs7), 
						String.valueOf(dRegpenOthPDCHs5),
						String.valueOf(dRegpenOthPDCHs2),
						String.valueOf(dRegpenOthPDCHs), 
						String.valueOf(dRegpenOthPDCHs15
								+ dRegpenOthPDCHs11 + dRegpenOthPDCHs7 + dRegpenOthPDCHs5 + dRegpenOthPDCHs2 + dRegpenOthPDCHs));
				regPenRemOthPDChList.add(regModelOthPC);
				
				Collections.sort(regPenRemOthPDChList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : regPenRemOthPDChList) {


					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

					headerCellRegPenOthPDCHSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthPDCHSub1.setCellStyle(style31);

					headerCellRegPenOthPDCHSub2.setCellValue(model.getD15().equals("0") ? "": formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthPDCHSub2.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub3.setCellValue(model.getD11_15().equals("0") ? ""  : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthPDCHSub3.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthPDCHSub4.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub5.setCellValue(model.getD5_6().equals("0") ? ""  : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthPDCHSub5.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub6.setCellValue(model.getD2_4().equals("0") ? ""  : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthPDCHSub6.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthPDCHSub7.setCellStyle(styleRighAlign);

					headerCellRegPenOthPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthPDCHSub8.setCellStyle(styleRighAlign);

				}
			}
			// ===========================================================================================================================

	
			// Regulatory - Pending Remark's Other Channel (CAMS - CHENNAI)

			int drprOthcc15 = 0, drprOthcc11 = 0, drprOthcc7 = 0, drprOthcc5 = 0, drprOthcc2 = 0, drprOthcc = 0;
			String regPenRemOthCMCh = "CAMS - CHENNAI";

			if (RegPenRemOthCACHCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd7 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthCACHCount.size(); indx++) {
					XSSFCell headerCellRegPenOthCMCh = rowHeaderpd7.createCell(0);
					XSSFCell headerCellRegPenOthCMCh1 = rowHeaderpd7.createCell(1);
					XSSFCell headerCellRegPenOthCMCh2 = rowHeaderpd7.createCell(2);
					XSSFCell headerCellRegPenOthCMCh3 = rowHeaderpd7.createCell(3);
					XSSFCell headerCellRegPenOthCMCh4 = rowHeaderpd7.createCell(4);
					XSSFCell headerCellRegPenOthCMCh5 = rowHeaderpd7.createCell(5);
					XSSFCell headerCellRegPenOthCMCh6 = rowHeaderpd7.createCell(6);
					XSSFCell headerCellRegPenOthCMCh7 = rowHeaderpd7.createCell(7);
					
					
					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

		if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			drprOthcc15 += RegPenRemOthCACHCount.get(indx).getCount();
		} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			drprOthcc11 += RegPenRemOthCACHCount.get(indx).getCount();
		} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
			drprOthcc7 += RegPenRemOthCACHCount.get(indx).getCount();
		} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
			drprOthcc5 += RegPenRemOthCACHCount.get(indx).getCount();
		} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
			drprOthcc2 += RegPenRemOthCACHCount.get(indx).getCount();
		} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
			drprOthcc += RegPenRemOthCACHCount.get(indx).getCount();
		}

					headerCellRegPenOthCMCh.setCellValue(regPenRemOthCMCh);
					headerCellRegPenOthCMCh.setCellStyle(style32);

					headerCellRegPenOthCMCh1.setCellValue(drprOthcc15 == 0 ? "" :  formatter.format(drprOthcc15));
					headerCellRegPenOthCMCh1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh2.setCellValue(drprOthcc11 == 0 ? "" :  formatter.format(drprOthcc11));
					headerCellRegPenOthCMCh2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh3.setCellValue(drprOthcc7 == 0 ? "" :  formatter.format(drprOthcc7));
					headerCellRegPenOthCMCh3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh4.setCellValue(drprOthcc5 == 0 ? "" :  formatter.format(drprOthcc5));
					headerCellRegPenOthCMCh4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh5.setCellValue(drprOthcc2 == 0 ? "" :  formatter.format(drprOthcc2));
					headerCellRegPenOthCMCh5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh6.setCellValue(drprOthcc == 0 ? "" :  formatter.format(drprOthcc));
					headerCellRegPenOthCMCh6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMCh7
							.setCellValue(formatter.format(drprOthcc15 + drprOthcc11 + drprOthcc7 + drprOthcc5 + drprOthcc2 + drprOthcc));
					headerCellRegPenOthCMCh7.setCellStyle(styleRighAlignICOTH);

//   				
				}

				// Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

//   					++prorow;

				int dRegpenOthCACHs15 = 0, dRegpenOthCACHs11 = 0, dRegpenOthCACHs7 = 0, dRegpenOthCACHs5 = 0,
						dRegpenOthCACHs2 = 0, dRegpenOthCACHs = 0;
				String remarkRegPenOthCamsCheSub = "";
				
				List<FinOppsModel> regPenRemOthCAChList=new ArrayList<>();

				for (int indx = 0; indx < RegPenRemOthCAChList.size(); indx++) {

					if (!remarkRegPenOthCamsCheSub.equalsIgnoreCase(RegPenRemOthCAChList.get(indx).getFinalRemark())) {
						if ((remarkRegPenOthCamsCheSub != null && !remarkRegPenOthCamsCheSub.equals(""))) {
							
							
							
							FinOppsModel regModelOthCC = new FinOppsModel(remarkRegPenOthCamsCheSub,
									String.valueOf(dRegpenOthCACHs15),
									String.valueOf(dRegpenOthCACHs11),
									String.valueOf(dRegpenOthCACHs7), 
									String.valueOf(dRegpenOthCACHs5),
									String.valueOf(dRegpenOthCACHs2),
									String.valueOf(dRegpenOthCACHs), 
									String.valueOf(dRegpenOthCACHs15
											+ dRegpenOthCACHs11 + dRegpenOthCACHs7 + dRegpenOthCACHs5 + dRegpenOthCACHs2 + dRegpenOthCACHs));
							regPenRemOthCAChList.add(regModelOthCC);


						}
						remarkRegPenOthCamsCheSub = RegPenRemOthCAChList.get(indx).getFinalRemark();

						dRegpenOthCACHs15 = 0;
						dRegpenOthCACHs11 = 0;
						dRegpenOthCACHs7 = 0;
						dRegpenOthCACHs5 = 0;
						dRegpenOthCACHs2 = 0;
						dRegpenOthCACHs = 0;

					}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthCACHs15 += RegPenRemOthCAChList.get(indx).getCount();
					} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthCACHs11 += RegPenRemOthCAChList.get(indx).getCount();
					} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthCACHs7 += RegPenRemOthCAChList.get(indx).getCount();
					} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthCACHs5 += RegPenRemOthCAChList.get(indx).getCount();
					} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthCACHs2 += RegPenRemOthCAChList.get(indx).getCount();
					} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthCACHs += RegPenRemOthCAChList.get(indx).getCount();
					}
				}

					
					FinOppsModel regModelOthCC = new FinOppsModel(remarkRegPenOthCamsCheSub,
							String.valueOf(dRegpenOthCACHs15),
							String.valueOf(dRegpenOthCACHs11),
							String.valueOf(dRegpenOthCACHs7), 
							String.valueOf(dRegpenOthCACHs5),
							String.valueOf(dRegpenOthCACHs2),
							String.valueOf(dRegpenOthCACHs), 
							String.valueOf(dRegpenOthCACHs15
									+ dRegpenOthCACHs11 + dRegpenOthCACHs7 + dRegpenOthCACHs5 + dRegpenOthCACHs2 + dRegpenOthCACHs));
					regPenRemOthCAChList.add(regModelOthCC);
					
					
					Collections.sort(regPenRemOthCAChList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : regPenRemOthCAChList) {
                    XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthCACHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthCACHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthCACHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthCACHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthCACHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthCACHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthCACHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthCACHSub8 = rowHeadernros.createCell(7);

					headerCellRegPenOthCACHSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthCACHSub1.setCellStyle(style31);

					headerCellRegPenOthCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthCACHSub2.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthCACHSub3.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthCACHSub4.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthCACHSub5.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthCACHSub6.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthCACHSub7.setCellStyle(styleRighAlign);

					headerCellRegPenOthCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthCACHSub8.setCellStyle(styleRighAlign);

				}
			}

			// ===========================================================================================================================

			// Regulatory - Pending Remark's Other Channel (Cams- MUMBAI)

			int drprOthcm15 = 0, drprOthcm11 = 0, drprOthcm7 = 0, drprOthcm5 = 0, drprOthcm2 = 0, drprOthcm = 0;
			String regPenRemOthCMMu = "CAMS - MUMBAI";

			if (RegPenRemPDMuCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthCAMUCount.size(); indx++) {
					XSSFCell headerCellRegPenOthCMMu = rowHeaderpd8.createCell(0);
					XSSFCell headerCellRegPenOthCMMu1 = rowHeaderpd8.createCell(1);
					XSSFCell headerCellRegPenOthCMMu2 = rowHeaderpd8.createCell(2);
					XSSFCell headerCellRegPenOthCMMu3 = rowHeaderpd8.createCell(3);
					XSSFCell headerCellRegPenOthCMMu4 = rowHeaderpd8.createCell(4);
					XSSFCell headerCellRegPenOthCMMu5 = rowHeaderpd8.createCell(5);
					XSSFCell headerCellRegPenOthCMMu6 = rowHeaderpd8.createCell(6);
					XSSFCell headerCellRegPenOthCMMu7 = rowHeaderpd8.createCell(7);

//   					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

					if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprOthcm15 += RegPenRemOthCAMUCount.get(indx).getCount();
					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprOthcm11 += RegPenRemOthCAMUCount.get(indx).getCount();
					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						drprOthcm7 += RegPenRemOthCAMUCount.get(indx).getCount();
					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprOthcm5 += RegPenRemOthCAMUCount.get(indx).getCount();
					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprOthcm2 += RegPenRemOthCAMUCount.get(indx).getCount();
					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprOthcm += RegPenRemOthCAMUCount.get(indx).getCount();
					}

					headerCellRegPenOthCMMu.setCellValue(regPenRemOthCMMu);
					headerCellRegPenOthCMMu.setCellStyle(style32);

					headerCellRegPenOthCMMu1.setCellValue(drprOthcm15 == 0 ? "" : formatter.format(drprOthcm15));
					headerCellRegPenOthCMMu1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu2.setCellValue(drprOthcm11 == 0 ? "" : formatter.format(drprOthcm11));
					headerCellRegPenOthCMMu2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu3.setCellValue(drprOthcm7 == 0 ? "" : formatter.format(drprOthcm7));
					headerCellRegPenOthCMMu3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu4.setCellValue(drprOthcm5 == 0 ? "" : formatter.format(drprOthcm5));
					headerCellRegPenOthCMMu4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu5.setCellValue(drprOthcm2 == 0 ? "" : formatter.format(drprOthcm2));
					headerCellRegPenOthCMMu5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu6.setCellValue(drprOthcm == 0 ? "" : formatter.format(drprOthcm));
					headerCellRegPenOthCMMu6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthCMMu7
							.setCellValue(formatter.format(drprOthcm15 + drprOthcm11 + drprOthcm7 + drprOthcm5 + drprOthcm2 + drprOthcm));
					headerCellRegPenOthCMMu7.setCellStyle(styleRighAlignICOTH);

//   						

				}

				// Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

				int dRegpenOthCAMUs15 = 0, dRegpenOthCAMUs11 = 0, dRegpenOthCAMUs7 = 0, dRegpenOthCAMUs5 = 0,
						dRegpenOthCAMUs2 = 0, dRegpenOthCAMUs = 0;
				String remarkRegPenOthCamsMUSub = "";

//   					++prorow;
				
				List<FinOppsModel> regPenRemOthCAMUList=new ArrayList<>();

				for (int indx = 0; indx < RegPenRemOthCAMUList.size(); indx++) {

					if (!remarkRegPenOthCamsMUSub.equalsIgnoreCase(RegPenRemOthCAMUList.get(indx).getFinalRemark())) {
						if ((remarkRegPenOthCamsMUSub != null && !remarkRegPenOthCamsMUSub.equals(""))) {
							
							
							FinOppsModel regModelOthCM = new FinOppsModel(remarkRegPenOthCamsMUSub,
									String.valueOf(dRegpenOthCAMUs15),
									String.valueOf(dRegpenOthCAMUs11),
									String.valueOf(dRegpenOthCAMUs7), 
									String.valueOf(dRegpenOthCAMUs5),
									String.valueOf(dRegpenOthCAMUs2),
									String.valueOf(dRegpenOthCAMUs), 
									String.valueOf(dRegpenOthCAMUs15
											+ dRegpenOthCAMUs11 + dRegpenOthCAMUs7 + dRegpenOthCAMUs5 + dRegpenOthCAMUs2 + dRegpenOthCAMUs));
							regPenRemOthCAMUList.add(regModelOthCM);

													}

						remarkRegPenOthCamsMUSub = RegPenRemOthCAMUList.get(indx).getFinalRemark();

						dRegpenOthCAMUs15 = 0;
						dRegpenOthCAMUs11 = 0;
						dRegpenOthCAMUs7 = 0;
						dRegpenOthCAMUs5 = 0;
						dRegpenOthCAMUs2 = 0;
						dRegpenOthCAMUs = 0;

					}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthCAMUs15 += RegPenRemOthCAMUList.get(indx).getCount();
					} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthCAMUs11 += RegPenRemOthCAMUList.get(indx).getCount();
					} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthCAMUs7 += RegPenRemOthCAMUList.get(indx).getCount();
					} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthCAMUs5 += RegPenRemOthCAMUList.get(indx).getCount();
					} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthCAMUs2 += RegPenRemOthCAMUList.get(indx).getCount();
					} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthCAMUs += RegPenRemOthCAMUList.get(indx).getCount();
					}
				}

				FinOppsModel regModelOthCM = new FinOppsModel(remarkRegPenOthCamsMUSub,
						String.valueOf(dRegpenOthCAMUs15),
						String.valueOf(dRegpenOthCAMUs11),
						String.valueOf(dRegpenOthCAMUs7), 
						String.valueOf(dRegpenOthCAMUs5),
						String.valueOf(dRegpenOthCAMUs2),
						String.valueOf(dRegpenOthCAMUs), 
						String.valueOf(dRegpenOthCAMUs15
								+ dRegpenOthCAMUs11 + dRegpenOthCAMUs7 + dRegpenOthCAMUs5 + dRegpenOthCAMUs2 + dRegpenOthCAMUs));
				regPenRemOthCAMUList.add(regModelOthCM);
				
				
				Collections.sort(regPenRemOthCAMUList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : regPenRemOthCAMUList) {
				

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

					headerCellRegPenOthCAMUSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthCAMUSub1.setCellStyle(style31);

					headerCellRegPenOthCAMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
                    headerCellRegPenOthCAMUSub2.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthCAMUSub3.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
                    headerCellRegPenOthCAMUSub4.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthCAMUSub5.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthCAMUSub6.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthCAMUSub7.setCellStyle(styleRighAlign);

					headerCellRegPenOthCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthCAMUSub8.setCellStyle(styleRighAlign);

				}
			}
			// ===========================================================================================================================

			// Regulatory - Pending Remark's Other channel Count (DGSL)

			int drprOthdl15 = 0, drprOthdl11 = 0, drprOthdl7 = 0, drprOthdl5 = 0, drprOthdl2 = 0, drprOthdl = 0;
			String regPenRemOthDGCl = "DGSL";

			if (RegPenRemOthDGCLCount.size() > 0) {

				++prorow;
//   							
				XSSFRow rowHeaderpd6 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthDGCLCount.size(); indx++) {
					XSSFCell headerCellRegPenDGCL = rowHeaderpd6.createCell(0);
					XSSFCell headerCellRegPenDGCL1 = rowHeaderpd6.createCell(1);
					XSSFCell headerCellRegPenDGCL2 = rowHeaderpd6.createCell(2);
					XSSFCell headerCellRegPenDGCL3 = rowHeaderpd6.createCell(3);
					XSSFCell headerCellRegPenDGCL4 = rowHeaderpd6.createCell(4);
					XSSFCell headerCellRegPenDGCL5 = rowHeaderpd6.createCell(5);
					XSSFCell headerCellRegPenDGCL6 = rowHeaderpd6.createCell(6);
					XSSFCell headerCellRegPenDGCL7 = rowHeaderpd6.createCell(7);
				 								 
					
					//System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

	if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		drprOthdl15 += RegPenRemOthDGCLCount.get(indx).getCount();
	} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		drprOthdl11 += RegPenRemOthDGCLCount.get(indx).getCount();
	} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
		drprOthdl7 += RegPenRemOthDGCLCount.get(indx).getCount();
	} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		drprOthdl5 += RegPenRemOthDGCLCount.get(indx).getCount();
	} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		drprOthdl2 += RegPenRemOthDGCLCount.get(indx).getCount();
	} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		drprOthdl += RegPenRemOthDGCLCount.get(indx).getCount();
	}

					headerCellRegPenDGCL.setCellValue(regPenRemOthDGCl);
					headerCellRegPenDGCL.setCellStyle(style32);

					headerCellRegPenDGCL1.setCellValue(drprOthdl15 == 0 ? "" : formatter.format(drprOthdl15));
					headerCellRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL2.setCellValue(drprOthdl11 == 0 ? "" :formatter.format(drprOthdl11));
					headerCellRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL3.setCellValue(drprOthdl7 == 0 ? "" : formatter.format(drprOthdl7));
					headerCellRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL4.setCellValue(drprOthdl5 == 0 ? "" : formatter.format(drprOthdl5));
					headerCellRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL5.setCellValue(drprOthdl2 == 0 ? "" : formatter.format(drprOthdl2));
					headerCellRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL6.setCellValue(drprOthdl == 0 ? "" : formatter.format(drprOthdl));
					headerCellRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenDGCL7
							.setCellValue(formatter.format(drprOthdl15 + drprOthdl11 + drprOthdl7 + drprOthdl5 + drprOthdl2 + drprOthdl));
					headerCellRegPenDGCL7.setCellStyle(styleRighAlignICOTH);


				}

//   					++prorow;

				// Regulatory - Pending Remark's Other Channel(DGCL) Subtype

				int dRegpenOthDGCLs15 = 0, dRegpenOthDGCLs11 = 0, dRegpenOthDGCLs7 = 0, dRegpenOthDGCLs5 = 0,
						dRegpenOthDGCLs2 = 0, dRegpenOthDGCLs = 0;
				String regPenRemOthDGCL = "";
				
				List<FinOppsModel> regPenRemOthDGCLList=new ArrayList<>();

				for (int indx = 0; indx < RegPenRemOthDGCLList.size(); indx++) {

					if (!regPenRemOthDGCL.equalsIgnoreCase(RegPenRemOthDGCLList.get(indx).getFinalRemark())) {
						if ((regPenRemOthDGCL != null && !regPenRemOthDGCL.equals(""))) {

							
							

							FinOppsModel regModelOthDL = new FinOppsModel(regPenRemOthDGCL,
										String.valueOf(dRegpenOthDGCLs15),
										String.valueOf(dRegpenOthDGCLs11),
										String.valueOf(dRegpenOthDGCLs7), 
										String.valueOf(dRegpenOthDGCLs5),
										String.valueOf(dRegpenOthDGCLs2),
										String.valueOf(dRegpenOthDGCLs), 
										String.valueOf(dRegpenOthDGCLs15
												+ dRegpenOthDGCLs11 + dRegpenOthDGCLs7 + dRegpenOthDGCLs5 + dRegpenOthDGCLs2 + dRegpenOthDGCLs));
							regPenRemOthDGCLList.add(regModelOthDL);
							
												}

						regPenRemOthDGCL = RegPenRemOthDGCLList.get(indx).getFinalRemark();

						dRegpenOthDGCLs15 = 0;
						dRegpenOthDGCLs11 = 0;
						dRegpenOthDGCLs7 = 0;
						dRegpenOthDGCLs5 = 0;
						dRegpenOthDGCLs2 = 0;
						dRegpenOthDGCLs = 0;

					}

//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthDGCLs15 += RegPenRemOthDGCLList.get(indx).getCount();
					} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthDGCLs11 += RegPenRemOthDGCLList.get(indx).getCount();
					} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthDGCLs7 += RegPenRemOthDGCLList.get(indx).getCount();
					} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthDGCLs5 += RegPenRemOthDGCLList.get(indx).getCount();
					} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthDGCLs2 += RegPenRemOthDGCLList.get(indx).getCount();
					} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthDGCLs += RegPenRemOthDGCLList.get(indx).getCount();
					}
				}
				
				
				FinOppsModel regModelOthDL = new FinOppsModel(regPenRemOthDGCL,
						String.valueOf(dRegpenOthDGCLs15),
						String.valueOf(dRegpenOthDGCLs11),
						String.valueOf(dRegpenOthDGCLs7), 
						String.valueOf(dRegpenOthDGCLs5),
						String.valueOf(dRegpenOthDGCLs2),
						String.valueOf(dRegpenOthDGCLs), 
						String.valueOf(dRegpenOthDGCLs15
								+ dRegpenOthDGCLs11 + dRegpenOthDGCLs7 + dRegpenOthDGCLs5 + dRegpenOthDGCLs2 + dRegpenOthDGCLs));
			regPenRemOthDGCLList.add(regModelOthDL);
			
			Collections.sort(regPenRemOthDGCLList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : regPenRemOthDGCLList) {




					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

					headerCellRegPenOthDGCLSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthDGCLSub1.setCellStyle(style31);

					headerCellRegPenOthDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthDGCLSub2.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthDGCLSub3.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthDGCLSub4.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthDGCLSub5.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthDGCLSub6.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthDGCLSub7.setCellStyle(styleRighAlign);

					headerCellRegPenOthDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthDGCLSub8.setCellStyle(styleRighAlign);

				}

			}

//   			// ===========================================================================================================================
			
			// Regulatory - Pending Remark's Other Channel (IPRU)

			int drprOthip15 = 0, drprOthip11 = 0, drprOthip7 = 0, drprOthip5 = 0, drprOthip2 = 0, drprOthip = 0;
			String regPenRemOthip = "IPRU";

			if (RegPenRemOthIPRUCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthIPRUCount.size(); indx++) {
					XSSFCell headerCellRegPenOthip = rowHeaderpd9.createCell(0);
					XSSFCell headerCellRegPenOthip1 = rowHeaderpd9.createCell(1);
					XSSFCell headerCellRegPenOthip2 = rowHeaderpd9.createCell(2);
					XSSFCell headerCellRegPenOthip3 = rowHeaderpd9.createCell(3);
					XSSFCell headerCellRegPenOthip4 = rowHeaderpd9.createCell(4);
					XSSFCell headerCellRegPenOthip5 = rowHeaderpd9.createCell(5);
					XSSFCell headerCellRegPenOthip6 = rowHeaderpd9.createCell(6);
					XSSFCell headerCellRegPenOthip7 = rowHeaderpd9.createCell(7);

//						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

					if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprOthip15 += RegPenRemOthIPRUCount.get(indx).getCount();
					} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprOthip11 += RegPenRemOthIPRUCount.get(indx).getCount();
					} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

						drprOthip7 += RegPenRemOthIPRUCount.get(indx).getCount();
					} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprOthip5 += RegPenRemOthIPRUCount.get(indx).getCount();
					} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprOthip2 += RegPenRemOthIPRUCount.get(indx).getCount();
					} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprOthip += RegPenRemOthIPRUCount.get(indx).getCount();
					}

					headerCellRegPenOthip.setCellValue(regPenRemOthip);
					headerCellRegPenOthip.setCellStyle(style32);

					headerCellRegPenOthip1.setCellValue(drprOthip15 == 0 ? "" : formatter.format(drprOthip15));
					headerCellRegPenOthip1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip2.setCellValue(drprOthip11 == 0 ? "" : formatter.format(drprOthip11));
					headerCellRegPenOthip2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip3.setCellValue(drprOthip7 == 0 ? "" : formatter.format(drprOthip7));
					headerCellRegPenOthip3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip4.setCellValue(drprOthip5 == 0 ? "" : formatter.format(drprOthip5));
					headerCellRegPenOthip4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip5.setCellValue(drprOthip2 == 0 ? "" : formatter.format(drprOthip2));
					headerCellRegPenOthip5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip6.setCellValue(drprOthip == 0 ? "" : formatter.format(drprOthip));
					headerCellRegPenOthip6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenOthip7
							.setCellValue(formatter.format(drprOthip15 + drprOthip11 + drprOthip7 + drprOthip5 + drprOthip2 + drprOthip));
					headerCellRegPenOthip7.setCellStyle(styleRighAlignICOTH);

				}

				// Regulatory - Pending Remark's (IPRU) Subtype

//   					++prorow;

				int dRegpenOthips15 = 0, dRegpenOthips11 = 0, dRegpenOthips7 = 0, dRegpenOthips5 = 0,
						dRegpenOthips2 = 0, dRegpenOthips = 0;
				String remarkRegPenOthipSub = "";
				
				List<FinOppsModel> remRegPenOthipruList=new ArrayList<>();
				
				for (int indx = 0; indx < remarkRegPenOthipruList.size(); indx++) {

					if (!remarkRegPenOthipSub.equalsIgnoreCase(remarkRegPenOthipruList.get(indx).getFinalRemark())) {
						if ((remarkRegPenOthipSub != null && !remarkRegPenOthipSub.equals(""))) {
							

							FinOppsModel regModelOthIP = new FinOppsModel(remarkRegPenOthipSub,
										String.valueOf(dRegpenOthips15),
										String.valueOf(dRegpenOthips11),
										String.valueOf(dRegpenOthips7), 
										String.valueOf(dRegpenOthips5),
										String.valueOf(dRegpenOthips2),
										String.valueOf(dRegpenOthips), 
										String.valueOf(dRegpenOthips15
												+ dRegpenOthips11 + dRegpenOthips7 + dRegpenOthips5 + dRegpenOthips2 + dRegpenOthips));
							remRegPenOthipruList.add(regModelOthIP);


												}

						remarkRegPenOthipSub = remarkRegPenOthipruList.get(indx).getFinalRemark();

						dRegpenOthips15 = 0;
						dRegpenOthips11 = 0;
						dRegpenOthips7 = 0;
						dRegpenOthips5 = 0;
						dRegpenOthips2 = 0;
						dRegpenOthips = 0;

					}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthips15 += remarkRegPenOthipruList.get(indx).getCount();
					} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthips11 += remarkRegPenOthipruList.get(indx).getCount();
					} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthips7 += remarkRegPenOthipruList.get(indx).getCount();
					} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthips5 += remarkRegPenOthipruList.get(indx).getCount();
					} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthips2 += remarkRegPenOthipruList.get(indx).getCount();
					} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthips += remarkRegPenOthipruList.get(indx).getCount();
					}
				}

				FinOppsModel regModelOthIP = new FinOppsModel(remarkRegPenOthipSub,
						String.valueOf(dRegpenOthips15),
						String.valueOf(dRegpenOthips11),
						String.valueOf(dRegpenOthips7), 
						String.valueOf(dRegpenOthips5),
						String.valueOf(dRegpenOthips2),
						String.valueOf(dRegpenOthips), 
						String.valueOf(dRegpenOthips15
								+ dRegpenOthips11 + dRegpenOthips7 + dRegpenOthips5 + dRegpenOthips2 + dRegpenOthips));
			remRegPenOthipruList.add(regModelOthIP);

			
			Collections.sort(remRegPenOthipruList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : remRegPenOthipruList) {
				

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthip = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthip1 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthip2 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthip3 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthip4 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthip5 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthip6 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthip7 = rowHeadernros.createCell(7);

					headerCellRegPenOthip.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthip.setCellStyle(style31);

					headerCellRegPenOthip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthip1.setCellStyle(styleRighAlign);

					headerCellRegPenOthip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthip2.setCellStyle(styleRighAlign);

					headerCellRegPenOthip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthip3.setCellStyle(styleRighAlign);

					headerCellRegPenOthip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthip4.setCellStyle(styleRighAlign);

					headerCellRegPenOthip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthip5.setCellStyle(styleRighAlign);

					headerCellRegPenOthip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthip6.setCellStyle(styleRighAlign);

					headerCellRegPenOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthip7.setCellStyle(styleRighAlign);

				}
			}

			
			//=====================================================================================================================
			// Regulatory - Pending Remark's ICICI Channel (DATAMATICS)

			int drprOthDa15 = 0, drprOthDa11 = 0, drprOthDa7 = 0, drprOthDa5 = 0, drprOthDa2 = 0, drprOthDa = 0;
			String nonRegPenRemICDa = "DATAMATICS";

			if (RegPenRemOthDaCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemOthDaCount.size(); indx++) {
					XSSFCell headerCellRegPenICda = rowHeaderpd9.createCell(0);
					XSSFCell headerCellRegPenICda1 = rowHeaderpd9.createCell(1);
					XSSFCell headerCellRegPenICda2 = rowHeaderpd9.createCell(2);
					XSSFCell headerCellRegPenICda3 = rowHeaderpd9.createCell(3);
					XSSFCell headerCellRegPenICda4 = rowHeaderpd9.createCell(4);
					XSSFCell headerCellRegPenICda5 = rowHeaderpd9.createCell(5);
					XSSFCell headerCellRegPenICda6 = rowHeaderpd9.createCell(6);
					XSSFCell headerCellRegPenICda7 = rowHeaderpd9.createCell(7);

//   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

					if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprOthDa15 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprOthDa11 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

						drprOthDa7 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprOthDa5 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprOthDa2 += RegPenRemIcDaCount.get(indx).getCount();
					} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprOthDa += RegPenRemIcDaCount.get(indx).getCount();
					}

					headerCellRegPenICda.setCellValue(nonRegPenRemICDa);
					headerCellRegPenICda.setCellStyle(style32);

					headerCellRegPenICda1.setCellValue(drprOthDa15 == 0 ? "" :formatter.format(drprOthDa15));
					headerCellRegPenICda1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda2.setCellValue(drprOthDa11 == 0 ? "" : formatter.format(drprOthDa11));
					headerCellRegPenICda2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda3.setCellValue(drprOthDa7 == 0 ? "" : formatter.format(drprOthDa7));
					headerCellRegPenICda3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda4.setCellValue(drprOthDa5 == 0 ? "" : formatter.format(drprOthDa5));
					headerCellRegPenICda4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda5.setCellValue(drprOthDa2 == 0 ? "" : formatter.format(drprOthDa2));
					headerCellRegPenICda5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda6.setCellValue(drprOthDa == 0 ? "" :  formatter.format(drprICDa));
					headerCellRegPenICda6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenICda7
							.setCellValue(formatter.format(drprOthDa15 + drprOthDa11 + drprOthDa7 + drprOthDa5 + drprOthDa2 + drprOthDa));
					headerCellRegPenICda7.setCellStyle(styleRighAlignICOTH);

				}

				// Regulatory - Pending Remark's (Datamatics) Subtype  Other channel


				int dRegpenOthdas15 = 0, dRegpenOthdas11 = 0, dRegpenOthdas7 = 0, dRegpenOthdas5 = 0, dRegpenOthdas2 = 0,
						dRegpenOthdas = 0;
				String remarkRegPenOthdaSub = "";
				
				List<FinOppsModel> remRegRemIcdaLi = new ArrayList<>();

				for (int indx = 0; indx < RegPenOthDaList.size(); indx++) {

					if (!remarkRegPenOthdaSub.equalsIgnoreCase(RegPenOthDaList.get(indx).getFinalRemark())) {
						if ((remarkRegPenOthdaSub != null && !remarkRegPenOthdaSub.equals(""))) {
							
							
							FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenOthdaSub, 
									String.valueOf(dRegpenOthdas15),
									String.valueOf(dRegpenOthdas11), 
									String.valueOf(dRegpenOthdas7), 
									String.valueOf(dRegpenOthdas5),
									String.valueOf(dRegpenOthdas2),
									String.valueOf(dRegpenOthdas),
									String.valueOf(dRegpenOthdas15
											+ dRegpenOthdas11 + dRegpenOthdas7 + dRegpenOthdas5 + dRegpenOthdas2 + dRegpenOthdas));
							remRegRemIcdaLi.add(regModelPenda);

						}
							
				//		remarkRegPenOthdaSub = remarkRegRemIcipruList.get(indx).getFinalRemark();
						remarkRegPenOthdaSub = RegPenOthDaList.get(indx).getFinalRemark();


						dRegpenOthdas15 = 0;
						dRegpenOthdas11 = 0;
						dRegpenOthdas7 = 0;
						dRegpenOthdas5 = 0;
						dRegpenOthdas2 = 0;
						dRegpenOthdas = 0;

					}

//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenOthdas15 += RegPenOthDaList.get(indx).getCount();
					} else if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenOthdas11 += RegPenOthDaList.get(indx).getCount();
					} else if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegpenOthdas7 += RegPenOthDaList.get(indx).getCount();
					} else if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegpenOthdas5 += RegPenOthDaList.get(indx).getCount();
					} else if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenOthdas2 += RegPenOthDaList.get(indx).getCount();
					} else if (RegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenOthdas += RegPenOthDaList.get(indx).getCount();
					}
				}
				
				FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenOthdaSub, 
						String.valueOf(dRegpenOthdas15),
						String.valueOf(dRegpenOthdas11), 
						String.valueOf(dRegpenOthdas7), 
						String.valueOf(dRegpenOthdas5),
						String.valueOf(dRegpenOthdas2),
						String.valueOf(dRegpenOthdas),
						String.valueOf(dRegpenOthdas15
								+ dRegpenOthdas11 + dRegpenOthdas7 + dRegpenOthdas5 + dRegpenOthdas2 + dRegpenOthdas));
				remRegRemIcdaLi.add(regModelPenda);
				
				Collections.sort(remRegRemIcdaLi, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : remRegRemIcdaLi) {



					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

					headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
					headerCellRegPenOthda.setCellStyle(style31);

					headerCellRegPenOthda1.setCellValue(dRegpenOthdas15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenOthda1.setCellStyle(styleRighAlign);

					headerCellRegPenOthda2.setCellValue(dRegpenOthdas11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenOthda2.setCellStyle(styleRighAlign);

					headerCellRegPenOthda3.setCellValue(dRegpenOthdas7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenOthda3.setCellStyle(styleRighAlign);

					headerCellRegPenOthda4.setCellValue(dRegpenOthdas5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenOthda4.setCellStyle(styleRighAlign);

					headerCellRegPenOthda5.setCellValue(dRegpenOthdas2 == 0 ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenOthda5.setCellStyle(styleRighAlign);

					headerCellRegPenOthda6.setCellValue(dRegpenOthdas == 0 ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenOthda6.setCellStyle(styleRighAlign);

					headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenOthda7.setCellStyle(styleRighAlign);

				}
			}

//===============================================================================================================================

			
			
			
			// Grand Total

			XSSFRow grandTotalRegPenRow = sheet1.createRow(++prorow);
			XSSFCell grandTotalRegPenCell1 = grandTotalRegPenRow.createCell(0);
			XSSFCell grandTotalRegPenCell2 = grandTotalRegPenRow.createCell(1);
			XSSFCell grandTotalRegPenCell3 = grandTotalRegPenRow.createCell(2);
			XSSFCell grandTotalRegPenCell4 = grandTotalRegPenRow.createCell(3);
			XSSFCell grandTotalRegPenCell5 = grandTotalRegPenRow.createCell(4);
			XSSFCell grandTotalRegPenCell6 = grandTotalRegPenRow.createCell(5);
			XSSFCell grandTotalRegPenCell7 = grandTotalRegPenRow.createCell(6);
			XSSFCell grandTotalRegPenCell8 = grandTotalRegPenRow.createCell(7);

			grandTotalRegPenCell1.setCellValue("Grand Total");
			grandTotalRegPenCell1.setCellStyle(style30);

			grandTotalRegPenCell2.setCellValue(formatter.format(drpic15 + droc15));
			grandTotalRegPenCell2.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell3.setCellValue(formatter.format(drpic11 + droc11));
			grandTotalRegPenCell3.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell4.setCellValue(formatter.format(drpicp7 + droc7));
			grandTotalRegPenCell4.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell5.setCellValue(formatter.format(drpicp5 + droc5));
			grandTotalRegPenCell5.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell6.setCellValue(formatter.format(drpic2 + droc2));
			grandTotalRegPenCell6.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell7.setCellValue(formatter.format(drpic + droc1));
			grandTotalRegPenCell7.setCellStyle(styleRighAligngt);

			grandTotalRegPenCell8.setCellValue(formatter.format((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
					+ (droc15 + droc11 + droc7 + droc5 + droc2 + droc1)));
			grandTotalRegPenCell8.setCellStyle(styleRighAligngt);

	
  	}

	private void sixthNonRegPenRemTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
		
		String dateStr=sdf.format(new Date());


		++prorow;

		// Non regulatory Pending remark Icici Channel Final remark

		List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemPDMuCount = finopsMISRepoImpl.MisNonRegPenRemIcPDMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemPDMuList = finopsMISRepoImpl.MisPivotNonRegPenRemIcList("Non Regulatory");

		
		List<FinopsPayoutMisModel> NonRegPenRemIcPDCHCount = finopsMISRepoImpl.MisNonRegPenRemIcPDCHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcPDChList = finopsMISRepoImpl.MisPivotNonRegPenRemIcPDCHList("Non Regulatory");
		
	 
		
		List<FinopsPayoutMisModel> NonRegPenRemIcCAMuCount = finopsMISRepoImpl.MisNonRegPenRemIcCAMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcCAMUList = finopsMISRepoImpl.MisPivotNonRegPenRemIcCAMUList("Non Regulatory");
		
		
		List<FinopsPayoutMisModel> NonRegPenRemIcCACHCount = finopsMISRepoImpl.MisNonRegPenRemIcCACHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcCAChList = finopsMISRepoImpl.MisPivotNonRegPenRemIcCACHList("Non Regulatory");
		
		List<FinopsPayoutMisModel> NonRegPenRemIcDGCLCount = finopsMISRepoImpl.MisNonRegPenRemIcDGCLCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcDHCLList = finopsMISRepoImpl.MisPivotNonRegPenRemIcDGCLList("Non Regulatory");

	
		

		List<FinopsPayoutMisModel> NonRegPenRemIcIPRUCount = finopsMISRepoImpl.MisNonRegPenRemIcIPRUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcipruList = finopsMISRepoImpl.MisPivotNonRegPenRemIcIPRUList("Non Regulatory");
		
		List<FinopsPayoutMisModel> NonRegPenRemIcDaCount = finopsMISRepoImpl.MisNonRegPenRemIcDaCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcDaList = finopsMISRepoImpl.MisPivotNonRegPenRemIcDaList("Non Regulatory");

	


//       Other channel 

		List<FinopsPayoutMisModel> NonRegOthCount = finopsMISRepoImpl.MisPivotNonRegOthCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthPDMuCount = finopsMISRepoImpl.MisNonRegPenRemOthPDMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthPDMuList = finopsMISRepoImpl.MisNonRegPenRemOthPDMUList("Non Regulatory");
		
		List<FinopsPayoutMisModel> NonRegPenRemOthPDCHCount = finopsMISRepoImpl.MisNonRegPenRemOthPDCHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthPDChList = finopsMISRepoImpl.MisPivotNonRegPenRemOthPDCHList("Non Regulatory");


		
		List<FinopsPayoutMisModel> NonRegPenRemOthCAMUCount = finopsMISRepoImpl.MisNonRegPenRemOthCAMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCAMUList = finopsMISRepoImpl.MisPivotNonRegPenRemOthCAMUList("Non Regulatory");

	
		List<FinopsPayoutMisModel> NonRegPenRemOthCACHCount = finopsMISRepoImpl.MisNonRegPenRemOthCACHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCAChList = finopsMISRepoImpl.MisPivotNonRegPenRemOthCACHList("Non Regulatory");

		
		List<FinopsPayoutMisModel> NonRegPenRemOthDGCLCount = finopsMISRepoImpl.MisNonRegPenRemOthDGCLCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthDGCLList = finopsMISRepoImpl.MisNonRegPenRemOthDGCLList("Non Regulatory");
		
		List<FinopsPayoutMisModel> NonRegPenRemOthIPRUCount = finopsMISRepoImpl.MisNonRegPenRemOthIPRUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonremarkRegPenOthipruList = finopsMISRepoImpl.MisPivotNonRegPenRemOthIPRUList("Non Regulatory");

		
		List<FinopsPayoutMisModel> NonRegPenRemOthDaCount = finopsMISRepoImpl.MisNonRegPenRemOthDaCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenOthDaList = finopsMISRepoImpl.MisPivotNonRegPenRemOthDaList("Non Regulatory");



		
		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(false);
		font31.setFontHeightInPoints((short) 11);

		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(false);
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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
		styleRighAlignICOTH.setFont(font32);
		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);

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


		XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
		XSSFCell TatOpenCellnonReg = TATOpenCallsRowNR.createCell(0);

		TatOpenCellnonReg.setCellValue("'TAT Wise Sub Types Open Call Remark's  as of "+dateStr);
		TatOpenCellnonReg.setCellStyle(style30);

		XSSFRow NonRegPendingRemRow = sheet1.createRow(++prorow);
		XSSFCell TatOpenNonRegCell1 = NonRegPendingRemRow.createCell(0);
		XSSFCell TatOpenNonRegCell2 = NonRegPendingRemRow.createCell(1);
		XSSFCell TatOpenNonRegCell3 = NonRegPendingRemRow.createCell(2);
		XSSFCell TatOpenNonRegCell4 = NonRegPendingRemRow.createCell(3);
		XSSFCell TatOpenNonRegCell5 = NonRegPendingRemRow.createCell(4);
		XSSFCell TatOpenNonRegCell6 = NonRegPendingRemRow.createCell(5);
		XSSFCell TatOpenNonRegCell7 = NonRegPendingRemRow.createCell(6);
		XSSFCell TatOpenNonRegCell8 = NonRegPendingRemRow.createCell(7);

		TatOpenNonRegCell1.setCellValue("Non - Regulatory - Pending Remark's");
		TatOpenNonRegCell1.setCellStyle(style30);

		TatOpenNonRegCell2.setCellValue("> 15 Days");
		TatOpenNonRegCell2.setCellStyle(style30);

		TatOpenNonRegCell3.setCellValue("11-15 Days");
		TatOpenNonRegCell3.setCellStyle(style30);

		TatOpenNonRegCell4.setCellValue("8-10 Days");
		TatOpenNonRegCell4.setCellStyle(style30);

		TatOpenNonRegCell5.setCellValue("5-7 Days");
		TatOpenNonRegCell5.setCellStyle(style30);

		TatOpenNonRegCell6.setCellValue("2-4 Days");
		TatOpenNonRegCell6.setCellStyle(style30);

		TatOpenNonRegCell7.setCellValue("0-1 Days");
		TatOpenNonRegCell7.setCellStyle(style30);

		TatOpenNonRegCell8.setCellValue("Grand Total");
		TatOpenNonRegCell8.setCellStyle(style30);

		//// ===========================================================================================================================

		// Non - Regulatory - Pending Remark's Icici Final remark

		int dnrpic15 = 0, dnrpic11 = 0, dnrpicp7 = 0, dnrpicp5 = 0, dnrpic2 = 0, dnrpic = 0;
		String remarknrpic = "ICICI Channel";

		++prorow;

		for (int indx = 0; indx < NonRegIciCount.size(); indx++) {
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
			XSSFCell headerCellNonRegPenic = rowHeaderpd.createCell(0);
			XSSFCell headerCellNonRegPenic1 = rowHeaderpd.createCell(1);
			XSSFCell headerCellNonRegPenic2 = rowHeaderpd.createCell(2);
			XSSFCell headerCellNonRegPenic3 = rowHeaderpd.createCell(3);
			XSSFCell headerCellNonRegPenic4 = rowHeaderpd.createCell(4);
			XSSFCell headerCellNonRegPenic5 = rowHeaderpd.createCell(5);
			XSSFCell headerCellNonRegPenic6 = rowHeaderpd.createCell(6);
			XSSFCell headerCellNonRegPenic7 = rowHeaderpd.createCell(7);

//   			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//   			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

			if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrpic15 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrpic11 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
				dnrpicp7 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dnrpicp5 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpic2 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpic += NonRegIciCount.get(indx).getCount();
			}

			headerCellNonRegPenic.setCellValue(remarknrpic);
			headerCellNonRegPenic.setCellStyle(style32);

			headerCellNonRegPenic1.setCellValue(dnrpic15 == 0 ? "" : formatter.format(dnrpic15));
			headerCellNonRegPenic1.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic2.setCellValue(dnrpic11 == 0 ? "" : formatter.format(dnrpic11));
			headerCellNonRegPenic2.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic3.setCellValue(dnrpicp7 == 0 ? "" : formatter.format(dnrpicp7));
			headerCellNonRegPenic3.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic4.setCellValue(dnrpicp5 == 0 ? "" : formatter.format(dnrpicp5));
			headerCellNonRegPenic4.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic5.setCellValue(dnrpic2 == 0 ? "" : formatter.format(dnrpic2));
			headerCellNonRegPenic5.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic6.setCellValue(dnrpic == 0 ? "" : formatter.format(dnrpic));
			headerCellNonRegPenic6.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenic7.setCellValue(formatter.format(dnrpic15 + dnrpic11 + dnrpicp7 + dnrpicp5 + dnrpic2 + dnrpic));
			headerCellNonRegPenic7.setCellStyle(styleRighAlignICOTH);

		}


		
		// ===========================================================================================================================

//		// Non Regulatory - Pending Remark's (PRODATA - MUMBAI) icic channel

	int dnrpripm15 = 0, dnrpripm11 = 0, dnrpripm7 = 0, dnrpripm5 = 0, dnrpripm2 = 0, dnrpripm = 0;
	String nonregPenRemPDMu = "PRODATA - MUMBAI";

	if (NonRegPenRemPDMuCount.size() > 0) {
		++prorow;

		XSSFRow rowHeaderpd = sheet1.createRow(prorow);

		for (int indx = 0; indx < NonRegPenRemPDMuCount.size(); indx++) {

			XSSFCell headerCellNonRegPenPdMu = rowHeaderpd.createCell(0);
			XSSFCell headerCellNonRegPenPdMu1 = rowHeaderpd.createCell(1);
			XSSFCell headerCellNonRegPenPdMu2 = rowHeaderpd.createCell(2);
			XSSFCell headerCellNonRegPenPdMu3 = rowHeaderpd.createCell(3);
			XSSFCell headerCellNonRegPenPdMu4 = rowHeaderpd.createCell(4);
			XSSFCell headerCellNonRegPenPdMu5 = rowHeaderpd.createCell(5);
			XSSFCell headerCellNonRegPenPdMu6 = rowHeaderpd.createCell(6);
			XSSFCell headerCellNonRegPenPdMu7 = rowHeaderpd.createCell(7);
//						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

			if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrpripm15 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrpripm11 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
				dnrpripm7 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dnrpripm5 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpripm2 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpripm += NonRegPenRemPDMuCount.get(indx).getCount();
			}

			headerCellNonRegPenPdMu.setCellValue(nonregPenRemPDMu);
			headerCellNonRegPenPdMu.setCellStyle(style32);

			headerCellNonRegPenPdMu1.setCellValue(dnrpripm15 == 0 ? "" :  formatter.format(dnrpripm15));
			headerCellNonRegPenPdMu1.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu2.setCellValue(dnrpripm11 == 0 ? "" : formatter.format(dnrpripm11));
			headerCellNonRegPenPdMu2.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu3.setCellValue(dnrpripm7 == 0 ? "" :  formatter.format(dnrpripm7));
			headerCellNonRegPenPdMu3.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu4.setCellValue(dnrpripm5 == 0 ? "" :  formatter.format(dnrpripm5));
			headerCellNonRegPenPdMu4.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu5.setCellValue(dnrpripm2 == 0 ? "" :  formatter.format(dnrpripm2));
			headerCellNonRegPenPdMu5.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu6.setCellValue(dnrpripm == 0 ? "" : formatter.format(dnrpripm));
			headerCellNonRegPenPdMu6.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenPdMu7
					.setCellValue(formatter.format(dnrpripm15 + dnrpripm11 + dnrpripm7 + dnrpripm5 + dnrpripm2 + dnrpripm));
			headerCellNonRegPenPdMu7.setCellStyle(styleRighAlignICOTH);

		}

//		

		// Regulatory - Pending Remark's ici (PRODATA - MUMBAI) Subtype

		int dRegpenics15 = 0, dRegpenics11 = 0, dRegpenics7 = 0, dRegpenics5 = 0, dRegpenics2 = 0, dRegpenics = 0;
		String remarkRegPenICSub = "";
		
		List<FinOppsModel> nonRegPenRemPDMuList=new ArrayList<>();

		for (int indx = 0; indx < NonRegPenRemPDMuList.size(); indx++) {

			if (!remarkRegPenICSub.equalsIgnoreCase(NonRegPenRemPDMuList.get(indx).getFinalRemark())) {
				if ((remarkRegPenICSub != null && !remarkRegPenICSub.equals(""))) {
					
					FinOppsModel regModelOICPM = new FinOppsModel(remarkRegPenICSub,
							String.valueOf(dRegpenics15),
							String.valueOf(dRegpenics11),
							String.valueOf(dRegpenics7), 
							String.valueOf(dRegpenics5),
							String.valueOf(dRegpenics2),
							String.valueOf(dRegpenics), 
							String.valueOf(dRegpenics15
									+ dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics));
					nonRegPenRemPDMuList.add(regModelOICPM);
				}

				remarkRegPenICSub = NonRegPenRemPDMuList.get(indx).getFinalRemark();

				dRegpenics15 = 0;
				dRegpenics11 = 0;
				dRegpenics7 = 0;
				dRegpenics5 = 0;
				dRegpenics2 = 0;
				dRegpenics = 0;

			}

			if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dRegpenics15 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dRegpenics11 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dRegpenics7 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dRegpenics5 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dRegpenics2 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dRegpenics += NonRegPenRemPDMuList.get(indx).getCount();
			}
		}

		FinOppsModel regModelOICPM = new FinOppsModel(remarkRegPenICSub,
				String.valueOf(dRegpenics15),
				String.valueOf(dRegpenics11),
				String.valueOf(dRegpenics7), 
				String.valueOf(dRegpenics5),
				String.valueOf(dRegpenics2),
				String.valueOf(dRegpenics), 
				String.valueOf(dRegpenics15
						+ dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics));
		nonRegPenRemPDMuList.add(regModelOICPM);
		

		Collections.sort(nonRegPenRemPDMuList, new Comparator<FinOppsModel>() {
			@Override
			public int compare(FinOppsModel a1, FinOppsModel a2) {
				return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
			}
		});

		for (FinOppsModel model : nonRegPenRemPDMuList) {
			
		
			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

			headerCellRegPenICSub1.setCellValue(model.getRegChannelSubType());
			headerCellRegPenICSub1.setCellStyle(style31);

			headerCellRegPenICSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
			headerCellRegPenICSub2.setCellStyle(styleRighAlign);

			headerCellRegPenICSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
			headerCellRegPenICSub3.setCellStyle(styleRighAlign);

			headerCellRegPenICSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
			headerCellRegPenICSub4.setCellStyle(styleRighAlign);

			headerCellRegPenICSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
			headerCellRegPenICSub5.setCellStyle(styleRighAlign);

			headerCellRegPenICSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
			headerCellRegPenICSub6.setCellStyle(styleRighAlign);

			headerCellRegPenICSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
			headerCellRegPenICSub7.setCellStyle(styleRighAlign);

			headerCellRegPenICSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
			headerCellRegPenICSub8.setCellStyle(styleRighAlign);

		}
	}
//======================================================================================================================================
	

		// Non Regulatory - Pending Remark's icici (PRODATA - CHENNAI) Final remark

		int dnrprpc15 = 0, dnrprpc11 = 0, dnrprpc7 = 0, dnrprpc5 = 0, dnrprpc2 = 0, dnrprpc = 0;
		String nonRegPenRemPDCh = "PRODATA-CHENNAI";

		if (NonRegPenRemIcPDCHCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcPDCHCount.size(); indx++) {
				XSSFCell headerCellRegPenPDCh = rowHeaderpd.createCell(0);
				XSSFCell headerCellRegPenPDCh1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellRegPenPDCh2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellRegPenPDCh3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellRegPenPDCh4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellRegPenPDCh5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellRegPenPDCh6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellRegPenPDCh7 = rowHeaderpd.createCell(7);

//   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

				if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprpc15 += NonRegPenRemIcPDCHCount.get(indx).getCount();
				} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprpc11 += NonRegPenRemIcPDCHCount.get(indx).getCount();
				} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrprpc7 += NonRegPenRemIcPDCHCount.get(indx).getCount();
				} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprpc5 += NonRegPenRemIcPDCHCount.get(indx).getCount();
				} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprpc2 += NonRegPenRemIcPDCHCount.get(indx).getCount();
				} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprpc += NonRegPenRemIcPDCHCount.get(indx).getCount();
				}

				headerCellRegPenPDCh.setCellValue(nonRegPenRemPDCh);
				headerCellRegPenPDCh.setCellStyle(style32);

				headerCellRegPenPDCh1.setCellValue(dnrprpc15 == 0 ? "" : formatter.format(dnrprpc15));
				headerCellRegPenPDCh1.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh2.setCellValue(dnrprpc11 == 0 ? "" : formatter.format(dnrprpc11));
				headerCellRegPenPDCh2.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh3.setCellValue(dnrprpc7 == 0 ? "" : formatter.format(dnrprpc7));
				headerCellRegPenPDCh3.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh4.setCellValue(dnrprpc5 == 0 ? "" :  formatter.format(dnrprpc5));
				headerCellRegPenPDCh4.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh5.setCellValue(dnrprpc2 == 0 ? "" :  formatter.format(dnrprpc2));
				headerCellRegPenPDCh5.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh6.setCellValue(dnrprpc == 0 ? "" : formatter.format(dnrprpc));
				headerCellRegPenPDCh6.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh7.setCellValue(formatter.format(dnrprpc15 + dnrprpc11 + dnrprpc7 + dnrprpc5 + dnrprpc2 + dnrprpc));
				headerCellRegPenPDCh7.setCellStyle(styleRighAlignICOTH);
			}

			// Non Regulatory - Pending Remark's icic (Prodata - CHENNAI) Subtype

			int dNonRegpenIcPDCHs15 = 0, dNonRegpenIcPDCHs11 = 0, dNonRegpenIcPDCHs7 = 0, dNonRegpenIcPDCHs5 = 0,
					dNonRegpenIcPDCHs2 = 0, dNonRegpenIcPDCHs = 0;
			String remarkNonRegPenIproCheSub = "";

			List<FinOppsModel> nonRegPenRemIcPDChList =new ArrayList<>();
			
			for (int indx = 0; indx < NonRegPenRemIcPDChList.size(); indx++) {

				if (!remarkNonRegPenIproCheSub.equalsIgnoreCase(NonRegPenRemIcPDChList.get(indx).getFinalRemark())) {
					if ((remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals(""))) {
						
						
						FinOppsModel regModelOthPM = new FinOppsModel(remarkNonRegPenIproCheSub,
								String.valueOf(dNonRegpenIcPDCHs15),
								String.valueOf(dNonRegpenIcPDCHs11),
								String.valueOf(dNonRegpenIcPDCHs7), 
								String.valueOf(dNonRegpenIcPDCHs5),
								String.valueOf(dNonRegpenIcPDCHs2),
								String.valueOf(dNonRegpenIcPDCHs), 
								String.valueOf(dNonRegpenIcPDCHs15
										+ dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7 + dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs));
						nonRegPenRemIcPDChList.add(regModelOthPM);

								}

					remarkNonRegPenIproCheSub = NonRegPenRemIcPDChList.get(indx).getFinalRemark();

					dNonRegpenIcPDCHs15 = 0;
					dNonRegpenIcPDCHs11 = 0;
					dNonRegpenIcPDCHs7 = 0;
					dNonRegpenIcPDCHs5 = 0;
					dNonRegpenIcPDCHs2 = 0;
					dNonRegpenIcPDCHs = 0;

				}

//			 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//			 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNonRegpenIcPDCHs15 += NonRegPenRemIcPDChList.get(indx).getCount();
				} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNonRegpenIcPDCHs11 += NonRegPenRemIcPDChList.get(indx).getCount();
				} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNonRegpenIcPDCHs7 += NonRegPenRemIcPDChList.get(indx).getCount();
				} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNonRegpenIcPDCHs5 += NonRegPenRemIcPDChList.get(indx).getCount();
				} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNonRegpenIcPDCHs2 += NonRegPenRemIcPDChList.get(indx).getCount();
				} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNonRegpenIcPDCHs += NonRegPenRemIcPDChList.get(indx).getCount();
				}

			}

			
			FinOppsModel regModelOthPM = new FinOppsModel(remarkNonRegPenIproCheSub,
					String.valueOf(dNonRegpenIcPDCHs15),
					String.valueOf(dNonRegpenIcPDCHs11),
					String.valueOf(dNonRegpenIcPDCHs7), 
					String.valueOf(dNonRegpenIcPDCHs5),
					String.valueOf(dNonRegpenIcPDCHs2),
					String.valueOf(dNonRegpenIcPDCHs), 
					String.valueOf(dNonRegpenIcPDCHs15
							+ dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7 + dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs));
			nonRegPenRemIcPDChList.add(regModelOthPM);
			
			Collections.sort(nonRegPenRemIcPDChList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemIcPDChList) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);

				headerCellNonRegPenICPDCHSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenICPDCHSub1.setCellStyle(style31);

				headerCellNonRegPenICPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
                headerCellNonRegPenICPDCHSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenICPDCHSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenICPDCHSub4.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenICPDCHSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenICPDCHSub6.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenICPDCHSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenICPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenICPDCHSub8.setCellStyle(styleRighAlign);

			}

		}
//====================================================================================================================
		

		// Non Regulatory - Pending Remark's ICICI Channel (Cams- MUMBAI)

		int dnrprIccm15 = 0, dnrprICcm11 = 0, dnrprICcm7 = 0, dnrprICcm5 = 0, dnrprICcm2 = 0, dnrprICcm = 0;
		String regPenRemICCMMu = "CAMS - MUMBAI";

		if (NonRegPenRemIcCAMuCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcCAMuCount.size(); indx++) {
				XSSFCell headerCellNonRegPenIcCMMu = rowHeaderpd8.createCell(0);
				XSSFCell headerCellNonRegPenIcCMMu1 = rowHeaderpd8.createCell(1);
				XSSFCell headerCellNonRegPenIcCMMu2 = rowHeaderpd8.createCell(2);
				XSSFCell headerCellNonRegPenIcCMMu3 = rowHeaderpd8.createCell(3);
				XSSFCell headerCellNonRegPenIcCMMu4 = rowHeaderpd8.createCell(4);
				XSSFCell headerCellNonRegPenIcCMMu5 = rowHeaderpd8.createCell(5);
				XSSFCell headerCellNonRegPenIcCMMu6 = rowHeaderpd8.createCell(6);
				XSSFCell headerCellNonRegPenIcCMMu7 = rowHeaderpd8.createCell(7);

//   					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

				if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprIccm15 += NonRegPenRemIcCAMuCount.get(indx).getCount();
				} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprICcm11 += NonRegPenRemIcCAMuCount.get(indx).getCount();
				} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrprICcm7 += NonRegPenRemIcCAMuCount.get(indx).getCount();
				} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprICcm5 += NonRegPenRemIcCAMuCount.get(indx).getCount();
				} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprICcm2 += NonRegPenRemIcCAMuCount.get(indx).getCount();
				} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprICcm += NonRegPenRemIcCAMuCount.get(indx).getCount();
				}

				headerCellNonRegPenIcCMMu.setCellValue(regPenRemICCMMu);
				headerCellNonRegPenIcCMMu.setCellStyle(style32);

				headerCellNonRegPenIcCMMu1.setCellValue(dnrprIccm15 == 0 ? "" : formatter.format(dnrprIccm15));
				headerCellNonRegPenIcCMMu1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu2.setCellValue(dnrprICcm11 == 0 ? "" : formatter.format(dnrprICcm11));
				headerCellNonRegPenIcCMMu2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu3.setCellValue(dnrprICcm7 == 0 ? "" : formatter.format(dnrprICcm7));
				headerCellNonRegPenIcCMMu3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu4.setCellValue(dnrprICcm5 == 0 ? "" : formatter.format(dnrprICcm5));
				headerCellNonRegPenIcCMMu4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu5.setCellValue(dnrprICcm2 == 0 ? "" : formatter.format(dnrprICcm2));
				headerCellNonRegPenIcCMMu5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu6.setCellValue(dnrprICcm == 0 ? "" : formatter.format(dnrprICcm));
				headerCellNonRegPenIcCMMu6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenIcCMMu7
						.setCellValue(formatter.format(dnrprIccm15 + dnrprICcm11 + dnrprICcm7 + dnrprICcm5 + dnrprICcm2 + dnrprICcm));
				headerCellNonRegPenIcCMMu7.setCellStyle(styleRighAlignICOTH);

//   						

			}

			// Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

			int dNonRegpenIcCAMUs15 = 0, dNonRegpenIcCAMUs11 = 0, dNonRegpenIcCAMUs7 = 0, dNonRegpenIcCAMUs5 = 0,
					dNonRegpenIcCAMUs2 = 0, dNonRegpenIcCAMUs = 0;
			String remarkNonRegPenIcCamsMUSub = "";

//   					++prorow;

			List<FinOppsModel> nonRegPenRemIcCAMUList=new ArrayList<>();
			
			for (int indx = 0; indx < NonRegPenRemIcCAMUList.size(); indx++) {

				if (!remarkNonRegPenIcCamsMUSub.equalsIgnoreCase(NonRegPenRemIcCAMUList.get(indx).getFinalRemark())) {
					if ((remarkNonRegPenIcCamsMUSub != null && !remarkNonRegPenIcCamsMUSub.equals(""))) {

						
						FinOppsModel nregModelpenCM = new FinOppsModel(remarkNonRegPenIcCamsMUSub, 
								String.valueOf(dNonRegpenIcCAMUs15),
								String.valueOf(dNonRegpenIcCAMUs11), 
								String.valueOf(dNonRegpenIcCAMUs7), 
								String.valueOf(dNonRegpenIcCAMUs5),
								String.valueOf(dNonRegpenIcCAMUs2), 
								String.valueOf(dNonRegpenIcCAMUs),
								String.valueOf(dNonRegpenIcCAMUs15
										+ dNonRegpenIcCAMUs11 + dNonRegpenIcCAMUs7 + dNonRegpenIcCAMUs5 + dNonRegpenIcCAMUs2 + dNonRegpenIcCAMUs));
						nonRegPenRemIcCAMUList.add(nregModelpenCM);

					}
						
					remarkNonRegPenIcCamsMUSub = NonRegPenRemIcCAMUList.get(indx).getFinalRemark();

					dNonRegpenIcCAMUs15 = 0;
					dNonRegpenIcCAMUs11 = 0;
					dNonRegpenIcCAMUs7 = 0;
					dNonRegpenIcCAMUs5 = 0;
					dNonRegpenIcCAMUs2 = 0;
					dNonRegpenIcCAMUs = 0;

				}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNonRegpenIcCAMUs15 += NonRegPenRemIcCAMUList.get(indx).getCount();
				} else if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNonRegpenIcCAMUs11 += NonRegPenRemIcCAMUList.get(indx).getCount();
				} else if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNonRegpenIcCAMUs7 += NonRegPenRemIcCAMUList.get(indx).getCount();
				} else if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNonRegpenIcCAMUs5 += NonRegPenRemIcCAMUList.get(indx).getCount();
				} else if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNonRegpenIcCAMUs2 += NonRegPenRemIcCAMUList.get(indx).getCount();
				} else if (NonRegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNonRegpenIcCAMUs += NonRegPenRemIcCAMUList.get(indx).getCount();
				}
			}
			
			FinOppsModel nregModelpenCM = new FinOppsModel(remarkNonRegPenIcCamsMUSub, 
					String.valueOf(dNonRegpenIcCAMUs15),
					String.valueOf(dNonRegpenIcCAMUs11), 
					String.valueOf(dNonRegpenIcCAMUs7), 
					String.valueOf(dNonRegpenIcCAMUs5),
					String.valueOf(dNonRegpenIcCAMUs2), 
					String.valueOf(dNonRegpenIcCAMUs),
					String.valueOf(dNonRegpenIcCAMUs15
							+ dNonRegpenIcCAMUs11 + dNonRegpenIcCAMUs7 + dNonRegpenIcCAMUs5 + dNonRegpenIcCAMUs2 + dNonRegpenIcCAMUs));
			nonRegPenRemIcCAMUList.add(nregModelpenCM);

			Collections.sort(nonRegPenRemIcCAMUList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});


			for (FinOppsModel model : nonRegPenRemIcCAMUList) {
				
				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenIcCAMUSub8 = rowHeadernros.createCell(7);


				headerCellNonRegPenIcCAMUSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenIcCAMUSub1.setCellStyle(style31);

				headerCellNonRegPenIcCAMUSub2.setCellValue(
						model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNonRegPenIcCAMUSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenIcCAMUSub3.setCellValue(
						model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenIcCAMUSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenIcCAMUSub4.setCellValue(
						model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenIcCAMUSub4.setCellStyle(styleRighAlign);
				
				headerCellNonRegPenIcCAMUSub5.setCellValue(
						model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenIcCAMUSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenIcCAMUSub6.setCellValue(
						model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenIcCAMUSub6.setCellStyle(styleRighAlign);

				headerCellNonRegPenIcCAMUSub7.setCellValue(
						model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenIcCAMUSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenIcCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenIcCAMUSub8.setCellStyle(styleRighAlign);

			}
		}

			//// ==========================================================================================================================

		// Non Regulatory Pending Reamrk ici CAMS - CHENNAI

		int dnrpricc15 = 0, dnrpricc11 = 0, dnrpricc7 = 0, dnrpricc5 = 0, drpricc2 = 0, drpricc = 0;
		String nonregPenRemCMCh = "CAMS - CHENNAI";

		if (NonRegPenRemIcCACHCount.size() > 0) {
			++prorow;
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcCACHCount.size(); indx++) {
				XSSFCell headerCellNonRegPenCMCh = rowHeaderpd.createCell(0);
				XSSFCell headerCellNonRegPenCMCh1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellNonRegPenCMCh2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellNonRegPenCMCh3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellNonRegPenCMCh4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellNonRegPenCMCh5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellNonRegPenCMCh6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellNonRegPenCMCh7 = rowHeaderpd.createCell(7);

//   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

				if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrpricc15 += NonRegPenRemIcCACHCount.get(indx).getCount();
				} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrpricc11 += NonRegPenRemIcCACHCount.get(indx).getCount();
				} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrpricc7 += NonRegPenRemIcCACHCount.get(indx).getCount();
				} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrpricc5 += NonRegPenRemIcCACHCount.get(indx).getCount();
				} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drpricc2 += NonRegPenRemIcCACHCount.get(indx).getCount();
				} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drpricc += NonRegPenRemIcCACHCount.get(indx).getCount();
				}

				headerCellNonRegPenCMCh.setCellValue(nonregPenRemCMCh);
				headerCellNonRegPenCMCh.setCellStyle(style32);

				headerCellNonRegPenCMCh1.setCellValue(dnrpricc15 == 0 ? "" :  formatter.format(dnrpricc15));
				headerCellNonRegPenCMCh1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh2.setCellValue(dnrpricc11 == 0 ? "" : formatter.format(dnrpricc11));
				headerCellNonRegPenCMCh2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh3.setCellValue(dnrpricc7 == 0 ? "" : formatter.format(dnrpricc7));
				headerCellNonRegPenCMCh3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh4.setCellValue(dnrpricc5 == 0 ? "" :  formatter.format(dnrpricc5));
				headerCellNonRegPenCMCh4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh5.setCellValue(drpricc2 == 0 ? "" :  formatter.format(drpricc2));
				headerCellNonRegPenCMCh5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh6.setCellValue(drpricc == 0 ? "" :  formatter.format(drpricc));
				headerCellNonRegPenCMCh6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenCMCh7
						.setCellValue(formatter.format(drpricc + dnrpricc11 + dnrpricc7 + dnrpricc5 + drpricc2 + drpricc));
				headerCellNonRegPenCMCh7.setCellStyle(styleRighAlignICOTH);
			}

			// Non Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

			int dNonRegpenIcCACHs15 = 0, dNonRegpenIcCACHs11 = 0, dNonRegpenIcCACHs7 = 0, dNonRegpenIcCACHs5 = 0,
					dNonRegpenIcCACHs2 = 0, dNonRegpenIcCACHs = 0;
			String NonRegPenRemICamsCheSub = "";
			
			List<FinOppsModel> nonRegPenRemIcCAChList=new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemIcCAChList.size(); indx++) {

				if (!NonRegPenRemICamsCheSub.equalsIgnoreCase(NonRegPenRemIcCAChList.get(indx).getFinalRemark())) {
					if ((NonRegPenRemICamsCheSub != null && !NonRegPenRemICamsCheSub.equals(""))) {
						
						
						FinOppsModel regModelIcCC = new FinOppsModel(NonRegPenRemICamsCheSub,
								String.valueOf(dNonRegpenIcCACHs15),
								String.valueOf(dNonRegpenIcCACHs11),
								String.valueOf(dNonRegpenIcCACHs7), 
								String.valueOf(dNonRegpenIcCACHs5),
								String.valueOf(dNonRegpenIcCACHs2),
								String.valueOf(dNonRegpenIcCACHs), 
								String.valueOf(dNonRegpenIcCACHs15
										+ dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7 + dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs));
						nonRegPenRemIcCAChList.add(regModelIcCC);

											}

					NonRegPenRemICamsCheSub = NonRegPenRemIcCAChList.get(indx).getFinalRemark();

					dNonRegpenIcCACHs15 = 0;
					dNonRegpenIcCACHs11 = 0;
					dNonRegpenIcCACHs7 = 0;
					dNonRegpenIcCACHs5 = 0;
					dNonRegpenIcCACHs2 = 0;
					dNonRegpenIcCACHs = 0;

				}

//   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNonRegpenIcCACHs15 += NonRegPenRemIcCAChList.get(indx).getCount();
				} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNonRegpenIcCACHs11 += NonRegPenRemIcCAChList.get(indx).getCount();
				} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNonRegpenIcCACHs7 += NonRegPenRemIcCAChList.get(indx).getCount();
				} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNonRegpenIcCACHs5 += NonRegPenRemIcCAChList.get(indx).getCount();
				} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNonRegpenIcCACHs2 += NonRegPenRemIcCAChList.get(indx).getCount();
				} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNonRegpenIcCACHs += NonRegPenRemIcCAChList.get(indx).getCount();
				}
			}
			
			FinOppsModel regModelIcCC = new FinOppsModel(NonRegPenRemICamsCheSub,
					String.valueOf(dNonRegpenIcCACHs15),
					String.valueOf(dNonRegpenIcCACHs11),
					String.valueOf(dNonRegpenIcCACHs7), 
					String.valueOf(dNonRegpenIcCACHs5),
					String.valueOf(dNonRegpenIcCACHs2),
					String.valueOf(dNonRegpenIcCACHs), 
					String.valueOf(dNonRegpenIcCACHs15
							+ dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7 + dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs));
			nonRegPenRemIcCAChList.add(regModelIcCC);
			

			Collections.sort(nonRegPenRemIcCAChList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemIcCAChList) {


				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenICCACHSub1.setCellValue(model.getRegChannelSubType());
				headerCellRegPenICCACHSub1.setCellStyle(style31);

				headerCellRegPenICCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellRegPenICCACHSub2.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellRegPenICCACHSub3.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellRegPenICCACHSub4.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellRegPenICCACHSub5.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellRegPenICCACHSub6.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellRegPenICCACHSub7.setCellStyle(styleRighAlign);

				headerCellRegPenICCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellRegPenICCACHSub8.setCellStyle(styleRighAlign);

			}

		}
		// ===========================================================================================================================
		

		// Non Regulatory - Pending Remark's (DGSL)

		int dnrpricdl15 = 0, dnrpricdl11 = 0, dnrpricdl7 = 0, dnrpricdl5 = 0, dnrpricdl2 = 0, dnrpricdl = 0;
		String nonRegPenRemDGCl = "DGSL";

		if (NonRegPenRemIcDGCLCount.size() > 0) {

			++prorow;

			XSSFRow rowHeaderpd3 = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcDGCLCount.size(); indx++) {
				XSSFCell headerCellNonRegPenDGCL = rowHeaderpd3.createCell(0);
				XSSFCell headerCellNonRegPenDGCL1 = rowHeaderpd3.createCell(1);
				XSSFCell headerCellNonRegPenDGCL2 = rowHeaderpd3.createCell(2);
				XSSFCell headerCellNonRegPenDGCL3 = rowHeaderpd3.createCell(3);
				XSSFCell headerCellNonRegPenDGCL4 = rowHeaderpd3.createCell(4);
				XSSFCell headerCellNonRegPenDGCL5 = rowHeaderpd3.createCell(5);
				XSSFCell headerCellNonRegPenDGCL6 = rowHeaderpd3.createCell(6);
				XSSFCell headerCellNonRegPenDGCL7 = rowHeaderpd3.createCell(7);

				if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrpricdl15 += NonRegPenRemIcDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrpricdl11 += NonRegPenRemIcDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrpricdl7 += NonRegPenRemIcDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrpricdl5 += NonRegPenRemIcDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrpricdl2 += NonRegPenRemIcDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrpricdl += NonRegPenRemIcDGCLCount.get(indx).getCount();
				}

				headerCellNonRegPenDGCL.setCellValue(nonRegPenRemDGCl);
				headerCellNonRegPenDGCL.setCellStyle(style32);

				headerCellNonRegPenDGCL1.setCellValue(dnrpricdl15 == 0 ? "" : formatter.format(dnrpricdl15));
				headerCellNonRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL2.setCellValue(dnrpricdl11 == 0 ? "" : formatter.format(dnrpricdl11));
				headerCellNonRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL3.setCellValue(dnrpricdl7 == 0 ? "" : formatter.format(dnrpricdl7));
				headerCellNonRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL4.setCellValue(dnrpricdl5 == 0 ? "" :  formatter.format(dnrpricdl5));
				headerCellNonRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL5.setCellValue(dnrpricdl2 == 0 ? "" :formatter.format(dnrpricdl2));
				headerCellNonRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL6.setCellValue(dnrpricdl == 0 ? "" : formatter.format(dnrpricdl));
				headerCellNonRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL7
						.setCellValue(dnrpricdl15 + dnrpricdl11 + dnrpricdl7 + dnrpricdl5 + dnrpricdl2 + dnrpricdl);
				headerCellNonRegPenDGCL7.setCellStyle(styleRighAlignICOTH);


			}

			// Non Regulatory - Pending Remark's ICICC Channel(DGCL) Subtype


			int dNRegpenIcDGCLs15 = 0, dNRegpenIcDGCLs11 = 0, dNRegpenIcDGCLs7 = 0, dNRegpenIcDGCLs5 = 0,
					dNRegpenIcDGCLs2 = 0, dNRegpenIcDGCLs = 0;
			String nonRegPenRemIcDGCL = "";
			
			List<FinOppsModel> nonRegPenRemarkIcDGCL = new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemIcDHCLList.size(); indx++) {

				if (!nonRegPenRemIcDGCL.equalsIgnoreCase(NonRegPenRemIcDHCLList.get(indx).getFinalRemark())) {
					if ((nonRegPenRemIcDGCL != null && !nonRegPenRemIcDGCL.equals(""))) {

						
						FinOppsModel nonRegModelPenDL = new FinOppsModel(nonRegPenRemIcDGCL,
								String.valueOf(dNRegpenIcDGCLs15),
								String.valueOf(dNRegpenIcDGCLs11), 
								String.valueOf(dNRegpenIcDGCLs7), 
								String.valueOf(dNRegpenIcDGCLs5),
								String.valueOf(dNRegpenIcDGCLs2), 
								String.valueOf(dNRegpenIcDGCLs), 
								String.valueOf(dNRegpenIcDGCLs15
										+ dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7 + dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs));
						nonRegPenRemarkIcDGCL.add(nonRegModelPenDL);
						
						
					}
					nonRegPenRemIcDGCL = NonRegPenRemIcDHCLList.get(indx).getFinalRemark();

					dNRegpenIcDGCLs15 = 0;
					dNRegpenIcDGCLs11 = 0;
					dNRegpenIcDGCLs7 = 0;
					dNRegpenIcDGCLs5 = 0;
					dNRegpenIcDGCLs2 = 0;
					dNRegpenIcDGCLs = 0;

				}

//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenIcDGCLs15 += NonRegPenRemIcDHCLList.get(indx).getCount();
				} else if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenIcDGCLs11 += NonRegPenRemIcDHCLList.get(indx).getCount();
				} else if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenIcDGCLs7 += NonRegPenRemIcDHCLList.get(indx).getCount();
				} else if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenIcDGCLs5 += NonRegPenRemIcDHCLList.get(indx).getCount();
				} else if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenIcDGCLs2 += NonRegPenRemIcDHCLList.get(indx).getCount();
				} else if (NonRegPenRemIcDHCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenIcDGCLs += NonRegPenRemIcDHCLList.get(indx).getCount();
				}
			}

			

			FinOppsModel nonRegModelPenDL = new FinOppsModel(nonRegPenRemIcDGCL,
					String.valueOf(dNRegpenIcDGCLs15),
					String.valueOf(dNRegpenIcDGCLs11), 
					String.valueOf(dNRegpenIcDGCLs7), 
					String.valueOf(dNRegpenIcDGCLs5),
					String.valueOf(dNRegpenIcDGCLs2), 
					String.valueOf(dNRegpenIcDGCLs), 
					String.valueOf(dNRegpenIcDGCLs15
							+ dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7 + dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs));
			nonRegPenRemarkIcDGCL.add(nonRegModelPenDL);
			

			Collections.sort(nonRegPenRemarkIcDGCL, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemarkIcDGCL) {
			

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenDGCLSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenICDGCLSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenICDGCLSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenICDGCLSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenICDGCLSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenICDGCLSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenICDGCLSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenICDGCLSub8 = rowHeadernros.createCell(7);

				headerCellNonRegPenDGCLSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenDGCLSub1.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNonRegPenICDGCLSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenICDGCLSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub4.setCellValue(model.getD7_10().equals("0") ? ""  : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenICDGCLSub4.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenICDGCLSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD2_4())));	
				headerCellNonRegPenICDGCLSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" :  formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenICDGCLSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenICDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenICDGCLSub8.setCellStyle(styleRighAlign);

			}

		}


		
//	=======================================================================================================================================	

		// Non Regulatory - Pending Remark's ICICI Channel (IPRU)

		int dnrpricip15 = 0, dnrpricip11 = 0, dnrpricip7 = 0, dnrpricip5 = 0, dnrpricip2 = 0, dnrpricip = 0;
		String NonregPenRemicip = "IPRU";

		if (NonRegPenRemIcIPRUCount.size() > 0) {
			++prorow;

			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcIPRUCount.size(); indx++) {

				XSSFCell headerCellNonRegPenicip = rowHeaderpd.createCell(0);
				XSSFCell headerCellNonRegPenicip1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellNonRegPenicip2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellNonRegPenicip3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellNonRegPenicip4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellNonRegPenicip5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellNonRegPenicip6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellNonRegPenicip7 = rowHeaderpd.createCell(7);

//   				 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//   				 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

				if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrpricip15 += NonRegPenRemIcIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrpricip11 += NonRegPenRemIcIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrpricip7 += NonRegPenRemIcIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrpricip5 += NonRegPenRemIcIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrpricip2 += NonRegPenRemIcIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrpricip += NonRegPenRemIcIPRUCount.get(indx).getCount();
				}

				headerCellNonRegPenicip.setCellValue(NonregPenRemicip);
				headerCellNonRegPenicip.setCellStyle(style32);

				headerCellNonRegPenicip1.setCellValue(dnrpricip15 == 0 ? "" : formatter.format(dnrpricip15));
				headerCellNonRegPenicip1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip2.setCellValue(dnrpricip11 == 0 ? "" :formatter.format(dnrpricip11));
				headerCellNonRegPenicip2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip3.setCellValue(dnrpricip7 == 0 ? "" :formatter.format(dnrpricip7));
				headerCellNonRegPenicip3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip4.setCellValue(dnrpricip5 == 0 ? "" : formatter.format(dnrpricip5));
				headerCellNonRegPenicip4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip5.setCellValue(dnrpricip2 == 0 ? "" :formatter.format(dnrpricip2));
				headerCellNonRegPenicip5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip6.setCellValue(dnrpricip == 0 ? "" : formatter.format(dnrpricip));
				headerCellNonRegPenicip6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenicip7
						.setCellValue(formatter.format(dnrpricip15 + dnrpricip11 + dnrpricip7 + dnrpricip5 + dnrpricip2 + dnrpricip));
				headerCellNonRegPenicip7.setCellStyle(styleRighAlignICOTH);
			}

			// Non Regulatory - Pending Remark's Icici (IPRU) Subtype

			int dnonRegpenicips15 = 0, dnonRegpenicips11 = 0, dnonRegpenicips7 = 0, dnonRegpenicips5 = 0,
					dnonRegpenicips2 = 0, dnonRegpenicips = 0;
			String nonRegPenRemicipSub = "";

			List<FinOppsModel> nonRegPenRemIcipruList=new ArrayList<>();
			for (int indx = 0; indx < NonRegPenRemIcipruList.size(); indx++) {

				if (!nonRegPenRemicipSub.equalsIgnoreCase(NonRegPenRemIcipruList.get(indx).getFinalRemark())) {
					if ((nonRegPenRemicipSub != null && !nonRegPenRemicipSub.equals(""))) {
						
						FinOppsModel regModelICIP = new FinOppsModel(nonRegPenRemicipSub,
								String.valueOf(dnonRegpenicips15),
								String.valueOf(dnonRegpenicips11),
								String.valueOf(dnonRegpenicips7), 
								String.valueOf(dnonRegpenicips5),
								String.valueOf(dnonRegpenicips2),
								String.valueOf(dnonRegpenicips), 
								String.valueOf(dnonRegpenicips15
										+ dnonRegpenicips11 + dnonRegpenicips7 + dnonRegpenicips5 + dnonRegpenicips2 + dnonRegpenicips));
						nonRegPenRemIcipruList.add(regModelICIP);

						
						
					}

					nonRegPenRemicipSub = NonRegPenRemIcipruList.get(indx).getFinalRemark();

					dnonRegpenicips15 = 0;
					dnonRegpenicips11 = 0;
					dnonRegpenicips7 = 0;
					dnonRegpenicips5 = 0;
					dnonRegpenicips2 = 0;
					dnonRegpenicips = 0;

				}

//   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnonRegpenicips15 += NonRegPenRemIcipruList.get(indx).getCount();
				} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnonRegpenicips11 += NonRegPenRemIcipruList.get(indx).getCount();
				} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnonRegpenicips7 += NonRegPenRemIcipruList.get(indx).getCount();
				} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnonRegpenicips5 += NonRegPenRemIcipruList.get(indx).getCount();
				} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnonRegpenicips2 += NonRegPenRemIcipruList.get(indx).getCount();
				} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnonRegpenicips += NonRegPenRemIcipruList.get(indx).getCount();
				}
			}
			
			FinOppsModel regModelICIP = new FinOppsModel(nonRegPenRemicipSub,
					String.valueOf(dnonRegpenicips15),
					String.valueOf(dnonRegpenicips11),
					String.valueOf(dnonRegpenicips7), 
					String.valueOf(dnonRegpenicips5),
					String.valueOf(dnonRegpenicips2),
					String.valueOf(dnonRegpenicips), 
					String.valueOf(dnonRegpenicips15
							+ dnonRegpenicips11 + dnonRegpenicips7 + dnonRegpenicips5 + dnonRegpenicips2 + dnonRegpenicips));
			nonRegPenRemIcipruList.add(regModelICIP);


			Collections.sort(nonRegPenRemIcipruList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemIcipruList) {

                XSSFRow rowHeaderpds = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenicip = rowHeaderpds.createCell(0);
				XSSFCell headerCellNonRegPenicip1 = rowHeaderpds.createCell(1);
				XSSFCell headerCellNonRegPenicip2 = rowHeaderpds.createCell(2);
				XSSFCell headerCellNonRegPenicip3 = rowHeaderpds.createCell(3);
				XSSFCell headerCellNonRegPenicip4 = rowHeaderpds.createCell(4);
				XSSFCell headerCellNonRegPenicip5 = rowHeaderpds.createCell(5);
				XSSFCell headerCellNonRegPenicip6 = rowHeaderpds.createCell(6);
				XSSFCell headerCellNonRegPenicip7 = rowHeaderpds.createCell(7);

				headerCellNonRegPenicip.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenicip.setCellStyle(style31);

				headerCellNonRegPenicip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
                headerCellNonRegPenicip1.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenicip2.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenicip3.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenicip4.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenicip5.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenicip6.setCellStyle(styleRighAlign);

				headerCellNonRegPenicip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenicip7.setCellStyle(styleRighAlign);

			}
		}
		
		// ===========================================================================================================================
		// Non Regulatory - Pending Remark's ICICI Channel (DATAMATICS)

		int dnrprICDa15 = 0, dnrprICDa11 = 0, dnrprICDa7 = 0, dnrprICDa5 = 0, dnrprICDa2 = 0, dnrprICDa = 0;
		String regPenRemICDa = "DATAMATICS";

		if (NonRegPenRemIcDaCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemIcDaCount.size(); indx++) {
				XSSFCell headerCellNonRegPenICda = rowHeaderpd9.createCell(0);
				XSSFCell headerCellNonRegPenICda1 = rowHeaderpd9.createCell(1);
				XSSFCell headerCellNonRegPenICda2 = rowHeaderpd9.createCell(2);
				XSSFCell headerCellNonRegPenICda3 = rowHeaderpd9.createCell(3);
				XSSFCell headerCellNonRegPenICda4 = rowHeaderpd9.createCell(4);
				XSSFCell headerCellNonRegPenICda5 = rowHeaderpd9.createCell(5);
				XSSFCell headerCellNonRegPenICda6 = rowHeaderpd9.createCell(6);
				XSSFCell headerCellNonRegPenICda7 = rowHeaderpd9.createCell(7);

//										 //System.out.println("Ageing value: " + NonRegPenRemIcDaCount.get(indx).getCount());
//										 //System.out.println("Ageing value: " + NonRegPenRemIcDaCount.get(indx).getAgeing());

				if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprICDa15 += NonRegPenRemIcDaCount.get(indx).getCount();
				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprICDa11 += NonRegPenRemIcDaCount.get(indx).getCount();
				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

					dnrprICDa7 += NonRegPenRemIcDaCount.get(indx).getCount();
				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprICDa5 += NonRegPenRemIcDaCount.get(indx).getCount();
				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprICDa2 += NonRegPenRemIcDaCount.get(indx).getCount();
				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprICDa += NonRegPenRemIcDaCount.get(indx).getCount();
				}

				headerCellNonRegPenICda.setCellValue(regPenRemICDa);
				headerCellNonRegPenICda.setCellStyle(style32);

				headerCellNonRegPenICda1.setCellValue(dnrprICDa15 == 0 ? "" :formatter.format(dnrprICDa15));
				headerCellNonRegPenICda1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda2.setCellValue(dnrprICDa11 == 0 ? "" : formatter.format(dnrprICDa11));
				headerCellNonRegPenICda2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda3.setCellValue(dnrprICDa7 == 0 ? "" : formatter.format(dnrprICDa7));
				headerCellNonRegPenICda3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda4.setCellValue(dnrprICDa5 == 0 ? "" : formatter.format(dnrprICDa5));
				headerCellNonRegPenICda4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda5.setCellValue(dnrprICDa2 == 0 ? "" : formatter.format(dnrprICDa2));
				headerCellNonRegPenICda5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda6.setCellValue(dnrprICDa == 0 ? "" :  formatter.format(dnrprICDa));
				headerCellNonRegPenICda6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenICda7
						.setCellValue(formatter.format(dnrprICDa15 + dnrprICDa11 + dnrprICDa7 + dnrprICDa5 + dnrprICDa2 + dnrprICDa));
				headerCellNonRegPenICda7.setCellStyle(styleRighAlignICOTH);

			}

			// Non Regulatory - Pending Remark's (Datamatics) Subtype ICIC 


			int dNRegpenICdas15 = 0, dNRegpenICdas11 = 0, dNRegpenICdas7 = 0, dNRegpenICdas5 = 0, dNRegpenICdas2 = 0,
					dNRegpenICdas = 0;
			String remNonRegPendaSub = "";
			
			List<FinOppsModel> remNRegRemIcdaList = new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemIcDaList.size(); indx++) {

				if (!remNonRegPendaSub.equalsIgnoreCase(NonRegPenRemIcDaList.get(indx).getFinalRemark())) {
					if ((remNonRegPendaSub != null && !remNonRegPendaSub.equals(""))) {
						
						
						FinOppsModel regModelPenda = new FinOppsModel(remNonRegPendaSub, 
								String.valueOf(dNRegpenICdas15),
								String.valueOf(dNRegpenICdas11), 
								String.valueOf(dNRegpenICdas7), 
								String.valueOf(dNRegpenICdas5),
								String.valueOf(dNRegpenICdas2),
								String.valueOf(dNRegpenICdas),
								String.valueOf(dNRegpenICdas15
										+ dNRegpenICdas11 + dNRegpenICdas7 + dNRegpenICdas5 + dNRegpenICdas2 + dNRegpenICdas));
						remNRegRemIcdaList.add(regModelPenda);

					}
						
					remNonRegPendaSub = NonRegPenRemIcDaList.get(indx).getFinalRemark();

					dNRegpenICdas15 = 0;
					dNRegpenICdas11 = 0;
					dNRegpenICdas7 = 0;
					dNRegpenICdas5 = 0;
					dNRegpenICdas2 = 0;
					dNRegpenICdas = 0;

				}

//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenICdas15 += NonRegPenRemIcDaList.get(indx).getCount();
				} else if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenICdas11 += NonRegPenRemIcDaList.get(indx).getCount();
				} else if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenICdas7 += NonRegPenRemIcDaList.get(indx).getCount();
				} else if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenICdas5 += NonRegPenRemIcDaList.get(indx).getCount();
				} else if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenICdas2 += NonRegPenRemIcDaList.get(indx).getCount();
				} else if (NonRegPenRemIcDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenICdas += NonRegPenRemIcDaList.get(indx).getCount();
				}
			}
			
			FinOppsModel regModelPenda = new FinOppsModel(remNonRegPendaSub, 
					String.valueOf(dNRegpenICdas15),
					String.valueOf(dNRegpenICdas11), 
					String.valueOf(dNRegpenICdas7), 
					String.valueOf(dNRegpenICdas5),
					String.valueOf(dNRegpenICdas2),
					String.valueOf(dNRegpenICdas),
					String.valueOf(dNRegpenICdas15
							+ dNRegpenICdas11 + dNRegpenICdas7 + dNRegpenICdas5 + dNRegpenICdas2 + dNRegpenICdas));
			remNRegRemIcdaList.add(regModelPenda);

			
			Collections.sort(remNRegRemIcdaList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : remNRegRemIcdaList) {



				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

				headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
				headerCellRegPenOthda.setCellStyle(style31);

				headerCellRegPenOthda1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellRegPenOthda1.setCellStyle(styleRighAlign);

				headerCellRegPenOthda2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
				headerCellRegPenOthda2.setCellStyle(styleRighAlign);

				headerCellRegPenOthda3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellRegPenOthda3.setCellStyle(styleRighAlign);

				headerCellRegPenOthda4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellRegPenOthda4.setCellStyle(styleRighAlign);

				headerCellRegPenOthda5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellRegPenOthda5.setCellStyle(styleRighAlign);

				headerCellRegPenOthda6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellRegPenOthda6.setCellStyle(styleRighAlign);

				headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellRegPenOthda7.setCellStyle(styleRighAlign);

			}
		}

//===============================================================================================================================


		// Non Regulatory pending remark Other channel count

		int dnrpoc15 = 0, dnrpoc11 = 0, dnrpoc7 = 0, dnrpoc5 = 0, dnrpoc2 = 0, dnrpoc1 = 0;
		String nrpheading = "Other Channel";

		for (int indx = 0; indx < NonRegOthCount.size(); indx++) {

			if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrpoc15 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrpoc11 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dnrpoc7 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dnrpoc5 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpoc2 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpoc1 += NonRegOthCount.get(indx).getCount();

			}
		}

		XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
		XSSFCell headerCellnrpoc = rowHeaderpv.createCell(0);
		XSSFCell headerCellnrpoc1 = rowHeaderpv.createCell(1);
		XSSFCell headerCellnrpoc2 = rowHeaderpv.createCell(2);
		XSSFCell headerCellnrpoc3 = rowHeaderpv.createCell(3);
		XSSFCell headerCellnrpoc4 = rowHeaderpv.createCell(4);
		XSSFCell headerCellnrpoc5 = rowHeaderpv.createCell(5);
		XSSFCell headerCellnrpoc6 = rowHeaderpv.createCell(6);
		XSSFCell headerCellnrpoc7 = rowHeaderpv.createCell(7);

		headerCellnrpoc.setCellValue(nrpheading);
		headerCellnrpoc.setCellStyle(style32);

		headerCellnrpoc1.setCellValue(dnrpoc15 == 0 ? "" :formatter.format(dnrpoc15));
		headerCellnrpoc1.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc2.setCellValue(dnrpoc11 == 0 ? "" : formatter.format(dnrpoc11));
		headerCellnrpoc2.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc3.setCellValue(dnrpoc7 == 0 ? "" : formatter.format(dnrpoc7));
		headerCellnrpoc3.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc4.setCellValue(dnrpoc5 == 0 ? "" : formatter.format(dnrpoc5));
		headerCellnrpoc4.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc5.setCellValue(dnrpoc2 == 0 ? "" :  formatter.format(dnrpoc2));
		headerCellnrpoc5.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc6.setCellValue(dnrpoc1 == 0 ? "" : formatter.format(dnrpoc1));
		headerCellnrpoc6.setCellStyle(styleRighAlignICOTH);

		headerCellnrpoc7.setCellValue(formatter.format(dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1));
		headerCellnrpoc7.setCellStyle(styleRighAlignICOTH);
		// ===========================================================================================================================
				// NOn Regulatory - Pending Remark's Other Channel (Prodata mumbai)

				int dnrprOthpm15 = 0, dnrprOthpm11 = 0, dnrprOthpm7 = 0, dnrprOthpm5 = 0, dnrprOthpm2 = 0, dnrprOthpm = 0;
				String nonregPenRemOthPM = "PRODATA - MUMBAI";

				if (NonRegPenRemOthPDMuCount.size() > 0) {
					++prorow;

					for (int indx = 0; indx < NonRegPenRemOthPDMuCount.size(); indx++) {
						XSSFRow rowHeaderpd = sheet1.createRow(prorow);
						XSSFCell headerCellNonRegPenOthPRMU = rowHeaderpd.createCell(0);
						XSSFCell headerCellNonRegPenOthPRMU1 = rowHeaderpd.createCell(1);
						XSSFCell headerCellNonRegPenOthPRMU2 = rowHeaderpd.createCell(2);
						XSSFCell headerCellNonRegPenOthPRMU3 = rowHeaderpd.createCell(3);
						XSSFCell headerCellNonRegPenOthPRMU4 = rowHeaderpd.createCell(4);
						XSSFCell headerCellNonRegPenOthPRMU5 = rowHeaderpd.createCell(5);
						XSSFCell headerCellNonRegPenOthPRMU6 = rowHeaderpd.createCell(6);
						XSSFCell headerCellNonRegPenOthPRMU7 = rowHeaderpd.createCell(7);

						// //System.out.println("Ageing value: " +
						// RegPenRemOthCACHCount.get(indx).getCount());
//		   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

						if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dnrprOthpm15 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dnrprOthpm11 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dnrprOthpm7 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dnrprOthpm5 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dnrprOthpm2 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dnrprOthpm += NonRegPenRemOthPDMuCount.get(indx).getCount();
						}

						headerCellNonRegPenOthPRMU.setCellValue(nonregPenRemOthPM);
						headerCellNonRegPenOthPRMU.setCellStyle(style32);

						headerCellNonRegPenOthPRMU1.setCellValue(dnrprOthpm15 == 0 ? "" : formatter.format(dnrprOthpm15));
						headerCellNonRegPenOthPRMU1.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU2.setCellValue(dnrprOthpm11 == 0 ? "" : formatter.format(dnrprOthpm11));
						headerCellNonRegPenOthPRMU2.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU3.setCellValue(dnrprOthpm7 == 0 ? "" : formatter.format(dnrprOthpm7));
						headerCellNonRegPenOthPRMU3.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU4.setCellValue(dnrprOthpm5 == 0 ? "" : formatter.format(dnrprOthpm5));
						headerCellNonRegPenOthPRMU4.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU5.setCellValue(dnrprOthpm2 == 0 ? "" : formatter.format(dnrprOthpm2));
						headerCellNonRegPenOthPRMU5.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU6.setCellValue(dnrprOthpm == 0 ? "" : formatter.format(dnrprOthpm));
						headerCellNonRegPenOthPRMU6.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU7.setCellValue(formatter.format(
								dnrprOthpm15 + dnrprOthpm11 + dnrprOthpm7 + dnrprOthpm5 + dnrprOthpm2 + dnrprOthpm));
						headerCellNonRegPenOthPRMU7.setCellStyle(styleRighAlignICOTH);

					}

					// Regulatory - Pending Remark's (Prodata Mumbai) Subtype

//		   		

					int dNRegpenOthPRMUs15 = 0, dNRegpenOthPRMUs11 = 0, dNRegpenOthPRMUs7 = 0, dNRegpenOthPRMUs5 = 0,
							dNRegpenOthPRMUs2 = 0, dNRegpenOthPRMUs = 0;
					String nonRegPenOthPRMUSub = "";

					List<FinOppsModel> nonRegPenRemOthPDMuList=new ArrayList<>();
					
					for (int indx = 0; indx < NonRegPenRemOthPDMuList.size(); indx++) {

						if (!nonRegPenOthPRMUSub.equalsIgnoreCase(NonRegPenRemOthPDMuList.get(indx).getFinalRemark())) {
							if ((nonRegPenOthPRMUSub != null && !nonRegPenOthPRMUSub.equals(""))) {
								
								
								FinOppsModel nonRegModelOthPMU = new FinOppsModel(nonRegPenOthPRMUSub,
										String.valueOf(dNRegpenOthPRMUs15),
										String.valueOf(dNRegpenOthPRMUs11),
										String.valueOf(dNRegpenOthPRMUs7), 
										String.valueOf(dNRegpenOthPRMUs5),
										String.valueOf(dNRegpenOthPRMUs2),
										String.valueOf(dNRegpenOthPRMUs), 
										String.valueOf(dNRegpenOthPRMUs15
												+ dNRegpenOthPRMUs11 + dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs));
								nonRegPenRemOthPDMuList.add(nonRegModelOthPMU);

												}

							nonRegPenOthPRMUSub = NonRegPenRemOthPDMuList.get(indx).getFinalRemark();

							dNRegpenOthPRMUs15 = 0;
							dNRegpenOthPRMUs11 = 0;
							dNRegpenOthPRMUs7 = 0;
							dNRegpenOthPRMUs5 = 0;
							dNRegpenOthPRMUs2 = 0;
							dNRegpenOthPRMUs = 0;

						}

//		   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

						if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dNRegpenOthPRMUs15 += NonRegPenRemOthPDMuList.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dNRegpenOthPRMUs11 += NonRegPenRemOthPDMuList.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dNRegpenOthPRMUs7 += NonRegPenRemOthPDMuList.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dNRegpenOthPRMUs5 += NonRegPenRemOthPDMuList.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dNRegpenOthPRMUs2 += NonRegPenRemOthPDMuList.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dNRegpenOthPRMUs += NonRegPenRemOthPDMuList.get(indx).getCount();
						}
					}

					
					
					FinOppsModel nonRegModelOthPMU = new FinOppsModel(nonRegPenOthPRMUSub,
							String.valueOf(dNRegpenOthPRMUs15),
							String.valueOf(dNRegpenOthPRMUs11),
							String.valueOf(dNRegpenOthPRMUs7), 
							String.valueOf(dNRegpenOthPRMUs5),
							String.valueOf(dNRegpenOthPRMUs2),
							String.valueOf(dNRegpenOthPRMUs), 
							String.valueOf(dNRegpenOthPRMUs15
									+ dNRegpenOthPRMUs11 + dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs));
					nonRegPenRemOthPDMuList.add(nonRegModelOthPMU);

					Collections.sort(nonRegPenRemOthPDMuList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenRemOthPDMuList) {

			
						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellNonRegPenOthPRMUSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellNonRegPenOthPRMUSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellNonRegPenOthPRMUSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellNonRegPenOthPRMUSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellNonRegPenOthPRMUSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellNonRegPenOthPRMUSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellNonRegPenOthPRMUSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellNonRegPenOthPRMUSub8 = rowHeadernros.createCell(7);

						headerCellNonRegPenOthPRMUSub1.setCellValue(model.getRegChannelSubType());
						headerCellNonRegPenOthPRMUSub1.setCellStyle(style31);

						headerCellNonRegPenOthPRMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
						headerCellNonRegPenOthPRMUSub2.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
						headerCellNonRegPenOthPRMUSub3.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
						headerCellNonRegPenOthPRMUSub4.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
						headerCellNonRegPenOthPRMUSub5.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
						headerCellNonRegPenOthPRMUSub6.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
						headerCellNonRegPenOthPRMUSub7.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
						headerCellNonRegPenOthPRMUSub8.setCellStyle(styleRighAlign);

					}
				}

	//==============================================================================================================================
				// Non Regulatory - Pending Remark's Other Channel(PRODATA - CHENNAI)

				int dnrprothpc15 = 0, dnrprothpc11 = 0, dnrprothpc7 = 0, dnrprothpc5 = 0, dnrprothpc2 = 0, dnrprothpc = 0;
				String nonRegPenRemOthPDCh = "PRODATA-CHENNAI";
				if (NonRegPenRemOthPDCHCount.size() > 0) {
					prorow++;

					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

					for (int indx = 0; indx < NonRegPenRemOthPDCHCount.size(); indx++) {
						XSSFCell headerCellNonRegPenOthPDCh = rowHeaderpd.createCell(0);
						XSSFCell headerCellNonRegPenOthPDCh1 = rowHeaderpd.createCell(1);
						XSSFCell headerCellNonRegPenOthPDCh2 = rowHeaderpd.createCell(2);
						XSSFCell headerCellNonRegPenOthPDCh3 = rowHeaderpd.createCell(3);
						XSSFCell headerCellNonRegPenOthPDCh4 = rowHeaderpd.createCell(4);
						XSSFCell headerCellNonRegPenOthPDCh5 = rowHeaderpd.createCell(5);
						XSSFCell headerCellNonRegPenOthPDCh6 = rowHeaderpd.createCell(6);
						XSSFCell headerCellNonRegPenOthPDCh7 = rowHeaderpd.createCell(7);

//					 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getAgeing());

						if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dnrprothpc15 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dnrprothpc11 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dnrprothpc7 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dnrprothpc5 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dnrprothpc2 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dnrprothpc += NonRegPenRemOthPDCHCount.get(indx).getCount();
						}

						headerCellNonRegPenOthPDCh.setCellValue(nonRegPenRemOthPDCh);
						headerCellNonRegPenOthPDCh.setCellStyle(style32);

						headerCellNonRegPenOthPDCh1.setCellValue(dnrprothpc15 == 0 ? "" : formatter.format(dnrprothpc15));
						headerCellNonRegPenOthPDCh1.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh2.setCellValue(dnrprothpc11 == 0 ? "" : formatter.format(dnrprothpc11));
						headerCellNonRegPenOthPDCh2.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh3.setCellValue(dnrprothpc7 == 0 ? "" : formatter.format(dnrprothpc7));
						headerCellNonRegPenOthPDCh3.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh4.setCellValue(dnrprothpc5 == 0 ? "" :formatter.format(dnrprothpc5));
						headerCellNonRegPenOthPDCh4.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh5.setCellValue(dnrprothpc2 == 0 ? "" : formatter.format(dnrprothpc2));
						headerCellNonRegPenOthPDCh5.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh6.setCellValue(dnrprothpc == 0 ? "" : formatter.format(dnrprothpc));
						headerCellNonRegPenOthPDCh6.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh7.setCellValue(formatter.format(
								dnrprothpc15 + dnrprothpc11 + dnrprothpc7 + dnrprothpc5 + dnrprothpc2 + dnrprothpc));
						headerCellNonRegPenOthPDCh7.setCellStyle(styleRighAlignICOTH);

					}

					// Non Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

					int dNRegpenOthPDCHs15 = 0, dNRegpenOthPDCHs11 = 0, dNRegpenOthPDCHs7 = 0, dNRegpenOthPDCHs5 = 0,
							dNRegpenOthPDCHs2 = 0, dNRegpenOthPDCHs = 0;
					String nonRegPenOthproCheSub = "";

					List<FinOppsModel> nonRegPenRemOthPDChlist =new ArrayList<>();
					
					
					for (int indx = 0; indx < NonRegPenRemOthPDChList.size(); indx++) {
						
					 if (!nonRegPenOthproCheSub.equalsIgnoreCase(NonRegPenRemOthPDChList.get(indx).getFinalRemark())) {
							if ((nonRegPenOthproCheSub != null && !nonRegPenOthproCheSub.equals(""))) {
								
								
								FinOppsModel nonRegModelOthPC = new FinOppsModel(nonRegPenOthproCheSub,
										String.valueOf(dNRegpenOthPDCHs15),
										String.valueOf(dNRegpenOthPDCHs11),
										String.valueOf(dNRegpenOthPDCHs7), 
										String.valueOf(dNRegpenOthPDCHs5),
										String.valueOf(dNRegpenOthPDCHs2),
										String.valueOf(dNRegpenOthPDCHs), 
										String.valueOf(dNRegpenOthPDCHs15
												+ dNRegpenOthPDCHs11 + dNRegpenOthPDCHs7 + dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs));
								nonRegPenRemOthPDChlist.add(nonRegModelOthPC);

													}

							nonRegPenOthproCheSub = NonRegPenRemOthPDChList.get(indx).getFinalRemark();

							dNRegpenOthPDCHs15 = 0;
							dNRegpenOthPDCHs11 = 0;
							dNRegpenOthPDCHs7 = 0;
							dNRegpenOthPDCHs5 = 0;
							dNRegpenOthPDCHs2 = 0;
							dNRegpenOthPDCHs = 0;

						}

//		   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

						if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dNRegpenOthPDCHs15 += NonRegPenRemOthPDChList.get(indx).getCount();
						} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dNRegpenOthPDCHs11 += NonRegPenRemOthPDChList.get(indx).getCount();
						} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dNRegpenOthPDCHs7 += NonRegPenRemOthPDChList.get(indx).getCount();
						} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dNRegpenOthPDCHs5 += NonRegPenRemOthPDChList.get(indx).getCount();
						} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dNRegpenOthPDCHs2 += NonRegPenRemOthPDChList.get(indx).getCount();
						} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dNRegpenOthPDCHs += NonRegPenRemOthPDChList.get(indx).getCount();
						}
					}
					
					FinOppsModel nonRegModelOthPC = new FinOppsModel(nonRegPenOthproCheSub,
							String.valueOf(dNRegpenOthPDCHs15),
							String.valueOf(dNRegpenOthPDCHs11),
							String.valueOf(dNRegpenOthPDCHs7), 
							String.valueOf(dNRegpenOthPDCHs5),
							String.valueOf(dNRegpenOthPDCHs2),
							String.valueOf(dNRegpenOthPDCHs), 
							String.valueOf(dNRegpenOthPDCHs15
									+ dNRegpenOthPDCHs11 + dNRegpenOthPDCHs7 + dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs));
					nonRegPenRemOthPDChlist.add(nonRegModelOthPC);
					
					Collections.sort(nonRegPenRemOthPDChlist, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenRemOthPDChlist) {


						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellNonRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellNonRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellNonRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellNonRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellNonRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellNonRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellNonRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellNonRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

						headerCellNonRegPenOthPDCHSub1.setCellValue(model.getRegChannelSubType());
						headerCellNonRegPenOthPDCHSub1.setCellStyle(style31);

						headerCellNonRegPenOthPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
						headerCellNonRegPenOthPDCHSub2.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
						headerCellNonRegPenOthPDCHSub3.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
						headerCellNonRegPenOthPDCHSub4.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
						headerCellNonRegPenOthPDCHSub5.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
						headerCellNonRegPenOthPDCHSub6.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
						headerCellNonRegPenOthPDCHSub7.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
						headerCellNonRegPenOthPDCHSub8.setCellStyle(styleRighAlign);
					}
				}
			
		
//==============================================================================================================================

		// Non Regulatory - Pending Remark's Other Channel (Cams- MUMBAI)

		int dnrprOthcm15 = 0, dnrprOthcm11 = 0, dnrprOthcm7 = 0, dnrprOthcm5 = 0, dnrprOthcm2 = 0, dnrprOthcm = 0;
		String regPenRemOthCMMu = "CAMS - MUMBAI";

		if (NonRegPenRemOthCAMUCount.size() > 0) {
			++prorow;

			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemOthCAMUCount.size(); indx++) {
				XSSFCell headerCellNonRegPenOthCMMu = rowHeaderpd.createCell(0);
				XSSFCell headerCellNonRegPenOthCMMu1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellNonRegPenOthCMMu2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellNonRegPenOthCMMu3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellNonRegPenOthCMMu4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellNonRegPenOthCMMu5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellNonRegPenOthCMMu6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellNonRegPenOthCMMu7 = rowHeaderpd.createCell(7);

//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

				if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprOthcm15 += NonRegPenRemOthCAMUCount.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprOthcm11 += NonRegPenRemOthCAMUCount.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
					dnrprOthcm7 += NonRegPenRemOthCAMUCount.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprOthcm5 += NonRegPenRemOthCAMUCount.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprOthcm2 += NonRegPenRemOthCAMUCount.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprOthcm += NonRegPenRemOthCAMUCount.get(indx).getCount();
				}

				headerCellNonRegPenOthCMMu.setCellValue(regPenRemOthCMMu);
				headerCellNonRegPenOthCMMu.setCellStyle(style32);

				headerCellNonRegPenOthCMMu1.setCellValue(dnrprOthcm15 == 0 ? "" : formatter.format(dnrprOthcm15));
				headerCellNonRegPenOthCMMu1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu2.setCellValue(dnrprOthcm11 == 0 ? "" :formatter.format(dnrprOthcm11));
				headerCellNonRegPenOthCMMu2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu3.setCellValue(dnrprOthcm7 == 0 ? "" : formatter.format(dnrprOthcm7));
				headerCellNonRegPenOthCMMu3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu4.setCellValue(dnrprOthcm5 == 0 ? "" : formatter.format(dnrprOthcm5));
				headerCellNonRegPenOthCMMu4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu5.setCellValue(dnrprOthcm2 == 0 ? "" : formatter.format(dnrprOthcm2));
				headerCellNonRegPenOthCMMu5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu6.setCellValue(dnrprOthcm == 0 ? "" : formatter.format(dnrprOthcm));
				headerCellNonRegPenOthCMMu6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMMu7.setCellValue(
						formatter.format(dnrprOthcm15 + dnrprOthcm11 + dnrprOthcm7 + dnrprOthcm5 + dnrprOthcm2 + dnrprOthcm));
				headerCellNonRegPenOthCMMu7.setCellStyle(styleRighAlignICOTH);
			}

			// Non Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

			int dNRegpenOthCAMUs15 = 0, dNRegpenOthCAMUs11 = 0, dNRegpenOthCAMUs7 = 0, dNRegpenOthCAMUs5 = 0,
					dNRegpenOthCAMUs2 = 0, dNRegpenOthCAMUs = 0;
			String NonRegPenOthCamsMUSub = "";

   						List<FinOppsModel> nonRegPenRemOthCAMU = new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemOthCAMUList.size(); indx++) {

				if (!NonRegPenOthCamsMUSub.equalsIgnoreCase(NonRegPenRemOthCAMUList.get(indx).getFinalRemark())) {
					if ((NonRegPenOthCamsMUSub != null && !NonRegPenOthCamsMUSub.equals(""))) {
						
						
						
						FinOppsModel nonregModelOthCM= new FinOppsModel(NonRegPenOthCamsMUSub,
								String.valueOf(dNRegpenOthCAMUs15),
								String.valueOf(dNRegpenOthCAMUs11),
								String.valueOf(dNRegpenOthCAMUs7), 
								String.valueOf(dNRegpenOthCAMUs5),
								String.valueOf(dNRegpenOthCAMUs2),
								String.valueOf(dNRegpenOthCAMUs), 
								String.valueOf(dNRegpenOthCAMUs15
										+ dNRegpenOthCAMUs11 + dNRegpenOthCAMUs7 + dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs));
						nonRegPenRemOthCAMU.add(nonregModelOthCM);


										}

					NonRegPenOthCamsMUSub = NonRegPenRemOthCAMUList.get(indx).getFinalRemark();

					dNRegpenOthCAMUs15 = 0;
					dNRegpenOthCAMUs11 = 0;
					dNRegpenOthCAMUs7 = 0;
					dNRegpenOthCAMUs5 = 0;
					dNRegpenOthCAMUs2 = 0;
					dNRegpenOthCAMUs = 0;

				}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenOthCAMUs15 += NonRegPenRemOthCAMUList.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenOthCAMUs11 += NonRegPenRemOthCAMUList.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenOthCAMUs7 += NonRegPenRemOthCAMUList.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenOthCAMUs5 += NonRegPenRemOthCAMUList.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenOthCAMUs2 += NonRegPenRemOthCAMUList.get(indx).getCount();
				} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenOthCAMUs += NonRegPenRemOthCAMUList.get(indx).getCount();
				}
			}
			
			FinOppsModel nonregModelOthCM= new FinOppsModel(NonRegPenOthCamsMUSub,
					String.valueOf(dNRegpenOthCAMUs15),
					String.valueOf(dNRegpenOthCAMUs11),
					String.valueOf(dNRegpenOthCAMUs7), 
					String.valueOf(dNRegpenOthCAMUs5),
					String.valueOf(dNRegpenOthCAMUs2),
					String.valueOf(dNRegpenOthCAMUs), 
					String.valueOf(dNRegpenOthCAMUs15
							+ dNRegpenOthCAMUs11 + dNRegpenOthCAMUs7 + dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs));
			nonRegPenRemOthCAMU.add(nonregModelOthCM);
			
			Collections.sort(nonRegPenRemOthCAMU, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemOthCAMU) {


				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

				headerCellNonRegPenOthCAMUSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenOthCAMUSub1.setCellStyle(style31);

				headerCellNonRegPenOthCAMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNonRegPenOthCAMUSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenOthCAMUSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenOthCAMUSub4.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenOthCAMUSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenOthCAMUSub6.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenOthCAMUSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenOthCAMUSub8.setCellStyle(styleRighAlign);
			}
		}
//  		// ===========================================================================================================================
		// NOn Regulatory - Pending Remark's Other Channel (CAMS - CHENNAI)

		int dnrprOthcc15 = 0, dnrprOthcc11 = 0, dnrprOthcc7 = 0, dnrprOthcc5 = 0, dnrprOthcc2 = 0, dnrprOthcc = 0;
		String nonregPenRemOthCMCh = "CAMS - CHENNAI";

		if (NonRegPenRemOthCACHCount.size() > 0) {
			prorow++;
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemOthCACHCount.size(); indx++) {
				XSSFCell headerCellNonRegPenOthCMCh = rowHeaderpd.createCell(0);
				XSSFCell headerCellNonRegPenOthCMCh1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellNonRegPenOthCMCh2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellNonRegPenOthCMCh3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellNonRegPenOthCMCh4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellNonRegPenOthCMCh5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellNonRegPenOthCMCh6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellNonRegPenOthCMCh7 = rowHeaderpd.createCell(7);

				// //System.out.println("Ageing value: " +
				// RegPenRemOthCACHCount.get(indx).getCount());
//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

				if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprOthcc15 += NonRegPenRemOthCACHCount.get(indx).getCount();
				} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprOthcc11 += NonRegPenRemOthCACHCount.get(indx).getCount();
				} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrprOthcc7 += NonRegPenRemOthCACHCount.get(indx).getCount();
				} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprOthcc5 += NonRegPenRemOthCACHCount.get(indx).getCount();
				} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprOthcc2 += NonRegPenRemOthCACHCount.get(indx).getCount();
				} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprOthcc += NonRegPenRemOthCACHCount.get(indx).getCount();
				}

				headerCellNonRegPenOthCMCh.setCellValue(nonregPenRemOthCMCh);
				headerCellNonRegPenOthCMCh.setCellStyle(style32);

				headerCellNonRegPenOthCMCh1.setCellValue(dnrprOthcc15 == 0 ? "" : formatter.format(dnrprOthcc15));
				headerCellNonRegPenOthCMCh1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh2.setCellValue(dnrprOthcc11 == 0 ? "" : formatter.format(dnrprOthcc11));
				headerCellNonRegPenOthCMCh2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh3.setCellValue(dnrprOthcc7 == 0 ? "" : formatter.format(dnrprOthcc7));
				headerCellNonRegPenOthCMCh3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh4.setCellValue(dnrprOthcc5 == 0 ? "" : formatter.format(dnrprOthcc5));
				headerCellNonRegPenOthCMCh4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh5.setCellValue(dnrprOthcc2 == 0 ? "" : formatter.format(dnrprOthcc2));
				headerCellNonRegPenOthCMCh5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh6.setCellValue(dnrprOthcc == 0 ? "" : formatter.format(dnrprOthcc));
				headerCellNonRegPenOthCMCh6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenOthCMCh7.setCellValue(formatter.format(
						dnrprOthcc15 + dnrprOthcc11 + dnrprOthcc7 + dnrprOthcc5 + dnrprOthcc2 + dnrprOthcc));
				headerCellNonRegPenOthCMCh7.setCellStyle(styleRighAlignICOTH);

			}

			// Regulatory - Pending Remark's (Cams Chenni) Subtype

//   		

			int dNRegpenOthCACHs15 = 0, dNRegpenOthCACHs11 = 0, dNRegpenOthCACHs7 = 0, dNRegpenOthCACHs5 = 0,
					dNRegpenOthCACHs2 = 0, dNRegpenOthCACHs = 0;
			String nonRegPenOthCamsCheSub = "";
			
			List<FinOppsModel> nonRegPenRemOthCAChList=new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemOthCAChList.size(); indx++) {

				if (!nonRegPenOthCamsCheSub.equalsIgnoreCase(NonRegPenRemOthCAChList.get(indx).getFinalRemark())) {
					if ((nonRegPenOthCamsCheSub != null && !nonRegPenOthCamsCheSub.equals(""))) {

						
						FinOppsModel regModelOthCC = new FinOppsModel(nonRegPenOthCamsCheSub,
								String.valueOf(dNRegpenOthCACHs15),
								String.valueOf(dNRegpenOthCACHs11),
								String.valueOf(dNRegpenOthCACHs7), 
								String.valueOf(dNRegpenOthCACHs5),
								String.valueOf(dNRegpenOthCACHs2),
								String.valueOf(dNRegpenOthCACHs), 
								String.valueOf(dNRegpenOthCACHs15
										+ dNRegpenOthCACHs11 + dNRegpenOthCACHs7 + dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs));
						nonRegPenRemOthCAChList.add(regModelOthCC);
						
						
										}

					nonRegPenOthCamsCheSub = NonRegPenRemOthCAChList.get(indx).getFinalRemark();

					dNRegpenOthCACHs15 = 0;
					dNRegpenOthCACHs11 = 0;
					dNRegpenOthCACHs7 = 0;
					dNRegpenOthCACHs5 = 0;
					dNRegpenOthCACHs2 = 0;
					dNRegpenOthCACHs = 0;

				}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenOthCACHs15 += NonRegPenRemOthCAChList.get(indx).getCount();
				} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenOthCACHs11 += NonRegPenRemOthCAChList.get(indx).getCount();
				} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenOthCACHs7 += NonRegPenRemOthCAChList.get(indx).getCount();
				} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenOthCACHs5 += NonRegPenRemOthCAChList.get(indx).getCount();
				} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenOthCACHs2 += NonRegPenRemOthCAChList.get(indx).getCount();
				} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenOthCACHs += NonRegPenRemOthCAChList.get(indx).getCount();
				}
			}
			

			
			FinOppsModel regModelOthCC = new FinOppsModel(nonRegPenOthCamsCheSub,
					String.valueOf(dNRegpenOthCACHs15),
					String.valueOf(dNRegpenOthCACHs11),
					String.valueOf(dNRegpenOthCACHs7), 
					String.valueOf(dNRegpenOthCACHs5),
					String.valueOf(dNRegpenOthCACHs2),
					String.valueOf(dNRegpenOthCACHs), 
					String.valueOf(dNRegpenOthCACHs15
							+ dNRegpenOthCACHs11 + dNRegpenOthCACHs7 + dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs));
			nonRegPenRemOthCAChList.add(regModelOthCC);
			
			Collections.sort(nonRegPenRemOthCAChList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemOthCAChList) {


			

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenOthCACHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenOthCACHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenOthCACHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenOthCACHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenOthCACHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenOthCACHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenOthCACHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenOthCACHSub8 = rowHeadernros.createCell(7);

				headerCellNonRegPenOthCACHSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenOthCACHSub1.setCellStyle(style31);

				headerCellNonRegPenOthCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNonRegPenOthCACHSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenOthCACHSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenOthCACHSub4.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenOthCACHSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenOthCACHSub6.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenOthCACHSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenOthCACHSub8.setCellStyle(styleRighAlign);
			}

		}

				// ===========================================================================================================================

		// Non Regulatory - Pending Remark's Other channel Count (DGSL)

		int dnrprOthdl15 = 0, dnrprOthdl11 = 0, dnrprOthdl7 = 0, dnrprOthdl5 = 0, dnrprOthdl2 = 0, dnrprOthdl = 0;
		String nonRegPenRemOthDGCl = "DGSL";
		if (NonRegPenRemOthDGCLCount.size() > 0) {

			++prorow;
			for (int indx = 0; indx < NonRegPenRemOthDGCLCount.size(); indx++) {
				XSSFRow rowHeaderpd = sheet1.createRow(prorow);
				XSSFCell headerCellNonRegPenDGCL = rowHeaderpd.createCell(0);
				XSSFCell headerCellNonRegPenDGCL1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellNonRegPenDGCL2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellNonRegPenDGCL3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellNonRegPenDGCL4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellNonRegPenDGCL5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellNonRegPenDGCL6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellNonRegPenDGCL7 = rowHeaderpd.createCell(7);

//   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
//   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

				if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprOthdl15 += NonRegPenRemOthDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprOthdl11 += NonRegPenRemOthDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
					dnrprOthdl7 += NonRegPenRemOthDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprOthdl5 += NonRegPenRemOthDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprOthdl2 += NonRegPenRemOthDGCLCount.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprOthdl += NonRegPenRemOthDGCLCount.get(indx).getCount();
				}

				headerCellNonRegPenDGCL.setCellValue(nonRegPenRemOthDGCl);
				headerCellNonRegPenDGCL.setCellStyle(style32);

				headerCellNonRegPenDGCL1.setCellValue(dnrprOthdl15 == 0 ? "" : formatter.format(dnrprOthdl15));
				headerCellNonRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL2.setCellValue(dnrprOthdl11 == 0 ? "" : formatter.format(dnrprOthdl11));
				headerCellNonRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL3.setCellValue(dnrprOthdl7 == 0 ? "" : formatter.format(dnrprOthdl7));
				headerCellNonRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL4.setCellValue(dnrprOthdl5 == 0 ? "" : formatter.format(dnrprOthdl5));
				headerCellNonRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL5.setCellValue(dnrprOthdl2 == 0 ? "" : formatter.format(dnrprOthdl2));
				headerCellNonRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL6.setCellValue(dnrprOthdl == 0 ? "" : formatter.format(dnrprOthdl));
				headerCellNonRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

				headerCellNonRegPenDGCL7.setCellValue(formatter.format(
						dnrprOthdl15 + dnrprOthdl11 + dnrprOthdl7 + dnrprOthdl5 + dnrprOthdl2 + dnrprOthdl));
				headerCellNonRegPenDGCL7.setCellStyle(styleRighAlignICOTH);
			}

			// Non Regulatory - Pending Remark's Other Channel(DGCL) Subtype

			int dNRegpenOthDGCLs15 = 0, dNRegpenOthDGCLs11 = 0, dNRegpenOthDGCLs7 = 0, dNRegpenOthDGCLs5 = 0,
					dNRegpenOthDGCLs2 = 0, dNRegpenOthDGCLs = 0;
			String nonRegPenRemOthDGCL = "";
			
			List<FinOppsModel> nonRegPenRemOthDGCLlist=new ArrayList<>();

			for (int indx = 0; indx < NonRegPenRemOthDGCLList.size(); indx++) {

				if (!nonRegPenRemOthDGCL.equalsIgnoreCase(NonRegPenRemOthDGCLList.get(indx).getFinalRemark())) {
					if ((nonRegPenRemOthDGCL != null && !nonRegPenRemOthDGCL.equals(""))) {
						
						FinOppsModel nonRegModelOthDG = new FinOppsModel(nonRegPenRemOthDGCL,
								String.valueOf(dNRegpenOthDGCLs15),
								String.valueOf(dNRegpenOthDGCLs11),
								String.valueOf(dNRegpenOthDGCLs7), 
								String.valueOf(dNRegpenOthDGCLs5),
								String.valueOf(dNRegpenOthDGCLs2),
								String.valueOf(dNRegpenOthDGCLs), 
								String.valueOf(dNRegpenOthDGCLs15
										+ dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7 + dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
						nonRegPenRemOthDGCLlist.add(nonRegModelOthDG);

										}

					nonRegPenRemOthDGCL = NonRegPenRemOthDGCLList.get(indx).getFinalRemark();

					dNRegpenOthDGCLs15 = 0;
					dNRegpenOthDGCLs11 = 0;
					dNRegpenOthDGCLs7 = 0;
					dNRegpenOthDGCLs5 = 0;
					dNRegpenOthDGCLs2 = 0;
					dNRegpenOthDGCLs = 0;

				}

//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenOthDGCLs15 += NonRegPenRemOthDGCLList.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenOthDGCLs11 += NonRegPenRemOthDGCLList.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenOthDGCLs7 += NonRegPenRemOthDGCLList.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenOthDGCLs5 += NonRegPenRemOthDGCLList.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenOthDGCLs2 += NonRegPenRemOthDGCLList.get(indx).getCount();
				} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenOthDGCLs += NonRegPenRemOthDGCLList.get(indx).getCount();
				}
			}

			
			
			FinOppsModel nonRegModelOthDG = new FinOppsModel(nonRegPenRemOthDGCL,
					String.valueOf(dNRegpenOthDGCLs15),
					String.valueOf(dNRegpenOthDGCLs11),
					String.valueOf(dNRegpenOthDGCLs7), 
					String.valueOf(dNRegpenOthDGCLs5),
					String.valueOf(dNRegpenOthDGCLs2),
					String.valueOf(dNRegpenOthDGCLs), 
					String.valueOf(dNRegpenOthDGCLs15
							+ dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7 + dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
			nonRegPenRemOthDGCLlist.add(nonRegModelOthDG);

			Collections.sort(nonRegPenRemOthDGCLlist, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenRemOthDGCLlist) {

			

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

				headerCellNonRegPenOthDGCLSub1.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenOthDGCLSub1.setCellStyle(style31);

				headerCellNonRegPenOthDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNonRegPenOthDGCLSub2.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenOthDGCLSub3.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenOthDGCLSub4.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenOthDGCLSub5.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenOthDGCLSub6.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenOthDGCLSub7.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthDGCLSub8.setCellValue(formatter.format(dNRegpenOthDGCLs15 + dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7
						+ dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
				headerCellNonRegPenOthDGCLSub8.setCellStyle(styleRighAlign);

			}
		}
		
		
		
// ===========================================================================================================================

		// Non Regulatory - Pending Remark's Other Channel (IPRU)

		int dnrprOthip15 = 0, dnrprOthip11 = 0, dnrprOthip7 = 0, dnrprOthip5 = 0, dnrprOthip2 = 0, dnrprOthip = 0;
		String nonregPenRemOthip = "IPRU";
		if (NonRegPenRemOthIPRUCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemOthIPRUCount.size(); indx++) {
				XSSFCell headerCellRegPenOthip = rowHeaderpd.createCell(0);
				XSSFCell headerCellRegPenOthip1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellRegPenOthip2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellRegPenOthip3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellRegPenOthip4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellRegPenOthip5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellRegPenOthip6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellRegPenOthip7 = rowHeaderpd.createCell(7);

//			 //System.out.println("Ageing value: 7 7 " + NonRegPenRemOthIPRUCount.get(indx).getCount());
//			 //System.out.println("Ageing value: 88 " + NonRegPenRemOthIPRUCount.get(indx).getAgeing());

				if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprOthip15 += NonRegPenRemOthIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprOthip11 += NonRegPenRemOthIPRUCount.get(indx).getCount();
				}

				else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprOthip5 += NonRegPenRemOthIPRUCount.get(indx).getCount();
				}

				else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dnrprOthip7 += NonRegPenRemOthIPRUCount.get(indx).getCount();
				}

				else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprOthip2 += NonRegPenRemOthIPRUCount.get(indx).getCount();
				} else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprOthip += NonRegPenRemOthIPRUCount.get(indx).getCount();
				}

				headerCellRegPenOthip.setCellValue(nonregPenRemOthip);
				headerCellRegPenOthip.setCellStyle(style32);

				headerCellRegPenOthip1.setCellValue(dnrprOthip15 == 0 ? "" : formatter.format(dnrprOthip15));
				headerCellRegPenOthip1.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip2.setCellValue(dnrprOthip11 == 0 ? "" : formatter.format(dnrprOthip11));
				headerCellRegPenOthip2.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip4.setCellValue(dnrprOthip5 == 0 ? "" : formatter.format(dnrprOthip5));
				headerCellRegPenOthip4.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip3.setCellValue(dnrprOthip7 == 0 ? "" : formatter.format(dnrprOthip7));
				headerCellRegPenOthip3.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip5.setCellValue(dnrprOthip2 == 0 ? "" : formatter.format(dnrprOthip2));
				headerCellRegPenOthip5.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip6.setCellValue(dnrprOthip == 0 ? "" :formatter.format(dnrprOthip));
				headerCellRegPenOthip6.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenOthip7.setCellValue(formatter.format(
						dnrprOthip15 + dnrprOthip11 + dnrprOthip7 + dnrprOthip5 + dnrprOthip2 + dnrprOthip));
				headerCellRegPenOthip7.setCellStyle(styleRighAlignICOTH);

			}

			// Non Regulatory - Pending Remark's other (IPRU) Subtype

			int dNRegpenOthips15 = 0, dNRegpenOthips11 = 0, dNRegpenOthips7 = 0, dNRegpenOthips5 = 0,
					dNRegpenOthips2 = 0, dNRegpenOthips = 0;
			String remarkNonRegPenOthipSub = "";
			
			List<FinOppsModel> nonRemRegPenOthipruList=new ArrayList<>();

			for (int indx = 0; indx < NonremarkRegPenOthipruList.size(); indx++) {

				if (!remarkNonRegPenOthipSub.equalsIgnoreCase(NonremarkRegPenOthipruList.get(indx).getFinalRemark())) {
					if ((remarkNonRegPenOthipSub != null && !remarkNonRegPenOthipSub.equals(""))) {
						
						
						
						
						FinOppsModel nonRegModelOthIP = new FinOppsModel(remarkNonRegPenOthipSub,
								String.valueOf(dNRegpenOthips15),
								String.valueOf(dNRegpenOthips11),
								String.valueOf(dNRegpenOthips7), 
								String.valueOf(dNRegpenOthips5),
								String.valueOf(dNRegpenOthips2),
								String.valueOf(dNRegpenOthips), 
								String.valueOf(dNRegpenOthips15
										+ dNRegpenOthips11 + dNRegpenOthips7 + dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips));
						nonRemRegPenOthipruList.add(nonRegModelOthIP);

											}

					remarkNonRegPenOthipSub = NonremarkRegPenOthipruList.get(indx).getFinalRemark();

					dNRegpenOthips15 = 0;
					dNRegpenOthips11 = 0;
					dNRegpenOthips7 = 0;
					dNRegpenOthips5 = 0;
					dNRegpenOthips2 = 0;
					dNRegpenOthips = 0;

				}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenOthips15 += NonremarkRegPenOthipruList.get(indx).getCount();
				} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenOthips11 += NonremarkRegPenOthipruList.get(indx).getCount();
				} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenOthips7 += NonremarkRegPenOthipruList.get(indx).getCount();
				} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenOthips5 += NonremarkRegPenOthipruList.get(indx).getCount();
				} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenOthips2 += NonremarkRegPenOthipruList.get(indx).getCount();
				} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenOthips += NonremarkRegPenOthipruList.get(indx).getCount();
				}
			}
			
			
			FinOppsModel nonRegModelOthIP = new FinOppsModel(remarkNonRegPenOthipSub,
					String.valueOf(dNRegpenOthips15),
					String.valueOf(dNRegpenOthips11),
					String.valueOf(dNRegpenOthips7), 
					String.valueOf(dNRegpenOthips5),
					String.valueOf(dNRegpenOthips2),
					String.valueOf(dNRegpenOthips), 
					String.valueOf(dNRegpenOthips15
							+ dNRegpenOthips11 + dNRegpenOthips7 + dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips));
			nonRemRegPenOthipruList.add(nonRegModelOthIP);

			Collections.sort(nonRemRegPenOthipruList, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRemRegPenOthipruList) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNonRegPenOthip = rowHeadernros.createCell(0);
				XSSFCell headerCellNonRegPenOthip1 = rowHeadernros.createCell(1);
				XSSFCell headerCellNonRegPenOthip2 = rowHeadernros.createCell(2);
				XSSFCell headerCellNonRegPenOthip3 = rowHeadernros.createCell(3);
				XSSFCell headerCellNonRegPenOthip4 = rowHeadernros.createCell(4);
				XSSFCell headerCellNonRegPenOthip5 = rowHeadernros.createCell(5);
				XSSFCell headerCellNonRegPenOthip6 = rowHeadernros.createCell(6);
				XSSFCell headerCellNonRegPenOthip7 = rowHeadernros.createCell(7);

				headerCellNonRegPenOthip.setCellValue(model.getRegChannelSubType());
				headerCellNonRegPenOthip.setCellStyle(style31);

				headerCellNonRegPenOthip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));

				headerCellNonRegPenOthip1.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellNonRegPenOthip2.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNonRegPenOthip3.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNonRegPenOthip4.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNonRegPenOthip5.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNonRegPenOthip6.setCellStyle(styleRighAlign);

				headerCellNonRegPenOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNonRegPenOthip7.setCellStyle(styleRighAlign);

			}
		}
	// ===========================================================================================================================
		
		// Non Regulatory - Pending Remark's other Channel (DATAMATICS)

		int dnrprOthDa15 = 0, dnrprOthDa11 = 0, dnrprOthDa7 = 0, dnrprOthDa5 = 0, dnrprOthDa2 = 0, dnrprOthDa = 0;
		String nonRegPenRemICDa = "DATAMATICS";

		if (NonRegPenRemOthDaCount.size() > 0) {

			++prorow;
			XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

			for (int indx = 0; indx < NonRegPenRemOthDaCount.size(); indx++) {
				XSSFCell headerCellNRegPenICda = rowHeaderpd9.createCell(0);
				XSSFCell headerCellNRegPenICda1 = rowHeaderpd9.createCell(1);
				XSSFCell headerCellNRegPenICda2 = rowHeaderpd9.createCell(2);
				XSSFCell headerCellNRegPenICda3 = rowHeaderpd9.createCell(3);
				XSSFCell headerCellNRegPenICda4 = rowHeaderpd9.createCell(4);
				XSSFCell headerCellNRegPenICda5 = rowHeaderpd9.createCell(5);
				XSSFCell headerCellNRegPenICda6 = rowHeaderpd9.createCell(6);
				XSSFCell headerCellNRegPenICda7 = rowHeaderpd9.createCell(7);

//										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
//										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

				if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dnrprOthDa15 += NonRegPenRemOthDaCount.get(indx).getCount();
				} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dnrprOthDa11 += NonRegPenRemOthDaCount.get(indx).getCount();
				} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

					dnrprOthDa7 += NonRegPenRemOthDaCount.get(indx).getCount();
				} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dnrprOthDa5 += NonRegPenRemOthDaCount.get(indx).getCount();
				} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dnrprOthDa2 += NonRegPenRemOthDaCount.get(indx).getCount();
				} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dnrprOthDa += NonRegPenRemOthDaCount.get(indx).getCount();
				}

				headerCellNRegPenICda.setCellValue(nonRegPenRemICDa);
				headerCellNRegPenICda.setCellStyle(style32);

				headerCellNRegPenICda1.setCellValue(dnrprOthDa15 == 0 ? "" :formatter.format(dnrprOthDa15));
				headerCellNRegPenICda1.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda2.setCellValue(dnrprOthDa11 == 0 ? "" : formatter.format(dnrprOthDa11));
				headerCellNRegPenICda2.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda3.setCellValue(dnrprOthDa7 == 0 ? "" : formatter.format(dnrprOthDa7));
				headerCellNRegPenICda3.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda4.setCellValue(dnrprOthDa5 == 0 ? "" : formatter.format(dnrprOthDa5));
				headerCellNRegPenICda4.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda5.setCellValue(dnrprOthDa2 == 0 ? "" : formatter.format(dnrprOthDa2));
				headerCellNRegPenICda5.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda6.setCellValue(dnrprOthDa == 0 ? "" :  formatter.format(dnrprICDa));
				headerCellNRegPenICda6.setCellStyle(styleRighAlignICOTH);

				headerCellNRegPenICda7
						.setCellValue(formatter.format(dnrprOthDa15 + dnrprOthDa11 + dnrprOthDa7 + dnrprOthDa5 + dnrprOthDa2 + dnrprOthDa));
				headerCellNRegPenICda7.setCellStyle(styleRighAlignICOTH);

			}

			// Regulatory - Pending Remark's (Datamatics) Subtype  Other channel


			int dNRegpenOthdas15 = 0, dNRegpenOthdas11 = 0, dNRegpenOthdas7 = 0, dNRegpenOthdas5 = 0, dNRegpenOthdas2 = 0,
					dNRegpenOthdas = 0;
			String nonRegPenOthdaSub = "";
			
			List<FinOppsModel> nonRegPenOthDaLi = new ArrayList<>();

			for (int indx = 0; indx < NonRegPenOthDaList.size(); indx++) {

				if (!nonRegPenOthdaSub.equalsIgnoreCase(NonRegPenOthDaList.get(indx).getFinalRemark())) {
					if ((nonRegPenOthdaSub != null && !nonRegPenOthdaSub.equals(""))) {
						
						
						FinOppsModel regModelPenda = new FinOppsModel(nonRegPenOthdaSub, 
								String.valueOf(dNRegpenOthdas15),
								String.valueOf(dNRegpenOthdas11), 
								String.valueOf(dNRegpenOthdas7), 
								String.valueOf(dNRegpenOthdas5),
								String.valueOf(dNRegpenOthdas2),
								String.valueOf(dNRegpenOthdas),
								String.valueOf(dNRegpenOthdas15
										+ dNRegpenOthdas11 + dNRegpenOthdas7 + dNRegpenOthdas5 + dNRegpenOthdas2 + dNRegpenOthdas));
						nonRegPenOthDaLi.add(regModelPenda);

					}
						
					nonRegPenOthdaSub = NonRegPenOthDaList.get(indx).getFinalRemark();

					dNRegpenOthdas15 = 0;
					dNRegpenOthdas11 = 0;
					dNRegpenOthdas7 = 0;
					dNRegpenOthdas5 = 0;
					dNRegpenOthdas2 = 0;
					dNRegpenOthdas = 0;

				}

//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dNRegpenOthdas15 += NonRegPenOthDaList.get(indx).getCount();
				} else if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dNRegpenOthdas11 += NonRegPenOthDaList.get(indx).getCount();
				} else if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dNRegpenOthdas7 += NonRegPenOthDaList.get(indx).getCount();
				} else if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dNRegpenOthdas5 += NonRegPenOthDaList.get(indx).getCount();
				} else if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dNRegpenOthdas2 += NonRegPenOthDaList.get(indx).getCount();
				} else if (NonRegPenOthDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dNRegpenOthdas += NonRegPenOthDaList.get(indx).getCount();
				}
			}
			
			FinOppsModel regModelPenda = new FinOppsModel(nonRegPenOthdaSub, 
					String.valueOf(dNRegpenOthdas15),
					String.valueOf(dNRegpenOthdas11), 
					String.valueOf(dNRegpenOthdas7), 
					String.valueOf(dNRegpenOthdas5),
					String.valueOf(dNRegpenOthdas2),
					String.valueOf(dNRegpenOthdas),
					String.valueOf(dNRegpenOthdas15
							+ dNRegpenOthdas11 + dNRegpenOthdas7 + dNRegpenOthdas5 + dNRegpenOthdas2 + dNRegpenOthdas));
			nonRegPenOthDaLi.add(regModelPenda);

			
			Collections.sort(nonRegPenOthDaLi, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenOthDaLi) {



				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellNRegPenOthda = rowHeadernros.createCell(0);
				XSSFCell headerCellNRegPenOthda1 = rowHeadernros.createCell(1);
				XSSFCell headerCellNRegPenOthda2 = rowHeadernros.createCell(2);
				XSSFCell headerCellNRegPenOthda3 = rowHeadernros.createCell(3);
				XSSFCell headerCellNRegPenOthda4 = rowHeadernros.createCell(4);
				XSSFCell headerCellNRegPenOthda5 = rowHeadernros.createCell(5);
				XSSFCell headerCellNRegPenOthda6 = rowHeadernros.createCell(6);
				XSSFCell headerCellNRegPenOthda7 = rowHeadernros.createCell(7);

				headerCellNRegPenOthda.setCellValue(model.getRegChannelSubType());
				headerCellNRegPenOthda.setCellStyle(style31);

				headerCellNRegPenOthda1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellNRegPenOthda1.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
				headerCellNRegPenOthda2.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellNRegPenOthda3.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellNRegPenOthda4.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellNRegPenOthda5.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellNRegPenOthda6.setCellStyle(styleRighAlign);

				headerCellNRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellNRegPenOthda7.setCellStyle(styleRighAlign);

			}
		}
//======================================================================================================================

		// Grand Total

		XSSFRow grandTotalNonRegPenRow = sheet1.createRow(++prorow);
		XSSFCell grandTotalNonRegPenCell1 = grandTotalNonRegPenRow.createCell(0);
		XSSFCell grandTotalNonRegPenCell2 = grandTotalNonRegPenRow.createCell(1);
		XSSFCell grandTotalNonRegPenCell3 = grandTotalNonRegPenRow.createCell(2);
		XSSFCell grandTotalNonRegPenCell4 = grandTotalNonRegPenRow.createCell(3);
		XSSFCell grandTotalNonRegPenCell5 = grandTotalNonRegPenRow.createCell(4);
		XSSFCell grandTotalNonRegPenCell6 = grandTotalNonRegPenRow.createCell(5);
		XSSFCell grandTotalNonRegPenCell7 = grandTotalNonRegPenRow.createCell(6);
		XSSFCell grandTotalNonRegPenCell8 = grandTotalNonRegPenRow.createCell(7);

		grandTotalNonRegPenCell1.setCellValue("Grand Total");
		grandTotalNonRegPenCell1.setCellStyle(style30);

		grandTotalNonRegPenCell2.setCellValue(formatter.format(dnrpic15 + dnrpoc15));
		grandTotalNonRegPenCell2.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell3.setCellValue(formatter.format(dnrpic11 + dnrpoc11));
		grandTotalNonRegPenCell3.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell4.setCellValue(formatter.format(dnrpicp7 + dnrpoc7));
		grandTotalNonRegPenCell4.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell5.setCellValue(formatter.format(dnrpicp5 + dnrpoc5));
		grandTotalNonRegPenCell5.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell6.setCellValue(formatter.format(dnrpic2 + dnrpoc2));
		grandTotalNonRegPenCell6.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell7.setCellValue(formatter.format(dnrpic + dnrpoc1));
		grandTotalNonRegPenCell7.setCellStyle(styleRighAligngt);

		grandTotalNonRegPenCell8.setCellValue(formatter.format((dnrpic15 + dnrpic11 + dnrpicp7 + dnrpicp5 + dnrpic2 + dnrpic)
				+ (dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1)));
		grandTotalNonRegPenCell8.setCellStyle(styleRighAligngt);

		// ===========================================================================================================================

	
	}
	

    private void sevRegPenReasonSubTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
    	
		String dateStr=sdf.format(new Date());

 	   
  	++prorow;
  	
     List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");

     List<FinopsPayoutMisModel> RegPenRemPDMuCount = finopsMISRepoImpl.MisRegPenRemIcPDMUCount("Regulatory");

 	 List<FinopsPayoutMisModel> RegPenReasPDMuList = finopsMISRepoImpl.MisPivotReasonPenRemIcList("Regulatory");
	   
 	 List<FinopsPayoutMisModel> RegPenRemIcPDCHCount =finopsMISRepoImpl.MisRegPenRemIcPDCHCount("Regulatory");

     List<FinopsPayoutMisModel> RegPenReasIcPDChList = finopsMISRepoImpl.MisPivotRegPenReasonIcPDCHList("Regulatory");
     
     List<FinopsPayoutMisModel> RegPenRemIcCAMUCount = finopsMISRepoImpl.MisRegPenRemIcCAMUCount("Regulatory");

	  List<FinopsPayoutMisModel> RegPenReasIcCAMUList = finopsMISRepoImpl.MisPivotRegPenReasonIcCAMUList("Regulatory");
		
	List<FinopsPayoutMisModel> RegPenRemIcCACHCount =finopsMISRepoImpl.MisRegPenRemIcCACHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenReasIcCAChList = finopsMISRepoImpl.MisPivotRegPenReasonIcCACHList("Regulatory");

	   List<FinopsPayoutMisModel> RegPenRemIcDGCLCount = finopsMISRepoImpl.MisRegPenRemIcDGCLCount("Regulatory");

      List<FinopsPayoutMisModel> RegPenReasoIcDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonIcDGCLList("Regulatory");
      
		List<FinopsPayoutMisModel> RegPenRemIcIPRUCount = finopsMISRepoImpl.MisRegPenRemIcIPRUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenResIcIpruList = finopsMISRepoImpl.MisPivotRegPenReasonIcIPRUList("Regulatory");

		
		List<FinopsPayoutMisModel> RegPenRemIcDaCount = finopsMISRepoImpl.MisRegPenRemIcDaCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenResDAList = finopsMISRepoImpl.MisPivotRegPenReasonIcDataList("Regulatory");

  // Other count   
 		
		List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");

	  List<FinopsPayoutMisModel> RegPenRemOthPDMuCount=finopsMISRepoImpl.MisRegPenRemOthPDMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenReasOthPDMuList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDMUList("Regulatory");
		
	  List<FinopsPayoutMisModel> RegPenRemOthPDCHCount =finopsMISRepoImpl.MisRegPenRemOthPDCHCount("Regulatory");

      List<FinopsPayoutMisModel> RegPenReasOthPDChList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDCHList("Regulatory");
      
      
		 List<FinopsPayoutMisModel> RegPenRemOthCAMUCount =finopsMISRepoImpl.MisRegPenRemOthCAMUCount("Regulatory");

      List<FinopsPayoutMisModel> RegPenReasOthCAMUList = finopsMISRepoImpl.MisPivotRegPenReasonOthCAMUList("Regulatory");


      
		List<FinopsPayoutMisModel> RegPenRemOthCACHCount = finopsMISRepoImpl.MisRegPenRemOthCACHCount("Regulatory");

 		List<FinopsPayoutMisModel> RegPenReasOthCAChList = finopsMISRepoImpl.MisPivotRegPenReasonOthCACHList("Regulatory");

	 
 		
 		List<FinopsPayoutMisModel> RegPenRemOthDGCLCount =finopsMISRepoImpl.MisRegPenRemOthDGCLCount("Regulatory");

 		List<FinopsPayoutMisModel> RegPenReasOthDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonOthDGCLList("Regulatory");
 		
		List<FinopsPayoutMisModel> RegPenRemOthIPRUCount =finopsMISRepoImpl.MisRegPenRemOthIPRUCount("Regulatory");

        List<FinopsPayoutMisModel> RegPenReasonOthipruList = finopsMISRepoImpl.MisPivotRegPenReasonOthIPRUList("Regulatory");
 		


    	
    	List<FinopsPayoutMisModel> RegPenRemOthDaCount = finopsMISRepoImpl.MisRegPenRemOthDaCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenResOthDaList = finopsMISRepoImpl.MisPivotRegPenReasonOthDaList("Regulatory");
 		
 	   
 	   ++prorow;
 	   
 	   
 	   
 	   
 	   

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(false);
		font31.setFontHeightInPoints((short) 11);


		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(false);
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
		
		
		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);
		
		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
		styleRighAlignICOTH.setFont(font32);
		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);
		
		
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
 	    XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
 		XSSFCell TatOpenCellnonReg = TATOpenCallsRowNR.createCell(0);


 		TatOpenCellnonReg.setCellValue("'TAT Wise Sub Types Open Call Reason's  as of "+dateStr);
 		TatOpenCellnonReg.setCellStyle(style30);




 		XSSFRow NonRegPendingRemRow= sheet1.createRow(++prorow);
 		XSSFCell TatOpenNonRegCell1 = NonRegPendingRemRow.createCell(0);
 		XSSFCell TatOpenNonRegCell2 = NonRegPendingRemRow.createCell(1);
 		XSSFCell TatOpenNonRegCell3 = NonRegPendingRemRow.createCell(2);
 		XSSFCell TatOpenNonRegCell4 = NonRegPendingRemRow.createCell(3);
 		XSSFCell TatOpenNonRegCell5 = NonRegPendingRemRow.createCell(4);
 		XSSFCell TatOpenNonRegCell6 = NonRegPendingRemRow.createCell(5);
 		XSSFCell TatOpenNonRegCell7 = NonRegPendingRemRow.createCell(6);
 		XSSFCell TatOpenNonRegCell8 = NonRegPendingRemRow.createCell(7);


 		TatOpenNonRegCell1.setCellValue("Regulatory -  Pending Reason's");
 		TatOpenNonRegCell1.setCellStyle(style30);

 		TatOpenNonRegCell2.setCellValue("> 15 Days");
 		TatOpenNonRegCell2.setCellStyle(style30);

 		TatOpenNonRegCell3.setCellValue("11-15 Days");
 		TatOpenNonRegCell3.setCellStyle(style30);

 		TatOpenNonRegCell4.setCellValue("8-10 Days");
 		TatOpenNonRegCell4.setCellStyle(style30);

 		TatOpenNonRegCell5.setCellValue("5-7 Days");
 		TatOpenNonRegCell5.setCellStyle(style30);

 		TatOpenNonRegCell6.setCellValue("2-4 Days");
 		TatOpenNonRegCell6.setCellStyle(style30);

 		TatOpenNonRegCell7.setCellValue("0-1 Days");
 		TatOpenNonRegCell7.setCellStyle(style30);

 		TatOpenNonRegCell8.setCellValue("Grand Total");
 		TatOpenNonRegCell8.setCellStyle(style30);
 		
 		
 	
    
 		int drpic15 = 0, drpic11 = 0, drpicp7 = 0, drpicp5 = 0, drpic2 = 0, drpic = 0;
 		String remarkrpic1 = "ICICI Channel";
 		
 		
// 	   ++prorow;

 		for (int indx = 0; indx < RegIcicount.size(); indx++) {
 			
 			
 			
 			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 				drpic15 = RegIcicount.get(indx).getCount();
 			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 				drpic11 = RegIcicount.get(indx).getCount();
 			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 				drpicp7 = RegIcicount.get(indx).getCount();
 			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 				drpicp5 = RegIcicount.get(indx).getCount();
 			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 				drpic2 = RegIcicount.get(indx).getCount();
 			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 				drpic = RegIcicount.get(indx).getCount();
 			}
 			
 		}
 		
			XSSFRow rowHeaderpdis = sheet1.createRow(++prorow);
         	XSSFCell headerCellRegPenici = rowHeaderpdis.createCell(0);
 			XSSFCell headerCellRegPenici1 = rowHeaderpdis.createCell(1);
 			XSSFCell headerCellRegPenici2 = rowHeaderpdis.createCell(2);
 			XSSFCell headerCellRegPenici3 = rowHeaderpdis.createCell(3);
 			XSSFCell headerCellRegPenici4 = rowHeaderpdis.createCell(4);
 			XSSFCell headerCellRegPenici5 = rowHeaderpdis.createCell(5);
 			XSSFCell headerCellRegPenici6 = rowHeaderpdis.createCell(6);
 			XSSFCell headerCellRegPenici7 = rowHeaderpdis.createCell(7);
 			
 			
 		
 			
 		

 			headerCellRegPenici.setCellValue(remarkrpic1);
 			headerCellRegPenici.setCellStyle(style32);

 			headerCellRegPenici1.setCellValue(drpic15 == 0 ? "" : formatter.format(drpic15));
 			headerCellRegPenici1.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici2.setCellValue(drpic11 == 0 ? "" : formatter.format(drpic11));
 			headerCellRegPenici2.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici3.setCellValue(drpicp7 == 0 ? "" :formatter.format(drpicp7));
 			headerCellRegPenici3.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici4.setCellValue(drpicp5 == 0 ? "" : formatter.format(drpicp5));
 			headerCellRegPenici4.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici5.setCellValue(drpic2 == 0 ? "" : formatter.format(drpic2));
 			headerCellRegPenici5.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici6.setCellValue(drpic == 0 ? "" : formatter.format(drpic));
 			headerCellRegPenici6.setCellStyle(styleRighAlignICOTH);

 			headerCellRegPenici7.setCellValue(formatter.format(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic));
 			headerCellRegPenici7.setCellStyle(styleRighAlignICOTH);

// 			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
// 			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

 			
 		

 	
 		
 	
 //// ===========================================================================================================================
 		// Regulatory - Pending Reason(PRODATA - MUMBAI) count
 		
 		int drprpm15 = 0, drprpm11 = 0, drprpm7 = 0, drprpm5 = 0, drprpm2 = 0, drprpm = 0;
 		String regPenRemPDMu = "PRODATA - MUMBAI";
 	
 		if(RegPenRemPDMuCount.size() > 0) {
            ++prorow;
 		
					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 				for (int indx = 0; indx < RegPenRemPDMuCount.size(); indx++) {
 					XSSFCell headerCellRegResPdMu = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegResPdMu1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegResPdMu2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegResPdMu3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegResPdMu4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegResPdMu5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegResPdMu6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegResPdMu7 = rowHeaderpd.createCell(7);

 				

// 					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
// 					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

 					if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drprpm15 = RegPenRemPDMuCount.get(indx).getCount();
 					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drprpm11 = RegPenRemPDMuCount.get(indx).getCount();
 					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 						drprpm7 = RegPenRemPDMuCount.get(indx).getCount();
 					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drprpm5 = RegPenRemPDMuCount.get(indx).getCount();
 					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drprpm2 = RegPenRemPDMuCount.get(indx).getCount();
 					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drprpm = RegPenRemPDMuCount.get(indx).getCount();
 					}
 					
 					
 					headerCellRegResPdMu.setCellValue(regPenRemPDMu);
 					headerCellRegResPdMu.setCellStyle(style32);

 					headerCellRegResPdMu1.setCellValue(drprpm15 == 0 ? "" : formatter.format(drprpm15));
 					headerCellRegResPdMu1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu2.setCellValue(drprpm11 == 0 ? "" : formatter.format(drprpm11));
 					headerCellRegResPdMu2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu3.setCellValue(drprpm7 == 0 ? "" : formatter.format(drprpm7));
 					headerCellRegResPdMu3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu4.setCellValue(drprpm5 == 0 ? "" : formatter.format(drprpm5));
 					headerCellRegResPdMu4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu5.setCellValue(drprpm2 == 0 ? "" : formatter.format(drprpm2));
 					headerCellRegResPdMu5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu6.setCellValue(drprpm == 0 ? "" : formatter.format(drprpm));
 					headerCellRegResPdMu6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegResPdMu7.setCellValue(formatter.format(drprpm15 + drprpm11 + drprpm7 + drprpm5 + drprpm2 + drprpm));
 					headerCellRegResPdMu7.setCellStyle(styleRighAlignICOTH);
 				}

 				// Regulatory - Pending Reason (PRODATA - MUMBAI) Subtype
 	
 				int dRegpenResics15 = 0, dRegpenResics11 = 0, dRegpenResics7 = 0, dRegpenResics5 = 0, dRegpenResics2 = 0,
 						dRegpenResics = 0;
 				String remarkRegPenResICSub = "";
 				
 				List<FinOppsModel> regPenReasPDMuList=new ArrayList<>();
 				
 				for (int indx = 0; indx < RegPenReasPDMuList.size(); indx++) {

 					if (!remarkRegPenResICSub.equalsIgnoreCase(RegPenReasPDMuList.get(indx).getStandardRemark())) {
 						if ((remarkRegPenResICSub != null && !remarkRegPenResICSub.equals(""))) {
 							
 							
 							FinOppsModel regModelicPM = new FinOppsModel(remarkRegPenResICSub,
									String.valueOf(dRegpenResics15),
									String.valueOf(dRegpenResics11),
									String.valueOf(dRegpenResics7), 
									String.valueOf(dRegpenResics5),
									String.valueOf(dRegpenResics2),
									String.valueOf(dRegpenResics), 
									String.valueOf(dRegpenResics15
											+ dRegpenResics11 + dRegpenResics7 + dRegpenResics5 + dRegpenResics2 + dRegpenResics));
 							regPenReasPDMuList.add(regModelicPM);

 						}

 							   					
 						remarkRegPenResICSub = RegPenReasPDMuList.get(indx).getStandardRemark();

 						dRegpenResics15 = 0;
 						dRegpenResics11 = 0;
 						dRegpenResics7 = 0;
 						dRegpenResics5 = 0;
 						dRegpenResics2 = 0;
 						dRegpenResics = 0;

 					}

 					if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenResics15 += RegPenReasPDMuList.get(indx).getCount();
 					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegpenResics11 += RegPenReasPDMuList.get(indx).getCount();
 					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenResics7 += RegPenReasPDMuList.get(indx).getCount();
 					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenResics5 += RegPenReasPDMuList.get(indx).getCount();
 					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegpenResics2 += RegPenReasPDMuList.get(indx).getCount();
 					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenResics += RegPenReasPDMuList.get(indx).getCount();
 					}
 				}

 				
 				FinOppsModel regModelicPM = new FinOppsModel(remarkRegPenResICSub,
						String.valueOf(dRegpenResics15),
						String.valueOf(dRegpenResics11),
						String.valueOf(dRegpenResics7), 
						String.valueOf(dRegpenResics5),
						String.valueOf(dRegpenResics2),
						String.valueOf(dRegpenResics), 
						String.valueOf(dRegpenResics15
								+ dRegpenResics11 + dRegpenResics7 + dRegpenResics5 + dRegpenResics2 + dRegpenResics));
					regPenReasPDMuList.add(regModelicPM);


 				Collections.sort(regPenReasPDMuList, new Comparator<FinOppsModel>() {
 					@Override
 					public int compare(FinOppsModel a1, FinOppsModel a2) {
 						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 					}
 				});

 				for (FinOppsModel model : regPenReasPDMuList) {

 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenResICSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenResICSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenResICSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenResICSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenResICSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenResICSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenResICSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenResICSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenResICSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenResICSub1.setCellStyle(style31);

 					headerCellRegPenResICSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenResICSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
                  headerCellRegPenResICSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenResICSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenResICSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenResICSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenResICSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenResICSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenResICSub8.setCellStyle(styleRighAlign);

 				}
 		}
 		// ===========================================================================================================================
			// Regulatory - Pending Reason icici (PRODATA - CHENNAI)
			
			

			int drprpc15 = 0, drprpc11 = 0, drprpc7 = 0, drprpc5 = 0, drprpc2 = 0, drprpc = 0;
			String regPenRemPDCh = "PRODATA-CHENNAI";
			
			if (RegPenRemIcPDCHCount.size() > 0) {
				  
			++prorow;
				
				XSSFRow rowHeaderpd = sheet1.createRow(prorow);

		
			
			for (int indx = 0; indx < RegPenRemIcPDCHCount.size(); indx++) {
				XSSFCell headerCellRegPenPDCh = rowHeaderpd.createCell(0);
				XSSFCell headerCellRegPenPDCh1 = rowHeaderpd.createCell(1);
				XSSFCell headerCellRegPenPDCh2 = rowHeaderpd.createCell(2);
				XSSFCell headerCellRegPenPDCh3 = rowHeaderpd.createCell(3);
				XSSFCell headerCellRegPenPDCh4 = rowHeaderpd.createCell(4);
				XSSFCell headerCellRegPenPDCh5 = rowHeaderpd.createCell(5);
				XSSFCell headerCellRegPenPDCh6 = rowHeaderpd.createCell(6);
				XSSFCell headerCellRegPenPDCh7 = rowHeaderpd.createCell(7);
				
				
				
				if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprpc15 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprpc11 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
					drprpc7 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					drprpc5 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprpc2 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprpc += RegPenRemIcPDCHCount.get(indx).getCount();
				}

				headerCellRegPenPDCh.setCellValue(regPenRemPDCh);
				headerCellRegPenPDCh.setCellStyle(style32);

				headerCellRegPenPDCh1.setCellValue(drprpc15 == 0 ? "" : formatter.format(drprpc15));
				headerCellRegPenPDCh1.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh2.setCellValue(drprpc11 == 0 ? "" : formatter.format(drprpc11));
				headerCellRegPenPDCh2.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh3.setCellValue(drprpc7 == 0 ? "" : formatter.format(drprpc7));
				headerCellRegPenPDCh3.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh4.setCellValue(drprpc5 == 0 ? "" :formatter.format(drprpc5));
				headerCellRegPenPDCh4.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh5.setCellValue(drprpc2 == 0 ? "" : formatter.format(drprpc2));
				headerCellRegPenPDCh5.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh6.setCellValue(drprpc == 0 ? "" :formatter.format(drprpc));
				headerCellRegPenPDCh6.setCellStyle(styleRighAlignICOTH);

				headerCellRegPenPDCh7.setCellValue(formatter.format(drprpc15 + drprpc11 + drprpc7 + drprpc5 + drprpc2 + drprpc));
				headerCellRegPenPDCh7.setCellStyle(styleRighAlignICOTH);

//								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

			
			}

			// Regulatory - Pending Reason (Prodata - CHENNAI) Subtype
			
		

			int dRegpenReasIcPDCHs15 = 0, dRegpenReasIcPDCHs11 = 0, dRegReaspenIcPDCHs7 = 0, dRegpenReasIcPDCHs5 = 0,
					dRegpenReasIcPDCHs2 = 0, dRegpenReasIcPDCHs = 0;
			String remarkRegPenReasIproCheSub = "";
			
			List<FinOppsModel> regPenReasIcPDChLi = new ArrayList<>();

			for (int indx = 0; indx < RegPenReasIcPDChList.size(); indx++) {

				if (!remarkRegPenReasIproCheSub.equalsIgnoreCase(RegPenReasIcPDChList.get(indx).getStandardRemark())) {
					if ((remarkRegPenReasIproCheSub != null && !remarkRegPenReasIproCheSub.equals(""))) {
						
						
						
						FinOppsModel nonRegModelOthPC = new FinOppsModel(remarkRegPenReasIproCheSub,
								String.valueOf(dRegpenReasIcPDCHs15),
								String.valueOf(dRegpenReasIcPDCHs11),
								String.valueOf(dRegReaspenIcPDCHs7), 
								String.valueOf(dRegpenReasIcPDCHs5),
								String.valueOf(dRegpenReasIcPDCHs2),
								String.valueOf(dRegpenReasIcPDCHs), 
								String.valueOf(dRegpenReasIcPDCHs15
										+ dRegpenReasIcPDCHs11 + dRegReaspenIcPDCHs7 + dRegpenReasIcPDCHs5 + dRegpenReasIcPDCHs2 + dRegpenReasIcPDCHs));
						regPenReasIcPDChLi.add(nonRegModelOthPC);

				
					}

					remarkRegPenReasIproCheSub = RegPenReasIcPDChList.get(indx).getStandardRemark();

					dRegpenReasIcPDCHs15 = 0;
					dRegpenReasIcPDCHs11 = 0;
					dRegReaspenIcPDCHs7 = 0;
					dRegpenReasIcPDCHs5 = 0;
					dRegpenReasIcPDCHs2 = 0;
					dRegpenReasIcPDCHs = 0;

				}

//											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dRegpenReasIcPDCHs15 += RegPenReasIcPDChList.get(indx).getCount();
				} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dRegpenReasIcPDCHs11 += RegPenReasIcPDChList.get(indx).getCount();
				} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
					dRegReaspenIcPDCHs7 += RegPenReasIcPDChList.get(indx).getCount();
				} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
					dRegpenReasIcPDCHs5 += RegPenReasIcPDChList.get(indx).getCount();
				} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenReasIcPDCHs2 += RegPenReasIcPDChList.get(indx).getCount();
				} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenReasIcPDCHs += RegPenReasIcPDChList.get(indx).getCount();
				}
			}
			
			
			FinOppsModel nonRegModelOthPC = new FinOppsModel(remarkRegPenReasIproCheSub,
					String.valueOf(dRegpenReasIcPDCHs15),
					String.valueOf(dRegpenReasIcPDCHs11),
					String.valueOf(dRegReaspenIcPDCHs7), 
					String.valueOf(dRegpenReasIcPDCHs5),
					String.valueOf(dRegpenReasIcPDCHs2),
					String.valueOf(dRegpenReasIcPDCHs), 
					String.valueOf(dRegpenReasIcPDCHs15
							+ dRegpenReasIcPDCHs11 + dRegReaspenIcPDCHs7 + dRegpenReasIcPDCHs5 + dRegpenReasIcPDCHs2 + dRegpenReasIcPDCHs));
			regPenReasIcPDChLi.add(nonRegModelOthPC);


			Collections.sort(regPenReasIcPDChLi, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : regPenReasIcPDChLi) {


				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenReasICPDCHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenReasICPDCHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenReasICPDCHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenReasICPDCHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenReasICPDCHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenReasICPDCHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenReasICPDCHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenReasICPDCHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenReasICPDCHSub1.setCellValue(model.getRegChannelSubType());
				headerCellRegPenReasICPDCHSub1.setCellStyle(style31);

				headerCellRegPenReasICPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
				headerCellRegPenReasICPDCHSub2.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
				headerCellRegPenReasICPDCHSub3.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
				headerCellRegPenReasICPDCHSub4.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
				headerCellRegPenReasICPDCHSub5.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
				headerCellRegPenReasICPDCHSub6.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
				headerCellRegPenReasICPDCHSub7.setCellStyle(styleRighAlign);

				headerCellRegPenReasICPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellRegPenReasICPDCHSub8.setCellStyle(styleRighAlign);

			}

			}
			
			
//===========================================================================================================================

			// Regulatory - Pending Reason ICICI Channel (Cams- MUMBAI)

			int drprIccm15 = 0, drprICcm11 = 0, drprICcm7 = 0, drprICcm5 = 0, drprICcm2 = 0, drprICcm = 0;
			String regPenRemICCMMu = "CAMS - MUMBAI";

			if (RegPenRemIcCAMUCount.size() > 0) {

				++prorow;
				XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);

				for (int indx = 0; indx < RegPenRemIcCAMUCount.size(); indx++) {
					XSSFCell headerCellRegPenIcCMMu = rowHeaderpd8.createCell(0);
					XSSFCell headerCellRegPenIcCMMu1 = rowHeaderpd8.createCell(1);
					XSSFCell headerCellRegPenIcCMMu2 = rowHeaderpd8.createCell(2);
					XSSFCell headerCellRegPenIcCMMu3 = rowHeaderpd8.createCell(3);
					XSSFCell headerCellRegPenIcCMMu4 = rowHeaderpd8.createCell(4);
					XSSFCell headerCellRegPenIcCMMu5 = rowHeaderpd8.createCell(5);
					XSSFCell headerCellRegPenIcCMMu6 = rowHeaderpd8.createCell(6);
					XSSFCell headerCellRegPenIcCMMu7 = rowHeaderpd8.createCell(7);

//	   					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

					if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						drprIccm15 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						drprICcm11 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						drprICcm7 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						drprICcm5 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						drprICcm2 += RegPenRemIcCAMUCount.get(indx).getCount();
					} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						drprICcm += RegPenRemIcCAMUCount.get(indx).getCount();
					}

					headerCellRegPenIcCMMu.setCellValue(regPenRemICCMMu);
					headerCellRegPenIcCMMu.setCellStyle(style32);

					headerCellRegPenIcCMMu1.setCellValue(drprIccm15 == 0 ? "" : formatter.format(drprIccm15));
					headerCellRegPenIcCMMu1.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu2.setCellValue(drprICcm11 == 0 ? "" : formatter.format(drprICcm11));
					headerCellRegPenIcCMMu2.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu3.setCellValue(drprICcm7 == 0 ? "" : formatter.format(drprICcm7));
					headerCellRegPenIcCMMu3.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu4.setCellValue(drprICcm5 == 0 ? "" : formatter.format(drprICcm5));
					headerCellRegPenIcCMMu4.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu5.setCellValue(drprICcm2 == 0 ? "" : formatter.format(drprICcm2));
					headerCellRegPenIcCMMu5.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu6.setCellValue(drprICcm == 0 ? "" : formatter.format(drprICcm));
					headerCellRegPenIcCMMu6.setCellStyle(styleRighAlignICOTH);

					headerCellRegPenIcCMMu7
							.setCellValue(formatter.format(drprIccm15 + drprICcm11 + drprICcm7 + drprICcm5 + drprICcm2 + drprICcm));
					headerCellRegPenIcCMMu7.setCellStyle(styleRighAlignICOTH);

//	   						

				}

				// Regulatory - Pending Reason ICIC (CAMS - Mumbai) Subtype

				int dRegpenResIcCAMUs15 = 0, dRegpenResIcCAMUs11 = 0, dRegResIcCAMUs7 = 0, dRegResIcCAMUs5 = 0,
						dRegpenResIcCAMUs2 = 0, dRegpenResIcCAMUs = 0;
				String remarkRegPenResIcCamsMUSub = "";

//	   					++prorow;

				List<FinOppsModel> regPenReasIcCAMUList=new ArrayList<>();
				
				for (int indx = 0; indx < RegPenReasIcCAMUList.size(); indx++) {

					if (!remarkRegPenResIcCamsMUSub.equalsIgnoreCase(RegPenReasIcCAMUList.get(indx).getStandardRemark())) {
						if ((remarkRegPenResIcCamsMUSub != null && !remarkRegPenResIcCamsMUSub.equals(""))) {

							
							FinOppsModel regModelpenCM = new FinOppsModel(remarkRegPenResIcCamsMUSub, 
									String.valueOf(dRegpenResIcCAMUs15),
									String.valueOf(dRegpenResIcCAMUs11), 
									String.valueOf(dRegResIcCAMUs7), 
									String.valueOf(dRegResIcCAMUs5),
									String.valueOf(dRegpenResIcCAMUs2), 
									String.valueOf(dRegpenResIcCAMUs),
									String.valueOf(dRegpenResIcCAMUs15
											+ dRegpenResIcCAMUs11 + dRegResIcCAMUs7 + dRegResIcCAMUs5 + dRegpenResIcCAMUs2 + dRegpenResIcCAMUs));
							regPenReasIcCAMUList.add(regModelpenCM);

						}
							
						remarkRegPenResIcCamsMUSub = RegPenReasIcCAMUList.get(indx).getStandardRemark();

						dRegpenResIcCAMUs15 = 0;
						dRegpenResIcCAMUs11 = 0;
						dRegResIcCAMUs7 = 0;
						dRegResIcCAMUs5 = 0;
						dRegpenResIcCAMUs2 = 0;
						dRegpenResIcCAMUs = 0;

					}

//	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//	   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dRegpenResIcCAMUs15 += RegPenReasIcCAMUList.get(indx).getCount();
					} else if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dRegpenResIcCAMUs11 += RegPenReasIcCAMUList.get(indx).getCount();
					} else if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dRegResIcCAMUs7 += RegPenReasIcCAMUList.get(indx).getCount();
					} else if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dRegResIcCAMUs5 += RegPenReasIcCAMUList.get(indx).getCount();
					} else if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dRegpenResIcCAMUs2 += RegPenReasIcCAMUList.get(indx).getCount();
					} else if (RegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dRegpenResIcCAMUs += RegPenReasIcCAMUList.get(indx).getCount();
					}
				}
				

				FinOppsModel regModelpenCM = new FinOppsModel(remarkRegPenResIcCamsMUSub, 
						String.valueOf(dRegpenResIcCAMUs15),
						String.valueOf(dRegpenResIcCAMUs11), 
						String.valueOf(dRegResIcCAMUs7), 
						String.valueOf(dRegResIcCAMUs5),
						String.valueOf(dRegpenResIcCAMUs2), 
						String.valueOf(dRegpenResIcCAMUs),
						String.valueOf(dRegpenResIcCAMUs15
								+ dRegpenResIcCAMUs11 + dRegResIcCAMUs7 + dRegResIcCAMUs5 + dRegpenResIcCAMUs2 + dRegpenResIcCAMUs));
				regPenReasIcCAMUList.add(regModelpenCM);
				
				
				Collections.sort(regPenReasIcCAMUList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});


				for (FinOppsModel model : regPenReasIcCAMUList) {
					
					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenIcCAMUSub8 = rowHeadernros.createCell(7);


					headerCellRegPenIcCAMUSub1.setCellValue(model.getRegChannelSubType());
					headerCellRegPenIcCAMUSub1.setCellStyle(style31);

					headerCellRegPenIcCAMUSub2.setCellValue(
							model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellRegPenIcCAMUSub2.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub3.setCellValue(
							model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellRegPenIcCAMUSub3.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub4.setCellValue(
							model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellRegPenIcCAMUSub4.setCellStyle(styleRighAlign);
					
					headerCellRegPenIcCAMUSub5.setCellValue(
							model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellRegPenIcCAMUSub5.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub6.setCellValue(
							model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellRegPenIcCAMUSub6.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub7.setCellValue(
							model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellRegPenIcCAMUSub7.setCellStyle(styleRighAlign);

					headerCellRegPenIcCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellRegPenIcCAMUSub8.setCellStyle(styleRighAlign);

				}
			}
			
// // ===========================================================================================================================


 				// Regulatory - Pending Reason (CAMS - CHENNAI) count


 				int drprcc15 = 0, drprcc11 = 0, drprcc7 = 0, drprcc5 = 0, drprcc2 = 0, drprcc = 0;
 				String regPenRemCMCh = "CAMS - CHENNAI";
 				
 				
 				if (RegPenRemIcCACHCount.size() > 0) {
 					
 					++prorow;
 					
 					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 				for (int indx = 0; indx < RegPenRemIcCACHCount.size(); indx++) {
 					
 					

 					XSSFCell headerCellRegPenResCMCh = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegPenResCMCh1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegPenResCMCh2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegPenResCMCh3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegPenResCMCh4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegPenResCMCh5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegPenResCMCh6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegPenResCMCh7 = rowHeaderpd.createCell(7);
 				
 					
 					

 					if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drprcc15 = RegPenRemIcCACHCount.get(indx).getCount();
 					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drprcc11 = RegPenRemIcCACHCount.get(indx).getCount();
 					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						drprcc7 = RegPenRemIcCACHCount.get(indx).getCount();
 					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drprcc5 = RegPenRemIcCACHCount.get(indx).getCount();
 					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drprcc2 = RegPenRemIcCACHCount.get(indx).getCount();
 					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drprcc = RegPenRemIcCACHCount.get(indx).getCount();
 					}
 					
 					
 					

 				
// 								 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
// 								 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

 					
 					headerCellRegPenResCMCh.setCellValue(regPenRemCMCh);
 					headerCellRegPenResCMCh.setCellStyle(style32);

 					headerCellRegPenResCMCh1.setCellValue(drprcc15 == 0 ? "" : formatter.format(drprcc15));
 					headerCellRegPenResCMCh1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh2.setCellValue(drprcc11 == 0 ? "" : formatter.format(drprcc11));
 					headerCellRegPenResCMCh2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh3.setCellValue(drprcc7 == 0 ? "" : formatter.format(drprcc7));
 					headerCellRegPenResCMCh3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh4.setCellValue(drprcc5 == 0 ? "" : formatter.format(drprcc5));
 					headerCellRegPenResCMCh4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh5.setCellValue(drprcc2 == 0 ? "" : formatter.format(drprcc2));
 					headerCellRegPenResCMCh5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh6.setCellValue(drprcc == 0 ? "" : formatter.format(drprcc));
 					headerCellRegPenResCMCh6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResCMCh7.setCellValue(formatter.format(drprcc15 + drprcc11 + drprcc7 + drprcc5 + drprcc2 + drprcc));
 					headerCellRegPenResCMCh7.setCellStyle(styleRighAlignICOTH);

 				}

 				// Regulatory - Pending Reason (CAMS - CHENNAI) Subtype

 				int dRegpenResIcCACHs15 = 0, dRegpenResIcCACHs11 = 0, dRegpenResIcCACHs7 = 0, dRegpenResIcCACHs5 = 0,
 						dRegpenResIcCACHs2 = 0, dRegpenResIcCACHs = 0;
 				String remarkRegPenResICamsCheSub = "";

 				
 				List<FinOppsModel> regPenReasIcCAChList= new ArrayList<>();
 				
 				for (int indx = 0; indx < RegPenReasIcCAChList.size(); indx++) {

 					if (!remarkRegPenResICamsCheSub.equalsIgnoreCase(RegPenReasIcCAChList.get(indx).getStandardRemark())) {
 						if ((remarkRegPenResICamsCheSub != null && !remarkRegPenResICamsCheSub.equals(""))) {
 							
 							
 							

 							FinOppsModel regModelIcCC = new FinOppsModel(remarkRegPenResICamsCheSub,
 										String.valueOf(dRegpenResIcCACHs15),
 										String.valueOf(dRegpenResIcCACHs11),
 										String.valueOf(dRegpenResIcCACHs7), 
 										String.valueOf(dRegpenResIcCACHs5),
 										String.valueOf(dRegpenResIcCACHs2),
 										String.valueOf(dRegpenResIcCACHs), 
 										String.valueOf(dRegpenResIcCACHs15
 												+ dRegpenResIcCACHs11 + dRegpenResIcCACHs7 + dRegpenResIcCACHs5 + dRegpenResIcCACHs2 + dRegpenResIcCACHs));
 							regPenReasIcCAChList.add(regModelIcCC);

           	}

 						remarkRegPenResICamsCheSub = RegPenReasIcCAChList.get(indx).getStandardRemark();

 						dRegpenResIcCACHs15 = 0;
 						dRegpenResIcCACHs11 = 0;
 						dRegpenResIcCACHs7 = 0;
 						dRegpenResIcCACHs5 = 0;
 						dRegpenResIcCACHs2 = 0;
 						dRegpenResIcCACHs = 0;

 					}

// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 					if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenResIcCACHs15 += RegPenReasIcCAChList.get(indx).getCount();
 					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegpenResIcCACHs11 += RegPenReasIcCAChList.get(indx).getCount();
 					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenResIcCACHs7 += RegPenReasIcCAChList.get(indx).getCount();
 					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenResIcCACHs5 += RegPenReasIcCAChList.get(indx).getCount();
 					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegpenResIcCACHs2 += RegPenReasIcCAChList.get(indx).getCount();
 					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenResIcCACHs += RegPenReasIcCAChList.get(indx).getCount();
 					}
 				}
 				

					FinOppsModel regModelIcCC = new FinOppsModel(remarkRegPenResICamsCheSub,
								String.valueOf(dRegpenResIcCACHs15),
								String.valueOf(dRegpenResIcCACHs11),
								String.valueOf(dRegpenResIcCACHs7), 
								String.valueOf(dRegpenResIcCACHs5),
								String.valueOf(dRegpenResIcCACHs2),
								String.valueOf(dRegpenResIcCACHs), 
								String.valueOf(dRegpenResIcCACHs15
										+ dRegpenResIcCACHs11 + dRegpenResIcCACHs7 + dRegpenResIcCACHs5 + dRegpenResIcCACHs2 + dRegpenResIcCACHs));
					regPenReasIcCAChList.add(regModelIcCC);
					
					

					Collections.sort(regPenReasIcCAChList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : regPenReasIcCAChList) {


 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenResICCACHSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenResICCACHSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenResICCACHSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenResICCACHSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenResICCACHSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenResICCACHSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenResICCACHSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenResICCACHSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenResICCACHSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenResICCACHSub1.setCellStyle(style31);

 					headerCellRegPenResICCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenResICCACHSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 					headerCellRegPenResICCACHSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenResICCACHSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenResICCACHSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenResICCACHSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenResICCACHSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenResICCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenResICCACHSub8.setCellStyle(styleRighAlign);

 				}
					
 				}
 			//============================================================================================================
 				// Regulatory - Pending Reason icici (DGSL)

 				int drpricdl15 = 0, drpricdl11 = 0, drpricdl7 = 0, drpricdl5 = 0, drpricdl2 = 0, drpricdl = 0;
 				String regPenRemDGCl = "DGSL";
 				
 				if(RegPenRemIcDGCLCount.size() > 0) {
 					
 					++prorow;
 					
 					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 				
 				for (int indx = 0; indx < RegPenRemIcDGCLCount.size(); indx++) {
 					
 					

 					XSSFCell headerCellRegPenResDGCL = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegPenResDGCL1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegPenResDGCL2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegPenResDGCL3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegPenResDGCL4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegPenResDGCL5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegPenResDGCL6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegPenResDGCL7 = rowHeaderpd.createCell(7);

 					
 					if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drpricdl15 += RegPenRemIcDGCLCount.get(indx).getCount();
 					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drpricdl11 += RegPenRemIcDGCLCount.get(indx).getCount();
 					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 						drpricdl7 += RegPenRemIcDGCLCount.get(indx).getCount();
 					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drpricdl5 += RegPenRemIcDGCLCount.get(indx).getCount();
 					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drpricdl2 += RegPenRemIcDGCLCount.get(indx).getCount();
 					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drpricdl += RegPenRemIcDGCLCount.get(indx).getCount();
 					}
 				
 				

// 									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
// 									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

 					
 					
 					
 					headerCellRegPenResDGCL.setCellValue(regPenRemDGCl);
 					headerCellRegPenResDGCL.setCellStyle(style32);

 					headerCellRegPenResDGCL1.setCellValue(drpricdl15 == 0 ? "" : formatter.format(drpricdl15));
 					headerCellRegPenResDGCL1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL2.setCellValue(drpricdl11 == 0 ? "" : formatter.format(drpricdl11));
 					headerCellRegPenResDGCL2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL3.setCellValue(drpricdl7 == 0 ? "" : formatter.format(drpricdl7));
 					headerCellRegPenResDGCL3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL4.setCellValue(drpricdl5 == 0 ? "" : formatter.format(drpricdl5));
 					headerCellRegPenResDGCL4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL5.setCellValue(drpricdl2 == 0 ? "" : formatter.format(drpricdl2));
 					headerCellRegPenResDGCL5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL6.setCellValue(drpricdl == 0 ? "" : formatter.format(drpricdl));
 					headerCellRegPenResDGCL6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResDGCL7
 							.setCellValue(formatter.format(drpricdl15 + drpricdl11 + drpricdl7 + drpricdl5 + drpricdl2 + drpricdl));
 					headerCellRegPenResDGCL7.setCellStyle(styleRighAlignICOTH);
 				}

 				// Regulatory - Pending Reason ICICC Channel(DGCL) Subtype

 				int dRegpenReasIcDGCLs15 = 0, dRegReasIcDGCLs11 = 0, dRegpenReasIcDGCLs7 = 0, dRegpenReasIcDGCLs5 = 0,
 						dRegReasIcDGCLs2 = 0, dRegpenReasIcDGCLs = 0;
 				String regPenReasReasIcDGCL = "";
 				
 				List<FinOppsModel> regPenReasoIcDGCLList=new ArrayList<>();

 				for (int indx = 0; indx < RegPenReasoIcDGCLList.size(); indx++) {

 					if (!regPenReasReasIcDGCL.equalsIgnoreCase(RegPenReasoIcDGCLList.get(indx).getStandardRemark())) {
 						if ((regPenReasReasIcDGCL != null && !regPenReasReasIcDGCL.equals(""))) {
 							
 							FinOppsModel regModelICDGCL = new FinOppsModel(regPenReasReasIcDGCL,
									String.valueOf(dRegpenReasIcDGCLs15),
									String.valueOf(dRegReasIcDGCLs11),
									String.valueOf(dRegpenReasIcDGCLs7), 
									String.valueOf(dRegpenReasIcDGCLs5),
									String.valueOf(dRegReasIcDGCLs2),
									String.valueOf(dRegpenReasIcDGCLs), 
									String.valueOf(dRegpenReasIcDGCLs15
											+ dRegReasIcDGCLs11 + dRegpenReasIcDGCLs7 + dRegpenReasIcDGCLs5 + dRegReasIcDGCLs2 + dRegpenReasIcDGCLs));
 							regPenReasoIcDGCLList.add(regModelICDGCL);
 							
 							

 						}

 						regPenReasReasIcDGCL = RegPenReasoIcDGCLList.get(indx).getStandardRemark();

 						dRegpenReasIcDGCLs15 = 0;
 						dRegReasIcDGCLs11 = 0;
 						dRegpenReasIcDGCLs7 = 0;
 						dRegpenReasIcDGCLs5 = 0;
 						dRegReasIcDGCLs2 = 0;
 						dRegpenReasIcDGCLs = 0;

 					}

// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 					if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenReasIcDGCLs15 += RegPenReasoIcDGCLList.get(indx).getCount();
 					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegReasIcDGCLs11 += RegPenReasoIcDGCLList.get(indx).getCount();
 					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenReasIcDGCLs7 += RegPenReasoIcDGCLList.get(indx).getCount();
 					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenReasIcDGCLs5 += RegPenReasoIcDGCLList.get(indx).getCount();
 					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegReasIcDGCLs2 += RegPenReasoIcDGCLList.get(indx).getCount();
 					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenReasIcDGCLs += RegPenReasoIcDGCLList.get(indx).getCount();
 					}
 				}
 				Collections.sort(regPenReasoIcDGCLList, new Comparator<FinOppsModel>() {
 					@Override
 					public int compare(FinOppsModel a1, FinOppsModel a2) {
 						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 					}
 				});

 				for (FinOppsModel model : regPenReasoIcDGCLList) {

 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenResDGCLSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenResICDGCLSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenResICDGCLSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenResICDGCLSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenResICDGCLSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenResICDGCLSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenResICDGCLSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenResICDGCLSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenResDGCLSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenResDGCLSub1.setCellStyle(style31);

 					headerCellRegPenResICDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenResICDGCLSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 					headerCellRegPenResICDGCLSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenResICDGCLSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenResICDGCLSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenResICDGCLSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenResICDGCLSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenResICDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenResICDGCLSub8.setCellStyle(styleRighAlign);

 				}
 				}
 				
//========================================================================================================================
 				// Regulatory - Pending Reason ICICI Channel (IPRU)

 				int drprICip15 = 0, drprICip11 = 0, drprICip7 = 0, drprICip5 = 0, drprICip2 = 0, drprICip = 0;
 				String regPenRemICip = "IPRU";

 				if (RegPenRemIcIPRUCount.size() > 0) {

 					++prorow;
 					XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

 					for (int indx = 0; indx < RegPenRemIcIPRUCount.size(); indx++) {
 						XSSFCell headerCellRegPenICip = rowHeaderpd9.createCell(0);
 						XSSFCell headerCellRegPenICip1 = rowHeaderpd9.createCell(1);
 						XSSFCell headerCellRegPenICip2 = rowHeaderpd9.createCell(2);
 						XSSFCell headerCellRegPenICip3 = rowHeaderpd9.createCell(3);
 						XSSFCell headerCellRegPenICip4 = rowHeaderpd9.createCell(4);
 						XSSFCell headerCellRegPenICip5 = rowHeaderpd9.createCell(5);
 						XSSFCell headerCellRegPenICip6 = rowHeaderpd9.createCell(6);
 						XSSFCell headerCellRegPenICip7 = rowHeaderpd9.createCell(7);

// 	   										 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
// 	   										 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

 						if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							drprICip15 += RegPenRemIcIPRUCount.get(indx).getCount();
 						} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							drprICip11 += RegPenRemIcIPRUCount.get(indx).getCount();
 						} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

 							drprICip7 += RegPenRemIcIPRUCount.get(indx).getCount();
 						} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							drprICip5 += RegPenRemIcIPRUCount.get(indx).getCount();
 						} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							drprICip2 += RegPenRemIcIPRUCount.get(indx).getCount();
 						} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							drprICip += RegPenRemIcIPRUCount.get(indx).getCount();
 						}

 						headerCellRegPenICip.setCellValue(regPenRemICip);
 						headerCellRegPenICip.setCellStyle(style32);

 						headerCellRegPenICip1.setCellValue(drprICip15 == 0 ? "" :formatter.format(drprICip15));
 						headerCellRegPenICip1.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip2.setCellValue(drprICip11 == 0 ? "" : formatter.format(drprICip11));
 						headerCellRegPenICip2.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip3.setCellValue(drprICip7 == 0 ? "" : formatter.format(drprICip7));
 						headerCellRegPenICip3.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip4.setCellValue(drprICip5 == 0 ? "" : formatter.format(drprICip5));
 						headerCellRegPenICip4.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip5.setCellValue(drprICip2 == 0 ? "" : formatter.format(drprICip2));
 						headerCellRegPenICip5.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip6.setCellValue(drprICip == 0 ? "" :  formatter.format(drprICip));
 						headerCellRegPenICip6.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICip7
 								.setCellValue(formatter.format(drprICip15 + drprICip11 + drprICip7 + drprICip5 + drprICip2 + drprICip));
 						headerCellRegPenICip7.setCellStyle(styleRighAlignICOTH);

 					}

 					// Regulatory - Pending Reason (IPRU) Subtype


 					int dRegpenResICips15 = 0, dRegpenResICips11 = 0, dRegpenResICips7 = 0, dRegpenResICips5 = 0, dRegpenResICips2 = 0,
 							dRegpenResICips = 0;
 					String remarkRegPenICipSub = "";
 					
 					List<FinOppsModel> regResIcipruList = new ArrayList<>();

 					for (int indx = 0; indx < RegPenResIcIpruList.size(); indx++) {

 						if (!remarkRegPenICipSub.equalsIgnoreCase(RegPenResIcIpruList.get(indx).getFinalRemark())) {
 							if ((remarkRegPenICipSub != null && !remarkRegPenICipSub.equals(""))) {
 								
 								
 								FinOppsModel regModelPenIP = new FinOppsModel(remarkRegPenICipSub, 
 										String.valueOf(dRegpenResICips15),
 										String.valueOf(dRegpenResICips11), 
 										String.valueOf(dRegpenResICips7), 
 										String.valueOf(dRegpenResICips5),
 										String.valueOf(dRegpenResICips2),
 										String.valueOf(dRegpenResICips),
 										String.valueOf(dRegpenResICips15
 												+ dRegpenResICips11 + dRegpenResICips7 + dRegpenResICips5 + dRegpenResICips2 + dRegpenResICips));
 								regResIcipruList.add(regModelPenIP);

 							}
 								
 							remarkRegPenICipSub = RegPenResIcIpruList.get(indx).getFinalRemark();

 							dRegpenResICips15 = 0;
 							dRegpenResICips11 = 0;
 							dRegpenResICips7 = 0;
 							dRegpenResICips5 = 0;
 							dRegpenResICips2 = 0;
 							dRegpenResICips = 0;

 						}

// 	   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 	   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 						if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							dRegpenResICips15 += RegPenResIcIpruList.get(indx).getCount();
 						} else if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							dRegpenResICips11 += RegPenResIcIpruList.get(indx).getCount();
 						} else if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 							dRegpenResICips7 += RegPenResIcIpruList.get(indx).getCount();
 						} else if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							dRegpenResICips5 += RegPenResIcIpruList.get(indx).getCount();
 						} else if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							dRegpenResICips2 += RegPenResIcIpruList.get(indx).getCount();
 						} else if (RegPenResIcIpruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							dRegpenResICips += RegPenResIcIpruList.get(indx).getCount();
 						}
 					}
 					
 					FinOppsModel regModelPenIP = new FinOppsModel(remarkRegPenICipSub, 
								String.valueOf(dRegpenResICips15),
								String.valueOf(dRegpenResICips11), 
								String.valueOf(dRegpenResICips7), 
								String.valueOf(dRegpenResICips5),
								String.valueOf(dRegpenResICips2),
								String.valueOf(dRegpenResICips),
								String.valueOf(dRegpenResICips15
										+ dRegpenResICips11 + dRegpenResICips7 + dRegpenResICips5 + dRegpenResICips2 + dRegpenResICips));
						regResIcipruList.add(regModelPenIP);
 					
 					Collections.sort(regResIcipruList, new Comparator<FinOppsModel>() {
 						@Override
 						public int compare(FinOppsModel a1, FinOppsModel a2) {
 							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 						}
 					});

 					for (FinOppsModel model : regResIcipruList) {



 						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 						XSSFCell headerCellRegPenOthip = rowHeadernros.createCell(0);
 						XSSFCell headerCellRegPenOthip1 = rowHeadernros.createCell(1);
 						XSSFCell headerCellRegPenOthip2 = rowHeadernros.createCell(2);
 						XSSFCell headerCellRegPenOthip3 = rowHeadernros.createCell(3);
 						XSSFCell headerCellRegPenOthip4 = rowHeadernros.createCell(4);
 						XSSFCell headerCellRegPenOthip5 = rowHeadernros.createCell(5);
 						XSSFCell headerCellRegPenOthip6 = rowHeadernros.createCell(6);
 						XSSFCell headerCellRegPenOthip7 = rowHeadernros.createCell(7);

 						headerCellRegPenOthip.setCellValue(model.getRegChannelSubType());
 						headerCellRegPenOthip.setCellStyle(style31);

 						headerCellRegPenOthip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 						headerCellRegPenOthip1.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
 						headerCellRegPenOthip2.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 						headerCellRegPenOthip3.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 						headerCellRegPenOthip4.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 						headerCellRegPenOthip5.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 						headerCellRegPenOthip6.setCellStyle(styleRighAlign);

 						headerCellRegPenOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 						headerCellRegPenOthip7.setCellStyle(styleRighAlign);

 					}
 				}
 				
 				
 				
//=====================================================================================================================
 				// Regulatory - Pending Reason ICICI Channel (DATAMATICS)

 				int drprICDa15 = 0, drprICDa11 = 0, drprICDa7 = 0, drprICDa5 = 0, drprICDa2 = 0, drprICDa = 0;
 				String regPenRemICDa = "DATAMATICS";

 				if (RegPenRemIcDaCount.size() > 0) {

 					++prorow;
 					XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

 					for (int indx = 0; indx < RegPenRemIcDaCount.size(); indx++) {
 						XSSFCell headerCellRegPenICda = rowHeaderpd9.createCell(0);
 						XSSFCell headerCellRegPenICda1 = rowHeaderpd9.createCell(1);
 						XSSFCell headerCellRegPenICda2 = rowHeaderpd9.createCell(2);
 						XSSFCell headerCellRegPenICda3 = rowHeaderpd9.createCell(3);
 						XSSFCell headerCellRegPenICda4 = rowHeaderpd9.createCell(4);
 						XSSFCell headerCellRegPenICda5 = rowHeaderpd9.createCell(5);
 						XSSFCell headerCellRegPenICda6 = rowHeaderpd9.createCell(6);
 						XSSFCell headerCellRegPenICda7 = rowHeaderpd9.createCell(7);

// 	   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
// 	   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

 						if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							drprICDa15 += RegPenRemIcDaCount.get(indx).getCount();
 						} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							drprICDa11 += RegPenRemIcDaCount.get(indx).getCount();
 						} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

 							drprICDa7 += RegPenRemIcDaCount.get(indx).getCount();
 						} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							drprICDa5 += RegPenRemIcDaCount.get(indx).getCount();
 						} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							drprICDa2 += RegPenRemIcDaCount.get(indx).getCount();
 						} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							drprICDa += RegPenRemIcDaCount.get(indx).getCount();
 						}

 						headerCellRegPenICda.setCellValue(regPenRemICDa);
 						headerCellRegPenICda.setCellStyle(style32);

 						headerCellRegPenICda1.setCellValue(drprICDa15 == 0 ? "" :formatter.format(drprICDa15));
 						headerCellRegPenICda1.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda2.setCellValue(drprICDa11 == 0 ? "" : formatter.format(drprICDa11));
 						headerCellRegPenICda2.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda3.setCellValue(drprICDa7 == 0 ? "" : formatter.format(drprICDa7));
 						headerCellRegPenICda3.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda4.setCellValue(drprICDa5 == 0 ? "" : formatter.format(drprICDa5));
 						headerCellRegPenICda4.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda5.setCellValue(drprICDa2 == 0 ? "" : formatter.format(drprICDa2));
 						headerCellRegPenICda5.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda6.setCellValue(drprICDa == 0 ? "" :  formatter.format(drprICDa));
 						headerCellRegPenICda6.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenICda7
 								.setCellValue(formatter.format(drprICDa15 + drprICDa11 + drprICDa7 + drprICDa5 + drprICDa2 + drprICDa));
 						headerCellRegPenICda7.setCellStyle(styleRighAlignICOTH);

 					}

 					
 					// Regulatory - Pending Reason (Datamatics) Subtype


 					int dRegpenICdas15 = 0, dRegpenICdas11 = 0, dRegpenICdas7 = 0, dRegpenICdas5 = 0, dRegpenICdas2 = 0,
 							dRegpenICdas = 0;
 					String remarkRegPenResdaSub = "";
 					
 					List<FinOppsModel> regPenResDALis = new ArrayList<>();

 					for (int indx = 0; indx < RegPenResDAList.size(); indx++) {

 						if (!remarkRegPenResdaSub.equalsIgnoreCase(RegPenResDAList.get(indx).getStandardRemark())) {
 							if ((remarkRegPenResdaSub != null && !remarkRegPenResdaSub.equals(""))) {
 								
 								
 								FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenResdaSub, 
 										String.valueOf(dRegpenICdas15),
 										String.valueOf(dRegpenICdas11), 
 										String.valueOf(dRegpenICdas7), 
 										String.valueOf(dRegpenICdas5),
 										String.valueOf(dRegpenICdas2),
 										String.valueOf(dRegpenICdas),
 										String.valueOf(dRegpenICdas15
 												+ dRegpenICdas11 + dRegpenICdas7 + dRegpenICdas5 + dRegpenICdas2 + dRegpenICdas));
 								regPenResDALis.add(regModelPenda);

 							}
 								
 							remarkRegPenResdaSub = RegPenResDAList.get(indx).getStandardRemark();

 							dRegpenICdas15 = 0;
 							dRegpenICdas11 = 0;
 							dRegpenICdas7 = 0;
 							dRegpenICdas5 = 0;
 							dRegpenICdas2 = 0;
 							dRegpenICdas = 0;

 						}

// 	   				   	//System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 	   				     //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 						if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							dRegpenICdas15 += RegPenResDAList.get(indx).getCount();
 						} else if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							dRegpenICdas11 += RegPenResDAList.get(indx).getCount();
 						} else if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 							dRegpenICdas7 += RegPenResDAList.get(indx).getCount();
 						} else if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							dRegpenICdas5 += RegPenResDAList.get(indx).getCount();
 						} else if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							dRegpenICdas2 += RegPenResDAList.get(indx).getCount();
 						} else if (RegPenResDAList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							dRegpenICdas += RegPenResDAList.get(indx).getCount();
 						}
 					}
 					
 					FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenResdaSub, 
 							String.valueOf(dRegpenICdas15),
 							String.valueOf(dRegpenICdas11), 
 							String.valueOf(dRegpenICdas7), 
 							String.valueOf(dRegpenICdas5),
 							String.valueOf(dRegpenICdas2),
 							String.valueOf(dRegpenICdas),
 							String.valueOf(dRegpenICdas15
 									+ dRegpenICdas11 + dRegpenICdas7 + dRegpenICdas5 + dRegpenICdas2 + dRegpenICdas));
 					regPenResDALis.add(regModelPenda);
 					
 					Collections.sort(regPenResDALis, new Comparator<FinOppsModel>() {
 						@Override
 						public int compare(FinOppsModel a1, FinOppsModel a2) {
 							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 						}
 					});

 					for (FinOppsModel model : regPenResDALis) {



 						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 						XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
 						XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
 						XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
 						XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
 						XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
 						XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
 						XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
 						XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

 						headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
 						headerCellRegPenOthda.setCellStyle(style31);

 						headerCellRegPenOthda1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 						headerCellRegPenOthda1.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
 						headerCellRegPenOthda2.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 						headerCellRegPenOthda3.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 						headerCellRegPenOthda4.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 						headerCellRegPenOthda5.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 						headerCellRegPenOthda6.setCellStyle(styleRighAlign);

 						headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 						headerCellRegPenOthda7.setCellStyle(styleRighAlign);

 					}
 				}



 // ===========================================================================================================================

 				// Regulatory pending reason other count
 		
 				
 				
 				int drproc15 = 0, drproc11 = 0, drproc7 = 0, drproc5 = 0, drproc2 = 0, drproc1 = 0;
 				String heading = "Other Channel";

 			
 				for (int indx = 0; indx < RegOthCount.size(); indx++) {

 					
 					if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drproc15 = RegOthCount.get(indx).getCount();

 					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drproc11 = RegOthCount.get(indx).getCount();

 					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						drproc7 = RegOthCount.get(indx).getCount();

 					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drproc5 = RegOthCount.get(indx).getCount();

 					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drproc2 = RegOthCount.get(indx).getCount();

 					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drproc1 = RegOthCount.get(indx).getCount();

 					}
 					

 					XSSFRow rowHeaderpv = sheet1.createRow(prorow);
 					XSSFCell headerCellRegPenResOthCount = rowHeaderpv.createCell(0);
 					XSSFCell headerCellRegPenResOthCount1 = rowHeaderpv.createCell(1);
 					XSSFCell headerCellRegPenResOthCount2 = rowHeaderpv.createCell(2);
 					XSSFCell headerCellRegPenResOthCount3 = rowHeaderpv.createCell(3);
 					XSSFCell headerCellRegPenResOthCount4 = rowHeaderpv.createCell(4);
 					XSSFCell headerCellRegPenResOthCount5 = rowHeaderpv.createCell(5);
 					XSSFCell headerCellRegPenResOthCount6 = rowHeaderpv.createCell(6);
 					XSSFCell headerCellRegPenResOthCount7 = rowHeaderpv.createCell(7);
 					

 					headerCellRegPenResOthCount.setCellValue(heading);
 					headerCellRegPenResOthCount.setCellStyle(style32);

 					headerCellRegPenResOthCount1.setCellValue(drproc15 == 0 ? "" : formatter.format(drproc15));
 					headerCellRegPenResOthCount1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount2.setCellValue(drproc11 == 0 ? "" : formatter.format(drproc11));
 					headerCellRegPenResOthCount2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount3.setCellValue(drproc7 == 0 ? "" : formatter.format(drproc7));
 					headerCellRegPenResOthCount3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount4.setCellValue(drproc5 == 0 ? "" : formatter.format(drproc5));
 					headerCellRegPenResOthCount4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount5.setCellValue(drproc2 == 0 ? "" : formatter.format(drproc2));
 					headerCellRegPenResOthCount5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount6.setCellValue(drproc1 == 0 ? "" : formatter.format(drproc1));
 					headerCellRegPenResOthCount6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthCount7.setCellValue(formatter.format(drproc15 + drproc11 + drproc7 + drproc5 + drproc2 + drproc1));
 					headerCellRegPenResOthCount7.setCellStyle(styleRighAlignICOTH);

// 							 //System.out.println("Ageing value: " + RegOthCount.get(indx).getCount());

 				

 				}

 		// ===========================================================================================================================

 				// Regulatory - Pending Reason Other channel (PRODATA - MUMBAI)


 				
 				int drprothpm15 = 0, drprothpm11 = 0, drprothpm7 = 0, drprothpm5 = 0, drprothpm2 = 0, drprothpm = 0;
 				String regPenRemOthPDMu = "PRODATA - MUMBAI";

 				if(RegPenRemOthPDMuCount.size() > 0) {
 					
 					++prorow;
 					
 					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 			
 		
 				for (int indx = 0; indx < RegPenRemOthPDMuCount.size(); indx++) {
 					XSSFCell headerCellRegPenReasOthPdMu = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegPenReasOthPdMu1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegPenReasOthPdMu2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegPenReasOthPdMu3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegPenReasOthPdMu4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegPenReasOthPdMu5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegPenReasOthPdMu6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegPenReasOthPdMu7 = rowHeaderpd.createCell(7);

 					

// 							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
// 							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

 					if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drprothpm15 += RegPenRemOthPDMuCount.get(indx).getCount();
 					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drprothpm11 += RegPenRemOthPDMuCount.get(indx).getCount();
 					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 						drprothpm7 += RegPenRemOthPDMuCount.get(indx).getCount();
 					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drprothpm5 += RegPenRemOthPDMuCount.get(indx).getCount();
 					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drprothpm2 += RegPenRemOthPDMuCount.get(indx).getCount();
 					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drprothpm += RegPenRemOthPDMuCount.get(indx).getCount();
 					}
 					
 					
 					headerCellRegPenReasOthPdMu.setCellValue(regPenRemOthPDMu);
 					headerCellRegPenReasOthPdMu.setCellStyle(style32);

 					headerCellRegPenReasOthPdMu1.setCellValue(drprothpm15 == 0 ? "" : formatter.format(drprothpm15));
 					headerCellRegPenReasOthPdMu1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu2.setCellValue(drprothpm11 == 0 ? "" : formatter.format(drprothpm11));
 					headerCellRegPenReasOthPdMu2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu3.setCellValue(drprothpm7 == 0 ? "" : formatter.format(drprothpm7));
 					headerCellRegPenReasOthPdMu3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu4.setCellValue(drprothpm5 == 0 ? "" :formatter.format(drprothpm5));
 					headerCellRegPenReasOthPdMu4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu5.setCellValue(drprothpm2 == 0 ? "" : formatter.format(drprothpm2));;
 					headerCellRegPenReasOthPdMu5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu6.setCellValue(drprothpm == 0 ? "" : formatter.format(drprothpm));
 					headerCellRegPenReasOthPdMu6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasOthPdMu7
 							.setCellValue(formatter.format(drprothpm15 + drprothpm11 + drprothpm7 + drprothpm5 + drprothpm2 + drprothpm));
 					headerCellRegPenReasOthPdMu7.setCellStyle(styleRighAlignICOTH);
 				}

 				// Regulatory - Pending Reason Other channel (PRODATA - MUMBAI) Subtype

 				int dRegpenReasothPDMUs15 = 0, dRegpenReasothPDMUs11 = 0, dRegpenReasothPDMUs7 = 0, dRegpenReasothPdMUs5 = 0,
 						dRegpenReasothPDMUs2 = 0, dRegpenReasothPDMUs = 0;
 				String remarkRegPenReasothPDMUSub = "";
 				
 				List<FinOppsModel> regPenReasOthPDMuList=new ArrayList<>();

 				for (int indx = 0; indx < RegPenReasOthPDMuList.size(); indx++) {

 					if (!remarkRegPenReasothPDMUSub.equalsIgnoreCase(RegPenReasOthPDMuList.get(indx).getStandardRemark())) {
 						if ((remarkRegPenReasothPDMUSub != null && !remarkRegPenReasothPDMUSub.equals(""))) {
 							
 							FinOppsModel regModelOthPM = new FinOppsModel(remarkRegPenReasothPDMUSub,
									String.valueOf(dRegpenReasothPDMUs15),
									String.valueOf(dRegpenReasothPDMUs11),
									String.valueOf(dRegpenReasothPDMUs7), 
									String.valueOf(dRegpenReasothPdMUs5),
									String.valueOf(dRegpenReasothPDMUs2),
									String.valueOf(dRegpenReasothPDMUs), 
									String.valueOf(dRegpenReasothPDMUs15
											+ dRegpenReasothPDMUs11 + dRegpenReasothPDMUs7 + dRegpenReasothPdMUs5 + dRegpenReasothPDMUs2 + dRegpenReasothPDMUs));
 							regPenReasOthPDMuList.add(regModelOthPM);


 						   						}

 						remarkRegPenReasothPDMUSub = RegPenReasOthPDMuList.get(indx).getStandardRemark();

 						dRegpenReasothPDMUs15 = 0;
 						dRegpenReasothPDMUs11 = 0;
 						dRegpenReasothPDMUs7 = 0;
 						dRegpenReasothPdMUs5 = 0;
 						dRegpenReasothPDMUs2 = 0;
 						dRegpenReasothPDMUs = 0;

 					}

 					if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenReasothPDMUs15 += RegPenReasOthPDMuList.get(indx).getCount();
 					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegpenReasothPDMUs11 += RegPenReasOthPDMuList.get(indx).getCount();
 					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenReasothPDMUs7 += RegPenReasOthPDMuList.get(indx).getCount();
 					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenReasothPdMUs5 += RegPenReasOthPDMuList.get(indx).getCount();
 					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegpenReasothPDMUs2 += RegPenReasOthPDMuList.get(indx).getCount();
 					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenReasothPDMUs += RegPenReasOthPDMuList.get(indx).getCount();
 					}
 				}
 				
 				FinOppsModel regModelOthPM = new FinOppsModel(remarkRegPenReasothPDMUSub,
						String.valueOf(dRegpenReasothPDMUs15),
						String.valueOf(dRegpenReasothPDMUs11),
						String.valueOf(dRegpenReasothPDMUs7), 
						String.valueOf(dRegpenReasothPdMUs5),
						String.valueOf(dRegpenReasothPDMUs2),
						String.valueOf(dRegpenReasothPDMUs), 
						String.valueOf(dRegpenReasothPDMUs15
								+ dRegpenReasothPDMUs11 + dRegpenReasothPDMUs7 + dRegpenReasothPdMUs5 + dRegpenReasothPDMUs2 + dRegpenReasothPDMUs));
					regPenReasOthPDMuList.add(regModelOthPM);
					
					

					Collections.sort(regPenReasOthPDMuList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : regPenReasOthPDMuList) {


 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenReasOthPDMUSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenReasOthPDMUSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenReasOthPDMUSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenReasOthPDMUSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenReasOthPDMUSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenReasOthPDMUSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenReasOthPDMUSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenReasOthPDMUSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenReasOthPDMUSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenReasOthPDMUSub1.setCellStyle(style31);

 					headerCellRegPenReasOthPDMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenReasOthPDMUSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 					headerCellRegPenReasOthPDMUSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenReasOthPDMUSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenReasOthPDMUSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenReasOthPDMUSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenReasOthPDMUSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthPDMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenReasOthPDMUSub8.setCellStyle(styleRighAlign);

 				}
 				
 				}
 //==================================================================================================================================
 				// Regulatory - Pending Reason Other Channel(PRODATA - CHENNAI)

 				 int drprothpc15 = 0, drprothpc11 = 0, drprothpc7 = 0, drprothpc5 = 0, drprothpc2 = 0, drprothpc = 0;
 					String regPenRemOthPDCh = "PRODATA-CHENNAI";
 				
 					
 					if (RegPenRemOthPDCHCount.size() > 0) {
 						++prorow;
 						
 	   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 					for (int indx = 0; indx < RegPenRemOthPDCHCount.size(); indx++) {
 					XSSFCell headerCellRegPenReasOthPDCh = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegPenResOthPDCh1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegPenResOthPDCh2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegPenResOthPDCh3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegPenResOthPDCh4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegPenResOthPDCh5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegPenResOthPDCh6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegPenResOthPDCh7 = rowHeaderpd.createCell(7);

 				//									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
// 									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

 					if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drprothpc15 += RegPenRemOthPDCHCount.get(indx).getCount();
 					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drprothpc11 += RegPenRemOthPDCHCount.get(indx).getCount();
 					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 						drprothpc7 += RegPenRemOthPDCHCount.get(indx).getCount();
 					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drprothpc5 += RegPenRemOthPDCHCount.get(indx).getCount();
 					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drprothpc2 += RegPenRemOthPDCHCount.get(indx).getCount();
 					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drprothpc += RegPenRemOthPDCHCount.get(indx).getCount();
 					}
 					
 					headerCellRegPenReasOthPDCh.setCellValue(regPenRemOthPDCh);
 					headerCellRegPenReasOthPDCh.setCellStyle(style32);

 					headerCellRegPenResOthPDCh1.setCellValue(drprothpc15 == 0 ? "" :  formatter.format(drprothpc15));
 					headerCellRegPenResOthPDCh1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh2.setCellValue(drprothpc11 == 0 ? "" :  formatter.format(drprothpc11));
 					headerCellRegPenResOthPDCh2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh3.setCellValue(drprothpc7 == 0 ? "" :  formatter.format(drprothpc7));
 					headerCellRegPenResOthPDCh3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh4.setCellValue(drprothpc5 == 0 ? "" :  formatter.format(drprothpc5));
 					headerCellRegPenResOthPDCh4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh5.setCellValue(drprothpc2 == 0 ? "" :  formatter.format(drprothpc2));
 					headerCellRegPenResOthPDCh5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh6.setCellValue(drprothpc == 0 ? "" : formatter.format(drprothpc));
 					headerCellRegPenResOthPDCh6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenResOthPDCh7
 							.setCellValue(formatter.format(drprothpc15 + drprothpc11 + drprothpc7 + drprothpc5 + drprothpc2 + drprothpc));
 					headerCellRegPenResOthPDCh7.setCellStyle(styleRighAlignICOTH);


 				}

 				// Regulatory - Pending Reason (Prodata - CHENNAI) Subtype

 				int dRegpenResOthPDCHs15 = 0, dRegpenResOthPDCHs11 = 0, dRegpenResOthPDCHs7 = 0, dRegpenResOthPDCHs5 = 0,
 						dRegpenResOthPDCHs2 = 0, dRegpenResOthPDCHs = 0;
 				String remarkRegPenResOthproCheSub = "";
 				
 				
 				List<FinOppsModel> regPenReasOthPDChList=new ArrayList<>();
 		
 				for (int indx = 0; indx < RegPenReasOthPDChList.size(); indx++) {

 					if (!remarkRegPenResOthproCheSub.equalsIgnoreCase(RegPenReasOthPDChList.get(indx).getStandardRemark())) {
 						if ((remarkRegPenResOthproCheSub != null && !remarkRegPenResOthproCheSub.equals(""))) {
 							
 							FinOppsModel regModelOthPC = new FinOppsModel(remarkRegPenResOthproCheSub,
									String.valueOf(dRegpenResOthPDCHs15),
									String.valueOf(dRegpenResOthPDCHs11),
									String.valueOf(dRegpenResOthPDCHs7), 
									String.valueOf(dRegpenResOthPDCHs5),
									String.valueOf(dRegpenResOthPDCHs2),
									String.valueOf(dRegpenResOthPDCHs), 
									String.valueOf(dRegpenResOthPDCHs15
											+ dRegpenResOthPDCHs11 + dRegpenResOthPDCHs7 + dRegpenResOthPDCHs5 + dRegpenResOthPDCHs2 + dRegpenResOthPDCHs));
 							regPenReasOthPDChList.add(regModelOthPC);

 							   						}

 						remarkRegPenResOthproCheSub = RegPenReasOthPDChList.get(indx).getStandardRemark();

 						dRegpenResOthPDCHs15 = 0;
 						dRegpenResOthPDCHs11 = 0;
 						dRegpenResOthPDCHs7 = 0;
 						dRegpenResOthPDCHs5 = 0;
 						dRegpenResOthPDCHs2 = 0;
 						dRegpenResOthPDCHs = 0;

 					}

// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 					if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenResOthPDCHs15 += RegPenReasOthPDChList.get(indx).getCount();
 					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegpenResOthPDCHs11 += RegPenReasOthPDChList.get(indx).getCount();
 					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenResOthPDCHs7 += RegPenReasOthPDChList.get(indx).getCount();
 					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenResOthPDCHs5 += RegPenReasOthPDChList.get(indx).getCount();
 					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegpenResOthPDCHs2 += RegPenReasOthPDChList.get(indx).getCount();
 					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenResOthPDCHs += RegPenReasOthPDChList.get(indx).getCount();
 					}
 				}

 				
 				FinOppsModel regModelOthPC = new FinOppsModel(remarkRegPenResOthproCheSub,
						String.valueOf(dRegpenResOthPDCHs15),
						String.valueOf(dRegpenResOthPDCHs11),
						String.valueOf(dRegpenResOthPDCHs7), 
						String.valueOf(dRegpenResOthPDCHs5),
						String.valueOf(dRegpenResOthPDCHs2),
						String.valueOf(dRegpenResOthPDCHs), 
						String.valueOf(dRegpenResOthPDCHs15
								+ dRegpenResOthPDCHs11 + dRegpenResOthPDCHs7 + dRegpenResOthPDCHs5 + dRegpenResOthPDCHs2 + dRegpenResOthPDCHs));
					regPenReasOthPDChList.add(regModelOthPC);
					

					Collections.sort(regPenReasOthPDChList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : regPenReasOthPDChList) {


 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenResOthPDCHSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenResOthPDCHSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenResOthPDCHSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenResOthPDCHSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenResOthPDCHSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenResOthPDCHSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenResOthPDCHSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenResOthPDCHSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenResOthPDCHSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenResOthPDCHSub1.setCellStyle(style31);

 					headerCellRegPenResOthPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenResOthPDCHSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 					headerCellRegPenResOthPDCHSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenResOthPDCHSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenResOthPDCHSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenResOthPDCHSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenResOthPDCHSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenResOthPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenResOthPDCHSub8.setCellStyle(styleRighAlign);

 				}
 					
 			}
 // ===========================================================================================================================


 	   				// Regulatory - Pending Reason Other Channel count (Cams- MUMBAI)
 	   				
 	   				 int drprOthcm15 = 0, drprOthcm11 = 0, drprOthcm7 = 0, drprOthcm5 = 0, drprOthcm2 = 0, drprOthcm = 0;
 	   					String regPenRemOthCMMu = "CAMS - MUMBAI";
 	   					
 	   					if (RegPenRemOthCAMUCount.size() > 0) {
 	   						
 	   						++prorow;
 	   						
 	   	   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 	   					

 	   			
 	   				for (int indx = 0; indx < RegPenRemOthCAMUCount.size(); indx++) {
 	   					XSSFCell headerCellRegPenReasOthCMMu = rowHeaderpd.createCell(0);
 	   					XSSFCell headerCellRegPenReasOthCMMu1 = rowHeaderpd.createCell(1);
 	   					XSSFCell headerCellRegPenReasOthCMMu2 = rowHeaderpd.createCell(2);
 	   					XSSFCell headerCellRegPenReasOthCMMu3 = rowHeaderpd.createCell(3);
 	   					XSSFCell headerCellRegPenReasOthCMMu4 = rowHeaderpd.createCell(4);
 	   					XSSFCell headerCellRegPenReasOthCMMu5 = rowHeaderpd.createCell(5);
 	   					XSSFCell headerCellRegPenReasOthCMMu6 = rowHeaderpd.createCell(6);
 	   					XSSFCell headerCellRegPenReasOthCMMu7 = rowHeaderpd.createCell(7);

 	   					

// 	   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
// 	   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

 	   					if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 	   						drprOthcm15 += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 	   						drprOthcm11 += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 	   						drprOthcm7 += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 	   						drprOthcm5 += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 	   						drprOthcm2 += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 	   						drprOthcm += RegPenRemOthCAMUCount.get(indx).getCount();
 	   					}
 	   					
 	   					
 	   					headerCellRegPenReasOthCMMu.setCellValue(regPenRemOthCMMu);
 	   					headerCellRegPenReasOthCMMu.setCellStyle(style32);

 	   					headerCellRegPenReasOthCMMu1.setCellValue(drprOthcm15 == 0 ? "" : formatter.format(drprOthcm15));
 	   					headerCellRegPenReasOthCMMu1.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu2.setCellValue(drprOthcm11 == 0 ? "" : formatter.format(drprOthcm11));
 	   					headerCellRegPenReasOthCMMu2.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu3.setCellValue(drprOthcm7 == 0 ? "" : formatter.format(drprOthcm7));
 	   					headerCellRegPenReasOthCMMu3.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu4.setCellValue(drprOthcm5 == 0 ? "" : formatter.format(drprOthcm5));
 	   					headerCellRegPenReasOthCMMu4.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu5.setCellValue(drprOthcm2 == 0 ? "" : formatter.format(drprOthcm2));
 	   					headerCellRegPenReasOthCMMu5.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu6.setCellValue(drprOthcm == 0 ? "" : formatter.format(drprOthcm));
 	   					headerCellRegPenReasOthCMMu6.setCellStyle(styleRighAlignICOTH);

 	   					headerCellRegPenReasOthCMMu7.setCellValue(formatter.format(drprOthcm15 + drprOthcm11 + drprOthcm7 + drprOthcm5 + drprOthcm2 + drprOthcm));
 	   					headerCellRegPenReasOthCMMu7.setCellStyle(styleRighAlignICOTH);
 	   				}

 	   				
 	   				// Regulatory - Pending Reason other  (CAMS -Mumbai) Subtype

 	   				int dRegpenReasOthCAMUs15 = 0, dRegpenReasOthCAMUs11 = 0, dRegpenReasOthCAMUs7 = 0, dRegpenReasOthCAMUs5 = 0, dRegpenReasOthCAMUs2 = 0,
 	   						dRegpenReasOthCAMUs = 0;
 	   				String remarkRegPenReasOthCamsMUSub = "";
 	   				
 	   				List<FinOppsModel> regPenReasOthCAMUList=new ArrayList<>();

 	   				for (int indx = 0; indx < RegPenReasOthCAMUList.size(); indx++) {

 	   					if (!remarkRegPenReasOthCamsMUSub.equalsIgnoreCase(RegPenReasOthCAMUList.get(indx).getStandardRemark())) {
 	   						if ((remarkRegPenReasOthCamsMUSub != null && !remarkRegPenReasOthCamsMUSub.equals(""))) {
 	   							
 	   							
 	   							

 	   							FinOppsModel regModelOthCM = new FinOppsModel(remarkRegPenReasOthCamsMUSub,
 	   										String.valueOf(dRegpenReasOthCAMUs15),
 	   										String.valueOf(dRegpenReasOthCAMUs11),
 	   										String.valueOf(dRegpenReasOthCAMUs7), 
 	   										String.valueOf(dRegpenReasOthCAMUs5),
 	   										String.valueOf(dRegpenReasOthCAMUs2),
 	   										String.valueOf(dRegpenReasOthCAMUs), 
 	   										String.valueOf(dRegpenReasOthCAMUs15
 	   												+ dRegpenReasOthCAMUs11 + dRegpenReasOthCAMUs7 + dRegpenReasOthCAMUs5 + dRegpenReasOthCAMUs2 + dRegpenReasOthCAMUs));
 	   							regPenReasOthCAMUList.add(regModelOthCM);

 	   						   						}

 	   						remarkRegPenReasOthCamsMUSub = RegPenReasOthCAMUList.get(indx).getStandardRemark();

 	   						dRegpenReasOthCAMUs15 = 0;
 	   						dRegpenReasOthCAMUs11 = 0;
 	   						dRegpenReasOthCAMUs7 = 0;
 	   						dRegpenReasOthCAMUs5 = 0;
 	   						dRegpenReasOthCAMUs2 = 0;
 	   						dRegpenReasOthCAMUs = 0;

 	   					}

// 	   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 	   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 	   					if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 	   						dRegpenReasOthCAMUs15 += RegPenReasOthCAMUList.get(indx).getCount();
 	   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 	   						dRegpenReasOthCAMUs11 += RegPenReasOthCAMUList.get(indx).getCount();
 	   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 	   						dRegpenReasOthCAMUs7 += RegPenReasOthCAMUList.get(indx).getCount();
 	   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 	   						dRegpenReasOthCAMUs5 += RegPenReasOthCAMUList.get(indx).getCount();
 	   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 	   						dRegpenReasOthCAMUs2 += RegPenReasOthCAMUList.get(indx).getCount();
 	   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 	   						dRegpenReasOthCAMUs += RegPenReasOthCAMUList.get(indx).getCount();
 	   					}
 	   				}

 	   				FinOppsModel regModelOthCM = new FinOppsModel(remarkRegPenReasOthCamsMUSub,
 								String.valueOf(dRegpenReasOthCAMUs15),
 								String.valueOf(dRegpenReasOthCAMUs11),
 								String.valueOf(dRegpenReasOthCAMUs7), 
 								String.valueOf(dRegpenReasOthCAMUs5),
 								String.valueOf(dRegpenReasOthCAMUs2),
 								String.valueOf(dRegpenReasOthCAMUs), 
 								String.valueOf(dRegpenReasOthCAMUs15
 										+ dRegpenReasOthCAMUs11 + dRegpenReasOthCAMUs7 + dRegpenReasOthCAMUs5 + dRegpenReasOthCAMUs2 + dRegpenReasOthCAMUs));
 					regPenReasOthCAMUList.add(regModelOthCM);
 					
 					Collections.sort(regPenReasOthCAMUList, new Comparator<FinOppsModel>() {
 						@Override
 						public int compare(FinOppsModel a1, FinOppsModel a2) {
 							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 						}
 					});

 					for (FinOppsModel model : regPenReasOthCAMUList) {

 	   				

 	   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub1 = rowHeadernros.createCell(0);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub2 = rowHeadernros.createCell(1);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub3 = rowHeadernros.createCell(2);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub4 = rowHeadernros.createCell(3);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub5 = rowHeadernros.createCell(4);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub6 = rowHeadernros.createCell(5);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub7 = rowHeadernros.createCell(6);
 	   					XSSFCell headerCellRegPenReaOthCAMUSub8 = rowHeadernros.createCell(7);



 	   					headerCellRegPenReaOthCAMUSub1.setCellValue(model.getRegChannelSubType());
 	   					headerCellRegPenReaOthCAMUSub1.setCellStyle(style31);

 	   					headerCellRegPenReaOthCAMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 	   					headerCellRegPenReaOthCAMUSub2.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 	   					headerCellRegPenReaOthCAMUSub3.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 	   					headerCellRegPenReaOthCAMUSub4.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 	   					headerCellRegPenReaOthCAMUSub5.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 	   					headerCellRegPenReaOthCAMUSub6.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 	   					headerCellRegPenReaOthCAMUSub7.setCellStyle(styleRighAlign);

 	   					headerCellRegPenReaOthCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 	   					headerCellRegPenReaOthCAMUSub8.setCellStyle(styleRighAlign);

 	   				}

 	   					}
				
 	   				   // ===========================================================================================================================
					
 					
 	   	   			
 	    				// Regulatory - Pending Reason  Other Channel (CAMS - CHENNAI)
 	    				
 	    				 
 	    					int drprOthcc15 = 0, drprOthcc11 = 0, drprOthcc7 = 0, drprOthcc5 = 0, drprOthcc2 = 0, drprOthcc = 0;
 	    					String regPenRemOthCMCh = "CAMS - CHENNAI";
 	    					
 	    					if(RegPenRemOthCACHCount.size() > 0) {
 	    						
 	    						++prorow;
 	    						
 	    	   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 	    					
 	    					
 	    				for (int indx = 0; indx < RegPenRemOthCACHCount.size(); indx++) {
 	    					XSSFCell headerCellRegPenReasOthCMCh = rowHeaderpd.createCell(0);
 	    					XSSFCell headerCellRegPenReasOthCMCh1 = rowHeaderpd.createCell(1);
 	    					XSSFCell headerCellRegPenReasOthCMCh2 = rowHeaderpd.createCell(2);
 	    					XSSFCell headerCellRegPenReasOthCMCh3 = rowHeaderpd.createCell(3);
 	    					XSSFCell headerCellRegPenReasOthCMCh4 = rowHeaderpd.createCell(4);
 	    					XSSFCell headerCellRegPenReasOthCMCh5 = rowHeaderpd.createCell(5);
 	    					XSSFCell headerCellRegPenReasOthCMCh6 = rowHeaderpd.createCell(6);
 	    					XSSFCell headerCellRegPenReasOthCMCh7 = rowHeaderpd.createCell(7);

 	    			

// 	    						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
// 	    						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

 	    					if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 	    						drprOthcc15 += RegPenRemOthCACHCount.get(indx).getCount();
 	    					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 	    						drprOthcc11 += RegPenRemOthCACHCount.get(indx).getCount();
 	    					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 	    						drprOthcc7 += RegPenRemOthCACHCount.get(indx).getCount();
 	    					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 	    						drprOthcc5 += RegPenRemOthCACHCount.get(indx).getCount();
 	    					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 	    						drprOthcc2 += RegPenRemOthCACHCount.get(indx).getCount();
 	    					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 	    						drprOthcc += RegPenRemOthCACHCount.get(indx).getCount();
 	    					}
 	    					
 	    					
 	    					headerCellRegPenReasOthCMCh.setCellValue(regPenRemOthCMCh);
 	    					headerCellRegPenReasOthCMCh.setCellStyle(style32);

 	    					headerCellRegPenReasOthCMCh1.setCellValue(drprOthcc15 == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh1.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh2.setCellValue(drprOthcc11 == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh2.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh3.setCellValue(drprOthcc7 == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh3.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh4.setCellValue(drprOthcc5 == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh4.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh5.setCellValue(drprOthcc2 == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh5.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh6.setCellValue(drprOthcc == 0 ? "" :  formatter.format(drprpm15));
 	    					headerCellRegPenReasOthCMCh6.setCellStyle(styleRighAlignICOTH);

 	    					headerCellRegPenReasOthCMCh7.setCellValue(formatter.format(drprOthcc15 + drprOthcc11 + drprOthcc7 + drprOthcc5 + drprOthcc2 + drprOthcc));
 	    					headerCellRegPenReasOthCMCh7.setCellStyle(styleRighAlignICOTH);
 	    				}

 	    				// Regulatory - Pending Reason other (CAMS - CHENNAI) Subtype

 	    				int dRegpenReasOthCACHs15 = 0, dRegpenReasOthCACHs11 = 0, dRegpenReasOthCACHs7 = 0, dRegpenReasOthCACHs5 = 0, dRegpenReasOthCACHs2 = 0,
 	    						dRegpenReasOthCACHs = 0;
 	    				String remarkRegPenReasOthCamsCheSub = "";
 	    				
 	    				List<FinOppsModel> regPenReasOthCAChList=new ArrayList<>();
 	    			
 	    				for (int indx = 0; indx < RegPenReasOthCAChList.size(); indx++) {

 	    					if (!remarkRegPenReasOthCamsCheSub.equalsIgnoreCase(RegPenReasOthCAChList.get(indx).getStandardRemark())) {
 	    						if ((remarkRegPenReasOthCamsCheSub != null && !remarkRegPenReasOthCamsCheSub.equals(""))) {
 	    							
 	    							FinOppsModel regModelOthCH = new FinOppsModel(remarkRegPenReasOthCamsCheSub,
 	 									String.valueOf(dRegpenReasOthCACHs15),
 	 									String.valueOf(dRegpenReasOthCACHs11),
 	 									String.valueOf(dRegpenReasOthCACHs7), 
 	 									String.valueOf(dRegpenReasOthCACHs5),
 	 									String.valueOf(dRegpenReasOthCACHs2),
 	 									String.valueOf(dRegpenReasOthCACHs), 
 	 									String.valueOf(dRegpenReasOthCACHs15
 	 											+ dRegpenReasOthCACHs11 + dRegpenReasOthCACHs7 + dRegpenReasOthCACHs5 + dRegpenReasOthCACHs2 + dRegpenReasOthCACHs));
 	    							regPenReasOthCAChList.add(regModelOthCH);

 	    						   						}

 	    						remarkRegPenReasOthCamsCheSub = RegPenReasOthCAChList.get(indx).getStandardRemark();

 	    						dRegpenReasOthCACHs15 = 0;
 	    						dRegpenReasOthCACHs11 = 0;
 	    						dRegpenReasOthCACHs7 = 0;
 	    						dRegpenReasOthCACHs5 = 0;
 	    						dRegpenReasOthCACHs2 = 0;
 	    						dRegpenReasOthCACHs = 0;

 	    					}

// 	    									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 	    									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 	    					if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 	    						dRegpenReasOthCACHs15 += RegPenReasOthCAChList.get(indx).getCount();
 	    					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 	    						dRegpenReasOthCACHs11 += RegPenReasOthCAChList.get(indx).getCount();
 	    					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 	    						dRegpenReasOthCACHs7 += RegPenReasOthCAChList.get(indx).getCount();
 	    					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 	    						dRegpenReasOthCACHs5 += RegPenReasOthCAChList.get(indx).getCount();
 	    					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 	    						dRegpenReasOthCACHs2 += RegPenReasOthCAChList.get(indx).getCount();
 	    					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 	    						dRegpenReasOthCACHs += RegPenReasOthCAChList.get(indx).getCount();
 	    					}
 	    				}
 	    				
 	    				FinOppsModel regModelOthCH = new FinOppsModel(remarkRegPenReasOthCamsCheSub,
 	 						String.valueOf(dRegpenReasOthCACHs15),
 	 						String.valueOf(dRegpenReasOthCACHs11),
 	 						String.valueOf(dRegpenReasOthCACHs7), 
 	 						String.valueOf(dRegpenReasOthCACHs5),
 	 						String.valueOf(dRegpenReasOthCACHs2),
 	 						String.valueOf(dRegpenReasOthCACHs), 
 	 						String.valueOf(dRegpenReasOthCACHs15
 	 								+ dRegpenReasOthCACHs11 + dRegpenReasOthCACHs7 + dRegpenReasOthCACHs5 + dRegpenReasOthCACHs2 + dRegpenReasOthCACHs));
 	 					regPenReasOthCAChList.add(regModelOthCH);
 	 					
 	 					Collections.sort(regPenReasOthCAChList, new Comparator<FinOppsModel>() {
 	 						@Override
 	 						public int compare(FinOppsModel a1, FinOppsModel a2) {
 	 							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 	 						}
 	 					});

 	 					for (FinOppsModel model : regPenReasOthCAChList) {

 	    					
 	    					
 	    					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 	    					XSSFCell headerCellRegPenReasOthCACHSub1 = rowHeadernros.createCell(0);
 	    					XSSFCell headerCellRegPenReasOthCACHSub2 = rowHeadernros.createCell(1);
 	    					XSSFCell headerCellRegPenReasOthCACHSub3 = rowHeadernros.createCell(2);
 	    					XSSFCell headerCellRegPenReasOthCACHSub4 = rowHeadernros.createCell(3);
 	    					XSSFCell headerCellRegPenReasOthCACHSub5 = rowHeadernros.createCell(4);
 	    					XSSFCell headerCellRegPenReasOthCACHSub6 = rowHeadernros.createCell(5);
 	    					XSSFCell headerCellRegPenReasOthCACHSub7 = rowHeadernros.createCell(6);
 	    					XSSFCell headerCellRegPenReasOthCACHSub8 = rowHeadernros.createCell(7);

 	    					headerCellRegPenReasOthCACHSub1.setCellValue(model.getRegChannelSubType());
 	    					headerCellRegPenReasOthCACHSub1.setCellStyle(style31);

 	    					headerCellRegPenReasOthCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 	    					headerCellRegPenReasOthCACHSub2.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 	    					headerCellRegPenReasOthCACHSub3.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 	    					headerCellRegPenReasOthCACHSub4.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 	    					headerCellRegPenReasOthCACHSub5.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 	    					headerCellRegPenReasOthCACHSub6.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 	    					headerCellRegPenReasOthCACHSub7.setCellStyle(styleRighAlign);

 	    					headerCellRegPenReasOthCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 	    					headerCellRegPenReasOthCACHSub8.setCellStyle(styleRighAlign);

 	    				}

 	    					}

// ===========================================================================================================================

 				// Regulatory - Pending Reason Other channel Count (DGSL)
 				


 				int drpeReasOthdl15 = 0, drpReasOthdl11 = 0, drpReasOthdl7 = 0, drpReasl5 = 0, drpReasOthdl2 = 0,
 						drpReasOthdl = 0;
 				String regPenReasOthDGCl = "DGSL";
 				
 				if(RegPenRemOthDGCLCount.size() > 0 ) {
 					
 	               ++prorow;
 			
					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 				for (int indx = 0; indx < RegPenRemOthDGCLCount.size(); indx++) {
 					XSSFCell headerCellRegPenReasDGCL = rowHeaderpd.createCell(0);
 					XSSFCell headerCellRegPenReasDGCL1 = rowHeaderpd.createCell(1);
 					XSSFCell headerCellRegPenReasDGCL2 = rowHeaderpd.createCell(2);
 					XSSFCell headerCellRegPenReasDGCL3 = rowHeaderpd.createCell(3);
 					XSSFCell headerCellRegPenReasDGCL4 = rowHeaderpd.createCell(4);
 					XSSFCell headerCellRegPenReasDGCL5 = rowHeaderpd.createCell(5);
 					XSSFCell headerCellRegPenReasDGCL6 = rowHeaderpd.createCell(6);
 					XSSFCell headerCellRegPenReasDGCL7 = rowHeaderpd.createCell(7);

 					
// 									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
// 									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

 					if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						drpeReasOthdl15 += RegPenRemOthDGCLCount.get(indx).getCount();
 					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						drpReasOthdl11 += RegPenRemOthDGCLCount.get(indx).getCount();
 					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 						drpReasOthdl7 += RegPenRemOthDGCLCount.get(indx).getCount();
 					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						drpReasl5 += RegPenRemOthDGCLCount.get(indx).getCount();
 					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						drpReasOthdl2 += RegPenRemOthDGCLCount.get(indx).getCount();
 					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						drpReasOthdl += RegPenRemOthDGCLCount.get(indx).getCount();
 					}
 					
 					
 					headerCellRegPenReasDGCL.setCellValue(regPenReasOthDGCl);
 					headerCellRegPenReasDGCL.setCellStyle(style32);

 					headerCellRegPenReasDGCL1.setCellValue(drpeReasOthdl15 == 0 ? "" : formatter.format(drpeReasOthdl15));
 					headerCellRegPenReasDGCL1.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL2.setCellValue(drpReasOthdl11 == 0 ? "" : formatter.format(drpReasOthdl11));
 					headerCellRegPenReasDGCL2.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL3.setCellValue(drpReasOthdl7 == 0 ? "" : formatter.format(drpReasOthdl7));
 					headerCellRegPenReasDGCL3.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL4.setCellValue(drpReasl5 == 0 ? "" : formatter.format(drpReasl5));
 					headerCellRegPenReasDGCL4.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL5.setCellValue(drpReasOthdl2 == 0 ? "" : formatter.format(drpReasOthdl2));
 					headerCellRegPenReasDGCL5.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL6.setCellValue(drpReasOthdl == 0 ? "" : formatter.format(drpReasOthdl));
 					headerCellRegPenReasDGCL6.setCellStyle(styleRighAlignICOTH);

 					headerCellRegPenReasDGCL7
 					.setCellValue(drpeReasOthdl15 + drpReasOthdl11 + drpReasOthdl7 + drpReasl5 + drpReasOthdl2 + drpReasOthdl);
 					headerCellRegPenReasDGCL7.setCellStyle(styleRighAlignICOTH);

 				}

 				// Regulatory - Pending Reason Other Channel(DGCL) Subtype

 				int dRegpenReasOthDGCLs15 = 0, dRegpenReasOthDGCLs11 = 0, dRegpenReasOthDGCLs7 = 0, dRegpenReasOthDGCLs5 = 0,
 						dRegpenReasOthDGCLs2 = 0, dRegpenReasOthDGCLs = 0;
 				String regPenReasOthDGCL = "";
 				
 				List<FinOppsModel> regPenReasOthDGCLList=new ArrayList<>();
 			
 				for (int indx = 0; indx < RegPenReasOthDGCLList.size(); indx++) {

 					if (!regPenReasOthDGCL.equalsIgnoreCase(RegPenReasOthDGCLList.get(indx).getStandardRemark())) {
 						if ((regPenReasOthDGCL != null && !regPenReasOthDGCL.equals(""))) {
 							
 							

 							FinOppsModel regModelOthPM = new FinOppsModel(regPenReasOthDGCL,
 										String.valueOf(dRegpenReasOthDGCLs15),
 										String.valueOf(dRegpenReasOthDGCLs11),
 										String.valueOf(dRegpenReasOthDGCLs7), 
 										String.valueOf(dRegpenReasOthDGCLs5),
 										String.valueOf(dRegpenReasOthDGCLs2),
 										String.valueOf(dRegpenReasOthDGCLs), 
 										String.valueOf(dRegpenReasOthDGCLs15
 												+ dRegpenReasOthDGCLs11 + dRegpenReasOthDGCLs7 + dRegpenReasOthDGCLs5 + dRegpenReasOthDGCLs2 + dRegpenReasOthDGCLs));
 							regPenReasOthDGCLList.add(regModelOthPM);

 						   	}

 						regPenReasOthDGCL = RegPenReasOthDGCLList.get(indx).getStandardRemark();

 						dRegpenReasOthDGCLs15 = 0;
 						dRegpenReasOthDGCLs11 = 0;
 						dRegpenReasOthDGCLs7 = 0;
 						dRegpenReasOthDGCLs5 = 0;
 						dRegpenReasOthDGCLs2 = 0;
 						dRegpenReasOthDGCLs = 0;

 					}

// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 					if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 						dRegpenReasOthDGCLs15 += RegPenReasOthDGCLList.get(indx).getCount();
 					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 						dRegpenReasOthDGCLs11 += RegPenReasOthDGCLList.get(indx).getCount();
 					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 						dRegpenReasOthDGCLs7 += RegPenReasOthDGCLList.get(indx).getCount();
 					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 						dRegpenReasOthDGCLs5 += RegPenReasOthDGCLList.get(indx).getCount();
 					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 						dRegpenReasOthDGCLs2 += RegPenReasOthDGCLList.get(indx).getCount();
 					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 						dRegpenReasOthDGCLs += RegPenReasOthDGCLList.get(indx).getCount();
 					}
 				}
 				
 				
 				FinOppsModel regModelOthPM = new FinOppsModel(regPenReasOthDGCL,
							String.valueOf(dRegpenReasOthDGCLs15),
							String.valueOf(dRegpenReasOthDGCLs11),
							String.valueOf(dRegpenReasOthDGCLs7), 
							String.valueOf(dRegpenReasOthDGCLs5),
							String.valueOf(dRegpenReasOthDGCLs2),
							String.valueOf(dRegpenReasOthDGCLs), 
							String.valueOf(dRegpenReasOthDGCLs15
									+ dRegpenReasOthDGCLs11 + dRegpenReasOthDGCLs7 + dRegpenReasOthDGCLs5 + dRegpenReasOthDGCLs2 + dRegpenReasOthDGCLs));
				regPenReasOthDGCLList.add(regModelOthPM);
				
				
				Collections.sort(regPenReasOthDGCLList, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : regPenReasOthDGCLList) {


 					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 					XSSFCell headerCellRegPenReasOthDGCLSub1 = rowHeadernros.createCell(0);
 					XSSFCell headerCellRegPenReasOthDGCLSub2 = rowHeadernros.createCell(1);
 					XSSFCell headerCellRegPenReasOthDGCLSub3 = rowHeadernros.createCell(2);
 					XSSFCell headerCellRegPenReasOthDGCLSub4 = rowHeadernros.createCell(3);
 					XSSFCell headerCellRegPenReasOthDGCLSub5 = rowHeadernros.createCell(4);
 					XSSFCell headerCellRegPenReasOthDGCLSub6 = rowHeadernros.createCell(5);
 					XSSFCell headerCellRegPenReasOthDGCLSub7 = rowHeadernros.createCell(6);
 					XSSFCell headerCellRegPenReasOthDGCLSub8 = rowHeadernros.createCell(7);

 					headerCellRegPenReasOthDGCLSub1.setCellValue(model.getRegChannelSubType());
 					headerCellRegPenReasOthDGCLSub1.setCellStyle(style31);

 					headerCellRegPenReasOthDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 					headerCellRegPenReasOthDGCLSub2.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 					headerCellRegPenReasOthDGCLSub3.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 					headerCellRegPenReasOthDGCLSub4.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 					headerCellRegPenReasOthDGCLSub5.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 					headerCellRegPenReasOthDGCLSub6.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 					headerCellRegPenReasOthDGCLSub7.setCellStyle(styleRighAlign);

 					headerCellRegPenReasOthDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 					headerCellRegPenReasOthDGCLSub8.setCellStyle(styleRighAlign);

 				}
 				}



 		// ===========================================================================================================================
 				
 				
 				
 				// Regulatory - Pending Reason Other Channel (IPRU)
 				
 				 int drprOthip15 = 0, drprOthip11 = 0, drprOthip7 = 0, drprOthip5 = 0, drprOthip2 = 0, drprOthip = 0;
 					String regPenRemOthip = "IPRU";
 					
 					if (RegPenRemOthIPRUCount.size() > 0 ) {
                          ++prorow;
 					
			        XSSFRow rowHeaderpd = sheet1.createRow(prorow);

 						for (int indx = 0; indx < RegPenRemOthIPRUCount.size(); indx++) {
 							XSSFCell headerCellRegPenOthip = rowHeaderpd.createCell(0);
 							XSSFCell headerCellRegPenOthip1 = rowHeaderpd.createCell(1);
 							XSSFCell headerCellRegPenOthip2 = rowHeaderpd.createCell(2);
 							XSSFCell headerCellRegPenOthip3 = rowHeaderpd.createCell(3);
 							XSSFCell headerCellRegPenOthip4 = rowHeaderpd.createCell(4);
 							XSSFCell headerCellRegPenOthip5 = rowHeaderpd.createCell(5);
 							XSSFCell headerCellRegPenOthip6 = rowHeaderpd.createCell(6);
 							XSSFCell headerCellRegPenOthip7 = rowHeaderpd.createCell(7);

// 								 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
// 								 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

 							if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 								drprOthip15 += RegPenRemOthIPRUCount.get(indx).getCount();
 							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 								drprOthip11 += RegPenRemOthIPRUCount.get(indx).getCount();
 							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 								drprOthip7 += RegPenRemOthIPRUCount.get(indx).getCount();
 							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 								drprOthip5 += RegPenRemOthIPRUCount.get(indx).getCount();
 							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 								drprOthip2 += RegPenRemOthIPRUCount.get(indx).getCount();
 							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 								drprOthip += RegPenRemOthIPRUCount.get(indx).getCount();
 							}
 							
 							headerCellRegPenOthip.setCellValue(regPenRemOthip);
 							headerCellRegPenOthip.setCellStyle(style32);

 							headerCellRegPenOthip1.setCellValue(drprOthip15 == 0 ? "" : formatter.format(drprOthip15));
 							headerCellRegPenOthip1.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip2.setCellValue(drprOthip11 == 0 ? "" : formatter.format(drprOthip11));
 							headerCellRegPenOthip2.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip3.setCellValue(drprOthip7 == 0 ? "" : formatter.format(drprOthip7));
 							headerCellRegPenOthip3.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip4.setCellValue(drprOthip5 == 0 ? "" : formatter.format(drprOthip5));
 							headerCellRegPenOthip4.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip5.setCellValue(drprOthip2 == 0 ? "" : formatter.format(drprOthip2));
 							headerCellRegPenOthip5.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip6.setCellValue(drprOthip == 0 ? "" : formatter.format(drprOthip));
 							headerCellRegPenOthip6.setCellStyle(styleRighAlignICOTH);

 							headerCellRegPenOthip7
 									.setCellValue(formatter.format(drprOthip15 + drprOthip11 + drprOthip7 + drprOthip5 + drprOthip2 + drprOthip));
 							headerCellRegPenOthip7.setCellStyle(styleRighAlignICOTH);

 							
 							
 							
 						}

 						// Regulatory - Pending Reason (IPRU) Subtype

 						int dRegpenReasoOthips15 = 0, dRegpenReasOthips11 = 0, dRegpenReasOthips7 = 0, dRegpenReasOthips5 = 0, dRegpenReasOthips2 = 0,
 								dRegpenReasOthips = 0;
 						String remarkRegPenReasOthipSub = "";
 						
 						List<FinOppsModel> regPenReasonOthipruList=new ArrayList<>();
 				
 						for (int indx = 0; indx < RegPenReasonOthipruList.size(); indx++) {

 							if (!remarkRegPenReasOthipSub.equalsIgnoreCase(RegPenReasonOthipruList.get(indx).getStandardRemark())) {
 								if ((remarkRegPenReasOthipSub != null && !remarkRegPenReasOthipSub.equals(""))) {
 									
 									FinOppsModel regModelOthIP = new FinOppsModel(remarkRegPenReasOthipSub,
 											String.valueOf(dRegpenReasoOthips15),
 											String.valueOf(dRegpenReasOthips11),
 											String.valueOf(dRegpenReasOthips7), 
 											String.valueOf(dRegpenReasOthips5),
 											String.valueOf(dRegpenReasOthips2),
 											String.valueOf(dRegpenReasOthips), 
 											String.valueOf(dRegpenReasoOthips15
 													+ dRegpenReasOthips11 + dRegpenReasOthips7 + dRegpenReasOthips5 + dRegpenReasOthips2 + dRegpenReasOthips));
 									regPenReasonOthipruList.add(regModelOthIP);
 								}

 								
 								remarkRegPenReasOthipSub = RegPenReasonOthipruList.get(indx).getStandardRemark();

 								dRegpenReasoOthips15 = 0;
 								dRegpenReasOthips11 = 0;
 								dRegpenReasOthips7 = 0;
 								dRegpenReasOthips5 = 0;
 								dRegpenReasOthips2 = 0;
 								dRegpenReasOthips = 0;

 							}

// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 							if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 								dRegpenReasoOthips15 += RegPenReasonOthipruList.get(indx).getCount();
 							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 								dRegpenReasOthips11 += RegPenReasonOthipruList.get(indx).getCount();
 							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 								dRegpenReasOthips7 += RegPenReasonOthipruList.get(indx).getCount();
 							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 								dRegpenReasOthips5 += RegPenReasonOthipruList.get(indx).getCount();
 							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 								dRegpenReasOthips2 += RegPenReasonOthipruList.get(indx).getCount();
 							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 								dRegpenReasOthips += RegPenReasonOthipruList.get(indx).getCount();
 							}
 						}

 						FinOppsModel regModelOthIP = new FinOppsModel(remarkRegPenReasOthipSub,
									String.valueOf(dRegpenReasoOthips15),
									String.valueOf(dRegpenReasOthips11),
									String.valueOf(dRegpenReasOthips7), 
									String.valueOf(dRegpenReasOthips5),
									String.valueOf(dRegpenReasOthips2),
									String.valueOf(dRegpenReasOthips), 
									String.valueOf(dRegpenReasoOthips15
											+ dRegpenReasOthips11 + dRegpenReasOthips7 + dRegpenReasOthips5 + dRegpenReasOthips2 + dRegpenReasOthips));
							regPenReasonOthipruList.add(regModelOthIP);
							
							
							Collections.sort(regPenReasonOthipruList, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : regPenReasonOthipruList) {
							


 							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 							XSSFCell headerCellRegPenReasOthip = rowHeadernros.createCell(0);
 							XSSFCell headerCellRegPenReasOthip1 = rowHeadernros.createCell(1);
 							XSSFCell headerCellRegPenReasOthip2 = rowHeadernros.createCell(2);
 							XSSFCell headerCellRegPenReasOthip3 = rowHeadernros.createCell(3);
 							XSSFCell headerCellRegPenReasOthip4 = rowHeadernros.createCell(4);
 							XSSFCell headerCellRegPenReasOthip5 = rowHeadernros.createCell(5);
 							XSSFCell headerCellRegPenReasOthip6 = rowHeadernros.createCell(6);
 							XSSFCell headerCellRegPenReasOthip7 = rowHeadernros.createCell(7);


 							headerCellRegPenReasOthip.setCellValue(model.getRegChannelSubType());
 							headerCellRegPenReasOthip.setCellStyle(style31);

 							headerCellRegPenReasOthip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
 							headerCellRegPenReasOthip1.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 							headerCellRegPenReasOthip2.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 							headerCellRegPenReasOthip3.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 							headerCellRegPenReasOthip4.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 							headerCellRegPenReasOthip5.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 							headerCellRegPenReasOthip6.setCellStyle(styleRighAlign);

 							headerCellRegPenReasOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 							headerCellRegPenReasOthip7.setCellStyle(styleRighAlign);

 						}
 						
 					}
 					
 					
 					
 	//=====================================================================================================================
 							// Regulatory - Pending Reason ICI Channel (DATAMATICS)

 							int drprOthDa15 = 0, drprOthDa11 = 0, drprOthDa7 = 0, drprOthDa5 = 0, drprOthDa2 = 0, drprOthDa = 0;
 							String nonRegPenRemICDa = "DATAMATICS";

 							if (RegPenRemOthDaCount.size() > 0) {

 								++prorow;
 								XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

 								for (int indx = 0; indx < RegPenRemOthDaCount.size(); indx++) {
 									XSSFCell headerCellRegPenICda = rowHeaderpd9.createCell(0);
 									XSSFCell headerCellRegPenICda1 = rowHeaderpd9.createCell(1);
 									XSSFCell headerCellRegPenICda2 = rowHeaderpd9.createCell(2);
 									XSSFCell headerCellRegPenICda3 = rowHeaderpd9.createCell(3);
 									XSSFCell headerCellRegPenICda4 = rowHeaderpd9.createCell(4);
 									XSSFCell headerCellRegPenICda5 = rowHeaderpd9.createCell(5);
 									XSSFCell headerCellRegPenICda6 = rowHeaderpd9.createCell(6);
 									XSSFCell headerCellRegPenICda7 = rowHeaderpd9.createCell(7);

// 				   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
// 				   										 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

 									if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 										drprOthDa15 += RegPenRemIcDaCount.get(indx).getCount();
 									} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 										drprOthDa11 += RegPenRemIcDaCount.get(indx).getCount();
 									} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

 										drprOthDa7 += RegPenRemIcDaCount.get(indx).getCount();
 									} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 										drprOthDa5 += RegPenRemIcDaCount.get(indx).getCount();
 									} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 										drprOthDa2 += RegPenRemIcDaCount.get(indx).getCount();
 									} else if (RegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 										drprOthDa += RegPenRemIcDaCount.get(indx).getCount();
 									}

 									headerCellRegPenICda.setCellValue(nonRegPenRemICDa);
 									headerCellRegPenICda.setCellStyle(style32);

 									headerCellRegPenICda1.setCellValue(drprOthDa15 == 0 ? "" :formatter.format(drprOthDa15));
 									headerCellRegPenICda1.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda2.setCellValue(drprOthDa11 == 0 ? "" : formatter.format(drprOthDa11));
 									headerCellRegPenICda2.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda3.setCellValue(drprOthDa7 == 0 ? "" : formatter.format(drprOthDa7));
 									headerCellRegPenICda3.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda4.setCellValue(drprOthDa5 == 0 ? "" : formatter.format(drprOthDa5));
 									headerCellRegPenICda4.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda5.setCellValue(drprOthDa2 == 0 ? "" : formatter.format(drprOthDa2));
 									headerCellRegPenICda5.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda6.setCellValue(drprOthDa == 0 ? "" :  formatter.format(drprICDa));
 									headerCellRegPenICda6.setCellStyle(styleRighAlignICOTH);

 									headerCellRegPenICda7
 											.setCellValue(formatter.format(drprOthDa15 + drprOthDa11 + drprOthDa7 + drprOthDa5 + drprOthDa2 + drprOthDa));
 									headerCellRegPenICda7.setCellStyle(styleRighAlignICOTH);

 								}

 								// Regulatory - Pending Remark's (Datamatics) Subtype  Other channel


 								int dRegpenOthdas15 = 0, dRegpenOthdas11 = 0, dRegpenOthdas7 = 0, dRegpenOthdas5 = 0, dRegpenOthdas2 = 0,
 										dRegpenOthdas = 0;
 								String remarkRegPenOthdaSub = "";
 								
 								List<FinOppsModel> regPenResOthDaLi = new ArrayList<>();

 								for (int indx = 0; indx < RegPenResOthDaList.size(); indx++) {

 									if (!remarkRegPenOthdaSub.equalsIgnoreCase(RegPenResOthDaList.get(indx).getStandardRemark())) {
 										if ((remarkRegPenOthdaSub != null && !remarkRegPenOthdaSub.equals(""))) {
 											
 											
 											FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenOthdaSub, 
 													String.valueOf(dRegpenOthdas15),
 													String.valueOf(dRegpenOthdas11), 
 													String.valueOf(dRegpenOthdas7), 
 													String.valueOf(dRegpenOthdas5),
 													String.valueOf(dRegpenOthdas2),
 													String.valueOf(dRegpenOthdas),
 													String.valueOf(dRegpenOthdas15
 															+ dRegpenOthdas11 + dRegpenOthdas7 + dRegpenOthdas5 + dRegpenOthdas2 + dRegpenOthdas));
 											regPenResOthDaLi.add(regModelPenda);

 										}
 											
 										remarkRegPenOthdaSub = RegPenResOthDaList.get(indx).getStandardRemark();

 										dRegpenOthdas15 = 0;
 										dRegpenOthdas11 = 0;
 										dRegpenOthdas7 = 0;
 										dRegpenOthdas5 = 0;
 										dRegpenOthdas2 = 0;
 										dRegpenOthdas = 0;

 									}

// 				   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 				   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 									if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 										dRegpenOthdas15 += RegPenResOthDaList.get(indx).getCount();
 									} else if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 										dRegpenOthdas11 += RegPenResOthDaList.get(indx).getCount();
 									} else if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 										dRegpenOthdas7 += RegPenResOthDaList.get(indx).getCount();
 									} else if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 										dRegpenOthdas5 += RegPenResOthDaList.get(indx).getCount();
 									} else if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 										dRegpenOthdas2 += RegPenResOthDaList.get(indx).getCount();
 									} else if (RegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 										dRegpenOthdas += RegPenResOthDaList.get(indx).getCount();
 									}
 								}
 								
 								FinOppsModel regModelPenda = new FinOppsModel(remarkRegPenOthdaSub, 
 										String.valueOf(dRegpenOthdas15),
 										String.valueOf(dRegpenOthdas11), 
 										String.valueOf(dRegpenOthdas7), 
 										String.valueOf(dRegpenOthdas5),
 										String.valueOf(dRegpenOthdas2),
 										String.valueOf(dRegpenOthdas),
 										String.valueOf(dRegpenOthdas15
 												+ dRegpenOthdas11 + dRegpenOthdas7 + dRegpenOthdas5 + dRegpenOthdas2 + dRegpenOthdas));
 								regPenResOthDaLi.add(regModelPenda);
 								
 								Collections.sort(regPenResOthDaLi, new Comparator<FinOppsModel>() {
 									@Override
 									public int compare(FinOppsModel a1, FinOppsModel a2) {
 										return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 									}
 								});

 								for (FinOppsModel model : regPenResOthDaLi) {



 									XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 									XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
 									XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
 									XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
 									XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
 									XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
 									XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
 									XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
 									XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

 									headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
 									headerCellRegPenOthda.setCellStyle(style31);

 									headerCellRegPenOthda1.setCellValue(dRegpenOthdas15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
 									headerCellRegPenOthda1.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda2.setCellValue(dRegpenOthdas11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 									headerCellRegPenOthda2.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda3.setCellValue(dRegpenOthdas7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 									headerCellRegPenOthda3.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda4.setCellValue(dRegpenOthdas5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 									headerCellRegPenOthda4.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda5.setCellValue(dRegpenOthdas2 == 0 ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 									headerCellRegPenOthda5.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda6.setCellValue(dRegpenOthdas == 0 ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 									headerCellRegPenOthda6.setCellStyle(styleRighAlign);

 									headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 									headerCellRegPenOthda7.setCellStyle(styleRighAlign);

 								}
 							}


 					 //==========================================================================================================================================================================
 						// Grand Total pending reason 

 						XSSFRow grandTotalRegPenReasRow = sheet1.createRow(++prorow);
 						XSSFCell grandTotalRegPenResCell1 = grandTotalRegPenReasRow.createCell(0);
 						XSSFCell grandTotalRegPenResCell2 = grandTotalRegPenReasRow.createCell(1);
 						XSSFCell grandTotalRegPenResCell3 = grandTotalRegPenReasRow.createCell(2);
 						XSSFCell grandTotalRegPenResCell4 = grandTotalRegPenReasRow.createCell(3);
 						XSSFCell grandTotalRegPenResCell5 = grandTotalRegPenReasRow.createCell(4);
 						XSSFCell grandTotalRegPenResCell6 = grandTotalRegPenReasRow.createCell(5);
 						XSSFCell grandTotalRegPenResCell7 = grandTotalRegPenReasRow.createCell(6);
 						XSSFCell grandTotalRegPenResCell8 = grandTotalRegPenReasRow.createCell(7);

 						grandTotalRegPenResCell1.setCellValue("Grand Total");
 						grandTotalRegPenResCell1.setCellStyle(style30);

 						grandTotalRegPenResCell2.setCellValue(formatter.format(drpic15 + drproc15));
 						grandTotalRegPenResCell2.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell3.setCellValue(formatter.format(drpic11 + drproc11));
 						grandTotalRegPenResCell3.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell4.setCellValue(formatter.format(drpicp7 + drproc7));
 						grandTotalRegPenResCell4.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell5.setCellValue(formatter.format(drpicp5 + drproc5));
 						grandTotalRegPenResCell5.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell6.setCellValue(formatter.format(drpic2 + drproc2));
 						grandTotalRegPenResCell6.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell7.setCellValue(formatter.format(drpic + drproc1));
 						grandTotalRegPenResCell7.setCellStyle(styleRighAligngt);

 						grandTotalRegPenResCell8.setCellValue(formatter.format((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
 								+ (drproc15 + drproc11 + drproc7 + drproc5 + drproc2 + drproc1)));
 						grandTotalRegPenResCell8.setCellStyle(styleRighAligngt);

 //==========================================================================================================================================================================


    }

    
    private void eigNonRegPenReasonSubTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
    	
    	
		String dateStr=sdf.format(new Date());

  	  
  	  
  	  
    	++prorow;
    	
    	//ICICI CHanneL
    	
     List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");
   	  
     List<FinopsPayoutMisModel> NonRegPenRemPDMuCount = finopsMISRepoImpl.MisNonRegPenRemIcPDMUCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasPDMuList = finopsMISRepoImpl.MisPivotNonRegPenReasIcList("Non Regulatory");
      
    
     List<FinopsPayoutMisModel> NonRegPenRemIcPDCHCount =finopsMISRepoImpl.MisNonRegPenRemIcPDCHCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasIcPDChList = finopsMISRepoImpl.MisPivotNonRegPenReasonIcPDCHList("Non Regulatory");

     
     
     
		List<FinopsPayoutMisModel> NonRegPenRemIcCAMuCount = finopsMISRepoImpl.MisNonRegPenRemIcCAMUCount("Non Regulatory");

   	List<FinopsPayoutMisModel> nonRegPenReasIcCAMUList =finopsMISRepoImpl.MisPivotNonRegPenResIcCAMUList("Non Regulatory");

     
     List<FinopsPayoutMisModel> NonRegPenRemIcCACHCount =finopsMISRepoImpl.MisNonRegPenRemIcCACHCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasIcCAChList = finopsMISRepoImpl.MisPivotNonRegPenReasonIcCACHList("Non Regulatory");

  
     List<FinopsPayoutMisModel> nonRegPenRemIcDGCLCount = finopsMISRepoImpl.MisNonRegPenReasonIcDGCLCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasoIcDGCLList = finopsMISRepoImpl.MisNonRegPenReasonIcDGCLList("Non Regulatory");

   	
     List<FinopsPayoutMisModel> NonRegPenRemIcIPRUCount =finopsMISRepoImpl.MisNonRegPenRemIcIPRUCount("Non Regulatory");

     List<FinopsPayoutMisModel> NonRegPenResIcipruList =finopsMISRepoImpl.MisPivotNonRegPenResIcIPRUList("Non Regulatory");
     
     
     
		
	List<FinopsPayoutMisModel> NonRegPenRemIcDaCount = finopsMISRepoImpl.MisNonRegPenRemIcDaCount("Non Regulatory");

	List<FinopsPayoutMisModel> NonRegPenResIcDaList = finopsMISRepoImpl.MisPivotNonRegPenRemIcDaList("Non Regulatory");


     //other channel
     
		List<FinopsPayoutMisModel> NonRegOthCount = finopsMISRepoImpl.MisPivotNonRegOthCount("Non Regulatory");

	  List<FinopsPayoutMisModel> NonRegPenRemOthPDMuCount = finopsMISRepoImpl.MisNonRegPenRemOthPDMUCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasOthPDMuList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDMUList("Non Regulatory");
    
     List<FinopsPayoutMisModel> NonRegPenRemOthPDCHCount = finopsMISRepoImpl.MisNonRegPenRemOthPDCHCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasOthPDChList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDCHList("Non Regulatory");

     List<FinopsPayoutMisModel> NonRegPenRemOthCAMUCount = finopsMISRepoImpl.MisNonRegPenRemOthCAMUCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasOthCAMUList = finopsMISRepoImpl.MisPivotRegPenReasonOthCAMUList("Non Regulatory");

	List<FinopsPayoutMisModel> NonRegPenRemOthCACHCount = finopsMISRepoImpl.MisNonRegPenRemOthCACHCount("Non Regulatory");

     List<FinopsPayoutMisModel> NonRegPenReasOthCAChList = finopsMISRepoImpl.MisPivotRegPenReasonOthCACHList("Non Regulatory");
	
     
    
     
		
     
		List<FinopsPayoutMisModel> NonRegPenRemOthDGCLCount = finopsMISRepoImpl.MisNonRegPenRemOthDGCLCount("Non Regulatory");

     List<FinopsPayoutMisModel> nonRegPenReasOthDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonOthDGCLList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthIPRUCount = finopsMISRepoImpl.MisNonRegPenRemOthIPRUCount("Non Regulatory");

     		
     List<FinopsPayoutMisModel> nonRegPenReasonOthipruList = finopsMISRepoImpl.MisPivotRegPenReasonOthIPRUList("Non Regulatory");
     
     
 	List<FinopsPayoutMisModel> NonRegPenRemOthDaCount = finopsMISRepoImpl.MisNonRegPenRemOthDaCount("Non Regulatory");

	List<FinopsPayoutMisModel> NonRegPenResOthDaList = finopsMISRepoImpl.MisPivotRegPenReasonOthDaList("Non Regulatory");


     		

     	
		  

   	  


   		

   	   
   	   
   	  XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(false);
		font31.setFontHeightInPoints((short) 11);

		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(false);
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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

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
//     	sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
		styleRighAlign.setFont(font30);
		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
		styleRighAlign.setBorderTop(BorderStyle.THIN);
		styleRighAlign.setBorderBottom(BorderStyle.THIN);
		styleRighAlign.setBorderRight(BorderStyle.THIN);
		styleRighAlign.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
		styleRighAlignICOTH.setFont(font32);
		styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
		styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
		styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
		styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
		styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);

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


   		
   	    XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
   		XSSFCell TatOpenCellnonRegRes = TATOpenCallsRowNR.createCell(0);


   		TatOpenCellnonRegRes.setCellValue("'TAT Wise Sub Types Open Call Reason's  as of "+dateStr);
   		TatOpenCellnonRegRes.setCellStyle(style30);




   		XSSFRow NonRegPendingResRow= sheet1.createRow(++prorow);
   		XSSFCell TatOpenNonRegResCell1 = NonRegPendingResRow.createCell(0);
   		XSSFCell TatOpenNonRegResCell2 = NonRegPendingResRow.createCell(1);
   		XSSFCell TatOpenNonRegResCell3 = NonRegPendingResRow.createCell(2);
   		XSSFCell TatOpenNonRegResCell4 = NonRegPendingResRow.createCell(3);
   		XSSFCell TatOpenNonRegResCell5 = NonRegPendingResRow.createCell(4);
   		XSSFCell TatOpenNonRegResCell6 = NonRegPendingResRow.createCell(5);
   		XSSFCell TatOpenNonRegResCell7 = NonRegPendingResRow.createCell(6);
   		XSSFCell TatOpenNonRegResCell8 = NonRegPendingResRow.createCell(7);


   		TatOpenNonRegResCell1.setCellValue("Non - Regulatory -  Pending Reason's");
   		TatOpenNonRegResCell1.setCellStyle(style30);

   		TatOpenNonRegResCell2.setCellValue("> 15 Days");
   		TatOpenNonRegResCell2.setCellStyle(style30);

   		TatOpenNonRegResCell3.setCellValue("11-15 Days");
   		TatOpenNonRegResCell3.setCellStyle(style30);

   		TatOpenNonRegResCell4.setCellValue("8-10 Days");
   		TatOpenNonRegResCell4.setCellStyle(style30);

   		TatOpenNonRegResCell5.setCellValue("5-7 Days");
   		TatOpenNonRegResCell5.setCellStyle(style30);

   		TatOpenNonRegResCell6.setCellValue("2-4 Days");
   		TatOpenNonRegResCell6.setCellStyle(style30);

   		TatOpenNonRegResCell7.setCellValue("0-1 Days");
   		TatOpenNonRegResCell7.setCellStyle(style30);

   		TatOpenNonRegResCell8.setCellValue("Grand Total");
   		TatOpenNonRegResCell8.setCellStyle(style30);
   		
  		//// ===========================================================================================================================
	
   		
   		//Non  Regulatory - Pending Reason  Icici Final remark
     		
          int dnrpric15 = 0, dnrpric11 = 0, dnrpricp7 = 0, dnrpricp5 = 0, dnrpric2 = 0, dnrpric = 0;
  		String remarknrpric = "ICICI Channel";
  	
     		
  	   	   ++prorow;
  		for (int indx = 0; indx < NonRegIciCount.size(); indx++) {
  			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
  			XSSFCell headerCellNonRegPenResic = rowHeaderpd.createCell(0);
  			XSSFCell headerCellNonRegPenResic1 = rowHeaderpd.createCell(1);
  			XSSFCell headerCellNonRegPenResic2 = rowHeaderpd.createCell(2);
  			XSSFCell headerCellNonRegPenResic3 = rowHeaderpd.createCell(3);
  			XSSFCell headerCellNonRegPenResic4 = rowHeaderpd.createCell(4);
  			XSSFCell headerCellNonRegPenResic5 = rowHeaderpd.createCell(5);
  			XSSFCell headerCellNonRegPenResic6 = rowHeaderpd.createCell(6);
  			XSSFCell headerCellNonRegPenResic7 = rowHeaderpd.createCell(7);

  			

//  			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//  			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

  			if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
  				dnrpric15 += NonRegIciCount.get(indx).getCount();
  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
  				dnrpric11 += NonRegIciCount.get(indx).getCount();
  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
  				dnrpricp7 += NonRegIciCount.get(indx).getCount();
  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
  				dnrpricp5 += NonRegIciCount.get(indx).getCount();
  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
  				dnrpric2 += NonRegIciCount.get(indx).getCount();
  			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
  				dnrpric += NonRegIciCount.get(indx).getCount();
  			}
  		
  		
  			headerCellNonRegPenResic.setCellValue(remarknrpric);
  			headerCellNonRegPenResic.setCellStyle(style32);

  			headerCellNonRegPenResic1.setCellValue(dnrpric15 == 0 ? "" :formatter.format(dnrpric15));
  			headerCellNonRegPenResic1.setCellStyle(styleRighAlignICOTH);

  			headerCellNonRegPenResic2.setCellValue(dnrpric11 == 0 ? "" : formatter.format(dnrpric11));
  			headerCellNonRegPenResic2.setCellStyle(styleRighAlignICOTH);

  			headerCellNonRegPenResic3.setCellValue(dnrpricp7 == 0 ? "" : formatter.format(dnrpricp7));
			    headerCellNonRegPenResic3.setCellStyle(styleRighAlignICOTH);

			   headerCellNonRegPenResic4.setCellValue(dnrpricp5 == 0 ? "" : formatter.format(dnrpricp5));
			  headerCellNonRegPenResic4.setCellStyle(styleRighAlignICOTH);

			 headerCellNonRegPenResic5.setCellValue(dnrpric2 == 0 ? "" : formatter.format(dnrpric2));
			headerCellNonRegPenResic5.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenResic6.setCellValue(dnrpric == 0 ? "" : formatter.format(dnrpric));
			headerCellNonRegPenResic6.setCellStyle(styleRighAlignICOTH);

			headerCellNonRegPenResic7.setCellValue(formatter.format(dnrpric15 + dnrpric11 + dnrpricp7 + dnrpricp5 + dnrpric2 + dnrpric));
			headerCellNonRegPenResic7.setCellStyle(styleRighAlignICOTH);

  		}
  		
//===================================================================================================================   		
// 		// Non Regulatory - Pending Remark's (PRODATA - MUMBAI) icic channel

				int dnrpripm15 = 0, dnrpripm11 = 0, dnrpripm7 = 0, dnrpripm5 = 0, dnrpripm2 = 0, dnrpripm = 0;
				String nonregPenRemPDMu = "PRODATA - MUMBAI";
			
				if (NonRegPenRemPDMuCount.size() > 0) {
					
					++prorow;
					
					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

				for (int indx = 0; indx < NonRegPenRemPDMuCount.size(); indx++) {
					
					
					XSSFCell headerCellNonRegPenPdMu = rowHeaderpd.createCell(0);
					XSSFCell headerCellNonRegPenPdMu1 = rowHeaderpd.createCell(1);
					XSSFCell headerCellNonRegPenPdMu2 = rowHeaderpd.createCell(2);
					XSSFCell headerCellNonRegPenPdMu3 = rowHeaderpd.createCell(3);
					XSSFCell headerCellNonRegPenPdMu4 = rowHeaderpd.createCell(4);
					XSSFCell headerCellNonRegPenPdMu5 = rowHeaderpd.createCell(5);
					XSSFCell headerCellNonRegPenPdMu6 = rowHeaderpd.createCell(6);
					XSSFCell headerCellNonRegPenPdMu7 = rowHeaderpd.createCell(7);
//					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

					if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnrpripm15 += NonRegPenRemPDMuCount.get(indx).getCount();
					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnrpripm11 += NonRegPenRemPDMuCount.get(indx).getCount();
					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
						dnrpripm7 += NonRegPenRemPDMuCount.get(indx).getCount();
					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dnrpripm5 += NonRegPenRemPDMuCount.get(indx).getCount();
					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnrpripm2 += NonRegPenRemPDMuCount.get(indx).getCount();
					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnrpripm += NonRegPenRemPDMuCount.get(indx).getCount();
					}
					
					

					headerCellNonRegPenPdMu.setCellValue(nonregPenRemPDMu);
					headerCellNonRegPenPdMu.setCellStyle(style32);

					headerCellNonRegPenPdMu1.setCellValue(dnrpripm15 == 0 ? "" :  formatter.format(dnrpripm15));
					headerCellNonRegPenPdMu1.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu2.setCellValue(dnrpripm11 == 0 ? "" :  formatter.format(dnrpripm11));
					headerCellNonRegPenPdMu2.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu3.setCellValue(dnrpripm7 == 0 ? "" :  formatter.format(dnrpripm7));
					headerCellNonRegPenPdMu3.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu4.setCellValue(dnrpripm5 == 0 ? "" :  formatter.format(dnrpripm5));
					headerCellNonRegPenPdMu4.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu5.setCellValue(dnrpripm2 == 0 ? "" :  formatter.format(dnrpripm2));
					headerCellNonRegPenPdMu5.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu6.setCellValue(dnrpripm == 0 ? "" :  formatter.format(dnrpripm));
					headerCellNonRegPenPdMu6.setCellStyle(styleRighAlignICOTH);

					headerCellNonRegPenPdMu7.setCellValue(formatter.format(dnrpripm15 + dnrpripm11 + dnrpripm7 + dnrpripm5 + dnrpripm2 + dnrpripm));
					headerCellNonRegPenPdMu7.setCellStyle(styleRighAlignICOTH);


				}
				
//	
				

				// Non Regulatory - Pending reason ici (PRODATA - MUMBAI) Subtype

				int dnRegpenResics15 = 0, dnRegpenResics11 = 0, dnRegpenResics7 = 0, dnRegpenResics5 = 0, dnRegpenResics2 = 0, dnRegpenResics = 0;
				String remarkNonRegPenICSub = "";
			
				
				List<FinOppsModel> nonRegPenReasPDMuLi=new ArrayList<>();
				
				for (int indx = 0; indx < nonRegPenReasPDMuList.size(); indx++) {
					

					if (!remarkNonRegPenICSub.equalsIgnoreCase(nonRegPenReasPDMuList.get(indx).getStandardRemark())) {
						if ((remarkNonRegPenICSub != null && !remarkNonRegPenICSub.equals(""))) {
							
							FinOppsModel nonRegModelOthPM = new FinOppsModel(remarkNonRegPenICSub,
									String.valueOf(dnRegpenResics15),
									String.valueOf(dnRegpenResics11),
									String.valueOf(dnRegpenResics7), 
									String.valueOf(dnRegpenResics5),
									String.valueOf(dnRegpenResics2),
									String.valueOf(dnRegpenResics), 
									String.valueOf(dnRegpenResics15
											+ dnRegpenResics11 + dnRegpenResics7 + dnRegpenResics5 + dnRegpenResics2 + dnRegpenResics));
							nonRegPenReasPDMuLi.add(nonRegModelOthPM);
						}

													

						remarkNonRegPenICSub = nonRegPenReasPDMuList.get(indx).getStandardRemark();

						dnRegpenResics15 = 0;
						dnRegpenResics11 = 0;
						dnRegpenResics7 = 0;
						dnRegpenResics5 = 0;
						dnRegpenResics2 = 0;
						dnRegpenResics = 0;

					}

					if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dnRegpenResics15 += nonRegPenReasPDMuList.get(indx).getCount();
					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dnRegpenResics11 += nonRegPenReasPDMuList.get(indx).getCount();
					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dnRegpenResics7 += nonRegPenReasPDMuList.get(indx).getCount();
					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dnRegpenResics5 += nonRegPenReasPDMuList.get(indx).getCount();
					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dnRegpenResics2 += nonRegPenReasPDMuList.get(indx).getCount();
					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dnRegpenResics += nonRegPenReasPDMuList.get(indx).getCount();
					}
				}

				
				FinOppsModel nonRegModelOthPM = new FinOppsModel(remarkNonRegPenICSub,
						String.valueOf(dnRegpenResics15),
						String.valueOf(dnRegpenResics11),
						String.valueOf(dnRegpenResics7), 
						String.valueOf(dnRegpenResics5),
						String.valueOf(dnRegpenResics2),
						String.valueOf(dnRegpenResics), 
						String.valueOf(dnRegpenResics15
								+ dnRegpenResics11 + dnRegpenResics7 + dnRegpenResics5 + dnRegpenResics2 + dnRegpenResics));
				nonRegPenReasPDMuLi.add(nonRegModelOthPM);
				
				Collections.sort(nonRegPenReasPDMuLi, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : nonRegPenReasPDMuLi) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenResICSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenResICSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenResICSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenResICSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenResICSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenResICSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenResICSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenResICSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenResICSub1.setCellValue(model.getRegChannelSubType());
					headerCellNonRegPenResICSub1.setCellStyle(style31);

					headerCellNonRegPenResICSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellNonRegPenResICSub2.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellNonRegPenResICSub3.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellNonRegPenResICSub4.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellNonRegPenResICSub5.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellNonRegPenResICSub6.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellNonRegPenResICSub7.setCellStyle(styleRighAlign);

					headerCellNonRegPenResICSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellNonRegPenResICSub8.setCellStyle(styleRighAlign);
				}
				}
				
		//===========================================================================================================================
				

		   	   	
		   		// Non Regulatory - Pending Reason icici (PRODATA - CHENNAI)  Final remark 

		   		int dnrprpc15 = 0, dnrprpc11 = 0, dnrprpc7 = 0, dnrprpc5 = 0, dnrprpc2 = 0, dnrprpc = 0;
		   		String nonRegPenRemPDCh = "PRODATA-CHENNAI";
		   		
		   		
		   		if (NonRegPenRemIcPDCHCount.size() > 0) {
		   			
		   			++prorow;
		   			
		   			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

		   			
		
		   		for (int indx = 0; indx < NonRegPenRemIcPDCHCount.size(); indx++) {
		   			XSSFCell headerCellRegPenPDCh = rowHeaderpd.createCell(0);
		   			XSSFCell headerCellRegPenPDCh1 = rowHeaderpd.createCell(1);
		   			XSSFCell headerCellRegPenPDCh2 = rowHeaderpd.createCell(2);
		   			XSSFCell headerCellRegPenPDCh3 = rowHeaderpd.createCell(3);
		   			XSSFCell headerCellRegPenPDCh4 = rowHeaderpd.createCell(4);
		   			XSSFCell headerCellRegPenPDCh5 = rowHeaderpd.createCell(5);
		   			XSSFCell headerCellRegPenPDCh6 = rowHeaderpd.createCell(6);
		   			XSSFCell headerCellRegPenPDCh7 = rowHeaderpd.createCell(7);

		   			

//		   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//		   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

		   			if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		   				dnrprpc15 += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		   				dnrprpc11 += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
		   				dnrprpc7 += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		   				dnrprpc5 += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		   				dnrprpc2 += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		   				dnrprpc += NonRegPenRemIcPDCHCount.get(indx).getCount();
		   			}
		   			
		   			headerCellRegPenPDCh.setCellValue(nonRegPenRemPDCh);
		   			headerCellRegPenPDCh.setCellStyle(style32);

		   			headerCellRegPenPDCh1.setCellValue(dnrprpc15 == 0 ? "" :  formatter.format(dnrprpc15));
		   			headerCellRegPenPDCh1.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh2.setCellValue(dnrprpc11 == 0 ? "" :  formatter.format(dnrprpc11));
		   			headerCellRegPenPDCh2.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh3.setCellValue(dnrprpc7 == 0 ? "" :  formatter.format(dnrprpc7));
		   			headerCellRegPenPDCh3.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh4.setCellValue(dnrprpc5 == 0 ? "" :  formatter.format(dnrprpc5));
		   			headerCellRegPenPDCh4.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh5.setCellValue(dnrprpc2 == 0 ? "" :  formatter.format(dnrprpc2));
		   			headerCellRegPenPDCh5.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh6.setCellValue(dnrprpc == 0 ? "" : formatter.format(dnrprpc));
		   			headerCellRegPenPDCh6.setCellStyle(styleRighAlignICOTH);

		   			headerCellRegPenPDCh7.setCellValue(formatter.format(dnrprpc15 + dnrprpc11 + dnrprpc7 + dnrprpc5 + dnrprpc2 + dnrprpc));
		   			headerCellRegPenPDCh7.setCellStyle(styleRighAlignICOTH);
		   		}

		   		//Non Regulatory - Pending Remark's icic (Prodata - CHENNAI) Subtype


		   		int dNonRegpenIcPDCHs15 = 0, dNonRegpenIcPDCHs11 = 0, dNonRegpenIcPDCHs7 = 0, dNonRegpenIcPDCHs5 = 0, dNonRegpenIcPDCHs2 = 0,
		   				dNonRegpenIcPDCHs = 0;
		   		String remarkNonRegPenIproCheSub = "";
		   		
		   		List<FinOppsModel> nonRegPenReasIcPDChLi=new ArrayList<>();
		   	
		   		for (int indx = 0; indx < nonRegPenReasIcPDChList.size(); indx++) {

		   			if (!remarkNonRegPenIproCheSub.equalsIgnoreCase(nonRegPenReasIcPDChList.get(indx).getStandardRemark())) {
		   				if ((remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals(""))) {
		   					
		   					FinOppsModel nonRegModelOthPC = new FinOppsModel(remarkNonRegPenIproCheSub,
									String.valueOf(dNonRegpenIcPDCHs15),
									String.valueOf(dNonRegpenIcPDCHs11),
									String.valueOf(dNonRegpenIcPDCHs7), 
									String.valueOf(dNonRegpenIcPDCHs5),
									String.valueOf(dNonRegpenIcPDCHs2),
									String.valueOf(dNonRegpenIcPDCHs), 
									String.valueOf(dNonRegpenIcPDCHs15
											+ dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7 + dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs));
		   					nonRegPenReasIcPDChLi.add(nonRegModelOthPC);
		   	

		   							   				}

		   				remarkNonRegPenIproCheSub = nonRegPenReasIcPDChList.get(indx).getStandardRemark();

		   				dNonRegpenIcPDCHs15 = 0;
		   				dNonRegpenIcPDCHs11 = 0;
		   				dNonRegpenIcPDCHs7 = 0;
		   				dNonRegpenIcPDCHs5 = 0;
		   				dNonRegpenIcPDCHs2 = 0;
		   				dNonRegpenIcPDCHs = 0;

		   			}

//		   								 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   								 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

		   			if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		   				dNonRegpenIcPDCHs15 += nonRegPenReasIcPDChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		   				dNonRegpenIcPDCHs11 += nonRegPenReasIcPDChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
		   				dNonRegpenIcPDCHs7 += nonRegPenReasIcPDChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		   				dNonRegpenIcPDCHs5 += nonRegPenReasIcPDChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		   				dNonRegpenIcPDCHs2 += nonRegPenReasIcPDChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		   				dNonRegpenIcPDCHs += nonRegPenReasIcPDChList.get(indx).getCount();
		   			}
		   		}

		   		
		   		FinOppsModel nonRegModelOthPC = new FinOppsModel(remarkNonRegPenIproCheSub,
						String.valueOf(dNonRegpenIcPDCHs15),
						String.valueOf(dNonRegpenIcPDCHs11),
						String.valueOf(dNonRegpenIcPDCHs7), 
						String.valueOf(dNonRegpenIcPDCHs5),
						String.valueOf(dNonRegpenIcPDCHs2),
						String.valueOf(dNonRegpenIcPDCHs), 
						String.valueOf(dNonRegpenIcPDCHs15
								+ dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7 + dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs));
					nonRegPenReasIcPDChLi.add(nonRegModelOthPC);
					
					Collections.sort(nonRegPenReasIcPDChLi, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenReasIcPDChLi) {

		   		

		   			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
		   			XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
		   			XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
		   			XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
		   			XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
		   			XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
		   			XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
		   			XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
		   			XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);


		   			headerCellNonRegPenICPDCHSub1.setCellValue(model.getRegChannelSubType());
		   			headerCellNonRegPenICPDCHSub1.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
		   			headerCellNonRegPenICPDCHSub2.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
		   			headerCellNonRegPenICPDCHSub3.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
		   			headerCellNonRegPenICPDCHSub4.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
		   			headerCellNonRegPenICPDCHSub5.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
		   			headerCellNonRegPenICPDCHSub6.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
		   			headerCellNonRegPenICPDCHSub7.setCellStyle(styleRighAlign);

		   			headerCellNonRegPenICPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
		   			headerCellNonRegPenICPDCHSub8.setCellStyle(styleRighAlign);

		   		}
		   		
		   		}
///=============================================================================================

				// Non Regulatory - Pending Reason ICICI Channel (Cams- MUMBAI)

		   		int dnrprIccm15 = 0, dnrprICcm11 = 0, dnrprICcm7 = 0, dnrprICcm5 = 0, dnrprICcm2 = 0, dnrprICcm = 0;
				String regPenRemICCMMu = "CAMS - MUMBAI";

				if (NonRegPenRemIcCAMuCount.size() > 0) {

					++prorow;
					XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);

					for (int indx = 0; indx < NonRegPenRemIcCAMuCount.size(); indx++) {
						XSSFCell headerCellNonRegPenIcCMMu = rowHeaderpd8.createCell(0);
						XSSFCell headerCellNonRegPenIcCMMu1 = rowHeaderpd8.createCell(1);
						XSSFCell headerCellNonRegPenIcCMMu2 = rowHeaderpd8.createCell(2);
						XSSFCell headerCellNonRegPenIcCMMu3 = rowHeaderpd8.createCell(3);
						XSSFCell headerCellNonRegPenIcCMMu4 = rowHeaderpd8.createCell(4);
						XSSFCell headerCellNonRegPenIcCMMu5 = rowHeaderpd8.createCell(5);
						XSSFCell headerCellNonRegPenIcCMMu6 = rowHeaderpd8.createCell(6);
						XSSFCell headerCellNonRegPenIcCMMu7 = rowHeaderpd8.createCell(7);

//		   					 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

						if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dnrprIccm15 += NonRegPenRemIcCAMuCount.get(indx).getCount();
						} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dnrprICcm11 += NonRegPenRemIcCAMuCount.get(indx).getCount();
						} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dnrprICcm7 += NonRegPenRemIcCAMuCount.get(indx).getCount();
						} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dnrprICcm5 += NonRegPenRemIcCAMuCount.get(indx).getCount();
						} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dnrprICcm2 += NonRegPenRemIcCAMuCount.get(indx).getCount();
						} else if (NonRegPenRemIcCAMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dnrprICcm += NonRegPenRemIcCAMuCount.get(indx).getCount();
						}

						headerCellNonRegPenIcCMMu.setCellValue(regPenRemICCMMu);
						headerCellNonRegPenIcCMMu.setCellStyle(style32);

						headerCellNonRegPenIcCMMu1.setCellValue(dnrprIccm15 == 0 ? "" : formatter.format(dnrprIccm15));
						headerCellNonRegPenIcCMMu1.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu2.setCellValue(dnrprICcm11 == 0 ? "" : formatter.format(dnrprICcm11));
						headerCellNonRegPenIcCMMu2.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu3.setCellValue(dnrprICcm7 == 0 ? "" : formatter.format(dnrprICcm7));
						headerCellNonRegPenIcCMMu3.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu4.setCellValue(dnrprICcm5 == 0 ? "" : formatter.format(dnrprICcm5));
						headerCellNonRegPenIcCMMu4.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu5.setCellValue(dnrprICcm2 == 0 ? "" : formatter.format(dnrprICcm2));
						headerCellNonRegPenIcCMMu5.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu6.setCellValue(dnrprICcm == 0 ? "" : formatter.format(dnrprICcm));
						headerCellNonRegPenIcCMMu6.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenIcCMMu7
								.setCellValue(formatter.format(dnrprIccm15 + dnrprICcm11 + dnrprICcm7 + dnrprICcm5 + dnrprICcm2 + dnrprICcm));
						headerCellNonRegPenIcCMMu7.setCellStyle(styleRighAlignICOTH);

//		   						

					}

				// Non Regulatory - Pending Remark's (CAMS - MUMBAI) Subtype

				int dNRegpenIcCAMUs15 = 0, dNRegpenIcCAMUs11 = 0, dNRegpenIcCAMUs7 = 0, dNRegpenIcCAMUs5 = 0,
						dNRegpenIcCAMUs2 = 0, dNRegpenIcCAMUs = 0;
				String nonRegPenResIcCAMUSub = "";
			
//				++prorow;
				
				List<FinOppsModel> nonRegPenReasIcCAMULi =new ArrayList<>();
				
				for (int indx = 0; indx < nonRegPenReasIcCAMUList.size(); indx++) {

					if (!nonRegPenResIcCAMUSub.equalsIgnoreCase(nonRegPenReasIcCAMUList.get(indx).getStandardRemark())) {
						if ((nonRegPenResIcCAMUSub != null && !nonRegPenResIcCAMUSub.equals(""))) {

							
							FinOppsModel nonRegModelOthCM = new FinOppsModel(nonRegPenResIcCAMUSub,
									String.valueOf(dNRegpenIcCAMUs15),
									String.valueOf(dNRegpenIcCAMUs11),
									String.valueOf(dNRegpenIcCAMUs7), 
									String.valueOf(dNRegpenIcCAMUs5),
									String.valueOf(dNRegpenIcCAMUs2),
									String.valueOf(dNRegpenIcCAMUs), 
									String.valueOf(dNRegpenIcCAMUs15
											+ dNRegpenIcCAMUs11 + dNRegpenIcCAMUs7 + dNRegpenIcCAMUs5 + dNRegpenIcCAMUs2 + dNRegpenIcCAMUs));
							nonRegPenReasIcCAMULi.add(nonRegModelOthCM);

						
						}

						nonRegPenResIcCAMUSub = nonRegPenReasIcCAMUList.get(indx).getStandardRemark();

						dNRegpenIcCAMUs15 = 0;
						dNRegpenIcCAMUs11 = 0;
						dNRegpenIcCAMUs7 = 0;
						dNRegpenIcCAMUs5 = 0;
						dNRegpenIcCAMUs2 = 0;
						dNRegpenIcCAMUs = 0;

					}

//									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

					if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
						dNRegpenIcCAMUs15 += nonRegPenReasIcCAMUList.get(indx).getCount();
					} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
						dNRegpenIcCAMUs11 += nonRegPenReasIcCAMUList.get(indx).getCount();
					} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
						dNRegpenIcCAMUs7 += nonRegPenReasIcCAMUList.get(indx).getCount();
					} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
						dNRegpenIcCAMUs5 += nonRegPenReasIcCAMUList.get(indx).getCount();
					} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
						dNRegpenIcCAMUs2 += nonRegPenReasIcCAMUList.get(indx).getCount();
					} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
						dNRegpenIcCAMUs += nonRegPenReasIcCAMUList.get(indx).getCount();
					}
				}
				

				FinOppsModel nonRegModelOthCM = new FinOppsModel(nonRegPenResIcCAMUSub,
						String.valueOf(dNRegpenIcCAMUs15),
						String.valueOf(dNRegpenIcCAMUs11),
						String.valueOf(dNRegpenIcCAMUs7), 
						String.valueOf(dNRegpenIcCAMUs5),
						String.valueOf(dNRegpenIcCAMUs2),
						String.valueOf(dNRegpenIcCAMUs), 
						String.valueOf(dNRegpenIcCAMUs15
								+ dNRegpenIcCAMUs11 + dNRegpenIcCAMUs7 + dNRegpenIcCAMUs5 + dNRegpenIcCAMUs2 + dNRegpenIcCAMUs));
				nonRegPenReasIcCAMULi.add(nonRegModelOthCM);
				
				Collections.sort(nonRegPenReasIcCAMULi, new Comparator<FinOppsModel>() {
					@Override
					public int compare(FinOppsModel a1, FinOppsModel a2) {
						return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
					}
				});

				for (FinOppsModel model : nonRegPenReasIcCAMULi) {


					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenIcCAMUSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenIcCAMUSub1.setCellValue(model.getRegChannelSubType());
					headerCellNonRegPenIcCAMUSub1.setCellStyle(style31);

					headerCellNonRegPenIcCAMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
					headerCellNonRegPenIcCAMUSub2.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
					headerCellNonRegPenIcCAMUSub3.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
					headerCellNonRegPenIcCAMUSub4.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
					headerCellNonRegPenIcCAMUSub5.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
					headerCellNonRegPenIcCAMUSub6.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
					headerCellNonRegPenIcCAMUSub7.setCellStyle(styleRighAlign);

					headerCellNonRegPenIcCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
					headerCellNonRegPenIcCAMUSub8.setCellStyle(styleRighAlign);


				}
	   			}

///=============================================================================================
		   		
		   		
		   		
		   		// Non Regulatory Pending Reamark ici CAMS - CHENNAI
		   		
		   		int dnrpricc15 = 0, dnrpricc11 = 0, dnrpricc7 = 0, dnrpricc5 = 0, drpricc2 = 0, drpricc = 0;
		   		String nonregPenRemCMCh = "CAMS - CHENNAI";
		   		
		   		if (NonRegPenRemIcCACHCount.size() > 0) {
		   			
		   			++prorow;
		   			
		   			XSSFRow rowHeaderpd = sheet1.createRow(prorow);

		   	
		   		for (int indx = 0; indx < NonRegPenRemIcCACHCount.size(); indx++) {
		   			XSSFCell headerCellNonRegPenCMCh = rowHeaderpd.createCell(0);
		   			XSSFCell headerCellNonRegPenCMCh1 = rowHeaderpd.createCell(1);
		   			XSSFCell headerCellNonRegPenCMCh2 = rowHeaderpd.createCell(2);
		   			XSSFCell headerCellNonRegPenCMCh3 = rowHeaderpd.createCell(3);
		   			XSSFCell headerCellNonRegPenCMCh4 = rowHeaderpd.createCell(4);
		   			XSSFCell headerCellNonRegPenCMCh5 = rowHeaderpd.createCell(5);
		   			XSSFCell headerCellNonRegPenCMCh6 = rowHeaderpd.createCell(6);
		   			XSSFCell headerCellNonRegPenCMCh7 = rowHeaderpd.createCell(7);

		   			

//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

		   			if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		   				dnrpricc15 += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		   				dnrpricc11 += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
		   				dnrpricc7 += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		   				dnrpricc5 += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		   				drpricc2 += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		   				drpricc += NonRegPenRemIcCACHCount.get(indx).getCount();
		   			}
		   			
		   			
		   			headerCellNonRegPenCMCh.setCellValue(nonregPenRemCMCh);
		   			headerCellNonRegPenCMCh.setCellStyle(style32);

		   			headerCellNonRegPenCMCh1.setCellValue(dnrpricc15 == 0 ? "" : formatter.format(dnrpricc15));
		   			headerCellNonRegPenCMCh1.setCellStyle(styleRighAlignICOTH);

		   			headerCellNonRegPenCMCh2.setCellValue(dnrpricc11 == 0 ? "" : formatter.format(dnrpricc11));
		   			headerCellNonRegPenCMCh2.setCellStyle(styleRighAlignICOTH);

		   			headerCellNonRegPenCMCh3.setCellValue(dnrpricc7 == 0 ? "" : formatter.format(dnrpricc7));
		   			headerCellNonRegPenCMCh3.setCellStyle(styleRighAlignICOTH);
		   			
		   			headerCellNonRegPenCMCh4.setCellValue(dnrpricc5 == 0 ? "" : formatter.format(dnrpricc5));
		   			headerCellNonRegPenCMCh4.setCellStyle(styleRighAlignICOTH);

		   			headerCellNonRegPenCMCh5.setCellValue(drpricc2 == 0 ? "" : formatter.format(drpricc2));
		   			headerCellNonRegPenCMCh5.setCellStyle(styleRighAlignICOTH);

		   			headerCellNonRegPenCMCh6.setCellValue(drpricc == 0 ? "" : formatter.format(drpricc));
		   			headerCellNonRegPenCMCh6.setCellStyle(styleRighAlignICOTH);

		   			headerCellNonRegPenCMCh7.setCellValue(formatter.format(dnrpricc15 + dnrpricc11 + dnrpricc7 + dnrpricc5 + drpricc2 + drpricc));
		   			headerCellNonRegPenCMCh7.setCellStyle(styleRighAlignICOTH);
		   		}

		   		// Non Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

		   		
		   		int dNonRegpenIcCACHs15 = 0, dNonRegpenIcCACHs11 = 0, dNonRegpenIcCACHs7 = 0, dNonRegpenIcCACHs5 = 0, dNonRegpenIcCACHs2 = 0,
		   				dNonRegpenIcCACHs = 0;
		   		String NonRegPenReasoICamsCheSub = "";
		   		
		   		List<FinOppsModel> nonRegPenReasIcCAChLi=new ArrayList<>();
		   	
		   		for (int indx = 0; indx < nonRegPenReasIcCAChList.size(); indx++) {

		   			if (!NonRegPenReasoICamsCheSub.equalsIgnoreCase(nonRegPenReasIcCAChList.get(indx).getStandardRemark())) {
		   				if ((NonRegPenReasoICamsCheSub != null && !NonRegPenReasoICamsCheSub.equals(""))) {
		   					

							FinOppsModel nonRegModelICCC = new FinOppsModel(NonRegPenReasoICamsCheSub,
										String.valueOf(dNonRegpenIcCACHs15),
										String.valueOf(dNonRegpenIcCACHs11),
										String.valueOf(dNonRegpenIcCACHs7), 
										String.valueOf(dNonRegpenIcCACHs5),
										String.valueOf(dNonRegpenIcCACHs2),
										String.valueOf(dNonRegpenIcCACHs), 
										String.valueOf(dNonRegpenIcCACHs15
												+ dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7 + dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs));
							nonRegPenReasIcCAChLi.add(nonRegModelICCC);


		   							   				}

		   				NonRegPenReasoICamsCheSub = nonRegPenReasIcCAChList.get(indx).getStandardRemark();

		   				dNonRegpenIcCACHs15 = 0;
		   				dNonRegpenIcCACHs11 = 0;
		   				dNonRegpenIcCACHs7 = 0;
		   				dNonRegpenIcCACHs5 = 0;
		   				dNonRegpenIcCACHs2 = 0;
		   				dNonRegpenIcCACHs = 0;

		   			}

//		   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

		   			if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
		   				dNonRegpenIcCACHs15 += nonRegPenReasIcCAChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
		   				dNonRegpenIcCACHs11 += nonRegPenReasIcCAChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
		   				dNonRegpenIcCACHs7 += nonRegPenReasIcCAChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
		   				dNonRegpenIcCACHs5 += nonRegPenReasIcCAChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
		   				dNonRegpenIcCACHs2 += nonRegPenReasIcCAChList.get(indx).getCount();
		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
		   				dNonRegpenIcCACHs += nonRegPenReasIcCAChList.get(indx).getCount();
		   			}
		   		}

		   		FinOppsModel nonRegModelICCC = new FinOppsModel(NonRegPenReasoICamsCheSub,
						String.valueOf(dNonRegpenIcCACHs15),
						String.valueOf(dNonRegpenIcCACHs11),
						String.valueOf(dNonRegpenIcCACHs7), 
						String.valueOf(dNonRegpenIcCACHs5),
						String.valueOf(dNonRegpenIcCACHs2),
						String.valueOf(dNonRegpenIcCACHs), 
						String.valueOf(dNonRegpenIcCACHs15
								+ dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7 + dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs));
			nonRegPenReasIcCAChLi.add(nonRegModelICCC);


			Collections.sort(nonRegPenReasIcCAChLi, new Comparator<FinOppsModel>() {
				@Override
				public int compare(FinOppsModel a1, FinOppsModel a2) {
					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
				}
			});

			for (FinOppsModel model : nonRegPenReasIcCAChLi) {


		   			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
		   			XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
		   			XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
		   			XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
		   			XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
		   			XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
		   			XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
		   			XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
		   			XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

		   			headerCellRegPenICCACHSub1.setCellValue(model.getRegChannelSubType());
		   			headerCellRegPenICCACHSub1.setCellStyle(style31);

		   			headerCellRegPenICCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
		   			headerCellRegPenICCACHSub2.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
		   			headerCellRegPenICCACHSub3.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
		   			headerCellRegPenICCACHSub4.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
		   			headerCellRegPenICCACHSub5.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
		   			headerCellRegPenICCACHSub6.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
		   			headerCellRegPenICCACHSub7.setCellStyle(styleRighAlign);

		   			headerCellRegPenICCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
		   			headerCellRegPenICCACHSub8.setCellStyle(styleRighAlign);

		   		}

		   		}

// ===========================================================================================================================

		   		// Non Regulatory - Pending Reason Count (DGSL)

					int dnrpricdl15 = 0, dnrpricdl11 = 0, dnrpricdl7 = 0, dnrpricdl5 = 0, dnrpricdl2 = 0, dnrpricdl = 0;
					String nonregPenRemDGCl = "DGSL";
				
					
					

		   			if (nonRegPenRemIcDGCLCount.size() > 0) {
		   				
		   			++prorow;
		   			
					XSSFRow rowHeaderpd3 = sheet1.createRow(prorow);

					for (int indx = 0; indx < nonRegPenRemIcDGCLCount.size(); indx++) {
 						XSSFCell headerCellRegPenDGCL = rowHeaderpd3.createCell(0);
 						XSSFCell headerCellRegPenDGCL1 = rowHeaderpd3.createCell(1);
 						XSSFCell headerCellRegPenDGCL2 = rowHeaderpd3.createCell(2);
 						XSSFCell headerCellRegPenDGCL3 = rowHeaderpd3.createCell(3);
 						XSSFCell headerCellRegPenDGCL4 = rowHeaderpd3.createCell(4);
 						XSSFCell headerCellRegPenDGCL5 = rowHeaderpd3.createCell(5);
 						XSSFCell headerCellRegPenDGCL6 = rowHeaderpd3.createCell(6);
 						XSSFCell headerCellRegPenDGCL7 = rowHeaderpd3.createCell(7);
 						
 						if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							dnrpricdl15 += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							dnrpricdl11 += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
 							dnrpricdl7 += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							dnrpricdl5 += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							dnrpricdl2 += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							dnrpricdl += nonRegPenRemIcDGCLCount.get(indx).getCount();
 						}

 						headerCellRegPenDGCL.setCellValue(nonregPenRemDGCl);
 						headerCellRegPenDGCL.setCellStyle(style32);

 						headerCellRegPenDGCL1.setCellValue(dnrpricdl15 == 0 ? "" : formatter.format(dnrpricdl15));
 						headerCellRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL2.setCellValue(dnrpricdl11 == 0 ? "" :  formatter.format(dnrpricdl11));
 						headerCellRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL3.setCellValue(dnrpricdl7 == 0 ? "" : formatter.format(dnrpricdl7));
 						headerCellRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL4.setCellValue(dnrpricdl5 == 0 ? "" :  formatter.format(dnrpricdl5));
 						headerCellRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL5.setCellValue(dnrpricdl2 == 0 ? "" :  formatter.format(dnrpricdl2));
 						headerCellRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL6.setCellValue(dnrpricdl == 0 ? "" :  formatter.format(dnrpricdl));
 						headerCellRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

 						headerCellRegPenDGCL7.setCellValue(formatter.format(dnrpricdl15 + dnrpricdl11 + dnrpricdl7 + dnrpricdl5 + dnrpricdl2 + dnrpricdl));
 						headerCellRegPenDGCL7.setCellStyle(styleRighAlignICOTH);

// 								 //System.out.println("Ageing value: " + nonRegPenRemIcDGCLCount.get(indx).getCount());
// 								 //System.out.println("Ageing value: " + nonRegPenRemIcDGCLCount.get(indx).getAgeing());

 					
 					}

 					//Non  Regulatory - Pending Reason ICICC Channel(DGCL) Subtype

// 					++prorow;
 					
 					int dNRegpenIcDGCLs15 = 0, dNRegpenIcDGCLs11 = 0, dNRegpenIcDGCLs7 = 0, dNRegpenIcDGCLs5 = 0, dNRegpenIcDGCLs2 = 0,
 							dNRegpenIcDGCLs = 0;
 					String nonregPenResIcDGCL = "";
 					
 					List<FinOppsModel> nonRegPenReasoIcDGCLLi=new ArrayList<>();
 					
 					for (int indx = 0; indx < nonRegPenReasoIcDGCLList.size(); indx++) {

 						if (!nonregPenResIcDGCL.equalsIgnoreCase(nonRegPenReasoIcDGCLList.get(indx).getStandardRemark())) {
 							if ((nonregPenResIcDGCL != null && !nonregPenResIcDGCL.equals(""))) {
 								
 								FinOppsModel nonRegModelOthDGCL = new FinOppsModel(nonregPenResIcDGCL,
 										String.valueOf(dNRegpenIcDGCLs15),
 										String.valueOf(dNRegpenIcDGCLs11),
 										String.valueOf(dNRegpenIcDGCLs7), 
 										String.valueOf(dNRegpenIcDGCLs5),
 										String.valueOf(dNRegpenIcDGCLs2),
 										String.valueOf(dNRegpenIcDGCLs), 
 										String.valueOf(dNRegpenIcDGCLs15
 												+ dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7 + dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs));
 								nonRegPenReasoIcDGCLLi.add(nonRegModelOthDGCL);

 								   							}

 							nonregPenResIcDGCL = nonRegPenReasoIcDGCLList.get(indx).getStandardRemark();

 							dNRegpenIcDGCLs15 = 0;
 							dNRegpenIcDGCLs11 = 0;
 							dNRegpenIcDGCLs7 = 0;
 							dNRegpenIcDGCLs5 = 0;
 							dNRegpenIcDGCLs2 = 0;
 							dNRegpenIcDGCLs = 0;

 						}

// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 						if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 							dNRegpenIcDGCLs15 += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 							dNRegpenIcDGCLs11 += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 							dNRegpenIcDGCLs7 += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 							dNRegpenIcDGCLs5 += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 							dNRegpenIcDGCLs2 += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 							dNRegpenIcDGCLs += nonRegPenReasoIcDGCLList.get(indx).getCount();
 						}
 					}

 					
 					
 					FinOppsModel nonRegModelOthDGCL = new FinOppsModel(nonregPenResIcDGCL,
								String.valueOf(dNRegpenIcDGCLs15),
								String.valueOf(dNRegpenIcDGCLs11),
								String.valueOf(dNRegpenIcDGCLs7), 
								String.valueOf(dNRegpenIcDGCLs5),
								String.valueOf(dNRegpenIcDGCLs2),
								String.valueOf(dNRegpenIcDGCLs), 
								String.valueOf(dNRegpenIcDGCLs15
										+ dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7 + dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs));
						nonRegPenReasoIcDGCLLi.add(nonRegModelOthDGCL);
						

						Collections.sort(nonRegPenReasoIcDGCLLi, new Comparator<FinOppsModel>() {
							@Override
							public int compare(FinOppsModel a1, FinOppsModel a2) {
								return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
							}
						});

						for (FinOppsModel model : nonRegPenReasoIcDGCLLi) {
 					


							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
							XSSFCell headerCellNonRegPenDGCLSub1 = rowHeadernros.createCell(0);
							XSSFCell headerCellNonRegPenICDGCLSub2 = rowHeadernros.createCell(1);
							XSSFCell headerCellNonRegPenICDGCLSub3 = rowHeadernros.createCell(2);
							XSSFCell headerCellNonRegPenICDGCLSub4 = rowHeadernros.createCell(3);
							XSSFCell headerCellNonRegPenICDGCLSub5 = rowHeadernros.createCell(4);
							XSSFCell headerCellNonRegPenICDGCLSub6 = rowHeadernros.createCell(5);
							XSSFCell headerCellNonRegPenICDGCLSub7 = rowHeadernros.createCell(6);
							XSSFCell headerCellNonRegPenICDGCLSub8 = rowHeadernros.createCell(7);

							headerCellNonRegPenDGCLSub1.setCellValue(model.getRegChannelSubType());
							headerCellNonRegPenDGCLSub1.setCellStyle(style31);

							headerCellNonRegPenICDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
							headerCellNonRegPenICDGCLSub2.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
							headerCellNonRegPenICDGCLSub3.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
							headerCellNonRegPenICDGCLSub4.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
							headerCellNonRegPenICDGCLSub5.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
							headerCellNonRegPenICDGCLSub6.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
							headerCellNonRegPenICDGCLSub7.setCellStyle(styleRighAlign);

							headerCellNonRegPenICDGCLSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
							headerCellNonRegPenICDGCLSub8.setCellStyle(styleRighAlign);

 					}

		   				
		   			}
		   			
//===========================================================================================================================

 		    		// Non Regulatory - Pending Reason ICICI Channel (IPRU)

 		    		int dnrpricip15 = 0, dnrpricip11 = 0, dnrpricip7 = 0, dnrpricip5 = 0, dnrpricip2 = 0, dnrpricip = 0;
 		    		String NonregPenRemicip = "IPRU";
 		    		
 		    		if ( NonRegPenRemIcIPRUCount.size() > 0) {
 		    			
 		    			++prorow;
 		    			
 		    			XSSFRow rowHeader = sheet1.createRow(prorow);

 		    		
 		    	
 		    		for (int indx = 0; indx < NonRegPenRemIcIPRUCount.size(); indx++) {
 		    			XSSFCell headerCellNonRegPenicip = rowHeader.createCell(0);
 		    			XSSFCell headerCellNonRegPenicip1 = rowHeader.createCell(1);
 		    			XSSFCell headerCellNonRegPenicip2 = rowHeader.createCell(2);
 		    			XSSFCell headerCellNonRegPenicip3 = rowHeader.createCell(3);
 		    			XSSFCell headerCellNonRegPenicip4 = rowHeader.createCell(4);
 		    			XSSFCell headerCellNonRegPenicip5 = rowHeader.createCell(5);
 		    			XSSFCell headerCellNonRegPenicip6 = rowHeader.createCell(6);
 		    			XSSFCell headerCellNonRegPenicip7 = rowHeader.createCell(7);

 		    		

// 		    				 //System.out.println("Ageing value: " + NonRegPenRemIcIPRUCount.get(indx).getCount());
// 		    				 //System.out.println("Ageing value: " + NonRegPenRemIcIPRUCount.get(indx).getAgeing());

 		    			if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 		    				dnrpricip15 += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 		    				dnrpricip11 += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 		    				dnrpricip7 += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 		    				dnrpricip5 += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 		    				dnrpricip2 += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 		    				dnrpricip += NonRegPenRemIcIPRUCount.get(indx).getCount();
 		    			}
 		    			
 		    			headerCellNonRegPenicip.setCellValue(NonregPenRemicip);
 		    			headerCellNonRegPenicip.setCellStyle(style32);

 		    			headerCellNonRegPenicip1.setCellValue(dnrpricip15 == 0 ? "" : formatter.format(dnrpricip15));
 		    			headerCellNonRegPenicip1.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip2.setCellValue(dnrpricip11 == 0 ? "" : formatter.format(dnrpricip11));
 		    			headerCellNonRegPenicip2.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip3.setCellValue(dnrpricip7 == 0 ? "" : formatter.format(dnrpricip7));
 		    			headerCellNonRegPenicip3.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip4.setCellValue(dnrpricip5 == 0 ? "" : formatter.format(dnrpricip5));
 		    			headerCellNonRegPenicip4.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip5.setCellValue(dnrpricip2 == 0 ? "" : formatter.format(dnrpricip2));
 		    			headerCellNonRegPenicip5.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip6.setCellValue(dnrpricip == 0 ? "" : formatter.format(dnrpricip));
 		    			headerCellNonRegPenicip6.setCellStyle(styleRighAlignICOTH);

 		    			headerCellNonRegPenicip7
 		    					.setCellValue(formatter.format(dnrpricip15 + dnrpricip11 + dnrpricip7 + dnrpricip5 + dnrpricip2 + dnrpricip));
 		    			headerCellNonRegPenicip7.setCellStyle(styleRighAlignICOTH);
 		    		}

 		    		// Non Regulatory - Pending Reason Icici (IPRU) Subtype

 		    		int dnonRegpenResicips15 = 0, dnonRegpenResicips11 = 0, dnonRegpenResicips7 = 0, dnonRegpenResicips5 = 0, dnonRegpenResicips2 = 0,
 		    				dnonRegpenResicips = 0;
 		    		String nonRegPenResicipSub = "";

 		    		
 		    		List<FinOppsModel> nonRegPenResIcipruList=new ArrayList<>();
 		    		
 		    		for (int indx = 0; indx < NonRegPenResIcipruList.size(); indx++) {

 		    			if (!nonRegPenResicipSub.equalsIgnoreCase(NonRegPenResIcipruList.get(indx).getStandardRemark())) {
 		    				if ((nonRegPenResicipSub != null && !nonRegPenResicipSub.equals(""))) {
 		    					

 								FinOppsModel nonRegModelOthIP= new FinOppsModel(nonRegPenResicipSub,
 											String.valueOf(dnonRegpenResicips15),
 											String.valueOf(dnonRegpenResicips11),
 											String.valueOf(dnonRegpenResicips7), 
 											String.valueOf(dnonRegpenResicips5),
 											String.valueOf(dnonRegpenResicips2),
 											String.valueOf(dnonRegpenResicips), 
 											String.valueOf(dnonRegpenResicips15
 													+ dnonRegpenResicips11 + dnonRegpenResicips7 + dnonRegpenResicips5 + dnonRegpenResicips2 + dnonRegpenResicips));
 								nonRegPenResIcipruList.add(nonRegModelOthIP);

 		    				   		    				}

 		    				nonRegPenResicipSub = NonRegPenResIcipruList.get(indx).getStandardRemark();

 		    				dnonRegpenResicips15 = 0;
 		    				dnonRegpenResicips11 = 0;
 		    				dnonRegpenResicips7 = 0;
 		    				dnonRegpenResicips5 = 0;
 		    				dnonRegpenResicips2 = 0;
 		    				dnonRegpenResicips = 0;

 		    			}

// 		    							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 		    							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 		    			if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 		    				dnonRegpenResicips15 += NonRegPenResIcipruList.get(indx).getCount();
 		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 		    				dnonRegpenResicips11 += NonRegPenResIcipruList.get(indx).getCount();
 		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 		    				dnonRegpenResicips7 += NonRegPenResIcipruList.get(indx).getCount();
 		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 		    				dnonRegpenResicips5 += NonRegPenResIcipruList.get(indx).getCount();
 		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 		    				dnonRegpenResicips2 += NonRegPenResIcipruList.get(indx).getCount();
 		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 		    				dnonRegpenResicips += NonRegPenResIcipruList.get(indx).getCount();
 		    			}
 		    		}
 		    		
 		    		FinOppsModel nonRegModelOthIP= new FinOppsModel(nonRegPenResicipSub,
								String.valueOf(dnonRegpenResicips15),
								String.valueOf(dnonRegpenResicips11),
								String.valueOf(dnonRegpenResicips7), 
								String.valueOf(dnonRegpenResicips5),
								String.valueOf(dnonRegpenResicips2),
								String.valueOf(dnonRegpenResicips), 
								String.valueOf(dnonRegpenResicips15
										+ dnonRegpenResicips11 + dnonRegpenResicips7 + dnonRegpenResicips5 + dnonRegpenResicips2 + dnonRegpenResicips));
					nonRegPenResIcipruList.add(nonRegModelOthIP);
					

					Collections.sort(nonRegPenResIcipruList, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenResIcipruList) {

                           XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
	    					XSSFCell headerCellNonRegPenResicip = rowHeaderpd.createCell(0);
	    					XSSFCell headerCellNonRegPenResicip1 = rowHeaderpd.createCell(1);
	    					XSSFCell headerCellNonRegPenResicip2 = rowHeaderpd.createCell(2);
	    					XSSFCell headerCellNonRegPenResicip3 = rowHeaderpd.createCell(3);
	    					XSSFCell headerCellNonRegPenResicip4 = rowHeaderpd.createCell(4);
	    					XSSFCell headerCellNonRegPenResicip5 = rowHeaderpd.createCell(5);
	    					XSSFCell headerCellNonRegPenResicip6 = rowHeaderpd.createCell(6);
	    					XSSFCell headerCellNonRegPenResicip7 = rowHeaderpd.createCell(7);

	    					headerCellNonRegPenResicip.setCellValue(model.getRegChannelSubType());
	    					headerCellNonRegPenResicip.setCellStyle(style31);

	    					headerCellNonRegPenResicip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
	    					headerCellNonRegPenResicip1.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
	    					headerCellNonRegPenResicip2.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
	    					headerCellNonRegPenResicip3.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
	    					headerCellNonRegPenResicip4.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
	    					headerCellNonRegPenResicip5.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
	    					headerCellNonRegPenResicip6.setCellStyle(styleRighAlign);

	    					headerCellNonRegPenResicip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
	    					headerCellNonRegPenResicip7.setCellStyle(styleRighAlign);
 		    		}
 		    		}
//==========================================================================================================================
 		    		
 		    		
 		    		// Non Regulatory - Pending Remark's ICICI Channel (DATAMATICS)

 		   		int dnrprICDa15 = 0, dnrprICDa11 = 0, dnrprICDa7 = 0, dnrprICDa5 = 0, dnrprICDa2 = 0, dnrprICDa = 0;
 		   		String regPenRemICDa = "DATAMATICS";

 		   		if (NonRegPenRemIcDaCount.size() > 0) {

 		   			++prorow;
 		   			XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

 		   			for (int indx = 0; indx < NonRegPenRemIcDaCount.size(); indx++) {
 		   				XSSFCell headerCellNonRegPenICda = rowHeaderpd9.createCell(0);
 		   				XSSFCell headerCellNonRegPenICda1 = rowHeaderpd9.createCell(1);
 		   				XSSFCell headerCellNonRegPenICda2 = rowHeaderpd9.createCell(2);
 		   				XSSFCell headerCellNonRegPenICda3 = rowHeaderpd9.createCell(3);
 		   				XSSFCell headerCellNonRegPenICda4 = rowHeaderpd9.createCell(4);
 		   				XSSFCell headerCellNonRegPenICda5 = rowHeaderpd9.createCell(5);
 		   				XSSFCell headerCellNonRegPenICda6 = rowHeaderpd9.createCell(6);
 		   				XSSFCell headerCellNonRegPenICda7 = rowHeaderpd9.createCell(7);

// 		   										 //System.out.println("Ageing value: " + NonRegPenRemIcDaCount.get(indx).getCount());
// 		   										 //System.out.println("Ageing value: " + NonRegPenRemIcDaCount.get(indx).getAgeing());

 		   				if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 		   					dnrprICDa15 += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 		   					dnrprICDa11 += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

 		   					dnrprICDa7 += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 		   					dnrprICDa5 += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 		   					dnrprICDa2 += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				} else if (NonRegPenRemIcDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 		   					dnrprICDa += NonRegPenRemIcDaCount.get(indx).getCount();
 		   				}

 		   				headerCellNonRegPenICda.setCellValue(regPenRemICDa);
 		   				headerCellNonRegPenICda.setCellStyle(style32);

 		   				headerCellNonRegPenICda1.setCellValue(dnrprICDa15 == 0 ? "" :formatter.format(dnrprICDa15));
 		   				headerCellNonRegPenICda1.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda2.setCellValue(dnrprICDa11 == 0 ? "" : formatter.format(dnrprICDa11));
 		   				headerCellNonRegPenICda2.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda3.setCellValue(dnrprICDa7 == 0 ? "" : formatter.format(dnrprICDa7));
 		   				headerCellNonRegPenICda3.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda4.setCellValue(dnrprICDa5 == 0 ? "" : formatter.format(dnrprICDa5));
 		   				headerCellNonRegPenICda4.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda5.setCellValue(dnrprICDa2 == 0 ? "" : formatter.format(dnrprICDa2));
 		   				headerCellNonRegPenICda5.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda6.setCellValue(dnrprICDa == 0 ? "" :  formatter.format(dnrprICDa));
 		   				headerCellNonRegPenICda6.setCellStyle(styleRighAlignICOTH);

 		   				headerCellNonRegPenICda7
 		   						.setCellValue(formatter.format(dnrprICDa15 + dnrprICDa11 + dnrprICDa7 + dnrprICDa5 + dnrprICDa2 + dnrprICDa));
 		   				headerCellNonRegPenICda7.setCellStyle(styleRighAlignICOTH);

 		   			}

 		   			// Non Regulatory - Pending Remark's (Datamatics) Subtype ICIC 


 		   			int dNRegpenICdas15 = 0, dNRegpenICdas11 = 0, dNRegpenICdas7 = 0, dNRegpenICdas5 = 0, dNRegpenICdas2 = 0,
 		   					dNRegpenICdas = 0;
 		   			String remNonRegPendaSub = "";
 		   			
 		   			List<FinOppsModel> nonRegPenResIcDaLi = new ArrayList<>();

 		   			for (int indx = 0; indx < NonRegPenResIcDaList.size(); indx++) {

 		   				if (!remNonRegPendaSub.equalsIgnoreCase(NonRegPenResIcDaList.get(indx).getFinalRemark())) {
 		   					if ((remNonRegPendaSub != null && !remNonRegPendaSub.equals(""))) {
 		   						
 		   						
 		   						FinOppsModel regModelPenda = new FinOppsModel(remNonRegPendaSub, 
 		   								String.valueOf(dNRegpenICdas15),
 		   								String.valueOf(dNRegpenICdas11), 
 		   								String.valueOf(dNRegpenICdas7), 
 		   								String.valueOf(dNRegpenICdas5),
 		   								String.valueOf(dNRegpenICdas2),
 		   								String.valueOf(dNRegpenICdas),
 		   								String.valueOf(dNRegpenICdas15
 		   										+ dNRegpenICdas11 + dNRegpenICdas7 + dNRegpenICdas5 + dNRegpenICdas2 + dNRegpenICdas));
 		   					nonRegPenResIcDaLi.add(regModelPenda);

 		   					}
 		   						
 		   					remNonRegPendaSub = NonRegPenResIcDaList.get(indx).getFinalRemark();

 		   					dNRegpenICdas15 = 0;
 		   					dNRegpenICdas11 = 0;
 		   					dNRegpenICdas7 = 0;
 		   					dNRegpenICdas5 = 0;
 		   					dNRegpenICdas2 = 0;
 		   					dNRegpenICdas = 0;

 		   				}

// 		   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
// 		   				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

 		   				if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 		   					dNRegpenICdas15 += NonRegPenResIcDaList.get(indx).getCount();
 		   				} else if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 		   					dNRegpenICdas11 += NonRegPenResIcDaList.get(indx).getCount();
 		   				} else if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 		   					dNRegpenICdas7 += NonRegPenResIcDaList.get(indx).getCount();
 		   				} else if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 		   					dNRegpenICdas5 += NonRegPenResIcDaList.get(indx).getCount();
 		   				} else if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 		   					dNRegpenICdas2 += NonRegPenResIcDaList.get(indx).getCount();
 		   				} else if (NonRegPenResIcDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 		   					dNRegpenICdas += NonRegPenResIcDaList.get(indx).getCount();
 		   				}
 		   			}
 		   			
 		   			FinOppsModel regModelPenda = new FinOppsModel(remNonRegPendaSub, 
 		   					String.valueOf(dNRegpenICdas15),
 		   					String.valueOf(dNRegpenICdas11), 
 		   					String.valueOf(dNRegpenICdas7), 
 		   					String.valueOf(dNRegpenICdas5),
 		   					String.valueOf(dNRegpenICdas2),
 		   					String.valueOf(dNRegpenICdas),
 		   					String.valueOf(dNRegpenICdas15
 		   							+ dNRegpenICdas11 + dNRegpenICdas7 + dNRegpenICdas5 + dNRegpenICdas2 + dNRegpenICdas));
 		   		nonRegPenResIcDaLi.add(regModelPenda);

 		   			
 		   			Collections.sort(nonRegPenResIcDaLi, new Comparator<FinOppsModel>() {
 		   				@Override
 		   				public int compare(FinOppsModel a1, FinOppsModel a2) {
 		   					return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
 		   				}
 		   			});

 		   			for (FinOppsModel model : nonRegPenResIcDaLi) {



 		   				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
 		   				XSSFCell headerCellRegPenOthda = rowHeadernros.createCell(0);
 		   				XSSFCell headerCellRegPenOthda1 = rowHeadernros.createCell(1);
 		   				XSSFCell headerCellRegPenOthda2 = rowHeadernros.createCell(2);
 		   				XSSFCell headerCellRegPenOthda3 = rowHeadernros.createCell(3);
 		   				XSSFCell headerCellRegPenOthda4 = rowHeadernros.createCell(4);
 		   				XSSFCell headerCellRegPenOthda5 = rowHeadernros.createCell(5);
 		   				XSSFCell headerCellRegPenOthda6 = rowHeadernros.createCell(6);
 		   				XSSFCell headerCellRegPenOthda7 = rowHeadernros.createCell(7);

 		   				headerCellRegPenOthda.setCellValue(model.getRegChannelSubType());
 		   				headerCellRegPenOthda.setCellStyle(style31);

 		   				headerCellRegPenOthda1.setCellValue(dNRegpenICdas15 == 0 ? "" : formatter.format(Integer.parseInt(model.getD15())));
 		   				headerCellRegPenOthda1.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda2.setCellValue(dNRegpenICdas11 == 0 ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
 		   				headerCellRegPenOthda2.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda3.setCellValue(dNRegpenICdas7 == 0 ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
 		   				headerCellRegPenOthda3.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda4.setCellValue(dNRegpenICdas5 == 0 ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
 		   				headerCellRegPenOthda4.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda5.setCellValue(dNRegpenICdas2 == 0 ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
 		   				headerCellRegPenOthda5.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda6.setCellValue(dNRegpenICdas == 0 ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
 		   				headerCellRegPenOthda6.setCellStyle(styleRighAlign);

 		   				headerCellRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
 		   				headerCellRegPenOthda7.setCellStyle(styleRighAlign);

 		   			}
 		   		}

//=====================================================================================================================================================================
 		    		// Non Regulatory pending remark Other channel count

 		 		int dnrpoc15 = 0, dnrpoc11 = 0, dnrpoc7 = 0, dnrpoc5 = 0, dnrpoc2 = 0, dnrpoc1 = 0;
 		 		String nrpheading = "Other Channel";

 		 		for (int indx = 0; indx < NonRegOthCount.size(); indx++) {

 		 			if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
 		 				dnrpoc15 += NonRegOthCount.get(indx).getCount();

 		 			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
 		 				dnrpoc11 += NonRegOthCount.get(indx).getCount();

 		 			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
 		 				dnrpoc7 += NonRegOthCount.get(indx).getCount();

 		 			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
 		 				dnrpoc5 += NonRegOthCount.get(indx).getCount();

 		 			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
 		 				dnrpoc2 += NonRegOthCount.get(indx).getCount();

 		 			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
 		 				dnrpoc1 += NonRegOthCount.get(indx).getCount();

 		 			}
 		 		}

 		 		XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
 		 		XSSFCell headerCellnrpoc = rowHeaderpv.createCell(0);
 		 		XSSFCell headerCellnrpoc1 = rowHeaderpv.createCell(1);
 		 		XSSFCell headerCellnrpoc2 = rowHeaderpv.createCell(2);
 		 		XSSFCell headerCellnrpoc3 = rowHeaderpv.createCell(3);
 		 		XSSFCell headerCellnrpoc4 = rowHeaderpv.createCell(4);
 		 		XSSFCell headerCellnrpoc5 = rowHeaderpv.createCell(5);
 		 		XSSFCell headerCellnrpoc6 = rowHeaderpv.createCell(6);
 		 		XSSFCell headerCellnrpoc7 = rowHeaderpv.createCell(7);

 		 		headerCellnrpoc.setCellValue(nrpheading);
 		 		headerCellnrpoc.setCellStyle(style32);

 		 		headerCellnrpoc1.setCellValue(dnrpoc15 == 0 ? "" :formatter.format(dnrpoc15));
 		 		headerCellnrpoc1.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc2.setCellValue(dnrpoc11 == 0 ? "" : formatter.format(dnrpoc11));
 		 		headerCellnrpoc2.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc3.setCellValue(dnrpoc7 == 0 ? "" : formatter.format(dnrpoc7));
 		 		headerCellnrpoc3.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc4.setCellValue(dnrpoc5 == 0 ? "" : formatter.format(dnrpoc5));
 		 		headerCellnrpoc4.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc5.setCellValue(dnrpoc2 == 0 ? "" :  formatter.format(dnrpoc2));
 		 		headerCellnrpoc5.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc6.setCellValue(dnrpoc1 == 0 ? "" : formatter.format(dnrpoc1));
 		 		headerCellnrpoc6.setCellStyle(styleRighAlignICOTH);

 		 		headerCellnrpoc7.setCellValue(formatter.format(dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1));
 		 		headerCellnrpoc7.setCellStyle(styleRighAlignICOTH);
 // ===========================================================================================================================
 				// Non Regulatory - Pending Reason Other Channel (Prodata mumbai)

				int dnrprOthpm15 = 0, dnrprOthpm11 = 0, dnrprOthpm7 = 0, dnrprOthpm5 = 0, dnrprOthpm2 = 0, dnrprOthpm = 0;
				String nonregPenRemOthPM = "PRODATA - MUMBAI";

				if (NonRegPenRemOthPDMuCount.size() > 0) {
					++prorow;

					for (int indx = 0; indx < NonRegPenRemOthPDMuCount.size(); indx++) {
						XSSFRow rowHeaderpd = sheet1.createRow(prorow);
						XSSFCell headerCellNonRegPenOthPRMU = rowHeaderpd.createCell(0);
						XSSFCell headerCellNonRegPenOthPRMU1 = rowHeaderpd.createCell(1);
						XSSFCell headerCellNonRegPenOthPRMU2 = rowHeaderpd.createCell(2);
						XSSFCell headerCellNonRegPenOthPRMU3 = rowHeaderpd.createCell(3);
						XSSFCell headerCellNonRegPenOthPRMU4 = rowHeaderpd.createCell(4);
						XSSFCell headerCellNonRegPenOthPRMU5 = rowHeaderpd.createCell(5);
						XSSFCell headerCellNonRegPenOthPRMU6 = rowHeaderpd.createCell(6);
						XSSFCell headerCellNonRegPenOthPRMU7 = rowHeaderpd.createCell(7);

						// //System.out.println("Ageing value: " +
						// RegPenRemOthCACHCount.get(indx).getCount());
//		   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

						if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dnrprOthpm15 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dnrprOthpm11 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dnrprOthpm7 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dnrprOthpm5 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dnrprOthpm2 += NonRegPenRemOthPDMuCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dnrprOthpm += NonRegPenRemOthPDMuCount.get(indx).getCount();
						}

						headerCellNonRegPenOthPRMU.setCellValue(nonregPenRemOthPM);
						headerCellNonRegPenOthPRMU.setCellStyle(style32);

						headerCellNonRegPenOthPRMU1.setCellValue(dnrprOthpm15 == 0 ? "" : formatter.format(dnrprOthpm15));
						headerCellNonRegPenOthPRMU1.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU2.setCellValue(dnrprOthpm11 == 0 ? "" : formatter.format(dnrprOthpm11));
						headerCellNonRegPenOthPRMU2.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU3.setCellValue(dnrprOthpm7 == 0 ? "" : formatter.format(dnrprOthpm7));
						headerCellNonRegPenOthPRMU3.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU4.setCellValue(dnrprOthpm5 == 0 ? "" : formatter.format(dnrprOthpm5));
						headerCellNonRegPenOthPRMU4.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU5.setCellValue(dnrprOthpm2 == 0 ? "" : formatter.format(dnrprOthpm2));
						headerCellNonRegPenOthPRMU5.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU6.setCellValue(dnrprOthpm == 0 ? "" : formatter.format(dnrprOthpm));
						headerCellNonRegPenOthPRMU6.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPRMU7.setCellValue(formatter.format(
								dnrprOthpm15 + dnrprOthpm11 + dnrprOthpm7 + dnrprOthpm5 + dnrprOthpm2 + dnrprOthpm));
						headerCellNonRegPenOthPRMU7.setCellStyle(styleRighAlignICOTH);

					}

					// Regulatory - Pending Reason other channel (Prodata Mumbai) Subtype

//		   		

					int dNRegpenOthPRMUs15 = 0, dNRegpenOthPRMUs11 = 0, dNRegpenOthPRMUs7 = 0, dNRegpenOthPRMUs5 = 0,
							dNRegpenOthPRMUs2 = 0, dNRegpenOthPRMUs = 0;
					String nonRegPenOthPRMUSub = "";

					List<FinOppsModel> nonRegPenReasOthPDMuLi=new ArrayList<>();
					
					for (int indx = 0; indx < nonRegPenReasOthPDMuList.size(); indx++) {

						if (!nonRegPenOthPRMUSub.equalsIgnoreCase(nonRegPenReasOthPDMuList.get(indx).getStandardRemark())) {
							if ((nonRegPenOthPRMUSub != null && !nonRegPenOthPRMUSub.equals(""))) {
								
								
								FinOppsModel nonRegModelOthPMU = new FinOppsModel(nonRegPenOthPRMUSub,
										String.valueOf(dNRegpenOthPRMUs15),
										String.valueOf(dNRegpenOthPRMUs11),
										String.valueOf(dNRegpenOthPRMUs7), 
										String.valueOf(dNRegpenOthPRMUs5),
										String.valueOf(dNRegpenOthPRMUs2),
										String.valueOf(dNRegpenOthPRMUs), 
										String.valueOf(dNRegpenOthPRMUs15
												+ dNRegpenOthPRMUs11 + dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs));
								nonRegPenReasOthPDMuLi.add(nonRegModelOthPMU);

												}

							nonRegPenOthPRMUSub = nonRegPenReasOthPDMuList.get(indx).getStandardRemark();

							dNRegpenOthPRMUs15 = 0;
							dNRegpenOthPRMUs11 = 0;
							dNRegpenOthPRMUs7 = 0;
							dNRegpenOthPRMUs5 = 0;
							dNRegpenOthPRMUs2 = 0;
							dNRegpenOthPRMUs = 0;

						}

//		   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

						if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dNRegpenOthPRMUs15 += nonRegPenReasOthPDMuList.get(indx).getCount();
						} else if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dNRegpenOthPRMUs11 += nonRegPenReasOthPDMuList.get(indx).getCount();
						} else if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dNRegpenOthPRMUs7 += nonRegPenReasOthPDMuList.get(indx).getCount();
						} else if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dNRegpenOthPRMUs5 += nonRegPenReasOthPDMuList.get(indx).getCount();
						} else if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dNRegpenOthPRMUs2 += nonRegPenReasOthPDMuList.get(indx).getCount();
						} else if (nonRegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dNRegpenOthPRMUs += nonRegPenReasOthPDMuList.get(indx).getCount();
						}
					}

					
					
					FinOppsModel nonRegModelOthPMU = new FinOppsModel(nonRegPenOthPRMUSub,
							String.valueOf(dNRegpenOthPRMUs15),
							String.valueOf(dNRegpenOthPRMUs11),
							String.valueOf(dNRegpenOthPRMUs7), 
							String.valueOf(dNRegpenOthPRMUs5),
							String.valueOf(dNRegpenOthPRMUs2),
							String.valueOf(dNRegpenOthPRMUs), 
							String.valueOf(dNRegpenOthPRMUs15
									+ dNRegpenOthPRMUs11 + dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs));
					nonRegPenReasOthPDMuLi.add(nonRegModelOthPMU);

					Collections.sort(nonRegPenReasOthPDMuLi, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenReasOthPDMuLi) {

			
						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellNonRegPenOthPRMUSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellNonRegPenOthPRMUSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellNonRegPenOthPRMUSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellNonRegPenOthPRMUSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellNonRegPenOthPRMUSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellNonRegPenOthPRMUSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellNonRegPenOthPRMUSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellNonRegPenOthPRMUSub8 = rowHeadernros.createCell(7);

						headerCellNonRegPenOthPRMUSub1.setCellValue(model.getRegChannelSubType());
						headerCellNonRegPenOthPRMUSub1.setCellStyle(style31);

						headerCellNonRegPenOthPRMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
						headerCellNonRegPenOthPRMUSub2.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
						headerCellNonRegPenOthPRMUSub3.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
						headerCellNonRegPenOthPRMUSub4.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
						headerCellNonRegPenOthPRMUSub5.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
						headerCellNonRegPenOthPRMUSub6.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
						headerCellNonRegPenOthPRMUSub7.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPRMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
						headerCellNonRegPenOthPRMUSub8.setCellStyle(styleRighAlign);

					}
				}
//==============================================================================================================================
				// Non Regulatory - Pending Reason Other Channel(PRODATA - CHENNAI)

				int dnrprothpc15 = 0, dnrprothpc11 = 0, dnrprothpc7 = 0, dnrprothpc5 = 0, dnrprothpc2 = 0, dnrprothpc = 0;
				String nonRegPenRemOthPDCh = "PRODATA-CHENNAI";
				if (NonRegPenRemOthPDCHCount.size() > 0) {
					prorow++;

					XSSFRow rowHeaderpd = sheet1.createRow(prorow);

					for (int indx = 0; indx < NonRegPenRemOthPDCHCount.size(); indx++) {
						XSSFCell headerCellNonRegPenOthPDCh = rowHeaderpd.createCell(0);
						XSSFCell headerCellNonRegPenOthPDCh1 = rowHeaderpd.createCell(1);
						XSSFCell headerCellNonRegPenOthPDCh2 = rowHeaderpd.createCell(2);
						XSSFCell headerCellNonRegPenOthPDCh3 = rowHeaderpd.createCell(3);
						XSSFCell headerCellNonRegPenOthPDCh4 = rowHeaderpd.createCell(4);
						XSSFCell headerCellNonRegPenOthPDCh5 = rowHeaderpd.createCell(5);
						XSSFCell headerCellNonRegPenOthPDCh6 = rowHeaderpd.createCell(6);
						XSSFCell headerCellNonRegPenOthPDCh7 = rowHeaderpd.createCell(7);

//					 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getCount());
//					 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getAgeing());

						if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dnrprothpc15 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dnrprothpc11 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dnrprothpc7 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dnrprothpc5 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dnrprothpc2 += NonRegPenRemOthPDCHCount.get(indx).getCount();
						} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dnrprothpc += NonRegPenRemOthPDCHCount.get(indx).getCount();
						}

						headerCellNonRegPenOthPDCh.setCellValue(nonRegPenRemOthPDCh);
						headerCellNonRegPenOthPDCh.setCellStyle(style32);

						headerCellNonRegPenOthPDCh1.setCellValue(dnrprothpc15 == 0 ? "" : formatter.format(dnrprothpc15));
						headerCellNonRegPenOthPDCh1.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh2.setCellValue(dnrprothpc11 == 0 ? "" : formatter.format(dnrprothpc11));
						headerCellNonRegPenOthPDCh2.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh3.setCellValue(dnrprothpc7 == 0 ? "" : formatter.format(dnrprothpc7));
						headerCellNonRegPenOthPDCh3.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh4.setCellValue(dnrprothpc5 == 0 ? "" :formatter.format(dnrprothpc5));
						headerCellNonRegPenOthPDCh4.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh5.setCellValue(dnrprothpc2 == 0 ? "" : formatter.format(dnrprothpc2));
						headerCellNonRegPenOthPDCh5.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh6.setCellValue(dnrprothpc == 0 ? "" : formatter.format(dnrprothpc));
						headerCellNonRegPenOthPDCh6.setCellStyle(styleRighAlignICOTH);

						headerCellNonRegPenOthPDCh7.setCellValue(formatter.format(
								dnrprothpc15 + dnrprothpc11 + dnrprothpc7 + dnrprothpc5 + dnrprothpc2 + dnrprothpc));
						headerCellNonRegPenOthPDCh7.setCellStyle(styleRighAlignICOTH);

					}

					// Non Regulatory - Pending Reason (Prodata - CHENNAI) Subtype

					int dNRegpenOthPDCHs15 = 0, dNRegpenOthPDCHs11 = 0, dNRegpenOthPDCHs7 = 0, dNRegpenOthPDCHs5 = 0,
							dNRegpenOthPDCHs2 = 0, dNRegpenOthPDCHs = 0;
					String nonRegPenOthproCheSub = "";

					List<FinOppsModel> nonRegPenResOthPDChli =new ArrayList<>();
					
					
					for (int indx = 0; indx < nonRegPenReasOthPDChList.size(); indx++) {
						
					 if (!nonRegPenOthproCheSub.equalsIgnoreCase(nonRegPenReasOthPDChList.get(indx).getStandardRemark())) {
							if ((nonRegPenOthproCheSub != null && !nonRegPenOthproCheSub.equals(""))) {
								
								
								FinOppsModel nonRegModelOthPC = new FinOppsModel(nonRegPenOthproCheSub,
										String.valueOf(dNRegpenOthPDCHs15),
										String.valueOf(dNRegpenOthPDCHs11),
										String.valueOf(dNRegpenOthPDCHs7), 
										String.valueOf(dNRegpenOthPDCHs5),
										String.valueOf(dNRegpenOthPDCHs2),
										String.valueOf(dNRegpenOthPDCHs), 
										String.valueOf(dNRegpenOthPDCHs15
												+ dNRegpenOthPDCHs11 + dNRegpenOthPDCHs7 + dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs));
								nonRegPenResOthPDChli.add(nonRegModelOthPC);

													}

							nonRegPenOthproCheSub = nonRegPenReasOthPDChList.get(indx).getStandardRemark();

							dNRegpenOthPDCHs15 = 0;
							dNRegpenOthPDCHs11 = 0;
							dNRegpenOthPDCHs7 = 0;
							dNRegpenOthPDCHs5 = 0;
							dNRegpenOthPDCHs2 = 0;
							dNRegpenOthPDCHs = 0;

						}

//		   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//		   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

						if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
							dNRegpenOthPDCHs15 += nonRegPenReasOthPDChList.get(indx).getCount();
						} else if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
							dNRegpenOthPDCHs11 += nonRegPenReasOthPDChList.get(indx).getCount();
						} else if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
							dNRegpenOthPDCHs7 += nonRegPenReasOthPDChList.get(indx).getCount();
						} else if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
							dNRegpenOthPDCHs5 += nonRegPenReasOthPDChList.get(indx).getCount();
						} else if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
							dNRegpenOthPDCHs2 += nonRegPenReasOthPDChList.get(indx).getCount();
						} else if (nonRegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
							dNRegpenOthPDCHs += nonRegPenReasOthPDChList.get(indx).getCount();
						}
					}
					
					FinOppsModel nonRegModelOthPC = new FinOppsModel(nonRegPenOthproCheSub,
							String.valueOf(dNRegpenOthPDCHs15),
							String.valueOf(dNRegpenOthPDCHs11),
							String.valueOf(dNRegpenOthPDCHs7), 
							String.valueOf(dNRegpenOthPDCHs5),
							String.valueOf(dNRegpenOthPDCHs2),
							String.valueOf(dNRegpenOthPDCHs), 
							String.valueOf(dNRegpenOthPDCHs15
									+ dNRegpenOthPDCHs11 + dNRegpenOthPDCHs7 + dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs));
					nonRegPenResOthPDChli.add(nonRegModelOthPC);
					
					Collections.sort(nonRegPenResOthPDChli, new Comparator<FinOppsModel>() {
						@Override
						public int compare(FinOppsModel a1, FinOppsModel a2) {
							return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
						}
					});

					for (FinOppsModel model : nonRegPenResOthPDChli) {


						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellNonRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellNonRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellNonRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellNonRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellNonRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellNonRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellNonRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellNonRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

						headerCellNonRegPenOthPDCHSub1.setCellValue(model.getRegChannelSubType());
						headerCellNonRegPenOthPDCHSub1.setCellStyle(style31);

						headerCellNonRegPenOthPDCHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
						headerCellNonRegPenOthPDCHSub2.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
						headerCellNonRegPenOthPDCHSub3.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
						headerCellNonRegPenOthPDCHSub4.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
						headerCellNonRegPenOthPDCHSub5.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
						headerCellNonRegPenOthPDCHSub6.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
						headerCellNonRegPenOthPDCHSub7.setCellStyle(styleRighAlign);

						headerCellNonRegPenOthPDCHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
						headerCellNonRegPenOthPDCHSub8.setCellStyle(styleRighAlign);
					}
				}
			
//				============================================================================================================================

						// Non Regulatory - Pending Reason Other Channel (Cams- MUMBAI)

						int dnrprOthcm15 = 0, dnrprOthcm11 = 0, dnrprOthcm7 = 0, dnrprOthcm5 = 0, dnrprOthcm2 = 0, dnrprOthcm = 0;
						String regPenRemOthCMMu = "CAMS - MUMBAI";

						if (NonRegPenRemOthCAMUCount.size() > 0) {
							++prorow;

							XSSFRow rowHeaderpd = sheet1.createRow(prorow);

							for (int indx = 0; indx < NonRegPenRemOthCAMUCount.size(); indx++) {
								XSSFCell headerCellNonRegPenOthCMMu = rowHeaderpd.createCell(0);
								XSSFCell headerCellNonRegPenOthCMMu1 = rowHeaderpd.createCell(1);
								XSSFCell headerCellNonRegPenOthCMMu2 = rowHeaderpd.createCell(2);
								XSSFCell headerCellNonRegPenOthCMMu3 = rowHeaderpd.createCell(3);
								XSSFCell headerCellNonRegPenOthCMMu4 = rowHeaderpd.createCell(4);
								XSSFCell headerCellNonRegPenOthCMMu5 = rowHeaderpd.createCell(5);
								XSSFCell headerCellNonRegPenOthCMMu6 = rowHeaderpd.createCell(6);
								XSSFCell headerCellNonRegPenOthCMMu7 = rowHeaderpd.createCell(7);

//				   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//				   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

								if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dnrprOthcm15 += NonRegPenRemOthCAMUCount.get(indx).getCount();
								} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dnrprOthcm11 += NonRegPenRemOthCAMUCount.get(indx).getCount();
								} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
									dnrprOthcm7 += NonRegPenRemOthCAMUCount.get(indx).getCount();
								} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dnrprOthcm5 += NonRegPenRemOthCAMUCount.get(indx).getCount();
								} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dnrprOthcm2 += NonRegPenRemOthCAMUCount.get(indx).getCount();
								} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dnrprOthcm += NonRegPenRemOthCAMUCount.get(indx).getCount();
								}

								headerCellNonRegPenOthCMMu.setCellValue(regPenRemOthCMMu);
								headerCellNonRegPenOthCMMu.setCellStyle(style32);

								headerCellNonRegPenOthCMMu1.setCellValue(dnrprOthcm15 == 0 ? "" : formatter.format(dnrprOthcm15));
								headerCellNonRegPenOthCMMu1.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu2.setCellValue(dnrprOthcm11 == 0 ? "" :formatter.format(dnrprOthcm11));
								headerCellNonRegPenOthCMMu2.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu3.setCellValue(dnrprOthcm7 == 0 ? "" : formatter.format(dnrprOthcm7));
								headerCellNonRegPenOthCMMu3.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu4.setCellValue(dnrprOthcm5 == 0 ? "" : formatter.format(dnrprOthcm5));
								headerCellNonRegPenOthCMMu4.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu5.setCellValue(dnrprOthcm2 == 0 ? "" : formatter.format(dnrprOthcm2));
								headerCellNonRegPenOthCMMu5.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu6.setCellValue(dnrprOthcm == 0 ? "" : formatter.format(dnrprOthcm));
								headerCellNonRegPenOthCMMu6.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMMu7.setCellValue(
										formatter.format(dnrprOthcm15 + dnrprOthcm11 + dnrprOthcm7 + dnrprOthcm5 + dnrprOthcm2 + dnrprOthcm));
								headerCellNonRegPenOthCMMu7.setCellStyle(styleRighAlignICOTH);
							}

							// Non Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

							int dNRegpenOthCAMUs15 = 0, dNRegpenOthCAMUs11 = 0, dNRegpenOthCAMUs7 = 0, dNRegpenOthCAMUs5 = 0,
									dNRegpenOthCAMUs2 = 0, dNRegpenOthCAMUs = 0;
							String NonRegPenOthCamsMUSub = "";

				   			List<FinOppsModel> nonRegPenRemOthCAMUli = new ArrayList<>();

							for (int indx = 0; indx < nonRegPenReasOthCAMUList.size(); indx++) {

								if (!NonRegPenOthCamsMUSub.equalsIgnoreCase(nonRegPenReasOthCAMUList.get(indx).getStandardRemark())) {
									if ((NonRegPenOthCamsMUSub != null && !NonRegPenOthCamsMUSub.equals(""))) {
										
										
										
										FinOppsModel nonregModelOthCM= new FinOppsModel(NonRegPenOthCamsMUSub,
												String.valueOf(dNRegpenOthCAMUs15),
												String.valueOf(dNRegpenOthCAMUs11),
												String.valueOf(dNRegpenOthCAMUs7), 
												String.valueOf(dNRegpenOthCAMUs5),
												String.valueOf(dNRegpenOthCAMUs2),
												String.valueOf(dNRegpenOthCAMUs), 
												String.valueOf(dNRegpenOthCAMUs15
														+ dNRegpenOthCAMUs11 + dNRegpenOthCAMUs7 + dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs));
										nonRegPenRemOthCAMUli.add(nonregModelOthCM);


														}

									NonRegPenOthCamsMUSub = nonRegPenReasOthCAMUList.get(indx).getStandardRemark();

									dNRegpenOthCAMUs15 = 0;
									dNRegpenOthCAMUs11 = 0;
									dNRegpenOthCAMUs7 = 0;
									dNRegpenOthCAMUs5 = 0;
									dNRegpenOthCAMUs2 = 0;
									dNRegpenOthCAMUs = 0;

								}

//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

								if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dNRegpenOthCAMUs15 += nonRegPenReasOthCAMUList.get(indx).getCount();
								} else if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dNRegpenOthCAMUs11 += nonRegPenReasOthCAMUList.get(indx).getCount();
								} else if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dNRegpenOthCAMUs7 += nonRegPenReasOthCAMUList.get(indx).getCount();
								} else if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dNRegpenOthCAMUs5 += nonRegPenReasOthCAMUList.get(indx).getCount();
								} else if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dNRegpenOthCAMUs2 += nonRegPenReasOthCAMUList.get(indx).getCount();
								} else if (nonRegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dNRegpenOthCAMUs += nonRegPenReasOthCAMUList.get(indx).getCount();
								}
							}
							
							FinOppsModel nonregModelOthCM= new FinOppsModel(NonRegPenOthCamsMUSub,
									String.valueOf(dNRegpenOthCAMUs15),
									String.valueOf(dNRegpenOthCAMUs11),
									String.valueOf(dNRegpenOthCAMUs7), 
									String.valueOf(dNRegpenOthCAMUs5),
									String.valueOf(dNRegpenOthCAMUs2),
									String.valueOf(dNRegpenOthCAMUs), 
									String.valueOf(dNRegpenOthCAMUs15
											+ dNRegpenOthCAMUs11 + dNRegpenOthCAMUs7 + dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs));
							nonRegPenRemOthCAMUli.add(nonregModelOthCM);
							
							Collections.sort(nonRegPenRemOthCAMUli, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : nonRegPenRemOthCAMUli) {


								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
								XSSFCell headerCellNonRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
								XSSFCell headerCellNonRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
								XSSFCell headerCellNonRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
								XSSFCell headerCellNonRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
								XSSFCell headerCellNonRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
								XSSFCell headerCellNonRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
								XSSFCell headerCellNonRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
								XSSFCell headerCellNonRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

								headerCellNonRegPenOthCAMUSub1.setCellValue(model.getRegChannelSubType());
								headerCellNonRegPenOthCAMUSub1.setCellStyle(style31);

								headerCellNonRegPenOthCAMUSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
								headerCellNonRegPenOthCAMUSub2.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
								headerCellNonRegPenOthCAMUSub3.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
								headerCellNonRegPenOthCAMUSub4.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
								headerCellNonRegPenOthCAMUSub5.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
								headerCellNonRegPenOthCAMUSub6.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
								headerCellNonRegPenOthCAMUSub7.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCAMUSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
								headerCellNonRegPenOthCAMUSub8.setCellStyle(styleRighAlign);
							}
						}
//===========================================================================================================================
						// NOn Regulatory - Pending Reason Other Channel (CAMS - CHENNAI)

						int dnrprOthcc15 = 0, dnrprOthcc11 = 0, dnrprOthcc7 = 0, dnrprOthcc5 = 0, dnrprOthcc2 = 0, dnrprOthcc = 0;
						String nonregPenRemOthCMCh = "CAMS - CHENNAI";

						if (NonRegPenRemOthCACHCount.size() > 0) {
							prorow++;
							XSSFRow rowHeaderpd = sheet1.createRow(prorow);

							for (int indx = 0; indx < NonRegPenRemOthCACHCount.size(); indx++) {
								XSSFCell headerCellNonRegPenOthCMCh = rowHeaderpd.createCell(0);
								XSSFCell headerCellNonRegPenOthCMCh1 = rowHeaderpd.createCell(1);
								XSSFCell headerCellNonRegPenOthCMCh2 = rowHeaderpd.createCell(2);
								XSSFCell headerCellNonRegPenOthCMCh3 = rowHeaderpd.createCell(3);
								XSSFCell headerCellNonRegPenOthCMCh4 = rowHeaderpd.createCell(4);
								XSSFCell headerCellNonRegPenOthCMCh5 = rowHeaderpd.createCell(5);
								XSSFCell headerCellNonRegPenOthCMCh6 = rowHeaderpd.createCell(6);
								XSSFCell headerCellNonRegPenOthCMCh7 = rowHeaderpd.createCell(7);

								// //System.out.println("Ageing value: " +
								// RegPenRemOthCACHCount.get(indx).getCount());
//				   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

								if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dnrprOthcc15 += NonRegPenRemOthCACHCount.get(indx).getCount();
								} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dnrprOthcc11 += NonRegPenRemOthCACHCount.get(indx).getCount();
								} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dnrprOthcc7 += NonRegPenRemOthCACHCount.get(indx).getCount();
								} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dnrprOthcc5 += NonRegPenRemOthCACHCount.get(indx).getCount();
								} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dnrprOthcc2 += NonRegPenRemOthCACHCount.get(indx).getCount();
								} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dnrprOthcc += NonRegPenRemOthCACHCount.get(indx).getCount();
								}

								headerCellNonRegPenOthCMCh.setCellValue(nonregPenRemOthCMCh);
								headerCellNonRegPenOthCMCh.setCellStyle(style32);

								headerCellNonRegPenOthCMCh1.setCellValue(dnrprOthcc15 == 0 ? "" : formatter.format(dnrprOthcc15));
								headerCellNonRegPenOthCMCh1.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh2.setCellValue(dnrprOthcc11 == 0 ? "" : formatter.format(dnrprOthcc11));
								headerCellNonRegPenOthCMCh2.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh3.setCellValue(dnrprOthcc7 == 0 ? "" : formatter.format(dnrprOthcc7));
								headerCellNonRegPenOthCMCh3.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh4.setCellValue(dnrprOthcc5 == 0 ? "" : formatter.format(dnrprOthcc5));
								headerCellNonRegPenOthCMCh4.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh5.setCellValue(dnrprOthcc2 == 0 ? "" : formatter.format(dnrprOthcc2));
								headerCellNonRegPenOthCMCh5.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh6.setCellValue(dnrprOthcc == 0 ? "" : formatter.format(dnrprOthcc));
								headerCellNonRegPenOthCMCh6.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenOthCMCh7.setCellValue(formatter.format(
										dnrprOthcc15 + dnrprOthcc11 + dnrprOthcc7 + dnrprOthcc5 + dnrprOthcc2 + dnrprOthcc));
								headerCellNonRegPenOthCMCh7.setCellStyle(styleRighAlignICOTH);

							}

							// Regulatory - Pending Reason other channel (Cams Chenni) Subtype

//				   		

							int dNRegpenOthCACHs15 = 0, dNRegpenOthCACHs11 = 0, dNRegpenOthCACHs7 = 0, dNRegpenOthCACHs5 = 0,
									dNRegpenOthCACHs2 = 0, dNRegpenOthCACHs = 0;
							String nonRegPenOthCamsCheSub = "";
							
							List<FinOppsModel> nonRegPenRemOthCAChLi=new ArrayList<>();

							for (int indx = 0; indx < NonRegPenReasOthCAChList.size(); indx++) { 

								if (!nonRegPenOthCamsCheSub.equalsIgnoreCase(NonRegPenReasOthCAChList.get(indx).getStandardRemark())) {
									if ((nonRegPenOthCamsCheSub != null && !nonRegPenOthCamsCheSub.equals(""))) {

										
										FinOppsModel regModelOthCC = new FinOppsModel(nonRegPenOthCamsCheSub,
												String.valueOf(dNRegpenOthCACHs15),
												String.valueOf(dNRegpenOthCACHs11),
												String.valueOf(dNRegpenOthCACHs7), 
												String.valueOf(dNRegpenOthCACHs5),
												String.valueOf(dNRegpenOthCACHs2),
												String.valueOf(dNRegpenOthCACHs), 
												String.valueOf(dNRegpenOthCACHs15
														+ dNRegpenOthCACHs11 + dNRegpenOthCACHs7 + dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs));
										nonRegPenRemOthCAChLi.add(regModelOthCC);
										
										
														}

									nonRegPenOthCamsCheSub = NonRegPenReasOthCAChList.get(indx).getStandardRemark();

									dNRegpenOthCACHs15 = 0;
									dNRegpenOthCACHs11 = 0;
									dNRegpenOthCACHs7 = 0;
									dNRegpenOthCACHs5 = 0;
									dNRegpenOthCACHs2 = 0;
									dNRegpenOthCACHs = 0;

								}

//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

								if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dNRegpenOthCACHs15 += NonRegPenReasOthCAChList.get(indx).getCount();
								} else if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dNRegpenOthCACHs11 += NonRegPenReasOthCAChList.get(indx).getCount();
								} else if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dNRegpenOthCACHs7 += NonRegPenReasOthCAChList.get(indx).getCount();
								} else if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dNRegpenOthCACHs5 += NonRegPenReasOthCAChList.get(indx).getCount();
								} else if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dNRegpenOthCACHs2 += NonRegPenReasOthCAChList.get(indx).getCount();
								} else if (NonRegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dNRegpenOthCACHs += NonRegPenReasOthCAChList.get(indx).getCount();
								}
							}
							

							
							FinOppsModel regModelOthCC = new FinOppsModel(nonRegPenOthCamsCheSub,
									String.valueOf(dNRegpenOthCACHs15),
									String.valueOf(dNRegpenOthCACHs11),
									String.valueOf(dNRegpenOthCACHs7), 
									String.valueOf(dNRegpenOthCACHs5),
									String.valueOf(dNRegpenOthCACHs2),
									String.valueOf(dNRegpenOthCACHs), 
									String.valueOf(dNRegpenOthCACHs15
											+ dNRegpenOthCACHs11 + dNRegpenOthCACHs7 + dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs));
							nonRegPenRemOthCAChLi.add(regModelOthCC);
							
							Collections.sort(nonRegPenRemOthCAChLi, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : nonRegPenRemOthCAChLi) {


							

								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
								XSSFCell headerCellNonRegPenOthCACHSub1 = rowHeadernros.createCell(0);
								XSSFCell headerCellNonRegPenOthCACHSub2 = rowHeadernros.createCell(1);
								XSSFCell headerCellNonRegPenOthCACHSub3 = rowHeadernros.createCell(2);
								XSSFCell headerCellNonRegPenOthCACHSub4 = rowHeadernros.createCell(3);
								XSSFCell headerCellNonRegPenOthCACHSub5 = rowHeadernros.createCell(4);
								XSSFCell headerCellNonRegPenOthCACHSub6 = rowHeadernros.createCell(5);
								XSSFCell headerCellNonRegPenOthCACHSub7 = rowHeadernros.createCell(6);
								XSSFCell headerCellNonRegPenOthCACHSub8 = rowHeadernros.createCell(7);

								headerCellNonRegPenOthCACHSub1.setCellValue(model.getRegChannelSubType());
								headerCellNonRegPenOthCACHSub1.setCellStyle(style31);

								headerCellNonRegPenOthCACHSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
								headerCellNonRegPenOthCACHSub2.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
								headerCellNonRegPenOthCACHSub3.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
								headerCellNonRegPenOthCACHSub4.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
								headerCellNonRegPenOthCACHSub5.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
								headerCellNonRegPenOthCACHSub6.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
								headerCellNonRegPenOthCACHSub7.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthCACHSub8.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
								headerCellNonRegPenOthCACHSub8.setCellStyle(styleRighAlign);
							}

						}


//=========================================================================================================================================
						
						// Non Regulatory - Pending Remark's Other channel Count (DGSL)

						int dnrprOthdl15 = 0, dnrprOthdl11 = 0, dnrprOthdl7 = 0, dnrprOthdl5 = 0, dnrprOthdl2 = 0, dnrprOthdl = 0;
						String nonRegPenRemOthDGCl = "DGSL";
						if (NonRegPenRemOthDGCLCount.size() > 0) {

							++prorow;
							for (int indx = 0; indx < NonRegPenRemOthDGCLCount.size(); indx++) {
								XSSFRow rowHeaderpd = sheet1.createRow(prorow);
								XSSFCell headerCellNonRegPenDGCL = rowHeaderpd.createCell(0);
								XSSFCell headerCellNonRegPenDGCL1 = rowHeaderpd.createCell(1);
								XSSFCell headerCellNonRegPenDGCL2 = rowHeaderpd.createCell(2);
								XSSFCell headerCellNonRegPenDGCL3 = rowHeaderpd.createCell(3);
								XSSFCell headerCellNonRegPenDGCL4 = rowHeaderpd.createCell(4);
								XSSFCell headerCellNonRegPenDGCL5 = rowHeaderpd.createCell(5);
								XSSFCell headerCellNonRegPenDGCL6 = rowHeaderpd.createCell(6);
								XSSFCell headerCellNonRegPenDGCL7 = rowHeaderpd.createCell(7);

//				   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
//				   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

								if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dnrprOthdl15 += NonRegPenRemOthDGCLCount.get(indx).getCount();
								} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dnrprOthdl11 += NonRegPenRemOthDGCLCount.get(indx).getCount();
								} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
									dnrprOthdl7 += NonRegPenRemOthDGCLCount.get(indx).getCount();
								} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dnrprOthdl5 += NonRegPenRemOthDGCLCount.get(indx).getCount();
								} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dnrprOthdl2 += NonRegPenRemOthDGCLCount.get(indx).getCount();
								} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dnrprOthdl += NonRegPenRemOthDGCLCount.get(indx).getCount();
								}

								headerCellNonRegPenDGCL.setCellValue(nonRegPenRemOthDGCl);
								headerCellNonRegPenDGCL.setCellStyle(style32);

								headerCellNonRegPenDGCL1.setCellValue(dnrprOthdl15 == 0 ? "" : formatter.format(dnrprOthdl15));
								headerCellNonRegPenDGCL1.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL2.setCellValue(dnrprOthdl11 == 0 ? "" : formatter.format(dnrprOthdl11));
								headerCellNonRegPenDGCL2.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL3.setCellValue(dnrprOthdl7 == 0 ? "" : formatter.format(dnrprOthdl7));
								headerCellNonRegPenDGCL3.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL4.setCellValue(dnrprOthdl5 == 0 ? "" : formatter.format(dnrprOthdl5));
								headerCellNonRegPenDGCL4.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL5.setCellValue(dnrprOthdl2 == 0 ? "" : formatter.format(dnrprOthdl2));
								headerCellNonRegPenDGCL5.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL6.setCellValue(dnrprOthdl == 0 ? "" : formatter.format(dnrprOthdl));
								headerCellNonRegPenDGCL6.setCellStyle(styleRighAlignICOTH);

								headerCellNonRegPenDGCL7.setCellValue(formatter.format(
										dnrprOthdl15 + dnrprOthdl11 + dnrprOthdl7 + dnrprOthdl5 + dnrprOthdl2 + dnrprOthdl));
								headerCellNonRegPenDGCL7.setCellStyle(styleRighAlignICOTH);
							}

							// Non Regulatory - Pending Reason Other Channel(DGCL) Subtype

							int dNRegpenOthDGCLs15 = 0, dNRegpenOthDGCLs11 = 0, dNRegpenOthDGCLs7 = 0, dNRegpenOthDGCLs5 = 0,
									dNRegpenOthDGCLs2 = 0, dNRegpenOthDGCLs = 0;
							String nonRegPenRemOthDGCL = "";
							
							List<FinOppsModel> nonRegPenReasOthDGCLli=new ArrayList<>();

							for (int indx = 0; indx < nonRegPenReasOthDGCLList.size(); indx++) {

								if (!nonRegPenRemOthDGCL.equalsIgnoreCase(nonRegPenReasOthDGCLList.get(indx).getStandardRemark())) {
									if ((nonRegPenRemOthDGCL != null && !nonRegPenRemOthDGCL.equals(""))) {
										
										FinOppsModel nonRegModelOthDG = new FinOppsModel(nonRegPenRemOthDGCL,
												String.valueOf(dNRegpenOthDGCLs15),
												String.valueOf(dNRegpenOthDGCLs11),
												String.valueOf(dNRegpenOthDGCLs7), 
												String.valueOf(dNRegpenOthDGCLs5),
												String.valueOf(dNRegpenOthDGCLs2),
												String.valueOf(dNRegpenOthDGCLs), 
												String.valueOf(dNRegpenOthDGCLs15
														+ dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7 + dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
										nonRegPenReasOthDGCLli.add(nonRegModelOthDG);

														}

									nonRegPenRemOthDGCL = nonRegPenReasOthDGCLList.get(indx).getStandardRemark();

									dNRegpenOthDGCLs15 = 0;
									dNRegpenOthDGCLs11 = 0;
									dNRegpenOthDGCLs7 = 0;
									dNRegpenOthDGCLs5 = 0;
									dNRegpenOthDGCLs2 = 0;
									dNRegpenOthDGCLs = 0;

								}

//				   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////				   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

								if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dNRegpenOthDGCLs15 += nonRegPenReasOthDGCLList.get(indx).getCount();
								} else if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dNRegpenOthDGCLs11 += nonRegPenReasOthDGCLList.get(indx).getCount();
								} else if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dNRegpenOthDGCLs7 += nonRegPenReasOthDGCLList.get(indx).getCount();
								} else if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dNRegpenOthDGCLs5 += nonRegPenReasOthDGCLList.get(indx).getCount();
								} else if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dNRegpenOthDGCLs2 += nonRegPenReasOthDGCLList.get(indx).getCount();
								} else if (nonRegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dNRegpenOthDGCLs += nonRegPenReasOthDGCLList.get(indx).getCount();
								}
							}

							
							
							FinOppsModel nonRegModelOthDG = new FinOppsModel(nonRegPenRemOthDGCL,
									String.valueOf(dNRegpenOthDGCLs15),
									String.valueOf(dNRegpenOthDGCLs11),
									String.valueOf(dNRegpenOthDGCLs7), 
									String.valueOf(dNRegpenOthDGCLs5),
									String.valueOf(dNRegpenOthDGCLs2),
									String.valueOf(dNRegpenOthDGCLs), 
									String.valueOf(dNRegpenOthDGCLs15
											+ dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7 + dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
							nonRegPenReasOthDGCLli.add(nonRegModelOthDG);

							Collections.sort(nonRegPenReasOthDGCLli, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : nonRegPenReasOthDGCLli) {

							

								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
								XSSFCell headerCellNonRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
								XSSFCell headerCellNonRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
								XSSFCell headerCellNonRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
								XSSFCell headerCellNonRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
								XSSFCell headerCellNonRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
								XSSFCell headerCellNonRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
								XSSFCell headerCellNonRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
								XSSFCell headerCellNonRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

								headerCellNonRegPenOthDGCLSub1.setCellValue(model.getRegChannelSubType());
								headerCellNonRegPenOthDGCLSub1.setCellStyle(style31);

								headerCellNonRegPenOthDGCLSub2.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
								headerCellNonRegPenOthDGCLSub2.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub3.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
								headerCellNonRegPenOthDGCLSub3.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
								headerCellNonRegPenOthDGCLSub4.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub5.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
								headerCellNonRegPenOthDGCLSub5.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
								headerCellNonRegPenOthDGCLSub6.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub7.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
								headerCellNonRegPenOthDGCLSub7.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthDGCLSub8.setCellValue(formatter.format(dNRegpenOthDGCLs15 + dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7
										+ dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs));
								headerCellNonRegPenOthDGCLSub8.setCellStyle(styleRighAlign);

							}
						}
				//=================================================================================================		
						
						// Non Regulatory - Pending Remark's Other Channel (IPRU)

						int dnrprOthip15 = 0, dnrprOthip11 = 0, dnrprOthip7 = 0, dnrprOthip5 = 0, dnrprOthip2 = 0, dnrprOthip = 0;
						String nonregPenRemOthip = "IPRU";
						if (NonRegPenRemOthIPRUCount.size() > 0) {

							++prorow;
							XSSFRow rowHeaderpd = sheet1.createRow(prorow);

							for (int indx = 0; indx < NonRegPenRemOthIPRUCount.size(); indx++) {
								XSSFCell headerCellRegPenOthip = rowHeaderpd.createCell(0);
								XSSFCell headerCellRegPenOthip1 = rowHeaderpd.createCell(1);
								XSSFCell headerCellRegPenOthip2 = rowHeaderpd.createCell(2);
								XSSFCell headerCellRegPenOthip3 = rowHeaderpd.createCell(3);
								XSSFCell headerCellRegPenOthip4 = rowHeaderpd.createCell(4);
								XSSFCell headerCellRegPenOthip5 = rowHeaderpd.createCell(5);
								XSSFCell headerCellRegPenOthip6 = rowHeaderpd.createCell(6);
								XSSFCell headerCellRegPenOthip7 = rowHeaderpd.createCell(7);

//							 //System.out.println("Ageing value: 7 7 " + NonRegPenRemOthIPRUCount.get(indx).getCount());
//							 //System.out.println("Ageing value: 88 " + NonRegPenRemOthIPRUCount.get(indx).getAgeing());

								if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dnrprOthip15 += NonRegPenRemOthIPRUCount.get(indx).getCount();
								} else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dnrprOthip11 += NonRegPenRemOthIPRUCount.get(indx).getCount();
								}

								else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dnrprOthip5 += NonRegPenRemOthIPRUCount.get(indx).getCount();
								}

								else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dnrprOthip7 += NonRegPenRemOthIPRUCount.get(indx).getCount();
								}

								else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dnrprOthip2 += NonRegPenRemOthIPRUCount.get(indx).getCount();
								} else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dnrprOthip += NonRegPenRemOthIPRUCount.get(indx).getCount();
								}

								headerCellRegPenOthip.setCellValue(nonregPenRemOthip);
								headerCellRegPenOthip.setCellStyle(style32);

								headerCellRegPenOthip1.setCellValue(dnrprOthip15 == 0 ? "" : formatter.format(dnrprOthip15));
								headerCellRegPenOthip1.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip2.setCellValue(dnrprOthip11 == 0 ? "" : formatter.format(dnrprOthip11));
								headerCellRegPenOthip2.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip4.setCellValue(dnrprOthip5 == 0 ? "" : formatter.format(dnrprOthip5));
								headerCellRegPenOthip4.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip3.setCellValue(dnrprOthip7 == 0 ? "" : formatter.format(dnrprOthip7));
								headerCellRegPenOthip3.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip5.setCellValue(dnrprOthip2 == 0 ? "" : formatter.format(dnrprOthip2));
								headerCellRegPenOthip5.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip6.setCellValue(dnrprOthip == 0 ? "" :formatter.format(dnrprOthip));
								headerCellRegPenOthip6.setCellStyle(styleRighAlignICOTH);

								headerCellRegPenOthip7.setCellValue(formatter.format(
										dnrprOthip15 + dnrprOthip11 + dnrprOthip7 + dnrprOthip5 + dnrprOthip2 + dnrprOthip));
								headerCellRegPenOthip7.setCellStyle(styleRighAlignICOTH);

							}

							// Non Regulatory - Pending Remark's other (IPRU) Subtype

							int dNRegpenOthips15 = 0, dNRegpenOthips11 = 0, dNRegpenOthips7 = 0, dNRegpenOthips5 = 0,
									dNRegpenOthips2 = 0, dNRegpenOthips = 0;
							String remarkNonRegPenOthipSub = "";
							
							List<FinOppsModel> nonRegPenReasOthipruLi=new ArrayList<>();

							for (int indx = 0; indx < nonRegPenReasonOthipruList.size(); indx++) {

								if (!remarkNonRegPenOthipSub.equalsIgnoreCase(nonRegPenReasonOthipruList.get(indx).getStandardRemark())) {
									if ((remarkNonRegPenOthipSub != null && !remarkNonRegPenOthipSub.equals(""))) {
										
										
										
										
										FinOppsModel nonRegModelOthIP = new FinOppsModel(remarkNonRegPenOthipSub,
												String.valueOf(dNRegpenOthips15),
												String.valueOf(dNRegpenOthips11),
												String.valueOf(dNRegpenOthips7), 
												String.valueOf(dNRegpenOthips5),
												String.valueOf(dNRegpenOthips2),
												String.valueOf(dNRegpenOthips), 
												String.valueOf(dNRegpenOthips15
														+ dNRegpenOthips11 + dNRegpenOthips7 + dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips));
										nonRegPenReasOthipruLi.add(nonRegModelOthIP);

															}

									remarkNonRegPenOthipSub = nonRegPenReasonOthipruList.get(indx).getStandardRemark();

									dNRegpenOthips15 = 0;
									dNRegpenOthips11 = 0;
									dNRegpenOthips7 = 0;
									dNRegpenOthips5 = 0;
									dNRegpenOthips2 = 0;
									dNRegpenOthips = 0;

								}

//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//				   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

								if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dNRegpenOthips15 += nonRegPenReasonOthipruList.get(indx).getCount();
								} else if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dNRegpenOthips11 += nonRegPenReasonOthipruList.get(indx).getCount();
								} else if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dNRegpenOthips7 += nonRegPenReasonOthipruList.get(indx).getCount();
								} else if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dNRegpenOthips5 += nonRegPenReasonOthipruList.get(indx).getCount();
								} else if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dNRegpenOthips2 += nonRegPenReasonOthipruList.get(indx).getCount();
								} else if (nonRegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dNRegpenOthips += nonRegPenReasonOthipruList.get(indx).getCount();
								}
							}
							
							
							FinOppsModel nonRegModelOthIP = new FinOppsModel(remarkNonRegPenOthipSub,
									String.valueOf(dNRegpenOthips15),
									String.valueOf(dNRegpenOthips11),
									String.valueOf(dNRegpenOthips7), 
									String.valueOf(dNRegpenOthips5),
									String.valueOf(dNRegpenOthips2),
									String.valueOf(dNRegpenOthips), 
									String.valueOf(dNRegpenOthips15
											+ dNRegpenOthips11 + dNRegpenOthips7 + dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips));
							nonRegPenReasOthipruLi.add(nonRegModelOthIP);

							Collections.sort(nonRegPenReasOthipruLi, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : nonRegPenReasOthipruLi) {

								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
								XSSFCell headerCellNonRegPenOthip = rowHeadernros.createCell(0);
								XSSFCell headerCellNonRegPenOthip1 = rowHeadernros.createCell(1);
								XSSFCell headerCellNonRegPenOthip2 = rowHeadernros.createCell(2);
								XSSFCell headerCellNonRegPenOthip3 = rowHeadernros.createCell(3);
								XSSFCell headerCellNonRegPenOthip4 = rowHeadernros.createCell(4);
								XSSFCell headerCellNonRegPenOthip5 = rowHeadernros.createCell(5);
								XSSFCell headerCellNonRegPenOthip6 = rowHeadernros.createCell(6);
								XSSFCell headerCellNonRegPenOthip7 = rowHeadernros.createCell(7);

								headerCellNonRegPenOthip.setCellValue(model.getRegChannelSubType());
								headerCellNonRegPenOthip.setCellStyle(style31);

								headerCellNonRegPenOthip1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));

								headerCellNonRegPenOthip1.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
								headerCellNonRegPenOthip2.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
								headerCellNonRegPenOthip3.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
								headerCellNonRegPenOthip4.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
								headerCellNonRegPenOthip5.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
								headerCellNonRegPenOthip6.setCellStyle(styleRighAlign);

								headerCellNonRegPenOthip7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
								headerCellNonRegPenOthip7.setCellStyle(styleRighAlign);

							}
						}
//=============================================================================================================================================
						
						// Non Regulatory - Pending Reason other Channel (DATAMATICS)

						int dnrprOthDa15 = 0, dnrprOthDa11 = 0, dnrprOthDa7 = 0, dnrprOthDa5 = 0, dnrprOthDa2 = 0, dnrprOthDa = 0;
						String nonRegPenRemICDa = "DATAMATICS";

						if (NonRegPenRemOthDaCount.size() > 0) {

							++prorow;
							XSSFRow rowHeaderpd9 = sheet1.createRow(prorow);

							for (int indx = 0; indx < NonRegPenRemOthDaCount.size(); indx++) {
								XSSFCell headerCellNRegPenICda = rowHeaderpd9.createCell(0);
								XSSFCell headerCellNRegPenICda1 = rowHeaderpd9.createCell(1);
								XSSFCell headerCellNRegPenICda2 = rowHeaderpd9.createCell(2);
								XSSFCell headerCellNRegPenICda3 = rowHeaderpd9.createCell(3);
								XSSFCell headerCellNRegPenICda4 = rowHeaderpd9.createCell(4);
								XSSFCell headerCellNRegPenICda5 = rowHeaderpd9.createCell(5);
								XSSFCell headerCellNRegPenICda6 = rowHeaderpd9.createCell(6);
								XSSFCell headerCellNRegPenICda7 = rowHeaderpd9.createCell(7);

//														 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getCount());
//														 //System.out.println("Ageing value: " + RegPenRemIcDaCount.get(indx).getAgeing());

								if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dnrprOthDa15 += NonRegPenRemOthDaCount.get(indx).getCount();
								} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dnrprOthDa11 += NonRegPenRemOthDaCount.get(indx).getCount();
								} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {

									dnrprOthDa7 += NonRegPenRemOthDaCount.get(indx).getCount();
								} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dnrprOthDa5 += NonRegPenRemOthDaCount.get(indx).getCount();
								} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dnrprOthDa2 += NonRegPenRemOthDaCount.get(indx).getCount();
								} else if (NonRegPenRemOthDaCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dnrprOthDa += NonRegPenRemOthDaCount.get(indx).getCount();
								}

								headerCellNRegPenICda.setCellValue(nonRegPenRemICDa);
								headerCellNRegPenICda.setCellStyle(style32);

								headerCellNRegPenICda1.setCellValue(dnrprOthDa15 == 0 ? "" :formatter.format(dnrprOthDa15));
								headerCellNRegPenICda1.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda2.setCellValue(dnrprOthDa11 == 0 ? "" : formatter.format(dnrprOthDa11));
								headerCellNRegPenICda2.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda3.setCellValue(dnrprOthDa7 == 0 ? "" : formatter.format(dnrprOthDa7));
								headerCellNRegPenICda3.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda4.setCellValue(dnrprOthDa5 == 0 ? "" : formatter.format(dnrprOthDa5));
								headerCellNRegPenICda4.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda5.setCellValue(dnrprOthDa2 == 0 ? "" : formatter.format(dnrprOthDa2));
								headerCellNRegPenICda5.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda6.setCellValue(dnrprOthDa == 0 ? "" :  formatter.format(dnrprICDa));
								headerCellNRegPenICda6.setCellStyle(styleRighAlignICOTH);

								headerCellNRegPenICda7
										.setCellValue(formatter.format(dnrprOthDa15 + dnrprOthDa11 + dnrprOthDa7 + dnrprOthDa5 + dnrprOthDa2 + dnrprOthDa));
								headerCellNRegPenICda7.setCellStyle(styleRighAlignICOTH);

							}

							// Regulatory - Pending Reason (Datamatics) Subtype  Other channel


							int dNRegpenOthdas15 = 0, dNRegpenOthdas11 = 0, dNRegpenOthdas7 = 0, dNRegpenOthdas5 = 0, dNRegpenOthdas2 = 0,
									dNRegpenOthdas = 0;
							String nonRegPenOthdaSub = "";
							
							List<FinOppsModel> nonRegPenResOthDaLi = new ArrayList<>();

							for (int indx = 0; indx < NonRegPenResOthDaList.size(); indx++) {

								if (!nonRegPenOthdaSub.equalsIgnoreCase(NonRegPenResOthDaList.get(indx).getStandardRemark())) {
									if ((nonRegPenOthdaSub != null && !nonRegPenOthdaSub.equals(""))) {
										
										
										FinOppsModel regModelPenda = new FinOppsModel(nonRegPenOthdaSub, 
												String.valueOf(dNRegpenOthdas15),
												String.valueOf(dNRegpenOthdas11), 
												String.valueOf(dNRegpenOthdas7), 
												String.valueOf(dNRegpenOthdas5),
												String.valueOf(dNRegpenOthdas2),
												String.valueOf(dNRegpenOthdas),
												String.valueOf(dNRegpenOthdas15
														+ dNRegpenOthdas11 + dNRegpenOthdas7 + dNRegpenOthdas5 + dNRegpenOthdas2 + dNRegpenOthdas));
										nonRegPenResOthDaLi.add(regModelPenda);

									}
										
									nonRegPenOthdaSub = NonRegPenResOthDaList.get(indx).getStandardRemark();

									dNRegpenOthdas15 = 0;
									dNRegpenOthdas11 = 0;
									dNRegpenOthdas7 = 0;
									dNRegpenOthdas5 = 0;
									dNRegpenOthdas2 = 0;
									dNRegpenOthdas = 0;

								}

//								   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//								   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

								if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
									dNRegpenOthdas15 += NonRegPenResOthDaList.get(indx).getCount();
								} else if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
									dNRegpenOthdas11 += NonRegPenResOthDaList.get(indx).getCount();
								} else if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
									dNRegpenOthdas7 += NonRegPenResOthDaList.get(indx).getCount();
								} else if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
									dNRegpenOthdas5 += NonRegPenResOthDaList.get(indx).getCount();
								} else if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
									dNRegpenOthdas2 += NonRegPenResOthDaList.get(indx).getCount();
								} else if (NonRegPenResOthDaList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
									dNRegpenOthdas += NonRegPenResOthDaList.get(indx).getCount();
								}
							}
							
							FinOppsModel regModelPenda = new FinOppsModel(nonRegPenOthdaSub, 
									String.valueOf(dNRegpenOthdas15),
									String.valueOf(dNRegpenOthdas11), 
									String.valueOf(dNRegpenOthdas7), 
									String.valueOf(dNRegpenOthdas5),
									String.valueOf(dNRegpenOthdas2),
									String.valueOf(dNRegpenOthdas),
									String.valueOf(dNRegpenOthdas15
											+ dNRegpenOthdas11 + dNRegpenOthdas7 + dNRegpenOthdas5 + dNRegpenOthdas2 + dNRegpenOthdas));
							nonRegPenResOthDaLi.add(regModelPenda);

							
							Collections.sort(nonRegPenResOthDaLi, new Comparator<FinOppsModel>() {
								@Override
								public int compare(FinOppsModel a1, FinOppsModel a2) {
									return Integer.parseInt(a2.getgTotal()) - Integer.parseInt(a1.getgTotal());
								}
							});

							for (FinOppsModel model : nonRegPenResOthDaLi) {



								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
								XSSFCell headerCellNRegPenOthda = rowHeadernros.createCell(0);
								XSSFCell headerCellNRegPenOthda1 = rowHeadernros.createCell(1);
								XSSFCell headerCellNRegPenOthda2 = rowHeadernros.createCell(2);
								XSSFCell headerCellNRegPenOthda3 = rowHeadernros.createCell(3);
								XSSFCell headerCellNRegPenOthda4 = rowHeadernros.createCell(4);
								XSSFCell headerCellNRegPenOthda5 = rowHeadernros.createCell(5);
								XSSFCell headerCellNRegPenOthda6 = rowHeadernros.createCell(6);
								XSSFCell headerCellNRegPenOthda7 = rowHeadernros.createCell(7);

								headerCellNRegPenOthda.setCellValue(model.getRegChannelSubType());
								headerCellNRegPenOthda.setCellStyle(style31);

								headerCellNRegPenOthda1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
								headerCellNRegPenOthda1.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda2.setCellValue(model.getD11_15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));	
								headerCellNRegPenOthda2.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
								headerCellNRegPenOthda3.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda4.setCellValue(model.getD5_6().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD5_6())));
								headerCellNRegPenOthda4.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
								headerCellNRegPenOthda5.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda6.setCellValue(model.getD0_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD0_1())));
								headerCellNRegPenOthda6.setCellStyle(styleRighAlign);

								headerCellNRegPenOthda7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
								headerCellNRegPenOthda7.setCellStyle(styleRighAlign);

							}
						}
//==============================================================================================================================================================================================
						// Grand Total


			        
						XSSFRow grandTotalNonRegPenRow = sheet1.createRow(++prorow);
						XSSFCell grandTotalNonRegPenCell1 = grandTotalNonRegPenRow.createCell(0);
						XSSFCell grandTotalNonRegPenCell2 = grandTotalNonRegPenRow.createCell(1);
						XSSFCell grandTotalNonRegPenCell3 = grandTotalNonRegPenRow.createCell(2);
						XSSFCell grandTotalNonRegPenCell4 = grandTotalNonRegPenRow.createCell(3);
						XSSFCell grandTotalNonRegPenCell5 = grandTotalNonRegPenRow.createCell(4);
						XSSFCell grandTotalNonRegPenCell6 = grandTotalNonRegPenRow.createCell(5);
						XSSFCell grandTotalNonRegPenCell7 = grandTotalNonRegPenRow.createCell(6);
						XSSFCell grandTotalNonRegPenCell8 = grandTotalNonRegPenRow.createCell(7);

						grandTotalNonRegPenCell1.setCellValue("Grand Total");
						grandTotalNonRegPenCell1.setCellStyle(style30);

						grandTotalNonRegPenCell2.setCellValue(formatter.format(dnrpric15 + dnrpoc15));
						grandTotalNonRegPenCell2.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell3.setCellValue(formatter.format(dnrpric11 + dnrpoc11));
						grandTotalNonRegPenCell3.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell4.setCellValue(formatter.format(dnrpricp7 + dnrpoc7));
						grandTotalNonRegPenCell4.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell5.setCellValue(formatter.format(dnrpricp5 + dnrpoc5));
						grandTotalNonRegPenCell5.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell6.setCellValue(formatter.format(dnrpric2 + dnrpoc2));
						grandTotalNonRegPenCell6.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell7.setCellValue(formatter.format(dnrpric + dnrpoc1));
						grandTotalNonRegPenCell7.setCellStyle(styleRighAligngt);

						grandTotalNonRegPenCell8.setCellValue(formatter.format((dnrpric15 + dnrpric11 + dnrpricp7 + dnrpricp5 + dnrpric2 + dnrpric)
								+ (dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1)));
						grandTotalNonRegPenCell8.setCellStyle(styleRighAligngt);


    }

    
    private void nineHoldTable(XSSFWorkbook  workbook,XSSFSheet sheet1){
    	
		String dateStr=sdf.format(new Date());

		 
	 
	 List<FinopsPayoutMisModel> holdIcCount=finopsMISRepoImpl.holdIcCount();
	    
	 List<FinopsPayoutMisModel> holdIcList=finopsMISRepoImpl.holdIcList();
	 
	 List<FinopsPayoutMisModel> holdOthCount=finopsMISRepoImpl.holdOthCount();
	    
	 List<FinopsPayoutMisModel> holdOthList=finopsMISRepoImpl.holdOthList();
	 
	 ++prorow;
	 
	 XSSFRow rowHeader09 = sheet1.createRow(++prorow);
	XSSFCell headerCell023 = rowHeader09.createCell(0);

	XSSFRow rowHeader10 = sheet1.createRow(++prorow);
	XSSFCell headerCell024 = rowHeader10.createCell(0);
	XSSFCell headerCell026 = rowHeader10.createCell(1);
	XSSFCell headerCell027 = rowHeader10.createCell(2);				
	XSSFCell headerCell028 = rowHeader10.createCell(3);
	XSSFCell headerCell029 = rowHeader10.createCell(4);
	XSSFCell headerCell030 = rowHeader10.createCell(5);
	XSSFCell headerCell031 = rowHeader10.createCell(6);
	XSSFCell headerCell032 = rowHeader10.createCell(7);

	XSSFFont font30 = workbook.createFont();
	font30.setFontName("Mulish SemiBold");
	font30.setFontHeightInPoints((short) 11);
	font30.setBold(false);

	XSSFFont font31 = workbook.createFont();
	font31.setFontName("Mulish SemiBold");
	font31.setColor(IndexedColors.WHITE.getIndex());
	font31.setBold(false);
	font31.setFontHeightInPoints((short) 11);

	XSSFFont font32 = workbook.createFont();
	font32.setFontName("Mulish SemiBold");
	font32.setColor(IndexedColors.BLACK.getIndex());
	font32.setBold(false);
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
	
	XSSFCellStyle styleRighAlign = workbook.createCellStyle();
	styleRighAlign.setFont(font30);
	styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
	styleRighAlign.setDataFormat(fmt6.getFormat("@"));
	styleRighAlign.setBorderTop(BorderStyle.THIN);
	styleRighAlign.setBorderBottom(BorderStyle.THIN);
	styleRighAlign.setBorderRight(BorderStyle.THIN);
	styleRighAlign.setBorderLeft(BorderStyle.THIN);
	
	XSSFCellStyle styleRighAlignICOTH = workbook.createCellStyle();
	styleRighAlignICOTH.setFont(font32);
	styleRighAlignICOTH.setDataFormat(fmt6.getFormat("@"));
	styleRighAlignICOTH.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
	styleRighAlignICOTH.setFillPattern(CellStyle.SOLID_FOREGROUND);
	styleRighAlignICOTH.setAlignment(HorizontalAlignment.RIGHT);
	styleRighAlignICOTH.setBorderTop(BorderStyle.THIN);
	styleRighAlignICOTH.setBorderBottom(BorderStyle.THIN);
	styleRighAlignICOTH.setBorderRight(BorderStyle.THIN);
	styleRighAlignICOTH.setBorderLeft(BorderStyle.THIN);
	
	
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


	headerCell023.setCellValue("TAT Wise Open Calls Hold Bifurcation as of "+dateStr);
	headerCell023.setCellStyle(style30);

	headerCell024.setCellValue("Hold Reason");
	headerCell024.setCellStyle(style30);

	

	headerCell026.setCellValue("> 15 Days");
	headerCell026.setCellStyle(style30);

	headerCell027.setCellValue("11-15 Days");
	headerCell027.setCellStyle(style30);

	headerCell028.setCellValue("8-10 Days");
	headerCell028.setCellStyle(style30);

	headerCell029.setCellValue("5-7 Days");
	headerCell029.setCellStyle(style30);

	headerCell030.setCellValue("2-4 Days");
	headerCell030.setCellStyle(style30);

	headerCell031.setCellValue("0-1 Days");
	headerCell031.setCellStyle(style30);

	headerCell032.setCellValue("Grand Total");
	headerCell032.setCellStyle(style30);

	
	int dhic15 = 0, dhic11 = 0, dhicp7 = 0, dhicp5 = 0, dhic2 = 0, dhic = 0;
	String remarkrpic1 = "ICICI Channel";

	++prorow;
	
	

	for (int indx = 0; indx < holdIcCount.size(); indx++) {
		XSSFRow rowHeaderpd = sheet1.createRow(prorow);
		XSSFCell headerCellhold1 = rowHeaderpd.createCell(0);
		XSSFCell headerCellhold2 = rowHeaderpd.createCell(1);
		XSSFCell headerCellhold3 = rowHeaderpd.createCell(2);
		XSSFCell headerCellhold4 = rowHeaderpd.createCell(3);
		XSSFCell headerCellhold5 = rowHeaderpd.createCell(4);
		XSSFCell headerCellhold6 = rowHeaderpd.createCell(5);
		XSSFCell headerCellhold7 = rowHeaderpd.createCell(6);
		XSSFCell headerCellhold8 = rowHeaderpd.createCell(7);

//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

		if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			dhic15 += holdIcCount.get(indx).getCount();
		} else if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			dhic11 += holdIcCount.get(indx).getCount();
		} else if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
			dhicp7 += holdIcCount.get(indx).getCount();
		} else if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
			dhicp5 += holdIcCount.get(indx).getCount();
		} else if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
			dhic2 += holdIcCount.get(indx).getCount();
		} else if (holdIcCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
			dhic += holdIcCount.get(indx).getCount();
		}

		headerCellhold1.setCellValue(remarkrpic1);
		headerCellhold1.setCellStyle(style32);

		

		headerCellhold2.setCellValue(dhic15 == 0 ? "" :formatter.format(dhic15));
		headerCellhold2.setCellStyle(styleRighAlignICOTH);

		headerCellhold3.setCellValue(dhic11 == 0 ? "" : formatter.format(dhic11));
		headerCellhold3.setCellStyle(styleRighAlignICOTH);

		headerCellhold4.setCellValue(dhicp7 == 0 ? "" : formatter.format(dhicp7));
		headerCellhold4.setCellStyle(styleRighAlignICOTH);

		headerCellhold5.setCellValue(dhicp5 == 0 ? "" :  formatter.format(dhicp5));
		headerCellhold5.setCellStyle(styleRighAlignICOTH);

		headerCellhold6.setCellValue(dhic2 == 0 ? "" :formatter.format(dhic2));
		headerCellhold6.setCellStyle(styleRighAlignICOTH);

		headerCellhold7.setCellValue(dhic == 0 ? "" : formatter.format(dhic));
		headerCellhold7.setCellStyle(styleRighAlignICOTH);

		headerCellhold8.setCellValue(formatter.format(dhic15 + dhic11 + dhicp7 + dhicp5 + dhic2 + dhic));
		headerCellhold8.setCellStyle(styleRighAlignICOTH);
	}

	// hold ic list 
	
	int dhil15 = 0, dhil11 = 0, dhil7 = 0, dhil5 = 0, dhil2 = 0, dhil = 0;
	String remark1 = "";

	
	List<FinOppsModel> holdIcLi = new ArrayList<>();
	


	for (int indx = 0; indx < holdIcList.size(); indx++) {

		if (holdIcList.get(indx) != null && !remark1.equalsIgnoreCase(holdIcList.get(indx).getHold())) {
			if((remark1!=null && !remark1.equals("") )) {
				

       	FinOppsModel holdModel = new FinOppsModel(remark1,
       			String.valueOf(dhil15), 
       			String.valueOf(dhil11), 
       			String.valueOf(dhil7), 
       			String.valueOf(dhil5), 
       			String.valueOf(dhil2),
       			String.valueOf(dhil),
       			String.valueOf(dhil15 + dhil11 + dhil7 + dhil5 + dhil2 + dhil));
       	holdIcLi.add(holdModel);
       		
			}
//			System.out.println(" Hold remark " + holdIcList.get(indx).getHold());

			remark1 = holdIcList.get(indx).getHold();
			dhil15 = 0;
			dhil11 = 0;
			dhil7 = 0;
			dhil5 = 0;
			dhil2 = 0;
			dhil = 0;

		}
		
		if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			dhil15 += holdIcList.get(indx).getCount();
		} else if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			dhil11 += holdIcList.get(indx).getCount();
		} else if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
			dhil7 += holdIcList.get(indx).getCount();
		} else if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
			dhil5 += holdIcList.get(indx).getCount();
		} else if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
			dhil2 += holdIcList.get(indx).getCount();
		} else if (holdIcList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
			dhil += holdIcList.get(indx).getCount();
		}
	
}

	
	FinOppsModel holdModel = new FinOppsModel(remark1,
			String.valueOf(dhil15), 
			String.valueOf(dhil11), 
			String.valueOf(dhil7), 
			String.valueOf(dhil5), 
			String.valueOf(dhil2),
			String.valueOf(dhil),
			String.valueOf(dhil15 + dhil11 + dhil7 + dhil5 + dhil2 + dhil));
	holdIcLi.add(holdModel);
	
	Collections.sort(holdIcLi, new Comparator<FinOppsModel>() {
	    @Override
	    public int compare(FinOppsModel a1, FinOppsModel a2) {
	        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
	    }
	});
	
	
	
	
	
	for(FinOppsModel model : holdIcLi) {
		
		XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
		XSSFCell headerCellpro = rowHeaderpv.createCell(0);
		XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
		XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
		XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
		XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
		XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
		XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
		XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);

		headerCellpro.setCellValue(model.getRegChannelSubType());
		headerCellpro.setCellStyle(style31);


		headerCellpro1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
		headerCellpro1.setCellStyle(styleRighAlign);

		headerCellpro2.setCellValue(model.getD11_15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
		headerCellpro2.setCellStyle(styleRighAlign);

		headerCellpro3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
		headerCellpro3.setCellStyle(styleRighAlign);

		headerCellpro4.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
		headerCellpro4.setCellStyle(styleRighAlign);

		headerCellpro5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
		headerCellpro5.setCellStyle(styleRighAlign);

		headerCellpro6.setCellValue(model.getD0_1().equals("0") ? "": formatter.format(Integer.parseInt(model.getD0_1())));
		headerCellpro6.setCellStyle(styleRighAlign);

		headerCellpro7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
		headerCellpro7.setCellStyle(styleRighAlign);

	}
	
	

	int dhoth15 = 0, dhoth11 = 0, dhoth7 = 0, dhoth5 = 0, dhoth2 = 0, dhoth = 0;
	String remarkhold = "Other Channel";

	++prorow;
	
	

	for (int indx = 0; indx < holdOthCount.size(); indx++) {
		XSSFRow rowHeaderpd = sheet1.createRow(prorow);
		XSSFCell headerCellhold1 = rowHeaderpd.createCell(0);
		XSSFCell headerCellhold2 = rowHeaderpd.createCell(1);
		XSSFCell headerCellhold3 = rowHeaderpd.createCell(2);
		XSSFCell headerCellhold4 = rowHeaderpd.createCell(3);
		XSSFCell headerCellhold5 = rowHeaderpd.createCell(4);
		XSSFCell headerCellhold6 = rowHeaderpd.createCell(5);
		XSSFCell headerCellhold7 = rowHeaderpd.createCell(6);
		XSSFCell headerCellhold8 = rowHeaderpd.createCell(7);

//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

		if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			dhoth15 += holdOthCount.get(indx).getCount();
		} else if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			dhoth11 += holdOthCount.get(indx).getCount();
		} else if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) { 
			dhoth7 += holdOthCount.get(indx).getCount();
		} else if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
			dhoth5 += holdOthCount.get(indx).getCount();
		} else if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
			dhoth2 += holdOthCount.get(indx).getCount();
		} else if (holdOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
			dhoth += holdOthCount.get(indx).getCount();
		}

		headerCellhold1.setCellValue(remarkhold);
		headerCellhold1.setCellStyle(style32);

		

		headerCellhold2.setCellValue(dhoth15 == 0 ? "" :formatter.format(dhoth15));
		headerCellhold2.setCellStyle(styleRighAlignICOTH);

		headerCellhold3.setCellValue(dhoth11 == 0 ? "" : formatter.format(dhoth11));
		headerCellhold3.setCellStyle(styleRighAlignICOTH);

		headerCellhold4.setCellValue(dhoth7 == 0 ? "" : formatter.format(dhoth7));
		headerCellhold4.setCellStyle(styleRighAlignICOTH);

		headerCellhold5.setCellValue(dhoth5 == 0 ? "" :  formatter.format(dhoth5));
		headerCellhold5.setCellStyle(styleRighAlignICOTH);

		headerCellhold6.setCellValue(dhoth2 == 0 ? "" :formatter.format(dhoth2));
		headerCellhold6.setCellStyle(styleRighAlignICOTH);

		headerCellhold7.setCellValue(dhoth == 0 ? "" : formatter.format(dhoth));
		headerCellhold7.setCellStyle(styleRighAlignICOTH);

		headerCellhold8.setCellValue(formatter.format(dhoth15 + dhoth11 + dhoth7 + dhoth5 + dhoth2 + dhoth));
		headerCellhold8.setCellStyle(styleRighAlignICOTH);
	}

	// hold Other list 
	
	int dhothl15 = 0, dhothl11 = 0, dhothl7 = 0, dhothl5 = 0, dhothl2 = 0, dhothl = 0;
	String remark = "";

	
	List<FinOppsModel> holdOthLi = new ArrayList<>();
	


	for (int indx = 0; indx < holdOthList.size(); indx++) {

		if (holdOthList.get(indx) != null && !remark.equalsIgnoreCase(holdOthList.get(indx).getHold())) {
			

			if((remark!=null && !remark.equals("") )) {
				
//				System.out.println(" Hold after  " + holdIcList.get(indx).getHold());


       	FinOppsModel holdOthModel = new FinOppsModel(remark,
       			String.valueOf(dhothl15), 
       			String.valueOf(dhothl11), 
       			String.valueOf(dhothl7), 
       			String.valueOf(dhothl5), 
       			String.valueOf(dhothl2),
       			String.valueOf(dhothl),
       			String.valueOf(dhothl15 + dhothl11 + dhothl7 + dhothl5 + dhothl2 + dhothl));
       	holdOthLi.add(holdOthModel);
       		
			}
//			System.out.println(" Hold remark " + holdIcList.get(indx).getHold());

			remark = holdOthList.get(indx).getHold();
			dhothl15 = 0;
			dhothl11 = 0;
			dhothl7 = 0;
			dhothl5 = 0;
			dhothl2 = 0;
			dhothl = 0;

		}
		
		if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			dhothl15 += holdOthList.get(indx).getCount();
		} else if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			dhothl11 += holdOthList.get(indx).getCount();
		} else if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
			dhothl7 += holdOthList.get(indx).getCount();
		} else if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
			dhothl5 += holdOthList.get(indx).getCount();
		} else if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
			dhothl2 += holdOthList.get(indx).getCount();
		} else if (holdOthList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
			dhothl += holdOthList.get(indx).getCount();
		}
	
}

	
	FinOppsModel holdOthModel = new FinOppsModel(remark,
			String.valueOf(dhothl15), 
			String.valueOf(dhothl11), 
			String.valueOf(dhothl7), 
			String.valueOf(dhothl5), 
			String.valueOf(dhothl2),
			String.valueOf(dhothl),
			String.valueOf(dhothl15 + dhothl11 + dhothl7 + dhothl5 + dhothl2 + dhothl));
	holdOthLi.add(holdOthModel);
		

	
	Collections.sort(holdOthLi, new Comparator<FinOppsModel>() {
	    @Override
	    public int compare(FinOppsModel a1, FinOppsModel a2) {
	        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
	    }
	});
	
	
	
	
	
	for(FinOppsModel model : holdOthLi) {
		
		XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
		XSSFCell headerCellpro = rowHeaderpv.createCell(0);
		XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
		XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
		XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
		XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
		XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
		XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
		XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);

		headerCellpro.setCellValue(model.getRegChannelSubType());
		headerCellpro.setCellStyle(style31);


		headerCellpro1.setCellValue(model.getD15().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD15())));
		headerCellpro1.setCellStyle(styleRighAlign);

		headerCellpro2.setCellValue(model.getD11_15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
		headerCellpro2.setCellStyle(styleRighAlign);

		headerCellpro3.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD7_10())));
		headerCellpro3.setCellStyle(styleRighAlign);

		headerCellpro4.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD5_6())));
		headerCellpro4.setCellStyle(styleRighAlign);

		headerCellpro5.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD2_4())));
		headerCellpro5.setCellStyle(styleRighAlign);

		headerCellpro6.setCellValue(model.getD0_1().equals("0") ? "": formatter.format(Integer.parseInt(model.getD0_1())));
		headerCellpro6.setCellStyle(styleRighAlign);

		headerCellpro7.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
		headerCellpro7.setCellStyle(styleRighAlign);

	}
	


	// Grand Total
    
	XSSFRow grandTotalNonRegPenRow = sheet1.createRow(++prorow);
	XSSFCell grandTotalNonRegPenCell1 = grandTotalNonRegPenRow.createCell(0);
	XSSFCell grandTotalNonRegPenCell2 = grandTotalNonRegPenRow.createCell(1);
	XSSFCell grandTotalNonRegPenCell3 = grandTotalNonRegPenRow.createCell(2);
	XSSFCell grandTotalNonRegPenCell4 = grandTotalNonRegPenRow.createCell(3);
	XSSFCell grandTotalNonRegPenCell5 = grandTotalNonRegPenRow.createCell(4);
	XSSFCell grandTotalNonRegPenCell6 = grandTotalNonRegPenRow.createCell(5);
	XSSFCell grandTotalNonRegPenCell7 = grandTotalNonRegPenRow.createCell(6);
	XSSFCell grandTotalNonRegPenCell8 = grandTotalNonRegPenRow.createCell(7);

	grandTotalNonRegPenCell1.setCellValue("Grand Total");
	grandTotalNonRegPenCell1.setCellStyle(style30);

	grandTotalNonRegPenCell2.setCellValue(formatter.format(dhic15 + dhoth15));
	grandTotalNonRegPenCell2.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell3.setCellValue(formatter.format(dhic11 + dhoth11));
	grandTotalNonRegPenCell3.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell4.setCellValue(formatter.format(dhicp7 + dhoth7));
	grandTotalNonRegPenCell4.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell5.setCellValue(formatter.format(dhicp5 + dhoth5));
	grandTotalNonRegPenCell5.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell6.setCellValue(formatter.format(dhic2 + dhoth2));
	grandTotalNonRegPenCell6.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell7.setCellValue(formatter.format(dhic + dhoth));
	grandTotalNonRegPenCell7.setCellStyle(styleRighAligngt);

	grandTotalNonRegPenCell8.setCellValue(formatter.format((dhic15 + dhic11 + dhicp7 + dhicp5 + dhic2 + dhic)
			+ (dhoth15 + dhoth11 + dhoth7 + dhoth5 + dhoth2 +  dhoth)));
	grandTotalNonRegPenCell8.setCellStyle(styleRighAligngt);




    }
    
  //==============================================================================================================================================================================================

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
		throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		  XSSFSheet sheet1 = workbook.createSheet("Table");

		  firstTable(workbook, sheet1);
		  
		  secondNonRegTable(workbook, sheet1) ;
		  
		  thirdRegSubyTypeTable (workbook, sheet1) ;
		  
		  fourthRegSubyTypeTable (workbook, sheet1) ;
		  

		  fifthhRegPenRemSubyTypeTable(workbook, sheet1);

		  sixthNonRegPenRemTable(workbook, sheet1);
			
		  sevRegPenReasonSubTable (workbook, sheet1) ;
			  
		  eigNonRegPenReasonSubTable (workbook, sheet1) ;
		  
		   nineHoldTable(workbook,sheet1);
		   
		
		
		
	        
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

					"//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsMis" + today + ".xlsx")) {
				workbook.write(outputStream);
				String fileName = "//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsMis" + today + ".xlsx";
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

