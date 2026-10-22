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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
 import com.prodata.Payoutprocess.model.NbrModel;
 import com.prodata.Payoutprocess.repo.NbrRepo;

@Service
public class NbrMISExport implements ExportProcessor {

	@Autowired
	NbrRepo NbrRepo;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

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
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		XSSFCell headerCell33 = rowHeader.createCell(32);
		XSSFCell headerCell34 = rowHeader.createCell(33);
		XSSFCell headerCell35 = rowHeader.createCell(34);
		XSSFCell headerCell36 = rowHeader.createCell(35);
		XSSFCell headerCell37 = rowHeader.createCell(36);
		XSSFCell headerCell38 = rowHeader.createCell(37);
		XSSFCell headerCell39 = rowHeader.createCell(38);
		XSSFCell headerCell40 = rowHeader.createCell(39);
		XSSFCell headerCell41 = rowHeader.createCell(40);
		XSSFCell headerCell42 = rowHeader.createCell(41);
		XSSFCell headerCell43 = rowHeader.createCell(42);
		XSSFCell headerCell44 = rowHeader.createCell(43);
		XSSFCell headerCell45 = rowHeader.createCell(44);
		XSSFCell headerCell46 = rowHeader.createCell(45);
		XSSFCell headerCell47 = rowHeader.createCell(46);
		XSSFCell headerCell48 = rowHeader.createCell(47);
		XSSFCell headerCell49 = rowHeader.createCell(48);
		XSSFCell headerCell50 = rowHeader.createCell(49);
		XSSFCell headerCell51 = rowHeader.createCell(50);
		XSSFCell headerCell52 = rowHeader.createCell(51);
		XSSFCell headerCell53 = rowHeader.createCell(52);
		XSSFCell headerCell54 = rowHeader.createCell(53);
		XSSFCell headerCell55 = rowHeader.createCell(54);
		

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


		headerCell1.setCellValue("Received Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Call log date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call type");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Sub type");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call category");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call ID");
		headerCell6.setCellStyle(style);
		
		headerCell7.setCellValue("Policy no");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Owner");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Call source");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Location1");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("State");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Cust id");
		headerCell12.setCellStyle(style);
		
		headerCell13.setCellValue("Application no");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Expected Closer Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Day");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Day Ageing");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Ageing");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("ESC Age");
		headerCell18.setCellStyle(style);
   
		headerCell19.setCellValue("TAT Status");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Recvdby");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Callsourceref");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Prodcode");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Nri");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Call alerts");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Client indicator");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Policy Status");
		headerCell26.setCellStyle(style);
		 
//		headerCell27.setCellValue("Amount");
//		headerCell27.setCellStyle(style);
		
		headerCell27.setCellValue("**");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Hold Reson");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Hold Release date");
		headerCell29.setCellStyle(style);

	 
		headerCell30.setCellValue("PRN");
		headerCell30.setCellStyle(style);
		
        headerCell31.setCellValue("PRN cre.date");
		headerCell31.setCellStyle(style);
   
		headerCell32.setCellValue("AUTH DATE");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("DISBURSAL DT");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Status");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("REPROCESS PRN");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("REPROCESS PRN CREATION DATE");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("AUTH DATE");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("DISBURSAL DATE");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Remarks");
		headerCell39.setCellStyle(style);
		
		headerCell40.setCellValue("Final Remarks");
		headerCell40.setCellStyle(style);
    
		headerCell41.setCellValue("Call close date");
		headerCell41.setCellStyle(style);

 		headerCell42.setCellValue("Assignment date");
 		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("BEYOND 5 days- REASON");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("ABOVE 15 DAYS - DELAY REASON");
		headerCell44.setCellStyle(style);

 		headerCell45.setCellValue("Call closed Ageing");
		headerCell45.setCellStyle(style);

 		headerCell46.setCellValue("Disbursal status");
		headerCell46.setCellStyle(style);

 		headerCell47.setCellValue("Reversal Reason");
		headerCell47.setCellStyle(style);

 		headerCell48.setCellValue("Assignment date");
		headerCell48.setCellStyle(style);

 		headerCell49.setCellValue("Assignment remarks");
		headerCell49.setCellStyle(style);

 		headerCell50.setCellValue("Hold call id");
		headerCell50.setCellStyle(style);
				

 		headerCell51.setCellValue("Hold Ownership");
		headerCell51.setCellStyle(style);
				

 		headerCell52.setCellValue("Hold Date");
		headerCell52.setCellStyle(style);
				

 		headerCell53.setCellValue("Agent Code");
		headerCell53.setCellStyle(style);
				

 		headerCell54.setCellValue("Channel");
		headerCell54.setCellStyle(style);
				
 		headerCell55.setCellValue("Current Status");
		headerCell55.setCellStyle(style);
								
		
		List<NbrModel> transactionList = NbrRepo.MISExport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell recvdate = empDataRow.createCell(0);
			XSSFCell Calllogdate = empDataRow.createCell(1);
			XSSFCell Calltype = empDataRow.createCell(2);
			XSSFCell Subtype = empDataRow.createCell(3);
			XSSFCell Callcategory = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell policyno = empDataRow.createCell(6);
			XSSFCell owner = empDataRow.createCell(7);
			XSSFCell Callsource = empDataRow.createCell(8);
			XSSFCell location = empDataRow.createCell(9);
			XSSFCell state = empDataRow.createCell(10);
			XSSFCell custid = empDataRow.createCell(11);
			XSSFCell application = empDataRow.createCell(12);
			XSSFCell exclosuredate = empDataRow.createCell(13);
			XSSFCell day = empDataRow.createCell(14);
			XSSFCell dayageing = empDataRow.createCell(15);
			XSSFCell ageing = empDataRow.createCell(16);
 			XSSFCell escage = empDataRow.createCell(17);
			XSSFCell tatstatus = empDataRow.createCell(18);
			XSSFCell recvby = empDataRow.createCell(19);
			XSSFCell callsourceref = empDataRow.createCell(20);
			XSSFCell prodcode = empDataRow.createCell(21);
			XSSFCell nri = empDataRow.createCell(22);
			XSSFCell ownername = empDataRow.createCell(23);
			XSSFCell chqtype = empDataRow.createCell(24);
			XSSFCell policystatus = empDataRow.createCell(25);
 			XSSFCell blank = empDataRow.createCell(26);            //25
			XSSFCell holdreason = empDataRow.createCell(27);
			XSSFCell holdreleasedate = empDataRow.createCell(28);
  			XSSFCell prn = empDataRow.createCell(29);
  			XSSFCell prncre= empDataRow.createCell(30);
			XSSFCell prnauth = empDataRow.createCell(31);
			XSSFCell disbursal = empDataRow.createCell(32);
			XSSFCell status = empDataRow.createCell(33);
			XSSFCell reprocessprn = empDataRow.createCell(34);
			XSSFCell reprndate = empDataRow.createCell(35);
			XSSFCell authdate = empDataRow.createCell(36);
			XSSFCell disbursaldate = empDataRow.createCell(37);
			XSSFCell assignmentremark = empDataRow.createCell(38);
			XSSFCell finalremark = empDataRow.createCell(39);
			XSSFCell remark = empDataRow.createCell(40);
			XSSFCell callclosedate = empDataRow.createCell(41);
 			XSSFCell assignmentdate = empDataRow.createCell(42);
			XSSFCell Hholdcall = empDataRow.createCell(43);
			XSSFCell holdowner = empDataRow.createCell(44);
 			XSSFCell chennal = empDataRow.createCell(45);
 			XSSFCell currentStatus = empDataRow.createCell(46);
 			XSSFCell beyond5days = empDataRow.createCell(47); // added
 			XSSFCell above15days = empDataRow.createCell(48); // added
 			XSSFCell callClosedAgeing = empDataRow.createCell(49); // added
 			XSSFCell disbursalStatus = empDataRow.createCell(50); // added
 			XSSFCell reversalReason = empDataRow.createCell(51); // added
 			XSSFCell assignmentDate2 = empDataRow.createCell(52); // added
 			XSSFCell assignmentRemarks2 = empDataRow.createCell(53); // added
 			XSSFCell agentCode = empDataRow.createCell(54); // added

			
 			recvdate.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());
 			Calllogdate.setCellValue(transactionList.get(row - 1).getCalllogDate());
 			Calltype.setCellValue(transactionList.get(row - 1).getCalltype());
 			Subtype.setCellValue(transactionList.get(row - 1).getSubtype());
 			Callcategory.setCellValue(transactionList.get(row - 1).getCallcategory());
 			callid.setCellValue(transactionList.get(row - 1).getCallid());
 			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
 			owner.setCellValue(transactionList.get(row - 1).getOwner());
 			Callsource.setCellValue(transactionList.get(row - 1).getCallsource());
 			location.setCellValue(transactionList.get(row - 1).getLocation1());
 			state.setCellValue(transactionList.get(row - 1).getState());
 			custid.setCellValue(transactionList.get(row - 1).getCustid());
 			application.setCellValue(transactionList.get(row - 1).getApplicationno());
 			exclosuredate.setCellValue(transactionList.get(row - 1).getExpectedclosuredatetime());
 			day.setCellValue(transactionList.get(row - 1).getDays());
 			dayageing.setCellValue(transactionList.get(row - 1).getDayAgeing());
 			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
 			escage.setCellValue(transactionList.get(row - 1).getEscage());
 			tatstatus.setCellValue(transactionList.get(row - 1).getTatstatus());
 			recvby.setCellValue(transactionList.get(row - 1).getRecvdby());
 			callsourceref.setCellValue(transactionList.get(row - 1).getCallsourceref());
 			prodcode.setCellValue(transactionList.get(row - 1).getProdcode());
 			nri.setCellValue(transactionList.get(row - 1).getNri());
 			ownername.setCellValue(transactionList.get(row - 1).getOwner());
 			chqtype.setCellValue(transactionList.get(row - 1).getCollectionCheque_Type());
 			policystatus.setCellValue(transactionList.get(row - 1).getContractPolicy_status());
 			blank.setCellValue("**");
 			holdreason.setCellValue(transactionList.get(row - 1).getHoldReason());
 			holdreleasedate.setCellValue(transactionList.get(row - 1).getHoldDate());
 			prn.setCellValue(transactionList.get(row - 1).getPrn());
 			prncre.setCellValue(transactionList.get(row - 1).getPrnCreatedDate());
 			prnauth.setCellValue(transactionList.get(row - 1).getPrnauthDate());
 			disbursal.setCellValue(transactionList.get(row - 1).getDisbursalDT());
 			status.setCellValue(transactionList.get(row - 1).getContractPolicy_status());
 			reprocessprn.setCellValue(transactionList.get(row - 1).getReprocessPrn());
 			reprndate.setCellValue(transactionList.get(row - 1).getReprocessPrnCreationDate());
 			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
 			disbursaldate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
 			assignmentremark.setCellValue(transactionList.get(row - 1).getAssignmentRemark());
 			finalremark.setCellValue(transactionList.get(row - 1).getFinalRemark());
 			callclosedate.setCellValue(transactionList.get(row - 1).getCallCloseDate());
 			assignmentdate.setCellValue(transactionList.get(row - 1).getAssignmentDate());

 			beyond5days.setCellValue(""); // added
 			above15days.setCellValue(""); // added
 			callClosedAgeing.setCellValue(transactionList.get(row - 1).getAgeing_HHMM()); // added
 			disbursalStatus.setCellValue(transactionList.get(row - 1).getTot_Ele_DisbursalStatus()); // added
 			reversalReason.setCellValue(transactionList.get(row - 1).getPaymentReason()); // added

 			assignmentDate2.setCellValue(transactionList.get(row - 1).getAssignmentDate()); // added
 			assignmentRemarks2.setCellValue(transactionList.get(row - 1).getRemark()); // added

 			Hholdcall.setCellValue(transactionList.get(row - 1).getHoldcallid());
 			holdowner.setCellValue(transactionList.get(row - 1).getHoldowner());
 			//holddate.setCellValue(transactionList.get(row - 1).getHoldDate()); // added

 			agentCode.setCellValue(transactionList.get(row - 1).getAgentid()); // added
 			chennal.setCellValue(transactionList.get(row - 1).getChannel());
 			currentStatus.setCellValue(transactionList.get(row - 1).getCurrent_Status());
 			
		
			recvdate.setCellStyle(style1);
			Calllogdate.setCellStyle(style1);
			Calltype.setCellStyle(style1);
			Subtype.setCellStyle(style1);
			Callcategory.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			owner.setCellStyle(style1);
			Callsource.setCellStyle(style1);
			location.setCellStyle(style1);
			state.setCellStyle(style1);
			custid.setCellStyle(style1);
			application.setCellStyle(style1);
			exclosuredate.setCellStyle(style1);
			day.setCellStyle(style1);
			dayageing.setCellStyle(style1);
			ageing.setCellStyle(style1);
			escage.setCellStyle(style1);
 			tatstatus.setCellStyle(style1);
			recvby.setCellStyle(style1);
			callsourceref.setCellStyle(style1);
			prodcode.setCellStyle(style1);
			nri.setCellStyle(style1);
			ownername.setCellStyle(style1);
			chqtype.setCellStyle(style1);
			policystatus.setCellStyle(style1);
 			blank.setCellStyle(style1);
			holdreason.setCellStyle(style1);
			holdreleasedate.setCellStyle(style1);
 			prn.setCellStyle(style1);
			prncre.setCellStyle(style1);
 			disbursal.setCellStyle(style1);
			callsourceref.setCellStyle(style1);
			status.setCellStyle(style1);
			reprocessprn.setCellStyle(style1);
			reprndate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			disbursaldate.setCellStyle(style1);
			assignmentremark.setCellStyle(style1);
			finalremark.setCellStyle(style1);
			remark.setCellStyle(style1);
			callclosedate.setCellStyle(style1);
 			assignmentdate.setCellStyle(style1);
			Hholdcall.setCellStyle(style1);
			holdowner.setCellStyle(style1);
 			chennal.setCellStyle(style1);
 			currentStatus.setCellStyle(style1);
 			beyond5days.setCellStyle(style1); // added
 			above15days.setCellStyle(style1); // added
 			callClosedAgeing.setCellStyle(style1); // added
 			disbursalStatus.setCellStyle(style1); // added
 			reversalReason.setCellStyle(style1); // added
 			assignmentDate2.setCellStyle(style1); // added
 			assignmentRemarks2.setCellStyle(style1); // added
 			agentCode.setCellStyle(style1); // added
		  	}
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
	
		try (FileOutputStream outputStream = new FileOutputStream(
				 
//				"//C://Users/DELL/Desktop/branch/MISNBR" + today + ".xlsx")) {

			//	"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today + ".xlsx")) {
			
			"C:\\Output\\NbrMISExport_" + today + ".xlsx")) {
			workbook.write(outputStream);
			
			String fileName ="C:\\\\Output\\\\NbrMISExport_" + today 
	//	//	String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today
					+ ".xlsx";
			
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR " + today
//					+ ".xlsx";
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
