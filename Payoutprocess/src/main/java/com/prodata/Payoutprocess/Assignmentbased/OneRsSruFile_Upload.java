package com.prodata.Payoutprocess.Assignmentbased;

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
public class OneRsSruFile_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "POLICY_NO", "LIFE_ASIA_COMPLETE_NAME", "ACCOUNT_NO", "IFSC_CODE", "PAYMENT_REASON" };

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
				String policyno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String lifeasianame = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String accountno = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String ifsccode = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String paymentreason = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String uploadedby = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String uploadedon = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
		//		String ibankuploadtime = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
		//		String bankbenename = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
		//		String bankstatus = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
		//		String bankrefno = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
		//		String bankremark = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
		//		String namematchstatus = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
		//		String finalstatus = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
		//		String statusremarks = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
		//		String finalstatusby = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
		//		String finalstatustime = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String bankbenename = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String bankstatus = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String bankrefno = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String statusremarks = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String finalstatus = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String bankprn = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String namematchpercentage = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String namematchstatus = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				
				//uplfilesservice.insertonersdata(policyno, lifeasianame, accountno, ifsccode, paymentreason, uploadedby,
				//		uploadedon, ibankuploadtime, bankbenename, bankstatus, bankrefno, bankremark, namematchstatus,
				//		finalstatus, statusremarks, finalstatusby, finalstatustime, paramList);

				uplfilesservice.insertsruonersdata(policyno, lifeasianame, accountno, ifsccode, paymentreason, uploadedby,
							uploadedon,  bankbenename, bankstatus, bankrefno, statusremarks, finalstatus,bankprn,namematchpercentage,
						namematchstatus,paramList);
			}

			uplfilesservice.insertsruonersdata(paramList, s);
			companyinitiatedservice.onerscanso();
			uplfilesservice.exeQuery();

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "onersfile sucess";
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
