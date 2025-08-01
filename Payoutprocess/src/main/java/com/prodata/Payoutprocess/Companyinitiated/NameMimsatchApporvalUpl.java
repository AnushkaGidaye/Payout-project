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
public class NameMimsatchApporvalUpl implements UploadProcessor {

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
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(3);
//			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
							 
					

				String policyNo = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
                String dueDate = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String nameMismatchipruRemark = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String nameMismatchIPRUconfrimationmailby = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
			
				uplfilesservice.NameMimsatchApporvalUpl(policyNo, dueDate, nameMismatchipruRemark, nameMismatchIPRUconfrimationmailby, paramList);
						

			}

			uplfilesservice.NameMimsatchApporvalUpl(paramList, s);
			
			jdbctemplate.update("update a set a.NameMismatchipruRemark=b.NameMismatchipruRemark ,a.NameMismatchIPRUConfrimationMailBy=b.NameMismatchIPRUConfrimationMailBy from [payout].[dbo].[payoutfile]  a,[payout].[dbo].[tbl_NameMimsatchApporval] b where a.contractno=b.PolicyNo and a.maturitydate=b.DueDate");

		
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "successNameMismatchApp";
	}

}
