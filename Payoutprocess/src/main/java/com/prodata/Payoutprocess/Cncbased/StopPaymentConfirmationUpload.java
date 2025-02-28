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
public class StopPaymentConfirmationUpload implements UploadProcessor{

	@Autowired
	BoUploadService Bouploadservice;
	
	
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
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String date = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String caseNumber = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String prnNo = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String chqAmt =  row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String chqDate =  row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String chequeNumber = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String customerName = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String policyNo = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String typed = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String callId = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
                String clarifications = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String name = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String remarks =  row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String remarksII =  row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String formula = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				

				
				
				
				Bouploadservice.insertStopPaymentConfirmation(date, caseNumber, prnNo, chqAmt, chqDate, chequeNumber, customerName, policyNo, typed, callId, clarifications, name, remarks, remarksII, formula, paramList);
			
			
			}

			Bouploadservice.insertStopPaymentConfirmation(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "StopPaymentsucess";
	}

}
