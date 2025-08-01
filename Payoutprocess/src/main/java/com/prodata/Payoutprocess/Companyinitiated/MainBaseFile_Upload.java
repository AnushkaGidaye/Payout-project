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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
@RequestMapping("/payoutFile")
public class MainBaseFile_Upload implements UploadProcessor {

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
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				Date maturitydate = row.getCell(1) != null ? row.getCell(1).getDateCellValue() : null;
				String type = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String amount = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";


				uplfilesservice.insertpayout_file(contractno, maturitydate, type,amount, paramList);

			}

			uplfilesservice.insertpayout_file(paramList, s);
			
			//jdbctemplate.update("update [payout].[dbo].[payoutfile] set [maturitydate] = FORMAT(cast([maturitydate] as date),'dd-MM-yyyy') where appno is NULL");
			jdbctemplate.update("update payoutfile set maturitydate=CONCAT(SUBSTRING(maturitydate,9,2),SUBSTRING(maturitydate,5,3),'-',SUBSTRING(maturitydate,1,4)) where [maturitydate] like '%00:%'");
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Payout File'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "payout sucess";
	}

}
