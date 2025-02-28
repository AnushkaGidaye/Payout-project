package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.collectionDetailsRepo.CollectionFileUpload;
import com.prodata.Payoutprocess.electroniDisbursalImpl.ElectroniDisbursalUploadFiles;
import com.prodata.Payoutprocess.electroniDisbursalImpl.UplDisbursalSpoolCasesFile;

@Service
public class ElectroniDisbursalCancellationFile implements CollectionFileUpload {

	@Autowired
	UplDisbursalSpoolCasesFile upldisbursalspoolcasesfile;

	@Autowired
	ElectroniDisbursalUploadFiles electronidisbursaluploadfiles;

	@Override
	public String fileUpload(File file, HttpSession s) {
		try {

//			if(file.getName().endsWith("xls")) {
//				
//			} else {
//				
//			}
			XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(file));
			// HSSFWorkbook workbooks = new HSSFWorkbook(new FileInputStream(file));

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
				XSSFSheet sheet = workbook.getSheetAt(sheetIndx);

				// HSSFSheet sheets = workbooks.getSheetAt(sheetIndx);

				List<String> excelColums = new ArrayList<String>();
				XSSFRow headerRow = sheet.getRow(0);

				// HSSFRow headerRows = sheets.getRow(0);

				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
				}

				// if (!validateHeader(excelColums)) {
				// return "failed";
				// }

				//System.out.println("inn----------fileupload  " + sheetIndx);

				List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
				for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

					XSSFRow row = sheet.getRow(rowIndx);

					// HSSFRow row1 = sheets.getRow(rowIndx);

					String serialno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String date = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String chequeno = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String cleintno = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String advisorno = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String beneficiryname = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String amount = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String areacode = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String branch = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String oldchequeno = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String address1 = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String address2 = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String address3 = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String city = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String state = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String pincode = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String address4 = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String category = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String cycle = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String gross = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String tds = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String servicetax = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String netamount = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String date1 = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String creditaccount = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String ifsccode = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String utrno = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String modeofpay = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String status = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String batchno = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String paymentrefno = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
					String prnnodebitnarrationreferanceno = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
					String usercreditreferenc = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
					String debitaccountno = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
					String prn = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
					String reciveddate = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
					

					// Create a DataObject object and populate it with the values
					upldisbursalspoolcasesfile.uplElectronicDisbursalCancellation(serialno, date, chequeno, cleintno,
							advisorno, beneficiryname, amount, areacode, branch, oldchequeno, address1, address2,
							address3, city, state, pincode, address4, category, cycle, gross, tds, servicetax,
							netamount, date1, creditaccount, ifsccode, utrno, modeofpay, status, batchno, paymentrefno,
							prnnodebitnarrationreferanceno, usercreditreferenc, debitaccountno, prn, reciveddate,
							paramList);
				}

				electronidisbursaluploadfiles.upl_CancellationFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessCancellationFile";
	}

}
