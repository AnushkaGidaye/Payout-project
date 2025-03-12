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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class ClientMergerCopyOfBaseUpload  implements UploadProcessor   {
	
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
				
				
				String month = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String policyNo = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
			 	String applicationNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String prodCode = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String policyStatus = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String payoutAmount = row.getCell(5) == null ? "" : String.valueOf(row.getCell(5).getNumericCellValue()) ;
//				Date maturitydate = row.getCell(2) != null ? row.getCell(2).getDateCellValue() : null;
				Date payoutDate = row.getCell(6) != null ? row.getCell(6).getDateCellValue():null;
//				String payoutDate = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				  
				clientMergerUploadService.insertCMCopyOfBaseUpload(month, policyNo, applicationNo, prodCode, policyStatus,
						payoutAmount, payoutDate, paramList);
				

				
			}

			clientMergerUploadService.insertCMCopyOfBaseUpload(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='Copy of Base'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "CopyOfBaseSuccess";
	}

}
