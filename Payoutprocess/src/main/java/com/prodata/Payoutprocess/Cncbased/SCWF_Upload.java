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

@Service
public class SCWF_Upload implements UploadProcessor {

	@Autowired
	BoUploadService Bouplservice;

	String fileHeaders[] = { "Chdrnum", "Batctrcde", "Tranno", "Transaction Date", "Ptrneff" };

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
				String chdrnum = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String batctrcde = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				Double tranno = row.getCell(2).getNumericCellValue();
				Double transactiondate = row.getCell(3).getNumericCellValue();
				Double ptrneff = row.getCell(4).getNumericCellValue();
				
				Bouplservice.insertscwf(chdrnum, batctrcde, tranno, transactiondate, ptrneff, paramList);
			}

			Bouplservice.insertscwf(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "scwf sucess";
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
