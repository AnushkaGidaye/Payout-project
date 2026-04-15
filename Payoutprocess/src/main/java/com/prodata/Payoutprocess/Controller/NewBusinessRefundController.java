package com.prodata.Payoutprocess.Controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.prodata.Payoutprocess.Service.NbrService;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.NbrModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.NbrRepo;

@Controller
@RequestMapping("/Nbr")

public class NewBusinessRefundController {

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	NbrService NbrService;
	
	@Autowired
	NbrRepo NbrRepo;

	@GetMapping("/Nbrpage")
	public String Nbr(Model m) {
		return "NewBusinessRefund";
	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		NbrRepo.exeQuery();

		return "NewBusinessRefund";
	}

//	@GetMapping("/exeQuery2")
//	public String exeQuery2() {
//
//		NbrRepo.exeQuery2();
//
//		return "NewBusinessRefund";          //added
//
//	}
	
	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		

		jdbctemplate.batchUpdate("update [payout].[dbo].[Nbr_FileName] set flag='Y'");
		List<String> uploadList = NbrRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);
 		return "NewBusinessRefund";

	}
	
	@GetMapping("/getFile")
	public String  getFile(Model m) {
//		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_NBRExportFile] set flag='Y'");
		List<String> downloadlist = NbrRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "NewBusinessRefund";
	}
	

	@GetMapping("/DataEntryCases") // count
	public String DataEntry(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.DataEntryCount(s);
		List<NbrModel> list = NbrService.DataEntryCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrDataEntry";

	}

	
	
	
	
	@GetMapping("/OneRupeeCases") // count
	public String OneRupee(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.OneCount(s);
		List<NbrModel> list = NbrService.OneRupeeCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrOneRupee";

	}
	
	@GetMapping("/TppCases") // count
	public String TppCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.TppCount(s);
		List<NbrModel> list = NbrService.TppCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrTppCases";

	}
	
	@GetMapping("/TppDE") // database through fetch data UI with policy and call id
	public String TppDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchTppDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrTppDataEntry";
	}

	
	
	
	
	@GetMapping("/ReversalReprocess") // count
	public String ReversalReprocess(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.ReversalReprocessCount(s);
		List<NbrModel> list = NbrService.ReversalReprocessCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrReversalReprocess";

	}

	
	
	@GetMapping("/ReversalReprocessDE") // database through fetch data UI with policy and call id
	public String ReversalReprocessDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchReversalReprocessDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrReversalReprocessDEDataEntry";
	}
	
	
	@GetMapping("/OneRupeeDE") // database through fetch data UI with policy and call id
	public String OneRupeeDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchOneRupeeDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrOneRupeeDataEntry";
	}
	

	@GetMapping("/DiscrepancyCases") // count
	public String DiscrepancyCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.DiscrepancyCount(s);
		List<NbrModel> list = NbrService.DiscrepancyCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrDiscrepancy";

	}
	
 
	@GetMapping("/DiscrepancyDE") // database through fetch data UI with policy and call id
	public String DiscrepancyDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchDiscrepancyDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrDiscrepancyDataEntry";
	}
	
	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchNbrDEPolicy(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrDataEntry";
	}
	
	
	@GetMapping("/WebDataEntryCases") // count
	public String WebDataEntry(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.WebDataEntryCount(s);
		List<NbrModel> list = NbrService.WebDataEntryCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrWeb-EftCases";

	}
	
	
	@GetMapping("/TppResolve") // count
	public String TPPResolve(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = NbrService.userlist(user, s);
		List<UserModel> loginuser = NbrService.loginusername(user, s);
		int count = NbrService.TppResolveCount(s);
		List<NbrModel> list = NbrService.TppResolveCaseList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistNbrTPPResolve";

	}

	
	@GetMapping("/TppResolveDE") // database through fetch data UI with policy and call id
	public String TppResolveDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		//System.out.println("policy " + policyNo);
		//System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchTppResolveDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrTppResolveDataEntry";
	}
	
	

	@GetMapping("/nbrwebDE") // database through fetch data UI with policy and call id
	public String webeftDE(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		////System.out.println("policy " + policyNo);
		////System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);


		List<NbrModel> policylist = NbrService.fetchWebEftDE(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();
		List<String> displaydatadisc = NbrService.fetchdiscripancytag();

		//System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);
		m.addAttribute("displaydatadisc", displaydatadisc);



		return "NbrWeb-EftDE";
	}
 

	@PostMapping("/save")
	
	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute NbrModel nbr, 
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, 
			HttpSession s, RedirectAttributes attributes) 
	{
		
		if(nbr.getCurrent_Status().equals("DATAENTRY POOL, ")) {
  		
		if(nbr.getReserve() != null && !nbr.getReserve().equals("")) {
			
			NbrRepo.moveReservePool(nbr);
			return "redirect:/Nbr/DataEntryCases";
		}
		if(nbr.getRemark().equals("Process")) {
			NbrRepo.updateOneRupee(nbr);
			return "redirect:/Nbr/DataEntryCases";
	 	 		
		}
		if (nbr.getRemark().equals("Discrepancy")) {
			NbrRepo.saveDiscrepancy(nbr);
			NbrRepo.saveDis(discrepancy);
			return "redirect:/Nbr/DataEntryCases";
		}
		
		}
		
		

		if(nbr.getCurrent_Status().equals("RE1_PENDING, ")) {
	  		
			if(nbr.getReserve() != null && !nbr.getReserve().equals("")) {
				
				NbrRepo.moveReservePool(nbr);
				return "redirect:/Nbr/DataEntryCases";
			}
			if(nbr.getRemark().equals("Process")) {
				NbrRepo.updateOneRupeePayment(nbr);
				return "redirect:/Nbr/DataEntryCases";
		 	 		
			}
			if (nbr.getRemark().equals("Discrepancy")) {
				NbrRepo.saveDiscrepancy(nbr);
				NbrRepo.saveDis(discrepancy);
				return "redirect:/Nbr/DataEntryCases";
			}
			
			}
			
		
				
		
		else if(nbr.getCurrent_Status().equals("DISCREPANCY POOL, ")) {
	  		
			if(nbr.getReserve() != null && !nbr.getReserve().equals("")) {
				
				NbrRepo.moveReservePool(nbr);
				return "redirect:/Nbr/DiscrepancyCases";
			}
			if(nbr.getRemark().equals("Process")) {
				NbrRepo.updateOneRupee(nbr);
				return "redirect:/Nbr/DiscrepancyCases";
		 	 		
			}
			if (nbr.getRemark().equals("Discrepancy")) {
				NbrRepo.saveDiscrepancy(nbr);
				NbrRepo.saveDis(discrepancy);
				return "redirect:/Nbr/DiscrepancyCases";
			}
			
			}

		else if (nbr.getCurrent_Status().equals("WEB EFT POOL, ")) {

				if (nbr.getReserve() != null && !nbr.getReserve().equals("")) {

					NbrRepo.moveReservePool(nbr);
					return "redirect:/Nbr/WebDataEntryCases";
				}
				if (nbr.getRemark().equals("Process")) {
					NbrRepo.updateWebPool(nbr);
					return "redirect:/Nbr/WebDataEntryCases";

				}
				if (nbr.getRemark().equals("Discrepancy")) {
					NbrRepo.saveDiscrepancy(nbr);
					NbrRepo.saveDis(discrepancy);
					return "redirect:/Nbr/WebDataEntryCases";
				}

			}
		

		return"redirect:/Nbr/Nbrpage";		
	}
 
}
