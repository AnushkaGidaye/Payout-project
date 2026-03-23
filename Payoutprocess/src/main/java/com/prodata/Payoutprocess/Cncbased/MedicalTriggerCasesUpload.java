package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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

@Service
public class MedicalTriggerCasesUpload implements UploadProcessor {

    @Autowired
    FreelookUploadService freelookUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());

            /* -------------------- SUM ASSURED SHEET -------------------- */

            XSSFSheet report1Sheet = workbook.getSheet("Sum Assured");

            if (report1Sheet != null) {

                List<MapSqlParameterSource> paramList1 = new ArrayList<>();

                for (int rowIndx = 1; rowIndx < report1Sheet.getPhysicalNumberOfRows(); rowIndx++) {

                    XSSFRow row = report1Sheet.getRow(rowIndx);

                    if (row == null)
                        continue;

                    String contractNumber = "";

                    try {
                        contractNumber = row.getCell(0) == null ? "" : row.getCell(0).toString().trim();
                    } catch (Exception e) {
                        contractNumber = "";
                    }

                    if (contractNumber.toLowerCase().contains("sum"))
                        break;

                    String tsi = row.getCell(1) == null ? "" : row.getCell(1).toString().trim();

                    BigInteger totalSumInsured = null;

                    if (!tsi.equals("")) {
                        totalSumInsured = new BigInteger(tsi.split("\\.")[0]);
                    }

                    freelookUploadService.insertSumAssured(contractNumber, totalSumInsured, paramList1);

                }

                freelookUploadService.insertSumAssured(paramList1, s);
            }

            /* -------------------- MEDICAL TRIGGER CASES SHEET -------------------- */

            XSSFSheet report2Sheet = workbook.getSheet("Medical Trigger Cases");

            if (report2Sheet != null) {

                List<MapSqlParameterSource> paramList2 = new ArrayList<>();

                SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");

                for (int rowIndex = 1; rowIndex < report2Sheet.getPhysicalNumberOfRows(); rowIndex++) {

                    XSSFRow row = report2Sheet.getRow(rowIndex);

                    if (row == null)
                        continue;

                    String contractNumber = "";
                    String transactionCode = "";
                    String medRecdBranch = "";
                    String zdoctorCode = "";
                    BigInteger totalSumInsured = null;
                    String callID = "";

                    /* Contract Number */

                    try {
                        contractNumber = row.getCell(0) == null ? "" : row.getCell(0).toString().trim();
                    } catch (Exception e) {
                        contractNumber = "";
                    }

                    /* Transaction Code */

                    try {
                        transactionCode = row.getCell(1) == null ? "" : row.getCell(1).toString().trim();
                    } catch (Exception e) {
                        transactionCode = "";
                    }

                    /* Date Format */

                    try {

                        if (row.getCell(2) != null) {

                            Date date = row.getCell(2).getDateCellValue();

                            if (date != null) {
                                medRecdBranch = formatter.format(date);
                            }
                        }

                    } catch (Exception e) {

                        medRecdBranch = row.getCell(2) == null ? "" : row.getCell(2).toString();
                    }

                    /* Doctor Code */

                    try {
                        zdoctorCode = row.getCell(3) == null ? "" : row.getCell(3).toString().trim();
                    } catch (Exception e) {
                        zdoctorCode = "";
                    }

                    /* Total Sum Insured */

                    try {

                        String tsi = row.getCell(4) == null ? "" : row.getCell(4).toString().trim();

                        if (!tsi.equals("")) {

                            tsi = tsi.split("\\.")[0];

                            totalSumInsured = new BigInteger(tsi);
                        }

                    } catch (Exception e) {

                        totalSumInsured = null;
                    }

                    /* Call ID */

                    try {
                        callID = row.getCell(5) == null ? "" : row.getCell(5).toString().trim();
                    } catch (Exception e) {
                        callID = "";
                    }

                    freelookUploadService.insertMedicalTrigger(
                            contractNumber,
                            transactionCode,
                            medRecdBranch,
                            zdoctorCode,
                            totalSumInsured,
                            callID,
                            paramList2);

                }

                freelookUploadService.insertMedicalTrigger(paramList2, s);

                jdbctemplate.update(
                        "update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='Medical Trigger Cases'");
            }

        } catch (Exception e) {

            e.printStackTrace();
            return "column";
        }

        return "medicalsuccess";
    }

}