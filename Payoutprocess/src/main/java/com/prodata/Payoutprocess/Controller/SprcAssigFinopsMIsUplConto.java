package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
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

import com.prodata.Payoutprocess.Service.FinopsMisService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SprcAssigFinopsMIsUplConto implements UploadProcessor {

	
	@Autowired
	FinopsMisService finopsMisService;

	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "CallID", "CustType", "RecvdDate", "RecvdTime", "DateAssign", "TimeAssign", "AssignedBy",
			"CallCategory", "MasterCallType" };

	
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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				String callid = row.getCell(0).getStringCellValue().equals("null") ? ""
						: row.getCell(0).getStringCellValue();
				String custtype = row.getCell(1).getStringCellValue().equals("null") ? ""
						: row.getCell(1).getStringCellValue();
				String recvddate = row.getCell(2).getStringCellValue().equals("null") ? ""
						: row.getCell(2).getStringCellValue();
				String recvdtime = row.getCell(3).getStringCellValue().equals("null") ? ""
						: row.getCell(3).getStringCellValue();
				String dateassign = row.getCell(4).getStringCellValue().equals("null") ? ""
						: row.getCell(4).getStringCellValue();
				String timeassign = row.getCell(5).getStringCellValue().equals("null") ? ""
						: row.getCell(5).getStringCellValue();
				String assignedby = row.getCell(6).getStringCellValue().equals("null") ? ""
						: row.getCell(6).getStringCellValue();
				String callcategory = row.getCell(7).getStringCellValue().equals("null") ? ""
						: row.getCell(7).getStringCellValue();
				String mastercalltype = row.getCell(8).getStringCellValue().equals("null") ? ""
						: row.getCell(8).getStringCellValue();
				String calltype = row.getCell(9).getStringCellValue().equals("null") ? ""
						: row.getCell(9).getStringCellValue();
				String subtype = row.getCell(10).getStringCellValue().equals("null") ? ""
						: row.getCell(10).getStringCellValue();
				String owner = row.getCell(11).getStringCellValue().equals("null") ? ""
						: row.getCell(11).getStringCellValue();
				
//				Double suspensAmt = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;

				Double committat = row.getCell(12).getNumericCellValue();
//		        String committat = row.getCell(12).getStringCellValue().equals("null") ? ""
//						: row.getCell(12).getStringCellValue();
				String escdate = row.getCell(13).getStringCellValue().equals("null") ? ""
						: row.getCell(13).getStringCellValue();
				String tracker = row.getCell(14).getStringCellValue().equals("null") ? ""
						: row.getCell(14).getStringCellValue();
				String callsourceref = row.getCell(15).getStringCellValue().equals("null") ? ""
						: row.getCell(15).getStringCellValue();
				String state = row.getCell(16).getStringCellValue().equals("null") ? ""
						: row.getCell(16).getStringCellValue();
				Double aging = row.getCell(17).getNumericCellValue();
//				String aging = row.getCell(17).getStringCellValue().equals("null") ? ""
//						: row.getCell(17).getStringCellValue();
				String aginghhmm = row.getCell(18).getStringCellValue().equals("null") ? ""
						: row.getCell(18).getStringCellValue();
				String hni = row.getCell(19).getStringCellValue().equals("null") ? ""
						: row.getCell(19).getStringCellValue();
				String prodcode = row.getCell(20).getStringCellValue().equals("null") ? ""
						: row.getCell(20).getStringCellValue();
				String nri = row.getCell(21).getStringCellValue().equals("null") ? ""
						: row.getCell(21).getStringCellValue();
				String applicationno = row.getCell(22).getStringCellValue().equals("null") ? ""
						: row.getCell(22).getStringCellValue();
				String policyno = row.getCell(23).getStringCellValue().equals("null") ? ""
						: row.getCell(23).getStringCellValue();
				String channelDescription = row.getCell(24).getStringCellValue().equals("null") ? ""
						: row.getCell(24).getStringCellValue();

				finopsMisService.insertassigntome(callid, custtype, recvddate, recvdtime, dateassign, timeassign,
						assignedby, callcategory, mastercalltype, calltype, subtype, owner, committat, escdate, tracker,
						callsourceref, state, aging, aginghhmm, hni, prodcode, nri, applicationno, policyno,channelDescription, paramList);
			}
			
			finopsMisService.insertassigntome(paramList, s);

//			jdbctemplate
//					.update("update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Assign to me'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "assigntomesucess";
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
