package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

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
import com.prodata.Payoutprocess.Service.ExceptionExportService;
import com.prodata.Payoutprocess.model.UploadSingleExceptionBulkModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class UploadSingleExceptionBulkExport implements ExcepExport {

	@Autowired
	ExceptionExportService exceptionExportService;

	List<String> filesListInDir = new ArrayList<String>();

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,
			String splname, String vendname) throws IOException {

		exceptionExportService.exportfc24(startdate, enddate, vendname, splname);

		File dir = new File("//192.168.6.211/Upload/Exception automation file/output");
		zipDirectory(dir, "//192.168.6.211/Upload/Exception automation file/output/UploadSingleExceptionBulkFile.zip");
		File zipfile = new File(
				"//192.168.6.211/Upload/Exception automation file/output/UploadSingleExceptionBulkFile.zip");
		InputStreamResource resource = new InputStreamResource(new FileInputStream(zipfile));

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + zipfile.getName())
				.contentLength(zipfile.length()).body(resource);
	}

	private void zipDirectory(File dir, String zipDirName) {
		try {
			populateFilesList(dir);
			FileOutputStream fos = new FileOutputStream(zipDirName);
			ZipOutputStream zos = new ZipOutputStream(fos);
			for (String filePath : filesListInDir) {
				ZipEntry ze = new ZipEntry(filePath.substring(dir.getAbsolutePath().length() + 1, filePath.length()));
				zos.putNextEntry(ze);
				FileInputStream fis = new FileInputStream(filePath);
				byte[] buffer = new byte[1024];
				int len;
				while ((len = fis.read(buffer)) > 0) {
					zos.write(buffer, 0, len);
				}
				zos.closeEntry();
				fis.close();
			}
			zos.close();
			fos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void populateFilesList(File dir) throws IOException {
		File[] files = dir.listFiles();
		for (File file : files) {
			if (file.isFile()) {
				Date date = Calendar.getInstance().getTime();
				DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
				String today = Formatter.format(date);
				if (file.getName().contains("UploadSingleExceptionBulkFile" + today + "")) {

					filesListInDir.add(file.getAbsolutePath());
				}

			} else
				populateFilesList(file);
		}
	}

//	@Override
//	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String splname,String vendname)
//			throws IOException {
//		
//		XSSFWorkbook workbook = new XSSFWorkbook();
//		XSSFSheet sheet = workbook.createSheet("Sheet1");
//		XSSFRow rowHeader = sheet.createRow(0);
//		XSSFCell headerCell1 = rowHeader.createCell(0);
//		XSSFCell headerCell2 = rowHeader.createCell(1);
//		XSSFCell headerCell3 = rowHeader.createCell(2);
//		XSSFCell headerCell4 = rowHeader.createCell(3);
//		
//		XSSFFont font = workbook.createFont();
//		font.setFontName("Calibri");
//		font.setFontHeightInPoints((short) 11);
//		font.setBold(true);
//
//		XSSFFont font1 = workbook.createFont();
//		font1.setFontName("Calibri");
//		font1.setColor(IndexedColors.WHITE.getIndex());
//		font1.setBold(true);
//		font1.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt2 = workbook.createDataFormat();
//		CellStyle cellStyle = workbook.createCellStyle();
//		cellStyle.setDataFormat(fmt2.getFormat("@"));
//
//		XSSFCellStyle style = workbook.createCellStyle();
//		style.setFont(font1);
//		style.setDataFormat(fmt2.getFormat("@"));
//		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style.setBorderTop(BorderStyle.THIN);
//		style.setBorderBottom(BorderStyle.THIN);
//		style.setBorderRight(BorderStyle.THIN);
//		style.setBorderLeft(BorderStyle.THIN);
//
//		XSSFCellStyle style1 = workbook.createCellStyle();
//		style1.setFont(font);
//		style1.setDataFormat(fmt2.getFormat("@"));
//		style1.setBorderTop(BorderStyle.THIN);
//		style1.setBorderBottom(BorderStyle.THIN);
//		style1.setBorderRight(BorderStyle.THIN);
//		style1.setBorderLeft(BorderStyle.THIN);
//
//		headerCell1.setCellValue("PRN_NO");
//		headerCell1.setCellStyle(style);
//
//		headerCell2.setCellValue("EXCEPTION_NAME");
//		headerCell2.setCellStyle(style);
//
//		headerCell3.setCellValue("ACTION");
//		headerCell3.setCellStyle(style);
//
//		headerCell4.setCellValue("REMARKS");
//		headerCell4.setCellStyle(style);
//
//	
//
//			
//		
//		List<UploadSingleExceptionBulkModel> transactionList = exceptionRepo.UploadSingleExceptionBulkfile(startdate, enddate,splname,vendname);
//		for (int row = 1; row <= transactionList.size(); row++) {
//			XSSFRow empDataRow = sheet.createRow(row);
//
//			XSSFCell prnNo = empDataRow.createCell(0);
//			XSSFCell exceptionName = empDataRow.createCell(1);
//			XSSFCell action = empDataRow.createCell(2);
//			XSSFCell remarks = empDataRow.createCell(3);
//			
//			
//			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
//			exceptionName.setCellValue(transactionList.get(row - 1).getExceptionName());
//			action.setCellValue(transactionList.get(row - 1).getAction());
//			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
//			
//			prnNo.setCellStyle(style1);
//			exceptionName.setCellStyle(style1);
//			action.setCellStyle(style1);
//			remarks.setCellStyle(style1);
//			
//		           
//		}

//		Date date = Calendar.getInstance().getTime();
//		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
//		String today = Formatter.format(date);
//
//		try (FileOutputStream outputStream = new FileOutputStream(
//
//				"//192.168.6.211/Upload/Exception automation file/output/UploadSingleExceptionBulkFile" + today
//						+ ".xlsx")) {
//			workbook.write(outputStream);
//			String fileName = "//192.168.6.211/Upload/Exception automation file/output/UploadSingleExceptionBulkFile"
//					+ today + ".xlsx";
//			File file = new File(fileName);
//			System.out.println("file name is............. " + file);
//			String filename = file.toString();
//			System.out.println("filename is............. " + filename);
//			outputStream.flush();
//			outputStream.close();
//			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
//			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
//					.contentLength(file.length()).body(resource);
//		}

//	}

}
