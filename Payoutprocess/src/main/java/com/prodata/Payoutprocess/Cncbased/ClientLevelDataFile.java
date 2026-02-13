package com.prodata.Payoutprocess.Cncbased;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.SurrenderUploadService;
import com.prodata.Payoutprocess.Service.UploadProcessor;
import com.prodata.Payoutprocess.Service.impl.SurrenderUploadServiceImpl;
import com.prodata.Payoutprocess.model.UserModel;

@Service
public class ClientLevelDataFile implements UploadProcessor {

	@Autowired
	SurrenderUploadService surrenderUploadService;

	@Autowired
	SurrenderUploadServiceImpl surrenderUploadServiceImpl;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Override
	public String processFile(MultipartFile file, HttpSession s) {
//		try {

//			XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
//			XSSFSheet sheet = workbook.getSheetAt(0);
//			List<String> excelColums = new ArrayList<String>();
//			XSSFRow headerRow = sheet.getRow(0);
//			for (int colIndx = 0; colIndx < headerRow.getPhysicalNumberOfCells(); colIndx++) {
//				excelColums.add(headerRow.getCell(colIndx).getStringCellValue());
//			}

//			if (!validateHeader(excelColums)) {
//				return "failed";
//			}

//			List<MapSqlParameterSource> paramList = new ArrayList<MapSqlParameterSource>();
//			for (int rowIndx = 1; rowIndx < sheet.getPhysicalNumberOfRows(); rowIndx++) {
//
//				XSSFRow row = sheet.getRow(rowIndx);
//				if (row.getCell(0) == null)
//					break;

//				String date = row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue();
//				String callid = row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue();
//				String recvddatedateformat = row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue();
//				String calltype = row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue();
//				String subtype = row.getCell(4) == null ? "" : row.getCell(4).getStringCellValue();
//				String callcategory = row.getCell(5) == null ? "" : row.getCell(5).getStringCellValue();
//				String policyno = row.getCell(6) == null ? "" : row.getCell(6).getStringCellValue();
//				String owner = row.getCell(7) == null ? "" : row.getCell(7).getStringCellValue();
//				String callsource = row.getCell(8) == null ? "" : row.getCell(8).getStringCellValue();
//				String location1 = row.getCell(9) == null ? "" : row.getCell(9).getStringCellValue();
//				String state = row.getCell(10) == null ? "" : row.getCell(10).getStringCellValue();
//				String calldesc = row.getCell(11) == null ? "" : row.getCell(11).getStringCellValue();
//				String custId = row.getCell(12) == null ? "" : row.getCell(12).getStringCellValue();
//				String applicationno = row.getCell(13) == null ? "" : row.getCell(13).getStringCellValue();
//				String callstatus = row.getCell(14) == null ? "" : row.getCell(14).getStringCellValue();
//				String tatdate = row.getCell(15) == null ? "" : row.getCell(15).getStringCellValue();
//				String expectedclosuredatetime = row.getCell(16) == null ? "" : row.getCell(16).getStringCellValue();
//				String todaysdate = row.getCell(17) == null ? "" : row.getCell(17).getStringCellValue();
//				String committat = row.getCell(18) == null ? "" : row.getCell(18).getStringCellValue();
//				String days = row.getCell(19) == null ? "" : row.getCell(19).getStringCellValue();
//				String ageing = row.getCell(20) == null ? "" : row.getCell(20).getStringCellValue();
//				String escage = row.getCell(21) == null ? "" : row.getCell(21).getStringCellValue();
//				String tatstatus = row.getCell(22) == null ? "" : row.getCell(22).getStringCellValue();
//				String recvdby = row.getCell(23) == null ? "" : row.getCell(23).getStringCellValue();
//				String callsourceref = row.getCell(24) == null ? "" : row.getCell(24).getStringCellValue();
//				String prodcode = row.getCell(25) == null ? "" : row.getCell(25).getStringCellValue();
//				String nri = row.getCell(26) == null ? "" : row.getCell(26).getStringCellValue();
//				String recvdtime = row.getCell(27) == null ? "" : row.getCell(27).getStringCellValue();
//				String callalerts = row.getCell(28) == null ? "" : row.getCell(28).getStringCellValue();
//				String modeofdispatch = row.getCell(29) == null ? "" : row.getCell(29).getStringCellValue();
//				String expresspayout = row.getCell(30) == null ? "" : row.getCell(30).getStringCellValue();
//				String agentid = row.getCell(31) == null ? "" : row.getCell(31).getStringCellValue();
//				String advisorname = row.getCell(32) == null ? "" : row.getCell(32).getStringCellValue();
//				String affinityNonaffinity = row.getCell(33) == null ? "" : row.getCell(33).getStringCellValue();
//				String a = row.getCell(34) == null ? "" : row.getCell(34).getStringCellValue();
//
//
//				surrenderUploadService.insertclientID(date, callid, recvddatedateformat, calltype, subtype, callcategory,
//						policyno, owner, callsource, location1, state, calldesc, custId,
//						applicationno, callstatus, tatdate, expectedclosuredatetime, todaysdate, committat, days, ageing,
//						escage, tatstatus, recvdby, callsourceref, prodcode, nri, recvdtime,
//						callalerts, modeofdispatch, expresspayout, agentid, advisorname, affinityNonaffinity,a, paramList);
//			}
//
//			surrenderUploadService.insertclientID(paramList, s);
//
//			jdbctemplate.update(
//					"update [payout].[dbo].[Surrender_FileName] set flag='N' where [FileName]='Client Level data file'");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			return "column";
//		}
//		return "ClientLevelDataFileSucess";

		////////////////////////////////////// SQL//////////////////////////////

		String j = "";

		UserModel user = (UserModel) s.getAttribute("user");
		String userName = user.getEmpid();
		// System.out.println("userName" + userName);

		Date date = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date);

		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");

		String[] n = directory.list();
		File file1 = null;
		String str = "";

		for (String string : n) {
			if (string.contains("Client Level Changes data")) {

				file1 = new File(directory, string);

				if (file1.exists()) {
					try {

						surrenderUploadService.uplclientfile(string);

						str = "ClientLevelDataFileSucess";

					} catch (Exception e) {
						e.printStackTrace();
						str = "column";
					}
				}
			}

		}
		return str;

	}

	public int uplclientLevel() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Client Level Changes data")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = surrenderUploadServiceImpl.uplclientfile(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

	public int uplDisbrSpool() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Disbursal Spool")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = surrenderUploadServiceImpl.uplDisbusalSP(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

	public int uplhldSU() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Hold File")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = surrenderUploadServiceImpl.uplholdSU(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

	public int uplIBankcncSU() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("CNC I BANK")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = surrenderUploadServiceImpl.uplIBankSU(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}

	public int uplAssigntomeSU() {

		int flag = 0;
//		File directory = new File("C:\\ChequeAutomation\\");
		File directory = new File("\\\\192.168.6.211\\upload\\Payout Upload\\Surrender Upload File\\");
		String[] n = directory.list();

		File file = null;
		for (String string : n) {
			if (string.contains("Assign to me")) {
				file = new File(directory, string);
				if (file.exists()) {
					try {
						boolean f = surrenderUploadServiceImpl.uplAssigntomeSU(string);

						if (f == true) {

							flag = 1;

						}

					}

					catch (Exception e) {
						flag = 0;
						e.printStackTrace();

					}
				}
			}
		}
		return flag;
	}
}
