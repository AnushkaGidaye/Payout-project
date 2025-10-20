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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.TioReportModel;
import com.prodata.Payoutprocess.model.TofModel;

@Service
public class TOFMasterExportCont implements Exportprocess {

	@Autowired
	TOFExportService tofexportservice;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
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



		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		//font.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Callid");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Dateassign");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Subtype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Callsource");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Policyno");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Advisorname");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Target No");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Amt");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Remark");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Approvel");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("TOF form");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Suspence Amt");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("status");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("AC");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("PRN");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("TDS");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("CALL ID");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("SOURCE");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Remark");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Prodcode");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("receipt no");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Custid");
		headerCell24.setCellStyle(style);



		List<TofModel> transactionList = tofexportservice.tofMasterExport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell dateassign = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callsource = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell advisorname = empDataRow.createCell(5);
			XSSFCell targetno = empDataRow.createCell(6);
			XSSFCell amt = empDataRow.createCell(7);
			XSSFCell remark = empDataRow.createCell(8);
			XSSFCell reason = empDataRow.createCell(9);
			XSSFCell approvel = empDataRow.createCell(10);
			XSSFCell tofform = empDataRow.createCell(11);
			XSSFCell name = empDataRow.createCell(12);
			XSSFCell suspenceamt = empDataRow.createCell(13);
			XSSFCell status = empDataRow.createCell(14);
			XSSFCell ac = empDataRow.createCell(15);
			XSSFCell prn = empDataRow.createCell(16);
			XSSFCell tds = empDataRow.createCell(17);
			XSSFCell callid2 = empDataRow.createCell(18);
			XSSFCell source = empDataRow.createCell(19);
			XSSFCell remark2 = empDataRow.createCell(20);
			XSSFCell prodcode = empDataRow.createCell(21);
			XSSFCell receiptno = empDataRow.createCell(22);
			XSSFCell custid = empDataRow.createCell(23);

		

			callid.setCellValue(transactionList.get(row - 1).getCallid());
			dateassign.setCellValue(transactionList.get(row - 1).getDateAssign());
			subtype.setCellValue(transactionList.get(row - 1).getSubType());
			callsource.setCellValue(transactionList.get(row - 1).getCallSource());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyNo());
			advisorname.setCellValue(transactionList.get(row - 1).getAdvisorName());
			targetno.setCellValue(transactionList.get(row - 1).getTargetNo());
			amt.setCellValue(transactionList.get(row - 1).getAmt());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			approvel.setCellValue(transactionList.get(row - 1).getApproval());
			tofform.setCellValue(transactionList.get(row - 1).getTofForm());
			name.setCellValue(transactionList.get(row - 1).getName());
			suspenceamt.setCellValue(transactionList.get(row - 1).getSuspenseAmt());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			ac.setCellValue(transactionList.get(row - 1).getAc());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			tds.setCellValue(transactionList.get(row - 1).getTds());
			callid2.setCellValue(transactionList.get(row - 1).getCallId());   
			source.setCellValue(transactionList.get(row - 1).getSource());
			remark2.setCellValue(transactionList.get(row - 1).getRemark2());   
			prodcode.setCellValue(transactionList.get(row - 1).getProdCode());
			receiptno.setCellValue(transactionList.get(row - 1).getReceiptNo());
			custid.setCellValue(transactionList.get(row - 1).getCustId());

			

			callid.setCellStyle(style);
			dateassign.setCellStyle(style);
			subtype.setCellStyle(style);
			callsource.setCellStyle(style);
			policyno.setCellStyle(style);
			advisorname.setCellStyle(style);
			targetno.setCellStyle(style);
			amt.setCellStyle(style);
			remark.setCellStyle(style);
			reason.setCellStyle(style);
			approvel.setCellStyle(style);
			tofform.setCellStyle(style);
			name.setCellStyle(style);
			suspenceamt.setCellStyle(style);
			status.setCellStyle(style);
			ac.setCellStyle(style);
			prn.setCellStyle(style);
			tds.setCellStyle(style);
			callid2.setCellStyle(style);
			source.setCellStyle(style);
			remark2.setCellStyle(style);
			prodcode.setCellStyle(style);
			receiptno.setCellStyle(style);
			custid.setCellStyle(style);




		}
		
//		XSSFSheet sheet1 = workbook.createSheet("Sheet2");
//		XSSFRow rowHeader1 = sheet1.createRow(0);
//		XSSFCell headerCell25 = rowHeader1.createCell(0);
//		XSSFCell headerCell26 = rowHeader1.createCell(1);
//		XSSFCell headerCell27 = rowHeader1.createCell(2);
//		XSSFCell headerCell28 = rowHeader1.createCell(3);
//		XSSFCell headerCell29 = rowHeader1.createCell(4);
//		XSSFCell headerCell30 = rowHeader1.createCell(5);
//		XSSFCell headerCell31 = rowHeader1.createCell(6);
//		XSSFCell headerCell32 = rowHeader1.createCell(7);
//		XSSFCell headerCell33 = rowHeader1.createCell(8);
//		XSSFCell headerCell34 = rowHeader1.createCell(9);
//		XSSFCell headerCell35 = rowHeader1.createCell(10);
//		XSSFCell headerCell36 = rowHeader1.createCell(11);
//		XSSFCell headerCell37 = rowHeader1.createCell(12);
//		XSSFCell headerCell38 = rowHeader1.createCell(13);
//		XSSFCell headerCell39 = rowHeader1.createCell(14);
//		XSSFCell headerCell40 = rowHeader1.createCell(15);
//		XSSFCell headerCell41 = rowHeader1.createCell(16);
//		XSSFCell headerCell42 = rowHeader1.createCell(17);
//		XSSFCell headerCell43 = rowHeader1.createCell(18);
//		XSSFCell headerCell44 = rowHeader1.createCell(19);
//		XSSFCell headerCell45 = rowHeader1.createCell(20);
//		XSSFCell headerCell46 = rowHeader1.createCell(21);
//		XSSFCell headerCell47 = rowHeader1.createCell(22);
//		XSSFCell headerCell48 = rowHeader1.createCell(23);
//		XSSFCell headerCell49 = rowHeader1.createCell(24);
//		XSSFCell headerCell50 = rowHeader1.createCell(25);
//		XSSFCell headerCell51 = rowHeader1.createCell(26);
//		XSSFCell headerCell52 = rowHeader1.createCell(27);
//		XSSFCell headerCell53 = rowHeader1.createCell(28);
//		XSSFCell headerCell54 = rowHeader1.createCell(29);
//		XSSFCell headerCell55 = rowHeader1.createCell(30);
//		XSSFCell headerCell56 = rowHeader1.createCell(31);
//		XSSFCell headerCell57 = rowHeader1.createCell(32);
//		XSSFCell headerCell58 = rowHeader1.createCell(33);
//		XSSFCell headerCell59 = rowHeader1.createCell(34);
//		XSSFCell headerCell60 = rowHeader1.createCell(35);
//		XSSFCell headerCell61 = rowHeader1.createCell(36);
//		XSSFCell headerCell62 = rowHeader1.createCell(37);
//		XSSFCell headerCell63 = rowHeader1.createCell(38);
//		XSSFCell headerCell64 = rowHeader1.createCell(39);
//		XSSFCell headerCell65 = rowHeader1.createCell(40);
//		XSSFCell headerCell66 = rowHeader1.createCell(41);
//		XSSFCell headerCell67 = rowHeader1.createCell(42);
//		XSSFCell headerCell68 = rowHeader1.createCell(43);
//		XSSFCell headerCell69 = rowHeader1.createCell(44);
//		XSSFCell headerCell70 = rowHeader1.createCell(45);
//		XSSFCell headerCell71 = rowHeader1.createCell(46);
//		XSSFCell headerCell72 = rowHeader1.createCell(47);
//		XSSFCell headerCell73 = rowHeader1.createCell(48);
//		XSSFCell headerCell74 = rowHeader1.createCell(49);
//		XSSFCell headerCell75 = rowHeader1.createCell(50);
//		XSSFCell headerCell76 = rowHeader1.createCell(51);
//		XSSFCell headerCell77 = rowHeader1.createCell(52);
//		XSSFCell headerCell78 = rowHeader1.createCell(53);
//		XSSFCell headerCell79 = rowHeader1.createCell(54);
//		XSSFCell headerCell80 = rowHeader1.createCell(55);
//		XSSFCell headerCell81 = rowHeader1.createCell(56);
//		XSSFCell headerCell82 = rowHeader1.createCell(57);
//		XSSFCell headerCell83 = rowHeader1.createCell(58);
//		XSSFCell headerCell84 = rowHeader1.createCell(59);
//		XSSFCell headerCell85 = rowHeader1.createCell(60);
//		XSSFCell headerCell86 = rowHeader1.createCell(61);
//		XSSFCell headerCell87 = rowHeader1.createCell(62);
//		XSSFCell headerCell88 = rowHeader1.createCell(63);
//		XSSFCell headerCell89 = rowHeader1.createCell(64);
//		XSSFCell headerCell90 = rowHeader1.createCell(65);
//		XSSFCell headerCell91 = rowHeader1.createCell(66);
//		XSSFCell headerCell92 = rowHeader1.createCell(67);
//		XSSFCell headerCell93 = rowHeader1.createCell(68);
//		XSSFCell headerCell94 = rowHeader1.createCell(69);
//		XSSFCell headerCell95 = rowHeader1.createCell(70);
//		XSSFCell headerCell96 = rowHeader1.createCell(71);
//		XSSFCell headerCell97 = rowHeader1.createCell(72);
//		XSSFCell headerCell98 = rowHeader1.createCell(73);
//		XSSFCell headerCell99 = rowHeader1.createCell(74);
//		XSSFCell headerCell100 = rowHeader1.createCell(75);
//		XSSFCell headerCell101 = rowHeader1.createCell(76);
//		XSSFCell headerCell102 = rowHeader1.createCell(77);
//		XSSFCell headerCell103 = rowHeader1.createCell(78);
//		XSSFCell headerCell104 = rowHeader1.createCell(79);
//		XSSFCell headerCell105 = rowHeader1.createCell(80);
//
//
//
//
//		XSSFFont font10 = workbook.createFont();
//		font10.setFontName("Calibri");
//		font10.setFontHeightInPoints((short) 11);
//		font10.setBold(true);
//
//		XSSFFont font11 = workbook.createFont();
//		font11.setFontName("Calibri");
//		font11.setColor(IndexedColors.WHITE.getIndex());
//		font11.setBold(true);
//		font11.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt5 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt5.getFormat("@"));
//
//		XSSFCellStyle style10 = workbook.createCellStyle();
//		style10.setFont(font11);
//		style10.setDataFormat(fmt2.getFormat("@"));
//		style10.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		style10.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style10.setBorderTop(BorderStyle.THIN);
//		style10.setBorderBottom(BorderStyle.THIN);
//		style10.setBorderRight(BorderStyle.THIN);
//		style10.setBorderLeft(BorderStyle.THIN);
//
//		XSSFCellStyle style11 = workbook.createCellStyle();
//		style11.setFont(font10);
//		style11.setDataFormat(fmt2.getFormat("@"));
//		style11.setBorderTop(BorderStyle.THIN);
//		style11.setBorderBottom(BorderStyle.THIN);
//		style11.setBorderRight(BorderStyle.THIN);
//		style11.setBorderLeft(BorderStyle.THIN);
//
//		headerCell25.setCellValue("Callid");
//		headerCell25.setCellStyle(style10);
//
//		headerCell26.setCellValue("Dateassign");
//		headerCell26.setCellStyle(style10);
//
//		headerCell27.setCellValue("Assignedby");
//		headerCell27.setCellStyle(style10);
//
//		headerCell28.setCellValue("Assignee");
//		headerCell28.setCellStyle(style10);
//
//		headerCell29.setCellValue("Calltype");
//		headerCell29.setCellStyle(style10);
//
//		headerCell30.setCellValue("Subtype");
//		headerCell30.setCellStyle(style10);
//
//		headerCell31.setCellValue("Tracker");
//		headerCell31.setCellStyle(style10);
//
//		headerCell32.setCellValue("Callsource");
//		headerCell32.setCellStyle(style10);
//
//		headerCell33.setCellValue("Callsourceref");
//		headerCell33.setCellStyle(style10);
//
//		headerCell34.setCellValue("Committat");
//		headerCell34.setCellStyle(style10);
//
//		headerCell35.setCellValue("Callcategory");
//		headerCell35.setCellStyle(style10);
//
//		headerCell36.setCellValue("Recvddate");
//		headerCell36.setCellStyle(style10);
//
//		headerCell37.setCellValue("Owner");
//		headerCell37.setCellStyle(style10);
//
//		headerCell38.setCellValue("Subset.Hni");
//		headerCell38.setCellStyle(style10);
//
//		headerCell39.setCellValue("Policyno");
//		headerCell39.setCellStyle(style10);
//
//		headerCell40.setCellValue("Applicationno");
//		headerCell40.setCellStyle(style10);
//
//		headerCell41.setCellValue("Closereason");
//		headerCell41.setCellStyle(style10);
//
//		headerCell42.setCellValue("Advisorname");
//		headerCell42.setCellStyle(style10);
//
//		headerCell43.setCellValue("Smname");
//		headerCell43.setCellStyle(style10);
//
//		headerCell44.setCellValue("Calldesc");
//		headerCell44.setCellStyle(style10);
//
//		headerCell45.setCellValue("Location1");
//		headerCell45.setCellStyle(style10);
//
//		headerCell46.setCellValue("Blackliststatus");
//		headerCell46.setCellStyle(style10);
//
//		headerCell47.setCellValue("Tatdate");
//		headerCell47.setCellStyle(style10);
//
//		headerCell48.setCellValue("Accmgr");
//		headerCell48.setCellStyle(style10);
//
//		headerCell49.setCellValue("Desc1");
//		headerCell49.setCellStyle(style10);
//
//		headerCell50.setCellValue("Groupname");
//		headerCell50.setCellStyle(style10);
//
//		headerCell51.setCellValue("Subgroup");
//		headerCell51.setCellStyle(style10);
//
//		headerCell52.setCellValue("Strfield2");
//		headerCell52.setCellStyle(style10);
//
//		headerCell53.setCellValue("Areacode");
//		headerCell53.setCellStyle(style10);
//
//		headerCell54.setCellValue("Nri");
//		headerCell54.setCellStyle(style10);
//
//		headerCell55.setCellValue("Agenttype");
//		headerCell55.setCellStyle(style10);
//
//		headerCell56.setCellValue("Srcappno");
//		headerCell56.setCellStyle(style10);
//
//		headerCell57.setCellValue("Srccntno");
//		headerCell57.setCellStyle(style10);
//
//		headerCell58.setCellValue("Target application no1");
//		headerCell58.setCellStyle(style10);
//
//		headerCell59.setCellValue("Target contract no1");
//		headerCell59.setCellStyle(style10);
//
//		headerCell60.setCellValue("Amount for transfer1");
//		headerCell60.setCellStyle(style10);
//
//		headerCell61.setCellValue("Target application no2");
//		headerCell61.setCellStyle(style10);
//
//		headerCell62.setCellValue("Target contract no2");
//		headerCell62.setCellStyle(style10);
//
//		headerCell63.setCellValue("Amount for transfer2");
//		headerCell63.setCellStyle(style10);
//
//		headerCell64.setCellValue("Target application no3");
//		headerCell64.setCellStyle(style10);
//
//		headerCell65.setCellValue("Target contract no3");
//		headerCell65.setCellStyle(style10);
//
//		headerCell66.setCellValue("Amount for transfer3");
//		headerCell66.setCellStyle(style10);
//
//		headerCell67.setCellValue("Amount for excess refund");
//		headerCell67.setCellStyle(style10);
//
//		headerCell68.setCellValue("Chqno");
//		headerCell68.setCellStyle(style10);
//
//		headerCell69.setCellValue("Amount");
//		headerCell69.setCellStyle(style10);
//
//		headerCell70.setCellValue("Cheque defaced");
//		headerCell70.setCellStyle(style10);
//
//		headerCell71.setCellValue("Agentid");
//		headerCell71.setCellStyle(style10);
//
//		headerCell72.setCellValue("Prod Desc");
//		headerCell72.setCellStyle(style10);
//
//		headerCell73.setCellValue("Dbo Custmaster.Hni");
//		headerCell73.setCellStyle(style10);
//
//		headerCell74.setCellValue("Vipindicator");
//		headerCell74.setCellStyle(style10);
//
//		headerCell75.setCellValue("Firstname");
//		headerCell75.setCellStyle(style10);
//
//		headerCell76.setCellValue("Lastname");
//		headerCell76.setCellStyle(style10);
//
//		headerCell77.setCellValue("Status");
//		headerCell77.setCellStyle(style10);
//
//		headerCell78.setCellValue("Source of Business");
//		headerCell78.setCellStyle(style10);
//
//		headerCell79.setCellValue("Date of Death");
//		headerCell79.setCellStyle(style10);
//
//		headerCell80.setCellValue("Assignee Tag");
//		headerCell80.setCellStyle(style10);
//
//		headerCell81.setCellValue("Product 1");
//		headerCell81.setCellStyle(style10);
//
//		headerCell82.setCellValue("Rainvest Tag");
//		headerCell82.setCellStyle(style10);
//
//		headerCell83.setCellValue("Product 2");
//		headerCell83.setCellStyle(style10);
//
//		headerCell84.setCellValue("S2S Propensity");
//		headerCell84.setCellStyle(style10);
//
//		headerCell85.setCellValue("DNP Indi");
//		headerCell85.setCellStyle(style10);
//
//		headerCell86.setCellValue("BranchCode");
//		headerCell86.setCellStyle(style10);
//
//		headerCell87.setCellValue("Channel1");
//		headerCell87.setCellStyle(style10);
//
//		headerCell88.setCellValue("Channel10");
//		headerCell88.setCellStyle(style10);
//
//		headerCell89.setCellValue("Channel9");
//		headerCell89.setCellStyle(style10);
//
//		headerCell90.setCellValue("Channel13");
//		headerCell90.setCellStyle(style10);
//
//		headerCell91.setCellValue("Channel");
//		headerCell91.setCellStyle(style10);
//
//		headerCell92.setCellValue("Target Channel 10");
//		headerCell92.setCellStyle(style10);
//
//		headerCell93.setCellValue("Target Channel 10 Final");
//		headerCell93.setCellStyle(style10);
//
//		headerCell94.setCellValue("Target Channel13");
//		headerCell94.setCellStyle(style10);
//
//		headerCell95.setCellValue("Target Channel 13 Final");
//		headerCell95.setCellStyle(style10);
//
//		headerCell96.setCellValue("Target Structure");
//		headerCell96.setCellStyle(style10);
//
//		headerCell97.setCellValue("Target Product Category Final");
//		headerCell97.setCellStyle(style10);
//
//		headerCell98.setCellValue("Sales Zone");
//		headerCell98.setCellStyle(style10);
//
//		headerCell99.setCellValue("Sales State");
//		headerCell99.setCellStyle(style10);
//
//		headerCell100.setCellValue("Approver");
//		headerCell100.setCellStyle(style10);
//
//		headerCell101.setCellValue("Approver 2");
//		headerCell101.setCellStyle(style10);
//
//		headerCell102.setCellValue("Approver DNP Renewal");
//		headerCell102.setCellStyle(style10);
//
//		headerCell103.setCellValue("FV");
//		headerCell103.setCellStyle(style10);
//
//		headerCell104.setCellValue("SV");
//		headerCell104.setCellStyle(style10);
//
//
//		List<TioReportModel> transactionList1 = tofexportservice.toftioExport(startdate, enddate);
//		for (int row = 1; row <= transactionList1.size(); row++) {
//			XSSFRow empDataRow = sheet1.createRow(row);
//			
//			XSSFCell callid = empDataRow.createCell(0);
//			XSSFCell dateassign = empDataRow.createCell(1);
//			XSSFCell assignedby = empDataRow.createCell(2);
//			XSSFCell assignee = empDataRow.createCell(3);
//			XSSFCell calltype = empDataRow.createCell(4);
//			XSSFCell subtype = empDataRow.createCell(5);
//			XSSFCell tracker = empDataRow.createCell(6);
//			XSSFCell callsource = empDataRow.createCell(7);
//			XSSFCell callsourceref = empDataRow.createCell(8);
//			XSSFCell committat = empDataRow.createCell(9);
//			XSSFCell callcategory = empDataRow.createCell(10);
//			XSSFCell recvddate = empDataRow.createCell(11);
//			XSSFCell owner = empDataRow.createCell(12);
//			XSSFCell subsetHni = empDataRow.createCell(13);
//			XSSFCell policyno = empDataRow.createCell(14);
//			XSSFCell applicationno = empDataRow.createCell(15);
//			XSSFCell closereason = empDataRow.createCell(16);
//			XSSFCell advisorname = empDataRow.createCell(17);
//			XSSFCell smname = empDataRow.createCell(18);
//			XSSFCell calldesc = empDataRow.createCell(19);
//			XSSFCell location1 = empDataRow.createCell(20);
//			XSSFCell blackliststatus = empDataRow.createCell(21);
//			XSSFCell tatdate = empDataRow.createCell(22);
//			XSSFCell accmgr = empDataRow.createCell(23);
//			XSSFCell desc1 = empDataRow.createCell(24);
//			XSSFCell groupname = empDataRow.createCell(25);
//			XSSFCell subgroup = empDataRow.createCell(26);
//			XSSFCell strfield2 = empDataRow.createCell(27);
//			XSSFCell areacode = empDataRow.createCell(28);
//			XSSFCell nri = empDataRow.createCell(29);
//			XSSFCell agenttype = empDataRow.createCell(30);
//			XSSFCell srcappno = empDataRow.createCell(31);
//			XSSFCell srccntno = empDataRow.createCell(32);
//			XSSFCell targetApplicationNo1 = empDataRow.createCell(33);
//			XSSFCell targetContractNo1 = empDataRow.createCell(34);
//			XSSFCell amountForTransfer1 = empDataRow.createCell(35);
//			XSSFCell targetApplicationNo2 = empDataRow.createCell(36);
//			XSSFCell targetContractNo2 = empDataRow.createCell(37);
//			XSSFCell amountForTransfer2 = empDataRow.createCell(38);
//			XSSFCell targetApplicationNo3 = empDataRow.createCell(39);
//			XSSFCell targetContractNo3 = empDataRow.createCell(40);
//			XSSFCell amountForTransfer3 = empDataRow.createCell(41);
//			XSSFCell amountForExcessRefund = empDataRow.createCell(42);
//			XSSFCell chqno = empDataRow.createCell(43);
//			XSSFCell amount = empDataRow.createCell(44);
//			XSSFCell chequeDefaced = empDataRow.createCell(45);
//			XSSFCell agentid = empDataRow.createCell(46);
//			XSSFCell prodDesc = empDataRow.createCell(47);
//			XSSFCell dboCustmasterHni = empDataRow.createCell(48);
//			XSSFCell vipindicator = empDataRow.createCell(49);
//			XSSFCell firstname = empDataRow.createCell(50);
//			XSSFCell lastname = empDataRow.createCell(51);
//			XSSFCell status = empDataRow.createCell(52);
//			XSSFCell sourceOfBusiness = empDataRow.createCell(53);
//			XSSFCell dateOfDeath = empDataRow.createCell(54);
//			XSSFCell assigneeTag = empDataRow.createCell(55);
//			XSSFCell product1 = empDataRow.createCell(56);
//			XSSFCell rainvestTag = empDataRow.createCell(57);
//			XSSFCell product2 = empDataRow.createCell(58);
//			XSSFCell s2sPropensity = empDataRow.createCell(59);
//			XSSFCell dnpIndi = empDataRow.createCell(60);
//			XSSFCell branchCode = empDataRow.createCell(61);
//			XSSFCell channel1 = empDataRow.createCell(62);
//			XSSFCell channel10 = empDataRow.createCell(63);
//			XSSFCell channel9 = empDataRow.createCell(64);
//			XSSFCell channel13 = empDataRow.createCell(65);
//			XSSFCell channel = empDataRow.createCell(66);
//			XSSFCell targetChannel10 = empDataRow.createCell(67);
//			XSSFCell targetChannel10Final = empDataRow.createCell(68);
//			XSSFCell targetChannel13 = empDataRow.createCell(69);
//			XSSFCell targetChannel13Final = empDataRow.createCell(70);
//			XSSFCell targetStructure = empDataRow.createCell(71);
//			XSSFCell targetProductCategoryFinal = empDataRow.createCell(72);
//			XSSFCell salesZone = empDataRow.createCell(73);
//			XSSFCell salesState = empDataRow.createCell(74);
//			XSSFCell approver = empDataRow.createCell(75);
//			XSSFCell approver2 = empDataRow.createCell(76);
//			XSSFCell approverDNPRenewal = empDataRow.createCell(77);
//			XSSFCell fv = empDataRow.createCell(78);
//			XSSFCell sv = empDataRow.createCell(79);
//
//		
//
//			callid.setCellValue(transactionList1.get(row - 1).getCallId());
//			dateassign.setCellValue(transactionList1.get(row - 1).getDateAssign());
//			assignedby.setCellValue(transactionList1.get(row - 1).getAssignedBy());
//			assignee.setCellValue(transactionList1.get(row - 1).getAssignee());
//			calltype.setCellValue(transactionList1.get(row - 1).getCallType());
//			subtype.setCellValue(transactionList1.get(row - 1).getSubtype());
//			tracker.setCellValue(transactionList1.get(row - 1).getTracker());
//			callsource.setCellValue(transactionList1.get(row - 1).getCallSource());
//			callsourceref.setCellValue(transactionList1.get(row - 1).getCallSourceRef());
//			committat.setCellValue(transactionList1.get(row - 1).getCommitTat());
//			callcategory.setCellValue(transactionList1.get(row - 1).getCallCategory());
//			recvddate.setCellValue(transactionList1.get(row - 1).getRecvDDate());
//			owner.setCellValue(transactionList1.get(row - 1).getOwner());
//			subsetHni.setCellValue(transactionList1.get(row - 1).getSubsetHni());
//			policyno.setCellValue(transactionList1.get(row - 1).getPolicyNo());
//			applicationno.setCellValue(transactionList1.get(row - 1).getApplicationNo());
//			closereason.setCellValue(transactionList1.get(row - 1).getCloseReason());
//			advisorname.setCellValue(transactionList1.get(row - 1).getAdvisorName());
//			smname.setCellValue(transactionList1.get(row - 1).getSmName());
//			calldesc.setCellValue(transactionList1.get(row - 1).getCallDesc());
//			location1.setCellValue(transactionList1.get(row - 1).getLocation1());
//			blackliststatus.setCellValue(transactionList1.get(row - 1).getBlacklistStatus());
//			tatdate.setCellValue(transactionList1.get(row - 1).getTatDate());
//			accmgr.setCellValue(transactionList1.get(row - 1).getAccMgr());
//			desc1.setCellValue(transactionList1.get(row - 1).getDesc1());
//			groupname.setCellValue(transactionList1.get(row - 1).getGroupName());
//			subgroup.setCellValue(transactionList1.get(row - 1).getSubGroup());
//			strfield2.setCellValue(transactionList1.get(row - 1).getStrField2());
//			areacode.setCellValue(transactionList1.get(row - 1).getAreaCode());
//			nri.setCellValue(transactionList1.get(row - 1).getNri());
//			agenttype.setCellValue(transactionList1.get(row - 1).getAgentType());
//			srcappno.setCellValue(transactionList1.get(row - 1).getSrcAppNo());
//			srccntno.setCellValue(transactionList1.get(row - 1).getSrcCntNo());
//			targetApplicationNo1.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo1());
//			targetContractNo1.setCellValue(transactionList1.get(row - 1).getTargetContractNo1());
//			amountForTransfer1.setCellValue(transactionList1.get(row - 1).getAmountForTransfer1());
//			targetApplicationNo2.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo2());
//			targetContractNo2.setCellValue(transactionList1.get(row - 1).getTargetContractNo2());
//			amountForTransfer2.setCellValue(transactionList1.get(row - 1).getAmountForTransfer2());
//			targetApplicationNo3.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo3());
//			targetContractNo3.setCellValue(transactionList1.get(row - 1).getTargetContractNo3());
//			amountForTransfer3.setCellValue(transactionList1.get(row - 1).getAmountForTransfer3());
//			amountForExcessRefund.setCellValue(transactionList1.get(row - 1).getAmountForExcessRefund());
//			chqno.setCellValue(transactionList1.get(row - 1).getChqNo());
//			amount.setCellValue(transactionList1.get(row - 1).getAmount());
//			chequeDefaced.setCellValue(transactionList1.get(row - 1).getChequeDefaced());
//			agentid.setCellValue(transactionList1.get(row - 1).getAgentId());
//			prodDesc.setCellValue(transactionList1.get(row - 1).getProdDesc());
//			dboCustmasterHni.setCellValue(transactionList1.get(row - 1).getDboCustmasterHni());
//			vipindicator.setCellValue(transactionList1.get(row - 1).getVipIndicator());
//			firstname.setCellValue(transactionList1.get(row - 1).getFirstName());
//			lastname.setCellValue(transactionList1.get(row - 1).getLastName());
//			status.setCellValue(transactionList1.get(row - 1).getStatus());
//			sourceOfBusiness.setCellValue(transactionList1.get(row - 1).getSourceOfBusiness());
//			dateOfDeath.setCellValue(transactionList1.get(row - 1).getDateOfDeath());
//			assigneeTag.setCellValue(transactionList1.get(row - 1).getAssigneeTag());
//			product1.setCellValue(transactionList1.get(row - 1).getProduct1());
//			rainvestTag.setCellValue(transactionList1.get(row - 1).getRainvestTag());
//			product2.setCellValue(transactionList1.get(row - 1).getProduct2());
//			s2sPropensity.setCellValue(transactionList1.get(row - 1).getS2sPropensity());
//			dnpIndi.setCellValue(transactionList1.get(row - 1).getDnpIndi());
//			branchCode.setCellValue(transactionList1.get(row - 1).getBranchCode());
//			channel1.setCellValue(transactionList1.get(row - 1).getChannel1());
//			channel10.setCellValue(transactionList1.get(row - 1).getChannel10());
//			channel9.setCellValue(transactionList1.get(row - 1).getChannel9());
//			channel13.setCellValue(transactionList1.get(row - 1).getChannel13());
//			channel.setCellValue(transactionList1.get(row - 1).getChannel());
//			targetChannel10.setCellValue(transactionList1.get(row - 1).getTargetChannel10());
//			targetChannel10Final.setCellValue(transactionList1.get(row - 1).getTargetChannel10Final());
//			targetChannel13.setCellValue(transactionList1.get(row - 1).getTargetChannel13());
//			targetChannel13Final.setCellValue(transactionList1.get(row - 1).getTargetChannel13Final());
//			targetStructure.setCellValue(transactionList1.get(row - 1).getTargetStructure());
//			targetProductCategoryFinal.setCellValue(transactionList1.get(row - 1).getTargetProductCategoryFinal());
//			salesZone.setCellValue(transactionList1.get(row - 1).getSalesZone());
//			salesState.setCellValue(transactionList1.get(row - 1).getSalesState());
//			approver.setCellValue(transactionList1.get(row - 1).getApprover());
//			approver2.setCellValue(transactionList1.get(row - 1).getApprover2());
//			approverDNPRenewal.setCellValue(transactionList1.get(row - 1).getApproverDnpRenewal());
//			fv.setCellValue(transactionList1.get(row - 1).getFv());
//			sv.setCellValue(transactionList1.get(row - 1).getSv());
//
//
//			
//
//			callid.setCellStyle(style11);
//			dateassign.setCellStyle(style11);
//			assignedby.setCellStyle(style11);
//			assignee.setCellStyle(style11);
//			calltype.setCellStyle(style11);
//			subtype.setCellStyle(style11);
//			tracker.setCellStyle(style11);
//			callsource.setCellStyle(style11);
//			callsourceref.setCellStyle(style11);
//			committat.setCellStyle(style11);
//			callcategory.setCellStyle(style11);
//			recvddate.setCellStyle(style11);
//			owner.setCellStyle(style11);
//			subsetHni.setCellStyle(style11);
//			policyno.setCellStyle(style11);
//			applicationno.setCellStyle(style11);
//			closereason.setCellStyle(style11);
//			advisorname.setCellStyle(style11);
//			smname.setCellStyle(style11);
//			calldesc.setCellStyle(style11);
//			location1.setCellStyle(style11);
//			blackliststatus.setCellStyle(style11);
//			tatdate.setCellStyle(style11);
//			accmgr.setCellStyle(style11);
//			desc1.setCellStyle(style11);
//			groupname.setCellStyle(style11);
//			subgroup.setCellStyle(style11);
//			strfield2.setCellStyle(style11);
//			areacode.setCellStyle(style11);
//			nri.setCellStyle(style11);
//			agenttype.setCellStyle(style11);
//			srcappno.setCellStyle(style11);
//			srccntno.setCellStyle(style11);
//			targetApplicationNo1.setCellStyle(style11);
//			targetContractNo1.setCellStyle(style11);
//			amountForTransfer1.setCellStyle(style11);
//			targetApplicationNo2.setCellStyle(style11);
//			targetContractNo2.setCellStyle(style11);
//			amountForTransfer2.setCellStyle(style11);
//			targetApplicationNo3.setCellStyle(style11);
//			targetContractNo3.setCellStyle(style11);
//			amountForTransfer3.setCellStyle(style11);
//			amountForExcessRefund.setCellStyle(style11);
//			chqno.setCellStyle(style11);
//			amount.setCellStyle(style11);
//			chequeDefaced.setCellStyle(style11);
//			agentid.setCellStyle(style11);
//			prodDesc.setCellStyle(style11);
//			dboCustmasterHni.setCellStyle(style11);
//			vipindicator.setCellStyle(style11);
//			firstname.setCellStyle(style11);
//			lastname.setCellStyle(style11);
//			status.setCellStyle(style11);
//			sourceOfBusiness.setCellStyle(style11);
//			dateOfDeath.setCellStyle(style11);
//			assigneeTag.setCellStyle(style11);
//			product1.setCellStyle(style11);
//			rainvestTag.setCellStyle(style11);
//			product2.setCellStyle(style11);
//			s2sPropensity.setCellStyle(style11);
//			dnpIndi.setCellStyle(style11);
//			branchCode.setCellStyle(style11);
//			channel1.setCellStyle(style11);
//			channel10.setCellStyle(style11);
//			channel9.setCellStyle(style11);
//			channel13.setCellStyle(style11);
//			channel.setCellStyle(style11);
//			targetChannel10.setCellStyle(style11);
//			targetChannel10Final.setCellStyle(style11);
//			targetChannel13.setCellStyle(style11);
//			targetChannel13Final.setCellStyle(style11);
//			targetStructure.setCellStyle(style11);
//			targetProductCategoryFinal.setCellStyle(style11);
//			salesZone.setCellStyle(style11);
//			salesState.setCellStyle(style11);
//			approver.setCellStyle(style11);
//			approver2.setCellStyle(style11);
//			approverDNPRenewal.setCellStyle(style11);
//			fv.setCellStyle(style11);
//			sv.setCellStyle(style11);
//
//		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/TOFAutomation/Output/MasterFileExport " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/TOFAutomation/Output/MasterFileExport " + today + ".xlsx";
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
