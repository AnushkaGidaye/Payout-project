package com.prodata.Payoutprocess.Controller;

import java.math.BigDecimal;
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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class FinopsStopPaymentFile implements UploadProcessor{

	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	FinopsMisService finopsMisService;
	
//	String fileHeaders[] = { "CallID", "CustType", "RecvdDate", "RecvdTime", "RecvdBy", "DateAssign", "TimeAssign",
//			"GroupName", "Assignee" };
//	
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(2);
			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(2);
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
				String recordid = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String instruno = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String accno = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String amount = row.getCell(3).getRawValue();
//				BigInteger amt = "".equals(amount) ||amount==null? null : new BigInteger(amount);

                 BigInteger amt = null;
				if (!"".equals(amount) && amount != null) {
			
				        BigDecimal bd = new BigDecimal(amount);
				        amt = bd.toBigInteger();
				}
//				String amt = row.getCell(1) == null ? "" : row.getCell(2).getRawValue();
//				BigInteger totalSumInsured = "".equals(tsi) ||tsi==null? null : new BigInteger(tsi);
//				String amt = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String paytrefno = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String prnno = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String clarification = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String callid = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();

//				String cid = row.getCell(7).getRawValue();
//		        BigInteger callid = "".equals(cid) ||cid==null? null : new BigInteger(cid);
		      
				
				finopsMisService.insertStopPaymentFinops(recordid, instruno, accno, amt, paytrefno, prnno, clarification, callid, paramList);
			}
			finopsMisService.insertStopPaymentFinops(paramList, s);
			


		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Stopsucess";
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
