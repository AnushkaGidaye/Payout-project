package com.prodata.Payoutprocess.Companyinitiated;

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
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;
@Service
public class BasicD_UploadT30  implements UploadProcessor {
	
	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
//
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String customerclientno = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String custfullname = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String policystatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String applicationno = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";

				uplfilesservice.insertbasicd_fileT30(contractno, customerclientno, custfullname, policystatus, applicationno, paramList);
						

			}

			uplfilesservice.insertbasicd_fileT30(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Basic D T90'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "BasicDEpm";
	}
}

