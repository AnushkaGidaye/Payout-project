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

import com.prodata.Payoutprocess.Service.CoInitedService;
import com.prodata.Payoutprocess.Service.UploadProcessor;


@Service
public class ClientMargerBoController implements UploadProcessor {

	@Autowired
	CoInitedService coInitedService;
	
	@Autowired
	JdbcTemplate  jdbcTemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 1; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;

				String customerClientNumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String contractNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				
				coInitedService.insertClientMargerBo(customerClientNumber, contractNumber, paramList);

			}

			coInitedService.insertClientMargerBo(paramList, s);
			
//			jdbcTemplate.update("update a set  a.policyNo=b.ContractNumber from   [payout].[dbo].[tbl_ClientMargerExport] a ,  [payout].[dbo].[tbl_ClientMargerBo] b where a.CLNTNUM=b.CustomerClientNumber");

			jdbcTemplate.update("WITH clntcount AS (\r\n"
					+ "    SELECT CustomerClientNumber, COUNT(*) AS clientNoCount\r\n"
					+ "    FROM [payout].[dbo].[tbl_ClientMargerBo]\r\n"
					+ "    GROUP BY CustomerClientNumber\r\n"
					+ ")\r\n"
					+ "\r\n"
					+ "UPDATE [payout].[dbo].[tbl_ClientMargerBo]\r\n"
					+ "SET clntcount = (\r\n"
					+ "    SELECT clientNoCount\r\n"
					+ "    FROM clntcount\r\n"
					+ "    WHERE clntcount.CustomerClientNumber = tbl_ClientMargerBo.CustomerClientNumber\r\n"
					+ ")");
			
			jdbcTemplate.update("WITH ContractCounts AS (\r\n"
					+ "    SELECT ContractNumber, COUNT(*) AS policycount\r\n"
					+ "    FROM [payout].[dbo].[tbl_ClientMargerBo]\r\n"
					+ "    GROUP BY ContractNumber\r\n"
					+ ")\r\n"
					+ "UPDATE  [payout].[dbo].[tbl_ClientMargerBo]\r\n"
					+ "SET policycount = cc.policycount\r\n"
					+ "FROM  [payout].[dbo].[tbl_ClientMargerBo] t1\r\n"
					+ "JOIN ContractCounts cc\r\n"
					+ "ON t1.ContractNumber = cc.ContractNumber");
			jdbcTemplate.update("UPDATE  [payout].[dbo].[tbl_ClientMargerBo] SET BoOwnRemark = 'CM' WHERE ContractNumber IN (SELECT DISTINCT ContractNumber FROM  [payout].[dbo].[tbl_ClientMargerExport] WHERE clntcount > 1)");
			
			jdbcTemplate.update("update  [payout].[dbo].[tbl_ClientMargerBo] set BoOwnRemark='OK'  where clntcount='1' and policycount='1'");
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "clientMargerBoSucess";
	}

}
