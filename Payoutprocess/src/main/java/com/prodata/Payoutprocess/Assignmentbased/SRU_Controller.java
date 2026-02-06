 package com.prodata.Payoutprocess.Assignmentbased;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.prodata.Payoutprocess.Controller.ValidateSession;
import com.prodata.Payoutprocess.Service.SruService;
import com.prodata.Payoutprocess.Service.ValidationService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.DiscrepancyModel;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.SruRepo;
import com.prodata.Payoutprocess.repo.SruUploadRepo;

@Controller
@RequestMapping("/SruProcess")
public class SRU_Controller {

	@Autowired
	SruService assignmentservice;

	@Autowired
	JdbcTemplate jdbctemplate;

	@Autowired
	SruUploadRepo sruUploadRepo;

	@Autowired
	ValidationService validationservices;

	@Autowired
	SruRepo srurepo;

	// ================================================================================================================================================================================

	/*
	 * Split Discrepancy Location Fetch
	 */

	@GetMapping("/fetchlocation")
	public ResponseEntity<List<SruModel>> getfetchlocation(@RequestParam("Splitlocation") String location, Model u) {

		List<SruModel> l = new ArrayList<SruModel>();

		l = validationservices.SplitBranchLocation(location);

		ResponseEntity<List<SruModel>> response = new ResponseEntity<List<SruModel>>(l, HttpStatus.OK);

		return response;
	}

	/*
	 * Split Ifsc Details Fetch
	 */

	@GetMapping("/getIfscDetails")
	@ResponseBody
	public Cheque getIfscDetails(@RequestParam("splitIfsc") String splitIfsc) {

		Cheque ifscdetails;
		try {
			ifscdetails = validationservices.getifsccode(splitIfsc);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	@GetMapping("/getChequeType")
	@ResponseBody
	public Cheque getChequeType(@RequestParam("splitIfsc") String splitIfsc) {

		Cheque ifscdetails;
		try {
			ifscdetails = validationservices.getchequeType(splitIfsc);

			return ifscdetails;

		} catch (EmptyResultDataAccessException e) {

			e.printStackTrace();

			return null;
		}
	}

	/*
	 * Split Data Insert
	 */

	// =========================Split Data Insert============================
	@PostMapping("/savesplit")
	public String split(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute SruModel sru,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callId, Model m, HttpSession s,
			RedirectAttributes attributes) {
		String sr = sru.getId();
		if (sru.getSplitadddiscr() != null && !sru.getSplitadddiscr().equals("")) {
// Other Disc Reason
			srurepo.updateSplitDiscrepancy(sru, s);
			return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;
		}

		if (sru.getSplitdiscripancytag() != null && !sru.getSplitdiscripancytag().equals("")) {

			srurepo.updateSplitDiscrepancy(sru, s);
			return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;
		}

		if (sru.getSplitadddiscr() == null || sru.getSplitadddiscr().equals("")) {

			srurepo.updateSplitPayment(sru, s);
//			String sr = sru.getId();

			return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;

		}

		return "redirect:/SruProcess/toDoListSru";
	}

	// ======================================================================

//	@ResponseBody
//	@GetMapping("/insertSplitPayment")
//	public String saveApproverChecking(HttpSession s, Model m, @ModelAttribute SruModel assignment,
//			@RequestParam("policyNo") String policyNo) {
//
//		String msg = null;
//
//		try {
//
//			if (!ValidateSession.validateUser(s)) {
//
//				return "redirect:/user/validateUser";
//			}
//
//			String result = assignmentservice.insertSplitPayment(assignment, s);
//
//			if (result.equals("AlreadyInserted")) {
//
//				msg = "Record Alredy Present";
//
//			} else if (result.equals("AddedRecord")) {
//
//				msg = "Record Added Successfully...!!!";
//
//			} else {
//
//				msg = "Something Went Wrong...!!!";
//
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return msg;
//	}

	// ================================================================================================================================================================================

	/*
	 * Status Page Show and count show
	 */

	@GetMapping("/SruStatus")
	public String SruStatus(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			m.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SruStatus";

	}

	/*
	 * Status Part Show Policy Details
	 */

	@GetMapping("/searchStatusPolicy")
	public String searchStatusPolicy(@RequestParam("policyNo") String policyNo, Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			m.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

			List<SruModel> PolicyList = sruUploadRepo.fetchPolicyData(policyNo);
			m.addAttribute("PolicyList", PolicyList);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SruStatus";

	}

	// ================================================================================================================================================================================

	/*
	 * SRU Main Page
	 */

	@GetMapping("/SruPage")
	public String srupage(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<SruModel> l = new ArrayList<SruModel>();
			List<String> uploadList = sruUploadRepo.fetchFileName();

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();

			l = sruUploadRepo.sruFileCount();

			m.addAttribute("uploadList", uploadList);
			m.addAttribute("listOfCount", l);
			m.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SruPage";
	}
	
	@GetMapping("/reUpload")
	public String reUpload(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			jdbctemplate.update("update [payout].[dbo].[sru_FileName] set flag='Y'");
			jdbctemplate.update(
					"update [payout].[dbo].[sru_FileName] set freshCase=NUll,reAssignCase=NULL,total=NULL,emp_id=NULL");

			List<String> uploadList = sruUploadRepo.fetchFileName();

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			m.addAttribute("countOfCurrentStatus", countOfCurrentStatus);

			m.addAttribute("uploadList", uploadList);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SruPage";

	}

	
	// ================================================================================================================================================================================================================

	@PostMapping("/backSru")
	public String backSru(@RequestParam("status") String status, @RequestParam("policyno") String policyno, 
            HttpSession session) {
		
		UserModel user = (UserModel) session.getAttribute("user");
	    String username = user.getEmpid();

		try {

//			if (status.equals("dePool")) {
//				
//				
//
//				return "redirect:/SruProcess/toDoListSru?status=" + status;
			if (status.equals("dePool")) {

			    // 🔓 Release policy from current user
			    String updateSql =
			        "UPDATE [payout].[dbo].[sru_masterfile] " +
			        "SET assignto = NULL " +
			        "WHERE policyno = ? AND assignto = ? AND CurrentStatus = 'DE POOL'";

			    jdbctemplate.update(updateSql, policyno, username);

			    return "redirect:/SruProcess/toDoListSru?status=" + status;
			
			} else if (status.equals("discrepancyPool")) {

				return "redirect:/SruProcess/toDoListDiscrepancy?status=" + status;

			} else if (status.equals("others")) {

				return "redirect:/SruProcess/toDoListOthers?status=" + status;

			} else if (status.equals("others")) {

				return "redirect:/SruProcess/sruWebEftResolve?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	@PostMapping("/backSruSohel")
	public String backSru2(  )  {



		return "redirect:/SruProcess/SruPage";
 

	}
    
	  
//	@PostMapping("/backSruSohel2")
//	public String backSru3(  )  {
//
//
//
//		return "redirect:/SruProcess/SruPage";
// 
//
//	}
//	
	@PostMapping("/backSruhome")
	public String backSruhome(@RequestParam("status") String status) {

		try {

			if (status.equals("dePool")) {

				return "redirect:/SruProcess/SruPage?status=" + status;

			} else if (status.equals("discrepancyPool")) {

				return "redirect:/SruProcess/SruPage?status=" + status;

			} else if (status.equals("others")) {

				return "redirect:/SruProcess/SruPage?status=" + status;

			} else if (status.equals("others")) {

				return "redirect:/SruProcess/SruPage?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	@GetMapping("/policyDetailsSru")
	public String policyDetails(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callId,
			@RequestParam("Id") String Id, Model m, HttpSession s,
			@RequestParam(name = "split", defaultValue = "NULL") String split) {

		try {

			if ("Split".equals(split)) {

				String currentStatus = jdbctemplate
						.queryForObject("select CurrentStatus from [payout].[dbo].[sru_masterfile] where policyno='"
								+ policyNo + "' and splitpayment = 'Split'", String.class);

				m.addAttribute("currentStatus", currentStatus);

			} else {

				String currentStatus = jdbctemplate
						.queryForObject("select CurrentStatus from [payout].[dbo].[sru_masterfile] where policyno='"
								+ policyNo + "' and callid='" + callId + "' and splitpayment is NULL", String.class);

				m.addAttribute("currentStatus", currentStatus);

			}

			// cheque
			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			List<SruModel> policylist = assignmentservice.fetchSruPolicy(policyNo, s, callId, Id, split);
			List<String> displaydata = assignmentservice.fetchdiscripancytag();
			List<String> paymentmode = assignmentservice.paymentmode();

			m.addAttribute("policylist", policylist);
			m.addAttribute("displaydata", displaydata);
			s.setAttribute("currentdate", currentdate);
			s.setAttribute("paymentmode", paymentmode);

			return "sru";

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "sru";

	}

	@PostMapping("/saveSruCase")
	public String saveSruCase(@ModelAttribute SruModel assignment, @RequestParam("policyno") String policyno,
			@RequestParam("status") String status, HttpSession s) {

		try {

			if (status.equals("dePool")) {

				assignmentservice.insertSruData(assignment, policyno);

				return "redirect:/SruProcess/toDoListSru?status=" + status;

			} else if (status.equals("discrepancyPool")) {

				assignmentservice.insertSruData(assignment, policyno);

				return "redirect:/SruProcess/toDoListDiscrepancy?status=" + status;

			} else if (status.equals("others")) {

				assignmentservice.insertOtherData(assignment, policyno);

				return "redirect:/SruProcess/toDoListOthers?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	// =========================Split Data Insert============================
	@PostMapping("/savesplitpooja")
	public String savesplitpooja(@ModelAttribute DiscrepancyModel discrepancy, @ModelAttribute SruModel assignment,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callId,
			@RequestParam("status") String status, Model m, HttpSession s, RedirectAttributes attributes) {
		try {

			String sr = assignment.getId();

			if (status.equals("dePool")) {

				assignmentservice.insertSruDataSplit(assignment, policyno, callId, s);

				return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;

			}
//				else if (status.equals("discrepancyPool")) {
//
//					assignmentservice.insertSruData(assignment, policyno);
//
//					return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;
//
//				} else if (status.equals("others")) {
//
//					assignmentservice.insertOtherData(assignment, policyno);
//
//					return "redirect:/SruProcess/policyDetailsSru?policyno=" + policyno + "&callid=" + callId + "&Id=" + sr;
//
//				}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}
	
	@GetMapping("/getNmCodeByChequeType")
	@ResponseBody
	public String getNmCodeByChequeType(@RequestParam String chequeType) {

	    System.out.println("ChequeType received = " + chequeType);

	    return jdbctemplate.queryForObject(
	        "select NMCode from tbl_EftNmCode where ChequeType = ?",
	        String.class,
	        chequeType
	    );
	}



	@GetMapping("/reassignSru")
	public String reassignSru(@RequestParam("policyno") String policyNo, @RequestParam("callid") String callId,
			@RequestParam("Id") String Id, Model m, HttpSession s,
			@RequestParam(name = "split", defaultValue = "NULL") String split) {

		try {

			if ("Split".equals(split)) {

				String currentStatus = jdbctemplate
						.queryForObject("select CurrentStatus from [payout].[dbo].[sru_masterfile] where policyno='"
								+ policyNo + "' and splitpayment = 'Split'", String.class);

				m.addAttribute("currentStatus", currentStatus);

			} else {

				String currentStatus = jdbctemplate
						.queryForObject("select CurrentStatus from [payout].[dbo].[sru_masterfile] where policyno='"
								+ policyNo + "' and callid='" + callId + "' and splitpayment is NULL", String.class);

				m.addAttribute("currentStatus", currentStatus);

			}

			// cheque
			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			List<SruModel> policylist = assignmentservice.fetchSruPolicy(policyNo, s, callId, Id, split);
			List<String> displaydata = assignmentservice.fetchdiscripancytag();
			List<String> paymentmode = assignmentservice.paymentmode();

			m.addAttribute("policylist", policylist);
			m.addAttribute("displaydata", displaydata);
			s.setAttribute("currentdate", currentdate);
			s.setAttribute("paymentmode", paymentmode);

			return "SRU-ReAssigncases";

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SRU-ReAssigncases";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListSru")
	public String toDoListSru(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			int count = assignmentservice.sruCount(s);
			List<SruModel> list = assignmentservice.SruCaseList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

			return "TodoListSru";

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/searchSru")
	public String searchSru(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchSruCase(s, policyno);

			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

			return "TodoListSru";

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "TodoListSru";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListDiscrepancy")
	public String toDoListDiscrepancy(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			int count = assignmentservice.discrepancyCount(s);
			List<SruModel> list = assignmentservice.discrepancyList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/searchDiscrepancy")
	public String searchDiscrepancy(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchDiscrepancy(s, policyno);

			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListOthers")
	public String toDoListOthers(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			int count = assignmentservice.otherPoolCount(s);
			List<SruModel> list = assignmentservice.otherPoolList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/searchOthers")
	public String searchOthers(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchOthers(s, policyno);

			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListNameChecking")
	public String toDoListNameChecking(HttpSession s, Model m, UserModel user) {

		try {

			int count = assignmentservice.sruNameCheckingCount(s);
			List<SruModel> list = assignmentservice.SruNameChecking(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListNameChecking";

	}

	@PostMapping("/backNameChecking")
	public String backNameChecking() {

		return "redirect:/SruProcess/toDoListNameChecking";

	}

	@PostMapping("/searchNameChecking")
	public String searchNameChecking(@RequestParam("policyno") String policyno, HttpSession s, Model m,
			UserModel user) {

		try {
			List<SruModel> list = assignmentservice.searchNameChecking(s, policyno);

			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "TodoListNameChecking";

	}

	@GetMapping("/policyDetailsNameChecking")
	public String policyDetailsNameChecking(@RequestParam("policyNo") String policyNo,
			@RequestParam("Callid") String callId, Model m, HttpSession s,
			@RequestParam(name = "split", defaultValue = "NULL") String split) {

		try {

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);
			List<SruModel> policylist = assignmentservice.fetchNameChecking(policyNo, s, callId, split);
			List<String> displaydata = assignmentservice.fetchdiscripancytag();

			m.addAttribute("policylist", policylist);
			m.addAttribute("displaydata", displaydata);
			s.setAttribute("currentdate", currentdate);

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "NameChecking";

	}

	@PostMapping("/saveNameChecking")
	public String saveNameChecking(@ModelAttribute SruModel assignment, @RequestParam("policyno") String policyno,
			HttpSession s) {

		try {

			assignmentservice.insertNameChecking(assignment, policyno);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "redirect:/SruProcess/toDoListNameChecking";

	}

	@GetMapping("/sruWebEftResolve") // Web Eft count
	public String FreelookWebEftResolve(Model m, HttpSession s, UserModel user) {

		List<UserModel> userlist = assignmentservice.userlist(user, s);
		List<UserModel> loginuser = assignmentservice.loginusername(user, s);
		int count = assignmentservice.SruWebEftResolveCount(s);
		List<SruModel> list = assignmentservice.sruWebEftResolveList(s);

		m.addAttribute("list", list);
		m.addAttribute("count", count);
		m.addAttribute("userlist", userlist);
		m.addAttribute("loginuser", loginuser);

		return "TodolistEftResolveCasesSru";

	}

	// ================================================================================================================================================================================================================

}