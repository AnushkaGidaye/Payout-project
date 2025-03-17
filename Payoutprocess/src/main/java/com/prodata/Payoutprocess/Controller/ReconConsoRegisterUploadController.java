package com.prodata.Payoutprocess.Controller;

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

import com.prodata.Payoutprocess.Service.ReconService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ReconConsoRegisterUploadController implements UploadProcessor{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ReconService reconService;
	
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(1);
//			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				String policyNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String applicationNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String productCode = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String sacsType = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String sacsCurBal = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String userProfile = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String dateTime = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String todayDate = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ageing = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String ageingBucket = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String mode = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String prn = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String payDate = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String authDate = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String remark = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String reason = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String holdData = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
//				String holdData = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
//				String holdData = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();


				String callDesc = row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
				String ownership = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String department = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String callId = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String baseNonBase = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String ownershipDetails = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
		


				reconService.insertConsoRegisterFile(policyNo, applicationNumber, productCode, sacsType, sacsCurBal, userProfile, dateTime, todayDate, ageing, ageingBucket, mode, prn, payDate, authDate, remark, reason, holdData, callDesc, ownership, department, callId, baseNonBase, ownershipDetails, paramList);
			
			
			}

			reconService.insertConsoRegisterFile(paramList, s);
			
			

//			jdbctemplate.update(
//					"update a set a.NewPRN=b.NewPRN,a.PrnAuthDate=b.PrnAuthDate,a.ReprocessPendingReason=b.ReprocessPendingReason,\r\n"
//							+ "a.FinalReprocessStatus=b.FinalReprocesStatus from  [payout].[dbo].[ReversalReprocess] a,[payout].[dbo].[ReprocessUploadFile] b where a.PRNNo=b.OldPRNNo");

	
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ReconSucess";
	}

}
