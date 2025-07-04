package com.prodata.Payoutprocess.Cncbased;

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

import com.prodata.Payoutprocess.Service.BaseFileT_180Service;
import com.prodata.Payoutprocess.Service.ChequeService;
import com.prodata.Payoutprocess.Service.impl.ChequeServiceImpl;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.ChequeDataEntryModel;
import com.prodata.Payoutprocess.model.ChequeReprocessingModel;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;
import com.prodata.Payoutprocess.repo.impl.ChequeRepoImpl;

@Controller
@RequestMapping("/Cheque")
public class ChequeController {

	@Autowired
	BaseFileT_180Service baseFileServices;

	@Autowired
	ChequeServiceImpl chequeDataEntryCnc;

	@Autowired
	ChqueUploadRepo chequeUploadRepo;

	@Autowired
	ChequeService chequeservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	ChequeRepo chequeRepo;

	@Autowired
	ChequeService checkReprocessingService;

	@Autowired
	ChequeRepoImpl chequeRepoImpl;

	@GetMapping("/chequePage")
	public String chequePage(Model m) {

		List<String> uploadList = chequeUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "ChequePage";

	}

	@GetMapping("/todolistcheque")
	public String todolistcheque(Model m) {

		return "TodoListCheque";
	}

//	@GetMapping("/searcheque")
//	public String searcheque(Model m) {
//
//		return "CheSerPol";
//	}
	
	@GetMapping("/searchSubmPol")
	public String searchSubmPol(Model m) {

		return "ChqSerach";
	}


	@GetMapping("/Export")
	public String Export(Model m) {

		return "Export";
	}

	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		chequeRepo.executquery();
		return "ChequePage";
	}

	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile = chequeUploadRepo.exportFetchFile();
		m.addAttribute("downloadfile", downloadfile);
		return "ChequePage";
	}

	@PostMapping("/back")
	public String back() {
		return "redirect:/Cheque/chequePage";
	}

	@PostMapping("/backMwpa")
	public String backMwpa() {
		return "redirect:/Cheque/chequeMWPAPull";
	}

	@PostMapping("/backReconsile")
	public String backReconsile() {

		return "redirect:/Cheque/ChequeReconcile";
	}

	@PostMapping("/backprn")
	public String backprn() {

		return "redirect:/Cheque/chequePrnPull";
	}

	@PostMapping("/backMultiTrans")
	public String backMultiTrans() {

		return "redirect:/Cheque/cheqMultiTransPull";
	}

	@PostMapping("/backDiscrp")
	public String backDiscrp() {

		return "redirect:/Cheque/ChequeDiscrp";
	}

	@PostMapping("/backDE")
	public String backDE() {

		return "redirect:/Cheque/ChequeCases";
	}

	@PostMapping("/backrepat")
	public String backrepat() {

		return "redirect:/Cheque/repatPull";
	}

	@PostMapping("/backAssignee")
	public String backAssignee() {

		return "redirect:/Cheque/ChequeAssigneeResolve";
	}

	@PostMapping("/backUnclaim")
	public String backUnclaim() {

		return "redirect:/Cheque/cheqUnclaimCasesPull";
	}

//	@PostMapping("/backSearch")
//	public String backSearch() {
//
//		return "redirect:/Cheque/chequePage";
//	}

	@GetMapping("/ChequeCases")
	public String Cheque(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeCount(s);
		List<Cheque> list = checkReprocessingService.chequeCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodoListCheque";

	}

	@GetMapping("/dataEntryReserve")
	public String dataEntryReserve(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeDEResrveCount(s);
		List<Cheque> list = checkReprocessingService.chequeDEReserveList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "ChequeTolistReserve";

	}

	@GetMapping("/ChequeDiscrp")
	public String ChequeDiscrp(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeDiscrpancyPullcount(s);
		List<Cheque> list = checkReprocessingService.chequeDiscrpancyCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);

		return "ChequeDiscrepancy";

	}

//	@GetMapping("/ChequeDiscrp")
//	public String ChequeDiscrp(Model m, HttpSession s, UserModel user) {
//		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
//		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
//		int count = checkReprocessingService.chequeDiscrpancyPullcount(s);
//		List<Cheque> list = checkReprocessingService.chequeDiscrpancyCases(s);
//
//		m.addAttribute("userlist", userlist);
//		m.addAttribute("loginuser", loginuser);
//		m.addAttribute("count", count);
//		m.addAttribute("list", list);
//
//		return "ChequeDiscrPullDePage";
//
//	}

	@GetMapping("/ChequeAssigneeResolve")
	public String ChequeAssigneeResolve(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeAssigneeResolvedcount(s);
		List<Cheque> list = checkReprocessingService.chequeAsigneeResolvedCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);

		return "ToDoListChequeAssignResovle";

	}

	@GetMapping("/ChequeReconcile")
	public String ChequeReconcile(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeReconcileCount(s);
		List<Cheque> list = checkReprocessingService.chequeReconcileCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);

		return "ChequeReconciled";
	}

	@GetMapping("/chequePrnPull")
	public String chequePrnPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequePrnPullcount(s);
		List<Cheque> list = checkReprocessingService.chequePrnPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequePrnPull";
	}

	@GetMapping("/cheqMultiTransPull")
	public String cheqMultiTransPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.MultipleTranPullcount(s);
		List<Cheque> list = checkReprocessingService.chequeMulipTransPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequeMultiTrans";
	}

	@GetMapping("/cheqUnclaimCasesPull")
	public String cheqUnclaimCasesPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.uncalimPullcount(s);
		List<Cheque> list = checkReprocessingService.chequeUnclaimCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequeUnclaim";
	}

	@GetMapping("/cheqTotReversalPull")
	public String cheqTotReversalPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeReversalTotCount(s);
		List<Cheque> list = checkReprocessingService.chequeReversalTotPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequeReversalToList";
	}

	@GetMapping("/chequeMWPAPull")
	public String chequeMWPAPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeMwpaPullcount(s);
		List<Cheque> list = checkReprocessingService.chequeMWPAPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequeMWPAPull";

	}

	@GetMapping("/repatPull")
	public String repatPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.RepatPullcount(s);
		List<Cheque> list = checkReprocessingService.chequeRepatPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);

		return "ChequeRepat";

	}

	@GetMapping("/chequeOneRsPull")
	public String chequeOneRsPull(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		int count = checkReprocessingService.chequeOneRsCount(s);
		List<Cheque> list = checkReprocessingService.chequeOneRsPullCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);
		return "ChequeOneRsPull";

	}

	@PostMapping("/searchCase")
	public String searchCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		List<Cheque> list = checkReprocessingService.searchCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "TodoListCheque";
	}

	@PostMapping("/searchCaseDataEntry")
	public String searchCaseDataEntry(@RequestParam("policyno") String policyno, HttpSession s, Model m,
			UserModel user) {

		List<UserModel> userlist = checkReprocessingService.userlist(user, s);
		List<UserModel> loginuser = checkReprocessingService.loginusername(user, s);
		List<Cheque> list = checkReprocessingService.searchCaseDataEntry(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
//		m.addAttribute("count", list.size());

		return "TodoListCheque";
	}

	@PostMapping("serachDE")
	public String serachDE(@RequestParam("policyNo") String policyNo, Model m) {
		return "TodoListCheque";
	}

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<ChequeDataEntryModel> policylist = checkReprocessingService.fetchChequePolicy(policyNo, s, callID);
		List<String> displaydata = chequeservice.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
//		return "DataEntry";

		return "ChequeDEPage";
	}

	@PostMapping("/SearchhData") // database through fetch data UI with policy and call id
	public String SearchhData(@RequestParam("policyNo") String policyNo, @RequestParam("callId") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<ChequeDataEntryModel> searchlist = checkReprocessingService.fetchSearchDEPoliy(policyNo, s, callID);

		m.addAttribute("searchlist", searchlist);

		s.setAttribute("currentdate", currentdate);

		return "ChqSerach";
	}

	@GetMapping("/discrpancyDE")
	public String discrpancyDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeDataEntryModel> discrplist = checkReprocessingService.fetchChequeDiscrpancyDEPolicy(policyNo, s,
				callID);
		List<String> displaydata = chequeservice.fetchdiscripancytag();

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("discrplist", discrplist);
		m.addAttribute("displaydata", displaydata);

		return "ChequeDiscrPullDePage";

	}

//	@GetMapping("/discrpancyDE")
//	public String discrpancyDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
//			Model m, HttpSession s) {
//		String currentdate = jdbctemplate.queryForObject(
//				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
//				String.class);
//		List<ChequeReprocessingModel> discrplist = checkReprocessingService.fetchChequeDiscrpancyDEPolicy(policyNo, s,
//				callID);
//
//		s.setAttribute("currentdate", currentdate);
//		m.addAttribute("discrplist", discrplist);
//		return "ChequeDiscrpDE";
//
//	}

	@GetMapping("/repatDE") // policy no and call id through fetch data in repat pull from database
	public String repatDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeDataEntryModel> repatlist = checkReprocessingService.fetchChequeRepatDEPolicy(policyNo, s, callID);
		List<String> displaydata = chequeservice.fetchdiscripancytag();

		List<String> displaydisc = chequeservice.fetchdiscripancytag();

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("repatlist", repatlist);
		m.addAttribute("displaydata", displaydata);
		m.addAttribute("displaydisc", displaydisc);

		return "ChequeRepatDE";

	}

	@GetMapping("/reconsileDE") // policy no and call id through fetch data in Reconsile pull from database
	public String reconsileDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> reconsilelist = checkReprocessingService.fetchChequeReconcileDEPolicy(policyNo, s,
				callID);
		List<String> displayReconsile = chequeservice.fetchReconsiletag();

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("reconsilelist", reconsilelist);
		m.addAttribute("displayReconsile", displayReconsile);

		return "ChequeReconciledDE";

	}

	@GetMapping("/oneRsDE")
	public String oneRsDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> oneRslist = checkReprocessingService.fetchChequeOneRsDEPolicy(policyNo, s,
				callID);
		List<String> displaydata = baseFileServices.discripancytag();

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("oneRslist", oneRslist);
		m.addAttribute("displaydata", displaydata);

		return "ChequeOneRsDE";

	}

	@GetMapping("/mwpaDE")
	public String mwpaDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {
		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> mwpalist = checkReprocessingService.fetchChequeMwpaDEPolicy(policyNo, s, callID);

		m.addAttribute("mwpalist", mwpalist);
		s.setAttribute("currentdate", currentdate);

		return "ChequeMWPADE";

	}

	@GetMapping("/prnDE")
	public String prnDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> prnlist = checkReprocessingService.fetchChequePRNDEPolicy(policyNo, s, callID);

		m.addAttribute("prnlist", prnlist);
		s.setAttribute("currentdate", currentdate);

		return "ChequePRNDE";
	}

	@GetMapping("/MultiTransDE")
	public String MultiTransDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> MultiTranlist = checkReprocessingService.fetchChequeMultiTransDEPolicy(policyNo,
				s, callID);

		m.addAttribute("MultiTranlist", MultiTranlist);
		s.setAttribute("currentdate", currentdate);

		return "ChequeMultiTransDE";
	}

	@GetMapping("/UnclaimCaseDE")
	public String UnclaimCaseDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> unclaimlist = checkReprocessingService.fetchChequeUnclaimDEPolicy(policyNo, s,
				callID);

		m.addAttribute("unclaimlist", unclaimlist);
		s.setAttribute("currentdate", currentdate);

		return "ChequeUnclaimDE";
	}

	@GetMapping("/TotReversalDE")
	public String TotReversalDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> TotReversallist = checkReprocessingService.fetchChequeMultiTransDEPolicy(policyNo,
				s, callID);

		m.addAttribute("TotReversallist", TotReversallist);
		s.setAttribute("currentdate", currentdate);

		return "ChequeTotReveralDE";
	}

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public ChequeDataEntryModel getIfscDetails(ChequeDataEntryModel cnc, @RequestParam("ifscCode") String ifscCode) {

		ChequeDataEntryModel ifscdetails;
		try {
			
			ifscdetails = checkReprocessingService.getifsccode(ifscCode);

			//System.out.println("Ifsc ====" + ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	@GetMapping("/AssigneeDE")
	public String AssigneeDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeDataEntryModel> policylist = checkReprocessingService.fetchChequeAssigneeResolvedDEPolicy(policyNo,
				s, callID);
		List<String> displaydata = chequeservice.fetchdiscripancytag();

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);

		return "ChequeAssigneeResloveDE";

	}

	@GetMapping("/allocate")
	public String allocate(Model m, HttpSession s, RedirectAttributes attributes) {

		List<UserModel> username = chequeRepoImpl.ChequefetchUserName();
		m.addAttribute("username", username);
		return "allocateCheque";
	}

	@PostMapping("/saveReconsile")
	public String saveReconsile(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequerepro, Model m, RedirectAttributes attributes) {

		String updateReconsilePage = chequeRepo.saveChequeReconsile(chequerepro);
		return "redirect:/Cheque/ChequeReconcile";

	}

	@PostMapping("/saveSearchPull")
	public String saveSearchPull(@RequestParam("policyNo") String policyNo,@RequestParam("callId") String callId,
			@ModelAttribute ChequeReprocessingModel chqSearch, Model m, RedirectAttributes attribute) {

		String updateMultiTransPage = chequeRepo.updateSearchPull(chqSearch);

		return "ChqSerach";

	}

	@PostMapping("/saveMwpaPull")
	public String saveMwpaPull(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequeMwpa, Model m, RedirectAttributes attribute) {
		String updateMwpaPage = chequeRepo.saveChequeMwpa(chequeMwpa);
		return "redirect:/Cheque/chequeMWPAPull";
	}

	@PostMapping("/savePrnPull")
	public String savePrnPull(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequePrn, Model m, RedirectAttributes attribute) {
		String updatePrnPage = chequeRepo.saveChequePrn(chequePrn);

		return "redirect:/Cheque/chequePrnPull";

	}

	@PostMapping("/saveMultiTransPull")
	public String saveMultiTransPull(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequePrn, Model m, RedirectAttributes attribute) {

		String updateMultiTransPage = chequeRepo.updateMultiTansaction(chequePrn);

		return "redirect:/Cheque/cheqMultiTransPull";

	}

	@PostMapping("/saveUnclaimCase")
	public String saveUnclaimCase(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequeUnclaim, Model m, RedirectAttributes attribute) {

		String updateUnclaimPage = chequeRepo.updateUnclaim(chequeUnclaim);

		return "redirect:/Cheque/cheqUnclaimCasesPull";
	}

	@PostMapping("/saveDiscrpPull")
	public String saveDiscrpPull(@RequestParam("policyNo") String policyNo,
			@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute ChequeReprocessingModel Discrp, Model m,
			RedirectAttributes attribute) {
		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {

			String updateOneRupee = chequeRepo.saveOneRupee(Discrp);

		} else {
			String updateDiscrpPage = chequeRepo.saveDiscrpencyPage(Discrp);
		}

		return "redirect:/Cheque/ChequeDiscrp";

	}

	@PostMapping("/savenext")
	public String savenext(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute ChequeReprocessingModel cheque,
			Model m, HttpSession s, RedirectAttributes attributes, @RequestParam("submit") String submit) {

		if (discrepancy.getReservedPool() != null && !discrepancy.getReservedPool().equals("")) {

			chequeRepo.updateReserveDe(cheque);

		} else if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {

			chequeRepo.updateOneRupee(cheque);

		} else {
			chequeRepo.saveDis(cheque);
		}

		List<Cheque> list = chequeDataEntryCnc.chequeCaseList(s);

		if (list.isEmpty() || list == null) {

			return "redirect:/Cheque/ChequeCases";
		}

		Cheque Cheque = list.get(0);

		List<ChequeDataEntryModel> policylist = checkReprocessingService.fetchChequePolicy(Cheque.getPolicyno(), s,
				Cheque.getCallid());

		List<String> displaydata = chequeservice.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);

		return "ChequeDEPage";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute ChequeReprocessingModel cheque,
			@RequestParam("policyNo") String policyNo, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

		if (discrepancy.getReservedPool() != null && !discrepancy.getReservedPool().equals("")) {

			String updateReserved = chequeRepo.updateReserveDe(cheque);

			return "redirect:/Cheque/ChequeCases";
		} else if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {
			String updateOneRupee = chequeRepo.updateOneRupee(cheque);

			return "redirect:/Cheque/ChequeCases?policyno=" + policyNo + "&callid=" + callID;
		} else {
//			String insertdiscr=chequeRepo.saveDis(discrepancy);
			String insertdiscr = chequeRepo.saveDis(cheque);

			return "redirect:/Cheque/ChequeCases";

		}

//		if (cheque.getReservedPool() != null && !cheque.getReservedPool().equals("")) {
//
//			String updateReserved = chequeRepo.updateReserveDe(cheque);
//
//			return "redirect:/Cheque/ChequeCases";
//		} else if (cheque.getDiscrepancyRemark()!=null) {
//			
//			String insertdiscr = chequeRepo.saveDis(cheque);
//
//			return "redirect:/Cheque/ChequeCases";
//		} else {
//			String updateOneRupee = chequeRepo.updateOneRupee(cheque);
//
//			return "redirect:/Cheque/ChequeCases?policyno=" + policyNo + "&callid=" + callID;
//		}
	}

	@PostMapping("/saveRepatPull")
	public String saveRepatPull(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute ChequeReprocessingModel cheque, @RequestParam("policyNo") String policyNo,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {
			String updateOneRupee = chequeRepo.updateRepatOneRuee(cheque);
			// return "redirect:/Cheque/repatPull?policyno=" + policyNo + "&callid=" +
			// callID;
			return "redirect:/Cheque/repatPull?policyno=" + policyNo + "&callid=" + callID;

		} else {
			String insertdiscr = chequeRepo.saveRepat(cheque);
			return "redirect:/Cheque/repatPull";

		}

	}

	@PostMapping("/saveAssigneeResolvePull")
	public String saveAssigneeResolvePull(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute ChequeReprocessingModel cheque, @RequestParam("policyNo") String policyNo,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		if (discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {

			String updateOneRupee = chequeRepo.updateAssigneeResolveOneRuee(cheque);
			// return "redirect:/Cheque/repatPull?policyno=" + policyNo + "&callid=" +
			// callID;
			return "redirect:/Cheque/ChequeAssigneeResolve?policyno=" + policyNo + "&callid=" + callID;

		} else {
			String insertdiscr = chequeRepo.saveAssigneeThroughDis(cheque);
			return "redirect:/Cheque/ChequeAssigneeResolve";

		}

	}

	@PostMapping("/saveRepatAddDetails")
	public String saveRepatAddDetails(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute ChequeReprocessingModel cheque, @RequestParam("policyNo") String policyNo,
			@RequestParam("Callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		if (discrepancy.getdENroDiscrepancyTag() == null || discrepancy.getDiscrepancyTag().equals("")) {

			String updateOneRupee = chequeRepo.updateRepatAddDtailOneRupee(cheque);
			return "redirect:/Cheque/repatDE?policyNo=" + policyNo + "&Callid=" + callID;

		} else {
			String insertdiscr = chequeRepo.saveRepatNRo(cheque);
			return "redirect:/Cheque/repatDE?policyNo=" + policyNo + "&Callid=" + callID;

		}

	}

}