package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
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

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class AssignementCallClosureSurrender implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	JdbcTemplate jdbctemplate;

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
				String calltype = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String tracker = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String callstatus = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String closedby = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				//String closeddate = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				
				String closeddateStr=row.getCell(5).getRawValue();
				BigInteger closeddate = "".equals(closeddateStr) || closeddateStr == null
						|| "#NA".equalsIgnoreCase(closeddateStr)||"#N/A".equalsIgnoreCase(closeddateStr) ? null : new BigInteger(closeddateStr);
				
				String recvdby = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String subtype = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				
//				String committat = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				
				String committatStr=row.getCell(8).getRawValue();
				BigInteger committat = "".equals(committatStr) || committatStr == null
						|| "#NA".equalsIgnoreCase(committatStr)||"#N/A".equalsIgnoreCase(committatStr) ? null : new BigInteger(closeddateStr);
				
				
//				String originaltat = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				
				String originaltatStr=row.getCell(8).getRawValue();
				BigInteger originaltat = "".equals(originaltatStr) || originaltatStr == null
						|| "#NA".equalsIgnoreCase(originaltatStr)||"#N/A".equalsIgnoreCase(originaltatStr) ? null : new BigInteger(closeddateStr);
				
				
				
				String closereason = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String location1 = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String owner = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String defectreason = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String callcategory = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String custid = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String custtype = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String applicationno = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String policyno = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String hni = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String status = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String prucustid = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String agenttype = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String clienttype = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String docpin = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String callsourceref = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String closuretype = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String areacode = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String tatdate = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String strfield2 = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String closedtime = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String allotedid = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String recvdtime = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String reopenedby = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String reopeneddatetime = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String reopenedclosedby = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String reopenedcloseddatetime = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String sentdt = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String recddt = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();

				surrenderUploadService.insertpayoutcontractCL(callid, calltype, tracker, callstatus, closedby,
						closeddate, recvdby, subtype, committat, originaltat, closereason, location1, owner,
						defectreason, callcategory, custid, custtype, applicationno, policyno, hni, status, prucustid,
						agenttype, clienttype, docpin, callsourceref, closuretype, areacode, tatdate, strfield2,
						closedtime, allotedid, recvdtime, reopenedby, reopeneddatetime, reopenedclosedby,
						reopenedcloseddatetime, sentdt, recddt, paramList);

			}

			surrenderUploadService.insertpayoutcontractCL(paramList, s);

			jdbctemplate.update(
					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Assignment Call Closure'");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "payoutcontractsucessCL";
	}

}
