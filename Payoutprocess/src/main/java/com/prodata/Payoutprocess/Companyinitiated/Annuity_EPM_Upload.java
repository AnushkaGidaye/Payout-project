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
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class Annuity_EPM_Upload implements UploadProcessor{

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	String fileHeaders[] = { "Policyno", "Callid", "Calltype", "Subtype", "Calldesc" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());

			}

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String policyno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String callid = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String calltype = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String subtype = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String calldesc = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				Date recvdate = row.getCell(6) != null ? row.getCell(6).getDateCellValue() : null;

				uplfilesservice.insertAnnuityemp_file(policyno, callid, calltype, subtype, calldesc, recvdate, paramList);

			}

			uplfilesservice.insertAnnuityemp_file(paramList, s);
			companyinitiatedservice.exequeryAnnuityEpm();
			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='N' where fileName='EPM Annuity File'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "emp sucess";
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
