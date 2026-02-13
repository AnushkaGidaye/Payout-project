package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class AssigneeIDSurrender2 implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String receiptNumber = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String CustFullName = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String PayType = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
//				String ReceiptDate = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				DataFormatter formatter = new DataFormatter();

				String ReceiptDate = row.getCell(4) != null
				        ? formatter.formatCellValue(row.getCell(4))
				        : "";

				Double OrigAmount = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;
				String ChequeNumber = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
//				String ChequeDate = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				
				String ChequeDate = row.getCell(7) != null
				        ? formatter.formatCellValue(row.getCell(7))
				        : "";
				String ChequeType = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String BankCode = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String MoneyRealizationDate = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String ReverseRept = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";

				surrenderUploadService.insert_payoutCollectLevel(contractno, receiptNumber, CustFullName, PayType,
						ReceiptDate, OrigAmount, ChequeNumber, ChequeDate, ChequeType, BankCode, MoneyRealizationDate,
						ReverseRept, paramList);

			}

			surrenderUploadService.insert_payoutCollectLevel(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Payout_Collection_Prompt New'");

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "payoutcollectionsucess";
	}

}
