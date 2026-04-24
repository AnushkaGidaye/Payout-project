package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SRUBo_Upload implements UploadProcessor {

	@Autowired
	SruUploadService assignmentbasedservice;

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
				String applicationno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String assignename = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String clientnumber = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String policystatus = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				double suspenseamt = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;
				String custfullname = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String custindicator = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String dateofdeath = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";

				assignmentbasedservice.insertbo_sap(contractno, applicationno, assignename, clientnumber, policystatus,
						suspenseamt, custfullname, custindicator, dateofdeath, paramList);

			}

			assignmentbasedservice.insertbo_sap(paramList, s);

			jdbctemplate.update(
					"update a set a.clientid=b.clientnumber,a.clientname=b.custfullname,a.policystatus=b.policystatus,a.suspenseamount=b.suspenseamount,a.assigneid=b.assigneid FROM [payout].[dbo].[sru_masterfile] a,[payout].[dbo].[payout contract level_sru] b where a.policyno=b.contractno and a.flag='Y'");

			jdbctemplate.update("update [payout].[dbo].[sru_FileName] set flag='N' where fileName='Bo Report'");
		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "payoutcollection sucess";
	}

}
