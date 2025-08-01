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

import com.prodata.Payoutprocess.Service.BaseFileExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_SamplingFile_Second;

@Service
public class SamplingCansoExport implements ExportProcessor {

	@Autowired
	BaseFileExportService Companyinitiateexportservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Conso Report");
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
//		XSSFCell headerCell27 = rowHeader.createCell(26);
//		XSSFCell headerCell28 = rowHeader.createCell(27);
//		XSSFCell headerCell29 = rowHeader.createCell(28);
//		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell30 = rowHeader.createCell(26);
        XSSFCell headerCell31 = rowHeader.createCell(27);
		XSSFCell headerCell32 = rowHeader.createCell(28);
		XSSFCell headerCell33 = rowHeader.createCell(29);
		XSSFCell headerCell34 = rowHeader.createCell(30);
		XSSFCell headerCell35 = rowHeader.createCell(31);
		XSSFCell headerCell36 = rowHeader.createCell(32);
		XSSFCell headerCell37 = rowHeader.createCell(33);
		XSSFCell headerCell38 = rowHeader.createCell(34);
		XSSFCell headerCell39 = rowHeader.createCell(35);
		XSSFCell headerCell40 = rowHeader.createCell(36);
		XSSFCell headerCell41 = rowHeader.createCell(37);
		XSSFCell headerCell42 = rowHeader.createCell(38);
		XSSFCell headerCell43 = rowHeader.createCell(39);
		XSSFCell headerCell44 = rowHeader.createCell(40);
		XSSFCell headerCell45 = rowHeader.createCell(41);
		XSSFCell headerCell46 = rowHeader.createCell(42);
		XSSFCell headerCell47 = rowHeader.createCell(43);
		XSSFCell headerCell48 = rowHeader.createCell(44);
		XSSFCell headerCell49 = rowHeader.createCell(45);
//		XSSFCell headerCell50 = rowHeader.createCell(49);

		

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
		
		headerCell10.setCellValue("One Rs Name");
		headerCell10.setCellStyle(style1);
		
		headerCell11.setCellValue("Bank Status");
		headerCell11.setCellStyle(style1);
		
		headerCell12.setCellValue("Bank Remark");
		headerCell12.setCellStyle(style1);

		headerCell13.setCellValue("Client Number");
		headerCell13.setCellStyle(style1);

		headerCell14.setCellValue("Remarks");
		headerCell14.setCellStyle(style1);

		headerCell15.setCellValue("Final_Remarks");
		headerCell15.setCellStyle(style1);

		headerCell16.setCellValue("Discrepancy Reason");
		headerCell16.setCellStyle(style1);

		headerCell17.setCellValue("Sampler Name");
		headerCell17.setCellStyle(style1);

		headerCell18.setCellValue("Maker Name");
		headerCell18.setCellStyle(style1);
		
		headerCell19.setCellValue("Checker Name"); 
		headerCell19.setCellStyle(style1);
		
		headerCell20.setCellValue("Sampling Date"); 
		headerCell20.setCellStyle(style1);
		
		headerCell21.setCellValue("Due Date"); 
		headerCell21.setCellStyle(style1);
		
		headerCell22.setCellValue("Type"); 
		headerCell22.setCellStyle(style1);
		
		headerCell23.setCellValue("Tagging");
		headerCell23.setCellStyle(style1);
		
		headerCell24.setCellValue("Contract_Status");
		headerCell24.setCellStyle(style1);
		
		headerCell25.setCellValue("Product_code");
		headerCell25.setCellStyle(style1);
		
		headerCell26.setCellValue("statcode");
		headerCell26.setCellStyle(style1);

//		headerCell27.setCellValue("Mandate Attach Detach Status");
//		headerCell27.setCellStyle(style1);
//
//		headerCell28.setCellValue("Mandate Remark");
//		headerCell28.setCellStyle(style1);
//
//		headerCell29.setCellValue("Job Date");
//		headerCell29.setCellStyle(style1);
//
//		headerCell30.setCellValue("Status");
//		headerCell30.setCellStyle(style1);
//		
		headerCell30.setCellValue("Deathdate");
		headerCell30.setCellStyle(style1);
		
		headerCell31.setCellValue("MWPA");
		headerCell31.setCellStyle(style1);

		headerCell32.setCellValue("Assignee");
		headerCell32.setCellStyle(style1);

		headerCell33.setCellValue("Assignee Name");
		headerCell33.setCellStyle(style1);

		headerCell34.setCellValue("Mandate Status");
		headerCell34.setCellStyle(style1);

		headerCell35.setCellValue("Payable Amount");
		headerCell35.setCellStyle(style1);

		headerCell36.setCellValue("Month");
		headerCell36.setCellStyle(style1);

		headerCell37.setCellValue("Reason Code New");
		headerCell37.setCellStyle(style1);

		headerCell38.setCellValue("IPRUREMARK");
		headerCell38.setCellStyle(style1);

		headerCell39.setCellValue("Actionable");
		headerCell39.setCellStyle(style1);

		headerCell40.setCellValue("ICICI/NONICICI");
		headerCell40.setCellStyle(style1);

		headerCell41.setCellValue("Mandate status");
		headerCell41.setCellStyle(style1);

		headerCell42.setCellValue("CallID");
		headerCell42.setCellStyle(style1);

		headerCell43.setCellValue("Call Desc");
		headerCell43.setCellStyle(style1);

		headerCell44.setCellValue("RecvdDateDateFormat");
		headerCell44.setCellStyle(style1);

		headerCell45.setCellValue("Repat status");
		headerCell45.setCellStyle(style1);

		headerCell46.setCellValue("Repat reason");
		headerCell46.setCellStyle(style1);

		headerCell47.setCellValue("Mandate Deatchment IPRU confrimation mail by");
		headerCell47.setCellStyle(style1);

		headerCell48.setCellValue("Name Mismatch ipru Remark");
		headerCell48.setCellStyle(style1);

		headerCell49.setCellValue("Name Mismatch IPRU confrimation mail by");
		headerCell49.setCellStyle(style1);

		 
		
		

		List<Export_SamplingFile_Second> transactionList = Companyinitiateexportservice.samplingConsoReport(startdate,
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
			XSSFCell onersName = empDataRow.createCell(9);
			XSSFCell bankStatus = empDataRow.createCell(10);
			XSSFCell bankRemark = empDataRow.createCell(11);
			XSSFCell clientNumber = empDataRow.createCell(12);
			XSSFCell remarks = empDataRow.createCell(13);
			XSSFCell finalRemarks = empDataRow.createCell(14);
			XSSFCell discrepancyReason = empDataRow.createCell(15);
			XSSFCell processByName = empDataRow.createCell(16);
			XSSFCell makername = empDataRow.createCell(17);
			XSSFCell checkername = empDataRow.createCell(18);
 			XSSFCell processByDate = empDataRow.createCell(19);
			XSSFCell dueDate = empDataRow.createCell(20);
			XSSFCell type = empDataRow.createCell(21);
			XSSFCell tagging = empDataRow.createCell(22);
			XSSFCell contractStatus = empDataRow.createCell(23);
			XSSFCell prodcode = empDataRow.createCell(24);
			XSSFCell statcode = empDataRow.createCell(25);
//			XSSFCell adStatus = empDataRow.createCell(26);
//			XSSFCell bdr = empDataRow.createCell(27);
//			XSSFCell jDate = empDataRow.createCell(28);
//			XSSFCell MandateStatus = empDataRow.createCell(29);
			XSSFCell deathDate = empDataRow.createCell(26);
			XSSFCell mwpa = empDataRow.createCell(27);
			XSSFCell assignee = empDataRow.createCell(28);
			XSSFCell assigneeName = empDataRow.createCell(29);
			XSSFCell mandateStatus = empDataRow.createCell(30);
			XSSFCell payableAmount = empDataRow.createCell(31);
			XSSFCell month = empDataRow.createCell(32);
			XSSFCell reasonCodeNew = empDataRow.createCell(33);
			XSSFCell ipruRemark = empDataRow.createCell(34);
			XSSFCell actionable = empDataRow.createCell(35);
			XSSFCell iciciNonicici = empDataRow.createCell(36);
			XSSFCell mandateStatus2 = empDataRow.createCell(37);
			XSSFCell callId = empDataRow.createCell(38);
			XSSFCell callDesc = empDataRow.createCell(39);
			XSSFCell recvdDateDateFormat = empDataRow.createCell(40);
			XSSFCell repatStatus = empDataRow.createCell(41);
			XSSFCell repatReason = empDataRow.createCell(42);
			XSSFCell mandateDetachIpruConfirmationBy = empDataRow.createCell(43);
			XSSFCell nameMismatchIpruRemark = empDataRow.createCell(44);
			XSSFCell nameMismatchIpruConfirmationBy = empDataRow.createCell(45);



			
			

			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			applicationNo.setCellValue(transactionList.get(row - 1).getApplicationNo());
			paymentMode.setCellValue(transactionList.get(row - 1).getPaymentMode());
			bankAccNo.setCellValue(transactionList.get(row - 1).getBankAccNo());
			ifscCode.setCellValue(transactionList.get(row - 1).getIfscCode());
			micrCode.setCellValue(transactionList.get(row - 1).getNmCode());
			bankName.setCellValue(transactionList.get(row - 1).getBankName());
			branchName.setCellValue(transactionList.get(row - 1).getBranchName());
			custFullName.setCellValue(transactionList.get(row - 1).getCustFullName());
			onersName.setCellValue(transactionList.get(row - 1).getOnersname());
			bankStatus.setCellValue(transactionList.get(row - 1).getBankStatus());
			bankRemark.setCellValue(transactionList.get(row - 1).getBankRemark());
			clientNumber.setCellValue(transactionList.get(row - 1).getClientNumber());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
			discrepancyReason.setCellValue(transactionList.get(row - 1).getDiscrepancyReason());
			processByName.setCellValue(transactionList.get(row - 1).getProcessByName());
			makername.setCellValue(transactionList.get(row - 1).getMakerCheckerStatus());
			checkername.setCellValue(transactionList.get(row - 1).getCheckername());
			processByDate.setCellValue(transactionList.get(row - 1).getProcessByDate());
			dueDate.setCellValue(transactionList.get(row - 1).getMaturitydate());
			type.setCellValue(transactionList.get(row - 1).getType());
			tagging.setCellValue(transactionList.get(row - 1).getTagging());
			contractStatus.setCellValue(transactionList.get(row - 1).getContratstatus());
			prodcode.setCellValue(transactionList.get(row - 1).getProdcode());
			statcode.setCellValue(transactionList.get(row - 1).getStatcode());
//			adStatus.setCellValue(transactionList.get(row - 1).getDetachmentstatus());
//			bdr.setCellValue(transactionList.get(row - 1).getBankdetailsremarkMandate());
//			jDate.setCellValue(transactionList.get(row - 1).getJobDate());
//			MandateStatus.setCellValue(transactionList.get(row - 1).getAttachDetachStatus());
			deathDate.setCellValue(transactionList.get(row - 1).getDeathDate());
			mwpa.setCellValue(transactionList.get(row - 1).getMwpa());
			assignee.setCellValue(transactionList.get(row - 1).getAssignee());
			assigneeName.setCellValue(transactionList.get(row - 1).getAssigneeName());
			mandateStatus.setCellValue(transactionList.get(row - 1).getMandateStatus());
			payableAmount.setCellValue(transactionList.get(row - 1).getPayableAmount());
			month.setCellValue(transactionList.get(row - 1).getMonth());
			reasonCodeNew.setCellValue(transactionList.get(row - 1).getReasonCodeNew());
			ipruRemark.setCellValue(transactionList.get(row - 1).getIpruRemark());
			actionable.setCellValue(transactionList.get(row - 1).getActionable());
			iciciNonicici.setCellValue(transactionList.get(row - 1).getIciciNonicici());
			mandateStatus2.setCellValue(transactionList.get(row - 1).getMandateStatus2());
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			callDesc.setCellValue(transactionList.get(row - 1).getCallDesc());
			recvdDateDateFormat.setCellValue(transactionList.get(row - 1).getRecvdDateDateFormat());
			repatStatus.setCellValue(transactionList.get(row - 1).getRepatStatus());
			repatReason.setCellValue(transactionList.get(row - 1).getRepatReason());
			mandateDetachIpruConfirmationBy.setCellValue(transactionList.get(row - 1).getMandateDetachIpruConfirmationBy());
			nameMismatchIpruRemark.setCellValue(transactionList.get(row - 1).getNameMismatchIpruRemark());
			nameMismatchIpruConfirmationBy.setCellValue(transactionList.get(row - 1).getNameMismatchIpruConfirmationBy());

			
			
			contractNo.setCellStyle(style1);
			applicationNo.setCellStyle(style1);
			paymentMode.setCellStyle(style1);
			bankAccNo.setCellStyle(style1);
			ifscCode.setCellStyle(style1);
			micrCode.setCellStyle(style1);
			bankName.setCellStyle(style1);
			branchName.setCellStyle(style1);
			custFullName.setCellStyle(style1);
			onersName.setCellStyle(style1);
			bankStatus.setCellStyle(style1);
			bankRemark.setCellStyle(style1);
			clientNumber.setCellStyle(style1);
			remarks.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			discrepancyReason.setCellStyle(style1);
			processByName.setCellStyle(style1);
			makername.setCellStyle(style1);
			checkername.setCellStyle(style1);
			processByDate.setCellStyle(style1);
			dueDate.setCellStyle(style1);
			type.setCellStyle(style1);
			tagging.setCellStyle(style1);
			contractStatus.setCellStyle(style1);
			prodcode.setCellStyle(style1);
			statcode.setCellStyle(style1);
//			adStatus.setCellStyle(style1);
//			bdr.setCellStyle(style1);
//			jDate.setCellStyle(style1);
//			MandateStatus.setCellStyle(style1);
			deathDate.setCellStyle(style1);
            mwpa.setCellStyle(style1);
			assignee.setCellStyle(style1);
			assigneeName.setCellStyle(style1);
			mandateStatus.setCellStyle(style1);
			payableAmount.setCellStyle(style1);
			month.setCellStyle(style1);
			reasonCodeNew.setCellStyle(style1);
			ipruRemark.setCellStyle(style1);
			actionable.setCellStyle(style1);
			iciciNonicici.setCellStyle(style1);
			mandateStatus2.setCellStyle(style1);
			callId.setCellStyle(style1);
			callDesc.setCellStyle(style1);
			recvdDateDateFormat.setCellStyle(style1);
			repatStatus.setCellStyle(style1);
			repatReason.setCellStyle(style1);
			mandateDetachIpruConfirmationBy.setCellStyle(style1);
			nameMismatchIpruRemark.setCellStyle(style1);
			nameMismatchIpruConfirmationBy.setCellStyle(style1);

			

			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/COI Automation Export/180 Conso Status" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/COI Automation Export/180 Conso Status" + today + ".xlsx";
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
