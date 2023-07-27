package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
//cheque
@Service
public class Unclaim_BoUpload implements UploadProcessor {

	@Autowired
	BoUploadService Bouplservice;

	String fileHeaders[] = { "Contract Number", "Transaction Number", "Product Code", "Policy Status",
			"Customer Indicator" };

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

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String contractnumber = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				Double transactionnumber = row.getCell(1).getNumericCellValue();
				String productcode = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String policystatus = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String customerindicator = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				Double origamtrevised = row.getCell(5).getNumericCellValue();
				String sacstyp = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String sacscode = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				Double currentvalue = row.getCell(8).getNumericCellValue();
				String nriindicator = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String category = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				Double effectivedated = row.getCell(11).getNumericCellValue();

				Bouplservice.insertunclaimboscreencapture(contractnumber, transactionnumber, productcode, policystatus,
						customerindicator, origamtrevised, sacstyp, sacscode, currentvalue, nriindicator, category,
						effectivedated, paramList);
			}

			Bouplservice.insertunclaimboscreencapture(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "unclaimboscreen sucess";
	}

	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
