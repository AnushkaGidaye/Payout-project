package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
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
public class MWPAQueryUploadSurrender implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());

			// Access Report 1 sheet
			XSSFSheet report1Sheet = workbook.getSheet("Report 1"); // Replace "Report 1" with the actual name of your
																	// sheet

			// System.out.println("Mwpa in");
			if (report1Sheet != null) {
				List<String> excelColumns1 = new ArrayList<String>();
				XSSFRow headerRow1 = report1Sheet.getRow(0);

				for (int colIndex = 0; colIndex < headerRow1.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns1.add(headerRow1.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList1 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndx = 1; rowIndx < report1Sheet.getPhysicalNumberOfRows(); rowIndx++) {
					XSSFRow row = report1Sheet.getRow(rowIndx);
					String col1 = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();

					surrenderUploadService.insertmwpaqueryOne(col1, paramList1);
				}

				surrenderUploadService.insertmwpaqueryOne(paramList1, s);
			}

			// Access Report 2 sheet
			XSSFSheet report2Sheet = workbook.getSheet("Report 2"); // Replace "Report 2" with the actual name of your
																	// sheet

			if (report2Sheet != null) {
				List<String> excelColumns2 = new ArrayList<String>();
				XSSFRow headerRow2 = report2Sheet.getRow(0);

				for (int colIndex = 1; colIndex < headerRow2.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns2.add(headerRow2.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList2 = new ArrayList<MapSqlParameterSource>();

//				for (int rowIndex = 1; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {
//					XSSFRow row = report2Sheet.getRow(rowIndex);
//					String contract = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
//					String productCode = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
//					String statCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
//					String custIndicator = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
//					String deathDate = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
//					String srcebus = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();

				for (int rowIndex = 4; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report2Sheet.getRow(rowIndex);
					String contract = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					if ("".equals(contract))
						break;
					String productCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
					String statCode = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
					String custIndicator = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();

					String deathDateStr = row.getCell(5).getRawValue();
					BigInteger deathDate = "".equals(deathDateStr) || deathDateStr == null
							|| "#NA".equalsIgnoreCase(deathDateStr) || "#N/A".equalsIgnoreCase(deathDateStr) ? null
									: new BigInteger(deathDateStr);
//					String deathDate = row.getCell(5) == null ? ""
//							: row.getCell(5).getStringCellValue();
					String srcebus = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();

					surrenderUploadService.insertmwpaquery(contract, productCode, statCode, custIndicator, deathDate,
							srcebus, paramList2);
				}

				surrenderUploadService.insertmwpaquery(paramList2, s);
			}

			// Access Report 3 sheet
			XSSFSheet report3Sheet = workbook.getSheet("Report 5");
			if (report3Sheet != null) {
				List<String> excelColumns3 = new ArrayList<String>();
				XSSFRow headerRow3 = report3Sheet.getRow(0);

				for (int colIndex = 1; colIndex < headerRow3.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns3.add(headerRow3.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList3 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 4; rowIndex < report3Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report3Sheet.getRow(rowIndex);
					// Extract data from cells of Report 3 sheet
					String chdrnum = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					String role = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
					String clntnum = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();

					surrenderUploadService.insertmwpaReport5query(chdrnum, role, clntnum, paramList3);
				}

				surrenderUploadService.insertmwpaReport5query(paramList3, s);
			}

			// Access Report 4 sheet

			XSSFSheet report4Sheet = workbook.getSheet("Report 6"); // Replace "Report 4" with the actual name of your
																	// sheet

			if (report4Sheet != null) {
				List<String> excelColumns4 = new ArrayList<String>();
				XSSFRow headerRow4 = report4Sheet.getRow(0);

				for (int colIndex = 1; colIndex < headerRow4.getPhysicalNumberOfCells(); colIndex++) {
					excelColumns4.add(headerRow4.getCell(colIndex).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList4 = new ArrayList<MapSqlParameterSource>();

				for (int rowIndex = 4; rowIndex < report4Sheet.getPhysicalNumberOfRows(); rowIndex++) {
					XSSFRow row = report4Sheet.getRow(rowIndex);

					String clientNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
					String custFullName = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();

					// Call the insert method for Report 4 sheet
					surrenderUploadService.insertmwpaReport6query(clientNumber, custFullName, paramList4);
				}

				// Call the insert method for Report 4 sheet
				surrenderUploadService.insertmwpaReport6query(paramList4, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "mwpaquerysucess";

	}
}
