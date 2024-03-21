package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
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
public class SurrenderReinstatementMIS_SU implements UploadProcessor {
	
	@Autowired
	SurrenderUploadService surrenderUploadService;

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
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;

//				String RecvdDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				
				Date RecvdDate = null; // Initialize as null initially

				Cell cell11 = row.getCell(0); // Assuming the cell at index 8

				if (cell11 != null) {
					RecvdDate = (Date) cell11.getDateCellValue();
				}
				String Subtype = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String Callid = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String Policyno = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String Remark = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String SubRemark = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String Owner = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String Callsource = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String Location1 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String Calldesc = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();

				surrenderUploadService.SuReistMIS(RecvdDate, Subtype, Callid, Policyno, Remark, SubRemark,
						Owner, Callsource, Location1, Calldesc, paramList);

			}

			surrenderUploadService.SuReistMIS(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Surrender Reinstatement MIS'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SUReistSuccess";
	}
}
