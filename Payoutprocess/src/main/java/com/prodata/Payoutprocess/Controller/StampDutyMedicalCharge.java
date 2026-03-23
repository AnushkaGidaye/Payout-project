package com.prodata.Payoutprocess.Controller;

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

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                if (row == null) {
                    continue;
                }

                String policyNo = formatter.formatCellValue(row.getCell(0));
                String stampDuty = formatter.formatCellValue(row.getCell(1));
                String medical = formatter.formatCellValue(row.getCell(2));

                freelookUploadService.insertPolicyCharges(
                        policyNo,
                        stampDuty,
                        medical,
                        paramList
                );
            }

            freelookUploadService.insertPolicyCharges(paramList, s);

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "StampDutyMedicalCharge";
    }
}