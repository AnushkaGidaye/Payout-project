package com.prodata.Payoutprocess.Disbursal;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.GroupAsiaService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class GroupAsiaGPAYPFSpoolController implements UploadProcessor {

	@Autowired
	GroupAsiaService groupAsiaService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {

			
			try {

				XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = workbook.getSheetAt(0);
				List<String> excelColums = new ArrayList<String>();
				XSSFRow headerRow = sheet.getRow(0);
				for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
					excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
				}

				List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
				for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

					XSSFRow row = sheet.getRow(rowIndx);

					Double paydate = row.getCell(0).getNumericCellValue();    
					Double authdate = row.getCell(1).getNumericCellValue();
					String clntnum = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
					String reqnno = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
					String cheqno = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
					Double payamt = row.getCell(5).getNumericCellValue();
					String reqntype = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
					String chdrnum = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
					String ttmprcno = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
					String salutl = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
					String lgivname = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
					String lsurname = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
					String cltaddr01 = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
					String cltaddr02 = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
					String cltaddr03 = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
					String cltaddr04 = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
					String cltaddr05 = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
					String landmark = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
					String cltpcode = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
					String rmblphone = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
					String stdhome01 = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
					String stdhome02 = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
					String homeph01 = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
					String homeph02 = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
					String description = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
					String cnttype = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
					String ctypedes = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
					String agntnum = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
					String aggivname = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
					String agsurname = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
					String agntad01 = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
					String agntad02 = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
					String agntad03 = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
					String agntad04 = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
					String agntad05 = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
					String lndmark = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
					String pcode = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
					Double grossprem = row.getCell(37).getNumericCellValue();
					Double pmiscchg = row.getCell(38).getNumericCellValue();
					Double sduty = row.getCell(39).getNumericCellValue();
					String asgnind = row.getCell(40) != null ? row.getCell(40).getStringCellValue() : "";
					Double  cpdate = row.getCell(41).getNumericCellValue();
					Double sinstamt = row.getCell(42).getNumericCellValue();
					String aplnno = row.getCell(43) != null ? row.getCell(43).getStringCellValue() : "";
					Double ptdate = row.getCell(44).getNumericCellValue();
					String splindic = row.getCell(45) != null ? row.getCell(45).getStringCellValue() : "";
					String mbnkref = row.getCell(46) != null ? row.getCell(46).getStringCellValue() : "";
					String rstaflag = row.getCell(47) != null ? row.getCell(47).getStringCellValue() : "";
					String rinternet = row.getCell(48) != null ? row.getCell(48).getStringCellValue() : "";
					String emailoff = row.getCell(49) != null ? row.getCell(49).getStringCellValue() : "";
					String agstdhom01 = row.getCell(50) != null ? row.getCell(50).getStringCellValue() : "";
					String agstdhom02 = row.getCell(51) != null ? row.getCell(51).getStringCellValue() : "";
					String agph01 = row.getCell(52).getRawValue();
					BigInteger aghomeph01 = "".equals(agph01) ||agph01==null? null : new BigInteger(agph01);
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
					String forAttOf = row.getCell(66) != null ? row.getCell(66).getStringCellValue() : "";
					Double netamt = row.getCell(67).getNumericCellValue();

//		            String na = row.getCell(67).getRawValue();
//		            BigInteger netamt = "".equals(na) ||na==null? null : new BigInteger(na);	
					String bankacckey = row.getCell(68) != null ? row.getCell(68).getStringCellValue() : "";
					String ifsc = row.getCell(69) != null ? row.getCell(69).getStringCellValue() : "";
					String bankkey = row.getCell(70) != null ? row.getCell(70).getStringCellValue() : "";
					String bankdesc = row.getCell(71) != null ? row.getCell(71).getStringCellValue() : "";
					Double fundAmount = row.getCell(72).getNumericCellValue();
					String branchdesc = row.getCell(73) != null ? row.getCell(73).getStringCellValue() : "";
					String bankaccdsc = row.getCell(74) != null ? row.getCell(74).getStringCellValue() : "";
					String remittype = row.getCell(75) != null ? row.getCell(75).getStringCellValue() : "";
					Double recdate = row.getCell(76).getNumericCellValue();
					String authcode = row.getCell(77) != null ? row.getCell(77).getStringCellValue() : "";
					Double collamt = row.getCell(78).getNumericCellValue();
					String md = row.getCell(79).getRawValue();
					BigInteger moniesDate = "".equals(md) ||md==null? null : new BigInteger(md);
					String ptrn = row.getCell(80).getRawValue();
					BigInteger ptrneff = "".equals(ptrn) ||ptrn==null? null : new BigInteger(ptrn);
					String descr = row.getCell(81) != null ? row.getCell(81).getStringCellValue() : "";
					String register = row.getCell(82) != null ? row.getCell(82).getStringCellValue() : "";
					String brhdesc = row.getCell(83) != null ? row.getCell(83).getStringCellValue() : "";
					String bankcode = row.getCell(84) != null ? row.getCell(84).getStringCellValue() : "";
					String statcode = row.getCell(85) != null ? row.getCell(85).getStringCellValue() : "";
					String areacdemv = row.getCell(86) != null ? row.getCell(86).getStringCellValue() : "";
					String cownnum = row.getCell(87) != null ? row.getCell(87).getStringCellValue() : "";
					String asgnnum = row.getCell(88) != null ? row.getCell(88).getStringCellValue() : "";
					String bnyclt = row.getCell(89) != null ? row.getCell(89).getStringCellValue() : "";
					String prmdetails = row.getCell(90) != null ? row.getCell(90).getStringCellValue() : "";
					String mlresind = row.getCell(91) != null ? row.getCell(91).getStringCellValue() : "";
					String chdrstcdE = row.getCell(92) != null ? row.getCell(92).getStringCellValue() : "";
					String noteline01 = row.getCell(93) != null ? row.getCell(93).getStringCellValue() : "";
					String noteline02 = row.getCell(94) != null ? row.getCell(94).getStringCellValue() : "";
					String noteline03 = row.getCell(95) != null ? row.getCell(95).getStringCellValue() : "";
					String noteline04 = row.getCell(96) != null ? row.getCell(96).getStringCellValue() : "";
					String noteline05 = row.getCell(97) != null ? row.getCell(97).getStringCellValue() : "";
					String zisolname = row.getCell(98) != null ? row.getCell(98).getStringCellValue() : "";
			        Double tdstot = row.getCell(99).getNumericCellValue();
			        Double gross = row.getCell(100).getNumericCellValue();

//					String gs= row.getCell(100).getRawValue();
//					BigInteger gross = "".equals(gs) ||gs==null? null : new BigInteger(gs);
					String agclntnum = row.getCell(101) != null ? row.getCell(101).getStringCellValue() : "";
					String zd= row.getCell(102).getRawValue();
					BigInteger zmastrcd = "".equals(zd) ||zd==null? null : new BigInteger(zd);
					String lanno = row.getCell(103) != null ? row.getCell(103).getStringCellValue() : "";
					Double fndamt = row.getCell(104).getNumericCellValue();
					Double bonusAmt = row.getCell(105).getNumericCellValue();
					Double surrval = row.getCell(106).getNumericCellValue();
					Double staxamt = row.getCell(107).getNumericCellValue();
					Double gsvalue = row.getCell(108).getNumericCellValue();

//					String gv= row.getCell(108).getRawValue();
//					BigInteger gsvalue = "".equals(gv) ||gv==null? null : new BigInteger(gv);
					Double taxamt = row.getCell(109).getNumericCellValue();
					Double hsurval = row.getCell(110).getNumericCellValue();

//					String hv= row.getCell(110).getRawValue();
//					BigInteger hsurval = "".equals(hv) ||hv==null? null : new BigInteger(hv);
					String chgflag = row.getCell(111) != null ? row.getCell(111).getStringCellValue() : "";
					Double ztranval = row.getCell(112).getNumericCellValue();
					String validflag = row.getCell(113) != null ? row.getCell(113).getStringCellValue() : "";
					String vip = row.getCell(114) != null ? row.getCell(114).getStringCellValue() : "";
					String lv= row.getCell(115).getRawValue();
					BigInteger loanvalue = "".equals(lv) ||lv==null? null : new BigInteger(lv);
					Double tdtot = row.getCell(116).getNumericCellValue();
					String zflag = row.getCell(117) != null ? row.getCell(117).getStringCellValue() : "";
					String flag = row.getCell(118) != null ? row.getCell(118).getStringCellValue() : "";
					String pflag = row.getCell(119) != null ? row.getCell(119).getStringCellValue() : "";
					String rd= row.getCell(120).getRawValue();
					BigInteger recptdt = "".equals(rd) ||rd==null? null : new BigInteger(rd);
					String paytype = row.getCell(121) != null ? row.getCell(121).getStringCellValue() : "";
				   Double zorgamt01 = row.getCell(122).getNumericCellValue();
					Double zorgamt02 = row.getCell(123).getNumericCellValue();
					Double zorgamt03 = row.getCell(124).getNumericCellValue();
					Double zorgamt04 = row.getCell(125).getNumericCellValue();
					Double zorgamt05 = row.getCell(126).getNumericCellValue();
					Double zorgamt06 = row.getCell(127).getNumericCellValue();
					Double zorgamt07 = row.getCell(128).getNumericCellValue();
					Double zorgamt08 = row.getCell(129).getNumericCellValue();
					Double zorgamt09 = row.getCell(130).getNumericCellValue();
                    String srcebus = row.getCell(131) != null ? row.getCell(131).getStringCellValue() : "";
					String rtaxidnum = row.getCell(132) != null ? row.getCell(132).getStringCellValue() : "";
					String grupnum = row.getCell(133) != null ? row.getCell(133).getStringCellValue() : "";
					String clnttype = row.getCell(134) != null ? row.getCell(134).getStringCellValue() : "";
					Double annamnt = row.getCell(135).getNumericCellValue();

//				    String at= row.getCell(135).getRawValue();
//					BigInteger annamnt = "".equals(at) ||at==null? null : new BigInteger(at);
                    String sum= row.getCell(136).getRawValue();
					BigInteger sumins = "".equals(sum) ||sum==null? null : new BigInteger(sum);
                    Double zrtopusum = row.getCell(137).getNumericCellValue();
					String od= row.getCell(138).getRawValue();
					BigInteger occdate = "".equals(od) ||od==null? null : new BigInteger(od);
					Double bnfamt = row.getCell(139).getNumericCellValue();
			        String rcd= row.getCell(140).getRawValue();
					BigInteger riskCessDate = "".equals(rcd) ||rcd==null? null : new BigInteger(rcd);
					String ln= row.getCell(141).getRawValue();
					BigInteger linsname = "".equals(ln) ||ln==null? null : new BigInteger(ln);
					Double pymt = row.getCell(142).getNumericCellValue();
					String ip= row.getCell(143).getRawValue();
					BigInteger instprem = "".equals(ip) ||ip==null? null : new BigInteger(ip);
			        String fla= row.getCell(144).getRawValue();
					BigInteger flaga = "".equals(fla) ||fla==null? null : new BigInteger(fla);
			        Double zsubamt01 = row.getCell(145).getNumericCellValue();
					Double zsubamt02 = row.getCell(146).getNumericCellValue();
					Double zsubamt03 = row.getCell(147).getNumericCellValue();
					Double zsubamt04 = row.getCell(148).getNumericCellValue();
					Double zsubamt05 = row.getCell(149).getNumericCellValue();
					Double zsubamt06 = row.getCell(150).getNumericCellValue();
					Double zsubamt07 = row.getCell(151).getNumericCellValue();
					Double zsubamt08 = row.getCell(152).getNumericCellValue();
					Double zsubamt09 = row.getCell(153).getNumericCellValue();
					Double zsubamt10 = row.getCell(154).getNumericCellValue();
	                String reqnbcde = row.getCell(155) != null ? row.getCell(155).getStringCellValue() : "";
				    Double dishnrchg = row.getCell(156).getNumericCellValue();
					Double dishrsusp = row.getCell(157).getNumericCellValue();
					String trandesc = row.getCell(158) != null ? row.getCell(158).getStringCellValue() : "";
					String rdocnum = row.getCell(159) != null ? row.getCell(159).getStringCellValue() : "";
					String zupiid = row.getCell(160) != null ? row.getCell(160).getStringCellValue() : "";
					String chqtype = row.getCell(161) != null ? row.getCell(161).getStringCellValue() : "";
					String mbrno = row.getCell(162) != null ? row.getCell(162).getStringCellValue() : "";
					String dpntno = row.getCell(163)!= null ? row.getCell(162).getStringCellValue() : "";
					Double jobno = row.getCell(164).getNumericCellValue();
					String userprofile = row.getCell(165) != null ? row.getCell(165).getStringCellValue() : "";
					String jobname = row.getCell(166) != null ? row.getCell(166).getStringCellValue() : "";
					String datime = row.getCell(167) != null ? row.getCell(167).getStringCellValue() : "";
//					String policyNo = row.getCell(168) != null ? row.getCell(168).getStringCellValue() : "";
					
					groupAsiaService.insertspool(paydate, authdate, clntnum, reqnno, cheqno, payamt, reqntype, chdrnum,
							ttmprcno, salutl, lgivname, lsurname, cltaddr01, cltaddr02, cltaddr03, cltaddr04, cltaddr05,
							landmark, cltpcode, rmblphone, stdhome01, stdhome02, homeph01, homeph02, description,
							cnttype, ctypedes, agntnum, aggivname, agsurname, agntad01, agntad02, agntad03, agntad04,
							agntad05, lndmark, pcode, grossprem, pmiscchg, sduty, asgnind, cpdate, sinstamt, aplnno,
							ptdate, splindic, mbnkref, rstaflag, rinternet, emailoff, agstdhom01, agstdhom02,
							aghomeph01, aghomeph02, agemailoff, pymtsurc, adsc01, adsc02, adsc03, adsc04, adsc05,
							adsc06, adsc07, adsc08, adsc09, adsc10, forAttOf, netamt, bankacckey, ifsc, bankkey,
							bankdesc, fundAmount, branchdesc, bankaccdsc, remittype, recdate, authcode, collamt,
							moniesDate, ptrneff, descr, register, brhdesc, bankcode, statcode, areacdemv, cownnum,
							asgnnum, bnyclt, prmdetails, mlresind, chdrstcdE, noteline01, noteline02, noteline03,
							noteline04, noteline05, zisolname, tdstot, gross, agclntnum, zmastrcd, lanno, fndamt,
							bonusAmt, surrval, staxamt, gsvalue, taxamt, hsurval, chgflag, ztranval, validflag, vip,
							loanvalue, tdtot, zflag, flag, pflag, recptdt, paytype, zorgamt01, zorgamt02, zorgamt03,
							zorgamt04, zorgamt05, zorgamt06, zorgamt07, zorgamt08, zorgamt09, srcebus,
							rtaxidnum, grupnum, clnttype, annamnt, sumins, zrtopusum, occdate, bnfamt, riskCessDate,
							linsname, pymt, instprem, flaga, zsubamt01, zsubamt02, zsubamt03, zsubamt04, zsubamt05,
							zsubamt06, zsubamt07, zsubamt08, zsubamt09, zsubamt10, reqnbcde, dishnrchg, dishrsusp,
							trandesc, rdocnum, zupiid, chqtype, mbrno, dpntno, jobno, userprofile, jobname, datime,
//							policyNo,
							paramList);


				}

				groupAsiaService.insertspool(paramList, s);
			}

		catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "sucessspool";
	}

}
