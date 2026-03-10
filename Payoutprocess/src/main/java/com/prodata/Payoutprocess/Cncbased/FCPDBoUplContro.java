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
public class FCPDBoUplContro implements UploadProcessor {


	@Autowired
	BoUploadService Bouplservice;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			
//			System.out.println(System.currentTimeMillis());

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
                   //System.out.println(" "+rowIndx);
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				String contractnumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();

//				String contractnumber = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				if("".equals(contractnumber))
					break;
				String code = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				Double effecdate = row.getCell(3).getNumericCellValue();
				Double tranno = row.getCell(4).getNumericCellValue();
				String statcode = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
               
				Bouplservice.insertFCPDBo(contractnumber, code, effecdate, tranno, statcode, paramList);
			}

			Bouplservice.insertFCPDBo(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		
//		System.out.println(System.currentTimeMillis());
		
		return "Fcpdsucess";
	}

}
