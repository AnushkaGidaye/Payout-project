package com.prodata.Payoutprocess.Controller;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.PBService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class PBWebReversalController implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	PBService pbService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				
				XSSFCell cell = row.getCell(1);
				String dod = (cell != null) ? cell.getRawValue() : null;
//				String dod = row.getCell(1).getRawValue();
				BigInteger date = (dod == null || "".equals(dod)) ? null : new BigInteger(dod);
				
				
				String month = row.getCell(1) == null ? "" : row.getCell(1).getRawValue();
				
				String benfcName = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				
				String pr = row.getCell(3) == null ? "" : row.getCell(3).getRawValue();
				BigInteger prn = "".equals(pr) ||pr==null? null : new BigInteger(pr);
				
//				Double prn = row.getCell(3).getNumericCellValue();


				//				String prn = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				Double countIf = row.getCell(4).getNumericCellValue();
				//				String countIf = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				
				String policyNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				Double countIf2 = row.getCell(6).getNumericCellValue();

//				String countIf2 = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				XSSFCell cell1 = row.getCell(7);
				String  at= (cell1 != null) ? cell.getRawValue() : null;
				BigDecimal amount = (at == null || "".equals(at)) ? null : new BigDecimal(at);

//				String amount = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				XSSFCell cell2 = row.getCell(8);
				String  nt= (cell2 != null) ? cell2.getRawValue() : null;
				BigDecimal netAmt = (nt == null || "".equals(nt)) ? null : new BigDecimal(nt);

				
//				String netAmt = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				
				XSSFCell cell3 = row.getCell(9);
				String  ta= (cell3 != null) ? cell3.getRawValue() : null;
				BigDecimal tdsAmt = (ta == null || "".equals(ta)) ? null : new BigDecimal(ta);

				
//				String tdsAmt = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				
				String clientNo = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String paymentType = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String postDate = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String reqnType = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String ddPayLoc = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String micr = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String bankAccKey = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				Double countIf3 = row.getCell(17).getNumericCellValue();

//				String countIf3 = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String gateway = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String decisionReason = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String refundProcessedDate = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String status = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String receiptNo = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String chequeType = row.getCell(23) == null ? "" : row.getCell(23).getRawValue();
				
				
				String receiptPassedOn = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String cancelReceiptNo = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String receiptCancellation = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String ibkUploadFile = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String debitDate = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String arn = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String remark = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String applicationNo = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String finalRemark = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String reversalStatus = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String authCode = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String modeOfRefund = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String refundMessage = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String epgTxnId = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String merchantId = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String txnUuid = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String refundReversalDate = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String epgTxnId2 = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String reconStatus = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String knockoffDate = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				
				XSSFCell cell7 = row.getCell(44);
				String ard = (cell7 != null) ? cell7.getRawValue() : null;
//				String dod = row.getCell(1).getRawValue();
				BigInteger arnReceivedDate = (ard == null || "".equals(ard)) ? null : new BigInteger(ard);
				
//				String arnReceivedDate = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String arnUpdateOutputName = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();
				String arnFinalRemark = row.getCell(46) == null ? "" : row.getCell(46).getStringCellValue();

				pbService.insertWebReversal(date, month, benfcName, prn, countIf, policyNo, countIf2, amount, netAmt,
						tdsAmt, clientNo, paymentType, postDate, reqnType, ddPayLoc, micr, bankAccKey, countIf3,
						gateway, decisionReason, refundProcessedDate, status, receiptNo, chequeType, receiptPassedOn,
						cancelReceiptNo, receiptCancellation, ibkUploadFile, debitDate, arn, remark, applicationNo,
						finalRemark, reversalStatus, authCode, modeOfRefund, refundMessage, epgTxnId, merchantId,
						txnUuid, refundReversalDate, epgTxnId2, reconStatus, knockoffDate, arnReceivedDate,
						arnUpdateOutputName, arnFinalRemark, paramList);
				;

			}

			pbService.insertWebReversal(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Websucess";
	}

}
