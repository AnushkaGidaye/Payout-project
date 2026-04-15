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
public class NbrPayoutContractLevelPrompt implements UploadProcessor {

    @Autowired
    NbrUploadService nbrUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter(); // 🔥 IMPORTANT

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);
                if (row == null) continue;

                // ✅ SAFE DATA FETCH (NO NPE EVER)
                String contractNo = formatter.formatCellValue(row.getCell(0));
                String assigneeId = formatter.formatCellValue(row.getCell(1));
                String assigneeName = formatter.formatCellValue(row.getCell(2));
                String clientNumber = formatter.formatCellValue(row.getCell(3));
                String policyStatus = formatter.formatCellValue(row.getCell(4));

                String suspenseStr = formatter.formatCellValue(row.getCell(5));
                Double suspenseAmount = (suspenseStr == null || suspenseStr.isEmpty()) ? 0.0 : Double.parseDouble(suspenseStr);

                String custFullName = formatter.formatCellValue(row.getCell(6));
                String custIndicator = formatter.formatCellValue(row.getCell(7));

                String dateOfDeath = formatter.formatCellValue(row.getCell(8));
                if (dateOfDeath != null && dateOfDeath.trim().isEmpty()) {
                    dateOfDeath = null;
                }

                String productCode = formatter.formatCellValue(row.getCell(9));
                String statCode = formatter.formatCellValue(row.getCell(10));

                // 🔥 SERVICE CALL (NO NULL CRASH)
                nbrUploadService.insertpayoutcontract(
                        contractNo, assigneeId, assigneeName, clientNumber, policyStatus,
                        suspenseAmount, custFullName, custIndicator, dateOfDeath,
                        productCode, statCode, paramList
                );
            }

            nbrUploadService.insertpayoutcontract(paramList, s);

            jdbctemplate.update(
                    "UPDATE [payout].[dbo].[Nbr_FileName] SET flag='N' WHERE FileName='Payout_Contract_Level_Prompt'"
            );

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "payoutcontractsucess";
    }
}