package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import org.apache.poi.ss.usermodel.DataFormatter;

@Service
public class NbrSpaarcAssignmentReportUpload implements UploadProcessor {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	  NbrUploadService NbrUploadService ; 

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			 
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
	//		List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//
//			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
//			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
//
//				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
//
//				String callID = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
//				String custType = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
//				String recvdDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
//				String recvdTime = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
//				String dateAssign = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
//				String timeAssign = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
//				String assignedBy = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//				String callCategory = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
//				String masterCallType = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
//				String callType = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
//				String subType = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
//				String owner = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
//  				String ct = row.getCell(12) == null ? "" : row.getCell(12).getRawValue();
//				String commitTAT = "".equals(ct) ||ct==null? null : new String(ct);
//				String escDate = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
//				String tracker = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				String callSourceRef = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
//				String state = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
//				String age = row.getCell(17) == null ? "" : row.getCell(17).getRawValue();
//				String aging = "".equals(age) ||age==null? null : new String(age);
// 				String agingHHMM = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
//				String hni = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
//				String prodCode = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
//				String nri = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
//				String applicationNo = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
//				String policyNo = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
//				String channelDescription9 = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
//
//				NbrUploadService.insertsparrcassignment(callID, custType, recvdDate, recvdTime, dateAssign,
//						timeAssign, assignedBy, callCategory, masterCallType, callType, subType, owner, commitTAT,
//						escDate, tracker, callSourceRef, state, aging, agingHHMM, hni, prodCode, nri,
//						applicationNo, policyNo, channelDescription9, paramList);
//
//			}
			
			jdbctemplate.update("truncate table Spaarc_Assignment_Report_Daily_Nbr");

			for (int rowIndx = 1; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

			    XSSFRow row = sheet.getRow(rowIndx);
			    if (row == null) continue;

			    DataFormatter formatter = new DataFormatter();
			    
			    String callID = formatter.formatCellValue(row.getCell(0));
			    String custType = formatter.formatCellValue(row.getCell(1));
			    String recvdDate = formatter.formatCellValue(row.getCell(2));
			    String recvdTime = formatter.formatCellValue(row.getCell(3));
			    String dateAssign = formatter.formatCellValue(row.getCell(4));
			    String timeAssign = formatter.formatCellValue(row.getCell(5));
			    String assignedBy = formatter.formatCellValue(row.getCell(6));
			    String callCategory = formatter.formatCellValue(row.getCell(7));
			    String masterCallType = formatter.formatCellValue(row.getCell(8));
			    String callType = formatter.formatCellValue(row.getCell(9));
			    String subType = formatter.formatCellValue(row.getCell(10));
			    String owner = formatter.formatCellValue(row.getCell(11));
			    String commitTAT = formatter.formatCellValue(row.getCell(12));
			    String escDate = formatter.formatCellValue(row.getCell(13));
			    String tracker = formatter.formatCellValue(row.getCell(14));
			    String callSourceRef = formatter.formatCellValue(row.getCell(15));
			    String state = formatter.formatCellValue(row.getCell(16));
			    String aging = formatter.formatCellValue(row.getCell(17));
			    String agingHHMM = formatter.formatCellValue(row.getCell(18));
			    String hni = formatter.formatCellValue(row.getCell(19));
			    String prodCode = formatter.formatCellValue(row.getCell(20));
			    String nri = formatter.formatCellValue(row.getCell(21));
			    String applicationNo = formatter.formatCellValue(row.getCell(22));
			    String policyNo = formatter.formatCellValue(row.getCell(23));
			    String channelDescription9 = formatter.formatCellValue(row.getCell(24));
			    String notesbyAssignor = formatter.formatCellValue(row.getCell(25));
			     
			    NbrUploadService.insertSingleRow(
			    	    callID, custType, recvdDate, recvdTime, dateAssign,
			    	    timeAssign, assignedBy, callCategory, masterCallType,
			    	    callType, subType, owner, commitTAT, escDate, tracker,
			    	    callSourceRef, state, aging, agingHHMM, hni, prodCode,
			    	    nri, applicationNo, policyNo, channelDescription9,
			    	    notesbyAssignor, s   // ✅ pass HttpSession from method param
			    	);
			}
			
			//	NbrUploadService.insertsparrcassignment(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Nbr_FileName] set flag='N' where [FileName]='Spaarc Assignment Report-Daily'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Sparrcsucess";
	}

}
