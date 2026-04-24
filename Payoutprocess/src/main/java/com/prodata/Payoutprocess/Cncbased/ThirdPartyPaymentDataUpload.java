package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.Date;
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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ThirdPartyPaymentDataUpload implements UploadProcessor {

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
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
				
				if (headerRow != null) {
				    Cell cell = headerRow.getCell(colIndx);

				    if (cell != null) {
				        excelColums.add(cell.toString().trim());
				    } else {
				        excelColums.add(""); // ya skip bhi kar sakti ho
				    }
				}
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String an = row.getCell(0) == null ? "" : row.getCell(0).getRawValue();
				String applicationNumber = "".equals(an) ||an==null? null : new String(an);
 			 	String contractNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String thirdPartyName = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String genders = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String birthdate = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String nation = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String addressLine1 = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String addressLine2 = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String addressLine3 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String pc = row.getCell(9) == null ? "" : row.getCell(9).getRawValue();
				String pinCode = "".equals(pc) ||pc==null? null : new String(pc);
 				String cityName = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String state = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String resCountry = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String pep = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String receiptNumber = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String panCard = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String ckycNumber = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
 				String dt= row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
				String dateTime = "".equals(dt) ||dt==null? null : new String(dt);
 			
				freelookUploadService.insertthirdpartypayment(applicationNumber, contractNumber, thirdPartyName,
						genders, birthdate, nation, addressLine1, addressLine2, addressLine3, pinCode, cityName, state,
						resCountry, pep, receiptNumber, panCard, ckycNumber, dateTime, paramList);

			}

			freelookUploadService.insertthirdpartypayment(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='Third Party Payment Data'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "thirdpartysucess";
	}

}
