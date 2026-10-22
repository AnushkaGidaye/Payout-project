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
public class NBR_Split implements ExportProcessor {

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

		rowHeader.setHeightInPoints(17); //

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
		style.setWrapText(false); //

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Subtype");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Call category");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call id");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Policy no");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Cust id");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Owner Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Policy amount");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Policy Status");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Call desc");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Amount1");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Authcode1");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Cheque type1");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("NM code1");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("PRN1");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Amount2");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Authcode2");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Cheque type2");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("NM code2");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("PRN2");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Amount3");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Authcode3");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Cheque type3");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("NM code3");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("PRN3");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Amount4");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Authcode4");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Cheque type4");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("NM code4");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("PRN4");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Amount5");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Authcode5");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Cheque type5");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("NM code5");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("PRN5");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("Amount6");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Authcode6");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Cheque type6");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("NM code6");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("PRN6");
		headerCell39.setCellStyle(style);

		List<NbrModel> transactionList = NbrRepo.NBR_SplitFile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			NbrModel data = transactionList.get(row - 1);

			XSSFCell subtype = empDataRow.createCell(0);
			XSSFCell callCategory = empDataRow.createCell(1);
			XSSFCell callid = empDataRow.createCell(2);
			XSSFCell policyno = empDataRow.createCell(3);
			XSSFCell custid = empDataRow.createCell(4);
			XSSFCell ownername = empDataRow.createCell(5);
			XSSFCell policyamount = empDataRow.createCell(6);
			XSSFCell policystatus = empDataRow.createCell(7);
			XSSFCell calldesc = empDataRow.createCell(8);
			XSSFCell amount1 = empDataRow.createCell(9);
			XSSFCell authcode1 = empDataRow.createCell(10);
			XSSFCell chequetype1 = empDataRow.createCell(11);
			XSSFCell nmcode1 = empDataRow.createCell(12);
			XSSFCell prn1 = empDataRow.createCell(13);
			XSSFCell amount2 = empDataRow.createCell(14);
			XSSFCell authcode2 = empDataRow.createCell(15);
			XSSFCell chequetype2 = empDataRow.createCell(16);
			XSSFCell nmcode2 = empDataRow.createCell(17);
			XSSFCell prn2 = empDataRow.createCell(18);
			XSSFCell amount3 = empDataRow.createCell(19);
			XSSFCell authcode3 = empDataRow.createCell(20);
			XSSFCell chequetype3 = empDataRow.createCell(21);
			XSSFCell nmcode3 = empDataRow.createCell(22);
			XSSFCell prn3 = empDataRow.createCell(23);
			XSSFCell amount4 = empDataRow.createCell(24);
			XSSFCell authcode4 = empDataRow.createCell(25);
			XSSFCell chequetype4 = empDataRow.createCell(26);
			XSSFCell nmcode4 = empDataRow.createCell(27);
			XSSFCell prn4 = empDataRow.createCell(28);
			XSSFCell amount5 = empDataRow.createCell(29);
			XSSFCell authcode5 = empDataRow.createCell(30);
			XSSFCell chequetype5 = empDataRow.createCell(31);
			XSSFCell nmcode5 = empDataRow.createCell(32);
			XSSFCell prn5 = empDataRow.createCell(33);
			XSSFCell amount6 = empDataRow.createCell(34);
			XSSFCell authcode6 = empDataRow.createCell(35);
			XSSFCell chequetype6 = empDataRow.createCell(36);
			XSSFCell nmcode6 = empDataRow.createCell(37);
			XSSFCell prn6 = empDataRow.createCell(38);

			subtype.setCellValue(data.getSubtype());
			callCategory.setCellValue(data.getCallcategory());
			callid.setCellValue(data.getCallid());
			policyno.setCellValue(data.getPolicyno());
			custid.setCellValue(data.getCustid());
			ownername.setCellValue(data.getOwnername());
			policyamount.setCellValue(data.getPolicyamount());
			policystatus.setCellValue(data.getPolicystatus());
			calldesc.setCellValue(data.getCalldesc());
			amount1.setCellValue(data.getAmount1());
			authcode1.setCellValue(data.getAuthcode1());
			chequetype1.setCellValue(data.getChequetype1());
			nmcode1.setCellValue(data.getNmcode1());
			prn1.setCellValue(data.getPrn1());
			amount2.setCellValue(data.getAmount2());
			authcode2.setCellValue(data.getAuthcode2());
			chequetype2.setCellValue(data.getChequetype2());
			nmcode2.setCellValue(data.getNmcode2());
			prn2.setCellValue(data.getPrn2());

			amount3.setCellValue(data.getAmount3());
			authcode3.setCellValue(data.getAuthcode3());
			chequetype3.setCellValue(data.getChequetype3());
			nmcode3.setCellValue(data.getNmcode3());
			prn3.setCellValue(data.getPrn3());

			amount4.setCellValue(data.getAmount4());
			authcode4.setCellValue(data.getAuthcode4());
			chequetype4.setCellValue(data.getChequetype4());
			nmcode4.setCellValue(data.getNmcode4());
			prn4.setCellValue(data.getPrn4());

			amount5.setCellValue(data.getAmount5());
			authcode5.setCellValue(data.getAuthcode5());
			chequetype5.setCellValue(data.getChequetype5());
			nmcode5.setCellValue(data.getNmcode5());
			prn5.setCellValue(data.getPrn5());

			amount6.setCellValue(data.getAmount6());
			authcode6.setCellValue(data.getAuthcode6());
			chequetype6.setCellValue(data.getChequetype6());
			nmcode6.setCellValue(data.getNmcode6());
			prn6.setCellValue(data.getPrn6());

			subtype.setCellStyle(style1);
			callCategory.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			custid.setCellStyle(style1);
			ownername.setCellStyle(style1);
			policyamount.setCellStyle(style1);
			policystatus.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			amount1.setCellStyle(style1);
			authcode1.setCellStyle(style1);
			chequetype1.setCellStyle(style1);
			nmcode1.setCellStyle(style1);
			prn1.setCellStyle(style1);
			amount2.setCellStyle(style1);
			authcode2.setCellStyle(style1);
			chequetype2.setCellStyle(style1);
			nmcode2.setCellStyle(style1);
			prn2.setCellStyle(style1);

			amount3.setCellStyle(style1);
			authcode3.setCellStyle(style1);
			chequetype3.setCellStyle(style1);
			nmcode3.setCellStyle(style1);
			prn3.setCellStyle(style1);

			amount4.setCellStyle(style1);
			authcode4.setCellStyle(style1);
			chequetype4.setCellStyle(style1);
			nmcode4.setCellStyle(style1);
			prn4.setCellStyle(style1);

			amount5.setCellStyle(style1);
			authcode5.setCellStyle(style1);
			chequetype5.setCellStyle(style1);
			nmcode5.setCellStyle(style1);
			prn5.setCellStyle(style1);

			amount6.setCellStyle(style1);
			authcode6.setCellStyle(style1);
			chequetype6.setCellStyle(style1);
			nmcode6.setCellStyle(style1);
			prn6.setCellStyle(style1);

		}

		for (int i = 0; i <= 71; i++) { // added
			sheet.autoSizeColumn(i);
		}

//	   workbook.write(fileOut);

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

//				"//C://Users/DELL/Desktop/branch/MISNBR" + today + ".xlsx")) {

				// "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MISNBR" + today +
				// ".xlsx")) {

				"C:\\NBROUTPUT\\NBR_Split_" + today + ".xlsx")) {
			workbook.write(outputStream);

			String fileName = "C:\\\\NBROUTPUT\\\\NBR_Split_" + today
			// String fileName = "//192.168.6.211//upload/payout/Cncbased
			// Export/FL-CFI/MISNBR" + today
					+ ".xlsx";

			File file = new File(fileName);
			// System.out.println("file name is............. " + file);
			String filename = file.toString();
			// System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}
}
