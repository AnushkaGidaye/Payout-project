package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
import java.text.DateFormat;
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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class MedicalTriggerCasesUpload  implements UploadProcessor{
	
	@Autowired
	FreelookUploadService freelookUploadService;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet report1Sheet = workbook.getSheet("Sum Assured"); // Replace "Report 1" with the actual name of your
 			
 			//System.out.println("Sum Assured");
			if (report1Sheet != null) {
				List<String> excelColumns1 = new ArrayList<String>();
				XSSFRow headerRow1 = report1Sheet.getRow(0);

				for (int colIndex = 0; colIndex < headerRow1.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns1.add(headerRow1.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList1 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndx = 1; rowIndx < report1Sheet.getPhysicalNumberOfRows(); rowIndx++) {
					XSSFRow row = report1Sheet.getRow(rowIndx);

 					String contractNumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
 					if(contractNumber.toLowerCase().contains("sum")) break;
	 				//String contractNumber = "".equals(cnn) || cnn==null? null :  new String(cnn);
     				String tsi = row.getCell(1) == null ? "" : row.getCell(1).getRawValue();
					BigInteger totalSumInsured = "".equals(tsi) ||tsi==null? null : new BigInteger(tsi);
  					freelookUploadService.insertSumAssured(contractNumber, totalSumInsured, paramList1);
				}

				freelookUploadService.insertSumAssured(paramList1, s);
			}

			XSSFSheet report2Sheet = workbook.getSheet("Medical Trigger Cases"); // Replace "Report 2" with the actual name of your
																	// sheet

			if (report2Sheet != null) {
				List<String> excelColumns2 = new ArrayList<String>();
				XSSFRow headerRow2 = report2Sheet.getRow(0);

				for (int colIndex = 0; colIndex < headerRow2.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns2.add(headerRow2.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList2 = new ArrayList<MapSqlParameterSource>();

				String contractNumber = "";
				DateFormat Formatter = new SimpleDateFormat("MM/dd/yyyy");
				for (int rowIndex = 1; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report2Sheet.getRow(rowIndex);
					
					try {
						contractNumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					}catch(IllegalStateException e) {
						if(e.getMessage().contains("Cannot get a text value from a numeric cell")) break;
						
					}
	 				//String contractNumber = "".equals(cnn) || cnn==null? null :  new String(cnn);
	 			   
					String transactionCode = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
	 				//String transactionCode = "".equals(tc) || tc==null? null :  new String(tc);

					Date date = row.getCell(2).getDateCellValue();
					String medRecdBranch = date == null ? "" : Formatter.format(date);

				//	String medRecdBranch = date == null ? "" : date.toString();
 
					String zdoctorCode = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
 					 
 					String tsi = row.getCell(4) == null ? "" : row.getCell(4).getRawValue();
 					BigInteger totalSumInsured = "".equals(tsi) ||tsi==null? null : new BigInteger(tsi);

					String callID = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
  					  
					freelookUploadService.insertMedicalTrigger(contractNumber, transactionCode, medRecdBranch, zdoctorCode, totalSumInsured, callID, paramList2);
							
				}

				freelookUploadService.insertMedicalTrigger(paramList2, s);
				
				jdbctemplate.update("update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='Medical Trigger Cases'");
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "medicalsuccess";

	}

}
