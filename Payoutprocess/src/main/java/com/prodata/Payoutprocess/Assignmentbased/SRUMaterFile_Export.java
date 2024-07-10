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

		headerCell3.setCellValue("Product code");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Call id");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policy");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Client id");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Client name");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Payment Reason");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("GL Type");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Amount");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Bank Account no");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("IFSC Code");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("NM code");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Mode");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Re.1 Status");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Remark");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Assingment Remark");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("PRN");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Hold reason");
		headerCell20.setCellStyle(style);
		
		headerCell21.setCellValue("Hold call id");
		headerCell21.setCellStyle(style);
		
		headerCell22.setCellValue("UTRN");
		headerCell22.setCellStyle(style);

		List<ExportSruMasterfile> transactionList = assignmentbasedservice.srufile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);
			
			//mailrecdate,aging,productcode,subtype,callid,policyno,clientid,clientname,paymentreason,gltype,finalamt,bankaccno,
			//ifsc,nmcode,mode,onersstatus,remarks,assigneeRemark,prn,holdreason,hold_callId,utrn

			XSSFCell mailreceiveddate = empDataRow.createCell(0);
			XSSFCell aging = empDataRow.createCell(1);
			XSSFCell productcode = empDataRow.createCell(2);
			XSSFCell subtype = empDataRow.createCell(3);
			XSSFCell callid = empDataRow.createCell(4);
			XSSFCell policyno = empDataRow.createCell(5);
			XSSFCell clientid = empDataRow.createCell(6);
			XSSFCell clientname = empDataRow.createCell(7);
			XSSFCell paymentreason = empDataRow.createCell(8);
			XSSFCell gltype = empDataRow.createCell(9);
			XSSFCell finalamt = empDataRow.createCell(10);
			XSSFCell bankaccno = empDataRow.createCell(11);
			XSSFCell ifsc = empDataRow.createCell(12);
			XSSFCell nmcode = empDataRow.createCell(13);
			XSSFCell mode = empDataRow.createCell(14);
			XSSFCell onersstatus = empDataRow.createCell(15);
			XSSFCell remark = empDataRow.createCell(16);
			XSSFCell assigneeRemark = empDataRow.createCell(17);
			XSSFCell prn = empDataRow.createCell(18);
			XSSFCell holdreason = empDataRow.createCell(19);
			XSSFCell holdcallId = empDataRow.createCell(20);
			XSSFCell utrn = empDataRow.createCell(21);
			
			
			mailreceiveddate.setCellValue(transactionList.get(row - 1).getMailrecdate());
			aging.setCellValue(transactionList.get(row - 1).getAging());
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
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Assignmentbased Export/SRU/Sru_Master " + today + ".xlsx";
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
