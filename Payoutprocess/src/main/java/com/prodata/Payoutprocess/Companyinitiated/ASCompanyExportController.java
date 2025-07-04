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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.AutoExportProcessor;
import com.prodata.Payoutprocess.model.AutoSamplingModel;
import com.prodata.Payoutprocess.repo.AutoSamplingRepo;
import com.prodata.Payoutprocess.repo.impl.AutoSamplingRepoImpl;

@Service
public class ASCompanyExportController implements AutoExportProcessor{

	
	@Autowired
	AutoSamplingRepo autoSamplingRepo;

	@Autowired
	AutoSamplingRepoImpl autoSamplingRepoImpl;
	
	@Autowired
	JdbcTemplate jdbcTemplate;


	@Override
	public ResponseEntity<InputStreamResource> fileexport(HttpSession s) throws IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();

//		XSSFSheet sheet1 = workbook.createSheet("Summary");
//
//		firstBodMis(workbook, sheet1);

		XSSFSheet sheet = workbook.createSheet("Prodata");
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

		XSSFFont font = workbook.createFont();
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(false);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Mulish SemiBold");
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

		headerCell1.setCellValue("PRN_NO");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("POLICY_NO");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Ac.No");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("SAMPLING_STATUS");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("AUTO_SAMPLING_REMARKS");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("LIFE_ASIA_NAME");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("BANK_BENE_NAME");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("BENEFICIARY_NAME");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CORDYS_MATCHED_PERCETAGE");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("LIFE_ASIA_BENEFICIARY_PERCENTAGE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("LIFE_ASIA_BENE_PERCENTAGE");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("NAME_MATCHED");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("DATE_OF_BIRTH");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("VENDOR_NAME");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("BANK_PAYMENT_STATUS");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("VENDOR_REMARKS");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("IPRU_MANAGER_REMARKS");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("DISCREPANCY_REMARKS");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("VERIFICATION_NAME");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("BANK_DOCUMENTS_VERIFIED");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("LEVEL_OF_MISMATCH");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("OTHER_DOCUMENTS");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("CALL_ID");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("FINAL_DECISION");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("PAYMENT_AMOUNT");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("PRODUCT_CODE");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Pay Type");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Reasons");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Final Remarks");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Actionable");
		headerCell30.setCellStyle(style);

		List<AutoSamplingModel> transactionList = autoSamplingRepo.autoSamplingMis();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell acNo = empDataRow.createCell(2);
			XSSFCell samplingStatus = empDataRow.createCell(3);
			XSSFCell autoSamplingRemarks = empDataRow.createCell(4);
			XSSFCell lifeAsiaName = empDataRow.createCell(5);
			XSSFCell bankBeneName = empDataRow.createCell(6);
			XSSFCell beneficiaryName = empDataRow.createCell(7);
			XSSFCell cordysMatchedPercetage = empDataRow.createCell(8);
			XSSFCell lifeAsiaBeneficiaryPercentage = empDataRow.createCell(9);
			XSSFCell lifeAsiaBenePercentage = empDataRow.createCell(10);
			XSSFCell nameMatched = empDataRow.createCell(11);
			XSSFCell dateOfBirth = empDataRow.createCell(12);
			XSSFCell vendorName = empDataRow.createCell(13);
			XSSFCell bankPaymentStatus = empDataRow.createCell(14);
			XSSFCell vendorRemarks = empDataRow.createCell(15);
			XSSFCell ipruManagerRemarks = empDataRow.createCell(16);
			XSSFCell discrepancyRemarks = empDataRow.createCell(17);
			XSSFCell verificationName = empDataRow.createCell(18);
			XSSFCell bankDocumentsVerified = empDataRow.createCell(19);
			XSSFCell levelOfMismatch = empDataRow.createCell(20);
			XSSFCell otherDocuments = empDataRow.createCell(21);
			XSSFCell callId = empDataRow.createCell(22);
			XSSFCell finalDecision = empDataRow.createCell(23);
			XSSFCell paymentAmount = empDataRow.createCell(24);
			XSSFCell productCode = empDataRow.createCell(25);
			XSSFCell payType = empDataRow.createCell(26);
			XSSFCell reasons = empDataRow.createCell(27);
			XSSFCell finalRemaks = empDataRow.createCell(28);
			XSSFCell actionable = empDataRow.createCell(29);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			acNo.setCellValue(transactionList.get(row - 1).getAcNo());
			samplingStatus.setCellValue(transactionList.get(row - 1).getSamplingStatus());
			autoSamplingRemarks.setCellValue(transactionList.get(row - 1).getAutoSamplingRemarks());
			lifeAsiaName.setCellValue(transactionList.get(row - 1).getLifeAsiaName());
			bankBeneName.setCellValue(transactionList.get(row - 1).getBankBeneName());
			beneficiaryName.setCellValue(transactionList.get(row - 1).getBeneficiaryName());
			cordysMatchedPercetage.setCellValue(transactionList.get(row - 1).getCordysMatchedPercetage());
			lifeAsiaBeneficiaryPercentage.setCellValue(transactionList.get(row - 1).getLifeAsiaBeneficiaryPercentage());
			lifeAsiaBenePercentage.setCellValue(transactionList.get(row - 1).getLifeAsiaBenePercentage());
			nameMatched.setCellValue(transactionList.get(row - 1).getNameMatched());
			dateOfBirth.setCellValue(transactionList.get(row - 1).getDateOfBirth());
			vendorName.setCellValue(transactionList.get(row - 1).getVendorName());
			bankPaymentStatus.setCellValue(transactionList.get(row - 1).getBankPaymentStatus());
			vendorRemarks.setCellValue(transactionList.get(row - 1).getVendorRemarks());
			ipruManagerRemarks.setCellValue(transactionList.get(row - 1).getIpruManagerRemarks());
			discrepancyRemarks.setCellValue(transactionList.get(row - 1).getDiscrepancyRemarks());
			verificationName.setCellValue(transactionList.get(row - 1).getVerificationName());
			bankDocumentsVerified.setCellValue(transactionList.get(row - 1).getBankDocumentsVerified());
			levelOfMismatch.setCellValue(transactionList.get(row - 1).getLevelOfMismatch());
			otherDocuments.setCellValue(transactionList.get(row - 1).getOtherDocuments());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			finalDecision.setCellValue(transactionList.get(row - 1).getFinalDecision());
			paymentAmount.setCellValue(transactionList.get(row - 1).getPaymentAmount());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
			reasons.setCellValue(transactionList.get(row - 1).getReasons());
			finalRemaks.setCellValue(transactionList.get(row - 1).getFinalRemaks());
			actionable.setCellValue(transactionList.get(row - 1).getActionable());

			prnNo.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			acNo.setCellStyle(style1);
			samplingStatus.setCellStyle(style1);
			autoSamplingRemarks.setCellStyle(style1);
			lifeAsiaName.setCellStyle(style1);
			bankBeneName.setCellStyle(style1);
			beneficiaryName.setCellStyle(style1);
			cordysMatchedPercetage.setCellStyle(style1);
			lifeAsiaBeneficiaryPercentage.setCellStyle(style1);
			lifeAsiaBenePercentage.setCellStyle(style1);
			nameMatched.setCellStyle(style1);
			dateOfBirth.setCellStyle(style1);
			vendorName.setCellStyle(style1);
			bankPaymentStatus.setCellStyle(style1);
			vendorRemarks.setCellStyle(style1);
			ipruManagerRemarks.setCellStyle(style1);
			discrepancyRemarks.setCellStyle(style1);
			verificationName.setCellStyle(style1);
			bankDocumentsVerified.setCellStyle(style1);
			levelOfMismatch.setCellStyle(style1);
			otherDocuments.setCellStyle(style1);
			callId.setCellStyle(style1);
			finalDecision.setCellStyle(style1);
			paymentAmount.setCellStyle(style1);
			productCode.setCellStyle(style1);
			payType.setCellStyle(style1);
			reasons.setCellStyle(style1);
			finalRemaks.setCellStyle(style1);
			actionable.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//Upload/Auto Sampling Automation/Output/AutoSamplingCompanyExport" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//Upload/Auto Sampling Automation/Output/AutoSamplingCompanyExport" + today
					+ ".xlsx";
			File file = new File(fileName);
			// System.out.println("file name is............. " + file);
			String filename = file.toString();
			// System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
