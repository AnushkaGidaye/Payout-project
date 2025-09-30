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

import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.Tofupl_service;

@Service
public class SourceBoFileupl implements FileProcessor {

	@Autowired
	Tofupl_service tofuplservices;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String assignedid = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String assignedname = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String clientnumber = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String policystatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				Double suspenseamt = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;
				String custfullname = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String custindicator = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				Double dateofdeath = row.getCell(8) != null ? row.getCell(8).getNumericCellValue() : 0;
				String productCode = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String statCode = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				
				tofuplservices.insertbofile(contractno, assignedid, assignedname, clientnumber, policystatus,
						suspenseamt, custfullname, custindicator, dateofdeath,productCode ,statCode,paramList);
			}
			tofuplservices.insertbofile(paramList, s);
			jdbctemplate.update(
					"update a set a.ClientId = b.clientno , a.Policy_Status=b.policystatus  from  [payout].[dbo].[TI Report] a, [payout].[dbo].[BoTof] b  where a.Policyno=b.contractno");
			
			jdbctemplate.update("update [payout].[dbo].[TI Report] set Dateflag ='Y'");
			//-----------------------------file upload summary-----------------------------------------

			jdbctemplate.update(
					"update a set Mapp_Flag ='Mapped' from BoTof a, [TI Report] b where a.contractno=b.Policyno");
			
			
			Integer totalcount = jdbctemplate.queryForObject(
					"select count(*) from BoTof where upl_date = convert(varchar, getdate(), 23)",Integer.class);

			Integer matchcount = jdbctemplate.queryForObject(
					"select count(*) from BoTof where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag ='Mapped'",Integer.class);

			Integer umatchcount = jdbctemplate.queryForObject(
					"select count(*) from BoTof where upl_date = convert(varchar, getdate(), 23) and Mapp_Flag is NULL",Integer.class);

			jdbctemplate.update(
					"update Tof_FileUpload_Summary set Total_Count=?, Matched_Count=? , Unmatched_Count=? where File_Name='Source Bo Output'",totalcount,matchcount,umatchcount);

			jdbctemplate.update("update TOF_FileName set flag='N' where FileName = 'Source Bo Output'");



		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "tofbo sucess";
	}

}
