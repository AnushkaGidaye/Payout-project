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
public class LppsfileuplSurrender implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

//	String fileHeaders[] = { "RLDGCOY", "SACSCODE", "RLDGPFX", "RLDGACCT", "ORIGCURR", "SACSTYP", "SACSCURBAL",
//			"USER_PROFILE", "JOB_NAME" };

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

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				String rldgcoy = row.getCell(0).getStringCellValue().equals("null") ? ""
						: row.getCell(0).getStringCellValue();
				String sacscode = row.getCell(1).getStringCellValue().equals("null") ? ""
						: row.getCell(1).getStringCellValue();
				String rldgpfx = row.getCell(2).getStringCellValue().equals("null") ? ""
						: row.getCell(2).getStringCellValue();
				String rldgacct = row.getCell(3).getStringCellValue().equals("null") ? ""
						: row.getCell(3).getStringCellValue();
				String origcurr = row.getCell(4).getStringCellValue().equals("null") ? ""
						: row.getCell(4).getStringCellValue();
				String sacstyp = row.getCell(5).getStringCellValue().equals("null") ? ""
						: row.getCell(5).getStringCellValue();
				Double sacscurbal = row.getCell(6).getNumericCellValue();
				String userprofile = row.getCell(7).getStringCellValue().equals("null") ? ""
						: row.getCell(7).getStringCellValue();
				String jobname = row.getCell(8).getStringCellValue().equals("null") ? ""
						: row.getCell(8).getStringCellValue();
				String datime = row.getCell(9).getStringCellValue();
				String statcode = row.getCell(10).getStringCellValue().equals("null") ? ""
						: row.getCell(10).getStringCellValue();

				surrenderUploadService.lppsfileuplaodSU(rldgcoy, sacscode, rldgpfx, rldgacct, origcurr, sacstyp,
						sacscurbal, userprofile, jobname, datime, statcode, paramList);
			}
			surrenderUploadService.lppsfileuplaodSU(paramList, s);

			jdbctemplate.update("update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='LPPS File'");

//			cncbaseduplservice.query();

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "lpps sucess";
	}
}
