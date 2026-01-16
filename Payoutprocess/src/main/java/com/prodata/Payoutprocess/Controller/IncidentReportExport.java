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
import org.apache.poi.ss.usermodel.CreationHelper;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.Service.IncidentService;
import com.prodata.Payoutprocess.Service.impl.IncidentServiceImpl;
import com.prodata.Payoutprocess.model.IncidentModel;

@Service
public class IncidentReportExport implements ExportProcessor {

	
	@Autowired
	public JdbcTemplate jdbctemplate;


	@Autowired
	IncidentService incidentService;
	
	
	@Autowired
	IncidentServiceImpl incidentServiceImpl;
	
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
		
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		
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


		
		headerCell1.setCellValue("Date of Incident");
		headerCell1.setCellStyle(style);
		

		headerCell2.setCellValue("Policy No");
		headerCell2.setCellStyle(style);
		

		headerCell3.setCellValue("PRN");
		headerCell3.setCellStyle(style);
		

		headerCell4.setCellValue("Amount");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Reported By");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Department");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Affected Process");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Incident Type");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Incident Description");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Responsible Person");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Reviewed/Feedback provided by");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Penalty");
		headerCell12.setCellStyle(style);




		List<IncidentModel> transactionList = incidentService.incidentfile(startdate,enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell dateOfIncident = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
            XSSFCell prn = empDataRow.createCell(2);
			XSSFCell amount = empDataRow.createCell(3);
            XSSFCell reportedBy = empDataRow.createCell(4);
			XSSFCell department = empDataRow.createCell(5);
			XSSFCell affectedProcess = empDataRow.createCell(6);
			XSSFCell incidentType = empDataRow.createCell(7);
			XSSFCell incidentDescription = empDataRow.createCell(8);
			XSSFCell responsiblePerson = empDataRow.createCell(9);
			XSSFCell reviewedBy = empDataRow.createCell(10);
			XSSFCell penalty = empDataRow.createCell(11);
			

			dateOfIncident.setCellValue(transactionList.get(row - 1).getDateOfIncident());
		


			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
            prn.setCellValue(transactionList.get(row - 1).getPrn());
            amount.setCellValue(transactionList.get(row - 1).getAmount());
            reportedBy.setCellValue(transactionList.get(row - 1).getReportedBy());
			department.setCellValue(transactionList.get(row - 1).getDepartment());
			affectedProcess.setCellValue(transactionList.get(row - 1).getAffectedProcess());
			incidentType.setCellValue(transactionList.get(row - 1).getIncidentType());
			incidentDescription.setCellValue(transactionList.get(row - 1).getIncidentDescription());
			responsiblePerson.setCellValue(transactionList.get(row - 1).getResponsiblePerson());
			reviewedBy.setCellValue(transactionList.get(row - 1).getReviewedBy());
			penalty.setCellValue(transactionList.get(row - 1).getPenalty());
		


			dateOfIncident.setCellStyle(style1);
			policyNo.setCellStyle(style1);
            prn.setCellStyle(style1);
            amount.setCellStyle(style1);
            reportedBy.setCellStyle(style1);
			department.setCellStyle(style1);
			affectedProcess.setCellStyle(style1);
			incidentType.setCellStyle(style1);
			incidentDescription.setCellStyle(style1);
			responsiblePerson.setCellStyle(style1);
			reviewedBy.setCellStyle(style1);
			penalty.setCellStyle(style1);
			


		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/payout/Cncbased Export/Ex Refund/IncidentExport" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/payout/Cncbased Export/Ex Refund/IncidentExport"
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


