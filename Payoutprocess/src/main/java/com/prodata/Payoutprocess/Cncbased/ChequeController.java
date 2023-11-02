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

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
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

	@GetMapping("/repatDE") // policy no and call id through fetch data in repat pull from database
	public String repatDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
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

		System.out.println("policy " + policyNo);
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

		System.out.println("policy " + policyNo);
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
		System.out.println("policy " + policyNo);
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

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public ChequeDataEntryModel getIfscDetails(ChequeDataEntryModel cnc, @RequestParam("ifscCode") String ifscCode) {

		ChequeDataEntryModel ifscdetails;
		try {
			ifscdetails = checkReprocessingService.getifsccode(ifscCode);

			System.out.println("Ifsc ====" + ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	@GetMapping("/discrpancyDE")
	public String discrpancyDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<ChequeReprocessingModel> discrplist = checkReprocessingService.fetchChequeDiscrpancyDEPolicy(policyNo, s,
				callID);

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("discrplist", discrplist);
		return "ChequeDiscrpDE";

	}

	@PostMapping("/saveReconsile")
	public String saveReconsile(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel chequerepro, Model m, RedirectAttributes attributes) {

		String updateReconsilePage = chequeRepo.saveChequeReconsile(chequerepro);
		return "redirect:/Cheque/ChequeReconcile";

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

	@PostMapping("/saveDiscrpPull")
	public String saveDiscrpPull(@RequestParam("policyNo") String policyNo,
			@ModelAttribute ChequeReprocessingModel Discrp, Model m, RedirectAttributes attribute) {
		String updateDiscrpPage = chequeRepo.saveDiscrpencyPage(Discrp);

		return "redirect:/Cheque/ChequeDiscrp";

	}

	@PostMapping("/save")
	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute ChequeReprocessingModel cheque,
			@RequestParam("policyNo") String policyNo, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

		if (discrepancy.getDiscrepancyTag() == null) {
			String updateOneRupee = chequeRepo.updateOneRupee(cheque);
			return "redirect:/Cheque/ChequeCases?policyno=" + policyNo + "&callid=" + callID;
		} else {
//			String insertdiscr=chequeRepo.saveDis(discrepancy);
			String insertdiscr = chequeRepo.saveDis(cheque);
			return "redirect:/Cheque/ChequeCases";

		}

	}

	@PostMapping("/saveRepatPull")
	public String saveRepatPull(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute ChequeReprocessingModel cheque, @RequestParam("policyNo") String policyNo,
			@RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		if (discrepancy.getDiscrepancyTag() == null) {
			String updateOneRupee = chequeRepo.updateRepatOneRuee(cheque);
			// return "redirect:/Cheque/repatPull?policyno=" + policyNo + "&callid=" +
			// callID;
			return "redirect:/Cheque/repatPull?policyno=" + policyNo + "&callid=" + callID;

		} else {
			String insertdiscr = chequeRepo.saveRepat(cheque);
			return "redirect:/Cheque/repatPull";

		}

}

	@PostMapping("/saveRepatAddDetails")
	public String saveRepatAddDetails(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute ChequeReprocessingModel cheque, @RequestParam("policyNo") String policyNo,
			@RequestParam("Callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {

		if (discrepancy.getdENroDiscrepancyTag() == null) {

			String updateOneRupee = chequeRepo.updateRepatAddDtailOneRupee(cheque);
			return "redirect:/Cheque/repatDE?policyNo=" + policyNo + "&Callid=" + callID;

		}else {
			String  insertdiscr=chequeRepo.saveRepatNRo(cheque);
			return "redirect:/Cheque/repatDE?policyNo=" + policyNo + "&Callid=" + callID;

			
		}


	}
}