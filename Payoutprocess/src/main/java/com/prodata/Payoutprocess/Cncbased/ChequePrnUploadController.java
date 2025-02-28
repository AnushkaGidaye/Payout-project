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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChequePrnUploadController implements UploadProcessor{
	@Autowired 
	 JdbcTemplate jdbctemplate;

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
				String policyNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String callid = row.getCell(1) == null ? "": row.getCell(1).getStringCellValue();
				String prn = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
					


				Bouploadservice.insertprnUpload(policyNo, callid, prn, paramList);
			
			
			}

			Bouploadservice.insertprnUpload(paramList, s);
			
			jdbctemplate.update("update a set a.status= CONCAT('Payment Process Done_',currentdate),a.BasePrn=b.prn from  [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[chequePRNUpload] b where a.policyno=b.policyno");
	
			

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "PrnSucess";
	}

}
