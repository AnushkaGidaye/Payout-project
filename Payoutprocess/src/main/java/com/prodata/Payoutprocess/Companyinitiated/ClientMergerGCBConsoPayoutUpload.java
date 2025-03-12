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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ClientMergerGCBConsoPayoutUpload implements UploadProcessor   {
	
	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;


	String fileHeaders[] = { "ContractNo"};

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
				String policyno =  headerNo.get("ContractNo") != null 
										? row.getCell(headerNo.get("ContractNo")) != null ? row.getCell(headerNo.get("ContractNo")).getStringCellValue() : ""
										: null;
				 
 

				clientMergerUploadService.insertCMGCBConsoPayoutUpload(policyno, paramList);
				
			}

			clientMergerUploadService.insertCMGCBConsoPayoutUpload(paramList, s);
		//	companyinitiatedservice.exeQueryEmpT_01();
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='GCB Conso payout'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "GCBPayoutsucess";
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
