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

import com.prodata.Payoutprocess.model.CPDDataModel;
import com.prodata.Payoutprocess.repo.ExcepExport;
import com.prodata.Payoutprocess.repo.ExceptionRepo;

@Service
public class CpdDateExport implements ExcepExport {
	
	@Autowired 
	ExceptionRepo exceptionRepo;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String vendname,String splname)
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
		XSSFCell headerCell96 = rowHeader.createCell(95);
//		XSSFCell headerCell97 = rowHeader.createCell(96);
//		XSSFCell headerCell98 = rowHeader.createCell(97);
		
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

		headerCell69.setCellValue("BANKDESC");
		headerCell69.setCellStyle(style);

		headerCell70.setCellValue("BANKKEY");
		headerCell70.setCellStyle(style);

		headerCell71.setCellValue("FUND_AMOUNT");
		headerCell71.setCellStyle(style);

		headerCell72.setCellValue("MONIES_DATE");
		headerCell72.setCellStyle(style);

		headerCell73.setCellValue("PTRNEFF");
		headerCell73.setCellStyle(style);

		headerCell74.setCellValue("DESCR");
		headerCell74.setCellStyle(style);

		headerCell75.setCellValue("REGISTER");
		headerCell75.setCellStyle(style);

		headerCell76.setCellValue("BRHDESC");
		headerCell76.setCellStyle(style);

		headerCell77.setCellValue("BANKCODE");
		headerCell77.setCellStyle(style);

		headerCell78.setCellValue("AREACDEMV");
		headerCell78.setCellStyle(style);

		headerCell79.setCellValue("STATCODE");
		headerCell79.setCellStyle(style);

		headerCell80.setCellValue("COWNNUM");
		headerCell80.setCellStyle(style);

		headerCell81.setCellValue("ASGNNUM");
		headerCell81.setCellStyle(style);

		headerCell82.setCellValue("BNYCLT");
		headerCell82.setCellStyle(style);

		headerCell83.setCellValue("PRMDETAILS");
		headerCell83.setCellStyle(style);

		headerCell84.setCellValue("MLRESIND");
		headerCell84.setCellStyle(style);

		headerCell85.setCellValue("CHDRSTCD_E");
		headerCell85.setCellStyle(style);

		headerCell86.setCellValue("NOTELINE01");
		headerCell86.setCellStyle(style);

		headerCell87.setCellValue("NOTELINE02");
		headerCell87.setCellStyle(style);

		headerCell88.setCellValue("NOTELINE03");
		headerCell88.setCellStyle(style);

		headerCell89.setCellValue("NOTELINE04");
		headerCell89.setCellStyle(style);

		headerCell90.setCellValue("NOTELINE05");
		headerCell90.setCellStyle(style);

		headerCell91.setCellValue("ZISOLNAME");
		headerCell91.setCellStyle(style);

		headerCell92.setCellValue("TDSTOT");
		headerCell92.setCellStyle(style);

		headerCell93.setCellValue("GROSS");
		headerCell93.setCellStyle(style);

		headerCell94.setCellValue("LANNO");
		headerCell94.setCellStyle(style);
		
		headerCell95.setCellValue("AGCLNTNUM");
		headerCell95.setCellStyle(style);

		headerCell96.setCellValue("ZMASTRCD");
		headerCell96.setCellStyle(style);

//		headerCell97.setCellValue("PaymentTypeFullName");
//		headerCell97.setCellStyle(style);
//
//		headerCell98.setCellValue("www");
//		headerCell98.setCellStyle(style);
//
//		
		List<CPDDataModel> transactionList = exceptionRepo.CPDDDatafile(startdate, enddate,splname,vendname);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell paydate = empDataRow.createCell(0);
			XSSFCell authdate = empDataRow.createCell(1);
			XSSFCell clntnum = empDataRow.createCell(2);
			XSSFCell reqnno = empDataRow.createCell(3);
			XSSFCell cheqno = empDataRow.createCell(4);
			XSSFCell payamt = empDataRow.createCell(5);
			XSSFCell reqntype = empDataRow.createCell(6);
			XSSFCell chdrnum = empDataRow.createCell(7);
			XSSFCell ttmprcno = empDataRow.createCell(8);
			XSSFCell salutl = empDataRow.createCell(9);
			XSSFCell lgivname = empDataRow.createCell(10);
			XSSFCell lsurname = empDataRow.createCell(11);
			XSSFCell cltaddr01 = empDataRow.createCell(12);
			XSSFCell cltaddr02 = empDataRow.createCell(13);
			XSSFCell cltaddr03 = empDataRow.createCell(14);
			XSSFCell cltaddr04 = empDataRow.createCell(15);
			XSSFCell cltaddr05 = empDataRow.createCell(16);
			XSSFCell landmark = empDataRow.createCell(17);
			XSSFCell cltpcode = empDataRow.createCell(18);
			XSSFCell rmblphone = empDataRow.createCell(19);
			XSSFCell stdhome01 = empDataRow.createCell(20);
			XSSFCell stdhome02 = empDataRow.createCell(21);
			XSSFCell homeph01 = empDataRow.createCell(22);
			XSSFCell homeph02 = empDataRow.createCell(23);
			XSSFCell description = empDataRow.createCell(24);
			XSSFCell cnttype = empDataRow.createCell(25);
			XSSFCell ctypedes = empDataRow.createCell(26);
			XSSFCell agntnum = empDataRow.createCell(27);
			XSSFCell aggivname = empDataRow.createCell(28);
			XSSFCell agsurname = empDataRow.createCell(29);
			XSSFCell agntad01 = empDataRow.createCell(30);
			XSSFCell agntad02 = empDataRow.createCell(31);
			XSSFCell agntad03 = empDataRow.createCell(32);
			XSSFCell agntad04 = empDataRow.createCell(33);
			XSSFCell agntad05 = empDataRow.createCell(34);
			XSSFCell lndmark = empDataRow.createCell(35);
			XSSFCell pcode = empDataRow.createCell(36);
			XSSFCell grossprem = empDataRow.createCell(37);
			XSSFCell pmiscchg = empDataRow.createCell(38);
			XSSFCell sduty = empDataRow.createCell(39);
			XSSFCell asgnind = empDataRow.createCell(40);
			XSSFCell cpdate = empDataRow.createCell(41);
			XSSFCell sinstamt = empDataRow.createCell(42);
			XSSFCell ptdate = empDataRow.createCell(43);
			XSSFCell splindic = empDataRow.createCell(44);
			XSSFCell mbnkref = empDataRow.createCell(45);
			XSSFCell rstaflag = empDataRow.createCell(46);
            XSSFCell rinternet = empDataRow.createCell(47);
			XSSFCell emailoff = empDataRow.createCell(48);
			XSSFCell agstdhom01 = empDataRow.createCell(49);
			XSSFCell agstdhom02 = empDataRow.createCell(50);
			XSSFCell aghomeph01 = empDataRow.createCell(51);
			XSSFCell aghomeph02 = empDataRow.createCell(52);
			XSSFCell agemailoff = empDataRow.createCell(53);
			XSSFCell pymtsurc = empDataRow.createCell(54);
			XSSFCell adsc01 = empDataRow.createCell(55);
			XSSFCell adsc02 = empDataRow.createCell(56);
			XSSFCell adsc03 = empDataRow.createCell(57);
			XSSFCell adsc04 = empDataRow.createCell(58);
			XSSFCell adsc05 = empDataRow.createCell(59);
			XSSFCell adsc06 = empDataRow.createCell(60);
			XSSFCell adsc07 = empDataRow.createCell(61);
			XSSFCell adsc08 = empDataRow.createCell(62);
			XSSFCell adsc09 = empDataRow.createCell(63);
			XSSFCell adsc10 = empDataRow.createCell(64);
			XSSFCell for_att_of = empDataRow.createCell(65);
			XSSFCell netamt = empDataRow.createCell(66);
			XSSFCell bankacckey = empDataRow.createCell(67);
			XSSFCell bankdesc = empDataRow.createCell(68);
			XSSFCell bankkey = empDataRow.createCell(69);
			XSSFCell fundamount = empDataRow.createCell(70);
			XSSFCell moniesdate = empDataRow.createCell(71);
			XSSFCell ptrneff = empDataRow.createCell(72);
			XSSFCell descr = empDataRow.createCell(73);
			XSSFCell register = empDataRow.createCell(74);
			XSSFCell brhdesc = empDataRow.createCell(75);
			XSSFCell bankcode = empDataRow.createCell(76);
			XSSFCell areacdemv = empDataRow.createCell(77);
			XSSFCell statcode = empDataRow.createCell(78);
			XSSFCell cownnum = empDataRow.createCell(79);
			XSSFCell asgnnum = empDataRow.createCell(80);
			XSSFCell bnyclt = empDataRow.createCell(81);
			XSSFCell prmdetails = empDataRow.createCell(82);
			XSSFCell mlresind = empDataRow.createCell(83);
			XSSFCell chdrstcd_e = empDataRow.createCell(84);
			XSSFCell noteline01 = empDataRow.createCell(85);
			XSSFCell noteline02 = empDataRow.createCell(86);
			XSSFCell noteline03 = empDataRow.createCell(87);
			XSSFCell noteline04 = empDataRow.createCell(88);
			XSSFCell noteline05 = empDataRow.createCell(89);
			XSSFCell zisolname = empDataRow.createCell(90);
			XSSFCell tdstot = empDataRow.createCell(91);
			XSSFCell gross = empDataRow.createCell(92);
			XSSFCell lanno = empDataRow.createCell(93);
			XSSFCell agclntnum = empDataRow.createCell(94);
			XSSFCell zmastrcd = empDataRow.createCell(95);
//			XSSFCell paymenttypefullname = empDataRow.createCell(96);
//			XSSFCell www = empDataRow.createCell(97);

			paydate.setCellValue(transactionList.get(row - 1).getPayDate());
			authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
			clntnum.setCellValue(transactionList.get(row - 1).getClntNum());
			reqnno.setCellValue(transactionList.get(row - 1).getReqnNo());
			cheqno.setCellValue(transactionList.get(row - 1).getCheqNo());
			payamt.setCellValue(transactionList.get(row - 1).getPayAmt());
			reqntype.setCellValue(transactionList.get(row - 1).getReqnType());
			chdrnum.setCellValue(transactionList.get(row - 1).getChdrNum());
			ttmprcno.setCellValue(transactionList.get(row - 1).getTtmprcNo());
			salutl.setCellValue(transactionList.get(row - 1).getSalutl());
			lgivname.setCellValue(transactionList.get(row - 1).getLgivName());
			lsurname.setCellValue(transactionList.get(row - 1).getLsurName());
			cltaddr01.setCellValue(transactionList.get(row - 1).getCltaddr01());
			cltaddr02.setCellValue(transactionList.get(row - 1).getCltaddr02());
			cltaddr03.setCellValue(transactionList.get(row - 1).getCltaddr03());
			cltaddr04.setCellValue(transactionList.get(row - 1).getCltaddr04());
			cltaddr05.setCellValue(transactionList.get(row - 1).getCltaddr05());
			landmark.setCellValue(transactionList.get(row - 1).getLandmark());
			cltpcode.setCellValue(transactionList.get(row - 1).getCltpCode());
			rmblphone.setCellValue(transactionList.get(row - 1).getRmblPhone());
			stdhome01.setCellValue(transactionList.get(row - 1).getStdhome01());
			stdhome02.setCellValue(transactionList.get(row - 1).getStdhome02());
			homeph01.setCellValue(transactionList.get(row - 1).getHomeph01());
			homeph02.setCellValue(transactionList.get(row - 1).getHomeph02());
			description.setCellValue(transactionList.get(row - 1).getDescription());
			cnttype.setCellValue(transactionList.get(row - 1).getCntType());
			ctypedes.setCellValue(transactionList.get(row - 1).getCtypedes());
			agntnum.setCellValue(transactionList.get(row - 1).getAgntNum());
			aggivname.setCellValue(transactionList.get(row - 1).getAggivName());
			agsurname.setCellValue(transactionList.get(row - 1).getAgsurName());
			agntad01.setCellValue(transactionList.get(row - 1).getAgntad01());
			agntad02.setCellValue(transactionList.get(row - 1).getAgntad02());
			agntad03.setCellValue(transactionList.get(row - 1).getAgntad03());
			agntad04.setCellValue(transactionList.get(row - 1).getAgntad04());
			agntad05.setCellValue(transactionList.get(row - 1).getAgntad05());
			lndmark.setCellValue(transactionList.get(row - 1).getLandmark());
			pcode.setCellValue(transactionList.get(row - 1).getPcode());
			grossprem.setCellValue(transactionList.get(row - 1).getGrossprem());
			pmiscchg.setCellValue(transactionList.get(row - 1).getPmiscchg());
			sduty.setCellValue(transactionList.get(row - 1).getSduty());
			asgnind.setCellValue(transactionList.get(row - 1).getAsgnind());
			cpdate.setCellValue(transactionList.get(row - 1).getCpDate());
			sinstamt.setCellValue(transactionList.get(row - 1).getSinstamt());
			ptdate.setCellValue(transactionList.get(row - 1).getPtdate());
			splindic.setCellValue(transactionList.get(row - 1).getSplindic());
			mbnkref.setCellValue(transactionList.get(row - 1).getMbnkref());
			rstaflag.setCellValue(transactionList.get(row - 1).getRstaflag());
            rinternet.setCellValue(transactionList.get(row - 1).getRinternet());
			emailoff.setCellValue(transactionList.get(row - 1).getEmailoff());
			agstdhom01.setCellValue(transactionList.get(row - 1).getAgstdhom01());
			agstdhom02.setCellValue(transactionList.get(row - 1).getAgstdhom02());
			aghomeph01.setCellValue(transactionList.get(row - 1).getAghomeph01());
			aghomeph02.setCellValue(transactionList.get(row - 1).getAghomeph02());
			agemailoff.setCellValue(transactionList.get(row - 1).getAgemailoff());
			pymtsurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
			adsc01.setCellValue(transactionList.get(row - 1).getAdsc01());
			adsc02.setCellValue(transactionList.get(row - 1).getAdsc02());
			adsc03.setCellValue(transactionList.get(row - 1).getAdsc03());
			adsc04.setCellValue(transactionList.get(row - 1).getAdsc04());
			adsc05.setCellValue(transactionList.get(row - 1).getAdsc05());
			adsc06.setCellValue(transactionList.get(row - 1).getAdsc06());
			adsc07.setCellValue(transactionList.get(row - 1).getAdsc07());
			adsc08.setCellValue(transactionList.get(row - 1).getAdsc08());
			adsc09.setCellValue(transactionList.get(row - 1).getAdsc09());
			adsc10.setCellValue(transactionList.get(row - 1).getAdsc10());
			for_att_of.setCellValue(transactionList.get(row - 1).getFor_att_of());
			netamt.setCellValue(transactionList.get(row - 1).getNetamt());
			bankacckey.setCellValue(transactionList.get(row - 1).getBankacckey());
			bankdesc.setCellValue(transactionList.get(row - 1).getBankdesc());
			bankkey.setCellValue(transactionList.get(row - 1).getBankkey());
			fundamount.setCellValue(transactionList.get(row - 1).getFundAmount());
		    moniesdate.setCellValue(transactionList.get(row - 1).getMoniesDate());
			ptrneff.setCellValue(transactionList.get(row - 1).getPtrneff());
			descr.setCellValue(transactionList.get(row - 1).getDescr());
			register.setCellValue(transactionList.get(row - 1).getRegister());
			brhdesc.setCellValue(transactionList.get(row - 1).getBrhdesc());
			bankcode.setCellValue(transactionList.get(row - 1).getBankcode());
			areacdemv.setCellValue(transactionList.get(row - 1).getAreacdemv());
			statcode.setCellValue(transactionList.get(row - 1).getStatcode());
			cownnum.setCellValue(transactionList.get(row - 1).getCownnum());
			asgnnum.setCellValue(transactionList.get(row - 1).getAsgnnum());
			bnyclt.setCellValue(transactionList.get(row - 1).getBnyclt());
			prmdetails.setCellValue(transactionList.get(row - 1).getPrmDetails());
			mlresind.setCellValue(transactionList.get(row - 1).getMlresind());
			chdrstcd_e.setCellValue(transactionList.get(row - 1).getChdrstcd_e());
			noteline01.setCellValue(transactionList.get(row - 1).getNoteline01());
			noteline02.setCellValue(transactionList.get(row - 1).getNoteline02());
			noteline03.setCellValue(transactionList.get(row - 1).getNoteline03());
			noteline04.setCellValue(transactionList.get(row - 1).getNoteline04());
			noteline05.setCellValue(transactionList.get(row - 1).getNoteline05());
			zisolname.setCellValue(transactionList.get(row - 1).getZisolname());
			tdstot.setCellValue(transactionList.get(row - 1).getTdstot());
			gross.setCellValue(transactionList.get(row - 1).getGross());
			lanno.setCellValue(transactionList.get(row - 1).getLanno());
			agclntnum.setCellValue(transactionList.get(row - 1).getAgclntNum());
			zmastrcd.setCellValue(transactionList.get(row - 1).getZmastrcd());
//			paymenttypefullname.setCellValue(transactionList.get(row - 1).getPaymentTypefullName());
//			www.setCellValue(transactionList.get(row - 1).getWww());
//			
			paydate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			clntnum.setCellStyle(style1);
			reqnno.setCellStyle(style1);
			cheqno.setCellStyle(style1);
			payamt.setCellStyle(style1);
			reqntype.setCellStyle(style1);
			chdrnum.setCellStyle(style1);
			ttmprcno.setCellStyle(style1);
			salutl.setCellStyle(style1);
			lgivname.setCellStyle(style1);
			lsurname.setCellStyle(style1);
			cltaddr01.setCellStyle(style1);
			cltaddr02.setCellStyle(style1);
			cltaddr03.setCellStyle(style1);
			cltaddr04.setCellStyle(style1);
			cltaddr05.setCellStyle(style1);
			landmark.setCellStyle(style1);
			cltpcode.setCellStyle(style1);
			rmblphone.setCellStyle(style1);
			stdhome01.setCellStyle(style1);
			stdhome02.setCellStyle(style1);
			homeph01.setCellStyle(style1);
			homeph02.setCellStyle(style1);
			description.setCellStyle(style1);
			cnttype.setCellStyle(style1);
			ctypedes.setCellStyle(style1);
			agntnum.setCellStyle(style1);
			aggivname.setCellStyle(style1);
			agsurname.setCellStyle(style1);
			agntad01.setCellStyle(style1);
			agntad02.setCellStyle(style1);
			agntad03.setCellStyle(style1);
			agntad04.setCellStyle(style1);
			agntad05.setCellStyle(style1);
			lndmark.setCellStyle(style1);
			pcode.setCellStyle(style1);
			grossprem.setCellStyle(style1);
			pmiscchg.setCellStyle(style1);
			sduty.setCellStyle(style1);
			asgnind.setCellStyle(style1);
			cpdate.setCellStyle(style1);
			sinstamt.setCellStyle(style1);
			ptdate.setCellStyle(style1);
		    splindic.setCellStyle(style1);
		    mbnkref.setCellStyle(style1);
			rstaflag.setCellStyle(style1);
			rinternet.setCellStyle(style1);
			emailoff.setCellStyle(style1);
			agstdhom01.setCellStyle(style1);
			agstdhom02.setCellStyle(style1);
		    aghomeph01.setCellStyle(style1);
			aghomeph02.setCellStyle(style1);
		    agemailoff.setCellStyle(style1);
		    pymtsurc.setCellStyle(style1);
			adsc01.setCellStyle(style1);
			adsc02.setCellStyle(style1);
			adsc03.setCellStyle(style1);
			adsc04.setCellStyle(style1);
			adsc05.setCellStyle(style1);
			adsc06.setCellStyle(style1);
			adsc07.setCellStyle(style1);
			adsc08.setCellStyle(style1);
		    adsc09.setCellStyle(style1);
		    adsc10.setCellStyle(style1);
			for_att_of.setCellStyle(style1);
			netamt.setCellStyle(style1);
			bankacckey.setCellStyle(style1);
			bankdesc.setCellStyle(style1);
			bankkey.setCellStyle(style1);
		    fundamount.setCellStyle(style1);
			moniesdate.setCellStyle(style1);
		    ptrneff.setCellStyle(style1);
			register.setCellStyle(style1);
			brhdesc.setCellStyle(style1);
			bankcode.setCellStyle(style1);
			areacdemv.setCellStyle(style1);
		    statcode.setCellStyle(style1);
			cownnum.setCellStyle(style1);
		    asgnnum.setCellStyle(style1);
		    bnyclt.setCellStyle(style1);
			prmdetails.setCellStyle(style1);
			mlresind.setCellStyle(style1);
		    chdrstcd_e.setCellStyle(style1);
			noteline01.setCellStyle(style1);
		    noteline02.setCellStyle(style1);
		    noteline03.setCellStyle(style1);
			noteline04.setCellStyle(style1);
			noteline05.setCellStyle(style1);
		    zisolname.setCellStyle(style1);
			tdstot.setCellStyle(style1);
		    gross.setCellStyle(style1);
            lanno.setCellStyle(style1);
		    agclntnum.setCellStyle(style1);
		 	zmastrcd.setCellStyle(style1);
//            paymenttypefullname.setCellStyle(style1);
//		 	 www.setCellStyle(style1);

		}

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(

				"//192.168.6.211/Upload/Exception automation file/output/CPDDATA" + today
						+ ".xlsx")) {
			workbook.write(outputStream);
			String fileName = "//192.168.6.211/Upload/Exception automation file/output/CPDDATA"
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
