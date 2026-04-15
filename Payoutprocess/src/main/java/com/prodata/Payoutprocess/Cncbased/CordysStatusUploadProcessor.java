package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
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
public class CordysStatusUploadProcessor implements UploadProcessor {

    @Autowired
    NbrUploadService nbrUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    // 🔥 COMMON CLEAN METHOD
    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                String callId = clean(formatter.formatCellValue(row.getCell(0)));
                String chdrnum = clean(formatter.formatCellValue(row.getCell(1)));
                String callType = clean(formatter.formatCellValue(row.getCell(2)));
                String subType = clean(formatter.formatCellValue(row.getCell(3)));
                String custName = clean(formatter.formatCellValue(row.getCell(4)));
                String paymentAmount = clean(formatter.formatCellValue(row.getCell(5)));
                String medicalCharges = clean(formatter.formatCellValue(row.getCell(6)));
                String finalMedicalCharges = clean(formatter.formatCellValue(row.getCell(7)));
                String medicalChargesApplicable = clean(formatter.formatCellValue(row.getCell(8)));
                String status = clean(formatter.formatCellValue(row.getCell(9)));
                String createdOn = clean(formatter.formatCellValue(row.getCell(10)));
                String createdBy = clean(formatter.formatCellValue(row.getCell(11)));
                String clientId = clean(formatter.formatCellValue(row.getCell(12)));
                String prnNo = clean(formatter.formatCellValue(row.getCell(13)));
                String mandateNo = clean(formatter.formatCellValue(row.getCell(14)));
                String bankAccountNo = clean(formatter.formatCellValue(row.getCell(15)));
                String nmCode = clean(formatter.formatCellValue(row.getCell(16)));
                String ifsc = clean(formatter.formatCellValue(row.getCell(17)));
                String payType = clean(formatter.formatCellValue(row.getCell(18)));
                String payoutType = clean(formatter.formatCellValue(row.getCell(19)));
                String receiptAccNo = clean(formatter.formatCellValue(row.getCell(20)));
                String chequeNo = clean(formatter.formatCellValue(row.getCell(21)));
                String receiptNo = clean(formatter.formatCellValue(row.getCell(22)));
                String collectionDate = clean(formatter.formatCellValue(row.getCell(23)));
                String collectionType = clean(formatter.formatCellValue(row.getCell(24)));
                String authCode = clean(formatter.formatCellValue(row.getCell(25)));
                String recvDate = clean(formatter.formatCellValue(row.getCell(26)));
                String collectionAmount = clean(formatter.formatCellValue(row.getCell(27)));
                String suspenseAmount = clean(formatter.formatCellValue(row.getCell(28)));
                String policyStatus = clean(formatter.formatCellValue(row.getCell(29)));
                String assigneeNo = clean(formatter.formatCellValue(row.getCell(30)));
                String callSource = clean(formatter.formatCellValue(row.getCell(31)));
                String location2 = clean(formatter.formatCellValue(row.getCell(32)));
                String selectedClientRole = clean(formatter.formatCellValue(row.getCell(33)));
                String vendorPoolReason = clean(formatter.formatCellValue(row.getCell(34)));
                String vendorRemark = clean(formatter.formatCellValue(row.getCell(35)));
                String bankCode = clean(formatter.formatCellValue(row.getCell(36)));
                String callDesc = clean(formatter.formatCellValue(row.getCell(37)));
                String stpFlag = clean(formatter.formatCellValue(row.getCell(38)));
                String totalSumAssured = clean(formatter.formatCellValue(row.getCell(39)));
                String modifiedOn = clean(formatter.formatCellValue(row.getCell(40)));
                String modifiedBy = clean(formatter.formatCellValue(row.getCell(41)));
                String statisticalCodeB = clean(formatter.formatCellValue(row.getCell(42)));

                nbrUploadService.insertCordysStatusNbr(
                        callId, chdrnum, callType, subType, custName, paymentAmount, medicalCharges,
                        finalMedicalCharges, medicalChargesApplicable, status, createdOn, createdBy,
                        clientId, prnNo, mandateNo, bankAccountNo, nmCode, ifsc, payType, payoutType,
                        receiptAccNo, chequeNo, receiptNo, collectionDate, collectionType, authCode,
                        recvDate, collectionAmount, suspenseAmount, policyStatus, assigneeNo, callSource,
                        location2, selectedClientRole, vendorPoolReason, vendorRemark, bankCode,
                        callDesc, stpFlag, totalSumAssured, modifiedOn, modifiedBy, statisticalCodeB,
                        paramList);
            }

            nbrUploadService.insertCordysStatusNbr(paramList, s);

            jdbctemplate.update("update [payout].[dbo].[Nbr_FileName] set flag='N' where FileName='Cordys Status Details'");

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "cordysstatussuccess";
    }
}