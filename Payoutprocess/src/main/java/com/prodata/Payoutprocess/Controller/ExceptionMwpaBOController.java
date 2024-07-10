package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ExceptionAssigneeMWPARepo;
import com.prodata.Payoutprocess.repo.impl.ExceptionAllRepoimpl;
import com.prodata.Payoutprocess.repo.impl.ExceptionAssigneeRepoImpl;

@Service
public class ExceptionMwpaBOController implements ExceptionAssigneeMWPARepo {

	@Autowired
	ExceptionAssigneeRepoImpl exceptionAssigneeRepoImpl;

	@Autowired
	ExceptionAllRepoimpl exceptionAllRepoimpl;

	@Override
	public String fileUpload(File file, HttpSession s) {
		try {

//			if(file.getName().endsWith("xls")) {
//				
//			} else {
//				
//			}
			XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(file));
			// HSSFWorkbook workbooks = new HSSFWorkbook(new FileInputStream(file));

			String sheetName;

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
				sheetName = workbook.getSheetName(sheetIndx);

				if (sheetName.equals("Report 6")) {
					XSSFSheet sheet = workbook.getSheetAt(sheetIndx);

					// HSSFSheet sheets = workbooks.getSheetAt(sheetIndx);

					List<String> excelColums = new ArrayList<String>();
					XSSFRow headerRow = sheet.getRow(0);

					// HSSFRow headerRows = sheets.getRow(0);

					for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
						excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
					}

					// if (!validateHeader(excelColums)) {
					// return "failed";
					// }

					//System.out.println("inn----------fileupload  " + sheetIndx);

					List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
					for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

						XSSFRow row = sheet.getRow(rowIndx);

						// HSSFRow row1 = sheets.getRow(rowIndx);

						String clientNumber = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
						String custFullName = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";

						exceptionAssigneeRepoImpl.fileMwpaBo(clientNumber, custFullName, paramList);

					}

					exceptionAllRepoimpl.upl_MwpaBo(paramList, s);
				}

				else if (sheetName.equals("Report 2")) {

					XSSFSheet sheet = workbook.getSheetAt(sheetIndx);

					// HSSFSheet sheets = workbooks.getSheetAt(sheetIndx);

					List<String> excelColums = new ArrayList<String>();
					XSSFRow headerRow = sheet.getRow(0);

					// HSSFRow headerRows = sheets.getRow(0);

					for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
						excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
					}

					// if (!validateHeader(excelColums)) {
					// return "failed";
					// }

					//System.out.println("inn----------fileupload  " + sheetIndx);

					List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
					for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

						XSSFRow row = sheet.getRow(rowIndx);

						// HSSFRow row1 = sheets.getRow(rowIndx);

						String contract = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
						String productCode = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
						String statcode = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
						String custIndicator = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
						String deathDate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
						String srcebus = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";

						exceptionAssigneeRepoImpl.fileMwpaBo2(contract, productCode, statcode, custIndicator, deathDate,
								srcebus, paramList);

					}

					exceptionAllRepoimpl.upl_MwpaBo2(paramList, s);

				}
				
				
				else if(sheetName.equals("Report 5")){


					XSSFSheet sheet = workbook.getSheetAt(sheetIndx);

					// HSSFSheet sheets = workbooks.getSheetAt(sheetIndx);

					List<String> excelColums = new ArrayList<String>();
					XSSFRow headerRow = sheet.getRow(0);

					// HSSFRow headerRows = sheets.getRow(0);

					for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
						excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
					}

					// if (!validateHeader(excelColums)) {
					// return "failed";
					// }

					//System.out.println("inn----------fileupload  " + sheetIndx);

					List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
					for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

						XSSFRow row = sheet.getRow(rowIndx);

						// HSSFRow row1 = sheets.getRow(rowIndx);

						String chdrnum = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
						String role = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
						String clntnum = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					
						exceptionAssigneeRepoImpl.fileMwpaBo5(chdrnum, role, clntnum, paramList);

					}

					exceptionAllRepoimpl.upl_MwpaBo5(paramList, s);

				
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucess_MWPA_BO";
	}

}
