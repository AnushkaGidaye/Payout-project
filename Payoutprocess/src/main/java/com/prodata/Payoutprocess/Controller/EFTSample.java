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
public class EFTSample implements UploadProcessor {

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

                String subtype = formatter.formatCellValue(row.getCell(0));
                String callId = formatter.formatCellValue(row.getCell(1));
                String policyNo = formatter.formatCellValue(row.getCell(2));
                String custId = formatter.formatCellValue(row.getCell(3));
                String applicationNo = formatter.formatCellValue(row.getCell(4));
                String ownerName = formatter.formatCellValue(row.getCell(5));
                String lps = formatter.formatCellValue(row.getCell(6));
                String stampDuty = formatter.formatCellValue(row.getCell(7));
                String medical = formatter.formatCellValue(row.getCell(8));
                String finalAmount = formatter.formatCellValue(row.getCell(9));
                String collAmt = formatter.formatCellValue(row.getCell(10));
                String x = formatter.formatCellValue(row.getCell(11));
                String authCode = formatter.formatCellValue(row.getCell(12));
                String chequeType = formatter.formatCellValue(row.getCell(13));
                String nmCode = formatter.formatCellValue(row.getCell(14));
                String remark = formatter.formatCellValue(row.getCell(15));
                String prn = formatter.formatCellValue(row.getCell(16));

                freelookUploadService.insertEFT(
                        subtype, callId, policyNo, custId, applicationNo, ownerName, lps,
                        stampDuty, medical, finalAmount, collAmt, x, authCode,
                        chequeType, nmCode, remark, prn, paramList
                );
            }

            freelookUploadService.insertEFT(paramList, s);

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "EFTSample";
    }
}