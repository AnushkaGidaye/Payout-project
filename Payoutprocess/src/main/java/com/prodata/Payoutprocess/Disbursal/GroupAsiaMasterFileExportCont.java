package com.prodata.Payoutprocess.Disbursal;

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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaMasterFileExportCont implements ExportProcessor {

	@Autowired
	GroupAsiaRepo groupAsiaRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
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
		XSSFCell headerCell14 = rowHeader.createCell(13);
		XSSFCell headerCell15 = rowHeader.createCell(14);
		XSSFCell headerCell16 = rowHeader.createCell(15);
		XSSFCell headerCell17 = rowHeader.createCell(16);
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		XSSFCell headerCell33 = rowHeader.createCell(32);
		XSSFCell headerCell34 = rowHeader.createCell(33);
		XSSFCell headerCell35 = rowHeader.createCell(34);
		XSSFCell headerCell36 = rowHeader.createCell(35);
		XSSFCell headerCell37 = rowHeader.createCell(36);
		XSSFCell headerCell38 = rowHeader.createCell(37);
		XSSFCell headerCell39 = rowHeader.createCell(38);
		XSSFCell headerCell40 = rowHeader.createCell(39);
		XSSFCell headerCell41 = rowHeader.createCell(40);
		XSSFCell headerCell42 = rowHeader.createCell(41);
		XSSFCell headerCell43 = rowHeader.createCell(42);
		XSSFCell headerCell44 = rowHeader.createCell(43);
		XSSFCell headerCell45 = rowHeader.createCell(44);
		XSSFCell headerCell46 = rowHeader.createCell(45);
		XSSFCell headerCell47 = rowHeader.createCell(46);
		XSSFCell headerCell48 = rowHeader.createCell(47);
		XSSFCell headerCell49 = rowHeader.createCell(48);
		XSSFCell headerCell50 = rowHeader.createCell(49);
		XSSFCell headerCell51 = rowHeader.createCell(50);
		XSSFCell headerCell52 = rowHeader.createCell(51);
		XSSFCell headerCell53 = rowHeader.createCell(52);
		XSSFCell headerCell54 = rowHeader.createCell(53);
		XSSFCell headerCell55 = rowHeader.createCell(54);
		XSSFCell headerCell56 = rowHeader.createCell(55);
		XSSFCell headerCell57 = rowHeader.createCell(56);
		XSSFCell headerCell58 = rowHeader.createCell(57);
		XSSFCell headerCell59 = rowHeader.createCell(58);
		XSSFCell headerCell60 = rowHeader.createCell(59);
		XSSFCell headerCell61 = rowHeader.createCell(60);
		XSSFCell headerCell62 = rowHeader.createCell(61);
		XSSFCell headerCell63 = rowHeader.createCell(62);
		XSSFCell headerCell64 = rowHeader.createCell(63);
		XSSFCell headerCell65 = rowHeader.createCell(64);
		XSSFCell headerCell66 = rowHeader.createCell(65);
		XSSFCell headerCell67 = rowHeader.createCell(66);
		XSSFCell headerCell68 = rowHeader.createCell(67);
		XSSFCell headerCell69 = rowHeader.createCell(68);
		XSSFCell headerCell70 = rowHeader.createCell(69);
		XSSFCell headerCell71 = rowHeader.createCell(70);
		XSSFCell headerCell72 = rowHeader.createCell(71);


		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Master/1rs_a/c");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("T/f");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Master/1rs_ifsc");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("T/f");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Master/1rs_Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("T/f");
		headerCell7.setCellStyle(style);
		

		headerCell8.setCellValue("User File Name");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("UPLOADED_ON");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("BANK_STATUS");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("STATUS_REMARK");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("STATUS");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("NAME_MATCH_PERCENTAGE");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NAME_MATCHED");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Reason");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Final status");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Confirmation Received");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Cordys Disbursal date_20");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Cordys Reversal_26");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Cordys status_31");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("REJECTION_REASON_33");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Disbursal Date");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Status/Decision");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Remarks");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Status");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("PAYDATE");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("AUTHDATE");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("CLNTNUM");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("REQNNO");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("PAYAMT");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("REQNTYPE");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("CHDRNUM");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("TTMPRCNO");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Customer Name");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("SALUTL");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("LGIVNAME");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("LSURNAME");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("CLTADDR01");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("CLTADDR02");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("CLTADDR03");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("CLTADDR04");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("CLTADDR05");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("LANDMARK");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("CLTPCODE");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("CNTTYPE");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("CTYPEDES");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("AGNTNUM");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("AGGIVNAME");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("LANNO");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("PYMTSURC");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("BANKACCKEY");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("BANKDESC");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("BANKKEY");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("IFSC");
		headerCell54.setCellStyle(style);

		headerCell55.setCellValue("BRANCHDESC");
		headerCell55.setCellStyle(style);

		headerCell56.setCellValue("BANKACCDSC");
		headerCell56.setCellStyle(style);

		headerCell57.setCellValue("REMITTYPE");
		headerCell57.setCellStyle(style);

		headerCell58.setCellValue("DESCR");
		headerCell58.setCellStyle(style);

		headerCell59.setCellValue("AREACDEMV");
		headerCell59.setCellStyle(style);

		headerCell60.setCellValue("STATCODE");
		headerCell60.setCellStyle(style);

		headerCell61.setCellValue("CREATED_ON");
		headerCell61.setCellStyle(style);

		headerCell62.setCellValue("TDSTOT");
		headerCell62.setCellStyle(style);

		headerCell63.setCellValue("GROSS");
		headerCell63.setCellStyle(style);

		headerCell64.setCellValue("REQNBCDE");
		headerCell64.setCellStyle(style);

		headerCell65.setCellValue("DEPENDENT_NO");
		headerCell65.setCellStyle(style);

		headerCell66.setCellValue("MEMBER_NO");
		headerCell66.setCellStyle(style);

		headerCell67.setCellValue("POLICY_ADMIN_SYSTEM");
		headerCell67.setCellStyle(style);

		headerCell68.setCellValue("Policy number");
		headerCell68.setCellStyle(style);

		headerCell69.setCellValue("Master code");
		headerCell69.setCellStyle(style);

		headerCell70.setCellValue("SUBSNUM");
		headerCell70.setCellStyle(style);

		headerCell71.setCellValue("spool");
		headerCell71.setCellStyle(style);
		
		headerCell72.setCellValue("UTR No");
		headerCell72.setCellStyle(style);


		List<GroupAsiaModel> transactionList = groupAsiaRepo.groupAsiaMasterfileConso(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell spoolDate = empDataRow.createCell(0);
			XSSFCell master1rsAc = empDataRow.createCell(1);
			XSSFCell aCTf = empDataRow.createCell(2);
			XSSFCell master1rsifsc = empDataRow.createCell(3);
			XSSFCell ifscTf = empDataRow.createCell(4);
			XSSFCell master1rsName = empDataRow.createCell(5);
			XSSFCell oneRsNametf = empDataRow.createCell(6);
	        XSSFCell userFileName = empDataRow.createCell(7);
			XSSFCell uploadedOn = empDataRow.createCell(8);
			XSSFCell bankStatus = empDataRow.createCell(9);
			XSSFCell statusRemark = empDataRow.createCell(10);
			XSSFCell status = empDataRow.createCell(11);
			XSSFCell nameMatchPercentage = empDataRow.createCell(12);
			XSSFCell nameMatched = empDataRow.createCell(13);
			XSSFCell reason = empDataRow.createCell(14);
			XSSFCell finalStatus = empDataRow.createCell(15);
			XSSFCell confirmationReceived = empDataRow.createCell(16);
			XSSFCell cordysDisbursalDate = empDataRow.createCell(17);
			XSSFCell cordysReversal = empDataRow.createCell(18);
			XSSFCell cordysStatus = empDataRow.createCell(19);
			XSSFCell rejectionReason = empDataRow.createCell(20);
			XSSFCell disbursalDate = empDataRow.createCell(21);
			XSSFCell statusDecision = empDataRow.createCell(22);
			XSSFCell remarks = empDataRow.createCell(23);
			XSSFCell statusAgain = empDataRow.createCell(24);
			XSSFCell payDate = empDataRow.createCell(25);
			XSSFCell authDate = empDataRow.createCell(26);
			XSSFCell clntNum = empDataRow.createCell(27);
			XSSFCell reqnNo = empDataRow.createCell(28);
			XSSFCell payAmt = empDataRow.createCell(29);
			XSSFCell reqnType = empDataRow.createCell(30);
			XSSFCell chdrNum = empDataRow.createCell(31);
			XSSFCell ttmprcNo = empDataRow.createCell(32);
			XSSFCell customerName = empDataRow.createCell(33);
			XSSFCell salutl = empDataRow.createCell(34);
			XSSFCell lgiVName = empDataRow.createCell(35);
			XSSFCell lSurname = empDataRow.createCell(36);
			XSSFCell cltAddr01 = empDataRow.createCell(37);
			XSSFCell cltAddr02 = empDataRow.createCell(38);
			XSSFCell cltAddr03 = empDataRow.createCell(39);
			XSSFCell cltAddr04 = empDataRow.createCell(40);
			XSSFCell cltAddr05 = empDataRow.createCell(41);
			XSSFCell landmark = empDataRow.createCell(42);
			XSSFCell cltPCode = empDataRow.createCell(43);
			XSSFCell cntType = empDataRow.createCell(44);
			XSSFCell cTypeDes = empDataRow.createCell(45);
			XSSFCell agntNum = empDataRow.createCell(46);
			XSSFCell aggiVName = empDataRow.createCell(47);
			XSSFCell lanNo = empDataRow.createCell(48);
			XSSFCell pymtSurc = empDataRow.createCell(49);
			XSSFCell bankAccKey = empDataRow.createCell(50);
			XSSFCell bankDesc = empDataRow.createCell(51);
			XSSFCell bankKey = empDataRow.createCell(52);
			XSSFCell ifsc = empDataRow.createCell(53);
			XSSFCell branchDesc = empDataRow.createCell(54);
			XSSFCell bankAccDsc = empDataRow.createCell(55);
			XSSFCell remitType = empDataRow.createCell(56);
			XSSFCell descr = empDataRow.createCell(57);
			XSSFCell areaCdeMv = empDataRow.createCell(58);
			XSSFCell statCode = empDataRow.createCell(59);
			XSSFCell createdOn = empDataRow.createCell(60);
			XSSFCell tdsTot = empDataRow.createCell(61);
			XSSFCell gross = empDataRow.createCell(62);
			XSSFCell reqnBcde = empDataRow.createCell(63);
			XSSFCell dependentNo = empDataRow.createCell(64);
			XSSFCell memberNo = empDataRow.createCell(65);
			XSSFCell policyAdminSystem = empDataRow.createCell(66);
			XSSFCell policyNumber = empDataRow.createCell(67);
			XSSFCell masterCode = empDataRow.createCell(68);
			XSSFCell subsNum = empDataRow.createCell(69);
			XSSFCell spool = empDataRow.createCell(70);
			XSSFCell utrNo = empDataRow.createCell(71);



			spoolDate.setCellValue(transactionList.get(row - 1).getSpoolDate());
			master1rsAc.setCellValue(transactionList.get(row - 1).getMaster1rsAc());
			aCTf.setCellValue(transactionList.get(row - 1).getaCTf());
			master1rsifsc.setCellValue(transactionList.get(row - 1).getMaster1rsifsc());
			ifscTf.setCellValue(transactionList.get(row - 1).getIfscTf());
			master1rsName.setCellValue(transactionList.get(row - 1).getMaster1rsName());
			oneRsNametf.setCellValue(transactionList.get(row - 1).getOneRsNametf());
			userFileName.setCellValue(transactionList.get(row - 1).getUserFileName());
			uploadedOn.setCellValue(transactionList.get(row - 1).getUploadedOn());
			bankStatus.setCellValue(transactionList.get(row - 1).getBankStatus());
			statusRemark.setCellValue(transactionList.get(row - 1).getStatusRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			nameMatchPercentage.setCellValue(transactionList.get(row - 1).getNameMatchPercentage());
			nameMatched.setCellValue(transactionList.get(row - 1).getNameMatched());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			finalStatus.setCellValue(transactionList.get(row - 1).getFinalStatus());
			confirmationReceived.setCellValue(transactionList.get(row - 1).getConfirmationReceived());
			cordysDisbursalDate.setCellValue(transactionList.get(row - 1).getCordysDisbursaldate20());
			cordysReversal.setCellValue(transactionList.get(row - 1).getCordysReversal26());
			cordysStatus.setCellValue(transactionList.get(row - 1).getCordysStatus31());
			rejectionReason.setCellValue(transactionList.get(row - 1).getRejectionReason33());
			disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			statusAgain.setCellValue(transactionList.get(row - 1).getDisStatus());
			payDate.setCellValue(transactionList.get(row - 1).getPayDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			clntNum.setCellValue(transactionList.get(row - 1).getClntnum());
			reqnNo.setCellValue(transactionList.get(row - 1).getReqnno());
			payAmt.setCellValue(transactionList.get(row - 1).getPayamt());
			reqnType.setCellValue(transactionList.get(row - 1).getReqntype());
			chdrNum.setCellValue(transactionList.get(row - 1).getChdrnum());
			ttmprcNo.setCellValue(transactionList.get(row - 1).getTtmprcno());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			salutl.setCellValue(transactionList.get(row - 1).getSalutl());
			lgiVName.setCellValue(transactionList.get(row - 1).getLgivname());
			lSurname.setCellValue(transactionList.get(row - 1).getLsurname());
			cltAddr01.setCellValue(transactionList.get(row - 1).getCltaddr01());
			cltAddr02.setCellValue(transactionList.get(row - 1).getCltaddr02());
			cltAddr03.setCellValue(transactionList.get(row - 1).getCltaddr03());
			cltAddr04.setCellValue(transactionList.get(row - 1).getCltaddr04());
			cltAddr05.setCellValue(transactionList.get(row - 1).getCltaddr05());
			landmark.setCellValue(transactionList.get(row - 1).getLandmark());
			cltPCode.setCellValue(transactionList.get(row - 1).getCltpcode());
			cntType.setCellValue(transactionList.get(row - 1).getCnttype());
			cTypeDes.setCellValue(transactionList.get(row - 1).getCtypedes());
			agntNum.setCellValue(transactionList.get(row - 1).getAgntnum());
			aggiVName.setCellValue(transactionList.get(row - 1).getAggivname());
			lanNo.setCellValue(transactionList.get(row - 1).getLanno());
			pymtSurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
			bankAccKey.setCellValue(transactionList.get(row - 1).getBankacckey());
			bankDesc.setCellValue(transactionList.get(row - 1).getBankdesc());
			bankKey.setCellValue(transactionList.get(row - 1).getBankkey());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			branchDesc.setCellValue(transactionList.get(row - 1).getBranchdesc());
			bankAccDsc.setCellValue(transactionList.get(row - 1).getBankaccdsc());
			remitType.setCellValue(transactionList.get(row - 1).getRemittype());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			areaCdeMv.setCellValue(transactionList.get(row - 1).getAreacdemv());
			statCode.setCellValue(transactionList.get(row - 1).getStatcode());
			createdOn.setCellValue(transactionList.get(row - 1).getCreatedon());
			tdsTot.setCellValue(transactionList.get(row - 1).getTdstot());
			gross.setCellValue(transactionList.get(row - 1).getGross());
			reqnBcde.setCellValue(transactionList.get(row - 1).getReqnbcde());
			dependentNo.setCellValue(transactionList.get(row - 1).getDependentNo());
			memberNo.setCellValue(transactionList.get(row - 1).getMemberNo());
			policyAdminSystem.setCellValue(transactionList.get(row - 1).getPolicyAdminSystem());
			policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNumber());
			masterCode.setCellValue(transactionList.get(row - 1).getMasterCode());
			subsNum.setCellValue(transactionList.get(row - 1).getSubsnum());
			spool.setCellValue(transactionList.get(row - 1).getSpoolName());
			utrNo.setCellValue(transactionList.get(row - 1).getUtrNo());

			
			
			spoolDate.setCellStyle(style1);
			master1rsAc.setCellStyle(style1);
			aCTf.setCellStyle(style1);
			master1rsifsc.setCellStyle(style1);
			ifscTf.setCellStyle(style1);
			master1rsName.setCellStyle(style1);
			oneRsNametf.setCellStyle(style1);
			userFileName.setCellStyle(style1);
			uploadedOn.setCellStyle(style1);
			bankStatus.setCellStyle(style1);
			statusRemark.setCellStyle(style1);
			status.setCellStyle(style1);
			nameMatchPercentage.setCellStyle(style1);
			nameMatched.setCellStyle(style1);
			reason.setCellStyle(style1);
			finalStatus.setCellStyle(style1);
			confirmationReceived.setCellStyle(style1);
			cordysDisbursalDate.setCellStyle(style1);
			cordysReversal.setCellStyle(style1);
			cordysStatus.setCellStyle(style1);
			rejectionReason.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			statusDecision.setCellStyle(style1);
			remarks.setCellStyle(style1);
			statusAgain.setCellStyle(style1);
			payDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
			reqnNo.setCellStyle(style1);
			payAmt.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			chdrNum.setCellStyle(style1);
			ttmprcNo.setCellStyle(style1);
			customerName.setCellStyle(style1);
			salutl.setCellStyle(style1);
			lgiVName.setCellStyle(style1);
			lSurname.setCellStyle(style1);
			cltAddr01.setCellStyle(style1);
			cltAddr02.setCellStyle(style1);
			cltAddr03.setCellStyle(style1);
			cltAddr04.setCellStyle(style1);
			cltAddr05.setCellStyle(style1);
			landmark.setCellStyle(style1);
			cltPCode.setCellStyle(style1);
			cntType.setCellStyle(style1);
			cTypeDes.setCellStyle(style1);
			agntNum.setCellStyle(style1);
			aggiVName.setCellStyle(style1);
			lanNo.setCellStyle(style1);
			pymtSurc.setCellStyle(style1);
			bankAccKey.setCellStyle(style1);
			bankDesc.setCellStyle(style1);
			bankKey.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			branchDesc.setCellStyle(style1);
			bankAccDsc.setCellStyle(style1);
			remitType.setCellStyle(style1);
			descr.setCellStyle(style1);
			areaCdeMv.setCellStyle(style1);
			statCode.setCellStyle(style1);
			createdOn.setCellStyle(style1);
			tdsTot.setCellStyle(style1);
			gross.setCellStyle(style1);
			reqnBcde.setCellStyle(style1);
			dependentNo.setCellStyle(style1);
			memberNo.setCellStyle(style1);
			policyAdminSystem.setCellStyle(style1);
			policyNumber.setCellStyle(style1);
			masterCode.setCellStyle(style1);
			subsNum.setCellStyle(style1);
			spool.setCellStyle(style1);
			utrNo.setCellStyle(style1);

			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/Group Asia Master File Conso" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/Group Asia Master File Conso" + today
					+ ".xlsx";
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
