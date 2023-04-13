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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class PayinPayout_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	String fileHeaders[] = { "Contract", "Mandate Ref No.", "Reqntype", "Effective Date", "Bank Acc" };

	String fileHeaders1[] = { "Chdrnum", "Bankacckey", "Bankkey", "Effdate", "Mandstat" };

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

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String mandateref = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String reqntype = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String effdate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String bankacc = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String bankaccno = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String mandatestatus = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				
				//bankaccno.replace(".", "").replace(" ", "");

				uplfilesservice.insertpayinpayout_fileR1(contractno, mandateref, reqntype, effdate, bankacc, bankaccno,
						mandatestatus, paramList);

			}

			uplfilesservice.insertpayinpayout_fileR1(paramList, s);
			companyinitiatedservice.exepayoutfile();

//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------			

			XSSFSheet sheet1 = workbook.getSheetAt(2);
			List<String> excelColums1 = new ArrayList<String>();
			XSSFRow headerRow1 = sheet1.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow1.getPhysicalNumberOfCells(); colIndx++) {
				excelColums1.add(headerRow1.getCell(colIndx).getStringCellValue());
			}

			if (!validateHeader1(excelColums1)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList1 = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet1.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet1.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String chdrnum = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String bankacckey = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String bankkey = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String effdate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String mandatestatus = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String mandateref = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String facthous = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String ifsc = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";

				uplfilesservice.insertpayinpayout_fileR2(chdrnum, bankacckey, bankkey, effdate, mandatestatus,
						mandateref, facthous, ifsc, paramList1);

			}

			uplfilesservice.insertpayinpayout_fileR2(paramList1, s);
			companyinitiatedservice.exepayinfile();
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Payin Payout File'");

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "payoutpayin sucess";
	}

	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

	public boolean validateHeader1(List<String> allHeader) {
		for (String header : fileHeaders1) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
