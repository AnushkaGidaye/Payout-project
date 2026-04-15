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
public class NBR_MIS implements ExportProcessor {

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
		XSSFCell headerCell56 = rowHeader.createCell(55);       //-----added
		XSSFCell headerCell57 = rowHeader.createCell(56);
		XSSFCell headerCell58 = rowHeader.createCell(57);
		XSSFCell headerCell59 = rowHeader.createCell(58);
		XSSFCell headerCell60 = rowHeader.createCell(59);
	//	XSSFCell headerCell61 = rowHeader.createCell(60);
	//	XSSFCell headerCell62 = rowHeader.createCell(61);
//		XSSFCell headerCell63 = rowHeader.createCell(62);
//		XSSFCell headerCell64 = rowHeader.createCell(63);
//		XSSFCell headerCell65 = rowHeader.createCell(64);
//		XSSFCell headerCell66 = rowHeader.createCell(65);
//		XSSFCell headerCell67 = rowHeader.createCell(66);
//		XSSFCell headerCell68 = rowHeader.createCell(67);
//		XSSFCell headerCell69 = rowHeader.createCell(68);
//		XSSFCell headerCell70 = rowHeader.createCell(69);
//		XSSFCell headerCell71 = rowHeader.createCell(70);
//		XSSFCell headerCell72 = rowHeader.createCell(71);
		
		//		XSSFCell headerCell19 = rowHeader.createCell(18);
        rowHeader.setHeightInPoints(17);          //

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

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
        style.setWrapText(false);              //
		
		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		// ✅ ACTIVE HEADERS (1–61 CONTINUOUS)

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

		headerCell24.setCellValue("Policy Status");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Amount");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("**");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Hold Reason");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Hold Release date");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("PRN");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Medical charges");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Medical Flag");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Final Amount");
		headerCell32.setCellStyle(style);

//		headerCell50.setCellValue("Hold-Date");
//		headerCell50.setCellStyle(style);
		
		headerCell33.setCellValue("Mail received");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("AUTH-DATE");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("DISBURSAL-DATE");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Remarks");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Final-Remarks");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("Call-close-&-Assignment-date");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Third-Party-Case");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("DELAY-REASON");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("Disbursal-status");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("IPRU");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("Assignment-date");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("Assignment-Remark");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Hold-call-id-1");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("Hold-Ownership-1");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Hold-Date");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("Call-Received-By");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("STP");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("Mode2");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("Agent-Code");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("PB-cases");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("Account-no");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("IFSC-CODE");
		headerCell54.setCellStyle(style);

		headerCell55.setCellValue("NM-code");
		headerCell55.setCellStyle(style);

		headerCell56.setCellValue("Mode");
		headerCell56.setCellStyle(style);

		headerCell57.setCellValue("Re.1-checking");
		headerCell57.setCellStyle(style);

		headerCell58.setCellValue("Ownership");
		headerCell58.setCellStyle(style);

		headerCell59.setCellValue("1st Remark");
		headerCell59.setCellStyle(style);

		headerCell60.setCellValue("Last-Remark");
		headerCell60.setCellStyle(style);

		// headerCellXX.setCellValue("Call alerts");
		// headerCellXX.setCellValue("Client indicator");
		// headerCellXX.setCellValue("REPROCESS-PRN-CREATION-DATE");
		// headerCellXX.setCellValue("Standard-Remarks");
		// headerCellXX.setCellValue("Call-closed-Ageing");
		// headerCellXX.setCellValue("Hold-call-id-2");
		// headerCellXX.setCellValue("Hold-Ownership-2");
		// headerCellXX.setCellValue("Call-Received-By");
		// headerCellXX.setCellValue("Hold-call-id-3");
		// headerCellXX.setCellValue("Hold-Ownership-3");
								
		
		List<NbrModel> transactionList = NbrRepo.NBRnewMISFile(startdate, enddate);
        for (int row = 1; row <= transactionList.size(); row++) {
            XSSFRow empDataRow = sheet.createRow(row);

		    NbrModel data = transactionList.get(row - 1);

 			XSSFCell recdate = empDataRow.createCell(0);
 			XSSFCell calllogdate = empDataRow.createCell(1);
 			XSSFCell calltype = empDataRow.createCell(2);
 			XSSFCell subtype = empDataRow.createCell(3);
 			XSSFCell callcategory = empDataRow.createCell(4);
 			XSSFCell callid = empDataRow.createCell(5);
 			XSSFCell policyno = empDataRow.createCell(6);
 			XSSFCell owner = empDataRow.createCell(7);
 			XSSFCell callsource = empDataRow.createCell(8);
 			XSSFCell location1 = empDataRow.createCell(9);
 			XSSFCell state = empDataRow.createCell(10);
 			XSSFCell custid = empDataRow.createCell(11);
 			XSSFCell applicationNo = empDataRow.createCell(12);	
 			XSSFCell expectedClosureDate = empDataRow.createCell(13);
 			XSSFCell days = empDataRow.createCell(14);
 			XSSFCell dayAgeing = empDataRow.createCell(15);
 			XSSFCell ageing = empDataRow.createCell(16);
 			XSSFCell escAge = empDataRow.createCell(17);
 			XSSFCell tatStatus = empDataRow.createCell(18);
 			XSSFCell recvdby = empDataRow.createCell(19);
 			XSSFCell callSourceRef = empDataRow.createCell(20);
 			XSSFCell prodcode = empDataRow.createCell(21);
 			XSSFCell nri = empDataRow.createCell(22);
 		//	XSSFCell callAlerts = empDataRow.createCell(23);
 		//	XSSFCell clientIndicator = empDataRow.createCell(24);
 			XSSFCell policyStatus = empDataRow.createCell(23);
 			XSSFCell amount = empDataRow.createCell(24);
 			XSSFCell star = empDataRow.createCell(25);
 			XSSFCell holdReason = empDataRow.createCell(26);
 			XSSFCell holdReleaseDate = empDataRow.createCell(27);
 			XSSFCell prn = empDataRow.createCell(28);
 			XSSFCell medicalCharges = empDataRow.createCell(29);
 			XSSFCell medicalFlag = empDataRow.createCell(30);
 			XSSFCell finalAmount = empDataRow.createCell(31);
 		//	XSSFCell medical = empDataRow.createCell(32);
 			XSSFCell mailReceived = empDataRow.createCell(32);
 		//	XSSFCell reprocessPrnCreationDate = empDataRow.createCell(36);
 			XSSFCell authDate = empDataRow.createCell(33);
 			XSSFCell disbursalDate = empDataRow.createCell(34);
 			XSSFCell remarks = empDataRow.createCell(35);
 			XSSFCell finalRemarks = empDataRow.createCell(36);
 			XSSFCell callCloseAssignmentDate = empDataRow.createCell(37);
 			XSSFCell thirdPartyCase = empDataRow.createCell(38);
 		//	XSSFCell standardRemarks = empDataRow.createCell(43);
 			XSSFCell delayReason = empDataRow.createCell(39);
 		//	XSSFCell callClosedAgeing = empDataRow.createCell(45);
 			XSSFCell disbursalStatus = empDataRow.createCell(40);
 			XSSFCell ipru = empDataRow.createCell(41);
 			XSSFCell assignmentDate = empDataRow.createCell(42);
 			XSSFCell assignmentRemark = empDataRow.createCell(43);
 			XSSFCell holdCallId1 = empDataRow.createCell(44);
 			XSSFCell holdOwnership1 = empDataRow.createCell(45);
 			XSSFCell holdDate1 = empDataRow.createCell(46);
 			XSSFCell callReceivedBy1 = empDataRow.createCell(47);
 	//		XSSFCell holdCallId2 = empDataRow.createCell(54);
 		//	XSSFCell holdOwnership2 = empDataRow.createCell(55);
 		//	XSSFCell holdDate2 = empDataRow.createCell(49);
 		//	XSSFCell callReceivedBy2 = empDataRow.createCell(57);
 		//	XSSFCell holdCallId3 = empDataRow.createCell(58);
 		//	XSSFCell holdOwnership3 = empDataRow.createCell(59);
 			XSSFCell stp = empDataRow.createCell(48);
 			XSSFCell mode2 = empDataRow.createCell(49);
 			XSSFCell agentCode = empDataRow.createCell(50);
 			XSSFCell pbCases = empDataRow.createCell(51);
 			XSSFCell accountNo = empDataRow.createCell(52);
 			XSSFCell ifscCode = empDataRow.createCell(53);
 			XSSFCell nmCode = empDataRow.createCell(54);
 			XSSFCell mode = empDataRow.createCell(55);
 			XSSFCell re1Checking = empDataRow.createCell(56);
 			XSSFCell ownership = empDataRow.createCell(57);
 			XSSFCell firstRemark = empDataRow.createCell(58);
 			XSSFCell lastRemark = empDataRow.createCell(59);
 				

 		// ✅ ACTIVE 61 COLUMNS (PROPER ORDER)

 			recdate.setCellValue(data.getRecvddatedateformat());
 			calllogdate.setCellValue(data.getCalllogDate());
 			calltype.setCellValue(data.getCalltype());
 			subtype.setCellValue(data.getSubtype());
 			callcategory.setCellValue(data.getCallcategory());
 			callid.setCellValue(data.getCallid());
 			policyno.setCellValue(data.getPolicyno());
 			owner.setCellValue(data.getOwner());
 			callsource.setCellValue(data.getCallsource());
 			location1.setCellValue(data.getLocation1());
 			state.setCellValue(data.getState());
 			custid.setCellValue(data.getCustid());
 			applicationNo.setCellValue(data.getApplicationno());
 			expectedClosureDate.setCellValue(data.getExpectedclosuredatetime());
 			days.setCellValue(data.getDays());
 			dayAgeing.setCellValue(data.getDayAgeing());
 			ageing.setCellValue(data.getAgeing());
 			escAge.setCellValue(data.getEscage());
 			tatStatus.setCellValue(data.getTatstatus());
 			recvdby.setCellValue(data.getRecvdby());
 			callSourceRef.setCellValue(data.getCallsourceref());
 			prodcode.setCellValue(data.getProdcode());
 			nri.setCellValue(data.getNri());

 			policyStatus.setCellValue(data.getContractPolicy_status());
 			amount.setCellValue(data.getAmount());
 			star.setCellValue("**");
 			holdReason.setCellValue(data.getHoldReason());
 			holdReleaseDate.setCellValue(data.getHoldDate());
 			prn.setCellValue(data.getPrn());
 			medicalCharges.setCellValue(data.getMedicalCharges());
 			medicalFlag.setCellValue(data.getMedicalFlag());
 			finalAmount.setCellValue(data.getFinalAmount());
 		//	medical.setCellValue(data.getMedical());
 			mailReceived.setCellValue(data.getMedicalMailReceived());

 			authDate.setCellValue(data.getAuthDate());
 			disbursalDate.setCellValue(data.getDisbursalDate());
 			remarks.setCellValue(data.getRemarks());
 			finalRemarks.setCellValue(data.getFinalRemark());
 			callCloseAssignmentDate.setCellValue(data.getCallCloseDate());
 			thirdPartyCase.setCellValue(data.getThirdPartyCase());

 			delayReason.setCellValue(data.getDelayReason());

 			disbursalStatus.setCellValue(data.getDisbursalStatus());
 			ipru.setCellValue(data.getIpru());
 			assignmentDate.setCellValue(data.getAssignmentDate());
 			assignmentRemark.setCellValue(data.getAssignmentRemark());
 			holdCallId1.setCellValue(data.getHoldcallid1());
 			holdOwnership1.setCellValue(data.getHoldowner1());
 			holdDate1.setCellValue(data.getHoldDate1());
 			callReceivedBy1.setCellValue(data.getCallReceivedBy1());

 			//holdDate2.setCellValue(data.getHoldDate2());

 			stp.setCellValue(data.getStp());
 			mode2.setCellValue(data.getMode2());
 			agentCode.setCellValue(data.getAgentCode());
 			pbCases.setCellValue(data.getPbCases());
 			accountNo.setCellValue(data.getAccountNo());
 			ifscCode.setCellValue(data.getIfscCode());
 			nmCode.setCellValue(data.getNmCode());
 			mode.setCellValue(data.getMode());
 			re1Checking.setCellValue(data.getRe1Checking());
 			ownership.setCellValue(data.getOwnership());
 			firstRemark.setCellValue(data.getFirstRemark());
 			lastRemark.setCellValue(data.getLastRemark());

 			// callAlerts.setCellValue(data.getCallAlerts());
 			// clientIndicator.setCellValue(data.getClientIndicator());
 			// reprocessPrnCreationDate.setCellValue(data.getReprocessPrnCreationDate());
 			// standardRemarks.setCellValue(data.getStandardRemarks());
 			// callClosedAgeing.setCellValue(data.getCallClosedAgeing());
 			// holdCallId2.setCellValue(data.getHoldcallid2());
 			// holdOwnership2.setCellValue(data.getHoldowner2());
 			// callReceivedBy2.setCellValue(data.getCallReceivedBy2());
 			// holdCallId3.setCellValue(data.getHoldcallid3());
 			// holdOwnership3.setCellValue(data.getHoldowner3());
 			
 			recdate.setCellStyle(style1);
 			calllogdate.setCellStyle(style1);
 			calltype.setCellStyle(style1);
 			subtype.setCellStyle(style1);
 			callcategory.setCellStyle(style1);
 			callid.setCellStyle(style1);
 			policyno.setCellStyle(style1);
 			owner.setCellStyle(style1);
 			callsource.setCellStyle(style1);
 			location1.setCellStyle(style1);
 			state.setCellStyle(style1);
 			custid.setCellStyle(style1);
 			applicationNo.setCellStyle(style1);
 			expectedClosureDate.setCellStyle(style1);
 			days.setCellStyle(style1);
 			dayAgeing.setCellStyle(style1);
 			ageing.setCellStyle(style1);
 			escAge.setCellStyle(style1);
 			tatStatus.setCellStyle(style1);
 			recvdby.setCellStyle(style1);
 			callSourceRef.setCellStyle(style1);
 			prodcode.setCellStyle(style1);
 			nri.setCellStyle(style1);
// 			callAlerts.setCellStyle(style1);
// 			clientIndicator.setCellStyle(style1);
 			policyStatus.setCellStyle(style1);
 			amount.setCellStyle(style1);
 			star.setCellStyle(style1);
 			holdReason.setCellStyle(style1);
 			holdReleaseDate.setCellStyle(style1);
 			prn.setCellStyle(style1);
 			medicalCharges.setCellStyle(style1);
 			medicalFlag.setCellStyle(style1);
 			finalAmount.setCellStyle(style1);
 		//	medical.setCellStyle(style1);
 			mailReceived.setCellStyle(style1);
 		//	reprocessPrnCreationDate.setCellStyle(style1);
 			authDate.setCellStyle(style1);
 			disbursalDate.setCellStyle(style1);
 			remarks.setCellStyle(style1);
 			finalRemarks.setCellStyle(style1);
 			callCloseAssignmentDate.setCellStyle(style1);
 			thirdPartyCase.setCellStyle(style1);
 		//	standardRemarks.setCellStyle(style1);
 			delayReason.setCellStyle(style1);
 		//	callClosedAgeing.setCellStyle(style1);
 			disbursalStatus.setCellStyle(style1);
 			ipru.setCellStyle(style1);
 			assignmentDate.setCellStyle(style1);
 			assignmentRemark.setCellStyle(style1);
 			holdCallId1.setCellStyle(style1);
 			holdOwnership1.setCellStyle(style1);
 			holdDate1.setCellStyle(style1);
 			callReceivedBy1.setCellStyle(style1);
 		//	holdCallId2.setCellStyle(style1);
 		//	holdOwnership2.setCellStyle(style1);
 		//	holdDate2.setCellStyle(style1);
 		//	callReceivedBy2.setCellStyle(style1);
 		//	holdCallId3.setCellStyle(style1);
 		//	holdOwnership3.setCellStyle(style1);
 			stp.setCellStyle(style1);
 			mode2.setCellStyle(style1);
 			agentCode.setCellStyle(style1);
 			pbCases.setCellStyle(style1);
 			accountNo.setCellStyle(style1);
 			ifscCode.setCellStyle(style1);
 			nmCode.setCellStyle(style1);
 			mode.setCellStyle(style1);
 			re1Checking.setCellStyle(style1);
 			ownership.setCellStyle(style1);
 			firstRemark.setCellStyle(style1);
 			lastRemark.setCellStyle(style1);
 			
		  	}

	
	for (int i = 0; i <= 71; i++) {             //added
	    sheet.autoSizeColumn(i);
	}

//	// 👇 phir workbook write
//	   workbook.write(fileOut);

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				 
//				"//C://Users/DELL/Desktop/branch/MISNBR" + today + ".xlsx")) {

			//	"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today + ".xlsx")) {
			
			"C:\\NBROUTPUT\\NBR_MIS_" + today + ".xlsx")) {
			workbook.write(outputStream);
			
			String fileName ="C:\\\\NBROUTPUT\\\\NBR_MIS_" + today 
		//	String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today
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
