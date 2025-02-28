package com.prodata.Payoutprocess.Companyinitiated;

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

import com.prodata.Payoutprocess.Service.CoInitedService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class CoIniReversalUploadContro implements UploadProcessor {

	@Autowired
	CoInitedService coInitedService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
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

				String clntnum = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String reqnno = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String payamt = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String reqntype = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String chdrnum = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String ttmprcno = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String pymtsurc = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String netamt = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String bankacckey = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String ifsc = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String bankkey = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String bankdesc = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String branchdesc = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String bankaccdsc = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String CustomerName = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String SpoolName = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String AccountNo = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String IFSCCode = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String RS1Name = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String oStatus = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String RemarkOners = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String sampling = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String checker = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String EPMDate = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String EPMCallDIS = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String assigneeDetails = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String paymentType = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String reason = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String approvalbyIPRU = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String newACNo = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String newIFSCCode = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String nMCode = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String oneRsName = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String remark = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String oneRsStatus = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String paymentCreatioinDate = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String finalRemark = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String delayRemark = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String reprocessPRN = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();

				coInitedService.insertReversal(clntnum, reqnno, payamt, reqntype, chdrnum, ttmprcno, pymtsurc, netamt,
						bankacckey, ifsc, bankkey, bankdesc, branchdesc, bankaccdsc, CustomerName, SpoolName, AccountNo,
						IFSCCode, RS1Name, oStatus, RemarkOners, sampling, checker, EPMDate, EPMCallDIS,
						assigneeDetails, paymentType, reason, approvalbyIPRU, newACNo, newIFSCCode, nMCode, oneRsName,
						remark, oneRsStatus, paymentCreatioinDate, finalRemark, delayRemark, reprocessPRN, paramList);

			}

			coInitedService.insertReversal(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "RevSucess";
	}

}
