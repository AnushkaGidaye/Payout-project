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

import com.prodata.Payoutprocess.Service.ReversalReprocessService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ReprocessUploadConsoFileController implements UploadProcessor{
	
	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ReversalReprocessService reversalReprocessService;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
//			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(0);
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
				String oldPrnNO = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String policyNo = row.getCell(1) == null ? "": row.getCell(1).getStringCellValue();
				String NewPRN = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String pRNAuthDate =  row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String reprocessPendingReason =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String finalReprocessStatus = row.getCell(5) == null ? "": row.getCell(5).getStringCellValue();
			


				reversalReprocessService.insertReprocessReversalUploadFile(oldPrnNO, policyNo, NewPRN, pRNAuthDate, reprocessPendingReason, finalReprocessStatus, paramList);
			
			
			}

			reversalReprocessService.insertReprocessReversalUploadFile(paramList, s);
			
			

			jdbctemplate.update(
					"update a set a.NewPRN=b.NewPRN,a.PrnAuthDate=b.PrnAuthDate,a.ReprocessPendingReason=b.ReprocessPendingReason,\r\n"
							+ "a.FinalReprocessStatus=b.FinalReprocesStatus from  [payout].[dbo].[ReversalReprocess] a,[payout].[dbo].[ReprocessUploadFile] b where a.PRNNo=b.OldPRNNo");

	
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ReversalSucess";
	}

}
