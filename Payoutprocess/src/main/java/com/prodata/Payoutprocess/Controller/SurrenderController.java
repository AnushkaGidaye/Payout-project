package com.prodata.Payoutprocess.Controller;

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

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.SurrenderService;
import com.prodata.Payoutprocess.model.SurrenderDiscModel;
import com.prodata.Payoutprocess.model.SurrenderModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SurrenderRepo;
import com.prodata.Payoutprocess.repo.UploadExportSummary;

@Controller
@RequestMapping("/surrender")
public class SurrenderController {

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	SurrenderRepo surrenderRepo;

	@Autowired
	SurrenderService surrenderService;

	@Autowired
	UploadExportSummary uploadExportSummary;

	@GetMapping("/surrenderhomepage")
	public String surrender(Model m) {
		return "Surrender";
	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		surrenderRepo.exeQuery();

		return "Surrender";

	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[Surrender_FileName] set flag='Y'");
		List<String> uploadList = surrenderRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "Surrender";

	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y'");
		List<String> downloadlist = surrenderRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "Surrender";
	}

	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		surrenderRepo.exeQuery();
		return "Surrender";
	}

	@GetMapping("/SurrenderCases") // count
	public String Cheque(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderCount(s);
		List<SurrenderModel> list = surrenderService.surrenderCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ToDoListSurrender";

	}

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDataEntry";
	}

	@GetMapping("/fetchDiscData") // database through fetch data UI with policy and call id
	public String fetchDiscData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderDiscPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();

		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDiscrepancyPool";
	}

	@GetMapping("/fetchResolvedData") // database through fetch data UI with policy and call id
	public String fetchResolvedData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderResolvedPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "AssignmentResolvedSurrender";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReserved(surrender);
			return "redirect:/surrender/SurrenderCases";
		}

		else if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupee(surrender);
			return "redirect:/surrender/SurrenderCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDis(discrepancy);

			return "redirect:/surrender/SurrenderCases";

		}

	}

	@PostMapping("/saveAssignmentResolv")
	public String saveAssignmentResolv(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeResolve(surrender);
			return "redirect:/surrender/SurrenderAssignmentResolved";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='DISCREPANCY POOL' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDisResolved(discrepancy);

			return "redirect:/surrender/SurrenderAssignmentResolved";

		}

	}

	@PostMapping("/saveSurrenderAddDetails")
	public String saveRepatAddDetails(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callid, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null) {
		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateonersSplit(surrender);
			return "redirect:/surrender/fetchData?policyno=" + policyno + "&callid=" + callid;

		} else {

			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag_NRO='DiscrepancyY' , Current_Status_NRO='DISCREPANCY POOL' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.savediscSplit(discrepancy);
			return "redirect:/surrender/fetchData?policyno=\" + policyno + \"&callid=\" + callid";
		}

	}

	@PostMapping("/saveandnext")
	public String savenext(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {
		List<SurrenderModel> list = surrenderService.surrenderCaseList(s);

		if (discrepancy.getDiscrepancyTag() == null) {

			String updateOneRupee = surrenderRepo.updateOneRupee(surrender);

			return "redirect:/surrender/SurrenderCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDis(discrepancy);
			return "redirect:/surrender/SurrenderCases";
		}
	}

	@GetMapping("/OneRupeeCases") // count
	public String OneRupee(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderOneRupeeCount(s);
		List<SurrenderModel> list = surrenderService.surrenderOneRupeeList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "OneRupeeCaseList";

	}

//	

	@GetMapping("/SurrenderDiscCases") // Discrpancy count
	public String SurrenderDiscCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderDiscrpancyCount(s);
		List<SurrenderModel> list = surrenderService.surrenderDiscrpancyCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "SurrenderDiscrplist";

	}

	@GetMapping("/SurrenderAssignmentResolved") // Discrpancy count
	public String SurrenderAssignmentResolved(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderAssigmentResolveCount(s);
		List<SurrenderModel> list = surrenderService.surrenderAssigmentResolveCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ToDoListSurrenderAssignmentResol";

	}

	@PostMapping("/searchCase")
	public String searchCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "ToDoListSurrender";
	}

	@GetMapping("/executecnc")
	public ResponseEntity<InputStreamResource> executecnc() throws FileNotFoundException, IOException {

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String today = formatter.format(date1);

		XSSFWorkbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Summary");
		Sheet sheet1 = workbook.createSheet("Todaysfreshcnc");
		Sheet sheet2 = workbook.createSheet("calllogbutintimationnotrecv");
		Sheet sheet3 = workbook.createSheet("Totalcncrecv");
		Sheet sheet4 = workbook.createSheet("INTIMATION RECV BUT CALL NOT LOG");
		Sheet sheet5 = workbook.createSheet("DUPLICATE POLICY");

		XSSFCellStyle style = workbook.createCellStyle();
		CellStyle headerCellStyle = workbook.createCellStyle();
		style.setWrapText(true);

		String columns[] = new String[2];
		columns[0] = "Status";
		columns[1] = "Total";

		String columns1[] = new String[34];
		columns1[0] = "Callid";
		columns1[1] = "RecvdDateDateFormat";
		columns1[2] = "Calltype";
		columns1[3] = "Subtype";
		columns1[4] = "Callcategory";
		columns1[5] = "Policyno";
		columns1[6] = "Owner";
		columns1[7] = "Callsource";
		columns1[8] = "Location1";
		columns1[9] = "State";
		columns1[10] = "Calldesc";
		columns1[11] = "Custid";
		columns1[12] = "Applicationno";
		columns1[13] = "Callstatus";
		columns1[14] = "Tatdate";
		columns1[15] = "Expectedclosuredatetime";
		columns1[16] = "Todays_date";
		columns1[17] = "Committat";
		columns1[18] = "Days";
		columns1[19] = "Ageing";
		columns1[20] = "Esc_Age";
		columns1[21] = "TAT_Status";
		columns1[22] = "Recvdby";
		columns1[23] = "Callsourceref";
		columns1[24] = "Prodcode";
		columns1[25] = "Nri";
		columns1[26] = "Recvdtime";
		columns1[27] = "Callalerts";
		columns1[28] = "Modeofdispatch";
		columns1[29] = "Express_Payout";
		columns1[30] = "Agentid";
		columns1[31] = "Advisorname";
		columns1[32] = "Affinity_Non_affinity";
		columns1[33] = "Remark";

		String columns2[] = new String[34];
		columns2[0] = "Callid";
		columns2[1] = "RecvdDateDateFormat";
		columns2[2] = "Calltype";
		columns2[3] = "Subtype";
		columns2[4] = "Callcategory";
		columns2[5] = "Policyno";
		columns2[6] = "Owner";
		columns2[7] = "Callsource";
		columns2[8] = "Location1";
		columns2[9] = "State";
		columns2[10] = "Calldesc";
		columns2[11] = "Custid";
		columns2[12] = "Applicationno";
		columns2[13] = "Callstatus";
		columns2[14] = "Tatdate";
		columns2[15] = "Expectedclosuredatetime";
		columns2[16] = "Todays_date";
		columns2[17] = "Committat";
		columns2[18] = "Days";
		columns2[19] = "Ageing";
		columns2[20] = "Esc_Age";
		columns2[21] = "TAT_Status";
		columns2[22] = "Recvdby";
		columns2[23] = "Callsourceref";
		columns2[24] = "Prodcode";
		columns2[25] = "Nri";
		columns2[26] = "Recvdtime";
		columns2[27] = "Callalerts";
		columns2[28] = "Modeofdispatch";
		columns2[29] = "Express_Payout";
		columns2[30] = "Agentid";
		columns2[31] = "Advisorname";
		columns2[32] = "Affinity_Non_affinity";
		columns2[33] = "Remark";

		String columns3[] = new String[34];
		columns3[0] = "Callid";
		columns3[1] = "RecvdDateDateFormat";
		columns3[2] = "Calltype";
		columns3[3] = "Subtype";
		columns3[4] = "Callcategory";
		columns3[5] = "Policyno";
		columns3[6] = "Owner";
		columns3[7] = "Callsource";
		columns3[8] = "Location1";
		columns3[9] = "State";
		columns3[10] = "Calldesc";
		columns3[11] = "Custid";
		columns3[12] = "Applicationno";
		columns3[13] = "Callstatus";
		columns3[14] = "Tatdate";
		columns3[15] = "Expectedclosuredatetime";
		columns3[16] = "Todays_date";
		columns3[17] = "Committat";
		columns3[18] = "Days";
		columns3[19] = "Ageing";
		columns3[20] = "Esc_Age";
		columns3[21] = "TAT_Status";
		columns3[22] = "Recvdby";
		columns3[23] = "Callsourceref";
		columns3[24] = "Prodcode";
		columns3[25] = "Nri";
		columns3[26] = "Recvdtime";
		columns3[27] = "Callalerts";
		columns3[28] = "Modeofdispatch";
		columns3[29] = "Express_Payout";
		columns3[30] = "Agentid";
		columns3[31] = "Advisorname";
		columns3[32] = "Affinity_Non_affinity";
		columns3[33] = "Remark";

		String columns4[] = new String[17];
		columns4[0] = "LAN_No";
		columns4[1] = "Policy_No";
		columns4[2] = "Intimation_Date";
		columns4[3] = "Intimation_Rec_Date";
		columns4[4] = "Deceased_name";
		columns4[5] = "Nominee_Name";
		columns4[6] = "Partner_name";
		columns4[7] = "Sum_Assured";
		columns4[8] = "MPH_amt";
		columns4[9] = "Nominee_Amt";
		columns4[10] = "Nominee_Ac_No";
		columns4[11] = "IFSC_code";
		columns4[12] = "RCD";
		columns4[13] = "DOD";
		columns4[14] = "CALL_ID";
		columns4[15] = "Call_Log_Date";
		columns4[16] = "trackerstatus";

		String columns5[] = new String[34];
		columns5[0] = "Callid";
		columns[1] = "RecvdDateDateFormat";
		columns5[2] = "Calltype";
		columns5[3] = "Subtype";
		columns5[4] = "Callcategory";
		columns5[5] = "Policyno";
		columns5[6] = "Owner";
		columns5[7] = "Callsource";
		columns5[8] = "Location1";
		columns5[9] = "State";
		columns5[10] = "Calldesc";
		columns5[11] = "Custid";
		columns5[12] = "Applicationno";
		columns5[13] = "Callstatus";
		columns5[14] = "Tatdate";
		columns5[15] = "Expectedclosuredatetime";
		columns5[16] = "Todays_date";
		columns5[17] = "Committat";
		columns5[18] = "Days";
		columns5[19] = "Ageing";
		columns5[20] = "Esc_Age";
		columns5[21] = "TAT_Status";
		columns5[22] = "Recvdby";
		columns5[23] = "Callsourceref";
		columns5[24] = "Prodcode";
		columns5[25] = "Nri";
		columns5[26] = "Recvdtime";
		columns5[27] = "Callalerts";
		columns5[28] = "Modeofdispatch";
		columns5[29] = "Express_Payout";
		columns5[30] = "Agentid";
		columns5[31] = "Advisorname";
		columns5[32] = "Affinity_Non_affinity";
		columns5[33] = "Remark";
		Row headerRow = sheet.createRow(0);
		Row headerRow2 = sheet1.createRow(0);
		Row headerRow3 = sheet2.createRow(0);
		Row headerRow4 = sheet3.createRow(0);
		Row headerRow5 = sheet4.createRow(0);
		Row headerRow6 = sheet5.createRow(0);

		for (int k1 = 0; k1 < 2; k1++) {
			Cell cell = headerRow.createCell(k1);
			cell.setCellValue(columns[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		for (int k1 = 0; k1 < 34; k1++) {
			Cell cell = headerRow2.createCell(k1);
			cell.setCellValue(columns1[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		for (int k1 = 0; k1 < 34; k1++) {
			Cell cell = headerRow3.createCell(k1);
			cell.setCellValue(columns2[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		for (int k1 = 0; k1 < 34; k1++) {
			Cell cell = headerRow4.createCell(k1);
			cell.setCellValue(columns3[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		for (int k1 = 0; k1 < 17; k1++) {
			Cell cell = headerRow5.createCell(k1);
			cell.setCellValue(columns4[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		for (int k1 = 0; k1 < 34; k1++) {
			Cell cell = headerRow6.createCell(k1);
			cell.setCellValue(columns5[k1]);
			cell.setCellStyle(headerCellStyle);
		}

		/*------------------------------------*/

		// String fileName1 = "//192.168.6.211/upload/Partner Claim/Intimation
		// &CNC/ClientReport" + today + ".xlsx";
		// String fileName1 = "C:/Shubham/output/ClientReport" + today + ".xlsx";
		String fileName1 = "//192.168.6.211/upload/Partner Claim/Intimation &CNC/ClientReport" + today + ".xlsx";
		File file1 = new File(fileName1);
		file1.delete();

		try (FileOutputStream outputStream = new FileOutputStream(
				"//192.168.6.211/upload/Partner Claim/Intimation &CNC/ClientReport" + today + ".xlsx")) {

			workbook.write(outputStream);
			String fileName = "//192.168.6.211/upload/Partner Claim/Intimation &CNC/ClientReport" + today + ".xlsx";
			File file = new File(fileName);
			String filename = file.toString();
			uploadExportSummary.exportCNCReport(filename);

			InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
			return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + file.getName())
					.contentLength(file.length()) //
					.body(resource);

		}

	}

}
