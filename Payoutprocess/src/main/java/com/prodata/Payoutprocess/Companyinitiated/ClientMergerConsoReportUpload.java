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
public class ClientMergerConsoReportUpload implements UploadProcessor   {
	
	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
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
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				
				
				String payDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String authDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
			 	String clntNum = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String reqnNo = row.getCell(3) == null ? "" : row.getCell(3).getRawValue();
				String amount = row.getCell(4) == null ? "" : row.getCell(4).getRawValue();
				String reqnType = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String chdrNum = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String ttmPrcNo = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String sapName = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String cntType = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String pymtSurc = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String bankAccKey = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String ifsc = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String bankDesc = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String bankKey = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String remark = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();

 
 


				clientMergerUploadService.insertCMConsoReportUpload(payDate, authDate, clntNum, reqnNo, amount, reqnType, chdrNum, 
                        ttmPrcNo, sapName, cntType, pymtSurc, bankAccKey, ifsc, 
                        bankDesc, bankKey, remark , paramList);
				

				
			}

			clientMergerUploadService.insertCMConsoReportUpload(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='Conso Report'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ConsoReportSuccess";
	}

}
