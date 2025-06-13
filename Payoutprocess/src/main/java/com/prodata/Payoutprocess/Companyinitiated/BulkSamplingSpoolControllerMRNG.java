package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.AutoSamplingService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class BulkSamplingSpoolControllerMRNG implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AutoSamplingService autoSamplingService;
	

	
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
				
				String prnNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String x1 ;
				if(row.getCell(1).getRawValue().equalsIgnoreCase("#N/A")) x1 = "#N/A";
				else
					x1 = row.getCell(1) == null ? ""  : row.getCell(1).getStringCellValue();
				
				String x2;
				if(row.getCell(2).getRawValue().equalsIgnoreCase("#N/A")) x2 = "#N/A";
				else
					x2 = row.getCell(2) == null ? ""  : row.getCell(2).getStringCellValue();
				
				String x3;
				if(row.getCell(3).getRawValue().equalsIgnoreCase("#N/A")) x3 = "#N/A";
				else
					x3 = row.getCell(3) == null ? ""  : row.getCell(3).getStringCellValue();
				
				String policyNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String samplingStatus = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String autoSamplingRemarks = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String lifeAsiaName = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String bankBeneName = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String beneficiaryName = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String cordysMatchedPercentage = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String lifeAsiaBeneficiaryPercentage = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String lifeAsiaBenePercentage = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String nameMatched = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String dateOfBirth = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String vendorName = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String bankPaymentStatus = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String vendorRemarks = row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
				String ipruManagerRemarks = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String discrepancyRemarks = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String verificationName = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String bankDocumentsVerified = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String levelOfMismatch = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String otherDocuments = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String callId = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String finalDecision = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String paymentAmount = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String productCode = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String paymentReason = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
		


				autoSamplingService.insertMrngSpoolFile(prnNo, x1, x2, x3, policyNo, samplingStatus,
						autoSamplingRemarks, lifeAsiaName, bankBeneName, beneficiaryName, cordysMatchedPercentage,
						lifeAsiaBeneficiaryPercentage, lifeAsiaBenePercentage, nameMatched, dateOfBirth, vendorName,
						bankPaymentStatus, vendorRemarks, ipruManagerRemarks, discrepancyRemarks, verificationName,
						bankDocumentsVerified, levelOfMismatch, otherDocuments, callId, finalDecision, paymentAmount,
						productCode, paymentReason, paramList);
			
			
			}

			autoSamplingService.insertMrngSpoolFile(paramList, s);
			
			

//			jdbctemplate.update(
//					"update a set a.NewPRN=b.NewPRN,a.PrnAuthDate=b.PrnAuthDate,a.ReprocessPendingReason=b.ReprocessPendingReason,\r\n"
//							+ "a.FinalReprocessStatus=b.FinalReprocesStatus from  [payout].[dbo].[ReversalReprocess] a,[payout].[dbo].[ReprocessUploadFile] b where a.PRNNo=b.OldPRNNo");

	
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "MorningSucess";
	}

}
