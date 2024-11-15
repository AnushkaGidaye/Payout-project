package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class Mandate_DetachmentBKPRemark_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

//	String fileHeaders[] = { "Contract Number", "Customer Client Number", "Cust Full Name", "Policy Status",
//			"Application Number" };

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

				String rowid = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String contractno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String mop = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String factoryHouse = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String bankBranchCode = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String ifscCode = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String accno = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String accType = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String name = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String amount = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String type = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String dispatchedBy = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String branchName = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String instruction = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String gmid = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String sasCode = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String sasType = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";				
				String jobType = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String lotNo = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String clientId = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String processStep = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String bankDetailRemark = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String pmRemaRK = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String mialt = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String remark = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
				String mndt = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
				String status = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
				String uid = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
				String fileName = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
				String ownerId = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
				String cg20 = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
				String payoutrowId = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
				String oldprn = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
				String bankCode = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
				String bankCode2 = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
				String clientrole = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
				String bankName = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
				String micr = row.getCell(37) != null ? row.getCell(37).getStringCellValue() : "";
				String appNo = row.getCell(38) != null ? row.getCell(38).getStringCellValue() : "";
				 
				
				uplfilesservice.insertMandateDetachExtra_file(rowid,contractno, mop,factoryHouse,bankBranchCode,ifscCode,accno,accType,
						name,amount,type,dispatchedBy,branchName,instruction,gmid,sasCode, sasType,jobType,lotNo,clientId,processStep, 
						bankDetailRemark,pmRemaRK,mialt,remark,mndt,status,uid,fileName,ownerId,cg20,payoutrowId,oldprn,
						bankCode,bankCode2,clientrole,bankName,micr,appNo, paramList);

			}

			uplfilesservice.insertMandateDetachExtra_file(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Mandate Detachment BKP Remark'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Detachment sucess";
	}

//	public boolean validateHeader(List<String> allHeader) {
//		for (String header : fileHeaders) {
//			if (!allHeader.contains(header)) {
//				return false;
//			}
//		}
//		return true;
//	}



}
