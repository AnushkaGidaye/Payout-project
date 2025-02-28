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

import com.prodata.Payoutprocess.model.ExceptionELECPDCordys;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class ExceptionEleCpdCordysExport  implements ExcepExport{
	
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

		headerCell2.setCellValue("EXCEPTION_NAME");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("EXCEPTION_POINT");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("EXCEPTION_ERROR");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("EXCEPTION_STATUS");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("CREATED_ON");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Amt");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client no");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Pymt Type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Contract");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Cont.Status");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Pay Type");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("LA Owner");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Assignee No");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("A/CNo");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("IFSC");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Bank Name");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Benefic'y No");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Product Code");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Product Name");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Fund Source");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Cust Indicator");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Cust Ind Remark");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("STATUS");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Customer Name");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Remark");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Action");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Reason");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Reversal Remark");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("DESCR");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("VENDOR");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("OWNERSHIP");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("INSTRCUTION");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("cordys vendor");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("mail sub");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("LPEO");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("LPPS");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("LPS");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("LPMU");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("LN LO");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("LCAP");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("LCON");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("LEBR");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("LCCW");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Pay Type");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("Receipt Date");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Till Date");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("Aging");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("Upload Status");
		headerCell49.setCellStyle(style);

	
	
		
		List<ExceptionELECPDCordys> transactionList = exceptionRepo.ExceptionELECPDCordysfile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell exceptionName = empDataRow.createCell(1);
			XSSFCell exceptionPoint = empDataRow.createCell(2);
			XSSFCell exceptionError = empDataRow.createCell(3);
			XSSFCell exceptionStatus = empDataRow.createCell(4);
			XSSFCell createdOn = empDataRow.createCell(5);
			XSSFCell amt = empDataRow.createCell(6);
			XSSFCell clientNo = empDataRow.createCell(7);
			XSSFCell pymtType = empDataRow.createCell(8);
			XSSFCell contract = empDataRow.createCell(9);
			XSSFCell contStatus = empDataRow.createCell(10);
			XSSFCell payType = empDataRow.createCell(11);
			XSSFCell laOwner = empDataRow.createCell(12);
			XSSFCell assigneeNo = empDataRow.createCell(13);
			XSSFCell acNo = empDataRow.createCell(14);
			XSSFCell ifsc = empDataRow.createCell(15);
			XSSFCell bankName = empDataRow.createCell(16);
			XSSFCell beneficyNo = empDataRow.createCell(17);
			XSSFCell productCode = empDataRow.createCell(18);
			XSSFCell productName = empDataRow.createCell(19);
			XSSFCell fundSource = empDataRow.createCell(20);
			XSSFCell custIndicator = empDataRow.createCell(21);
			XSSFCell custindRemark = empDataRow.createCell(22);
			XSSFCell status = empDataRow.createCell(23);
			XSSFCell customerName = empDataRow.createCell(24);
			XSSFCell remark = empDataRow.createCell(25);
			XSSFCell action = empDataRow.createCell(26);
			XSSFCell reason = empDataRow.createCell(27);
			XSSFCell reversalRemark = empDataRow.createCell(28);
			XSSFCell descr = empDataRow.createCell(29);
			XSSFCell vendor = empDataRow.createCell(30);
			XSSFCell ownership = empDataRow.createCell(31);
			XSSFCell instrcution = empDataRow.createCell(32);
			XSSFCell cordysVendor = empDataRow.createCell(33);
			XSSFCell mailSub = empDataRow.createCell(34);
			XSSFCell lpeo = empDataRow.createCell(35);
			XSSFCell lpps = empDataRow.createCell(36);
			XSSFCell lps = empDataRow.createCell(37);
			XSSFCell lpmu = empDataRow.createCell(38);
			XSSFCell lnLo = empDataRow.createCell(39);
			XSSFCell lcap = empDataRow.createCell(40);
			XSSFCell lcon = empDataRow.createCell(41);
			XSSFCell lebr = empDataRow.createCell(42);
			XSSFCell lccw = empDataRow.createCell(43);
			XSSFCell payTypeAs = empDataRow.createCell(44);
			XSSFCell receiptDate = empDataRow.createCell(45);
			XSSFCell tillDate = empDataRow.createCell(46);
            XSSFCell aging = empDataRow.createCell(47);
			XSSFCell uploadStatus = empDataRow.createCell(48);
			
			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			exceptionName.setCellValue(transactionList.get(row - 1).getExceptionName());
			exceptionPoint.setCellValue(transactionList.get(row - 1).getExceptionPoint());
			exceptionError.setCellValue(transactionList.get(row - 1).getExceptionError());
			exceptionStatus.setCellValue(transactionList.get(row - 1).getExceptionStatus());
			createdOn.setCellValue(transactionList.get(row - 1).getCreatedOn());
			amt.setCellValue(transactionList.get(row - 1).getAmt());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
		     pymtType.setCellValue(transactionList.get(row - 1).getPymtType());
			contract.setCellValue(transactionList.get(row - 1).getContract());
			contStatus.setCellValue(transactionList.get(row - 1).getContStatus());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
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
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			remark.setCellValue(transactionList.get(row - 1).getRemark());
			action.setCellValue(transactionList.get(row - 1).getAction());
			reason.setCellValue(transactionList.get(row - 1).getReason());
			reversalRemark.setCellValue(transactionList.get(row - 1).getReversalRemark());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			ownership.setCellValue(transactionList.get(row - 1).getOwnership());
			instrcution.setCellValue(transactionList.get(row - 1).getInstrcution());
			cordysVendor.setCellValue(transactionList.get(row - 1).getCordysVendor());
			mailSub.setCellValue(transactionList.get(row - 1).getMailSub());
            lpeo.setCellValue(transactionList.get(row - 1).getLpeo());
			lpps.setCellValue(transactionList.get(row - 1).getLpps());
			lps.setCellValue(transactionList.get(row - 1).getLps());
			lpmu.setCellValue(transactionList.get(row - 1).getLpmu());
			lnLo.setCellValue(transactionList.get(row - 1).getLnLo());
			lcap.setCellValue(transactionList.get(row - 1).getLcap());
			lcon.setCellValue(transactionList.get(row - 1).getLcon());
			lebr.setCellValue(transactionList.get(row - 1).getLebr());
			lccw.setCellValue(transactionList.get(row - 1).getLccw());
			payTypeAs.setCellValue(transactionList.get(row - 1).getPayTypeAs());
			receiptDate.setCellValue(transactionList.get(row - 1).getReceiptDate());
			tillDate.setCellValue(transactionList.get(row - 1).getTillDate());
			aging.setCellValue(transactionList.get(row - 1).getAging());
			uploadStatus.setCellValue(transactionList.get(row - 1).getUploadStatus());
			
			prnNo.setCellStyle(style1);
			exceptionName.setCellStyle(style1);
			exceptionPoint.setCellStyle(style1);
			exceptionError.setCellStyle(style1);
			exceptionStatus.setCellStyle(style1);
		     createdOn.setCellStyle(style1);
			amt.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			pymtType.setCellStyle(style1);
			contract.setCellStyle(style1);
			contStatus.setCellStyle(style1);
		     payType.setCellStyle(style1);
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
			customerName.setCellStyle(style1);
			remark.setCellStyle(style1);
			action.setCellStyle(style1);
			reason.setCellStyle(style1);
			reversalRemark.setCellStyle(style1);
			descr.setCellStyle(style1);
			vendor.setCellStyle(style1);
			ownership.setCellStyle(style1);
			instrcution.setCellStyle(style1);
		    cordysVendor.setCellStyle(style1);
			custindRemark.setCellStyle(style1);
			status.setCellStyle(style1);
			customerName.setCellStyle(style1);
			remark.setCellStyle(style1);
			action.setCellStyle(style1);
			reason.setCellStyle(style1);
			reversalRemark.setCellStyle(style1);
			descr.setCellStyle(style1);
			vendor.setCellStyle(style1);
			ownership.setCellStyle(style1);
		    instrcution.setCellStyle(style1);
		    cordysVendor.setCellStyle(style1);
			mailSub.setCellStyle(style1);
			lpeo.setCellStyle(style1);
			lpps.setCellStyle(style1);
			lps.setCellStyle(style1);
			lpmu.setCellStyle(style1);
		    lnLo.setCellStyle(style1);
			lcap.setCellStyle(style1);
		    lcon.setCellStyle(style1);
		    lebr.setCellStyle(style1);
			lccw.setCellStyle(style1);
			payTypeAs.setCellStyle(style1);
			receiptDate.setCellStyle(style1);
			tillDate.setCellStyle(style1);
			aging.setCellStyle(style1);
			uploadStatus.setCellStyle(style1);
			           
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/EXCEPTION FINAL REPORT ELE & CPD Cordys" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/EXCEPTION FINAL REPORT ELE & CPD Cordys"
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
