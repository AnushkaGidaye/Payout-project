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
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaCHQMasterExportCont implements ExportProcessor  {

	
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

		headerCell1.setCellValue("Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Customer Name");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Contract No");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Gross Amount");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Net Amount");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Clien ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Reqn type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Payment Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("REQNBCDE");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Pay Date");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Auth Date");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Dispatch Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Product Code");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Product Name");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("AWB Number");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("DESCR");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("APLNNO");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("AGNNUM");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("SACODE");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("LANNO");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("MBRNO");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("DPNNO");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Policy number");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Final Remark");
		headerCell26.setCellStyle(style);


		List<GAModel> transactionList = groupAsiaRepo.groupAsiaChqTot(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
            XSSFCell date = empDataRow.createCell(0);
            XSSFCell customerName = empDataRow.createCell(1);
            XSSFCell prn = empDataRow.createCell(2);
            XSSFCell contractNo = empDataRow.createCell(3);
            XSSFCell grossAmount = empDataRow.createCell(4);
            XSSFCell netAmount = empDataRow.createCell(5);
            XSSFCell tdsAmt = empDataRow.createCell(6);
            XSSFCell clientId = empDataRow.createCell(7);
            XSSFCell reqnType = empDataRow.createCell(8);
            XSSFCell paymentReason = empDataRow.createCell(9);
            XSSFCell reqnbcde = empDataRow.createCell(10);
            XSSFCell payDate = empDataRow.createCell(11);
            XSSFCell authDate = empDataRow.createCell(12);
            XSSFCell dispatchdate = empDataRow.createCell(13);
            XSSFCell productCode = empDataRow.createCell(14);
            XSSFCell productName = empDataRow.createCell(15);
            XSSFCell aWBNo = empDataRow.createCell(16);
            XSSFCell descr = empDataRow.createCell(17);
            XSSFCell aplnno = empDataRow.createCell(18);
            XSSFCell agnnum = empDataRow.createCell(19);
            XSSFCell sacode = empDataRow.createCell(20);
            XSSFCell lanno = empDataRow.createCell(21);
            XSSFCell mbrno = empDataRow.createCell(22);
            XSSFCell dpnno = empDataRow.createCell(23);
            XSSFCell policyNumber = empDataRow.createCell(24);
            XSSFCell finalRemark = empDataRow.createCell(25);

            
            date.setCellValue(transactionList.get(row - 1).getDate());
            customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
            prn.setCellValue(transactionList.get(row - 1).getPrn());
            contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
            grossAmount.setCellValue(transactionList.get(row - 1).getGrossAmount());
            netAmount.setCellValue(transactionList.get(row - 1).getNetAmount());
            tdsAmt.setCellValue(transactionList.get(row - 1).getTdsAmt());
            clientId.setCellValue(transactionList.get(row - 1).getClientId());
            reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
            paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
            reqnbcde.setCellValue(transactionList.get(row - 1).getReqnbcde());
            payDate.setCellValue(transactionList.get(row - 1).getPayDate());
            authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
            dispatchdate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
            productCode.setCellValue(transactionList.get(row - 1).getProductCode());
            productName.setCellValue(transactionList.get(row - 1).getProductName());
            aWBNo.setCellValue(transactionList.get(row - 1).getUtrNumber());
            descr.setCellValue(transactionList.get(row - 1).getDescr());
            aplnno.setCellValue(transactionList.get(row - 1).getAplnno());
            agnnum.setCellValue(transactionList.get(row - 1).getAgnnum());
            sacode.setCellValue(transactionList.get(row - 1).getSacode());
            lanno.setCellValue(transactionList.get(row - 1).getLanno());
            mbrno.setCellValue(transactionList.get(row - 1).getMbrno());
            dpnno.setCellValue(transactionList.get(row - 1).getDpnno());
            policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNumber());
            finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
            
            
            date.setCellStyle(style1);
            customerName.setCellStyle(style1);
            prn.setCellStyle(style1);
            contractNo.setCellStyle(style1);
            grossAmount.setCellStyle(style1);
            netAmount.setCellStyle(style1);
            tdsAmt.setCellStyle(style1);
            clientId.setCellStyle(style1);
            reqnType.setCellStyle(style1);
            paymentReason.setCellStyle(style1);
            reqnbcde.setCellStyle(style1);
            payDate.setCellStyle(style1);
            authDate.setCellStyle(style1);
            dispatchdate.setCellStyle(style1);
            productCode.setCellStyle(style1);
            productName.setCellStyle(style1);
            aWBNo.setCellStyle(style1);
            descr.setCellStyle(style1);
            aplnno.setCellStyle(style1);
            agnnum.setCellStyle(style1);
            sacode.setCellStyle(style1);
            lanno.setCellStyle(style1);
            mbrno.setCellStyle(style1);
            dpnno.setCellStyle(style1);
            policyNumber.setCellStyle(style1);
            finalRemark.setCellStyle(style1);
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/Cheque TOT Group Asia Month" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/Cheque TOT Group Asia Month"
					+ today + ".xlsx";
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
