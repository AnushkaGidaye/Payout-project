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
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class CSUClosureExportCont implements ExportProcessor{
	

	@Autowired
	ChequeRepo chequeRepo;
	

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
		


		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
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
		
		headerCell1.setCellValue("Call id");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Policy no");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Assignee Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Call source");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Policy Status");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Location1");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("State");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Calldesc");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Days");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Ageing");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("TAT status");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Recvdby");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Callsourceref");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Product code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Ownership");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Status");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Discrepancy Tag");
		headerCell17.setCellStyle(style);
		
		
		
//		List<ChequeReprocessingModel> transactionList = chequeRepo.chequeMisfile(startdate, enddate);
		List<ChequeReprocessingModel> transactionList = chequeRepo.chqCallClosureExport(startdate, enddate);

		for (int row = 1; row <= transactionList.size(); row++) {

			XSSFRow empDataRow = sheet.createRow(row);
			
			XSSFCell callId = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell assignDate = empDataRow.createCell(2);
			XSSFCell callSource = empDataRow.createCell(3);
			XSSFCell policyStatus = empDataRow.createCell(4);
			XSSFCell location1 = empDataRow.createCell(5);
			XSSFCell state = empDataRow.createCell(6);
			XSSFCell callDesc = empDataRow.createCell(7);
			XSSFCell days = empDataRow.createCell(8);
			XSSFCell ageing = empDataRow.createCell(9);
			XSSFCell tATStatus = empDataRow.createCell(10);
			XSSFCell recvdBy = empDataRow.createCell(11);
			XSSFCell callSourceRef = empDataRow.createCell(12);
			XSSFCell productCode = empDataRow.createCell(13);
			XSSFCell owner = empDataRow.createCell(14);
			XSSFCell status = empDataRow.createCell(15);
			XSSFCell reason = empDataRow.createCell(16);
						



			
			callId.setCellValue(transactionList.get(row - 1).getCallId());
            policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			assignDate.setCellValue(transactionList.get(row - 1).getCallId());
            callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			policyStatus.setCellValue(transactionList.get(row - 1).getPolicyStatus());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			tATStatus.setCellValue(transactionList.get(row - 1).gettATStatus());
			recvdBy.setCellValue(transactionList.get(row - 1).getRecvdBy());
			callSourceRef.setCellValue(transactionList.get(row - 1).getCallSourceRef());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			owner.setCellValue(transactionList.get(row - 1).getOwnershhip());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			reason.setCellValue(transactionList.get(row - 1).getDiscrepancyTag());
			

			
			callId.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			assignDate.setCellStyle(style1);
            callSource.setCellStyle(style1);
			policyStatus.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			tATStatus.setCellStyle(style1);
			recvdBy.setCellStyle(style1);
			callSourceRef.setCellStyle(style1);
			productCode.setCellStyle(style1);
			owner.setCellStyle(style1);
			status.setCellStyle(style1);
			reason.setCellStyle(style1);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/CSU Closure Export" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/CSU Closure Export"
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

