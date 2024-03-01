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
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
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

//	@GetMapping("/DelayexeQuery")
//	public String DelayexeQuery() {
//
//		surrenderRepo.DelayexeQuery();
//
//		return "Surrender";
//
//	}

	@PostMapping("/backDE")
	public String backDE() {

		return "redirect:/surrender/SurrenderCases";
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

	@GetMapping("/getFile")
	public String getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y' where  flag='N'");
		List<String> downloadlist = surrenderRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "Surrender";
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
//		return "redirect:/surrender/SurrenderDiscCases";
		return "SurrenderDiscrplist";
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

//	@GetMapping("/getAssigResolvFile")
//	public String getAssigResolvFile(Model m, RedirectAttributes redirect) {
//		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_SurrenderExportFile] set flag='Y'");
//		List<String> downloadlist = surrenderRepo.exportAssignment();
//		m.addAttribute("downloadlist", downloadlist);
//		return "redirect:/surrender/SurrenderAssignmentResolved";
//	}

	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		surrenderRepo.exeQuery();
		return "Surrender";
	}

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

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

//		System.out.println("policy " + policyNo);
//		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDataEntry";
	}

	@GetMapping("/fetchDiscData") // database through fetch data UI with policy and call id
	public String fetchDiscData(@RequestParam("policyno") String policyno, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

//		System.out.println("policy " + policyno);
//		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderDiscPolicy(policyno, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();

		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderDiscrepancyPool";
	}

	@GetMapping("/fetchResolvedData") // database through fetch data UI with policy and call id
	public String fetchResolvedData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

//		System.out.println("policy " + policyNo);
//		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderResolvedPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "AssignmentResolvedSurrender";

	}

	@GetMapping("/fetchReservedPoolData") // database through fetch data UI with policy and call id
	public String fetchReservedPoolData(@RequestParam("policyno") String policyNo,
			@RequestParam("callid") String callID, Model m, HttpSession s) {

//		System.out.println("policy " + policyNo);
//		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderResservedPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "ReservedPoolSurrender";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null && !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReserved(surrender);
			return "redirect:/surrender/SurrenderCases";
		}

//		else if (discrepancy.getDiscrepancyTag() == null && discrepancy.getDiscrepancyTag().isEmpty()) {

		else if (discrepancy.getDiscrepancyTag().isEmpty() || discrepancy.getDiscrepancyTag() == null) {

			String updateOneRupee = surrenderRepo.updateOneRupee(surrender);
			return "redirect:/surrender/SurrenderCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDis(discrepancy);

			return "redirect:/surrender/SurrenderCases";

		}

	}

	@PostMapping("/saveandnext")
	public String saveandnext(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			surrenderRepo.updateReserved(surrender);
		}

		else if (discrepancy.getDiscrepancyTag().isEmpty() || discrepancy.getDiscrepancyTag() == null) {

			surrenderRepo.updateOneRupee(surrender);
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			surrenderRepo.saveDis(discrepancy);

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

	@PostMapping("/saveDisc")
	public String saveDisc(@ModelAttribute SurrenderDiscModel discrepancy, @ModelAttribute SurrenderModel surrender,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReservedDisc(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeDisc(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveDisDisc(discrepancy);

			return "redirect:/surrender/SurrenderDiscCases";

		}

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

			String updateHold = surrenderRepo.updateHoldStatus(surrender);
			return "redirect:/surrender/SurrenderAssignmentResolved";
		}

		else if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeResolve(surrender);
			return "redirect:/surrender/SurrenderAssignmentResolved";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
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
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag_NRO='DiscrepancyY' , Current_Status_NRO='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.savediscSplit(discrepancy);
			return "redirect:/surrender/fetchData?policyno=\" + policyno + \"&callid=\" + callid";
		}

	}

	@PostMapping("/saveReservedPool")
	public String saveReservedPool(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReservedpool(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeeReservedpool(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.saveReservedDiscpool(discrepancy);

			return "redirect:/surrender/SurrenderDiscCases";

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

		return "RsOneAuthSuList";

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

	@GetMapping("/fetchMWPAData") // database through fetch data UI with policy and call id
	public String fetchMWPAData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchSurrenderMWPAPolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "SurrenderMwpaDataentry";
	}

	@PostMapping("/searchMWPACase")
	public String searchMWPACase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = surrenderService.userlist(user, s);
		List<UserModel> loginuser = surrenderService.loginusername(user, s);
		List<SurrenderModel> policylist = surrenderService.fetchSurrenderMWPAPolicySearch(policyno, s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("policylist", policylist);
		m.addAttribute("count", policylist.size());

		return "ToDoListSurrender";
	}

	@PostMapping("/saveMWPA")
	public String saveMWPA(@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@ModelAttribute SurrenderDiscModel discrepancy, @RequestParam("callid") String callID,
			@RequestParam("holdflag") String holdFlag, Model m, HttpSession s, RedirectAttributes attributes) {

		String holdflag = surrender.getHoldflag();
		System.out.println("Hold Flag" + holdflag);

//		if (surrender.getHoldflag().equals("Y")) {
		if (surrender != null && "Y".equals(surrender.getHoldflag())) {

			String updateHold = surrenderRepo.updateHoldStatusmwpa(surrender);
			return "redirect:/surrender/SurrenderMWPACases";
		}

		else if (surrender.getHoldflag() == null) {

			String updateOneRupee = surrenderRepo.updatemwpaResolve(surrender);
			return "redirect:/surrender/SurrenderMWPACases";
		}

		return "redirect:/surrender/SurrenderMWPACases";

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

		return "ToDoListSurrenderAssignmentResol";

	}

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

	@GetMapping("/fetchTOTRevese") // database through fetch data UI with policy and call id
	public String fetchTOTRevese(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID,
			Model m, HttpSession s) {

//		System.out.println("policy " + policyNo);
//		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<SurrenderModel> policylist = surrenderService.fetchTOTReversePolicy(policyNo, s, callID);
		List<String> displaydata = surrenderService.fetchdiscripancytag();
		List<String> displaydatadisc = surrenderService.fetchdiscripancytag();

//		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);

		return "ReservedPoolSurrender";
	}

	@PostMapping("/saveTOTreversePool")
	public String saveTOTreversePool(@ModelAttribute SurrenderDiscModel discrepancy,
			@ModelAttribute SurrenderModel surrender, @RequestParam("policyno") String policyno,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

//		if (discrepancy.getDiscrepancyTag() == null ) {

//		if (surrender.getReservedPool() != null || surrender.getReservedPool() !='') {

		if (surrender.getReservedPool() != null || !surrender.getReservedPool().equals("")) {

			String updateReserved = surrenderRepo.updateReservedpool(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().isEmpty()) {

			String updateOneRupee = surrenderRepo.updateOneRupeetotReversepool(surrender);
			return "redirect:/surrender/SurrenderDiscCases";
		}

		else {
			jdbctemplate.update(
					"update [payout].[dbo].[tbl_surrender] set Mapp_Flag='DiscrepancyY' , Current_Status='Discrepancy Pool' where [policyno] = ? ",
					discrepancy.getPolicyno());
			String insertdiscr = surrenderRepo.savetotReverseDiscpool(discrepancy);

			return "redirect:/surrender/SurrenderDiscCases";

		}

	}

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public SurrenderModel getIfscDetails(SurrenderModel Surrender, @RequestParam("ifscCode") String ifscCode) {

		SurrenderModel ifscdetails;
		try {
			ifscdetails = surrenderService.getIFSC(ifscCode);

			System.out.println("Ifsc ====" + ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

}
