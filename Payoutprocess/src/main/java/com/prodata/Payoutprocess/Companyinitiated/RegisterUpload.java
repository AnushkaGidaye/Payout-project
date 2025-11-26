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
public class RegisterUpload implements UploadProcessor {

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
		  		
		   	 	
//				String recvdDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					String rldgcoy  = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					String sacsCode = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					String rldgPfx = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
					String rldgAcct = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
					String origCurr = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
					String sacsTyp = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
					String sacsCurBal = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//					String sacsCurBal = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
					String userProfile = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
					String jobName = row.getCell(8) == null ? "" : row.getCell(8).getRawValue();
					String datime = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
					String statCode = row.getCell(10) == null ? "" : row.getCell(10).getRawValue();


					registerUploadService.insertRegisterMail(rldgcoy, sacsCode, rldgPfx, rldgAcct, origCurr, sacsTyp,
							sacsCurBal, userProfile, jobName, datime, statCode, paramList);

				
			}

			registerUploadService.insertRegisterMail(paramList, s);
			
			jdbctemplate.update("UPDATE RegisterMailFile\r\n"
					+ "SET policyNo =\r\n"
					+ "    CASE\r\n"
					+ "        WHEN LEN(RLDGACCT) = 8 THEN RLDGACCT\r\n"
					+ "        WHEN LEN(RLDGACCT) > 8 THEN LEFT(RLDGACCT, 8)\r\n"
					+ "    END");

			
			jdbctemplate.update("update [payout].[dbo].[RegisterFile] set flag='N' where [FileNames]='Register Mail'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Registermailsucess";
	}

}


