package com.prodata.Payoutprocess.Cncbased;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.multipart.MultipartFile;

import com.prodata.Payoutprocess.Service.TOF_services;
import com.prodata.Payoutprocess.model.FileDetails;
import com.prodata.Payoutprocess.model.SourceTargetDetails;
import com.prodata.Payoutprocess.model.Tof_model;

import com.prodata.Payoutprocess.model.UserModel;
import com.prodata.Payoutprocess.repo.TOFRepo;

@Controller
@RequestMapping("/tofprocess")
public class TOFcontroller {

	@Autowired
	TOF_services tofservices;
	
	@Autowired
	TOFRepo tofrepo;
	

	@Autowired
	JdbcTemplate jdbctemplate;

	@GetMapping("/tofpage")
	public String tofcases(HttpSession s) {

		int cnc, tioreport, sourcebo, nastieoutput, targetbo, lpps;

		cnc = tofservices.getCncCount();
		tioreport = tofservices.getTioReportCount();
		sourcebo = tofservices.getBoCount();
		nastieoutput = tofservices.getNastieCount();
		targetbo = tofservices.getTargetBoCount();
		lpps = tofservices.getLppsCount();

		List<Tof_model> listcount = tofservices.toffilescount();
		List<String> filename = tofservices.toffilename();

		s.setAttribute("cnc", cnc);
		s.setAttribute("tioreport", tioreport);
		s.setAttribute("sourcebo", sourcebo);
		s.setAttribute("nastieoutput", nastieoutput);
		s.setAttribute("listcount", listcount);
		s.setAttribute("filename", filename);
		s.setAttribute("targetbo", targetbo);
		s.setAttribute("lpps", lpps);

		return "Tofpage";

	}

	@GetMapping("/tofcases")
	public String tof(Model m) {

		try {

			int count = tofservices.tofcasecount();
			List<Tof_model> listofcase = tofservices.tofcaselist();
			List<String> subtypelist = tofservices.tofsubtypelist();
			tofservices.updatequery();
			m.addAttribute("count", count);
			m.addAttribute("listofcase", listofcase);
			m.addAttribute("subtypelist", subtypelist);

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return "Tof";

	}

	@GetMapping("/approvalcases")
	public String approvalcases(Model m) {

		try {

			int countapproval = tofservices.tofapprovalcasecount();
			List<Tof_model> listofapproval = tofservices.tofapprovalcaselist();
			List<String> subtypelist = tofservices.tofsubtypelist();

			m.addAttribute("countapproval", countapproval);
			m.addAttribute("listofapproval", listofapproval);
			m.addAttribute("subtypelist", subtypelist);

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return "ApprovalChecking";

	}

	@GetMapping("/tofdiscrepancycases")
	public String tofdiscrepancycases(Model m) {

		/*
		 * try {
		 * 
		 * int count = tofservices.tofdisccasecount(); List<Tof_model> listofdisccase =
		 * tofservices.tofdisccaselist(); List<String> subtypelist =
		 * tofservices.tofsubtypelist();
		 * 
		 * m.addAttribute("count", count); m.addAttribute("listofdisccase",
		 * listofdisccase); m.addAttribute("subtypelist", subtypelist);
		 * 
		 * }
		 * 
		 * catch (Exception e) { e.printStackTrace(); }
		 */
		return "Tof_Dicrepancycases";

	}

	@GetMapping("/managerqueuecases")
	public String managerqueuecases(Model m) {

    		try {

			int countmanagerqueue = tofservices.tofmanagerqueuecasecount();
			List<Tof_model> listofmanagerqueue = tofservices.tofmanagerqueuelist();
			List<String> subtypelist = tofservices.tofsubtypelist();

			m.addAttribute("countmanagerqueue", countmanagerqueue);
			m.addAttribute("listofmanagerqueue", listofmanagerqueue);
			m.addAttribute("subtypelist", subtypelist);

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return "Tof_ManagerQueue";

	}

	@GetMapping("/assignee")
	public String assignee(Model m) {

		try {

			int countassignee = tofservices.tofassigneecasecount();
			List<Tof_model> listofassignee = tofservices.tofassignee();
			List<String> subtypelist = tofservices.tofsubtypelist();

			m.addAttribute("countassignee", countassignee);
			m.addAttribute("listofassignee", listofassignee);
			m.addAttribute("subtypelist", subtypelist);

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return "Tof_AssigneeCases";

	}

	@GetMapping("/mwpa")
	public String mwpa(Model m) {

		try {

			int countmwpa = tofservices.tofmwpacasecount();
			List<Tof_model> listofmwpa = tofservices.tofmwpa();
			List<String> subtypelist = tofservices.tofsubtypelist();

			m.addAttribute("countmwpa", countmwpa);
			m.addAttribute("listofmwpa", listofmwpa);
			m.addAttribute("subtypelist", subtypelist);

		}

		catch (Exception e) {
			e.printStackTrace();
		}

		return "TofMwpa";

	}

//	@GetMapping("/scwf")
//	public String scwf(Model m) {
//
//		try {
//
//			int countscwf = tofservices.tofscwfcasecount();
//			List<Tof_model> listofscwf = tofservices.tofscwf();
//			List<String> subtypelist = tofservices.tofsubtypelist();
//
//			m.addAttribute("countscwf", countscwf);
//			m.addAttribute("listofscwf", listofscwf);
//			m.addAttribute("subtypelist", subtypelist);
//
//		}
//
//		catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return "TofScwfCases";
//
//	}

	@PostMapping("/search")
	public String search(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofcase = tofservices.serach(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofcase", listofcase);
		m.addAttribute("count", listofcase.size());

		return "Tof";
	}

	@PostMapping("/searchapprovercase")
	public String searchapprovercase(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofapproval = tofservices.serachapprover(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofapproval", listofapproval);
		m.addAttribute("count", listofapproval.size());

		return "ApprovalChecking";
	}

	@PostMapping("/searchdiccase")
	public String searchdiccase(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofdisccase = tofservices.serachdisc(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofdisccase", listofdisccase);
		m.addAttribute("count", listofdisccase.size());

		return "Tof_Dicrepancycases";
	}

	@PostMapping("/searchmanagerqueuecase")
	public String searchmanagerqueuecase(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofmanagerqueue = tofservices.serachmanagerqueue(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofmanagerqueue", listofmanagerqueue);
		m.addAttribute("count", listofmanagerqueue.size());

		return "Tof_ManagerQueue";
	}

	@PostMapping("/searchassigneecase")
	public String searchassigneecase(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofassignee = tofservices.serachassignee(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofassignee", listofassignee);
		m.addAttribute("count", listofassignee.size());

		return "Tof_AssigneeCases";
	}

	@PostMapping("/searchmwpacase")
	public String searchmwpacase(@RequestParam(name = "callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "subtype", defaultValue = "NULL") String subtype, Model m,
			@RequestParam(name = "policyno", defaultValue = "NULL") String policyno,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark) {

		List<Tof_model> listofmwpa = tofservices.serachmwpa(policyno, callid, subtype, nameRemark);

		m.addAttribute("listofmwpa", listofmwpa);
		m.addAttribute("count", listofmwpa.size());

		return "Tof_AssigneeCases";
	}

	@PostMapping("/back")
	public String back() {

		return "redirect:/tofprocess/tofcases";
	}

	@PostMapping("/backapproval")
	public String backapproval() {

		return "redirect:/tofprocess/approvalcases";
	}

	@GetMapping("/displaytofdetails")
	public String displaytofdetails(Model m, @RequestParam(name = "policyNo", defaultValue = "NULL") String policyno,
			@RequestParam(name = "Callid", defaultValue = "NULL") String callid,
			@RequestParam(name = "nameRemark", defaultValue = "NULL") String nameRemark, HttpSession s) {
		// String msg = null;

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		//System.out.println("nameRemark " + nameRemark + " " + "username" + username);
		try {

			// String getuser = tofservices.gettofuser(policyno, callid, nameRemark
			// ,username);
//
//		if (getuser == null) {
//
//			msg = "exist";
//		} else {
//			msg = "Claim in progress... User is..." + getuser;
//			//System.out.println("msg"+msg +"getuser"+getuser);
//		}

			tofservices.updateuser(policyno, callid, nameRemark, username);
			
			

			List<Tof_model> list = tofservices.display(policyno, callid, nameRemark, username);
			
			
			List<String> stateheadname = tofservices.stateheadname();
			List<String> approverDBList1 = tofservices.approver1List();
			List<String> approverDBList2 = tofservices.approver2List();
			List<String> dnpapproverDBList = tofservices.dnpapproverList();
			List<String> DiscRemark = tofservices.discremark();
			List<String> glcode = tofservices.getGlcode();

			m.addAttribute("list", list);
			m.addAttribute("stateheadname", stateheadname);
			m.addAttribute("approverDBList1", approverDBList1);
			m.addAttribute("approverDBList2", approverDBList2);
			m.addAttribute("dnpapproverDBList", dnpapproverDBList);
			m.addAttribute("DiscRemark", DiscRemark);
			m.addAttribute("glcode", glcode);
			
//			System.out.println("this is list  "+list);
			return "Tof_process1";
		}

		catch (Exception e) {

			e.printStackTrace();
		}

		return "Tof_process1";

	}

	@GetMapping("/getDipApprover")
	public ResponseEntity<List<Tof_model>> getDipApprover(@RequestParam("callid") String callid, Model m) {

		List<Tof_model> b = new ArrayList<Tof_model>();
		// //System.out.println("INNN Trcker" + callid);
		b = tofservices.getDip(callid);
		m.addAttribute("tracker", b);

		ResponseEntity<List<Tof_model>> response = new ResponseEntity<List<Tof_model>>(b, HttpStatus.OK);
		return response;

	}

	@GetMapping("/getApprover")
	public ResponseEntity<List<Tof_model>> getApprover(@RequestParam("callId") String callid, Model m) {

		List<Tof_model> b = new ArrayList<Tof_model>();
		// //System.out.println("INNN Trcker" + callid);
		b = tofservices.getapp(callid);
		m.addAttribute("tracker", b);

		ResponseEntity<List<Tof_model>> response = new ResponseEntity<List<Tof_model>>(b, HttpStatus.OK);
		return response;

	}

	@PostMapping("/save")
	public String save(@ModelAttribute Tof_model tofmodel, @ModelAttribute SourceTargetDetails sourcedetails,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callid,
			@RequestParam("status") String status, HttpSession s) {

		System.out.println("tofmodel - " + tofmodel);

		System.out.println("status - " + status);

		System.out.println("tofmodel getSourceamount - " + tofmodel.getSourceamount());

		tofservices.insertTofData(tofmodel, sourcedetails, policyno, callid, status, s);

		System.out.println("after status " + status);
		String status1 = null;
		if (status.equals("NAME MISMATCH")) {
			status1 = "tofcases";

			// return "redirect:/tofprocess/tofcases";
		}

		else if (status.equals("APPROVAL CHECKING")) {
			status1 = "approvalcases";

		}

		return "redirect:/tofprocess/" + status1;
		// return "redirect:/tofprocess/approvalcases";

	}

	@ResponseBody
	@GetMapping("/saveApproverChecking")
	public String saveApproverChecking(HttpSession s, Model m, @RequestParam("approver1") String approval1,
			@RequestParam("statehead") String stateheadapproval, @RequestParam("approver2") String approval2,
			@RequestParam("dnp") String dnpapproval1, @RequestParam("approvaldiscreason") String approvaldiscreason,
			@RequestParam("policyno") String policyno, @RequestParam("callid") String callid) {

		String msg = null;

		UserModel user = (UserModel) s.getAttribute("user");
		String username = user.getEmpid();

		Date date1 = Calendar.getInstance().getTime();
		DateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
		String date = formatter2.format(date1);

		try {
			int adddata = tofservices.insertApproverChecking(approval1, stateheadapproval, approval2, dnpapproval1,
					approvaldiscreason, username, date, policyno, callid);

			//System.out.println("========= " + username + ' ' + date + ' ' + policyno);

			if (adddata > 0) {

				//System.out.println("in msg.. ");

				msg = "Record Added Successfully...!!!";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	@ResponseBody
	@GetMapping("/adddiscremark")
	public String adddiscremark(HttpSession s, Model m, @RequestParam("discremark") String discremark) {
		String msg = null;

//		User u = (User) s.getAttribute("user");
//		String username = u.getUsername();
		//System.out.println("addsystemdata:discremark.. " + discremark);
		try {
			int addremark = tofservices.insertremarkdata(discremark);
			if (addremark > 0) {
				msg = "Record Added Successfully...!!!";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	@ResponseBody
	@GetMapping("/deletediscreamrk")
	public String deletediscreamrk(HttpSession s, Model m,
			@RequestParam("dltdiscrepancymark") String dltdiscrepancymark) {
		String msg = null;

		//System.out.println("deletedltdiscrepancymark.. " + dltdiscrepancymark);
		try {
			int deleteremark = tofservices.deleteremarkdata(dltdiscrepancymark);
			if (deleteremark > 0) {
				msg = "Record Deleted Successfully...!!!";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}

	@PostMapping("/reupload")
	public String reupload(HttpSession s) {
		tofservices.reupload();
		List<String> filename = tofservices.toffilename();
		List<Tof_model> listcount = tofservices.toffilescount();

		s.setAttribute("filename", filename);
		s.setAttribute("listcount", listcount);

		return "Tofpage";
	}
	
//	@GetMapping("/reUploadfile")
//	public String reUpload(Model m) {
//		
//
//		tofservices.reupload();
//		List<String> filename = tofservices.toffilename();
//		s.setAttribute("filename", filename);
//
//		
//		return "Tofpage";
//
//	}
//	
	
	
	@GetMapping("/excuteQuery")
	public String excuteQuery() {

		tofrepo.executquery();
		
		return "Tofpage";
	}
	
	
}
