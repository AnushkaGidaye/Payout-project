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

import com.prodata.Payoutprocess.repo.ExceptionAssigneeMWPARepo;
import com.prodata.Payoutprocess.repo.impl.ExceptionAllRepoimpl;
import com.prodata.Payoutprocess.repo.impl.ExceptionAssigneeRepoImpl;

@Service
public class FinopsPayoutClosureMISController implements ExceptionAssigneeMWPARepo {

	@Autowired
	ExceptionAssigneeRepoImpl exceptionAssigneeRepoImpl;

	@Autowired
	ExceptionAllRepoimpl exceptionAllRepoimpl;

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

			String sheetName;

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
				sheetName = workbook.getSheetName(sheetIndx);

				if (sheetName.equals("Data")) {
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

						String recvdDate = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
						String callType = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
						String subtype = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
						String ownerWiseSubtypes = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
						String callCategory = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
						String regulatoryTAT = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
						String callId = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
						String policyNo = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
						String owner = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
						String callSource = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
						String location1 = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
						String state = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
						String callDesc = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
						String custId = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
						String applicationNo = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
						String callStatus = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
						String todaysDate = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
						String recvdby = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
						String prodcode = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
						String pdOwnership = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
						String ownership = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
						String standardRemark = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
						String camsRemark = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
						String finalRemark = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
						String days = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
						String ageing1 = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
						String hold = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
						String holdReason = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
						String channelDescription9 = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";

						exceptionAssigneeRepoImpl.fileFinopsPayoutClosureMIS(recvdDate, callType, subtype,
								ownerWiseSubtypes, callCategory, regulatoryTAT, callId, policyNo, owner, callSource,
								location1, state, callDesc, custId, applicationNo, callStatus, todaysDate, recvdby,
								prodcode, pdOwnership, ownership, standardRemark, camsRemark, finalRemark, days,
								ageing1, hold, holdReason, channelDescription9, paramList);

					}

					exceptionAllRepoimpl.upl_FinopsPayoutClosureMIS(paramList, s);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessFinopsPayout";
	}

}
