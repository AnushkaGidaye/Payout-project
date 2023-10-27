package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.LoanUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class LoanAmount implements UploadProcessor {

	@Autowired
	LoanUploadService loanupload;
	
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
//				if (row.getCell(0) == null)
//					break;
				String policyNo = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String Callid = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String Amt = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				

				loanupload.insertLoanAMount(policyNo,Callid,Amt,paramList);

			}

			loanupload.insertLoanAmountfile(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[tbl_LoanFileName] set flag='N' where [LoanFileName]='Loan Amount'");

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "LoanAmount";
	}

}
