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
public class ExceptionPayoutCollectionPrompt implements ExceptionAssigneeMWPARepo {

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

					String contractNumber = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String receiptNumber = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String custFullName = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String payType = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String receiptDate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String origAmount = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String chequeNumber = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String chequeDate = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String chequeType = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String bankCode = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String moneyRealizationDate = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String reverseRept = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";

					// Note: Please note that the above code assumes the presence of the required
					// methods and variables. Make sure you have defined them appropriately in your
					// code.

					// Create a DataObject object and populate it with the values
					exceptionAssigneeRepoImpl.filePayoutCollectionPrompt(contractNumber, receiptNumber, custFullName,
							payType, receiptDate, origAmount, chequeNumber, chequeDate, chequeType, bankCode,
							moneyRealizationDate, reverseRept, paramList);

				}

				exceptionAllRepoimpl.upl_PayoutCollectionPrompt(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessCollectionPrompt";
	}

}
