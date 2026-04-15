package com.prodata.Payoutprocess.Disbursal;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.Webreversalservices;

@Service
public class WebreversalUploadController implements UploadProcessor {
	
	@Autowired
	Webreversalservices webreversalservices;
	
	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		
		System.out.println("porgi sikhli pragati jhali");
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
				if (row == null) {
				    continue;
				}
				
				DataFormatter formatter = new DataFormatter();

//				String date = row.getCell(0) != null ? row.getCell(0).toString() : "";
				String date = row.getCell(0) != null ? formatter.formatCellValue(row.getCell(0)) : "";
				String benfcname = row.getCell(1) != null ? row.getCell(1).toString() : "";
//				String prn = row.getCell(2) != null ? row.getCell(2).toString() : "";
				String prn = row.getCell(2) != null ? formatter.formatCellValue(row.getCell(2)) : "";
				String riNriTds = row.getCell(3) != null ? row.getCell(3).toString() : "";
				String eligible = row.getCell(4) != null ? row.getCell(4).toString() : "";
				String col32 = row.getCell(5) != null ? row.getCell(5).toString() : "";
				String holdFile = row.getCell(6) != null ? row.getCell(6).toString() : "";
				String policyNo = row.getCell(7) != null ? row.getCell(7).toString() : "";
				String amount = row.getCell(8) != null ? row.getCell(8).toString() : "";
				String netAmount = row.getCell(9) != null ? row.getCell(9).toString() : "";
				String paymentType = row.getCell(10) != null ? row.getCell(10).toString() : "";
				String micr = row.getCell(11) != null ? row.getCell(11).toString() : "";
				String bankAccKey = row.getCell(12) != null ? row.getCell(12).toString() : "";
//				String authCode1 = row.getCell(13) != null ? row.getCell(13).toString() : "";
				String authCode1 = row.getCell(13) != null ? formatter.formatCellValue(row.getCell(13)) : "";
				String refundAmt = row.getCell(14) != null ? row.getCell(14).toString() : "";
				String gateway = row.getCell(15) != null ? row.getCell(15).toString() : "";
				String mode = row.getCell(16) != null ? row.getCell(16).toString() : "";
				String remark = row.getCell(17) != null ? row.getCell(17).toString() : "";
				String applicationNo = row.getCell(18) != null ? row.getCell(18).toString() : "";
				String appNo = row.getCell(19) != null ? row.getCell(19).toString() : "";
				String concatPayId = row.getCell(20) != null ? row.getCell(20).toString() : "";
				String chequeType1 = row.getCell(21) != null ? row.getCell(21).toString() : "";
				String xx1 = row.getCell(22) != null ? row.getCell(22).toString() : "";
				String date2 = row.getCell(23) != null ? row.getCell(23).toString() : "";
				String pbItemId = row.getCell(24) != null ? row.getCell(24).toString() : "";
//				String authCode2 = row.getCell(25) != null ? row.getCell(25).toString() : "";
				String authCode2 = row.getCell(25) != null ? formatter.formatCellValue(row.getCell(25)) : "";
				String tf1 = row.getCell(26) != null ? row.getCell(26).toString() : "";
				String amt = row.getCell(27) != null ? row.getCell(27).toString() : "";
				String tf2 = row.getCell(28) != null ? row.getCell(28).toString() : "";
				String chequeType2 = row.getCell(29) != null ? row.getCell(29).toString() : "";
				String tf3 = row.getCell(30) != null ? row.getCell(30).toString() : "";
				String receiptDate = row.getCell(31) != null ? row.getCell(31).toString() : "";
				String tf4 = row.getCell(32) != null ? row.getCell(32).toString() : "";
				String tillDate = row.getCell(33) != null ? row.getCell(33).toString() : "";
				String days = row.getCell(34) != null ? row.getCell(34).toString() : "";
				String status1 = row.getCell(35) != null ? row.getCell(35).toString() : "";
				String status2 = row.getCell(36) != null ? row.getCell(36).toString() : "";
				String remarks = row.getCell(37) != null ? row.getCell(37).toString() : "";
				String xx2 = row.getCell(38) != null ? row.getCell(38).toString() : "";
				String finalStatus = row.getCell(39) != null ? row.getCell(39).toString() : "";
				String checkerName = row.getCell(40) != null ? row.getCell(40).toString() : "";
				String uploadMailName = row.getCell(41) != null ? row.getCell(41).toString() : "";
	
				
				webreversalservices.insert_WebreversalContractLevel(date, benfcname, prn, riNriTds, eligible, col32,
						holdFile, policyNo, amount, netAmount, paymentType, micr, bankAccKey, authCode1, refundAmt,
						gateway, mode, remark, applicationNo, appNo, concatPayId, chequeType1, xx1, date2, pbItemId,
						authCode2, tf1, amt, tf2, chequeType2, tf3, receiptDate, tf4, tillDate, days, status1, status2,
						remarks, xx2,finalStatus, checkerName, uploadMailName,paramList);
			}
			webreversalservices.insert_WebreversalContractLevel(paramList, s);

		}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}

		return "Payoutsucess";
	}

}
