package com.prodata.Payoutprocess.Controller;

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
import org.apache.poi.ss.util.CellRangeAddress;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.model.ReversalReprocessModel;
import com.prodata.Payoutprocess.repo.ReprocessReversalRepo;
import com.prodata.Payoutprocess.repo.ReversalExport;

@Service
public class ReversalReprocessFileConsoExport implements ReversalExport {

	@Autowired
	ReprocessReversalRepo reprocessReversalRepo;
	



	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s,String ownership)
			throws IOException {

		XSSFWorkbook workbook = new XSSFWorkbook();
			
		String vol1 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol2 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol3 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol4 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol5 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol6 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol7 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='3I - INFOTECH' and OWNERSHIP='3I - INFOTECH' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String total1 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = '3I - INFOTECH'  AND OWNERSHIP = '3I - INFOTECH' and FinalReprocessStatus='Pending'\r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);

		String vol8 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol9 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol10 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol11 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol12 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol13 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol14 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='CAMS' and OWNERSHIP='CAMS' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String total2 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'CAMS'  AND OWNERSHIP = 'CAMS' and FinalReprocessStatus='Pending' \r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);
		
		String vol15 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol16 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol17 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol18 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol19 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol20 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol21 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='DATAMATICS' and OWNERSHIP='DATAMATICS' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);
		
		String total3 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'DATAMATICS'  AND OWNERSHIP ='DATAMATICS' and FinalReprocessStatus='Pending'\r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);

		String vol22 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='0-1 Days'  and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol23 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol24 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol25 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol26 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

		String vol27 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);

	
		
		String vol28 = jdbctemplate.queryForObject(
				"select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='IPRU' and OWNERSHIP='IPRU' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '"
						+ startdate + "' and '" + enddate + "'",
				String.class);
		
		String total4 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'IPRU'  AND OWNERSHIP='IPRU' and FinalReprocessStatus='Pending'\r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);


		String vol29=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='0-1 Days'  and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);
		
		String vol30=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol31=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol32=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol33=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol34=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol35=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Nikita%' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String total5 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA'  AND OWNERSHIP like '%Nikita%'  and FinalReprocessStatus='Pending'\r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);

		
	    String vol36=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);
		
		String vol37=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol38=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol39=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol40=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol41=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		String vol42=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Aishwarya%' and [Aging Tat]='30 days & above'  and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

		
		String total6 = jdbctemplate.queryForObject("SELECT\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
				+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA'  AND OWNERSHIP like '%Aishwarya%' and FinalReprocessStatus='Pending'\r\n"
				+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
				String.class);

		
		   String vol43=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);
			
			String vol44=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String vol45=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String vol46=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and  convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String vol47=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String vol48=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String vol49=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Shrimant%' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending'  and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

			String total7 = jdbctemplate.queryForObject("SELECT\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
					+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA'  AND OWNERSHIP like '%Shrimant%' and FinalReprocessStatus='Pending'\r\n"
					+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
					String.class);

			 String vol50=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);
				
				String vol51=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol52=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending'  and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol53=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol54=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol55=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol56=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Kiran%' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending'  and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String total8 = jdbctemplate.queryForObject("SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' and FinalReprocessStatus='Pending' AND OWNERSHIP like '%Kiran%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'",
						String.class);
				
               String vol57=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='0-1 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);
				
				String vol58=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='2-5 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol59=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='6-10 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol60=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='11-15 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol61=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='16-20 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol62=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='21-30 Days' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String vol63=jdbctemplate.queryForObject("select COUNT(*)  from [payout].[dbo].[ReversalReprocess] where Vendor='PRODATA' and OWNERSHIP like '%Anjali%' and [Aging Tat]='30 days & above' and FinalReprocessStatus='Pending' and convert(date,ReprocessRequestDate,105) between '" + startdate + "' and '" + enddate + "'", String.class);

				String total9 = jdbctemplate.queryForObject("SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' and FinalReprocessStatus='Pending' AND OWNERSHIP like '%Anjali%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 103) BETWEEN '" + startdate + "' AND '" + enddate + "'",
						String.class);
				
	

				
				
				String grandProTotal=jdbctemplate.queryForObject("WITH QueryResults AS (\r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA' AND OWNERSHIP LIKE '%Nikita%'\r\n"
						+ "        AND  FinalReprocessStatus='Pending' AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA'  AND FinalReprocessStatus='Pending' AND OWNERSHIP LIKE '%Aishwarya%'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP LIKE '%Shrimant%'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP LIKE '%Kiran%'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA' AND  FinalReprocessStatus='Pending' AND OWNERSHIP LIKE '%Anjali%'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ ")\r\n"
						+ "SELECT SUM(Total_Count) AS Grand_Total_Count\r\n"
						+ "FROM QueryResults;\r\n"
						+ "", String.class);
				
				//System.out.println(" " + grandProTotal);
				
				String  grandTotal=jdbctemplate.queryForObject("WITH QueryResults AS (\r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = '3I - INFOTECH' AND FinalReprocessStatus='Pending' AND OWNERSHIP = '3I - INFOTECH'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'CAMS' AND FinalReprocessStatus='Pending' AND OWNERSHIP = 'CAMS'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'DATAMATICS'  AND FinalReprocessStatus='Pending' AND OWNERSHIP ='DATAMATICS'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'IPRU' AND FinalReprocessStatus='Pending' AND OWNERSHIP='IPRU'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP like '%Nikita%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "  SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND  OWNERSHIP like '%Aishwarya%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP like '%Shrimant%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "    SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count FROM [payout].[dbo].[ReversalReprocess] WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP like '%Kiran%'\r\n"
						+ "    AND convert(date, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + enddate + "'\r\n"
						+ "    \r\n"
						+ "    UNION ALL\r\n"
						+ "    \r\n"
						+ "    SELECT\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '0-1 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '2-5 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '6-10 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '11-15 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '16-20 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '21-30 Days' THEN 1 ELSE 0 END) +\r\n"
						+ "        SUM(CASE WHEN [Aging Tat] = '30 days & above' THEN 1 ELSE 0 END) AS Total_Count\r\n"
						+ "    FROM [payout].[dbo].[ReversalReprocess]\r\n"
						+ "    WHERE Vendor = 'PRODATA' AND FinalReprocessStatus='Pending' AND OWNERSHIP LIKE '%Anjali%'\r\n"
						+ "        AND CONVERT(DATE, ReprocessRequestDate, 105) BETWEEN '" + startdate + "' AND '" + startdate + "'\r\n"
						+ ")\r\n"
						+ "SELECT SUM(Total_Count) AS Grand_Total_Count\r\n"
						+ "FROM QueryResults;\r\n"
						+ "", String.class);
				
				
				
		XSSFSheet sheet1 = workbook.createSheet("Table");
		XSSFRow rowHeader01 = sheet1.createRow(1);
		XSSFCell headerCell100 = rowHeader01.createCell(1);
        XSSFCell headerCell01 = rowHeader01.createCell(4);
		XSSFCell headerCell101 = rowHeader01.createCell(8);

		XSSFRow rowHeader02 = sheet1.createRow(2);
		XSSFCell headerCell02 = rowHeader02.createCell(1);
		XSSFCell headerCell03 = rowHeader02.createCell(3);

		XSSFRow rowHeader03 = sheet1.createRow(3);
		XSSFCell headerCell04 = rowHeader03.createCell(1);
		XSSFCell headerCell05 = rowHeader03.createCell(2);
		XSSFCell headerCell06 = rowHeader03.createCell(3);
		XSSFCell headerCell07 = rowHeader03.createCell(4);
		XSSFCell headerCell08 = rowHeader03.createCell(5);
		XSSFCell headerCell09 = rowHeader03.createCell(6);
		XSSFCell headerCell010 = rowHeader03.createCell(7);
		XSSFCell headerCell011 = rowHeader03.createCell(8);
		XSSFCell headerCell012 = rowHeader03.createCell(9);
		XSSFCell headerCell013 = rowHeader03.createCell(10);

		XSSFRow rowHeader04 = sheet1.createRow(4);
		XSSFCell headerCell014 = rowHeader04.createCell(1);
		XSSFCell headerCell015 = rowHeader04.createCell(2);
		XSSFCell headerCellv1 = rowHeader04.createCell(3);
		XSSFCell headerCellv2 = rowHeader04.createCell(4);
		XSSFCell headerCellv3 = rowHeader04.createCell(5);
		XSSFCell headerCellv4 = rowHeader04.createCell(6);
		XSSFCell headerCellv5 = rowHeader04.createCell(7);
		XSSFCell headerCellv6 = rowHeader04.createCell(8);
		XSSFCell headerCellv7 = rowHeader04.createCell(9);
		XSSFCell headerCelltotal1 = rowHeader04.createCell(10);

		XSSFRow rowHeader05 = sheet1.createRow(5);
		XSSFCell headerCell016 = rowHeader05.createCell(1);
		XSSFCell headerCell050 = rowHeader05.createCell(2);
		XSSFCell headerCellc1 = rowHeader05.createCell(3);
		XSSFCell headerCellc2 = rowHeader05.createCell(4);
		XSSFCell headerCellc3 = rowHeader05.createCell(5);
		XSSFCell headerCellc4 = rowHeader05.createCell(6);
		XSSFCell headerCellc5 = rowHeader05.createCell(7);
		XSSFCell headerCellc6 = rowHeader05.createCell(8);
		XSSFCell headerCellc7 = rowHeader05.createCell(9);
		XSSFCell headerCellctotal1 = rowHeader05.createCell(10);

		XSSFRow rowHeader06 = sheet1.createRow(6);
		XSSFCell headerCell017 = rowHeader06.createCell(1);
		XSSFCell headerCell018 = rowHeader06.createCell(2);
		XSSFCell headerCellv8 = rowHeader06.createCell(3);
		XSSFCell headerCellv9 = rowHeader06.createCell(4);
		XSSFCell headerCellv10 = rowHeader06.createCell(5);
		XSSFCell headerCellv11 = rowHeader06.createCell(6);
		XSSFCell headerCellv12 = rowHeader06.createCell(7);
		XSSFCell headerCellv13 = rowHeader06.createCell(8);
		XSSFCell headerCellv14 = rowHeader06.createCell(9);
		XSSFCell headerCelltotal2 = rowHeader06.createCell(10);

		XSSFRow rowHeader07 = sheet1.createRow(7);
		XSSFCell headerCell019 = rowHeader07.createCell(1);
		XSSFCell headerCell051 = rowHeader07.createCell(2);
        XSSFCell headerCellc8 = rowHeader07.createCell(3);
		XSSFCell headerCellc9 = rowHeader07.createCell(4);
		XSSFCell headerCellc10 = rowHeader07.createCell(5);
		XSSFCell headerCellc11 = rowHeader07.createCell(6);
		XSSFCell headerCellc12 = rowHeader07.createCell(7);
		XSSFCell headerCellc13 = rowHeader07.createCell(8);
		XSSFCell headerCellc14 = rowHeader07.createCell(9);
		XSSFCell headerCellctotal2 = rowHeader07.createCell(10);

		XSSFRow rowHeader08 = sheet1.createRow(8);
		XSSFCell headerCell020 = rowHeader08.createCell(1);
		XSSFCell headerCell021 = rowHeader08.createCell(2);
		XSSFCell headerCellv15 = rowHeader08.createCell(3);
		XSSFCell headerCellv16 = rowHeader08.createCell(4);
		XSSFCell headerCellv17 = rowHeader08.createCell(5);
		XSSFCell headerCellv18 = rowHeader08.createCell(6);
		XSSFCell headerCellv19 = rowHeader08.createCell(7);
		XSSFCell headerCellv20 = rowHeader08.createCell(8);
		XSSFCell headerCellv21 = rowHeader08.createCell(9);
		XSSFCell headerCelltotal3 = rowHeader08.createCell(10);

		XSSFRow rowHeader09 = sheet1.createRow(9);
		XSSFCell headerCell022 = rowHeader09.createCell(1);
		XSSFCell headerCell052 = rowHeader09.createCell(2);
        XSSFCell headerCellc15 = rowHeader09.createCell(3);
		XSSFCell headerCellc16 = rowHeader09.createCell(4);
		XSSFCell headerCellc17 = rowHeader09.createCell(5);
		XSSFCell headerCellc18 = rowHeader09.createCell(6);
		XSSFCell headerCellc19 = rowHeader09.createCell(7);
		XSSFCell headerCellc20 = rowHeader09.createCell(8);
		XSSFCell headerCellc21 = rowHeader09.createCell(9);
		XSSFCell headerCellctotal3 = rowHeader09.createCell(10);

		XSSFRow rowHeader010 = sheet1.createRow(10);
		XSSFCell headerCell023 = rowHeader010.createCell(1);
		XSSFCell headerCell024 = rowHeader010.createCell(2);
		XSSFCell headerCellv22 = rowHeader010.createCell(3);
		XSSFCell headerCellv23 = rowHeader010.createCell(4);
		XSSFCell headerCellv24 = rowHeader010.createCell(5);
		XSSFCell headerCellv25 = rowHeader010.createCell(6);
		XSSFCell headerCellv26 = rowHeader010.createCell(7);
		XSSFCell headerCellv27 = rowHeader010.createCell(8);
		XSSFCell headerCellv28 = rowHeader010.createCell(9);
		XSSFCell headerCelltotal4 = rowHeader010.createCell(10);

		XSSFRow rowHeader011 = sheet1.createRow(11);
		XSSFCell headerCell025 = rowHeader011.createCell(1);
		XSSFCell headerCell053 = rowHeader011.createCell(2);
        XSSFCell headerCellc22 = rowHeader011.createCell(3);
		XSSFCell headerCellc23 = rowHeader011.createCell(4);
		XSSFCell headerCellc24 = rowHeader011.createCell(5);
		XSSFCell headerCellc25 = rowHeader011.createCell(6);
		XSSFCell headerCellc26 = rowHeader011.createCell(7);
		XSSFCell headerCellc27 = rowHeader011.createCell(8);
		XSSFCell headerCellc28 = rowHeader011.createCell(9);
		XSSFCell headerCellctotal4 = rowHeader011.createCell(10);

		XSSFRow rowHeader012 = sheet1.createRow(12);
		XSSFCell headerCell026 = rowHeader012.createCell(1);
		XSSFCell headerCell027 = rowHeader012.createCell(2);
		XSSFCell headerCellv29 = rowHeader012.createCell(3);
		XSSFCell headerCellv30 = rowHeader012.createCell(4);
		XSSFCell headerCellv31 = rowHeader012.createCell(5);
		XSSFCell headerCellv32 = rowHeader012.createCell(6);
		XSSFCell headerCellv33 = rowHeader012.createCell(7);
		XSSFCell headerCellv34 = rowHeader012.createCell(8);
		XSSFCell headerCellv35 = rowHeader012.createCell(9);
		XSSFCell headerCelltotal5 = rowHeader012.createCell(10);

		XSSFRow rowHeader013 = sheet1.createRow(13);
        XSSFCell headerCell054 = rowHeader013.createCell(1);
        XSSFCell headerCell028 = rowHeader013.createCell(2);
		XSSFCell headerCellv36 = rowHeader013.createCell(3);
		XSSFCell headerCellv37 = rowHeader013.createCell(4);
		XSSFCell headerCellv38 = rowHeader013.createCell(5);
		XSSFCell headerCellv39 = rowHeader013.createCell(6);
		XSSFCell headerCellv40 = rowHeader013.createCell(7);
		XSSFCell headerCellv41 = rowHeader013.createCell(8);
		XSSFCell headerCellv42 = rowHeader013.createCell(9);
		XSSFCell headerCelltotal6 = rowHeader013.createCell(10);

		XSSFRow rowHeader014 = sheet1.createRow(14);
		XSSFCell headerCell055 = rowHeader014.createCell(1);
        XSSFCell headerCell029 = rowHeader014.createCell(2);
		XSSFCell headerCellv43 = rowHeader014.createCell(3);
		XSSFCell headerCellv44 = rowHeader014.createCell(4);
		XSSFCell headerCellv45 = rowHeader014.createCell(5);
		XSSFCell headerCellv46 = rowHeader014.createCell(6);
		XSSFCell headerCellv47 = rowHeader014.createCell(7);
		XSSFCell headerCellv48 = rowHeader014.createCell(8);
		XSSFCell headerCellv49 = rowHeader014.createCell(9);
		XSSFCell headerCelltotal7 = rowHeader014.createCell(10);

		XSSFRow rowHeader015 = sheet1.createRow(15);
		XSSFCell headerCell056 = rowHeader015.createCell(1);
        XSSFCell headerCell030 = rowHeader015.createCell(2);
		XSSFCell headerCellv50 = rowHeader015.createCell(3);
		XSSFCell headerCellv51 = rowHeader015.createCell(4);
		XSSFCell headerCellv52 = rowHeader015.createCell(5);
		XSSFCell headerCellv53 = rowHeader015.createCell(6);
		XSSFCell headerCellv54 = rowHeader015.createCell(7);
		XSSFCell headerCellv55 = rowHeader015.createCell(8);
		XSSFCell headerCellv56 = rowHeader015.createCell(9);
		XSSFCell headerCelltotal8 = rowHeader015.createCell(10);

		XSSFRow rowHeader016 = sheet1.createRow(16);
		XSSFCell headerCell057= rowHeader016.createCell(1);
    	XSSFCell headerCell031 = rowHeader016.createCell(2);
		XSSFCell headerCellv57 = rowHeader016.createCell(3);
		XSSFCell headerCellv58 = rowHeader016.createCell(4);
		XSSFCell headerCellv59 = rowHeader016.createCell(5);
		XSSFCell headerCellv60 = rowHeader016.createCell(6);
		XSSFCell headerCellv61 = rowHeader016.createCell(7);
		XSSFCell headerCellv62 = rowHeader016.createCell(8);
		XSSFCell headerCellv63 = rowHeader016.createCell(9);
		XSSFCell headerCelltotal9 = rowHeader016.createCell(10);

		XSSFRow rowHeader017 = sheet1.createRow(17);
		XSSFCell headerCell032 = rowHeader017.createCell(1);
		XSSFCell headerCellprototal = rowHeader017.createCell(10);

		
		XSSFRow rowHeader018 = sheet1.createRow(18);
		XSSFCell headerCell033 = rowHeader018.createCell(1);
		XSSFCell headerCellgrandtotal = rowHeader018.createCell(10);


//		XSSFRow rowHeader019 = sheet1.createRow(20);
//		XSSFCell headerCell034 = rowHeader019.createCell(1);

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Mulish SemiBold");
		font30.setFontHeightInPoints((short) 11);
		font30.setBold(false);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Mulish SemiBold");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 11);
		
		XSSFFont font32 = workbook.createFont();
		font32.setFontName("Mulish SemiBold");
		font32.setColor(IndexedColors.BLACK.getIndex());
		font32.setBold(true);
		font32.setFontHeightInPoints((short) 11);

		DataFormat fmt6 = workbook.createDataFormat();
		CellStyle cellStyle31 = workbook.createCellStyle();
		cellStyle31.setDataFormat(fmt6.getFormat("@"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		style30.setDataFormat(fmt6.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B3:C3"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("D3:K3"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:J18"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B19:J19"));
		
		
		XSSFCellStyle style32 = workbook.createCellStyle();
		style32.setFont(font32);
		style32.setDataFormat(fmt6.getFormat("@"));
		style32.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		style32.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style32.setBorderTop(BorderStyle.THIN);
		style32.setBorderBottom(BorderStyle.THIN);
		style32.setBorderRight(BorderStyle.THIN);
		style32.setBorderLeft(BorderStyle.THIN);
		
		
		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font32);
		style33.setDataFormat(fmt6.getFormat("@"));
		style33.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
		style33.setFillPattern(CellStyle.SOLID_FOREGROUND);
//		style33.setBorderTop(BorderStyle.THIN);
//		style33.setBorderBottom(BorderStyle.THIN);
//		style33.setBorderRight(BorderStyle.THIN);
//		style33.setBorderLeft(BorderStyle.THIN);
		sheet1.addMergedRegion(CellRangeAddress.valueOf("E2:H2"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("B2:D2"));
		sheet1.addMergedRegion(CellRangeAddress.valueOf("I2:K2"));




		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B5:B6"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B7:B11"));
//		sheet1.addMergedRegion(CellRangeAddress.valueOf("B18:B21"));

		headerCell100.setCellValue(" ");
		headerCell100.setCellStyle(style33);
		
		headerCell01.setCellValue("Final Reprocess Status Pending ");
		headerCell01.setCellStyle(style33);
		
		headerCell101.setCellValue(" ");
		headerCell101.setCellStyle(style33);

		headerCell02.setCellValue("Count of PRN NO");
		headerCell02.setCellStyle(style30);

		headerCell03.setCellValue("Aging Tat");
		headerCell03.setCellStyle(style30);

		headerCell04.setCellValue("Vendor");
		headerCell04.setCellStyle(style30);

		headerCell05.setCellValue("OWNERSHIP");
		headerCell05.setCellStyle(style30);

		headerCell06.setCellValue("0-1 Days");
		headerCell06.setCellStyle(style30);

		headerCell07.setCellValue("2-5 Days");
		headerCell07.setCellStyle(style30);

		headerCell08.setCellValue("6-10 Days");
		headerCell08.setCellStyle(style30);

		headerCell09.setCellValue("11-15 Days");
		headerCell09.setCellStyle(style30);

		headerCell010.setCellValue("16-20 Days");
		headerCell010.setCellStyle(style30);

		headerCell011.setCellValue("21-30 Days");
		headerCell011.setCellStyle(style30);

		headerCell012.setCellValue("30 days & above");
		headerCell012.setCellStyle(style30);

		headerCell013.setCellValue("Grand Total");
		headerCell013.setCellStyle(style30);

		headerCell014.setCellValue("3I - INFOTECH");
		headerCell014.setCellStyle(style31);

		headerCell015.setCellValue("3I - INFOTECH");
		headerCell015.setCellStyle(style31);

		headerCellv1.setCellValue(vol1);
		headerCellv1.setCellStyle(style31);

		headerCellv2.setCellValue(vol2);
		headerCellv2.setCellStyle(style31);

		headerCellv3.setCellValue(vol3);
		headerCellv3.setCellStyle(style31);

		headerCellv4.setCellValue(vol4);
		headerCellv4.setCellStyle(style31);

		headerCellv5.setCellValue(vol5);
		headerCellv5.setCellStyle(style31);

		headerCellv6.setCellValue(vol6);
		headerCellv6.setCellStyle(style31);

		headerCellv7.setCellValue(vol7);
		headerCellv7.setCellStyle(style31);

		headerCelltotal1.setCellValue(total1);
		headerCelltotal1.setCellStyle(style31);

		headerCell016.setCellValue("3I - INFOTECH Total");
		headerCell016.setCellStyle(style32);
		
		headerCell050.setCellValue(" ");
		headerCell050.setCellStyle(style32);
		
		headerCellc1.setCellValue(vol1);
		headerCellc1.setCellStyle(style32);

		headerCellc2.setCellValue(vol2);
		headerCellc2.setCellStyle(style32);

		headerCellc3.setCellValue(vol3);
		headerCellc3.setCellStyle(style32);

		headerCellc4.setCellValue(vol4);
		headerCellc4.setCellStyle(style32);

		headerCellc5.setCellValue(vol5);
		headerCellc5.setCellStyle(style32);

		headerCellc6.setCellValue(vol6);
		headerCellc6.setCellStyle(style32);

		headerCellc7.setCellValue(vol7);
		headerCellc7.setCellStyle(style32);

		headerCellctotal1.setCellValue(total1);
		headerCellctotal1.setCellStyle(style32);

		headerCell017.setCellValue("CAMS");
		headerCell017.setCellStyle(style31);

		headerCell018.setCellValue("CAMS");
		headerCell018.setCellStyle(style31);

		headerCellv8.setCellValue(vol8);
		headerCellv8.setCellStyle(style31);

		headerCellv9.setCellValue(vol9);
		headerCellv9.setCellStyle(style31);
		
		headerCellv10.setCellValue(vol10);
		headerCellv10.setCellStyle(style31);
		
		headerCellv11.setCellValue(vol11);
		headerCellv11.setCellStyle(style31);

		headerCellv12.setCellValue(vol12);
		headerCellv12.setCellStyle(style31);
		
		headerCellv13.setCellValue(vol13);
		headerCellv13.setCellStyle(style31);
		
		headerCellv14.setCellValue(vol14);
		headerCellv14.setCellStyle(style31);
		
		headerCelltotal2.setCellValue(total2);
		headerCelltotal2.setCellStyle(style31);
		
		headerCell019.setCellValue("CAMS Total");
		headerCell019.setCellStyle(style32);
		
		headerCell051.setCellValue(" ");
		headerCell051.setCellStyle(style32);
		
		headerCellc8.setCellValue(vol8);
		headerCellc8.setCellStyle(style32);

		headerCellc9.setCellValue(vol9);
		headerCellc9.setCellStyle(style32);
		
		headerCellc10.setCellValue(vol10);
		headerCellc10.setCellStyle(style32);
		
		headerCellc11.setCellValue(vol11);
		headerCellc11.setCellStyle(style32);

		headerCellc12.setCellValue(vol12);
		headerCellc12.setCellStyle(style32);
		
		headerCellc13.setCellValue(vol13);
		headerCellc13.setCellStyle(style32);
		
		headerCellc14.setCellValue(vol14);
		headerCellc14.setCellStyle(style32);
		
		headerCellctotal2.setCellValue(total2);
		headerCellctotal2.setCellStyle(style32);

		headerCell020.setCellValue("DATAMATICS");
		headerCell020.setCellStyle(style31);

		headerCell021.setCellValue("DATAMATICS");
		headerCell021.setCellStyle(style31);
		
		
		headerCellv15.setCellValue(vol15);
		headerCellv15.setCellStyle(style31);
		
		
		headerCellv16.setCellValue(vol16);
		headerCellv16.setCellStyle(style31);
		
		headerCellv17.setCellValue(vol17);
		headerCellv17.setCellStyle(style31);
		
		
		headerCellv18.setCellValue(vol18);
		headerCellv18.setCellStyle(style31);
		
		headerCellv19.setCellValue(vol19);
		headerCellv19.setCellStyle(style31);
		
		headerCellv20.setCellValue(vol20);
		headerCellv20.setCellStyle(style31);
		
		headerCellv21.setCellValue(vol21);
		headerCellv21.setCellStyle(style31);

		headerCelltotal3.setCellValue(total3);
		headerCelltotal3.setCellStyle(style31);
		
		
        headerCell022.setCellValue("DATAMATICS Total");
		headerCell022.setCellStyle(style32);
		
		headerCell052.setCellValue(" ");
		headerCell052.setCellStyle(style32);
		
		headerCellc15.setCellValue(vol15);
		headerCellc15.setCellStyle(style32);
		
		
		headerCellc16.setCellValue(vol16);
		headerCellc16.setCellStyle(style32);
		
		headerCellc17.setCellValue(vol17);
		headerCellc17.setCellStyle(style32);
		
		
		headerCellc18.setCellValue(vol18);
		headerCellc18.setCellStyle(style32);
		
		headerCellc19.setCellValue(vol19);
		headerCellc19.setCellStyle(style32);
		
		headerCellc20.setCellValue(vol20);
		headerCellc20.setCellStyle(style32);
		
		headerCellc21.setCellValue(vol21);
		headerCellc21.setCellStyle(style32);

		headerCellctotal3.setCellValue(total3);
		headerCellctotal3.setCellStyle(style32);
		


		headerCell023.setCellValue("IPRU");
		headerCell023.setCellStyle(style31);

		headerCell024.setCellValue("IPRU");
		headerCell024.setCellStyle(style31);
		
		headerCellv22.setCellValue(vol22);
     	headerCellv22.setCellStyle(style31);
     	
    	headerCellv23.setCellValue(vol23);
     	headerCellv23.setCellStyle(style31);
     	
    	headerCellv24.setCellValue(vol24);
     	headerCellv24.setCellStyle(style31);
     	
    	headerCellv25.setCellValue(vol25);
     	headerCellv25.setCellStyle(style31);
     	
    	headerCellv26.setCellValue(vol26);
     	headerCellv26.setCellStyle(style31);
     	
     	headerCellv27.setCellValue(vol27);
     	headerCellv27.setCellStyle(style31);
     	
		
     	headerCellv28.setCellValue(vol28);
     	headerCellv28.setCellStyle(style31);
     	
    	headerCelltotal4.setCellValue(total4);
		headerCelltotal4.setCellStyle(style31);
		
		headerCell025.setCellValue("IPRU Total");
		headerCell025.setCellStyle(style32);
		
		headerCell053.setCellValue(" ");
		headerCell053.setCellStyle(style32);
		
		headerCellc22.setCellValue(vol22);
     	headerCellc22.setCellStyle(style32);
     	
    	headerCellc23.setCellValue(vol23);
     	headerCellc23.setCellStyle(style32);
     	
    	headerCellc24.setCellValue(vol24);
     	headerCellc24.setCellStyle(style32);
     	
    	headerCellc25.setCellValue(vol25);
     	headerCellc25.setCellStyle(style32);
     	
    	headerCellc26.setCellValue(vol26);
     	headerCellc26.setCellStyle(style32);
     	
     	headerCellc27.setCellValue(vol27);
     	headerCellc27.setCellStyle(style32);
     	
		
     	headerCellc28.setCellValue(vol28);
     	headerCellc28.setCellStyle(style32);
     	
    	headerCellctotal4.setCellValue(total4);
		headerCellctotal4.setCellStyle(style32);
		

		headerCell026.setCellValue("PRODATA");
		headerCell026.setCellStyle(style31);

		headerCell027.setCellValue("Nikita Joshi");
		headerCell027.setCellStyle(style31);
		
		headerCellv29.setCellValue(vol29);
     	headerCellv29.setCellStyle(style31);
     	
   
     	
     	headerCellv30.setCellValue(vol30);
     	headerCellv30.setCellStyle(style31);
     	
     	headerCellv31.setCellValue(vol31);
     	headerCellv31.setCellStyle(style31);
     	
     	headerCellv32.setCellValue(vol32);
     	headerCellv32.setCellStyle(style31);
     	
     	headerCellv33.setCellValue(vol33);
     	headerCellv33.setCellStyle(style31);
     	
     	headerCellv34.setCellValue(vol34);
     	headerCellv34.setCellStyle(style31);
     	
      	headerCellv35.setCellValue(vol35);
     	headerCellv35.setCellStyle(style31);
     	
    	headerCelltotal5.setCellValue(total5);
		headerCelltotal5.setCellStyle(style31);
		
		headerCell054.setCellValue("");
		headerCell054.setCellStyle(style31);
		
     	
		headerCell028.setCellValue("Aishwarya");
		headerCell028.setCellStyle(style31);
		
		headerCellv36.setCellValue(vol36);
     	headerCellv36.setCellStyle(style31);
     	
     	headerCellv37.setCellValue(vol37);
     	headerCellv37.setCellStyle(style31);
     	
     	headerCellv38.setCellValue(vol38);
     	headerCellv38.setCellStyle(style31);
     	
     	headerCellv39.setCellValue(vol39);
     	headerCellv39.setCellStyle(style31);
     	
     	headerCellv40.setCellValue(vol40);
     	headerCellv40.setCellStyle(style31);
     	
     	headerCellv41.setCellValue(vol41);
     	headerCellv41.setCellStyle(style31);
     	
     	headerCellv42.setCellValue(vol42);
     	headerCellv42.setCellStyle(style31);
     	
    	headerCelltotal6.setCellValue(total6);
		headerCelltotal6.setCellStyle(style31);
		
		headerCell055.setCellValue("");
		headerCell055.setCellStyle(style31);
		
		headerCell029.setCellValue("Shrimant");
		headerCell029.setCellStyle(style31);
		
		headerCellv43.setCellValue(vol43);
     	headerCellv43.setCellStyle(style31);
     	
     	headerCellv44.setCellValue(vol44);
     	headerCellv44.setCellStyle(style31);
     	
     	headerCellv45.setCellValue(vol45);
     	headerCellv45.setCellStyle(style31);
     	
     	headerCellv46.setCellValue(vol46);
     	headerCellv46.setCellStyle(style31);
     	
     	headerCellv47.setCellValue(vol47);
     	headerCellv47.setCellStyle(style31);
     	
     	headerCellv48.setCellValue(vol48);
     	headerCellv48.setCellStyle(style31);
     	
     	headerCellv49.setCellValue(vol49);
     	headerCellv49.setCellStyle(style31);
     	
    	headerCelltotal7.setCellValue(total7);
		headerCelltotal7.setCellStyle(style31);
		
		headerCell056.setCellValue("");
		headerCell056.setCellStyle(style31);

		headerCell030.setCellValue("Kiran Kumar");
		headerCell030.setCellStyle(style31);
		
		headerCellv50.setCellValue(vol50);
     	headerCellv50.setCellStyle(style31);
     	
     	headerCellv51.setCellValue(vol51);
     	headerCellv51.setCellStyle(style31);
     	
     	headerCellv52.setCellValue(vol52);
     	headerCellv52.setCellStyle(style31);
     	
     	headerCellv53.setCellValue(vol53);
     	headerCellv53.setCellStyle(style31);
     	
     	headerCellv54.setCellValue(vol54);
     	headerCellv54.setCellStyle(style31);
     	
     	headerCellv55.setCellValue(vol55);
     	headerCellv55.setCellStyle(style31);
     	
     	headerCellv56.setCellValue(vol56);
     	headerCellv56.setCellStyle(style31);

    	headerCelltotal8.setCellValue(total8);
		headerCelltotal8.setCellStyle(style31);
		
		headerCell057.setCellValue("");
		headerCell057.setCellStyle(style31);
     	
		headerCell031.setCellValue("Anjali Pataye");
		headerCell031.setCellStyle(style31);
		
		headerCellv57.setCellValue(vol57);
     	headerCellv57.setCellStyle(style31);
     	
     	headerCellv58.setCellValue(vol58);
     	headerCellv58.setCellStyle(style31);
     	
     	headerCellv59.setCellValue(vol59);
     	headerCellv59.setCellStyle(style31);
     	
     	headerCellv60.setCellValue(vol60);
     	headerCellv60.setCellStyle(style31);
     	
     	headerCellv61.setCellValue(vol61);
     	headerCellv61.setCellStyle(style31);
     	
     	headerCellv62.setCellValue(vol62);
     	headerCellv62.setCellStyle(style31);
     	
     	headerCellv63.setCellValue(vol63);
     	headerCellv63.setCellStyle(style31);

     	headerCelltotal9.setCellValue(total9);
		headerCelltotal9.setCellStyle(style31);
     	
		headerCell032.setCellValue("PRODATA Total");
		headerCell032.setCellStyle(style32);

	
		headerCellprototal.setCellValue(grandProTotal);
		headerCellprototal.setCellStyle(style32);
		
	
		
		headerCell033.setCellValue("Grand Total");
		headerCell033.setCellStyle(style30);
		

		headerCellgrandtotal.setCellValue(grandTotal);
		headerCellgrandtotal.setCellStyle(style30);
		
		
		
		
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
		XSSFCell headerCell18 = rowHeader.createCell(17);
		XSSFCell headerCell19 = rowHeader.createCell(18);
		XSSFCell headerCell20 = rowHeader.createCell(19);
		XSSFCell headerCell21 = rowHeader.createCell(20);
		XSSFCell headerCell22 = rowHeader.createCell(21);
		XSSFCell headerCell23 = rowHeader.createCell(22);


		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setColor(IndexedColors.WHITE.getIndex());
		font1.setFontHeightInPoints((short) 11);
		font1.setBold(true);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font1);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Spool Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("Customer Name");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("PRN NO");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Mode");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Policy no");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Amount");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Client ID");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Payment Type");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Product Code");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("Decision Reason");
		headerCell10.setCellStyle(style);
		

		headerCell11.setCellValue("Auth Date");
		headerCell11.setCellStyle(style);


		headerCell12.setCellValue("Reprocess Request Date");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Vendor");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("DESCR");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("OWNERSHIP");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Final Remark");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Till date");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Ageing");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Aging Tat");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("New PRN");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("PRN Auth date");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Reprocess pending Reason");
		headerCell22.setCellStyle(style);

	
		headerCell23.setCellValue("Final Reprocess status");
		headerCell23.setCellStyle(style);
		
		List<ReversalReprocessModel> transactionList = reprocessReversalRepo.reversalReprocessExportfile(startdate,
				enddate ,ownership);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell spoolDate = empDataRow.createCell(0);
			XSSFCell customerName = empDataRow.createCell(1);
			XSSFCell prnNO = empDataRow.createCell(2);
			XSSFCell mode = empDataRow.createCell(3);
			XSSFCell policyNo = empDataRow.createCell(4);
			XSSFCell amount = empDataRow.createCell(5);
			XSSFCell clientID = empDataRow.createCell(6);
			XSSFCell paymentType = empDataRow.createCell(7);
			XSSFCell productCode = empDataRow.createCell(8);
			XSSFCell decisionReason = empDataRow.createCell(9);
			XSSFCell reprocessRequestDate = empDataRow.createCell(10);
			XSSFCell authDate = empDataRow.createCell(11);
			XSSFCell vendor = empDataRow.createCell(12);
			XSSFCell dESCR = empDataRow.createCell(13);
			XSSFCell ownership1 = empDataRow.createCell(14);
			XSSFCell finalRemark = empDataRow.createCell(15);
			XSSFCell tillDate = empDataRow.createCell(16);
			XSSFCell ageing = empDataRow.createCell(17);
			XSSFCell agingTat = empDataRow.createCell(18);
			XSSFCell newPRN = empDataRow.createCell(19);
			XSSFCell prnAuthDate = empDataRow.createCell(20);
			XSSFCell reprocessPendingReason = empDataRow.createCell(21);
			XSSFCell finalReprocessStatus = empDataRow.createCell(22);

			
			spoolDate.setCellValue(transactionList.get(row - 1).getSpoolDate());
			customerName.setCellValue(transactionList.get(row - 1).getCustomerName());
			prnNO.setCellValue(transactionList.get(row - 1).getPrnNO());
			mode.setCellValue(transactionList.get(row - 1).getMode());
			policyNo.setCellValue(transactionList.get(row - 1).getPolicyNo());
			amount.setCellValue(transactionList.get(row - 1).getAmount());
			clientID.setCellValue(transactionList.get(row - 1).getClientID());
			paymentType.setCellValue(transactionList.get(row - 1).getPaymentType());
			productCode.setCellValue(transactionList.get(row - 1).getProductCode());
			decisionReason.setCellValue(transactionList.get(row - 1).getDecisionReason());
			reprocessRequestDate.setCellValue(transactionList.get(row - 1).getReprocessRequestDate());
			authDate.setCellValue(transactionList.get(row - 1).getAuthDate());
			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			dESCR.setCellValue(transactionList.get(row - 1).getdESCR());
			ownership1.setCellValue(transactionList.get(row - 1).getOwnership());
			finalRemark.setCellValue(transactionList.get(row - 1).getFinalRemark());
			tillDate.setCellValue(transactionList.get(row - 1).getTillDate());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			agingTat.setCellValue(transactionList.get(row - 1).getAgingTat());
			newPRN.setCellValue(transactionList.get(row - 1).getNewPRN());
			prnAuthDate.setCellValue(transactionList.get(row - 1).getPrnAuthDate());
			reprocessPendingReason.setCellValue(transactionList.get(row - 1).getReprocessPendingReason());
			finalReprocessStatus.setCellValue(transactionList.get(row - 1).getFinalReprocessStatus());

			spoolDate.setCellStyle(style1);
			customerName.setCellStyle(style1);
			prnNO.setCellStyle(style1);
			mode.setCellStyle(style1);
			policyNo.setCellStyle(style1);
			amount.setCellStyle(style1);
			clientID.setCellStyle(style1);
			paymentType.setCellStyle(style1);
			productCode.setCellStyle(style1);
			decisionReason.setCellStyle(style1);
			reprocessRequestDate.setCellStyle(style1);
			authDate.setCellStyle(style1);
			vendor.setCellStyle(style1);
			dESCR.setCellStyle(style1);
			ownership1.setCellStyle(style1);
			finalRemark.setCellStyle(style1);
			tillDate.setCellStyle(style1);
			ageing.setCellStyle(style1);
			agingTat.setCellStyle(style1);
			newPRN.setCellStyle(style1);
			prnAuthDate.setCellStyle(style1);
			reprocessPendingReason.setCellStyle(style1);
			finalReprocessStatus.setCellStyle(style1);
		}



		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "//192.168.6.211//upload/ReversalReprocessAutomation/Reversal Reprocess Export" + today
					+ ".xlsx";
			File file = new File(fileName);
			//System.out.println("file name is............. " + file);
			String filename = file.toString();
			//System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}


}
