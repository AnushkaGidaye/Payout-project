package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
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

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportAnnuityFile;

public class Annuity_FileExport implements ExportProcessor{
	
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
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);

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

		headerCell1.setCellValue("CONTRACT_NUMBER");
		headerCell1.setCellStyle(style3);

		headerCell2.setCellValue("MATURITY_DATE");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("TYPE");
		headerCell3.setCellStyle(style3);

		headerCell4.setCellValue("APP NO");
		headerCell4.setCellStyle(style3);

		headerCell5.setCellValue("Calldesc");
		headerCell5.setCellStyle(style3);

		headerCell6.setCellValue("Recvd(D)");
		headerCell6.setCellStyle(style3);

		headerCell7.setCellValue("EPM A/c");
		headerCell7.setCellStyle(style3);

		headerCell8.setCellValue("TRUE/FASLE");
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

		headerCell15.setCellValue("IFSC CODE");
		headerCell15.setCellStyle(style3);

		headerCell16.setCellValue("New IFSC");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Type");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Mode");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("NM CODE");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Death Date");
		headerCell20.setCellStyle(style3);

		headerCell21.setCellValue("Srcebus");
		headerCell21.setCellStyle(style5);

		headerCell22.setCellValue("Trustee client id");
		headerCell22.setCellStyle(style5);

		headerCell23.setCellValue("Trustee Name");
		headerCell23.setCellStyle(style5);

		headerCell24.setCellValue("Assignee id");
		headerCell24.setCellStyle(style6);

		headerCell25.setCellValue("Assignee name");
		headerCell25.setCellStyle(style6);

		headerCell26.setCellValue("Client Number");
		headerCell26.setCellStyle(style6);

		headerCell27.setCellValue("Cust Full Name");
		headerCell27.setCellStyle(style6);

		headerCell28.setCellValue("RS1 name ");
		headerCell28.setCellStyle(style3);

		headerCell29.setCellValue("RS1 STATUS");
		headerCell29.setCellStyle(style3);

		headerCell30.setCellValue("Remark");
		headerCell30.setCellStyle(style3);

		List<ExportAnnuityFile> transactionList = annuityServices.annuityFile(startdate, enddate);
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

			chdrnum.setCellStyle(style3);
			repnum.setCellStyle(style3);
			applicationno.setCellStyle(style3);
			regpayfreq.setCellStyle(style3);
			nextpaydate.setCellStyle(style3);
			duedate.setCellStyle(style3);
			calldesc.setCellStyle(style3);
			recvd.setCellStyle(style3);
			mandaterefno.setCellStyle(style3);
			reqntype.setCellStyle(style3);
			effectivedate.setCellStyle(style3);
			bankacc.setCellStyle(style3);
			bankaccno.setCellStyle(style3);
			mandatestatus.setCellStyle(style3);
			ifsc.setCellStyle(style3);
			mergerifsc.setCellStyle(style3);
			deathdate.setCellStyle(style3);
			customerclientnumber.setCellStyle(style3);
			custfullname.setCellStyle(style3);
			rs1name.setCellStyle(style3);
			remarkoners.setCellStyle(style3);
			remark.setCellStyle(style3);

		}
		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/Companyinitiated/payout/Output/Payout File.xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/Companyinitiated/payout/Output/Payout File.xlsx";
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
