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

import com.prodata.Payoutprocess.model.StampDutyNotDeductedModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class StampDutyNotDeductedExport implements ExcepExport {

	@Autowired
	ExceptionRepo exceptionRepo;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String splname,String vendname)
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
				
		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setBold(true);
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

		headerCell1.setCellValue("CLNTNUM");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("REQNNO");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CHEQNO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("REQNTYPE");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("CHDRNUM");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("TTMPRCNO");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("CNTTYPE");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("SDUTY");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("PYMTSURC");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("DESCR");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("AREACDEMV");
		headerCell11.setCellStyle(style);

			
		
		List<StampDutyNotDeductedModel> transactionList = exceptionRepo.StampDutyNotDeductedfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell clntNum = empDataRow.createCell(0);
			XSSFCell reqnNo = empDataRow.createCell(1);
			XSSFCell cheqNo = empDataRow.createCell(2);
			XSSFCell reqnType = empDataRow.createCell(3);
			XSSFCell chdrNum = empDataRow.createCell(4);
			XSSFCell ttmprcNo = empDataRow.createCell(5);
			XSSFCell cntType = empDataRow.createCell(6);
			XSSFCell sduty = empDataRow.createCell(7);
			XSSFCell pymtsurc = empDataRow.createCell(8);
			XSSFCell descr = empDataRow.createCell(9);
			XSSFCell areacdemv = empDataRow.createCell(10);
			
			clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
			reqnNo.setCellValue(transactionList.get(row - 1).getReqnNo());
			cheqNo.setCellValue(transactionList.get(row - 1).getCheqNo());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			chdrNum.setCellValue(transactionList.get(row - 1).getChdrNum());
			ttmprcNo.setCellValue(transactionList.get(row - 1).getTtmprcNo());
			cntType.setCellValue(transactionList.get(row - 1).getCntType());
			sduty.setCellValue(transactionList.get(row - 1).getSduty());
			pymtsurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			areacdemv.setCellValue(transactionList.get(row - 1).getAreacdemv());
			
			clntNum.setCellStyle(style1);
			reqnNo.setCellStyle(style1);
			cheqNo.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			chdrNum.setCellStyle(style1);
			ttmprcNo.setCellStyle(style1);
			cntType.setCellStyle(style1);
			sduty.setCellStyle(style1);
			pymtsurc.setCellStyle(style1);
			descr.setCellStyle(style1);
			areacdemv.setCellStyle(style1);
		           
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/Stamp duty not deducted" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/Stamp duty not deducted"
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
