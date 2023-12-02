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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.repo.LoanRepo;

@Service
public class LoanDataEntryExport implements ExportProcessor {
	
	@Autowired
	LoanRepo loanRepo;
	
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
		font1.setColor(IndexedColors.BLACK.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

//		XSSFCellStyle style = workbook.createCellStyle();
//		style.setFont(font1);
//		style.setDataFormat(fmt2.getFormat("@"));
//		style.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
//		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style.setBorderTop(BorderStyle.THIN);
//		style.setBorderBottom(BorderStyle.THIN);
//		style.setBorderRight(BorderStyle.THIN);
//		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("ContractNo");
		headerCell1.setCellStyle(cellStyle);

		headerCell2.setCellValue("Mode OF Payment");
		headerCell2.setCellStyle(cellStyle);

		headerCell3.setCellValue("FactoryHouse");
		headerCell3.setCellStyle(cellStyle);
		
		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(cellStyle);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(cellStyle);

		headerCell6.setCellValue("AcountNo");
		headerCell6.setCellStyle(cellStyle);
		
		headerCell7.setCellValue("AccountType");
		headerCell7.setCellStyle(cellStyle);

		headerCell8.setCellValue("Name");
		headerCell8.setCellStyle(cellStyle);

		headerCell9.setCellValue("Amount");
		headerCell9.setCellStyle(cellStyle);
		
		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(cellStyle);

		headerCell11.setCellValue("DispatchBy");
		headerCell11.setCellStyle(cellStyle);

		headerCell12.setCellValue("BranchName");
		headerCell12.setCellStyle(cellStyle);
		
		headerCell13.setCellValue("Instructions");
		headerCell13.setCellStyle(cellStyle);

		headerCell14.setCellValue("GMID");
		headerCell14.setCellStyle(cellStyle);

		headerCell15.setCellValue("SAS code");
		headerCell15.setCellStyle(cellStyle);
		
		headerCell16.setCellValue("SAS type");
		headerCell16.setCellStyle(cellStyle);

		headerCell17.setCellValue("OwnerId");
		headerCell17.setCellStyle(cellStyle);

		headerCell18.setCellValue("OLD_PRN");
		headerCell18.setCellStyle(cellStyle);

	
		List<LoanReprocessingModel> transactionList = loanRepo.loanDataEntryExport(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
		//	contractno, modeofpayment, factoryhouse, bankbranchcode, ifsccode,acountNo1, accounttype, name, amount, type,
		//	dispatchby, branchname, instructions, gmid, sascode, sastype, ownerid, oldprn;

			XSSFCell contractno = empDataRow.createCell(0);
			XSSFCell modeofpayment = empDataRow.createCell(1);
			XSSFCell factoryhouse = empDataRow.createCell(2);
			XSSFCell bankbranchcode = empDataRow.createCell(3);
			XSSFCell ifsccode = empDataRow.createCell(4);
			XSSFCell acountNo1 = empDataRow.createCell(5);
			XSSFCell accounttype = empDataRow.createCell(6);
			XSSFCell name = empDataRow.createCell(7);
			XSSFCell amount = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell dispatchby = empDataRow.createCell(10);
			XSSFCell branchname = empDataRow.createCell(11);
			XSSFCell instructions = empDataRow.createCell(12);
			XSSFCell gmid = empDataRow.createCell(13);
			XSSFCell sascode = empDataRow.createCell(14);
			XSSFCell sastype = empDataRow.createCell(15);
			XSSFCell ownerid = empDataRow.createCell(16);
			XSSFCell oldprn = empDataRow.createCell(17);
			
		
			
			contractno.setCellValue(transactionList.get(row - 1).getContractno());
			modeofpayment.setCellValue(transactionList.get(row - 1).getModeofpayment());
			factoryhouse.setCellValue(transactionList.get(row - 1).getFactoryhouse());
			bankbranchcode.setCellValue(transactionList.get(row - 1).getBankbranchcode());
			ifsccode.setCellValue(transactionList.get(row - 1).getIfsccode());
			acountNo1.setCellValue(transactionList.get(row - 1).getAcountNo1());
			accounttype.setCellValue(transactionList.get(row - 1).getAccounttype());
			name.setCellValue(transactionList.get(row - 1).getName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			type.setCellValue(transactionList.get(row - 1).getType());
			dispatchby.setCellValue(transactionList.get(row - 1).getDispatchby());
			branchname.setCellValue(transactionList.get(row - 1).getBranchname());
			instructions.setCellValue(transactionList.get(row - 1).getInstructions());
			gmid.setCellValue(transactionList.get(row - 1).getGmid());
			sascode.setCellValue(transactionList.get(row - 1).getSascode());
			sastype.setCellValue(transactionList.get(row - 1).getSastype());
			ownerid.setCellValue(transactionList.get(row - 1).getOwnerid());
			oldprn.setCellValue(transactionList.get(row - 1).getOldprn());

			
		}
		
		jdbctemplate.update("update LoanMasterFile set Modeupdate='5'  where nrenro='NRO' and Modeupdate is null and ifsc like '%ICICI%'");
		jdbctemplate.update("update LoanMasterFile set Modeupdate='B'  where nrenro='NRO' and Modeupdate is null and ifsc not like '%ICICI%'");
		jdbctemplate.update("update LoanMasterFile set Modeupdate='F'  where nrenro='NRE' and Modeupdate is null and ifsc like '%ICICI%'");
		jdbctemplate.update("update LoanMasterFile set Modeupdate='G'  where nrenro='NRE' and Modeupdate is null and ifsc not like '%ICICI%'");
		jdbctemplate.update("update a set a.clientNumber=b.clientnumber from [payout].[dbo].[LoanMasterFile] a,[payout].[dbo].[tbl_payoutContractLevelBO] b where a.policyno=b.contractno and a.clientNumber is null");

		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/Loan Payout/Output/Loan Data Entry Output_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/Loan Payout/Output/Loan Data Entry Output_" + today
					+ ".xlsx";
			File file = new File(fileName);
			System.out.println("file name is............. " + file);
			String filename = file.toString();
			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
