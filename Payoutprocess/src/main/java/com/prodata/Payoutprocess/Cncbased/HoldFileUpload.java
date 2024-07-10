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

import com.prodata.Payoutprocess.Service.Cncbased_services;
import com.prodata.Payoutprocess.Service.Cncbasedupl_service;
import com.prodata.Payoutprocess.Service.FileProcessor;

@Service
public class HoldFileUpload implements FileProcessor {

	@Autowired
	Cncbasedupl_service cncbaseduplservice;

	@Autowired
	Cncbased_services cncbasedservice;

	String fileHeaders[] = { "CALL_ID", "Hold Date", "Till Date", "Ageing", "CONTRACT_NO", "SOURCE", "CALLTYPE",
			"SUBTYPE", "RECVDBY" };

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
			//System.out.println(sheet.getPhysicalNumberOfRows()+"sheet.getPhysicalNumberOfRows()");

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
			//	if (row.getCell(0) == null)
				//	break;
				String callid = row.getCell(0).getStringCellValue().equals(null) ? "" : row.getCell(0).getStringCellValue();
				String holddate = row.getCell(1).getStringCellValue().equals(null) ? "" : row.getCell(1).getStringCellValue();
				String tilldate = row.getCell(2).getStringCellValue().equals(null) ? "" : row.getCell(2).getStringCellValue();
				String ageing = row.getCell(3).getStringCellValue().equals(null) ? "" : row.getCell(3).getStringCellValue();
				String contractno = row.getCell(4).getStringCellValue().equals(null) ? "" : row.getCell(4).getStringCellValue();
				String source = row.getCell(5).getStringCellValue().equals(null) ? "" : row.getCell(5).getStringCellValue();
				String calltype = row.getCell(6).getStringCellValue().equals(null) ? "" : row.getCell(6).getStringCellValue();
				String subtype = row.getCell(7).getStringCellValue().equals(null) ? "" : row.getCell(7).getStringCellValue();
				String recvdby = row.getCell(8).getStringCellValue().equals(null) ? "" : row.getCell(8).getStringCellValue();
				String calldesc = row.getCell(9).getStringCellValue().equals(null) ? "" : row.getCell(9).getStringCellValue();
				String ownership = row.getCell(10).getStringCellValue().equals(null) ? "" : row.getCell(10).getStringCellValue();
				String department = row.getCell(11).getStringCellValue().equals(null) ? "" : row.getCell(11).getStringCellValue();

				
				cncbaseduplservice.insertholdfile(callid, holddate, tilldate, ageing, contractno, source, calltype,
						subtype, recvdby, calldesc, ownership, department, paramList);
			}
			cncbaseduplservice.insertholdfile(paramList, s);
			cncbasedservice.mapquery();
           //System.out.println("complete");
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		//System.out.println("hold sucess");
		return "hold sucess";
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
