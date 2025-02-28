package com.prodata.Payoutprocess.Companyinitiated;

import java.text.SimpleDateFormat;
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

import com.prodata.Payoutprocess.Service.COIMISUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CoiMisCordyfileUpload  implements UploadProcessor  {
	
	@Autowired
	COIMISUploadService coiMisUploadService;
	
 
	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
 
		
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}
  			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
 		
				String reqnNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String authDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String clntNum = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String payAmt = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String tdsTot = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String gross = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String reqnType = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String chdrNum = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String lgivName = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String lsurName = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String cntType = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String ctypeDes = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String pymtSurc = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String paymentRefNo = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String paymentStatus = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String payType = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String samplingStatus = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String exceptionStatus = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String pickedForDisbursal = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String disbursalDate = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String dmsBaseUploadFlag = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String dmsDisbursalUploadFlag = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String dmsRejectionUploadFlag = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String dmsReverseUploadFlag = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String dmsAirwayUploadFlag = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String reversalStatus = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String reversalPrn = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String spaarcCallStatus = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String bankPayType = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String chequeSortingSeq = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String disbursalFinalStatus = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String bankAccKey = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String rejectionReason = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String sequenceNo = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String exceptionRemarks = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String samplingRemark = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String dependentNo = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String memberNo = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String policyAdminSystem = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();




				coiMisUploadService.insertCoiMisCordySpool(reqnNo, authDate, clntNum, payAmt, tdsTot, gross, reqnType,
						chdrNum, lgivName, lsurName, cntType, ctypeDes, pymtSurc, paymentRefNo, paymentStatus, payType,
						samplingStatus, exceptionStatus, pickedForDisbursal, disbursalDate, dmsBaseUploadFlag,
						dmsDisbursalUploadFlag, dmsRejectionUploadFlag, dmsReverseUploadFlag, dmsAirwayUploadFlag,
						reversalStatus, reversalPrn, spaarcCallStatus, bankPayType, chequeSortingSeq,
						disbursalFinalStatus, bankAccKey, rejectionReason, sequenceNo, exceptionRemarks, samplingRemark,
						dependentNo, memberNo, policyAdminSystem,paramList );

				
			}

			coiMisUploadService.insertCoiMisCordySpool(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[CoiMiSFileName] set Flag='N' where [FileNames]='Cordys Spool'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "CordysSpoolSuccess";
	}

}
