package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NbrPayoutCollectionPromptUpload implements UploadProcessor  {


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
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;

				String contractNumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String receiptNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String custFullName = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String payType = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
 				String receiptDate = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String origAmount = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String chequeNumber = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String chequeDate = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String chequeType = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String bankCode = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String moneyRealizationDate = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String reverseRept = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();

				nbrUploadService.insertpayoutcollection(contractNumber, receiptNumber, custFullName, payType,
						receiptDate, origAmount, chequeNumber, chequeDate, chequeType, bankCode, moneyRealizationDate,
						reverseRept, paramList);

			}

			nbrUploadService.insertpayoutcollection(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='Payout_Collection_Prompt'");
			
			jdbctemplate.update("");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "payoutcollectionsucess";
	}



}
