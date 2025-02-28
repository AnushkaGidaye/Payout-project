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
public class AssigneeMWPAController implements ExceptionAssigneeMWPARepo {

	@Autowired
	ExceptionAssigneeRepoImpl exceptionAssigneeRepoImpl;
	
	@Autowired
	ExceptionAllRepoimpl 	exceptionAllRepoimpl;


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

				//System.out.println("inn----------fileupload TotElec " + sheetIndx);

				List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
				for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

					XSSFRow row = sheet.getRow(rowIndx);

					// HSSFRow row1 = sheets.getRow(rowIndx);

					String date = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String customerName = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String prn = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String contractNo = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String grossAmount = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String netAmt = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String tdsAmt = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String clientId = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String reqnType = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String paymentReason = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String natureOfRefund = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String payDate = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String authDate = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String disbursalDate = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String statusDecision = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String remarks = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String bankRejection = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String productCode = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String productName = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String utrnNoSequenceNumber = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String finalRemark = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String descr = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String spoolName = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String mbnkref = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String agntnum = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String spoolNameZ = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String xx = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";

					exceptionAssigneeRepoImpl.fileTotElectronic(date, customerName, prn, contractNo, grossAmount,
							netAmt, tdsAmt, clientId, reqnType, paymentReason, natureOfRefund, payDate, authDate,
							disbursalDate, statusDecision, remarks, bankRejection, productCode, productName,
							utrnNoSequenceNumber, finalRemark, descr, spoolName, mbnkref, agntnum, spoolNameZ, xx,
							paramList);

				}

				exceptionAllRepoimpl.upl_totElectronicFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "TOTElectronicsucess";
	}

}
