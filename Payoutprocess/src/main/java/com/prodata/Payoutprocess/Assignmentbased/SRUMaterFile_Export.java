package com.prodata.Payoutprocess.Assignmentbased;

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

import com.prodata.Payoutprocess.Service.SruExportService;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ExportSruMasterfile;
import com.prodata.Payoutprocess.model.Export_srufile;

@Service
public class SRUMaterFile_Export implements ExportProcessor {

	@Autowired
	SruExportService assignmentbasedservice;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Processing Master");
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

		XSSFSheet sheet1 = workbook.createSheet("Master closed data");
		XSSFRow rowHeader1 = sheet1.createRow(0);
		XSSFCell headerCellcl1 = rowHeader1.createCell(0);
		XSSFCell headerCellcl2 = rowHeader1.createCell(1);
		XSSFCell headerCellcl3 = rowHeader1.createCell(2);
		XSSFCell headerCellcl4 = rowHeader1.createCell(3);
		XSSFCell headerCellcl5 = rowHeader1.createCell(4);
		XSSFCell headerCellcl6 = rowHeader1.createCell(5);
		XSSFCell headerCellcl7 = rowHeader1.createCell(6);
		XSSFCell headerCellcl8 = rowHeader1.createCell(7);
		XSSFCell headerCellcl9 = rowHeader1.createCell(8);
		XSSFCell headerCellcl10 = rowHeader1.createCell(9);
		XSSFCell headerCellcl11 = rowHeader1.createCell(10);
		XSSFCell headerCellcl12 = rowHeader1.createCell(11);
		XSSFCell headerCellcl13 = rowHeader1.createCell(12);
		XSSFCell headerCellcl14 = rowHeader1.createCell(13);
		XSSFCell headerCellcl15 = rowHeader1.createCell(14);
		XSSFCell headerCellcl16 = rowHeader1.createCell(15);
		XSSFCell headerCellcl17 = rowHeader1.createCell(16);
		XSSFCell headerCellcl18 = rowHeader1.createCell(17);
		XSSFCell headerCellcl19 = rowHeader1.createCell(18);
		XSSFCell headerCellcl20 = rowHeader1.createCell(19);
		XSSFCell headerCellcl21 = rowHeader1.createCell(20);
		XSSFCell headerCellcl22 = rowHeader1.createCell(21);
		XSSFCell headerCellcl23 = rowHeader1.createCell(22);

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Received Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Ageing");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("LOT No.");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Product code");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Subtype");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call id");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Policy");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client id");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Client name");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Payment Reason");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("GL Type");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Final Amount");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Bank Account no");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("IFSC Code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("NM code");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Mode");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Re.1 Status");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Remark");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Assingment Remark");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("PRN");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Hold reason");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Hold call id");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("UTRN");
		headerCell23.setCellStyle(style);

		List<ExportSruMasterfile> transactionList = assignmentbasedservice.srufile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			// mailrecdate,aging,productcode,subtype,callid,policyno,clientid,clientname,paymentreason,gltype,finalamt,bankaccno,
			// ifsc,nmcode,mode,onersstatus,remarks,assigneeRemark,prn,holdreason,hold_callId,utrn

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell aging = empDataRow.createCell(1);
			XSSFCell lotnumber = empDataRow.createCell(2);
			XSSFCell productcode = empDataRow.createCell(3);
			XSSFCell subtype = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell policyno = empDataRow.createCell(6);
			XSSFCell clientid = empDataRow.createCell(7);
			XSSFCell clientname = empDataRow.createCell(8);
			XSSFCell paymentreason = empDataRow.createCell(9);
			XSSFCell gltype = empDataRow.createCell(10);
			XSSFCell finalamt = empDataRow.createCell(11);
			XSSFCell bankaccno = empDataRow.createCell(12);
			XSSFCell ifsc = empDataRow.createCell(13);
			XSSFCell nmcode = empDataRow.createCell(14);
			XSSFCell mode = empDataRow.createCell(15);
			XSSFCell onersstatus = empDataRow.createCell(16);
			XSSFCell remark = empDataRow.createCell(17);
			XSSFCell assigneeRemark = empDataRow.createCell(18);
			XSSFCell prn = empDataRow.createCell(19);
			XSSFCell holdreason = empDataRow.createCell(20);
			XSSFCell holdcallId = empDataRow.createCell(21);
			XSSFCell utrn = empDataRow.createCell(22);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailrecdate());
			aging.setCellValue(transactionList.get(row - 1).getAging());
			lotnumber.setCellValue(transactionList.get(row - 1).getLotNumber());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			clientname.setCellValue(transactionList.get(row - 1).getClientname());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			gltype.setCellValue(transactionList.get(row - 1).getGltype());
			finalamt.setCellValue(transactionList.get(row - 1).getFinalamt());
			bankaccno.setCellValue(transactionList.get(row - 1).getBankaccno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemarks());
			assigneeRemark.setCellValue(transactionList.get(row - 1).getAssigneeRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			holdreason.setCellValue(transactionList.get(row - 1).getHoldreason());
			holdcallId.setCellValue(transactionList.get(row - 1).getHold_callId());
			utrn.setCellValue(transactionList.get(row - 1).getUtrn());

			mailreceiveddate.setCellStyle(style1);
			aging.setCellStyle(style1);
			lotnumber.setCellStyle(style1);
			productcode.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			clientname.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			gltype.setCellStyle(style1);
			finalamt.setCellStyle(style1);
			bankaccno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			mode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			assigneeRemark.setCellStyle(style1);
			prn.setCellStyle(style1);
			holdreason.setCellStyle(style1);
			holdcallId.setCellStyle(style1);
			utrn.setCellStyle(style1);
		}

		////////////////////////////

		headerCellcl1.setCellValue("Received Date");
		headerCellcl1.setCellStyle(style);

		headerCellcl2.setCellValue("Ageing");
		headerCellcl2.setCellStyle(style);

		headerCellcl3.setCellValue("LOT No.");
		headerCellcl3.setCellStyle(style);

		headerCellcl4.setCellValue("Product code");
		headerCellcl4.setCellStyle(style);

		headerCellcl5.setCellValue("Subtype");
		headerCellcl5.setCellStyle(style);

		headerCellcl6.setCellValue("Call id");
		headerCellcl6.setCellStyle(style);

		headerCellcl7.setCellValue("Policy");
		headerCellcl7.setCellStyle(style);

		headerCellcl8.setCellValue("Client id");
		headerCellcl8.setCellStyle(style);

		headerCellcl9.setCellValue("Client name");
		headerCellcl9.setCellStyle(style);

		headerCellcl10.setCellValue("Payment Reason");
		headerCellcl10.setCellStyle(style);

		headerCellcl11.setCellValue("GL Type");
		headerCellcl11.setCellStyle(style);

		headerCellcl12.setCellValue("Final Amount");
		headerCellcl12.setCellStyle(style);

		headerCellcl13.setCellValue("Bank Account no");
		headerCellcl13.setCellStyle(style);

		headerCellcl14.setCellValue("IFSC Code");
		headerCellcl14.setCellStyle(style);

		headerCellcl15.setCellValue("NM code");
		headerCellcl15.setCellStyle(style);

		headerCellcl16.setCellValue("Mode");
		headerCellcl16.setCellStyle(style);

		headerCellcl17.setCellValue("Re.1 Status");
		headerCellcl17.setCellStyle(style);

		headerCellcl18.setCellValue("Remark");
		headerCellcl18.setCellStyle(style);

		headerCellcl19.setCellValue("Assingment Remark");
		headerCellcl19.setCellStyle(style);

		headerCellcl20.setCellValue("PRN");
		headerCellcl20.setCellStyle(style);

		headerCellcl21.setCellValue("Hold reason");
		headerCellcl21.setCellStyle(style);

		headerCellcl22.setCellValue("Hold call id");
		headerCellcl22.setCellStyle(style);

		headerCellcl23.setCellValue("UTRN");
		headerCellcl23.setCellStyle(style);

		List<ExportSruMasterfile> transactionList1 = assignmentbasedservice.srufileCallClosed(startdate, enddate);
		for (int row = 1; row <= transactionList1.size(); row++) {
			XSSFRow empDataRow1 = sheet1.createRow(row);

			// mailrecdate,aging,productcode,subtype,callid,policyno,clientid,clientname,paymentreason,gltype,finalamt,bankaccno,
			// ifsc,nmcode,mode,onersstatus,remarks,assigneeRemark,prn,holdreason,hold_callId,utrn

			XSSFCell mailreceiveddate = empDataRow1.createCell(0);
			XSSFCell aging = empDataRow1.createCell(1);
			XSSFCell lotnumber = empDataRow1.createCell(2);
			XSSFCell productcode = empDataRow1.createCell(3);
			XSSFCell subtype = empDataRow1.createCell(4);
			XSSFCell callid = empDataRow1.createCell(5);
			XSSFCell policyno = empDataRow1.createCell(6);
			XSSFCell clientid = empDataRow1.createCell(7);
			XSSFCell clientname = empDataRow1.createCell(8);
			XSSFCell paymentreason = empDataRow1.createCell(9);
			XSSFCell gltype = empDataRow1.createCell(10);
			XSSFCell finalamt = empDataRow1.createCell(11);
			XSSFCell bankaccno = empDataRow1.createCell(12);
			XSSFCell ifsc = empDataRow1.createCell(13);
			XSSFCell nmcode = empDataRow1.createCell(14);
			XSSFCell mode = empDataRow1.createCell(15);
			XSSFCell onersstatus = empDataRow1.createCell(16);
			XSSFCell remark = empDataRow1.createCell(17);
			XSSFCell assigneeRemark = empDataRow1.createCell(18);
			XSSFCell prn = empDataRow1.createCell(19);
			XSSFCell holdreason = empDataRow1.createCell(20);
			XSSFCell holdcallId = empDataRow1.createCell(21);
			XSSFCell utrn = empDataRow1.createCell(22);

			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailrecdate());
			aging.setCellValue(transactionList.get(row - 1).getAging());
			lotnumber.setCellValue(transactionList.get(row - 1).getLotNumber());
			productcode.setCellValue(transactionList.get(row - 1).getProductcode());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			clientid.setCellValue(transactionList.get(row - 1).getClientid());
			clientname.setCellValue(transactionList.get(row - 1).getClientname());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentreason());
			gltype.setCellValue(transactionList.get(row - 1).getGltype());
			finalamt.setCellValue(transactionList.get(row - 1).getFinalamt());
			bankaccno.setCellValue(transactionList.get(row - 1).getBankaccno());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			nmcode.setCellValue(transactionList.get(row - 1).getNmcode());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			remark.setCellValue(transactionList.get(row - 1).getRemarks());
			assigneeRemark.setCellValue(transactionList.get(row - 1).getAssigneeRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			holdreason.setCellValue(transactionList.get(row - 1).getHoldreason());
			holdcallId.setCellValue(transactionList.get(row - 1).getHold_callId());
			utrn.setCellValue(transactionList.get(row - 1).getUtrn());

			mailreceiveddate.setCellStyle(style1);
			aging.setCellStyle(style1);
			lotnumber.setCellStyle(style1);
			productcode.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			clientid.setCellStyle(style1);
			clientname.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			gltype.setCellStyle(style1);
			finalamt.setCellStyle(style1);
			bankaccno.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			nmcode.setCellStyle(style1);
			mode.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			remark.setCellStyle(style1);
			assigneeRemark.setCellStyle(style1);
			prn.setCellStyle(style1);
			holdreason.setCellStyle(style1);
			holdcallId.setCellStyle(style1);
			utrn.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Sru_Master " + today + ".xlsx")) {
//				"C:\\Upload/SRU/Sru_Master " + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Sru_Master " + today + ".xlsx";
//			String fileName = "C:\\Upload/SRU/Sru_Master " + today + ".xlsx";

			File file = new File(fileName);
//			//System.out.println("file name is............. " + file);
			String filename = file.toString();
//			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}
	}

}
