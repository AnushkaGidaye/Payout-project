//package com.prodata.Payoutprocess.Companyinitiated;
//
//import java.math.BigInteger;
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
//import javax.servlet.http.HttpSession;
//import javax.swing.text.MaskFormatter;
//import javax.swing.tree.DefaultTreeCellEditor.DefaultTextField;
//
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
//import com.prodata.Payoutprocess.Service.BaseFileUploadService;
// import com.prodata.Payoutprocess.Service.UploadProcessor;
//
//
//@Service
//public class Annuity_0630_upload implements UploadProcessor {
//
//    @Autowired
//    BaseFileUploadService uplfilesservice;
//
//    @Autowired
//    JdbcTemplate jdbctemplate;
//
//    @Override
//    public String processFile(MultipartFile file, HttpSession s) {
//        try {
//
//            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
//            XSSFSheet sheet = workbook.getSheetAt(0);
//
//            List<MapSqlParameterSource> paramList = new ArrayList<>();
//
//            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
//
//                XSSFRow row = sheet.getRow(rowIndx);
//                if (row == null) continue;
//
//                // 🔥 SAFE METHOD (no datatype error)
//                String SEQ_NO = row.getCell(0) == null ? "" : row.getCell(0).toString();
//                String PAYDATE = row.getCell(1) == null ? "" : row.getCell(1).toString();
//                String AUTHDATE = row.getCell(2) == null ? "" : row.getCell(2).toString();
//                String CLNTNUM = row.getCell(3) == null ? "" : row.getCell(3).toString();
//                String REQNNO = row.getCell(4) == null ? "" : row.getCell(4).toString();
//                String CHEQNO = row.getCell(5) == null ? "" : row.getCell(5).toString();
//                String PAYAMT = row.getCell(6) == null ? "" : row.getCell(6).toString();
//                String REQNTYPE = row.getCell(7) == null ? "" : row.getCell(7).toString();
//                String CHDRNUM = row.getCell(8) == null ? "" : row.getCell(8).toString();
//                String TTMPRCNO = row.getCell(9) == null ? "" : row.getCell(9).toString();
//
//                String SALUTL = row.getCell(10) == null ? "" : row.getCell(10).toString();
//                String LGIVNAME = row.getCell(11) == null ? "" : row.getCell(11).toString();
//                String LSURNAME = row.getCell(12) == null ? "" : row.getCell(12).toString();
//                String CLTADDR01 = row.getCell(13) == null ? "" : row.getCell(13).toString();
//                String CLTADDR02 = row.getCell(14) == null ? "" : row.getCell(14).toString();
//                String CLTADDR03 = row.getCell(15) == null ? "" : row.getCell(15).toString();
//                String CLTADDR04 = row.getCell(16) == null ? "" : row.getCell(16).toString();
//                String CLTADDR05 = row.getCell(17) == null ? "" : row.getCell(17).toString();
//
//                String LANDMARK = row.getCell(18) == null ? "" : row.getCell(18).toString();
//                String CLTPCODE = row.getCell(19) == null ? "" : row.getCell(19).toString();
//                String RMBLPHONE = row.getCell(20) == null ? "" : row.getCell(20).toString();
//                String STDHOME01 = row.getCell(21) == null ? "" : row.getCell(21).toString();
//                String STDHOME02 = row.getCell(22) == null ? "" : row.getCell(22).toString();
//                String HOMEPH01 = row.getCell(23) == null ? "" : row.getCell(23).toString();
//                String HOMEPH02 = row.getCell(24) == null ? "" : row.getCell(24).toString();
//                String DESCRIPTION = row.getCell(25) == null ? "" : row.getCell(25).toString();
//                String CNTTYPE = row.getCell(26) == null ? "" : row.getCell(26).toString();
//                String CTYPEDES = row.getCell(27) == null ? "" : row.getCell(27).toString();
//                String AGNTNUM = row.getCell(28) == null ? "" : row.getCell(28).toString();
//                String AGGIVNAME = row.getCell(29) == null ? "" : row.getCell(29).toString();
//                String AGSURNAME = row.getCell(30) == null ? "" : row.getCell(30).toString();
//                String AGNTAD01 = row.getCell(31) == null ? "" : row.getCell(31).toString();
//                String AGNTAD02 = row.getCell(32) == null ? "" : row.getCell(32).toString();
//                String AGNTAD03 = row.getCell(33) == null ? "" : row.getCell(33).toString();
//                String AGNTAD04 = row.getCell(34) == null ? "" : row.getCell(34).toString();
//                String AGNTAD05 = row.getCell(35) == null ? "" : row.getCell(35).toString();
//                String LNDMARK = row.getCell(36) == null ? "" : row.getCell(36).toString();
//                String PCODE = row.getCell(37) == null ? "" : row.getCell(37).toString();
//                String GROSSPREM = row.getCell(38) == null ? "" : row.getCell(38).toString();
//                String PMISCCHG = row.getCell(39) == null ? "" : row.getCell(39).toString();
//                String SDUTY = row.getCell(40) == null ? "" : row.getCell(40).toString();
//                String ASGNIND = row.getCell(41) == null ? "" : row.getCell(41).toString();
//                String CPDATE = row.getCell(42) == null ? "" : row.getCell(42).toString();
//                String SINSTAMT = row.getCell(43) == null ? "" : row.getCell(43).toString();
//                String PTDATE = row.getCell(44) == null ? "" : row.getCell(44).toString();
//                String SPLINDIC = row.getCell(45) == null ? "" : row.getCell(45).toString();
//                String MBNKREF = row.getCell(46) == null ? "" : row.getCell(46).toString();
//                String RSTAFLAG = row.getCell(47) == null ? "" : row.getCell(47).toString();
//                String RINTERNET = row.getCell(48) == null ? "" : row.getCell(48).toString();
//                String EMAILOFF = row.getCell(49) == null ? "" : row.getCell(49).toString();
//                String AGSTDHOM01 = row.getCell(50) == null ? "" : row.getCell(50).toString();
//                String AGSTDHOM02 = row.getCell(51) == null ? "" : row.getCell(51).toString();
//                String AGHOMEPH01 = row.getCell(52) == null ? "" : row.getCell(52).toString();
//                String AGHOMEPH02 = row.getCell(53) == null ? "" : row.getCell(53).toString();
//                String AGEMAILOFF = row.getCell(54) == null ? "" : row.getCell(54).toString();
//                String PYMTSURC = row.getCell(55) == null ? "" : row.getCell(55).toString();
//
//                String ADSC01 = row.getCell(56) == null ? "" : row.getCell(56).toString();
//                String ADSC02 = row.getCell(57) == null ? "" : row.getCell(57).toString();
//                String ADSC03 = row.getCell(58) == null ? "" : row.getCell(58).toString();
//                String ADSC04 = row.getCell(59) == null ? "" : row.getCell(59).toString();
//                String ADSC05 = row.getCell(60) == null ? "" : row.getCell(60).toString();
//                String ADSC06 = row.getCell(61) == null ? "" : row.getCell(61).toString();
//                String ADSC07 = row.getCell(62) == null ? "" : row.getCell(62).toString();
//                String ADSC08 = row.getCell(63) == null ? "" : row.getCell(63).toString();
//                String ADSC09 = row.getCell(64) == null ? "" : row.getCell(64).toString();
//                String ADSC10 = row.getCell(65) == null ? "" : row.getCell(65).toString();
//
//                String FOR_ATT_OF = row.getCell(66) == null ? "" : row.getCell(66).toString();
//                String NETAMT = row.getCell(67) == null ? "" : row.getCell(67).toString();
//                String BANKACCKEY = row.getCell(68) == null ? "" : row.getCell(68).toString();
//                String BANKDESC = row.getCell(69) == null ? "" : row.getCell(69).toString();
//                String BANKKEY = row.getCell(70) == null ? "" : row.getCell(70).toString();
//                String IFSC = row.getCell(71) == null ? "" : row.getCell(71).toString();
//                String BRANCHDESC = row.getCell(72) == null ? "" : row.getCell(72).toString();
//                String BANKACCDSC = row.getCell(73) == null ? "" : row.getCell(73).toString();
//
//                String REMITTYPE = row.getCell(74) == null ? "" : row.getCell(74).toString();
//                String RECDATE = row.getCell(75) == null ? "" : row.getCell(75).toString();
//                String AUTHCODE = row.getCell(76) == null ? "" : row.getCell(76).toString();
//                String COLLAMT = row.getCell(77) == null ? "" : row.getCell(77).toString();
//                String FUND_AMOUNT = row.getCell(78) == null ? "" : row.getCell(78).toString();
//                String MONIES_DATE = row.getCell(79) == null ? "" : row.getCell(79).toString();
//                String PTRNEFF = row.getCell(80) == null ? "" : row.getCell(80).toString();
//                String DESCR = row.getCell(81) == null ? "" : row.getCell(81).toString();
//
//                String REGISTER = row.getCell(82) == null ? "" : row.getCell(82).toString();
//                String BRHDESC = row.getCell(83) == null ? "" : row.getCell(83).toString();
//                String BANKCODE = row.getCell(84) == null ? "" : row.getCell(84).toString();
//                String AREACDEMV = row.getCell(85) == null ? "" : row.getCell(85).toString();
//                String STATCODE = row.getCell(86) == null ? "" : row.getCell(86).toString();
//                String COWNNUM = row.getCell(87) == null ? "" : row.getCell(87).toString();
//                String ASGNNUM = row.getCell(88) == null ? "" : row.getCell(88).toString();
//                String BNYCLT = row.getCell(89) == null ? "" : row.getCell(89).toString();
//                String PRMDETAILS = row.getCell(90) == null ? "" : row.getCell(90).toString();
//                String MLRESIND = row.getCell(91) == null ? "" : row.getCell(91).toString();
//                String CHDRSTCD_E = row.getCell(92) == null ? "" : row.getCell(92).toString();
//
//                String NOTELINE01 = row.getCell(93) == null ? "" : row.getCell(93).toString();
//                String NOTELINE02 = row.getCell(94) == null ? "" : row.getCell(94).toString();
//                String NOTELINE03 = row.getCell(95) == null ? "" : row.getCell(95).toString();
//                String NOTELINE04 = row.getCell(96) == null ? "" : row.getCell(96).toString();
//                String NOTELINE05 = row.getCell(97) == null ? "" : row.getCell(97).toString();
//
//                String ZISOLNAME = row.getCell(98) == null ? "" : row.getCell(98).toString();
//                String CREATED_BY = row.getCell(99) == null ? "" : row.getCell(99).toString();
//                String CREATED_ON = row.getCell(100) == null ? "" : row.getCell(100).toString();
//                String MODIFIED_BY = row.getCell(101) == null ? "" : row.getCell(101).toString();
//                String MODIFIED_ON = row.getCell(102) == null ? "" : row.getCell(102).toString();
//
//                String AUTOCHECK_STATUS = row.getCell(103) == null ? "" : row.getCell(103).toString();
//                String SAMPLING_STATUS = row.getCell(104) == null ? "" : row.getCell(104).toString();
//                String ERROR_DETAILS = row.getCell(105) == null ? "" : row.getCell(105).toString();
//
//                String SAMPLING_USER_REMARKS = row.getCell(106) == null ? "" : row.getCell(106).toString();
//                String FINAL_USER_REMARKS = row.getCell(107) == null ? "" : row.getCell(107).toString();
//                String SAMPLING_ERROR_DETAILS = row.getCell(108) == null ? "" : row.getCell(108).toString();
//
//                String FLAG1 = row.getCell(109) == null ? "" : row.getCell(109).toString();
//                String CHEQUE_NO = row.getCell(110) == null ? "" : row.getCell(110).toString();
//                String TDSTOT = row.getCell(111) == null ? "" : row.getCell(111).toString();
//                String GROSS = row.getCell(112) == null ? "" : row.getCell(112).toString();
//
//                String TOTAL_FUND_VALUE = row.getCell(113) == null ? "" : row.getCell(113).toString();
//                String BONUS_AMOUNT = row.getCell(114) == null ? "" : row.getCell(114).toString();
//                String SURRENDER_CHARGE = row.getCell(115) == null ? "" : row.getCell(115).toString();
//                String SERVICE_TAX = row.getCell(116) == null ? "" : row.getCell(116).toString();
//                String SURRENDER_VALUE = row.getCell(117) == null ? "" : row.getCell(117).toString();
//                String TAX_DEDUCTED = row.getCell(118) == null ? "" : row.getCell(118).toString();
//                String SURRENDER_VALUE_PAID = row.getCell(119) == null ? "" : row.getCell(119).toString();
//
//                String TOF_FLAG = row.getCell(120) == null ? "" : row.getCell(120).toString();
//                String TOF_VALUE = row.getCell(121) == null ? "" : row.getCell(121).toString();
//                String VALID_FLAG = row.getCell(122) == null ? "" : row.getCell(122).toString();
//                String VIP = row.getCell(123) == null ? "" : row.getCell(123).toString();
//
//                String CUST_INDICATOR = row.getCell(124) == null ? "" : row.getCell(124).toString();
//                String ACCNT_BAL_LN_LO = row.getCell(125) == null ? "" : row.getCell(125).toString();
//                String ACCNT_BAL_LP_TR = row.getCell(126) == null ? "" : row.getCell(126).toString();
//
//                String MW_MWP_TAGGING = row.getCell(127) == null ? "" : row.getCell(127).toString();
//                String EM_TAGGING = row.getCell(128) == null ? "" : row.getCell(128).toString();
//                String K_TAGGING = row.getCell(129) == null ? "" : row.getCell(129).toString();
//
//                String MAX_REC_DATE = row.getCell(130) == null ? "" : row.getCell(130).toString();
//                String PAY_TYPE = row.getCell(131) == null ? "" : row.getCell(131).toString();
//                String ACCNT_BAL_LP_S = row.getCell(132) == null ? "" : row.getCell(132).toString();
//                String ACCNT_BAL_LC_AP = row.getCell(133) == null ? "" : row.getCell(133).toString();
//                String ACCNT_BAL_LC_CW = row.getCell(134) == null ? "" : row.getCell(134).toString();
//                String ACCNT_BAL_LC_ON = row.getCell(135) == null ? "" : row.getCell(135).toString();
//                String ACCNT_BAL_LE_BR = row.getCell(136) == null ? "" : row.getCell(136).toString();
//                String ACCNT_BAL_LN_LA = row.getCell(137) == null ? "" : row.getCell(137).toString();
//                String ACCNT_BAL_LP_EO = row.getCell(138) == null ? "" : row.getCell(138).toString();
//                String ACCNT_BAL_LP_FR = row.getCell(139) == null ? "" : row.getCell(139).toString();
//                String ACCNT_BAL_LP_PS = row.getCell(140) == null ? "" : row.getCell(140).toString();
//
//                String SOB = row.getCell(141) == null ? "" : row.getCell(141).toString();
//                String PAN_NUMBER = row.getCell(142) == null ? "" : row.getCell(142).toString();
//                String PAN_FLAG = row.getCell(143) == null ? "" : row.getCell(143).toString();
//                String PROPOSER_CLIENT_TYPE = row.getCell(144) == null ? "" : row.getCell(144).toString();
//                String PROPOSER_CLIENT_ID = row.getCell(145) == null ? "" : row.getCell(145).toString();
//
//                String ANNUAL_BASE_PREMIUM = row.getCell(146) == null ? "" : row.getCell(146).toString();
//                String SUM_ASSURED = row.getCell(147) == null ? "" : row.getCell(147).toString();
//                String TOPUP_SUM_ASSURED = row.getCell(148) == null ? "" : row.getCell(148).toString();
//                String RCD = row.getCell(149) == null ? "" : row.getCell(149).toString();
//                String PRODUCT_CODE = row.getCell(150) == null ? "" : row.getCell(150).toString();
//
//                String ELC_BENEFIT = row.getCell(151) == null ? "" : row.getCell(151).toString();
//                String ELC_VALID_TILL_DATE = row.getCell(152) == null ? "" : row.getCell(152).toString();
//                String ELC_NAME_OF_LIFE_ASSURED = row.getCell(153) == null ? "" : row.getCell(153).toString();
//
//                String TOTAL_PAYMENT_RECEIVED = row.getCell(154) == null ? "" : row.getCell(154).toString();
//                String TOTAL_PREMIUM = row.getCell(155) == null ? "" : row.getCell(155).toString();
//                String LP_TR_FLAG = row.getCell(156) == null ? "" : row.getCell(156).toString();
//
//                String ACCNT_BAL_LE_RB = row.getCell(157) == null ? "" : row.getCell(157).toString();
//                String ACCNT_BAL_LC_AY = row.getCell(158) == null ? "" : row.getCell(158).toString();
//                String ACCNT_BAL_LC_AZ = row.getCell(159) == null ? "" : row.getCell(159).toString();
//                String ACCNT_BAL_LP_PL = row.getCell(160) == null ? "" : row.getCell(160).toString();
//                String ACCNT_BAL_LE_HA = row.getCell(161) == null ? "" : row.getCell(161).toString();
//
//                String ACCNT_BAL_LC_PC = row.getCell(162) == null ? "" : row.getCell(162).toString();
//                String ACCNT_BAL_LP_HC = row.getCell(163) == null ? "" : row.getCell(163).toString();
//                String ACCNT_BAL_LP_DC = row.getCell(164) == null ? "" : row.getCell(164).toString();
//                String ACCNT_BAL_LE_BD = row.getCell(165) == null ? "" : row.getCell(165).toString();
//                String ACCNT_BAL_LP_MU = row.getCell(166) == null ? "" : row.getCell(166).toString();
//
//                String REQNBCDE = row.getCell(167) == null ? "" : row.getCell(167).toString();
//                String DEPENDENT_NO = row.getCell(168) == null ? "" : row.getCell(168).toString();
//                String MEMBER_NO = row.getCell(169) == null ? "" : row.getCell(169).toString();
//                String POLICY_ADMIN_SYSTEM = row.getCell(170) == null ? "" : row.getCell(170).toString();
//
//
// 
//
//                // 👉 इसी pattern me aage continue karna hai
//                // row.getCell(21), row.getCell(22) ... till last column
//
//                // 🔥 Insert call (tumko service me banana padega)
//                uplfilesservice.insertAnnuity0630Upload(
//                        SEQ_NO, PAYDATE, AUTHDATE, CLNTNUM, REQNNO,
//                        CHEQNO, PAYAMT, REQNTYPE, CHDRNUM, TTMPRCNO,
//                        SALUTL, LGIVNAME, LSURNAME, CLTADDR01, CLTADDR02,
//                        CLTADDR03, CLTADDR04, CLTADDR05, LANDMARK,
//                        CLTPCODE, RMBLPHONE,STDHOME01,STDHOME02,HOMEPH01,HOMEPH02,
//                        DESCRIPTION,CNTTYPE,CTYPEDES,AGNTNUM,AGGIVNAME,
//                        AGSURNAME,AGNTAD01,AGNTAD02,AGNTAD03,AGNTAD04,
//                        AGNTAD05,LNDMARK,PCODE,GROSSPREM,PMISCCHG,SDUTY,
//                        ASGNIND,CPDATE,SINSTAMT,PTDATE,SPLINDIC,MBNKREF,
//                        RSTAFLAG,RINTERNET,EMAILOFF,AGSTDHOM01,AGSTDHOM02,
//                        AGHOMEPH01,AGHOMEPH02,AGEMAILOFF,PYMTSURC,ADSC01,
//                        ADSC02,ADSC03,ADSC04,ADSC05,ADSC06,ADSC07,ADSC08,
//                        ADSC09,ADSC10,FOR_ATT_OF,NETAMT,BANKACCKEY,BANKDESC,
//                        BANKKEY,IFSC,BRANCHDESC,BANKACCDSC,REMITTYPE,RECDATE,
//                        AUTHCODE,COLLAMT,FUND_AMOUNT,MONIES_DATE,PTRNEFF,DESCR,
//                        REGISTER,BRHDESC,BANKCODE,AREACDEMV,STATCODE,COWNNUM,
//                        ASGNNUM,BNYCLT,PRMDETAILS,MLRESIND,CHDRSTCD_E,NOTELINE01,
//                        NOTELINE02,NOTELINE03,NOTELINE04,NOTELINE05,ZISOLNAME,
//                        CREATED_BY,CREATED_ON,MODIFIED_BY,MODIFIED_ON,AUTOCHECK_STATUS,
//                        SAMPLING_STATUS,ERROR_DETAILS,SAMPLING_USER_REMARKS,FINAL_USER_REMARKS,
//                        SAMPLING_ERROR_DETAILS,FLAG1,CHEQUE_NO,TDSTOT,GROSS,TOTAL_FUND_VALUE,
//                        BONUS_AMOUNT,SURRENDER_CHARGE,SERVICE_TAX,SURRENDER_VALUE,TAX_DEDUCTED,
//                        SURRENDER_VALUE_PAID,TOF_FLAG,TOF_VALUE,VALID_FLAG,VIP,CUST_INDICATOR,
//                        ACCNT_BAL_LN_LO,ACCNT_BAL_LP_TR,MW_MWP_TAGGING,EM_TAGGING,K_TAGGING,
//                        MAX_REC_DATE,PAY_TYPE,ACCNT_BAL_LP_S,ACCNT_BAL_LC_AP,ACCNT_BAL_LC_CW,ACCNT_BAL_LC_ON,
//                        ACCNT_BAL_LE_BR,ACCNT_BAL_LN_LA,ACCNT_BAL_LP_EO,ACCNT_BAL_LP_FR,ACCNT_BAL_LP_PS,
//                        SOB,PAN_NUMBER,PAN_FLAG,PROPOSER_CLIENT_TYPE,PROPOSER_CLIENT_ID,ANNUAL_BASE_PREMIUM,
//                        SUM_ASSURED,TOPUP_SUM_ASSURED,RCD,PRODUCT_CODE,ELC_BENEFIT,ELC_VALID_TILL_DATE,
//                        ELC_NAME_OF_LIFE_ASSURED,TOTAL_PAYMENT_RECEIVED,TOTAL_PREMIUM,LP_TR_FLAG,
//                        ACCNT_BAL_LE_RB,ACCNT_BAL_LC_AY,ACCNT_BAL_LC_AZ,ACCNT_BAL_LP_PL,ACCNT_BAL_LE_HA,
//                        ACCNT_BAL_LC_PC,ACCNT_BAL_LP_HC,ACCNT_BAL_LP_DC,ACCNT_BAL_LE_BD,ACCNT_BAL_LP_MU,
//                        REQNBCDE,DEPENDENT_NO,MEMBER_NO,POLICY_ADMIN_SYSTEM,
//                        paramList
//                );
//            }
//
//            uplfilesservice.insertAnnuity0630Upload(paramList, s);
//
//            jdbctemplate.update("update [payout].[dbo].[AnnuityFileName] set flag='N' where fileName='Annuity_0630_upload'");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "column";
//        }
//        return "0630 sucess";
//    }
//}