package com.prodata.Payoutprocess.Companyinitiated;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
public class RegisterStatusUpload implements UploadProcessor {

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
				String policyNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String applicationNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String productCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String policyStatus = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String sacsTyp = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String sacsCurBal = row.getCell(5) == null ? "" : row.getCell(5).getRawValue();
				String userProfile = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				Date d1 = row.getCell(7).getDateCellValue(); 
		  	 	String datime = (d1 == null) ? "" : formatter.format(d1);
		  	
//				String datime = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
		  		Date d2 = row.getCell(8).getDateCellValue(); 
		  	 	String todayDate = (d2 == null) ? "" : formatter.format(d2);
		  	
//		  	 	String todayDate = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String ageing = row.getCell(9) == null ? "" : row.getCell(9).getRawValue();
				String ageingBucket = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String mode = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String prn = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String payDate = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String authDate = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String remark = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String reason = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String holdData = row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
				String callDesc = row.getCell(18) == null ? "" : row.getCell(18).getRawValue();
				String ownership = row.getCell(19) == null ? "" : row.getCell(19).getRawValue();
				String department = row.getCell(20) == null ? "" : row.getCell(20).getRawValue();
				String callId = row.getCell(21) == null ? "" : row.getCell(21).getRawValue();
				String baseNonBase = row.getCell(22) == null ? "" : row.getCell(22).getRawValue();
				String ownershipStatus = row.getCell(23) == null ? "" : row.getCell(23).getRawValue();



				registerUploadService.insertRegisterStatus(policyNo, applicationNumber, productCode, policyStatus, sacsTyp, 
					    sacsCurBal, userProfile, datime, todayDate, ageing, ageingBucket, mode, prn, payDate, authDate, 
					    remark, reason, holdData, callDesc, ownership, department, callId, baseNonBase, ownershipStatus, paramList);
			}

			registerUploadService.insertRegisterStatus(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[RegisterFile] set flag='N' where [FileNames]='Register Status'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "RegisterStatussucess";
	}

}


