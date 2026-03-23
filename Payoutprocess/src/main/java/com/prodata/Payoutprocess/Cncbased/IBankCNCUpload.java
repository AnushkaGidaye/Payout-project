package com.prodata.Payoutprocess.Cncbased;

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
public class IBankCNCUpload implements UploadProcessor {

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

                String recvDate = formatter.formatCellValue(row.getCell(0));
                String callType = formatter.formatCellValue(row.getCell(1));
                String subType = formatter.formatCellValue(row.getCell(2));
                String callCategory = formatter.formatCellValue(row.getCell(3));
                String callId = formatter.formatCellValue(row.getCell(4));
                String policyNo = formatter.formatCellValue(row.getCell(5));
                String ownerNew = formatter.formatCellValue(row.getCell(6));
                String callSource = formatter.formatCellValue(row.getCell(7));
                String location1 = formatter.formatCellValue(row.getCell(8));
                String state = formatter.formatCellValue(row.getCell(9));
                String callDesc = formatter.formatCellValue(row.getCell(10));
                String custId = formatter.formatCellValue(row.getCell(11));
                String applicationNo = formatter.formatCellValue(row.getCell(12));
                String callStatus = formatter.formatCellValue(row.getCell(13));
                String expectedCloserDate = formatter.formatCellValue(row.getCell(14));
                String todaysDate = formatter.formatCellValue(row.getCell(15));
                String commitTat = formatter.formatCellValue(row.getCell(16));
                String days = formatter.formatCellValue(row.getCell(17));
                String aging = formatter.formatCellValue(row.getCell(18));
                String escAge = formatter.formatCellValue(row.getCell(19));
                String tatStatus = formatter.formatCellValue(row.getCell(20));
                String recvdBy = formatter.formatCellValue(row.getCell(21));
                String callSourceRef = formatter.formatCellValue(row.getCell(22));
                String prodCode = formatter.formatCellValue(row.getCell(23));
                String nri = formatter.formatCellValue(row.getCell(24));
                String recvdTime = formatter.formatCellValue(row.getCell(25));
                String callAlerts = formatter.formatCellValue(row.getCell(26));
                String modeOfDispatch = formatter.formatCellValue(row.getCell(27));
                String policyStatus = formatter.formatCellValue(row.getCell(28));
                String expressPayout = formatter.formatCellValue(row.getCell(29));
                String zmastrcd = formatter.formatCellValue(row.getCell(30));
                String longDesc = formatter.formatCellValue(row.getCell(31));
                String lan = formatter.formatCellValue(row.getCell(32));
                String channelDescription = formatter.formatCellValue(row.getCell(33));
                String greenChannelTagging = formatter.formatCellValue(row.getCell(34));

                freelookUploadService.insertIBankCNCUpload(
                        recvDate, callType, subType, callCategory, callId, policyNo, ownerNew,
                        callSource, location1, state, callDesc, custId, applicationNo, callStatus,
                        expectedCloserDate, todaysDate, commitTat, days, aging, escAge, tatStatus,
                        recvdBy, callSourceRef, prodCode, nri, recvdTime, callAlerts, modeOfDispatch,
                        policyStatus, expressPayout, zmastrcd, longDesc, lan, channelDescription,
                        greenChannelTagging, paramList
                );
            }

            freelookUploadService.insertIBankCNCUpload(paramList, s);

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "IBankCNCSuccess";
    }
}