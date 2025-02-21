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
public class RegisterLegalMISUpload  implements UploadProcessor {

	@Autowired
	RegisterUploadService registerUploadService;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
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
		  		
				Date d2 = row.getCell(0).getDateCellValue(); 
		  	 	String recvdDate = (d2 == null) ? "" : formatter.format(d2);
		  	 	
//				String recvdDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String subType = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String prodCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String callId = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String policyNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String callSource = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String callDesc = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String days = row.getCell(7) == null ? "" : row.getCell(7).getRawValue();
				String ageing = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String recvdBy = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String policyStatus = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String glSuspense = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String amount = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String clientId = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String clientName = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String prn = row.getCell(15) == null ? "" : row.getCell(15).getRawValue();
				String remark = row.getCell(16) == null ? "" : row.getCell(16).getRawValue();
				String requirement = row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
				String accountNo = row.getCell(18) == null ? "" : row.getCell(18).getRawValue();
				String ifscCode = row.getCell(19) == null ? "" : row.getCell(19).getRawValue();
				String nmCode = row.getCell(20) == null ? "" : row.getCell(20).getRawValue();
				String holdCallId = row.getCell(21) == null ? "" : row.getCell(21).getRawValue();
				String notes = row.getCell(22) == null ? "" : row.getCell(22).getRawValue();




				registerUploadService.insertRegisterLegalMIS(recvdDate, subType, prodCode, callId, policyNo, callSource, 
					    callDesc, days, ageing, recvdBy, policyStatus, glSuspense, amount, clientId, clientName, prn, 
					    remark, requirement, accountNo, ifscCode, nmCode, holdCallId, notes, paramList);

				
			}

			registerUploadService.insertRegisterLegalMIS(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[RegisterFile] set flag='N' where [FileNames]='Legal MIS'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "LegalStatussucess";
	}

}


