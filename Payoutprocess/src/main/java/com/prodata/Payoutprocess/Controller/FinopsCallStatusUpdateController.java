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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class FinopsCallStatusUpdateController implements UploadProcessor {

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
				String callId = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String standardRemark = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String finalremark = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
                String reason = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
                String dateAssign = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
                String pdOwnership  = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
                
				finopsMisService.insertCallIdUpdateFinops(callId, standardRemark, finalremark, reason,dateAssign,pdOwnership,paramList);;

			}

			finopsMisService.insertCallIdUpdateFinops(paramList, s);
			
			
			
			jdbctemplate.update("update a set a.PRODATA_MIS=b.STANDARDREMARK,a.UNCLAIMSTATUS=b.FinalREMARK from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_finopsCallUpdate] b where a.Callid=b.Callid");

			jdbctemplate.update("update a set a.STANDARDREMARK=b.STANDARDREMARK,a.FinalREMARK=b.FinalREMARK,a.Reason=b.Reason,a.DateAssign=b.DateAssign from [payout].[dbo].[tbl_FinopsMISBaseFile] a,[payout].[dbo].[tbl_finopsCallUpdate] b where a.Callid=b.Callid and a.STANDARDREMARK='Under Processing - Payment creation' and a.FinalREMARK='WIP'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "CallUpdate";
	}

}
