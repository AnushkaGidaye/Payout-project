package com.prodata.Payoutprocess.Cncbased;

import java.util.*;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.NbrUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class NbrCNCreportPBCasesUpload implements UploadProcessor {

    @Autowired
    NbrUploadService nbrUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    // ✅ normalize function (VERY IMPORTANT)
    private String normalize(String input) {
        if (input == null) return "";
        return input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    // ✅ Safe getter
//    private String getValue(XSSFRow row, Map<String, Integer> map, String col, DataFormatter formatter) {
//        Integer index = map.get(normalize(col));
//        if (index == null) return "";
//        return clean(formatter.formatCellValue(row.getCell(index)));
//    }

    private String getValue(XSSFRow row, Map<String, Integer> map, String col, DataFormatter formatter) {

        Integer index = map.get(normalize(col));
        if (index == null) return "";

        XSSFCell cell = row.getCell(index);

        if (cell == null) {
            return "";
        }

        String value = clean(formatter.formatCellValue(cell));

        // If DataFormatter blank then take cell actual value 
        if (value.isEmpty()) {
            value = clean(cell.toString());
        }

        return value;
    }
    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            // ✅ HEADER MAP (normalized)
            XSSFRow headerRow = sheet.getRow(0);
            Map<String, Integer> columnIndexMap = new HashMap<>();

            for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
                String original = clean(formatter.formatCellValue(headerRow.getCell(i)));
                String normalized = normalize(original);

                columnIndexMap.put(normalized, i);
            }

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);
                if (row == null) continue;

                // ✅ ALL VALUES (now safe)

                String callid = getValue(row, columnIndexMap, "CallID", formatter);
                String recvdDateTime = getValue(row, columnIndexMap, "RecvdDateTime", formatter);
                String currentDate = getValue(row, columnIndexMap, "CurrentDate", formatter);
                String days = getValue(row, columnIndexMap, "Days", formatter);
                String callType = getValue(row, columnIndexMap, "CallType", formatter);
                String contactedBy = getValue(row, columnIndexMap, "ContactedBy", formatter);
                String subType = getValue(row, columnIndexMap, "SubType", formatter);
                String callCategory = getValue(row, columnIndexMap, "CallCategory", formatter);
                String policyNo = getValue(row, columnIndexMap, "PolicyNo", formatter);
                String owner = getValue(row, columnIndexMap, "Owner", formatter);
                String source = getValue(row, columnIndexMap, "Source", formatter);
                String callDesc = getValue(row, columnIndexMap, "callDesc", formatter);
                String custID = getValue(row, columnIndexMap, "CustID", formatter);
                String applicationNo = getValue(row, columnIndexMap, "ApplicationNo", formatter);
                String callStatus = getValue(row, columnIndexMap, "CallStatus", formatter);
                String tat = getValue(row, columnIndexMap, "TAT", formatter);
                String expectedClosureDateTime = getValue(row, columnIndexMap, "ExpectedClosureDateTime", formatter);
                String recvdBy = getValue(row, columnIndexMap, "RecvdBy", formatter);
                String recvdTime = getValue(row, columnIndexMap, "RecvdTime", formatter);
                String reference = getValue(row, columnIndexMap, "Reference", formatter);
                String prodCode = getValue(row, columnIndexMap, "ProdCode", formatter);
                String nri = getValue(row, columnIndexMap, "NRI", formatter);
                String agentID = getValue(row, columnIndexMap, "AgentID", formatter);
                String advisorName = getValue(row, columnIndexMap, "AdvisorName", formatter);
                String policyStatus = getValue(row, columnIndexMap, "PolicyStatus", formatter);
                String greenChannelPartner = getValue(row, columnIndexMap, "GreenChannelPartner", formatter);

                String lot = getValue(row, columnIndexMap, "Lot", formatter);
                String clientId = getValue(row, columnIndexMap, "ClientID", formatter);
                String clientName = getValue(row, columnIndexMap, "ClientName", formatter);
                String policyStatusNew = getValue(row, columnIndexMap, "PolicyStatusNew", formatter);
                String lpSAmount = getValue(row, columnIndexMap, "LPSAmount", formatter);
                String medicalCharges = getValue(row, columnIndexMap, "MedicalCharges", formatter);
                String medicalFlag = getValue(row, columnIndexMap, "MedicalFlag", formatter);
                String finalAmount = getValue(row, columnIndexMap, "FinalAmount", formatter);
                String receiptDate = getValue(row, columnIndexMap, "ReceiptDate", formatter);
                String chequeNo = getValue(row, columnIndexMap, "ChequeNo", formatter);
                String chequeType = getValue(row, columnIndexMap, "ChequeType", formatter);
                String nmCode = getValue(row, columnIndexMap, "NMCode", formatter);
                String authCode = getValue(row, columnIndexMap, "AuthCode", formatter);
                String holdReason = getValue(row, columnIndexMap, "HoldReason", formatter);
                String prn = getValue(row, columnIndexMap, "PRN", formatter);
               // String finalRemarks = getValue(row, columnIndexMap, "FinalRemarks", formatter);
                String assignmentRemark = getValue(row, columnIndexMap, "AssignmentRemark", formatter);
                String stp = getValue(row, columnIndexMap, "STP", formatter);
                String cordyPrn = getValue(row, columnIndexMap, "CordyPRN", formatter);
                String status = getValue(row, columnIndexMap, "Status", formatter);
                String vendor = getValue(row, columnIndexMap, "Vendor", formatter);
                
                // Extra columns
                String xx = getValue(row, columnIndexMap, "xx", formatter);
                String xxx = getValue(row, columnIndexMap, "xxx", formatter);
                String blankColumn = getValue(row, columnIndexMap, "-", formatter); // handles "-"
                
                String finalRemarks = getValue(row, columnIndexMap, "FinalRemark", formatter);
            //    Integer idx = columnIndexMap.get("finalremark"); XSSFCell cell = row.getCell(idx);
            //   String finalRemarks = cell == null ? "" : cell.toString().trim(); 
                
                nbrUploadService.insertcncreportpbcasesNbr(
                        callid, recvdDateTime, currentDate, days, callType, contactedBy, subType,
                        callCategory, policyNo, owner, source, callDesc, custID, applicationNo,
                        callStatus, tat, expectedClosureDateTime, recvdBy, recvdTime, reference,
                        prodCode, nri, agentID, advisorName, policyStatus, greenChannelPartner,
                        lot, clientId, clientName, policyStatusNew, lpSAmount, medicalCharges,
                        medicalFlag, finalAmount, receiptDate, chequeNo, chequeType, nmCode,
                        authCode, holdReason, prn, finalRemarks, assignmentRemark, stp,
                        cordyPrn, status, vendor, xx, xxx, blankColumn,
                        paramList);
            }

            nbrUploadService.insertcncreportpbcasesNbr(paramList, s);

            jdbctemplate.update(
                    "update [payout].[dbo].[Nbr_FileName] set flag='N' where [FileName]='CNC Report Same Day'");

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "cncsamedaysucess";
    }
}