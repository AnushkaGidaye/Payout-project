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
public class NbrAssignedbyUpload implements UploadProcessor {

	@Autowired
	NbrUploadService nbrUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);

			// ✅ DataFormatter add kiya
			DataFormatter formatter = new DataFormatter();

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);

				String callId = row.getCell(0) == null ? "" : formatter.formatCellValue(row.getCell(0));
				String custType = row.getCell(1) == null ? "" : formatter.formatCellValue(row.getCell(1));
				String recvdDate = row.getCell(2) == null ? "" : formatter.formatCellValue(row.getCell(2));
				String recvdTime = row.getCell(3) == null ? "" : formatter.formatCellValue(row.getCell(3));
				String recvdBy = row.getCell(4) == null ? "" : formatter.formatCellValue(row.getCell(4));
				String dateAssign = row.getCell(5) == null ? "" : formatter.formatCellValue(row.getCell(5));
				String timeAssign = row.getCell(6) == null ? "" : formatter.formatCellValue(row.getCell(6));
				String groupName = row.getCell(7) == null ? "" : formatter.formatCellValue(row.getCell(7));
				String assignee = row.getCell(8) == null ? "" : formatter.formatCellValue(row.getCell(8));
				String subGroup = row.getCell(9) == null ? "" : formatter.formatCellValue(row.getCell(9));
				String assignedBy = row.getCell(10) == null ? "" : formatter.formatCellValue(row.getCell(10));
				String callCategory = row.getCell(11) == null ? "" : formatter.formatCellValue(row.getCell(11));
				String masterCallType = row.getCell(12) == null ? "" : formatter.formatCellValue(row.getCell(12));
				String callType = row.getCell(13) == null ? "" : formatter.formatCellValue(row.getCell(13));
				String subType = row.getCell(14) == null ? "" : formatter.formatCellValue(row.getCell(14));
				String owner = row.getCell(15) == null ? "" : formatter.formatCellValue(row.getCell(15));
				String commitTAT = row.getCell(16) == null ? "" : formatter.formatCellValue(row.getCell(16));
				String escDate = row.getCell(17) == null ? "" : formatter.formatCellValue(row.getCell(17));
				String tracker = row.getCell(18) == null ? "" : formatter.formatCellValue(row.getCell(18));
				String callSourceRef = row.getCell(19) == null ? "" : formatter.formatCellValue(row.getCell(19));
				String state = row.getCell(20) == null ? "" : formatter.formatCellValue(row.getCell(20));
				String aging = row.getCell(21) == null ? "" : formatter.formatCellValue(row.getCell(21));
				String agingHHMM = row.getCell(22) == null ? "" : formatter.formatCellValue(row.getCell(22));
				String hni = row.getCell(23) == null ? "" : formatter.formatCellValue(row.getCell(23));
				String prodCode = row.getCell(24) == null ? "" : formatter.formatCellValue(row.getCell(24));
				String nri = row.getCell(25) == null ? "" : formatter.formatCellValue(row.getCell(25));
				String applicationNo = row.getCell(26) == null ? "" : formatter.formatCellValue(row.getCell(26));
				String policyNo = row.getCell(27) == null ? "" : formatter.formatCellValue(row.getCell(27));
				String notesByAssignor = row.getCell(28) == null ? "" : formatter.formatCellValue(row.getCell(28));

				nbrUploadService.insertAssignedbyNbr(
						callId, custType, recvdDate, recvdTime, recvdBy, dateAssign, timeAssign,
						groupName, assignee, subGroup, assignedBy, callCategory, masterCallType,
						callType, subType, owner, commitTAT, escDate, tracker, callSourceRef,
						state, aging, agingHHMM, hni, prodCode, nri, applicationNo, policyNo,
						notesByAssignor, paramList);
			}

			nbrUploadService.insertAssignedbyNbr(paramList, s);

			jdbctemplate.update("update [payout].[dbo].[Nbr_FileName] set flag='N' where [FileName]='Assigned By Finops'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "assignedbysuccess";
	}
}