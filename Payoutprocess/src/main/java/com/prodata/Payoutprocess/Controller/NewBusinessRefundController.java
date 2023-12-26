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
import com.prodata.Payoutprocess.model.FreelookModel;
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
	public String freelook(Model m) {
		return "NewBusinessRefund";
	}

	@GetMapping("/exeQuery")
	public String exeQuery() {

		NbrRepo.exeQuery();

		return "NewBusinessRefund";

	}
	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		

		jdbctemplate.batchUpdate("update [payout].[dbo].[freelook_FileName] set flag='Y'");
		List<String> uploadList = NbrRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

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

	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);

		List<NbrModel> policylist = NbrService.fetchNbrDEPolicy(policyNo, s, callID);
		List<String> displaydata = NbrService.fetchdiscripancytag();

		System.out.println(policylist);

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);

		return "NbrDataEntry";
	}

 

	@PostMapping("/save")

	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute NbrModel nbr, 
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, 
			HttpSession s, RedirectAttributes attributes) 
	{
  		
		if(nbr.getReserve() != null && !nbr.getReserve().equals("")) {
			
			NbrRepo.moveReservePool(nbr);
			return "redirect:/nbr/DataEntryCases";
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

		return"redirect:/Nbr/Nbrpage";		
	}
 
}
