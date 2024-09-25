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
import com.prodata.Payoutprocess.model.PbModel;
import com.prodata.Payoutprocess.repo.PolicyBajarRepo;

@Service
public class PBMisExportController implements ExportProcessor{

	
	@Autowired
	PolicyBajarRepo policyBajarRepo;
	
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

		List<PbModel> transactionList = policyBajarRepo.pbMis();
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

				"//192.168.6.211//Upload/FinopsMISAutomation/Output/PBMis" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/FinopsMISAutomation/Output/PBMis" + today + ".xlsx";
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

