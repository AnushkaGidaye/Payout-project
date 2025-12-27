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
				
				
			

				XSSFRow row = sheet.getRow(rowIndx);
				
				if (row.getCell(0) == null)
				break;
				
				String callid = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
				String dateassign = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
				String assigndby = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String assignee = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String calltype = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String subtype = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String tracker = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String callsource = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String callsourceref = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				Double commitat = row.getCell(9) != null ? row.getCell(9).getNumericCellValue() : 0;
				String callcategory = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String recvddate = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String owner = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String subsethni = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String policyno = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String applicationno = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String closereason = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String advisorname = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String smname = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String calldesc = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String location1 = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String blackliststatus = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String tatdate = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String accmgr = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String desc1 = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
				String groupname = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
				String subgroup = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
				String strfield = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
				String areacode = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
				String nri = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
				String agenttype = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
				String srcappno = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
				String srcnntno = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
				String targetapplicatonno1 = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
				String targetcontractno1 = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
				String amounttrasfer1 = row.getCell(35) != null ? row.getCell(35).getNumericCellValue()+"" : "0";
				String targetapplicatonno2 = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
				String targetcontractno2 = row.getCell(37) != null ? row.getCell(37).getStringCellValue() : "";
				String amounttrasfer2 = row.getCell(38) != null ? row.getCell(38).getNumericCellValue()+"" : "0";
				String targetapplicatonno3 = row.getCell(39) != null ? row.getCell(39).getStringCellValue() : "";
				String targetcontractno3 = row.getCell(40) != null ? row.getCell(40).getStringCellValue() : "";
				String amounttrasfer3 = row.getCell(41) != null ? row.getCell(41).getNumericCellValue()+"" : "0";
				Double amountexcessrefund = row.getCell(42) != null ? row.getCell(42).getNumericCellValue() : 0;
				String cheqno = row.getCell(43) != null ? row.getCell(43).getStringCellValue() : "";
				Double amount = row.getCell(44) != null ? row.getCell(44).getNumericCellValue() : 0;
				String chequedefaced = row.getCell(45) != null ? row.getCell(45).getStringCellValue() : "";
				String agentid = row.getCell(46) != null ? row.getCell(46).getStringCellValue() : "";
				String proddesc = row.getCell(47) != null ? row.getCell(47).getStringCellValue() : "";
				String dbocustmaster = row.getCell(48) != null ? row.getCell(48).getStringCellValue() : "";
				String vipinindicator = row.getCell(49) != null ? row.getCell(49).getStringCellValue() : "";
				String firstname = row.getCell(50) != null ? row.getCell(50).getStringCellValue() : "";
				String lastname = row.getCell(51) != null ? row.getCell(51).getStringCellValue() : "";
				String status = row.getCell(52) != null ? row.getCell(52).getStringCellValue() : "";
				String sourceofbusiness = row.getCell(53) != null ? row.getCell(53).getStringCellValue() : "";
				Double dateofdeath = row.getCell(54) != null ? row.getCell(54).getNumericCellValue() : 0;
				String assigneetag = row.getCell(55) != null ? row.getCell(55).getStringCellValue() : "";
				String product1 = row.getCell(56) != null ? row.getCell(56).getStringCellValue() : "";
				String rainvesttag = row.getCell(57) != null ? row.getCell(57).getStringCellValue() : "";
				String product2 = row.getCell(58) != null ? row.getCell(58).getStringCellValue() : "";
				String s2spropensity = row.getCell(59) != null ? row.getCell(59).getStringCellValue() : "";
				String dnpindicator = row.getCell(60) != null ? row.getCell(60).getStringCellValue() : "";
				String branchcode = row.getCell(61) != null ? row.getCell(61).getStringCellValue() : "";
				String channel1 = row.getCell(62) != null ? row.getCell(62).getStringCellValue() : "";
				String channel10 = row.getCell(63) != null ? row.getCell(63).getStringCellValue() : "";
				String channel9 = row.getCell(64) != null ? row.getCell(64).getStringCellValue() : "";
				String channel13 = row.getCell(65) != null ? row.getCell(65).getStringCellValue() : "";
				String channel = row.getCell(66) != null ? row.getCell(66).getStringCellValue() : "";
				String targetchannel10 = row.getCell(67) != null ? row.getCell(67).getStringCellValue() : "";
				String targetchannel10final = row.getCell(68) != null ? row.getCell(68).getStringCellValue() : "";
				String targetchannel13 = row.getCell(69) != null ? row.getCell(69).getStringCellValue() : "";
				String targetchannel13final = row.getCell(70) != null ? row.getCell(70).getStringCellValue() : "";
				String targetstructure = row.getCell(71) != null ? row.getCell(71).getStringCellValue() : "";
				String targetproductcategoryfinal = row.getCell(72) != null ? row.getCell(72).getStringCellValue() : "";
				String salezone = row.getCell(73) != null ? row.getCell(73).getStringCellValue() : "";
				String salestate = row.getCell(74) != null ? row.getCell(74).getStringCellValue() : "";
				String approver = row.getCell(75) != null ? row.getCell(75).getStringCellValue() : "";
				String approver2 = row.getCell(77) != null ? row.getCell(77).getStringCellValue() : "";
//				String approvaldnprenewal = row.getCell(78) != null ? row.getCell(78).getStringCellValue() : "";
//				String approvaldnprenewal = row.getCell(78).getStringCellValue().equals("null") ? "" : row.getCell(78).getStringCellValue();
				String approvaldnprenewal = row.getCell(79) == null ? "" : row.getCell(79).getStringCellValue();
				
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
