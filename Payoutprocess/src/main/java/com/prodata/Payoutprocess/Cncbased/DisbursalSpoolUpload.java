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

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class DisbursalSpoolUpload implements UploadProcessor {

    @Autowired
    NbrUploadService nbrUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    private String getCellValue(XSSFRow row, int index) {
        if (row == null || row.getCell(index) == null) return "";
        return row.getCell(index).toString().trim();
    }

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            // ✅ TRUNCATE ONLY ONCE (CORRECT PLACE)
            jdbctemplate.update("truncate table [payout].[dbo].[DisbursalSpoolCases_Nbr]");

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);
                if (row == null) continue;

                String reqnno = getCellValue(row, 0);
                String authdate = getCellValue(row, 1);
                String clntnum = getCellValue(row, 2);
                String payamt = getCellValue(row, 3);
                String tdstot = getCellValue(row, 4);
                String gross = getCellValue(row, 5);
                String reqntype = getCellValue(row, 6);
                String chdrnum = getCellValue(row, 7);
                String lgivname = getCellValue(row, 8);
                String lsurName = getCellValue(row, 9);
                String cnttype = getCellValue(row, 10);
                String ctypeddesc = getCellValue(row, 11);
                String pymtsurc = getCellValue(row, 12);
                String paymentRefNo = getCellValue(row, 13);
                String paymentStatus = getCellValue(row, 14);
                String payType = getCellValue(row, 15);
                String samplingStatus = getCellValue(row, 16);
                String exceptionStatus = getCellValue(row, 17);
                String tdsStatus = getCellValue(row, 18);
                String pickedForDisbursal = getCellValue(row, 19);
                String disbursalDate = getCellValue(row, 20);
                String dmsBaseUploadFlag = getCellValue(row, 21);
                String dmsDisbursalUploadFlag = getCellValue(row, 22);
                String dmsRejectionUploadFlag = getCellValue(row, 23);
                String dmsReverseUploadFlag = getCellValue(row, 24);
                String dmsAirwayUploadFlag = getCellValue(row, 25);
                String reversalStatus = getCellValue(row, 26);
                String reversalPrn = getCellValue(row, 27);
                String spaarcCallStatus = getCellValue(row, 28);
                String bankPaytype = getCellValue(row, 29);
                String chequeSortingFlag = getCellValue(row, 30);
                String disbursalFinalStatus = getCellValue(row, 31);
                String bankAccKey = getCellValue(row, 32);
                String rejectionReason = getCellValue(row, 33);
                String sequenceNo = getCellValue(row, 34);
                String exceptionRemarks = getCellValue(row, 35);
                String samplingRemark = getCellValue(row, 36);
                String reversalRemarks = getCellValue(row, 37);
                String dependentNo = getCellValue(row, 38);
                String memberNo = getCellValue(row, 39);
                String policyAdminSystem = getCellValue(row, 40);

                nbrUploadService.insertDisbursalSpoolCases(
                        reqnno, authdate, clntnum, payamt, tdstot, gross, reqntype, chdrnum,
                        lgivname, lsurName, cnttype, ctypeddesc, pymtsurc, paymentRefNo,
                        paymentStatus, payType, samplingStatus, exceptionStatus, tdsStatus,
                        pickedForDisbursal, disbursalDate, dmsBaseUploadFlag,
                        dmsDisbursalUploadFlag, dmsRejectionUploadFlag,
                        dmsReverseUploadFlag, dmsAirwayUploadFlag, reversalStatus,
                        reversalPrn, spaarcCallStatus, bankPaytype, chequeSortingFlag,
                        disbursalFinalStatus, bankAccKey, rejectionReason, sequenceNo,
                        exceptionRemarks, samplingRemark, reversalRemarks,
                        dependentNo, memberNo, policyAdminSystem, paramList);

                // ✅ SAFE BATCH SIZE
                if (paramList.size() == 50) {
                    nbrUploadService.insertDisbursalSpoolCases(paramList, s);
                    paramList.clear();
                }
            }

            // ✅ FINAL INSERT
            if (!paramList.isEmpty()) {
                nbrUploadService.insertDisbursalSpoolCases(paramList, s);
                paramList.clear();
            }

            jdbctemplate.update("update [payout].[dbo].[Nbr_FileName] set flag='N' where FileName='Disbursal Spool Cases'");

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "disbursalsuccess";
    }
}