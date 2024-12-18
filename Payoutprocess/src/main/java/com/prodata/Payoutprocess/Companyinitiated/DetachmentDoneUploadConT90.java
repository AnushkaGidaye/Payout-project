package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class DetachmentDoneUploadConT90 implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
							 

				String policy = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
//				String type=row.getCell(1).getRawValue();
				String type = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String payoutDate = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String callId = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";

				uplfilesservice.insertDeatchmentT90(policy, type, payoutDate, callId, paramList);;
						

			}

			uplfilesservice.insertDeatchmentT90(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='T90 Detachment Done'");


		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "successDetachT90";
	}

}
