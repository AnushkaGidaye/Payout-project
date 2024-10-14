package com.prodata.Payoutprocess.Controller;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.PBService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class PBDisbursalSpool implements UploadProcessor {

	@Autowired
	PBService pbService;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();

				String seqNo = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String payDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String authDate = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String clntNum = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String reqnNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String cheqNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String payAmt = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String reqnType = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String chdrNum = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String ttmPrcNo = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String salutL = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String lGivName = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String lSurName = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String cltAddr01 = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String cltAddr02 = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String cltAddr03 = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String cltAddr04 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String cltAddr05 = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String landmark = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String cltPCode = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String rMblPhone = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String stdHome01 = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String stdHome02 = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String homePh01 = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String homePh02 = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String description = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String cntType = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String cTypeDes = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String agntNum = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String agGivName = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String agSurName = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String agntAd01 = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String agntAd02 = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String agntAd03 = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String agntAd04 = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String agntAd05 = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String lndMark = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String pCode = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String grossPrem = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String pMiscChg = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String sDuty = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String asgnInd = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String cpDate = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String sInstAmt = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				String ptDate = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String splIndic = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();
				String mBnkRef = row.getCell(46) == null ? "" : row.getCell(46).getStringCellValue();
				String rStaFlag = row.getCell(47) == null ? "" : row.getCell(47).getStringCellValue();
				String rInternet = row.getCell(48) == null ? "" : row.getCell(48).getStringCellValue();
				String emailOff = row.getCell(49) == null ? "" : row.getCell(49).getStringCellValue();
				String agStdHome01 = row.getCell(50) == null ? "" : row.getCell(50).getStringCellValue();
				String agStdHome02 = row.getCell(51) == null ? "" : row.getCell(51).getStringCellValue();
				String agHomePh01 = row.getCell(52) == null ? "" : row.getCell(52).getStringCellValue();
				String agHomePh02 = row.getCell(53) == null ? "" : row.getCell(53).getStringCellValue();
				String agEmailOff = row.getCell(54) == null ? "" : row.getCell(54).getStringCellValue();
				String pymtSurc = row.getCell(55) == null ? "" : row.getCell(55).getStringCellValue();
				String adsc01 = row.getCell(56) == null ? "" : row.getCell(56).getStringCellValue();
				String adsc02 = row.getCell(57) == null ? "" : row.getCell(57).getStringCellValue();
				String adsc03 = row.getCell(58) == null ? "" : row.getCell(58).getStringCellValue();
				String adsc04 = row.getCell(59) == null ? "" : row.getCell(59).getStringCellValue();
				String adsc05 = row.getCell(60) == null ? "" : row.getCell(60).getStringCellValue();
				String adsc06 = row.getCell(61) == null ? "" : row.getCell(61).getStringCellValue();
				String adsc07 = row.getCell(62) == null ? "" : row.getCell(62).getStringCellValue();
				String adsc08 = row.getCell(63) == null ? "" : row.getCell(63).getStringCellValue();
				String adsc09 = row.getCell(64) == null ? "" : row.getCell(64).getStringCellValue();
				String adsc10 = row.getCell(65) == null ? "" : row.getCell(65).getStringCellValue();
				String forAttOf = row.getCell(66) == null ? "" : row.getCell(66).getStringCellValue();
				String netAmt = row.getCell(67) == null ? "" : row.getCell(67).getStringCellValue();
				String bankAccKey = row.getCell(68) == null ? "" : row.getCell(68).getStringCellValue();
				String bankDesc = row.getCell(69) == null ? "" : row.getCell(69).getStringCellValue();
				String bankKey = row.getCell(70) == null ? "" : row.getCell(70).getStringCellValue();
				String ifsc = row.getCell(71) == null ? "" : row.getCell(71).getStringCellValue();
				String branchDesc = row.getCell(72) == null ? "" : row.getCell(72).getStringCellValue();
				String bankAccDsc = row.getCell(73) == null ? "" : row.getCell(73).getStringCellValue();
				String remitType = row.getCell(74) == null ? "" : row.getCell(74).getStringCellValue();
				String recDate = row.getCell(75) == null ? "" : row.getCell(75).getStringCellValue();
				String authCode = row.getCell(76) == null ? "" : row.getCell(76).getStringCellValue();
				String collAmt = row.getCell(77) == null ? "" : row.getCell(77).getStringCellValue();
				String fundAmount = row.getCell(78) == null ? "" : row.getCell(78).getStringCellValue();
				String moniesDate = row.getCell(79) == null ? "" : row.getCell(79).getStringCellValue();
				String ptrnEff = row.getCell(80) == null ? "" : row.getCell(80).getStringCellValue();
				String descr = row.getCell(81) == null ? "" : row.getCell(81).getStringCellValue();
				String register = row.getCell(82) == null ? "" : row.getCell(82).getStringCellValue();
				String brhDesc = row.getCell(83) == null ? "" : row.getCell(83).getStringCellValue();
				String bankCode = row.getCell(84) == null ? "" : row.getCell(84).getStringCellValue();
				String areaCdeMv = row.getCell(85) == null ? "" : row.getCell(85).getStringCellValue();
				String statCode = row.getCell(86) == null ? "" : row.getCell(86).getStringCellValue();
				String cOwnNum = row.getCell(87) == null ? "" : row.getCell(87).getStringCellValue();
				String asgnNum = row.getCell(88) == null ? "" : row.getCell(88).getStringCellValue();
				String bnyClt = row.getCell(89) == null ? "" : row.getCell(89).getStringCellValue();
				String prmDetails = row.getCell(90) == null ? "" : row.getCell(90).getStringCellValue();
				String mlResInd = row.getCell(91) == null ? "" : row.getCell(91).getStringCellValue();
				String chdrStcdE = row.getCell(92) == null ? "" : row.getCell(92).getStringCellValue();
				String noteLine01 = row.getCell(93) == null ? "" : row.getCell(93).getStringCellValue();
				String noteLine02 = row.getCell(94) == null ? "" : row.getCell(94).getStringCellValue();
				String noteLine03 = row.getCell(95) == null ? "" : row.getCell(95).getStringCellValue();
				String noteLine04 = row.getCell(96) == null ? "" : row.getCell(96).getStringCellValue();
				String noteLine05 = row.getCell(97) == null ? "" : row.getCell(97).getStringCellValue();
				String zIsolName = row.getCell(98) == null ? "" : row.getCell(98).getStringCellValue();
				String createdBy = row.getCell(99) == null ? "" : row.getCell(99).getStringCellValue();
				String createdOn = row.getCell(100) == null ? "" : row.getCell(100).getStringCellValue();
				String modifiedBy = row.getCell(101) == null ? "" : row.getCell(101).getStringCellValue();
				String modifiedOn = row.getCell(102) == null ? "" : row.getCell(102).getStringCellValue();
				String autoCheckStatus = row.getCell(103) == null ? "" : row.getCell(103).getStringCellValue();
				String samplingStatus = row.getCell(104) == null ? "" : row.getCell(104).getStringCellValue();
				String errorDetails = row.getCell(105) == null ? "" : row.getCell(105).getStringCellValue();
				String samplingUserRemarks = row.getCell(106) == null ? "" : row.getCell(106).getStringCellValue();
				String finalUserRemarks = row.getCell(107) == null ? "" : row.getCell(107).getStringCellValue();
				String samplingErrorDetails = row.getCell(108) == null ? "" : row.getCell(108).getStringCellValue();
				String flag1 = row.getCell(109) == null ? "" : row.getCell(109).getStringCellValue();
				String chequeNo = row.getCell(110) == null ? "" : row.getCell(110).getStringCellValue();
				String tdsTot = row.getCell(111) == null ? "" : row.getCell(111).getStringCellValue();
				String gross = row.getCell(112) == null ? "" : row.getCell(112).getStringCellValue();
				String totalFundValue = row.getCell(113) == null ? "" : row.getCell(113).getStringCellValue();
				String bonusAmount = row.getCell(114) == null ? "" : row.getCell(114).getStringCellValue();
				String surrenderCharge = row.getCell(115) == null ? "" : row.getCell(115).getStringCellValue();
				String serviceTax = row.getCell(116) == null ? "" : row.getCell(116).getStringCellValue();
				String surrenderValue = row.getCell(117) == null ? "" : row.getCell(117).getStringCellValue();
				String taxDeducted = row.getCell(118) == null ? "" : row.getCell(118).getStringCellValue();
				String surrenderValuePaid = row.getCell(119) == null ? "" : row.getCell(119).getStringCellValue();
				String tofFlag = row.getCell(120) == null ? "" : row.getCell(120).getStringCellValue();
				String tofValue = row.getCell(121) == null ? "" : row.getCell(121).getStringCellValue();
				String validFlag = row.getCell(122) == null ? "" : row.getCell(122).getStringCellValue();
				String vip = row.getCell(123) == null ? "" : row.getCell(123).getStringCellValue();
				String custIndicator = row.getCell(124) == null ? "" : row.getCell(124).getStringCellValue();
				String accntBalLnLo = row.getCell(125) == null ? "" : row.getCell(125).getStringCellValue();
				String accntBalLpTr = row.getCell(126) == null ? "" : row.getCell(126).getStringCellValue();
				String mwMwpTagging = row.getCell(127) == null ? "" : row.getCell(127).getStringCellValue();
				String emTagging = row.getCell(128) == null ? "" : row.getCell(128).getStringCellValue();
				String kTagging = row.getCell(129) == null ? "" : row.getCell(129).getStringCellValue();
				String maxRecDate = row.getCell(130) == null ? "" : row.getCell(130).getStringCellValue();
				String payType = row.getCell(131) == null ? "" : row.getCell(131).getStringCellValue();
				String accntBalLpS = row.getCell(132) == null ? "" : row.getCell(132).getStringCellValue();
				String accntBalLcAp = row.getCell(133) == null ? "" : row.getCell(133).getStringCellValue();
				String accntBalLcCw = row.getCell(134) == null ? "" : row.getCell(134).getStringCellValue();
				String accntBalLcOn = row.getCell(135) == null ? "" : row.getCell(135).getStringCellValue();
				String accntBalLeBr = row.getCell(136) == null ? "" : row.getCell(136).getStringCellValue();
				String accntBalLnLa = row.getCell(137) == null ? "" : row.getCell(137).getStringCellValue();
				String accntBalLpEo = row.getCell(138) == null ? "" : row.getCell(138).getStringCellValue();
				String accntBalLpFr = row.getCell(139) == null ? "" : row.getCell(139).getStringCellValue();
				String accntBalLpPs = row.getCell(140) == null ? "" : row.getCell(140).getStringCellValue();
				String sob = row.getCell(141) == null ? "" : row.getCell(141).getStringCellValue();
				String panNumber = row.getCell(142) == null ? "" : row.getCell(142).getStringCellValue();
				String panFlag = row.getCell(143) == null ? "" : row.getCell(143).getStringCellValue();
				String proposerClientType = row.getCell(144) == null ? "" : row.getCell(144).getStringCellValue();
				String proposerClientId = row.getCell(145) == null ? "" : row.getCell(145).getStringCellValue();
				String annualBasePremium = row.getCell(146) == null ? "" : row.getCell(146).getStringCellValue();
				String sumAssured = row.getCell(147) == null ? "" : row.getCell(147).getStringCellValue();
				String topupSumAssured = row.getCell(148) == null ? "" : row.getCell(148).getStringCellValue();
				String rcd = row.getCell(149) == null ? "" : row.getCell(149).getStringCellValue();
				String productCode = row.getCell(150) == null ? "" : row.getCell(150).getStringCellValue();
				String elcBenefit = row.getCell(151) == null ? "" : row.getCell(151).getStringCellValue();
				String elcValidTillDate = row.getCell(152) == null ? "" : row.getCell(152).getStringCellValue();
				String elcNameOfLifeAssured = row.getCell(153) == null ? "" : row.getCell(153).getStringCellValue();
				String totalPaymentReceived = row.getCell(154) == null ? "" : row.getCell(154).getStringCellValue();
				String totalPremium = row.getCell(155) == null ? "" : row.getCell(155).getStringCellValue();
				String lpTrFlag = row.getCell(156) == null ? "" : row.getCell(156).getStringCellValue();
				String accntBalLeRb = row.getCell(157) == null ? "" : row.getCell(157).getStringCellValue();
				String accntBalLcAy = row.getCell(158) == null ? "" : row.getCell(158).getStringCellValue();
				String accntBalLcAz = row.getCell(159) == null ? "" : row.getCell(159).getStringCellValue();
				String accntBalLpPl = row.getCell(160) == null ? "" : row.getCell(160).getStringCellValue();
				String accntBalLeHa = row.getCell(161) == null ? "" : row.getCell(161).getStringCellValue();
				String accntBalLcPc = row.getCell(162) == null ? "" : row.getCell(162).getStringCellValue();
				String accntBalLpHc = row.getCell(163) == null ? "" : row.getCell(163).getStringCellValue();
				String accntBalLpDc = row.getCell(164) == null ? "" : row.getCell(164).getStringCellValue();
				String accntBalLeBd = row.getCell(165) == null ? "" : row.getCell(165).getStringCellValue();
				String accntBalLpMu = row.getCell(166) == null ? "" : row.getCell(166).getStringCellValue();
				String reqNbCde = row.getCell(167) == null ? "" : row.getCell(167).getStringCellValue();
				String dependentNo = row.getCell(168) == null ? "" : row.getCell(168).getStringCellValue();
				String memberNo = row.getCell(169) == null ? "" : row.getCell(169).getStringCellValue();
				String policyAdminSystem = row.getCell(170) == null ? "" : row.getCell(170).getStringCellValue();

				pbService.insertPbDisbursalPool(seqNo, payDate, authDate, clntNum, reqnNo, cheqNo, payAmt, reqnType,
						chdrNum, ttmPrcNo, salutL, lGivName, lSurName, cltAddr01, cltAddr02, cltAddr03, cltAddr04,
						cltAddr05, landmark, cltPCode, rMblPhone, stdHome01, stdHome02, homePh01, homePh02, description,
						cntType, cTypeDes, agntNum, agGivName, agSurName, agntAd01, agntAd02, agntAd03, agntAd04,
						agntAd05, lndMark, pCode, grossPrem, pMiscChg, sDuty, asgnInd, cpDate, sInstAmt, ptDate,
						splIndic, mBnkRef, rStaFlag, rInternet, emailOff, agStdHome01, agStdHome02, agHomePh01,
						agHomePh02, agEmailOff, pymtSurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07,
						adsc08, adsc09, adsc10, forAttOf, netAmt, bankAccKey, bankDesc, bankKey, ifsc, branchDesc,
						bankAccDsc, remitType, recDate, authCode, collAmt, fundAmount, moniesDate, ptrnEff, descr,
						register, brhDesc, bankCode, areaCdeMv, statCode, cOwnNum, asgnNum, bnyClt, prmDetails,
						mlResInd, chdrStcdE, noteLine01, noteLine02, noteLine03, noteLine04, noteLine05, zIsolName,
						createdBy, createdOn, modifiedBy, modifiedOn, autoCheckStatus, samplingStatus, errorDetails,
						samplingUserRemarks, finalUserRemarks, samplingErrorDetails, flag1, chequeNo, tdsTot, gross,
						totalFundValue, bonusAmount, surrenderCharge, serviceTax, surrenderValue, taxDeducted,
						surrenderValuePaid, tofFlag, tofValue, validFlag, vip, custIndicator, accntBalLnLo,
						accntBalLpTr, mwMwpTagging, emTagging, kTagging, maxRecDate, payType, accntBalLpS, accntBalLcAp,
						accntBalLcCw, accntBalLcOn, accntBalLeBr, accntBalLnLa, accntBalLpEo, accntBalLpFr,
						accntBalLpPs, sob, panNumber, panFlag, proposerClientType, proposerClientId, annualBasePremium,
						sumAssured, topupSumAssured, rcd, productCode, elcBenefit, elcValidTillDate,
						elcNameOfLifeAssured, totalPaymentReceived, totalPremium, lpTrFlag, accntBalLeRb, accntBalLcAy,
						accntBalLcAz, accntBalLpPl, accntBalLeHa, accntBalLcPc, accntBalLpHc, accntBalLpDc,
						accntBalLeBd, accntBalLpMu, reqNbCde, dependentNo, memberNo, policyAdminSystem, paramList);

			}

			pbService.insertPbDisbursalPool(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Spoolsucess";
	}

}
