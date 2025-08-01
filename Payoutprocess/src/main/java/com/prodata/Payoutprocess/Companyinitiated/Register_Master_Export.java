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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_RegisterFile;
import com.prodata.Payoutprocess.repo.RegisterRepo;
@Service
public class Register_Master_Export implements ExportProcessor {

	@Autowired
	RegisterRepo  registerexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("RegisterMaster");
		XSSFRow rowHeader = sheet.createRow(0);
		XSSFCell headerCell0 = rowHeader.createCell(0);
		XSSFCell headerCell1 = rowHeader.createCell(1);
		XSSFCell headerCell2 = rowHeader.createCell(2);
		XSSFCell headerCell3 = rowHeader.createCell(3);
		XSSFCell headerCell4 = rowHeader.createCell(4);
		XSSFCell headerCell5 = rowHeader.createCell(5);
		XSSFCell headerCell6 = rowHeader.createCell(6);
		XSSFCell headerCell7 = rowHeader.createCell(7);
		XSSFCell headerCell8 = rowHeader.createCell(8);
		XSSFCell headerCell9 = rowHeader.createCell(9);
		XSSFCell headerCell10 = rowHeader.createCell(10);
		XSSFCell headerCell11 = rowHeader.createCell(11);
		XSSFCell headerCell12 = rowHeader.createCell(12);
		XSSFCell headerCell13 = rowHeader.createCell(13);
		XSSFCell headerCell14 = rowHeader.createCell(14);
		XSSFCell headerCell15 = rowHeader.createCell(15);
		XSSFCell headerCell16 = rowHeader.createCell(16);
		XSSFCell headerCell17 = rowHeader.createCell(17);
		XSSFCell headerCell18 = rowHeader.createCell(18);
		XSSFCell headerCell19 = rowHeader.createCell(19);
		XSSFCell headerCell20 = rowHeader.createCell(20);
		XSSFCell headerCell21 = rowHeader.createCell(21);
		XSSFCell headerCell22 = rowHeader.createCell(22);
		XSSFCell headerCell23 = rowHeader.createCell(23);
		XSSFCell headerCell24 = rowHeader.createCell(24);
		XSSFCell headerCell25 = rowHeader.createCell(25);
		XSSFCell headerCell26 = rowHeader.createCell(26);
		XSSFCell headerCell27 = rowHeader.createCell(27);
		XSSFCell headerCell28 = rowHeader.createCell(28);
		XSSFCell headerCell29 = rowHeader.createCell(29);
		XSSFCell headerCell30 = rowHeader.createCell(30);
		XSSFCell headerCell31 = rowHeader.createCell(31);
		XSSFCell headerCell32 = rowHeader.createCell(32);
		XSSFCell headerCell33 = rowHeader.createCell(33);
		XSSFCell headerCell34 = rowHeader.createCell(34);
		XSSFCell headerCell35 = rowHeader.createCell(35);
		XSSFCell headerCell36 = rowHeader.createCell(36);
		XSSFCell headerCell37 = rowHeader.createCell(37);
		XSSFCell headerCell38 = rowHeader.createCell(38);
		XSSFCell headerCell39 = rowHeader.createCell(39);
		XSSFCell headerCell40 = rowHeader.createCell(40);
		XSSFCell headerCell41 = rowHeader.createCell(41);
		XSSFCell headerCell42 = rowHeader.createCell(42);
		XSSFCell headerCell43 = rowHeader.createCell(43);
		XSSFCell headerCell44 = rowHeader.createCell(44);
		XSSFCell headerCell45 = rowHeader.createCell(45);
		XSSFCell headerCell46 = rowHeader.createCell(46);
		XSSFCell headerCell47 = rowHeader.createCell(47);
		XSSFCell headerCell48 = rowHeader.createCell(48);
		XSSFCell headerCell49 = rowHeader.createCell(49);
		XSSFCell headerCell50 = rowHeader.createCell(50);
		XSSFCell headerCell51 = rowHeader.createCell(51);
		XSSFCell headerCell52 = rowHeader.createCell(52);
		XSSFCell headerCell53 = rowHeader.createCell(53);
		XSSFCell headerCell54 = rowHeader.createCell(54);
		XSSFCell headerCell55 = rowHeader.createCell(55);
		XSSFCell headerCell56 = rowHeader.createCell(56);
		XSSFCell headerCell57 = rowHeader.createCell(57);
		XSSFCell headerCell58 = rowHeader.createCell(58);
 		 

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

		headerCell0.setCellValue("Policy No");
		headerCell0.setCellStyle(style1);

		headerCell1.setCellValue("Mail confirmation");
		headerCell1.setCellStyle(style1);

		headerCell2.setCellValue("Policy Indicator");
		headerCell2.setCellStyle(style1);

		headerCell3.setCellValue("Application Number");
		headerCell3.setCellStyle(style1);

		headerCell4.setCellValue("ProductCode");
		headerCell4.setCellStyle(style1);

		headerCell5.setCellValue("Policy Status");
		headerCell5.setCellStyle(style1);

		headerCell6.setCellValue("SACSTYP");
		headerCell6.setCellStyle(style1);

		headerCell7.setCellValue("SACSCURBAL");
		headerCell7.setCellStyle(style1);

		headerCell8.setCellValue("USER_PROFILE");
		headerCell8.setCellStyle(style1);

		headerCell9.setCellValue("DATIME");
		headerCell9.setCellStyle(style1);

		headerCell10.setCellValue("TODAY DATE");
		headerCell10.setCellStyle(style1);

		headerCell11.setCellValue("Ageing");
		headerCell11.setCellStyle(style1);

		headerCell12.setCellValue("Ageing Bucket");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Mode");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("PRN");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("Pay Date");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("Auth Date");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style1);

		headerCell18.setCellValue("Reason");
		headerCell18.setCellStyle(style1);

		headerCell19.setCellValue("ACC NO");
		headerCell19.setCellStyle(style1);

		headerCell20.setCellValue("IFSC CODE");
		headerCell20.setCellStyle(style1);

		headerCell21.setCellValue("NM CODE");
		headerCell21.setCellStyle(style1);

		headerCell22.setCellValue("MODE");
		headerCell22.setCellStyle(style1);

		headerCell23.setCellValue("1 RS NAME");
		headerCell23.setCellStyle(style1);

		headerCell24.setCellValue("Cordys remark");
		headerCell24.setCellStyle(style1);

		headerCell25.setCellValue("call desc");
		headerCell25.setCellStyle(style1);

		headerCell26.setCellValue("Rec. Date");
		headerCell26.setCellStyle(style1);

		headerCell27.setCellValue("Policy NO.");
		headerCell27.setCellStyle(style1);

		headerCell28.setCellValue("Call id");
		headerCell28.setCellStyle(style1);

		headerCell29.setCellValue("TOF");
		headerCell29.setCellStyle(style1);

		headerCell30.setCellValue("SOURCE");
		headerCell30.setCellStyle(style1);

		headerCell31.setCellValue("Call desc");
		headerCell31.setCellStyle(style1);

		headerCell32.setCellValue("Ownership");
		headerCell32.setCellStyle(style1);

		headerCell33.setCellValue("Department");
		headerCell33.setCellStyle(style1);

		headerCell34.setCellValue("CALL_ID");
		headerCell34.setCellStyle(style1);

		headerCell35.setCellValue("Client Number");
		headerCell35.setCellStyle(style1);

		headerCell36.setCellValue("Customer Name");
		headerCell36.setCellStyle(style1);

		headerCell37.setCellValue("Assignee ID");
		headerCell37.setCellStyle(style1);

		headerCell38.setCellValue("Assignee name");
		headerCell38.setCellStyle(style1);

		headerCell39.setCellValue("DEATH Date");
		headerCell39.setCellStyle(style1);

		headerCell40.setCellValue("MWPA");
		headerCell40.setCellStyle(style1);

		headerCell41.setCellValue("Customer Name");
		headerCell41.setCellStyle(style1);

		headerCell42.setCellValue("PRN");
		headerCell42.setCellStyle(style1);

		headerCell43.setCellValue("Client ID");
		headerCell43.setCellStyle(style1);

		headerCell44.setCellValue("Reqn Type");
		headerCell44.setCellStyle(style1);

		headerCell45.setCellValue("Payment Reason");
		headerCell45.setCellStyle(style1);

		headerCell46.setCellValue("Auth Date");
		headerCell46.setCellStyle(style1);

		headerCell47.setCellValue("Status/Decision");
		headerCell47.setCellStyle(style1);

		headerCell48.setCellValue("Remarks");
		headerCell48.setCellStyle(style1);

		headerCell49.setCellValue("Final Remark");
		headerCell49.setCellStyle(style1);

		headerCell50.setCellValue("STATUS");
		headerCell50.setCellStyle(style1);

		headerCell51.setCellValue("WORK");
		headerCell51.setCellStyle(style1);

		headerCell52.setCellValue("SAMPLING(122)");
		headerCell52.setCellStyle(style1);

		headerCell53.setCellValue("REMARKS(123)");
		headerCell53.setCellStyle(style1);

		headerCell54.setCellValue("Rs. NAME (121)");
		headerCell54.setCellStyle(style1);

		headerCell55.setCellValue("Rs. status (115)");
		headerCell55.setCellStyle(style1);

		headerCell56.setCellValue("Call Source");
		headerCell56.setCellStyle(style1);

		headerCell57.setCellValue("Legal MIS");
		headerCell57.setCellStyle(style1);

		headerCell58.setCellValue("Base / Non base");
		headerCell58.setCellStyle(style1);


		List<Export_RegisterFile> transactionList = registerexportservice.RegisterMasterExportOKCase(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell policyNo = empDataRow.createCell(0);
			XSSFCell mailConfirmation = empDataRow.createCell(1);
			XSSFCell policyIndicator = empDataRow.createCell(2);
			XSSFCell applicationNumber = empDataRow.createCell(3);
			XSSFCell productCode = empDataRow.createCell(4);
			XSSFCell policyStatus = empDataRow.createCell(5);
			XSSFCell sacstyp = empDataRow.createCell(6);
			XSSFCell sacscurbal = empDataRow.createCell(7);
			XSSFCell userProfile = empDataRow.createCell(8);
			XSSFCell datime = empDataRow.createCell(9);
			XSSFCell todayDate = empDataRow.createCell(10);
			XSSFCell ageing = empDataRow.createCell(11);
			XSSFCell ageingBucket = empDataRow.createCell(12);
			XSSFCell mode = empDataRow.createCell(13);
			XSSFCell prn = empDataRow.createCell(14);
			XSSFCell payDate = empDataRow.createCell(15);
			XSSFCell authDate = empDataRow.createCell(16);
			XSSFCell remark = empDataRow.createCell(17);
			XSSFCell reason = empDataRow.createCell(18);
			XSSFCell accNo = empDataRow.createCell(19);
			XSSFCell ifscCode = empDataRow.createCell(20);
			XSSFCell nmCode = empDataRow.createCell(21);
			XSSFCell modeType = empDataRow.createCell(22);
			XSSFCell rsName = empDataRow.createCell(23);
			XSSFCell cordysRemark = empDataRow.createCell(24);
			XSSFCell callDesc = empDataRow.createCell(25);
			XSSFCell recDate = empDataRow.createCell(26);
			XSSFCell policyNo2 = empDataRow.createCell(27);
			XSSFCell callId = empDataRow.createCell(28);
			XSSFCell tof = empDataRow.createCell(29);
			XSSFCell source = empDataRow.createCell(30);
			XSSFCell callDescription = empDataRow.createCell(31);
			XSSFCell ownership = empDataRow.createCell(32);
			XSSFCell department = empDataRow.createCell(33);
			XSSFCell callIdField = empDataRow.createCell(34);
			XSSFCell clientNumber = empDataRow.createCell(35);
			XSSFCell customerName = empDataRow.createCell(36);
			XSSFCell assigneeId = empDataRow.createCell(37);
			XSSFCell assigneeName = empDataRow.createCell(38);
			XSSFCell deathDate = empDataRow.createCell(39);
			XSSFCell mwpa = empDataRow.createCell(40);
			XSSFCell customerNameDuplicate = empDataRow.createCell(41);
			XSSFCell prnDuplicate = empDataRow.createCell(42);
			XSSFCell clientId = empDataRow.createCell(43);
			XSSFCell reqnType = empDataRow.createCell(44);
			XSSFCell paymentReason = empDataRow.createCell(45);
			XSSFCell authDateDuplicate = empDataRow.createCell(46);
			XSSFCell statusDecision = empDataRow.createCell(47);
			XSSFCell remarks = empDataRow.createCell(48);
			XSSFCell finalRemark = empDataRow.createCell(49);
			XSSFCell status = empDataRow.createCell(50);
			XSSFCell work = empDataRow.createCell(51);
			XSSFCell sampling = empDataRow.createCell(52);
			XSSFCell remarks2 = empDataRow.createCell(53);
			XSSFCell rsName2 = empDataRow.createCell(54);
			XSSFCell rsStatus = empDataRow.createCell(55);
			XSSFCell callSource = empDataRow.createCell(56);
			XSSFCell legalMis = empDataRow.createCell(57);
			XSSFCell baseNonBase = empDataRow.createCell(58);


			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			mailConfirmation.setCellValue("");
			policyIndicator.setCellValue("");
			applicationNumber.setCellValue(transactionList.get(row - 1).getApplicationNumber());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			policyStatus.setCellValue(transactionList.get(row - 1).getPolicyStatus());
			sacstyp.setCellValue(transactionList.get(row - 1).getSacstyp());
			sacscurbal.setCellValue(transactionList.get(row - 1).getSacsCurBal());
			userProfile.setCellValue(transactionList.get(row - 1).getUserProfile());
			datime.setCellValue(transactionList.get(row - 1).getDatime());
			todayDate.setCellValue(transactionList.get(row - 1).getTodayDate());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			ageingBucket.setCellValue(transactionList.get(row - 1).getAgeingBucket());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			payDate.setCellValue(transactionList.get(row - 1).getPayDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			accNo.setCellValue(transactionList.get(row - 1).getAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			nmCode.setCellValue(transactionList.get(row - 1).getNmCode());
			modeType.setCellValue(transactionList.get(row - 1).getYesMode());
			rsName.setCellValue(transactionList.get(row - 1).getOneRsName());
			cordysRemark.setCellValue(transactionList.get(row - 1).getCordysRemark());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			recDate.setCellValue(transactionList.get(row - 1).getRecDate());
			policyNo2.setCellValue(transactionList.get(row - 1).getChqPolicyNo());
			callId.setCellValue(transactionList.get(row - 1).getChqCallId());
			tof.setCellValue(transactionList.get(row - 1).getTof());
			source.setCellValue(transactionList.get(row - 1).getSource());
			callDescription.setCellValue(transactionList.get(row - 1).getHoldcallDesc());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			department.setCellValue(transactionList.get(row - 1).getDepartment());
			callIdField.setCellValue(transactionList.get(row - 1).getCallId());
			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			assigneeId.setCellValue(transactionList.get(row - 1).getAssigneeId());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName());
			deathDate.setCellValue(transactionList.get(row - 1).getDeathDate());
			mwpa.setCellValue(transactionList.get(row - 1).getMwpa());
			customerNameDuplicate.setCellValue(transactionList.get(row - 1).getTotCustName());
			prnDuplicate.setCellValue(transactionList.get(row - 1).getTotPrn());
			clientId.setCellValue(transactionList.get(row - 1).getClientId());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			authDateDuplicate.setCellValue(transactionList.get(row - 1).getTotAuthDate());
			statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
			remarks.setCellValue(transactionList.get(row - 1).getTotRemark());
			finalRemark.setCellValue(transactionList.get(row - 1).getTotFinalRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			work.setCellValue(transactionList.get(row - 1).getWork());
			sampling.setCellValue(transactionList.get(row - 1).getSampling());
			remarks2.setCellValue(transactionList.get(row - 1).getSamplingRemark());
			rsName2.setCellValue(transactionList.get(row - 1).getRsName());
			rsStatus.setCellValue(transactionList.get(row - 1).getRsStatus());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			legalMis.setCellValue(transactionList.get(row - 1).getLegalMis());
			baseNonBase.setCellValue(transactionList.get(row - 1).getBaseNonBase());


			policyNo.setCellStyle(style1);
			mailConfirmation.setCellStyle(style1);
			policyIndicator.setCellStyle(style1);
			applicationNumber.setCellStyle(style1);
			productCode.setCellStyle(style1);
			policyStatus.setCellStyle(style1);
			sacstyp.setCellStyle(style1);
			sacscurbal.setCellStyle(style1);
			userProfile.setCellStyle(style1);
			datime.setCellStyle(style1);
			todayDate.setCellStyle(style1);
			ageing.setCellStyle(style1);
			ageingBucket.setCellStyle(style1);
			mode.setCellStyle(style1);
			prn.setCellStyle(style1);
			payDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			remark.setCellStyle(style1);
			reason.setCellStyle(style1);
			accNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			nmCode.setCellStyle(style1);
			modeType.setCellStyle(style1);
			rsName.setCellStyle(style1);
			cordysRemark.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			recDate.setCellStyle(style1);
			policyNo2.setCellStyle(style1);
			callId.setCellStyle(style1);
			tof.setCellStyle(style1);
			source.setCellStyle(style1);
			callDescription.setCellStyle(style1);
			ownership.setCellStyle(style1);
			department.setCellStyle(style1);
			callIdField.setCellStyle(style1);
			clientNumber.setCellStyle(style1);
			customerName.setCellStyle(style1);
			assigneeId.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			deathDate.setCellStyle(style1);
			mwpa.setCellStyle(style1);
			customerNameDuplicate.setCellStyle(style1);
			prnDuplicate.setCellStyle(style1);
			clientId.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			authDate.setCellStyle(style1);
			statusDecision.setCellStyle(style1);
			authDateDuplicate.setCellStyle(style1);
			remarks.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			status.setCellStyle(style1);
			work.setCellStyle(style1);
			sampling.setCellStyle(style1);
			remarks2.setCellStyle(style1);
			rsName2.setCellStyle(style1);
			rsStatus.setCellStyle(style1);
			callSource.setCellStyle(style1);
			legalMis.setCellStyle(style1);
			baseNonBase.setCellStyle(style1);

		}
 

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/Register Master_" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/Register Master_" + today + ".xlsx";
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
