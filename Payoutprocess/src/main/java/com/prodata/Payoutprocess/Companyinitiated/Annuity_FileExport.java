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

 		headerCell4.setCellValue("NEXT_PAYDATE");
		headerCell4.setCellStyle(style3);
		
		headerCell5.setCellValue("REGPAYFREQ");
		headerCell5.setCellStyle(style3);

		headerCell6.setCellValue("Calldesc");
		headerCell6.setCellStyle(style3);

  		headerCell7.setCellValue("Recvd(D)");
		headerCell7.setCellStyle(style3);

		headerCell8.setCellValue("Mandate Ref No.");
		headerCell8.setCellStyle(style4);

		headerCell9.setCellValue("Reqntype");
		headerCell9.setCellStyle(style4);

		headerCell10.setCellValue("Effective Date");
		headerCell10.setCellStyle(style4);

		headerCell11.setCellValue("Bank Acc");
		headerCell11.setCellStyle(style4);

		headerCell12.setCellValue("Bank AccNo/CrdtCardNo/AnnCardNo/DD");
		headerCell12.setCellStyle(style4);

		headerCell13.setCellValue("Mandate Status");
		headerCell13.setCellStyle(style4);

		headerCell14.setCellValue("IFSC");
		headerCell14.setCellStyle(style3);

		headerCell15.setCellValue("Merger ifsc");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Death Date");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("NM Code");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Mode");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Remark");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("TR Client Number");
		headerCell20.setCellStyle(style);
		
		headerCell21.setCellValue("TR Customer Name");
		headerCell21.setCellStyle(style);
		
		headerCell22.setCellValue("Customer Client Number");
		headerCell22.setCellStyle(style);
		
		headerCell23.setCellValue("Customer Client Number");
		headerCell23.setCellStyle(style);
		  
		headerCell24.setCellValue("Cust Full Name");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Sampling Account Number");
		headerCell25.setCellStyle(style3);

		headerCell26.setCellValue("Original Status");
		headerCell26.setCellStyle(style5);

		headerCell27.setCellValue("Original Name Status");
		headerCell27.setCellStyle(style5);

		headerCell28.setCellValue("Sampling");
		headerCell28.setCellStyle(style5);

		headerCell29.setCellValue("Remark");
		headerCell29.setCellStyle(style5);

		headerCell30.setCellValue("Remark");
		headerCell30.setCellStyle(style5);

		headerCell31.setCellValue("True/False");
		headerCell31.setCellStyle(style5);

		headerCell32.setCellValue("One Rs Name");
		headerCell32.setCellStyle(style5);

		headerCell33.setCellValue("One Rs Account Number");
		headerCell33.setCellStyle(style5);

		headerCell34.setCellValue("One Rs Remark");
		headerCell34.setCellStyle(style5);

 

		
		List<Export_AnnuityFile> transactionList = annuityServices.annuityFile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell chdrnum = empDataRow.createCell(0);
			XSSFCell repnum = empDataRow.createCell(1);
			XSSFCell applicationno = empDataRow.createCell(2);
			XSSFCell nextpaydate = empDataRow.createCell(3);
			XSSFCell regpayfreq = empDataRow.createCell(4);
			XSSFCell calldesc = empDataRow.createCell(5);
			XSSFCell recvd = empDataRow.createCell(6);
 			XSSFCell mandaterefno = empDataRow.createCell(7);
			XSSFCell reqntype = empDataRow.createCell(8);
			XSSFCell effectivedate = empDataRow.createCell(9);
			XSSFCell bankacc = empDataRow.createCell(10);
			XSSFCell bankaccno = empDataRow.createCell(11);
			XSSFCell mandatestatus = empDataRow.createCell(12);
			XSSFCell ifsc = empDataRow.createCell(13);
			XSSFCell mergerifsc = empDataRow.createCell(14);
			XSSFCell deathdate = empDataRow.createCell(15);
			XSSFCell nmcode = empDataRow.createCell(16);
			XSSFCell mode = empDataRow.createCell(17);
			XSSFCell remark = empDataRow.createCell(18);
			XSSFCell trclientid = empDataRow.createCell(19);
			XSSFCell trname = empDataRow.createCell(20);
			XSSFCell deathdate2 = empDataRow.createCell(21);
 			XSSFCell customerclientnumber = empDataRow.createCell(22);
			XSSFCell custfullname = empDataRow.createCell(23);
			XSSFCell samplingAcno = empDataRow.createCell(24);
			XSSFCell ogStatus = empDataRow.createCell(25);
			XSSFCell ogNameStatus = empDataRow.createCell(26);
			XSSFCell sampling = empDataRow.createCell(27);
			XSSFCell remark1 = empDataRow.createCell(28);
			XSSFCell remark2 = empDataRow.createCell(29);
			XSSFCell trueFalse = empDataRow.createCell(30);
			XSSFCell oneRsName = empDataRow.createCell(31);
			XSSFCell oneRsAccountNo = empDataRow.createCell(32);
			XSSFCell oneRsRemark = empDataRow.createCell(33);
  
			chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
			repnum.setCellValue(transactionList.get(row - 1).getRepnum());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			nextpaydate.setCellValue(transactionList.get(row - 1).getNextpaydate());
			regpayfreq.setCellValue(transactionList.get(row - 1).getRegpayfreq());
			calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
			recvd.setCellValue(transactionList.get(row - 1).getRecvd());
			mandaterefno.setCellValue(transactionList.get(row - 1).getMandaterefno());
			reqntype.setCellValue(transactionList.get(row - 1).getReqntype());
			effectivedate.setCellValue(transactionList.get(row - 1).getEffectivedate());
			bankacc.setCellValue(transactionList.get(row - 1).getNmcode());
			bankaccno.setCellValue(transactionList.get(row - 1).getBankaccno());
			mandatestatus.setCellValue(transactionList.get(row - 1).getMandatestatus());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			mergerifsc.setCellValue(transactionList.get(row - 1).getMergerifsc());
			deathdate.setCellValue(transactionList.get(row - 1).getDeathdate());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			trclientid.setCellValue(transactionList.get(row - 1).getTrclientid());
			trname.setCellValue(transactionList.get(row - 1).getTrname());
			deathdate2.setCellValue(transactionList.get(row - 1).getDeathdate2());
			customerclientnumber.setCellValue(transactionList.get(row - 1).getCustomerclientnumber());
			custfullname.setCellValue(transactionList.get(row - 1).getCustfullname());
 			samplingAcno.setCellValue(transactionList.get(row - 1).getSamplingAcno());
			ogStatus.setCellValue(transactionList.get(row - 1).getOgStatus());
			ogNameStatus.setCellValue(transactionList.get(row - 1).getOgNameStatus());
			sampling.setCellValue(transactionList.get(row - 1).getSampling());
			remark1.setCellValue(transactionList.get(row - 1).getRemark1());
			remark2.setCellValue(transactionList.get(row - 1).getRemark2());
			trueFalse.setCellValue(transactionList.get(row - 1).getTrueFalse());
			oneRsName.setCellValue(transactionList.get(row - 1).getRs1name());
			oneRsAccountNo.setCellValue(transactionList.get(row - 1).getOnersAccNo());
			oneRsRemark.setCellValue(transactionList.get(row - 1).getRemarkoners());
			
			
			chdrnum.setCellStyle(style1);
			repnum.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			nextpaydate.setCellStyle(style1);
			regpayfreq.setCellStyle(style1);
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
			nmcode.setCellStyle(style1);
			mode.setCellStyle(style1);
			remark.setCellStyle(style1);
			trclientid.setCellStyle(style1);
			trname.setCellStyle(style1);
			deathdate2.setCellStyle(style1);
			customerclientnumber.setCellStyle(style1);
			samplingAcno.setCellStyle(style1);
			ogStatus.setCellStyle(style1);
			ogNameStatus.setCellStyle(style1);
			sampling.setCellStyle(style1);
			remark1.setCellStyle(style1);
			remark2.setCellStyle(style1);
			trueFalse.setCellStyle(style1);
			oneRsName.setCellStyle(style1);
			oneRsAccountNo.setCellStyle(style1);
			oneRsRemark.setCellStyle(style1);
			
		
			

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
//				"//192.168.6.211//upload/Payout/Coinitiated Export/Annuity File/Annuity File_" + today + ".xlsx")) {
//				"C:\\Upload/SRU/SRUMaterFile_Export_ " + today + ".xlsx")) {
				"C:\\Output\\Annuity_FileExport" + today + ".xlsx")) {


			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/Payout/Coinitiated Export/Annuity File/Annuity File_" + today
//					+ ".xlsx";
//			String fileName = "C:\\Upload/SRU/SRUMaterFile_Export_ " + today + ".xlsx";
			String fileName = "C:\\Output\\Annuity_FileExport" + today + ".xlsx";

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
