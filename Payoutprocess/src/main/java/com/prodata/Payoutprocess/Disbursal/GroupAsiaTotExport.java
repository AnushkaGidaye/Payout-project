package com.prodata.Payoutprocess.Disbursal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Workbook;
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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.GAPivotModel;
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.model.PbPivotModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;
import com.prodata.Payoutprocess.repo.impl.GroupAsiaRepoImpl;

@Service
public class GroupAsiaTotExport implements ExportProcessor {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	GroupAsiaRepo groupAsiaRepo;
	
	@Autowired
	GroupAsiaRepoImpl asiaRepoImpl;
	
	DecimalFormat formatter=new DecimalFormat("#,###");

	int prorow=0;
	
//	private void gaSummary(XSSFWorkbook workbook,XSSFSheet sheet1 ) {
//		
//		int prorow=0;
//		
//		List<GroupAsiaModel> gaList= asiaRepoImpl.PivotStatus();
//		
//		XSSFRow rowHeader01 = sheet1.createRow(++prorow);
//		XSSFCell headerCell01 = rowHeader01.createCell(0);
//		XSSFCell headerCell02 = rowHeader01.createCell(1);
//		XSSFCell headerCell03 = rowHeader01.createCell(2);
//		XSSFCell headerCell04 = rowHeader01.createCell(3);
//		
//		XSSFFont font30 = workbook.createFont();
//		font30.setFontName("Mulish SemiBold");
//		font30.setFontHeightInPoints((short) 11);
//		font30.setBold(false);
//
//		XSSFFont font31 = workbook.createFont();
//		font31.setFontName("Mulish SemiBold");
//		font31.setColor(IndexedColors.WHITE.getIndex());
//		font31.setBold(true);
//		font31.setFontHeightInPoints((short) 11);
//
//		DataFormat fmt6 = workbook.createDataFormat();
//		CellStyle cellStyle31 = workbook.createCellStyle();
//		cellStyle31.setDataFormat(fmt6.getFormat("@"));
//
//		XSSFCellStyle style30 = workbook.createCellStyle();
//		style30.setFont(font31);
//		style30.setDataFormat(fmt6.getFormat("@"));
//		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style30.setBorderTop(BorderStyle.THIN);
//		style30.setBorderBottom(BorderStyle.THIN);
//		style30.setBorderRight(BorderStyle.THIN);
//		style30.setBorderLeft(BorderStyle.THIN);
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("A2:G2"));
//
//		XSSFCellStyle style31 = workbook.createCellStyle();
//		style31.setFont(font30);
//		style31.setDataFormat(fmt6.getFormat("@"));
//		style31.setBorderTop(BorderStyle.THIN);
//		style31.setBorderBottom(BorderStyle.THIN);
//		style31.setBorderRight(BorderStyle.THIN);
//		style31.setBorderLeft(BorderStyle.THIN);
////		sheet1.addMergedRegion(CellRangeAddress.valueOf("A4:A6"));
//		
//		
//		
//		XSSFCellStyle styleRighAlign = workbook.createCellStyle();
//		styleRighAlign.setFont(font30);
//		styleRighAlign.setAlignment(HorizontalAlignment.RIGHT);
//		styleRighAlign.setDataFormat(fmt6.getFormat("@"));
//		styleRighAlign.setBorderTop(BorderStyle.THIN);
//		styleRighAlign.setBorderBottom(BorderStyle.THIN);
//		styleRighAlign.setBorderRight(BorderStyle.THIN);
//		styleRighAlign.setBorderLeft(BorderStyle.THIN);
//		
//		XSSFCellStyle styleRighAligngt = workbook.createCellStyle();
//		styleRighAligngt.setFont(font31);
//		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
//		styleRighAligngt.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
//		styleRighAligngt.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		styleRighAligngt.setAlignment(HorizontalAlignment.RIGHT);
//		styleRighAligngt.setDataFormat(fmt6.getFormat("@"));
//		styleRighAligngt.setBorderTop(BorderStyle.THIN);
//		styleRighAligngt.setBorderBottom(BorderStyle.THIN);
//		styleRighAligngt.setBorderRight(BorderStyle.THIN);
//		styleRighAligngt.setBorderLeft(BorderStyle.THIN);
//
//		
//		
//
//		headerCell01.setCellValue("Final Remark");
//		headerCell01.setCellStyle(style30);
//
//		headerCell02.setCellValue("Disbursal Date");
//		headerCell02.setCellStyle(style30);
//
//		headerCell03.setCellValue("Count of PRN");
//		headerCell03.setCellStyle(style30);
//
//		headerCell04.setCellValue("Sum of Net Amount");
//		headerCell04.setCellStyle(style30);
//	
//				
//		int gaCount = 0, gaNetAmount = 0;
//		String finalRem = "";
//		String disbursalDate = "";
//
//		List<GAPivotModel> gaSumList = new ArrayList<>();
//
//		for (int index = 0; index < gaList.size(); index++) {
//		    if (!finalRem.equalsIgnoreCase(gaList.get(index).getFinalRemark())) {
//		        if (!finalRem.isEmpty()) {
//		            GAPivotModel gaModelph = new GAPivotModel(
//		                finalRem,
//		                String.valueOf(gaCount),
//		                String.format("%.2f", (double)gaNetAmount)
//		           );
//		            gaSumList.add(gaModelph);
//		        }
//
//		        finalRem = gaList.get(index).getFinalRemark();
//		        disbursalDate = gaList.get(index).getDisbursalDate(); // Update disbursalDate if applicable
//		        gaCount = 0;
//		        gaNetAmount = 0;
//		    }
//
//
//		    gaCount += gaList.get(index).getCount();
//            gaNetAmount += gaList.get(index).getGrossAmountSummary(); // Example: Adjust based on actual method
//		}
//
//		// Add the last record if not added
//		if (!finalRem.isEmpty()) {
//		    GAPivotModel gaModelph = new GAPivotModel(
//		        finalRem,
//		        String.valueOf(gaCount),
//                String.format("%.2f", (double)gaNetAmount)
//		    );
//		    gaSumList.add(gaModelph);
//		}
//
//		
//		for (GAPivotModel model : gaSumList) {
//		    XSSFRow rowHeadernri = sheet1.createRow(++prorow);
//		    XSSFCell headerCellnris = rowHeadernri.createCell(0);
//		    XSSFCell headerCellnris0 = rowHeadernri.createCell(1);
//		    XSSFCell headerCellnris1 = rowHeadernri.createCell(2);
//		    XSSFCell headerCellnris2 = rowHeadernri.createCell(3);
//
//		    headerCellnris.setCellValue(model.getFinalRem());
//		    headerCellnris.setCellStyle(style31);
//
//		    
//		    
//		    String customDisbursalDate = disbursalDate;
//		    switch (model.getFinalRem()) {
//		        case "Cordys REVERSAL":
//		            customDisbursalDate = "PRN Reversed";
//		            break;
//		        case "DISBURSAL_ELIGIBLE":
//		            customDisbursalDate = "Pending";
//		            break;
//		        case "Hold For Cordys":
//		            customDisbursalDate = " ";
//		            break;
//		        default:
//		            // Keep the original disbursal date
//		            break;
//		    }
//		    
//		    headerCellnris0.setCellValue(customDisbursalDate);
//		    headerCellnris0.setCellStyle(style31);
//
//		    headerCellnris1.setCellValue(
//		        Integer.parseInt(model.getCount()) == 0 ? "" : formatter.format(Integer.parseInt(model.getCount()))
//		    );
//		    headerCellnris1.setCellStyle(styleRighAlign);
//
//		    headerCellnris2.setCellValue(
//		            Double.parseDouble(model.getNetAmt()) == 0.0 ? "" :formatter.format(Double.parseDouble(model.getNetAmt()))
//		    );
//		    headerCellnris2.setCellStyle(styleRighAlign);
//		}
//			
//		++prorow;		
//		
//		int countPrn=jdbcTemplate.queryForObject("select COUNT(*) from tbl_GrpAsiaMasterFile ", Integer.class);
//		
//		int sumNet=jdbcTemplate.queryForObject("select  SUM(CAST(GROSS AS FLOAT)) AS total_gross  from tbl_GrpAsiaMasterFile", Integer.class);
//			
//		XSSFRow TotalBRow = sheet1.createRow(prorow);
//		XSSFCell totalBCell = TotalBRow.createCell(0);
//		XSSFCell totalBCell2 = TotalBRow.createCell(1);
//        XSSFCell totalBCell3 = TotalBRow.createCell(2);
//		XSSFCell totalBCell4 = TotalBRow.createCell(3);
//
//	
//		totalBCell.setCellValue("Grand Total");
//		totalBCell.setCellStyle(style30);
//
//
//		totalBCell2.setCellValue("");
//		totalBCell2.setCellStyle(styleRighAligngt);
//
//		totalBCell3.setCellValue(countPrn);
//		totalBCell3.setCellStyle(styleRighAligngt);
//		
//		totalBCell4.setCellValue(sumNet);
//		totalBCell4.setCellStyle(styleRighAligngt);
//
//	}
//	

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet1=workbook.createSheet("Summary");
		
//        gaSummary(workbook,sheet1);
		
		

		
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

		headerCell11.setCellValue("REQNBCDE");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Pay Date");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Auth Date");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Disbursal Date");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Status/Decision");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Remarks");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("BANK REJECTION");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Product Code");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Product Name");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("UTRN NUMBER");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("DESCR");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("APLNNO");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("AGNTNUM");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("SACODE");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("LANNO");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("MBRNO");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("DPNNO");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Policy number");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Final Remark");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("SPOOL NAME");
		headerCell30.setCellStyle(style);
		



	
		List<GroupAsiaModel> transactionList = groupAsiaRepo.tOTGroupAsiaMonthFile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			
			XSSFCell date = empDataRow.createCell(0);
			XSSFCell customerName = empDataRow.createCell(1);
			XSSFCell prn = empDataRow.createCell(2);
			XSSFCell contractNo = empDataRow.createCell(3);
			XSSFCell grossAmount = empDataRow.createCell(4);
			XSSFCell netAmt = empDataRow.createCell(5);
			XSSFCell tdsAmt = empDataRow.createCell(6);
			XSSFCell clientId = empDataRow.createCell(7);
			XSSFCell reqnType = empDataRow.createCell(8);
			XSSFCell paymentReason = empDataRow.createCell(9);
			XSSFCell reqnbcde = empDataRow.createCell(10);
			XSSFCell payDate = empDataRow.createCell(11);
			XSSFCell authDate = empDataRow.createCell(12);
			XSSFCell disbursalDate = empDataRow.createCell(13);
			XSSFCell statusDecision = empDataRow.createCell(14);
			XSSFCell remarks = empDataRow.createCell(15);
			XSSFCell bankRejection = empDataRow.createCell(16);
			XSSFCell productCode = empDataRow.createCell(17);
			XSSFCell productName = empDataRow.createCell(18);
			XSSFCell utrnNumber = empDataRow.createCell(19);
			XSSFCell descr = empDataRow.createCell(20);
			XSSFCell aplnno = empDataRow.createCell(21);
			XSSFCell agntnum = empDataRow.createCell(22);
			XSSFCell sacode = empDataRow.createCell(23);
			XSSFCell lanno = empDataRow.createCell(24);
			XSSFCell mbrno = empDataRow.createCell(25);
			XSSFCell dpntno = empDataRow.createCell(26);
			XSSFCell policyNumber = empDataRow.createCell(27);
            XSSFCell finalRemark = empDataRow.createCell(28);
			XSSFCell spoolName = empDataRow.createCell(29);


			
			date.setCellValue(transactionList.get(row - 1).getDate());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
			grossAmount.setCellValue(transactionList.get(row - 1).getGrossAmount());
			netAmt.setCellValue(transactionList.get(row - 1).getNetAmt());
			tdsAmt.setCellValue(transactionList.get(row - 1).getTdsAmt());
			clientId.setCellValue(transactionList.get(row - 1).getClientId());
			reqnType.setCellValue(transactionList.get(row - 1).getReqnType());
			paymentReason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			reqnbcde.setCellValue(transactionList.get(row - 1).getReqnbcde());
			payDate.setCellValue(transactionList.get(row - 1).getPayDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			statusDecision.setCellValue(transactionList.get(row - 1).getStatusDecision());
			remarks.setCellValue(transactionList.get(row - 1).getRemarks());
            bankRejection.setCellValue(transactionList.get(row - 1).getBankRejection());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			productName.setCellValue(transactionList.get(row - 1).getProductName());
			utrnNumber.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			aplnno.setCellValue(transactionList.get(row - 1).getAplnno());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntnum());
			sacode.setCellValue(transactionList.get(row - 1).getStatcode());
			lanno.setCellValue(transactionList.get(row - 1).getLanno());
			mbrno.setCellValue(transactionList.get(row - 1).getMbrno());
			dpntno.setCellValue(transactionList.get(row - 1).getDpntno());
			policyNumber.setCellValue(transactionList.get(row - 1).getPolicyNumber());
            finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			spoolName.setCellValue(transactionList.get(row - 1).getSpoolName());

			
			date.setCellStyle(style1);
			customerName.setCellStyle(style1);
			prn.setCellStyle(style1);
			contractNo.setCellStyle(style1);
			grossAmount.setCellStyle(style1);
			netAmt.setCellStyle(style1);
			tdsAmt.setCellStyle(style1);
			clientId.setCellStyle(style1);
			reqnType.setCellStyle(style1);
			paymentReason.setCellStyle(style1);
			reqnbcde.setCellStyle(style1);
			payDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			statusDecision.setCellStyle(style1);
			remarks.setCellStyle(style1);
            bankRejection.setCellStyle(style1);
			productCode.setCellStyle(style1);
			productName.setCellStyle(style1);
			utrnNumber.setCellStyle(style1);
			descr.setCellStyle(style1);
			aplnno.setCellStyle(style1);
			agntnum.setCellStyle(style1);
			sacode.setCellStyle(style1);
			lanno.setCellStyle(style1);
			mbrno.setCellStyle(style1);
			dpntno.setCellStyle(style1);
			policyNumber.setCellStyle(style1);
            finalRemark.setCellStyle(style1);
			spoolName.setCellStyle(style1);

		
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/GROUP ASIA Disbursal automation/TOT Group Asia Month" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/GROUP ASIA Disbursal automation/TOT Group Asia Month" + today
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
