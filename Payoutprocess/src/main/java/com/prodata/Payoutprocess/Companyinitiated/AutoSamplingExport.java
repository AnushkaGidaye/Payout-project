package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.prodata.Payoutprocess.Service.AutoExportProcessor;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.AutoSamplingModel;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;
import com.prodata.Payoutprocess.repo.impl.AutoSamplingRepoImpl;

@Service
public class AutoSamplingExport implements AutoExportProcessor {

	@Autowired
	AutoSamplingRepo autoSamplingRepo;

	@Autowired
	AutoSamplingRepoImpl autoSamplingRepoImpl;

	@Autowired
	JdbcTemplate jdbcTemplate;

	int prorow = 0;

	
	private void finalSummary(XSSFWorkbook workbook, XSSFSheet sheet2) {


		prorow = 0;

		XSSFRow rowHeader01 = sheet2.createRow(++prorow);
		XSSFCell headerCell1 = rowHeader01.createCell(0);
		XSSFCell headerCell2 = rowHeader01.createCell(1);
		XSSFCell headerCell3 = rowHeader01.createCell(2);
		XSSFCell headerCell4 = rowHeader01.createCell(3);
		XSSFCell headerCell5 = rowHeader01.createCell(4);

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
		// sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
//		style32.setFillForegroundColor(IndexedColors.BLACK.getIndex());
//        style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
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

		headerCell1.setCellValue("Sr No.");
		headerCell1.setCellStyle(style30);

		headerCell2.setCellValue("Final Remarks");
		headerCell2.setCellStyle(style30);

		headerCell3.setCellValue("Total");
		headerCell3.setCellStyle(style30);

		headerCell4.setCellValue("Actionable");
		headerCell4.setCellStyle(style30);

		headerCell5.setCellValue("Actionable Team");
		headerCell5.setCellStyle(style30);

		String coipaymnetcount = jdbcTemplate.queryForObject(
				"select COUNT(*) as count from  tbl_AutoSamplingBase where (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and  Final_Remaks='COMPANY INTIATED PAYMENT'",
				String.class);

		XSSFRow rowHeaderpdc = sheet2.createRow(++prorow);
		XSSFCell headerCellPdMu1 = rowHeaderpdc.createCell(0);
		XSSFCell headerCellPdMu2 = rowHeaderpdc.createCell(1);
		XSSFCell headerCellPdMu3 = rowHeaderpdc.createCell(2);
		XSSFCell headerCellPdMu4 = rowHeaderpdc.createCell(3);
		XSSFCell headerCellPdMu5 = rowHeaderpdc.createCell(4);

		headerCellPdMu1.setCellValue("1");
		headerCellPdMu1.setCellStyle(style32);

		headerCellPdMu2.setCellValue("COMPANY INTIATED PAYMENT");
		headerCellPdMu2.setCellStyle(style32);

		headerCellPdMu3.setCellValue(coipaymnetcount);
		headerCellPdMu3.setCellStyle(style32);

		headerCellPdMu4.setCellValue("");
		headerCellPdMu4.setCellStyle(style32);

		headerCellPdMu5.setCellValue("");
		headerCellPdMu5.setCellStyle(style32);

//			COMPANY INTIATED PAYMENT list 

		int coiCount = 0;
		String remarkFinal = "";
		String actionable = "";

		List<AutoSamplingModel> coiPayList = autoSamplingRepoImpl.coiPayList();
		List<AutoSamplingModel> coiLi = new ArrayList<>();

		for (int indx = 0; indx < coiPayList.size(); indx++) {

			AutoSamplingModel current = coiPayList.get(indx);
			if (current == null)
				continue;

			if (!remarkFinal.equalsIgnoreCase(current.getPayType()) && !remarkFinal.equals("")) {
				// Add previous group''
				  
				AutoSamplingModel model = new AutoSamplingModel();
				model.setFinalRemaks("COMPANY INITIATED PAYMENT");
				model.setPayType(remarkFinal);
				model.setCount(coiCount);
				model.setActionable(actionable);
				coiLi.add(model);
				
				// Reset counter
				coiCount = 0;
			}

			// Update counters
			remarkFinal = current.getPayType();
			actionable = current.getActionable();
			coiCount += current.getCount();
		}

		// Add last group
		if (!remarkFinal.equals("")) {
			AutoSamplingModel model = new AutoSamplingModel();
			model.setFinalRemaks("COMPANY INITIATED PAYMENT");
			model.setPayType(remarkFinal);
			model.setCount(coiCount);
			model.setActionable(actionable);
			coiLi.add(model);
		}

		for (AutoSamplingModel model : coiLi) {
			XSSFRow rowHeaderpv = sheet2.createRow(++prorow);

			XSSFCell headerCell0 = rowHeaderpv.createCell(0);
			XSSFCell headerCell10 = rowHeaderpv.createCell(1);
			XSSFCell headerCell11 = rowHeaderpv.createCell(2);
			XSSFCell headerCell12 = rowHeaderpv.createCell(3);
			XSSFCell headerCell13 = rowHeaderpv.createCell(4);

			headerCell0.setCellValue("");
			headerCell0.setCellStyle(style31);

			headerCell10.setCellValue(model.getPayType()); // e.g., IA, GCB
			headerCell10.setCellStyle(style31);

			headerCell11.setCellValue(model.getCount());
			headerCell11.setCellStyle(styleRighAlign);

			headerCell12.setCellValue(model.getActionable());
			headerCell12.setCellStyle(style31);

			headerCell13.setCellValue("COI-Navneet");
			headerCell13.setCellStyle(style31);
		}

		int nonCoiCount = 0;
		String actionableTeam = "";

		int srNo=2;

		List<AutoSamplingModel> nonCoiPayList = autoSamplingRepoImpl.finalSummaryPayList();
		List<AutoSamplingModel> nonCoiLi = new ArrayList<>();

		for (int indx = 0; indx < nonCoiPayList.size(); indx++) {
			AutoSamplingModel current = nonCoiPayList.get(indx);
			if (current == null)
				continue;

			if ((!remarkFinal.equalsIgnoreCase(current.getFinalRemaks())
					|| !actionable.equalsIgnoreCase(current.getActionable())) && !remarkFinal.equals("")) {

				   if (nonCoiCount > 0) { 
				AutoSamplingModel model = new AutoSamplingModel();
				model.setFinalRemaks(remarkFinal);
				model.setActionable(actionable);
				model.setCount(nonCoiCount);
				model.setActionableTeam(actionableTeam);
				nonCoiLi.add(model);
				   }
				// Reset counter
				nonCoiCount = 0;
			}

			// Update tracking values
			remarkFinal = current.getFinalRemaks();
			actionable = current.getActionable();
			actionableTeam=current.getActionableTeam();
			nonCoiCount += current.getCount();
		}

// Add last group
		if (!remarkFinal.equals("")  && nonCoiCount > 0) {
			AutoSamplingModel model = new AutoSamplingModel();
			model.setFinalRemaks(remarkFinal);
			model.setActionable(actionable);
			model.setActionableTeam(actionableTeam);
            model.setCount(nonCoiCount);
			nonCoiLi.add(model);
		}

		for (AutoSamplingModel model : nonCoiLi) {
			XSSFRow rowHeaderpv = sheet2.createRow(++prorow);

			XSSFCell headerCell0 = rowHeaderpv.createCell(0);
			XSSFCell headerCell20 = rowHeaderpv.createCell(1);
			XSSFCell headerCell21 = rowHeaderpv.createCell(2);
			XSSFCell headerCell22 = rowHeaderpv.createCell(3);
			XSSFCell headerCell23 = rowHeaderpv.createCell(4);


			headerCell0.setCellValue(srNo++);
			headerCell0.setCellStyle(style31);

			
			headerCell20.setCellValue(model.getFinalRemaks());
			headerCell20.setCellStyle(style31);

			headerCell21.setCellValue(model.getCount());
			headerCell21.setCellStyle(styleRighAlign);

			headerCell22.setCellValue(model.getActionable());
			headerCell22.setCellStyle(style31);
			
			headerCell23.setCellValue(model.getActionableTeam());
			headerCell23.setCellStyle(style31);
		}
		
		
		String grandTotal=  jdbcTemplate.queryForObject("SELECT  count (*) FROM [payout].[dbo].[tbl_AutoSamplingBase] where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and \r\n"
				+ "Reasons!='IBank Cases'",
				String.class);

		XSSFRow rowHeader03 = sheet2.createRow(++prorow);
		XSSFCell headerCell110 = rowHeader03.createCell(0);
        XSSFCell headerCell111 = rowHeader03.createCell(1);
		XSSFCell headerCell112 = rowHeader03.createCell(2);
		XSSFCell headerCell113 = rowHeader03.createCell(3);
		XSSFCell headerCell114 = rowHeader03.createCell(4);



		
		headerCell110.setCellValue("");
		headerCell110.setCellStyle(style31);
		
		headerCell111.setCellValue("Grand Total");
		headerCell111.setCellStyle(style30);
		
		headerCell112.setCellValue(grandTotal);
		headerCell112.setCellStyle(style30);
		

		headerCell113.setCellValue("");
		headerCell113.setCellStyle(style31);

		headerCell114.setCellValue("");
		headerCell114.setCellStyle(style31);
		
//================================================================================================================================	

	}
	
	private void firstBodMis(XSSFWorkbook workbook, XSSFSheet sheet1) {


		prorow = 0;

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell1 = rowHeader01.createCell(0);
		XSSFCell headerCell2 = rowHeader01.createCell(1);
		XSSFCell headerCell3 = rowHeader01.createCell(2);
		XSSFCell headerCell4 = rowHeader01.createCell(3);
		XSSFCell headerCell5 = rowHeader01.createCell(4);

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
		// sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));

		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
//		style32.setFillForegroundColor(IndexedColors.BLACK.getIndex());
//        style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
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

		headerCell1.setCellValue("Sr No.");
		headerCell1.setCellStyle(style30);

		headerCell2.setCellValue("Final Remarks");
		headerCell2.setCellStyle(style30);

		headerCell3.setCellValue("Total");
		headerCell3.setCellStyle(style30);

		headerCell4.setCellValue("Actionable");
		headerCell4.setCellStyle(style30);

		headerCell5.setCellValue("Actionable Team");
		headerCell5.setCellStyle(style30);

		String coipaymnetcount = jdbcTemplate.queryForObject(
				"select COUNT(*) as count from  tbl_AutoSamplingBase where (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and  Final_Remaks='COMPANY INTIATED PAYMENT'",
				String.class);

		XSSFRow rowHeaderpdc = sheet1.createRow(++prorow);
		XSSFCell headerCellPdMu1 = rowHeaderpdc.createCell(0);
		XSSFCell headerCellPdMu2 = rowHeaderpdc.createCell(1);
		XSSFCell headerCellPdMu3 = rowHeaderpdc.createCell(2);
		XSSFCell headerCellPdMu4 = rowHeaderpdc.createCell(3);
		XSSFCell headerCellPdMu5 = rowHeaderpdc.createCell(4);

		headerCellPdMu1.setCellValue("1");
		headerCellPdMu1.setCellStyle(style32);

		headerCellPdMu2.setCellValue("COMPANY INTIATED PAYMENT");
		headerCellPdMu2.setCellStyle(style32);

		headerCellPdMu3.setCellValue(coipaymnetcount);
		headerCellPdMu3.setCellStyle(style32);

		headerCellPdMu4.setCellValue("");
		headerCellPdMu4.setCellStyle(style32);

		headerCellPdMu5.setCellValue("");
		headerCellPdMu5.setCellStyle(style32);

//			COMPANY INTIATED PAYMENT list 

		int coiCount = 0;
		String remarkFinal = "";
		String actionable = "";

		List<AutoSamplingModel> coiPayList = autoSamplingRepoImpl.coiPayList();
		List<AutoSamplingModel> coiLi = new ArrayList<>();

		for (int indx = 0; indx < coiPayList.size(); indx++) {

			AutoSamplingModel current = coiPayList.get(indx);
			if (current == null)
				continue;

			if (!remarkFinal.equalsIgnoreCase(current.getPayType()) && !remarkFinal.equals("")) {
				// Add previous group''
				  
				AutoSamplingModel model = new AutoSamplingModel();
				model.setFinalRemaks("COMPANY INITIATED PAYMENT");
				model.setPayType(remarkFinal);
				model.setCount(coiCount);
				model.setActionable(actionable);
				coiLi.add(model);
				
				// Reset counter
				coiCount = 0;
			}

			// Update counters
			remarkFinal = current.getPayType();
			actionable = current.getActionable();
			coiCount += current.getCount();
		}

		// Add last group
		if (!remarkFinal.equals("")) {
			AutoSamplingModel model = new AutoSamplingModel();
			model.setFinalRemaks("COMPANY INITIATED PAYMENT");
			model.setPayType(remarkFinal);
			model.setCount(coiCount);
			model.setActionable(actionable);
			coiLi.add(model);
		}

		for (AutoSamplingModel model : coiLi) {
			XSSFRow rowHeaderpv = sheet1.createRow(++prorow);

			XSSFCell headerCell0 = rowHeaderpv.createCell(0);
			XSSFCell headerCell10 = rowHeaderpv.createCell(1);
			XSSFCell headerCell11 = rowHeaderpv.createCell(2);
			XSSFCell headerCell12 = rowHeaderpv.createCell(3);
			XSSFCell headerCell13 = rowHeaderpv.createCell(4);

			headerCell0.setCellValue("");
			headerCell0.setCellStyle(style31);

			headerCell10.setCellValue(model.getPayType()); // e.g., IA, GCB
			headerCell10.setCellStyle(style31);

			headerCell11.setCellValue(model.getCount());
			headerCell11.setCellStyle(styleRighAlign);

			headerCell12.setCellValue(model.getActionable());
			headerCell12.setCellStyle(style31);

			headerCell13.setCellValue("COI-Navneet");
			headerCell13.setCellStyle(style31);
		}

		int nonCoiCount = 0;
		String actionableTeam = "";

		int srNo=2;

		List<AutoSamplingModel> nonCoiPayList = autoSamplingRepoImpl.nonCoiPayList();
		List<AutoSamplingModel> nonCoiLi = new ArrayList<>();

		for (int indx = 0; indx < nonCoiPayList.size(); indx++) {
			AutoSamplingModel current = nonCoiPayList.get(indx);
			if (current == null)
				continue;

			if ((!remarkFinal.equalsIgnoreCase(current.getFinalRemaks())
					|| !actionable.equalsIgnoreCase(current.getActionable())) && !remarkFinal.equals("")) {

				   if (nonCoiCount > 0) { 
				AutoSamplingModel model = new AutoSamplingModel();
				model.setFinalRemaks(remarkFinal);
				model.setActionable(actionable);
				model.setCount(nonCoiCount);
				model.setActionableTeam(actionableTeam);
				nonCoiLi.add(model);
				   }
				// Reset counter
				nonCoiCount = 0;
			}

			// Update tracking values
			remarkFinal = current.getFinalRemaks();
			actionable = current.getActionable();
			actionableTeam=current.getActionableTeam();
			nonCoiCount += current.getCount();
		}

// Add last group
		if (!remarkFinal.equals("")  && nonCoiCount > 0) {
			AutoSamplingModel model = new AutoSamplingModel();
			model.setFinalRemaks(remarkFinal);
			model.setActionable(actionable);
			model.setActionableTeam(actionableTeam);
            model.setCount(nonCoiCount);
			nonCoiLi.add(model);
		}

		for (AutoSamplingModel model : nonCoiLi) {
			XSSFRow rowHeaderpv = sheet1.createRow(++prorow);

			XSSFCell headerCell0 = rowHeaderpv.createCell(0);
			XSSFCell headerCell20 = rowHeaderpv.createCell(1);
			XSSFCell headerCell21 = rowHeaderpv.createCell(2);
			XSSFCell headerCell22 = rowHeaderpv.createCell(3);
			XSSFCell headerCell23 = rowHeaderpv.createCell(4);


			headerCell0.setCellValue(srNo++);
			headerCell0.setCellStyle(style31);

			
			headerCell20.setCellValue(model.getFinalRemaks());
			headerCell20.setCellStyle(style31);

			headerCell21.setCellValue(model.getCount());
			headerCell21.setCellStyle(styleRighAlign);

			headerCell22.setCellValue(model.getActionable());
			headerCell22.setCellStyle(style31);
			
			headerCell23.setCellValue(model.getActionableTeam());
			headerCell23.setCellStyle(style31);
		}
		
		
		String grandTotal=  jdbcTemplate.queryForObject("SELECT  count (*) FROM [payout].[dbo].[tbl_AutoSamplingBase] where  (VENDOR_NAME in ('PRO DATA','PRODATA','') or VENDOR_NAME is null) and \r\n"
				+ "Final_Remaks not in ('CLAIM CASES','EX_CAMS','LOAN CASES_CAMS','PARTNER CLAIM CASES','PRN START WITH GA','PAYMENT PROCESSED - IPRU') and Reasons!='IBank Cases'",
				String.class);

		XSSFRow rowHeader03 = sheet1.createRow(++prorow);
		XSSFCell headerCell110 = rowHeader03.createCell(0);
        XSSFCell headerCell111 = rowHeader03.createCell(1);
		XSSFCell headerCell112 = rowHeader03.createCell(2);
		XSSFCell headerCell113 = rowHeader03.createCell(3);
		XSSFCell headerCell114 = rowHeader03.createCell(4);



		
		headerCell110.setCellValue("");
		headerCell110.setCellStyle(style31);
		
		headerCell111.setCellValue("Grand Total");
		headerCell111.setCellStyle(style30);
		
		headerCell112.setCellValue(grandTotal);
		headerCell112.setCellStyle(style30);
		

		headerCell113.setCellValue("");
		headerCell113.setCellStyle(style31);

		headerCell114.setCellValue("");
		headerCell114.setCellStyle(style31);
		
//================================================================================================================================	

	}

	@Override
	public ResponseEntity<InputStreamResource> fileexport(HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet2 = workbook.createSheet("Final Summary");

		
		XSSFSheet sheet1 = workbook.createSheet("Summary");
		


		firstBodMis(workbook, sheet1);
		
		finalSummary( workbook,  sheet2);

		XSSFSheet sheet = workbook.createSheet("Prodata");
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

		headerCell1.setCellValue("PRN_NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("POLICY_NO");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Ac.No");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("SAMPLING_STATUS");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("AUTO_SAMPLING_REMARKS");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("LIFE_ASIA_NAME");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("BANK_BENE_NAME");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("BENEFICIARY_NAME");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CORDYS_MATCHED_PERCETAGE");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("LIFE_ASIA_BENEFICIARY_PERCENTAGE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("LIFE_ASIA_BENE_PERCENTAGE");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("NAME_MATCHED");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("DATE_OF_BIRTH");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("VENDOR_NAME");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("BANK_PAYMENT_STATUS");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("VENDOR_REMARKS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("IPRU_MANAGER_REMARKS");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("DISCREPANCY_REMARKS");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("VERIFICATION_NAME");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("BANK_DOCUMENTS_VERIFIED");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("LEVEL_OF_MISMATCH");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("OTHER_DOCUMENTS");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("CALL_ID");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("FINAL_DECISION");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("PAYMENT_AMOUNT");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("PRODUCT_CODE");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Pay Type");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Reasons");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Final Remarks");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Actionable");
		headerCell30.setCellStyle(style);

		List<AutoSamplingModel> transactionList = autoSamplingRepo.autoSamplingMis();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell acNo = empDataRow.createCell(2);
			XSSFCell samplingStatus = empDataRow.createCell(3);
			XSSFCell autoSamplingRemarks = empDataRow.createCell(4);
			XSSFCell lifeAsiaName = empDataRow.createCell(5);
			XSSFCell bankBeneName = empDataRow.createCell(6);
			XSSFCell beneficiaryName = empDataRow.createCell(7);
			XSSFCell cordysMatchedPercetage = empDataRow.createCell(8);
			XSSFCell lifeAsiaBeneficiaryPercentage = empDataRow.createCell(9);
			XSSFCell lifeAsiaBenePercentage = empDataRow.createCell(10);
			XSSFCell nameMatched = empDataRow.createCell(11);
			XSSFCell dateOfBirth = empDataRow.createCell(12);
			XSSFCell vendorName = empDataRow.createCell(13);
			XSSFCell bankPaymentStatus = empDataRow.createCell(14);
			XSSFCell vendorRemarks = empDataRow.createCell(15);
			XSSFCell ipruManagerRemarks = empDataRow.createCell(16);
			XSSFCell discrepancyRemarks = empDataRow.createCell(17);
			XSSFCell verificationName = empDataRow.createCell(18);
			XSSFCell bankDocumentsVerified = empDataRow.createCell(19);
			XSSFCell levelOfMismatch = empDataRow.createCell(20);
			XSSFCell otherDocuments = empDataRow.createCell(21);
			XSSFCell callId = empDataRow.createCell(22);
			XSSFCell finalDecision = empDataRow.createCell(23);
			XSSFCell paymentAmount = empDataRow.createCell(24);
			XSSFCell productCode = empDataRow.createCell(25);
			XSSFCell payType = empDataRow.createCell(26);
			XSSFCell reasons = empDataRow.createCell(27);
			XSSFCell finalRemaks = empDataRow.createCell(28);
			XSSFCell actionable = empDataRow.createCell(29);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			acNo.setCellValue(transactionList.get(row - 1).getAcNo());
			samplingStatus.setCellValue(transactionList.get(row - 1).getSamplingStatus());
			autoSamplingRemarks.setCellValue(transactionList.get(row - 1).getAutoSamplingRemarks());
			lifeAsiaName.setCellValue(transactionList.get(row - 1).getLifeAsiaName());
			bankBeneName.setCellValue(transactionList.get(row - 1).getBankBeneName());
			beneficiaryName.setCellValue(transactionList.get(row - 1).getBeneficiaryName());
			cordysMatchedPercetage.setCellValue(transactionList.get(row - 1).getCordysMatchedPercetage());
			lifeAsiaBeneficiaryPercentage.setCellValue(transactionList.get(row - 1).getLifeAsiaBeneficiaryPercentage());
			lifeAsiaBenePercentage.setCellValue(transactionList.get(row - 1).getLifeAsiaBenePercentage());
			nameMatched.setCellValue(transactionList.get(row - 1).getNameMatched());
			dateOfBirth.setCellValue(transactionList.get(row - 1).getDateOfBirth());
			vendorName.setCellValue(transactionList.get(row - 1).getVendorName());
			bankPaymentStatus.setCellValue(transactionList.get(row - 1).getBankPaymentStatus());
			vendorRemarks.setCellValue(transactionList.get(row - 1).getVendorRemarks());
			ipruManagerRemarks.setCellValue(transactionList.get(row - 1).getIpruManagerRemarks());
			discrepancyRemarks.setCellValue(transactionList.get(row - 1).getDiscrepancyRemarks());
			verificationName.setCellValue(transactionList.get(row - 1).getVerificationName());
			bankDocumentsVerified.setCellValue(transactionList.get(row - 1).getBankDocumentsVerified());
			levelOfMismatch.setCellValue(transactionList.get(row - 1).getLevelOfMismatch());
			otherDocuments.setCellValue(transactionList.get(row - 1).getOtherDocuments());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			finalDecision.setCellValue(transactionList.get(row - 1).getFinalDecision());
			paymentAmount.setCellValue(transactionList.get(row - 1).getPaymentAmount());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
			reasons.setCellValue(transactionList.get(row - 1).getReasons());
			finalRemaks.setCellValue(transactionList.get(row - 1).getFinalRemaks());
			actionable.setCellValue(transactionList.get(row - 1).getActionable());

			prnNo.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			acNo.setCellStyle(style1);
			samplingStatus.setCellStyle(style1);
			autoSamplingRemarks.setCellStyle(style1);
			lifeAsiaName.setCellStyle(style1);
			bankBeneName.setCellStyle(style1);
			beneficiaryName.setCellStyle(style1);
			cordysMatchedPercetage.setCellStyle(style1);
			lifeAsiaBeneficiaryPercentage.setCellStyle(style1);
			lifeAsiaBenePercentage.setCellStyle(style1);
			nameMatched.setCellStyle(style1);
			dateOfBirth.setCellStyle(style1);
			vendorName.setCellStyle(style1);
			bankPaymentStatus.setCellStyle(style1);
			vendorRemarks.setCellStyle(style1);
			ipruManagerRemarks.setCellStyle(style1);
			discrepancyRemarks.setCellStyle(style1);
			verificationName.setCellStyle(style1);
			bankDocumentsVerified.setCellStyle(style1);
			levelOfMismatch.setCellStyle(style1);
			otherDocuments.setCellStyle(style1);
			callId.setCellStyle(style1);
			finalDecision.setCellStyle(style1);
			paymentAmount.setCellStyle(style1);
			productCode.setCellStyle(style1);
			payType.setCellStyle(style1);
			reasons.setCellStyle(style1);
			finalRemaks.setCellStyle(style1);
			actionable.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/Auto Sampling Automation/Output/AutoSamplingMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/Auto Sampling Automation/Output/AutoSamplingMis" + today
					+ ".xlsx";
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
