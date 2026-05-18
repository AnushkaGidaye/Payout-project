package com.prodata.Payoutprocess.Cncbased;

import java.util.*;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NbrPayoutCollectionPromptUpload implements UploadProcessor {

	@Autowired
	NbrUploadService nbrUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);

			DataFormatter formatter = new DataFormatter();

			Map<String, Integer> columnMap = new HashMap<String, Integer>();

			XSSFRow headerRow = sheet.getRow(0);

			for (int i = 0; i < headerRow.getLastCellNum(); i++) {

				String colName = getCellValue(headerRow.getCell(i), formatter);

				if (colName != null && !colName.equals("")) {
					colName = colName.replaceAll("\\s+", "").toLowerCase();
					columnMap.put(colName, i);
				}
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

			for (int rowIndx = 1; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);

				if (row == null)
					continue;

				String contractNumber = getValue(row, columnMap, "Contract Number", formatter);
				String receiptNumber = getValue(row, columnMap, "Receipt Number", formatter);
				String custFullName = getValue(row, columnMap, "Cust_Full_Name", formatter);
				String payType = getValue(row, columnMap, "Pay Type", formatter);
				String receiptDate = getValue(row, columnMap, "Receipt Date", formatter);
				String origAmount = getValue(row, columnMap, "Orig Amount", formatter);
				String chequeNumber = getValue(row, columnMap, "Cheque Number", formatter);
				String chequeDate = getValue(row, columnMap, "Cheque Date", formatter);
				String chequeType = getValue(row, columnMap, "Cheque Type", formatter);
				String bankCode = getValue(row, columnMap, "Bank Code", formatter);
				String moneyRealizationDate = getValue(row, columnMap, "Money Realization Date", formatter);
				String reverseRept = getValue(row, columnMap, "Reverse Rept", formatter);

				nbrUploadService.insertpayoutcollection(
						contractNumber,
						receiptNumber,
						custFullName,
						payType,
						receiptDate,
						origAmount,
						chequeNumber,
						chequeDate,
						chequeType,
						bankCode,
						moneyRealizationDate,
						reverseRept,
						paramList);
			}

			nbrUploadService.insertpayoutcollection(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Nbr_FileName] set flag='N' where [FileName]='Payout_Collection_Prompt'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "payoutcollectionsucess";
	}

	private String getValue(XSSFRow row, Map<String, Integer> columnMap, String columnName, DataFormatter formatter) {

		String key = columnName.replaceAll("\\s+", "").toLowerCase();

		Integer index = columnMap.get(key);

		if (index == null)
			return "";

		return getCellValue(row.getCell(index), formatter);
	}

	private String getCellValue(Cell cell, DataFormatter formatter) {

		try {

			if (cell == null)
				return "";

			if (cell.getCellType() == Cell.CELL_TYPE_BLANK)
				return "";

			if (cell.getCellType() == 5)
				return "";

			return formatter.formatCellValue(cell).trim();

		} catch (Exception e) {
			return "";
		}
	}
}