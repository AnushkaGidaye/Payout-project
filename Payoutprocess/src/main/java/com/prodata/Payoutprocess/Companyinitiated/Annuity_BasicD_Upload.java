package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class Annuity_BasicD_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	String fileHeaders[] = { "Contract Number", "Customer Client Number", "Cust Full Name", "Policy Status",
			"Application Number" };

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

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(1) == null)
//					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String customerclientno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String custfullname = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String policystatus = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String applicationno = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";

				uplfilesservice.insertbasicd_file_Annuity(contractno, customerclientno, custfullname, policystatus,
						applicationno, paramList);

			}

			uplfilesservice.insertbasicd_file_Annuity(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='N' where fileName='Basic D'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "bascid sucess";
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
