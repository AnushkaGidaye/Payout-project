package com.prodata.Payoutprocess.Cncbased;

import java.text.SimpleDateFormat;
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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class REPBcaseSFreelookUpload  implements UploadProcessor  {


	@Autowired
	FreelookUploadService freelookUploadService;
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		// TODO Auto-generated method stub
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		SimpleDateFormat time = new SimpleDateFormat("HH:mm:ss");

		
	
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
				
				String callid = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
		  	 	Date date = row.getCell(1).getDateCellValue(); 
		  	 	String recvddatetime = (date == null) ? "" : formatter.format(date);
 				Date cd = row.getCell(2).getDateCellValue(); 
 				String currentdate = cd == null ? "" : formatter.format(cd);
  				String days= row.getCell(3) == null ? "" : row.getCell(3).getRawValue();
	 			String calltype = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String contactedby = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String subtype = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String callcategory = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String policyno = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String owner = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String source = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String calldesc = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String custid = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String applicationno = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String callstatus = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
 				String tat = row.getCell(15) == null ? "" : row.getCell(15).getRawValue();
			 	Date expectedclosure = row.getCell(16).getDateCellValue(); 
 				String expectedclosuredate = expectedclosure == null ? "" : formatter.format(expectedclosure);
 			 	String recvdby = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
// 			 	String recvdtime = row.getCell(18) == null ? "" : row.getCell(18).getRawValue();
				Date recvdtimets = row.getCell(18).getDateCellValue(); 
 				String recvdtime = recvdtimets == null ? "" : time.format(recvdtimets);
 				
				
  				String reference = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String prodcode = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String nri = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String agentid = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String advisorname = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String policystatus = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
 			
 
				freelookUploadService.insertPBCases(
					    policyno, callid, recvddatetime, currentdate, days, calltype, contactedby, 
					    subtype, callcategory, owner, source, calldesc, custid, applicationno, 
					    callstatus, tat, expectedclosuredate, recvdby, recvdtime, reference, 
					    prodcode, nri, agentid, advisorname, policystatus ,paramList );

				
			}

			freelookUploadService.insertPBCases(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='PB Cases'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "PBcaseSucess";
	}

}
