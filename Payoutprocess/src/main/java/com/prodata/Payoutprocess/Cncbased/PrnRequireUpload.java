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
public class PrnRequireUpload implements UploadProcessor {

	@Autowired
	BoUploadService Bouplservice;

	String fileHeaders[] = { "Contract Number", "Sacscode", "Sacstype", "Pay Type", "Prn" };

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
				String contractnumber = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String sacscode = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String sacstype = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				Double origamount = row.getCell(6).getNumericCellValue();   
				String paymentdate = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String prn = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
                String paytype = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
                String paymentreason = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String procind = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				
				Bouplservice.insertprnreqiure(contractnumber, sacscode, sacstype, paytype, prn, paymentdate, origamount,
						procind, paymentreason, paramList);
			}

			Bouplservice.insertprnreqiure(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "prnrequire sucess";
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
