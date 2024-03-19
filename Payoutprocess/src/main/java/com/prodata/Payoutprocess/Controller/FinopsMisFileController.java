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
import com.prodata.Payoutprocess.model.FinopsPayoutMisModel;
import com.prodata.Payoutprocess.repo.FinopsMisRepo;

@Service
public class FinopsMisFileController implements ExportProcessor {
	
	@Autowired
	FinopsMisRepo finopsRepo;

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
//		XSSFCell headerCell32 = rowHeader.createCell(31);
//		XSSFCell headerCell33 = rowHeader.createCell(32);
//		XSSFCell headerCell34 = rowHeader.createCell(33);
//		XSSFCell headerCell35 = rowHeader.createCell(34);
//		XSSFCell headerCell36 = rowHeader.createCell(35);
//		XSSFCell headerCell37 = rowHeader.createCell(36);
//		XSSFCell headerCell38 = rowHeader.createCell(37);
//		XSSFCell headerCell39 = rowHeader.createCell(38);
//		XSSFCell headerCell40 = rowHeader.createCell(39);
//		XSSFCell headerCell41 = rowHeader.createCell(40);
//		XSSFCell headerCell42 = rowHeader.createCell(41);
//		XSSFCell headerCell43 = rowHeader.createCell(42);
//		XSSFCell headerCell44 = rowHeader.createCell(43);
//		XSSFCell headerCell45 = rowHeader.createCell(44);
		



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

//		headerCell9.setCellValue("LPPS AMT");
//		headerCell9.setCellStyle(style);
//
//		headerCell10.setCellValue("STANDARD");
//		headerCell10.setCellStyle(style);
//
//		headerCell11.setCellValue("FINAL");
//		headerCell11.setCellStyle(style);
//		
//		headerCell12.setCellValue("follow up remarks");
//		headerCell12.setCellStyle(style);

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

//		headerCell21.setCellValue("Expected Closer Date");
//		headerCell21.setCellStyle(style);

		headerCell17.setCellValue("Todays date");
		headerCell17.setCellStyle(style);

//		headerCell23.setCellValue("Ageing");
//		headerCell23.setCellStyle(style);
//
//		headerCell24.setCellValue("TAT Status");
//		headerCell24.setCellStyle(style);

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

//		headerCell38.setCellValue("ELC SPOOL");
//		headerCell38.setCellStyle(style);
//
//		headerCell39.setCellValue("CPD SPOOL");
//		headerCell39.setCellStyle(style);
//
//		headerCell40.setCellValue("ELE TOT STATUS");
//		headerCell40.setCellStyle(style);

//		headerCell41.setCellValue("BANK REJECTION");
//		headerCell41.setCellStyle(style);
//
//		headerCell42.setCellValue("UNAUTH PRN");
//		headerCell42.setCellStyle(style);
//		
//		
//
//		headerCell43.setCellValue("STOP PAYMENT STATUS");
//		headerCell43.setCellStyle(style);
//		
		headerCell31.setCellValue("Channel Description 9");
		headerCell31.setCellStyle(style);

			
		List<FinopsPayoutMisModel> transactionList = finopsRepo.finopsMis();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell recvdDate= empDataRow.createCell(0);
			XSSFCell callType = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell ownerWiseSubtypes = empDataRow.createCell(3);
			 XSSFCell callCategory = empDataRow.createCell(4);
			    XSSFCell regulatoryTAT = empDataRow.createCell(5);
			    XSSFCell callId = empDataRow.createCell(6);
			    XSSFCell policyNo = empDataRow.createCell(7);
//			    XSSFCell lppsAmt = empDataRow.createCell(8);
//			   XSSFCell prodataMIS = empDataRow.createCell(9);
//			    XSSFCell unclaimStatus = empDataRow.createCell(10);
//                XSSFCell followUpRemarks = empDataRow.createCell(11);
			    XSSFCell owner = empDataRow.createCell(8);
			    XSSFCell callSource = empDataRow.createCell(9);
			    XSSFCell location1 = empDataRow.createCell(10);
			    XSSFCell state = empDataRow.createCell(11);
			    XSSFCell callDesc = empDataRow.createCell(12);
			    XSSFCell custId = empDataRow.createCell(13);
			    XSSFCell applicationNo = empDataRow.createCell(14);
			    XSSFCell callStatus = empDataRow.createCell(15);
//			    XSSFCell expectedCloserDate = empDataRow.createCell(20);
			    XSSFCell todaysDate = empDataRow.createCell(16);
//			    XSSFCell ageing = empDataRow.createCell(22);
//			    XSSFCell tatStatus = empDataRow.createCell(23);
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
//			    XSSFCell elcSpool = empDataRow.createCell(37);
//			    XSSFCell cpdSpool = empDataRow.createCell(38);
//			    XSSFCell eleTotStatus = empDataRow.createCell(39);
//			    XSSFCell bankRejection = empDataRow.createCell(40);
//			    XSSFCell unauthPrn = empDataRow.createCell(41);
//			    XSSFCell stopPaymentStatus = empDataRow.createCell(42);
			    XSSFCell channelDescription9 = empDataRow.createCell(30);

			recvdDate.setCellValue(transactionList.get(row - 1).getRecvdDate() == null || transactionList.get(row - 1).getRecvdDate().equals("") ? "#NA" : transactionList.get(row - 1).getRecvdDate());
			callType.setCellValue(transactionList.get(row - 1).getCallType() == null || transactionList.get(row - 1).getCallType().equals("") ? "#NA" : transactionList.get(row - 1).getCallType());   
			subtype.setCellValue(transactionList.get(row - 1).getSubtype() == null || transactionList.get(row - 1).getSubtype().equals("") ? "#NA" : transactionList.get(row - 1).getSubtype() );
		    ownerWiseSubtypes.setCellValue(transactionList.get(row - 1).getOwnerWiseSubtypes() == null || transactionList.get(row - 1).getOwnerWiseSubtypes().equals("") ? "#NA" : transactionList.get(row - 1).getOwnerWiseSubtypes());
		    callCategory.setCellValue(transactionList.get(row - 1).getCallCategory() == null || transactionList.get(row - 1).getCallCategory().equals("") ? "#NA" : transactionList.get(row - 1).getCallCategory());
		    regulatoryTAT.setCellValue(transactionList.get(row - 1).getRegulatoryTAT() == null || transactionList.get(row - 1).getRegulatoryTAT().equals("") ? "#NA" : transactionList.get(row - 1).getRegulatoryTAT());
		    callId.setCellValue(transactionList.get(row - 1).getCallId() == null || transactionList.get(row - 1).getCallId().equals("") ? "#NA" : transactionList.get(row - 1).getCallId() );
		    policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo() == null || transactionList.get(row - 1).getPolicyNo().equals("") ? "#NA": transactionList.get(row - 1).getPolicyNo());
		 
//		    lppsAmt.setCellValue(transactionList.get(row - 1).getLppsAmt() == null || transactionList.get(row - 1).getLppsAmt().equals("") ? "#NA" : transactionList.get(row - 1).getLppsAmt());
//		    prodataMIS.setCellValue(transactionList.get(row - 1).getProdataMIS() == null || transactionList.get(row - 1).getProdataMIS().equals("") ? "#NA" : transactionList.get(row - 1).getProdataMIS());
//		    unclaimStatus.setCellValue(transactionList.get(row - 1).getUnclaimStatus() == null || transactionList.get(row - 1).getUnclaimStatus().equals("") ? "NA" : transactionList.get(row - 1).getUnclaimStatus() );
//		    followUpRemarks.setCellValue(transactionList.get(row - 1).getFollowUpRemarks() == null || transactionList.get(row - 1).getFollowUpRemarks().equals("") ? "#NA" : transactionList.get(row - 1).getFollowUpRemarks());
		    
		    owner.setCellValue(transactionList.get(row - 1).getOwner() == null || transactionList.get(row - 1).getOwner().equals("") ? "#NA" : transactionList.get(row - 1).getOwner());
		    callSource.setCellValue(transactionList.get(row - 1).getCallSource() ==null || transactionList.get(row - 1).getCallSource().equals("") ? "#NA" : transactionList.get(row - 1).getCallSource());
		    location1.setCellValue(transactionList.get(row - 1).getLocation1() ==null || transactionList.get(row - 1).getLocation1().equals("")? "#NA" : transactionList.get(row - 1).getLocation1());
		    state.setCellValue(transactionList.get(row - 1).getState() == null || transactionList.get(row - 1).getState().equals("")? "#NA" : transactionList.get(row - 1).getState() );
		    callDesc.setCellValue(transactionList.get(row - 1).getCallDesc() == null || transactionList.get(row - 1).getCallDesc().equals("")? "#NA" : transactionList.get(row - 1).getCallDesc());
		    custId.setCellValue(transactionList.get(row - 1).getCustId() == null || transactionList.get(row - 1).getCustId().equals("")? "#NA" : transactionList.get(row - 1).getCustId());
		    applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo() == null || transactionList.get(row - 1).getApplicationNo().equals("") ? "#NA" : transactionList.get(row - 1).getApplicationNo());
		    callStatus.setCellValue(transactionList.get(row - 1).getCallStatus() ==null || transactionList.get(row - 1).getCallStatus().equals("") ? "#NA" : transactionList.get(row - 1).getCallStatus() );
		    
//		    expectedCloserDate.setCellValue(transactionList.get(row - 1).getExpectedCloserDate() == null || transactionList.get(row - 1).getExpectedCloserDate().equals("") ? "#NA" : transactionList.get(row - 1).getExpectedCloserDate());
		    
		    todaysDate.setCellValue(transactionList.get(row - 1).getTodaysDate() == null || transactionList.get(row - 1).getTodaysDate().equals("")? "#NA" : transactionList.get(row - 1).getTodaysDate() );
		   
		    
//		    ageing.setCellValue(transactionList.get(row - 1).getAgeing() == null || transactionList.get(row - 1).getAgeing().equals("")? "#NA" : transactionList.get(row - 1).getAgeing());
//		    tatStatus.setCellValue(transactionList.get(row - 1).getTatStatus() == null || transactionList.get(row - 1).getTatStatus().equals("")? "#NA" : transactionList.get(row - 1).getTatStatus());
		    
		    recvdBy.setCellValue(transactionList.get(row - 1).getRecvdBy() == null || transactionList.get(row - 1).getRecvdBy().equals("")? "#NA" : transactionList.get(row - 1).getRecvdBy());
		    prodCode.setCellValue(transactionList.get(row - 1).getProdCode() == null || transactionList.get(row - 1).getProdCode().equals("")? "#NA" : transactionList.get(row - 1).getProdCode());
		    pdOwnership.setCellValue(transactionList.get(row - 1).getPdOwnership() == null || transactionList.get(row - 1).getPdOwnership().equals("") ? "#NA" : transactionList.get(row - 1).getPdOwnership());
		    ownership.setCellValue(transactionList.get(row - 1).getOwnership() == null || transactionList.get(row - 1).getOwnership().equals("") ? "#NA" : transactionList.get(row - 1).getOwnership());
		    standardRemark.setCellValue(transactionList.get(row - 1).getStandardRemark() == null || transactionList.get(row - 1).getStandardRemark().equals("")? "#NA" : transactionList.get(row - 1).getStandardRemark());
		    reason.setCellValue(transactionList.get(row - 1).getReason() == null || transactionList.get(row - 1).getReason().equals("")? "#NA" : transactionList.get(row - 1).getReason());
		    dateAssign.setCellValue(transactionList.get(row - 1).getDateAssign() == null || transactionList.get(row - 1).getDateAssign().equals("")? "#NA" : transactionList.get(row - 1).getDateAssign());
		    camsRemark.setCellValue(transactionList.get(row - 1).getCamsRemark() == null || transactionList.get(row - 1).getCamsRemark().equals("")? "#NA" : transactionList.get(row - 1).getCamsRemark());
		    finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark() == null || transactionList.get(row - 1).getFinalRemark().equals("") ? "NA" : transactionList.get(row - 1).getFinalRemark());
		    days.setCellValue(transactionList.get(row - 1).getDays() == null || transactionList.get(row - 1).getDays().equals("") ? "NA" : transactionList.get(row - 1).getDays());
		    ageing1.setCellValue(transactionList.get(row - 1).getAgeing1() == null || transactionList.get(row - 1).getAgeing1().equals("") ? "NA" : transactionList.get(row - 1).getAgeing1());
		    hold.setCellValue(transactionList.get(row - 1).getHold() == null || transactionList.get(row - 1).getHold().equals("") ? "NA" : transactionList.get(row - 1).getHold());
		    holdReason.setCellValue(transactionList.get(row - 1).getHoldReason() == null || transactionList.get(row - 1).getHoldReason().equals("") ? "NA" : transactionList.get(row - 1).getHoldReason());
		    
//		    elcSpool.setCellValue(transactionList.get(row - 1).getElcSpool() == null || transactionList.get(row - 1).getElcSpool().equals("") ? "NA" : transactionList.get(row - 1).getElcSpool());
//		    cpdSpool.setCellValue(transactionList.get(row - 1).getCpdSpool() == null || transactionList.get(row - 1).getCpdSpool().equals("") ? "NA" : transactionList.get(row - 1).getCpdSpool());
//		    eleTotStatus.setCellValue(transactionList.get(row - 1).getEleTotStatus() == null || transactionList.get(row - 1).getEleTotStatus().equals("") ? "NA" : transactionList.get(row - 1).getEleTotStatus() );
//		    bankRejection.setCellValue(transactionList.get(row - 1).getBankRejection() ==null || transactionList.get(row - 1).getBankRejection().equals("") ? "NA" : transactionList.get(row - 1).getBankRejection());
//		    unauthPrn.setCellValue(transactionList.get(row - 1).getUnauthPrn() == null || transactionList.get(row - 1).getUnauthPrn().equals("") ? "NA" : transactionList.get(row - 1).getUnauthPrn() );
//		    stopPaymentStatus.setCellValue(transactionList.get(row - 1).getStopPaymentStatus() ==null || transactionList.get(row - 1).getStopPaymentStatus().equals("") ? "NA" : transactionList.get(row - 1).getStopPaymentStatus());
		    
		    channelDescription9.setCellValue(transactionList.get(row - 1).getChannelDescription9() == null || transactionList.get(row - 1).getChannelDescription9().equals("") ? "NA" : transactionList.get(row - 1).getChannelDescription9());
			
		    recvdDate.setCellStyle(style1);
		    callType.setCellStyle(style1);
		    subtype.setCellStyle(style1);
		    ownerWiseSubtypes.setCellStyle(style1);
		    callCategory.setCellStyle(style1);
		    regulatoryTAT.setCellStyle(style1);
		    callId.setCellStyle(style1);
		    policyNo.setCellStyle(style1);
//		    lppsAmt.setCellStyle(style1);
//		    prodataMIS.setCellStyle(style1);
//		    unclaimStatus.setCellStyle(style1);
//           followUpRemarks.setCellStyle(style1);
		    
           owner.setCellStyle(style1);
		    callSource.setCellStyle(style1);
		    location1.setCellStyle(style1);
		    state.setCellStyle(style1);
		    callDesc.setCellStyle(style1);
		    custId.setCellStyle(style1);
		    applicationNo.setCellStyle(style1);
		    callStatus.setCellStyle(style1);
//		    expectedCloserDate.setCellStyle(style1);
		    todaysDate.setCellStyle(style1);
		   
//		    ageing.setCellStyle(style1);
//		    tatStatus.setCellStyle(style1);
		    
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
		   
//		    elcSpool.setCellStyle(style1);
//		    cpdSpool.setCellStyle(style1);
//		    eleTotStatus.setCellStyle(style1);
//		    bankRejection.setCellStyle(style1);
//		    unauthPrn.setCellStyle(style1);
//		    stopPaymentStatus.setCellStyle(style1);
		    
		    channelDescription9.setCellStyle(style1);
			
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/FinopsMISAutomation/FinopsMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/FinopsMISAutomation/FinopsMis" + today
					+ ".xlsx";
			File file = new File(fileName);
			System.out.println("file name is............. " + file);
			String filename = file.toString();
			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
