package com.prodata.Payoutprocess.Companyinitiated;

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
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.apache.poi.ss.usermodel.DataFormatter;

import com.prodata.Payoutprocess.Service.AnnuityServices;
import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.Export_AnnuityFile;
import com.prodata.Payoutprocess.repo.AnnuityRepo;
import com.prodata.Payoutprocess.model.Annuity_MIS_FileExport;

@Service
public class Annuity_MIS_Exportfile implements ExportProcessor {

    @Autowired
    AnnuityServices annuityServices;

    @Autowired
    AnnuityRepo annuityRepo;
    
    @Override
    public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
            throws IOException {
    	
        System.out.println("===== INSIDE MIS FILEEXPORT =====");

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Sheet1");

        XSSFRow rowHeader = sheet.createRow(0);

        XSSFCell headerCell1 = rowHeader.createCell(0);
        XSSFCell headerCell2 = rowHeader.createCell(1);
        XSSFCell headerCell3 = rowHeader.createCell(2);
        XSSFCell headerCell4 = rowHeader.createCell(3);
        XSSFCell headerCell5 = rowHeader.createCell(4);
        XSSFCell headerCell6 = rowHeader.createCell(5);

        XSSFFont font = workbook.createFont();
        font.setFontName("Calibri");
        font.setFontHeightInPoints((short) 11);

        XSSFFont font1 = workbook.createFont();
        font1.setFontName("Calibri");
        font1.setFontHeightInPoints((short) 11);
        font1.setBold(true);

        DataFormat fmt2 = workbook.createDataFormat();

        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setDataFormat(fmt2.getFormat("@"));

        XSSFCellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFont(font1);
        headerStyle.setDataFormat(fmt2.getFormat("@"));
        headerStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
        headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);

        XSSFCellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setFont(font);
        dataStyle.setDataFormat(fmt2.getFormat("@"));
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);

        // HEADER NAMES

        headerCell1.setCellValue("Cont_no");
        headerCell1.setCellStyle(headerStyle);

        headerCell2.setCellValue("Date");
        headerCell2.setCellStyle(headerStyle);

        headerCell3.setCellValue("Client_ID");
        headerCell3.setCellStyle(headerStyle);

        headerCell4.setCellValue("PRN");
        headerCell4.setCellStyle(headerStyle);

        headerCell5.setCellValue("Amt");
        headerCell5.setCellStyle(headerStyle);

        headerCell6.setCellValue("mode");
        headerCell6.setCellStyle(headerStyle);


        
        // DATA

        List<Export_AnnuityFile> transactionList = annuityRepo.annuityMISFile(startdate, enddate); 
        
        System.out.println("transactionList size = " + transactionList.size());
        for (int row = 1; row <= transactionList.size(); row++) {

            XSSFRow empDataRow = sheet.createRow(row);

            XSSFCell Cont_no = empDataRow.createCell(0);
            XSSFCell Date = empDataRow.createCell(1);
            XSSFCell Client_ID = empDataRow.createCell(2);
            XSSFCell PRN = empDataRow.createCell(3);
            XSSFCell amt = empDataRow.createCell(4);
            XSSFCell mode = empDataRow.createCell(5);
            
            
            Cont_no.setCellValue(transactionList.get(row - 1).getContNo());
            Date.setCellValue(transactionList.get(row - 1).getDate());
            Client_ID.setCellValue(transactionList.get(row - 1).getClientId());
            PRN.setCellValue(transactionList.get(row - 1).getPrn());
            amt.setCellValue(transactionList.get(row - 1).getAmt());
            mode.setCellValue(transactionList.get(row - 1).getMode());

            Cont_no.setCellStyle(dataStyle);
            Date.setCellStyle(dataStyle);
            Client_ID.setCellStyle(dataStyle);
            PRN.setCellStyle(dataStyle);
            amt.setCellStyle(dataStyle);
            mode.setCellStyle(dataStyle);
            
            
            System.out.println("transactionList size = " + transactionList.size());

            Date date = Calendar.getInstance().getTime();
            DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
            String today = Formatter.format(date);

            String fileName = "C:\\Output\\Annuity_MIS_FileExport_" + today + ".xlsx";

            try (FileOutputStream outputStream = new FileOutputStream(fileName)) {

                workbook.write(outputStream);
                outputStream.flush();
            }

            File file = new File(fileName);

            System.out.println("File Created : " + file.getAbsolutePath());
            System.out.println("File Exists : " + file.exists());

            InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=" + file.getName())
                    .contentLength(file.length())
                    .body(resource);

//        Date date = Calendar.getInstance().getTime();
//        DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
//        String today = Formatter.format(date);

//        try (FileOutputStream outputStream = new FileOutputStream(
//                "C:\\Output\\Annuity_EPM_FileExport_" + today + ".xlsx")) {
//
//            workbook.write(outputStream);
//
//            String fileName = "C:\\Output\\Annuity_EPM_FileExport_" + today + ".xlsx";
//
//            File file = new File(fileName);
//
//            outputStream.flush();
//            outputStream.close();
//
//            InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
//
//            return ResponseEntity.ok()
//                    .header(HttpHeaders.CONTENT_DISPOSITION,
//                            "attachment;filename=" + file.getName())
//                    .contentLength(file.length())
//                    .body(resource);
        
    }
		return null;



}
}