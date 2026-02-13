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

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class AllocationFileReSurrenderNew implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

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
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;

				String nameOfbankActholder = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String bankName = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String bankAccountNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String typeOfAccount = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String micrCode = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String ifscCode = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String callId = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String payoutAmount = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String prnNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String status = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String policyNo = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String source = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String assigneeFlag = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String stpFlag = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String sacsType = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String sacsCode = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String penny = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String payoutType = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String payType = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String panauthwsFlag = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String pan = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String modifiedOn = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String modifiedBy = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String kyc = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String dataentry = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String createdOn = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String createdBy = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String clientId = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String branchName = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String vendorId = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();

				surrenderUploadService.insertcordysreportprnNewRE(nameOfbankActholder, bankName, bankAccountNo,
						typeOfAccount, micrCode, ifscCode, callId, payoutAmount, prnNo, status, policyNo, source,
						assigneeFlag, stpFlag, sacsType, sacsCode, penny, payoutType, payType, panauthwsFlag, pan,
						modifiedOn, modifiedBy, kyc, dataentry, createdOn, createdBy, clientId, branchName, vendorId,
						paramList);
			}

			surrenderUploadService.insertcordysreportprnNewRE(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Case Status Details New'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "cordysreportsucessprnnew";
	}

}
