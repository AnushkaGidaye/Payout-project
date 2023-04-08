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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportHoldBifurcation;

@Service
public class HoldBifurcation_Export implements ExportProcessor {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate,HttpSession s) throws IOException {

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
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("CALL_ID");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Hold Date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Till Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Ageing");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("CONTRACT_NO");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("SOURCE");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("CALLTYPE");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("SUBTYPE");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("RECVDBY");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("CALLDESC");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Ownership");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Department");
		headerCell12.setCellStyle(style);

		List<ExportHoldBifurcation> transactionList = Companyinitiateexportservice.holdbifurcation(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell holddate = empDataRow.createCell(1);
			XSSFCell tilldate = empDataRow.createCell(2);
			XSSFCell ageing = empDataRow.createCell(3);
			XSSFCell contractno = empDataRow.createCell(4);
			XSSFCell source = empDataRow.createCell(5);
			XSSFCell calltype = empDataRow.createCell(6);
			XSSFCell subtype = empDataRow.createCell(7);
			XSSFCell recvdby = empDataRow.createCell(8);
			XSSFCell calldesc = empDataRow.createCell(9);
			XSSFCell ownership = empDataRow.createCell(10);
			XSSFCell department = empDataRow.createCell(11);

			callid.setCellValue(transactionList.get(row - 1).getCallid());
			holddate.setCellValue(transactionList.get(row - 1).getHolddate());
			tilldate.setCellValue(transactionList.get(row - 1).getTilldate());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			contractno.setCellValue(transactionList.get(row - 1).getContractno());
			source.setCellValue(transactionList.get(row - 1).getSource());
			calltype.setCellValue(transactionList.get(row - 1).getCalltype());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			recvdby.setCellValue(transactionList.get(row - 1).getRecvdby());
			calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			department.setCellValue(transactionList.get(row - 1).getDepartment());

			callid.setCellStyle(style1);
			holddate.setCellStyle(style1);
			tilldate.setCellStyle(style1);
			ageing.setCellStyle(style1);
			contractno.setCellStyle(style1);
			source.setCellStyle(style1);
			calltype.setCellStyle(style1);
			subtype.setCellStyle(style1);
			recvdby.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			ownership.setCellStyle(style1);
			department.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/Payment Creation/Pay_Mandate_ATT_Payment_CR_FC24 "
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/Payment Creation/Pay_Mandate_ATT_Payment_CR_FC24 "
					+ today + ".xlsx";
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
