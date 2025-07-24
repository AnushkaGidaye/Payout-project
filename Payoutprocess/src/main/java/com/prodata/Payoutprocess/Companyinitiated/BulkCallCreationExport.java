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
import com.prodata.Payoutprocess.model.ExportcallClosure;

@Service
public class BulkCallCreationExport implements ExportProcessor  {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Bulk Call Creation Format");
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

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("App Number");
		headerCell2.setCellStyle(style1);
		
		headerCell3.setCellValue("Cust Type");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("CustId");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("AgentId");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("Tracker");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Category");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Master Call Type");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Call Type");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Sub Type");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("City");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Location");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Client Type");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("Call Desc");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("Call Source");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("Call Source Ref");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("First Name");
		headerCell17.setCellStyle(style1);

		headerCell18.setCellValue("Last Name");
		headerCell18.setCellStyle(style1);
		
	 

		List<ExportcallClosure> transactionList = Companyinitiateexportservice.BulkCallCreationReport(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell appNo = empDataRow.createCell(1);
			XSSFCell custType = empDataRow.createCell(2);
			XSSFCell custId = empDataRow.createCell(3);
			XSSFCell agentId = empDataRow.createCell(4);
			XSSFCell tracker = empDataRow.createCell(5);
			XSSFCell category = empDataRow.createCell(6);
			XSSFCell masterCallType = empDataRow.createCell(7);
			XSSFCell callType = empDataRow.createCell(8);
			XSSFCell subType = empDataRow.createCell(9);
			XSSFCell city = empDataRow.createCell(10);
			XSSFCell location = empDataRow.createCell(11);
			XSSFCell clientType = empDataRow.createCell(12);
			XSSFCell callDesc = empDataRow.createCell(13);
			XSSFCell callSource = empDataRow.createCell(14);
			XSSFCell callSourceRef = empDataRow.createCell(15);
			XSSFCell firstName = empDataRow.createCell(16);
			XSSFCell lastName = empDataRow.createCell(17);

			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			appNo.setCellValue(transactionList.get(row - 1).getAppNo());
			custType.setCellValue(transactionList.get(row - 1).getCustType());
			custId.setCellValue(transactionList.get(row - 1).getCustId());
			agentId.setCellValue(transactionList.get(row - 1).getAgentId());
			tracker.setCellValue(transactionList.get(row - 1).getTracker());
			category.setCellValue(transactionList.get(row - 1).getCategory());
			masterCallType.setCellValue(transactionList.get(row - 1).getMasterCallType());
			callType.setCellValue(transactionList.get(row - 1).getCallType());
			subType.setCellValue(transactionList.get(row - 1).getSubType());
			city.setCellValue(transactionList.get(row - 1).getCity());
			location.setCellValue(transactionList.get(row - 1).getLocation());
			clientType.setCellValue(transactionList.get(row - 1).getClientType());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			callSourceRef.setCellValue(transactionList.get(row - 1).getCallSourceRef());
			firstName.setCellValue(transactionList.get(row - 1).getFirstName());
			lastName.setCellValue(transactionList.get(row - 1).getLastName());

			contractNo.setCellStyle(style1);
			appNo.setCellStyle(style1);
			custType.setCellStyle(style1);
			custId.setCellStyle(style1);
			agentId.setCellStyle(style1);
			tracker.setCellStyle(style1);
			category.setCellStyle(style1);
			masterCallType.setCellStyle(style1);
			callType.setCellStyle(style1);
			subType.setCellStyle(style1);
			city.setCellStyle(style1);
			location.setCellStyle(style1);
			clientType.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			callSource.setCellStyle(style1);
			callSourceRef.setCellStyle(style1);
			firstName.setCellStyle(style1);
			lastName.setCellStyle(style1);
			

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/Bulk Call Creation Format" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/Bulk Call Creation Format" + today + ".xlsx";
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
