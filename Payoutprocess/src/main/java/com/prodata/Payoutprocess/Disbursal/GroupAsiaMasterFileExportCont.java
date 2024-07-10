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
import com.prodata.Payoutprocess.model.GroupAsiaModel;
import com.prodata.Payoutprocess.repo.GroupAsiaRepo;

@Service
public class GroupAsiaMasterFileExportCont implements ExportProcessor {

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
		XSSFCell headerCell97 = rowHeader.createCell(96);
		XSSFCell headerCell98 = rowHeader.createCell(97);
		XSSFCell headerCell99 = rowHeader.createCell(98);
		XSSFCell headerCell100 = rowHeader.createCell(99);
		XSSFCell headerCell101 = rowHeader.createCell(100);
		XSSFCell headerCell102 = rowHeader.createCell(101);
		XSSFCell headerCell103 = rowHeader.createCell(102);
		XSSFCell headerCell104 = rowHeader.createCell(103);
		XSSFCell headerCell105 = rowHeader.createCell(104);
		XSSFCell headerCell106 = rowHeader.createCell(105);
		XSSFCell headerCell107 = rowHeader.createCell(106);
		XSSFCell headerCell108 = rowHeader.createCell(107);
		XSSFCell headerCell109 = rowHeader.createCell(108);
		XSSFCell headerCell110 = rowHeader.createCell(109);
		XSSFCell headerCell111 = rowHeader.createCell(110);
		XSSFCell headerCell112 = rowHeader.createCell(111);
		XSSFCell headerCell113 = rowHeader.createCell(112);
		XSSFCell headerCell114 = rowHeader.createCell(113);
		XSSFCell headerCell115 = rowHeader.createCell(114);
		XSSFCell headerCell116 = rowHeader.createCell(115);
		XSSFCell headerCell117 = rowHeader.createCell(116);
		XSSFCell headerCell118 = rowHeader.createCell(117);
		XSSFCell headerCell119 = rowHeader.createCell(118);
		XSSFCell headerCell120 = rowHeader.createCell(119);
		XSSFCell headerCell121 = rowHeader.createCell(120);
		XSSFCell headerCell122 = rowHeader.createCell(121);
		XSSFCell headerCell123 = rowHeader.createCell(122);
		XSSFCell headerCell124 = rowHeader.createCell(123);
		XSSFCell headerCell125 = rowHeader.createCell(124);
		XSSFCell headerCell126 = rowHeader.createCell(125);
		XSSFCell headerCell127 = rowHeader.createCell(126);
		XSSFCell headerCell128 = rowHeader.createCell(127);
		XSSFCell headerCell129 = rowHeader.createCell(128);
		XSSFCell headerCell130 = rowHeader.createCell(129);
		XSSFCell headerCell131 = rowHeader.createCell(130);
		XSSFCell headerCell132 = rowHeader.createCell(131);
		XSSFCell headerCell133 = rowHeader.createCell(132);
		XSSFCell headerCell134 = rowHeader.createCell(133);
		XSSFCell headerCell135 = rowHeader.createCell(134);
		XSSFCell headerCell136 = rowHeader.createCell(135);
		XSSFCell headerCell137 = rowHeader.createCell(136);
		XSSFCell headerCell138 = rowHeader.createCell(137);
		XSSFCell headerCell139 = rowHeader.createCell(138);
		XSSFCell headerCell140 = rowHeader.createCell(139);
		XSSFCell headerCell141 = rowHeader.createCell(140);
		XSSFCell headerCell142 = rowHeader.createCell(141);
		XSSFCell headerCell143 = rowHeader.createCell(142);
		XSSFCell headerCell144 = rowHeader.createCell(143);
		XSSFCell headerCell145 = rowHeader.createCell(144);
		XSSFCell headerCell146 = rowHeader.createCell(145);
		XSSFCell headerCell147 = rowHeader.createCell(146);
		XSSFCell headerCell148 = rowHeader.createCell(147);
		XSSFCell headerCell149 = rowHeader.createCell(148);
		XSSFCell headerCell150 = rowHeader.createCell(149);
		XSSFCell headerCell151 = rowHeader.createCell(150);
		XSSFCell headerCell152 = rowHeader.createCell(151);
		XSSFCell headerCell153 = rowHeader.createCell(152);
		XSSFCell headerCell154 = rowHeader.createCell(153);
		XSSFCell headerCell155 = rowHeader.createCell(154);
		XSSFCell headerCell156 = rowHeader.createCell(155);
		XSSFCell headerCell157 = rowHeader.createCell(156);
		XSSFCell headerCell158 = rowHeader.createCell(157);
		XSSFCell headerCell159 = rowHeader.createCell(158);
		XSSFCell headerCell160 = rowHeader.createCell(159);
		XSSFCell headerCell161 = rowHeader.createCell(160);
		XSSFCell headerCell162 = rowHeader.createCell(161);
		XSSFCell headerCell163 = rowHeader.createCell(162);
		XSSFCell headerCell164 = rowHeader.createCell(163);
		XSSFCell headerCell165 = rowHeader.createCell(164);
		XSSFCell headerCell166 = rowHeader.createCell(165);
		XSSFCell headerCell167 = rowHeader.createCell(166);
		XSSFCell headerCell168 = rowHeader.createCell(167);
		XSSFCell headerCell169 = rowHeader.createCell(168);
		XSSFCell headerCell170 = rowHeader.createCell(169);
		XSSFCell headerCell171 = rowHeader.createCell(170);
		XSSFCell headerCell172 = rowHeader.createCell(171);
		XSSFCell headerCell173 = rowHeader.createCell(172);
		XSSFCell headerCell174 = rowHeader.createCell(173);
		XSSFCell headerCell175 = rowHeader.createCell(174);
		XSSFCell headerCell176 = rowHeader.createCell(175);
		XSSFCell headerCell177 = rowHeader.createCell(176);
		XSSFCell headerCell178 = rowHeader.createCell(177);
		XSSFCell headerCell179 = rowHeader.createCell(178);
		XSSFCell headerCell180 = rowHeader.createCell(179);
		XSSFCell headerCell181 = rowHeader.createCell(180);
		XSSFCell headerCell182 = rowHeader.createCell(181);
		XSSFCell headerCell183 = rowHeader.createCell(182);
		XSSFCell headerCell184 = rowHeader.createCell(183);
		XSSFCell headerCell185 = rowHeader.createCell(184);
		XSSFCell headerCell186 = rowHeader.createCell(185);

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

		headerCell2.setCellValue("Master/1rs_a/c");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("T/f");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Master/1rs_ifsc");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("T/f");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Master/1rs_Name");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("T/f");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("BANK_STATUS");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("BANK_REMARK");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("IBANK_UPLOAD_TIME");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Final Status");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Confirmation Received");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Disbursal Status");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("REQNNO");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("UTRN");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("PAYDATE");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("AUTHDATE");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("CLNTNUM");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("REQNNO");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("CHEQNO");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("PAYAMT");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("REQNTYPE");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("CHDRNUM");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("TTMPRCNO");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("SALUTL");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("LGIVNAME");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("LSURNAME");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("CLTADDR01");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("CLTADDR02");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("CLTADDR03");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("CLTADDR04");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("CLTADDR05");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("LANDMARK");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("CLTPCODE");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("RMBLPHONE");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("STDHOME01");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("STDHOME02");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("HOMEPH01");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("HOMEPH02");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("DESCRIPTION");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("CNTTYPE");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("CTYPEDES");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("AGNTNUM");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("AGGIVNAME");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("AGSURNAME");
		headerCell45.setCellStyle(style);

		headerCell46.setCellValue("AGNTAD01");
		headerCell46.setCellStyle(style);

		headerCell47.setCellValue("AGNTAD02");
		headerCell47.setCellStyle(style);

		headerCell48.setCellValue("AGNTAD03");
		headerCell48.setCellStyle(style);

		headerCell49.setCellValue("AGNTAD04");
		headerCell49.setCellStyle(style);

		headerCell50.setCellValue("AGNTAD05");
		headerCell50.setCellStyle(style);

		headerCell51.setCellValue("LNDMARK");
		headerCell51.setCellStyle(style);

		headerCell52.setCellValue("PCODE");
		headerCell52.setCellStyle(style);

		headerCell53.setCellValue("GROSSPREM");
		headerCell53.setCellStyle(style);

		headerCell54.setCellValue("PMISCCHG");
		headerCell54.setCellStyle(style);

		headerCell55.setCellValue("SDUTY");
		headerCell55.setCellStyle(style);

		headerCell56.setCellValue("ASGNIND");
		headerCell56.setCellStyle(style);

		headerCell57.setCellValue("CPDATE");
		headerCell57.setCellStyle(style);

		headerCell58.setCellValue("SINSTAMT");
		headerCell58.setCellStyle(style);

		headerCell59.setCellValue("APLNNO");
		headerCell59.setCellStyle(style);

		headerCell60.setCellValue("PTDATE");
		headerCell60.setCellStyle(style);

		headerCell61.setCellValue("SPLINDIC");
		headerCell61.setCellStyle(style);

		headerCell62.setCellValue("MBNKREF");
		headerCell62.setCellStyle(style);

		headerCell63.setCellValue("RSTAFLAG");
		headerCell63.setCellStyle(style);

		headerCell64.setCellValue("RINTERNET");
		headerCell64.setCellStyle(style);

		headerCell65.setCellValue("EMAILOFF");
		headerCell65.setCellStyle(style);

		headerCell66.setCellValue("AGSTDHOM01");
		headerCell66.setCellStyle(style);

		headerCell67.setCellValue("AGSTDHOM02");
		headerCell67.setCellStyle(style);

		headerCell68.setCellValue("AGHOMEPH01");
		headerCell68.setCellStyle(style);

		headerCell69.setCellValue("AGHOMEPH02");
		headerCell69.setCellStyle(style);

		headerCell70.setCellValue("AGEMAILOFF");
		headerCell70.setCellStyle(style);

		headerCell71.setCellValue("PYMTSURC");
		headerCell71.setCellStyle(style);

		headerCell72.setCellValue("ADSC01");
		headerCell72.setCellStyle(style);

		headerCell73.setCellValue("ADSC02");
		headerCell73.setCellStyle(style);

		headerCell74.setCellValue("ADSC03");
		headerCell74.setCellStyle(style);

		headerCell75.setCellValue("ADSC04");
		headerCell75.setCellStyle(style);

		headerCell76.setCellValue("ADSC05");
		headerCell76.setCellStyle(style);

		headerCell77.setCellValue("ADSC06");
		headerCell77.setCellStyle(style);

		headerCell78.setCellValue("ADSC07");
		headerCell78.setCellStyle(style);

		headerCell79.setCellValue("ADSC08");
		headerCell79.setCellStyle(style);

		headerCell80.setCellValue("ADSC09");
		headerCell80.setCellStyle(style);

		headerCell81.setCellValue("ADSC10");
		headerCell81.setCellStyle(style);

		headerCell82.setCellValue("FOR_ATT_OF");
		headerCell82.setCellStyle(style);

		headerCell83.setCellValue("NETAMT");
		headerCell83.setCellStyle(style);

		headerCell84.setCellValue("BANKACCKEY");
		headerCell84.setCellStyle(style);

		headerCell85.setCellValue("IFSC");
		headerCell85.setCellStyle(style);

		headerCell86.setCellValue("BANKKEY");
		headerCell86.setCellStyle(style);

		headerCell87.setCellValue("BANKDESC");
		headerCell87.setCellStyle(style);

		headerCell88.setCellValue("FUND_AMOUNT");
		headerCell88.setCellStyle(style);

		headerCell89.setCellValue("BRANCHDESC");
		headerCell89.setCellStyle(style);

		headerCell90.setCellValue("BANKACCDSC");
		headerCell90.setCellStyle(style);

		headerCell91.setCellValue("REMITTYPE");
		headerCell91.setCellStyle(style);

		headerCell92.setCellValue("RECDATE");
		headerCell92.setCellStyle(style);

		headerCell93.setCellValue("AUTHCODE");
		headerCell93.setCellStyle(style);

		headerCell94.setCellValue("COLLAMT");
		headerCell94.setCellStyle(style);

		headerCell95.setCellValue("MONIES_DATE");
		headerCell95.setCellStyle(style);

		headerCell96.setCellValue("PTRNEFF");
		headerCell96.setCellStyle(style);

		headerCell97.setCellValue("DESCR");
		headerCell97.setCellStyle(style);

		headerCell98.setCellValue("REGISTER");
		headerCell98.setCellStyle(style);

		headerCell99.setCellValue("BRHDESC");
		headerCell99.setCellStyle(style);

		headerCell100.setCellValue("BANKCODE");
		headerCell100.setCellStyle(style);

		headerCell101.setCellValue("STATCODE");
		headerCell101.setCellStyle(style);

		headerCell102.setCellValue("AREACDEMV");
		headerCell102.setCellStyle(style);

		headerCell103.setCellValue("COWNNUM");
		headerCell103.setCellStyle(style);

		headerCell104.setCellValue("ASGNNUM");
		headerCell104.setCellStyle(style);

		headerCell105.setCellValue("BNYCLT");
		headerCell105.setCellStyle(style);

		headerCell106.setCellValue("PRMDETAILS");
		headerCell106.setCellStyle(style);

		headerCell107.setCellValue("MLRESIND");
		headerCell107.setCellStyle(style);

		headerCell108.setCellValue("CHDRSTCD_E");
		headerCell108.setCellStyle(style);

		headerCell109.setCellValue("NOTELINE01");
		headerCell109.setCellStyle(style);

		headerCell110.setCellValue("NOTELINE02");
		headerCell110.setCellStyle(style);

		headerCell111.setCellValue("NOTELINE03");
		headerCell111.setCellStyle(style);

		headerCell112.setCellValue("NOTELINE04");
		headerCell112.setCellStyle(style);

		headerCell113.setCellValue("NOTELINE05");
		headerCell113.setCellStyle(style);

		headerCell114.setCellValue("ZISOLNAME");
		headerCell114.setCellStyle(style);

		headerCell115.setCellValue("TDSTOT");
		headerCell115.setCellStyle(style);

		headerCell116.setCellValue("GROSS");
		headerCell116.setCellStyle(style);

		headerCell117.setCellValue("AGCLNTNUM");
		headerCell117.setCellStyle(style);

		headerCell118.setCellValue("ZMASTRCD");
		headerCell118.setCellStyle(style);

		headerCell119.setCellValue("LANNO");
		headerCell119.setCellStyle(style);

		headerCell120.setCellValue("FNDAMT");
		headerCell120.setCellStyle(style);

		headerCell121.setCellValue("BONUS_AMT");
		headerCell121.setCellStyle(style);

		headerCell122.setCellValue("SURRVAL");
		headerCell122.setCellStyle(style);

		headerCell123.setCellValue("STAXAMT");
		headerCell123.setCellStyle(style);

		headerCell124.setCellValue("GSVALUE");
		headerCell124.setCellStyle(style);

		headerCell125.setCellValue("TAXAMT");
		headerCell125.setCellStyle(style);

		headerCell126.setCellValue("HSURVAL");
		headerCell126.setCellStyle(style);

		headerCell127.setCellValue("CHGFLAG");
		headerCell127.setCellStyle(style);

		headerCell128.setCellValue("ZTRANVAL");
		headerCell128.setCellStyle(style);

		headerCell129.setCellValue("VALIDFLAG");
		headerCell129.setCellStyle(style);

		headerCell130.setCellValue("VIP");
		headerCell130.setCellStyle(style);

		headerCell131.setCellValue("LOANVALUE");
		headerCell131.setCellStyle(style);

		headerCell132.setCellValue("TDTOT");
		headerCell132.setCellStyle(style);

		headerCell133.setCellValue("ZFLAG");
		headerCell133.setCellStyle(style);

		headerCell134.setCellValue("FLAG");
		headerCell134.setCellStyle(style);

		headerCell135.setCellValue("PFLAG");
		headerCell135.setCellStyle(style);

		headerCell136.setCellValue("RECPTDT");
		headerCell136.setCellStyle(style);

		headerCell137.setCellValue("PAYTYPE");
		headerCell137.setCellStyle(style);

		headerCell138.setCellValue("ZORGAMT01");
		headerCell138.setCellStyle(style);

		headerCell139.setCellValue("ZORGAMT02");
		headerCell139.setCellStyle(style);

		headerCell140.setCellValue("ZORGAMT03");
		headerCell140.setCellStyle(style);

		headerCell141.setCellValue("ZORGAMT04");
		headerCell141.setCellStyle(style);

		headerCell142.setCellValue("ZORGAMT05");
		headerCell142.setCellStyle(style);

		headerCell143.setCellValue("ZORGAMT06");
		headerCell143.setCellStyle(style);

		headerCell144.setCellValue("ZORGAMT07");
		headerCell144.setCellStyle(style);

		headerCell145.setCellValue("ZORGAMT08");
		headerCell145.setCellStyle(style);

		headerCell146.setCellValue("ZORGAMT09");
		headerCell146.setCellStyle(style);

		headerCell147.setCellValue("SRCEBUS");
		headerCell147.setCellStyle(style);

		headerCell148.setCellValue("RTAXIDNUM");
		headerCell148.setCellStyle(style);

		headerCell149.setCellValue("GRUPNUM");
		headerCell149.setCellStyle(style);

		headerCell150.setCellValue("CLTTYPE");
		headerCell150.setCellStyle(style);

		headerCell151.setCellValue("ANNAMNT");
		headerCell151.setCellStyle(style);

		headerCell152.setCellValue("SUMINS");
		headerCell152.setCellStyle(style);

		headerCell153.setCellValue("ZRTOPUSUM");
		headerCell153.setCellStyle(style);

		headerCell154.setCellValue("OCCDATE");
		headerCell154.setCellStyle(style);

		headerCell155.setCellValue("BNFAMT");
		headerCell155.setCellStyle(style);

		headerCell156.setCellValue("RISK_CESS_DATE");
		headerCell156.setCellStyle(style);

		headerCell157.setCellValue("LINSNAME");
		headerCell157.setCellStyle(style);

		headerCell158.setCellValue("PYMT");
		headerCell158.setCellStyle(style);

		headerCell159.setCellValue("INSTPREM");
		headerCell159.setCellStyle(style);

		headerCell160.setCellValue("FLAGA");
		headerCell160.setCellStyle(style);

		headerCell161.setCellValue("ZSUBAMT01");
		headerCell161.setCellStyle(style);

		headerCell162.setCellValue("ZSUBAMT02");
		headerCell162.setCellStyle(style);

		headerCell163.setCellValue("ZSUBAMT03");
		headerCell163.setCellStyle(style);

		headerCell164.setCellValue("ZSUBAMT04");
		headerCell164.setCellStyle(style);

		headerCell165.setCellValue("ZSUBAMT05");
		headerCell165.setCellStyle(style);

		headerCell166.setCellValue("ZSUBAMT06");
		headerCell166.setCellStyle(style);

		headerCell167.setCellValue("ZSUBAMT07");
		headerCell167.setCellStyle(style);

		headerCell168.setCellValue("ZSUBAMT08");
		headerCell168.setCellStyle(style);

		headerCell169.setCellValue("ZSUBAMT09");
		headerCell169.setCellStyle(style);

		headerCell170.setCellValue("ZSUBAMT10");
		headerCell170.setCellStyle(style);

		headerCell171.setCellValue("REQNBCDE");
		headerCell171.setCellStyle(style);

		headerCell172.setCellValue("DISHNRCHG");
		headerCell172.setCellStyle(style);

		headerCell173.setCellValue("DISHRSUSP");
		headerCell173.setCellStyle(style);

		headerCell174.setCellValue("TRANDESC");
		headerCell174.setCellStyle(style);

		headerCell175.setCellValue("RDOCNUM");
		headerCell175.setCellStyle(style);

		headerCell176.setCellValue("ZUPIID");
		headerCell176.setCellStyle(style);

		headerCell177.setCellValue("CHQTYPE");
		headerCell177.setCellStyle(style);

		headerCell178.setCellValue("MBRNO");
		headerCell178.setCellStyle(style);

		headerCell179.setCellValue("DPNTNO");
		headerCell179.setCellStyle(style);

		headerCell180.setCellValue("JOBNO");
		headerCell180.setCellStyle(style);

		headerCell181.setCellValue("USER_PROFILE");
		headerCell181.setCellStyle(style);

		headerCell182.setCellValue("JOB_NAME");
		headerCell182.setCellStyle(style);

		headerCell183.setCellValue("DATIME");
		headerCell183.setCellStyle(style);

		headerCell184.setCellValue("Policy number");
		headerCell184.setCellStyle(style);

		headerCell185.setCellValue("Master code");
		headerCell185.setCellStyle(style);

		headerCell186.setCellValue("SUBSNUM");
		headerCell186.setCellStyle(style);

		List<GroupAsiaModel> transactionList = groupAsiaRepo.tOTGroupAsiaMonthFile(startdate, enddate);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell date = empDataRow.createCell(0);
			XSSFCell master1rsAc = empDataRow.createCell(1);
			XSSFCell aCTf = empDataRow.createCell(2);
			XSSFCell master1rsifsc = empDataRow.createCell(3);
			XSSFCell ifscTf = empDataRow.createCell(4);
			XSSFCell master1rsName = empDataRow.createCell(5);
			XSSFCell nameTf = empDataRow.createCell(6);
			XSSFCell bankStatus = empDataRow.createCell(7);
			XSSFCell bankRemark = empDataRow.createCell(8);
			XSSFCell ibankUploadTime = empDataRow.createCell(9);
			XSSFCell finalStatus = empDataRow.createCell(10);
			XSSFCell confirmationReceived = empDataRow.createCell(11);
			XSSFCell disbursalStatus = empDataRow.createCell(12);
			XSSFCell reqnno = empDataRow.createCell(13);
			XSSFCell utrn = empDataRow.createCell(14);
			XSSFCell paydate = empDataRow.createCell(15);
			XSSFCell authdate = empDataRow.createCell(16);
			XSSFCell clntnum = empDataRow.createCell(17);
			XSSFCell reqnno1 = empDataRow.createCell(18);
			XSSFCell cheqno = empDataRow.createCell(19);
			XSSFCell payamt = empDataRow.createCell(20);
			XSSFCell reqntype = empDataRow.createCell(21);
			XSSFCell chdrnum = empDataRow.createCell(22);
			XSSFCell ttmprcno = empDataRow.createCell(23);
			XSSFCell salutl = empDataRow.createCell(24);
			XSSFCell lgivname = empDataRow.createCell(25);
			XSSFCell lsurname = empDataRow.createCell(26);
			XSSFCell cltaddr01 = empDataRow.createCell(27);
			XSSFCell cltaddr02 = empDataRow.createCell(28);
			XSSFCell cltaddr03 = empDataRow.createCell(29);
			XSSFCell cltaddr04 = empDataRow.createCell(30);
			XSSFCell cltaddr05 = empDataRow.createCell(31);
			XSSFCell landmark = empDataRow.createCell(32);
			XSSFCell cltpcode = empDataRow.createCell(33);
			XSSFCell rmblphone = empDataRow.createCell(34);
			XSSFCell stdhome01 = empDataRow.createCell(35);
			XSSFCell stdhome02 = empDataRow.createCell(36);
			XSSFCell homeph01 = empDataRow.createCell(37);
            XSSFCell homeph02 = empDataRow.createCell(38);
			XSSFCell description = empDataRow.createCell(39);
			XSSFCell cnttype = empDataRow.createCell(40);
			XSSFCell ctypedes = empDataRow.createCell(41);
			XSSFCell agntnum = empDataRow.createCell(42);
			XSSFCell aggivname = empDataRow.createCell(43);
			XSSFCell agsurname = empDataRow.createCell(44);
			XSSFCell agntad01 = empDataRow.createCell(45);
			XSSFCell agntad02 = empDataRow.createCell(46);
			XSSFCell agntad03 = empDataRow.createCell(47);
			XSSFCell agntad05 = empDataRow.createCell(49);
			XSSFCell agntad04 = empDataRow.createCell(48);
			XSSFCell lndmark = empDataRow.createCell(50);
			XSSFCell pcode = empDataRow.createCell(51);
			XSSFCell grossprem = empDataRow.createCell(52);
			XSSFCell pmiscchg = empDataRow.createCell(53);
			XSSFCell sduty = empDataRow.createCell(54);
			XSSFCell asgnind = empDataRow.createCell(55);
			XSSFCell cpdate = empDataRow.createCell(56);
			XSSFCell sinstamt = empDataRow.createCell(57);
			XSSFCell aplnno = empDataRow.createCell(58);
			XSSFCell ptdate = empDataRow.createCell(59);

			XSSFCell splindic = empDataRow.createCell(60);
			XSSFCell mbnkref = empDataRow.createCell(61);
			XSSFCell rstaflag = empDataRow.createCell(62);
			XSSFCell rinternet = empDataRow.createCell(63);
			XSSFCell emailoff = empDataRow.createCell(64);
			XSSFCell agstdhom01 = empDataRow.createCell(65);
			XSSFCell agstdhom02 = empDataRow.createCell(66);
			XSSFCell aghomeph01 = empDataRow.createCell(67);
			XSSFCell aghomeph02 = empDataRow.createCell(68);
			XSSFCell agemailoff = empDataRow.createCell(69);
			XSSFCell pymtsurc = empDataRow.createCell(70);
			XSSFCell adsc01 = empDataRow.createCell(71);
			XSSFCell adsc02 = empDataRow.createCell(72);
			XSSFCell adsc03 = empDataRow.createCell(73);
			XSSFCell adsc04 = empDataRow.createCell(74);
			XSSFCell adsc05 = empDataRow.createCell(75);
			XSSFCell adsc06 = empDataRow.createCell(76);
			XSSFCell adsc07 = empDataRow.createCell(77);
			XSSFCell adsc08 = empDataRow.createCell(78);
			XSSFCell adsc09 = empDataRow.createCell(79);
			XSSFCell adsc10 = empDataRow.createCell(80);

			XSSFCell forAttOf = empDataRow.createCell(81);
			XSSFCell netamt = empDataRow.createCell(82);
			XSSFCell bankacckey = empDataRow.createCell(83);
			XSSFCell ifsc = empDataRow.createCell(84);
			XSSFCell bankkey = empDataRow.createCell(85);
			XSSFCell bankdesc = empDataRow.createCell(86);
			XSSFCell fundAmount = empDataRow.createCell(87);
			XSSFCell branchdesc = empDataRow.createCell(88);
			XSSFCell bankaccdsc = empDataRow.createCell(89);
			XSSFCell remittype = empDataRow.createCell(90);
			XSSFCell recdate = empDataRow.createCell(91);
			XSSFCell authcode = empDataRow.createCell(92);
			XSSFCell collamt = empDataRow.createCell(93);
			XSSFCell moniesDate = empDataRow.createCell(94);
			XSSFCell ptrneff = empDataRow.createCell(95);
			XSSFCell descr = empDataRow.createCell(96);
			XSSFCell register = empDataRow.createCell(97);
			XSSFCell brhdesc = empDataRow.createCell(98);
			XSSFCell bankcode = empDataRow.createCell(99);
			XSSFCell statcode = empDataRow.createCell(100);
			XSSFCell areacdemv = empDataRow.createCell(101);
			XSSFCell cownnum = empDataRow.createCell(102);
			XSSFCell asgnnum = empDataRow.createCell(103);
			XSSFCell bnyclt = empDataRow.createCell(104);
			XSSFCell prmdetails = empDataRow.createCell(105);
			XSSFCell mlresind = empDataRow.createCell(106);
			XSSFCell chdrstcde = empDataRow.createCell(107);
			XSSFCell noteline01 = empDataRow.createCell(108);
			XSSFCell noteline02 = empDataRow.createCell(109);
			XSSFCell noteline03 = empDataRow.createCell(110);
			XSSFCell noteline04 = empDataRow.createCell(111);
			XSSFCell noteline05 = empDataRow.createCell(112);
            XSSFCell zisolname = empDataRow.createCell(113);
			XSSFCell tdstot = empDataRow.createCell(114);
			XSSFCell gross = empDataRow.createCell(115);
			XSSFCell agclntnum = empDataRow.createCell(116);
			XSSFCell zmastrcd = empDataRow.createCell(117);
			XSSFCell lanno = empDataRow.createCell(118);
			XSSFCell fndamt = empDataRow.createCell(119);
			XSSFCell bonusAmt = empDataRow.createCell(120);
			XSSFCell surrval = empDataRow.createCell(121);
			XSSFCell staxamt = empDataRow.createCell(122);
			XSSFCell gsvalue = empDataRow.createCell(123);
			XSSFCell taxamt = empDataRow.createCell(124);
			XSSFCell hsurval = empDataRow.createCell(125);
           XSSFCell chgflag = empDataRow.createCell(126);
			XSSFCell ztranval = empDataRow.createCell(127);
			XSSFCell validflag = empDataRow.createCell(128);
			XSSFCell vip = empDataRow.createCell(129);
			XSSFCell loanvalue = empDataRow.createCell(130);
			XSSFCell tdtot = empDataRow.createCell(131);
			XSSFCell zflag = empDataRow.createCell(132);
			XSSFCell flag = empDataRow.createCell(133);
			XSSFCell pflag = empDataRow.createCell(134);
			XSSFCell recptdt = empDataRow.createCell(135);
			XSSFCell paytype = empDataRow.createCell(136);
			XSSFCell zorgamt01 = empDataRow.createCell(137);
			XSSFCell zorgamt02 = empDataRow.createCell(138);
			XSSFCell zorgamt03 = empDataRow.createCell(139);
			XSSFCell zorgamt04 = empDataRow.createCell(140);
			XSSFCell zorgamt05 = empDataRow.createCell(141);
			XSSFCell zorgamt06 = empDataRow.createCell(142);
			XSSFCell zorgamt07 = empDataRow.createCell(143);
			XSSFCell zorgamt08 = empDataRow.createCell(144);
			XSSFCell zorgamt09 = empDataRow.createCell(145);
            XSSFCell srcebus = empDataRow.createCell(146);
			XSSFCell rtaxidnum = empDataRow.createCell(147);
			XSSFCell grupnum = empDataRow.createCell(148);
            XSSFCell clttype = empDataRow.createCell(149);
            XSSFCell annamnt = empDataRow.createCell(150);
            XSSFCell sumins = empDataRow.createCell(151);
			XSSFCell zrtopusum = empDataRow.createCell(152);
			XSSFCell occdate = empDataRow.createCell(153);
			XSSFCell bnfamt = empDataRow.createCell(154);
			XSSFCell riskCessDate = empDataRow.createCell(155);
			XSSFCell linsname = empDataRow.createCell(156);
			XSSFCell pymt = empDataRow.createCell(157);
			XSSFCell instprem = empDataRow.createCell(158);
			XSSFCell flaga = empDataRow.createCell(159);
			XSSFCell zsubamt01 = empDataRow.createCell(160);
			XSSFCell zsubamt02 = empDataRow.createCell(161);
			XSSFCell zsubamt03 = empDataRow.createCell(162);
			XSSFCell zsubamt04 = empDataRow.createCell(163);
			XSSFCell zsubamt05 = empDataRow.createCell(164);
			XSSFCell zsubamt06 = empDataRow.createCell(165);
			XSSFCell zsubamt07 = empDataRow.createCell(166);
			XSSFCell zsubamt08 = empDataRow.createCell(167);
			XSSFCell zsubamt09 = empDataRow.createCell(168);
			XSSFCell zsubamt10 = empDataRow.createCell(169);
            XSSFCell reqnbcde = empDataRow.createCell(170);
			XSSFCell dishnrchg = empDataRow.createCell(171);
			XSSFCell dishrsusp = empDataRow.createCell(172);
			XSSFCell trandesc = empDataRow.createCell(173);
			XSSFCell rdocnum = empDataRow.createCell(174);
			XSSFCell zupiid = empDataRow.createCell(175);
			XSSFCell chqtype = empDataRow.createCell(176);
			XSSFCell mbrno = empDataRow.createCell(177);
			XSSFCell dpntno = empDataRow.createCell(178);
			XSSFCell jobno = empDataRow.createCell(179);
			XSSFCell userProfile = empDataRow.createCell(180);
			XSSFCell jobName = empDataRow.createCell(181);
			XSSFCell datime = empDataRow.createCell(182);
			XSSFCell policyNumber = empDataRow.createCell(183);
			XSSFCell masterCode = empDataRow.createCell(184);
			XSSFCell subsnum = empDataRow.createCell(185);

			date.setCellValue(transactionList.get(row - 1).getDate());
			master1rsAc.setCellValue(transactionList.get(row - 1).getCustomerName());
			aCTf.setCellValue(transactionList.get(row - 1).getPrn());
			master1rsifsc.setCellValue(transactionList.get(row - 1).getContractNo());
			ifscTf.setCellValue(transactionList.get(row - 1).getGrossAmount());
			master1rsName.setCellValue(transactionList.get(row - 1).getNetAmt());
			nameTf.setCellValue(transactionList.get(row - 1).getTdsAmt());
			bankStatus.setCellValue(transactionList.get(row - 1).getClientId());
			bankRemark.setCellValue(transactionList.get(row - 1).getReqnType());
			ibankUploadTime.setCellValue(transactionList.get(row - 1).getPaymentReason());
			finalStatus.setCellValue(transactionList.get(row - 1).getReqnbcde());
			confirmationReceived.setCellValue(transactionList.get(row - 1).getPayDate());
			disbursalStatus.setCellValue(transactionList.get(row - 1).getAuthDate());
			reqnno.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			utrn.setCellValue(transactionList.get(row - 1).getStatusDecision());
			paydate.setCellValue(transactionList.get(row - 1).getBankRejection());
			authdate.setCellValue(transactionList.get(row - 1).getProductCode());
			clntnum.setCellValue(transactionList.get(row - 1).getProductName());
			reqnno1.setCellValue(transactionList.get(row - 1).getUtrnNumber());
	        cheqno.setCellValue(transactionList.get(row - 1).getDescr());
			payamt.setCellValue(transactionList.get(row - 1).getAplnno());
			reqntype.setCellValue(transactionList.get(row - 1).getAgntnum());
			chdrnum.setCellValue(transactionList.get(row - 1).getStatcode());
			ttmprcno.setCellValue(transactionList.get(row - 1).getLanno());
			mbrno.setCellValue(transactionList.get(row - 1).getMbrno());
			salutl.setCellValue(transactionList.get(row - 1).getDpntno());
			lgivname.setCellValue(transactionList.get(row - 1).getFinalRemark());
			lsurname.setCellValue(transactionList.get(row - 1).getSpoolName());
			cltaddr01.setCellValue(transactionList.get(row - 1).getDate());
			cltaddr02.setCellValue(transactionList.get(row - 1).getCustomerName());
			cltaddr03.setCellValue(transactionList.get(row - 1).getPrn());
			cltaddr04.setCellValue(transactionList.get(row - 1).getContractNo());
			cltaddr05.setCellValue(transactionList.get(row - 1).getGrossAmount());
			landmark.setCellValue(transactionList.get(row - 1).getNetAmt());
			cltpcode.setCellValue(transactionList.get(row - 1).getTdsAmt());
			rmblphone.setCellValue(transactionList.get(row - 1).getClientId());
			stdhome01.setCellValue(transactionList.get(row - 1).getReqnType());
			stdhome02.setCellValue(transactionList.get(row - 1).getPaymentReason());
			homeph01.setCellValue(transactionList.get(row - 1).getReqnbcde());
			homeph02.setCellValue(transactionList.get(row - 1).getPayDate());
			description.setCellValue(transactionList.get(row - 1).getAuthDate());
			cnttype.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			ctypedes.setCellValue(transactionList.get(row - 1).getStatusDecision());
			agntnum.setCellValue(transactionList.get(row - 1).getBankRejection());
			aggivname.setCellValue(transactionList.get(row - 1).getProductCode());
			agsurname.setCellValue(transactionList.get(row - 1).getProductName());
			agntad01.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			agntad02.setCellValue(transactionList.get(row - 1).getDescr());
			agntad03.setCellValue(transactionList.get(row - 1).getAplnno());
			agntad04.setCellValue(transactionList.get(row - 1).getAgntnum());
			agntad05.setCellValue(transactionList.get(row - 1).getStatcode());
			lndmark.setCellValue(transactionList.get(row - 1).getLanno());
			pcode.setCellValue(transactionList.get(row - 1).getMbrno());
			grossprem.setCellValue(transactionList.get(row - 1).getDpntno());
			pmiscchg.setCellValue(transactionList.get(row - 1).getFinalRemark());
			sduty.setCellValue(transactionList.get(row - 1).getSpoolName());
			asgnind.setCellValue(transactionList.get(row - 1).getDate());
			cpdate.setCellValue(transactionList.get(row - 1).getCustomerName());
			sinstamt.setCellValue(transactionList.get(row - 1).getPrn());
			aplnno.setCellValue(transactionList.get(row - 1).getContractNo());
			ptdate.setCellValue(transactionList.get(row - 1).getGrossAmount());
			splindic.setCellValue(transactionList.get(row - 1).getNetAmt());
			mbnkref.setCellValue(transactionList.get(row - 1).getTdsAmt());
			rstaflag.setCellValue(transactionList.get(row - 1).getClientId());
			rinternet.setCellValue(transactionList.get(row - 1).getReqnType());
			emailoff.setCellValue(transactionList.get(row - 1).getPaymentReason());
			agstdhom01.setCellValue(transactionList.get(row - 1).getReqnbcde());
			agstdhom02.setCellValue(transactionList.get(row - 1).getPayDate());
			aghomeph01.setCellValue(transactionList.get(row - 1).getAuthDate());
			aghomeph02.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			agemailoff.setCellValue(transactionList.get(row - 1).getStatusDecision());
			pymtsurc.setCellValue(transactionList.get(row - 1).getBankRejection());
			adsc01.setCellValue(transactionList.get(row - 1).getProductCode());
			adsc02.setCellValue(transactionList.get(row - 1).getProductName());
			adsc03.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			adsc04.setCellValue(transactionList.get(row - 1).getDescr());
			adsc05.setCellValue(transactionList.get(row - 1).getAplnno());
			adsc06.setCellValue(transactionList.get(row - 1).getAgntnum());
			adsc07.setCellValue(transactionList.get(row - 1).getStatcode());
			adsc08.setCellValue(transactionList.get(row - 1).getLanno());
			adsc09.setCellValue(transactionList.get(row - 1).getMbrno());
			adsc10.setCellValue(transactionList.get(row - 1).getDpntno());
            forAttOf.setCellValue(transactionList.get(row - 1).getFinalRemark());
			netamt.setCellValue(transactionList.get(row - 1).getSpoolName());
			bankacckey.setCellValue(transactionList.get(row - 1).getDate());
			ifsc.setCellValue(transactionList.get(row - 1).getCustomerName());
			bankkey.setCellValue(transactionList.get(row - 1).getPrn());
			bankdesc.setCellValue(transactionList.get(row - 1).getContractNo());
			fundAmount.setCellValue(transactionList.get(row - 1).getGrossAmount());
			branchdesc.setCellValue(transactionList.get(row - 1).getNetAmt());
			bankaccdsc.setCellValue(transactionList.get(row - 1).getTdsAmt());
			remittype.setCellValue(transactionList.get(row - 1).getClientId());
			recdate.setCellValue(transactionList.get(row - 1).getReqnType());
			authcode.setCellValue(transactionList.get(row - 1).getPaymentReason());
			collamt.setCellValue(transactionList.get(row - 1).getReqnbcde());
			moniesDate.setCellValue(transactionList.get(row - 1).getPayDate());
			ptrneff.setCellValue(transactionList.get(row - 1).getAuthDate());
			descr.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			register.setCellValue(transactionList.get(row - 1).getStatusDecision());
			brhdesc.setCellValue(transactionList.get(row - 1).getBankRejection());
			bankcode.setCellValue(transactionList.get(row - 1).getProductCode());
			statcode.setCellValue(transactionList.get(row - 1).getProductName());
			areacdemv.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			cownnum.setCellValue(transactionList.get(row - 1).getDescr());
			asgnnum.setCellValue(transactionList.get(row - 1).getAplnno());
			bnyclt.setCellValue(transactionList.get(row - 1).getAgntnum());
			prmdetails.setCellValue(transactionList.get(row - 1).getStatcode());
			mlresind.setCellValue(transactionList.get(row - 1).getLanno());
			chdrstcde.setCellValue(transactionList.get(row - 1).getMbrno());
			noteline01.setCellValue(transactionList.get(row - 1).getDpntno());
			noteline02.setCellValue(transactionList.get(row - 1).getFinalRemark());
			noteline03.setCellValue(transactionList.get(row - 1).getSpoolName());
			noteline04.setCellValue(transactionList.get(row - 1).getDate());
			noteline05.setCellValue(transactionList.get(row - 1).getCustomerName());
			zisolname.setCellValue(transactionList.get(row - 1).getPrn());
			tdstot.setCellValue(transactionList.get(row - 1).getContractNo());
			gross.setCellValue(transactionList.get(row - 1).getGrossAmount());
			agclntnum.setCellValue(transactionList.get(row - 1).getNetAmt());
			zmastrcd.setCellValue(transactionList.get(row - 1).getTdsAmt());
			lanno.setCellValue(transactionList.get(row - 1).getClientId());
			fndamt.setCellValue(transactionList.get(row - 1).getReqnType());
			bonusAmt.setCellValue(transactionList.get(row - 1).getPaymentReason());
			surrval.setCellValue(transactionList.get(row - 1).getReqnbcde());
			staxamt.setCellValue(transactionList.get(row - 1).getPayDate());
			gsvalue.setCellValue(transactionList.get(row - 1).getAuthDate());
			taxamt.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			hsurval.setCellValue(transactionList.get(row - 1).getStatusDecision());
			chgflag.setCellValue(transactionList.get(row - 1).getBankRejection());
			ztranval.setCellValue(transactionList.get(row - 1).getProductCode());
			validflag.setCellValue(transactionList.get(row - 1).getProductName());
			vip.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			loanvalue.setCellValue(transactionList.get(row - 1).getDescr());
			tdtot.setCellValue(transactionList.get(row - 1).getAplnno());
			zflag.setCellValue(transactionList.get(row - 1).getAgntnum());
			flag.setCellValue(transactionList.get(row - 1).getStatcode());
			pflag.setCellValue(transactionList.get(row - 1).getLanno());
			recptdt.setCellValue(transactionList.get(row - 1).getMbrno());
			paytype.setCellValue(transactionList.get(row - 1).getDpntno());
			zorgamt01.setCellValue(transactionList.get(row - 1).getFinalRemark());
			zorgamt02.setCellValue(transactionList.get(row - 1).getSpoolName());
			zorgamt03.setCellValue(transactionList.get(row - 1).getDate());
			zorgamt04.setCellValue(transactionList.get(row - 1).getCustomerName());
			zorgamt05.setCellValue(transactionList.get(row - 1).getPrn());
			zorgamt06.setCellValue(transactionList.get(row - 1).getContractNo());
			zorgamt07.setCellValue(transactionList.get(row - 1).getGrossAmount());
			zorgamt08.setCellValue(transactionList.get(row - 1).getNetAmt());
			zorgamt09.setCellValue(transactionList.get(row - 1).getTdsAmt());
			srcebus.setCellValue(transactionList.get(row - 1).getClientId());
			rtaxidnum.setCellValue(transactionList.get(row - 1).getReqnType());
			grupnum.setCellValue(transactionList.get(row - 1).getPaymentReason());
			clttype.setCellValue(transactionList.get(row - 1).getReqnbcde());
			annamnt.setCellValue(transactionList.get(row - 1).getPayDate());
			sumins.setCellValue(transactionList.get(row - 1).getAuthDate());
			zrtopusum.setCellValue(transactionList.get(row - 1).getDisbursalDate());
			occdate.setCellValue(transactionList.get(row - 1).getStatusDecision());
			bnfamt.setCellValue(transactionList.get(row - 1).getBankRejection());
			riskCessDate.setCellValue(transactionList.get(row - 1).getProductCode());
			linsname.setCellValue(transactionList.get(row - 1).getProductName());
			pymt.setCellValue(transactionList.get(row - 1).getUtrnNumber());
			instprem.setCellValue(transactionList.get(row - 1).getDescr());
			flaga.setCellValue(transactionList.get(row - 1).getAplnno());
			zsubamt01.setCellValue(transactionList.get(row - 1).getAgntnum());
			zsubamt02.setCellValue(transactionList.get(row - 1).getStatcode());
			zsubamt03.setCellValue(transactionList.get(row - 1).getLanno());
			zsubamt04.setCellValue(transactionList.get(row - 1).getMbrno());
			zsubamt05.setCellValue(transactionList.get(row - 1).getDpntno());
			zsubamt06.setCellValue(transactionList.get(row - 1).getFinalRemark());
			zsubamt07.setCellValue(transactionList.get(row - 1).getSpoolName());
			zsubamt08.setCellValue(transactionList.get(row - 1).getAgntnum());
			zsubamt09.setCellValue(transactionList.get(row - 1).getStatcode());
			zsubamt10.setCellValue(transactionList.get(row - 1).getLanno());
			reqnbcde.setCellValue(transactionList.get(row - 1).getMbrno());
			dishnrchg.setCellValue(transactionList.get(row - 1).getDpntno());
			dishrsusp.setCellValue(transactionList.get(row - 1).getFinalRemark());
			trandesc.setCellValue(transactionList.get(row - 1).getSpoolName());
			rdocnum.setCellValue(transactionList.get(row - 1).getAgntnum());
			zupiid.setCellValue(transactionList.get(row - 1).getStatcode());
			chqtype.setCellValue(transactionList.get(row - 1).getLanno());
			mbrno.setCellValue(transactionList.get(row - 1).getMbrno());
			dpntno.setCellValue(transactionList.get(row - 1).getDpntno());
			jobno.setCellValue(transactionList.get(row - 1).getFinalRemark());
			userProfile.setCellValue(transactionList.get(row - 1).getSpoolName());
			jobName.setCellValue(transactionList.get(row - 1).getAgntnum());
			datime.setCellValue(transactionList.get(row - 1).getStatcode());
			policyNumber.setCellValue(transactionList.get(row - 1).getLanno());
			masterCode.setCellValue(transactionList.get(row - 1).getMbrno());
			subsnum.setCellValue(transactionList.get(row - 1).getDpntno());
			

			date.setCellStyle(style1);
			master1rsAc.setCellStyle(style1);
			aCTf.setCellStyle(style1);
			master1rsifsc.setCellStyle(style1);
			ifscTf.setCellStyle(style1);
			master1rsName.setCellStyle(style1);
			nameTf.setCellStyle(style1);
			bankStatus.setCellStyle(style1);
			bankRemark.setCellStyle(style1);
			ibankUploadTime.setCellStyle(style1);
			finalStatus.setCellStyle(style1);
			confirmationReceived.setCellStyle(style1);
			disbursalStatus.setCellStyle(style1);
			reqnno.setCellStyle(style1);
			utrn.setCellStyle(style1);
			paydate.setCellStyle(style1);
			authdate.setCellStyle(style1);
			clntnum.setCellStyle(style1);
			reqnno1.setCellStyle(style1);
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
			aplnno.setCellStyle(style1);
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
            forAttOf.setCellStyle(style1);
			netamt.setCellStyle(style1);
			bankacckey.setCellStyle(style1);
			ifsc.setCellStyle(style1);
			bankkey.setCellStyle(style1);
			bankdesc.setCellStyle(style1);
			fundAmount.setCellStyle(style1);
			branchdesc.setCellStyle(style1);
			bankaccdsc.setCellStyle(style1);
			remittype.setCellStyle(style1);
			recdate.setCellStyle(style1);
			authcode.setCellStyle(style1);
			collamt.setCellStyle(style1);
			moniesDate.setCellStyle(style1);
			ptrneff.setCellStyle(style1);
			descr.setCellStyle(style1);
			register.setCellStyle(style1);
			brhdesc.setCellStyle(style1);
			bankcode.setCellStyle(style1);
			statcode.setCellStyle(style1);
			cownnum.setCellStyle(style1);
			asgnnum.setCellStyle(style1);
			bnyclt.setCellStyle(style1);
			prmdetails.setCellStyle(style1);
			mlresind.setCellStyle(style1);
			chdrstcde.setCellStyle(style1);
			noteline01.setCellStyle(style1);
            noteline02.setCellStyle(style1);
			noteline03.setCellStyle(style1);
			noteline04.setCellStyle(style1);
			noteline05.setCellStyle(style1);
			zisolname.setCellStyle(style1);
			tdstot.setCellStyle(style1);
			gross.setCellStyle(style1);
			agclntnum.setCellStyle(style1);
			zmastrcd.setCellStyle(style1);
			lanno.setCellStyle(style1);
			fndamt.setCellStyle(style1);
			bonusAmt.setCellStyle(style1);
			surrval.setCellStyle(style1);
			staxamt.setCellStyle(style1);
			gsvalue.setCellStyle(style1);
			taxamt.setCellStyle(style1);
			hsurval.setCellStyle(style1);
			chgflag.setCellStyle(style1);
			ztranval.setCellStyle(style1);
			validflag.setCellStyle(style1);
			vip.setCellStyle(style1);
			loanvalue.setCellStyle(style1);
			tdtot.setCellStyle(style1);
			zflag.setCellStyle(style1);
			flag.setCellStyle(style1);
			pflag.setCellStyle(style1);
			recptdt.setCellStyle(style1);
            paytype.setCellStyle(style1);
			zorgamt01.setCellStyle(style1);
			zorgamt02.setCellStyle(style1);
			zorgamt03.setCellStyle(style1);
			zorgamt04.setCellStyle(style1);
			zorgamt05.setCellStyle(style1);
			zorgamt06.setCellStyle(style1);
			zorgamt07.setCellStyle(style1);
			zorgamt08.setCellStyle(style1);
			zorgamt09.setCellStyle(style1);
			srcebus.setCellStyle(style1);
			rtaxidnum.setCellStyle(style1);
			grupnum.setCellStyle(style1);
			clttype.setCellStyle(style1);
			annamnt.setCellStyle(style1);
			sumins.setCellStyle(style1);
			zrtopusum.setCellStyle(style1);
			occdate.setCellStyle(style1);
			bnfamt.setCellStyle(style1);
			riskCessDate.setCellStyle(style1);
			linsname.setCellStyle(style1);
			pymt.setCellStyle(style1);
			instprem.setCellStyle(style1);
			flaga.setCellStyle(style1);
			zsubamt01.setCellStyle(style1);
			zsubamt02.setCellStyle(style1);
			zsubamt03.setCellStyle(style1);
           zsubamt04.setCellStyle(style1);
			zsubamt05.setCellStyle(style1);
			zsubamt06.setCellStyle(style1);
			zsubamt07.setCellStyle(style1);
			zsubamt08.setCellStyle(style1);
			zsubamt09.setCellStyle(style1);
			zsubamt10.setCellStyle(style1);
			reqnbcde.setCellStyle(style1);
			dishnrchg.setCellStyle(style1);
			dishrsusp.setCellStyle(style1);
			trandesc.setCellStyle(style1);
			rdocnum.setCellStyle(style1);
			zupiid.setCellStyle(style1);
			chqtype.setCellStyle(style1);
			mbrno.setCellStyle(style1);
			dpntno.setCellStyle(style1);
			jobno.setCellStyle(style1);
			userProfile.setCellStyle(style1);
			jobName.setCellStyle(style1);
			datime.setCellStyle(style1);
			policyNumber.setCellStyle(style1);
			masterCode.setCellStyle(style1);
			subsnum.setCellStyle(style1);
			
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
