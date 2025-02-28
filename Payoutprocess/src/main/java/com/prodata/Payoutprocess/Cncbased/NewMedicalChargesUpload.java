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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NewMedicalChargesUpload implements UploadProcessor {

	@Autowired
	FreelookUploadService freelookUploadService;
	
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

				String medicalDescrepanciescode = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String MedicalCodeDescription = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String UHC = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String HA = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String HI = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String Gowelnext = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String CML = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String visitHealth = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String dummyCode = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();

				freelookUploadService.insertNewMedicalCharges(medicalDescrepanciescode, MedicalCodeDescription, UHC, HA,
						HI, Gowelnext, CML, visitHealth, dummyCode, paramList);

			}

			freelookUploadService.insertNewMedicalCharges(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='New Medical Charges updatedV2'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "NewMedicalsucess";
	}

}
