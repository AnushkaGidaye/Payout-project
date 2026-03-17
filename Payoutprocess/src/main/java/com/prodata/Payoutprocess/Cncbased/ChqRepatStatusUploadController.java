package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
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
public class ChqRepatStatusUploadController  implements UploadProcessor{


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

				
				String policyNo = row.getCell(0) == null ? ""  : row.getCell(0).getStringCellValue();
//				String policyNoStr = row.getCell(0).getRawValue();
//				BigInteger policyNo = "".equals(policyNoStr) || policyNoStr == null
//						|| "#NA".equalsIgnoreCase(policyNoStr)||"#N/A".equalsIgnoreCase(policyNoStr) ? null : new BigInteger(policyNoStr);

				String remark = row.getCell(1) == null ? ""  : row.getCell(1).getStringCellValue();
				String reason = row.getCell(2) == null ? ""  : row.getCell(2).getStringCellValue();

				Bouploadservice.insertRepatStatus(policyNo, remark, reason, paramList);
			
			
			}

			Bouploadservice.insertRepatStatus(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "RepatSucess";
	}

}
