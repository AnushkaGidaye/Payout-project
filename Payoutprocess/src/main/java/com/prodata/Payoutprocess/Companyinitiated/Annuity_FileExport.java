package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;

@Service
public class Annuity_FileExport implements ExportProcessor {

	@Autowired
	AnnuityServices annuityServices;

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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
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

		XSSFCellStyle style2 = workbook.createCellStyle();
		style2.setFont(font);
		style2.setDataFormat(fmt2.getFormat("@"));
		style2.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style2.setBorderTop(BorderStyle.THIN);
		style2.setBorderBottom(BorderStyle.THIN);
		style2.setBorderRight(BorderStyle.THIN);
		style2.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style3 = workbook.createCellStyle();
		style3.setFont(font1);
		style3.setDataFormat(fmt2.getFormat("@"));
		style3.setBorderTop(BorderStyle.THIN);
		style3.setBorderBottom(BorderStyle.THIN);
		style3.setBorderRight(BorderStyle.THIN);
		style3.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style4 = workbook.createCellStyle();
		style4.setFont(font1);
		style4.setDataFormat(fmt2.getFormat("@"));
		style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
		style4.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style4.setBorderTop(BorderStyle.THIN);
		style4.setBorderBottom(BorderStyle.THIN);
		style4.setBorderRight(BorderStyle.THIN);
		style4.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style5 = workbook.createCellStyle();
		style5.setFont(font1);
		style5.setDataFormat(fmt2.getFormat("@"));
		style5.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style5.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style5.setBorderTop(BorderStyle.THIN);
		style5.setBorderBottom(BorderStyle.THIN);
		style5.setBorderRight(BorderStyle.THIN);
		style5.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style6 = workbook.createCellStyle();
		style6.setFont(font1);
		style6.setDataFormat(fmt2.getFormat("@"));
		style6.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
		style6.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style6.setBorderTop(BorderStyle.THIN);
		style6.setBorderBottom(BorderStyle.THIN);
		style6.setBorderRight(BorderStyle.THIN);
		style6.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("CHDRNUM");
		headerCell1.setCellStyle(style3);

		headerCell2.setCellValue("Repnum");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Application no");
		headerCell3.setCellStyle(style3);

		headerCell4.setCellValue("REGPAYFREQ");
		headerCell4.setCellStyle(style3);

		headerCell5.setCellValue("NEXT_PAYDATE");
		headerCell5.setCellStyle(style3);

		headerCell6.setCellValue("DUE DATE");
		headerCell6.setCellStyle(style3);

		headerCell7.setCellValue("Calldesc");
		headerCell7.setCellStyle(style3);

		headerCell8.setCellValue("Recvd(D)");
		headerCell8.setCellStyle(style3);

		headerCell9.setCellValue("Mandate Ref No.");
		headerCell9.setCellStyle(style4);

		headerCell10.setCellValue("Reqntype");
		headerCell10.setCellStyle(style4);

		headerCell11.setCellValue("Effective Date");
		headerCell11.setCellStyle(style4);

		headerCell12.setCellValue("Bank Acc");
		headerCell12.setCellStyle(style4);

		headerCell13.setCellValue("Bank AccNo/CrdtCardNo/AnnCardNo/DD");
		headerCell13.setCellStyle(style4);

		headerCell14.setCellValue("Mandate Status");
		headerCell14.setCellStyle(style4);

		headerCell15.setCellValue("IFSC");
		headerCell15.setCellStyle(style3);

		headerCell16.setCellValue("Merger ifsc");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Death Date");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Customer Client Number");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Cust Full Name");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("RS1_Name");
		headerCell20.setCellStyle(style3);

		headerCell21.setCellValue("RemarkOners");
		headerCell21.setCellStyle(style5);

		headerCell22.setCellValue("Remark");
		headerCell22.setCellStyle(style5);

		List<Export_AnnuityFile> transactionList = annuityServices.annuityFile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell chdrnum = empDataRow.createCell(0);
			XSSFCell repnum = empDataRow.createCell(1);
			XSSFCell applicationno = empDataRow.createCell(2);
			XSSFCell regpayfreq = empDataRow.createCell(3);
			XSSFCell nextpaydate = empDataRow.createCell(4);
			XSSFCell duedate = empDataRow.createCell(5);
			XSSFCell calldesc = empDataRow.createCell(6);
			XSSFCell recvd = empDataRow.createCell(7);
			XSSFCell mandaterefno = empDataRow.createCell(8);
			XSSFCell reqntype = empDataRow.createCell(9);
			XSSFCell effectivedate = empDataRow.createCell(10);
			XSSFCell bankacc = empDataRow.createCell(11);
			XSSFCell bankaccno = empDataRow.createCell(12);
			XSSFCell mandatestatus = empDataRow.createCell(13);
			XSSFCell ifsc = empDataRow.createCell(14);
			XSSFCell mergerifsc = empDataRow.createCell(15);
			XSSFCell deathdate = empDataRow.createCell(16);
			XSSFCell customerclientnumber = empDataRow.createCell(17);
			XSSFCell custfullname = empDataRow.createCell(18);
			XSSFCell rs1name = empDataRow.createCell(19);
			XSSFCell remarkoners = empDataRow.createCell(20);
			XSSFCell remark = empDataRow.createCell(21);

			chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
			repnum.setCellValue(transactionList.get(row - 1).getRepnum());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			regpayfreq.setCellValue(transactionList.get(row - 1).getRegpayfreq());
			nextpaydate.setCellValue(transactionList.get(row - 1).getNextpaydate());
			duedate.setCellValue(transactionList.get(row - 1).getDuedate());
			calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
			recvd.setCellValue(transactionList.get(row - 1).getRecvd());
			mandaterefno.setCellValue(transactionList.get(row - 1).getMandaterefno());
			reqntype.setCellValue(transactionList.get(row - 1).getReqntype());
			effectivedate.setCellValue(transactionList.get(row - 1).getEffectivedate());
			bankacc.setCellValue(transactionList.get(row - 1).getBankacc());
			bankaccno.setCellValue(transactionList.get(row - 1).getBankaccno());
			mandatestatus.setCellValue(transactionList.get(row - 1).getMandatestatus());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			mergerifsc.setCellValue(transactionList.get(row - 1).getMergerifsc());
			deathdate.setCellValue(transactionList.get(row - 1).getDeathdate());
			customerclientnumber.setCellValue(transactionList.get(row - 1).getCustomerclientnumber());
			custfullname.setCellValue(transactionList.get(row - 1).getCustfullname());
			rs1name.setCellValue(transactionList.get(row - 1).getRs1name());
			remarkoners.setCellValue(transactionList.get(row - 1).getRemarkoners());
			remark.setCellValue(transactionList.get(row - 1).getRemark());

			chdrnum.setCellStyle(style1);
			repnum.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			regpayfreq.setCellStyle(style1);
			nextpaydate.setCellStyle(style1);
			duedate.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			recvd.setCellStyle(style1);
			mandaterefno.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			effectivedate.setCellStyle(style1);
			bankacc.setCellStyle(style1);
			bankaccno.setCellStyle(style1);
			mandatestatus.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			mergerifsc.setCellStyle(style1);
			deathdate.setCellStyle(style1);
			customerclientnumber.setCellStyle(style1);
			custfullname.setCellStyle(style1);
			rs1name.setCellStyle(style1);
			remarkoners.setCellStyle(style1);
			remark.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/Payout/Coinitiated Export/Annuity File/Annuity File_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/Payout/Coinitiated Export/Annuity File/Annuity File_" + today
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
