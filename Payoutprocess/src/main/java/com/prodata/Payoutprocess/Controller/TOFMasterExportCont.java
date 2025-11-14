package com.prodata.Payoutprocess.Controller;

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
import org.apache.poi.ss.usermodel.IndexedColors;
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
import com.prodata.Payoutprocess.model.TioReportModel;
import com.prodata.Payoutprocess.model.TofModel;

@Service
public class TOFMasterExportCont implements Exportprocess {

	@Autowired
	TOFExportService tofexportservice;
	
	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate) throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		
		
		XSSFSheet sheet = workbook.createSheet("Report 1");
		XSSFRow rowHeader1 = sheet.createRow(0);
		XSSFCell headerCell25 = rowHeader1.createCell(0);
		XSSFCell headerCell26 = rowHeader1.createCell(1);
		XSSFCell headerCell27 = rowHeader1.createCell(2);
		XSSFCell headerCell28 = rowHeader1.createCell(3);
		XSSFCell headerCell29 = rowHeader1.createCell(4);
		XSSFCell headerCell30 = rowHeader1.createCell(5);
		XSSFCell headerCell31 = rowHeader1.createCell(6);
		XSSFCell headerCell32 = rowHeader1.createCell(7);
		XSSFCell headerCell33 = rowHeader1.createCell(8);
		XSSFCell headerCell34 = rowHeader1.createCell(9);
		XSSFCell headerCell35 = rowHeader1.createCell(10);
		XSSFCell headerCell36 = rowHeader1.createCell(11);
		XSSFCell headerCell37 = rowHeader1.createCell(12);
		XSSFCell headerCell38 = rowHeader1.createCell(13);
		XSSFCell headerCell39 = rowHeader1.createCell(14);
		XSSFCell headerCell40 = rowHeader1.createCell(15);
		XSSFCell headerCell41 = rowHeader1.createCell(16);
		XSSFCell headerCell42 = rowHeader1.createCell(17);
		XSSFCell headerCell43 = rowHeader1.createCell(18);
		XSSFCell headerCell44 = rowHeader1.createCell(19);
		XSSFCell headerCell45 = rowHeader1.createCell(20);
		XSSFCell headerCell46 = rowHeader1.createCell(21);
		XSSFCell headerCell47 = rowHeader1.createCell(22);
		XSSFCell headerCell48 = rowHeader1.createCell(23);
		XSSFCell headerCell49 = rowHeader1.createCell(24);
		XSSFCell headerCell50 = rowHeader1.createCell(25);
		XSSFCell headerCell51 = rowHeader1.createCell(26);
		XSSFCell headerCell52 = rowHeader1.createCell(27);
		XSSFCell headerCell53 = rowHeader1.createCell(28);
		XSSFCell headerCell54 = rowHeader1.createCell(29);
		XSSFCell headerCell55 = rowHeader1.createCell(30);
		XSSFCell headerCell56 = rowHeader1.createCell(31);
		XSSFCell headerCell57 = rowHeader1.createCell(32);
		XSSFCell headerCell58 = rowHeader1.createCell(33);
		XSSFCell headerCell59 = rowHeader1.createCell(34);
		XSSFCell headerCell60 = rowHeader1.createCell(35);
		XSSFCell headerCell61 = rowHeader1.createCell(36);
		XSSFCell headerCell62 = rowHeader1.createCell(37);
		XSSFCell headerCell63 = rowHeader1.createCell(38);
		XSSFCell headerCell64 = rowHeader1.createCell(39);
		XSSFCell headerCell65 = rowHeader1.createCell(40);
		XSSFCell headerCell66 = rowHeader1.createCell(41);
		XSSFCell headerCell67 = rowHeader1.createCell(42);
		XSSFCell headerCell68 = rowHeader1.createCell(43);
		XSSFCell headerCell69 = rowHeader1.createCell(44);
		XSSFCell headerCell70 = rowHeader1.createCell(45);
		XSSFCell headerCell71 = rowHeader1.createCell(46);
		XSSFCell headerCell72 = rowHeader1.createCell(47);
		XSSFCell headerCell73 = rowHeader1.createCell(48);
		XSSFCell headerCell74 = rowHeader1.createCell(49);
		XSSFCell headerCell75 = rowHeader1.createCell(50);
		XSSFCell headerCell76 = rowHeader1.createCell(51);
		XSSFCell headerCell77 = rowHeader1.createCell(52);
		XSSFCell headerCell78 = rowHeader1.createCell(53);
		XSSFCell headerCell79 = rowHeader1.createCell(54);
		XSSFCell headerCell80 = rowHeader1.createCell(55);
		XSSFCell headerCell81 = rowHeader1.createCell(56);
		XSSFCell headerCell82 = rowHeader1.createCell(57);
		XSSFCell headerCell83 = rowHeader1.createCell(58);
		XSSFCell headerCell84 = rowHeader1.createCell(59);
		XSSFCell headerCell85 = rowHeader1.createCell(60);
		XSSFCell headerCell86 = rowHeader1.createCell(61);
		XSSFCell headerCell87 = rowHeader1.createCell(62);
		XSSFCell headerCell88 = rowHeader1.createCell(63);
		XSSFCell headerCell89 = rowHeader1.createCell(64);
		XSSFCell headerCell90 = rowHeader1.createCell(65);
		XSSFCell headerCell91 = rowHeader1.createCell(66);
		XSSFCell headerCell92 = rowHeader1.createCell(67);
		XSSFCell headerCell93 = rowHeader1.createCell(68);
		XSSFCell headerCell94 = rowHeader1.createCell(69);
		XSSFCell headerCell95 = rowHeader1.createCell(70);
		XSSFCell headerCell96 = rowHeader1.createCell(71);
		XSSFCell headerCell97 = rowHeader1.createCell(72);
		XSSFCell headerCell98 = rowHeader1.createCell(73);
		XSSFCell headerCell99 = rowHeader1.createCell(74);
		XSSFCell headerCell100 = rowHeader1.createCell(75);
		XSSFCell headerCell101 = rowHeader1.createCell(76);
		XSSFCell headerCell102 = rowHeader1.createCell(77);
		XSSFCell headerCell103 = rowHeader1.createCell(78);
		XSSFCell headerCell104 = rowHeader1.createCell(79);
		XSSFCell headerCell105 = rowHeader1.createCell(80);




		XSSFFont font10 = workbook.createFont();
		font10.setFontName("Mulish SemiBold");
		font10.setFontHeightInPoints((short) 11);
		font10.setBold(false);

		XSSFFont font11 = workbook.createFont();
		font11.setFontName("Mulish SemiBold");
		font11.setColor(IndexedColors.WHITE.getIndex());
		font11.setBold(true);
		font11.setFontHeightInPoints((short) 11);

//		DataFormat fmt5 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt5.getFormat("@"));

		XSSFCellStyle style10 = workbook.createCellStyle();
		style10.setFont(font11);
//		style10.setDataFormat(fmt5.getFormat("@"));
		style10.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style10.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style10.setBorderTop(BorderStyle.THIN);
		style10.setBorderBottom(BorderStyle.THIN);
		style10.setBorderRight(BorderStyle.THIN);
		style10.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style11 = workbook.createCellStyle();
		style11.setFont(font10);
//		style11.setDataFormat(fmt5.getFormat("@"));
		style11.setBorderTop(BorderStyle.THIN);
		style11.setBorderBottom(BorderStyle.THIN);
		style11.setBorderRight(BorderStyle.THIN);
		style11.setBorderLeft(BorderStyle.THIN);

		headerCell25.setCellValue("Callid");
		headerCell25.setCellStyle(style10);

		headerCell26.setCellValue("Dateassign");
		headerCell26.setCellStyle(style10);

		headerCell27.setCellValue("Assignedby");
		headerCell27.setCellStyle(style10);

		headerCell28.setCellValue("Assignee");
		headerCell28.setCellStyle(style10);

		headerCell29.setCellValue("Calltype");
		headerCell29.setCellStyle(style10);

		headerCell30.setCellValue("Subtype");
		headerCell30.setCellStyle(style10);

		headerCell31.setCellValue("Tracker");
		headerCell31.setCellStyle(style10);

		headerCell32.setCellValue("Callsource");
		headerCell32.setCellStyle(style10);

		headerCell33.setCellValue("Callsourceref");
		headerCell33.setCellStyle(style10);

		headerCell34.setCellValue("Committat");
		headerCell34.setCellStyle(style10);

		headerCell35.setCellValue("Callcategory");
		headerCell35.setCellStyle(style10);

		headerCell36.setCellValue("Recvddate");
		headerCell36.setCellStyle(style10);

		headerCell37.setCellValue("Owner");
		headerCell37.setCellStyle(style10);

		headerCell38.setCellValue("Subset.Hni");
		headerCell38.setCellStyle(style10);

		headerCell39.setCellValue("Policyno");
		headerCell39.setCellStyle(style10);

		headerCell40.setCellValue("Applicationno");
		headerCell40.setCellStyle(style10);

		headerCell41.setCellValue("Closereason");
		headerCell41.setCellStyle(style10);

		headerCell42.setCellValue("Advisorname");
		headerCell42.setCellStyle(style10);

		headerCell43.setCellValue("Smname");
		headerCell43.setCellStyle(style10);

		headerCell44.setCellValue("Calldesc");
		headerCell44.setCellStyle(style10);

		headerCell45.setCellValue("Location1");
		headerCell45.setCellStyle(style10);

		headerCell46.setCellValue("Blackliststatus");
		headerCell46.setCellStyle(style10);

		headerCell47.setCellValue("Tatdate");
		headerCell47.setCellStyle(style10);

		headerCell48.setCellValue("Accmgr");
		headerCell48.setCellStyle(style10);

		headerCell49.setCellValue("Desc1");
		headerCell49.setCellStyle(style10);

		headerCell50.setCellValue("Groupname");
		headerCell50.setCellStyle(style10);

		headerCell51.setCellValue("Subgroup");
		headerCell51.setCellStyle(style10);

		headerCell52.setCellValue("Strfield2");
		headerCell52.setCellStyle(style10);

		headerCell53.setCellValue("Areacode");
		headerCell53.setCellStyle(style10);

		headerCell54.setCellValue("Nri");
		headerCell54.setCellStyle(style10);

		headerCell55.setCellValue("Agenttype");
		headerCell55.setCellStyle(style10);

		headerCell56.setCellValue("Srcappno");
		headerCell56.setCellStyle(style10);

		headerCell57.setCellValue("Srccntno");
		headerCell57.setCellStyle(style10);

		headerCell58.setCellValue("Target application no1");
		headerCell58.setCellStyle(style10);

		headerCell59.setCellValue("Target contract no1");
		headerCell59.setCellStyle(style10);

		headerCell60.setCellValue("Amount for transfer1");
		headerCell60.setCellStyle(style10);

		headerCell61.setCellValue("Target application no2");
		headerCell61.setCellStyle(style10);

		headerCell62.setCellValue("Target contract no2");
		headerCell62.setCellStyle(style10);

		headerCell63.setCellValue("Amount for transfer2");
		headerCell63.setCellStyle(style10);

		headerCell64.setCellValue("Target application no3");
		headerCell64.setCellStyle(style10);

		headerCell65.setCellValue("Target contract no3");
		headerCell65.setCellStyle(style10);

		headerCell66.setCellValue("Amount for transfer3");
		headerCell66.setCellStyle(style10);

		headerCell67.setCellValue("Amount for excess refund");
		headerCell67.setCellStyle(style10);

		headerCell68.setCellValue("Chqno");
		headerCell68.setCellStyle(style10);

		headerCell69.setCellValue("Amount");
		headerCell69.setCellStyle(style10);

		headerCell70.setCellValue("Cheque defaced");
		headerCell70.setCellStyle(style10);

		headerCell71.setCellValue("Agentid");
		headerCell71.setCellStyle(style10);

		headerCell72.setCellValue("Prod Desc");
		headerCell72.setCellStyle(style10);

		headerCell73.setCellValue("Dbo Custmaster.Hni");
		headerCell73.setCellStyle(style10);

		headerCell74.setCellValue("Vipindicator");
		headerCell74.setCellStyle(style10);

		headerCell75.setCellValue("Firstname");
		headerCell75.setCellStyle(style10);

		headerCell76.setCellValue("Lastname");
		headerCell76.setCellStyle(style10);

		headerCell77.setCellValue("Status");
		headerCell77.setCellStyle(style10);

		headerCell78.setCellValue("Source of Business");
		headerCell78.setCellStyle(style10);

		headerCell79.setCellValue("Date of Death");
		headerCell79.setCellStyle(style10);

		headerCell80.setCellValue("Assignee Tag");
		headerCell80.setCellStyle(style10);

		headerCell81.setCellValue("Product 1");
		headerCell81.setCellStyle(style10);

		headerCell82.setCellValue("Rainvest Tag");
		headerCell82.setCellStyle(style10);

		headerCell83.setCellValue("Product 2");
		headerCell83.setCellStyle(style10);

		headerCell84.setCellValue("S2S Propensity");
		headerCell84.setCellStyle(style10);

		headerCell85.setCellValue("DNP Indi");
		headerCell85.setCellStyle(style10);

		headerCell86.setCellValue("BranchCode");
		headerCell86.setCellStyle(style10);

		headerCell87.setCellValue("Channel1");
		headerCell87.setCellStyle(style10);

		headerCell88.setCellValue("Channel10");
		headerCell88.setCellStyle(style10);

		headerCell89.setCellValue("Channel9");
		headerCell89.setCellStyle(style10);

		headerCell90.setCellValue("Channel13");
		headerCell90.setCellStyle(style10);

		headerCell91.setCellValue("Channel");
		headerCell91.setCellStyle(style10);

		headerCell92.setCellValue("Target Channel 10");
		headerCell92.setCellStyle(style10);

		headerCell93.setCellValue("Target Channel 10 Final");
		headerCell93.setCellStyle(style10);

		headerCell94.setCellValue("Target Channel13");
		headerCell94.setCellStyle(style10);

		headerCell95.setCellValue("Target Channel 13 Final");
		headerCell95.setCellStyle(style10);

		headerCell96.setCellValue("Target Structure");
		headerCell96.setCellStyle(style10);

		headerCell97.setCellValue("Target Product Category Final");
		headerCell97.setCellStyle(style10);

		headerCell98.setCellValue("Sales Zone");
		headerCell98.setCellStyle(style10);

		headerCell99.setCellValue("Sales State");
		headerCell99.setCellStyle(style10);

		headerCell100.setCellValue("Approver");
		headerCell100.setCellStyle(style10);

		headerCell101.setCellValue("Approver 2");
		headerCell101.setCellStyle(style10);

		headerCell102.setCellValue("Approver DNP Renewal");
		headerCell102.setCellStyle(style10);

		headerCell103.setCellValue("FV");
		headerCell103.setCellStyle(style10);

		headerCell104.setCellValue("SV");
		headerCell104.setCellStyle(style10);


		List<TioReportModel> transactionList1 = tofexportservice.toftioExport(startdate, enddate);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell dateassign = empDataRow.createCell(1);
			XSSFCell assignedby = empDataRow.createCell(2);
			XSSFCell assignee = empDataRow.createCell(3);
			XSSFCell calltype = empDataRow.createCell(4);
			XSSFCell subtype = empDataRow.createCell(5);
			XSSFCell tracker = empDataRow.createCell(6);
			XSSFCell callsource = empDataRow.createCell(7);
			XSSFCell callsourceref = empDataRow.createCell(8);
			XSSFCell committat = empDataRow.createCell(9);
			XSSFCell callcategory = empDataRow.createCell(10);
			XSSFCell recvddate = empDataRow.createCell(11);
			XSSFCell owner = empDataRow.createCell(12);
			XSSFCell subsetHni = empDataRow.createCell(13);
			XSSFCell policyno = empDataRow.createCell(14);
			XSSFCell applicationno = empDataRow.createCell(15);
			XSSFCell closereason = empDataRow.createCell(16);
			XSSFCell advisorname = empDataRow.createCell(17);
			XSSFCell smname = empDataRow.createCell(18);
			XSSFCell calldesc = empDataRow.createCell(19);
			XSSFCell location1 = empDataRow.createCell(20);
			XSSFCell blackliststatus = empDataRow.createCell(21);
			XSSFCell tatdate = empDataRow.createCell(22);
			XSSFCell accmgr = empDataRow.createCell(23);
			XSSFCell desc1 = empDataRow.createCell(24);
			XSSFCell groupname = empDataRow.createCell(25);
			XSSFCell subgroup = empDataRow.createCell(26);
			XSSFCell strfield2 = empDataRow.createCell(27);
			XSSFCell areacode = empDataRow.createCell(28);
			XSSFCell nri = empDataRow.createCell(29);
			XSSFCell agenttype = empDataRow.createCell(30);
			XSSFCell srcappno = empDataRow.createCell(31);
			XSSFCell srccntno = empDataRow.createCell(32);
			XSSFCell targetApplicationNo1 = empDataRow.createCell(33);
			XSSFCell targetContractNo1 = empDataRow.createCell(34);
			XSSFCell amountForTransfer1 = empDataRow.createCell(35);
			XSSFCell targetApplicationNo2 = empDataRow.createCell(36);
			XSSFCell targetContractNo2 = empDataRow.createCell(37);
			XSSFCell amountForTransfer2 = empDataRow.createCell(38);
			XSSFCell targetApplicationNo3 = empDataRow.createCell(39);
			XSSFCell targetContractNo3 = empDataRow.createCell(40);
			XSSFCell amountForTransfer3 = empDataRow.createCell(41);
			XSSFCell amountForExcessRefund = empDataRow.createCell(42);
			XSSFCell chqno = empDataRow.createCell(43);
			XSSFCell amount = empDataRow.createCell(44);
			XSSFCell chequeDefaced = empDataRow.createCell(45);
			XSSFCell agentid = empDataRow.createCell(46);
			XSSFCell prodDesc = empDataRow.createCell(47);
			XSSFCell dboCustmasterHni = empDataRow.createCell(48);
			XSSFCell vipindicator = empDataRow.createCell(49);
			XSSFCell firstname = empDataRow.createCell(50);
			XSSFCell lastname = empDataRow.createCell(51);
			XSSFCell status = empDataRow.createCell(52);
			XSSFCell sourceOfBusiness = empDataRow.createCell(53);
			XSSFCell dateOfDeath = empDataRow.createCell(54);
			XSSFCell assigneeTag = empDataRow.createCell(55);
			XSSFCell product1 = empDataRow.createCell(56);
			XSSFCell rainvestTag = empDataRow.createCell(57);
			XSSFCell product2 = empDataRow.createCell(58);
			XSSFCell s2sPropensity = empDataRow.createCell(59);
			XSSFCell dnpIndi = empDataRow.createCell(60);
			XSSFCell branchCode = empDataRow.createCell(61);
			XSSFCell channel1 = empDataRow.createCell(62);
			XSSFCell channel10 = empDataRow.createCell(63);
			XSSFCell channel9 = empDataRow.createCell(64);
			XSSFCell channel13 = empDataRow.createCell(65);
			XSSFCell channel = empDataRow.createCell(66);
			XSSFCell targetChannel10 = empDataRow.createCell(67);
			XSSFCell targetChannel10Final = empDataRow.createCell(68);
			XSSFCell targetChannel13 = empDataRow.createCell(69);
			XSSFCell targetChannel13Final = empDataRow.createCell(70);
			XSSFCell targetStructure = empDataRow.createCell(71);
			XSSFCell targetProductCategoryFinal = empDataRow.createCell(72);
			XSSFCell salesZone = empDataRow.createCell(73);
			XSSFCell salesState = empDataRow.createCell(74);
			XSSFCell approver = empDataRow.createCell(75);
			XSSFCell approver2 = empDataRow.createCell(76);
			XSSFCell approverDNPRenewal = empDataRow.createCell(77);
			XSSFCell fv = empDataRow.createCell(78);
			XSSFCell sv = empDataRow.createCell(79);

		

			callid.setCellValue(transactionList1.get(row - 1).getCallId());
			dateassign.setCellValue(transactionList1.get(row - 1).getDateAssign());
			assignedby.setCellValue(transactionList1.get(row - 1).getAssignedBy());
			assignee.setCellValue(transactionList1.get(row - 1).getAssignee());
			calltype.setCellValue(transactionList1.get(row - 1).getCallType());
			subtype.setCellValue(transactionList1.get(row - 1).getSubtype());
			tracker.setCellValue(transactionList1.get(row - 1).getTracker());
			callsource.setCellValue(transactionList1.get(row - 1).getCallSource());
			callsourceref.setCellValue(transactionList1.get(row - 1).getCallSourceRef());
			committat.setCellValue(transactionList1.get(row - 1).getCommitTat());
			callcategory.setCellValue(transactionList1.get(row - 1).getCallCategory());
			recvddate.setCellValue(transactionList1.get(row - 1).getRecvDDate());
			owner.setCellValue(transactionList1.get(row - 1).getOwner());
			subsetHni.setCellValue(transactionList1.get(row - 1).getSubsetHni());
			policyno.setCellValue(transactionList1.get(row - 1).getPolicyNo());
			applicationno.setCellValue(transactionList1.get(row - 1).getApplicationNo());
			closereason.setCellValue(transactionList1.get(row - 1).getCloseReason());
			advisorname.setCellValue(transactionList1.get(row - 1).getAdvisorName());
			smname.setCellValue(transactionList1.get(row - 1).getSmName());
			calldesc.setCellValue(transactionList1.get(row - 1).getCallDesc());
			location1.setCellValue(transactionList1.get(row - 1).getLocation1());
			blackliststatus.setCellValue(transactionList1.get(row - 1).getBlacklistStatus());
			tatdate.setCellValue(transactionList1.get(row - 1).getTatDate());
			accmgr.setCellValue(transactionList1.get(row - 1).getAccMgr());
			desc1.setCellValue(transactionList1.get(row - 1).getDesc1());
			groupname.setCellValue(transactionList1.get(row - 1).getGroupName());
			subgroup.setCellValue(transactionList1.get(row - 1).getSubGroup());
			strfield2.setCellValue(transactionList1.get(row - 1).getStrField2());
			areacode.setCellValue(transactionList1.get(row - 1).getAreaCode());
			nri.setCellValue(transactionList1.get(row - 1).getNri());
			agenttype.setCellValue(transactionList1.get(row - 1).getAgentType());
			srcappno.setCellValue(transactionList1.get(row - 1).getSrcAppNo());
			srccntno.setCellValue(transactionList1.get(row - 1).getSrcCntNo());
			targetApplicationNo1.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo1());
			targetContractNo1.setCellValue(transactionList1.get(row - 1).getTargetContractNo1());
			amountForTransfer1.setCellValue(transactionList1.get(row - 1).getAmountForTransfer1());
			targetApplicationNo2.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo2());
			targetContractNo2.setCellValue(transactionList1.get(row - 1).getTargetContractNo2());
			amountForTransfer2.setCellValue(transactionList1.get(row - 1).getAmountForTransfer2());
			targetApplicationNo3.setCellValue(transactionList1.get(row - 1).getTargetApplicationNo3());
			targetContractNo3.setCellValue(transactionList1.get(row - 1).getTargetContractNo3());
			amountForTransfer3.setCellValue(transactionList1.get(row - 1).getAmountForTransfer3());
			amountForExcessRefund.setCellValue(transactionList1.get(row - 1).getAmountForExcessRefund());
			chqno.setCellValue(transactionList1.get(row - 1).getChqNo());
			amount.setCellValue(transactionList1.get(row - 1).getAmount());
			chequeDefaced.setCellValue(transactionList1.get(row - 1).getChequeDefaced());
			agentid.setCellValue(transactionList1.get(row - 1).getAgentId());
			prodDesc.setCellValue(transactionList1.get(row - 1).getProdDesc());
			dboCustmasterHni.setCellValue(transactionList1.get(row - 1).getDboCustmasterHni());
			vipindicator.setCellValue(transactionList1.get(row - 1).getVipIndicator());
			firstname.setCellValue(transactionList1.get(row - 1).getFirstName());
			lastname.setCellValue(transactionList1.get(row - 1).getLastName());
			status.setCellValue(transactionList1.get(row - 1).getStatus());
			sourceOfBusiness.setCellValue(transactionList1.get(row - 1).getSourceOfBusiness());
			dateOfDeath.setCellValue(transactionList1.get(row - 1).getDateOfDeath());
			assigneeTag.setCellValue(transactionList1.get(row - 1).getAssigneeTag());
			product1.setCellValue(transactionList1.get(row - 1).getProduct1());
			rainvestTag.setCellValue(transactionList1.get(row - 1).getRainvestTag());
			product2.setCellValue(transactionList1.get(row - 1).getProduct2());
			s2sPropensity.setCellValue(transactionList1.get(row - 1).getS2sPropensity());
			dnpIndi.setCellValue(transactionList1.get(row - 1).getDnpIndi());
			branchCode.setCellValue(transactionList1.get(row - 1).getBranchCode());
			channel1.setCellValue(transactionList1.get(row - 1).getChannel1());
			channel10.setCellValue(transactionList1.get(row - 1).getChannel10());
			channel9.setCellValue(transactionList1.get(row - 1).getChannel9());
			channel13.setCellValue(transactionList1.get(row - 1).getChannel13());
			channel.setCellValue(transactionList1.get(row - 1).getChannel());
			targetChannel10.setCellValue(transactionList1.get(row - 1).getTargetChannel10());
			targetChannel10Final.setCellValue(transactionList1.get(row - 1).getTargetChannel10Final());
			targetChannel13.setCellValue(transactionList1.get(row - 1).getTargetChannel13());
			targetChannel13Final.setCellValue(transactionList1.get(row - 1).getTargetChannel13Final());
			targetStructure.setCellValue(transactionList1.get(row - 1).getTargetStructure());
			targetProductCategoryFinal.setCellValue(transactionList1.get(row - 1).getTargetProductCategoryFinal());
			salesZone.setCellValue(transactionList1.get(row - 1).getSalesZone());
			salesState.setCellValue(transactionList1.get(row - 1).getSalesState());
			approver.setCellValue(transactionList1.get(row - 1).getApprover());
			approver2.setCellValue(transactionList1.get(row - 1).getApprover2());
			approverDNPRenewal.setCellValue(transactionList1.get(row - 1).getApproverDnpRenewal());
			fv.setCellValue(transactionList1.get(row - 1).getFv());
			sv.setCellValue(transactionList1.get(row - 1).getSv());


			

			callid.setCellStyle(style11);
			dateassign.setCellStyle(style11);
			assignedby.setCellStyle(style11);
			assignee.setCellStyle(style11);
			calltype.setCellStyle(style11);
			subtype.setCellStyle(style11);
			tracker.setCellStyle(style11);
			callsource.setCellStyle(style11);
			callsourceref.setCellStyle(style11);
			committat.setCellStyle(style11);
			callcategory.setCellStyle(style11);
			recvddate.setCellStyle(style11);
			owner.setCellStyle(style11);
			subsetHni.setCellStyle(style11);
			policyno.setCellStyle(style11);
			applicationno.setCellStyle(style11);
			closereason.setCellStyle(style11);
			advisorname.setCellStyle(style11);
			smname.setCellStyle(style11);
			calldesc.setCellStyle(style11);
			location1.setCellStyle(style11);
			blackliststatus.setCellStyle(style11);
			tatdate.setCellStyle(style11);
			accmgr.setCellStyle(style11);
			desc1.setCellStyle(style11);
			groupname.setCellStyle(style11);
			subgroup.setCellStyle(style11);
			strfield2.setCellStyle(style11);
			areacode.setCellStyle(style11);
			nri.setCellStyle(style11);
			agenttype.setCellStyle(style11);
			srcappno.setCellStyle(style11);
			srccntno.setCellStyle(style11);
			targetApplicationNo1.setCellStyle(style11);
			targetContractNo1.setCellStyle(style11);
			amountForTransfer1.setCellStyle(style11);
			targetApplicationNo2.setCellStyle(style11);
			targetContractNo2.setCellStyle(style11);
			amountForTransfer2.setCellStyle(style11);
			targetApplicationNo3.setCellStyle(style11);
			targetContractNo3.setCellStyle(style11);
			amountForTransfer3.setCellStyle(style11);
			amountForExcessRefund.setCellStyle(style11);
			chqno.setCellStyle(style11);
			amount.setCellStyle(style11);
			chequeDefaced.setCellStyle(style11);
			agentid.setCellStyle(style11);
			prodDesc.setCellStyle(style11);
			dboCustmasterHni.setCellStyle(style11);
			vipindicator.setCellStyle(style11);
			firstname.setCellStyle(style11);
			lastname.setCellStyle(style11);
			status.setCellStyle(style11);
			sourceOfBusiness.setCellStyle(style11);
			dateOfDeath.setCellStyle(style11);
			assigneeTag.setCellStyle(style11);
			product1.setCellStyle(style11);
			rainvestTag.setCellStyle(style11);
			product2.setCellStyle(style11);
			s2sPropensity.setCellStyle(style11);
			dnpIndi.setCellStyle(style11);
			branchCode.setCellStyle(style11);
			channel1.setCellStyle(style11);
			channel10.setCellStyle(style11);
			channel9.setCellStyle(style11);
			channel13.setCellStyle(style11);
			channel.setCellStyle(style11);
			targetChannel10.setCellStyle(style11);
			targetChannel10Final.setCellStyle(style11);
			targetChannel13.setCellStyle(style11);
			targetChannel13Final.setCellStyle(style11);
			targetStructure.setCellStyle(style11);
			targetProductCategoryFinal.setCellStyle(style11);
			salesZone.setCellStyle(style11);
			salesState.setCellStyle(style11);
			approver.setCellStyle(style11);
			approver2.setCellStyle(style11);
			approverDNPRenewal.setCellStyle(style11);
			fv.setCellStyle(style11);
			sv.setCellStyle(style11);

		}

		
		
		
		XSSFSheet sheet2 = workbook.createSheet("DPT");
		XSSFRow rowHeader2 = sheet2.createRow(0);
		XSSFCell headerCell106 = rowHeader2.createCell(0);
		XSSFCell headerCell107 = rowHeader2.createCell(1);
		XSSFCell headerCell108 = rowHeader2.createCell(2);
		XSSFCell headerCell109 = rowHeader2.createCell(3);
		XSSFCell headerCell110 = rowHeader2.createCell(4);
		XSSFCell headerCell111 = rowHeader2.createCell(5);
		XSSFCell headerCell112 = rowHeader2.createCell(6);
		XSSFCell headerCell113 = rowHeader2.createCell(7);
		XSSFCell headerCell114 = rowHeader2.createCell(8);
		XSSFCell headerCell115 = rowHeader2.createCell(9);
		XSSFCell headerCell116 = rowHeader2.createCell(10);
		XSSFCell headerCell117 = rowHeader2.createCell(11);
		XSSFCell headerCell118 = rowHeader2.createCell(12);
		XSSFCell headerCell119 = rowHeader2.createCell(13);
		XSSFCell headerCell120 = rowHeader2.createCell(14);
		XSSFCell headerCell121 = rowHeader2.createCell(15);
		XSSFCell headerCell122 = rowHeader2.createCell(16);
		XSSFCell headerCell123 = rowHeader2.createCell(17);
		XSSFCell headerCell124 = rowHeader2.createCell(18);
		XSSFCell headerCell125 = rowHeader2.createCell(19);
		XSSFCell headerCell126 = rowHeader2.createCell(20);
		XSSFCell headerCell127 = rowHeader2.createCell(21);
		XSSFCell headerCell128 = rowHeader2.createCell(22);
		XSSFCell headerCell129 = rowHeader2.createCell(23);
		XSSFCell headerCell130 = rowHeader2.createCell(24);
//		XSSFCell headerCell131 = rowHeader2.createCell(25);
//		XSSFCell headerCell132 = rowHeader2.createCell(26);
//		XSSFCell headerCell133 = rowHeader2.createCell(27);
//		XSSFCell headerCell134 = rowHeader2.createCell(28);
//		XSSFCell headerCell135 = rowHeader2.createCell(29);
//		XSSFCell headerCell136 = rowHeader2.createCell(30);
//		XSSFCell headerCell137 = rowHeader2.createCell(31);
//		XSSFCell headerCell138 = rowHeader2.createCell(32);
//		XSSFCell headerCell139 = rowHeader2.createCell(33);
//		XSSFCell headerCell140 = rowHeader2.createCell(34);
//		XSSFCell headerCell141 = rowHeader2.createCell(35);
//		XSSFCell headerCell142 = rowHeader2.createCell(36);
//		XSSFCell headerCell143 = rowHeader2.createCell(37);
//		XSSFCell headerCell144 = rowHeader2.createCell(38);
//		XSSFCell headerCell145 = rowHeader2.createCell(39);
//		XSSFCell headerCell146 = rowHeader2.createCell(40);
//		XSSFCell headerCell147 = rowHeader2.createCell(41);
//		XSSFCell headerCell148 = rowHeader2.createCell(42);
//		XSSFCell headerCell149 = rowHeader2.createCell(43);
//		XSSFCell headerCell150 = rowHeader2.createCell(44);
//		XSSFCell headerCell151 = rowHeader2.createCell(45);
//		XSSFCell headerCell152 = rowHeader2.createCell(46);
//		XSSFCell headerCell153 = rowHeader2.createCell(47);
//		XSSFCell headerCell154 = rowHeader2.createCell(48);
//		XSSFCell headerCell155 = rowHeader2.createCell(49);
//		XSSFCell headerCell156 = rowHeader2.createCell(50);
//		XSSFCell headerCell157 = rowHeader2.createCell(51);
//		XSSFCell headerCell158 = rowHeader2.createCell(52);
//		XSSFCell headerCell159 = rowHeader2.createCell(53);
//		XSSFCell headerCell160 = rowHeader2.createCell(54);
//		XSSFCell headerCell161 = rowHeader2.createCell(55);
//		XSSFCell headerCell162 = rowHeader2.createCell(56);
//		XSSFCell headerCell163 = rowHeader2.createCell(57);
//		XSSFCell headerCell164 = rowHeader2.createCell(58);
//		XSSFCell headerCell165 = rowHeader2.createCell(59);
//		XSSFCell headerCell166 = rowHeader2.createCell(60);
//		XSSFCell headerCell167 = rowHeader2.createCell(61);
//		XSSFCell headerCell168 = rowHeader2.createCell(62);
//		XSSFCell headerCell169 = rowHeader2.createCell(63);
//		XSSFCell headerCell170 = rowHeader2.createCell(64);
//		XSSFCell headerCell171 = rowHeader2.createCell(65);
//		XSSFCell headerCell172 = rowHeader2.createCell(66);
//		XSSFCell headerCell173 = rowHeader2.createCell(67);
//		XSSFCell headerCell174 = rowHeader2.createCell(68);
//		XSSFCell headerCell175 = rowHeader2.createCell(69);
//		XSSFCell headerCell176 = rowHeader2.createCell(70);
//		XSSFCell headerCell177 = rowHeader2.createCell(71);
//		XSSFCell headerCell178 = rowHeader2.createCell(72);
//		XSSFCell headerCell179 = rowHeader2.createCell(73);
//		XSSFCell headerCell180 = rowHeader2.createCell(74);
//		XSSFCell headerCell181 = rowHeader2.createCell(75);
//		XSSFCell headerCell182 = rowHeader2.createCell(76);
//		XSSFCell headerCell183 = rowHeader2.createCell(77);
//		XSSFCell headerCell184 = rowHeader2.createCell(78);
//		XSSFCell headerCell185 = rowHeader2.createCell(79);
//		XSSFCell headerCell186 = rowHeader2.createCell(80);




		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style20 = workbook.createCellStyle();
		style20.setFont(font31);
//		style20.setDataFormat(fmt21.getFormat("@"));
		style20.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style20.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style20.setBorderTop(BorderStyle.THIN);
		style20.setBorderBottom(BorderStyle.THIN);
		style20.setBorderRight(BorderStyle.THIN);
		style20.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style21 = workbook.createCellStyle();
		style21.setFont(font30);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style21.setBorderTop(BorderStyle.THIN);
		style21.setBorderBottom(BorderStyle.THIN);
		style21.setBorderRight(BorderStyle.THIN);
		style21.setBorderLeft(BorderStyle.THIN);
		
		
		
		headerCell106.setCellValue("Callid");
		headerCell106.setCellStyle(style20);

		headerCell107.setCellValue("Dateassign");
		headerCell107.setCellStyle(style20);

		headerCell108.setCellValue("Subtype");
		headerCell108.setCellStyle(style20);

		headerCell109.setCellValue("Callsource");
		headerCell109.setCellStyle(style20);

		headerCell110.setCellValue("Policyno");
		headerCell110.setCellStyle(style20);

		headerCell111.setCellValue("Advisorname");
		headerCell111.setCellStyle(style20);

		headerCell112.setCellValue("Target No");
		headerCell112.setCellStyle(style20);

		headerCell113.setCellValue("Amt");
		headerCell113.setCellStyle(style20);

		headerCell114.setCellValue("Remark");
		headerCell114.setCellStyle(style20);

		headerCell115.setCellValue("Reason");
		headerCell115.setCellStyle(style20);

		headerCell116.setCellValue("Approvel");
		headerCell116.setCellStyle(style20);

		headerCell117.setCellValue("TOF form");
		headerCell117.setCellStyle(style20);

		headerCell118.setCellValue("Name");
		headerCell118.setCellStyle(style20);

		headerCell119.setCellValue("Suspence Amt");
		headerCell119.setCellStyle(style20);

		headerCell120.setCellValue("Status");
		headerCell120.setCellStyle(style20);

		headerCell121.setCellValue("AC");
		headerCell121.setCellStyle(style20);

		headerCell122.setCellValue("PRN");
		headerCell122.setCellStyle(style20);

		headerCell123.setCellValue("TDS");
		headerCell123.setCellStyle(style20);

		headerCell124.setCellValue("CALL ID");
		headerCell124.setCellStyle(style20);

		headerCell125.setCellValue("SOURCE");
		headerCell125.setCellStyle(style20);

		headerCell126.setCellValue("Remark");
		headerCell126.setCellStyle(style20);

		headerCell127.setCellValue("Prodcode");
		headerCell127.setCellStyle(style20);

		headerCell128.setCellValue("Receipt No");
		headerCell128.setCellStyle(style20);

		headerCell129.setCellValue("Custid");
		headerCell129.setCellStyle(style20);

		
//		
//		headerCell1.setCellValue("Callid");
//		headerCell1.setCellStyle(style);
//
//		headerCell2.setCellValue("Dateassign");
//		headerCell2.setCellStyle(style);
//
//		headerCell3.setCellValue("Subtype");
//		headerCell3.setCellStyle(style);
//
//		headerCell4.setCellValue("Callsource");
//		headerCell4.setCellStyle(style);
//
//		headerCell5.setCellValue("Policyno");
//		headerCell5.setCellStyle(style);
//
//		headerCell6.setCellValue("Advisorname");
//		headerCell6.setCellStyle(style);
//
//		headerCell7.setCellValue("Target No");
//		headerCell7.setCellStyle(style);
//
//		headerCell8.setCellValue("Amt");
//		headerCell8.setCellStyle(style);
//
//		headerCell9.setCellValue("Remark");
//		headerCell9.setCellStyle(style);
//
//		headerCell10.setCellValue("Reason");
//		headerCell10.setCellStyle(style);
//
//		headerCell11.setCellValue("Approvel");
//		headerCell11.setCellStyle(style);
//
//		headerCell12.setCellValue("TOF form");
//		headerCell12.setCellStyle(style);
//
//		headerCell13.setCellValue("Name");
//		headerCell13.setCellStyle(style);
//
//		headerCell14.setCellValue("Suspence Amt");
//		headerCell14.setCellStyle(style);
//
//		headerCell15.setCellValue("status");
//		headerCell15.setCellStyle(style);
//
//		headerCell16.setCellValue("AC");
//		headerCell16.setCellStyle(style);
//
//		headerCell17.setCellValue("PRN");
//		headerCell17.setCellStyle(style);
//
//		headerCell18.setCellValue("TDS");
//		headerCell18.setCellStyle(style);
//
//		headerCell19.setCellValue("CALL ID");
//		headerCell19.setCellStyle(style);
//
//		headerCell20.setCellValue("SOURCE");
//		headerCell20.setCellStyle(style);
//
//		headerCell21.setCellValue("Remark");
//		headerCell21.setCellStyle(style);
//
//		headerCell22.setCellValue("Prodcode");
//		headerCell22.setCellStyle(style);
//
//		headerCell23.setCellValue("receipt no");
//		headerCell23.setCellStyle(style);
//
//		headerCell24.setCellValue("Custid");
//		headerCell24.setCellStyle(style);

//		List<TofModel> transactionList = tofexportservice.tofMasterExport(startdate, enddate);
//		for (int row = 1; row <= transactionList.size(); row++) {
//			XSSFRow empDataRow = sheet.createRow(row);
//			
			List<TofModel> transactionList2 = tofexportservice.tofDPTExport(startdate, enddate);
			for (int row = 1; row <= transactionList2.size(); row++) {
				XSSFRow empDataRow = sheet2.createRow(row);
		
			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell dateassign = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callsource = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell advisorname = empDataRow.createCell(5);
			XSSFCell targetno = empDataRow.createCell(6);
			XSSFCell amt = empDataRow.createCell(7);
			XSSFCell remark = empDataRow.createCell(8);
			XSSFCell reason = empDataRow.createCell(9);
			XSSFCell approvel = empDataRow.createCell(10);
			XSSFCell tofform = empDataRow.createCell(11);
			XSSFCell name = empDataRow.createCell(12);
			XSSFCell suspenceamt = empDataRow.createCell(13);
			XSSFCell status = empDataRow.createCell(14);
			XSSFCell ac = empDataRow.createCell(15);
			XSSFCell prn = empDataRow.createCell(16);
			XSSFCell tds = empDataRow.createCell(17);
			XSSFCell callid2 = empDataRow.createCell(18);
			XSSFCell source = empDataRow.createCell(19);
			XSSFCell remark2 = empDataRow.createCell(20);
			XSSFCell prodcode = empDataRow.createCell(21);
			XSSFCell receiptno = empDataRow.createCell(22);
			XSSFCell custid = empDataRow.createCell(23);

		

			callid.setCellValue(transactionList2.get(row - 1).getCallid());
			dateassign.setCellValue(transactionList2.get(row - 1).getDateAssign());
			subtype.setCellValue(transactionList2.get(row - 1).getSubType());
			callsource.setCellValue(transactionList2.get(row - 1).getCallSource());
			policyno.setCellValue(transactionList2.get(row - 1).getPolicyNo());
			advisorname.setCellValue(transactionList2.get(row - 1).getAdvisorName());
			targetno.setCellValue(transactionList2.get(row - 1).getTargetNo());
			amt.setCellValue(transactionList2.get(row - 1).getAmt());
			remark.setCellValue(transactionList2.get(row - 1).getRemark());
			reason.setCellValue(transactionList2.get(row - 1).getReason());
			approvel.setCellValue(transactionList2.get(row - 1).getApproval());
			tofform.setCellValue(transactionList2.get(row - 1).getTofForm());
			name.setCellValue(transactionList2.get(row - 1).getName());
			suspenceamt.setCellValue(transactionList2.get(row - 1).getSuspenseAmt());
			status.setCellValue(transactionList2.get(row - 1).getStatus());
			ac.setCellValue(transactionList2.get(row - 1).getAc());
			prn.setCellValue(transactionList2.get(row - 1).getPrn());
			tds.setCellValue(transactionList2.get(row - 1).getTds());
			callid2.setCellValue(transactionList2.get(row - 1).getCallId());   
			source.setCellValue(transactionList2.get(row - 1).getSource());
			remark2.setCellValue(transactionList2.get(row - 1).getRemark2());   
			prodcode.setCellValue(transactionList2.get(row - 1).getProdCode());
			receiptno.setCellValue(transactionList2.get(row - 1).getReceiptNo());
			custid.setCellValue(transactionList2.get(row - 1).getCustId());

			

			callid.setCellStyle(style11);
			dateassign.setCellStyle(style11);
			subtype.setCellStyle(style11);
			callsource.setCellStyle(style11);
			policyno.setCellStyle(style11);
			advisorname.setCellStyle(style11);
			targetno.setCellStyle(style11);
			amt.setCellStyle(style11);
			remark.setCellStyle(style11);
			reason.setCellStyle(style11);
			approvel.setCellStyle(style11);
			tofform.setCellStyle(style11);
			name.setCellStyle(style11);
			suspenceamt.setCellStyle(style11);
			status.setCellStyle(style11);
			ac.setCellStyle(style11);
			prn.setCellStyle(style11);
			tds.setCellStyle(style11);
			callid2.setCellStyle(style11);
			source.setCellStyle(style11);
			remark2.setCellStyle(style11);
			prodcode.setCellStyle(style11);
			receiptno.setCellStyle(style11);
			custid.setCellStyle(style11);




		}


//		headerCell106.setCellValue("Callid");
//		headerCell106.setCellStyle(style20);
//
//
//		
//		headerCell107.setCellValue("Dateassign");
//		headerCell107.setCellStyle(style20);
//
//		headerCell108.setCellValue("Assignedby");
//		headerCell108.setCellStyle(style20);
//
//		headerCell109.setCellValue("Assignee");
//		headerCell109.setCellStyle(style20);
//
//		headerCell110.setCellValue("Calltype");
//		headerCell110.setCellStyle(style20);
//
//		headerCell111.setCellValue("Subtype");
//		headerCell111.setCellStyle(style20);
//
//		headerCell112.setCellValue("Tracker");
//		headerCell112.setCellStyle(style20);
//
//		headerCell113.setCellValue("Callsource");
//		headerCell113.setCellStyle(style20);
//
//		headerCell114.setCellValue("Callsourceref");
//		headerCell114.setCellStyle(style20);
//
//		headerCell115.setCellValue("Committat");
//		headerCell115.setCellStyle(style20);
//
//		headerCell116.setCellValue("Callcategory");
//		headerCell116.setCellStyle(style20);
//
//		headerCell117.setCellValue("Recvddate");
//		headerCell117.setCellStyle(style20);
//
//		headerCell118.setCellValue("Owner");
//		headerCell118.setCellStyle(style20);
//
//		headerCell119.setCellValue("Subset.Hni");
//		headerCell119.setCellStyle(style20);
//
//		headerCell120.setCellValue("Policyno");
//		headerCell120.setCellStyle(style20);
//
//		headerCell121.setCellValue("Applicationno");
//		headerCell121.setCellStyle(style20);
//
//		headerCell122.setCellValue("Closereason");
//		headerCell122.setCellStyle(style20);
//
//		headerCell123.setCellValue("Advisorname");
//		headerCell123.setCellStyle(style20);
//
//		headerCell124.setCellValue("Smname");
//		headerCell124.setCellStyle(style20);
//
//		headerCell125.setCellValue("Calldesc");
//		headerCell125.setCellStyle(style20);
//
//		headerCell126.setCellValue("Location1");
//		headerCell126.setCellStyle(style20);
//
//		headerCell127.setCellValue("Blackliststatus");
//		headerCell127.setCellStyle(style20);
//
//		headerCell128.setCellValue("Tatdate");
//		headerCell128.setCellStyle(style20);
//
//		headerCell129.setCellValue("Accmgr");
//		headerCell129.setCellStyle(style20);
//
//		headerCell130.setCellValue("Desc1");
//		headerCell130.setCellStyle(style20);
//
//		headerCell131.setCellValue("Groupname");
//		headerCell131.setCellStyle(style20);
//
//		headerCell132.setCellValue("Subgroup");
//		headerCell132.setCellStyle(style20);
//
//		headerCell133.setCellValue("Strfield2");
//		headerCell133.setCellStyle(style20);
//
//		headerCell134.setCellValue("Areacode");
//		headerCell134.setCellStyle(style20);
//
//		headerCell135.setCellValue("Nri");
//		headerCell135.setCellStyle(style20);
//
//		headerCell136.setCellValue("Agenttype");
//		headerCell136.setCellStyle(style20);
//
//		headerCell137.setCellValue("Srcappno");
//		headerCell137.setCellStyle(style20);
//
//		headerCell138.setCellValue("Srccntno");
//		headerCell138.setCellStyle(style20);
//
//		headerCell139.setCellValue("Target application no1");
//		headerCell139.setCellStyle(style20);
//
//		headerCell140.setCellValue("Target contract no1");
//		headerCell140.setCellStyle(style20);
//
//		headerCell141.setCellValue("Amount for transfer1");
//		headerCell141.setCellStyle(style20);
//
//		headerCell142.setCellValue("Target application no2");
//		headerCell142.setCellStyle(style20);
//
//		headerCell143.setCellValue("Target contract no2");
//		headerCell143.setCellStyle(style20);
//
//		headerCell144.setCellValue("Amount for transfer2");
//		headerCell144.setCellStyle(style20);
//
//		headerCell145.setCellValue("Target application no3");
//		headerCell145.setCellStyle(style20);
//
//		headerCell146.setCellValue("Target contract no3");
//		headerCell146.setCellStyle(style20);
//
//		headerCell147.setCellValue("Amount for transfer3");
//		headerCell147.setCellStyle(style20);
//
//		headerCell148.setCellValue("Amount for excess refund");
//		headerCell148.setCellStyle(style20);
//
//		headerCell149.setCellValue("Chqno");
//		headerCell149.setCellStyle(style20);
//
//		headerCell150.setCellValue("Amount");
//		headerCell150.setCellStyle(style20);
//
//		headerCell151.setCellValue("Cheque defaced");
//		headerCell151.setCellStyle(style20);
//
//		headerCell152.setCellValue("Agentid");
//		headerCell152.setCellStyle(style20);
//
//		headerCell153.setCellValue("Prod Desc");
//		headerCell153.setCellStyle(style20);
//
//		headerCell154.setCellValue("Dbo Custmaster.Hni");
//		headerCell154.setCellStyle(style20);
//
//		headerCell155.setCellValue("Vipindicator");
//		headerCell155.setCellStyle(style20);
//
//		headerCell156.setCellValue("Firstname");
//		headerCell156.setCellStyle(style20);
//
//		headerCell157.setCellValue("Lastname");
//		headerCell157.setCellStyle(style20);
//
//		headerCell158.setCellValue("Status");
//		headerCell158.setCellStyle(style20);
//
//		headerCell159.setCellValue("Source of Business");
//		headerCell159.setCellStyle(style20);
//
//		headerCell160.setCellValue("Date of Death");
//		headerCell160.setCellStyle(style20);
//
//		headerCell161.setCellValue("Assignee Tag");
//		headerCell161.setCellStyle(style20);
//
//		headerCell162.setCellValue("Product 1");
//		headerCell162.setCellStyle(style20);
//
//		headerCell163.setCellValue("Rainvest Tag");
//		headerCell163.setCellStyle(style20);
//
//		headerCell164.setCellValue("Product 2");
//		headerCell164.setCellStyle(style20);
//
//		headerCell165.setCellValue("S2S Propensity");
//		headerCell165.setCellStyle(style20);
//
//		headerCell166.setCellValue("DNP Indi");
//		headerCell166.setCellStyle(style20);
//
//		headerCell167.setCellValue("BranchCode");
//		headerCell167.setCellStyle(style20);
//
//		headerCell168.setCellValue("Channel1");
//		headerCell168.setCellStyle(style20);
//
//		headerCell169.setCellValue("Channel10");
//		headerCell169.setCellStyle(style20);
//
//		headerCell170.setCellValue("Channel9");
//		headerCell170.setCellStyle(style20);
//
//		headerCell171.setCellValue("Channel13");
//		headerCell171.setCellStyle(style20);
//
//		headerCell172.setCellValue("Channel");
//		headerCell172.setCellStyle(style20);
//
//		headerCell173.setCellValue("Target Channel 10");
//		headerCell173.setCellStyle(style20);
//
//		headerCell174.setCellValue("Target Channel 10 Final");
//		headerCell174.setCellStyle(style20);
//
//		headerCell175.setCellValue("Target Channel13");
//		headerCell175.setCellStyle(style20);
//
//		headerCell176.setCellValue("Target Channel 13 Final");
//		headerCell176.setCellStyle(style20);
//
//		headerCell177.setCellValue("Target Structure");
//		headerCell177.setCellStyle(style20);
//
//		headerCell178.setCellValue("Target Product Category Final");
//		headerCell178.setCellStyle(style20);
//
//		headerCell179.setCellValue("Sales Zone");
//		headerCell179.setCellStyle(style20);
//
//		headerCell180.setCellValue("Sales State");
//		headerCell180.setCellStyle(style20);
//
//		headerCell181.setCellValue("Approver");
//		headerCell181.setCellStyle(style20);
//
//		headerCell182.setCellValue("Approver 2");
//		headerCell182.setCellStyle(style20);
//
//		headerCell183.setCellValue("Approver DNP Renewal");
//		headerCell183.setCellStyle(style20);
//
//		headerCell184.setCellValue("FV");
//		headerCell184.setCellStyle(style20);
//
//		headerCell185.setCellValue("SV");
//		headerCell185.setCellStyle(style20);

//		List<TioReportModel> transactionList2 = tofexportservice.tofDPTExport(startdate, enddate);
//		for (int row = 1; row <= transactionList2.size(); row++) {
//			XSSFRow empDataRow = sheet2.createRow(row);
			
//			XSSFCell callid = empDataRow.createCell(0);
//			XSSFCell dateassign = empDataRow.createCell(1);
//			XSSFCell assignedby = empDataRow.createCell(2);
//			XSSFCell assignee = empDataRow.createCell(3);
//			XSSFCell calltype = empDataRow.createCell(4);
//			XSSFCell subtype = empDataRow.createCell(5);
//			XSSFCell tracker = empDataRow.createCell(6);
//			XSSFCell callsource = empDataRow.createCell(7);
//			XSSFCell callsourceref = empDataRow.createCell(8);
//			XSSFCell committat = empDataRow.createCell(9);
//			XSSFCell callcategory = empDataRow.createCell(10);
//			XSSFCell recvddate = empDataRow.createCell(11);
//			XSSFCell owner = empDataRow.createCell(12);
//			XSSFCell subsetHni = empDataRow.createCell(13);
//			XSSFCell policyno = empDataRow.createCell(14);
//			XSSFCell applicationno = empDataRow.createCell(15);
//			XSSFCell closereason = empDataRow.createCell(16);
//			XSSFCell advisorname = empDataRow.createCell(17);
//			XSSFCell smname = empDataRow.createCell(18);
//			XSSFCell calldesc = empDataRow.createCell(19);
//			XSSFCell location1 = empDataRow.createCell(20);
//			XSSFCell blackliststatus = empDataRow.createCell(21);
//			XSSFCell tatdate = empDataRow.createCell(22);
//			XSSFCell accmgr = empDataRow.createCell(23);
//			XSSFCell desc1 = empDataRow.createCell(24);
//			XSSFCell groupname = empDataRow.createCell(25);
//			XSSFCell subgroup = empDataRow.createCell(26);
//			XSSFCell strfield2 = empDataRow.createCell(27);
//			XSSFCell areacode = empDataRow.createCell(28);
//			XSSFCell nri = empDataRow.createCell(29);
//			XSSFCell agenttype = empDataRow.createCell(30);
//			XSSFCell srcappno = empDataRow.createCell(31);
//			XSSFCell srccntno = empDataRow.createCell(32);
//			XSSFCell targetApplicationNo1 = empDataRow.createCell(33);
//			XSSFCell targetContractNo1 = empDataRow.createCell(34);
//			XSSFCell amountForTransfer1 = empDataRow.createCell(35);
//			XSSFCell targetApplicationNo2 = empDataRow.createCell(36);
//			XSSFCell targetContractNo2 = empDataRow.createCell(37);
//			XSSFCell amountForTransfer2 = empDataRow.createCell(38);
//			XSSFCell targetApplicationNo3 = empDataRow.createCell(39);
//			XSSFCell targetContractNo3 = empDataRow.createCell(40);
//			XSSFCell amountForTransfer3 = empDataRow.createCell(41);
//			XSSFCell amountForExcessRefund = empDataRow.createCell(42);
//			XSSFCell chqno = empDataRow.createCell(43);
//			XSSFCell amount = empDataRow.createCell(44);
//			XSSFCell chequeDefaced = empDataRow.createCell(45);
//			XSSFCell agentid = empDataRow.createCell(46);
//			XSSFCell prodDesc = empDataRow.createCell(47);
//			XSSFCell dboCustmasterHni = empDataRow.createCell(48);
//			XSSFCell vipindicator = empDataRow.createCell(49);
//			XSSFCell firstname = empDataRow.createCell(50);
//			XSSFCell lastname = empDataRow.createCell(51);
//			XSSFCell status = empDataRow.createCell(52);
//			XSSFCell sourceOfBusiness = empDataRow.createCell(53);
//			XSSFCell dateOfDeath = empDataRow.createCell(54);
//			XSSFCell assigneeTag = empDataRow.createCell(55);
//			XSSFCell product1 = empDataRow.createCell(56);
//			XSSFCell rainvestTag = empDataRow.createCell(57);
//			XSSFCell product2 = empDataRow.createCell(58);
//			XSSFCell s2sPropensity = empDataRow.createCell(59);
//			XSSFCell dnpIndi = empDataRow.createCell(60);
//			XSSFCell branchCode = empDataRow.createCell(61);
//			XSSFCell channel1 = empDataRow.createCell(62);
//			XSSFCell channel10 = empDataRow.createCell(63);
//			XSSFCell channel9 = empDataRow.createCell(64);
//			XSSFCell channel13 = empDataRow.createCell(65);
//			XSSFCell channel = empDataRow.createCell(66);
//			XSSFCell targetChannel10 = empDataRow.createCell(67);
//			XSSFCell targetChannel10Final = empDataRow.createCell(68);
//			XSSFCell targetChannel13 = empDataRow.createCell(69);
//			XSSFCell targetChannel13Final = empDataRow.createCell(70);
//			XSSFCell targetStructure = empDataRow.createCell(71);
//			XSSFCell targetProductCategoryFinal = empDataRow.createCell(72);
//			XSSFCell salesZone = empDataRow.createCell(73);
//			XSSFCell salesState = empDataRow.createCell(74);
//			XSSFCell approver = empDataRow.createCell(75);
//			XSSFCell approver2 = empDataRow.createCell(76);
//			XSSFCell approverDNPRenewal = empDataRow.createCell(77);
//			XSSFCell fv = empDataRow.createCell(78);
//			XSSFCell sv = empDataRow.createCell(79);
//
		
//
//			callid.setCellValue(transactionList2.get(row - 1).getCallId());
//			dateassign.setCellValue(transactionList2.get(row - 1).getDateAssign());
//			assignedby.setCellValue(transactionList2.get(row - 1).getAssignedBy());
//			assignee.setCellValue(transactionList2.get(row - 1).getAssignee());
//			calltype.setCellValue(transactionList2.get(row - 1).getCallType());
//			subtype.setCellValue(transactionList2.get(row - 1).getSubtype());
//			tracker.setCellValue(transactionList2.get(row - 1).getTracker());
//			callsource.setCellValue(transactionList2.get(row - 1).getCallSource());
//			callsourceref.setCellValue(transactionList2.get(row - 1).getCallSourceRef());
//			committat.setCellValue(transactionList2.get(row - 1).getCommitTat());
//			callcategory.setCellValue(transactionList2.get(row - 1).getCallCategory());
//			recvddate.setCellValue(transactionList2.get(row - 1).getRecvDDate());
//			owner.setCellValue(transactionList2.get(row - 1).getOwner());
//			subsetHni.setCellValue(transactionList2.get(row - 1).getSubsetHni());
//			policyno.setCellValue(transactionList2.get(row - 1).getPolicyNo());
//			applicationno.setCellValue(transactionList2.get(row - 1).getApplicationNo());
//			closereason.setCellValue(transactionList2.get(row - 1).getCloseReason());
//			advisorname.setCellValue(transactionList2.get(row - 1).getAdvisorName());
//			smname.setCellValue(transactionList2.get(row - 1).getSmName());
//			calldesc.setCellValue(transactionList2.get(row - 1).getCallDesc());
//			location1.setCellValue(transactionList2.get(row - 1).getLocation1());
//			blackliststatus.setCellValue(transactionList2.get(row - 1).getBlacklistStatus());
//			tatdate.setCellValue(transactionList2.get(row - 1).getTatDate());
//			accmgr.setCellValue(transactionList2.get(row - 1).getAccMgr());
//			desc1.setCellValue(transactionList2.get(row - 1).getDesc1());
//			groupname.setCellValue(transactionList2.get(row - 1).getGroupName());
//			subgroup.setCellValue(transactionList2.get(row - 1).getSubGroup());
//			strfield2.setCellValue(transactionList2.get(row - 1).getStrField2());
//			areacode.setCellValue(transactionList2.get(row - 1).getAreaCode());
//			nri.setCellValue(transactionList2.get(row - 1).getNri());
//			agenttype.setCellValue(transactionList2.get(row - 1).getAgentType());
//			srcappno.setCellValue(transactionList2.get(row - 1).getSrcAppNo());
//			srccntno.setCellValue(transactionList2.get(row - 1).getSrcCntNo());
//			targetApplicationNo1.setCellValue(transactionList2.get(row - 1).getTargetApplicationNo1());
//			targetContractNo1.setCellValue(transactionList2.get(row - 1).getTargetContractNo1());
//			amountForTransfer1.setCellValue(transactionList2.get(row - 1).getAmountForTransfer1());
//			targetApplicationNo2.setCellValue(transactionList2.get(row - 1).getTargetApplicationNo2());
//			targetContractNo2.setCellValue(transactionList2.get(row - 1).getTargetContractNo2());
//			amountForTransfer2.setCellValue(transactionList2.get(row - 1).getAmountForTransfer2());
//			targetApplicationNo3.setCellValue(transactionList2.get(row - 1).getTargetApplicationNo3());
//			targetContractNo3.setCellValue(transactionList2.get(row - 1).getTargetContractNo3());
//			amountForTransfer3.setCellValue(transactionList2.get(row - 1).getAmountForTransfer3());
//			amountForExcessRefund.setCellValue(transactionList2.get(row - 1).getAmountForExcessRefund());
//			chqno.setCellValue(transactionList2.get(row - 1).getChqNo());
//			amount.setCellValue(transactionList2.get(row - 1).getAmount());
//			chequeDefaced.setCellValue(transactionList2.get(row - 1).getChequeDefaced());
//			agentid.setCellValue(transactionList2.get(row - 1).getAgentId());
//			prodDesc.setCellValue(transactionList2.get(row - 1).getProdDesc());
//			dboCustmasterHni.setCellValue(transactionList2.get(row - 1).getDboCustmasterHni());
//			vipindicator.setCellValue(transactionList2.get(row - 1).getVipIndicator());
//			firstname.setCellValue(transactionList2.get(row - 1).getFirstName());
//			lastname.setCellValue(transactionList2.get(row - 1).getLastName());
//			status.setCellValue(transactionList2.get(row - 1).getStatus());
//			sourceOfBusiness.setCellValue(transactionList2.get(row - 1).getSourceOfBusiness());
//			dateOfDeath.setCellValue(transactionList2.get(row - 1).getDateOfDeath());
//			assigneeTag.setCellValue(transactionList2.get(row - 1).getAssigneeTag());
//			product1.setCellValue(transactionList2.get(row - 1).getProduct1());
//			rainvestTag.setCellValue(transactionList2.get(row - 1).getRainvestTag());
//			product2.setCellValue(transactionList2.get(row - 1).getProduct2());
//			s2sPropensity.setCellValue(transactionList2.get(row - 1).getS2sPropensity());
//			dnpIndi.setCellValue(transactionList2.get(row - 1).getDnpIndi());
//			branchCode.setCellValue(transactionList2.get(row - 1).getBranchCode());
//			channel1.setCellValue(transactionList2.get(row - 1).getChannel1());
//			channel10.setCellValue(transactionList2.get(row - 1).getChannel10());
//			channel9.setCellValue(transactionList2.get(row - 1).getChannel9());
//			channel13.setCellValue(transactionList2.get(row - 1).getChannel13());
//			channel.setCellValue(transactionList2.get(row - 1).getChannel());
//			targetChannel10.setCellValue(transactionList2.get(row - 1).getTargetChannel10());
//			targetChannel10Final.setCellValue(transactionList2.get(row - 1).getTargetChannel10Final());
//			targetChannel13.setCellValue(transactionList2.get(row - 1).getTargetChannel13());
//			targetChannel13Final.setCellValue(transactionList2.get(row - 1).getTargetChannel13Final());
//			targetStructure.setCellValue(transactionList2.get(row - 1).getTargetStructure());
//			targetProductCategoryFinal.setCellValue(transactionList2.get(row - 1).getTargetProductCategoryFinal());
//			salesZone.setCellValue(transactionList2.get(row - 1).getSalesZone());
//			salesState.setCellValue(transactionList2.get(row - 1).getSalesState());
//			approver.setCellValue(transactionList2.get(row - 1).getApprover());
//			approver2.setCellValue(transactionList2.get(row - 1).getApprover2());
//			approverDNPRenewal.setCellValue(transactionList2.get(row - 1).getApproverDnpRenewal());
//			fv.setCellValue(transactionList2.get(row - 1).getFv());
//			sv.setCellValue(transactionList2.get(row - 1).getSv());
//

			

//			callid.setCellStyle(style11);
//			dateassign.setCellStyle(style11);
//			assignedby.setCellStyle(style11);
//			assignee.setCellStyle(style11);
//			calltype.setCellStyle(style11);
//			subtype.setCellStyle(style11);
//			tracker.setCellStyle(style11);
//			callsource.setCellStyle(style11);
//			callsourceref.setCellStyle(style11);
//			committat.setCellStyle(style11);
//			callcategory.setCellStyle(style11);
//			recvddate.setCellStyle(style11);
//			owner.setCellStyle(style11);
//			subsetHni.setCellStyle(style11);
//			policyno.setCellStyle(style11);
//			applicationno.setCellStyle(style11);
//			closereason.setCellStyle(style11);
//			advisorname.setCellStyle(style11);
//			smname.setCellStyle(style11);
//			calldesc.setCellStyle(style11);
//			location1.setCellStyle(style11);
//			blackliststatus.setCellStyle(style11);
//			tatdate.setCellStyle(style11);
//			accmgr.setCellStyle(style11);
//			desc1.setCellStyle(style11);
//			groupname.setCellStyle(style11);
//			subgroup.setCellStyle(style11);
//			strfield2.setCellStyle(style11);
//			areacode.setCellStyle(style11);
//			nri.setCellStyle(style11);
//			agenttype.setCellStyle(style11);
//			srcappno.setCellStyle(style11);
//			srccntno.setCellStyle(style11);
//			targetApplicationNo1.setCellStyle(style11);
//			targetContractNo1.setCellStyle(style11);
//			amountForTransfer1.setCellStyle(style11);
//			targetApplicationNo2.setCellStyle(style11);
//			targetContractNo2.setCellStyle(style11);
//			amountForTransfer2.setCellStyle(style11);
//			targetApplicationNo3.setCellStyle(style11);
//			targetContractNo3.setCellStyle(style11);
//			amountForTransfer3.setCellStyle(style11);
//			amountForExcessRefund.setCellStyle(style11);
//			chqno.setCellStyle(style11);
//			amount.setCellStyle(style11);
//			chequeDefaced.setCellStyle(style11);
//			agentid.setCellStyle(style11);
//			prodDesc.setCellStyle(style11);
//			dboCustmasterHni.setCellStyle(style11);
//			vipindicator.setCellStyle(style11);
//			firstname.setCellStyle(style11);
//			lastname.setCellStyle(style11);
//			status.setCellStyle(style11);
//			sourceOfBusiness.setCellStyle(style11);
//			dateOfDeath.setCellStyle(style11);
//			assigneeTag.setCellStyle(style11);
//			product1.setCellStyle(style11);
//			rainvestTag.setCellStyle(style11);
//			product2.setCellStyle(style11);
//			s2sPropensity.setCellStyle(style11);
//			dnpIndi.setCellStyle(style11);
//			branchCode.setCellStyle(style11);
//			channel1.setCellStyle(style11);
//			channel10.setCellStyle(style11);
//			channel9.setCellStyle(style11);
//			channel13.setCellStyle(style11);
//			channel.setCellStyle(style11);
//			targetChannel10.setCellStyle(style11);
//			targetChannel10Final.setCellStyle(style11);
//			targetChannel13.setCellStyle(style11);
//			targetChannel13Final.setCellStyle(style11);
//			targetStructure.setCellStyle(style11);
//			targetProductCategoryFinal.setCellStyle(style11);
//			salesZone.setCellStyle(style11);
//			salesState.setCellStyle(style11);
//			approver.setCellStyle(style11);
//			approver2.setCellStyle(style11);
//			approverDNPRenewal.setCellStyle(style11);
//			fv.setCellStyle(style11);
//			sv.setCellStyle(style11);
//
//		}


		XSSFSheet sheet3 = workbook.createSheet("FRESH");
		XSSFRow rowHeader3 = sheet3.createRow(0);
		XSSFCell headerCell187 = rowHeader3.createCell(0);
		XSSFCell headerCell188 = rowHeader3.createCell(1);
		XSSFCell headerCell189 = rowHeader3.createCell(2);
		XSSFCell headerCell190 = rowHeader3.createCell(3);
		XSSFCell headerCell191 = rowHeader3.createCell(4);
		XSSFCell headerCell192 = rowHeader3.createCell(5);
		XSSFCell headerCell193 = rowHeader3.createCell(6);
		XSSFCell headerCell194 = rowHeader3.createCell(7);
		XSSFCell headerCell195 = rowHeader3.createCell(8);
		XSSFCell headerCell196 = rowHeader3.createCell(9);
		XSSFCell headerCell197 = rowHeader3.createCell(10);
		XSSFCell headerCell198 = rowHeader3.createCell(11);
		XSSFCell headerCell199 = rowHeader3.createCell(12);
		XSSFCell headerCell200 = rowHeader3.createCell(13);
		XSSFCell headerCell201 = rowHeader3.createCell(14);
		XSSFCell headerCell202 = rowHeader3.createCell(15);
		XSSFCell headerCell203 = rowHeader3.createCell(16);
		XSSFCell headerCell204 = rowHeader3.createCell(17);
		XSSFCell headerCell205 = rowHeader3.createCell(18);
		XSSFCell headerCell206 = rowHeader3.createCell(19);
		XSSFCell headerCell207 = rowHeader3.createCell(20);
		XSSFCell headerCell208 = rowHeader3.createCell(21);
		XSSFCell headerCell209 = rowHeader3.createCell(22);
		XSSFCell headerCell210 = rowHeader3.createCell(23);
		XSSFCell headerCell211 = rowHeader3.createCell(24);
//		XSSFCell headerCell212 = rowHeader3.createCell(25);
//		XSSFCell headerCell213 = rowHeader3.createCell(26);
//		XSSFCell headerCell214 = rowHeader3.createCell(27);
//		XSSFCell headerCell215 = rowHeader3.createCell(28);
//		XSSFCell headerCell216 = rowHeader3.createCell(29);
//		XSSFCell headerCell217 = rowHeader3.createCell(30);
//		XSSFCell headerCell218 = rowHeader3.createCell(31);
//		XSSFCell headerCell219 = rowHeader3.createCell(32);
//		XSSFCell headerCell220 = rowHeader3.createCell(33);
//		XSSFCell headerCell221 = rowHeader3.createCell(34);
//		XSSFCell headerCell222 = rowHeader3.createCell(35);
//		XSSFCell headerCell223 = rowHeader3.createCell(36);
//		XSSFCell headerCell224 = rowHeader3.createCell(37);
//		XSSFCell headerCell225 = rowHeader3.createCell(38);
//		XSSFCell headerCell226 = rowHeader3.createCell(39);
//		XSSFCell headerCell227 = rowHeader3.createCell(40);
//		XSSFCell headerCell228 = rowHeader3.createCell(41);
//		XSSFCell headerCell229 = rowHeader3.createCell(42);
//		XSSFCell headerCell230 = rowHeader3.createCell(43);
//		XSSFCell headerCell231 = rowHeader3.createCell(44);
//		XSSFCell headerCell232 = rowHeader3.createCell(45);
//		XSSFCell headerCell233 = rowHeader3.createCell(46);
//		XSSFCell headerCell234 = rowHeader3.createCell(47);
//		XSSFCell headerCell235 = rowHeader3.createCell(48);
//		XSSFCell headerCell236 = rowHeader3.createCell(49);
//		XSSFCell headerCell237 = rowHeader3.createCell(50);
//		XSSFCell headerCell238 = rowHeader3.createCell(51);
//		XSSFCell headerCell239 = rowHeader3.createCell(52);
//		XSSFCell headerCell240 = rowHeader3.createCell(53);
//		XSSFCell headerCell241 = rowHeader3.createCell(54);
//		XSSFCell headerCell242 = rowHeader3.createCell(55);
//		XSSFCell headerCell243 = rowHeader3.createCell(56);
//		XSSFCell headerCell244 = rowHeader3.createCell(57);
//		XSSFCell headerCell245 = rowHeader3.createCell(58);
//		XSSFCell headerCell246 = rowHeader3.createCell(59);
//		XSSFCell headerCell247 = rowHeader3.createCell(60);
//		XSSFCell headerCell248 = rowHeader3.createCell(61);
//		XSSFCell headerCell249 = rowHeader3.createCell(62);
//		XSSFCell headerCell250 = rowHeader3.createCell(63);
//		XSSFCell headerCell251 = rowHeader3.createCell(64);
//		XSSFCell headerCell252 = rowHeader3.createCell(65);
//		XSSFCell headerCell253 = rowHeader3.createCell(66);
//		XSSFCell headerCell254 = rowHeader3.createCell(67);
//		XSSFCell headerCell255 = rowHeader3.createCell(68);
//		XSSFCell headerCell256 = rowHeader3.createCell(69);
//		XSSFCell headerCell257 = rowHeader3.createCell(70);
//		XSSFCell headerCell258 = rowHeader3.createCell(71);
//		XSSFCell headerCell259 = rowHeader3.createCell(72);
//		XSSFCell headerCell260 = rowHeader3.createCell(73);
//		XSSFCell headerCell261 = rowHeader3.createCell(74);
//		XSSFCell headerCell262 = rowHeader3.createCell(75);
//		XSSFCell headerCell263 = rowHeader3.createCell(76);
//		XSSFCell headerCell264 = rowHeader3.createCell(77);
//		XSSFCell headerCell265 = rowHeader3.createCell(78);
//		XSSFCell headerCell266 = rowHeader3.createCell(79);
//		XSSFCell headerCell267 = rowHeader3.createCell(80);






		XSSFFont font40 = workbook.createFont();
		font40.setFontName("Mulish SemiBold");
		font40.setFontHeightInPoints((short) 11);
		font40.setBold(false);

		XSSFFont font41 = workbook.createFont();
		font41.setFontName("Mulish SemiBold");
		font41.setColor(IndexedColors.WHITE.getIndex());
		font41.setBold(true);
		font41.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style40 = workbook.createCellStyle();
		style40.setFont(font41);
//		style40.setDataFormat(fmt21.getFormat("@"));
		style40.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style40.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style40.setBorderTop(BorderStyle.THIN);
		style40.setBorderBottom(BorderStyle.THIN);
		style40.setBorderRight(BorderStyle.THIN);
		style20.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style41 = workbook.createCellStyle();
		style41.setFont(font40);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style41.setBorderTop(BorderStyle.THIN);
		style41.setBorderBottom(BorderStyle.THIN);
		style41.setBorderRight(BorderStyle.THIN);
		style41.setBorderLeft(BorderStyle.THIN);
		
		
		headerCell187.setCellValue("Callid");
		headerCell187.setCellStyle(style20);

		headerCell188.setCellValue("Dateassign");
		headerCell188.setCellStyle(style20);

		headerCell189.setCellValue("Subtype");
		headerCell189.setCellStyle(style20);

		headerCell190.setCellValue("Callsource");
		headerCell190.setCellStyle(style20);

		headerCell191.setCellValue("Policyno");
		headerCell191.setCellStyle(style20);

		headerCell192.setCellValue("Advisorname");
		headerCell192.setCellStyle(style20);

		headerCell193.setCellValue("Target No");
		headerCell193.setCellStyle(style20);

		headerCell194.setCellValue("Amt");
		headerCell194.setCellStyle(style20);

		headerCell195.setCellValue("Remark");
		headerCell195.setCellStyle(style20);

		headerCell196.setCellValue("Reason");
		headerCell196.setCellStyle(style20);

		headerCell197.setCellValue("Approvel");
		headerCell197.setCellStyle(style20);

		headerCell198.setCellValue("TOF form");
		headerCell198.setCellStyle(style20);

		headerCell199.setCellValue("Name");
		headerCell199.setCellStyle(style20);

		headerCell200.setCellValue("Suspence Amt");
		headerCell200.setCellStyle(style20);

		headerCell201.setCellValue("Status");
		headerCell201.setCellStyle(style20);

		headerCell202.setCellValue("AC");
		headerCell202.setCellStyle(style20);

		headerCell203.setCellValue("PRN");
		headerCell203.setCellStyle(style20);

		headerCell204.setCellValue("TDS");
		headerCell204.setCellStyle(style20);

		headerCell205.setCellValue("CALL ID");
		headerCell205.setCellStyle(style20);

		headerCell206.setCellValue("SOURCE");
		headerCell206.setCellStyle(style20);

		headerCell207.setCellValue("Remark");
		headerCell207.setCellStyle(style20);

		headerCell208.setCellValue("Prodcode");
		headerCell208.setCellStyle(style20);

		headerCell209.setCellValue("Receipt No");
		headerCell209.setCellStyle(style20);

		headerCell210.setCellValue("Custid");
		headerCell210.setCellStyle(style20);


//		headerCell187.setCellValue("Callid");
//		headerCell187.setCellStyle(style20);
//
//		headerCell188.setCellValue("Dateassign");
//		headerCell188.setCellStyle(style20);
//
//		headerCell189.setCellValue("Assignedby");
//		headerCell189.setCellStyle(style20);
//
//		headerCell190.setCellValue("Assignee");
//		headerCell190.setCellStyle(style20);
//
//		headerCell191.setCellValue("Calltype");
//		headerCell191.setCellStyle(style20);
//
//		headerCell192.setCellValue("Subtype");
//		headerCell192.setCellStyle(style20);
//
//		headerCell193.setCellValue("Tracker");
//		headerCell193.setCellStyle(style20);
//
//		headerCell194.setCellValue("Callsource");
//		headerCell194.setCellStyle(style20);
//
//		headerCell195.setCellValue("Callsourceref");
//		headerCell195.setCellStyle(style20);
//
//		headerCell196.setCellValue("Committat");
//		headerCell196.setCellStyle(style20);
//
//		headerCell197.setCellValue("Callcategory");
//		headerCell197.setCellStyle(style20);
//
//		headerCell198.setCellValue("Recvddate");
//		headerCell198.setCellStyle(style20);
//
//		headerCell199.setCellValue("Owner");
//		headerCell199.setCellStyle(style20);
//
//		headerCell200.setCellValue("Subset.Hni");
//		headerCell200.setCellStyle(style20);
//
//		headerCell201.setCellValue("Policyno");
//		headerCell201.setCellStyle(style20);
//
//		headerCell202.setCellValue("Applicationno");
//		headerCell202.setCellStyle(style20);
//
//		headerCell203.setCellValue("Closereason");
//		headerCell203.setCellStyle(style20);
//
//		headerCell204.setCellValue("Advisorname");
//		headerCell204.setCellStyle(style20);
//
//		headerCell205.setCellValue("Smname");
//		headerCell205.setCellStyle(style20);
//
//		headerCell206.setCellValue("Calldesc");
//		headerCell206.setCellStyle(style20);
//
//		headerCell207.setCellValue("Location1");
//		headerCell207.setCellStyle(style20);
//
//		headerCell208.setCellValue("Blackliststatus");
//		headerCell208.setCellStyle(style20);
//
//		headerCell209.setCellValue("Tatdate");
//		headerCell209.setCellStyle(style20);
//
//		headerCell210.setCellValue("Accmgr");
//		headerCell210.setCellStyle(style20);
//
//		headerCell211.setCellValue("Desc1");
//		headerCell211.setCellStyle(style20);
//
//		headerCell212.setCellValue("Groupname");
//		headerCell212.setCellStyle(style20);
//
//		headerCell213.setCellValue("Subgroup");
//		headerCell213.setCellStyle(style20);
//
//		headerCell214.setCellValue("Strfield2");
//		headerCell214.setCellStyle(style20);
//
//		headerCell215.setCellValue("Areacode");
//		headerCell215.setCellStyle(style20);
//
//		headerCell216.setCellValue("Nri");
//		headerCell216.setCellStyle(style20);
//
//		headerCell217.setCellValue("Agenttype");
//		headerCell217.setCellStyle(style20);
//
//		headerCell218.setCellValue("Srcappno");
//		headerCell218.setCellStyle(style20);
//
//		headerCell219.setCellValue("Srccntno");
//		headerCell219.setCellStyle(style20);
//
//		headerCell220.setCellValue("Target application no1");
//		headerCell220.setCellStyle(style20);
//
//		headerCell221.setCellValue("Target contract no1");
//		headerCell221.setCellStyle(style20);
//
//		headerCell222.setCellValue("Amount for transfer1");
//		headerCell222.setCellStyle(style20);
//
//		headerCell223.setCellValue("Target application no2");
//		headerCell223.setCellStyle(style20);
//
//		headerCell224.setCellValue("Target contract no2");
//		headerCell224.setCellStyle(style20);
//
//		headerCell225.setCellValue("Amount for transfer2");
//		headerCell225.setCellStyle(style20);
//
//		headerCell226.setCellValue("Target application no3");
//		headerCell226.setCellStyle(style20);
//
//		headerCell227.setCellValue("Target contract no3");
//		headerCell227.setCellStyle(style20);
//
//		headerCell228.setCellValue("Amount for transfer3");
//		headerCell228.setCellStyle(style20);
//
//		headerCell229.setCellValue("Amount for excess refund");
//		headerCell229.setCellStyle(style20);
//
//		headerCell230.setCellValue("Chqno");
//		headerCell230.setCellStyle(style20);
//
//		headerCell231.setCellValue("Amount");
//		headerCell231.setCellStyle(style20);
//
//		headerCell232.setCellValue("Cheque defaced");
//		headerCell232.setCellStyle(style20);
//
//		headerCell233.setCellValue("Agentid");
//		headerCell233.setCellStyle(style20);
//
//		headerCell234.setCellValue("Prod Desc");
//		headerCell234.setCellStyle(style20);
//
//		headerCell235.setCellValue("Dbo Custmaster.Hni");
//		headerCell235.setCellStyle(style20);
//
//		headerCell236.setCellValue("Vipindicator");
//		headerCell236.setCellStyle(style20);
//
//		headerCell237.setCellValue("Firstname");
//		headerCell237.setCellStyle(style20);
//
//		headerCell238.setCellValue("Lastname");
//		headerCell238.setCellStyle(style20);
//
//		headerCell239.setCellValue("Status");
//		headerCell239.setCellStyle(style20);
//
//		headerCell240.setCellValue("Source of Business");
//		headerCell240.setCellStyle(style20);
//
//		headerCell241.setCellValue("Date of Death");
//		headerCell241.setCellStyle(style20);
//
//		headerCell242.setCellValue("Assignee Tag");
//		headerCell242.setCellStyle(style20);
//
//		headerCell243.setCellValue("Product 1");
//		headerCell243.setCellStyle(style20);
//
//		headerCell244.setCellValue("Rainvest Tag");
//		headerCell244.setCellStyle(style20);
//
//		headerCell245.setCellValue("Product 2");
//		headerCell245.setCellStyle(style20);
//
//		headerCell246.setCellValue("S2S Propensity");
//		headerCell246.setCellStyle(style20);
//
//		headerCell247.setCellValue("DNP Indi");
//		headerCell247.setCellStyle(style20);
//
//		headerCell248.setCellValue("BranchCode");
//		headerCell248.setCellStyle(style20);
//
//		headerCell249.setCellValue("Channel1");
//		headerCell249.setCellStyle(style20);
//
//		headerCell250.setCellValue("Channel10");
//		headerCell250.setCellStyle(style20);
//
//		headerCell251.setCellValue("Channel9");
//		headerCell251.setCellStyle(style20);
//
//		headerCell252.setCellValue("Channel13");
//		headerCell252.setCellStyle(style20);
//
//		headerCell253.setCellValue("Channel");
//		headerCell253.setCellStyle(style20);
//
//		headerCell254.setCellValue("Target Channel 10");
//		headerCell254.setCellStyle(style20);
//
//		headerCell255.setCellValue("Target Channel 10 Final");
//		headerCell255.setCellStyle(style20);
//
//		headerCell256.setCellValue("Target Channel13");
//		headerCell256.setCellStyle(style20);
//
//		headerCell257.setCellValue("Target Channel 13 Final");
//		headerCell257.setCellStyle(style20);
//
//		headerCell258.setCellValue("Target Structure");
//		headerCell258.setCellStyle(style20);
//
//		headerCell259.setCellValue("Target Product Category Final");
//		headerCell259.setCellStyle(style20);
//
//		headerCell260.setCellValue("Sales Zone");
//		headerCell260.setCellStyle(style20);
//
//		headerCell261.setCellValue("Sales State");
//		headerCell261.setCellStyle(style20);
//
//		headerCell262.setCellValue("Approver");
//		headerCell262.setCellStyle(style20);
//
//		headerCell263.setCellValue("Approver 2");
//		headerCell263.setCellStyle(style20);
//
//		headerCell264.setCellValue("Approver DNP Renewal");
//		headerCell264.setCellStyle(style20);
//
//		headerCell265.setCellValue("FV");
//		headerCell265.setCellStyle(style20);
//
//		headerCell266.setCellValue("SV");
//		headerCell266.setCellStyle(style20);

		
//		List<TioReportModel> transactionList3 = tofexportservice.tofFreshExport(startdate, enddate);
//		for (int row = 1; row <= transactionList3.size(); row++) {
//			XSSFRow empDataRow = sheet3.createRow(row);
//			
//			XSSFCell callid = empDataRow.createCell(0);
//			XSSFCell dateassign = empDataRow.createCell(1);
//			XSSFCell assignedby = empDataRow.createCell(2);
//			XSSFCell assignee = empDataRow.createCell(3);
//			XSSFCell calltype = empDataRow.createCell(4);
//			XSSFCell subtype = empDataRow.createCell(5);
//			XSSFCell tracker = empDataRow.createCell(6);
//			XSSFCell callsource = empDataRow.createCell(7);
//			XSSFCell callsourceref = empDataRow.createCell(8);
//			XSSFCell committat = empDataRow.createCell(9);
//			XSSFCell callcategory = empDataRow.createCell(10);
//			XSSFCell recvddate = empDataRow.createCell(11);
//			XSSFCell owner = empDataRow.createCell(12);
//			XSSFCell subsetHni = empDataRow.createCell(13);
//			XSSFCell policyno = empDataRow.createCell(14);
//			XSSFCell applicationno = empDataRow.createCell(15);
//			XSSFCell closereason = empDataRow.createCell(16);
//			XSSFCell advisorname = empDataRow.createCell(17);
//			XSSFCell smname = empDataRow.createCell(18);
//			XSSFCell calldesc = empDataRow.createCell(19);
//			XSSFCell location1 = empDataRow.createCell(20);
//			XSSFCell blackliststatus = empDataRow.createCell(21);
//			XSSFCell tatdate = empDataRow.createCell(22);
//			XSSFCell accmgr = empDataRow.createCell(23);
//			XSSFCell desc1 = empDataRow.createCell(24);
//			XSSFCell groupname = empDataRow.createCell(25);
//			XSSFCell subgroup = empDataRow.createCell(26);
//			XSSFCell strfield2 = empDataRow.createCell(27);
//			XSSFCell areacode = empDataRow.createCell(28);
//			XSSFCell nri = empDataRow.createCell(29);
//			XSSFCell agenttype = empDataRow.createCell(30);
//			XSSFCell srcappno = empDataRow.createCell(31);
//			XSSFCell srccntno = empDataRow.createCell(32);
//			XSSFCell targetApplicationNo1 = empDataRow.createCell(33);
//			XSSFCell targetContractNo1 = empDataRow.createCell(34);
//			XSSFCell amountForTransfer1 = empDataRow.createCell(35);
//			XSSFCell targetApplicationNo2 = empDataRow.createCell(36);
//			XSSFCell targetContractNo2 = empDataRow.createCell(37);
//			XSSFCell amountForTransfer2 = empDataRow.createCell(38);
//			XSSFCell targetApplicationNo3 = empDataRow.createCell(39);
//			XSSFCell targetContractNo3 = empDataRow.createCell(40);
//			XSSFCell amountForTransfer3 = empDataRow.createCell(41);
//			XSSFCell amountForExcessRefund = empDataRow.createCell(42);
//			XSSFCell chqno = empDataRow.createCell(43);
//			XSSFCell amount = empDataRow.createCell(44);
//			XSSFCell chequeDefaced = empDataRow.createCell(45);
//			XSSFCell agentid = empDataRow.createCell(46);
//			XSSFCell prodDesc = empDataRow.createCell(47);
//			XSSFCell dboCustmasterHni = empDataRow.createCell(48);
//			XSSFCell vipindicator = empDataRow.createCell(49);
//			XSSFCell firstname = empDataRow.createCell(50);
//			XSSFCell lastname = empDataRow.createCell(51);
//			XSSFCell status = empDataRow.createCell(52);
//			XSSFCell sourceOfBusiness = empDataRow.createCell(53);
//			XSSFCell dateOfDeath = empDataRow.createCell(54);
//			XSSFCell assigneeTag = empDataRow.createCell(55);
//			XSSFCell product1 = empDataRow.createCell(56);
//			XSSFCell rainvestTag = empDataRow.createCell(57);
//			XSSFCell product2 = empDataRow.createCell(58);
//			XSSFCell s2sPropensity = empDataRow.createCell(59);
//			XSSFCell dnpIndi = empDataRow.createCell(60);
//			XSSFCell branchCode = empDataRow.createCell(61);
//			XSSFCell channel1 = empDataRow.createCell(62);
//			XSSFCell channel10 = empDataRow.createCell(63);
//			XSSFCell channel9 = empDataRow.createCell(64);
//			XSSFCell channel13 = empDataRow.createCell(65);
//			XSSFCell channel = empDataRow.createCell(66);
//			XSSFCell targetChannel10 = empDataRow.createCell(67);
//			XSSFCell targetChannel10Final = empDataRow.createCell(68);
//			XSSFCell targetChannel13 = empDataRow.createCell(69);
//			XSSFCell targetChannel13Final = empDataRow.createCell(70);
//			XSSFCell targetStructure = empDataRow.createCell(71);
//			XSSFCell targetProductCategoryFinal = empDataRow.createCell(72);
//			XSSFCell salesZone = empDataRow.createCell(73);
//			XSSFCell salesState = empDataRow.createCell(74);
//			XSSFCell approver = empDataRow.createCell(75);
//			XSSFCell approver2 = empDataRow.createCell(76);
//			XSSFCell approverDNPRenewal = empDataRow.createCell(77);
//			XSSFCell fv = empDataRow.createCell(78);
//			XSSFCell sv = empDataRow.createCell(79);
//
//		
//
//			callid.setCellValue(transactionList3.get(row - 1).getCallId());
//			dateassign.setCellValue(transactionList3.get(row - 1).getDateAssign());
//			assignedby.setCellValue(transactionList3.get(row - 1).getAssignedBy());
//			assignee.setCellValue(transactionList3.get(row - 1).getAssignee());
//			calltype.setCellValue(transactionList3.get(row - 1).getCallType());
//			subtype.setCellValue(transactionList3.get(row - 1).getSubtype());
//			tracker.setCellValue(transactionList3.get(row - 1).getTracker());
//			callsource.setCellValue(transactionList3.get(row - 1).getCallSource());
//			callsourceref.setCellValue(transactionList3.get(row - 1).getCallSourceRef());
//			committat.setCellValue(transactionList3.get(row - 1).getCommitTat());
//			callcategory.setCellValue(transactionList3.get(row - 1).getCallCategory());
//			recvddate.setCellValue(transactionList3.get(row - 1).getRecvDDate());
//			owner.setCellValue(transactionList3.get(row - 1).getOwner());
//			subsetHni.setCellValue(transactionList3.get(row - 1).getSubsetHni());
//			policyno.setCellValue(transactionList3.get(row - 1).getPolicyNo());
//			applicationno.setCellValue(transactionList3.get(row - 1).getApplicationNo());
//			closereason.setCellValue(transactionList3.get(row - 1).getCloseReason());
//			advisorname.setCellValue(transactionList3.get(row - 1).getAdvisorName());
//			smname.setCellValue(transactionList3.get(row - 1).getSmName());
//			calldesc.setCellValue(transactionList3.get(row - 1).getCallDesc());
//			location1.setCellValue(transactionList3.get(row - 1).getLocation1());
//			blackliststatus.setCellValue(transactionList3.get(row - 1).getBlacklistStatus());
//			tatdate.setCellValue(transactionList3.get(row - 1).getTatDate());
//			accmgr.setCellValue(transactionList3.get(row - 1).getAccMgr());
//			desc1.setCellValue(transactionList3.get(row - 1).getDesc1());
//			groupname.setCellValue(transactionList3.get(row - 1).getGroupName());
//			subgroup.setCellValue(transactionList3.get(row - 1).getSubGroup());
//			strfield2.setCellValue(transactionList3.get(row - 1).getStrField2());
//			areacode.setCellValue(transactionList3.get(row - 1).getAreaCode());
//			nri.setCellValue(transactionList3.get(row - 1).getNri());
//			agenttype.setCellValue(transactionList3.get(row - 1).getAgentType());
//			srcappno.setCellValue(transactionList3.get(row - 1).getSrcAppNo());
//			srccntno.setCellValue(transactionList3.get(row - 1).getSrcCntNo());
//			targetApplicationNo1.setCellValue(transactionList3.get(row - 1).getTargetApplicationNo1());
//			targetContractNo1.setCellValue(transactionList3.get(row - 1).getTargetContractNo1());
//			amountForTransfer1.setCellValue(transactionList3.get(row - 1).getAmountForTransfer1());
//			targetApplicationNo2.setCellValue(transactionList3.get(row - 1).getTargetApplicationNo2());
//			targetContractNo2.setCellValue(transactionList3.get(row - 1).getTargetContractNo2());
//			amountForTransfer2.setCellValue(transactionList3.get(row - 1).getAmountForTransfer2());
//			targetApplicationNo3.setCellValue(transactionList3.get(row - 1).getTargetApplicationNo3());
//			targetContractNo3.setCellValue(transactionList3.get(row - 1).getTargetContractNo3());
//			amountForTransfer3.setCellValue(transactionList3.get(row - 1).getAmountForTransfer3());
//			amountForExcessRefund.setCellValue(transactionList3.get(row - 1).getAmountForExcessRefund());
//			chqno.setCellValue(transactionList3.get(row - 1).getChqNo());
//			amount.setCellValue(transactionList3.get(row - 1).getAmount());
//			chequeDefaced.setCellValue(transactionList3.get(row - 1).getChequeDefaced());
//			agentid.setCellValue(transactionList3.get(row - 1).getAgentId());
//			prodDesc.setCellValue(transactionList3.get(row - 1).getProdDesc());
//			dboCustmasterHni.setCellValue(transactionList3.get(row - 1).getDboCustmasterHni());
//			vipindicator.setCellValue(transactionList3.get(row - 1).getVipIndicator());
//			firstname.setCellValue(transactionList3.get(row - 1).getFirstName());
//			lastname.setCellValue(transactionList3.get(row - 1).getLastName());
//			status.setCellValue(transactionList3.get(row - 1).getStatus());
//			sourceOfBusiness.setCellValue(transactionList3.get(row - 1).getSourceOfBusiness());
//			dateOfDeath.setCellValue(transactionList3.get(row - 1).getDateOfDeath());
//			assigneeTag.setCellValue(transactionList3.get(row - 1).getAssigneeTag());
//			product1.setCellValue(transactionList3.get(row - 1).getProduct1());
//			rainvestTag.setCellValue(transactionList3.get(row - 1).getRainvestTag());
//			product2.setCellValue(transactionList3.get(row - 1).getProduct2());
//			s2sPropensity.setCellValue(transactionList3.get(row - 1).getS2sPropensity());
//			dnpIndi.setCellValue(transactionList3.get(row - 1).getDnpIndi());
//			branchCode.setCellValue(transactionList3.get(row - 1).getBranchCode());
//			channel1.setCellValue(transactionList3.get(row - 1).getChannel1());
//			channel10.setCellValue(transactionList3.get(row - 1).getChannel10());
//			channel9.setCellValue(transactionList3.get(row - 1).getChannel9());
//			channel13.setCellValue(transactionList3.get(row - 1).getChannel13());
//			channel.setCellValue(transactionList3.get(row - 1).getChannel());
//			targetChannel10.setCellValue(transactionList3.get(row - 1).getTargetChannel10());
//			targetChannel10Final.setCellValue(transactionList3.get(row - 1).getTargetChannel10Final());
//			targetChannel13.setCellValue(transactionList3.get(row - 1).getTargetChannel13());
//			targetChannel13Final.setCellValue(transactionList3.get(row - 1).getTargetChannel13Final());
//			targetStructure.setCellValue(transactionList3.get(row - 1).getTargetStructure());
//			targetProductCategoryFinal.setCellValue(transactionList3.get(row - 1).getTargetProductCategoryFinal());
//			salesZone.setCellValue(transactionList3.get(row - 1).getSalesZone());
//			salesState.setCellValue(transactionList3.get(row - 1).getSalesState());
//			approver.setCellValue(transactionList3.get(row - 1).getApprover());
//			approver2.setCellValue(transactionList3.get(row - 1).getApprover2());
//			approverDNPRenewal.setCellValue(transactionList3.get(row - 1).getApproverDnpRenewal());
//			fv.setCellValue(transactionList3.get(row - 1).getFv());
//			sv.setCellValue(transactionList3.get(row - 1).getSv());


			

//			callid.setCellStyle(style11);
//			dateassign.setCellStyle(style11);
//			assignedby.setCellStyle(style11);
//			assignee.setCellStyle(style11);
//			calltype.setCellStyle(style11);
//			subtype.setCellStyle(style11);
//			tracker.setCellStyle(style11);
//			callsource.setCellStyle(style11);
//			callsourceref.setCellStyle(style11);
//			committat.setCellStyle(style11);
//			callcategory.setCellStyle(style11);
//			recvddate.setCellStyle(style11);
//			owner.setCellStyle(style11);
//			subsetHni.setCellStyle(style11);
//			policyno.setCellStyle(style11);
//			applicationno.setCellStyle(style11);
//			closereason.setCellStyle(style11);
//			advisorname.setCellStyle(style11);
//			smname.setCellStyle(style11);
//			calldesc.setCellStyle(style11);
//			location1.setCellStyle(style11);
//			blackliststatus.setCellStyle(style11);
//			tatdate.setCellStyle(style11);
//			accmgr.setCellStyle(style11);
//			desc1.setCellStyle(style11);
//			groupname.setCellStyle(style11);
//			subgroup.setCellStyle(style11);
//			strfield2.setCellStyle(style11);
//			areacode.setCellStyle(style11);
//			nri.setCellStyle(style11);
//			agenttype.setCellStyle(style11);
//			srcappno.setCellStyle(style11);
//			srccntno.setCellStyle(style11);
//			targetApplicationNo1.setCellStyle(style11);
//			targetContractNo1.setCellStyle(style11);
//			amountForTransfer1.setCellStyle(style11);
//			targetApplicationNo2.setCellStyle(style11);
//			targetContractNo2.setCellStyle(style11);
//			amountForTransfer2.setCellStyle(style11);
//			targetApplicationNo3.setCellStyle(style11);
//			targetContractNo3.setCellStyle(style11);
//			amountForTransfer3.setCellStyle(style11);
//			amountForExcessRefund.setCellStyle(style11);
//			chqno.setCellStyle(style11);
//			amount.setCellStyle(style11);
//			chequeDefaced.setCellStyle(style11);
//			agentid.setCellStyle(style11);
//			prodDesc.setCellStyle(style11);
//			dboCustmasterHni.setCellStyle(style11);
//			vipindicator.setCellStyle(style11);
//			firstname.setCellStyle(style11);
//			lastname.setCellStyle(style11);
//			status.setCellStyle(style11);
//			sourceOfBusiness.setCellStyle(style11);
//			dateOfDeath.setCellStyle(style11);
//			assigneeTag.setCellStyle(style11);
//			product1.setCellStyle(style11);
//			rainvestTag.setCellStyle(style11);
//			product2.setCellStyle(style11);
//			s2sPropensity.setCellStyle(style11);
//			dnpIndi.setCellStyle(style11);
//			branchCode.setCellStyle(style11);
//			channel1.setCellStyle(style11);
//			channel10.setCellStyle(style11);
//			channel9.setCellStyle(style11);
//			channel13.setCellStyle(style11);
//			channel.setCellStyle(style11);
//			targetChannel10.setCellStyle(style11);
//			targetChannel10Final.setCellStyle(style11);
//			targetChannel13.setCellStyle(style11);
//			targetChannel13Final.setCellStyle(style11);
//			targetStructure.setCellStyle(style11);
//			targetProductCategoryFinal.setCellStyle(style11);
//			salesZone.setCellStyle(style11);
//			salesState.setCellStyle(style11);
//			approver.setCellStyle(style11);
//			approver2.setCellStyle(style11);
//			approverDNPRenewal.setCellStyle(style11);
//			fv.setCellStyle(style11);
//			sv.setCellStyle(style11);
//			
			

			List<TofModel> transactionList3 = tofexportservice.tofFreshExport(startdate, enddate);
			for (int row = 1; row <= transactionList3.size(); row++) {
				XSSFRow empDataRow = sheet3.createRow(row);
				

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell dateassign = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callsource = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell advisorname = empDataRow.createCell(5);
			XSSFCell targetno = empDataRow.createCell(6);
			XSSFCell amt = empDataRow.createCell(7);
			XSSFCell remark = empDataRow.createCell(8);
			XSSFCell reason = empDataRow.createCell(9);
			XSSFCell approvel = empDataRow.createCell(10);
			XSSFCell tofform = empDataRow.createCell(11);
			XSSFCell name = empDataRow.createCell(12);
			XSSFCell suspenceamt = empDataRow.createCell(13);
			XSSFCell status = empDataRow.createCell(14);
			XSSFCell ac = empDataRow.createCell(15);
			XSSFCell prn = empDataRow.createCell(16);
			XSSFCell tds = empDataRow.createCell(17);
			XSSFCell callid2 = empDataRow.createCell(18);
			XSSFCell source = empDataRow.createCell(19);
			XSSFCell remark2 = empDataRow.createCell(20);
			XSSFCell prodcode = empDataRow.createCell(21);
			XSSFCell receiptno = empDataRow.createCell(22);
			XSSFCell custid = empDataRow.createCell(23);

		

			callid.setCellValue(transactionList3.get(row - 1).getCallid());
			dateassign.setCellValue(transactionList3.get(row - 1).getDateAssign());
			subtype.setCellValue(transactionList3.get(row - 1).getSubType());
			callsource.setCellValue(transactionList3.get(row - 1).getCallSource());
			policyno.setCellValue(transactionList3.get(row - 1).getPolicyNo());
			advisorname.setCellValue(transactionList3.get(row - 1).getAdvisorName());
			targetno.setCellValue(transactionList3.get(row - 1).getTargetNo());
			amt.setCellValue(transactionList3.get(row - 1).getAmt());
			remark.setCellValue(transactionList3.get(row - 1).getRemark());
			reason.setCellValue(transactionList3.get(row - 1).getReason());
			approvel.setCellValue(transactionList3.get(row - 1).getApproval());
			tofform.setCellValue(transactionList3.get(row - 1).getTofForm());
			name.setCellValue(transactionList3.get(row - 1).getName());
			suspenceamt.setCellValue(transactionList3.get(row - 1).getSuspenseAmt());
			status.setCellValue(transactionList3.get(row - 1).getStatus());
			ac.setCellValue(transactionList3.get(row - 1).getAc());
			prn.setCellValue(transactionList3.get(row - 1).getPrn());
			tds.setCellValue(transactionList3.get(row - 1).getTds());
			callid2.setCellValue(transactionList3.get(row - 1).getCallId());   
			source.setCellValue(transactionList3.get(row - 1).getSource());
			remark2.setCellValue(transactionList3.get(row - 1).getRemark2());   
			prodcode.setCellValue(transactionList3.get(row - 1).getProdCode());
			receiptno.setCellValue(transactionList3.get(row - 1).getReceiptNo());
			custid.setCellValue(transactionList3.get(row - 1).getCustId());

			

			callid.setCellStyle(style11);
			dateassign.setCellStyle(style11);
			subtype.setCellStyle(style11);
			callsource.setCellStyle(style11);
			policyno.setCellStyle(style11);
			advisorname.setCellStyle(style11);
			targetno.setCellStyle(style11);
			amt.setCellStyle(style11);
			remark.setCellStyle(style11);
			reason.setCellStyle(style11);
			approvel.setCellStyle(style11);
			tofform.setCellStyle(style11);
			name.setCellStyle(style11);
			suspenceamt.setCellStyle(style11);
			status.setCellStyle(style11);
			ac.setCellStyle(style11);
			prn.setCellStyle(style11);
			tds.setCellStyle(style11);
			callid2.setCellStyle(style11);
			source.setCellStyle(style11);
			remark2.setCellStyle(style11);
			prodcode.setCellStyle(style11);
			receiptno.setCellStyle(style11);
			custid.setCellStyle(style11);




		}

		XSSFSheet sheet4 = workbook.createSheet("RENEWAL");
		XSSFRow rowHeader4 = sheet4.createRow(0);
		
		
		
		XSSFCell headerCell268 = rowHeader4.createCell(0);
		XSSFCell headerCell269 = rowHeader4.createCell(1);
		XSSFCell headerCell270 = rowHeader4.createCell(2);
		XSSFCell headerCell271 = rowHeader4.createCell(3);
		XSSFCell headerCell272 = rowHeader4.createCell(4);
		XSSFCell headerCell273 = rowHeader4.createCell(5);
		XSSFCell headerCell274 = rowHeader4.createCell(6);
		XSSFCell headerCell275 = rowHeader4.createCell(7);
		XSSFCell headerCell276 = rowHeader4.createCell(8);
		XSSFCell headerCell277 = rowHeader4.createCell(9);
		XSSFCell headerCell278 = rowHeader4.createCell(10);
		XSSFCell headerCell279 = rowHeader4.createCell(11);
		XSSFCell headerCell280 = rowHeader4.createCell(12);
		XSSFCell headerCell281 = rowHeader4.createCell(13);
		XSSFCell headerCell282 = rowHeader4.createCell(14);
		XSSFCell headerCell283 = rowHeader4.createCell(15);
		XSSFCell headerCell284 = rowHeader4.createCell(16);
		XSSFCell headerCell285 = rowHeader4.createCell(17);
		XSSFCell headerCell286 = rowHeader4.createCell(18);
		XSSFCell headerCell287 = rowHeader4.createCell(19);
		XSSFCell headerCell288 = rowHeader4.createCell(20);
		XSSFCell headerCell289 = rowHeader4.createCell(21);
		XSSFCell headerCell290 = rowHeader4.createCell(22);
		XSSFCell headerCell291 = rowHeader4.createCell(23);
		XSSFCell headerCell292 = rowHeader4.createCell(24);
//		XSSFCell headerCell293 = rowHeader4.createCell(25);
//		XSSFCell headerCell294 = rowHeader4.createCell(26);
//		XSSFCell headerCell295 = rowHeader4.createCell(27);
//		XSSFCell headerCell296 = rowHeader4.createCell(28);
//		XSSFCell headerCell297 = rowHeader4.createCell(29);
//		XSSFCell headerCell298 = rowHeader4.createCell(30);
//		XSSFCell headerCell299 = rowHeader4.createCell(31);
//		XSSFCell headerCell300 = rowHeader4.createCell(32);
//		XSSFCell headerCell301 = rowHeader4.createCell(33);
//		XSSFCell headerCell302 = rowHeader4.createCell(34);
//		XSSFCell headerCell303 = rowHeader4.createCell(35);
//		XSSFCell headerCell304 = rowHeader4.createCell(36);
//		XSSFCell headerCell305 = rowHeader4.createCell(37);
//		XSSFCell headerCell306 = rowHeader4.createCell(38);
//		XSSFCell headerCell307 = rowHeader4.createCell(39);
//		XSSFCell headerCell308 = rowHeader4.createCell(40);
//		XSSFCell headerCell309 = rowHeader4.createCell(41);
//		XSSFCell headerCell310 = rowHeader4.createCell(42);
//		XSSFCell headerCell311 = rowHeader4.createCell(43);
//		XSSFCell headerCell312 = rowHeader4.createCell(44);
//		XSSFCell headerCell313 = rowHeader4.createCell(45);
//		XSSFCell headerCell314 = rowHeader4.createCell(46);
//		XSSFCell headerCell315 = rowHeader4.createCell(47);
//		XSSFCell headerCell316 = rowHeader4.createCell(48);
//		XSSFCell headerCell317 = rowHeader4.createCell(49);
//		XSSFCell headerCell318 = rowHeader4.createCell(50);
//		XSSFCell headerCell319 = rowHeader4.createCell(51);
//		XSSFCell headerCell320 = rowHeader4.createCell(52);
//		XSSFCell headerCell321 = rowHeader4.createCell(53);
//		XSSFCell headerCell322 = rowHeader4.createCell(54);
//		XSSFCell headerCell323 = rowHeader4.createCell(55);
//		XSSFCell headerCell324 = rowHeader4.createCell(56);
//		XSSFCell headerCell325 = rowHeader4.createCell(57);
//		XSSFCell headerCell326 = rowHeader4.createCell(58);
//		XSSFCell headerCell327 = rowHeader4.createCell(59);
//		XSSFCell headerCell328 = rowHeader4.createCell(60);
//		XSSFCell headerCell329 = rowHeader4.createCell(61);
//		XSSFCell headerCell330 = rowHeader4.createCell(62);
//		XSSFCell headerCell331 = rowHeader4.createCell(63);
//		XSSFCell headerCell332 = rowHeader4.createCell(64);
//		XSSFCell headerCell333 = rowHeader4.createCell(65);
//		XSSFCell headerCell334 = rowHeader4.createCell(66);
//		XSSFCell headerCell335 = rowHeader4.createCell(67);
//		XSSFCell headerCell336 = rowHeader4.createCell(68);
//		XSSFCell headerCell337 = rowHeader4.createCell(69);
//		XSSFCell headerCell338 = rowHeader4.createCell(70);
//		XSSFCell headerCell339 = rowHeader4.createCell(71);
//		XSSFCell headerCell340 = rowHeader4.createCell(72);
//		XSSFCell headerCell341 = rowHeader4.createCell(73);
//		XSSFCell headerCell342 = rowHeader4.createCell(74);
//		XSSFCell headerCell343 = rowHeader4.createCell(75);
//		XSSFCell headerCell344 = rowHeader4.createCell(76);
//		XSSFCell headerCell345 = rowHeader4.createCell(77);
//		XSSFCell headerCell346 = rowHeader4.createCell(78);
//		XSSFCell headerCell347 = rowHeader4.createCell(79);
//
		


		XSSFFont font20 = workbook.createFont();
		font20.setFontName("Mulish SemiBold");
		font20.setFontHeightInPoints((short) 11);
		font20.setBold(false);

		XSSFFont font21 = workbook.createFont();
		font21.setFontName("Mulish SemiBold");
		font21.setColor(IndexedColors.WHITE.getIndex());
		font21.setBold(true);
		font21.setFontHeightInPoints((short) 11);

//		DataFormat fmt51 = workbook.createDataFormat();
//		CellStyle cellStyle11 = workbook.createCellStyle();
//		cellStyle11.setDataFormat(fmt51.getFormat("@"));

		XSSFCellStyle style50 = workbook.createCellStyle();
		style50.setFont(font21);
//		style20.setDataFormat(fmt21.getFormat("@"));
		style50.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style50.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style50.setBorderTop(BorderStyle.THIN);
		style50.setBorderBottom(BorderStyle.THIN);
		style50.setBorderRight(BorderStyle.THIN);
		style50.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style51 = workbook.createCellStyle();
		style51.setFont(font20);
//		style21.setDataFormat(fmt21.getFormat("@"));
		style51.setBorderTop(BorderStyle.THIN);
		style51.setBorderBottom(BorderStyle.THIN);
		style51.setBorderRight(BorderStyle.THIN);
		style51.setBorderLeft(BorderStyle.THIN);
		
		
		headerCell268.setCellValue("Callid");
		headerCell268.setCellStyle(style20);

		headerCell269.setCellValue("Dateassign");
		headerCell269.setCellStyle(style20);

		headerCell270.setCellValue("Subtype");
		headerCell270.setCellStyle(style20);

		headerCell271.setCellValue("Callsource");
		headerCell271.setCellStyle(style20);

		headerCell272.setCellValue("Policyno");
		headerCell272.setCellStyle(style20);

		headerCell273.setCellValue("Advisorname");
		headerCell273.setCellStyle(style20);

		headerCell274.setCellValue("Target No");
		headerCell274.setCellStyle(style20);

		headerCell275.setCellValue("Amt");
		headerCell275.setCellStyle(style20);

		headerCell276.setCellValue("Remark");
		headerCell276.setCellStyle(style20);

		headerCell277.setCellValue("Reason");
		headerCell277.setCellStyle(style20);

		headerCell278.setCellValue("Approvel");
		headerCell278.setCellStyle(style20);

		headerCell279.setCellValue("TOF form");
		headerCell279.setCellStyle(style20);

		headerCell280.setCellValue("Name");
		headerCell280.setCellStyle(style20);

		headerCell281.setCellValue("Suspence Amt");
		headerCell281.setCellStyle(style20);

		headerCell282.setCellValue("Status");
		headerCell282.setCellStyle(style20);

		headerCell283.setCellValue("AC");
		headerCell283.setCellStyle(style20);

		headerCell284.setCellValue("PRN");
		headerCell284.setCellStyle(style20);

		headerCell285.setCellValue("TDS");
		headerCell285.setCellStyle(style20);

		headerCell286.setCellValue("CALL ID");
		headerCell286.setCellStyle(style20);

		headerCell287.setCellValue("SOURCE");
		headerCell287.setCellStyle(style20);

		headerCell288.setCellValue("Remark");
		headerCell288.setCellStyle(style20);

		headerCell289.setCellValue("Prodcode");
		headerCell289.setCellStyle(style20);

		headerCell290.setCellValue("Receipt No");
		headerCell290.setCellStyle(style20);

		headerCell291.setCellValue("Custid");
		headerCell291.setCellStyle(style20);

		
		
		
		

//		headerCell268.setCellValue("Callid");
//		headerCell268.setCellStyle(style20);
//
//		headerCell269.setCellValue("Dateassign");
//		headerCell269.setCellStyle(style20);
//
//		headerCell270.setCellValue("Assignedby");
//		headerCell270.setCellStyle(style20);
//
//		headerCell271.setCellValue("Assignee");
//		headerCell271.setCellStyle(style20);
//
//		headerCell272.setCellValue("Calltype");
//		headerCell272.setCellStyle(style20);
//
//		headerCell273.setCellValue("Subtype");
//		headerCell273.setCellStyle(style20);
//
//		headerCell274.setCellValue("Tracker");
//		headerCell274.setCellStyle(style20);
//
//		headerCell275.setCellValue("Callsource");
//		headerCell275.setCellStyle(style20);
//
//		headerCell276.setCellValue("Callsourceref");
//		headerCell276.setCellStyle(style20);
//
//		headerCell277.setCellValue("Committat");
//		headerCell277.setCellStyle(style20);
//
//		headerCell278.setCellValue("Callcategory");
//		headerCell278.setCellStyle(style20);
//
//		headerCell279.setCellValue("Recvddate");
//		headerCell279.setCellStyle(style20);
//
//		headerCell280.setCellValue("Owner");
//		headerCell280.setCellStyle(style20);
//
//		headerCell281.setCellValue("Subset.Hni");
//		headerCell281.setCellStyle(style20);
//
//		headerCell282.setCellValue("Policyno");
//		headerCell282.setCellStyle(style20);
//
//		headerCell283.setCellValue("Applicationno");
//		headerCell283.setCellStyle(style20);
//
//		headerCell284.setCellValue("Closereason");
//		headerCell284.setCellStyle(style20);
//
//		headerCell285.setCellValue("Advisorname");
//		headerCell285.setCellStyle(style20);
//
//		headerCell286.setCellValue("Smname");
//		headerCell286.setCellStyle(style20);
//
//		headerCell287.setCellValue("Calldesc");
//		headerCell287.setCellStyle(style20);
//
//		headerCell288.setCellValue("Location1");
//		headerCell288.setCellStyle(style20);
//
//		headerCell289.setCellValue("Blackliststatus");
//		headerCell289.setCellStyle(style20);
//
//		headerCell290.setCellValue("Tatdate");
//		headerCell290.setCellStyle(style20);
//
//		headerCell291.setCellValue("Accmgr");
//		headerCell291.setCellStyle(style20);
//
//		headerCell292.setCellValue("Desc1");
//		headerCell292.setCellStyle(style20);
//
//		headerCell293.setCellValue("Groupname");
//		headerCell293.setCellStyle(style20);
//
//		headerCell294.setCellValue("Subgroup");
//		headerCell294.setCellStyle(style20);
//
//		headerCell295.setCellValue("Strfield2");
//		headerCell295.setCellStyle(style20);
//
//		headerCell296.setCellValue("Areacode");
//		headerCell296.setCellStyle(style20);
//
//		headerCell297.setCellValue("Nri");
//		headerCell297.setCellStyle(style20);
//
//		headerCell298.setCellValue("Agenttype");
//		headerCell298.setCellStyle(style20);
//
//		headerCell299.setCellValue("Srcappno");
//		headerCell299.setCellStyle(style20);
//
//		headerCell300.setCellValue("Srccntno");
//		headerCell300.setCellStyle(style20);
//
//		headerCell301.setCellValue("Target application no1");
//		headerCell301.setCellStyle(style20);
//
//		headerCell302.setCellValue("Target contract no1");
//		headerCell302.setCellStyle(style20);
//
//		headerCell303.setCellValue("Amount for transfer1");
//		headerCell303.setCellStyle(style20);
//
//		headerCell304.setCellValue("Target application no2");
//		headerCell304.setCellStyle(style20);
//
//		headerCell305.setCellValue("Target contract no2");
//		headerCell305.setCellStyle(style20);
//
//		headerCell306.setCellValue("Amount for transfer2");
//		headerCell306.setCellStyle(style20);
//
//		headerCell307.setCellValue("Target application no3");
//		headerCell307.setCellStyle(style20);
//
//		headerCell308.setCellValue("Target contract no3");
//		headerCell308.setCellStyle(style20);
//
//		headerCell309.setCellValue("Amount for transfer3");
//		headerCell309.setCellStyle(style20);
//
//		headerCell310.setCellValue("Amount for excess refund");
//		headerCell310.setCellStyle(style20);
//
//		headerCell311.setCellValue("Chqno");
//		headerCell311.setCellStyle(style20);
//
//		headerCell312.setCellValue("Amount");
//		headerCell312.setCellStyle(style20);
//
//		headerCell313.setCellValue("Cheque defaced");
//		headerCell313.setCellStyle(style20);
//
//		headerCell314.setCellValue("Agentid");
//		headerCell314.setCellStyle(style20);
//
//		headerCell315.setCellValue("Prod Desc");
//		headerCell315.setCellStyle(style20);
//
//		headerCell316.setCellValue("Dbo Custmaster.Hni");
//		headerCell316.setCellStyle(style20);
//
//		headerCell317.setCellValue("Vipindicator");
//		headerCell317.setCellStyle(style20);
//
//		headerCell318.setCellValue("Firstname");
//		headerCell318.setCellStyle(style20);
//
//		headerCell319.setCellValue("Lastname");
//		headerCell319.setCellStyle(style20);
//
//		headerCell320.setCellValue("Status");
//		headerCell320.setCellStyle(style20);
//
//		headerCell321.setCellValue("Source of Business");
//		headerCell321.setCellStyle(style20);
//
//		headerCell322.setCellValue("Date of Death");
//		headerCell322.setCellStyle(style20);
//
//		headerCell323.setCellValue("Assignee Tag");
//		headerCell323.setCellStyle(style20);
//
//		headerCell324.setCellValue("Product 1");
//		headerCell324.setCellStyle(style20);
//
//		headerCell325.setCellValue("Rainvest Tag");
//		headerCell325.setCellStyle(style20);
//
//		headerCell326.setCellValue("Product 2");
//		headerCell326.setCellStyle(style20);
//
//		headerCell327.setCellValue("S2S Propensity");
//		headerCell327.setCellStyle(style20);
//
//		headerCell328.setCellValue("DNP Indi");
//		headerCell328.setCellStyle(style20);
//
//		headerCell329.setCellValue("BranchCode");
//		headerCell329.setCellStyle(style20);
//
//		headerCell330.setCellValue("Channel1");
//		headerCell330.setCellStyle(style20);
//
//		headerCell331.setCellValue("Channel10");
//		headerCell331.setCellStyle(style20);
//
//		headerCell332.setCellValue("Channel9");
//		headerCell332.setCellStyle(style20);
//
//		headerCell333.setCellValue("Channel13");
//		headerCell333.setCellStyle(style20);
//
//		headerCell334.setCellValue("Channel");
//		headerCell334.setCellStyle(style20);
//
//		headerCell335.setCellValue("Target Channel 10");
//		headerCell335.setCellStyle(style20);
//
//		headerCell336.setCellValue("Target Channel 10 Final");
//		headerCell336.setCellStyle(style20);
//
//		headerCell337.setCellValue("Target Channel13");
//		headerCell337.setCellStyle(style20);
//
//		headerCell338.setCellValue("Target Channel 13 Final");
//		headerCell338.setCellStyle(style20);
//
//		headerCell339.setCellValue("Target Structure");
//		headerCell339.setCellStyle(style20);
//
//		headerCell340.setCellValue("Target Product Category Final");
//		headerCell340.setCellStyle(style20);
//
//		headerCell341.setCellValue("Sales Zone");
//		headerCell341.setCellStyle(style20);
//
//		headerCell342.setCellValue("Sales State");
//		headerCell342.setCellStyle(style20);
//
//		headerCell343.setCellValue("Approver");
//		headerCell343.setCellStyle(style20);
//
//		headerCell344.setCellValue("Approver 2");
//		headerCell344.setCellStyle(style20);
//
//		headerCell345.setCellValue("Approver DNP Renewal");
//		headerCell345.setCellStyle(style20);
//
//		headerCell346.setCellValue("FV");
//		headerCell346.setCellStyle(style20);
//
//		headerCell347.setCellValue("SV");
//		headerCell347.setCellStyle(style20);

		
		List<TofModel> transactionList4 = tofexportservice.tofRenewalExport(startdate, enddate);
		for (int row = 1; row <= transactionList4.size(); row++) {
			XSSFRow empDataRow = sheet4.createRow(row);
			

			
			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell dateassign = empDataRow.createCell(1);
			XSSFCell subtype = empDataRow.createCell(2);
			XSSFCell callsource = empDataRow.createCell(3);
			XSSFCell policyno = empDataRow.createCell(4);
			XSSFCell advisorname = empDataRow.createCell(5);
			XSSFCell targetno = empDataRow.createCell(6);
			XSSFCell amt = empDataRow.createCell(7);
			XSSFCell remark = empDataRow.createCell(8);
			XSSFCell reason = empDataRow.createCell(9);
			XSSFCell approvel = empDataRow.createCell(10);
			XSSFCell tofform = empDataRow.createCell(11);
			XSSFCell name = empDataRow.createCell(12);
			XSSFCell suspenceamt = empDataRow.createCell(13);
			XSSFCell status = empDataRow.createCell(14);
			XSSFCell ac = empDataRow.createCell(15);
			XSSFCell prn = empDataRow.createCell(16);
			XSSFCell tds = empDataRow.createCell(17);
			XSSFCell callid2 = empDataRow.createCell(18);
			XSSFCell source = empDataRow.createCell(19);
			XSSFCell remark2 = empDataRow.createCell(20);
			XSSFCell prodcode = empDataRow.createCell(21);
			XSSFCell receiptno = empDataRow.createCell(22);
			XSSFCell custid = empDataRow.createCell(23);

		

			callid.setCellValue(transactionList4.get(row - 1).getCallid());
			dateassign.setCellValue(transactionList4.get(row - 1).getDateAssign());
			subtype.setCellValue(transactionList4.get(row - 1).getSubType());
			callsource.setCellValue(transactionList4.get(row - 1).getCallSource());
			policyno.setCellValue(transactionList4.get(row - 1).getPolicyNo());
			advisorname.setCellValue(transactionList4.get(row - 1).getAdvisorName());
			targetno.setCellValue(transactionList4.get(row - 1).getTargetNo());
			amt.setCellValue(transactionList4.get(row - 1).getAmt());
			remark.setCellValue(transactionList4.get(row - 1).getRemark());
			reason.setCellValue(transactionList4.get(row - 1).getReason());
			approvel.setCellValue(transactionList4.get(row - 1).getApproval());
			tofform.setCellValue(transactionList4.get(row - 1).getTofForm());
			name.setCellValue(transactionList4.get(row - 1).getName());
			suspenceamt.setCellValue(transactionList4.get(row - 1).getSuspenseAmt());
			status.setCellValue(transactionList4.get(row - 1).getStatus());
			ac.setCellValue(transactionList4.get(row - 1).getAc());
			prn.setCellValue(transactionList4.get(row - 1).getPrn());
			tds.setCellValue(transactionList4.get(row - 1).getTds());
			callid2.setCellValue(transactionList4.get(row - 1).getCallId());   
			source.setCellValue(transactionList4.get(row - 1).getSource());
			remark2.setCellValue(transactionList4.get(row - 1).getRemark2());   
			prodcode.setCellValue(transactionList4.get(row - 1).getProdCode());
			receiptno.setCellValue(transactionList4.get(row - 1).getReceiptNo());
			custid.setCellValue(transactionList4.get(row - 1).getCustId());

			



		callid.setCellStyle(style11);
		dateassign.setCellStyle(style11);
		subtype.setCellStyle(style11);
		callsource.setCellStyle(style11);
		policyno.setCellStyle(style11);
		advisorname.setCellStyle(style11);
		targetno.setCellStyle(style11);
		amt.setCellStyle(style11);
		remark.setCellStyle(style11);
		reason.setCellStyle(style11);
		approvel.setCellStyle(style11);
		tofform.setCellStyle(style11);
		name.setCellStyle(style11);
		suspenceamt.setCellStyle(style11);
		status.setCellStyle(style11);
		ac.setCellStyle(style11);
		prn.setCellStyle(style11);
		tds.setCellStyle(style11);
		callid2.setCellStyle(style11);
		source.setCellStyle(style11);
		remark2.setCellStyle(style11);
		prodcode.setCellStyle(style11);
		receiptno.setCellStyle(style11);
		custid.setCellStyle(style11);

		

//		List<TioReportModel> transactionList4 = tofexportservice.tofRenewalExport(startdate, enddate);
//		for (int row = 1; row <= transactionList4.size(); row++) {
//			XSSFRow empDataRow = sheet4.createRow(row);
//			
//			XSSFCell callid = empDataRow.createCell(0);
//			XSSFCell dateassign = empDataRow.createCell(1);
//			XSSFCell assignedby = empDataRow.createCell(2);
//			XSSFCell assignee = empDataRow.createCell(3);
//			XSSFCell calltype = empDataRow.createCell(4);
//			XSSFCell subtype = empDataRow.createCell(5);
//			XSSFCell tracker = empDataRow.createCell(6);
//			XSSFCell callsource = empDataRow.createCell(7);
//			XSSFCell callsourceref = empDataRow.createCell(8);
//			XSSFCell committat = empDataRow.createCell(9);
//			XSSFCell callcategory = empDataRow.createCell(10);
//			XSSFCell recvddate = empDataRow.createCell(11);
//			XSSFCell owner = empDataRow.createCell(12);
//			XSSFCell subsetHni = empDataRow.createCell(13);
//			XSSFCell policyno = empDataRow.createCell(14);
//			XSSFCell applicationno = empDataRow.createCell(15);
//			XSSFCell closereason = empDataRow.createCell(16);
//			XSSFCell advisorname = empDataRow.createCell(17);
//			XSSFCell smname = empDataRow.createCell(18);
//			XSSFCell calldesc = empDataRow.createCell(19);
//			XSSFCell location1 = empDataRow.createCell(20);
//			XSSFCell blackliststatus = empDataRow.createCell(21);
//			XSSFCell tatdate = empDataRow.createCell(22);
//			XSSFCell accmgr = empDataRow.createCell(23);
//			XSSFCell desc1 = empDataRow.createCell(24);
//			XSSFCell groupname = empDataRow.createCell(25);
//			XSSFCell subgroup = empDataRow.createCell(26);
//			XSSFCell strfield2 = empDataRow.createCell(27);
//			XSSFCell areacode = empDataRow.createCell(28);
//			XSSFCell nri = empDataRow.createCell(29);
//			XSSFCell agenttype = empDataRow.createCell(30);
//			XSSFCell srcappno = empDataRow.createCell(31);
//			XSSFCell srccntno = empDataRow.createCell(32);
//			XSSFCell targetApplicationNo1 = empDataRow.createCell(33);
//			XSSFCell targetContractNo1 = empDataRow.createCell(34);
//			XSSFCell amountForTransfer1 = empDataRow.createCell(35);
//			XSSFCell targetApplicationNo2 = empDataRow.createCell(36);
//			XSSFCell targetContractNo2 = empDataRow.createCell(37);
//			XSSFCell amountForTransfer2 = empDataRow.createCell(38);
//			XSSFCell targetApplicationNo3 = empDataRow.createCell(39);
//			XSSFCell targetContractNo3 = empDataRow.createCell(40);
//			XSSFCell amountForTransfer3 = empDataRow.createCell(41);
//			XSSFCell amountForExcessRefund = empDataRow.createCell(42);
//			XSSFCell chqno = empDataRow.createCell(43);
//			XSSFCell amount = empDataRow.createCell(44);
//			XSSFCell chequeDefaced = empDataRow.createCell(45);
//			XSSFCell agentid = empDataRow.createCell(46);
//			XSSFCell prodDesc = empDataRow.createCell(47);
//			XSSFCell dboCustmasterHni = empDataRow.createCell(48);
//			XSSFCell vipindicator = empDataRow.createCell(49);
//			XSSFCell firstname = empDataRow.createCell(50);
//			XSSFCell lastname = empDataRow.createCell(51);
//			XSSFCell status = empDataRow.createCell(52);
//			XSSFCell sourceOfBusiness = empDataRow.createCell(53);
//			XSSFCell dateOfDeath = empDataRow.createCell(54);
//			XSSFCell assigneeTag = empDataRow.createCell(55);
//			XSSFCell product1 = empDataRow.createCell(56);
//			XSSFCell rainvestTag = empDataRow.createCell(57);
//			XSSFCell product2 = empDataRow.createCell(58);
//			XSSFCell s2sPropensity = empDataRow.createCell(59);
//			XSSFCell dnpIndi = empDataRow.createCell(60);
//			XSSFCell branchCode = empDataRow.createCell(61);
//			XSSFCell channel1 = empDataRow.createCell(62);
//			XSSFCell channel10 = empDataRow.createCell(63);
//			XSSFCell channel9 = empDataRow.createCell(64);
//			XSSFCell channel13 = empDataRow.createCell(65);
//			XSSFCell channel = empDataRow.createCell(66);
//			XSSFCell targetChannel10 = empDataRow.createCell(67);
//			XSSFCell targetChannel10Final = empDataRow.createCell(68);
//			XSSFCell targetChannel13 = empDataRow.createCell(69);
//			XSSFCell targetChannel13Final = empDataRow.createCell(70);
//			XSSFCell targetStructure = empDataRow.createCell(71);
//			XSSFCell targetProductCategoryFinal = empDataRow.createCell(72);
//			XSSFCell salesZone = empDataRow.createCell(73);
//			XSSFCell salesState = empDataRow.createCell(74);
//			XSSFCell approver = empDataRow.createCell(75);
//			XSSFCell approver2 = empDataRow.createCell(76);
//			XSSFCell approverDNPRenewal = empDataRow.createCell(77);
//			XSSFCell fv = empDataRow.createCell(78);
//			XSSFCell sv = empDataRow.createCell(79);
//
//		
//
//			callid.setCellValue(transactionList4.get(row - 1).getCallId());
//			dateassign.setCellValue(transactionList4.get(row - 1).getDateAssign());
//			assignedby.setCellValue(transactionList4.get(row - 1).getAssignedBy());
//			assignee.setCellValue(transactionList4.get(row - 1).getAssignee());
//			calltype.setCellValue(transactionList4.get(row - 1).getCallType());
//			subtype.setCellValue(transactionList4.get(row - 1).getSubtype());
//			tracker.setCellValue(transactionList4.get(row - 1).getTracker());
//			callsource.setCellValue(transactionList4.get(row - 1).getCallSource());
//			callsourceref.setCellValue(transactionList4.get(row - 1).getCallSourceRef());
//			committat.setCellValue(transactionList4.get(row - 1).getCommitTat());
//			callcategory.setCellValue(transactionList4.get(row - 1).getCallCategory());
//			recvddate.setCellValue(transactionList4.get(row - 1).getRecvDDate());
//			owner.setCellValue(transactionList4.get(row - 1).getOwner());
//			subsetHni.setCellValue(transactionList4.get(row - 1).getSubsetHni());
//			policyno.setCellValue(transactionList4.get(row - 1).getPolicyNo());
//			applicationno.setCellValue(transactionList4.get(row - 1).getApplicationNo());
//			closereason.setCellValue(transactionList4.get(row - 1).getCloseReason());
//			advisorname.setCellValue(transactionList4.get(row - 1).getAdvisorName());
//			smname.setCellValue(transactionList4.get(row - 1).getSmName());
//			calldesc.setCellValue(transactionList4.get(row - 1).getCallDesc());
//			location1.setCellValue(transactionList4.get(row - 1).getLocation1());
//			blackliststatus.setCellValue(transactionList4.get(row - 1).getBlacklistStatus());
//			tatdate.setCellValue(transactionList4.get(row - 1).getTatDate());
//			accmgr.setCellValue(transactionList4.get(row - 1).getAccMgr());
//			desc1.setCellValue(transactionList4.get(row - 1).getDesc1());
//			groupname.setCellValue(transactionList4.get(row - 1).getGroupName());
//			subgroup.setCellValue(transactionList4.get(row - 1).getSubGroup());
//			strfield2.setCellValue(transactionList4.get(row - 1).getStrField2());
//			areacode.setCellValue(transactionList4.get(row - 1).getAreaCode());
//			nri.setCellValue(transactionList4.get(row - 1).getNri());
//			agenttype.setCellValue(transactionList4.get(row - 1).getAgentType());
//			srcappno.setCellValue(transactionList4.get(row - 1).getSrcAppNo());
//			srccntno.setCellValue(transactionList4.get(row - 1).getSrcCntNo());
//			targetApplicationNo1.setCellValue(transactionList4.get(row - 1).getTargetApplicationNo1());
//			targetContractNo1.setCellValue(transactionList4.get(row - 1).getTargetContractNo1());
//			amountForTransfer1.setCellValue(transactionList4.get(row - 1).getAmountForTransfer1());
//			targetApplicationNo2.setCellValue(transactionList4.get(row - 1).getTargetApplicationNo2());
//			targetContractNo2.setCellValue(transactionList4.get(row - 1).getTargetContractNo2());
//			amountForTransfer2.setCellValue(transactionList4.get(row - 1).getAmountForTransfer2());
//			targetApplicationNo3.setCellValue(transactionList4.get(row - 1).getTargetApplicationNo3());
//			targetContractNo3.setCellValue(transactionList4.get(row - 1).getTargetContractNo3());
//			amountForTransfer3.setCellValue(transactionList4.get(row - 1).getAmountForTransfer3());
//			amountForExcessRefund.setCellValue(transactionList4.get(row - 1).getAmountForExcessRefund());
//			chqno.setCellValue(transactionList4.get(row - 1).getChqNo());
//			amount.setCellValue(transactionList4.get(row - 1).getAmount());
//			chequeDefaced.setCellValue(transactionList4.get(row - 1).getChequeDefaced());
//			agentid.setCellValue(transactionList4.get(row - 1).getAgentId());
//			prodDesc.setCellValue(transactionList4.get(row - 1).getProdDesc());
//			dboCustmasterHni.setCellValue(transactionList4.get(row - 1).getDboCustmasterHni());
//			vipindicator.setCellValue(transactionList4.get(row - 1).getVipIndicator());
//			firstname.setCellValue(transactionList4.get(row - 1).getFirstName());
//			lastname.setCellValue(transactionList4.get(row - 1).getLastName());
//			status.setCellValue(transactionList4.get(row - 1).getStatus());
//			sourceOfBusiness.setCellValue(transactionList4.get(row - 1).getSourceOfBusiness());
//			dateOfDeath.setCellValue(transactionList4.get(row - 1).getDateOfDeath());
//			assigneeTag.setCellValue(transactionList4.get(row - 1).getAssigneeTag());
//			product1.setCellValue(transactionList4.get(row - 1).getProduct1());
//			rainvestTag.setCellValue(transactionList4.get(row - 1).getRainvestTag());
//			product2.setCellValue(transactionList4.get(row - 1).getProduct2());
//			s2sPropensity.setCellValue(transactionList4.get(row - 1).getS2sPropensity());
//			dnpIndi.setCellValue(transactionList4.get(row - 1).getDnpIndi());
//			branchCode.setCellValue(transactionList4.get(row - 1).getBranchCode());
//			channel1.setCellValue(transactionList4.get(row - 1).getChannel1());
//			channel10.setCellValue(transactionList4.get(row - 1).getChannel10());
//			channel9.setCellValue(transactionList4.get(row - 1).getChannel9());
//			channel13.setCellValue(transactionList4.get(row - 1).getChannel13());
//			channel.setCellValue(transactionList4.get(row - 1).getChannel());
//			targetChannel10.setCellValue(transactionList4.get(row - 1).getTargetChannel10());
//			targetChannel10Final.setCellValue(transactionList4.get(row - 1).getTargetChannel10Final());
//			targetChannel13.setCellValue(transactionList4.get(row - 1).getTargetChannel13());
//			targetChannel13Final.setCellValue(transactionList4.get(row - 1).getTargetChannel13Final());
//			targetStructure.setCellValue(transactionList4.get(row - 1).getTargetStructure());
//			targetProductCategoryFinal.setCellValue(transactionList4.get(row - 1).getTargetProductCategoryFinal());
//			salesZone.setCellValue(transactionList4.get(row - 1).getSalesZone());
//			salesState.setCellValue(transactionList4.get(row - 1).getSalesState());
//			approver.setCellValue(transactionList4.get(row - 1).getApprover());
//			approver2.setCellValue(transactionList4.get(row - 1).getApprover2());
//			approverDNPRenewal.setCellValue(transactionList4.get(row - 1).getApproverDnpRenewal());
//			fv.setCellValue(transactionList4.get(row - 1).getFv());
//			sv.setCellValue(transactionList4.get(row - 1).getSv());
//
//
//			
//
//			callid.setCellStyle(style11);
//			dateassign.setCellStyle(style11);
//			assignedby.setCellStyle(style11);
//			assignee.setCellStyle(style11);
//			calltype.setCellStyle(style11);
//			subtype.setCellStyle(style11);
//			tracker.setCellStyle(style11);
//			callsource.setCellStyle(style11);
//			callsourceref.setCellStyle(style11);
//			committat.setCellStyle(style11);
//			callcategory.setCellStyle(style11);
//			recvddate.setCellStyle(style11);
//			owner.setCellStyle(style11);
//			subsetHni.setCellStyle(style11);
//			policyno.setCellStyle(style11);
//			applicationno.setCellStyle(style11);
//			closereason.setCellStyle(style11);
//			advisorname.setCellStyle(style11);
//			smname.setCellStyle(style11);
//			calldesc.setCellStyle(style11);
//			location1.setCellStyle(style11);
//			blackliststatus.setCellStyle(style11);
//			tatdate.setCellStyle(style11);
//			accmgr.setCellStyle(style11);
//			desc1.setCellStyle(style11);
//			groupname.setCellStyle(style11);
//			subgroup.setCellStyle(style11);
//			strfield2.setCellStyle(style11);
//			areacode.setCellStyle(style11);
//			nri.setCellStyle(style11);
//			agenttype.setCellStyle(style11);
//			srcappno.setCellStyle(style11);
//			srccntno.setCellStyle(style11);
//			targetApplicationNo1.setCellStyle(style11);
//			targetContractNo1.setCellStyle(style11);
//			amountForTransfer1.setCellStyle(style11);
//			targetApplicationNo2.setCellStyle(style11);
//			targetContractNo2.setCellStyle(style11);
//			amountForTransfer2.setCellStyle(style11);
//			targetApplicationNo3.setCellStyle(style11);
//			targetContractNo3.setCellStyle(style11);
//			amountForTransfer3.setCellStyle(style11);
//			amountForExcessRefund.setCellStyle(style11);
//			chqno.setCellStyle(style11);
//			amount.setCellStyle(style11);
//			chequeDefaced.setCellStyle(style11);
//			agentid.setCellStyle(style11);
//			prodDesc.setCellStyle(style11);
//			dboCustmasterHni.setCellStyle(style11);
//			vipindicator.setCellStyle(style11);
//			firstname.setCellStyle(style11);
//			lastname.setCellStyle(style11);
//			status.setCellStyle(style11);
//			sourceOfBusiness.setCellStyle(style11);
//			dateOfDeath.setCellStyle(style11);
//			assigneeTag.setCellStyle(style11);
//			product1.setCellStyle(style11);
//			rainvestTag.setCellStyle(style11);
//			product2.setCellStyle(style11);
//			s2sPropensity.setCellStyle(style11);
//			dnpIndi.setCellStyle(style11);
//			branchCode.setCellStyle(style11);
//			channel1.setCellStyle(style11);
//			channel10.setCellStyle(style11);
//			channel9.setCellStyle(style11);
//			channel13.setCellStyle(style11);
//			channel.setCellStyle(style11);
//			targetChannel10.setCellStyle(style11);
//			targetChannel10Final.setCellStyle(style11);
//			targetChannel13.setCellStyle(style11);
//			targetChannel13Final.setCellStyle(style11);
//			targetStructure.setCellStyle(style11);
//			targetProductCategoryFinal.setCellStyle(style11);
//			salesZone.setCellStyle(style11);
//			salesState.setCellStyle(style11);
//			approver.setCellStyle(style11);
//			approver2.setCellStyle(style11);
//			approverDNPRenewal.setCellStyle(style11);
//			fv.setCellStyle(style11);
//			sv.setCellStyle(style11);
		
		


		}

		
		
		
//		XSSFSheet sheet1 = workbook.createSheet("RENEWAL");
//		XSSFRow rowHeader = sheet.createRow(0);
//		XSSFCell headerCell1 = rowHeader.createCell(0);
//		XSSFCell headerCell2 = rowHeader.createCell(1);
//		XSSFCell headerCell3 = rowHeader.createCell(2);
//		XSSFCell headerCell4 = rowHeader.createCell(3);
//		XSSFCell headerCell5 = rowHeader.createCell(4);
//		XSSFCell headerCell6 = rowHeader.createCell(5);
//		XSSFCell headerCell7 = rowHeader.createCell(6);
//		XSSFCell headerCell8 = rowHeader.createCell(7);
//		XSSFCell headerCell9 = rowHeader.createCell(8);
//		XSSFCell headerCell10 = rowHeader.createCell(9);
//		XSSFCell headerCell11 = rowHeader.createCell(10);
//		XSSFCell headerCell12 = rowHeader.createCell(11);
//		XSSFCell headerCell13 = rowHeader.createCell(12);
//		XSSFCell headerCell14 = rowHeader.createCell(13);
//		XSSFCell headerCell15 = rowHeader.createCell(14);
//		XSSFCell headerCell16 = rowHeader.createCell(15);
//		XSSFCell headerCell17 = rowHeader.createCell(16);
//		XSSFCell headerCell18 = rowHeader.createCell(17);
//		XSSFCell headerCell19 = rowHeader.createCell(18);
//		XSSFCell headerCell20 = rowHeader.createCell(19);
//		XSSFCell headerCell21 = rowHeader.createCell(20);
//		XSSFCell headerCell22 = rowHeader.createCell(21);
//		XSSFCell headerCell23 = rowHeader.createCell(22);
//		XSSFCell headerCell24 = rowHeader.createCell(23);
//
//
//
//		XSSFFont font = workbook.createFont();
//		font.setFontName("Calibri");
//		font.setFontHeightInPoints((short) 11);
//		//font.setBold(true);
//
//		DataFormat fmt2 = workbook.createDataFormat();
//		CellStyle cellStyle = workbook.createCellStyle();
//		cellStyle.setDataFormat(fmt2.getFormat("@"));
//
//		XSSFCellStyle style = workbook.createCellStyle();
//		style.setFont(font);
//		style.setDataFormat(fmt2.getFormat("@"));
//		style.setBorderTop(BorderStyle.THIN);
//		style.setBorderBottom(BorderStyle.THIN);
//		style.setBorderRight(BorderStyle.THIN);
//		style.setBorderLeft(BorderStyle.THIN);
//
//		headerCell1.setCellValue("Callid");
//		headerCell1.setCellStyle(style);
//
//		headerCell2.setCellValue("Dateassign");
//		headerCell2.setCellStyle(style);
//
//		headerCell3.setCellValue("Subtype");
//		headerCell3.setCellStyle(style);
//
//		headerCell4.setCellValue("Callsource");
//		headerCell4.setCellStyle(style);
//
//		headerCell5.setCellValue("Policyno");
//		headerCell5.setCellStyle(style);
//
//		headerCell6.setCellValue("Advisorname");
//		headerCell6.setCellStyle(style);
//
//		headerCell7.setCellValue("Target No");
//		headerCell7.setCellStyle(style);
//
//		headerCell8.setCellValue("Amt");
//		headerCell8.setCellStyle(style);
//
//		headerCell9.setCellValue("Remark");
//		headerCell9.setCellStyle(style);
//
//		headerCell10.setCellValue("Reason");
//		headerCell10.setCellStyle(style);
//
//		headerCell11.setCellValue("Approvel");
//		headerCell11.setCellStyle(style);
//
//		headerCell12.setCellValue("TOF form");
//		headerCell12.setCellStyle(style);
//
//		headerCell13.setCellValue("Name");
//		headerCell13.setCellStyle(style);
//
//		headerCell14.setCellValue("Suspence Amt");
//		headerCell14.setCellStyle(style);
//
//		headerCell15.setCellValue("status");
//		headerCell15.setCellStyle(style);
//
//		headerCell16.setCellValue("AC");
//		headerCell16.setCellStyle(style);
//
//		headerCell17.setCellValue("PRN");
//		headerCell17.setCellStyle(style);
//
//		headerCell18.setCellValue("TDS");
//		headerCell18.setCellStyle(style);
//
//		headerCell19.setCellValue("CALL ID");
//		headerCell19.setCellStyle(style);
//
//		headerCell20.setCellValue("SOURCE");
//		headerCell20.setCellStyle(style);
//
//		headerCell21.setCellValue("Remark");
//		headerCell21.setCellStyle(style);
//
//		headerCell22.setCellValue("Prodcode");
//		headerCell22.setCellStyle(style);
//
//		headerCell23.setCellValue("receipt no");
//		headerCell23.setCellStyle(style);
//
//		headerCell24.setCellValue("Custid");
//		headerCell24.setCellStyle(style);
//
//
//
//		List<TofModel> transactionList = tofexportservice.tofMasterExport(startdate, enddate);
//		for (int row = 1; row <= transactionList.size(); row++) {
//			XSSFRow empDataRow = sheet.createRow(row);
//			
//			XSSFCell callid = empDataRow.createCell(0);
//			XSSFCell dateassign = empDataRow.createCell(1);
//			XSSFCell subtype = empDataRow.createCell(2);
//			XSSFCell callsource = empDataRow.createCell(3);
//			XSSFCell policyno = empDataRow.createCell(4);
//			XSSFCell advisorname = empDataRow.createCell(5);
//			XSSFCell targetno = empDataRow.createCell(6);
//			XSSFCell amt = empDataRow.createCell(7);
//			XSSFCell remark = empDataRow.createCell(8);
//			XSSFCell reason = empDataRow.createCell(9);
//			XSSFCell approvel = empDataRow.createCell(10);
//			XSSFCell tofform = empDataRow.createCell(11);
//			XSSFCell name = empDataRow.createCell(12);
//			XSSFCell suspenceamt = empDataRow.createCell(13);
//			XSSFCell status = empDataRow.createCell(14);
//			XSSFCell ac = empDataRow.createCell(15);
//			XSSFCell prn = empDataRow.createCell(16);
//			XSSFCell tds = empDataRow.createCell(17);
//			XSSFCell callid2 = empDataRow.createCell(18);
//			XSSFCell source = empDataRow.createCell(19);
//			XSSFCell remark2 = empDataRow.createCell(20);
//			XSSFCell prodcode = empDataRow.createCell(21);
//			XSSFCell receiptno = empDataRow.createCell(22);
//			XSSFCell custid = empDataRow.createCell(23);
//
//		
//
//			callid.setCellValue(transactionList.get(row - 1).getCallid());
//			dateassign.setCellValue(transactionList.get(row - 1).getDateAssign());
//			subtype.setCellValue(transactionList.get(row - 1).getSubType());
//			callsource.setCellValue(transactionList.get(row - 1).getCallSource());
//			policyno.setCellValue(transactionList.get(row - 1).getPolicyNo());
//			advisorname.setCellValue(transactionList.get(row - 1).getAdvisorName());
//			targetno.setCellValue(transactionList.get(row - 1).getTargetNo());
//			amt.setCellValue(transactionList.get(row - 1).getAmt());
//			remark.setCellValue(transactionList.get(row - 1).getRemark());
//			reason.setCellValue(transactionList.get(row - 1).getReason());
//			approvel.setCellValue(transactionList.get(row - 1).getApproval());
//			tofform.setCellValue(transactionList.get(row - 1).getTofForm());
//			name.setCellValue(transactionList.get(row - 1).getName());
//			suspenceamt.setCellValue(transactionList.get(row - 1).getSuspenseAmt());
//			status.setCellValue(transactionList.get(row - 1).getStatus());
//			ac.setCellValue(transactionList.get(row - 1).getAc());
//			prn.setCellValue(transactionList.get(row - 1).getPrn());
//			tds.setCellValue(transactionList.get(row - 1).getTds());
//			callid2.setCellValue(transactionList.get(row - 1).getCallId());   
//			source.setCellValue(transactionList.get(row - 1).getSource());
//			remark2.setCellValue(transactionList.get(row - 1).getRemark2());   
//			prodcode.setCellValue(transactionList.get(row - 1).getProdCode());
//			receiptno.setCellValue(transactionList.get(row - 1).getReceiptNo());
//			custid.setCellValue(transactionList.get(row - 1).getCustId());
//
//			
//
//			callid.setCellStyle(style);
//			dateassign.setCellStyle(style);
//			subtype.setCellStyle(style);
//			callsource.setCellStyle(style);
//			policyno.setCellStyle(style);
//			advisorname.setCellStyle(style);
//			targetno.setCellStyle(style);
//			amt.setCellStyle(style);
//			remark.setCellStyle(style);
//			reason.setCellStyle(style);
//			approvel.setCellStyle(style);
//			tofform.setCellStyle(style);
//			name.setCellStyle(style);
//			suspenceamt.setCellStyle(style);
//			status.setCellStyle(style);
//			ac.setCellStyle(style);
//			prn.setCellStyle(style);
//			tds.setCellStyle(style);
//			callid2.setCellStyle(style);
//			source.setCellStyle(style);
//			remark2.setCellStyle(style);
//			prodcode.setCellStyle(style);
//			receiptno.setCellStyle(style);
//			custid.setCellStyle(style);
//



//		}
		
	
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/TOFAutomation/Output/MasterFileExport " + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/TOFAutomation/Output/MasterFileExport " + today + ".xlsx";
			File file = new File(fileName);
//			System.out.println("file name is............. " + file);
			String filename = file.toString();
//			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
