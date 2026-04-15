package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);

			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);

				String contractNumber = row.getCell(0) == null ? "" : row.getCell(0).toString();
				String receiptNumber = row.getCell(1) == null ? "" : row.getCell(1).toString();
				String custFullName = row.getCell(2) == null ? "" : row.getCell(2).toString();
				String payType = row.getCell(3) == null ? "" : row.getCell(3).toString();

				// ================= RECEIPT DATE =================

				// Original Code
				/*
				long receiptDateLong = row.getCell(4) == null ? 0 : (long)row.getCell(4).getNumericCellValue();
				String receiptDate = receiptDateLong == 0 ? "" : receiptDateLong + "";
				*/

				String receiptDate = "";

				if (row.getCell(4) != null) {

					if (row.getCell(4).getCellType() == Cell.CELL_TYPE_NUMERIC) {

						if (DateUtil.isCellDateFormatted(row.getCell(4))) {
							receiptDate = sdf.format(row.getCell(4).getDateCellValue());
						} else {
							receiptDate = String.valueOf(row.getCell(4).getNumericCellValue());
						}

					} else if (row.getCell(4).getCellType() == Cell.CELL_TYPE_STRING) {

						receiptDate = row.getCell(4).getStringCellValue();

					}
				}

				String OA = row.getCell(5) == null ? "" : row.getCell(5).toString();
				String origAmount = "".equals(OA) || OA == null ? null : new String(OA);

				String chequeNumber = row.getCell(6) == null ? "" : row.getCell(6).toString();

				// ================= CHEQUE DATE =================

				// Original Code
				/*
				long chequeDateLong = row.getCell(7) == null ? 0 : (long)row.getCell(7).getNumericCellValue();
				String chequeDate = chequeDateLong == 0 ? "" : chequeDateLong + "";
				*/

				String chequeDate = "";

				if (row.getCell(7) != null) {

					if (row.getCell(7).getCellType() == Cell.CELL_TYPE_NUMERIC) {

						if (DateUtil.isCellDateFormatted(row.getCell(7))) {
							chequeDate = sdf.format(row.getCell(7).getDateCellValue());
						} else {
							chequeDate = String.valueOf(row.getCell(7).getNumericCellValue());
						}

					} else if (row.getCell(7).getCellType() == Cell.CELL_TYPE_STRING) {

						chequeDate = row.getCell(7).getStringCellValue();

					}
				}

				String chequeType = row.getCell(8) == null ? "" : row.getCell(8).toString();
				String bankCode = row.getCell(9) == null ? "" : row.getCell(9).toString();

				// ================= MONEY REALIZATION DATE =================

				// Original Code
				/*
				String moneyRealizationDate = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				*/

				String moneyRealizationDate = "";

				if (row.getCell(10) != null) {

					if (row.getCell(10).getCellType() == Cell.CELL_TYPE_NUMERIC) {

						if (DateUtil.isCellDateFormatted(row.getCell(10))) {
							moneyRealizationDate = sdf.format(row.getCell(10).getDateCellValue());
						} else {
							moneyRealizationDate = String.valueOf(row.getCell(10).getNumericCellValue());
						}

					} else if (row.getCell(10).getCellType() == Cell.CELL_TYPE_STRING) {

						moneyRealizationDate = row.getCell(10).getStringCellValue();

					}
				}

				String reverseRept = row.getCell(11) == null ? "" : row.getCell(11).toString();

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
}