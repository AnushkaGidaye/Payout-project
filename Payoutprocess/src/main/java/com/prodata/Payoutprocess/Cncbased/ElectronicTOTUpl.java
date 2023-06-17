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

@Service
public class ElectronicTOTUpl implements FileProcessor {
	
	@Autowired
	Cncbasedupl_service cncbaseduplservice;

	@Autowired
	Cncbased_services cncbasedservice;

	String fileHeaders[] = { "Date", "Customer Name", "PRN", "Contract No", "Gross Amount", "Net Amt", "TDS AMT",
			"Client ID", "Reqn Type" };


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

			if (!validateHeader(excelColums)) {
				return "failed";
			}

			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
				XSSFRow row = sheet.getRow(rowIndx);
				if (row.getCell(0) == null)
					break;
				Date date = row.getCell(0).getDateCellValue();
				String customername = row.getCell(1).getStringCellValue().equals("null") ? "" : row.getCell(1).getStringCellValue();
				String prn = row.getCell(2).getStringCellValue().equals("null") ? "" : row.getCell(2).getStringCellValue();
				String contractno = row.getCell(3).getStringCellValue().equals("null") ? "" : row.getCell(3).getStringCellValue();
				Double grossamount = row.getCell(4) != null ? row.getCell(4).getNumericCellValue() : 0;
				Double netamount = row.getCell(5) != null ? row.getCell(5).getNumericCellValue() : 0;
				Double tdsamount = row.getCell(6) != null ? row.getCell(6).getNumericCellValue() : 0;
                String clientid = row.getCell(7).getStringCellValue().equals("null") ? "" : row.getCell(7).getStringCellValue();
				String reqntype = row.getCell(8).getStringCellValue().equals("null") ? "" : row.getCell(8).getStringCellValue();
				String paymentreason = row.getCell(9).getStringCellValue().equals("null") ? "" : row.getCell(9).getStringCellValue();
				String natureofrefund = row.getCell(10).getStringCellValue().equals("null") ? "" : row.getCell(10).getStringCellValue();
				String paydate = row.getCell(11).getStringCellValue().equals("null") ? "" : row.getCell(11).getStringCellValue();
				String authdate = row.getCell(12).getStringCellValue().equals("null") ? "" : row.getCell(12).getStringCellValue();
				String disbursaldate = row.getCell(13).getStringCellValue().equals("null") ? "" : row.getCell(13).getStringCellValue();
				String statusdecision = row.getCell(14).getStringCellValue().equals("null") ? "" : row.getCell(14).getStringCellValue();
				String remarks = row.getCell(15).getStringCellValue().equals("null") ? "" : row.getCell(15).getStringCellValue();
				String bankrejection = row.getCell(16).getStringCellValue().equals("null") ? "" : row.getCell(16).getStringCellValue();
				String productcode = row.getCell(17).getStringCellValue().equals("null") ? "" : row.getCell(17).getStringCellValue();
				String productname = row.getCell(18).getStringCellValue().equals("null") ? "" : row.getCell(18).getStringCellValue();
				String utrnandseqno = row.getCell(19).getStringCellValue().equals("null") ? "" : row.getCell(19).getStringCellValue();
				String finalremark = row.getCell(20).getStringCellValue().equals("null") ? "" : row.getCell(20).getStringCellValue();
				String descr = row.getCell(21).getStringCellValue().equals("null") ? "" : row.getCell(21).getStringCellValue();
				String spoolname = row.getCell(22).getStringCellValue().equals("null") ? "" : row.getCell(22).getStringCellValue();
				String mbnkref = row.getCell(23).getStringCellValue().equals("null") ? "" : row.getCell(23).getStringCellValue();
				String agntnum = row.getCell(24).getStringCellValue().equals("null") ? "" : row.getCell(24).getStringCellValue();
			
				cncbaseduplservice.insertelectronictot(date, customername, prn, contractno,  grossamount, netamount,
						tdsamount, clientid, reqntype, paymentreason, natureofrefund, paydate,authdate, disbursaldate,statusdecision,
						remarks,bankrejection,productcode,productname,utrnandseqno,finalremark,descr,spoolname,mbnkref,agntnum,paramList);
			}
			cncbaseduplservice.insertelectronictot(paramList, s);
			cncbasedservice.mapquery();

		} catch (Exception e) {
			e.printStackTrace();
			return "column";
		}
		return "electronic tot sucess";
	}


	public boolean validateHeader(List<String> allHeader) {
		for (String header : fileHeaders) {
			if (!allHeader.contains(header)) {
				return false;
			}
		}
		return true;
	}

}
