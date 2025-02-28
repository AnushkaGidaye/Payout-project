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

import com.prodata.Payoutprocess.Service.BranchUploadServices;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class SUPWFileUpload implements UploadProcessor  {

	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	BranchUploadServices BranchUploadService;

	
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
				
				String inwardDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String RecvDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String subType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
 				String Callcategory = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String CallId = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String PolicyNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String CallSource = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
 				String Location1 = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ApplicationNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String Days = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String Ageing = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String ProductCode = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
		 		String Lpps = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String Vendor = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String Ownership = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String Remark = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String PRN = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String PaymentDate = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String PaymentReason = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String AssignmentRemark = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String AssignmentDate = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String EmailODate = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String TofPRN = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String onereStatus = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String RepatStatus = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String MWPA = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String HoldRemark = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String HoldCall = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String Channel = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String ClientChanges = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String NameConformation = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				 
				BranchUploadService.insertsurrenderSUPWMISreport(inwardDate,  RecvDate, subType,  Callcategory,
						 CallId, PolicyNo, CallSource, Location1, ApplicationNo ,Days,  Ageing, ProductCode,  Lpps,
						 Vendor, Ownership, Remark, PRN,
						 PaymentDate, PaymentReason, AssignmentRemark, AssignmentDate, EmailODate,
						 TofPRN, onereStatus, RepatStatus, MWPA, HoldRemark,
						 HoldCall, Channel, ClientChanges, NameConformation, paramList);
			}

			BranchUploadService.insertsurrenderSUPWMISreport(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[branch_FileName] set flag='N' where [file_name]='SUPW MIS'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SurrenderMISsucess";
	}

}
