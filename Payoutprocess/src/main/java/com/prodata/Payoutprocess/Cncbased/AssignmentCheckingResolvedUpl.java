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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class AssignmentCheckingResolvedUpl implements UploadProcessor {

	@Autowired 
	 JdbcTemplate jdbctemplate;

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
				
				String callid = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String policyno = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String callsource = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String location1 = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String state = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String calldesc = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String days = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String accountno = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ifsccode = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String nmcode = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String mode = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String clientno = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String name = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String assigneename = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String assigneeid = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String indicator = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String chekarname = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String remark = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String reason = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				
				Bouploadservice.insertcheqAssiCheckingResolBo(callid, policyno, callsource, location1, state, calldesc, days, accountno, ifsccode, nmcode, mode, clientno, name, assigneename, assigneeid, indicator, chekarname, remark, reason, paramList);
			
			
			}

			Bouploadservice.insertcheqAssiCheckingResolBo(paramList, s);
	

			
//			jdbctemplate.update("update a set a.DataEntryFlag=null,Discflag=null,a.assignTo='15051018',a.status='Resolve Cases',a.current_status='Pending Data' from  [payout].[dbo].[cheque_reprocessing_revalidation] a, [payout].[dbo].[tbl_CHQAssignmenResolve] b  where a.callid=b.Callid");
			

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "AssignmetSucess";
	}

}
