package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.electroniDisbursalImpl.ElectroniDisbursalUploadFiles;
import com.prodata.Payoutprocess.electroniDisbursalImpl.UplDisbursalSpoolCasesFile;
@Service
public class ElePaymentDataFileUpload implements UploadProcessor {

	@Autowired
	FreelookUploadService freelookUploadService;
	
	@Autowired
	JdbcTemplate jdbctemplate;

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

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				
				String payDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String authDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String clntNum = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String reqnNo = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String cheqNo = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String payAmt = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String reqnType = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String chdrNum = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ttmprcNo = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String salutl = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String lGivName = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String lSurName = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String cltAddr01 = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String cltAddr02 = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String cltAddr03 = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String cltAddr04 = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String cltAddr05 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String landmark = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String cltPCode = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String rmblPhone = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String stdHome01 = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String stdHome02 = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String homePh01 = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String homePh02 = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String description = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String cntType = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String cTypeDes = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String agntNum = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String agGivName = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String agSurName = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String agntAd01 = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String agntAd02 = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String agntAd03 = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String agntAd04 = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String agntAd05 = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String lndMark = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String pCode = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String grossPrem = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String pMiscChg = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String sDuty = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String asgnInd = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String cpDate = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String sInstAmt = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String ptDate = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				String splIndic = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String mBnkRef = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();
 				String rStaFlag = row.getCell(46) == null ? "" : row.getCell(46).getStringCellValue();
				String rInternet = row.getCell(47) == null ? "" : row.getCell(47).getStringCellValue();
				String emailOff = row.getCell(48) == null ? "" : row.getCell(48).getStringCellValue();
				String agStdHom01 = row.getCell(49) == null ? "" : row.getCell(49).getStringCellValue();
				String agStdHom02 = row.getCell(50) == null ? "" : row.getCell(50).getStringCellValue();
				String agHomePh01 = row.getCell(51) == null ? "" : row.getCell(51).getStringCellValue();
				String agHomePh02 = row.getCell(52) == null ? "" : row.getCell(52).getStringCellValue();
				String agEmailOff = row.getCell(53) == null ? "" : row.getCell(53).getStringCellValue();
				String pymtSurc = row.getCell(54) == null ? "" : row.getCell(54).getStringCellValue();
				String adsc01 = row.getCell(55) == null ? "" : row.getCell(55).getStringCellValue();
				String adsc02 = row.getCell(56) == null ? "" : row.getCell(56).getStringCellValue();
				String adsc03 = row.getCell(57) == null ? "" : row.getCell(57).getStringCellValue();
				String adsc04 = row.getCell(58) == null ? "" : row.getCell(58).getStringCellValue();
				String adsc05 = row.getCell(59) == null ? "" : row.getCell(59).getStringCellValue();
				String adsc06 = row.getCell(60) == null ? "" : row.getCell(60).getStringCellValue();
				String adsc07 = row.getCell(61) == null ? "" : row.getCell(61).getStringCellValue();
				String adsc08 = row.getCell(62) == null ? "" : row.getCell(62).getStringCellValue();
				String adsc09 = row.getCell(63) == null ? "" : row.getCell(63).getStringCellValue();
				String adsc10 = row.getCell(64) == null ? "" : row.getCell(64).getStringCellValue();
				String forAttOf = row.getCell(65) == null ? "" : row.getCell(65).getStringCellValue();
				String netAmt = row.getCell(66) == null ? "" : row.getCell(66).getStringCellValue();
				String bankAccKey = row.getCell(67) == null ? "" : row.getCell(67).getStringCellValue();
				String ifsc = row.getCell(68) == null ? "" : row.getCell(68).getStringCellValue();
				String bankKey = row.getCell(69) == null ? "" : row.getCell(69).getStringCellValue();
				String bankDesc = row.getCell(70) == null ? "" : row.getCell(70).getStringCellValue();
				String branchDesc = row.getCell(71) == null ? "" : row.getCell(71).getStringCellValue();
				String bankAccDsc = row.getCell(72) == null ? "" : row.getCell(72).getStringCellValue();
				String remitType = row.getCell(73) == null ? "" : row.getCell(73).getStringCellValue();
				String recDate = row.getCell(74) == null ? "" : row.getCell(74).getStringCellValue();
				String authCode = row.getCell(75) == null ? "" : row.getCell(75).getStringCellValue();
				String collAmt = row.getCell(76) == null ? "" : row.getCell(76).getStringCellValue();
				String statCode = row.getCell(77) == null ? "" : row.getCell(77).getStringCellValue();
				String cOwnNum = row.getCell(78) == null ? "" : row.getCell(78).getStringCellValue();
				String asgnNum = row.getCell(79) == null ? "" : row.getCell(79).getStringCellValue();
				String bnyClt = row.getCell(80) == null ? "" : row.getCell(80).getStringCellValue();
				String prmDetails = row.getCell(81) == null ? "" : row.getCell(81).getStringCellValue();
				String mlResInd = row.getCell(82) == null ? "" : row.getCell(82).getStringCellValue();
				String chdrStcdE = row.getCell(83) == null ? "" : row.getCell(83).getStringCellValue();
				String noteLine01 = row.getCell(84) == null ? "" : row.getCell(84).getStringCellValue();
				String noteLine02 = row.getCell(85) == null ? "" : row.getCell(85).getStringCellValue();
				String noteLine03 = row.getCell(86) == null ? "" : row.getCell(86).getStringCellValue();
				String noteLine04 = row.getCell(87) == null ? "" : row.getCell(87).getStringCellValue();
				String noteLine05 = row.getCell(88) == null ? "" : row.getCell(88).getStringCellValue();
				String zIsolName = row.getCell(89) == null ? "" : row.getCell(89).getStringCellValue();
				String descr = row.getCell(90) == null ? "" : row.getCell(90).getStringCellValue();
				String tdsTot = row.getCell(91) == null ? "" : row.getCell(91).getStringCellValue();
				String gross = row.getCell(92) == null ? "" : row.getCell(92).getStringCellValue();
				String agClntNum = row.getCell(93) == null ? "" : row.getCell(93).getStringCellValue();
				String zMastrCd = row.getCell(94) == null ? "" : row.getCell(94).getStringCellValue();

				freelookUploadService.insertElePaymentData(payDate, authDate, clntNum, reqnNo, cheqNo, payAmt, reqnType, chdrNum, 
						ttmprcNo, salutl, lGivName, lSurName, cltAddr01, cltAddr02, cltAddr03, cltAddr04, cltAddr05, landmark, cltPCode, 
					    rmblPhone, stdHome01, stdHome02, homePh01, homePh02, description, cntType, cTypeDes, agntNum, agGivName, agSurName, 
					    agntAd01, agntAd02, agntAd03, agntAd04, agntAd05, lndMark, pCode, grossPrem, pMiscChg, sDuty, asgnInd, cpDate, 
					    sInstAmt, ptDate, splIndic, mBnkRef, rStaFlag, rInternet, emailOff, agStdHom01, agStdHom02, agHomePh01, agHomePh02, 
					    agEmailOff, pymtSurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07, adsc08, adsc09, adsc10, forAttOf, 
					    netAmt, bankAccKey, ifsc, bankKey, bankDesc, branchDesc, bankAccDsc, remitType, recDate, authCode, collAmt, 
					    statCode, cOwnNum, asgnNum, bnyClt, prmDetails, mlResInd, chdrStcdE, noteLine01, noteLine02, noteLine03, 
					    noteLine04, noteLine05, zIsolName, descr, tdsTot, gross, agClntNum, zMastrCd,paramList);
			}

			freelookUploadService.insertElePaymentData(paramList, s);
			
 
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Elesucess";
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
