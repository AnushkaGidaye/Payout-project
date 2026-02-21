package com.prodata.Payoutprocess.Companyinitiated;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.BaseFileUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.repo.BaseFileUploadRepo;

@Service
@RequestMapping("/emp_30")
public class EpmFile_30_Upload implements UploadProcessor {

	@Autowired
	BaseFileUploadService uplfilesservice;

	@Autowired
	BaseFileT_180Service companyinitiatedservice;

	@Autowired
	BaseFileUploadRepo baseFileUploadRepo;

	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "Policyno", "Callid", "Calltype", "Subtype", "Calldesc" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(3);
			for (int colIndx = 1; colIndx <= headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());

			}

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 4; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(1) == null)
					break;
				String policyno = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String callid = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String calltype = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String subtype = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String calldesc = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				Date recvdate = row.getCell(6) != null ? row.getCell(6).getDateCellValue() : null;

				uplfilesservice.insertemp_fileT3(policyno, callid, calltype, subtype, calldesc, recvdate, paramList);

			}

			uplfilesservice.insertemp_fileT03(paramList, s);
			
			companyinitiatedservice.exeQueryEmpT_3();
			
//			jdbctemplate.update("UPDATE [payout].[dbo].[EPMT30] SET flag = 'N' WHERE TRY_CONVERT(DATE, recvdate, 103) < DATEADD(MONTH, -6, CAST(GETDATE() AS DATE))");

			
			jdbctemplate.update("WITH cte AS\r\n"
					+ "(\r\n"
					+ "    SELECT \r\n"
					+ "        policyno,\r\n"
					+ "        recvdate,\r\n"
					+ "        TRY_CONVERT(DATE, recvdate, 103) AS rdate,\r\n"
					+ "        ROW_NUMBER() OVER\r\n"
					+ "        (\r\n"
					+ "            PARTITION BY policyno\r\n"
					+ "            ORDER BY TRY_CONVERT(DATE, recvdate, 103) DESC\r\n"
					+ "        ) AS rn\r\n"
					+ "    FROM [payout].[dbo].[EPMT30]\r\n"
					+ ")\r\n"
					+ "\r\n"
					+ "UPDATE t\r\n"
					+ "SET flag =\r\n"
					+ "    CASE \r\n"
					+ "        WHEN cte.rn = 1\r\n"
					+ "             AND cte.rdate >= DATEADD(MONTH, -6, CAST(GETDATE() AS DATE))\r\n"
					+ "        THEN 'Y'\r\n"
					+ "        ELSE 'N'\r\n"
					+ "    END\r\n"
					+ "FROM [payout].[dbo].[EPMT30] t\r\n"
					+ "JOIN cte \r\n"
					+ "    ON t.policyno = cte.policyno\r\n"
					+ "   AND t.recvdate = cte.recvdate;\r\n"
					+ "");
			jdbctemplate.update("update [payout].[dbo].[COI_FileName] set flag='N' where fileName='Epm File-30'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "emp sucess";
	}

	@PostMapping("/exeQuery")
	public String exeQuery(Model m) {

		List<String> uploadList = baseFileUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
		companyinitiatedservice.exeQueryEmpT_01();

		return "BaseFile";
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
