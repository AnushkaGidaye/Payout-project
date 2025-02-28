package com.prodata.Payoutprocess.Service.impl;

import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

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
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExceptionExportService;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class ExceptionExportServiceImpl implements ExceptionExportService {

	@Autowired
	ExceptionRepo exceptionRepo;

	@Override
	public void exportfc24(String startdate, String enddate, String vendname, String splname) {

		int count = exceptionRepo.exportfc24() / 1800;

		int rownum = 0;
		String fileName = "UploadSingleExceptionBulkFile";

		for (int index = 0; index <= count; index++) {

			int offset = index * 1800;
			rownum = rownum + 1800;

		
			List<UploadSingleExceptionBulkModel> payoutlist = exceptionRepo.export(startdate, enddate, vendname,
					splname, offset, rownum);
			fileName = fileName + "_" + (index+1);

			createexcelfc24(payoutlist, startdate, vendname, splname, enddate, index, fileName);

		}

	}

	public void createexcelfc24(List<UploadSingleExceptionBulkModel> transactionList, String startdate, String enddate,
			String vendname, String splname, int index, String fileName) {

		//System.out.println("1800 file");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);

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

		headerCell1.setCellValue("PRN_NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("EXCEPTION_NAME");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("ACTION");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("REMARKS");
		headerCell4.setCellStyle(style);

//	List<UploadSingleExceptionBulkModel> transactionList = exceptionRepo.UploadSingleExceptionBulkfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell exceptionName = empDataRow.createCell(1);
			XSSFCell action = empDataRow.createCell(2);
			XSSFCell remarks = empDataRow.createCell(3);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			exceptionName.setCellValue(transactionList.get(row - 1).getExceptionName());
			action.setCellValue(transactionList.get(row - 1).getAction());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());

			prnNo.setCellStyle(style1);
			exceptionName.setCellStyle(style1);
			action.setCellStyle(style1);
			remarks.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/" + fileName + "_" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			outputStream.flush();
			outputStream.close();

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
