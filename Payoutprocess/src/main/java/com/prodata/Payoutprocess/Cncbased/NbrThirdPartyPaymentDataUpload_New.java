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
public class NbrThirdPartyPaymentDataUpload_New implements UploadProcessor {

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

            // ✅ HEADER MAP (AUTO MATCH FIX)
            Map<String, Integer> columnMap = new HashMap<>();

            XSSFRow headerRow = sheet.getRow(3);

            	for (int i = 0; i <= headerRow.getLastCellNum(); i++){
                String colName = formatter.formatCellValue(headerRow.getCell(i));

                if (colName != null) {
                    colName = colName.replaceAll("\\s+", "").toLowerCase(); // 🔥 normalization
                    columnMap.put(colName, i);
                }
            }

            List<MapSqlParameterSource> paramList = new ArrayList<>();

            for (int rowIndx = 4; rowIndx <= sheet.getLastRowNum(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);
                if (row == null) continue;

                // ✅ SAFE FETCH METHOD
                String dtlCapxTimestamp = getValue(row, columnMap, "Dtl capxtimestamp", formatter);
                String dtlAction = getValue(row, columnMap, "Dtl capxaction", formatter);
                String applNumber = getValue(row, columnMap, "Applnumber", formatter);
                String chdrNo = getValue(row, columnMap, "Chdrno", formatter);
                String acName = getValue(row, columnMap, "Acname", formatter);
                String genders = getValue(row, columnMap, "Genders", formatter);
                String birthdate = getValue(row, columnMap, "Birthdate", formatter);
                String nation = getValue(row, columnMap, "Nation", formatter);
                String poscode = getValue(row, columnMap, "Poscode", formatter);
                String resCountry = getValue(row, columnMap, "Rescountry", formatter);
                String pep = getValue(row, columnMap, "Pep", formatter);
                String recNumber = getValue(row, columnMap, "Recnumber", formatter);
                String chdrCoy = getValue(row, columnMap, "Chdrcoy", formatter);
                String panCard = getValue(row, columnMap, "Pancard", formatter);
                String ckycNumber = getValue(row, columnMap, "Ckycnumber", formatter);

                // 🔥 FIXED HEADERS (IMPORTANT)
                String userProfile = getValue(row, columnMap, "User Profile", formatter);
                String jobName = getValue(row, columnMap, "Job Name", formatter);
                String dateTime = getValue(row, columnMap, "Datime", formatter);
                String transType = getValue(row, columnMap, "Trans Type", formatter);
                String hashKey = getValue(row, columnMap, "Hashkey", formatter);
                String restartToken = getValue(row, columnMap, "Restart Token", formatter);
                String jobSeqNo = getValue(row, columnMap, "Job Seq No", formatter);
                String creationDate = getValue(row, columnMap, "Creation Date", formatter);
                String lastUpdateDate = getValue(row, columnMap, "Last Update Date", formatter);
                String recentFlag = getValue(row, columnMap, "Recent Flag", formatter);

                nbrUploadService.insertThirdPartyDataNew(
                        dtlCapxTimestamp, dtlAction, applNumber, chdrNo, acName,
                        genders, birthdate, nation, poscode, resCountry,
                        pep, recNumber, chdrCoy, panCard, ckycNumber,
                        userProfile, jobName, dateTime, transType,
                        hashKey, restartToken, jobSeqNo,
                        creationDate, lastUpdateDate, recentFlag,
                        paramList
                );
            }

            nbrUploadService.insertThirdPartyDataNew(paramList, s);

            jdbctemplate.update(
                    "UPDATE [payout].[dbo].[Nbr_FileName] SET flag='N' WHERE FileName='Third Party Payment Data NBR'"
            );

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "thirdpartynewsucess";
    }

    // ✅ COMMON METHOD (NO SHIFT ISSUE EVER)
    private String getValue(XSSFRow row, Map<String, Integer> columnMap, String columnName, DataFormatter formatter) {

        String key = columnName.replaceAll("\\s+", "").toLowerCase(); // same normalization

        Integer index = columnMap.get(key);

        if (index == null) return null;

        return formatter.formatCellValue(row.getCell(index)).trim();
    }
}