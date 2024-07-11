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

import com.prodata.Payoutprocess.model.EFTControlImplementedExcepLevelModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class EFTControlImplementedExcepLevelExport implements ExcepExport {
	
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
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);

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

		headerCell2.setCellValue("Amt");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Client no");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Pymt Type");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Contract");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Cont.Status");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Pay Type");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Product Code");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Product Name");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Customer Name");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("DESCR");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("VENDOR");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Pay Type");
		headerCell13.setCellStyle(style);

		

		List<EFTControlImplementedExcepLevelModel> transactionList = exceptionRepo.EFTcontrolimplementedExcepLevelfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell amt = empDataRow.createCell(1);
			XSSFCell clientNo = empDataRow.createCell(2);
			XSSFCell pymtType = empDataRow.createCell(3);
			XSSFCell contract = empDataRow.createCell(4);
			XSSFCell contStatus = empDataRow.createCell(5);
			XSSFCell payType = empDataRow.createCell(6);
			XSSFCell productCode = empDataRow.createCell(7);
			XSSFCell productName = empDataRow.createCell(8);
			XSSFCell customerName = empDataRow.createCell(9);
			XSSFCell descr = empDataRow.createCell(10);
			XSSFCell vendor = empDataRow.createCell(11);
			XSSFCell payTypeM = empDataRow.createCell(12);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			amt.setCellValue(transactionList.get(row - 1).getAmt());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			pymtType.setCellValue(transactionList.get(row - 1).getPymtType());
			contract.setCellValue(transactionList.get(row - 1).getContract());
			contStatus.setCellValue(transactionList.get(row - 1).getContStatus());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			productName.setCellValue(transactionList.get(row - 1).getProductName());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			payTypeM.setCellValue(transactionList.get(row - 1).getPayTypeM());
			
			prnNo.setCellStyle(style1);
		     amt.setCellStyle(style1);
		     clientNo.setCellStyle(style1);
			pymtType.setCellStyle(style1);
			contract.setCellStyle(style1);
			contStatus.setCellStyle(style1);
			payType.setCellStyle(style1);
			productCode.setCellStyle(style1);
			productName.setCellStyle(style1);
			customerName.setCellStyle(style1);
			descr.setCellStyle(style1);
			vendor.setCellStyle(style1);
			payTypeM.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/EFT controls to be implemented at Exception Level" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/EFT controls to be implemented at Exception Level" + today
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
