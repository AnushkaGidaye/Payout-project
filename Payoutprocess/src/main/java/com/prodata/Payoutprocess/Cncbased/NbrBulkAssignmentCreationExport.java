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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.repo.NbrRepo;
@Service
public class NbrBulkAssignmentCreationExport implements ExportProcessor {

	@Autowired
	NbrRepo NbrRepo;
	
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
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

		headerCell1.setCellValue("CallID");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("AssigneeGroup");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("SubGroup");
		headerCell3.setCellStyle(style);

		
		headerCell4.setCellValue("Assignee");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("NotesByAssignee");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Decision");
		headerCell6.setCellStyle(style);


		
		List<NbrModel> transactionList = NbrRepo.bulkAssCreationfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell assigneeGroup = empDataRow.createCell(1);
			XSSFCell subGroup = empDataRow.createCell(2);
			XSSFCell Assignee = empDataRow.createCell(3);
			XSSFCell notesByAssignee = empDataRow.createCell(4);
			XSSFCell documentReceived = empDataRow.createCell(5);
						
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			assigneeGroup.setCellValue(transactionList.get(row - 1).getAssigneeGroup());
			subGroup.setCellValue(transactionList.get(row - 1).getSubGroup());
			Assignee.setCellValue(transactionList.get(row - 1).getAssignee());
			notesByAssignee.setCellValue(transactionList.get(row - 1).getRemark());
			documentReceived.setCellValue(transactionList.get(row - 1).getDecision());
			
			callid.setCellStyle(style1);
			assigneeGroup.setCellStyle(style1);
			subGroup.setCellStyle(style1);
			Assignee.setCellStyle(style1);
			notesByAssignee.setCellStyle(style1);
			documentReceived.setCellStyle(style1);
		  
		  	}
		

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//C://Users/DELL/Desktop/branch/BulkAssCreationNBR" + today + ".xlsx")) {

				//"//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/BulkAssignmentCreationformat" + today + ".xlsx")) {
		
			workbook.write(outputStream);

			String fileName = "//C://Users/DELL/Desktop/branch/BulkAssCreationNBR" + today
					+ ".xlsx";
			
			//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/BulkAssignmentCreationformat" + today
//					+ ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_Nbr] set Remark='Assigned to Branch' , Current_Status='Assigned to Branch' where Mapp_Flag='DiscrepancyY' and callsource='Branch'");

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_Nbr] set Remark='Assigned to CSU' , Current_Status='Assigned to CSU' where Mapp_Flag='DiscrepancyY' and callsource in ('IT', 'CSU-Corres','CSU')");

			jdbctemplate.update(
					" update [payout].[dbo].[tbl_Nbr] set Remark='Assigned to SPC' , Current_Status='Assigned to SPC' where Mapp_Flag='DiscrepancyY' and callsource in ('SPC')");


			jdbctemplate.update(
					" update [payout].[dbo].[tbl_Nbr] set Remark='Assigned to Central Misselling' , Current_Status='Assigned to Central Misselling' where Mapp_Flag='DiscrepancyY' and callsource in ('Central Misselling')");

			
			jdbctemplate.update(
					" UPDATE [payout].[dbo].[tbl_Nbr] SET Assignement_date = CONVERT(varchar, GETDATE(), 127) WHERE Assignement_date IS NULL and Mapp_Flag='DiscrepancyY'");

			
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
