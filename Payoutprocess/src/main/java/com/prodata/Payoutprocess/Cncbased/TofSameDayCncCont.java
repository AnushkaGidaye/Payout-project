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

import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.Tofupl_service;

@Service
public class TofSameDayCncCont implements FileProcessor {

	@Autowired
	Tofupl_service tofuplservices;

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

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;

				String callId = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String recvdDateTime = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String currentDate = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String days = row.getCell(3) != null ? row.getCell(3).getRawValue() : "";
				String callType = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String contactedBy = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String subType = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String callCategory = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String policyNo = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String owner = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String source = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String callDesc = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String custId = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String applicationNo = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String callStatus = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String tat = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String expectedClosureDateTime = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String recvdBy = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String recvdTime = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String reference = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String prodCode = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String nri = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String agentId = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String advisorName = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String policyStatus = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
				String greenChannelPartner = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";

				tofuplservices.sameDayCnc(callId, recvdDateTime, currentDate, days, callType, contactedBy, subType,
						callCategory, policyNo, owner, source, callDesc, custId, applicationNo, callStatus, tat,
						expectedClosureDateTime, recvdBy, recvdTime, reference, prodCode, nri, agentId, advisorName,
						policyStatus, greenChannelPartner, paramList);
			}
			tofuplservices.sameDayCnc(paramList, s);
			
//			jdbctemplate.update(
//					"update a set a.ClientId = b.clientno , a.Policy_Status=b.policystatus  from  [payout].[dbo].[TI Report] a, [payout].[dbo].[BoTof] b  where a.Policyno=b.contractno");

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "cncSucess";
	}

}
