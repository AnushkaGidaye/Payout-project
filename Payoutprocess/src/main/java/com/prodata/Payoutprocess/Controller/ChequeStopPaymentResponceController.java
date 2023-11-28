package com.prodata.Payoutprocess.Controller;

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
public class ChequeStopPaymentResponceController implements UploadProcessor  {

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
				String payTo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String instrumentAmount = row.getCell(1) == null ? "": row.getCell(1).getStringCellValue();
				String instrumentNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String paymentInstructionDate =  row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String authorizer1 =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String status = row.getCell(5) == null ? "": row.getCell(5).getStringCellValue();
				String customerRefNo = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String customerAccountNo = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String paymentProductCode = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
                String paymentRefNo = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String sPLMakerCode = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String sPLMakerDate = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String sPLCheckerCode = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String sPLCheckerDate =  row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String reactMakerCode =  row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String reactMakerDate = row.getCell(15) == null ? "": row.getCell(15).getStringCellValue();
				String reactCheckerCode = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String ReactCheckerDate = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();

				


				Bouploadservice.insertChequeStopPaymentResponce(payTo, instrumentAmount, instrumentNo, paymentInstructionDate, authorizer1, status, customerRefNo, customerAccountNo, paymentProductCode, paymentRefNo, sPLMakerCode, sPLMakerDate, sPLCheckerCode, sPLCheckerDate, reactMakerCode, reactMakerDate, reactCheckerCode, ReactCheckerDate, paramList);
			
			
			}

			Bouploadservice.insertChequeStopPaymentResponce(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "StopSucess";
	}

}
