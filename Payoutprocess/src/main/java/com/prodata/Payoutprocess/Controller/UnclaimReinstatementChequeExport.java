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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class UnclaimReinstatementChequeExport implements ExportProcessor{


	@Autowired
	ChequeRepo chequeRepo;
	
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

		headerCell1.setCellValue("Call Log Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Reinst Reqst date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call id");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Policy number");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Transaction No.");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Unclaimed Amt");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Owner");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Bas Amount");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Inc Amount");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Base prn");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("INC prn");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Remarks");
		headerCell12.setCellStyle(style);
	
		List<ChequeReprocessingModel> transactionList = chequeRepo.unclaimReinstatementfile(startdate, enddate);
		int excelRow = 1;
		for (int row = 1; row <= transactionList.size(); row++) {
			
			String amt1 = transactionList.get(row - 1).getAmt1();
			String amt2 = transactionList.get(row - 1).getAmt2();
			String amt3 = transactionList.get(row - 1).getAmt3();
			String amt4 = transactionList.get(row - 1).getAmt4();
			String amt5 = transactionList.get(row - 1).getAmt5();

			
			if(amt1 != null && !amt1.isEmpty()) {
				XSSFRow empDataRow = sheet.createRow(excelRow++);
	
				XSSFCell callLogDate = empDataRow.createCell(0);
				XSSFCell reinstReqstDate = empDataRow.createCell(1);
				XSSFCell callId = empDataRow.createCell(2);
				XSSFCell policyNumber = empDataRow.createCell(3);
				XSSFCell transactionNo = empDataRow.createCell(4);
				XSSFCell unclaimedAmt = empDataRow.createCell(5);
				XSSFCell owner = empDataRow.createCell(6);
				XSSFCell baseAmount = empDataRow.createCell(7);
				XSSFCell incAmount = empDataRow.createCell(8);
				XSSFCell basePrn = empDataRow.createCell(9);
				XSSFCell incPrn = empDataRow.createCell(10);
				XSSFCell remarks = empDataRow.createCell(11);
				
				callLogDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			    reinstReqstDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			    callId.setCellValue(transactionList.get(row - 1).getCallId());
			    policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNo());
			    transactionNo.setCellValue(transactionList.get(row - 1).getTrnNo1());
			    unclaimedAmt.setCellValue(transactionList.get(row - 1).getAmt1());
			    owner.setCellValue(transactionList.get(row - 1).getRemarksBy());
			    baseAmount.setCellValue(transactionList.get(row - 1).getBasAmount());
			    incAmount.setCellValue(transactionList.get(row - 1).getIncAmount());
			    basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			    incPrn.setCellValue(transactionList.get(row - 1).getIncPrn());
			    remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			   
	
				
			    callLogDate.setCellStyle(style1);
			    reinstReqstDate.setCellStyle(style1);
			    callId.setCellStyle(style1);
			    policyNumber.setCellStyle(style1);
			    transactionNo.setCellStyle(style1);
			    unclaimedAmt.setCellStyle(style1);
			    owner.setCellStyle(style1);
			    baseAmount.setCellStyle(style1);
			    incAmount.setCellStyle(style1);
			    basePrn.setCellStyle(style1);
			    incPrn.setCellStyle(style1);
			    remarks.setCellStyle(style1);
			} 
			
			if(amt2 != null  && !amt2.isEmpty())  {
				
				XSSFRow empDataRow = sheet.createRow(excelRow++);
				
				XSSFCell callLogDate = empDataRow.createCell(0);
				XSSFCell reinstReqstDate = empDataRow.createCell(1);
				XSSFCell callId = empDataRow.createCell(2);
				XSSFCell policyNumber = empDataRow.createCell(3);
				XSSFCell transactionNo = empDataRow.createCell(4);
				XSSFCell unclaimedAmt = empDataRow.createCell(5);
				XSSFCell owner = empDataRow.createCell(6);
				XSSFCell baseAmount = empDataRow.createCell(7);
				XSSFCell incAmount = empDataRow.createCell(8);
				XSSFCell basePrn = empDataRow.createCell(9);
				XSSFCell incPrn = empDataRow.createCell(10);
				XSSFCell remarks = empDataRow.createCell(11);
				
				callLogDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			    reinstReqstDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			    callId.setCellValue(transactionList.get(row - 1).getCallId());
			    policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNo());
			    transactionNo.setCellValue(transactionList.get(row - 1).getTrnNo2());
			    unclaimedAmt.setCellValue(transactionList.get(row - 1).getAmt2());
			    owner.setCellValue(transactionList.get(row - 1).getRemarksBy());
			    baseAmount.setCellValue(transactionList.get(row - 1).getBasAmount());
			    incAmount.setCellValue(transactionList.get(row - 1).getIncAmount());
			    basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			    incPrn.setCellValue(transactionList.get(row - 1).getIncPrn());
			    remarks.setCellValue(transactionList.get(row - 1).getRemarks());
	
				
			    callLogDate.setCellStyle(style1);
			    reinstReqstDate.setCellStyle(style1);
			    callId.setCellStyle(style1);
			    policyNumber.setCellStyle(style1);
			    transactionNo.setCellStyle(style1);
			    unclaimedAmt.setCellStyle(style1);
			    owner.setCellStyle(style1);
			    baseAmount.setCellStyle(style1);
			    incAmount.setCellStyle(style1);
			    basePrn.setCellStyle(style1);
			    incPrn.setCellStyle(style1);
			    remarks.setCellStyle(style1);
			}
			if(amt3 != null && !amt3.isEmpty()) {
				XSSFRow empDataRow = sheet.createRow(excelRow++);
				
				XSSFCell callLogDate = empDataRow.createCell(0);
				XSSFCell reinstReqstDate = empDataRow.createCell(1);
				XSSFCell callId = empDataRow.createCell(2);
				XSSFCell policyNumber = empDataRow.createCell(3);
				XSSFCell transactionNo = empDataRow.createCell(4);
				XSSFCell unclaimedAmt = empDataRow.createCell(5);
				XSSFCell owner = empDataRow.createCell(6);
				XSSFCell baseAmount = empDataRow.createCell(7);
				XSSFCell incAmount = empDataRow.createCell(8);
				XSSFCell basePrn = empDataRow.createCell(9);
				XSSFCell incPrn = empDataRow.createCell(10);
				XSSFCell remarks = empDataRow.createCell(11);
				
				callLogDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			    reinstReqstDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			    callId.setCellValue(transactionList.get(row - 1).getCallId());
			    policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNo());
			    transactionNo.setCellValue(transactionList.get(row - 1).getTrnNo3());
			    unclaimedAmt.setCellValue(transactionList.get(row - 1).getAmt3());
			    owner.setCellValue(transactionList.get(row - 1).getRemarksBy());
			    baseAmount.setCellValue(transactionList.get(row - 1).getBasAmount());
			    incAmount.setCellValue(transactionList.get(row - 1).getIncAmount());
			    basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			    incPrn.setCellValue(transactionList.get(row - 1).getIncPrn());
			    remarks.setCellValue(transactionList.get(row - 1).getRemarks());
	
				
			    callLogDate.setCellStyle(style1);
			    reinstReqstDate.setCellStyle(style1);
			    callId.setCellStyle(style1);
			    policyNumber.setCellStyle(style1);
			    transactionNo.setCellStyle(style1);
			    unclaimedAmt.setCellStyle(style1);
			    owner.setCellStyle(style1);
			    baseAmount.setCellStyle(style1);
			    incAmount.setCellStyle(style1);
			    basePrn.setCellStyle(style1);
			    incPrn.setCellStyle(style1);
			    remarks.setCellStyle(style1);
			}
			if(amt4 != null && !amt4.isEmpty()) {
				XSSFRow empDataRow = sheet.createRow(excelRow++);
				
				XSSFCell callLogDate = empDataRow.createCell(0);
				XSSFCell reinstReqstDate = empDataRow.createCell(1);
				XSSFCell callId = empDataRow.createCell(2);
				XSSFCell policyNumber = empDataRow.createCell(3);
				XSSFCell transactionNo = empDataRow.createCell(4);
				XSSFCell unclaimedAmt = empDataRow.createCell(5);
				XSSFCell owner = empDataRow.createCell(6);
				XSSFCell baseAmount = empDataRow.createCell(7);
				XSSFCell incAmount = empDataRow.createCell(8);
				XSSFCell basePrn = empDataRow.createCell(9);
				XSSFCell incPrn = empDataRow.createCell(10);
				XSSFCell remarks = empDataRow.createCell(11);
				
				callLogDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			    reinstReqstDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			    callId.setCellValue(transactionList.get(row - 1).getCallId());
			    policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNo());
			    transactionNo.setCellValue(transactionList.get(row - 1).getTrnNo4());
			    unclaimedAmt.setCellValue(transactionList.get(row - 1).getAmt4());
			    owner.setCellValue(transactionList.get(row - 1).getRemarksBy());
			    baseAmount.setCellValue(transactionList.get(row - 1).getBasAmount());
			    incAmount.setCellValue(transactionList.get(row - 1).getIncAmount());
			    basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			    incPrn.setCellValue(transactionList.get(row - 1).getIncPrn());
			    remarks.setCellValue(transactionList.get(row - 1).getRemarks());
	
				
			    callLogDate.setCellStyle(style1);
			    reinstReqstDate.setCellStyle(style1);
			    callId.setCellStyle(style1);
			    policyNumber.setCellStyle(style1);
			    transactionNo.setCellStyle(style1);
			    unclaimedAmt.setCellStyle(style1);
			    owner.setCellStyle(style1);
			    baseAmount.setCellStyle(style1);
			    incAmount.setCellStyle(style1);
			    basePrn.setCellStyle(style1);
			    incPrn.setCellStyle(style1);
			    remarks.setCellStyle(style1);
			}
			
			if(amt5 != null && !amt5.isEmpty()) {
				XSSFRow empDataRow = sheet.createRow(excelRow++);
				
				XSSFCell callLogDate = empDataRow.createCell(0);
				XSSFCell reinstReqstDate = empDataRow.createCell(1);
				XSSFCell callId = empDataRow.createCell(2);
				XSSFCell policyNumber = empDataRow.createCell(3);
				XSSFCell transactionNo = empDataRow.createCell(4);
				XSSFCell unclaimedAmt = empDataRow.createCell(5);
				XSSFCell owner = empDataRow.createCell(6);
				XSSFCell baseAmount = empDataRow.createCell(7);
				XSSFCell incAmount = empDataRow.createCell(8);
				XSSFCell basePrn = empDataRow.createCell(9);
				XSSFCell incPrn = empDataRow.createCell(10);
				XSSFCell remarks = empDataRow.createCell(11);
				
				callLogDate.setCellValue(transactionList.get(row - 1).getRecvdDate());
			    reinstReqstDate.setCellValue(transactionList.get(row - 1).getCurrentDate());
			    callId.setCellValue(transactionList.get(row - 1).getCallId());
			    policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNo());
			    transactionNo.setCellValue(transactionList.get(row - 1).getTrnNo5());
			    unclaimedAmt.setCellValue(transactionList.get(row - 1).getAmt5());
			    owner.setCellValue(transactionList.get(row - 1).getRemarksBy());
			    baseAmount.setCellValue(transactionList.get(row - 1).getBasAmount());
			    incAmount.setCellValue(transactionList.get(row - 1).getIncAmount());
			    basePrn.setCellValue(transactionList.get(row - 1).getBasePrn());
			    incPrn.setCellValue(transactionList.get(row - 1).getIncPrn());
			    remarks.setCellValue(transactionList.get(row - 1).getRemarks());
	
				
			    callLogDate.setCellStyle(style1);
			    reinstReqstDate.setCellStyle(style1);
			    callId.setCellStyle(style1);
			    policyNumber.setCellStyle(style1);
			    transactionNo.setCellStyle(style1);
			    unclaimedAmt.setCellStyle(style1);
			    owner.setCellStyle(style1);
			    baseAmount.setCellStyle(style1);
			    incAmount.setCellStyle(style1);
			    basePrn.setCellStyle(style1);
			    incPrn.setCellStyle(style1);
			    remarks.setCellStyle(style1);
			}
			



		  }
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
					+ ".xlsx";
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
