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

import com.prodata.Payoutprocess.Service.BranchUploadServices;
import com.prodata.Payoutprocess.Service.UploadProcessor;
@Service
public class ChequeReprocessingMISUpload  implements UploadProcessor  {
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	BranchUploadServices BranchUploadService;
	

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
				
				String inwardDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String RecvDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String subType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
 				String Callcategory = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String CallId = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String PolicyNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String CallSource = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String PolicyStatus = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String Location1 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String state = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String CallDesc = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String Days = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String Ageing = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String TatStatus = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String RecvBy = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String callSourceRef = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String ProdusctCode = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String Ownership = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String Status = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String Reason = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String NewPrn = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String AcNO = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String Ifsc = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String NMCode = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String Mode = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String ClientNO = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String Name = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String assigneeName = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String assigneeId = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String O_PRN = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String chqueNo = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String Date = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String PaymentAMT = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String LPS = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String status2 = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String pmtreason = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String RepatALert = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String Re1credit = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String Re1NameChecking = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String Indicator = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String disbursalstatus = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String Hold = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String HoldCallId = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String callId = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				String CallDesc2 = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String Department = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();

				BranchUploadService.insertchequeMISreport(inwardDate,  RecvDate, subType,  Callcategory,
						 CallId, PolicyNo, CallSource,  PolicyStatus, Location1,
						 state, CallDesc, Days,  Ageing, TatStatus,  RecvBy,
						 callSourceRef, ProdusctCode, Ownership, Status, Reason,
						 NewPrn, AcNO, Ifsc, NMCode, Mode,
						 ClientNO, Name, assigneeName, assigneeId, O_PRN,
						 chqueNo, Date, PaymentAMT, LPS, status2, pmtreason,
						 RepatALert, Re1credit, Re1NameChecking,  Indicator,  disbursalstatus,
						 Hold,HoldCallId,callId,CallDesc2,Department, paramList);
			}

			BranchUploadService.insertchequeMISreport(paramList, s);
			
			jdbctemplate.update("update [payout].[dbo].[branch_FileName] set flag='N' where [file_name]='Cheque Reprocessing MIS'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "ChequeReprocessingMISsucess";
	}

}
