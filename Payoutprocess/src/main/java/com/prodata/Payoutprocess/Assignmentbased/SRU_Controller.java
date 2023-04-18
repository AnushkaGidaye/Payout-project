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

import com.prodata.Payoutprocess.Controller.ValidateSession;
import com.prodata.Payoutprocess.Service.SruService;
import com.prodata.Payoutprocess.Service.ValidationService;
import com.prodata.Payoutprocess.model.Cheque;
import com.prodata.Payoutprocess.model.SruModel;
import com.prodata.Payoutprocess.model.UserModel;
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

	@ResponseBody
	@GetMapping("/insertSplitPayment")
	public String saveApproverChecking(HttpSession s, Model m, @ModelAttribute SruModel assignment) {

		String msg = null;

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			assignmentservice.insertSplitPayment(assignment);

			msg = "Record Added Successfully...!!!";

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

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

	@GetMapping("/SruPage")
	public String srupage(Model m, HttpSession s) {

		try {

			if (!ValidateSession.validateUser(s)) {

				return "redirect:/user/validateUser";
			}

			List<SruModel> l = new ArrayList<SruModel>();
			List<String> uploadList = sruUploadRepo.fetchFileName();

			l = sruUploadRepo.sruFileCount();

			m.addAttribute("uploadList", uploadList);
			m.addAttribute("listOfCount", l);

			List<SruModel> countOfCurrentStatus = sruUploadRepo.countOfCurrentStatus();
			m.addAttribute("countOfCurrentStatus", countOfCurrentStatus);
		} catch (Exception e) {

			e.printStackTrace();
		}

		return "SruPage";
	}

	@PostMapping("/allocation")
	public String allocation(@RequestParam("dropdownuser") String employee, @RequestParam("noofcases") int noofcase,
			@RequestParam("newuser") String allocationemployee, Model m, HttpSession s, UserModel user) {

		try {

			assignmentservice.allocationsrucase(employee, allocationemployee, noofcase);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return "redirect:/SruProcess/toDoListSru";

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

	@GetMapping("/toDoListSru")
	public String toDoListSru(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);
			int count = assignmentservice.sruCount(s);
			List<SruModel> list = assignmentservice.SruCaseList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

			return "TodoListSru";

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/reset")
	public String reset() {

		return "TodoListSru";

	}

	@PostMapping("/searchSru")
	public String searchSru(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchSruCase(s, policyno);
			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);

			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

			return "TodoListSru";

		} catch (Exception e) {

			e.printStackTrace();

		}

		return "TodoListSru";

	}

	@PostMapping("/backSru")
	public String backSru(@RequestParam("status") String status) {

		try {

			if (status.equals("dePool")) {

				return "redirect:/SruProcess/toDoListSru?status=" + status;

			} else if (status.equals("discrepancyPool")) {

				return "redirect:/SruProcess/toDoListDiscrepancy?status=" + status;

			} else if (status.equals("stopPaymentPool")) {

				return "redirect:/SruProcess/toDoListStopPayemnt?status=" + status;

			} else if (status.equals("unclaimPool")) {

				return "redirect:/SruProcess/toDoListUnclaim?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	@GetMapping("/policyDetailsSru")
	public String policyDetails(@RequestParam("policyNo") String policyNo, @RequestParam("Callid") String callId,
			@RequestParam("Id") String Id, Model m, HttpSession s) {

		try {

			String currentStatus = jdbctemplate.queryForObject(
					"select CurrentStatus from [payout].[dbo].[sru_masterfile] where policyno='" + policyNo + "'",
					String.class);

			String currentdate = jdbctemplate.queryForObject(
					"declare @Existingdate datetime Set @Existingdate=GETDATE() Select CONVERT(varchar,@Existingdate,105) as [DD-MM-YY]",
					String.class);

			List<SruModel> policylist = assignmentservice.fetchSruPolicy(policyNo, s, callId, Id);
			List<String> displaydata = assignmentservice.fetchdiscripancytag();

			m.addAttribute("policylist", policylist);
			m.addAttribute("displaydata", displaydata);
			s.setAttribute("currentdate", currentdate);
			m.addAttribute("currentStatus", currentStatus);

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

			} else if (status.equals("stopPaymentPool")) {

				assignmentservice.insertStopUnclaim(assignment, policyno);

				return "redirect:/SruProcess/toDoListStopPayemnt?status=" + status;

			} else if (status.equals("unclaimPool")) {

				assignmentservice.insertStopUnclaim(assignment, policyno);

				return "redirect:/SruProcess/toDoListUnclaim?status=" + status;

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListDiscrepancy")
	public String toDoListDiscrepancy(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);
			int count = assignmentservice.discrepancyCount(s);
			List<SruModel> list = assignmentservice.discrepancyList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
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
			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);

			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListStopPayemnt")
	public String toDoListStopPayemnt(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);
			int count = assignmentservice.stopPayemntCount(s);
			List<SruModel> list = assignmentservice.stopPaymentList(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/searchStopPayemnt")
	public String searchStopPayemnt(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchStopPayment(s, policyno);
			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);

			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
			m.addAttribute("list", list);
			m.addAttribute("count", list.size());

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	// ================================================================================================================================================================================================================

	@GetMapping("/toDoListUnclaim")
	public String toDoListUnclaim(HttpSession s, Model m, UserModel user, @RequestParam("status") String status) {

		try {

			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);
			int count = assignmentservice.unclaimCount(s);
			List<SruModel> list = assignmentservice.unclaimList(s);
			m.addAttribute("status", status);
			s.setAttribute("status", status);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);

		} catch (Exception e) {

			e.printStackTrace();
		}

		return "TodoListSru";

	}

	@PostMapping("/searchUnclaim")
	public String searchUnclaim(@RequestParam("policyno") String policyno, HttpSession s, Model m, UserModel user) {

		try {

			List<SruModel> list = assignmentservice.searchStopPayment(s, policyno);
			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);

			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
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

			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);
			int count = assignmentservice.sruNameCheckingCount(s);
			List<SruModel> list = assignmentservice.SruNameChecking(s);

			m.addAttribute("list", list);
			m.addAttribute("count", count);
			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);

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
			List<UserModel> userlist = assignmentservice.userlist(user, s);
			List<UserModel> loginuser = assignmentservice.loginusername(user, s);

			m.addAttribute("userlist", userlist);
			m.addAttribute("loginuser", loginuser);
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

	// ================================================================================================================================================================================================================

}
