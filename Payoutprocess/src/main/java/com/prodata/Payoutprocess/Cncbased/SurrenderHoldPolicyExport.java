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
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;

@Service
public class SurrenderHoldPolicyExport implements ExportProcessor {

	@Autowired
	SurrenderRepo surrenderRepo;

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

		headerCell1.setCellValue("RecvdDate");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Subtype");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CallCategory");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Call ID");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Policy No.");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call Source");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Location");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Days");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Ageing");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Vendor");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Remark");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Hold Remark");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Hold Call");
		headerCell13.setCellStyle(style);

		List<SurrenderModel> transactionList = surrenderRepo.SurrenderPolicyHoldExport();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell recvddate = empDataRow.createCell(0);
			XSSFCell subtype = empDataRow.createCell(1);
			XSSFCell callcategory = empDataRow.createCell(2);
			XSSFCell callid = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell callsource = empDataRow.createCell(5);
			XSSFCell location = empDataRow.createCell(6);
			XSSFCell days = empDataRow.createCell(7);
			XSSFCell ageing = empDataRow.createCell(8);
			XSSFCell vendor = empDataRow.createCell(9);
			XSSFCell remark = empDataRow.createCell(10);
			XSSFCell holdRemark = empDataRow.createCell(11);
			XSSFCell holdCall = empDataRow.createCell(12);

			recvddate.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callcategory.setCellValue(transactionList.get(row - 1).getCallcategory());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			location.setCellValue(transactionList.get(row - 1).getLocation1());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			holdRemark.setCellValue(transactionList.get(row - 1).getHoldsubtype());
			holdCall.setCellValue(transactionList.get(row - 1).getHoldcallid());

			recvddate.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callcategory.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			callsource.setCellStyle(style1);
			location.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			remark.setCellStyle(style1);
			vendor.setCellStyle(style1);
			holdRemark.setCellStyle(style1);
			holdCall.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Policy on hold_" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\Policy on hold_" + today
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
