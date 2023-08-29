package com.prodata.Payoutprocess.Cncbased;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prodata.Payoutprocess.Service.ChequeService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.ChequeRepo;
import com.prodata.Payoutprocess.repo.ChqueUploadRepo;

@Controller
@RequestMapping("/Cheque")
public class Cheque_Controller {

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

	@GetMapping("/chequePage")
	public String chequePage(Model m) {

		List<String> uploadList = chequeUploadRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "ChequePage";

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

		List<Cheque> policylist = checkReprocessingService.fetchSruPolicy(policyNo, s, callID);
		List<String> displaydata = chequeservice.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "ChequeDEPage";
	}

}
