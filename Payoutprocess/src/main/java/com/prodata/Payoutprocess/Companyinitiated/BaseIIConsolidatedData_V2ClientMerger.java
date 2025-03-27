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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class BaseIIConsolidatedData_V2ClientMerger implements UploadProcessor   {
	
	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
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
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				
				String applicationNumberGcb = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String policyNoGcb = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				Date riskCommencementDate = row.getCell(2) != null ? row.getCell(2).getDateCellValue() : null;

				//String riskCommencementDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				double billingFrequency = row.getCell(3) == null ? 0 : row.getCell(3).getNumericCellValue();
				
				//String billingFrequency = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String custFullName = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String productCode = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String policyStatus = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				double payoutAmount  = row.getCell(7) == null ? 0 : row.getCell(7).getNumericCellValue();
				
//				String payoutAmount = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();

				Date payoutDate = row.getCell(8) != null ? row.getCell(8).getDateCellValue() : null;
// 				String payoutDate = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
//				Date month = row.getCell(9) != null ? row.getCell(9).getDateCellValue() : null;
				String month = row.getCell(9) == null ? "" : row.getCell(9).getRawValue();

//				double customerClientNumber = row.getCell(10) == null ? 0 : row.getCell(10).getNumericCellValue();				
				String customerClientNumber = row.getCell(10) == null ? "" : row.getCell(10).getRawValue();
				Date firstIssuanceDate = row.getCell(11) != null ? row.getCell(11).getDateCellValue() : null;
//				String firstIssuanceDate = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String sourceOfBusiness = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();

				
				clientMergerUploadService.insertBaseConsolidateUpload(
					    applicationNumberGcb, policyNoGcb, riskCommencementDate, billingFrequency, 
					    custFullName, productCode, policyStatus, payoutAmount, payoutDate, 
					    month, customerClientNumber, firstIssuanceDate, sourceOfBusiness,paramList
					);

				  	   

				
			}

			clientMergerUploadService.insertBaseConsolidateUpload(paramList, s);
			
		    Date date = Calendar.getInstance().getTime();
		    DateFormat Formatter = new SimpleDateFormat("yyyy-MM-dd");
		    String today = Formatter.format(date);
	 		jdbctemplate.update("update [payout].[dbo].[BaseToConsolidateDataV2] set upl_date = '"+today+"'");

	 		
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='Base II Consolidated Data_V2'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "BaseIIConsolidatedData_V2success";
	}

}
