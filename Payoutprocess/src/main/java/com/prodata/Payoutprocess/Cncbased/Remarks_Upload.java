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
public class Remarks_Upload implements UploadProcessor {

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


			    if (row == null) {
			        continue;
			    }
				
				String callId = row.getCell(0) == null ? "" : formatter.formatCellValue(row.getCell(0));
				String finalremark = row.getCell(1) == null ? "" : formatter.formatCellValue(row.getCell(1));
				String assignmentremark = row.getCell(2) == null ? "" : formatter.formatCellValue(row.getCell(2));

				nbrUploadService.insertRemarkupload(callId,finalremark,assignmentremark, paramList);
			}

			nbrUploadService.insertRemarkupload(paramList, s);

			jdbctemplate.update("update [payout].[dbo].[Nbr_FileName] set flag='N' where [FileName]='Remarks_Upload'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "remarksuploadsuccess";
	}
}