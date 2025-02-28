package com.prodata.Payoutprocess.Companyinitiated;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.prodata.Payoutprocess.Service.COIMISUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class CoiMisAnnuityBasefileUpload implements UploadProcessor  {
	
	@Autowired
	COIMISUploadService coiMisUploadService;
	
 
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
 		
				String chdrNum = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String repnum = row.getCell(1) == null ? "" : row.getCell(1).getRawValue();
				String applicationNo = row.getCell(2) == null ? "" : row.getCell(2).getRawValue();
				String remark = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String regPayFreq = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String totAmnt = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String newOldRemark = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String nextPayDate = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String custName = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String clientId = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();




				coiMisUploadService.insertCoiMisAnnuity(chdrNum, repnum, applicationNo, remark, regPayFreq, totAmnt, 
                        newOldRemark, nextPayDate, custName, clientId, paramList);

				
			}

			coiMisUploadService.insertCoiMisAnnuity(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[CoiMiSFileName] set Flag='N' where [FileNames]='Annuity Base file'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "baseFileAnnuitySuccess";
	}

}
