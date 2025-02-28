package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.CncFileUploadService;
import com.prodata.Payoutprocess.Service.FileProcessor;

@Service
public class VendorBifurcationUpload implements FileProcessor {

	@Autowired
	CncFileUploadService cncbaseduplservice;

//	String fileHeaders[] = { "CONTRACT NO", "CALL ID", "CALL TYPE", "SUB TYPE", "STATUS", "VENDOR" };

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
				if (row.getCell(1) == null)
					continue;
//				String contractno = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
//				String callid = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
//				String calltype = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
//				String subtype = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
//				String status = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
//				String vendor = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
//				String mandatenumber = row.getCell(6).getStringCellValue().equals("null") ? "" : row.getCell(6).getStringCellValue();
//				String prnnumber = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
//				String spaarcstatus = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
//				String spaarcremarks = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
//				String laerror = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
//				String recvddate = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
//				String processeddate = row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
//				String processedid = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
//				String allocationdate = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
//				String modifiedby = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();
//				String cntrl_m_status = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();
//				String cntrl_m_prnno = row.getCell(17).getStringCellValue().equals("null") ? "" : row.getCell(17).getStringCellValue();
//				String cntrl_m_mandateno = row.getCell(18).getStringCellValue().equals("null") ? "" : row.getCell(18).getStringCellValue() ;

				String contractno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String callid = row.getCell(1) != null  ? row.getCell(1).getStringCellValue() : "";
				String calltype = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String subtype = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String status = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String vendor = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String mandatenumber = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String prnnumber = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String spaarcstatus = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String spaarcremarks = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String laerror = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String recvddate = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String processeddate = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String processedid = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String allocationdate = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String modifiedby = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String cntrl_m_status = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String cntrl_m_prnno = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String cntrl_m_mandateno = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";

				cncbaseduplservice.insertvendorbifurcation(contractno, callid, calltype, subtype, status, vendor,
						mandatenumber, prnnumber, spaarcstatus, spaarcremarks, laerror, recvddate, processeddate,
						processedid, allocationdate, modifiedby, cntrl_m_status, cntrl_m_prnno, cntrl_m_mandateno,
						paramList);
			}
			cncbaseduplservice.insertvendorbifurcation(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "vendor sucess";
	}

//	public boolean validateHeader(List<String> allHeader) {
//		for (String header : fileHeaders) {
//			if (!allHeader.contains(header)) {
//				return false;
//			}
//		}
//		return true;
//	}

}
