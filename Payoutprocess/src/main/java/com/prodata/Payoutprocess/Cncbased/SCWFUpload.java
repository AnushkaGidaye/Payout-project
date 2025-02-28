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

import com.prodata.Payoutprocess.Service.BoUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class SCWFUpload implements UploadProcessor {

	@Autowired
	BoUploadService Bouplservice;

//	String fileHeaders[] = { "Status", "Run Date", "Start Time", "End Time", "Messages" };

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheet("SCWF Output");
			List<String> excelColums = new ArrayList<String>();
			XSSFRow headerRow = sheet.getRow(0);
			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
			}

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {

				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String status = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
				String runDate = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String startTime = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
				String endTime =  row.getCell(3) == null ? "": row.getCell(3).getStringCellValue();
				String messages =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
				String messageData = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
				String contract = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue(); 
				String trn1 = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
				String trnNum1 = null, trnAmt1 = null;
				if(trn1 != null) {
					String[] trnArr1 = trn1.split(" ");
					trnNum1 = trnArr1[0];
					trnAmt1= trnArr1[trnArr1.length -1 ];
				}
				
				
				String trn2 = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue().trim();
				String trnNum2 = null, trnAmt2 = null;
				if(trn1 != null) {
					String[] trnArr2 = trn2.split(" ");
					trnNum2 = trnArr2[0];
					trnAmt2= trnArr2[trnArr2.length -1 ];
				}
				String trn3 = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue().trim();
				String trnNum3= null, trnAmt3= null;
				if(trn1 != null) {
					String[] trnArr3 = trn3.split(" ");
					trnNum3 = trnArr3[0];
					trnAmt3= trnArr3[trnArr3.length -1 ];
				}
				String trn4 = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue().trim();
				String trnNum4= null, trnAmt4= null;
				if(trn1 != null) {
					String[] trnArr4 = trn4.split(" ");
					trnNum4 = trnArr4[0];
					trnAmt4= trnArr4[trnArr4.length -1 ];
				}
				
				
				String trn5 = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue().trim();
				String trnNum5= null, trnAmt5= null;
				if(trn1 != null) {
					String[] trnArr5 = trn5.split(" ");
					trnNum5 = trnArr5[0];
					trnAmt5= trnArr5[trnArr5.length -1 ];
				}

				
				Bouplservice.insertscwf(status,runDate, startTime, endTime, messages, messageData,contract,trn1,trnNum1,trnAmt1,trn2,trnNum2,trnAmt2,trn3
						,trnNum3 ,trnAmt3,trn4,trnNum4,trnAmt4,trn5,trnNum5,trnAmt5,paramList);
			}

			Bouplservice.insertscwf(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "scwf sucess";
	}

//	public boolean validateHeader(List<String> allHeader) {
//		for (String header : fileHeaders) {
//			if (!allHeader.contains(header)) {
//				return false;
//			}
//		}
//		return true;
//	}

}
