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
public class ElectronicDisbursalWebReversalFileUpl implements CollectionFileUpload {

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

					String date = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String month = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String benfcname = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String prn = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String countif = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String policyno = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String countifg = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String amount = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String netamt = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String tdsamt = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String clientno = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String paymenttype = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String postdate = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String reqntype = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String ddpayloc = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String micr = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String bankacckey = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String countifr = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String gateway = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String reason = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String remarks = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String status = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String receiptno = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String chequetype = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String receiptpassedon = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String cancelreceiptno = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String receiptcancellation = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String ibkuploadfile = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String debitdate = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String arnno = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String remark = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
					String applicationno = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
					String finalremark = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
					String reversalstatus = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
					String authcode = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
					String modeofrefund = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
					String refundmessage = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
					String remarkal = row.getCell(37) != null ? row.getCell(37).getStringCellValue() : "";
					String refunddate = row.getCell(38) != null ? row.getCell(38).getStringCellValue() : "";
					String tilldate = row.getCell(39) != null ? row.getCell(39).getStringCellValue() : "";
					String ageing = row.getCell(40) != null ? row.getCell(40).getStringCellValue() : "";
					String reconstatus = row.getCell(41) != null ? row.getCell(41).getStringCellValue() : "";
					String knockoffda = row.getCell(42) != null ? row.getCell(42).getStringCellValue() : "";

					// Create a DataObject object and populate it with the values
					upldisbursalspoolcasesfile.uplElectronicDisbursalWebReversalFile(date, month, benfcname, prn,
							countif, policyno, countifg, amount, netamt, tdsamt, clientno, paymenttype, postdate,
							reqntype, ddpayloc, micr, bankacckey, countifr, gateway, reason, remarks, status, receiptno,
							chequetype, receiptpassedon, cancelreceiptno, receiptcancellation, ibkuploadfile, debitdate,
							arnno, remark, applicationno, finalremark, reversalstatus, authcode, modeofrefund,
							refundmessage, remarkal, refunddate, tilldate, ageing, reconstatus, knockoffda, paramList);
				}

				electronidisbursaluploadfiles.upl_WebReversalFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessWebReversal";
	}

}
