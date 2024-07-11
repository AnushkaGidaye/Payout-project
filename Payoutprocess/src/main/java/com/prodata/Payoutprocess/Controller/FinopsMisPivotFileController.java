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
public class FinopsMisPivotFileController implements ExportProcessor {

	@Autowired
	FinopsMisRepo finopsRepo;

	@Autowired
	FinopsMISRepoImpl finopsMISRepoImpl;

	@Autowired
	JdbcTemplate jdbctemplate;

	int prorow = 0;

	DecimalFormat formatter=new DecimalFormat("#,###");

	private void firstTable(XSSFWorkbook workbook, XSSFSheet sheet1) {

		prorow = 0;


		
		int vol1 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='> 15 Days'",
				Integer.class);
		int vol2 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='11-15 Days'",
				Integer.class);
		int vol3 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days'",
				Integer.class);
		int vol4 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days'",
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
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days'",
				Integer.class);
		int vol11 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days'",
				Integer.class);
		int vol12 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
				Integer.class);
		int vol13 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
				Integer.class);

		int total2 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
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
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days')\r\n"
						+ "+ (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days')",
						Integer.class);
		int totReg56 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days')",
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
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
						+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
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
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days'",
				Integer.class);
		int vol17 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days'",
				Integer.class);
		int vol18 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='2-4 Days'",
				Integer.class);
		int vol19 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='0-1 Days'",
				Integer.class);

		int total3 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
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
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days'",
				Integer.class);
		int vol23 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days'",
				Integer.class);
		int vol24 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='2-4 Days'",
				Integer.class);
		int vol25 = jdbctemplate.queryForObject(
				"select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='0-1 Days'",
				Integer.class);

		int total4 = jdbctemplate.queryForObject(
				"SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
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
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='7-10 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='7-10 Days')",
						Integer.class);
		int totNonReg56 = jdbctemplate.queryForObject(
				"select (select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='ICICI Channel' and Ageing='5-6 Days')\r\n"
						+ "+(select COUNT(*) from [payout].[dbo].[tbl_FinopsMISBaseFile] where RegulatoryTAT='Non Regulatory' and ChannelDescription='Other Channel' and Ageing='5-6 Days')",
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
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '2-4 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '0-1 Days' THEN 1 ELSE 0 END) as TotalCount\r\n"
						+ "FROM [payout].[dbo].[tbl_FinopsMISBaseFile] WHERE RegulatoryTAT = 'Non Regulatory' AND ChannelDescription = 'ICICI Channel')\r\n"
						+ "+(SELECT SUM(CASE WHEN Ageing = '> 15 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN Ageing = '7-10 Days' THEN 1 ELSE 0 END) + SUM(CASE WHEN Ageing = '5-6 Days' THEN 1 ELSE 0 END) +\r\n"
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
	font31.setBold(true);
	font31.setFontHeightInPoints((short) 11);

	XSSFFont font32 = workbook.createFont();
	font32.setFontName("Mulish SemiBold");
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

//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
//		//System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());

		if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
			drpic15 += RegIcicount.get(indx).getCount();
		} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
			drpic11 += RegIcicount.get(indx).getCount();
		} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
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

//	++prorow;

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

//			//System.out.println(" remark " + RegIciList.get(indx).getOwnerWiseSubtypes());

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

		headerCellpro4.setCellValue(model.getD7_10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
		headerCellpro4.setCellStyle(styleRighAlign);

		headerCellpro5.setCellValue(model.getD5_6().equals("0") ? "" :formatter.format(Integer.parseInt(model.getD11_15())));
		headerCellpro5.setCellStyle(styleRighAlign);

		headerCellpro6.setCellValue(model.getD2_4().equals("0") ? "" : formatter.format(Integer.parseInt(model.getD11_15())));
		headerCellpro6.setCellStyle(styleRighAlign);

		headerCellpro7.setCellValue(model.getD0_1().equals("0") ? "": formatter.format(Integer.parseInt(model.getD11_15())));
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

// //System.out.println("Ageing value: " + RegOthCount.get(indx).getCount());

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
//	++prorow;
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
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);


		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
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

//				 //System.out.println("Ageing value: " + NonRegIciCount.get(indx).getAgeing());
			//
//				 //System.out.println("7 days  "+dnri7);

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

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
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

		++prorow;

		List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemPDMuCount = finopsMISRepoImpl.MisRegPenRemIcPDMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemPDMuList = finopsMISRepoImpl.MisPivotRegPenRemIcList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCACHCount = finopsMISRepoImpl.MisRegPenRemIcCACHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAChList = finopsMISRepoImpl.MisPivotRegPenRemIcCACHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcPDCHCount = finopsMISRepoImpl.MisRegPenRemIcPDCHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcPDChList = finopsMISRepoImpl.MisPivotRegPenRemIcPDCHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcDGCLCount = finopsMISRepoImpl.MisRegPenRemIcDGCLCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcDGCLList = finopsMISRepoImpl.MisPivotRegPenRemIcDGCLList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAMUCount = finopsMISRepoImpl.MisRegPenRemIcCAMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcCAMUList = finopsMISRepoImpl.MisPivotRegPenRemIcCAMUList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemIcIPRUCount = finopsMISRepoImpl.MisRegPenRemIcIPRUCount("Regulatory");

		List<FinopsPayoutMisModel> remarkRegRemIcipruList = finopsMISRepoImpl.MisPivotRegPenRemIcIPRUList("Regulatory");

		// Other channel

		List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDMuCount = finopsMISRepoImpl.MisRegPenRemOthPDMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDMuList = finopsMISRepoImpl.MisPivotRegPenRemOthPDMUList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDCHCount = finopsMISRepoImpl.MisRegPenRemOthPDCHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthPDChList = finopsMISRepoImpl.MisPivotRegPenRemOthPDCHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthDGCLCount = finopsMISRepoImpl.MisRegPenRemOthDGCLCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthDGCLList = finopsMISRepoImpl.MisPivotRegPenRemOthDGCLList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthCACHCount = finopsMISRepoImpl.MisRegPenRemOthCACHCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthCAChList = finopsMISRepoImpl.MisPivotRegPenRemOthCACHList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthCAMUCount = finopsMISRepoImpl.MisRegPenRemOthCAMUCount("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthCAMUList = finopsMISRepoImpl.MisPivotRegPenRemOthCAMUList("Regulatory");

		List<FinopsPayoutMisModel> RegPenRemOthIPRUCount = finopsMISRepoImpl.MisRegPenRemOthIPRUCount("Regulatory");

		List<FinopsPayoutMisModel> remarkRegPenOthipruList = finopsMISRepoImpl.MisPivotRegPenRemOthIPRUList("Regulatory");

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

		XSSFRow TATOpenCallsRow = sheet1.createRow(++prorow);
		XSSFCell TatOpenCell = TATOpenCallsRow.createCell(0);

		TatOpenCell.setCellValue("'TAT Wise Sub Types Open Call as of ");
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

		TatOpenRegCell4.setCellValue("7-10 Days");
		TatOpenRegCell4.setCellStyle(style30);

		TatOpenRegCell5.setCellValue("5-6 Days");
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
//   		 //System.out.println("Ageing value: Icic" + RegIcicount.get(indx).getAgeing());

			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				drpic15 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				drpic11 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				drpicp7 += RegIcicount.get(indx).getCount();
			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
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

		headerCellRegPenic1.setCellValue(drpic15 == 0 ? "" : drpic15 + "");
		headerCellRegPenic1.setCellStyle(style32);

		headerCellRegPenic2.setCellValue(drpic11 == 0 ? "" : drpic11 + "");
		headerCellRegPenic2.setCellStyle(style32);

		headerCellRegPenic3.setCellValue(drpicp7 == 0 ? "" : drpicp7 + "");
		headerCellRegPenic3.setCellStyle(style32);

		headerCellRegPenic4.setCellValue(drpicp5 == 0 ? "" : drpicp5 + "");
		headerCellRegPenic4.setCellStyle(style32);

		headerCellRegPenic5.setCellValue(drpic2 == 0 ? "" : drpic2 + "");
		headerCellRegPenic5.setCellStyle(style32);

		headerCellRegPenic6.setCellValue(drpic == 0 ? "" : drpic + "");
		headerCellRegPenic6.setCellStyle(style32);

		headerCellRegPenic7.setCellValue(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic);
		headerCellRegPenic7.setCellStyle(style32);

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
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					drprpm7 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprpm5 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprpm2 += RegPenRemPDMuCount.get(indx).getCount();
				} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprpm += RegPenRemPDMuCount.get(indx).getCount();
				}

				headerCellRegPenPdMu.setCellValue(regPenRemPDMu);
				headerCellRegPenPdMu.setCellStyle(style32);

				headerCellRegPenPdMu1.setCellValue(drprpm15 == 0 ? "" : drprpm15 + "");
				headerCellRegPenPdMu1.setCellStyle(style32);

				headerCellRegPenPdMu2.setCellValue(drprpm11 == 0 ? "" : drprpm11 + "");
				headerCellRegPenPdMu2.setCellStyle(style32);

				headerCellRegPenPdMu3.setCellValue(drprpm7 == 0 ? "" : drprpm7 + "");
				headerCellRegPenPdMu3.setCellStyle(style32);

				headerCellRegPenPdMu4.setCellValue(drprpm5 == 0 ? "" : drprpm5 + "");
				headerCellRegPenPdMu4.setCellStyle(style32);

				headerCellRegPenPdMu5.setCellValue(drprpm2 == 0 ? "" : drprpm2 + "");
				headerCellRegPenPdMu5.setCellStyle(style32);

				headerCellRegPenPdMu6.setCellValue(drprpm == 0 ? "" : drprpm + "");
				headerCellRegPenPdMu6.setCellStyle(style32);

				headerCellRegPenPdMu7.setCellValue(drprpm15 + drprpm11 + drprpm7 + drprpm5 + drprpm2 + drprpm);
				headerCellRegPenPdMu7.setCellStyle(style32);

//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

			}

//		   			++prorow;

			// Regulatory - Pending Remark's (PRODATA - MUMBAI) Subtype

			int dRegpenics15 = 0, dRegpenics11 = 0, dRegpenics7 = 0, dRegpenics5 = 0, dRegpenics2 = 0, dRegpenics = 0;
			String remarkRegPenICSub = "";

			for (int indx = 0; indx < RegPenRemPDMuList.size(); indx++) {

				if (!remarkRegPenICSub.equalsIgnoreCase(RegPenRemPDMuList.get(indx).getFinalRemark())) {
					if ((remarkRegPenICSub != null && !remarkRegPenICSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

						headerCellRegPenICSub1.setCellValue(remarkRegPenICSub);
						headerCellRegPenICSub1.setCellStyle(style31);

						headerCellRegPenICSub2.setCellValue(dRegpenics15 == 0 ? "" : dRegpenics15 + "");
						headerCellRegPenICSub2.setCellStyle(style31);

						headerCellRegPenICSub3.setCellValue(dRegpenics11 == 0 ? "" : dRegpenics11 + "");
						headerCellRegPenICSub3.setCellStyle(style31);

						headerCellRegPenICSub4.setCellValue(dRegpenics7 == 0 ? "" : dRegpenics7 + "");
						headerCellRegPenICSub4.setCellStyle(style31);

						headerCellRegPenICSub5.setCellValue(dRegpenics5 == 0 ? "" : dRegpenics5 + "");
						headerCellRegPenICSub5.setCellStyle(style31);

						headerCellRegPenICSub6.setCellValue(dRegpenics2 == 0 ? "" : dRegpenics2 + "");
						headerCellRegPenICSub6.setCellStyle(style31);

						headerCellRegPenICSub7.setCellValue(dRegpenics == 0 ? "" : dRegpenics + "");
						headerCellRegPenICSub7.setCellStyle(style31);

						headerCellRegPenICSub8.setCellValue(
								dRegpenics15 + dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics);
						headerCellRegPenICSub8.setCellStyle(style31);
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
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenics7 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenics5 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenics2 += RegPenRemPDMuList.get(indx).getCount();
				} else if (RegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenics += RegPenRemPDMuList.get(indx).getCount();
				}
			}

			if (remarkRegPenICSub != null && !remarkRegPenICSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

				headerCellRegPenICSub1.setCellValue(remarkRegPenICSub);
				headerCellRegPenICSub1.setCellStyle(style31);

				headerCellRegPenICSub2.setCellValue(dRegpenics15 == 0 ? "" : dRegpenics15 + "");
				headerCellRegPenICSub2.setCellStyle(style31);

				headerCellRegPenICSub3.setCellValue(dRegpenics11 == 0 ? "" : dRegpenics11 + "");
				headerCellRegPenICSub3.setCellStyle(style31);

				headerCellRegPenICSub4.setCellValue(dRegpenics7 == 0 ? "" : dRegpenics7 + "");
				headerCellRegPenICSub4.setCellStyle(style31);

				headerCellRegPenICSub5.setCellValue(dRegpenics5 == 0 ? "" : dRegpenics5 + "");
				headerCellRegPenICSub5.setCellStyle(style31);

				headerCellRegPenICSub6.setCellValue(dRegpenics2 == 0 ? "" : dRegpenics2 + "");
				headerCellRegPenICSub6.setCellStyle(style31);

				headerCellRegPenICSub7.setCellValue(dRegpenics == 0 ? "" : dRegpenics + "");
				headerCellRegPenICSub7.setCellStyle(style31);

				headerCellRegPenICSub8.setCellValue(
						dRegpenics15 + dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics);
				headerCellRegPenICSub8.setCellStyle(style31);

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

				headerCellRegPenCMCh.setCellValue(regPenRemCMCh);
				headerCellRegPenCMCh.setCellStyle(style32);

				headerCellRegPenCMCh1.setCellValue(drprcc15 == 0 ? "" : drprcc15 + "");
				headerCellRegPenCMCh1.setCellStyle(style32);

				headerCellRegPenCMCh2.setCellValue(drprcc11 == 0 ? "" : drprcc11 + "");
				headerCellRegPenCMCh2.setCellStyle(style32);

				headerCellRegPenCMCh3.setCellValue(drprcc7 == 0 ? "" : drprcc7 + "");
				headerCellRegPenCMCh3.setCellStyle(style32);

				headerCellRegPenCMCh4.setCellValue(drprcc5 == 0 ? "" : drprcc5 + "");
				headerCellRegPenCMCh4.setCellStyle(style32);

				headerCellRegPenCMCh5.setCellValue(drprcc2 == 0 ? "" : drprcc2 + "");
				headerCellRegPenCMCh5.setCellStyle(style32);

				headerCellRegPenCMCh6.setCellValue(drprcc == 0 ? "" : drprcc + "");
				headerCellRegPenCMCh6.setCellStyle(style32);

				headerCellRegPenCMCh7.setCellValue(drprcc15 + drprcc11 + drprcc7 + drprcc5 + drprcc2 + drprcc);
				headerCellRegPenCMCh7.setCellStyle(style32);

//	   	   							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//	   	   							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

				if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprcc15 += RegPenRemIcCACHCount.get(indx).getCount();
				} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprcc11 += RegPenRemIcCACHCount.get(indx).getCount();
				} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprcc7 += RegPenRemIcCACHCount.get(indx).getCount();
				} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprcc5 += RegPenRemIcCACHCount.get(indx).getCount();
				} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprcc2 += RegPenRemIcCACHCount.get(indx).getCount();
				} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprcc += RegPenRemIcCACHCount.get(indx).getCount();
				}
			}

			// Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

//	   	   					++prorow;

			int dRegpenIcCACHs15 = 0, dRegpenIcCACHs11 = 0, dRegpenIcCACHs7 = 0, dRegpenIcCACHs5 = 0,
					dRegpenIcCACHs2 = 0, dRegpenIcCACHs = 0;
			String remarkRegPenICamsCheSub = "";

			for (int indx = 0; indx < RegPenRemIcCAChList.size(); indx++) {

				if (!remarkRegPenICamsCheSub.equalsIgnoreCase(RegPenRemIcCAChList.get(indx).getFinalRemark())) {
					if ((remarkRegPenICamsCheSub != null && !remarkRegPenICamsCheSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

						headerCellRegPenICCACHSub1.setCellValue(remarkRegPenICamsCheSub);
						headerCellRegPenICCACHSub1.setCellStyle(style31);

						headerCellRegPenICCACHSub2.setCellValue(dRegpenIcCACHs15 == 0 ? "" : dRegpenIcCACHs15 + "");
						headerCellRegPenICCACHSub2.setCellStyle(style31);

						headerCellRegPenICCACHSub3.setCellValue(dRegpenIcCACHs11 == 0 ? "" : dRegpenIcCACHs11 + "");
						headerCellRegPenICCACHSub3.setCellStyle(style31);

						headerCellRegPenICCACHSub4.setCellValue(dRegpenIcCACHs7 == 0 ? "" : dRegpenIcCACHs7 + "");
						headerCellRegPenICCACHSub4.setCellStyle(style31);

						headerCellRegPenICCACHSub5.setCellValue(dRegpenIcCACHs5 == 0 ? "" : dRegpenIcCACHs5 + "");
						headerCellRegPenICCACHSub5.setCellStyle(style31);

						headerCellRegPenICCACHSub6.setCellValue(dRegpenIcCACHs2 == 0 ? "" : dRegpenIcCACHs2 + "");
						headerCellRegPenICCACHSub6.setCellStyle(style31);

						headerCellRegPenICCACHSub7.setCellValue(dRegpenIcCACHs == 0 ? "" : dRegpenIcCACHs + "");
						headerCellRegPenICCACHSub7.setCellStyle(style31);

						headerCellRegPenICCACHSub8.setCellValue(dRegpenIcCACHs15 + dRegpenIcCACHs11 + dRegpenIcCACHs7
								+ dRegpenIcCACHs5 + dRegpenIcCACHs2 + dRegpenIcCACHs);
						headerCellRegPenICCACHSub8.setCellStyle(style31);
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
				} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenIcCACHs7 += RegPenRemIcCAChList.get(indx).getCount();
				} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenIcCACHs5 += RegPenRemIcCAChList.get(indx).getCount();
				} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenIcCACHs2 += RegPenRemIcCAChList.get(indx).getCount();
				} else if (RegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenIcCACHs += RegPenRemIcCAChList.get(indx).getCount();
				}
			}

			if (remarkRegPenICamsCheSub != null && !remarkRegPenICamsCheSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenICCACHSub1.setCellValue(remarkRegPenICamsCheSub);
				headerCellRegPenICCACHSub1.setCellStyle(style31);

				headerCellRegPenICCACHSub2.setCellValue(dRegpenIcCACHs15 == 0 ? "" : dRegpenIcCACHs15 + "");
				headerCellRegPenICCACHSub2.setCellStyle(style31);

				headerCellRegPenICCACHSub3.setCellValue(dRegpenIcCACHs11 == 0 ? "" : dRegpenIcCACHs11 + "");
				headerCellRegPenICCACHSub3.setCellStyle(style31);

				headerCellRegPenICCACHSub4.setCellValue(dRegpenIcCACHs7 == 0 ? "" : dRegpenIcCACHs7 + "");
				headerCellRegPenICCACHSub4.setCellStyle(style31);

				headerCellRegPenICCACHSub5.setCellValue(dRegpenIcCACHs5 == 0 ? "" : dRegpenIcCACHs5 + "");
				headerCellRegPenICCACHSub5.setCellStyle(style31);

				headerCellRegPenICCACHSub6.setCellValue(dRegpenIcCACHs2 == 0 ? "" : dRegpenIcCACHs2 + "");
				headerCellRegPenICCACHSub6.setCellStyle(style31);

				headerCellRegPenICCACHSub7.setCellValue(dRegpenIcCACHs == 0 ? "" : dRegpenIcCACHs + "");
				headerCellRegPenICCACHSub7.setCellStyle(style31);

				headerCellRegPenICCACHSub8.setCellValue(dRegpenIcCACHs15 + dRegpenIcCACHs11 + dRegpenIcCACHs7
						+ dRegpenIcCACHs5 + dRegpenIcCACHs2 + dRegpenIcCACHs);
				headerCellRegPenICCACHSub8.setCellStyle(style31);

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
				} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					drprICcm7 += RegPenRemIcCAMUCount.get(indx).getCount();
				} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprICcm5 += RegPenRemIcCAMUCount.get(indx).getCount();
				} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprICcm2 += RegPenRemIcCAMUCount.get(indx).getCount();
				} else if (RegPenRemIcCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprICcm += RegPenRemIcCAMUCount.get(indx).getCount();
				}

				headerCellRegPenIcCMMu.setCellValue(regPenRemICCMMu);
				headerCellRegPenIcCMMu.setCellStyle(style32);

				headerCellRegPenIcCMMu1.setCellValue(drprIccm15 == 0 ? "" : drprIccm15 + "");
				headerCellRegPenIcCMMu1.setCellStyle(style32);

				headerCellRegPenIcCMMu2.setCellValue(drprICcm11 == 0 ? "" : drprICcm11 + "");
				headerCellRegPenIcCMMu2.setCellStyle(style32);

				headerCellRegPenIcCMMu3.setCellValue(drprICcm7 == 0 ? "" : drprICcm7 + "");
				headerCellRegPenIcCMMu3.setCellStyle(style32);

				headerCellRegPenIcCMMu4.setCellValue(drprICcm5 == 0 ? "" : drprICcm5 + "");
				headerCellRegPenIcCMMu4.setCellStyle(style32);

				headerCellRegPenIcCMMu5.setCellValue(drprICcm2 == 0 ? "" : drprICcm2 + "");
				headerCellRegPenIcCMMu5.setCellStyle(style32);

				headerCellRegPenIcCMMu6.setCellValue(drprICcm == 0 ? "" : drprICcm + "");
				headerCellRegPenIcCMMu6.setCellStyle(style32);

				headerCellRegPenIcCMMu7
						.setCellValue(drprIccm15 + drprICcm11 + drprICcm7 + drprICcm5 + drprICcm2 + drprICcm);
				headerCellRegPenIcCMMu7.setCellStyle(style32);

//	   						

			}

			// Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

			int dRegpenIcCAMUs15 = 0, dRegpenIcCAMUs11 = 0, dRegpenIcCAMUs7 = 0, dRegpenIcCAMUs5 = 0,
					dRegpenIcCAMUs2 = 0, dRegpenIcCAMUs = 0;
			String remarkRegPenIcCamsMUSub = "";

//	   					++prorow;

			for (int indx = 0; indx < RegPenRemIcCAMUList.size(); indx++) {

				if (!remarkRegPenIcCamsMUSub.equalsIgnoreCase(RegPenRemIcCAMUList.get(indx).getFinalRemark())) {
					if ((remarkRegPenIcCamsMUSub != null && !remarkRegPenIcCamsMUSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenIcCAMUSub8 = rowHeadernros.createCell(7);

						headerCellRegPenIcCAMUSub1.setCellValue(remarkRegPenIcCamsMUSub);
						headerCellRegPenIcCAMUSub1.setCellStyle(style31);

						headerCellRegPenIcCAMUSub2.setCellValue(dRegpenIcCAMUs15 == 0 ? "" : dRegpenIcCAMUs15 + "");
						headerCellRegPenIcCAMUSub2.setCellStyle(style31);

						headerCellRegPenIcCAMUSub3.setCellValue(dRegpenIcCAMUs11 == 0 ? "" : dRegpenIcCAMUs11 + "");
						headerCellRegPenIcCAMUSub3.setCellStyle(style31);

						headerCellRegPenIcCAMUSub4.setCellValue(dRegpenIcCAMUs7 == 0 ? "" : dRegpenIcCAMUs7 + "");
						headerCellRegPenIcCAMUSub4.setCellStyle(style31);

						headerCellRegPenIcCAMUSub5.setCellValue(dRegpenIcCAMUs5 == 0 ? "" : dRegpenIcCAMUs5 + "");
						headerCellRegPenIcCAMUSub5.setCellStyle(style31);

						headerCellRegPenIcCAMUSub6.setCellValue(dRegpenIcCAMUs2 == 0 ? "" : dRegpenIcCAMUs2 + "");
						headerCellRegPenIcCAMUSub6.setCellStyle(style31);

						headerCellRegPenIcCAMUSub7.setCellValue(dRegpenIcCAMUs == 0 ? "" : dRegpenIcCAMUs + "");
						headerCellRegPenIcCAMUSub7.setCellStyle(style31);

						headerCellRegPenIcCAMUSub8.setCellValue(dRegpenIcCAMUs15 + dRegpenIcCAMUs11 + dRegpenIcCAMUs7
								+ dRegpenIcCAMUs5 + dRegpenIcCAMUs2 + dRegpenIcCAMUs);
						headerCellRegPenIcCAMUSub8.setCellStyle(style31);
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
				} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenIcCAMUs7 += RegPenRemIcCAMUList.get(indx).getCount();
				} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenIcCAMUs5 += RegPenRemIcCAMUList.get(indx).getCount();
				} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenIcCAMUs2 += RegPenRemIcCAMUList.get(indx).getCount();
				} else if (RegPenRemIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenIcCAMUs += RegPenRemIcCAMUList.get(indx).getCount();
				}
			}

			if (remarkRegPenIcCamsMUSub != null && !remarkRegPenIcCamsMUSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenIcCAMUSub8 = rowHeadernros.createCell(7);

				headerCellRegPenIcCAMUSub1.setCellValue(remarkRegPenIcCamsMUSub);
				headerCellRegPenIcCAMUSub1.setCellStyle(style31);

				headerCellRegPenIcCAMUSub2.setCellValue(dRegpenIcCAMUs15 == 0 ? "" : dRegpenIcCAMUs15 + "");
				headerCellRegPenIcCAMUSub2.setCellStyle(style31);

				headerCellRegPenIcCAMUSub3.setCellValue(dRegpenIcCAMUs11 == 0 ? "" : dRegpenIcCAMUs11 + "");
				headerCellRegPenIcCAMUSub3.setCellStyle(style31);

				headerCellRegPenIcCAMUSub4.setCellValue(dRegpenIcCAMUs7 == 0 ? "" : dRegpenIcCAMUs7 + "");
				headerCellRegPenIcCAMUSub4.setCellStyle(style31);

				headerCellRegPenIcCAMUSub5.setCellValue(dRegpenIcCAMUs5 == 0 ? "" : dRegpenIcCAMUs5 + "");
				headerCellRegPenIcCAMUSub5.setCellStyle(style31);

				headerCellRegPenIcCAMUSub6.setCellValue(dRegpenIcCAMUs2 == 0 ? "" : dRegpenIcCAMUs2 + "");
				headerCellRegPenIcCAMUSub6.setCellStyle(style31);

				headerCellRegPenIcCAMUSub7.setCellValue(dRegpenIcCAMUs == 0 ? "" : dRegpenIcCAMUs + "");
				headerCellRegPenIcCAMUSub7.setCellStyle(style31);

				headerCellRegPenIcCAMUSub8.setCellValue(dRegpenIcCAMUs15 + dRegpenIcCAMUs11 + dRegpenIcCAMUs7
						+ dRegpenIcCAMUs5 + dRegpenIcCAMUs2 + dRegpenIcCAMUs);
				headerCellRegPenIcCAMUSub8.setCellStyle(style31);

			}
		}
		// ==============================new++++++++

//	   			// ===========================================================================================================================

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

				headerCellRegPenPDCh.setCellValue(regPenRemPDCh);
				headerCellRegPenPDCh.setCellStyle(style32);

				headerCellRegPenPDCh1.setCellValue(drprpc15 == 0 ? "" : drprpc15 + "");
				headerCellRegPenPDCh1.setCellStyle(style32);

				headerCellRegPenPDCh2.setCellValue(drprpc11 == 0 ? "" : drprpc11 + "");
				headerCellRegPenPDCh2.setCellStyle(style32);

				headerCellRegPenPDCh3.setCellValue(drprpc7 == 0 ? "" : drprpc7 + "");
				headerCellRegPenPDCh3.setCellStyle(style32);

				headerCellRegPenPDCh4.setCellValue(drprpc5 == 0 ? "" : drprpc5 + "");
				headerCellRegPenPDCh4.setCellStyle(style32);

				headerCellRegPenPDCh5.setCellValue(drprpc2 == 0 ? "" : drprpc2 + "");
				headerCellRegPenPDCh5.setCellStyle(style32);

				headerCellRegPenPDCh6.setCellValue(drprpc == 0 ? "" : drprpc + "");
				headerCellRegPenPDCh6.setCellStyle(style32);

				headerCellRegPenPDCh7.setCellValue(drprpc15 + drprpc11 + drprpc7 + drprpc5 + drprpc2 + drprpc);
				headerCellRegPenPDCh7.setCellStyle(style32);

//   	   								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//   	   								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

				if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprpc15 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprpc11 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprpc7 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprpc5 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprpc2 += RegPenRemIcPDCHCount.get(indx).getCount();
				} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprpc += RegPenRemIcPDCHCount.get(indx).getCount();
				}
			}
//   	   					++prorow;

			// Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

			int dRegpenIcPDCHs15 = 0, dRegpenIcPDCHs11 = 0, dRegpenIcPDCHs7 = 0, dRegpenIcPDCHs5 = 0,
					dRegpenIcPDCHs2 = 0, dRegpenIcPDCHs = 0;
			String remarkRegPenIproCheSub = "";

			for (int indx = 0; indx < RegPenRemIcPDChList.size(); indx++) {

				if (!remarkRegPenIproCheSub.equalsIgnoreCase(RegPenRemIcPDChList.get(indx).getFinalRemark())) {
					if ((remarkRegPenIproCheSub != null && !remarkRegPenIproCheSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenICPDCHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenICPDCHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenICPDCHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenICPDCHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenICPDCHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenICPDCHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenICPDCHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenICPDCHSub8 = rowHeadernros.createCell(7);

						headerCellRegPenICPDCHSub1.setCellValue(remarkRegPenIproCheSub);
						headerCellRegPenICPDCHSub1.setCellStyle(style31);

						headerCellRegPenICPDCHSub2.setCellValue(dRegpenIcPDCHs15 == 0 ? "" : dRegpenIcPDCHs15 + "");
						headerCellRegPenICPDCHSub2.setCellStyle(style31);

						headerCellRegPenICPDCHSub3.setCellValue(dRegpenIcPDCHs11 == 0 ? "" : dRegpenIcPDCHs11 + "");
						headerCellRegPenICPDCHSub3.setCellStyle(style31);

						headerCellRegPenICPDCHSub4.setCellValue(dRegpenIcPDCHs7 == 0 ? "" : dRegpenIcPDCHs7 + "");
						headerCellRegPenICPDCHSub4.setCellStyle(style31);

						headerCellRegPenICPDCHSub5.setCellValue(dRegpenIcPDCHs5 == 0 ? "" : dRegpenIcPDCHs5 + "");
						headerCellRegPenICPDCHSub5.setCellStyle(style31);

						headerCellRegPenICPDCHSub6.setCellValue(dRegpenIcPDCHs2 == 0 ? "" : dRegpenIcPDCHs2 + "");
						headerCellRegPenICPDCHSub6.setCellStyle(style31);

						headerCellRegPenICPDCHSub7.setCellValue(dRegpenIcPDCHs == 0 ? "" : dRegpenIcPDCHs + "");
						headerCellRegPenICPDCHSub7.setCellStyle(style31);

						headerCellRegPenICPDCHSub8.setCellValue(dRegpenIcPDCHs15 + dRegpenIcPDCHs11 + dRegpenIcPDCHs7
								+ dRegpenIcPDCHs5 + dRegpenIcPDCHs2 + dRegpenIcPDCHs);
						headerCellRegPenICPDCHSub8.setCellStyle(style31);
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
				} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenIcPDCHs7 += RegPenRemIcPDChList.get(indx).getCount();
				} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenIcPDCHs5 += RegPenRemIcPDChList.get(indx).getCount();
				} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenIcPDCHs2 += RegPenRemIcPDChList.get(indx).getCount();
				} else if (RegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenIcPDCHs += RegPenRemIcPDChList.get(indx).getCount();
				}
			}

			if (remarkRegPenIproCheSub != null && !remarkRegPenIproCheSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenICPDCHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICPDCHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICPDCHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICPDCHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICPDCHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICPDCHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICPDCHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICPDCHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenICPDCHSub1.setCellValue(remarkRegPenIproCheSub);
				headerCellRegPenICPDCHSub1.setCellStyle(style31);

				headerCellRegPenICPDCHSub2.setCellValue(dRegpenIcPDCHs15 == 0 ? "" : dRegpenIcPDCHs15 + "");
				headerCellRegPenICPDCHSub2.setCellStyle(style31);

				headerCellRegPenICPDCHSub3.setCellValue(dRegpenIcPDCHs11 == 0 ? "" : dRegpenIcPDCHs11 + "");
				headerCellRegPenICPDCHSub3.setCellStyle(style31);

				headerCellRegPenICPDCHSub4.setCellValue(dRegpenIcPDCHs7 == 0 ? "" : dRegpenIcPDCHs7 + "");
				headerCellRegPenICPDCHSub4.setCellStyle(style31);

				headerCellRegPenICPDCHSub5.setCellValue(dRegpenIcPDCHs5 == 0 ? "" : dRegpenIcPDCHs5 + "");
				headerCellRegPenICPDCHSub5.setCellStyle(style31);

				headerCellRegPenICPDCHSub6.setCellValue(dRegpenIcPDCHs2 == 0 ? "" : dRegpenIcPDCHs2 + "");
				headerCellRegPenICPDCHSub6.setCellStyle(style31);

				headerCellRegPenICPDCHSub7.setCellValue(dRegpenIcPDCHs == 0 ? "" : dRegpenIcPDCHs + "");
				headerCellRegPenICPDCHSub7.setCellStyle(style31);

				headerCellRegPenICPDCHSub8.setCellValue(dRegpenIcPDCHs15 + dRegpenIcPDCHs11 + dRegpenIcPDCHs7
						+ dRegpenIcPDCHs5 + dRegpenIcPDCHs2 + dRegpenIcPDCHs);
				headerCellRegPenICPDCHSub8.setCellStyle(style31);

			}

		}

//   	   			// ===========================================================================================================================
		//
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
				} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {

					drprICip7 += RegPenRemIcIPRUCount.get(indx).getCount();
				} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprICip5 += RegPenRemIcIPRUCount.get(indx).getCount();
				} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprICip2 += RegPenRemIcIPRUCount.get(indx).getCount();
				} else if (RegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprICip += RegPenRemIcIPRUCount.get(indx).getCount();
				}

				headerCellRegPenICip.setCellValue(regPenRemICip);
				headerCellRegPenICip.setCellStyle(style32);

				headerCellRegPenICip1.setCellValue(drprICip15 == 0 ? "" : drprICip15 + "");
				headerCellRegPenICip1.setCellStyle(style32);

				headerCellRegPenICip2.setCellValue(drprICip11 == 0 ? "" : drprICip11 + "");
				headerCellRegPenICip2.setCellStyle(style32);

				headerCellRegPenICip3.setCellValue(drprICip7 == 0 ? "" : drprICip7 + "");
				headerCellRegPenICip3.setCellStyle(style32);

				headerCellRegPenICip4.setCellValue(drprICip5 == 0 ? "" : drprICip5 + "");
				headerCellRegPenICip4.setCellStyle(style32);

				headerCellRegPenICip5.setCellValue(drprICip2 == 0 ? "" : drprICip2 + "");
				headerCellRegPenICip5.setCellStyle(style32);

				headerCellRegPenICip6.setCellValue(drprICip == 0 ? "" : drprICip + "");
				headerCellRegPenICip6.setCellStyle(style32);

				headerCellRegPenICip7
						.setCellValue(drprICip15 + drprICip11 + drprICip7 + drprICip5 + drprICip2 + drprICip);
				headerCellRegPenICip7.setCellStyle(style32);

			}

			// Regulatory - Pending Remark's (IPRU) Subtype

//   				   					++prorow;

			int dRegpenICips15 = 0, dRegpenICips11 = 0, dRegpenICips7 = 0, dRegpenICips5 = 0, dRegpenICips2 = 0,
					dRegpenICips = 0;
			String remarkRegPenICipSub = "";

			for (int indx = 0; indx < remarkRegRemIcipruList.size(); indx++) {

				if (!remarkRegPenICipSub.equalsIgnoreCase(remarkRegRemIcipruList.get(indx).getFinalRemark())) {
					if ((remarkRegPenICipSub != null && !remarkRegPenICipSub.equals(""))) {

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

						headerCellRegPenOthip1.setCellValue(dRegpenICips15 == 0 ? "" : dRegpenICips15 + "");
						headerCellRegPenOthip1.setCellStyle(style31);

						headerCellRegPenOthip2.setCellValue(dRegpenICips11 == 0 ? "" : dRegpenICips11 + "");
						headerCellRegPenOthip2.setCellStyle(style31);

						headerCellRegPenOthip3.setCellValue(dRegpenICips7 == 0 ? "" : dRegpenICips7 + "");
						headerCellRegPenOthip3.setCellStyle(style31);

						headerCellRegPenOthip4.setCellValue(dRegpenICips5 == 0 ? "" : dRegpenICips5 + "");
						headerCellRegPenOthip4.setCellStyle(style31);

						headerCellRegPenOthip5.setCellValue(dRegpenICips2 == 0 ? "" : dRegpenICips2 + "");
						headerCellRegPenOthip5.setCellStyle(style31);

						headerCellRegPenOthip6.setCellValue(dRegpenICips == 0 ? "" : dRegpenICips + "");
						headerCellRegPenOthip6.setCellStyle(style31);

						headerCellRegPenOthip7.setCellValue(dRegpenICips15 + dRegpenICips11 + dRegpenICips7
								+ dRegpenICips5 + dRegpenICips2 + dRegpenICips);
						headerCellRegPenOthip7.setCellStyle(style31);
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
				} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenICips7 += remarkRegRemIcipruList.get(indx).getCount();
				} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenICips5 += remarkRegRemIcipruList.get(indx).getCount();
				} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenICips2 += remarkRegRemIcipruList.get(indx).getCount();
				} else if (remarkRegRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenICips += remarkRegRemIcipruList.get(indx).getCount();
				}
			}

			if (remarkRegPenICipSub != null && !remarkRegPenICipSub.equals("")) {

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

				headerCellRegPenOthip1.setCellValue(dRegpenICips15 == 0 ? "" : dRegpenICips15 + "");
				headerCellRegPenOthip1.setCellStyle(style31);

				headerCellRegPenOthip2.setCellValue(dRegpenICips11 == 0 ? "" : dRegpenICips11 + "");
				headerCellRegPenOthip2.setCellStyle(style31);

				headerCellRegPenOthip3.setCellValue(dRegpenICips7 == 0 ? "" : dRegpenICips7 + "");
				headerCellRegPenOthip3.setCellStyle(style31);

				headerCellRegPenOthip4.setCellValue(dRegpenICips5 == 0 ? "" : dRegpenICips5 + "");
				headerCellRegPenOthip4.setCellStyle(style31);

				headerCellRegPenOthip5.setCellValue(dRegpenICips2 == 0 ? "" : dRegpenICips2 + "");
				headerCellRegPenOthip5.setCellStyle(style31);

				headerCellRegPenOthip6.setCellValue(dRegpenICips == 0 ? "" : dRegpenICips + "");
				headerCellRegPenOthip6.setCellStyle(style31);

				headerCellRegPenOthip7.setCellValue(dRegpenICips15 + dRegpenICips11 + dRegpenICips7
						+ dRegpenICips5 + dRegpenICips2 + dRegpenICips);
				headerCellRegPenOthip7.setCellStyle(style31);

			}
		}
//   // ===========================================================================================================================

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
				} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					drpricdl7 += RegPenRemIcDGCLCount.get(indx).getCount();
				} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drpricdl5 += RegPenRemIcDGCLCount.get(indx).getCount();
				} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drpricdl2 += RegPenRemIcDGCLCount.get(indx).getCount();
				} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drpricdl += RegPenRemIcDGCLCount.get(indx).getCount();
				}

				headerCellRegPenDGCL.setCellValue(regPenRemDGCl);
				headerCellRegPenDGCL.setCellStyle(style32);

				headerCellRegPenDGCL1.setCellValue(drpricdl15 == 0 ? "" : drpricdl15 + "");
				headerCellRegPenDGCL1.setCellStyle(style32);

				headerCellRegPenDGCL2.setCellValue(drpricdl11 == 0 ? "" : drpricdl11 + "");
				headerCellRegPenDGCL2.setCellStyle(style32);

				headerCellRegPenDGCL3.setCellValue(drpricdl7 == 0 ? "" : drpricdl7 + "");
				headerCellRegPenDGCL3.setCellStyle(style32);

				headerCellRegPenDGCL4.setCellValue(drpricdl5 == 0 ? "" : drpricdl5 + "");
				headerCellRegPenDGCL4.setCellStyle(style32);

				headerCellRegPenDGCL5.setCellValue(drpricdl2 == 0 ? "" : drpricdl2 + "");
				headerCellRegPenDGCL5.setCellStyle(style32);

				headerCellRegPenDGCL6.setCellValue(drpricdl == 0 ? "" : drpricdl + "");
				headerCellRegPenDGCL6.setCellStyle(style32);

				headerCellRegPenDGCL7
						.setCellValue(drpricdl15 + drpricdl11 + drpricdl7 + drpricdl5 + drpricdl2 + drpricdl);
				headerCellRegPenDGCL7.setCellStyle(style32);

//	   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
//	   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

			}

			// Regulatory - Pending Remark's ICICC Channel(DGCL) Subtype

//	   					++prorow;

			int dRegpenIcDGCLs15 = 0, dRegpenIcDGCLs11 = 0, dRegpenIcDGCLs7 = 0, dRegpenIcDGCLs5 = 0,
					dRegpenIcDGCLs2 = 0, dRegpenIcDGCLs = 0;
			String regPenRemIcDGCL = "";

			for (int indx = 0; indx < RegPenRemIcDGCLList.size(); indx++) {

				if (!regPenRemIcDGCL.equalsIgnoreCase(RegPenRemIcDGCLList.get(indx).getFinalRemark())) {
					if ((regPenRemIcDGCL != null && !regPenRemIcDGCL.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenDGCLSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenICDGCLSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenICDGCLSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenICDGCLSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenICDGCLSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenICDGCLSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenICDGCLSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenICDGCLSub8 = rowHeadernros.createCell(7);

						headerCellRegPenDGCLSub1.setCellValue(regPenRemIcDGCL);
						headerCellRegPenDGCLSub1.setCellStyle(style31);

						headerCellRegPenICDGCLSub2.setCellValue(dRegpenIcDGCLs15 == 0 ? "" : dRegpenIcDGCLs15 + "");
						headerCellRegPenICDGCLSub2.setCellStyle(style31);

						headerCellRegPenICDGCLSub3.setCellValue(dRegpenIcDGCLs11 == 0 ? "" : dRegpenIcDGCLs11 + "");
						headerCellRegPenICDGCLSub3.setCellStyle(style31);

						headerCellRegPenICDGCLSub4.setCellValue(dRegpenIcDGCLs7 == 0 ? "" : dRegpenIcDGCLs7 + "");
						headerCellRegPenICDGCLSub4.setCellStyle(style31);

						headerCellRegPenICDGCLSub5.setCellValue(dRegpenIcDGCLs5 == 0 ? "" : dRegpenIcDGCLs5 + "");
						headerCellRegPenICDGCLSub5.setCellStyle(style31);

						headerCellRegPenICDGCLSub6.setCellValue(dRegpenIcDGCLs2 == 0 ? "" : dRegpenIcDGCLs2 + "");
						headerCellRegPenICDGCLSub6.setCellStyle(style31);

						headerCellRegPenICDGCLSub7.setCellValue(dRegpenIcDGCLs == 0 ? "" : dRegpenIcDGCLs + "");
						headerCellRegPenICDGCLSub7.setCellStyle(style31);

						headerCellRegPenICDGCLSub8.setCellValue(dRegpenIcDGCLs15 + dRegpenIcDGCLs11 + dRegpenIcDGCLs7
								+ dRegpenIcDGCLs5 + dRegpenIcDGCLs2 + dRegpenIcDGCLs);
						headerCellRegPenICDGCLSub8.setCellStyle(style31);
					}

					regPenRemIcDGCL = RegPenRemIcDGCLList.get(indx).getFinalRemark();

					dRegpenIcDGCLs15 = 0;
					dRegpenIcDGCLs11 = 0;
					dRegpenIcDGCLs7 = 0;
					dRegpenIcDGCLs5 = 0;
					dRegpenIcDGCLs2 = 0;
					dRegpenIcDGCLs = 0;

				}

//	   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//	   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

				if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					dRegpenIcDGCLs15 += RegPenRemIcDGCLList.get(indx).getCount();
				} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					dRegpenIcDGCLs11 += RegPenRemIcDGCLList.get(indx).getCount();
				} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenIcDGCLs7 += RegPenRemIcDGCLList.get(indx).getCount();
				} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenIcDGCLs5 += RegPenRemIcDGCLList.get(indx).getCount();
				} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenIcDGCLs2 += RegPenRemIcDGCLList.get(indx).getCount();
				} else if (RegPenRemIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenIcDGCLs += RegPenRemIcDGCLList.get(indx).getCount();
				}
			}

			if (regPenRemIcDGCL != null && !regPenRemIcDGCL.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenDGCLSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenICDGCLSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenICDGCLSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenICDGCLSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenICDGCLSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenICDGCLSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenICDGCLSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenICDGCLSub8 = rowHeadernros.createCell(7);

				headerCellRegPenDGCLSub1.setCellValue(regPenRemIcDGCL);
				headerCellRegPenDGCLSub1.setCellStyle(style31);

				headerCellRegPenICDGCLSub2.setCellValue(dRegpenIcDGCLs15 == 0 ? "" : dRegpenIcDGCLs15 + "");
				headerCellRegPenICDGCLSub2.setCellStyle(style31);

				headerCellRegPenICDGCLSub3.setCellValue(dRegpenIcDGCLs11 == 0 ? "" : dRegpenIcDGCLs11 + "");
				headerCellRegPenICDGCLSub3.setCellStyle(style31);

				headerCellRegPenICDGCLSub4.setCellValue(dRegpenIcDGCLs7 == 0 ? "" : dRegpenIcDGCLs7 + "");
				headerCellRegPenICDGCLSub4.setCellStyle(style31);

				headerCellRegPenICDGCLSub5.setCellValue(dRegpenIcDGCLs5 == 0 ? "" : dRegpenIcDGCLs5 + "");
				headerCellRegPenICDGCLSub5.setCellStyle(style31);

				headerCellRegPenICDGCLSub6.setCellValue(dRegpenIcDGCLs2 == 0 ? "" : dRegpenIcDGCLs2 + "");
				headerCellRegPenICDGCLSub6.setCellStyle(style31);

				headerCellRegPenICDGCLSub7.setCellValue(dRegpenIcDGCLs == 0 ? "" : dRegpenIcDGCLs + "");
				headerCellRegPenICDGCLSub7.setCellStyle(style31);

				headerCellRegPenICDGCLSub8.setCellValue(dRegpenIcDGCLs15 + dRegpenIcDGCLs11 + dRegpenIcDGCLs7
						+ dRegpenIcDGCLs5 + dRegpenIcDGCLs2 + dRegpenIcDGCLs);
				headerCellRegPenICDGCLSub8.setCellStyle(style31);

			}

		}
		// ===========================================================================================================================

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

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				droc7 += RegOthCount.get(indx).getCount();

			} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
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

		headerCellrot1.setCellValue(droc15 == 0 ? "" : droc15 + "");
		headerCellrot1.setCellStyle(style32);

		headerCellrot2.setCellValue(droc11 == 0 ? "" : droc11 + "");
		headerCellrot2.setCellStyle(style32);

		headerCellrot3.setCellValue(droc7 == 0 ? "" : droc7 + "");
		headerCellrot3.setCellStyle(style32);

		headerCellrot4.setCellValue(droc5 == 0 ? "" : droc5 + "");
		headerCellrot4.setCellStyle(style32);

		headerCellrot5.setCellValue(droc2 == 0 ? "" : droc2 + "");
		headerCellrot5.setCellStyle(style32);

		headerCellrot6.setCellValue(droc1 == 0 ? "" : droc1 + "");
		headerCellrot6.setCellStyle(style32);

		headerCellrot7.setCellValue(droc15 + droc11 + droc7 + droc5 + droc2 + droc1);
		headerCellrot7.setCellStyle(style32);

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

				headerCellRegPenOthPdMu.setCellValue(regPenRemOthPDMu);
				headerCellRegPenOthPdMu.setCellStyle(style32);

				headerCellRegPenOthPdMu1.setCellValue(drprothpm15 == 0 ? "" : drprothpm15 + "");
				headerCellRegPenOthPdMu1.setCellStyle(style32);

				headerCellRegPenOthPdMu2.setCellValue(drprothpm11 == 0 ? "" : drprothpm11 + "");
				headerCellRegPenOthPdMu2.setCellStyle(style32);

				headerCellRegPenOthPdMu3.setCellValue(drprothpm7 == 0 ? "" : drprothpm7 + "");
				headerCellRegPenOthPdMu3.setCellStyle(style32);

				headerCellRegPenOthPdMu4.setCellValue(drprothpm5 == 0 ? "" : drprothpm5 + "");
				headerCellRegPenOthPdMu4.setCellStyle(style32);

				headerCellRegPenOthPdMu5.setCellValue(drprothpm2 == 0 ? "" : drprothpm2 + "");
				headerCellRegPenOthPdMu5.setCellStyle(style32);

				headerCellRegPenOthPdMu6.setCellValue(drprothpm == 0 ? "" : drprothpm + "");
				headerCellRegPenOthPdMu6.setCellStyle(style32);

				headerCellRegPenOthPdMu7
						.setCellValue(drprothpm15 + drprothpm11 + drprothpm7 + drprothpm5 + drprothpm2 + drprothpm);
				headerCellRegPenOthPdMu7.setCellStyle(style32);

//   						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//   						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

				if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprothpm15 += RegPenRemOthPDMuCount.get(indx).getCount();
				} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprothpm11 += RegPenRemOthPDMuCount.get(indx).getCount();
				} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprothpm7 += RegPenRemOthPDMuCount.get(indx).getCount();
				} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprothpm5 += RegPenRemOthPDMuCount.get(indx).getCount();
				} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprothpm2 += RegPenRemOthPDMuCount.get(indx).getCount();
				} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprothpm += RegPenRemOthPDMuCount.get(indx).getCount();
				}
			}

			// Regulatory - Pending Remark's Other channel (PRODATA - MUMBAI) Subtype

//   					++prorow;

			int dRegpenothPDMUs15 = 0, dRegpenothPDMUs11 = 0, dRegpenothPDMUs7 = 0, dRegpenothPdMUs5 = 0,
					dRegpenothPDMUs2 = 0, dRegpenothPDMUs = 0;
			String remarkRegPenothPDMUSub = "";

			for (int indx = 0; indx < RegPenRemOthPDMuList.size(); indx++) {

				if (!remarkRegPenothPDMUSub.equalsIgnoreCase(RegPenRemOthPDMuList.get(indx).getFinalRemark())) {
					if ((remarkRegPenothPDMUSub != null && !remarkRegPenothPDMUSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthPDMUSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthPDMUSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthPDMUSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthPDMUSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthPDMUSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthPDMUSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthPDMUSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthPDMUSub8 = rowHeadernros.createCell(7);

						headerCellRegPenOthPDMUSub1.setCellValue(remarkRegPenothPDMUSub);
						headerCellRegPenOthPDMUSub1.setCellStyle(style31);

						headerCellRegPenOthPDMUSub2.setCellValue(dRegpenothPDMUs15 == 0 ? "" : dRegpenothPDMUs15 + "");
						headerCellRegPenOthPDMUSub2.setCellStyle(style31);

						headerCellRegPenOthPDMUSub3.setCellValue(dRegpenothPDMUs11 == 0 ? "" : dRegpenothPDMUs11 + "");
						headerCellRegPenOthPDMUSub3.setCellStyle(style31);

						headerCellRegPenOthPDMUSub4.setCellValue(dRegpenothPDMUs7 == 0 ? "" : dRegpenothPDMUs7 + "");
						headerCellRegPenOthPDMUSub4.setCellStyle(style31);

						headerCellRegPenOthPDMUSub5.setCellValue(dRegpenothPdMUs5 == 0 ? "" : dRegpenothPdMUs5 + "");
						headerCellRegPenOthPDMUSub5.setCellStyle(style31);

						headerCellRegPenOthPDMUSub6.setCellValue(dRegpenothPDMUs2 == 0 ? "" : dRegpenothPDMUs2 + "");
						headerCellRegPenOthPDMUSub6.setCellStyle(style31);

						headerCellRegPenOthPDMUSub7.setCellValue(dRegpenothPDMUs == 0 ? "" : dRegpenothPDMUs + "");
						headerCellRegPenOthPDMUSub7.setCellStyle(style31);

						headerCellRegPenOthPDMUSub8.setCellValue(dRegpenothPDMUs15 + dRegpenothPDMUs11
								+ dRegpenothPDMUs7 + dRegpenothPdMUs5 + dRegpenothPDMUs2 + dRegpenothPDMUs);
						headerCellRegPenOthPDMUSub8.setCellStyle(style31);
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
				} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenothPDMUs7 += RegPenRemOthPDMuList.get(indx).getCount();
				} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenothPdMUs5 += RegPenRemOthPDMuList.get(indx).getCount();
				} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenothPDMUs2 += RegPenRemOthPDMuList.get(indx).getCount();
				} else if (RegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenothPDMUs += RegPenRemOthPDMuList.get(indx).getCount();
				}
			}

			if (remarkRegPenothPDMUSub != null && !remarkRegPenothPDMUSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthPDMUSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthPDMUSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthPDMUSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthPDMUSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthPDMUSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthPDMUSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthPDMUSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthPDMUSub8 = rowHeadernros.createCell(7);

				headerCellRegPenOthPDMUSub1.setCellValue(remarkRegPenothPDMUSub);
				headerCellRegPenOthPDMUSub1.setCellStyle(style31);

				headerCellRegPenOthPDMUSub2.setCellValue(dRegpenothPDMUs15 == 0 ? "" : dRegpenothPDMUs15 + "");
				headerCellRegPenOthPDMUSub2.setCellStyle(style31);

				headerCellRegPenOthPDMUSub3.setCellValue(dRegpenothPDMUs11 == 0 ? "" : dRegpenothPDMUs11 + "");
				headerCellRegPenOthPDMUSub3.setCellStyle(style31);

				headerCellRegPenOthPDMUSub4.setCellValue(dRegpenothPDMUs7 == 0 ? "" : dRegpenothPDMUs7 + "");
				headerCellRegPenOthPDMUSub4.setCellStyle(style31);

				headerCellRegPenOthPDMUSub5.setCellValue(dRegpenothPdMUs5 == 0 ? "" : dRegpenothPdMUs5 + "");
				headerCellRegPenOthPDMUSub5.setCellStyle(style31);

				headerCellRegPenOthPDMUSub6.setCellValue(dRegpenothPDMUs2 == 0 ? "" : dRegpenothPDMUs2 + "");
				headerCellRegPenOthPDMUSub6.setCellStyle(style31);

				headerCellRegPenOthPDMUSub7.setCellValue(dRegpenothPDMUs == 0 ? "" : dRegpenothPDMUs + "");
				headerCellRegPenOthPDMUSub7.setCellStyle(style31);

				headerCellRegPenOthPDMUSub8.setCellValue(dRegpenothPDMUs15 + dRegpenothPDMUs11 + dRegpenothPDMUs7
						+ dRegpenothPdMUs5 + dRegpenothPDMUs2 + dRegpenothPDMUs);
				headerCellRegPenOthPDMUSub8.setCellStyle(style31);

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

				headerCellRegPenOthPDCh.setCellValue(regPenRemOthPDCh);
				headerCellRegPenOthPDCh.setCellStyle(style32);

				headerCellRegPenOthPDCh1.setCellValue(drprothpc15 == 0 ? "" : drprothpc15 + "");
				headerCellRegPenOthPDCh1.setCellStyle(style32);

				headerCellRegPenOthPDCh2.setCellValue(drprothpc11 == 0 ? "" : drprothpc11 + "");
				headerCellRegPenOthPDCh2.setCellStyle(style32);

				headerCellRegPenOthPDCh3.setCellValue(drprothpc7 == 0 ? "" : drprothpc7 + "");
				headerCellRegPenOthPDCh3.setCellStyle(style32);

				headerCellRegPenOthPDCh4.setCellValue(drprothpc5 == 0 ? "" : drprothpc5 + "");
				headerCellRegPenOthPDCh4.setCellStyle(style32);

				headerCellRegPenOthPDCh5.setCellValue(drprothpc2 == 0 ? "" : drprothpc2 + "");
				headerCellRegPenOthPDCh5.setCellStyle(style32);

				headerCellRegPenOthPDCh6.setCellValue(drprothpc == 0 ? "" : drprothpc + "");
				headerCellRegPenOthPDCh6.setCellStyle(style32);

				headerCellRegPenOthPDCh7
						.setCellValue(drprothpc15 + drprothpc11 + drprothpc7 + drprothpc5 + drprothpc2 + drprothpc);
				headerCellRegPenOthPDCh7.setCellStyle(style32);

//   								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
//   								 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());

				if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprothpc15 += RegPenRemOthPDCHCount.get(indx).getCount();
				} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprothpc11 += RegPenRemOthPDCHCount.get(indx).getCount();
				} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprothpc7 += RegPenRemOthPDCHCount.get(indx).getCount();
				} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprothpc5 += RegPenRemOthPDCHCount.get(indx).getCount();
				} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprothpc2 += RegPenRemOthPDCHCount.get(indx).getCount();
				} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprothpc += RegPenRemOthPDCHCount.get(indx).getCount();
				}
			}

			// Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

//   					++prorow;

			int dRegpenOthPDCHs15 = 0, dRegpenOthPDCHs11 = 0, dRegpenOthPDCHs7 = 0, dRegpenOthPDCHs5 = 0,
					dRegpenOthPDCHs2 = 0, dRegpenOthPDCHs = 0;
			String remarkRegPenOthproCheSub = "";

			for (int indx = 0; indx < RegPenRemOthPDChList.size(); indx++) {

				if (!remarkRegPenOthproCheSub.equalsIgnoreCase(RegPenRemOthPDChList.get(indx).getFinalRemark())) {
					if ((remarkRegPenOthproCheSub != null && !remarkRegPenOthproCheSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

						headerCellRegPenOthPDCHSub1.setCellValue(remarkRegPenOthproCheSub);
						headerCellRegPenOthPDCHSub1.setCellStyle(style31);

						headerCellRegPenOthPDCHSub2.setCellValue(dRegpenOthPDCHs15 == 0 ? "" : dRegpenOthPDCHs15 + "");
						headerCellRegPenOthPDCHSub2.setCellStyle(style31);

						headerCellRegPenOthPDCHSub3.setCellValue(dRegpenOthPDCHs11 == 0 ? "" : dRegpenOthPDCHs11 + "");
						headerCellRegPenOthPDCHSub3.setCellStyle(style31);

						headerCellRegPenOthPDCHSub4.setCellValue(dRegpenOthPDCHs7 == 0 ? "" : dRegpenOthPDCHs7 + "");
						headerCellRegPenOthPDCHSub4.setCellStyle(style31);

						headerCellRegPenOthPDCHSub5.setCellValue(dRegpenOthPDCHs5 == 0 ? "" : dRegpenOthPDCHs5 + "");
						headerCellRegPenOthPDCHSub5.setCellStyle(style31);

						headerCellRegPenOthPDCHSub6.setCellValue(dRegpenOthPDCHs2 == 0 ? "" : dRegpenOthPDCHs2 + "");
						headerCellRegPenOthPDCHSub6.setCellStyle(style31);

						headerCellRegPenOthPDCHSub7.setCellValue(dRegpenOthPDCHs == 0 ? "" : dRegpenOthPDCHs + "");
						headerCellRegPenOthPDCHSub7.setCellStyle(style31);

						headerCellRegPenOthPDCHSub8.setCellValue(dRegpenOthPDCHs15 + dRegpenOthPDCHs11
								+ dRegpenOthPDCHs7 + dRegpenOthPDCHs5 + dRegpenOthPDCHs2 + dRegpenOthPDCHs);
						headerCellRegPenOthPDCHSub8.setCellStyle(style31);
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
				} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenOthPDCHs7 += RegPenRemOthPDChList.get(indx).getCount();
				} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenOthPDCHs5 += RegPenRemOthPDChList.get(indx).getCount();
				} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenOthPDCHs2 += RegPenRemOthPDChList.get(indx).getCount();
				} else if (RegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenOthPDCHs += RegPenRemOthPDChList.get(indx).getCount();
				}
			}

			if (remarkRegPenOthproCheSub != null && !remarkRegPenOthproCheSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenOthPDCHSub1.setCellValue(remarkRegPenOthproCheSub);
				headerCellRegPenOthPDCHSub1.setCellStyle(style31);

				headerCellRegPenOthPDCHSub2.setCellValue(dRegpenOthPDCHs15 == 0 ? "" : dRegpenOthPDCHs15 + "");
				headerCellRegPenOthPDCHSub2.setCellStyle(style31);

				headerCellRegPenOthPDCHSub3.setCellValue(dRegpenOthPDCHs11 == 0 ? "" : dRegpenOthPDCHs11 + "");
				headerCellRegPenOthPDCHSub3.setCellStyle(style31);

				headerCellRegPenOthPDCHSub4.setCellValue(dRegpenOthPDCHs7 == 0 ? "" : dRegpenOthPDCHs7 + "");
				headerCellRegPenOthPDCHSub4.setCellStyle(style31);

				headerCellRegPenOthPDCHSub5.setCellValue(dRegpenOthPDCHs5 == 0 ? "" : dRegpenOthPDCHs5 + "");
				headerCellRegPenOthPDCHSub5.setCellStyle(style31);

				headerCellRegPenOthPDCHSub6.setCellValue(dRegpenOthPDCHs2 == 0 ? "" : dRegpenOthPDCHs2 + "");
				headerCellRegPenOthPDCHSub6.setCellStyle(style31);

				headerCellRegPenOthPDCHSub7.setCellValue(dRegpenOthPDCHs == 0 ? "" : dRegpenOthPDCHs + "");
				headerCellRegPenOthPDCHSub7.setCellStyle(style31);

				headerCellRegPenOthPDCHSub8.setCellValue(dRegpenOthPDCHs15 + dRegpenOthPDCHs11 + dRegpenOthPDCHs7
						+ dRegpenOthPDCHs5 + dRegpenOthPDCHs2 + dRegpenOthPDCHs);
				headerCellRegPenOthPDCHSub8.setCellStyle(style31);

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

				headerCellRegPenDGCL.setCellValue(regPenRemOthDGCl);
				headerCellRegPenDGCL.setCellStyle(style32);

				headerCellRegPenDGCL1.setCellValue(drprOthdl15 == 0 ? "" : drprOthdl15 + "");
				headerCellRegPenDGCL1.setCellStyle(style32);

				headerCellRegPenDGCL2.setCellValue(drprOthdl11 == 0 ? "" : drprOthdl11 + "");
				headerCellRegPenDGCL2.setCellStyle(style32);

				headerCellRegPenDGCL3.setCellValue(drprOthdl7 == 0 ? "" : drprOthdl7 + "");
				headerCellRegPenDGCL3.setCellStyle(style32);

				headerCellRegPenDGCL4.setCellValue(drprOthdl5 == 0 ? "" : drprOthdl5 + "");
				headerCellRegPenDGCL4.setCellStyle(style32);

				headerCellRegPenDGCL5.setCellValue(drprOthdl2 == 0 ? "" : drprOthdl2 + "");
				headerCellRegPenDGCL5.setCellStyle(style32);

				headerCellRegPenDGCL6.setCellValue(drprOthdl == 0 ? "" : drprOthdl + "");
				headerCellRegPenDGCL6.setCellStyle(style32);

				headerCellRegPenDGCL7
						.setCellValue(drprOthdl15 + drprOthdl11 + drprOthdl7 + drprOthdl5 + drprOthdl2 + drprOthdl);
				headerCellRegPenDGCL7.setCellStyle(style32);

//   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
//   								 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());

				if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprOthdl15 += RegPenRemOthDGCLCount.get(indx).getCount();
				} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprOthdl11 += RegPenRemOthDGCLCount.get(indx).getCount();
				} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprOthdl7 += RegPenRemOthDGCLCount.get(indx).getCount();
				} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprOthdl5 += RegPenRemOthDGCLCount.get(indx).getCount();
				} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprOthdl2 += RegPenRemOthDGCLCount.get(indx).getCount();
				} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprOthdl += RegPenRemOthDGCLCount.get(indx).getCount();
				}
			}

//   					++prorow;

			// Regulatory - Pending Remark's Other Channel(DGCL) Subtype

			int dRegpenOthDGCLs15 = 0, dRegpenOthDGCLs11 = 0, dRegpenOthDGCLs7 = 0, dRegpenOthDGCLs5 = 0,
					dRegpenOthDGCLs2 = 0, dRegpenOthDGCLs = 0;
			String regPenRemOthDGCL = "";

			for (int indx = 0; indx < RegPenRemOthDGCLList.size(); indx++) {

				if (!regPenRemOthDGCL.equalsIgnoreCase(RegPenRemOthDGCLList.get(indx).getFinalRemark())) {
					if ((regPenRemOthDGCL != null && !regPenRemOthDGCL.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

						headerCellRegPenOthDGCLSub1.setCellValue(regPenRemOthDGCL);
						headerCellRegPenOthDGCLSub1.setCellStyle(style31);

						headerCellRegPenOthDGCLSub2.setCellValue(dRegpenOthDGCLs15 == 0 ? "" : dRegpenOthDGCLs15 + "");
						headerCellRegPenOthDGCLSub2.setCellStyle(style31);

						headerCellRegPenOthDGCLSub3.setCellValue(dRegpenOthDGCLs11 == 0 ? "" : dRegpenOthDGCLs11 + "");
						headerCellRegPenOthDGCLSub3.setCellStyle(style31);

						headerCellRegPenOthDGCLSub4.setCellValue(dRegpenOthDGCLs7 == 0 ? "" : dRegpenOthDGCLs7 + "");
						headerCellRegPenOthDGCLSub4.setCellStyle(style31);

						headerCellRegPenOthDGCLSub5.setCellValue(dRegpenOthDGCLs5 == 0 ? "" : dRegpenOthDGCLs5 + "");
						headerCellRegPenOthDGCLSub5.setCellStyle(style31);

						headerCellRegPenOthDGCLSub6.setCellValue(dRegpenOthDGCLs2 == 0 ? "" : dRegpenOthDGCLs2 + "");
						headerCellRegPenOthDGCLSub6.setCellStyle(style31);

						headerCellRegPenOthDGCLSub7.setCellValue(dRegpenOthDGCLs == 0 ? "" : dRegpenOthDGCLs + "");
						headerCellRegPenOthDGCLSub7.setCellStyle(style31);

						headerCellRegPenOthDGCLSub8.setCellValue(dRegpenOthDGCLs15 + dRegpenOthDGCLs11
								+ dRegpenOthDGCLs7 + dRegpenOthDGCLs5 + dRegpenOthDGCLs2 + dRegpenOthDGCLs);
						headerCellRegPenOthDGCLSub8.setCellStyle(style31);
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
				} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenOthDGCLs7 += RegPenRemOthDGCLList.get(indx).getCount();
				} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenOthDGCLs5 += RegPenRemOthDGCLList.get(indx).getCount();
				} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenOthDGCLs2 += RegPenRemOthDGCLList.get(indx).getCount();
				} else if (RegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenOthDGCLs += RegPenRemOthDGCLList.get(indx).getCount();
				}
			}

			if (regPenRemOthDGCL != null && !regPenRemOthDGCL.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

				headerCellRegPenOthDGCLSub1.setCellValue(regPenRemOthDGCL);
				headerCellRegPenOthDGCLSub1.setCellStyle(style31);

				headerCellRegPenOthDGCLSub2.setCellValue(dRegpenOthDGCLs15 == 0 ? "" : dRegpenOthDGCLs15 + "");
				headerCellRegPenOthDGCLSub2.setCellStyle(style31);

				headerCellRegPenOthDGCLSub3.setCellValue(dRegpenOthDGCLs11 == 0 ? "" : dRegpenOthDGCLs11 + "");
				headerCellRegPenOthDGCLSub3.setCellStyle(style31);

				headerCellRegPenOthDGCLSub4.setCellValue(dRegpenOthDGCLs7 == 0 ? "" : dRegpenOthDGCLs7 + "");
				headerCellRegPenOthDGCLSub4.setCellStyle(style31);

				headerCellRegPenOthDGCLSub5.setCellValue(dRegpenOthDGCLs5 == 0 ? "" : dRegpenOthDGCLs5 + "");
				headerCellRegPenOthDGCLSub5.setCellStyle(style31);

				headerCellRegPenOthDGCLSub6.setCellValue(dRegpenOthDGCLs2 == 0 ? "" : dRegpenOthDGCLs2 + "");
				headerCellRegPenOthDGCLSub6.setCellStyle(style31);

				headerCellRegPenOthDGCLSub7.setCellValue(dRegpenOthDGCLs == 0 ? "" : dRegpenOthDGCLs + "");
				headerCellRegPenOthDGCLSub7.setCellStyle(style31);

				headerCellRegPenOthDGCLSub8.setCellValue(dRegpenOthDGCLs15 + dRegpenOthDGCLs11 + dRegpenOthDGCLs7
						+ dRegpenOthDGCLs5 + dRegpenOthDGCLs2 + dRegpenOthDGCLs);
				headerCellRegPenOthDGCLSub8.setCellStyle(style31);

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

				headerCellRegPenOthCMCh.setCellValue(regPenRemOthCMCh);
				headerCellRegPenOthCMCh.setCellStyle(style32);

				headerCellRegPenOthCMCh1.setCellValue(drprOthcc15 == 0 ? "" : drprOthcc15 + "");
				headerCellRegPenOthCMCh1.setCellStyle(style32);

				headerCellRegPenOthCMCh2.setCellValue(drprOthcc11 == 0 ? "" : drprOthcc11 + "");
				headerCellRegPenOthCMCh2.setCellStyle(style32);

				headerCellRegPenOthCMCh3.setCellValue(drprOthcc7 == 0 ? "" : drprOthcc7 + "");
				headerCellRegPenOthCMCh3.setCellStyle(style32);

				headerCellRegPenOthCMCh4.setCellValue(drprOthcc5 == 0 ? "" : drprOthcc5 + "");
				headerCellRegPenOthCMCh4.setCellStyle(style32);

				headerCellRegPenOthCMCh5.setCellValue(drprOthcc2 == 0 ? "" : drprOthcc2 + "");
				headerCellRegPenOthCMCh5.setCellStyle(style32);

				headerCellRegPenOthCMCh6.setCellValue(drprOthcc == 0 ? "" : drprOthcc + "");
				headerCellRegPenOthCMCh6.setCellStyle(style32);

				headerCellRegPenOthCMCh7
						.setCellValue(drprOthcc15 + drprOthcc11 + drprOthcc7 + drprOthcc5 + drprOthcc2 + drprOthcc);
				headerCellRegPenOthCMCh7.setCellStyle(style32);

//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

				if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
					drprOthcc15 += RegPenRemOthCACHCount.get(indx).getCount();
				} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
					drprOthcc11 += RegPenRemOthCACHCount.get(indx).getCount();
				} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
					drprOthcc7 += RegPenRemOthCACHCount.get(indx).getCount();
				} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprOthcc5 += RegPenRemOthCACHCount.get(indx).getCount();
				} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprOthcc2 += RegPenRemOthCACHCount.get(indx).getCount();
				} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprOthcc += RegPenRemOthCACHCount.get(indx).getCount();
				}
			}

			// Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

//   					++prorow;

			int dRegpenOthCACHs15 = 0, dRegpenOthCACHs11 = 0, dRegpenOthCACHs7 = 0, dRegpenOthCACHs5 = 0,
					dRegpenOthCACHs2 = 0, dRegpenOthCACHs = 0;
			String remarkRegPenOthCamsCheSub = "";

			for (int indx = 0; indx < RegPenRemOthCAChList.size(); indx++) {

				if (!remarkRegPenOthCamsCheSub.equalsIgnoreCase(RegPenRemOthCAChList.get(indx).getFinalRemark())) {
					if ((remarkRegPenOthCamsCheSub != null && !remarkRegPenOthCamsCheSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthCACHSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthCACHSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthCACHSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthCACHSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthCACHSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthCACHSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthCACHSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthCACHSub8 = rowHeadernros.createCell(7);

						headerCellRegPenOthCACHSub1.setCellValue(remarkRegPenOthCamsCheSub);
						headerCellRegPenOthCACHSub1.setCellStyle(style31);

						headerCellRegPenOthCACHSub2.setCellValue(dRegpenOthCACHs15 == 0 ? "" : dRegpenOthCACHs15 + "");
						headerCellRegPenOthCACHSub2.setCellStyle(style31);

						headerCellRegPenOthCACHSub3.setCellValue(dRegpenOthCACHs11 == 0 ? "" : dRegpenOthCACHs11 + "");
						headerCellRegPenOthCACHSub3.setCellStyle(style31);

						headerCellRegPenOthCACHSub4.setCellValue(dRegpenOthCACHs7 == 0 ? "" : dRegpenOthCACHs7 + "");
						headerCellRegPenOthCACHSub4.setCellStyle(style31);

						headerCellRegPenOthCACHSub5.setCellValue(dRegpenOthCACHs5 == 0 ? "" : dRegpenOthCACHs5 + "");
						headerCellRegPenOthCACHSub5.setCellStyle(style31);

						headerCellRegPenOthCACHSub6.setCellValue(dRegpenOthCACHs2 == 0 ? "" : dRegpenOthCACHs2 + "");
						headerCellRegPenOthCACHSub6.setCellStyle(style31);

						headerCellRegPenOthCACHSub7.setCellValue(dRegpenOthCACHs == 0 ? "" : dRegpenOthCACHs + "");
						headerCellRegPenOthCACHSub7.setCellStyle(style31);

						headerCellRegPenOthCACHSub8.setCellValue(dRegpenOthCACHs15 + dRegpenOthCACHs11
								+ dRegpenOthCACHs7 + dRegpenOthCACHs5 + dRegpenOthCACHs2 + dRegpenOthCACHs);
						headerCellRegPenOthCACHSub8.setCellStyle(style31);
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
				} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenOthCACHs7 += RegPenRemOthCAChList.get(indx).getCount();
				} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenOthCACHs5 += RegPenRemOthCAChList.get(indx).getCount();
				} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenOthCACHs2 += RegPenRemOthCAChList.get(indx).getCount();
				} else if (RegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenOthCACHs += RegPenRemOthCAChList.get(indx).getCount();
				}
			}

			if (remarkRegPenOthCamsCheSub != null && !remarkRegPenOthCamsCheSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthCACHSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthCACHSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthCACHSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthCACHSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthCACHSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthCACHSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthCACHSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthCACHSub8 = rowHeadernros.createCell(7);

				headerCellRegPenOthCACHSub1.setCellValue(remarkRegPenOthCamsCheSub);
				headerCellRegPenOthCACHSub1.setCellStyle(style31);

				headerCellRegPenOthCACHSub2.setCellValue(dRegpenOthCACHs15 == 0 ? "" : dRegpenOthCACHs15 + "");
				headerCellRegPenOthCACHSub2.setCellStyle(style31);

				headerCellRegPenOthCACHSub3.setCellValue(dRegpenOthCACHs11 == 0 ? "" : dRegpenOthCACHs11 + "");
				headerCellRegPenOthCACHSub3.setCellStyle(style31);

				headerCellRegPenOthCACHSub4.setCellValue(dRegpenOthCACHs7 == 0 ? "" : dRegpenOthCACHs7 + "");
				headerCellRegPenOthCACHSub4.setCellStyle(style31);

				headerCellRegPenOthCACHSub5.setCellValue(dRegpenOthCACHs5 == 0 ? "" : dRegpenOthCACHs5 + "");
				headerCellRegPenOthCACHSub5.setCellStyle(style31);

				headerCellRegPenOthCACHSub6.setCellValue(dRegpenOthCACHs2 == 0 ? "" : dRegpenOthCACHs2 + "");
				headerCellRegPenOthCACHSub6.setCellStyle(style31);

				headerCellRegPenOthCACHSub7.setCellValue(dRegpenOthCACHs == 0 ? "" : dRegpenOthCACHs + "");
				headerCellRegPenOthCACHSub7.setCellStyle(style31);

				headerCellRegPenOthCACHSub8.setCellValue(dRegpenOthCACHs15 + dRegpenOthCACHs11 + dRegpenOthCACHs7
						+ dRegpenOthCACHs5 + dRegpenOthCACHs2 + dRegpenOthCACHs);
				headerCellRegPenOthCACHSub8.setCellStyle(style31);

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
				} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					drprOthcm7 += RegPenRemOthCAMUCount.get(indx).getCount();
				} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprOthcm5 += RegPenRemOthCAMUCount.get(indx).getCount();
				} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprOthcm2 += RegPenRemOthCAMUCount.get(indx).getCount();
				} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprOthcm += RegPenRemOthCAMUCount.get(indx).getCount();
				}

				headerCellRegPenOthCMMu.setCellValue(regPenRemOthCMMu);
				headerCellRegPenOthCMMu.setCellStyle(style32);

				headerCellRegPenOthCMMu1.setCellValue(drprOthcm15 == 0 ? "" : drprOthcm15 + "");
				headerCellRegPenOthCMMu1.setCellStyle(style32);

				headerCellRegPenOthCMMu2.setCellValue(drprOthcm11 == 0 ? "" : drprOthcm11 + "");
				headerCellRegPenOthCMMu2.setCellStyle(style32);

				headerCellRegPenOthCMMu3.setCellValue(drprOthcm7 == 0 ? "" : drprOthcm7 + "");
				headerCellRegPenOthCMMu3.setCellStyle(style32);

				headerCellRegPenOthCMMu4.setCellValue(drprOthcm5 == 0 ? "" : drprOthcm5 + "");
				headerCellRegPenOthCMMu4.setCellStyle(style32);

				headerCellRegPenOthCMMu5.setCellValue(drprOthcm2 == 0 ? "" : drprOthcm2 + "");
				headerCellRegPenOthCMMu5.setCellStyle(style32);

				headerCellRegPenOthCMMu6.setCellValue(drprOthcm == 0 ? "" : drprOthcm + "");
				headerCellRegPenOthCMMu6.setCellStyle(style32);

				headerCellRegPenOthCMMu7
						.setCellValue(drprOthcm15 + drprOthcm11 + drprOthcm7 + drprOthcm5 + drprOthcm2 + drprOthcm);
				headerCellRegPenOthCMMu7.setCellStyle(style32);

//   						

			}

			// Regulatory - Pending Remark's (CAMS - Mumbai) Subtype

			int dRegpenOthCAMUs15 = 0, dRegpenOthCAMUs11 = 0, dRegpenOthCAMUs7 = 0, dRegpenOthCAMUs5 = 0,
					dRegpenOthCAMUs2 = 0, dRegpenOthCAMUs = 0;
			String remarkRegPenOthCamsMUSub = "";

//   					++prorow;

			for (int indx = 0; indx < RegPenRemOthCAMUList.size(); indx++) {

				if (!remarkRegPenOthCamsMUSub.equalsIgnoreCase(RegPenRemOthCAMUList.get(indx).getFinalRemark())) {
					if ((remarkRegPenOthCamsMUSub != null && !remarkRegPenOthCamsMUSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

						headerCellRegPenOthCAMUSub1.setCellValue(remarkRegPenOthCamsMUSub);
						headerCellRegPenOthCAMUSub1.setCellStyle(style31);

						headerCellRegPenOthCAMUSub2.setCellValue(dRegpenOthCAMUs15 == 0 ? "" : dRegpenOthCAMUs15 + "");
						headerCellRegPenOthCAMUSub2.setCellStyle(style31);

						headerCellRegPenOthCAMUSub3.setCellValue(dRegpenOthCAMUs11 == 0 ? "" : dRegpenOthCAMUs11 + "");
						headerCellRegPenOthCAMUSub3.setCellStyle(style31);

						headerCellRegPenOthCAMUSub4.setCellValue(dRegpenOthCAMUs7 == 0 ? "" : dRegpenOthCAMUs7 + "");
						headerCellRegPenOthCAMUSub4.setCellStyle(style31);

						headerCellRegPenOthCAMUSub5.setCellValue(dRegpenOthCAMUs5 == 0 ? "" : dRegpenOthCAMUs5 + "");
						headerCellRegPenOthCAMUSub5.setCellStyle(style31);

						headerCellRegPenOthCAMUSub6.setCellValue(dRegpenOthCAMUs2 == 0 ? "" : dRegpenOthCAMUs2 + "");
						headerCellRegPenOthCAMUSub6.setCellStyle(style31);

						headerCellRegPenOthCAMUSub7.setCellValue(dRegpenOthCAMUs == 0 ? "" : dRegpenOthCAMUs + "");
						headerCellRegPenOthCAMUSub7.setCellStyle(style31);

						headerCellRegPenOthCAMUSub8.setCellValue(dRegpenOthCAMUs15 + dRegpenOthCAMUs11
								+ dRegpenOthCAMUs7 + dRegpenOthCAMUs5 + dRegpenOthCAMUs2 + dRegpenOthCAMUs);
						headerCellRegPenOthCAMUSub8.setCellStyle(style31);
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
				} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenOthCAMUs7 += RegPenRemOthCAMUList.get(indx).getCount();
				} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenOthCAMUs5 += RegPenRemOthCAMUList.get(indx).getCount();
				} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenOthCAMUs2 += RegPenRemOthCAMUList.get(indx).getCount();
				} else if (RegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenOthCAMUs += RegPenRemOthCAMUList.get(indx).getCount();
				}
			}

			if (remarkRegPenOthCamsMUSub != null && !remarkRegPenOthCamsMUSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

				headerCellRegPenOthCAMUSub1.setCellValue(remarkRegPenOthCamsMUSub);
				headerCellRegPenOthCAMUSub1.setCellStyle(style31);

				headerCellRegPenOthCAMUSub2.setCellValue(dRegpenOthCAMUs15 == 0 ? "" : dRegpenOthCAMUs15 + "");
				headerCellRegPenOthCAMUSub2.setCellStyle(style31);

				headerCellRegPenOthCAMUSub3.setCellValue(dRegpenOthCAMUs11 == 0 ? "" : dRegpenOthCAMUs11 + "");
				headerCellRegPenOthCAMUSub3.setCellStyle(style31);

				headerCellRegPenOthCAMUSub4.setCellValue(dRegpenOthCAMUs7 == 0 ? "" : dRegpenOthCAMUs7 + "");
				headerCellRegPenOthCAMUSub4.setCellStyle(style31);

				headerCellRegPenOthCAMUSub5.setCellValue(dRegpenOthCAMUs5 == 0 ? "" : dRegpenOthCAMUs5 + "");
				headerCellRegPenOthCAMUSub5.setCellStyle(style31);

				headerCellRegPenOthCAMUSub6.setCellValue(dRegpenOthCAMUs2 == 0 ? "" : dRegpenOthCAMUs2 + "");
				headerCellRegPenOthCAMUSub6.setCellStyle(style31);

				headerCellRegPenOthCAMUSub7.setCellValue(dRegpenOthCAMUs == 0 ? "" : dRegpenOthCAMUs + "");
				headerCellRegPenOthCAMUSub7.setCellStyle(style31);

				headerCellRegPenOthCAMUSub8.setCellValue(dRegpenOthCAMUs15 + dRegpenOthCAMUs11 + dRegpenOthCAMUs7
						+ dRegpenOthCAMUs5 + dRegpenOthCAMUs2 + dRegpenOthCAMUs);
				headerCellRegPenOthCAMUSub8.setCellStyle(style31);

			}
		}

//   			// ===========================================================================================================================
		//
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
				} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {

					drprOthip7 += RegPenRemOthIPRUCount.get(indx).getCount();
				} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					drprOthip5 += RegPenRemOthIPRUCount.get(indx).getCount();
				} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					drprOthip2 += RegPenRemOthIPRUCount.get(indx).getCount();
				} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					drprOthip += RegPenRemOthIPRUCount.get(indx).getCount();
				}

				headerCellRegPenOthip.setCellValue(regPenRemOthip);
				headerCellRegPenOthip.setCellStyle(style32);

				headerCellRegPenOthip1.setCellValue(drprOthip15 == 0 ? "" : drprOthip15 + "");
				headerCellRegPenOthip1.setCellStyle(style32);

				headerCellRegPenOthip2.setCellValue(drprOthip11 == 0 ? "" : drprOthip11 + "");
				headerCellRegPenOthip2.setCellStyle(style32);

				headerCellRegPenOthip3.setCellValue(drprOthip7 == 0 ? "" : drprOthip7 + "");
				headerCellRegPenOthip3.setCellStyle(style32);

				headerCellRegPenOthip4.setCellValue(drprOthip5 == 0 ? "" : drprOthip5 + "");
				headerCellRegPenOthip4.setCellStyle(style32);

				headerCellRegPenOthip5.setCellValue(drprOthip2 == 0 ? "" : drprOthip2 + "");
				headerCellRegPenOthip5.setCellStyle(style32);

				headerCellRegPenOthip6.setCellValue(drprOthip == 0 ? "" : drprOthip + "");
				headerCellRegPenOthip6.setCellStyle(style32);

				headerCellRegPenOthip7
						.setCellValue(drprOthip15 + drprOthip11 + drprOthip7 + drprOthip5 + drprOthip2 + drprOthip);
				headerCellRegPenOthip7.setCellStyle(style32);

			}

			// Regulatory - Pending Remark's (IPRU) Subtype

//   					++prorow;

			int dRegpenOthips15 = 0, dRegpenOthips11 = 0, dRegpenOthips7 = 0, dRegpenOthips5 = 0, dRegpenOthips2 = 0,
					dRegpenOthips = 0;
			String remarkRegPenOthipSub = "";

			for (int indx = 0; indx < remarkRegPenOthipruList.size(); indx++) {

				if (!remarkRegPenOthipSub.equalsIgnoreCase(remarkRegPenOthipruList.get(indx).getFinalRemark())) {
					if ((remarkRegPenOthipSub != null && !remarkRegPenOthipSub.equals(""))) {

						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
						XSSFCell headerCellRegPenOthip = rowHeadernros.createCell(0);
						XSSFCell headerCellRegPenOthip1 = rowHeadernros.createCell(1);
						XSSFCell headerCellRegPenOthip2 = rowHeadernros.createCell(2);
						XSSFCell headerCellRegPenOthip3 = rowHeadernros.createCell(3);
						XSSFCell headerCellRegPenOthip4 = rowHeadernros.createCell(4);
						XSSFCell headerCellRegPenOthip5 = rowHeadernros.createCell(5);
						XSSFCell headerCellRegPenOthip6 = rowHeadernros.createCell(6);
						XSSFCell headerCellRegPenOthip7 = rowHeadernros.createCell(7);

						headerCellRegPenOthip.setCellValue(remarkRegPenOthipSub);
						headerCellRegPenOthip.setCellStyle(style31);

						headerCellRegPenOthip1.setCellValue(dRegpenOthips15 == 0 ? "" : dRegpenOthips15 + "");
						headerCellRegPenOthip1.setCellStyle(style31);

						headerCellRegPenOthip2.setCellValue(dRegpenOthips11 == 0 ? "" : dRegpenOthips11 + "");
						headerCellRegPenOthip2.setCellStyle(style31);

						headerCellRegPenOthip3.setCellValue(dRegpenOthips7 == 0 ? "" : dRegpenOthips7 + "");
						headerCellRegPenOthip3.setCellStyle(style31);

						headerCellRegPenOthip4.setCellValue(dRegpenOthips5 == 0 ? "" : dRegpenOthips5 + "");
						headerCellRegPenOthip4.setCellStyle(style31);

						headerCellRegPenOthip5.setCellValue(dRegpenOthips2 == 0 ? "" : dRegpenOthips2 + "");
						headerCellRegPenOthip5.setCellStyle(style31);

						headerCellRegPenOthip6.setCellValue(dRegpenOthips == 0 ? "" : dRegpenOthips + "");
						headerCellRegPenOthip6.setCellStyle(style31);

						headerCellRegPenOthip7.setCellValue(dRegpenOthips15 + dRegpenOthips11 + dRegpenOthips7
								+ dRegpenOthips5 + dRegpenOthips2 + dRegpenOthips);
						headerCellRegPenOthip7.setCellStyle(style31);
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
				} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
					dRegpenOthips7 += remarkRegPenOthipruList.get(indx).getCount();
				} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
					dRegpenOthips5 += remarkRegPenOthipruList.get(indx).getCount();
				} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
					dRegpenOthips2 += remarkRegPenOthipruList.get(indx).getCount();
				} else if (remarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
					dRegpenOthips += remarkRegPenOthipruList.get(indx).getCount();
				}
			}

			if (remarkRegPenOthipSub != null && !remarkRegPenOthipSub.equals("")) {

				XSSFRow rowHeadernros = sheet1.createRow(++prorow);
				XSSFCell headerCellRegPenOthip = rowHeadernros.createCell(0);
				XSSFCell headerCellRegPenOthip1 = rowHeadernros.createCell(1);
				XSSFCell headerCellRegPenOthip2 = rowHeadernros.createCell(2);
				XSSFCell headerCellRegPenOthip3 = rowHeadernros.createCell(3);
				XSSFCell headerCellRegPenOthip4 = rowHeadernros.createCell(4);
				XSSFCell headerCellRegPenOthip5 = rowHeadernros.createCell(5);
				XSSFCell headerCellRegPenOthip6 = rowHeadernros.createCell(6);
				XSSFCell headerCellRegPenOthip7 = rowHeadernros.createCell(7);

				headerCellRegPenOthip.setCellValue(remarkRegPenOthipSub);
				headerCellRegPenOthip.setCellStyle(style31);

				headerCellRegPenOthip1.setCellValue(dRegpenOthips15 == 0 ? "" : dRegpenOthips15 + "");
				headerCellRegPenOthip1.setCellStyle(style31);

				headerCellRegPenOthip2.setCellValue(dRegpenOthips11 == 0 ? "" : dRegpenOthips11 + "");
				headerCellRegPenOthip2.setCellStyle(style31);

				headerCellRegPenOthip3.setCellValue(dRegpenOthips7 == 0 ? "" : dRegpenOthips7 + "");
				headerCellRegPenOthip3.setCellStyle(style31);

				headerCellRegPenOthip4.setCellValue(dRegpenOthips5 == 0 ? "" : dRegpenOthips5 + "");
				headerCellRegPenOthip4.setCellStyle(style31);

				headerCellRegPenOthip5.setCellValue(dRegpenOthips2 == 0 ? "" : dRegpenOthips2 + "");
				headerCellRegPenOthip5.setCellStyle(style31);

				headerCellRegPenOthip6.setCellValue(dRegpenOthips == 0 ? "" : dRegpenOthips + "");
				headerCellRegPenOthip6.setCellStyle(style31);

				headerCellRegPenOthip7.setCellValue(dRegpenOthips15 + dRegpenOthips11 + dRegpenOthips7 + dRegpenOthips5
						+ dRegpenOthips2 + dRegpenOthips);
				headerCellRegPenOthip7.setCellStyle(style31);

			}
		}
//   			// ===========================================================================================================================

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

		grandTotalRegPenCell2.setCellValue(drpic15 + droc15);
		grandTotalRegPenCell2.setCellStyle(style30);

		grandTotalRegPenCell3.setCellValue(drpic11 + droc11);
		grandTotalRegPenCell3.setCellStyle(style30);

		grandTotalRegPenCell4.setCellValue(drpicp7 + droc7);
		grandTotalRegPenCell4.setCellStyle(style30);

		grandTotalRegPenCell5.setCellValue(drpicp5 + droc5);
		grandTotalRegPenCell5.setCellStyle(style30);

		grandTotalRegPenCell6.setCellValue(drpic2 + droc2);
		grandTotalRegPenCell6.setCellStyle(style30);

		grandTotalRegPenCell7.setCellValue(drpic + droc1);
		grandTotalRegPenCell7.setCellStyle(style30);

		grandTotalRegPenCell8.setCellValue((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
				+ (droc15 + droc11 + droc7 + droc5 + droc2 + droc1));
		grandTotalRegPenCell8.setCellStyle(style30);

	}

	private void sixthNonRegPenRemTable(XSSFWorkbook workbook, XSSFSheet sheet1) {

		++prorow;

		// Non regulatory Pending remark Icici Channel Final remark

		List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcPDCHCount = finopsMISRepoImpl.MisNonRegPenRemIcPDCHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcPDChList = finopsMISRepoImpl.MisPivotNonRegPenRemIcPDCHList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcIPRUCount = finopsMISRepoImpl.MisNonRegPenRemIcIPRUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcipruList = finopsMISRepoImpl.MisPivotNonRegPenRemIcIPRUList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcCACHCount = finopsMISRepoImpl.MisNonRegPenRemIcCACHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemIcCAChList = finopsMISRepoImpl.MisPivotNonRegPenRemIcCACHList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemPDMuCount = finopsMISRepoImpl.MisNonRegPenRemIcPDMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemPDMuList = finopsMISRepoImpl.MisPivotNonRegPenRemIcList("Non Regulatory");

//       Other channel 

		List<FinopsPayoutMisModel> NonRegOthCount = finopsMISRepoImpl.MisPivotNonRegOthCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthIPRUCount = finopsMISRepoImpl.MisNonRegPenRemOthIPRUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonremarkRegPenOthipruList = finopsMISRepoImpl.MisPivotNonRegPenRemOthIPRUList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCAMUCount = finopsMISRepoImpl.MisNonRegPenRemOthCAMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCAMUList = finopsMISRepoImpl.MisPivotNonRegPenRemOthCAMUList("Non Regulatory");

	    List<FinopsPayoutMisModel> NonRegPenRemOthPDCHCount = finopsMISRepoImpl.MisNonRegPenRemOthPDCHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthPDChList = finopsMISRepoImpl.MisPivotNonRegPenRemOthPDCHList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCACHCount = finopsMISRepoImpl.MisNonRegPenRemOthCACHCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthCAChList = finopsMISRepoImpl.MisPivotNonRegPenRemOthCACHList("Non Regulatory");

		
		
		
		List<FinopsPayoutMisModel> NonRegPenRemOthPDMuCount = finopsMISRepoImpl.MisNonRegPenRemOthPDMUCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthPDMuList = finopsMISRepoImpl.MisNonRegPenRemOthPDMUList("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthDGCLCount = finopsMISRepoImpl.MisNonRegPenRemOthDGCLCount("Non Regulatory");

		List<FinopsPayoutMisModel> NonRegPenRemOthDGCLList = finopsMISRepoImpl.MisNonRegPenRemOthDGCLList("Non Regulatory");

		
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
//   		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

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
//   		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));

		XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
		XSSFCell TatOpenCellnonReg = TATOpenCallsRowNR.createCell(0);

		TatOpenCellnonReg.setCellValue("'TAT Wise Sub Types Open Call Remark's  as of ");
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

		TatOpenNonRegCell4.setCellValue("7-10 Days");
		TatOpenNonRegCell4.setCellStyle(style30);

		TatOpenNonRegCell5.setCellValue("5-6 Days");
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
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
				dnrpicp7 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrpicp5 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpic2 += NonRegIciCount.get(indx).getCount();
			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpic += NonRegIciCount.get(indx).getCount();
			}

			headerCellNonRegPenic.setCellValue(remarknrpic);
			headerCellNonRegPenic.setCellStyle(style32);

			headerCellNonRegPenic1.setCellValue(dnrpic15 == 0 ? "" : dnrpic15 + "");
			headerCellNonRegPenic1.setCellStyle(style32);

			headerCellNonRegPenic2.setCellValue(dnrpic11 == 0 ? "" : dnrpic11 + "");
			headerCellNonRegPenic2.setCellStyle(style32);

			headerCellNonRegPenic3.setCellValue(dnrpicp7 == 0 ? "" : dnrpicp7 + "");
			headerCellNonRegPenic3.setCellStyle(style32);

			headerCellNonRegPenic4.setCellValue(dnrpicp5 == 0 ? "" : dnrpicp5 + "");
			headerCellNonRegPenic4.setCellStyle(style32);

			headerCellNonRegPenic5.setCellValue(dnrpic2 == 0 ? "" : dnrpic2 + "");
			headerCellNonRegPenic5.setCellStyle(style32);

			headerCellNonRegPenic6.setCellValue(dnrpic == 0 ? "" : dnrpic + "");
			headerCellNonRegPenic6.setCellStyle(style32);

			headerCellNonRegPenic7.setCellValue(dnrpic15 + dnrpic11 + dnrpicp7 + dnrpicp5 + dnrpic2 + dnrpic);
			headerCellNonRegPenic7.setCellStyle(style32);

		}

		// ===========================================================================================================================

		++prorow;

		// Non Regulatory - Pending Remark's icici (PRODATA - CHENNAI) Final remark

		int dnrprpc15 = 0, dnrprpc11 = 0, dnrprpc7 = 0, dnrprpc5 = 0, dnrprpc2 = 0, dnrprpc = 0;
		String nonRegPenRemPDCh = "PRODATA-CHENNAI";
		
		if(NonRegPenRemIcPDCHCount.size()>0) {

//			++prorow;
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
			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
				dnrprpc7 += NonRegPenRemIcPDCHCount.get(indx).getCount();
			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrprpc5 += NonRegPenRemIcPDCHCount.get(indx).getCount();
			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrprpc2 += NonRegPenRemIcPDCHCount.get(indx).getCount();
			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrprpc += NonRegPenRemIcPDCHCount.get(indx).getCount();
			}

			headerCellRegPenPDCh.setCellValue(nonRegPenRemPDCh);
			headerCellRegPenPDCh.setCellStyle(style32);

			headerCellRegPenPDCh1.setCellValue(dnrprpc15 == 0 ? "" : dnrprpc15 + "");
			headerCellRegPenPDCh1.setCellStyle(style32);

			headerCellRegPenPDCh2.setCellValue(dnrprpc11 == 0 ? "" : dnrprpc11 + "");
			headerCellRegPenPDCh2.setCellStyle(style32);

			headerCellRegPenPDCh3.setCellValue(dnrprpc7 == 0 ? "" : dnrprpc7 + "");
			headerCellRegPenPDCh3.setCellStyle(style32);

			headerCellRegPenPDCh4.setCellValue(dnrprpc5 == 0 ? "" : dnrprpc5 + "");
			headerCellRegPenPDCh4.setCellStyle(style32);

			headerCellRegPenPDCh5.setCellValue(dnrprpc2 == 0 ? "" : dnrprpc2 + "");
			headerCellRegPenPDCh5.setCellStyle(style32);

			headerCellRegPenPDCh6.setCellValue(dnrprpc == 0 ? "" : dnrprpc + "");
			headerCellRegPenPDCh6.setCellStyle(style32);

			headerCellRegPenPDCh7.setCellValue(dnrprpc15 + dnrprpc11 + dnrprpc7 + dnrprpc5 + dnrprpc2 + dnrprpc);
			headerCellRegPenPDCh7.setCellStyle(style32);
		}

		// Non Regulatory - Pending Remark's icic (Prodata - CHENNAI) Subtype
		

		int dNonRegpenIcPDCHs15 = 0, dNonRegpenIcPDCHs11 = 0, dNonRegpenIcPDCHs7 = 0, dNonRegpenIcPDCHs5 = 0,
				dNonRegpenIcPDCHs2 = 0, dNonRegpenIcPDCHs = 0;
		String remarkNonRegPenIproCheSub = "";

		for (int indx = 0; indx < NonRegPenRemIcPDChList.size(); indx++) {
			
          if (!remarkNonRegPenIproCheSub.equalsIgnoreCase(NonRegPenRemIcPDChList.get(indx).getFinalRemark())) {
				if ((remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenICPDCHSub1.setCellValue(remarkNonRegPenIproCheSub);
					headerCellNonRegPenICPDCHSub1.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub2
							.setCellValue(dNonRegpenIcPDCHs15 == 0 ? "" : dNonRegpenIcPDCHs15 + "");
					headerCellNonRegPenICPDCHSub2.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub3
							.setCellValue(dNonRegpenIcPDCHs11 == 0 ? "" : dNonRegpenIcPDCHs11 + "");
					headerCellNonRegPenICPDCHSub3.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub4.setCellValue(dNonRegpenIcPDCHs7 == 0 ? "" : dNonRegpenIcPDCHs7 + "");
					headerCellNonRegPenICPDCHSub4.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub5.setCellValue(dNonRegpenIcPDCHs5 == 0 ? "" : dNonRegpenIcPDCHs5 + "");
					headerCellNonRegPenICPDCHSub5.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub6.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs2 + "");
					headerCellNonRegPenICPDCHSub6.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub7.setCellValue(dNonRegpenIcPDCHs == 0 ? "" : dNonRegpenIcPDCHs + "");
					headerCellNonRegPenICPDCHSub7.setCellStyle(style31);

					headerCellNonRegPenICPDCHSub8.setCellValue(dNonRegpenIcPDCHs15 + dNonRegpenIcPDCHs11
							+ dNonRegpenIcPDCHs7 + dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs);
					headerCellNonRegPenICPDCHSub8.setCellStyle(style31);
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
} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
dNonRegpenIcPDCHs7 += NonRegPenRemIcPDChList.get(indx).getCount();
} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
dNonRegpenIcPDCHs5 += NonRegPenRemIcPDChList.get(indx).getCount();
} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
dNonRegpenIcPDCHs2 += NonRegPenRemIcPDChList.get(indx).getCount();
} else if (NonRegPenRemIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
dNonRegpenIcPDCHs += NonRegPenRemIcPDChList.get(indx).getCount();
}

		}

		if (remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenICPDCHSub1.setCellValue(remarkNonRegPenIproCheSub);
			headerCellNonRegPenICPDCHSub1.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub2.setCellValue(dNonRegpenIcPDCHs15 == 0 ? "" : dNonRegpenIcPDCHs15 + "");
			headerCellNonRegPenICPDCHSub2.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub3.setCellValue(dNonRegpenIcPDCHs11 == 0 ? "" : dNonRegpenIcPDCHs11 + "");
			headerCellNonRegPenICPDCHSub3.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub4.setCellValue(dNonRegpenIcPDCHs7 == 0 ? "" : dNonRegpenIcPDCHs7 + "");
			headerCellNonRegPenICPDCHSub4.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub5.setCellValue(dNonRegpenIcPDCHs5 == 0 ? "" : dNonRegpenIcPDCHs5 + "");
			headerCellNonRegPenICPDCHSub5.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub6.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs2 + "");
			headerCellNonRegPenICPDCHSub6.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub7.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs + "");
			headerCellNonRegPenICPDCHSub7.setCellStyle(style31);

			headerCellNonRegPenICPDCHSub8.setCellValue(dNonRegpenIcPDCHs15 + dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7
					+ dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs2);
			headerCellNonRegPenICPDCHSub8.setCellStyle(style31);

		}

		}
		// ===========================================================================================================================

		// Non Regulatory - Pending Remark's ICICI Channel (IPRU)

		int dnrpricip15 = 0, dnrpricip11 = 0, dnrpricip7 = 0, dnrpricip5 = 0, dnrpricip2 = 0, dnrpricip = 0;
		String NonregPenRemicip = "IPRU";
		
		if(NonRegPenRemIcIPRUCount.size()>0) {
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
			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
				dnrpricip7 += NonRegPenRemIcIPRUCount.get(indx).getCount();
			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrpricip5 += NonRegPenRemIcIPRUCount.get(indx).getCount();
			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpricip2 += NonRegPenRemIcIPRUCount.get(indx).getCount();
			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpricip += NonRegPenRemIcIPRUCount.get(indx).getCount();
			}

			headerCellNonRegPenicip.setCellValue(NonregPenRemicip);
			headerCellNonRegPenicip.setCellStyle(style32);

			headerCellNonRegPenicip1.setCellValue(dnrpricip15 == 0 ? "" : dnrpricip15 + "");
			headerCellNonRegPenicip1.setCellStyle(style32);

			headerCellNonRegPenicip2.setCellValue(dnrpricip11 == 0 ? "" : dnrpricip11 + "");
			headerCellNonRegPenicip2.setCellStyle(style32);

			headerCellNonRegPenicip3.setCellValue(dnrpricip7 == 0 ? "" : dnrpricip7 + "");
			headerCellNonRegPenicip3.setCellStyle(style32);

			headerCellNonRegPenicip4.setCellValue(dnrpricip5 == 0 ? "" : dnrpricip5 + "");
			headerCellNonRegPenicip4.setCellStyle(style32);

			headerCellNonRegPenicip5.setCellValue(dnrpricip2 == 0 ? "" : dnrpricip2 + "");
			headerCellNonRegPenicip5.setCellStyle(style32);

			headerCellNonRegPenicip6.setCellValue(dnrpricip == 0 ? "" : dnrpricip + "");
			headerCellNonRegPenicip6.setCellStyle(style32);

			headerCellNonRegPenicip7
					.setCellValue(dnrpricip15 + dnrpricip11 + dnrpricip7 + dnrpricip5 + dnrpricip2 + dnrpricip);
			headerCellNonRegPenicip7.setCellStyle(style32);
		}

		// Non Regulatory - Pending Remark's Icici (IPRU) Subtype

		int dnonRegpenicips15 = 0, dnonRegpenicips11 = 0, dnonRegpenicips7 = 0, dnonRegpenicips5 = 0,
				dnonRegpenicips2 = 0, dnonRegpenicips = 0;
		String nonRegPenRemicipSub = "";

		for (int indx = 0; indx < NonRegPenRemIcipruList.size(); indx++) {

			if (!nonRegPenRemicipSub.equalsIgnoreCase(NonRegPenRemIcipruList.get(indx).getFinalRemark())) {
				if ((nonRegPenRemicipSub != null && !nonRegPenRemicipSub.equals(""))) {

					XSSFRow rowHeaderpds = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenicip = rowHeaderpds.createCell(0);
					XSSFCell headerCellNonRegPenicip1 = rowHeaderpds.createCell(1);
					XSSFCell headerCellNonRegPenicip2 = rowHeaderpds.createCell(2);
					XSSFCell headerCellNonRegPenicip3 = rowHeaderpds.createCell(3);
					XSSFCell headerCellNonRegPenicip4 = rowHeaderpds.createCell(4);
					XSSFCell headerCellNonRegPenicip5 = rowHeaderpds.createCell(5);
					XSSFCell headerCellNonRegPenicip6 = rowHeaderpds.createCell(6);
					XSSFCell headerCellNonRegPenicip7 = rowHeaderpds.createCell(7);

					headerCellNonRegPenicip.setCellValue(nonRegPenRemicipSub);
					headerCellNonRegPenicip.setCellStyle(style31);

					headerCellNonRegPenicip1.setCellValue(dnonRegpenicips15 == 0 ? "" : dnonRegpenicips15 + "");
					headerCellNonRegPenicip1.setCellStyle(style31);

					headerCellNonRegPenicip2.setCellValue(dnonRegpenicips11 == 0 ? "" : dnonRegpenicips11 + "");
					headerCellNonRegPenicip2.setCellStyle(style31);

					headerCellNonRegPenicip3.setCellValue(dnonRegpenicips7 == 0 ? "" : dnonRegpenicips7 + "");
					headerCellNonRegPenicip3.setCellStyle(style31);

					headerCellNonRegPenicip4.setCellValue(dnonRegpenicips5 == 0 ? "" : dnonRegpenicips5 + "");
					headerCellNonRegPenicip4.setCellStyle(style31);

					headerCellNonRegPenicip5.setCellValue(dnonRegpenicips2 == 0 ? "" : dnonRegpenicips2 + "");
					headerCellNonRegPenicip5.setCellStyle(style31);

					headerCellNonRegPenicip6.setCellValue(dnonRegpenicips == 0 ? "" : dnonRegpenicips + "");
					headerCellNonRegPenicip6.setCellStyle(style31);

					headerCellNonRegPenicip7.setCellValue(dnonRegpenicips15 + dnonRegpenicips11 + dnonRegpenicips7
							+ dnonRegpenicips5 + dnonRegpenicips2 + dnonRegpenicips);
					headerCellNonRegPenicip7.setCellStyle(style31);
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
			} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dnonRegpenicips7 += NonRegPenRemIcipruList.get(indx).getCount();
			} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnonRegpenicips5 += NonRegPenRemIcipruList.get(indx).getCount();
			} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnonRegpenicips2 += NonRegPenRemIcipruList.get(indx).getCount();
			} else if (NonRegPenRemIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnonRegpenicips += NonRegPenRemIcipruList.get(indx).getCount();
			}
		}

		if (nonRegPenRemicipSub != null && !nonRegPenRemicipSub.equals("")) {

			XSSFRow rowHeaderpds = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenicip = rowHeaderpds.createCell(0);
			XSSFCell headerCellNonRegPenicip1 = rowHeaderpds.createCell(1);
			XSSFCell headerCellNonRegPenicip2 = rowHeaderpds.createCell(2);
			XSSFCell headerCellNonRegPenicip3 = rowHeaderpds.createCell(3);
			XSSFCell headerCellNonRegPenicip4 = rowHeaderpds.createCell(4);
			XSSFCell headerCellNonRegPenicip5 = rowHeaderpds.createCell(5);
			XSSFCell headerCellNonRegPenicip6 = rowHeaderpds.createCell(6);
			XSSFCell headerCellNonRegPenicip7 = rowHeaderpds.createCell(7);

			headerCellNonRegPenicip.setCellValue(nonRegPenRemicipSub);
			headerCellNonRegPenicip.setCellStyle(style31);

			headerCellNonRegPenicip1.setCellValue(dnonRegpenicips15 == 0 ? "" : dnonRegpenicips15 + "");
			headerCellNonRegPenicip1.setCellStyle(style31);

			headerCellNonRegPenicip2.setCellValue(dnonRegpenicips11 == 0 ? "" : dnonRegpenicips11 + "");
			headerCellNonRegPenicip2.setCellStyle(style31);

			headerCellNonRegPenicip3.setCellValue(dnonRegpenicips7 == 0 ? "" : dnonRegpenicips7 + "");
			headerCellNonRegPenicip3.setCellStyle(style31);

			headerCellNonRegPenicip4.setCellValue(dnonRegpenicips5 == 0 ? "" : dnonRegpenicips5 + "");
			headerCellNonRegPenicip4.setCellStyle(style31);

			headerCellNonRegPenicip5.setCellValue(dnonRegpenicips2 == 0 ? "" : dnonRegpenicips2 + "");
			headerCellNonRegPenicip5.setCellStyle(style31);

			headerCellNonRegPenicip6.setCellValue(dnonRegpenicips == 0 ? "" : dnonRegpenicips + "");
			headerCellNonRegPenicip6.setCellStyle(style31);

			headerCellNonRegPenicip7.setCellValue(dnonRegpenicips15 + dnonRegpenicips11 + dnonRegpenicips7
					+ dnonRegpenicips5 + dnonRegpenicips2 + dnonRegpenicips);
			headerCellNonRegPenicip7.setCellStyle(style31);

		}
		}
		//// ==========================================================================================================================

		// Non Regulatory Pending Reamrk ici CAMS - CHENNAI

		int dnrpricc15 = 0, dnrpricc11 = 0, dnrpricc7 = 0, dnrpricc5 = 0, drpricc2 = 0, drpricc = 0;
		String nonregPenRemCMCh = "CAMS - CHENNAI";
		
		if(NonRegPenRemIcCACHCount.size()>0) {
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
			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
				dnrpricc7 += NonRegPenRemIcCACHCount.get(indx).getCount();
			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrpricc5 += NonRegPenRemIcCACHCount.get(indx).getCount();
			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				drpricc2 += NonRegPenRemIcCACHCount.get(indx).getCount();
			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				drpricc += NonRegPenRemIcCACHCount.get(indx).getCount();
			}

			headerCellNonRegPenCMCh.setCellValue(nonregPenRemCMCh);
			headerCellNonRegPenCMCh.setCellStyle(style32);

			headerCellNonRegPenCMCh1.setCellValue(dnrpricc15 == 0 ? "" : dnrpricc15 + "");
			headerCellNonRegPenCMCh1.setCellStyle(style32);

			headerCellNonRegPenCMCh2.setCellValue(dnrpricc11 == 0 ? "" : dnrpricc11 + "");
			headerCellNonRegPenCMCh2.setCellStyle(style32);

			headerCellNonRegPenCMCh3.setCellValue(dnrpricc7 == 0 ? "" : dnrpricc7 + "");
			headerCellNonRegPenCMCh3.setCellStyle(style32);

			headerCellNonRegPenCMCh4.setCellValue(dnrpricc5 == 0 ? "" : dnrpricc5 + "");
			headerCellNonRegPenCMCh4.setCellStyle(style32);

			headerCellNonRegPenCMCh5.setCellValue(drpricc2 == 0 ? "" : drpricc2 + "");
			headerCellNonRegPenCMCh5.setCellStyle(style32);

			headerCellNonRegPenCMCh6.setCellValue(drpricc == 0 ? "" : drpricc + "");
			headerCellNonRegPenCMCh6.setCellStyle(style32);

			headerCellNonRegPenCMCh7.setCellValue(dnrpricc15 + dnrpricc11 + dnrpricc7 + dnrpricc5 + drpricc2 + drpricc);
			headerCellNonRegPenCMCh7.setCellStyle(style32);
		}

		// Non Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

		int dNonRegpenIcCACHs15 = 0, dNonRegpenIcCACHs11 = 0, dNonRegpenIcCACHs7 = 0, dNonRegpenIcCACHs5 = 0,
				dNonRegpenIcCACHs2 = 0, dNonRegpenIcCACHs = 0;
		String NonRegPenRemICamsCheSub = "";

		for (int indx = 0; indx < NonRegPenRemIcCAChList.size(); indx++) {

			if (!NonRegPenRemICamsCheSub.equalsIgnoreCase(NonRegPenRemIcCAChList.get(indx).getFinalRemark())) {
				if ((NonRegPenRemICamsCheSub != null && !NonRegPenRemICamsCheSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

					headerCellRegPenICCACHSub1.setCellValue(NonRegPenRemICamsCheSub);
					headerCellRegPenICCACHSub1.setCellStyle(style31);

					headerCellRegPenICCACHSub2.setCellValue(dNonRegpenIcCACHs15 == 0 ? "" : dNonRegpenIcCACHs15 + "");
					headerCellRegPenICCACHSub2.setCellStyle(style31);

					headerCellRegPenICCACHSub3.setCellValue(dNonRegpenIcCACHs11 == 0 ? "" : dNonRegpenIcCACHs11 + "");
					headerCellRegPenICCACHSub3.setCellStyle(style31);

					headerCellRegPenICCACHSub4.setCellValue(dNonRegpenIcCACHs7 == 0 ? "" : dNonRegpenIcCACHs7 + "");
					headerCellRegPenICCACHSub4.setCellStyle(style31);

					headerCellRegPenICCACHSub5.setCellValue(dNonRegpenIcCACHs5 == 0 ? "" : dNonRegpenIcCACHs5 + "");
					headerCellRegPenICCACHSub5.setCellStyle(style31);

					headerCellRegPenICCACHSub6.setCellValue(dNonRegpenIcCACHs2 == 0 ? "" : dNonRegpenIcCACHs2 + "");
					headerCellRegPenICCACHSub6.setCellStyle(style31);

					headerCellRegPenICCACHSub7.setCellValue(dNonRegpenIcCACHs == 0 ? "" : dNonRegpenIcCACHs + "");
					headerCellRegPenICCACHSub7.setCellStyle(style31);

					headerCellRegPenICCACHSub8.setCellValue(dNonRegpenIcCACHs15 + dNonRegpenIcCACHs11
							+ dNonRegpenIcCACHs7 + dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs);
					headerCellRegPenICCACHSub8.setCellStyle(style31);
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
			} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNonRegpenIcCACHs7 += NonRegPenRemIcCAChList.get(indx).getCount();
			} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNonRegpenIcCACHs5 += NonRegPenRemIcCAChList.get(indx).getCount();
			} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNonRegpenIcCACHs2 += NonRegPenRemIcCAChList.get(indx).getCount();
			} else if (NonRegPenRemIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNonRegpenIcCACHs += NonRegPenRemIcCAChList.get(indx).getCount();
			}
		}

		if (NonRegPenRemICamsCheSub != null && !NonRegPenRemICamsCheSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);

			headerCellRegPenICCACHSub1.setCellValue(NonRegPenRemICamsCheSub);
			headerCellRegPenICCACHSub1.setCellStyle(style31);

			headerCellRegPenICCACHSub2.setCellValue(dNonRegpenIcCACHs15 == 0 ? "" : dNonRegpenIcCACHs15 + "");
			headerCellRegPenICCACHSub2.setCellStyle(style31);

			headerCellRegPenICCACHSub3.setCellValue(dNonRegpenIcCACHs11 == 0 ? "" : dNonRegpenIcCACHs11 + "");
			headerCellRegPenICCACHSub3.setCellStyle(style31);

			headerCellRegPenICCACHSub4.setCellValue(dNonRegpenIcCACHs7 == 0 ? "" : dNonRegpenIcCACHs7 + "");
			headerCellRegPenICCACHSub4.setCellStyle(style31);

			headerCellRegPenICCACHSub5.setCellValue(dNonRegpenIcCACHs5 == 0 ? "" : dNonRegpenIcCACHs5 + "");
			headerCellRegPenICCACHSub5.setCellStyle(style31);

			headerCellRegPenICCACHSub6.setCellValue(dNonRegpenIcCACHs2 == 0 ? "" : dNonRegpenIcCACHs2 + "");
			headerCellRegPenICCACHSub6.setCellStyle(style31);

			headerCellRegPenICCACHSub7.setCellValue(dNonRegpenIcCACHs == 0 ? "" : dNonRegpenIcCACHs + "");
			headerCellRegPenICCACHSub7.setCellStyle(style31);

			headerCellRegPenICCACHSub8.setCellValue(dNonRegpenIcCACHs15 + dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7
					+ dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs);
			headerCellRegPenICCACHSub8.setCellStyle(style31);

		}

		}
		// ===========================================================================================================================

//   		// Non Regulatory - Pending Remark's (PRODATA - MUMBAI) icic channel

		int dnrpripm15 = 0, dnrpripm11 = 0, dnrpripm7 = 0, dnrpripm5 = 0, dnrpripm2 = 0, dnrpripm = 0;
		String nonregPenRemPDMu = "PRODATA - MUMBAI";

		if (NonRegPenRemPDMuCount.size()>0) {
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
//   						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
//   						 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());

			if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrpripm15 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrpripm11 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																									// count
				dnrpripm7 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrpripm5 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrpripm2 += NonRegPenRemPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrpripm += NonRegPenRemPDMuCount.get(indx).getCount();
			}

			headerCellNonRegPenPdMu.setCellValue(nonregPenRemPDMu);
			headerCellNonRegPenPdMu.setCellStyle(style32);

			headerCellNonRegPenPdMu1.setCellValue(dnrpripm15 == 0 ? "" : dnrpripm15 + "");
			headerCellNonRegPenPdMu1.setCellStyle(style32);

			headerCellNonRegPenPdMu2.setCellValue(dnrpripm11 == 0 ? "" : dnrpripm11 + "");
			headerCellNonRegPenPdMu2.setCellStyle(style32);

			headerCellNonRegPenPdMu3.setCellValue(dnrpripm7 == 0 ? "" : dnrpripm7 + "");
			headerCellNonRegPenPdMu3.setCellStyle(style32);

			headerCellNonRegPenPdMu4.setCellValue(dnrpripm5 == 0 ? "" : dnrpripm5 + "");
			headerCellNonRegPenPdMu4.setCellStyle(style32);

			headerCellNonRegPenPdMu5.setCellValue(dnrpripm2 == 0 ? "" : dnrpripm2 + "");
			headerCellNonRegPenPdMu5.setCellStyle(style32);

			headerCellNonRegPenPdMu6.setCellValue(dnrpripm == 0 ? "" : dnrpripm + "");
			headerCellNonRegPenPdMu6.setCellStyle(style32);

			headerCellNonRegPenPdMu7
					.setCellValue(dnrpripm15 + dnrpripm11 + dnrpripm7 + dnrpripm5 + dnrpripm2 + dnrpripm);
			headerCellNonRegPenPdMu7.setCellStyle(style32);

		}

//   		

		// Regulatory - Pending Remark's ici (PRODATA - MUMBAI) Subtype

		int dRegpenics15 = 0, dRegpenics11 = 0, dRegpenics7 = 0, dRegpenics5 = 0, dRegpenics2 = 0, dRegpenics = 0;
		String remarkRegPenICSub = "";

		for (int indx = 0; indx < NonRegPenRemPDMuList.size(); indx++) {

			if (!remarkRegPenICSub.equalsIgnoreCase(NonRegPenRemPDMuList.get(indx).getFinalRemark())) {
				if ((remarkRegPenICSub != null && !remarkRegPenICSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

					headerCellRegPenICSub1.setCellValue(remarkRegPenICSub);
					headerCellRegPenICSub1.setCellStyle(style31);

					headerCellRegPenICSub2.setCellValue(dRegpenics15 == 0 ? "" : dRegpenics15 + "");
					headerCellRegPenICSub2.setCellStyle(style31);

					headerCellRegPenICSub3.setCellValue(dRegpenics11 == 0 ? "" : dRegpenics11 + "");
					headerCellRegPenICSub3.setCellStyle(style31);

					headerCellRegPenICSub4.setCellValue(dRegpenics7 == 0 ? "" : dRegpenics7 + "");
					headerCellRegPenICSub4.setCellStyle(style31);

					headerCellRegPenICSub5.setCellValue(dRegpenics5 == 0 ? "" : dRegpenics5 + "");
					headerCellRegPenICSub5.setCellStyle(style31);

					headerCellRegPenICSub6.setCellValue(dRegpenics2 == 0 ? "" : dRegpenics2 + "");
					headerCellRegPenICSub6.setCellStyle(style31);

					headerCellRegPenICSub7.setCellValue(dRegpenics == 0 ? "" : dRegpenics + "");
					headerCellRegPenICSub7.setCellStyle(style31);

					headerCellRegPenICSub8.setCellValue(
							dRegpenics15 + dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics);
					headerCellRegPenICSub8.setCellStyle(style31);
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
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dRegpenics7 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dRegpenics5 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dRegpenics2 += NonRegPenRemPDMuList.get(indx).getCount();
			} else if (NonRegPenRemPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dRegpenics += NonRegPenRemPDMuList.get(indx).getCount();
			}
		}

		if (remarkRegPenICSub != null && !remarkRegPenICSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellRegPenICSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellRegPenICSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellRegPenICSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellRegPenICSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellRegPenICSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellRegPenICSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellRegPenICSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellRegPenICSub8 = rowHeadernros.createCell(7);

			headerCellRegPenICSub1.setCellValue(remarkRegPenICSub);
			headerCellRegPenICSub1.setCellStyle(style31);

			headerCellRegPenICSub2.setCellValue(dRegpenics15 == 0 ? "" : dRegpenics15 + "");
			headerCellRegPenICSub2.setCellStyle(style31);

			headerCellRegPenICSub3.setCellValue(dRegpenics11 == 0 ? "" : dRegpenics11 + "");
			headerCellRegPenICSub3.setCellStyle(style31);

			headerCellRegPenICSub4.setCellValue(dRegpenics7 == 0 ? "" : dRegpenics7 + "");
			headerCellRegPenICSub4.setCellStyle(style31);

			headerCellRegPenICSub5.setCellValue(dRegpenics5 == 0 ? "" : dRegpenics5 + "");
			headerCellRegPenICSub5.setCellStyle(style31);

			headerCellRegPenICSub6.setCellValue(dRegpenics2 == 0 ? "" : dRegpenics2 + "");
			headerCellRegPenICSub6.setCellStyle(style31);

			headerCellRegPenICSub7.setCellValue(dRegpenics == 0 ? "" : dRegpenics + "");
			headerCellRegPenICSub7.setCellStyle(style31);

			headerCellRegPenICSub8
					.setCellValue(dRegpenics15 + dRegpenics11 + dRegpenics7 + dRegpenics5 + dRegpenics2 + dRegpenics);
			headerCellRegPenICSub8.setCellStyle(style31);

		}
		}

		// ===========================================================================================================================

		// Non Regulatory pending remark Other channel count

		int dnrpoc15 = 0, dnrpoc11 = 0, dnrpoc7 = 0, dnrpoc5 = 0, dnrpoc2 = 0, dnrpoc1 = 0;
		String nrpheading = "Other Channel";

		for (int indx = 0; indx < NonRegOthCount.size(); indx++) {

			if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrpoc15 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrpoc11 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dnrpoc7 += NonRegOthCount.get(indx).getCount();

			} else if (NonRegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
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

		headerCellnrpoc1.setCellValue(dnrpoc15 == 0 ? "" : dnrpoc15 + "");
		headerCellnrpoc1.setCellStyle(style32);

		headerCellnrpoc2.setCellValue(dnrpoc11 == 0 ? "" : dnrpoc11 + "");
		headerCellnrpoc2.setCellStyle(style32);

		headerCellnrpoc3.setCellValue(dnrpoc7 == 0 ? "" : dnrpoc7 + "");
		headerCellnrpoc3.setCellStyle(style32);

		headerCellnrpoc4.setCellValue(dnrpoc5 == 0 ? "" : dnrpoc5 + "");
		headerCellnrpoc4.setCellStyle(style32);

		headerCellnrpoc5.setCellValue(dnrpoc2 == 0 ? "" : dnrpoc2 + "");
		headerCellnrpoc5.setCellStyle(style32);

		headerCellnrpoc6.setCellValue(dnrpoc1 == 0 ? "" : dnrpoc1 + "");
		headerCellnrpoc6.setCellStyle(style32);

		headerCellnrpoc7.setCellValue(dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1);
		headerCellnrpoc7.setCellStyle(style32);

		// ===========================================================================================================================

		// Non Regulatory - Pending Remark's Other Channel (IPRU)

		int dnrprOthip15 = 0, dnrprOthip11 = 0, dnrprOthip7 = 0, dnrprOthip5 = 0, dnrprOthip2 = 0, dnrprOthip = 0;
		String nonregPenRemOthip = "IPRU";
		if (NonRegPenRemOthIPRUCount.size()>0) {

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

else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
dnrprOthip5 += NonRegPenRemOthIPRUCount.get(indx).getCount();
}

else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
dnrprOthip7 += NonRegPenRemOthIPRUCount.get(indx).getCount();
}

else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
dnrprOthip2 += NonRegPenRemOthIPRUCount.get(indx).getCount();
} else if (NonRegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
dnrprOthip += NonRegPenRemOthIPRUCount.get(indx).getCount();
}

			headerCellRegPenOthip.setCellValue(nonregPenRemOthip);
			headerCellRegPenOthip.setCellStyle(style32);

			headerCellRegPenOthip1.setCellValue(dnrprOthip15 == 0 ? "" : dnrprOthip15 + "");
			headerCellRegPenOthip1.setCellStyle(style32);

			headerCellRegPenOthip2.setCellValue(dnrprOthip11 == 0 ? "" : dnrprOthip11 + "");
			headerCellRegPenOthip2.setCellStyle(style32);

			headerCellRegPenOthip4.setCellValue(dnrprOthip5 == 0 ? "" : dnrprOthip5 + "");
			headerCellRegPenOthip4.setCellStyle(style32);

			headerCellRegPenOthip3.setCellValue(dnrprOthip7 == 0 ? "" : dnrprOthip7 + "");
			headerCellRegPenOthip3.setCellStyle(style32);

			headerCellRegPenOthip5.setCellValue(dnrprOthip2 == 0 ? "" : dnrprOthip2 + "");
			headerCellRegPenOthip5.setCellStyle(style32);

			headerCellRegPenOthip6.setCellValue(dnrprOthip == 0 ? "" : dnrprOthip + "");
			headerCellRegPenOthip6.setCellStyle(style32);

			headerCellRegPenOthip7
					.setCellValue(dnrprOthip15 + dnrprOthip11 + dnrprOthip7 + dnrprOthip5 + dnrprOthip2 + dnrprOthip);
			headerCellRegPenOthip7.setCellStyle(style32);


		}

		// Non Regulatory - Pending Remark's other (IPRU) Subtype

		int dNRegpenOthips15 = 0, dNRegpenOthips11 = 0, dNRegpenOthips7 = 0, dNRegpenOthips5 = 0, dNRegpenOthips2 = 0,
				dNRegpenOthips = 0;
		String remarkNonRegPenOthipSub = "";

		for (int indx = 0; indx < NonremarkRegPenOthipruList.size(); indx++) {

			if (!remarkNonRegPenOthipSub.equalsIgnoreCase(NonremarkRegPenOthipruList.get(indx).getFinalRemark())) {
				if ((remarkNonRegPenOthipSub != null && !remarkNonRegPenOthipSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthip = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthip1 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthip2 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthip3 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthip4 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthip5 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthip6 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthip7 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthip.setCellValue(remarkNonRegPenOthipSub);
					headerCellNonRegPenOthip.setCellStyle(style31);

					headerCellNonRegPenOthip1.setCellValue(dNRegpenOthips15 == 0 ? "" : dNRegpenOthips15 + "");
					headerCellNonRegPenOthip1.setCellStyle(style31);

					headerCellNonRegPenOthip2.setCellValue(dNRegpenOthips11 == 0 ? "" : dNRegpenOthips11 + "");
					headerCellNonRegPenOthip2.setCellStyle(style31);

					headerCellNonRegPenOthip3.setCellValue(dNRegpenOthips7 == 0 ? "" : dNRegpenOthips7 + "");
					headerCellNonRegPenOthip3.setCellStyle(style31);

					headerCellNonRegPenOthip4.setCellValue(dNRegpenOthips5 == 0 ? "" : dNRegpenOthips5 + "");
					headerCellNonRegPenOthip4.setCellStyle(style31);

					headerCellNonRegPenOthip5.setCellValue(dNRegpenOthips2 == 0 ? "" : dNRegpenOthips2 + "");
					headerCellNonRegPenOthip5.setCellStyle(style31);

					headerCellNonRegPenOthip6.setCellValue(dNRegpenOthips == 0 ? "" : dNRegpenOthips + "");
					headerCellNonRegPenOthip6.setCellStyle(style31);

					headerCellNonRegPenOthip7.setCellValue(dNRegpenOthips15 + dNRegpenOthips11 + dNRegpenOthips7
							+ dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips);
					headerCellNonRegPenOthip7.setCellStyle(style31);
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
			} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthips7 += NonremarkRegPenOthipruList.get(indx).getCount();
			} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthips5 += NonremarkRegPenOthipruList.get(indx).getCount();
			} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthips2 += NonremarkRegPenOthipruList.get(indx).getCount();
			} else if (NonremarkRegPenOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthips += NonremarkRegPenOthipruList.get(indx).getCount();
			}
		}

		if (remarkNonRegPenOthipSub != null && !remarkNonRegPenOthipSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthip = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthip1 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthip2 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthip3 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthip4 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthip5 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthip6 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthip7 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthip.setCellValue(remarkNonRegPenOthipSub);
			headerCellNonRegPenOthip.setCellStyle(style31);

			headerCellNonRegPenOthip1.setCellValue(dNRegpenOthips15 == 0 ? "" : dNRegpenOthips15 + "");
			headerCellNonRegPenOthip1.setCellStyle(style31);

			headerCellNonRegPenOthip2.setCellValue(dNRegpenOthips11 == 0 ? "" : dNRegpenOthips11 + "");
			headerCellNonRegPenOthip2.setCellStyle(style31);

			headerCellNonRegPenOthip3.setCellValue(dNRegpenOthips7 == 0 ? "" : dNRegpenOthips7 + "");
			headerCellNonRegPenOthip3.setCellStyle(style31);

			headerCellNonRegPenOthip4.setCellValue(dNRegpenOthips5 == 0 ? "" : dNRegpenOthips5 + "");
			headerCellNonRegPenOthip4.setCellStyle(style31);

			headerCellNonRegPenOthip5.setCellValue(dNRegpenOthips2 == 0 ? "" : dNRegpenOthips2 + "");
			headerCellNonRegPenOthip5.setCellStyle(style31);

			headerCellNonRegPenOthip6.setCellValue(dNRegpenOthips == 0 ? "" : dNRegpenOthips + "");
			headerCellNonRegPenOthip6.setCellStyle(style31);

			headerCellNonRegPenOthip7.setCellValue(dNRegpenOthips15 + dNRegpenOthips11 + dNRegpenOthips7
					+ dNRegpenOthips5 + dNRegpenOthips2 + dNRegpenOthips);
			headerCellNonRegPenOthip7.setCellStyle(style31);

		}
		}
		// ===========================================================================================================================

		// Non Regulatory - Pending Remark's Other Channel (Cams- MUMBAI)

		int dnrprOthcm15 = 0, dnrprOthcm11 = 0, dnrprOthcm7 = 0, dnrprOthcm5 = 0, dnrprOthcm2 = 0, dnrprOthcm = 0;
		String regPenRemOthCMMu = "CAMS - MUMBAI";

		if (NonRegPenRemOthCAMUCount.size()>0) {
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
			} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
				dnrprOthcm7 += NonRegPenRemOthCAMUCount.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrprOthcm5 += NonRegPenRemOthCAMUCount.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrprOthcm2 += NonRegPenRemOthCAMUCount.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrprOthcm += NonRegPenRemOthCAMUCount.get(indx).getCount();
			}

			headerCellNonRegPenOthCMMu.setCellValue(regPenRemOthCMMu);
			headerCellNonRegPenOthCMMu.setCellStyle(style32);

			headerCellNonRegPenOthCMMu1.setCellValue(dnrprOthcm15 == 0 ? "" : dnrprOthcm15 + "");
			headerCellNonRegPenOthCMMu1.setCellStyle(style32);

			headerCellNonRegPenOthCMMu2.setCellValue(dnrprOthcm11 == 0 ? "" : dnrprOthcm11 + "");
			headerCellNonRegPenOthCMMu2.setCellStyle(style32);

			headerCellNonRegPenOthCMMu3.setCellValue(dnrprOthcm7 == 0 ? "" : dnrprOthcm7 + "");
			headerCellNonRegPenOthCMMu3.setCellStyle(style32);

			headerCellNonRegPenOthCMMu4.setCellValue(dnrprOthcm5 == 0 ? "" : dnrprOthcm5 + "");
			headerCellNonRegPenOthCMMu4.setCellStyle(style32);

			headerCellNonRegPenOthCMMu5.setCellValue(dnrprOthcm2 == 0 ? "" : dnrprOthcm2 + "");
			headerCellNonRegPenOthCMMu5.setCellStyle(style32);

			headerCellNonRegPenOthCMMu6.setCellValue(dnrprOthcm == 0 ? "" : dnrprOthcm + "");
			headerCellNonRegPenOthCMMu6.setCellStyle(style32);

			headerCellNonRegPenOthCMMu7
					.setCellValue(dnrprOthcm15 + dnrprOthcm11 + dnrprOthcm7 + dnrprOthcm5 + dnrprOthcm2 + dnrprOthcm);
			headerCellNonRegPenOthCMMu7.setCellStyle(style32);
		}

		// Non Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype

		int dNRegpenOthCAMUs15 = 0, dNRegpenOthCAMUs11 = 0, dNRegpenOthCAMUs7 = 0, dNRegpenOthCAMUs5 = 0,
				dNRegpenOthCAMUs2 = 0, dNRegpenOthCAMUs = 0;
		String NonRegPenOthCamsMUSub = "";

//   			
		for (int indx = 0; indx < NonRegPenRemOthCAMUList.size(); indx++) {

			if (!NonRegPenOthCamsMUSub.equalsIgnoreCase(NonRegPenRemOthCAMUList.get(indx).getFinalRemark())) {
				if ((NonRegPenOthCamsMUSub != null && !NonRegPenOthCamsMUSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthCAMUSub1.setCellValue(NonRegPenOthCamsMUSub);
					headerCellNonRegPenOthCAMUSub1.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub2.setCellValue(dNRegpenOthCAMUs15 == 0 ? "" : dNRegpenOthCAMUs15 + "");
					headerCellNonRegPenOthCAMUSub2.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub3.setCellValue(dNRegpenOthCAMUs11 == 0 ? "" : dNRegpenOthCAMUs11 + "");
					headerCellNonRegPenOthCAMUSub3.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub4.setCellValue(dNRegpenOthCAMUs7 == 0 ? "" : dNRegpenOthCAMUs7 + "");
					headerCellNonRegPenOthCAMUSub4.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub5.setCellValue(dNRegpenOthCAMUs5 == 0 ? "" : dNRegpenOthCAMUs5 + "");
					headerCellNonRegPenOthCAMUSub5.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub6.setCellValue(dNRegpenOthCAMUs2 == 0 ? "" : dNRegpenOthCAMUs2 + "");
					headerCellNonRegPenOthCAMUSub6.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub7.setCellValue(dNRegpenOthCAMUs == 0 ? "" : dNRegpenOthCAMUs + "");
					headerCellNonRegPenOthCAMUSub7.setCellStyle(style31);

					headerCellNonRegPenOthCAMUSub8.setCellValue(dNRegpenOthCAMUs15 + dNRegpenOthCAMUs11
							+ dNRegpenOthCAMUs7 + dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs);
					headerCellNonRegPenOthCAMUSub8.setCellStyle(style31);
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
			} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthCAMUs7 += NonRegPenRemOthCAMUList.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthCAMUs5 += NonRegPenRemOthCAMUList.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthCAMUs2 += NonRegPenRemOthCAMUList.get(indx).getCount();
			} else if (NonRegPenRemOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthCAMUs += NonRegPenRemOthCAMUList.get(indx).getCount();
			}
		}

		if (NonRegPenOthCamsMUSub != null && !NonRegPenOthCamsMUSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthCAMUSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthCAMUSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthCAMUSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthCAMUSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthCAMUSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthCAMUSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthCAMUSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthCAMUSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthCAMUSub1.setCellValue(NonRegPenOthCamsMUSub);
			headerCellNonRegPenOthCAMUSub1.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub2.setCellValue(dNRegpenOthCAMUs15 == 0 ? "" : dNRegpenOthCAMUs15 + "");
			headerCellNonRegPenOthCAMUSub2.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub3.setCellValue(dNRegpenOthCAMUs11 == 0 ? "" : dNRegpenOthCAMUs11 + "");
			headerCellNonRegPenOthCAMUSub3.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub4.setCellValue(dNRegpenOthCAMUs7 == 0 ? "" : dNRegpenOthCAMUs7 + "");
			headerCellNonRegPenOthCAMUSub4.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub5.setCellValue(dNRegpenOthCAMUs5 == 0 ? "" : dNRegpenOthCAMUs5 + "");
			headerCellNonRegPenOthCAMUSub5.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub6.setCellValue(dNRegpenOthCAMUs2 == 0 ? "" : dNRegpenOthCAMUs2 + "");
			headerCellNonRegPenOthCAMUSub6.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub7.setCellValue(dNRegpenOthCAMUs == 0 ? "" : dNRegpenOthCAMUs + "");
			headerCellNonRegPenOthCAMUSub7.setCellStyle(style31);

			headerCellNonRegPenOthCAMUSub8.setCellValue(dNRegpenOthCAMUs15 + dNRegpenOthCAMUs11 + dNRegpenOthCAMUs7
					+ dNRegpenOthCAMUs5 + dNRegpenOthCAMUs2 + dNRegpenOthCAMUs);
			headerCellNonRegPenOthCAMUSub8.setCellStyle(style31);
		}
		}
//   			// ===========================================================================================================================
		// Non Regulatory - Pending Remark's Other Channel(PRODATA - CHENNAI)

		int dnrprothpc15 = 0, dnrprothpc11 = 0, dnrprothpc7 = 0, dnrprothpc5 = 0, dnrprothpc2 = 0, dnrprothpc = 0;
		String nonRegPenRemOthPDCh = "PRODATA-CHENNAI";
		if (NonRegPenRemOthPDCHCount.size()>0) {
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
			
			
//			 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getCount());
//			 //System.out.println("Ageing value: " + NonRegPenRemOthPDCHCount.get(indx).getAgeing());

if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
dnrprothpc15 += NonRegPenRemOthPDCHCount.get(indx).getCount();
} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
dnrprothpc11 += NonRegPenRemOthPDCHCount.get(indx).getCount();
} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
dnrprothpc7 += NonRegPenRemOthPDCHCount.get(indx).getCount();
} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
dnrprothpc5 += NonRegPenRemOthPDCHCount.get(indx).getCount();
} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
dnrprothpc2 += NonRegPenRemOthPDCHCount.get(indx).getCount();
} else if (NonRegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
dnrprothpc += NonRegPenRemOthPDCHCount.get(indx).getCount();
}

			headerCellNonRegPenOthPDCh.setCellValue(nonRegPenRemOthPDCh);
			headerCellNonRegPenOthPDCh.setCellStyle(style32);

			headerCellNonRegPenOthPDCh1.setCellValue(dnrprothpc15 == 0 ? "" : dnrprothpc15 + "");
			headerCellNonRegPenOthPDCh1.setCellStyle(style32);

			headerCellNonRegPenOthPDCh2.setCellValue(dnrprothpc11 == 0 ? "" : dnrprothpc11 + "");
			headerCellNonRegPenOthPDCh2.setCellStyle(style32);

			headerCellNonRegPenOthPDCh3.setCellValue(dnrprothpc7 == 0 ? "" : dnrprothpc7 + "");
			headerCellNonRegPenOthPDCh3.setCellStyle(style32);

			headerCellNonRegPenOthPDCh4.setCellValue(dnrprothpc5 == 0 ? "" : dnrprothpc5 + "");
			headerCellNonRegPenOthPDCh4.setCellStyle(style32);

			headerCellNonRegPenOthPDCh5.setCellValue(dnrprothpc2 == 0 ? "" : dnrprothpc2 + "");
			headerCellNonRegPenOthPDCh5.setCellStyle(style32);

			headerCellNonRegPenOthPDCh6.setCellValue(dnrprothpc == 0 ? "" : dnrprothpc + "");
			headerCellNonRegPenOthPDCh6.setCellStyle(style32);

			headerCellNonRegPenOthPDCh7
					.setCellValue(dnrprothpc15 + dnrprothpc11 + dnrprothpc7 + dnrprothpc5 + dnrprothpc2 + dnrprothpc);
			headerCellNonRegPenOthPDCh7.setCellStyle(style32);


		}

		// Non Regulatory - Pending Remark's (Prodata - CHENNAI) Subtype

		int dNRegpenOthPDCHs15 = 0, dNRegpenOthPDCHs11 = 0, dNRegpenOthPDCHs7 = 0, dNRegpenOthPDCHs5 = 0,
				dNRegpenOthPDCHs2 = 0, dNRegpenOthPDCHs = 0;
		String nonRegPenOthproCheSub = "";

		for (int indx = 0; indx < NonRegPenRemOthPDChList.size(); indx++) {

			if (!nonRegPenOthproCheSub.equalsIgnoreCase(NonRegPenRemOthPDChList.get(indx).getFinalRemark())) {
				if ((nonRegPenOthproCheSub != null && !nonRegPenOthproCheSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthPDCHSub1.setCellValue(nonRegPenOthproCheSub);
					headerCellNonRegPenOthPDCHSub1.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub2.setCellValue(dNRegpenOthPDCHs15 == 0 ? "" : dNRegpenOthPDCHs15 + "");
					headerCellNonRegPenOthPDCHSub2.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub3.setCellValue(dNRegpenOthPDCHs11 == 0 ? "" : dNRegpenOthPDCHs11 + "");
					headerCellNonRegPenOthPDCHSub3.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub4.setCellValue(dNRegpenOthPDCHs7 == 0 ? "" : dNRegpenOthPDCHs7 + "");
					headerCellNonRegPenOthPDCHSub4.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub5.setCellValue(dNRegpenOthPDCHs5 == 0 ? "" : dNRegpenOthPDCHs5 + "");
					headerCellNonRegPenOthPDCHSub5.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub6.setCellValue(dNRegpenOthPDCHs2 == 0 ? "" : dNRegpenOthPDCHs2 + "");
					headerCellNonRegPenOthPDCHSub6.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub7.setCellValue(dNRegpenOthPDCHs == 0 ? "" : dNRegpenOthPDCHs + "");
					headerCellNonRegPenOthPDCHSub7.setCellStyle(style31);

					headerCellNonRegPenOthPDCHSub8.setCellValue(dNRegpenOthPDCHs15 + dNRegpenOthPDCHs11
							+ dNRegpenOthPDCHs7 + dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs);
					headerCellNonRegPenOthPDCHSub8.setCellStyle(style31);
				}

				nonRegPenOthproCheSub = NonRegPenRemOthPDChList.get(indx).getFinalRemark();

				dNRegpenOthPDCHs15 = 0;
				dNRegpenOthPDCHs11 = 0;
				dNRegpenOthPDCHs7 = 0;
				dNRegpenOthPDCHs5 = 0;
				dNRegpenOthPDCHs2 = 0;
				dNRegpenOthPDCHs = 0;

			}

//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

			if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dNRegpenOthPDCHs15 += NonRegPenRemOthPDChList.get(indx).getCount();
			} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dNRegpenOthPDCHs11 += NonRegPenRemOthPDChList.get(indx).getCount();
			} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthPDCHs7 += NonRegPenRemOthPDChList.get(indx).getCount();
			} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthPDCHs5 += NonRegPenRemOthPDChList.get(indx).getCount();
			} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthPDCHs2 += NonRegPenRemOthPDChList.get(indx).getCount();
			} else if (NonRegPenRemOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthPDCHs += NonRegPenRemOthPDChList.get(indx).getCount();
			}
		}

		if (nonRegPenOthproCheSub != null && !nonRegPenOthproCheSub.equals("")) {
			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthPDCHSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthPDCHSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthPDCHSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthPDCHSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthPDCHSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthPDCHSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthPDCHSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthPDCHSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthPDCHSub1.setCellValue(nonRegPenOthproCheSub);
			headerCellNonRegPenOthPDCHSub1.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub2.setCellValue(dNRegpenOthPDCHs15 == 0 ? "" : dNRegpenOthPDCHs15 + "");
			headerCellNonRegPenOthPDCHSub2.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub3.setCellValue(dNRegpenOthPDCHs11 == 0 ? "" : dNRegpenOthPDCHs11 + "");
			headerCellNonRegPenOthPDCHSub3.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub4.setCellValue(dNRegpenOthPDCHs7 == 0 ? "" : dNRegpenOthPDCHs7 + "");
			headerCellNonRegPenOthPDCHSub4.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub5.setCellValue(dNRegpenOthPDCHs5 == 0 ? "" : dNRegpenOthPDCHs5 + "");
			headerCellNonRegPenOthPDCHSub5.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub6.setCellValue(dNRegpenOthPDCHs2 == 0 ? "" : dNRegpenOthPDCHs2 + "");
			headerCellNonRegPenOthPDCHSub6.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub7.setCellValue(dNRegpenOthPDCHs == 0 ? "" : dNRegpenOthPDCHs + "");
			headerCellNonRegPenOthPDCHSub7.setCellStyle(style31);

			headerCellNonRegPenOthPDCHSub8.setCellValue(dNRegpenOthPDCHs15 + dNRegpenOthPDCHs11 + dNRegpenOthPDCHs7
					+ dNRegpenOthPDCHs5 + dNRegpenOthPDCHs2 + dNRegpenOthPDCHs);
			headerCellNonRegPenOthPDCHSub8.setCellStyle(style31);
		}
		}
		// ===========================================================================================================================
		// NOn Regulatory - Pending Remark's Other Channel (Prodata mumbai)

		int dnrprOthcc15 = 0, dnrprOthcc11 = 0, dnrprOthcc7 = 0, dnrprOthcc5 = 0, dnrprOthcc2 = 0, dnrprOthcc = 0;
		String nonregPenRemOthCMCh = "CAMS - CHENNAI";
		
		if(NonRegPenRemOthCACHCount.size()>0) {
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
			} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dnrprOthcc7 += NonRegPenRemOthCACHCount.get(indx).getCount();
			} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrprOthcc5 += NonRegPenRemOthCACHCount.get(indx).getCount();
			} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrprOthcc2 += NonRegPenRemOthCACHCount.get(indx).getCount();
			} else if (NonRegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrprOthcc += NonRegPenRemOthCACHCount.get(indx).getCount();
			}

			headerCellNonRegPenOthCMCh.setCellValue(nonregPenRemOthCMCh);
			headerCellNonRegPenOthCMCh.setCellStyle(style32);

			headerCellNonRegPenOthCMCh1.setCellValue(dnrprOthcc15 == 0 ? "" : dnrprOthcc15 + "");
			headerCellNonRegPenOthCMCh1.setCellStyle(style32);

			headerCellNonRegPenOthCMCh2.setCellValue(dnrprOthcc11 == 0 ? "" : dnrprOthcc11 + "");
			headerCellNonRegPenOthCMCh2.setCellStyle(style32);

			headerCellNonRegPenOthCMCh3.setCellValue(dnrprOthcc7 == 0 ? "" : dnrprOthcc7 + "");
			headerCellNonRegPenOthCMCh3.setCellStyle(style32);

			headerCellNonRegPenOthCMCh4.setCellValue(dnrprOthcc5 == 0 ? "" : dnrprOthcc5 + "");
			headerCellNonRegPenOthCMCh4.setCellStyle(style32);

			headerCellNonRegPenOthCMCh5.setCellValue(dnrprOthcc2 == 0 ? "" : dnrprOthcc2 + "");
			headerCellNonRegPenOthCMCh5.setCellStyle(style32);

			headerCellNonRegPenOthCMCh6.setCellValue(dnrprOthcc == 0 ? "" : dnrprOthcc + "");
			headerCellNonRegPenOthCMCh6.setCellStyle(style32);

			headerCellNonRegPenOthCMCh7
					.setCellValue(dnrprOthcc15 + dnrprOthcc11 + dnrprOthcc7 + dnrprOthcc5 + dnrprOthcc2 + dnrprOthcc);
			headerCellNonRegPenOthCMCh7.setCellStyle(style32);

		}

		// Regulatory - Pending Remark's (Cams  Chenni) Subtype

//   		

		int dNRegpenOthCACHs15 = 0, dNRegpenOthCACHs11 = 0, dNRegpenOthCACHs7 = 0, dNRegpenOthCACHs5 = 0,
				dNRegpenOthCACHs2 = 0, dNRegpenOthCACHs = 0;
		String nonRegPenOthCamsCheSub = "";

		for (int indx = 0; indx < NonRegPenRemOthCAChList.size(); indx++) {

			if (!nonRegPenOthCamsCheSub.equalsIgnoreCase(NonRegPenRemOthCAChList.get(indx).getFinalRemark())) {
				if ((nonRegPenOthCamsCheSub != null && !nonRegPenOthCamsCheSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthCACHSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthCACHSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthCACHSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthCACHSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthCACHSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthCACHSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthCACHSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthCACHSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthCACHSub1.setCellValue(nonRegPenOthCamsCheSub);
					headerCellNonRegPenOthCACHSub1.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub2.setCellValue(dNRegpenOthCACHs15 == 0 ? "" : dNRegpenOthCACHs15 + "");
					headerCellNonRegPenOthCACHSub2.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub3.setCellValue(dNRegpenOthCACHs11 == 0 ? "" : dNRegpenOthCACHs11 + "");
					headerCellNonRegPenOthCACHSub3.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub4.setCellValue(dNRegpenOthCACHs7 == 0 ? "" : dNRegpenOthCACHs7 + "");
					headerCellNonRegPenOthCACHSub4.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub5.setCellValue(dNRegpenOthCACHs5 == 0 ? "" : dNRegpenOthCACHs5 + "");
					headerCellNonRegPenOthCACHSub5.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub6.setCellValue(dNRegpenOthCACHs2 == 0 ? "" : dNRegpenOthCACHs2 + "");
					headerCellNonRegPenOthCACHSub6.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub7.setCellValue(dNRegpenOthCACHs == 0 ? "" : dNRegpenOthCACHs + "");
					headerCellNonRegPenOthCACHSub7.setCellStyle(style31);

					headerCellNonRegPenOthCACHSub8.setCellValue(dNRegpenOthCACHs15 + dNRegpenOthCACHs11
							+ dNRegpenOthCACHs7 + dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs);
					headerCellNonRegPenOthCACHSub8.setCellStyle(style31);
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
			} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthCACHs7 += NonRegPenRemOthCAChList.get(indx).getCount();
			} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthCACHs5 += NonRegPenRemOthCAChList.get(indx).getCount();
			} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthCACHs2 += NonRegPenRemOthCAChList.get(indx).getCount();
			} else if (NonRegPenRemOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthCACHs += NonRegPenRemOthCAChList.get(indx).getCount();
			}
		}

		if (nonRegPenOthCamsCheSub != null && !nonRegPenOthCamsCheSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthCACHSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthCACHSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthCACHSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthCACHSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthCACHSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthCACHSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthCACHSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthCACHSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthCACHSub1.setCellValue(nonRegPenOthCamsCheSub);
			headerCellNonRegPenOthCACHSub1.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub2.setCellValue(dNRegpenOthCACHs15 == 0 ? "" : dNRegpenOthCACHs15 + "");
			headerCellNonRegPenOthCACHSub2.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub3.setCellValue(dNRegpenOthCACHs11 == 0 ? "" : dNRegpenOthCACHs11 + "");
			headerCellNonRegPenOthCACHSub3.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub4.setCellValue(dNRegpenOthCACHs7 == 0 ? "" : dNRegpenOthCACHs7 + "");
			headerCellNonRegPenOthCACHSub4.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub5.setCellValue(dNRegpenOthCACHs5 == 0 ? "" : dNRegpenOthCACHs5 + "");
			headerCellNonRegPenOthCACHSub5.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub6.setCellValue(dNRegpenOthCACHs2 == 0 ? "" : dNRegpenOthCACHs2 + "");
			headerCellNonRegPenOthCACHSub6.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub7.setCellValue(dNRegpenOthCACHs == 0 ? "" : dNRegpenOthCACHs + "");
			headerCellNonRegPenOthCACHSub7.setCellStyle(style31);

			headerCellNonRegPenOthCACHSub8.setCellValue(dNRegpenOthCACHs15 + dNRegpenOthCACHs11 + dNRegpenOthCACHs7
					+ dNRegpenOthCACHs5 + dNRegpenOthCACHs2 + dNRegpenOthCACHs);
			headerCellNonRegPenOthCACHSub8.setCellStyle(style31);
		}
	
		}
		
		// ===========================================================================================================================
		// NOn Regulatory - Pending Remark's Other Channel (Prodata mumbai)

		int dnrprOthpm15 = 0, dnrprOthpm11 = 0, dnrprOthpm7 = 0, dnrprOthpm5 = 0, dnrprOthpm2 = 0, dnrprOthpm = 0;
		String nonregPenRemOthPM = "PRODATA - MUMBAI";

		if(NonRegPenRemOthPDMuCount.size()>0) {
			++prorow;
		
		for (int indx = 0; indx <NonRegPenRemOthPDMuCount.size(); indx++) {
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
//   							 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());

			if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dnrprOthpm15 += NonRegPenRemOthPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dnrprOthpm11 += NonRegPenRemOthPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dnrprOthpm7 += NonRegPenRemOthPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrprOthpm5 += NonRegPenRemOthPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrprOthpm2 += NonRegPenRemOthPDMuCount.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrprOthpm += NonRegPenRemOthPDMuCount.get(indx).getCount();
			}

			headerCellNonRegPenOthPRMU.setCellValue(nonregPenRemOthPM);
			headerCellNonRegPenOthPRMU.setCellStyle(style32);

			headerCellNonRegPenOthPRMU1.setCellValue(dnrprOthpm15 == 0 ? "" : dnrprOthpm15 + "");
			headerCellNonRegPenOthPRMU1.setCellStyle(style32);

			headerCellNonRegPenOthPRMU2.setCellValue(dnrprOthpm11 == 0 ? "" : dnrprOthpm11 + "");
			headerCellNonRegPenOthPRMU2.setCellStyle(style32);

			headerCellNonRegPenOthPRMU3.setCellValue(dnrprOthpm7 == 0 ? "" : dnrprOthpm7 + "");
			headerCellNonRegPenOthPRMU3.setCellStyle(style32);

			headerCellNonRegPenOthPRMU4.setCellValue(dnrprOthpm5 == 0 ? "" : dnrprOthpm5 + "");
			headerCellNonRegPenOthPRMU4.setCellStyle(style32);

			headerCellNonRegPenOthPRMU5.setCellValue(dnrprOthpm2 == 0 ? "" : dnrprOthpm2 + "");
			headerCellNonRegPenOthPRMU5.setCellStyle(style32);

			headerCellNonRegPenOthPRMU6.setCellValue(dnrprOthpm == 0 ? "" : dnrprOthpm + "");
			headerCellNonRegPenOthPRMU6.setCellStyle(style32);

			headerCellNonRegPenOthPRMU7
					.setCellValue(dnrprOthpm15 + dnrprOthpm11 + dnrprOthpm7 + dnrprOthpm5 + dnrprOthpm2 + dnrprOthpm);
			headerCellNonRegPenOthPRMU7.setCellStyle(style32);

		}

		// Regulatory - Pending Remark's (Prodata Mumbai) Subtype

//   		

		int dNRegpenOthPRMUs15 = 0, dNRegpenOthPRMUs11 = 0, dNRegpenOthPRMUs7 = 0, dNRegpenOthPRMUs5 = 0,
				dNRegpenOthPRMUs2 = 0, dNRegpenOthPRMUs = 0;
		String nonRegPenOthPRMUSub = "";

		for (int indx = 0; indx < NonRegPenRemOthPDMuList.size(); indx++) {

			if (!nonRegPenOthPRMUSub.equalsIgnoreCase(NonRegPenRemOthPDMuList.get(indx).getFinalRemark())) {
				if ((nonRegPenOthPRMUSub != null && !nonRegPenOthPRMUSub.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthPRMUSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthPRMUSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthPRMUSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthPRMUSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthPRMUSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthPRMUSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthPRMUSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthPRMUSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthPRMUSub1.setCellValue(nonRegPenOthPRMUSub);
					headerCellNonRegPenOthPRMUSub1.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub2.setCellValue(dNRegpenOthPRMUs15 == 0 ? "" : dNRegpenOthPRMUs15 + "");
					headerCellNonRegPenOthPRMUSub2.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub3.setCellValue(dNRegpenOthPRMUs11 == 0 ? "" : dNRegpenOthPRMUs11 + "");
					headerCellNonRegPenOthPRMUSub3.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub4.setCellValue(dNRegpenOthPRMUs7 == 0 ? "" : dNRegpenOthPRMUs7 + "");
					headerCellNonRegPenOthPRMUSub4.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub5.setCellValue(dNRegpenOthPRMUs5 == 0 ? "" : dNRegpenOthPRMUs5 + "");
					headerCellNonRegPenOthPRMUSub5.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub6.setCellValue(dNRegpenOthPRMUs2 == 0 ? "" : dNRegpenOthPRMUs2 + "");
					headerCellNonRegPenOthPRMUSub6.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub7.setCellValue(dNRegpenOthPRMUs == 0 ? "" : dNRegpenOthPRMUs + "");
					headerCellNonRegPenOthPRMUSub7.setCellStyle(style31);

					headerCellNonRegPenOthPRMUSub8.setCellValue(dNRegpenOthPRMUs15 + dNRegpenOthPRMUs11
							+ dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs);
					headerCellNonRegPenOthPRMUSub8.setCellStyle(style31);
				}

				nonRegPenOthPRMUSub = NonRegPenRemOthPDMuList.get(indx).getFinalRemark();

				dNRegpenOthPRMUs15 = 0;
				dNRegpenOthPRMUs11 = 0;
				dNRegpenOthPRMUs7 = 0;
				dNRegpenOthPRMUs5 = 0;
				dNRegpenOthPRMUs2 = 0;
				dNRegpenOthPRMUs = 0;

			}

//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
//   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());

			if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
				dNRegpenOthPRMUs15 += NonRegPenRemOthPDMuList.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
				dNRegpenOthPRMUs11 += NonRegPenRemOthPDMuList.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthPRMUs7 += NonRegPenRemOthPDMuList.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthPRMUs5 += NonRegPenRemOthPDMuList.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthPRMUs2 += NonRegPenRemOthPDMuList.get(indx).getCount();
			} else if (NonRegPenRemOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthPRMUs += NonRegPenRemOthPDMuList.get(indx).getCount();
			}
		}

		if (nonRegPenOthPRMUSub != null && !nonRegPenOthPRMUSub.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthPRMUSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthPRMUSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthPRMUSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthPRMUSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthPRMUSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthPRMUSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthPRMUSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthPRMUSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthPRMUSub1.setCellValue(nonRegPenOthPRMUSub);
			headerCellNonRegPenOthPRMUSub1.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub2.setCellValue(dNRegpenOthPRMUs15 == 0 ? "" : dNRegpenOthPRMUs15 + "");
			headerCellNonRegPenOthPRMUSub2.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub3.setCellValue(dNRegpenOthPRMUs11 == 0 ? "" : dNRegpenOthPRMUs11 + "");
			headerCellNonRegPenOthPRMUSub3.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub4.setCellValue(dNRegpenOthPRMUs7 == 0 ? "" : dNRegpenOthPRMUs7 + "");
			headerCellNonRegPenOthPRMUSub4.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub5.setCellValue(dNRegpenOthPRMUs5 == 0 ? "" : dNRegpenOthPRMUs5 + "");
			headerCellNonRegPenOthPRMUSub5.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub6.setCellValue(dNRegpenOthPRMUs2 == 0 ? "" : dNRegpenOthPRMUs2 + "");
			headerCellNonRegPenOthPRMUSub6.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub7.setCellValue(dNRegpenOthPRMUs == 0 ? "" : dNRegpenOthPRMUs + "");
			headerCellNonRegPenOthPRMUSub7.setCellStyle(style31);

			headerCellNonRegPenOthPRMUSub8.setCellValue(dNRegpenOthPRMUs15 + dNRegpenOthPRMUs11
					+ dNRegpenOthPRMUs7 + dNRegpenOthPRMUs5 + dNRegpenOthPRMUs2 + dNRegpenOthPRMUs);
			headerCellNonRegPenOthPRMUSub8.setCellStyle(style31);

		}
		}
		// ===========================================================================================================================
		
		// Non Regulatory - Pending Remark's Other channel Count (DGSL)

		int dnrprOthdl15 = 0, dnrprOthdl11 = 0, dnrprOthdl7 = 0, dnrprOthdl5 = 0, dnrprOthdl2 = 0, dnrprOthdl = 0;
		String nonRegPenRemOthDGCl = "DGSL";
		if( NonRegPenRemOthDGCLCount.size()>0) {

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
			} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
																										// count
				dnrprOthdl7 += NonRegPenRemOthDGCLCount.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dnrprOthdl5 += NonRegPenRemOthDGCLCount.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dnrprOthdl2 += NonRegPenRemOthDGCLCount.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dnrprOthdl += NonRegPenRemOthDGCLCount.get(indx).getCount();
			}

			headerCellNonRegPenDGCL.setCellValue(nonRegPenRemOthDGCl);
			headerCellNonRegPenDGCL.setCellStyle(style32);

			headerCellNonRegPenDGCL1.setCellValue(dnrprOthdl15 == 0 ? "" : dnrprOthdl15 + "");
			headerCellNonRegPenDGCL1.setCellStyle(style32);

			headerCellNonRegPenDGCL2.setCellValue(dnrprOthdl11 == 0 ? "" : dnrprOthdl11 + "");
			headerCellNonRegPenDGCL2.setCellStyle(style32);

			headerCellNonRegPenDGCL3.setCellValue(dnrprOthdl7 == 0 ? "" : dnrprOthdl7 + "");
			headerCellNonRegPenDGCL3.setCellStyle(style32);

			headerCellNonRegPenDGCL4.setCellValue(dnrprOthdl5 == 0 ? "" : dnrprOthdl5 + "");
			headerCellNonRegPenDGCL4.setCellStyle(style32);

			headerCellNonRegPenDGCL5.setCellValue(dnrprOthdl2 == 0 ? "" : dnrprOthdl2 + "");
			headerCellNonRegPenDGCL5.setCellStyle(style32);

			headerCellNonRegPenDGCL6.setCellValue(dnrprOthdl == 0 ? "" : dnrprOthdl + "");
			headerCellNonRegPenDGCL6.setCellStyle(style32);

			headerCellNonRegPenDGCL7
					.setCellValue(dnrprOthdl15 + dnrprOthdl11 + dnrprOthdl7 + dnrprOthdl5 + dnrprOthdl2 + dnrprOthdl);
			headerCellNonRegPenDGCL7.setCellStyle(style32);
		}

		// Non Regulatory - Pending Remark's Other Channel(DGCL) Subtype

	
		int dNRegpenOthDGCLs15 = 0, dNRegpenOthDGCLs11 = 0, dNRegpenOthDGCLs7 = 0, dNRegpenOthDGCLs5 = 0,
				dNRegpenOthDGCLs2 = 0, dNRegpenOthDGCLs = 0;
		String nonRegPenRemOthDGCL = "";

		for (int indx = 0; indx < NonRegPenRemOthDGCLList.size(); indx++) {

			if (!nonRegPenRemOthDGCL.equalsIgnoreCase(NonRegPenRemOthDGCLList.get(indx).getFinalRemark())) {
				if ((nonRegPenRemOthDGCL != null && !nonRegPenRemOthDGCL.equals(""))) {

					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
					XSSFCell headerCellNonRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
					XSSFCell headerCellNonRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
					XSSFCell headerCellNonRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
					XSSFCell headerCellNonRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
					XSSFCell headerCellNonRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
					XSSFCell headerCellNonRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
					XSSFCell headerCellNonRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
					XSSFCell headerCellNonRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

					headerCellNonRegPenOthDGCLSub1.setCellValue(nonRegPenRemOthDGCL);
					headerCellNonRegPenOthDGCLSub1.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub2.setCellValue(dNRegpenOthDGCLs15 == 0 ? "" : dNRegpenOthDGCLs15 + "");
					headerCellNonRegPenOthDGCLSub2.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub3.setCellValue(dNRegpenOthDGCLs11 == 0 ? "" : dNRegpenOthDGCLs11 + "");
					headerCellNonRegPenOthDGCLSub3.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub4.setCellValue(dNRegpenOthDGCLs7 == 0 ? "" : dNRegpenOthDGCLs7 + "");
					headerCellNonRegPenOthDGCLSub4.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub5.setCellValue(dNRegpenOthDGCLs5 == 0 ? "" : dNRegpenOthDGCLs5 + "");
					headerCellNonRegPenOthDGCLSub5.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub6.setCellValue(dNRegpenOthDGCLs2 == 0 ? "" : dNRegpenOthDGCLs2 + "");
					headerCellNonRegPenOthDGCLSub6.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub7.setCellValue(dNRegpenOthDGCLs == 0 ? "" : dNRegpenOthDGCLs + "");
					headerCellNonRegPenOthDGCLSub7.setCellStyle(style31);

					headerCellNonRegPenOthDGCLSub8.setCellValue(dNRegpenOthDGCLs15 + dNRegpenOthDGCLs11
							+ dNRegpenOthDGCLs7 + dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs);
					headerCellNonRegPenOthDGCLSub8.setCellStyle(style31);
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
			} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
				dNRegpenOthDGCLs7 += NonRegPenRemOthDGCLList.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
				dNRegpenOthDGCLs5 += NonRegPenRemOthDGCLList.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
				dNRegpenOthDGCLs2 += NonRegPenRemOthDGCLList.get(indx).getCount();
			} else if (NonRegPenRemOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
				dNRegpenOthDGCLs += NonRegPenRemOthDGCLList.get(indx).getCount();
			}
		}

		if (nonRegPenRemOthDGCL != null && !nonRegPenRemOthDGCL.equals("")) {

			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
			XSSFCell headerCellNonRegPenOthDGCLSub1 = rowHeadernros.createCell(0);
			XSSFCell headerCellNonRegPenOthDGCLSub2 = rowHeadernros.createCell(1);
			XSSFCell headerCellNonRegPenOthDGCLSub3 = rowHeadernros.createCell(2);
			XSSFCell headerCellNonRegPenOthDGCLSub4 = rowHeadernros.createCell(3);
			XSSFCell headerCellNonRegPenOthDGCLSub5 = rowHeadernros.createCell(4);
			XSSFCell headerCellNonRegPenOthDGCLSub6 = rowHeadernros.createCell(5);
			XSSFCell headerCellNonRegPenOthDGCLSub7 = rowHeadernros.createCell(6);
			XSSFCell headerCellNonRegPenOthDGCLSub8 = rowHeadernros.createCell(7);

			headerCellNonRegPenOthDGCLSub1.setCellValue(nonRegPenRemOthDGCL);
			headerCellNonRegPenOthDGCLSub1.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub2.setCellValue(dNRegpenOthDGCLs15 == 0 ? "" : dNRegpenOthDGCLs15 + "");
			headerCellNonRegPenOthDGCLSub2.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub3.setCellValue(dNRegpenOthDGCLs11 == 0 ? "" : dNRegpenOthDGCLs11 + "");
			headerCellNonRegPenOthDGCLSub3.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub4.setCellValue(dNRegpenOthDGCLs7 == 0 ? "" : dNRegpenOthDGCLs7 + "");
			headerCellNonRegPenOthDGCLSub4.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub5.setCellValue(dNRegpenOthDGCLs5 == 0 ? "" : dNRegpenOthDGCLs5 + "");
			headerCellNonRegPenOthDGCLSub5.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub6.setCellValue(dNRegpenOthDGCLs2 == 0 ? "" : dNRegpenOthDGCLs2 + "");
			headerCellNonRegPenOthDGCLSub6.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub7.setCellValue(dNRegpenOthDGCLs == 0 ? "" : dNRegpenOthDGCLs + "");
			headerCellNonRegPenOthDGCLSub7.setCellStyle(style31);

			headerCellNonRegPenOthDGCLSub8.setCellValue(dNRegpenOthDGCLs15 + dNRegpenOthDGCLs11 + dNRegpenOthDGCLs7
					+ dNRegpenOthDGCLs5 + dNRegpenOthDGCLs2 + dNRegpenOthDGCLs);
			headerCellNonRegPenOthDGCLSub8.setCellStyle(style31);

		}
		}
		// ===========================================================================================================================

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

		grandTotalNonRegPenCell2.setCellValue(dnrpic15 + dnrpoc15);
		grandTotalNonRegPenCell2.setCellStyle(style30);

		grandTotalNonRegPenCell3.setCellValue(dnrpic11 + dnrpoc11);
		grandTotalNonRegPenCell3.setCellStyle(style30);

		grandTotalNonRegPenCell4.setCellValue(dnrpicp7 + dnrpoc7);
		grandTotalNonRegPenCell4.setCellStyle(style30);

		grandTotalNonRegPenCell5.setCellValue(dnrpicp5 + dnrpoc5);
		grandTotalNonRegPenCell5.setCellStyle(style30);

		grandTotalNonRegPenCell6.setCellValue(dnrpic2 + dnrpoc2);
		grandTotalNonRegPenCell6.setCellStyle(style30);

		grandTotalNonRegPenCell7.setCellValue(dnrpic + dnrpoc1);
		grandTotalNonRegPenCell7.setCellStyle(style30);

		grandTotalNonRegPenCell8.setCellValue((dnrpic15 + dnrpic11 + dnrpicp7 + dnrpicp5 + dnrpic2 + dnrpic)
				+ (dnrpoc15 + dnrpoc11 + dnrpoc7 + dnrpoc5 + dnrpoc2 + dnrpoc1));
		grandTotalNonRegPenCell8.setCellStyle(style30);

		// ===========================================================================================================================

	}

//      private void sevRegPenReasonSubTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
//   	   
//    	++prorow;
//    	
//   		List<FinopsPayoutMisModel> RegIcicount = finopsMISRepoImpl.MisRegIciCount("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenRemPDMuCount = finopsMISRepoImpl.MisRegPenRemIcPDMUCount("Regulatory");
//
//   	    List<FinopsPayoutMisModel> RegPenReasPDMuList = finopsMISRepoImpl.MisPivotReasonPenRemIcList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasIcCAChList = finopsMISRepoImpl.MisPivotRegPenReasonIcCACHList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasIcPDChList = finopsMISRepoImpl.MisPivotRegPenReasonIcPDCHList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasoIcDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonIcDGCLList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasOthPDMuList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDMUList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasOthPDChList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDCHList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasOthDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonOthDGCLList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasOthCAChList = finopsMISRepoImpl.MisPivotRegPenReasonOthCACHList("Regulatory");
//
//   		List<FinopsPayoutMisModel> RegPenReasOthCAMUList = finopsMISRepoImpl.MisPivotRegPenReasonOthCAMUList("Regulatory");
//   		
//   		List<FinopsPayoutMisModel> RegPenReasonOthipruList = finopsMISRepoImpl.MisPivotRegPenReasonOthIPRUList("Regulatory");
//   		
//
//   	   
////   	   ++prorow;
//   	   
//   	   
//   	   
//   	   
//   	   
//   	   XSSFFont font30 = workbook.createFont();
//   		font30.setFontName("Calibri");
//   		font30.setFontHeightInPoints((short) 11);
//   		font30.setBold(true);
//
//   		XSSFFont font31 = workbook.createFont();
//   		font31.setFontName("Calibri");
//   		font31.setColor(IndexedColors.WHITE.getIndex());
//   		font31.setBold(true);
//   		font31.setFontHeightInPoints((short) 11);
//
//   		XSSFFont font32 = workbook.createFont();
//   		font32.setFontName("Calibri");
//   		font32.setColor(IndexedColors.BLACK.getIndex());
//   		font32.setBold(true);
//   		font32.setFontHeightInPoints((short) 11);
//
//   		DataFormat fmt6 = workbook.createDataFormat();
//   		CellStyle cellStyle31 = workbook.createCellStyle();
//   		cellStyle31.setDataFormat(fmt6.getFormat("@"));
//
//   		XSSFCellStyle style30 = workbook.createCellStyle();
//   		style30.setFont(font31);
//   		style30.setDataFormat(fmt6.getFormat("@"));
//   		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//   		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
//   		style30.setBorderTop(BorderStyle.THIN);
//   		style30.setBorderBottom(BorderStyle.THIN);
//   		style30.setBorderRight(BorderStyle.THIN);
//   		style30.setBorderLeft(BorderStyle.THIN);
////   		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
//
//   		XSSFCellStyle style32 = workbook.createCellStyle();
//   		style32.setFont(font32);
//   		style32.setDataFormat(fmt6.getFormat("@"));
//   		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//   		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
//   		style32.setBorderTop(BorderStyle.THIN);
//   		style32.setBorderBottom(BorderStyle.THIN);
//   		style32.setBorderRight(BorderStyle.THIN);
//   		style32.setBorderLeft(BorderStyle.THIN);
//
//   		XSSFCellStyle style31 = workbook.createCellStyle();
//   		style31.setFont(font30);
//   		style31.setDataFormat(fmt6.getFormat("@"));
//   		style31.setBorderTop(BorderStyle.THIN);
//   		style31.setBorderBottom(BorderStyle.THIN);
//   		style31.setBorderRight(BorderStyle.THIN);
//   		style31.setBorderLeft(BorderStyle.THIN);
////   		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
//
//   		
//   	    XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
//   		XSSFCell TatOpenCellnonReg = TATOpenCallsRowNR.createCell(0);
//
//
//   		TatOpenCellnonReg.setCellValue("'TAT Wise Sub Types Open Call Remark's  as of ");
//   		TatOpenCellnonReg.setCellStyle(style30);
//
//
//
//
//   		XSSFRow NonRegPendingRemRow= sheet1.createRow(++prorow);
//   		XSSFCell TatOpenNonRegCell1 = NonRegPendingRemRow.createCell(0);
//   		XSSFCell TatOpenNonRegCell2 = NonRegPendingRemRow.createCell(1);
//   		XSSFCell TatOpenNonRegCell3 = NonRegPendingRemRow.createCell(2);
//   		XSSFCell TatOpenNonRegCell4 = NonRegPendingRemRow.createCell(3);
//   		XSSFCell TatOpenNonRegCell5 = NonRegPendingRemRow.createCell(4);
//   		XSSFCell TatOpenNonRegCell6 = NonRegPendingRemRow.createCell(5);
//   		XSSFCell TatOpenNonRegCell7 = NonRegPendingRemRow.createCell(6);
//   		XSSFCell TatOpenNonRegCell8 = NonRegPendingRemRow.createCell(7);
//
//
//   		TatOpenNonRegCell1.setCellValue("Regulatory -  Pending Reason's");
//   		TatOpenNonRegCell1.setCellStyle(style30);
//
//   		TatOpenNonRegCell2.setCellValue("> 15 Days");
//   		TatOpenNonRegCell2.setCellStyle(style30);
//
//   		TatOpenNonRegCell3.setCellValue("11-15 Days");
//   		TatOpenNonRegCell3.setCellStyle(style30);
//
//   		TatOpenNonRegCell4.setCellValue("7-10 Days");
//   		TatOpenNonRegCell4.setCellStyle(style30);
//
//   		TatOpenNonRegCell5.setCellValue("5-6 Days");
//   		TatOpenNonRegCell5.setCellStyle(style30);
//
//   		TatOpenNonRegCell6.setCellValue("2-4 Days");
//   		TatOpenNonRegCell6.setCellStyle(style30);
//
//   		TatOpenNonRegCell7.setCellValue("0-1 Days");
//   		TatOpenNonRegCell7.setCellStyle(style30);
//
//   		TatOpenNonRegCell8.setCellValue("Grand Total");
//   		TatOpenNonRegCell8.setCellStyle(style30);
//   		
//   		
//   	
//      
//   		int drpic15 = 0, drpic11 = 0, drpicp7 = 0, drpicp5 = 0, drpic2 = 0, drpic = 0;
//   		String remarkrpic1 = "ICICI Channel";
//   		
//   		
////   	   ++prorow;
//
//   		for (int indx = 0; indx < RegIcicount.size(); indx++) {
//   			
//   			
//   			
//   			if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   				drpic15 = RegIcicount.get(indx).getCount();
//   			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   				drpic11 = RegIcicount.get(indx).getCount();
//   			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   				drpicp7 = RegIcicount.get(indx).getCount();
//   			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   				drpicp5 = RegIcicount.get(indx).getCount();
//   			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   				drpic2 = RegIcicount.get(indx).getCount();
//   			} else if (RegIcicount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   				drpic = RegIcicount.get(indx).getCount();
//   			}
//   			
//   		}
//   		
//			XSSFRow rowHeaderpdis = sheet1.createRow(++prorow);
//           	XSSFCell headerCellRegPenici = rowHeaderpdis.createCell(0);
//   			XSSFCell headerCellRegPenici1 = rowHeaderpdis.createCell(1);
//   			XSSFCell headerCellRegPenici2 = rowHeaderpdis.createCell(2);
//   			XSSFCell headerCellRegPenici3 = rowHeaderpdis.createCell(3);
//   			XSSFCell headerCellRegPenici4 = rowHeaderpdis.createCell(4);
//   			XSSFCell headerCellRegPenici5 = rowHeaderpdis.createCell(5);
//   			XSSFCell headerCellRegPenici6 = rowHeaderpdis.createCell(6);
//   			XSSFCell headerCellRegPenici7 = rowHeaderpdis.createCell(7);
//   			
//   			
//   		
//   			
//   		
//
//   			headerCellRegPenici.setCellValue(remarkrpic1);
//   			headerCellRegPenici.setCellStyle(style32);
//
//   			headerCellRegPenici1.setCellValue(drpic15 == 0 ? "" : drpic15 + "");
//   			headerCellRegPenici1.setCellStyle(style32);
//
//   			headerCellRegPenici2.setCellValue(drpic11 == 0 ? "" : drpic11 + "");
//   			headerCellRegPenici2.setCellStyle(style32);
//
//   			headerCellRegPenici3.setCellValue(drpicp7 == 0 ? "" : drpicp7 + "");
//   			headerCellRegPenici3.setCellStyle(style32);
//
//   			headerCellRegPenici4.setCellValue(drpicp5 == 0 ? "" : drpicp5 + "");
//   			headerCellRegPenici4.setCellStyle(style32);
//
//   			headerCellRegPenici5.setCellValue(drpic2 == 0 ? "" : drpic2 + "");
//   			headerCellRegPenici5.setCellStyle(style32);
//
//   			headerCellRegPenici6.setCellValue(drpic == 0 ? "" : drpic + "");
//   			headerCellRegPenici6.setCellStyle(style32);
//
//   			headerCellRegPenici7.setCellValue(drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic);
//   			headerCellRegPenici7.setCellStyle(style32);
//
////   			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
////   			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());
//
//   			
//   		
//
//   	
//   		
//   	
//   //// ===========================================================================================================================
//   		// Regulatory - Pending Reason(PRODATA - MUMBAI) count
//   		
//   		int drprpm15 = 0, drprpm11 = 0, drprpm7 = 0, drprpm5 = 0, drprpm2 = 0, drprpm = 0;
//   		String regPenRemPDMu = "PRODATA - MUMBAI";
//   	
//   		
//
//   		
//   				for (int indx = 0; indx < RegPenRemPDMuCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegResPdMu = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegResPdMu1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegResPdMu2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegResPdMu3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegResPdMu4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegResPdMu5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegResPdMu6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegResPdMu7 = rowHeaderpd.createCell(7);
//
//   				
//
////   					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
////   					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());
//
//   					if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprpm15 = RegPenRemPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprpm11 = RegPenRemPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   						drprpm7 = RegPenRemPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprpm5 = RegPenRemPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprpm2 = RegPenRemPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprpm = RegPenRemPDMuCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegResPdMu.setCellValue(regPenRemPDMu);
//   					headerCellRegResPdMu.setCellStyle(style32);
//
//   					headerCellRegResPdMu1.setCellValue(drprpm15 == 0 ? "" : drprpm15 + "");
//   					headerCellRegResPdMu1.setCellStyle(style32);
//
//   					headerCellRegResPdMu2.setCellValue(drprpm11 == 0 ? "" : drprpm11 + "");
//   					headerCellRegResPdMu2.setCellStyle(style32);
//
//   					headerCellRegResPdMu3.setCellValue(drprpm7 == 0 ? "" : drprpm7 + "");
//   					headerCellRegResPdMu3.setCellStyle(style32);
//
//   					headerCellRegResPdMu4.setCellValue(drprpm5 == 0 ? "" : drprpm5 + "");
//   					headerCellRegResPdMu4.setCellStyle(style32);
//
//   					headerCellRegResPdMu5.setCellValue(drprpm2 == 0 ? "" : drprpm2 + "");
//   					headerCellRegResPdMu5.setCellStyle(style32);
//
//   					headerCellRegResPdMu6.setCellValue(drprpm == 0 ? "" : drprpm + "");
//   					headerCellRegResPdMu6.setCellStyle(style32);
//
//   					headerCellRegResPdMu7.setCellValue(drprpm15 + drprpm11 + drprpm7 + drprpm5 + drprpm2 + drprpm);
//   					headerCellRegResPdMu7.setCellStyle(style32);
//   				}
//
//   				// Regulatory - Pending Reason (PRODATA - MUMBAI) Subtype
//   	
//   				int dRegpenResics15 = 0, dRegpenResics11 = 0, dRegpenResics7 = 0, dRegpenResics5 = 0, dRegpenResics2 = 0,
//   						dRegpenResics = 0;
//   				String remarkRegPenResICSub = "";
//   				
//   				for (int indx = 0; indx < RegPenReasPDMuList.size(); indx++) {
//
//   					if (!remarkRegPenResICSub.equalsIgnoreCase(RegPenReasPDMuList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenResICSub != null && !remarkRegPenResICSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenResICSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenResICSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenResICSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenResICSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenResICSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenResICSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenResICSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenResICSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenResICSub1.setCellValue(remarkRegPenResICSub);
//   							headerCellRegPenResICSub1.setCellStyle(style31);
//
//   							headerCellRegPenResICSub2.setCellValue(dRegpenResics15 == 0 ? "" : dRegpenResics15 + "");
//   							headerCellRegPenResICSub2.setCellStyle(style31);
//
//   							headerCellRegPenResICSub3.setCellValue(dRegpenResics11 == 0 ? "" : dRegpenResics11 + "");
//   							headerCellRegPenResICSub3.setCellStyle(style31);
//
//   							headerCellRegPenResICSub4.setCellValue(dRegpenResics7 == 0 ? "" : dRegpenResics7 + "");
//   							headerCellRegPenResICSub4.setCellStyle(style31);
//
//   							headerCellRegPenResICSub5.setCellValue(dRegpenResics5 == 0 ? "" : dRegpenResics5 + "");
//   							headerCellRegPenResICSub5.setCellStyle(style31);
//
//   							headerCellRegPenResICSub6.setCellValue(dRegpenResics2 == 0 ? "" : dRegpenResics2 + "");
//   							headerCellRegPenResICSub6.setCellStyle(style31);
//
//   							headerCellRegPenResICSub7.setCellValue(dRegpenResics == 0 ? "" : dRegpenResics + "");
//   							headerCellRegPenResICSub7.setCellStyle(style31);
//
//   							headerCellRegPenResICSub8.setCellValue(dRegpenResics15 + dRegpenResics11 + dRegpenResics7
//   									+ dRegpenResics5 + dRegpenResics2 + dRegpenResics);
//   							headerCellRegPenResICSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenResICSub = RegPenReasPDMuList.get(indx).getStandardRemark();
//
//   						dRegpenResics15 = 0;
//   						dRegpenResics11 = 0;
//   						dRegpenResics7 = 0;
//   						dRegpenResics5 = 0;
//   						dRegpenResics2 = 0;
//   						dRegpenResics = 0;
//
//   					}
//
//   					if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenResics15 += RegPenReasPDMuList.get(indx).getCount();
//   					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenResics11 += RegPenReasPDMuList.get(indx).getCount();
//   					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenResics7 += RegPenReasPDMuList.get(indx).getCount();
//   					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenResics5 += RegPenReasPDMuList.get(indx).getCount();
//   					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenResics2 += RegPenReasPDMuList.get(indx).getCount();
//   					} else if (RegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenResics += RegPenReasPDMuList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenResICSub != null && !remarkRegPenResICSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenResICSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenResICSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenResICSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenResICSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenResICSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenResICSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenResICSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenResICSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenResICSub1.setCellValue(remarkRegPenResICSub);
//   					headerCellRegPenResICSub1.setCellStyle(style31);
//
//   					headerCellRegPenResICSub2.setCellValue(dRegpenResics15 == 0 ? "" : dRegpenResics15 + "");
//   					headerCellRegPenResICSub2.setCellStyle(style31);
//
//   					headerCellRegPenResICSub3.setCellValue(dRegpenResics11 == 0 ? "" : dRegpenResics11 + "");
//   					headerCellRegPenResICSub3.setCellStyle(style31);
//
//   					headerCellRegPenResICSub4.setCellValue(dRegpenResics7 == 0 ? "" : dRegpenResics7 + "");
//   					headerCellRegPenResICSub4.setCellStyle(style31);
//
//   					headerCellRegPenResICSub5.setCellValue(dRegpenResics5 == 0 ? "" : dRegpenResics5 + "");
//   					headerCellRegPenResICSub5.setCellStyle(style31);
//
//   					headerCellRegPenResICSub6.setCellValue(dRegpenResics2 == 0 ? "" : dRegpenResics2 + "");
//   					headerCellRegPenResICSub6.setCellStyle(style31);
//
//   					headerCellRegPenResICSub7.setCellValue(dRegpenResics == 0 ? "" : dRegpenResics + "");
//   					headerCellRegPenResICSub7.setCellStyle(style31);
//
//   					headerCellRegPenResICSub8
//   							.setCellValue(dRegpenResics15 + dRegpenResics11 + dRegpenResics7 + dRegpenResics5 + dRegpenResics2 + dRegpenResics);
//   					headerCellRegPenResICSub8.setCellStyle(style31);
//
//   				}
//   				
//   				// ===========================================================================================================================
//   				// Regulatory - Pending Reason (CAMS - CHENNAI) count
//
//   			    List<FinopsPayoutMisModel> RegPenRemIcCACHCount =finopsMISRepoImpl.MisRegPenRemIcCACHCount("Regulatory");
//
//   				int drprcc15 = 0, drprcc11 = 0, drprcc7 = 0, drprcc5 = 0, drprcc2 = 0, drprcc = 0;
//   				String regPenRemCMCh = "CAMS - CHENNAI";
//   				
//   				
//   				
//   				for (int indx = 0; indx < RegPenRemIcCACHCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenResCMCh = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenResCMCh1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenResCMCh2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenResCMCh3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenResCMCh4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenResCMCh5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenResCMCh6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenResCMCh7 = rowHeaderpd.createCell(7);
//
//   				
////   								 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
////   								 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());
//
//   					if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprcc15 = RegPenRemIcCACHCount.get(indx).getCount();
//   					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprcc11 = RegPenRemIcCACHCount.get(indx).getCount();
//   					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						drprcc7 = RegPenRemIcCACHCount.get(indx).getCount();
//   					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprcc5 = RegPenRemIcCACHCount.get(indx).getCount();
//   					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprcc2 = RegPenRemIcCACHCount.get(indx).getCount();
//   					} else if (RegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprcc = RegPenRemIcCACHCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenResCMCh.setCellValue(regPenRemCMCh);
//   					headerCellRegPenResCMCh.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh1.setCellValue(drprcc15 == 0 ? "" : drprcc15 + "");
//   					headerCellRegPenResCMCh1.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh2.setCellValue(drprcc11 == 0 ? "" : drprcc11 + "");
//   					headerCellRegPenResCMCh2.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh3.setCellValue(drprcc7 == 0 ? "" : drprcc7 + "");
//   					headerCellRegPenResCMCh3.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh4.setCellValue(drprcc5 == 0 ? "" : drprcc5 + "");
//   					headerCellRegPenResCMCh4.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh5.setCellValue(drprcc2 == 0 ? "" : drprcc2 + "");
//   					headerCellRegPenResCMCh5.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh6.setCellValue(drprcc == 0 ? "" : drprcc + "");
//   					headerCellRegPenResCMCh6.setCellStyle(style32);
//
//   					headerCellRegPenResCMCh7.setCellValue(drprcc15 + drprcc11 + drprcc7 + drprcc5 + drprcc2 + drprcc);
//   					headerCellRegPenResCMCh7.setCellStyle(style32);
//
//   				}
//
//   				// Regulatory - Pending Reason (CAMS - CHENNAI) Subtype
//
//   				int dRegpenResIcCACHs15 = 0, dRegpenResIcCACHs11 = 0, dRegpenResIcCACHs7 = 0, dRegpenResIcCACHs5 = 0,
//   						dRegpenResIcCACHs2 = 0, dRegpenResIcCACHs = 0;
//   				String remarkRegPenResICamsCheSub = "";
//  
//   				for (int indx = 0; indx < RegPenReasIcCAChList.size(); indx++) {
//
//   					if (!remarkRegPenResICamsCheSub.equalsIgnoreCase(RegPenReasIcCAChList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenResICamsCheSub != null && !remarkRegPenResICamsCheSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenResICCACHSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenResICCACHSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenResICCACHSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenResICCACHSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenResICCACHSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenResICCACHSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenResICCACHSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenResICCACHSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenResICCACHSub1.setCellValue(remarkRegPenResICamsCheSub);
//   							headerCellRegPenResICCACHSub1.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub2
//   									.setCellValue(dRegpenResIcCACHs15 == 0 ? "" : dRegpenResIcCACHs15 + "");
//   							headerCellRegPenResICCACHSub2.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub3
//   									.setCellValue(dRegpenResIcCACHs11 == 0 ? "" : dRegpenResIcCACHs11 + "");
//   							headerCellRegPenResICCACHSub3.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub4.setCellValue(dRegpenResIcCACHs7 == 0 ? "" : dRegpenResIcCACHs7 + "");
//   							headerCellRegPenResICCACHSub4.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub5.setCellValue(dRegpenResIcCACHs5 == 0 ? "" : dRegpenResIcCACHs5 + "");
//   							headerCellRegPenResICCACHSub5.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub6.setCellValue(dRegpenResIcCACHs2 == 0 ? "" : dRegpenResIcCACHs2 + "");
//   							headerCellRegPenResICCACHSub6.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub7.setCellValue(dRegpenResIcCACHs == 0 ? "" : dRegpenResIcCACHs + "");
//   							headerCellRegPenResICCACHSub7.setCellStyle(style31);
//
//   							headerCellRegPenResICCACHSub8.setCellValue(dRegpenResIcCACHs15 + dRegpenResIcCACHs11
//   									+ dRegpenResIcCACHs7 + dRegpenResIcCACHs5 + dRegpenResIcCACHs2 + dRegpenResIcCACHs);
//   							headerCellRegPenResICCACHSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenResICamsCheSub = RegPenReasIcCAChList.get(indx).getStandardRemark();
//
//   						dRegpenResIcCACHs15 = 0;
//   						dRegpenResIcCACHs11 = 0;
//   						dRegpenResIcCACHs7 = 0;
//   						dRegpenResIcCACHs5 = 0;
//   						dRegpenResIcCACHs2 = 0;
//   						dRegpenResIcCACHs = 0;
//
//   					}
//
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenResIcCACHs15 += RegPenReasIcCAChList.get(indx).getCount();
//   					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenResIcCACHs11 += RegPenReasIcCAChList.get(indx).getCount();
//   					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenResIcCACHs7 += RegPenReasIcCAChList.get(indx).getCount();
//   					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenResIcCACHs5 += RegPenReasIcCAChList.get(indx).getCount();
//   					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenResIcCACHs2 += RegPenReasIcCAChList.get(indx).getCount();
//   					} else if (RegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenResIcCACHs += RegPenReasIcCAChList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenResICamsCheSub != null && !remarkRegPenResICamsCheSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenResICCACHSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenResICCACHSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenResICCACHSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenResICCACHSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenResICCACHSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenResICCACHSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenResICCACHSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenResICCACHSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenResICCACHSub1.setCellValue(remarkRegPenResICamsCheSub);
//   					headerCellRegPenResICCACHSub1.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub2.setCellValue(dRegpenResIcCACHs15 == 0 ? "" : dRegpenResIcCACHs15 + "");
//   					headerCellRegPenResICCACHSub2.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub3.setCellValue(dRegpenResIcCACHs11 == 0 ? "" : dRegpenResIcCACHs11 + "");
//   					headerCellRegPenResICCACHSub3.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub4.setCellValue(dRegpenResIcCACHs7 == 0 ? "" : dRegpenResIcCACHs7 + "");
//   					headerCellRegPenResICCACHSub4.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub5.setCellValue(dRegpenResIcCACHs5 == 0 ? "" : dRegpenResIcCACHs5 + "");
//   					headerCellRegPenResICCACHSub5.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub6.setCellValue(dRegpenResIcCACHs2 == 0 ? "" : dRegpenResIcCACHs2 + "");
//   					headerCellRegPenResICCACHSub6.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub7.setCellValue(dRegpenResIcCACHs == 0 ? "" : dRegpenResIcCACHs + "");
//   					headerCellRegPenResICCACHSub7.setCellStyle(style31);
//
//   					headerCellRegPenResICCACHSub8.setCellValue(dRegpenResIcCACHs15 + dRegpenResIcCACHs11 + dRegpenResIcCACHs7
//   							+ dRegpenResIcCACHs5 + dRegpenResIcCACHs2 + dRegpenResIcCACHs);
//   					headerCellRegPenResICCACHSub8.setCellStyle(style31);
//
//   				}
//   				// ===========================================================================================================================
//   				// Regulatory - Pending Reason icici (PRODATA - CHENNAI)
//   				
//   				
//   			    List<FinopsPayoutMisModel> RegPenRemIcPDCHCount =finopsMISRepoImpl.MisRegPenRemIcPDCHCount("Regulatory");
//
//   				int drprpc15 = 0, drprpc11 = 0, drprpc7 = 0, drprpc5 = 0, drprpc2 = 0, drprpc = 0;
//   				String regPenRemPDCh = "PRODATA-CHENNAI";
//   				
//   				for (int indx = 0; indx < RegPenRemIcPDCHCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenPDCh = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenPDCh1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenPDCh2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenPDCh3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenPDCh4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenPDCh5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenPDCh6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenPDCh7 = rowHeaderpd.createCell(7);
//   					
//   					
//   					
//   					if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprpc15 = RegPenRemIcPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprpc11 = RegPenRemIcPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   						drprpc7 = RegPenRemIcPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprpc5 = RegPenRemIcPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprpc2 = RegPenRemIcPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprpc = RegPenRemIcPDCHCount.get(indx).getCount();
//   					}
//
//   					headerCellRegPenPDCh.setCellValue(regPenRemPDCh);
//   					headerCellRegPenPDCh.setCellStyle(style32);
//
//   					headerCellRegPenPDCh1.setCellValue(drprpc15 == 0 ? "" : drprpc15 + "");
//   					headerCellRegPenPDCh1.setCellStyle(style32);
//
//   					headerCellRegPenPDCh2.setCellValue(drprpc11 == 0 ? "" : drprpc11 + "");
//   					headerCellRegPenPDCh2.setCellStyle(style32);
//
//   					headerCellRegPenPDCh3.setCellValue(drprpc7 == 0 ? "" : drprpc7 + "");
//   					headerCellRegPenPDCh3.setCellStyle(style32);
//
//   					headerCellRegPenPDCh4.setCellValue(drprpc5 == 0 ? "" : drprpc5 + "");
//   					headerCellRegPenPDCh4.setCellStyle(style32);
//
//   					headerCellRegPenPDCh5.setCellValue(drprpc2 == 0 ? "" : drprpc2 + "");
//   					headerCellRegPenPDCh5.setCellStyle(style32);
//
//   					headerCellRegPenPDCh6.setCellValue(drprpc == 0 ? "" : drprpc + "");
//   					headerCellRegPenPDCh6.setCellStyle(style32);
//
//   					headerCellRegPenPDCh7.setCellValue(drprpc15 + drprpc11 + drprpc7 + drprpc5 + drprpc2 + drprpc);
//   					headerCellRegPenPDCh7.setCellStyle(style32);
//
////   									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());
//
//   				
//   				}
//
//   				// Regulatory - Pending Reason (Prodata - CHENNAI) Subtype
//
//   				int dRegpenReasIcPDCHs15 = 0, dRegpenReasIcPDCHs11 = 0, dRegReaspenIcPDCHs7 = 0, dRegpenReasIcPDCHs5 = 0,
//   						dRegpenReasIcPDCHs2 = 0, dRegpenReasIcPDCHs = 0;
//   				String remarkRegPenReasIproCheSub = "";
// 
//   				for (int indx = 0; indx < RegPenReasIcPDChList.size(); indx++) {
//
//   					if (!remarkRegPenReasIproCheSub.equalsIgnoreCase(RegPenReasIcPDChList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenReasIproCheSub != null && !remarkRegPenReasIproCheSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReasICPDCHSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReasICPDCHSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReasICPDCHSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReasICPDCHSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReasICPDCHSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReasICPDCHSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReasICPDCHSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReasICPDCHSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenReasICPDCHSub1.setCellValue(remarkRegPenReasIproCheSub);
//   							headerCellRegPenReasICPDCHSub1.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub2
//   									.setCellValue(dRegpenReasIcPDCHs15 == 0 ? "" : dRegpenReasIcPDCHs15 + "");
//   							headerCellRegPenReasICPDCHSub2.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub3
//   									.setCellValue(dRegpenReasIcPDCHs11 == 0 ? "" : dRegpenReasIcPDCHs11 + "");
//   							headerCellRegPenReasICPDCHSub3.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub4
//   									.setCellValue(dRegReaspenIcPDCHs7 == 0 ? "" : dRegReaspenIcPDCHs7 + "");
//   							headerCellRegPenReasICPDCHSub4.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub5
//   									.setCellValue(dRegpenReasIcPDCHs5 == 0 ? "" : dRegpenReasIcPDCHs5 + "");
//   							headerCellRegPenReasICPDCHSub5.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub6
//   									.setCellValue(dRegpenReasIcPDCHs2 == 0 ? "" : dRegpenReasIcPDCHs2 + "");
//   							headerCellRegPenReasICPDCHSub6.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub7.setCellValue(dRegpenReasIcPDCHs == 0 ? "" : dRegpenReasIcPDCHs + "");
//   							headerCellRegPenReasICPDCHSub7.setCellStyle(style31);
//
//   							headerCellRegPenReasICPDCHSub8.setCellValue(dRegpenReasIcPDCHs15 + dRegpenReasIcPDCHs11
//   									+ dRegReaspenIcPDCHs7 + dRegpenReasIcPDCHs5 + dRegpenReasIcPDCHs2 + dRegpenReasIcPDCHs);
//   							headerCellRegPenReasICPDCHSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenReasIproCheSub = RegPenReasIcPDChList.get(indx).getStandardRemark();
//
//   						dRegpenReasIcPDCHs15 = 0;
//   						dRegpenReasIcPDCHs11 = 0;
//   						dRegReaspenIcPDCHs7 = 0;
//   						dRegpenReasIcPDCHs5 = 0;
//   						dRegpenReasIcPDCHs2 = 0;
//   						dRegpenReasIcPDCHs = 0;
//
//   					}
//
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasIcPDCHs15 += RegPenReasIcPDChList.get(indx).getCount();
//   					} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenReasIcPDCHs11 += RegPenReasIcPDChList.get(indx).getCount();
//   					} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegReaspenIcPDCHs7 += RegPenReasIcPDChList.get(indx).getCount();
//   					} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasIcPDCHs5 += RegPenReasIcPDChList.get(indx).getCount();
//   					} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenReasIcPDCHs2 += RegPenReasIcPDChList.get(indx).getCount();
//   					} else if (RegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasIcPDCHs += RegPenReasIcPDChList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenReasIproCheSub != null && !remarkRegPenReasIproCheSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenReasICPDCHSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenReasICPDCHSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenReasICPDCHSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenReasICPDCHSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenReasICPDCHSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenReasICPDCHSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenReasICPDCHSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenReasICPDCHSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenReasICPDCHSub1.setCellValue(remarkRegPenReasIproCheSub);
//   					headerCellRegPenReasICPDCHSub1.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub2.setCellValue(dRegpenReasIcPDCHs15 == 0 ? "" : dRegpenReasIcPDCHs15 + "");
//   					headerCellRegPenReasICPDCHSub2.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub3.setCellValue(dRegpenReasIcPDCHs11 == 0 ? "" : dRegpenReasIcPDCHs11 + "");
//   					headerCellRegPenReasICPDCHSub3.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub4.setCellValue(dRegReaspenIcPDCHs7 == 0 ? "" : dRegReaspenIcPDCHs7 + "");
//   					headerCellRegPenReasICPDCHSub4.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub5.setCellValue(dRegpenReasIcPDCHs5 == 0 ? "" : dRegpenReasIcPDCHs5 + "");
//   					headerCellRegPenReasICPDCHSub5.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub6.setCellValue(dRegpenReasIcPDCHs2 == 0 ? "" : dRegpenReasIcPDCHs2 + "");
//   					headerCellRegPenReasICPDCHSub6.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub7.setCellValue(dRegpenReasIcPDCHs == 0 ? "" : dRegpenReasIcPDCHs + "");
//   					headerCellRegPenReasICPDCHSub7.setCellStyle(style31);
//
//   					headerCellRegPenReasICPDCHSub8.setCellValue(dRegpenReasIcPDCHs15 + dRegpenReasIcPDCHs11
//   							+ dRegReaspenIcPDCHs7 + dRegpenReasIcPDCHs5 + dRegpenReasIcPDCHs2 + dRegpenReasIcPDCHs);
//   					headerCellRegPenReasICPDCHSub8.setCellStyle(style31);
//
//   				}
//
//   				// ===========================================================================================================================
//
//   				// Regulatory - Pending Reason icici (DGSL)
//   			    List<FinopsPayoutMisModel> RegPenRemIcDGCLCount = finopsMISRepoImpl.MisRegPenRemIcDGCLCount("Regulatory");
//
//   				int drpricdl15 = 0, drpricdl11 = 0, drpricdl7 = 0, drpricdl5 = 0, drpricdl2 = 0, drpricdl = 0;
//   				String regPenRemDGCl = "DGSL";
//   				
//   				for (int indx = 0; indx < RegPenRemIcDGCLCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenResDGCL = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenResDGCL1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenResDGCL2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenResDGCL3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenResDGCL4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenResDGCL5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenResDGCL6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenResDGCL7 = rowHeaderpd.createCell(7);
//
//   				
//
////   									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());
//
//   					if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drpricdl15 = RegPenRemIcDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drpricdl11 = RegPenRemIcDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   						drpricdl7 = RegPenRemIcDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drpricdl5 = RegPenRemIcDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drpricdl2 = RegPenRemIcDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drpricdl = RegPenRemIcDGCLCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenResDGCL.setCellValue(regPenRemDGCl);
//   					headerCellRegPenResDGCL.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL1.setCellValue(drpricdl15 == 0 ? "" : drpricdl15 + "");
//   					headerCellRegPenResDGCL1.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL2.setCellValue(drpricdl11 == 0 ? "" : drpricdl11 + "");
//   					headerCellRegPenResDGCL2.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL3.setCellValue(drpricdl7 == 0 ? "" : drpricdl7 + "");
//   					headerCellRegPenResDGCL3.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL4.setCellValue(drpricdl5 == 0 ? "" : drpricdl5 + "");
//   					headerCellRegPenResDGCL4.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL5.setCellValue(drpricdl2 == 0 ? "" : drpricdl2 + "");
//   					headerCellRegPenResDGCL5.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL6.setCellValue(drpricdl == 0 ? "" : drpricdl + "");
//   					headerCellRegPenResDGCL6.setCellStyle(style32);
//
//   					headerCellRegPenResDGCL7
//   							.setCellValue(drpricdl15 + drpricdl11 + drpricdl7 + drpricdl5 + drpricdl2 + drpricdl);
//   					headerCellRegPenResDGCL7.setCellStyle(style32);
//   				}
//
//   				// Regulatory - Pending Reason ICICC Channel(DGCL) Subtype
//
//   				int dRegpenReasIcDGCLs15 = 0, dRegReasIcDGCLs11 = 0, dRegpenReasIcDGCLs7 = 0, dRegpenReasIcDGCLs5 = 0,
//   						dRegReasIcDGCLs2 = 0, dRegpenReasIcDGCLs = 0;
//   				String regPenRemReasIcDGCL = "";
//
//   				for (int indx = 0; indx < RegPenReasoIcDGCLList.size(); indx++) {
//
//   					if (!regPenRemReasIcDGCL.equalsIgnoreCase(RegPenReasoIcDGCLList.get(indx).getStandardRemark())) {
//   						if ((regPenRemReasIcDGCL != null && !regPenRemReasIcDGCL.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenResDGCLSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenResICDGCLSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenResICDGCLSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenResICDGCLSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenResICDGCLSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenResICDGCLSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenResICDGCLSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenResICDGCLSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenResDGCLSub1.setCellValue(regPenRemReasIcDGCL);
//   							headerCellRegPenResDGCLSub1.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub2
//   									.setCellValue(dRegpenReasIcDGCLs15 == 0 ? "" : dRegpenReasIcDGCLs15 + "");
//   							headerCellRegPenResICDGCLSub2.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub3.setCellValue(dRegReasIcDGCLs11 == 0 ? "" : dRegReasIcDGCLs11 + "");
//   							headerCellRegPenResICDGCLSub3.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub4
//   									.setCellValue(dRegpenReasIcDGCLs7 == 0 ? "" : dRegpenReasIcDGCLs7 + "");
//   							headerCellRegPenResICDGCLSub4.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub5
//   									.setCellValue(dRegpenReasIcDGCLs5 == 0 ? "" : dRegpenReasIcDGCLs5 + "");
//   							headerCellRegPenResICDGCLSub5.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub6.setCellValue(dRegReasIcDGCLs2 == 0 ? "" : dRegReasIcDGCLs2 + "");
//   							headerCellRegPenResICDGCLSub6.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub7.setCellValue(dRegpenReasIcDGCLs == 0 ? "" : dRegpenReasIcDGCLs + "");
//   							headerCellRegPenResICDGCLSub7.setCellStyle(style31);
//
//   							headerCellRegPenResICDGCLSub8.setCellValue(dRegpenReasIcDGCLs15 + dRegReasIcDGCLs11
//   									+ dRegpenReasIcDGCLs7 + dRegpenReasIcDGCLs5 + dRegReasIcDGCLs2 + dRegpenReasIcDGCLs);
//   							headerCellRegPenResICDGCLSub8.setCellStyle(style31);
//   						}
//
//   						regPenRemReasIcDGCL = RegPenReasoIcDGCLList.get(indx).getStandardRemark();
//
//   						dRegpenReasIcDGCLs15 = 0;
//   						dRegReasIcDGCLs11 = 0;
//   						dRegpenReasIcDGCLs7 = 0;
//   						dRegpenReasIcDGCLs5 = 0;
//   						dRegReasIcDGCLs2 = 0;
//   						dRegpenReasIcDGCLs = 0;
//
//   					}
//
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasIcDGCLs15 += RegPenReasoIcDGCLList.get(indx).getCount();
//   					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegReasIcDGCLs11 += RegPenReasoIcDGCLList.get(indx).getCount();
//   					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenReasIcDGCLs7 += RegPenReasoIcDGCLList.get(indx).getCount();
//   					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasIcDGCLs5 += RegPenReasoIcDGCLList.get(indx).getCount();
//   					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegReasIcDGCLs2 += RegPenReasoIcDGCLList.get(indx).getCount();
//   					} else if (RegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasIcDGCLs += RegPenReasoIcDGCLList.get(indx).getCount();
//   					}
//   				}
//
//   				if (regPenRemReasIcDGCL != null && !regPenRemReasIcDGCL.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenResDGCLSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenResICDGCLSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenResICDGCLSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenResICDGCLSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenResICDGCLSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenResICDGCLSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenResICDGCLSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenResICDGCLSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenResDGCLSub1.setCellValue(regPenRemReasIcDGCL);
//   					headerCellRegPenResDGCLSub1.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub2.setCellValue(dRegpenReasIcDGCLs15 == 0 ? "" : dRegpenReasIcDGCLs15 + "");
//   					headerCellRegPenResICDGCLSub2.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub3.setCellValue(dRegReasIcDGCLs11 == 0 ? "" : dRegReasIcDGCLs11 + "");
//   					headerCellRegPenResICDGCLSub3.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub4.setCellValue(dRegpenReasIcDGCLs7 == 0 ? "" : dRegpenReasIcDGCLs7 + "");
//   					headerCellRegPenResICDGCLSub4.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub5.setCellValue(dRegpenReasIcDGCLs5 == 0 ? "" : dRegpenReasIcDGCLs5 + "");
//   					headerCellRegPenResICDGCLSub5.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub6.setCellValue(dRegReasIcDGCLs2 == 0 ? "" : dRegReasIcDGCLs2 + "");
//   					headerCellRegPenResICDGCLSub6.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub7.setCellValue(dRegpenReasIcDGCLs == 0 ? "" : dRegpenReasIcDGCLs + "");
//   					headerCellRegPenResICDGCLSub7.setCellStyle(style31);
//
//   					headerCellRegPenResICDGCLSub8.setCellValue(dRegpenReasIcDGCLs15 + dRegReasIcDGCLs11 + dRegpenReasIcDGCLs7
//   							+ dRegpenReasIcDGCLs5 + dRegReasIcDGCLs2 + dRegpenReasIcDGCLs);
//   					headerCellRegPenResICDGCLSub8.setCellStyle(style31);
//
//   				}
//
//   // ===========================================================================================================================
//
//   				// Regulatory pending reason other count
//   		
//   				
//   				List<FinopsPayoutMisModel> RegOthCount = finopsMISRepoImpl.MisRegOthCount("Regulatory");
//   				
//   				int drproc15 = 0, drproc11 = 0, drproc7 = 0, drproc5 = 0, drproc2 = 0, drproc1 = 0;
//   				String heading = "Other Channel";
//
//   			
//   				for (int indx = 0; indx < RegOthCount.size(); indx++) {
//
//   					XSSFRow rowHeaderpv = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenResOthCount = rowHeaderpv.createCell(0);
//   					XSSFCell headerCellRegPenResOthCount1 = rowHeaderpv.createCell(1);
//   					XSSFCell headerCellRegPenResOthCount2 = rowHeaderpv.createCell(2);
//   					XSSFCell headerCellRegPenResOthCount3 = rowHeaderpv.createCell(3);
//   					XSSFCell headerCellRegPenResOthCount4 = rowHeaderpv.createCell(4);
//   					XSSFCell headerCellRegPenResOthCount5 = rowHeaderpv.createCell(5);
//   					XSSFCell headerCellRegPenResOthCount6 = rowHeaderpv.createCell(6);
//   					XSSFCell headerCellRegPenResOthCount7 = rowHeaderpv.createCell(7);
//   					
//   					
//   					if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drproc15 = RegOthCount.get(indx).getCount();
//
//   					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drproc11 = RegOthCount.get(indx).getCount();
//
//   					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						drproc7 = RegOthCount.get(indx).getCount();
//
//   					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drproc5 = RegOthCount.get(indx).getCount();
//
//   					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drproc2 = RegOthCount.get(indx).getCount();
//
//   					} else if (RegOthCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drproc1 = RegOthCount.get(indx).getCount();
//
//   					}
//
//   					headerCellRegPenResOthCount.setCellValue(heading);
//   					headerCellRegPenResOthCount.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount1.setCellValue(drproc15 == 0 ? "" : drproc15 + "");
//   					headerCellRegPenResOthCount1.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount2.setCellValue(drproc11 == 0 ? "" : drproc11 + "");
//   					headerCellRegPenResOthCount2.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount3.setCellValue(drproc7 == 0 ? "" : drproc7 + "");
//   					headerCellRegPenResOthCount3.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount4.setCellValue(drproc5 == 0 ? "" : drproc5 + "");
//   					headerCellRegPenResOthCount4.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount5.setCellValue(drproc2 == 0 ? "" : drproc2 + "");
//   					headerCellRegPenResOthCount5.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount6.setCellValue(drproc1 == 0 ? "" : drproc1 + "");
//   					headerCellRegPenResOthCount6.setCellStyle(style32);
//
//   					headerCellRegPenResOthCount7.setCellValue(drproc15 + drproc11 + drproc7 + drproc5 + drproc2 + drproc1);
//   					headerCellRegPenResOthCount7.setCellStyle(style32);
//
////   							 //System.out.println("Ageing value: " + RegOthCount.get(indx).getCount());
//
//   				
//
//   				}
//
//   		// ===========================================================================================================================
//
//   				// Regulatory - Pending Reason Other channel (PRODATA - MUMBAI)
//
//   				  List<FinopsPayoutMisModel> RegPenRemOthPDMuCount=finopsMISRepoImpl.MisRegPenRemOthPDMUCount("Regulatory");
//
//   				
//   				int drprothpm15 = 0, drprothpm11 = 0, drprothpm7 = 0, drprothpm5 = 0, drprothpm2 = 0, drprothpm = 0;
//   				String regPenRemOthPDMu = "PRODATA - MUMBAI";
//
//   		
//   				for (int indx = 0; indx < RegPenRemOthPDMuCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenReasOthPdMu = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenReasOthPdMu1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenReasOthPdMu2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenReasOthPdMu3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenReasOthPdMu4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenReasOthPdMu5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenReasOthPdMu6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenReasOthPdMu7 = rowHeaderpd.createCell(7);
//
//   					
//
////   							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
////   							 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());
//
//   					if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprothpm15 = RegPenRemOthPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprothpm11 = RegPenRemOthPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
//   																											// count
//   						drprothpm7 = RegPenRemOthPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprothpm5 = RegPenRemOthPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprothpm2 = RegPenRemOthPDMuCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprothpm = RegPenRemOthPDMuCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenReasOthPdMu.setCellValue(regPenRemOthPDMu);
//   					headerCellRegPenReasOthPdMu.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu1.setCellValue(drprothpm15 == 0 ? "" : drprothpm15 + "");
//   					headerCellRegPenReasOthPdMu1.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu2.setCellValue(drprothpm11 == 0 ? "" : drprothpm11 + "");
//   					headerCellRegPenReasOthPdMu2.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu3.setCellValue(drprothpm7 == 0 ? "" : drprothpm7 + "");
//   					headerCellRegPenReasOthPdMu3.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu4.setCellValue(drprothpm5 == 0 ? "" : drprothpm5 + "");
//   					headerCellRegPenReasOthPdMu4.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu5.setCellValue(drprothpm2 == 0 ? "" : drprothpm2 + "");
//   					headerCellRegPenReasOthPdMu5.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu6.setCellValue(drprothpm == 0 ? "" : drprothpm + "");
//   					headerCellRegPenReasOthPdMu6.setCellStyle(style32);
//
//   					headerCellRegPenReasOthPdMu7
//   							.setCellValue(drprothpm15 + drprothpm11 + drprothpm7 + drprothpm5 + drprothpm2 + drprothpm);
//   					headerCellRegPenReasOthPdMu7.setCellStyle(style32);
//   				}
//
//   				// Regulatory - Pending Reason Other channel (PRODATA - MUMBAI) Subtype
//
//   				int dRegpenReasothPDMUs15 = 0, dRegpenReasothPDMUs11 = 0, dRegpenReasothPDMUs7 = 0, dRegpenReasothPdMUs5 = 0,
//   						dRegpenReasothPDMUs2 = 0, dRegpenReasothPDMUs = 0;
//   				String remarkRegPenReasothPDMUSub = "";
//
//   				for (int indx = 0; indx < RegPenReasOthPDMuList.size(); indx++) {
//
//   					if (!remarkRegPenReasothPDMUSub.equalsIgnoreCase(RegPenReasOthPDMuList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenReasothPDMUSub != null && !remarkRegPenReasothPDMUSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReasOthPDMUSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReasOthPDMUSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReasOthPDMUSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReasOthPDMUSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReasOthPDMUSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReasOthPDMUSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReasOthPDMUSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReasOthPDMUSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenReasOthPDMUSub1.setCellValue(remarkRegPenReasothPDMUSub);
//   							headerCellRegPenReasOthPDMUSub1.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub2
//   									.setCellValue(dRegpenReasothPDMUs15 == 0 ? "" : dRegpenReasothPDMUs15 + "");
//   							headerCellRegPenReasOthPDMUSub2.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub3
//   									.setCellValue(dRegpenReasothPDMUs11 == 0 ? "" : dRegpenReasothPDMUs11 + "");
//   							headerCellRegPenReasOthPDMUSub3.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub4
//   									.setCellValue(dRegpenReasothPDMUs7 == 0 ? "" : dRegpenReasothPDMUs7 + "");
//   							headerCellRegPenReasOthPDMUSub4.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub5
//   									.setCellValue(dRegpenReasothPdMUs5 == 0 ? "" : dRegpenReasothPdMUs5 + "");
//   							headerCellRegPenReasOthPDMUSub5.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub6
//   									.setCellValue(dRegpenReasothPDMUs2 == 0 ? "" : dRegpenReasothPDMUs2 + "");
//   							headerCellRegPenReasOthPDMUSub6.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub7
//   									.setCellValue(dRegpenReasothPDMUs == 0 ? "" : dRegpenReasothPDMUs + "");
//   							headerCellRegPenReasOthPDMUSub7.setCellStyle(style31);
//
//   							headerCellRegPenReasOthPDMUSub8.setCellValue(dRegpenReasothPDMUs15 + dRegpenReasothPDMUs11
//   									+ dRegpenReasothPDMUs7 + dRegpenReasothPdMUs5 + dRegpenReasothPDMUs2 + dRegpenReasothPDMUs);
//   							headerCellRegPenReasOthPDMUSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenReasothPDMUSub = RegPenReasOthPDMuList.get(indx).getStandardRemark();
//
//   						dRegpenReasothPDMUs15 = 0;
//   						dRegpenReasothPDMUs11 = 0;
//   						dRegpenReasothPDMUs7 = 0;
//   						dRegpenReasothPdMUs5 = 0;
//   						dRegpenReasothPDMUs2 = 0;
//   						dRegpenReasothPDMUs = 0;
//
//   					}
//
//   					if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasothPDMUs15 += RegPenReasOthPDMuList.get(indx).getCount();
//   					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenReasothPDMUs11 += RegPenReasOthPDMuList.get(indx).getCount();
//   					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenReasothPDMUs7 += RegPenReasOthPDMuList.get(indx).getCount();
//   					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasothPdMUs5 += RegPenReasOthPDMuList.get(indx).getCount();
//   					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenReasothPDMUs2 += RegPenReasOthPDMuList.get(indx).getCount();
//   					} else if (RegPenReasOthPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasothPDMUs += RegPenReasOthPDMuList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenReasothPDMUSub != null && !remarkRegPenReasothPDMUSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenReasOthPDMUSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenReasOthPDMUSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenReasOthPDMUSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenReasOthPDMUSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenReasOthPDMUSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenReasOthPDMUSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenReasOthPDMUSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenReasOthPDMUSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenReasOthPDMUSub1.setCellValue(remarkRegPenReasothPDMUSub);
//   					headerCellRegPenReasOthPDMUSub1.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub2.setCellValue(dRegpenReasothPDMUs15 == 0 ? "" : dRegpenReasothPDMUs15 + "");
//   					headerCellRegPenReasOthPDMUSub2.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub3.setCellValue(dRegpenReasothPDMUs11 == 0 ? "" : dRegpenReasothPDMUs11 + "");
//   					headerCellRegPenReasOthPDMUSub3.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub4.setCellValue(dRegpenReasothPDMUs7 == 0 ? "" : dRegpenReasothPDMUs7 + "");
//   					headerCellRegPenReasOthPDMUSub4.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub5.setCellValue(dRegpenReasothPdMUs5 == 0 ? "" : dRegpenReasothPdMUs5 + "");
//   					headerCellRegPenReasOthPDMUSub5.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub6.setCellValue(dRegpenReasothPDMUs2 == 0 ? "" : dRegpenReasothPDMUs2 + "");
//   					headerCellRegPenReasOthPDMUSub6.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub7.setCellValue(dRegpenReasothPDMUs == 0 ? "" : dRegpenReasothPDMUs + "");
//   					headerCellRegPenReasOthPDMUSub7.setCellStyle(style31);
//
//   					headerCellRegPenReasOthPDMUSub8.setCellValue(dRegpenReasothPDMUs15 + dRegpenReasothPDMUs11
//   							+ dRegpenReasothPDMUs7 + dRegpenReasothPdMUs5 + dRegpenReasothPDMUs2 + dRegpenReasothPDMUs);
//   					headerCellRegPenReasOthPDMUSub8.setCellStyle(style31);
//
//   				}
//   //==================================================================================================================================
//   				// Regulatory - Pending Reason Other Channel(PRODATA - CHENNAI)
//
//   				 List<FinopsPayoutMisModel> RegPenRemOthPDCHCount =finopsMISRepoImpl.MisRegPenRemOthPDCHCount("Regulatory");
//   				 int drprothpc15 = 0, drprothpc11 = 0, drprothpc7 = 0, drprothpc5 = 0, drprothpc2 = 0, drprothpc = 0;
//   					String regPenRemOthPDCh = "PRODATA-CHENNAI";
//   				
//   				for (int indx = 0; indx < RegPenRemOthPDCHCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenReasOthPDCh = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenResOthPDCh1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenResOthPDCh2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenResOthPDCh3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenResOthPDCh4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenResOthPDCh5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenResOthPDCh6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenResOthPDCh7 = rowHeaderpd.createCell(7);
//
//   				//									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());
//
//   					if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprothpc15 = RegPenRemOthPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprothpc11 = RegPenRemOthPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
//   																											// count
//   						drprothpc7 = RegPenRemOthPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprothpc5 = RegPenRemOthPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprothpc2 = RegPenRemOthPDCHCount.get(indx).getCount();
//   					} else if (RegPenRemOthPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprothpc = RegPenRemOthPDCHCount.get(indx).getCount();
//   					}
//   					
//   					headerCellRegPenReasOthPDCh.setCellValue(regPenRemOthPDCh);
//   					headerCellRegPenReasOthPDCh.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh1.setCellValue(drprothpc15 == 0 ? "" : drprothpc15 + "");
//   					headerCellRegPenResOthPDCh1.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh2.setCellValue(drprothpc11 == 0 ? "" : drprothpc11 + "");
//   					headerCellRegPenResOthPDCh2.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh3.setCellValue(drprothpc7 == 0 ? "" : drprothpc7 + "");
//   					headerCellRegPenResOthPDCh3.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh4.setCellValue(drprothpc5 == 0 ? "" : drprothpc5 + "");
//   					headerCellRegPenResOthPDCh4.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh5.setCellValue(drprothpc2 == 0 ? "" : drprothpc2 + "");
//   					headerCellRegPenResOthPDCh5.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh6.setCellValue(drprothpc == 0 ? "" : drprothpc + "");
//   					headerCellRegPenResOthPDCh6.setCellStyle(style32);
//
//   					headerCellRegPenResOthPDCh7
//   							.setCellValue(drprothpc15 + drprothpc11 + drprothpc7 + drprothpc5 + drprothpc2 + drprothpc);
//   					headerCellRegPenResOthPDCh7.setCellStyle(style32);
//
//
//   				}
//
//   				// Regulatory - Pending Reason (Prodata - CHENNAI) Subtype
//
//   				int dRegpenResOthPDCHs15 = 0, dRegpenResOthPDCHs11 = 0, dRegpenResOthPDCHs7 = 0, dRegpenResOthPDCHs5 = 0,
//   						dRegpenResOthPDCHs2 = 0, dRegpenResOthPDCHs = 0;
//   				String remarkRegPenResOthproCheSub = "";
//   		
//   				for (int indx = 0; indx < RegPenReasOthPDChList.size(); indx++) {
//
//   					if (!remarkRegPenResOthproCheSub.equalsIgnoreCase(RegPenReasOthPDChList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenResOthproCheSub != null && !remarkRegPenResOthproCheSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenResOthPDCHSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenResOthPDCHSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenResOthPDCHSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenResOthPDCHSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenResOthPDCHSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenResOthPDCHSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenResOthPDCHSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenResOthPDCHSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenResOthPDCHSub1.setCellValue(remarkRegPenResOthproCheSub);
//   							headerCellRegPenResOthPDCHSub1.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub2
//   									.setCellValue(dRegpenResOthPDCHs15 == 0 ? "" : dRegpenResOthPDCHs15 + "");
//   							headerCellRegPenResOthPDCHSub2.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub3
//   									.setCellValue(dRegpenResOthPDCHs11 == 0 ? "" : dRegpenResOthPDCHs11 + "");
//   							headerCellRegPenResOthPDCHSub3.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub4
//   									.setCellValue(dRegpenResOthPDCHs7 == 0 ? "" : dRegpenResOthPDCHs7 + "");
//   							headerCellRegPenResOthPDCHSub4.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub5
//   									.setCellValue(dRegpenResOthPDCHs5 == 0 ? "" : dRegpenResOthPDCHs5 + "");
//   							headerCellRegPenResOthPDCHSub5.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub6
//   									.setCellValue(dRegpenResOthPDCHs2 == 0 ? "" : dRegpenResOthPDCHs2 + "");
//   							headerCellRegPenResOthPDCHSub6.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub7.setCellValue(dRegpenResOthPDCHs == 0 ? "" : dRegpenResOthPDCHs + "");
//   							headerCellRegPenResOthPDCHSub7.setCellStyle(style31);
//
//   							headerCellRegPenResOthPDCHSub8.setCellValue(dRegpenResOthPDCHs15 + dRegpenResOthPDCHs11
//   									+ dRegpenResOthPDCHs7 + dRegpenResOthPDCHs5 + dRegpenResOthPDCHs2 + dRegpenResOthPDCHs);
//   							headerCellRegPenResOthPDCHSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenResOthproCheSub = RegPenReasOthPDChList.get(indx).getStandardRemark();
//
//   						dRegpenResOthPDCHs15 = 0;
//   						dRegpenResOthPDCHs11 = 0;
//   						dRegpenResOthPDCHs7 = 0;
//   						dRegpenResOthPDCHs5 = 0;
//   						dRegpenResOthPDCHs2 = 0;
//   						dRegpenResOthPDCHs = 0;
//
//   					}
//
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenResOthPDCHs15 += RegPenReasOthPDChList.get(indx).getCount();
//   					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenResOthPDCHs11 += RegPenReasOthPDChList.get(indx).getCount();
//   					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenResOthPDCHs7 += RegPenReasOthPDChList.get(indx).getCount();
//   					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenResOthPDCHs5 += RegPenReasOthPDChList.get(indx).getCount();
//   					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenResOthPDCHs2 += RegPenReasOthPDChList.get(indx).getCount();
//   					} else if (RegPenReasOthPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenResOthPDCHs += RegPenReasOthPDChList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenResOthproCheSub != null && !remarkRegPenResOthproCheSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenResOthPDCHSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenResOthPDCHSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenResOthPDCHSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenResOthPDCHSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenResOthPDCHSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenResOthPDCHSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenResOthPDCHSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenResOthPDCHSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenResOthPDCHSub1.setCellValue(remarkRegPenResOthproCheSub);
//   					headerCellRegPenResOthPDCHSub1.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub2.setCellValue(dRegpenResOthPDCHs15 == 0 ? "" : dRegpenResOthPDCHs15 + "");
//   					headerCellRegPenResOthPDCHSub2.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub3.setCellValue(dRegpenResOthPDCHs11 == 0 ? "" : dRegpenResOthPDCHs11 + "");
//   					headerCellRegPenResOthPDCHSub3.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub4.setCellValue(dRegpenResOthPDCHs7 == 0 ? "" : dRegpenResOthPDCHs7 + "");
//   					headerCellRegPenResOthPDCHSub4.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub5.setCellValue(dRegpenResOthPDCHs5 == 0 ? "" : dRegpenResOthPDCHs5 + "");
//   					headerCellRegPenResOthPDCHSub5.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub6.setCellValue(dRegpenResOthPDCHs2 == 0 ? "" : dRegpenResOthPDCHs2 + "");
//   					headerCellRegPenResOthPDCHSub6.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub7.setCellValue(dRegpenResOthPDCHs == 0 ? "" : dRegpenResOthPDCHs + "");
//   					headerCellRegPenResOthPDCHSub7.setCellStyle(style31);
//
//   					headerCellRegPenResOthPDCHSub8.setCellValue(dRegpenResOthPDCHs15 + dRegpenResOthPDCHs11
//   							+ dRegpenResOthPDCHs7 + dRegpenResOthPDCHs5 + dRegpenResOthPDCHs2 + dRegpenResOthPDCHs);
//   					headerCellRegPenResOthPDCHSub8.setCellStyle(style31);
//
//   				}
//
//   // ===========================================================================================================================
//   			
//   				// Regulatory - Pending Reason Other channel Count (DGSL)
//   				
//   				 List<FinopsPayoutMisModel> RegPenRemOthDGCLCount =finopsMISRepoImpl.MisRegPenRemOthDGCLCount("Regulatory");
//
//
//   				int drpeReasOthdl15 = 0, drpReasOthdl11 = 0, drpReasOthdl7 = 0, drpReasl5 = 0, drpReasOthdl2 = 0,
//   						drpReasOthdl = 0;
//   				String regPenReasOthDGCl = "DGSL";
//   			
//   				for (int indx = 0; indx < RegPenRemOthDGCLCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenReasDGCL = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenReasDGCL1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenReasDGCL2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenReasDGCL3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenReasDGCL4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenReasDGCL5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenReasDGCL6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenReasDGCL7 = rowHeaderpd.createCell(7);
//
//   					
////   									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcDGCLCount.get(indx).getAgeing());
//
//   					if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drpeReasOthdl15 += RegPenRemOthDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drpReasOthdl11 += RegPenRemOthDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
//   																											// count
//   						drpReasOthdl7 += RegPenRemOthDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drpReasl5 += RegPenRemOthDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drpReasOthdl2 += RegPenRemOthDGCLCount.get(indx).getCount();
//   					} else if (RegPenRemOthDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drpReasOthdl += RegPenRemOthDGCLCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenReasDGCL.setCellValue(regPenReasOthDGCl);
//   					headerCellRegPenReasDGCL.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL1.setCellValue(drpeReasOthdl15 == 0 ? "" : drpeReasOthdl15 + "");
//   					headerCellRegPenReasDGCL1.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL2.setCellValue(drpReasOthdl11 == 0 ? "" : drpReasOthdl11 + "");
//   					headerCellRegPenReasDGCL2.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL3.setCellValue(drpReasOthdl7 == 0 ? "" : drpReasOthdl7 + "");
//   					headerCellRegPenReasDGCL3.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL4.setCellValue(drpReasl5 == 0 ? "" : drpReasl5 + "");
//   					headerCellRegPenReasDGCL4.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL5.setCellValue(drpReasOthdl2 == 0 ? "" : drpReasOthdl2 + "");
//   					headerCellRegPenReasDGCL5.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL6.setCellValue(drpReasOthdl == 0 ? "" : drpReasOthdl + "");
//   					headerCellRegPenReasDGCL6.setCellStyle(style32);
//
//   					headerCellRegPenReasDGCL7
//   					.setCellValue(drpeReasOthdl15 + drpReasOthdl11 + drpReasOthdl7 + drpReasl5 + drpReasOthdl2 + drpReasOthdl);
//   					headerCellRegPenReasDGCL7.setCellStyle(style32);
//
//   				}
//
//   				// Regulatory - Pending Reason Other Channel(DGCL) Subtype
//
//   				int dRegpenReasOthDGCLs15 = 0, dRegpenReasOthDGCLs11 = 0, dRegpenReasOthDGCLs7 = 0, dRegpenReasOthDGCLs5 = 0,
//   						dRegpenReasOthDGCLs2 = 0, dRegpenReasOthDGCLs = 0;
//   				String regPenReasOthDGCL = "";
//   			
//   				for (int indx = 0; indx < RegPenReasOthDGCLList.size(); indx++) {
//
//   					if (!regPenReasOthDGCL.equalsIgnoreCase(RegPenReasOthDGCLList.get(indx).getStandardRemark())) {
//   						if ((regPenReasOthDGCL != null && !regPenReasOthDGCL.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReasOthDGCLSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReasOthDGCLSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReasOthDGCLSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReasOthDGCLSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReasOthDGCLSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReasOthDGCLSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReasOthDGCLSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReasOthDGCLSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenReasOthDGCLSub1.setCellValue(regPenReasOthDGCL);
//   							headerCellRegPenReasOthDGCLSub1.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub2
//   									.setCellValue(dRegpenReasOthDGCLs15 == 0 ? "" : dRegpenReasOthDGCLs15 + "");
//   							headerCellRegPenReasOthDGCLSub2.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub3
//   									.setCellValue(dRegpenReasOthDGCLs11 == 0 ? "" : dRegpenReasOthDGCLs11 + "");
//   							headerCellRegPenReasOthDGCLSub3.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub4
//   									.setCellValue(dRegpenReasOthDGCLs7 == 0 ? "" : dRegpenReasOthDGCLs7 + "");
//   							headerCellRegPenReasOthDGCLSub4.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub5
//   									.setCellValue(dRegpenReasOthDGCLs5 == 0 ? "" : dRegpenReasOthDGCLs5 + "");
//   							headerCellRegPenReasOthDGCLSub5.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub6
//   									.setCellValue(dRegpenReasOthDGCLs2 == 0 ? "" : dRegpenReasOthDGCLs2 + "");
//   							headerCellRegPenReasOthDGCLSub6.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub7
//   									.setCellValue(dRegpenReasOthDGCLs == 0 ? "" : dRegpenReasOthDGCLs + "");
//   							headerCellRegPenReasOthDGCLSub7.setCellStyle(style31);
//
//   							headerCellRegPenReasOthDGCLSub8.setCellValue(dRegpenReasOthDGCLs15 + dRegpenReasOthDGCLs11
//   									+ dRegpenReasOthDGCLs7 + dRegpenReasOthDGCLs5 + dRegpenReasOthDGCLs2 + dRegpenReasOthDGCLs);
//   							headerCellRegPenReasOthDGCLSub8.setCellStyle(style31);
//   						}
//
//   						regPenReasOthDGCL = RegPenReasOthDGCLList.get(indx).getStandardRemark();
//
//   						dRegpenReasOthDGCLs15 = 0;
//   						dRegpenReasOthDGCLs11 = 0;
//   						dRegpenReasOthDGCLs7 = 0;
//   						dRegpenReasOthDGCLs5 = 0;
//   						dRegpenReasOthDGCLs2 = 0;
//   						dRegpenReasOthDGCLs = 0;
//
//   					}
//
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   												 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasOthDGCLs15 += RegPenReasOthDGCLList.get(indx).getCount();
//   					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenReasOthDGCLs11 += RegPenReasOthDGCLList.get(indx).getCount();
//   					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenReasOthDGCLs7 += RegPenReasOthDGCLList.get(indx).getCount();
//   					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasOthDGCLs5 += RegPenReasOthDGCLList.get(indx).getCount();
//   					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenReasOthDGCLs2 += RegPenReasOthDGCLList.get(indx).getCount();
//   					} else if (RegPenReasOthDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasOthDGCLs += RegPenReasOthDGCLList.get(indx).getCount();
//   					}
//   				}
//
//   				if (regPenReasOthDGCL != null && !regPenReasOthDGCL.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenReasOthDGCLSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenReasOthDGCLSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenReasOthDGCLSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenReasOthDGCLSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenReasOthDGCLSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenReasOthDGCLSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenReasOthDGCLSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenReasOthDGCLSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenReasOthDGCLSub1.setCellValue(regPenReasOthDGCL);
//   					headerCellRegPenReasOthDGCLSub1.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub2.setCellValue(dRegpenReasOthDGCLs15 == 0 ? "" : dRegpenReasOthDGCLs15 + "");
//   					headerCellRegPenReasOthDGCLSub2.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub3.setCellValue(dRegpenReasOthDGCLs11 == 0 ? "" : dRegpenReasOthDGCLs11 + "");
//   					headerCellRegPenReasOthDGCLSub3.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub4.setCellValue(dRegpenReasOthDGCLs7 == 0 ? "" : dRegpenReasOthDGCLs7 + "");
//   					headerCellRegPenReasOthDGCLSub4.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub5.setCellValue(dRegpenReasOthDGCLs5 == 0 ? "" : dRegpenReasOthDGCLs5 + "");
//   					headerCellRegPenReasOthDGCLSub5.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub6.setCellValue(dRegpenReasOthDGCLs2 == 0 ? "" : dRegpenReasOthDGCLs2 + "");
//   					headerCellRegPenReasOthDGCLSub6.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub7.setCellValue(dRegpenReasOthDGCLs == 0 ? "" : dRegpenReasOthDGCLs + "");
//   					headerCellRegPenReasOthDGCLSub7.setCellStyle(style31);
//
//   					headerCellRegPenReasOthDGCLSub8.setCellValue(dRegpenReasOthDGCLs15 + dRegpenReasOthDGCLs11
//   							+ dRegpenReasOthDGCLs7 + dRegpenReasOthDGCLs5 + dRegpenReasOthDGCLs2 + dRegpenReasOthDGCLs);
//   					headerCellRegPenReasOthDGCLSub8.setCellStyle(style31);
//
//   				}
//
//   				// ===========================================================================================================================
//   			
//   				// Regulatory - Pending Reason  Other Channel (CAMS - CHENNAI)
//   				
//   				 List<FinopsPayoutMisModel> RegPenRemOthCACHCount = finopsMISRepoImpl.MisRegPenRemOthCACHCount("Regulatory");
//   				 
//   					int drprOthcc15 = 0, drprOthcc11 = 0, drprOthcc7 = 0, drprOthcc5 = 0, drprOthcc2 = 0, drprOthcc = 0;
//   					String regPenRemOthCMCh = "CAMS - CHENNAI";
//   					
//   				for (int indx = 0; indx < RegPenRemOthCACHCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenReasOthCMCh = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenReasOthCMCh1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenReasOthCMCh2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenReasOthCMCh3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenReasOthCMCh4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenReasOthCMCh5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenReasOthCMCh6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenReasOthCMCh7 = rowHeaderpd.createCell(7);
//
//   			
//
////   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
////   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());
//
//   					if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprOthcc15 += RegPenRemOthCACHCount.get(indx).getCount();
//   					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprOthcc11 += RegPenRemOthCACHCount.get(indx).getCount();
//   					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
//   						drprOthcc7 += RegPenRemOthCACHCount.get(indx).getCount();
//   					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprOthcc5 += RegPenRemOthCACHCount.get(indx).getCount();
//   					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprOthcc2 += RegPenRemOthCACHCount.get(indx).getCount();
//   					} else if (RegPenRemOthCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprOthcc += RegPenRemOthCACHCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenReasOthCMCh.setCellValue(regPenRemOthCMCh);
//   					headerCellRegPenReasOthCMCh.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh1.setCellValue(drprOthcc15 == 0 ? "" : drprOthcc15 + "");
//   					headerCellRegPenReasOthCMCh1.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh2.setCellValue(drprOthcc11 == 0 ? "" : drprOthcc11 + "");
//   					headerCellRegPenReasOthCMCh2.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh3.setCellValue(drprOthcc7 == 0 ? "" : drprOthcc7 + "");
//   					headerCellRegPenReasOthCMCh3.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh4.setCellValue(drprOthcc5 == 0 ? "" : drprOthcc5 + "");
//   					headerCellRegPenReasOthCMCh4.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh5.setCellValue(drprOthcc2 == 0 ? "" : drprOthcc2 + "");
//   					headerCellRegPenReasOthCMCh5.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh6.setCellValue(drprOthcc == 0 ? "" : drprOthcc + "");
//   					headerCellRegPenReasOthCMCh6.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMCh7.setCellValue(drprOthcc15 + drprOthcc11 + drprOthcc7 + drprOthcc5 + drprOthcc2 + drprOthcc);
//   					headerCellRegPenReasOthCMCh7.setCellStyle(style32);
//   				}
//
//   				// Regulatory - Pending Reason (CAMS - CHENNAI) Subtype
//
//   				int dRegpenReasOthCACHs15 = 0, dRegpenReasOthCACHs11 = 0, dRegpenReasOthCACHs7 = 0, dRegpenReasOthCACHs5 = 0, dRegpenReasOthCACHs2 = 0,
//   						dRegpenReasOthCACHs = 0;
//   				String remarkRegPenReasOthCamsCheSub = "";
//   			
//   				for (int indx = 0; indx < RegPenReasOthCAChList.size(); indx++) {
//
//   					if (!remarkRegPenReasOthCamsCheSub.equalsIgnoreCase(RegPenReasOthCAChList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenReasOthCamsCheSub != null && !remarkRegPenReasOthCamsCheSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReasOthCACHSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReasOthCACHSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReasOthCACHSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReasOthCACHSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReasOthCACHSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReasOthCACHSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReasOthCACHSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReasOthCACHSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenReasOthCACHSub1.setCellValue(remarkRegPenReasOthCamsCheSub);
//   							headerCellRegPenReasOthCACHSub1.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub2.setCellValue(dRegpenReasOthCACHs15 == 0 ? "" : dRegpenReasOthCACHs15 + "");
//   							headerCellRegPenReasOthCACHSub2.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub3.setCellValue(dRegpenReasOthCACHs11 == 0 ? "" : dRegpenReasOthCACHs11 + "");
//   							headerCellRegPenReasOthCACHSub3.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub4.setCellValue(dRegpenReasOthCACHs7 == 0 ? "" : dRegpenReasOthCACHs7 + "");
//   							headerCellRegPenReasOthCACHSub4.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub5.setCellValue(dRegpenReasOthCACHs5 == 0 ? "" : dRegpenReasOthCACHs5 + "");
//   							headerCellRegPenReasOthCACHSub5.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub6.setCellValue(dRegpenReasOthCACHs2 == 0 ? "" : dRegpenReasOthCACHs2 + "");
//   							headerCellRegPenReasOthCACHSub6.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub7.setCellValue(dRegpenReasOthCACHs == 0 ? "" : dRegpenReasOthCACHs + "");
//   							headerCellRegPenReasOthCACHSub7.setCellStyle(style31);
//
//   							headerCellRegPenReasOthCACHSub8.setCellValue(dRegpenReasOthCACHs15 + dRegpenReasOthCACHs11 + dRegpenReasOthCACHs7
//   									+ dRegpenReasOthCACHs5 + dRegpenReasOthCACHs2 + dRegpenReasOthCACHs);
//   							headerCellRegPenReasOthCACHSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenReasOthCamsCheSub = RegPenReasOthCAChList.get(indx).getStandardRemark();
//
//   						dRegpenReasOthCACHs15 = 0;
//   						dRegpenReasOthCACHs11 = 0;
//   						dRegpenReasOthCACHs7 = 0;
//   						dRegpenReasOthCACHs5 = 0;
//   						dRegpenReasOthCACHs2 = 0;
//   						dRegpenReasOthCACHs = 0;
//
//   					}
//
////   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasOthCACHs15 += RegPenReasOthCAChList.get(indx).getCount();
//   					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenReasOthCACHs11 += RegPenReasOthCAChList.get(indx).getCount();
//   					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenReasOthCACHs7 += RegPenReasOthCAChList.get(indx).getCount();
//   					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasOthCACHs5 += RegPenReasOthCAChList.get(indx).getCount();
//   					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenReasOthCACHs2 += RegPenReasOthCAChList.get(indx).getCount();
//   					} else if (RegPenReasOthCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasOthCACHs += RegPenReasOthCAChList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenReasOthCamsCheSub != null && !remarkRegPenReasOthCamsCheSub.equals("")) {
//   					
//   					
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenReasOthCACHSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenReasOthCACHSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenReasOthCACHSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenReasOthCACHSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenReasOthCACHSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenReasOthCACHSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenReasOthCACHSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenReasOthCACHSub8 = rowHeadernros.createCell(7);
//
//   					headerCellRegPenReasOthCACHSub1.setCellValue(remarkRegPenReasOthCamsCheSub);
//   					headerCellRegPenReasOthCACHSub1.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub2.setCellValue(dRegpenReasOthCACHs15 == 0 ? "" : dRegpenReasOthCACHs15 + "");
//   					headerCellRegPenReasOthCACHSub2.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub3.setCellValue(dRegpenReasOthCACHs11 == 0 ? "" : dRegpenReasOthCACHs11 + "");
//   					headerCellRegPenReasOthCACHSub3.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub4.setCellValue(dRegpenReasOthCACHs7 == 0 ? "" : dRegpenReasOthCACHs7 + "");
//   					headerCellRegPenReasOthCACHSub4.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub5.setCellValue(dRegpenReasOthCACHs5 == 0 ? "" : dRegpenReasOthCACHs5 + "");
//   					headerCellRegPenReasOthCACHSub5.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub6.setCellValue(dRegpenReasOthCACHs2 == 0 ? "" : dRegpenReasOthCACHs2 + "");
//   					headerCellRegPenReasOthCACHSub6.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub7.setCellValue(dRegpenReasOthCACHs == 0 ? "" : dRegpenReasOthCACHs + "");
//   					headerCellRegPenReasOthCACHSub7.setCellStyle(style31);
//
//   					headerCellRegPenReasOthCACHSub8.setCellValue(dRegpenReasOthCACHs15 + dRegpenReasOthCACHs11 + dRegpenReasOthCACHs7
//   							+ dRegpenReasOthCACHs5 + dRegpenReasOthCACHs2 + dRegpenReasOthCACHs);
//   					headerCellRegPenReasOthCACHSub8.setCellStyle(style31);
//
//   				}
//
//   				
//   				
//   				// ===========================================================================================================================
//
//   				// Regulatory - Pending Reason Other Channel count (Cams- MUMBAI)
//   				
//   		 List<FinopsPayoutMisModel> RegPenRemOthCAMUCount =finopsMISRepoImpl.MisRegPenRemOthCAMUCount("Regulatory");
//   				 int drprOthcm15 = 0, drprOthcm11 = 0, drprOthcm7 = 0, drprOthcm5 = 0, drprOthcm2 = 0, drprOthcm = 0;
//   					String regPenRemOthCMMu = "CAMS - MUMBAI";
//
//   			
//   				for (int indx = 0; indx < RegPenRemOthCAMUCount.size(); indx++) {
//   					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   					XSSFCell headerCellRegPenReasOthCMMu = rowHeaderpd.createCell(0);
//   					XSSFCell headerCellRegPenReasOthCMMu1 = rowHeaderpd.createCell(1);
//   					XSSFCell headerCellRegPenReasOthCMMu2 = rowHeaderpd.createCell(2);
//   					XSSFCell headerCellRegPenReasOthCMMu3 = rowHeaderpd.createCell(3);
//   					XSSFCell headerCellRegPenReasOthCMMu4 = rowHeaderpd.createCell(4);
//   					XSSFCell headerCellRegPenReasOthCMMu5 = rowHeaderpd.createCell(5);
//   					XSSFCell headerCellRegPenReasOthCMMu6 = rowHeaderpd.createCell(6);
//   					XSSFCell headerCellRegPenReasOthCMMu7 = rowHeaderpd.createCell(7);
//
//   					
//
////   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
////   						 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());
//
//   					if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						drprOthcm15 += RegPenRemOthCAMUCount.get(indx).getCount();
//   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						drprOthcm11 += RegPenRemOthCAMUCount.get(indx).getCount();
//   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
//   						drprOthcm7 += RegPenRemOthCAMUCount.get(indx).getCount();
//   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						drprOthcm5 += RegPenRemOthCAMUCount.get(indx).getCount();
//   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						drprOthcm2 += RegPenRemOthCAMUCount.get(indx).getCount();
//   					} else if (RegPenRemOthCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						drprOthcm += RegPenRemOthCAMUCount.get(indx).getCount();
//   					}
//   					
//   					
//   					headerCellRegPenReasOthCMMu.setCellValue(regPenRemOthCMMu);
//   					headerCellRegPenReasOthCMMu.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu1.setCellValue(drprOthcm15 == 0 ? "" : drprOthcm15 + "");
//   					headerCellRegPenReasOthCMMu1.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu2.setCellValue(drprOthcm11 == 0 ? "" : drprOthcm11 + "");
//   					headerCellRegPenReasOthCMMu2.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu3.setCellValue(drprOthcm7 == 0 ? "" : drprOthcm7 + "");
//   					headerCellRegPenReasOthCMMu3.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu4.setCellValue(drprOthcm5 == 0 ? "" : drprOthcm5 + "");
//   					headerCellRegPenReasOthCMMu4.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu5.setCellValue(drprOthcm2 == 0 ? "" : drprOthcm2 + "");
//   					headerCellRegPenReasOthCMMu5.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu6.setCellValue(drprOthcm == 0 ? "" : drprOthcm + "");
//   					headerCellRegPenReasOthCMMu6.setCellStyle(style32);
//
//   					headerCellRegPenReasOthCMMu7.setCellValue(drprOthcm15 + drprOthcm11 + drprOthcm7 + drprOthcm5 + drprOthcm2 + drprOthcm);
//   					headerCellRegPenReasOthCMMu7.setCellStyle(style32);
//   				}
//
//   				
//   				// Regulatory - Pending Reason (CAMS -Mumbai) Subtype
//
//   				int dRegpenReasOthCAMUs15 = 0, dRegpenReasOthCAMUs11 = 0, dRegpenReasOthCAMUs7 = 0, dRegpenReasOthCAMUs5 = 0, dRegpenReasOthCAMUs2 = 0,
//   						dRegpenReasOthCAMUs = 0;
//   				String remarkRegPenReasOthCamsMUSub = "";
//
//   				for (int indx = 0; indx < RegPenReasOthCAMUList.size(); indx++) {
//
//   					if (!remarkRegPenReasOthCamsMUSub.equalsIgnoreCase(RegPenReasOthCAMUList.get(indx).getStandardRemark())) {
//   						if ((remarkRegPenReasOthCamsMUSub != null && !remarkRegPenReasOthCamsMUSub.equals(""))) {
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReaOthCAMUSub1 = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReaOthCAMUSub2 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReaOthCAMUSub3 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReaOthCAMUSub4 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReaOthCAMUSub5 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReaOthCAMUSub6 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReaOthCAMUSub7 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReaOthCAMUSub8 = rowHeadernros.createCell(7);
//
//   							headerCellRegPenReaOthCAMUSub1.setCellValue(remarkRegPenReasOthCamsMUSub);
//   							headerCellRegPenReaOthCAMUSub1.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub2.setCellValue(dRegpenReasOthCAMUs15 == 0 ? "" : dRegpenReasOthCAMUs15 + "");
//   							headerCellRegPenReaOthCAMUSub2.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub3.setCellValue(dRegpenReasOthCAMUs11 == 0 ? "" : dRegpenReasOthCAMUs11 + "");
//   							headerCellRegPenReaOthCAMUSub3.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub4.setCellValue(dRegpenReasOthCAMUs7 == 0 ? "" : dRegpenReasOthCAMUs7 + "");
//   							headerCellRegPenReaOthCAMUSub4.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub5.setCellValue(dRegpenReasOthCAMUs5 == 0 ? "" : dRegpenReasOthCAMUs5 + "");
//   							headerCellRegPenReaOthCAMUSub5.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub6.setCellValue(dRegpenReasOthCAMUs2 == 0 ? "" : dRegpenReasOthCAMUs2 + "");
//   							headerCellRegPenReaOthCAMUSub6.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub7.setCellValue(dRegpenReasOthCAMUs == 0 ? "" : dRegpenReasOthCAMUs + "");
//   							headerCellRegPenReaOthCAMUSub7.setCellStyle(style31);
//
//   							headerCellRegPenReaOthCAMUSub8.setCellValue(dRegpenReasOthCAMUs15 + dRegpenReasOthCAMUs11 + dRegpenReasOthCAMUs7
//   									+ dRegpenReasOthCAMUs5 + dRegpenReasOthCAMUs2 + dRegpenReasOthCAMUs);
//   							headerCellRegPenReaOthCAMUSub8.setCellStyle(style31);
//   						}
//
//   						remarkRegPenReasOthCamsMUSub = RegPenReasOthCAMUList.get(indx).getStandardRemark();
//
//   						dRegpenReasOthCAMUs15 = 0;
//   						dRegpenReasOthCAMUs11 = 0;
//   						dRegpenReasOthCAMUs7 = 0;
//   						dRegpenReasOthCAMUs5 = 0;
//   						dRegpenReasOthCAMUs2 = 0;
//   						dRegpenReasOthCAMUs = 0;
//
//   					}
//
////   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   									 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   					if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   						dRegpenReasOthCAMUs15 += RegPenReasOthCAMUList.get(indx).getCount();
//   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   						dRegpenReasOthCAMUs11 += RegPenReasOthCAMUList.get(indx).getCount();
//   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   						dRegpenReasOthCAMUs7 += RegPenReasOthCAMUList.get(indx).getCount();
//   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   						dRegpenReasOthCAMUs5 += RegPenReasOthCAMUList.get(indx).getCount();
//   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   						dRegpenReasOthCAMUs2 += RegPenReasOthCAMUList.get(indx).getCount();
//   					} else if (RegPenReasOthCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   						dRegpenReasOthCAMUs += RegPenReasOthCAMUList.get(indx).getCount();
//   					}
//   				}
//
//   				if (remarkRegPenReasOthCamsMUSub != null && !remarkRegPenReasOthCamsMUSub.equals("")) {
//
//   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   					XSSFCell headerCellRegPenReaOthCAMUSub1 = rowHeadernros.createCell(0);
//   					XSSFCell headerCellRegPenReaOthCAMUSub2 = rowHeadernros.createCell(1);
//   					XSSFCell headerCellRegPenReaOthCAMUSub3 = rowHeadernros.createCell(2);
//   					XSSFCell headerCellRegPenReaOthCAMUSub4 = rowHeadernros.createCell(3);
//   					XSSFCell headerCellRegPenReaOthCAMUSub5 = rowHeadernros.createCell(4);
//   					XSSFCell headerCellRegPenReaOthCAMUSub6 = rowHeadernros.createCell(5);
//   					XSSFCell headerCellRegPenReaOthCAMUSub7 = rowHeadernros.createCell(6);
//   					XSSFCell headerCellRegPenReaOthCAMUSub8 = rowHeadernros.createCell(7);
//
//
//
//   					headerCellRegPenReaOthCAMUSub1.setCellValue(remarkRegPenReasOthCamsMUSub);
//   					headerCellRegPenReaOthCAMUSub1.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub2.setCellValue(dRegpenReasOthCAMUs15 == 0 ? "" : dRegpenReasOthCAMUs15 + "");
//   					headerCellRegPenReaOthCAMUSub2.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub3.setCellValue(dRegpenReasOthCAMUs11 == 0 ? "" : dRegpenReasOthCAMUs11 + "");
//   					headerCellRegPenReaOthCAMUSub3.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub4.setCellValue(dRegpenReasOthCAMUs7 == 0 ? "" : dRegpenReasOthCAMUs7 + "");
//   					headerCellRegPenReaOthCAMUSub4.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub5.setCellValue(dRegpenReasOthCAMUs5 == 0 ? "" : dRegpenReasOthCAMUs5 + "");
//   					headerCellRegPenReaOthCAMUSub5.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub6.setCellValue(dRegpenReasOthCAMUs2 == 0 ? "" : dRegpenReasOthCAMUs2 + "");
//   					headerCellRegPenReaOthCAMUSub6.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub7.setCellValue(dRegpenReasOthCAMUs == 0 ? "" : dRegpenReasOthCAMUs + "");
//   					headerCellRegPenReaOthCAMUSub7.setCellStyle(style31);
//
//   					headerCellRegPenReaOthCAMUSub8.setCellValue(dRegpenReasOthCAMUs15 + dRegpenReasOthCAMUs11 + dRegpenReasOthCAMUs7
//   							+ dRegpenReasOthCAMUs5 + dRegpenReasOthCAMUs2 + dRegpenReasOthCAMUs);
//   					headerCellRegPenReaOthCAMUSub8.setCellStyle(style31);
//
//   				}
//
//
//
//   		// ===========================================================================================================================
//   				
//   				
//   				
//   				// Regulatory - Pending Reason Other Channel (IPRU)
//   				
//   				 List<FinopsPayoutMisModel> RegPenRemOthIPRUCount =finopsMISRepoImpl.MisRegPenRemOthIPRUCount("Regulatory");
//   				 int drprOthip15 = 0, drprOthip11 = 0, drprOthip7 = 0, drprOthip5 = 0, drprOthip2 = 0, drprOthip = 0;
//   					String regPenRemOthip = "IPRU";
//
//   					
//   						for (int indx = 0; indx < RegPenRemOthIPRUCount.size(); indx++) {
//   							XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   							XSSFCell headerCellRegPenOthip = rowHeaderpd.createCell(0);
//   							XSSFCell headerCellRegPenOthip1 = rowHeaderpd.createCell(1);
//   							XSSFCell headerCellRegPenOthip2 = rowHeaderpd.createCell(2);
//   							XSSFCell headerCellRegPenOthip3 = rowHeaderpd.createCell(3);
//   							XSSFCell headerCellRegPenOthip4 = rowHeaderpd.createCell(4);
//   							XSSFCell headerCellRegPenOthip5 = rowHeaderpd.createCell(5);
//   							XSSFCell headerCellRegPenOthip6 = rowHeaderpd.createCell(6);
//   							XSSFCell headerCellRegPenOthip7 = rowHeaderpd.createCell(7);
//
////   								 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getCount());
////   								 //System.out.println("Ageing value: " + RegPenRemOthCACHCount.get(indx).getAgeing());
//
//   							if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   								drprOthip15 += RegPenRemOthIPRUCount.get(indx).getCount();
//   							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   								drprOthip11 += RegPenRemOthIPRUCount.get(indx).getCount();
//   							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print
//   																													// count
//   								drprOthip7 += RegPenRemOthIPRUCount.get(indx).getCount();
//   							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   								drprOthip5 += RegPenRemOthIPRUCount.get(indx).getCount();
//   							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   								drprOthip2 += RegPenRemOthIPRUCount.get(indx).getCount();
//   							} else if (RegPenRemOthIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   								drprOthip += RegPenRemOthIPRUCount.get(indx).getCount();
//   							}
//   							
//   							headerCellRegPenOthip.setCellValue(regPenRemOthip);
//   							headerCellRegPenOthip.setCellStyle(style32);
//
//   							headerCellRegPenOthip1.setCellValue(drprOthip15 == 0 ? "" : drprOthip15 + "");
//   							headerCellRegPenOthip1.setCellStyle(style32);
//
//   							headerCellRegPenOthip2.setCellValue(drprOthip11 == 0 ? "" : drprOthip11 + "");
//   							headerCellRegPenOthip2.setCellStyle(style32);
//
//   							headerCellRegPenOthip3.setCellValue(drprOthip7 == 0 ? "" : drprOthip7 + "");
//   							headerCellRegPenOthip3.setCellStyle(style32);
//
//   							headerCellRegPenOthip4.setCellValue(drprOthip5 == 0 ? "" : drprOthip5 + "");
//   							headerCellRegPenOthip4.setCellStyle(style32);
//
//   							headerCellRegPenOthip5.setCellValue(drprOthip2 == 0 ? "" : drprOthip2 + "");
//   							headerCellRegPenOthip5.setCellStyle(style32);
//
//   							headerCellRegPenOthip6.setCellValue(drprOthip == 0 ? "" : drprOthip + "");
//   							headerCellRegPenOthip6.setCellStyle(style32);
//
//   							headerCellRegPenOthip7
//   									.setCellValue(drprOthip15 + drprOthip11 + drprOthip7 + drprOthip5 + drprOthip2 + drprOthip);
//   							headerCellRegPenOthip7.setCellStyle(style32);
//
//   							
//   							
//   							
//   						}
//
//   						// Regulatory - Pending Reason (IPRU) Subtype
//
//   						int dRegpenReasoOthips15 = 0, dRegpenReasOthips11 = 0, dRegpenReasOthips7 = 0, dRegpenReasOthips5 = 0, dRegpenReasOthips2 = 0,
//   								dRegpenReasOthips = 0;
//   						String remarkRegPenReasOthipSub = "";
//   				
//   						for (int indx = 0; indx < RegPenReasonOthipruList.size(); indx++) {
//
//   							if (!remarkRegPenReasOthipSub.equalsIgnoreCase(RegPenReasonOthipruList.get(indx).getStandardRemark())) {
//   								if ((remarkRegPenReasOthipSub != null && !remarkRegPenReasOthipSub.equals(""))) {
//
//   									XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   									XSSFCell headerCellRegPenReasOthip = rowHeadernros.createCell(0);
//   									XSSFCell headerCellRegPenReasOthip1 = rowHeadernros.createCell(1);
//   									XSSFCell headerCellRegPenReasOthip2 = rowHeadernros.createCell(2);
//   									XSSFCell headerCellRegPenReasOthip3 = rowHeadernros.createCell(3);
//   									XSSFCell headerCellRegPenReasOthip4 = rowHeadernros.createCell(4);
//   									XSSFCell headerCellRegPenReasOthip5 = rowHeadernros.createCell(5);
//   									XSSFCell headerCellRegPenReasOthip6 = rowHeadernros.createCell(6);
//   									XSSFCell headerCellRegPenReasOthip7 = rowHeadernros.createCell(7);
//
//   									headerCellRegPenReasOthip.setCellValue(remarkRegPenReasOthipSub);
//   									headerCellRegPenReasOthip.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip1.setCellValue(dRegpenReasoOthips15 == 0 ? "" : dRegpenReasoOthips15 + "");
//   									headerCellRegPenReasOthip1.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip2.setCellValue(dRegpenReasOthips11 == 0 ? "" : dRegpenReasOthips11 + "");
//   									headerCellRegPenReasOthip2.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip3.setCellValue(dRegpenReasOthips7 == 0 ? "" : dRegpenReasOthips7 + "");
//   									headerCellRegPenReasOthip3.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip4.setCellValue(dRegpenReasOthips5 == 0 ? "" : dRegpenReasOthips5 + "");
//   									headerCellRegPenReasOthip4.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip5.setCellValue(dRegpenReasOthips2 == 0 ? "" : dRegpenReasOthips2 + "");
//   									headerCellRegPenReasOthip5.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip6.setCellValue(dRegpenReasOthips == 0 ? "" : dRegpenReasOthips + "");
//   									headerCellRegPenReasOthip6.setCellStyle(style31);
//
//   									headerCellRegPenReasOthip7.setCellValue(dRegpenReasoOthips15 + dRegpenReasOthips11 + dRegpenReasOthips7
//   											+ dRegpenReasOthips5 + dRegpenReasOthips2 + dRegpenReasOthips);
//   									headerCellRegPenReasOthip7.setCellStyle(style31);
//   								}
//
//   								remarkRegPenReasOthipSub = RegPenReasonOthipruList.get(indx).getStandardRemark();
//
//   								dRegpenReasoOthips15 = 0;
//   								dRegpenReasOthips11 = 0;
//   								dRegpenReasOthips7 = 0;
//   								dRegpenReasOthips5 = 0;
//   								dRegpenReasOthips2 = 0;
//   								dRegpenReasOthips = 0;
//
//   							}
//
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   							if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   								dRegpenReasoOthips15 += RegPenReasonOthipruList.get(indx).getCount();
//   							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   								dRegpenReasOthips11 += RegPenReasonOthipruList.get(indx).getCount();
//   							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   								dRegpenReasOthips7 += RegPenReasonOthipruList.get(indx).getCount();
//   							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   								dRegpenReasOthips5 += RegPenReasonOthipruList.get(indx).getCount();
//   							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   								dRegpenReasOthips2 += RegPenReasonOthipruList.get(indx).getCount();
//   							} else if (RegPenReasonOthipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   								dRegpenReasOthips += RegPenReasonOthipruList.get(indx).getCount();
//   							}
//   						}
//
//   						if (remarkRegPenReasOthipSub != null && !remarkRegPenReasOthipSub.equals("")) {
//
//
//   							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   							XSSFCell headerCellRegPenReasOthip = rowHeadernros.createCell(0);
//   							XSSFCell headerCellRegPenReasOthip1 = rowHeadernros.createCell(1);
//   							XSSFCell headerCellRegPenReasOthip2 = rowHeadernros.createCell(2);
//   							XSSFCell headerCellRegPenReasOthip3 = rowHeadernros.createCell(3);
//   							XSSFCell headerCellRegPenReasOthip4 = rowHeadernros.createCell(4);
//   							XSSFCell headerCellRegPenReasOthip5 = rowHeadernros.createCell(5);
//   							XSSFCell headerCellRegPenReasOthip6 = rowHeadernros.createCell(6);
//   							XSSFCell headerCellRegPenReasOthip7 = rowHeadernros.createCell(7);
//
//
//   							headerCellRegPenReasOthip.setCellValue(remarkRegPenReasOthipSub);
//   							headerCellRegPenReasOthip.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip1.setCellValue(dRegpenReasoOthips15 == 0 ? "" : dRegpenReasoOthips15 + "");
//   							headerCellRegPenReasOthip1.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip2.setCellValue(dRegpenReasOthips11 == 0 ? "" : dRegpenReasOthips11 + "");
//   							headerCellRegPenReasOthip2.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip3.setCellValue(dRegpenReasOthips7 == 0 ? "" : dRegpenReasOthips7 + "");
//   							headerCellRegPenReasOthip3.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip4.setCellValue(dRegpenReasOthips5 == 0 ? "" : dRegpenReasOthips5 + "");
//   							headerCellRegPenReasOthip4.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip5.setCellValue(dRegpenReasOthips2 == 0 ? "" : dRegpenReasOthips2 + "");
//   							headerCellRegPenReasOthip5.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip6.setCellValue(dRegpenReasOthips == 0 ? "" : dRegpenReasOthips + "");
//   							headerCellRegPenReasOthip6.setCellStyle(style31);
//
//   							headerCellRegPenReasOthip7.setCellValue(dRegpenReasoOthips15 + dRegpenReasOthips11 + dRegpenReasOthips7 + dRegpenReasOthips5
//   									+ dRegpenReasOthips2 + dRegpenReasOthips);
//   							headerCellRegPenReasOthip7.setCellStyle(style31);
//
//   						}
//   						
//   						
//   //==========================================================================================================================================================================
//   						// Grand Total pending reason 
//
//   						XSSFRow grandTotalRegPenReasRow = sheet1.createRow(++prorow);
//   						XSSFCell grandTotalRegPenResCell1 = grandTotalRegPenReasRow.createCell(0);
//   						XSSFCell grandTotalRegPenResCell2 = grandTotalRegPenReasRow.createCell(1);
//   						XSSFCell grandTotalRegPenResCell3 = grandTotalRegPenReasRow.createCell(2);
//   						XSSFCell grandTotalRegPenResCell4 = grandTotalRegPenReasRow.createCell(3);
//   						XSSFCell grandTotalRegPenResCell5 = grandTotalRegPenReasRow.createCell(4);
//   						XSSFCell grandTotalRegPenResCell6 = grandTotalRegPenReasRow.createCell(5);
//   						XSSFCell grandTotalRegPenResCell7 = grandTotalRegPenReasRow.createCell(6);
//   						XSSFCell grandTotalRegPenResCell8 = grandTotalRegPenReasRow.createCell(7);
//
//   						grandTotalRegPenResCell1.setCellValue("Grand Total");
//   						grandTotalRegPenResCell1.setCellStyle(style30);
//
//   						grandTotalRegPenResCell2.setCellValue(drpic15 + drproc15);
//   						grandTotalRegPenResCell2.setCellStyle(style30);
//
//   						grandTotalRegPenResCell3.setCellValue(drpic11 + drproc11);
//   						grandTotalRegPenResCell3.setCellStyle(style30);
//
//   						grandTotalRegPenResCell4.setCellValue(drpicp7 + drproc7);
//   						grandTotalRegPenResCell4.setCellStyle(style30);
//
//   						grandTotalRegPenResCell5.setCellValue(drpicp5 + drproc5);
//   						grandTotalRegPenResCell5.setCellStyle(style30);
//
//   						grandTotalRegPenResCell6.setCellValue(drpic2 + drproc2);
//   						grandTotalRegPenResCell6.setCellStyle(style30);
//
//   						grandTotalRegPenResCell7.setCellValue(drpic + drproc1);
//   						grandTotalRegPenResCell7.setCellStyle(style30);
//
//   						grandTotalRegPenResCell8.setCellValue((drpic15 + drpic11 + drpicp7 + drpicp5 + drpic2 + drpic)
//   								+ (drproc15 + drproc11 + drproc7 + drproc5 + drproc2 + drproc1));
//   						grandTotalRegPenResCell8.setCellStyle(style30);
//
//   //==========================================================================================================================================================================
//
//
//      }
//
//      
//      private void eigNonRegPenReasonSubTable(XSSFWorkbook workbook, XSSFSheet sheet1) {
//    	  
//    	  
//    	  
//      	++prorow;
//      	
//      	//ICICI CHanneL
//      	
//       List<FinopsPayoutMisModel> NonRegIciCount = finopsMISRepoImpl.MisNonRegiciCount("Non Regulatory");
//     	  
//       List<FinopsPayoutMisModel> NonRegPenRemPDMuCount = finopsMISRepoImpl.MisNonRegPenRemIcPDMUCount("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasPDMuList = finopsMISRepoImpl.MisPivotNonRegPenReasIcList("Non Regulatory");
//        
//       List<FinopsPayoutMisModel> NonRegPenRemIcCACHCount =finopsMISRepoImpl.MisNonRegPenRemIcCACHCount("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasIcCAChList = finopsMISRepoImpl.MisPivotNonRegPenReasonIcCACHList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> NonRegPenRemIcPDCHCount =finopsMISRepoImpl.MisNonRegPenRemIcPDCHCount("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasIcPDChList = finopsMISRepoImpl.MisPivotNonRegPenReasonIcPDCHList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenRemIcDGCLCount = finopsMISRepoImpl.MisNonRegPenReasonIcDGCLCount("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasoIcDGCLList = finopsMISRepoImpl.MisNonRegPenReasonIcDGCLList("Non Regulatory");
//
//     	List<FinopsPayoutMisModel> RegPenRemicCAMUCount =finopsMISRepoImpl.MisRegPenRemIcCAMUCount("Non Regulatory");
//
//      	List<FinopsPayoutMisModel> nonRegPenReasIcCAMUList =finopsMISRepoImpl.MisPivotNonRegPenResIcCAMUList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> NonRegPenRemIcIPRUCount =finopsMISRepoImpl.MisNonRegPenRemIcIPRUCount("Non Regulatory");
//
//       List<FinopsPayoutMisModel> NonRegPenResIcipruList =finopsMISRepoImpl.MisPivotNonRegPenResIcIPRUList("Non Regulatory");
//
//       
//       
//       
//       List<FinopsPayoutMisModel> nonRegPenReasOthPDMuList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDMUList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasOthPDChList = finopsMISRepoImpl.MisPivotRegPenReasonOthPDCHList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasOthDGCLList = finopsMISRepoImpl.MisPivotRegPenReasonOthDGCLList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasOthCAChList = finopsMISRepoImpl.MisPivotRegPenReasonOthCACHList("Non Regulatory");
//
//       List<FinopsPayoutMisModel> nonRegPenReasOthCAMUList = finopsMISRepoImpl.MisPivotRegPenReasonOthCAMUList("Non Regulatory");
//       		
//       List<FinopsPayoutMisModel> nonRegPenReasonOthipruList = finopsMISRepoImpl.MisPivotRegPenReasonOthIPRUList("Non Regulatory");
//       		
//
//       	
//  		  
////    	   	List<FinopsPayoutMisModel> NonRegPenRemIcPDChList =finopsMISRepoImpl.MisPivotNonRegPenRemIcPDCHList("Non Regulatory");
//    	   		  
//    	   		  
////    	   	List<FinopsPayoutMisModel> NonRegPenRemIcipruList =finopsMISRepoImpl.MisPivotNonRegPenRemIcIPRUList("Non Regulatory");
////    	   		
////    	   		
////    	   	List<FinopsPayoutMisModel> NonRegPenRemIcCAChList =finopsMISRepoImpl.MisPivotNonRegPenRemIcCACHList("Non Regulatory");
////    	   	
////    	   	
////    	       List<FinopsPayoutMisModel> NonRegPenRemPDMuList = finopsMISRepoImpl.MisPivotNonRegPenRemIcList("Non Regulatory");
////    	       
//
//     	  
//
//
//     		
//     	   ++prorow;
//     	   
//     	   
//     	   
//     	   
//     	   
//     	   XSSFFont font30 = workbook.createFont();
//     		font30.setFontName("Calibri");
//     		font30.setFontHeightInPoints((short) 11);
//     		font30.setBold(true);
//
//     		XSSFFont font31 = workbook.createFont();
//     		font31.setFontName("Calibri");
//     		font31.setColor(IndexedColors.WHITE.getIndex());
//     		font31.setBold(true);
//     		font31.setFontHeightInPoints((short) 11);
//
//     		XSSFFont font32 = workbook.createFont();
//     		font32.setFontName("Calibri");
//     		font32.setColor(IndexedColors.BLACK.getIndex());
//     		font32.setBold(true);
//     		font32.setFontHeightInPoints((short) 11);
//
//     		DataFormat fmt6 = workbook.createDataFormat();
//     		CellStyle cellStyle31 = workbook.createCellStyle();
//     		cellStyle31.setDataFormat(fmt6.getFormat("@"));
//
//     		XSSFCellStyle style30 = workbook.createCellStyle();
//     		style30.setFont(font31);
//     		style30.setDataFormat(fmt6.getFormat("@"));
//     		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//     		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
//     		style30.setBorderTop(BorderStyle.THIN);
//     		style30.setBorderBottom(BorderStyle.THIN);
//     		style30.setBorderRight(BorderStyle.THIN);
//     		style30.setBorderLeft(BorderStyle.THIN);
////     		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
//
//     		XSSFCellStyle style32 = workbook.createCellStyle();
//     		style32.setFont(font32);
//     		style32.setDataFormat(fmt6.getFormat("@"));
//     		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//     		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
//     		style32.setBorderTop(BorderStyle.THIN);
//     		style32.setBorderBottom(BorderStyle.THIN);
//     		style32.setBorderRight(BorderStyle.THIN);
//     		style32.setBorderLeft(BorderStyle.THIN);
//
//     		XSSFCellStyle style31 = workbook.createCellStyle();
//     		style31.setFont(font30);
//     		style31.setDataFormat(fmt6.getFormat("@"));
//     		style31.setBorderTop(BorderStyle.THIN);
//     		style31.setBorderBottom(BorderStyle.THIN);
//     		style31.setBorderRight(BorderStyle.THIN);
//     		style31.setBorderLeft(BorderStyle.THIN);
////     		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
//
//     		
//     	    XSSFRow TATOpenCallsRowNR = sheet1.createRow(++prorow);
//     		XSSFCell TatOpenCellnonRegRes = TATOpenCallsRowNR.createCell(0);
//
//
//     		TatOpenCellnonRegRes.setCellValue("'TAT Wise Sub Types Open Call Remark's  as of ");
//     		TatOpenCellnonRegRes.setCellStyle(style30);
//
//
//
//
//     		XSSFRow NonRegPendingResRow= sheet1.createRow(++prorow);
//     		XSSFCell TatOpenNonRegResCell1 = NonRegPendingResRow.createCell(0);
//     		XSSFCell TatOpenNonRegResCell2 = NonRegPendingResRow.createCell(1);
//     		XSSFCell TatOpenNonRegResCell3 = NonRegPendingResRow.createCell(2);
//     		XSSFCell TatOpenNonRegResCell4 = NonRegPendingResRow.createCell(3);
//     		XSSFCell TatOpenNonRegResCell5 = NonRegPendingResRow.createCell(4);
//     		XSSFCell TatOpenNonRegResCell6 = NonRegPendingResRow.createCell(5);
//     		XSSFCell TatOpenNonRegResCell7 = NonRegPendingResRow.createCell(6);
//     		XSSFCell TatOpenNonRegResCell8 = NonRegPendingResRow.createCell(7);
//
//
//     		TatOpenNonRegResCell1.setCellValue("Non - Regulatory -  Pending Reason's");
//     		TatOpenNonRegResCell1.setCellStyle(style30);
//
//     		TatOpenNonRegResCell2.setCellValue("> 15 Days");
//     		TatOpenNonRegResCell2.setCellStyle(style30);
//
//     		TatOpenNonRegResCell3.setCellValue("11-15 Days");
//     		TatOpenNonRegResCell3.setCellStyle(style30);
//
//     		TatOpenNonRegResCell4.setCellValue("7-10 Days");
//     		TatOpenNonRegResCell4.setCellStyle(style30);
//
//     		TatOpenNonRegResCell5.setCellValue("5-6 Days");
//     		TatOpenNonRegResCell5.setCellStyle(style30);
//
//     		TatOpenNonRegResCell6.setCellValue("2-4 Days");
//     		TatOpenNonRegResCell6.setCellStyle(style30);
//
//     		TatOpenNonRegResCell7.setCellValue("0-1 Days");
//     		TatOpenNonRegResCell7.setCellStyle(style30);
//
//     		TatOpenNonRegResCell8.setCellValue("Grand Total");
//     		TatOpenNonRegResCell8.setCellStyle(style30);
//     		
//     		
//     		
//     		//Non  Regulatory - Pending Reason  Icici Final remark
//       		
//            int dnrpric15 = 0, dnrpric11 = 0, dnrpricp7 = 0, dnrpricp5 = 0, dnrpric2 = 0, dnrpric = 0;
//    		String remarknrpric = "ICICI Channel";
//    	
//       		
//    	   	   ++prorow;
//    		for (int indx = 0; indx < NonRegIciCount.size(); indx++) {
//    			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//    			XSSFCell headerCellNonRegPenResic = rowHeaderpd.createCell(0);
//    			XSSFCell headerCellNonRegPenResic1 = rowHeaderpd.createCell(1);
//    			XSSFCell headerCellNonRegPenResic2 = rowHeaderpd.createCell(2);
//    			XSSFCell headerCellNonRegPenResic3 = rowHeaderpd.createCell(3);
//    			XSSFCell headerCellNonRegPenResic4 = rowHeaderpd.createCell(4);
//    			XSSFCell headerCellNonRegPenResic5 = rowHeaderpd.createCell(5);
//    			XSSFCell headerCellNonRegPenResic6 = rowHeaderpd.createCell(6);
//    			XSSFCell headerCellNonRegPenResic7 = rowHeaderpd.createCell(7);
//
//    			
//
////    			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getCount());
////    			 //System.out.println("Ageing value: " + RegIcicount.get(indx).getAgeing());
//
//    			if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//    				dnrpric15 += NonRegIciCount.get(indx).getCount();
//    			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//    				dnrpric11 += NonRegIciCount.get(indx).getCount();
//    			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
//    				dnrpricp7 += NonRegIciCount.get(indx).getCount();
//    			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//    				dnrpricp5 += NonRegIciCount.get(indx).getCount();
//    			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//    				dnrpric2 += NonRegIciCount.get(indx).getCount();
//    			} else if (NonRegIciCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//    				dnrpric += NonRegIciCount.get(indx).getCount();
//    			}
//    		
//    		
//    			headerCellNonRegPenResic.setCellValue(remarknrpric);
//    			headerCellNonRegPenResic.setCellStyle(style32);
//
//    			headerCellNonRegPenResic1.setCellValue(dnrpric15 == 0 ? "" : dnrpric15 + "");
//    			headerCellNonRegPenResic1.setCellStyle(style32);
//
//    			headerCellNonRegPenResic2.setCellValue(dnrpric11 == 0 ? "" : dnrpric11 + "");
//    			headerCellNonRegPenResic2.setCellStyle(style32);
//
//    			headerCellNonRegPenResic3.setCellValue(dnrpricp7 == 0 ? "" : dnrpricp7 + "");
// 			    headerCellNonRegPenResic3.setCellStyle(style32);
//
// 			   headerCellNonRegPenResic4.setCellValue(dnrpricp5 == 0 ? "" : dnrpricp5 + "");
// 			  headerCellNonRegPenResic4.setCellStyle(style32);
//
// 			 headerCellNonRegPenResic5.setCellValue(dnrpric2 == 0 ? "" : dnrpric2 + "");
// 			headerCellNonRegPenResic5.setCellStyle(style32);
//
// 			headerCellNonRegPenResic6.setCellValue(dnrpric == 0 ? "" : dnrpric + "");
// 			headerCellNonRegPenResic6.setCellStyle(style32);
//
// 			headerCellNonRegPenResic7.setCellValue(dnrpric15 + dnrpric11 + dnrpricp7 + dnrpricp5 + dnrpric2 + dnrpric);
// 			headerCellNonRegPenResic7.setCellStyle(style32);
//
//    		}
//    		
//    		
////   		// Non Regulatory - Pending Remark's (PRODATA - MUMBAI) icic channel
//
//				int dnrpripm15 = 0, dnrpripm11 = 0, dnrpripm7 = 0, dnrpripm5 = 0, dnrpripm2 = 0, dnrpripm = 0;
//				String nonregPenRemPDMu = "PRODATA - MUMBAI";
//			
//				for (int indx = 0; indx < NonRegPenRemPDMuCount.size(); indx++) {
//					
//					
//					XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//					XSSFCell headerCellNonRegPenPdMu = rowHeaderpd.createCell(0);
//					XSSFCell headerCellNonRegPenPdMu1 = rowHeaderpd.createCell(1);
//					XSSFCell headerCellNonRegPenPdMu2 = rowHeaderpd.createCell(2);
//					XSSFCell headerCellNonRegPenPdMu3 = rowHeaderpd.createCell(3);
//					XSSFCell headerCellNonRegPenPdMu4 = rowHeaderpd.createCell(4);
//					XSSFCell headerCellNonRegPenPdMu5 = rowHeaderpd.createCell(5);
//					XSSFCell headerCellNonRegPenPdMu6 = rowHeaderpd.createCell(6);
//					XSSFCell headerCellNonRegPenPdMu7 = rowHeaderpd.createCell(7);
////					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
////					 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());
//
//					if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//						dnrpripm15 += NonRegPenRemPDMuCount.get(indx).getCount();
//					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//						dnrpripm11 += NonRegPenRemPDMuCount.get(indx).getCount();
//					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//						dnrpripm7 += NonRegPenRemPDMuCount.get(indx).getCount();
//					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//						dnrpripm5 += NonRegPenRemPDMuCount.get(indx).getCount();
//					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//						dnrpripm2 += NonRegPenRemPDMuCount.get(indx).getCount();
//					} else if (NonRegPenRemPDMuCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//						dnrpripm += NonRegPenRemPDMuCount.get(indx).getCount();
//					}
//					
//					
//
//					headerCellNonRegPenPdMu.setCellValue(nonregPenRemPDMu);
//					headerCellNonRegPenPdMu.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu1.setCellValue(dnrpripm15 == 0 ? "" : dnrpripm15 + "");
//					headerCellNonRegPenPdMu1.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu2.setCellValue(dnrpripm11 == 0 ? "" : dnrpripm11 + "");
//					headerCellNonRegPenPdMu2.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu3.setCellValue(dnrpripm7 == 0 ? "" : dnrpripm7 + "");
//					headerCellNonRegPenPdMu3.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu4.setCellValue(dnrpripm5 == 0 ? "" : dnrpripm5 + "");
//					headerCellNonRegPenPdMu4.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu5.setCellValue(dnrpripm2 == 0 ? "" : dnrpripm2 + "");
//					headerCellNonRegPenPdMu5.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu6.setCellValue(dnrpripm == 0 ? "" : dnrpripm + "");
//					headerCellNonRegPenPdMu6.setCellStyle(style32);
//
//					headerCellNonRegPenPdMu7.setCellValue(dnrpripm15 + dnrpripm11 + dnrpripm7 + dnrpripm5 + dnrpripm2 + dnrpripm);
//					headerCellNonRegPenPdMu7.setCellStyle(style32);
//
//
//				}
//				
////	
//				
//
//				// Regulatory - Pending Remark's ici (PRODATA - MUMBAI) Subtype
//
//				int dnRegpenResics15 = 0, dnRegpenResics11 = 0, dnRegpenResics7 = 0, dnRegpenResics5 = 0, dnRegpenResics2 = 0, dnRegpenResics = 0;
//				String remarkNonRegPenICSub = "";
//			
//				for (int indx = 0; indx < nonRegPenReasPDMuList.size(); indx++) {
//					
//
//					if (!remarkNonRegPenICSub.equalsIgnoreCase(nonRegPenReasPDMuList.get(indx).getStandardRemark())) {
//						if ((remarkNonRegPenICSub != null && !remarkNonRegPenICSub.equals(""))) {
//
//							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//							XSSFCell headerCellNonRegPenResICSub1 = rowHeadernros.createCell(0);
//							XSSFCell headerCellNonRegPenResICSub2 = rowHeadernros.createCell(1);
//							XSSFCell headerCellNonRegPenResICSub3 = rowHeadernros.createCell(2);
//							XSSFCell headerCellNonRegPenResICSub4 = rowHeadernros.createCell(3);
//							XSSFCell headerCellNonRegPenResICSub5 = rowHeadernros.createCell(4);
//							XSSFCell headerCellNonRegPenResICSub6 = rowHeadernros.createCell(5);
//							XSSFCell headerCellNonRegPenResICSub7 = rowHeadernros.createCell(6);
//							XSSFCell headerCellNonRegPenResICSub8 = rowHeadernros.createCell(7);
//
//							headerCellNonRegPenResICSub1.setCellValue(remarkNonRegPenICSub);
//							headerCellNonRegPenResICSub1.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub2.setCellValue(dnRegpenResics15 == 0 ? "" : dnRegpenResics15 + "");
//							headerCellNonRegPenResICSub2.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub3.setCellValue(dnRegpenResics11 == 0 ? "" : dnRegpenResics11 + "");
//							headerCellNonRegPenResICSub3.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub4.setCellValue(dnRegpenResics7 == 0 ? "" : dnRegpenResics7 + "");
//							headerCellNonRegPenResICSub4.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub5.setCellValue(dnRegpenResics5 == 0 ? "" : dnRegpenResics5 + "");
//							headerCellNonRegPenResICSub5.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub6.setCellValue(dnRegpenResics2 == 0 ? "" : dnRegpenResics2 + "");
//							headerCellNonRegPenResICSub6.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub7.setCellValue(dnRegpenResics == 0 ? "" : dnRegpenResics + "");
//							headerCellNonRegPenResICSub7.setCellStyle(style31);
//
//							headerCellNonRegPenResICSub8.setCellValue(
//									dnRegpenResics15 + dnRegpenResics11 + dnRegpenResics7 + dnRegpenResics5 + dnRegpenResics2 + dnRegpenResics);
//							headerCellNonRegPenResICSub8.setCellStyle(style31);
//						}
//
//						remarkNonRegPenICSub = nonRegPenReasPDMuList.get(indx).getStandardRemark();
//
//						dnRegpenResics15 = 0;
//						dnRegpenResics11 = 0;
//						dnRegpenResics7 = 0;
//						dnRegpenResics5 = 0;
//						dnRegpenResics2 = 0;
//						dnRegpenResics = 0;
//
//					}
//
//					if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//						dnRegpenResics15 += nonRegPenReasPDMuList.get(indx).getCount();
//					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//						dnRegpenResics11 += nonRegPenReasPDMuList.get(indx).getCount();
//					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//						dnRegpenResics7 += nonRegPenReasPDMuList.get(indx).getCount();
//					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//						dnRegpenResics5 += nonRegPenReasPDMuList.get(indx).getCount();
//					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//						dnRegpenResics2 += nonRegPenReasPDMuList.get(indx).getCount();
//					} else if (nonRegPenReasPDMuList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//						dnRegpenResics += nonRegPenReasPDMuList.get(indx).getCount();
//					}
//				}
//
//				if (remarkNonRegPenICSub != null && !remarkNonRegPenICSub.equals("")) {
//
//					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//					XSSFCell headerCellNonRegPenResICSub1 = rowHeadernros.createCell(0);
//					XSSFCell headerCellNonRegPenResICSub2 = rowHeadernros.createCell(1);
//					XSSFCell headerCellNonRegPenResICSub3 = rowHeadernros.createCell(2);
//					XSSFCell headerCellNonRegPenResICSub4 = rowHeadernros.createCell(3);
//					XSSFCell headerCellNonRegPenResICSub5 = rowHeadernros.createCell(4);
//					XSSFCell headerCellNonRegPenResICSub6 = rowHeadernros.createCell(5);
//					XSSFCell headerCellNonRegPenResICSub7 = rowHeadernros.createCell(6);
//					XSSFCell headerCellNonRegPenResICSub8 = rowHeadernros.createCell(7);
//
//					headerCellNonRegPenResICSub1.setCellValue(remarkNonRegPenICSub);
//					headerCellNonRegPenResICSub1.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub2.setCellValue(dnRegpenResics15 == 0 ? "" : dnRegpenResics15 + "");
//					headerCellNonRegPenResICSub2.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub3.setCellValue(dnRegpenResics11 == 0 ? "" : dnRegpenResics11 + "");
//					headerCellNonRegPenResICSub3.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub4.setCellValue(dnRegpenResics7 == 0 ? "" : dnRegpenResics7 + "");
//					headerCellNonRegPenResICSub4.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub5.setCellValue(dnRegpenResics5 == 0 ? "" : dnRegpenResics5 + "");
//					headerCellNonRegPenResICSub5.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub6.setCellValue(dnRegpenResics2 == 0 ? "" : dnRegpenResics2 + "");
//					headerCellNonRegPenResICSub6.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub7.setCellValue(dnRegpenResics == 0 ? "" : dnRegpenResics + "");
//					headerCellNonRegPenResICSub7.setCellStyle(style31);
//
//					headerCellNonRegPenResICSub8.setCellValue(
//							dnRegpenResics15 + dnRegpenResics11 + dnRegpenResics7 + dnRegpenResics5 + dnRegpenResics2 + dnRegpenResics);
//					headerCellNonRegPenResICSub8.setCellStyle(style31);
//				}
//				
//				
//		//===========================================================================================================================
//
//				// Non Regulatory Pending Reamark ici CAMS - CHENNAI
//		   		
//		   		int dnrpricc15 = 0, dnrpricc11 = 0, dnrpricc7 = 0, dnrpricc5 = 0, drpricc2 = 0, drpricc = 0;
//		   		String nonregPenRemCMCh = "CAMS - CHENNAI";
//		   	
//		   		for (int indx = 0; indx < NonRegPenRemIcCACHCount.size(); indx++) {
//		   			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//		   			XSSFCell headerCellNonRegPenCMCh = rowHeaderpd.createCell(0);
//		   			XSSFCell headerCellNonRegPenCMCh1 = rowHeaderpd.createCell(1);
//		   			XSSFCell headerCellNonRegPenCMCh2 = rowHeaderpd.createCell(2);
//		   			XSSFCell headerCellNonRegPenCMCh3 = rowHeaderpd.createCell(3);
//		   			XSSFCell headerCellNonRegPenCMCh4 = rowHeaderpd.createCell(4);
//		   			XSSFCell headerCellNonRegPenCMCh5 = rowHeaderpd.createCell(5);
//		   			XSSFCell headerCellNonRegPenCMCh6 = rowHeaderpd.createCell(6);
//		   			XSSFCell headerCellNonRegPenCMCh7 = rowHeaderpd.createCell(7);
//
//		   			
//
////		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getCount());
////		   				 //System.out.println("Ageing value: " + RegPenRemPDMuCount.get(indx).getAgeing());
//
//		   			if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//		   				dnrpricc15 += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//		   				dnrpricc11 += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//		   				dnrpricc7 += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//		   				dnrpricc5 += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//		   				drpricc2 += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcCACHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//		   				drpricc += NonRegPenRemIcCACHCount.get(indx).getCount();
//		   			}
//		   			
//		   			
//		   			headerCellNonRegPenCMCh.setCellValue(nonregPenRemCMCh);
//		   			headerCellNonRegPenCMCh.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh1.setCellValue(dnrpricc15 == 0 ? "" : dnrpricc15 + "");
//		   			headerCellNonRegPenCMCh1.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh2.setCellValue(dnrpricc11 == 0 ? "" : dnrpricc11 + "");
//		   			headerCellNonRegPenCMCh2.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh3.setCellValue(dnrpricc7 == 0 ? "" : dnrpricc7 + "");
//		   			headerCellNonRegPenCMCh3.setCellStyle(style32);
//		   			
//		   			headerCellNonRegPenCMCh4.setCellValue(dnrpricc5 == 0 ? "" : dnrpricc5 + "");
//		   			headerCellNonRegPenCMCh4.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh5.setCellValue(drpricc2 == 0 ? "" : drpricc2 + "");
//		   			headerCellNonRegPenCMCh5.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh6.setCellValue(drpricc == 0 ? "" : drpricc + "");
//		   			headerCellNonRegPenCMCh6.setCellStyle(style32);
//
//		   			headerCellNonRegPenCMCh7.setCellValue(dnrpricc15 + dnrpricc11 + dnrpricc7 + dnrpricc5 + drpricc2 + drpricc);
//		   			headerCellNonRegPenCMCh7.setCellStyle(style32);
//		   		}
//
//		   		// Non Regulatory - Pending Remark's (CAMS - CHENNAI) Subtype
//
//		   		
//		   		int dNonRegpenIcCACHs15 = 0, dNonRegpenIcCACHs11 = 0, dNonRegpenIcCACHs7 = 0, dNonRegpenIcCACHs5 = 0, dNonRegpenIcCACHs2 = 0,
//		   				dNonRegpenIcCACHs = 0;
//		   		String NonRegPenReasoICamsCheSub = "";
//		   	
//		   		for (int indx = 0; indx < nonRegPenReasIcCAChList.size(); indx++) {
//
//		   			if (!NonRegPenReasoICamsCheSub.equalsIgnoreCase(nonRegPenReasIcCAChList.get(indx).getStandardRemark())) {
//		   				if ((NonRegPenReasoICamsCheSub != null && !NonRegPenReasoICamsCheSub.equals(""))) {
//
//		   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//		   					XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
//		   					XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
//		   					XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
//		   					XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
//		   					XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
//		   					XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
//		   					XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
//		   					XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);
//
//		   					headerCellRegPenICCACHSub1.setCellValue(NonRegPenReasoICamsCheSub);
//		   					headerCellRegPenICCACHSub1.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub2.setCellValue(dNonRegpenIcCACHs15 == 0 ? "" : dNonRegpenIcCACHs15 + "");
//		   					headerCellRegPenICCACHSub2.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub3.setCellValue(dNonRegpenIcCACHs11 == 0 ? "" : dNonRegpenIcCACHs11 + "");
//		   					headerCellRegPenICCACHSub3.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub4.setCellValue(dNonRegpenIcCACHs7 == 0 ? "" : dNonRegpenIcCACHs7 + "");
//		   					headerCellRegPenICCACHSub4.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub5.setCellValue(dNonRegpenIcCACHs5 == 0 ? "" : dNonRegpenIcCACHs5 + "");
//		   					headerCellRegPenICCACHSub5.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub6.setCellValue(dNonRegpenIcCACHs2 == 0 ? "" : dNonRegpenIcCACHs2 + "");
//		   					headerCellRegPenICCACHSub6.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub7.setCellValue(dNonRegpenIcCACHs == 0 ? "" : dNonRegpenIcCACHs + "");
//		   					headerCellRegPenICCACHSub7.setCellStyle(style31);
//
//		   					headerCellRegPenICCACHSub8.setCellValue(dNonRegpenIcCACHs15 + dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7
//		   							+ dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs);
//		   					headerCellRegPenICCACHSub8.setCellStyle(style31);
//		   				}
//
//		   				NonRegPenReasoICamsCheSub = nonRegPenReasIcCAChList.get(indx).getFinalRemark();
//
//		   				dNonRegpenIcCACHs15 = 0;
//		   				dNonRegpenIcCACHs11 = 0;
//		   				dNonRegpenIcCACHs7 = 0;
//		   				dNonRegpenIcCACHs5 = 0;
//		   				dNonRegpenIcCACHs2 = 0;
//		   				dNonRegpenIcCACHs = 0;
//
//		   			}
//
////		   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////		   							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//		   			if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//		   				dNonRegpenIcCACHs15 += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//		   				dNonRegpenIcCACHs11 += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//		   				dNonRegpenIcCACHs7 += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//		   				dNonRegpenIcCACHs5 += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//		   				dNonRegpenIcCACHs2 += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcCAChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//		   				dNonRegpenIcCACHs += nonRegPenReasIcCAChList.get(indx).getCount();
//		   			}
//		   		}
//
//		   		if (NonRegPenReasoICamsCheSub != null && !NonRegPenReasoICamsCheSub.equals("")) {
//
//		   			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//		   			XSSFCell headerCellRegPenICCACHSub1 = rowHeadernros.createCell(0);
//		   			XSSFCell headerCellRegPenICCACHSub2 = rowHeadernros.createCell(1);
//		   			XSSFCell headerCellRegPenICCACHSub3 = rowHeadernros.createCell(2);
//		   			XSSFCell headerCellRegPenICCACHSub4 = rowHeadernros.createCell(3);
//		   			XSSFCell headerCellRegPenICCACHSub5 = rowHeadernros.createCell(4);
//		   			XSSFCell headerCellRegPenICCACHSub6 = rowHeadernros.createCell(5);
//		   			XSSFCell headerCellRegPenICCACHSub7 = rowHeadernros.createCell(6);
//		   			XSSFCell headerCellRegPenICCACHSub8 = rowHeadernros.createCell(7);
//
//		   			headerCellRegPenICCACHSub1.setCellValue(NonRegPenReasoICamsCheSub);
//		   			headerCellRegPenICCACHSub1.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub2.setCellValue(dNonRegpenIcCACHs15 == 0 ? "" : dNonRegpenIcCACHs15 + "");
//		   			headerCellRegPenICCACHSub2.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub3.setCellValue(dNonRegpenIcCACHs11 == 0 ? "" : dNonRegpenIcCACHs11 + "");
//		   			headerCellRegPenICCACHSub3.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub4.setCellValue(dNonRegpenIcCACHs7 == 0 ? "" : dNonRegpenIcCACHs7 + "");
//		   			headerCellRegPenICCACHSub4.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub5.setCellValue(dNonRegpenIcCACHs5 == 0 ? "" : dNonRegpenIcCACHs5 + "");
//		   			headerCellRegPenICCACHSub5.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub6.setCellValue(dNonRegpenIcCACHs2 == 0 ? "" : dNonRegpenIcCACHs2 + "");
//		   			headerCellRegPenICCACHSub6.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub7.setCellValue(dNonRegpenIcCACHs == 0 ? "" : dNonRegpenIcCACHs + "");
//		   			headerCellRegPenICCACHSub7.setCellStyle(style31);
//
//		   			headerCellRegPenICCACHSub8.setCellValue(dNonRegpenIcCACHs15 + dNonRegpenIcCACHs11 + dNonRegpenIcCACHs7
//		   					+ dNonRegpenIcCACHs5 + dNonRegpenIcCACHs2 + dNonRegpenIcCACHs);
//		   			headerCellRegPenICCACHSub8.setCellStyle(style31);
//
//		   		}
//
//		   		
//
//    		
//    		
//    		
//    //===========================================================================================================================
//
//		   		++prorow;
//		   	   	
//		   		// Non Regulatory - Pending Remark's icici (PRODATA - CHENNAI)  Final remark 
//
//		   		int dnrprpc15 = 0, dnrprpc11 = 0, dnrprpc7 = 0, dnrprpc5 = 0, dnrprpc2 = 0, dnrprpc = 0;
//		   		String nonRegPenRemPDCh = "PRODATA-CHENNAI";
//		   		
//		   		for (int indx = 0; indx < NonRegPenRemIcPDCHCount.size(); indx++) {
//		   			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//		   			XSSFCell headerCellRegPenPDCh = rowHeaderpd.createCell(0);
//		   			XSSFCell headerCellRegPenPDCh1 = rowHeaderpd.createCell(1);
//		   			XSSFCell headerCellRegPenPDCh2 = rowHeaderpd.createCell(2);
//		   			XSSFCell headerCellRegPenPDCh3 = rowHeaderpd.createCell(3);
//		   			XSSFCell headerCellRegPenPDCh4 = rowHeaderpd.createCell(4);
//		   			XSSFCell headerCellRegPenPDCh5 = rowHeaderpd.createCell(5);
//		   			XSSFCell headerCellRegPenPDCh6 = rowHeaderpd.createCell(6);
//		   			XSSFCell headerCellRegPenPDCh7 = rowHeaderpd.createCell(7);
//
//		   			
//
////		   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getCount());
////		   					 //System.out.println("Ageing value: " + RegPenRemIcPDCHCount.get(indx).getAgeing());
//
//		   			if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//		   				dnrprpc15 += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//		   				dnrprpc11 += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { // do not print count
//		   				dnrprpc7 += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//		   				dnrprpc5 += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//		   				dnrprpc2 += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			} else if (NonRegPenRemIcPDCHCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//		   				dnrprpc += NonRegPenRemIcPDCHCount.get(indx).getCount();
//		   			}
//		   			
//		   			headerCellRegPenPDCh.setCellValue(nonRegPenRemPDCh);
//		   			headerCellRegPenPDCh.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh1.setCellValue(dnrprpc15 == 0 ? "" : dnrprpc15 + "");
//		   			headerCellRegPenPDCh1.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh2.setCellValue(dnrprpc11 == 0 ? "" : dnrprpc11 + "");
//		   			headerCellRegPenPDCh2.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh3.setCellValue(dnrprpc7 == 0 ? "" : dnrprpc7 + "");
//		   			headerCellRegPenPDCh3.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh4.setCellValue(dnrprpc5 == 0 ? "" : dnrprpc5 + "");
//		   			headerCellRegPenPDCh4.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh5.setCellValue(dnrprpc2 == 0 ? "" : dnrprpc2 + "");
//		   			headerCellRegPenPDCh5.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh6.setCellValue(dnrprpc == 0 ? "" : dnrprpc + "");
//		   			headerCellRegPenPDCh6.setCellStyle(style32);
//
//		   			headerCellRegPenPDCh7.setCellValue(dnrprpc15 + dnrprpc11 + dnrprpc7 + dnrprpc5 + dnrprpc2 + dnrprpc);
//		   			headerCellRegPenPDCh7.setCellStyle(style32);
//		   		}
//
//		   		//Non Regulatory - Pending Remark's icic (Prodata - CHENNAI) Subtype
//
//
//		   		int dNonRegpenIcPDCHs15 = 0, dNonRegpenIcPDCHs11 = 0, dNonRegpenIcPDCHs7 = 0, dNonRegpenIcPDCHs5 = 0, dNonRegpenIcPDCHs2 = 0,
//		   				dNonRegpenIcPDCHs = 0;
//		   		String remarkNonRegPenIproCheSub = "";
//		   	
//		   		for (int indx = 0; indx < nonRegPenReasIcPDChList.size(); indx++) {
//
//		   			if (!remarkNonRegPenIproCheSub.equalsIgnoreCase(nonRegPenReasIcPDChList.get(indx).getStandardRemark())) {
//		   				if ((remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals(""))) {
//
//		   					XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//		   					XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
//		   					XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
//		   					XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
//		   					XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
//		   					XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
//		   					XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
//		   					XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
//		   					XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);
//
//		   					headerCellNonRegPenICPDCHSub1.setCellValue(remarkNonRegPenIproCheSub);
//		   					headerCellNonRegPenICPDCHSub1.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub2.setCellValue(dNonRegpenIcPDCHs15 == 0 ? "" : dNonRegpenIcPDCHs15 + "");
//		   					headerCellNonRegPenICPDCHSub2.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub3.setCellValue(dNonRegpenIcPDCHs11 == 0 ? "" : dNonRegpenIcPDCHs11 + "");
//		   					headerCellNonRegPenICPDCHSub3.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub4.setCellValue(dNonRegpenIcPDCHs7 == 0 ? "" : dNonRegpenIcPDCHs7 + "");
//		   					headerCellNonRegPenICPDCHSub4.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub5.setCellValue(dNonRegpenIcPDCHs5 == 0 ? "" : dNonRegpenIcPDCHs5 + "");
//		   					headerCellNonRegPenICPDCHSub5.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub6.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs2 + "");
//		   					headerCellNonRegPenICPDCHSub6.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub7.setCellValue(dNonRegpenIcPDCHs == 0 ? "" : dNonRegpenIcPDCHs + "");
//		   					headerCellNonRegPenICPDCHSub7.setCellStyle(style31);
//
//		   					headerCellNonRegPenICPDCHSub8.setCellValue(dNonRegpenIcPDCHs15 + dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7
//		   							+ dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs);
//		   					headerCellNonRegPenICPDCHSub8.setCellStyle(style31);
//		   				}
//
//		   				remarkNonRegPenIproCheSub = nonRegPenReasIcPDChList.get(indx).getStandardRemark();
//
//		   				dNonRegpenIcPDCHs15 = 0;
//		   				dNonRegpenIcPDCHs11 = 0;
//		   				dNonRegpenIcPDCHs7 = 0;
//		   				dNonRegpenIcPDCHs5 = 0;
//		   				dNonRegpenIcPDCHs2 = 0;
//		   				dNonRegpenIcPDCHs = 0;
//
//		   			}
//
////		   								 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////		   								 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//		   			if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//		   				dNonRegpenIcPDCHs15 += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//		   				dNonRegpenIcPDCHs11 += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//		   				dNonRegpenIcPDCHs7 += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//		   				dNonRegpenIcPDCHs5 += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//		   				dNonRegpenIcPDCHs2 += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			} else if (nonRegPenReasIcPDChList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//		   				dNonRegpenIcPDCHs += nonRegPenReasIcPDChList.get(indx).getCount();
//		   			}
//		   		}
//
//		   		if (remarkNonRegPenIproCheSub != null && !remarkNonRegPenIproCheSub.equals("")) {
//
//		   			XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//		   			XSSFCell headerCellNonRegPenICPDCHSub1 = rowHeadernros.createCell(0);
//		   			XSSFCell headerCellNonRegPenICPDCHSub2 = rowHeadernros.createCell(1);
//		   			XSSFCell headerCellNonRegPenICPDCHSub3 = rowHeadernros.createCell(2);
//		   			XSSFCell headerCellNonRegPenICPDCHSub4 = rowHeadernros.createCell(3);
//		   			XSSFCell headerCellNonRegPenICPDCHSub5 = rowHeadernros.createCell(4);
//		   			XSSFCell headerCellNonRegPenICPDCHSub6 = rowHeadernros.createCell(5);
//		   			XSSFCell headerCellNonRegPenICPDCHSub7 = rowHeadernros.createCell(6);
//		   			XSSFCell headerCellNonRegPenICPDCHSub8 = rowHeadernros.createCell(7);
//
//
//		   			headerCellNonRegPenICPDCHSub1.setCellValue(remarkNonRegPenIproCheSub);
//		   			headerCellNonRegPenICPDCHSub1.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub2.setCellValue(dNonRegpenIcPDCHs15 == 0 ? "" : dNonRegpenIcPDCHs15 + "");
//		   			headerCellNonRegPenICPDCHSub2.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub3.setCellValue(dNonRegpenIcPDCHs11 == 0 ? "" : dNonRegpenIcPDCHs11 + "");
//		   			headerCellNonRegPenICPDCHSub3.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub4.setCellValue(dNonRegpenIcPDCHs7 == 0 ? "" : dNonRegpenIcPDCHs7 + "");
//		   			headerCellNonRegPenICPDCHSub4.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub5.setCellValue(dNonRegpenIcPDCHs5 == 0 ? "" : dNonRegpenIcPDCHs5 + "");
//		   			headerCellNonRegPenICPDCHSub5.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub6.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs2 + "");
//		   			headerCellNonRegPenICPDCHSub6.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub7.setCellValue(dNonRegpenIcPDCHs2 == 0 ? "" : dNonRegpenIcPDCHs + "");
//		   			headerCellNonRegPenICPDCHSub7.setCellStyle(style31);
//
//		   			headerCellNonRegPenICPDCHSub8.setCellValue(dNonRegpenIcPDCHs15 + dNonRegpenIcPDCHs11 + dNonRegpenIcPDCHs7
//		   					+ dNonRegpenIcPDCHs5 + dNonRegpenIcPDCHs2 + dNonRegpenIcPDCHs2);
//		   			headerCellNonRegPenICPDCHSub8.setCellStyle(style31);
//
//		   		}
//		   		
//		// ===========================================================================================================================
//
//		   		// Non Regulatory - Pending Reason Count (DGSL)
//
//					int dnrpricdl15 = 0, dnrpricdl11 = 0, dnrpricdl7 = 0, dnrpricdl5 = 0, dnrpricdl2 = 0, dnrpricdl = 0;
//					String nonregPenRemDGCl = "DGSL";
//				
//					
//					
//
//		   			if (nonRegPenRemIcDGCLCount.size() > 0) {
//		   				
//		   			++prorow;
//		   			
//					XSSFRow rowHeaderpd3 = sheet1.createRow(prorow);
//
//					for (int indx = 0; indx < nonRegPenRemIcDGCLCount.size(); indx++) {
//   						XSSFCell headerCellRegPenDGCL = rowHeaderpd3.createCell(0);
//   						XSSFCell headerCellRegPenDGCL1 = rowHeaderpd3.createCell(1);
//   						XSSFCell headerCellRegPenDGCL2 = rowHeaderpd3.createCell(2);
//   						XSSFCell headerCellRegPenDGCL3 = rowHeaderpd3.createCell(3);
//   						XSSFCell headerCellRegPenDGCL4 = rowHeaderpd3.createCell(4);
//   						XSSFCell headerCellRegPenDGCL5 = rowHeaderpd3.createCell(5);
//   						XSSFCell headerCellRegPenDGCL6 = rowHeaderpd3.createCell(6);
//   						XSSFCell headerCellRegPenDGCL7 = rowHeaderpd3.createCell(7);
//
//   						headerCellRegPenDGCL.setCellValue(nonregPenRemDGCl);
//   						headerCellRegPenDGCL.setCellStyle(style32);
//
//   						headerCellRegPenDGCL1.setCellValue(dnrpricdl15 == 0 ? "" : dnrpricdl15 + "");
//   						headerCellRegPenDGCL1.setCellStyle(style32);
//
//   						headerCellRegPenDGCL2.setCellValue(dnrpricdl11 == 0 ? "" : dnrpricdl11 + "");
//   						headerCellRegPenDGCL2.setCellStyle(style32);
//
//   						headerCellRegPenDGCL3.setCellValue(dnrpricdl7 == 0 ? "" : dnrpricdl7 + "");
//   						headerCellRegPenDGCL3.setCellStyle(style32);
//
//   						headerCellRegPenDGCL4.setCellValue(dnrpricdl5 == 0 ? "" : dnrpricdl5 + "");
//   						headerCellRegPenDGCL4.setCellStyle(style32);
//
//   						headerCellRegPenDGCL5.setCellValue(dnrpricdl2 == 0 ? "" : dnrpricdl2 + "");
//   						headerCellRegPenDGCL5.setCellStyle(style32);
//
//   						headerCellRegPenDGCL6.setCellValue(dnrpricdl == 0 ? "" : dnrpricdl + "");
//   						headerCellRegPenDGCL6.setCellStyle(style32);
//
//   						headerCellRegPenDGCL7.setCellValue(dnrpricdl15 + dnrpricdl11 + dnrpricdl7 + dnrpricdl5 + dnrpricdl2 + dnrpricdl);
//   						headerCellRegPenDGCL7.setCellStyle(style32);
//
////   								 //System.out.println("Ageing value: " + nonRegPenRemIcDGCLCount.get(indx).getCount());
////   								 //System.out.println("Ageing value: " + nonRegPenRemIcDGCLCount.get(indx).getAgeing());
//
//   						if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   							dnrpricdl15 += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   							dnrpricdl11 += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   							dnrpricdl7 += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   							dnrpricdl5 += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   							dnrpricdl2 += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						} else if (nonRegPenRemIcDGCLCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   							dnrpricdl += nonRegPenRemIcDGCLCount.get(indx).getCount();
//   						}
//   					}
//
//   					// Regulatory - Pending Remark's ICICC Channel(DGCL) Subtype
//
////   					++prorow;
//   					
//   					int dNRegpenIcDGCLs15 = 0, dNRegpenIcDGCLs11 = 0, dNRegpenIcDGCLs7 = 0, dNRegpenIcDGCLs5 = 0, dNRegpenIcDGCLs2 = 0,
//   							dNRegpenIcDGCLs = 0;
//   					String nonregPenResIcDGCL = "";
//   					
//   					for (int indx = 0; indx < nonRegPenReasoIcDGCLList.size(); indx++) {
//
//   						if (!nonregPenResIcDGCL.equalsIgnoreCase(nonRegPenReasoIcDGCLList.get(indx).getStandardRemark())) {
//   							if ((nonregPenResIcDGCL != null && !nonregPenResIcDGCL.equals(""))) {
//
//   								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   								XSSFCell headerCellNonRegPenDGCLSub1 = rowHeadernros.createCell(0);
//   								XSSFCell headerCellNonRegPenICDGCLSub2 = rowHeadernros.createCell(1);
//   								XSSFCell headerCellNonRegPenICDGCLSub3 = rowHeadernros.createCell(2);
//   								XSSFCell headerCellNonRegPenICDGCLSub4 = rowHeadernros.createCell(3);
//   								XSSFCell headerCellNonRegPenICDGCLSub5 = rowHeadernros.createCell(4);
//   								XSSFCell headerCellNonRegPenICDGCLSub6 = rowHeadernros.createCell(5);
//   								XSSFCell headerCellNonRegPenICDGCLSub7 = rowHeadernros.createCell(6);
//   								XSSFCell headerCellNonRegPenICDGCLSub8 = rowHeadernros.createCell(7);
//
//   								headerCellNonRegPenDGCLSub1.setCellValue(nonregPenResIcDGCL);
//   								headerCellNonRegPenDGCLSub1.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub2.setCellValue(dNRegpenIcDGCLs15 == 0 ? "" : dNRegpenIcDGCLs15 + "");
//   								headerCellNonRegPenICDGCLSub2.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub3.setCellValue(dNRegpenIcDGCLs11 == 0 ? "" : dNRegpenIcDGCLs11 + "");
//   								headerCellNonRegPenICDGCLSub3.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub4.setCellValue(dNRegpenIcDGCLs7 == 0 ? "" : dNRegpenIcDGCLs7 + "");
//   								headerCellNonRegPenICDGCLSub4.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub5.setCellValue(dNRegpenIcDGCLs5 == 0 ? "" : dNRegpenIcDGCLs5 + "");
//   								headerCellNonRegPenICDGCLSub5.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub6.setCellValue(dNRegpenIcDGCLs2 == 0 ? "" : dNRegpenIcDGCLs2 + "");
//   								headerCellNonRegPenICDGCLSub6.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub7.setCellValue(dNRegpenIcDGCLs == 0 ? "" : dNRegpenIcDGCLs + "");
//   								headerCellNonRegPenICDGCLSub7.setCellStyle(style31);
//
//   								headerCellNonRegPenICDGCLSub8.setCellValue(dNRegpenIcDGCLs15 + dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7
//   										+ dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs);
//   								headerCellNonRegPenICDGCLSub8.setCellStyle(style31);
//   							}
//
//   							nonregPenResIcDGCL = nonRegPenReasoIcDGCLList.get(indx).getStandardRemark();
//
//   							dNRegpenIcDGCLs15 = 0;
//   							dNRegpenIcDGCLs11 = 0;
//   							dNRegpenIcDGCLs7 = 0;
//   							dNRegpenIcDGCLs5 = 0;
//   							dNRegpenIcDGCLs2 = 0;
//   							dNRegpenIcDGCLs = 0;
//
//   						}
//
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   											 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   						if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   							dNRegpenIcDGCLs15 += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   							dNRegpenIcDGCLs11 += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   							dNRegpenIcDGCLs7 += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   							dNRegpenIcDGCLs5 += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   							dNRegpenIcDGCLs2 += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						} else if (nonRegPenReasoIcDGCLList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   							dNRegpenIcDGCLs += nonRegPenReasoIcDGCLList.get(indx).getCount();
//   						}
//   					}
//
//   					if (nonregPenResIcDGCL != null && !nonregPenResIcDGCL.equals("")) {
//
//
//							XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//							XSSFCell headerCellNonRegPenDGCLSub1 = rowHeadernros.createCell(0);
//							XSSFCell headerCellNonRegPenICDGCLSub2 = rowHeadernros.createCell(1);
//							XSSFCell headerCellNonRegPenICDGCLSub3 = rowHeadernros.createCell(2);
//							XSSFCell headerCellNonRegPenICDGCLSub4 = rowHeadernros.createCell(3);
//							XSSFCell headerCellNonRegPenICDGCLSub5 = rowHeadernros.createCell(4);
//							XSSFCell headerCellNonRegPenICDGCLSub6 = rowHeadernros.createCell(5);
//							XSSFCell headerCellNonRegPenICDGCLSub7 = rowHeadernros.createCell(6);
//							XSSFCell headerCellNonRegPenICDGCLSub8 = rowHeadernros.createCell(7);
//
//							headerCellNonRegPenDGCLSub1.setCellValue(nonregPenResIcDGCL);
//							headerCellNonRegPenDGCLSub1.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub2.setCellValue(dNRegpenIcDGCLs15 == 0 ? "" : dNRegpenIcDGCLs15 + "");
//							headerCellNonRegPenICDGCLSub2.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub3.setCellValue(dNRegpenIcDGCLs11 == 0 ? "" : dNRegpenIcDGCLs11 + "");
//							headerCellNonRegPenICDGCLSub3.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub4.setCellValue(dNRegpenIcDGCLs7 == 0 ? "" : dNRegpenIcDGCLs7 + "");
//							headerCellNonRegPenICDGCLSub4.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub5.setCellValue(dNRegpenIcDGCLs5 == 0 ? "" : dNRegpenIcDGCLs5 + "");
//							headerCellNonRegPenICDGCLSub5.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub6.setCellValue(dNRegpenIcDGCLs2 == 0 ? "" : dNRegpenIcDGCLs2 + "");
//							headerCellNonRegPenICDGCLSub6.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub7.setCellValue(dNRegpenIcDGCLs == 0 ? "" : dNRegpenIcDGCLs + "");
//							headerCellNonRegPenICDGCLSub7.setCellStyle(style31);
//
//							headerCellNonRegPenICDGCLSub8.setCellValue(dNRegpenIcDGCLs15 + dNRegpenIcDGCLs11 + dNRegpenIcDGCLs7
//									+ dNRegpenIcDGCLs5 + dNRegpenIcDGCLs2 + dNRegpenIcDGCLs);
//							headerCellNonRegPenICDGCLSub8.setCellStyle(style31);
//
//   					}
//
//		   				
//		   			}
//		   			
//// ===========================================================================================================================
//
//   					// Regulatory - Pending Reason ICICI Channel (Cams- MUMBAI)
//
//   					int drpricm15 = 0, drpricm11 = 0, drpricm7 = 0, drpricm5 = 0, drpricm2 = 0, drpricm = 0;
//   					String regPenRemicCMMu = "CAMS - MUMBAI";
//   					
//
//   		   			if (RegPenRemicCAMUCount.size() > 0) {
//   		   				
//   		   				
//   							++prorow;
//   	   						XSSFRow rowHeaderpd8 = sheet1.createRow(prorow);
//
//   				
//   					for (int indx = 0; indx < RegPenRemicCAMUCount.size(); indx++) {
//   						XSSFCell headerCellRegPenIcCMMu = rowHeaderpd8.createCell(0);
//   						XSSFCell headerCellRegPenIcCMMu1 = rowHeaderpd8.createCell(1);
//   						XSSFCell headerCellRegPenIcCMMu2 = rowHeaderpd8.createCell(2);
//   						XSSFCell headerCellRegPenIcCMMu3 = rowHeaderpd8.createCell(3);
//   						XSSFCell headerCellRegPenIcCMMu4 = rowHeaderpd8.createCell(4);
//   						XSSFCell headerCellRegPenIcCMMu5 = rowHeaderpd8.createCell(5);
//   						XSSFCell headerCellRegPenIcCMMu6 = rowHeaderpd8.createCell(6);
//   						XSSFCell headerCellRegPenIcCMMu7 = rowHeaderpd8.createCell(7);
//
//   						headerCellRegPenIcCMMu.setCellValue(regPenRemicCMMu);
//   						headerCellRegPenIcCMMu.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu1.setCellValue(drpricm15 == 0 ? "" : drpricm15 + "");
//   						headerCellRegPenIcCMMu1.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu2.setCellValue(drpricm11 == 0 ? "" : drpricm11 + "");
//   						headerCellRegPenIcCMMu2.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu3.setCellValue(drpricm7 == 0 ? "" : drpricm7 + "");
//   						headerCellRegPenIcCMMu3.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu4.setCellValue(drpricm5 == 0 ? "" : drpricm5 + "");
//   						headerCellRegPenIcCMMu4.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu5.setCellValue(drpricm2 == 0 ? "" : drpricm2 + "");
//   						headerCellRegPenIcCMMu5.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu6.setCellValue(drpricm == 0 ? "" : drpricm + "");
//   						headerCellRegPenIcCMMu6.setCellStyle(style32);
//
//   						headerCellRegPenIcCMMu7
//   								.setCellValue(drpricm15 + drpricm11 + drpricm7 + drpricm5 + drpricm2 + drpricm);
//   						headerCellRegPenIcCMMu7.setCellStyle(style32);
//
////   							 //System.out.println("Ageing value: " + RegPenRemicCAMUCount.get(indx).getCount());
////   							 //System.out.println("Ageing value: " + RegPenRemicCAMUCount.get(indx).getAgeing());
//
//   						if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   							drpricm15 += RegPenRemicCAMUCount.get(indx).getCount();
//   						} else if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   							drpricm11 += RegPenRemicCAMUCount.get(indx).getCount();
//   						} else if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) { 
//   							drpricm7 += RegPenRemicCAMUCount.get(indx).getCount();
//   						} else if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   							drpricm5 += RegPenRemicCAMUCount.get(indx).getCount();
//   						} else if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   							drpricm2 += RegPenRemicCAMUCount.get(indx).getCount();
//   						} else if (RegPenRemicCAMUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   							drpricm += RegPenRemicCAMUCount.get(indx).getCount();
//   						}
//   					}
//
//   					// Regulatory - Pending Remark's (CAMS - MUMBAI) Subtype
//
//   					int dNRegpenIcCAMUs15 = 0, dNRegpenIcCAMUs11 = 0, dNRegpenIcCAMUs7 = 0, dNRegpenIcCAMUs5 = 0,
//   							dNRegpenIcCAMUs2 = 0, dNRegpenIcCAMUs = 0;
//   					String nonRegPenResIcCAMUSub = "";
//   				
////   					++prorow;
//   					
//   					for (int indx = 0; indx < nonRegPenReasIcCAMUList.size(); indx++) {
//
//   						if (!nonRegPenResIcCAMUSub.equalsIgnoreCase(nonRegPenReasIcCAMUList.get(indx).getStandardRemark())) {
//   							if ((nonRegPenResIcCAMUSub != null && !nonRegPenResIcCAMUSub.equals(""))) {
//
//   								XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//   								XSSFCell headerCellNonRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
//   								XSSFCell headerCellNonRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
//   								XSSFCell headerCellNonRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
//   								XSSFCell headerCellNonRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
//   								XSSFCell headerCellNonRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
//   								XSSFCell headerCellNonRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
//   								XSSFCell headerCellNonRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
//   								XSSFCell headerCellNonRegPenIcCAMUSub8 = rowHeadernros.createCell(7);
//
//   								headerCellNonRegPenIcCAMUSub1.setCellValue(nonRegPenResIcCAMUSub);
//   								headerCellNonRegPenIcCAMUSub1.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub2.setCellValue(dNRegpenIcCAMUs15 == 0 ? "" : dNRegpenIcCAMUs15 + "");
//   								headerCellNonRegPenIcCAMUSub2.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub3.setCellValue(dNRegpenIcCAMUs11 == 0 ? "" : dNRegpenIcCAMUs11 + "");
//   								headerCellNonRegPenIcCAMUSub3.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub4.setCellValue(dNRegpenIcCAMUs7 == 0 ? "" : dNRegpenIcCAMUs7 + "");
//   								headerCellNonRegPenIcCAMUSub4.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub5.setCellValue(dNRegpenIcCAMUs5 == 0 ? "" : dNRegpenIcCAMUs5 + "");
//   								headerCellNonRegPenIcCAMUSub5.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub6.setCellValue(dNRegpenIcCAMUs2 == 0 ? "" : dNRegpenIcCAMUs2 + "");
//   								headerCellNonRegPenIcCAMUSub6.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub7.setCellValue(dNRegpenIcCAMUs == 0 ? "" : dNRegpenIcCAMUs + "");
//   								headerCellNonRegPenIcCAMUSub7.setCellStyle(style31);
//
//   								headerCellNonRegPenIcCAMUSub8.setCellValue(dNRegpenIcCAMUs15 + dNRegpenIcCAMUs11 + dNRegpenIcCAMUs7
//   										+ dNRegpenIcCAMUs5 + dNRegpenIcCAMUs2 + dNRegpenIcCAMUs);
//   								headerCellNonRegPenIcCAMUSub8.setCellStyle(style31);
//   							}
//
//   							nonRegPenResIcCAMUSub = nonRegPenReasIcCAMUList.get(indx).getStandardRemark();
//
//   							dNRegpenIcCAMUs15 = 0;
//   							dNRegpenIcCAMUs11 = 0;
//   							dNRegpenIcCAMUs7 = 0;
//   							dNRegpenIcCAMUs5 = 0;
//   							dNRegpenIcCAMUs2 = 0;
//   							dNRegpenIcCAMUs = 0;
//
//   						}
//
////   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   										 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   						if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   							dNRegpenIcCAMUs15 += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   							dNRegpenIcCAMUs11 += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   							dNRegpenIcCAMUs7 += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   							dNRegpenIcCAMUs5 += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   							dNRegpenIcCAMUs2 += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						} else if (nonRegPenReasIcCAMUList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   							dNRegpenIcCAMUs += nonRegPenReasIcCAMUList.get(indx).getCount();
//   						}
//   					}
//
//   					if (nonRegPenResIcCAMUSub != null && !nonRegPenResIcCAMUSub.equals("")) {
//
//   						XSSFRow rowHeadernros = sheet1.createRow(++prorow);
//							XSSFCell headerCellNonRegPenIcCAMUSub1 = rowHeadernros.createCell(0);
//							XSSFCell headerCellNonRegPenIcCAMUSub2 = rowHeadernros.createCell(1);
//							XSSFCell headerCellNonRegPenIcCAMUSub3 = rowHeadernros.createCell(2);
//							XSSFCell headerCellNonRegPenIcCAMUSub4 = rowHeadernros.createCell(3);
//							XSSFCell headerCellNonRegPenIcCAMUSub5 = rowHeadernros.createCell(4);
//							XSSFCell headerCellNonRegPenIcCAMUSub6 = rowHeadernros.createCell(5);
//							XSSFCell headerCellNonRegPenIcCAMUSub7 = rowHeadernros.createCell(6);
//							XSSFCell headerCellNonRegPenIcCAMUSub8 = rowHeadernros.createCell(7);
//
//							headerCellNonRegPenIcCAMUSub1.setCellValue(nonRegPenResIcCAMUSub);
//							headerCellNonRegPenIcCAMUSub1.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub2.setCellValue(dNRegpenIcCAMUs15 == 0 ? "" : dNRegpenIcCAMUs15 + "");
//							headerCellNonRegPenIcCAMUSub2.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub3.setCellValue(dNRegpenIcCAMUs11 == 0 ? "" : dNRegpenIcCAMUs11 + "");
//							headerCellNonRegPenIcCAMUSub3.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub4.setCellValue(dNRegpenIcCAMUs7 == 0 ? "" : dNRegpenIcCAMUs7 + "");
//							headerCellNonRegPenIcCAMUSub4.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub5.setCellValue(dNRegpenIcCAMUs5 == 0 ? "" : dNRegpenIcCAMUs5 + "");
//							headerCellNonRegPenIcCAMUSub5.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub6.setCellValue(dNRegpenIcCAMUs2 == 0 ? "" : dNRegpenIcCAMUs2 + "");
//							headerCellNonRegPenIcCAMUSub6.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub7.setCellValue(dNRegpenIcCAMUs == 0 ? "" : dNRegpenIcCAMUs + "");
//							headerCellNonRegPenIcCAMUSub7.setCellStyle(style31);
//
//							headerCellNonRegPenIcCAMUSub8.setCellValue(dNRegpenIcCAMUs15 + dNRegpenIcCAMUs11 + dNRegpenIcCAMUs7
//									+ dNRegpenIcCAMUs5 + dNRegpenIcCAMUs2 + dNRegpenIcCAMUs);
//							headerCellNonRegPenIcCAMUSub8.setCellStyle(style31);
//
//
//   					}
//   		   			}
//
//// ===========================================================================================================================
//
//   		    		// Non Regulatory - Pending Reason ICICI Channel (IPRU)
//
//   		    		int dnrpricip15 = 0, dnrpricip11 = 0, dnrpricip7 = 0, dnrpricip5 = 0, dnrpricip2 = 0, dnrpricip = 0;
//   		    		String NonregPenRemicip = "IPRU";
//   		    	
//   		    		for (int indx = 0; indx < NonRegPenRemIcIPRUCount.size(); indx++) {
//   		    			XSSFRow rowHeaderpd = sheet1.createRow(prorow);
//   		    			XSSFCell headerCellNonRegPenicip = rowHeaderpd.createCell(0);
//   		    			XSSFCell headerCellNonRegPenicip1 = rowHeaderpd.createCell(1);
//   		    			XSSFCell headerCellNonRegPenicip2 = rowHeaderpd.createCell(2);
//   		    			XSSFCell headerCellNonRegPenicip3 = rowHeaderpd.createCell(3);
//   		    			XSSFCell headerCellNonRegPenicip4 = rowHeaderpd.createCell(4);
//   		    			XSSFCell headerCellNonRegPenicip5 = rowHeaderpd.createCell(5);
//   		    			XSSFCell headerCellNonRegPenicip6 = rowHeaderpd.createCell(6);
//   		    			XSSFCell headerCellNonRegPenicip7 = rowHeaderpd.createCell(7);
//
//   		    		
//
////   		    				 //System.out.println("Ageing value: " + NonRegPenRemIcIPRUCount.get(indx).getCount());
////   		    				 //System.out.println("Ageing value: " + NonRegPenRemIcIPRUCount.get(indx).getAgeing());
//
//   		    			if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   		    				dnrpricip15 += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   		    				dnrpricip11 += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   		    				dnrpricip7 += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   		    				dnrpricip5 += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   		    				dnrpricip2 += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			} else if (NonRegPenRemIcIPRUCount.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   		    				dnrpricip += NonRegPenRemIcIPRUCount.get(indx).getCount();
//   		    			}
//   		    			
//   		    			headerCellNonRegPenicip.setCellValue(NonregPenRemicip);
//   		    			headerCellNonRegPenicip.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip1.setCellValue(dnrpricip15 == 0 ? "" : dnrpricip15 + "");
//   		    			headerCellNonRegPenicip1.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip2.setCellValue(dnrpricip11 == 0 ? "" : dnrpricip11 + "");
//   		    			headerCellNonRegPenicip2.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip3.setCellValue(dnrpricip7 == 0 ? "" : dnrpricip7 + "");
//   		    			headerCellNonRegPenicip3.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip4.setCellValue(dnrpricip5 == 0 ? "" : dnrpricip5 + "");
//   		    			headerCellNonRegPenicip4.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip5.setCellValue(dnrpricip2 == 0 ? "" : dnrpricip2 + "");
//   		    			headerCellNonRegPenicip5.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip6.setCellValue(dnrpricip == 0 ? "" : dnrpricip + "");
//   		    			headerCellNonRegPenicip6.setCellStyle(style32);
//
//   		    			headerCellNonRegPenicip7
//   		    					.setCellValue(dnrpricip15 + dnrpricip11 + dnrpricip7 + dnrpricip5 + dnrpricip2 + dnrpricip);
//   		    			headerCellNonRegPenicip7.setCellStyle(style32);
//   		    		}
//
//   		    		// Non Regulatory - Pending Reason Icici (IPRU) Subtype
//
//   		    		int dnonRegpenResicips15 = 0, dnonRegpenResicips11 = 0, dnonRegpenResicips7 = 0, dnonRegpenResicips5 = 0, dnonRegpenResicips2 = 0,
//   		    				dnonRegpenResicips = 0;
//   		    		String nonRegPenResicipSub = "";
//
//   		    		for (int indx = 0; indx < NonRegPenResIcipruList.size(); indx++) {
//
//   		    			if (!nonRegPenResicipSub.equalsIgnoreCase(NonRegPenResIcipruList.get(indx).getStandardRemark())) {
//   		    				if ((nonRegPenResicipSub != null && !nonRegPenResicipSub.equals(""))) {
//
//   		    					XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
//   		    					XSSFCell headerCellNonRegPenResicip = rowHeaderpd.createCell(0);
//   		    					XSSFCell headerCellNonRegPenResicip1 = rowHeaderpd.createCell(1);
//   		    					XSSFCell headerCellNonRegPenResicip2 = rowHeaderpd.createCell(2);
//   		    					XSSFCell headerCellNonRegPenResicip3 = rowHeaderpd.createCell(3);
//   		    					XSSFCell headerCellNonRegPenResicip4 = rowHeaderpd.createCell(4);
//   		    					XSSFCell headerCellNonRegPenResicip5 = rowHeaderpd.createCell(5);
//   		    					XSSFCell headerCellNonRegPenResicip6 = rowHeaderpd.createCell(6);
//   		    					XSSFCell headerCellNonRegPenResicip7 = rowHeaderpd.createCell(7);
//
//   		    					headerCellNonRegPenResicip.setCellValue(nonRegPenResicipSub);
//   		    					headerCellNonRegPenResicip.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip1.setCellValue(dnonRegpenResicips15 == 0 ? "" : dnonRegpenResicips15 + "");
//   		    					headerCellNonRegPenResicip1.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip2.setCellValue(dnonRegpenResicips11 == 0 ? "" : dnonRegpenResicips11 + "");
//   		    					headerCellNonRegPenResicip2.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip3.setCellValue(dnonRegpenResicips7 == 0 ? "" : dnonRegpenResicips7 + "");
//   		    					headerCellNonRegPenResicip3.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip4.setCellValue(dnonRegpenResicips5 == 0 ? "" : dnonRegpenResicips5 + "");
//   		    					headerCellNonRegPenResicip4.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip5.setCellValue(dnonRegpenResicips2 == 0 ? "" : dnonRegpenResicips2 + "");
//   		    					headerCellNonRegPenResicip5.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip6.setCellValue(dnonRegpenResicips == 0 ? "" : dnonRegpenResicips + "");
//   		    					headerCellNonRegPenResicip6.setCellStyle(style31);
//
//   		    					headerCellNonRegPenResicip7.setCellValue(dnonRegpenResicips15 + dnonRegpenResicips11 + dnonRegpenResicips7
//   		    							+ dnonRegpenResicips5 + dnonRegpenResicips2 + dnonRegpenResicips);
//   		    					headerCellNonRegPenResicip7.setCellStyle(style31);
//   		    				}
//
//   		    				nonRegPenResicipSub = NonRegPenResIcipruList.get(indx).getStandardRemark();
//
//   		    				dnonRegpenResicips15 = 0;
//   		    				dnonRegpenResicips11 = 0;
//   		    				dnonRegpenResicips7 = 0;
//   		    				dnonRegpenResicips5 = 0;
//   		    				dnonRegpenResicips2 = 0;
//   		    				dnonRegpenResicips = 0;
//
//   		    			}
//
////   		    							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getCount());
////   		    							 //System.out.println("Ageing value: " + RegPenRemIcCAChList.get(indx).getAgeing());
//
//   		    			if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("> 15 Days")) {
//   		    				dnonRegpenResicips15 += NonRegPenResIcipruList.get(indx).getCount();
//   		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("11-15 Days")) {
//   		    				dnonRegpenResicips11 += NonRegPenResIcipruList.get(indx).getCount();
//   		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("7-10 Days")) {
//   		    				dnonRegpenResicips7 += NonRegPenResIcipruList.get(indx).getCount();
//   		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("5-6 Days")) {
//   		    				dnonRegpenResicips5 += NonRegPenResIcipruList.get(indx).getCount();
//   		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("2-4 Days")) {
//   		    				dnonRegpenResicips2 += NonRegPenResIcipruList.get(indx).getCount();
//   		    			} else if (NonRegPenResIcipruList.get(indx).getAgeing().equalsIgnoreCase("0-1 Days")) {
//   		    				dnonRegpenResicips += NonRegPenResIcipruList.get(indx).getCount();
//   		    			}
//   		    		}
//
//   		    		if (nonRegPenResicipSub != null && !nonRegPenResicipSub.equals("")) {
//
//   		    			XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
//	    					XSSFCell headerCellNonRegPenResicip = rowHeaderpd.createCell(0);
//	    					XSSFCell headerCellNonRegPenResicip1 = rowHeaderpd.createCell(1);
//	    					XSSFCell headerCellNonRegPenResicip2 = rowHeaderpd.createCell(2);
//	    					XSSFCell headerCellNonRegPenResicip3 = rowHeaderpd.createCell(3);
//	    					XSSFCell headerCellNonRegPenResicip4 = rowHeaderpd.createCell(4);
//	    					XSSFCell headerCellNonRegPenResicip5 = rowHeaderpd.createCell(5);
//	    					XSSFCell headerCellNonRegPenResicip6 = rowHeaderpd.createCell(6);
//	    					XSSFCell headerCellNonRegPenResicip7 = rowHeaderpd.createCell(7);
//
//	    					headerCellNonRegPenResicip.setCellValue(nonRegPenResicipSub);
//	    					headerCellNonRegPenResicip.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip1.setCellValue(dnonRegpenResicips15 == 0 ? "" : dnonRegpenResicips15 + "");
//	    					headerCellNonRegPenResicip1.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip2.setCellValue(dnonRegpenResicips11 == 0 ? "" : dnonRegpenResicips11 + "");
//	    					headerCellNonRegPenResicip2.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip3.setCellValue(dnonRegpenResicips7 == 0 ? "" : dnonRegpenResicips7 + "");
//	    					headerCellNonRegPenResicip3.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip4.setCellValue(dnonRegpenResicips5 == 0 ? "" : dnonRegpenResicips5 + "");
//	    					headerCellNonRegPenResicip4.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip5.setCellValue(dnonRegpenResicips2 == 0 ? "" : dnonRegpenResicips2 + "");
//	    					headerCellNonRegPenResicip5.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip6.setCellValue(dnonRegpenResicips == 0 ? "" : dnonRegpenResicips + "");
//	    					headerCellNonRegPenResicip6.setCellStyle(style31);
//
//	    					headerCellNonRegPenResicip7.setCellValue(dnonRegpenResicips15 + dnonRegpenResicips11 + dnonRegpenResicips7
//	    							+ dnonRegpenResicips5 + dnonRegpenResicips2 + dnonRegpenResicips);
//	    					headerCellNonRegPenResicip7.setCellStyle(style31);
//   		    		}
	//// ==========================================================================================================================

	// ===========================================================================================================================

//    	  
//      }

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet1 = workbook.createSheet("Table");

		firstTable(workbook, sheet1);

		secondNonRegTable(workbook, sheet1);

		thirdRegSubyTypeTable(workbook, sheet1);

		fourthRegSubyTypeTable(workbook, sheet1);

		fifthhRegPenRemSubyTypeTable(workbook, sheet1);

		sixthNonRegPenRemTable(workbook, sheet1);

//		  sevRegPenReasonSubTable (workbook, sheet1) ;
//		  
//		  eigNonRegPenReasonSubTable (workbook, sheet1) ;

//		
//	        
//		    XSSFSheet sheet = workbook.createSheet("Sheet1");
//			XSSFRow rowHeader = sheet.createRow(0);
//			XSSFCell headerCell1 = rowHeader.createCell(0);
//			XSSFCell headerCell2 = rowHeader.createCell(1);
//			XSSFCell headerCell3 = rowHeader.createCell(2);
//			XSSFCell headerCell4 = rowHeader.createCell(3);
//			XSSFCell headerCell5 = rowHeader.createCell(4);
//			XSSFCell headerCell6 = rowHeader.createCell(5);
//			XSSFCell headerCell7 = rowHeader.createCell(6);
//			XSSFCell headerCell8 = rowHeader.createCell(7);
//			XSSFCell headerCell9 = rowHeader.createCell(8);
//			XSSFCell headerCell10 = rowHeader.createCell(9);
//			XSSFCell headerCell11 = rowHeader.createCell(10);
//			XSSFCell headerCell12 = rowHeader.createCell(11);
//			XSSFCell headerCell13 = rowHeader.createCell(12);
//			XSSFCell headerCell14 = rowHeader.createCell(13);
//			XSSFCell headerCell15 = rowHeader.createCell(14);
//			XSSFCell headerCell16 = rowHeader.createCell(15);
//			XSSFCell headerCell17 = rowHeader.createCell(16);
//			XSSFCell headerCell18 = rowHeader.createCell(17);
//			XSSFCell headerCell19 = rowHeader.createCell(18);
//			XSSFCell headerCell20 = rowHeader.createCell(19);
//			XSSFCell headerCell21 = rowHeader.createCell(20);
//			XSSFCell headerCell22 = rowHeader.createCell(21);
//			XSSFCell headerCell23 = rowHeader.createCell(22);
//			XSSFCell headerCell24 = rowHeader.createCell(23);
//			XSSFCell headerCell25 = rowHeader.createCell(24);
//			XSSFCell headerCell26 = rowHeader.createCell(25);
//			XSSFCell headerCell27 = rowHeader.createCell(26);
//			XSSFCell headerCell28 = rowHeader.createCell(27);
//			XSSFCell headerCell29 = rowHeader.createCell(28);
//			XSSFCell headerCell30 = rowHeader.createCell(29);
//			XSSFCell headerCell31 = rowHeader.createCell(30);
////			XSSFCell headerCell32 = rowHeader.createCell(31);
////			XSSFCell headerCell33 = rowHeader.createCell(32);
////			XSSFCell headerCell34 = rowHeader.createCell(33);
////			XSSFCell headerCell35 = rowHeader.createCell(34);
////			XSSFCell headerCell36 = rowHeader.createCell(35);
////			XSSFCell headerCell37 = rowHeader.createCell(36);
////			XSSFCell headerCell38 = rowHeader.createCell(37);
////			XSSFCell headerCell39 = rowHeader.createCell(38);
////			XSSFCell headerCell40 = rowHeader.createCell(39);
////			XSSFCell headerCell41 = rowHeader.createCell(40);
////			XSSFCell headerCell42 = rowHeader.createCell(41);
////			XSSFCell headerCell43 = rowHeader.createCell(42);
////			XSSFCell headerCell44 = rowHeader.createCell(43);
////			XSSFCell headerCell45 = rowHeader.createCell(44);
//
//			XSSFFont font = workbook.createFont();
//			font.setFontName("Calibri");
//			font.setFontHeightInPoints((short) 11);
//			font.setBold(true);
//
//			XSSFFont font1 = workbook.createFont();
//			font1.setFontName("Calibri");
//			font1.setColor(IndexedColors.WHITE.getIndex());
//			font1.setFontHeightInPoints((short) 11);
//			font1.setBold(true);
//
//			DataFormat fmt2 = workbook.createDataFormat();
//			CellStyle cellStyle = workbook.createCellStyle();
//			cellStyle.setDataFormat(fmt2.getFormat("@"));
//
//			XSSFCellStyle style = workbook.createCellStyle();
//			style.setFont(font1);
//			style.setDataFormat(fmt2.getFormat("@"));
//			style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//			style.setFillPattern(CellStyle.SOLID_FOREGROUND);
//			style.setBorderTop(BorderStyle.THIN);
//			style.setBorderBottom(BorderStyle.THIN);
//			style.setBorderRight(BorderStyle.THIN);
//			style.setBorderLeft(BorderStyle.THIN);
//
//			XSSFCellStyle style1 = workbook.createCellStyle();
//			style1.setFont(font);
//			style1.setDataFormat(fmt2.getFormat("@"));
//			style1.setBorderTop(BorderStyle.THIN);
//			style1.setBorderBottom(BorderStyle.THIN);
//			style1.setBorderRight(BorderStyle.THIN);
//			style1.setBorderLeft(BorderStyle.THIN);
//
//			headerCell1.setCellValue("RecvdDate");
//			headerCell1.setCellStyle(style);
//
//			headerCell2.setCellValue("CallType");
//			headerCell2.setCellStyle(style);
//
//			headerCell3.setCellValue("Subtype");
//			headerCell3.setCellStyle(style);
//
//			headerCell4.setCellValue("Owner wise Subtypes ");
//			headerCell4.setCellStyle(style);
//
//			headerCell5.setCellValue("Callcategory");
//			headerCell5.setCellStyle(style);
//
//			headerCell6.setCellValue("Regulatory TAT");
//			headerCell6.setCellStyle(style);
//
//			headerCell7.setCellValue("Callid");
//			headerCell7.setCellStyle(style);
//
//			headerCell8.setCellValue("Policyno");
//			headerCell8.setCellStyle(style);
//
////			headerCell9.setCellValue("LPPS AMT");
////			headerCell9.setCellStyle(style);
//	//
////			headerCell10.setCellValue("STANDARD");
////			headerCell10.setCellStyle(style);
//	//
////			headerCell11.setCellValue("FINAL");
////			headerCell11.setCellStyle(style);
////			
////			headerCell12.setCellValue("follow up remarks");
////			headerCell12.setCellStyle(style);
//
//			headerCell9.setCellValue("Owner");
//			headerCell9.setCellStyle(style);
//
//			headerCell10.setCellValue("Callsource");
//			headerCell10.setCellStyle(style);
//
//			headerCell11.setCellValue("Location1");
//			headerCell11.setCellStyle(style);
//
//			headerCell12.setCellValue("State");
//			headerCell12.setCellStyle(style);
//
//			headerCell13.setCellValue("Calldesc");
//			headerCell13.setCellStyle(style);
//
//			headerCell14.setCellValue("Custid");
//			headerCell14.setCellStyle(style);
//
//			headerCell15.setCellValue("Applicationno");
//			headerCell15.setCellStyle(style);
//
//			headerCell16.setCellValue("Callstatus");
//			headerCell16.setCellStyle(style);
//
////			headerCell21.setCellValue("Expected Closer Date");
////			headerCell21.setCellStyle(style);
//
//			headerCell17.setCellValue("Todays date");
//			headerCell17.setCellStyle(style);
//
////			headerCell23.setCellValue("Ageing");
////			headerCell23.setCellStyle(style);
//	//
////			headerCell24.setCellValue("TAT Status");
////			headerCell24.setCellStyle(style);
//
//			headerCell18.setCellValue("Recvdby");
//			headerCell18.setCellStyle(style);
//
//			headerCell19.setCellValue("Prodcode");
//			headerCell19.setCellStyle(style);
//
//			headerCell20.setCellValue("PD OWNERSHIP");
//			headerCell20.setCellStyle(style);
//
//			headerCell21.setCellValue("OWNERSHIP");
//			headerCell21.setCellStyle(style);
//
//			headerCell22.setCellValue("STANDARD REMARK");
//			headerCell22.setCellStyle(style);
//
//			headerCell23.setCellValue("Reason");
//			headerCell23.setCellStyle(style);
//
//			headerCell24.setCellValue("DateAssign");
//			headerCell24.setCellStyle(style);
//
//			headerCell25.setCellValue("CAMS REMARK");
//			headerCell25.setCellStyle(style);
//
//			headerCell26.setCellValue("Final REMARK");
//			headerCell26.setCellStyle(style);
//
//			headerCell27.setCellValue("Days");
//			headerCell27.setCellStyle(style);
//
//			headerCell28.setCellValue("AGEING1");
//			headerCell28.setCellStyle(style);
//
//			headerCell29.setCellValue("HOLD");
//			headerCell29.setCellStyle(style);
//
//			headerCell30.setCellValue("HOLD Reason");
//			headerCell30.setCellStyle(style);
//
////			headerCell38.setCellValue("ELC SPOOL");
////			headerCell38.setCellStyle(style);
//	//
////			headerCell39.setCellValue("CPD SPOOL");
////			headerCell39.setCellStyle(style);
//	//
////			headerCell40.setCellValue("ELE TOT STATUS");
////			headerCell40.setCellStyle(style);
//
////			headerCell41.setCellValue("BANK REJECTION");
////			headerCell41.setCellStyle(style);
//	//
////			headerCell42.setCellValue("UNAUTH PRN");
////			headerCell42.setCellStyle(style);
////			
////			
//	//
////			headerCell43.setCellValue("STOP PAYMENT STATUS");
////			headerCell43.setCellStyle(style);
////			
//			headerCell31.setCellValue("Channel Description 9");
//			headerCell31.setCellStyle(style);
//
//			List<FinopsPayoutMisModel> transactionList = finopsRepo.finopsMis();
//			for (int row = 1; row <= transactionList.size(); row++) {
//				XSSFRow empDataRow = sheet.createRow(row);
//
//				XSSFCell recvdDate = empDataRow.createCell(0);
//				XSSFCell callType = empDataRow.createCell(1);
//				XSSFCell subtype = empDataRow.createCell(2);
//				XSSFCell ownerWiseSubtypes = empDataRow.createCell(3);
//				XSSFCell callCategory = empDataRow.createCell(4);
//				XSSFCell regulatoryTAT = empDataRow.createCell(5);
//				XSSFCell callId = empDataRow.createCell(6);
//				XSSFCell policyNo = empDataRow.createCell(7);
////				    XSSFCell lppsAmt = empDataRow.createCell(8);
////				   XSSFCell prodataMIS = empDataRow.createCell(9);
////				    XSSFCell unclaimStatus = empDataRow.createCell(10);
////	                XSSFCell followUpRemarks = empDataRow.createCell(11);
//				XSSFCell owner = empDataRow.createCell(8);
//				XSSFCell callSource = empDataRow.createCell(9);
//				XSSFCell location1 = empDataRow.createCell(10);
//				XSSFCell state = empDataRow.createCell(11);
//				XSSFCell callDesc = empDataRow.createCell(12);
//				XSSFCell custId = empDataRow.createCell(13);
//				XSSFCell applicationNo = empDataRow.createCell(14);
//				XSSFCell callStatus = empDataRow.createCell(15);
////				    XSSFCell expectedCloserDate = empDataRow.createCell(20);
//				XSSFCell todaysDate = empDataRow.createCell(16);
////				    XSSFCell ageing = empDataRow.createCell(22);
////				    XSSFCell tatStatus = empDataRow.createCell(23);
//				XSSFCell recvdBy = empDataRow.createCell(17);
//				XSSFCell prodCode = empDataRow.createCell(18);
//				XSSFCell pdOwnership = empDataRow.createCell(19);
//				XSSFCell ownership = empDataRow.createCell(20);
//				XSSFCell standardRemark = empDataRow.createCell(21);
//				XSSFCell reason = empDataRow.createCell(22);
//				XSSFCell dateAssign = empDataRow.createCell(23);
//				XSSFCell camsRemark = empDataRow.createCell(24);
//				XSSFCell finalRemark = empDataRow.createCell(25);
//				XSSFCell days = empDataRow.createCell(26);
//				XSSFCell ageing1 = empDataRow.createCell(27);
//				XSSFCell hold = empDataRow.createCell(28);
//				XSSFCell holdReason = empDataRow.createCell(29);
////				    XSSFCell elcSpool = empDataRow.createCell(37);
////				    XSSFCell cpdSpool = empDataRow.createCell(38);
////				    XSSFCell eleTotStatus = empDataRow.createCell(39);
////				    XSSFCell bankRejection = empDataRow.createCell(40);
////				    XSSFCell unauthPrn = empDataRow.createCell(41);
////				    XSSFCell stopPaymentStatus = empDataRow.createCell(42);
//				XSSFCell channelDescription9 = empDataRow.createCell(30);
//
//				recvdDate.setCellValue(transactionList.get(row - 1).getRecvdDate() == null
//						|| transactionList.get(row - 1).getRecvdDate().equals("") ? "#NA"
//								: transactionList.get(row - 1).getRecvdDate());
//				callType.setCellValue(transactionList.get(row - 1).getCallType() == null
//						|| transactionList.get(row - 1).getCallType().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallType());
//				subtype.setCellValue(transactionList.get(row - 1).getSubtype() == null
//						|| transactionList.get(row - 1).getSubtype().equals("") ? "#NA"
//								: transactionList.get(row - 1).getSubtype());
//				ownerWiseSubtypes.setCellValue(transactionList.get(row - 1).getOwnerWiseSubtypes() == null
//						|| transactionList.get(row - 1).getOwnerWiseSubtypes().equals("") ? "#NA"
//								: transactionList.get(row - 1).getOwnerWiseSubtypes());
//				callCategory.setCellValue(transactionList.get(row - 1).getCallCategory() == null
//						|| transactionList.get(row - 1).getCallCategory().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallCategory());
//				regulatoryTAT.setCellValue(transactionList.get(row - 1).getRegulatoryTAT() == null
//						|| transactionList.get(row - 1).getRegulatoryTAT().equals("") ? "#NA"
//								: transactionList.get(row - 1).getRegulatoryTAT());
//				callId.setCellValue(transactionList.get(row - 1).getCallId() == null
//						|| transactionList.get(row - 1).getCallId().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallId());
//				policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo() == null
//						|| transactionList.get(row - 1).getPolicyNo().equals("") ? "#NA"
//								: transactionList.get(row - 1).getPolicyNo());
//
////			    lppsAmt.setCellValue(transactionList.get(row - 1).getLppsAmt() == null || transactionList.get(row - 1).getLppsAmt().equals("") ? "#NA" : transactionList.get(row - 1).getLppsAmt());
////			    prodataMIS.setCellValue(transactionList.get(row - 1).getProdataMIS() == null || transactionList.get(row - 1).getProdataMIS().equals("") ? "#NA" : transactionList.get(row - 1).getProdataMIS());
////			    unclaimStatus.setCellValue(transactionList.get(row - 1).getUnclaimStatus() == null || transactionList.get(row - 1).getUnclaimStatus().equals("") ? "NA" : transactionList.get(row - 1).getUnclaimStatus() );
////			    followUpRemarks.setCellValue(transactionList.get(row - 1).getFollowUpRemarks() == null || transactionList.get(row - 1).getFollowUpRemarks().equals("") ? "#NA" : transactionList.get(row - 1).getFollowUpRemarks());
//
//				owner.setCellValue(transactionList.get(row - 1).getOwner() == null
//						|| transactionList.get(row - 1).getOwner().equals("") ? "#NA"
//								: transactionList.get(row - 1).getOwner());
//				callSource.setCellValue(transactionList.get(row - 1).getCallSource() == null
//						|| transactionList.get(row - 1).getCallSource().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallSource());
//				location1.setCellValue(transactionList.get(row - 1).getLocation1() == null
//						|| transactionList.get(row - 1).getLocation1().equals("") ? "#NA"
//								: transactionList.get(row - 1).getLocation1());
//				state.setCellValue(transactionList.get(row - 1).getState() == null
//						|| transactionList.get(row - 1).getState().equals("") ? "#NA"
//								: transactionList.get(row - 1).getState());
//				callDesc.setCellValue(transactionList.get(row - 1).getCallDesc() == null
//						|| transactionList.get(row - 1).getCallDesc().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallDesc());
//				custId.setCellValue(transactionList.get(row - 1).getCustId() == null
//						|| transactionList.get(row - 1).getCustId().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCustId());
//				applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo() == null
//						|| transactionList.get(row - 1).getApplicationNo().equals("") ? "#NA"
//								: transactionList.get(row - 1).getApplicationNo());
//				callStatus.setCellValue(transactionList.get(row - 1).getCallStatus() == null
//						|| transactionList.get(row - 1).getCallStatus().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCallStatus());
//
////			    expectedCloserDate.setCellValue(transactionList.get(row - 1).getExpectedCloserDate() == null || transactionList.get(row - 1).getExpectedCloserDate().equals("") ? "#NA" : transactionList.get(row - 1).getExpectedCloserDate());
//
//				todaysDate.setCellValue(transactionList.get(row - 1).getTodaysDate() == null
//						|| transactionList.get(row - 1).getTodaysDate().equals("") ? "#NA"
//								: transactionList.get(row - 1).getTodaysDate());
//
////			    ageing.setCellValue(transactionList.get(row - 1).getAgeing() == null || transactionList.get(row - 1).getAgeing().equals("")? "#NA" : transactionList.get(row - 1).getAgeing());
////			    tatStatus.setCellValue(transactionList.get(row - 1).getTatStatus() == null || transactionList.get(row - 1).getTatStatus().equals("")? "#NA" : transactionList.get(row - 1).getTatStatus());
//
//				recvdBy.setCellValue(transactionList.get(row - 1).getRecvdBy() == null
//						|| transactionList.get(row - 1).getRecvdBy().equals("") ? "#NA"
//								: transactionList.get(row - 1).getRecvdBy());
//				prodCode.setCellValue(transactionList.get(row - 1).getProdCode() == null
//						|| transactionList.get(row - 1).getProdCode().equals("") ? "#NA"
//								: transactionList.get(row - 1).getProdCode());
//				pdOwnership.setCellValue(transactionList.get(row - 1).getPdOwnership() == null
//						|| transactionList.get(row - 1).getPdOwnership().equals("") ? "#NA"
//								: transactionList.get(row - 1).getPdOwnership());
//				ownership.setCellValue(transactionList.get(row - 1).getOwnership() == null
//						|| transactionList.get(row - 1).getOwnership().equals("") ? "#NA"
//								: transactionList.get(row - 1).getOwnership());
//				standardRemark.setCellValue(transactionList.get(row - 1).getStandardRemark() == null
//						|| transactionList.get(row - 1).getStandardRemark().equals("") ? "#NA"
//								: transactionList.get(row - 1).getStandardRemark());
//				reason.setCellValue(transactionList.get(row - 1).getReason() == null
//						|| transactionList.get(row - 1).getReason().equals("") ? "#NA"
//								: transactionList.get(row - 1).getReason());
//				dateAssign.setCellValue(transactionList.get(row - 1).getDateAssign() == null
//						|| transactionList.get(row - 1).getDateAssign().equals("") ? "#NA"
//								: transactionList.get(row - 1).getDateAssign());
//				camsRemark.setCellValue(transactionList.get(row - 1).getCamsRemark() == null
//						|| transactionList.get(row - 1).getCamsRemark().equals("") ? "#NA"
//								: transactionList.get(row - 1).getCamsRemark());
//				finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark() == null
//						|| transactionList.get(row - 1).getFinalRemark().equals("") ? "NA"
//								: transactionList.get(row - 1).getFinalRemark());
//				days.setCellValue(
//						transactionList.get(row - 1).getDays() == null || transactionList.get(row - 1).getDays().equals("")
//								? "NA"
//								: transactionList.get(row - 1).getDays());
//				ageing1.setCellValue(transactionList.get(row - 1).getAgeing1() == null
//						|| transactionList.get(row - 1).getAgeing1().equals("") ? "NA"
//								: transactionList.get(row - 1).getAgeing1());
//				hold.setCellValue(
//						transactionList.get(row - 1).getHold() == null || transactionList.get(row - 1).getHold().equals("")
//								? "NA"
//								: transactionList.get(row - 1).getHold());
//				holdReason.setCellValue(transactionList.get(row - 1).getHoldReason() == null
//						|| transactionList.get(row - 1).getHoldReason().equals("") ? "NA"
//								: transactionList.get(row - 1).getHoldReason());
//
////			    elcSpool.setCellValue(transactionList.get(row - 1).getElcSpool() == null || transactionList.get(row - 1).getElcSpool().equals("") ? "NA" : transactionList.get(row - 1).getElcSpool());
////			    cpdSpool.setCellValue(transactionList.get(row - 1).getCpdSpool() == null || transactionList.get(row - 1).getCpdSpool().equals("") ? "NA" : transactionList.get(row - 1).getCpdSpool());
////			    eleTotStatus.setCellValue(transactionList.get(row - 1).getEleTotStatus() == null || transactionList.get(row - 1).getEleTotStatus().equals("") ? "NA" : transactionList.get(row - 1).getEleTotStatus() );
////			    bankRejection.setCellValue(transactionList.get(row - 1).getBankRejection() ==null || transactionList.get(row - 1).getBankRejection().equals("") ? "NA" : transactionList.get(row - 1).getBankRejection());
////			    unauthPrn.setCellValue(transactionList.get(row - 1).getUnauthPrn() == null || transactionList.get(row - 1).getUnauthPrn().equals("") ? "NA" : transactionList.get(row - 1).getUnauthPrn() );
////			    stopPaymentStatus.setCellValue(transactionList.get(row - 1).getStopPaymentStatus() ==null || transactionList.get(row - 1).getStopPaymentStatus().equals("") ? "NA" : transactionList.get(row - 1).getStopPaymentStatus());
//
//				channelDescription9.setCellValue(transactionList.get(row - 1).getChannelDescription9() == null
//						|| transactionList.get(row - 1).getChannelDescription9().equals("") ? "NA"
//								: transactionList.get(row - 1).getChannelDescription9());
//
//				recvdDate.setCellStyle(style1);
//				callType.setCellStyle(style1);
//				subtype.setCellStyle(style1);
//				ownerWiseSubtypes.setCellStyle(style1);
//				callCategory.setCellStyle(style1);
//				regulatoryTAT.setCellStyle(style1);
//				callId.setCellStyle(style1);
//				policyNo.setCellStyle(style1);
////			    lppsAmt.setCellStyle(style1);
////			    prodataMIS.setCellStyle(style1);
////			    unclaimStatus.setCellStyle(style1);
////	           followUpRemarks.setCellStyle(style1);
//
//				owner.setCellStyle(style1);
//				callSource.setCellStyle(style1);
//				location1.setCellStyle(style1);
//				state.setCellStyle(style1);
//				callDesc.setCellStyle(style1);
//				custId.setCellStyle(style1);
//				applicationNo.setCellStyle(style1);
//				callStatus.setCellStyle(style1);
////			    expectedCloserDate.setCellStyle(style1);
//				todaysDate.setCellStyle(style1);
//
////			    ageing.setCellStyle(style1);
////			    tatStatus.setCellStyle(style1);
//
//				recvdBy.setCellStyle(style1);
//				prodCode.setCellStyle(style1);
//				pdOwnership.setCellStyle(style1);
//				ownership.setCellStyle(style1);
//				standardRemark.setCellStyle(style1);
//				reason.setCellStyle(style1);
//				dateAssign.setCellStyle(style1);
//				camsRemark.setCellStyle(style1);
//				finalRemark.setCellStyle(style1);
//				days.setCellStyle(style1);
//				ageing1.setCellStyle(style1);
//				hold.setCellStyle(style1);
//				holdReason.setCellStyle(style1);
//
////			    elcSpool.setCellStyle(style1);
////			    cpdSpool.setCellStyle(style1);
////			    eleTotStatus.setCellStyle(style1);
////			    bankRejection.setCellStyle(style1);
////			    unauthPrn.setCellStyle(style1);
////			    stopPaymentStatus.setCellStyle(style1);
//
//				channelDescription9.setCellStyle(style1);
//
//			}
//
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsMisPivot" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsMisPivot" + today + ".xlsx";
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
