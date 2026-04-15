package com.prodata.Payoutprocess.Cncbased;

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

import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.prodata.Payoutprocess.Service.ExportProcessor;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;
import com.prodata.Payoutprocess.repo.impl.SurrenderRepoImpl;

@Service
public class SurrenderExportReport implements ExportProcessor {

	@Autowired
	SurrenderRepo surrenderRepo;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SurrenderRepoImpl surrenderRepoImpl;

	@Override
	public ResponseEntity<InputStreamResource> fileexport(String startdate, String enddate, HttpSession s)
			throws IOException {

		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);

		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet4 = workbook.createSheet("Summary");
		XSSFRow rowHeader01 = sheet4.createRow(1);
		XSSFCell headerCell01 = rowHeader01.createCell(1);

		XSSFRow rowHeader02 = sheet4.createRow(2);
		XSSFCell headerCell93 = rowHeader02.createCell(1);
		XSSFCell headerCell94 = rowHeader02.createCell(2);

		XSSFRow rowHeader03 = sheet4.createRow(3);
		XSSFCell headerCell104 = rowHeader03.createCell(1);
		XSSFCell headerCell105 = rowHeader03.createCell(2);
		XSSFCell headerCell106 = rowHeader03.createCell(3);
		XSSFCell headerCell95 = rowHeader03.createCell(4);
		XSSFCell headerCell96 = rowHeader03.createCell(5);
		XSSFCell headerCell97 = rowHeader03.createCell(6);
		XSSFCell headerCell98 = rowHeader03.createCell(7);
		XSSFCell headerCell99 = rowHeader03.createCell(8);
		XSSFCell headerCell100 = rowHeader03.createCell(9);
		XSSFCell headerCell101 = rowHeader03.createCell(10);

		XSSFRow rowHeader04 = sheet4.createRow(4);
		XSSFCell headerCell107 = rowHeader04.createCell(1);
		XSSFCell headerCellv1 = rowHeader04.createCell(2);
		XSSFCell headerCellv2 = rowHeader04.createCell(3);
		XSSFCell headerCellv3 = rowHeader04.createCell(4);
		XSSFCell headerCellv4 = rowHeader04.createCell(5);
		XSSFCell headerCellv5 = rowHeader04.createCell(6);
		XSSFCell headerCellv6 = rowHeader04.createCell(7);
		XSSFCell headerCellv7 = rowHeader04.createCell(8);
		XSSFCell headerCellv8 = rowHeader04.createCell(9);
		XSSFCell headerCellv9 = rowHeader04.createCell(10);

		XSSFRow rowHeader05 = sheet4.createRow(5);
		XSSFCell headerCell108 = rowHeader05.createCell(1);
		XSSFCell headerCellvd1 = rowHeader05.createCell(2);
		XSSFCell headerCellvd2 = rowHeader05.createCell(3);
		XSSFCell headerCellvd3 = rowHeader05.createCell(4);
		XSSFCell headerCellvd4 = rowHeader05.createCell(5);
		XSSFCell headerCellvd5 = rowHeader05.createCell(6);
		XSSFCell headerCellvd6 = rowHeader05.createCell(7);
		XSSFCell headerCellvd7 = rowHeader05.createCell(8);
		XSSFCell headerCellvd8 = rowHeader05.createCell(9);
		XSSFCell headerCellvd9 = rowHeader05.createCell(10);

		XSSFRow rowHeader06 = sheet4.createRow(6);
		XSSFCell headerCell109 = rowHeader06.createCell(1);
		XSSFCell headerCellvIP1 = rowHeader06.createCell(2);
		XSSFCell headerCellvIP2 = rowHeader06.createCell(3);
		XSSFCell headerCellvIP3 = rowHeader06.createCell(4);
		XSSFCell headerCellvIP4 = rowHeader06.createCell(5);
		XSSFCell headerCellvIP5 = rowHeader06.createCell(6);
		XSSFCell headerCellvIP6 = rowHeader06.createCell(7);
		XSSFCell headerCellvIP7 = rowHeader06.createCell(8);
		XSSFCell headerCellvIP8 = rowHeader06.createCell(9);
		XSSFCell headerCellvIP9 = rowHeader06.createCell(10);

		XSSFFont font30 = workbook.createFont();
		font30.setFontName("Calibri");
		font30.setFontHeightInPoints((short) 10);
		font30.setBold(true);

		XSSFFont font31 = workbook.createFont();
		font31.setFontName("Calibri");
		font31.setColor(IndexedColors.WHITE.getIndex());
		font31.setBold(true);
		font31.setFontHeightInPoints((short) 10);

		DataFormat fmt6 = workbook.createDataFormat();
		CellStyle cellStyle31 = workbook.createCellStyle();
		cellStyle31.setDataFormat(fmt6.getFormat("@"));

		XSSFCellStyle style30 = workbook.createCellStyle();
		style30.setFont(font31);
		font31.setFontHeightInPoints((short) 10);

		style30.setDataFormat(fmt6.getFormat("@"));
		style30.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style30.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style30.setBorderTop(BorderStyle.THIN);
		style30.setBorderBottom(BorderStyle.THIN);
		style30.setBorderRight(BorderStyle.THIN);
		style30.setBorderLeft(BorderStyle.THIN);
//		sheet4.addMergedRegion(CellRangeAddress.valueOf("B22:K22"));

		XSSFCellStyle style31 = workbook.createCellStyle();
		style31.setFont(font30);
		font30.setFontHeightInPoints((short) 10);

		style31.setDataFormat(fmt6.getFormat("@"));
		style31.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
		style31.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style31.setBorderTop(BorderStyle.THIN);
		style31.setBorderBottom(BorderStyle.THIN);
		style31.setBorderRight(BorderStyle.THIN);
		style31.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style33 = workbook.createCellStyle();
		style33.setFont(font30);
		style33.setDataFormat(fmt6.getFormat("@"));
		style33.setBorderTop(BorderStyle.THIN);
		style33.setBorderBottom(BorderStyle.THIN);
		style33.setBorderRight(BorderStyle.THIN);
		style33.setBorderLeft(BorderStyle.THIN);

//		sheet4.addMergedRegion(CellRangeAddress.valueOf("A7:A14"));
//		sheet4.addMergedRegion(CellRangeAddress.valueOf("B11:B14"));

		///////////////////////////////////////////////// Pivote table
		///////////////////////////////////////////////// sheet/////////////////////////
//
//		String value1 = jdbcTemplate.queryForObject(
//				"select owner,ageing , count(*) from tbl_surrender where owner='CAMS'  group by owner, ageing order by owner, ageing",
//				String.class);

		jdbcTemplate.update(
				"update tbl_surrender set SPAARCREMARKS = StandardRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbcTemplate.update(
				"update tbl_surrender set SPAARCREMARKS = Reversal_reason where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbcTemplate.update(
				"update tbl_surrender set SPAARCREMARKS = assignmetRemark where SPAARCREMARKS is null OR SPAARCREMARKS =''");

		jdbcTemplate.update(
				"UPDATE tbl_surrender SET owner = 'IPRU' WHERE Current_Status in ('Allocation pending', 'Transaction not triggered', 'Assigned to CSU','Assigned to Branch','Assigned to SPC', 'Policy on Hold','Re-assigned by CSU without resolution','100% TOF Done' ,'Allocation Done - Transaction Not Triggered','Follow up with IPRU-Tof Case','Follow up with IPRU')");

//		jdbctemplate.update(
//				"UPDATE tbl_surrender SET owner = 'CALL CLOSED' WHERE Current_Status in ('100% TOF Done', 'Surrender Reinstatment Done')");

		jdbcTemplate.update(
				"UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Reversed','Payment Disbursed','Hold Release','Assignement Resolved','Fresh Allocate', 'Payment Creation pending','Payment Process done-Disbursal Pending', 'Waiting for Rs.1 Authentication', 'OneRs Dicrepancy', 'Name Mismatch', 'Payment Process Done - Policy on Hold', 'Discrepancy Pool', '100% TOF Done', 'Surrender Reinstatment Done')");

		jdbcTemplate.update("UPDATE tbl_surrender SET owner = 'Call Closed' WHERE Current_Status = 'Call Closed'");

		jdbcTemplate.update("UPDATE tbl_surrender SET owner = 'PRODATA' WHERE Current_Status in ('Discrepancy Pool')");

		jdbcTemplate.update("UPDATE tbl_surrender SET owner = 'CAMS' WHERE Current_Status in ('Belong to CAMS')");

		jdbcTemplate.update(
				"UPDATE tbl_surrender SET owner = 'DATAMATICS' WHERE Current_Status in ('Belong to DATAMATICS')");

		jdbcTemplate.update(
				"update tbl_surrender set Remark='Belong to CAMS' , Current_Status='Belong to CAMS', Mapp_Flag='Belong to CAMS' where Vendor ='CAMS'");

		jdbcTemplate.update(
				"update tbl_surrender set Remark='Belong to DATAMATICS' , Current_Status='Belong to DATAMATICS', Mapp_Flag='Belong to DATAMATICS' where Vendor ='DATAMATICS'");

		jdbcTemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – NPS case' , Current_Status='Follow-up with IPRU – NPS case', Mapp_Flag='NPSCase' where ChequeType='NPS cases' and Vendor not in ('CAMS','DATAMATICS','DIGI')");

		jdbcTemplate.update(
				"update tbl_surrender set Remark='Policy Matured' , Current_Status='Policy Matured', Mapp_Flag='Matured' where Policy_status='MA' and Vendor not in ('CAMS','DATAMATICS','DIGI')");

		jdbcTemplate.update(
				"update tbl_surrender set Remark='Follow-up with IPRU – Annuity case' , Current_Status='Follow-up with IPRU – Annuity case', Mapp_Flag='Annuitycase' where prodcode in ('U94','U97','U96') and Vendor not in ('CAMS','DATAMATICS','DIGI') and lpps_amount is null");

		jdbcTemplate.update("update tbl_surrender set Remark=Current_Status");

		jdbcTemplate.update("UPDATE \r\n" + "    tbl_surrender\r\n" + "SET \r\n" + "    Final_remark = CASE \r\n"
				+ "        WHEN Current_Status = 'Payment Process Done - Policy on Hold' THEN 'Policy on Hold'\r\n"
				+ "        WHEN Current_Status = 'Allocation Done - Transaction Not Triggered' THEN 'Transaction Not Triggered'\r\n"
				+ "        WHEN Current_Status IN ('Payment Disbursed', '100% TOF Done') THEN 'Need To Call close'\r\n"
				+ "        WHEN Current_Status = 'Reversed - Policy on hold' THEN 'Policy on hold' "
				+ "        WHEN Current_Status = 'Reassigned by CSU without resolution' THEN 'Assignment closed by CSU without resolution'\r\n"
				+ "        ELSE Current_Status\r\n" + "    END ;");

		List<SurrenderModel> camslist = surrenderRepoImpl.MisPivot("CAMS");

		List<SurrenderModel> camslistDM = surrenderRepoImpl.MisPivotDM("DATAMATICS");

		List<SurrenderModel> iprulist = surrenderRepoImpl.MisPivotIp("IPRU");

		List<SurrenderModel> camslistipru = surrenderRepoImpl.MisPivotStatus("IPRU");

		List<SurrenderModel> prodatalist = surrenderRepoImpl.MisPivotIp("PRODATA");

		List<SurrenderModel> camslistprodata = surrenderRepoImpl.MisPivotStatuspd("PRODATA");

		List<SurrenderModel> callcllist = surrenderRepoImpl.MisPivotcl("CALL CLOSED");

		List<SurrenderModel> camslistcallcl = surrenderRepoImpl.MisPivotStatuscl("CALL CLOSED");

		headerCell01.setCellValue("Surrender MIS as on " + today);
		headerCell01.setCellStyle(style30);

		headerCell93.setCellValue("Summary");
		headerCell93.setCellStyle(style30);

		headerCell94.setCellValue("Column Labels");
		headerCell94.setCellStyle(style30);

		headerCell104.setCellValue("Ownership/Status");
		headerCell104.setCellStyle(style30);

		headerCell105.setCellValue(">15 Days");
		headerCell105.setCellStyle(style30);

		headerCell106.setCellValue("15 Days");
		headerCell106.setCellStyle(style30);

		headerCell95.setCellValue("14 Days");
		headerCell95.setCellStyle(style30);

		headerCell96.setCellValue("11-13 Days");
		headerCell96.setCellStyle(style30);

		headerCell97.setCellValue("8-10 Days");
		headerCell97.setCellStyle(style30);

		headerCell98.setCellValue("5-7 Days");
		headerCell98.setCellStyle(style30);

		headerCell99.setCellValue("3-4 Days");
		headerCell99.setCellStyle(style30);

		headerCell100.setCellValue("0-2 Days");
		headerCell100.setCellStyle(style30);

		headerCell101.setCellValue("Grand Total");
		headerCell101.setCellStyle(style30);

		headerCell107.setCellValue("CAMS");
		headerCell107.setCellStyle(style31);

		// iterate on cams ageing values abhnds

		int dg15 = 0, d15 = 0, d14 = 0, d11 = 0, d8 = 0, d5 = 0, d3 = 0, d2 = 0;
		for (int indx = 0; indx < camslist.size(); indx++) {

			if (camslist.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dg15 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				d15 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				d14 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				d11 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				d8 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				d5 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				d3 = camslist.get(indx).getCount();

			} else if (camslist.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				d2 = camslist.get(indx).getCount();

			}
		}

		headerCellv1.setCellValue(dg15 == 0 ? "" : dg15 + "");
		headerCellv1.setCellStyle(style31);

		headerCellv2.setCellValue(d15 == 0 ? "" : d15 + "");
		headerCellv2.setCellStyle(style31);

		headerCellv3.setCellValue(d14 == 0 ? "" : d14 + "");
		headerCellv3.setCellStyle(style31);

		headerCellv4.setCellValue(d11 == 0 ? "" : d11 + "");
		headerCellv4.setCellStyle(style31);

		headerCellv5.setCellValue(d8 == 0 ? "" : d8 + "");
		headerCellv5.setCellStyle(style31);

		headerCellv6.setCellValue(d5 == 0 ? "" : d5 + "");
		headerCellv6.setCellStyle(style31);

		headerCellv7.setCellValue(d3 == 0 ? "" : d3 + "");
		headerCellv7.setCellStyle(style31);

		headerCellv8.setCellValue(d2 == 0 ? "" : d2 + "");
		headerCellv8.setCellStyle(style31);

		headerCellv9.setCellValue(dg15 + d15 + d14 + d11 + d8 + d5 + d3 + d2);
		headerCellv9.setCellStyle(style31);

		/////////////////// Datamatics

		headerCell108.setCellValue("DATAMATICS");
		headerCell108.setCellStyle(style31);

		// iterate on cams ageing values abhnds

		int dgd15 = 0, dd15 = 0, dd14 = 0, dd11 = 0, dd8 = 0, dd5 = 0, dd3 = 0, dd2 = 0;
		for (int indx = 0; indx < camslistDM.size(); indx++) {

			if (camslistDM.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgd15 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				dd15 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				dd14 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				dd11 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dd8 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dd5 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				dd3 = camslistDM.get(indx).getCount();

			} else if (camslistDM.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				dd2 = camslistDM.get(indx).getCount();

			}
		}

		headerCellvd1.setCellValue(dgd15 == 0 ? "" : dgd15 + "");
		headerCellvd1.setCellStyle(style31);

		headerCellvd2.setCellValue(dd15 == 0 ? "" : dd15 + "");
		headerCellvd2.setCellStyle(style31);

		headerCellvd3.setCellValue(dd14 == 0 ? "" : dd14 + "");
		headerCellvd3.setCellStyle(style31);

		headerCellvd4.setCellValue(dd11 == 0 ? "" : dd11 + "");
		headerCellvd4.setCellStyle(style31);

		headerCellvd5.setCellValue(dd8 == 0 ? "" : dd8 + "");
		headerCellvd5.setCellStyle(style31);

		headerCellvd6.setCellValue(dd5 == 0 ? "" : dd5 + "");
		headerCellvd6.setCellStyle(style31);

		headerCellvd7.setCellValue(dd3 == 0 ? "" : dd3 + "");
		headerCellvd7.setCellStyle(style31);

		headerCellvd8.setCellValue(dd2 == 0 ? "" : dd2 + "");
		headerCellvd8.setCellStyle(style31);

		headerCellvd9.setCellValue(dgd15 + dd15 + dd14 + dd11 + dd8 + dd5 + dd3 + dd2);
		headerCellvd9.setCellStyle(style31);

		// IPRU subtype iteration

		headerCell109.setCellValue("IPRU");
		headerCell109.setCellStyle(style31);

		int dgi15 = 0, di15 = 0, di14 = 0, di11 = 0, di8 = 0, di5 = 0, di3 = 0, di2 = 0;

		for (int indx = 0; indx < iprulist.size(); indx++) {

			if (iprulist.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgi15 += iprulist.get(indx).getCount();
			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				di15 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				di14 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				di11 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				di8 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				di5 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				di3 += iprulist.get(indx).getCount();

			} else if (iprulist.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				di2 += iprulist.get(indx).getCount();

			}
		}

		headerCellvIP1.setCellValue(dgi15 == 0 ? "" : dgi15 + "");
		headerCellvIP1.setCellStyle(style31);

		headerCellvIP2.setCellValue(di15 == 0 ? "" : di15 + "");
		headerCellvIP2.setCellStyle(style31);

		headerCellvIP3.setCellValue(di14 == 0 ? "" : di14 + "");
		headerCellvIP3.setCellStyle(style31);

		headerCellvIP4.setCellValue(di11 == 0 ? "" : di11 + "");
		headerCellvIP4.setCellStyle(style31);

		headerCellvIP5.setCellValue(di8 == 0 ? "" : di8 + "");
		headerCellvIP5.setCellStyle(style31);

		headerCellvIP6.setCellValue(di5 == 0 ? "" : di5 + "");
		headerCellvIP6.setCellStyle(style31);

		headerCellvIP7.setCellValue(di3 == 0 ? "" : di3 + "");
		headerCellvIP7.setCellStyle(style31);

		headerCellvIP8.setCellValue(di2 == 0 ? "" : di2 + "");
		headerCellvIP8.setCellStyle(style31);

		headerCellvIP9.setCellValue(dgi15 + di15 + di14 + di11 + di8 + di5 + di3 + di2);
		headerCellvIP9.setCellStyle(style31);

		// IPRU subtype iteration
		int dgiv15 = 0, div15 = 0, div14 = 0, div11 = 0, div8 = 0, div5 = 0, div3 = 0, div2 = 0;
		String remark1 = "";
		int prorow = 7;
		for (int indx = 0; indx < camslistipru.size(); indx++) {

			if (!remark1.equalsIgnoreCase(camslistipru.get(indx).getFinalRemark())) {
				if (!remark1.equals("")) {

//		            remark1 = camslistipru.get(indx).getRemark();

					XSSFRow rowHeaderpv = sheet4.createRow(prorow++);
					XSSFCell headerCellpro = rowHeaderpv.createCell(1);
					XSSFCell headerCellpro1 = rowHeaderpv.createCell(2);
					XSSFCell headerCellpro2 = rowHeaderpv.createCell(3);
					XSSFCell headerCellpro3 = rowHeaderpv.createCell(4);
					XSSFCell headerCellpro4 = rowHeaderpv.createCell(5);
					XSSFCell headerCellpro5 = rowHeaderpv.createCell(6);
					XSSFCell headerCellpro6 = rowHeaderpv.createCell(7);
					XSSFCell headerCellpro7 = rowHeaderpv.createCell(8);
					XSSFCell headerCellpro8 = rowHeaderpv.createCell(9);
					XSSFCell headerCellpro9 = rowHeaderpv.createCell(10);

					headerCellpro.setCellValue(remark1);
					headerCellpro.setCellStyle(style33);

					headerCellpro1.setCellValue(dgiv15 == 0 ? "" : dgiv15 + "");
					headerCellpro1.setCellStyle(style33);

					headerCellpro2.setCellValue(div15 == 0 ? "" : div15 + "");
					headerCellpro2.setCellStyle(style33);

					headerCellpro3.setCellValue(div14 == 0 ? "" : div14 + "");
					headerCellpro3.setCellStyle(style33);

					headerCellpro4.setCellValue(div11 == 0 ? "" : div11 + "");
					headerCellpro4.setCellStyle(style33);

					headerCellpro5.setCellValue(div8 == 0 ? "" : div8 + "");
					headerCellpro5.setCellStyle(style33);

					headerCellpro6.setCellValue(div5 == 0 ? "" : div5 + "");
					headerCellpro6.setCellStyle(style33);

					headerCellpro7.setCellValue(div3 == 0 ? "" : div3 + "");
					headerCellpro7.setCellStyle(style33);

					headerCellpro8.setCellValue(div2 == 0 ? "" : div2 + "");
					headerCellpro8.setCellStyle(style33);

					headerCellpro9.setCellValue(dgiv15 + div15 + div14 + div11 + div8 + div5 + div3 + div2);
					headerCellpro9.setCellStyle(style33);
				}

				remark1 = camslistipru.get(indx).getFinalRemark();
				dgiv15 = 0;
				div15 = 0;
				div14 = 0;
				div11 = 0;
				div8 = 0;
				div5 = 0;
				div3 = 0;
				div2 = 0;

			}
			if (camslistipru.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgiv15 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				div15 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				div14 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				div11 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				div8 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				div5 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				div3 += camslistipru.get(indx).getCount();
			} else if (camslistipru.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				div2 += camslistipru.get(indx).getCount();
			}
		}

		if (!remark1.equals("")) {
			XSSFRow rowHeaderpv = sheet4.createRow(prorow++);
			XSSFCell headerCellpro = rowHeaderpv.createCell(1);
			XSSFCell headerCellpro1 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro2 = rowHeaderpv.createCell(3);
			XSSFCell headerCellpro3 = rowHeaderpv.createCell(4);
			XSSFCell headerCellpro4 = rowHeaderpv.createCell(5);
			XSSFCell headerCellpro5 = rowHeaderpv.createCell(6);
			XSSFCell headerCellpro6 = rowHeaderpv.createCell(7);
			XSSFCell headerCellpro7 = rowHeaderpv.createCell(8);
			XSSFCell headerCellpro8 = rowHeaderpv.createCell(9);
			XSSFCell headerCellpro9 = rowHeaderpv.createCell(10);

			headerCellpro.setCellValue(remark1);
			headerCellpro.setCellStyle(style33);

			headerCellpro1.setCellValue(dgiv15 == 0 ? "" : dgiv15 + "");
			headerCellpro1.setCellStyle(style33);

			headerCellpro2.setCellValue(div15 == 0 ? "" : div15 + "");
			headerCellpro2.setCellStyle(style33);

			headerCellpro3.setCellValue(div14 == 0 ? "" : div14 + "");
			headerCellpro3.setCellStyle(style33);

			headerCellpro4.setCellValue(div11 == 0 ? "" : div11 + "");
			headerCellpro4.setCellStyle(style33);

			headerCellpro5.setCellValue(div8 == 0 ? "" : div8 + "");
			headerCellpro5.setCellStyle(style33);

			headerCellpro6.setCellValue(div5 == 0 ? "" : div5 + "");
			headerCellpro6.setCellStyle(style33);

			headerCellpro7.setCellValue(div3 == 0 ? "" : div3 + "");
			headerCellpro7.setCellStyle(style33);

			headerCellpro8.setCellValue(div2 == 0 ? "" : div2 + "");
			headerCellpro8.setCellStyle(style33);

			headerCellpro9.setCellValue(dgiv15 + div15 + div14 + div11 + div8 + div5 + div3 + div2);
			headerCellpro9.setCellStyle(style33);
		}

		//////////////////////////// prodata interation

////////////////////////////prodata iteration
		int dgp15 = 0, dp15 = 0, dp14 = 0, dp11 = 0, dp8 = 0, dp5 = 0, dp3 = 0, dp2 = 0;
		String remark11 = "PRODATA";
		int prorow1 = prorow;
		for (int indx = 0; indx < prodatalist.size(); indx++) {

			if (!remark11.equalsIgnoreCase(prodatalist.get(indx).getOwner())) {
				if (!remark11.equals("")) {
					XSSFRow rowHeaderpd = sheet4.createRow(prorow1);
					XSSFCell headerCellpro = rowHeaderpd.createCell(1);
					XSSFCell headerCellpro1 = rowHeaderpd.createCell(2);
					XSSFCell headerCellpro2 = rowHeaderpd.createCell(3);
					XSSFCell headerCellpro3 = rowHeaderpd.createCell(4);
					XSSFCell headerCellpro4 = rowHeaderpd.createCell(5);
					XSSFCell headerCellpro5 = rowHeaderpd.createCell(6);
					XSSFCell headerCellpro6 = rowHeaderpd.createCell(7);
					XSSFCell headerCellpro7 = rowHeaderpd.createCell(8);
					XSSFCell headerCellpro8 = rowHeaderpd.createCell(9);
					XSSFCell headerCellpro9 = rowHeaderpd.createCell(10);

					headerCellpro.setCellValue("PRODATA");
					headerCellpro.setCellStyle(style31);

					headerCellpro1.setCellValue(dgp15 == 0 ? "" : dgp15 + "");
					headerCellpro1.setCellStyle(style31);

					headerCellpro2.setCellValue(dp15 == 0 ? "" : dp15 + "");
					headerCellpro2.setCellStyle(style31);

					headerCellpro3.setCellValue(dp14 == 0 ? "" : dp14 + "");
					headerCellpro3.setCellStyle(style31);

					headerCellpro4.setCellValue(dp11 == 0 ? "" : dp11 + "");
					headerCellpro4.setCellStyle(style31);

					headerCellpro5.setCellValue(dp8 == 0 ? "" : dp8 + "");
					headerCellpro5.setCellStyle(style31);

					headerCellpro6.setCellValue(dp5 == 0 ? "" : dp5 + "");
					headerCellpro6.setCellStyle(style31);

					headerCellpro7.setCellValue(dp3 == 0 ? "" : dp3 + "");
					headerCellpro7.setCellStyle(style31);

					headerCellpro8.setCellValue(dp2 == 0 ? "" : dp2 + "");
					headerCellpro8.setCellStyle(style31);

					headerCellpro9.setCellValue(dgp15 + dp15 + dp14 + dp11 + dp8 + dp5 + dp3 + dp2);
					headerCellpro9.setCellStyle(style31);
				}

				remark11 = prodatalist.get(indx).getOwner();
				dgp15 = 0;
				dp15 = 0;
				dp14 = 0;
				dp11 = 0;
				dp8 = 0;
				dp5 = 0;
				dp3 = 0;
				dp2 = 0;
			}

			if (prodatalist.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgp15 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				dp15 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				dp14 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				dp11 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dp8 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dp5 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				dp3 += prodatalist.get(indx).getCount();
			} else if (prodatalist.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				dp2 += prodatalist.get(indx).getCount();
			}
		}

//Add the final row for the last "PRODATA" owner
		if (!remark11.equals("")) {
			XSSFRow rowHeaderpd = sheet4.createRow(prorow1++);
			XSSFCell headerCellpro = rowHeaderpd.createCell(1);
			XSSFCell headerCellpro1 = rowHeaderpd.createCell(2);
			XSSFCell headerCellpro2 = rowHeaderpd.createCell(3);
			XSSFCell headerCellpro3 = rowHeaderpd.createCell(4);
			XSSFCell headerCellpro4 = rowHeaderpd.createCell(5);
			XSSFCell headerCellpro5 = rowHeaderpd.createCell(6);
			XSSFCell headerCellpro6 = rowHeaderpd.createCell(7);
			XSSFCell headerCellpro7 = rowHeaderpd.createCell(8);
			XSSFCell headerCellpro8 = rowHeaderpd.createCell(9);
			XSSFCell headerCellpro9 = rowHeaderpd.createCell(10);

			headerCellpro.setCellValue("PRODATA");
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(dgp15 == 0 ? "" : dgp15 + "");
			headerCellpro1.setCellStyle(style31);

			headerCellpro2.setCellValue(dp15 == 0 ? "" : dp15 + "");
			headerCellpro2.setCellStyle(style31);

			headerCellpro3.setCellValue(dp14 == 0 ? "" : dp14 + "");
			headerCellpro3.setCellStyle(style31);

			headerCellpro4.setCellValue(dp11 == 0 ? "" : dp11 + "");
			headerCellpro4.setCellStyle(style31);

			headerCellpro5.setCellValue(dp8 == 0 ? "" : dp8 + "");
			headerCellpro5.setCellStyle(style31);

			headerCellpro6.setCellValue(dp5 == 0 ? "" : dp5 + "");
			headerCellpro6.setCellStyle(style31);

			headerCellpro7.setCellValue(dp3 == 0 ? "" : dp3 + "");
			headerCellpro7.setCellStyle(style31);

			headerCellpro8.setCellValue(dp2 == 0 ? "" : dp2 + "");
			headerCellpro8.setCellStyle(style31);

			headerCellpro9.setCellValue(dgp15 + dp15 + dp14 + dp11 + dp8 + dp5 + dp3 + dp2);
			headerCellpro9.setCellStyle(style31);
		}

		////////////// prodata iteration subtype

		int dgpv15 = 0, dpv15 = 0, dpv14 = 0, dpv11 = 0, dpv8 = 0, dpv5 = 0, dpv3 = 0, dpv2 = 0;
		String remark12 = "";
		int prorow12 = prorow1;
		for (int indx = 0; indx < camslistprodata.size(); indx++) {

			if (!remark12.equalsIgnoreCase(camslistprodata.get(indx).getFinalRemark())) {
				if (!remark12.equals("")) {

					XSSFRow rowHeaderpv = sheet4.createRow(prorow12++);
					XSSFCell headerCellpro = rowHeaderpv.createCell(1);
					XSSFCell headerCellpro1 = rowHeaderpv.createCell(2);
					XSSFCell headerCellpro2 = rowHeaderpv.createCell(3);
					XSSFCell headerCellpro3 = rowHeaderpv.createCell(4);
					XSSFCell headerCellpro4 = rowHeaderpv.createCell(5);
					XSSFCell headerCellpro5 = rowHeaderpv.createCell(6);
					XSSFCell headerCellpro6 = rowHeaderpv.createCell(7);
					XSSFCell headerCellpro7 = rowHeaderpv.createCell(8);
					XSSFCell headerCellpro8 = rowHeaderpv.createCell(9);
					XSSFCell headerCellpro9 = rowHeaderpv.createCell(10);

					headerCellpro.setCellValue(remark12);
					headerCellpro.setCellStyle(style33);

					headerCellpro1.setCellValue(dgpv15 == 0 ? "" : dgpv15 + "");
					headerCellpro1.setCellStyle(style33);

					headerCellpro2.setCellValue(dpv15 == 0 ? "" : dpv15 + "");
					headerCellpro2.setCellStyle(style33);

					headerCellpro3.setCellValue(dpv14 == 0 ? "" : dpv14 + "");
					headerCellpro3.setCellStyle(style33);

					headerCellpro4.setCellValue(dpv11 == 0 ? "" : dpv11 + "");
					headerCellpro4.setCellStyle(style33);

					headerCellpro5.setCellValue(dpv8 == 0 ? "" : dpv8 + "");
					headerCellpro5.setCellStyle(style33);

					headerCellpro6.setCellValue(dpv5 == 0 ? "" : dpv5 + "");
					headerCellpro6.setCellStyle(style33);

					headerCellpro7.setCellValue(dpv3 == 0 ? "" : dpv3 + "");
					headerCellpro7.setCellStyle(style33);

					headerCellpro8.setCellValue(dpv2 == 0 ? "" : dpv2 + "");
					headerCellpro8.setCellStyle(style33);

					headerCellpro9.setCellValue(dgpv15 + dpv15 + dpv14 + dpv11 + dpv8 + dpv5 + dpv3 + dpv2);
					headerCellpro9.setCellStyle(style33);
				}

				remark12 = camslistprodata.get(indx).getFinalRemark();
				dgpv15 = 0;
				dpv15 = 0;
				dpv14 = 0;
				dpv11 = 0;
				dpv8 = 0;
				dpv5 = 0;
				dpv3 = 0;
				dpv2 = 0;

			}
			if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgpv15 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				dpv15 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				dpv14 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				dpv11 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dpv8 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dpv5 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				dpv3 += camslistprodata.get(indx).getCount();
			} else if (camslistprodata.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				dpv2 += camslistprodata.get(indx).getCount();
			}
		}

		if (!remark12.equals("")) {
			XSSFRow rowHeaderpv = sheet4.createRow(prorow12++);
			XSSFCell headerCellpro = rowHeaderpv.createCell(1);
			XSSFCell headerCellpro1 = rowHeaderpv.createCell(2);
			XSSFCell headerCellpro2 = rowHeaderpv.createCell(3);
			XSSFCell headerCellpro3 = rowHeaderpv.createCell(4);
			XSSFCell headerCellpro4 = rowHeaderpv.createCell(5);
			XSSFCell headerCellpro5 = rowHeaderpv.createCell(6);
			XSSFCell headerCellpro6 = rowHeaderpv.createCell(7);
			XSSFCell headerCellpro7 = rowHeaderpv.createCell(8);
			XSSFCell headerCellpro8 = rowHeaderpv.createCell(9);
			XSSFCell headerCellpro9 = rowHeaderpv.createCell(10);

			headerCellpro.setCellValue(remark12);
			headerCellpro.setCellStyle(style33);

			headerCellpro1.setCellValue(dgpv15 == 0 ? "" : dgpv15 + "");
			headerCellpro1.setCellStyle(style33);

			headerCellpro2.setCellValue(dpv15 == 0 ? "" : dpv15 + "");
			headerCellpro2.setCellStyle(style33);

			headerCellpro3.setCellValue(dpv14 == 0 ? "" : dpv14 + "");
			headerCellpro3.setCellStyle(style33);

			headerCellpro4.setCellValue(dpv11 == 0 ? "" : dpv11 + "");
			headerCellpro4.setCellStyle(style33);

			headerCellpro5.setCellValue(dpv8 == 0 ? "" : dpv8 + "");
			headerCellpro5.setCellStyle(style33);

			headerCellpro6.setCellValue(dpv5 == 0 ? "" : dpv5 + "");
			headerCellpro6.setCellStyle(style33);

			headerCellpro7.setCellValue(dpv3 == 0 ? "" : dpv3 + "");
			headerCellpro7.setCellStyle(style33);

			headerCellpro8.setCellValue(dpv2 == 0 ? "" : dpv2 + "");
			headerCellpro8.setCellStyle(style33);

			headerCellpro9.setCellValue(dgpv15 + dpv15 + dpv14 + dpv11 + dpv8 + dpv5 + dpv3 + dpv2);
			headerCellpro9.setCellStyle(style33);
		}

////////////////////////////CALL CLOSED iteration
		int dgcl15 = 0, dcl15 = 0, dcl14 = 0, dcl11 = 0, dcl8 = 0, dcl5 = 0, dcl3 = 0, dcl2 = 0;
		String remark21 = "CALL CLOSED";
		int prorow21 = prorow12;
		for (int indx = 0; indx < callcllist.size(); indx++) {
			if (remark21 == null || remark21.equals("")) {
				break; // exits the loop if remark21 is null or empty
			}

			if (!remark21.equalsIgnoreCase(callcllist.get(indx).getOwner())) {
				if (!remark21.equals("")) {
					XSSFRow rowHeaderpd = sheet4.createRow(prorow21);
					XSSFCell headerCellpro = rowHeaderpd.createCell(1);
					XSSFCell headerCellpro1 = rowHeaderpd.createCell(2);
					XSSFCell headerCellpro2 = rowHeaderpd.createCell(3);
					XSSFCell headerCellpro3 = rowHeaderpd.createCell(4);
					XSSFCell headerCellpro4 = rowHeaderpd.createCell(5);
					XSSFCell headerCellpro5 = rowHeaderpd.createCell(6);
					XSSFCell headerCellpro6 = rowHeaderpd.createCell(7);
					XSSFCell headerCellpro7 = rowHeaderpd.createCell(8);
					XSSFCell headerCellpro8 = rowHeaderpd.createCell(9);
					XSSFCell headerCellpro9 = rowHeaderpd.createCell(10);

					headerCellpro.setCellValue("CALL CLOSED");
					headerCellpro.setCellStyle(style31);

					headerCellpro1.setCellValue(dgcl15 == 0 ? "" : dgcl15 + "");
					headerCellpro1.setCellStyle(style31);

					headerCellpro2.setCellValue(dcl15 == 0 ? "" : dcl15 + "");
					headerCellpro2.setCellStyle(style31);

					headerCellpro3.setCellValue(dcl14 == 0 ? "" : dcl14 + "");
					headerCellpro3.setCellStyle(style31);

					headerCellpro4.setCellValue(dcl11 == 0 ? "" : dcl11 + "");
					headerCellpro4.setCellStyle(style31);

					headerCellpro5.setCellValue(dcl8 == 0 ? "" : dcl8 + "");
					headerCellpro5.setCellStyle(style31);

					headerCellpro6.setCellValue(dcl5 == 0 ? "" : dcl5 + "");
					headerCellpro6.setCellStyle(style31);

					headerCellpro7.setCellValue(dcl3 == 0 ? "" : dcl3 + "");
					headerCellpro7.setCellStyle(style31);

					headerCellpro8.setCellValue(dcl2 == 0 ? "" : dcl2 + "");
					headerCellpro8.setCellStyle(style31);

					headerCellpro9.setCellValue(dgcl15 + dcl15 + dcl14 + dcl11 + dcl8 + dcl5 + dcl3 + dcl2);
					headerCellpro9.setCellStyle(style31);
				}

				remark21 = callcllist.get(indx).getOwner();
				dgcl15 = 0;
				dcl15 = 0;
				dcl14 = 0;
				dcl11 = 0;
				dcl8 = 0;
				dcl5 = 0;
				dcl3 = 0;
				dcl2 = 0;
			}

			if (callcllist.get(indx).getAgeing().equalsIgnoreCase(">15 Days")) {
				dgcl15 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("15 Days")) {
				dcl15 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("14 Days")) {
				dcl14 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("11-13 Days")) {
				dcl11 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("8-10 Days")) {
				dcl8 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("5-7 Days")) {
				dcl5 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("3-4 Days")) {
				dcl3 += callcllist.get(indx).getCount();
			} else if (callcllist.get(indx).getAgeing().equalsIgnoreCase("0-2 Days")) {
				dcl2 += callcllist.get(indx).getCount();
			}
		}

//Add the final row for the last "CALL CLOSED" owner
		if (!remark21.equals("")) {
			XSSFRow rowHeaderpd = sheet4.createRow(prorow21++);
			XSSFCell headerCellpro = rowHeaderpd.createCell(1);
			XSSFCell headerCellpro1 = rowHeaderpd.createCell(2);
			XSSFCell headerCellpro2 = rowHeaderpd.createCell(3);
			XSSFCell headerCellpro3 = rowHeaderpd.createCell(4);
			XSSFCell headerCellpro4 = rowHeaderpd.createCell(5);
			XSSFCell headerCellpro5 = rowHeaderpd.createCell(6);
			XSSFCell headerCellpro6 = rowHeaderpd.createCell(7);
			XSSFCell headerCellpro7 = rowHeaderpd.createCell(8);
			XSSFCell headerCellpro8 = rowHeaderpd.createCell(9);
			XSSFCell headerCellpro9 = rowHeaderpd.createCell(10);

			headerCellpro.setCellValue("CALL CLOSED");
			headerCellpro.setCellStyle(style31);

			headerCellpro1.setCellValue(dgcl15 == 0 ? "" : dgcl15 + "");
			headerCellpro1.setCellStyle(style31);

			headerCellpro2.setCellValue(dcl15 == 0 ? "" : dcl15 + "");
			headerCellpro2.setCellStyle(style31);

			headerCellpro3.setCellValue(dcl14 == 0 ? "" : dcl14 + "");
			headerCellpro3.setCellStyle(style31);

			headerCellpro4.setCellValue(dcl11 == 0 ? "" : dcl11 + "");
			headerCellpro4.setCellStyle(style31);

			headerCellpro5.setCellValue(dcl8 == 0 ? "" : dcl8 + "");
			headerCellpro5.setCellStyle(style31);

			headerCellpro6.setCellValue(dcl5 == 0 ? "" : dcl5 + "");
			headerCellpro6.setCellStyle(style31);

			headerCellpro7.setCellValue(dcl3 == 0 ? "" : dcl3 + "");
			headerCellpro7.setCellStyle(style31);

			headerCellpro8.setCellValue(dcl2 == 0 ? "" : dcl2 + "");
			headerCellpro8.setCellStyle(style31);

			headerCellpro9.setCellValue(dgcl15 + dcl15 + dcl14 + dcl11 + dcl8 + dcl5 + dcl3 + dcl2);
			headerCellpro9.setCellStyle(style31);
		}

		XSSFRow grandTotalRow = sheet4.createRow(prorow21++);
		XSSFCell grandTotalCell = grandTotalRow.createCell(1);
		XSSFCell grandTotalCell1 = grandTotalRow.createCell(2);
		XSSFCell grandTotalCell2 = grandTotalRow.createCell(3);
		XSSFCell grandTotalCell3 = grandTotalRow.createCell(4);
		XSSFCell grandTotalCell4 = grandTotalRow.createCell(5);
		XSSFCell grandTotalCell5 = grandTotalRow.createCell(6);
		XSSFCell grandTotalCell6 = grandTotalRow.createCell(7);
		XSSFCell grandTotalCell7 = grandTotalRow.createCell(8);
		XSSFCell grandTotalCell8 = grandTotalRow.createCell(9);
		XSSFCell grandTotalCell9 = grandTotalRow.createCell(10);

		grandTotalCell.setCellValue("Grand Total");
		grandTotalCell.setCellStyle(style30);

		grandTotalCell1.setCellValue(dg15 + dgi15 + dgp15 + dgcl15);
		grandTotalCell1.setCellStyle(style30);

		grandTotalCell2.setCellValue(d15 + di15 + dp15 + dcl15);
		grandTotalCell2.setCellStyle(style30);

		grandTotalCell3.setCellValue(d14 + di14 + dp14 + dcl14);
		grandTotalCell3.setCellStyle(style30);

		grandTotalCell4.setCellValue(d11 + di11 + dp11 + dcl11);
		grandTotalCell4.setCellStyle(style30);

		grandTotalCell5.setCellValue(d8 + di8 + dp8 + dcl8);
		grandTotalCell5.setCellStyle(style30);

		grandTotalCell6.setCellValue(d5 + di5 + dp5 + dcl5);
		grandTotalCell6.setCellStyle(style30);

		grandTotalCell7.setCellValue(d3 + di3 + dp3 + dcl3);
		grandTotalCell7.setCellStyle(style30);

		grandTotalCell8.setCellValue(d2 + di2 + dp2 + dcl2);
		grandTotalCell8.setCellStyle(style30);

		int grandTotalValue = dgcl15 + dcl15 + dcl14 + dcl11 + dcl8 + dcl5 + dcl3 + dcl2;
		grandTotalCell9.setCellValue(
				(dg15 + d15 + d14 + d11 + d8 + d5 + d3 + d2) + (dgi15 + di15 + di14 + di11 + di8 + di5 + di3 + di2)
						+ (dgp15 + dp15 + dp14 + dp11 + dp8 + dp5 + dp3 + dp2)
						+ (dgcl15 + dcl15 + dcl14 + dcl11 + dcl8 + dcl5 + dcl3 + dcl2)
						+ (dgd15 + dd15 + dd14 + dd11 + dd8 + dd5 + dd3 + dd2));
		grandTotalCell9.setCellStyle(style30);

//		headerCell113.setCellValue("Closed");
//		headerCell113.setCellStyle(style31);
//
//		headerCell114.setCellValue("Grand Total");
//		headerCell114.setCellStyle(style30);

		////////////////////////////////////////////////////////////////////// Main

//		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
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
		XSSFCell headerCell24 = rowHeader.createCell(23);
		XSSFCell headerCell25 = rowHeader.createCell(24);
		XSSFCell headerCell26 = rowHeader.createCell(25);
		XSSFCell headerCell27 = rowHeader.createCell(26);
		XSSFCell headerCell28 = rowHeader.createCell(27);
		XSSFCell headerCell29 = rowHeader.createCell(28);
		XSSFCell headerCell30 = rowHeader.createCell(29);
		XSSFCell headerCell31 = rowHeader.createCell(30);
		XSSFCell headerCell32 = rowHeader.createCell(31);
		XSSFCell headerCell33 = rowHeader.createCell(32);
		XSSFCell headerCell34 = rowHeader.createCell(33);
		XSSFCell headerCell35 = rowHeader.createCell(34);
		XSSFCell headerCell36 = rowHeader.createCell(35);
		XSSFCell headerCell37 = rowHeader.createCell(36);
		XSSFCell headerCell38 = rowHeader.createCell(37);
		XSSFCell headerCell39 = rowHeader.createCell(38);
		XSSFCell headerCell40 = rowHeader.createCell(39);
		XSSFCell headerCell41 = rowHeader.createCell(40);
		XSSFCell headerCell42 = rowHeader.createCell(41);
		XSSFCell headerCell43 = rowHeader.createCell(42);
		XSSFCell headerCell44 = rowHeader.createCell(43);
		XSSFCell headerCell45 = rowHeader.createCell(44);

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
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Inward Date");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("RecvdDate");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Call Log Date");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("CallCategory");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Call ID");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Policy No.");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Call Source");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Location");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("State");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Applicationno");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Days");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Ageing");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Prodcode");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Lpps");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Vendor");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Ownership");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Final Remark");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("PRN");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Payment Date");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Payment Reason");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("Assignment Remark");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Assignment Date");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Email Out Date");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("CKYC");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("TOF Cases");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("TOF PRN");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Assignee");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("1 Rs Status");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Repat Status");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("MWPA");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Hold Reason");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Hold Till Date");
		headerCell33.setCellStyle(style);

		headerCell34.setCellValue("Hold Remark");
		headerCell34.setCellStyle(style);

		headerCell35.setCellValue("Hold call id");
		headerCell35.setCellStyle(style);

		headerCell36.setCellValue("Channel");
		headerCell36.setCellStyle(style);

		headerCell37.setCellValue("Call Closed Reason");
		headerCell37.setCellStyle(style);

		headerCell38.setCellValue("Internal Remark");
		headerCell38.setCellStyle(style);

		headerCell39.setCellValue("Delay Reason");
		headerCell39.setCellStyle(style);

		headerCell40.setCellValue("Paytype");
		headerCell40.setCellStyle(style);

		headerCell41.setCellValue("Approval by");
		headerCell41.setCellStyle(style);

		headerCell42.setCellValue("Call Assigned by");
		headerCell42.setCellStyle(style);

		headerCell43.setCellValue("Assigned by date");
		headerCell43.setCellStyle(style);

		headerCell44.setCellValue("Call Assigned to me");
		headerCell44.setCellStyle(style);

		headerCell45.setCellValue("Assigned to me date");
		headerCell45.setCellStyle(style);

		List<SurrenderModel> transactionList = surrenderRepo.SurrenderExport();
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell inwarddate = empDataRow.createCell(0);
			XSSFCell recvddate = empDataRow.createCell(1);
			XSSFCell callLog = empDataRow.createCell(2);
			XSSFCell subtype = empDataRow.createCell(3);
			XSSFCell callcategory = empDataRow.createCell(4);
			XSSFCell callid = empDataRow.createCell(5);
			XSSFCell policyno = empDataRow.createCell(6);
			XSSFCell callsource = empDataRow.createCell(7);
			XSSFCell location = empDataRow.createCell(8);
			XSSFCell state = empDataRow.createCell(9);
			XSSFCell applicationno = empDataRow.createCell(10);
			XSSFCell days = empDataRow.createCell(11);
			XSSFCell ageing = empDataRow.createCell(12);
			XSSFCell prodcode = empDataRow.createCell(13);
			XSSFCell lpps = empDataRow.createCell(14);
			XSSFCell vendor = empDataRow.createCell(15);
			XSSFCell ownership = empDataRow.createCell(16);
			XSSFCell remarkFinal = empDataRow.createCell(17);
			XSSFCell prn = empDataRow.createCell(18);
			XSSFCell paymentdate = empDataRow.createCell(19);
			XSSFCell paymentreason = empDataRow.createCell(20);
			XSSFCell assignmentremark = empDataRow.createCell(21);
			XSSFCell assignmentdate = empDataRow.createCell(22);
			XSSFCell emailoutdate = empDataRow.createCell(23);
			XSSFCell ckyc = empDataRow.createCell(24);
			XSSFCell tofcase = empDataRow.createCell(25);
			XSSFCell tofprn = empDataRow.createCell(26);
			XSSFCell assignee = empDataRow.createCell(27);
			XSSFCell onersstatus = empDataRow.createCell(28);
			XSSFCell repatstatus = empDataRow.createCell(29);
			XSSFCell mwpa = empDataRow.createCell(30);
			XSSFCell holdremark = empDataRow.createCell(31);
			XSSFCell holdtilldate = empDataRow.createCell(32);
			XSSFCell holdremark1 = empDataRow.createCell(33);
			XSSFCell holdcall = empDataRow.createCell(34);
			XSSFCell channel = empDataRow.createCell(35);
			XSSFCell callclosedreason = empDataRow.createCell(36);
			XSSFCell internalRemark = empDataRow.createCell(37);
			XSSFCell delayReason = empDataRow.createCell(38);
			XSSFCell paytype = empDataRow.createCell(39);
			XSSFCell approveby = empDataRow.createCell(40);
			XSSFCell callassignby = empDataRow.createCell(41);
			XSSFCell assignbydate = empDataRow.createCell(42);
			XSSFCell assigntome = empDataRow.createCell(43);
			XSSFCell assigntomeDate = empDataRow.createCell(44);

			inwarddate.setCellValue(transactionList.get(row - 1).getTodaydate());
			recvddate.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());
			callLog.setCellValue(transactionList.get(row - 1).getCallLog());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callcategory.setCellValue(transactionList.get(row - 1).getCallcategory());
			callid.setCellValue(transactionList.get(row - 1).getCallid());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			location.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			prodcode.setCellValue(transactionList.get(row - 1).getProdcode());
			lpps.setCellValue(transactionList.get(row - 1).getLpps_amount() == null ? null
					: transactionList.get(row - 1).getLpps_amount());

//			lpps.setCellType(Cell.CELL_TYPE_BOOLEAN);;
			CellStyle styleLpps = workbook.createCellStyle();
			styleLpps.setDataFormat(workbook.createDataFormat().getFormat("@"));
			lpps.setCellStyle(styleLpps);

			// ...
//			lpps.setCellValue(Double.parseDouble(transactionList.get(row - 1).getLpps_amount()));
			// ...

			vendor.setCellValue(transactionList.get(row - 1).getVendor());
			ownership.setCellValue(transactionList.get(row - 1).getOwner());
			remarkFinal.setCellValue(transactionList.get(row - 1).getFinalRemark());
			prn.setCellValue(transactionList.get(row - 1).getPrn());
			paymentdate.setCellValue(transactionList.get(row - 1).getPatmentDate());
			paymentreason.setCellValue(transactionList.get(row - 1).getPaymentReason());
			assignmentremark.setCellValue(transactionList.get(row - 1).getAssignmentremark());
			assignmentdate.setCellValue(transactionList.get(row - 1).getAssignmentdate());
			emailoutdate.setCellValue(transactionList.get(row - 1).getEmailoutdate());
			ckyc.setCellValue(transactionList.get(row - 1).getIssueauth());
			tofcase.setCellValue(transactionList.get(row - 1).getTofCase());
			tofprn.setCellValue(transactionList.get(row - 1).getTofprn());
			assignee.setCellValue(transactionList.get(row - 1).getAssignee());
			onersstatus.setCellValue(transactionList.get(row - 1).getOnersstatus());
			repatstatus.setCellValue(transactionList.get(row - 1).getRepatstatus());
			mwpa.setCellValue(transactionList.get(row - 1).getMwpa());
			holdremark.setCellValue(transactionList.get(row - 1).getHoldsubtypeold());
			holdtilldate.setCellValue(transactionList.get(row - 1).getHoldTilldate());
			holdremark1.setCellValue(transactionList.get(row - 1).getHoldsubtype());
			holdcall.setCellValue(transactionList.get(row - 1).getHoldcallid());
			channel.setCellValue(transactionList.get(row - 1).getChannel());
			callclosedreason.setCellValue(transactionList.get(row - 1).getCallClosedreason());
			internalRemark.setCellValue(transactionList.get(row - 1).getInstructions());
			delayReason.setCellValue(transactionList.get(row - 1).getDefectReason());
			paytype.setCellValue(transactionList.get(row - 1).getPaytype());
			approveby.setCellValue(transactionList.get(row - 1).getApproveby());
			callassignby.setCellValue(transactionList.get(row - 1).getCallassignby());
			assignbydate.setCellValue(transactionList.get(row - 1).getAssignmentdate());
			assigntome.setCellValue(transactionList.get(row - 1).getAssigntome());
			assigntomeDate.setCellValue(transactionList.get(row - 1).getAssigntomeDate());

			inwarddate.setCellStyle(style1);
			recvddate.setCellStyle(style1);
			callLog.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callcategory.setCellStyle(style1);
			callid.setCellStyle(style1);
			policyno.setCellStyle(style1);
			callsource.setCellStyle(style1);
			location.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			prodcode.setCellStyle(style1);
			lpps.setCellStyle(style1);
			vendor.setCellStyle(style1);
			ownership.setCellStyle(style1);
			remarkFinal.setCellStyle(style1);
			prn.setCellStyle(style1);
			paymentdate.setCellStyle(style1);
			paymentreason.setCellStyle(style1);
			assignmentremark.setCellStyle(style1);
			assignmentdate.setCellStyle(style1);
			emailoutdate.setCellStyle(style1);
			tofcase.setCellStyle(style1);
			tofprn.setCellStyle(style1);
			assignee.setCellStyle(style1);
			onersstatus.setCellStyle(style1);
			repatstatus.setCellStyle(style1);
			mwpa.setCellStyle(style1);
			holdremark.setCellStyle(style1);
			holdcall.setCellStyle(style1);
			channel.setCellStyle(style1);
			state.setCellStyle(style1);
			ckyc.setCellStyle(style1);
			callclosedreason.setCellStyle(style1);
			internalRemark.setCellStyle(style1);
			delayReason.setCellStyle(style1);
			paytype.setCellStyle(style1);
			approveby.setCellStyle(style1);
			callassignby.setCellStyle(style1);
			assignbydate.setCellStyle(style1);
			assigntome.setCellStyle(style1);
			assigntomeDate.setCellStyle(style1);
			holdtilldate.setCellStyle(style1);
			holdremark1.setCellStyle(style1);

		}

		try (FileOutputStream outputStream = new FileOutputStream(
				"\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\SurrenderExport_" + today + ".xlsx")) {
//				"//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today + ".xlsx")) {
			workbook.write(outputStream);
//			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Cheque Reprocessing Revalidation/Unclaim Reinstatement" + today
//					+ ".xlsx";
			String fileName = "\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Export\\SurrenderExport_" + today
					+ ".xlsx";
			File file = new File(fileName);
			// System.out.println("file name is............. " + file);
			String filename = file.toString();
			// System.out.println("filename is............. " + filename);
			outputStream.flush();
			outputStream.close();
			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()).body(resource);
		}

	}

}
