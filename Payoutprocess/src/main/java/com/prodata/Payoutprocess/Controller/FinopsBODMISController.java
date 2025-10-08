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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.FinOppsModel;
import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;
import com.prodata.Payoutprocess.repo.FinopsMisRepo;
import com.prodata.Payoutprocess.repo.impl.FinopsMISRepoImpl;

@Service
public class FinopsBODMISController implements ExportProcessor {
	
	@Autowired
	FinopsMisRepo finopsMisRepo;
	
	@Autowired
	FinopsMISRepoImpl finopsMISRepoImpl;
	
	
	int prorow=0;
	
	DecimalFormat formatter=new DecimalFormat("#,###");
	
	SimpleDateFormat sdf=new SimpleDateFormat("MMM d,yyyy");
	
	
	
	private void firstBodMis(XSSFWorkbook workbook ,XSSFSheet sheet1) {
		
		String dateStr=sdf.format(new Date());
		
		List<FinopsPayoutMisModel> pdmuCount=finopsMISRepoImpl.bodMisPdmuCount();
		
		
		List<FinopsPayoutMisModel> pdmuList=finopsMISRepoImpl.bodMisPdmuList();
		
		
		List<FinopsPayoutMisModel> pdcCount=finopsMISRepoImpl.bodMisPdcCount();
		
		List<FinopsPayoutMisModel> pdcList=finopsMISRepoImpl.bodMisPdcList();
	 
		prorow=0;
		
		 XSSFRow rowHeader01 = sheet1.createRow(++prorow);
		XSSFCell headerCell1 = rowHeader01.createCell(0);
		
		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
		XSSFCell headerCell2 = rowHeader02.createCell(0);
		XSSFCell headerCell3 = rowHeader02.createCell(1);
//		XSSFCell headerCell4 = rowHeader02.createCell(2);
//		XSSFCell headerCell5 = rowHeader02.createCell(3);
//		XSSFCell headerCell6 = rowHeader02.createCell(4);
//		XSSFCell headerCell7 = rowHeader02.createCell(5);
//		XSSFCell headerCell8 = rowHeader02.createCell(6);
//		XSSFCell headerCell9 = rowHeader02.createCell(7);
		XSSFCell headerCell10 = rowHeader02.createCell(2);
		XSSFCell headerCell11 = rowHeader02.createCell(3);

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


		headerCell1.setCellValue("MIS as on_"+dateStr);
		headerCell1.setCellStyle(style30);

		headerCell2.setCellValue("Ownership");
		headerCell2.setCellStyle(style30);

		

		headerCell3.setCellValue("> 7 Days");
		headerCell3.setCellStyle(style30);

//		headerCell4.setCellValue("15 Days");
//		headerCell4.setCellStyle(style30);
//
//		headerCell5.setCellValue("14 Days");
//		headerCell5.setCellStyle(style30);
//
//		headerCell6.setCellValue("11-13 Days");
//		headerCell6.setCellStyle(style30);
//
//		headerCell7.setCellValue("10 Days");
//		headerCell7.setCellStyle(style30);
//
//		headerCell8.setCellValue("9 Days");
//		headerCell8.setCellStyle(style30);
//		
//
//		headerCell9.setCellValue("8 Days");
//		headerCell9.setCellStyle(style30);
		

		headerCell10.setCellValue("7 Days");
		headerCell10.setCellStyle(style30);

		headerCell11.setCellValue("Grand Total");
		headerCell11.setCellStyle(style30);
		
		
		int pdmuc15M = 0, pdmuc15 = 0, pdmucp14 = 0, pdmucp11 = 0, pdmuc10 = 0, pdmuc9 = 0,pdmuc8=0,pdmuc7=0;
		String remark = "PRODATA";

		
		for (int indx = 0; indx < pdmuCount.size(); indx++) {
			
		if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
			pdmuc15M += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
//			pdmuc15 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("14 Days")) { 
//			pdmucp14 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
//			pdmucp11 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
//			pdmuc10 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
//			pdmuc9 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
//			pdmuc8 +=pdmuCount.get(indx).getCount();
		}else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
			pdmuc7 +=pdmuCount.get(indx).getCount();
		}

		
		}
	
			XSSFRow rowHeaderpdc = sheet1.createRow(++prorow);
			XSSFCell headerCellPdMu1 =rowHeaderpdc.createCell(0);
			XSSFCell headerCellPdMu2 =rowHeaderpdc.createCell(1);
//			XSSFCell headerCellPdMu3 =rowHeaderpdc.createCell(2);
//			XSSFCell headerCellPdMu4 =rowHeaderpdc.createCell(3);
//			XSSFCell headerCellPdMu5 =rowHeaderpdc.createCell(4);
//			XSSFCell headerCellPdMu6 =rowHeaderpdc.createCell(5);
//			XSSFCell headerCellPdMu7 =rowHeaderpdc.createCell(6);
//			XSSFCell headerCellPdMu8 =rowHeaderpdc.createCell(7);
			XSSFCell headerCellPdMu9 =rowHeaderpdc.createCell(2);
			XSSFCell headerCellPdMu10 =rowHeaderpdc.createCell(3);

//			//System.out.println("Ageing value: " + pdmuCount.get(indx).getCount());
//			//System.out.println("Ageing value: " + pdmuCount.get(indx).getBodAging());

			
			headerCellPdMu1.setCellValue(remark);
			headerCellPdMu1.setCellStyle(style32);

			
			headerCellPdMu2.setCellValue(pdmuc15M == 0 ? "" :formatter.format(pdmuc15M));
			headerCellPdMu2.setCellStyle(styleRighAlignICOTH);

//			headerCellPdMu3.setCellValue(pdmuc15 == 0 ? "" : formatter.format(pdmuc15));
//			headerCellPdMu3.setCellStyle(styleRighAlignICOTH);

//			headerCellPdMu4.setCellValue(pdmucp14 == 0 ? "" : formatter.format(pdmucp14));
//			headerCellPdMu4.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu5.setCellValue(pdmucp11 == 0 ? "" :  formatter.format(pdmucp11));
//			headerCellPdMu5.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu6.setCellValue(pdmuc10 == 0 ? "" :formatter.format(pdmuc10));
//			headerCellPdMu6.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu7.setCellValue(pdmuc9 == 0 ? "" : formatter.format(pdmuc9));
//			headerCellPdMu7.setCellStyle(styleRighAlignICOTH);
//			
//			headerCellPdMu8.setCellValue(pdmuc8 == 0 ? "" :formatter.format(pdmuc8));
//			headerCellPdMu8.setCellStyle(styleRighAlignICOTH);
//
			headerCellPdMu9.setCellValue(pdmuc7 == 0 ? "" : formatter.format(pdmuc7));
			headerCellPdMu9.setCellStyle(styleRighAlignICOTH);

			headerCellPdMu10.setCellValue(formatter.format(pdmuc15M + pdmuc15 + pdmucp14 + pdmucp11 + pdmuc10 + pdmuc9 + pdmuc8 + pdmuc7));
			headerCellPdMu10.setCellStyle(styleRighAlignICOTH);
	

		// PdMu ic list 
		
		
		int PdMuLi15M = 0,PdMuLi15 = 0,PdMuLi14 = 0,PdMuLi11 = 0, PdMuLi10 = 0, PdMuLi9 = 0,PdMuLi8=0,PdMuLi7=0;
		String remarkLi = "";

		
		List<FinOppsModel> pdmuLi= new ArrayList<>();
		


		for (int indx = 0; indx < pdmuList.size(); indx++) {

			if (pdmuList.get(indx) != null && !remarkLi.equalsIgnoreCase(pdmuList.get(indx).getPdOwnership())) {
				if((remarkLi!=null && !remarkLi.equals("") )) {
					

	       	FinOppsModel Model = new FinOppsModel(remarkLi,
	       			String.valueOf(PdMuLi15M), 
	       			String.valueOf(PdMuLi15), 
	       			String.valueOf(PdMuLi14), 
	       			String.valueOf(PdMuLi11), 
	       			String.valueOf(PdMuLi10),
	       			String.valueOf(PdMuLi9),
	       			String.valueOf(PdMuLi8),
	       			String.valueOf(PdMuLi7),
	       			String.valueOf(PdMuLi15M + PdMuLi15 + PdMuLi14 + PdMuLi11 + PdMuLi10 + PdMuLi9+PdMuLi8+PdMuLi7));
	       	pdmuLi.add(Model);
	       		
				}
//				System.out.println(" Hold remark " + holdIcList.get(indx).getHold());

				remarkLi = pdmuList.get(indx).getPdOwnership();
				PdMuLi15M = 0;
				PdMuLi15 = 0;
				PdMuLi14 = 0;
				PdMuLi11 = 0;
				PdMuLi10 = 0;
				PdMuLi9 = 0;
				PdMuLi8=0;
				PdMuLi7=0;
				

			}
			
			if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
				PdMuLi15M += pdmuList.get(indx).getCount();
//			} else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
//				PdMuLi15 += pdmuList.get(indx).getCount();
//			} else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("14 Days")) {
//				PdMuLi14 += pdmuList.get(indx).getCount();
//			} else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
//				PdMuLi11 += pdmuList.get(indx).getCount();
//			} else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
//				PdMuLi10 += pdmuList.get(indx).getCount();
//			} else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
//				PdMuLi9 += pdmuList.get(indx).getCount();
//			}else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
//				PdMuLi8 += pdmuList.get(indx).getCount();
			}else if (pdmuList.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
				PdMuLi7 += pdmuList.get(indx).getCount();
			}
		
	}

		

       	FinOppsModel Model = new FinOppsModel(remarkLi,
       			String.valueOf(PdMuLi15M), 
       			String.valueOf(PdMuLi15), 
       			String.valueOf(PdMuLi14), 
       			String.valueOf(PdMuLi11), 
       			String.valueOf(PdMuLi10),
       			String.valueOf(PdMuLi9),
       			String.valueOf(PdMuLi8),
       			String.valueOf(PdMuLi7),
       			String.valueOf(PdMuLi15M + PdMuLi15 + PdMuLi14 + PdMuLi11 + PdMuLi10 + PdMuLi9+PdMuLi8+PdMuLi7));
       	pdmuLi.add(Model);
		
		Collections.sort(pdmuLi, new Comparator<FinOppsModel>() {
		    @Override
		    public int compare(FinOppsModel a1, FinOppsModel a2) {
		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
		    }
		});
		
		
		
		
		
		for(FinOppsModel model : pdmuLi) {
			
			XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
			XSSFCell headerCellpro = rowHeaderpv.createCell(0);
			XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
//			XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
//			XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
//			XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
//			XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
//			XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
//			XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
			XSSFCell headerCellpro8 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro9 = rowHeaderpv.createCell(3);

			headerCellpro.setCellValue(model.getRegChannelSubType());
			headerCellpro.setCellStyle(style31);


			headerCellpro1.setCellValue(model.getB15M().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB15M())));
			headerCellpro1.setCellStyle(styleRighAlign);

//			headerCellpro2.setCellValue(model.getB15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB15())));
//			headerCellpro2.setCellStyle(styleRighAlign);
//
//			headerCellpro3.setCellValue(model.getB14().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB14())));
//			headerCellpro3.setCellStyle(styleRighAlign);
//
//			headerCellpro4.setCellValue(model.getB11_13().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB11_13())));
//			headerCellpro4.setCellStyle(styleRighAlign);
//
//			headerCellpro5.setCellValue(model.getB10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB10())));
//			headerCellpro5.setCellStyle(styleRighAlign);
//
//			headerCellpro6.setCellValue(model.getB9().equals("0") ? "": formatter.format(Integer.parseInt(model.getB9())));
//			headerCellpro6.setCellStyle(styleRighAlign);
//			
//			headerCellpro7.setCellValue(model.getB8().equals("0") ? "": formatter.format(Integer.parseInt(model.getB8())));
//			headerCellpro7.setCellStyle(styleRighAlign);

			headerCellpro8.setCellValue(model.getB7().equals("0") ? "": formatter.format(Integer.parseInt(model.getB7())));
			headerCellpro8.setCellStyle(styleRighAlign);


			headerCellpro9.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
			headerCellpro9.setCellStyle(styleRighAlign);

		}

//============================================================================================================================================================
		
		
		//PRODATA - CHENNA count
		
//		int pdpc15M = 0, pdpc15 = 0, pdpc14 = 0, pdpc11 = 0, pdpc10 = 0, pdpc9 = 0,pdpc8=0,pdpc=0;
//		String remarkpc = "PRODATA - CHENNAI";
//
//		
//		for (int indx = 0; indx < pdcCount.size(); indx++) {
//			
//		if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
//			pdpc15M += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
////			pdpc15 += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("14 Days")) { 
////			pdpc14 += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
////			pdpc11 += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
////			pdpc10 += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
////			pdpc9 += pdcCount.get(indx).getCount();
////		} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
////			pdpc8 +=pdcCount.get(indx).getCount();
//		}else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
//			pdpc +=pdcCount.get(indx).getCount();
//		}
//
//		
//		}
//	
//			XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
//			XSSFCell headerCellPdpc1 = rowHeaderpd.createCell(0);
//			XSSFCell headerCellPdpc2 = rowHeaderpd.createCell(1);
////			XSSFCell headerCellPdpc3 = rowHeaderpd.createCell(2);
////			XSSFCell headerCellPdpc4 = rowHeaderpd.createCell(3);
////			XSSFCell headerCellPdpc5 = rowHeaderpd.createCell(4);
////			XSSFCell headerCellPdpc6 = rowHeaderpd.createCell(5);
////			XSSFCell headerCellPdpc7 = rowHeaderpd.createCell(6);
////			XSSFCell headerCellPdpc8 = rowHeaderpd.createCell(7);
//			XSSFCell headerCellPdpc9 = rowHeaderpd.createCell(2);
//			XSSFCell headerCellPdpc10 = rowHeaderpd.createCell(3);
//
////			//System.out.println("Ageing value: " + pdmuCount.get(indx).getCount());
////			//System.out.println("Ageing value: " + pdmuCount.get(indx).getBodAging());
//
//			
//			headerCellPdpc1.setCellValue(remarkpc);
//			headerCellPdpc1.setCellStyle(style32);
//
//			
//
//			headerCellPdpc2.setCellValue(pdpc15M == 0 ? "" :formatter.format(pdpc15M));
//			headerCellPdpc2.setCellStyle(styleRighAlignICOTH);
//
////			headerCellPdpc3.setCellValue(pdpc15 == 0 ? "" : formatter.format(pdpc15));
////			headerCellPdpc3.setCellStyle(styleRighAlignICOTH);
////
////			headerCellPdpc4.setCellValue(pdpc14 == 0 ? "" : formatter.format(pdpc14));
////			headerCellPdpc4.setCellStyle(styleRighAlignICOTH);
////
////			headerCellPdpc5.setCellValue(pdpc11 == 0 ? "" :  formatter.format(pdpc11));
////			headerCellPdpc5.setCellStyle(styleRighAlignICOTH);
////
////			headerCellPdpc6.setCellValue(pdpc10 == 0 ? "" :formatter.format(pdpc10));
////			headerCellPdpc6.setCellStyle(styleRighAlignICOTH);
////
////			headerCellPdpc7.setCellValue(pdpc9 == 0 ? "" : formatter.format(pdpc9));
////			headerCellPdpc7.setCellStyle(styleRighAlignICOTH);
////			
////			headerCellPdpc8.setCellValue(pdpc8 == 0 ? "" :formatter.format(pdpc8));
////			headerCellPdpc8.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdpc9.setCellValue(pdpc == 0 ? "" : formatter.format(pdpc));
//			headerCellPdpc9.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdpc10.setCellValue(formatter.format(pdpc15M + pdpc15 + pdpc14 + pdpc11 + pdpc10 + pdpc9 + pdpc8 + pdpc));
//			headerCellPdpc10.setCellStyle(styleRighAlignICOTH);
//	
//
//		// Pd Chennai  list 
//		
//		
//		int PdCLi15M = 0,PdCLi15 = 0,PdCLi14 = 0,PdCLi11 = 0, PdCLi10 = 0, PdCLi9 = 0,PdCLi8=0,PdCLi7=0;
//		String remarkCLi = "";
//
//		
//		List<FinOppsModel> pdcLi= new ArrayList<>();
//		
//
//
//		for (int indx = 0; indx < pdcList.size(); indx++) {
//
//			if (pdcList.get(indx) != null && !remarkCLi.equalsIgnoreCase(pdcList.get(indx).getPdOwnership())) {
//				if((remarkCLi!=null && !remarkCLi.equals("") )) {
//					
//
//	       	FinOppsModel ModelC = new FinOppsModel(remarkCLi,
//	       			String.valueOf(PdCLi15M), 
//	       			String.valueOf(PdCLi15), 
//	       			String.valueOf(PdCLi14), 
//	       			String.valueOf(PdCLi11), 
//	       			String.valueOf(PdCLi10),
//	       			String.valueOf(PdCLi9),
//	       			String.valueOf(PdCLi8),
//	       			String.valueOf(PdCLi7),
//	       			String.valueOf(PdCLi15M + PdCLi15 + PdCLi14 + PdCLi11 + PdCLi10 + PdCLi9+PdCLi8+PdCLi7));
//	       	pdcLi.add(ModelC);
//	       		
//				}
////				System.out.println("remarkCLi " + pdcList.get(indx).getPdOwnership());
//
//				remarkCLi = pdcList.get(indx).getPdOwnership();
//				PdCLi15M = 0;
//				PdCLi15 = 0;
//				PdCLi14 = 0;
//				PdCLi11 = 0;
//				PdCLi10 = 0;
//				PdCLi9 = 0;
//				PdCLi8=0;
//				PdCLi7=0;
//				
//
//			}
//			
//			if (pdcList.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
//				PdCLi15M += pdcList.get(indx).getCount();
////			} else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
////				PdCLi15 += pdcList.get(indx).getCount();
////			} else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("14 Days")) {
////				PdCLi14 += pdcList.get(indx).getCount();
////			} else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
////				PdCLi11 += pdcList.get(indx).getCount();
////			} else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
////				PdCLi10 += pdcList.get(indx).getCount();
////			} else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
////				PdCLi9 += pdcList.get(indx).getCount();
////			}else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
////				PdCLi8 += pdcList.get(indx).getCount();
//			}else if (pdcList.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
//				PdCLi7 += pdcList.get(indx).getCount();
//			}
//		
//	}
//
//		
//
//		FinOppsModel ModelC = new FinOppsModel(remarkCLi,
//       			String.valueOf(PdCLi15M), 
//       			String.valueOf(PdCLi15), 
//       			String.valueOf(PdCLi14), 
//       			String.valueOf(PdCLi11), 
//       			String.valueOf(PdCLi10),
//       			String.valueOf(PdCLi9),
//       			String.valueOf(PdCLi8),
//       			String.valueOf(PdCLi7),
//       			String.valueOf(PdCLi15M + PdCLi15 + PdCLi14 + PdCLi11 + PdCLi10 + PdCLi9+PdCLi8+PdCLi7));
//       	pdcLi.add(ModelC);
//		
//		Collections.sort(pdcLi, new Comparator<FinOppsModel>() {
//		    @Override
//		    public int compare(FinOppsModel a1, FinOppsModel a2) {
//		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
//		    }
//		});
//		
//		
//		
//		
//		
//		for(FinOppsModel model : pdcLi) {
//			
//			XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
//			XSSFCell headerCellpro = rowHeaderpv.createCell(0);
//			XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
////			XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
////			XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
////			XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
////			XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
////			XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
////			XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
//			XSSFCell headerCellpro8 = rowHeaderpv.createCell(2);
//			XSSFCell headerCellpro9 = rowHeaderpv.createCell(3);
//
//			headerCellpro.setCellValue(model.getRegChannelSubType());
//			headerCellpro.setCellStyle(style31);
//
//
//			headerCellpro1.setCellValue(model.getB15M().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB15M())));
//			headerCellpro1.setCellStyle(styleRighAlign);
//
////			headerCellpro2.setCellValue(model.getB15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB15())));
////			headerCellpro2.setCellStyle(styleRighAlign);
////
////			headerCellpro3.setCellValue(model.getB14().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB14())));
////			headerCellpro3.setCellStyle(styleRighAlign);
////
////			headerCellpro4.setCellValue(model.getB11_13().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB11_13())));
////			headerCellpro4.setCellStyle(styleRighAlign);
////
////			headerCellpro5.setCellValue(model.getB10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB10())));
////			headerCellpro5.setCellStyle(styleRighAlign);
////
////			headerCellpro6.setCellValue(model.getB9().equals("0") ? "": formatter.format(Integer.parseInt(model.getB9())));
////			headerCellpro6.setCellStyle(styleRighAlign);
////			
////			headerCellpro7.setCellValue(model.getB8().equals("0") ? "": formatter.format(Integer.parseInt(model.getB8())));
////			headerCellpro7.setCellStyle(styleRighAlign);
//
//			headerCellpro8.setCellValue(model.getB7().equals("0") ? "": formatter.format(Integer.parseInt(model.getB7())));
//			headerCellpro8.setCellStyle(styleRighAlign);
//
//
//			headerCellpro9.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
//			headerCellpro9.setCellStyle(styleRighAlign);
//
//		}
//
		
//================================================================================================================================	
		
		// Grand Total
	

		XSSFRow grandTotalRegPenRow = sheet1.createRow(++prorow);
		XSSFCell grandTotalRegPenCell1 = grandTotalRegPenRow.createCell(0);
		XSSFCell grandTotalRegPenCell2 = grandTotalRegPenRow.createCell(1);
//		XSSFCell grandTotalRegPenCell3 = grandTotalRegPenRow.createCell(2);
//		XSSFCell grandTotalRegPenCell4 = grandTotalRegPenRow.createCell(3);
//		XSSFCell grandTotalRegPenCell5 = grandTotalRegPenRow.createCell(4);
//		XSSFCell grandTotalRegPenCell6 = grandTotalRegPenRow.createCell(5);
//		XSSFCell grandTotalRegPenCell7 = grandTotalRegPenRow.createCell(6);
//		XSSFCell grandTotalRegPenCell8 = grandTotalRegPenRow.createCell(7);
		XSSFCell grandTotalRegPenCell9 = grandTotalRegPenRow.createCell(2);
		XSSFCell grandTotalRegPenCell10 = grandTotalRegPenRow.createCell(3);

		grandTotalRegPenCell1.setCellValue("Grand Total");
		grandTotalRegPenCell1.setCellStyle(style30);

		grandTotalRegPenCell2.setCellValue(formatter.format(pdmuc15M));
		grandTotalRegPenCell2.setCellStyle(styleRighAligngt);

//		grandTotalRegPenCell3.setCellValue(formatter.format(pdmuc15 + pdpc15));
//		grandTotalRegPenCell3.setCellStyle(styleRighAligngt);
//
//		grandTotalRegPenCell4.setCellValue(formatter.format(pdmucp14 + pdpc14));
//		grandTotalRegPenCell4.setCellStyle(styleRighAligngt);
//
//		grandTotalRegPenCell5.setCellValue(formatter.format(pdmucp11 + pdpc11));
//		grandTotalRegPenCell5.setCellStyle(styleRighAligngt);
//
//		grandTotalRegPenCell6.setCellValue(formatter.format(pdmuc10 + pdpc10));
//		grandTotalRegPenCell6.setCellStyle(styleRighAligngt);
//
//		grandTotalRegPenCell7.setCellValue(formatter.format(pdmuc9 + pdpc9));
//		grandTotalRegPenCell7.setCellStyle(styleRighAligngt);
//		
//		grandTotalRegPenCell8.setCellValue(formatter.format(pdmuc8 + pdpc8));
//		grandTotalRegPenCell8.setCellStyle(styleRighAligngt);

		grandTotalRegPenCell9.setCellValue(formatter.format(pdmuc7));
		grandTotalRegPenCell9.setCellStyle(styleRighAligngt);


		grandTotalRegPenCell10.setCellValue(formatter.format((pdmuc15M + pdmuc15 + pdmucp14 + pdmucp11 + pdmuc10 + pdmuc9+pdmuc8+pdmuc7)));
		grandTotalRegPenCell10.setCellStyle(styleRighAligngt);



	}

	
     private  void 	secondBodMisTable(XSSFWorkbook workbook,XSSFSheet sheet1){
    	
 		String dateStr=sdf.format(new Date());

    	 ++prorow;
    	 
 		List<FinopsPayoutMisModel> pdmuCount=finopsMISRepoImpl.bodMisPdmuCount();
    	 
 		List<FinopsPayoutMisModel> pdMuSubList=finopsMISRepoImpl.bodMisPdMUSubRem();
 		
		List<FinopsPayoutMisModel> pdcCount=finopsMISRepoImpl.bodMisPdcCount();
		
		List<FinopsPayoutMisModel> pdCcSublist=finopsMISRepoImpl.bodMisPdCheSubRem();

    	 
    	 XSSFRow rowHeader01 = sheet1.createRow(++prorow);
 		XSSFCell headerCell1 = rowHeader01.createCell(0);
 		
 		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
 		XSSFCell headerCell2 = rowHeader02.createCell(0);
 		XSSFCell headerCell3 = rowHeader02.createCell(1);
// 		XSSFCell headerCell4 = rowHeader02.createCell(2);
// 		XSSFCell headerCell5 = rowHeader02.createCell(3);
// 		XSSFCell headerCell6 = rowHeader02.createCell(4);
// 		XSSFCell headerCell7 = rowHeader02.createCell(5);
// 		XSSFCell headerCell8 = rowHeader02.createCell(6);
// 		XSSFCell headerCell9 = rowHeader02.createCell(7);
 		XSSFCell headerCell10 = rowHeader02.createCell(2);
 		XSSFCell headerCell11 = rowHeader02.createCell(3);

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


 		headerCell1.setCellValue("MIS as on_"+dateStr);
 		headerCell1.setCellStyle(style30);

 		headerCell2.setCellValue("Subtypes");
 		headerCell2.setCellStyle(style30);

 		

 		headerCell3.setCellValue("> 7 Days");
 		headerCell3.setCellStyle(style30);

// 		headerCell4.setCellValue("15 Days");
// 		headerCell4.setCellStyle(style30);
//
// 		headerCell5.setCellValue("14 Days");
// 		headerCell5.setCellStyle(style30);
//
// 		headerCell6.setCellValue("11-13 Days");
// 		headerCell6.setCellStyle(style30);
//
// 		headerCell7.setCellValue("10 Days");
// 		headerCell7.setCellStyle(style30);
//
// 		headerCell8.setCellValue("9 Days");
// 		headerCell8.setCellStyle(style30);
// 		
//
// 		headerCell9.setCellValue("8 Days");
// 		headerCell9.setCellStyle(style30);
 		

 		headerCell10.setCellValue("7 Days");
 		headerCell10.setCellStyle(style30);

 		headerCell11.setCellValue("Grand Total");
 		headerCell11.setCellStyle(style30);
 		
 		
 		int pdmuc15M = 0, pdmuc15 = 0, pdmucp14 = 0, pdmucp11 = 0, pdmuc10 = 0, pdmuc9 = 0,pdmuc8=0,pdmuc7=0;
		String remark = "PRODATA";

		
		for (int indx = 0; indx < pdmuCount.size(); indx++) {
			
		if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
			pdmuc15M += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
//			pdmuc15 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("14 Days")) { 
//			pdmucp14 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
//			pdmucp11 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
//			pdmuc10 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
//			pdmuc9 += pdmuCount.get(indx).getCount();
//		} else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
//			pdmuc8 +=pdmuCount.get(indx).getCount();
		}else if (pdmuCount.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
			pdmuc7 +=pdmuCount.get(indx).getCount();
		}

		
		}
	
			XSSFRow rowHeaderpdc = sheet1.createRow(++prorow);
			XSSFCell headerCellPdMu1 =rowHeaderpdc.createCell(0);
			XSSFCell headerCellPdMu2 =rowHeaderpdc.createCell(1);
//			XSSFCell headerCellPdMu3 =rowHeaderpdc.createCell(2);
//			XSSFCell headerCellPdMu4 =rowHeaderpdc.createCell(3);
//			XSSFCell headerCellPdMu5 =rowHeaderpdc.createCell(4);
//			XSSFCell headerCellPdMu6 =rowHeaderpdc.createCell(5);
//			XSSFCell headerCellPdMu7 =rowHeaderpdc.createCell(6);
//			XSSFCell headerCellPdMu8 =rowHeaderpdc.createCell(7);
			XSSFCell headerCellPdMu9 =rowHeaderpdc.createCell(2);
			XSSFCell headerCellPdMu10 =rowHeaderpdc.createCell(3);

//			//System.out.println("Ageing value: " + pdmuCount.get(indx).getCount());
//			//System.out.println("Ageing value: " + pdmuCount.get(indx).getBodAging());

			
			headerCellPdMu1.setCellValue(remark);
			headerCellPdMu1.setCellStyle(style32);

			
			headerCellPdMu2.setCellValue(pdmuc15M == 0 ? "" :formatter.format(pdmuc15M));
			headerCellPdMu2.setCellStyle(styleRighAlignICOTH);

//			headerCellPdMu3.setCellValue(pdmuc15 == 0 ? "" : formatter.format(pdmuc15));
//			headerCellPdMu3.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu4.setCellValue(pdmucp14 == 0 ? "" : formatter.format(pdmucp14));
//			headerCellPdMu4.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu5.setCellValue(pdmucp11 == 0 ? "" :  formatter.format(pdmucp11));
//			headerCellPdMu5.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu6.setCellValue(pdmuc10 == 0 ? "" :formatter.format(pdmuc10));
//			headerCellPdMu6.setCellStyle(styleRighAlignICOTH);
//
//			headerCellPdMu7.setCellValue(pdmuc9 == 0 ? "" : formatter.format(pdmuc9));
//			headerCellPdMu7.setCellStyle(styleRighAlignICOTH);
//			
//			headerCellPdMu8.setCellValue(pdmuc8 == 0 ? "" :formatter.format(pdmuc8));
//			headerCellPdMu8.setCellStyle(styleRighAlignICOTH);

			headerCellPdMu9.setCellValue(pdmuc7 == 0 ? "" : formatter.format(pdmuc7));
			headerCellPdMu9.setCellStyle(styleRighAlignICOTH);

			headerCellPdMu10.setCellValue(formatter.format(pdmuc15M + pdmuc15 + pdmucp14 + pdmucp11 + pdmuc10 + pdmuc9 + pdmuc8 + pdmuc7));
			headerCellPdMu10.setCellStyle(styleRighAlignICOTH);
	

			// PdMu Standard Remark  list 
			
			
			int PdMuSubLi15M = 0,PdMuSubLi15 = 0,PdMuSubLi14 = 0,PdMuSubLi11 = 0, PdMuSubLi10 = 0, PdMuSubLi9 = 0,PdMuSubLi8=0,PdMuSubLi7=0;
			String stdRemarkLi = "";

			
			List<FinOppsModel> pdMuSubLi= new ArrayList<>();
			


			for (int indx = 0; indx < pdMuSubList.size(); indx++) {

				if (pdMuSubList.get(indx) != null && !stdRemarkLi.equalsIgnoreCase(pdMuSubList.get(indx).getStandardRemark())) {
					if((stdRemarkLi!=null && !stdRemarkLi.equals("") )) {
						

		       	FinOppsModel Model = new FinOppsModel(stdRemarkLi,
		       			String.valueOf(PdMuSubLi15M), 
		       			String.valueOf(PdMuSubLi15), 
		       			String.valueOf(PdMuSubLi14), 
		       			String.valueOf(PdMuSubLi11), 
		       			String.valueOf(PdMuSubLi10),
		       			String.valueOf(PdMuSubLi9),
		       			String.valueOf(PdMuSubLi8),
		       			String.valueOf(PdMuSubLi7),
		       			String.valueOf(PdMuSubLi15M + PdMuSubLi15 + PdMuSubLi14 + PdMuSubLi11 + PdMuSubLi10 + PdMuSubLi9+PdMuSubLi8+PdMuSubLi7));
		       	pdMuSubLi.add(Model);
		       		
					}
//					System.out.println(" Hold remark " + holdIcList.get(indx).getHold());

					stdRemarkLi = pdMuSubList.get(indx).getStandardRemark();
					PdMuSubLi15M = 0;
					PdMuSubLi15 = 0;
					PdMuSubLi14 = 0;
					PdMuSubLi11 = 0;
					PdMuSubLi10 = 0;
					PdMuSubLi9 = 0;
					PdMuSubLi8=0;
					PdMuSubLi7=0;
					

				}
				
				if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
					PdMuSubLi15M += pdMuSubList.get(indx).getCount();
//				} else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
//					PdMuSubLi15 += pdMuSubList.get(indx).getCount();
//				} else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("14 Days")) {
//					PdMuSubLi14 += pdMuSubList.get(indx).getCount();
//				} else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
//					PdMuSubLi11 += pdMuSubList.get(indx).getCount();
//				} else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
//					PdMuSubLi10 += pdMuSubList.get(indx).getCount();
//				} else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
//					PdMuSubLi9 += pdMuSubList.get(indx).getCount();
//				}else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
//					PdMuSubLi8 += pdMuSubList.get(indx).getCount();
				}else if (pdMuSubList.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
					PdMuSubLi7 += pdMuSubList.get(indx).getCount();
				}
			
		}

			


	       	FinOppsModel Model = new FinOppsModel(stdRemarkLi,
	       			String.valueOf(PdMuSubLi15M), 
	       			String.valueOf(PdMuSubLi15), 
	       			String.valueOf(PdMuSubLi14), 
	       			String.valueOf(PdMuSubLi11), 
	       			String.valueOf(PdMuSubLi10),
	       			String.valueOf(PdMuSubLi9),
	       			String.valueOf(PdMuSubLi8),
	       			String.valueOf(PdMuSubLi7),
	       			String.valueOf(PdMuSubLi15M + PdMuSubLi15 + PdMuSubLi14 + PdMuSubLi11 + PdMuSubLi10 + PdMuSubLi9+PdMuSubLi8+PdMuSubLi7));
	       	pdMuSubLi.add(Model);
			
			Collections.sort(pdMuSubLi, new Comparator<FinOppsModel>() {
			    @Override
			    public int compare(FinOppsModel a1, FinOppsModel a2) {
			        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
			    }
			});
			
			
			
			
			
			for(FinOppsModel model : pdMuSubLi) {
				
				XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
				XSSFCell headerCellpro = rowHeaderpv.createCell(0);
				XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
//				XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
//				XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
//				XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
//				XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
//				XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
//				XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
				XSSFCell headerCellpro8 = rowHeaderpv.createCell(2);
				XSSFCell headerCellpro9 = rowHeaderpv.createCell(3);

				headerCellpro.setCellValue(model.getRegChannelSubType());
				headerCellpro.setCellStyle(style31);


				headerCellpro1.setCellValue(model.getB15M().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB15M())));
				headerCellpro1.setCellStyle(styleRighAlign);

//				headerCellpro2.setCellValue(model.getB15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB15())));
//				headerCellpro2.setCellStyle(styleRighAlign);
//
//				headerCellpro3.setCellValue(model.getB14().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB14())));
//				headerCellpro3.setCellStyle(styleRighAlign);
//
//				headerCellpro4.setCellValue(model.getB11_13().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB11_13())));
//				headerCellpro4.setCellStyle(styleRighAlign);
//
//				headerCellpro5.setCellValue(model.getB10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB10())));
//				headerCellpro5.setCellStyle(styleRighAlign);
//
//				headerCellpro6.setCellValue(model.getB9().equals("0") ? "": formatter.format(Integer.parseInt(model.getB9())));
//				headerCellpro6.setCellStyle(styleRighAlign);
//				
//				headerCellpro7.setCellValue(model.getB8().equals("0") ? "": formatter.format(Integer.parseInt(model.getB8())));
//				headerCellpro7.setCellStyle(styleRighAlign);

				headerCellpro8.setCellValue(model.getB7().equals("0") ? "": formatter.format(Integer.parseInt(model.getB7())));
				headerCellpro8.setCellStyle(styleRighAlign);


				headerCellpro9.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellpro9.setCellStyle(styleRighAlign);

			}

//===============================================================================================
			//PRODATA - CHENNA Stand Remark count
//			
//			int pdpc15M = 0, pdpc15 = 0, pdpc14 = 0, pdpc11 = 0, pdpc10 = 0, pdpc9 = 0,pdpc8=0,pdpc=0;
//			String remarkpc = "PRODATA - CHENNAI";
//
//			
//			for (int indx = 0; indx < pdcCount.size(); indx++) {
//				
//			if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
//				pdpc15M += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
////				pdpc15 += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("14 Days")) { 
////				pdpc14 += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
////				pdpc11 += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
////				pdpc10 += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
////				pdpc9 += pdcCount.get(indx).getCount();
////			} else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
////				pdpc8 +=pdcCount.get(indx).getCount();
//			}else if (pdcCount.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
//				pdpc +=pdcCount.get(indx).getCount();
//			}
//
//			
//			}
//		
//				XSSFRow rowHeaderpd = sheet1.createRow(++prorow);
//				XSSFCell headerCellPdpc1 = rowHeaderpd.createCell(0);
//				XSSFCell headerCellPdpc2 = rowHeaderpd.createCell(1);
////				XSSFCell headerCellPdpc3 = rowHeaderpd.createCell(2);
////				XSSFCell headerCellPdpc4 = rowHeaderpd.createCell(3);
////				XSSFCell headerCellPdpc5 = rowHeaderpd.createCell(4);
////				XSSFCell headerCellPdpc6 = rowHeaderpd.createCell(5);
////				XSSFCell headerCellPdpc7 = rowHeaderpd.createCell(6);
////				XSSFCell headerCellPdpc8 = rowHeaderpd.createCell(7);
//				XSSFCell headerCellPdpc9 = rowHeaderpd.createCell(2);
//				XSSFCell headerCellPdpc10 = rowHeaderpd.createCell(3);
//
////				//System.out.println("Ageing value: " + pdmuCount.get(indx).getCount());
////				//System.out.println("Ageing value: " + pdmuCount.get(indx).getBodAging());
//
//				
//				headerCellPdpc1.setCellValue(remarkpc);
//				headerCellPdpc1.setCellStyle(style32);
//				 
//				
//				headerCellPdpc2.setCellValue(pdpc15M == 0 ? "" :formatter.format(pdpc15M));
//				headerCellPdpc2.setCellStyle(styleRighAlignICOTH);
//
////				headerCellPdpc3.setCellValue(pdpc15 == 0 ? "" : formatter.format(pdpc15));
////				headerCellPdpc3.setCellStyle(styleRighAlignICOTH);
////
////				headerCellPdpc4.setCellValue(pdpc14 == 0 ? "" : formatter.format(pdpc14));
////				headerCellPdpc4.setCellStyle(styleRighAlignICOTH);
////
////				headerCellPdpc5.setCellValue(pdpc11 == 0 ? "" :  formatter.format(pdpc11));
////				headerCellPdpc5.setCellStyle(styleRighAlignICOTH);
////
////				headerCellPdpc6.setCellValue(pdpc10 == 0 ? "" :formatter.format(pdpc10));
////				headerCellPdpc6.setCellStyle(styleRighAlignICOTH);
////
////				headerCellPdpc7.setCellValue(pdpc9 == 0 ? "" : formatter.format(pdpc9));
////				headerCellPdpc7.setCellStyle(styleRighAlignICOTH);
////				
////				headerCellPdpc8.setCellValue(pdpc8 == 0 ? "" :formatter.format(pdpc8));
////				headerCellPdpc8.setCellStyle(styleRighAlignICOTH);
//
//				headerCellPdpc9.setCellValue(pdpc == 0 ? "" : formatter.format(pdpc));
//				headerCellPdpc9.setCellStyle(styleRighAlignICOTH);
//
//				headerCellPdpc10.setCellValue(formatter.format(pdpc15M + pdpc15 + pdpc14 + pdpc11 + pdpc10 + pdpc9 + pdpc8 + pdpc));
//				headerCellPdpc10.setCellStyle(styleRighAlignICOTH);
//		
//				
//
//				// Pd Chennai  Statandar Reamrk list 
//				
//				
//				int PdCLi15M = 0,PdCLi15 = 0,PdCLi14 = 0,PdCLi11 = 0, PdCLi10 = 0, PdCLi9 = 0,PdCLi8=0,PdCLi7=0;
//				String stdremarkPCLi = "";
//
//				
//				List<FinOppsModel> pdCcSubli= new ArrayList<>();
//				
//
//
//				for (int indx = 0; indx < pdCcSublist.size(); indx++) {
//
//					if (pdCcSublist.get(indx) != null && !stdremarkPCLi.equalsIgnoreCase(pdCcSublist.get(indx).getStandardRemark())) {
//						if((stdremarkPCLi!=null && !stdremarkPCLi.equals("") )) {
//							
//
//			       	FinOppsModel ModelC = new FinOppsModel(stdremarkPCLi,
//			       			String.valueOf(PdCLi15M), 
//			       			String.valueOf(PdCLi15), 
//			       			String.valueOf(PdCLi14), 
//			       			String.valueOf(PdCLi11), 
//			       			String.valueOf(PdCLi10),
//			       			String.valueOf(PdCLi9),
//			       			String.valueOf(PdCLi8),
//			       			String.valueOf(PdCLi7),
//			       			String.valueOf(PdCLi15M + PdCLi15 + PdCLi14 + PdCLi11 + PdCLi10 + PdCLi9+PdCLi8+PdCLi7));
//			       	pdCcSubli.add(ModelC);
//			       		
//						}
////						System.out.println(" Hold remark " + holdIcList.get(indx).getHold());
//
//						stdremarkPCLi = pdCcSublist.get(indx).getStandardRemark();
//						PdCLi15M = 0;
//						PdCLi15 = 0;
//						PdCLi14 = 0;
//						PdCLi11 = 0;
//						PdCLi10 = 0;
//						PdCLi9 = 0;
//						PdCLi8=0;
//						PdCLi7=0;
//						
//
//					}
//					
//					if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
//						PdCLi15M += pdCcSublist.get(indx).getCount();
////					} else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
////						PdCLi15 += pdCcSublist.get(indx).getCount();
////					} else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("14 Days")) {
////						PdCLi14 += pdCcSublist.get(indx).getCount();
////					} else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
////						PdCLi11 += pdCcSublist.get(indx).getCount();
////					} else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
////						PdCLi10 += pdCcSublist.get(indx).getCount();
////					} else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
////						PdCLi9 += pdCcSublist.get(indx).getCount();
////					}else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
////						PdCLi8 += pdCcSublist.get(indx).getCount();
//					}else if (pdCcSublist.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
//						PdCLi7 += pdCcSublist.get(indx).getCount();
//					}
//				
//			}
//
//				
//
//				FinOppsModel ModelC = new FinOppsModel(stdremarkPCLi,
//		       			String.valueOf(PdCLi15M), 
//		       			String.valueOf(PdCLi15), 
//		       			String.valueOf(PdCLi14), 
//		       			String.valueOf(PdCLi11), 
//		       			String.valueOf(PdCLi10),
//		       			String.valueOf(PdCLi9),
//		       			String.valueOf(PdCLi8),
//		       			String.valueOf(PdCLi7),
//		       			String.valueOf(PdCLi15M + PdCLi15 + PdCLi14 + PdCLi11 + PdCLi10 + PdCLi9+PdCLi8+PdCLi7));
//				pdCcSubli.add(ModelC);
//				
//				Collections.sort(pdCcSubli, new Comparator<FinOppsModel>() {
//				    @Override
//				    public int compare(FinOppsModel a1, FinOppsModel a2) {
//				        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
//				    }
//				});
//				
//				
//				
//				
//				
//				for(FinOppsModel model : pdCcSubli) {
//					
//					XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
//					XSSFCell headerCellpro = rowHeaderpv.createCell(0);
//					XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
////					XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
////					XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
////					XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
////					XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
////					XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
////					XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
//					XSSFCell headerCellpro8 = rowHeaderpv.createCell(2);
//					XSSFCell headerCellpro9 = rowHeaderpv.createCell(3);
//
//					headerCellpro.setCellValue(model.getRegChannelSubType());
//					headerCellpro.setCellStyle(style31);
//
//
//					headerCellpro1.setCellValue(model.getB15M().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB15M())));
//					headerCellpro1.setCellStyle(styleRighAlign);
////
////					headerCellpro2.setCellValue(model.getB15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB15())));
////					headerCellpro2.setCellStyle(styleRighAlign);
////
////					headerCellpro3.setCellValue(model.getB14().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB14())));
////					headerCellpro3.setCellStyle(styleRighAlign);
////
////					headerCellpro4.setCellValue(model.getB11_13().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB11_13())));
////					headerCellpro4.setCellStyle(styleRighAlign);
////
////					headerCellpro5.setCellValue(model.getB10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB10())));
////					headerCellpro5.setCellStyle(styleRighAlign);
////
////					headerCellpro6.setCellValue(model.getB9().equals("0") ? "": formatter.format(Integer.parseInt(model.getB9())));
////					headerCellpro6.setCellStyle(styleRighAlign);
////					
////					headerCellpro7.setCellValue(model.getB8().equals("0") ? "": formatter.format(Integer.parseInt(model.getB8())));
////					headerCellpro7.setCellStyle(styleRighAlign);
//
//					headerCellpro8.setCellValue(model.getB7().equals("0") ? "": formatter.format(Integer.parseInt(model.getB7())));
//					headerCellpro8.setCellStyle(styleRighAlign);
//
//
//					headerCellpro9.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
//					headerCellpro9.setCellStyle(styleRighAlign);
//
//				}
//
				//=============================================================================================================
                                   // Grand total

				XSSFRow grandTotalRegPenRow = sheet1.createRow(++prorow);
				XSSFCell grandTotalRegPenCell1 = grandTotalRegPenRow.createCell(0);
				XSSFCell grandTotalRegPenCell2 = grandTotalRegPenRow.createCell(1);
//				XSSFCell grandTotalRegPenCell3 = grandTotalRegPenRow.createCell(2);
//				XSSFCell grandTotalRegPenCell4 = grandTotalRegPenRow.createCell(3);
//				XSSFCell grandTotalRegPenCell5 = grandTotalRegPenRow.createCell(4);
//				XSSFCell grandTotalRegPenCell6 = grandTotalRegPenRow.createCell(5);
//				XSSFCell grandTotalRegPenCell7 = grandTotalRegPenRow.createCell(6);
//				XSSFCell grandTotalRegPenCell8 = grandTotalRegPenRow.createCell(7);
				XSSFCell grandTotalRegPenCell9 = grandTotalRegPenRow.createCell(2);
				XSSFCell grandTotalRegPenCell10 = grandTotalRegPenRow.createCell(3);

				grandTotalRegPenCell1.setCellValue("Grand Total");
				grandTotalRegPenCell1.setCellStyle(style30);

				grandTotalRegPenCell2.setCellValue(formatter.format(pdmuc15M));
				grandTotalRegPenCell2.setCellStyle(styleRighAligngt);

//				grandTotalRegPenCell3.setCellValue(formatter.format(pdmuc15 + pdpc15));
//				grandTotalRegPenCell3.setCellStyle(styleRighAligngt);
//
//				grandTotalRegPenCell4.setCellValue(formatter.format(pdmucp14 + pdpc14));
//				grandTotalRegPenCell4.setCellStyle(styleRighAligngt);
//
//				grandTotalRegPenCell5.setCellValue(formatter.format(pdmucp11 + pdpc11));
//				grandTotalRegPenCell5.setCellStyle(styleRighAligngt);
//
//				grandTotalRegPenCell6.setCellValue(formatter.format(pdmuc10 + pdpc10));
//				grandTotalRegPenCell6.setCellStyle(styleRighAligngt);
//
//				grandTotalRegPenCell7.setCellValue(formatter.format(pdmuc9 + pdpc9));
//				grandTotalRegPenCell7.setCellStyle(styleRighAligngt);
//				
//				grandTotalRegPenCell8.setCellValue(formatter.format(pdmuc8 + pdpc8));
//				grandTotalRegPenCell8.setCellStyle(styleRighAligngt);

				grandTotalRegPenCell9.setCellValue(formatter.format(pdmuc7));
				grandTotalRegPenCell9.setCellStyle(styleRighAligngt);


				grandTotalRegPenCell10.setCellValue(formatter.format((pdmuc15M + pdmuc15 + pdmucp14 + pdmucp11 + pdmuc10 + pdmuc9+pdmuc8+pdmuc7)));
				grandTotalRegPenCell10.setCellStyle(styleRighAligngt);


		


 		

		
	}
     
     
     private void thirdOwnerRem(XSSFWorkbook workbook,XSSFSheet sheet1) {
    	 
    	 
    	 ++prorow;
    		// Pd Chennai  Statandar Reamrk list 
    	 
    	 
 		List<FinopsPayoutMisModel> pdOwnList=finopsMISRepoImpl.bodMisAllOwnerSubtype();

    	 
    	 XSSFRow rowHeader01 = sheet1.createRow(++prorow);
 		XSSFCell headerCell1 = rowHeader01.createCell(0);
 		
 		XSSFRow rowHeader02 = sheet1.createRow(++prorow);
 		XSSFCell headerCell2 = rowHeader02.createCell(0);
 		XSSFCell headerCell3 = rowHeader02.createCell(1);
 		XSSFCell headerCell4 = rowHeader02.createCell(2);
// 		XSSFCell headerCell5 = rowHeader02.createCell(3);
// 		XSSFCell headerCell6 = rowHeader02.createCell(4);
// 		XSSFCell headerCell7 = rowHeader02.createCell(5);
// 		XSSFCell headerCell8 = rowHeader02.createCell(6);
// 		XSSFCell headerCell9 = rowHeader02.createCell(7);
// 		XSSFCell headerCell10 = rowHeader02.createCell(8);
 		XSSFCell headerCell11 = rowHeader02.createCell(3);
 		XSSFCell headerCell12 = rowHeader02.createCell(4);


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


 		headerCell1.setCellValue("Ownership");
 		headerCell1.setCellStyle(style30);

 		headerCell2.setCellValue("Subtypes");
 		headerCell2.setCellStyle(style30);

 		headerCell3.setCellValue(" ");
 		headerCell3.setCellStyle(style30);

 		

 		headerCell4.setCellValue("> 7 Days");
 		headerCell4.setCellStyle(style30);

// 		headerCell5.setCellValue("15 Days");
// 		headerCell5.setCellStyle(style30);
//
// 		headerCell6.setCellValue("14 Days");
// 		headerCell6.setCellStyle(style30);
//
// 		headerCell7.setCellValue("11-13 Days");
// 		headerCell7.setCellStyle(style30);
//
// 		headerCell8.setCellValue("10 Days");
// 		headerCell8.setCellStyle(style30);
//
// 		headerCell9.setCellValue("9 Days");
// 		headerCell9.setCellStyle(style30);
// 		
//
// 		headerCell10.setCellValue("8 Days");
// 		headerCell10.setCellStyle(style30);
// 		

 		headerCell11.setCellValue("7 Days");
 		headerCell11.setCellStyle(style30);

 		headerCell12.setCellValue("Grand Total");
 		headerCell12.setCellStyle(style30);
 		

			
			
			int OwnLi15M = 0,OwnLi15 = 0,OwnLi14 = 0,OwnLi11 = 0, OwnLi10 = 0, OwnLi9 = 0,OwnLi8=0,OwnLi7=0;
			String ownRem = "";
			String pdownership="";

			
			List<FinOppsModel> pdOwnLi= new ArrayList<>();
			


			for (int indx = 0; indx < pdOwnList.size(); indx++) {

				if (pdOwnList.get(indx) != null && !ownRem.equalsIgnoreCase(pdOwnList.get(indx).getOwnerWiseSubtypes())) {
					if((ownRem!=null && !ownRem.equals("") )) {
						

					   	FinOppsModel ModelC = new FinOppsModel(ownRem,pdownership,
				       			String.valueOf(OwnLi15M), 
				       			String.valueOf(OwnLi15), 
				       			String.valueOf(OwnLi14), 
				       			String.valueOf(OwnLi11), 
				       			String.valueOf(OwnLi10),
				       			String.valueOf(OwnLi9),
				       			String.valueOf(OwnLi8),
				       			String.valueOf(OwnLi7),
				       			String.valueOf(OwnLi15M + OwnLi15 + OwnLi14 + OwnLi11 + OwnLi10 + OwnLi9+OwnLi8+OwnLi7));
				       	pdOwnLi.add(ModelC);
		       		
					}
//					System.out.println(" Hold remark " + holdIcList.get(indx).getHold());

					ownRem = pdOwnList.get(indx).getOwnerWiseSubtypes();
					pdownership=pdOwnList.get(indx).getPdOwnership();
					OwnLi15M = 0;
					OwnLi15 = 0;
					OwnLi14 = 0;
					OwnLi11 = 0;
					OwnLi10 = 0;
					OwnLi9 = 0;
					OwnLi8=0;
					OwnLi7=0;
					

				}
				
				if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("> 7 Days")) {
					OwnLi15M += pdOwnList.get(indx).getCount();
//				} else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("15 Days")) {
//					OwnLi15 += pdOwnList.get(indx).getCount();
//				} else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("14 Days")) {
//					OwnLi14 += pdOwnList.get(indx).getCount();
//				} else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("11-13 Days")) {
//					OwnLi11 += pdOwnList.get(indx).getCount();
//				} else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("10 Days")) {
//					OwnLi10 += pdOwnList.get(indx).getCount();
//				} else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("9 Days")) {
//					OwnLi9 += pdOwnList.get(indx).getCount();
//				}else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("8 Days")) {
//					OwnLi8 += pdOwnList.get(indx).getCount();
				}else if (pdOwnList.get(indx).getBodAging().equalsIgnoreCase("7 Days")) {
					OwnLi7 += pdOwnList.get(indx).getCount();
				}
			
		}

			


	       	FinOppsModel ModelC = new FinOppsModel(ownRem,pdownership,
	       			String.valueOf(OwnLi15M), 
	       			String.valueOf(OwnLi15), 
	       			String.valueOf(OwnLi14), 
	       			String.valueOf(OwnLi11), 
	       			String.valueOf(OwnLi10),
	       			String.valueOf(OwnLi9),
	       			String.valueOf(OwnLi8),
	       			String.valueOf(OwnLi7),
	       			String.valueOf(OwnLi15M + OwnLi15 + OwnLi14 + OwnLi11 + OwnLi10 + OwnLi9+OwnLi8+OwnLi7));
	       	pdOwnLi.add(ModelC);
			
			Collections.sort(pdOwnLi, new Comparator<FinOppsModel>() {
			    @Override
			    public int compare(FinOppsModel a1, FinOppsModel a2) {
			        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
			    }
			});
			
			
			
			
			
			for(FinOppsModel model : pdOwnLi) {
				
				XSSFRow rowHeaderpv = sheet1.createRow(++prorow);
				XSSFCell headerCellpro = rowHeaderpv.createCell(0);
				XSSFCell headerCellpro1 = rowHeaderpv.createCell(1);
				XSSFCell headerCellpro2 = rowHeaderpv.createCell(2);
//				XSSFCell headerCellpro3 = rowHeaderpv.createCell(3);
//				XSSFCell headerCellpro4 = rowHeaderpv.createCell(4);
//				XSSFCell headerCellpro5 = rowHeaderpv.createCell(5);
//				XSSFCell headerCellpro6 = rowHeaderpv.createCell(6);
//				XSSFCell headerCellpro7 = rowHeaderpv.createCell(7);
//				XSSFCell headerCellpro8 = rowHeaderpv.createCell(8);
				XSSFCell headerCellpro9 = rowHeaderpv.createCell(3);
				XSSFCell headerCellpro10 = rowHeaderpv.createCell(4);


				headerCellpro.setCellValue(model.getRegChannelSubType());
				headerCellpro.setCellStyle(style31);

				

				headerCellpro1.setCellValue(model.getPdownership());
				headerCellpro1.setCellStyle(style31);


				headerCellpro2.setCellValue(model.getB15M().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB15M())));
				headerCellpro2.setCellStyle(styleRighAlign);

//				headerCellpro3.setCellValue(model.getB15().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB15())));
//				headerCellpro3.setCellStyle(styleRighAlign);
//
//				headerCellpro4.setCellValue(model.getB14().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB14())));
//				headerCellpro4.setCellStyle(styleRighAlign);
//
//				headerCellpro5.setCellValue(model.getB11_13().equals("0") ? "" :formatter.format(Integer.parseInt(model.getB11_13())));
//				headerCellpro5.setCellStyle(styleRighAlign);
//
//				headerCellpro6.setCellValue(model.getB10().equals("0") ? "" : formatter.format(Integer.parseInt(model.getB10())));
//				headerCellpro6.setCellStyle(styleRighAlign);
//
//				headerCellpro7.setCellValue(model.getB9().equals("0") ? "": formatter.format(Integer.parseInt(model.getB9())));
//				headerCellpro7.setCellStyle(styleRighAlign);
//				
//				headerCellpro8.setCellValue(model.getB8().equals("0") ? "": formatter.format(Integer.parseInt(model.getB8())));
//				headerCellpro8.setCellStyle(styleRighAlign);

				headerCellpro9.setCellValue(model.getB7().equals("0") ? "": formatter.format(Integer.parseInt(model.getB7())));
				headerCellpro9.setCellStyle(styleRighAlign);


				headerCellpro10.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
				headerCellpro10.setCellStyle(styleRighAlign);

			}

			
			int grandTotal15M = 0, grandTotal15 = 0, grandTotal14 = 0, grandTotal11 = 0, grandTotal10 = 0, grandTotal9 = 0, grandTotal8 = 0, grandTotal7 = 0, grandTotalSum = 0;
		
			for (FinOppsModel model : pdOwnLi) {
			    grandTotal15M += Integer.parseInt(model.getB15M());
//			    grandTotal15 += Integer.parseInt(model.getB15());
//			    grandTotal14 += Integer.parseInt(model.getB14());
//			    grandTotal11 += Integer.parseInt(model.getB11_13());
//			    grandTotal10 += Integer.parseInt(model.getB10());
//			    grandTotal9 += Integer.parseInt(model.getB9());
//			    grandTotal8 += Integer.parseInt(model.getB8());
			    grandTotal7 += Integer.parseInt(model.getB7());
			    grandTotalSum += Integer.parseInt(model.getgTotal());
			}
			
		

			 // Adding the grand total row
			    XSSFRow grandTotalRow = sheet1.createRow(++prorow);
			    XSSFCell grandTotalCell1 = grandTotalRow.createCell(0);
			    XSSFCell grandTotalCell11 = grandTotalRow.createCell(1);
                XSSFCell grandTotalCell2 = grandTotalRow.createCell(2);
//			    XSSFCell grandTotalCell3 = grandTotalRow.createCell(3);
//			    XSSFCell grandTotalCell4 = grandTotalRow.createCell(4);
//			    XSSFCell grandTotalCell5 = grandTotalRow.createCell(5);
//			    XSSFCell grandTotalCell6 = grandTotalRow.createCell(6);
//			    XSSFCell grandTotalCell7 = grandTotalRow.createCell(7);
//			    XSSFCell grandTotalCell8 = grandTotalRow.createCell(8);
			    XSSFCell grandTotalCell9 = grandTotalRow.createCell(3);
			    XSSFCell grandTotalCell10 = grandTotalRow.createCell(4);

			    
			    grandTotalCell1.setCellValue("Grand Total");
			    grandTotalCell1.setCellStyle(style30);

			    grandTotalCell11.setCellValue("");
			    grandTotalCell11.setCellStyle(styleRighAligngt);

			    grandTotalCell2.setCellValue(formatter.format(grandTotal15M));
			    grandTotalCell2.setCellStyle(styleRighAligngt);

//			    grandTotalCell3.setCellValue(formatter.format(grandTotal15));
//			    grandTotalCell3.setCellStyle(styleRighAligngt);
//
//			    grandTotalCell4.setCellValue(formatter.format(grandTotal14));
//			    grandTotalCell4.setCellStyle(styleRighAligngt);
//
//			    grandTotalCell5.setCellValue(formatter.format(grandTotal11));
//			    grandTotalCell5.setCellStyle(styleRighAligngt);
//
//			    grandTotalCell6.setCellValue(formatter.format(grandTotal10));
//			    grandTotalCell6.setCellStyle(styleRighAligngt);
//
//			    grandTotalCell7.setCellValue(formatter.format(grandTotal9));
//			    grandTotalCell7.setCellStyle(styleRighAligngt);
//
//			    grandTotalCell8.setCellValue(formatter.format(grandTotal8));
//			    grandTotalCell8.setCellStyle(styleRighAligngt);

			    grandTotalCell9.setCellValue(formatter.format(grandTotal7));
			    grandTotalCell9.setCellStyle(styleRighAligngt);

			    grandTotalCell10.setCellValue(formatter.format(grandTotalSum));
			    grandTotalCell10.setCellStyle(styleRighAligngt);
			}
		





    	 
    	 


	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet1=workbook.createSheet("Summary");
		
		firstBodMis(workbook,sheet1);
		
		secondBodMisTable(workbook, sheet1);
		
		thirdOwnerRem(workbook, sheet1);
		
		
		
		
	    XSSFSheet sheet = workbook.createSheet("Data");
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

		headerCell17.setCellValue("Todays date");
		headerCell17.setCellStyle(style);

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

		headerCell31.setCellValue("Channel Description 9");
		headerCell31.setCellStyle(style);

		List<FinopsPayoutMisModel> transactionList = finopsMisRepo.finopsBodMis();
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
			XSSFCell owner = empDataRow.createCell(8);
			XSSFCell callSource = empDataRow.createCell(9);
			XSSFCell location1 = empDataRow.createCell(10);
			XSSFCell state = empDataRow.createCell(11);
			XSSFCell callDesc = empDataRow.createCell(12);
			XSSFCell custId = empDataRow.createCell(13);
			XSSFCell applicationNo = empDataRow.createCell(14);
			XSSFCell callStatus = empDataRow.createCell(15);
			XSSFCell todaysDate = empDataRow.createCell(16);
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

			todaysDate.setCellValue(transactionList.get(row - 1).getTodaysDate() == null
					|| transactionList.get(row - 1).getTodaysDate().equals("") ? "#NA"
							: transactionList.get(row - 1).getTodaysDate());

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
			owner.setCellStyle(style1);
			callSource.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			custId.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			callStatus.setCellStyle(style1);
			todaysDate.setCellStyle(style1);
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
            channelDescription9.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsPayoutBODMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsPayoutBODMis" + today + ".xlsx";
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

