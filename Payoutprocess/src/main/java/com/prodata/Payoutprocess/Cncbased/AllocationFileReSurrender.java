package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class AllocationFileReSurrender implements UploadProcessor {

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

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;

				String contractNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String callId = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String callType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String subType = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String status = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String vendor = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String mandateNumber = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String prnNumber = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String spaarcStatus = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String spaarcRemarks = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String leerror = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String receivedDate = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String processedDate = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String processedId = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String allocationDate = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String modifiedBy = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String cntrlMStatus = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String cntrlMPrnNo = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String cntrlMMandateNo = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();

				surrenderUploadService.insertcordysreportprnRE(contractNo, callId, callType, subType, status, vendor,
						mandateNumber, prnNumber, spaarcStatus, spaarcRemarks, leerror, receivedDate, processedDate,
						processedId, allocationDate, modifiedBy, cntrlMStatus, cntrlMPrnNo, cntrlMMandateNo, paramList);
			}

			surrenderUploadService.insertcordysreportprnRE(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Case Status Details'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "cordysreportsucessprn";
	}

}
