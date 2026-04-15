package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.ChequeUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChequePayoutContractBoUpload implements UploadProcessor {

	@Autowired
	ChequeUploadService chequeUploadService;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows()-1; rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
//				Double assigneId = row.getCell(1).getNumericCellValue();
				String assigneId = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
                String assigneName = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String clientNumber = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String policyStatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				Double suspensAmt = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;
				String custFullName = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String custIndicator = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
//				String dod = row.getCell(8).getRawValue();
//				BigInteger dateOfDeath = "".equals(dod) ||dod==null? null : new BigInteger(dod);
//				Double dateOfDeath = row.getCell(9) != null ? row.getCell(9).getNumericCellValue() : "";
//				Double dateOfDeath = row.getCell(9).getNumericCellValue();
				String dateOfDeath = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";




					
				

				chequeUploadService.insert_payoutContractLevel(contractno, assigneId, assigneName, clientNumber,
						policyStatus, suspensAmt, custFullName, custIndicator, dateOfDeath, paramList);

			}

			chequeUploadService.insert_payoutContractLevel(paramList, s);

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "Payoutsucess";
	}

}
