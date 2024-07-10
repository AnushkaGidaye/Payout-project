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
public class ExceptionBulkSingleExptProcessing implements ExceptionAssigneeMWPARepo {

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

					String prnNo = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String policyNo = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String clientNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String exceptionName = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String exceptionStatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String exceptionError = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String vendorId = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String payAmt = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String clntNum = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String reqnType = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String pymtSurc = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String payType = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String maxRecDate = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String cownNum = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String agntNum = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String bankAccKey = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String bankDesc = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String ifsc = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String salutl = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String lgivname = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String lsurname = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String bnyclt = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String cnttype = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String ctypedes = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String custIndicator = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String descr = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String accntBalLpEo = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String accntBalLpPs = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String accntBalLpS = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String accntBalLpMu = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String accntBalLnLo = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
					String accntBalLcAp = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
					String accntBalLcOn = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
					String accntBalLeBr = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
					String accntBalLcCw = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";

					exceptionAssigneeRepoImpl.uplBulkSingleExptProcessing(prnNo, policyNo, clientNo, exceptionName,
							exceptionStatus, exceptionError, vendorId, payAmt, clntNum, reqnType, pymtSurc, payType,
							maxRecDate, cownNum, agntNum, bankAccKey, bankDesc, ifsc, salutl, lgivname, lsurname,
							bnyclt, cnttype, ctypedes, custIndicator, descr, accntBalLpEo, accntBalLpPs, accntBalLpS,
							accntBalLpMu, accntBalLnLo, accntBalLcAp, accntBalLcOn, accntBalLeBr, accntBalLcCw,
							paramList);

				}

				exceptionAllRepoimpl.upl_BulkSingleExptProcessingPoolCases(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessBulkSingle";
	}

}
