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
public class NbrPayoutCollectionPromptUpload implements UploadProcessor {

    @Autowired
    NbrUploadService nbrUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

            for (int rowIndx = 1; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                if (row == null)
                    continue;

                String contractNumber = formatter.formatCellValue(row.getCell(0));
                String receiptNumber = formatter.formatCellValue(row.getCell(1));
                String custFullName = formatter.formatCellValue(row.getCell(2));
                String payType = formatter.formatCellValue(row.getCell(3));
                String receiptDate = formatter.formatCellValue(row.getCell(4));
                String origAmount = formatter.formatCellValue(row.getCell(5));
                String chequeNumber = formatter.formatCellValue(row.getCell(6));
                String chequeDate = formatter.formatCellValue(row.getCell(7));
                String chequeType = formatter.formatCellValue(row.getCell(8));
                String bankCode = formatter.formatCellValue(row.getCell(9));
                String moneyRealizationDate = formatter.formatCellValue(row.getCell(10));
                String reverseRept = formatter.formatCellValue(row.getCell(11));

                nbrUploadService.insertpayoutcollection(
                        contractNumber,
                        receiptNumber,
                        custFullName,
                        payType,
                        receiptDate,
                        origAmount,
                        chequeNumber,
                        chequeDate,
                        chequeType,
                        bankCode,
                        moneyRealizationDate,
                        reverseRept,
                        paramList);
            }

        //    workbook.close();

            System.out.println("Records Read : " + paramList.size());

            nbrUploadService.insertpayoutcollection(paramList, s);

            jdbctemplate.update(
                    "UPDATE [payout].[dbo].[Nbr_FileName] " +
                    "SET flag='N' " +
                    "WHERE FileName='Payout_Collection_Prompt'");

        } catch (Exception e) {

            System.out.println("ERROR : " + e.getMessage());
            e.printStackTrace();
            return "column";
        }

        return "payoutcollectionsucess";
    }
}