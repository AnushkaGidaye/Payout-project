package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFCell;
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
public class AssignByFinopsMisUPlController implements UploadProcessor{

	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	FinopsMisService finopsMisService;
	

	String fileHeaders[] = { "CallID", "CustType", "RecvdDate", "RecvdTime", "RecvdBy", "DateAssign", "TimeAssign",
			"GroupName", "Assignee" };
	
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
				String callid = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String custtype = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String recvddate = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String recvdtime = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String recvdby = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String dateassign = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				String timeassign = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
				String groupname = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String assignee = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String subgroup = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String assignedby = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String callcategory = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String mastercalltype = row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String calltype = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String subtype = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String owner = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();

//				String committat = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();
				Double committat = row.getCell(16).getNumericCellValue();
				
				XSSFCell cellED = row.getCell(17);
				String escdate = (cellED == null || "null".equals(cellED.getRawValue())) ? "" : cellED.getRawValue();

//				String escdate = row.getCell(17).getStringCellValue().equals("null") ? "" : row.getCell(17).getStringCellValue();
				XSSFCell cell = row.getCell(18);
				String tracker = (cell == null || "null".equals(cell.getRawValue())) ? "" : cell.getRawValue();

//				String tracker = row.getCell(18).getStringCellValue().equals("null") ? "" : row.getCell(18).getStringCellValue();
				String callsourceref = row.getCell(19).getStringCellValue().equals("null") ? "" : row.getCell(19).getStringCellValue();
			
				XSSFCell cellstate = row.getCell(20);
				String state = (cellstate == null || "null".equals(cellstate.getRawValue())) ? "" : cellstate.getRawValue();

				
//				String state = row.getCell(20).getStringCellValue().equals("null") ? "" : row.getCell(20).getStringCellValue();
				Double aging = row.getCell(21).getNumericCellValue();
//				String aging = row.getCell(21).getStringCellValue().equals("null") ? "" : row.getCell(21).getStringCellValue();
              
				XSSFCell cellaginghhmm = row.getCell(22);
				String aginghhmm = (cellaginghhmm == null || cellaginghhmm.getStringCellValue().equals("null")) ? "" : cellaginghhmm.getStringCellValue();

//				String aginghhmm = row.getCell(22).getStringCellValue().equals("null") ? "" : row.getCell(22).getStringCellValue();
				
				XSSFCell cellhni = row.getCell(23); // Ensure you are accessing the correct cell index
				String hni = (cellhni == null || "null".equals(cellhni.getRawValue())) ? "" : cellhni.getRawValue();

//				String hni = row.getCell(23).getStringCellValue().equals("null") ? "" : row.getCell(23).getStringCellValue();
	
				XSSFCell cellPC = row.getCell(24); 
				String prodcode = (cellPC == null || "null".equals(cellPC.getRawValue())) ? "" : cellPC.getRawValue();
//				String prodcode = row.getCell(24).getStringCellValue().equals("null") ? "" : row.getCell(24).getStringCellValue();
				String nri = row.getCell(25).getStringCellValue().equals("null") ? "" : row.getCell(25).getStringCellValue();
				
				XSSFCell cellAn = row.getCell(26); 
				String applicationno = (cellAn == null || "null".equals(cellAn.getRawValue())) ? "" : cellAn.getRawValue();
			
//				String applicationno = row.getCell(26).getStringCellValue().equals("null") ? "" : row.getCell(26).getStringCellValue();
		
				XSSFCell cellPN = row.getCell(27); 
				String policyno = (cellPN == null || "null".equals(cellPN.getRawValue())) ? "" : cellPN.getRawValue();
		
//				String policyno = row.getCell(27).getStringCellValue().equals("null") ? "" : row.getCell(27).getStringCellValue();
			
				XSSFCell cellNA = row.getCell(28); 
				String notesbyassignor = (cellNA == null || "null".equals(cellNA.getRawValue())) ? "" : cellNA.getRawValue();
		
				
//				String notesbyassignor = row.getCell(28).getStringCellValue().equals("null") ? "" : row.getCell(28).getStringCellValue();

				finopsMisService.insertassigntofinops(callid, custtype, recvddate, recvdtime, recvdby, dateassign,
						timeassign, groupname, assignee, subgroup, assignedby, callcategory, mastercalltype, calltype,
						subtype, owner, committat, escdate, tracker, callsourceref, state, aging, aginghhmm, hni,
						prodcode, nri, applicationno, policyno, notesbyassignor, paramList);
			}
			finopsMisService.insertassigntofinops(paramList, s);
			


		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "assigntofinopssucess";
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
