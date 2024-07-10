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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class ChqDataEntryExportController implements ExportProcessor {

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
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
        XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		
		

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

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Mode of Payment");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Factory House");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("BankBranchCode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("IFSCCode");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("AccountNo");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("AccountType");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Name");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Amount");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("DispatchBy");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Instructions");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("GMID");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("SAS code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("SAS type");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("OwnerId");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("OLD_PRN");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Date");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Discrepancy Tag");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Remarks");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Reference");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("SubTypeTeam");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Remarks By");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("CrossRefPolicy");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("ApplicationNo");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("CrossRefApplication");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("SPAARC/PAYIN A/C No");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("IFSC_Code");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Cheque Copy");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Passbook");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Bank Statement");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Branch Name");
		headerCell32.setCellStyle(style);
		
		List<ChequeReprocessingModel> transactionList = chequeRepo.dataEntryDone(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			
			XSSFCell policyNo= empDataRow.createCell(0);
			XSSFCell modeofPayment = empDataRow.createCell(1);
			XSSFCell factoryHouse = empDataRow.createCell(2);
			XSSFCell bankBranchCode = empDataRow.createCell(3);
			XSSFCell iFSCCode = empDataRow.createCell(4);
			XSSFCell accountNo = empDataRow.createCell(5);
			XSSFCell accountType = empDataRow.createCell(6);
			XSSFCell name = empDataRow.createCell(7);
			XSSFCell amount = empDataRow.createCell(8);
			XSSFCell type = empDataRow.createCell(9);
			XSSFCell dispatchBy = empDataRow.createCell(10);
			XSSFCell instructions = empDataRow.createCell(11);
			XSSFCell gMID = empDataRow.createCell(12);
			XSSFCell sAScode = empDataRow.createCell(13);
			XSSFCell sASType = empDataRow.createCell(14);
			XSSFCell ownerId = empDataRow.createCell(15);
			XSSFCell oLDPRN = empDataRow.createCell(16);
			XSSFCell date = empDataRow.createCell(17);
			XSSFCell discrepancyTag = empDataRow.createCell(18);
			XSSFCell remarks = empDataRow.createCell(19);
			XSSFCell reference = empDataRow.createCell(20);
			XSSFCell subTypeTeam = empDataRow.createCell(21);
			XSSFCell remarksBy = empDataRow.createCell(22);
			XSSFCell crossRefPolicy = empDataRow.createCell(23);
			XSSFCell applicationNo = empDataRow.createCell(24);
			XSSFCell arossRefApplication = empDataRow.createCell(25);
			XSSFCell sapaarcPayinAcNo = empDataRow.createCell(26);
			XSSFCell ifSCCode = empDataRow.createCell(27);
			XSSFCell chequeCopy = empDataRow.createCell(28);
			XSSFCell Passbook = empDataRow.createCell(29);
			XSSFCell bankStatement = empDataRow.createCell(30);
			XSSFCell branchName = empDataRow.createCell(31);

			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
           	modeofPayment.setCellValue(transactionList.get(row - 1).getMode() == null || transactionList.get(row - 1).getMode().equals("") ? "NULL" : transactionList.get(row - 1).getMode());
			factoryHouse.setCellValue(transactionList.get(row - 1).getFactoryHouse());
			bankBranchCode.setCellValue(transactionList.get(row - 1).getnMCode() == null || transactionList.get(row - 1).getnMCode().equals("") ? "NULL" : transactionList.get(row - 1).getnMCode());
			iFSCCode.setCellValue(transactionList.get(row - 1).getIfscCode()== null || transactionList.get(row - 1).getIfscCode().equals("") ? "NULL" : transactionList.get(row - 1).getIfscCode());
			accountNo.setCellValue(transactionList.get(row - 1).getAccountNo() == null || transactionList.get(row - 1).getAccountNo().equals("") ? "NULL" : transactionList.get(row - 1).getAccountNo());
			accountType.setCellValue(transactionList.get(row - 1).getAccountType() == null || transactionList.get(row - 1).getAccountType().equals("") ? "NULL" : transactionList.get(row - 1).getAccountType());
			name.setCellValue(transactionList.get(row - 1).getCustFullName() == null || transactionList.get(row - 1).getCustFullName().equals("") ? "NULL" : transactionList.get(row - 1).getCustFullName());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			type.setCellValue(transactionList.get(row - 1).getType());
			dispatchBy.setCellValue(transactionList.get(row - 1).getDispatchBy());
			instructions.setCellValue(transactionList.get(row - 1).getInstructions() == null || transactionList.get(row - 1).getInstructions().equals("") ? "NULL" : transactionList.get(row - 1).getInstructions());
			gMID.setCellValue(transactionList.get(row - 1).getGmid() == null || transactionList.get(row - 1).getGmid().equals("") ? "NULL" : transactionList.get(row - 1).getGmid());
			sAScode.setCellValue(transactionList.get(row - 1).getSasCode() == null || transactionList.get(row - 1).getSasCode().equals("") ? "NULL" : transactionList.get(row - 1).getSasCode());
			sASType.setCellValue(transactionList.get(row - 1).getSasType() == null || transactionList.get(row - 1).getSasType().equals("") ? "NULL" : transactionList.get(row - 1).getSasType());
			ownerId.setCellValue(transactionList.get(row - 1).getClientNo() == null || transactionList.get(row - 1).getClientNo().equals("") ? "NULL" : transactionList.get(row - 1).getClientNo());
			oLDPRN.setCellValue(transactionList.get(row - 1).getPrn() == null || transactionList.get(row - 1).getPrn().equals("") ? "NULL" : transactionList.get(row - 1).getPrn());
			date.setCellValue(transactionList.get(row - 1).getCurrentDate() == null || transactionList.get(row - 1).getCurrentDate().equals("") ? "NULL" : transactionList.get(row - 1).getCurrentDate());
			discrepancyTag.setCellValue(transactionList.get(row - 1).getDiscrepancyTag()== null || transactionList.get(row - 1).getDiscrepancyTag().equals("") ? "NULL" : transactionList.get(row - 1).getDiscrepancyTag());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks() == null || transactionList.get(row - 1).getRemarks().equals("") ? "NULL" : transactionList.get(row - 1).getRemarks());
			reference.setCellValue(transactionList.get(row - 1).getReason()  == null || transactionList.get(row - 1).getReason().equals("") ? "NULL" : transactionList.get(row - 1).getReason());
			subTypeTeam.setCellValue(transactionList.get(row - 1).getSubType()  == null || transactionList.get(row - 1).getSubType().equals("") ? "NULL" : transactionList.get(row - 1).getSubType());
			remarksBy.setCellValue(transactionList.get(row - 1).getRemarksBy()  == null || transactionList.get(row - 1).getRemarksBy().equals("") ? "NULL" : transactionList.get(row - 1).getRemarksBy());
			crossRefPolicy.setCellValue(transactionList.get(row - 1).getHomePh02() == null || transactionList.get(row - 1).getHomePh02().equals("") ? "NULL" : transactionList.get(row - 1).getHomePh02());
			applicationNo.setCellValue(transactionList.get(row - 1).getDescription()  == null || transactionList.get(row - 1).getDescription().equals("") ? "NULL" : transactionList.get(row - 1).getDescription());
			arossRefApplication.setCellValue(transactionList.get(row - 1).getCntType()  == null || transactionList.get(row - 1).getCntType().equals("") ? "NULL" : transactionList.get(row - 1).getCntType());
			sapaarcPayinAcNo.setCellValue(transactionList.get(row - 1).getCtypeDes()  == null || transactionList.get(row - 1).getCtypeDes().equals("") ? "NULL" : transactionList.get(row - 1).getCtypeDes());
			ifSCCode.setCellValue(transactionList.get(row - 1).getAgntNum()  == null || transactionList.get(row - 1).getAgntNum().equals("") ? "NULL" : transactionList.get(row - 1).getAgntNum());
			chequeCopy.setCellValue(transactionList.get(row - 1).getChequeCopy() == null || transactionList.get(row - 1).getChequeCopy().equals("") ? "NULL" : transactionList.get(row - 1).getChequeCopy());
			Passbook.setCellValue(transactionList.get(row - 1).getPassbook() == null || transactionList.get(row - 1).getPassbook().equals("") ? "NULL" : transactionList.get(row - 1).getPassbook());
			bankStatement.setCellValue(transactionList.get(row - 1).getBankStatement() == null || transactionList.get(row - 1).getBankStatement().equals("") ? "NULL" : transactionList.get(row - 1).getBankStatement());
			branchName.setCellValue(transactionList.get(row - 1).getBranchname()== null || transactionList.get(row - 1).getBranchname().equals("") ? "NULL" : transactionList.get(row - 1).getBranchname());
		
			
			policyNo.setCellStyle(style1);
			modeofPayment.setCellStyle(style1);
			factoryHouse.setCellStyle(style1);
			bankBranchCode.setCellStyle(style1);
			iFSCCode.setCellStyle(style1);
			accountNo.setCellStyle(style1);
			accountType.setCellStyle(style1);
			name.setCellStyle(style1);
			amount.setCellStyle(style1);
			type.setCellStyle(style1);
			dispatchBy.setCellStyle(style1);
			instructions.setCellStyle(style1);
			gMID.setCellStyle(style1);
			sAScode.setCellStyle(style1);
			sASType.setCellStyle(style1);
			ownerId.setCellStyle(style1);
			oLDPRN.setCellStyle(style1);
			date.setCellStyle(style1);
			discrepancyTag.setCellStyle(style1);
			remarks.setCellStyle(style1);
			reference.setCellStyle(style1);
			subTypeTeam.setCellStyle(style1);
			remarksBy.setCellStyle(style1);
			crossRefPolicy.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			arossRefApplication.setCellStyle(style1);
			sapaarcPayinAcNo.setCellStyle(style1);
			ifSCCode.setCellStyle(style1);
			chequeCopy.setCellStyle(style1);
			Passbook.setCellStyle(style1);
			bankStatement.setCellStyle(style1);
			branchName.setCellStyle(style1);	
	}
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/ChequeReprocessingAutomation/CHQ DONE DATA ENTRY" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/ChequeReprocessingAutomation/CHQ DONE DATA ENTRY" + today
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
