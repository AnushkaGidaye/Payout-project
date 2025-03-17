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

import com.prodata.Payoutprocess.Service.ClientMergerUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class GLregsterQueryUploadClientMerger implements UploadProcessor {


	@Autowired
	ClientMergerUploadService clientMergerUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;



	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);

				if (row.getCell(1) == null)
					break;
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String productcode = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String statcode = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String custindicato = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String deathdate = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String srcebus = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";

				clientMergerUploadService.insertglquery_fileR1(contractno, productcode, statcode, custindicato, deathdate,
						srcebus, paramList);

			}

			clientMergerUploadService.insertglquery_fileR1(paramList, s);

			// -------------------------------------------------------------------------------------------------------------------------------------------

			XSSFSheet sheet1 = workbook.getSheetAt(2);
			List<String> excelColums1 = new ArrayList<String>();
			XSSFRow headerRow1 = sheet1.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow1.getPhysicalNumberOfCells(); colIndx++) {

				excelColums1.add(headerRow1.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList1 = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet1.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet1.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String clntnum = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String rolediscription = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";

				clientMergerUploadService.insertglquery_fileR2(contractno, clntnum, rolediscription, paramList1);

			}

			clientMergerUploadService.insertglquery_fileR2(paramList1, s);

			// -------------------------------------------------------------------------------------------------------------------------------------------

			XSSFSheet sheet2 = workbook.getSheetAt(3);
			List<String> excelColums2 = new ArrayList<String>();
			XSSFRow headerRow2 = sheet2.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow2.getPhysicalNumberOfCells(); colIndx++) {
				excelColums2.add(headerRow2.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList2 = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet2.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet2.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String clientnumber = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String custfullname = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";

				clientMergerUploadService.insertglquery_fileR3(clientnumber, custfullname, paramList2);

			}

			clientMergerUploadService.insertglquery_fileR3(paramList2, s);

			// -------------------------------------------------------------------------------------------------------------------------------------------

			XSSFSheet sheet3 = workbook.getSheetAt(4);
			List<String> excelColums3 = new ArrayList<String>();
			XSSFRow headerRow3 = sheet3.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow3.getPhysicalNumberOfCells(); colIndx++) {
				excelColums3.add(headerRow3.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList3 = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet3.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet3.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String chdrnum = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String role = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String clntnum = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";

				clientMergerUploadService.insertglquery_fileR4(chdrnum, role, clntnum, paramList3);

			}

			clientMergerUploadService.insertglquery_fileR4(paramList3, s);

			// -------------------------------------------------------------------------------------------------------------------------------------------

			XSSFSheet sheet4 = workbook.getSheetAt(5);
			List<String> excelColums4 = new ArrayList<String>();
			XSSFRow headerRow4 = sheet4.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow4.getPhysicalNumberOfCells(); colIndx++) {
				excelColums4.add(headerRow4.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList4 = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet4.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet4.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String clientnumber = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String custfullname = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";

				clientMergerUploadService.insertglquery_fileR5(clientnumber, custfullname, paramList4);

			}
			
			jdbctemplate.update("update a set a.glClientNo = b.clntnum  from [payout].[dbo].[ClientMergerConsoForCPD] a,[payout].[dbo].[glregqueryR2CM] b where a.clntnum=b.clntnum"); 
			
			jdbctemplate.update("update a set a.glAssigneeName = b.custfullname from [payout].[dbo].[ClientMergerConsoForCPD] a,[payout].[dbo].[glregqueryR3CM] b where a.glClientNo=b.clientnumber"); 
			
			
			jdbctemplate.update("update [payout].[dbo].[ClientMergerConsoForCPD]  set BankSelfRemark = 'BANK FUNDED' where glAssigneeName like '%Bank%'"); 

			jdbctemplate.update("update [payout].[dbo].[ClientMergerConsoForCPD]  set BankSelfRemark = 'SELF FUNDED' where glClientNo = '00161187' and clntNum = '00161187'"); 


			clientMergerUploadService.insertglquery_fileR5(paramList4, s);
			jdbctemplate.update("update [payout].[dbo].[ClientMergerFileName]  set Flag='N' where FileNames='GL regster Query'");

			// -------------------------------------------------------------------------------------------------------------------------------------------

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "glquery sucess";
	}

}
