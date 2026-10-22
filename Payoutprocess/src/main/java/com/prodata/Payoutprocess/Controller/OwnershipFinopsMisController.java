package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class OwnershipFinopsMisController implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FinopsMisService finopsMisService;
	
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			
			XSSFSheet report1Sheet = workbook.getSheet("ICICI Channel");
			if (report1Sheet != null) {
			List<String> excelColums1 = new ArrayList<String>();
			XSSFRow headerRow1 = report1Sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow1.getPhysicalNumberOfCells(); colIndx++) {
				excelColums1.add(headerRow1.getCell(colIndx).getStringCellValue());
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < report1Sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = report1Sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String subtype = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String ownerwiseSubtypes  = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String pdownership = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String ownership = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
		

				finopsMisService.insertOwnership(subtype, ownerwiseSubtypes, pdownership, ownership, paramList);

			}

			finopsMisService.insertOwnership(paramList, s);

		} 
			
			//-----------------------------------------------------------------		
	
			// Access Report 2 sheet
			XSSFSheet report2Sheet = workbook.getSheet("Other Channel"); 

			if (report2Sheet != null) {
				List<String> excelColumns2 = new ArrayList<String>();
				XSSFRow headerRow2 = report2Sheet.getRow(1);

				for (int colIndex = 0; colIndex < headerRow2.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns2.add(headerRow2.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList2 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 1; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report2Sheet.getRow(rowIndex);
					String subtype = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					String ownerwiseSubtypes  = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					String pdownership = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
					String ownership = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
					

					finopsMisService.insertOwnershipOther(subtype, ownerwiseSubtypes,pdownership , ownership, paramList2);
				}

				finopsMisService.insertOwnershipOther(paramList2, s);
			}
			
			
			//-----------------------------------------------------------------		
			
			
			
		}	
			
			catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
			
		return "Ownersucess";
	}

}
