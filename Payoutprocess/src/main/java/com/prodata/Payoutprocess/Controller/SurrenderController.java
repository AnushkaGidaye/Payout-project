package com.prodata.Payoutprocess.Controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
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

	//////////////////////////////// Surrender Home Page

	@GetMapping("/surrenderhomepage")
	public String surrender(Model m) {
		return "Surrender";
	}

	@GetMapping("/reUpload")
	public String reUpload(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[Surrender_FileName] set flag='Y' where flag='N'");
		List<String> uploadList1 = surrenderRepo.fetchFileName();
		m.addAttribute("uploadList1", uploadList1);

		return "Surrender";

	}

	@GetMapping("/reUpload2")
	public String reUpload2(Model m) {

		jdbctemplate.batchUpdate("update [payout].[dbo].[Surrender_FileName] set flag='Y' where  flag='N'");
		List<String> uploadList2 = surrenderRepo.fetchFileNameRE();
		m.addAttribute("uploadList2", uploadList2);

		return "Surrender";

	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		surrenderRepo.exeQuery();

		return "Surrender";

	}

	@GetMapping("/getFile")
	public String getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where  flag='N'");
		List<String> downloadlist = surrenderRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "Surrender";
	}

	@PostMapping("/backDE")
	public String backDE() {

		return "redirect:/surrender/SurrenderCases";
	}

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public SurrenderModel getIfscDetails(SurrenderModel Surrender, @RequestParam("ifscCode") String ifscCode) {

		SurrenderModel ifscdetails;
		try {
			ifscdetails = surrenderService.getIFSC(ifscCode);

			// System.out.println("Ifsc ====" + ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

//	@GetMapping("/DelayexeQuery")
//	public String DelayexeQuery() {
//
//		surrenderRepo.DelayexeQuery();
//
//		return "Surrender";
//
//	}

//////////////////////////////////////DATA ENTRY PAGE//////////////

	@GetMapping("/SurrenderCases") // count
	public String SurrenderCases(Model m, HttpSession s, UserModel user) {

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

	@PostMapping("/searchDCCase")
	public String searchDCCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchDCCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "ToDoListSurrender";

	}

	@GetMapping("/getDCFile")
	public String getDCFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportDC(s);
		int count = surrenderService.surrenderCount(s);
		List<SurrenderModel> list = surrenderService.surrenderCaseList(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "ToDoListSurrender";
	}

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDataEntry";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null && !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReserved(surrender, s);
			return "redirect:/surrender/SurrenderCases";
		}

//		else if (discrepancy.getDiscrepancyTag() == null && discrepancy.getDiscrepancyTag().isEmpty()) {

		else if (discrepancy.getDiscrepancyTag().isEmpty() || discrepancy.getDiscrepancyTag() == null) {

			String updateOneRupee = surrenderRepo.updateOneRupee(surrender, s);
			return "redirect:/surrender/SurrenderCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDis(discrepancy, s);

			return "redirect:/surrender/SurrenderCases";

		}

	}

	@PostMapping("/saveandnext")
	public String saveandnext(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			surrenderRepo.updateReserved(surrender, s);
		}

		else if (discrepancy.getDiscrepancyTag().isEmpty() || discrepancy.getDiscrepancyTag() == null) {

			surrenderRepo.updateOneRupee(surrender, s);
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			surrenderRepo.saveDis(discrepancy, s);

		}

		List<SurrenderModel> list = surrenderService.surrenderCaseList(s);

		if (list.isEmpty() || list == null) {

			return "redirect:/surrender/SurrenderCases";
		}
		SurrenderModel ss = list.get(0);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderPolicy(ss.getPolicyno(), s, ss.getCallid());

		List<String> displaydata = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);

		return "SurrenderDataEntry";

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
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag_NRO='DiscrepancyY' , Current_Status_NRO='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.savediscSplit(discrepancy);
			return "redirect:/surrender/fetchData?policyno=\" + policyno + \"&callid=\" + callid";
		}

	}

//	

	////////////////////////////////// MWPA Pool//////////////////

	@GetMapping("/SurrenderMWPACases") // MWPA count
	public String SurrenderMWPACases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderMWAPCount(s);
		List<SurrenderModel> list = surrenderService.surrenderMWPACaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "SurrenderMWPAlist";

	}

	@PostMapping("/searchMWPACase")
	public String searchMWPACase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchMWPACase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "SurrenderMWPAlist";

	}

	@GetMapping("/getMWPAFile")
	public String getMWPAFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportMWPA(s);
		int count = surrenderService.surrenderMWAPCount(s);
		List<SurrenderModel> list = surrenderService.surrenderMWPACaseList(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "SurrenderMWPAlist";
	}

	@GetMapping("/fetchMWPAData") // database through fetch data UI with policy and call id
	public String fetchMWPAData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderMWPAPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderMwpaDataentry";
	}

	@PostMapping("/saveMWPA")
	public String saveMWPA(@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@ModelAttribute SurrenderDiscModel discrepancy, @RequestParam("callid") String callID,
			@RequestParam("holdflag") String holdFlag, Model m, HttpSession s, RedirectAttributes attributes) {

		String holdflag = surrender.getHoldflag();
		// System.out.println("Hold Flag" + holdflag);

//		if (surrender.getHoldflag().equals("Y")) {
		if (surrender != null && "Y".equals(surrender.getHoldflag())) {

			String updateHold = surrenderRepo.updateHoldStatusmwpa(surrender, s);
			return "redirect:/surrender/SurrenderMWPACases";
		}

		else if (surrender.getHoldflag() == null && surrender.getOnersstatus() == null) {

			String updateOneRupeepe = surrenderRepo.updatemwpaRe1Pending(surrender, s);
			return "redirect:/surrender/SurrenderMWPACases";
		}

		else if (surrender.getHoldflag() == null) {

			String updateOneRupee = surrenderRepo.updatemwpaResolve(surrender, s);
			return "redirect:/surrender/SurrenderMWPACases";
		}
		return "redirect:/surrender/SurrenderMWPACases";

	}
	//////////////////////////////////////////// OneRS POOL///////////////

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

		return "RsOneAuthSuList";

	}

	@PostMapping("/searchOnersCase")
	public String searchOnersCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchoneCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "RsOneAuthSuList";

	}

	@GetMapping("/getOnersFile")
	public String getOnersFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportOneRs(s);
		int count = surrenderService.surrenderOneRupeeCount(s);
		List<SurrenderModel> list = surrenderService.surrenderOneRupeeList(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "RsOneAuthSuList";
	}

	////////////////////////////////////////////// Discrepancy
	////////////////////////////////////////////// Pool///////////////////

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

	@PostMapping("/searchDiscCase")
	public String searchDiscCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchDiscCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "SurrenderDiscrplist";
	}

	@PostMapping("/searchDiscRemark")
	public String searchDiscRemark(@RequestParam("surrenderdropdown") String surrenderdropdown, HttpSession s, Model m,
			UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchDiscRemark(s, surrenderdropdown);

		System.out.println(surrenderdropdown);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "SurrenderDiscrplist";
	}

	@GetMapping("/getDisFile")
	public String getDiscrepancy(Model m, RedirectAttributes redirect, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N' ");
		List<String> downloadlist = surrenderRepo.exportDiscrepancy();
		List<SurrenderModel> list = surrenderService.surrenderDiscrpancyCaseList(s);
		int count = surrenderService.surrenderDiscrpancyCount(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "SurrenderDiscrplist";
	}

	@GetMapping("/fetchDiscData") // database through fetch data UI with policy and call id
	public String fetchDiscData(@RequestParam("policyno") String policyno, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderDiscPolicy(policyno, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();

		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDiscrepancyPool";
	}

	@PostMapping("/saveDisc")
	public String saveDisc(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReservedDisc(surrender, s);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeDisc(surrender, s);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDisDisc(discrepancy, s);

			return "redirect:/surrender/SurrenderDiscCases";

		}

	}

	//////////////////////// Assignment Resolved Pool////////////////////////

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

	@PostMapping("/searchAssignementCase")
	public String searchAssignementCase(@RequestParam("policyno") String policyno, HttpSession s, Model m,
			UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchAssignCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "ToDoListSurrenderAssignmentResol";

	}

	@GetMapping("/getAssigResolvFile")
	public String getAssigResolvFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportAssignment(s);
		List<SurrenderModel> list = surrenderService.surrenderAssigmentResolveCaseList(s);
		int count = surrenderService.surrenderAssigmentResolveCount(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "ToDoListSurrenderAssignmentResol";
	}

	@GetMapping("/fetchResolvedData") // database through fetch data UI with policy and call id
	public String fetchResolvedData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderResolvedPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "AssignmentResolvedSurrender";

	}

	@PostMapping("/saveAssignmentResolv")
	public String saveAssignmentResolv(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		String holdflag = surrender.getHoldflag();

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getHoldflag() == "Y" && discrepancy.getDiscrepancyTag().isEmpty()
				|| discrepancy.getDiscrepancyTag() == null) {

			String updateHold = surrenderRepo.updateHoldStatus(surrender, s);
			return "redirect:/surrender/SurrenderAssignmentResolved";
		}

		else if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeResolve(surrender, s);
			return "redirect:/surrender/SurrenderAssignmentResolved";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDisResolved(discrepancy, s);

			return "redirect:/surrender/SurrenderAssignmentResolved";

		}

	}

////////////////////////Assignment Resolved Pool////////////////////////

	///////////////////////////////////// Hold Pool///////////////

	@GetMapping("/SurrenderHoldPool") // Discrpancy count
	public String SurrenderHoldPool(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.SurrenderHoldCount(s);
		List<SurrenderModel> list = surrenderService.SurrenderHoldList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "Surrender_HoldPool";

	}

	@GetMapping("/ManualRemark") // Discrpancy count
	public String ManualRemark(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ManualRemarkChange";

	}

	@GetMapping("/getAutomationRemark")
	@ResponseBody
	public String getAutomationRemark(@RequestParam String policyNo, String callId) {

		String remark = surrenderService.getAutomationRemark(policyNo, callId);

		return remark;
	}

	@PostMapping("/submitManualRemark")
	public String submitManualRemark(@RequestParam String policyNo, String callId, String remarkManual, HttpSession s,
			Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.submitManualRemark(s, policyNo, callId, remarkManual);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);

		return "ManualRemarkChange";

	}

	@PostMapping("/searchHoldCase")
	public String searchHoldCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchHoldCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "Surrender_HoldPool";

	}

	@GetMapping("/HoldFile")
	public String HoldFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportHold(s);
		List<SurrenderModel> list = surrenderService.SurrenderHoldList(s);
		int count = surrenderService.SurrenderHoldCount(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "Surrender_HoldPool";
	}

	@PostMapping("/searchHold")
	public String searchHold(@RequestParam("surrenderdropdown") String surrenderdropdown, HttpSession s, Model m,
			UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchHoldRemark(s, surrenderdropdown);

		System.out.println(surrenderdropdown);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "Surrender_HoldPool";
	}

	///////////////////////////////////// Reverse Pool Cases/////////////////

	@GetMapping("/SurrenderTOTReverseCases") // Discrpancy count
	public String SurrenderTOTReverseCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderTOTReversalCount(s);
		List<SurrenderModel> list = surrenderService.surrenderReverseTOTCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ReversalPoolSuToDoLIST";

	}

	@PostMapping("/searchReversalTOTCase")
	public String searchReversalTOTCase(@RequestParam("policyno") String policyno, HttpSession s, Model m,
			UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> list = surrenderService.searchReprocessCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "ReversalPoolSuToDoLIST";

	}

	@GetMapping("/getReverseFile")
	public String getReverseFile(Model m, HttpSession s) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where flag='N'");
		List<String> downloadlist = surrenderRepo.exportReverseCases(s);
		int count = surrenderService.surrenderTOTReversalCount(s);
		List<SurrenderModel> list = surrenderService.surrenderReverseTOTCaseList(s);

		m.addAttribute("count", count);
		m.addAttribute("list", list);
		m.addAttribute("downloadlist", downloadlist);
		return "ReversalPoolSuToDoLIST";
	}

	@GetMapping("/fetchTOTRevese") // database through fetch data UI with policy and call id
	public String fetchTOTRevese(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchTOTReversePolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "ReversalPoolSurrender";
	}

	@PostMapping("/saveTOTreversePool")
	public String saveTOTreversePool(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

//		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {
//
//			String updateReserved = surrenderRepo.updateReservedpool(surrender, s);
//			return "redirect:/surrender/SurrenderTOTReverseCases";
//		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeetotReversepool(surrender, s);
			return "redirect:/surrender/SurrenderTOTReverseCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.savetotReverseDiscpool(discrepancy, s);

			return "redirect:/surrender/SurrenderTOTReverseCases";

		}

	}

	/////////////////////////////////////////// Reserved Pool///////////////

	@GetMapping("/SurrenderReservedPool") // Discrpancy count
	public String SurrenderReservedPool(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		int count = surrenderService.surrenderReservedPoolCount(s);
		List<SurrenderModel> list = surrenderService.surrenderReservedPoolCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "todolistReservePoolSurrender";

	}

	@GetMapping("/fetchReservedPoolData") // database through fetch data UI with policy and call id
	public String fetchReservedPoolData(@RequestParam("policyno") String policyNo,
			@RequestParam("callid") String callID, Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderResservedPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "ReservedPoolSurrender";
	}

	@PostMapping("/saveReservedPool")
	public String saveReservedPool(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReservedpool(surrender, s);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeReservedpool(surrender, s);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveReservedDiscpool(discrepancy, s);

			return "redirect:/surrender/SurrenderDiscCases";

		}

	}

	/////////////////////////////////////////// ///////////////Others/////////

	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		surrenderRepo.exeQuery();
		return "Surrender";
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

}
