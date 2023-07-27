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
public class UnclaimReversalChequeUpload implements UploadProcessor{

	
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
				String status = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String runDate = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String startTime = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String endTime =  row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String t =  row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String messageData = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String policyNo = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String tranNo = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
			


				Bouploadservice.insertunclaimReversal(status, runDate, startTime, endTime, t, messageData, policyNo, tranNo, paramList);
			
			
			}

			Bouploadservice.insertunclaimReversal(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "unclaimReversalsucess";
	}

}
