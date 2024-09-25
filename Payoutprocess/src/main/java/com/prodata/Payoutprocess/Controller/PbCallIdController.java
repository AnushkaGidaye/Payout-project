package com.prodata.Payoutprocess.Controller;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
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
public class PbCallIdController implements UploadProcessor {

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
//				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//				}
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;
				String callid = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String recvdDateTime = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
//				XSSFCell cell = row.getCell(1);
//				String dod = (cell != null) ? cell.getRawValue() : null;
//				String dod = row.getCell(1).getRawValue();
//				BigDecimal recvdDateTime = (dod == null || "".equals(dod)) ? null : new BigDecimal(dod);
//				//				double recvdDateTime = row.getCell(1).getNumericCellValue();
//				XSSFCell cell2 = row.getCell(2);
//
//				String cd = (cell2 != null) ? cell.getRawValue() : null;
//				BigDecimal currentDate = (cd == null || "".equals(cd)) ? null : new BigDecimal(cd);

				// Proceed with further processing using recvdDateTime

//				double currentDate = row.getCell(2).getNumericCellValue();
				
//				XSSFCell cell3 = row.getCell(3);
//
//				String ds = (cell3 != null) ? cell.getRawValue() : null;
//				BigDecimal days = (ds == null || "".equals(ds)) ? null : new BigDecimal(ds);

//				double days = row.getCell(3).getNumericCellValue();

				String currentDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String days = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String callType = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String contactedBy = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String subType = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String callCategory = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String policyNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String owner = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String source = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String callDesc = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String custID = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String applicationNo = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String callStatus = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				XSSFCell cell4 = row.getCell(15);
//
//				String ta = (cell4 != null) ? cell.getRawValue() : null;
//				BigDecimal tat = (ta == null || "".equals(ta)) ? null : new BigDecimal(ta);
//				double tat = row.getCell(15).getNumericCellValue();
				String tat = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
//				
//				XSSFCell cell5 = row.getCell(16);
//
//				String ecdt = (cell5 != null) ? cell.getRawValue() : null;
//				BigDecimal expectedClosureDateTime = (ecdt == null || "".equals(ecdt)) ? null : new BigDecimal(ecdt);
//				
//				double expectedClosureDateTime = row.getCell(16).getNumericCellValue();

				String expectedClosureDateTime = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
	           String recvdBy = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				
//	            XSSFCell cell6 = row.getCell(18);
//                String rt = (cell5 != null) ? cell.getRawValue() : null;
//				BigDecimal recvdTime = (rt == null || "".equals(rt)) ? null : new BigDecimal(rt);
//				
	           
//	           double recvdTime = row.getCell(18).getNumericCellValue();
	           	String recvdTime = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String reference = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String prodCode = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String nri = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String agentID = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String advisorName = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String policyStatus = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String prn = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String remarks = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String mailRecdDateTime = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String recvdate = row.getCell(28) == null ? "" : row.getCell(27).getStringCellValue();


				pbService.insertPbcallId(callid, recvdDateTime, currentDate, days, callType, contactedBy, subType,
						callCategory, policyNo, owner, source, callDesc, custID, applicationNo, callStatus, tat,
						expectedClosureDateTime, recvdBy, recvdTime, reference, prodCode, nri, agentID, advisorName,
						policyStatus, prn, remarks, mailRecdDateTime,recvdate, paramList);

			}

			pbService.insertPbcallId(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "CallIdsucess";
	}

}
