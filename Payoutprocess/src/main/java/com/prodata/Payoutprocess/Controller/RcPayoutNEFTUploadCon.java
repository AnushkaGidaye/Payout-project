package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.Date;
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

import com.prodata.Payoutprocess.Service.RCElecRejService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class RcPayoutNEFTUploadCon implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	RCElecRejService elecRejService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//				}
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;

				String payty = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String payTyp = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String polno ;
				if(row.getCell(2).getRawValue().equalsIgnoreCase("#N/A")) polno = "#N/A";
				else
					polno = row.getCell(2) == null ? ""  : row.getCell(2).getStringCellValue();
//				String polno = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String emailAdd = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
//				String sentDate = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				Date sentDate = row.getCell(4).getDateCellValue(); 

				Double transactionId = row.getCell(5).getNumericCellValue();
//				String transactionId = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String bounce = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				Double status = row.getCell(7).getNumericCellValue();

//				String status = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String remarks = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();

				elecRejService.insertPayoutNEFT(payty, payTyp, polno, emailAdd, sentDate, transactionId, bounce, status,
						remarks, paramList);

			}

			elecRejService.insertPayoutNEFT(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "PayoutNEFTsucess";
	}

}
