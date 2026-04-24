package com.prodata.Payoutprocess.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.ss.usermodel.DataFormatter;

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class StampDutyMedicalCharge implements UploadProcessor {

    @Autowired
    FreelookUploadService freelookUploadService;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            int batchSize = 500; // 🔥 control
            List<MapSqlParameterSource> paramList = new ArrayList<>();

            // 🔥 duplicate avoid
            Set<String> uniquePolicies = new HashSet<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                if (row == null) continue;

                // ✅ columns (EFT style clean mapping)
                String policyNo  = formatter.formatCellValue(row.getCell(0)).trim();
                String stampDuty = formatter.formatCellValue(row.getCell(1)).trim();
                String medical   = formatter.formatCellValue(row.getCell(2)).trim();

                // ✅ skip empty
                if (policyNo.isEmpty()) continue;

                // ✅ duplicate skip
                if (!uniquePolicies.add(policyNo)) continue;

                // ✅ param add
                MapSqlParameterSource param = new MapSqlParameterSource();
                param.addValue("policyNo", policyNo);
                param.addValue("stampDuty", stampDuty);
                param.addValue("medical", medical);

                paramList.add(param);

                // 🔥 batch insert
                if (paramList.size() >= batchSize) {
                    freelookUploadService.insertPolicyCharges(paramList, s);
                    paramList.clear();
                }
            }

            // 🔥 last batch
            if (!paramList.isEmpty()) {
                freelookUploadService.insertPolicyCharges(paramList, s);
                paramList.clear();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "StampDutyMedicalCharge";
    }
}