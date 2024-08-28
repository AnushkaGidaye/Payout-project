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
public class FinopsSPCExportController implements ExportProcessor {
	
	
	@Autowired
	FinopsMisRepo finopsMisRepo;
	
	@Autowired
	FinopsMISRepoImpl finopsMISRepoImpl;

	
	int prorow=0;
	
	DecimalFormat formatter=new DecimalFormat("#,###");

	
	private void subtypePivot(XSSFWorkbook workbook,XSSFSheet sheet) {
		
	
	++prorow;
	
	
	
	

	
	XSSFRow rowHeader01 = sheet.createRow(++prorow);
	XSSFCell headerCell01 = rowHeader01.createCell(0);
	XSSFCell headerCell02 = rowHeader01.createCell(1);
	XSSFCell headerCell03 = rowHeader01.createCell(2);
	XSSFCell headerCell04 = rowHeader01.createCell(3);
	XSSFCell headerCell05 = rowHeader01.createCell(4);
	XSSFCell headerCell06 = rowHeader01.createCell(5);
	XSSFCell headerCell07 = rowHeader01.createCell(6);
	XSSFCell headerCell08 = rowHeader01.createCell(7);
	XSSFCell headerCell09 = rowHeader01.createCell(8);
	XSSFCell headerCell010 = rowHeader01.createCell(9);
	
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


	
		headerCell01.setCellValue("Subtypes");
		headerCell01.setCellStyle(style30);

		headerCell02.setCellValue("> 15 Days");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("15 Days");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("14 Days");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("11-13 Days");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("10 Days");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("9 Days");
		headerCell07.setCellStyle(style30);
		

		headerCell08.setCellValue("8 Days");
		headerCell08.setCellStyle(style30);
		

		headerCell09.setCellValue("7 Days");
		headerCell09.setCellStyle(style30);

		headerCell010.setCellValue("Grand Total");
		headerCell010.setCellStyle(style30);
		
	
		List<FinopsPayoutMisModel> spcSubtypeList=finopsMISRepoImpl.bodSPCMisSub();

	
		
		int OwnLi15 = 0,OwnLi11 = 0,OwnLi7 = 0,OwnLi5 = 0, OwnLi2 = 0, OwnLi = 0;
		String ownRem = "";


		
		List<FinOppsModel> pdOwnLi= new ArrayList<>();
		


		for (int indx = 0; indx < spcSubtypeList.size(); indx++) {

			if (!ownRem.equalsIgnoreCase(spcSubtypeList.get(indx).getSubtype())) {
				if(ownRem!=null && !ownRem.equals("") ) {
					

				   	FinOppsModel ModelC = new FinOppsModel(ownRem,
			       			String.valueOf(OwnLi15), 
			       			String.valueOf(OwnLi11), 
			       			String.valueOf(OwnLi7), 
			       			String.valueOf(OwnLi5), 
			       			String.valueOf(OwnLi2),
			       			String.valueOf(OwnLi),
			       			String.valueOf(OwnLi15 + OwnLi11 + OwnLi7 + OwnLi5 + OwnLi2 + OwnLi));
			       	pdOwnLi.add(ModelC);
	       		
				}


				ownRem = spcSubtypeList.get(indx).getSubtype();
				OwnLi15 = 0;
				OwnLi11 = 0;
				OwnLi7 = 0;
				OwnLi5 = 0;
				OwnLi2 = 0;
				OwnLi = 0;
				
				

			}
			
			
			
			if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("> 15 Days")) {
				OwnLi15 += spcSubtypeList.get(indx).getCount();
			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("11-15 Days")) {
				OwnLi11 += spcSubtypeList.get(indx).getCount();
			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("7-10 Days")) {
				OwnLi7 += spcSubtypeList.get(indx).getCount();
			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("5-6 Days")) {
				OwnLi5 += spcSubtypeList.get(indx).getCount();
			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("2-4 Days")) {
				OwnLi2 += spcSubtypeList.get(indx).getCount();
			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("0-1 Days")) {
				OwnLi += spcSubtypeList.get(indx).getCount();
			}
			
//			System.out.println("Ageing value "+ spcSubtypeList.get(indx).getAssignAging());
			
//			if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("> 15 Days")) {
//				OwnLi15M += spcSubtypeList.get(indx).getCount();
//				
//			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("15 Days")) {
//				OwnLi15 += spcSubtypeList.get(indx).getCount();
//				
//			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("14 Days")) {
//				OwnLi14 += spcSubtypeList.get(indx).getCount();
//			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("11-13 Days")) {
//				OwnLi11 += spcSubtypeList.get(indx).getCount();
//				
//			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("10 Days")) {
//				OwnLi10 += spcSubtypeList.get(indx).getCount();
//			} else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("9 Days")) {
//				OwnLi9 += spcSubtypeList.get(indx).getCount();
//			}else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("8 Days")) {
//				OwnLi8 += spcSubtypeList.get(indx).getCount();
//			}else if (spcSubtypeList.get(indx).getAssignAging().equalsIgnoreCase("7 Days")) {
//				OwnLi7 +=spcSubtypeList.get(indx).getCount();
//			}
		
	}

		


       	FinOppsModel ModelC = new FinOppsModel(ownRem,
       			String.valueOf(OwnLi15), 
       			String.valueOf(OwnLi11), 
       			String.valueOf(OwnLi7), 
       			String.valueOf(OwnLi5), 
       			String.valueOf(OwnLi2),
       			String.valueOf(OwnLi),
       		
       			String.valueOf(OwnLi15 + OwnLi11 + OwnLi7 + OwnLi5 + OwnLi2 + OwnLi));
       	pdOwnLi.add(ModelC);
		
		Collections.sort(pdOwnLi, new Comparator<FinOppsModel>() {
		    @Override
		    public int compare(FinOppsModel a1, FinOppsModel a2) {
		        return Integer.parseInt(a2.getgTotal()) - Integer.parseInt( a1.getgTotal());
		    }
		});
		
		
		
		
		
		for(FinOppsModel model : pdOwnLi) {
			
			XSSFRow rowHeaderpv = sheet.createRow(++prorow);
			XSSFCell headerCellpro = rowHeaderpv.createCell(0);
			XSSFCell headerCellpro2 = rowHeaderpv.createCell(1);
			XSSFCell headerCellpro3 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro4 = rowHeaderpv.createCell(3);
			XSSFCell headerCellpro5 = rowHeaderpv.createCell(4);
			XSSFCell headerCellpro6 = rowHeaderpv.createCell(5);
			XSSFCell headerCellpro7 = rowHeaderpv.createCell(6);
			XSSFCell headerCellpro10 = rowHeaderpv.createCell(7);


			headerCellpro.setCellValue(model.getRegChannelSubType());
			headerCellpro.setCellStyle(style31);

			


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
			
		
			headerCellpro10.setCellValue(formatter.format(Integer.parseInt(model.getgTotal())));
			headerCellpro10.setCellStyle(styleRighAlign);

		}

		
//		int grandTotal15M = 0, grandTotal15 = 0, grandTotal14 = 0, grandTotal11 = 0, grandTotal10 = 0, grandTotal9 = 0, grandTotal8 = 0, grandTotal7 = 0, grandTotalSum = 0;
//	
//		for (FinOppsModel model : pdOwnLi) {
//		    grandTotal15M += Integer.parseInt(model.getB15M());
//		    grandTotal15 += Integer.parseInt(model.getB15());
//		    grandTotal14 += Integer.parseInt(model.getB14());
//		    grandTotal11 += Integer.parseInt(model.getB11_13());
//		    grandTotal10 += Integer.parseInt(model.getB10());
//		    grandTotal9 += Integer.parseInt(model.getB9());
//		    grandTotal8 += Integer.parseInt(model.getB8());
//		    grandTotal7 += Integer.parseInt(model.getB7());
//		    grandTotalSum += Integer.parseInt(model.getgTotal());
//		}
//		
//	
//
//		 // Adding the grand total row
//		    XSSFRow grandTotalRow = sheet.createRow(++prorow);
//		    XSSFCell grandTotalCell1 = grandTotalRow.createCell(0);
//            XSSFCell grandTotalCell2 = grandTotalRow.createCell(1);
//		    XSSFCell grandTotalCell3 = grandTotalRow.createCell(2);
//		    XSSFCell grandTotalCell4 = grandTotalRow.createCell(3);
//		    XSSFCell grandTotalCell5 = grandTotalRow.createCell(4);
//		    XSSFCell grandTotalCell6 = grandTotalRow.createCell(5);
//		    XSSFCell grandTotalCell7 = grandTotalRow.createCell(6);
//		    XSSFCell grandTotalCell8 = grandTotalRow.createCell(7);
//		    XSSFCell grandTotalCell9 = grandTotalRow.createCell(8);
//		    XSSFCell grandTotalCell10 = grandTotalRow.createCell(9);
//
//		    
//		    grandTotalCell1.setCellValue("Grand Total");
//		    grandTotalCell1.setCellStyle(style30);
//
//		  
//
//		    grandTotalCell2.setCellValue(formatter.format(grandTotal15M));
//		    grandTotalCell2.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell3.setCellValue(formatter.format(grandTotal15));
//		    grandTotalCell3.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell4.setCellValue(formatter.format(grandTotal14));
//		    grandTotalCell4.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell5.setCellValue(formatter.format(grandTotal11));
//		    grandTotalCell5.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell6.setCellValue(formatter.format(grandTotal10));
//		    grandTotalCell6.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell7.setCellValue(formatter.format(grandTotal9));
//		    grandTotalCell7.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell8.setCellValue(formatter.format(grandTotal8));
//		    grandTotalCell8.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell9.setCellValue(formatter.format(grandTotal7));
//		    grandTotalCell9.setCellStyle(styleRighAligngt);
//
//		    grandTotalCell10.setCellValue(formatter.format(grandTotalSum));
//		    grandTotalCell10.setCellStyle(styleRighAligngt);
//
//	
	
	}
	
	
	
	
	
	
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate ,HttpSession s) throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Summary");
		
		
		subtypePivot( workbook,sheet);
		
		

		
		XSSFSheet shee1=workbook.createSheet("Data");
		XSSFRow rowHeader=shee1.createRow(0);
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
		
		headerCell2.setCellValue("DateAssign");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CallType");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Owner wise Subtypes ");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Callcategory");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Regulatory TAT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Callid");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Policyno");
		headerCell9.setCellStyle(style);
		
		headerCell10.setCellValue("Owner");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Callsource");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Location1");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("State");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Calldesc");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Custid");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Applicationno");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Callstatus");
		headerCell17.setCellStyle(style);
		
		headerCell18.setCellValue("Todays date");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Recvdby");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Prodcode");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("PD OWNERSHIP");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("OWNERSHIP");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("STANDARD REMARK");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Final REMARK");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Days");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("AGEING1");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Assign days");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Assign Aging");
		headerCell28.setCellStyle(style);


		headerCell29.setCellValue("Reason");
		headerCell29.setCellStyle(style);

	
		List<FinopsPayoutMisModel> transactionList =finopsMisRepo.finopsSPCMis();
		for(int row=1; row <= transactionList.size();row++) {
			
			XSSFRow empDataRow=shee1.createRow(row);
			XSSFCell recvdDate = empDataRow.createCell(0);
			XSSFCell dateAssign=empDataRow.createCell(1);
         	XSSFCell callType = empDataRow.createCell(2);
			XSSFCell subtype = empDataRow.createCell(3);
			XSSFCell ownerWiseSubtypes = empDataRow.createCell(4);
			XSSFCell callCategory = empDataRow.createCell(5);
			XSSFCell regulatoryTAT = empDataRow.createCell(6);
			XSSFCell callId = empDataRow.createCell(7);
			XSSFCell policyNo = empDataRow.createCell(8);
			XSSFCell owner = empDataRow.createCell(9);
			XSSFCell callSource = empDataRow.createCell(10);
			XSSFCell location1 = empDataRow.createCell(11);
			XSSFCell state = empDataRow.createCell(12);
			XSSFCell callDesc = empDataRow.createCell(13);
			XSSFCell custId = empDataRow.createCell(14);
			XSSFCell applicationNo = empDataRow.createCell(15);
			XSSFCell callStatus = empDataRow.createCell(16);
			XSSFCell todaysDate = empDataRow.createCell(17);
			XSSFCell recvdBy = empDataRow.createCell(18);
			XSSFCell prodCode = empDataRow.createCell(19);
			XSSFCell pdOwnership = empDataRow.createCell(20);
			XSSFCell ownership = empDataRow.createCell(21);
			XSSFCell standardRemark = empDataRow.createCell(22);
			XSSFCell finalRemark = empDataRow.createCell(23);
			XSSFCell days = empDataRow.createCell(24);
			XSSFCell ageing1 = empDataRow.createCell(25);
			XSSFCell assignDays = empDataRow.createCell(26);
			XSSFCell assignAging = empDataRow.createCell(27);
            XSSFCell reason = empDataRow.createCell(28);
		

			recvdDate.setCellValue(transactionList.get(row - 1).getRecvdDate() == null || transactionList.get(row - 1).getRecvdDate().equals("") ? "#NA": transactionList.get(row - 1).getRecvdDate());
		    dateAssign.setCellValue(transactionList.get(row-1).getDateAssign() == null || transactionList.get(row - 1).getDateAssign().equals("")? "#NA": transactionList.get(row -1).getDateAssign());
		    callType.setCellValue(transactionList.get(row - 1).getCallType() == null || transactionList.get(row -1).getCallType().equals("")? "#NA": transactionList.get(row-1).getCallType());
		    subtype.setCellValue(transactionList.get(row-1).getSubtype()==null || transactionList.get(row -1).getSubtype().equals(" ")?"#NA": transactionList.get(row -1).getSubtype());
		    ownerWiseSubtypes.setCellValue(transactionList.get(row -1).getOwnerWiseSubtypes()==null || transactionList.get(row-1).getOwnerWiseSubtypes().equals("")?"#NA":transactionList.get(row-1).getOwnerWiseSubtypes());
		    callCategory.setCellValue(transactionList.get(row-1).getCallCategory()==null || transactionList.get(row-1).getCallCategory().equals("")?"#NA":transactionList.get(row-1).getCallCategory());
		    regulatoryTAT.setCellValue(transactionList.get(row-1).getRegulatoryTAT()==null || transactionList.get(row-1).getRegulatoryTAT().equals("")?"#NA":transactionList.get(row-1).getRegulatoryTAT());
		    callId.setCellValue(transactionList.get(row-1).getCallId()==null || transactionList.get(row-1).getCallId().equals("")? "#NA":transactionList.get(row-1).getCallId());
		    policyNo.setCellValue(transactionList.get(row-1).getPolicyNo()==null|| transactionList.get(row-1).getPolicyNo().equals("")?"#NA": transactionList.get(row-1).getPolicyNo());
		   owner.setCellValue(transactionList.get(row-1).getOwner()==null || transactionList.get(row-1).getOwner().equals("")?"#NA":transactionList.get(row-1).getOwner());
		   callSource.setCellValue(transactionList.get(row-1).getCallSource()==null ||transactionList.get(row-1).getCallSource().equals("")?"#NA":transactionList.get(row-1).getCallSource());
		   location1.setCellValue(transactionList.get(row-1).getLocation1()==null || transactionList.get(row-1).getLocation1().equals("")?"#NA":transactionList.get(row-1).getLocation1());
		   state.setCellValue(transactionList.get(row-1).getState()==null || transactionList.get(row-1).getCallSource().equals("")?"#NA":transactionList.get(row-1).getState());
		   callDesc.setCellValue(transactionList.get(row-1).getCallDesc()==null || transactionList.get(row-1).getCallDesc().equals("")?"#NA":transactionList.get(row-1).getCallDesc());
		   custId.setCellValue(transactionList.get(row-1).getCustId()==null || transactionList.get(row-1).getCustId().equals("")?"#NA":transactionList.get(row-1).getCustId());
		   applicationNo.setCellValue(transactionList.get(row-1).getApplicationNo()==null || transactionList.get(row-1).getApplicationNo().equals("")?"#NA" :transactionList.get(row-1).getApplicationNo());
		   callStatus.setCellValue(transactionList.get(row-1).getCallStatus()==null || transactionList.get(row-1).getCallStatus().equals("")?"#NA":transactionList.get(row-1).getCallStatus());
		   todaysDate.setCellValue(transactionList.get(row-1).getTodaysDate()==null || transactionList.get(row-1).getTodaysDate().equals("")?"#NA":transactionList.get(row-1).getTodaysDate());
		   recvdBy.setCellValue(transactionList.get(row-1).getRecvdBy()==null || transactionList.get(row-1).getRecvdBy().equals("")?"#NA":transactionList.get(row-1).getRecvdBy());
		   prodCode.setCellValue(transactionList.get(row-1).getProdCode()==null || transactionList.get(row-1).getProdCode().equals("")?"#NA":transactionList.get(row-1).getProdCode());
		   pdOwnership.setCellValue(transactionList.get(row-1).getPdOwnership()==null || transactionList.get(row-1).getPdOwnership().equals("")?"#NA":transactionList.get(row-1).getPdOwnership());
		   ownership.setCellValue(transactionList.get(row-1).getOwnership()==null || transactionList.get(row-1).getOwnership().equals("")?"#NA":transactionList.get(row-1).getOwnership());
		   standardRemark.setCellValue(transactionList.get(row-1).getStandardRemark()==null || transactionList.get(row-1).getStandardRemark().equals("")?"#NA":transactionList.get(row-1).getStandardRemark());
		   finalRemark.setCellValue(transactionList.get(row-1).getFinalRemark()==null || transactionList.get(row-1).getFinalRemark().equals("")?"#NA":transactionList.get(row-1).getFinalRemark());
		   days.setCellValue(transactionList.get(row-1).getDays()==null || transactionList.get(row-1).getDays().equals("")?"#NA":transactionList.get(row-1).getDays());
		   ageing1.setCellValue(transactionList.get(row-1).getAgeing1()==null || transactionList.get(row-1).getAgeing1().equals("")?"#NA":transactionList.get(row-1).getAgeing1());
		   assignDays.setCellValue(transactionList.get(row-1).getAssignDays()==null || transactionList.get(row-1).getAssignDays().equals("")?"#NA":transactionList.get(row-1).getAssignDays());
		   assignAging.setCellValue(transactionList.get(row-1).getAssignAging()==null || transactionList.get(row-1).getAssignAging().equals("")?"#NA":transactionList.get(row-1).getAssignAging());
		   reason.setCellValue(transactionList.get(row-1).getReason()==null || transactionList.get(row-1).getReason().equals("")?"#NA":transactionList.get(row-1).getReason());
		   
		   recvdDate.setCellStyle(style1);
		   dateAssign.setCellStyle(style1);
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
		   finalRemark.setCellStyle(style1);
		   days.setCellStyle(style1);
		   ageing1.setCellStyle(style1);
		   assignDays.setCellStyle(style1);
		   assignAging.setCellStyle(style1);
		   reason.setCellStyle(style1);

		   
		
		
	}
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsPayoutSPCMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/FinopsMISAutomation/Output/FinopsPayoutSPCMis" + today + ".xlsx";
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
