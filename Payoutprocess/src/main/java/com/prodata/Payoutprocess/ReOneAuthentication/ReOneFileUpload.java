package com.prodata.Payoutprocess.ReOneAuthentication;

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

import com.prodata.Payoutprocess.Service.ReOneAuthenticationService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ReOneFileUpload implements UploadProcessor {

	@Autowired
	ReOneAuthenticationService reOneAuthenticationServices;

	String fileHeaders[] = { "POLICY_NO", "BENEFICIARY_NAME", "BENE_ACCOUNT_NO", "IFSC_CODE", "ADDITIONAL_REF_NO",
			"PAYMENT_REASON" };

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

			if (!validateHeader(excelColums)) {
				return "failed";
			}
			
			

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String policyNo = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String beneName = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String beneAccNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String ifscCode = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String clientNo = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String paymentReason = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";

				reOneAuthenticationServices.insertOneRsFile(policyNo, beneName, beneAccNo, ifscCode, clientNo,
						paymentReason, paramList);

			}

			reOneAuthenticationServices.insertOneRsFile(paramList, s);
			reOneAuthenticationServices.exeQueryForOneRs(s);

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "reonesucess";
	}

	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
