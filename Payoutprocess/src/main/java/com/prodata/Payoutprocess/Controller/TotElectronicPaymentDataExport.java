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

import com.prodata.Payoutprocess.model.TotElectronicPaymentDataModel;
import com.prodata.Payoutprocess.repo.DisbursalRepo;
import com.prodata.Payoutprocess.repo.ExportProcess;



@Service
public class TotElectronicPaymentDataExport implements ExportProcess {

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

		headerCell2.setCellValue("Pay Date");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Auth Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("CLNTNUM");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("REQNNO");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("PAYAMT");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("REQNTYPE");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Mode");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("CHDRNUM");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("TTMPRCNO");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("SALUTL");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("LGIVNAME");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("LSURNAME");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Customer Name");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("CLTADDR01");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("CLTADDR02");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("CLTADDR03");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("CLTADDR04");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("CLTADDR05");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("LANDMARK");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("CLTPCODE");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("RMBLPHONE");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("CNTTYPE");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("CTYPEDES");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("AGNTNUM");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("AGGIVNAME");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("AGSURNAME");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("PMISCCHG");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("SDUTY");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("SINSTAMT");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("MBNKREF");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("RINTERNET");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("EMAILOFF");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("PYMTSURC1");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("ADSC01");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("BANKACCKEY ");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("IFSC");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("BANKKEY");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("BANKDESC");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("BRANCHDESC");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("BANKACCDSC");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("REMITTYPE");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("ZISOLNAME");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("DESCR");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("TDSTOT");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("GROSS");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("Spool");
		headerCell47.setCellStyle(style);

			List<TotElectronicPaymentDataModel> transactionList = disbursalRepo.totElectronicPaymentDatafile(startdate,
				enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell paydate = empDataRow.createCell(1);
			XSSFCell authdate = empDataRow.createCell(2);
			XSSFCell clntnum = empDataRow.createCell(3);
			XSSFCell reqnno = empDataRow.createCell(4);
			XSSFCell payamt = empDataRow.createCell(5);
			XSSFCell reqntype = empDataRow.createCell(6);
			XSSFCell mode = empDataRow.createCell(7);
			XSSFCell chdrnum = empDataRow.createCell(8);
			XSSFCell ttmprcno = empDataRow.createCell(9);
			XSSFCell salutl = empDataRow.createCell(10);
			XSSFCell lgivname = empDataRow.createCell(11);
			XSSFCell lsurname = empDataRow.createCell(12);
			XSSFCell customername = empDataRow.createCell(13);
			XSSFCell cltaddr01 = empDataRow.createCell(14);
			XSSFCell cltaddr02 = empDataRow.createCell(15);
			XSSFCell cltaddr03 = empDataRow.createCell(16);
			XSSFCell cltaddr04 = empDataRow.createCell(17);
			XSSFCell cltaddr05 = empDataRow.createCell(18);
			XSSFCell landmark = empDataRow.createCell(19);
			XSSFCell cltpcode = empDataRow.createCell(20);
			XSSFCell rmblphone = empDataRow.createCell(21);
			XSSFCell cnttype = empDataRow.createCell(22);
			XSSFCell ctypedes = empDataRow.createCell(23);
			XSSFCell agntnum = empDataRow.createCell(24);
			XSSFCell aggivname = empDataRow.createCell(25);
			XSSFCell agsurname = empDataRow.createCell(26);
			XSSFCell pmiscchg = empDataRow.createCell(27);
			XSSFCell sduty = empDataRow.createCell(28);
			XSSFCell sinstamt = empDataRow.createCell(29);
			XSSFCell mbnkref = empDataRow.createCell(30);
			XSSFCell rinternet = empDataRow.createCell(31);
			XSSFCell emailoff = empDataRow.createCell(32);
			XSSFCell pymtsurc1 = empDataRow.createCell(33);
			XSSFCell adsc01 = empDataRow.createCell(34);
			XSSFCell bankacckey = empDataRow.createCell(35);
			XSSFCell ifsc = empDataRow.createCell(36);
			XSSFCell bankkey = empDataRow.createCell(37);
			XSSFCell bankdesc = empDataRow.createCell(38);
			XSSFCell branchdesc = empDataRow.createCell(39);
			XSSFCell bankaccdsc = empDataRow.createCell(40);
			XSSFCell remittype = empDataRow.createCell(41);
			XSSFCell zisolname = empDataRow.createCell(42);
			XSSFCell descr = empDataRow.createCell(43);
			XSSFCell tdstot = empDataRow.createCell(44);
			XSSFCell gross = empDataRow.createCell(45);
			XSSFCell spool = empDataRow.createCell(46);
			

			date.setCellValue(transactionList.get(row - 1).getDate());
			paydate.setCellValue(transactionList.get(row - 1).getPayDate());
			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
			clntnum.setCellValue(transactionList.get(row - 1).getClntnum());
			reqnno.setCellValue(transactionList.get(row - 1).getReqnno());
			payamt.setCellValue(transactionList.get(row - 1).getPayamt());
			reqntype.setCellValue(transactionList.get(row - 1).getReqnType());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
			ttmprcno.setCellValue(transactionList.get(row - 1).getTtmprcno());
			salutl.setCellValue(transactionList.get(row - 1).getSalutl());
			lgivname.setCellValue(transactionList.get(row - 1).getLgivName());
			lsurname.setCellValue(transactionList.get(row - 1).getLsurName());
			customername.setCellValue(transactionList.get(row - 1).getCustomerName());
			cltaddr01.setCellValue(transactionList.get(row - 1).getCltaddr01());
			cltaddr02.setCellValue(transactionList.get(row - 1).getCltaddr02());
			cltaddr03.setCellValue(transactionList.get(row - 1).getCltaddr03());
			cltaddr04.setCellValue(transactionList.get(row - 1).getCltaddr04());
			cltaddr05.setCellValue(transactionList.get(row - 1).getCltaddr05());
			landmark.setCellValue(transactionList.get(row - 1).getLandmark());
			cltpcode.setCellValue(transactionList.get(row - 1).getCltpcode());
			rmblphone.setCellValue(transactionList.get(row - 1).getRmblphone());
			cnttype.setCellValue(transactionList.get(row - 1).getCnttype());
			ctypedes.setCellValue(transactionList.get(row - 1).getCtypedes());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntnum());
			aggivname.setCellValue(transactionList.get(row - 1).getAggivname());
			agsurname.setCellValue(transactionList.get(row - 1).getAgsurname());
			pmiscchg.setCellValue(transactionList.get(row - 1).getPmiscchg());
			sduty.setCellValue(transactionList.get(row - 1).getSduty());
			sinstamt.setCellValue(transactionList.get(row - 1).getSinstamt());
			mbnkref.setCellValue(transactionList.get(row - 1).getMbnkref());
			rinternet.setCellValue(transactionList.get(row - 1).getRinternet());
			emailoff.setCellValue(transactionList.get(row - 1).getEmailoff());
			pymtsurc1.setCellValue(transactionList.get(row - 1).getPymtsurc1());
			adsc01.setCellValue(transactionList.get(row - 1).getAdsc01());
			bankacckey.setCellValue(transactionList.get(row - 1).getBankacckey());
			ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
			bankkey.setCellValue(transactionList.get(row - 1).getBankkey());
			bankdesc.setCellValue(transactionList.get(row - 1).getBankdesc());
			branchdesc.setCellValue(transactionList.get(row - 1).getBranchdesc());
			bankaccdsc.setCellValue(transactionList.get(row - 1).getBankaccdsc());
			remittype.setCellValue(transactionList.get(row - 1).getRemittype());
			zisolname.setCellValue(transactionList.get(row - 1).getZisolname());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			tdstot.setCellValue(transactionList.get(row - 1).getTdstot());
			gross.setCellValue(transactionList.get(row - 1).getGross());
			spool.setCellValue(transactionList.get(row - 1).getSpool());
			
			date.setCellStyle(style1);

			paydate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			clntnum.setCellStyle(style1);
			reqnno.setCellStyle(style1);
			payamt.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			mode.setCellStyle(style1);
			chdrnum.setCellStyle(style1);
			ttmprcno.setCellStyle(style1);
			salutl.setCellStyle(style1);
			lgivname.setCellStyle(style1);
			lsurname.setCellStyle(style1);
			customername.setCellStyle(style1);
			cltaddr01.setCellStyle(style1);
			cltaddr02.setCellStyle(style1);
			cltaddr03.setCellStyle(style1);
			cltaddr04.setCellStyle(style1);
			cltaddr05.setCellStyle(style1);
			landmark.setCellStyle(style1);
			cltpcode.setCellStyle(style1);
			rmblphone.setCellStyle(style1);
			cnttype.setCellStyle(style1);
			ctypedes.setCellStyle(style1);
			agntnum.setCellStyle(style1);
			aggivname.setCellStyle(style1);
			agsurname.setCellStyle(style1);
			pmiscchg.setCellStyle(style1);
			sduty.setCellStyle(style1);
			sinstamt.setCellStyle(style1);
			mbnkref.setCellStyle(style1);
			rinternet.setCellStyle(style1);
			rmblphone.setCellStyle(style1);
			emailoff.setCellStyle(style1);
			pymtsurc1.setCellStyle(style1);
			adsc01.setCellStyle(style1);
			bankacckey.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			bankkey.setCellStyle(style1);
			bankdesc.setCellStyle(style1);
			branchdesc.setCellStyle(style1);
			bankaccdsc.setCellStyle(style1);
			remittype.setCellStyle(style1);
			zisolname.setCellStyle(style1);
			descr.setCellStyle(style1);
			tdstot.setCellStyle(style1);
			gross.setCellStyle(style1);
			spool.setCellStyle(style1);
			

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/TOTElectronicPaymentDataConso_" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Web Reversal/ElectronicDisbursal/Output/TOTElectronicPaymentDataConso_"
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
