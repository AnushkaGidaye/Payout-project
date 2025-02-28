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
public class IPRUNameConfirmationChequeUpload  implements UploadProcessor{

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
				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String policyNo = row.getCell(1) == null ? "": row.getCell(1).getStringCellValue();
				String applicationNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String prn =  row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String processName =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String payoutValueRs = row.getCell(5) == null ? "": row.getCell(5).getStringCellValue();
				String ownerOrLAAsPerLifeAsia = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String asPerBankProofName = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String rs1Name = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
                String fullNameAsKYC = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String reason = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String finalRemark = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();

				


				Bouploadservice.insertIPRUNameConfirmation(date, policyNo, applicationNo, prn, processName, payoutValueRs, ownerOrLAAsPerLifeAsia, asPerBankProofName, rs1Name, fullNameAsKYC, reason, finalRemark, paramList);
			
			
			}

			Bouploadservice.insertIPRUNameConfirmation(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "IPRUsucess";
	}

}
