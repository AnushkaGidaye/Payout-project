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

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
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

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.TofRecieptingContractNo;

@Service
public class TOFContractRecieptingExport implements Exportprocess{
	
	@Autowired
	TOFExportService tofexportservice;


	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {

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
		XSSFCell headerCel20 = rowHeader.createCell(9);
		XSSFCell headerCel21 = rowHeader.createCell(10);
		XSSFCell headerCel22 = rowHeader.createCell(11);
		XSSFCell headerCel23 = rowHeader.createCell(12);
		



		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		//font.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("BankCode");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("PaymentType");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("ClientNo");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("SACSCode_1");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("SACSType_1");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("ContractNo_1");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Amount_1");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("SACSCode_2");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("SACSType_2");
		headerCell9.setCellStyle(style);

		headerCel20.setCellValue("ContractNo_2");
		headerCel20.setCellStyle(style);

		headerCel21.setCellValue("Amount_2");
		headerCel21.setCellStyle(style);

		
		headerCel22.setCellValue("CALLID");
		headerCel22.setCellStyle(style);

		headerCel23.setCellValue("APPROVER_CODE");
		headerCel23.setCellStyle(style);

		List<TofRecieptingContractNo> transactionList = tofexportservice.tofcontractrecipt(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			
			XSSFCell bankcode = empDataRow.createCell(0);
			XSSFCell paymenttype = empDataRow.createCell(1);
			XSSFCell clientno = empDataRow.createCell(2);
			XSSFCell sacscode1 = empDataRow.createCell(3);
			XSSFCell sasstype1 = empDataRow.createCell(4);
			XSSFCell targetcontract = empDataRow.createCell(5);
			XSSFCell amount1 = empDataRow.createCell(6);
			XSSFCell sacscode2 = empDataRow.createCell(7);
			XSSFCell sacstype2 = empDataRow.createCell(8);
			XSSFCell policyno = empDataRow.createCell(9);
			XSSFCell amount2 = empDataRow.createCell(10);
			XSSFCell callid = empDataRow.createCell(11);
			XSSFCell approvercode = empDataRow.createCell(12);
			

			bankcode.setCellValue(transactionList.get(row - 1).getBankcode());
			paymenttype.setCellValue(transactionList.get(row - 1).getPaymenttype());
			clientno.setCellValue(transactionList.get(row - 1).getClientno());
			sacscode1.setCellValue(transactionList.get(row - 1).getSacscode1());
			sasstype1.setCellValue(transactionList.get(row - 1).getSasstype1());
			targetcontract.setCellValue(transactionList.get(row - 1).getTargetcontract());
			amount1.setCellValue(transactionList.get(row - 1).getAmount1());
			sacscode2.setCellValue(transactionList.get(row - 1).getSacscode2());
			sacstype2.setCellValue(transactionList.get(row - 1).getSacstype2());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			amount2.setCellValue(transactionList.get(row - 1).getAmount2());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			approvercode.setCellValue(transactionList.get(row - 1).getApprovercode());


			bankcode.setCellStyle(style);
			paymenttype.setCellStyle(style);
			clientno.setCellStyle(style);
			sacscode1.setCellStyle(style);
			sasstype1.setCellStyle(style);
			targetcontract.setCellStyle(style);
			amount1.setCellStyle(style);
			sacscode2.setCellStyle(style);
			sacstype2.setCellStyle(style);
			policyno.setCellStyle(style);
			amount2.setCellStyle(style);
			callid.setCellStyle(style);
			approvercode.setCellStyle(style);



		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/Payout/TOF Export/TOF Reciepting/Contract_TOF_Receipting_U038_SB_1 "
						+ today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Payout/TOF Export/TOF Reciepting/Contract_TOF_Receipting_U038_SB_1 "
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
