package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Cell;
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
public class NewMedicalChargesUpload implements UploadProcessor {

    @Autowired
    FreelookUploadService freelookUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            List<String> excelColums = new ArrayList<>();

            XSSFRow headerRow = sheet.getRow(0);

            for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {

                excelColums.add(getCellValue(headerRow.getCell(colIndx), formatter));
            }

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                if (row == null)
                    continue;

                String medicalDescrepanciescode = getCellValue(row.getCell(0), formatter);
                String MedicalCodeDescription = getCellValue(row.getCell(1), formatter);
                String UHC = getCellValue(row.getCell(2), formatter);
                String HA = getCellValue(row.getCell(3), formatter);
                String HI = getCellValue(row.getCell(4), formatter);
                String Gowelnext = getCellValue(row.getCell(5), formatter);
                String CML = getCellValue(row.getCell(6), formatter);
                String visitHealth = getCellValue(row.getCell(7), formatter);
                String dummyCode = getCellValue(row.getCell(8), formatter);

                freelookUploadService.insertNewMedicalCharges(
                        medicalDescrepanciescode,
                        MedicalCodeDescription,
                        UHC,
                        HA,
                        HI,
                        Gowelnext,
                        CML,
                        visitHealth,
                        dummyCode,
                        paramList);
            }

            freelookUploadService.insertNewMedicalCharges(paramList, s);

            jdbctemplate.update(
                    "update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='New Medical Charges updatedV2'");

        } catch (Exception e) {

            e.printStackTrace();
            return "column";
        }

        return "NewMedicalsucess";
    }

    /* -------- SAFE CELL VALUE METHOD -------- */

    private String getCellValue(Cell cell, DataFormatter formatter) {

        try {

            if (cell == null)
                return "";

            return formatter.formatCellValue(cell);

        } catch (Exception e) {

            return "";
        }
    }
}