package com.prodata.Payoutprocess.Disbursal;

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

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GroupAsiaIPLController implements UploadProcessor {

	@Autowired
	GroupAsiaService groupAsiaService;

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
				String serialNo = row.getCell(0) == null ? "" : row.getCell(0).getRawValue();
				String date = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String chequeNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String clientNo = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String advisorNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String beneficiaryName = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String amount = row.getCell(6) == null ? "" : row.getCell(6).getRawValue();
				String areaCode = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String branch = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String oldChequeNo = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String address1 = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String address2 = row.getCell(11) == null ? "" : row.getCell(11).getRawValue();
				String address3 = row.getCell(12) == null ? "" : row.getCell(12).getRawValue();
				String city = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String state = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String pincode = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String address4 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String category = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String cycle = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String gross = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String tds = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String serviceTax = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String netAmount = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String debitAccountNo = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String creditAccount = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String date1 = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String ifscCode = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String utrNo = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String modeOfPay = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String status = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String batchNo = row.getCell(30) == null ? "" : row.getCell(30).getRawValue();
				String paymentRefNo = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String custRemarks = row.getCell(32) == null ? "" : row.getCell(32).getRawValue();
				String userCreditReference = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String creditNarration = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String utrNoAj = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();

				groupAsiaService.insertIplReport(serialNo, date, chequeNo, clientNo, advisorNo, beneficiaryName, amount,
						areaCode, branch, oldChequeNo, address1, address2, address3, city, state, pincode, address4,
						category, cycle, gross, tds, serviceTax, netAmount, debitAccountNo, creditAccount, date1,
						ifscCode, utrNo, modeOfPay, status, batchNo, paymentRefNo, custRemarks, userCreditReference,
						creditNarration, utrNoAj, paramList);
		
			}

			groupAsiaService.insertIplReport(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "SucessIPL";
	}

}
