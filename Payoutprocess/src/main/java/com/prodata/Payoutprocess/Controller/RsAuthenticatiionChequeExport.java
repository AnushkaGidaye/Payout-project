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

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;

@Service
public class RsAuthenticatiionChequeExport  implements ExportProcessor{

	@Autowired
	ChequeRepo chequeRepo;
	
	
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
		XSSFCell headerCell48 = rowHeader.createCell(47);
		XSSFCell headerCell49 = rowHeader.createCell(48);
		XSSFCell headerCell50 = rowHeader.createCell(49);
		XSSFCell headerCell51 = rowHeader.createCell(50);
		XSSFCell headerCell52 = rowHeader.createCell(51);
		XSSFCell headerCell53 = rowHeader.createCell(52);
		XSSFCell headerCell54 = rowHeader.createCell(53);
		XSSFCell headerCell55 = rowHeader.createCell(54);
		XSSFCell headerCell56 = rowHeader.createCell(55);
		XSSFCell headerCell57 = rowHeader.createCell(56);
		XSSFCell headerCell58 = rowHeader.createCell(57);
		XSSFCell headerCell59 = rowHeader.createCell(58);
		XSSFCell headerCell60 = rowHeader.createCell(59);
		XSSFCell headerCell61 = rowHeader.createCell(60);
		XSSFCell headerCell62 = rowHeader.createCell(61);
		XSSFCell headerCell63 = rowHeader.createCell(62);
		XSSFCell headerCell64 = rowHeader.createCell(63);
		XSSFCell headerCell65 = rowHeader.createCell(64);
		XSSFCell headerCell66 = rowHeader.createCell(65);
		XSSFCell headerCell67 = rowHeader.createCell(66);
		XSSFCell headerCell68 = rowHeader.createCell(67);
		XSSFCell headerCell69 = rowHeader.createCell(68);
		XSSFCell headerCell70 = rowHeader.createCell(69);
		XSSFCell headerCell71 = rowHeader.createCell(70);
		XSSFCell headerCell72 = rowHeader.createCell(71);
		XSSFCell headerCell73 = rowHeader.createCell(72);
		XSSFCell headerCell74 = rowHeader.createCell(73);
		XSSFCell headerCell75 = rowHeader.createCell(74);
		XSSFCell headerCell76 = rowHeader.createCell(75);
		XSSFCell headerCell77 = rowHeader.createCell(76);
		XSSFCell headerCell78 = rowHeader.createCell(77);
		XSSFCell headerCell79 = rowHeader.createCell(78);
		XSSFCell headerCell80 = rowHeader.createCell(79);
		XSSFCell headerCell81 = rowHeader.createCell(80);
		XSSFCell headerCell82 = rowHeader.createCell(81);
		XSSFCell headerCell83 = rowHeader.createCell(82);
		XSSFCell headerCell84 = rowHeader.createCell(83);
		XSSFCell headerCell85 = rowHeader.createCell(84);
		XSSFCell headerCell86 = rowHeader.createCell(85);
		XSSFCell headerCell87 = rowHeader.createCell(86);
		XSSFCell headerCell88 = rowHeader.createCell(87);
		XSSFCell headerCell89 = rowHeader.createCell(88);
		XSSFCell headerCell90 = rowHeader.createCell(89);
		XSSFCell headerCell91 = rowHeader.createCell(90);
		XSSFCell headerCell92 = rowHeader.createCell(91);
		XSSFCell headerCell93 = rowHeader.createCell(92);
		XSSFCell headerCell94 = rowHeader.createCell(93);
		XSSFCell headerCell95 = rowHeader.createCell(94);


		



		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.BLACK.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.CORNFLOWER_BLUE.getIndex());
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

		headerCell1.setCellValue("PAYDATE");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("AUTHDATE");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("CLNTNUM");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("REQNNO");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("CHEQNO");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("PAYAMT");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("REQNTYPE");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("CHDRNUM");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("TTMPRCNO");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("SALUTL");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("LGIVNAME");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("LSURNAME");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("CLTADDR01");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("CLTADDR02");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("CLTADDR03");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("CLTADDR04");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("CLTADDR05");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("LANDMARK");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("CLTPCODE");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("RMBLPHONE");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("STDHOME01");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("STDHOME02");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("HOMEPH01");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("HOMEPH02");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("DESCRIPTION");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("CNTTYPE");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("CTYPEDES");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("AGNTNUM");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("AGGIVNAME");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("AGSURNAME");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("AGNTAD01");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("AGNTAD02");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("AGNTAD03");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("AGNTAD04");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("AGNTAD05");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("LNDMARK");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("PCODE");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("GROSSPREM");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("PMISCCHG");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("SDUTY");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("ASGNIND");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("CPDATE");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("SINSTAMT");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("PTDATE");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("SPLINDIC");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("MBNKREF");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("RSTAFLAG");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("RINTERNET");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("EMAILOFF");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("AGSTDHOM01");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("AGSTDHOM02");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("AGHOMEPH01");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("AGHOMEPH02");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("AGEMAILOFF");
		headerCell54.setCellStyle(style);

		headerCell55.setCellValue("PYMTSURC");
		headerCell55.setCellStyle(style);

		headerCell56.setCellValue("ADSC01");
		headerCell56.setCellStyle(style);

		headerCell57.setCellValue("ADSC02");
		headerCell57.setCellStyle(style);

		headerCell58.setCellValue("ADSC03");
		headerCell58.setCellStyle(style);

		headerCell59.setCellValue("ADSC04");
		headerCell59.setCellStyle(style);

		headerCell60.setCellValue("ADSC05");
		headerCell60.setCellStyle(style);

		headerCell61.setCellValue("ADSC06");
		headerCell61.setCellStyle(style);

		headerCell62.setCellValue("ADSC07");
		headerCell62.setCellStyle(style);

		headerCell63.setCellValue("ADSC08");
		headerCell63.setCellStyle(style);

		headerCell64.setCellValue("ADSC09");
		headerCell64.setCellStyle(style);

		headerCell65.setCellValue("ADSC10");
		headerCell65.setCellStyle(style);

		headerCell66.setCellValue("FOR_ATT_OF");
		headerCell66.setCellStyle(style);

		headerCell67.setCellValue("NETAMT");
		headerCell67.setCellStyle(style);

		headerCell68.setCellValue("BANKACCKEY");
		headerCell68.setCellStyle(style);

		headerCell69.setCellValue("IFSC");
		headerCell69.setCellStyle(style);

		headerCell70.setCellValue("BANKKEY");
		headerCell70.setCellStyle(style);

		headerCell71.setCellValue("BANKDESC");
		headerCell71.setCellStyle(style);

		headerCell72.setCellValue("BRANCHDESC");
		headerCell72.setCellStyle(style);

		headerCell73.setCellValue("BANKACCDSC");
		headerCell73.setCellStyle(style);

		headerCell74.setCellValue("REMITTYPE");
		headerCell74.setCellStyle(style);

		headerCell75.setCellValue("RECDATE");
		headerCell75.setCellStyle(style);

		headerCell76.setCellValue("AUTHCODE");
		headerCell76.setCellStyle(style);

		headerCell77.setCellValue("COLLAMT");
		headerCell77.setCellStyle(style);

		headerCell78.setCellValue("STATCODE");
		headerCell78.setCellStyle(style);

		headerCell79.setCellValue("COWNNUM");
		headerCell79.setCellStyle(style);

		headerCell80.setCellValue("ASGNNUM");
		headerCell80.setCellStyle(style);

		headerCell81.setCellValue("BNYCLT");
		headerCell81.setCellStyle(style);

		headerCell82.setCellValue("PRMDETAILS");
		headerCell82.setCellStyle(style);

		headerCell83.setCellValue("MLRESIND");
		headerCell83.setCellStyle(style);

		headerCell84.setCellValue("CHDRSTCD_E");
		headerCell84.setCellStyle(style);

		headerCell85.setCellValue("NOTELINE01");
		headerCell85.setCellStyle(style);

		headerCell86.setCellValue("NOTELINE02");
		headerCell86.setCellStyle(style);

		headerCell87.setCellValue("NOTELINE03");
		headerCell87.setCellStyle(style);

		headerCell88.setCellValue("NOTELINE04");
		headerCell88.setCellStyle(style);

		headerCell89.setCellValue("NOTELINE05");
		headerCell89.setCellStyle(style);

		headerCell90.setCellValue("ZISOLNAME");
		headerCell90.setCellStyle(style);

		headerCell91.setCellValue("DESCR");
		headerCell91.setCellStyle(style);

		headerCell92.setCellValue("TDSTOT");
		headerCell92.setCellStyle(style);

		headerCell93.setCellValue("GROSS");
		headerCell93.setCellStyle(style);

		headerCell94.setCellValue("AGCLNTNUM");
		headerCell94.setCellStyle(style);

		headerCell95.setCellValue("ZMASTRCD");
		headerCell95.setCellStyle(style);
	
		List<ChequeReprocessingModel> transactionList = chequeRepo.Scwf5kfile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callId = empDataRow.createCell(0);
			XSSFCell policyNo = empDataRow.createCell(1);
			XSSFCell callSource = empDataRow.createCell(2);
			XSSFCell location1 = empDataRow.createCell(3);
			XSSFCell state = empDataRow.createCell(4);
			XSSFCell days = empDataRow.createCell(5);
			
			callId.setCellValue(transactionList.get(row - 1).getCallId());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			callSource.setCellValue(transactionList.get(row - 1).getCallSource());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			days.setCellValue(transactionList.get(row - 1).getDays());
			
			
			callId.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			callSource.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			days.setCellStyle(style1);
			
			
		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/5k SCWF" + today + ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/5k SCWF" + today
					+ ".xlsx";
			File file = new File(fileName);
			System.out.println("file name is............. " + file);
			String filename = file.toString();
			System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
