package com.prodata.Payoutprocess.Cncbased;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.Cncbased_services;
import com.prodata.Payoutprocess.Service.Cncbasedupl_service;
import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.impl.ExceptionAllRepoimpl;
import com.prodata.Payoutprocess.repo.impl.ExceptionAssigneeRepoImpl;

@Service
public class ChequeTOTUpl implements FileProcessor {

	@Autowired
	Cncbasedupl_service cncbaseduplservice;

	@Autowired
	Cncbased_services cncbasedservice;

	@Autowired
	ExceptionAssigneeRepoImpl exceptionAssigneeRepoImpl;

	@Autowired
	ExceptionAllRepoimpl exceptionAllRepoimpl;

//	String fileHeaders[] = { "Date", "Customer Name", "PRN No.", "Contract No.","Product code", "Payment Amount", "Net Amt.", "TDS AMT",
//			"Client No", "Payment Type" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

//			if(file.getName().endsWith("xls")) {
//				
//			} else {
//				
//			}
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			// HSSFWorkbook workbooks = new HSSFWorkbook(new FileInputStream(file));

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
				XSSFSheet sheet = workbook.getSheetAt(0);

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

					String date = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String customerName = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String prnNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String contractNo = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String productCode = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String paymentAmount = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String netAmt = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String tdsAmount = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String clientNo = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String paymentType = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String paymentReason = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
//					String natureOfRefund = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
					String natureOfRefund = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String paydate = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String authDate = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String lanNo = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String agentID = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String printingDate = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String chequeNo = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String wastageChequeNo = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String dispatchDate = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String branchName = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String branchcode = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String finalDecision = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String finalDestination = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String Courier = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String ref = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String pickupDate = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String airwayBillNumber = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String status = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String standardRemarks = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String instructions = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";

					exceptionAssigneeRepoImpl.fileTotCheque(date, customerName, prnNo, contractNo, productCode,
							paymentAmount, netAmt, tdsAmount, clientNo, paymentType, paymentReason, natureOfRefund,
							paydate, authDate, lanNo, agentID, printingDate, chequeNo, wastageChequeNo, dispatchDate,
							branchName, branchcode, finalDecision, finalDestination, Courier, ref, pickupDate,
							airwayBillNumber, status, standardRemarks, instructions, paramList);

				}

				exceptionAllRepoimpl.upl_totChequeFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "cheque tot sucess";
	}

//	public boolean validateHeader(List<String> allHeader) {
//		for (String header : fileHeaders) {
//			if (!allHeader.contains(header)) {
//				return false;
//			}
//		}
//		return true;
//	}

}
