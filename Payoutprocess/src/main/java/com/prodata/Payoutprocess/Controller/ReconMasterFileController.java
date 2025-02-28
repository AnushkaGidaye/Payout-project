package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ReconModel;
import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ReconRepo;

@Service
public class ReconMasterFileController  implements ExportProcessor{
	
	
	@Autowired
	ReconRepo reconRepo;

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
		font.setFontName("Mulish SemiBold");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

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

		headerCell1.setCellValue("Source");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Contract No");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Due Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Type");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Product code");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Statcode");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("PRN");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Auh Date");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CLNTNUM");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("PAYAMT");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Mode");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("App no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Customer Name");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Product code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Type");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("A/c no");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("IFSC");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Disbursal Date");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Remark");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Final remarks");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Ageing");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("TAT");
		headerCell22.setCellStyle(style);
		
		headerCell23.setCellValue("Delay Reason");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("UTRN/Airway bill No");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Hold reason");
		headerCell25.setCellStyle(style);

		List<ReconModel> transactionList = reconRepo.reconbaseExportfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			
			XSSFCell source = empDataRow.createCell(0);
			XSSFCell contractNo = empDataRow.createCell(1);
			XSSFCell dueDate = empDataRow.createCell(2);
			XSSFCell type = empDataRow.createCell(3);
			XSSFCell productCode = empDataRow.createCell(4);
			XSSFCell statcode = empDataRow.createCell(5);
			XSSFCell prn = empDataRow.createCell(6);
			XSSFCell authDate = empDataRow.createCell(7);
			XSSFCell clntNum = empDataRow.createCell(8);
			XSSFCell payAmt = empDataRow.createCell(9);
			XSSFCell mode = empDataRow.createCell(10);
			XSSFCell appNo = empDataRow.createCell(11);
			XSSFCell customerName = empDataRow.createCell(12);
			XSSFCell productCode2= empDataRow.createCell(13);
			XSSFCell type2 = empDataRow.createCell(14);
		    XSSFCell accNo = empDataRow.createCell(15);
			XSSFCell ifsc = empDataRow.createCell(16);
			XSSFCell disbursalDate = empDataRow.createCell(17);
			XSSFCell remark = empDataRow.createCell(18);
			XSSFCell finalRemarks = empDataRow.createCell(19);
			XSSFCell ageing = empDataRow.createCell(20);
			XSSFCell tat = empDataRow.createCell(21);
			XSSFCell delayReason = empDataRow.createCell(22);
			XSSFCell utrnAirwayBillNo = empDataRow.createCell(23);
            XSSFCell holdReason = empDataRow.createCell(24);
			

            source.setCellValue(transactionList.get(row - 1).getSource());
            contractNo.setCellValue(transactionList.get(row - 1).getContractNo());
            dueDate.setCellValue(transactionList.get(row - 1).getDueDate());
            type.setCellValue(transactionList.get(row - 1).getType());
            productCode.setCellValue(transactionList.get(row - 1).getProductCode());
            statcode.setCellValue(transactionList.get(row - 1).getStatcode());
            prn.setCellValue(transactionList.get(row - 1).getPrn());
            authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
            clntNum.setCellValue(transactionList.get(row - 1).getClntNum());
            payAmt.setCellValue(transactionList.get(row - 1).getPayAmt());
            mode.setCellValue(transactionList.get(row - 1).getMode());
            appNo.setCellValue(transactionList.get(row - 1).getAppNo());
            customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
            productCode2.setCellValue(transactionList.get(row - 1).getProductCode());
            type2.setCellValue(transactionList.get(row - 1).getType());
            accNo.setCellValue(transactionList.get(row - 1).getAccNo());
            ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
            disbursalDate.setCellValue(transactionList.get(row - 1).getDisbursalDate());
            remark.setCellValue(transactionList.get(row - 1).getRemark());
            finalRemarks.setCellValue(transactionList.get(row - 1).getFinalRemarks());
            ageing.setCellValue(transactionList.get(row - 1).getAgeing());
            tat.setCellValue(transactionList.get(row - 1).getTat());
            delayReason.setCellValue(transactionList.get(row - 1).getDelayReason());
            utrnAirwayBillNo.setCellValue(transactionList.get(row - 1).getUtrnAirwayBillNo());
            holdReason.setCellValue(transactionList.get(row - 1).getHoldReason());

            source.setCellStyle(style1);
            contractNo.setCellStyle(style1);
            dueDate.setCellStyle(style1);
            type.setCellStyle(style1);
			productCode.setCellStyle(style1);
            statcode.setCellStyle(style1);
            prn.setCellStyle(style1);
            authDate.setCellStyle(style1);
			clntNum.setCellStyle(style1);
            payAmt.setCellStyle(style1);
            mode.setCellStyle(style1);
			appNo.setCellStyle(style1);
            customerName.setCellStyle(style1);
            productCode2.setCellStyle(style1);
			type2.setCellStyle(style1);
			accNo.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			disbursalDate.setCellStyle(style1);
			remark.setCellStyle(style1);
			finalRemarks.setCellStyle(style1);
			ageing.setCellStyle(style1);
			tat.setCellStyle(style1);
			delayReason.setCellStyle(style1);
			utrnAirwayBillNo.setCellStyle(style1);
			holdReason.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today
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
