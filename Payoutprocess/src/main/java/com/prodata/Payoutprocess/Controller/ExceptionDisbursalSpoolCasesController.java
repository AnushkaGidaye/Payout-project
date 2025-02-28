package com.prodata.Payoutprocess.Controller;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.repo.ExceptionAssigneeMWPARepo;
import com.prodata.Payoutprocess.repo.impl.ExceptionAllRepoimpl;
import com.prodata.Payoutprocess.repo.impl.ExceptionAssigneeRepoImpl;

@Service
public class ExceptionDisbursalSpoolCasesController implements ExceptionAssigneeMWPARepo {

	@Autowired
	ExceptionAssigneeRepoImpl exceptionAssigneeRepoImpl;

	@Autowired
	ExceptionAllRepoimpl exceptionAllRepoimpl;

	@Override
	public String fileUpload(File file, HttpSession s) {
		try {

//				if(file.getName().endsWith("xls")) {
//					
//				} else {
//					
//				}
			XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream(file));
			// HSSFWorkbook workbooks = new HSSFWorkbook(new FileInputStream(file));

			for (int sheetIndx = 0; sheetIndx < workbook.getNumberOfSheets(); sheetIndx++) {
				XSSFSheet sheet = workbook.getSheetAt(sheetIndx);

				// HSSFSheet sheets = workbooks.getSheetAt(sheetIndx);

				List<String> excelColums = new ArrayList<String>();
				XSSFRow headerRow = sheet.getRow(0);

				// HSSFRow headerRows = sheets.getRow(0);

				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
				}

				// if (!validateHeader(excelColums)) {
				// return "failed";
				// }

				//System.out.println("inn----------fileupload  " + sheetIndx);

				List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
				for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

					XSSFRow row = sheet.getRow(rowIndx);

					// HSSFRow row1 = sheets.getRow(rowIndx);

					String seqno = row.getCell(0) != null ? row.getCell(0).getStringCellValue() : "";
					String paydate = row.getCell(1) != null ? row.getCell(1).getStringCellValue() : "";
					String authdate = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String clntnum = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String reqnno = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					String cheqno = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
					String payamt = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String reqntype = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String chdrnum = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String ttmprcno = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String salutl = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String lgivname = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String lsurname = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String cltaddr01 = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String cltaddr02 = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String cltaddr03 = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String cltaddr04 = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String cltaddr05 = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String landmark = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String cltpcode = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String rmblphone = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String stdhome01 = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String stdhome02 = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String homeph01 = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String homeph02 = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String description = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String cnttype = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String ctypedes = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String agntnum = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String aggivname = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String agsurname = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
					String agntad01 = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
					String agntad02 = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
					String agntad03 = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
					String agntad04 = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
					String agntad05 = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
					String lndmark = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
					String pcode = row.getCell(37) != null ? row.getCell(37).getStringCellValue() : "";
					String grossprem = row.getCell(38) != null ? row.getCell(38).getStringCellValue() : "";
					String pmiscchg = row.getCell(39) != null ? row.getCell(39).getStringCellValue() : "";
					String sduty = row.getCell(40) != null ? row.getCell(40).getStringCellValue() : "";
					String asgnind = row.getCell(41) != null ? row.getCell(41).getStringCellValue() : "";
					String cpdate = row.getCell(42) != null ? row.getCell(42).getStringCellValue() : "";
					String sinstamt = row.getCell(43) != null ? row.getCell(43).getStringCellValue() : "";
					String ptdate = row.getCell(44) != null ? row.getCell(44).getStringCellValue() : "";
					String splindic = row.getCell(45) != null ? row.getCell(45).getStringCellValue() : "";
					String mbnkref = row.getCell(46) != null ? row.getCell(46).getStringCellValue() : "";
					String rstaflag = row.getCell(47) != null ? row.getCell(47).getStringCellValue() : "";
					String rinternet = row.getCell(48) != null ? row.getCell(48).getStringCellValue() : "";
					String emailoff = row.getCell(49) != null ? row.getCell(49).getStringCellValue() : "";
					String agstdhom01 = row.getCell(50) != null ? row.getCell(50).getStringCellValue() : "";
					String agstdhom02 = row.getCell(51) != null ? row.getCell(51).getStringCellValue() : "";
					String aghomeph01 = row.getCell(52) != null ? row.getCell(52).getStringCellValue() : "";
					String aghomeph02 = row.getCell(53) != null ? row.getCell(53).getStringCellValue() : "";
					String agemailoff = row.getCell(54) != null ? row.getCell(54).getStringCellValue() : "";
					String pymtsurc = row.getCell(55) != null ? row.getCell(55).getStringCellValue() : "";
					String adsc01 = row.getCell(56) != null ? row.getCell(56).getStringCellValue() : "";
					String adsc02 = row.getCell(57) != null ? row.getCell(57).getStringCellValue() : "";
					String adsc03 = row.getCell(58) != null ? row.getCell(58).getStringCellValue() : "";
					String adsc04 = row.getCell(59) != null ? row.getCell(59).getStringCellValue() : "";
					String adsc05 = row.getCell(60) != null ? row.getCell(60).getStringCellValue() : "";
					String adsc06 = row.getCell(61) != null ? row.getCell(61).getStringCellValue() : "";
					String adsc07 = row.getCell(62) != null ? row.getCell(62).getStringCellValue() : "";
					String adsc08 = row.getCell(63) != null ? row.getCell(63).getStringCellValue() : "";
					String adsc09 = row.getCell(64) != null ? row.getCell(64).getStringCellValue() : "";
					String adsc10 = row.getCell(65) != null ? row.getCell(65).getStringCellValue() : "";
					String forattof = row.getCell(66) != null ? row.getCell(66).getStringCellValue() : "";
					String netamt = row.getCell(67) != null ? row.getCell(67).getStringCellValue() : "";
					String bankacckey = row.getCell(68) != null ? row.getCell(68).getStringCellValue() : "";
					String bankdesc = row.getCell(69) != null ? row.getCell(69).getStringCellValue() : "";
					String bankkey = row.getCell(70) != null ? row.getCell(70).getStringCellValue() : "";
					String ifsc = row.getCell(71) != null ? row.getCell(71).getStringCellValue() : "";
					String branchdesc = row.getCell(72) != null ? row.getCell(72).getStringCellValue() : "";
					String bankaccdsc = row.getCell(73) != null ? row.getCell(73).getStringCellValue() : "";
					String remittype = row.getCell(74) != null ? row.getCell(74).getStringCellValue() : "";
					String recdate = row.getCell(75) != null ? row.getCell(75).getStringCellValue() : "";
					String authcode = row.getCell(76) != null ? row.getCell(76).getStringCellValue() : "";
					String collamt = row.getCell(77) != null ? row.getCell(77).getStringCellValue() : "";
					String fundamount = row.getCell(78) != null ? row.getCell(78).getStringCellValue() : "";
					String moniesdate = row.getCell(79) != null ? row.getCell(79).getStringCellValue() : "";
					String ptrneff = row.getCell(80) != null ? row.getCell(80).getStringCellValue() : "";
					String descr = row.getCell(81) != null ? row.getCell(81).getStringCellValue() : "";
					String register = row.getCell(82) != null ? row.getCell(82).getStringCellValue() : "";
					String brhdesc = row.getCell(83) != null ? row.getCell(83).getStringCellValue() : "";
					String bankcode = row.getCell(84) != null ? row.getCell(84).getStringCellValue() : "";
					String areacdemv = row.getCell(85) != null ? row.getCell(85).getStringCellValue() : "";
					String statcode = row.getCell(86) != null ? row.getCell(86).getStringCellValue() : "";
					String cownnum = row.getCell(87) != null ? row.getCell(87).getStringCellValue() : "";
					String asgnnum = row.getCell(88) != null ? row.getCell(88).getStringCellValue() : "";
					String bnyclt = row.getCell(89) != null ? row.getCell(89).getStringCellValue() : "";
					String prmdetails = row.getCell(90) != null ? row.getCell(90).getStringCellValue() : "";
					String mlresind = row.getCell(91) != null ? row.getCell(91).getStringCellValue() : "";
					String chdrstcde = row.getCell(92) != null ? row.getCell(92).getStringCellValue() : "";
					String noteline01 = row.getCell(93) != null ? row.getCell(93).getStringCellValue() : "";
					String noteline02 = row.getCell(94) != null ? row.getCell(94).getStringCellValue() : "";
					String noteline03 = row.getCell(95) != null ? row.getCell(95).getStringCellValue() : "";
					String noteline04 = row.getCell(96) != null ? row.getCell(96).getStringCellValue() : "";
					String noteline05 = row.getCell(97) != null ? row.getCell(97).getStringCellValue() : "";
					String zisolname = row.getCell(98) != null ? row.getCell(98).getStringCellValue() : "";
					String createdby = row.getCell(99) != null ? row.getCell(99).getStringCellValue() : "";
					String createdon = row.getCell(100) != null ? row.getCell(100).getStringCellValue() : "";
					String modifiedby = row.getCell(101) != null ? row.getCell(101).getStringCellValue() : "";
					String modifiedon = row.getCell(102) != null ? row.getCell(102).getStringCellValue() : "";
					String autocheckstatus = row.getCell(103) != null ? row.getCell(103).getStringCellValue() : "";
					String samplingstatus = row.getCell(104) != null ? row.getCell(104).getStringCellValue() : "";
					String errordetails = row.getCell(105) != null ? row.getCell(105).getStringCellValue() : "";
					String samplinguserremarks = row.getCell(106) != null ? row.getCell(106).getStringCellValue() : "";
					String finaluserremarks = row.getCell(107) != null ? row.getCell(107).getStringCellValue() : "";
					String samplingerrordetails = row.getCell(108) != null ? row.getCell(108).getStringCellValue() : "";
					String flag1 = row.getCell(109) != null ? row.getCell(109).getStringCellValue() : "";
					String chequeno = row.getCell(110) != null ? row.getCell(110).getStringCellValue() : "";
					String tdstot = row.getCell(111) != null ? row.getCell(111).getStringCellValue() : "";
					String gross = row.getCell(112) != null ? row.getCell(112).getStringCellValue() : "";
					String totalfundvalue = row.getCell(113) != null ? row.getCell(113).getStringCellValue() : "";
					String bonusamount = row.getCell(114) != null ? row.getCell(114).getStringCellValue() : "";
					String surrendercharge = row.getCell(115) != null ? row.getCell(115).getStringCellValue() : "";
					String servicetax = row.getCell(116) != null ? row.getCell(116).getStringCellValue() : "";
					String surrendervalue = row.getCell(117) != null ? row.getCell(117).getStringCellValue() : "";
					String taxdeducted = row.getCell(118) != null ? row.getCell(118).getStringCellValue() : "";
					String surrendervaluepaid = row.getCell(119) != null ? row.getCell(119).getStringCellValue() : "";
					String tofflag = row.getCell(120) != null ? row.getCell(120).getStringCellValue() : "";
					String tofvalue = row.getCell(121) != null ? row.getCell(121).getStringCellValue() : "";
					String validflag = row.getCell(122) != null ? row.getCell(122).getStringCellValue() : "";
					String vip = row.getCell(123) != null ? row.getCell(123).getStringCellValue() : "";
					String custindicator = row.getCell(124) != null ? row.getCell(124).getStringCellValue() : "";
					String accntballnlo = row.getCell(125) != null ? row.getCell(125).getStringCellValue() : "";
					String accntballptr = row.getCell(126) != null ? row.getCell(126).getStringCellValue() : "";
					String mwmwptagging = row.getCell(127) != null ? row.getCell(127).getStringCellValue() : "";
					String emtagging = row.getCell(128) != null ? row.getCell(128).getStringCellValue() : "";
					String ktagging = row.getCell(129) != null ? row.getCell(129).getStringCellValue() : "";
					String maxrecdate = row.getCell(130) != null ? row.getCell(130).getStringCellValue() : "";
					String paytype = row.getCell(131) != null ? row.getCell(131).getStringCellValue() : "";
					String accntballps = row.getCell(132) != null ? row.getCell(132).getStringCellValue() : "";
					String accntballcap = row.getCell(133) != null ? row.getCell(133).getStringCellValue() : "";
					String accntballccw = row.getCell(134) != null ? row.getCell(134).getStringCellValue() : "";
					String accntballcon = row.getCell(135) != null ? row.getCell(135).getStringCellValue() : "";
					String accntballebr = row.getCell(136) != null ? row.getCell(136).getStringCellValue() : "";
					String accntballnla = row.getCell(137) != null ? row.getCell(137).getStringCellValue() : "";
					String accntballpeo = row.getCell(138) != null ? row.getCell(138).getStringCellValue() : "";
					String accntballpfr = row.getCell(139) != null ? row.getCell(139).getStringCellValue() : "";
					String accntballpps = row.getCell(140) != null ? row.getCell(140).getStringCellValue() : "";
					String sob = row.getCell(141) != null ? row.getCell(141).getStringCellValue() : "";
					String pannumber = row.getCell(142) != null ? row.getCell(142).getStringCellValue() : "";
					String panflag = row.getCell(143) != null ? row.getCell(143).getStringCellValue() : "";
					String proposerclienttype = row.getCell(144) != null ? row.getCell(144).getStringCellValue() : "";
					String proposerclientid = row.getCell(145) != null ? row.getCell(145).getStringCellValue() : "";
					String annualbasepremium = row.getCell(146) != null ? row.getCell(146).getStringCellValue() : "";
					String sumassured = row.getCell(147) != null ? row.getCell(147).getStringCellValue() : "";
					String topupsumassured = row.getCell(148) != null ? row.getCell(148).getStringCellValue() : "";
					String rcd = row.getCell(149) != null ? row.getCell(149).getStringCellValue() : "";
					String productcode = row.getCell(150) != null ? row.getCell(150).getStringCellValue() : "";
					String elcbenefit = row.getCell(151) != null ? row.getCell(151).getStringCellValue() : "";
					String elcvalidtilldate = row.getCell(152) != null ? row.getCell(152).getStringCellValue() : "";
					String elcnameoflifeassured = row.getCell(153) != null ? row.getCell(153).getStringCellValue() : "";
					String totalpaymentreceived = row.getCell(154) != null ? row.getCell(154).getStringCellValue() : "";
					String totalpremium = row.getCell(155) != null ? row.getCell(155).getStringCellValue() : "";
					String lptrflag = row.getCell(156) != null ? row.getCell(156).getStringCellValue() : "";
					String accntballerb = row.getCell(157) != null ? row.getCell(157).getStringCellValue() : "";
					String accntballcay = row.getCell(158) != null ? row.getCell(158).getStringCellValue() : "";
					String accntballcaz = row.getCell(159) != null ? row.getCell(159).getStringCellValue() : "";
					String accntballppl = row.getCell(160) != null ? row.getCell(160).getStringCellValue() : "";
					String accntballeha = row.getCell(161) != null ? row.getCell(161).getStringCellValue() : "";
					String accntballcpc = row.getCell(162) != null ? row.getCell(162).getStringCellValue() : "";
					String accntballphc = row.getCell(163) != null ? row.getCell(163).getStringCellValue() : "";
					String accntballpdc = row.getCell(164) != null ? row.getCell(164).getStringCellValue() : "";
					String accntballebd = row.getCell(165) != null ? row.getCell(165).getStringCellValue() : "";
					String accntballpmu = row.getCell(166) != null ? row.getCell(166).getStringCellValue() : "";
					String reqnbcde = row.getCell(167) != null ? row.getCell(167).getStringCellValue() : "";
					String flag = row.getCell(168) != null ? row.getCell(168).getStringCellValue() : "";
					String count = row.getCell(169) != null ? row.getCell(169).getStringCellValue() : "";
					String benename = row.getCell(170) != null ? row.getCell(170).getStringCellValue() : "";
					String spool = row.getCell(171) != null ? row.getCell(171).getStringCellValue() : "";
					String date = row.getCell(172) != null ? row.getCell(172).getStringCellValue() : "";

					// Note: Please note that the above code assumes the presence of the required
					// methods and variables. Make sure you have defined them appropriately in your
					// code.

					// Create a DataObject object and populate it with the values
					exceptionAssigneeRepoImpl.uplElectornicDisbursalSpoolCases(seqno, paydate, authdate, clntnum,
							reqnno, cheqno, payamt, reqntype, chdrnum, ttmprcno, salutl, lgivname, lsurname, cltaddr01,
							cltaddr02, cltaddr03, cltaddr04, cltaddr05, landmark, cltpcode, rmblphone, stdhome01,
							stdhome02, homeph01, homeph02, description, cnttype, ctypedes, agntnum, aggivname,
							agsurname, agntad01, agntad02, agntad03, agntad04, agntad05, lndmark, pcode, grossprem,
							pmiscchg, sduty, asgnind, cpdate, sinstamt, ptdate, splindic, mbnkref, rstaflag, rinternet,
							emailoff, agstdhom01, agstdhom02, aghomeph01, aghomeph02, agemailoff, pymtsurc, adsc01,
							adsc02, adsc03, adsc04, adsc05, adsc06, adsc07, adsc08, adsc09, adsc10, forattof, netamt,
							bankacckey, bankdesc, bankkey, ifsc, branchdesc, bankaccdsc, remittype, recdate, authcode,
							collamt, fundamount, moniesdate, ptrneff, descr, register, brhdesc, bankcode, areacdemv,
							statcode, cownnum, asgnnum, bnyclt, prmdetails, mlresind, chdrstcde, noteline01, noteline02,
							noteline03, noteline04, noteline05, zisolname, createdby, createdon, modifiedby, modifiedon,
							autocheckstatus, samplingstatus, errordetails, samplinguserremarks, finaluserremarks,
							samplingerrordetails, flag1, chequeno, tdstot, gross, totalfundvalue, bonusamount,
							surrendercharge, servicetax, surrendervalue, taxdeducted, surrendervaluepaid, tofflag,
							tofvalue, validflag, vip, custindicator, accntballnlo, accntballptr, mwmwptagging,
							emtagging, ktagging, maxrecdate, paytype, accntballps, accntballcap, accntballccw,
							accntballcon, accntballebr, accntballnla, accntballpeo, accntballpfr, accntballpps, sob,
							pannumber, panflag, proposerclienttype, proposerclientid, annualbasepremium, sumassured,
							topupsumassured, rcd, productcode, elcbenefit, elcvalidtilldate, elcnameoflifeassured,
							totalpaymentreceived, totalpremium, lptrflag, accntballerb, accntballcay, accntballcaz,
							accntballppl, accntballeha, accntballcpc, accntballphc, accntballpdc, accntballebd,
							accntballpmu, reqnbcde, flag, count, benename, spool, date, paramList);

				}

				exceptionAllRepoimpl.upl_DisbursalSpoolCasesFile(paramList, s);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessDisbursalSpool";
	}
}
