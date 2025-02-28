package com.prodata.Payoutprocess.Disbursal;

import java.util.ArrayList;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GAMasterChecklistClaims  implements UploadProcessor{

	@Autowired
	GroupAsiaService groupAsiaService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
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
//				if (row.getCell(0) == null)
//					break;
			
				String masterCode = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String productCode = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String applicationNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String masterPolicyNo = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String sourceCode = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String assigneeCode = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String masterName = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String bankAccountNo = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String bankName = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String nmCode = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String ifscCode = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String remarks = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String accountAuthenticationstatus = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String accountAuthenticationdate = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String nameAsperBank = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String nameMatch = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String sPOC = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
			

				
				groupAsiaService.insertMasterChecklistClaims(masterCode, productCode, applicationNo, masterPolicyNo, sourceCode, assigneeCode, masterName, bankAccountNo, bankName, nmCode, ifscCode, remarks, accountAuthenticationstatus, accountAuthenticationdate, nameAsperBank, nameMatch, sPOC, paramList);
				
				

			}

			groupAsiaService.insertMasterChecklistClaims(paramList, s);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SucessMasterClaims";
	}

}
