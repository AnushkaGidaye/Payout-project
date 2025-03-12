package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.ReconService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ReconGlRegisterUplCont implements UploadProcessor {
	
	@Autowired
	ReconService reconService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;

				String contract = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String productCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String statcode = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String custIndicator = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String deathDate = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String srcebus = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();

				
				reconService.insertGlRegisterFile(contract, productCode, statcode, custIndicator, deathDate, srcebus, paramList);

			}

			reconService.insertGlRegisterFile(paramList, s);
			

//			jdbcTemplate.update("update  [payout].[dbo].[tbl_ClientMargerBo] set BoOwnRemark='OK'  where clntcount='1' and policycount='1'");
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "GlSucess";
	}

}
