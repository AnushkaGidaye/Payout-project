package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SparcDetailsChequeUpload  implements UploadProcessor{
	
	@Autowired
	BoUploadService Bouploadservice;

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
				String interactionID = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
//				row.getCell(1).getStringCellValue();
//				String policyNostr = row.getCell(1).getRawValue();
//				BigInteger policyNo = "".equals(policyNostr) || policyNostr == null
//						|| "#NA".equalsIgnoreCase(policyNostr) ||"#N/A".equalsIgnoreCase(policyNostr) ? null : new BigInteger(policyNostr);

				String policyNo;
				if(row.getCell(1).getRawValue().equalsIgnoreCase("#N/A")) policyNo = "#N/A";
				else
				policyNo = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String paymentMethod = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String amount =  row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String bankAccountNo =  row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String accountType = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String bankName = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String branchName = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String micrCode = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String ifsc = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String payoutHoldTillDate = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String payoutReason =  row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String surrenderValue =  row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String prnNo = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String mReprocessing = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String loanAccountNo = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();
				
				
			

				Bouploadservice.insertsparcdetails(interactionID,policyNo, paymentMethod, amount, bankAccountNo, accountType,bankName,branchName,
						micrCode,ifsc,payoutHoldTillDate,payoutReason,surrenderValue,prnNo,mReprocessing,loanAccountNo,	paramList);
			
			
			}

			Bouploadservice.insertsparcdetails(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sparc sucess";
	}

}
