package com.prodata.Payoutprocess.Disbursal;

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
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GANeedToCheckMasterCodeExport implements ExportProcessor {
	
	@Autowired
	GroupAsiaRepo groupAsiaRepo;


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
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Policy no_MBRNO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Policy no");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("MBRNO_DPNTNO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Master code");
		headerCell4.setCellStyle(style);

		
		headerCell5.setCellValue("Subsidary code");
		headerCell5.setCellStyle(style);


	
		List<GroupAsiaModel> transactionList = groupAsiaRepo.needToCheckmasterCodefile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyNoMbrno = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell mbrnoDpntno = empDataRow.createCell(2);
			XSSFCell masterCode = empDataRow.createCell(3);
			XSSFCell subsidaryCode = empDataRow.createCell(4);
		
			
			policyNoMbrno.setCellValue(transactionList.get(row - 1).getPolicyNoMbrno());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			mbrnoDpntno.setCellValue(transactionList.get(row - 1).getMbrnoDpntno());
			masterCode.setCellValue(transactionList.get(row - 1).getMasterCode());
			subsidaryCode.setCellValue(transactionList.get(row - 1).getSubsidaryCode());
			
			
			policyNoMbrno.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			mbrnoDpntno.setCellStyle(style1);
			masterCode.setCellStyle(style1);
			subsidaryCode.setCellStyle(style1);
		
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/Need to check Master code" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/Need to check Master code" + today
					+ ".xlsx";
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
