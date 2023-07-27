package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NameValidationChequeUpload implements UploadProcessor {

	@Autowired
	BoUploadService Bouploadservice;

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
				String payDate = row.getCell(0).getStringCellValue().equals("null") ? ""
						: row.getCell(0).getStringCellValue();
				String authDate = row.getCell(1).getStringCellValue().equals("null") ? ""
						: row.getCell(1).getStringCellValue();
		
			

				String clntNum = row.getCell(2) != null ? row.getCell(2).getStringCellValue() : "";
				String reqnNo = row.getCell(3) != null ? row.getCell(3).getStringCellValue() : "";
				String cheqNo = row.getCell(4) != null ? row.getCell(4).getStringCellValue() : "";
				String payAmt = row.getCell(5) != null ? row.getCell(5).getStringCellValue() : "";
				String reqnType = row.getCell(6) != null ? row.getCell(6).getStringCellValue() : "";
				String chdrNum = row.getCell(7) != null ? row.getCell(7).getStringCellValue() : "";
				String ttmprcNo = row.getCell(8) != null ? row.getCell(8).getStringCellValue() : "";
				String salutl = row.getCell(9) != null ? row.getCell(9).getStringCellValue() : "";
				String lgivName = row.getCell(10) != null ? row.getCell(10).getStringCellValue() : "";
				String lSurname = row.getCell(11) != null ? row.getCell(11).getStringCellValue() : "";
				String cltAddr01 = row.getCell(12) != null ? row.getCell(12).getStringCellValue() : "";
				String cltAddr02 = row.getCell(13) != null ? row.getCell(13).getStringCellValue() : "";
				String cltAddr03 = row.getCell(14) != null ? row.getCell(14).getStringCellValue() : "";
				String cltAddr04 = row.getCell(15) != null ? row.getCell(15).getStringCellValue() : "";
				String cltAddr05 = row.getCell(16) != null ? row.getCell(16).getStringCellValue() : "";
				String landmark = row.getCell(17) != null ? row.getCell(17).getStringCellValue() : "";
				String cltPcode = row.getCell(18) != null ? row.getCell(18).getStringCellValue() : "";
				String rmblPhone = row.getCell(19) != null ? row.getCell(19).getStringCellValue() : "";
				String stdHome01 = row.getCell(20) != null ? row.getCell(20).getStringCellValue() : "";
				String stdHome02 = row.getCell(21) != null ? row.getCell(21).getStringCellValue() : "";
				String homePh01 = row.getCell(22) != null ? row.getCell(22).getStringCellValue() : "";
				String homePh02 = row.getCell(23) != null ? row.getCell(23).getStringCellValue() : "";
				String description = row.getCell(24) != null ? row.getCell(24).getStringCellValue() : "";
				String cntType = row.getCell(25) != null ? row.getCell(25).getStringCellValue() : "";
				String cTypeDes = row.getCell(26) != null ? row.getCell(26).getStringCellValue() : "";
				String agntNum = row.getCell(27) != null ? row.getCell(27).getStringCellValue() : "";
				String agGivName = row.getCell(28) != null ? row.getCell(28).getStringCellValue() : "";
				String agSurname = row.getCell(29) != null ? row.getCell(29).getStringCellValue() : "";
				
				
				
				
				String agntAd01 = row.getCell(30) != null ? row.getCell(30).getStringCellValue() : "";
				String agntAd02 = row.getCell(31) != null ? row.getCell(31).getStringCellValue() : "";
				String agntAd03 = row.getCell(32) != null ? row.getCell(32).getStringCellValue() : "";
				String agntAd04 = row.getCell(33) != null ? row.getCell(33).getStringCellValue() : "";
				String agntAd05 = row.getCell(34) != null ? row.getCell(34).getStringCellValue() : "";
				String agntLandmark = row.getCell(35) != null ? row.getCell(35).getStringCellValue() : "";
				String agntPcode = row.getCell(36) != null ? row.getCell(36).getStringCellValue() : "";
				String grossPrem = row.getCell(37) != null ? row.getCell(37).getStringCellValue() : "";
				String pMiscChg = row.getCell(38) != null ? row.getCell(38).getStringCellValue() : "";
				String sduty = row.getCell(39) != null ? row.getCell(39).getStringCellValue() : "";
				String tASGNIND = row.getCell(40) != null ? row.getCell(40).getStringCellValue() : "";
				String tCPDATE = row.getCell(41) != null ? row.getCell(41).getStringCellValue() : "";
				String tSINSTAMT = row.getCell(42) != null ? row.getCell(42).getStringCellValue() : "";
				String tPTDATE = row.getCell(43) != null ? row.getCell(43).getStringCellValue() : "";
				String tSPLINDIC = row.getCell(44) != null ? row.getCell(44).getStringCellValue() : "";
				String tMBNKREF = row.getCell(45) != null ? row.getCell(45).getStringCellValue() : "";
				String tRSTAFLAG = row.getCell(46) != null ? row.getCell(46).getStringCellValue() : "";
				String tRINTERNET = row.getCell(47) != null ? row.getCell(47).getStringCellValue() : "";
				String tEMAILOFF = row.getCell(48) != null ? row.getCell(48).getStringCellValue() : "";
				String tAGSTDHOM01 = row.getCell(49) != null ? row.getCell(49).getStringCellValue() : "";
				String tAGSTDHOM02 = row.getCell(50) != null ? row.getCell(50).getStringCellValue() : "";
				String tAGHOMEPH01 = row.getCell(51) != null ? row.getCell(51).getStringCellValue() : "";
				String tAGHOMEPH02 = row.getCell(52) != null ? row.getCell(52).getStringCellValue() : "";
				String tAGEMAILOFF = row.getCell(53) != null ? row.getCell(53).getStringCellValue() : "";
				String tPYMTSURC = row.getCell(54) != null ? row.getCell(54).getStringCellValue() : "";
				String tADSC01 = row.getCell(55) != null ? row.getCell(55).getStringCellValue() : "";
				String tADSC02 = row.getCell(56) != null ? row.getCell(56).getStringCellValue() : "";
				String tADSC03 = row.getCell(57) != null ? row.getCell(57).getStringCellValue() : "";
				String tADSC04 = row.getCell(58) != null ? row.getCell(58).getStringCellValue() : "";
				String tADSC05 = row.getCell(59) != null ? row.getCell(59).getStringCellValue() : "";
				String tADSC06 = row.getCell(60) != null ? row.getCell(60).getStringCellValue() : "";
				String tADSC07 = row.getCell(61) != null ? row.getCell(61).getStringCellValue() : "";
				String tADSC08 = row.getCell(62) != null ? row.getCell(62).getStringCellValue() : "";
				String tADSC09 = row.getCell(63) != null ? row.getCell(63).getStringCellValue() : "";
				String tADSC10 = row.getCell(64) != null ? row.getCell(64).getStringCellValue() : "";
				String tFOR_ATT_OF = row.getCell(65) != null ? row.getCell(65).getStringCellValue() : "";
				String tNETAMT = row.getCell(66) != null ? row.getCell(66).getStringCellValue() : "";
				String tBANKACCKEY = row.getCell(67) != null ? row.getCell(67).getStringCellValue() : "";
				String tIFSC = row.getCell(68) != null ? row.getCell(68).getStringCellValue() : "";
				String tBANKKEY = row.getCell(69) != null ? row.getCell(69).getStringCellValue() : "";
                String tBANKDESC = row.getCell(70) != null ? row.getCell(70).getStringCellValue() : "";
				String tBRANCHDESC = row.getCell(71) != null ? row.getCell(71).getStringCellValue() : "";
				String tBANKACCDSC = row.getCell(72) != null ? row.getCell(72).getStringCellValue() : "";
				String tREMITTYPE = row.getCell(73) != null ? row.getCell(73).getStringCellValue() : "";
				String tRECDATE = row.getCell(74) != null ? row.getCell(74).getStringCellValue() : "";
				String tAUTHCODE = row.getCell(75) != null ? row.getCell(75).getStringCellValue() : "";
				String tCOLLAMT = row.getCell(76) != null ? row.getCell(76).getStringCellValue() : "";
				String tSTATCODE = row.getCell(77) != null ? row.getCell(77).getStringCellValue() : "";
				String tCOWNNUM = row.getCell(78) != null ? row.getCell(78).getStringCellValue() : "";
				String ASGNNUM = row.getCell(79) != null ? row.getCell(79).getStringCellValue() : "";
				String tBNYCLT = row.getCell(80) != null ? row.getCell(80).getStringCellValue() : "";
				String tPRMDETAILS = row.getCell(81) != null ? row.getCell(81).getStringCellValue() : "";
				String tMLRESIND = row.getCell(82) != null ? row.getCell(82).getStringCellValue() : "";
				String tCHDRSTCD_E = row.getCell(83) != null ? row.getCell(83).getStringCellValue() : "";
				String NOTELINE01 = row.getCell(84) != null ? row.getCell(84).getStringCellValue() : "";
				String NOTELINE02 = row.getCell(85) != null ? row.getCell(85).getStringCellValue() : "";
				String NOTELINE03 = row.getCell(86) != null ? row.getCell(86).getStringCellValue() : "";
				String NOTELINE04 = row.getCell(87) != null ? row.getCell(87).getStringCellValue() : "";
				String NOTELINE05 = row.getCell(88) != null ? row.getCell(88).getStringCellValue() : "";
				String ZISOLNAME = row.getCell(89) != null ? row.getCell(89).getStringCellValue() : "";
				String DESCR = row.getCell(90) != null ? row.getCell(90).getStringCellValue() : "";
				String TDSTOT = row.getCell(91) != null ? row.getCell(91).getStringCellValue() : "";
				String GROSS = row.getCell(92) != null ? row.getCell(92).getStringCellValue() : "";
				String discrepancyReason = row.getCell(93) != null ? row.getCell(93).getStringCellValue() : "";
				String samplerName = row.getCell(94) != null ? row.getCell(94).getStringCellValue() : "";
				String discrepancyReason1 = row.getCell(95) != null ? row.getCell(95).getStringCellValue() : "";
				String fileName = row.getCell(96) != null ? row.getCell(96).getStringCellValue() : "";
				String vendorName = row.getCell(97) != null ? row.getCell(97).getStringCellValue() : "";
				String accNo = row.getCell(98) != null ? row.getCell(98).getStringCellValue() : "";
				String mailLot = row.getCell(99) != null ? row.getCell(99).getStringCellValue() : "";
				String ipruRemark = row.getCell(100) != null ? row.getCell(100).getStringCellValue() : "";
				String status = row.getCell(101) != null ? row.getCell(101).getStringCellValue() : "";
				String output = row.getCell(102) != null ? row.getCell(102).getStringCellValue() : "";
				String shift = row.getCell(103) != null ? row.getCell(103).getStringCellValue() : "";
				String time = row.getCell(104) != null ? row.getCell(104).getStringCellValue() : "";
				String audit = row.getCell(105) != null ? row.getCell(105).getStringCellValue() : "";
				String auditReason = row.getCell(106) != null ? row.getCell(106).getStringCellValue() : "";
				String finalRemark = row.getCell(107) != null ? row.getCell(107).getStringCellValue() : "";
				String crossRefPolicyNo = row.getCell(108) != null ? row.getCell(108).getStringCellValue() : "";
				String remark = row.getCell(109) != null ? row.getCell(109).getStringCellValue() : "";
				String reason = row.getCell(110) != null ? row.getCell(110).getStringCellValue() : "";
		        String customerName = row.getCell(111) != null ? row.getCell(111).getStringCellValue() : "";
				String spoolName = row.getCell(112) != null ? row.getCell(112).getStringCellValue() : "";
				String accountNo = row.getCell(113) != null ? row.getCell(113).getStringCellValue() : "";
				String IFSC_Code = row.getCell(114) != null ? row.getCell(114).getStringCellValue() : "";
				String RS1_Name = row.getCell(115) != null ? row.getCell(115).getStringCellValue() : "";
				String oStatus = row.getCell(116) != null ? row.getCell(116).getStringCellValue() : "";
				String remarkOners = row.getCell(117) != null ? row.getCell(117).getStringCellValue() : "";
				String odate = row.getCell(118) != null ? row.getCell(118).getStringCellValue() : "";
				String TF_acno = row.getCell(119) != null ? row.getCell(119).getStringCellValue() : "";
				String TF_ifsccode = row.getCell(120) != null ? row.getCell(120).getStringCellValue() : "";
				String trueFalse = row.getCell(121) != null ? row.getCell(121).getStringCellValue() : "";
				String finalRemarkOners = row.getCell(122) != null ? row.getCell(122).getStringCellValue() : "";
				String originalNameRS1 = row.getCell(123) != null ? row.getCell(123).getStringCellValue() : "";
				String remarks = row.getCell(124) != null ? row.getCell(124).getStringCellValue() : "";
				String checkerName = row.getCell(125) != null ? row.getCell(125).getStringCellValue() : "";

				Bouploadservice.insertNameValidation(payDate, authDate, clntNum, reqnNo, cheqNo, payAmt, reqnType,
						chdrNum, ttmprcNo, salutl, lgivName, lSurname, cltAddr01, cltAddr02, cltAddr03, cltAddr04,
						cltAddr05, landmark, cltPcode, rmblPhone, stdHome01, stdHome02, homePh01, homePh02, description,
						cntType, cTypeDes, agntNum, agGivName, agSurname, agntAd01, agntAd02, agntAd03, agntAd04,
						agntAd05, agntLandmark, agntPcode, grossPrem, pMiscChg, sduty, tASGNIND, tCPDATE, tSINSTAMT,
						tPTDATE, tSPLINDIC, tMBNKREF, tRSTAFLAG, tRINTERNET, tEMAILOFF, tAGSTDHOM01, tAGSTDHOM02,
						tAGHOMEPH01, tAGHOMEPH02, tAGEMAILOFF, tPYMTSURC, tADSC01, tADSC02, tADSC03, tADSC04, tADSC05,
						tADSC06, tADSC07, tADSC08, tADSC09, tADSC10, tFOR_ATT_OF, tNETAMT, tBANKACCKEY, tIFSC, tBANKKEY,
						tBANKDESC, tBRANCHDESC, tBANKACCDSC, tREMITTYPE, tRECDATE, tAUTHCODE, tCOLLAMT, tSTATCODE,
						tCOWNNUM, ASGNNUM, tBNYCLT, tPRMDETAILS, tMLRESIND, tCHDRSTCD_E, NOTELINE01, NOTELINE02,
						NOTELINE03, NOTELINE04, NOTELINE05, ZISOLNAME, DESCR, TDSTOT, GROSS, discrepancyReason,
						samplerName, discrepancyReason1, fileName, vendorName, accNo, mailLot, ipruRemark, status,
						output, shift, time, audit, auditReason, finalRemark, crossRefPolicyNo, remark, reason,
						customerName, spoolName, accountNo, IFSC_Code, RS1_Name, oStatus, remarkOners, odate, TF_acno,
						TF_ifsccode, trueFalse, finalRemarkOners, originalNameRS1, remarks, checkerName, paramList);

			}

			Bouploadservice.insertNameValidation(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "Validation sucess";
	}

}
