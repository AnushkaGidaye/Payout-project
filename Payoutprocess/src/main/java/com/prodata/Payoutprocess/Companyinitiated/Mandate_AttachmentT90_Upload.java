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
public class Mandate_AttachmentT90_Upload implements UploadProcessor {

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

				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String mop = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String factoryHouse = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String bankBranchCode = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String ifscCode = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String accno = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String accType = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String name = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String amount = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String type = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String dispatchedBy = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String branchName = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String instruction = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String gmid = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String sasCode = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String sasType = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";				
				String clientId = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String bankDetailRemark = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String pmRemaRK = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String mialt = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String remark = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
 
				uplfilesservice.insertMandateAttachT90_file(contractno, mop,factoryHouse,bankBranchCode,ifscCode,accno,accType,
						name,amount,type,dispatchedBy,branchName,instruction,gmid,sasCode, sasType,
						clientId,bankDetailRemark,pmRemaRK,mialt,remark, paramList);

			}

			uplfilesservice.insertMandateAttachT90_file(paramList, s);
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Mandate Attachment T90'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Attach T90 success";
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
