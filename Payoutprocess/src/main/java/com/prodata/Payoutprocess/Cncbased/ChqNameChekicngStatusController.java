package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChqNameChekicngStatusController implements UploadProcessor {

	@Autowired
	BoUploadService Bouploadservice;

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
				String clntnum = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String reqnno = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
				String cheqno = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String payAmt = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String reqnType = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
				String chdrnum = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String ttmprcno = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
				String salutl = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
				String lgivname = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
				String lsurname = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
				String cltaddr01 = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
				String cltaddr02 = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
				String cltaddr03 = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
				String cltaddr04 = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
				String cltaddr05 = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
				String landmark = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
				String cltpcode = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
				String rmblphone = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
				String stdhome01 = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
				String stdhome02 = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
				String homeph01 = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
				String homeph02 = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
				String description = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
				String cnttype = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
				String ctypeDes = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
				String agntnum = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
				String aggivname = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
				String agsurname = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
				String agntad01 = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
				String agntad02 = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
				String agntad03 = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
				String agntad04 = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
				String agntad05 = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
				String lndmark = row.getCell(35) == null ? "" : row.getCell(35).getStringCellValue();
				String pcode = row.getCell(36) == null ? "" : row.getCell(36).getStringCellValue();
				String grossPrem = row.getCell(37) == null ? "" : row.getCell(37).getStringCellValue();
				String pmiscchg = row.getCell(38) == null ? "" : row.getCell(38).getStringCellValue();
				String sduty = row.getCell(39) == null ? "" : row.getCell(39).getStringCellValue();
				String asgnind = row.getCell(40) == null ? "" : row.getCell(40).getStringCellValue();
				String cpdate = row.getCell(41) == null ? "" : row.getCell(41).getStringCellValue();
				String sinstamt = row.getCell(42) == null ? "" : row.getCell(42).getStringCellValue();
				String ptdate = row.getCell(43) == null ? "" : row.getCell(43).getStringCellValue();
				String splindic = row.getCell(44) == null ? "" : row.getCell(44).getStringCellValue();
				String mbnkref = row.getCell(45) == null ? "" : row.getCell(45).getStringCellValue();
				String rstaflag = row.getCell(46) == null ? "" : row.getCell(46).getStringCellValue();
				String rinternet = row.getCell(47) == null ? "" : row.getCell(47).getStringCellValue();
				String emailoff = row.getCell(48) == null ? "" : row.getCell(48).getStringCellValue();
				String agstdhom01 = row.getCell(49) == null ? "" : row.getCell(49).getStringCellValue();
				String agstdhom02 = row.getCell(50) == null ? "" : row.getCell(50).getStringCellValue();
				String aghomeph01 = row.getCell(51) == null ? "" : row.getCell(51).getStringCellValue();
				String aghomeph02 = row.getCell(52) == null ? "" : row.getCell(52).getStringCellValue();
				String agemailoff = row.getCell(53) == null ? "" : row.getCell(53).getStringCellValue();
				String pymtsurc = row.getCell(54) == null ? "" : row.getCell(54).getStringCellValue();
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
				String cownNum = row.getCell(78) == null ? "" : row.getCell(78).getStringCellValue();
				String asgnNum = row.getCell(79) == null ? "" : row.getCell(79).getStringCellValue();
				String bnyClt = row.getCell(80) == null ? "" : row.getCell(80).getStringCellValue();
				String prmDetails = row.getCell(81) == null ? "" : row.getCell(81).getStringCellValue();
				String mlResInd = row.getCell(82) == null ? "" : row.getCell(82).getStringCellValue();
				String chdrstcd_e = row.getCell(83) == null ? "" : row.getCell(83).getStringCellValue();
				String noteLine01 = row.getCell(84) == null ? "" : row.getCell(84).getStringCellValue();
				String noteLine02 = row.getCell(85) == null ? "" : row.getCell(85).getStringCellValue();
				String noteLine03 = row.getCell(86) == null ? "" : row.getCell(86).getStringCellValue();
				String noteLine04 = row.getCell(87) == null ? "" : row.getCell(87).getStringCellValue();
				String noteLine05 = row.getCell(88) == null ? "" : row.getCell(88).getStringCellValue();
				String zisolName = row.getCell(89) == null ? "" : row.getCell(89).getStringCellValue();
				String descr = row.getCell(90) == null ? "" : row.getCell(90).getStringCellValue();
				String tdstot = row.getCell(91) == null ? "" : row.getCell(91).getStringCellValue();
				String gross = row.getCell(92) == null ? "" : row.getCell(92).getStringCellValue();
				String discrepancyReason = row.getCell(93) == null ? "" : row.getCell(93).getStringCellValue();
				String samplerName = row.getCell(94) == null ? "" : row.getCell(94).getStringCellValue();
				String discrepancyReason1 = row.getCell(95) == null ? "" : row.getCell(95).getStringCellValue();
				String fileName = row.getCell(96) == null ? "" : row.getCell(96).getStringCellValue();
				String vendorName = row.getCell(97) == null ? "" : row.getCell(97).getStringCellValue();
				String acNo = row.getCell(98) == null ? "" : row.getCell(98).getStringCellValue();
				String mailLot = row.getCell(99) == null ? "" : row.getCell(99).getStringCellValue();
				String ipruRemark = row.getCell(100) == null ? "" : row.getCell(100).getStringCellValue();
				String status = row.getCell(101) == null ? "" : row.getCell(101).getStringCellValue();
				String output = row.getCell(102) == null ? "" : row.getCell(102).getStringCellValue();
				String shift = row.getCell(103) == null ? "" : row.getCell(103).getStringCellValue();
				String time = row.getCell(104) == null ? "" : row.getCell(104).getStringCellValue();
				String audit = row.getCell(105) == null ? "" : row.getCell(105).getStringCellValue();
				String auditReason = row.getCell(106) == null ? "" : row.getCell(106).getStringCellValue();
				String finalRemark = row.getCell(107) == null ? "" : row.getCell(107).getStringCellValue();
				String crossRefPolicyNo = row.getCell(108) == null ? "" : row.getCell(108).getStringCellValue();
				String remark = row.getCell(109) == null ? "" : row.getCell(109).getStringCellValue();
				String reason = row.getCell(110) == null ? "" : row.getCell(110).getStringCellValue();
				String customerName = row.getCell(111) == null ? "" : row.getCell(111).getStringCellValue();
				String spoolName = row.getCell(112) == null ? "" : row.getCell(112).getStringCellValue();
				String accountNo = row.getCell(113) == null ? "" : row.getCell(113).getStringCellValue();
				String ifscCode = row.getCell(114) == null ? "" : row.getCell(114).getStringCellValue();
				String rs1Name = row.getCell(115) == null ? "" : row.getCell(115).getStringCellValue();
				String oStatus = row.getCell(116) == null ? "" : row.getCell(116).getStringCellValue();
				String remarkOners = row.getCell(117) == null ? "" : row.getCell(117).getStringCellValue();
				String odate = row.getCell(118) == null ? "" : row.getCell(118).getStringCellValue();
				String tfAcNo = row.getCell(119) == null ? "" : row.getCell(119).getStringCellValue();
				String tfIfscCode = row.getCell(120) == null ? "" : row.getCell(120).getStringCellValue();
				String trueFalse = row.getCell(121) == null ? "" : row.getCell(121).getStringCellValue();
				String finalRemarkOners = row.getCell(122) == null ? "" : row.getCell(122).getStringCellValue();
				String originalNameRS1 = row.getCell(123) == null ? "" : row.getCell(123).getStringCellValue();
				String remark2 = row.getCell(124) == null ? "" : row.getCell(124).getStringCellValue();
				String checkerName = row.getCell(125) == null ? "" : row.getCell(125).getStringCellValue();

				Bouploadservice.insertChequeOneRs(payDate, authDate, clntnum, reqnno, cheqno, payAmt, reqnType, chdrnum,
						ttmprcno, salutl, lgivname, lsurname, cltaddr01, cltaddr02, cltaddr03, cltaddr04, cltaddr05,
						landmark, cltpcode, rmblphone, stdhome01, stdhome02, homeph01, homeph02, description, cnttype,
						ctypeDes, agntnum, aggivname, agsurname, agntad01, agntad02, agntad03, agntad04, agntad05,
						lndmark, pcode, grossPrem, pmiscchg, sduty, asgnind, cpdate, sinstamt, ptdate, splindic,
						mbnkref, rstaflag, rinternet, emailoff, agstdhom01, agstdhom02, aghomeph01, aghomeph02,
						agemailoff, pymtsurc, adsc01, adsc02, adsc03, adsc04, adsc05, adsc06, adsc07, adsc08, adsc09,
						adsc10, forAttOf, netAmt, bankAccKey, ifsc, bankKey, bankDesc, branchDesc, bankAccDsc,
						remitType, recDate, authCode, collAmt, statCode, cownNum, asgnNum, bnyClt, prmDetails, mlResInd,
						chdrstcd_e, noteLine01, noteLine02, noteLine03, noteLine04, noteLine05, zisolName, descr,
						tdstot, gross, discrepancyReason, samplerName, discrepancyReason1, fileName, vendorName, acNo,
						mailLot, ipruRemark, status, output, shift, time, audit, auditReason, finalRemark,
						crossRefPolicyNo, remark, reason, customerName, spoolName, accountNo, ifscCode, rs1Name,
						oStatus, remarkOners, odate, tfAcNo, tfIfscCode, trueFalse, finalRemarkOners, originalNameRS1,remark2,
						checkerName, paramList);

			}

			Bouploadservice.insertChequeOneRs(paramList, s);
			
			jdbctemplate.update(
					"update a set  a.OneRsRemark=b.Remark2,a.OvdDocument=b.Remark2 from [payout].[dbo].[cheque_reprocessing_revalidation] a,[payout].[dbo].[tbl_ChequeOneRs]  b where a.AccountNo=b.BANKACCKEY");
			
//			jdbctemplate.update(
//					"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Waiting for payment creation', OneRupeeFlag='Y' ,  OneRsCreditRemark='OK' ,OneRsCheckingName='As per docs_Sarvesh' where OneRsRemark in ('OK TO PROCESS','Ok To Process OneRS')");
//			

			jdbctemplate.update(
					"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Waiting for payment creation', OneRupeeFlag='Y' ,  OneRsCreditRemark='OK' ,OneRsCheckingName='As per docs_Sarvesh' where OneRsRemark in ('OK TO PROCESS','Ok To Process OneRS')");
			
			
			jdbctemplate.update(
					"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Waiting for payment creation', OneRupeeFlag='Y' ,  OneRsCreditRemark='OK' ,OneRsCheckingName='As per docs_Sarvesh',Discflag='N',DiscrepancyTag='' where OneRsRemark like '%OK TO PROCESS%'");
			
			
//			jdbctemplate.update(
//					"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Discrpacny Pull', Discflag='Y',status=OneRsRemark where OneRsRemark Not in ('Ok To Process OneRS','OK TO PROCESS')");
			
			jdbctemplate.update(
					"update [payout].[dbo].[cheque_reprocessing_revalidation] set current_status='Discrpacny Pull', Discflag='Y',OvdDocument='' where OneRsRemark  not like '%OK TO PROCESS%'");
		
		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "OneRssucess";
	}

}
