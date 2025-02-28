package com.prodata.Payoutprocess.Companyinitiated;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.swing.text.MaskFormatter;
import javax.swing.tree.DefaultTreeCellEditor.DefaultTextField;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
 import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class Annuity_IA_Payout_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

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

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			DateFormat Formatter = new SimpleDateFormat("MM/dd/yyyy");
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				String contractNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String seqno = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String clntnum = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String mandateRefNo = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String reqntype = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
 				
				long efdate =  row.getCell(5) == null ? 0 : (long)row.getCell(5).getNumericCellValue();
    			String effectiveDate = efdate == 0 ? "" : efdate + "";
    			 
    			//	String effectiveDate = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
  				String cto =  row.getCell(6) == null ? "" : row.getCell(6).getRawValue();
 		 		String currto = "".equals(cto) || cto == null ? null : new String(cto);
				String bankAcc = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
			 	String bankAccountNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String crdtCard = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				
				long datef =  row.getCell(10) == null ? 0 : (long)row.getCell(10).getNumericCellValue();
    			String datefrm = datef == 0 ? "" : datef + "";
    		 
//				String mansts =  row.getCell(11) == null ? "" : row.getCell(11).getRawValue();
//  		 	String mandateStatus = "".equals(mansts) || mansts == null ? null : new String(mansts);
    			
  				String mandateStatus = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
  				String ddpayloc = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String anncardno = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
  				String chg =  row.getCell(14) == null ? "" : row.getCell(14).getRawValue();
 				String chgdte =  "".equals(chg) || chg == null ? null : new String(chg);
				String currCode = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String description = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				Date dateti = row.getCell(17).getDateCellValue();
 		 		String datime = dateti == null ? "" : Formatter.format(dateti);
				String zinpusr = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String createDate = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String updateDate = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String createdBy = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String recordKey = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				 
				uplfilesservice.insertAnnutiyIApayoutUpl(contractNo, seqno, clntnum, mandateRefNo, reqntype, effectiveDate,
						currto, bankAcc, bankAccountNo, crdtCard, datefrm,
						mandateStatus, ddpayloc, anncardno, chgdte, currCode, description, datime, zinpusr,
						createDate, updateDate, createdBy, recordKey, paramList);
			}

			uplfilesservice.insertAnnutiyIApayoutUpl(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='N' where fileName='IA Payout Quary'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "IA sucess";
	}

}
