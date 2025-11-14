package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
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

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.TofHoldModel;
import com.prodata.Payoutprocess.model.TofModel;

@Service
public class TofHoldExportCont implements Exportprocess {
	

	@Autowired
	TOFExportService tofexportservice;
	

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		
		
		XSSFSheet sheet = workbook.createSheet("Hold Data");
		XSSFRow rowHeader1 = sheet.createRow(0);
		XSSFCell headerCell25 = rowHeader1.createCell(0);
		XSSFCell headerCell26 = rowHeader1.createCell(1);
		XSSFCell headerCell27 = rowHeader1.createCell(2);
		XSSFCell headerCell28 = rowHeader1.createCell(3);
		XSSFCell headerCell29 = rowHeader1.createCell(4);
		XSSFCell headerCell30 = rowHeader1.createCell(5);
		XSSFCell headerCell31 = rowHeader1.createCell(6);
		XSSFCell headerCell32 = rowHeader1.createCell(7);
		XSSFCell headerCell33 = rowHeader1.createCell(8);
		XSSFCell headerCell34 = rowHeader1.createCell(9);
		XSSFCell headerCell35 = rowHeader1.createCell(10);
		XSSFCell headerCell36 = rowHeader1.createCell(11);
		XSSFCell headerCell37 = rowHeader1.createCell(12);
		



		XSSFFont font10 = workbook.createFont();
		font10.setFontName("Mulish SemiBold");
		font10.setFontHeightInPoints((short) 11);
		font10.setBold(false);

		XSSFFont font11 = workbook.createFont();
		font11.setFontName("Mulish SemiBold");
		font11.setColor(IndexedColors.WHITE.getIndex());
		font11.setBold(true);
		font11.setFontHeightInPoints((short) 11);

//		DataFormat fmt5 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt5.getFormat("@"));

		XSSFCellStyle style10 = workbook.createCellStyle();
		style10.setFont(font11);
//		style10.setDataFormat(fmt5.getFormat("@"));
		style10.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style10.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style10.setBorderTop(BorderStyle.THIN);
		style10.setBorderBottom(BorderStyle.THIN);
		style10.setBorderRight(BorderStyle.THIN);
		style10.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style11 = workbook.createCellStyle();
		style11.setFont(font10);
//		style11.setDataFormat(fmt5.getFormat("@"));
		style11.setBorderTop(BorderStyle.THIN);
		style11.setBorderBottom(BorderStyle.THIN);
		style11.setBorderRight(BorderStyle.THIN);
		style11.setBorderLeft(BorderStyle.THIN);

		headerCell25.setCellValue("CONTRACT_NO");
		headerCell25.setCellStyle(style10);

		headerCell26.setCellValue("TOF Call ID");
		headerCell26.setCellStyle(style10);

		headerCell27.setCellValue("CALL_ID");
		headerCell27.setCellStyle(style10);

		headerCell28.setCellValue("Hold Date");
		headerCell28.setCellStyle(style10);

		headerCell29.setCellValue("Till Date");
		headerCell29.setCellStyle(style10);

		headerCell30.setCellValue("Ageing");
		headerCell30.setCellStyle(style10);

		headerCell31.setCellValue("SOURCE");
		headerCell31.setCellStyle(style10);

		headerCell32.setCellValue("CALLTYPE");
		headerCell32.setCellStyle(style10);

		headerCell33.setCellValue("SUBTYPE");
		headerCell33.setCellStyle(style10);

		headerCell34.setCellValue("RECVDBY");
		headerCell34.setCellStyle(style10);

		headerCell35.setCellValue("CALLDESC");
		headerCell35.setCellStyle(style10);

		headerCell36.setCellValue("Ownership");
		headerCell36.setCellStyle(style10);

		headerCell37.setCellValue("Department");
		headerCell37.setCellStyle(style10);

	

		List<TofHoldModel> transactionList1 = tofexportservice.tofHoldExport(startdate, enddate);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell tofCallId = empDataRow.createCell(1);
			XSSFCell callId = empDataRow.createCell(2);
			XSSFCell holdDate = empDataRow.createCell(3);
			XSSFCell tillDate = empDataRow.createCell(4);
			XSSFCell ageing = empDataRow.createCell(5);
			XSSFCell source = empDataRow.createCell(6);
			XSSFCell callType = empDataRow.createCell(7);
			XSSFCell subType = empDataRow.createCell(8);
			XSSFCell recvBy = empDataRow.createCell(9);
			XSSFCell callDesc = empDataRow.createCell(10);
			XSSFCell ownership = empDataRow.createCell(11);
			XSSFCell department = empDataRow.createCell(12);
			
		

			contractNo.setCellValue(transactionList1.get(row - 1).getContractNo());
			tofCallId.setCellValue(transactionList1.get(row - 1).getTofCallId());
			callId.setCellValue(transactionList1.get(row - 1).getCallId());
			holdDate.setCellValue(transactionList1.get(row - 1).getHoldDate());
			tillDate.setCellValue(transactionList1.get(row - 1).getTillDate());
			ageing.setCellValue(transactionList1.get(row - 1).getAgeing());
			source.setCellValue(transactionList1.get(row - 1).getSource());
			callType.setCellValue(transactionList1.get(row - 1).getCallType());
			subType.setCellValue(transactionList1.get(row - 1).getSubType());
			recvBy.setCellValue(transactionList1.get(row - 1).getRecvBy());
			callDesc.setCellValue(transactionList1.get(row - 1).getCallDesc());
			ownership.setCellValue(transactionList1.get(row - 1).getOwnership());
			department.setCellValue(transactionList1.get(row - 1).getDepartment());
			

			contractNo.setCellStyle(style11);
			tofCallId.setCellStyle(style11);
			callId.setCellStyle(style11);
			holdDate.setCellStyle(style11);
			tillDate.setCellStyle(style11);
			ageing.setCellStyle(style11);
			source.setCellStyle(style11);
			callType.setCellStyle(style11);
			subType.setCellStyle(style11);
			recvBy.setCellStyle(style11);
			callDesc.setCellStyle(style11);
			ownership.setCellStyle(style11);
			department.setCellStyle(style11);
			
		}

		
		
		
		XSSFSheet sheet2 = workbook.createSheet("DOR");
		XSSFRow rowHeader2 = sheet2.createRow(0);
		XSSFCell headerCell106 = rowHeader2.createCell(0);
		XSSFCell headerCell107 = rowHeader2.createCell(1);
		XSSFCell headerCell108 = rowHeader2.createCell(2);
		XSSFCell headerCell109 = rowHeader2.createCell(3);
		XSSFCell headerCell110 = rowHeader2.createCell(4);
		XSSFCell headerCell111 = rowHeader2.createCell(5);
		XSSFCell headerCell112 = rowHeader2.createCell(6);
		XSSFCell headerCell113 = rowHeader2.createCell(7);
		



		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style20 = workbook.createCellStyle();
		style20.setFont(font31);
//		style20.setDataFormat(fmt21.getFormat("@"));
		style20.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style20.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style20.setBorderTop(BorderStyle.THIN);
		style20.setBorderBottom(BorderStyle.THIN);
		style20.setBorderRight(BorderStyle.THIN);
		style20.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style21 = workbook.createCellStyle();
		style21.setFont(font30);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style21.setBorderTop(BorderStyle.THIN);
		style21.setBorderBottom(BorderStyle.THIN);
		style21.setBorderRight(BorderStyle.THIN);
		style21.setBorderLeft(BorderStyle.THIN);
		
		
		
		headerCell106.setCellValue("Callid");
		headerCell106.setCellStyle(style20);

		headerCell107.setCellValue("Policyno");
		headerCell107.setCellStyle(style20);

		headerCell108.setCellValue("SOURCE");
		headerCell108.setCellStyle(style20);

		headerCell109.setCellValue("Department");
		headerCell109.setCellStyle(style20);

		headerCell110.setCellValue("SUBTYPE");
		headerCell110.setCellStyle(style20);

		headerCell111.setCellValue("CALL_ID");
		headerCell111.setCellStyle(style20);

		headerCell112.setCellValue("Status");
		headerCell112.setCellStyle(style20);

		headerCell113.setCellValue("Remark");
		headerCell113.setCellStyle(style20);

	
	
			List<TofHoldModel> transactionList2 = tofexportservice.tofHoldDORExport(startdate, enddate);
			for (int row = 1; row <= transactionList2.size(); row++) {
				XSSFRow empDataRow = sheet2.createRow(row);
		
			XSSFCell callidTof = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell source = empDataRow.createCell(2);
			XSSFCell department = empDataRow.createCell(3);
			XSSFCell subtype = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell status = empDataRow.createCell(6);
			XSSFCell remark = empDataRow.createCell(7);
			
		

			callidTof.setCellValue(transactionList2.get(row - 1).getTofCallId());
			policyno.setCellValue(transactionList2.get(row - 1).getContractNo());
			source.setCellValue(transactionList2.get(row - 1).getSource());
			department.setCellValue(transactionList2.get(row - 1).getDepartment());
			subtype.setCellValue(transactionList2.get(row - 1).getSubType());
			callid.setCellValue(transactionList2.get(row - 1).getCallId());
			status.setCellValue(transactionList2.get(row - 1).getStatus());
			remark.setCellValue(transactionList2.get(row - 1).getRemark());
			
			

			callidTof.setCellStyle(style11);
			policyno.setCellStyle(style11);
			source.setCellStyle(style11);
			department.setCellStyle(style11);
			subtype.setCellStyle(style11);
			callid.setCellStyle(style11);
			status.setCellStyle(style11);
			remark.setCellStyle(style11);
			
			


		}




		XSSFSheet sheet3 = workbook.createSheet("Hold");
		XSSFRow rowHeader3 = sheet3.createRow(0);
		XSSFCell headerCell187 = rowHeader3.createCell(0);
		XSSFCell headerCell188 = rowHeader3.createCell(1);
		XSSFCell headerCell189 = rowHeader3.createCell(2);
		XSSFCell headerCell190 = rowHeader3.createCell(3);
		XSSFCell headerCell191 = rowHeader3.createCell(4);
		XSSFCell headerCell192 = rowHeader3.createCell(5);
		XSSFCell headerCell193 = rowHeader3.createCell(6);
		XSSFCell headerCell194 = rowHeader3.createCell(7);
		





		XSSFFont font40 = workbook.createFont();
		font40.setFontName("Mulish SemiBold");
		font40.setFontHeightInPoints((short) 11);
		font40.setBold(false);

		XSSFFont font41 = workbook.createFont();
		font41.setFontName("Mulish SemiBold");
		font41.setColor(IndexedColors.WHITE.getIndex());
		font41.setBold(true);
		font41.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style40 = workbook.createCellStyle();
		style40.setFont(font41);
//		style40.setDataFormat(fmt21.getFormat("@"));
		style40.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style40.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style40.setBorderTop(BorderStyle.THIN);
		style40.setBorderBottom(BorderStyle.THIN);
		style40.setBorderRight(BorderStyle.THIN);
		style20.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style41 = workbook.createCellStyle();
		style41.setFont(font40);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style41.setBorderTop(BorderStyle.THIN);
		style41.setBorderBottom(BorderStyle.THIN);
		style41.setBorderRight(BorderStyle.THIN);
		style41.setBorderLeft(BorderStyle.THIN);
		
		
		headerCell187.setCellValue("Callid");
		headerCell187.setCellStyle(style20);

		headerCell188.setCellValue("Policyno");
		headerCell188.setCellStyle(style20);

		headerCell189.setCellValue("SOURCE");
		headerCell189.setCellStyle(style20);

		headerCell190.setCellValue("Department");
		headerCell190.setCellStyle(style20);

		headerCell191.setCellValue("SUBTYPE");
		headerCell191.setCellStyle(style20);

		headerCell192.setCellValue("CALL_ID");
		headerCell192.setCellStyle(style20);

		headerCell193.setCellValue("Status");
		headerCell193.setCellStyle(style20);


		headerCell194.setCellValue("Remark");
		headerCell194.setCellStyle(style20);


				

			List<TofHoldModel> transactionList3 = tofexportservice.tofHoldHoldExport(startdate, enddate);
			for (int row = 1; row <= transactionList3.size(); row++) {
				XSSFRow empDataRow = sheet3.createRow(row);
				
				
				XSSFCell callidTof = empDataRow.createCell(0);
				XSSFCell policyno = empDataRow.createCell(1);
				XSSFCell source = empDataRow.createCell(2);
				XSSFCell department = empDataRow.createCell(3);
				XSSFCell subtype = empDataRow.createCell(4);
				XSSFCell callid = empDataRow.createCell(5);
				XSSFCell status = empDataRow.createCell(6);
				XSSFCell remark = empDataRow.createCell(7);
				
			

				callidTof.setCellValue(transactionList3.get(row - 1).getTofCallId());
				policyno.setCellValue(transactionList3.get(row - 1).getContractNo());
				source.setCellValue(transactionList3.get(row - 1).getSource());
				department.setCellValue(transactionList3.get(row - 1).getDepartment());
				subtype.setCellValue(transactionList3.get(row - 1).getSubType());
				callid.setCellValue(transactionList3.get(row - 1).getCallId());
				status.setCellValue(transactionList3.get(row - 1).getStatus());
				remark.setCellValue(transactionList3.get(row - 1).getRemark());
				
				

				callidTof.setCellStyle(style11);
				policyno.setCellStyle(style11);
				source.setCellStyle(style11);
				department.setCellStyle(style11);
				subtype.setCellStyle(style11);
				callid.setCellStyle(style11);
				status.setCellStyle(style11);
				remark.setCellStyle(style11);
				

		

		
			

		

		}

		XSSFSheet sheet4 = workbook.createSheet("PAN Updation");
		XSSFRow rowHeader4 = sheet4.createRow(0);
		
		
		
		XSSFCell headerCell268 = rowHeader4.createCell(0);
		XSSFCell headerCell269 = rowHeader4.createCell(1);
		XSSFCell headerCell270 = rowHeader4.createCell(2);
		XSSFCell headerCell271 = rowHeader4.createCell(3);
		XSSFCell headerCell272 = rowHeader4.createCell(4);
		XSSFCell headerCell273 = rowHeader4.createCell(5);
		XSSFCell headerCell274 = rowHeader4.createCell(6);
		XSSFCell headerCell275 = rowHeader4.createCell(7);
				


		XSSFFont font20 = workbook.createFont();
		font20.setFontName("Mulish SemiBold");
		font20.setFontHeightInPoints((short) 11);
		font20.setBold(false);

		XSSFFont font21 = workbook.createFont();
		font21.setFontName("Mulish SemiBold");
		font21.setColor(IndexedColors.WHITE.getIndex());
		font21.setBold(true);
		font21.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style50 = workbook.createCellStyle();
		style50.setFont(font21);
//		style20.setDataFormat(fmt21.getFormat("@"));
		style50.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style50.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style50.setBorderTop(BorderStyle.THIN);
		style50.setBorderBottom(BorderStyle.THIN);
		style50.setBorderRight(BorderStyle.THIN);
		style50.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style51 = workbook.createCellStyle();
		style51.setFont(font20);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style51.setBorderTop(BorderStyle.THIN);
		style51.setBorderBottom(BorderStyle.THIN);
		style51.setBorderRight(BorderStyle.THIN);
		style51.setBorderLeft(BorderStyle.THIN);
		
		
		headerCell268.setCellValue("Callid");
		headerCell268.setCellStyle(style20);

		headerCell269.setCellValue("Policyno");
		headerCell269.setCellStyle(style20);

		headerCell270.setCellValue("SOURCE");
		headerCell270.setCellStyle(style20);

		headerCell271.setCellValue("Department");
		headerCell271.setCellStyle(style20);

		headerCell272.setCellValue("SUBTYPE");
		headerCell272.setCellStyle(style20);

		headerCell273.setCellValue("CALL_ID");
		headerCell273.setCellStyle(style20);

		headerCell274.setCellValue("Status");
		headerCell274.setCellStyle(style20);

	

		headerCell275.setCellValue("Remark");
		headerCell275.setCellStyle(style20);

	
		
		List<TofHoldModel> transactionList4 = tofexportservice.tofHoldPanUpExport(startdate, enddate);
		for (int row = 1; row <= transactionList4.size(); row++) {
			XSSFRow empDataRow = sheet4.createRow(row);
			


			XSSFCell callidTof = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell source = empDataRow.createCell(2);
			XSSFCell department = empDataRow.createCell(3);
			XSSFCell subtype = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell status = empDataRow.createCell(6);
			XSSFCell remark = empDataRow.createCell(7);
			
		

			callidTof.setCellValue(transactionList4.get(row - 1).getTofCallId());
			policyno.setCellValue(transactionList4.get(row - 1).getContractNo());
			source.setCellValue(transactionList4.get(row - 1).getSource());
			department.setCellValue(transactionList4.get(row - 1).getDepartment());
			subtype.setCellValue(transactionList4.get(row - 1).getSubType());
			callid.setCellValue(transactionList4.get(row - 1).getCallId());
			status.setCellValue(transactionList4.get(row - 1).getStatus());
			remark.setCellValue(transactionList4.get(row - 1).getRemark());
			
			

			callidTof.setCellStyle(style11);
			policyno.setCellStyle(style11);
			source.setCellStyle(style11);
			department.setCellStyle(style11);
			subtype.setCellStyle(style11);
			callid.setCellStyle(style11);
			status.setCellStyle(style11);
			remark.setCellStyle(style11);
			

	

		


		}

		
		
		
		XSSFSheet sheet5 = workbook.createSheet("Surrender Reinstatement");
		XSSFRow rowHeader5 = sheet5.createRow(0);
		XSSFCell headerCell1 = rowHeader5.createCell(0);
		XSSFCell headerCell2 = rowHeader5.createCell(1);
		XSSFCell headerCell3 = rowHeader5.createCell(2);
		XSSFCell headerCell4 = rowHeader5.createCell(3);
		XSSFCell headerCell5 = rowHeader5.createCell(4);
		XSSFCell headerCell6 = rowHeader5.createCell(5);
		XSSFCell headerCell7 = rowHeader5.createCell(6);
		XSSFCell headerCell8 = rowHeader5.createCell(7);


		
	


	
		XSSFFont font80 = workbook.createFont();
		font80.setFontName("Mulish SemiBold");
		font80.setFontHeightInPoints((short) 11);
		font80.setBold(false);



		XSSFFont font81 = workbook.createFont();
		font81.setFontName("Mulish SemiBold");
		font81.setColor(IndexedColors.WHITE.getIndex());
		font81.setBold(true);
		font81.setFontHeightInPoints((short) 11);
		
		


		XSSFCellStyle style60 = workbook.createCellStyle();
		style60.setFont(font81);
		style60.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style60.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style60.setBorderTop(BorderStyle.THIN);
		style60.setBorderBottom(BorderStyle.THIN);
		style60.setBorderRight(BorderStyle.THIN);
		style60.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style61 = workbook.createCellStyle();
		style61.setFont(font80);
		style61.setBorderTop(BorderStyle.THIN);
		style61.setBorderBottom(BorderStyle.THIN);
		style61.setBorderRight(BorderStyle.THIN);
		style61.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Callid");
		headerCell1.setCellStyle(style60);

		headerCell2.setCellValue("Policyno");
		headerCell2.setCellStyle(style60);

		headerCell3.setCellValue("SOURCE");
		headerCell3.setCellStyle(style60);

		headerCell4.setCellValue("Department");
		headerCell4.setCellStyle(style60);

		headerCell5.setCellValue("SUBTYPE");
		headerCell5.setCellStyle(style60);

		headerCell6.setCellValue("CALL_ID");
		headerCell6.setCellStyle(style60);

		headerCell7.setCellValue("Status");
		headerCell7.setCellStyle(style60);
		
		headerCell8.setCellValue("Remark");
		headerCell8.setCellStyle(style60);


	


		List<TofHoldModel> transactionList5 = tofexportservice.tofHoldSurreExport(startdate, enddate);
		for (int row = 1; row <= transactionList5.size(); row++) {
			XSSFRow empDataRow = sheet5.createRow(row);
			

			XSSFCell callidTof = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell source = empDataRow.createCell(2);
			XSSFCell department = empDataRow.createCell(3);
			XSSFCell subtype = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell status = empDataRow.createCell(6);
			XSSFCell remark = empDataRow.createCell(7);
			
		

			callidTof.setCellValue(transactionList5.get(row - 1).getTofCallId());
			policyno.setCellValue(transactionList5.get(row - 1).getContractNo());
			source.setCellValue(transactionList5.get(row - 1).getSource());
			department.setCellValue(transactionList5.get(row - 1).getDepartment());
			subtype.setCellValue(transactionList5.get(row - 1).getSubType());
			callid.setCellValue(transactionList5.get(row - 1).getCallId());
			status.setCellValue(transactionList5.get(row - 1).getStatus());
			remark.setCellValue(transactionList5.get(row - 1).getRemark());
			
			

			callidTof.setCellStyle(style61);
			policyno.setCellStyle(style61);
			source.setCellStyle(style61);
			department.setCellStyle(style61);
			subtype.setCellStyle(style61);
			callid.setCellStyle(style61);
			status.setCellStyle(style61);
			remark.setCellStyle(style61);
			

	


	




		}
		
	
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/TOFAutomation/Output/TofHold " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/TOFAutomation/Output/TofHold " + today + ".xlsx";
			File file = new File(fileName);
//			System.out.println("file name is............. " + file);
			String filename = file.toString();
//			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
