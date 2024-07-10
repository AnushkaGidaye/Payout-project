package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.Exportprocess;
import com.prodata.Payoutprocess.Service.TOFExportService;
import com.prodata.Payoutprocess.model.ExportTOFMainOutput;
import com.prodata.Payoutprocess.model.NameMatchReport;
import com.prodata.Payoutprocess.model.NameMismatchReport;

@Service
public class TOFMainOutput implements Exportprocess {

	@Autowired
	TOFExportService tofexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("TOF Output");
		XSSFSheet sheet1 = workbook.createSheet("Name Match");
		XSSFSheet sheet2 = workbook.createSheet("Name Mismatch");

		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell1 = rowHeader.createCell(0);
		XSSFCell headerCell2 = rowHeader.createCell(1);
		XSSFCell headerCell3 = rowHeader.createCell(2);
		XSSFCell headerCell4 = rowHeader.createCell(3);
		XSSFCell headerCell5 = rowHeader.createCell(4);
		XSSFCell headerCell6 = rowHeader.createCell(5);
		XSSFCell headerCell7 = rowHeader.createCell(6);
		XSSFCell headerCell8 = rowHeader.createCell(7);
		XSSFCell headerCell9 = rowHeader.createCell(8);
		XSSFCell headerCel20 = rowHeader.createCell(9);
		XSSFCell headerCel21 = rowHeader.createCell(10);
		XSSFCell headerCel22 = rowHeader.createCell(11);
		XSSFCell headerCel23 = rowHeader.createCell(12);
		XSSFCell headerCel24 = rowHeader.createCell(13);
		XSSFCell headerCel25 = rowHeader.createCell(14);
		XSSFCell headerCel26 = rowHeader.createCell(15);
		XSSFCell headerCel27 = rowHeader.createCell(16);
		XSSFCell headerCel28 = rowHeader.createCell(17);
		XSSFCell headerCel29 = rowHeader.createCell(18);
		XSSFCell headerCel30 = rowHeader.createCell(19);
		XSSFCell headerCel31 = rowHeader.createCell(20);
		XSSFCell headerCel32 = rowHeader.createCell(21);
		XSSFCell headerCel33 = rowHeader.createCell(22);
		XSSFCell headerCel34 = rowHeader.createCell(23);
		XSSFCell headerCel35 = rowHeader.createCell(24);
		XSSFCell headerCel36 = rowHeader.createCell(25);
		XSSFCell headerCel37 = rowHeader.createCell(26);
		XSSFCell headerCel38 = rowHeader.createCell(27);
		XSSFCell headerCel39 = rowHeader.createCell(28);
		XSSFCell headerCel40 = rowHeader.createCell(29);
		XSSFCell headerCel41 = rowHeader.createCell(30);
		XSSFCell headerCel42 = rowHeader.createCell(31);
		XSSFCell headerCel43 = rowHeader.createCell(32);
		XSSFCell headerCel44 = rowHeader.createCell(33);
		XSSFCell headerCel45 = rowHeader.createCell(34);
		XSSFCell headerCel46 = rowHeader.createCell(35);
		XSSFCell headerCel47 = rowHeader.createCell(36);
		XSSFCell headerCel48 = rowHeader.createCell(37);
		XSSFCell headerCel49 = rowHeader.createCell(38);
		XSSFCell headerCel50 = rowHeader.createCell(39);
		XSSFCell headerCel51 = rowHeader.createCell(40);
		XSSFCell headerCel52 = rowHeader.createCell(41);
		XSSFCell headerCel53 = rowHeader.createCell(42);
		XSSFCell headerCel54 = rowHeader.createCell(43);
		XSSFCell headerCel55 = rowHeader.createCell(44);
		XSSFCell headerCel56 = rowHeader.createCell(45);
		XSSFCell headerCel57 = rowHeader.createCell(46);
		XSSFCell headerCel58 = rowHeader.createCell(47);
		XSSFCell headerCel59 = rowHeader.createCell(48);
		XSSFCell headerCel60 = rowHeader.createCell(49);
		XSSFCell headerCel61 = rowHeader.createCell(50);
		XSSFCell headerCel62 = rowHeader.createCell(51);
		XSSFCell headerCel63 = rowHeader.createCell(52);
		XSSFCell headerCel64 = rowHeader.createCell(53);
		XSSFCell headerCel65 = rowHeader.createCell(54);
		XSSFCell headerCel66 = rowHeader.createCell(55);
		XSSFCell headerCel67 = rowHeader.createCell(56);


		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		// font.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Callid");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Calltype");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Subtype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Callsource");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Recvddate");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Assignee");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Location1");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Policy no");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Policy Status");
		headerCell9.setCellStyle(style);

		headerCel20.setCellValue("Application no");
		headerCel20.setCellStyle(style);

		headerCel21.setCellValue("Amount");
		headerCel21.setCellStyle(style);

		headerCel22.setCellValue("Source PolicyHolder Name");
		headerCel22.setCellStyle(style);

		headerCel23.setCellValue("Source ClientId");
		headerCel23.setCellStyle(style);

		headerCel24.setCellValue("Target Clientid");
		headerCel24.setCellStyle(style);

		headerCel25.setCellValue("Amount for transfer1");
		headerCel25.setCellStyle(style);

		headerCel26.setCellValue("Target application no2");
		headerCel26.setCellStyle(style);

		headerCel27.setCellValue("Target contract no2");
		headerCel27.setCellStyle(style);

		headerCel28.setCellValue("Amount for transfer2");
		headerCel28.setCellStyle(style);

		headerCel29.setCellValue("Target application no3");
		headerCel29.setCellStyle(style);

		headerCel30.setCellValue("Target contract no3");
		headerCel30.setCellStyle(style);

		headerCel31.setCellValue("Amount for transfer3");
		headerCel31.setCellStyle(style);

		headerCel32.setCellValue("Target PolicyHolder Name");
		headerCel32.setCellStyle(style);

		headerCel33.setCellValue("Approver 1");
		headerCel33.setCellStyle(style);

		headerCel34.setCellValue("Approver 2");
		headerCel34.setCellStyle(style);

		headerCel35.setCellValue("Approver DNP Renewal");
		headerCel35.setCellStyle(style);

		headerCel36.setCellValue("Created_By");
		headerCel36.setCellStyle(style);

		headerCel37.setCellValue("Created_Date");
		headerCel37.setCellStyle(style);

		headerCel38.setCellValue("Approver1 Selected By User");
		headerCel38.setCellStyle(style);

		headerCel39.setCellValue("Approver2 Selected By User");
		headerCel39.setCellStyle(style);

		headerCel40.setCellValue("State_Head_Approver");
		headerCel40.setCellStyle(style);

		headerCel41.setCellValue("DNP_Approver Selected By User");
		headerCel41.setCellStyle(style);

		headerCel42.setCellValue("Approval Check Status");
		headerCel42.setCellStyle(style);

		headerCel43.setCellValue("Approval Required Reason");
		headerCel43.setCellStyle(style);

		headerCel44.setCellValue("Approver Checked Date");
		headerCel44.setCellStyle(style);

		headerCel45.setCellValue("Approver Checked User");
		headerCel45.setCellStyle(style);

		headerCel46.setCellValue("Hold Flag");
		headerCel46.setCellStyle(style);

		headerCel47.setCellValue("HoldReason");
		headerCel47.setCellStyle(style);

		headerCel48.setCellValue("HoldCallid");
		headerCel48.setCellStyle(style);

		headerCel49.setCellValue("HoldOwnership");
		headerCel49.setCellStyle(style);

		headerCel50.setCellValue("Hold Department Name");
		headerCel50.setCellStyle(style);

		headerCel51.setCellValue("Name Match Status");
		headerCel51.setCellStyle(style);

		headerCel52.setCellValue("Current Status");
		headerCel52.setCellStyle(style);

		headerCel53.setCellValue("Name Mismatch Reason");
		headerCel53.setCellStyle(style);

		headerCel54.setCellValue("TOF Done Date");
		headerCel54.setCellStyle(style);

		headerCel55.setCellValue("TOF Done User");
		headerCel55.setCellStyle(style);
		
		headerCel56.setCellValue("GL_Code");
		headerCel56.setCellStyle(style);
		
		headerCel57.setCellValue("User_Selected_GLCode");
		headerCel57.setCellStyle(style);
		
		headerCel58.setCellValue("managerqueue_status");
		headerCel58.setCellStyle(style);
		
		headerCel59.setCellValue("Discrepancy");
		headerCel59.setCellStyle(style);
		
		headerCel60.setCellValue("Transaction_No");
		headerCel60.setCellStyle(style);
		
		headerCel61.setCellValue("PRN_No");
		headerCel61.setCellStyle(style);
		
		headerCel62.setCellValue("Namecheckuser");
		headerCel62.setCellStyle(style);
		
		headerCel63.setCellValue("Approvercheckuser");
		headerCel63.setCellStyle(style);
		
		headerCel64.setCellValue("Discuser");
		headerCel64.setCellStyle(style);
		
		headerCel65.setCellValue("Assigneeuser");
		headerCel65.setCellStyle(style);
		
		headerCel66.setCellValue("mwpauser");
		headerCel66.setCellStyle(style);
		
		headerCel67.setCellValue("managerqueueuser");
		headerCel67.setCellStyle(style);

		List<ExportTOFMainOutput> transactionList = tofexportservice.tofmainoutput(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell calltype = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callsource = empDataRow.createCell(3);
			XSSFCell recvddate = empDataRow.createCell(4);
			XSSFCell assignee = empDataRow.createCell(5);
			XSSFCell location1 = empDataRow.createCell(6);
			XSSFCell policyno = empDataRow.createCell(7);
			XSSFCell policystatus = empDataRow.createCell(8);
			XSSFCell applicationno = empDataRow.createCell(9);
			XSSFCell amount = empDataRow.createCell(10);

			XSSFCell sourcepolicyholdername = empDataRow.createCell(11);
			XSSFCell clientId = empDataRow.createCell(12);
			XSSFCell targetclientid = empDataRow.createCell(13);
			XSSFCell amountfortransfer1 = empDataRow.createCell(14);
			XSSFCell targetapplicationno2 = empDataRow.createCell(15);
			XSSFCell targetcontractno2 = empDataRow.createCell(16);
			XSSFCell amountfortransfer2 = empDataRow.createCell(17);
			XSSFCell targetapplicationno3 = empDataRow.createCell(18);
			XSSFCell targetcontractno3 = empDataRow.createCell(19);
			XSSFCell amountfortransfer3 = empDataRow.createCell(20);
			XSSFCell targetpolicyholdername = empDataRow.createCell(21);
			XSSFCell approver = empDataRow.createCell(22);
			XSSFCell approver2 = empDataRow.createCell(23);
			XSSFCell approverDNPRenewal = empDataRow.createCell(24);
			XSSFCell createdby = empDataRow.createCell(25);
			XSSFCell createddate = empDataRow.createCell(26);
			XSSFCell approver1selected = empDataRow.createCell(27);
			XSSFCell approver2selected = empDataRow.createCell(28);
			XSSFCell stateheadapprover = empDataRow.createCell(29);
			XSSFCell dnpapprover = empDataRow.createCell(30);
			XSSFCell approvalcheckstatus = empDataRow.createCell(31);
			XSSFCell approvalrequiredreason = empDataRow.createCell(32);
			XSSFCell approvercheckeddate = empDataRow.createCell(33);
			XSSFCell approvercheckeduser = empDataRow.createCell(34);
			XSSFCell holdflag = empDataRow.createCell(35);
			XSSFCell holdreason = empDataRow.createCell(36);
			XSSFCell holdcallid = empDataRow.createCell(37);
			XSSFCell holdownership = empDataRow.createCell(38);
			XSSFCell holddepartmentname = empDataRow.createCell(39);
			XSSFCell namematchtatus = empDataRow.createCell(40);
			XSSFCell currentstatus = empDataRow.createCell(41);
			XSSFCell namemismatchreason = empDataRow.createCell(42);
			XSSFCell tofdonedate = empDataRow.createCell(43);
			XSSFCell tofdoneuser = empDataRow.createCell(44);
			XSSFCell glcode = empDataRow.createCell(45);
			XSSFCell userselectedglcode = empDataRow.createCell(46);
			XSSFCell managerqueuestatus = empDataRow.createCell(47);
			XSSFCell discrepancy = empDataRow.createCell(48);
			XSSFCell transactionno = empDataRow.createCell(49);
			XSSFCell prnno = empDataRow.createCell(50);
			XSSFCell namecheckuser = empDataRow.createCell(51);
			XSSFCell approvercheckuser = empDataRow.createCell(52);
			XSSFCell discuser = empDataRow.createCell(53);
			XSSFCell assigneeuser = empDataRow.createCell(54);
			XSSFCell mwpauser = empDataRow.createCell(55);
			XSSFCell managerqueueuser = empDataRow.createCell(56);

			
		



			callid.setCellValue(transactionList.get(row - 1).getCallid());
			calltype.setCellValue(transactionList.get(row - 1).getCalltype());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			recvddate.setCellValue(transactionList.get(row - 1).getRecvddate());
			assignee.setCellValue(transactionList.get(row - 1).getAssignee());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			policystatus.setCellValue(transactionList.get(row - 1).getPolicystatus());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			sourcepolicyholdername.setCellValue(transactionList.get(row - 1).getSourcepolicyholdername());
			clientId.setCellValue(transactionList.get(row - 1).getClientId());

			targetclientid.setCellValue(transactionList.get(row - 1).getTargetclientid());
			amountfortransfer1.setCellValue(transactionList.get(row - 1).getAmountfortransfer1());
			targetapplicationno2.setCellValue(transactionList.get(row - 1).getTargetapplicationno2());
			targetcontractno2.setCellValue(transactionList.get(row - 1).getTargetcontractno2());
			amountfortransfer2.setCellValue(transactionList.get(row - 1).getAmountfortransfer2());
			targetapplicationno3.setCellValue(transactionList.get(row - 1).getTargetapplicationno3());
			targetcontractno3.setCellValue(transactionList.get(row - 1).getTargetcontractno3());
			amountfortransfer3.setCellValue(transactionList.get(row - 1).getAmountfortransfer3());
			targetpolicyholdername.setCellValue(transactionList.get(row - 1).getTargetpolicyholdername());
			approver.setCellValue(transactionList.get(row - 1).getApprover());
			approver2.setCellValue(transactionList.get(row - 1).getApprover2());
			approverDNPRenewal.setCellValue(transactionList.get(row - 1).getApproverDNPRenewal());
			createdby.setCellValue(transactionList.get(row - 1).getCreatedby());
			createddate.setCellValue(transactionList.get(row - 1).getCreateddate());
			approver1selected.setCellValue(transactionList.get(row - 1).getApprover1selected());
			approver2selected.setCellValue(transactionList.get(row - 1).getApprover2selected());
			stateheadapprover.setCellValue(transactionList.get(row - 1).getStateheadapprover());
			dnpapprover.setCellValue(transactionList.get(row - 1).getDnpapprover());
			approvalcheckstatus.setCellValue(transactionList.get(row - 1).getApprovalcheckstatus());
			approvalrequiredreason.setCellValue(transactionList.get(row - 1).getApprovalrequiredreason());
			approvercheckeddate.setCellValue(transactionList.get(row - 1).getApprovercheckeddate());
			approvercheckeduser.setCellValue(transactionList.get(row - 1).getApprovercheckeduser());
			holdflag.setCellValue(transactionList.get(row - 1).getHoldflag());
			holdreason.setCellValue(transactionList.get(row - 1).getHoldreason());
			holdcallid.setCellValue(transactionList.get(row - 1).getHoldcallid());
			holdownership.setCellValue(transactionList.get(row - 1).getHoldownership());
			holddepartmentname.setCellValue(transactionList.get(row - 1).getHolddepartmentname());
			namematchtatus.setCellValue(transactionList.get(row - 1).getNamematchtatus());
			currentstatus.setCellValue(transactionList.get(row - 1).getCurrentstatus());
			namemismatchreason.setCellValue(transactionList.get(row - 1).getNamemismatchreason());
			tofdonedate.setCellValue(transactionList.get(row - 1).getTofdonedate());
			tofdoneuser.setCellValue(transactionList.get(row - 1).getTofdoneuser());
			glcode.setCellValue(transactionList.get(row - 1).getGlcode());
			userselectedglcode.setCellValue(transactionList.get(row - 1).getUserselectedglcode());
			managerqueuestatus.setCellValue(transactionList.get(row - 1).getManagerqueuestatus());
			discrepancy.setCellValue(transactionList.get(row - 1).getDiscrepancy());
			transactionno.setCellValue(transactionList.get(row - 1).getTransactionno());
			prnno.setCellValue(transactionList.get(row - 1).getPrnno());
			namecheckuser.setCellValue(transactionList.get(row - 1).getNamecheckuser());
			approvercheckuser.setCellValue(transactionList.get(row - 1).getApprovercheckuser());
			discuser.setCellValue(transactionList.get(row - 1).getDiscuser());
			assigneeuser.setCellValue(transactionList.get(row - 1).getAssigneeuser());
			mwpauser.setCellValue(transactionList.get(row - 1).getMwpauser());
			managerqueueuser.setCellValue(transactionList.get(row - 1).getManagerqueueuser());


			callid.setCellStyle(style);
			calltype.setCellStyle(style);
			subtype.setCellStyle(style);
			callsource.setCellStyle(style);
			recvddate.setCellStyle(style);
			assignee.setCellStyle(style);
			location1.setCellStyle(style);
			policyno.setCellStyle(style);
			policystatus.setCellStyle(style);
			applicationno.setCellStyle(style);
			amount.setCellStyle(style);
			sourcepolicyholdername.setCellStyle(style);
			clientId.setCellStyle(style);
			targetclientid.setCellStyle(style);
			amountfortransfer1.setCellStyle(style);
			targetapplicationno2.setCellStyle(style);
			targetcontractno2.setCellStyle(style);
			amountfortransfer2.setCellStyle(style);
			targetapplicationno3.setCellStyle(style);
			targetcontractno3.setCellStyle(style);
			amountfortransfer3.setCellStyle(style);
			targetpolicyholdername.setCellStyle(style);
			approver.setCellStyle(style);
			approver2.setCellStyle(style);
			approverDNPRenewal.setCellStyle(style);
			createdby.setCellStyle(style);
			createddate.setCellStyle(style);
			approver1selected.setCellStyle(style);
			approver2selected.setCellStyle(style);
			stateheadapprover.setCellStyle(style);
			dnpapprover.setCellStyle(style);
			approvalcheckstatus.setCellStyle(style);
			approvalrequiredreason.setCellStyle(style);
			approvercheckeddate.setCellStyle(style);
			approvercheckeduser.setCellStyle(style);
			holdflag.setCellStyle(style);
			holdreason.setCellStyle(style);
			holdcallid.setCellStyle(style);
			holdownership.setCellStyle(style);
			holddepartmentname.setCellStyle(style);
			namematchtatus.setCellStyle(style);
			currentstatus.setCellStyle(style);
			namemismatchreason.setCellStyle(style);
			tofdonedate.setCellStyle(style);
			tofdoneuser.setCellStyle(style);
			glcode.setCellStyle(style);
			userselectedglcode.setCellStyle(style);
			managerqueuestatus.setCellStyle(style);
			discrepancy.setCellStyle(style);
			transactionno.setCellStyle(style);
			prnno.setCellStyle(style);
			namecheckuser.setCellStyle(style);
			approvercheckuser.setCellStyle(style);
			discuser.setCellStyle(style);
			assigneeuser.setCellStyle(style);
			mwpauser.setCellStyle(style);
			managerqueueuser.setCellStyle(style);

			
		}

		XSSFRow rowHeader1 = sheet1.createRow(0);
		XSSFCell headerCell11 = rowHeader1.createCell(0);
		XSSFCell headerCell22 = rowHeader1.createCell(1);
		XSSFCell headerCell33 = rowHeader1.createCell(2);
		XSSFCell headerCell44 = rowHeader1.createCell(3);
		XSSFCell headerCell55 = rowHeader1.createCell(4);
		XSSFCell headerCell66 = rowHeader1.createCell(5);
		XSSFCell headerCell77 = rowHeader1.createCell(6);
		XSSFCell headerCell88 = rowHeader1.createCell(7);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);
		// font.setBold(true);

		DataFormat fmt3 = workbook.createDataFormat();
		CellStyle cellStyle1 = workbook.createCellStyle();
		cellStyle1.setDataFormat(fmt3.getFormat("@"));

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt3.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell11.setCellValue("Callid");
		headerCell11.setCellStyle(style1);

		headerCell22.setCellValue("Policyno");
		headerCell22.setCellStyle(style1);

		headerCell33.setCellValue("Policy Name");
		headerCell33.setCellStyle(style1);

		headerCell44.setCellValue("Target No");
		headerCell44.setCellStyle(style1);

		headerCell55.setCellValue("Application Name");
		headerCell55.setCellStyle(style1);

		headerCell66.setCellValue("Remark");
		headerCell66.setCellStyle(style1);

		headerCell77.setCellValue("Approval Name");
		headerCell77.setCellStyle(style1);

		headerCell88.setCellValue("Approver Remark");
		headerCell88.setCellStyle(style1);

		List<NameMatchReport> transactionList1 = tofexportservice.tofnamematchoutput(startdate, enddate);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet1.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell policyname = empDataRow.createCell(2);
			XSSFCell targetno = empDataRow.createCell(3);
			XSSFCell applicationname = empDataRow.createCell(4);
			XSSFCell remark = empDataRow.createCell(5);
			XSSFCell approvalname = empDataRow.createCell(6);
			XSSFCell approverremark = empDataRow.createCell(7);

		
			callid.setCellValue(transactionList1.get(row - 1).getCallid());
			policyno.setCellValue(transactionList1.get(row - 1).getPolicyno());
			policyname.setCellValue(transactionList1.get(row - 1).getPolicyname());
			targetno.setCellValue(transactionList1.get(row - 1).getTargetno());
			applicationname.setCellValue(transactionList1.get(row - 1).getApplicationname());
			remark.setCellValue(transactionList1.get(row - 1).getRemark());
			approvalname.setCellValue(transactionList1.get(row - 1).getApprovalname());
			approverremark.setCellValue(transactionList1.get(row - 1).getApproverremark());
			
			callid.setCellStyle(style);
			policyno.setCellStyle(style);
			policyname.setCellStyle(style);
			targetno.setCellStyle(style);
			applicationname.setCellStyle(style);
			remark.setCellStyle(style);
			approvalname.setCellStyle(style);
			approverremark.setCellStyle(style);
			
		}
		
		
		XSSFRow rowHeader2 = sheet2.createRow(0);
		XSSFCell headerCell111 = rowHeader2.createCell(0);
		XSSFCell headerCell222 = rowHeader2.createCell(1);
		XSSFCell headerCell333 = rowHeader2.createCell(2);
		XSSFCell headerCell444 = rowHeader2.createCell(3);
		XSSFCell headerCell555 = rowHeader2.createCell(4);
		XSSFCell headerCell666 = rowHeader2.createCell(5);
		XSSFCell headerCell777 = rowHeader2.createCell(6);
		XSSFCell headerCell888 = rowHeader2.createCell(7);

		XSSFFont font12 = workbook.createFont();
		font12.setFontName("Calibri");
		font12.setFontHeightInPoints((short) 11);
		// font.setBold(true);

		DataFormat fmt4 = workbook.createDataFormat();
		CellStyle cellStyle2 = workbook.createCellStyle();
		cellStyle2.setDataFormat(fmt4.getFormat("@"));

		XSSFCellStyle style2 = workbook.createCellStyle();
		style2.setFont(font);
		style2.setDataFormat(fmt4.getFormat("@"));
		style2.setBorderTop(BorderStyle.THIN);
		style2.setBorderBottom(BorderStyle.THIN);
		style2.setBorderRight(BorderStyle.THIN);
		style2.setBorderLeft(BorderStyle.THIN);

		headerCell111.setCellValue("Callid");
		headerCell111.setCellStyle(style1);

		headerCell222.setCellValue("Policyno");
		headerCell222.setCellStyle(style1);

		headerCell333.setCellValue("Policy Name");
		headerCell333.setCellStyle(style1);

		headerCell444.setCellValue("Target No");
		headerCell444.setCellStyle(style1);

		headerCell555.setCellValue("Application Name");
		headerCell555.setCellStyle(style1);

		headerCell666.setCellValue("Remark");
		headerCell666.setCellStyle(style1);

		headerCell777.setCellValue("Approval Name");
		headerCell777.setCellStyle(style1);

		headerCell888.setCellValue("Approver Remark");
		headerCell888.setCellStyle(style1);

		List<NameMismatchReport> transactionList2 = tofexportservice.tofnamemismatchoutput(startdate, enddate);
		for (int row = 1; row <= transactionList2.size(); row++) {
			XSSFRow empDataRow = sheet2.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell policyno = empDataRow.createCell(1);
			XSSFCell policyname = empDataRow.createCell(2);
			XSSFCell targetno = empDataRow.createCell(3);
			XSSFCell applicationname = empDataRow.createCell(4);
			XSSFCell remark = empDataRow.createCell(5);
			XSSFCell approvalname = empDataRow.createCell(6);
			XSSFCell approverremark = empDataRow.createCell(7);

		
			callid.setCellValue(transactionList2.get(row - 1).getCallid());
			policyno.setCellValue(transactionList2.get(row - 1).getPolicyno());
			policyname.setCellValue(transactionList2.get(row - 1).getPolicyname());
			targetno.setCellValue(transactionList2.get(row - 1).getTargetno());
			applicationname.setCellValue(transactionList2.get(row - 1).getApplicationname());
			remark.setCellValue(transactionList2.get(row - 1).getRemark());
			approvalname.setCellValue(transactionList2.get(row - 1).getApprovalname());
			approverremark.setCellValue(transactionList2.get(row - 1).getApproverremark());
			
			callid.setCellStyle(style);
			policyno.setCellStyle(style);
			policyname.setCellStyle(style);
			targetno.setCellStyle(style);
			applicationname.setCellStyle(style);
			remark.setCellStyle(style);
			approvalname.setCellStyle(style);
			approverremark.setCellStyle(style);
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/Payout/TOF Export/TOF Output/TOF Output " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Payout/TOF Export/TOF Output/TOF Output " + today + ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
