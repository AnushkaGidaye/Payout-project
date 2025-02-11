package com.prodata.Payoutprocess.Disbursal;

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

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GAFinalRemarkCont implements UploadProcessor {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	
	@Autowired
	GroupAsiaService groupAsiaService;
	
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

				String prn = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String status = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String reason = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
                String confirmationReceived = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();

				
				groupAsiaService.insertPrn(prn, status,reason,confirmationReceived, paramList);

			}

			groupAsiaService.insertPrn(paramList, s);
			
			jdbcTemplate.update("update a set a.FinalStatus=b.Status, a.ConfirmationReceived=b.confirmationReceived,a.Reason=b.Reason from tbl_GrpAsiaMasterFile a,tbl_GroupAsiaFinalRemark b  where a.REQNNO=b.Prn");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SucessStatus";
	}

}
