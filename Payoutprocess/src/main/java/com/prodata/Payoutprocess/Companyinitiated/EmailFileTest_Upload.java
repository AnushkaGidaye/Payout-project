package com.prodata.Payoutprocess.Companyinitiated;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.assertj.core.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
public class EmailFileTest_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "Policyno", "Callid", "Calltype", "Subtype", "Calldesc" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			Map<String, Integer> headerNo = new HashMap();
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
 				
				if(Arrays.asList(fileHeaders).contains(headerRow.getCell(colIndx).getStringCellValue()) ) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
					headerNo.put(headerRow.getCell(colIndx).getStringCellValue(), Integer.valueOf(colIndx));
				}
				    
			}

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String policyno =  headerNo.get("Policyno") != null 
										? row.getCell(headerNo.get("Policyno")) != null ? row.getCell(headerNo.get("Policyno")).getStringCellValue() : ""
										: null;
				String callid =  headerNo.get("Callid") != null 
										? row.getCell(headerNo.get("Callid")) != null ? row.getCell(headerNo.get("Callid")).getStringCellValue() : ""
										: null;
				String calltype = headerNo.get("Calltype") != null 
										? row.getCell(headerNo.get("Calltype")) != null ? row.getCell(headerNo.get("Calltype")).getStringCellValue() : ""
										: null;
				String subtype = headerNo.get("Subtype") != null 
										? row.getCell(headerNo.get("Subtype")) != null ? row.getCell(headerNo.get("Subtype")).getStringCellValue() : ""
										: null;
				String calldesc = headerNo.get("Calldesc") != null 
										? row.getCell(headerNo.get("Calldesc")) != null ? row.getCell(headerNo.get("Calldesc")).getStringCellValue() : ""
										: null;
 

				uplfilesservice.insertemail_file(policyno, callid, calltype, subtype, calldesc, paramList);

			}

			uplfilesservice.insertemail_file(paramList, s);
		//	companyinitiatedservice.exeQueryEmpT_01();
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Email File'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "emp sucess";
	}

	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
