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
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String subtype = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String ownerwiseSubtypes  = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String pdownership = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String ownership = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
		

				finopsMisService.insertOwnership(subtype, ownerwiseSubtypes, pdownership, ownership, paramList);

			}

			finopsMisService.insertOwnership(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Ownersucess";
	}

}
