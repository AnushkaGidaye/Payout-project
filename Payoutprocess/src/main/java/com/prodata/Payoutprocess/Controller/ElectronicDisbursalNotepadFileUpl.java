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
public class ElectronicDisbursalNotepadFileUpl implements CollectionFileUpload {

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

					String beneficiaryname = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String paymentamount = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String paymentdate = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String payablelocation = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String printlocation = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String paytype = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String beneaddress1 = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String beneaddress2 = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String beneaddress3 = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String creditaccno = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String ifsccode = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String debitaccno = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String creditnarration = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String emailid = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String prnno = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String leinumber = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String disgen1 = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				
					// Create a DataObject object and populate it with the values
					upldisbursalspoolcasesfile.uplElectronicDisbursalNotepadFile(beneficiaryname, paymentamount,
							paymentdate, payablelocation, printlocation, paytype, beneaddress1, beneaddress2,
							beneaddress3, creditaccno, ifsccode, debitaccno, creditnarration, emailid, prnno, leinumber,
							disgen1, paramList);
				}

				electronidisbursaluploadfiles.upl_NotepadFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessExcelNotepad";
	}

}
