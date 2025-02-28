package com.prodata.Payoutprocess.Controller;

import java.math.BigDecimal;
import java.math.BigInteger;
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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CordysDataFInopsMISController implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	FinopsMisService finopsMisService;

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
				
//				String dod = row.getCell(0).getRawValue();
//				BigInteger date = "".equals(dod) ||dod==null? null : new BigInteger(dod);

//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String contractNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String callId = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String callType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String subType = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String status = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String vendor = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();

				
				
				
				
				
				






//				String TD = row.getCell(6).getRawValue();
//				BigInteger TRANSACTION_DATE = "".equals(TD) ||TD==null? null : new BigInteger(TD);
				
				
//				String OD = row.getCell(7).getRawValue();
//				BigInteger OCCDATE = "".equals(OD) ||OD==null? null : new BigInteger(OD);
//				String OCCDATE = row.getCell(7)== null ? "" : row.getCell(7).getStringCellValue();;

				
//				String PD = row.getCell(8).getRawValue();
//				BigInteger PTDATE = "".equals(PD) ||PD==null? null : new BigInteger(PD);
//				String PTDATE = row.getCell(8)== null ? "" : row.getCell(8).getStringCellValue();;

				
//				String OCCDATE = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
//				String PTDATE = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
//				String USER_PROFILE = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
//				String SURNAME1 = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
//				String GIVENAME = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				
//				String cnum = row.getCell(12).getRawValue();
//				BigInteger CLNTNUM = "".equals(cnum) ||cnum==null? null : new BigInteger(cnum);
//				String CLNTNUM = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				
//				String tnum = row.getCell(13).getRawValue();
//				BigInteger TTMPRCNO = "".equals(tnum) ||tnum==null? null : new BigInteger(tnum);
//				String TTMPRCNO = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
//				String SURNAME = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				String GIVNAME = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				
//
//				String cnu = row.getCell(16).getRawValue();
//                BigInteger CLNTNUM1 = "".equals(cnu) ||cnu==null? null : new BigInteger(cnu);
//				String CLNTNUM1 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				
//				String sal = row.getCell(17).getRawValue();
//				BigDecimal SACSCURBAL = "".equals(sal) ||sal==null? null : new BigDecimal(sal);	
//				String SACSCURBAL = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
//				String x1 = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
//				String x2 = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
//				String x3 = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
//				String Vender = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
//				String callid = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();


				finopsMisService.insertcordysData(contractNo, callId, callType, subType, status, vendor, paramList);

			}

			finopsMisService.insertcordysData(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Cordyssucess";
	}

}
