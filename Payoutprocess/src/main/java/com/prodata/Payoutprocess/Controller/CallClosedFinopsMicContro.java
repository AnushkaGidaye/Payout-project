package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CallClosedFinopsMicContro implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FinopsMisService finopsMisService;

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
				String callID = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String callType = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String tracker = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String callStatus = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String closedBy = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String cd = row.getCell(5).getRawValue();
				BigInteger closedDate = "".equals(cd) ||cd==null? null : new BigInteger(cd);
				String receivedBy = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String subType = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				Double committat = row.getCell(8).getNumericCellValue();
				XSSFCell cell = row.getCell(9);
				BigInteger originalTat = null;

				if (cell != null) {
				    String oT = cell.getRawValue();
				    originalTat = ("".equals(oT) || oT == null) ? null : new BigInteger(oT);
				}

				// Now you can safely use originalTat

//				String oT = row.getCell(9).getRawValue();
//				BigInteger originalTat = "".equals(oT) ||oT==null? null : new BigInteger(oT);
			
				String closeReason = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String location1 = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String owner = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String defectReason = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String callCategory = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String custID = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String custType = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String applicationNo = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String policyNo = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String hni = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String status = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String pruCustID = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String agentType = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String clientType = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String docPin = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String callSourceRef = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String closureType = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String areaCode = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String tatDate = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String strField2 = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String closedTime = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String allotedId = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String receivedTime = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String reopenedBy = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String reopenedDateTime = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String reopenedClosedBy = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String reopenedClosedDateTime = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String sentDt = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String recdDt = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();

				finopsMisService.insertCallClose(callID, callType, tracker, callStatus, closedBy, closedDate,
						receivedBy, subType, committat, originalTat, closeReason, location1, owner, defectReason,
						callCategory, custID, custType, applicationNo, policyNo, hni, status, pruCustID, agentType,
						clientType, docPin, callSourceRef, closureType, areaCode, tatDate, strField2, closedTime,
						allotedId, receivedTime, reopenedBy, reopenedDateTime, reopenedClosedBy, reopenedClosedDateTime,
						sentDt, recdDt, paramList);

			}

			finopsMisService.insertCallClose(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "CallClosesucess";
	}

}
