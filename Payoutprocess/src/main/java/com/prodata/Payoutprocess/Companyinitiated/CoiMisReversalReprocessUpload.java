package com.prodata.Payoutprocess.Companyinitiated;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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

import com.prodata.Payoutprocess.Service.COIMISUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CoiMisReversalReprocessUpload  implements UploadProcessor  {
	
	@Autowired
	COIMISUploadService coiMisUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		 
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
 		
				String reqnNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String caseDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				
			
				Date d1 = row.getCell(2).getDateCellValue(); 
		  	 	String spoolDate = (d1 == null) ? "" : formatter.format(d1);
		  	 	
		  	 //	String spoolDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				
				String spoolName = row.getCell(3) == null ? "" : row.getCell(3).getRawValue();
				String reversalRecDate = row.getCell(4) == null ? "" : row.getCell(4).getRawValue();
				String reversalDownloadTime = row.getCell(5) == null ? "" : row.getCell(5).getRawValue();
				String authDate = row.getCell(6) == null ? "" : row.getCell(6).getRawValue();
				String chdrNum = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ttmPrcNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String policyStatus = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String productCode = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String clntNum = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String payAmt = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String pymtSurc = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String reqnType = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String customerName = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String bankAccKey = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String ifscCode = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String cntType = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String ctypeDes = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String disbursalFinalStatus = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String exceptionRemark = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String samplingRemark = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String assigneeName = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String deathCase = row.getCell(24) == null ? "" : row.getCell(24).getRawValue();
				String mwpa = row.getCell(25) == null ? "" : row.getCell(25).getRawValue();
				String remark = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String epmCallLog = row.getCell(27) == null ? "" : row.getCell(27).getRawValue();
				String epmCallDis = row.getCell(28) == null ? "" : row.getCell(28).getRawValue();
				String paymentType = row.getCell(29) == null ? "" : row.getCell(29).getRawValue();
				String callId = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String reason = row.getCell(31) == null ? "" : row.getCell(31).getRawValue();
				String approvalByIpru = row.getCell(32) == null ? "" : row.getCell(32).getRawValue();
				String newAcNumber = row.getCell(33) == null ? "" : row.getCell(33).getRawValue();
				String newIfscCode = row.getCell(34) == null ? "" : row.getCell(34).getRawValue();
				String nmCode = row.getCell(35) == null ? "" : row.getCell(35).getRawValue();
				String mode = row.getCell(36) == null ? "" : row.getCell(36).getRawValue();
				String oneRsName = row.getCell(37) == null ? "" : row.getCell(37).getRawValue();
				String finalRemark = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String holdFile = row.getCell(39) == null ? "" : row.getCell(39).getRawValue();
				String ipru = row.getCell(40) == null ? "" : row.getCell(40).getRawValue();
				String samplingDiscrepancy = row.getCell(41) == null ? "" : row.getCell(41).getRawValue();
				String delayRemark = row.getCell(42) == null ? "" : row.getCell(42).getRawValue();
				String paymentCreationDate = row.getCell(43) == null ? "" : row.getCell(43).getRawValue();
				String reprocessPrn = row.getCell(44) == null ? "" : row.getCell(44).getRawValue();
				String chequeReprocessing = row.getCell(45) == null ? "" : row.getCell(45).getRawValue();
				String chequeReprocessingPrn = row.getCell(46) == null ? "" : row.getCell(46).getRawValue();
				String baseNonBase = row.getCell(47) == null ? "" : row.getCell(47).getRawValue();
				String delayReason = row.getCell(48) == null ? "" : row.getCell(48).getRawValue();





				coiMisUploadService.insertCoiMisReversalReprocess(
					    reqnNo, caseDate, spoolDate, spoolName, reversalRecDate, reversalDownloadTime, authDate, chdrNum, 
					    ttmPrcNo, policyStatus, productCode, clntNum, payAmt, pymtSurc, reqnType, customerName, 
					    bankAccKey, ifscCode, cntType, ctypeDes, disbursalFinalStatus, exceptionRemark, samplingRemark, 
					    assigneeName, deathCase, mwpa, remark, epmCallLog, epmCallDis, paymentType, callId, reason, 
					    approvalByIpru, newAcNumber, newIfscCode, nmCode, mode, oneRsName, finalRemark, holdFile, ipru, 
					    samplingDiscrepancy, delayRemark, paymentCreationDate, reprocessPrn, chequeReprocessing, 
					    chequeReprocessingPrn, baseNonBase, delayReason, paramList
					);


				
			}

			coiMisUploadService.insertCoiMisReversalReprocess(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[CoiMiSFileName] set Flag='N' where [FileNames]='Reversal Reprocess'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "reversalSuccess";
	}

}
