package com.prodata.Payoutprocess.Companyinitiated;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class IPRU_Name_Mismatch_Confirmation   implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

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
				DateFormat Formatter = new SimpleDateFormat("dd/MM/yyyy");

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				 
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String applicationno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
//				String pd = row.getCell(2) == null ? "" : row.getCell(2).getRawValue();
// 				String payoutdate = "".equals(pd) || pd==null? null :  new String(pd);
 
				
				Date date = row.getCell(2).getDateCellValue();
				String payoutdate = date == null ? "" : Formatter.format(date);
						
//				String payoutdate = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String accountno = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String ifsccode = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String custname = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String clientno = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String onersname = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String makersremark = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String samplerremark = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String ipruremark = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";

				uplfilesservice.insertnameMisMarchIpru(contractno, applicationno, payoutdate, accountno, ifsccode,
						custname,clientno,onersname,makersremark,samplerremark,ipruremark, paramList);

			}

			uplfilesservice.insertnameMisMarchIpru(paramList, s);
 
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "NameMissMatch T180 sucess";
	}

}
