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
public class ConsoRawbasefileDataUpload  implements UploadProcessor   {
	
	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(2);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				
				String policyNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String type	 = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				Date maturitydate = row.getCell(2) != null ? row.getCell(2).getDateCellValue() : null;
				String xx = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				Date recDate = row.getCell(4) != null ? row.getCell(4).getDateCellValue() : null;
				String fy = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String fileName = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
 


				clientMergerUploadService.insertconsoRawData(policyNo, type, maturitydate, xx, recDate, fy, fileName, paramList);

				
			}

			clientMergerUploadService.insertconsoRawData(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='Conso Raw base file Data'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ConsoRawbasefileDataSuccess";
	}

}
