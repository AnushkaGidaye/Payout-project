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
public class RegisterTOFUpload implements UploadProcessor {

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
		  		
				 
//		  	 	String recvdDate = (d2 == null) ? "" : formatter.format(d2);
		  	 	
//				String recvdDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
		  	 	String callId = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
		  	 	Date d2 = row.getCell(1).getDateCellValue();
		  	 	String holdDate = (d2 == null) ? "" : formatter.format(d2);
 		  	 	Date d3 = row.getCell(2).getDateCellValue();
		  	 	String tillDate = (d2 == null) ? "" : formatter.format(d2);
  		  	 	String ageing = row.getCell(3) == null ? "" : row.getCell(3).getRawValue();
		  	 	String contractNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
		  	 	String source = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
		  	 	String callType = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
		  	 	String subType = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
		  	 	String recvdBy = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
		  	 	String callDesc = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
		  	 	String ownership = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
		  	 	String department = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();

		  	 	registerUploadService.insertRegisterTOF(callId, holdDate, tillDate, ageing, contractNo, source, 
		  	 		    callType, subType, recvdBy, callDesc, ownership, department, paramList);


				
			}

			registerUploadService.insertRegisterTOF(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[RegisterFile] set flag='N' where [FileNames]='TOF'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "TOFStatussucess";
	}

}


