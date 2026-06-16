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

@Service
public class Annuity_EPM_FileExport implements ExportProcessor {

    @Autowired
    AnnuityServices annuityServices;

    @Autowired
    AnnuityRepo annuityRepo;
    
    @Override
    public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
            throws IOException {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Sheet1");

        XSSFRow rowHeader = sheet.createRow(0);

        XSSFCell headerCell1 = rowHeader.createCell(0);
        XSSFCell headerCell2 = rowHeader.createCell(1);
        XSSFCell headerCell3 = rowHeader.createCell(2);
        XSSFCell headerCell4 = rowHeader.createCell(3);
        XSSFCell headerCell5 = rowHeader.createCell(4);
        XSSFCell headerCell6 = rowHeader.createCell(5);
        XSSFCell headerCell7 = rowHeader.createCell(6);
        XSSFCell headerCell8 = rowHeader.createCell(7);
        XSSFCell headerCell9 = rowHeader.createCell(8);
        XSSFCell headerCell10 = rowHeader.createCell(9);
        XSSFCell headerCell11 = rowHeader.createCell(10);
        XSSFCell headerCell12 = rowHeader.createCell(11);
        XSSFCell headerCell13 = rowHeader.createCell(12);
        XSSFCell headerCell14 = rowHeader.createCell(13);
        XSSFCell headerCell15 = rowHeader.createCell(14);
        XSSFCell headerCell16 = rowHeader.createCell(15);
        XSSFCell headerCell17 = rowHeader.createCell(16);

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

        headerCell1.setCellValue("PAYDATE");
        headerCell1.setCellStyle(headerStyle);

        headerCell2.setCellValue("AUTHDATE");
        headerCell2.setCellStyle(headerStyle);

        headerCell3.setCellValue("CLNTNUM");
        headerCell3.setCellStyle(headerStyle);

        headerCell4.setCellValue("REQNNO");
        headerCell4.setCellStyle(headerStyle);

        headerCell5.setCellValue("PAYAMT");
        headerCell5.setCellStyle(headerStyle);

        headerCell6.setCellValue("REQNTYPE");
        headerCell6.setCellStyle(headerStyle);

        headerCell7.setCellValue("CHDRNUM");
        headerCell7.setCellStyle(headerStyle);

        headerCell8.setCellValue("TTMPRCNO");
        headerCell8.setCellStyle(headerStyle);

        headerCell9.setCellValue("SAP NAME");
        headerCell9.setCellStyle(headerStyle);

        headerCell10.setCellValue("PYMTSURC");
        headerCell10.setCellStyle(headerStyle);

        headerCell11.setCellValue("BANKACCKEY");
        headerCell11.setCellStyle(headerStyle);

        headerCell12.setCellValue("BANKDESC");
        headerCell12.setCellStyle(headerStyle);

        headerCell13.setCellValue("BANKKEY");
        headerCell13.setCellStyle(headerStyle);

        headerCell14.setCellValue("IFSC");
        headerCell14.setCellStyle(headerStyle);

        headerCell15.setCellValue("Calldesc");
        headerCell15.setCellStyle(headerStyle);

        headerCell16.setCellValue("RecvdDateDateFormat");
        headerCell16.setCellStyle(headerStyle);

        headerCell17.setCellValue("EPM A/c");
        headerCell17.setCellStyle(headerStyle);

        // DATA

        List<Export_AnnuityFile> transactionList =annuityRepo.annuityEPMFile(startdate, enddate);
        for (int row = 1; row <= transactionList.size(); row++) {

            XSSFRow empDataRow = sheet.createRow(row);

            XSSFCell paydate = empDataRow.createCell(0);
            XSSFCell authdate = empDataRow.createCell(1);
            XSSFCell clntnum = empDataRow.createCell(2);
            XSSFCell reqnno = empDataRow.createCell(3);
            XSSFCell payamt = empDataRow.createCell(4);
            XSSFCell reqntype = empDataRow.createCell(5);
            XSSFCell chdrnum = empDataRow.createCell(6);
            XSSFCell ttmprcno = empDataRow.createCell(7);
            XSSFCell sapname = empDataRow.createCell(8);
            XSSFCell pymtsurc = empDataRow.createCell(9);
            XSSFCell bankacckey = empDataRow.createCell(10);
            XSSFCell bankdesc = empDataRow.createCell(11);
            XSSFCell bankkey = empDataRow.createCell(12);
            XSSFCell ifsc = empDataRow.createCell(13);
            XSSFCell calldesc = empDataRow.createCell(14);
            XSSFCell recvdDate = empDataRow.createCell(15);
            XSSFCell epmAcc = empDataRow.createCell(16);

            paydate.setCellValue(transactionList.get(row - 1).getPayDate());
            authdate.setCellValue(transactionList.get(row - 1).getAuthDate());
            clntnum.setCellValue(transactionList.get(row - 1).getClntnum());
            reqnno.setCellValue(transactionList.get(row - 1).getReqnno());
            payamt.setCellValue(transactionList.get(row - 1).getPayamt());
            reqntype.setCellValue(transactionList.get(row - 1).getReqntype());
            chdrnum.setCellValue(transactionList.get(row - 1).getChdrnum());
            ttmprcno.setCellValue(transactionList.get(row - 1).getTtmprcno());
            sapname.setCellValue(transactionList.get(row - 1).getSapName());
            pymtsurc.setCellValue(transactionList.get(row - 1).getPymtsurc());
            bankacckey.setCellValue(transactionList.get(row - 1).getBankacckey());
            bankdesc.setCellValue(transactionList.get(row - 1).getBankdesc());
            bankkey.setCellValue(transactionList.get(row - 1).getBankkey());
            ifsc.setCellValue(transactionList.get(row - 1).getIfsc());
            calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
            
            String calldescText =
                    transactionList.get(row - 1).getCalldesc();

            String accountNo = "";

            if (calldescText != null &&
                calldescText.contains("Account NO:")) {

                int start =
                    calldescText.indexOf("Account NO:")
                    + "Account NO:".length();

                String temp =
                    calldescText.substring(start).trim();

                // sirf numbers extract
                String numbers =
                    temp.replaceAll("[^0-9]", " ").trim();

                if (!numbers.isEmpty()) {

                    accountNo =
                        numbers.split("\\s+")[0];
                }
            }

            epmAcc.setCellValue(accountNo);
            recvdDate.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());

            paydate.setCellStyle(dataStyle);
            authdate.setCellStyle(dataStyle);
            clntnum.setCellStyle(dataStyle);
            reqnno.setCellStyle(dataStyle);
            payamt.setCellStyle(dataStyle);
            reqntype.setCellStyle(dataStyle);
            chdrnum.setCellStyle(dataStyle);
            ttmprcno.setCellStyle(dataStyle);
            sapname.setCellStyle(dataStyle);
            pymtsurc.setCellStyle(dataStyle);
            bankacckey.setCellStyle(dataStyle);
            bankdesc.setCellStyle(dataStyle);
            bankkey.setCellStyle(dataStyle);
            ifsc.setCellStyle(dataStyle);
            calldesc.setCellStyle(dataStyle);
            recvdDate.setCellStyle(dataStyle);
            epmAcc.setCellStyle(dataStyle);
        }

        Date date = Calendar.getInstance().getTime();
        DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
        String today = Formatter.format(date);

        try (FileOutputStream outputStream = new FileOutputStream(
        		"//192.168.6.211//upload/Annuity/Annuity_EPM_FileExport_" + today + ".xlsx")) {

            workbook.write(outputStream);

//            String fileName = "C:\\Output\\Annuity_EPM_FileExport_" + today + ".xlsx";
            String fileName="//192.168.6.211//upload/Annuity/Annuity_EPM_FileExport_" + today + ".xlsx"; 


            File file = new File(fileName);

            outputStream.flush();
            outputStream.close();

            InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment;filename=" + file.getName())
                    .contentLength(file.length())
                    .body(resource);
        }
    }



}