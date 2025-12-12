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

import com.prodata.Payoutprocess.Service.Cncbasedupl_service;
import com.prodata.Payoutprocess.Service.FileProcessor;

@Service
public class TofLppsCon implements FileProcessor {

	@Autowired
	Cncbasedupl_service cncbaseduplservice;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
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
				String contractnumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();

//				String contractnumber = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
//                String clientnumber = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String clientnumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
//				String sacscode = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String sacscode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String sacstyp = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();

//				String sacstyp = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
//				String sacscurbal = row.getCell(4).getRawValue();
				String sacscurbal = row.getCell(4) == null ? "" : row.getCell(4).getRawValue();

//				Double sacscurbal = row.getCell(4).getNumericCellValue();
//				Double trandate =  row.getCell(5).getNumericCellValue();
				Double trandate = (row.getCell(5) != null) ? row.getCell(5).getNumericCellValue() : null;

//				String trandate = row.getCell(5).getS;
				String productcode = row.getCell(6)== null ? "" : row.getCell(6).getStringCellValue();
				String productname = row.getCell(7)== null ? "" : row.getCell(7).getStringCellValue();
				String jobname = row.getCell(8)== null ? "" : row.getCell(8).getStringCellValue();
				String userprofile = row.getCell(9)== null ? "" : row.getCell(9).getStringCellValue();
//				String currentdata = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String currentdata = row.getCell(10) == null ? "" : row.getCell(10).getRawValue();

//				Double currentdata = row.getCell(10)== null ? "": row.getCell(10).getNumericCellValue();
//                String day = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String day = row.getCell(11) == null ? "" : row.getCell(11).getRawValue();
                String channeldescription  = row.getCell(12)== null ? "" : row.getCell(12).getStringCellValue();
				String srcebus = row.getCell(13)== null ? "" : row.getCell(13).getStringCellValue();

				cncbaseduplservice.lppsTofFileUplaod(contractnumber, clientnumber, sacscode, sacstyp, sacscurbal, trandate, productcode, productname, jobname, userprofile, currentdata, day, channeldescription, srcebus, paramList);
				
			}
			cncbaseduplservice.lppsTofFileUplaod(paramList, s);
			
			jdbcTemplate.update("UPDATE a set a.LPPS_Amount=ABS(b.Sacscurbal)  from [TI Report] a, [payout].[dbo].[tbl_TOFLPPS] b where a.Policyno=b.Contract_Number");
//			cncbaseduplservice.query();
		
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "lppsSucess";
	}

}
