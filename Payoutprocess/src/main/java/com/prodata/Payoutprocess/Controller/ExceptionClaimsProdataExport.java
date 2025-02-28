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

import com.prodata.Payoutprocess.model.ExceptionClaimsProdataModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class ExceptionClaimsProdataExport implements ExcepExport {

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

		headerCell2.setCellValue("POLICY_NO");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CLIENT_NO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("EXCEPTION_NAME");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("EXCEPTION_STATUS");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("EXCEPTION_ERROR");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("VENDOR_ID");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("PAYAMT");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CLNTNUM");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("REQNTYPE");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("PYMTSURC");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("PAY_TYPE");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("MAX_REC_DATE");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("COWNNUM");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("AGNTNUM");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("BANKACCKEY");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("BANKDESC");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("IFSC");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("SALUTL");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("LGIVNAME");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("LSURNAME");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("BNYCLT");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("CNTTYPE");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("CTYPEDES");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("CUST_INDICATOR");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("DESCR");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("ACCNT_BAL_LP_EO");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("ACCNT_BAL_LP_PS");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("ACCNT_BAL_LP_S");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("ACCNT_BAL_LP_MU");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("ACCNT_BAL_LN_LO");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("ACCNT_BAL_LC_AP");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("ACCNT_BAL_LC_ON");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("ACCNT_BAL_LE_BR");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("ACCNT_BAL_LC_CW");
		headerCell35.setCellStyle(style);

		List<ExceptionClaimsProdataModel> transactionList = exceptionRepo.ExceptionClaimsProdatafile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell prnNo = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell clientNo = empDataRow.createCell(2);
			XSSFCell exceptionName = empDataRow.createCell(3);
			XSSFCell exceptionStatus = empDataRow.createCell(4);
			XSSFCell exceptionError = empDataRow.createCell(5);
			XSSFCell vendorId = empDataRow.createCell(6);
			XSSFCell payamt = empDataRow.createCell(7);
			XSSFCell clntnum = empDataRow.createCell(8);
			XSSFCell reqntype = empDataRow.createCell(9);
			XSSFCell pymtsurc = empDataRow.createCell(10);
			XSSFCell payType = empDataRow.createCell(11);
			XSSFCell maxRecDate = empDataRow.createCell(12);
			XSSFCell cownnum = empDataRow.createCell(13);
			XSSFCell agntnum = empDataRow.createCell(14);
			XSSFCell bankAccKey = empDataRow.createCell(15);
			XSSFCell bankDesc = empDataRow.createCell(16);
			XSSFCell ifsc = empDataRow.createCell(17);
			XSSFCell salutl = empDataRow.createCell(18);
			XSSFCell lgivName = empDataRow.createCell(19);
			XSSFCell lsurName = empDataRow.createCell(20);
			XSSFCell bnyclt = empDataRow.createCell(21);
			XSSFCell cntType = empDataRow.createCell(22);
			XSSFCell ctypedes = empDataRow.createCell(23);
			XSSFCell custIndicator = empDataRow.createCell(24);
			XSSFCell descr = empDataRow.createCell(25);
			XSSFCell accntBalLpEo = empDataRow.createCell(26);
			XSSFCell accntBalLpPs = empDataRow.createCell(27);
			XSSFCell accntballps = empDataRow.createCell(28);
			XSSFCell accntballpmu = empDataRow.createCell(29);
			XSSFCell accntballnlo = empDataRow.createCell(30);
			XSSFCell accntballcap = empDataRow.createCell(31);
			XSSFCell accntballcon = empDataRow.createCell(32);
			XSSFCell accntballebr = empDataRow.createCell(33);
			XSSFCell accntballccw = empDataRow.createCell(34);
		
			
			prnNo.setCellValue(transactionList.get(row - 1).getPrnNo());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			clientNo.setCellValue(transactionList.get(row - 1).getClientNo());
			exceptionName.setCellValue(transactionList.get(row - 1).getExceptionName());
			exceptionStatus.setCellValue(transactionList.get(row - 1).getExceptionStatus());
			exceptionError.setCellValue(transactionList.get(row - 1).getExceptionError());
			vendorId.setCellValue(transactionList.get(row - 1).getVendorId());
			payamt.setCellValue(transactionList.get(row - 1).getPayamt());
			clntnum.setCellValue(transactionList.get(row - 1).getClientNo());
			reqntype.setCellValue(transactionList.get(row - 1).getReqntype());
			pymtsurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
			payType.setCellValue(transactionList.get(row - 1).getPayType());
			maxRecDate.setCellValue(transactionList.get(row - 1).getMaxRecDate());
			cownnum.setCellValue(transactionList.get(row - 1).getCownnum());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntnum());
			bankAccKey.setCellValue(transactionList.get(row - 1).getBankAccKey());
			bankDesc.setCellValue(transactionList.get(row - 1).getBankDesc());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			salutl.setCellValue(transactionList.get(row - 1).getSalutl());
			lgivName.setCellValue(transactionList.get(row - 1).getLgivName());
			lsurName.setCellValue(transactionList.get(row - 1).getLsurName());
			bnyclt.setCellValue(transactionList.get(row - 1).getBnyclt());
			cntType.setCellValue(transactionList.get(row - 1).getCntType());
			ctypedes.setCellValue(transactionList.get(row - 1).getCtypedes());
			custIndicator.setCellValue(transactionList.get(row - 1).getCustIndicator());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			accntBalLpEo.setCellValue(transactionList.get(row - 1).getAccntBalLpEo());
			accntBalLpPs.setCellValue(transactionList.get(row - 1).getAccntBalLpPs());
			accntballps.setCellValue(transactionList.get(row - 1).getAccntballps());
			accntballpmu.setCellValue(transactionList.get(row - 1).getAccntballpmu());
			accntballnlo.setCellValue(transactionList.get(row - 1).getAccntballnlo());
			accntballcap.setCellValue(transactionList.get(row - 1).getAccntballcap());
			accntballcon.setCellValue(transactionList.get(row - 1).getAccntballcon());
			accntballebr.setCellValue(transactionList.get(row - 1).getAccntballebr());
			accntballccw.setCellValue(transactionList.get(row - 1).getAccntballccw());
			
			prnNo.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			clientNo.setCellStyle(style1);
			exceptionName.setCellStyle(style1);
			exceptionStatus.setCellStyle(style1);
			exceptionError.setCellStyle(style1);
			vendorId.setCellStyle(style1);
			payamt.setCellStyle(style1);
			clntnum.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			pymtsurc.setCellStyle(style1);
			payType.setCellStyle(style1);
			maxRecDate.setCellStyle(style1);
			cownnum.setCellStyle(style1);
			agntnum.setCellStyle(style1);
			bankAccKey.setCellStyle(style1);
			bankDesc.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			salutl.setCellStyle(style1);
			lgivName.setCellStyle(style1);
			lsurName.setCellStyle(style1);
			bnyclt.setCellStyle(style1);
			cntType.setCellStyle(style1);
			ctypedes.setCellStyle(style1);
			custIndicator.setCellStyle(style1);
			descr.setCellStyle(style1);
			 accntBalLpEo.setCellStyle(style1);
			accntBalLpPs.setCellStyle(style1);
			accntballps.setCellStyle(style1);
			accntballpmu.setCellStyle(style1);
			accntballnlo.setCellStyle(style1);
			accntballcap.setCellStyle(style1);
			accntballcon.setCellStyle(style1);
			accntballebr.setCellStyle(style1);
			accntballccw.setCellStyle(style1);
		
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/Exception Cordys Report" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/Exception Cordys Report" + today + ".xlsx";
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
