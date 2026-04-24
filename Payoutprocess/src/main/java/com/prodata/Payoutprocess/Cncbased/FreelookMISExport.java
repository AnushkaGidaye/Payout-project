package com.prodata.Payoutprocess.Cncbased;

// ✅ IMPORTS
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;
import org.apache.poi.ss.usermodel.Font;

@Service
public class FreelookMISExport implements ExportProcessor {

    @Autowired
    FreelookRepo freelookRepo;

    @Override
    public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
            throws IOException {

        XSSFWorkbook workbook = new XSSFWorkbook();

        // ✅ 2 Sheets
        XSSFSheet sheet = workbook.createSheet("All Data");
        XSSFSheet closedSheet = workbook.createSheet("Call Closed");

        // ✅ Fonts
        XSSFFont font = workbook.createFont();
        font.setFontName("Calibri");
        font.setFontHeightInPoints((short) 11);
        font.setBold(true);

        XSSFFont font1 = workbook.createFont();
        font1.setFontName("Calibri");
        font1.setColor(IndexedColors.WHITE.getIndex());
        font1.setFontHeightInPoints((short) 11);
        font1.setBold(true);

        // ✅ Styles
        DataFormat fmt = workbook.createDataFormat();

        CellStyle headerStyle = workbook.createCellStyle();

     // Font (WHITE + BOLD)
        Font headerFont = workbook.createFont();
        headerFont.setFontName("Calibri");
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);

        headerStyle.setFont(headerFont);

     // Background Color (BLUE)
     headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());

     // ⚠️ MOST IMPORTANT LINE (ye missing thi)
     headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

     // Borders
     headerStyle.setBorderTop(CellStyle.BORDER_THIN);
     headerStyle.setBorderBottom(CellStyle.BORDER_THIN);
     headerStyle.setBorderRight(CellStyle.BORDER_THIN);
     headerStyle.setBorderLeft(CellStyle.BORDER_THIN);

        // ✅ Headers
        String[] headers = {
                "Received date","Call log date","Call type","Sub type","Call category","Call ID",
                "Policy no","Owner","Call source","Location1","State","Cust id","Application no",
                "Expected Closer Date","Day","Day Ageing","R0 ecvdby","Callsourceref","Prodcode","Nri",
                "Owner Name","Cheque Type","Policy Status","sum assured","**","Hold Reason",
                "Hold Release date","LPS","Stamp duty","Medical","Final Amount","PRN","PRN cre.date",
                "Assignment Remarks","Final Remarks","Remark","Call closed date","EFT/Non EFT",
                "Assignment date","Hold Call id 1","Hold Department","Hold Date","Call Received by",
                "PB cases","Reversal Reason","Channel","Delay Reason","Ownership"
        };

        // ✅ Header rows
        XSSFRow header1 = sheet.createRow(0);
        XSSFRow header2 = closedSheet.createRow(0);

        for (int i = 0; i < headers.length; i++) {
            XSSFCell c1 = header1.createCell(i);
            c1.setCellValue(headers[i]);
            c1.setCellStyle(headerStyle);

            XSSFCell c2 = header2.createCell(i);
            c2.setCellValue(headers[i]);
            c2.setCellStyle(headerStyle);
        }

        // ✅ Fetch Data
        List<FreelookModel> list = freelookRepo.MISExport(startdate, enddate);

        int rowNum1 = 1;
        int rowNum2 = 1;

        for (FreelookModel data : list) {

            // 🔹 All Data Sheet
            XSSFRow row1 = sheet.createRow(rowNum1++);
            CellStyle dataStyle = null;
			fillRow(row1, data, dataStyle);

            // 🔹 Call Closed Sheet
            if ("Call Closed".equalsIgnoreCase(data.getCurrent_Status())) {
                XSSFRow row2 = closedSheet.createRow(rowNum2++);
                fillRow(row2, data, dataStyle);
            }
        }

        // ✅ Save File
        Date date = Calendar.getInstance().getTime();
        DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        String today = df.format(date);
        String filePath="//192.168.6.211//upload/payout/Cncbased Export/FL-CFI/MIS " + today + ".xlsx"; {
//        String filePath = "C:\\Output\\FreelookMISExport_" + today + ".xlsx";

        try (FileOutputStream out = new FileOutputStream(filePath)) {
            workbook.write(out);
        }

        File file = new File(filePath);
        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
                .contentLength(file.length())
                .body(resource);
    }
    }

    // ✅ Common Method
    private void fillRow(XSSFRow row, FreelookModel data, CellStyle style) {

        row.createCell(0).setCellValue(data.getRecvddatedateformat());
        row.createCell(1).setCellValue(data.getCallLogDate());
        row.createCell(2).setCellValue(data.getCalltype());
        row.createCell(3).setCellValue(data.getSubtype());
        row.createCell(4).setCellValue(data.getCallcategory());
        row.createCell(5).setCellValue(data.getCallid());
        row.createCell(6).setCellValue(data.getPolicyno());
        row.createCell(7).setCellValue(data.getOwner());
        row.createCell(8).setCellValue(data.getCallsource());
        row.createCell(9).setCellValue(data.getLocation1());
        row.createCell(10).setCellValue(data.getState());
        row.createCell(11).setCellValue(data.getCustid());
        row.createCell(12).setCellValue(data.getApplicationno());
        row.createCell(13).setCellValue(data.getExpectedclosuredatetime());
        row.createCell(14).setCellValue(data.getDays());
        row.createCell(15).setCellValue(data.getDayAgeing());
        row.createCell(16).setCellValue(data.getRecvdby());
        row.createCell(17).setCellValue(data.getCallsourceref());
        row.createCell(18).setCellValue(data.getProdcode());
        row.createCell(19).setCellValue(data.getNri());
        row.createCell(20).setCellValue(data.getOwner());
        row.createCell(21).setCellValue(data.getCollectionCheque_Type());
        row.createCell(22).setCellValue(data.getContractPolicy_status());
        row.createCell(23).setCellValue(data.getSumAssured());
        row.createCell(24).setCellValue("**");
        row.createCell(25).setCellValue(data.getHoldReason());
        row.createCell(26).setCellValue(data.getHoldDate());
        row.createCell(27).setCellValue(data.getContractSuspence_amount());
        row.createCell(28).setCellValue(data.getStampDuty());
        row.createCell(29).setCellValue(data.getMedicalCharges());
        row.createCell(30).setCellValue(data.getCollectionOrig_Amount());
        row.createCell(31).setCellValue(data.getPrn());
        row.createCell(32).setCellValue(data.getPrnCreatedDate());
        row.createCell(33).setCellValue(data.getFinalRemarkDate());
        row.createCell(34).setCellValue(data.getAssignmentRemark());
        row.createCell(35).setCellValue(data.getRemark());
        row.createCell(36).setCellValue(data.getCallCloseDate());
        row.createCell(37).setCellValue(data.getEftNonEft());
        row.createCell(38).setCellValue(data.getAssignmentDate());
        row.createCell(39).setCellValue(data.getHoldcallid());
        row.createCell(40).setCellValue(data.getHoldDepartment());
        row.createCell(41).setCellValue(data.getHoldDate());
        row.createCell(42).setCellValue(data.getRecvdby());
        row.createCell(43).setCellValue(data.getPbCases());
        row.createCell(44).setCellValue(data.getDelayReason());
        row.createCell(45).setCellValue(data.getChannel());
        row.createCell(46).setCellValue(data.getDelayReason());
        row.createCell(47).setCellValue(data.getOwnership());

        for (int i = 0; i < 48; i++) {
            row.getCell(i).setCellStyle(style);
        }
    }
}