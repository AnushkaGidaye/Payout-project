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

import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
public class Annuity_FileUpload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 0; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(1) == null)
//					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String repNum = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String ApplicationNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String regPay = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String nextPayDate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";

				uplfilesservice.insertAnnuityFile(contractno, repNum, ApplicationNo, regPay, nextPayDate, paramList);

			}

			uplfilesservice.insertAnnuityFile(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Annuity File'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "annuity sucess";
	}

}
