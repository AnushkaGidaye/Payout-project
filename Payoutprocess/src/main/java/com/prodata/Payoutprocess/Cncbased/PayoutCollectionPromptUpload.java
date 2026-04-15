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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class PayoutCollectionPromptUpload implements UploadProcessor {

    @Autowired
    FreelookUploadService freelookUploadService;

    @Autowired
    JdbcTemplate jdbctemplate;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);
                if (row == null)
                    continue;

                String contractNumber = row.getCell(0) == null ? "" : row.getCell(0).toString().trim();
                String receiptNumber = row.getCell(1) == null ? "" : row.getCell(1).toString().trim();
                String custFullName = row.getCell(2) == null ? "" : row.getCell(2).toString().trim();
                String payType = row.getCell(3) == null ? "" : row.getCell(3).toString().trim();
                String receiptDate = row.getCell(4) == null ? "" : row.getCell(4).toString().trim();
                String origAmount = row.getCell(5) == null ? "" : row.getCell(5).toString().trim();
                String chequeNumber = row.getCell(6) == null ? "" : row.getCell(6).toString().trim();
                String chequeDate = row.getCell(7) == null ? "" : row.getCell(7).toString().trim();
                String chequeType = row.getCell(8) == null ? "" : row.getCell(8).toString().trim();
                String bankCode = row.getCell(9) == null ? "" : row.getCell(9).toString().trim();
                String moneyRealizationDate = row.getCell(10) == null ? "" : row.getCell(10).toString().trim();
                String reverseRept = row.getCell(11) == null ? "" : row.getCell(11).toString().trim();

                freelookUploadService.insertpayoutcollection(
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

            freelookUploadService.insertpayoutcollection(paramList, s);

            jdbctemplate.update(
                    "update [payout].[dbo].[freelook_FileName] set flag='N' where [FileName]='Payout_Collection_Prompt'");

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "payoutcollectionsucess";
    }
}