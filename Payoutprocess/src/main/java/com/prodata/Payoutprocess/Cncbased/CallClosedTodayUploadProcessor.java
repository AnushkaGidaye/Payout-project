package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CallClosedTodayUploadProcessor implements UploadProcessor {

	@Autowired
	NbrUploadService nbrUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);

			DataFormatter formatter = new DataFormatter();

			List<MapSqlParameterSource> paramList = new ArrayList<>();

			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);

				String callId = row.getCell(0) == null ? "" : formatter.formatCellValue(row.getCell(0));
				String callType = row.getCell(1) == null ? "" : formatter.formatCellValue(row.getCell(1));
				String tracker = row.getCell(2) == null ? "" : formatter.formatCellValue(row.getCell(2));
				String callStatus = row.getCell(3) == null ? "" : formatter.formatCellValue(row.getCell(3));
				String closedBy = row.getCell(4) == null ? "" : formatter.formatCellValue(row.getCell(4));
				String closedDate = row.getCell(5) == null ? "" : formatter.formatCellValue(row.getCell(5));
				String recvdBy = row.getCell(6) == null ? "" : formatter.formatCellValue(row.getCell(6));
				String subType = row.getCell(7) == null ? "" : formatter.formatCellValue(row.getCell(7));
				String commitTAT = row.getCell(8) == null ? "" : formatter.formatCellValue(row.getCell(8));
				String originalTat = row.getCell(9) == null ? "" : formatter.formatCellValue(row.getCell(9));
				String closeReason = row.getCell(10) == null ? "" : formatter.formatCellValue(row.getCell(10));
				String location1 = row.getCell(11) == null ? "" : formatter.formatCellValue(row.getCell(11));
				String owner = row.getCell(12) == null ? "" : formatter.formatCellValue(row.getCell(12));
				String defectReason = row.getCell(13) == null ? "" : formatter.formatCellValue(row.getCell(13));
				String callCategory = row.getCell(14) == null ? "" : formatter.formatCellValue(row.getCell(14));
				String custId = row.getCell(15) == null ? "" : formatter.formatCellValue(row.getCell(15));
				String custType = row.getCell(16) == null ? "" : formatter.formatCellValue(row.getCell(16));
				String applicationNo = row.getCell(17) == null ? "" : formatter.formatCellValue(row.getCell(17));
				String policyNo = row.getCell(18) == null ? "" : formatter.formatCellValue(row.getCell(18));
				String hni = row.getCell(19) == null ? "" : formatter.formatCellValue(row.getCell(19));
				String status = row.getCell(20) == null ? "" : formatter.formatCellValue(row.getCell(20));
				String pruCustID = row.getCell(21) == null ? "" : formatter.formatCellValue(row.getCell(21));
				String agentType = row.getCell(22) == null ? "" : formatter.formatCellValue(row.getCell(22));
				String clientType = row.getCell(23) == null ? "" : formatter.formatCellValue(row.getCell(23));
				String docPin = row.getCell(24) == null ? "" : formatter.formatCellValue(row.getCell(24));
				String callSourceRef = row.getCell(25) == null ? "" : formatter.formatCellValue(row.getCell(25));
				String closureType = row.getCell(26) == null ? "" : formatter.formatCellValue(row.getCell(26));
				String areaCode = row.getCell(27) == null ? "" : formatter.formatCellValue(row.getCell(27));
				String tatDate = row.getCell(28) == null ? "" : formatter.formatCellValue(row.getCell(28));
				String strField2 = row.getCell(29) == null ? "" : formatter.formatCellValue(row.getCell(29));
				String closedTime = row.getCell(30) == null ? "" : formatter.formatCellValue(row.getCell(30));
				String allotedId = row.getCell(31) == null ? "" : formatter.formatCellValue(row.getCell(31));
				String recvdTime = row.getCell(32) == null ? "" : formatter.formatCellValue(row.getCell(32));
				String reopenedBy = row.getCell(33) == null ? "" : formatter.formatCellValue(row.getCell(33));
				String reopenedDateTime = row.getCell(34) == null ? "" : formatter.formatCellValue(row.getCell(34));
				String reopenedClosedBy = row.getCell(35) == null ? "" : formatter.formatCellValue(row.getCell(35));
				String reopenedClosedDateTime = row.getCell(36) == null ? "" : formatter.formatCellValue(row.getCell(36));
				String sentDt = row.getCell(37) == null ? "" : formatter.formatCellValue(row.getCell(37));
				String recdDt = row.getCell(38) == null ? "" : formatter.formatCellValue(row.getCell(38));

				nbrUploadService.insertCallClosedNbr(
						callId, callType, tracker, callStatus, closedBy, closedDate,
						recvdBy, subType, commitTAT, originalTat, closeReason,
						location1, owner, defectReason, callCategory, custId,
						custType, applicationNo, policyNo, hni, status, pruCustID,
						agentType, clientType, docPin, callSourceRef, closureType,
						areaCode, tatDate, strField2, closedTime, allotedId,
						recvdTime, reopenedBy, reopenedDateTime,
						reopenedClosedBy, reopenedClosedDateTime,
						sentDt, recdDt, paramList);
			}

			nbrUploadService.insertCallClosedNbr(paramList, s);
			
	  jdbctemplate.update("update [payout].[dbo].[Nbr_FileName] set flag='N' where FileName='Call Closed Today'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "callclosedsuccess";
	}
}