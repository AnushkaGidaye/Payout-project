package com.prodata.Payoutprocess.Companyinitiated;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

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

import com.prodata.Payoutprocess.Service.BaseFileExportServiceT01;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportOneRsData;
import com.prodata.Payoutprocess.model.ExportPayoutFile;
import com.prodata.Payoutprocess.model.ExportReferToIpru;
import com.prodata.Payoutprocess.model.Export_DiscrepancyFile;
import com.prodata.Payoutprocess.model.Export_SamplingFile;
@Service
public class Co_initiated_Epm_Payoutfile implements ExportProcessor {

	@Autowired
	BaseFileExportServiceT01 companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Ok To Process");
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
		XSSFCell headerCell10 = rowHeader.createCell(9);
		XSSFCell headerCell11 = rowHeader.createCell(10);
		XSSFCell headerCell12 = rowHeader.createCell(11);
		XSSFCell headerCell13 = rowHeader.createCell(12);
		XSSFCell headerCell40 = rowHeader.createCell(13);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Policy No");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("Application Number");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("Payment Mode");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("Account Number");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("Ifsc Code");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("Nm Code");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("Bank Name");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("Branch Name");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("Cust Full Name");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("Client Number");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Final Remarks");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Sampler Name");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Sampling Date");
		headerCell13.setCellStyle(style1);

		headerCell40.setCellValue("Deu Date");
		headerCell40.setCellStyle(style1);

		List<Export_SamplingFile> transactionList = companyinitiateexportservice.co_InitiatedExportOKCase(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell applicationNo = empDataRow.createCell(1);
			XSSFCell paymentMode = empDataRow.createCell(2);
			XSSFCell bankAccNo = empDataRow.createCell(3);
			XSSFCell ifscCode = empDataRow.createCell(4);
			XSSFCell micrCode = empDataRow.createCell(5);
			XSSFCell bankName = empDataRow.createCell(6);
			XSSFCell branchName = empDataRow.createCell(7);
			XSSFCell custFullName = empDataRow.createCell(8);
			XSSFCell clientNumber = empDataRow.createCell(9);
			XSSFCell finalRemarks = empDataRow.createCell(10);
			XSSFCell processByName = empDataRow.createCell(11);
			XSSFCell processByDate = empDataRow.createCell(12);
			XSSFCell deuDate = empDataRow.createCell(13);

			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
			bankName.setCellValue(transactionList.get(row - 1).getBankName());
			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
			finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
			processByName.setCellValue(transactionList.get(row - 1).getProcessByName());
			processByDate.setCellValue(transactionList.get(row - 1).getProcessByDate());
			deuDate.setCellValue(transactionList.get(row - 1).getDeuDate());

			contractNo.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			paymentMode.setCellStyle(style1);
			bankAccNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			micrCode.setCellStyle(style1);
			bankName.setCellStyle(style1);
			branchName.setCellStyle(style1);
			custFullName.setCellStyle(style1);
			clientNumber.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			processByName.setCellStyle(style1);
			processByDate.setCellStyle(style1);
			deuDate.setCellStyle(style1);

		}

		XSSFSheet sheet1 = workbook.createSheet("Discrepancy Case");
		XSSFRow rowHeader1 = sheet1.createRow(0);
		XSSFCell headerCell14 = rowHeader1.createCell(0);
		XSSFCell headerCell15 = rowHeader1.createCell(1);
		XSSFCell headerCell16 = rowHeader1.createCell(2);
		XSSFCell headerCell17 = rowHeader1.createCell(3);
		XSSFCell headerCell18 = rowHeader1.createCell(4);
		XSSFCell headerCell19 = rowHeader1.createCell(5);
		XSSFCell headerCell20 = rowHeader1.createCell(6);
		XSSFCell headerCell21 = rowHeader1.createCell(7);
		XSSFCell headerCell22 = rowHeader1.createCell(8);
		XSSFCell headerCell23 = rowHeader1.createCell(9);
		XSSFCell headerCell24 = rowHeader1.createCell(10);
		XSSFCell headerCell25 = rowHeader1.createCell(11);
		XSSFCell headerCell26 = rowHeader1.createCell(12);
		XSSFCell headerCell27 = rowHeader1.createCell(13);
		XSSFCell headerCell41 = rowHeader1.createCell(14);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt21 = workbook.createDataFormat();
		CellStyle cellStyle1 = workbook.createCellStyle();
		cellStyle1.setDataFormat(fmt21.getFormat("@"));

		XSSFCellStyle style11 = workbook.createCellStyle();
		style11.setFont(font1);
		style11.setDataFormat(fmt21.getFormat("@"));
		style11.setBorderTop(BorderStyle.THIN);
		style11.setBorderBottom(BorderStyle.THIN);
		style11.setBorderRight(BorderStyle.THIN);
		style11.setBorderLeft(BorderStyle.THIN);

		headerCell14.setCellValue("Policy No");
		headerCell14.setCellStyle(style11);

		headerCell15.setCellValue("Application Number");
		headerCell15.setCellStyle(style11);

		headerCell16.setCellValue("Payment Mode");
		headerCell16.setCellStyle(style11);

		headerCell17.setCellValue("Account Number");
		headerCell17.setCellStyle(style11);

		headerCell18.setCellValue("Ifsc Code");
		headerCell18.setCellStyle(style11);

		headerCell19.setCellValue("Nm Code");
		headerCell19.setCellStyle(style11);

		headerCell20.setCellValue("Bank Name");
		headerCell20.setCellStyle(style11);

		headerCell21.setCellValue("Branch Name");
		headerCell21.setCellStyle(style11);

		headerCell22.setCellValue("Cust Full Name");
		headerCell22.setCellStyle(style11);

		headerCell23.setCellValue("Client Number");
		headerCell23.setCellStyle(style11);

		headerCell24.setCellValue("Discrepancy Reason");
		headerCell24.setCellStyle(style11);
		
		headerCell25.setCellValue("Remark");
		headerCell25.setCellStyle(style11);

		headerCell26.setCellValue("Sampler Name");
		headerCell26.setCellStyle(style11);

		headerCell27.setCellValue("Sampling Date");
		headerCell27.setCellStyle(style11);

		headerCell41.setCellValue("Due Date");
		headerCell41.setCellStyle(style11);

		List<Export_DiscrepancyFile> transactionList1 = companyinitiateexportservice.co_InitiatedExportDiscrepancyCase(startdate, enddate);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow = sheet1.createRow(row);

			XSSFCell contractNo = empDataRow.createCell(0);
			XSSFCell applicationNo = empDataRow.createCell(1);
			XSSFCell paymentMode = empDataRow.createCell(2);
			XSSFCell bankAccNo = empDataRow.createCell(3);
			XSSFCell ifscCode = empDataRow.createCell(4);
			XSSFCell micrCode = empDataRow.createCell(5);
			XSSFCell bankName = empDataRow.createCell(6);
			XSSFCell branchName = empDataRow.createCell(7);
			XSSFCell custFullName = empDataRow.createCell(8);
			XSSFCell clientNumber = empDataRow.createCell(9);
			XSSFCell discrepancyReason = empDataRow.createCell(10);
			XSSFCell finalRemarks = empDataRow.createCell(11);
 			XSSFCell processByName = empDataRow.createCell(12);
			XSSFCell processByDate = empDataRow.createCell(13);
			XSSFCell deuDate = empDataRow.createCell(14);

			
			contractNo.setCellValue(transactionList1.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList1.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList1.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList1.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList1.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList1.get(row - 1).getNmCode());
			bankName.setCellValue(transactionList1.get(row - 1).getBankName());
			branchName.setCellValue(transactionList1.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList1.get(row - 1).getCustFullName());
			clientNumber.setCellValue(transactionList1.get(row - 1).getClientNumber());
			discrepancyReason.setCellValue(transactionList1.get(row - 1).getDiscrepancyReason());
			finalRemarks.setCellValue(transactionList1.get(row - 1).getFinalRemarks());
		 	processByName.setCellValue(transactionList1.get(row - 1).getProcessByName());
			processByDate.setCellValue(transactionList1.get(row - 1).getProcessByDate());
			deuDate.setCellValue(transactionList1.get(row - 1).getDeuDate());

			contractNo.setCellStyle(style11);
			applicationNo.setCellStyle(style11);
			paymentMode.setCellStyle(style11);
			bankAccNo.setCellStyle(style11);
			ifscCode.setCellStyle(style11);
			micrCode.setCellStyle(style11);
			bankName.setCellStyle(style11);
			branchName.setCellStyle(style11);
			custFullName.setCellStyle(style11);
			clientNumber.setCellStyle(style11);
			finalRemarks.setCellStyle(style11);
			discrepancyReason.setCellStyle(style11);
 			processByName.setCellStyle(style11);
			processByDate.setCellStyle(style11);
			deuDate.setCellStyle(style11);

		}

		XSSFSheet sheet11 = workbook.createSheet("Conso Report");
		XSSFRow rowHeader11 = sheet11.createRow(0);
		XSSFCell headerCell28 = rowHeader11.createCell(0);
		XSSFCell headerCell29 = rowHeader11.createCell(1);
		XSSFCell headerCell30 = rowHeader11.createCell(2);
		XSSFCell headerCell31 = rowHeader11.createCell(3);
		XSSFCell headerCell32 = rowHeader11.createCell(4);
		XSSFCell headerCell33 = rowHeader11.createCell(5);
		XSSFCell headerCell34 = rowHeader11.createCell(6);
		XSSFCell headerCell35 = rowHeader11.createCell(7);
		XSSFCell headerCell36 = rowHeader11.createCell(8);
		XSSFCell headerCell37 = rowHeader11.createCell(9);
		XSSFCell headerCell38 = rowHeader11.createCell(10);
		XSSFCell headerCell39 = rowHeader11.createCell(11);
		XSSFCell headerCell42 = rowHeader11.createCell(12);
		XSSFCell headerCell43 = rowHeader11.createCell(13);
		XSSFCell headerCell44 = rowHeader11.createCell(14);
		XSSFCell headerCell45 = rowHeader11.createCell(15);
		XSSFCell headerCell46 = rowHeader11.createCell(16);
		XSSFCell headerCell47 = rowHeader11.createCell(17);
		XSSFCell headerCell48 = rowHeader11.createCell(18);
		XSSFCell headerCell49 = rowHeader11.createCell(19);
		XSSFCell headerCell50 = rowHeader11.createCell(20);
		XSSFCell headerCell51 = rowHeader11.createCell(21);
		XSSFCell headerCell52 = rowHeader11.createCell(22);
		XSSFCell headerCell53 = rowHeader11.createCell(23);
		XSSFCell headerCell54 = rowHeader11.createCell(24);
		XSSFCell headerCell55 = rowHeader11.createCell(25);
		XSSFCell headerCell56 = rowHeader11.createCell(26);
		XSSFCell headerCell57 = rowHeader11.createCell(27);
		XSSFCell headerCell58 = rowHeader11.createCell(28);
		XSSFCell headerCell59 = rowHeader11.createCell(29);
		XSSFCell headerCell60 = rowHeader11.createCell(30);
		XSSFCell headerCell61 = rowHeader11.createCell(31);
		XSSFCell headerCell62 = rowHeader11.createCell(32);
		XSSFCell headerCell63 = rowHeader11.createCell(33);
		XSSFCell headerCell64 = rowHeader11.createCell(34);
		XSSFCell headerCell65 = rowHeader11.createCell(35);
		XSSFCell headerCell66 = rowHeader11.createCell(36);
		XSSFCell headerCell67 = rowHeader11.createCell(37);
		XSSFCell headerCell68 = rowHeader11.createCell(38);
		XSSFCell headerCell69 = rowHeader11.createCell(39);
		XSSFCell headerCell70 = rowHeader11.createCell(40);
		XSSFCell headerCell71 = rowHeader11.createCell(41);
		XSSFCell headerCell72 = rowHeader11.createCell(42);
		XSSFCell headerCell73 = rowHeader11.createCell(43);
		XSSFCell headerCell74 = rowHeader11.createCell(44);
		XSSFCell headerCell75 = rowHeader11.createCell(45);
		XSSFCell headerCell76 = rowHeader11.createCell(46);
		XSSFCell headerCell77 = rowHeader11.createCell(47);
		XSSFCell headerCell78 = rowHeader11.createCell(48);
		XSSFCell headerCell79 = rowHeader11.createCell(49);
		XSSFCell headerCell80 = rowHeader11.createCell(50);
		

		XSSFFont font11 = workbook.createFont();
		font11.setFontName("Calibri");
		font11.setFontHeightInPoints((short) 11);

		DataFormat fmt211 = workbook.createDataFormat();
		CellStyle cellStyle11 = workbook.createCellStyle();
		cellStyle11.setDataFormat(fmt211.getFormat("@"));

		XSSFCellStyle style2 = workbook.createCellStyle();
		style2.setFont(font11);
		style2.setDataFormat(fmt211.getFormat("@"));
		style2.setBorderTop(BorderStyle.THIN);
		style2.setBorderBottom(BorderStyle.THIN);
		style2.setBorderRight(BorderStyle.THIN);
		style2.setBorderLeft(BorderStyle.THIN);

		headerCell28.setCellValue("CONTRACT_NUMBER");
		headerCell28.setCellStyle(style2);

		headerCell29.setCellValue("MATURITY_DATE");
		headerCell29.setCellStyle(style2);

		headerCell30.setCellValue("TYPE");
		headerCell30.setCellStyle(style2);

		headerCell31.setCellValue("APP NO");
		headerCell31.setCellStyle(style2);

		headerCell32.setCellValue("Calldesc");
		headerCell32.setCellStyle(style2);

		headerCell33.setCellValue("Recvd(D)");
		headerCell33.setCellStyle(style2);

		headerCell34.setCellValue("EPM A/c");
		headerCell34.setCellStyle(style2);

		headerCell35.setCellValue("TRUE/FASLE");
		headerCell35.setCellStyle(style2);

		headerCell36.setCellValue("Mandate Ref No.");
		headerCell36.setCellStyle(style2);

		headerCell37.setCellValue("Reqntype");
		headerCell37.setCellStyle(style2);

		headerCell38.setCellValue("Effective Date");
		headerCell38.setCellStyle(style2);

		headerCell39.setCellValue("Bank Acc");
		headerCell39.setCellStyle(style2);

		headerCell42.setCellValue("Bank AccNo/CrdtCardNo/AnnCardNo/DD");
		headerCell42.setCellStyle(style2);

		headerCell43.setCellValue("Mandate Status");
		headerCell43.setCellStyle(style2);

		headerCell44.setCellValue("IFSC CODE");
		headerCell44.setCellStyle(style2);

		headerCell45.setCellValue("New IFSC");
		headerCell45.setCellStyle(style2);

		headerCell46.setCellValue("Type");
		headerCell46.setCellStyle(style2);

		headerCell47.setCellValue("Mode");
		headerCell47.setCellStyle(style2);

		headerCell48.setCellValue("NM CODE");
		headerCell48.setCellStyle(style2);

		headerCell49.setCellValue("Death Date");
		headerCell49.setCellStyle(style2);

		headerCell50.setCellValue("Srcebus");
		headerCell50.setCellStyle(style2);

		headerCell51.setCellValue("Trustee client id");
		headerCell51.setCellStyle(style2);

		headerCell52.setCellValue("Trustee Name");
		headerCell52.setCellStyle(style2);

		headerCell53.setCellValue("Assignee id");
		headerCell53.setCellStyle(style2);

		headerCell54.setCellValue("Assignee name");
		headerCell54.setCellStyle(style2);

		headerCell55.setCellValue("Client Number");
		headerCell55.setCellStyle(style2);

		headerCell56.setCellValue("Cust Full Name");
		headerCell56.setCellStyle(style2);

		headerCell57.setCellValue("RS1 name");
		headerCell57.setCellStyle(style2);

		headerCell58.setCellValue("RS1 STATUS");
		headerCell58.setCellStyle(style2);
 
		headerCell59.setCellValue("T180 Final Remark");
		headerCell59.setCellStyle(style2);

		headerCell60.setCellValue("T180 Discrepancy Reason");
		headerCell60.setCellStyle(style2);

		headerCell61.setCellValue("T180 Sampler Name");
		headerCell61.setCellStyle(style2);

		headerCell62.setCellValue("T180 Maker Name");
		headerCell62.setCellStyle(style2);

		headerCell63.setCellValue("T180 Checker Name");
		headerCell63.setCellStyle(style2);

		headerCell64.setCellValue("T180 Sampling Date");
		headerCell64.setCellStyle(style2);

		headerCell65.setCellValue("T30 Final Remark");
		headerCell65.setCellStyle(style2);

		headerCell66.setCellValue("T30 Discrepancy Reason");
		headerCell66.setCellStyle(style2);

		headerCell67.setCellValue("T30 Sampler Name");
		headerCell67.setCellStyle(style2);

		headerCell68.setCellValue("T30 Sampling Date");
		headerCell68.setCellStyle(style2);

		headerCell69.setCellValue("T30 Detachment Status");
		headerCell69.setCellStyle(style2);

		headerCell70.setCellValue("T04 Final Remark");
		headerCell70.setCellStyle(style2);

		headerCell71.setCellValue("T04 Discrepancy Reason");
		headerCell71.setCellStyle(style2);

		headerCell72.setCellValue("T04 Sampler Name");
		headerCell72.setCellStyle(style2);

		headerCell73.setCellValue("T04 Sampling Date");
		headerCell73.setCellStyle(style2);

		headerCell74.setCellValue("T04 Detachment Status");
		headerCell74.setCellStyle(style2);

		headerCell75.setCellValue("T01 Remark");
		headerCell75.setCellStyle(style2);

		headerCell76.setCellValue("T01 Final Remark");
		headerCell76.setCellStyle(style2);

		headerCell77.setCellValue("T01 Discrepancy Reason");
		headerCell77.setCellStyle(style2);

		headerCell78.setCellValue("T01 Sampler Name");
		headerCell78.setCellStyle(style2);

		headerCell79.setCellValue("T01 Sampling Date");
		headerCell79.setCellStyle(style2);

		headerCell80.setCellValue("T01 Detachment Status");
		headerCell80.setCellStyle(style2);

		
		List<ExportPayoutFile> transactionList2 = companyinitiateexportservice.co_initiatedAllData(startdate, enddate);
		for (int row = 1; row <= transactionList2.size(); row++) {
			XSSFRow empDataRow = sheet11.createRow(row);

			XSSFCell contractnumber = empDataRow.createCell(0);
			XSSFCell maturitydate = empDataRow.createCell(1);
			XSSFCell type = empDataRow.createCell(2);
			XSSFCell appno = empDataRow.createCell(3);
			XSSFCell calldesc = empDataRow.createCell(4);
			XSSFCell recvd = empDataRow.createCell(5);
			XSSFCell epmac = empDataRow.createCell(6);
			XSSFCell truefasle = empDataRow.createCell(7);
			XSSFCell mandaterefno = empDataRow.createCell(8);
			XSSFCell reqntype = empDataRow.createCell(9);
			XSSFCell effectivedate = empDataRow.createCell(10);
			XSSFCell bankacc = empDataRow.createCell(11);
			XSSFCell bankaccno = empDataRow.createCell(12);
			XSSFCell mandatestatus = empDataRow.createCell(13);
			XSSFCell ifsccode = empDataRow.createCell(14);
			XSSFCell newifsc = empDataRow.createCell(15);
			XSSFCell type1 = empDataRow.createCell(16);
			XSSFCell mode = empDataRow.createCell(17);
			XSSFCell nmcode = empDataRow.createCell(18);
			XSSFCell deathdate = empDataRow.createCell(19);
			XSSFCell srcebus = empDataRow.createCell(20);
			XSSFCell trusteeclientid = empDataRow.createCell(21);
			XSSFCell trusteename = empDataRow.createCell(22);
			XSSFCell assigneeid = empDataRow.createCell(23);
			XSSFCell assigneename = empDataRow.createCell(24);
			XSSFCell clientnumber = empDataRow.createCell(25);
			XSSFCell custfullname = empDataRow.createCell(26);
			XSSFCell rs1name = empDataRow.createCell(27);
			XSSFCell rs1status = empDataRow.createCell(28);
 			XSSFCell t180FinalRemark = empDataRow.createCell(29);
			XSSFCell t180DiscrepancyReason = empDataRow.createCell(30);
			XSSFCell t180SamplerName = empDataRow.createCell(31);
			XSSFCell t180MakerName = empDataRow.createCell(32);
			XSSFCell t180CheckerName = empDataRow.createCell(33);
			XSSFCell t180SamplingDate = empDataRow.createCell(34);
			XSSFCell t30FinalRemark = empDataRow.createCell(35);
			XSSFCell t30DiscrepancyReason = empDataRow.createCell(36);
			XSSFCell t30SamplerName = empDataRow.createCell(37);
			XSSFCell t30SamplingDate = empDataRow.createCell(38);
			XSSFCell t30DetachmentStatus = empDataRow.createCell(39);
			XSSFCell t04FinalRemark = empDataRow.createCell(40);
			XSSFCell t04DiscrepancyReason = empDataRow.createCell(41);
			XSSFCell t04SamplerName = empDataRow.createCell(42);
			XSSFCell t04SamplingDate = empDataRow.createCell(43);
			XSSFCell t04DetachmentStatus = empDataRow.createCell(44);
			XSSFCell t01Remark = empDataRow.createCell(45);
			XSSFCell t01FinalRemark = empDataRow.createCell(46);
			XSSFCell t01DiscrepancyReason = empDataRow.createCell(47);
			XSSFCell t01SamplerName = empDataRow.createCell(48);
			XSSFCell t01SamplingDate = empDataRow.createCell(49);
			XSSFCell t01DetachmentStatus = empDataRow.createCell(50);
			


			contractnumber.setCellValue(transactionList2.get(row - 1).getContractnumber());
			maturitydate.setCellValue(transactionList2.get(row - 1).getMaturitydate());
			type.setCellValue(transactionList2.get(row - 1).getType());
			appno.setCellValue(transactionList2.get(row - 1).getAppno());
			calldesc.setCellValue(transactionList2.get(row - 1).getCalldesc());
			recvd.setCellValue(transactionList2.get(row - 1).getRecvd());
			epmac.setCellValue(transactionList2.get(row - 1).getEpmac());
			truefasle.setCellValue(transactionList2.get(row - 1).getTruefasle());
			mandaterefno.setCellValue(transactionList2.get(row - 1).getMandaterefno());
			reqntype.setCellValue(transactionList2.get(row - 1).getReqntype());
			effectivedate.setCellValue(transactionList2.get(row - 1).getEffectivedate());
			bankacc.setCellValue(transactionList2.get(row - 1).getBankacc());
			bankaccno.setCellValue(transactionList2.get(row - 1).getBankaccno());
			mandatestatus.setCellValue(transactionList2.get(row - 1).getMandatestatus());
			ifsccode.setCellValue(transactionList2.get(row - 1).getIfsccode());
			newifsc.setCellValue(transactionList2.get(row - 1).getNewifsc());
			type1.setCellValue(transactionList2.get(row - 1).getType1());
			mode.setCellValue(transactionList2.get(row - 1).getMode());
			nmcode.setCellValue(transactionList2.get(row - 1).getNmcode());
			deathdate.setCellValue(transactionList2.get(row - 1).getDeathdate());
			srcebus.setCellValue(transactionList2.get(row - 1).getSrcebus());
			trusteeclientid.setCellValue(transactionList2.get(row - 1).getTrusteeclientid());
			trusteename.setCellValue(transactionList2.get(row - 1).getTrusteename());
			assigneeid.setCellValue(transactionList2.get(row - 1).getAssigneeid());
			assigneename.setCellValue(transactionList2.get(row - 1).getAssigneename());
			clientnumber.setCellValue(transactionList2.get(row - 1).getClientnumber());
			custfullname.setCellValue(transactionList2.get(row - 1).getCustfullname());
			rs1name.setCellValue(transactionList2.get(row - 1).getRs1name());
			rs1status.setCellValue(transactionList2.get(row - 1).getRs1status());
		 	t180FinalRemark.setCellValue(transactionList2.get(row - 1).getRemark());
			t180DiscrepancyReason.setCellValue(transactionList2.get(row - 1).getT180disreason());
			t180SamplerName.setCellValue(transactionList2.get(row - 1).getT180sampler());
			t180MakerName.setCellValue(transactionList2.get(row - 1).getT180maker());
			t180CheckerName.setCellValue(transactionList2.get(row - 1).getT180checker());
			t180SamplingDate.setCellValue(transactionList2.get(row - 1).getT180samplingDate());
			t30FinalRemark.setCellValue(transactionList2.get(row - 1).getT30FinalRemarks());
			t30DiscrepancyReason.setCellValue(transactionList2.get(row - 1).getT30DiscrepancyReason());
			t30SamplerName.setCellValue(transactionList2.get(row - 1).getT30assignto());
			t30SamplingDate.setCellValue(transactionList2.get(row - 1).getT30processdate());
			t30DetachmentStatus.setCellValue(transactionList2.get(row - 1).getT30DetachmentStatus());
			t04FinalRemark.setCellValue(transactionList2.get(row - 1).getT04FinalRemarks());
			t04DiscrepancyReason.setCellValue(transactionList2.get(row - 1).getT04DiscrepancyReason());
			t04SamplerName.setCellValue(transactionList2.get(row - 1).getT04assignto());
			t04SamplingDate.setCellValue(transactionList2.get(row - 1).getT04processdate());
			t04DetachmentStatus.setCellValue(transactionList2.get(row - 1).getT04DetachmentStatus());
			t01Remark.setCellValue(transactionList2.get(row - 1).getT01Remarks());
			t01FinalRemark.setCellValue(transactionList2.get(row - 1).getT01FinalRemarks());
			t01DiscrepancyReason.setCellValue(transactionList2.get(row - 1).getT01DiscrepancyReason());
			t01SamplerName.setCellValue(transactionList2.get(row - 1).getT01assignto());
			t01SamplingDate.setCellValue(transactionList2.get(row - 1).getT01processdate());
			t01DetachmentStatus.setCellValue(transactionList2.get(row - 1).getT01DetachmentStatus());
			
			contractnumber.setCellStyle(style1);
			maturitydate.setCellStyle(style2);
			type.setCellStyle(style1);
			appno.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			recvd.setCellStyle(style1);
			epmac.setCellStyle(style1);
			truefasle.setCellStyle(style1);
			mandaterefno.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			effectivedate.setCellStyle(style1);
			bankacc.setCellStyle(style1);
			bankaccno.setCellStyle(style1);
			mandatestatus.setCellStyle(style1);
			ifsccode.setCellStyle(style1);
			newifsc.setCellStyle(style1);
			type1.setCellStyle(style1);
			mode.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			deathdate.setCellStyle(style1);
			srcebus.setCellStyle(style1);
			trusteeclientid.setCellStyle(style1);
			trusteename.setCellStyle(style1);
			assigneeid.setCellStyle(style1);
			assigneename.setCellStyle(style1);
			clientnumber.setCellStyle(style1);
			custfullname.setCellStyle(style1);
			rs1name.setCellStyle(style1);
			rs1status.setCellStyle(style1);
  			t180FinalRemark.setCellStyle(style1);
			t180DiscrepancyReason.setCellStyle(style1);
			t180SamplerName.setCellStyle(style1);
			t180MakerName.setCellStyle(style1);
			t180CheckerName.setCellStyle(style1);
			t180SamplingDate.setCellStyle(style1);
			t30FinalRemark.setCellStyle(style1);
			t30DiscrepancyReason.setCellStyle(style1);
			t30SamplerName.setCellStyle(style1);
			t30SamplingDate.setCellStyle(style1);
			t30DetachmentStatus.setCellStyle(style1);
			t04FinalRemark.setCellStyle(style1);
			t04DiscrepancyReason.setCellStyle(style1);
			t04SamplerName.setCellStyle(style1);
			t04SamplingDate.setCellStyle(style1);
			t04DetachmentStatus.setCellStyle(style1);
			t01Remark.setCellStyle(style1);
			t01FinalRemark.setCellStyle(style1);
			t01DiscrepancyReason.setCellStyle(style1);
			t01SamplerName.setCellStyle(style1);
			t01SamplingDate.setCellStyle(style1);
			t01DetachmentStatus.setCellStyle(style1);
		}
		// =============One RS not Done Sheet=====================

		XSSFSheet sheet12 = workbook.createSheet("ONE RS NOT DONE");
		XSSFRow rowHeader12 = sheet12.createRow(0);
		XSSFCell headerCell81 = rowHeader12.createCell(0);
		XSSFCell headerCell82 = rowHeader12.createCell(1);
		XSSFCell headerCell83 = rowHeader12.createCell(2);
		XSSFCell headerCell84 = rowHeader12.createCell(3);
		XSSFCell headerCell85 = rowHeader12.createCell(4);
		XSSFCell headerCell86 = rowHeader12.createCell(5);

		XSSFFont font12 = workbook.createFont();
		font12.setFontName("Calibri");
		font12.setFontHeightInPoints((short) 11);

		DataFormat fmt212 = workbook.createDataFormat();
		CellStyle cellStyle12 = workbook.createCellStyle();
		cellStyle12.setDataFormat(fmt212.getFormat("@"));

		XSSFCellStyle style3 = workbook.createCellStyle();
		style3.setFont(font11);
		style3.setDataFormat(fmt212.getFormat("@"));
		style3.setBorderTop(BorderStyle.THIN);
		style3.setBorderBottom(BorderStyle.THIN);
		style3.setBorderRight(BorderStyle.THIN);
		style3.setBorderLeft(BorderStyle.THIN);

		headerCell81.setCellValue("POLICY_NO");
		headerCell81.setCellStyle(style3);

		headerCell82.setCellValue("BENEFICIARY_NAME");
		headerCell82.setCellStyle(style3);

		headerCell83.setCellValue("BENE_ACCOUNT_NO");
		headerCell83.setCellStyle(style3);

		headerCell84.setCellValue("IFSC_CODE");
		headerCell84.setCellStyle(style3);

		headerCell85.setCellValue("ADDITIONAL_REF_NO");
		headerCell85.setCellStyle(style3);

		headerCell86.setCellValue("PAYMENT_REASON");
		headerCell86.setCellStyle(style3);

		List<ExportOneRsData> transactionList4 = companyinitiateexportservice.co_initiatedAllOneRsData(startdate,enddate);
		//policyNo, beneficiaryName, beneAccountNo, ifscCode, additionalRefNo, paymentReason
		for (int row = 1; row <= transactionList4.size(); row++) {
			XSSFRow empDataRow = sheet12.createRow(row);

			XSSFCell policyNo = empDataRow.createCell(0);
			XSSFCell beneficiaryName = empDataRow.createCell(1);
			XSSFCell beneAccountNo = empDataRow.createCell(2);
			XSSFCell ifscCode = empDataRow.createCell(3);
			XSSFCell additionalRefNo = empDataRow.createCell(4);
			XSSFCell paymentReason = empDataRow.createCell(5);

			policyNo.setCellValue(transactionList4.get(row - 1).getPolicyNo());
			beneficiaryName.setCellValue(transactionList4.get(row - 1).getBeneficiaryName());
			beneAccountNo.setCellValue(transactionList4.get(row - 1).getBeneAccountNo());
			ifscCode.setCellValue(transactionList4.get(row - 1).getIfscCode());
			additionalRefNo.setCellValue(transactionList4.get(row - 1).getAdditionalRefNo());
			paymentReason.setCellValue(transactionList4.get(row - 1).getPaymentReason());
			
			policyNo.setCellStyle(style2);
			beneficiaryName.setCellStyle(style2);
			beneAccountNo.setCellStyle(style2);
			ifscCode.setCellStyle(style2);
			additionalRefNo.setCellStyle(style2);
			paymentReason.setCellStyle(style2);

		}
		

		// ==============End==================
		
		
		// =============One RS not Done Sheet=====================

				XSSFSheet sheet13 = workbook.createSheet("Refer to ipru");
				XSSFRow rowHeader13 = sheet13.createRow(0);
				XSSFCell headerCell87 = rowHeader13.createCell(0);
				XSSFCell headerCell88 = rowHeader13.createCell(1);
				XSSFCell headerCell89 = rowHeader13.createCell(2);
				XSSFCell headerCell90 = rowHeader13.createCell(3);
				XSSFCell headerCell91 = rowHeader13.createCell(4);
				XSSFCell headerCell92 = rowHeader13.createCell(5);
				XSSFCell headerCell93 = rowHeader13.createCell(6);
				XSSFCell headerCell94 = rowHeader13.createCell(7);
				XSSFCell headerCell95 = rowHeader13.createCell(8);
				XSSFCell headerCell96 = rowHeader13.createCell(9);
				XSSFCell headerCell97 = rowHeader13.createCell(10);
	 			
			 
				XSSFFont font13 = workbook.createFont();
				font13.setFontName("Calibri");
				font13.setFontHeightInPoints((short) 11);

				DataFormat fmt213 = workbook.createDataFormat();
				CellStyle cellStyle13 = workbook.createCellStyle();
				cellStyle13.setDataFormat(fmt213.getFormat("@"));

				XSSFCellStyle style4 = workbook.createCellStyle();
				style4.setFont(font11);
				style4.setDataFormat(fmt212.getFormat("@"));
				style4.setBorderTop(BorderStyle.THIN);
				style4.setBorderBottom(BorderStyle.THIN);
				style4.setBorderRight(BorderStyle.THIN);
				style4.setBorderLeft(BorderStyle.THIN);

				headerCell87.setCellValue("Date");
				headerCell87.setCellStyle(style3);

				headerCell88.setCellValue("Policy No");
				headerCell88.setCellStyle(style3);

				headerCell89.setCellValue("Application No");
				headerCell89.setCellStyle(style3);

				headerCell90.setCellValue("PRN");
				headerCell90.setCellStyle(style3);

				headerCell91.setCellValue("Process Name");
				headerCell91.setCellStyle(style3);

				headerCell92.setCellValue("Payout Value (Rs.)");
				headerCell92.setCellStyle(style3);

				headerCell93.setCellValue("owner/LA as per Life Asia");
				headerCell93.setCellStyle(style3);

				headerCell94.setCellValue("As per bank proof name");
				headerCell94.setCellStyle(style3);

				headerCell95.setCellValue("Rs.1 name");
				headerCell95.setCellStyle(style3);

				headerCell96.setCellValue("Full Name as KYC");
				headerCell96.setCellStyle(style3);

				headerCell97.setCellValue("REASON");
				headerCell97.setCellStyle(style3);
 
				List<ExportReferToIpru> transactionList5 = companyinitiateexportservice.refertoIpru(startdate,enddate);
				//policyNo, beneficiaryName, beneAccountNo, ifscCode, additionalRefNo, paymentReason
				for (int row = 1; row <= transactionList5.size(); row++) {
					XSSFRow empDataRow = sheet13.createRow(row);

					
					XSSFCell date = empDataRow.createCell(0);
					XSSFCell contractno = empDataRow.createCell(1);
					XSSFCell applicationNo = empDataRow.createCell(2);
					XSSFCell prn = empDataRow.createCell(3);
					XSSFCell processName = empDataRow.createCell(4);
					XSSFCell payoutValue = empDataRow.createCell(5);
					XSSFCell owner = empDataRow.createCell(6);
					XSSFCell bankProof = empDataRow.createCell(7);
					XSSFCell rsOneName = empDataRow.createCell(8);
					XSSFCell kycName = empDataRow.createCell(9);
					XSSFCell reason = empDataRow.createCell(10);
					 
					date.setCellValue(transactionList5.get(row - 1).getDate());
					contractno.setCellValue(transactionList5.get(row - 1).getContractno());
					applicationNo.setCellValue(transactionList5.get(row - 1).getApplicationNo());
					prn.setCellValue(transactionList5.get(row - 1).getPrn());
					processName.setCellValue(transactionList5.get(row - 1).getProcessName());
					payoutValue.setCellValue(transactionList5.get(row - 1).getPayoutValue());
					owner.setCellValue(transactionList5.get(row - 1).getOwner());
					bankProof.setCellValue(transactionList5.get(row - 1).getBankProof());
					rsOneName.setCellValue(transactionList5.get(row - 1).getRsOneName());
					kycName.setCellValue(transactionList5.get(row - 1).getKycName());
					reason.setCellValue(transactionList5.get(row - 1).getReason());
				 
					date.setCellStyle(style4);
					contractno.setCellStyle(style4);
					applicationNo.setCellStyle(style4);
					prn.setCellStyle(style4);
					processName.setCellStyle(style4);
					payoutValue.setCellStyle(style4);
					owner.setCellStyle(style4);
					bankProof.setCellStyle(style4);
					rsOneName.setCellStyle(style4);
					kycName.setCellStyle(style4);
					reason.setCellStyle(style4);
 					
				 

				}
				

				// ==============End==================

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/Co-initiated Epm Payoutfile_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/Co-initiated Epm Payoutfile_" + today + ".xlsx";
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
