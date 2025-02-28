package com.prodata.Payoutprocess.Assignmentbased;

import java.util.ArrayList;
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

import com.prodata.Payoutprocess.Service.impl.LoanDataEntryServiceImpl;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.Loan;
import com.prodata.Payoutprocess.model.LoanDataEntryModel;
import com.prodata.Payoutprocess.model.LoanReportModel;
import com.prodata.Payoutprocess.model.LoanReprocessingModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.LoanRepo;
import com.prodata.Payoutprocess.repo.impl.LoanUploadRepoImpl;

@Controller
@RequestMapping("/LoanDE")
public class LoanDataEntryController {

	@Autowired
	LoanDataEntryServiceImpl loanDataEntryCnc;

	@Autowired
	LoanUploadRepoImpl loanuplod;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	LoanRepo loanrepo;

	@PostMapping("/backDE")
	public String backDE() {

		return "redirect:/LoanDE/LoanCases";
	}

	@GetMapping("/loanPage")
	public String chequePage(Model m) {

		List<String> uploadList = loanuplod.LoanfetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "LoanPage";

	}

	@GetMapping("/exportfile")
	public String exportfile(Model m) {
		List<String> downloadfile = loanuplod.LoanfetchDownloadFileName();
		m.addAttribute("downloadfile", downloadfile);
		return "LoanPage";
	}

	@GetMapping("/excuteQuery")
	public String excuteQuery() {
//		//System.out.println("inn executequery+++");

		loanrepo.executquery();
		return "LoanPage";
	}

	@GetMapping("/LoanCases")
	public String Cheque(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = loanDataEntryCnc.userlist(user, s);
		List<UserModel> loginuser = loanDataEntryCnc.loginusername(user, s);
		int count = loanDataEntryCnc.LoanCount(s);
		List<Loan> list = loanDataEntryCnc.loanCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodoListLoan";

	}

	@PostMapping("/searchCase")
	public String searchCase(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		List<UserModel> userlist = loanDataEntryCnc.userlist(user, s);
		List<UserModel> loginuser = loanDataEntryCnc.loginusername(user, s);
		List<Loan> list = loanDataEntryCnc.searchCase(s, policyno);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("list", list);
		m.addAttribute("count", list.size());

		return "TodoListLoan";
	}

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID, Model m,
			HttpSession s) {

//		//System.out.println("policy " + policyNo);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<LoanDataEntryModel> policylist = loanDataEntryCnc.fetchLoanPolicy(policyNo, s, callID);
		List<String> displaydata = loanDataEntryCnc.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
//		return "DataEntry";

		return "LoanDEPage";
	}

	@GetMapping("/LoanDiscrp")
	public String ChequeDiscrp(Model m, HttpSession s, UserModel user) {
		List<UserModel> userlist = loanDataEntryCnc.userlist(user, s);
		List<UserModel> loginuser = loanDataEntryCnc.loginusername(user, s);
		int count = loanDataEntryCnc.LoanDiscrpancyPullcount(s);
		List<Loan> list = loanDataEntryCnc.LoanDiscrpancyCases(s);

		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);
		m.addAttribute("count", count);
		m.addAttribute("list", list);

		return "LoanDiscrepancyPage";

	}

	@GetMapping("/discrpancyDE")
	public String discrpancyDE(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callID,
			Model m, HttpSession s) {
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);
		List<LoanReprocessingModel> discrplist = loanDataEntryCnc.fetchLoanDiscrpancyDEPolicy(policyNo, s, callID);

		s.setAttribute("currentdate", currentdate);
		m.addAttribute("discrplist", discrplist);
		return "LoanDisDE";

	}

	@PostMapping("/saveDiscrpPull")
	public String saveDiscrpPull(@RequestParam("policyno") String policyno,
			@ModelAttribute LoanReprocessingModel Discrp, Model m, RedirectAttributes attribute) {
		String updateDiscrpPage = loanDataEntryCnc.saveDiscrpencyPage(Discrp);

		return "redirect:/LoanDE/LoanDiscrp";

	}

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public LoanDataEntryModel getIfscDetails(LoanDataEntryModel cnc, @RequestParam("ifscCode") String ifscCode) {

		LoanDataEntryModel ifscdetails;
		try {
			ifscdetails = loanDataEntryCnc.getifsccode(ifscCode);

//			//System.out.println("Ifsc ====" + ifscCode);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	@PostMapping("/save")
	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute LoanReprocessingModel loan,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s,
			RedirectAttributes attributes) {

		if (loan.getDiscrepancyRemark() != null) {
			String insertdiscr = loanrepo.saveDis(loan);
			return "redirect:/LoanDE/LoanCases";

		} else {
			String updateOneRupee = loanrepo.updateOneRupee(loan);
			return "redirect:/LoanDE/LoanCases";
		}
	}

	@PostMapping("/savenext")
	public String savenextSuper(@ModelAttribute DiscrepancyModel discrepancy,
			@ModelAttribute LoanReprocessingModel loan, Model m, HttpSession s, RedirectAttributes attributes,
			@RequestParam("submit") String submit) {

		if (loan.getDiscrepancyRemark() != null) {
			loanrepo.saveDis(loan);

		} else {
			loanrepo.updateOneRupee(loan);
		}
		List<Loan> list = loanDataEntryCnc.loanCaseList(s);

		if (list.isEmpty() || list == null) {

			return "redirect:/LoanDE/LoanCases";
		}
		Loan loan1 = list.get(0);
		List<LoanDataEntryModel> policylist = loanDataEntryCnc.fetchLoanPolicy(loan1.getPolicyno(), s,
				loan1.getCallid());

		List<String> displaydata = loanDataEntryCnc.fetchdiscripancytag();

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		return "LoanDEPage";

	}

	@GetMapping("/allocateDataEntry")
	public String allocateDataEntry(Model m, HttpSession s, RedirectAttributes attributes) {

		List<UserModel> username = loanuplod.LoanfetchUserName();
		m.addAttribute("username", username);

		return "allocateLoan";

	}

	@GetMapping("/loanStatus")
	public String showReport(Model m, HttpSession s) {
		UserModel u = (UserModel) s.getAttribute("user");
		List<UserModel> ulist = loanuplod.getUserData();

		m.addAttribute("processname", "Status of Sampling");
		m.addAttribute("ulist", ulist);
		return "LoanReport";
	}

	@PostMapping("/loanStatus")
	public String loanStatus(Model m, @RequestParam("sdate") String sdate, @RequestParam String edate,
			@RequestParam String employee, HttpSession s) {
		UserModel u = (UserModel) s.getAttribute("user");
		List<UserModel> ulist = loanuplod.getUserData();
		List<LoanReportModel> reportlist = new ArrayList<LoanReportModel>();
		List<LoanReportModel> reportlist1 = new ArrayList<LoanReportModel>();
		LoanReportModel p = new LoanReportModel();
		if (employee.equals("all")) {

//			//System.out.println("ulist size value............... " + ulist.size());
			for (int i = 0; i < ulist.size(); i++) {
				UserModel u1 = ulist.get(i);
				// String uname = u1.getUsername();
				String uname = u1.getEmpid();
//				//System.out.println("employee value............... " + uname);
				reportlist = loanuplod.getReport(sdate, edate, uname);
				for (int j = 0; j < reportlist.size(); j++) {
					p = reportlist.get(j);
					if (p.getUsername() != null) {
						reportlist1.add(p);
//						//System.out.println("reportlist1.add(p)............" + reportlist1);
					}
				}

			}
//			//System.out.println("reportlist:all............ " + reportlist);
			m.addAttribute("report", reportlist1);
			m.addAttribute("ulist", ulist);

//			//System.out.println("all list" + reportlist1);
		} else {
			reportlist = loanuplod.getReport(sdate, edate, employee);
			try {
				p = reportlist.get(0);
			} catch (Exception e) {
				m.addAttribute("error", "No Task Allocated for " + employee);
				m.addAttribute("ulist", ulist);

			}

			if (p.getUsername() == null) {
				m.addAttribute("error", "No Task Allocated for " + employee);
				m.addAttribute("ulist", ulist);

			} else {
				m.addAttribute("report", reportlist);
				m.addAttribute("ulist", ulist);

			}

		}

		return "LoanReport";

	}
}
