package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.CncFileUploadService;
import com.prodata.Payoutprocess.Service.FileProcessor;

@Service
public class LppsFile_Upload implements FileProcessor {

	@Autowired
	CncFileUploadService cncbaseduplservice;

	String fileHeaders[] = { "RLDGCOY", "SACSCODE", "RLDGPFX", "RLDGACCT", "ORIGCURR", "SACSTYP", "SACSCURBAL",
			"USER_PROFILE", "JOB_NAME" };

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
				String rldgcoy = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String sacscode = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String rldgpfx = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String rldgacct = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String origcurr = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
				String sacstyp = row.getCell(5).getStringCellValue().equals("null") ? "" : row.getCell(5).getStringCellValue();
				Double sacscurbal = row.getCell(6).getNumericCellValue();
				String userprofile = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String jobname = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				Date datime = row.getCell(9).getDateCellValue();
				Double tat = row.getCell(10).getNumericCellValue();
				String statcode = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String productcode = row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String spaarccallid = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String spaarccallstatus = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String standardremark = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();

				cncbaseduplservice.lppsfileuplaod(rldgcoy, sacscode, rldgpfx, rldgacct, origcurr, sacstyp, sacscurbal,
						userprofile, jobname, datime, tat, statcode, productcode, spaarccallid, spaarccallstatus,
						standardremark, paramList);
			}
			cncbaseduplservice.lppsfileuplaod(paramList, s);
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "lpps sucess";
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
