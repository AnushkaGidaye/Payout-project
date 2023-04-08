package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class Pay_Mandate_CrRemark_Upload implements UploadProcessor {

	@Autowired
	SruUploadService assignmentbasedservice;

	String fileHeaders[] = { "ContractNo", "Mode_Of_Payment", "FactoryHouse", "BankBranchCode", "IFSCCode", "AcountNo",
			"AccountType" };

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
				if (row.getCell(0) == null)
					break;
				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String modeofpayment = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String factoryhouse = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String bankbranchcode = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String ifsccode = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String accountno = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String accounttype = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String name = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String amount = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String type = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String dispatchby = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String branchname = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String instruction = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String gmid = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String sascode = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String sastype = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String clientid = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String bankdetailsremarks = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String pmmremarks = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String minoraltrremark = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String remark = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";

				assignmentbasedservice.insertpaymadate(contractno, modeofpayment, factoryhouse, bankbranchcode,
						ifsccode, accountno, accounttype, name, amount, type, dispatchby, branchname, instruction, gmid,
						sascode, sastype, clientid, bankdetailsremarks, pmmremarks, minoraltrremark, remark, paramList);

			}

			assignmentbasedservice.insertpaymadate(paramList, s);
			assignmentbasedservice.prnnoquery();

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "paymandate sucess";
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
