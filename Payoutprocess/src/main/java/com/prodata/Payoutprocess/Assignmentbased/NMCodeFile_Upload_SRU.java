package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruUploadService;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NMCodeFile_Upload_SRU implements UploadProcessor {

	
    @Autowired
	BaseFileUploadService uplfilesservice;
	
	@Autowired
	SruUploadService assignmentbasedservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			// Load Excel File
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

			// Start reading from row 1 (skip header)
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null) 
					break;
				
				
				String ChequeType = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String nmcode = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";

				// Add into parameter list
				assignmentbasedservice.insertNMCodeData(ChequeType, nmcode, paramList, s);
			}

			assignmentbasedservice.insertNMCodeData(paramList, s);

		

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "NMCodeFilesucess";
	}

}