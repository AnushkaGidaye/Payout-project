package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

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
import com.prodata.Payoutprocess.model.PbModel;
import com.prodata.Payoutprocess.model.PbPivotModel;
import com.prodata.Payoutprocess.repo.PolicyBajarRepo;
import com.prodata.Payoutprocess.repo.impl.PolicyBajarRepoImpl;

@Service
public class PBMisExportController implements ExportProcessor{
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Autowired
	PolicyBajarRepo policyBajarRepo;
	
	@Autowired
	PolicyBajarRepoImpl policyBajarRepoImpl;
	
	DecimalFormat formatter=new DecimalFormat("#,###");
	
	int prorow=0;
	
	private void disbursalStatus(XSSFWorkbook workbook, XSSFSheet sheet1) {
		
//		int prorow=0;
		
		List<PbModel> DisCallSorceList=policyBajarRepoImpl.MisDisStatus();
		
		
	
		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell03 = rowHeader02.createCell(1);
		XSSFCell headerCell04 = rowHeader02.createCell(2);
		XSSFCell headerCell05 = rowHeader02.createCell(3);
		XSSFCell headerCell06 = rowHeader02.createCell(4);
		XSSFCell headerCell07 = rowHeader02.createCell(5);
		XSSFCell headerCell08 = rowHeader02.createCell(6);


		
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
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("A2:G2"));

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("A4:A6"));
		
		
		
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

		

		headerCell01.setCellValue("PB MIS as per Call log Date");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Disbursal Status");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Call source");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("T + 0");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("T + 1");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("T + 2");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("> 2 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);
		
//		headerCell09.setCellValue("Disbursed");
//		headerCell09.setCellStyle(style31);

	
		
		int disSta0=0,disSta1=0,disSta2=0,disSta2M=0;
		String disbursalStatus="";
		String Status="Disbursed";
	
		
		List<PbPivotModel> disStatusList=new ArrayList<>();
		
		
		for(int index=0;index < DisCallSorceList.size();index++) {
			
			if(!disbursalStatus.equalsIgnoreCase(DisCallSorceList.get(index).getCallSource())){
				if((disbursalStatus==null) || (!disbursalStatus.equals(""))) {
			
					PbPivotModel pbModel=new PbPivotModel(disbursalStatus,
					          String.valueOf(disSta0), 
		        			String.valueOf(disSta1), 
		        			String.valueOf(disSta2), 
		        			String.valueOf(disSta2M), 
		        			String.valueOf(disSta0+disSta1+disSta2+disSta2M));
				disStatusList.add(pbModel);
			}
			
			disbursalStatus=DisCallSorceList.get(index).getCallSource();
			disSta0 = 0;
			disSta1 = 0;
			disSta2 = 0;
			disSta2M = 0;
		}
		
		if(DisCallSorceList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disSta0 += DisCallSorceList.get(index).getCount();
		}else if(DisCallSorceList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disSta1 += DisCallSorceList.get(index).getCount();
		}else if(DisCallSorceList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disSta2 +=DisCallSorceList.get(index).getCount();
		}else if(DisCallSorceList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disSta2M +=DisCallSorceList.get(index).getCount();
		}
		
		}
		
		
		PbPivotModel pbModel=new PbPivotModel(disbursalStatus,
		          String.valueOf(disSta0), 
  			String.valueOf(disSta1), 
  			String.valueOf(disSta2), 
  			String.valueOf(disSta2M), 
  			String.valueOf(disSta0+disSta1+disSta2+disSta2M));
	disStatusList.add(pbModel);
	
		Collections.sort(disStatusList,new Comparator<PbPivotModel>() {

			@Override
			public int compare(PbPivotModel a1, PbPivotModel a2) {
				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
			}
		
		});
		
		for(PbPivotModel model: disStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
  			XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(6);
  	
  			
  			
  			headerCellnris.setCellValue(Status);
  			headerCellnris.setCellStyle(style31);

  			headerCellnris0.setCellValue(model.getCallsource());
  			headerCellnris0.setCellStyle(style31);


  		
  		

  			headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int T0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Disbursed' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int T1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Disbursed' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int T2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Disbursed' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int T2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Disbursed' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);

		int GT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Disbursed'", Integer.class);

		XSSFRow grandTotalRow = sheet1.createRow(prorow);
		XSSFCell grandTotalCell = grandTotalRow.createCell(0);
		XSSFCell grandTotalCell1 = grandTotalRow.createCell(1);
		XSSFCell grandTotalCell2 = grandTotalRow.createCell(2);
		XSSFCell grandTotalCell3 = grandTotalRow.createCell(3);
		XSSFCell grandTotalCell4 = grandTotalRow.createCell(4);
		XSSFCell grandTotalCell5 = grandTotalRow.createCell(5);
		XSSFCell grandTotalCell6 = grandTotalRow.createCell(6);

		grandTotalCell.setCellValue("Grand Total");
		grandTotalCell.setCellStyle(style30);

		grandTotalCell1.setCellValue("");
		grandTotalCell1.setCellStyle(style30);

		grandTotalCell2.setCellValue(formatter.format(T0));
		grandTotalCell2.setCellStyle(styleRighAligngt);

		grandTotalCell3.setCellValue(formatter.format(T1));
		grandTotalCell3.setCellStyle(styleRighAligngt);

		grandTotalCell4.setCellValue(formatter.format(T2));
		grandTotalCell4.setCellStyle(styleRighAligngt);

		grandTotalCell5.setCellValue(formatter.format(T2M));
		grandTotalCell5.setCellStyle(styleRighAligngt);

		grandTotalCell6.setCellValue(formatter.format(GT));
		grandTotalCell6.setCellStyle(styleRighAligngt);

		


		
	}
	
	
	
	private void holdDisbursal(XSSFWorkbook workbook,XSSFSheet sheet1) {
		
		++prorow;
		
		
		List<PbModel> holdDisList=policyBajarRepoImpl.MisHoldDisbursalStatus();
		
		List<PbModel> holdDisPolOnHoldList=policyBajarRepoImpl.MisPolicyOnHoldStatus();

	
		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell03 = rowHeader02.createCell(1);
		XSSFCell headerCell04 = rowHeader02.createCell(2);
		XSSFCell headerCell05 = rowHeader02.createCell(3);
		XSSFCell headerCell06 = rowHeader02.createCell(4);
		XSSFCell headerCell07 = rowHeader02.createCell(5);
		XSSFCell headerCell08 = rowHeader02.createCell(6);

//		XSSFRow rowHeader03 = sheet1.createRow(prorow=3);
//		XSSFCell headerCell09 = rowHeader03.createCell(0);
//
//		XSSFRow rowHeader04 = sheet1.createRow(3);
//		XSSFCell headerCell11 = rowHeader04.createCell(1);
//		XSSFCell headerCell12 = rowHeader04.createCell(2);
//		XSSFCell headerCell13 = rowHeader04.createCell(3);
//		XSSFCell headerCell14 = rowHeader04.createCell(4);
//		XSSFCell headerCell15 = rowHeader04.createCell(5);
//		XSSFCell headerCell16 = rowHeader04.createCell(6);
//		XSSFCell headerCell17 = rowHeader04.createCell(7);
//		
//		
//		XSSFRow rowHeader05 = sheet1.createRow(4);
//		XSSFCell headerCell18 = rowHeader05.createCell(1);
//		XSSFCell headerCell19 = rowHeader05.createCell(2);
//		XSSFCell headerCell20 = rowHeader05.createCell(3);
//		XSSFCell headerCell21 = rowHeader05.createCell(4);
//		XSSFCell headerCell22 = rowHeader05.createCell(5);
//		XSSFCell headerCell23 = rowHeader05.createCell(6);
//		XSSFCell headerCell24 = rowHeader05.createCell(7);
//
//		
//		XSSFRow rowHeader06 = sheet1.createRow(5);
//		XSSFCell headerCell11 = rowHeader04.createCell(1);
//		XSSFCell headerCell12 = rowHeader04.createCell(2);
//		XSSFCell headerCell13 = rowHeader04.createCell(3);
//		XSSFCell headerCell14 = rowHeader04.createCell(4);
//		XSSFCell headerCell15 = rowHeader04.createCell(5);
//		XSSFCell headerCell16 = rowHeader04.createCell(6);
//		XSSFCell headerCell17 = rowHeader04.createCell(7);
//
		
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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A9:G9"));
		
		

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

		

		headerCell01.setCellValue("Hold / Disbursal Status ");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Hold Released & Disbursed");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Call source");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("T + 0");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("T + 1");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("T + 2");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("> 2 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);
		

	
		
		int disSta0=0,disSta1=0,disSta2=0,disSta2M=0;
		String disbursalStatus="";
		String Status="Hold Released & Disbursed";
	
		
		List<PbPivotModel> disholdStatusList=new ArrayList<>();
		
		
		for(int index=0;index < holdDisList.size();index++) {
			
			if(!disbursalStatus.equalsIgnoreCase(holdDisList.get(index).getCallSource())){
				if((disbursalStatus==null) || (!disbursalStatus.equals(""))) {
			
					PbPivotModel pbModel=new PbPivotModel(disbursalStatus,
					          String.valueOf(disSta0), 
		        			String.valueOf(disSta1), 
		        			String.valueOf(disSta2), 
		        			String.valueOf(disSta2M), 
		        			String.valueOf(disSta0+disSta1+disSta2+disSta2M));
					disholdStatusList.add(pbModel);
			}
			
			disbursalStatus=holdDisList.get(index).getCallSource();
			disSta0 = 0;
			disSta1 = 0;
			disSta2 = 0;
			disSta2M = 0;
		}
		
		if(holdDisList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disSta0 += holdDisList.get(index).getCount();
		}else if(holdDisList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disSta1 += holdDisList.get(index).getCount();
		}else if(holdDisList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disSta2 +=holdDisList.get(index).getCount();
		}else if(holdDisList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disSta2M +=holdDisList.get(index).getCount();
		}
		
		}
		
		
		PbPivotModel pbModel=new PbPivotModel(disbursalStatus,
		          String.valueOf(disSta0), 
  			String.valueOf(disSta1), 
  			String.valueOf(disSta2), 
  			String.valueOf(disSta2M), 
  			String.valueOf(disSta0+disSta1+disSta2+disSta2M));
		disholdStatusList.add(pbModel);
	
		Collections.sort(disholdStatusList,new Comparator<PbPivotModel>() {

			@Override
			public int compare(PbPivotModel a1, PbPivotModel a2) {
				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
			}
		
		});
		
		for(PbPivotModel model: disholdStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
  			XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(6);
  	
  			
  			
  			headerCellnris.setCellValue(Status);
  			headerCellnris.setCellStyle(style31);

  			headerCellnris0.setCellValue(model.getCallsource());
  			headerCellnris0.setCellStyle(style31);


  		
  		

  			headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int TH0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Hold Released & Disbursed' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int TH1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Hold Released & Disbursed' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int TH2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Hold Released & Disbursed' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int TH2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Hold Released & Disbursed' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);

		int HGT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Hold Released & Disbursed'", Integer.class);

		XSSFRow grandTotalRow = sheet1.createRow(prorow);
		XSSFCell grandTotalCell = grandTotalRow.createCell(0);
		XSSFCell grandTotalCell1 = grandTotalRow.createCell(1);
		XSSFCell grandTotalCell2 = grandTotalRow.createCell(2);
		XSSFCell grandTotalCell3 = grandTotalRow.createCell(3);
		XSSFCell grandTotalCell4 = grandTotalRow.createCell(4);
		XSSFCell grandTotalCell5 = grandTotalRow.createCell(5);
		XSSFCell grandTotalCell6 = grandTotalRow.createCell(6);

		grandTotalCell.setCellValue(" (A) Total");
		grandTotalCell.setCellStyle(style33);

		grandTotalCell1.setCellValue("");
		grandTotalCell1.setCellStyle(style33);

		grandTotalCell2.setCellValue(formatter.format(TH0));
		grandTotalCell2.setCellStyle(style32);

		grandTotalCell3.setCellValue(formatter.format(TH1));
		grandTotalCell3.setCellStyle(style32);

		grandTotalCell4.setCellValue(formatter.format(TH2));
		grandTotalCell4.setCellStyle(style32);

		grandTotalCell5.setCellValue(formatter.format(TH2M));
		grandTotalCell5.setCellStyle(style32);

		grandTotalCell6.setCellValue(formatter.format(HGT));
		grandTotalCell6.setCellStyle(style32);

	//=====================Policy On Hold ==============================================================================================
		
		int disPolSta0=0,disPolSta1=0,disPolSta2=0,disPolSta2M=0;
		String disStatus="";
		String DisPolHoldStatus="Policy On Hold";
	
		
		List<PbPivotModel> disHoldStatusList=new ArrayList<>();
		
		
		for(int index=0;index < holdDisPolOnHoldList.size();index++) {
			
			if(!disStatus.equalsIgnoreCase(holdDisPolOnHoldList.get(index).getCallSource())){
				if((disStatus==null) || (!disStatus.equals(""))) {
			
					PbPivotModel pbModelph=new PbPivotModel(disStatus,
					          String.valueOf(disPolSta0), 
		        			String.valueOf(disPolSta1), 
		        			String.valueOf(disPolSta2), 
		        			String.valueOf(disPolSta2M), 
		        			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M));
					disHoldStatusList.add(pbModelph);
			}
			
				disStatus=holdDisPolOnHoldList.get(index).getCallSource();
			disPolSta0 = 0;
			disPolSta1 = 0;
			disPolSta2 = 0;
			disPolSta2M = 0;
		}
		
		if(holdDisPolOnHoldList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disPolSta0 += holdDisPolOnHoldList.get(index).getCount();
		}else if(holdDisPolOnHoldList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disPolSta1 += holdDisPolOnHoldList.get(index).getCount();
		}else if(holdDisPolOnHoldList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disPolSta2 +=holdDisPolOnHoldList.get(index).getCount();
		}else if(holdDisPolOnHoldList.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disPolSta2M +=holdDisPolOnHoldList.get(index).getCount();
		}
		
		}
		
		
		PbPivotModel pbModelph=new PbPivotModel(disStatus,
		          String.valueOf(disPolSta0), 
  			String.valueOf(disPolSta1), 
  			String.valueOf(disPolSta2), 
  			String.valueOf(disPolSta2M), 
  			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M));
		disHoldStatusList.add(pbModelph);
	
		Collections.sort(disHoldStatusList,new Comparator<PbPivotModel>() {

			@Override
			public int compare(PbPivotModel a1, PbPivotModel a2) {
				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
			}
		
		});
		
		for(PbPivotModel model: disHoldStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
  			XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(6);
  	
  			
  			
  			headerCellnris.setCellValue(DisPolHoldStatus);
  			headerCellnris.setCellStyle(style31);
  			

  			headerCellnris0.setCellValue(model.getCallsource());
  			headerCellnris0.setCellStyle(style31);


  		    headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int TB0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int TB1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int TB2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int TB2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);


		int GTB=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold'", Integer.class);

		XSSFRow TotalBRow = sheet1.createRow(prorow);
		XSSFCell totalBCell = TotalBRow.createCell(0);
		XSSFCell totalBCell1 = TotalBRow.createCell(1);
		XSSFCell totalBCell2 = TotalBRow.createCell(2);
		XSSFCell totalBCell3 = TotalBRow.createCell(3);
		XSSFCell totalBCell4 = TotalBRow.createCell(4);
		XSSFCell totalBCell5 = TotalBRow.createCell(5);
		XSSFCell totalBCell6 = TotalBRow.createCell(6);

		totalBCell.setCellValue(" (B) Total");
		totalBCell.setCellStyle(style33);

		totalBCell1.setCellValue("");
		totalBCell1.setCellStyle(style33);

		totalBCell2.setCellValue(formatter.format(TB0));
		totalBCell2.setCellStyle(style32);

		totalBCell3.setCellValue(formatter.format(TB1));
		totalBCell3.setCellStyle(style32);

		totalBCell4.setCellValue(formatter.format(TB2));
		totalBCell4.setCellStyle(style32);

		totalBCell5.setCellValue(formatter.format(TB2M));
		totalBCell5.setCellStyle(style32);

		totalBCell6.setCellValue(formatter.format(GTB));
		totalBCell6.setCellStyle(style32);

	////Grand Total
		
			++prorow;

			XSSFRow grandTotalABRow = sheet1.createRow(prorow);
			XSSFCell grandTotalABCell = grandTotalABRow.createCell(0);
			XSSFCell grandTotalABCell2 = grandTotalABRow.createCell(1);
			XSSFCell grandTotalABCell3 = grandTotalABRow.createCell(2);
			XSSFCell grandTotalABCell4 = grandTotalABRow.createCell(3);
			XSSFCell grandTotalABCell5 = grandTotalABRow.createCell(4);
			XSSFCell grandTotalABCell6 = grandTotalABRow.createCell(5);
			XSSFCell grandTotalABCell7 = grandTotalABRow.createCell(6);

			grandTotalABCell.setCellValue("Grand Total");
			grandTotalABCell.setCellStyle(style30);

			grandTotalABCell2.setCellValue("");
			grandTotalABCell2.setCellStyle(style30);

			grandTotalABCell3.setCellValue(formatter.format(TH0+ TB0));
			grandTotalABCell3.setCellStyle(styleRighAligngt);

			grandTotalABCell4.setCellValue(formatter.format(TH1 + TB1));
			grandTotalABCell4.setCellStyle(styleRighAligngt);

			

			grandTotalABCell5.setCellValue(formatter.format(TH2 + TB2));
			grandTotalABCell5.setCellStyle(styleRighAligngt);

			grandTotalABCell6.setCellValue(formatter.format(TH2M + TB2M));
			grandTotalABCell6.setCellStyle(styleRighAligngt);

			grandTotalABCell7.setCellValue(formatter.format(HGT + GTB));
			grandTotalABCell7.setCellStyle(styleRighAligngt);




		
	}
	
	
	private void holdPendingReasonStatus(XSSFWorkbook workbook,XSSFSheet sheet1) {
		
		
		++prorow;
		
		List<PbModel> holdPenStatus=policyBajarRepoImpl.MisHoldPenResonStatus();
		
		

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell03 = rowHeader02.createCell(1);
		XSSFCell headerCell04 = rowHeader02.createCell(2);
		XSSFCell headerCell05 = rowHeader02.createCell(3);
		XSSFCell headerCell06 = rowHeader02.createCell(4);
		XSSFCell headerCell07 = rowHeader02.createCell(5);
		XSSFCell headerCell08 = rowHeader02.createCell(6);
		
		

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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A9:G9"));
		
		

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

		
		headerCell01.setCellValue("Hold and Pending Reasons");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Hold Status");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Hold Reason");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("T + 0");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("T + 1");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("T + 2");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("> 2 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);
		
		
		int disPolSta0=0,disPolSta1=0,disPolSta2=0,disPolSta2M=0,disPol=0;
		String disStatus="";
		String DisPolHoldStatus="Policy On Hold";
	
		
		List<PbPivotModel> disHoldResStatusList=new ArrayList<>();
		
		
		for(int index=0;index < holdPenStatus.size();index++) {
			
			if(!disStatus.equalsIgnoreCase(holdPenStatus.get(index).getHoldReason())){
				if((disStatus==null) || (!disStatus.equals(""))) {
			
					PbPivotModel pbModelph=new PbPivotModel(disStatus,
					          String.valueOf(disPolSta0), 
		        			String.valueOf(disPolSta1), 
		        			String.valueOf(disPolSta2), 
		        			String.valueOf(disPolSta2M), 
		        			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M),
					       String.valueOf(disPol));
					disHoldResStatusList.add(pbModelph);
			}
			
				
//		  System.out.println(" "+holdPenStatus.get(index).getHoldReason());
				
			disStatus=holdPenStatus.get(index).getHoldReason();
			disPolSta0 = 0;
			disPolSta1 = 0;
			disPolSta2 = 0;
			disPolSta2M = 0;
		}
		
		if(holdPenStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disPolSta0 += holdPenStatus.get(index).getCount();
		}else if(holdPenStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disPolSta1 += holdPenStatus.get(index).getCount();
		}else if(holdPenStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disPolSta2 +=holdPenStatus.get(index).getCount();
		}else if(holdPenStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disPolSta2M +=holdPenStatus.get(index).getCount();
		}
		
		}
		
		
//		PbPivotModel pbModelph=new PbPivotModel(disStatus,
//		          String.valueOf(disPolSta0), 
//  			String.valueOf(disPolSta1), 
//  			String.valueOf(disPolSta2), 
//  			String.valueOf(disPolSta2M), 
//  			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M));
//		disHoldResStatusList.add(pbModelph);
	
		
		

		PbPivotModel pbModelph=new PbPivotModel(disStatus,
		          String.valueOf(disPolSta0), 
    			String.valueOf(disPolSta1), 
    			String.valueOf(disPolSta2), 
    			String.valueOf(disPolSta2M), 
    			String.valueOf(disPol), 
    			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M));
		disHoldResStatusList.add(pbModelph);
		
		
		Collections.sort(disHoldResStatusList,new Comparator<PbPivotModel>() {

			@Override
			public int compare(PbPivotModel a1, PbPivotModel a2) {
				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
			}
		
		});
		
		for(PbPivotModel model: disHoldResStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
  			XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(6);
  	
  			
  			
  			headerCellnris.setCellValue(DisPolHoldStatus);
  			headerCellnris.setCellStyle(style31);
  			

//  			System.out.println(" "+model.getHoldReason());
  			
  			headerCellnris0.setCellValue(model.getHoldReason());
  			headerCellnris0.setCellStyle(style31);


  		    headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int TB0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int TB1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int TB2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int TB2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);


		int GTB=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  hold_status='Policy On Hold'", Integer.class);

		XSSFRow TotalBRow = sheet1.createRow(prorow);
		XSSFCell totalBCell = TotalBRow.createCell(0);
		XSSFCell totalBCell1 = TotalBRow.createCell(1);
		XSSFCell totalBCell2 = TotalBRow.createCell(2);
		XSSFCell totalBCell3 = TotalBRow.createCell(3);
		XSSFCell totalBCell4 = TotalBRow.createCell(4);
		XSSFCell totalBCell5 = TotalBRow.createCell(5);
		XSSFCell totalBCell6 = TotalBRow.createCell(6);

		totalBCell.setCellValue("Grand Total");
		totalBCell.setCellStyle(style30);

		totalBCell1.setCellValue("");
		totalBCell1.setCellStyle(style30);

		totalBCell2.setCellValue(formatter.format(TB0));
		totalBCell2.setCellStyle(styleRighAligngt);

		totalBCell3.setCellValue(formatter.format(TB1));
		totalBCell3.setCellStyle(styleRighAligngt);

		totalBCell4.setCellValue(formatter.format(TB2));
		totalBCell4.setCellStyle(styleRighAligngt);

		totalBCell5.setCellValue(formatter.format(TB2M));
		totalBCell5.setCellStyle(styleRighAligngt);

		totalBCell6.setCellValue(formatter.format(GTB));
		totalBCell6.setCellStyle(styleRighAligngt);


		
	}
	
	
	private void csuCorresStatus(XSSFWorkbook workbook,XSSFSheet sheet1) {
		

		++prorow;
		
		List<PbModel> CSUStatus=policyBajarRepoImpl.MisCsuCorresStatus();
		
		
		
		

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell04 = rowHeader02.createCell(1);
		XSSFCell headerCell05 = rowHeader02.createCell(2);
		XSSFCell headerCell06 = rowHeader02.createCell(3);
		XSSFCell headerCell07 = rowHeader02.createCell(4);
		XSSFCell headerCell08 = rowHeader02.createCell(5);
		
		
		
		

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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A9:G9"));
		
		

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

		
		headerCell01.setCellValue("(CSU-Corres ) PB MIS as per Call log date");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Received date");
		headerCell02.setCellStyle(style30);


		headerCell04.setCellValue("T + 0");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("T + 1");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("T + 2");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("> 2 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);
		
	
		
		
		int disPolSta0=0,disPolSta1=0,disPolSta2=0,disPolSta2M=0,disPol=0;
		String disStatus="";
//		String DisPolHoldStatus="Policy On Hold";
	
		

	
		
		List<PbPivotModel> cusCorresStatusList=new ArrayList<>();
		
		
		for(int index=0;index < CSUStatus.size();index++) {
			
			if(!disStatus.equalsIgnoreCase(CSUStatus.get(index).getReceivedDate())){
				if((disStatus==null) || (!disStatus.equals(""))) {
			
					PbPivotModel pbModelph=new PbPivotModel(disStatus,
					          String.valueOf(disPolSta0), 
		        			String.valueOf(disPolSta1), 
		        			String.valueOf(disPolSta2), 
		        			String.valueOf(disPolSta2M), 
		        			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M),
					       String.valueOf(disPol));
					cusCorresStatusList.add(pbModelph);
			}
			
//				  System.out.println(" "+CSUStatus.get(index).getReceivedDate());
	
			disStatus=CSUStatus.get(index).getReceivedDate();
			disPolSta0 = 0;
			disPolSta1 = 0;
			disPolSta2 = 0;
			disPolSta2M = 0;
		}
		
		if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disPolSta0 += CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disPolSta1 += CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disPolSta2 +=CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disPolSta2M +=CSUStatus.get(index).getCount();
		}
		
		}
		
		PbPivotModel pbModelph=new PbPivotModel(disStatus,
		          String.valueOf(disPolSta0), 
  			String.valueOf(disPolSta1), 
  			String.valueOf(disPolSta2), 
  			String.valueOf(disPolSta2M), 
  			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M),
		       String.valueOf(disPol));
		cusCorresStatusList.add(pbModelph);
		
//		
//		Collections.sort(cusCorresStatusList,new Comparator<PbPivotModel>() {
//
//			@Override
//			public int compare(PbPivotModel a1, PbPivotModel a2) {
//				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
//			}
//		
//		});
		
		for(PbPivotModel model: cusCorresStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(0);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(5);
  	
  			headerCellnris0.setCellValue(model.getHoldReason());
  			headerCellnris0.setCellStyle(style31);


  		    headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int TB0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int TB1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int TB2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int TB2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source='CSU-Corres' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);


		int GTB=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source='CSU-Corres'", Integer.class);

		XSSFRow TotalBRow = sheet1.createRow(prorow);
		XSSFCell totalBCell = TotalBRow.createCell(0);
		XSSFCell totalBCell2 = TotalBRow.createCell(1);
		XSSFCell totalBCell3 = TotalBRow.createCell(2);
		XSSFCell totalBCell4 = TotalBRow.createCell(3);
		XSSFCell totalBCell5 = TotalBRow.createCell(4);
		XSSFCell totalBCell6 = TotalBRow.createCell(5);

		totalBCell.setCellValue("Grand Total");
		totalBCell.setCellStyle(style30);

	

		totalBCell2.setCellValue(formatter.format(TB0));
		totalBCell2.setCellStyle(styleRighAligngt);

		totalBCell3.setCellValue(formatter.format(TB1));
		totalBCell3.setCellStyle(styleRighAligngt);

		totalBCell4.setCellValue(formatter.format(TB2));
		totalBCell4.setCellStyle(styleRighAligngt);

		totalBCell5.setCellValue(formatter.format(TB2M));
		totalBCell5.setCellStyle(styleRighAligngt);

		totalBCell6.setCellValue(formatter.format(GTB));
		totalBCell6.setCellStyle(styleRighAligngt);

		
	
		
		
	
	}
	
	
	
	
	
       private void otherCsuCorresStatus(XSSFWorkbook workbook,XSSFSheet sheet1) {
		

		++prorow;
		
		List<PbModel> CSUStatus=policyBajarRepoImpl.MisOtherCsuCorresStatus();
		
		

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell04 = rowHeader02.createCell(1);
		XSSFCell headerCell05 = rowHeader02.createCell(2);
		XSSFCell headerCell06 = rowHeader02.createCell(3);
		XSSFCell headerCell07 = rowHeader02.createCell(4);
		XSSFCell headerCell08 = rowHeader02.createCell(5);
		
		
		
		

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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("A9:G9"));
		
		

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

		
		headerCell01.setCellValue("(Other than CSU-Corres ) PB MIS as per Call log date");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Received date");
		headerCell02.setCellStyle(style30);


		headerCell04.setCellValue("T + 0");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("T + 1");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("T + 2");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("> 2 days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("Grand Total");
		headerCell08.setCellStyle(style30);
		
		
		int disPolSta0=0,disPolSta1=0,disPolSta2=0,disPolSta2M=0,disPol=0;
		String disStatus="";
//		String DisPolHoldStatus="Policy On Hold";
	
		
		List<PbPivotModel> cusCorresStatusList=new ArrayList<>();
		
		
		for(int index=0;index < CSUStatus.size();index++) {
			
			if(!disStatus.equalsIgnoreCase(CSUStatus.get(index).getReceivedDate())){
				if((disStatus==null) || (!disStatus.equals(""))) {
			
					PbPivotModel pbModelph=new PbPivotModel(disStatus,
					          String.valueOf(disPolSta0), 
		        			String.valueOf(disPolSta1), 
		        			String.valueOf(disPolSta2), 
		        			String.valueOf(disPolSta2M), 
		        			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M),
					       String.valueOf(disPol));
					cusCorresStatusList.add(pbModelph);
			}
			
//				  System.out.println(" "+CSUStatus.get(index).getReceivedDate());
	
			disStatus=CSUStatus.get(index).getReceivedDate();
			disPolSta0 = 0;
			disPolSta1 = 0;
			disPolSta2 = 0;
			disPolSta2M = 0;
		}
		
		if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 0")) {
			disPolSta0 += CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 1")) {
			disPolSta1 += CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("T + 2")) {
			disPolSta2 +=CSUStatus.get(index).getCount();
		}else if(CSUStatus.get(index).getDisbursalDateAgeingCallLogDate().equalsIgnoreCase("> 2 days")) {
			disPolSta2M +=CSUStatus.get(index).getCount();
		}
		
		}
		
		PbPivotModel pbModelph=new PbPivotModel(disStatus,
		          String.valueOf(disPolSta0), 
  			String.valueOf(disPolSta1), 
  			String.valueOf(disPolSta2), 
  			String.valueOf(disPolSta2M), 
  			String.valueOf(disPolSta0+disPolSta1+disPolSta2+disPolSta2M),
		       String.valueOf(disPol));
		cusCorresStatusList.add(pbModelph);
		
		
//		Collections.sort(cusCorresStatusList,new Comparator<PbPivotModel>() {
//
//			@Override
//			public int compare(PbPivotModel a1, PbPivotModel a2) {
//				return Integer.parseInt(a2.getgTotal())-Integer.parseInt(a1.getgTotal());
//			}
//		
//		});
//		
		for(PbPivotModel model: cusCorresStatusList) {

  			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(0);
  			XSSFCell headerCellnris1 = rowHeadernri.createCell(1);
  			XSSFCell headerCellnris2 = rowHeadernri.createCell(2);
  			XSSFCell headerCellnris3 = rowHeadernri.createCell(3);
  			XSSFCell headerCellnris4 = rowHeadernri.createCell(4);
  			XSSFCell headerCellnris5 = rowHeadernri.createCell(5);
  	
  			headerCellnris0.setCellValue(model.getHoldReason());
  			headerCellnris0.setCellStyle(style31);


  		    headerCellnris1.setCellValue(model.getCT_0().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_0())));
  			headerCellnris1.setCellStyle(styleRighAlign);

  			headerCellnris2.setCellValue(model.getCT_1().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_1())));
  			headerCellnris2.setCellStyle(styleRighAlign);

  			headerCellnris3.setCellValue(model.getCT_2().equals("0") ? "" : formatter.format(Integer.parseInt(model.getCT_2())));
  			headerCellnris3.setCellStyle(styleRighAlign);

  			headerCellnris4.setCellValue(model.getCT2M().equals("0") ? "" :formatter.format(Integer.parseInt(model.getCT2M())));
  			headerCellnris4.setCellStyle(styleRighAlign);


  			headerCellnris5.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
  			headerCellnris5.setCellStyle(styleRighAlign);

		}
		
		++prorow;
		
		int TB0=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source!='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int TB1=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source!='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);

		int TB2=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source!='CSU-Corres' and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int TB2M=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source!='CSU-Corres' and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);


		int GTB=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where  call_source!='CSU-Corres'", Integer.class);

		XSSFRow TotalBRow = sheet1.createRow(prorow);
		XSSFCell totalBCell = TotalBRow.createCell(0);
		XSSFCell totalBCell2 = TotalBRow.createCell(1);
		XSSFCell totalBCell3 = TotalBRow.createCell(2);
		XSSFCell totalBCell4 = TotalBRow.createCell(3);
		XSSFCell totalBCell5 = TotalBRow.createCell(4);
		XSSFCell totalBCell6 = TotalBRow.createCell(5);

		totalBCell.setCellValue("Grand Total");
		totalBCell.setCellStyle(style30);

	

		totalBCell2.setCellValue(formatter.format(TB0));
		totalBCell2.setCellStyle(styleRighAligngt);

		totalBCell3.setCellValue(formatter.format(TB1));
		totalBCell3.setCellStyle(styleRighAligngt);

		totalBCell4.setCellValue(formatter.format(TB2));
		totalBCell4.setCellStyle(styleRighAligngt);

		totalBCell5.setCellValue(formatter.format(TB2M));
		totalBCell5.setCellStyle(styleRighAligngt);

		totalBCell6.setCellValue(formatter.format(GTB));
		totalBCell6.setCellStyle(styleRighAligngt);

		
	
		
		
	
	}

       
       
       
       

       private void disStatus(XSSFWorkbook workbook,XSSFSheet sheet1) {
		

		++prorow;
		
		List<PbPivotModel> pbDisStatus=policyBajarRepoImpl.MisDisbursalStatus();
		
		
		//p0	
		
		Map<String, Map<String, String>> pbMISMap = new HashMap();
		
		for(PbPivotModel pbModel : pbDisStatus) {
//			 System.out.println("Before "+pbModel.getRecvdDate());
			
			Map<String, String> payModeMap =  pbMISMap.get(pbModel.getRecvdDate());
			if(payModeMap == null) {
				payModeMap = new HashMap();
				pbMISMap.put(pbModel.getRecvdDate(), payModeMap);
				
				payModeMap.put(pbModel.getDisAging() + "#" + pbModel.getPaymentMode(), pbModel.getCout());
			} else {
			
				String agingVal = payModeMap.get(pbModel.getDisAging() + "#" + pbModel.getPaymentMode());
				if(agingVal == null) {
					payModeMap.put(pbModel.getDisAging() + "#" + pbModel.getPaymentMode(), pbModel.getCout());
				}
			}
		}
		
			
		
		

		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell01 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell02 = rowHeader02.createCell(0);
		XSSFCell headerCell03 = rowHeader02.createCell(1);
		XSSFCell headerCell04 = rowHeader02.createCell(2);
		XSSFCell headerCell05 = rowHeader02.createCell(3);
		XSSFCell headerCell06 = rowHeader02.createCell(4);
		XSSFCell headerCell07 = rowHeader02.createCell(5);
		XSSFCell headerCell08 = rowHeader02.createCell(6);
		XSSFCell headerCell09 = rowHeader02.createCell(7);
		XSSFCell headerCell10 = rowHeader02.createCell(8);
		XSSFCell headerCell11 = rowHeader02.createCell(9);
		XSSFCell headerCell12 = rowHeader02.createCell(10);
		XSSFCell headerCell13 = rowHeader02.createCell(11);
		XSSFCell headerCell14 = rowHeader02.createCell(12);
		XSSFCell headerCell15 = rowHeader02.createCell(13);
		
		
		XSSFRow rowHeader03 = sheet1.createRow(++prorow);
        XSSFCell headerCell16 = rowHeader03.createCell(0);
		XSSFCell headerCell17 = rowHeader03.createCell(1);
		XSSFCell headerCell18 = rowHeader03.createCell(2);
		XSSFCell headerCell19 = rowHeader03.createCell(3);
		XSSFCell headerCell20 = rowHeader03.createCell(4);
		XSSFCell headerCell21 = rowHeader03.createCell(5);
		XSSFCell headerCell22 = rowHeader03.createCell(6);
		XSSFCell headerCell23 = rowHeader03.createCell(7);
		XSSFCell headerCell24 = rowHeader03.createCell(8);
		XSSFCell headerCell25 = rowHeader03.createCell(9);
		XSSFCell headerCell26 = rowHeader03.createCell(10);
		XSSFCell headerCell27 = rowHeader03.createCell(11);
		XSSFCell headerCell28 = rowHeader03.createCell(12);
		XSSFCell headerCell29 = rowHeader03.createCell(13);

	
		
		
		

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
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B72:D72"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("E72:G72"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("H72:J72"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("K72:M72"));



		
		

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

		
		headerCell01.setCellValue("Policy Bazar Disbursal Status");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("Received date");
		headerCell02.setCellStyle(style30);


		headerCell03.setCellValue("T + 0");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue(" ");
		headerCell04.setCellStyle(style30);
		
		headerCell05.setCellValue(" ");
		headerCell05.setCellStyle(style30);
		
		headerCell06.setCellValue("T + 1");
		headerCell06.setCellStyle(style30);
		
		headerCell07.setCellValue(" ");
		headerCell07.setCellStyle(style30);
		
		headerCell08.setCellValue(" ");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("T + 2");
		headerCell09.setCellStyle(style30);
		
		headerCell10.setCellValue(" ");
		headerCell10.setCellStyle(style30);
		
		headerCell11.setCellValue(" ");
		headerCell11.setCellStyle(style30);

		headerCell12.setCellValue("> 2 days");
		headerCell12.setCellStyle(style30);
		
		headerCell13.setCellValue(" ");
		headerCell13.setCellStyle(style30);
		
		headerCell14.setCellValue(" ");
		headerCell14.setCellStyle(style30);

		headerCell15.setCellValue("Grand Total");
		headerCell15.setCellStyle(style30);
		
		headerCell16.setCellValue(" ");
		headerCell16.setCellStyle(style30);
		
		headerCell17.setCellValue("EFT Processed");
		headerCell17.setCellStyle(style30);

		headerCell18.setCellValue("Other than EFT");
		headerCell18.setCellStyle(style30);


		headerCell19.setCellValue("Policy On Hold");
		headerCell19.setCellStyle(style30);

		headerCell20.setCellValue("EFT Processed");
		headerCell20.setCellStyle(style30);

		headerCell21.setCellValue("Other than EFT");
		headerCell21.setCellStyle(style30);

		headerCell22.setCellValue("Policy On Hold");
		headerCell22.setCellStyle(style30);

		headerCell23.setCellValue("EFT Processed");
		headerCell23.setCellStyle(style30);
		
		headerCell24.setCellValue("Other than EFT");
		headerCell24.setCellStyle(style30);

		headerCell25.setCellValue("Policy On Hold");
		headerCell25.setCellStyle(style30);
		
		headerCell26.setCellValue("EFT Processed");
		headerCell26.setCellStyle(style30);
		
		headerCell27.setCellValue("Other than EFT");
		headerCell27.setCellStyle(style30);

		headerCell28.setCellValue("Policy On Hold");
		headerCell28.setCellStyle(style30);
		
		
		
		headerCell29.setCellValue(" ");
		headerCell29.setCellStyle(style30);
		
		int disPolSta0=0,disPolSta1=0,disPolSta2=0,disPolSta2M=0,disPol=0;
		String disStatus="";
//		String DisPolHoldStatus="Policy On Hold";
	
		
//		for (PbPivotModel model : pbDisStatus) {
//		    System.out.println(" "+model.getRecvdDate());
//		}
		
//	      Collections.sort(pbDisStatus,new Comparator<PbPivotModel>() {
//
//			@Override
//			public int compare(PbPivotModel a1, PbPivotModel a2) {
//				SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
//				try {
//					Date date1=dateFormat.parse(a1.getRecvdDate());
//					Date date2=dateFormat.parse(a2.getRecvdDate());
//					 System.out.println("Comparing: " + date1 + " and " + date2);
//					return date1.compareTo(date2);
//					
//					
//				}catch(ParseException e){
//					
//					throw new IllegalArgumentException("Invalid date format",e);
//				}
////				return Integer.parseInt(a2.getRecvdDate())-Integer.parseInt(a1.getRecvdDate());
//			}
//		
//		});
		
		
		
//		LinkedHashMap sortedMap = pbMISMap.entrySet().stream().sorted((i1, i2) -> i2.getKey().compareTo(i2.getKey()))
//				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e2, LinkedHashMap::new));
		
		List<String> sortedKeys = new ArrayList<>(pbMISMap.keySet());
		
		Collections.sort(sortedKeys);
		
		Set<Entry<String, Map<String, String>>> entrySet = pbMISMap.entrySet();
		
		
		for(String key: sortedKeys) {
			
			//String date = pbMISMap.getKey().toString();
			
			Map<String, String> valueMap = (Map<String, String>) pbMISMap.get(key);
            String t0Val = valueMap.get("T + 0#EFT Processed") == null ? "" : valueMap.get("T + 0#EFT Processed");
			String t0OtherEFTVal = valueMap.get("T + 0#Other than EFT") == null ? "" : valueMap.get("T + 0#Other than EFT");
            String t0PolHoldVal = valueMap.get("T + 0#Policy On Hold") == null ? "" : valueMap.get("T + 0#Policy On Hold");
			String t1Val = valueMap.get("T + 1#EFT Processed") == null ? "" : valueMap.get("T + 1#EFT Processed");
			String t1OtherEFTVal = valueMap.get("T + 1#Other than EFT") == null ? "" : valueMap.get("T + 1#Other than EFT");
			String t1PolHoldVal = valueMap.get("T + 1#Policy On Hold") == null ? "" : valueMap.get("T + 1#Policy On Hold");
            String t2Val = valueMap.get("T + 2#EFT Processed") == null ? "" : valueMap.get("T + 2#EFT Processed");
			String t2OtherEFTVal = valueMap.get("T + 2#Other than EFT") == null ? "" : valueMap.get("T + 2#Other than EFT");
            String t2PolHoldVal = valueMap.get("T + 2#Policy On Hold") == null ? "" : valueMap.get("T + 2#Policy On Hold");
			String t3Val = valueMap.get("> 2 days#EFT Processed") == null ? "" : valueMap.get("> 2 days#EFT Processed");
			String t3OtherEFTVal = valueMap.get("> 2 days#Other than EFT") == null ? "" : valueMap.get("> 2 days#Other than EFT");
            String t3PolHoldVal = valueMap.get("> 2 days#Policy On Hold") == null ? "" : valueMap.get("> 2 days#Policy On Hold");
		
			int t0Total = (t0Val.isEmpty() ? 0 : Integer.parseInt(t0Val)) +
			              (t0PolHoldVal.isEmpty() ? 0 : Integer.parseInt(t0PolHoldVal)) +
			              (t0OtherEFTVal.isEmpty() ? 0 : Integer.parseInt(t0OtherEFTVal));
			int t1Total = (t1Val.isEmpty() ? 0 : Integer.parseInt(t1Val)) +
			              (t1PolHoldVal.isEmpty() ? 0 : Integer.parseInt(t1PolHoldVal)) +
			              (t1OtherEFTVal.isEmpty() ? 0 : Integer.parseInt(t1OtherEFTVal));
			int t2Total = (t2Val.isEmpty() ? 0 : Integer.parseInt(t2Val)) +
			              (t2PolHoldVal.isEmpty() ? 0 : Integer.parseInt(t2PolHoldVal)) +
			              (t2OtherEFTVal.isEmpty() ? 0 : Integer.parseInt(t2OtherEFTVal));
			int t3Total = (t3Val.isEmpty() ? 0 : Integer.parseInt(t3Val)) +
			              (t3PolHoldVal.isEmpty() ? 0 : Integer.parseInt(t3PolHoldVal)) +
			              (t3OtherEFTVal.isEmpty() ? 0 : Integer.parseInt(t3OtherEFTVal));

			int grandTotal = t0Total + t1Total + t2Total + t3Total;

			
			XSSFRow rowHeadernri = sheet1.createRow(++prorow);
            XSSFCell headerCellnris = rowHeadernri.createCell(0);
            XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
			XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
			XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
			XSSFCell headerCellnris3 = rowHeadernri.createCell(4);
            XSSFCell headerCellnris4 = rowHeadernri.createCell(5);
			XSSFCell headerCellnris5 = rowHeadernri.createCell(6);
            XSSFCell headerCellnris6 = rowHeadernri.createCell(7);
			XSSFCell headerCellnris7 = rowHeadernri.createCell(8);
			XSSFCell headerCellnris8 = rowHeadernri.createCell(9);
			XSSFCell headerCellnris9 = rowHeadernri.createCell(10);
			XSSFCell headerCellnris10 = rowHeadernri.createCell(11);
			XSSFCell headerCellnris11 = rowHeadernri.createCell(12);
			XSSFCell headerCellnris12 = rowHeadernri.createCell(13);


			
			headerCellnris.setCellValue(key);
			headerCellnris.setCellStyle(style31);
			
			headerCellnris0.setCellValue(t0Val);
			headerCellnris0.setCellStyle(styleRighAlign);


		    headerCellnris1.setCellValue(t0OtherEFTVal);
			headerCellnris1.setCellStyle(styleRighAlign);

			headerCellnris2.setCellValue(t0PolHoldVal);
			headerCellnris2.setCellStyle(styleRighAlign);
			

			headerCellnris3.setCellValue(t1Val);
			headerCellnris3.setCellStyle(styleRighAlign);


			headerCellnris4.setCellValue(t1OtherEFTVal);
			headerCellnris4.setCellStyle(styleRighAlign);
			

			headerCellnris5.setCellValue(t1PolHoldVal);
			headerCellnris5.setCellStyle(styleRighAlign);


			headerCellnris6.setCellValue(t2Val);
			headerCellnris6.setCellStyle(styleRighAlign);
			
			
			headerCellnris7.setCellValue(t2OtherEFTVal);
			headerCellnris7.setCellStyle(style31);

		    headerCellnris8.setCellValue(t2PolHoldVal);
			headerCellnris8.setCellStyle(styleRighAlign);

			headerCellnris9.setCellValue(t3Val);
			headerCellnris9.setCellStyle(styleRighAlign);

			headerCellnris10.setCellValue(t3OtherEFTVal);
			headerCellnris10.setCellStyle(styleRighAlign);

			headerCellnris11.setCellValue(t3PolHoldVal);
			headerCellnris11.setCellStyle(styleRighAlign);


			headerCellnris12.setCellValue(grandTotal);
			headerCellnris12.setCellStyle(styleRighAlign);
			
//			headerCellnris13.setCellValue(grandTotal);
//			headerCellnris13.setCellStyle(styleRighAlign);

				
  }
		// Grand Total

// ===========================================================================================================================

	++prorow;
		
		int T0EFT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='EFT Processed'  and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);
        int T0Oth=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Other than EFT'  and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);
        int T0Poli=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Policy On Hold'  and disbursal_date_ageing_call_log_date='T + 0'", Integer.class);

		int T1EFT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='EFT Processed'  and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);
        int T1Oth=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Other than EFT'  and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);
		int T1Poli=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Policy On Hold'  and disbursal_date_ageing_call_log_date='T + 1'", Integer.class);
        
		int T2EFT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='EFT Processed'  and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);
        int T2Oth=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Other than EFT'  and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);
		int T2Poli=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Policy On Hold'  and disbursal_date_ageing_call_log_date='T + 2'", Integer.class);

		int T2MEFT=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='EFT Processed'  and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);
        int T2Moth=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Other than EFT'  and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);
		int T2MPoli=jdbcTemplate.queryForObject("select COUNT(*) from tbl_PBBaseFile where payment_mode='Policy On Hold'  and disbursal_date_ageing_call_log_date='> 2 days'", Integer.class);

		XSSFRow TotalBRow = sheet1.createRow(prorow);
		XSSFCell totalBCell = TotalBRow.createCell(0);
		XSSFCell totalBCell2 = TotalBRow.createCell(1);
		XSSFCell totalBCell3 = TotalBRow.createCell(2);
		XSSFCell totalBCell4 = TotalBRow.createCell(3);
		XSSFCell totalBCell5 = TotalBRow.createCell(4);
		XSSFCell totalBCell6 = TotalBRow.createCell(5);
		XSSFCell totalBCell7 = TotalBRow.createCell(6);
		XSSFCell totalBCell8 = TotalBRow.createCell(7);
		XSSFCell totalBCell9 = TotalBRow.createCell(8);
		XSSFCell totalBCell10 = TotalBRow.createCell(9);
		XSSFCell totalBCell11 = TotalBRow.createCell(10);
		XSSFCell totalBCell12 = TotalBRow.createCell(11);
		XSSFCell totalBCell13 = TotalBRow.createCell(12);
        XSSFCell totalBCell14 = TotalBRow.createCell(13);

 
		totalBCell.setCellValue("Grand Total");
		totalBCell.setCellStyle(style30);

	    totalBCell2.setCellValue(formatter.format(T0EFT));
		totalBCell2.setCellStyle(styleRighAligngt);

		totalBCell3.setCellValue(formatter.format(T0Oth));
		totalBCell3.setCellStyle(styleRighAligngt);

		totalBCell4.setCellValue(formatter.format(T0Poli));
		totalBCell4.setCellStyle(styleRighAligngt);

		totalBCell5.setCellValue(formatter.format(T1EFT));
		totalBCell5.setCellStyle(styleRighAligngt);

		totalBCell6.setCellValue(formatter.format(T1Oth));
		totalBCell6.setCellStyle(styleRighAligngt);

		totalBCell7.setCellValue(formatter.format(T1Poli));
		totalBCell7.setCellStyle(styleRighAligngt);

		totalBCell8.setCellValue(formatter.format(T2EFT));
		totalBCell8.setCellStyle(styleRighAligngt);

		totalBCell9.setCellValue(formatter.format(T2Oth));
		totalBCell9.setCellStyle(styleRighAligngt);

		totalBCell10.setCellValue(formatter.format(T2Poli));
		totalBCell10.setCellStyle(styleRighAligngt);

		totalBCell11.setCellValue(formatter.format(T2MEFT));
		totalBCell11.setCellStyle(styleRighAligngt);

		totalBCell12.setCellValue(formatter.format(T2Moth));
		totalBCell12.setCellStyle(styleRighAligngt);

        totalBCell13.setCellValue(formatter.format(T2MPoli));
		totalBCell13.setCellStyle(styleRighAligngt);

	    totalBCell14.setCellValue(formatter.format(T0EFT+T0Oth+T0Poli+T1EFT+T1Oth+T1Poli+T2EFT+T2Oth+T2Poli+T2MEFT+T2Moth+T2MPoli));
		totalBCell14.setCellStyle(styleRighAligngt);

      
		
	

		
	
	}

	
	
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();

		  XSSFSheet sheet1 = workbook.createSheet("Table");
            
		  disbursalStatus(workbook, sheet1);
		  
		  holdDisbursal(workbook, sheet1);
		  
		  holdPendingReasonStatus(workbook,sheet1);
		  
		  csuCorresStatus(workbook,sheet1);
		  
		  otherCsuCorresStatus(workbook,sheet1);
        
		  
         disStatus( workbook, sheet1);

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

		headerCell1.setCellValue("Received date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Mail Recd Date & Time");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call id");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Call log Date");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call log Recvdtime");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Dateassign");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Timeassign");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Subtype ");
		headerCell8.setCellStyle(style);



		headerCell9.setCellValue("Call source");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Callsourceref");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Policy no");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Application no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("PRN");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Mode");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("PRN AUTH DATE");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Disbursal date");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("FINAL REMARKS");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Payment Mode");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Disbursal status");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Till date");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Ageing 1");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Rec Call log date - Call log Date Ageing");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Ageing 2");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Disbursal date Ageing - Call log Date");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("OLD FINAL REMARKS");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("REMARK");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Hold Reason");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Hold Status");
		headerCell28.setCellStyle(style);

//		headerCell29.setCellValue("Today Hold Status");
//		headerCell29.setCellStyle(style);
//
//	

		List<PbModel> transactionList = policyBajarRepo.pbMis(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			XSSFCell receivedDate = empDataRow.createCell(0);
			XSSFCell mailRecdDateTime = empDataRow.createCell(1);
			XSSFCell callId = empDataRow.createCell(2);
			XSSFCell callLogDate = empDataRow.createCell(3);
			XSSFCell callLogRecvtime = empDataRow.createCell(4);
			XSSFCell dateAssign = empDataRow.createCell(5);
			XSSFCell timeAssign = empDataRow.createCell(6);
			XSSFCell subtype = empDataRow.createCell(7);
            XSSFCell callSource = empDataRow.createCell(8);
			XSSFCell callSourceRef = empDataRow.createCell(9);
			XSSFCell policyNo = empDataRow.createCell(10);
			XSSFCell applicationNo = empDataRow.createCell(11);
			XSSFCell prn = empDataRow.createCell(12);
			XSSFCell mode = empDataRow.createCell(13);
			XSSFCell prnAuthDate = empDataRow.createCell(14);
			XSSFCell disbursalDate = empDataRow.createCell(15);
			XSSFCell finalRemarks = empDataRow.createCell(16);
            XSSFCell paymentMode = empDataRow.createCell(17);
			XSSFCell disbursalStatus = empDataRow.createCell(18);
			XSSFCell tillDate = empDataRow.createCell(19);
			XSSFCell ageing1 = empDataRow.createCell(20);
			XSSFCell recCallLogDateCallLogDateAgeing = empDataRow.createCell(21);
			XSSFCell ageing2 = empDataRow.createCell(22);
			XSSFCell disbursalDateAgeingCallLogDate = empDataRow.createCell(23);
		    XSSFCell oldFinalRemarks = empDataRow.createCell(24);
			XSSFCell remark = empDataRow.createCell(25);
			XSSFCell holdReason = empDataRow.createCell(26);
			XSSFCell holdStatus = empDataRow.createCell(27);
//            XSSFCell todayHoldStatus = empDataRow.createCell(28);
		


            receivedDate.setCellValue(transactionList.get(row - 1).getReceivedDate() == null
            		|| transactionList.get(row - 1).getReceivedDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getReceivedDate());
            mailRecdDateTime.setCellValue(transactionList.get(row - 1).getMailRecdDateTime() == null
            		|| transactionList.get(row - 1).getMailRecdDateTime().equals("") ? "#NA"
            				: transactionList.get(row - 1).getMailRecdDateTime());
            callId.setCellValue(transactionList.get(row - 1).getCallId() == null
            		|| transactionList.get(row - 1).getCallId().equals("") ? "#NA"
            				: transactionList.get(row - 1).getCallId());
            callLogDate.setCellValue(transactionList.get(row - 1).getCallLogDate() == null
            		|| transactionList.get(row - 1).getCallLogDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getCallLogDate());
            callLogRecvtime.setCellValue(transactionList.get(row - 1).getCallLogRecvtime() == null
            		|| transactionList.get(row - 1).getCallLogRecvtime().equals("") ? "#NA"
            				: transactionList.get(row - 1).getCallLogRecvtime());
            dateAssign.setCellValue(transactionList.get(row - 1).getDateAssign() == null
            		|| transactionList.get(row - 1).getDateAssign().equals("") ? "#NA"
            				: transactionList.get(row - 1).getDateAssign());
            timeAssign.setCellValue(transactionList.get(row - 1).getTimeAssign() == null
            		|| transactionList.get(row - 1).getTimeAssign().equals("") ? "#NA"
            				: transactionList.get(row - 1).getTimeAssign());
            subtype.setCellValue(transactionList.get(row - 1).getSubtype() == null
            		|| transactionList.get(row - 1).getSubtype().equals("") ? "#NA"
            				: transactionList.get(row - 1).getSubtype());
            callSource.setCellValue(transactionList.get(row - 1).getCallSource() == null
            		|| transactionList.get(row - 1).getCallSource().equals("") ? "#NA"
            				: transactionList.get(row - 1).getCallSource());
            callSourceRef.setCellValue(transactionList.get(row - 1).getCallSourceRef() == null
            		|| transactionList.get(row - 1).getCallSourceRef().equals("") ? "#NA"
            				: transactionList.get(row - 1).getCallSourceRef());
            policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo() == null
            		|| transactionList.get(row - 1).getPolicyNo().equals("") ? "#NA"
            				: transactionList.get(row - 1).getPolicyNo());
            applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo() == null
            		|| transactionList.get(row - 1).getApplicationNo().equals("") ? "#NA"
            				: transactionList.get(row - 1).getApplicationNo());
            prn.setCellValue(transactionList.get(row - 1).getPrn() == null
            		|| transactionList.get(row - 1).getPrn().equals("") ? "#NA"
            				: transactionList.get(row - 1).getPrn());
            mode.setCellValue(transactionList.get(row - 1).getMode() == null
            		|| transactionList.get(row - 1).getMode().equals("") ? "#NA"
            				: transactionList.get(row - 1).getMode());
            prnAuthDate.setCellValue(transactionList.get(row - 1).getPrnAuthDate() == null
            		|| transactionList.get(row - 1).getPrnAuthDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getPrnAuthDate());
            disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate() == null
            		|| transactionList.get(row - 1).getDisbursalDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getDisbursalDate());
            finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks() == null
            		|| transactionList.get(row - 1).getFinalRemarks().equals("") ? "#NA"
            				: transactionList.get(row - 1).getFinalRemarks());
            paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode() == null
            		|| transactionList.get(row - 1).getPaymentMode().equals("") ? "#NA"
            				: transactionList.get(row - 1).getPaymentMode());
            disbursalStatus.setCellValue(transactionList.get(row - 1).getDisbursalStatus() == null
            		|| transactionList.get(row - 1).getDisbursalStatus().equals("") ? "#NA"
            				: transactionList.get(row - 1).getDisbursalStatus());
            tillDate.setCellValue(transactionList.get(row - 1).getTillDate() == null
            		|| transactionList.get(row - 1).getTillDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getTillDate());
            ageing1.setCellValue(transactionList.get(row - 1).getAgeing1() == null
            		|| transactionList.get(row - 1).getAgeing1().equals("") ? "#NA"
            				: transactionList.get(row - 1).getAgeing1());
            recCallLogDateCallLogDateAgeing.setCellValue(transactionList.get(row - 1).getRecCallLogDateCallLogDateAgeing() == null
            		|| transactionList.get(row - 1).getRecCallLogDateCallLogDateAgeing().equals("") ? "#NA"
            				: transactionList.get(row - 1).getRecCallLogDateCallLogDateAgeing());
            ageing2.setCellValue(transactionList.get(row - 1).getAgeing2() == null
            		|| transactionList.get(row - 1).getAgeing2().equals("") ? "#NA"
            				: transactionList.get(row - 1).getAgeing2());
            disbursalDateAgeingCallLogDate.setCellValue(transactionList.get(row - 1).getDisbursalDateAgeingCallLogDate() == null
            		|| transactionList.get(row - 1).getDisbursalDateAgeingCallLogDate().equals("") ? "#NA"
            				: transactionList.get(row - 1).getDisbursalDateAgeingCallLogDate());
            oldFinalRemarks.setCellValue(transactionList.get(row - 1).getOldFinalRemarks() == null
            		|| transactionList.get(row - 1).getOldFinalRemarks().equals("") ? "#NA"
            				: transactionList.get(row - 1).getOldFinalRemarks());
            remark.setCellValue(transactionList.get(row - 1).getRemark() == null
            		|| transactionList.get(row - 1).getRemark().equals("") ? "#NA"
            				: transactionList.get(row - 1).getRemark());
            holdReason.setCellValue(transactionList.get(row - 1).getHoldReason() == null
            		|| transactionList.get(row - 1).getHoldReason().equals("") ? "#NA"
            				: transactionList.get(row - 1).getHoldReason());
            holdStatus.setCellValue(transactionList.get(row - 1).getHoldStatus() == null
            		|| transactionList.get(row - 1).getHoldStatus().equals("") ? "#NA"
            				: transactionList.get(row - 1).getHoldStatus());
//            todayHoldStatus.setCellValue(transactionList.get(row - 1).getTodayHoldStatus() == null
//            		|| transactionList.get(row - 1).getTodayHoldStatus().equals("") ? "#NA"
//            				: transactionList.get(row - 1).getTodayHoldStatus());

            receivedDate.setCellStyle(style1);
            mailRecdDateTime.setCellStyle(style1);
            callId.setCellStyle(style1);
            callLogDate.setCellStyle(style1);
            callLogRecvtime.setCellStyle(style1);
            dateAssign.setCellStyle(style1);
            timeAssign.setCellStyle(style1);
            subtype.setCellStyle(style1);
            callSource.setCellStyle(style1);
            callSourceRef.setCellStyle(style1);
            policyNo.setCellStyle(style1);
            applicationNo.setCellStyle(style1);
            prn.setCellStyle(style1);
            mode.setCellStyle(style1);
            prnAuthDate.setCellStyle(style1);
            disbursalDate.setCellStyle(style1);
            finalRemarks.setCellStyle(style1);
            paymentMode.setCellStyle(style1);
            disbursalStatus.setCellStyle(style1);
            tillDate.setCellStyle(style1);
            ageing1.setCellStyle(style1);
            recCallLogDateCallLogDateAgeing.setCellStyle(style1);
            ageing2.setCellStyle(style1);
            disbursalDateAgeingCallLogDate.setCellStyle(style1);
            oldFinalRemarks.setCellStyle(style1);
            remark.setCellStyle(style1);
            holdReason.setCellStyle(style1);
            holdStatus.setCellStyle(style1);
//            todayHoldStatus.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/PBMisAutomation/Output/PBMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/PBMisAutomation/Output/PBMis" + today + ".xlsx";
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

