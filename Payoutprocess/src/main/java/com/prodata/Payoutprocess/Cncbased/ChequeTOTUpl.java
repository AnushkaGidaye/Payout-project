package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.Cncbased_services;
import com.prodata.Payoutprocess.Service.Cncbasedupl_service;
import com.prodata.Payoutprocess.Service.FileProcessor;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service
public class ChequeTOTUpl implements FileProcessor{

	@Autowired
	Cncbasedupl_service cncbaseduplservice;

	@Autowired
	Cncbased_services cncbasedservice;

//	String fileHeaders[] = { "Date", "Customer Name", "PRN No.", "Contract No.","Product code", "Payment Amount", "Net Amt.", "TDS AMT",
//			"Client No", "Payment Type" };


	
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
//
//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;
				String date = row.getCell(0).getStringCellValue().equals("null") ? "" : row.getCell(0).getStringCellValue();
				String customername = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String prn = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String contractno = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				String productcode = row.getCell(4).getStringCellValue().equals("null") ? "" : row.getCell(4).getStringCellValue();
                String paymentamt = row.getCell(5) != null ? row.getCell(5).getNumericCellValue()+"" : "0";
                String netamount = row.getCell(6) != null ? row.getCell(6).getNumericCellValue()+"" : "0";
                String tdsamount = row.getCell(7) != null ? row.getCell(7).getNumericCellValue()+"" : "0";
                String clientid = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String paymenttype = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String paymentreason = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String natureofrefund = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				Date paydate = row.getCell(12).getDateCellValue();
				Date authdate = row.getCell(13).getDateCellValue();
				String lan = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String agentid = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();
				String printingdate = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();
				String chequeno = row.getCell(17).getStringCellValue().equals("null") ? "" : row.getCell(17).getStringCellValue();
				String wastagechequeno = row.getCell(18).getStringCellValue().equals("null") ? "" : row.getCell(18).getStringCellValue();
				String dispatchdate = row.getCell(19).getStringCellValue().equals("null") ? "" : row.getCell(19).getStringCellValue();
				String branchname = row.getCell(20).getStringCellValue().equals("null") ? "" : row.getCell(20).getStringCellValue();
				String branchcode = row.getCell(21).getStringCellValue().equals("null") ? "" : row.getCell(21).getStringCellValue();
				String finaldecision = row.getCell(22).getStringCellValue().equals("null") ? "" : row.getCell(22).getStringCellValue();
				String finaldestination = row.getCell(23).getStringCellValue().equals("null") ? "" : row.getCell(23).getStringCellValue();
				String courier = row.getCell(24).getStringCellValue().equals("null") ? "" : row.getCell(24).getStringCellValue();
				String ref = row.getCell(25).getStringCellValue().equals("null") ? "" : row.getCell(25).getStringCellValue();
				Date pickupdate = row.getCell(26).getDateCellValue();
				String airwaybillno = row.getCell(27).getStringCellValue().equals("null") ? "" : row.getCell(27).getStringCellValue();
				String status = row.getCell(28).getStringCellValue().equals("null") ? "" : row.getCell(28).getStringCellValue();
				String standardremark = row.getCell(29).getStringCellValue().equals("null") ? "" : row.getCell(29).getStringCellValue();

				cncbaseduplservice.insertchequetot(date, customername, prn, contractno,  productcode, paymentamt,netamount,
						tdsamount, clientid, paymenttype, paymentreason, natureofrefund, paydate,authdate, lan,agentid,
						printingdate,chequeno,wastagechequeno,dispatchdate,branchname,branchcode,finaldecision,finaldestination,courier,ref,pickupdate,airwaybillno,status,standardremark,paramList);
			}
			cncbaseduplservice.insertchequetot(paramList, s);
		

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "cheque tot sucess";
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
