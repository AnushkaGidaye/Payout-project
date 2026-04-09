package com.prodata.Payoutprocess.Disbursal;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFRow;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ReOneRepoMisGroupAsiaCont implements UploadProcessor {
	
	
	@Autowired
	GroupAsiaService groupAsiaService;


	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

//			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			HSSFWorkbook workbook = new HSSFWorkbook(file.getInputStream());

//			XSSFSheet sheet = workbook.getSheetAt(0);
			HSSFSheet sheet = workbook.getSheetAt(0);

			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(0);
			HSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				HSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
			
				String policyno = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String lifeAsiaCompleteName = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String  accountNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String ifscCode = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String paymentReason = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String uploadedBy = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String uploadedOn = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//				String ibankUploadTime = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String bankBenName = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String bankStatus = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String bankRefNo = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String statusRemark = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String status = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String bankrrn = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String nameMatchPercentage = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String nameMatched = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				String finalStatusTime = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
//				String ctrlMFlag = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
//				String utrNo = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();

				
				groupAsiaService.insertReOneRepoMis(policyno, lifeAsiaCompleteName, accountNo, ifscCode, paymentReason, uploadedBy, uploadedOn, bankBenName, bankStatus, bankRefNo, statusRemark, status, bankrrn, nameMatchPercentage, nameMatched, paramList);
				
				
				
				

			}

			groupAsiaService.insertReOneRepoMis(paramList, s);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SucessReOne";
	}

}
