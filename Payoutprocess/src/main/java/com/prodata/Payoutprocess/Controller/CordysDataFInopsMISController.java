package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CordysDataFInopsMISController implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FinopsMisService finopsMisService;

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
//				if (row.getCell(0) == null)
//					break;
				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String CHDRNUM = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String CNTTYPE = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String STATCODE = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String BATCTRCDE = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String SPLINDIC = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String TRANSACTION_DATE = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String OCCDATE = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String PTDATE = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String USER_PROFILE = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String SURNAME1 = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String GIVENAME = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String CLNTNUM = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String TTMPRCNO = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String SURNAME = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String GIVNAME = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String CLNTNUM1 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String SACSCURBAL = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
//				String x1 = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
//				String x2 = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
//				String x3 = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String Vender = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();

				finopsMisService.insertcordysData(date, CHDRNUM, CNTTYPE, STATCODE, BATCTRCDE, SPLINDIC,
						TRANSACTION_DATE, OCCDATE, PTDATE, USER_PROFILE, SURNAME1, GIVENAME, CLNTNUM, TTMPRCNO, SURNAME,
						GIVNAME, CLNTNUM1, SACSCURBAL, Vender, paramList);

			}

			finopsMisService.insertcordysData(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Cordyssucess";
	}

}
