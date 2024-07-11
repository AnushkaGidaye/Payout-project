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
public class ExceptionAssigneeBoController implements ExceptionAssigneeMWPARepo {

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

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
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

					String contractNo = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String assigneeId = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String assigneeName = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String clientNumber = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String policyStatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String suspenseAmount = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String custFullName = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String custIndicator = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String dateOfDeath = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";

					exceptionAssigneeRepoImpl.fileAssigneeBO(contractNo, assigneeId, assigneeName, clientNumber,
							policyStatus, suspenseAmount, custFullName, custIndicator, dateOfDeath, paramList);

				}

				exceptionAllRepoimpl.upl_AssigneeBO(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessAssignee";
	}

}
