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
public class FinopsMisPayoutSPOCCont implements UploadProcessor{

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FinopsMisService finopsMisService;

	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			
			// Access Report 1 sheet
			XSSFSheet report1Sheet = workbook.getSheet("RegulatoryICICIChannel"); 
			if (report1Sheet != null) {
				List<String> excelColumns1 = new ArrayList<String>();
				XSSFRow headerRow1 = report1Sheet.getRow(0);

				for (int colIndex = 1; colIndex < headerRow1.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns1.add(headerRow1.getCell(colIndex).getStringCellValue());
				}

		
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < report1Sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = report1Sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String RegulatorySubTypeRegICICI = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String payoutSPOCRegIC = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					finopsMisService.insertRegIciciPayoutSpoc(RegulatorySubTypeRegICICI, payoutSPOCRegIC, paramList);

			}

			finopsMisService.insertRegIciciPayoutSpoc(paramList, s);
			
			
			}
	//-----------------------------------------------------------------		
			// Access Report 2 sheet
			XSSFSheet report2Sheet = workbook.getSheet("RegulatoryOtherChannel"); 

			if (report2Sheet != null) {
				List<String> excelColumns2 = new ArrayList<String>();
				XSSFRow headerRow2 = report2Sheet.getRow(0);

				for (int colIndex = 1; colIndex < headerRow2.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns2.add(headerRow2.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList2 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 1; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report2Sheet.getRow(rowIndex);
					String regulatorySubTypeRegIC = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					String payoutSPOCRegOth = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					

					finopsMisService.insertRegOtherPayoutSpoc(regulatorySubTypeRegIC, payoutSPOCRegOth, paramList2);
				}

				finopsMisService.insertRegOtherPayoutSpoc(paramList2, s);
			}
			
			
			//-----------------------------------------------------------------		
		
			
			XSSFSheet report3Sheet = workbook.getSheet("NonRegulatoryICICIChannel "); 
			if (report3Sheet != null) {
				List<String> excelColumns3 = new ArrayList<String>();
				XSSFRow headerRow3 = report3Sheet.getRow(3);

				for (int colIndex = 1; colIndex < headerRow3.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns3.add(headerRow3.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList3 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 1; rowIndex < report3Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report3Sheet.getRow(rowIndex);

					String regulatorySubTypeNonRegICI = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
					String payoutSPOCNonRegICI = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					

					finopsMisService.insertNonRegICICIPayoutSpoc(regulatorySubTypeNonRegICI, payoutSPOCNonRegICI, paramList3);
				}

				finopsMisService.insertNonRegICICIPayoutSpoc(paramList3, s);
			}

			
			XSSFSheet report4Sheet = workbook.getSheet("NonRegulatoryOtherChannel"); 

			if (report4Sheet != null) {
				List<String> excelColumns4 = new ArrayList<String>();
				XSSFRow headerRow4 = report4Sheet.getRow(3);

				for (int colIndex = 1; colIndex < headerRow4.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns4.add(headerRow4.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList4 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 1; rowIndex < report4Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report4Sheet.getRow(rowIndex);

					String regulatorySubTypeNonRegOth = row.getCell(0) == null ? "":row.getCell(0).getStringCellValue(); 
					String payoutSPOCNonRegOth = row.getCell(1) == null ? "":row.getCell(1).getStringCellValue();

					finopsMisService.insertNonRegOtherPayoutSpoc(regulatorySubTypeNonRegOth, payoutSPOCNonRegOth, paramList4);
				}

				finopsMisService.insertNonRegOtherPayoutSpoc(paramList4, s);
			}

		
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SPOC";
	}

}

