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
public class callclosedupload implements UploadProcessor {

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

                String callId = formatter.formatCellValue(row.getCell(0));
                String callType = formatter.formatCellValue(row.getCell(1));
                String tracker = formatter.formatCellValue(row.getCell(2));
                String callStatus = formatter.formatCellValue(row.getCell(3));
                String closedBy = formatter.formatCellValue(row.getCell(4));
                String closedDate = formatter.formatCellValue(row.getCell(5));
                String recvdBy = formatter.formatCellValue(row.getCell(6));
                String subType = formatter.formatCellValue(row.getCell(7));
                String commitTAT = formatter.formatCellValue(row.getCell(8));
                String originalTat = formatter.formatCellValue(row.getCell(9));
                String closeReason = formatter.formatCellValue(row.getCell(10));
                String location1 = formatter.formatCellValue(row.getCell(11));
                String owner = formatter.formatCellValue(row.getCell(12));
                String defectReason = formatter.formatCellValue(row.getCell(13));
                String callCategory = formatter.formatCellValue(row.getCell(14));
                String custId = formatter.formatCellValue(row.getCell(15));
                String custType = formatter.formatCellValue(row.getCell(16));
                String applicationNo = formatter.formatCellValue(row.getCell(17));
                String policyNo = formatter.formatCellValue(row.getCell(18));
                String hni = formatter.formatCellValue(row.getCell(19));
                String status = formatter.formatCellValue(row.getCell(20));
                String pruCustId = formatter.formatCellValue(row.getCell(21));
                String agentType = formatter.formatCellValue(row.getCell(22));
                String clientType = formatter.formatCellValue(row.getCell(23));
                String docPin = formatter.formatCellValue(row.getCell(24));
                String callSourceRef = formatter.formatCellValue(row.getCell(25));
                String closureType = formatter.formatCellValue(row.getCell(26));
                String areaCode = formatter.formatCellValue(row.getCell(27));
                String tatDate = formatter.formatCellValue(row.getCell(28));
                String strField2 = formatter.formatCellValue(row.getCell(29));
                String closedTime = formatter.formatCellValue(row.getCell(30));
                String allotedId = formatter.formatCellValue(row.getCell(31));
                String recvdTime = formatter.formatCellValue(row.getCell(32));
                String reopenedBy = formatter.formatCellValue(row.getCell(33));
                String reopenedDateTime = formatter.formatCellValue(row.getCell(34));
                String reopenedClosedBy = formatter.formatCellValue(row.getCell(35));
                String reopenedClosedDateTime = formatter.formatCellValue(row.getCell(36));
                String sentDt = formatter.formatCellValue(row.getCell(37));
                String recdDt = formatter.formatCellValue(row.getCell(38));

                freelookUploadService.insertcallclosedupload(
                        callId, callType, tracker, callStatus, closedBy, closedDate,
                        recvdBy, subType, commitTAT, originalTat, closeReason,
                        location1, owner, defectReason, callCategory, custId,
                        custType, applicationNo, policyNo, hni, status,
                        pruCustId, agentType, clientType, docPin, callSourceRef,
                        closureType, areaCode, tatDate, strField2, closedTime,
                        allotedId, recvdTime, reopenedBy, reopenedDateTime,
                        reopenedClosedBy, reopenedClosedDateTime, sentDt, recdDt,
                        paramList
                );
            }

            freelookUploadService.insertcallclosedupload(paramList, s);

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "callclosedSuccess";
    }
}