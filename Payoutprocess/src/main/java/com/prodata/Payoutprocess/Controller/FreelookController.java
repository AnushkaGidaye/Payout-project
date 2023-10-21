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

import com.prodata.Payoutprocess.Service.FreelookService;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.FreelookModel;
import com.prodata.Payoutprocess.model.TppCaseModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.FreelookRepo;

@Controller
@RequestMapping("/freelook")
public class FreelookController {
	
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	FreelookRepo freelookRepo;
	
	@Autowired
	FreelookService freelookService;

	@GetMapping("/freelookpage")
	public String freelook(Model m) {
		return "Freelook";
 	}
	
	
	@GetMapping("/exeQuery")
	public String exeQuery() {

		freelookRepo.exeQuery();

		return "Freelook";

	}


  

	@GetMapping("/reUpload")
	public String reUpload(Model m) {
		

		jdbctemplate.batchUpdate("update [payout].[dbo].[freelook_FileName] set flag='Y'");
		List<String> uploadList = freelookRepo.fetchFileName();
		m.addAttribute("uploadList", uploadList);

		return "Freelook";

	}
	
	
	@GetMapping("/getFile")
	public String  getFile(Model m) {
		jdbctemplate.batchUpdate("update [payout].[dbo].[tbl_FreelookExportFile] set flag='Y'");
		List<String> downloadlist = freelookRepo.exportFetchFileName();
		m.addAttribute("downloadlist", downloadlist);
		return "Freelook";
	}
	
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {
		freelookRepo.exeQuery();
 		return "ChequePage";
	}

	
	@GetMapping("/FreelookCases")   // count 
	public String Cheque(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.freelookCount(s);
		List<FreelookModel> list = freelookService.freelookCaseList(s);
  
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistFreelook";

	}
	@GetMapping("/OneRupeeCases")   // count 
	public String OneRupee(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.freelookOneRupeeCount(s);
		List<FreelookModel> list = freelookService.freelookOneRupeeList(s);
  
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "OneRupeeCaseList";

	}
	
	
	@GetMapping("/TppCases")   //  tpp count 
	public String TppCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.TppCasesCount(s);
		List<TppCaseModel> list = freelookService.tppCaseList(s);
  
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TppCasePage";

	}
	@GetMapping("/AssignmentResolve")   //  tpp count 
	public String AssignmentCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.freelookAssignmentResolved(s);
		List<FreelookModel> list = freelookService.freelookAssignmentResolvedCaseList(s);
  
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistAssignmentResolve";

	}
	
//	@GetMapping("/fetchTppData") // database through fetch data UI with policy and call id
//	public String fetchTppData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
//			HttpSession s) {
//
//		System.out.println("policy " + policyNo);
//		System.out.println("callId" + callID);
//		String currentdate = jdbctemplate.queryForObject(
//				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
//				String.class);
//
//
//		List<TppCaseModel> policylist = freelookService.fetchfreelookPolicy(policyNo, s, callID);
//		List<String> displaydata = freelookService.fetchdiscripancytag();
//		
//		System.out.println(policylist );
//
//		m.addAttribute("policylist", policylist);
//		m.addAttribute("displaydata", displaydata);
//		s.setAttribute("currentdate", currentdate);
//
//
//		return "DataEntry";
//	}
	
	
	
	
 	
	@GetMapping("/FreelookWebEftCases")   //Web Eft count 
	public String FreelookWebEftCases(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.freelookWebEftCount(s);
		List<FreelookModel> list = freelookService.freelookWebEftCaseList(s);
 
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistWeb-EftCases";

	}
	
 	@GetMapping("/FreelookDiscCases")   //Discrpancy count 
	public String freelookDisc(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = freelookService.userlist(user, s);
		List<UserModel> loginuser = freelookService.loginusername(user, s);
		int count = freelookService.freelookDiscrpancyCount(s);
		List<FreelookModel> list = freelookService.freelookDiscrpancyCaseList(s);
 
		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "FreelookDiscrplist";

	}
	
	
	/*
	 * @GetMapping("/FreelookMedicalTab") public String freelookMedicalTab(Model m,
	 * HttpSession s, UserModel user) {
	 * 
	 * List<UserModel> userlist = freelookService.userlist(user, s); List<UserModel>
	 * loginuser = freelookService.loginusername(user, s); int count =
	 * freelookService.freelookDiscrpancyCount(s); List<FreelookModel> list =
	 * freelookService.freelookDiscrpancyCaseList(s);
	 * 
	 * m.addAttribute("list", list); m.addAttribute("count", count);
	 * m.addAttribute("userlist", userlist); m.addAttribute("loginuser", loginuser);
	 * 
	 * return "FreelookDiscrplist";
	 * 
	 * }
	 */
	
	
	
	/*
	 * @GetMapping("/FreelookPayoutContract") public String
	 * freelookPaayoutContract(Model m , HttpSession s , UserModel user) {
	 * 
	 * List<UserModel> userlist = freelookService.userlist(user, s); List<UserModel>
	 * loginuser = freelookService.loginusername(user, s); int count =
	 * freelookService.freelookPayoutContractCount(s);
	 * 
	 * 
	 * 
	 * return "FreelookPayoutContract";
	 * 
	 * }
	 */
	
	
	@GetMapping("/fetchData") // database through fetch data UI with policy and call id
	public String fetchData(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callID, Model m,
			HttpSession s) {

		System.out.println("policy " + policyNo);
		System.out.println("callId" + callID);
		String currentdate = jdbctemplate.queryForObject(
				"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
				String.class);


		List<FreelookModel> policylist = freelookService.fetchfreelookPolicy(policyNo, s, callID);
		List<String> displaydata = freelookService.fetchdiscripancytag();
		
		System.out.println(policylist );

		m.addAttribute("policylist", policylist);
		m.addAttribute("displaydata", displaydata);
		s.setAttribute("currentdate", currentdate);


		return "DataEntry";
	}
	
	

	
	@PostMapping("/save")
	public String save(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute FreelookModel freelook, @RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {
 
 		
		if(discrepancy.getDiscrepancyTag() == null || discrepancy.getDiscrepancyTag() == ("")) {
			
			String updateOneRupee = freelookRepo.updateOneRupee(freelook);
 			return "redirect:/freelook/freelookpage?policyno="+policyno+"&callid="+callID;
			}
					
			
		else {
			jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY' where [policyno] = ? ", discrepancy.getPolicyno());
	 		String insertdiscr = freelookRepo.saveDis(discrepancy);
	 			/*if(insertdiscr  == true) {*/
	 					//return "redirect:/freelook/freelookpage?policyno="+policyno+"&callid="+callID;
	 		return "redirect:/freelook/FreelookCases";
						/* } */
					
		//	return "redirect:/freelook/fetchData?policyno="+policyno+"&callid="+callID;
			}
  
	}
	
	@PostMapping("/saveandnext")
	public String savenext(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute FreelookModel freelook, @RequestParam("policyno") String policyno, @RequestParam("callid") String callID, Model m, HttpSession s, RedirectAttributes attributes) {
		List<FreelookModel> list = freelookService.freelookCaseList(s);
		

		if(discrepancy.getDiscrepancyTag() == null) {
			
			String updateOneRupee = freelookRepo.updateOneRupee(freelook);
 		//	return "redirect:/freelook/freelookpage?policyno="+policyno+"&callid="+callID;
				
			return "redirect:/freelook/FreelookCases";
		}
					
			
		else {
			jdbctemplate.update("update [payout].[dbo].[tbl_freelook] set Mapp_Flag='DiscrepancyY' where [policyno] = ? ", discrepancy.getPolicyno());
	 		String insertdiscr = freelookRepo.saveDis(discrepancy);
	 		return "redirect:/freelook/FreelookCases";
	 			/*if(insertdiscr  == true) {*/
	 					//return "redirect:/freelook/freelookpage?policyno="+policyno+"&callid="+callID;
	 		//return "redirect:/freelook/FreelookCases";
						/* } */
					
		//	return "redirect:/freelook/fetchData?policyno="+policyno+"&callid="+callID;
			}
	}
	
}
