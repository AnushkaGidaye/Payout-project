package com.prodata.Payoutprocess.Cncbased;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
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
public class ReconReplyChequeController implements UploadProcessor {

	@Autowired
	BoUploadService Bouploadservice;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = workbook.getSheetAt(0);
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
				if (row.getCell(0) == null)
					break;
//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
//                String callId  = row.getCell(1) == null ? "": row.getCell(1).getStringCellValue();
//				String paymentRequestNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
//				String chequeDate =  row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
//				String chequeNo =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
//				String chequeDateF = row.getCell(5) == null ? "": row.getCell(5).getStringCellValue();
//				String customerName = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//				String clientID = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
//				String amt = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
//                String reconStatus = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
			     
//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();

				Date date = row.getCell(0).getDateCellValue();
//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
                String callId = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
				String paymentRequestNo = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
//				BigInteger paymentRequestNo = "".equals(payReqStr) || payReqStr == null
//						|| "#NA".equalsIgnoreCase(payReqStr)||"#N/A".equalsIgnoreCase(payReqStr) ? null : new BigInteger(payReqStr);
				String chequeDate =  row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();

//				Date chequeDate = row.getCell(3).getDateCellValue();
				String chequeNoStr = row.getCell(4).getRawValue();
//				BigInteger chequeNo = "".equals(chequeNoStr) || chequeNoStr == null
//						|| "#NA".equalsIgnoreCase(chequeNoStr)||"#N/A".equalsIgnoreCase(chequeNoStr) ? null : new BigInteger(chequeNoStr);
				String chequeNo =  row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();

				String chequeDateF = row.getCell(5).getRawValue();
				String customerName;
				if(row.getCell(6).getRawValue().equalsIgnoreCase("#N/A")) customerName = "#N/A";
				else
				customerName = row.getCell(6) == null ? ""  : row.getCell(6).getStringCellValue();
				String clientIDstr = row.getCell(7).getRawValue();
				BigInteger clientID = "".equals(clientIDstr) || clientIDstr == null
						|| "#NA".equalsIgnoreCase(clientIDstr) ||"#N/A".equalsIgnoreCase(clientIDstr) ? null : new BigInteger(clientIDstr);
				String amtstr = row.getCell(8).getRawValue();
				Double amt = "".equals(amtstr) || amtstr == null
						|| "#NA".equalsIgnoreCase(amtstr) ||"#N/A".equalsIgnoreCase(amtstr) ? null :  new Double(amtstr);
//				Double amt = row.getCell(8).getNumericCellValue();
//				double amt = DoparseDoubleuble.(row.getCell(8).getStringCellValue());
		
				String reconStatus = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();

				Bouploadservice.insertReconTeamReply(date, callId, paymentRequestNo, chequeDate, chequeNo, chequeDateF,
						customerName, clientID, amt, reconStatus, paramList);

			}

			Bouploadservice.insertReconTeamReply(paramList, s);

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "reconsucess";
	}

}
