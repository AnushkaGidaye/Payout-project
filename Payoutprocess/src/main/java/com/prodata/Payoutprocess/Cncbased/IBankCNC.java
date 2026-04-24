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

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class IBankCNC implements UploadProcessor {

    @Autowired
    FreelookUploadService freelookUploadService;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                String recvDate = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
                String callType = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
                String subType = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
                String callCategory = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
                String callId = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
                String policyNo = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
                String ownerNew = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
                String callSource = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
                String location1 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
                String state = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
                String callDesc = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
                String custId = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
                String applicationNo = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
                String callStatus = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
                String expectedCloserDate = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
                String todaysDate = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
                String commitTat = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
                String days = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
                String aging = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
                String escAge = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
                String tatStatus = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
                String recvdBy = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
                String callSourceRef = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
                String prodCode = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
                String nri = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
                String recvdTime = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
                String callAlerts = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
                String modeOfDispatch = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
                String policyStatus = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
                String expressPayout = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
                String zmastrcd = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
                String longDesc = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
                String lan = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
                String channelDescription = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
                String greenChannelTagging = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();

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