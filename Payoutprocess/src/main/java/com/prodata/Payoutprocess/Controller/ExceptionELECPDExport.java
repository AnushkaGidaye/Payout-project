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

import com.prodata.Payoutprocess.model.ExceptionELECPDModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class ExceptionELECPDExport implements ExcepExport {

	@Autowired
	ExceptionRepo exceptionRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String splname,String vendname)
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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setBold(true);
		font1.setFontHeightInPoints((short) 11);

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

		headerCell2.setCellValue("Amt");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Client no");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Pymt Type");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Contract");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Cont.Status");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Pay Type");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Diff Status");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Coll Type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Remarks");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("LA Owner");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Assignee No");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("A/CNo");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("IFSC");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Bank Name");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Benefic'y No");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Product Code");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Product Name");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Fund Source");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Cust Indicator");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Cust Ind Remark");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("STATUS");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Diff Assignee");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Diff Owner");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("IBANK CASES EXCEPT DC MAIL");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("I04 FLCFI PAYTYPE MAIL");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("A01 MATURITY STATUS MAIL");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Count if");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("AM Double payout");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("LPEO");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("LPPS");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("LPS");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("LPMU");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("LN LO");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("LN LA");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("LCAP");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("LCON");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("LEBR");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("LCCW");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Adhar Reason");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("TDS");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("MWPA");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("Employer_Employee");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("Customer Name");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Remark");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("Action");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Reason");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("DESCR");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("VENDOR");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("OWNERSHIP");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("INSTRCUTION");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("DISCREPANCY CAMS");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("Status");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("Cordy's Status");
		headerCell54.setCellStyle(style);

		List<ExceptionELECPDModel> transactionList = exceptionRepo.ExceptionELECPDfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell amt = empDataRow.createCell(1);
			XSSFCell clientNo = empDataRow.createCell(2);
			XSSFCell pymtType = empDataRow.createCell(3);
			XSSFCell contract = empDataRow.createCell(4);
			XSSFCell contStatus = empDataRow.createCell(5);
			XSSFCell payType = empDataRow.createCell(6);
			XSSFCell diffStatus = empDataRow.createCell(7);
			XSSFCell collType = empDataRow.createCell(8);
			XSSFCell remarks = empDataRow.createCell(9);
			XSSFCell laOwner = empDataRow.createCell(10);
			XSSFCell assigneeNo = empDataRow.createCell(11);
			XSSFCell acNo = empDataRow.createCell(12);
			XSSFCell ifsc = empDataRow.createCell(13);
			XSSFCell bankName = empDataRow.createCell(14);
			XSSFCell beneficyNo = empDataRow.createCell(15);
			XSSFCell productCode = empDataRow.createCell(16);
			XSSFCell productName = empDataRow.createCell(17);
			XSSFCell fundSource = empDataRow.createCell(18);
			XSSFCell custIndicator = empDataRow.createCell(19);
			XSSFCell custindRemark = empDataRow.createCell(20);
			XSSFCell status = empDataRow.createCell(21);
			XSSFCell diffAssignee = empDataRow.createCell(22);
			XSSFCell diffOwner = empDataRow.createCell(23);
			XSSFCell ibankCasesExceptDcMail = empDataRow.createCell(24);
			XSSFCell i04FlcfiPaytypemail = empDataRow.createCell(25);
			XSSFCell a01MaturityStatusMail = empDataRow.createCell(26);
			XSSFCell countIf = empDataRow.createCell(27);
			XSSFCell amDoublePayout = empDataRow.createCell(28);
			XSSFCell lpeo = empDataRow.createCell(29);
			XSSFCell lpps = empDataRow.createCell(30);
			XSSFCell lps = empDataRow.createCell(31);
			XSSFCell lpmu = empDataRow.createCell(32);
			XSSFCell lnLo = empDataRow.createCell(33);
			XSSFCell lnLa = empDataRow.createCell(34);
			XSSFCell lcap = empDataRow.createCell(35);
			XSSFCell lcon = empDataRow.createCell(36);
			XSSFCell lebr = empDataRow.createCell(37);
			XSSFCell lccw = empDataRow.createCell(38);
			XSSFCell adharReason = empDataRow.createCell(39);
			XSSFCell tds = empDataRow.createCell(40);
			XSSFCell mwpa = empDataRow.createCell(41);
			XSSFCell employerEmployee = empDataRow.createCell(42);
			XSSFCell customerName = empDataRow.createCell(43);
			XSSFCell remark = empDataRow.createCell(44);
			XSSFCell action = empDataRow.createCell(45);
			XSSFCell reason = empDataRow.createCell(46);
			XSSFCell descr = empDataRow.createCell(47);
			XSSFCell vendor = empDataRow.createCell(48);
			XSSFCell ownership = empDataRow.createCell(49);
			XSSFCell instrcution = empDataRow.createCell(50);
			XSSFCell discrepancyCams = empDataRow.createCell(51);
			XSSFCell statusBA = empDataRow.createCell(52);
			XSSFCell cordysStatus = empDataRow.createCell(53);

			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			amt.setCellValue(transactionList.get(row - 1).getAmt());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			pymtType.setCellValue(transactionList.get(row - 1).getPymtType());
			contract.setCellValue(transactionList.get(row - 1).getContract());
			contStatus.setCellValue(transactionList.get(row - 1).getContStatus());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
			diffStatus.setCellValue(transactionList.get(row - 1).getDiffStatus());
			collType.setCellValue(transactionList.get(row - 1).getCollType());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			laOwner.setCellValue(transactionList.get(row - 1).getLaOwner());
			assigneeNo.setCellValue(transactionList.get(row - 1).getAssigneeNo());
			acNo.setCellValue(transactionList.get(row - 1).getAcNo());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			bankName.setCellValue(transactionList.get(row - 1).getBankName());
			beneficyNo.setCellValue(transactionList.get(row - 1).getBeneficyNo());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			productName.setCellValue(transactionList.get(row - 1).getProductName());
			fundSource.setCellValue(transactionList.get(row - 1).getFundSource());
			custIndicator.setCellValue(transactionList.get(row - 1).getCustIndicator());
			custindRemark.setCellValue(transactionList.get(row - 1).getCustindRemark());
			status.setCellValue(transactionList.get(row - 1).getStatus());
			diffAssignee.setCellValue(transactionList.get(row - 1).getDiffAssignee());
			diffOwner.setCellValue(transactionList.get(row - 1).getDiffOwner());
			ibankCasesExceptDcMail.setCellValue(transactionList.get(row - 1).getIbankCasesExceptDcMail());
			i04FlcfiPaytypemail.setCellValue(transactionList.get(row - 1).getI04FlcfiPaytypemail());
			a01MaturityStatusMail.setCellValue(transactionList.get(row - 1).getA01MaturityStatusMail());
			countIf.setCellValue(transactionList.get(row - 1).getCountIf());
			amDoublePayout.setCellValue(transactionList.get(row - 1).getAmDoublePayout());
			lpeo.setCellValue(transactionList.get(row - 1).getLpeo());
			lpps.setCellValue(transactionList.get(row - 1).getLpps());
			lps.setCellValue(transactionList.get(row - 1).getLps());
			lpmu.setCellValue(transactionList.get(row - 1).getLpmu());
			lnLo.setCellValue(transactionList.get(row - 1).getLnLo());
			lnLa.setCellValue(transactionList.get(row - 1).getLnLa());
            lcap.setCellValue(transactionList.get(row - 1).getLcap());
			lcon.setCellValue(transactionList.get(row - 1).getLcon());
			lebr.setCellValue(transactionList.get(row - 1).getLebr());
			lccw.setCellValue(transactionList.get(row - 1).getLccw());
			adharReason.setCellValue(transactionList.get(row - 1).getAdharReason());
			tds.setCellValue(transactionList.get(row - 1).getTds());
			mwpa.setCellValue(transactionList.get(row - 1).getMwpa());
			employerEmployee.setCellValue(transactionList.get(row - 1).getEmployerEmployee());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			action.setCellValue(transactionList.get(row - 1).getAction());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			instrcution.setCellValue(transactionList.get(row - 1).getInstrcution());
			discrepancyCams.setCellValue(transactionList.get(row - 1).getDiscrepancyCams());
			statusBA.setCellValue(transactionList.get(row - 1).getStatusBA());
			cordysStatus.setCellValue(transactionList.get(row - 1).getCordysStatus());

			prnNo.setCellStyle(style1);
			amt.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			pymtType.setCellStyle(style1);
			contract.setCellStyle(style1);
			contStatus.setCellStyle(style1);
			payType.setCellStyle(style1);
			diffStatus.setCellStyle(style1);
			collType.setCellStyle(style1);
			remarks.setCellStyle(style1);
			laOwner.setCellStyle(style1);
			assigneeNo.setCellStyle(style1);
			acNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			bankName.setCellStyle(style1);
			beneficyNo.setCellStyle(style1);
			productCode.setCellStyle(style1);
			productName.setCellStyle(style1);
			fundSource.setCellStyle(style1);
			custIndicator.setCellStyle(style1);
			custindRemark.setCellStyle(style1);
			status.setCellStyle(style1);
			diffAssignee.setCellStyle(style1);
			diffOwner.setCellStyle(style1);
			ibankCasesExceptDcMail.setCellStyle(style1);
			i04FlcfiPaytypemail.setCellStyle(style1);
			a01MaturityStatusMail.setCellStyle(style1);
			countIf.setCellStyle(style1);
			amDoublePayout.setCellStyle(style1);
			lpeo.setCellStyle(style1);
			lpps.setCellStyle(style1);
			lps.setCellStyle(style1);
			lpmu.setCellStyle(style1);
			lnLo.setCellStyle(style1);
			lnLa.setCellStyle(style1);
            lcap.setCellStyle(style1);
			lcon.setCellStyle(style1);
			lebr.setCellStyle(style1);
			lccw.setCellStyle(style1);
			adharReason.setCellStyle(style1);
			tds.setCellStyle(style1);
			mwpa.setCellStyle(style1);
			employerEmployee.setCellStyle(style1);
			customerName.setCellStyle(style1);
			remark.setCellStyle(style1);
			action.setCellStyle(style1);
			reason.setCellStyle(style1);
			descr.setCellStyle(style1);
			vendor.setCellStyle(style1);
			ownership.setCellStyle(style1);
			instrcution.setCellStyle(style1);
			discrepancyCams.setCellStyle(style1);
			statusBA.setCellStyle(style1);
			cordysStatus.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/EXCEPTION FINAL REPORT ELE & CPD" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/EXCEPTION FINAL REPORT ELE & CPD"
					+ today + ".xlsx";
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
