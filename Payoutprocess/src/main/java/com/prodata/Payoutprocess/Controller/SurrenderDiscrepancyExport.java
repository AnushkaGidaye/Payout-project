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
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service
public class SurrenderDiscrepancyExport implements ExportProcessor {

	@Autowired
	SurrenderRepo surrenderRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();XSSFSheet sheet = workbook.createSheet("Data");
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
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Inward Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("RecvdDate");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Subtype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("CallCategory");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call ID");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policy No.");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Policy Status.");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Call Source");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Location");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("State");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Applicationno");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Days");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Ageing");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Prodcode");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Lpps");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Vendor");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Ownership");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Remark");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Final Remark");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Reason");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("PRN");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Payment Date");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Payment Reason");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Reversal Reason");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Assignment Remark");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Assignment Date");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Email Out Date");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("LDR Date");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("TOF Cases");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("TOF PRN");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("1 Rs Status");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Repat Status");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("MWPA");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Hold Remark");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("Hold Till Date");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Hold Call");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Hold Remark Old");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("Channel");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Client Changes");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Name Confirmation");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("Call Closed Reason");
		headerCell41.setCellStyle(style);
		
		List<SurrenderModel> transactionList = surrenderRepo.SurrenderDiscExport();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);


			XSSFCell inwarddate = empDataRow.createCell(0);
			XSSFCell recvddate = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callcategory = empDataRow.createCell(3);
			XSSFCell callid = empDataRow.createCell(4);
			XSSFCell policyno = empDataRow.createCell(5);
			XSSFCell policystatus = empDataRow.createCell(6);
			XSSFCell callsource = empDataRow.createCell(7);
			XSSFCell location = empDataRow.createCell(8);
			XSSFCell state = empDataRow.createCell(9);
			XSSFCell applicationno = empDataRow.createCell(10);
			XSSFCell days = empDataRow.createCell(11);
			XSSFCell ageing = empDataRow.createCell(12);
			XSSFCell prodcode = empDataRow.createCell(13);
			XSSFCell lpps = empDataRow.createCell(14);
			XSSFCell vendor = empDataRow.createCell(15);
			XSSFCell ownership = empDataRow.createCell(16);
			XSSFCell remark = empDataRow.createCell(17);
			XSSFCell remarkFinal = empDataRow.createCell(18);

			XSSFCell reason = empDataRow.createCell(19);
			XSSFCell prn = empDataRow.createCell(20);
			XSSFCell paymentdate = empDataRow.createCell(21);
			XSSFCell paymentreason = empDataRow.createCell(22);
			XSSFCell reversalreason = empDataRow.createCell(23);
			XSSFCell assignmentremark = empDataRow.createCell(24);
			XSSFCell assignmentdate = empDataRow.createCell(25);
			XSSFCell emailoutdate = empDataRow.createCell(26);
			XSSFCell ldrdate = empDataRow.createCell(27);
			XSSFCell tofcase = empDataRow.createCell(28);
			XSSFCell tofprn = empDataRow.createCell(29);
			XSSFCell onersstatus = empDataRow.createCell(30);
			XSSFCell repatstatus = empDataRow.createCell(31);
			XSSFCell mwpa = empDataRow.createCell(32);
			XSSFCell holdremark = empDataRow.createCell(33);
			XSSFCell holdtilldate = empDataRow.createCell(34);
			XSSFCell holdcall = empDataRow.createCell(35);
			XSSFCell holdremarkOld = empDataRow.createCell(36);
			XSSFCell channel = empDataRow.createCell(37);
			XSSFCell clientchanges = empDataRow.createCell(38);
			XSSFCell nameconfirmation = empDataRow.createCell(39);
			XSSFCell callclosedreason = empDataRow.createCell(40);

			inwarddate.setCellValue(transactionList.get(row - 1).getTodaydate());
			recvddate.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callcategory.setCellValue(transactionList.get(row - 1).getCallcategory());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			policystatus.setCellValue(transactionList.get(row - 1).getPolicyStatus());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			location.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			prodcode.setCellValue(transactionList.get(row - 1).getProdcode());
			lpps.setCellValue(transactionList.get(row - 1).getLpps_amount() == null ? null
					: transactionList.get(row - 1).getLpps_amount());

//			lpps.setCellType(Cell.CELL_TYPE_BOOLEAN);;
			CellStyle styleLpps = workbook.createCellStyle();
			styleLpps.setDataFormat(workbook.createDataFormat().getFormat("@"));
			lpps.setCellStyle(styleLpps);

			// ...
//			lpps.setCellValue(Double.parseDouble(transactionList.get(row - 1).getLpps_amount()));
			// ...

			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			ownership.setCellValue(transactionList.get(row - 1).getOwner());
			remark.setCellValue(transactionList.get(row - 1).getRemark());

			remarkFinal.setCellValue(transactionList.get(row - 1).getFinalRemark());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			paymentdate.setCellValue(transactionList.get(row - 1).getPatmentDate());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			reversalreason.setCellValue(transactionList.get(row - 1).getReversalReason());
			assignmentremark.setCellValue(transactionList.get(row - 1).getAssignmentremark());
			assignmentdate.setCellValue(transactionList.get(row - 1).getAssignmentdate());
			emailoutdate.setCellValue(transactionList.get(row - 1).getEmailoutdate());
			ldrdate.setCellValue(transactionList.get(row - 1).getLdrDate());
			tofcase.setCellValue(transactionList.get(row - 1).getTofCase());
			tofprn.setCellValue(transactionList.get(row - 1).getTofprn());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			repatstatus.setCellValue(transactionList.get(row - 1).getRepatstatus());
			mwpa.setCellValue(transactionList.get(row - 1).getMwpa());
			holdremark.setCellValue(transactionList.get(row - 1).getHoldsubtype());
			holdtilldate.setCellValue(transactionList.get(row - 1).getHoldTilldate());
			holdcall.setCellValue(transactionList.get(row - 1).getHoldcallid());
			holdremarkOld.setCellValue(transactionList.get(row - 1).getHoldsubtypeold());
			channel.setCellValue(transactionList.get(row - 1).getChannel());
			clientchanges.setCellValue(transactionList.get(row - 1).getClientchanges());
			nameconfirmation.setCellValue(transactionList.get(row - 1).getNameconfirmation());
			callclosedreason.setCellValue(transactionList.get(row - 1).getCallClosedreason());

			inwarddate.setCellStyle(style1);
			recvddate.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callcategory.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			callsource.setCellStyle(style1);
			location.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			prodcode.setCellStyle(style1);
			lpps.setCellStyle(style1);
			vendor.setCellStyle(style1);
			ownership.setCellStyle(style1);
			remark.setCellStyle(style1);
			remarkFinal.setCellStyle(style1);
			prn.setCellStyle(style1);
			paymentdate.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			reversalreason.setCellStyle(style1);
			assignmentremark.setCellStyle(style1);
			assignmentdate.setCellStyle(style1);
			emailoutdate.setCellStyle(style1);
			tofcase.setCellStyle(style1);
			tofprn.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			repatstatus.setCellStyle(style1);
			mwpa.setCellStyle(style1);
			holdremark.setCellStyle(style1);
			holdcall.setCellStyle(style1);
			channel.setCellStyle(style1);
			clientchanges.setCellStyle(style1);
			nameconfirmation.setCellStyle(style1);
			policystatus.setCellStyle(style1);
			reason.setCellStyle(style1);
			holdremarkOld.setCellStyle(style1);
			state.setCellStyle(style1);
			ldrdate.setCellStyle(style1);
			callclosedreason.setCellStyle(style1);
			holdtilldate.setCellStyle(style1);


		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Surrender Discrepancy Export_" + today
						+ ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Surrender Discrepancy Export_"
					+ today + ".xlsx";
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
