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
public class RepatTeamT180ConfirmationUpl implements UploadProcessor {

	
	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;
	
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(3);
//			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
							 
					

				String dueDate = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
                String policy = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String applicationNo = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String type = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String amount = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String mode = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String finalRemark = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String reason = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";

				uplfilesservice.insertRepatConT180File(dueDate, policy, applicationNo, type, amount, mode, finalRemark, reason, paramList);
						

			}

			uplfilesservice.insertRepatConT180File(paramList, s);
			
			jdbctemplate.update("update a set  a.RepatStatus=b.FinalRemark ,a.RepatReason=b.Reason,a.RepatTeamDate=b.Upl_date ,a.RepatTeamUsername=b.upl_name    from [payout].[dbo].[payoutfile] a,[tbl_RepatT180Confirmation] b   where a.contractno=b.PolicyNo and a.maturitydate=b.maturitydate");

		
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "successRepatT180";
	}

}
