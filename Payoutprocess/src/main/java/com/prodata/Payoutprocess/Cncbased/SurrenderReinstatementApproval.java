package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SurrenderReinstatementApproval implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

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
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;

//				String RecvdDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();

//				Date RecvdDate = null; // Initialize as null initially
//
//				Cell cell1 = row.getCell(0); // Assuming the cell at index 8
//
//				if (cell1 != null) {
//					RecvdDate = (Date) cell1.getDateCellValue();
//				}
				String rcvdate = row.getCell(0) == null ? "" : row.getCell(0).getRawValue();
//				if(rcvdate.contains("")) break;
				String RecvdDate = "".equals(rcvdate) || rcvdate == null ? null : new String(rcvdate);
				String srCallID = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String Callid = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String Policyno = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String callSource = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String Remark = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String SubRemark = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//				String days = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();

				int days = 0; // Default value in case cell is null

				Cell cell = row.getCell(7); // Assuming the cell at index 7

				if (cell != null) {
					days = (int) cell.getNumericCellValue();
				}

				///////////////////////////////

				Date assignedtoCSUdATE = null; // Initialize as null initially

				Cell cell11 = row.getCell(8); // Assuming the cell at index 8

				if (cell11 != null) {
					assignedtoCSUdATE = (Date) cell11.getDateCellValue();
				}
///////////////////////////////////////////////

//				Date assignedtoCSUdATE = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String emailOutDone = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
//				String SentforReinstate = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();

				Date SentforReinstate = null; // Initialize as null initially

				Cell cell111 = row.getCell(8); // Assuming the cell at index 8

				if (cell111 != null) {
					SentforReinstate = (Date) cell111.getDateCellValue();
				}

				String requirementReasons = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();

				surrenderUploadService.SuReistApproval(RecvdDate, srCallID, Callid, Policyno, callSource, Remark,
						SubRemark, days, assignedtoCSUdATE, emailOutDone, SentforReinstate, requirementReasons,
						paramList);

			}

			surrenderUploadService.SuReistApproval(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Surrender Reinstatement - Approval'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "AppReisSuccess";
	}
}
