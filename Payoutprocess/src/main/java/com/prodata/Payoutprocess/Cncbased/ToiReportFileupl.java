package com.prodata.Payoutprocess.Cncbased;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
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
import org.apache.poi.ss.usermodel.DataFormatter;

@Service
public class ToiReportFileupl implements FileProcessor {

	private static final int STRING = 0;

	@Autowired
	Tofupl_service tofuplservices;
	
	@Autowired
	JdbcTemplate jdbctemplate;

	String fileHeaders[] = { "Callid", "Dateassign", "Assignedby", "Assignee", "Calltype", "Subtype", "Tracker",
			"Callsource" };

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

			// List<String> approverDBList = new ArrayList<String>();

			List<String> approverDBList1 = tofuplservices.approver1List();

			List<String> approverDBList2 = tofuplservices.approver2List();

			List<String> dnpApproverDBList = tofuplservices.dnpApproverList();

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				
				
				DataFormatter formatter = new DataFormatter();

				XSSFRow row = sheet.getRow(rowIndx);
				
				if (row.getCell(0) == null)
				break;
				
				String callid = row.getCell(0) != null ? formatter.formatCellValue(row.getCell(0)) : "";
				String dateassign = row.getCell(1) != null ? formatter.formatCellValue(row.getCell(1)) : "";
				String assigndby = row.getCell(2) != null ? formatter.formatCellValue(row.getCell(2)) : "";
				String assignee = row.getCell(3) != null ? formatter.formatCellValue(row.getCell(3)) : "";
				String calltype = row.getCell(4) != null ? formatter.formatCellValue(row.getCell(4)) : "";
				String subtype = row.getCell(5) != null ? formatter.formatCellValue(row.getCell(5)) : "";
				String tracker = row.getCell(6) != null ? formatter.formatCellValue(row.getCell(6)) : "";
				String callsource = row.getCell(7) != null ? formatter.formatCellValue(row.getCell(7)) : "";
				String callsourceref = row.getCell(8) != null ? formatter.formatCellValue(row.getCell(8)) : "";

				Double commitat = row.getCell(9) != null ? row.getCell(9).getNumericCellValue() : 0;

				String callcategory = row.getCell(10) != null ? formatter.formatCellValue(row.getCell(10)) : "";
				String recvddate = row.getCell(11) != null ? formatter.formatCellValue(row.getCell(11)) : "";
				String owner = row.getCell(12) != null ? formatter.formatCellValue(row.getCell(12)) : "";
				String subsethni = row.getCell(13) != null ? formatter.formatCellValue(row.getCell(13)) : "";
				String policyno = row.getCell(14) != null ? formatter.formatCellValue(row.getCell(14)) : "";
				String applicationno = row.getCell(15) != null ? formatter.formatCellValue(row.getCell(15)) : "";
				String closereason = row.getCell(16) != null ? formatter.formatCellValue(row.getCell(16)) : "";
				String advisorname = row.getCell(17) != null ? formatter.formatCellValue(row.getCell(17)) : "";
				String smname = row.getCell(18) != null ? formatter.formatCellValue(row.getCell(18)) : "";
				String calldesc = row.getCell(19) != null ? formatter.formatCellValue(row.getCell(19)) : "";
				String location1 = row.getCell(20) != null ? formatter.formatCellValue(row.getCell(20)) : "";
				String blackliststatus = row.getCell(21) != null ? formatter.formatCellValue(row.getCell(21)) : "";
				String tatdate = row.getCell(22) != null ? formatter.formatCellValue(row.getCell(22)) : "";
				String accmgr = row.getCell(23) != null ? formatter.formatCellValue(row.getCell(23)) : "";
				String desc1 = row.getCell(24) != null ? formatter.formatCellValue(row.getCell(24)) : "";
				String groupname = row.getCell(25) != null ? formatter.formatCellValue(row.getCell(25)) : "";
				String subgroup = row.getCell(26) != null ? formatter.formatCellValue(row.getCell(26)) : "";
				String strfield = row.getCell(27) != null ? formatter.formatCellValue(row.getCell(27)) : "";
				String areacode = row.getCell(28) != null ? formatter.formatCellValue(row.getCell(28)) : "";
				String nri = row.getCell(29) != null ? formatter.formatCellValue(row.getCell(29)) : "";
				String agenttype = row.getCell(30) != null ? formatter.formatCellValue(row.getCell(30)) : "";
				String srcappno = row.getCell(31) != null ? formatter.formatCellValue(row.getCell(31)) : "";
				String srcnntno = row.getCell(32) != null ? formatter.formatCellValue(row.getCell(32)) : "";
				String targetapplicatonno1 = row.getCell(33) != null ? formatter.formatCellValue(row.getCell(33)) : "";
				String targetcontractno1 = row.getCell(34) != null ? formatter.formatCellValue(row.getCell(34)) : "";
				String amounttrasfer1 = row.getCell(35) != null ? formatter.formatCellValue(row.getCell(35)) : "0";
				String targetapplicatonno2 = row.getCell(36) != null ? formatter.formatCellValue(row.getCell(36)) : "";
				String targetcontractno2 = row.getCell(37) != null ? formatter.formatCellValue(row.getCell(37)) : "";
				String amounttrasfer2 = row.getCell(38) != null ? formatter.formatCellValue(row.getCell(38)) : "0";
				String targetapplicatonno3 = row.getCell(39) != null ? formatter.formatCellValue(row.getCell(39)) : "";
				String targetcontractno3 = row.getCell(40) != null ? formatter.formatCellValue(row.getCell(40)) : "";
				String amounttrasfer3 = row.getCell(41) != null ? formatter.formatCellValue(row.getCell(41)) : "0";

				Double amountexcessrefund = row.getCell(42) != null ? row.getCell(42).getNumericCellValue() : 0;

				String cheqno = row.getCell(43) != null ? formatter.formatCellValue(row.getCell(43)) : "";

				Double amount = row.getCell(44) != null ? row.getCell(44).getNumericCellValue() : 0;

				String chequedefaced = row.getCell(45) != null ? formatter.formatCellValue(row.getCell(45)) : "";
				String agentid = row.getCell(46) != null ? formatter.formatCellValue(row.getCell(46)) : "";
				String proddesc = row.getCell(47) != null ? formatter.formatCellValue(row.getCell(47)) : "";
				String dbocustmaster = row.getCell(48) != null ? formatter.formatCellValue(row.getCell(48)) : "";
				String vipinindicator = row.getCell(49) != null ? formatter.formatCellValue(row.getCell(49)) : "";
				String firstname = row.getCell(50) != null ? formatter.formatCellValue(row.getCell(50)) : "";
				String lastname = row.getCell(51) != null ? formatter.formatCellValue(row.getCell(51)) : "";
				String status = row.getCell(52) != null ? formatter.formatCellValue(row.getCell(52)) : "";
				String sourceofbusiness = row.getCell(53) != null ? formatter.formatCellValue(row.getCell(53)) : "";

				Double dateofdeath = row.getCell(54) != null ? row.getCell(54).getNumericCellValue() : 0;


				String assigneetag = row.getCell(55) != null ? formatter.formatCellValue(row.getCell(55)) : "";
				String product1 = row.getCell(56) != null ? formatter.formatCellValue(row.getCell(56)) : "";
				String rainvesttag = row.getCell(57) != null ? formatter.formatCellValue(row.getCell(57)) : "";
				String product2 = row.getCell(58) != null ? formatter.formatCellValue(row.getCell(58)) : "";
				String s2spropensity = row.getCell(59) != null ? formatter.formatCellValue(row.getCell(59)) : "";
				String dnpindicator = row.getCell(60) != null ? formatter.formatCellValue(row.getCell(60)) : "";
				String branchcode = row.getCell(61) != null ? formatter.formatCellValue(row.getCell(61)) : "";
				String channel1 = row.getCell(62) != null ? formatter.formatCellValue(row.getCell(62)) : "";
				String channel10 = row.getCell(63) != null ? formatter.formatCellValue(row.getCell(63)) : "";
				String channel9 = row.getCell(64) != null ? formatter.formatCellValue(row.getCell(64)) : "";
				String channel13 = row.getCell(65) != null ? formatter.formatCellValue(row.getCell(65)) : "";
				String channel = row.getCell(66) != null ? formatter.formatCellValue(row.getCell(66)) : "";
				String targetchannel10 = row.getCell(67) != null ? formatter.formatCellValue(row.getCell(67)) : "";
				String targetchannel10final = row.getCell(68) != null ? formatter.formatCellValue(row.getCell(68)) : "";
				String targetchannel13 = row.getCell(69) != null ? formatter.formatCellValue(row.getCell(69)) : "";
				String targetchannel13final = row.getCell(70) != null ? formatter.formatCellValue(row.getCell(70)) : "";
				String targetstructure = row.getCell(71) != null ? formatter.formatCellValue(row.getCell(71)) : "";
				String targetproductcategoryfinal = row.getCell(72) != null ? formatter.formatCellValue(row.getCell(72)) : "";
				String salezone = row.getCell(73) != null ? formatter.formatCellValue(row.getCell(73)) : "";
				String salestate = row.getCell(74) != null ? formatter.formatCellValue(row.getCell(74)) : "";
				String approver = row.getCell(75) != null ? formatter.formatCellValue(row.getCell(75)) : "";
				String approver2 = row.getCell(77) != null ? formatter.formatCellValue(row.getCell(77)) : "";
				String approvaldnprenewal = row.getCell(79) != null ? formatter.formatCellValue(row.getCell(79)) : "";

				
//				String approvaldnprenewal = "";
//				Cell cell = row.getCell(78);
//
//				if (cell != null) {
//				    switch (cell.getCellType()) {
//				        case 1:
//				            approvaldnprenewal = cell.getStringCellValue();
//				            break;
//				        case 2:
//				            // If the numeric value is actually an integer or double
//				            approvaldnprenewal = String.valueOf(cell.getNumericCellValue());
//				            break;
//				        case 3:
//				            approvaldnprenewal = String.valueOf(cell.getBooleanCellValue());
//				            break;
//				        case 4:
//				            // Evaluate the formula result properly
//				            approvaldnprenewal = cell.getCellFormula();
//				            break;
//				        default:
//				            approvaldnprenewal = "";
//				    }
//				}

				
//				String approvaldnprenewal = row.getCell(79) == null ? "" : row.getCell(79).getRawValue();
//				String fv = row.getCell(78) != null ? row.getCell(78).getRawValue();
//				Double fv = (row.getCell(78) != null) ? row.getCell(78).getNumericCellValue() : null;
				String fv = row.getCell(79) == null ? "" : row.getCell(79).getRawValue();
				String sv = row.getCell(80) == null ? "" : row.getCell(80).getRawValue();

//				Double sv = (row.getCell(79) != null) ? row.getCell(79).getNumericCellValue() : null;
//				Double sv = row.getCell(79) != null ? row.getCell(79).getNumericCellValue() : 0;


				String[] approverList1 = approver.split("/");
				for (int index = 0; index < approverList1.length; index++) {

					if (!approverDBList1.contains(approverList1[index])) {

						tofuplservices.insertFirstApprover(approverList1[index]);
						approverDBList1.add(approverList1[index]);

					}

				}

				String[] approverList2 = approver2.split("/");
				for (int index = 0; index < approverList2.length; index++) {

					if (!approverDBList2.contains(approverList2[index])) {

						tofuplservices.insertSecondApprover(approverList2[index]);
						approverDBList2.add(approverList2[index]);

					}

				}

				String[] dnpapprover = approvaldnprenewal.split("/");
				for (int index = 0; index < dnpapprover.length; index++) {

					if (!dnpApproverDBList.contains(dnpapprover[index])) {

						tofuplservices.insertDnpApprover(dnpapprover[index]);
						dnpApproverDBList.add(dnpapprover[index]);

					}

				}

				tofuplservices.insertToiReport(callid, dateassign, assigndby, assignee, calltype, subtype, tracker,
						callsource, callsourceref, commitat, callcategory, recvddate, owner, subsethni, policyno,
						applicationno, closereason, advisorname, smname, calldesc, location1, blackliststatus, tatdate,
						accmgr, desc1, groupname, subgroup, strfield, areacode, nri, agenttype, srcappno, srcnntno,
						targetapplicatonno1, targetcontractno1, amounttrasfer1, targetapplicatonno2, targetcontractno2,
						amounttrasfer2, targetapplicatonno3, targetcontractno3, amounttrasfer3, amountexcessrefund,
						cheqno, amount, chequedefaced, agentid, proddesc, dbocustmaster, vipinindicator, firstname,
						lastname, status, sourceofbusiness, dateofdeath, assigneetag, product1, rainvesttag, product2,
						s2spropensity, dnpindicator, branchcode, channel1, channel10, channel9, channel13, channel,
						targetchannel10, targetchannel10final, targetchannel13, targetchannel13final, targetstructure,
						targetproductcategoryfinal, salezone, salestate, approver, approver2, approvaldnprenewal, fv,
						sv, paramList);
			}

			
			
			tofuplservices.insertToiReport(paramList, s);
			
		    jdbctemplate.update("delete from [Ti Report Upload] where Subtype='Freelook Refund - Salvage'");
				
			jdbctemplate.update("delete from [Ti Report Upload] where Callsource in ('SRU','Central Misselling','Finops')");
			
			tofuplservices.tioreportquery();

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Tio success";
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
