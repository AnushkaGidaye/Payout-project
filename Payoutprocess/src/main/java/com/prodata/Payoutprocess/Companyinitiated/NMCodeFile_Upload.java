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

@Service
public class NMCodeFile_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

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
				if (row.getCell(0) == null)
					break;
				String ifscCode = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String NM_Code = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";

				uplfilesservice.insertNmCodeList(ifscCode, NM_Code, paramList);

			}

			uplfilesservice.insertNmCodeList(paramList, s);
			jdbctemplate.update(
					"update a set a.ifsccode = b.ifscCode from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.bankacc=b.NM_Code and a.[accno remark] != 'No Mandate'");
			jdbctemplate.update(
					"update a set a.nmcode = b.NM_Code from [payout].[dbo].[payoutfile] a,[payout].[dbo].[NM_Code_List] b where a.ifsccode=b.ifscCode and a.[accno remark] != 'No Mandate'");
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='NM_Code File'");

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "NMCodesucess";
	}

}
