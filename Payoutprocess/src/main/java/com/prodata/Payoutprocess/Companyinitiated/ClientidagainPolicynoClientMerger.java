package com.prodata.Payoutprocess.Companyinitiated;

import java.text.SimpleDateFormat;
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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ClientidagainPolicynoClientMerger implements UploadProcessor   {
	
	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				
				String custclient = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String contractno = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				  	  
				clientMergerUploadService.insertCMEpmFileUpload(custclient,contractno, paramList);
				

				
			}

			clientMergerUploadService.insertCMEpmFileUpload(paramList, s);
			
			jdbctemplate.update("WITH CTE AS (\r\n"
					+ "    SELECT custclient, COUNT(*) AS cnt  \r\n"
					+ "    FROM [payout].[dbo].[ClientMergerEpmFile]  \r\n"
					+ "    GROUP BY custclient  \r\n"
					+ ")  \r\n"
					+ "UPDATE C  \r\n"
					+ "SET counts = CTE.cnt  \r\n"
					+ "FROM [payout].[dbo].[ClientMergerEpmFile] C  \r\n"
					+ "JOIN CTE ON C.custclient = CTE.custclient;"); 
			
			jdbctemplate.update("UPDATE a  \r\n"
					+ "SET a.epmcount = b.counts  \r\n"
					+ "FROM [ClientMergerConso] a  \r\n"
					+ "JOIN [ClientMergerEpmFile] b  \r\n"
					+ "ON a.clntNum = b.custclient  \r\n"
					+ "WHERE a.chqEleTot IS NULL  \r\n"
					+ "AND a.pymtSurc != 'IA'"); 
			
			jdbctemplate.update("update [ClientMergerConso] set remark  = \r\n"
					+ "	case \r\n"
					+ "	when epmcount = '1' OR epmcount IS NULL then 'NOT REQUIRE'  \r\n"
					+ "	else 'CLIENT MERGER'\r\n"
					+ "	end"); 
			
	 
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName] set Flag='N' where [FileNames]='client id again Policy no'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "epmclientmergersuccess";
	}

}
