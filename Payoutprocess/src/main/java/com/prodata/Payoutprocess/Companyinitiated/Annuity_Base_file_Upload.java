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
public class Annuity_Base_file_Upload implements UploadProcessor{

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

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

//				if (row.getCell(1) == null)
//					break;
				String chdrunm = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String repNum = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String applicationNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String remark = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String regPayRef = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String totalAmt = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String remark2 = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String nextPayDate = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";

				uplfilesservice.insert_Annuity_Basefile(chdrunm, repNum, applicationNo, remark, regPayRef , totalAmt,
						remark2,nextPayDate, paramList);

			}
 			uplfilesservice.insert_Annuity_Basefile(paramList, s);

			// -------------------------------------------------------------------------------------------------------------------------------------------
			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='N' where fileName='Annuity Base file'");

			// -------------------------------------------------------------------------------------------------------------------------------------------

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Annuity Base File sucess";
	}

}
