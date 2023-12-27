package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChequeAssignToMeUploadController implements UploadProcessor {

	@Autowired
	BoUploadService Bouploadservice;

	@Autowired
	JdbcTemplate jdbctemplate;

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
				String custType = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String recvdDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String recvdTime = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String dateAssign = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String timeAssign = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String assignedBy = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String callCategory = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String masterCallType = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String callType = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String subType = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String owner = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String commitTAT = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String escDate = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String tracker = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String callSourceRef = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String state = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String aging = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String agingHHMM = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String HNI = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String prodCode = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String NRI = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String applicationNo = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String policyNo = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String channelDescription9 = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();

				Bouploadservice.insertAssignToMefile(callID, custType, recvdDate, recvdTime, dateAssign, timeAssign,
						assignedBy, callCategory, masterCallType, callType, subType, owner, commitTAT, escDate, tracker,
						callSourceRef, state, aging, agingHHMM, HNI, prodCode, NRI, applicationNo, policyNo,
						channelDescription9, paramList);

			}

			Bouploadservice.insertAssignToMefile(paramList, s);

			jdbctemplate.update("update a set a.AssignmentResolveFlag='Y',a.Discflag='N',a.current_status='AssignmentResolve' from [payout].[dbo].[cheque_reprocessing_revalidation] a ,[payout].[dbo].[ChequeAssignToMe] b where a.policyno=b.PolicyNo and a.Discflag='Y'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "AssignTosucess";
	}

}
