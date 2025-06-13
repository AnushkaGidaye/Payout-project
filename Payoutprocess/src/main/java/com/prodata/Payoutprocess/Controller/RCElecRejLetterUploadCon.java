package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.Date;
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

import com.prodata.Payoutprocess.Service.PBService;
import com.prodata.Payoutprocess.Service.RCElecRejService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class RCElecRejLetterUploadCon implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	RCElecRejService elecRejService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//				}
//				if (!validateHeader(excelColums)) {
//					return "failed";
//				}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//					if (row.getCell(0) == null)
//						break;

				Double srNo = row.getCell(0).getNumericCellValue();
				
				Date dateOfPrinting = row.getCell(0).getDateCellValue(); 

//				String dateOfPrinting ;
//				if(row.getCell(1).getRawValue().equalsIgnoreCase("#N/A")) dateOfPrinting = "#N/A";
//				else
//					dateOfPrinting = row.getCell(1) == null ? ""  : row.getCell(1).getStringCellValue();
				
//              String dateOfPrinting = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String prnNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String contractNo = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String appNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				Double paymentAmount = row.getCell(5).getNumericCellValue();
//				String paymentAmount = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String bankAccountNumber = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String nameOfBank = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String paymentType = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String reasonQuotedByYourBank = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String status = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String rejectionReason = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				Date releaseDate = row.getCell(12).getDateCellValue(); 
//				String releaseDate = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String productCode = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String productName = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String payeeSalutation = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String payeeFirstName = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String payeeLastName = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String nameOfAccountHolder = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String addr1 = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String addr2 = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String addr3 = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String landmark = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String addr4 = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String addr5 = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String pincode = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String mobileNo = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
			    String uinNumber ;
				if(row.getCell(27).getRawValue().equalsIgnoreCase("#N/A")) uinNumber = "#N/A";
				else
					uinNumber = row.getCell(27) == null ? ""  : row.getCell(27).getStringCellValue();
				
				elecRejService.insertRejcLetter(srNo, dateOfPrinting, prnNo, contractNo, appNo, paymentAmount,
						bankAccountNumber, nameOfBank, paymentType, reasonQuotedByYourBank, status, rejectionReason,
						releaseDate, productCode, productName, payeeSalutation, payeeFirstName, payeeLastName,
						nameOfAccountHolder, addr1, addr2, addr3, landmark, addr4, addr5, pincode, mobileNo, uinNumber,
						paramList);


			}

			elecRejService.insertRejcLetter(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ElectRejLetsucess";
	}

}
