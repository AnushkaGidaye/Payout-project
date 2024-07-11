package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.CncFileExportService;
import com.prodata.Payoutprocess.model.ExportCncFile;

@Controller
@RequestMapping("/other")
public class OthersExport {

	@Autowired
	public JdbcTemplate jdbctemplate;

	@Autowired
	CncFileExportService cncexportservice;

	@PostMapping("/Cncother")
	public ResponseEntity<InputStreamResource> payoutfileexport(@RequestParam("others") String others, Model m,
			RedirectAttributes attributes, HttpSession s) throws FileNotFoundException, IOException {

		String[] other = others.split(",");
		String param = "";
		boolean first = true;
		for (String val : other) {
			if (first) {
				param = "'" + val + "'";
				first = false;
			} else {
				param = param + ", '" + val + "'";
			}
		}

		if ("".equals(param)) {
			param = "'DG Payout', 'Cheque Reprocessing/Revalidation','Unclaimed Risk Decline','Repat Letter for Payout','NRI TDS','Cheque Reprocessing/Revalidation'";
		}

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

		XSSFFont font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints((short) 11);
		font.setBold(true);

		XSSFFont font1 = workbook.createFont();
		font1.setFontName("Calibri");
		font1.setFontHeightInPoints((short) 11);

		DataFormat fmt2 = workbook.createDataFormat();
		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setDataFormat(fmt2.getFormat("@"));

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setDataFormat(fmt2.getFormat("@"));
		style.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		style.setBorderTop(BorderStyle.THIN);
		style.setBorderBottom(BorderStyle.THIN);
		style.setBorderRight(BorderStyle.THIN);
		style.setBorderLeft(BorderStyle.THIN);

		XSSFCellStyle style1 = workbook.createCellStyle();
		style1.setFont(font1);
		style1.setDataFormat(fmt2.getFormat("@"));
		style1.setBorderTop(BorderStyle.THIN);
		style1.setBorderBottom(BorderStyle.THIN);
		style1.setBorderRight(BorderStyle.THIN);
		style1.setBorderLeft(BorderStyle.THIN);

		headerCell1.setCellValue("Callid");
		headerCell1.setCellStyle(style);

		headerCell2.setCellValue("RecvdDateDateFormat");
		headerCell2.setCellStyle(style);

		headerCell3.setCellValue("Calltype");
		headerCell3.setCellStyle(style);

		headerCell4.setCellValue("Subtype");
		headerCell4.setCellStyle(style);

		headerCell5.setCellValue("Callcategory");
		headerCell5.setCellStyle(style);

		headerCell6.setCellValue("Policyno");
		headerCell6.setCellStyle(style);

		headerCell7.setCellValue("Owner");
		headerCell7.setCellStyle(style);

		headerCell8.setCellValue("Callsource");
		headerCell8.setCellStyle(style);

		headerCell9.setCellValue("Location1");
		headerCell9.setCellStyle(style);

		headerCell10.setCellValue("State");
		headerCell10.setCellStyle(style);

		headerCell11.setCellValue("Calldesc");
		headerCell11.setCellStyle(style);

		headerCell12.setCellValue("Custid");
		headerCell12.setCellStyle(style);

		headerCell13.setCellValue("Applicationno");
		headerCell13.setCellStyle(style);

		headerCell14.setCellValue("Callstatus");
		headerCell14.setCellStyle(style);

		headerCell15.setCellValue("Tatdate");
		headerCell15.setCellStyle(style);

		headerCell16.setCellValue("Expectedclosuredatetime");
		headerCell16.setCellStyle(style);

		headerCell17.setCellValue("Today's date");
		headerCell17.setCellStyle(style);

		headerCell18.setCellValue("Committat");
		headerCell18.setCellStyle(style);

		headerCell19.setCellValue("Days");
		headerCell19.setCellStyle(style);

		headerCell20.setCellValue("Ageing");
		headerCell20.setCellStyle(style);

		headerCell21.setCellValue("Esc Age");
		headerCell21.setCellStyle(style);

		headerCell22.setCellValue("TAT Status");
		headerCell22.setCellStyle(style);

		headerCell23.setCellValue("Recvdby");
		headerCell23.setCellStyle(style);

		headerCell24.setCellValue("Callsourceref");
		headerCell24.setCellStyle(style);

		headerCell25.setCellValue("Prodcode");
		headerCell25.setCellStyle(style);

		headerCell26.setCellValue("Nri");
		headerCell26.setCellStyle(style);

		headerCell27.setCellValue("Recvdtime");
		headerCell27.setCellStyle(style);

		headerCell28.setCellValue("Callalerts");
		headerCell28.setCellStyle(style);

		headerCell29.setCellValue("Modeofdispatch");
		headerCell29.setCellStyle(style);

		headerCell30.setCellValue("Express Payout");
		headerCell30.setCellStyle(style);

		headerCell31.setCellValue("Agentid");
		headerCell31.setCellStyle(style);

		headerCell32.setCellValue("Advisorname");
		headerCell32.setCellStyle(style);

		headerCell33.setCellValue("Affinity/Non affinity");
		headerCell33.setCellStyle(style);

		List<ExportCncFile> transactionList = cncexportservice.Other(param);
		for (int row = 1; row <= transactionList.size(); row++) {
			XSSFRow empDataRow = sheet.createRow(row);

			XSSFCell callid = empDataRow.createCell(0);
			XSSFCell recvddatedateformat = empDataRow.createCell(1);
			XSSFCell calltype = empDataRow.createCell(2);
			XSSFCell subtype = empDataRow.createCell(3);
			XSSFCell callcategory = empDataRow.createCell(4);
			XSSFCell policyno = empDataRow.createCell(5);
			XSSFCell owner = empDataRow.createCell(6);
			XSSFCell callsource = empDataRow.createCell(7);
			XSSFCell location1 = empDataRow.createCell(8);
			XSSFCell state = empDataRow.createCell(9);
			XSSFCell calldesc = empDataRow.createCell(10);
			XSSFCell custid = empDataRow.createCell(11);
			XSSFCell applicationno = empDataRow.createCell(12);
			XSSFCell callstatus = empDataRow.createCell(13);
			XSSFCell tatdate = empDataRow.createCell(14);
			XSSFCell expectedclosuredatetime = empDataRow.createCell(15);
			XSSFCell todaydate = empDataRow.createCell(16);
			XSSFCell committat = empDataRow.createCell(17);
			XSSFCell days = empDataRow.createCell(18);
			XSSFCell ageing = empDataRow.createCell(19);
			XSSFCell escage = empDataRow.createCell(20);
			XSSFCell tatstatus = empDataRow.createCell(21);
			XSSFCell recvdby = empDataRow.createCell(22);
			XSSFCell callsourceref = empDataRow.createCell(23);
			XSSFCell prodcode = empDataRow.createCell(24);
			XSSFCell nri = empDataRow.createCell(25);
			XSSFCell recvdtime = empDataRow.createCell(26);
			XSSFCell callalerts = empDataRow.createCell(27);
			XSSFCell modeofdispatch = empDataRow.createCell(28);
			XSSFCell expresspayout = empDataRow.createCell(29);
			XSSFCell agentid = empDataRow.createCell(30);
			XSSFCell advisorname = empDataRow.createCell(31);
			XSSFCell affinitynonaffinity = empDataRow.createCell(32);

			callid.setCellValue(transactionList.get(row - 1).getCallid());
			recvddatedateformat.setCellValue(transactionList.get(row - 1).getRecvddatedateformat());
			calltype.setCellValue(transactionList.get(row - 1).getCalltype());
			subtype.setCellValue(transactionList.get(row - 1).getSubtype());
			callcategory.setCellValue(transactionList.get(row - 1).getCallcategory());
			policyno.setCellValue(transactionList.get(row - 1).getPolicyno());
			owner.setCellValue(transactionList.get(row - 1).getOwner());
			callsource.setCellValue(transactionList.get(row - 1).getCallsource());
			location1.setCellValue(transactionList.get(row - 1).getLocation1());
			state.setCellValue(transactionList.get(row - 1).getState());
			calldesc.setCellValue(transactionList.get(row - 1).getCalldesc());
			custid.setCellValue(transactionList.get(row - 1).getCustid());
			applicationno.setCellValue(transactionList.get(row - 1).getApplicationno());
			callstatus.setCellValue(transactionList.get(row - 1).getCallstatus());
			tatdate.setCellValue(transactionList.get(row - 1).getTatdate());
			expectedclosuredatetime.setCellValue(transactionList.get(row - 1).getExpectedclosuredatetime());
			todaydate.setCellValue(transactionList.get(row - 1).getTodaydate());
			committat.setCellValue(transactionList.get(row - 1).getCommittat());
			days.setCellValue(transactionList.get(row - 1).getDays());
			ageing.setCellValue(transactionList.get(row - 1).getAgeing());
			escage.setCellValue(transactionList.get(row - 1).getEscage());
			tatstatus.setCellValue(transactionList.get(row - 1).getTatstatus());
			recvdby.setCellValue(transactionList.get(row - 1).getRecvdby());
			callsourceref.setCellValue(transactionList.get(row - 1).getCallsourceref());
			prodcode.setCellValue(transactionList.get(row - 1).getProdcode());
			nri.setCellValue(transactionList.get(row - 1).getNri());
			recvdtime.setCellValue(transactionList.get(row - 1).getRecvdtime());
			callalerts.setCellValue(transactionList.get(row - 1).getCallalerts());
			modeofdispatch.setCellValue(transactionList.get(row - 1).getModeofdispatch());
			expresspayout.setCellValue(transactionList.get(row - 1).getExpresspayout());
			agentid.setCellValue(transactionList.get(row - 1).getAgentid());
			advisorname.setCellValue(transactionList.get(row - 1).getAdvisorname());
			affinitynonaffinity.setCellValue(transactionList.get(row - 1).getAffinitynonaffinity());

			callid.setCellStyle(style1);
			recvddatedateformat.setCellStyle(style1);
			calltype.setCellStyle(style1);
			subtype.setCellStyle(style1);
			callcategory.setCellStyle(style1);
			policyno.setCellStyle(style1);
			owner.setCellStyle(style1);
			callsource.setCellStyle(style1);
			location1.setCellStyle(style1);
			state.setCellStyle(style1);
			calldesc.setCellStyle(style1);
			custid.setCellStyle(style1);
			applicationno.setCellStyle(style1);
			callstatus.setCellStyle(style1);
			tatdate.setCellStyle(style1);
			expectedclosuredatetime.setCellStyle(style1);
			todaydate.setCellStyle(style1);
			committat.setCellStyle(style1);
			days.setCellStyle(style1);
			ageing.setCellStyle(style1);
			escage.setCellStyle(style1);
			tatstatus.setCellStyle(style1);
			recvdby.setCellStyle(style1);
			callsourceref.setCellStyle(style1);
			prodcode.setCellStyle(style1);
			nri.setCellStyle(style1);
			recvdtime.setCellStyle(style1);
			callalerts.setCellStyle(style1);
			modeofdispatch.setCellStyle(style1);
			expresspayout.setCellStyle(style1);
			agentid.setCellStyle(style1);
			advisorname.setCellStyle(style1);
			affinitynonaffinity.setCellStyle(style1);

		}
		
		Date date = Calendar.getInstance().getTime();
		DateFormat Formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = Formatter.format(date);
		
		try (FileOutputStream outputStream = new FileOutputStream("//192.168.6.211//upload/payout/Cncbased Export/Others/Others" + today + ".xlsx"))
		//try (FileOutputStream outputStream = new FileOutputStream("C://Shubham/Payout/export/Others"+today+".xlsx")) 
		{
			workbook.write(outputStream);
			String fileName = "//192.168.6.211//upload/payout/Cncbased Export/Others/Others" + today + ".xlsx";
			//String fileName = "C://Shubham/Payout/export/Others"+today+".xlsx";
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
