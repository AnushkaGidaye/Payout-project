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

import com.prodata.Payoutprocess.model.TotElectronicMonthModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.ExportProcess;


@Service
public class TotElectronicMonthExport implements ExportProcess {

	@Autowired
	DisbursalRepo disbursalRepo;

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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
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

		headerCell6.setCellValue("Net Amt");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("TDS AMT");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client ID");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Reqn Type");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Payment Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Nature Of Refund");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Pay Date");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Auth Date");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Disbursal Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Decision Status");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Remarks");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("BANK REJECTION");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Product Code");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Product Name");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("UTRN No  Sequence number");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Final Remark");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("DESCR");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("SPOOL NAME");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("MBNKREF");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("AGNTNUM");
		headerCell25.setCellStyle(style);

		List<TotElectronicMonthModel> transactionList = disbursalRepo.totElectronicMonthfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell customername = empDataRow.createCell(1);
			XSSFCell prn = empDataRow.createCell(2);
			XSSFCell contractno = empDataRow.createCell(3);
			XSSFCell grossamount = empDataRow.createCell(4);
			XSSFCell netamt = empDataRow.createCell(5);
			XSSFCell tdsamt = empDataRow.createCell(6);
			XSSFCell clientid = empDataRow.createCell(7);
			XSSFCell reqntype = empDataRow.createCell(8);
			XSSFCell paymentreason = empDataRow.createCell(9);
			XSSFCell natureofrefund = empDataRow.createCell(10);
			XSSFCell paydate = empDataRow.createCell(11);
			XSSFCell authdate = empDataRow.createCell(12);
			XSSFCell disbursaldate = empDataRow.createCell(13);
			XSSFCell decisionstatus = empDataRow.createCell(14);
			XSSFCell remarks = empDataRow.createCell(15);
			XSSFCell bankrejection = empDataRow.createCell(16);
			XSSFCell productcode = empDataRow.createCell(17);
			XSSFCell productname = empDataRow.createCell(18);
			XSSFCell utrnnosequencenumber = empDataRow.createCell(19);
			XSSFCell finalremark = empDataRow.createCell(20);
			XSSFCell descr = empDataRow.createCell(21);
			XSSFCell spoolname = empDataRow.createCell(22);
			XSSFCell mbnkref = empDataRow.createCell(23);
			XSSFCell agntnum = empDataRow.createCell(24);

			date.setCellValue(transactionList.get(row - 1).getDate());
			customername.setCellValue(transactionList.get(row - 1).getCustomerName());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			contractno.setCellValue(transactionList.get(row - 1).getContractNo());
			grossamount.setCellValue(transactionList.get(row - 1).getGrossAmount());
			netamt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsamt.setCellValue(transactionList.get(row - 1).getTdsAmt());
			clientid.setCellValue(transactionList.get(row - 1).getClientId());
			reqntype.setCellValue(transactionList.get(row - 1).getReqnType());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			natureofrefund.setCellValue(transactionList.get(row - 1).getNatureOfRefund());
			paydate.setCellValue(transactionList.get(row - 1).getPayDate());
			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
			disbursaldate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			decisionstatus.setCellValue(transactionList.get(row - 1).getDecisionstatus());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
			bankrejection.setCellValue(transactionList.get(row - 1).getBankRejection());
			productcode.setCellValue(transactionList.get(row - 1).getProductCode());
			productname.setCellValue(transactionList.get(row - 1).getProductName());
			utrnnosequencenumber.setCellValue(transactionList.get(row - 1).getUtrnNoSequenceNumber());
			finalremark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			spoolname.setCellValue(transactionList.get(row - 1).getSpoolName());
			mbnkref.setCellValue(transactionList.get(row - 1).getMbnkref());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntnum());

			date.setCellStyle(style1);
			customername.setCellStyle(style1);
			prn.setCellStyle(style1);
			contractno.setCellStyle(style1);
			grossamount.setCellStyle(style1);
			netamt.setCellStyle(style1);
			tdsamt.setCellStyle(style1);
			clientid.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			natureofrefund.setCellStyle(style1);
			paydate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			disbursaldate.setCellStyle(style1);
			decisionstatus.setCellStyle(style1);
			remarks.setCellStyle(style1);
			bankrejection.setCellStyle(style1);
			productcode.setCellStyle(style1);
			productname.setCellStyle(style1);
			utrnnosequencenumber.setCellStyle(style1);
			finalremark.setCellStyle(style1);
			descr.setCellStyle(style1);
			spoolname.setCellStyle(style1);
			mbnkref.setCellStyle(style1);
			agntnum.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/TOTElectronicMonth_" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/TOTElectronicMonth_"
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
