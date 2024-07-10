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

import com.prodata.Payoutprocess.model.WebReversalMasterModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.ExportProcess;



@Service
public class WebReversalMasterExport implements ExportProcess {

	@Autowired
	DisbursalRepo disbursalRepo;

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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);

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

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Month");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("BENFCNAME");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("PRN");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Count IF");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policy No");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Count IF");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Amount");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Net Amt");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("TDS AMT");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Client No");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Payment Type");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("POSTDATE");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("REQNTYPE");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("DDPAYLOC");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("MICR");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("BANKACCKEY");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Countif");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Gateway");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Decision/Reason");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Remarks");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Status");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Receipt No");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Cheque Type");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Receipt Passed on");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Cancel Receipt No");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Receipt Cancellation");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("IBK Upload file");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Debit date");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("ARN NO");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Remark");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Application no");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Final Remark");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("REVERSAL STATUS");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("Auth Code");
		headerCell35.setCellStyle(style);

		List<WebReversalMasterModel> transactionList = disbursalRepo.webReversalfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell month = empDataRow.createCell(1);
			XSSFCell benfcname = empDataRow.createCell(2);
			XSSFCell prn = empDataRow.createCell(3);
			XSSFCell countif = empDataRow.createCell(4);
			XSSFCell policyno = empDataRow.createCell(5);
			XSSFCell countifG = empDataRow.createCell(6);
			XSSFCell amount = empDataRow.createCell(7);
			XSSFCell netamt = empDataRow.createCell(8);
			XSSFCell tdsamt = empDataRow.createCell(9);
			XSSFCell clientno = empDataRow.createCell(10);
			XSSFCell paymenttype = empDataRow.createCell(11);
			XSSFCell postdate = empDataRow.createCell(12);
			XSSFCell reqntype = empDataRow.createCell(13);
			XSSFCell ddpayloc = empDataRow.createCell(14);
			XSSFCell micr = empDataRow.createCell(15);
			XSSFCell bankacckey = empDataRow.createCell(16);
			XSSFCell countifR = empDataRow.createCell(17);
			XSSFCell gateway = empDataRow.createCell(18);
			XSSFCell reason = empDataRow.createCell(19);
			XSSFCell remarks = empDataRow.createCell(20);
			XSSFCell status = empDataRow.createCell(21);
			XSSFCell receiptno = empDataRow.createCell(22);
			XSSFCell chequetype = empDataRow.createCell(23);
			XSSFCell receiptpassedon = empDataRow.createCell(24);
			XSSFCell cancelreceiptno = empDataRow.createCell(25);
			XSSFCell receiptcancellation = empDataRow.createCell(26);
			XSSFCell ibkuploadfile = empDataRow.createCell(27);
			XSSFCell debitdate = empDataRow.createCell(28);
			XSSFCell arnno = empDataRow.createCell(29);
			XSSFCell remark = empDataRow.createCell(30);
			XSSFCell applicationno = empDataRow.createCell(31);
			XSSFCell finalremark = empDataRow.createCell(32);
			XSSFCell reversalstatus = empDataRow.createCell(33);
			XSSFCell authcode = empDataRow.createCell(34);

			date.setCellValue(transactionList.get(row - 1).getDate());
			month.setCellValue(transactionList.get(row - 1).getMonth());
			benfcname.setCellValue(transactionList.get(row - 1).getBenfcName());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			countif.setCellValue(transactionList.get(row - 1).getCountIf());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyNo());
			countifG.setCellValue(transactionList.get(row - 1).getCountIfG());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			netamt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsamt.setCellValue(transactionList.get(row - 1).getTdsAmt());
			clientno.setCellValue(transactionList.get(row - 1).getClientNo());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymentType());
			postdate.setCellValue(transactionList.get(row - 1).getPostDate());
			reqntype.setCellValue(transactionList.get(row - 1).getReqnType());
			ddpayloc.setCellValue(transactionList.get(row - 1).getDdpayloc());
			micr.setCellValue(transactionList.get(row - 1).getMicr());
			bankacckey.setCellValue(transactionList.get(row - 1).getBankAccKey());
			countifR.setCellValue(transactionList.get(row - 1).getCountifR());
			gateway.setCellValue(transactionList.get(row - 1).getGateway());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			receiptno.setCellValue(transactionList.get(row - 1).getReceiptNo());
			chequetype.setCellValue(transactionList.get(row - 1).getChequeType());
			receiptpassedon.setCellValue(transactionList.get(row - 1).getReceiptPassedOn());
			cancelreceiptno.setCellValue(transactionList.get(row - 1).getCancelReceiptNo());
			receiptcancellation.setCellValue(transactionList.get(row - 1).getReceiptCancellation());
			ibkuploadfile.setCellValue(transactionList.get(row - 1).getIbkUploadFile());
			debitdate.setCellValue(transactionList.get(row - 1).getDebitDate());
			arnno.setCellValue(transactionList.get(row - 1).getArnNo());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationNo());
			finalremark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			reversalstatus.setCellValue(transactionList.get(row - 1).getReversalStatus());
			authcode.setCellValue(transactionList.get(row - 1).getAuthCode());

			date.setCellStyle(style1);

			month.setCellStyle(style1);
			benfcname.setCellStyle(style1);
			prn.setCellStyle(style1);
			countif.setCellStyle(style1);
			policyno.setCellStyle(style1);
			countifG.setCellStyle(style1);
			amount.setCellStyle(style1);
			netamt.setCellStyle(style1);
			tdsamt.setCellStyle(style1);
			clientno.setCellStyle(style1);
			paymenttype.setCellStyle(style1);
			postdate.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			ddpayloc.setCellStyle(style1);
			micr.setCellStyle(style1);
			bankacckey.setCellStyle(style1);
			countifR.setCellStyle(style1);
			gateway.setCellStyle(style1);
			reason.setCellStyle(style1);
			remarks.setCellStyle(style1);
			status.setCellStyle(style1);
			receiptno.setCellStyle(style1);
			chequetype.setCellStyle(style1);
			receiptpassedon.setCellStyle(style1);
			cancelreceiptno.setCellStyle(style1);
			receiptcancellation.setCellStyle(style1);
			ibkuploadfile.setCellStyle(style1);
			debitdate.setCellStyle(style1);
			arnno.setCellStyle(style1);
			remark.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			finalremark.setCellStyle(style1);
			reversalstatus.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/WebReversalMaster_" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/WebReversalMaster_"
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
