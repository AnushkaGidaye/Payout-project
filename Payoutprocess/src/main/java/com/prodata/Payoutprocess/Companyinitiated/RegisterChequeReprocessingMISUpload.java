package com.prodata.Payoutprocess.Companyinitiated;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.RegisterUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class RegisterChequeReprocessingMISUpload implements UploadProcessor {

	@Autowired
	RegisterUploadService registerUploadService;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				// String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				
				Date d1 = row.getCell(0).getDateCellValue(); 
		  	 	String date = (d1 == null) ? "" : formatter.format(d1);
		  	 	
		  	 	
		  	 	Date d2 = row.getCell(1).getDateCellValue(); 
		  	 	String recvdDate = (d2 == null) ? "" : formatter.format(d2);
//		  	 	String recvdDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				
				String subType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String callCategory = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String callId = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String policyNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String callSource = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String policyStatus = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String location1 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String state = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String callDesc = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String days = row.getCell(11) == null ? "" : row.getCell(11).getRawValue();
				String ageing = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String tatStatus = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String recvdBy = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String callSourceRef = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String productCode = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String ownership = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String status = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String discrepancyTag = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String newPrn = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String accountNo = row.getCell(21) == null ? "" : row.getCell(21).getRawValue();
				String ifscCode = row.getCell(22) == null ? "" : row.getCell(22).getRawValue();
				String nmCode = row.getCell(23) == null ? "" : row.getCell(23).getRawValue();
				String mode = row.getCell(24) == null ? "" : row.getCell(24).getRawValue();
				String clientNo = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String name = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String assigneeName = row.getCell(27) == null ? "" : row.getCell(27).getRawValue();
				String assigneeId = row.getCell(28) == null ? "" : row.getCell(28).getRawValue();
				String oPrn = row.getCell(29) == null ? "" : row.getCell(29).getRawValue();
				String chqNo = row.getCell(30) == null ? "" : row.getCell(30).getRawValue();
//		  	 	Date d4 = row.getCell(31).getDateCellValue(); 
//		  	 	String paymentDate = (d4 == null) ? "" : formatter.format(d4);
				String paymentDate = row.getCell(31) == null ? "" : row.getCell(31).getRawValue();
				String paymentAmount = row.getCell(32) == null ? "" : row.getCell(32).getRawValue();
				String status2 = row.getCell(33) == null ? "" : row.getCell(33).getRawValue();
				String pymntReason = row.getCell(34) == null ? "" : row.getCell(34).getRawValue();
				String repatAlert = row.getCell(35) == null ? "" : row.getCell(35).getRawValue();
				String rs1CreditRemarks = row.getCell(36) == null ? "" : row.getCell(36).getRawValue();
				String rs1CheckingName = row.getCell(37) == null ? "" : row.getCell(37).getRawValue();
				String indicator = row.getCell(38) == null ? "" : row.getCell(38).getRawValue();
				String hold = row.getCell(39) == null ? "" : row.getCell(39).getRawValue();
				String holdCallId = row.getCell(40) == null ? "" : row.getCell(40).getRawValue();
				String callIdRef = row.getCell(41) == null ? "" : row.getCell(41).getRawValue();
				String callDescRef = row.getCell(42) == null ? "" : row.getCell(42).getRawValue();
				String department = row.getCell(43) == null ? "" : row.getCell(43).getRawValue();


				registerUploadService.insertChqRpsMIS(date, recvdDate, subType, callCategory, callId, policyNo, 
					    callSource, policyStatus, location1, state, callDesc, days, ageing, tatStatus, recvdBy, 
					    callSourceRef, productCode, ownership, status, discrepancyTag, newPrn, accountNo, ifscCode, 
					    nmCode, mode, clientNo, name, assigneeName, assigneeId, oPrn, chqNo, paymentDate, 
					    paymentAmount, status2, pymntReason, repatAlert, rs1CreditRemarks, rs1CheckingName, 
					    indicator, hold, holdCallId, callIdRef, callDescRef, department,  paramList);
			}

			registerUploadService.insertChqRpsMIS(paramList, s);
			
			
 			
			jdbctemplate.update("update [payout].[dbo].[RegisterFile] set flag='N' where [FileNames]='Cheque Reprocessing MIS'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ChequeReprocessingMISsucess";
	}

}

