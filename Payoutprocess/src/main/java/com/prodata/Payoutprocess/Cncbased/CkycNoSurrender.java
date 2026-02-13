package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CkycNoSurrender implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 1; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
			
			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String clientNumber = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String clientRole = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String issueauth = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";

				surrenderUploadService.insert_Ckyc(contractno, clientNumber, clientRole, issueauth, paramList);

			}

			surrenderUploadService.insert_Ckyc(paramList, s);

			jdbctemplate.update("update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='CKYC NO'");

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "payoutckyctsucess";
	}

}
