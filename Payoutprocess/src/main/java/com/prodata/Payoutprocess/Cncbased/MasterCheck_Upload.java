package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.CncFileUploadService;

@Service
public class MasterCheck_Upload implements UploadProcessor{
	
	@Autowired
	CncFileUploadService uplfilesservice;

	String fileHeaders[] = { "mastercode", "productcode" , "applicationno" , "masterpolicyno" , "sourcecode" , "assigneecode" , "mastername" , "bankaccountno"};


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

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				
				XSSFRow row = sheet.getRow(rowIndx);
				String mastercode = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String productcode = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();;
				String applicationno = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String masterpolicyno = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String sourcecode = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String assigneecode = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String mastername = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String bankaccountno = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String bankname = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String nmcode = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String ifsccode = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String calllogpolicystatusfreelook = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String calllogunderrefundofpremiums = row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String calllogundernewbusinessrefund = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String freelookrefundofpremiumloancancellation = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String newbusinessrefund = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();
				String excessrefund = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();;
				String surrender = row.getCell(17).getStringCellValue().equals("null") ? "" : row.getCell(17).getStringCellValue();
				String ifnocgivenbymaster = row.getCell(18).getStringCellValue().equals("null") ? "" : row.getCell(18).getStringCellValue();
				
				uplfilesservice.insertmasterchecklist(mastercode, productcode, applicationno, masterpolicyno, sourcecode, assigneecode, mastername, bankaccountno, bankname, nmcode, 
						ifsccode, calllogpolicystatusfreelook, calllogunderrefundofpremiums, calllogundernewbusinessrefund, 
						freelookrefundofpremiumloancancellation, newbusinessrefund, excessrefund, surrender, ifnocgivenbymaster, paramList);
			}
			
			uplfilesservice.insertmasterchecklist(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "masterchecklist sucess";
	}
	
	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
