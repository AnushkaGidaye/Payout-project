package com.prodata.Payoutprocess.Cncbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.FreelookUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;


@Service
public class ATSBOUpload implements UploadProcessor {

	@Autowired
    FreelookUploadService freelookUploadService;

    @Override
    public String processFile(MultipartFile file, HttpSession s) {
    	DataFormatter formatter = new DataFormatter();
    	Cell cell = null;
		String value = formatter.formatCellValue(cell);
    	System.out.println(value);

        try {

            XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();

            for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

                XSSFRow row = sheet.getRow(rowIndx);

                String contractNumber = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
                String applicationNumber = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
                String customerClientNumber = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
                String customerFirstName = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
                String customerLastName = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
                String loanAccountNumber = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
                DataFormatter formatter1 = new DataFormatter();
                String baseSumAssurance = row.getCell(6) == null ? "" : formatter1.formatCellValue(row.getCell(6));

				freelookUploadService.insertATSBOUpload(
						contractNumber,
                		applicationNumber,
                        customerClientNumber,
                        customerFirstName,
                        customerLastName,
                        loanAccountNumber,
                        baseSumAssurance,
                        paramList
                );
            }

            freelookUploadService.insertATSBOUpload(paramList, s);

        } catch (Exception e) {
            e.printStackTrace();
            return "column";
        }

        return "ATSBOSucess";
    }
}